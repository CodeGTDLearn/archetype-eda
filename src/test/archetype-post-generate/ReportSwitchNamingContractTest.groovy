def readme = new File("README.md")
def catalog = new File("target/classes/META-INF/maven/archetype-metadata.xml")
def procedure = new File("src/main/resources/llm-maven-flags-inference")
def entry = new File(procedure, "01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md")
def instruction = new File("src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}

def canonical = [
        "relatorio_pre_geracao",
        "relatorio_verificacao_pos_geracao",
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
        "relatorio_resultado_da_geracao_detalhes_do_dominio_filho"
]
def macroNames = canonical[0..2]
def auditSwitch = canonical[3]
def subNames = canonical[4..16]
def oldNames = [
        "relatorio_pre_execucao", "relatorio_verificacao", "relatorio_final", "relatorio_etapas",
        "relatorio_pre_execucao_identidade", "relatorio_pre_execucao_destino",
        "relatorio_pre_execucao_proveniencia", "relatorio_pre_execucao_fontes_descartadas",
        "relatorio_verificacao_modulo", "relatorio_verificacao_package",
        "relatorio_verificacao_contrato", "relatorio_verificacao_compilacao",
        "relatorio_verificacao_dominio_filho",
        "relatorio_final_tokens", "relatorio_final_economia",
        "relatorio_final_resumo", "relatorio_final_dominio_filho"
]
def promptOwners = [
        "06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md",
        "06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md",
        "10-relato-do-contrato/01-relatar-proveniencia.md",
        "10-relato-do-contrato/02-relatar-fontes-descartadas.md",
        "11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md",
        "11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md",
        "11-execucao-e-relatorio-final/04-classificar-entregaveis.md",
        "11-execucao-e-relatorio-final/05-emitir-relatorio-final.md",
        "05-gerenciamento-de-modulos/04-verificar-sandbox.md",
        "04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md",
        "04-classificacao-e-identidade-do-contrato/02-resolver-nome-da-entidade.md",
        "07-atributos-e-tipos-do-contrato/01-extrair-atributos.md",
        "07-atributos-e-tipos-do-contrato/03-serializar-atributos.md",
        "07-atributos-e-tipos-do-contrato/04-resolver-tipos.md",
        "07-atributos-e-tipos-do-contrato/05-resolver-enums.md",
        "07-atributos-e-tipos-do-contrato/06-resolver-imports.md",
        "07-atributos-e-tipos-do-contrato/08-serializar-tipos-em-flags.md",
        "08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md"
]
def hasToken = { String text, String token ->
    (text =~ ("(?<![A-Za-z0-9_])" + java.util.regex.Pattern.quote(token) + "(?![A-Za-z0-9_])")).find()
}
def readFile = { File f -> f.isFile() ? f.getText("UTF-8") : "" }

def readmeText = readFile(readme)
def title = "## Tipo 3 — Relatórios opcionais de diagnóstico da geração do archetype (appendice ao prompt inicial):"
def sectionStart = readmeText.indexOf(title)
def sectionEnd = readmeText.indexOf('<a id="prompt-homologacao-manual-geracao-via-opencode-cenario-e-raiz-mais-filho"', sectionStart)
def section = (sectionStart >= 0 && sectionEnd > sectionStart) ? readmeText.substring(sectionStart, sectionEnd) : ""

check("1.1 the report section has the new title with the required concepts",
        sectionStart >= 0 &&
                title.contains("Tipo 3") && title.contains("opcionais") &&
                title.contains("diagnóstico") && title.contains("geração do archetype") &&
                title.contains("prompt inicial") &&
                section.contains("resultado da geração do archetype"))
check("1.2 the opening mentions the initial prompt and absent = false",
        section.contains("prompt inicial") &&
                section.contains("ausente = false") &&
                section.toLowerCase().contains("ausência de chave vale `false`"))
check("1.3 the README forbids the old delivery-only phrase",
        !readmeText.toLowerCase().contains("depois da conclusão e entrega") &&
                !readmeText.toLowerCase().contains("depois da conclusao e entrega"))

def blockHeader = "RELATÓRIOS OPCIONAIS DE DIAGNÓSTICO E RESULTADO DA GERAÇÃO DO ARCHETYPE (ausente = false)"
def headerStart = section.indexOf(blockHeader)
def fenceStart = headerStart >= 0 ? section.lastIndexOf("```text", headerStart) : -1
def fenceEnd = headerStart >= 0 ? section.indexOf("```", headerStart) : -1
def blockText = (fenceStart >= 0 && fenceEnd > fenceStart) ? section.substring(fenceStart + 7, fenceEnd) : ""
def keyLines = blockText.readLines().findAll { it.trim() ==~ /^relatorio_[a-z0-9_]+:\s*(true|false)$/ }
def blockKeys = keyLines.collect { it.split(":", 2)[0].trim() }
check("1.4 the README block has exactly 17 keys, all false, in canonical order",
        keyLines.size() == 17 &&
                keyLines.every { it.trim().endsWith(": false") } &&
                blockKeys == canonical)

check("2.1 the 17 names are lowercase snake_case without accents",
        canonical.size() == 17 &&
                canonical.every { it ==~ /^[a-z][a-z0-9_]*$/ } &&
                canonical.toSet().size() == 17)
check("2.2 the three aggregator macros are prefixes of their 4/5/4 sub-blocks",
        subNames.findAll { it.startsWith(macroNames[0] + "_") }.size() == 4 &&
                subNames.findAll { it.startsWith(macroNames[1] + "_") }.size() == 5 &&
                subNames.findAll { it.startsWith(macroNames[2] + "_") }.size() == 4 &&
                subNames.every { name -> macroNames.any { name.startsWith(it + "_") } })
check("2.3 the audit switch is independent and not under any aggregator",
        !macroNames.any { auditSwitch.startsWith(it + "_") } &&
                !subNames.contains(auditSwitch))

def tableHeader = "| Chave | Grupo | Momento | O que exibe |"
def tableStart = section.indexOf(tableHeader)
def tablePart = tableStart >= 0 ? section.substring(tableStart) : ""
def tableLines = tablePart.readLines().drop(2).takeWhile { it.trim().startsWith("|") }
def tableRows = tableLines.collect { line ->
    def cells = line.split("\\|", -1).collect { it.trim() }
    [key: cells.size() > 1 ? cells[1].replace("`", "") : "", cells: cells[1..-2]]
}
check("3.1 the quick reference table has the 17 keys with non-empty group, moment and content",
        tableRows.size() == 17 &&
                tableRows.collect { it.key }.toSet() == canonical.toSet() &&
                tableRows.collect { it.key }.toSet().size() == 17 &&
                tableRows.every { row -> row.cells.size() == 4 && row.cells.every { it.trim().length() > 0 } })

def entryText = readFile(entry)
def section6Start = entryText.indexOf("## 6. Switches dos relatórios opcionais do ciclo de geração")
def section6 = section6Start >= 0 ? entryText.substring(section6Start) : ""
def descriptionLines = section6.readLines().findAll { it ==~ /^- `relatorio_[a-z0-9_]+` — .+$/ }
def describedKeys = descriptionLines.collect { line ->
    def m = line =~ /^- `([^`]+)` — .+$/
    m.find() ? m.group(1) : ""
}
check("4.1 01/01 section 6 contains all 17 names with one description line per switch",
        section6Start >= 0 &&
                canonical.every { section6.contains("`" + it + "`") } &&
                descriptionLines.size() == 17 &&
                describedKeys == canonical)

check("5.1 the Maven catalog keeps 29 flags and no relatorio_* switch",
        catalog.isFile() &&
                (catalog.getText("UTF-8") =~ /<requiredProperty\s+key="([^"]+)"/).count == 29 &&
                !catalog.getText("UTF-8").contains('key="relatorio_'))

def oldLeaks = []
def scanOld = { String label, String text ->
    oldNames.each { old ->
        if (hasToken(text, old)) oldLeaks << "${label}: ${old}"
    }
}
scanOld("README.md", readmeText)
scanOld("01-validar-a-entrada.md", entryText)
scanOld("audit-instruction.md", readFile(instruction))
promptOwners.each { String rel ->
    String text = readFile(new File(procedure, rel))
    def lines = text.readLines().findAll { !(it.trim() == '**Entrega**: `relatorio_final`') }
    scanOld(rel, lines.join("\n"))
}
check("5.2 no old switch name remains in active docs or prompt owners: ${oldLeaks}", oldLeaks.isEmpty())

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
