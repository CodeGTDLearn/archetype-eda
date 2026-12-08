/**
 * Anti-drift test for the README.
 *
 * The README publishes the numbers of the tree it documents: the size of the
 * catalog, the number of filesets, the size of the packaged procedure, the
 * number of post-processor fragments. Those numbers were never verified - a
 * new flag, a new fileset or a new fragment could be added and the README
 * would keep promising the old count.
 *
 * This suite derives every published number from the tree and asserts it.
 */
def readme = new File("README.md")
def suitesDir = new File("src/test/archetype-post-generate")
def runner = new File("src/test/groovy/run-archetype-post-generate-tests.groovy")
def fixturesDir = new File("src/test/resources/projects")
def propertiesDir = new File("src/main/resources/META-INF/maven/archetype_metadata_required_properties")
def filesetsDir = new File("src/main/resources/META-INF/maven/archetype_metadata_filesets")
def procedureDir = new File("src/main/resources/llm-maven-flags-inference")
def metaDir = new File("src/main/resources/META-INF")
def quickstart = new File("specs/001-archetype-integration-tests/quickstart.md")

int failures = 0
def check = { String n, boolean c -> if (c) { println "PASS: ${n}" } else { println "FAIL: ${n}"; failures++ } }

check("1.1 the README exists", readme.isFile())
if (!readme.isFile()) {
    println ""
    println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
    if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
    return
}
def text = readme.getText("UTF-8")

// ---------------------------------------------------------------------------
// The published sizes
// ---------------------------------------------------------------------------
int propertyCount = propertiesDir.listFiles().count { it.isFile() && it.name.endsWith(".xml") }
int filesetCount = filesetsDir.listFiles().count { it.isFile() && it.name.endsWith(".xml") }
int procedureCount = 0
procedureDir.eachFileRecurse { File f -> if (f.isFile()) procedureCount++ }

def assetCounts = [:]
["body", "variables", "generators", "snippets"].each { String dir ->
    File d = new File(metaDir, "archetype_post_generate_${dir}")
    int n = 0
    d.eachFileRecurse { File f -> if (f.isFile() && f.name.endsWith(".groovy")) n++ }
    assetCounts[dir] = n
}
int fragmentCount = assetCounts.values().sum()

check("2.1 the README publishes the size of the catalog: ${propertyCount} flags",
        text.contains("${propertyCount} flags") || text.contains("${propertyCount} property-"))
check("2.2 the README publishes the size of the filesets: ${filesetCount} filesets",
        text.contains("${filesetCount} arquivos") || text.contains("${filesetCount} fileset-"))
int procedureMd = 0
int procedureJson = 0
procedureDir.eachFileRecurse { File f ->
    if (f.isFile() && f.name.endsWith(".md")) procedureMd++
    if (f.isFile() && f.name.endsWith(".json")) procedureJson++
}
def procedureDistribution = ["01-inicializacao", "02-procedimento-do-agente",
                             "03-regras-de-formacao-do-contrato", "04-templates-de-contrato",
                             "05-referencias-normativas-do-procedimento"].collect { String dir ->
    int n = 0
    new File(procedureDir, dir).eachFileRecurse { File f -> if (f.isFile()) n++ }
    n
}
check("2.3 the procedure tree publishes 29 files, 23 Markdown and 6 JSON: ${procedureCount}/${procedureMd}/${procedureJson}",
        procedureCount == 29 && procedureMd == 23 && procedureJson == 6)
check("2.3.1 the procedure tree publishes the 2 / 7 / 10 / 6 / 4 distribution: ${procedureDistribution}",
        procedureDistribution == [2, 7, 10, 6, 4])
check("2.4 the README publishes the size of the post-processor: ${fragmentCount} fragmentos",
        text.contains("${fragmentCount} fragmentos"))
