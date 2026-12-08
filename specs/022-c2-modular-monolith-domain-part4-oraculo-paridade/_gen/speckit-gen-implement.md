/speckit.implement

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PROGRESSO · TASKS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tasks: specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/tasks.md
Modo: FASEADO (0 de 5 fases de feature concluídas)
Fase inicial desta execução: Fase 1 — Comparador de Fatias e Prova Sintética (Phase 3)

1. Contexto da feature
Feature: 022-c2-modular-monolith-domain-part4-oraculo-paridade — Oráculo de Paridade entre as Saídas do Shell e do Parcial
Plan: specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/plan.md
Spec: specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/spec.md
Tasks: specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/tasks.md
Objetivo: Criar um oráculo de paridade (comparação automática entre duas saídas que deveriam ser iguais) entre o shell (estrutura inicial completa da aplicação) e o parcial (gerador que acrescenta uma funcionalidade a uma aplicação existente), comparando apenas a fatia compartilhada (conjunto de arquivos que os dois caminhos devem produzir iguais) e provando a detecção com checagens sintéticas (árvores de arquivos artificiais) e uma contraprova (alteração artificial feita de propósito para provar que a verificação detecta erro).

2. Ordem de parada
- Setup (preparação do ambiente) e Foundational (fundação compartilhada): pré-requisito, sem parada.
- Fases de feature (parte do produto que entrega um comportamento; parar após cada uma):
  1. Fase 1 — Comparador de Fatias e Prova Sintética → Phase 3 · pendente
  2. Fase 2 — Registro da Suíte no Runner → Phase 4 · pendente
  3. Fase 3 — Comparação Ponta a Ponta Opt-in → Phase 5 · pendente
  4. Fase 4 — Contraprova Real → Phase 6 · pendente
  5. Fase 5 — Portão Opt-in na Integração Contínua → Phase 7 · pendente
- Polish (fechamento): executar após a última fase de feature, sem parada.
- Fonte da ordem, das dependências e dos testes: "Mapa de fases" do tasks.md.
- Em divergência entre este texto e o tasks.md, prevalece o tasks.md.

3. Protocolo de execução por fase
Nesta execução, use N = número da fase atual, nome = nome da fase atual e TOTAL = 5.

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
- Após cada fase de feature com próxima fase, conte no tasks.md as fases de feature com todas as tarefas [X] (`X` concluídas de `TOTAL`) e chame a ferramenta question uma única vez:
  - header: `Próxima fase`
  - question: `Fase <N> — <nome> concluída - OK.` + quebra de linha + `Fase <N+1> — <nome>? (Clique Enter para Prosseguir...)` + quebra de linha + BLOCO DE HISTÓRICO + quebra de linha + `Fases concluídas: <X> de <TOTAL>`
  - BLOCO DE HISTÓRICO: uma linha por fase de feature, na ordem do PHASE-MAP v1 do tasks.md, no formato `<N> <marcador> <nome>`, com `<N>` alinhado à direita em 2 colunas; e uma linha final `   <marcador> Polish`. Marcadores: `✅` fase com todas as tarefas [X]; `↪️` fase que será executada a seguir; `⏳` nas demais. Recalcule do tasks.md a cada pergunta; sem data, commit, teste ou arquivo. Exemplo de 3 fases: ` 1 ✅ <nome>`, ` 2 ↪️ <nome>`, ` 3 ⏳ <nome>`, `   ⏳ Polish`.
  - Expanda o BLOCO DE HISTÓRICO; nunca imprima o nome do bloco.
  - options: `Prosseguir` — `Executar a próxima fase agora.`; `Encerrar aqui` — `Encerrar a execução aqui.`
- Se a ferramenta question não existir: imprima o fallback abaixo e encerre o turno.
- Se a resposta não for `Prosseguir` nem `Encerrar aqui`: imprima `ERRO · RESPOSTA INVÁLIDA`; repita a pergunta uma vez; se continuar inválida, execute o GATE DE SNAPSHOT da seção 6 e imprima `FIM · EXECUÇÃO ENCERRADA` com o resumo.
- Sem próxima fase de feature: imprima `ETAPA · POLISH`, execute o Polish, execute o GATE DE SNAPSHOT da seção 6 e finalize com `FIM · FASES CONCLUÍDAS`.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PRÓXIMA FASE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Fase <N> — <nome> concluída - OK.
Fase <N+1> — <nome>? (Clique Enter para Prosseguir...)
BLOCO DE HISTÓRICO
Fases concluídas: <X> de <TOTAL>

  [1] Prosseguir — executar a próxima fase.
  [2] Encerrar aqui.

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
Responda apenas com 1 (Prosseguir) ou 2 (Encerrar).

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
FIM · EXECUÇÃO ENCERRADA
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Resumo das fases concluídas:
- <fase>

