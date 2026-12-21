/**
 * ArchetypePromptAuditStamper -- copia e sela o procedimento empacotado e gera o manifesto.
 *
 * Executado pelo groovy-maven-plugin na fase process-resources.
 * Os arquivos-fonte de llm-maven-flags-inference/ nunca são alterados.
 */

import java.nio.charset.StandardCharsets
import java.security.MessageDigest

// Test seam: PromptAuditStamperContractTest sets eda.promptAudit.testFixture=true when
// it evaluates this script against a temporary fixture, to exercise build-failure paths
// without touching the real source/target trees or real seals. Normal builds ignore the
// override properties below because testFixture is false/absent.
final boolean TEST_FIXTURE = System.getProperty("eda.promptAudit.testFixture") == "true"
final String SOURCE_DIR = TEST_FIXTURE
        ? System.getProperty("eda.promptAudit.sourceDir", "src/main/resources/llm-maven-flags-inference")
        : "src/main/resources/llm-maven-flags-inference"
final String TARGET_DIR = TEST_FIXTURE
        ? System.getProperty("eda.promptAudit.targetDir", "target/classes/llm-maven-flags-inference")
        : "target/classes/llm-maven-flags-inference"
final String MANIFEST_PATH = TEST_FIXTURE
        ? System.getProperty("eda.promptAudit.manifestPath", "target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv")
        : "target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv"
final String INSTRUCTION_PATH = TEST_FIXTURE
        ? System.getProperty("eda.promptAudit.instructionPath", "src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md")
        : "src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md"
