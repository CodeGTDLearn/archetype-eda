def readme = new File("README.md")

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
def functionalKeys = canonical[4..16] + [auditSwitch]

def readmeText = readme.isFile() ? readme.getText("UTF-8") : ""
def title = "## Tipo 3 — Relatórios opcionais de diagnóstico da geração do archetype (appendice ao prompt inicial):"
def start = readmeText.indexOf(title)
def end = readmeText.indexOf('<a id="prompt-homologacao-manual-geracao-via-opencode-cenario-e-raiz-mais-filho"', start)
def section = (start >= 0 && end > start) ? readmeText.substring(start, end) : ""

check("1.1 the report section exists", !section.isEmpty())

// Parse group blocks: #### Grupo ... until the next #### or ** line.
def blocks = []
def current = null
section.readLines().each { String line ->
    if (line.startsWith("#### Grupo ")) {
        if (current != null) blocks << current
        current = [heading: line, lines: []]
    } else if (current != null) {
        if (line.startsWith("#### ") || line.startsWith("**")) {
            blocks << current
            current = null
        } else {
            current.lines << line
        }
    }
}
if (current != null) blocks << current

def keyLineOf = { Map block ->
    block.lines.find { it.startsWith("Chave:") || it.startsWith("Chaves:") }
}
def keysOfLine = { String line, String prefix ->
    if (line == null || !line.startsWith(prefix)) return []
    (line =~ /`([^`]+)`/).collect { it[1] }
}
def macroBlocks = blocks.findAll { String l = keyLineOf(it); l != null && l.startsWith("Chaves:") }
def functionalBlocks = blocks.findAll { String l = keyLineOf(it); l != null && l.startsWith("Chave:") }

check("2.1 the three aggregator macros are documented in the macro group",
        macroBlocks.size() == 1 &&
                keysOfLine(keyLineOf(macroBlocks[0]), "Chaves:") == macroNames)
check("2.2 the 13 subgroups and the audit group are documented as 14 functional groups",
        functionalBlocks.size() == 14 &&
                functionalBlocks.collect { keysOfLine(keyLineOf(it), "Chave:") }.every { it.size() == 1 } &&
                functionalBlocks.collect { keysOfLine(keyLineOf(it), "Chave:")[0] }.toSet() == functionalKeys.toSet())
def blockKeyList = blocks.collectMany { keysOfLine(keyLineOf(it), keyLineOf(it)?.startsWith("Chaves:") ? "Chaves:" : "Chave:") }
check("2.3 every one of the 17 keys appears in exactly one group block",
        blockKeyList.size() == 17 &&
                blockKeyList.toSet() == canonical.toSet() &&
                blockKeyList.toSet().size() == 17)

def labels = ["1. O que é:", "2. Onde é exibido:", "3. Para que serve:", "4. Como funciona:"]
def invalidTopics = []
def invalidBlocks = []
blocks.each { Map block ->
    def seen = []
    labels.each { String label ->
        def matching = block.lines.findAll { it.startsWith(label) }
        if (matching.size() != 1) {
            invalidBlocks << "${block.heading}: ${label} count=${matching.size()}"
            return
        }
        def text = matching[0].substring(label.length()).trim()
        seen << label
        if (text.isEmpty() || text.length() > 500) {
            invalidTopics << "${block.heading}: ${label} length=${text.length()}"
        }
        def sentences = text.split(/(?<=[.!?])\s+/).findAll { it.trim().length() > 0 }
        if (sentences.size() > 2) {
            invalidTopics << "${block.heading}: ${label} sentences=${sentences.size()}"
        }
    }
    if (seen != labels) invalidBlocks << "${block.heading}: order=${seen}"
}
check("3.1 every macro and functional group has exactly the four fixed numbered topics: ${invalidBlocks}",
        invalidBlocks.isEmpty())
check("3.2 every topic text is non-empty, short and at most two sentences: ${invalidTopics}",
        invalidTopics.isEmpty())

def tableStart = section.indexOf("| Chave | Grupo | Momento | O que exibe |")
def tablePart = tableStart >= 0 ? section.substring(tableStart) : ""
def tableLines = tablePart.readLines().drop(2).takeWhile { it.trim().startsWith("|") }
def tableKeys = tableLines.collect { line ->
    def cells = line.split("\\|", -1).collect { it.trim() }
    cells.size() > 1 ? cells[1].replace("`", "") : ""
}
check("4.1 the quick reference table contains the 17 keys",
        tableLines.size() == 17 &&
                tableKeys.toSet() == canonical.toSet() &&
                tableKeys.toSet().size() == 17)

def blockHeader = "RELATÓRIOS OPCIONAIS DE DIAGNÓSTICO E RESULTADO DA GERAÇÃO DO ARCHETYPE (ausente = false)"
def headerStart = section.indexOf(blockHeader)
def fenceStart = headerStart >= 0 ? section.lastIndexOf("```text", headerStart) : -1
def fenceEnd = headerStart >= 0 ? section.indexOf("```", headerStart) : -1
def blockText = (fenceStart >= 0 && fenceEnd > fenceStart) ? section.substring(fenceStart + 7, fenceEnd) : ""
def keyLines = blockText.readLines().findAll { it.trim() ==~ /^relatorio_[a-z0-9_]+:\s*(true|false)$/ }
def blockKeys = keyLines.collect { it.split(":", 2)[0].trim() }
check("4.2 the README block-model has the 17 keys in canonical order with false",
        keyLines.size() == 17 &&
                keyLines.every { it.trim().endsWith(": false") } &&
                blockKeys == canonical)

def opening = headerStart >= 0 ? section.substring(0, headerStart) : ""
check("5.1 the opening contains prompt inicial and ausente = false",
        opening.contains("prompt inicial") &&
                opening.contains("ausente = false") &&
                section.toLowerCase().contains("ausência de chave vale `false`"))
check("5.2 the section has no contradictory delivery-only phrase",
        !readmeText.toLowerCase().contains("depois da conclusão e entrega") &&
                !readmeText.toLowerCase().contains("depois da conclusao e entrega"))

def rules = [
        "Ligam: `true`, `on` ou `sim`",
        "Desligam: ausência, `false`, `off`, `nao`, vazio ou qualquer valor inválido",
        "última ocorrência",
        "sub-bloco explícito vence o macrogrupo",
        "auditoria é independente dos macrogrupos",
        "Nenhum switch vira flag Maven"
]
check("6.1 the reading rules cover on/off values, last occurrence, precedence, audit independence and no Maven flag",
        rules.every { section.contains(it) })

def scenarioMarkers = [
        "Cenário manual de validação",
        "Todos desligados",
        "Família pré-geração isolada",
        "Família verificação pós-geração isolada",
        "Família resultado da geração isolada",
        "Sub-bloco `false` vence macrogrupo `true`",
        "`relatorio_pre_geracao: true` e `relatorio_pre_geracao_propostas_de_flags_descartadas: false`",
        "Auditoria ligada",
        "Auditoria desligada",
        "Falha de compilação",
        "`domain-child`"
]
check("6.2 the manual scenario covers all switches off, each family, override, audit, failure and domain-child",
        scenarioMarkers.every { section.contains(it) })

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
