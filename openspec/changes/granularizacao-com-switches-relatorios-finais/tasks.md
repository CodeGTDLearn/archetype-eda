# Tasks

## 1. Regras dos switches e documentação do prompt inicial

- [ ] 1.1 Adicionar a seção `Switches dos blocos de saída` em `src/main/resources/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md` com os 17 nomes (`relatorio_pre_execucao`, `relatorio_verificacao`, `relatorio_final`, `relatorio_etapas` e os 13 sub-blocos), valores que ligam/desligam, última ocorrência, precedência sub-bloco > macrogrupo > `false`, independência de `relatorio_etapas`, caráter somente de exibição, proibição de virar flag Maven, lista de mensagens nunca suprimidas e regra do bloco mínimo; verificar que a seção contém todos os nomes e regras, sem as frases reservadas `Instrução de auditoria dos selos` e `EDA-PROMPT-SEAL` e sem caminho absoluto de usuário.
- [ ] 1.2 Atualizar `nonFlagTerms` em `src/test/archetype-post-generate/ProcedureContractTest.groovy` com os nomes de switch novos (e `relatorio_etapas` se citado no procedimento); verificar que o check 1.4 passa em `mvn clean test` sem termos desconhecidos.
- [ ] 1.3 Criar `src/test/archetype-post-generate/ReportDisplaySwitchContractTest.groovy`, registrá-la no runner `src/test/groovy/run-archetype-post-generate-tests.groovy` e cobrir catálogo Maven com 29 flags sem `relatorio_*`, lista/leitura/precedência/independência de `relatorio_etapas`, mensagens nunca suprimidas e bloco mínimo; verificar que a nova suíte passa em `mvn clean test`.
- [ ] 1.4 Atualizar `README.md` com o bloco-modelo `RELATÓRIOS DE SAÍDA` (ausência = `false`), regras de valores/precedência, estados ligados/desligados e bloco destacado de confirmação mínima, sem alterar o tópico de 19 linhas de opções e sem contagens de testes; verificar que `ReadmeConsistencyTest` e `PromptAuditSwitchContractTest` continuam passando em `mvn clean test`.

## 2. Condicionar a pré-execução e alinhar avisos

- [ ] 2.1 Condicionar as confirmações de identidade de `06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md` §3 ao switch `relatorio_pre_execucao_identidade`, mantendo a exibição dos sete campos quando ligado; verificar no `ReportDisplaySwitchContractTest` que o dono cita o switch e que o conteúdo não vaza com o switch desligado.
- [ ] 2.2 Condicionar a confirmação de destino de `06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md` §2 ao switch `relatorio_pre_execucao_destino`, preservando a frase `antes de executar` e os `STOP-CONF-01`/`STOP-CONF-02` incondicionais; verificar com `DestinationContractTest` 3.6 e o novo teste de composição.
- [ ] 2.3 Condicionar em `10-relato-do-contrato/01-relatar-proveniencia.md` a tabela completa, a linha `**Resumo**` e as notas condicionais ao switch `relatorio_pre_execucao_proveniencia`; retirar a repetição da tabela no relatório final apontando o resumo para `11/05`, preservando `## 1. Quando mostrar`, `não é flag`, `contract_nested_type_definitions` e `Não omita`; verificar com `CatalogSyncContractTest` 4.1, `ProcedureContractTest` 1.24, `DestinationContractTest` 4.4 e o novo teste.
- [ ] 2.4 Condicionar em `10-relato-do-contrato/02-relatar-fontes-descartadas.md` a tabela de propostas descartadas ao switch `relatorio_pre_execucao_fontes_descartadas` e apontar o resumo final para `11/05`; verificar que a tabela só aparece no bloco e que o novo teste de composição passa.
- [ ] 2.5 Ajustar a redação dos donos de avisos condicionados (`04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md`, `02-resolver-nome-da-entidade.md`, `07-atributos-e-tipos-do-contrato/01-extrair-atributos.md`, `03-serializar-atributos.md`, `04-resolver-tipos.md`, `05-resolver-enums.md`, `06-resolver-imports.md`, `08-serializar-tipos-em-flags.md`, `08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md`) para que `MyEntity`, rejeição por regex, flag inexistente e avisos de enum/import apareçam somente nos blocos de proveniência/descartadas, sem contradizer switches desligados; verificar que `HardStopContractTest` 4.1/4.4 continua passando e que o novo teste não encontra contradição.
- [ ] 2.6 Estender `ReportDisplaySwitchContractTest.groovy` com composição e não vazamento da família de pré-execução (identidade, destino, proveniência, descartadas) e com os avisos condicionados; verificar `mvn clean test`.

