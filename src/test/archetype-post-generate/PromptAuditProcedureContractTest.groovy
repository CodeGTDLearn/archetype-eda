def instruction = new File("src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md")
def packagedEntry = new File("target/classes/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md")
def sourceEntry = new File("src/main/resources/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}

def text = instruction.isFile() ? instruction.getText("UTF-8") : ""
def auditSwitch = "relatorio_auditoria_da_trilha_dos_prompts_de_inferencia"
check("1.1 the instruction file exists and is not empty", instruction.isFile() && !text.trim().isEmpty())
check("1.2 the audit switch is declared and the old name is absent",
        text.contains(auditSwitch) && !text.contains("relatorio_etapas"))
check("1.3 the values that turn it on are documented",
        text.contains("`true`") && text.contains("`on`") && text.contains("`sim`"))
check("1.4 the default is off and off/invalid values are documented",
        text.contains("Padrão: desligado") &&
                text.contains("`false`") && text.contains("`off`") && text.contains("`nao`") &&
                text.toLowerCase().contains("inválido"))
check("1.5 the fixed record path is documented",
        text.contains("~/.eda-archetype/prompt-audit/last-run.txt"))
check("1.6 the seal output line is documented", text.contains("`SELO <seal>`"))
check("1.7 the incremental prompt line format is documented",
        text.contains("`prompt|order=<order>|path=<path>|seal=<seal>|status=lido|condition=`"))
check("1.8 truncation and absence of history are documented",
        text.contains("trunca") && text.toLowerCase().contains("histórico"))
check("1.9 the verifier invocation is documented",
        text.contains("`java PromptAuditVerifier.java --manifest <manifesto> --record <registro>`"))
check("1.10 the single table is documented", text.toLowerCase().contains("tabela única"))

def packagedText = packagedEntry.isFile() ? packagedEntry.getText("UTF-8") : ""
def sourceText = sourceEntry.isFile() ? sourceEntry.getText("UTF-8") : ""
check("1.11 the packaged entry carries the instruction block before the seal",
        packagedEntry.isFile() &&
                packagedText.contains("Instrução de auditoria dos selos") &&
                packagedText.lastIndexOf("Instrução de auditoria dos selos") < packagedText.lastIndexOf("<!-- EDA-PROMPT-SEAL:"))
check("1.12 the packaged entry ends with the seal line",
        packagedEntry.isFile() &&
                packagedEntry.readLines("UTF-8").last() ==~ /^<!-- EDA-PROMPT-SEAL: [0-9a-f]{8} -->$/)
check("1.13 the source entry keeps no block and no seal",
        sourceEntry.isFile() &&
                !sourceText.contains("Instrução de auditoria dos selos") &&
                !sourceText.contains("EDA-PROMPT-SEAL"))

check("2.1 the instruction documents DECISAO_NECESSARIA and the stop/continue question",
        text.contains("DECISAO_NECESSARIA") && text.contains("falta selo obrigatorio") &&
                text.contains("parar") && text.contains("continuar"))
check("2.2 the instruction documents the decision line format with choice, missing and optional note",
        text.contains("decision|choice=<parar|continuar>|missing=<caminho-ou-ordem>|note=") &&
                text.contains("`parar`") && text.contains("`continuar`"))
check("2.3 the instruction keeps NAO BATE and shows the decision in the table when continuing",
        text.contains("`NAO BATE`") && text.contains("tabela única") && text.contains("decisão"))

def sourceRoot = new File("src/main/resources/llm-maven-flags-inference")
def allSourceFiles = []
if (sourceRoot.isDirectory()) {
    sourceRoot.eachFileRecurse { File f -> if (f.isFile()) allSourceFiles << f }
}
def mapFile = new File(sourceRoot, "01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md")
def mapText = mapFile.isFile() ? mapFile.getText("UTF-8") : ""
check("3.1 the instruction declares the proof limit",
        text.contains("prova que cada prompt foi aberto até o fim e percorrido") &&
                text.contains("não prova que o modelo de linguagem pensou em cada regra"))
check("3.2 the instruction declares no history and only the last cycle record",
        text.toLowerCase().contains("não há histórico") && text.contains("registro do último ciclo"))
check("3.3 the instruction cites META-INF/archetype_prompt_audit/, the verifier, the post log flag and the audit switch",
        text.contains("META-INF/archetype_prompt_audit/") &&
                text.contains("java PromptAuditVerifier.java") &&
                text.contains("show_archetype_post_generate_log") &&
                text.contains(auditSwitch))
def forbiddenToolTerms = ["tool_use", "transcript", "session_id", ".opencode", ".claude", "password", "secret", "api_key"]
check("3.4 the instruction does not reference harness tool logs or secrets",
        forbiddenToolTerms.every { !text.toLowerCase().contains(it) })
check("3.5 the procedure source keeps 54 files (48 Markdown and 6 JSON)",
        allSourceFiles.size() == 54 &&
                allSourceFiles.count { it.name.endsWith(".md") } == 48 &&
                allSourceFiles.count { it.name.endsWith(".json") } == 6)
check("3.6 the procedure source has no seal and no audit block",
        allSourceFiles.every { File f ->
            def content = f.getText("UTF-8")
            !content.contains("EDA-PROMPT-SEAL") && !content.contains("Instrução de auditoria dos selos")
        })
check("3.7 the map keeps 43 documents and the 13-category distribution",
        mapText.contains("43 documentos") &&
                mapText.contains("2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5"))
check("3.8 the packaged entry ends with the seal line",
        packagedEntry.isFile() &&
                packagedEntry.readLines("UTF-8").last() ==~ /^<!-- EDA-PROMPT-SEAL: [0-9a-f]{8} -->$/)
check("3.9 the instruction declares OpenCode, Spec Kit and instruction+script without harness log dependency",
        text.contains("OpenCode") && text.contains("Spec Kit") &&
                text.contains("instrução e script") &&
                text.contains("sem depender de log de ferramenta do harness"))
check("4.1 the instruction requires sem_selo with seal=- for a mandatory or triggered item without seal",
        text.contains("Para arquivo obrigatório ou item acionado sem selo") &&
                text.contains("status=sem_selo") && text.contains("seal=-"))

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
