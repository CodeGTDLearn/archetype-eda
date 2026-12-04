/**
 * PartialFeatureArchetypePostGenerateComposer -- Compositor do pos-processador
 * do archetype parcial.
 *
 * Monta target/classes/META-INF/archetype-post-generate.groovy a partir dos
 * fragmentos de src/main/resources/META-INF/archetype_post_generate_*, na ordem
 * canonica declarada em SECTIONS. Roda em build-time (process-resources) pelo
 * groovy-maven-plugin; o arquivo composto e empacotado no JAR do parcial e
 * executado pelo Maven Archetype Plugin depois da geracao.
 *
 * Regras desta fase (Fase 1):
 *   - Os grupos VARIABLES, GENERATORS e SNIPPETS podem estar vazios; as fases
 *     seguintes os preenchem.
 *   - Todo fragmento de body/ precisa declarar o marcador
 *     "// <NOME-DO-ARQUIVO-EM-MAIUSCULAS>".
 *   - Os imports ativos dos fragmentos sao removidos e recompostos a partir de
 *     body-01-imports.groovy, a fonte unica dos imports.
 */

// ---------------------------------------------------------------------------
// SECTIONS -- fonte unica da verdade da ordem
// ---------------------------------------------------------------------------
// body-01-imports.groovy NAO entra nesta lista: ele e o preludio prependido
// (com os "/" removidos), como no compositor do shell.

final List<String> DYNAMIC_SECTIONS = ["VARIABLES", "GENERATORS", "SNIPPETS"]

final List<String> SECTIONS = [
        "body-02-header.groovy",                    // 02: Properties properties = request.properties
        "body-03-logging-variables.groovy",         // 03: infraestrutura do log
        "body-04-global-variables.groovy",          // 04: project_package e entity_folder
        "body-05-path-root-variables.groovy",       // 05: regra de raiz do projeto
        "body-06-path-src-main-variables.groovy",   // 06: caminhos de src/main
        "body-07-path-src-test-variables.groovy",   // 07: caminhos de src/test
        "body-08-partial-guard.groovy",             // 08: guarda antes dos geradores
        "VARIABLES",                                // (dinamico) bindings das opcoes
        "GENERATORS",                               // (dinamico) geradores de fontes
        "SNIPPETS",                                 // (dinamico) ajustes e limpezas
        "body-11-footer.groovy",                    // 11: fechamento do log
        "body-12-file-functions.groovy",            // 12: helpers de arquivo
        "body-13-folder-functions.groovy",          // 13: helpers de pasta
        "body-14-java-source-functions.groovy"      // 14: helpers de fontes Java
]

// ---------------------------------------------------------------------------
// Paths
// ---------------------------------------------------------------------------

// The Maven JVM keeps the invocation directory as working directory, so the
// module root is taken from `project.basedir` when the plugin exposes it. The
// fallback covers `mvn -f feature-archetype/pom.xml ...` run from the repo root.
def moduleRoot = null
try {
    moduleRoot = new File(project.basedir.toString())
} catch (MissingPropertyException ignored) {
    moduleRoot = null
}
if (moduleRoot == null ||
        !new File(moduleRoot, "src/main/resources/META-INF/archetype_post_generate_body").isDirectory()) {
    def cwd = new File(".").absoluteFile
    moduleRoot = [cwd, new File(cwd, "feature-archetype")].find { candidate ->
        new File(candidate, "src/main/resources/META-INF/archetype_post_generate_body").isDirectory()
    }
}
if (moduleRoot == null) {
    throw new IllegalStateException(
            "Cannot locate the partial module root (src/main/resources/META-INF/archetype_post_generate_body).")
}

def baseDir = new File(moduleRoot, "src/main/resources/META-INF")
def bodyDir = new File(baseDir, "archetype_post_generate_body")
def variablesDir = new File(baseDir, "archetype_post_generate_variables")
def generatorsDir = new File(baseDir, "archetype_post_generate_generators")
def snippetsDir = new File(baseDir, "archetype_post_generate_snippets")
def importsFile = new File(bodyDir, "body-01-imports.groovy")
def outputFile = new File(moduleRoot, "target/classes/META-INF/archetype-post-generate.groovy")

