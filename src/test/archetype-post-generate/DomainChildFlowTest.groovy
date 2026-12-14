/**
 * Domain-child flow: sandbox, selective copy, lock, journal, rollback and
 * safe cleanup, exercised through the COMPOSED post-processor.
 *
 * Covers the happy path and the eight active codes:
 * MOD-01, MOD-02, MOD-04, MOD-05, MOD-07, MOD-08, MOD-09 and MOD-12.
 *
 * Assets exercised through the composed flow (the handler calls them):
 * snippet-22-module-child-parent.groovy, snippet-23-module-child-sandbox.groovy,
 * snippet-24-module-child-lock.groovy, snippet-25-module-child-journal.groovy,
 * snippet-26-module-child-copy.groovy, snippet-27-module-child-cleanup.groovy,
 * generator-05-module-child-test-trees.groovy, generator-06-module-child-contract.groovy.
 */
def h = new GroovyClassLoader(this.class.classLoader)
        .parseClass(new File("src/test/archetype-post-generate/PostProcessorHarness.groovy")).newInstance()

int failures = 0
def check = { String n, boolean c -> if (c) { println "PASS: ${n}" } else { println "FAIL: ${n}"; failures++ } }

def baseFlags = [
        enable_binding_external_properties: "false",
        enable_binding_external_properties_tests: "false",
        enable_default_binding_external_properties: "false",
        enable_list_binding_external_properties: "false",
        enable_map_binding_external_properties: "false",
        enable_binding_external_properties_validation: "false",
        binding_external_properties_mutability: "none",
        enable_custom_entity_attributes: "false",
        custom_entity_attributes_list: "false",
        custom_entity_attribute_imports: "none",
        contract_enum_definitions: "none",
        contract_nested_type_definitions: "none",
        entity_contract_file_path: "none",
        enable_git_support: "false",
        enable_lombok_support: "false",
        extra_pom_dependencies: "false",
        config_file_format: "1",
        show_archetype_post_generate_log: "true",
        enable_folder_src_test_java: "true",
        moduleType: "domain-child",
        package: "it.pkg",
        entity_name: "MyEntity",
        entity_package_name: "myentity"
]

def parentPom = { boolean withMarker = true ->
    String marker = withMarker ? "<edaModuleType>domain-root</edaModuleType>" : ""
    return """<project>
    <modelVersion>4.0.0</modelVersion>
    <groupId>archetype.it</groupId>
    <artifactId>parent-project</artifactId>
    <version>1.0.0</version>
    ${marker}
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>com.h2database</groupId>
            <artifactId>h2</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>
</project>
"""
}

/**
 * Builds a parent project plus a sandbox child. Returns the fixture map.
 * `sandboxName` and `withMarker` allow the negative scenarios.
 */
