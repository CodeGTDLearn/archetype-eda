/**
 * Composition gate for the PARTIAL post-processor.
 *
 * Proves the composer contract:
 *   - the canonical order (body -> variables -> generators -> snippets ->
 *     footer -> functions) holds in the composed source;
 *   - every fragment carries its marker;
 *   - imports have a single source (body-01) and the composed script compiles;
 *   - the log switch is owned by the partial (no catalog option);
 *   - no fragment cites an option outside the 9 + package.
 *
 * Run from repo root:
 *   groovy src/test/archetype-post-generate/PartialPostProcessorCompositionTest.groovy
 */
def h = new GroovyClassLoader(this.class.classLoader)
        .parseClass(new File("src/test/archetype-post-generate/PartialHarness.groovy")).newInstance()

int failures = 0
def check = { String n, boolean c -> if (c) { println "PASS: ${n}" } else { println "FAIL: ${n}"; failures++ } }

def module = new File("feature-archetype")
def composer = new File(module, "src/main/groovy/PartialFeatureArchetypePostGenerateComposer.groovy")
def composerText = composer.isFile() ? composer.getText("UTF-8") : ""
def composed = h.compose()

// ---------------------------------------------------------------------------
// 1) The composed source is complete and compiles
// ---------------------------------------------------------------------------
check("1.1 the composer exists", composer.isFile())
check("1.2 the composed source is not empty", composed.length() > 1000)
def compiled = true
try {
    new GroovyShell(this.class.classLoader).parse(composed)
} catch (Throwable t) {
    compiled = false
    println "  compile error: ${t.message}"
}
check("1.3 the composed source compiles", compiled)

// ---------------------------------------------------------------------------
// 2) Canonical order
// ---------------------------------------------------------------------------
def order = [
        "BODY-02-HEADER.GROOVY",
        "BODY-03-LOGGING-VARIABLES.GROOVY",
        "BODY-04-GLOBAL-VARIABLES.GROOVY",
        "BODY-05-PATH-ROOT-VARIABLES.GROOVY",
        "BODY-06-PATH-SRC-MAIN-VARIABLES.GROOVY",
        "BODY-07-PATH-SRC-TEST-VARIABLES.GROOVY",
        "BODY-08-PARTIAL-GUARD.GROOVY",
        "VARIABLES-13-ENTITY_NAME.GROOVY",
        "VARIABLES-20-ENTITY_CONTRACT_FILE_PATH.GROOVY",
        "GENERATOR-01-CONTRACT_ENUM_DEFINITIONS.GROOVY",
        "GENERATOR-03-ENTITY_CONTRACT_FILE_PATH.GROOVY",
        "GENERATOR-04-CONTRACT_SCHEMA_TESTS.GROOVY",
        "SNIPPET-20-CONTRACT_SCHEMA_TEST.GROOVY",
        "BODY-11-FOOTER.GROOVY",
        "BODY-12-FILE-FUNCTIONS.GROOVY",
        "BODY-13-FOLDER-FUNCTIONS.GROOVY",
        "BODY-14-JAVA-SOURCE-FUNCTIONS.GROOVY"
]
def indexes = order.collect { composed.indexOf(it) }
check("2.1 every canonical fragment is present in order: ${indexes}",
        indexes.every { it >= 0 } && indexes == indexes.sort(false))
check("2.2 the guard runs before the generators",
        composed.indexOf("BODY-08-PARTIAL-GUARD.GROOVY") <
                composed.indexOf("GENERATOR-01-CONTRACT_ENUM_DEFINITIONS.GROOVY"))
check("2.3 the generators run before snippet-20",
        composed.indexOf("GENERATOR-04-CONTRACT_SCHEMA_TESTS.GROOVY") <
                composed.indexOf("SNIPPET-20-CONTRACT_SCHEMA_TEST.GROOVY"))

// The composer owns the same list; a body section cannot be dropped silently.
def composerSections = (composerText =~ /"(body-\d{2}-[a-z0-9-]+\.groovy)"/).collect { it[1] }.unique()
def missingInComposer = order.findAll { it.startsWith("BODY-") }
        .collect { it.toLowerCase().replace(".groovy", ".groovy") }
        .findAll { String name -> !composerSections.contains(name) }
check("2.4 every body fragment is listed in SECTIONS: ${missingInComposer}", missingInComposer.isEmpty())

