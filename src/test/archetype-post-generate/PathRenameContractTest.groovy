/**
 * Contract test for the RECOMPOSED PACKAGED PROCEDURE (feature 017).
 *
 * The procedure lives in llm-maven-flags-inference/, with 29 files in five
 * subfolders (2 / 7 / 10 / 6 / 4). The source tree and target/classes carry
 * the same inventory, and the map is the single source of the order.
 *
 * This suite proves:
 *
 *   A. the new root keeps the five subfolders and the 54 locked files, in the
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
        "01-inicializacao/01-validar-a-entrada.md",
        "01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md",
        "01-inicializacao/03-resolver-o-use-case.md",
        "01-inicializacao/04-validar-o-contrato-de-entrada.md",
        "01-inicializacao/05-resolver-o-destino-da-entrada.md",
        "01-inicializacao/06-resolver-application-name.md",
        "01-inicializacao/07-resolver-pacote-base.md",
        "01-inicializacao/08-resolver-as-opcoes-de-flags.md",
        "02-procedimento-do-agente/01-definir-papel-e-restricoes-do-agente.md",
        "02-procedimento-do-agente/02-localizar-archetype-e-carregar-catalogo.md",
        "02-procedimento-do-agente/03-resolver-tipo-de-modulo.md",
        "02-procedimento-do-agente/04-resolver-domain-root.md",
        "02-procedimento-do-agente/05-resolver-domain-child-e-destino-do-dominio.md",
        "02-procedimento-do-agente/06-verificar-sandbox.md",
        "02-procedimento-do-agente/07-emitir-coordenadas-do-pacote-base.md",
        "02-procedimento-do-agente/08-emitir-coordenadas-do-application-name.md",
        "02-procedimento-do-agente/09-emitir-destino-da-geracao.md",
        "02-procedimento-do-agente/10-montar-template-do-comando-maven.md",
        "02-procedimento-do-agente/11-verificar-checklist-do-comando-maven.md",
        "02-procedimento-do-agente/12-executar-geracao-do-modulo-com-maven.md",
        "02-procedimento-do-agente/13-verificar-modulo-gerado.md",
        "02-procedimento-do-agente/14-tratar-falha-do-modulo.md",
        "02-procedimento-do-agente/15-classificar-entregaveis.md",
        "02-procedimento-do-agente/16-emitir-relatorio-final.md",
        "03-regras-de-formacao-do-contrato/01-classificar-chaves-em-flags-e-atributos.md",
        "03-regras-de-formacao-do-contrato/02-resolver-nome-da-entidade.md",
        "03-regras-de-formacao-do-contrato/03-resolver-pacote-da-entidade.md",
        "03-regras-de-formacao-do-contrato/04-extrair-atributos.md",
        "03-regras-de-formacao-do-contrato/05-normalizar-atributos.md",
        "03-regras-de-formacao-do-contrato/06-serializar-atributos.md",
        "03-regras-de-formacao-do-contrato/07-resolver-tipos.md",
        "03-regras-de-formacao-do-contrato/08-resolver-enums.md",
        "03-regras-de-formacao-do-contrato/09-resolver-imports.md",
        "03-regras-de-formacao-do-contrato/10-derivar-pojos-de-objetos-aninhados.md",
        "03-regras-de-formacao-do-contrato/11-serializar-tipos-em-flags.md",
        "03-regras-de-formacao-do-contrato/12-serializar-enums-em-flags.md",
        "03-regras-de-formacao-do-contrato/13-serializar-imports-em-flags.md",
        "03-regras-de-formacao-do-contrato/14-selecionar-valor-final-por-precedencia.md",
        "03-regras-de-formacao-do-contrato/15-validar-flags-contra-regras-do-catalogo.md",
        "03-regras-de-formacao-do-contrato/16-materializar-contrato.md",
        "03-regras-de-formacao-do-contrato/17-emitir-caminho-do-contrato.md",
        "03-regras-de-formacao-do-contrato/18-relatar-proveniencia.md",
        "03-regras-de-formacao-do-contrato/19-relatar-fontes-descartadas.md",
        "04-templates-de-contrato/01-schema-contrato.json",
        "04-templates-de-contrato/02-contrato-plano.json",
        "04-templates-de-contrato/03-contrato-objetos-aninhados.json",
        "04-templates-de-contrato/04-contrato-enums.json",
        "04-templates-de-contrato/05-contrato-tipos-do-projeto.json",
        "04-templates-de-contrato/06-contrato-attributes-explicito.json",
        "05-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md",
        "05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md",
        "05-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md",
        "05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md",
        "05-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md"
]

def canonical = "llm-maven-flags-inference/01-inicializacao/01-validar-a-entrada.md"
def entryRelative = "01-inicializacao/01-validar-a-entrada.md"
def mapRelative = "01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md"

// ---------------------------------------------------------------------------
// A. the new root keeps the five subfolders and the 54 locked files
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
check("1.3 the procedure root carries exactly 54 files: ${sourceFiles.size()}", sourceFiles.size() == 54)
check("1.4 the 54 relative paths are the locked ones", sourceFiles == procedureFiles.sort())
check("1.5 the new entry exists in the source tree", new File(procedure, entryRelative).isFile())
check("1.6 the distribution is 8 / 16 / 19 / 6 / 5: ${distribution}", distribution == [8, 16, 19, 6, 5])

def packagedFiles = filesOf(packaged)
check("1.7 target/classes carries the same 54 files: ${packagedFiles.size()}",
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
check("2.3 the map declares 54 files, 48 Markdown and 6 JSON",
        mapText.contains("54 arquivos") && mapText.contains("48 Markdown") && mapText.contains("6 JSON"))
check("2.4 the map declares the 8 / 16 / 19 / 6 / 5 distribution",
        mapText.contains("8 / 16 / 19 / 6 / 5"))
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
        check("3.2 the installed artifact carries the 54 procedure files: ${installedFiles.size()}",
                installedFiles.size() == 54)
        check("3.3 the installed entry is the new procedure",
                installedEntry.contains("Validar a entrada e autorizar"))
        check("3.4 the installed artifact carries the five categories",
                categories.every { String category -> entries.any { String e -> e.startsWith("llm-maven-flags-inference/${category}/") } })
    }
}

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
