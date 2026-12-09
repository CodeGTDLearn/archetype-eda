/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature: Remoção do Mecanismo de Autenticação JWT do Archetype
Plan: specs/024-remover-mecanismo-autenticacao-jwt/plan.md
Spec: specs/024-remover-mecanismo-autenticacao-jwt/spec.md
Objetivo: remover o JWT do artefato e do módulo gerado, preservando o exemplo administrativo e mantendo as guardas de contagem e o build verdes.

2. Mapa de fases do SpecKit pleno

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Retirar o JWT do módulo gerado | US1 | P1 | Phase 3 | — | Sem testes novos; inspeção da árvore gerada |
| Fase 2 | Retirar o JWT do catálogo e do empacotamento | US2 | P2 | Phase 4 | — | Sem testes novos; contagem do catálogo |
| Fase 3 | Retirar o JWT do pós-processador | US3 | P3 | Phase 5 | — | Sem testes novos; inspeção do script composto |
| Fase 4 | Retirar o JWT das guardas e fixtures | US4 | P4 | Phase 6 | Fase 1, Fase 2, Fase 3 | Atualizar suítes existentes; 45 suítes e 26 fixtures |
| Fase 5 | Atualizar documentação e procedimento | US5 | P5 | Phase 7 | Fase 1, Fase 2, Fase 3, Fase 4 | Sem testes novos; executar as duas suítes de documentação |
| Fase 6 | Provar a ausência e a saúde do build | US6 | P6 | Phase 8 | Fase 1, Fase 2, Fase 3, Fase 4, Fase 5 | Sem testes novos; executar a bateria de quatro comandos |

FASEAMENTO: DETECTADO (6 fases, via plano (tabela))

Tests: Fase 1–3 sem testes novos (inspeção e contagem); Fase 4 atualiza suítes existentes; Fase 5–6 sem testes novos (executam suítes e bateria existentes).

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
- Atualizar suítes existentes: tarefas de atualização na fase indicada.
- Sem testes novos: nenhuma tarefa de teste.

## Como executar por fase da feature

Caminho canônico: /speckit-gen-implement (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  /speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Retirar o JWT do módulo gerado (Priority: P1). Não execute as demais.

- Fase 2:
  /speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Retirar o JWT do catálogo e do empacotamento (Priority: P2). Não execute as demais.

- Fase 3:
  /speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Retirar o JWT do pós-processador (Priority: P3). Não execute as demais.

- Fase 4:
  /speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Retirar o JWT das guardas e fixtures (Priority: P4). Requer Fase 1, Fase 2, Fase 3. Não execute as demais.

- Fase 5:
  /speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Atualizar documentação e procedimento (Priority: P5). Requer Fase 1, Fase 2, Fase 3, Fase 4. Não execute as demais.

- Fase 6:
  /speckit.implement Implemente somente a Phase 8: User Story 6 - Fase 6 — Provar a ausência e a saúde do build (Priority: P6). Requer Fase 1, Fase 2, Fase 3, Fase 4, Fase 5. Não execute as demais.

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".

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
- Estrutura e caminhos: archetype Maven com `src/main/groovy`, `src/main/resources/META-INF`, `src/main/resources/archetype-resources`, `src/main/resources/llm-maven-flags-inference`, `src/test/archetype-post-generate`, `src/test/groovy` e `src/test/resources/projects`.
- Build: `mvn -B clean test`; `mvn -B clean install "-Darchetype.test.skip=true"`; `mvn -B clean integration-test`; `mvn -B test "-Deda.verify.installed.jar=true"`.
- Testes: runner Groovy em `src/test/groovy/run-archetype-post-generate-tests.groovy`; suítes em `src/test/archetype-post-generate`; fixtures de integração em `src/test/resources/projects`.
- Lint: não identificado.
- Framework de testes: runner Groovy próprio; JUnit 4.13.2 declarado no `pom.xml`, sem testes Java no projeto.
- Nomes e módulos: `property-<NN>-<flag>.xml`, `fileset-<NN>-<flag>.xml`, `body-<NN>-<papel>.groovy`, `variables-<NN>-<flag>.groovy`, `snippet-<NN>-<flag>.groovy`, `generator-<NN>-<flag>.groovy`, `*Test.groovy`.
- CI: `.github/workflows/ci.yml`, `windows-latest`, JDK 21.
- Fontes: `plan.md`, `spec.md`, `pom.xml`, `README.md`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`, `.specify/templates/tasks-template.md`.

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
- Use o formato `- [ ] T001 [P?] [US?] Descrição com caminho`.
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
| Tasks | Lista de tarefas que o implementador executa. | Status e metadiretrizes |
| Plan | Documento que descreve como implementar a feature. | Contexto |
| Spec | Documento que descreve o que a feature deve fazer. | Contexto |
| PHASE-MAP | Mapa que liga fases da feature a fases de tarefa. | Seção 2 |
| Setup | Fase inicial de preparação. | Seção 2 |
| Foundational | Fase de base que bloqueia as demais. | Seção 2 |
| Polish | Fase final de acabamento. | Seção 2 |
| MVP | Minimum Viable Product: menor fatia que entrega valor de ponta a ponta. | Seção 5 |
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
| Constitution | Documento com os princípios obrigatórios do projeto. | Instruções |

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo do MVP e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em CRIAÇÃO, crie o tasks.md do zero.
- Não use o tasks.md anterior como base.
