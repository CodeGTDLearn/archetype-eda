def procedure = new File("src/main/resources/llm-maven-flags-inference")
def catalog = new File("target/classes/META-INF/maven/archetype-metadata.xml")
def entry = new File(procedure, "01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md")

int failures = 0
def check = { String name, boolean cond ->
    if (cond) { println "PASS: ${name}" } else { println "FAIL: ${name}"; failures++ }
}

def read = { String relative ->
    def f = new File(procedure, relative)
    f.isFile() ? f.getText("UTF-8") : ""
}

def entryText = entry.isFile() ? entry.getText("UTF-8") : ""
def catalogText = catalog.isFile() ? catalog.getText("UTF-8") : ""

def macroNames = [
        "relatorio_pre_geracao",
        "relatorio_verificacao_pos_geracao",
        "relatorio_resultado_da_geracao"
]
def auditSwitch = "relatorio_auditoria_da_trilha_dos_prompts_de_inferencia"
def preSubNames = [
        "relatorio_pre_geracao_coordenadas_do_modulo",
        "relatorio_pre_geracao_destino_absoluto_validado",
        "relatorio_pre_geracao_proveniencia_das_flags_selecionadas",
        "relatorio_pre_geracao_propostas_de_flags_descartadas"
]
def verifySubNames = [
        "relatorio_verificacao_pos_geracao_caminho_absoluto_e_pom_do_modulo",
        "relatorio_verificacao_pos_geracao_package_da_entidade_gerada",
        "relatorio_verificacao_pos_geracao_copia_byte_a_byte_do_contrato",
        "relatorio_verificacao_pos_geracao_resultado_da_compilacao_maven",
        "relatorio_verificacao_pos_geracao_dominio_filho_no_projeto_pai"
]
def resultSubNames = [
        "relatorio_resultado_da_geracao_consumo_de_tokens_por_fase",
        "relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate",
        "relatorio_resultado_da_geracao_resumo_geral_do_ciclo",
        "relatorio_resultado_da_geracao_detalhes_do_dominio_filho"
]
def summarySwitch = "relatorio_resultado_da_geracao_resumo_geral_do_ciclo"
def subNames = preSubNames + verifySubNames + resultSubNames
def switchNames = macroNames + [auditSwitch] + subNames
def hasToken = { String text, String token ->
    (text =~ ("(?<![A-Za-z0-9_])" + java.util.regex.Pattern.quote(token) + "(?![A-Za-z0-9_])")).find()
}

// ---------------------------------------------------------------------------
// 1. Catalog, reading rules and minimal confirmation block
// ---------------------------------------------------------------------------
def catalogFlags = []
(catalogText =~ /<requiredProperty\s+key="([^"]+)"/).each { catalogFlags << it[1] }
check("1.1 the built catalog exists with 29 flags", catalog.isFile() && catalogFlags.size() == 29)
check("1.2 no relatorio_* switch enters the Maven catalog",
        !catalogFlags.any { it.startsWith("relatorio_") })

check("1.3 01/01 carries the switches section with all 17 switch names",
        entryText.contains("## 6. Switches dos relatórios opcionais do ciclo de geração") &&
                switchNames.every { entryText.contains("`" + it + "`") })
check("1.4 the switches section documents on/off values and the last occurrence rule",
        entryText.contains("`true`, `on` ou `sim`") &&
                entryText.contains("ausência, `false`, `off`, `nao`, vazio ou qualquer valor inválido") &&
                entryText.contains("prevalece a última ocorrência") &&
                entryText.contains("ausência também vale `false`"))
check("1.5 the switches section documents macro/sub-block precedence and audit independence",
        entryText.contains("Cada macrogrupo é o default dos seus sub-blocos") &&
                entryText.contains("sub-bloco declarado explicitamente vence o macrogrupo") &&
                entryText.contains("Não há propagação entre famílias") &&
                entryText.contains("`" + auditSwitch + "` permanece independente"))
check("1.6 the switches section is display-only and never a Maven flag",
        entryText.contains("Os switches controlam somente a exibição") &&
                entryText.contains("Nenhum switch é flag do catálogo Maven, vira `-D` ou entra no catálogo do archetype") &&
                entryText.contains("Gates, resolução de opções, derivação, validação, materialização do contrato, geração, verificação e compilação continuam obrigatórios"))
