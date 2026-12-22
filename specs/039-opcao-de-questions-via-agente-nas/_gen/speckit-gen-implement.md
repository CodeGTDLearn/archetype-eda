/speckit.implement

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📊 PROGRESSO · TASKS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tasks: C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261222-141830\specs\039-opcao-de-questions-via-agente-nas\tasks.md (lista de tarefas e estado de conclusão)
Modo: FASEADO (0 de 5 fases de feature — etapas fechadas de uma funcionalidade — concluídas)
Fase inicial desta execução: Fase 1 — Tipos de prompt e renumeração no README.md (arquivo de documentação do projeto) (Phase 3 — fase 3 no arquivo de tarefas)

1. Contexto da feature
Feature: 039-opcao-de-questions-via-agente-nas
Plan: C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261222-141830\specs\039-opcao-de-questions-via-agente-nas\plan.md (documento do plano técnico da funcionalidade)
Spec: C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261222-141830\specs\039-opcao-de-questions-via-agente-nas\spec.md (documento da especificação da funcionalidade)
Tasks: C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261222-141830\specs\039-opcao-de-questions-via-agente-nas\tasks.md
Objetivo: Criar uma segunda opção de prompt (texto de instrução entregue ao agente de código — programa que lê instruções e executa tarefas) no README.md em que o agente pergunta cada opção do archetype (molde que gera um projeto de aplicação a partir de um comando) ao usuário e monta um segundo fragmento velado (trecho de texto preparado sem exibição automática), mantendo o tipo 1 (prompt com as opções do archetype já escritas no texto) e o comportamento atual sem disrupção (sem interromper o funcionamento existente).

2. Ordem de parada
- Setup (etapa de preparação inicial) e Foundational (etapa de base obrigatória): pré-requisito, sem parada.
- Fases de feature (parar após cada uma):
  1. Fase 1 — Tipos de prompt e renumeração no README.md → Phase 3 · pendente
  2. Fase 2 — Prompt curto do tipo interativo e origem da lista de opções → Phase 4 · pendente
  3. Fase 3 — Coleta interativa das opções do archetype → Phase 5 · pendente
  4. Fase 4 — Segundo fragmento velado e soma dos dois fragmentos → Phase 6 · pendente
  5. Fase 5 — Conferência final e prova de não disrupção → Phase 7 · pendente
- Polish (etapa final de acabamento e revisão): executar após a última fase de feature, sem parada.
- Fonte da ordem, das dependências e dos testes: "Mapa de fases" (bloco PHASE-MAP v1, que liga cada fase da funcionalidade às fases de tarefa) do tasks.md.
- Em divergência entre este texto e o tasks.md, prevalece o tasks.md.

3. Protocolo de execução por fase
FORMATO DAS MENSAGENS
- Toda mensagem ao usuário usa a caixa de 43 `━`, com `<ÍCONE> <CATEGORIA> · <TÍTULO>` e a mensagem dentro.
- Imprima sem cercas (marcas que abrem e fecham um bloco de código, como três crases), com uma linha em branco antes e depois.
- Listas de itens são sempre verticalizadas, um item por linha; nunca inline (na mesma linha).
- Subitens de um rótulo usam três espaços e `-`.
- Ícones por categoria: `🎯` FASE · `🧭` ETAPA · `📋` RELATÓRIO · `✅` FIM · `⏸️` PARADA · `❌` ERRO · `⚠️` AVISO · `❓` PERGUNTA · `📊` PROGRESSO · `🚀` EXECUÇÃO · `🏁` RESULTADO.

