/**
 * Contract test for the ENTRY, INPUT, PREPARATION and IDENTITY categories of
 * the recomposed procedure.
 *
 * Category 01 carries the entry point and the map (2 files).
 * Category 02 carries the six spec-entry prompts (6 files).
 * Category 03 carries the agent role and the archetype/catalog loader (2 files).
 *
 * Proves names, subfolder names, counts 54/48/6, the 13-category distribution,
 * index order and roles, the single source of the order and the source/target
 * mirror.
 */
def procedure = new File("src/main/resources/llm-maven-flags-inference")
def packaged = new File("target/classes/llm-maven-flags-inference")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}
def filesOf = { File root ->
    def out = []
    if (root.isDirectory()) root.eachFileRecurse { File f -> if (f.isFile()) out << f }
    out
}

def categories = [
        "01-entrada-e-mapa-do-procedimento", "02-resolucao-das-entradas-do-spec", "03-preparacao-do-agente",
        "04-classificacao-e-identidade-do-contrato", "05-gerenciamento-de-modulos",
        "06-coordenadas-e-destino-da-geracao", "07-atributos-e-tipos-do-contrato",
        "08-decisao-e-materializacao-do-contrato", "09-montagem-do-comando-maven",
        "10-relato-do-contrato", "11-execucao-e-relatorio-final", "12-templates-de-contrato",
        "13-referencias-normativas-do-procedimento"
]
def p01 = new File(procedure, "01-entrada-e-mapa-do-procedimento")
def p02 = new File(procedure, "02-resolucao-das-entradas-do-spec")
def p03 = new File(procedure, "03-preparacao-do-agente")
def index = new File(p01, "02-mapa-dos-arquivos-e-ordem-de-execucao.md")
def indexText = index.isFile() ? index.getText("UTF-8") : ""

def p01Names = [
        "01-validar-a-entrada.md",
        "02-mapa-dos-arquivos-e-ordem-de-execucao.md"
]
def p02Names = [
        "01-resolver-o-use-case.md",
        "02-validar-o-contrato-de-entrada.md",
        "03-resolver-o-destino-da-entrada.md",
        "04-resolver-application-name.md",
        "05-resolver-pacote-base.md",
        "06-resolver-as-opcoes-de-flags.md"
]
def p03Names = [
        "01-definir-papel-e-restricoes-do-agente.md",
        "02-localizar-archetype-e-carregar-catalogo.md"
]
def expectedPaths = p01Names.collect { "01-entrada-e-mapa-do-procedimento/${it}" } +
        p02Names.collect { "02-resolucao-das-entradas-do-spec/${it}" } +
        p03Names.collect { "03-preparacao-do-agente/${it}" }

// ---------------------------------------------------------------------------
// 1. Structure and counts
// ---------------------------------------------------------------------------
def source = filesOf(procedure)
def target = filesOf(packaged)
def distribution = categories.collect { filesOf(new File(procedure, it)).size() }

check("1.1 source procedure carries 54 files: ${source.size()}", source.size() == 54)
check("1.2 source procedure carries 48 Markdown and 6 JSON",
        source.count { it.name.endsWith(".md") } == 48 && source.count { it.name.endsWith(".json") } == 6)
check("1.3 source procedure has exactly the thirteen subfolders",
        procedure.listFiles().findAll { it.isDirectory() }*.name.sort() == categories.sort())
check("1.4 the distribution is 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5: ${distribution}",
        distribution == [2, 6, 2, 3, 4, 3, 10, 4, 2, 2, 5, 6, 5])
check("1.5 subfolder 01 carries exactly 2 files: ${filesOf(p01).size()}", filesOf(p01).size() == 2)
check("1.6 subfolder 02 carries exactly 6 files: ${filesOf(p02).size()}", filesOf(p02).size() == 6)
check("1.7 target/classes carries 54 files: ${target.size()}", target.size() == 54)
check("1.8 target/classes carries 48 Markdown and 6 JSON",
        target.count { it.name.endsWith(".md") } == 48 && target.count { it.name.endsWith(".json") } == 6)

// ---------------------------------------------------------------------------
// 2. Names in 01, 02 and 03
// ---------------------------------------------------------------------------
check("2.1 01 carries exactly the 2 expected names",
        filesOf(p01)*.name.sort() == p01Names.sort())
check("2.2 02 carries exactly the 6 expected names",
        filesOf(p02)*.name.sort() == p02Names.sort())
check("2.3 03 carries exactly the 2 expected names",
        filesOf(p03)*.name.sort() == p03Names.sort())
check("2.4 03 carries no prompt-* file", filesOf(p03).every { !it.name.startsWith("prompt-") })
check("2.5 target/classes mirrors the 01 names",
        filesOf(new File(packaged, "01-entrada-e-mapa-do-procedimento"))*.name.sort() == p01Names.sort())
check("2.6 target/classes mirrors the 02 names",
        filesOf(new File(packaged, "02-resolucao-das-entradas-do-spec"))*.name.sort() == p02Names.sort())
check("2.7 target/classes mirrors the 03 names",
        filesOf(new File(packaged, "03-preparacao-do-agente"))*.name.sort() == p03Names.sort())

// ---------------------------------------------------------------------------
// 3. Index: paths, order and roles
// ---------------------------------------------------------------------------
def tableRows = indexText.readLines().findAll { it ==~ /^\| \d+ \|.*/ }
check("3.1 index exists at the new path", index.isFile())
check("3.2 index carries 54 rows: ${tableRows.size()}", tableRows.size() == 54)
check("3.3 rows 1-10 carry the expected paths",
        tableRows.size() == 54 && (0..9).every { int i ->
            tableRows[i].startsWith("| ${i + 1} |") && tableRows[i].contains(expectedPaths[i])
        })
check("3.4 rows 1-10 carry the expected categories",
        tableRows.size() == 54 &&
                tableRows[0].contains("prompt executável") && tableRows[1].contains("documento de enquadramento") &&
                (2..7).every { int i -> tableRows[i].contains("prompt executável") } &&
                tableRows[8].contains("documento de enquadramento") && tableRows[9].contains("prompt executável"))
check("3.5 index declares the 54 files count", indexText.contains("54 arquivos"))
check("3.6 index declares the 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5 distribution",
        indexText.contains("2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5"))
check("3.7 index is the single source of the global order",
        indexText.contains("única fonte da ordem global"))
check("3.8 index lists the 43 execution documents", indexText.contains("43 documentos"))

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
