/speckit.implement

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PROGRESSO · TASKS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tasks: specs/016-remove-legacy-redirect/tasks.md
Modo: FASEADO (0 de 3 fases de feature concluídas)
Fase inicial desta execução: Fase 1 — Remover o redirect e provar a ausência na árvore (Phase 3)

1. Contexto da feature
Feature: Remover o Redirect Legado do Procedimento Empacotado
Plan: specs/016-remove-legacy-redirect/plan.md
Spec: specs/016-remove-legacy-redirect/spec.md
Tasks: specs/016-remove-legacy-redirect/tasks.md
Objetivo: eliminar o redirect legado (arquivo-ponte mantido no caminho antigo só para apontar para o destino novo) e deixar llm-maven-flags-inference como a única raiz do procedimento empacotado (conjunto de 19 arquivos de instrução que o agente, programa que lê instruções e executa tarefas, lê de dentro do JAR, o arquivo compactado que reúne o archetype, molde de projeto que gera outros projetos a partir de um modelo, e os recursos que viajam com ele), preservando os 19 arquivos e o índice (documento que lista os 19 arquivos, a ordem de leitura e o papel de cada um).

2. Ordem de parada
- Setup e Foundational: pré-requisito, sem parada.
- Fases de feature (parar após cada uma):
  1. Fase 1 — Remover o redirect e provar a ausência na árvore → Phase 3 · pendente
  2. Fase 2 — Purga total das referências ao redirect nas suítes → Phase 4 · pendente
  3. Fase 3 — Ausência no JAR instalado e verificação final → Phase 5 · pendente
- Polish: executar após a última fase de feature, sem parada.
- Fonte da ordem, das dependências e dos testes: "Mapa de fases" do tasks.md.
- Em divergência entre este texto e o tasks.md, prevalece o tasks.md.

3. Protocolo de execução por fase

As mensagens ao usuário usam uma caixa de 43 linhas grossas (o caractere `━`), com `CATEGORIA · TÍTULO` na segunda linha e a mensagem abaixo. Elas não usam cercas de código.

FORMATO DAS MENSAGENS
- Toda mensagem ao usuário usa a caixa de 43 `━`, com `CATEGORIA · TÍTULO` e a mensagem dentro.
- Imprima sem cercas, com uma linha em branco antes e depois.

GATE DE PARADA
- Leia o PHASE-MAP v1 antes de executar.
- Execute somente a fase atual.
- Não execute a próxima fase sem a resposta da pergunta.
- Antes de iniciar a fase: confirme que as dependências estão concluídas; se não, imprima `PARADA · DEPENDÊNCIA PENDENTE` e pare.
- Ao iniciar, imprima a caixa de início: `ETAPA · SETUP`, `ETAPA · FOUNDATIONAL`, `FASE <N> · <NOME>` ou `ETAPA · POLISH`.
- Implemente as tarefas da fase e marque como [X] cada tarefa concluída no tasks.md.
- Ao concluir a fase: confira que não sobrou tarefa [ ] e rode os testes indicados na coluna Testes.
- Imprima `RELATÓRIO · FASE <N>` com tarefas, testes e arquivos.
- Se sobrar tarefa: imprima `PARADA · TAREFA PENDENTE` e pare; não pergunte sobre a próxima fase.
- Se o teste falhar: imprima `PARADA · TESTE FALHOU` e pare; não pergunte sobre a próxima fase.
- Após cada fase de feature com próxima fase, chame a ferramenta question uma única vez:
  - header: `Próxima fase`
  - question: `Fase <N> — <nome> concluída. Ir para a Fase <N+1> — <nome>?`
  - options: `Sim` — `Executar a próxima fase agora.`; `Não` — `Encerrar aqui.`
- Se a ferramenta question não existir: imprima o fallback abaixo e encerre o turno.
- Se a resposta não for `Sim` nem `Não`: imprima `ERRO · RESPOSTA INVÁLIDA`; repita a pergunta uma vez; se continuar inválida, imprima `FIM · EXECUÇÃO ENCERRADA` com o resumo.
- Sem próxima fase de feature: imprima `ETAPA · POLISH`, execute o Polish e finalize com `FIM · FASES CONCLUÍDAS`.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PRÓXIMA FASE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Fase <N> — <nome> concluída. Ir para a Fase <N+1> — <nome>?

  [1] Sim — executar a próxima fase.
  [2] Não — encerrar aqui.

Responda apenas com 1 ou 2: _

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
Responda apenas com 1 (Sim) ou 2 (Não).

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
FIM · EXECUÇÃO ENCERRADA
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Resumo das fases concluídas:
- <fase>

