/**
 * Contract test for the RENAMED PACKAGED PROCEDURE (feature 006).
 *
 * The procedure lives in llm-maven-flags-inference/, with 19 files in the
 * same 4 subfolders. The forbidden root is absent from the source tree, from
 * target/classes and from the installed artifact.
 *
 * This suite proves:
 *
 *   A. the new root keeps the 4 subfolders and the 19 locked files, in the
 *      source tree and in target/classes;
 *   B. the operator-facing path is the new one;
 *   C. the forbidden root is absent from the source tree and target/classes;
 *   D. no operational document cites the forbidden path;
 *   E. the README publishes the topic and one subsection per subfolder;
 *   F. (opt-in) the installed JAR carries the 19 procedure files.
 */
def procedure = new File("src/main/resources/llm-maven-flags-inference")
def packaged = new File("target/classes/llm-maven-flags-inference")
def forbiddenRoot = new File("src/main/resources/utils")
def forbiddenPackaged = new File("target/classes/utils")
def readme = new File("README.md")
def templatesDir = new File(".specify/templates")
def fixturesDir = new File("src/test/resources/projects")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}
def rel = { File root, File f ->
    f.absolutePath.substring(root.absolutePath.length() + 1).replace('\\', '/')
}
def filesOf = { File root ->
    def out = []
    if (root.isDirectory()) root.eachFileRecurse { File f -> if (f.isFile()) out << rel(root, f) }
    out.sort()
}

def categories = [
        "01-inicializacao",
        "02-procedimento-do-agente",
        "03-regras-de-formacao-do-contrato",
        "04-templates-de-contrato"
]

def procedureFiles = [
        "01-inicializacao/00-entry-point.md",
        "01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md",
        "02-procedimento-do-agente/01-papel-e-restricoes-do-agente.md",
        "02-procedimento-do-agente/02-localizar-e-ler-o-archetype.md",
        "02-procedimento-do-agente/03-regras-obrigatorias-de-geracao.md",
        "02-procedimento-do-agente/04-fluxo-de-execucao-e-verificacao.md",
        "02-procedimento-do-agente/05-entregaveis-e-relatorios.md",
        "03-regras-de-formacao-do-contrato/01-derivar-a-entidade-do-contrato.md",
        "03-regras-de-formacao-do-contrato/02-resolver-tipos-e-enums.md",
        "03-regras-de-formacao-do-contrato/03-derivar-flags-de-tipos-aninhados.md",
        "03-regras-de-formacao-do-contrato/04-aplicar-precedencia-e-validacao.md",
        "03-regras-de-formacao-do-contrato/05-materializar-e-emitir-o-contrato.md",
        "03-regras-de-formacao-do-contrato/06-relatar-proveniencia.md",
        "04-templates-de-contrato/01-schema-contrato.json",
        "04-templates-de-contrato/02-contrato-plano.json",
        "04-templates-de-contrato/03-contrato-objetos-aninhados.json",
        "04-templates-de-contrato/04-contrato-enums.json",
        "04-templates-de-contrato/05-contrato-tipos-do-projeto.json",
        "04-templates-de-contrato/06-contrato-attributes-explicito.json"
]

def canonical = "llm-maven-flags-inference/01-inicializacao/00-entry-point.md"
def entryRelative = "01-inicializacao/00-entry-point.md"
def forbiddenEntry = "01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md"

// ---------------------------------------------------------------------------
// A. the new root keeps the four subfolders and the 19 locked files
// ---------------------------------------------------------------------------
def sourceFiles = filesOf(procedure)
def sourceDirs = procedure.isDirectory()
        ? procedure.listFiles().findAll { it.isDirectory() }*.name.sort()
        : []

check("1.1 the procedure root exists", procedure.isDirectory())
check("1.2 the four subfolders keep their names: ${sourceDirs}", sourceDirs == categories.sort())
check("1.3 the procedure root carries exactly 19 files: ${sourceFiles.size()}", sourceFiles.size() == 19)
check("1.4 the 19 relative paths are the locked ones", sourceFiles == procedureFiles.sort())
check("1.5 the new entry exists in the source tree", new File(procedure, entryRelative).isFile())

def packagedFiles = filesOf(packaged)
check("1.6 target/classes carries the same 19 files: ${packagedFiles.size()}",
        packagedFiles == procedureFiles.sort())
check("1.7 the new entry exists in target/classes", new File(packaged, entryRelative).isFile())
check("1.8 the archetype-resources tree carries no procedure folder",
        !new File("src/main/resources/archetype-resources/llm-maven-flags-inference").exists() &&
                !new File("target/classes/archetype-resources/llm-maven-flags-inference").exists())

// ---------------------------------------------------------------------------
// B. the operator-facing path is the new one
// ---------------------------------------------------------------------------
def readmeText = readme.isFile() ? readme.getText("UTF-8") : ""
check("2.1 the README carries the new canonical entry path", readmeText.contains(canonical))
check("2.2 the README carries no forbidden path", !readmeText.contains("utils/"))

// ---------------------------------------------------------------------------
// C. the forbidden root is absent from the source tree and from target/classes
// ---------------------------------------------------------------------------
def forbiddenFile = new File(forbiddenRoot, forbiddenEntry)

