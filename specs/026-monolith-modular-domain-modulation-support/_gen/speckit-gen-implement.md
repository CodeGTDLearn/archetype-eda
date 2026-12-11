/speckit.implement

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PROGRESSO · TASKS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tasks: C:\DEV\SCRIPTS\archetype-v2-eda\specs\026-monolith-modular-domain-modulation-support\tasks.md
Modo: FASEADO (1 de 6 fases de feature concluídas)
Fase inicial desta execução: Fase 2 — Pós-processador com despacho por tipo (Phase 4)

1. Contexto da feature
Feature: Modulação de Domínio com moduleType
Plan: C:\DEV\SCRIPTS\archetype-v2-eda\specs\026-monolith-modular-domain-modulation-support\plan.md
Spec: C:\DEV\SCRIPTS\archetype-v2-eda\specs\026-monolith-modular-domain-modulation-support\spec.md
Tasks: C:\DEV\SCRIPTS\archetype-v2-eda\specs\026-monolith-modular-domain-modulation-support\tasks.md
Objetivo: ensinar o archetype (molde que gera um projeto completo a partir de um modelo) a escolher o tipo de módulo pela flag (opção de configuração passada na linha de comando) `moduleType`, implementando `domain-root` e `domain-child` e recusando os quatro tipos reservados.

2. Ordem de execução
- Setup e Foundational: pré-requisito, sem parada.
- Fases de feature (executar em sequência, sem parada):
  1. Fase 1 — Catálogo e projeto-raiz com tipo de módulo → Phase 3 · concluída
  2. Fase 2 — Pós-processador com despacho por tipo → Phase 4 · pendente
  3. Fase 3 — Domínio-filho com sandbox, cópia seletiva e limpeza → Phase 5 · pendente
  4. Fase 4 — Pacote, contrato e relatório do domínio-filho → Phase 6 · pendente
  5. Fase 5 — Procedimento de inferência e geração por tipo → Phase 7 · pendente
  6. Fase 6 — Contrato público e aceite ponta a ponta → Phase 8 · pendente
- Polish: executar após a última fase de feature, sem parada.
- Fonte da ordem, das dependências e dos testes: "Mapa de fases" do tasks.md.
- Em divergência entre este texto e o tasks.md, prevalece o tasks.md.

3. Protocolo de execução contínua
FORMATO DAS MENSAGENS
- Toda mensagem ao usuário usa a caixa de 43 `━`, com `CATEGORIA · TÍTULO` e a mensagem dentro.
- Imprima sem cercas, com uma linha em branco antes e depois.

EXECUÇÃO CONTÍNUA
- Leia o PHASE-MAP v1 (tabela que mapeia cada fase da feature para a fase de tarefas correspondente) antes de executar.
- Execute a fase atual e, ao concluir, imprima `RELATÓRIO · FASE <N>`.
- Siga direto para a próxima fase de feature; não peça confirmação.
- Antes de iniciar a fase: confirme que as dependências estão concluídas; se não, imprima `PARADA · DEPENDÊNCIA PENDENTE` e pare.
- Ao iniciar, imprima a caixa de início: `ETAPA · SETUP`, `ETAPA · FOUNDATIONAL`, `FASE <N> · <NOME>` ou `ETAPA · POLISH`.
- Implemente somente as tarefas `[ ]` da fase e marque como [X] cada tarefa concluída no tasks.md.
- Ao concluir a fase: confira que não sobrou tarefa [ ] e rode os testes indicados na coluna Testes.
- Se sobrar tarefa: imprima `PARADA · TAREFA PENDENTE` e pare.
- Se o teste falhar: imprima `PARADA · TESTE FALHOU` e pare.
- Setup e Foundational: execute antes da primeira fase de feature somente se ainda houver tarefas `[ ]`; se estiverem concluídos, pule.
- Polish: execute após a última fase de feature, sem parada.
- Sem próxima fase de feature: execute o Polish, execute o GATE DE SNAPSHOT da seção 6 e finalize com `FIM · FASES CONCLUÍDAS`.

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

