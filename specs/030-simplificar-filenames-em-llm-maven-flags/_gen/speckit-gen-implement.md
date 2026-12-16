/speckit.implement

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📊 PROGRESSO · TASKS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tasks: specs/030-simplificar-filenames-em-llm-maven-flags/tasks.md
Modo: FASEADO (0 de 4 fases de feature concluídas)
Fase inicial desta execução: Fase 1 — Renomear os arquivos e atualizar mapa e testes (Phase 3)

1. Contexto da feature
Feature: Nomes Curtos para as Quatro Referências Normativas do Procedimento Empacotado
Plan: specs/030-simplificar-filenames-em-llm-maven-flags/plan.md
Spec: specs/030-simplificar-filenames-em-llm-maven-flags/spec.md
Tasks: specs/030-simplificar-filenames-em-llm-maven-flags/tasks.md
Objetivo: Encurtar os nomes das quatro referências normativas da quinta subpasta do procedimento empacotado e atualizar todas as referências do trajeto, sem mudar o conteúdo normativo, as contagens nem o comportamento de geração.

2. Ordem de parada
- Setup e Foundational: pré-requisito, sem parada.
- Fases de feature (parar após cada uma):
  1. Fase 1 — Renomear os arquivos e atualizar mapa e testes → Phase 3 · pendente
  2. Fase 2 — Atualizar as mensagens de parada → Phase 4 · pendente
  3. Fase 3 — Atualizar as referências cruzadas do procedimento → Phase 5 · pendente
  4. Fase 4 — Atualizar as referências históricas em specs → Phase 6 · pendente
- Polish: executar após a última fase de feature, sem parada.
- Fonte da ordem, das dependências e dos testes: "Mapa de fases" do tasks.md.
- Em divergência entre este texto e o tasks.md, prevalece o tasks.md.

FORMATO DAS MENSAGENS
- Toda mensagem ao usuário usa a caixa de 43 `━`, com o ícone correspondente, a categoria e o título, e a mensagem dentro.
- Imprima sem cercas, com uma linha em branco antes e depois.
- Listas de itens são sempre verticalizadas, um item por linha; nunca inline.
- Subitens de um rótulo usam três espaços e `-`.
- Ícones por categoria: `🎯` FASE · `🧭` ETAPA · `📋` RELATÓRIO · `✅` FIM · `⏸️` PARADA · `❌` ERRO · `⚠️` AVISO · `❓` PERGUNTA · `📊` PROGRESSO · `🚀` EXECUÇÃO · `🏁` RESULTADO.

3. Protocolo de execução por fase
GATE DE PARADA
- Leia o PHASE-MAP v1 antes de executar.
- Execute somente a fase atual.
- Não execute a próxima fase sem a resposta da pergunta.
- Antes da primeira fase de feature, execute as tarefas [ ] de Setup (T001 a T003) e Foundational (T004 a T008), sem parada. Se estiverem concluídas, pule.
- Antes de iniciar cada fase de feature: confirme que as dependências estão concluídas; se não, imprima `PARADA · DEPENDÊNCIA PENDENTE` e pare.
- Ao iniciar, imprima a caixa de início: `ETAPA · SETUP`, `ETAPA · FOUNDATIONAL`, `FASE 1 · RENOMEAR OS ARQUIVOS E ATUALIZAR MAPA E TESTES`, `FASE 2 · ATUALIZAR AS MENSAGENS DE PARADA`, `FASE 3 · ATUALIZAR AS REFERÊNCIAS CRUZADAS DO PROCEDIMENTO` ou `FASE 4 · ATUALIZAR AS REFERÊNCIAS HISTÓRICAS EM SPECS`.
- Implemente somente as tarefas [ ] da fase e marque como [X] cada tarefa concluída no tasks.md.
- Ao concluir a fase: confira que não sobrou tarefa [ ] e rode os testes indicados na coluna Testes.
- Se sobrar tarefa: imprima `PARADA · TAREFA PENDENTE` e pare; não pergunte sobre a próxima fase.
- Se o teste falhar: imprima `PARADA · TESTE FALHOU` e pare; não pergunte sobre a próxima fase.
- Imprima a caixa de conclusão `FASE 1 · RENOMEAR OS ARQUIVOS E ATUALIZAR MAPA E TESTES` com `✅ Concluída: resumo em uma frase derivado das tarefas concluídas e do resultado dos testes.`; não invente.
- Imprima `RELATÓRIO · FASE 1` com tarefas, testes e arquivos.
- Após cada fase de feature com próxima fase, conte no tasks.md as fases de feature com todas as tarefas [X] (X concluídas de 4) e chame a ferramenta question uma única vez:
  - header: `Próxima fase`
  - question: `Fase 1 — Renomear os arquivos e atualizar mapa e testes concluída - OK.` + quebra de linha + `Fase 2 — Atualizar as mensagens de parada? Escolha uma opção.` + quebra de linha + histórico + quebra de linha + `Fases concluídas: 1 de 4`
  - histórico: uma linha por fase de feature, na ordem do PHASE-MAP v1, no formato `<N> <marcador> <nome>`, com N alinhado à direita em 2 colunas; e a linha final `   <marcador> Polish`.
    - Após a Fase 1: ` 1 ✅ Renomear os arquivos e atualizar mapa e testes`, ` 2 ↪️ Atualizar as mensagens de parada`, ` 3 ⏳ Atualizar as referências cruzadas do procedimento`, ` 4 ⏳ Atualizar as referências históricas em specs`, `   ⏳ Polish`.
    - Recalcule os marcadores e o número da próxima fase do tasks.md a cada pergunta; use a mesma caixa para as Fases 2, 3 e 4.
  - options:
    - `Prosseguir` — `Executar a próxima fase agora.`
    - `Prosseguir até o final` — `Executar todas as fases restantes sem pedir confirmação.`
    - `Encerrar aqui` — `Encerrar a execução aqui.`
