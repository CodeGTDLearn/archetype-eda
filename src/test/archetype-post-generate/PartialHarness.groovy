import java.nio.file.Path
import java.nio.file.Paths
import java.security.MessageDigest

/**
 * Shared harness for the PARTIAL archetype suites.
 *
 * It mirrors what the build and the Maven Archetype Plugin do, without
 * requiring the module to be built:
 *   - composes the post-processor from the same fragments, in the same order
 *     and with the same single-source imports rule as the composer;
 *   - derives the 14 shared models from the shell source through
 *     DeriveSharedTemplates.groovy into a throw-away directory (cached per
 *     harness instance and removed at JVM exit);
 *   - keeps the partial's own resources (for example, the minimal pom.xml)
 *     accessible through partialResource(String);
 *   - creates a throw-away target application (pom.xml + ApiStarter.java +
 *     src/test/resources) and simulates the fileset copy of the 14 models;
 *   - evaluates the composed fragment with the same binding the plugin builds
 *     (`request.outputDirectory`, `request.artifactId`, `request.properties`).
 *
 * In this phase, template(String) still reads the source tree so the older
 * suites keep working; the newer suites use derivedTemplate(String).
 *
 * It is a test helper, not a suite (it is not listed in the runners).
 */
class PartialHarness {

    /**
     * Minimal stand-in for the archetype request. A Map cannot be used here:
     * `map.properties` returns the MAP properties, not the `properties` key.
     */
    static class FakeRequest {
        String outputDirectory
        String artifactId
        Properties properties
    }


    static final String SENTINEL = "__eda_partial_sentinel__"
    static final String MODULE = "feature-archetype"
    static final String ASSETS = MODULE + "/src/main/resources/META-INF"
    static final String TEMPLATES = MODULE + "/src/main/resources/archetype-resources"

    /** The 4 main models copied by fileset-19. */
    static final List<String> MAIN_MODELS = [
            "Entity.java",
            "EntityController.java",
            "EntityRepository.java",
            "EntityService.java"
    ]

    /** The 10 fixed contract models copied by fileset-20. */
    static final List<String> CONTRACT_MODELS = [
            "ContractAttributes.java",
            "ContractJson.java",
            "ContractKeyDiscardTest.java",
            "ContractKeyNormalizationTest.java",
            "ContractKeys.java",
            "ContractNames.java",
            "ContractNavigation.java",
            "EntityFields.java",
            "MalformedContractTest.java",
            "TechnicalIdMappingTest.java"
    ]

    /** The canonical composition order (a copy of the composer contract). */
    static final List<String> SECTIONS = [
            "body-02-header.groovy",
            "body-03-logging-variables.groovy",
            "body-04-global-variables.groovy",
            "body-05-path-root-variables.groovy",
            "body-06-path-src-main-variables.groovy",
            "body-07-path-src-test-variables.groovy",
            "body-08-partial-guard.groovy",
            "VARIABLES",
            "GENERATORS",
            "SNIPPETS",
            "body-11-footer.groovy",
            "body-12-file-functions.groovy",
            "body-13-folder-functions.groovy",
            "body-14-java-source-functions.groovy"
    ]

    static File module() { new File(MODULE) }

    static File metadataFile() {
        new File(MODULE, "src/main/resources/META-INF/maven/archetype-metadata.xml")
    }

    static File body(String name) { new File(ASSETS, "archetype_post_generate_body/" + name) }

    static File generator(String name) { new File(ASSETS, "archetype_post_generate_generators/" + name) }

    static File snippet(String name) { new File(ASSETS, "archetype_post_generate_snippets/" + name) }

    static File variable(String name) { new File(ASSETS, "archetype_post_generate_variables/" + name) }

    /** Cache of the derived model root; the derivation runs once per instance. */
    private File derivedRootCache = null

    static File template(String relative) { new File(TEMPLATES, relative) }

