/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md (lista de tarefas do ciclo; exemplo: o arquivo que este comando vai criar) não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature (funcionalidade: parte do produto que entrega um comportamento de negócio; exemplo: cadastro de produtos): Archetype Parcial Standalone para Acrescentar Funcionalidades a Aplicações C2

Leitura do nome: Archetype (molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica); Parcial (gerador que acrescenta apenas uma parte a um projeto existente; exemplo: gerar só o pacote de uma nova funcionalidade); C2 (monolito modular em que cada parte é um pacote dentro de uma única aplicação; exemplo: um app com clientes e produtos no mesmo programa); contrato (descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade); guarda (verificação automática que impede um estado indesejado; exemplo: falhar quando o pacote informado não é o da aplicação); verificação ponta a ponta (teste do fluxo completo, do início ao fim; exemplo: gerar o app, acrescentar a funcionalidade e chamar as rotas).

Plan (plano: documento que descreve como implementar; exemplo: plan.md): specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md
Spec (especificação: documento que descreve o que o produto deve fazer; exemplo: spec.md): specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/spec.md
Objetivo: criar um gerador parcial independente que acrescenta uma funcionalidade a uma aplicação C2 existente sem recriar a base, com contrato por funcionalidade, guardas e verificação ponta a ponta.

2. Mapa de fases do SpecKit pleno

SpecKit pleno (conjunto de comandos e modelos que organiza o ciclo de especificação; exemplo: /speckit.specify, /speckit.plan e /speckit.tasks): o mapa abaixo liga cada fase da feature a uma fase de tarefa.
PHASE-MAP (mapa de fases: tabela que liga fase da feature, história de usuário, prioridade, fase de tarefa, dependências e testes).

Como ler: Fase (etapa da feature; exemplo: Fase 1) e Phase (etapa de tarefa; exemplo: Phase 3). User Story (US: história de usuário, descrição curta de uma necessidade; exemplo: US1). Priority (prioridade: ordem de importância; exemplo: P1 antes de P2). Task Phase (fase de tarefa correspondente). DEPENDS ON (depende de: fases que precisam terminar antes). TESTS (testes: o que precisa ser verificado).

Termos das fases: POM (Project Object Model: arquivo de configuração do Maven (ferramenta de build que compila e empacota; exemplo: mvn install); exemplo: o pom.xml); fileset (conjunto de arquivos que o gerador copia junto; exemplo: o grupo dos testes de contrato); pós-processador (programa que ajusta o projeto depois da geração; exemplo: o programa que grava o contrato); suíte (conjunto de verificações automáticas que interrompem a construção quando uma regra é violada; exemplo: a suíte que compara o catálogo do parcial com o do shell); fixture (cenário de teste fixo com uma combinação de opções; exemplo: o cenário entity-contract); shell (casca: estrutura inicial comum da aplicação, antes de receber novas funcionalidades; exemplo: a geração que cria o app com a primeira funcionalidade); derivação (cálculo de um valor a partir de outro; exemplo: montar o caminho do contrato a partir do pacote base); merge (junção de arquivos; exemplo: o plugin junta o POM mínimo ao POM da aplicação); modelo (arquivo usado como molde; exemplo: o modelo que vira o controlador); sentinela (nome inexistente usado só para forçar o modo raiz; exemplo: __eda_partial_sentinel__); migração (mudança de um lugar para outro; exemplo: levar o contrato do shell para o novo caminho).

PHASE-MAP v1
MODE: PHASED

| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Geração parcial mínima ponta a ponta | US1 | P1 | Phase 3 | — | Não informado |
| Fase 2 | Interface de 9 opções reutilizadas e defaults espelhados | US2 | P2 | Phase 4 | Fase 1 | Não informado |
| Fase 3 | POM mínimo estático e fronteira do merge | US3 | P3 | Phase 5 | Fase 2 | Não informado |
| Fase 4 | Modelos completos da funcionalidade | US4 | P4 | Phase 6 | Fase 3 | Não informado |
| Fase 5 | Contrato por funcionalidade | US5 | P5 | Phase 7 | Fase 4 | Não informado |
| Fase 6 | Derivação única do caminho do contrato | US6 | P6 | Phase 8 | Fase 5 | Não informado |
| Fase 7 | Pós-processador próprio do parcial | US7 | P7 | Phase 9 | Fase 6 | Não informado |
| Fase 8 | Guarda de pacote e limpeza segura | US8 | P8 | Phase 10 | Fase 7 | Não informado |
| Fase 9 | Migração do shell para o contrato por funcionalidade | US9 | P9 | Phase 11 | Fase 8 | Atualizar suítes e fixtures existentes |
| Fase 10 | Validação de entrada e acionamento seguro | US10 | P10 | Phase 12 | Fase 9 | Não informado |
| Fase 11 | Suítes do parcial e fixture própria | US11 | P11 | Phase 13 | Fase 10 | Criar suítes e fixture do parcial |
| Fase 12 | Teste ponta a ponta, integração contínua e documentação corrente | US12 | P12 | Phase 14 | Fase 11 | Teste ponta a ponta e integração contínua |

