/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature: Documentação do Sistema de Modularização C2
Plan: `specs/023-c2-modular-monolith-domain-part5-modularization-docs/plan.md`
Spec: `specs/023-c2-modular-monolith-domain-part5-modularization-docs/spec.md`
Objetivo: transformar o README na explicação pública e coerente do sistema C2, com diagrama, exemplo Cliente → Produto, contrato por funcionalidade, fonte única, guarda, oráculo, limites, testes e integração contínua.

2. Mapa de fases do SpecKit pleno

PHASE-MAP v1
MODE: PHASED

| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Liberar os termos da F4 no teste | US1 | P1 | Phase 3 | — | Atualizar o check 3.9.11 de `ReadmeConsistencyTest.groovy`; sem testes novos |
| Fase 2 | Remover a contagem fixa de pastas do README | US2 | P2 | Phase 4 | Fase 1 | Sem testes novos; o check 3.3 continua verde |
| Fase 3 | Bloquear contagens de pastas no teste | US3 | P3 | Phase 5 | Fase 2 | Ampliar o check 3.3 de `ReadmeConsistencyTest.groovy`; sem testes novos |
| Fase 4 | Abrir a seção do sistema no README | US4 | P4 | Phase 6 | Fase 3 | Sem testes novos; validar pela leitura do README |
| Fase 5 | Documentar arquitetura, contrato e fonte única | US5 | P5 | Phase 7 | Fase 4 | Sem testes novos; validar pela leitura do README |
| Fase 6 | Documentar oráculo, limites, testes e CI | US6 | P6 | Phase 8 | Fase 5 | Sem testes novos; validar pela leitura do README |
| Fase 7 | Guarda anti-drift da nova seção | US7 | P7 | Phase 9 | Fase 6 | Acrescentar o bloco 3.10 em `ReadmeConsistencyTest.groovy` com 11 checagens |

FASEAMENTO: DETECTADO (7 fases, via plano (tabela))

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

Nesta feature, a coluna Testes indica **atualizar a suíte existente** nas Fases 1, 3 e 7, e **sem testes novos** nas Fases 2, 4, 5 e 6. Portanto, gere tarefas de alteração de teste apenas dentro das Fases 1, 3 e 7, com caminho exato do arquivo.

## Como executar por fase da feature

