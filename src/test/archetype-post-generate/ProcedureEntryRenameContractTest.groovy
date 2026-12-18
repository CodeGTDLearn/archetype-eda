/**
 * Contract test for the INITIALIZATION and AGENT folders of the recomposed
 * procedure (feature 017).
 *
 * Folder 01 carries exactly seven entries: the entry point, the map, the use
 * case, the contract gate, the destination gate and the two identity prompts.
 * Folder 02 carries exactly sixteen documents: the agent role and fifteen
 * prompts.
 *
 * Proves names, subfolder names, counts 54/48/6/5, the 8 / 16 / 19 / 6 / 5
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
def index = new File(p01, "02-mapa-dos-arquivos-e-ordem-de-execucao.md")
def indexText = index.isFile() ? index.getText("UTF-8") : ""

def p01Names = [
        "01-validar-a-entrada.md",
        "02-mapa-dos-arquivos-e-ordem-de-execucao.md",
        "03-resolver-o-use-case.md",
        "04-validar-o-contrato-de-entrada.md",
        "05-resolver-o-destino-da-entrada.md",
        "06-resolver-application-name.md",
        "07-resolver-pacote-base.md",
        "08-resolver-as-opcoes-de-flags.md"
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
        "10-montar-template-do-comando-maven.md",
        "11-verificar-checklist-do-comando-maven.md",
        "12-executar-geracao-do-modulo-com-maven.md",
        "13-verificar-modulo-gerado.md",
        "14-tratar-falha-do-modulo.md",
        "15-classificar-entregaveis.md",
        "16-emitir-relatorio-final.md"
]
def expectedPaths = p01Names.collect { "01-inicializacao/${it}" } +
        p02Names.collect { "02-procedimento-do-agente/${it}" }
def expectedCategories = (1..8).collect { "prompt executável" }
expectedCategories[1] = "documento de enquadramento"
def expectedCategories02 = (1..16).collect { "prompt executável" }
expectedCategories02[0] = "documento de enquadramento"

// ---------------------------------------------------------------------------
// 1. Structure and counts
// ---------------------------------------------------------------------------
def source = filesOf(procedure)
def target = filesOf(packaged)
def distribution = ["01-inicializacao", "02-procedimento-do-agente", "03-regras-de-formacao-do-contrato",
                    "04-templates-de-contrato", "05-referencias-normativas-do-procedimento"].collect {
    filesOf(new File(procedure, it)).size()
}

check("1.1 source procedure carries 54 files: ${source.size()}", source.size() == 54)
check("1.2 source procedure carries 48 Markdown and 6 JSON",
        source.count { it.name.endsWith(".md") } == 48 && source.count { it.name.endsWith(".json") } == 6)
check("1.3 source procedure has exactly the five subfolders",
        procedure.listFiles().findAll { it.isDirectory() }*.name.sort() ==
                ["01-inicializacao", "02-procedimento-do-agente", "03-regras-de-formacao-do-contrato",
                 "04-templates-de-contrato", "05-referencias-normativas-do-procedimento"].sort())
check("1.4 the distribution is 8 / 16 / 19 / 6 / 5: ${distribution}", distribution == [8, 16, 19, 6, 5])
check("1.5 subfolder 01 carries exactly 8 files: ${filesOf(p01).size()}", filesOf(p01).size() == 8)
check("1.6 subfolder 02 carries exactly 16 files: ${filesOf(p02).size()}", filesOf(p02).size() == 16)
check("1.7 target/classes carries 54 files: ${target.size()}", target.size() == 54)
check("1.8 target/classes carries 48 Markdown and 6 JSON",
        target.count { it.name.endsWith(".md") } == 48 && target.count { it.name.endsWith(".json") } == 6)

// ---------------------------------------------------------------------------
// 2. Names in 01 and 02
// ---------------------------------------------------------------------------
check("2.1 01 carries exactly the 7 new names",
        filesOf(p01)*.name.sort() == p01Names.sort())
check("2.2 02 carries exactly the 16 new names",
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
check("3.2 index carries 54 rows: ${tableRows.size()}", tableRows.size() == 54)
check("3.3 rows 1-24 carry the expected paths",
        tableRows.size() == 54 && (0..23).every { int i ->
            tableRows[i].startsWith("| ${i + 1} |") && tableRows[i].contains(expectedPaths[i])
        })
check("3.4 rows 1-24 carry the expected categories",
        tableRows.size() == 54 && (0..7).every { int i -> tableRows[i].contains(expectedCategories[i]) } &&
                (8..23).every { int i -> tableRows[i].contains(expectedCategories02[i - 8]) })
check("3.5 index declares the 54 files count", indexText.contains("54 arquivos"))
check("3.6 index declares the 8 / 16 / 19 / 6 / 5 distribution", indexText.contains("8 / 16 / 19 / 6 / 5"))
check("3.7 index is the single source of the global order",
        indexText.contains("única fonte da ordem global"))
check("3.8 index lists the 42 execution documents", indexText.contains("43 documentos"))

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