    /**
     * Derives the 14 shared models from the shell source into a throw-away
     * directory and returns the `archetype-resources` root. The first call
     * runs DeriveSharedTemplates.groovy; the next calls reuse the cache.
     * The temporary tree is removed at JVM exit.
     */
    File derivedRoot() {
        if (derivedRootCache != null && derivedRootCache.isDirectory()) {
            return derivedRootCache
        }
        File script = new File(MODULE, "src/main/groovy/DeriveSharedTemplates.groovy")
        if (!script.isFile()) {
            throw new IllegalStateException("Missing derivation script: ${script.path}")
        }
        File shellRoot = new File("src/main/resources/archetype-resources").absoluteFile
        File temp = File.createTempDir("partial-derived-", "")
        File root = new File(temp, "archetype-resources")
        Object derivation = new GroovyShell(PartialHarness.class.classLoader).parse(script)
        derivation.derive(shellRoot, temp)
        if (!root.isDirectory()) {
            throw new IllegalStateException("The derivation did not produce ${root.path}")
        }
        derivedRootCache = root
        registerForDeletion(temp)
        return root
    }

    /** A derived model path relative to the derived `archetype-resources` root. */
    File derivedTemplate(String relative) { new File(derivedRoot(), relative) }

    /** A resource that belongs to the partial itself (for example, the minimal pom.xml). */
    static File partialResource(String relative) { new File(TEMPLATES, relative) }

    /** Registers the whole temporary tree for deletion at JVM exit (children first). */
    private static void registerForDeletion(File file) {
        file.deleteOnExit()
        if (file.isDirectory()) {
            file.listFiles()?.each { File child -> registerForDeletion(child) }
        }
    }

    static File propertyFragment(String key) {
        File dir = new File(MODULE, "src/main/resources/META-INF/maven/archetype_metadata_required_properties")
        def match = dir.listFiles()?.find { it.isFile() && it.name.endsWith("-" + key + ".xml") }
        return match
    }

    static List<File> assets(String group) {
        File dir = new File(ASSETS, "archetype_post_generate_" + group)
        def files = dir.listFiles()
        if (files == null) return []
        return files.findAll { it.isFile() && it.name.endsWith(".groovy") }.sort { it.name }
    }

    /** Same rule as body-05: artifact/pom, then output/pom, then artifact. */
    static File resolveRoot(File outputDirectory, String artifactId) {
        File artifactCandidate = new File(outputDirectory, artifactId)
        if (new File(artifactCandidate, "pom.xml").isFile()) return artifactCandidate
        if (new File(outputDirectory, "pom.xml").isFile()) return outputDirectory
        return artifactCandidate
    }

    /** The 9 reused options with the catalog defaults (the other option is `package`). */
    static Map<String, String> defaultProps() {
        Map<String, String> props = new LinkedHashMap<String, String>()
        props.put("package", "it.app")
        props.put("entity_name", "MyEntity")
        props.put("entity_package_name", "myentity")
        props.put("enable_custom_entity_attributes", "false")
        props.put("custom_entity_attributes_list", "String:name")
        props.put("custom_entity_attribute_imports", "none")
        props.put("contract_enum_definitions", "none")
        props.put("contract_nested_type_definitions", "none")
        props.put("entity_contract_file_path", "none")
        props.put("enable_lombok_support", "false")
        return props
    }

    /** Removes active and commented import lines (the composer owns the imports). */
    static String stripImports(String content) {
        def lines = content.readLines()
        def filtered = lines.findAll { String line ->
            !(line ==~ /^\s*import.*/ || line ==~ /^\s*\/\/\s*import.*/)
        }
        return filtered.join("\n") + "\n"
    }

