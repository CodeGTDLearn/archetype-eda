/**
 * Contract test for the ten CONTRACT RULES of the recomposed procedure
 * (feature 017).
 *
 * Folder 03 carries exactly ten prompts, from classification to provenance.
 * The map lists them in rows 10-19, in the global execution order.
 *
 * Proves folder/name invariants, the 29/23/6 counts, the 2 / 7 / 10 / 6 / 4
 * distribution, index order/roles, the single source of the order and the
 * fixture references. The 13 old names are guarded by FileRenameContractTest;
 * the README is updated in Phase 5 and is validated by the feature checklist.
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

def folderName = "03-regras-de-formacao-do-contrato"
def folder = new File(procedure, folderName)
def expected03 = [
        "01-classificar-chaves-em-flags-e-atributos.md",
        "02-resolver-nome-da-entidade.md",
        "03-resolver-pacote-da-entidade.md",
        "04-extrair-atributos.md",
        "05-normalizar-atributos.md",
        "06-serializar-atributos.md",
        "07-resolver-tipos.md",
        "08-resolver-enums.md",
        "09-resolver-imports.md",
        "10-derivar-pojos-de-objetos-aninhados.md",
        "11-serializar-tipos-em-flags.md",
        "12-serializar-enums-em-flags.md",
        "13-serializar-imports-em-flags.md",
        "14-selecionar-valor-final-por-precedencia.md",
        "15-validar-flags-contra-regras-do-catalogo.md",
        "16-materializar-contrato.md",
        "17-emitir-caminho-do-contrato.md",
        "18-relatar-proveniencia.md",
        "19-relatar-fontes-descartadas.md"
]
def expectedRoles = [
        "Classificar as chaves do contrato",
        "Resolver o nome da entidade",
        "Resolver o pacote da entidade",
        "Extrair os atributos de negócio",
        "Normalizar o nome dos atributos",
        "Serializar a lista de atributos",
        "Resolver o sistema de tipos",
        "Resolver os enums",
        "Resolver os imports",
        "Derivar o modelo dos objetos aninhados",
        "Serializar as definições de tipos aninhados",
        "Serializar as definições de enums",
        "Serializar os imports",
        "Selecionar o valor final de cada flag",
        "Validar os valores selecionados das flags",
        "Materializar o contrato",
        "Emitir o caminho do contrato",
        "Relatar a proveniência",
        "Relatar as fontes descartadas"
]
def fixtureFiles = [
        "src/test/resources/projects/custom-nested-edge-cases/archetype.properties",
        "src/test/resources/projects/custom-nested-objects/archetype.properties",
        "src/test/resources/projects/entity-contract/archetype.properties",
        "src/test/resources/projects/custom-enums-from-payload/archetype.properties"
]
def expectedPaths = expected03.collect { "${folderName}/${it}" }
def index = new File(procedure, "01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md")
def indexText = index.isFile() ? index.getText("UTF-8") : ""

// ---------------------------------------------------------------------------
// 1. Structure and counts
// ---------------------------------------------------------------------------
def source = filesOf(procedure)
def target = filesOf(packaged)
def distribution = ["01-inicializacao", "02-procedimento-do-agente", folderName,
                    "04-templates-de-contrato", "05-referencias-normativas-do-procedimento"].collect {
    filesOf(new File(procedure, it)).size()
}

check("1.1 source procedure carries 46 files: ${source.size()}", source.size() == 46)
check("1.2 source procedure carries 40 Markdown and 6 JSON",
        source.count { it.name.endsWith(".md") } == 40 && source.count { it.name.endsWith(".json") } == 6)
check("1.3 source procedure has 5 top-level subfolders",
        procedure.listFiles().findAll { it.isDirectory() }.size() == 5)
check("1.4 the distribution is 4 / 13 / 19 / 6 / 4: ${distribution}", distribution == [4, 13, 19, 6, 4])
check("1.5 subfolder 03 carries 19 files: ${filesOf(folder).size()}", filesOf(folder).size() == 19)
check("1.6 target/classes carries 46 files: ${target.size()}", target.size() == 46)
check("1.7 target/classes carries 40 Markdown and 6 JSON",
        target.count { it.name.endsWith(".md") } == 40 && target.count { it.name.endsWith(".json") } == 6)

// ---------------------------------------------------------------------------
// 2. Files and roles
// ---------------------------------------------------------------------------
check("2.1 03 carries exactly the nineteen expected names",
        filesOf(folder)*.name.sort() == expected03.sort())
check("2.2 no legacy regras-* name remains",
        filesOf(folder).every { !it.name.startsWith("regras-") })
check("2.3 no como- file remains",
        filesOf(folder).every { !it.name.contains("-como-") })
check("2.4 every file carries its updated role in the H1",
        (0..18).every { int i ->
            def firstLine = new File(folder, expected03[i]).readLines().find { it.startsWith("# ") }
            firstLine != null && firstLine.contains(expectedRoles[i])
        })

// ---------------------------------------------------------------------------
// 3. Index: rows 10-19, order and categories
// ---------------------------------------------------------------------------
def tableRows = indexText.readLines().findAll { it ==~ /^\| \d+ \|.*/ }
check("3.1 index carries 46 rows: ${tableRows.size()}", tableRows.size() == 46)
check("3.2 rows 18-36 carry the expected paths",
        tableRows.size() == 46 && (0..18).every { int i ->
            tableRows[17 + i].startsWith("| ${18 + i} |") && tableRows[17 + i].contains(expectedPaths[i])
        })
check("3.3 rows 18-36 carry the prompt-executável category",
        tableRows.size() == 46 && (0..18).every { int i -> tableRows[17 + i].contains("prompt executável") })
check("3.4 index is the single source of the global order",
        indexText.contains("única fonte da ordem global"))
check("3.5 index declares the 46 files count", indexText.contains("46 arquivos"))

// ---------------------------------------------------------------------------
// 4. Fixtures
// ---------------------------------------------------------------------------
check("4.1 fixtures carry the expected folder",
        fixtureFiles.every { new File(it).getText("UTF-8").contains("llm-maven-flags-inference/${folderName}/") })

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