check("2.5 the README publishes the composition of the post-processor",
        text.contains("${assetCounts.body} `body/`") &&
                text.contains("${assetCounts.variables} `variables/`") &&
                text.contains("${assetCounts.generators} `generators/`") &&
                text.contains("${assetCounts.snippets} `snippets/`"))

// ---------------------------------------------------------------------------
// Every fixture of the tree is documented
// ---------------------------------------------------------------------------
def fixtures = fixturesDir.listFiles().findAll { it.isDirectory() }.sort { it.name }*.name
def quickstartText = quickstart.isFile() ? quickstart.getText("UTF-8") : ""
// The fixture detail lives in the matrix index since 2026-11-12
// (src/test/resources/projects/README.md); the README and the quickstart link to it.
def fixturesIndex = new File(fixturesDir, "README.md")
def fixturesIndexText = fixturesIndex.isFile() ? fixturesIndex.getText("UTF-8") : ""
def undocumentedFixtures = fixtures.findAll { String name ->
    !text.contains(name) && !quickstartText.contains(name) && !fixturesIndexText.contains(name)
}
check("3.1 every fixture of the tree is documented: ${undocumentedFixtures}", undocumentedFixtures.isEmpty())

// ---------------------------------------------------------------------------
// Every suite of the tree is wired in the runner
// ---------------------------------------------------------------------------
def helpers = ["PostProcessorHarness.groovy", "TemplateRenderer.groovy", "PartialHarness.groovy"]
def suites = suitesDir.listFiles().findAll { File f ->
    f.isFile() && f.name.endsWith(".groovy") && !f.name.startsWith("run-") && !helpers.contains(f.name)
}*.name
def runnerText = runner.getText("UTF-8")
def notWired = suites.findAll { String name -> !runnerText.contains(name) }
check("3.2 every suite of the tree is wired in the runner: ${notWired}", notWired.isEmpty())

// ---------------------------------------------------------------------------
// 3.3 The README MUST NOT hard-code the test counts
//
// The suite/check/fixture counts drift with every new suite (they went
// 24 -> 30 -> 34 suites and 314 -> 505 checks during a single working day).
// The README describes the MECHANISM; the counts live in the runner and in the
// fixture tree. A number in the prose is a promise nobody re-verifies.
// ---------------------------------------------------------------------------
def hardCoded = []
(text =~ /(?m)^.*\b\d+\s+(?:suites|suítes|checks|fixtures|pastas)\b.*$/).each { m ->
    hardCoded << m[0].trim()
}
check("3.3 the README does not hard-code the test or fixture counts: ${hardCoded}", hardCoded.isEmpty())

// ---------------------------------------------------------------------------
// 3.4 The operator spec template documents the destination entry
//
// The "Procedimento para Especificação/Spec" section is the canonical place
// where the operator learns the minimal spec. It MUST match the procedure:
// three entries (use-case, contract, destination) and Gates A-D.
// ---------------------------------------------------------------------------
def specSectionStart = text.indexOf('<a id="procedimento-para-especificacao-spec" name=')
def specSectionEnd = specSectionStart < 0 ? -1 : text.indexOf("### Onde estão as regras", specSectionStart)
def specSection = (specSectionStart >= 0 && specSectionEnd > specSectionStart)
        ? text.substring(specSectionStart, specSectionEnd) : ""
check("3.4 the operator spec section exists", !specSection.isEmpty())
check("3.4.1 the operator spec section documents PASTA DE DESTINO",
        specSection.contains("PASTA DE DESTINO"))
check("3.4.2 the operator spec section names Gate D", specSection.contains("Gate D"))
check("3.4.3 the operator spec example carries the destination section",
        specSection.contains("6. PASTA DE DESTINO:"))

