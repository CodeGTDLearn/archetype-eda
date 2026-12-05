/**
 * Single-source guard for the PARTIAL archetype.
 *
 * Proves that the partial has no local copies of the 14 shared models, that the
 * derived root is produced from the shell source, and that the derivation is
 * stable (13 identical copies + 1 transformed entity). The guard also exercises
 * synthetic trees: the previous tree (14 copies), the final tree, a reinserted
 * copy, a divergent model, an extra transformation, a removed marker and a file
 * outside the 14 known paths.
 *
 * The partial tree can be overridden with
 *   -Deda.single.source.tree=<path>
 * The default is feature-archetype/src/main/resources/archetype-resources/.
 *
 * Run from repo root:
 *   groovy src/test/archetype-post-generate/PartialSingleSourceGuardTest.groovy
 */
import java.util.Arrays

def loader = new GroovyClassLoader(this.class.classLoader)
def h = loader.parseClass(new File("src/test/archetype-post-generate/PartialHarness.groovy")).newInstance()

int failures = 0
def check = { String n, boolean c -> if (c) { println "PASS: ${n}" } else { println "FAIL: ${n}"; failures++ } }

// ---------------------------------------------------------------------------
// Contract: the 14 shared models
// ---------------------------------------------------------------------------
def ENTITY = "src/main/java/__entity_package_name__/__entity_name__.java"
def MAIN_COPIES = [
        "src/main/java/__entity_package_name__/__entity_name__Controller.java",
        "src/main/java/__entity_package_name__/__entity_name__Repository.java",
        "src/main/java/__entity_package_name__/__entity_name__Service.java"
]
def CONTRACT_COPIES = [
        "src/test/java/__entity_package_name__/contract/ContractAttributes.java",
        "src/test/java/__entity_package_name__/contract/ContractJson.java",
        "src/test/java/__entity_package_name__/contract/ContractKeyDiscardTest.java",
        "src/test/java/__entity_package_name__/contract/ContractKeyNormalizationTest.java",
        "src/test/java/__entity_package_name__/contract/ContractKeys.java",
        "src/test/java/__entity_package_name__/contract/ContractNames.java",
        "src/test/java/__entity_package_name__/contract/ContractNavigation.java",
        "src/test/java/__entity_package_name__/contract/EntityFields.java",
        "src/test/java/__entity_package_name__/contract/MalformedContractTest.java",
        "src/test/java/__entity_package_name__/contract/TechnicalIdMappingTest.java"
]
def COPY_MODELS = MAIN_COPIES + CONTRACT_COPIES
def ALL_MODELS = [ENTITY] + COPY_MODELS
def CONTRACT_JSON = "src/test/java/__entity_package_name__/contract/ContractJson.java"
def GOLDEN = new File("src/test/resources/partial/single-source/entity-expected.java")

/**
 * The five divergence checks. Each one is independent and returns a count or a
 * boolean; `violations` turns them into messages.
 */
class DivergenceGuard {
    /**
     * Enumerates the whole partial tree. The only file allowed is the minimal
     * pom.xml, so any model outside the 14 known paths is caught too.
     */
    static List<String> unexpectedFiles(File partialSource) {
        List<String> found = []
        if (partialSource.isDirectory()) {
            partialSource.eachFileRecurse { File file ->
                if (file.isFile()) {
                    String relative = partialSource.toPath().relativize(file.toPath()).toString().replace('\\', '/')
                    if (relative != "pom.xml") found << relative
                }
            }
        }
        return found.sort()
    }

    static int copyCount(File partialSource, List<String> models) {
        return models.count { String relative -> new File(partialSource, relative).isFile() }
    }

    static int derivedCount(File derivedRoot, List<String> models) {
        return models.count { String relative -> new File(derivedRoot, relative).isFile() }
    }

    static int identicalCount(File shellRoot, File derivedRoot, List<String> models) {
        return models.count { String relative ->
            File shell = new File(shellRoot, relative)
            File derived = new File(derivedRoot, relative)
            return shell.isFile() && derived.isFile() && Arrays.equals(shell.bytes, derived.bytes)
        }
    }

