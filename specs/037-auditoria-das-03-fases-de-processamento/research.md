# Research: Auditoria dos Selos e Etapas do Pré-processamento

**Feature**: `037-auditoria-das-03-fases-de-processamento` | **Date**: 2026-12-21

Este documento resolve as lacunas técnicas e registra as decisões do plano. Não há banco de dados nem serviço externo: a auditoria trabalha com arquivos do procedimento, um manifesto gerado no build, um registro local do agente e uma tabela impressa por um verificador Java de arquivo único.

## R1 — Metas de performance

**Decisão**: não há meta numérica de latência ou taxa de transferência. A auditoria é local e linear sobre 54 arquivos; o critério de aceite é determinismo, integridade e clareza da tabela. O único `[NEEDS CLARIFICATION]` do contexto técnico (metas de performance) fica resolvido como “sem meta quantitativa”.

**Rationale**: a spec 037 não vincula valor a tempo de execução e o projeto não define benchmark para o procedimento empacotado; criar um número sem necessidade ampliaria o escopo e poderia gerar falha falsa em máquinas diferentes.

**Alternativas consideradas**:
- Fixar um limite em milissegundos: rejeitado por não haver base na spec nem no projeto.
- Medir throughput: rejeitado porque o uso é uma execução por ciclo, não um serviço concorrente.
- Ignorar a lacuna: rejeitado porque o campo do Technical Context precisa ser resolvido no research.

## R2 — Estratégia de selo no build

**Decisão**: criar um novo script Groovy de build-time, `src/main/groovy/ArchetypePromptAuditStamper.groovy`, executado pelo `groovy-maven-plugin` na fase `process-resources`. O `pom.xml` exclui `llm-maven-flags-inference/**` da cópia padrão de recursos; o stamper lê `src/main/resources/llm-maven-flags-inference/`, copia os 54 arquivos para `target/classes/llm-maven-flags-inference/` e anexa a última linha de selo somente nos 48 arquivos Markdown. Os 6 JSON são copiados byte a byte. O stamper também gera o manifesto em `target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv`, fora da pasta do procedimento. Nenhum arquivo-fonte é editado.

**Rationale**: manter a transformação no build preserva os arquivos-fonte e a contagem de 54 arquivos; excluir a pasta da cópia padrão evita que o `maven-resources-plugin` sobrescreva a cópia selada; separar o stamper do compositor do pós-processador mantém responsabilidades únicas.

**Alternativas consideradas**:
- Editar os prompts-fonte: rejeitado por FR-021 e pelos testes de contrato.
- Estender o `ArchetypePostGenerateComposer.groovy`: rejeitado porque o compositor cuida do pós-processador, não do procedimento de pré-processamento.
- Usar `maven-resources-plugin` para copiar e depois selar em `process-classes`: rejeitado por depender da ordem de plugins e por risco de cópia sem selo.

## R3 — Manifesto, ordem e política de cobertura

**Decisão**: o stamper lê o mapa `01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md` como fonte única da ordem e valida a árvore contra ele. O manifesto tem uma linha por arquivo, com os campos `order`, `path`, `seal`, `policy` e `condition`; os valores são codificados em UTF-8 e separados por `|`, com valores percent-encoded. A ordem usa o inventário do mapa de 1 a 54: os 43 primeiros são `sempre`; os 6 JSON de `12-templates-de-contrato` são `condicional` (ordem 44 a 49); as 5 referências de `13-referencias-normativas-do-procedimento` são `sob-demanda` (ordem 50 a 54). Cada condicional e cada referência sob demanda recebe uma condição objetiva na tabela fixa de `contracts/prompt-audit-manifest-contract.md`; os 43 obrigatórios têm condição vazia.

**Rationale**: o mapa já é o inventário único e a fonte da ordem global (FR-005); derivar o manifesto dele evita lista duplicada. As condições objetivas permitem ao agente avaliar acionamento sem julgamento subjetivo (FR-003, FR-009).

**Alternativas consideradas**:
- Fixar a lista de arquivos no script sem ler o mapa: rejeitado porque criaria duas fontes da ordem.
- Tratar todos os 54 como obrigatórios: rejeitado pela clarificação (apenas os 43 documentos da ordem global são sempre obrigatórios).
- Guardar apenas caminho e selo: rejeitado por FR-003 exigir ordem, política e condição.

## R4 — Formato do selo e preservação dos JSON

