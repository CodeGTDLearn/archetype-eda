/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Uma feature (funcionalidade em desenvolvimento) é uma entrega com escopo próprio.
O plan.md (documento de plano técnico) e o spec.md (documento de especificação funcional) são as fontes desta feature.
Feature: Recompor o Procedimento Empacotado em 29 Arquivos com Dono Único por Regra
Plan: specs/017-recompose-procedure-files/plan.md
Spec: specs/017-recompose-procedure-files/spec.md
Objetivo: reorganizar o procedimento empacotado `llm-maven-flags-inference/` em 29 arquivos com um único dono por regra (regra que apenas um arquivo pode definir), preservando o comportamento e atualizando as 11 suítes (conjuntos de verificações automáticas) e a documentação pública.

2. Mapa de fases do SpecKit pleno

SpecKit pleno (conjunto completo de comandos do SpecKit, do Specify ao Implement) usa fases fixas. Uma fase (etapa do trabalho com resultado próprio) da feature ocupa uma fase interna do tasks.md, chamada Phase (fase interna). Cada linha do mapa liga uma fase da feature a uma user story (história de usuário: relato curto de uma necessidade atendida) e a uma prioridade.

O bloco PHASE-MAP (mapa de fases) é o contrato que o tasks.md deve reproduzir.

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Separar as referências normativas | US1 | P1 | Phase 3 | — | Não informado |
| Fase 2 | Criar a cadeia executável | US2 | P2 | Phase 4 | Fase 1 | Não informado |
| Fase 3 | Eliminar os antigos proprietários | US3 | P3 | Phase 5 | Fase 1, Fase 2 | Não informado |
| Fase 4 | Atualizar as guardas automatizadas | US4 | P4 | Phase 6 | Fase 3 | Atualizar as 11 suítes existentes |
| Fase 5 | Atualizar a documentação pública | US5 | P5 | Phase 7 | Fase 3 | Não informado |

FASEAMENTO: DETECTADO (5 fases, via plano (tabela))

Pré-requisitos:
- Phase 1: Setup (preparação do ambiente e da estrutura).
- Phase 2: Foundational (fundação compartilhada por todas as histórias).
- Fase final: Polish (acabamento e conferência final).

Dependências:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Phase 3 (Fase 1): depende de Foundational.
- Phase 4 (Fase 2): depende de Foundational + Fase 1.
- Phase 5 (Fase 3): depende de Foundational + Fase 1 e Fase 2.
- Phase 6 (Fase 4): depende de Foundational + Fase 3.
- Phase 7 (Fase 5): depende de Foundational + Fase 3.
- Polish: depende de todas as fases de feature.

Testes:
- Fonte: coluna TESTS da tabela.
- Fase 4: atualizar as 11 suítes existentes.
- Fases 1, 2, 3 e 5: "Não informado". Aplique spec, plano e constitution (documento de princípios do projeto); o padrão é não criar suítes novas.
- TDD (Test-Driven Development, ou Desenvolvimento Guiado por Testes: escrever o teste antes do código) só se houver pedido explícito; não há pedido nesta feature.
- As verificações de contagem, hash e ausência de nomes descritas no plano podem virar tarefas de conferência; elas não criam suíte nova.

## Como executar por fase da feature