- Se a resposta for `Prosseguir até o final`: execute a próxima fase de feature e todas as seguintes ainda pendentes, na ordem do tasks.md, sem chamar a pergunta de próxima fase; após cada relatório de fase (`RELATÓRIO · FASE 2`, `RELATÓRIO · FASE 3` e `RELATÓRIO · FASE 4`), recalcule do tasks.md o bloco de histórico e reimprima-o na caixa `PROGRESSO · FASES`, com a fase concluída em `✅`, a próxima em `↪️`, as demais em `⏳`, a linha final do Polish e o número de fases concluídas de 4; na última fase de feature, nessa mesma reimpressão, use todas as fases em `✅` e o Polish em `↪️`, antes de `ETAPA · POLISH`.
- Se a ferramenta question não existir: imprima o fallback abaixo e encerre o turno.
- Se a resposta não for `Prosseguir`, `Prosseguir até o final` nem `Encerrar aqui`, e também não for `1`, `2` ou `3`: imprima `ERRO · RESPOSTA INVÁLIDA`; repita a pergunta uma vez; se continuar inválida, execute o GATE DE SNAPSHOT da seção 6 e imprima `FIM · EXECUÇÃO ENCERRADA` com o resumo.
- Sem próxima fase de feature: imprima `ETAPA · POLISH`, execute o Polish, reimprima `PROGRESSO · FASES` com todas as fases de feature e a linha final do Polish em `✅` e `Fases concluídas: 4 de 4`, execute o GATE DE SNAPSHOT da seção 6 e finalize com `FIM · FASES CONCLUÍDAS`.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
❓ PERGUNTA · PRÓXIMA FASE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Fase 1 — Renomear os arquivos e atualizar mapa e testes concluída - OK.
Fase 2 — Atualizar as mensagens de parada? Escolha uma opção.
 1 ✅ Renomear os arquivos e atualizar mapa e testes
 2 ↪️ Atualizar as mensagens de parada
 3 ⏳ Atualizar as referências cruzadas do procedimento
 4 ⏳ Atualizar as referências históricas em specs
   ⏳ Polish
Fases concluídas: 1 de 4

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
🎯 FASE 1 · RENOMEAR OS ARQUIVOS E ATUALIZAR MAPA E TESTES
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando a Fase 1 — Renomear os arquivos e atualizar mapa e testes.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🎯 FASE 1 · RENOMEAR OS ARQUIVOS E ATUALIZAR MAPA E TESTES
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
✅ Concluída: resumo em uma frase derivado das tarefas concluídas e do resultado dos testes.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📋 RELATÓRIO · FASE 1
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
➡️ Tarefas: informe quantas foram concluídas e o total.
➡️ Testes: informe o comando e o resultado.
➡️ Arquivos:
   - lista vertical com os arquivos alterados.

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
A Fase indicada depende de uma fase que não está concluída.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
⏸️ PARADA · TAREFA PENDENTE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
A fase atual ainda tem tarefas [ ].

