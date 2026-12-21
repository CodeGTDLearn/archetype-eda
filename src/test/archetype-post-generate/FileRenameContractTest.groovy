/**
 * Contract test for the RECOMPOSED PROCEDURE NAMES.
 *
 * Proves names, counts, the 13-category distribution, the index coverage and
 * the anti-drift guard for legacy names and folders. Also preserves the catalog
 * invariants (29 properties / 13 filesets).
 */
def procedure = new File("src/main/resources/llm-maven-flags-inference")
def r04 = new File(procedure, "04-classificacao-e-identidade-do-contrato")
def r07 = new File(procedure, "07-atributos-e-tipos-do-contrato")
def r08 = new File(procedure, "08-decisao-e-materializacao-do-contrato")
def r10 = new File(procedure, "10-relato-do-contrato")
def r12 = new File(procedure, "12-templates-de-contrato")
def packaged = new File("target/classes/llm-maven-flags-inference")
def index = new File(procedure, "01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md")
def catalog = new File("target/classes/META-INF/maven/archetype-metadata.xml")
def suitesDir = new File("src/test/archetype-post-generate")
def self = new File(suitesDir, "FileRenameContractTest.groovy")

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
def p12 = [
        "01-schema-contrato.json",
        "02-contrato-plano.json",
        "03-contrato-objetos-aninhados.json",
        "04-contrato-enums.json",
        "05-contrato-tipos-do-projeto.json",
        "06-contrato-attributes-explicito.json"
]
def oldNames = [
        "00-entry-point.md",
        "01-mapa-dos-arquivos-e-ordem-de-leitura.md",
        "01-papel-e-restricoes-do-agente.md",
        "02-localizar-e-ler-o-archetype.md",
        "03-regras-obrigatorias-de-geracao.md",
        "04-fluxo-de-execucao-e-verificacao.md",
        "05-entregaveis-e-relatorios.md",
        "01-derivar-a-entidade-do-contrato.md",
        "02-resolver-tipos-e-enums.md",
        "03-derivar-flags-de-tipos-aninhados.md",
        "04-aplicar-precedencia-e-validacao.md",
        "05-materializar-e-emitir-o-contrato.md",
        "06-relatar-proveniencia.md"
]
def oldFolders = [
        "01-entrada-inicializacao",
        "03-derivacao-regras-de-formacao-do-contrato",
        "04-referencia-templates-de-contrato"
]

def allSource = filesOf(procedure)
def allPackaged = filesOf(packaged)
def distribution = categories.collect { filesOf(new File(procedure, it)).size() }

// ---------------------------------------------------------------------------
// 1. Counts and structure
// ---------------------------------------------------------------------------
check("1.1 source procedure carries 54 files: ${allSource.size()}", allSource.size() == 54)
check("1.2 source procedure carries 48 Markdown and 6 JSON",
        allSource.count { it.name.endsWith(".md") } == 48 && allSource.count { it.name.endsWith(".json") } == 6)
check("1.3 source procedure has 13 top-level subfolders",
        procedure.listFiles().findAll { it.isDirectory() }.size() == 13)
check("1.4 the distribution is 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5: ${distribution}",
        distribution == [2, 6, 2, 3, 4, 3, 10, 4, 2, 2, 5, 6, 5])
check("1.5 the contract rule categories carry 19 files: ${filesOf(r04).size() + filesOf(r07).size() + filesOf(r08).size() + filesOf(r10).size()}",
        filesOf(r04).size() == 3 && filesOf(r07).size() == 10 && filesOf(r08).size() == 4 && filesOf(r10).size() == 2)
check("1.6 folder 12 carries 6 files: ${filesOf(r12).size()}", filesOf(r12).size() == 6)
check("1.7 target/classes carries 54 files: ${allPackaged.size()}", allPackaged.size() == 54)
check("1.8 target/classes carries 48 Markdown and 6 JSON",
        allPackaged.count { it.name.endsWith(".md") } == 48 && allPackaged.count { it.name.endsWith(".json") } == 6)

// ---------------------------------------------------------------------------
// 2. Names
// ---------------------------------------------------------------------------
check("2.1 12 carries exactly the six JSON names",
        filesOf(r12).collect { it.name }.sort() == p12.sort())
check("2.2 every 12 name keeps the numeral and the .json extension",
        filesOf(r12).every { it.name ==~ /^0[1-6]-[a-z0-9-]+\.json$/ })
check("2.3 every procedure file has a NN-descriptive name",
        allSource.every { it.name ==~ /^\d{2}-[a-z0-9-]+\.(md|json)$/ })
check("2.4 target/classes mirrors folder 12",
        filesOf(new File(packaged, "12-templates-de-contrato")).collect { it.name }.sort() == p12.sort())

// ---------------------------------------------------------------------------
// 3. Index coverage
// ---------------------------------------------------------------------------
def indexText = index.isFile() ? index.getText("UTF-8") : ""
def allPaths = allSource.collect { it.absolutePath.substring(procedure.absolutePath.length() + 1).replace('\\', '/') }.sort()
check("3.1 index lists every procedure path: ${allPaths.findAll { !indexText.contains(it) }}",
        allPaths.every { indexText.contains(it) })
check("3.2 index declares the 54 files count", indexText.contains("54 arquivos"))
check("3.3 index declares the final distribution",
        indexText.contains("2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5"))

// ---------------------------------------------------------------------------
// 4. Anti-drift: legacy names and folders
// ---------------------------------------------------------------------------
def corpus = []
allSource.each { File f -> corpus << f }
if (index.isFile()) corpus << index
suitesDir.eachFileRecurse { File f ->
    if (f.isFile() && f.name.endsWith(".groovy") && f.canonicalPath != self.canonicalPath) {
        corpus << f
    }
}
def hits = []
corpus.each { File f ->
    String body = f.getText("UTF-8")
    oldNames.each { String oldName -> if (body.contains(oldName)) hits << "${f.name}: ${oldName}" }
    oldFolders.each { String oldFolder -> if (body.contains(oldFolder)) hits << "${f.name}: ${oldFolder}" }
    if (body =~ /regras-0[1-6]/) hits << "${f.name}: regras-*"
    if (body =~ /template-0[1-6]/) hits << "${f.name}: template-*"
}
check("4.1 no old procedure name or folder in the operational corpus: ${hits}", hits.isEmpty())

// ---------------------------------------------------------------------------
// 5. Catalog invariants
// ---------------------------------------------------------------------------
def catalogText = catalog.isFile() ? catalog.getText("UTF-8") : ""
check("5.1 catalog carries 29 required properties: ${(catalogText =~ /<requiredProperty\s+key=/).count}",
        (catalogText =~ /<requiredProperty\s+key=/).count == 29)
check("5.2 catalog carries 13 filesets: ${(catalogText =~ /<fileSet\s/).count}",
        (catalogText =~ /<fileSet\s/).count == 13)

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
