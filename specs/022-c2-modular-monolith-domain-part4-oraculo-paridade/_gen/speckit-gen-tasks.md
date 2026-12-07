/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature: Oráculo de Paridade entre as Saídas do Shell e do Parcial
Plan: specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/plan.md
Spec: specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/spec.md
Objetivo: comparar automaticamente a fatia que o caminho completo e o caminho parcial devem produzir igual, e falhar quando houver divergência.

2. Mapa de fases do SpecKit pleno

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Comparador de Fatias e Prova Sintética | US1 | P1 | Phase 3 | — | Quatro checagens sintéticas novas |
| Fase 2 | Registro da Suíte no Runner | US2 | P2 | Phase 4 | Fase 1 | Atualizar as checagens de cobertura e de consistência |
| Fase 3 | Comparação Ponta a Ponta Opt-in | US3 | P3 | Phase 5 | Fase 1 | Checagens novas do comparador real, executadas só no modo opt-in |
| Fase 4 | Contraprova Real | US4 | P4 | Phase 6 | Fase 3 | Contraprova real dentro da suíte de paridade |
| Fase 5 | Portão Opt-in na Integração Contínua | US5 | P5 | Phase 7 | Fase 3 | Sem testes novos; passo novo na CI |

FASEAMENTO: DETECTADO (5 fases, via plano (tabela))

Pré-requisitos:
- Phase 1: Setup
- Phase 2: Foundational
- Fase final: Polish

Dependências:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Phase 3 (Fase 1): depende de Foundational.
- Phase 4 (Fase 2): depende de Foundational e da Fase 1.
- Phase 5 (Fase 3): depende de Foundational e da Fase 1.
- Phase 6 (Fase 4): depende de Foundational e da Fase 3.
- Phase 7 (Fase 5): depende de Foundational e da Fase 3.
- Polish: depende de todas as fases de feature.

Testes:
- Fase 1: quatro checagens sintéticas novas, dentro do próprio arquivo da suíte.
- Fase 2: atualizar as checagens de cobertura e de consistência que amarram suítes, arquivos e runner.
- Fase 3: checagens novas do comparador real, executadas só com `-Deda.verify.parity=true`.
- Fase 4: contraprova real dentro da suíte de paridade.
- Fase 5: sem testes novos; o passo novo da integração contínua (CI, rotina automática que constrói e testa o projeto a cada mudança) executa a suíte existente.

## Como executar por fase da feature

Caminho canônico: /speckit-gen-implement (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  /speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Comparador de Fatias e Prova Sintética. Não execute as demais.

- Fase 2:
  /speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Registro da Suíte no Runner. Requer Fase 1. Não execute as demais.

- Fase 3:
  /speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Comparação Ponta a Ponta Opt-in. Requer Fase 1. Não execute as demais.

- Fase 4:
  /speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Contraprova Real. Requer Fase 3. Não execute as demais.

- Fase 5:
  /speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Portão Opt-in na Integração Contínua. Requer Fase 3. Não execute as demais.

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".
- Substitua `/speckit.implement` pelo comando real quando o projeto usar outro nome.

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
- Estrutura e caminhos: módulo Maven (ferramenta de build que compila, testa e empacota; exemplo: `mvn install`) raiz, que é uma parte separada do build (exemplo: o módulo que produz o shell), mais o projeto separado `feature-archetype/`; as verificações ficam em `src/test/archetype-post-generate/` e o runner em `src/test/groovy/run-archetype-post-generate-tests.groovy`; os cenários fixos (fixtures: combinações de opções usadas nos testes) ficam em `src/test/resources/projects/`. Fontes: `plan.md` (Structure Decision), `pom.xml`, `feature-archetype/pom.xml`.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` para o shell e `mvn -B -f feature-archetype/pom.xml clean install` para o parcial. Fontes: `.github/workflows/ci.yml`, `README.md`.
- Testes: `mvn -B clean test` (suítes do pós-processador, que é o programa que ajusta o projeto depois da geração), `mvn -B test "-Deda.verify.parity=true"` (oráculo de paridade), `mvn -B test "-Deda.combined=true"` (cenário combinado), `mvn -B clean integration-test` (fixtures) e `mvn -B test "-Deda.verify.installed.jar=true"` (artefato instalado, que é o produto final do build). Fontes: `plan.md` (Technical Context), `.github/workflows/ci.yml`.
- Lint: não identificado (o projeto não declara lint próprio; a checagem é feita pelas suítes). Fontes: `pom.xml`, `.github/workflows/ci.yml`.
- Framework de testes: suítes Groovy (linguagem dos scripts de verificação) executadas pelo runner na fase `test`, sem JUnit (biblioteca de testes para Java) nas suítes do gerador; os projetos gerados usam JUnit 5. Fontes: `README.md` (linhas 204–205), `src/test/groovy/run-archetype-post-generate-tests.groovy`, `.specify/memory/constitution.md`.
- Nomes e módulos: suítes seguem `<Assunto>Test.groovy`; cada suíte é registrada uma única vez na lista `suites` do runner; os modos caros são opt-in (modo ligado só quando pedido explicitamente) por propriedade `-D`; o código gerado é organizado por funcionalidade de domínio. Fontes: `plan.md` (Structure Decision), `.specify/memory/constitution.md` (P7), `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- CI: instala o shell, instala o parcial, roda o cenário combinado, as fixtures e as verificações opt-in; o passo novo de paridade entra depois do cenário combinado e antes das fixtures. Fontes: `.github/workflows/ci.yml` (linhas 29–52), `plan.md` (Fase 5).
- Fontes consultadas: `plan.md`, `spec.md`, `data-model.md`, `contracts/parity-oracle.md`, `research.md`, `quickstart.md`, `.specify/memory/constitution.md`, `.specify/templates/tasks-template.md`, `pom.xml`, `feature-archetype/pom.xml`, `.github/workflows/ci.yml`, `README.md`, `src/test/groovy/run-archetype-post-generate-tests.groovy`, `src/test/archetype-post-generate/CombinedScenarioTest.groovy`.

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
| Suíte | Conjunto de checagens automáticas; exemplo: um arquivo de verificação por assunto. | Contexto; Mapa de fases |
| Runner | Programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`. | Mapa de fases; Convenções |
| Opt-in | Modo ligado só quando alguém pede explicitamente. | Mapa de fases |
| Paridade | Igualdade entre a fatia gerada pelo caminho completo e a gerada pelo parcial. | Contexto |
| Fatia | Conjunto de arquivos que os dois caminhos devem produzir iguais. | Contexto |
| Shell | Estrutura inicial completa da aplicação. | Contexto |
| Parcial | Gerador que acrescenta uma funcionalidade a uma aplicação já existente. | Contexto |
| Contraprova | Alteração artificial feita de propósito para provar que a verificação detecta erro. | Mapa de fases |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: `entity-contract`. | Convenções |
| Integração contínua (CI) | Rotina automática que constrói e testa o projeto a cada mudança. | Mapa de fases; Convenções |
| Artefato | Produto final do build; exemplo: o JAR (Java ARchive: arquivo compactado com código e recursos) do arquétipo. | Convenções |
| PHASE-MAP | Tabela que liga cada fase da feature a uma fase de tarefas. | Mapa de fases |

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo do MVP (Minimum Viable Product: menor versão que entrega valor de ponta a ponta) e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA, regenere o tasks.md por completo, renumere T001... e reavalie fases, dependências, paralelismo, MVP e critérios de teste.
- Em CRIAÇÃO, crie o tasks.md do zero.
- Não use o tasks.md anterior como base.
