/**
 * SpecFlagOptionsContractTest - contract for the options section of the
 * homologation prompt (README section 7, item 6).
 *
 * Proves that the spec publishes exactly the 18 optional flags of the catalog,
 * that every published default matches the catalog defaultValue, that the
 * cascade is parent-before-child, and that deterministic or reserved flags stay
 * out of the section.
 */
def readme = new File("README.md")
def readmeText = readme.isFile() ? readme.getText("UTF-8") : ""
def promptStart = readmeText.indexOf("# TAREFA: Gerar módulo")
def start = readmeText.indexOf("6. OPÇÕES DO ARCHETYPE", promptStart)
def end = readmeText.indexOf("7. PASTA DE DESTINO:", start)
def section = (start >= 0 && end > start) ? readmeText.substring(start, end) : ""
def lines = section.readLines()

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}

// ---------------------------------------------------------------------------
// 1. Catalog
// ---------------------------------------------------------------------------
def propsDir = new File("src/main/resources/META-INF/maven/archetype_metadata_required_properties")
def catalog = [:]
propsDir.eachFile { File f ->
    if (f.isFile() && f.name.endsWith(".xml")) {
        def xml = f.getText("UTF-8")
        def keyMatcher = xml =~ /key="([^"]+)"/
        def defMatcher = xml =~ /<defaultValue>([^<]*)<\/defaultValue>/
        if (keyMatcher.find() && defMatcher.find()) {
            catalog[keyMatcher.group(1)] = defMatcher.group(1)
        }
    }
}
check("1.1 the catalog exposes 29 properties: ${catalog.size()}", catalog.size() == 29)

// ---------------------------------------------------------------------------
// 2. The section carries exactly the 18 flags in 19 lines
// ---------------------------------------------------------------------------
def entries = [
        [flag: "enable_folder_src_test_java",              label: "Manter a pasta src/test/java"],
        [flag: "enable_binding_external_properties_tests", label: "Manter os testes de binding"],
        [flag: "enable_binding_external_properties",       label: "Habilitar Externalização de Properties"],
        [flag: "enable_default_binding_external_properties", label: "Binding default - simples"],
        [flag: "enable_binding_external_properties_validation", label: "Validação jakarta"],
        [flag: "enable_list_binding_external_properties",  label: "Binding de lista"],
        [flag: "enable_map_binding_external_properties",   label: "Binding de mapa"],
        [flag: "binding_external_properties_mutability",   label: "Somente imutável"],
        [flag: "binding_external_properties_mutability",   label: "Somente mutável"],
        [flag: "java_version",                             label: "Usar Java 17 em vez de 21"],
        [flag: "config_file_format",                       label: "Usar .yml em vez de .properties"],
        [flag: "enable_lombok_support",                    label: "Adicionar Lombok"],
        [flag: "show_archetype_post_generate_log",         label: "Mostrar log do pós-processador"],
        [flag: "enable_git_support",                       label: "Habilitar suporte a Git"],
        [flag: "git_repo_url",                             label: "URL do remoto"],
        [flag: "git_repo_branch",                          label: "Branch"],
        [flag: "extra_pom_dependencies",                   label: "Dependências extras"],
        [flag: "api_port",                                 label: "Porta da API"],
        [flag: "project_description",                      label: "Descrição do projeto"]
]

check("2.1 the prompt carries the options section", !section.isEmpty())
check("2.2 the section has 19 option lines: ${lines.count { it.contains('(Default: ') }}",
        lines.count { it.contains("(Default: ") } == 19)
check("2.3 the 19 lines cover 18 distinct flags: ${entries*.flag.unique().size()}",
        entries*.flag.unique().size() == 18)

def missingLabels = []
def missingDefaults = []
def defaultDrift = []
entries.each { Map e ->
    def idx = lines.findIndexOf { it.contains(e.label) }
    if (idx < 0) { missingLabels << e.label; return }
    def line = lines[idx]
    if (!line.contains("(Default: ") && idx + 1 < lines.size()) { line = line + " " + lines[idx + 1] }
    def catalogDefault = catalog[e.flag]
    if (catalogDefault == null) { defaultDrift << "${e.flag}: sem default no catálogo"; return }
    if (!line.toLowerCase().contains(catalogDefault.toLowerCase())) {
        missingDefaults << "${e.label}: esperado '${catalogDefault}'"
    }
}
check("2.4 every published label exists: ${missingLabels}", missingLabels.isEmpty())
check("2.5 every line publishes the catalog default: ${missingDefaults}", missingDefaults.isEmpty())
check("2.6 every flag has a catalog default: ${defaultDrift}", defaultDrift.isEmpty())

// ---------------------------------------------------------------------------
// 3. Deterministic and reserved flags stay out
// ---------------------------------------------------------------------------
def outOfScope = [
        "moduleType", "entity_name", "entity_package_name",
        "enable_custom_entity_attributes", "custom_entity_attributes_list",
        "custom_entity_attribute_imports", "contract_enum_definitions",
        "contract_nested_type_definitions", "entity_contract_file_path",
        "llm_prompt_language", "project_i18n_language"
]
def leaked = outOfScope.findAll { section.contains(it) }
check("3.1 deterministic and reserved flags stay out: ${leaked}", leaked.isEmpty())

// ---------------------------------------------------------------------------
// 4. Cascade: parent before child
// ---------------------------------------------------------------------------
def indexOfLabel = { String label ->
    def idx = lines.findIndexOf { it.contains(label) }
    idx
}
def edges = [
        ["Manter a pasta src/test/java", "Manter os testes de binding"],
        ["Habilitar Externalização de Properties", "Binding default - simples"],
        ["Binding default - simples", "Validação jakarta"],
        ["Habilitar Externalização de Properties", "Binding de lista"],
        ["Habilitar Externalização de Properties", "Binding de mapa"],
        ["Habilitar Externalização de Properties", "Somente imutável"],
        ["Habilitar suporte a Git", "URL do remoto"],
        ["Habilitar suporte a Git", "Branch"]
]
def outOfOrder = edges.findAll { parent, child -> indexOfLabel(parent) >= indexOfLabel(child) }
check("4.1 every parent appears before its child: ${outOfOrder}", outOfOrder.isEmpty())

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
