/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature: 036-reorganizar-subpastas-pre-processamento-responsabilidade-unica — Reorganização das Subpastas do Procedimento de Inferência por Responsabilidade Única
Plan: specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md
Spec: specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/spec.md
Objetivo: Reorganizar o procedimento empacotado (conjunto de instruções lido pelo agente de código para executar a geração) `llm-maven-flags-inference` em subpastas (pastas dentro da pasta principal do procedimento) por categoria de responsabilidade única (cada arquivo ou pasta cuida de um só assunto), em ordem progressiva e numerada, preservando os 6 JSON (JavaScript Object Notation — formato de texto para dados estruturados) de templates de contrato e atualizando referências, mapa, README (documento de apresentação do projeto), testes de contrato (verificações automatizadas que fixam caminho, contagem ou comportamento) e o JAR (Java ARchive — arquivo empacotado que reúne o artefato e seus recursos) instalado.

2. Mapa de fases do SpecKit pleno

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Inventário e categorização das subpastas e arquivos | US1 | P1 | Phase 3 | — | Não informado |
| Fase 2 | Nova estrutura de subpastas em ordem progressiva | US2 | P2 | Phase 4 | Fase 1 | Não informado |
| Fase 3 | Redistribuição e renumeração dos arquivos | US3 | P3 | Phase 5 | Fase 1, Fase 2 | Não informado |
| Fase 4 | Atualização de referências cruzadas e do mapa | US4 | P4 | Phase 6 | Fase 1, Fase 2, Fase 3 | Não informado |
| Fase 5 | Atualização de README, testes e verificações automatizadas | US5 | P5 | Phase 7 | Fase 4 | Atualizar testes de contrato e verificações automatizadas existentes |
| Fase 6 | Verificação final de integridade e não regressão | US6 | P6 | Phase 8 | Fases 1 a 5 | Executar verificações automatizadas e comparar geração antes/depois |

FASEAMENTO: DETECTADO (6 fases, via plano (tabela))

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
- TDD (Test-Driven Development — desenvolvimento guiado por testes): tarefas de teste antes da implementação.
- Atualizar suítes existentes: tarefas de atualização na fase indicada.
- Sem testes novos: nenhuma tarefa de teste.
- Não informado: aplicar spec/plan/constitution (conjunto de princípios do projeto); default sem testes novos.

## Como executar por fase da feature