Caminho canônico: /speckit-gen-implement (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Separar as referências normativas. Não execute as demais.`

- Fase 2:
  `/speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Criar a cadeia executável. Requer Fase 1. Não execute as demais.`

- Fase 3:
  `/speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Eliminar os antigos proprietários. Requer Fase 1, Fase 2. Não execute as demais.`

- Fase 4:
  `/speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Atualizar as guardas automatizadas. Requer Fase 3. Não execute as demais.`

- Fase 5:
  `/speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Atualizar a documentação pública. Requer Fase 3. Não execute as demais.`

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase ou Phase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".

3. Artefatos disponíveis
- plan.md: presente
- spec.md: presente
- data-model.md: presente
- contracts/: presente (quatro arquivos: procedure-inventory.md, prompt-interface.md, verification-suites.md e public-docs.md)
- research.md: presente
- quickstart.md: presente
- constitution: presente
- tasks template (modelo de texto para a lista de tarefas): presente

4. Convenções do projeto para as tarefas
- Estrutura e caminhos: um módulo Maven (ferramenta que compila, testa e empacota o projeto) único; o procedimento fica em `src/main/resources/llm-maven-flags-inference/` com cinco subpastas e 29 arquivos, sendo 23 Markdown (formato de texto simples com marcações leves) e 6 JSON (JavaScript Object Notation: formato de texto simples para dados estruturados); as suítes ficam em `src/test/archetype-post-generate/`; o runner (programa que executa as suítes) fica em `src/test/groovy/run-archetype-post-generate-tests.groovy`; a documentação pública fica em `README.md` e `_gen/speckit-gen-constitution.md`.
- Build (processo de compilar, testar e empacotar): `mvn -B clean install "-Darchetype.test.skip=true"`.
- Testes: `mvn -B clean test`; integração: `mvn -B clean integration-test`; verificação opt-in (modo ativado só quando alguém pede explicitamente) do JAR (Java Archive: arquivo compactado que reúne classes e recursos) instalado: `mvn -B test "-Deda.verify.installed.jar=true"`.
- Lint: não identificado.
- Framework de testes: runner Groovy (linguagem de script que roda dentro do Maven) próprio, com 46 suítes registradas em 48 arquivos (dois auxiliares: `PostProcessorHarness.groovy` e `TemplateRenderer.groovy`), acionado pelo `groovy-maven-plugin` 2.1.1 na fase `test`; JUnit 4.13.2 disponível; Surefire 3.2.5 cobre `**/*Test.java`.
- Nomes e módulos: pastas numeradas de `01` a `05`; arquivos Markdown com nomes descritivos em minúsculas e hífens; 17 prompts executáveis (textos que o agente executa em uma etapa da cadeia), 2 documentos de enquadramento (documentos que explicam papel e ordem, sem executar etapas) e 4 referências normativas (documentos que definem regras, mas não são etapas executáveis).
- CI (Continuous Integration, ou Integração Contínua: rotina automática que compila e testa cada mudança): GitHub Actions em `windows-latest` com JDK 21; roda `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B clean integration-test`.
- Fontes: `pom.xml`, `README.md`, `.github/workflows/ci.yml`, `plan.md`, `src/test/groovy/run-archetype-post-generate-tests.groovy`; `AGENTS.md` ausente no repositório.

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
- Nomeie as fases de user story exatamente assim:
  - "Phase 3: User Story 1 - Fase 1 — Separar as referências normativas (Priority: P1)".
  - "Phase 4: User Story 2 - Fase 2 — Criar a cadeia executável (Priority: P2)".
  - "Phase 5: User Story 3 - Fase 3 — Eliminar os antigos proprietários (Priority: P3)".
  - "Phase 6: User Story 4 - Fase 4 — Atualizar as guardas automatizadas (Priority: P4)".
  - "Phase 7: User Story 5 - Fase 5 — Atualizar a documentação pública (Priority: P5)".
- Não crie fases de feature próprias; não renumere.
- Inclua o bloco PHASE-MAP v1 e o bloco "Como executar por fase da feature" no topo do tasks.md; ele é o Mapa de fases.
- Preserve os nomes e a ordem das fases quando existirem.
- Use o formato `- [ ] T001 [P?] [US?] Descrição com caminho`.
- Use `[P]` apenas em tarefas paralelizáveis, com arquivos diferentes e sem dependência de tarefa incompleta.
- Use `[USn]` apenas nas fases de user story.
- Gere tarefas de teste somente se a spec, o plano, a constitution ou a entrada pedirem TDD/testes.
- Se não houver pedido de testes, não gere tarefas de teste.
- Use caminhos exatos de arquivo.
- Cite `data-model.md` e `Entity.field` nos tasks que implementam campos restritos.
- Inclua grafo de dependências, exemplos de paralelismo, critérios de teste independentes e MVP (Minimum Viable Product, ou Produto Mínimo Viável: menor entrega que já gera valor).
- Considere a Fase 1 (P1) como o MVP incremental, depois de Setup e Foundational.
- Registre que as Fases 4 e 5 podem rodar em paralelo depois da Fase 3, porque dependem apenas dela.
- Distribua o escopo conforme o plan.md: Fase 1 cria 4 referências normativas; Fase 2 cria 19 Markdown; Fase 3 remove 13 Markdown antigos; Fase 4 atualiza 11 suítes; Fase 5 atualiza `README.md` e `_gen/speckit-gen-constitution.md`.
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
| SpecKit pleno | Conjunto completo de comandos do SpecKit, do Specify ao Implement. | Seção 2 |
| plan.md | Documento de plano técnico da feature. | Seções 1, 3, 4 e 5 |
| spec.md | Documento de especificação funcional da feature. | Seções 1, 3 e 5 |
| PHASE-MAP | Mapa que liga fases da feature a fases do tasks.md. | Seções 2 e 5 |
| Setup | Fase de preparação do ambiente e da estrutura. | Seção 2 |
| Foundational | Fase de fundação compartilhada por todas as histórias. | Seção 2 |
| Polish | Fase de acabamento e conferência final. | Seção 2 |
| User Story | História de usuário: relato curto de uma necessidade atendida. | Seções 2, 5 e 6 |
| MVP | Minimum Viable Product, ou Produto Mínimo Viável: menor entrega que já gera valor. | Seções 5 e 6 |
| TDD | Test-Driven Development, ou Desenvolvimento Guiado por Testes: escrever o teste antes do código. | Seções 2 e 5 |
| Suíte | Conjunto de verificações automáticas que falha o build. | Seções 1, 2, 4 e 5 |
| Build | Processo de compilar, testar e empacotar. | Seção 4 |
| Constitution | Documento de princípios do projeto. | Seções 2, 3 e 5 |
| Template | Modelo de texto usado como base. | Seções 3, 5 e 6 |
| Runner | Programa que executa as suítes. | Seção 4 |
| Groovy | Linguagem de script que roda dentro do Maven. | Seção 4 |
| Maven | Ferramenta que compila, testa e empacota o projeto. | Seção 4 |
| JAR | Java Archive: arquivo compactado que reúne classes e recursos. | Seção 4 |
| CI | Continuous Integration, ou Integração Contínua: rotina automática que compila e testa cada mudança. | Seção 4 |
| Markdown | Formato de texto simples com marcações leves. | Seções 4 e 5 |
| JSON | JavaScript Object Notation: formato de texto simples para dados estruturados. | Seção 4 |
| Prompt executável | Texto que o agente executa em uma etapa da cadeia. | Seção 4 |
| Documento de enquadramento | Documento que explica papel ou ordem, sem executar etapas. | Seção 4 |
| Referência normativa | Documento que define uma regra, mas não é uma etapa executável. | Seção 4 |
| Dono único | Regra que apenas um arquivo pode definir. | Seção 1 |
| Opt-in | Modo ativado só quando alguém pede explicitamente. | Seção 4 |
| Fase | Etapa do trabalho com resultado próprio. | Seções 2 e 5 |
| Feature | Funcionalidade em desenvolvimento. | Seções 1, 2 e 5 |

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo do MVP e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA, regenere o tasks.md por completo, renumere T001... e reavalie fases, dependências, paralelismo, MVP e critérios de teste.
- Em CRIAÇÃO, crie o tasks.md do zero.
- Não use o tasks.md anterior como base.
