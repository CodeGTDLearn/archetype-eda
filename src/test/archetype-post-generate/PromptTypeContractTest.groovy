/**
 * PromptTypeContractTest - contract for the two prompt types in the README topic.
 *
 * Reads the "PROMPT PARA MANEJO DO AGENTE (OpenCode)" topic, separates the
 * Tipo 1 and Tipo 2 prompt blocks and checks numbering, option block, type 2
 * rules, veiled fragment, sum and final conference rules.
 */
def readme = new File("README.md")
def readmeText = readme.isFile() ? readme.getText("UTF-8") : ""

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}

// ---------------------------------------------------------------------------
// Shared helpers
// ---------------------------------------------------------------------------
def extractTopic = { String text ->
    def startMarker = '<a id="prompt-manejo-agente"'
    def endMarker = '<a id="flags-do-mvn-archetype-generate"'
    def start = text.indexOf(startMarker)
    def end = start < 0 ? -1 : text.indexOf(endMarker, start)
    return (start >= 0 && end > start) ? text.substring(start, end) : ""
}

def extractTextBlocks = { String text ->
    def blocks = []
    def current = null
    text.readLines().each { String line ->
        def trimmed = line.trim()
        if (current == null) {
            if (trimmed == "```text") { current = [] }
        } else if (trimmed == "```") {
            blocks << current.join("\n")
            current = null
        } else {
            current << line
        }
    }
    return blocks
}

def markerState = { String block ->
    def lines = block.readLines()
    [
            title: lines.any { it ==~ /^\s*1\.\s+TIPOS DE PROMPT\b.*$/ },
            selected11: lines.any { it ==~ /^\s*\[X\]\s*1\.1\b.*$/ },
            unselected12: lines.any { it ==~ /^\s*\[ \]\s*1\.2\b.*$/ },
            unselected11: lines.any { it ==~ /^\s*\[ \]\s*1\.1\b.*$/ },
            selected12: lines.any { it ==~ /^\s*\[X\]\s*1\.2\b.*$/ }
    ]
}

def selectBlock = { String text, boolean type1 ->
    extractTextBlocks(text).find { String block ->
        def m = markerState(block)
        type1 ? (m.title && m.selected11 && m.unselected12)
                : (m.title && m.unselected11 && m.selected12)
    } ?: ""
}

def type1Block = { String text -> selectBlock(text, true) }
def type2Block = { String text -> selectBlock(text, false) }

def extractNumberedItems = { String block ->
    def byNumber = [:]
    block.readLines().each { String line ->
        def matcher = line =~ /^(\d)\.\s+(.+)$/
        if (matcher.matches()) {
            int n = Integer.parseInt(matcher.group(1))
            if (!byNumber.containsKey(n)) { byNumber[n] = matcher.group(2).trim() }
        }
    }
    byNumber.keySet().sort().collect { [number: it, title: byNumber[it]] }
}

def optionFlags = [
        "enable_folder_src_test_java": ["Manter a pasta src/test/java"],
        "enable_binding_external_properties_tests": ["Manter os testes de binding"],
        "enable_binding_external_properties": ["Habilitar Externalização de Properties"],
        "enable_default_binding_external_properties": ["Binding default - simples"],
        "enable_binding_external_properties_validation": ["Validação jakarta"],
        "enable_list_binding_external_properties": ["Binding de lista"],
        "enable_map_binding_external_properties": ["Binding de mapa"],
        "binding_external_properties_mutability": ["Somente imutável", "Somente mutável"],
        "java_version": ["Usar Java 17 em vez de 21"],
        "config_file_format": ["Usar .yml em vez de .properties"],
        "enable_lombok_support": ["Adicionar Lombok"],
        "show_archetype_post_generate_log": ["Mostrar log do pós-processador"],
        "enable_git_support": ["Habilitar suporte a Git"],
        "git_repo_url": ["URL do remoto"],
        "git_repo_branch": ["Branch:"],
        "extra_pom_dependencies": ["Dependências extras"],
        "api_port": ["Porta da API"],
        "project_description": ["Descrição do projeto"]
]

