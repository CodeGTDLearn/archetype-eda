# Idea Research: Relatório de economia de tokens monetarizada

- **Slug**: relatorio-estimativo-de-economia-tokens-monetarizada
- **Created**: 2026-12-23
- **Evidence confidence (overall)**: medium

## Users & Demand

- O solicitante é o usuário/mantenedor do projeto `archetype-v2-eda`, que declara possuir hoje flags de relatório e quer ver a economia de tokens também em valor monetário — [source: `.specify/assessments/relatorio-estimativo-de-economia-tokens-monetarizada/intake.md:35-36`] (confidence: medium)
- A demanda é **declarada** (texto colado na sessão de intake), não observada: não há tickets, entrevistas, telemetria ou registro de uso dos relatórios no repositório — [source: intake sem URL; busca no repositório não encontrou telemetria/uso; `.specify/bugs/nomes-dos-switches-de-relatorio/assessment.md:9` registra que os switches "ainda não validados em uso real"] (confidence: high, quanto à ausência de evidência observada)
- O operador só enxerga os nomes dos switches no prompt inicial; todos nascem desligados, e nome/entendimento errado causam falha silenciosa — [source: `.specify/bugs/nomes-dos-switches-de-relatorio/assessment.md:17`] (confidence: high)
- O relatório de consumo de tokens já tem como propósito declarado "conferir o custo estimado de cada fase da geração", embora exiba tokens e não moeda — [source: `README.md:2976-2979`] (confidence: high)

## Prior Art

- **Relatório de consumo de tokens por fase já existe**: exibe tabela estimada com colunas `Tokens de entrada`, `Tokens de saída` e `Total` por etapa (`Leitura do JAR`, `Derivação`, `Execução`, `Verificação`, `Total geral`), sob o switch `relatorio_resultado_da_geracao_consumo_de_tokens_por_fase`; instrui "Se não for possível medir com precisão, marque como **estimativa**" — [source: `src/main/resources/llm-maven-flags-inference/11-execucao-e-relatorio-final/05-emitir-relatorio-final.md:11-23`; `README.md:2885,2973-2979`] (confidence: high)
- **Relatório de economia em boilerplate já existe**: lista arquivos gerados e estima "os tokens que o modelo gastaria escrevendo esse boilerplate à mão", mostrando economia absoluta e percentual, sob o switch `relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate` — [source: `src/main/resources/llm-maven-flags-inference/11-execucao-e-relatorio-final/05-emitir-relatorio-final.md:27-34`; `README.md:2886,2981-2987`] (confidence: high)
- O baseline do relatório de economia existente é **escrita manual do boilerplate** ("frente à escrita manual"), e não "pré-processamento, processamento e pós-processamento feitos exclusivamente pela LLM" como propõe o intake — [source: `README.md:2886,2984`; `05-emitir-relatorio-final.md:32` vs. `intake.md:26`] (confidence: high)
- A granularização em 17 switches foi entregue em 2026-12-22; os 17 nomes atuais vêm da renomeação registrada no bug assessment de 2026-12-23 (ex.: `relatorio_final_tokens` → `relatorio_resultado_da_geracao_consumo_de_tokens_por_fase`; `relatorio_final_economia` → `relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate`) — [source: `openspec/changes/archive/2026-12-22-granularizacao-com-switches-relatorios-finais/proposal.md:5-19`; `.specify/bugs/nomes-dos-switches-de-relatorio/assessment.md:125-147`] (confidence: high)
- Não foi encontrado precedente externo de relatório de economia monetária de geração de archetype; nenhuma busca web foi feita — [source: ausência de evidência no repositório/sessão] (confidence: low)
- O relatório é gerado por **instruções em Markdown executadas pelo agente (LLM)**, não por código determinístico; não existe tokenizer nem motor de cálculo de custo no repositório — [source: `src/main/resources/llm-maven-flags-inference/11-execucao-e-relatorio-final/05-emitir-relatorio-final.md:9-34`; busca por `custo|monet|preç|preco|BRL|USD|câmbio` sem ocorrências de cálculo] (confidence: high)

## Market & Context

