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
def procedureDistribution = ["01-entrada-e-mapa-do-procedimento", "02-resolucao-das-entradas-do-spec", "03-preparacao-do-agente", "04-classificacao-e-identidade-do-contrato", "05-gerenciamento-de-modulos", "06-coordenadas-e-destino-da-geracao", "07-atributos-e-tipos-do-contrato", "08-decisao-e-materializacao-do-contrato", "09-montagem-do-comando-maven", "10-relato-do-contrato", "11-execucao-e-relatorio-final", "12-templates-de-contrato", "13-referencias-normativas-do-procedimento"].collect { String dir ->
    int n = 0
    new File(procedureDir, dir).eachFileRecurse { File f -> if (f.isFile()) n++ }
    n
}
check("2.3 the procedure tree publishes 54 files, 48 Markdown and 6 JSON: ${procedureCount}/${procedureMd}/${procedureJson}",
        procedureCount == 54 && procedureMd == 48 && procedureJson == 6)
check("2.3.1 the procedure tree publishes the 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5 distribution: ${procedureDistribution}",
        procedureDistribution == [2, 6, 2, 3, 4, 3, 10, 4, 2, 2, 5, 6, 5])
check("2.4 the README publishes the size of the post-processor: ${fragmentCount} fragmentos",
        text.contains("${fragmentCount} fragmentos"))
check("2.5 the README publishes the composition of the post-processor",
        text.contains("${assetCounts.body} `body/`") &&
                text.contains("${assetCounts.variables} `variables/`") &&
                text.contains("${assetCounts.generators} `generators/`") &&
                text.contains("${assetCounts.snippets} `snippets/`"))

// ---------------------------------------------------------------------------
// 2.6 The published size of the template tree never drifts
//
// The bold **N templates** claim is the contract; the prose "4 templates"
// (Lombok notes) is not a published size and must not be matched.
// ---------------------------------------------------------------------------
int templateCount = 0
new File("src/main/resources/archetype-resources").eachFileRecurse { File f ->
    if (f.isFile()) templateCount++
}
def templateClaim = (text =~ /\*\*(\d+) templates\*\*/)
int claimedTemplates = templateClaim.find() ? (templateClaim.group(1) as int) : -1
check("2.6 the published template count matches the tree: ${claimedTemplates} x ${templateCount}",
        claimedTemplates < 0 || claimedTemplates == templateCount)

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
def helpers = ["PostProcessorHarness.groovy", "TemplateRenderer.groovy"]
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
(text =~ /(?m)^.*\b\d+\s+(?:suites|suítes|checks|fixtures)\b.*$/).each { m ->
    hardCoded << m[0].trim()
}
check("3.3 the README does not hard-code the test counts: ${hardCoded}", hardCoded.isEmpty())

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

def promptStart = text.indexOf('<a id="testabilidade-prompts-para-homologacao-manual-geracao-via-opencode-04-cenarios" name=')
def scenarioEAnchorStart = text.indexOf('<a id="testabilidade-prompts-para-homologacao-manual-geracao-via-opencode-04-cenarios-cenario-e-raiz-mais-filho" name=')
def flagsStart = text.indexOf('<a id="flags-do-mvn-archetype-generate" name=')
def singlePromptEnd = (scenarioEAnchorStart > promptStart) ? scenarioEAnchorStart : flagsStart
def singlePrompt = (promptStart >= 0 && singlePromptEnd > promptStart)
        ? text.substring(promptStart, singlePromptEnd) : ""

check("3.4 the operator spec section exists", !specSection.isEmpty())
check("3.4.1 the operator spec section documents PASTA DE DESTINO",
        specSection.contains("PASTA DE DESTINO"))
check("3.4.2 the operator spec section names Gate D", specSection.contains("Gate D"))
check("3.4.3 the operator spec section links to the detailed example and the single prompt carries the destination section",
        specSection.contains("#testabilidade-prompts-para-homologacao-manual-geracao-via-opencode-04-cenarios") &&
                singlePrompt.contains("7. PASTA DE DESTINO:"))

