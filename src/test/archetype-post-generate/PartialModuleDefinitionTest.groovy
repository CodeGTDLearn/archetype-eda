/**
 * Definition gate for the PARTIAL archetype module.
 *
 * Proves the module shape without building it:
 *   - GAV, packaging and partial=true;
 *   - exactly 9 reused options and 2 filesets;
 *   - 14 models (4 main + 10 contract) derived from the shell: 13 byte-identical
 *     and 1 transformed entity;
 *   - no option outside the 9 + `package`, no old contract path;
 *   - the shell keeps 35 options and 18 filesets.
 *
 * Opt-in: with -Deda.verify.installed.jar=true the INSTALLED jar is checked
 * too (flattened descriptor without DOCTYPE, 9/2, 14 models, entity without
 * authentication, ContractJson in the shell form, no test dependency).
 *
 * Run from repo root:
 *   groovy src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy
 */
import java.util.zip.ZipFile

def h = new GroovyClassLoader(this.class.classLoader)
        .parseClass(new File("src/test/archetype-post-generate/PartialHarness.groovy")).newInstance()

int failures = 0
def check = { String n, boolean c -> if (c) { println "PASS: ${n}" } else { println "FAIL: ${n}"; failures++ } }

def module = new File("feature-archetype")
def pom = new File(module, "pom.xml")
def metadata = h.metadataFile()

// ---------------------------------------------------------------------------
// 1) GAV, packaging and partial mode
// ---------------------------------------------------------------------------
check("1.1 the partial module exists", module.isDirectory() && pom.isFile())
def pomText = pom.isFile() ? pom.getText("UTF-8") : ""
check("1.2 the partial GAV is com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT",
        (pomText =~ /<groupId>com\.eda-archetype<\/groupId>/).find() &&
                (pomText =~ /<artifactId>eda-feature-archetype<\/artifactId>/).find() &&
                (pomText =~ /<version>0\.0\.1-SNAPSHOT<\/version>/).find())
check("1.3 the partial packaging is maven-archetype",
        (pomText =~ /<packaging>maven-archetype<\/packaging>/).find())

def metadataText = metadata.isFile() ? metadata.getText("UTF-8") : ""
check("1.4 the partial descriptor declares partial=true",
        (metadataText =~ /<archetype-descriptor[\s\S]*?partial="true"/).find())

// ---------------------------------------------------------------------------
// 2) 9 options, 2 filesets, 14 models
// ---------------------------------------------------------------------------
def addedFiles = []
check("2.1 the partial declares exactly 9 required properties",
        h.requiredPropertyCount(metadata) == 9)
check("2.2 the partial declares exactly 2 file sets",
        h.fileSetCount(metadata) == 2)

def expectedOptions = ["entity_name", "entity_package_name", "enable_custom_entity_attributes",
                       "custom_entity_attributes_list", "custom_entity_attribute_imports",
                       "contract_enum_definitions", "contract_nested_type_definitions",
                       "entity_contract_file_path", "enable_lombok_support"]
def declaredOptions = (metadataText =~ /&property-\d+-([a-z_]+);/).collect { it[1] }.sort()
check("2.3 the 9 declared options are exactly the reused ones: ${declaredOptions}",
        declaredOptions == expectedOptions.sort())
def propertyFiles = new File(module, "src/main/resources/META-INF/maven/archetype_metadata_required_properties")
        .listFiles()?.findAll { it.isFile() && it.name.endsWith(".xml") } ?: []
check("2.4 the 9 option fragments exist: ${propertyFiles*.name}", propertyFiles.size() == 9)

def contractTemplates = h.derivedTemplate("src/test/java/__entity_package_name__/contract")
def contractModels = contractTemplates.listFiles()?.findAll { it.isFile() && it.name.endsWith(".java") } ?: []
check("2.5 the 10 contract models exist: ${contractModels*.name}", contractModels.size() == 10)
def mainModels = []
["__entity_name__.java", "__entity_name__Controller.java",
 "__entity_name__Repository.java", "__entity_name__Service.java"].each { String name ->
    if (h.derivedTemplate("src/main/java/__entity_package_name__/" + name).isFile()) mainModels << name
}
check("2.6 the 4 main models exist: ${mainModels}", mainModels.size() == 4)
check("2.7 the module totals 14 models", mainModels.size() + contractModels.size() == 14)
def minimalPom = h.partialResource("pom.xml")
def minimalPomText = minimalPom.isFile() ? minimalPom.getText("UTF-8") : ""
check("2.8 the minimal pom is a partial resource with generation placeholders: ${minimalPom.path}",
        minimalPom.isFile() && minimalPom.absolutePath != pom.absolutePath &&
                minimalPomText.contains('<groupId>${groupId}</groupId>') &&
                minimalPomText.contains('<artifactId>${artifactId}</artifactId>'))