// ---------------------------------------------------------------------------
// 3.5 The operator spec is portable: preamble, canonical entries and no
//     module identity. The preamble points at the packaged procedure; the
//     module identity stays in the procedure. The four §7 scenarios A-D are
//     validated as spec templates, one exclusive slice per scenario anchor.
// ---------------------------------------------------------------------------
def pom = new File("pom.xml")
def pomText = pom.isFile() ? pom.getText("UTF-8") : ""
def versionMatcher = pomText =~ /(?s)<artifactId>eda-archetype<\/artifactId>\s*<version>([^<]+)<\/version>/
def archetypeVersion = versionMatcher.find() ? versionMatcher.group(1).trim() : ""

def scenarioAStart = text.indexOf('<a id="testabilidade-prompts-para-homologacao-manual-geracao-via-opencode-04-cenarios-cenario-a-contrato-plano-3-atributos" name=')
def scenarioBStart = text.indexOf('<a id="testabilidade-prompts-para-homologacao-manual-geracao-via-opencode-04-cenarios-cenario-b-array-enum-contrato-aninhado-filho-neto" name=')
def scenarioCStart = text.indexOf('<a id="testabilidade-prompts-para-homologacao-manual-geracao-via-opencode-04-cenarios-cenario-c-contrato-com-array-puro" name=')
def scenarioDStart = text.indexOf('<a id="testabilidade-prompts-para-homologacao-manual-geracao-via-opencode-04-cenarios-cenario-d-contrato-com-objeto-aninhado-filho-neto-bisneto" name=')
def flagsStart = text.indexOf('<a id="flags-do-mvn-archetype-generate" name=')
def scenarioA = (scenarioAStart >= 0 && scenarioBStart > scenarioAStart)
        ? text.substring(scenarioAStart, scenarioBStart) : ""
def scenarioB = (scenarioBStart >= 0 && scenarioCStart > scenarioBStart)
        ? text.substring(scenarioBStart, scenarioCStart) : ""
def scenarioC = (scenarioCStart >= 0 && scenarioDStart > scenarioCStart)
        ? text.substring(scenarioCStart, scenarioDStart) : ""
def scenarioD = (scenarioDStart >= 0 && flagsStart > scenarioDStart)
        ? text.substring(scenarioDStart, flagsStart) : ""

def specSections = [canonical: specSection, scenarioA: scenarioA, scenarioB: scenarioB,
                    scenarioC: scenarioC, scenarioD: scenarioD]

def missingPreamble = []
specSections.each { String name, String body ->
    if (!body.contains("0. PROCEDIMENTO:")) missingPreamble << name
}
check("3.5.1 every spec template carries the 0. PROCEDIMENTO preamble: ${missingPreamble}",
        missingPreamble.isEmpty())

def prompt00Path = "llm-maven-flags-inference/01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md"
def missingPromptPath = []
specSections.each { String name, String body ->
    if (!body.contains(prompt00Path)) missingPromptPath << name
}
check("3.5.2 every spec template points at the packaged entry point: ${missingPromptPath}",
        missingPromptPath.isEmpty())

def expectedArchetype = "com.eda-archetype:eda-archetype:${archetypeVersion}"
def missingVersion = []
specSections.each { String name, String body ->
    if (!body.contains(expectedArchetype)) missingVersion << name
}
check("3.5.3 every spec template pins the pom version ${archetypeVersion}: ${missingVersion}",
        archetypeVersion.length() > 0 && missingVersion.isEmpty())

def requiredEntries = [
        "1. TIPO DE MÓDULO",
        "2. APPLICATION NAME",
        "3. PACKAGE BASE (opcional, sem o nome da entidade)",
        "4. USE-CASE",
        "5. CONTRATO JSON",
        "6. PASTA DE DESTINO"
]
def missingEntries = []
specSections.each { String name, String body ->
    requiredEntries.each { String entry ->
        if (!body.contains(entry)) missingEntries << "${name}:${entry}"
    }
}
check("3.5.4 every spec template carries the six canonical entries: ${missingEntries}",
        missingEntries.isEmpty())

