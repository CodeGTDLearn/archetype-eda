# Research: Segunda Opção de Prompt com Opções do Archetype Perguntadas pelo Agente

**Feature**: `039-opcao-de-questions-via-agente-nas` | **Date**: 2026-12-22

Este documento resolve as decisões técnicas do plano. Não há banco de dados, serviço externo nem alteração de código de produção: a feature muda a documentação do prompt no `README.md` e os contratos de teste que leem essa documentação.

## R1 — Tipo de mudança e limite de escopo

**Decisão**: alterar apenas `README.md`, as suítes de contrato do README e a documentação da feature. Não alterar `src/main/`, `pom.xml`, `archetype-resources/`, o procedimento empacotado em `src/main/resources/llm-maven-flags-inference/` nem o catálogo de flags.

**Rationale**: o tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” é documentação para o operador; o procedimento empacotado no JAR continua sendo a fonte de execução. A spec exige mudança mínima, sem criar flag nova, sem alterar o comportamento do pré-processamento, do processamento ou do pós-processamento e sem substituir o tipo 1. A nova opção de prompt é uma escolha documental do operador, não uma capacidade nova do archetype.

**Alternativas consideradas**:
- Criar uma flag ou código de automação para a interação: rejeitado porque a spec proíbe flag nova e exige mudança mínima; a interação é conduzida pelo agente conforme instruções do prompt.
- Alterar o procedimento empacotado para perguntar opções: rejeitado porque o procedimento deve permanecer intacto (54 arquivos) e o comportamento do pré-processamento não pode mudar.
- Manter apenas um prompt e trocar o item 6 por perguntas: rejeitado porque a spec exige os dois tipos coexistindo e o tipo 1 preservado.

## R2 — Estrutura e numeração do tópico no README

**Decisão**: no tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)”, inserir o item `1. TIPOS DE PROMPT` com os subtipos `1.1` (opções do archetype transcritas no prompt, tipo 1) e `1.2` (opções do archetype perguntadas pelo agente com interação ao usuário, tipo 2). Manter `0. PROCEDIMENTO` como 0 e renumerar os itens atuais 1–8 para 2–9, incluindo os subitens `6.1`–`6.5` para `7.1`–`7.5` no bloco do tipo 1. O item 7 do tipo 1 mantém o bloco `OPÇÕES DO ARCHETYPE` com 19 linhas e 18 flags, com o mesmo conteúdo de opções de hoje. O tipo 2 é um segundo bloco de prompt no mesmo tópico, sem o bloco de opções.

**Rationale**: a spec fixa os números (0 permanece; item 1 Tipos de prompt; itens atuais 1–8 viram 2–9) e a posição do bloco de opções renumerado como item 7 (entre o CONTRATO JSON, item 6, e a PASTA DE DESTINO, item 8). Manter os dois blocos no mesmo tópico preserva o tipo 1 e torna o tipo 2 localizável e testável. Atualizar as referências de numeração do próprio README evita documentação contraditória.

**Alternativas consideradas**:
- Colocar “Tipos de prompt” como tópico separado fora da sequência numerada: rejeitado porque a spec exige o item 1 na sequência, com 0 permanecendo e os demais renumerados.
- Renumerar também o preâmbulo 0: rejeitado pela clarificação registrada e pela spec (0. PROCEDIMENTO permanece 0).
- Separar as opções em arquivo próprio: rejeitado porque o README é a documentação e o item 7 do tipo 1 precisa permanecer referência de formato.

## R3 — Prompt curto do tipo 2, primeiro fragmento e origem da lista

**Decisão**: o bloco do tipo 2 contém os itens `0. PROCEDIMENTO`, `1. TIPOS DE PROMPT` (marcando 1.2), `2. TIPO DE MÓDULO`, `3. APPLICATION NAME`, `4. PACKAGE BASE`, `5. USE-CASE`, `6. CONTRATO JSON`, `8. PASTA DE DESTINO` e `9. INSTRUÇÕES DE EXECUÇÃO`, sem o item 7. Ele reaproveita o texto normativo dos itens do tipo 1, deve ser mais curto que o tipo 1 e não contém linhas de opção com `(Default: ...)`. A lista de opções a perguntar vem da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; `OPÇÕES DO ARCHETYPE`, equivalente ao item 7 do Tipo 1), com valor padrão e campos de texto livre.

**Rationale**: atende FR-004, FR-005 e FR-006; permite que o tipo 2 seja o primeiro fragmento da soma e que o segundo fragmento ocupe exatamente a posição do item 7. A referência explícita à fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1) evita a ambiguidade com o novo número 7.

**Alternativas consideradas**:
- Duplicar a lista de opções no tipo 2: rejeitado porque o tipo 2 não deve transcrever as opções.
- Remover do tipo 2 os itens compartilhados com o tipo 1: rejeitado porque o primeiro fragmento precisa conter todos os itens do prompt atual, exceto o bloco de opções.

## R4 — Regras de coleta interativa

**Decisão**: as instruções do tipo 2 no README obrigam o agente a perguntar cada opção da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), usando a ferramenta padrão de questões do agente como prioridade e a pergunta em texto no chat apenas como fallback. O usuário fica restrito às opções apresentadas, salvo nos campos de preenchimento em texto da lista canônica (porta, URL, branch, descrição e dependências), que aceitam resposta livre. A resposta livre é validada pelo padrão do campo (porta numérica, URL válida, dependências no formato da lista canônica); resposta fora do padrão refaz a pergunta; opção sem resposta recebe o valor padrão.