    /** Composes the post-processor from the SOURCES (no build required). */
    static String compose() {
        File importsFile = body("body-01-imports.groovy")
        if (!importsFile.isFile()) {
            throw new IllegalStateException("Missing imports fragment: ${importsFile.path}")
        }
        StringBuilder sb = new StringBuilder()
        importsFile.eachLine("UTF-8") { String line ->
            sb.append(line.replaceAll("/", "")).append("\n")
        }
        SECTIONS.each { String section ->
            if (section == "VARIABLES") {
                assets("variables").each { sb.append(stripImports(it.getText("UTF-8"))) }
            } else if (section == "GENERATORS") {
                assets("generators").each { sb.append(stripImports(it.getText("UTF-8"))) }
            } else if (section == "SNIPPETS") {
                assets("snippets").each { sb.append(stripImports(it.getText("UTF-8"))) }
            } else {
                File f = body(section)
                if (!f.isFile()) throw new IllegalStateException("Missing body fragment: ${f.path}")
                sb.append(stripImports(f.getText("UTF-8")))
            }
        }
        return sb.toString()
    }

    /** Creates a throw-away application with a pom.xml, an entry class and the test tree. */
    static File newApplication(String name = "app", String basePackage = "it.app",
                               boolean withTestResources = true, boolean withEntry = true) {
        File temp = File.createTempDir("partial-app-", "")
        temp.deleteOnExit()
        File root = new File(temp, name)
        root.mkdirs()
        seed(root, "pom.xml",
                "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
                        "<project><modelVersion>4.0.0</modelVersion>\n" +
                        "  <groupId>" + basePackage + "</groupId>\n" +
                        "  <artifactId>" + name + "</artifactId>\n" +
                        "  <version>0.0.1-SNAPSHOT</version>\n" +
                        "  <packaging>jar</packaging>\n</project>\n")
        if (withEntry) {
            seed(root, "src/main/java/" + basePackage.replace('.', '/') + "/ApiStarter.java",
                    "package " + basePackage + ";\n\npublic class ApiStarter {\n}\n")
        }
        if (withTestResources) {
            seed(root, "src/test/resources/.keep", "")
        }
        return root
    }

    /** Simulates the fileset copy of the 14 models the plugin performs BEFORE the post-processor. */
    static void seedModels(File root, Map<String, String> props) {
        String basePackage = (props.package ?: "it.app").trim()
        String entityPackage = (props.entity_package_name ?: "myentity").trim()
        String entityName = (props.entity_name ?: "MyEntity").trim()
        String basePath = basePackage.replace('.', '/')
        String entityPath = basePath + "/" + entityPackage

        MAIN_MODELS.each { String model ->
            String className = model.replace("Entity", entityName).replace(".java", "")
            seed(root, "src/main/java/" + entityPath + "/" + className + ".java",
                    "package " + basePackage + "." + entityPackage + ";\n\n" +
                            "public class " + className + " {\n}\n")
        }
        CONTRACT_MODELS.each { String model ->
            seed(root, "src/test/java/" + entityPath + "/contract/" + model,
                    "package " + basePackage + "." + entityPackage + ".contract;\n\n" +
                            "class " + model.replace(".java", "") + " {\n}\n")
        }
    }

    /**
     * Runs the composed post-processor exactly like the plugin:
     * `outputDirectory` and `artifactId` select the project root through the
     * body-05 rule; `props` become request.properties.
     */
    static Map runInvocation(File outputDirectory, String artifactId, Map<String, String> overrides,
                             boolean copyModels = true) {
        Map<String, String> props = defaultProps()
        (overrides ?: [:]).each { key, value -> props[key] = value == null ? "" : value.toString() }

        File projectRoot = resolveRoot(outputDirectory, artifactId)
        projectRoot.mkdirs()
        if (copyModels) seedModels(projectRoot, props)

        Properties properties = new Properties()
        props.each { key, value -> properties.put(key, value) }

        Binding binding = new Binding()
        binding.setVariable("request", new FakeRequest(outputDirectory: outputDirectory.absolutePath,
                                                       artifactId: artifactId,
                                                       properties: properties))
        binding.setVariable("log_text", "")

        ByteArrayOutputStream buffer = new ByteArrayOutputStream()
        PrintStream originalOut = System.out
        Throwable error = null
        try {
            System.setOut(new PrintStream(buffer, true, "UTF-8"))
            new GroovyShell(PartialHarness.class.classLoader, binding)
                    .evaluate(compose() + "\nreturn_log = log_text\n")
        } catch (Throwable t) {
            error = t
        } finally {
            System.setOut(originalOut)
        }
        Map<String, Object> variables = binding.getVariables()
        return [ok: error == null, error: error, projectRoot: projectRoot,
                props: props, log: variables["return_log"]?.toString() ?: "",
                output: buffer.toString("UTF-8")]
    }