// ---------------------------------------------------------------------------
// 3.5 The operator spec is portable: preamble, seven entries and no module
//     identity. The canonical section is an index; the four §7 scenarios A-D
//     are the templates, one exclusive slice per scenario anchor.
// ---------------------------------------------------------------------------
def pom = new File("pom.xml")
def pomText = pom.isFile() ? pom.getText("UTF-8") : ""
def versionMatcher = pomText =~ /(?s)<artifactId>eda-archetype<\/artifactId>\s*<version>([^<]+)<\/version>/
def archetypeVersion = versionMatcher.find() ? versionMatcher.group(1).trim() : ""

def specSections = [promptUnico: singlePrompt]

def missingPreamble = []
specSections.each { String name, String body ->
    if (!body.contains("0. PROCEDIMENTO:")) missingPreamble << name
}
check("3.5.1 every spec template carries the 0. PROCEDIMENTO preamble: ${missingPreamble}",
        missingPreamble.isEmpty())

def prompt00Path = "llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md"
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
        "3. PACKAGE BASE",
        "4. USE-CASE",
        "5. CONTRATO JSON",
        "6. OPÇÕES DO ARCHETYPE",
        "7. PASTA DE DESTINO"
]
def missingEntries = []
specSections.each { String name, String body ->
    requiredEntries.each { String entry ->
        if (!body.contains(entry)) missingEntries << "${name}:${entry}"
    }
}
check("3.5.4 every spec template carries the seven canonical entries: ${missingEntries}",
        missingEntries.isEmpty())

// ---------------------------------------------------------------------------
// 3.5.7-3.5.9 The spec publishes the options section (item 6)
// ---------------------------------------------------------------------------
def optionsStart = singlePrompt.indexOf("6. OPÇÕES DO ARCHETYPE")
def optionsEnd = singlePrompt.indexOf("7. PASTA DE DESTINO")
def optionsSection = (optionsStart >= 0 && optionsEnd > optionsStart)
        ? singlePrompt.substring(optionsStart, optionsEnd) : ""
def optionLines = optionsSection.readLines().findAll {
    it.contains("(Default: ") && (it.contains("[ ]") || it.contains("[X]") || it.contains("_"))
}
check("3.5.13 the spec carries the options section before the destination",
        !optionsSection.isEmpty() && optionsStart < optionsEnd)
check("3.5.14 the options section carries 18 flags in 19 lines: ${optionLines.size()}",
        optionLines.size() == 19)
check("3.5.15 every option line declares the default",
        optionLines.every { it.contains("(Default: ") })

check("3.5.5 the canonical template carries the package-base examples",
        specSection.contains("`-Dpackage=br.com.petshopfeliz`") &&
                specSection.contains("`-Dpackage=br.com.petshopfeliz.veterinario`"))
check("3.5.6 the single prompt uses the consolidated destination B",
        singlePrompt.contains("C:\\Temp\\eda-005-destino-b"))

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
def entryMarkers = ["tipo de módulo", "application name", "package base", "use case", "contrato json", "opções do archetype", "pasta de destino"]
def missingMarkers = entryMarkers.findAll { String marker -> !whatEntersLower.contains(marker) }
check("3.5.8 the spec entry table lists the seven entries: ${missingMarkers}",
        missingMarkers.isEmpty())

check("3.5.9 the single prompt publishes the top-level enum",
        singlePrompt.contains('"status": ["ATIVO", "CANCELADO"]'))

check("3.5.10 the single prompt publishes the three-level nested chain",
        singlePrompt.contains('"detalhes_categoria"') &&
                singlePrompt.contains('"fabricante_origem"') &&
                singlePrompt.contains('"tipo_origem"'))

check("3.5.11 the single prompt publishes the four top-level attributes",
        singlePrompt.contains('"nome_produto"') &&
                singlePrompt.contains('"preco"') &&
                singlePrompt.contains('"quantidade_estoque"') &&
                singlePrompt.contains('"status"'))

