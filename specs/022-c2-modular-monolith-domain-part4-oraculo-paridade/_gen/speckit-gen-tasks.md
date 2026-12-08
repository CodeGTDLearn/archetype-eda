/speckit.tasks

STATUS DO ARTEFATO: REESCRITA COMPLETA
- tasks.md existente: C:\DEV\SCRIPTS\archetype-v2-eda\specs\022-c2-modular-monolith-domain-part4-oraculo-paridade\tasks.md
- spec/plan alterado depois do tasks: não
- Ação: regravar o tasks.md por completo.
- Não use o tasks.md anterior como base.

1. Contexto da feature
Feature: 022-c2-modular-monolith-domain-part4-oraculo-paridade — Oráculo de Paridade entre as Saídas do Shell e do Parcial
Plan: C:\DEV\SCRIPTS\archetype-v2-eda\specs\022-c2-modular-monolith-domain-part4-oraculo-paridade\plan.md
Spec: C:\DEV\SCRIPTS\archetype-v2-eda\specs\022-c2-modular-monolith-domain-part4-oraculo-paridade\spec.md
Objetivo: Criar um oráculo de paridade (comparação automática entre duas saídas que deveriam ser iguais) entre o caminho completo e o caminho parcial, comparando apenas a fatia compartilhada (conjunto de arquivos que os dois caminhos devem produzir iguais), provando a detecção com checagens sintéticas e uma contraprova real (alteração artificial feita de propósito para provar que a verificação detecta erro), mantendo o build padrão sem geração e instalando um passo opt-in (modo ligado só quando alguém pede explicitamente) na integração contínua (CI, rotina automática que constrói e testa o projeto a cada mudança).

2. Mapa de fases do SpecKit pleno

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Comparador de Fatias e Prova Sintética | US1 | P1 | Phase 3 | — | Quatro checagens sintéticas + normalização; registro no runner |
| Fase 2 | Registro da Suíte no Runner | US2 | P2 | Phase 4 | Fase 1 | Conferir cobertura, consistência e contagens |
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
- Phase 3+ (Fase N): depende de Foundational + Depende de.
- Polish: depende de todas as fases de feature.

Testes:
- Use a coluna Testes como fonte.
- TDD (Test-Driven Development: prática de escrever o teste antes do código) quando a spec, o plano ou a constitution exigirem.
- Atualizar suítes existentes: tarefas de atualização na fase indicada.
- Sem testes novos: nenhuma tarefa de teste.
- Não informado: aplicar spec/plano/constitution; padrão sem testes novos.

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
- Use o idioma detectado: Fase ou Phase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".
- Substitua o comando pelo comando detectado em `## SAÍDA` (neste projeto: /speckit.implement).

3. Artefatos disponíveis
- plan.md: presente
- spec.md: presente
- data-model.md: presente
- contracts/: presente (contém `parity-oracle.md`)
- research.md: presente
- quickstart.md: presente
- constitution: presente
- tasks template: presente