- Alternativa atual do operador: ler a contagem de tokens nos dois relatórios e converter manualmente para dinheiro; os relatórios só entregam tokens/percentual — [source: `README.md:2885-2886,2973-2987`; `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md:11-34`] (confidence: high)
- Custo de não fazer nada: a economia gerada pelo archetype continua demonstrada apenas em tokens, sem tradução monetária solicitada pelo usuário — [source: `intake.md:25-27`] (confidence: medium)
- Provedores de LLM tipicamente cobram preços distintos por token de entrada e de saída, normalmente por milhão de tokens, variando por modelo e ao longo do tempo — [ASSUMPTION] (confidence: medium)
- A moeda de referência comum é USD; exibir em BRL exigiria taxa de câmbio variável — [ASSUMPTION] (confidence: medium)
- O repositório não contém tabela de preços, moeda, câmbio ou parâmetros de custo — [source: busca em `src/main/resources/llm-maven-flags-inference` por `custo|monet|preç|preco|dólar|dolar|BRL|USD|câmbio|cambio`] (confidence: high)

## Data & Constraints

- O ciclo tem três etapas (pré-processamento na pasta de prompts lida pelo agente, processamento no `mvn archetype:generate`, pós-processamento em Groovy), conforme o diagrama de arquitetura do README — [source: `README.md:484-514`; `specs/037-auditoria-das-03-fases-de-processamento/spec.md:14`] (confidence: high)
- A tabela de tokens existente usa 4 etapas (`Leitura do JAR`, `Derivação`, `Execução`, `Verificação`), não diretamente os nomes das 3 fases citadas no intake — [source: `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md:15-21`] (confidence: high)
- A leitura dos switches só aceita booleano: ligam `true`, `on` ou `sim`; ausência, `false`, `off`, `nao`, vazio ou **qualquer valor inválido** desligam sem acionar parada; chave repetida usa a última ocorrência — [source: `01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md:176-181`; `openspec/specs/report-display-switches/spec.md:24-37`] (confidence: high)
- Todos os switches são somente de exibição: não viram flag Maven, não entram no catálogo nem alteram flags, command line ou build; o catálogo tem 29 flags e 0 `relatorio_*` — [source: `openspec/specs/report-display-switches/spec.md:9-22`; `README.md:2826-2827,2867`; `ReportSwitchNamingContractTest.groovy:142-145`] (confidence: high)
- Os testes de contrato fixam **exatamente 17 switches**, todos com `: false` e na ordem canônica, tanto no bloco-modelo do README quanto na seção 6 do `01-validar-a-entrada.md` (uma linha de descrição por switch) — [source: `src/test/archetype-post-generate/ReportSwitchNamingContractTest.groovy:12-30,94-104,128-145`; `ReportSwitchReadmeDocumentationContractTest.groovy:67-78,115-130`] (confidence: high)
- A documentação do README organiza os 17 switches em 1 grupo de macrogrupos e 14 grupos funcionais, cada um com os 4 tópicos numerados fixos, e a tabela rápida precisa conter os 17 — [source: `src/test/archetype-post-generate/ReportSwitchReadmeDocumentationContractTest.groovy:39-118,141-150`] (confidence: high)
- `ProcedureContractTest` exige que todo termo `snake_case` entre backticks no procedimento seja flag do catálogo ou esteja em `nonFlagTerms`; os 17 switches estão nessa allowlist — [source: `src/test/archetype-post-generate/ProcedureContractTest.groovy:153-207`] (confidence: high)
- O inventário do procedimento é fixo em 54 arquivos (48 Markdown + 6 JSON) e a spec ativa exige preservá-lo sem arquivo novo — [source: `openspec/specs/report-display-switches/spec.md:180-189`; `01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md:1-5`] (confidence: high)
- O relatório de tokens já separa `Tokens de entrada` e `Tokens de saída` por etapa, matéria-prima para qualquer conversão por preço de input/output — [source: `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md:15-21`] (confidence: high)
- Alterações nessa interface tocam, no mínimo: `01-validar-a-entrada.md` §6, `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md`, `README.md`, a spec ativa `openspec/specs/report-display-switches/spec.md` e ao menos quatro suítes de contrato (`ReportDisplaySwitchContractTest`, `ReportSwitchNamingContractTest`, `ReportSwitchReadmeDocumentationContractTest`, `ReportSwitchActivationMatrixContractTest`) — [source: `openspec/specs/report-display-switches/spec.md:180-189`; referências dos testes citados acima] (confidence: high)

