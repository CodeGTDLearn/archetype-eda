/**
 * Contract test for the DESTINATION OF GENERATION (feature 017).
 *
 * The destination is the 5th entry of the operator spec. It travels in the
 * NATIVE property outputDirectory of the archetype generation goal — it is
 * NOT a catalog flag — and the procedure must never presume it.
 *
 * This suite proves, by reading the PACKAGED procedure:
 *
 *   A. the procedure tree keeps the 54 files;
 *   B. the PASTA DE DESTINO marker is declared where the rule lives;
 *   C. the native property is emitted in the command line;
 *   D. the destination is kept OUT of the contract meta-keys and out of the
 *      provenance table;
 *   E. the procedure carries no absolute user path and no post-generation move;
 *   F. the catalog counts are unchanged and the property is not a flag;
 *   G. (opt-in) the INSTALLED artifact carries the rule.
 */
def procedure = new File("src/main/resources/llm-maven-flags-inference")
def packaged = new File("target/classes/llm-maven-flags-inference")
def catalogFile = new File("target/classes/META-INF/maven/archetype-metadata.xml")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}

def read = { String relative ->
    new File(packaged, relative).getText("UTF-8")
}

def p00 = read("01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md")
def pDestino = read("02-resolucao-das-entradas-do-spec/03-resolver-o-destino-da-entrada.md")
def p03 = read("06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md")
def p04 = read("09-montagem-do-comando-maven/01-montar-template-do-comando-maven.md")
def p05 = read("11-execucao-e-relatorio-final/01-executar-geracao-do-modulo-com-maven.md")
def p07 = read("11-execucao-e-relatorio-final/05-emitir-relatorio-final.md")
def r01 = read("04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md")
def r10 = read("10-relato-do-contrato/01-relatar-proveniencia.md")

// ---------------------------------------------------------------------------
// A. the procedure tree keeps the locked count
// ---------------------------------------------------------------------------
def sourceFiles = []
if (procedure.isDirectory()) procedure.eachFileRecurse { if (it.isFile()) sourceFiles << it }
check("1.1 the procedure carries exactly 54 procedure files: ${sourceFiles.size()}", sourceFiles.size() == 54)

def packagedFiles = []
if (packaged.isDirectory()) packaged.eachFileRecurse { if (it.isFile()) packagedFiles << it }
check("1.2 target/classes/llm-maven-flags-inference carries the same 54 files: ${packagedFiles.size()}", packagedFiles.size() == 54)

def categories = ["01-entrada-e-mapa-do-procedimento", "02-resolucao-das-entradas-do-spec", "03-preparacao-do-agente", "04-classificacao-e-identidade-do-contrato", "05-gerenciamento-de-modulos", "06-coordenadas-e-destino-da-geracao", "07-atributos-e-tipos-do-contrato", "08-decisao-e-materializacao-do-contrato", "09-montagem-do-comando-maven", "10-relato-do-contrato", "11-execucao-e-relatorio-final", "12-templates-de-contrato", "13-referencias-normativas-do-procedimento"]
def distribution = categories.collect { String category ->
    def dir = new File(procedure, category)
    dir.isDirectory() ? dir.listFiles().findAll { it.isFile() }.size() : -1
}
check("1.3 the distribution is 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5: ${distribution}",
        distribution == [2, 6, 2, 3, 4, 3, 10, 4, 2, 2, 5, 6, 5])

// ---------------------------------------------------------------------------
// B. the marker is declared where the rule lives
// ---------------------------------------------------------------------------
check("2.1 01/01 declares the PASTA DE DESTINO marker", p00.contains("PASTA DE DESTINO"))
check("2.2 04/01 declares the PASTA DE DESTINO marker", r01.contains("PASTA DE DESTINO"))
check("2.3 01/01 lists the destination as the 6th spec entry",
        p00.contains("pasta de destino da geração"))
check("2.4 01/01 declares the destination gate", p00.contains("Gate D"))
check("2.5 02/03 forbids a presumed destination", pDestino.contains("Nunca presuma destino"))
check("2.6 02/03 forbids a destination inside the archetype tree",
        pDestino.contains("proibido de forma **absoluta**"))