check("3.5.5 the canonical template carries the package-base examples",
        specSection.contains("`-Dpackage=br.com.petshopfeliz`") &&
                specSection.contains("`-Dpackage=br.com.petshopfeliz.veterinario`"))
check("3.5.6 scenario A, B, C and D use distinct destinations",
        scenarioA.contains("C:\\Temp\\eda-005-destino-a") &&
                scenarioB.contains("C:\\Temp\\eda-005-destino-b") &&
                scenarioC.contains("C:\\Temp\\eda-005-destino-c") &&
                scenarioD.contains("C:\\Temp\\eda-005-destino-d"))

def forbiddenIdentity = ["ARTIFACT ID", "MODULE VERSION", "-DartifactId", "-Dversion"]
def identityLeaks = []
specSections.each { String name, String body ->
    forbiddenIdentity.each { String token ->
        if (body.contains(token)) identityLeaks << "${name}:${token}"
    }
}
check("3.5.7 the spec templates carry no module identity: ${identityLeaks}",
        identityLeaks.isEmpty())

def whatEntersStart = text.indexOf('<a id="inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-o-que-entra-na-spec-ou-prompt" name=')
def whatEntersEnd = text.indexOf('<a id="inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-onde-cada-informacao-vai-parar" name=', whatEntersStart)
def whatEnters = (whatEntersStart >= 0 && whatEntersEnd > whatEntersStart)
        ? text.substring(whatEntersStart, whatEntersEnd) : ""
def whatEntersLower = whatEnters.toLowerCase()
def entryMarkers = ["tipo de módulo", "application name", "package base", "use case", "contrato json", "pasta de destino"]
def missingMarkers = entryMarkers.findAll { String marker -> !whatEntersLower.contains(marker) }
check("3.5.8 the spec entry table lists the six entries: ${missingMarkers}",
        missingMarkers.isEmpty())

check("3.5.9 scenario C publishes the top-level enum and the String fallback",
        scenarioC.contains("contract_enum_definitions=Status:ATIVO|CANCELADO") &&
                !scenarioC.contains("String:status") &&
                scenarioC.contains("Status:status,String:etiquetas,String:variacoes"))

check("3.5.10 scenario D publishes the three-level nested chain",
        scenarioD.contains("DadosEntrega|rua:String,numero:Integer,transportadora:Transportadora;" +
                "Transportadora|nomeFantasia:String,contatoOperacional:ContatoOperacional;" +
                "ContatoOperacional|nomeResponsavel:String,telefone:String,email:String"))

check("3.5.11 scenario A publishes the four attributes and the top-level enum",
        scenarioA.contains("custom_entity_attributes_list=String:nome_produto,Double:preco,Integer:quantidade_estoque,Status:status") &&
                scenarioA.contains("contract_enum_definitions=Status:ATIVO|CANCELADO"))

// ---------------------------------------------------------------------------
// 3.6 Reproducibility: the generation command pins the archetype plugin
//     version, and the README and the packaged procedure agree with the
//     pluginManagement of the pom. The pin keeps requiresProject=false true
//     for every generation, regardless of what the ~/.m2 resolves.
// ---------------------------------------------------------------------------
def pluginVersionMatcher = pomText =~ /(?s)<artifactId>maven-archetype-plugin<\/artifactId>\s*<version>([^<]+)<\/version>/
def pluginVersion = pluginVersionMatcher.find() ? pluginVersionMatcher.group(1).trim() : ""
def pluginCoordinate = "maven-archetype-plugin:${pluginVersion}"
def prompt04 = new File("src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/04-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md")
def prompt04Text = prompt04.isFile() ? prompt04.getText("UTF-8") : ""
def prompt05 = new File("src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/05-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md")
def prompt05Text = prompt05.isFile() ? prompt05.getText("UTF-8") : ""
check("3.6.1 the pom pins the archetype plugin: ${pluginVersion}",
        pluginVersion.length() > 0)