// ---------------------------------------------------------------------------
// 3) The model matrix: 13 byte-identical + 1 transformed entity
// ---------------------------------------------------------------------------
def shellMain = new File("src/main/resources/archetype-resources/src/main/java/__entity_package_name__")
def shellContract = new File("src/main/resources/archetype-resources/src/test/java/__entity_package_name__/contract")
def sameBytes = { File left, File right ->
    left.isFile() && right.isFile() && h.hash(left) == h.hash(right)
}

def contractDiffering = contractModels.findAll { File f ->
    !sameBytes(new File(shellContract, f.name), f)
}.collect { it.name }
check("3.1 the 10 contract models are byte-identical to the shell: ${contractDiffering}",
        contractDiffering.isEmpty() && contractModels.size() == 10)

def mainCopies = ["__entity_name__Controller.java", "__entity_name__Repository.java",
                  "__entity_name__Service.java"]
def mainDiffering = mainCopies.findAll { String name ->
    !sameBytes(new File(shellMain, name),
            h.derivedTemplate("src/main/java/__entity_package_name__/" + name))
}
check("3.2 the 3 main copies are byte-identical to the shell: ${mainDiffering}",
        mainDiffering.isEmpty() && mainCopies.size() == 3)

def derivedEntity = h.derivedTemplate("src/main/java/__entity_package_name__/__entity_name__.java")
def shellEntity = new File(shellMain, "__entity_name__.java")
def entityText = derivedEntity.isFile() ? derivedEntity.getText("UTF-8") : ""
check("3.3 the entity is transformed (differs from the shell)",
        derivedEntity.isFile() && shellEntity.isFile() && h.hash(shellEntity) != h.hash(derivedEntity))
check("3.4 the entity has no authentication block",
        !entityText.contains("private String username;") &&
                !entityText.contains("private String password;") &&
                !entityText.contains("getUsername") && !entityText.contains("setUsername") &&
                !entityText.contains("getPassword") && !entityText.contains("setPassword") &&
                !entityText.contains('public ${entity_name}(Long ${id_field}, String username, String password)'))
check("3.5 the entity keeps the partial accessors guard",
        entityText.contains('#if(${enable_lombok_support} == "false")'))
def entityBytes = derivedEntity.isFile() ? derivedEntity.bytes : new byte[0]
def shellBytes = shellEntity.isFile() ? shellEntity.bytes : new byte[0]
def endsWithCrlf = entityBytes.length >= 2 &&
        entityBytes[entityBytes.length - 2] == (byte) 13 &&
        entityBytes[entityBytes.length - 1] == (byte) 10
def shellEndsWithCrlf = shellBytes.length >= 2 &&
        shellBytes[shellBytes.length - 2] == (byte) 13 &&
        shellBytes[shellBytes.length - 1] == (byte) 10
def doubleCrlf = entityBytes.length >= 4 &&
        entityBytes[entityBytes.length - 4] == (byte) 13 &&
        entityBytes[entityBytes.length - 3] == (byte) 10
check("3.6 the entity preserves the shell template's trailing newline",
        endsWithCrlf == shellEndsWithCrlf && !doubleCrlf)
def identicalCount = (contractModels.size() - contractDiffering.size()) +
        (mainCopies.size() - mainDiffering.size())
check("3.7 the matrix is 13 identical + 1 transformed (13 of 14)",
        identicalCount == 13 && h.hash(shellEntity) != h.hash(derivedEntity))

// ---------------------------------------------------------------------------
// 4) No old path, no option outside the 9 + package
// ---------------------------------------------------------------------------
def partialSources = []
module.eachFileRecurse { File f ->
    if (f.isFile() && (f.name.endsWith(".java") || f.name.endsWith(".groovy") ||
            f.name.endsWith(".xml") || f.name.endsWith(".md")) &&
            !f.absolutePath.contains("target")) {
        partialSources << f
    }
}
def oldPathHits = partialSources.findAll { File f ->
    String text = f.getText("UTF-8")
    text.contains("src/test/resources/contracts") || text.contains("/contracts/contract.json")
}.collect { it.name }
check("4.1 no partial source cites the old contract path: ${oldPathHits}", oldPathHits.isEmpty())

def composer = new File(module, "src/main/groovy/PartialFeatureArchetypePostGenerateComposer.groovy")
def composerText = composer.isFile() ? composer.getText("UTF-8") : ""
def allowedBlock = composerText =~ /(?s)ALLOWED_OPTIONS = \[(.*?)\] as Set/
def allowedOptions = allowedBlock.find() ? (allowedBlock.group(1) =~ /'([a-z0-9_]+)'/).collect { it[1] }.sort() : []
check("4.2 the composer allows exactly the 9 options + package: ${allowedOptions}",
        allowedOptions == (expectedOptions + ["package"]).sort())