FASEAMENTO: DETECTADO (12 fases, via plano (tabela))

Pré-requisitos:
- Phase 1: Setup (preparação inicial).
- Phase 2: Foundational (base comum que bloqueia as fases de user story).
- Fase final: Polish (acabamento final).

Dependências:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Phase 3+ (Fase N): depende de Foundational + Depende de.
- Polish: depende de todas as fases de feature.

Testes:
- Use a coluna Testes como fonte.
- TDD (Test-Driven Development: desenvolvimento guiado por testes; exemplo: escrever o teste antes do código): tarefas de teste antes da implementação.
- Atualizar suítes existentes: tarefas de atualização na fase indicada.
- Sem testes novos: nenhuma tarefa de teste.
- Não informado: aplicar spec/plan/constitution (documento com os princípios obrigatórios do projeto); default sem testes novos.

## Como executar por fase da feature

Caminho canônico: /speckit-gen-implement (pergunta por fase).
Os prompts abaixo são o fallback manual (alternativa manual; exemplo: usar o comando direto quando o /speckit-gen-implement não existir) de uma fase.

- Fase 1:
  /speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Geração parcial mínima ponta a ponta. Não execute as demais.

- Fase 2:
  /speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Interface de 9 opções reutilizadas e defaults espelhados. Requer Fase 1. Não execute as demais.

- Fase 3:
  /speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — POM mínimo estático e fronteira do merge. Requer Fase 2. Não execute as demais.

- Fase 4:
  /speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Modelos completos da funcionalidade. Requer Fase 3. Não execute as demais.

- Fase 5:
  /speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Contrato por funcionalidade. Requer Fase 4. Não execute as demais.

- Fase 6:
  /speckit.implement Implemente somente a Phase 8: User Story 6 - Fase 6 — Derivação única do caminho do contrato. Requer Fase 5. Não execute as demais.

- Fase 7:
  /speckit.implement Implemente somente a Phase 9: User Story 7 - Fase 7 — Pós-processador próprio do parcial. Requer Fase 6. Não execute as demais.

- Fase 8:
  /speckit.implement Implemente somente a Phase 10: User Story 8 - Fase 8 — Guarda de pacote e limpeza segura. Requer Fase 7. Não execute as demais.

- Fase 9:
  /speckit.implement Implemente somente a Phase 11: User Story 9 - Fase 9 — Migração do shell para o contrato por funcionalidade. Requer Fase 8. Não execute as demais.

- Fase 10:
  /speckit.implement Implemente somente a Phase 12: User Story 10 - Fase 10 — Validação de entrada e acionamento seguro. Requer Fase 9. Não execute as demais.

- Fase 11:
  /speckit.implement Implemente somente a Phase 13: User Story 11 - Fase 11 — Suítes do parcial e fixture própria. Requer Fase 10. Não execute as demais.

- Fase 12:
  /speckit.implement Implemente somente a Phase 14: User Story 12 - Fase 12 — Teste ponta a ponta, integração contínua e documentação corrente. Requer Fase 11. Não execute as demais.

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".
- Substitua o comando pelo /speckit.implement detectado.

3. Artefatos disponíveis
Artefato (arquivo produzido pelo ciclo; exemplo: plan.md e spec.md):
- plan.md: presente
- spec.md: presente
- data-model.md: presente
- contracts/: presente
- research.md: presente
- quickstart.md: presente
- constitution: presente
- tasks template: presente