def extractOptionBlock = { String block ->
    def lines = block.readLines()
    def start = lines.findIndexOf { it ==~ /^7\.\s+OPÇÕES DO ARCHETYPE\b.*$/ }
    def end = lines.findIndexOf { it ==~ /^8\.\s+PASTA DE DESTINO\b.*$/ }
    def section = (start >= 0 && end > start) ? lines[start..<end].join("\n") : ""
    def sectionLines = section.readLines()
    def optionLines = sectionLines.findAll { it.contains("(Default: ") }
    def missingFlags = optionFlags.findAll { String flag, List labels ->
        labels.any { String label -> !section.contains(label) }
    }.keySet()
    [text: section, lines: sectionLines, optionLines: optionLines,
     flags: optionFlags, missingFlags: missingFlags]
}

def hasDelimitedLiteral = { String text, String literal ->
    def pattern = "(?<![\\p{L}\\p{N}_])" + java.util.regex.Pattern.quote(literal) + "(?![\\p{L}\\p{N}_])"
    return (text =~ pattern).find()
}

// ---------------------------------------------------------------------------
// Fase 1 - item 1, renumbering and preserved option block
// ---------------------------------------------------------------------------
def topic = extractTopic(readmeText)
check("1.1 the README carries the prompt topic", !topic.isEmpty())
def tipo1 = type1Block(topic)
check("1.2 the tipo 1 block exists with 1.1 selected and 1.2 unselected", !tipo1.isEmpty())
def itemsTipo1 = extractNumberedItems(tipo1)
check("1.3 tipo 1 carries the sequence 0/1/2-9: ${itemsTipo1*.number}",
        itemsTipo1*.number == [0, 1, 2, 3, 4, 5, 6, 7, 8, 9])
def itemTitles = itemsTipo1.collectEntries { [(it.number): it.title] }
check("1.4 item 1 is TIPOS DE PROMPT", (itemTitles[1] ?: "").startsWith("TIPOS DE PROMPT"))
check("1.5 tipo 1 renumbers the titles 2-9",
        (itemTitles[2] ?: "").startsWith("TIPO DE MÓDULO") &&
                (itemTitles[3] ?: "").startsWith("APPLICATION NAME") &&
                (itemTitles[4] ?: "").startsWith("PACKAGE BASE") &&
                (itemTitles[5] ?: "").startsWith("USE-CASE") &&
                (itemTitles[6] ?: "").startsWith("CONTRATO JSON") &&
                (itemTitles[7] ?: "").startsWith("OPÇÕES DO ARCHETYPE") &&
                (itemTitles[8] ?: "").startsWith("PASTA DE DESTINO") &&
                (itemTitles[9] ?: "").startsWith("INSTRUÇÕES DE EXECUÇÃO"))
check("1.6 tipo 1 has the 1.1 and 1.2 labels",
        tipo1.contains("[X] 1.1") && tipo1.contains("[ ] 1.2") &&
                tipo1.toLowerCase().contains("transcritas") &&
                tipo1.toLowerCase().contains("perguntadas pelo agente"))
check("1.7 the option subitems are 7.1-7.5",
        ["7.1 TESTABILIDADE", "7.2 EXTERNALIZAÇÃO DE PROPERTIES", "7.3 BUILD E FORMATO",
         "7.4 GIT", "7.5 METADADOS"].every { tipo1.contains(it) })
check("1.8 the old option subitems 6.1-6.5 are gone",
        !["6.1 TESTABILIDADE", "6.2 EXTERNALIZAÇÃO DE PROPERTIES", "6.3 BUILD E FORMATO",
          "6.4 GIT", "6.5 METADADOS"].any { tipo1.contains(it) })
def optionBlock = extractOptionBlock(tipo1)
check("1.9 the option block exists in item 7", !optionBlock.text.isEmpty())
check("1.10 the option block keeps 19 option lines: ${optionBlock.optionLines.size()}",
        optionBlock.optionLines.size() == 19)
