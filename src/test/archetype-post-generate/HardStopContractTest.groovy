/**
 * Contract test for the HARD-STOP CONTRACT (feature 017).
 *
 * The entry point keeps the Gates and the canonical template. The 20-term
 * dictionary lives in A1 and the 19 messages live in A2. This suite proves the
 * registry and messages, the 10 fields, the 20-word rule, the per-option
 * examples, the exact confirmation options, the dictionary, the prohibition,
 * the site scan and the file counts.
 */
def procedure = new File("target/classes/llm-maven-flags-inference")
def entry = new File(procedure, "01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md")
def a1 = new File(procedure, "13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md")
def a2 = new File(procedure, "13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md")
def entryText = entry.isFile() ? entry.getText("UTF-8") : ""
def a1Text = a1.isFile() ? a1.getText("UTF-8") : ""
def a2Text = a2.isFile() ? a2.getText("UTF-8") : ""

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}

def mdFiles = []
if (procedure.isDirectory()) procedure.eachFileRecurse { File f -> if (f.isFile() && f.name.endsWith(".md")) mdFiles << f }
def corpus = mdFiles.collect { it.getText("UTF-8") }.join("\n")

def codePattern = /STOP-(?:IN|ENV|DER|EXEC|RULE|CONF|OPT)-\d{2}/

// ---------------------------------------------------------------------------
// 1. Gates in the entry point
// ---------------------------------------------------------------------------
check("1.1 the entry point declares Gate A", entryText.contains("Gate A"))
check("1.2 the entry point declares Gate B", entryText.contains("Gate B"))
check("1.3 the entry point declares Gate C", entryText.contains("Gate C"))
check("1.4 the entry point declares Gate D", entryText.contains("Gate D"))
check("1.5 the entry point cites STOP-IN-01 to STOP-IN-05",
        ["STOP-IN-01", "STOP-IN-02", "STOP-IN-03", "STOP-IN-04", "STOP-IN-05"].every { entryText.contains(it) })
check("1.6 the entry point keeps the canonical template",
        entryText.contains("**Template canônico**") && entryText.contains("PARADA DURA — STOP-XXX"))
check("1.7 the entry point defines the 10 fields", entryText.contains("A mensagem tem 10 campos"))
check("1.8 the entry point does not carry the dictionary",
        !entryText.contains("## 0.4 Dicionário") && !entryText.contains("| Termo técnico |"))
check("1.9 the entry point does not carry the messages",
        !entryText.contains("STOP-IN-01 — use-case ausente"))