check("3.6.2 the README generation example pins the archetype plugin: ${pluginCoordinate}",
        text.contains(pluginCoordinate))
check("3.6.3 the packaged procedure pins the archetype plugin in 02/04: ${pluginCoordinate}",
        prompt04Text.contains(pluginCoordinate))
check("3.6.4 02/05 keeps the requiresProject=false note",
        prompt05Text.contains("requiresProject=false") && prompt05Text.contains("standalone-pom"))

// ---------------------------------------------------------------------------
// 3.7 Naming convention, package inference and the modularization topic
// ---------------------------------------------------------------------------
def modularStart = text.indexOf('<a id="modularizacao-da-aplicacao" name=')
def modularEnd = text.indexOf('<a id="procedimento-para-especificacao-spec" name=', modularStart)
def modular = (modularStart >= 0 && modularEnd > modularStart)
        ? text.substring(modularStart, modularEnd) : ''
check("3.7.1 the README carries the modularization section", !modular.isEmpty())
check("3.7.2 the section names the five identities",
        ["application name", "artifact id", "package base", "entity package", "entity class"].every {
            modular.toLowerCase().contains(it)
        })
check("3.7.3 the section documents Pet Shop Feliz",
        modular.contains("Pet Shop Feliz") && modular.contains("petshop-feliz") &&
                modular.contains("br.com.petshopfeliz") && modular.contains("Veterinario"))
check("3.7.4 the section documents Clínica do Dr. Antônio",
        modular.contains("Clínica do Dr. Antônio") && modular.contains("clinica-dr-antonio") &&
                modular.contains("br.com.drantonio") && modular.contains("Medico") &&
                modular.contains("Enfermeiro") && modular.contains("Paciente"))
check("3.7.5 the section documents explicit and derived package base",
        modular.contains("PACKAGE BASE") && modular.contains("ORG_DOMAIN") &&
                modular.contains("sem hífens"))
check("3.7.6 the section documents STOP-IN-05", modular.contains("STOP-IN-05"))
check("3.7.7 the section states artifactId = application name",
        modular.contains("`artifactId` = application name"))

def prompt00 = new File("src/main/resources/llm-maven-flags-inference/01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md")
def prompt00Text = prompt00.isFile() ? prompt00.getText("UTF-8") : ""
def prompt03 = new File("src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/03-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md")
def prompt03Text = prompt03.isFile() ? prompt03.getText("UTF-8") : ""
check("3.7.8 01/00 requires APPLICATION NAME and declares ORG_DOMAIN",
        prompt00Text.contains("APPLICATION NAME") && prompt00Text.contains("ORG_DOMAIN"))
check("3.7.9 02/03 stops when package base duplicates entity_package_name",
        prompt03Text.contains("entity_package_name") && prompt03Text.contains("STOP-IN-05") &&
                prompt03Text.contains("terminar com"))
check("3.7.10 02/04 carries the application name in the command line",
        prompt04Text.contains("'-DartifactId=<application-name>'"))
check("3.7.11 02/03 states artifactId = application name",
        prompt03Text.contains("`artifactId` = application name"))

// ---------------------------------------------------------------------------
// 3.8 The README publishes the C2 shell: initial topology, package-base
//     prefix, core/feature split, authentication division and the single
//     contract location.
// ---------------------------------------------------------------------------
def namesStart = text.indexOf('<a id="modularizacao-da-aplicacao-os-nomes-que-nao-sao-a-mesma-coisa" name=')
def namesEnd = text.indexOf('<a id="modularizacao-da-aplicacao-regras-de-inferencia-do-pacote" name=', namesStart)
def names = (namesStart >= 0 && namesEnd > namesStart) ? text.substring(namesStart, namesEnd) : ''

check("3.8.1 the modularization section states C2 is the initial topology",
        modular.contains("C2") && modular.contains("topologia inicial"))