// ---------------------------------------------------------------------------
// 3) Markers and the three non-empty dynamic groups
// ---------------------------------------------------------------------------
def markers = []
h.assets("variables").each { markers << [it, "VARIABLES-" + it.name.replace("variables-", "").toUpperCase()] }
h.assets("generators").each { markers << [it, it.name.toUpperCase()] }
h.assets("snippets").each { markers << [it, it.name.toUpperCase()] }
["body-02-header.groovy", "body-03-logging-variables.groovy", "body-04-global-variables.groovy",
 "body-05-path-root-variables.groovy", "body-06-path-src-main-variables.groovy",
 "body-07-path-src-test-variables.groovy", "body-08-partial-guard.groovy",
 "body-11-footer.groovy", "body-12-file-functions.groovy", "body-13-folder-functions.groovy",
 "body-14-java-source-functions.groovy"].each { String name ->
    markers << [h.body(name), name.toUpperCase()]
}
def missingMarkers = markers.findAll { File f, String marker ->
    !f.getText("UTF-8").contains("// " + marker)
}.collect { it[0].name }
check("3.1 every fragment carries its composer marker: ${missingMarkers}", missingMarkers.isEmpty())
check("3.2 the VARIABLES group is not empty", h.assets("variables").size() == 6)
check("3.3 the GENERATORS group is not empty", h.assets("generators").size() == 4)
check("3.4 the SNIPPETS group is not empty", h.assets("snippets").size() == 1)

// ---------------------------------------------------------------------------
// 4) Imports have a single source
// ---------------------------------------------------------------------------
def declaredImports = h.body("body-01-imports.groovy").readLines("UTF-8")
        .collect { it.replaceAll("/", "").trim() }
        .findAll { it ==~ /^import\s+\S.*$/ } as Set
check("4.1 body-01 declares the imports: ${declaredImports}", !declaredImports.isEmpty())
def activeImports = composed.readLines().findAll { it ==~ /^import\s+\S.*$/ }*.trim() as Set
check("4.2 the composed source only carries declared imports: ${activeImports - declaredImports}",
        declaredImports.containsAll(activeImports))
def undeclaredImports = []
["body-05-path-root-variables.groovy", "body-06-path-src-main-variables.groovy",
 "body-07-path-src-test-variables.groovy", "body-13-folder-functions.groovy",
 "body-14-java-source-functions.groovy"].each { String name ->
    h.body(name).readLines("UTF-8").findAll { it ==~ /^\s*import\s+\S.*$/ }.each { String line ->
        if (!declaredImports.contains(line.trim())) undeclaredImports << "${name}:${line.trim()}"
    }
}
check("4.3 no fragment declares an import outside body-01: ${undeclaredImports}", undeclaredImports.isEmpty())

// ---------------------------------------------------------------------------
// 5) The log switch belongs to the partial, not to the catalog
// ---------------------------------------------------------------------------
check("5.1 the log switch is a function of the partial",
        composed.contains("partialPostGenerateLogEnabled()"))
check("5.2 the log switch reads its own system property",
        composed.contains("eda.feature.post.generate.log"))
check("5.3 the log defaults to false",
        composed.contains("System.getProperty('eda.feature.post.generate.log', 'false')"))
check("5.4 the log header names the partial",
        composed.contains("EDa-FEATURE-ARCHETYPE LOG:  STARTING") &&
                composed.contains("EDa-FEATURE-ARCHETYPE LOG:  ENDING"))
def partialCatalog = h.flattenMetadata(h.metadataFile())
check("5.5 the log switch is not a catalog option",
        !(partialCatalog =~ /key="eda\.feature\.post\.generate\.log"/).find())

// ---------------------------------------------------------------------------
// 6) No option outside the 9 + package is cited
// ---------------------------------------------------------------------------
def forbidden = []
def forbiddenBlock = composerText =~ /(?s)FORBIDDEN_OPTIONS = \[(.*?)\] as Set/
if (forbiddenBlock.find()) {
    forbidden = (forbiddenBlock.group(1) =~ /'([a-z0-9_]+)'/).collect { it[1] }
}
def cited = forbidden.findAll { String option ->
    (composed =~ /(?<![A-Za-z0-9_])${java.util.regex.Pattern.quote(option)}(?![A-Za-z0-9_])/).find()
}
check("6.1 the composer declares the forbidden options: ${forbidden.size()}", !forbidden.isEmpty())
check("6.2 no forbidden option is cited by a fragment: ${cited}", cited.isEmpty())

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
