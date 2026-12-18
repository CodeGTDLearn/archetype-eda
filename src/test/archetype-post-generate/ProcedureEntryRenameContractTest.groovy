/**
 * Contract test for the INITIALIZATION and AGENT folders of the recomposed
 * procedure (feature 017).
 *
 * Folder 01 carries exactly four entries: the entry point, the map and the two
 * identity prompts. Folder 02 carries exactly thirteen documents: the agent
 * role and twelve prompts.
 *
 * Proves names, subfolder names, counts 46/40/6/5, the 4 / 13 / 19 / 6 / 4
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
        "01-mapa-dos-arquivos-e-ordem-de-execucao.md",
        "02-resolver-application-name.md",
        "03-resolver-pacote-base.md"
]
def p02Names = [
        "01-definir-papel-e-restricoes-do-agente.md",
        "02-localizar-archetype-e-carregar-catalogo.md",
        "03-resolver-tipo-de-modulo.md",
        "04-resolver-domain-root.md",
        "05-resolver-domain-child-e-destino-do-dominio.md",
        "06-verificar-sandbox.md",
        "07-emitir-coordenadas-do-pacote-base.md",
        "08-emitir-coordenadas-do-application-name.md",
        "09-emitir-destino-da-geracao.md",
        "10-montar-comando-maven-com-flags-validadas.md",
        "11-executar-geracao-do-modulo-com-maven.md",
        "12-verificar-diretorio-pacote-contrato-e-build.md",
        "13-classificar-entregaveis-e-emitir-relatorio.md"
]
def expectedPaths = p01Names.collect { "01-inicializacao/${it}" } +
        p02Names.collect { "02-procedimento-do-agente/${it}" }
def expectedCategories = ["prompt executável", "documento de enquadramento",
                          "prompt executável", "prompt executável"] +
        (["documento de enquadramento"] + (1..12).collect { "prompt executável" })

// ---------------------------------------------------------------------------
// 1. Structure and counts
// ---------------------------------------------------------------------------
def source = filesOf(procedure)
def target = filesOf(packaged)
def distribution = ["01-inicializacao", "02-procedimento-do-agente", "03-regras-de-formacao-do-contrato",
                    "04-templates-de-contrato", "05-referencias-normativas-do-procedimento"].collect {
    filesOf(new File(procedure, it)).size()
}

check("1.1 source procedure carries 46 files: ${source.size()}", source.size() == 46)
check("1.2 source procedure carries 40 Markdown and 6 JSON",
        source.count { it.name.endsWith(".md") } == 40 && source.count { it.name.endsWith(".json") } == 6)
check("1.3 source procedure has exactly the five subfolders",
        procedure.listFiles().findAll { it.isDirectory() }*.name.sort() ==
                ["01-inicializacao", "02-procedimento-do-agente", "03-regras-de-formacao-do-contrato",
                 "04-templates-de-contrato", "05-referencias-normativas-do-procedimento"].sort())
check("1.4 the distribution is 4 / 13 / 19 / 6 / 4: ${distribution}", distribution == [4, 13, 19, 6, 4])
check("1.5 subfolder 01 carries exactly 4 files: ${filesOf(p01).size()}", filesOf(p01).size() == 4)
check("1.6 subfolder 02 carries exactly 13 files: ${filesOf(p02).size()}", filesOf(p02).size() == 13)
check("1.7 target/classes carries 46 files: ${target.size()}", target.size() == 46)
check("1.8 target/classes carries 40 Markdown and 6 JSON",
        target.count { it.name.endsWith(".md") } == 40 && target.count { it.name.endsWith(".json") } == 6)

// ---------------------------------------------------------------------------
// 2. Names in 01 and 02
// ---------------------------------------------------------------------------
check("2.1 01 carries exactly the 4 new names",
        filesOf(p01)*.name.sort() == p01Names.sort())
check("2.2 02 carries exactly the 13 new names",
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
check("3.2 index carries 46 rows: ${tableRows.size()}", tableRows.size() == 46)
check("3.3 rows 1-17 carry the expected paths",
        tableRows.size() == 46 && (0..16).every { int i ->
            tableRows[i].startsWith("| ${i + 1} |") && tableRows[i].contains(expectedPaths[i])
        })
check("3.4 rows 1-17 carry the expected categories",
        tableRows.size() == 46 && (0..16).every { int i -> tableRows[i].contains(expectedCategories[i]) })
check("3.5 index declares the 46 files count", indexText.contains("46 arquivos"))
check("3.6 index declares the 4 / 13 / 19 / 6 / 4 distribution", indexText.contains("4 / 13 / 19 / 6 / 4"))
check("3.7 index is the single source of the global order",
        indexText.contains("única fonte da ordem global"))
check("3.8 index lists the 36 execution documents", indexText.contains("36 documentos"))

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