// ---------------------------------------------------------------------------
// Imports: body-01 e a fonte unica dos imports ativos
// ---------------------------------------------------------------------------

def removeImportLines(content) {
    def lines = content.readLines()
    def filtered = lines.findAll { line ->
        !(line ==~ /^\s*import.*/ || line ==~ /^\s*\/\/\s*import.*/)
    }
    return filtered.join("\n") + "\n"
}

if (!importsFile.isFile()) {
    throw new IllegalStateException("Required body file missing: ${importsFile.path}")
}

def declaredImports = importsFile.readLines("UTF-8")
        .collect { it.replaceAll("/", "").trim() }
        .findAll { it ==~ /^import\s+\S.*$/ }
        .toSet()

def validateImports = { File f ->
    f.readLines("UTF-8")
            .findAll { it ==~ /^\s*import\s+\S.*$/ }
            .each { String line ->
                String normalized = line.trim()
                if (!declaredImports.contains(normalized)) {
                    throw new IllegalStateException(
                            "Import '${normalized}' in '${f.name}' is not declared in ${importsFile.name}")
                }
            }
}

// ---------------------------------------------------------------------------
// Sanity checks
// ---------------------------------------------------------------------------

def requiredBodyFiles = SECTIONS.findAll { !DYNAMIC_SECTIONS.contains(it) }

requiredBodyFiles.each { name ->
    def f = new File(bodyDir, name)
    if (!f.exists()) {
        throw new IllegalStateException("Required body file missing: ${f.path}")
    }
}

SECTIONS.findAll { !DYNAMIC_SECTIONS.contains(it) }.each { String name ->
    File f = new File(bodyDir, name)
    String expected = "// " + f.name.toUpperCase(Locale.ROOT)
    if (!f.getText("UTF-8").contains(expected)) {
        throw new IllegalStateException(
                "Body file '${f.name}' is missing its composer marker: ${expected}")
    }
}

def validateAssetMarkers = { File dir, String label ->
    def files = dir.listFiles()
    if (files == null) return
    files.findAll { it.isFile() && it.name.endsWith(".groovy") }
            .each { File f ->
                String expected = "// " + f.name.toUpperCase(Locale.ROOT)
                if (!f.getText("UTF-8").contains(expected)) {
                    throw new IllegalStateException(
                            "${label} file '${f.name}' is missing its composer marker: ${expected}")
                }
            }
}

validateAssetMarkers(variablesDir, "Variables")
validateAssetMarkers(generatorsDir, "Generators")
validateAssetMarkers(snippetsDir, "Snippets")

// ---------------------------------------------------------------------------
// Section and option validations
// ---------------------------------------------------------------------------

// T051: the three dynamic groups are mandatory for the partial.
def requireNonEmptySection = { File dir, String label ->
    def files = dir.listFiles()
    def groovies = (files == null) ? [] : files.findAll { it.isFile() && it.name.endsWith(".groovy") }
    if (groovies.isEmpty()) {
        throw new IllegalStateException("Required ${label} section is empty: ${dir.path}")
    }
}

requireNonEmptySection(variablesDir, "VARIABLES")
requireNonEmptySection(generatorsDir, "GENERATORS")
requireNonEmptySection(snippetsDir, "SNIPPETS")

// T051: a fragment may only read the 9 reused options + 'package'. The fixed
// list is the catalog minus those ten keys, so naming any other option in code
// or in a comment fails the build.
final Set<String> ALLOWED_OPTIONS = [
        'package',
        'entity_name',
        'entity_package_name',
        'enable_custom_entity_attributes',
        'custom_entity_attributes_list',
        'custom_entity_attribute_imports',
        'contract_enum_definitions',
        'contract_nested_type_definitions',
        'entity_contract_file_path',
        'enable_lombok_support'
] as Set

