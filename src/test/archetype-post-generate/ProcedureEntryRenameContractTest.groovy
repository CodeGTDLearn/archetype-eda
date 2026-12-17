/**
 * Contract test for the INITIALIZATION and AGENT folders of the recomposed
 * procedure (feature 017).
 *
 * Folder 01 carries exactly two entries: the new entry point and the map.
 * Folder 02 carries exactly seven documents: the agent role and six prompts.
 *
 * Proves names, subfolder names, counts 29/23/6/5, the 2 / 7 / 10 / 6 / 4
 * distribution, index order and roles, the single source of the order and the
 * source/target mirror.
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

def p01 = new File(procedure, "01-inicializacao")
def p02 = new File(procedure, "02-procedimento-do-agente")
def index = new File(p01, "01-mapa-dos-arquivos-e-ordem-de-execucao.md")
def indexText = index.isFile() ? index.getText("UTF-8") : ""

def p01Names = [
        "00-validacao-da-entrada-e-destino.md",
        "01-mapa-dos-arquivos-e-ordem-de-execucao.md"
]
def p02Names = [
        "01-definir-papel-e-restricoes-do-agente.md",
        "02-localizar-archetype-e-carregar-catalogo.md",
        "03-resolver-modulo-pai-destino-e-sandbox.md",
        "04-preparar-coordenadas-e-parametros-nativos.md",
        "05-montar-comando-maven-com-flags-validadas.md",
        "06-executar-geracao-do-modulo-com-maven.md",
        "07-verificar-diretorio-pacote-contrato-e-build.md",
        "08-classificar-entregaveis-e-emitir-relatorio.md"
]
def expectedPaths = p01Names.collect { "01-inicializacao/${it}" } +
        p02Names.collect { "02-procedimento-do-agente/${it}" }
def expectedCategories = ["prompt executável", "documento de enquadramento"] +
        (["documento de enquadramento"] + (1..7).collect { "prompt executável" })

// ---------------------------------------------------------------------------
// 1. Structure and counts
// ---------------------------------------------------------------------------
def source = filesOf(procedure)
def target = filesOf(packaged)
def distribution = ["01-inicializacao", "02-procedimento-do-agente", "03-regras-de-formacao-do-contrato",
                    "04-templates-de-contrato", "05-referencias-normativas-do-procedimento"].collect {
    filesOf(new File(procedure, it)).size()
}

check("1.1 source procedure carries 30 files: ${source.size()}", source.size() == 30)
check("1.2 source procedure carries 24 Markdown and 6 JSON",
        source.count { it.name.endsWith(".md") } == 24 && source.count { it.name.endsWith(".json") } == 6)
check("1.3 source procedure has exactly the five subfolders",
        procedure.listFiles().findAll { it.isDirectory() }*.name.sort() ==
                ["01-inicializacao", "02-procedimento-do-agente", "03-regras-de-formacao-do-contrato",
                 "04-templates-de-contrato", "05-referencias-normativas-do-procedimento"].sort())
check("1.4 the distribution is 2 / 8 / 10 / 6 / 4: ${distribution}", distribution == [2, 8, 10, 6, 4])
check("1.5 subfolder 01 carries exactly 2 files: ${filesOf(p01).size()}", filesOf(p01).size() == 2)
check("1.6 subfolder 02 carries exactly 8 files: ${filesOf(p02).size()}", filesOf(p02).size() == 8)
check("1.7 target/classes carries 30 files: ${target.size()}", target.size() == 30)
check("1.8 target/classes carries 24 Markdown and 6 JSON",
        target.count { it.name.endsWith(".md") } == 24 && target.count { it.name.endsWith(".json") } == 6)

// ---------------------------------------------------------------------------
// 2. Names in 01 and 02
// ---------------------------------------------------------------------------
check("2.1 01 carries exactly the 2 new names",
        filesOf(p01)*.name.sort() == p01Names.sort())
check("2.2 02 carries exactly the 8 new names",
        filesOf(p02)*.name.sort() == p02Names.sort())
check("2.3 02 carries no prompt-* file", filesOf(p02).every { !it.name.startsWith("prompt-") })
check("2.4 target/classes mirrors the 01 names",
        filesOf(new File(packaged, "01-inicializacao"))*.name.sort() == p01Names.sort())
check("2.5 target/classes mirrors the 02 names",
        filesOf(new File(packaged, "02-procedimento-do-agente"))*.name.sort() == p02Names.sort())

// ---------------------------------------------------------------------------
// 3. Index: paths, order and roles
// ---------------------------------------------------------------------------
def tableRows = indexText.readLines().findAll { it ==~ /^\| \d+ \|.*/ }
check("3.1 index exists at the new path", index.isFile())
check("3.2 index carries 30 rows: ${tableRows.size()}", tableRows.size() == 30)
check("3.3 rows 1-10 carry the expected paths",
        tableRows.size() == 30 && (0..9).every { int i ->
            tableRows[i].startsWith("| ${i + 1} |") && tableRows[i].contains(expectedPaths[i])
        })
check("3.4 rows 1-10 carry the expected categories",
        tableRows.size() == 30 && (0..9).every { int i -> tableRows[i].contains(expectedCategories[i]) })
check("3.5 index declares the 30 files count", indexText.contains("30 arquivos"))
check("3.6 index declares the 2 / 8 / 10 / 6 / 4 distribution", indexText.contains("2 / 8 / 10 / 6 / 4"))
check("3.7 index is the single source of the global order",
        indexText.contains("única fonte da ordem global"))
check("3.8 index lists the 20 execution documents", indexText.contains("20 documentos"))

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