4. Convenções do projeto para a implementação
- Estrutura e caminhos: módulo Maven único; recursos de produção em `src/main/resources/`; procedimento em `src/main/resources/llm-maven-flags-inference/`; suítes de verificação (scripts de checagem automática que falham o build, processo de compilação e empacotamento, quando uma regra é violada) em `src/test/archetype-post-generate/`; runner (executor que roda as suítes) em `src/test/groovy/run-archetype-post-generate-tests.groovy`; documentação da feature em `specs/016-remove-legacy-redirect/`.
- Build: `mvn -B clean install` (build completo e publicação no repositório local, a pasta do Maven, ferramenta que compila o projeto e executa os testes, que guarda os artefatos no computador); `mvn -B clean test` (build com testes).
- Testes: `mvn -B clean test`; verificação opt-in (modo que só é ativado quando alguém pede explicitamente) com `mvn -B test -Deda.verify.installed.jar=true`.
- Lint (checagem automática de estilo do código): não identificado.
- Framework de testes: suítes Groovy (linguagem de script que roda dentro do Maven) executadas pelo runner; 46 suítes registradas; 2 scripts auxiliares não registrados (`PostProcessorHarness.groovy` e `TemplateRenderer.groovy`); não há runner JUnit (biblioteca de testes Java) para essas suítes.
- Nomes e módulos: artefato `com.eda-archetype:eda-archetype:0.0.1-SNAPSHOT`; módulo único; pastas do procedimento com prefixo numérico e nomes em kebab-case (palavras separadas por hífen, como `01-inicializacao`).
- CI (Continuous Integration, ou Integração Contínua: rotina automática que compila e testa cada mudança): `.github/workflows/ci.yml` roda `mvn -B clean install "-Darchetype.test.skip=true"` e depois `mvn -B clean integration-test`.
- Fontes: `pom.xml` (arquivo de configuração do Maven); `README.md`; `.github/workflows/ci.yml`; `src/test/groovy/run-archetype-post-generate-tests.groovy`; `specs/016-remove-legacy-redirect/plan.md`; `AGENTS.md` global do OpenCode (não há `AGENTS.md` no repositório).

Critério de linguagem e didática (obrigatório):
- Leitor-alvo: estudante do 1º ano de Engenharia da Computação que não conhece o projeto; profissional recém-chegado à empresa; pessoa sem experiência em engenharia de software.
- Use linguagem simples, direta e objetiva; frases curtas; voz ativa.
- Explique cada termo técnico entre parênteses na primeira ocorrência, em linguagem popular e em uma frase.
- Não repita a explicação nas ocorrências seguintes; use o termo sem parênteses.
- Expanda cada sigla na primeira ocorrência.
- Inclua um exemplo curto em todo termo abstrato.
- Inclua a seção "Glossário" com a tabela Termo | Explicação simples | Onde aparece.
- A definição do glossário é a mesma da primeira ocorrência; o glossário é referência, não repetição no corpo.

5. Metadiretrizes para o Implement (não são requisitos do produto)
- Leia tasks.md, plan.md, spec.md e a constitution.
- Siga o "Mapa de fases" e as dependências do tasks.md.
- Implemente por fase, na ordem do tasks.md, parando somente entre fases de feature.
- Respeite os testes indicados na coluna Testes; TDD (Test-Driven Development, ou Desenvolvimento Guiado por Testes: escrever o teste antes da implementação) quando a spec, o plano ou a constitution exigirem.
- Não invente escopo; derive tudo da spec, do plano e do tasks.
- Marque [X] ao concluir cada tarefa.
- Imprima o relatório da fase no bloco `RELATÓRIO · FASE <N>`; não use texto solto.
- Não execute o Polish antes da última fase de feature.

Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| tasks.md | Documento que lista as tarefas da feature, com IDs, caminhos e ordem de execução. | Progresso; 1; 2; 5 |
| plan.md | Documento que fixa a abordagem técnica e o faseamento da feature. | 1; 5 |
| spec.md | Documento que descreve o problema, as user stories e os requisitos. | 1; 5 |
| Fase | Etapa do trabalho; nesta feature há 3 fases de user story. | 2; 3; 5 |
| Setup | Etapa de preparação, sem alterar código. | 2; 3 |
| Foundational | Etapa de pré-requisitos que bloqueiam as user stories. | 2; 3 |
| Polish | Etapa final de conferências e limpeza. | 2; 3; 5 |
| Suíte de verificação | Script de checagem automática que falha o build quando uma regra é violada. | 4 |
| Redirect legado | Arquivo-ponte mantido no caminho antigo só para apontar para o destino novo. | 1 |
| Procedimento empacotado | Conjunto de 19 arquivos de instrução que o agente lê de dentro do JAR. | 1 |
| Agente | Programa que lê instruções e executa tarefas. | 1 |
| JAR | Arquivo compactado que reúne o archetype e os recursos que viajam com ele. | 1 |
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo. | 1; 4 |
| Índice | Documento que lista os 19 arquivos, sua ordem de leitura e o papel de cada um. | 1 |
| Maven | Ferramenta que compila o projeto e executa os testes. | 4 |
| Build | Processo de compilação e empacotamento. | 4 |
| Repositório local | Pasta do Maven que guarda os artefatos no computador. | 4 |
| Opt-in | Modo que só é ativado quando alguém pede explicitamente, como `-Deda.verify.installed.jar=true`. | 4 |
| Groovy | Linguagem de script que roda dentro do Maven. | 4 |
| Runner | Executor que roda as suítes de verificação. | 4 |
| CI | Continuous Integration (Integração Contínua): rotina automática que compila e testa cada mudança. | 4 |
| Kebab-case | Estilo de nome com palavras separadas por hífen, como `01-inicializacao`. | 4 |
| Lint | Checagem automática de estilo do código. | 4 |
| JUnit | Biblioteca de testes Java. | 4 |
| TDD | Test-Driven Development (Desenvolvimento Guiado por Testes): escrever o teste antes da implementação. | 5 |
| PHASE-MAP | Nome do bloco que contém o mapa de fases legível por máquina, com fase, user story, prioridade e dependências. | 3 |
| Phase | Rótulo em inglês usado pelo template para a fase do `tasks.md`; equivale a Fase. | 2; 3 |