final String ENTRY_PROMPT = "01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md"
final String MAP_PATH = "01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md"
final String FORCE_SEAL = TEST_FIXTURE ? System.getProperty("eda.promptAudit.testForceSeal", "") : ""
final List<String> CATEGORIES = [
        "01-entrada-e-mapa-do-procedimento",
        "02-resolucao-das-entradas-do-spec",
        "03-preparacao-do-agente",
        "04-classificacao-e-identidade-do-contrato",
        "05-gerenciamento-de-modulos",
        "06-coordenadas-e-destino-da-geracao",
        "07-atributos-e-tipos-do-contrato",
        "08-decisao-e-materializacao-do-contrato",
        "09-montagem-do-comando-maven",
        "10-relato-do-contrato",
        "11-execucao-e-relatorio-final",
        "12-templates-de-contrato",
        "13-referencias-normativas-do-procedimento"
]
final List<Integer> EXPECTED_DISTRIBUTION = [2, 6, 2, 3, 4, 3, 10, 4, 2, 2, 5, 6, 5]
final Map<String, String> CONDITIONS = [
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

def fail = { String message ->
    throw new IllegalStateException("[ArchetypePromptAuditStamper] " + message)
}

def encodeValue = { String value ->
    value.getBytes(StandardCharsets.UTF_8).collect { byte b ->
        int c = b & 0xff
        boolean safe = (c >= 'A'.charAt(0) && c <= 'Z'.charAt(0)) ||
                (c >= 'a'.charAt(0) && c <= 'z'.charAt(0)) ||
                (c >= '0'.charAt(0) && c <= '9'.charAt(0)) ||
                c == '-'.charAt(0) || c == '_'.charAt(0) || c == '.'.charAt(0) ||
                c == '~'.charAt(0) || c == '/'.charAt(0)
        safe ? ((char) c).toString() : String.format("%%%02X", c)
    }.join("")
}

def listFilesRecursive = { File root ->
    def out = []
    if (root.isDirectory()) {
        root.eachFileRecurse { File f -> if (f.isFile()) out << f }
    }
    out
}

def relativePath = { File root, File file ->
    root.toPath().relativize(file.toPath()).toString().replace('\\', '/')
}

def sealFor = { String relPath, byte[] sourceBytes ->
    if (!FORCE_SEAL.isEmpty()) {
        return FORCE_SEAL
    }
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

File sourceDir = new File(SOURCE_DIR)
File targetDir = new File(TARGET_DIR)
File manifestFile = new File(MANIFEST_PATH)
File instructionFile = new File(INSTRUCTION_PATH)
File mapFile = new File(sourceDir, MAP_PATH)

if (!sourceDir.isDirectory()) {
    fail("pasta-fonte ausente: ${sourceDir.path}")
}
if (!mapFile.isFile()) {
    fail("mapa ausente: ${mapFile.path}")
}
if (!instructionFile.isFile()) {
    fail("modelo de instrução ausente: ${instructionFile.path}")
}

def mapEntries = []
mapFile.eachLine("UTF-8") { String line ->
    if (!line.startsWith("|")) {
        return
    }
    def cols = line.split("\\|", -1)
    if (cols.length < 4) {
        return
    }
    String first = cols[1].trim()
    if (!(first ==~ /\d+/)) {
        return
    }
    String rawPath = cols[2].trim()
    if (!(rawPath.startsWith("`") && rawPath.endsWith("`") && rawPath.length() > 2)) {
        fail("mapa com linha de inventário inválida: ${line}")
    }
    mapEntries << [order: first as int, path: rawPath.substring(1, rawPath.length() - 1)]
}

if (mapEntries.size() != 54) {
    fail("mapa deve listar 54 arquivos; encontrado ${mapEntries.size()}")
}
def mapOrders = mapEntries.collect { it.order }
if (mapOrders != (1..54).toList()) {
    fail("mapa deve ter ordem 1 a 54; encontrado ${mapOrders}")
}
def mapPaths = mapEntries.collect { it.path }
if (mapPaths.toSet().size() != 54) {
    fail("mapa deve ter 54 caminhos únicos")
}
if (CONDITIONS.size() != 11) {
    fail("tabela de condições deve ter 11 itens; encontrado ${CONDITIONS.size()}")
}
def categoryOf = { String p -> p.contains('/') ? p.substring(0, p.indexOf('/')) : '' }
def mapDistribution = CATEGORIES.collect { String category -> mapEntries.count { categoryOf(it.path) == category } }
if (mapDistribution != EXPECTED_DISTRIBUTION) {
    fail("mapa não segue a distribuição esperada 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5; encontrado ${mapDistribution}")
}

def sourceFiles = listFilesRecursive(sourceDir)
def sourceByPath = sourceFiles.collectEntries { File f -> [relativePath(sourceDir, f), f] }
if (sourceFiles.size() != 54 || sourceByPath.size() != 54) {
    fail("pasta-fonte deve ter 54 arquivos; encontrado ${sourceFiles.size()}")
}
if ((mapPaths as Set) != (sourceByPath.keySet() as Set)) {
    fail("mapa e pasta-fonte divergem")
}
int mdCount = sourceFiles.count { it.name.endsWith(".md") }
int jsonCount = sourceFiles.count { it.name.endsWith(".json") }
if (mdCount != 48 || jsonCount != 6) {
    fail("pasta-fonte deve ter 48 Markdown e 6 JSON; encontrado ${mdCount} Markdown e ${jsonCount} JSON")
}
def sourceDistribution = CATEGORIES.collect { String category -> listFilesRecursive(new File(sourceDir, category)).size() }
if (sourceDistribution != EXPECTED_DISTRIBUTION) {
    fail("pasta-fonte não segue a distribuição esperada 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5; encontrado ${sourceDistribution}")
}

def sealsByPath = [:]
mapEntries.each { entry ->
    File sourceFile = sourceByPath[entry.path]
    if (sourceFile == null) {
        fail("arquivo do mapa ausente na pasta-fonte: ${entry.path}")
    }
    sealsByPath[entry.path] = sealFor(entry.path, sourceFile.bytes)
}
if (sealsByPath.values().toSet().size() != 54) {
    fail("selos repetidos entre os 54 arquivos")
}

if (targetDir.exists() && !targetDir.deleteDir()) {
    fail("não foi possível limpar a cópia empacotada: ${targetDir.path}")
}
if (!targetDir.mkdirs()) {
    fail("não foi possível criar a cópia empacotada: ${targetDir.path}")
}

String instructionText = instructionFile.getText("UTF-8")
        .replace("\r\n", "\n")
        .replace("\r", "\n")
        .trim()
if (instructionText.isEmpty()) {
    fail("modelo de instrução vazio: ${instructionFile.path}")
}

mapEntries.each { entry ->
    String relPath = entry.path
    File sourceFile = sourceByPath[relPath]
    File targetFile = new File(targetDir, relPath)
    File parent = targetFile.parentFile
    if (!parent.exists() && !parent.mkdirs()) {
        fail("não foi possível criar diretório ${parent.path}")
    }
    if (relPath.endsWith(".json")) {
        targetFile.bytes = sourceFile.bytes
    } else if (relPath.endsWith(".md")) {
        String base = new String(sourceFile.bytes, StandardCharsets.UTF_8)
        if (!(base.endsWith("\r\n") || base.endsWith("\n"))) {
            base = base + "\r\n"
        }
        String sealLine = "<!-- EDA-PROMPT-SEAL: ${sealsByPath[relPath]} -->"
        String packagedText
        if (relPath == ENTRY_PROMPT) {
            String block = instructionText.replace("\n", "\r\n")
            packagedText = base + "\r\n" + block + "\r\n\r\n" + sealLine + "\r\n"
        } else {
            packagedText = base + "\r\n" + sealLine + "\r\n"
        }
        targetFile.setText(packagedText, "UTF-8")
    } else {
        fail("formato não suportado no procedimento: ${relPath}")
    }
}

StringBuilder manifestText = new StringBuilder()
manifestText.append("# EDA-PROMPT-AUDIT MANIFEST v1\n")
mapEntries.each { entry ->
    int order = entry.order
    String policy = order <= 43 ? "sempre" : (order <= 49 ? "condicional" : "sob-demanda")
    String condition = ""
    if (policy != "sempre") {
        condition = CONDITIONS[entry.path]
        if (condition == null || condition.trim().isEmpty()) {
            fail("condição objetiva ausente para ${entry.path}")
        }
    }
    manifestText.append("entry|order=").append(order)
            .append("|path=").append(encodeValue(entry.path))
            .append("|seal=").append(sealsByPath[entry.path])
            .append("|policy=").append(policy)
            .append("|condition=").append(encodeValue(condition))
            .append("\n")
}
File manifestParent = manifestFile.parentFile
if (!manifestParent.exists() && !manifestParent.mkdirs()) {
    fail("não foi possível criar diretório do manifesto: ${manifestParent.path}")
}
manifestFile.setText(manifestText.toString(), "UTF-8")
if (!manifestFile.isFile() || manifestFile.length() == 0) {
    fail("manifesto não foi gravado: ${manifestFile.path}")
}

println "[ArchetypePromptAuditStamper] Copiou e selou ${mapEntries.size()} arquivos em ${targetDir.path}"
println "[ArchetypePromptAuditStamper] Gerou ${manifestFile.path}"