check("3.8.2 the modularization section states C1 is a future extraction",
        modular.contains("C1") && modular.contains("extração futura"))
check("3.8.3 the modularization section does not defer the topology",
        !modular.contains("decisão posterior"))
check("3.8.4 the names section makes the package base the prefix of the shared core",
        names.contains("<PACKAGE BASE>") && names.contains("núcleo compartilhado"))
check("3.8.5 the names section makes the package base the prefix of the feature",
        names.contains("<PACKAGE BASE>.<entity_package_name>") && names.contains("funcionalidade"))
check("3.8.6 the README publishes the 4 + 3 authentication split",
        text.contains("4 peças") && (text.contains("3 peças") || text.contains("4 + 3") || text.contains("3 vinculadas")))
check("3.8.7 the README publishes the core folders and the CRUD location",
        text.contains("config/authentication") && text.contains("config/properties") &&
                text.contains("config/routes") && text.contains("CRUD"))
check("3.8.8 the README carries no feature-level config folder",
        !text.contains("<Entity>/config/"))
check("3.8.9 the README publishes the single contract location",
        text.contains("src/test/java/<PACKAGE BASE>/<entity_package_name>/contract/") &&
                !text.contains("src/test/java/<entity_package_name>/contract/"))
check("3.8.10 the README publishes the configuration test location",
        text.contains("src/test/java/<PACKAGE BASE>/config/properties/"))
check("3.8.11 the README carries no old test paths",
        !text.contains("src/test/java/<Entity>/config/properties/"))

// ---------------------------------------------------------------------------
// 3.9 The partial is documented in the README: coordinates, install command,
//     the 9 options, the 2 filesets, the per-feature contract, the POM merge
//     warning, and none of the forbidden promises.
// ---------------------------------------------------------------------------
def partialStart = text.indexOf('<a id="archetype-parcial" name=')
def partialEnd = text.indexOf('<a id="acrescentando-novas-flags" name=', partialStart)
def partialSection = (partialStart >= 0 && partialEnd > partialStart)
        ? text.substring(partialStart, partialEnd) : ""

def partialOptions = [
        "entity_name", "entity_package_name", "enable_custom_entity_attributes",
        "custom_entity_attributes_list", "custom_entity_attribute_imports",
        "contract_enum_definitions", "contract_nested_type_definitions",
        "entity_contract_file_path", "enable_lombok_support"
]
def missingPartialOptions = partialOptions.findAll { String option ->
    !partialSection.contains("`${option}`")
}

check("3.9.1 the README carries the partial section", !partialSection.isEmpty())
check("3.9.2 the index links the partial section", text.contains('href="#archetype-parcial"'))
check("3.9.3 the README cites the partial artifact",
        text.contains("com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT"))
check("3.9.4 the README cites the partial install command",
        text.contains("mvn -B -f feature-archetype/pom.xml clean install"))
check("3.9.5 the README cites the 9 partial options: ${missingPartialOptions}",
        partialSection.contains("9 opções") && missingPartialOptions.isEmpty())
check("3.9.6 the README cites the 2 partial filesets",
        partialSection.contains("2 filesets"))
check("3.9.7 the README publishes the per-feature contract",
        partialSection.contains("src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json"))
check("3.9.8 the README warns about the POM merge",
        partialSection.toLowerCase().contains("merge do pom mínimo") &&
                partialSection.contains("GAV da aplicação não muda"))
def oldContractPath = "src/test/resources/" + "contracts/contract.json"
check("3.9.9 the README does not cite the old contract path",
        !text.contains(oldContractPath))
check("3.9.10 the README does not publish verification counts",
        !(text =~ /(?m)^.*\b\d+\s+(?:verificações|verificacoes|checks)\b.*$/).find())
// 3.9.11: the source-single and parity-oracle features are delivered; the
// README may document "Fase 4" and the oracle. Phase 3 remains out of the
// published prose to avoid a chronological promise.
check("3.9.11 the README does not promise roadmap Phase 3",
        !text.contains("Fase 3"))

