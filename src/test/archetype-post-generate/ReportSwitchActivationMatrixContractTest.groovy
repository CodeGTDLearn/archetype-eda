def procedure = new File("src/main/resources/llm-maven-flags-inference")
def instruction = new File("src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md")
def packagedEntry = new File("target/classes/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md")
def readme = new File("README.md")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}
def read = { String rel ->
    def f = new File(procedure, rel)
    f.isFile() ? f.getText("UTF-8") : ""
}
def readFile = { File f -> f.isFile() ? f.getText("UTF-8") : "" }
def hasToken = { String text, String token ->
    (text =~ ("(?<![A-Za-z0-9_])" + java.util.regex.Pattern.quote(token) + "(?![A-Za-z0-9_])")).find()
}

def auditSwitch = "relatorio_auditoria_da_trilha_dos_prompts_de_inferencia"
def summarySwitch = "relatorio_resultado_da_geracao_resumo_geral_do_ciclo"
def detailsSwitch = "relatorio_resultado_da_geracao_detalhes_do_dominio_filho"
def verifyMacro = "relatorio_verificacao_pos_geracao"
def verifyChildSwitch = "relatorio_verificacao_pos_geracao_dominio_filho_no_projeto_pai"

def entryText = read("01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md")
def failHandler = read("11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md")
def verify = read("11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md")
def finalReport = read("11-execucao-e-relatorio-final/05-emitir-relatorio-final.md")
def classification = read("11-execucao-e-relatorio-final/04-classificar-entregaveis.md")
def sandbox = read("05-gerenciamento-de-modulos/04-verificar-sandbox.md")
def instructionText = readFile(instruction)
def readmeText = readFile(readme)

def matrix = [
        "relatorio_pre_geracao_coordenadas_do_modulo": [
                owner: "06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md",
                markers: ["application name", "package base resolvido", "`groupId`", "`artifactId`", "`package`", "pacote completo da entidade", "nome do jar"]
        ],
        "relatorio_pre_geracao_destino_absoluto_validado": [
                owner: "06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md",
                markers: ["destino absoluto ao operador", "antes de executar", "resultado da validação"]
        ],
        "relatorio_pre_geracao_proveniencia_das_flags_selecionadas": [
                owner: "10-relato-do-contrato/01-relatar-proveniencia.md",
                markers: ["valor final", "fonte", "notas", "**Resumo**"]
        ],
        "relatorio_pre_geracao_propostas_de_flags_descartadas": [
                owner: "10-relato-do-contrato/02-relatar-fontes-descartadas.md",
                markers: ["| flag | valor proposto |"]
        ],
        "relatorio_verificacao_pos_geracao_caminho_absoluto_e_pom_do_modulo": [
                owner: "11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md",
                markers: ["caminho absoluto do módulo gerado", "`pom.xml`"]
        ],
        "relatorio_verificacao_pos_geracao_package_da_entidade_gerada": [
                owner: "11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md",
                markers: ["resultado da validação do `package`"]
        ],
        "relatorio_verificacao_pos_geracao_copia_byte_a_byte_do_contrato": [
                owner: "11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md",
                markers: ["byte a byte", "src/test/resources/contracts/<dominio>/contract.json"]
        ],
        "relatorio_verificacao_pos_geracao_resultado_da_compilacao_maven": [
                owner: "11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md",
                markers: ["mvn clean compile", "caminho absoluto onde a compilação foi executada"]
        ],
        "relatorio_verificacao_pos_geracao_dominio_filho_no_projeto_pai": [
                owner: "11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md",
                markers: ["mvn -q test-compile", "contrato namespaced", "ApiStarter.java"]
        ],
        "relatorio_resultado_da_geracao_consumo_de_tokens_por_fase": [
                owner: "11-execucao-e-relatorio-final/05-emitir-relatorio-final.md",
                markers: ["| Etapa | Tokens de entrada | Tokens de saída | Total |", "**estimativa**"]
        ],
        "relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate": [
                owner: "11-execucao-e-relatorio-final/05-emitir-relatorio-final.md",
                markers: ["boilerplate", "valor absoluto", "percentual"]
        ],
        "relatorio_resultado_da_geracao_resumo_geral_do_ciclo": [
                owner: "11-execucao-e-relatorio-final/05-emitir-relatorio-final.md",
                markers: ["citação do use-case", "descartadas resumidas", "classificação do módulo"]
        ],
        "relatorio_resultado_da_geracao_detalhes_do_dominio_filho": [
                owner: "11-execucao-e-relatorio-final/05-emitir-relatorio-final.md",
                markers: ["alvos copiados", "sandbox removido", "lock e journal", "passos manuais"]
        ]
]