4. Convenções do projeto para as tarefas
- Estrutura e caminhos: módulo Maven (ferramenta que compila, testa e empacota projetos Java) raiz em `pom.xml`, com empacotamento `maven-archetype`, e projeto Maven separado do parcial em `feature-archetype/pom.xml`; suítes em `src/test/archetype-post-generate/`; runner (programa que executa as suítes) em `src/test/groovy/run-archetype-post-generate-tests.groovy`; fixtures (cenários de teste fixos) em `src/test/resources/projects/`; CI em `.github/workflows/ci.yml`.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` para o shell (estrutura inicial completa da aplicação) e `mvn -B -f feature-archetype/pom.xml clean install` para o parcial (gerador que acrescenta uma funcionalidade a uma aplicação já existente).
- Testes: `mvn -B clean test` para as suítes padrão; `mvn -B test "-Deda.verify.parity=true"` para a comparação real; `mvn -B test "-Deda.combined=true"` para o cenário combinado; `mvn -B clean integration-test` para as fixtures.
- Lint: não identificado.
- Framework de testes: scripts Groovy (linguagem de script que roda na máquina virtual Java) 4.0.28, sem JUnit, avaliados pelo runner pelo `groovy-maven-plugin` na fase `test`; o surefire cobre apenas `**/*Test.java`. A constitution declara JUnit 5 para os projetos gerados.
- Nomes e módulos: groupId `com.eda-archetype`; artifactIds `eda-archetype` (shell) e `eda-feature-archetype` (parcial); versão `0.0.1-SNAPSHOT`; suítes seguem `<Assunto>Test.groovy`; código gerado organizado por funcionalidade (Princípio III da constitution).
- CI: GitHub Actions em `windows-latest` com JDK 21 (Java Development Kit: conjunto de ferramentas para compilar e rodar Java), distribuição zulu; passos: instalar shell, instalar parcial, cenário combinado opt-in, fixtures, contrato do JAR instalado opt-in.
- Fontes: `pom.xml`, `.github/workflows/ci.yml`, `src/test/groovy/run-archetype-post-generate-tests.groovy`, `plan.md`, `spec.md`, `data-model.md`, `contracts/parity-oracle.md`, `research.md`, `quickstart.md`, `.specify/memory/constitution.md`, `.specify/templates/tasks-template.md`.

5. Instruções de geração de tarefas
- Leia plan.md, spec.md, os artefatos disponíveis e a constitution.
- Use o tasks template (`.specify/templates/tasks-template.md`) como estrutura.
- Phase 1: Setup (instalar shell e parcial; registrar a linha de base das suítes).
- Phase 2: Foundational (criar o esqueleto da suíte de paridade que as fases seguintes reutilizam).
- Phase 3+: uma fase por user story, usando a tabela da seção 2: Phase 3 (US1), Phase 4 (US2), Phase 5 (US3), Phase 6 (US4) e Phase 7 (US5).
- Fase final: Polish (Phase 8).
- Use a tabela da seção 2 como contrato.
- Reproduza as colunas Depende de e Testes no tasks.md, com o texto exatamente igual ao da tabela desta seção.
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
- Gere tarefas de teste somente porque a spec pede testes explicitamente (FR-007, FR-015 e SC-004) e exige uma fronteira de fases verificável (FR-025).
- Use caminhos exatos de arquivo.
- Cite `data-model.md` e `Entity.field` nos tasks que implementam campos restritos (aqui: `Slice.paths`, `ParityScenario` e `MutationProbe`).
- Inclua grafo de dependências, exemplos de paralelismo, critérios de teste independentes e MVP (Minimum Viable Product: menor versão que entrega valor de ponta a ponta).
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
| Oráculo de paridade | Comparação automática entre duas saídas que deveriam ser iguais; exemplo: saída do shell e saída do parcial. | Contexto; Fases 1–5 |
| Fatia compartilhada | Conjunto de arquivos que os dois caminhos devem produzir iguais. | Contexto; Fases 1 e 3 |
| Shell (caminho completo) | Estrutura inicial completa da aplicação, gerada pelo caminho completo. | Convenções; Fases 3 e 5 |
| Parcial (caminho parcial) | Gerador que acrescenta uma funcionalidade a uma aplicação já existente. | Convenções; Fases 3 e 5 |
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
| TDD (Test-Driven Development) | Prática de escrever o teste antes do código. | Seção 2; Seção 5 |
| Maven | Ferramenta que compila, testa e empacota projetos Java. | Contexto; Convenções |
| Groovy | Linguagem de script que roda na máquina virtual Java. | Convenções |
| JDK (Java Development Kit) | Conjunto de ferramentas para compilar e rodar Java. | Convenções |
| JUnit | Biblioteca padrão de testes para Java. | Convenções |
| MVP (Minimum Viable Product) | Menor versão que entrega valor de ponta a ponta. | Seção 5 |

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo do MVP e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA, regenere o tasks.md por completo, renumere T001... e reavalie fases, dependências, paralelismo, MVP e critérios de teste.
- Em CRIAÇÃO, crie o tasks.md do zero.
- Não use o tasks.md anterior como base.
