/**
 * Invocation gate for the PARTIAL archetype.
 *
 * Proves the rules that live OUTSIDE the templates:
 *   - the sentinel artifactId never becomes a folder;
 *   - the project root follows the pom.xml rule (artifact, then output dir);
 *   - a package mismatch, a missing src/test/resources and an invalid
 *     entity_package_name fail with a clear message;
 *   - the cleanup removes the 14 files it owns and never a pre-existing file;
 *   - repeating the same name never overwrites a generated file.
 *
 * Run from repo root:
 *   groovy src/test/archetype-post-generate/PartialInvocationGuardTest.groovy
 */
def h = new GroovyClassLoader(this.class.classLoader)
        .parseClass(new File("src/test/archetype-post-generate/PartialHarness.groovy")).newInstance()

int failures = 0
def check = { String n, boolean c -> if (c) { println "PASS: ${n}" } else { println "FAIL: ${n}"; failures++ } }

def sentinel = "__eda_partial_sentinel__"
def contractSource = File.createTempFile("partial-contract-", ".json")
contractSource.deleteOnExit()
contractSource.setText('{"entityName":"Produto","attributes":[{"name":"id","value":1},{"name":"nome","value":"Caneta"}]}', "UTF-8")

def productProps = [
        entity_name                 : "Produto",
        entity_package_name         : "produto",
        enable_custom_entity_attributes: "true",
        custom_entity_attributes_list  : "Long:id,String:nome",
        entity_contract_file_path      : contractSource.absolutePath
]

def modelNames = ["Produto.java", "ProdutoController.java", "ProdutoRepository.java", "ProdutoService.java",
                  "ContractAttributes.java", "ContractJson.java", "ContractKeyDiscardTest.java",
                  "ContractKeyNormalizationTest.java", "ContractKeys.java", "ContractNames.java",
                  "ContractNavigation.java", "EntityFields.java", "MalformedContractTest.java",
                  "TechnicalIdMappingTest.java"]

// ---------------------------------------------------------------------------
// 1) Sentinel and the project-root rule
// ---------------------------------------------------------------------------
check("1.1 the published sentinel is the one the harness uses",
        new File("README.md").getText("UTF-8").contains(sentinel))

def appOk = h.newApplication("app", "it.app")
def ok = h.run(appOk, productProps)
check("1.2 a compatible application is accepted", ok.ok)
check("1.3 the sentinel never becomes a folder",
        !new File(appOk.parentFile, sentinel).exists())
check("1.4 the functionality package was created",
        new File(appOk, "src/main/java/it/app/produto/Produto.java").isFile())
check("1.5 the contract was persisted in the new location",
        new File(appOk, "src/test/resources/it/app/produto/contract/contract.json").isFile())

def outputA = File.createTempDir("partial-root-a-", "")
outputA.deleteOnExit()
def appA = new File(outputA, "app")
appA.mkdirs()
h.seed(appA, "pom.xml", "<project><modelVersion>4.0.0</modelVersion></project>\n")
h.seed(appA, "src/main/java/it/app/ApiStarter.java", "package it.app;\npublic class ApiStarter {}\n")
h.seed(appA, "src/test/resources/.keep", "")
def ruleA = h.runInvocation(outputA, "app", productProps)
check("1.6 rule 1: the artifact folder with pom.xml is the root",
        ruleA.projectRoot == appA && ruleA.ok)

def outputB = File.createTempDir("partial-root-b-", "")
outputB.deleteOnExit()
h.seed(outputB, "pom.xml", "<project><modelVersion>4.0.0</modelVersion></project>\n")
h.seed(outputB, "src/main/java/it/app/ApiStarter.java", "package it.app;\npublic class ApiStarter {}\n")
h.seed(outputB, "src/test/resources/.keep", "")
def ruleB = h.runInvocation(outputB, sentinel, productProps)
check("1.7 rule 2: the output directory with pom.xml is the root",
        ruleB.projectRoot == outputB && ruleB.ok)
check("1.8 rule 2 does not create the sentinel folder",
        !new File(outputB, sentinel).exists())

def outputC = File.createTempDir("partial-root-c-", "")
outputC.deleteOnExit()
def ruleC = h.runInvocation(outputC, "app", productProps)
check("1.9 rule 3: without any pom.xml the artifact folder is the root",
        ruleC.projectRoot == new File(outputC, "app"))
check("1.10 rule 3 fails the guard instead of writing outside the application",
        !ruleC.ok && ruleC.error.message.contains("ApiStarter.java"))

