/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature (funcionalidade entregue em uma rodada de trabalho): Nomes Curtos para as Quatro Referências Normativas do Procedimento Empacotado
Plan (plano técnico da feature): specs/030-simplificar-filenames-em-llm-maven-flags/plan.md
Spec (especificação da feature): specs/030-simplificar-filenames-em-llm-maven-flags/spec.md
Objetivo: Encurtar os nomes das quatro referências normativas da quinta subpasta do procedimento empacotado e atualizar todas as referências do trajeto, sem mudar o conteúdo normativo, as contagens nem o comportamento de geração.

Termos usados neste texto:
- Spec: especificação da feature; por exemplo, este documento.
- Plan: plano técnico da feature; por exemplo, `plan.md`.
- Tasks: lista de tarefas da feature; por exemplo, `tasks.md`.
- SpecKit: conjunto de comandos e artefatos que organizam a especificação, o plano e as tarefas.
- Fase: etapa fechada da entrega, com resultado próprio; por exemplo, a Fase 1 que renomeia os arquivos.
- User story: história de usuário; por exemplo, US1.
- Prioridade: ordem de importância; P1 é a mais alta.
- Phase: fase de tarefa do SpecKit; por exemplo, Phase 3.
- PHASE-MAP: tabela que liga cada fase da feature a uma fase de tarefa.
- Setup: fase de preparação do projeto; por exemplo, confirmar o baseline.
- Foundational: fase de base que bloqueia as user stories; por exemplo, confirmar o inventário de 30 arquivos.
- Polish: fase final de acabamento; por exemplo, rodar a validação completa.
- MVP: menor fatia entregável; não usar esse rótulo para a Fase 1 desta feature.
- Task: tarefa; unidade de trabalho do `tasks.md`.
- [P]: marca de tarefa paralelizável, ou seja, que pode rodar ao mesmo tempo que outra.
- [USn]: marca que liga a tarefa à user story n; por exemplo, [US1].
- Checkpoint: ponto de parada para validar uma fase antes de seguir.
- TDD: test-driven development; escrever o teste antes do código.
- Teste: verificação automática de um comportamento esperado.
- Suíte: conjunto de testes.
- Fixture: cenário de geração usado nos testes de integração.
- Build: processo de compilar, testar e empacotar.
- Maven: ferramenta que compila, testa e empacota o projeto.
- JAR: arquivo empacotado que reúne o archetype e o procedimento.
- Groovy: linguagem de script que roda na plataforma Java.
- JUnit: biblioteca de testes para Java.
- Runner: programa que executa as suítes.
- Lint: análise automática de estilo e erros simples.
- CI: integração contínua; execução automática dos testes a cada mudança.
- Markdown: formato de texto simples com marcações leves.
- JSON: JavaScript Object Notation; formato de texto para dados estruturados.
- Contrato: JSON que descreve a entidade e os campos.
- Inventário: lista completa e ordenada dos arquivos do procedimento.
- Trajeto: conjunto de arquivos que citam os nomes do procedimento.
- Procedimento empacotado: conjunto de instruções que o agente de código lê do JAR.
- Archetype: molde que gera projetos de aplicação a partir de um modelo.
- Agente de código: programa que lê o procedimento e executa a geração.
- Baseline: estado atual dos testes antes da mudança.
- Template: modelo de texto usado como base para gerar outro texto.
- Implement: comando que executa as tarefas; por exemplo, `/speckit.implement`.

2. Mapa de fases do SpecKit pleno

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Renomear os arquivos e atualizar mapa e testes | US1 | P1 | Phase 3 | — | Atualizar as três suítes de contrato existentes |
| Fase 2 | Atualizar as mensagens de parada | US2 | P2 | Phase 4 | Fase 1 | Sem testes novos |
| Fase 3 | Atualizar as referências cruzadas do procedimento | US3 | P3 | Phase 5 | Fase 1, Fase 2 | Sem testes novos |
| Fase 4 | Atualizar as referências históricas em specs | US4 | P4 | Phase 6 | Fase 1, Fase 2, Fase 3 | Sem testes novos |

