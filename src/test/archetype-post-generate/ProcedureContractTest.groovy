/**
 * Contract test for the PACKAGED PROCEDURE (llm-maven-flags-inference/).
 *
 * The procedure is what the AGENT reads from the JAR to derive the contract
 * and the command line of the archetype. This suite proves the CONTENT of the
 * recomposed procedure (feature 017):
 *
 *   A. the 6 JSON files of 12-templates-de-contrato/ are valid JSON;
 *   B. the 5 examples validate against 01-schema-contrato.json;
 *   C. every flag-like term the procedure mentions is a declared catalog flag
 *      or a pipeline-state token;
 *   D. every path the procedure points at exists in the JAR layout;
 *   E. the nested-type rules agree with what the entity template renders;
 *   F. the flags the procedure does NOT cite are an explicit allowlist;
 *   G. the destination is native, not a catalog flag;
 *   H. each rule has a single owner: five fields in the 34 prompts, the
 *      command line only in 09/01, classification only in 04/01, the nested
 *      model only in 07/07, the three serialized formats only in 07/08, 07/09
 *      and 07/10, the precedence only in 08/01, the critical table only in
 *      08/02, the materialization only in 08/03 and the provenance only in
 *      10/01.
 */
import groovy.json.JsonSlurper

def procedure = new File("src/main/resources/llm-maven-flags-inference")
def resources = new File("src/main/resources")
def classes = new File("target/classes")
def catalogFile = new File(classes, "META-INF/maven/archetype-metadata.xml")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}

check("1.0 the built catalog exists", catalogFile.isFile())
if (!catalogFile.isFile()) {
    println ""
    println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
    if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
    return
}

def catalogFlags = new HashSet<String>()
(catalogFile.getText("UTF-8") =~ /<requiredProperty\s+key="([^"]+)"/).each { m -> catalogFlags << m[1] }

def slurper = new JsonSlurper()

// ---------------------------------------------------------------------------
// A. the JSON files of the procedure are valid JSON
// ---------------------------------------------------------------------------
def contractTemplates = new File(procedure, "12-templates-de-contrato")
def jsonFiles = contractTemplates.listFiles().findAll { it.isFile() && it.name.endsWith(".json") }.sort { it.name }
def invalidJson = []
def parsed = [:]
jsonFiles.each { File f ->
    try {
        parsed[f.name] = slurper.parse(f)
    } catch (Throwable t) {
        invalidJson << "${f.name}: ${t.message}"
    }
}
check("1.1 every JSON file of 12-templates-de-contrato/ is valid JSON: ${invalidJson}", invalidJson.isEmpty())
check("1.2 the procedure carries the 6 contract templates", jsonFiles.size() == 6)

// ---------------------------------------------------------------------------
// B. the examples validate against the schema
//
// A hand-rolled validator for the draft-07 subset the schema uses: type,
// properties, pattern, additionalProperties, oneOf, $ref and items.
// It is a METHOD (not a closure) so the recursion is straightforward.
// ---------------------------------------------------------------------------
def validateSchema(Object schema, Object instance, Object rootSchema, String path) {
    List<String> errors = []
    if (!(schema instanceof Map)) return errors
    if (schema.containsKey('$ref')) {
        String ref = schema['$ref']
        if (!ref.startsWith("#/")) {
            errors << "${path}: $ref nao suportado"
            return errors
        }
        def target = rootSchema
        ref.substring(2).split("/").each { String part ->
            target = target instanceof Map ? target[part] : null
        }
        if (target == null) {
            errors << "${path}: $ref nao resolve"
            return errors
        }
        return validateSchema(target, instance, rootSchema, path)
    }
    if (schema.containsKey('oneOf')) {
        int valid = schema.oneOf.count { validateSchema(it, instance, rootSchema, path).isEmpty() }
        if (valid != 1) errors << "${path}: oneOf nao satisfeito (${valid} ramos validos)"
        return errors
    }
    String type = schema.type
    if (type == "object") {
        if (!(instance instanceof Map)) {
            errors << "${path}: esperado object, veio ${instance?.getClass()?.simpleName}"
            return errors
        }
        if (schema.properties instanceof Map) {
            schema.properties.each { String key, Object sub ->
                if (instance.containsKey(key)) {
                    errors.addAll(validateSchema(sub, instance[key], rootSchema, "${path}.${key}"))
                }
            }
        }
        if (schema.additionalProperties == false && schema.properties instanceof Map) {
            instance.keySet().each { String key ->
                if (!schema.properties.containsKey(key)) errors << "${path}.${key}: propriedade nao permitida"
            }
        }
        return errors
    }
    if (type == "array") {
        if (!(instance instanceof List)) {
            errors << "${path}: esperado array"
            return errors
        }
        if (schema.items != null) {
            instance.eachWithIndex { Object item, int i ->
                errors.addAll(validateSchema(schema.items, item, rootSchema, "${path}[${i}]"))
            }
        }
        return errors
    }
    if (type == "string") {
        if (!(instance instanceof String)) {
            errors << "${path}: esperado string"
            return errors
        }
        if (schema.pattern != null && !(instance ==~ schema.pattern)) {
            errors << "${path}: '${instance}' nao casa com ${schema.pattern}"
        }
        return errors
    }
    return errors
}