Caminho canônico: /speckit-gen-implement (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement` Implemente somente a Phase 3: User Story 1 - Fase 1 — Liberar os termos da F4 no teste. Não execute as demais.

- Fase 2:
  `/speckit.implement` Implemente somente a Phase 4: User Story 2 - Fase 2 — Remover a contagem fixa de pastas do README. Requer Fase 1. Não execute as demais.

- Fase 3:
  `/speckit.implement` Implemente somente a Phase 5: User Story 3 - Fase 3 — Bloquear contagens de pastas no teste. Requer Fase 2. Não execute as demais.

- Fase 4:
  `/speckit.implement` Implemente somente a Phase 6: User Story 4 - Fase 4 — Abrir a seção do sistema no README. Requer Fase 3. Não execute as demais.

- Fase 5:
  `/speckit.implement` Implemente somente a Phase 7: User Story 5 - Fase 5 — Documentar arquitetura, contrato e fonte única. Requer Fase 4. Não execute as demais.

- Fase 6:
  `/speckit.implement` Implemente somente a Phase 8: User Story 6 - Fase 6 — Documentar oráculo, limites, testes e CI. Requer Fase 5. Não execute as demais.

- Fase 7:
  `/speckit.implement` Implemente somente a Phase 9: User Story 7 - Fase 7 — Guarda anti-drift da nova seção. Requer Fase 6. Não execute as demais.

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".
- Substitua `<IMPLEMENT_COMMAND>` pelo comando detectado em `## SAÍDA`.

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
- Estrutura e caminhos: um módulo Maven raiz, sem agregador; `README.md` na raiz; suítes Groovy planas em `src/test/archetype-post-generate/`; runner em `src/test/groovy/run-archetype-post-generate-tests.groovy`; fixtures em `src/test/resources/projects/`; recursos do parcial em `src/test/resources/partial/`; workflow em `.github/workflows/ci.yml`.
- Build: `mvn -B clean test`.
- Testes: `mvn -B test` ou `mvn -B clean test` para as suítes Groovy; `mvn -B clean integration-test` para as 26 fixtures; os comandos opt-in do CI são `mvn -B test "-Deda.combined=true"`, `mvn -B test "-Deda.verify.parity=true"` e `mvn -B test "-Deda.verify.installed.jar=true"`.
- Lint: não identificado.
- Framework de testes: runner Groovy próprio (`run-archetype-post-generate-tests.groovy`); JUnit 5 apenas nos projetos gerados pelas fixtures.
- Nomes e módulos: suítes em `*Test.groovy`; âncoras do README em kebab-case (`<a id="..." name="...">`); checagens numeradas por assunto (`3.3`, `3.9.11`, `3.10.1`–`3.10.11`); tarefas no formato `- [ ] TNNN [P?] [US?] Descrição com caminho`.
- CI: `.github/workflows/ci.yml`, seis passos na ordem shell → parcial → cenário combinado → oráculo → fixtures → JAR instalado.
- Fontes: `plan.md` (Technical Context, Project Structure, Faseamento), `spec.md` (User Stories, FRs, SCs), `pom.xml`, `src/test/groovy/run-archetype-post-generate-tests.groovy`, `.github/workflows/ci.yml`, `README.md`, `.specify/memory/constitution.md`.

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

Orientações específicas desta feature:
- O único código tocado é `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy`; o resto é `README.md`.
- Setup e Foundational não têm escopo novo: as 54 suítes já existem e o build já passa. Registre apenas a confirmação do pré-requisito; não crie tarefa artificial.
- Nas Fases 1, 3 e 7, a tarefa de teste é a própria entrega (alterar o check); não crie tarefa de teste separada da tarefa de mudança.
- Toda tarefa que mexe em `README.md` deve citar a linha ou a âncora exata do plano: `README.md:78` (índice), `README.md:680` (mapa/22 pastas), `README.md:1597` (inserção da seção) e `README.md:2258-2265` (seção de CI).
- A contraprova (inserir token proibido e conferir falha) é parte do aceite da fase; se virar tarefa, marque como validação temporária e inclua a restauração do README.
- O Polish cobre apenas verificação final: `mvn -B clean test` com 54/54 suítes, `git status --short` sem arquivos de produção alterados e conferência de que `specs/018` a `specs/022` permanecem intactas.
- Não proponha alteração em `.github/workflows/ci.yml`; ele é apenas fonte de verdade dos seis passos.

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
| Fase | Fatia do trabalho implementável, testável e demonstrável sozinha. | Mapa de fases |
| User Story | Descrição curta de uma necessidade de quem usa o sistema. | Mapa de fases |
| Prioridade (P) | Ordem de importância; P1 vem antes de P2. | Mapa de fases |
| Tarefa (T) | Menor unidade executável do tasks.md, com caminho de arquivo. | Instruções |
| Runner | Programa que executa todas as suítes Groovy do projeto. | Convenções |
| Suíte | Conjunto de verificações automáticas em um arquivo `.groovy`. | Convenções |
| Fixture | Cenário de teste fixo com uma combinação de opções. | Convenções |
| Snapshot | Retrato congelado de um conjunto de arquivos para comparação. | Convenções |
| Anti-drift | Guarda que falha quando a documentação se afasta do código. | Convenções |
| Opt-in | Modo ligado só quando alguém pede explicitamente. | Convenções |
| CI | Integração contínua: execução automática de build e testes. | Convenções |
| POM | Project Object Model: arquivo que descreve o build do Maven. | Contexto |
| MVP | Minimum Viable Product: menor versão que entrega valor. | Instruções |
| Polish | Fase final de acabamento e verificação. | Mapa de fases |
| Contraprova | Teste que altera o texto de propósito para provar que a guarda falha. | Instruções |
| Âncora | Marcador `name` no HTML que permite link direto para uma seção. | Convenções |

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo do MVP e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA, regenere o tasks.md por completo, renumere T001... e reavalie fases, dependências, paralelismo, MVP e critérios de teste.
- Em CRIAÇÃO, crie o tasks.md do zero.
- Não use o tasks.md anterior como base.
