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
check("2.3 the catalog has 29 required properties",
        (metadataText =~ /<requiredProperty\s+key=/).count == 29)
check("2.4 the catalog carries 29 default values",
        (metadataText =~ /<defaultValue>/).count == 29)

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
        "01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md")

def procedureCategories = ["01-entrada-e-mapa-do-procedimento", "02-resolucao-das-entradas-do-spec", "03-preparacao-do-agente", "04-classificacao-e-identidade-do-contrato", "05-gerenciamento-de-modulos", "06-coordenadas-e-destino-da-geracao", "07-atributos-e-tipos-do-contrato", "08-decisao-e-materializacao-do-contrato", "09-montagem-do-comando-maven", "10-relato-do-contrato", "11-execucao-e-relatorio-final", "12-templates-de-contrato", "13-referencias-normativas-do-procedimento"]

def procedureFiles = [
        "01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md",
        "01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md",
        "02-resolucao-das-entradas-do-spec/01-resolver-o-use-case.md",
        "02-resolucao-das-entradas-do-spec/02-validar-o-contrato-de-entrada.md",
        "02-resolucao-das-entradas-do-spec/03-resolver-o-destino-da-entrada.md",
        "02-resolucao-das-entradas-do-spec/04-resolver-application-name.md",
        "02-resolucao-das-entradas-do-spec/05-resolver-pacote-base.md",
        "02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md",
        "03-preparacao-do-agente/01-definir-papel-e-restricoes-do-agente.md",
        "03-preparacao-do-agente/02-localizar-archetype-e-carregar-catalogo.md",
        "05-gerenciamento-de-modulos/01-resolver-tipo-de-modulo.md",
        "05-gerenciamento-de-modulos/02-resolver-domain-root.md",
        "05-gerenciamento-de-modulos/03-resolver-domain-child-e-destino-do-dominio.md",
        "05-gerenciamento-de-modulos/04-verificar-sandbox.md",
        "06-coordenadas-e-destino-da-geracao/01-emitir-coordenadas-do-pacote-base.md",
        "06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md",
        "06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md",
        "09-montagem-do-comando-maven/01-montar-template-do-comando-maven.md",
        "09-montagem-do-comando-maven/02-verificar-checklist-do-comando-maven.md",
        "11-execucao-e-relatorio-final/01-executar-geracao-do-modulo-com-maven.md",
        "11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md",
        "11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md",
        "11-execucao-e-relatorio-final/04-classificar-entregaveis.md",
        "11-execucao-e-relatorio-final/05-emitir-relatorio-final.md",
        "04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md",
        "04-classificacao-e-identidade-do-contrato/02-resolver-nome-da-entidade.md",
        "04-classificacao-e-identidade-do-contrato/03-resolver-pacote-da-entidade.md",
        "07-atributos-e-tipos-do-contrato/01-extrair-atributos.md",
        "07-atributos-e-tipos-do-contrato/02-normalizar-atributos.md",
        "07-atributos-e-tipos-do-contrato/03-serializar-atributos.md",
        "07-atributos-e-tipos-do-contrato/04-resolver-tipos.md",
        "07-atributos-e-tipos-do-contrato/05-resolver-enums.md",
        "07-atributos-e-tipos-do-contrato/06-resolver-imports.md",
        "07-atributos-e-tipos-do-contrato/07-derivar-pojos-de-objetos-aninhados.md",
        "07-atributos-e-tipos-do-contrato/08-serializar-tipos-em-flags.md",
        "07-atributos-e-tipos-do-contrato/09-serializar-enums-em-flags.md",
        "07-atributos-e-tipos-do-contrato/10-serializar-imports-em-flags.md",
        "08-decisao-e-materializacao-do-contrato/01-selecionar-valor-final-por-precedencia.md",
        "08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md",
        "08-decisao-e-materializacao-do-contrato/03-materializar-contrato.md",
        "08-decisao-e-materializacao-do-contrato/04-emitir-caminho-do-contrato.md",
        "10-relato-do-contrato/01-relatar-proveniencia.md",
        "10-relato-do-contrato/02-relatar-fontes-descartadas.md",
        "12-templates-de-contrato/01-schema-contrato.json",
        "12-templates-de-contrato/02-contrato-plano.json",
        "12-templates-de-contrato/03-contrato-objetos-aninhados.json",
        "12-templates-de-contrato/04-contrato-enums.json",
        "12-templates-de-contrato/05-contrato-tipos-do-projeto.json",
        "12-templates-de-contrato/06-contrato-attributes-explicito.json",
        "13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md",
        "13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md",
        "13-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md",
        "13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md",
        "13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md"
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

check("5.1 the thirteen procedure categories exist in the source tree",
        procedureCategories.every { new File(procedureSource, it).isDirectory() })
check("5.2 the procedure tree carries the 54 procedure files",
        procedureFiles.size() == 54 && procedureFiles.every { new File(procedureSource, it).isFile() })
check("5.3 the procedure tree carries 48 Markdown and 6 JSON",
        sourceProcedure.size() == 54 &&
                sourceProcedure.count { it.name.endsWith(".md") } == 48 &&
                sourceProcedure.count { it.name.endsWith(".json") } == 6)
check("5.4 the index lists every procedure file",
        procedureIndexText.length() > 0 && procedureFiles.every { procedureIndexText.contains(it) })
check("5.5 target/classes carries the 54 procedure files",
        packagedProcedure.size() == 54 &&
                packagedProcedure.count { it.name.endsWith(".md") } == 48 &&
                packagedProcedure.count { it.name.endsWith(".json") } == 6)
check("5.6 the thirteen categories follow the 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5 distribution: ${distribution}",
        distribution == [2, 6, 2, 3, 4, 3, 10, 4, 2, 2, 5, 6, 5])
check("5.7 the archetype-resources tree carries no procedure folder",
        !new File("src/main/resources/archetype-resources/utils").exists() &&
                !new File("target/classes/archetype-resources/utils").exists() &&
                !new File("src/main/resources/archetype-resources/llm-maven-flags-inference").exists() &&
                !new File("target/classes/archetype-resources/llm-maven-flags-inference").exists())

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