FASEAMENTO: DETECTADO (4 fases, via plano (tabela))

Pré-requisitos:
- Phase 1: Setup
- Phase 2: Foundational
- Fase final: Polish

Dependências:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Phase 3+ (Fase N): depende de Foundational + Depende de.
- Polish: depende de todas as fases de feature.

Testes:
- Use a coluna Testes como fonte.
- TDD: tarefas de teste antes da implementação.
- Atualizar suítes existentes: tarefas de atualização na fase indicada.
- Sem testes novos: nenhuma tarefa de teste.
- Não informado: aplicar spec/plan/constitution; default sem testes novos.
- Nesta feature, a Fase 1 atualiza as 12 linhas das 3 suítes de contrato existentes; as Fases 2, 3 e 4 não criam testes novos.

MVP:
- Não rotule a Fase 1 como MVP; a spec proíbe o rótulo. A primeira fatia é a Fase 1, mas o nome "MVP" não deve ser usado no `tasks.md`.

## Como executar por fase da feature

Caminho canônico: `/speckit-gen/implement` (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement` Implemente somente a Phase 3: User Story 1 - Fase 1 — Renomear os arquivos e atualizar mapa e testes. Não execute as demais.

- Fase 2:
  `/speckit.implement` Implemente somente a Phase 4: User Story 2 - Fase 2 — Atualizar as mensagens de parada. Requer Fase 1. Não execute as demais.

- Fase 3:
  `/speckit.implement` Implemente somente a Phase 5: User Story 3 - Fase 3 — Atualizar as referências cruzadas do procedimento. Requer Fase 1, Fase 2. Não execute as demais.

- Fase 4:
  `/speckit.implement` Implemente somente a Phase 6: User Story 4 - Fase 4 — Atualizar as referências históricas em specs. Requer Fase 1, Fase 2, Fase 3. Não execute as demais.

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".
- Substitua `/speckit.implement` pelo comando detectado em `## SAÍDA`.

3. Artefatos disponíveis
- plan.md: presente
- spec.md: presente
- data-model.md: presente
- contracts/: presente (`rename-manifest.md`)
- research.md: presente
- quickstart.md: presente
- constitution: presente
- tasks template: presente

4. Convenções do projeto para as tarefas
- Estrutura e caminhos: o procedimento fica em `src/main/resources/llm-maven-flags-inference/`, com cinco subpastas e distribuição 2/8/10/6/4; as três suítes ficam em `src/test/archetype-post-generate/`; as specs históricas ficam em `specs/017-recompose-procedure-files/` e `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/`.
- Build: `mvn clean test` como baseline; no fim, `mvn clean install -Darchetype.test.skip=true`. Não executar `mvn clean integration-test`.
- Testes: suítes Groovy na fase `test` via `run-archetype-post-generate-tests.groovy`; JUnit 4.13.2; não há lint local. A Fase 1 atualiza 4 linhas em cada uma das três suítes, totalizando 12 linhas.
- Lint: não identificado; o projeto não tem lint local.
- Framework de testes: suítes Groovy próprias e JUnit 4.13.2 nos módulos gerados.
- Nomes e módulos: nomes em kebab-case, numeral de dois dígitos e extensão `.md` ou `.json`; nenhum módulo novo é criado.
- CI: GitHub Actions em `windows-latest` com JDK 21; `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Nesta feature, as fixtures de integração não são executadas.
- Fontes: `specs/030-simplificar-filenames-em-llm-maven-flags/plan.md`; `spec.md`; `data-model.md`; `contracts/rename-manifest.md`; `research.md`; `quickstart.md`; `.specify/memory/constitution.md`; `.specify/templates/tasks-template.md`; `pom.xml`; `README.md`; `.github/workflows/ci.yml`.

5. Instruções de geração de tarefas
- Leia plan.md, spec.md, os artefatos disponíveis e a constitution.
- Use o tasks template como estrutura.
- Phase 1: Setup.
- Phase 2: Foundational.
- Phase 3+: uma fase por user story, usando a tabela da seção 2.
- Fase final: Polish.
- Use a tabela da seção 2 como contrato.
- Reproduza as colunas Depende de e Testes no tasks.md.
- Inclua a seção "Dependências & Ordem de Execução" com as regras acima.
- Inclua a linha "Tests:" com o resumo da coluna Testes.
- Não invente dependências nem testes.
- Nomeie cada fase de user story como "Phase N: User Story K - Fase M — <nome> (Priority: PM)".
- Não crie fases de feature próprias; não renumere.
- Inclua o bloco PHASE-MAP v1 e o bloco "Como executar por fase da feature" no topo do tasks.md; ele é o Mapa de fases.
- Preserve os nomes e a ordem das fases quando existirem.
- Use o formato - [ ] T001 [P?] [US?] Descrição com caminho.
- Use [P] apenas em tarefas paralelizáveis, com arquivos diferentes e sem dependência de tarefa incompleta.
- Use [USn] apenas nas fases de user story.
- Gere tarefas de teste somente se a spec, o plano, a constitution ou a entrada pedirem TDD/testes.
- Nesta feature, a Fase 1 gera tarefas de atualização das 3 suítes existentes; as Fases 2, 3 e 4 não geram tarefas de teste novo.
- Se não houver pedido de testes, não gere tarefas de teste.
- Use caminhos exatos de arquivo.
- Cite `data-model.md` e `Entity.field` nos tasks que implementam campos restritos.
- Inclua grafo de dependências, exemplos de paralelismo, critérios de teste independentes e estratégia de entrega incremental.
- No `tasks.md`, não use o rótulo "🎯 MVP" na Phase 3; a spec proíbe declarar a Fase 1 como MVP.
- Não crie uma seção "Faseamento"; use "Mapa de fases".
- Não use tasks.md anterior.
- Não invente escopo; derive tudo da spec, do plano e dos artefatos.
- Respeite a constitution e justifique violações quando o template exigir.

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
| Spec | Especificação da feature. | Contexto da feature |
| Plan | Plano técnico da feature. | Contexto da feature |
| Tasks | Lista de tarefas da feature. | Contexto da feature |
| SpecKit | Conjunto de comandos e artefatos que organizam a especificação, o plano e as tarefas. | Contexto da feature |
| Fase | Etapa fechada da entrega, com resultado próprio. | Mapa de fases |
| User story | História de usuário; por exemplo, US1. | Mapa de fases |
| Prioridade | Ordem de importância; P1 é a mais alta. | Mapa de fases |
| Phase | Fase de tarefa do SpecKit; por exemplo, Phase 3. | Mapa de fases |
| PHASE-MAP | Tabela que liga cada fase da feature a uma fase de tarefa. | Mapa de fases |
| Setup | Fase de preparação do projeto. | Pré-requisitos |
| Foundational | Fase de base que bloqueia as user stories. | Pré-requisitos |
| Polish | Fase final de acabamento. | Pré-requisitos |
| MVP | Menor fatia entregável; não usar para a Fase 1 desta feature. | Testes |
| Task | Tarefa; unidade de trabalho do tasks.md. | Instruções |
| [P] | Marca de tarefa paralelizável. | Instruções |
| [USn] | Marca que liga a tarefa à user story n. | Instruções |
| Checkpoint | Ponto de parada para validar uma fase. | Instruções |
| TDD | Test-driven development; escrever o teste antes do código. | Testes |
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
| Implement | Comando que executa as tarefas; por exemplo, `/speckit.implement`. | Instruções |

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo do MVP e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA, regenere o tasks.md por completo, renumere T001... e reavalie fases, dependências, paralelismo, MVP e critérios de teste.
- Em CRIAÇÃO, crie o tasks.md do zero.
- Não use o tasks.md anterior como base.
- Não rotule a Fase 1 como MVP; a spec proíbe o rótulo.