check("3.1 the forbidden root is absent from the source tree", !forbiddenRoot.isDirectory())
check("3.2 the forbidden root carries no files: ${filesOf(forbiddenRoot).size()}",
        filesOf(forbiddenRoot).isEmpty())
check("3.3 the old entry file is absent: ${forbiddenFile}", !forbiddenFile.isFile())
check("3.4 target/classes carries no forbidden root: ${filesOf(forbiddenPackaged).size()}",
        !forbiddenPackaged.isDirectory() && filesOf(forbiddenPackaged).isEmpty())

// ---------------------------------------------------------------------------
// D. the README publishes the topic, the sequence and one subsection per folder
// ---------------------------------------------------------------------------
def topicStart = readmeText.indexOf("\n## llm-maven-flags-inference")
def topicEnd = topicStart < 0 ? -1 : readmeText.indexOf("\n## ", topicStart + 4)
def topic = (topicStart >= 0 && topicEnd > topicStart)
        ? readmeText.substring(topicStart, topicEnd)
        : ""

check("4.1 the README has the topic", !topic.isEmpty())
check("4.2 the topic names the agent prompt target", topic.toLowerCase().contains("alvo do prompt do agente"))
check("4.3 the topic names the preprocessing", topic.toLowerCase().contains("pré-processamento"))
check("4.4 the topic carries the five steps",
        topic.contains("Spec") && topic.contains("archetype") && topic.contains("JAR") &&
                topic.contains("entrada") && topic.contains("índice") &&
                topic.contains("materializa o contrato") && topic.contains("mvn archetype:generate"))
check("4.5 the topic closes the preprocessing at the mvn line",
        topic.contains("termina") && topic.contains("geração Maven") && topic.contains("depois"))
check("4.6 the topic has one subsection per subfolder",
        categories.every { topic.contains("### " + it) })

def subsectionBody = { String name ->
    def marker = "### " + name
    def start = topic.indexOf(marker)
    if (start < 0) return ""
    def after = topic.indexOf("\n### ", start + marker.length())
    def end = after < 0 ? topic.length() : after
    topic.substring(start + marker.length(), end)
}
check("4.7 each subsection is a short paragraph",
        categories.every { String name ->
            def body = subsectionBody(name)
            body.trim().length() > 0 && body.length() < 800
        })
check("4.8 the README index links the topic",
        readmeText.contains('href="#llm-maven-flags-inference"'))

// ---------------------------------------------------------------------------
// E. anti-drift across the operational corpus
// ---------------------------------------------------------------------------
def corpusFiles = [readme, new File("pom.xml")]
if (templatesDir.isDirectory()) {
    templatesDir.listFiles().findAll { it.isFile() && it.name.endsWith(".md") }.each { corpusFiles << it }
}
if (procedure.isDirectory()) {
    procedure.eachFileRecurse { File f -> if (f.isFile() && f.name.endsWith(".md")) corpusFiles << f }
}
if (fixturesDir.isDirectory()) {
    fixturesDir.eachFileRecurse { File f -> if (f.isFile() && f.name == "archetype.properties") corpusFiles << f }
}

def drift = []
corpusFiles.each { File f ->
    String body = f.getText("UTF-8")
    if (body.contains("utils/")) drift << "${f.name}: forbidden path"
    if (body.contains("eda-llm-flag-inference")) drift << "${f.name}: forbidden concept"
}
check("5.1 no operational document cites the forbidden path or concept: ${drift}", drift.isEmpty())

def templateText = corpusFiles.findAll { it.parentFile == templatesDir }.collect { it.getText("UTF-8") }.join("\n")
check("5.2 the kit templates cite the new concept name",
        templateText.contains("llm-maven-flags-inference") &&
                !templateText.contains("eda-llm-flag-inference"))

// ---------------------------------------------------------------------------
// F. opt-in: the installed artifact carries the new root
// ---------------------------------------------------------------------------
if (System.getProperty("eda.verify.installed.jar") == "true") {
    def jar = new File(System.getProperty("user.home"),
            ".m2/repository/com/eda-archetype/eda-archetype/0.0.1-SNAPSHOT/eda-archetype-0.0.1-SNAPSHOT.jar")
    check("6.1 the installed artifact exists", jar.isFile())
    if (jar.isFile()) {
        def zip = new java.util.zip.ZipFile(jar)
        def entries = zip.entries().collect { it.name }
        def newFiles = entries.findAll { it ==~ /^llm-maven-flags-inference\/.+\.(md|json)$/ }
        def entry = zip.getEntry(canonical)
        def installedEntry = entry == null ? "" : zip.getInputStream(entry).getText("UTF-8")
        def forbiddenInstalledFiles = entries.findAll { it ==~ /^utils\/.*/ }
        zip.close()
        check("6.2 the installed artifact carries the 19 procedure files: ${newFiles.size()}", newFiles.size() == 19)
        check("6.3 the installed entry is the new procedure", installedEntry.contains("llm-maven-flags-inference/"))
        check("6.4 the installed artifact carries no forbidden root: ${forbiddenInstalledFiles}",
                forbiddenInstalledFiles.isEmpty())
    }
}

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