4. Convenções do projeto para a implementação
- Estrutura e caminhos: código do archetype em `src/main/groovy/`; catálogo e templates em `src/main/resources/META-INF/` e `src/main/resources/archetype-resources/`; procedimento em `src/main/resources/llm-maven-flags-inference/`; suítes em `src/test/archetype-post-generate/`; runner em `src/test/groovy/run-archetype-post-generate-tests.groovy`; fixtures em `src/test/resources/projects/`.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` (instala o archetype; comando do CI).
- Testes: `mvn -B test` (suítes unitárias do pós-processador) e `mvn -B clean integration-test` (fixtures de integração).
- Lint: não identificado. O `pom.xml` não configura Checkstyle, PMD nem SpotBugs.
- Framework de testes: suítes Groovy de asserção (scripts que acumulam falhas e imprimem `PASS`/`FAIL`), executadas pelo runner no phase `test` do Maven; JUnit 4 como dependência; JDK 21 no CI.
- Nomes e módulos: `property-<NN>-<flag>.xml`, `variables-NN-<assunto>.groovy`, `snippet-NN-<assunto>.groovy`, `body-NN-<assunto>.groovy`, `generator-NN-<assunto>.groovy` e `fileset-NN-<assunto>.xml`; próxima flag livre `37`; numeração sempre no próximo slot.
- CI: `.github/workflows/ci.yml`, em `windows-latest`, JDK 21, com `install` → `integration-test` → verificação opcional do JAR.
- Fontes: `pom.xml`, `.github/workflows/ci.yml`, `README.md`, `specs/026-monolith-modular-domain-modulation-support/tasks.md`, `plan.md` e `spec.md`.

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
| Archetype | Molde que gera um projeto completo a partir de um modelo. | Seção 1 |
| Flag | Opção de configuração passada na linha de comando, como `-DmoduleType=domain-root`. | Seção 1 |
| Pós-processador | Script que roda depois da geração e ajusta os arquivos criados. | Seção 1 |
| Handler | Trecho de código que trata um tipo específico de módulo. | Seção 1 |
| Fixture | Cenário de geração usado nos testes de integração, como a fixture `basic`. | Seção 1 |
| Sandbox | Pasta temporária isolada onde o módulo é gerado antes da cópia. | Seção 1 |
| Hash | Resumo digital do conteúdo, usado para conferir se dois arquivos são iguais. | Seção 1 |
| Lock | Arquivo que impede duas execuções ao mesmo tempo. | Seção 1 |
| Journal | Registro do que a execução criou, usado para desfazer depois. | Seção 1 |
| Rollback | Ação de desfazer o que a execução criou. | Seção 1 |
| PHASE-MAP | Tabela que mapeia cada fase da feature para a fase de tarefas correspondente. | Seção 3 |
| Suíte | Conjunto de testes executado junto. | Seção 4 |
| TDD | Desenvolvimento guiado por teste: escreve-se o teste antes do código. | Seção 5 |
| CI | Integração contínua: serviço que roda build e testes a cada mudança. | Seção 4 |
| Hook | Gancho automático que executa um comando em um momento definido. | Seção 6 |
| Snapshot | Foto do estado do repositório, gravada em um commit. | Seção 6 |

5. Metadiretrizes para o Implement (não são requisitos do produto)
- Leia tasks.md, plan.md, spec.md e a constitution.
- Siga o "Mapa de fases" e as dependências do tasks.md.
- Execute as fases na ordem do tasks.md, sem parar entre elas.
- Respeite os testes indicados na coluna Testes; TDD quando a spec, o plano ou a constitution exigirem.
- Não invente escopo; derive tudo da spec, do plano e do tasks.
- Marque [X] ao concluir cada tarefa.
- Imprima o relatório da fase no bloco `RELATÓRIO · FASE <N>`; não use texto solto.
- Não execute o Polish antes da última fase de feature.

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
- Se `Executar` ou `1`: execute o hook, aguarde o término e trate falha como `PARADA · HOOK FALHOU`; em sucesso, imprima `RESULTADO · SNAPSHOT CONCLUÍDO` e a saída de `git log -1 --oneline`; depois siga para o `FIM`.
- Se `Ignorar` ou `2`: siga para o `FIM`.