    static boolean entityMatchesGolden(File derivedRoot, File golden, String entityRelative) {
        File derived = new File(derivedRoot, entityRelative)
        return derived.isFile() && golden.isFile() && Arrays.equals(derived.bytes, golden.bytes)
    }

    static boolean contractJsonMatchesShell(File derivedRoot, File shellRoot, String jsonRelative) {
        File derived = new File(derivedRoot, jsonRelative)
        File shell = new File(shellRoot, jsonRelative)
        return derived.isFile() && shell.isFile() && Arrays.equals(derived.bytes, shell.bytes)
    }
}

def resolvePartialSource = {
    String value = System.getProperty("eda.single.source.tree",
            "feature-archetype/src/main/resources/archetype-resources")
    return new File(value)
}

def violations = { File partialSource, File shellRoot, File derivedRoot ->
    List<String> found = []
    List<String> unexpected = DivergenceGuard.unexpectedFiles(partialSource)
    if (!unexpected.isEmpty()) {
        found << "the partial tree has ${unexpected.size()} unexpected file(s) besides the minimal pom.xml: ${unexpected.join(', ')}"
    }
    int copies = DivergenceGuard.copyCount(partialSource, ALL_MODELS)
    if (copies > 0) {
        found << "${copies} local model copy/copies remain under ${partialSource}"
    }
    int derived = DivergenceGuard.derivedCount(derivedRoot, ALL_MODELS)
    if (derived != 14) {
        found << "the derived root has ${derived} of 14 models under ${derivedRoot}"
    }
    int identical = DivergenceGuard.identicalCount(shellRoot, derivedRoot, COPY_MODELS)
    if (identical != 13) {
        found << "the derived root has ${identical} of 13 identical copies"
    }
    if (!DivergenceGuard.entityMatchesGolden(derivedRoot, GOLDEN, ENTITY)) {
        found << "the derived entity differs from the golden ${GOLDEN.path}"
    }
    if (!DivergenceGuard.contractJsonMatchesShell(derivedRoot, shellRoot, CONTRACT_JSON)) {
        found << "the derived ContractJson differs from the shell"
    }
    return found
}

def tempDirs = []
def newTemp = { String prefix ->
    File dir = File.createTempDir(prefix, "")
    tempDirs << dir
    return dir
}
def deleteTree(File file) {
    if (file.isDirectory()) file.listFiles()?.each { File child -> deleteTree(child) }
    file.delete()
}
def copyTree = { File source, File target ->
    source.eachFileRecurse { File file ->
        if (file.isFile()) {
            File out = new File(target, source.toPath().relativize(file.toPath()).toString())
            out.parentFile.mkdirs()
            out.bytes = file.bytes
        }
    }
    return target
}
def seedModels = { File root, File fromRoot ->
    ALL_MODELS.each { String relative ->
        File target = new File(root, relative)
        target.parentFile.mkdirs()
        target.bytes = new File(fromRoot, relative).bytes
    }
    return root
}

def partialSource = resolvePartialSource()
def shellRoot = new File("src/main/resources/archetype-resources")
def derivedRoot = h.derivedRoot()

// ---------------------------------------------------------------------------
// 1) The real tree
// ---------------------------------------------------------------------------
def realViolations = violations(partialSource, shellRoot, derivedRoot)
check("1.1 the real partial tree has 0 local model copies",
        DivergenceGuard.copyCount(partialSource, ALL_MODELS) == 0)
check("1.2 the guard passes on the real tree: ${realViolations}", realViolations.isEmpty())
check("1.3 the derived root has 14 models",
        DivergenceGuard.derivedCount(derivedRoot, ALL_MODELS) == 14)
check("1.4 the derived root has 13 identical copies",
        DivergenceGuard.identicalCount(shellRoot, derivedRoot, COPY_MODELS) == 13)
check("1.5 the derived entity matches the golden",
        DivergenceGuard.entityMatchesGolden(derivedRoot, GOLDEN, ENTITY))
check("1.6 the derived ContractJson matches the shell",
        DivergenceGuard.contractJsonMatchesShell(derivedRoot, shellRoot, CONTRACT_JSON))
check("1.7 the real partial tree contains only the minimal pom.xml",
        new File(partialSource, "pom.xml").isFile() && DivergenceGuard.unexpectedFiles(partialSource).isEmpty())