**Rationale**: atende FR-007 a FR-011 e as clarificações da spec; recolhe em um único bloco de instruções os comportamentos que antes ficariam implícitos. O contrato será verificado por texto no README, já que a interação é feita pelo agente ao executar o prompt, não por código do projeto.

**Alternativas consideradas**:
- Deixar as regras apenas em prosa fora do prompt: rejeitado porque o operador copia o prompt; as regras precisam estar no bloco do tipo 2 para chegar ao agente.
- Fixar a ordem das perguntas no contrato de teste por nome de flag: rejeitado; o requisito é perguntar todas as opções e buscar determinismo, sem fixar ordem além do bloco de opções.

## R5 — Segundo fragmento velado, inserção no item 7 e soma

**Decisão**: o bloco do tipo 2 instrui a montar o segundo fragmento velado com o mesmo formato do item 7 do tipo 1 (subitens `7.1`–`7.5`, rótulos, marcações `[X]` e valores padrão), preenchido com as respostas e valores padrão, textualmente equivalente ao bloco de opções do tipo 1. O segundo fragmento é inserido na posição do item 7 (entre o CONTRATO JSON, item 6, e a PASTA DE DESTINO, item 8), mantendo a ordem normativa. O fragmento não é exibido automaticamente; após a conferência final, o agente pergunta uma única vez se o usuário quer vê-lo e só o exibe se a resposta for sim. A soma dos dois fragmentos é fornecida ao pré-processamento, sem alterar o comportamento atual.

**Rationale**: atende FR-013 a FR-015, FR-017 e FR-018; respeita a clarificação de posição (item 7) e de formato textual. Não há arquivo novo para persistir o fragmento; ele é texto montado pelo agente na execução.

**Alternativas consideradas**:
- Inserir o segundo fragmento ao final do prompt: rejeitado porque quebra a ordem normativa (CONTRATO JSON antes de OPÇÕES DO ARCHETYPE antes de PASTA DE DESTINO).
- Exibir o fragmento automaticamente: rejeitado pelo caráter velado e pela FR-014.
- Criar arquivo intermediário no repositório: rejeitado porque a feature é documental e exige mudança mínima.

## R6 — Conferência final e pendência

**Decisão**: o bloco do tipo 2 instrui o agente a fazer uma conferência final de todas as opções antes de montar o segundo fragmento; para cada opção ainda sem resposta, perguntar a pendente ao usuário e, se continuar sem resposta, aplicar o valor padrão antes da montagem.

**Rationale**: atende FR-012 e a clarificação registrada; fecha o fluxo de falha antes da soma.

**Alternativas consideradas**:
- Aplicar valor padrão direto sem nova pergunta: rejeitado pela clarificação (perguntar a pendente primeiro).
- Interromper a montagem: rejeitado pela clarificação (a pendência é tratada e o fluxo segue).

## R7 — Estratégia de testes e contratos

**Decisão**: manter o padrão de suítes Groovy em script simples, registradas em `src/test/groovy/run-archetype-post-generate-tests.groovy`. Atualizar `SpecFlagOptionsContractTest.groovy` para localizar o bloco de opções no novo item 7/8 do tipo 1; ajustar `ReadmeConsistencyTest.groovy` se suas asserções de numeração/seção forem afetadas; criar `PromptTypeContractTest.groovy` para verificar a estrutura do tópico (item 1, tipos 1.1/1.2, renumeração 0 e 2–9), as regras do tipo 2, a ausência de transcrição de opções no tipo 2, o formato e posição do fragmento velado, a conferência final e a equivalência textual com o tipo 1.

**Rationale**: a feature é documental; os testes de contrato fixam o texto e a estrutura contra drift. Não é necessário framework novo nem JUnit; o runner existente é obrigatório e `ReadmeConsistencyTest` já verifica que toda suíte nova está ligada no runner.

**Alternativas consideradas**:
- Não adicionar testes: rejeitado porque a spec exige verificação e há contratos de README existentes que quebrariam.
- Testar por código de produção: rejeitado porque não há código de produção novo; a verificação é sobre o README e as regras documentadas.

## R8 — Comprovação de não disrupção

**Decisão**: rodar `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B clean integration-test`; opcionalmente `mvn -B test "-Deda.verify.installed.jar=true"`. Conferir que `src/main/`, `pom.xml`, os 54 arquivos do procedimento, os 29 flags do catálogo e os templates gerados ficaram inalterados; as suítes de README existentes e a nova suíte devem passar.

**Rationale**: atende FR-017, FR-018 e FR-019; segue o fluxo de CI e o Princípio VI da constitution (validar reinstalação limpa antes de culpar o código).

**Alternativas consideradas**:
- Rodar apenas a nova suíte: rejeitado porque a spec exige que os cenários atuais continuem passando.
- Alterar o CI: rejeitado por mudança mínima e ausência de necessidade; os comandos já existem no workflow.

## Notas de consistência

- O procedimento empacotado usa o marcador textual `OPÇÕES`/`OPÇÕES DO ARCHETYPE`, não o número do item; por isso a renumeração do README não altera o procedimento.
- O README é documentação e não fonte de execução do procedimento; nenhuma alteração em `src/main` é necessária.
- Não há `[NEEDS CLARIFICATION]` pendente neste plano.

## Fontes

`.specify/memory/constitution.md`; `spec.md`; `README.md`; `pom.xml`; `.github/workflows/ci.yml`; `specs/037-auditoria-das-03-fases-de-processamento/plan.md`; `specs/037-auditoria-das-03-fases-de-processamento/research.md`; `src/test/archetype-post-generate/SpecFlagOptionsContractTest.groovy`; `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy`; `src/test/groovy/run-archetype-post-generate-tests.groovy`; `src/main/resources/llm-maven-flags-inference/`.
