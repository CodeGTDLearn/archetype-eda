import java.net.URLDecoder
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.security.MessageDigest
import java.util.Arrays
import groovy.lang.GroovyShell

def source = new File("src/main/resources/llm-maven-flags-inference")
def packaged = new File("target/classes/llm-maven-flags-inference")
def manifest = new File("target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv")
def instruction = new File("src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md")
def stamper = new File("src/main/groovy/ArchetypePromptAuditStamper.groovy")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}

def filesOf = { File root ->
    def out = []
    if (root.isDirectory()) root.eachFileRecurse { File f -> if (f.isFile()) out << f }
    out
}
def rel = { File root, File f ->
    f.toPath().toAbsolutePath().normalize().relativize(root.toPath().toAbsolutePath().normalize()) == null
            ? f.name
            : root.toPath().toAbsolutePath().normalize().relativize(f.toPath().toAbsolutePath().normalize()).toString().replace('\\', '/')
}
def bytesEqual = { File a, File b -> Arrays.equals(a.bytes, b.bytes) }
def lastLine = { File f ->
    def lines = f.readLines("UTF-8")
    lines.isEmpty() ? null : lines.last()
}
def sealFromLine = { String line ->
    if (line == null) return null
    def m = line =~ /^<!-- EDA-PROMPT-SEAL: ([0-9a-f]{8}) -->$/
    return m.matches() ? m[0][1] : null
}
def calculateSeal = { String relPath, byte[] sourceBytes ->
    MessageDigest digest = MessageDigest.getInstance("SHA-256")
    digest.update(relPath.getBytes(StandardCharsets.UTF_8))
    digest.update((byte) 0)
    digest.update(sourceBytes)
    byte[] hash = digest.digest()
    StringBuilder sb = new StringBuilder()
    for (int i = 0; i < 4; i++) {
        sb.append(String.format("%02x", hash[i] & 0xff))
    }
    sb.toString()
}

def sourceFiles = filesOf(source)
def packagedFiles = filesOf(packaged)
def sourceRel = sourceFiles.collect { rel(source, it) }.sort()
def packagedRel = packagedFiles.collect { rel(packaged, it) }.sort()
def mdPackaged = packagedFiles.findAll { it.name.endsWith(".md") }
def jsonPackaged = packagedFiles.findAll { it.name.endsWith(".json") }

check("1.1 the stamper source exists", stamper.isFile() && stamper.getText("UTF-8").contains("ArchetypePromptAuditStamper"))
check("1.2 the instruction source exists", instruction.isFile() && !instruction.getText("UTF-8").trim().isEmpty())
check("1.3 the package source has 54 files (48 Markdown, 6 JSON)",
        sourceFiles.size() == 54 &&
                sourceFiles.count { it.name.endsWith(".md") } == 48 &&
                sourceFiles.count { it.name.endsWith(".json") } == 6)
check("1.4 target/classes has the same 54 relative paths",
        packagedFiles.size() == 54 && packagedRel == sourceRel)
check("1.5 target/classes has 48 Markdown and 6 JSON",
        mdPackaged.size() == 48 && jsonPackaged.size() == 6)

def seals = []
mdPackaged.each { File f ->
    def seal = sealFromLine(lastLine(f))
    if (seal != null) seals << seal
}
check("1.6 every packaged Markdown ends with the seal line", seals.size() == 48)
check("1.7 the 48 seals are unique", seals.toSet().size() == 48)

def jsonSourceByName = sourceFiles.findAll { it.name.endsWith(".json") }.collectEntries { [rel(source, it), it] }
def jsonMismatch = jsonPackaged.findAll { File f ->
    File src = jsonSourceByName[rel(packaged, f)]
    src == null || !bytesEqual(src, f)
}
check("1.8 the six packaged JSON files are byte-identical to source: ${jsonMismatch*.name}", jsonMismatch.isEmpty())

def sourceWithAuditText = sourceFiles.findAll { File f ->
    def text = f.getText("UTF-8")
    text.contains("EDA-PROMPT-SEAL") || text.contains("Instrução de auditoria dos selos")
}
check("1.9 no source file carries the seal or the audit block: ${sourceWithAuditText*.name}", sourceWithAuditText.isEmpty())

check("1.10 the manifest exists outside llm-maven-flags-inference/",
        manifest.isFile() &&
                manifest.canonicalPath.contains("META-INF${File.separator}archetype_prompt_audit") &&
                !manifest.canonicalPath.startsWith(packaged.canonicalPath + File.separator))

def manifestEntries = []
if (manifest.isFile()) {
    manifest.readLines("UTF-8").each { String line ->
        if (line.startsWith("entry|")) {
            def fields = [:]
            line.split("\\|", -1).drop(1).each { String part ->
                int eq = part.indexOf('=')
                if (eq > 0) fields[part.substring(0, eq)] = part.substring(eq + 1)
            }
            manifestEntries << fields
        }
    }
}
check("1.11 the manifest carries 54 entries with order, path, seal and policy",
        manifestEntries.size() == 54 &&
                manifestEntries.every { it.order != null && it.path != null && it.seal != null && it.policy != null && !it.policy.isEmpty() })
