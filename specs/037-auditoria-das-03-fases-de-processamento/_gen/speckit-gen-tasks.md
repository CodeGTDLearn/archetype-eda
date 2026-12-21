/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature: Auditoria dos Selos e Etapas do Pré-processamento
Plan: specs/037-auditoria-das-03-fases-de-processamento/plan.md
Spec: specs/037-auditoria-das-03-fases-de-processamento/spec.md
Objetivo: Dar ao operador e ao mantenedor do archetype (molde que gera um projeto de aplicação a partir de um comando) certeza auditável, sob demanda e em qualquer harness (ambiente onde o agente de código — programa que lê o procedimento e executa a geração — executa; por exemplo OpenCode ou Spec Kit), de que o agente percorreu todos os 43 documentos obrigatórios do pré-processamento (conjunto de etapas de leitura e preparação antes da geração), com selos únicos (códigos curtos únicos que comprovam que cada prompt — arquivo de instrução que o agente lê e executa em uma etapa — foi aberto até o fim), manifesto (lista de referência com caminho, selo, ordem e política — regra que define quando um prompt é obrigatório, condicional ou sob demanda — de cada prompt), registro do último ciclo (arquivo único que guarda os selos e etapas do ciclo mais recente e é sobrescrito no ciclo seguinte) e verificador determinístico (script — programa curto que executa uma tarefa — que compara o registro com o manifesto e gera sempre a mesma resposta para a mesma entrada), cobrindo pré-processamento, processamento (etapa em que o Maven — ferramenta que compila, testa e empacota projetos escritos em Java, linguagem de programação — gera o módulo) e pós-processamento (etapa que ajusta pastas e arquivos depois da geração, feita em Groovy — linguagem de programação usada nos scripts do pós-processamento), conforme a spec 037 (especificação da feature, ou seja, a descrição do que deve ser entregue; feature é uma funcionalidade entregue em uma rodada de trabalho).

2. Mapa de fases do SpecKit pleno

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Auditoria mínima ponta a ponta | US1 | P1 | Phase 3 | — | Não informado |
| Fase 2 | Política de cobertura e prompts não aplicáveis | US2 | P2 | Phase 4 | — | Não informado |
| Fase 3 | Falha de selo obrigatório e robustez do verificador | US3 | P3 | Phase 5 | — | Não informado |
| Fase 4 | Relatório das três etapas | US4 | P4 | Phase 6 | — | Não informado |
| Fase 5 | Fluxo em qualquer harness e preservação do legado | US5 | P5 | Phase 7 | — | Não informado |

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
- TDD: tarefas de teste antes da implementação.
- Atualizar suítes existentes: tarefas de atualização na fase indicada.
- Sem testes novos: nenhuma tarefa de teste.
- Não informado: aplicar spec/plan/constitution; default sem testes novos.

## Como executar por fase da feature