// ---------------------------------------------------------------------------
// 2. Registry and messages in A2
// ---------------------------------------------------------------------------
def registry = []
def registryStart = a2Text.readLines().findIndexOf { it ==~ /^## Registro de paradas.*/ }
def a2Lines = a2Text.readLines()
def registryEnd = registryStart < 0 ? -1 : a2Lines.findIndexOf(registryStart + 1) { it ==~ /^## .*/ }
if (registryStart >= 0 && registryEnd < 0) registryEnd = a2Lines.size()
if (registryStart >= 0 && registryEnd > registryStart) {
    a2Lines.subList(registryStart, registryEnd).each { line ->
        def m = line =~ /^\| `(STOP-(?:IN|ENV|DER|EXEC|RULE|CONF|OPT)-\d{2})` \|/
        if (m.find()) registry << m.group(1)
    }
}
registry = registry.unique().sort()
check("2.1 A2 declares 19 unique stop codes: ${registry.size()}", registry.size() == 19)

def blockPattern = ~/(?s)```text\r?\n---\r?\n> ## PARADA DURA — (STOP-(?:IN|ENV|DER|EXEC|RULE|CONF|OPT)-\d{2})\r?\n(.*?)\r?\n---\r?\n```/
def blocks = [:]
def bm = blockPattern.matcher(a2Text)
while (bm.find()) blocks[bm.group(1)] = bm.group(2)
check("2.2 A2 carries 19 hard-stop messages: ${blocks.size()}", blocks.size() == 19)
check("2.3 every registered code has exactly one message: ${registry - blocks.keySet()}",
        (registry - blocks.keySet()).isEmpty() && blocks.keySet() == registry.toSet())

def labels = ["O que aconteceu", "Onde está", "Por que parou", "O que não foi executado",
              "Opções de correção", "Sugestão", "Como retomar", "O que não fazer", "Segurança"]
def missingFields = []
def optionsWithoutExample = []
def tooLong = []
def missingDictionary = []
def sentences = { String block ->
    def raw = block.readLines().findAll { it ==~ /^> (\*\*.*|\d+\. .*)$/ }
    def prose = raw.collect {
        it.replaceFirst(/^> /, "")
          .replaceFirst(/^\*\*[^*]+:\*\*\s*/, "")
          .replaceFirst(/^\d+\.\s*/, "")
    }.join(" ")
    def cleaned = prose.replaceAll(/`[^`]*`/, " ")
        .replaceAll(/https?:\/\/\S+/, " ")
        .replaceAll(/\S*[\/\\]\S*/, " ")
    cleaned.split(/(?<=[.!?])\s+/).collect { it.trim() }.findAll { it }
}
blocks.each { String code, String block ->
    def missing = labels.findAll { !block.contains(it) }
    if (!missing.isEmpty()) missingFields << "${code}: ${missing}"
    def opts = block.readLines().findAll { it ==~ /^> \d+\. .*/ }
    if (opts.size() < 2) missingFields << "${code}: options=${opts.size()}"
    opts.each { if (!(it =~ /Exemplo:|por exemplo/)) optionsWithoutExample << "${code}: ${it}" }
    if (!block.contains("Dicionário:")) missingDictionary << code
    sentences(block).each { s ->
        def words = s.split(/\s+/).findAll { it }.size()
        if (words > 20) tooLong << "${code}: ${words} words: ${s.take(60)}"
    }
}
check("2.4 every message has the 10 fields: ${missingFields}", missingFields.isEmpty())
check("2.5 every option has a concrete example: ${optionsWithoutExample}", optionsWithoutExample.isEmpty())
check("2.6 every prose sentence has at most 20 words: ${tooLong}", tooLong.isEmpty())
check("2.7 every message cites the A1 dictionary: ${missingDictionary}", missingDictionary.isEmpty())
check("2.8 STOP-DER-02 has exactly 3 option texts",
        (blocks['STOP-DER-02']?.readLines()?.count { it ==~ /^> \d+\. .*/ }) == 3)
check("2.9 STOP-CONF-01 carries the exact options",
        ["Criar a pasta", "Escolher outra pasta", "Cancelar"].every { blocks['STOP-CONF-01']?.contains(it) })
check("2.10 STOP-CONF-02 carries the exact options",
        ["Sobrescrever o módulo", "Manter o existente e encerrar", "Escolher outro destino"].every { blocks['STOP-CONF-02']?.contains(it) })

def entryCodes = (entryText =~ codePattern).collect { it }.unique().sort()
check("2.11 every code cited in the entry is registered: ${entryCodes - registry}", (entryCodes - registry).isEmpty())
check("2.12 every registered code is cited in A2: ${registry - (a2Text =~ codePattern).collect { it }.unique().sort()}",
        registry.every { a2Text.contains(it) })

// ---------------------------------------------------------------------------
// 3. Dictionary in A1
// ---------------------------------------------------------------------------
def dictionary = []
def a1Lines = a1Text.readLines()
def dictStart = a1Lines.findIndexOf { it ==~ /^## Termos.*/ }
if (dictStart >= 0) {
    a1Lines.subList(dictStart, a1Lines.size()).each { line ->
        def m = line =~ /^\| ([^|]+) \| ([^|]+) \|$/
        if (m.find() && !m.group(1).trim().equalsIgnoreCase("Termo técnico") && !m.group(1).trim().startsWith("---")) {
            dictionary << [term: m.group(1).trim(), translation: m.group(2).trim()]
        }
    }
}
check("3.1 the dictionary carries 20 terms: ${dictionary.size()}", dictionary.size() == 20)
check("3.2 every dictionary term has a translation", dictionary.every { it.translation && it.translation != "-" })
check("3.3 A1 keeps the command-line term", a1Text.contains("command line"))
check("3.4 the procedure carries no 'informe apenas'", !corpus.contains("informe apenas"))

// ---------------------------------------------------------------------------
// 4. Prohibitions and site scan
// ---------------------------------------------------------------------------
def badPare = []
def badParada = []
mdFiles.each { File f ->
    f.readLines().eachWithIndex { String line, int i ->
        if (line ==~ /(?i).*\bpare\b.*/ && !(line =~ codePattern)) badPare << "${f.name}:${i + 1}: ${line}"
        if (line.contains("PARADA DURA") && !(line =~ codePattern) && !(line =~ /STOP-XXX/)) badParada << "${f.name}:${i + 1}: ${line}"
    }
}
check("4.1 every line with pare cites a registered code: ${badPare}", badPare.isEmpty())
check("4.2 every PARADA DURA block cites a code: ${badParada}", badParada.isEmpty())

def regras03 = new File(procedure, "07-atributos-e-tipos-do-contrato/03-serializar-atributos.md").getText("UTF-8")
check("4.3 the invalid list stops with STOP-DER-02 and has no fallback",
        regras03.contains("pare com STOP-DER-02") && !regras03.contains("O desfecho é o de"))

def secretHits = []
["(?i)(password|passwd|secret|token|api[_-]?key)\\s*[:=]", "AKIA[0-9A-Z]{16}", "sk-[A-Za-z0-9]{20,}", "-----BEGIN [A-Z ]*PRIVATE KEY-----"].each { regex ->
    def m = (corpus =~ regex)
    while (m.find()) secretHits << m.group()
}
check("4.4 the procedure carries no secret pattern: ${secretHits}", secretHits.isEmpty())

def files = []
if (procedure.isDirectory()) procedure.eachFileRecurse { if (it.isFile()) files << it }
check("4.5 the procedure carries 54 files: ${files.size()}", files.size() == 54)
check("4.6 the procedure carries 48 Markdown and 6 JSON",
        files.count { it.name.endsWith(".md") } == 48 && files.count { it.name.endsWith(".json") } == 6)

def categories = ["01-entrada-e-mapa-do-procedimento", "02-resolucao-das-entradas-do-spec", "03-preparacao-do-agente", "04-classificacao-e-identidade-do-contrato", "05-gerenciamento-de-modulos", "06-coordenadas-e-destino-da-geracao", "07-atributos-e-tipos-do-contrato", "08-decisao-e-materializacao-do-contrato", "09-montagem-do-comando-maven", "10-relato-do-contrato", "11-execucao-e-relatorio-final", "12-templates-de-contrato", "13-referencias-normativas-do-procedimento"]
def distribution = categories.collect { String category ->
    def dir = new File(procedure, category)
    dir.isDirectory() ? dir.listFiles().findAll { it.isFile() }.size() : -1
}
check("4.7 the distribution is 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5: ${distribution}",
        distribution == [2, 6, 2, 3, 4, 3, 10, 4, 2, 2, 5, 6, 5])

// ---------------------------------------------------------------------------
// 5. Opt-in: the installed artifact carries the contract
// ---------------------------------------------------------------------------
if (System.getProperty("eda.verify.installed.jar") == "true") {
    def jar = new File(System.getProperty("user.home"),
            ".m2/repository/com/eda-archetype/eda-archetype/0.0.1-SNAPSHOT/eda-archetype-0.0.1-SNAPSHOT.jar")
    check("5.1 the installed artifact exists", jar.isFile())
    if (jar.isFile()) {
        def zip = new java.util.zip.ZipFile(jar)
        def entryZip = zip.getEntry("llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md")
        def a1Zip = zip.getEntry("llm-maven-flags-inference/13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md")
        def a2Zip = zip.getEntry("llm-maven-flags-inference/13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md")
        def installedEntry = entryZip == null ? "" : zip.getInputStream(entryZip).getText("UTF-8")
        def installedA1 = a1Zip == null ? "" : zip.getInputStream(a1Zip).getText("UTF-8")
        def installedA2 = a2Zip == null ? "" : zip.getInputStream(a2Zip).getText("UTF-8")
        zip.close()
        check("5.2 the installed entry carries the Gates", installedEntry.contains("Gate D"))
        check("5.3 the installed A2 carries 19 stop codes",
                (installedA2 =~ codePattern).collect { it }.unique().size() == 19)
        check("5.4 the installed A2 carries STOP-DER-02", installedA2.contains("STOP-DER-02"))
        check("5.5 the installed A1 carries the dictionary",
                installedA1.contains("command line") && installedA1.contains("# A1"))
    }
}

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