// ---------------------------------------------------------------------------
// 2) Synthetic trees
// ---------------------------------------------------------------------------
def previousTree = seedModels(newTemp("guard-previous-"), derivedRoot)
def previousViolations = violations(previousTree, shellRoot, derivedRoot)
check("2.1 the previous tree with 14 local copies fails",
        previousViolations.any { it.contains("local model copy") })

def finalTree = newTemp("guard-final-")
new File(finalTree, "pom.xml").setText("<project/>", "UTF-8")
check("2.2 the final tree (only the minimal pom) passes",
        violations(finalTree, shellRoot, derivedRoot).isEmpty())

def reinsertedTree = newTemp("guard-reinserted-")
new File(reinsertedTree, "pom.xml").setText("<project/>", "UTF-8")
File reinserted = new File(reinsertedTree, ENTITY)
reinserted.parentFile.mkdirs()
reinserted.bytes = new File(derivedRoot, ENTITY).bytes
def reinsertedViolations = violations(reinsertedTree, shellRoot, derivedRoot)
check("2.3 a reinserted entity copy fails",
        reinsertedViolations.any { it.contains("local model copy") })

def divergentTree = copyTree(derivedRoot, newTemp("guard-divergent-"))
File divergentModel = new File(divergentTree, MAIN_COPIES[0])
divergentModel.setText(divergentModel.getText("UTF-8") + "\n// divergent\n", "UTF-8")
def divergentViolations = violations(partialSource, shellRoot, divergentTree)
check("2.4 a divergent copied model fails",
        divergentViolations.any { it.contains("identical") })

def extraTree = copyTree(derivedRoot, newTemp("guard-extra-"))
File extraEntity = new File(extraTree, ENTITY)
extraEntity.setText(extraEntity.getText("UTF-8").replace("public Long get", "public Long getX"), "UTF-8")
def extraViolations = violations(partialSource, shellRoot, extraTree)
check("2.5 an extra transformation fails",
        extraViolations.any { it.contains("golden") })

def markerShell = newTemp("guard-marker-shell-")
seedModels(markerShell, shellRoot)
File markerEntity = new File(markerShell, ENTITY)
markerEntity.setText(markerEntity.getText("UTF-8")
        .replace('#if(${enable_custom_entity_attributes} == "false")\r\n', ''), "UTF-8")
Throwable markerError = null
try {
    Object derivation = new GroovyShell(this.class.classLoader)
            .parse(new File("feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy"))
    derivation.derive(markerShell, newTemp("guard-marker-out-"))
} catch (Throwable t) {
    markerError = t
}
check("2.6 a removed marker makes the derivation fail",
        markerError != null && markerError.message.contains("expected exactly 1"))

def extraFileTree = newTemp("guard-extra-file-")
new File(extraFileTree, "pom.xml").setText("<project/>", "UTF-8")
File extraFile = new File(extraFileTree, "src/main/java/__entity_package_name__/Extra.java")
extraFile.parentFile.mkdirs()
extraFile.setText("class Extra {}", "UTF-8")
def extraFileViolations = violations(extraFileTree, shellRoot, derivedRoot)
check("2.7 a model outside the 14 known paths fails",
        extraFileViolations.any { it.contains("unexpected") && it.contains("Extra.java") })

// ---------------------------------------------------------------------------
// 3) The alternate tree property
// ---------------------------------------------------------------------------
String originalTree = System.getProperty("eda.single.source.tree")
try {
    System.clearProperty("eda.single.source.tree")
    check("3.1 the default tree is the partial archetype-resources",
            resolvePartialSource().absolutePath ==
                    new File("feature-archetype/src/main/resources/archetype-resources").absolutePath)
    System.setProperty("eda.single.source.tree", finalTree.absolutePath)
    check("3.2 the alternate tree is accepted via -Deda.single.source.tree",
            resolvePartialSource().absolutePath == finalTree.absolutePath)
} finally {
    if (originalTree == null) {
        System.clearProperty("eda.single.source.tree")
    } else {
        System.setProperty("eda.single.source.tree", originalTree)
    }
}

tempDirs.each { deleteTree(it) }

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