4. Convenções do projeto para a implementação
- Estrutura e caminhos: módulo Maven (ferramenta que compila, testa e empacota projetos Java) raiz em `pom.xml`, com empacotamento `maven-archetype`; parcial em `feature-archetype/pom.xml`; suítes em `src/test/archetype-post-generate/`; runner em `src/test/groovy/run-archetype-post-generate-tests.groovy`; fixtures em `src/test/resources/projects/`; CI em `.github/workflows/ci.yml`.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` (shell) e `mvn -B -f feature-archetype/pom.xml clean install` (parcial).
- Testes: `mvn -B clean test` (padrão); `mvn -B test "-Deda.verify.parity=true"` (paridade); `mvn -B test "-Deda.combined=true"` (cenário combinado); `mvn -B clean integration-test` (fixtures).
- Lint: não identificado.
- Framework de testes: scripts Groovy (linguagem de script que roda na máquina virtual Java) 4.0.28, sem JUnit (biblioteca padrão de testes para Java), avaliados pelo runner pelo `groovy-maven-plugin` na fase `test`; o surefire cobre apenas `**/*Test.java`. A constitution declara JUnit 5 para os projetos gerados.
- Nomes e módulos: groupId `com.eda-archetype`; artifactIds `eda-archetype` (shell) e `eda-feature-archetype` (parcial); versão `0.0.1-SNAPSHOT`; suítes seguem `<Assunto>Test.groovy`; código gerado organizado por funcionalidade (Princípio III da constitution).
- CI: GitHub Actions em `windows-latest` com JDK 21 (Java Development Kit: conjunto de ferramentas para compilar e rodar Java), distribuição zulu; passos: instalar shell, instalar parcial, cenário combinado opt-in, fixtures, contrato do JAR instalado opt-in; o passo de paridade será acrescentado na Fase 5.
- Fontes: `pom.xml`, `.github/workflows/ci.yml`, `src/test/groovy/run-archetype-post-generate-tests.groovy`, `plan.md`, `spec.md`, `data-model.md`, `contracts/parity-oracle.md`, `research.md`, `quickstart.md`, `.specify/memory/constitution.md`, `.specify/templates/tasks-template.md`.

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
| Oráculo de paridade | Comparação automática entre duas saídas que deveriam ser iguais; exemplo: saída do shell e saída do parcial. | Contexto; Fases 1–5 |
| Fatia compartilhada | Conjunto de arquivos que os dois caminhos devem produzir iguais. | Contexto; Fases 1 e 3 |
| Shell (caminho completo) | Estrutura inicial completa da aplicação, gerada pelo caminho completo. | Contexto; Fases 3 e 5 |
| Parcial (caminho parcial) | Gerador que acrescenta uma funcionalidade a uma aplicação já existente. | Contexto; Fases 3 e 5 |
| Suíte | Conjunto de verificações automáticas, normalmente um arquivo por assunto. | Fases 1 e 2 |
| Runner | Programa que executa as suítes do projeto. | Fase 1; Convenções |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: `entity-contract`. | Convenções; Fase 5 |
| Opt-in | Modo ligado só quando alguém pede explicitamente. | Contexto; Fases 3 e 5 |
| Contraprova | Alteração artificial feita de propósito para provar que a verificação detecta erro. | Contexto; Fase 4 |
| Normalização | Troca de nomes esperadamente diferentes por marcadores fixos antes de comparar. | Fase 1; Fase 3 |
| Portão | Checagem automática que bloqueia o avanço quando uma regra falha. | Fase 5 |
| Integração contínua (CI) | Rotina automática que constrói e testa o projeto a cada mudança. | Contexto; Fase 5 |
| Catálogo | Lista de opções e filesets que o gerador conhece. | Fase 5 |
| Fileset | Grupo de arquivos copiados juntos numa geração. | Fase 5 |
| Artefato | Produto final do build; exemplo: o JAR do arquétipo. | Contexto; Fase 3 |
| Contrato de dados | Descrição dos dados e das escolhas de uma funcionalidade. | Fase 3 |
| POM (Project Object Model) | Arquivo que declara como o projeto é compilado e empacotado. | Convenções |
| TDD (Test-Driven Development) | Prática de escrever o teste antes do código. | Metadiretrizes |
| Maven | Ferramenta que compila, testa e empacota projetos Java. | Convenções |
| Groovy | Linguagem de script que roda na máquina virtual Java. | Convenções |
| JDK (Java Development Kit) | Conjunto de ferramentas para compilar e rodar Java. | Convenções |
| JUnit | Biblioteca padrão de testes para Java. | Convenções |
| MVP (Minimum Viable Product) | Menor versão que entrega valor de ponta a ponta. | Fase 1 |
| Snapshot | Retrato do conteúdo de uma árvore de arquivos, com os nomes normalizados. | Fase 1; Fase 3 |
| Workflow | Arquivo que descreve os passos automáticos da integração contínua. | Fase 5 |
| Job | Conjunto de passos que roda junto na integração contínua. | Fase 5 |

5. Metadiretrizes para o Implement (não são requisitos do produto)
- Leia tasks.md, plan.md, spec.md e a constitution.
- Siga o "Mapa de fases" e as dependências do tasks.md.
- Implemente por fase, na ordem do tasks.md, parando somente entre fases de feature.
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
- Hook opcional (`optional: true`): imprima o bloco de convite e siga para o `FIM`.
