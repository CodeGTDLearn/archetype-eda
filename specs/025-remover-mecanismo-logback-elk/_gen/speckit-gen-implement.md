/speckit.implement

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PROGRESSO · TASKS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tasks: specs/025-remover-mecanismo-logback-elk/tasks.md
Modo: FASEADO (0 de 5 fases de feature concluídas)
Fase inicial desta execução: Fase 1 — Artefatos Logback/ELK fora da árvore gerada (Phase 3)

1. Contexto da feature
Feature: Remoção do Suporte Logback/ELK do Archetype
Plan: specs/025-remover-mecanismo-logback-elk/plan.md
Spec: specs/025-remover-mecanismo-logback-elk/spec.md
Tasks: specs/025-remover-mecanismo-logback-elk/tasks.md
Objetivo: remover por completo o suporte a Logback/ELK (duas ferramentas de registro e visualização de logs) do archetype e deixar o tema log apenas como trabalho futuro.

2. Ordem de parada
- Setup (preparação: baseline e comandos) e Foundational (fundação: mapa da remoção e emenda da constitution): pré-requisito, sem parada.
- Fases de feature (feature = funcionalidade; aqui, cada etapa da remoção. Parar após cada uma):
  1. Fase 1 — Artefatos Logback/ELK fora da árvore gerada → Phase 3 · pendente
  2. Fase 2 — Flags e pós-processamento de log removidos → Phase 4 · pendente
  3. Fase 3 — Matriz de fixtures sem resíduos → Phase 5 · pendente
  4. Fase 4 — README técnico reconciliado → Phase 6 · pendente
  5. Fase 5 — Roadmap e log futuro → Phase 7 · pendente
- Polish (acabamento: validação final): executar após a última fase de feature, sem parada.
- Fonte da ordem, das dependências e dos testes: "Mapa de fases" do tasks.md.
- Em divergência entre este texto e o tasks.md, prevalece o tasks.md.

3. Protocolo de execução por fase
FORMATO DAS MENSAGENS
- Toda mensagem ao usuário usa a caixa de 43 `━`, com `CATEGORIA · TÍTULO` e a mensagem dentro.
- Imprima sem cercas, com uma linha em branco antes e depois.

GATE DE PARADA
- Leia o PHASE-MAP v1 (mapa de fases: tabela que liga cada fase da funcionalidade à fase de tarefas correspondente) antes de executar.
- Execute somente a fase atual.
- Não execute a próxima fase sem a resposta da pergunta.
- Antes de iniciar a fase: confirme que as dependências estão concluídas; se não, imprima `PARADA · DEPENDÊNCIA PENDENTE` e pare.
- Ao iniciar, imprima a caixa de início: `ETAPA · SETUP`, `ETAPA · FOUNDATIONAL`, `FASE <N> · <NOME>` ou `ETAPA · POLISH`.
- Implemente somente as tarefas `[ ]` da fase e marque como [X] cada tarefa concluída no tasks.md.
- Ao concluir a fase: confira que não sobrou tarefa [ ] e rode os testes indicados na coluna Testes.
- Imprima `RELATÓRIO · FASE <N>` com tarefas, testes e arquivos.
- Se sobrar tarefa: imprima `PARADA · TAREFA PENDENTE` e pare; não pergunte sobre a próxima fase.
- Se o teste falhar: imprima `PARADA · TESTE FALHOU` e pare; não pergunte sobre a próxima fase.
- Após cada fase de feature com próxima fase, conte no tasks.md as fases de feature com todas as tarefas [X] (`X` concluídas de `TOTAL`) e chame a ferramenta question uma única vez:
  - header: `Próxima fase`
  - question: `Fase <N> — <nome> concluída - OK.` + quebra de linha + `Fase <N+1> — <nome>? Escolha uma opção.` + quebra de linha + BLOCO DE HISTÓRICO + quebra de linha + `Fases concluídas: <X> de <TOTAL>`
  - BLOCO DE HISTÓRICO: uma linha por fase de feature, na ordem do PHASE-MAP v1 do tasks.md, no formato `<N> <marcador> <nome>`, com `<N>` alinhado à direita em 2 colunas; e uma linha final `   <marcador> Polish`. Marcadores: `✅` fase com todas as tarefas [X]; `↪️` fase que será executada a seguir; `⏳` nas demais. Recalcule do tasks.md a cada pergunta; sem data, commit, teste ou arquivo. Exemplo de 3 fases: ` 1 ✅ <nome>`, ` 2 ↪️ <nome>`, ` 3 ⏳ <nome>`, `   ⏳ Polish`.
  - Expanda o histórico; nunca imprima o nome do bloco.
  - options:
    - `Prosseguir` — `Executar a próxima fase agora.`
    - `Prosseguir até o final` — `Executar todas as fases restantes sem pedir confirmação.`
    - `Encerrar aqui` — `Encerrar a execução aqui.`