GATE DE PARADA (verificação obrigatória antes de continuar)
- Leia o PHASE-MAP v1 antes de executar.
- Execute somente a fase atual.
- Não execute a próxima fase sem a resposta da pergunta.
- Antes de iniciar a fase: confirme que as dependências estão concluídas; se não, imprima `PARADA · DEPENDÊNCIA PENDENTE` e pare.
- Ao iniciar, imprima a caixa de início: `ETAPA · SETUP`, `ETAPA · FOUNDATIONAL`, `FASE <N> · <NOME>` ou `ETAPA · POLISH`.
- Implemente somente as tarefas `[ ]` da fase e marque como [X] cada tarefa concluída no tasks.md.
- Ao concluir a fase: confira que não sobrou tarefa [ ] e rode os testes indicados na coluna Testes.
- Se sobrar tarefa: imprima `PARADA · TAREFA PENDENTE` e pare; não pergunte sobre a próxima fase.
- Se o teste falhar: imprima `PARADA · TESTE FALHOU` e pare; não pergunte sobre a próxima fase.
- Imprima a caixa de conclusão `FASE <N> · <NOME>` com `✅ Concluída: <resumo em 1 frase>.`; derive o resumo das tarefas concluídas e do resultado dos testes; não invente.
- Imprima `RELATÓRIO · FASE <N>` com tarefas, testes e arquivos.
- Após cada fase de feature com próxima fase, conte no tasks.md as fases de feature com todas as tarefas [X] (`X` concluídas de `TOTAL`) e chame a ferramenta question (ferramenta de pergunta com opções para o usuário) uma única vez:
  - header: `Próxima fase`
  - question: `Fase <N> — <nome> concluída - OK.` + quebra de linha + `Fase <N+1> — <nome>? Escolha uma opção.` + quebra de linha + BLOCO DE HISTÓRICO + quebra de linha + `Fases concluídas: <X> de <TOTAL>`
  - BLOCO DE HISTÓRICO: uma linha por fase de feature, na ordem do PHASE-MAP v1 do tasks.md, no formato `<N> <marcador> <nome>`, com `<N>` alinhado à direita em 2 colunas; e uma linha final `   <marcador> Polish`. Marcadores: `✅` fase com todas as tarefas [X]; `↪️` fase que será executada a seguir; `⏳` nas demais. Recalcule do tasks.md a cada pergunta; sem data, commit, teste ou arquivo. Exemplo de 3 fases: ` 1 ✅ <nome>`, ` 2 ↪️ <nome>`, ` 3 ⏳ <nome>`, `   ⏳ Polish`.
  - Expanda o histórico; nunca imprima o nome do bloco.
  - options:
    - `Prosseguir` — `Executar a próxima fase agora.`
    - `Prosseguir até o final` — `Executar todas as fases restantes sem pedir confirmação.`
    - `Encerrar aqui` — `Encerrar a execução aqui.`
- Se a resposta for `Prosseguir até o final`: execute a próxima fase de feature e todas as seguintes ainda pendentes, na ordem do tasks.md, sem chamar a pergunta de próxima fase; após cada `RELATÓRIO · FASE <N>`, recalcule do tasks.md o bloco de histórico e reimprima-o na caixa `PROGRESSO · FASES`, com a fase concluída em `✅`, a próxima em `↪️`, as demais em `⏳`, a linha final do Polish e `Fases concluídas: <X> de <TOTAL>`; na última fase de feature, nessa mesma reimpressão, use todas as fases em `✅` e o Polish em `↪️`, antes de `ETAPA · POLISH`.
- Se a ferramenta question não existir: imprima o fallback (resposta alternativa em texto para quando a ferramenta não está disponível) abaixo e encerre o turno.
- Se a resposta não for `Prosseguir`, `Prosseguir até o final` nem `Encerrar aqui`, e também não for `1`, `2` ou `3`: imprima `ERRO · RESPOSTA INVÁLIDA`; repita a pergunta uma vez; se continuar inválida, execute o GATE DE SNAPSHOT (registro do estado atual do projeto, como uma foto) da seção 6 e imprima `FIM · EXECUÇÃO ENCERRADA` com o resumo.
- Sem próxima fase de feature: imprima `ETAPA · POLISH`, execute o Polish, reimprima `PROGRESSO · FASES` com todas as fases de feature e a linha final do Polish em `✅` e `Fases concluídas: <X> de <TOTAL>`, execute o GATE DE SNAPSHOT da seção 6 e finalize com `FIM · FASES CONCLUÍDAS`.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
❓ PERGUNTA · PRÓXIMA FASE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Fase <N> — <nome> concluída - OK.
Fase <N+1> — <nome>? Escolha uma opção.
<histórico: uma linha por fase, no formato <N> <marcador> <nome>; Polish no final>
Fases concluídas: <X> de <TOTAL>

  [1] Prosseguir — executar a próxima fase.
  [2] Prosseguir até o final — executar todas as fases restantes sem perguntar.
  [3] Encerrar aqui.