check("1.7 the switches section lists the messages never suppressed",
        entryText.contains("Nunca são suprimidos pelos switches") &&
                entryText.contains("`STOP-*`") &&
                entryText.contains("correções de gate") &&
                entryText.contains("`STOP-CONF-01`") &&
                entryText.contains("`STOP-CONF-02`") &&
                entryText.contains("opções inválidas") &&
                entryText.contains("falhas de geração, verificação ou compilação") &&
                entryText.contains("chaves com aparência de segredo") &&
                entryText.contains("execução real das etapas"))
check("1.8 01/01 defines the minimal highlighted confirmation block with the result summary switch",
        entryText.contains("MÓDULO GERADO COM SUCESSO") &&
                entryText.contains("**Entidade:**") &&
                entryText.contains("**Pacote:**") &&
                entryText.contains("**Aplicação:**") &&
                entryText.contains("**Destino:** <destino_validado>") &&
                entryText.contains("**Módulo gerado em:** <destino_validado>/<application name>") &&
                entryText.contains("**Compilação:** concluída com BUILD SUCCESS usando JDK <jdk_usado> (<distribuicao_jdk>)") &&
                entryText.contains("pois o Maven padrão usa JDK <jdk_padrao_maven> e o projeto foi gerado com Java <java_version>") &&
                entryText.contains("**IntelliJ IDEA:** projeto <application name> aberto") &&
                entryText.indexOf("**Destino:**") < entryText.indexOf("**Módulo gerado em:**") &&
                entryText.indexOf("**Módulo gerado em:**") < entryText.indexOf("**Compilação:**") &&
                entryText.indexOf("**Compilação:**") < entryText.indexOf("**IntelliJ IDEA:**") &&
                entryText.contains("`destino_validado` da marcação `PASTA DE DESTINO`") &&
                entryText.contains("`" + summarySwitch + "` estiver desligado") &&
                entryText.contains("bloco não é repetido") &&
                entryText.contains("Em falha, o bloco não aparece"))
check("1.9 01/01 keeps no audit/seal phrase, no user path and no secret pattern",
        !entryText.contains("Instrução de auditoria dos selos") &&
                !entryText.contains("EDA-PROMPT-SEAL") &&
                !entryText.contains("C:\\Users\\") &&
                !entryText.contains("/Users/") &&
                !entryText.contains("/home/") &&
                !entryText.contains("jbr-21.0.11") &&
                !(entryText =~ /(?i)(password|passwd|secret|token|api[_-]?key)\s*[:=]/))

def readme = new File("README.md")
def readmeText = readme.isFile() ? readme.getText("UTF-8") : ""
check("1.10 the README documents the RELATÓRIOS OPCIONAIS block with all switches and default false",
        readmeText.contains("RELATÓRIOS OPCIONAIS DE DIAGNÓSTICO E RESULTADO DA GERAÇÃO DO ARCHETYPE (ausente = false)") &&
                switchNames.every { readmeText.contains(it + ": false") } &&
                readmeText.contains("bloco destacado de confirmação mínima") &&
                readmeText.contains("**Módulo gerado em:** <destino_validado>/<application name>") &&
                readmeText.contains("**Compilação:** concluída com BUILD SUCCESS usando JDK <jdk_usado>") &&
                readmeText.contains("**IntelliJ IDEA:** projeto <application name> aberto") &&
                readmeText.contains("`destino_validado` da `PASTA DE DESTINO`"))

// ---------------------------------------------------------------------------
// 2. Pre-generation family, ownership and conditional warnings
// ---------------------------------------------------------------------------
def appName = read("06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md")
def dest = read("06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md")
def provenance = read("10-relato-do-contrato/01-relatar-proveniencia.md")
def discarded = read("10-relato-do-contrato/02-relatar-fontes-descartadas.md")

check("2.1 identity block is conditioned on the coordinates switch and keeps the seven fields",
        appName.contains("somente quando o switch `" + preSubNames[0] + "` estiver ligado") &&
                ["application name", "package base resolvido", "`groupId`", "`artifactId`",
                 "`package`", "pacote completo da entidade", "nome do jar"].every { appName.contains(it) })
check("2.2 destination block is conditioned on the destination switch with unconditional STOP-CONF",
        dest.contains("somente quando o switch `" + preSubNames[1] + "` estiver ligado") &&
                dest.contains("antes de executar") &&
                dest.contains("Independentemente do switch") &&
                dest.contains("STOP-CONF-01") && dest.contains("STOP-CONF-02"))