Caminho canônico: /speckit-gen/implement (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  /speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Inventário e categorização das subpastas e arquivos. Não execute as demais.

- Fase 2:
  /speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Nova estrutura de subpastas em ordem progressiva. Requer Fase 1. Não execute as demais.

- Fase 3:
  /speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Redistribuição e renumeração dos arquivos. Requer Fase 1, Fase 2. Não execute as demais.

- Fase 4:
  /speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Atualização de referências cruzadas e do mapa. Requer Fase 1, Fase 2, Fase 3. Não execute as demais.

- Fase 5:
  /speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Atualização de README, testes e verificações automatizadas. Requer Fase 4. Não execute as demais.

- Fase 6:
  /speckit.implement Implemente somente a Phase 8: User Story 6 - Fase 6 — Verificação final de integridade e não regressão. Requer Fases 1 a 5. Não execute as demais.

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase ou Phase.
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
- Estrutura e caminhos: procedimento em `src/main/resources/llm-maven-flags-inference/` (54 arquivos: 48 Markdown — formato de texto simples com marcações leves — e 6 JSON, nas cinco subpastas atuais 01-inicializacao, 02-procedimento-do-agente, 03-regras-de-formacao-do-contrato, 04-templates-de-contrato e 05-referencias-normativas-do-procedimento); documentação e artefatos da feature em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/`; suítes em `src/test/archetype-post-generate/`; fixtures de integração (cenários de geração usados nos testes de integração) em `src/test/resources/projects/` (24); `README.md` na raiz.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B clean integration-test` (Maven — ferramenta que compila, testa e empacota projetos Java; CI — Continuous Integration, integração contínua, em `windows-latest` com JDK 21 — Java Development Kit, kit para desenvolver e executar programas Java).
- Testes: `mvn -B clean test` (runner Groovy — linguagem de script que roda na máquina virtual Java — `src/test/groovy/run-archetype-post-generate-tests.groovy`; 48 suítes — conjuntos de testes — e 2 helpers em `src/test/archetype-post-generate/`); contrato do JAR instalado com `mvn -B test "-Deda.verify.installed.jar=true"`.
- Lint: não identificado.
- Framework de testes: runner Groovy próprio com `GroovyShell`; JUnit 4.13.2 em escopo de teste no `pom.xml` (as classes JUnit reais viajam no projeto gerado); 24 fixtures de integração via Maven Archetype Plugin.
- Nomes e módulos: `packaging=maven-archetype`; procedimento `llm-maven-flags-inference`; nomes de prompts no padrão `NN-nome-descritivo.md` (numeral de dois dígitos, minúsculas e hífens) e subpastas no padrão `NN-categoria`; arquivos de código-fonte, pós-processador, templates Java e catálogo de flags não mudam.
- CI: `.github/workflows/ci.yml` — `runs-on: windows-latest`, JDK 21 Zulu, três passos: `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test`, `mvn -B test "-Deda.verify.installed.jar=true"`.
- Fontes: `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md`, `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/spec.md`, `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/data-model.md`, `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/research.md`, `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/quickstart.md`, `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/contracts/`, `pom.xml`, `.github/workflows/ci.yml`, `README.md`, `.specify/memory/constitution.md`, `.specify/templates/tasks-template.md`.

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
| Procedimento empacotado | Conjunto de instruções lido pelo agente de código para executar a geração. | Seção 1 |
| Subpasta | Pasta dentro da pasta principal do procedimento. | Seção 1 e Seção 4 |
| Categoria de responsabilidade única | Cada arquivo ou pasta cuida de um só assunto. | Seção 1 |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Seção 1 e Seção 4 |
| README | Documento de apresentação do projeto. | Seção 1 e Seção 4 |
| Teste de contrato | Verificação automatizada que fixa caminho, contagem ou comportamento. | Seção 1 e Seção 4 |
| Verificação automatizada | Verificação que fixa caminho, contagem ou comportamento. | Seção 1 e Seção 5 |
| JAR | Java ARchive; arquivo empacotado que reúne o artefato e seus recursos. | Seção 1 e Seção 4 |
| Maven | Ferramenta que compila, testa e empacota projetos Java. | Seção 4 |
| CI | Continuous Integration; integração contínua, execução automática de build e testes. | Seção 4 |
| JDK | Java Development Kit; kit para desenvolver e executar programas Java. | Seção 4 |
| Groovy | Linguagem de script que roda na máquina virtual Java. | Seção 4 |
| Suíte de teste | Conjunto de testes executados juntos. | Seção 4 e Seção 5 |
| Fixture de integração | Cenário de geração usado nos testes de integração. | Seção 4 |
| JUnit | Biblioteca de testes automatizados para Java. | Seção 4 |
| Maven Archetype Plugin | Plugin que executa a geração, o empacotamento e os testes de integração do archetype. | Seção 4 |
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Seção 5 |
| Prompt | Arquivo de instrução que o agente de código lê e executa em uma etapa. | Glossário |
| Markdown | Formato de texto simples com marcações leves. | Seção 4 |
| Lint | Análise automática de estilo e possíveis erros no código. | Seção 4 |
| Constitution | Conjunto de princípios do projeto. | Seção 2, Seção 5 e Seção 6 |
| TDD | Test-Driven Development; desenvolvimento guiado por testes, escrevendo o teste antes do código. | Seção 2 e Seção 5 |
| MVP | Minimum Viable Product; menor parte que já entrega utilidade completa. | Seção 5 |
| Phase | Fase de tarefas do template; Phase 1 é Setup, Phase 2 é Foundational, Phase 3+ são fases de user story e a última é Polish. | Seção 2 e Seção 5 |
| Setup | Fase inicial de preparação do ambiente e da estrutura de tarefas. | Seção 2 e Seção 5 |
| Foundational | Fase de pré-requisitos que bloqueia todas as fases de user story. | Seção 2 e Seção 5 |
| Polish | Fase final de acabamento e verificação depois de todas as fases de feature. | Seção 2 e Seção 5 |
| PHASE-MAP v1 | Bloco no topo do tasks.md que mapeia fases, user stories, prioridades, dependências e testes. | Seção 2 e Seção 5 |
| User Story / US | Descrição curta de uma necessidade do usuário; US1 a US6 identificam as seis histórias. | Seção 2 e Seção 5 |
| Fase | Etapa fechada da entrega, com resultado próprio. | Seção 2 e Seção 5 |
| Prioridade | Importância relativa de uma fase ou história (P1 é a mais crítica). | Seção 2 e Seção 5 |
| tasks.md | Documento de tarefas gerado pelo comando /speckit.tasks. | Status e Seção 5 |
| plan.md | Documento do plano técnico da feature. | Seção 1 e Seção 5 |
| spec.md | Documento da especificação da feature. | Seção 1 e Seção 5 |
| data-model.md | Documento com o modelo de dados da feature. | Seção 3 e Seção 5 |
| research.md | Documento de pesquisa e decisões técnicas da feature. | Seção 3 e Seção 5 |
| quickstart.md | Guia rápido de validação da feature. | Seção 3 e Seção 6 |
| contracts/ | Pasta com os contratos técnicos da feature. | Seção 3 e Seção 5 |

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo do MVP e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA, regenere o tasks.md por completo, renumere T001... e reavalie fases, dependências, paralelismo, MVP e critérios de teste.
- Em CRIAÇÃO, crie o tasks.md do zero.
- Não use o tasks.md anterior como base.