- Se a ferramenta question não existir: imprima o fallback abaixo e encerre o turno.
- Se a resposta não for `Prosseguir`, `Prosseguir até o final` nem `Encerrar aqui`, e também não for `1`, `2` ou `3`: imprima `ERRO · RESPOSTA INVÁLIDA`; repita a pergunta uma vez; se continuar inválida, execute o GATE DE SNAPSHOT da seção 6 e imprima `FIM · EXECUÇÃO ENCERRADA` com o resumo.
- Sem próxima fase de feature: imprima `ETAPA · POLISH`, execute o Polish, execute o GATE DE SNAPSHOT da seção 6 e finalize com `FIM · FASES CONCLUÍDAS`.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PRÓXIMA FASE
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
ETAPA · SETUP
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando o Setup.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
ETAPA · FOUNDATIONAL
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando o Foundational.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
FASE <N> · <NOME>
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando a Fase <N> — <nome>.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
RELATÓRIO · FASE <N>
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tarefas: <X>/<Y> concluídas.
Testes: <comando> — <resultado>.
Arquivos: <lista>.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
ETAPA · POLISH
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando o Polish.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
FIM · FASES CONCLUÍDAS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Todas as fases de feature e o Polish foram concluídos.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PARADA · DEPENDÊNCIA PENDENTE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
A Fase <X> depende da Fase <Y>, que não está concluída.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PARADA · TAREFA PENDENTE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
A Fase <N> ainda tem tarefas [ ].

Conclua ou reabra a fase antes de seguir.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PARADA · TESTE FALHOU
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
O teste <...> falhou na Fase <N>.

Corrija antes de seguir.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
ERRO · RESPOSTA INVÁLIDA
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Responda apenas com 1 (Prosseguir), 2 (Prosseguir até o final) ou 3 (Encerrar).

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
FIM · EXECUÇÃO ENCERRADA
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Resumo das fases concluídas:
- <fase>