## 3. Condicionar a verificação e preservar falhas

- [ ] 3.1 Condicionar `11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md` §1.1 ao switch `relatorio_verificacao_modulo` e §1.2 ao switch `relatorio_verificacao_package`, mantendo as verificações rodando quando desligados; verificar no `ReportDisplaySwitchContractTest` que cada sub-switch exibe somente seu bloco.
- [ ] 3.2 Condicionar `11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md` §1.3 ao switch `relatorio_verificacao_contrato` e §1.4 ao switch `relatorio_verificacao_compilacao`, mantendo a comparação byte a byte e o `mvn clean compile` sempre executados; verificar no novo teste que os resultados não vazam e que `warning` benigno permanece quando ligado.
- [ ] 3.3 Condicionar `11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md` §2 ao switch `relatorio_verificacao_dominio_filho`, mantendo `mvn -q test-compile` no pai e a confirmação sobre `pom.xml`/`ApiStarter.java` verificados mesmo desligados; verificar no novo teste.
- [ ] 3.4 Ajustar `11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md` para que falhas sempre exibam comando e erro relevante, com o diagnóstico entrando no bloco de verificação quando `relatorio_verificacao` estiver ligado e permanecendo mensagem de erro/parada obrigatória quando desligado; verificar no novo teste que o diagnóstico nunca é suprimido.
- [ ] 3.5 Estender `ReportDisplaySwitchContractTest.groovy` com composição, não vazamento e falhas da família de verificação; verificar `mvn clean test`.

## 4. Relatório final, classificação e confirmação mínima

- [ ] 4.1 Condicionar `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` §1 ao switch `relatorio_final_tokens` (tabela marcada como estimativa) e §2 ao switch `relatorio_final_economia` (arquivos gerados, boilerplate, economia absoluta e percentual); verificar no novo teste que cada bloco aparece só quando ligado.
- [ ] 4.2 Condicionar `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` §3 ao switch `relatorio_final_resumo`, incluir `citação do use-case` e `descartadas resumidas` no conteúdo do resumo, transformar §4 em conferência interna (`saídas obrigatórias executadas e exibidas conforme switch`) e preservar a frase `destino de geração: caminho absoluto`; verificar com `DestinationContractTest` 3.3 e o novo teste.
- [ ] 4.3 Ajustar `11-execucao-e-relatorio-final/04-classificar-entregaveis.md` e `05-emitir-relatorio-final.md` para que a classificação continue sendo calculada sempre e seja publicada somente em `relatorio_final_resumo`; verificar no novo teste que o cálculo não depende do switch e a publicação some com o resumo desligado.
- [ ] 4.4 Condicionar `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` §5 ao switch `relatorio_final_dominio_filho` e manter em `05-gerenciamento-de-modulos/04-verificar-sandbox.md` o sandbox relatado apenas dentro desse bloco (vazio no `domain-root`); verificar no novo teste.
- [ ] 4.5 Definir em `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` o bloco destacado de confirmação mínima para sucesso com `relatorio_final_resumo=false`, com Entidade, Pacote, Aplicação e Destino igual ao `destino_validado` da marcação `PASTA DE DESTINO`, usando placeholders e sem duplicar quando o resumo estiver ligado nem aparecer em falha; verificar com `DestinationContractTest` 5.1 e o novo teste.
- [ ] 4.6 Estender `ReportDisplaySwitchContractTest.groovy` com composição do relatório final, bloco mínimo, não duplicação e não vazamento; verificar `mvn clean test`.

## 5. Integração, build e instalação

- [ ] 5.1 Rodar `mvn clean test` e conferir que todas as suítes de contrato e o runner passam, com 54 arquivos do procedimento (48 Markdown e 6 JSON), distribuição preservada e catálogo Maven com 29 flags; verificar saída sem falhas.
- [ ] 5.2 Rodar `mvn clean install` e verificar o JAR instalado: 54 arquivos do procedimento com selos regenerados, manifesto em `META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv`, prompt de entrada com a nova seção antes do selo e ausência de flags `relatorio_*` no catálogo; verificar o comando com sucesso (opcionalmente com `-Deda.verify.installed.jar=true`).

## Workflow follow-up

- Aplicar a mudança com `/openspec/apply-change` após revisão dos artefatos.
- Arquivar a mudança com `/openspec/archive-change` após a implementação e verificação.