Conclua ou reabra a fase antes de seguir.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
⏸️ PARADA · TESTE FALHOU
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
O teste indicado falhou na fase atual.

Corrija antes de seguir.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
❌ ERRO · RESPOSTA INVÁLIDA
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Responda apenas com 1 (Prosseguir), 2 (Prosseguir até o final) ou 3 (Encerrar).

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
✅ FIM · EXECUÇÃO ENCERRADA
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Resumo das fases concluídas:
- lista vertical das fases concluídas.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📊 PROGRESSO · FASES
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
 1 ✅ Renomear os arquivos e atualizar mapa e testes
 2 ✅ Atualizar as mensagens de parada
 3 ✅ Atualizar as referências cruzadas do procedimento
 4 ✅ Atualizar as referências históricas em specs
   ✅ Polish
Fases concluídas: 4 de 4

4. Convenções do projeto para a implementação
- Estrutura e caminhos: o procedimento fica em `src/main/resources/llm-maven-flags-inference/`, com cinco subpastas e distribuição 2/8/10/6/4; as três suítes ficam em `src/test/archetype-post-generate/`; as specs históricas ficam em `specs/017-recompose-procedure-files/` e `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/`.
- Build: `mvn clean test` como baseline; no fim, `mvn clean install -Darchetype.test.skip=true`. Não executar `mvn clean integration-test`.
- Testes: suítes Groovy na fase `test` via `run-archetype-post-generate-tests.groovy`; JUnit 4.13.2; não há lint local. A Fase 1 atualiza 4 linhas em cada uma das três suítes, totalizando 12 linhas.
- Lint: não identificado; o projeto não tem lint local.
- Framework de testes: suítes Groovy próprias e JUnit 4.13.2 nos módulos gerados.
- Nomes e módulos: nomes em kebab-case, numeral de dois dígitos e extensão `.md` ou `.json`; nenhum módulo novo é criado.
- CI: GitHub Actions em `windows-latest` com JDK 21; `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Nesta feature, as fixtures de integração não são executadas.
- Fontes: `specs/030-simplificar-filenames-em-llm-maven-flags/plan.md`; `spec.md`; `tasks.md`; `data-model.md`; `contracts/rename-manifest.md`; `research.md`; `quickstart.md`; `.specify/memory/constitution.md`; `.specify/templates/tasks-template.md`; `pom.xml`; `README.md`; `.github/workflows/ci.yml`.

5. Metadiretrizes para o Implement (não são requisitos do produto)
- Leia tasks.md, plan.md, spec.md e a constitution.
- Siga o "Mapa de fases" e as dependências do tasks.md.
- Implemente por fase, na ordem do tasks.md; pare entre fases até o usuário escolher `Prosseguir até o final`; a partir dessa escolha, siga sem perguntar.
- Respeite os testes indicados na coluna Testes; não há TDD nesta feature.
- Não invente escopo; derive tudo da spec, do plano e do tasks.
- Marque [X] ao concluir cada tarefa.
- Imprima o relatório da fase no bloco `RELATÓRIO · FASE 1`, `RELATÓRIO · FASE 2`, `RELATÓRIO · FASE 3` ou `RELATÓRIO · FASE 4`; não use texto solto.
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
| Spec | Especificação da feature. | Contexto |
| Plan | Plano técnico da feature. | Contexto |
| Tasks | Lista de tarefas da feature. | Contexto |
| Fase | Etapa fechada da entrega, com resultado próprio. | Ordem de parada |
| User story | História de usuário; por exemplo, US1. | Ordem de parada |
| Prioridade | Ordem de importância; P1 é a mais alta. | Ordem de parada |
| Phase | Fase de tarefa do SpecKit; por exemplo, Phase 3. | Ordem de parada |
| PHASE-MAP | Tabela que liga cada fase da feature a uma fase de tarefa. | Protocolo |
| Setup | Fase de preparação do projeto. | Protocolo |
| Foundational | Fase de base que bloqueia as user stories. | Protocolo |
| Polish | Fase final de acabamento. | Protocolo |
| Task | Tarefa; unidade de trabalho do tasks.md. | Protocolo |
| [P] | Marca de tarefa paralelizável. | Protocolo |
| [USn] | Marca que liga a tarefa à user story n. | Protocolo |
| Checkpoint | Ponto de parada para validar uma fase. | Protocolo |
| TDD | Test-driven development; escrever o teste antes do código. | Protocolo |
| Teste | Verificação automática de um comportamento esperado. | Convenções |
| Suíte | Conjunto de testes. | Convenções |
| Fixture | Cenário de geração usado nos testes de integração. | Convenções |
| Build | Processo de compilar, testar e empacotar. | Convenções |
| Maven | Ferramenta que compila, testa e empacota o projeto. | Convenções |
| JAR | Arquivo empacotado que reúne o archetype e o procedimento. | Convenções |
| Groovy | Linguagem de script que roda na plataforma Java. | Convenções |
| JUnit | Biblioteca de testes para Java. | Convenções |
| Runner | Programa que executa as suítes. | Convenções |
| Lint | Análise automática de estilo e erros simples. | Convenções |
| CI | Integração contínua; execução automática dos testes a cada mudança. | Convenções |
| Markdown | Formato de texto simples com marcações leves. | Convenções |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Convenções |
| Contrato | JSON que descreve a entidade e os campos. | Convenções |
| Inventário | Lista completa e ordenada dos arquivos do procedimento. | Convenções |
| Trajeto | Conjunto de arquivos que citam os nomes do procedimento. | Convenções |
| Procedimento empacotado | Conjunto de instruções que o agente de código lê do JAR. | Convenções |
| Archetype | Molde que gera projetos de aplicação a partir de um modelo. | Convenções |
| Agente de código | Programa que lê o procedimento e executa a geração. | Convenções |
| Baseline | Estado atual dos testes antes da mudança. | Convenções |
| Template | Modelo de texto usado como base para gerar outro texto. | Convenções |
| Implement | Comando que executa as tarefas; por exemplo, `/speckit.implement`. | Protocolo |

6. Gate de Snapshot (obrigatório; não é fase)
- Execute este gate como última etapa, depois de todas as tarefas e do Polish (quando houver), e antes de qualquer `FIM`.
- Leia `.specify/extensions.yml` e localize `hooks.after_implement`.
- Descarte `enabled: false`; trate `optional` ausente como `true`; ignore hook com `condition` não vazia.
- Sem hook executável: imprima `⚠️ AVISO · SNAPSHOT NÃO APLICÁVEL` e vá para o `FIM`.
- Para o hook obrigatório (`optional: false`) `git` / `speckit.git.commit`, imprima e execute de verdade:
  ## Extension Hooks
  **Automatic Hook**: git
  Executing: `/speckit.git.commit`
  EXECUTE_COMMAND: speckit.git.commit
- Aguarde o término. Se falhar: imprima `⏸️ PARADA · HOOK FALHOU` e pare; não imprima `FIM`.
- Se o hook terminar com sucesso: imprima `🏁 RESULTADO · SNAPSHOT CONCLUÍDO` e a saída de `git log -1 --oneline`.
- Hook opcional (`optional: true`): para cada hook opcional, chame a ferramenta `question` uma única vez:
  - header: `Hook opcional`
  - question: `Executar o hook opcional?`
  - options: `Executar` — `Executar o hook agora.`; `Ignorar` — `Seguir para o FIM sem executar.`
- Sem a ferramenta `question`: imprima o bloco abaixo e encerre o turno; retome após a resposta.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
❓ PERGUNTA · HOOK OPCIONAL
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Executar o hook opcional?

  [1] Executar
  [2] Ignorar

Responda apenas com 1 ou 2: _

- Se `Executar` ou `1`: execute o hook, aguarde o término e trate falha como `⏸️ PARADA · HOOK FALHOU`; em sucesso, imprima `🏁 RESULTADO · SNAPSHOT CONCLUÍDO` e a saída de `git log -1 --oneline`; depois siga para o `FIM`.
- Se `Ignorar` ou `2`: siga para o `FIM`.
