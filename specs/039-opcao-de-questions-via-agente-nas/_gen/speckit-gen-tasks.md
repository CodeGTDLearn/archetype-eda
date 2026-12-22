/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature: Segunda Opção de Prompt com Opções do Archetype Perguntadas pelo Agente (039-opcao-de-questions-via-agente-nas)
Plan: C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261222-141830\specs\039-opcao-de-questions-via-agente-nas\plan.md
Spec: C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261222-141830\specs\039-opcao-de-questions-via-agente-nas\spec.md
Objetivo: Criar uma segunda opção de prompt (texto de instrução entregue ao agente de código — programa que lê o procedimento e executa a geração) no README.md (arquivo de documentação do projeto) do archetype (molde que gera um projeto de aplicação a partir de um comando): o agente pergunta ao usuário cada opção do archetype (escolhas que podem tirar o archetype do padrão), monta um segundo fragmento velado (trecho montado sem exibição automática, com as opções do archetype preenchidas pelas respostas) e o soma ao primeiro fragmento no lugar do item 7, preservando o pré-processamento (conjunto de etapas de leitura e preparação antes da geração) atual.

2. Mapa de fases do SpecKit pleno

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Tipos de prompt e renumeração no README.md | US1 | P1 | Phase 3 | — | PromptTypeContractTest (estrutura 0/1/2–9) e SpecFlagOptionsContractTest atualizado (item 7, 19 linhas/18 flags) |
| Fase 2 | Prompt curto do tipo interativo e origem da lista de opções | US2 | P2 | Phase 4 | Fase 1 | PromptTypeContractTest: tipo 2 mais curto, sem bloco de opções, itens 0/1/2–6/8–9 e fonte da lista |
| Fase 3 | Coleta interativa das opções do archetype | US3 | P3 | Phase 5 | Fase 2 | PromptTypeContractTest: prioridade da ferramenta de questões, fallback, campos de texto livre, validação, repetição e valor padrão |
| Fase 4 | Segundo fragmento velado e soma dos dois fragmentos | US4 | P4 | Phase 6 | Fase 3 | PromptTypeContractTest: formato do item 7, inserção entre itens 6 e 8, equivalência textual, pergunta única após conferência e exibição condicionada |
| Fase 5 | Conferência final e prova de não disrupção | US5 | P5 | Phase 7 | Fases 1, 2, 3 e 4 | Suítes de contrato do README, `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test`; 54 arquivos/29 flags; nenhuma alteração em `src/main` ou `pom.xml` |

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
- TDD (Test-Driven Development — desenvolvimento guiado por testes: escrever o teste antes do código): tarefas de teste antes da implementação.
- Atualizar suítes existentes: tarefas de atualização na fase indicada.
- Sem testes novos: nenhuma tarefa de teste.
- Não informado: aplicar spec/plan/constitution; default sem testes novos.

## Como executar por fase da feature