// ---------------------------------------------------------------------------
// 3.10 The README carries the C2 modularization system section, the six-step
//      CI pipeline in order, and only anchors that exist.
// ---------------------------------------------------------------------------
def systemStart = text.indexOf('<a id="sistema-de-modularizacao-c2" name=')
def systemEnd = text.indexOf('<a id="acrescentando-novas-flags" name=', systemStart)
def system = (systemStart >= 0 && systemEnd > systemStart)
        ? text.substring(systemStart, systemEnd) : ""
def ciStart = text.indexOf('<a id="testabilidade-como-rodar-maven" name=')
def ciEnd = text.indexOf('<a id="testabilidade-verify-groovy-o-hook-pos-build" name=', ciStart)
def ciSection = (ciStart >= 0 && ciEnd > ciStart)
        ? text.substring(ciStart, ciEnd) : ""

check("3.10.1 the README carries the C2 modularization system section", !system.isEmpty())
check("3.10.2 the system section states C2 is current and C1 is future",
        system.contains("C2") && system.contains("C1") && system.contains("extração futura"))
check("3.10.3 the system section documents the shell and partial routes",
        system.contains("shell") && system.contains("parcial") &&
                system.contains("cria a aplicação") && system.contains("acrescenta uma funcionalidade"))
check("3.10.4 the system section documents the per-feature contract",
        system.contains("src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json") &&
                system.contains("src/test/java/<pacote base>/<entity_package_name>/contract/"))
check("3.10.5 the system section documents the single source and the guard",
        system.contains("fonte única") && system.contains("guarda") &&
                system.contains("13") && system.contains("1 entidade transformada") &&
                system.contains("0 cópias locais"))
check("3.10.6 the system section documents the parity oracle and the opt-in command",
        system.contains("oráculo de paridade") && system.contains("20 arquivos") &&
                system.contains("-Deda.verify.parity=true"))
check("3.10.7 the system section documents the limits",
        system.contains("C1") && system.contains("migração") &&
                system.contains("uma funcionalidade por execução"))
check("3.10.8 the system section carries the Cliente -> Produto example",
        system.contains("Cliente") && system.contains("Produto") &&
                system.contains("clinica-dr-antonio") && system.contains("br.com.drantonio"))
check("3.10.9 the system section publishes the catalog counts",
        system.contains("35 opções") && system.contains("18 filesets") &&
                system.contains("9 opções") && system.contains("2 filesets"))

def ciCommands = [
        'mvn -B clean install "-Darchetype.test.skip=true"',
        'mvn -B -f feature-archetype/pom.xml clean install',
        'mvn -B test "-Deda.combined=true"',
        'mvn -B test "-Deda.verify.parity=true"',
        'mvn -B clean integration-test',
        'mvn -B test "-Deda.verify.installed.jar=true"'
]
def ciPositions = ciCommands.collect { String cmd -> ciSection.indexOf(cmd) }
check("3.10.10 the README CI section carries the six-step pipeline in order",
        ciPositions.every { int p -> p >= 0 } &&
                (0..4).every { int i -> ciPositions[i] < ciPositions[i + 1] })
check("3.10.11 the oracle is documented as a shared-slice test, not production",
        system.contains("fatia compartilhada") && system.contains("não é produção") &&
                system.contains("não compara o app inteiro"))

def citedAnchors = []
(system =~ /href="#([a-z0-9-]+)"/).each { citedAnchors << it[1] }
(system =~ /\]\(#([a-z0-9-]+)\)/).each { citedAnchors << it[1] }
citedAnchors = citedAnchors.unique()
def missingAnchors = citedAnchors.findAll { String a -> !text.contains('id="' + a + '"') }
check("3.10.12 every anchor cited by the system section exists: ${missingAnchors}", missingAnchors.isEmpty())

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