// ---------------------------------------------------------------------------
// 3.6 Reproducibility: the generation command pins the archetype plugin
//     version, and the README and the packaged procedure agree with the
//     pluginManagement of the pom. The pin keeps requiresProject=false true
//     for every generation, regardless of what the ~/.m2 resolves.
// ---------------------------------------------------------------------------
def pluginVersionMatcher = pomText =~ /(?s)<artifactId>maven-archetype-plugin<\/artifactId>\s*<version>([^<]+)<\/version>/
def pluginVersion = pluginVersionMatcher.find() ? pluginVersionMatcher.group(1).trim() : ""
def pluginCoordinate = "maven-archetype-plugin:${pluginVersion}"
def prompt04 = new File("src/main/resources/llm-maven-flags-inference/09-montagem-do-comando-maven/01-montar-template-do-comando-maven.md")
def prompt04Text = prompt04.isFile() ? prompt04.getText("UTF-8") : ""
def prompt05 = new File("src/main/resources/llm-maven-flags-inference/11-execucao-e-relatorio-final/01-executar-geracao-do-modulo-com-maven.md")
def prompt05Text = prompt05.isFile() ? prompt05.getText("UTF-8") : ""
check("3.6.1 the pom pins the archetype plugin: ${pluginVersion}",
        pluginVersion.length() > 0)
check("3.6.2 the README generation example pins the archetype plugin: ${pluginCoordinate}",
        text.contains(pluginCoordinate))
check("3.6.3 the packaged procedure pins the archetype plugin in 09/01: ${pluginCoordinate}",
        prompt04Text.contains(pluginCoordinate))