def fixture = { Map options = [:] ->
    String sandboxName = options.sandboxName ?: "archetype-sandbox-child"
    boolean withMarker = options.withMarker == null ? true : options.withMarker
    boolean withParent = options.withParent == null ? true : options.withParent

    File tmp = File.createTempDir("domain-child-", "")
    tmp.deleteOnExit()

    File parent = new File(tmp, "parent")
    File sandboxParent = withParent ? new File(parent, "target") : tmp
    File sandbox = new File(sandboxParent, sandboxName)

    if (withParent) {
        parent.mkdirs()
        new File(parent, "pom.xml").setText(parentPom(withMarker), "UTF-8")
        File parentTestResources = new File(parent, "src/test/resources")
        parentTestResources.mkdirs()
        new File(parentTestResources, "application.properties").setText("spring.application.name=parent-app\n", "UTF-8")
    }

    File domain = new File(sandbox, "src/main/java/it/pkg/myentity")
    domain.mkdirs()
    new File(domain, "MyEntity.java").setText("package it.pkg.myentity;\npublic class MyEntity {}\n", "UTF-8")
    new File(domain, "ApiStarter.java").setText("package it.pkg.myentity;\npublic class ApiStarter {}\n", "UTF-8")
    File domainNested = new File(domain, "nested")
    domainNested.mkdirs()
    new File(domainNested, "ApiStarter.java").setText(
            "package it.pkg.myentity.nested;\npublic class ApiStarter {}\n", "UTF-8")
    File domainConfig = new File(domain, "config/properties")
    domainConfig.mkdirs()
    new File(domainConfig, "ApplicationProperties.java").setText(
            "package it.pkg.myentity.config.properties;\nclass ApplicationProperties {}\n", "UTF-8")
    File domainConfigSupport = new File(domain, "config/support")
    domainConfigSupport.mkdirs()
    new File(domainConfigSupport, "domain.properties").setText("domain=child\n", "UTF-8")
    new File(domainConfigSupport, "DomainConfig.java").setText(
            "package it.pkg.myentity.config.support;\nclass DomainConfig {}\n", "UTF-8")

    File testJava = new File(sandbox, "src/test/java/it/pkg/myentity")
    testJava.mkdirs()
    new File(testJava, "EntityATest.java").setText("package it.pkg.myentity;\nclass EntityATest {}\n", "UTF-8")
    new File(testJava, "EntityBTest.java").setText("package it.pkg.myentity;\nclass EntityBTest {}\n", "UTF-8")
    File testJavaConfig = new File(testJava, "config")
    testJavaConfig.mkdirs()
    new File(testJavaConfig, "ApplicationPropertiesTest.java").setText(
            "package it.pkg.myentity.config;\nclass ApplicationPropertiesTest {}\n", "UTF-8")
    File testJavaConfigSupport = new File(testJavaConfig, "support")
    testJavaConfigSupport.mkdirs()
    new File(testJavaConfigSupport, "DomainConfigTest.java").setText(
            "package it.pkg.myentity.config.support;\nclass DomainConfigTest {}\n", "UTF-8")

    File testResources = new File(sandbox, "src/test/resources")
    testResources.mkdirs()
    new File(testResources, "application-test.properties").setText("a=1\n", "UTF-8")
    new File(testResources, "application.properties").setText("spring.application.name=child-app\n", "UTF-8")
    new File(testResources, "application.properties").setText("spring.application.name=child-app\n", "UTF-8")

    File contracts = new File(testResources, "contracts")
    contracts.mkdirs()
    new File(contracts, "contract.json").setText('{"package":"it.pkg.myentity","entity_name":"MyEntity"}', "UTF-8")

    return [tmp: tmp, parent: parent, sandbox: sandbox]
}

def run = { Map options = [:], Map<String, String> overrides = [:] ->
    Map fx = fixture(options)
    File root = fx.sandbox
    root.deleteOnExit()
    Map<String, String> flags = new LinkedHashMap<String, String>(baseFlags)
    flags.putAll(overrides)
    return [fixture: fx, output: h.runFull(root, flags)]
}
def errorOf = { Map options = [:], Map<String, String> overrides = [:] ->
    try {
        run(options, overrides)
        return null
    } catch (Throwable t) {
        return (t.message == null) ? t.getClass().name : t.message
    }
}

// ---------------------------------------------------------------------------
// Happy path
// ---------------------------------------------------------------------------
def happy = run([:])
File happyParent = happy.fixture.parent
File happySandbox = happy.fixture.sandbox

check("1.1 the domain tree was copied to the parent package",
        new File(happyParent, "src/main/java/archetype/it/myentity/MyEntity.java").isFile())
check("1.2 the test java tree was copied and relocated to the parent package",
        new File(happyParent, "src/test/java/archetype/it/myentity/EntityATest.java").isFile() &&
                new File(happyParent, "src/test/java/archetype/it/myentity/EntityBTest.java").isFile())
check("1.3 the test resources tree was copied",
        new File(happyParent, "src/test/resources/application-test.properties").isFile())
check("1.4 the contract is namespaced",
        new File(happyParent, "src/test/resources/contracts/myentity/contract.json").isFile())
check("1.4.1 the copied java assumes the parent package",
        new File(happyParent, "src/main/java/archetype/it/myentity/MyEntity.java")
                .getText("UTF-8").contains("package archetype.it.myentity;"))
