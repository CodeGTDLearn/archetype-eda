/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature: Remoção do Suporte Logback/ELK do Archetype
Plan: specs/025-remover-mecanismo-logback-elk/plan.md
Spec: specs/025-remover-mecanismo-logback-elk/spec.md
Objetivo: remover por completo Logback e ELK do archetype, deixando o tema log apenas como trabalho futuro.

2. Mapa de fases do SpecKit pleno

PHASE-MAP v1
MODE: PHASED

| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Artefatos Logback/ELK fora da árvore gerada | US1 | P1 | Phase 3 | — | Suítes de fileset/template e fixtures |
| Fase 2 | Flags e pós-processamento de log removidos | US2 | P2 | Phase 4 | Fase 1 | Suítes de catálogo/pós-processador e fixtures |
| Fase 3 | Matriz de fixtures sem resíduos | US3 | P3 | Phase 5 | Fase 2 | `FixturesMatrixTest` |
| Fase 4 | README técnico reconciliado | US4 | P4 | Phase 6 | Fase 2 | `ReadmeConsistencyTest` |
| Fase 5 | Roadmap e constitution com o log no futuro | US5 | P5 | Phase 7 | Fase 2 | Build completo e conferência da constitution |

FASEAMENTO: DETECTADO (5 fases, via plano (tabela))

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
- A spec e o plano pedem atualização de suítes de contrato e fixtures; gere tarefas de atualização de testes, não TDD novo.
- Fase 1: atualizar `FilesetConsistencyTest`, `CatalogSyncContractTest`, `DestinationContractTest`, `FileRenameContractTest`, `TemplateGuardSemanticsTest`, `EntityContractLombokParityTest` e as fixtures afetadas.
- Fase 2: atualizar `MetadataContractTest`, `BuildArtifactsTest`, `CatalogFragmentContractTest`, `CatalogSyncContractTest`, `DestinationContractTest`, `FileRenameContractTest`, `SnippetAbsentPropertyTest`, `PostProcessorPipelineTest` e `ProcedureContractTest`.
- Fase 3: `FixturesMatrixTest`.
- Fase 4: `ReadmeConsistencyTest`.
- Fase 5: build completo e conferência da constitution.

## Como executar por fase da feature