check("3.6.4 11/01 keeps the requiresProject=false note",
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

def prompt00 = new File("src/main/resources/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md")
def prompt00Text = prompt00.isFile() ? prompt00.getText("UTF-8") : ""
def promptIdentity = new File("src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/05-resolver-pacote-base.md")
def promptIdentityText = promptIdentity.isFile() ? promptIdentity.getText("UTF-8") : ""
def prompt03 = new File("src/main/resources/llm-maven-flags-inference/06-coordenadas-e-destino-da-geracao/01-emitir-coordenadas-do-pacote-base.md")
def prompt03Text = prompt03.isFile() ? prompt03.getText("UTF-8") : ""
def promptArtifact = new File("src/main/resources/llm-maven-flags-inference/06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md")
def promptArtifactText = promptArtifact.isFile() ? promptArtifact.getText("UTF-8") : ""
check("3.7.8 01/01 requires APPLICATION NAME and 02/05 declares ORG_DOMAIN",
        prompt00Text.contains("APPLICATION NAME") && promptIdentityText.contains("ORG_DOMAIN"))
check("3.7.9 06/01 stops when package base duplicates entity_package_name",
        prompt03Text.contains("entity_package_name") && prompt03Text.contains("STOP-IN-05") &&
                prompt03Text.contains("terminar com"))
check("3.7.10 09/01 carries the application name in the command line",
        prompt04Text.contains("'-DartifactId=<application-name>'"))
check("3.7.11 06/02 states artifactId = application name",
        promptArtifactText.contains("`artifactId` = application name"))

// ---------------------------------------------------------------------------
// 3.8 Domain modulation: the public contract of moduleType
// ---------------------------------------------------------------------------
def modulationStart = text.indexOf('<a id="modulacao-de-dominio" name=')
def modulationEnd = text.indexOf('<a id="modulacao-da-aplicacao-modulacao-com-maven" name=', modulationStart)
def modulation = (modulationStart >= 0 && modulationEnd > modulationStart)
        ? text.substring(modulationStart, modulationEnd) : ''
check("3.8.1 the README carries the domain modulation section", !modulation.isEmpty())
check("3.8.2 the section names the six moduleType values",
        ["domain-root", "domain-child", "maven-root", "maven-child",
         "microservice-root", "microservice-child"].every { modulation.contains(it) })
check("3.8.3 the section names the marker, the sandbox, the contract, the lock, the journal and the rollback",
        ["<edaModuleType>domain-root</edaModuleType>", "archetype-sandbox-",
         "contracts/<dom", ".archetype-domain-child.lock", ".archetype-domain-child.journal",
         "Rollback"].every { modulation.contains(it) })
check("3.8.4 the section publishes the public counts",
        ["29 flags", "42 entidades", "72 fragmentos", "13 filesets", "87 templates",
         "54 arquivos"].every { modulation.contains(it) })
def scenarioEStart = text.indexOf('<a id="testabilidade-prompts-para-homologacao-manual-geracao-via-opencode-04-cenarios-cenario-e-raiz-mais-filho" name=')
def scenarioFStart = text.indexOf('<a id="testabilidade-prompts-para-homologacao-manual-geracao-via-opencode-04-cenarios-cenario-f-cinco-abortos" name=')
check("3.8.5 scenario E exists and mentions the parent test command",
        scenarioEStart >= 0 && scenarioFStart > scenarioEStart &&
                text.substring(scenarioEStart, scenarioFStart).contains("mvn -q test"))
def flagsAnchor = text.indexOf('<a id="flags-do-mvn-archetype-generate" name=', scenarioFStart)
check("3.8.6 scenario F exists and lists the five aborts",
        scenarioFStart >= 0 && flagsAnchor > scenarioFStart &&
                ["MOD-01", "MOD-04", "MOD-10", "MOD-11", "MOD-12"].every {
                    text.substring(scenarioFStart, flagsAnchor).contains(it)
                })
def inferenceStart = text.indexOf("**Precedência** (quem vence")
def inferenceEnd = text.indexOf('<a id="inferencia-de-contrato-e-use-case', inferenceStart)
def inference = (inferenceStart >= 0 && inferenceEnd > inferenceStart)
        ? text.substring(inferenceStart, inferenceEnd) : ''
check("3.8.7 the inference allowlist names entity_name and moduleType",
        inference.contains("`entity_name`") && inference.contains("`moduleType`"))
check("3.8.8 the modulation section describes the child exclusions",
        modulation.contains("**/ApiStarter.java") &&
                !modulation.contains("config/**") &&
                modulation.contains("exclusões do filho"))

// ---------------------------------------------------------------------------
// 3.9 App modulation umbrella: three types + the naming annex
// ---------------------------------------------------------------------------
def appModulationStart = text.indexOf('<a id="modulacao-da-aplicacao" name=')
def appModulationEnd = text.indexOf('<a id="procedimento-para-especificacao-spec" name=', appModulationStart)
def appModulation = (appModulationStart >= 0 && appModulationEnd > appModulationStart)
        ? text.substring(appModulationStart, appModulationEnd) : ''
check("3.9.1 the README carries the app modulation umbrella", !appModulation.isEmpty())
check("3.9.2 the umbrella carries the three types and the naming annex",
        ["modulacao-da-aplicacao-modulacao-de-dominio",
         "modulacao-da-aplicacao-modulacao-com-maven",
         "modulacao-da-aplicacao-modulacao-com-microservicos",
         "modulacao-da-aplicacao-nomes-e-identidade"].every { appModulation.contains(it) })
check("3.9.3 the reserved Maven and microservice types abort with MOD-10",
        ["maven-root", "maven-child", "microservice-root", "microservice-child", "MOD-10"].every {
            appModulation.contains(it)
        })
check("3.9.4 the domain type is the implemented one",
        appModulation.contains("Implementados até o momento:") &&
                appModulation.contains("`domain-child` (modulação por domínio)"))

check("3.9.5 the umbrella links to the manual scenarios",
        (appModulation =~ /\[7\) PROMPTS P\/ TESTE .*?\]\(#testabilidade-prompts-para-homologacao-manual-geracao-via-opencode-04-cenarios\)/).find())

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