def fragmentReads = []
h.assets("variables").each { File f -> fragmentReads << [f, f.getText("UTF-8")] }
h.assets("generators").each { File f -> fragmentReads << [f, f.getText("UTF-8")] }
h.assets("snippets").each { File f -> fragmentReads << [f, f.getText("UTF-8")] }
def unauthorized = []
fragmentReads.each { File f, String text ->
    (text =~ /properties\s*\?\.\s*([A-Za-z_][A-Za-z0-9_]*)/).each { m ->
        if (!(expectedOptions + ["package"]).contains(m[1])) unauthorized << "${f.name}:${m[1]}"
    }
}
check("4.3 no fragment reads an option outside the 9 + package: ${unauthorized}", unauthorized.isEmpty())
check("4.4 the descriptor declares no option besides the 9",
        declaredOptions.size() == 9 && (declaredOptions - expectedOptions).isEmpty())

// ---------------------------------------------------------------------------
// 5) The shell keeps 35 options and 18 filesets
// ---------------------------------------------------------------------------
def shellMetadata = new File("src/main/resources/META-INF/maven/archetype-metadata.xml")
check("5.1 the shell descriptor source exists", shellMetadata.isFile())
check("5.2 the shell keeps 35 required properties", h.requiredPropertyCount(shellMetadata) == 35)
check("5.3 the shell keeps 18 file sets", h.fileSetCount(shellMetadata) == 18)

// ---------------------------------------------------------------------------
// 6) OPT-IN: the installed JAR carries the flattened descriptor and 14 models
// ---------------------------------------------------------------------------
if (!"true".equalsIgnoreCase(System.getProperty("eda.verify.installed.jar", "false"))) {
    println "SKIP: the installed JAR check is opt-in (-Deda.verify.installed.jar=true)"
} else {
    def localRepo = new File(System.getProperty("user.home"), ".m2/repository")
    def jar = new File(localRepo,
            "com/eda-archetype/eda-feature-archetype/0.0.1-SNAPSHOT/eda-feature-archetype-0.0.1-SNAPSHOT.jar")
    check("6.1 the installed partial jar exists: ${jar.path}", jar.isFile())
    if (jar.isFile()) {
        ZipFile zip = new ZipFile(jar)
        try {
            def entries = zip.entries().collect { it.name }
            def descriptorEntry = zip.getEntry("META-INF/maven/archetype-metadata.xml")
            check("6.2 the jar carries the descriptor", descriptorEntry != null)
            def descriptorText = descriptorEntry == null ? "" : zip.getInputStream(descriptorEntry)
                    .getText("UTF-8")
            check("6.3 the jar descriptor has no DOCTYPE", !descriptorText.contains("<!DOCTYPE"))
            check("6.4 the jar descriptor declares 9 properties",
                    (descriptorText =~ /<requiredProperty\s/).count == 9)
            check("6.5 the jar descriptor declares 2 file sets",
                    (descriptorText =~ /<fileSet\s/).count == 2)
            def models = entries.findAll { it.startsWith("archetype-resources/") && it.endsWith(".java") }
            check("6.6 the jar carries 14 models: ${models.size()}", models.size() == 14)
            def entityEntry = zip.getEntry("archetype-resources/src/main/java/__entity_package_name__/__entity_name__.java")
            def entityJarText = entityEntry == null ? "" : zip.getInputStream(entityEntry).getText("UTF-8")
            check("6.7 the jar entity has no authentication block",
                    entityEntry != null &&
                            entityJarText.contains('#if(${enable_lombok_support} == "false")') &&
                            !entityJarText.contains("private String username;") &&
                            !entityJarText.contains("private String password;"))
            def jsonEntry = zip.getEntry("archetype-resources/src/test/java/__entity_package_name__/contract/ContractJson.java")
            def jsonJarText = jsonEntry == null ? "" : zip.getInputStream(jsonEntry).getText("UTF-8")
            check("6.8 the jar ContractJson uses the shell form",
                    jsonEntry != null &&
                            jsonJarText.contains("ContractJson.class.getPackageName().replace('.', '/')"))
            def packagedPom = zip.getEntry("META-INF/maven/com.eda-archetype/eda-feature-archetype/pom.xml")
            def packagedPomText = packagedPom == null ? "" : zip.getInputStream(packagedPom).getText("UTF-8")
            check("6.9 the artifact pom declares no test dependency",
                    !(packagedPomText =~ /<scope>test<\/scope>/).find() && !packagedPomText.contains("junit"))
        } finally {
            zip.close()
        }
    }
}

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
