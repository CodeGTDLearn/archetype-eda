/**
 * FlagOptionResolutionContractTest - contract for the procedure side of the
 * options feature.
 *
 * Proves that the new entry prompt reads the 18 flags with the two option
 * sources, that the dependency graph has a single owner and matches the graph
 * published in the README, that the precedence keeps the contract winning, and
 * that the invalid-option stop is wired.
 */
def procedure = new File("src/main/resources/llm-maven-flags-inference")
def read = { String rel -> def f = new File(procedure, rel); f.isFile() ? f.getText("UTF-8") : "" }

def entry = read("02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md")
def graph = read("13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md")
def precedence = read("08-decisao-e-materializacao-do-contrato/01-selecionar-valor-final-por-precedencia.md")
def validation = read("08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md")
def discarded = read("10-relato-do-contrato/02-relatar-fontes-descartadas.md")
def command = read("09-montagem-do-comando-maven/01-montar-template-do-comando-maven.md")
def readme = new File("README.md")
def readmeText = readme.isFile() ? readme.getText("UTF-8") : ""

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}

def flags = [
        "enable_folder_src_test_java",
        "enable_binding_external_properties_tests",
        "enable_binding_external_properties",
        "enable_default_binding_external_properties",
        "enable_binding_external_properties_validation",
        "enable_list_binding_external_properties",
        "enable_map_binding_external_properties",
        "binding_external_properties_mutability",
        "java_version",
        "config_file_format",
        "enable_lombok_support",
        "show_archetype_post_generate_log",
        "enable_git_support",
        "git_repo_url",
        "git_repo_branch",
        "extra_pom_dependencies",
        "api_port",
        "project_description"
]

// ---------------------------------------------------------------------------
// 1. Entry prompt
// ---------------------------------------------------------------------------
check("1.1 the options entry prompt exists", !entry.isEmpty())
check("1.2 the entry prompt cites the 18 flags: ${flags.findAll { !entry.contains(it) }}",
        flags.every { entry.contains(it) })
check("1.3 the entry prompt declares both option sources",
        entry.contains("SPEC_OPTION") && entry.contains("SPEC_OPTION_DERIVED"))
check("1.4 the entry prompt wires STOP-OPT-01", entry.contains("STOP-OPT-01"))
check("1.5 the entry prompt owns the transitive closure",
        entry.toLowerCase().contains("fechamento transitivo"))
check("1.6 the entry prompt quotes the graph reference",
        entry.contains("13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md"))
check("1.7 the entry prompt keeps the sequence 02/05 -> 02/06 -> 03/01",
        entry.contains("02-resolucao-das-entradas-do-spec/05-resolver-pacote-base.md") &&
                entry.contains("03-preparacao-do-agente/01-definir-papel-e-restricoes-do-agente.md"))
check("1.8 the entry prompt does not repeat the stop message",
        !entry.contains("PARADA DURA"))

// ---------------------------------------------------------------------------
// 2. Graph: single owner and the same eight edges as the README
// ---------------------------------------------------------------------------
def edges = [
        ["enable_folder_src_test_java", "enable_binding_external_properties_tests"],
        ["enable_binding_external_properties", "enable_default_binding_external_properties"],
        ["enable_default_binding_external_properties", "enable_binding_external_properties_validation"],
        ["enable_binding_external_properties", "enable_list_binding_external_properties"],
        ["enable_binding_external_properties", "enable_map_binding_external_properties"],
        ["enable_binding_external_properties", "binding_external_properties_mutability"],
        ["enable_git_support", "git_repo_url"],
        ["enable_git_support", "git_repo_branch"]
]
check("2.1 the graph reference exists", !graph.isEmpty())
def graphLines = graph.readLines()
def missingEdges = edges.findAll { parent, child ->
    !graphLines.any { it.contains(parent) && it.contains(child) }
}
check("2.2 the graph declares the eight edges: ${missingEdges}", missingEdges.isEmpty())
check("2.3 the graph declares the two set conditions",
        (graph.toLowerCase().count("sub-módulo") >= 2))
check("2.4 the README publishes the same children: ${edges.collect { it[1] }.findAll { !readmeText.contains(it) }}",
        edges.every { readmeText.contains(it[1]) })
check("2.5 the graph defines conditional question visibility for Tipo 2",
        graph.contains("Visibilidade das perguntas condicionais (Tipo 2)") &&
                graph.toLowerCase().contains("pai desligada") &&
                graph.toLowerCase().contains("condição de conjunto") &&
                graph.toLowerCase().contains("omite") &&
                graph.contains("`enable_git_support` desligado omite `git_repo_url` e `git_repo_branch`") &&
                graph.contains("`enable_binding_external_properties` desligado omite") &&
                graph.contains("`enable_binding_external_properties_validation`") &&
                graph.contains("`binding_external_properties_mutability`") &&
                graph.contains("`enable_binding_external_properties_tests`") &&
                graph.contains("valor padrão no segundo"))

// ---------------------------------------------------------------------------
// 3. Precedence, validation and reports
// ---------------------------------------------------------------------------
check("3.1 the precedence declares the option sources",
        precedence.contains("SPEC_OPTION") && precedence.contains("SPEC_OPTION_DERIVED"))
check("3.2 the precedence keeps the contract winning",
        precedence.contains("o valor do contrato vence") && precedence.contains("CONTRACT"))
check("3.3 the precedence points at the entry prompt and the graph",
        precedence.contains("02/06") && precedence.contains("13/05"))
check("3.4 the validation blocks invalid options with the stop",
        validation.contains("STOP-OPT-01"))
check("3.5 the discarded report carries the contract-wins reason",
        discarded.contains("perdeu para o valor do contrato"))
check("3.6 the command template consumes the options set", command.contains("opcoes_de_flags"))

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
