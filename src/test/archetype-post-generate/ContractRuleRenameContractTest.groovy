/**
 * Contract test for the 19 CONTRACT RULE prompts of the recomposed procedure.
 *
 * The rules are distributed across four single-responsibility categories:
 *   04-classificacao-e-identidade-do-contrato (3 files)
 *   07-atributos-e-tipos-do-contrato         (10 files)
 *   08-decisao-e-materializacao-do-contrato  (4 files)
 *   10-relato-do-contrato                    (2 files)
 *
 * Proves names, roles, counts, the 13-category distribution, index order/roles,
 * the single source of the order and the fixture references.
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
def groups = [
        [
                folder: "04-classificacao-e-identidade-do-contrato",
                files : [
                        ["01-classificar-chaves-em-flags-e-atributos.md", "Classificar as chaves do contrato em flags"],
                        ["02-resolver-nome-da-entidade.md", "Resolver o nome da entidade"],
                        ["03-resolver-pacote-da-entidade.md", "Resolver o pacote da entidade"]
                ]
        ],
        [
                folder: "07-atributos-e-tipos-do-contrato",
                files : [
                        ["01-extrair-atributos.md", "Extrair os atributos de negócio"],
                        ["02-normalizar-atributos.md", "Normalizar o nome dos atributos"],
                        ["03-serializar-atributos.md", "Serializar a lista de atributos"],
                        ["04-resolver-tipos.md", "Resolver o sistema de tipos"],
                        ["05-resolver-enums.md", "Resolver os enums"],
                        ["06-resolver-imports.md", "Resolver os imports"],
                        ["07-derivar-pojos-de-objetos-aninhados.md", "Derivar o modelo dos objetos aninhados"],
                        ["08-serializar-tipos-em-flags.md", "Serializar as definições de tipos aninhados"],
                        ["09-serializar-enums-em-flags.md", "Serializar as definições de enums"],
                        ["10-serializar-imports-em-flags.md", "Serializar os imports"]
                ]
        ],
        [
                folder: "08-decisao-e-materializacao-do-contrato",
                files : [
                        ["01-selecionar-valor-final-por-precedencia.md", "Selecionar o valor final de cada flag"],
                        ["02-validar-flags-contra-regras-do-catalogo.md", "Validar os valores selecionados das flags"],
                        ["03-materializar-contrato.md", "Materializar o contrato"],
                        ["04-emitir-caminho-do-contrato.md", "Emitir o caminho do contrato"]
                ]
        ],
        [
                folder: "10-relato-do-contrato",
                files : [
                        ["01-relatar-proveniencia.md", "Relatar a proveniência"],
                        ["02-relatar-fontes-descartadas.md", "Relatar as fontes descartadas"]
                ]
        ]
]
def fixtureFiles = [
        "src/test/resources/projects/custom-nested-edge-cases/archetype.properties",
        "src/test/resources/projects/custom-nested-objects/archetype.properties",
        "src/test/resources/projects/entity-contract/archetype.properties",
        "src/test/resources/projects/custom-enums-from-payload/archetype.properties"
]
def allRulePaths = groups.collectMany { g -> g.files.collect { "${g.folder}/${it[0]}" } }
def index = new File(procedure, "01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md")
def indexText = index.isFile() ? index.getText("UTF-8") : ""

// ---------------------------------------------------------------------------
// 1. Structure and counts
// ---------------------------------------------------------------------------
def source = filesOf(procedure)
def target = filesOf(packaged)
def distribution = categories.collect { filesOf(new File(procedure, it)).size() }
def contractRuleFolders = groups.collect { new File(procedure, it.folder) }

check("1.1 source procedure carries 54 files: ${source.size()}", source.size() == 54)
check("1.2 source procedure carries 48 Markdown and 6 JSON",
        source.count { it.name.endsWith(".md") } == 48 && source.count { it.name.endsWith(".json") } == 6)
check("1.3 source procedure has 13 top-level subfolders",
        procedure.listFiles().findAll { it.isDirectory() }.size() == 13)
check("1.4 the distribution is 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5: ${distribution}",
        distribution == [2, 6, 2, 3, 4, 3, 10, 4, 2, 2, 5, 6, 5])
check("1.5 the contract rules occupy exactly 19 files: ${contractRuleFolders.collect { filesOf(it).size() }.sum()}",
        contractRuleFolders.collect { filesOf(it).size() }.sum() == 19)
check("1.6 target/classes carries 54 files: ${target.size()}", target.size() == 54)
check("1.7 target/classes carries 48 Markdown and 6 JSON",
        target.count { it.name.endsWith(".md") } == 48 && target.count { it.name.endsWith(".json") } == 6)

// ---------------------------------------------------------------------------
// 2. Files and roles
// ---------------------------------------------------------------------------
groups.eachWithIndex { g, int gi ->
    def dir = new File(procedure, g.folder)
    check("2.${gi + 1} ${g.folder} carries exactly the expected names",
            filesOf(dir)*.name.sort() == g.files.collect { it[0] }.sort())
    check("2.${gi + 5} every ${g.folder} file carries its role in the H1",
            g.files.every { entry ->
                def firstLine = new File(dir, entry[0]).readLines().find { it.startsWith("# ") }
                firstLine != null && firstLine.contains(entry[1])
            })
}
check("2.9 no legacy regras-* name remains",
        contractRuleFolders.every { filesOf(it).every { f -> !f.name.startsWith("regras-") } })
check("2.10 no como- file remains",
        contractRuleFolders.every { filesOf(it).every { f -> !f.name.contains("-como-") } })

// ---------------------------------------------------------------------------
// 3. Index: rows, order and categories
// ---------------------------------------------------------------------------
def tableRows = indexText.readLines().findAll { it ==~ /^\| \d+ \|.*/ }
check("3.1 index carries 54 rows: ${tableRows.size()}", tableRows.size() == 54)
check("3.2 index lists all 19 rule paths: ${allRulePaths.findAll { !indexText.contains(it) }}",
        allRulePaths.every { indexText.contains(it) })
check("3.3 every rule row carries the prompt-executável category",
        tableRows.size() == 54 && allRulePaths.every { p ->
            tableRows.any { it.contains("`${p}`") && it.contains("prompt executável") }
        })
check("3.4 index is the single source of the global order",
        indexText.contains("única fonte da ordem global"))
check("3.5 index declares the 54 files count", indexText.contains("54 arquivos"))

// ---------------------------------------------------------------------------
// 4. Fixtures
// ---------------------------------------------------------------------------
check("4.1 fixtures carry the expected folder",
        fixtureFiles.every { new File(it).getText("UTF-8").contains("llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/") })

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