check("1.11 the option block covers the 18 flags: missing ${optionBlock.missingFlags}",
        optionBlock.flags.size() == 18 && optionBlock.missingFlags.isEmpty())
def introProse = topic.contains("```text") ? topic.substring(0, topic.indexOf("```text")) : topic
check("1.12 the topic introduction mentions both prompt types and item 7 OPÇÕES DO ARCHETYPE",
        introProse.contains("Tipo 1") && introProse.contains("Tipo 2") &&
                introProse.contains("1.1") && introProse.contains("1.2") &&
                introProse.contains("7. OPÇÕES DO ARCHETYPE"))
check("1.13 README numbering references outside the blocks point to the new numbering",
        ["seção `7. OPÇÕES DO ARCHETYPE`", "seção `8. PASTA DE DESTINO`",
         "item 7 do spec", "pelo item 7"].every { readmeText.contains(it) } &&
                ["seção `4. USE-CASE`", "seção `5. CONTRATO JSON`",
                 "seção `6. OPÇÕES DO ARCHETYPE`", "seção `7. PASTA DE DESTINO`",
                 "item 6 do spec", "pelo item 6"].every { !readmeText.contains(it) })

// ---------------------------------------------------------------------------
// Fase 2 - tipo 2 block, first fragment and list source
// ---------------------------------------------------------------------------
def tipo2 = type2Block(topic)
check("2.1 the tipo 2 block exists with 1.2 selected and 1.1 unselected", !tipo2.isEmpty())
def itemsTipo2 = extractNumberedItems(tipo2)
check("2.2 tipo 2 carries the sequence 0/1/2-6/8-9: ${itemsTipo2*.number}",
        itemsTipo2*.number == [0, 1, 2, 3, 4, 5, 6, 8, 9])
check("2.3 tipo 2 does not carry item 7", !itemsTipo2*.number.contains(7))
check("2.4 tipo 2 has no option line with (Default: ...)", !tipo2.contains("(Default: "))
check("2.5 tipo 2 is shorter than tipo 1 by lines: ${tipo2.readLines().size()} < ${tipo1.readLines().size()}",
        tipo2.readLines().size() < tipo1.readLines().size())
def tipo2WithoutValidItem6 = tipo2.replace("CONTRATO JSON (item 6)", "")
check("2.6 tipo 2 points to the canonical source in the JAR (section 9 of 02/06) without stale item 6 references",
        tipo2.contains("02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md") &&
                tipo2.contains("seção 9") &&
                tipo2.contains("OPÇÕES DO ARCHETYPE") &&
                tipo2.contains("item 7") && tipo2.toLowerCase().contains("tipo 1") &&
                !tipo2WithoutValidItem6.contains("item 6") &&
                !tipo2.toLowerCase().contains("item 6 atual"))
check("2.7 tipo 2 keeps the 1.1/1.2 labels",
        tipo2.contains("[ ] 1.1") && tipo2.contains("[X] 1.2"))

// ---------------------------------------------------------------------------
// Fase 3 - interactive collection rules
// ---------------------------------------------------------------------------
def tipo2Lower = tipo2.toLowerCase()
check("3.1 tipo 2 prioritizes the agent question tool and keeps chat text as fallback",
        (tipo2Lower.contains("sistema padrão de questões") || tipo2Lower.contains("ferramenta de questões")) &&
                tipo2Lower.contains("prioridade") && tipo2Lower.contains("fallback") &&
                tipo2Lower.contains("texto no chat"))
check("3.2 tipo 2 restricts answers and lists the free-text fields",
        tipo2Lower.contains("restrit") &&
                ["porta", "url", "branch", "descrição", "dependências"].every { tipo2Lower.contains(it) })
check("3.3 tipo 2 validates free text with objective criteria and repeats invalid answers",
        tipo2.contains("1 e 65535") && tipo2.toLowerCase().contains("http") &&
                tipo2.toLowerCase().contains("https") && tipo2Lower.contains("sem espaços") &&
                tipo2Lower.contains("não vazia") && tipo2.contains("groupId:artifactId:version[:scope]") &&
                tipo2Lower.contains("refaz a pergunta"))