Caminho canônico: /speckit-gen/implement (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  /speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Auditoria mínima ponta a ponta. Não execute as demais.

- Fase 2:
  /speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Política de cobertura e prompts não aplicáveis. Não execute as demais.

- Fase 3:
  /speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Falha de selo obrigatório e robustez do verificador. Não execute as demais.

- Fase 4:
  /speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Relatório das três etapas. Não execute as demais.

- Fase 5:
  /speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Fluxo em qualquer harness e preservação do legado. Não execute as demais.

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
- Estrutura e caminhos: projeto Maven de módulo único na raiz; arquivos planejados em `src/main/groovy/ArchetypePromptAuditStamper.groovy`, `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` e `src/main/resources/META-INF/archetype_prompt_audit/PromptAuditVerifier.java`; os 54 arquivos de `src/main/resources/llm-maven-flags-inference/` permanecem sem alteração; configuração em `pom.xml` (arquivo de configuração do Maven); testes em `src/test/groovy/run-archetype-post-generate-tests.groovy` e `src/test/archetype-post-generate/` (novas suítes `PromptAuditStamperContractTest.groovy`, `PromptAuditVerifierTest.groovy`, `PromptAuditProcedureContractTest.groovy` e `PromptAuditSwitchContractTest.groovy`); fixtures em `src/test/resources/projects/`; documentos em `specs/037-auditoria-das-03-fases-de-processamento/`.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` (passo do CI — Continuous Integration — integração contínua, execução automática de build e testes — em `.github/workflows/ci.yml`); não há `mvnw` nem `mvnw.cmd` no repositório.
- Testes: `mvn -B clean test` (executa o runner — executor de testes — e as suítes Groovy — conjuntos de testes — em `src/test/archetype-post-generate/`); `mvn -B clean integration-test` (24 fixtures de integração — cenários de geração usados nos testes de integração — pelo maven-archetype-plugin — plugin que executa a geração e os testes de integração do archetype); `mvn -B test "-Deda.verify.installed.jar=true"` (contrato do JAR instalado, opcional por propriedade).
- Lint: não identificado (não há configuração de lint — análise automática de estilo e erros no código — no projeto).
- Framework de testes: runner Groovy próprio (`src/test/groovy/run-archetype-post-generate-tests.groovy`) com 48 suítes e 2 helpers; JUnit 4.13.2 (biblioteca de testes automatizados para Java) para `**/*Test.java` via surefire; 24 fixtures de integração.
- Nomes e módulos: módulo único `com.eda-archetype:eda-archetype:0.0.1-SNAPSHOT` (`packaging=maven-archetype`); scripts de build em Groovy; suítes de contrato `*Test.groovy` registradas no runner; pacote de auditoria `META-INF/archetype_prompt_audit/`.
- CI: `.github/workflows/ci.yml`, `windows-latest`, JDK 21 (Java Development Kit — kit para desenvolver e executar programas Java) Zulu; passos `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`.
- Fontes: `specs/037-auditoria-das-03-fases-de-processamento/plan.md`; `specs/037-auditoria-das-03-fases-de-processamento/spec.md`; `specs/037-auditoria-das-03-fases-de-processamento/research.md`; `specs/037-auditoria-das-03-fases-de-processamento/data-model.md`; `specs/037-auditoria-das-03-fases-de-processamento/contracts/`; `specs/037-auditoria-das-03-fases-de-processamento/quickstart.md`; `.specify/memory/constitution.md`; `.specify/templates/tasks-template.md`; `pom.xml`; `.github/workflows/ci.yml`; `README.md`.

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
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Contexto da feature e Convenções |
| Harness | Ambiente onde o agente de código executa; por exemplo OpenCode ou Spec Kit. | Contexto da feature |
| Agente de código | Programa que lê o procedimento e executa a geração. | Contexto da feature |
| Pré-processamento | Conjunto de etapas de leitura e preparação antes da geração. | Contexto da feature |
| Selo | Código curto único que comprova que o prompt foi aberto até o fim. | Contexto da feature |
| Prompt | Arquivo de instrução que o agente lê e executa em uma etapa. | Contexto da feature |
| Manifesto | Lista de referência com caminho, selo, ordem e política de cada prompt. | Contexto da feature |
| Política | Regra que define quando um prompt é obrigatório, condicional ou sob demanda. | Contexto da feature |
| Registro do último ciclo | Arquivo único que guarda os selos e etapas do ciclo mais recente e é sobrescrito no ciclo seguinte. | Contexto da feature |
| Verificador determinístico | Script que compara o registro com o manifesto e gera sempre a mesma resposta para a mesma entrada. | Contexto da feature |
| Script | Programa curto que executa uma tarefa. | Contexto da feature |
| Processamento | Etapa em que o Maven gera o módulo. | Contexto da feature |
| Maven | Ferramenta que compila, testa e empacota projetos escritos em Java. | Contexto da feature e Convenções |
| Java | Linguagem de programação. | Contexto da feature |
| Pós-processamento | Etapa que ajusta pastas e arquivos depois da geração. | Contexto da feature |
| Groovy | Linguagem de programação usada nos scripts do pós-processamento. | Contexto da feature e Convenções |
| Spec | Especificação da feature; descrição do que deve ser entregue. | Contexto da feature |
| Feature | Funcionalidade entregue em uma rodada de trabalho. | Contexto da feature |
| Mapa de fases | Tabela que liga cada fase da feature à fase de tarefas e à user story. | Mapa de fases |
| PHASE-MAP v1 | Tabela de fases do SpecKit pleno, no formato PHASE-MAP versão 1. | Mapa de fases |
| User story | Descrição curta de uma necessidade do usuário; aqui cada fase é uma user story. | Mapa de fases |
| Setup | Conjunto inicial de tarefas de preparação do projeto. | Mapa de fases |
| Foundational | Conjunto de tarefas básicas que bloqueia as fases de user story. | Mapa de fases |
| Polish | Fase final de acabamento e validações cruzadas. | Mapa de fases |
| TDD | Test-Driven Development; desenvolvimento guiado por testes: escrever o teste antes do código. | Mapa de fases (Testes) e Instruções de geração |
| MVP | Minimum Viable Product; menor parte que já entrega utilidade completa. | Instruções de geração e Metadiretrizes |
| pom.xml | Arquivo de configuração do Maven. | Convenções |
| CI | Continuous Integration; integração contínua, execução automática de build e testes. | Convenções |
| JDK | Java Development Kit; kit para desenvolver e executar programas Java. | Convenções |
| Runner | Executor de testes. | Convenções |
| Suíte | Conjunto de testes. | Convenções |
| Fixture de integração | Cenário de geração usado nos testes de integração. | Convenções |
| Maven Archetype Plugin | Plugin que executa a geração e os testes de integração do archetype. | Convenções |
| Lint | Análise automática de estilo e erros no código. | Convenções |
| JUnit | Biblioteca de testes automatizados para Java. | Convenções |
| Tasks template | Modelo do arquivo de tarefas. | Artefatos disponíveis |
| Contratos | Documentos que fixam interfaces e regras; ficam em `contracts/`. | Artefatos disponíveis e Fontes |