**Decisão**: o selo é formado pelos 8 primeiros caracteres hexadecimais minúsculos de SHA-256 aplicado ao caminho relativo em UTF-8, seguido de um byte nulo, seguido dos bytes do arquivo-fonte. O stamper falha o build se houver selo repetido. Nos 48 Markdown empacotados, a última linha é `<!-- EDA-PROMPT-SEAL: <selo> -->`; nos 6 JSON não há linha de selo, pois precisam continuar JSON válidos; o selo deles existe apenas no manifesto. O selo dos arquivos JSON é usado quando o agente registra o arquivo como lido após acioná-lo.

**Rationale**: derivar de caminho e conteúdo atende FR-001 e permite recalcular o valor em teste; ignorar a linha de selo no JSON preserva a validade e o conteúdo dos 6 JSON (FR-021). A forma de comentário HTML não quebra a leitura Markdown e deixa o selo visível para o agente.

**Alternativas consideradas**:
- Incluir a linha de selo nos JSON: rejeitado porque invalida o JSON e quebra `ProcedureContractTest`.
- Usar hash aleatório por build: rejeitado por perder o determinismo (FR-001).
- Usar selo de 16 caracteres: rejeitado por não agregar valor prático e aumentar o ruído na tabela.

## R5 — Verificador determinístico e harness-agnóstico

**Decisão**: criar `src/main/resources/META-INF/archetype_prompt_audit/PromptAuditVerifier.java`, um arquivo Java único executado em modo source-file (`java PromptAuditVerifier.java --manifest <manifesto> --record <registro>`), sem biblioteca externa. O arquivo é empacotado no JAR fora da pasta do procedimento. O verificador lê o manifesto e o registro, valida os formatos, classifica cada item (`lido`, `nao_aplicavel`, `faltando`, `fora_de_ordem`, `invalido`), imprime a tabela única e retorna código 0 para “bate”, 1 para “não bate” e 2 para erro de uso ou arquivo inválido. Quando falta selo obrigatório, imprime `DECISAO_NECESSARIA: falta selo obrigatorio` para o agente conduzir a pergunta.

**Rationale**: Java já é pré-requisito do Maven e do build; o modo source-file funciona em Java 17/21, em Windows, Linux e macOS, sem instalar Groovy, PowerShell ou dependência nova. A entrada e a saída em texto puro tornam o resultado determinístico e testável sem harness específico.

**Alternativas consideradas**:
- Script PowerShell: rejeitado por não ser portátil em Linux/macOS e não funcionar em qualquer harness.
- Script Groovy separado: rejeitado por exigir `groovy` no ambiente do agente.
- Classe Java compilada no JAR: rejeitada por exigir configuração de compilação no packaging `maven-archetype` e aumentar o risco de ciclo de vida.

## R6 — Switch, pasta fixa, registro do último ciclo e privacidade

**Decisão**: o switch `relatorio_etapas` é declarado pelo operador no prompt inicial; valores reconhecidos `true`/`on`/`sim` ligam, ausência, `false`/`off`/`nao` ou valor inválido mantêm desligado. Com o switch ligado, o registro é `~/.eda-archetype/prompt-audit/last-run.txt` (resolvido pelo diretório home do usuário), um arquivo UTF-8 de linhas `tipo|campo=valor|...`, com valores percent-encoded. A primeira escrita de um ciclo trunca o arquivo (sem histórico); cada prompt lido acrescenta uma linha `prompt`; condições não acionadas acrescentam `prompt|...|status=nao_aplicavel`; acionado sem selo acrescenta `status=sem_selo`; processamento acrescenta `processing|command=<comando completo>|exit=<código>`; pós-processamento acrescenta `post|log=<texto do log>`; a decisão do usuário acrescenta `decision|choice=<parar|continuar>|...`. O registro local guarda o comando Maven completo; a tabela impressa pelo verificador mostra o comando com cada `-Dflag=valor` trocado por `-Dflag=***` e o código de saída.

**Rationale**: a pasta fixa escolhida fica fora do repositório e é encontrada em qualquer harness; a sobrescrita na primeira escrita atende FR-008/SC-009; o mascaramento atende a decisão de privacidade (Q5) e o Princípio V da constitution; o formato de linhas `chave=valor` é simples de escrever pelo agente e de ler pelo verificador Java sem biblioteca.