check("2.3 provenance block is conditioned and its final summary belongs to the result summary switch",
        provenance.contains("somente quando o switch `" + preSubNames[2] + "` estiver ligado") &&
                provenance.contains("`" + summarySwitch + "`") &&
                provenance.contains("11/05") &&
                !provenance.contains("novamente no relatório final") &&
                !provenance.contains("Repita o resumo no relatório final") &&
                provenance.contains("contract_nested_type_definitions") &&
                provenance.contains("Não omita") &&
                provenance.contains("não é flag"))
check("2.4 discarded block is conditioned and its final summary belongs to the result summary switch",
        discarded.contains("somente quando o switch `" + preSubNames[3] + "` estiver ligado") &&
                discarded.contains("`" + summarySwitch + "`") &&
                discarded.contains("11/05") &&
                !discarded.contains("volta resumida no relatório final") &&
                discarded.contains("perdeu para o valor do contrato"))
check("2.5 warning owners point their warnings to the provenance/discarded blocks",
        read("04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md")
                .contains("`" + preSubNames[3] + "`") &&
                read("04-classificacao-e-identidade-do-contrato/02-resolver-nome-da-entidade.md")
                        .contains("`" + preSubNames[2] + "`") &&
                read("04-classificacao-e-identidade-do-contrato/02-resolver-nome-da-entidade.md")
                        .contains("`MyEntity`") &&
                read("08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md")
                        .contains("`" + preSubNames[2] + "`") &&
                read("08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md")
                        .contains("Com o switch desligado") &&
                ["07-atributos-e-tipos-do-contrato/01-extrair-atributos.md",
                 "07-atributos-e-tipos-do-contrato/03-serializar-atributos.md",
                 "07-atributos-e-tipos-do-contrato/04-resolver-tipos.md",
                 "07-atributos-e-tipos-do-contrato/05-resolver-enums.md",
                 "07-atributos-e-tipos-do-contrato/06-resolver-imports.md",
                 "07-atributos-e-tipos-do-contrato/08-serializar-tipos-em-flags.md"]
                        .every { read(it).contains("`" + preSubNames[2] + "`") })
check("2.6 pre-generation owners keep single ownership and no leaked final repetition",
        provenance.indexOf("O resumo de proveniência no relatório final pertence a `11/05` §3") >= 0 &&
                discarded.indexOf("O resumo de descartadas no relatório final pertence a `11/05` §3") >= 0 &&
                hasToken(appName, preSubNames[0]) &&
                hasToken(dest, preSubNames[1]))

// ---------------------------------------------------------------------------
// 3. Verification family, failures and no leakage
// ---------------------------------------------------------------------------
def verify = read("11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md")
def failHandler = read("11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md")

check("3.1 verification module/package are conditioned while checks stay mandatory",
        verify.contains("somente quando o switch `" + verifySubNames[0] + "` estiver ligado") &&
                verify.contains("somente quando o switch `" + verifySubNames[1] + "` estiver ligado") &&
                verify.contains("A verificação do destino é obrigatória") &&
                verify.contains("A validação do `package` é obrigatória") &&
                verify.contains("Confirme que o módulo gerado está em") &&
                verify.contains("Leia a primeira linha") &&
                verify.contains("não edite o arquivo"))
check("3.2 verification contract/compilation are conditioned while checks stay mandatory",
        verify.contains("somente quando o switch `" + verifySubNames[2] + "` estiver ligado") &&
                verify.contains("somente quando o switch `" + verifySubNames[3] + "` estiver ligado") &&
                verify.contains("A verificação do contrato copiado é obrigatória e executa mesmo com o switch desligado") &&
                verify.contains("A compilação é obrigatória e executa mesmo com o switch desligado") &&
                verify.contains("mvn clean compile") &&
                verify.contains("Warning de `parent.relativePath`") &&
                verify.contains("byte a byte igual ao contrato materializado"))
check("3.3 domain-child verification is conditioned and keeps the parent checks",
        verify.contains("somente quando o switch `" + verifySubNames[4] + "` estiver ligado") &&
                verify.contains("As verificações abaixo são obrigatórias com qualquer switch") &&
                verify.contains("mvn -q test-compile") &&
                verify.contains("ApiStarter.java") &&
                verify.contains("contrato namespaced"))
