/**
 * Behavior gate for the PARTIAL post-processor.
 *
 * Proves the fragment semantics with a real target tree:
 *   - the minimal POM carries no module section;
 *   - the contract folder has a single derivation;
 *   - generator-03 persists, preserves and skips;
 *   - generator-04 emits the schema tests only for a persisted contract;
 *   - snippet-20 keeps or removes the contract package;
 *   - the partial-feature fixture produces the expected tree and counts.
 *
 * Run from repo root:
 *   groovy src/test/archetype-post-generate/PartialPostProcessorBehaviorTest.groovy
 */
def h = new GroovyClassLoader(this.class.classLoader)
        .parseClass(new File("src/test/archetype-post-generate/PartialHarness.groovy")).newInstance()

int failures = 0
def check = { String n, boolean c -> if (c) { println "PASS: ${n}" } else { println "FAIL: ${n}"; failures++ } }

def contractSource = File.createTempFile("partial-behavior-", ".json")
contractSource.deleteOnExit()
contractSource.setText('{"entityName":"Produto","attributes":[{"name":"id","value":1},{"name":"nome","value":"Caneta"}]}', "UTF-8")

def props = [
        entity_name                    : "Produto",
        entity_package_name            : "produto",
        enable_custom_entity_attributes: "true",
        custom_entity_attributes_list  : "Long:id,String:nome",
        entity_contract_file_path      : contractSource.absolutePath
]

// ---------------------------------------------------------------------------
// 1) Minimal POM: only modelVersion, coordinates and packaging
// ---------------------------------------------------------------------------
def templatePom = h.template("pom.xml")
def pomText = templatePom.isFile() ? templatePom.getText("UTF-8") : ""
check("1.1 the partial template pom exists", templatePom.isFile())
check("1.2 the pom carries modelVersion, coordinates and packaging",
        pomText.contains("<modelVersion>4.0.0</modelVersion>") &&
                pomText.contains('${groupId}') && pomText.contains('${artifactId}') &&
                pomText.contains('${version}') && pomText.contains("<packaging>jar</packaging>"))
def forbiddenSections = ["<parent>", "<dependencies>", "<dependencyManagement>", "<build>",
                         "<properties>", "<profiles>", "<reporting>", "<modules>", "<repositories>"]
def leaked = forbiddenSections.findAll { pomText.contains(it) }
check("1.3 the partial pom carries no module section: ${leaked}", leaked.isEmpty())
check("1.4 the partial has no application template (no ApiStarter, no application.yml)",
        !h.template("src/main/java/__entity_package_name__/ApiStarter.java").exists() &&
                !h.template("src/main/resources/application.yml").exists())

// ---------------------------------------------------------------------------
// 2) One derivation, used by the three consumers
// ---------------------------------------------------------------------------
def derivationDeclarations = []
def bodyFiles = new File("feature-archetype/src/main/resources/META-INF/archetype_post_generate_body")
        .listFiles().findAll { it.isFile() && it.name.endsWith(".groovy") }