Responda apenas com 1, 2 ou 3: _

MODELOS DE MENSAGEM (não imprima esta lista; use o modelo no momento indicado)
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🧭 ETAPA · SETUP
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando o Setup.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🧭 ETAPA · FOUNDATIONAL
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando o Foundational.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🎯 FASE <N> · <NOME>
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando a Fase <N> — <nome>.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🎯 FASE <N> · <NOME>
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
✅ Concluída: <resumo em 1 frase>.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📋 RELATÓRIO · FASE <N>
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
➡️ Tarefas: <X>/<Y> concluídas.
➡️ Testes: <comando> — <resultado>.
➡️ Arquivos:
   - <arquivo 1>;
   - <arquivo 2>;
   - <arquivo 3>.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🧭 ETAPA · POLISH
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando o Polish.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
✅ FIM · FASES CONCLUÍDAS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Todas as fases de feature e o Polish foram concluídos.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
⏸️ PARADA · DEPENDÊNCIA PENDENTE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
A Fase <X> depende da Fase <Y>, que não está concluída.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
⏸️ PARADA · TAREFA PENDENTE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
A Fase <N> ainda tem tarefas [ ].

Conclua ou reabra a fase antes de seguir.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
⏸️ PARADA · TESTE FALHOU
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
O teste <...> falhou na Fase <N>.

Corrija antes de seguir.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
❌ ERRO · RESPOSTA INVÁLIDA
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Responda apenas com 1 (Prosseguir), 2 (Prosseguir até o final) ou 3 (Encerrar).

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
✅ FIM · EXECUÇÃO ENCERRADA
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Resumo das fases concluídas:
- <fase>

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📊 PROGRESSO · FASES
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
<histórico: uma linha por fase de feature no formato `<N> <marcador> <nome>`, com `<N>` alinhado à direita em 2 colunas; `✅` concluída, `↪️` próxima, `⏳` demais e indeterminada; e a linha final `   <marcador> Polish`>
Fases concluídas: <X> de <TOTAL>

4. Convenções do projeto para a implementação
- Estrutura e caminhos: projeto único na raiz do repositório atual; documentação em `README.md` e `specs/039-opcao-de-questions-via-agente-nas/`; código e testes em `src/main/...` e `src/test/...`; a mudança fica restrita a `README.md`, aos testes em `src/test/archetype-post-generate/`, ao runner `src/test/groovy/run-archetype-post-generate-tests.groovy` (executor de testes) e aos documentos da feature; `pom.xml` (arquivo de configuração do Maven — ferramenta que compila, testa e empacota projetos escritos em Java — linguagem de programação), `src/main/` e `archetype-resources/` não são alterados.
- Build (processo de compilar, testar e empacotar o artefato — resultado gerado): `mvn -B clean test` (comando do Maven que apaga resultados antigos e executa os testes sem interação); `mvn -B clean install "-Darchetype.test.skip=true"`; `mvn -B clean integration-test`; verificação opcional do JAR (Java ARchive — arquivo empacotado que reúne o artefato e seus recursos) instalado com `mvn -B test "-Deda.verify.installed.jar=true"`.
- Testes: testes de contrato (testes automatizados que leem o README.md e conferem regras fixas do texto) com as suítes `PromptTypeContractTest.groovy` (nova), `SpecFlagOptionsContractTest.groovy` e `ReadmeConsistencyTest.groovy`; todas as suítes atuais e a nova devem passar; 54 arquivos e 29 flags (opções que ligam ou desligam uma capacidade do projeto gerado) preservados, com o catálogo (lista de flags e valores padrão) inalterado.
- Lint: não identificado.
- Framework de testes: JUnit 4.13.2 (biblioteca de testes automatizados para Java), usado apenas nos testes, e suítes em Groovy 4.0.28 (linguagem de script usada nos testes e em scripts do build) executadas pelo runner `src/test/groovy/run-archetype-post-generate-tests.groovy`; sem framework novo.
- Nomes e módulos: artefato Maven `eda-archetype`, empacotamento `maven-archetype`; a nova suíte segue o padrão `*ContractTest.groovy`; não criar nomes ou módulos novos.
- CI: CI (Continuous Integration — integração contínua: execução automática do build e dos testes) no GitHub Actions (serviço de automação do GitHub, plataforma que hospeda o repositório) em `windows-latest` (versão mais recente do Windows no serviço) com JDK 21 Zulu (Java Development Kit — conjunto de ferramentas para programar e executar em Java); três passos: `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`.
- Fontes: `spec.md`, `plan.md`, `tasks.md`, `data-model.md`, `contracts/`, `research.md`, `quickstart.md`, `.specify/memory/constitution.md`, `.specify/templates/tasks-template.md`, `pom.xml`, `.github/workflows/ci.yml`, `README.md`; não há `AGENTS.md` (arquivo de orientações para agentes) na raiz do repositório.