check("3.4 tipo 2 applies the default value when there is no answer",
        tipo2Lower.contains("valor padrão") && (tipo2Lower.contains("não houver resposta") || tipo2Lower.contains("sem resposta")))
check("3.5 tipo 2 asks eligible options in block order, one question per option, without skipping eligible options",
        tipo2Lower.contains("ordem do bloco de opções") && tipo2Lower.contains("uma pergunta por opção") &&
                tipo2Lower.contains("sem pular opções") && tipo2Lower.contains("todas as opções") &&
                tipo2Lower.contains("elegíveis"))
check("3.6 tipo 2 states the same sequence of answers produces the same questions and second fragment",
        tipo2Lower.contains("mesma sequência de respostas") && tipo2Lower.contains("segundo fragmento"))
check("3.7 tipo 2 requires conditional waves of grouped calls with horizontal tabs, Confirm and grouped text fallback",
        tipo2Lower.contains("ondas") &&
                tipo2Lower.contains("chamada agrupada") &&
                tipo2Lower.contains("em uma única chamada") &&
                tipo2Lower.contains("aba horizontal por pergunta") &&
                tipo2Lower.contains("aba final confirm") &&
                hasDelimitedLiteral(tipo2, "Tab/Shift+Tab") &&
                hasDelimitedLiteral(tipo2, "Confirm") &&
                tipo2Lower.contains("proibido fazer uma chamada por pergunta") &&
                tipo2Lower.contains("chamadas separadas") &&
                tipo2Lower.contains("não aceitar várias perguntas em uma chamada") &&
                tipo2Lower.contains("apenas as perguntas elegíveis") &&
                tipo2Lower.contains("não pergunte uma por mensagem") &&
                tipo2Lower.contains("aguarde a resposta completa") &&
                tipo2Lower.contains("nova chamada única") &&
                tipo2Lower.contains("nova chamada agrupada com abas"))
check("3.8 tipo 2 requires the execution-agent preflight with exact question, literal options and switch guidance",
        tipo2Lower.contains("agente de execução") &&
                hasDelimitedLiteral(tipo2, "build") &&
                tipo2.contains("header Agente") &&
                tipo2.contains('"Você precisa mudar para agente de execução. Posso mudar?"') &&
                hasDelimitedLiteral(tipo2, "Sim") &&
                hasDelimitedLiteral(tipo2, "Não") &&
                tipo2.contains("opções literais Sim e Não") &&
                hasDelimitedLiteral(tipo2, "Shift+Tab") &&
                tipo2.contains("<leader>a") &&
                tipo2Lower.contains("não troca o próprio perfil sozinho") &&
                tipo2Lower.contains("aguarde uma nova mensagem") &&
                tipo2Lower.contains("encerre sem executar o fluxo") &&
                tipo2Lower.contains("se já estiver no agente de execução") &&
                tipo2Lower.contains("não faça essa pergunta") &&
                tipo2Lower.contains("mesmo preflight em texto no chat") &&
                tipo2Lower.contains("separada das chamadas das opções"))