// ---------------------------------------------------------------------------
// 2) Package guard and cleanup
// ---------------------------------------------------------------------------
def appWrong = h.newApplication("app", "it.app")
def beforeWrong = h.treeHashes(appWrong)
def wrong = h.run(appWrong, productProps + [package: "br.com.outro"])
check("2.1 a package mismatch fails", !wrong.ok)
check("2.2 the message names the declared and the informed package",
        wrong.error.message.contains("GUARDA_PARCIAL") &&
                wrong.error.message.contains("it.app") &&
                wrong.error.message.contains("br.com.outro"))
check("2.3 the message states the expected action",
        wrong.error.message.contains("Ação esperada") &&
                wrong.error.message.contains("desfeita"))
def wrongLeftovers = modelNames.findAll { String name ->
    new File(appWrong, "src/main/java/br/com/outro/produto/" + name).isFile() ||
            new File(appWrong, "src/test/java/br/com/outro/produto/contract/" + name).isFile()
}
check("2.4 the 14 generated files were removed: ${wrongLeftovers}", wrongLeftovers.isEmpty())
check("2.5 the pre-existing tree is byte-identical",
        h.treeHashes(appWrong) == beforeWrong)

// ---------------------------------------------------------------------------
// 3) Missing src/test/resources guard
// ---------------------------------------------------------------------------
def appNoTests = h.newApplication("app", "it.app", false)
h.seed(appNoTests, "src/main/java/it/app/produto/Existing.java", "package it.app.produto;\nclass Existing {}\n")
h.seed(appNoTests, "src/test/java/it/app/produto/contract/ExistingTest.java", "package it.app.produto.contract;\nclass ExistingTest {}\n")
def noTests = h.run(appNoTests, productProps)
check("3.1 a missing src/test/resources fails", !noTests.ok)
check("3.2 the message names the missing folder",
        noTests.error.message.contains("src/test/resources") &&
                noTests.error.message.contains("não existe"))
check("3.3 the 14 generated files were removed",
        !new File(appNoTests, "src/main/java/it/app/produto/Produto.java").exists() &&
                !new File(appNoTests, "src/test/java/it/app/produto/contract/ContractJson.java").exists())
check("3.4 a pre-existing main file survives the cleanup",
        new File(appNoTests, "src/main/java/it/app/produto/Existing.java").isFile())
check("3.5 a pre-existing contract file survives the cleanup",
        new File(appNoTests, "src/test/java/it/app/produto/contract/ExistingTest.java").isFile())
check("3.6 src/main/java is never removed",
        new File(appNoTests, "src/main/java").isDirectory())

// ---------------------------------------------------------------------------
// 4) Invalid entity_package_name guard
// ---------------------------------------------------------------------------
def appInvalid = h.newApplication("app", "it.app")
def invalid = h.run(appInvalid, productProps + [entity_package_name: "produto.fiscal"])
check("4.1 a dotted entity_package_name fails", !invalid.ok)
check("4.2 the message carries the rule, the value and the action",
        invalid.error.message.contains('^[a-z][a-z0-9_]*$') &&
                invalid.error.message.contains("produto.fiscal") &&
                invalid.error.message.contains("Ação esperada"))
check("4.3 the dotted folder is not left behind",
        !new File(appInvalid, "src/main/java/it/app/produto.fiscal").exists())
check("4.4 no plain folder is left behind either",
        !new File(appInvalid, "src/main/java/it/app/produto").exists())

// ---------------------------------------------------------------------------
// 5) Repetition with the same name never overwrites
// ---------------------------------------------------------------------------
def appRepeat = h.newApplication("app", "it.app")
def first = h.run(appRepeat, productProps)
check("5.1 the first run succeeds", first.ok)
def firstHashes = h.treeHashes(appRepeat)
def firstContract = new File(appRepeat, "src/test/resources/it/app/produto/contract/contract.json")
def firstContractText = firstContract.getText("UTF-8")
def second = h.run(appRepeat, productProps, false)
check("5.2 the second run fails instead of overwriting", !second.ok)
check("5.3 the failure names the no-overwrite rule",
        second.error.message.contains("refusing to overwrite") ||
                second.error.message.contains("already exists"))
check("5.4 no generated file changed", h.treeHashes(appRepeat) == firstHashes)
check("5.5 the persisted contract stayed byte-identical",
        firstContract.getText("UTF-8") == firstContractText)

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