def schemaFile = new File(contractTemplates, "01-schema-contrato.json")
def schema = parsed[schemaFile.name]
def schemaErrors = [:]
if (schema != null) {
    jsonFiles.findAll { it.name != schemaFile.name }.each { File f ->
        def errors = validateSchema(schema, parsed[f.name], schema, f.name)
        if (!errors.isEmpty()) schemaErrors[f.name] = errors
    }
}
check("1.3 every contract example validates against 01-schema-contrato.json: ${schemaErrors}",
        schemaErrors.isEmpty())

// ---------------------------------------------------------------------------
// C. every flag-like term of the procedure is a declared catalog flag or a
//    pipeline-state token
// ---------------------------------------------------------------------------
def mdFiles = []
procedure.eachFileRecurse { File f -> if (f.isFile() && f.name.endsWith(".md")) mdFiles << f }
def relPath = { File f ->
    f.absolutePath.substring(procedure.absolutePath.length() + 1).replace('\\', '/')
}
// terms that look like a flag but are not one (metadata keywords, env vars,
// pipeline state and source categories)
def nonFlagTerms = ["CONTRACT_DERIVED", "DEPENDS_ON", "XDG_CACHE_HOME",
                    "application_name", "atributos_derivados", "atributos_extraidos",
                    "atributos_normalizados", "caminhos_do_modulo",
                    "caminho_do_contrato", "chaves_classificadas", "comando_maven",
                    "contrato_materializado", "contrato_validado", "coordenadas_modulo",
                    "destino_do_dominio", "destino_validado", "entidade_resolvida",
                    "enum_definitions", "enums_resolvidos", "flags_selecionadas",
                    "flags_serializadas", "flags_validadas", "fontes_descartadas",
                    "imports_resolvidos", "modelo_aninhado", "modulo_gerado",
                    "modulo_resolvido", "modulo_verificado", "nested_type_definitions",
                    "nome_da_entidade", "output_directory", "pacote_base",
                    "pacote_da_entidade", "projeto_pai", "relatorio_final",
                    "relatorio_pre_geracao", "relatorio_verificacao_pos_geracao",
                    "relatorio_resultado_da_geracao",
                    "relatorio_auditoria_da_trilha_dos_prompts_de_inferencia",
                    "relatorio_pre_geracao_coordenadas_do_modulo",
                    "relatorio_pre_geracao_destino_absoluto_validado",
                    "relatorio_pre_geracao_proveniencia_das_flags_selecionadas",
                    "relatorio_pre_geracao_propostas_de_flags_descartadas",
                    "relatorio_verificacao_pos_geracao_caminho_absoluto_e_pom_do_modulo",
                    "relatorio_verificacao_pos_geracao_package_da_entidade_gerada",
                    "relatorio_verificacao_pos_geracao_copia_byte_a_byte_do_contrato",
                    "relatorio_verificacao_pos_geracao_resultado_da_compilacao_maven",
                    "relatorio_verificacao_pos_geracao_dominio_filho_no_projeto_pai",
                    "relatorio_resultado_da_geracao_consumo_de_tokens_por_fase",
                    "relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate",
                    "relatorio_resultado_da_geracao_resumo_geral_do_ciclo",
                    "relatorio_resultado_da_geracao_detalhes_do_dominio_filho",
                    "sandbox_e_verificacao", "spec_validada", "target_domain_dir",
                    "tipo_de_modulo", "tipos_resolvidos", "template_do_comando",
                    "use_case_validado", "diagnostico_de_falha",
                    "classificacao_do_modulo", "versao_do_archetype", "opcoes_de_flags"]