check("1.12 the manifest orders are 1..54",
        manifestEntries.size() == 54 && manifestEntries.collect { it.order as int }.sort() == (1..54).toList())
check("1.13 the manifest paths match the 54 source files",
        manifestEntries.size() == 54 && manifestEntries.collect { it.path }.sort() == sourceRel)
check("1.14 the manifest seals are unique 8-hex values",
        manifestEntries.size() == 54 &&
                manifestEntries.every { it.seal ==~ /^[0-9a-f]{8}$/ } &&
                manifestEntries.collect { it.seal }.toSet().size() == 54)

def sourceByRel = sourceFiles.collectEntries { [rel(source, it), it] }
def sealMismatches = manifestEntries.findAll { entry ->
    File src = sourceByRel[entry.path]
    src == null || calculateSeal(entry.path, src.bytes) != entry.seal
}
check("1.15 every manifest seal is deterministic: sha256(pathUtf8 + 0x00 + bytes)[0..7]", sealMismatches.isEmpty())

def entryRel = "01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md"
def entryPackaged = new File(packaged, entryRel)
def entrySource = new File(source, entryRel)
def entryText = entryPackaged.isFile() ? entryPackaged.getText("UTF-8") : ""
def instrIdx = entryText.indexOf("Instrução de auditoria dos selos")
def sealIdx = entryText.lastIndexOf("<!-- EDA-PROMPT-SEAL:")
check("1.16 the packaged entry prompt carries the instruction before the seal line",
        entryPackaged.isFile() && instrIdx >= 0 && sealIdx > instrIdx &&
                sealFromLine(lastLine(entryPackaged)) != null)
check("1.17 the source entry prompt keeps no instruction and no seal",
        entrySource.isFile() &&
                !entrySource.getText("UTF-8").contains("Instrução de auditoria dos selos") &&
                !entrySource.getText("UTF-8").contains("EDA-PROMPT-SEAL"))

// ---------------------------------------------------------------------------
// 2. Policy, conditions, map order and failure rules (Fase 2)
// ---------------------------------------------------------------------------
def decode = { String value -> value == null ? null : URLDecoder.decode(value, "UTF-8") }
def expectedConditions = [
        "12-templates-de-contrato/01-schema-contrato.json": "Contrato de entrada presente e validação de schema executada.",
        "12-templates-de-contrato/02-contrato-plano.json": "Contrato com atributos simples, sem objeto aninhado, enum ou tipo do projeto.",
        "12-templates-de-contrato/03-contrato-objetos-aninhados.json": "Contrato com pelo menos um objeto aninhado.",
        "12-templates-de-contrato/04-contrato-enums.json": "Contrato com campo de enum ou lista de constantes em maiúsculas.",
        "12-templates-de-contrato/05-contrato-tipos-do-projeto.json": "Contrato referencia tipo do projeto fora de `java.lang`.",
        "12-templates-de-contrato/06-contrato-attributes-explicito.json": "Contrato declara o bloco `attributes` explicitamente.",
        "13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md": "Uma mensagem de parada precisa ser interpretada ou traduzida.",
        "13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md": "Uma parada obrigatória é acionada no ciclo.",
        "13-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md": "A integridade do JAR ou do procedimento é verificada.",
        "13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md": "Há dúvida sobre fonte da verdade, proibição, determinismo ou segurança.",
        "13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md": "É preciso validar dependência entre flags."
]
def mapFile = new File(source, "01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md")
def mapOrderedPaths = []
mapFile.readLines("UTF-8").each { String line ->
    if (line.startsWith("|")) {
        def cols = line.split("\\|", -1)
        if (cols.length >= 4 && cols[1].trim() ==~ /\d+/) {
            def raw = cols[2].trim()
            if (raw.startsWith("`") && raw.endsWith("`") && raw.length() > 2) {
                mapOrderedPaths << raw.substring(1, raw.length() - 1)
            }
        }
    }
}
def entriesSorted = manifestEntries.sort { it.order as int }
check("2.1 manifest has 43 sempre, 6 condicional and 5 sob-demanda",
        entriesSorted.count { it.policy == "sempre" } == 43 &&
                entriesSorted.count { it.policy == "condicional" } == 6 &&
                entriesSorted.count { it.policy == "sob-demanda" } == 5)
check("2.2 sempre entries are orders 1..43 with empty condition",
        entriesSorted.take(43).every { it.policy == "sempre" && (it.condition ?: "") == "" } &&
                entriesSorted.take(43).collect { it.order as int } == (1..43).toList())
check("2.3 condicional entries are orders 44..49 with the contract conditions",
        entriesSorted.drop(43).take(6).every { it.policy == "condicional" } &&
                entriesSorted.drop(43).take(6).every { decode(it.condition) == expectedConditions[it.path] } &&
                entriesSorted.drop(43).take(6).collect { it.order as int } == (44..49).toList())