final Set<String> FORBIDDEN_OPTIONS = [
        'api_port',
        'binding_external_properties_mutability',
        'config_file_format',
        'enable_api_cpanel_elk_log_system',
        'enable_binding_external_properties',
        'enable_binding_external_properties_tests',
        'enable_binding_external_properties_validation',
        'enable_default_binding_external_properties',
        'enable_docker_support',
        'enable_folder_src_test_java',
        'enable_git_support',
        'enable_jwt_authentication',
        'enable_list_binding_external_properties',
        'enable_logback_appender_file',
        'enable_logback_appender_smtp',
        'enable_logback_support',
        'enable_map_binding_external_properties',
        'extra_pom_dependencies',
        'git_repo_branch',
        'git_repo_url',
        'java_version',
        'llm_prompt_language',
        'logback_console_type',
        'project_description',
        'project_i18n_language',
        'show_archetype_post_generate_log'
] as Set

def validateOptionReads = { File f ->
    String text = f.getText("UTF-8")

    def readKeys = new LinkedHashSet<String>()
    [
            /properties\s*\?\.\s*([A-Za-z_][A-Za-z0-9_]*)/,
            /properties\s*\.\s*([A-Za-z_][A-Za-z0-9_]*)/,
            /properties\s*\[\s*["']([A-Za-z_][A-Za-z0-9_]*)["']\s*\]/,
            /request\s*\.\s*properties\s*\.\s*([A-Za-z_][A-Za-z0-9_]*)/
    ].each { String pattern ->
        def matcher = text =~ pattern
        matcher.each { match -> readKeys.add(match[1]) }
    }

    readKeys.each { String key ->
        if (!ALLOWED_OPTIONS.contains(key)) {
            throw new IllegalStateException(
                    "Fragment '${f.name}' reads option '${key}' outside the 9 reused options + 'package'")
        }
    }

    FORBIDDEN_OPTIONS.each { String option ->
        if (text =~ /(?<![A-Za-z0-9_])${java.util.regex.Pattern.quote(option)}(?![A-Za-z0-9_])/) {
            throw new IllegalStateException(
                    "Fragment '${f.name}' cites option '${option}' outside the 9 reused options + 'package'")
        }
    }
}

// ---------------------------------------------------------------------------
// Compose
// ---------------------------------------------------------------------------

def sb = new StringBuilder()

importsFile.eachLine("UTF-8") { line ->
    sb.append(line.replaceAll("/", "")).append("\n")
}

SECTIONS.each { section ->
    if (DYNAMIC_SECTIONS.contains(section)) {
        def dir = (section == "VARIABLES") ? variablesDir : ((section == "GENERATORS") ? generatorsDir : snippetsDir)
        def files = dir.listFiles()
        if (files == null) return
        files.findAll { it.isFile() && it.name.endsWith(".groovy") }
                .sort { it.name }
                .each { f ->
                    validateImports(f)
                    validateOptionReads(f)
                    sb.append(removeImportLines(f.getText("UTF-8")))
                }
    } else {
        def f = new File(bodyDir, section)
        validateImports(f)
        validateOptionReads(f)
        sb.append(removeImportLines(f.getText("UTF-8")))
    }
}

outputFile.parentFile.mkdirs()
outputFile.setText(sb.toString(), "UTF-8")

def groovyCount = { File dir ->
    def files = dir.listFiles()
    if (files == null) return 0
    files.findAll { it.isFile() && it.name.endsWith(".groovy") }.size()
}

println "[PartialFeatureArchetypePostGenerateComposer] Root: ${moduleRoot}"
println "[PartialFeatureArchetypePostGenerateComposer] Wrote ${outputFile.path} (${sb.toString().length()} chars)"
println "[PartialFeatureArchetypePostGenerateComposer] Body files: ${requiredBodyFiles.size()}, Variables: ${groovyCount(variablesDir)}, Generators: ${groovyCount(generatorsDir)}, Snippets: ${groovyCount(snippetsDir)}"