check("3.4 failure handling keeps command/output/diagnostic always visible",
        failHandler.contains("As falhas nunca são suprimidas pelos switches de relatório") &&
                failHandler.contains("Com o switch `" + macroNames[1] + "` ligado, o diagnóstico detalhado entra no bloco de verificação") &&
                failHandler.contains("Com o switch `" + macroNames[1] + "` desligado, o diagnóstico detalhado permanece como mensagem de erro ou parada obrigatória") &&
                failHandler.contains("Reporte o comando executado") &&
                failHandler.contains("Reporte a saída relevante"))
check("3.5 verification family keeps single ownership and no sub-block leaks",
        verifySubNames.every { verify.contains(it) } &&
                verify.contains("Em falha, o comando, a saída relevante e o diagnóstico de `11/03` são sempre exibidos, independentemente do switch") &&
                failHandler.contains("Reporte o comando antigo e o novo, independentemente dos switches"))

// ---------------------------------------------------------------------------
// 4. Final report, classification, sandbox and minimal confirmation
// ---------------------------------------------------------------------------
def finalReport = read("11-execucao-e-relatorio-final/05-emitir-relatorio-final.md")
def classification = read("11-execucao-e-relatorio-final/04-classificar-entregaveis.md")
def sandbox = read("05-gerenciamento-de-modulos/04-verificar-sandbox.md")

check("4.1 final tokens/economy are conditioned and keep their contents",
        finalReport.contains("somente quando o switch `" + resultSubNames[0] + "` estiver ligado") &&
                finalReport.contains("somente quando o switch `" + resultSubNames[1] + "` estiver ligado") &&
                finalReport.contains("| Etapa | Tokens de entrada | Tokens de saída | Total |") &&
                finalReport.contains("**estimativa**") &&
                finalReport.contains("Liste os arquivos gerados") &&
                finalReport.contains("boilerplate") &&
                finalReport.contains("valor absoluto") &&
                finalReport.contains("percentual"))
check("4.2 final summary is conditioned and carries the case citation and discarded summary",
        finalReport.contains("somente quando o switch `" + summarySwitch + "` estiver ligado") &&
                finalReport.contains("citação do use-case") &&
                finalReport.contains("descartadas resumidas") &&
                finalReport.contains("destino de geração: caminho absoluto do módulo gerado") &&
                finalReport.contains("As saídas obrigatórias são executadas e exibidas conforme os switches") &&
                finalReport.contains("conferência interna do agente e não gera bloco próprio"))
check("4.3 classification is always calculated and published only in the result summary switch",
        classification.contains("sempre calculada, independentemente dos switches de relatório") &&
                classification.contains("somente em `" + summarySwitch + "`") &&
                classification.contains("sob o switch `" + summarySwitch + "`") &&
                finalReport.contains("classificação do módulo"))
check("4.4 domain-child report is conditioned and sandbox stays only in that block",
        finalReport.contains("somente quando o switch `" + resultSubNames[3] + "` estiver ligado") &&
                finalReport.contains("alvos copiados") &&
                finalReport.contains("número de arquivos copiados") &&
                finalReport.contains("contrato namespaced") &&
                finalReport.contains("sandbox removido") &&
                finalReport.contains("lock e journal") &&
                finalReport.contains("passos manuais") &&
                finalReport.contains("No `domain-root`, o bloco do domínio-filho fica vazio") &&
                sandbox.contains("`" + resultSubNames[3] + "`") &&
                sandbox.contains("no `domain-root`, fica vazio"))