Caminho canônico: `/speckit-gen-implement` (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  /speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Artefatos Logback/ELK fora da árvore gerada. Não execute as demais.

- Fase 2:
  /speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Flags e pós-processamento de log removidos. Requer Fase 1. Não execute as demais.

- Fase 3:
  /speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Matriz de fixtures sem resíduos. Requer Fase 2. Não execute as demais.

- Fase 4:
  /speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — README técnico reconciliado. Requer Fase 2. Não execute as demais.

- Fase 5:
  /speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Roadmap e constitution com o log no futuro. Requer Fase 2. Não execute as demais.

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve nomes e ordem; não renomeie.
- Use "Fase" em português.
- Se a coluna Depende de for "—", omita "Requer ...".
- Substitua `/speckit.implement` pelo comando detectado.

3. Artefatos disponíveis
- plan.md: presente
- spec.md: presente
- data-model.md: presente
- contracts/: presente
- research.md: presente
- quickstart.md: presente
- constitution: presente
- tasks template: presente

4. Convenções do projeto para as tarefas
- Estrutura e caminhos: o artefato usa `src/main/groovy/`, `src/main/resources/META-INF/maven/`, `src/main/resources/META-INF/archetype_post_generate_{body,variables,generators,snippets}/`, `src/main/resources/archetype-resources/`, `src/main/resources/llm-maven-flags-inference/`, `src/test/archetype-post-generate/`, `src/test/groovy/run-archetype-post-generate-tests.groovy` e `src/test/resources/projects/`. Fonte: `plan.md`, seção Project Structure.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` para build e suítes unitárias. Fonte: `.github/workflows/ci.yml`.
- Testes: `mvn -B clean integration-test` para as fixtures; `mvn -B test "-Deda.verify.installed.jar=true"` para a checagem do JAR instalado. Fonte: `.github/workflows/ci.yml`.
- Lint: não identificado; o projeto não tem lint local. Fonte: `README.md` e a constitution.
- Framework de testes: suítes Groovy no runner; JUnit 4.13.2 em escopo de teste; fixtures via `maven-archetype-plugin`. Fonte: `pom.xml` e `README.md`.
- Nomes e módulos: tarefas no formato `T001`; fases de user story como `Phase N: User Story K - Fase M — <nome> (Priority: PM)`; `[P]` para paralelismo; `[USn]` para user story. Fonte: `tasks-template.md`.
- CI: `.github/workflows/ci.yml`, `windows-latest`, JDK 21.
- Fontes: `plan.md`, `spec.md`, `data-model.md`, `contracts/catalog-contract.md`, `research.md`, `quickstart.md`, `.specify/memory/constitution.md`, `.specify/templates/tasks-template.md`, `pom.xml`, `.github/workflows/ci.yml`.

5. Instruções de geração de tarefas
- Leia plan.md, spec.md, os artefatos disponíveis e a constitution.
- Use o tasks template como estrutura.
- Phase 1: Setup.
- Phase 2: Foundational.
- Phase 3+: uma fase por user story, usando a tabela da seção 2.
- Fase final: Polish (Phase 8).
- Use a tabela da seção 2 como contrato.
- Reproduza as colunas Depende de e Testes no tasks.md.
- Inclua a seção "Dependências & Ordem de Execução" com as regras acima.
- Inclua a linha "Tests:" com o resumo da coluna Testes.
- Não invente dependências nem testes.
- Nomeie cada fase de user story como "Phase N: User Story K - Fase M — <nome> (Priority: PM)".
- Não crie fases de feature próprias; não renumere.
- Inclua o bloco PHASE-MAP v1 e o bloco "Como executar por fase da feature" no topo do tasks.md; ele é o Mapa de fases.
- Preserve nomes e ordem das fases.
- Use o formato `- [ ] T001 [P?] [US?] Descrição com caminho`.
- Use `[P]` apenas em tarefas paralelizáveis, com arquivos diferentes e sem dependência de tarefa incompleta.
- Use `[USn]` apenas nas fases de user story.
- Gere tarefas de teste de contrato/ajuste de suítes porque a spec e o plano pedem atualização de testes; não crie TDD novo.
- Use caminhos exatos de arquivo.
- Cite `data-model.md` e `Entity.field` nos tasks que implementam campos restritos.
- Inclua grafo de dependências, exemplos de paralelismo, critérios de teste independentes e MVP.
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
| Phase | Fase de tarefa do SpecKit pleno; agrupa tarefas de um mesmo momento. | Seção 2 e 5 |
| User Story | História de usuário da spec; vira uma fase de tarefa. | Seção 2 |
| Task | Menor unidade de trabalho executável, com ID, marcação e caminho. | Seção 5 |
| PHASE-MAP | Tabela que liga fase da feature, user story e fase de tarefa. | Seção 2 |
| Dependência | Fase ou tarefa que precisa terminar antes de outra começar. | Seção 2 |
| Paralelismo | Trabalho que pode rodar ao mesmo tempo sem conflito de arquivo. | Seção 5 |
| MVP | Menor entrega que já tem valor completo. | Seção 2 e 5 |
| Fixture | Cenário de teste que combina flags e verifica o projeto gerado. | Seção 2 e 4 |
| Suíte | Script de verificação que falha o build quando uma regra é violada. | Seção 4 |
| Contrato | Documento que fixa o comportamento externo esperado. | Seção 4 |

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo do MVP e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em CRIAÇÃO, crie o tasks.md do zero.
- Não use o tasks.md anterior como base.