def unknownTerms = []
mdFiles.each { File f ->
    (f.getText("UTF-8") =~ /`([^`]+)`/).each { m ->
        String token = m[1]
        if (!(token ==~ /^[a-z][a-z0-9_]*_[a-z0-9_]+$/)) return
        if (!catalogFlags.contains(token) && !nonFlagTerms.contains(token)) {
            unknownTerms << "${f.name}: ${token}"
        }
    }
}
check("1.4 every flag-like term of the procedure is a declared catalog flag: ${unknownTerms}",
        unknownTerms.isEmpty())

// ---------------------------------------------------------------------------
// D. every path the procedure points at exists in the JAR layout
// ---------------------------------------------------------------------------
def brokenPaths = []
mdFiles.each { File f ->
    (f.getText("UTF-8") =~ /`([^`]*\/[^`\s]*)`/).each { m ->
        String path = m[1]
        if (!(path.startsWith("llm-maven-flags-inference/") || path.startsWith("META-INF/") || path.startsWith("archetype-resources/"))) return
        if (path.contains("*")) return
        boolean found = new File(resources, path).exists() ||
                new File(classes, path).exists() ||
                new File(resources, path + ".md").exists() ||
                new File(resources, path + ".json").exists() ||
                new File(resources, path + ".xml").exists()
        if (!found) brokenPaths << "${f.name}: ${path}"
    }
}
check("1.5 every path the procedure points at exists in the JAR layout: ${brokenPaths}", brokenPaths.isEmpty())

// ---------------------------------------------------------------------------
// E. the rules of the nested types agree with the entity template
// ---------------------------------------------------------------------------
def entityTemplate = new File(resources,
        "archetype-resources/src/main/java/__entity_package_name__/__entity_name__.java")
def rulesFile = new File(procedure,
        "07-atributos-e-tipos-do-contrato/07-derivar-pojos-de-objetos-aninhados.md")
def exampleFile = new File(contractTemplates, "03-contrato-objetos-aninhados.json")

def templateUsesFqn = entityTemplate.getText("UTF-8").contains("\${nested_package_full}.\${attrib.type}")
def rulesText = rulesFile.getText("UTF-8")
def exampleText = exampleFile.getText("UTF-8")
check("1.6 the entity template renders the nested type fully qualified", templateUsesFqn)
check("1.7 the nested-type rules do not claim a simple-name reference",
        !(templateUsesFqn && rulesText.contains("pelo nome simples")))
check("1.8 the nested-type example does not claim a simple-name reference",
        !(templateUsesFqn && exampleText.contains("pelo nome simples")))

// ---------------------------------------------------------------------------
// F. the flags the procedure does NOT cite are an explicit allowlist
// ---------------------------------------------------------------------------
def corpusParts = []
procedure.eachFileRecurse { File f -> if (f.isFile()) corpusParts << f.getText("UTF-8") }
def corpus = corpusParts.join("\n")

def contractFlags = ["entity_name", "entity_package_name", "enable_custom_entity_attributes",
                     "custom_entity_attributes_list", "custom_entity_attribute_imports",
                     "contract_enum_definitions", "contract_nested_type_definitions",
                     "entity_contract_file_path", "enable_folder_src_test_java"]
def uncitedContract = contractFlags.findAll { !corpus.contains(it) }
check("1.9 the procedure cites every contract-derivation flag: ${uncitedContract}", uncitedContract.isEmpty())

def allowedUncited = [
        "api_port", "binding_external_properties_mutability", "config_file_format",
        "enable_binding_external_properties",
        "enable_binding_external_properties_tests", "enable_binding_external_properties_validation",
        "enable_default_binding_external_properties",
        "enable_git_support", "enable_list_binding_external_properties",
        "enable_lombok_support", "enable_map_binding_external_properties", "extra_pom_dependencies",
        "git_repo_branch", "git_repo_url", "java_version", "llm_prompt_language",
        "moduleType",
        "project_description", "project_i18n_language",
        "show_archetype_post_generate_log"
]
def uncited = catalogFlags.findAll { !corpus.contains(it) } as List
def unexpectedUncited = (uncited - allowedUncited).sort()
check("1.10 every flag NOT cited by the procedure is an explicit allowlist entry: ${unexpectedUncited}",
        unexpectedUncited.isEmpty())

// ---------------------------------------------------------------------------
// G. the destination of generation is native, not a catalog flag
// ---------------------------------------------------------------------------
def regras01 = new File(procedure,
        "04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md")
        .getText("UTF-8")

check("1.11 the destination property outputDirectory is NOT a catalog flag",
        !catalogFlags.contains("outputDirectory"))

def metaKeyLine = regras01.readLines().find { it.contains("meta-chaves (`entityName`") }
def originalMetaKeys = ["entityName", "entity", "package", "description", "attributes", "fields"]
check("1.12 04/01 keeps exactly the six contract meta-keys",
        metaKeyLine != null && originalMetaKeys.every { metaKeyLine.contains(it) })
check("1.13 the destination marker is not one of the contract meta-keys",
        metaKeyLine != null && !metaKeyLine.contains("PASTA DE DESTINO"))

// ---------------------------------------------------------------------------
// H. single ownership of the rules
// ---------------------------------------------------------------------------
def texts = [:]
mdFiles.each { File f -> texts[relPath(f)] = f.getText("UTF-8") }
def containing = { String needle ->
    texts.findAll { String path, String body -> body.contains(needle) }.keySet().sort()
}

def promptCategories = ["01-entrada-e-mapa-do-procedimento", "02-resolucao-das-entradas-do-spec",
        "03-preparacao-do-agente", "04-classificacao-e-identidade-do-contrato",
        "05-gerenciamento-de-modulos", "06-coordenadas-e-destino-da-geracao",
        "07-atributos-e-tipos-do-contrato", "08-decisao-e-materializacao-do-contrato",
        "09-montagem-do-comando-maven", "10-relato-do-contrato", "11-execucao-e-relatorio-final"]
def prompts = mdFiles.findAll {
    String path = relPath(it)
    promptCategories.any { path.startsWith(it + "/") } &&
            path != "01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md" &&
            path != "03-preparacao-do-agente/01-definir-papel-e-restricoes-do-agente.md"
}
def headerFields = ["**Sequência**:", "**Entradas**:", "**Entrega**:", "**Paradas**:", "**Referências normativas**:"]
def badHeaders = prompts.findAll { File f ->
    def lines = f.readLines()
    !(0..4).every { int i -> lines[i] != null && lines[i].startsWith(headerFields[i]) }
}
check("1.14 the procedure carries exactly 41 prompts: ${prompts.size()}", prompts.size() == 41)
check("1.15 the 41 prompts carry the five header fields: ${badHeaders*.name}", badHeaders.isEmpty())

def templateHits = containing("maven-archetype-plugin:3.4.1:generate")
check("1.16 the complete command line lives only in 09/01: ${templateHits}",
        templateHits == ["09-montagem-do-comando-maven/01-montar-template-do-comando-maven.md"])
check("1.17 11/01 consumes comando_maven and does not reproduce the template",
        texts["11-execucao-e-relatorio-final/01-executar-geracao-do-modulo-com-maven.md"].contains("comando_maven") &&
                !texts["11-execucao-e-relatorio-final/01-executar-geracao-do-modulo-com-maven.md"].contains("maven-archetype-plugin:3.4.1:generate"))

def classificationHits = containing("`entityName`, `entity`, `package`, `description`, `attributes`, `fields`")
check("1.18 the classification lives only in 04/01: ${classificationHits}",
        classificationHits == ["04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md"])

def nestedHits = containing("### 1.2 Campos do POJO")
check("1.19 the nested model lives only in 07/07: ${nestedHits}",
        nestedHits == ["07-atributos-e-tipos-do-contrato/07-derivar-pojos-de-objetos-aninhados.md"])

def formatHits = containing("## 1. `contract_nested_type_definitions`").findAll {
    texts[it].contains("## 2. `custom_entity_attribute_imports`") &&
            texts[it].contains("## 3. `contract_enum_definitions`")
}
check("1.20 the three serialized formats live in separate files and only 07/08, 07/09 and 07/10 carry them: ${formatHits}",
        formatHits.isEmpty() &&
                texts["07-atributos-e-tipos-do-contrato/08-serializar-tipos-em-flags.md"].contains("## 1. `contract_nested_type_definitions`") &&
                texts["07-atributos-e-tipos-do-contrato/09-serializar-enums-em-flags.md"].contains("## 1. `contract_enum_definitions`") &&
                texts["07-atributos-e-tipos-do-contrato/10-serializar-imports-em-flags.md"].contains("## 1. `custom_entity_attribute_imports`"))

def precedenceHits = containing("## 1. Precedência")
check("1.21 the precedence lives only in 08/01: ${precedenceHits}",
        precedenceHits == ["08-decisao-e-materializacao-do-contrato/01-selecionar-valor-final-por-precedencia.md"])

def criticalHits = containing("### 1.1 Flags críticas")
check("1.22 the critical table lives only in 08/02: ${criticalHits}",
        criticalHits == ["08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md"])

def materializeHits = containing("## 1. Forma canônica")
check("1.23 the materialization lives only in 08/03: ${materializeHits}",
        materializeHits == ["08-decisao-e-materializacao-do-contrato/03-materializar-contrato.md"])

def provenanceHits = containing("## 1. Quando mostrar")
check("1.24 the provenance lives only in 10/01: ${provenanceHits}",
        provenanceHits == ["10-relato-do-contrato/01-relatar-proveniencia.md"])

// ---------------------------------------------------------------------------
// I. the procedure keeps the 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5 distribution
// ---------------------------------------------------------------------------
def categories = ["01-entrada-e-mapa-do-procedimento", "02-resolucao-das-entradas-do-spec", "03-preparacao-do-agente", "04-classificacao-e-identidade-do-contrato", "05-gerenciamento-de-modulos", "06-coordenadas-e-destino-da-geracao", "07-atributos-e-tipos-do-contrato", "08-decisao-e-materializacao-do-contrato", "09-montagem-do-comando-maven", "10-relato-do-contrato", "11-execucao-e-relatorio-final", "12-templates-de-contrato", "13-referencias-normativas-do-procedimento"]
def distribution = categories.collect { String category ->
    def dir = new File(procedure, category)
    dir.isDirectory() ? dir.listFiles().findAll { it.isFile() }.size() : -1
}
check("1.25 the procedure distribution is 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5: ${distribution}",
        distribution == [2, 6, 2, 3, 4, 3, 10, 4, 2, 2, 5, 6, 5])

def verifyFile = new File(procedure, "11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md")
String verifyText = verifyFile.getText("UTF-8")
check("1.26 the domain-child verification no longer excludes config/**",
        verifyText.contains("ApiStarter.java") &&
                !verifyText.contains("config/**") &&
                verifyText.contains("config/"))

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