Caminho canônico: /speckit-gen/implement (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  /speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Tipos de prompt e renumeração no README.md. Não execute as demais.

- Fase 2:
  /speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Prompt curto do tipo interativo e origem da lista de opções. Requer Fase 1. Não execute as demais.

- Fase 3:
  /speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Coleta interativa das opções do archetype. Requer Fase 2. Não execute as demais.

- Fase 4:
  /speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Segundo fragmento velado e soma dos dois fragmentos. Requer Fase 3. Não execute as demais.

- Fase 5:
  /speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Conferência final e prova de não disrupção. Requer Fase 1, Fase 2, Fase 3, Fase 4. Não execute as demais.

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
- Estrutura e caminhos: projeto Maven (ferramenta que compila, testa e empacota projetos escritos em Java) na raiz; `README.md` na raiz (tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)”); suítes (conjuntos de testes) Groovy (linguagem de programação usada nos scripts do build) em `src/test/archetype-post-generate/`; runner (executor de testes) em `src/test/groovy/run-archetype-post-generate-tests.groovy`; procedimento empacotado (conjunto de instruções lido pelo agente de código para executar a geração) em `src/main/resources/llm-maven-flags-inference/` com 54 arquivos (48 Markdown — formato de texto simples com marcações leves — e 6 JSON — JavaScript Object Notation, formato de texto para dados estruturados), intocado; `pom.xml` (arquivo de configuração do build Maven) e `archetype-resources/` intocados; documentos da feature em `specs/039-opcao-de-questions-via-agente-nas/`.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` (processo de compilar, testar e empacotar o artefato — arquivo final gerado pelo build).
- Testes: `mvn -B clean test` e `mvn -B clean integration-test`; opcionalmente `mvn -B test "-Deda.verify.installed.jar=true"`.
- Lint: não identificado.
- Framework de testes: suítes Groovy em scripts simples executadas pelo runner na fase `test` do Maven; JUnit 4.13.2 (biblioteca de testes automatizados para Java) como dependência de teste; 24 fixtures de integração (cenários de geração usados nos testes de integração) em `src/test/resources/projects/`; testes de contrato (verificações automatizadas que fixam caminho, contagem ou comportamento) em `src/test`.
- Nomes e módulos: Maven Archetype `com.eda-archetype:eda-archetype:0.0.1-SNAPSHOT` (`packaging=maven-archetype`) que gera módulos de API (Application Programming Interface — interface de programação que permite a outros sistemas usar o módulo) Spring Boot (framework — estrutura reutilizável que serve de base para uma aplicação) nos projetos gerados; nova suíte `PromptTypeContractTest.groovy` seguindo o padrão `*ContractTest.groovy`; atualização de `SpecFlagOptionsContractTest.groovy` e `ReadmeConsistencyTest.groovy`; registro da nova suíte no runner; os nomes das fases seguem o plano.
- CI (Continuous Integration — integração contínua, execução automática de build e testes): `.github/workflows/ci.yml` em `windows-latest` com JDK 21 (Java Development Kit — kit para desenvolver e executar programas Java) Zulu; três passos: `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`.
- Fontes: `plan.md`; `spec.md`; `data-model.md`; `research.md`; `quickstart.md`; `contracts/readme-prompt-contract.md`; `contracts/interactive-collection-contract.md`; `contracts/veiled-fragment-and-sum-contract.md`; `.specify/memory/constitution.md`; `.specify/templates/tasks-template.md`; `pom.xml`; `.github/workflows/ci.yml`; `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy`; `src/test/archetype-post-generate/SpecFlagOptionsContractTest.groovy`; `src/test/groovy/run-archetype-post-generate-tests.groovy`; `README.md`.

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
- Gere tarefas de teste somente se a spec, o plano, a constitution ou a entrada pedirem TDD (Test-Driven Development — desenvolvimento guiado por testes: escrever o teste antes do código)/testes.
- Se não houver pedido de testes, não gere tarefas de teste.
- Use caminhos exatos de arquivo.
- Cite `data-model.md` e `Entity.field` (campo de uma entidade) nos tasks que implementam campos restritos.
- Inclua grafo de dependências, exemplos de paralelismo, critérios de teste independentes e MVP (Minimum Viable Product — menor parte que já entrega utilidade completa).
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
| Feature | Entrega descrita pela spec. | Contexto da feature |
| Spec | Especificação da entrega. | Contexto da feature |
| Prompt | Texto de instrução entregue ao agente de código. | Contexto da feature |
| Agente de código | Programa que lê o procedimento e executa a geração. | Contexto da feature |
| README.md | Arquivo de documentação do projeto. | Contexto da feature e Convenções |
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Contexto da feature |
| Opções do archetype | Escolhas que podem tirar o archetype do padrão. | Contexto da feature |
| Segundo fragmento velado | Trecho montado sem exibição automática, com as opções do archetype preenchidas pelas respostas. | Contexto da feature |
| Pré-processamento | Conjunto de etapas de leitura e preparação antes da geração. | Contexto da feature |
| Fase | Etapa fechada da entrega, com resultado próprio. | Mapa de fases |
| User story | Descrição curta de uma necessidade do usuário. | Mapa de fases |
| MVP | Minimum Viable Product; menor parte que já entrega utilidade completa. | Instruções de geração |
| PHASE-MAP v1 | Bloco de mapa de fases do Tasks: tabela que liga cada fase da feature à fase de tarefa. | Mapa de fases |
| Maven | Ferramenta que compila, testa e empacota projetos escritos em Java. | Convenções |
| Java | Linguagem de programação. | Convenções |
| Groovy | Linguagem de programação usada nos scripts do build. | Convenções |
| Suíte | Conjunto de testes. | Convenções |
| Runner | Executor de testes. | Convenções |
| Procedimento empacotado | Conjunto de instruções lido pelo agente de código para executar a geração. | Convenções |
| Markdown | Formato de texto simples com marcações leves. | Convenções |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Convenções |
| pom.xml | Arquivo de configuração do build Maven. | Convenções |
| Build | Processo de compilar, testar e empacotar o artefato. | Convenções |
| Artefato | Arquivo final gerado pelo build. | Convenções |
| JUnit | Biblioteca de testes automatizados para Java. | Convenções |
| Fixture de integração | Cenário de geração usado nos testes de integração. | Convenções |
| Teste de contrato | Verificação automatizada que fixa caminho, contagem ou comportamento. | Convenções |
| API | Application Programming Interface; interface de programação que permite a outros sistemas usar o módulo. | Convenções |
| Spring Boot | Framework (estrutura reutilizável que serve de base para uma aplicação) que simplifica a criação de aplicações Java. | Convenções |
| Framework | Estrutura reutilizável que serve de base para uma aplicação. | Convenções |
| CI | Continuous Integration; integração contínua, execução automática de build e testes. | Convenções |
| JDK | Java Development Kit; kit para desenvolver e executar programas Java. | Convenções |
| TDD | Test-Driven Development; desenvolvimento guiado por testes (escrever o teste antes do código). | Mapa de fases |
| Constitution | Conjunto de princípios do projeto. | Artefatos disponíveis e Instruções |
| Tasks template | Modelo de arquivo de tarefas do Spec Kit. | Artefatos disponíveis e Instruções |
| Entity.field | Campo de uma entidade descrita em data-model.md. | Instruções de geração |
| data-model.md | Documento do modelo de dados da feature. | Convenções e Instruções |
| plan.md | Arquivo do plano técnico da feature. | Contexto da feature e Artefatos |
| spec.md | Arquivo da especificação da feature. | Contexto da feature e Artefatos |
| research.md | Documento que resolve lacunas técnicas do plano. | Artefatos disponíveis |
| quickstart.md | Guia rápido de validação da feature. | Artefatos disponíveis |
| contracts/ | Pasta com os contratos do plano. | Artefatos disponíveis |

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo do MVP e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA, regenere o tasks.md por completo, renumere T001... e reavalie fases, dependências, paralelismo, MVP e critérios de teste.
- Em CRIAÇÃO, crie o tasks.md do zero.
- Não use o tasks.md anterior como base.