4. Convenções do projeto para as tarefas
- Estrutura e caminhos: repositório Maven de módulo único (o pom.xml raiz produz o shell); o parcial fica em feature-archetype/, fora do build (processo de compilar, testar e empacotar; exemplo: mvn install) raiz; as suítes ficam em src/test/archetype-post-generate/; as fixtures do shell em src/test/resources/projects/; a fixture do parcial em src/test/resources/partial/.
- Build: mvn -B clean install "-Darchetype.test.skip=true" (shell + suítes) e mvn -B -f feature-archetype/pom.xml clean install (parcial).
- Testes: mvn -B clean test; mvn -B clean integration-test; mvn -B test "-Deda.combined=true"; mvn -B test "-Deda.verify.installed.jar=true".
- Lint (verificação automática de estilo e erros simples; exemplo: apontar uma variável não usada): não identificado.
- Framework de testes: runner (programa que executa as suítes; exemplo: run-archetype-post-generate-tests.groovy) em Groovy (linguagem de programação usada nos scripts do build; exemplo: o script que compõe o pós-processador); JUnit (biblioteca de testes para Java; exemplo: a biblioteca que executa os testes das classes) 4.13.2 no gerador; JUnit 5 nos projetos gerados.
- Nomes e módulos: artefato raiz eda-archetype; parcial com GAV (grupo, artefato e versão que identificam um artefato Maven; exemplo: com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT); fragmentos com prefixos body-, variables-, generator- e snippet-.
- CI (Continuous Integration: execução automática do build e dos testes a cada mudança; exemplo: o fluxo do GitHub Actions): .github/workflows/ci.yml, windows-latest com JDK 21 (Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: java e javac); ordem instalar shell, rodar fixtures de integração e rodar a checagem opt-in do JAR (Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato instalável do molde) instalado.
- Fontes: pom.xml; README.md; .github/workflows/ci.yml; plan.md; spec.md; .specify/memory/constitution.md; src/test/groovy/run-archetype-post-generate-tests.groovy.

5. Instruções de geração de tarefas
- Leia plan.md, spec.md, os artefatos disponíveis e a constitution.
- Use o tasks template (modelo de arquivo; exemplo: .specify/templates/tasks-template.md) como estrutura.
- Phase 1: Setup.
- Phase 2: Foundational.
- Phase 3+: uma fase por user story, usando a tabela da seção 2.
- Fase final: Polish.
- Use a tabela da seção 2 como contrato.
- Reproduza as colunas Depende de e Testes no tasks.md.
- Inclua a seção "Dependências & Ordem de Execução" com as regras acima.
- Inclua a linha "Tests:" com o resumo da coluna Testes.
- Não invente dependências nem testes.
- Nomeie cada fase de user story como, por exemplo, "Phase 3: User Story 1 - Fase 1 — Geração parcial mínima ponta a ponta (Priority: P1)".
- Não crie fases de feature próprias; não renumere.
- Inclua o bloco PHASE-MAP v1 e o bloco "Como executar por fase da feature" no topo do tasks.md; ele é o Mapa de fases.
- Preserve os nomes e a ordem das fases quando existirem.
- Use o formato - [ ] T001 [P?] [US?] Descrição com caminho.
- Use [P] apenas em tarefas paralelizáveis (que podem rodar ao mesmo tempo, com arquivos diferentes e sem dependência de tarefa incompleta).
- Use [USn] apenas nas fases de user story.
- Gere tarefas de teste somente se a spec, o plano, a constitution ou a entrada pedirem TDD ou testes.
- Se não houver pedido de testes, não gere tarefas de teste.
- Use caminhos exatos de arquivo.
- Cite data-model.md e Entity.field nos tasks que implementam campos restritos.
- Inclua grafo de dependências (lista visual de quem depende de quem; exemplo: T001 -> T002), exemplos de paralelismo, critérios de teste independentes e MVP (Minimum Viable Product: menor versão que entrega valor; exemplo: a Fase 1 desta feature).
- Não crie uma seção "Faseamento"; use "Mapa de fases".
- Não use tasks.md anterior.
- Não invente escopo; derive tudo da spec, do plano e dos artefatos.
- Respeite a constitution e justifique violações quando o template exigir.

