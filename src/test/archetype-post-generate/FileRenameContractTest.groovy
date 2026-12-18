/**
 * Contract test for the RECOMPOSED PROCEDURE NAMES (feature 017).
 *
 * The procedure is now the 29-file tree in five subfolders. Folder 03 carries
 * the ten contract rules; folder 04 carries the six JSON templates.
 *
 * Proves names, counts, the 2 / 7 / 10 / 6 / 4 distribution, the index and the
 * anti-drift guard for the 13 old names. The README is updated in Phase 5 and
 * is validated by the feature checklist there, not by this suite.
 *
 * The catalog invariants (29 properties / 13 filesets) are also preserved.
 */
def procedure = new File("src/main/resources/llm-maven-flags-inference")
def r03 = new File(procedure, "03-regras-de-formacao-do-contrato")
def r04 = new File(procedure, "04-templates-de-contrato")
def packaged = new File("target/classes/llm-maven-flags-inference")
def index = new File(procedure, "01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md")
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

def p03 = [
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
def p04 = [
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
def distribution = ["01-inicializacao", "02-procedimento-do-agente",
                    "03-regras-de-formacao-do-contrato", "04-templates-de-contrato",
                    "05-referencias-normativas-do-procedimento"].collect {
    filesOf(new File(procedure, it)).size()
}

// ---------------------------------------------------------------------------
// 1. Counts and structure
// ---------------------------------------------------------------------------
check("1.1 source procedure carries 46 files: ${allSource.size()}", allSource.size() == 46)
check("1.2 source procedure carries 40 Markdown and 6 JSON",
        allSource.count { it.name.endsWith(".md") } == 40 && allSource.count { it.name.endsWith(".json") } == 6)
check("1.3 source procedure has 5 top-level subfolders",
        procedure.listFiles().findAll { it.isDirectory() }.size() == 5)
check("1.4 the distribution is 4 / 13 / 19 / 6 / 4: ${distribution}", distribution == [4, 13, 19, 6, 4])
check("1.5 subfolder 03 carries 19 files: ${filesOf(r03).size()}", filesOf(r03).size() == 19)
check("1.6 subfolder 04 carries 6 files: ${filesOf(r04).size()}", filesOf(r04).size() == 6)
check("1.7 target/classes carries 46 files: ${allPackaged.size()}", allPackaged.size() == 46)
check("1.8 target/classes carries 40 Markdown and 6 JSON",
        allPackaged.count { it.name.endsWith(".md") } == 40 && allPackaged.count { it.name.endsWith(".json") } == 6)

// ---------------------------------------------------------------------------
// 2. Names
// ---------------------------------------------------------------------------
check("2.1 03 carries exactly the nineteen new names",
        filesOf(r03).collect { it.name }.sort() == p03.sort())
check("2.2 04 carries exactly the six JSON names",
        filesOf(r04).collect { it.name }.sort() == p04.sort())
check("2.3 every 04 name keeps the numeral and the .json extension",
        filesOf(r04).every { it.name ==~ /^0[1-6]-[a-z0-9-]+\.json$/ })
check("2.4 target/classes mirrors the 03 names",
        filesOf(new File(packaged, r03.name)).collect { it.name }.sort() == p03.sort())
check("2.5 target/classes mirrors the 04 names",
        filesOf(new File(packaged, r04.name)).collect { it.name }.sort() == p04.sort())

// ---------------------------------------------------------------------------
// 3. Index
// ---------------------------------------------------------------------------
def indexText = index.isFile() ? index.getText("UTF-8") : ""
def idx03 = p03.collect { "${r03.name}/${it}" }
def idx04 = p04.collect { "${r04.name}/${it}" }
check("3.1 index lists the ten 03 paths", idx03.every { indexText.contains(it) })
check("3.2 index lists the six 04 paths", idx04.every { indexText.contains(it) })
check("3.3 index declares the 46 files count", indexText.contains("46 arquivos"))

// ---------------------------------------------------------------------------
// 4. Anti-drift: the 13 old names and the old folders
// ---------------------------------------------------------------------------
def corpus = []
allSource.each { File f -> corpus << f }
def indexFile = index
if (indexFile.isFile()) corpus << indexFile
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