check("3.9 tipo 2 defines plain-text question styling within tool fields without emoji and without contaminating the veiled fragment",
        tipo2Lower.contains("texto simples") &&
                ["header", "question", "options[].label", "options[].description"].every { tipo2.contains(it) } &&
                tipo2Lower.contains("no máximo 30 caracteres") &&
                tipo2Lower.contains("recomendado até 12") &&
                tipo2Lower.contains("não é possível controlar") &&
                tipo2.contains("Markdown") && tipo2.contains("HTML") && tipo2.contains("ANSI") &&
                tipo2Lower.contains("numeração manual") &&
                tipo2.contains("Type your own answer") &&
                tipo2Lower.contains("nem opção manual de resposta livre") &&
                tipo2.contains("(padrão: <valor>)") &&
                tipo2Lower.contains("valor: mutable") &&
                tipo2Lower.contains("mantém: none - sem filtro") &&
                tipo2.contains("Exclusivo com 7.2.4 Imutável") &&
                tipo2.contains("Exclusivo com 7.2.5 Mutável") &&
                tipo2Lower.contains("não use multiple: true nas perguntas exclusivas") &&
                tipo2Lower.contains("não pode contaminar o segundo fragmento velado") &&
                tipo2Lower.contains("sem emojis ou símbolos extras") &&
                tipo2Lower.contains("não use emoji nas perguntas") &&
                tipo2Lower.contains("sem emoji, como") &&
                !tipo2Lower.contains("<emoji do grupo>") &&
                !["🧪", "🧩", "🛠️", "🌿", "📝", "✅", "⬜"].any { tipo2.contains(it) })
check("3.10 tipo 2 filters conditional questions through A5 and omits ineligible children with default values",
        tipo2.contains("13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md") &&
                tipo2Lower.contains("grafo a5") &&
                tipo2Lower.contains("pai esteja desligado") &&
                tipo2Lower.contains("condição de conjunto") &&
                tipo2Lower.contains("filhos elegíveis") &&
                tipo2Lower.contains("opções não elegíveis não são perguntadas") &&
                tipo2Lower.contains("valor padrão") &&
                tipo2Lower.contains("em ondas"))

// ---------------------------------------------------------------------------
// Fase 4 - second veiled fragment and sum
// ---------------------------------------------------------------------------
check("4.1 tipo 2 describes the second fragment in the item 7 format of Tipo 1",
        tipo2Lower.contains("formato do item 7") && tipo2Lower.contains("7.1") &&
                tipo2Lower.contains("7.5") && tipo2Lower.contains("rótulos") &&
                tipo2.contains("[X]") && tipo2Lower.contains("valores padrão"))
check("4.2 tipo 2 states the second fragment is filled with answers and defaults",
        tipo2Lower.contains("preenchido com as respostas") && tipo2Lower.contains("valores padrão"))
check("4.3 tipo 2 inserts the second fragment between item 6 and item 8 in the item 7 position",
        tipo2Lower.contains("posição do item 7") &&
                tipo2Lower.contains("contrato json (item 6)") &&
                tipo2Lower.contains("pasta de destino (item 8)"))
check("4.4 tipo 2 states the second fragment is textually equivalent to the Tipo 1 option block",
        tipo2Lower.contains("textualmente equivalente"))
check("4.5 tipo 2 keeps the second fragment veiled with no automatic display",
        tipo2Lower.contains("velado") &&
                (tipo2Lower.contains("não o exiba automaticamente") || tipo2Lower.contains("sem exibição automática")))
check("4.6 tipo 2 states the sum of the two fragments is provided to pre-processing",
        tipo2Lower.contains("soma") && tipo2Lower.contains("pré-processamento"))

// ---------------------------------------------------------------------------
// Fase 5 - final conference, pending options and visualization offer
// ---------------------------------------------------------------------------
check("5.1 tipo 2 requires the final conference before assembling the second fragment",
        tipo2Lower.contains("antes de montar o segundo fragmento") &&
                tipo2Lower.contains("conferência final de todas as opções") &&
                tipo2Lower.contains("perguntadas e respondidas"))
check("5.2 tipo 2 asks pending options and applies the default before assembling",
        tipo2Lower.contains("pendente") && tipo2Lower.contains("se continuar sem resposta") &&
                tipo2Lower.contains("valor padrão antes de montar"))
check("5.3 tipo 2 offers a single question after the final conference and displays only on yes",
        tipo2Lower.contains("pergunta única") && tipo2Lower.contains("após a conferência final") &&
                tipo2Lower.contains("ver o fragmento velado") &&
                (tipo2Lower.contains("somente se a resposta for sim") || tipo2Lower.contains("somente com sim")) &&
                tipo2Lower.contains("uma única vez por ciclo"))
