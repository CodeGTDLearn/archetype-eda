/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature: Remover o Redirect Legado do Procedimento Empacotado
Plan: specs/016-remove-legacy-redirect/plan.md
Spec: specs/016-remove-legacy-redirect/spec.md
Objetivo: eliminar o redirect legado (arquivo-ponte mantido no caminho antigo só para apontar para o destino novo) e deixar llm-maven-flags-inference como a única raiz do procedimento empacotado (conjunto de 19 arquivos de instrução que o agente, programa que lê instruções e executa tarefas, lê de dentro do JAR, o arquivo compactado que reúne o archetype, molde de projeto que gera outros projetos a partir de um modelo, e os recursos que viajam com ele), preservando os 19 arquivos e o índice (documento que lista os 19 arquivos, a ordem de leitura e o papel de cada um).

2. Mapa de fases do SpecKit pleno

O SpecKit pleno (fluxo completo de comandos do Spec Kit: especificar, planejar, gerar tarefas e implementar) usa fases. Uma fase é uma etapa do trabalho; uma task (tarefa) é uma unidade executável dentro dela. Cada User Story (história de usuário: descrição curta de uma necessidade) é uma fase. A raiz legada é o caminho antigo `utils/` que deixou de ser a raiz do procedimento. As quatro suítes de verificação (scripts de checagem automática que falham o build quando uma regra é violada; o build é o processo de compilação e empacotamento) são atualizadas nas fases indicadas. Os comandos `mvn` usam o Maven (ferramenta que compila o projeto e executa os testes).

O bloco abaixo é o mapa de fases legível por máquina; `PHASE-MAP v1` é o nome do bloco. A coluna `TASK PHASE` indica a fase correspondente no `tasks.md`; `Phase` é o rótulo em inglês usado pelo template e equivale a Fase.

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Remover o redirect e provar a ausência na árvore | US1 | P1 | Phase 3 | — | Atualizar as quatro suítes para ausência da raiz legada; mvn -B clean test |
| Fase 2 | Purga total das referências ao redirect nas suítes | US2 | P2 | Phase 4 | Fase 1 | Purga textual nas quatro suítes; manter asserções anti-drift (guardas automáticas que impedem o retorno de nomes ou caminhos antigos); mvn -B clean test |
| Fase 3 | Ausência no JAR instalado e verificação final | US3 | P3 | Phase 5 | Fase 1, Fase 2 | Verificação opt-in (modo ativado apenas quando alguém pede explicitamente) do JAR; mvn -B clean test, mvn -B clean install e mvn -B test -Deda.verify.installed.jar=true |

FASEAMENTO: DETECTADO (3 fases, via plano (tabela))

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
- TDD (Test-Driven Development, ou Desenvolvimento Guiado por Testes: escrever o teste antes da implementação): tarefas de teste antes da implementação.
- Atualizar suítes existentes: tarefas de atualização na fase indicada.
- Sem testes novos: nenhuma tarefa de teste.
- Nesta feature, "sem testes novos" significa sem arquivos de teste novos; as quatro suítes existentes são atualizadas.
- Não informado: aplicar spec/plan/constitution; default sem testes novos.

## Como executar por fase da feature

