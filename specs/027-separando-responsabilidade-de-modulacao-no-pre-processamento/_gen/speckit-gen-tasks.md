/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature: 027-separando-responsabilidade-de-modulacao-no-pre-processamento
Plan: specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/plan.md
Spec: specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/spec.md
Objetivo: individualizar a modulação em um prompt próprio do procedimento empacotado, ajustar os testes de contrato e atualizar o README nos 10 pontos afetados, sem mudar o comportamento de `moduleType`.

2. Mapa de fases do SpecKit pleno

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Procedimento com dono único de modulação e build no estado da base | US1 | P1 | Phase 3 | — | Atualizar suítes existentes |
| Fase 2 | README: estrutura, linha do tempo e glossário | US2 | P2 | Phase 4 | Fase 1 | Não informado |
| Fase 3 | README: pasta de prompts e seção de modulação | US3 | P3 | Phase 5 | Fase 2 | Atualizar suítes existentes |
| Fase 4 | README: flags, allowlist e grafo | US4 | P4 | Phase 6 | Fase 3 | Não informado |
| Fase 5 | README: build e sanity check | US5 | P5 | Phase 7 | Fase 4 | Não informado |

FASEAMENTO: DETECTADO (5 fases, via plano (tabela))

Pré-requisitos:
- Phase 1: Setup
- Phase 2: Foundational
- Fase final: Polish (Phase 8)

Dependências:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Phase 3 (Fase 1): depende de Foundational.
- Phase 4 (Fase 2): depende de Foundational + Fase 1.
- Phase 5 (Fase 3): depende de Foundational + Fase 2.
- Phase 6 (Fase 4): depende de Foundational + Fase 3.
- Phase 7 (Fase 5): depende de Foundational + Fase 4.
- Polish (Phase 8): depende de todas as fases de feature.

Testes:
- Use a coluna Testes como fonte.
- Atualizar suítes existentes: tarefas de atualização nas fases 1 e 3.
- Não informado: aplicar spec, plano e constitution; default sem testes novos (fases 2, 4 e 5).

## Como executar por fase da feature

Caminho canônico: /speckit-gen/implement (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  /speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Procedimento com dono único de modulação e build no estado da base. Não execute as demais.

- Fase 2:
  /speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — README: estrutura, linha do tempo e glossário. Requer Fase 1. Não execute as demais.

- Fase 3:
  /speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — README: pasta de prompts e seção de modulação. Requer Fase 2. Não execute as demais.

- Fase 4:
  /speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — README: flags, allowlist e grafo. Requer Fase 3. Não execute as demais.

- Fase 5:
  /speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — README: build e sanity check. Requer Fase 4. Não execute as demais.

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase.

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
- Estrutura e caminhos: `src/main/resources/llm-maven-flags-inference/` (5 pastas: `01-inicializacao`, `02-procedimento-do-agente`, `03-regras-de-formacao-do-contrato`, `04-templates-de-contrato`, `05-referencias-normativas-do-procedimento`); testes em `src/test/archetype-post-generate/`; README na raiz.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` (CI) ou `mvn clean install` (README).
- Testes: `mvn -B test`; integração: `mvn -B clean integration-test`; JAR instalado: `mvn -B test "-Deda.verify.installed.jar=true"`.
- Lint: não identificado.
- Framework de testes: suítes Groovy orquestradas por `src/test/groovy/run-archetype-post-generate-tests.groovy`; JUnit 4.13.2 em escopo de teste.
- Nomes e módulos: arquivos do procedimento seguem `NN-<descrição>.md`; a ordem por nome é a ordem de execução; testes seguem `<Assunto>ContractTest.groovy`.
- CI: `.github/workflows/ci.yml` em `windows-latest` com JDK 21.
- Fontes: `plan.md`, `spec.md`, `pom.xml`, `.github/workflows/ci.yml`, `README.md`, `.specify/memory/constitution.md`, árvore de pastas.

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
- Se não houver pedido de testes, não gere tarefas de teste.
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
| Tasks | Documento que quebra o plano em tarefas executáveis. | Seção 1 e 6. |
| Fase | Fatia implementável, testável e demonstrável do use case. | Seção 2. |
| User story | História de usuário que descreve uma fase. | Seção 2. |
| PHASE-MAP | Tabela que liga fase da feature, prioridade e fase de tarefa. | Seção 2. |
| PHASE | Fase de tarefa do Spec Kit (Setup, Foundational, user story, Polish). | Seção 2. |
| MVP | Menor fatia que entrega valor de ponta a ponta. | Seção 5. |
| Procedimento empacotado | Conjunto de prompts que o agente lê do JAR. | Seções 1 e 4. |
| Prompt | Instrução que o agente segue. | Seção 2. |
| Contrato | JSON que descreve a entidade e os campos. | Seção 3. |
| Suíte | Conjunto de testes. | Seção 4. |
| CI | Integração contínua: robô que roda o build a cada mudança. | Seção 4. |
| JAR | Arquivo empacotado do archetype. | Seção 4. |
| Tarefa | Unidade pequena de trabalho com caminho de arquivo. | Seção 5. |
| Paralelizável | Tarefa que pode rodar ao mesmo tempo que outra. | Seção 5. |

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo do MVP e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA, regenere o tasks.md por completo, renumere T001... e reavalie fases, dependências, paralelismo, MVP e critérios de teste.
- Em CRIAÇÃO, crie o tasks.md do zero.
- Não use o tasks.md anterior como base.