check("2.4 sob-demanda entries are orders 50..54 with the contract conditions",
        entriesSorted.drop(49).take(5).every { it.policy == "sob-demanda" } &&
                entriesSorted.drop(49).take(5).every { decode(it.condition) == expectedConditions[it.path] } &&
                entriesSorted.drop(49).take(5).collect { it.order as int } == (50..54).toList())
check("2.5 the first 43 manifest paths keep the map order",
        mapOrderedPaths.size() == 54 &&
                entriesSorted.take(43).collect { it.path } == mapOrderedPaths.take(43))
check("2.6 the manifest totals are 54/48/6/43/6/5",
        entriesSorted.size() == 54 &&
                sourceFiles.count { it.name.endsWith(".md") } == 48 &&
                sourceFiles.count { it.name.endsWith(".json") } == 6 &&
                entriesSorted.take(43).size() == 43 &&
                entriesSorted.count { it.policy == "condicional" } == 6 &&
                entriesSorted.count { it.policy == "sob-demanda" } == 5)

def fixtureProps = [
        "eda.promptAudit.testFixture",
        "eda.promptAudit.sourceDir", "eda.promptAudit.targetDir",
        "eda.promptAudit.manifestPath", "eda.promptAudit.instructionPath",
        "eda.promptAudit.testForceSeal"
]
def copyTree = null
copyTree = { File src, File dst ->
    if (src.isDirectory()) {
        if (!dst.exists()) dst.mkdirs()
        src.listFiles().each { File child -> copyTree(child, new File(dst, child.name)) }
    } else {
        dst.parentFile.mkdirs()
        dst.bytes = src.bytes
    }
}
def makeFixture = {
    File root = Files.createTempDirectory("prompt-audit-stamper-").toFile()
    copyTree(source, new File(root, "source"))
    new File(root, "instruction.md").setText(instruction.getText("UTF-8"), "UTF-8")
    return root
}
def runFixtureStamper = { File root, Map extraProps = [:] ->
    def previous = [:]
    fixtureProps.each { previous[it] = System.getProperty(it) }
    try {
        fixtureProps.each { System.clearProperty(it) }
        System.setProperty("eda.promptAudit.testFixture", "true")
        System.setProperty("eda.promptAudit.sourceDir", new File(root, "source").absolutePath)
        System.setProperty("eda.promptAudit.targetDir", new File(root, "target/classes/llm-maven-flags-inference").absolutePath)
        System.setProperty("eda.promptAudit.manifestPath", new File(root, "target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv").absolutePath)
        System.setProperty("eda.promptAudit.instructionPath", new File(root, "instruction.md").absolutePath)
        extraProps.each { k, v -> System.setProperty(k, v) }
        new GroovyShell().evaluate(stamper)
        return null
    } catch (Throwable t) {
        return t.message ?: t.class.name
    } finally {
        fixtureProps.each { String key ->
            if (previous[key] == null) System.clearProperty(key) else System.setProperty(key, previous[key])
        }
    }
}
def expectStamperFailure = { String name, String fragment, Map extraProps, Closure mutate ->
    File root = makeFixture()
    try {
        mutate(root)
        def error = runFixtureStamper(root, extraProps)
        check(name, error != null && error.contains(fragment))
    } finally {
        root.deleteDir()
    }
}

File validFixture = makeFixture()
try {
    def error = runFixtureStamper(validFixture)
    check("2.7 a valid temporary fixture builds the sealed copy and manifest",
            error == null &&
                    new File(validFixture, "target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv").isFile())
} finally {
    validFixture.deleteDir()
}
expectStamperFailure("2.8 stamper fails when the map is missing", "mapa ausente", [:]) { File root ->
    new File(root, "source/01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md").delete()
}
expectStamperFailure("2.9 stamper fails when a source file is removed", "pasta-fonte", [:]) { File root ->
    new File(root, "source/02-resolucao-das-entradas-do-spec/01-resolver-o-use-case.md").delete()
}
expectStamperFailure("2.10 stamper fails when a new source file is added", "pasta-fonte", [:]) { File root ->
    new File(root, "source/02-resolucao-das-entradas-do-spec/arquivo-novo.md").setText("novo", "UTF-8")
}
expectStamperFailure("2.11 stamper fails when the map diverges from the source tree", "mapa e pasta-fonte divergem", [:]) { File root ->
    File map = new File(root, "source/01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md")
    map.setText(map.getText("UTF-8").replace("01-validar-a-entrada.md", "arquivo-renomeado.md"), "UTF-8")
}
expectStamperFailure("2.12 stamper fails when the 48 Markdown / 6 JSON distribution changes", "48 Markdown e 6 JSON", [:]) { File root ->
    File json = new File(root, "source/12-templates-de-contrato/01-schema-contrato.json")
    File md = new File(root, "source/12-templates-de-contrato/01-schema-contrato.md")
    json.renameTo(md)
    File map = new File(root, "source/01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md")
    map.setText(map.getText("UTF-8").replace("01-schema-contrato.json", "01-schema-contrato.md"), "UTF-8")
}
expectStamperFailure("2.13 stamper fails when two files produce the same seal", "selos repetidos",
        ["eda.promptAudit.testForceSeal": "deadbeef"]) { File root -> }

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
