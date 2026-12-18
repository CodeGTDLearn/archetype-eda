/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature: Fragmentação dos Prompts de Inferência em Arquivos de Responsabilidade Única
Plan: specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/plan.md
Spec: specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/spec.md
Objetivo: fragmentar os prompts do procedimento de inferência para que cada prompt trate de um único assunto, com o nome anunciando o assunto e a numeração seguindo a ordem real de uso.

2. Mapa de fases do SpecKit pleno

PHASE-MAP v1
MODE: PHASED

| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Contrato fragmentado | US1 | P1 | Phase 3 | — | Atualizar verificações de contagem e caminho; reexecutar cenários de geração |
| Fase 2 | Tipo de módulo, application name e pacote base fragmentados | US2 | P2 | Phase 4 | — | Atualizar verificações de contagem e caminho; reexecutar cenários de geração |
| Fase 3 | Use case fragmentado | US3 | P3 | Phase 5 | — | Atualizar verificações de contagem e caminho; reexecutar cenários de geração |
| Fase 4 | Demais arquivos fragmentados | US4 | P4 | Phase 6 | — | Atualizar verificações de contagem e caminho; reexecutar cenários de geração |
| Fase 5 | Inventário, ordem real e testes de contrato | US5 | P5 | Phase 7 | Fase 1, Fase 2, Fase 3, Fase 4 | Executar verificações automatizadas do projeto e cenários de geração |

FASEAMENTO: DETECTADO (5 fases, via plano (tabela))

Pré-requisitos:
- Phase 1: Setup
- Phase 2: Foundational
- Fase final: Polish

Dependências:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Fase 1 a Fase 4: dependem de Foundational.
- Fase 5: depende de Foundational + Fase 1, Fase 2, Fase 3 e Fase 4.
- Polish: depende de todas as fases de feature.

Testes:
- Use a coluna Testes como fonte.
- Não há pedido de TDD nesta feature; as tarefas de teste são de atualização das suítes existentes e de reexecução dos cenários.
- Atualizar suítes existentes: tarefas de atualização dentro da fase que muda contagem ou caminho.
- Não criar tarefas de teste novo cenário.

## Como executar por fase da feature

Caminho canônico: /speckit-gen/implement (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  /speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Contrato fragmentado. Não execute as demais.

- Fase 2:
  /speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Tipo de módulo, application name e pacote base fragmentados. Não execute as demais.

- Fase 3:
  /speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Use case fragmentado. Não execute as demais.

- Fase 4:
  /speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Demais arquivos fragmentados. Não execute as demais.

- Fase 5:
  /speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Inventário, ordem real e testes de contrato. Requer Fase 1, Fase 2, Fase 3 e Fase 4. Não execute as demais.

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".
- Substitua o comando pelo implement detectado: `/speckit.implement`.

3. Artefatos disponíveis
- plan.md: presente
- spec.md: presente
- data-model.md: presente
- contracts/: presente (3 arquivos: prompt-file-contract.md, map-contract.md, fragmentation-contract.md)
- research.md: presente
- quickstart.md: presente
- constitution: presente
- tasks template: presente

4. Convenções do projeto para as tarefas
- Estrutura e caminhos: procedimento em `src/main/resources/llm-maven-flags-inference/` com as subpastas `01-inicializacao`, `02-procedimento-do-agente`, `03-regras-de-formacao-do-contrato`, `04-templates-de-contrato` e `05-referencias-normativas-do-procedimento`; testes em `src/test/groovy` e `src/test/archetype-post-generate`; fixtures em `src/test/resources/projects/*`.
- Build: `mvn -B clean install -Darchetype.test.skip=true`.
- Testes: `mvn -B test -Deda.verify.installed.jar=true`; integração: `mvn -B clean integration-test`.
- Lint: não identificado.
- Framework de testes: suítes Groovy executadas por `run-archetype-post-generate-tests.groovy` e JUnit 4.13.2.
- Nomes e módulos: numeral de dois dígitos, hífen e texto minúsculo sem acento; `packaging=maven-archetype`; artefato `eda-archetype`.
- CI: `.github/workflows/ci.yml` em `windows-latest` com JDK 21, rodando build, integração e testes.
- Fontes: `pom.xml`, `.github/workflows/ci.yml`, `README.md`, `specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/plan.md`, inventário de `src/main/resources/llm-maven-flags-inference/`.

5. Instruções de geração de tarefas
- Leia plan.md, spec.md, os artefatos disponíveis e a constitution.
- Use o tasks template como estrutura.
- Phase 1: Setup.
- Phase 2: Foundational.
- Phase 3 a Phase 7: uma fase por user story, usando a tabela da seção 2.
- Phase 8: Polish.
- Use a tabela da seção 2 como contrato.
- Reproduza as colunas Depende de e Testes no tasks.md.
- Inclua a seção "Dependências & Ordem de Execução" com as regras acima.
- Inclua a linha "Tests:" com o resumo da coluna Testes.
- Não invente dependências nem testes.
- Nomeie cada fase de user story como "Phase N: User Story K - Fase M — <nome> (Priority: PM)".
- Não crie fases de feature próprias; não renumere.
- Inclua o bloco PHASE-MAP v1 e o bloco "Como executar por fase da feature" no topo do tasks.md; ele é o Mapa de fases.
- Preserve os nomes e a ordem das fases.
- Use o formato `- [ ] T001 [P?] [US?] Descrição com caminho`.
- Use `[P]` apenas em tarefas paralelizáveis, com arquivos diferentes e sem dependência de tarefa incompleta.
- Use `[USn]` apenas nas fases de user story.
- Gere tarefas de teste somente para atualizar suítes existentes ou reexecutar cenários; não crie cenário de teste novo.
- Use caminhos exatos de arquivo.
- Cite `data-model.md` e `Prompt.assunto` nos tasks que implementam campos restritos.
- Inclua grafo de dependências, exemplos de paralelismo, critérios de teste independentes e MVP (Fase 1).
- Não crie uma seção "Faseamento"; use "Mapa de fases".
- Não use tasks.md anterior.
- Não invente escopo; derive tudo da spec, do plano e dos artefatos.
- Respeite a constitution e justifique violações quando o template exigir.

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo do MVP e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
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
| Prompt | Texto de instrução que o agente lê e executa. | Seções 1, 2 e 5 |
| Fixture | Projeto de teste gerado para provar o molde. | Seção 4 |
| Suíte | Script de verificação que falha o build quando uma regra é violada. | Seção 4 |
| Build | Processo que compila, testa e empacota o projeto. | Seção 4 |
| CI | Integração contínua: robô que roda build e testes a cada mudança. | Seção 4 |
| Lint | Ferramenta que checa estilo e erros simples. | Seção 4 |
| Fase | Fatia da feature que pode ser entregue sozinha. | Seção 2 |
| User story | História de usuário que descreve a fase em linguagem de uso. | Seção 2 |
| MVP | Menor fatia que já entrega valor de ponta a ponta. | Seção 5 |
| PHASE-MAP | Tabela que liga cada fase da feature à fase de tarefas. | Seção 2 |
| Phase | Fase de tarefas do template do Spec Kit; não é fase do produto. | Seção 2 |