check("1.4.2 the contract package is rewritten",
        new File(happyParent, "src/test/resources/contracts/myentity/contract.json")
                .getText("UTF-8").contains('"package":"archetype.it.myentity"'.toString()))
check("1.5 the old contract path is not used by the copy",
        !new File(happyParent, "src/test/resources/contracts/contract.json").exists())
def copiedDomainConfig = new File(happyParent, "src/main/java/archetype/it/myentity/config/support/DomainConfig.java")
def copiedDomainConfigTest = new File(happyParent, "src/test/java/archetype/it/myentity/config/support/DomainConfigTest.java")
check("1.6 the child config files are copied",
        new File(happyParent, "src/main/java/archetype/it/myentity/config/support/domain.properties").isFile())
check("1.6.1 the child config class is copied and package-rewritten",
        copiedDomainConfig.isFile() &&
                copiedDomainConfig.getText("UTF-8").contains("package archetype.it.myentity.config.support;"))
check("1.6.2 the child ApiStarter at the domain root is not copied",
        !new File(happyParent, "src/main/java/archetype/it/myentity/ApiStarter.java").exists())
check("1.6.3 the child ApiStarter in a nested package is not copied",
        !new File(happyParent, "src/main/java/archetype/it/myentity/nested/ApiStarter.java").exists())
check("1.7 the child config tests are copied",
        new File(happyParent, "src/test/java/archetype/it/myentity/config/ApplicationPropertiesTest.java").isFile())
check("1.7.1 the child config test in a subfolder is copied and package-rewritten",
        copiedDomainConfigTest.isFile() &&
                copiedDomainConfigTest.getText("UTF-8").contains("package archetype.it.myentity.config.support;"))
check("1.8 the parent test-resource identity is preserved",
        new File(happyParent, "src/test/resources/application.properties")
                .getText("UTF-8").contains("parent-app"))
check("1.8 the parent test-resource identity is preserved",
        new File(happyParent, "src/test/resources/application.properties")
                .getText("UTF-8").contains("parent-app"))
check("1.6 the sandbox was removed", !happySandbox.exists())
check("1.7 the lock was removed", !new File(happyParent, ".archetype-domain-child.lock").exists())
check("1.8 the journal was removed", !new File(happyParent, ".archetype-domain-child.journal").exists())
check("1.9 the report carries the child tokens",
        happy.output.contains("moduleType=domain-child") &&
                happy.output.contains("targets=domain,test-java,test-resources,contract") &&
                happy.output.contains("fileCount=") &&
                happy.output.contains("lockRemoved=true") &&
                happy.output.contains("journalRemoved=true") &&
                happy.output.contains("manualSteps="))

// ---------------------------------------------------------------------------
// MOD-01: no pom above the sandbox
// ---------------------------------------------------------------------------
String e01 = errorOf([withParent: false])
check("2.1 no parent pom aborts with MOD-01", e01 != null && e01.contains("MOD-01"))

// ---------------------------------------------------------------------------
// MOD-02: the first pom is not domain-root
// ---------------------------------------------------------------------------
String e02 = errorOf([withMarker: false])
check("3.1 a non domain-root parent aborts with MOD-02", e02 != null && e02.contains("MOD-02"))

// ---------------------------------------------------------------------------
// MOD-04: the target domain directory already exists
// ---------------------------------------------------------------------------
Map fx04 = fixture()
new File(fx04.parent, "src/main/java/archetype/it/myentity").mkdirs()
String e04 = null
try {
    Map<String, String> flags = new LinkedHashMap<String, String>(baseFlags)
    h.runFull(fx04.sandbox, flags)
} catch (Throwable t) {
    e04 = t.message
}
check("4.1 an existing target domain dir aborts with MOD-04", e04 != null && e04.contains("MOD-04"))