4. Convenções do projeto para a implementação
- Estrutura e caminhos: módulo Maven único (módulo = unidade de build com um `pom.xml`) na raiz do repositório. Recursos ficam em `src/main/groovy/`, `src/main/resources/META-INF/` (catálogo de flags, filesets e pós-processador), `src/main/resources/archetype-resources/` (árvore copiada para o projeto gerado) e `src/main/resources/llm-maven-flags-inference/`. Os testes ficam em `src/test/archetype-post-generate/`, `src/test/groovy/` e `src/test/resources/projects/`.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` (Maven = ferramenta que compila e empacota projetos Java; `-B` = modo não interativo).
- Testes: `mvn -B test` roda as suítes unitárias; `mvn -B clean integration-test` gera os projetos das fixtures; `mvn -B test "-Deda.verify.installed.jar=true"` confere o artefato instalado (JAR = arquivo único com classes e recursos).
- Lint: não identificado; o projeto não tem lint local e a spec registra que a verificação é o build mais as suítes.
- Framework de testes: suítes Groovy (Groovy = linguagem de script que roda dentro do Maven) executadas pelo runner `src/test/groovy/run-archetype-post-generate-tests.groovy` na fase `test`; JUnit 4.13.2 (JUnit = biblioteca de testes Java) em escopo de teste; fixtures (fixture = cenário pronto que gera um módulo e confere o resultado) do `maven-archetype-plugin`.
- Nomes e módulos: `com.eda-archetype:eda-archetype:0.0.1-SNAPSHOT`, `packaging=maven-archetype`; os fragmentos (fragmento = pedaço de script que o pós-processador monta em um arquivo só) seguem `property-<NN>-*`, `fileset-<NN>-*`, `variables-<NN>-*`, `snippet-<NN>-*`, `body-<NN>-*` e `generator-<NN>-*`.
- CI: `.github/workflows/ci.yml` roda em `windows-latest` com JDK 21 (CI = integração contínua, execução automática a cada envio; JDK = kit de desenvolvimento Java) e repete os três comandos de build e teste.
- Fontes: `pom.xml`, `.github/workflows/ci.yml`, `README.md`, `AGENTS.md`, `.specify/memory/constitution.md` e os arquivos da feature em `specs/025-remover-mecanismo-logback-elk/` (`plan.md`, `spec.md`, `tasks.md`, `quickstart.md`).

5. Metadiretrizes para o Implement (não são requisitos do produto)
- Leia tasks.md, plan.md, spec.md e a constitution.
- Siga o "Mapa de fases" e as dependências do tasks.md.
- Implemente por fase, na ordem do tasks.md; pare entre fases até o usuário escolher `Prosseguir até o final`; a partir dessa escolha, siga sem perguntar.
- Respeite os testes indicados na coluna Testes; TDD quando a spec, o plano ou a constitution exigirem.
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
| Feature | Uma funcionalidade: aqui, a remoção do suporte a log, dividida em cinco etapas. | Seção 2 |
| Setup | Preparação inicial: conferir a base e os comandos. | Seção 2 |
| Foundational | Fundação: mapa da remoção e emenda da constitution. | Seção 2 |
| Polish | Acabamento: validação final depois das fases. | Seção 2 |
| PHASE-MAP | Tabela que liga cada fase da funcionalidade à fase de tarefas. | Seção 3 |
| Phase | Bloco numerado de tarefas dentro do tasks.md. | Seção 2 |
| Módulo | Unidade de build com um pom.xml próprio. | Seção 4 |
| Maven | Ferramenta que compila e empacota projetos Java. | Seção 4 |
| JAR | Arquivo único com classes e recursos do projeto. | Seção 4 |
| Groovy | Linguagem de script que roda dentro do Maven. | Seção 4 |
| JUnit | Biblioteca de testes para Java. | Seção 4 |
| Fixture | Cenário pronto que gera um módulo e confere o resultado. | Seção 4 |
| Fragmento | Pedaço de script que o pós-processador monta em um arquivo só. | Seção 4 |
| CI | Integração contínua: execução automática a cada envio. | Seção 4 |
| JDK | Kit de desenvolvimento Java. | Seção 4 |
| Constitution | Documento com os princípios obrigatórios do projeto. | Seção 6 |
| Hook | Gatilho automático disparado por um evento. | Seção 6 |
| Snapshot | Fotografia do estado do repositório em um instante. | Seção 6 |

6. Gate de Snapshot (obrigatório; não é fase)
- Execute este gate como última etapa, depois de todas as tarefas e do Polish (quando houver), e antes de qualquer `FIM`.
- Leia `.specify/extensions.yml` e localize `hooks.after_implement`.
- Descarte `enabled: false`; trate `optional` ausente como `true`; ignore hook com `condition` não vazia.
- Sem hook executável: imprima `AVISO · SNAPSHOT NÃO APLICÁVEL` e vá para o `FIM`.
- Para cada hook obrigatório (`optional: false`), imprima e execute de verdade:
  ## Extension Hooks
  **Automatic Hook**: <extension>
  Executing: `/<command>`
  EXECUTE_COMMAND: <command>
- Aguarde o término. Se falhar: imprima `PARADA · HOOK FALHOU` e pare; não imprima `FIM`.
- Se o hook terminar com sucesso: imprima `RESULTADO · SNAPSHOT CONCLUÍDO` e a saída de `git log -1 --oneline`.
- Hook opcional (`optional: true`): para cada hook opcional, chame a ferramenta `question` uma única vez:
  - header: `Hook opcional`
  - question: `Executar o hook opcional <command>?`
  - options: `Executar` — `Executar o hook agora.`; `Ignorar` — `Seguir para o FIM sem executar.`
- Sem a ferramenta `question`: imprima o bloco abaixo e encerre o turno; retome após a resposta.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PERGUNTA · HOOK OPCIONAL
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Executar o hook opcional <command>?

  [1] Executar
  [2] Ignorar

Responda apenas com 1 ou 2: _

- Se `Executar` ou `1`: execute o hook, aguarde o término e trate falha como `PARADA · HOOK FALHOU`; em sucesso, imprima `RESULTADO · SNAPSHOT CONCLUÍDO` e a saída de `git log -1 --oneline`; depois siga para o `FIM`.
- Se `Ignorar` ou `2`: siga para o `FIM`.
