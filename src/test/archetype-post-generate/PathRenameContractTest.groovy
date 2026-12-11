/**
 * Contract test for the RECOMPOSED PACKAGED PROCEDURE (feature 017).
 *
 * The procedure lives in llm-maven-flags-inference/, with 29 files in five
 * subfolders (2 / 7 / 10 / 6 / 4). The source tree and target/classes carry
 * the same inventory, and the map is the single source of the order.
 *
 * This suite proves:
 *
 *   A. the new root keeps the five subfolders and the 29 locked files, in the
 *      source tree and in target/classes;
 *   B. the map declares the five categories and the 29-file inventory;
 *   C. (opt-in) the installed JAR carries the 29 procedure files.
 *
 * The README is updated in Phase 5; its content is validated by the feature
 * checklist there, not by this suite.
 */
def procedure = new File("src/main/resources/llm-maven-flags-inference")
def packaged = new File("target/classes/llm-maven-flags-inference")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}
def rel = { File root, File f ->
    f.absolutePath.substring(root.absolutePath.length() + 1).replace('\\', '/')
}
def filesOf = { File root ->
    def out = []
    if (root.isDirectory()) root.eachFileRecurse { File f -> if (f.isFile()) out << rel(root, f) }
    out.sort()
}

def categories = [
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

def canonical = "llm-maven-flags-inference/01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md"
def entryRelative = "01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md"
def mapRelative = "01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md"

// ---------------------------------------------------------------------------
// A. the new root keeps the five subfolders and the 29 locked files
// ---------------------------------------------------------------------------
def sourceFiles = filesOf(procedure)
def sourceDirs = procedure.isDirectory()
        ? procedure.listFiles().findAll { it.isDirectory() }*.name.sort()
        : []
def distribution = categories.collect { String category ->
    filesOf(new File(procedure, category)).size()
}

check("1.1 the procedure root exists", procedure.isDirectory())
check("1.2 the five subfolders keep their names: ${sourceDirs}", sourceDirs == categories.sort())
check("1.3 the procedure root carries exactly 30 files: ${sourceFiles.size()}", sourceFiles.size() == 30)
check("1.4 the 30 relative paths are the locked ones", sourceFiles == procedureFiles.sort())
check("1.5 the new entry exists in the source tree", new File(procedure, entryRelative).isFile())
check("1.6 the distribution is 2 / 8 / 10 / 6 / 4: ${distribution}", distribution == [2, 8, 10, 6, 4])

def packagedFiles = filesOf(packaged)
check("1.7 target/classes carries the same 30 files: ${packagedFiles.size()}",
        packagedFiles == procedureFiles.sort())
check("1.8 the new entry exists in target/classes", new File(packaged, entryRelative).isFile())
check("1.9 the archetype-resources tree carries no procedure folder",
        !new File("src/main/resources/archetype-resources/llm-maven-flags-inference").exists() &&
                !new File("target/classes/archetype-resources/llm-maven-flags-inference").exists())

// ---------------------------------------------------------------------------
// B. the map declares the five categories and the 29-file inventory
// ---------------------------------------------------------------------------
def map = new File(procedure, mapRelative)
def mapText = map.isFile() ? map.getText("UTF-8") : ""

check("2.1 the map exists at the new path", map.isFile())
check("2.2 the map has one subsection per category",
        categories.every { mapText.contains("### ${it} ") })
check("2.3 the map declares 30 files, 24 Markdown and 6 JSON",
        mapText.contains("30 arquivos") && mapText.contains("24 Markdown") && mapText.contains("6 JSON"))
check("2.4 the map declares the 2 / 8 / 10 / 6 / 4 distribution",
        mapText.contains("2 / 8 / 10 / 6 / 4"))
check("2.5 the map lists every procedure file",
        procedureFiles.every { mapText.contains(it) })
check("2.6 the first prompt starts at the beginning",
        new File(procedure, entryRelative).getText("UTF-8").startsWith("**Sequência**: `início` → "))

// ---------------------------------------------------------------------------
// C. opt-in: the installed artifact carries the new root
// ---------------------------------------------------------------------------
if (System.getProperty("eda.verify.installed.jar") == "true") {
    def jar = new File(System.getProperty("user.home"),
            ".m2/repository/com/eda-archetype/eda-archetype/0.0.1-SNAPSHOT/eda-archetype-0.0.1-SNAPSHOT.jar")
    check("3.1 the installed artifact exists", jar.isFile())
    if (jar.isFile()) {
        def zip = new java.util.zip.ZipFile(jar)
        def entries = zip.entries().collect { it.name }
        def installedFiles = entries.findAll { it ==~ /^llm-maven-flags-inference\/.+\.(md|json)$/ }
        def entry = zip.getEntry(canonical)
        def installedEntry = entry == null ? "" : zip.getInputStream(entry).getText("UTF-8")
        zip.close()
        check("3.2 the installed artifact carries the 30 procedure files: ${installedFiles.size()}",
                installedFiles.size() == 30)
        check("3.3 the installed entry is the new procedure",
                installedEntry.contains("Validar o spec de entrada"))
        check("3.4 the installed artifact carries the five categories",
                categories.every { String category -> entries.any { String e -> e.startsWith("llm-maven-flags-inference/${category}/") } })
    }
}

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