// ---------------------------------------------------------------------------
// MOD-05: invalid sandbox name (and the invalid sandbox is not touched)
// ---------------------------------------------------------------------------
Map fx05 = fixture([sandboxName: "not-a-sandbox"])
String e05 = null
try {
    Map<String, String> flags = new LinkedHashMap<String, String>(baseFlags)
    h.runFull(fx05.sandbox, flags)
} catch (Throwable t) {
    e05 = t.message
}
check("5.1 an invalid sandbox name aborts with MOD-05", e05 != null && e05.contains("MOD-05"))
check("5.2 the invalid sandbox is not removed", fx05.sandbox.exists())

// ---------------------------------------------------------------------------
// MOD-07: a foreign lock is preserved
// ---------------------------------------------------------------------------
Map fx07 = fixture()
File lock07 = new File(fx07.parent, ".archetype-domain-child.lock")
lock07.setText("owner=other-execution\n", "UTF-8")
String e07 = null
try {
    Map<String, String> flags = new LinkedHashMap<String, String>(baseFlags)
    h.runFull(fx07.sandbox, flags)
} catch (Throwable t) {
    e07 = t.message
}
check("6.1 an active foreign lock aborts with MOD-07", e07 != null && e07.contains("MOD-07"))
check("6.2 the foreign lock is preserved", lock07.isFile() &&
        lock07.getText("UTF-8").contains("owner=other-execution"))

// ---------------------------------------------------------------------------
// MOD-08: orphan journal
// ---------------------------------------------------------------------------
Map fx08 = fixture()
File journal08 = new File(fx08.parent, ".archetype-domain-child.journal")
journal08.setText("state=open\nowner=previous-execution\nfile=x\n", "UTF-8")
String e08 = null
try {
    Map<String, String> flags = new LinkedHashMap<String, String>(baseFlags)
    h.runFull(fx08.sandbox, flags)
} catch (Throwable t) {
    e08 = t.message
}
check("7.1 an orphan journal aborts with MOD-08", e08 != null && e08.contains("MOD-08"))
check("7.2 the orphan journal is preserved", journal08.isFile())

// ---------------------------------------------------------------------------
// MOD-09: the sandbox cannot be removed
// ---------------------------------------------------------------------------
Map fx09 = fixture()
File lockedFile = new File(fx09.sandbox, "keep-open.bin")
lockedFile.setText("x", "UTF-8")
String e09 = null
def handle = new RandomAccessFile(lockedFile, "rw")
try {
    Map<String, String> flags = new LinkedHashMap<String, String>(baseFlags)
    h.runFull(fx09.sandbox, flags)
} catch (Throwable t) {
    e09 = t.message
} finally {
    handle.close()
}
check("8.1 a failed sandbox removal aborts with MOD-09", e09 != null && e09.contains("MOD-09"))
check("8.2 the sandbox remains for manual removal", fx09.sandbox.exists())

// ---------------------------------------------------------------------------
// MOD-12: the src/test tree flag is off
// ---------------------------------------------------------------------------
String e12 = errorOf([:], [enable_folder_src_test_java: "false"])
check("9.1 enable_folder_src_test_java=false aborts with MOD-12", e12 != null && e12.contains("MOD-12"))

// ---------------------------------------------------------------------------
// Journal entry format: target, action, hash and result (FR-007)
// ---------------------------------------------------------------------------
File journalProbe = File.createTempFile("journal-probe-", ".txt")
journalProbe.deleteOnExit()
File journalSnippet = new File("src/main/resources/META-INF/archetype_post_generate_snippets/snippet-25-module-child-journal.groovy")
def probeBinding = new Binding()
new GroovyShell(this.class.classLoader, probeBinding).evaluate(
        "import java.nio.file.Path\n" + journalSnippet.getText("UTF-8") + "\n" +
                "moduleChildJournalAppend(new File('" + journalProbe.absolutePath.replace('\\', '/') +
                "').toPath(), 'file', 'target.txt', 'abc123', 'created')\n")
String journalLine = journalProbe.getText("UTF-8").trim()
check("10.1 the journal entry records target, action, hash and result",
        journalLine.startsWith("file=target.txt") &&
                journalLine.contains("hash=abc123") &&
                journalLine.contains("result=created"))



println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")