check("4.5 minimal highlighted confirmation block is defined with fixed fields and spec destination",
        finalReport.contains("bloco destacado de confirmação mínima") &&
                finalReport.contains("MÓDULO GERADO COM SUCESSO") &&
                finalReport.contains("**Entidade:**") &&
                finalReport.contains("**Pacote:**") &&
                finalReport.contains("**Aplicação:**") &&
                finalReport.contains("**Destino:** <destino_validado>") &&
                finalReport.contains("**Módulo gerado em:** <destino_validado>/<application name>") &&
                finalReport.contains("**Compilação:** concluída com BUILD SUCCESS usando JDK <jdk_usado> (<distribuicao_jdk>)") &&
                finalReport.contains("pois o Maven padrão usa JDK <jdk_padrao_maven> e o projeto foi gerado com Java <java_version>") &&
                finalReport.contains("**IntelliJ IDEA:** projeto <application name> aberto") &&
                finalReport.indexOf("**Destino:**") < finalReport.indexOf("**Módulo gerado em:**") &&
                finalReport.indexOf("**Módulo gerado em:**") < finalReport.indexOf("**Compilação:**") &&
                finalReport.indexOf("**Compilação:**") < finalReport.indexOf("**IntelliJ IDEA:**") &&
                finalReport.contains("`destino_validado` da marcação `PASTA DE DESTINO`") &&
                finalReport.contains("o bloco não é repetido") &&
                finalReport.contains("Em falha, o bloco não aparece") &&
                !finalReport.contains("C:\\Users\\") &&
                !finalReport.contains("/Users/") &&
                !finalReport.contains("/home/") &&
                !finalReport.contains("jbr-21.0.11") &&
                !(finalReport =~ /(?i)(password|passwd|secret|token|api[_-]?key)\s*[:=]/))
check("4.6 final family keeps composition, single ownership and no leaked summary",
        resultSubNames.every { finalReport.contains(it) } &&
                finalReport.contains("quando o switch `" + summarySwitch + "` estiver desligado, exiba o bloco destacado de confirmação mínima") &&
                finalReport.contains("proveniência resumida") &&
                finalReport.contains("descartadas resumidas") &&
                !finalReport.contains("volta resumida no relatório final") &&
                !finalReport.contains("Repita o resumo no relatório final"))

// ---------------------------------------------------------------------------
// 5. Activation matrix, no family leakage and audit independence
// ---------------------------------------------------------------------------
def ownerOf = [
        (preSubNames[0]): "06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md",
        (preSubNames[1]): "06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md",
        (preSubNames[2]): "10-relato-do-contrato/01-relatar-proveniencia.md",
        (preSubNames[3]): "10-relato-do-contrato/02-relatar-fontes-descartadas.md",
        (verifySubNames[0]): "11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md",
        (verifySubNames[1]): "11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md",
        (verifySubNames[2]): "11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md",
        (verifySubNames[3]): "11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md",
        (verifySubNames[4]): "11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md",
        (resultSubNames[0]): "11-execucao-e-relatorio-final/05-emitir-relatorio-final.md",
        (resultSubNames[1]): "11-execucao-e-relatorio-final/05-emitir-relatorio-final.md",
        (resultSubNames[2]): "11-execucao-e-relatorio-final/05-emitir-relatorio-final.md",
        (resultSubNames[3]): "11-execucao-e-relatorio-final/05-emitir-relatorio-final.md"
]
check("5.1 all 13 sub-blocks are conditioned on their own switch in their owner file",
        subNames.every { String name ->
            def text = read(ownerOf[name])
            text.contains("somente quando o switch `" + name + "` estiver ligado")
        })
check("5.2 no sub-block leaks into another family's owner",
        !hasToken(appName, verifySubNames[0]) &&
                !hasToken(appName, resultSubNames[0]) &&
                !hasToken(dest, verifySubNames[0]) &&
                !hasToken(dest, resultSubNames[0]) &&
                !hasToken(provenance, verifySubNames[0]) &&
                !hasToken(provenance, resultSubNames[0]) &&
                !hasToken(discarded, verifySubNames[0]) &&
                !hasToken(discarded, resultSubNames[0]) &&
                !preSubNames.any { hasToken(verify, it) } &&
                !resultSubNames.any { hasToken(verify, it) } &&
                !preSubNames.any { hasToken(finalReport, it) } &&
                !verifySubNames.any { hasToken(finalReport, it) })
check("5.3 the minimal block never appears in failure",
        !failHandler.contains("MÓDULO GERADO COM SUCESSO") &&
                finalReport.contains("Em falha, o bloco não aparece"))
check("5.4 the audit switch is independent from the aggregator macrogroups",
        entryText.contains("`" + auditSwitch + "` permanece independente") &&
                !macroNames.any { auditSwitch.startsWith(it + "_") } &&
                read("01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md")
                        .contains("Auditoria independente: `" + auditSwitch + "`"))

println ""
println failures == 0 ? "ALL CHECKS PASSED" : "${failures} CHECK(S) FAILED"
if (failures > 0) throw new RuntimeException("${failures} CHECK(S) FAILED")