    /** Convenience: the project root is <parent>/<folder> with a pom.xml. */
    static Map run(File projectRoot, Map<String, String> overrides, boolean copyModels = true) {
        return runInvocation(projectRoot.parentFile, projectRoot.name, overrides, copyModels)
    }

    /** Seeds a file under root. */
    static File seed(File root, String relative, String content) {
        File f = new File(root, relative)
        f.parentFile.mkdirs()
        f.setText(content, "UTF-8")
        return f
    }

    /** Every file under root, relative, sorted, with '/' separators. */
    static List<String> files(File root) {
        List<String> result = []
        root.eachFileRecurse { File f ->
            if (f.isFile()) {
                result << root.toPath().relativize(f.toPath()).toString().replace('\\', '/')
            }
        }
        return result.sort()
    }

    /** Every directory under root, relative, sorted, with '/' separators. */
    static List<String> folders(File root) {
        List<String> result = []
        root.eachDirRecurse { File d ->
            result << root.toPath().relativize(d.toPath()).toString().replace('\\', '/')
        }
        return result.sort()
    }

    /** SHA-256 of the file content, used to prove a tree was not touched. */
    static String hash(File file) {
        MessageDigest digest = MessageDigest.getInstance("SHA-256")
        return digest.digest(file.bytes).encodeHex().toString()
    }

    static Map<String, String> treeHashes(File root) {
        Map<String, String> hashes = [:]
        files(root).each { String relative -> hashes[relative] = hash(new File(root, relative)) }
        return hashes
    }

    /** Resolves the ENTITY refs of a metadata file, so the descriptor can be read without Maven. */
    static String flattenMetadata(File metadata) {
        String text = metadata.getText("UTF-8")
        Map<String, String> entities = [:]
        (text =~ /<!ENTITY\s+([A-Za-z0-9_.-]+)\s+SYSTEM\s+"([^"]+)">/).each { m ->
            entities[m[1]] = m[2]
        }
        StringBuilder sb = new StringBuilder()
        def matcher = text =~ /&([A-Za-z0-9_.-]+);/
        int last = 0
        while (matcher.find()) {
            sb.append(text.substring(last, matcher.start()))
            String name = matcher.group(1)
            File included = new File(metadata.parentFile, entities[name] ?: "")
            sb.append(included.isFile() ? included.getText("UTF-8") : matcher.group(0))
            last = matcher.end()
        }
        sb.append(text.substring(last))
        return sb.toString()
    }

    static Map<String, String> catalogDefaults(File metadata) {
        Map<String, String> defaults = [:]
        String flat = flattenMetadata(metadata)
        (flat =~ /(?s)<requiredProperty\s+key="([^"]+)"\s*>\s*<defaultValue>(.*?)<\/defaultValue>/).each { m ->
            defaults[m[1]] = m[2]
        }
        return defaults
    }

    static int requiredPropertyCount(File metadata) {
        String flat = flattenMetadata(metadata)
        return (flat =~ /<requiredProperty\s/).count
    }

    static int fileSetCount(File metadata) {
        String flat = flattenMetadata(metadata)
        return (flat =~ /<fileSet\s/).count
    }
}