Caminho canônico: /speckit-gen-implement (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  /speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Remover o redirect e provar a ausência na árvore. Não execute as demais.

- Fase 2:
  /speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Purga total das referências ao redirect nas suítes. Não execute as demais.

- Fase 3:
  /speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Ausência no JAR instalado e verificação final. Requer Fase 1, Fase 2. Não execute as demais.

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".
- Substitua o comando de implementação por `/speckit.implement`.

3. Artefatos disponíveis
- plan.md: presente
- spec.md: presente
- data-model.md: presente
- contracts/ (contratos: documentos que fixam o comportamento esperado de uma interface ou de uma verificação): presente
- research.md: presente
- quickstart.md: presente
- constitution: presente
- tasks template: presente

4. Convenções do projeto para as tarefas
- Estrutura e caminhos: módulo Maven único; recursos de produção em `src/main/resources/`; procedimento em `src/main/resources/llm-maven-flags-inference/`; suítes em `src/test/archetype-post-generate/`; runner em `src/test/groovy/run-archetype-post-generate-tests.groovy`; documentação da feature em `specs/016-remove-legacy-redirect/`.
- Build: `mvn -B clean install` (build completo e publicação no repositório local, a pasta do Maven que guarda os artefatos no computador); `mvn -B clean test` (build com testes).
- Testes: `mvn -B clean test`; verificação opt-in com `mvn -B test -Deda.verify.installed.jar=true`.
- Lint (checagem automática de estilo do código): não identificado.
- Framework de testes: suítes Groovy (linguagem de script que roda dentro do Maven) executadas pelo runner (executor que roda as suítes); 46 suítes registradas; 2 scripts auxiliares não registrados (`PostProcessorHarness.groovy` e `TemplateRenderer.groovy`); não há runner JUnit (biblioteca de testes Java) para essas suítes.
- Nomes e módulos: artefato `com.eda-archetype:eda-archetype:0.0.1-SNAPSHOT`; módulo único; pastas do procedimento com prefixo numérico e nomes em kebab-case (palavras separadas por hífen, como `01-inicializacao`).
- CI (Continuous Integration, ou Integração Contínua: rotina automática que compila e testa cada mudança): `.github/workflows/ci.yml` roda `mvn -B clean install "-Darchetype.test.skip=true"` e depois `mvn -B clean integration-test`.
- Fontes: `pom.xml` (arquivo de configuração do Maven); `README.md`; `.github/workflows/ci.yml`; `src/test/groovy/run-archetype-post-generate-tests.groovy`; `specs/016-remove-legacy-redirect/plan.md`; `AGENTS.md` global do OpenCode (não há `AGENTS.md` no repositório).

5. Instruções de geração de tarefas
- Leia `plan.md`, `spec.md`, `data-model.md`, `research.md`, `quickstart.md`, `contracts/procedure-layout.md`, `contracts/suite-verification.md` e `.specify/memory/constitution.md`.
- Use `.specify/templates/tasks-template.md` como estrutura.
- Phase 1: Setup.
- Phase 2: Foundational.
- Phase 3: User Story 1 - Fase 1 — Remover o redirect e provar a ausência na árvore (Priority: P1).
- Phase 4: User Story 2 - Fase 2 — Purga total das referências ao redirect nas suítes (Priority: P2).
- Phase 5: User Story 3 - Fase 3 — Ausência no JAR instalado e verificação final (Priority: P3).
- Phase 6: Polish & Cross-Cutting Concerns.
- Use a tabela da seção 2 como contrato.
- Reproduza as colunas Depende de e Testes no `tasks.md`.
- Inclua a seção "Dependências & Ordem de Execução" com as regras acima.
- Inclua a linha `Tests:` com o resumo da coluna Testes: "Fase 1 atualiza as quatro suítes; Fase 2 purga referências e mantém anti-drift; Fase 3 atualiza a checagem opt-in do JAR. Nenhum arquivo de teste novo."
- Não invente dependências nem testes.
- Nomeie cada fase de user story com o formato `Phase 3: User Story 1 - Fase 1 — Remover o redirect e provar a ausência na árvore (Priority: P1)`; siga o mesmo formato nas demais fases.
- Não crie fases de feature próprias; não renumere.
- Inclua o bloco PHASE-MAP v1 e o bloco "Como executar por fase da feature" no topo do `tasks.md`; ele é o Mapa de fases.
- Preserve os nomes e a ordem das fases quando existirem.
- Use o formato `- [ ] T001 [P?] [US?] Descrição com caminho`.
- Use `[P]` apenas em tarefas paralelizáveis, com arquivos diferentes e sem dependência de tarefa incompleta.
- Use `[USn]` apenas nas fases de user story.
- Gere tarefas de teste somente se a spec, o plano, a constitution ou a entrada pedirem TDD/testes. Nesta feature, não crie arquivos de teste novos; as tarefas de teste são atualizações das quatro suítes existentes.
- Use caminhos exatos de arquivo.
- Cite `data-model.md` e `Entity.field` nos tasks que implementam campos restritos.
- Inclua grafo de dependências, exemplos de paralelismo, critérios de teste independentes e MVP.
- Não crie uma seção "Faseamento"; use "Mapa de fases".
- Não use `tasks.md` anterior.
- Não invente escopo; derive tudo da spec, do plano e dos artefatos.
- Respeite a constitution e justifique violações quando o template exigir.

### 5.1 Escopo esperado por fase

- **Phase 1 — Setup**: crie tarefas de confirmação da linha de base. Conte os 19 arquivos, 13 Markdown (formato de texto simples com marcações leves) e 6 JSON (JavaScript Object Notation: formato de texto simples para dados estruturados); confirme as 4 subpastas, 2 arquivos em `01-inicializacao` e 5 em `02-procedimento-do-agente`; confirme que o redirect existe e que `README.md` e `pom.xml` não citam `utils/`; confirme as 46 suítes registradas no runner. Não altere código nesta fase.
- **Phase 2 — Foundational**: crie tarefas de confirmação dos contratos e do data model. Confirme `contracts/procedure-layout.md`, `contracts/suite-verification.md`, os 19 caminhos do procedimento e as 19 linhas do índice. Confirme as guardas anti-drift a preservar, inclusive as duas que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest.groovy`. Não altere código nesta fase.
- **Phase 3 — User Story 1 / Fase 1**: crie tarefas para atualizar as quatro suítes, uma por arquivo e marcadas `[P]`, trocando as asserções que exigem o redirect por asserções de ausência em `src/main/resources` e em `target/classes` (pasta de saída do build, onde os recursos copiados ficam prontos para o JAR). Depois, crie a tarefa de remover `src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md` e as pastas `01-entrada-inicializacao/` e `utils/` quando ficarem vazias. Por fim, crie a tarefa de rodar `mvn -B clean test` e conferir as contagens.
- **Phase 4 — User Story 2 / Fase 2**: crie tarefas para purgar comentários de cabeçalho, variáveis, mensagens, listas e textos auxiliares que citem o redirect ou o stub (arquivo mínimo que não tem regra própria e só aponta para outro arquivo), uma por suíte e marcadas `[P]`. Mantenha as asserções negativas contra os nomes antigos, inclusive as duas de `ProcedureEntryRenameContractTest.groovy`. Crie a tarefa de rodar `mvn -B clean test`.
- **Phase 5 — User Story 3 / Fase 3**: crie a tarefa de atualizar o bloco opt-in de `PathRenameContractTest.groovy` para verificar 0 entradas `utils/` no JAR instalado e os 19 arquivos do procedimento com o ponto de entrada `llm-maven-flags-inference/01-inicializacao/00-entry-point.md`. Crie as tarefas de rodar `mvn -B clean test`, `mvn -B clean install` e `mvn -B test -Deda.verify.installed.jar=true`, nesta ordem.
- **Phase 6 — Polish**: crie tarefas para executar os cenários 3 e 4 do `quickstart.md`, conferir 0 entradas `utils/` no JAR, 19 arquivos, 19 linhas do índice e 0 ocorrências de `utils/` em `src/`, `README.md` e `pom.xml` fora das guardas. Confirme que `README.md`, `pom.xml`, o código de produção, os 19 arquivos e as specs de `specs/` e `specs/_archive/` não mudaram.

### 5.2 Regras de teste

- Não crie arquivos de teste novos.
- As quatro suítes existentes são as únicas donas das verificações: `src/test/archetype-post-generate/PathRenameContractTest.groovy`, `src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy`, `src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy` e `src/test/archetype-post-generate/ContractTemplateRenameContractTest.groovy`.
- Na Fase 1, atualize as quatro suítes para a postura de ausência antes de remover o arquivo. Confirme que elas falham enquanto o redirect existe. Depois, remova o arquivo e as pastas e confirme que passam.
- Na Fase 2, não crie testes novos; apenas purge as referências textuais e mantenha as guardas anti-drift ativas.
- Na Fase 3, não crie testes novos; atualize apenas o bloco opt-in de `PathRenameContractTest.groovy`.
- O runner `src/test/groovy/run-archetype-post-generate-tests.groovy` não muda e continua registrando as 46 suítes.

### 5.3 Caminhos e data model

- Use `data-model.md` e cite os campos restritos: `E1.Estado final` (ausente), `E2.Total de arquivos` (19), `E3.Linhas da tabela` (19), `E4.Exige o stub` (falso), `E5.Caminho proibido`, `E6.Caminho proibido`, `E7.Entradas utils/` (0) e `E8.Padrões`.
- Use `contracts/procedure-layout.md` para as contagens, a lista dos 19 arquivos e o índice.
- Use `contracts/suite-verification.md` para a postura das suítes, a ausência nas duas árvores e a checagem opt-in.
- Use `quickstart.md` cenário 1 na Fase 1, cenário 2 na Fase 2 e cenários 3 e 4 na Fase 3/Polish.

### 5.4 Dependências, paralelismo e MVP

- Ordem: Setup → Foundational → User Story 1 → User Story 2 → User Story 3 → Polish.
- A User Story 2 depende da Fase 1. A User Story 3 depende da Fase 1 e da Fase 2. Não coloque histórias em paralelo.
- Na Fase 1, as quatro atualizações de suíte podem rodar em paralelo, porque tocam arquivos diferentes. A remoção do arquivo e das pastas é sequencial em relação a elas.
- Na Fase 2, as quatro purgas podem rodar em paralelo, porque tocam arquivos diferentes. Cada uma depende da Fase 1 concluída.
- Na Fase 3, a atualização do bloco opt-in e os três comandos são sequenciais.
- MVP (Minimum Viable Product, ou Produto Mínimo Viável: a menor entrega que já tem valor): apenas a User Story 1 (Phase 3), depois de Setup e Foundational.
- Entrega incremental: User Story 1 → User Story 2 → User Story 3.
- Exemplo de paralelismo na Fase 1: as atualizações de `PathRenameContractTest.groovy`, `ProcedureEntryRenameContractTest.groovy`, `ContractRuleRenameContractTest.groovy` e `ContractTemplateRenameContractTest.groovy` podem ser lançadas juntas.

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
| tasks.md | Documento que lista as tarefas da feature, com IDs, caminhos e ordem de execução. | Status; 5 |
| plan.md | Documento que fixa a abordagem técnica e o faseamento da feature. | 1; 2; 5 |
| spec.md | Documento que descreve o problema, as user stories e os requisitos. | 1; 5 |
| User Story | História de usuário: descrição curta de uma necessidade. | 2; 5 |
| Fase | Etapa do trabalho; nesta feature há 3 fases de user story. | 2; 5 |
| SpecKit pleno | Fluxo completo de comandos do Spec Kit: especificar, planejar, gerar tarefas e implementar. | 2 |
| Task | Tarefa: unidade executável dentro de uma fase. | 2; 5 |
| Suíte de verificação | Script de checagem automática que falha o build quando uma regra é violada. | 2; 4; 5 |
| Anti-drift | Guarda automática que impede o retorno de nomes ou caminhos antigos. | 2; 4; 5 |
| Redirect legado | Arquivo-ponte mantido no caminho antigo só para apontar para o destino novo. | 1; 2; 3; 5 |
| Raiz legada | Caminho antigo `utils/` que deixou de ser a raiz do procedimento. | 2; 5 |
| JAR | Arquivo compactado que reúne o archetype, molde de projeto que gera outros projetos a partir de um modelo, e os recursos que viajam com ele. | 1; 2; 4; 5 |
| Opt-in | Modo que só é ativado quando alguém pede explicitamente, como `-Deda.verify.installed.jar=true`. | 2; 4; 5 |
| target/classes | Pasta de saída do build, onde os recursos copiados ficam prontos para o JAR. | 2; 5 |
| Build | Processo de compilação e empacotamento. | 2; 4; 5 |
| Índice | Documento que lista os 19 arquivos, sua ordem de leitura e o papel de cada um. | 1; 2; 5 |
| Markdown | Formato de texto simples com marcações leves, usado nos documentos do procedimento. | 4; 5 |
| JSON | JavaScript Object Notation: formato de texto simples para dados estruturados. | 4; 5 |
| Maven | Ferramenta que compila o projeto e executa os testes. | 2; 4; 5 |
| JDK | Java Development Kit: conjunto de ferramentas para compilar e executar Java. | 4 |
| CI | Continuous Integration (Integração Contínua): rotina automática que compila e testa cada mudança. | 4 |
| Groovy | Linguagem de script que roda dentro do Maven. | 4 |
| Runner | Executor que roda as suítes de verificação. | 4; 5 |
| PHASE-MAP | Nome do bloco que contém o mapa de fases legível por máquina, com fase, user story, prioridade e dependências. | 2; 5 |
| TDD | Test-Driven Development (Desenvolvimento Guiado por Testes): escrever o teste antes da implementação. | 2; 5 |
| MVP | Minimum Viable Product (Produto Mínimo Viável): a menor entrega que já tem valor. | 5 |
| Lint | Checagem automática de estilo do código. | 4 |
| Contrato | Documento que fixa o comportamento esperado de uma interface ou de uma verificação. | 1; 2; 5 |
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo. | 1; 2; 4 |
| Agente | Programa que lê instruções e executa tarefas. | 1 |
| Procedimento empacotado | Conjunto de 19 arquivos de instrução que o agente, programa que lê instruções e executa tarefas, lê de dentro do JAR. | 1; 2 |
| Repositório local | Pasta do Maven que guarda os artefatos no computador. | 4; 5 |
| Kebab-case | Estilo de nome com palavras separadas por hífen, como `01-inicializacao`. | 4 |
| JUnit | Biblioteca de testes Java. | 4 |
| Phase | Rótulo em inglês usado pelo template para a fase do `tasks.md`; equivale a Fase. | 2; 5 |
| Stub | Arquivo mínimo que não tem regra própria e só aponta para outro arquivo. | 5 |
| pom.xml | Arquivo de configuração do Maven. | 4; 5 |

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o `tasks.md` conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo do MVP e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA, regenere o `tasks.md` por completo, renumere T001... e reavalie fases, dependências, paralelismo, MVP e critérios de teste.
- Em CRIAÇÃO, crie o `tasks.md` do zero.
- Não use o `tasks.md` anterior como base.