5. Metadiretrizes para o Implement (não são requisitos do produto)
- Leia tasks.md, plan.md, spec.md e a constitution (constituição do projeto: documento com os princípios obrigatórios).
- Siga o "Mapa de fases" e as dependências do tasks.md.
- Implemente por fase, na ordem do tasks.md; pare entre fases até o usuário escolher `Prosseguir até o final`; a partir dessa escolha, siga sem perguntar.
- Respeite os testes indicados na coluna Testes; TDD (Test-Driven Development — desenvolvimento guiado por testes: escrever o teste antes do código) quando a spec, o plano ou a constitution exigirem.
- Não invente escopo; derive tudo da spec, do plano e do tasks.
- Marque [X] ao concluir cada tarefa.
- Imprima o relatório da fase no bloco `RELATÓRIO · FASE <N>`; não use texto solto.
- Não execute o Polish antes da última fase de feature.

Critério de linguagem e didática (obrigatório):
- Leitor-alvo: estudante do 1º ano de Engenharia da Computação que não conhece o projeto; profissional recém-chegado à empresa; pessoa sem experiência em engenharia de software.
- Use linguagem simples, direta e objetiva; frases curtas; voz ativa.
- Explique cada termo técnico entre parênteses na primeira ocorrência, em linguagem popular e em uma frase.
- Não repita a explicação nas ocorrências seguintes; use o termo sem parênteses.
- Expanda cada sigla na primeira ocorrência.
- Inclua um exemplo curto em todo termo abstrato.
- Inclua a seção "Glossário" com a tabela Termo | Explicação simples | Onde aparece.
- A definição do glossário é a mesma da primeira ocorrência; o glossário é referência, não repetição no corpo.

Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Fase de feature | Etapa fechada de uma funcionalidade; neste texto, cada fase da entrega. | Progresso e seção 2 |
| Phase | Fase do arquivo de tarefas (tasks.md). | Progresso e seção 2 |
| README.md | Arquivo de documentação do projeto. | Progresso, seção 1 e seção 4 |
| tasks.md | Arquivo com a lista de tarefas e o estado de conclusão. | Progresso, seção 1 e seção 4 |
| plan.md | Documento com o plano técnico da funcionalidade. | Seção 1 |
| spec.md | Documento com a especificação da funcionalidade. | Seção 1 |
| prompt | Texto de instrução entregue ao agente de código. | Seção 1 |
| agente de código | Programa que lê instruções e executa tarefas. | Seção 1 |
| archetype | Molde que gera um projeto de aplicação a partir de um comando. | Seção 1 |
| segundo fragmento velado | Trecho de texto preparado sem exibição automática. | Seção 1 |
| tipo 1 | Prompt com as opções do archetype já escritas no texto. | Seção 1 |
| disrupção | Interrupção ou alteração do funcionamento existente. | Seção 1 |
| Setup | Etapa de preparação inicial. | Seção 2 |
| Foundational | Etapa de base obrigatória. | Seção 2 |
| Polish | Etapa final de acabamento e revisão. | Seção 2 |
| Mapa de fases / PHASE-MAP v1 | Bloco que liga cada fase da funcionalidade às fases de tarefa. | Seção 2 |
| gate | Verificação obrigatória antes de continuar. | Seção 3 |
| cercas | Marcas que abrem e fecham um bloco de código, como três crases. | Seção 3 |
| inline | Na mesma linha. | Seção 3 |
| ferramenta question | Ferramenta de pergunta com opções para o usuário. | Seção 3 |
| fallback | Resposta alternativa em texto para quando a ferramenta não está disponível. | Seção 3 |
| snapshot | Registro do estado atual do projeto, como uma foto. | Seções 3 e 6 |
| Maven | Ferramenta que compila, testa e empacota projetos escritos em Java. | Seção 4 |
| Java | Linguagem de programação. | Seção 4 |
| runner | Executor de testes. | Seção 4 |
| pom.xml | Arquivo de configuração do Maven. | Seção 4 |
| build | Processo de compilar, testar e empacotar o artefato. | Seção 4 |
| artefato | Resultado gerado pelo build. | Seção 4 |
| JAR | Java ARchive — arquivo empacotado que reúne o artefato e seus recursos. | Seção 4 |
| testes de contrato | Testes automatizados que leem o README.md e conferem regras fixas do texto. | Seção 4 |
| flags | Opções que ligam ou desligam uma capacidade do projeto gerado. | Seção 4 |
| catálogo | Lista de flags e valores padrão. | Seção 4 |
| JUnit | Biblioteca de testes automatizados para Java. | Seção 4 |
| Groovy | Linguagem de script usada nos testes e em scripts do build. | Seção 4 |
| CI | Continuous Integration — integração contínua: execução automática do build e dos testes. | Seção 4 |
| GitHub Actions | Serviço de automação do GitHub, plataforma que hospeda o repositório. | Seção 4 |
| windows-latest | Versão mais recente do Windows no serviço de automação. | Seção 4 |
| JDK | Java Development Kit — conjunto de ferramentas para programar e executar em Java. | Seção 4 |
| constitution | Constituição do projeto: documento com os princípios obrigatórios. | Seção 5 |
| TDD | Test-Driven Development — desenvolvimento guiado por testes: escrever o teste antes do código. | Seção 5 |
| hook | Gancho automático: comando executado pelo sistema em momento definido. | Seção 6 |
| Spec Kit | Conjunto de comandos que ampliam o fluxo de trabalho. | Seção 6 |
| Git | Sistema que guarda o histórico de versões do projeto. | Seção 6 |
| AGENTS.md | Arquivo de orientações para agentes, ausente na raiz do repositório. | Seção 4 |