// ---------------------------------------------------------------------------
// C. the native property is emitted in the command line
// ---------------------------------------------------------------------------
check("3.1 09/01 command line carries -DoutputDirectory", p04.contains("-DoutputDirectory"))
check("3.2 06/03 declares the outputDirectory property", p03.contains("outputDirectory"))
check("3.3 11/05 final report carries the destination path",
        p07.contains("destino de geração: caminho absoluto"))
check("3.4 06/03 declares the property as native, not a catalog flag",
        p03.contains("nativa do plugin"))
check("3.5 11/01 distinguishes the output destination from the execution directory",
        p05.contains("não onde o Maven roda"))
check("3.6 06/03 instructs displaying the destination before executing",
        p03.contains("antes de executar"))

// ---------------------------------------------------------------------------
// D. the destination stays outside the contract and outside the provenance
// ---------------------------------------------------------------------------
check("4.1 04/01 keeps the marker out of the contract keys",
        r01.contains("não é chave de contrato"))
def metaKeyLine = r01.readLines().find { it.contains("meta-chaves (`entityName`") }
def originalMetaKeys = ["entityName", "entity", "package", "description", "attributes", "fields"]
check("4.2 04/01 keeps exactly the six contract meta-keys",
        metaKeyLine != null && originalMetaKeys.every { metaKeyLine.contains(it) })
check("4.3 the destination marker is not one of the contract meta-keys",
        metaKeyLine != null && !metaKeyLine.contains("PASTA DE DESTINO"))
check("4.4 10/01 keeps the destination out of the provenance table",
        r10.contains("não é flag"))

// ---------------------------------------------------------------------------
// E. the procedure carries no user path and no post-generation move
// ---------------------------------------------------------------------------
def corpus = packagedFiles.collect { it.getText("UTF-8") }.join("\n")
check("5.0 the packaged procedure is readable: ${packagedFiles.size()} files", packagedFiles.size() == 54)
check("5.1 the procedure carries no absolute user path",
        !corpus.contains("C:\\Users\\") && !corpus.contains("/Users/") && !corpus.contains("/home/"))
check("5.2 the procedure carries no robocopy", !corpus.toLowerCase().contains("robocopy"))
def hardcodedCd = corpus.readLines().any { it.trim() ==~ /cd [A-Za-z]:.*/ }
check("5.3 the procedure carries no hardcoded drive change", !hardcodedCd)
check("5.4 the procedure carries no post-generation move instruction",
        !corpus.toLowerCase().contains("/move"))

// ---------------------------------------------------------------------------
// F. the catalog is unchanged and the property is not a flag
// ---------------------------------------------------------------------------
int propertyCount = -1
int fileSetCount = -1
if (catalogFile.isFile()) {
    def catalog = new XmlSlurper(false, false).parse(catalogFile)
    propertyCount = catalog.requiredProperties.requiredProperty.size()
    fileSetCount = catalog.fileSets.fileSet.size()
}
check("6.1 the built catalog has 29 required properties: ${propertyCount}", propertyCount == 29)
check("6.2 the built catalog has 13 file sets: ${fileSetCount}", fileSetCount == 13)
def catalogText = catalogFile.isFile() ? catalogFile.getText("UTF-8") : ""
check("6.3 outputDirectory is NOT a catalog flag",
        !catalogText.contains('key="outputDirectory"'))
check("6.4 the marker PASTA DE DESTINO is NOT a catalog flag",
        !catalogText.contains('key="PASTA DE DESTINO"'))

// ---------------------------------------------------------------------------
// G. opt-in: the installed artifact carries the rule
// ---------------------------------------------------------------------------
if (System.getProperty("eda.verify.installed.jar") == "true") {
    def jar = new File(System.getProperty("user.home"),
            ".m2/repository/com/eda-archetype/eda-archetype/0.0.1-SNAPSHOT/eda-archetype-0.0.1-SNAPSHOT.jar")
    check("7.1 the installed artifact exists", jar.isFile())
    if (jar.isFile()) {
        def zip = new java.util.zip.ZipFile(jar)
        def entry = zip.getEntry("llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/03-resolver-o-destino-da-entrada.md")
        def installed = entry == null ? "" : zip.getInputStream(entry).getText("UTF-8")
        zip.close()
        check("7.2 the installed artifact carries the destination rule",
                installed.contains("PASTA DE DESTINO"))
    }
}

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
