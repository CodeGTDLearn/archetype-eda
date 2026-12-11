/**
 * Domain-child contract: package rewrite, namespaced contract, the 21 classes
 * and the injected failure that triggers the rollback.
 *
 * Assets exercised: generator-07-module-child-package-rewrite.groovy and
 * generator-08-module-child-contract-package.groovy (plus the copy/cleanup
 * snippets of the flow).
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
        enable_docker_support: "false",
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

def parentPom = """<project>
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.0</version>
    </parent>
    <groupId>archetype.it</groupId>
    <artifactId>parent-project</artifactId>
    <version>1.0.0</version>
    <edaModuleType>domain-root</edaModuleType>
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

/** Builds the parent + sandbox with 21 test classes. */
def fixture = { ->
    File tmp = File.createTempDir("domain-contract-", "")
    tmp.deleteOnExit()

    File parent = new File(tmp, "parent")
    parent.mkdirs()
    new File(parent, "pom.xml").setText(parentPom, "UTF-8")

    File sandbox = new File(new File(parent, "target"), "archetype-sandbox-contract")
    File domain = new File(sandbox, "src/main/java/it/pkg/myentity")
    domain.mkdirs()
    new File(domain, "MyEntity.java").setText(
            "package it.pkg.myentity;\n\nimport it.pkg.myentity.nested.Address;\n\npublic class MyEntity {}\n", "UTF-8")

    File testJava = new File(sandbox, "src/test/java/it/pkg/myentity")
    testJava.mkdirs()
    (1..21).each { int index ->
        String name = String.format("T%02dTest", index)
        new File(testJava, name + ".java").setText(
                "package it.pkg.myentity;\n\nclass " + name + " {}\n", "UTF-8")
    }

    File testResources = new File(sandbox, "src/test/resources")
    testResources.mkdirs()
    new File(testResources, "application-test.properties").setText("a=1\n", "UTF-8")

    File contracts = new File(testResources, "contracts")
    contracts.mkdirs()
    new File(contracts, "contract.json").setText(
            '{"package":"it.pkg.myentity","entity_name":"MyEntity","nome":"Maria"}', "UTF-8")

    return [tmp: tmp, parent: parent, sandbox: sandbox]
}

def flagsOf = { Map<String, String> overrides ->
    Map<String, String> flags = new LinkedHashMap<String, String>(baseFlags)
    flags.putAll(overrides)
    return flags
}

// ---------------------------------------------------------------------------
// Happy path: 21 classes, package rewrite, namespaced contract
// ---------------------------------------------------------------------------
Map fx = fixture()
String output = h.runFull(fx.sandbox, flagsOf([:]))
File parentPackageDir = new File(fx.parent, "src/test/java/archetype/it/myentity")

def copiedClasses = parentPackageDir.isDirectory()
        ? parentPackageDir.listFiles().findAll { it.isFile() && it.name.endsWith(".java") }
        : []
check("1.1 the 21 classes are copied into the parent package tree", copiedClasses.size() == 21)
check("1.2 every copied class assumes the parent package",
        copiedClasses.every { it.getText("UTF-8").contains("package archetype.it.myentity;") })
check("1.3 the domain class assumes the parent package",
        new File(fx.parent, "src/main/java/archetype/it/myentity/MyEntity.java")
                .getText("UTF-8").contains("package archetype.it.myentity;"))
check("1.4 the domain import is rewritten",
        new File(fx.parent, "src/main/java/archetype/it/myentity/MyEntity.java")
                .getText("UTF-8").contains("import archetype.it.myentity.nested.Address;"))
boolean keptSandboxPackage = false
new File(fx.parent, "src/test/java/archetype/it/myentity").eachFileRecurse { File entry ->
    if (entry.isFile() && entry.name.endsWith(".java") && entry.getText("UTF-8").contains("package it.pkg")) {
        keptSandboxPackage = true
    }
}
check("1.5 no copied class keeps the sandbox package", !keptSandboxPackage)

File contract = new File(fx.parent, "src/test/resources/contracts/myentity/contract.json")
check("2.1 the contract is at the namespaced path", contract.isFile())
check("2.2 the contract package is rewritten",
        contract.getText("UTF-8").contains('"package":"archetype.it.myentity"'.toString()))
check("2.3 the business values are preserved", contract.getText("UTF-8").contains('"nome":"Maria"'))
check("2.4 the old contract path does not exist",
        !new File(fx.parent, "src/test/resources/contracts/contract.json").exists())
check("3.1 the report carries the contract path",
        output.contains("contractPath=") && output.contains("contracts"))
check("3.2 the report carries the sandbox, lock and journal tokens",
        output.contains("sandboxPath=") && output.contains("lockRemoved=true") &&
                output.contains("journalRemoved=true"))
check("3.3 the report lists the manual steps", output.contains("manualSteps="))

// ---------------------------------------------------------------------------
// Injected failure: the relocation target already exists -> MOD-06 -> rollback
// ---------------------------------------------------------------------------
Map fxFail = fixture()
File conflict = new File(fxFail.parent, "src/test/java/archetype/it/myentity/T21Test.java")
conflict.parentFile.mkdirs()
conflict.setText("package other;\nclass T21Test {}\n", "UTF-8")

String failure = null
try {
    h.runFull(fxFail.sandbox, flagsOf([:]))
} catch (Throwable t) {
    failure = t.message
}

check("4.1 the injected conflict aborts with MOD-06", failure != null && failure.contains("MOD-06"))
check("4.2 the rollback removes the copied domain tree",
        !new File(fxFail.parent, "src/main/java/archetype/it/myentity").exists())
check("4.3 the rollback removes the copied test classes",
        !new File(fxFail.parent, "src/test/java/archetype/it/myentity/T01Test.java").exists())
check("4.4 the pre-existing conflict file is preserved",
        conflict.isFile() && conflict.getText("UTF-8").contains("package other;"))
check("4.5 the rollback removes the namespaced contract",
        !new File(fxFail.parent, "src/test/resources/contracts/myentity/contract.json").exists())
check("4.6 the lock and the journal are removed after the abort",
        !new File(fxFail.parent, ".archetype-domain-child.lock").exists() &&
                !new File(fxFail.parent, ".archetype-domain-child.journal").exists())
check("4.7 the sandbox is removed after the abort", !fxFail.sandbox.exists())

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")