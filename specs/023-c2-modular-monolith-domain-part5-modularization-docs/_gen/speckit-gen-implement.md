/speckit.implement

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PROGRESSO · TASKS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tasks: specs/023-c2-modular-monolith-domain-part5-modularization-docs/tasks.md
Modo: FASEADO (0 de 7 fases de feature concluídas)
Fase inicial desta execução: Fase 1 — Liberar os termos da F4 no teste (Phase 3)

1. Contexto da feature
Feature: Documentação do Sistema de Modularização C2
Plan: `specs/023-c2-modular-monolith-domain-part5-modularization-docs/plan.md`
Spec: `specs/023-c2-modular-monolith-domain-part5-modularization-docs/spec.md`
Tasks: `specs/023-c2-modular-monolith-domain-part5-modularization-docs/tasks.md`
Objetivo: transformar o README na explicação pública e coerente do sistema C2, com diagrama, exemplo Cliente → Produto, contrato por funcionalidade, fonte única, guarda, oráculo, limites, testes e integração contínua.

2. Ordem de execução
- Setup e Foundational: pré-requisito, sem parada.
- Fases de feature (executar em sequência, sem parada):
  1. Fase 1 — Liberar os termos da F4 no teste → Phase 3 · pendente
  2. Fase 2 — Remover a contagem fixa de pastas do README → Phase 4 · pendente
  3. Fase 3 — Bloquear contagens de pastas no teste → Phase 5 · pendente
  4. Fase 4 — Abrir a seção do sistema no README → Phase 6 · pendente
  5. Fase 5 — Documentar arquitetura, contrato e fonte única → Phase 7 · pendente
  6. Fase 6 — Documentar oráculo, limites, testes e CI → Phase 8 · pendente
  7. Fase 7 — Guarda anti-drift da nova seção → Phase 9 · pendente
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
- Implemente as tarefas da fase e marque como [X] cada tarefa concluída no tasks.md.
- Ao concluir a fase: confira que não sobrou tarefa [ ] e rode os testes indicados na coluna Testes.
- Se sobrar tarefa: imprima `PARADA · TAREFA PENDENTE` e pare.
- Se o teste falhar: imprima `PARADA · TESTE FALHOU` e pare.
- Setup e Foundational: execute antes da primeira fase de feature, sem parada.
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
- Estrutura e caminhos: um módulo Maven raiz, sem agregador; `README.md` na raiz; suítes Groovy planas em `src/test/archetype-post-generate/`; runner em `src/test/groovy/run-archetype-post-generate-tests.groovy`; fixtures em `src/test/resources/projects/`; recursos do parcial em `src/test/resources/partial/`; workflow em `.github/workflows/ci.yml`; documentação da feature em `specs/023-c2-modular-monolith-domain-part5-modularization-docs/`.
- Build: `mvn -B clean test`.
- Testes: `mvn -B test` ou `mvn -B clean test` para as 54 suítes Groovy; `mvn -B clean integration-test` para as 26 fixtures; os comandos opt-in do CI são `mvn -B test "-Deda.combined=true"`, `mvn -B test "-Deda.verify.parity=true"` e `mvn -B test "-Deda.verify.installed.jar=true"`.
- Lint: não identificado.
- Framework de testes: runner Groovy próprio (`run-archetype-post-generate-tests.groovy`); JUnit 5 apenas nos projetos gerados pelas fixtures.
- Nomes e módulos: suítes em `*Test.groovy`; âncoras do README em kebab-case (`<a id="..." name="...">`); checagens numeradas por assunto (`3.3`, `3.9.11`, `3.10.1`–`3.10.12`); tarefas no formato `- [ ] TNNN [P?] [US?] Descrição com caminho`.
- CI: `.github/workflows/ci.yml`, seis passos na ordem shell → parcial → cenário combinado → oráculo → fixtures → JAR instalado.
- Fontes: `plan.md` (Technical Context, Project Structure, Faseamento), `spec.md` (User Stories, FRs, SCs), `tasks.md`, `pom.xml`, `src/test/groovy/run-archetype-post-generate-tests.groovy`, `.github/workflows/ci.yml`, `README.md`, `.specify/memory/constitution.md`.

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
| Fase | Fatia do trabalho implementável, testável e demonstrável sozinha. | Ordem de execução |
| User Story | Descrição curta de uma necessidade de quem usa o sistema. | Fases |
| Tarefa (T) | Menor unidade executável do tasks.md, com caminho de arquivo. | Protocolo |
| Suíte | Conjunto de verificações automáticas em um arquivo `.groovy`. | Convenções |
| Runner | Programa que executa todas as suítes Groovy do projeto. | Convenções |
| Check | Verificação numerada dentro de uma suíte. | Convenções |
| Anti-drift | Guarda que falha quando a documentação se afasta do código. | Fase 7 |
| Âncora | Marcador `name` no HTML que permite link direto para uma seção. | Convenções |
| Contraprova | Alteração temporária que prova que a guarda falha. | Fases 3 e 7 |
| Opt-in | Modo ligado só quando alguém pede explicitamente. | Convenções |
| CI | Integração contínua: execução automática de build e testes. | Convenções |
| Polish | Fase final de verificação e acabamento. | Ordem de execução |
| Fixture | Cenário de teste fixo com uma combinação de opções. | Convenções |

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

```text
## Extension Hooks

**Automatic Hook**: <extension>
Executing: `/<command>`
EXECUTE_COMMAND: <command>
```

- Aguarde o término. Se falhar: imprima `PARADA · HOOK FALHOU` e pare; não imprima `FIM`.
- Se o hook terminar com sucesso: imprima `RESULTADO · SNAPSHOT CONCLUÍDO` e a saída de `git log -1 --oneline`.
- Hook opcional (`optional: true`): imprima o bloco de convite e siga para o `FIM`.