6. Gate de Snapshot (obrigatório; não é fase)
- Execute este gate como última etapa, depois de todas as tarefas e do Polish (quando houver), e antes de qualquer `FIM`.
- Leia `.specify/extensions.yml` (arquivo de configuração de extensões do Spec Kit) e localize `hooks.after_implement` (hooks — ganchos automáticos: comandos executados pelo sistema em momentos definidos).
- Descarte `enabled: false` (desativado); trate `optional` (opcional) ausente como `true` (verdadeiro); ignore hook com `condition` (condição) não vazia.
- Sem hook executável: imprima `⚠️ AVISO · SNAPSHOT NÃO APLICÁVEL` e vá para o `FIM`.
- Para cada hook obrigatório (`optional: false`), imprima e execute de verdade:
  ## Extension Hooks
  **Automatic Hook**: <extension>
  Executing: `/<command>`
  EXECUTE_COMMAND: <command>
- Aguarde o término. Se falhar: imprima `⏸️ PARADA · HOOK FALHOU` e pare; não imprima `FIM`.
- Se o hook terminar com sucesso: imprima `🏁 RESULTADO · SNAPSHOT CONCLUÍDO` e a saída de `git log -1 --oneline` (Git — sistema que guarda o histórico de versões do projeto — mostra a última alteração salva em uma linha).
- Hook opcional (`optional: true`): para cada hook opcional, chame a ferramenta `question` uma única vez:
  - header: `Hook opcional`
  - question: `Executar o hook opcional <command>?`
  - options: `Executar` — `Executar o hook agora.`; `Ignorar` — `Seguir para o FIM sem executar.`
- Sem a ferramenta `question`: imprima o bloco abaixo e encerre o turno; retome após a resposta.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
❓ PERGUNTA · HOOK OPCIONAL
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Executar o hook opcional <command>?

  [1] Executar
  [2] Ignorar

Responda apenas com 1 ou 2: _

- Se `Executar` ou `1`: execute o hook, aguarde o término e trate falha como `⏸️ PARADA · HOOK FALHOU`; em sucesso, imprima `🏁 RESULTADO · SNAPSHOT CONCLUÍDO` e a saída de `git log -1 --oneline`; depois siga para o `FIM`.
- Se `Ignorar` ou `2`: siga para o `FIM`.