def missingCondition = []
def missingContent = []
matrix.each { String switchName, Map spec ->
    String text = read(spec.owner)
    if (!text.contains("somente quando o switch `" + switchName + "` estiver ligado")) {
        missingCondition << switchName
    }
    spec.markers.each { String marker ->
        if (!text.contains(marker)) missingContent << "${switchName}: ${marker}"
    }
}
check("1.1 all 13 sub-block owners carry the exact switch condition: ${missingCondition}", missingCondition.isEmpty())
check("1.2 all 13 sub-block owners preserve their main report content: ${missingContent}", missingContent.isEmpty())

check("2.1 verification, compilation, validation and check steps remain mandatory with switches off",
        verify.contains("A verificação do destino é obrigatória") &&
                verify.contains("A validação do `package` é obrigatória") &&
                verify.contains("A verificação do contrato copiado é obrigatória e executa mesmo com o switch desligado") &&
                verify.contains("A compilação é obrigatória e executa mesmo com o switch desligado") &&
                verify.contains("As verificações abaixo são obrigatórias com qualquer switch"))
check("2.2 classification, derivation and materialization remain mandatory with switches off",
        classification.contains("sempre calculada, independentemente dos switches de relatório") &&
                entryText.contains("Gates, resolução de opções, derivação, validação, materialização do contrato, geração, verificação e compilação continuam obrigatórios"))
check("2.3 failure in 11/03 always shows the command and the error",
        failHandler.contains("As falhas nunca são suprimidas pelos switches de relatório") &&
                failHandler.contains("exiba sempre o comando executado, a saída relevante e o diagnóstico detalhado") &&
                failHandler.contains("Reporte o comando executado") &&
                failHandler.contains("Reporte a saída relevante") &&
                failHandler.contains("`" + verifyMacro + "` ligado") &&
                failHandler.contains("`" + verifyMacro + "` desligado"))
check("2.4 the minimal success block depends on the result summary switch",
        entryText.contains("`" + summarySwitch + "` estiver desligado") &&
                finalReport.contains("`" + summarySwitch + "` estiver desligado") &&
                finalReport.contains("MÓDULO GERADO COM SUCESSO") &&
                entryText.contains("**Módulo gerado em:** <destino_validado>/<application name>") &&
                finalReport.contains("**Módulo gerado em:** <destino_validado>/<application name>") &&
                entryText.contains("**Compilação:** concluída com BUILD SUCCESS usando JDK <jdk_usado> (<distribuicao_jdk>)") &&
                finalReport.contains("**Compilação:** concluída com BUILD SUCCESS usando JDK <jdk_usado> (<distribuicao_jdk>)") &&
                entryText.contains("**IntelliJ IDEA:** projeto <application name> aberto") &&
                finalReport.contains("**IntelliJ IDEA:** projeto <application name> aberto") &&
                finalReport.contains("Em falha, o bloco não aparece"))

check("3.1 the audit instruction uses the new name, enables the post log flag and keeps the off flow",
        instructionText.contains(auditSwitch) &&
                !instructionText.contains("relatorio_etapas") &&
                instructionText.contains("-Dshow_archetype_post_generate_log=true") &&
                instructionText.contains("Padrão: desligado") &&
                instructionText.contains("sem auditoria") &&
                instructionText.contains("padrão `false`") &&
                instructionText.contains("o fluxo não muda"))
check("3.2 the audit switch is independent from the aggregator macrogroups",
        entryText.contains("`" + auditSwitch + "` permanece independente") &&
                entryText.contains("Auditoria independente: `" + auditSwitch + "`") &&
                readmeText.contains("a auditoria é independente dos macrogrupos") &&
                readmeText.contains("sem criar ou alterar `last-run.txt`"))
check("3.3 the packaged entry uses the new audit switch and not the old name",
        packagedEntry.isFile() &&
                packagedEntry.getText("UTF-8").contains(auditSwitch) &&
                !packagedEntry.getText("UTF-8").contains("relatorio_etapas"))
check("3.4 the README manual scenario uses the new audit switch and not the old name",
        readmeText.contains(auditSwitch) &&
                !hasToken(readmeText, "relatorio_etapas") &&
                readmeText.contains("Teste da auditoria da trilha dos prompts de inferência"))

check("4.1 domain-child verification and result blocks are conditioned on their own switches",
        verify.contains("somente quando o switch `" + verifyChildSwitch + "` estiver ligado") &&
                finalReport.contains("somente quando o switch `" + detailsSwitch + "` estiver ligado") &&
                sandbox.contains("`" + detailsSwitch + "`"))
check("4.2 domain-root keeps the verification and result child blocks empty",
        verify.contains("o bloco de verificação do domínio-filho fica vazio") &&
                finalReport.contains("No `domain-root`, o bloco do domínio-filho fica vazio") &&
                sandbox.contains("no `domain-root`, fica vazio"))
check("4.3 child blocks do not leak into the other family's owner",
        !hasToken(verify, detailsSwitch) &&
                !hasToken(finalReport, verifyChildSwitch) &&
                !hasToken(finalReport, verifyMacro))

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
