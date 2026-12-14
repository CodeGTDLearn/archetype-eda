/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature: Cópia seletiva do módulo filho guiada por política declarada
Plan: specs/029-monolith-modular-domain-modulation-refactoring/plan.md
Spec: specs/029-monolith-modular-domain-modulation-refactoring/spec.md
Objetivo: corrigir a cópia seletiva do módulo filho `domain-child`, excluindo o `ApiStarter.java` do filho e preservando a pasta `config/` do domínio, com política declarada, README e procedimento alinhados.

2. Mapa de fases do SpecKit pleno

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Política declarada de exclusões | US1 | P1 | Phase 3 | — | Atualizar a suíte da política |
| Fase 2 | Cópia seletiva guiada pela política | US2 | P2 | Phase 4 | Fase 1 | Atualizar a suíte do fluxo do filho |
| Fase 3 | README da modulação | US3 | P3 | Phase 5 | Fase 2 | Atualizar a suíte de consistência do README |
| Fase 4 | Procedimento empacotado | US4 | P4 | Phase 6 | Fase 3 | Atualizar a suíte de contrato do procedimento |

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

## Como executar por fase da feature

Caminho canônico: /speckit-gen/implement (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  /speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Política declarada de exclusões. Não execute as demais.

- Fase 2:
  /speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Cópia seletiva guiada pela política. Requer Fase 1. Não execute as demais.

- Fase 3:
  /speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — README da modulação. Requer Fase 2. Não execute as demais.

- Fase 4:
  /speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Procedimento empacotado. Requer Fase 3. Não execute as demais.

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase ou Phase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".
- Substitua `/speckit.implement` pelo comando detectado em `## SAÍDA`.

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
- Estrutura e caminhos: manter a estrutura do `plan.md`; os arquivos ficam em `src/main/resources/META-INF/archetype_post_generate_body/`, `src/main/resources/META-INF/archetype_post_generate_snippets/`, `src/main/resources/META-INF/archetype_post_generate_generators/`, `src/test/archetype-post-generate/`, `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/` e `README.md`.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` (paridade com o CI).
- Testes: `mvn -B test` (runner das suítes Groovy); `mvn -B clean integration-test` (fixtures).
- Lint: não identificado (não há lint local).
- Framework de testes: suítes Groovy via `run-archetype-post-generate-tests.groovy`; JUnit 4.13.2; fixtures de integração.
- Nomes e módulos: fragmentos `body-`, `snippet-`, `generator-` e `variables-`; pacote por funcionalidade; flags de ativação.
- CI: `windows-latest` com JDK 21; instala o archetype e roda as fixtures.
- Fontes: `pom.xml`; `.github/workflows/ci.yml`; `README.md`; `plan.md`; `spec.md`; `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/plan.md`.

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

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo do MVP e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA, regenere o tasks.md por completo, renumere T001... e reavalie fases, dependências, paralelismo, MVP e critérios de teste.
- Em CRIAÇÃO, crie o tasks.md do zero.
- Não use o tasks.md anterior como base.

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
| PHASE-MAP | Mapa que liga cada fase da feature à fase de tarefas. | Seção 2 |
| Setup | Preparação inicial do trabalho. | Seção 2 |
| Foundational | Base que precisa estar pronta antes das histórias. | Seção 2 |
| Polish | Polimento final depois das histórias. | Seção 2 |
| User story | História de usuário; fatia de valor. | Seção 2 |
| Fase | Fatia implementável, testável e demonstrável. | Seção 2 |
| Runner Groovy | Executor que roda as suítes de teste em Groovy. | Seção 4 |
| Fixture | Cenário de teste que gera um projeto. | Seção 4 |
| Maven Archetype | Molde que gera projetos a partir de um modelo. | Seção 4 |
| Constitution | Conjunto de princípios do projeto. | Seção 4 |
| CI | Integração contínua; build e testes automáticos. | Seção 4 |