check("5.4 the two prompt types cover the complete contract",
        !tipo1.isEmpty() && !tipo2.isEmpty() &&
                tipo1.contains("1.1") && tipo1.contains("1.2") &&
                tipo2.contains("06-resolver-as-opcoes-de-flags.md") && tipo2Lower.contains("tipo 1") &&
                tipo2Lower.contains("conferência final") && tipo2Lower.contains("pergunta única"))

// ---------------------------------------------------------------------------
// Fase 6 - canonical list source in the JAR and textual equivalence
// ---------------------------------------------------------------------------
def canonicalOptionPath = "src/main/resources/llm-maven-flags-inference/" +
        "02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md"
def canonicalFile = new File(canonicalOptionPath)
check("6.1 the canonical option source exists in the JAR resources", canonicalFile.isFile())
def canonicalDoc = canonicalFile.isFile() ? canonicalFile.getText("UTF-8") : ""
def canonicalSectionStart = canonicalDoc.indexOf("## 9.")
check("6.2 the 02/06 entry carries the canonical source section 9", canonicalSectionStart >= 0)
def canonicalSection = canonicalSectionStart >= 0 ? canonicalDoc.substring(canonicalSectionStart) : ""
def canonicalBlocks = extractTextBlocks(canonicalSection)
def canonicalBlock = canonicalBlocks ? canonicalBlocks[0] : ""
def normalizedTipo1Options = optionBlock.text.replace("[X]", "[ ]").trim()
def normalizedCanonical = canonicalBlock.trim()
check("6.3 the canonical block is textually equivalent to the Tipo 1 option block",
        !normalizedCanonical.isEmpty() && normalizedCanonical == normalizedTipo1Options)
check("6.4 the canonical block keeps the 19 option lines",
        canonicalBlock.readLines().count { it.contains("(Default: ") } == 19)
def tablePart = canonicalSectionStart >= 0 ? canonicalDoc.substring(0, canonicalSectionStart) : ""
def missingTableLabels = optionFlags.findAll { String flag, List labels ->
    labels.any { String label -> !tablePart.contains(label) }
}.keySet()
check("6.5 the 02/06 table labels match the Tipo 1 option labels: missing ${missingTableLabels}",
        tablePart.contains("OPÇÕES") && missingTableLabels.isEmpty())
check("6.6 the 02/06 table defaults match the Tipo 1 default labels",
        ["none - sem filtro", "1 - .properties", "false - nenhuma", "\"This is my Archetype\""]
                .every { tablePart.contains(it) })
check("6.7 the 02/06 entry drops the old 6.1/6.2 header references",
        !canonicalDoc.contains("`6.1`") && !canonicalDoc.contains("`6.2`") &&
                canonicalDoc.contains("`7.1`, `7.2`"))
check("6.8 tipo 2 scopes the do-not-transcribe rule to the short prompt, not the veiled fragment",
        tipo2Lower.contains("não transcreva a lista no prompt curto") &&
                tipo2Lower.contains("não se aplica ao segundo fragmento"))
check("6.9 the 02/06 section 9 replaces the sequential wording with conditional A5 waves and tabs",
        !canonicalDoc.contains("Pergunte uma opção por vez") &&
                !canonicalSection.toLowerCase().contains("envie todas as perguntas em uma única chamada") &&
                canonicalSection.contains("05-grafo-de-dependencias-das-flags.md") &&
                canonicalSection.toLowerCase().contains("ondas") &&
                canonicalSection.toLowerCase().contains("chamadas agrupadas") &&
                canonicalSection.toLowerCase().contains("uma pergunta por opção") &&
                canonicalSection.toLowerCase().contains("sem pular opções elegíveis") &&
                canonicalSection.toLowerCase().contains("abas horizontais") &&
                canonicalSection.toLowerCase().contains("voltar antes de confirmar") &&
                canonicalSection.toLowerCase().contains("pai esteja desligado") &&
                canonicalSection.toLowerCase().contains("valor padrão"))

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