**Alternativas consideradas**:
- Salvar no projeto gerado: rejeitado por poluir o módulo e poder entrar em commit.
- Guardar JSON no registro: rejeitado porque exigiria parser JSON no verificador Java sem biblioteca externa.
- Guardar histórico de ciclos: rejeitado pelo escopo e pela clarificação (só o último ciclo).

## R7 — Instrução do switch sem alterar prompts-fonte

**Decisão**: criar o modelo `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` e fazer o stamper injetá-lo na cópia empacotada do prompt de entrada `01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md`, antes da linha de selo. O bloco contém: leitura do switch, exibição do selo ao final de cada prompt lido, caminho e formato do registro, regra de avaliação das condições e status, ligação automática de `show_archetype_post_generate_log` no comando Maven quando o switch está ligado, extração e execução do verificador Java a partir do JAR, exibição da tabela única, mascaramento das flags na tabela, regra de mostrar a falha e perguntar ao usuário quando falta selo obrigatório, registro da decisão, limite da prova (prova que o prompt foi aberto até o fim e percorrido, não prova que o modelo de linguagem pensou em cada regra), ausência de histórico e independência de log de ferramenta do harness.

**Rationale**: a injeção no build mantém os arquivos-fonte idênticos (FR-021, FR-025) e preserva a contagem de 54 arquivos; o prompt de entrada é o primeiro lido pelo agente, então a instrução chega antes de qualquer prompt de etapa; o selo continua sendo a última linha do arquivo empacotado.

**Alternativas consideradas**:
- Criar um 55º arquivo dentro de `llm-maven-flags-inference/`: rejeitado pelo mapa de 54 arquivos.
- Colocar a instrução apenas no prompt inicial do operador: rejeitado porque FR-025 exige a instrução também no procedimento empacotado.
- Editar diretamente o prompt de entrada-fonte: rejeitado por FR-021.

## R8 — Post-processing e ligação automática do log

**Decisão**: não alterar o pós-processador nem o catálogo de flags. A instrução injetada manda o agente acrescentar `-Dshow_archetype_post_generate_log=true` ao comando Maven quando `relatorio_etapas` está ligado; o pós-processador existente imprime o log nesse cenário e o agente captura as linhas relevantes no registro (`post`). A tabela única exibe o comando com valores mascarados, o código de saída e o log do pós-processamento. O switch desligado deixa `show_archetype_post_generate_log` no valor padrão `false`.

**Rationale**: atende FR-016, FR-017 e a clarificação de ligar o log automaticamente sem criar flag nova no catálogo Maven; reaproveita o comportamento já testado do pós-processador.

**Alternativas consideradas**:
- Adicionar um requiredProperty novo: rejeitado por FR-024 e por exigir mexer em catálogo, fixtures e README.
- Alterar o pós-processador para detectar o switch: rejeitado porque o switch vive no prompt inicial, fora do Maven, e exigiria nova flag no catálogo.

## R9 — Testes, build e governança

**Decisão**: adicionar quatro suítes Groovy em `src/test/archetype-post-generate/` e registrá-las no runner: `PromptAuditStamperContractTest.groovy` (cópia empacotada, selo, manifesto, JSON intacto, fonte intacto, determinismo), `PromptAuditVerifierTest.groovy` (tabela, cenários, códigos de saída, mascaramento), `PromptAuditProcedureContractTest.groovy` (instrução injetada, switch, registro, limite da prova, extração do verificador), `PromptAuditSwitchContractTest.groovy` (flag existente, 29 flags no catálogo, log automático e independência de harness). Atualizar `CoverageRegistryTest` apenas se a lista de suítes/runner exigir; rodar `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. A concorrência entre dois ciclos simultâneos no mesmo registro fica fora do escopo; a última escrita vence.

**Rationale**: o projeto já usa runner Groovy, testes de contrato e verificações do JAR instalado; reutilizar essa infraestrutura atende FR-022 e SC-010 sem dependência nova. O teste de independência de harness verifica que a instrução e o verificador não citam logs de ferramenta do harness.

**Alternativas consideradas**:
- Criar uma fixture Maven nova: rejeitada porque não há flag nova no catálogo e o custo não agrega cobertura além das suítes.
- Testar apenas por inspeção manual: rejeitado por perder determinismo e proteção contra regressão.
- Usar JaCoCo: rejeitado pelo padrão do projeto (gate de cobertura é o `CoverageRegistryTest`).
