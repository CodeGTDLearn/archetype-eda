/speckit.implement

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PROGRESSO · TASKS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tasks: specs/024-remover-mecanismo-autenticacao-jwt/tasks.md
Modo: FASEADO (0 de 6 fases de feature concluídas)
Fase inicial desta execução: Fase 1 — Retirar o JWT do módulo gerado (Phase 3)

1. Contexto da feature
Feature: Remoção do Mecanismo de Autenticação JWT do Archetype
Plan: specs/024-remover-mecanismo-autenticacao-jwt/plan.md
Spec: specs/024-remover-mecanismo-autenticacao-jwt/spec.md
Tasks: specs/024-remover-mecanismo-autenticacao-jwt/tasks.md
Objetivo: remover o JWT do artefato e do módulo gerado, preservando o exemplo administrativo e mantendo as guardas de contagem e o build verdes.

2. Ordem de execução
- Setup e Foundational: pré-requisito, sem parada.
- Fases de feature (executar em sequência, sem parada):
  1. Fase 1 — Retirar o JWT do módulo gerado → Phase 3 · pendente
  2. Fase 2 — Retirar o JWT do catálogo e do empacotamento → Phase 4 · pendente
  3. Fase 3 — Retirar o JWT do pós-processador → Phase 5 · pendente
  4. Fase 4 — Retirar o JWT das guardas e fixtures → Phase 6 · pendente
  5. Fase 5 — Atualizar documentação e procedimento → Phase 7 · pendente
  6. Fase 6 — Provar a ausência e a saúde do build → Phase 8 · pendente
- Polish: executar após a última fase de feature, sem parada.
- Fonte da ordem, das dependências e dos testes: "Mapa de fases" do tasks.md.
- Em divergência entre este texto e o tasks.md, prevalece o tasks.md.

3. Protocolo de execução contínua
FORMATO DAS MENSAGENS
- Toda mensagem ao usuário usa a caixa de 43 `━`, com `CATEGORIA · TÍTULO` e a mensagem dentro.
- Imprima sem cercas, com uma linha em branco antes e depois.

EXECUÇÃO CONTÍNUA
- Leia o PHASE-MAP v1 antes de executar.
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
- Estrutura e caminhos: archetype Maven com `src/main/groovy`, `src/main/resources/META-INF`, `src/main/resources/archetype-resources`, `src/main/resources/llm-maven-flags-inference`, `src/test/archetype-post-generate`, `src/test/groovy` e `src/test/resources/projects`.
- Build: `mvn -B clean test`; `mvn -B clean install "-Darchetype.test.skip=true"`; `mvn -B clean integration-test`; `mvn -B test "-Deda.verify.installed.jar=true"`.
- Testes: runner Groovy em `src/test/groovy/run-archetype-post-generate-tests.groovy`; suítes em `src/test/archetype-post-generate`; fixtures de integração em `src/test/resources/projects`.
- Lint: não identificado.
- Framework de testes: runner Groovy próprio; JUnit 4.13.2 declarado no `pom.xml`, sem testes Java no projeto.
- Nomes e módulos: `property-<NN>-<flag>.xml`, `fileset-<NN>-<flag>.xml`, `body-<NN>-<papel>.groovy`, `variables-<NN>-<flag>.groovy`, `snippet-<NN>-<flag>.groovy`, `generator-<NN>-<flag>.groovy`, `*Test.groovy`.
- CI: `.github/workflows/ci.yml`, `windows-latest`, JDK 21.
- Fontes: `plan.md`, `spec.md`, `tasks.md`, `pom.xml`, `README.md`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`.

5. Metadiretrizes para o Implement (não são requisitos do produto)
- Leia tasks.md, plan.md, spec.md e a constitution.
- Siga o "Mapa de fases" e as dependências do tasks.md.
- Execute as fases na ordem do tasks.md, sem parar entre elas.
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
| Implement | Comando que executa as tarefas do plano. | Início |
| Tasks | Lista de tarefas que o implementador executa. | Contexto e progresso |
| Plan | Documento que descreve como implementar a feature. | Contexto |
| Spec | Documento que descreve o que a feature deve fazer. | Contexto |
| PHASE-MAP | Mapa que liga fases da feature a fases de tarefa. | Protocolo |
| Phase | Fase de tarefa do Spec Kit. | Ordem e protocolo |
| Fase | Fatia de feature com objetivo e aceite próprios. | Ordem e protocolo |
| MVP | Minimum Viable Product: menor fatia que entrega valor de ponta a ponta. | Contexto |
| JWT | Token assinado usado para provar identidade. | Contexto |
| Flag | Chave que liga ou desliga uma capacidade. | Contexto |
| Fileset | Grupo de arquivos copiados para o projeto gerado. | Contexto |
| Fragmento | Parte pequena que compõe o pós-processador. | Contexto |
| Fixture | Cenário de teste de integração. | Contexto |
| Suíte | Script de teste que verifica um contrato. | Contexto |
| Guarda | Teste que impede a volta de um defeito. | Contexto |
| JAR | Pacote Java que reúne o artefato e seus recursos. | Contexto |
| CI | Integração contínua: rotina automática que compila e testa. | Convenções |
| Maven | Ferramenta que compila, testa e empacota o projeto. | Convenções |
| Groovy | Linguagem de script usada no build e nos testes. | Convenções |
| Constitution | Documento com os princípios obrigatórios do projeto. | Metadiretrizes |

6. Gate de Snapshot (obrigatório; não é fase)
- Execute este gate como última etapa, depois de todas as tarefas e do Polish, e antes de qualquer `FIM`.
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