def fragmentFiles = bodyFiles + h.assets("variables") + h.assets("generators") + h.assets("snippets")
fragmentFiles.each { File f ->
    (f.getText("UTF-8") =~ /def\s+Path\s+resolveContractFolder\s*\(/).each { derivationDeclarations << f.name }
}
check("2.1 resolveContractFolder is declared exactly once: ${derivationDeclarations}",
        derivationDeclarations == ["body-14-java-source-functions.groovy"])
check("2.2 generator-03 uses the shared derivation",
        h.generator("generator-03-entity_contract_file_path.groovy").getText("UTF-8")
                .contains("resolveContractFolder(srcTestResources"))
check("2.3 generator-04 uses the shared derivation",
        h.generator("generator-04-contract_schema_tests.groovy").getText("UTF-8")
                .contains("resolveContractFolder(srcTestResources"))
check("2.4 snippet-20 uses the shared derivation",
        h.snippet("snippet-20-contract_schema_test.groovy").getText("UTF-8")
                .contains("resolveContractFolder(srcTestJava"))
def manualHits = fragmentFiles.findAll { File f ->
    String text = f.getText("UTF-8")
    text.contains('resolve("contracts")') || text.contains("src/test/resources/contracts")
}.collect { it.name }
check("2.5 no fragment builds the contract folder by hand: ${manualHits}", manualHits.isEmpty())

// ---------------------------------------------------------------------------
// 3) generator-03: persist, preserve, skip
// ---------------------------------------------------------------------------
def appPersist = h.newApplication("app", "it.app")
def persisted = h.run(appPersist, props)
def contractTarget = new File(appPersist, "src/test/resources/it/app/produto/contract/contract.json")
check("3.1 generator-03 persists the contract", persisted.ok && contractTarget.isFile())
check("3.2 the persisted contract is byte-identical",
        contractTarget.isFile() && contractTarget.getText("UTF-8") == contractSource.getText("UTF-8"))

def appPreserve = h.newApplication("app", "it.app")
def preserved = new File(appPreserve, "src/test/resources/it/app/produto/contract/contract.json")
h.seed(appPreserve, "src/test/resources/it/app/produto/contract/contract.json", '{"entityName":"KEEP"}')
def preserveRun = h.run(appPreserve, props)
check("3.3 generator-03 does not overwrite an existing contract",
        preserveRun.ok && preserved.getText("UTF-8") == '{"entityName":"KEEP"}')
check("3.4 the preservation is reported", preserveRun.log.contains("preserved existing contract"))

def appNone = h.newApplication("app", "it.app")
def noneRun = h.run(appNone, props + [entity_contract_file_path: "none"])
check("3.5 flag=none persists nothing",
        noneRun.ok && !new File(appNone, "src/test/resources/it/app/produto/contract/contract.json").exists())
check("3.6 flag=none is reported", noneRun.log.contains("flag absent"))

def appMissing = h.newApplication("app", "it.app")
def missingRun = h.run(appMissing, props + [entity_contract_file_path: "does-not-exist.json"])
check("3.7 a missing source persists nothing",
        missingRun.ok && !new File(appMissing, "src/test/resources/it/app/produto/contract/contract.json").exists())
check("3.8 a missing source is reported", missingRun.log.contains("source not found"))

// ---------------------------------------------------------------------------
// 4) generator-04: only with a persisted contract
// ---------------------------------------------------------------------------
def expectedSchema = ["SimpleAttributeFieldsTest.java", "NoExtraEntityFieldTest.java",
                      "ContractRoundTripTest.java", "SavedContractMatchesGeneratedModelTest.java",
                      "ContractTypeMappingTest.java"]
def schemaFolder = new File(appPersist, "src/test/java/it/app/produto/contract")
def schemaFiles = schemaFolder.listFiles()?.findAll { it.isFile() && it.name.endsWith(".java") }*.name ?: []
check("4.1 generator-04 emitted the 5 expected schema tests: ${expectedSchema - schemaFiles}",
        schemaFiles.containsAll(expectedSchema))
check("4.2 the schema tests landed in the new package",
        schemaFolder.isDirectory())
def schemaSource = new File(schemaFolder, "SimpleAttributeFieldsTest.java")
check("4.3 the emitted test declares the functional contract package",
        schemaSource.isFile() && schemaSource.getText("UTF-8").contains("package it.app.produto.contract;"))
def noSchema = new File(appNone, "src/test/java/it/app/produto/contract")
check("4.4 generator-04 emits nothing without a contract", !noSchema.exists())

// ---------------------------------------------------------------------------
// 5) snippet-20: keep and remove
// ---------------------------------------------------------------------------
def appKeep = h.newApplication("app", "it.app")
h.seed(appKeep, "src/test/java/it/app/produto/contract/KeepMarker.java",
        "package it.app.produto.contract;\nclass KeepMarker {}\n")
def keepRun = h.run(appKeep, props)
check("5.1 snippet-20 keeps the package when the contract is persisted",
        keepRun.ok && new File(appKeep, "src/test/java/it/app/produto/contract/KeepMarker.java").isFile())
check("5.2 the keep is reported", keepRun.log.contains("kept"))

def appDrop = h.newApplication("app", "it.app")
h.seed(appDrop, "src/test/java/it/app/produto/contract/KeepMarker.java",
        "package it.app.produto.contract;\nclass KeepMarker {}\n")
def dropRun = h.run(appDrop, props + [entity_contract_file_path: "none"])
check("5.3 snippet-20 removes the package when there is no contract",
        dropRun.ok && !new File(appDrop, "src/test/java/it/app/produto/contract").exists())
check("5.4 the removal is reported", dropRun.log.contains("removed"))
check("5.5 only the contract package was removed",
        !new File(appDrop, "src/test/java/it/app/produto/contract").exists() &&
                new File(appDrop, "src/test/java/it/app/produto").isDirectory())

// ---------------------------------------------------------------------------
// 6) The partial-feature fixture
// ---------------------------------------------------------------------------
def fixtureDir = new File("src/test/resources/partial/partial-feature")
def scenarioFile = new File(fixtureDir, "scenario.properties")
def sampleContract = new File(fixtureDir, "sample-contract.json")
def expectedTreeFile = new File(fixtureDir, "expected-tree.txt")
check("6.1 the fixture files exist",
        scenarioFile.isFile() && sampleContract.isFile() && expectedTreeFile.isFile())

def scenario = new Properties()
if (scenarioFile.isFile()) {
    scenarioFile.withInputStream { scenario.load(it) }
}
def basePackage = "it.e2e"
def fixtureProps = [
        package                          : basePackage,
        entity_name                      : scenario.getProperty("partial.entity"),
        entity_package_name              : scenario.getProperty("partial.package"),
        enable_custom_entity_attributes  : scenario.getProperty("partial.enable_custom_entity_attributes"),
        custom_entity_attributes_list    : scenario.getProperty("partial.custom_entity_attributes_list"),
        custom_entity_attribute_imports  : scenario.getProperty("partial.custom_entity_attribute_imports"),
        contract_enum_definitions        : scenario.getProperty("partial.contract_enum_definitions"),
        contract_nested_type_definitions : scenario.getProperty("partial.contract_nested_type_definitions"),
        entity_contract_file_path        : new File(fixtureDir, scenario.getProperty("partial.entity_contract_file_path", "")).absolutePath,
        enable_lombok_support            : scenario.getProperty("partial.enable_lombok_support")
]
check("6.2 the fixture declares the 9 partial options",
        fixtureProps.values().every { it != null } &&
                fixtureProps.findAll { it.key != "package" }.size() == 9)

def appFixture = h.newApplication("app-clientes", basePackage)
h.seed(appFixture, "src/main/java/it/e2e/cliente/Cliente.java",
        "package it.e2e.cliente;\npublic class Cliente {\n}\n")
def apiStarter = new File(appFixture, "src/main/java/it/e2e/ApiStarter.java")
def pomBefore = new File(appFixture, "pom.xml")
def apiBefore = h.hash(apiStarter)
def pomBeforeHash = h.hash(pomBefore)
def fixtureRun = h.run(appFixture, fixtureProps)
check("6.3 the fixture generation succeeds", fixtureRun.ok)
def expectedPaths = expectedTreeFile.readLines("UTF-8")
        .collect { it.trim() }
        .findAll { it }
        .collect { it.replace("<base>", basePackage.replace('.', '/')) }
def missingPaths = expectedPaths.findAll { String relative -> !new File(appFixture, relative).isFile() }
check("6.4 every expected path exists: ${missingPaths}", missingPaths.isEmpty())
check("6.5 the fixture produces 4 main files",
        new File(appFixture, "src/main/java/it/e2e/produto")
                .listFiles()?.findAll { it.isFile() && it.name.endsWith(".java") }?.size() == 4)
check("6.6 the fixture produces the 10 fixed contract files",
        new File(appFixture, "src/test/java/it/e2e/produto/contract")
                .listFiles()?.count { it.isFile() && h.CONTRACT_MODELS.contains(it.name) } == 10)
check("6.7 the fixture produces exactly 1 contract",
        new File(appFixture, "src/test/resources/it/e2e/produto/contract").listFiles()?.count {
            it.isFile() && it.name == "contract.json"
        } == 1)
check("6.8 the fixture adds exactly 1 new feature package",
        new File(appFixture, "src/main/java/it/e2e").listFiles()
                .findAll { it.isDirectory() }*.name.sort() == ["cliente", "produto"])
check("6.9 the partial does not create an application or a pom",
        h.hash(pomBefore) == pomBeforeHash && h.hash(apiStarter) == apiBefore)
check("6.10 the existing shell file is untouched",
        new File(appFixture, "src/main/java/it/e2e/cliente/Cliente.java").getText("UTF-8") ==
                "package it.e2e.cliente;\npublic class Cliente {\n}\n")
check("6.11 the sentinel never becomes a folder",
        !new File(appFixture.parentFile, "__eda_partial_sentinel__").exists())

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