6. Metadiretrizes para o Tasks (não são requisitos do produto)
Metadiretriz (regra sobre como gerar o arquivo, não sobre o produto; exemplo: renumerar T001...):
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
| tasks.md | lista de tarefas do ciclo; exemplo: o arquivo que este comando vai criar | Status |
| Feature | funcionalidade: parte do produto que entrega um comportamento de negócio; exemplo: cadastro de produtos | Seção 1 |
| Plan | plano: documento que descreve como implementar; exemplo: plan.md | Seção 1 |
| Spec | especificação: documento que descreve o que o produto deve fazer; exemplo: spec.md | Seção 1 |
| Archetype | molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica | Seção 1 |
| Parcial | gerador que acrescenta apenas uma parte a um projeto existente; exemplo: gerar só o pacote de uma nova funcionalidade | Seção 1 |
| C2 | monolito modular em que cada parte é um pacote dentro de uma única aplicação; exemplo: um app com clientes e produtos no mesmo programa | Seção 1 |
| Contrato | descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade | Seção 1 |
| Guarda | verificação automática que impede um estado indesejado; exemplo: falhar quando o pacote informado não é o da aplicação | Seção 1 |
| Verificação ponta a ponta | teste do fluxo completo, do início ao fim; exemplo: gerar o app, acrescentar a funcionalidade e chamar as rotas | Seção 1 |
| SpecKit pleno | conjunto de comandos e modelos que organiza o ciclo de especificação; exemplo: /speckit.specify, /speckit.plan e /speckit.tasks | Seção 2 |
| PHASE-MAP | mapa de fases: tabela que liga fase da feature, história de usuário, prioridade, fase de tarefa, dependências e testes | Seção 2 |
| Fase | etapa da feature; exemplo: Fase 1 | Seção 2 |
| Phase | etapa de tarefa; exemplo: Phase 3 | Seção 2 |
| User Story (US) | história de usuário, descrição curta de uma necessidade; exemplo: US1 | Seção 2 |
| Priority | prioridade: ordem de importância; exemplo: P1 antes de P2 | Seção 2 |
| Task Phase | fase de tarefa correspondente | Seção 2 |
| POM | Project Object Model: arquivo de configuração do Maven (ferramenta de build que compila e empacota; exemplo: mvn install); exemplo: o pom.xml | Seção 2 |
| Maven | ferramenta de build que compila e empacota; exemplo: mvn install | Seção 2 |
| Fileset | conjunto de arquivos que o gerador copia junto; exemplo: o grupo dos testes de contrato | Seção 2 |
| Pós-processador | programa que ajusta o projeto depois da geração; exemplo: o programa que grava o contrato | Seção 2 |
| Suíte | conjunto de verificações automáticas que interrompem a construção quando uma regra é violada; exemplo: a suíte que compara o catálogo do parcial com o do shell | Seção 2 |
| Fixture | cenário de teste fixo com uma combinação de opções; exemplo: o cenário entity-contract | Seção 2 |
| Shell | casca: estrutura inicial comum da aplicação, antes de receber novas funcionalidades; exemplo: a geração que cria o app com a primeira funcionalidade | Seção 2 |
| Derivação | cálculo de um valor a partir de outro; exemplo: montar o caminho do contrato a partir do pacote base | Seção 2 |
| Merge | junção de arquivos; exemplo: o plugin junta o POM mínimo ao POM da aplicação | Seção 2 |
| Modelo | arquivo usado como molde; exemplo: o modelo que vira o controlador | Seção 2 |
| Sentinela | nome inexistente usado só para forçar o modo raiz; exemplo: __eda_partial_sentinel__ | Seção 2 |
| Migração | mudança de um lugar para outro; exemplo: levar o contrato do shell para o novo caminho | Seção 2 |
| Artefato | arquivo produzido pelo ciclo; exemplo: plan.md e spec.md | Seção 3 |
| Build | processo de compilar, testar e empacotar; exemplo: mvn install | Seção 4 |
| Lint | verificação automática de estilo e erros simples; exemplo: apontar uma variável não usada | Seção 4 |
| Runner | programa que executa as suítes; exemplo: run-archetype-post-generate-tests.groovy | Seção 4 |
| Groovy | linguagem de programação usada nos scripts do build; exemplo: o script que compõe o pós-processador | Seção 4 |
| JUnit | biblioteca de testes para Java; exemplo: a biblioteca que executa os testes das classes | Seção 4 |
| GAV | grupo, artefato e versão que identificam um artefato Maven; exemplo: com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT | Seção 4 |
| CI | Continuous Integration: execução automática do build e dos testes a cada mudança; exemplo: o fluxo do GitHub Actions | Seção 4 |
| JDK | Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: java e javac | Seção 4 |
| JAR | Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato instalável do molde | Seção 4 |
| Constitution | documento com os princípios obrigatórios do projeto | Seção 5 |
| TDD | Test-Driven Development: desenvolvimento guiado por testes; exemplo: escrever o teste antes do código | Seção 2 |
| MVP | Minimum Viable Product: menor versão que entrega valor; exemplo: a Fase 1 desta feature | Seção 5 |
| Grafo de dependências | lista visual de quem depende de quem; exemplo: T001 -> T002 | Seção 5 |
| Metadiretriz | regra sobre como gerar o arquivo, não sobre o produto; exemplo: renumerar T001... | Seção 6 |