## Evidence Against the Idea

- **Baseline divergente**: o relatório de economia atual mede tokens evitados "frente à escrita manual do boilerplate"; o intake define a base como o custo de o arquétipo inteiro (pré, processamento e pós) ser feito exclusivamente por LLM. São referências diferentes e a ideia não esclarece qual prevalece ou como conciliar — [source: `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md:27-34`; `README.md:2984`; `intake.md:26`] (confidence: high)
- **Natureza estimativa e não determinística**: o procedimento apenas instrui o agente a estimar tokens e marcar como estimativa quando não houver precisão; não há tokenizer nem cálculo verificável. Exibir um valor monetário pode transmitir falsa precisão sobre uma estimativa produzida pelo próprio LLM — [source: `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md:23,32-34`; ausência de código de cálculo no repositório] (confidence: medium)
- **Volatilidade de preços e câmbio**: preços de LLM variam por modelo e mudam com frequência; valores fixos acabam desatualizados, e conversão para outra moeda exige taxa de câmbio — [ASSUMPTION] (confidence: medium)
- **Custo de contrato e testes**: a interface está congelada em 17 switches booleanos com `: false`; duas novas opções com valor numérico contrariam a regra atual de "valor inválido desliga" e exigem revisão coordenada de README, `01/01`, `11/05`, spec ativa e suítes de contrato — [source: `ReportSwitchNamingContractTest.groovy:94-104`; `ReportSwitchReadmeDocumentationContractTest.groovy:67-78,125-130`; `01-validar-a-entrada.md:176-181`] (confidence: high)
- **Sinal de demanda fraco**: pedido único do mantenedor; os próprios switches de relatório foram declarados ainda não validados em uso real, sem telemetria que mostre uso dos relatórios de tokens/economia — [source: `.specify/bugs/nomes-dos-switches-de-relatorio/assessment.md:9`; intake.md] (confidence: medium)
- **Ambiguidade de escopo**: o intake fala em duas "suítes" (`consumo_de_tokens_por_fase` e `economia_de_tokens_em_boilerplate`) e em "terceira e quarta opção", mas não fica claro se as opções são novas flags numéricas, novos campos do prompt ou extensão de apenas um dos relatórios — [source: `intake.md:18-25`] (confidence: high, quanto à ambiguidade)

## Gaps & Open Questions

- [NEEDS CLARIFICATION: qual é o baseline correto da economia monetária — escrita manual do boilerplate (atual) ou execução exclusiva do arquétipo por LLM (intake)?]
- [NEEDS CLARIFICATION: natureza das "terceira e quarta opções": chaves numéricas no prompt inicial (ex.: preço de input e de output), flags booleanas adicionais que ativam cálculo com tabela interna, ou campos de outro relatório?]
- [NEEDS CLARIFICATION: unidade dos valores — preço por token, por 1.000 ou por 1.000.000 de tokens? Qual moeda (BRL/USD) e formato/arredondamento?]
- [NEEDS CLARIFICATION: preço único informado pelo usuário ou tabela por modelo de LLM? Como tratar tokens de cache/entrada cached, se aplicável?]
- [NEEDS CLARIFICATION: as novas opções se aplicam ao relatório de consumo de tokens por fase, ao de economia em boilerplate, ou a ambos? O valor monetário aparece por etapa/fase ou só como total?]
- [NEEDS CLARIFICATION: como a estimativa "se tudo fosse feito exclusivamente pela LLM" será calculada — reaproveita a tabela de tokens por etapa atual? Como separa tokens de input dos de output para cada fase?]
- [NEEDS CLARIFICATION: com as novas opções ausentes ou inválidas, o comportamento atual permanece inalterado (relatórios exibem só tokens/percentual)?]
- [NEEDS CLARIFICATION: existe gatilho pontual ou demanda externa para monetizar a economia agora, ou é evolução incremental do relatório?]
- [NEEDS CLARIFICATION: há expectativa de cálculo determinístico (fora do LLM) ou basta o agente estimar e formatar o valor em moeda?]
- [NEEDS CLARIFICATION: preços fixos embutidos no procedimento/documentação ou fornecidos a cada ciclo pelo operador?]

## Sources

- Nenhuma fonte web consultada: o intake veio de texto colado e os argumentos só carregam o slug; todas as evidências acima são arquivos locais do repositório.
