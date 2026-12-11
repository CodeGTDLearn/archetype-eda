/**
 * Unit test for the MAVEN side of the archetype build.
 *
 * Asserts the artifacts produced by the build lifecycle (generate-resources /
 * process-resources) and the pom wiring that produces them. Runs in the
 * `test` phase, after process-resources.
 */
def metadata = new File("target/classes/META-INF/maven/archetype-metadata.xml")
def composed = new File("target/classes/META-INF/archetype-post-generate.groovy")
def pom = new File("pom.xml")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}

check("1.1 archetype-metadata.xml exists", metadata.isFile())
check("1.2 archetype-post-generate.groovy exists", composed.isFile())
check("1.3 pom.xml exists", pom.isFile())
// The post-processor source lives in archetype_post_generate_{body,variables,
// generators,snippets}/ and is COMPOSED into target/classes. A legacy monolith
// in src/main/resources/META-INF would be copied by the resources plugin to the
// same target path and could shadow the composed script (order within
// process-resources is not contractual), so its absence is part of the contract.
check("1.4 the legacy monolithic post-generate script is absent from the source tree",
        !new File("src/main/resources/META-INF/archetype-post-generate.groovy").exists())

if (!metadata.isFile() || !composed.isFile() || !pom.isFile()) {
    println ""
    println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
    if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
    return
}

def metadataText = metadata.getText("UTF-8")
def pomText = pom.getText("UTF-8")

// ---------------------------------------------------------------------------
// 2) Catalog artifact
// ---------------------------------------------------------------------------
check("2.1 the descriptor root is archetype-descriptor",
        metadataText.contains("<archetype-descriptor"))
check("2.2 the identity transform removed the DOCTYPE", !metadataText.contains("<!DOCTYPE"))
check("2.3 the catalog has 30 required properties",
        (metadataText =~ /<requiredProperty\s+key=/).count == 30)
check("2.4 the catalog carries 30 default values",
        (metadataText =~ /<defaultValue>/).count == 30)

// ---------------------------------------------------------------------------
// 3) Composed post-processor artifact
// ---------------------------------------------------------------------------
check("3.1 the composed script is non-trivial", composed.length() > 40000)
def composes = true
try { new GroovyShell().parse(composed.getText("UTF-8")) } catch (Throwable t) { composes = false }
check("3.2 the composed script is valid Groovy", composes)
check("3.3 the composed script is Groovy (no Velocity directive)",
        !(composed.getText("UTF-8") =~ /(?m)^\s*#(?:if|set|end)\b/))

// ---------------------------------------------------------------------------
// 4) pom wiring (the Maven pipeline that produces the artifacts above)
// ---------------------------------------------------------------------------
check("4.1 the archetype packaging extension is declared",
        pomText.contains("archetype-packaging"))
check("4.2 the xml-maven-plugin transform is wired", pomText.contains("xml-maven-plugin") &&
        pomText.contains("<goal>transform</goal>"))
check("4.3 the composer execution is wired (process-resources)",
        pomText.contains("archetype-post-generate-composer-execute"))
check("4.4 the post-generate test runner is wired (test)",
        pomText.contains("archetype-post-generate-test-runner"))
check("4.5 surefire is restricted to **/*Test.java", pomText.contains("**/*Test.java"))

// ---------------------------------------------------------------------------
// 5) Packaged procedure (llm-maven-flags-inference/) - the Option A artifacts
//    travel in the JAR
// ---------------------------------------------------------------------------
def procedureSource = new File("src/main/resources/llm-maven-flags-inference")
def procedureClasses = new File("target/classes/llm-maven-flags-inference")
def procedureIndex = new File(procedureSource,
        "01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md")

def procedureCategories = [
        "01-inicializacao",
        "02-procedimento-do-agente",
        "03-regras-de-formacao-do-contrato",
        "04-templates-de-contrato",
        "05-referencias-normativas-do-procedimento"
]

def procedureFiles = [
        "01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md",
        "01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md",
        "02-procedimento-do-agente/01-definir-o-papel-do-agente-e-as-restricoes-de-interpretacao-e-execucao.md",
        "02-procedimento-do-agente/02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md",
        "02-procedimento-do-agente/03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md",
        "02-procedimento-do-agente/04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md",
        "02-procedimento-do-agente/05-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md",
        "02-procedimento-do-agente/06-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md",
        "02-procedimento-do-agente/07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md",
        "02-procedimento-do-agente/08-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md",
        "03-regras-de-formacao-do-contrato/01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md",
        "03-regras-de-formacao-do-contrato/02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md",
        "03-regras-de-formacao-do-contrato/03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md",
        "03-regras-de-formacao-do-contrato/04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md",
        "03-regras-de-formacao-do-contrato/05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md",
        "03-regras-de-formacao-do-contrato/06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md",
        "03-regras-de-formacao-do-contrato/07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md",
        "03-regras-de-formacao-do-contrato/08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md",
        "03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md",
        "03-regras-de-formacao-do-contrato/10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md",
        "04-templates-de-contrato/01-schema-contrato.json",
        "04-templates-de-contrato/02-contrato-plano.json",
        "04-templates-de-contrato/03-contrato-objetos-aninhados.json",
        "04-templates-de-contrato/04-contrato-enums.json",
        "04-templates-de-contrato/05-contrato-tipos-do-projeto.json",
        "04-templates-de-contrato/06-contrato-attributes-explicito.json",
        "05-referencias-normativas-do-procedimento/01-definir-o-vocabulario-controlado-das-mensagens-de-parada.md",
        "05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md",
        "05-referencias-normativas-do-procedimento/03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md",
        "05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md"
]

def procedureIndexText = procedureIndex.isFile() ? procedureIndex.getText("UTF-8") : ""

def filesOf = { File root ->
    def out = []
    if (root.isDirectory()) root.eachFileRecurse { File f -> if (f.isFile()) out << f }
    out
}

def sourceProcedure = filesOf(procedureSource)
def packagedProcedure = filesOf(procedureClasses)
def distribution = procedureCategories.collect { String category ->
    filesOf(new File(procedureSource, category)).size()
}

check("5.1 the five procedure categories exist in the source tree",
        procedureCategories.every { new File(procedureSource, it).isDirectory() })
check("5.2 the procedure tree carries the 30 procedure files",
        procedureFiles.size() == 30 && procedureFiles.every { new File(procedureSource, it).isFile() })
check("5.3 the procedure tree carries 24 Markdown and 6 JSON",
        sourceProcedure.size() == 30 &&
                sourceProcedure.count { it.name.endsWith(".md") } == 24 &&
                sourceProcedure.count { it.name.endsWith(".json") } == 6)
check("5.4 the index lists every procedure file",
        procedureIndexText.length() > 0 && procedureFiles.every { procedureIndexText.contains(it) })
check("5.5 target/classes carries the 30 procedure files",
        packagedProcedure.size() == 30 &&
                packagedProcedure.count { it.name.endsWith(".md") } == 24 &&
                packagedProcedure.count { it.name.endsWith(".json") } == 6)
check("5.6 the five categories follow the 2 / 8 / 10 / 6 / 4 distribution: ${distribution}",
        distribution == [2, 8, 10, 6, 4])
check("5.7 the archetype-resources tree carries no procedure folder",
        !new File("src/main/resources/archetype-resources/utils").exists() &&
                !new File("target/classes/archetype-resources/utils").exists() &&
                !new File("src/main/resources/archetype-resources/llm-maven-flags-inference").exists() &&
                !new File("target/classes/archetype-resources/llm-maven-flags-inference").exists())

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
