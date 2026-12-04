/**
 * Definition gate for the PARTIAL archetype module.
 *
 * Proves the module shape without building it:
 *   - GAV, packaging and partial=true;
 *   - exactly 9 reused options and 2 filesets;
 *   - 14 models (4 main + 10 contract), 9 byte-identical to the shell and a
 *     controlled difference in ContractJson;
 *   - no option outside the 9 + `package`, no old contract path;
 *   - the shell keeps 35 options and 18 filesets.
 *
 * Opt-in: with -Deda.verify.installed.jar=true the INSTALLED jar is checked
 * too (flattened descriptor without DOCTYPE, 9/2, 14 models, no test
 * dependency).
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

def contractTemplates = h.template("src/test/java/__entity_package_name__/contract")
def contractModels = contractTemplates.listFiles()?.findAll { it.isFile() && it.name.endsWith(".java") } ?: []
check("2.5 the 10 contract models exist: ${contractModels*.name}", contractModels.size() == 10)
def mainModels = []
["__entity_name__.java", "__entity_name__Controller.java",
 "__entity_name__Repository.java", "__entity_name__Service.java"].each { String name ->
    if (h.template("src/main/java/__entity_package_name__/" + name).isFile()) mainModels << name
}
check("2.6 the 4 main models exist: ${mainModels}", mainModels.size() == 4)
check("2.7 the module totals 14 models", mainModels.size() + contractModels.size() == 14)

// ---------------------------------------------------------------------------
// 3) The 9 identical templates and the controlled ContractJson difference
// ---------------------------------------------------------------------------
def shellContract = new File("src/main/resources/archetype-resources/src/test/java/__entity_package_name__/contract")
def differing = []
contractModels.findAll { it.name != "ContractJson.java" }.each { File f ->
    File shell = new File(shellContract, f.name)
    if (!shell.isFile() || shell.getText("UTF-8") != f.getText("UTF-8")) {
        differing << f.name
    }
}
check("3.1 the 9 contract models are byte-identical to the shell: ${differing}", differing.isEmpty())

def partialJson = new File(contractTemplates, "ContractJson.java")
def shellJson = new File(shellContract, "ContractJson.java")
def partialJsonText = partialJson.isFile() ? partialJson.getText("UTF-8") : ""
def shellJsonText = shellJson.isFile() ? shellJson.getText("UTF-8") : ""
check("3.2 ContractJson differs from the shell", partialJsonText != shellJsonText)
check("3.3 the partial ContractJson resolves the resource relative to its own package",
        partialJsonText.contains('CONTRACT_RESOURCE = "contract.json"'))
check("3.4 the shell ContractJson resolves the resource from the package path",
        shellJsonText.contains('ContractJson.class.getPackageName().replace'))
def normalize = { String text -> text.replaceAll(/\s+/, " ").trim() }
def partialJsonNormalized = normalize(partialJsonText)
        .replace('CONTRACT_RESOURCE = "contract.json"', 'CONTRACT_RESOURCE = X')
def shellJsonNormalized = normalize(shellJsonText)
        .replace("CONTRACT_RESOURCE = \"/\" + ContractJson.class.getPackageName().replace('.', '/') + \"/contract.json\"",
                'CONTRACT_RESOURCE = X')
check("3.5 the controlled difference is limited to CONTRACT_RESOURCE",
        partialJsonNormalized == shellJsonNormalized)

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
            def packagedPom = zip.getEntry("META-INF/maven/com.eda-archetype/eda-feature-archetype/pom.xml")
            def packagedPomText = packagedPom == null ? "" : zip.getInputStream(packagedPom).getText("UTF-8")
            check("6.7 the artifact pom declares no test dependency",
                    !(packagedPomText =~ /<scope>test<\/scope>/).find() && !packagedPomText.contains("junit"))
        } finally {
            zip.close()
        }
    }
}

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
