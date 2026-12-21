/**
 * Contract test for the TEMPLATES folder of the recomposed procedure.
 *
 * Folder 12 carries exactly the six JSON templates. The map lists them in
 * rows 44-49, after the 43 execution documents.
 *
 * Proves names, counts, the index rows 44-49, the source/target mirror and the
 * six contract suites registered in the runner.
 */
def procedure = new File("src/main/resources/llm-maven-flags-inference")
def packaged = new File("target/classes/llm-maven-flags-inference")
def index = new File(procedure, "01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md")
def suitesDir = new File("src/test/archetype-post-generate")
def runner = new File("src/test/groovy/run-archetype-post-generate-tests.groovy")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}
def filesOf = { File root ->
    def out = []
    if (root.isDirectory()) root.eachFileRecurse { File f -> if (f.isFile()) out << f }
    out
}

def folderName = "12-templates-de-contrato"
def folder = new File(procedure, folderName)
def expected = [
        "01-schema-contrato.json",
        "02-contrato-plano.json",
        "03-contrato-objetos-aninhados.json",
        "04-contrato-enums.json",
        "05-contrato-tipos-do-projeto.json",
        "06-contrato-attributes-explicito.json"
]
def categories = [
        "01-entrada-e-mapa-do-procedimento", "02-resolucao-das-entradas-do-spec", "03-preparacao-do-agente",
        "04-classificacao-e-identidade-do-contrato", "05-gerenciamento-de-modulos",
        "06-coordenadas-e-destino-da-geracao", "07-atributos-e-tipos-do-contrato",
        "08-decisao-e-materializacao-do-contrato", "09-montagem-do-comando-maven",
        "10-relato-do-contrato", "11-execucao-e-relatorio-final", folderName,
        "13-referencias-normativas-do-procedimento"
]

def allSource = filesOf(procedure)
def allPackaged = filesOf(packaged)
def indexText = index.isFile() ? index.getText("UTF-8") : ""
def runnerText = runner.isFile() ? runner.getText("UTF-8") : ""
def distribution = categories.collect { filesOf(new File(procedure, it)).size() }

// ---------------------------------------------------------------------------
// 1. Structure and counts
// ---------------------------------------------------------------------------
check("1.1 source procedure carries 54 files: ${allSource.size()}", allSource.size() == 54)
check("1.2 source carries 48 Markdown and 6 JSON",
        allSource.count { it.name.endsWith(".md") } == 48 && allSource.count { it.name.endsWith(".json") } == 6)
check("1.3 the templates subfolder is ${folderName}", folder.isDirectory())
check("1.4 the distribution is 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5: ${distribution}",
        distribution == [2, 6, 2, 3, 4, 3, 10, 4, 2, 2, 5, 6, 5])
check("1.5 folder 12 carries 6 files: ${filesOf(folder).size()}", filesOf(folder).size() == 6)
check("1.6 target/classes mirrors 54 files: ${allPackaged.size()}", allPackaged.size() == 54)
check("1.7 target/classes mirrors folder 12",
        filesOf(new File(packaged, folderName)).collect { it.name }.sort() == expected.sort())

// ---------------------------------------------------------------------------
// 2. Names, numeral and extension
// ---------------------------------------------------------------------------
check("2.1 folder 12 carries the expected names",
        filesOf(folder).collect { it.name }.sort() == expected.sort())
check("2.2 every name keeps the numeral and the .json extension",
        filesOf(folder).every { it.name ==~ /^0[1-6]-[a-z0-9-]+\.json$/ })
check("2.3 the schema keeps its name", new File(folder, expected[0]).isFile())

// ---------------------------------------------------------------------------
// 3. Index: rows 44-49, paths and category
// ---------------------------------------------------------------------------
def rows = indexText.readLines().findAll { it ==~ /^\| \d+ \|.*/ }
def expectedPaths = expected.collect { "${folderName}/${it}" }
check("3.1 index carries 54 rows: ${rows.size()}", rows.size() == 54)
check("3.2 rows 44-49 carry the expected paths",
        rows.size() == 54 && (0..5).every { int i ->
            rows[43 + i].startsWith("| ${44 + i} |") && rows[43 + i].contains(expectedPaths[i])
        })
check("3.3 rows 44-49 carry the template-de-contrato category",
        rows.size() == 54 && (0..5).every { int i -> rows[43 + i].contains("template de contrato") })
check("3.4 index is the single source of the global order",
        indexText.contains("única fonte da ordem global"))

// ---------------------------------------------------------------------------
// 4. The six contract suites
// ---------------------------------------------------------------------------
def suiteNames = [
        "BuildArtifactsTest.groovy",
        "PathRenameContractTest.groovy",
        "FileRenameContractTest.groovy",
        "ProcedureContractTest.groovy",
        "ContractRuleRenameContractTest.groovy",
        "ProcedureEntryRenameContractTest.groovy"
]
check("4.1 the six contract suites exist", suiteNames.every { new File(suitesDir, it).isFile() })
check("4.2 the runner registers the six contract suites", suiteNames.every { runnerText.contains(it) })
check("4.3 the runner registers this suite", runnerText.contains("ContractTemplateRenameContractTest.groovy"))

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
