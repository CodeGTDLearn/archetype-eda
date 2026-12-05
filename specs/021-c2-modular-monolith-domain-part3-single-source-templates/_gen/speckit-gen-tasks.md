/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature: Fonte Única dos Modelos entre Shell e Parcial
Plan: specs/021-c2-modular-monolith-domain-part3-single-source-templates/plan.md
Spec: specs/021-c2-modular-monolith-domain-part3-single-source-templates/spec.md
Nesta seção: feature significa capacidade nova que o projeto entrega (exemplo: a fonte única dos modelos); plano significa documento que descreve a abordagem técnica (exemplo: `plan.md`); spec significa documento que descreve o que a feature deve fazer (exemplo: `spec.md`).
Objetivo: fazer o parcial (gerador que acrescenta uma funcionalidade a uma aplicação já existente; exemplo: acrescentar Produto a um app que já tem Cliente) consumir os 14 modelos (textos usados como molde para gerar arquivos; exemplo: o modelo que vira o controlador) a partir de uma fonte única (uma só origem para os modelos, consumida pelos dois caminhos; exemplo: os 14 modelos do shell usados pelo parcial) no shell (estrutura inicial comum da aplicação; exemplo: a geração que cria o app com a primeira funcionalidade), com guarda (verificação automática que falha quando um estado indesejado volta; exemplo: falhar se uma cópia local reaparecer) contra divergência (diferença entre cópias do mesmo modelo; exemplo: uma cópia local que não bate com o shell), documentação e suítes (conjuntos de verificações automáticas; exemplo: `PartialTemplatesTest`) atualizadas, sem criar opção (flag: escolha passada ao gerador para ligar ou desligar uma capacidade; exemplo: `enable_lombok_support`) nova, sem migração (ato de mover um projeto já gerado para a nova estrutura; exemplo: reescrever um app antigo) e sem mudança de comportamento.

2. Mapa de fases do SpecKit pleno

O Spec Kit (conjunto de comandos que organiza especificação, plano e tarefas; exemplo: `/speckit.tasks`) usa um mapa de fases. O PHASE-MAP v1 (tabela que liga cada fase da feature a uma fase do Tasks — comando que transforma o plano em lista de tarefas; exemplo: `/speckit.tasks` —; exemplo: Fase 1 → Phase 3) é um contrato (regra fixa que o Tasks deve cumprir; exemplo: a ordem Fase 1 → Fase 7). Leia a tabela abaixo como esse contrato.

Nesta seção:
- `byte a byte` significa comparação exata, caractere por caractere (exemplo: os 13 modelos idênticos).
- `harness` significa arnês (programa que monta o ambiente de teste e entrega os arquivos a serem verificados; exemplo: `PartialHarness`).
- `template gate` significa portão de modelos (checagem automática que bloqueia o avanço quando uma regra falha; exemplo: o teste que exige 14 modelos derivados).
- `opt-in` significa modo ativado só quando alguém pede explicitamente (exemplo: `-Deda.verify.installed.jar=true`).
- `golden` significa arquivo de referência com o resultado esperado (exemplo: `entity-expected.java`).
- `derivação` significa ato de produzir os modelos do parcial a partir da origem do shell (exemplo: copiar 13 e transformar 1).
- `entidade` significa representação de um conceito do negócio que vira cadastro (exemplo: a classe `Produto`).
- `normalizada` significa sem os blocos de autenticação (trechos ligados à autenticação: processo de provar quem é o usuário; exemplo: campos de usuário e senha) e com a condição dos acessórios do parcial (regra que decide quando os métodos de acesso são gerados; exemplo: `#if(${enable_lombok_support} == "false")`).
- `cópia local` significa arquivo de modelo guardado dentro do parcial em vez de vir da origem (exemplo: os 14 arquivos a remover).
- `contrato de transformação` significa regra fixa que diz o que é copiado e o que é transformado (exemplo: a lista dos 14 caminhos).
- `leitor do contrato` significa parte do código gerado que localiza e lê o contrato da funcionalidade (exemplo: `ContractJson.java`).
- `artefato` significa produto final do build (exemplo: o JAR do parcial com 14 modelos).
- `User Story` significa história de usuário (necessidade contada do ponto de vista de um ator; exemplo: US1).
- `Priority` significa prioridade (ordem de importância; exemplo: P1).
- `Fase` significa fatia entregável da feature (exemplo: Fase 1).
- `Phase` é o rótulo da fase no tasks.md; `Fase` é o rótulo da fase na spec e no plano.

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Contrato de Transformação da Entidade | US1 | P1 | Phase 3 | — | Derivação em diretório temporário; 14 modelos; 13 byte a byte idênticos; entidade normalizada |
| Fase 2 | Build do Parcial Consome a Fonte | US2 | P2 | Phase 4 | Fase 1 | Build limpo do parcial; artefato com 14 modelos; inspeção do leitor do contrato |
| Fase 3 | Harness Lê a Fonte Sincronizada | US3 | P3 | Phase 5 | Fase 2 | Chamada do arnês para a entidade e o leitor do contrato; POM mínimo acessível |
| Fase 4 | Template Gate do Parcial | US4 | P4 | Phase 6 | Fase 3 | Execução do portão; 14 modelos da fonte derivada; verificações de comportamento preservadas |
| Fase 5 | Remoção das Cópias e Guarda de Divergência | US5 | P5 | Phase 7 | Fase 4 | Guarda antes e depois da remoção; verificação opt-in do artefato instalado |
| Fase 6 | Liberação da Documentação no Teste | US6 | P6 | Phase 8 | Fase 5 | Teste de consistência do README; inserção de termos proibidos |
| Fase 7 | Documentação da Fonte Única | US7 | P7 | Phase 9 | Fase 6 | Leitura da seção Archetype Parcial; teste de consistência |

FASEAMENTO: DETECTADO (7 fases, via plano (tabela))

Pré-requisitos:
- Phase 1: Setup (fase de preparação; exemplo: a etapa que antecede o trabalho).
- Phase 2: Foundational (fase de base obrigatória; exemplo: a base que bloqueia as histórias).
- Fase final: Polish (fase final de acabamento; exemplo: revisão e documentação).

Dependências:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Phase 3+ (Fase N): depende de Foundational + Depende de.
- Polish: depende de todas as fases de feature.

Testes:
- Use a coluna Testes como fonte.
- TDD (Test-Driven Development: escrever o teste antes do código; exemplo: o teste que falha antes da implementação): tarefas de teste antes da implementação.
- **Ambiguidade registrada**: a spec e o plano citam testes, mas não exigem TDD estrito; as tarefas de teste podem vir antes ou junto da implementação, conforme a fase.
- Atualizar suítes existentes: tarefas de atualização na fase indicada.
- Sem testes novos: nenhuma tarefa de teste.
- Não informado: aplicar spec, plano e constitution (documento com os princípios obrigatórios do projeto; exemplo: `.specify/memory/constitution.md`); default sem testes novos.

## Como executar por fase da feature

Caminho canônico: `/speckit-gen-implement` (pergunta por fase).
Os prompts abaixo são o fallback manual (alternativa usada quando o caminho principal não está disponível; exemplo: executar uma fase por vez) de uma fase.

- Fase 1:
  /speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Contrato de Transformação da Entidade. Não execute as demais.

- Fase 2:
  /speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Build do Parcial Consome a Fonte. Requer Fase 1. Não execute as demais.

- Fase 3:
  /speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Harness Lê a Fonte Sincronizada. Requer Fase 2. Não execute as demais.

- Fase 4:
  /speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Template Gate do Parcial. Requer Fase 3. Não execute as demais.

- Fase 5:
  /speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Remoção das Cópias e Guarda de Divergência. Requer Fase 4. Não execute as demais.

- Fase 6:
  /speckit.implement Implemente somente a Phase 8: User Story 6 - Fase 6 — Liberação da Documentação no Teste. Requer Fase 5. Não execute as demais.

- Fase 7:
  /speckit.implement Implemente somente a Phase 9: User Story 7 - Fase 7 — Documentação da Fonte Única. Requer Fase 6. Não execute as demais.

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
- Estrutura e caminhos: o repositório tem um módulo Maven (ferramenta de build que compila, testa e empacota; exemplo: `mvn install`) na raiz e um projeto separado em `feature-archetype/`. A origem do shell fica em `src/main/resources/archetype-resources/`. As 14 cópias locais ficam em `feature-archetype/src/main/resources/archetype-resources/`. As suítes ficam em `src/test/archetype-post-generate/`. O runner (programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`) fica em `src/test/groovy/run-archetype-post-generate-tests.groovy`. As fixtures (cenários de teste fixos com uma combinação de opções; exemplo: `entity-contract`) ficam em `src/test/resources/projects/`.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` para o shell; `mvn -B -f feature-archetype/pom.xml clean install` para o parcial.
- Testes: `mvn -B clean test`; `mvn -B clean integration-test`; `mvn -B test "-Deda.combined=true"`; `mvn -B test "-Deda.verify.installed.jar=true"`.
- Lint (análise automática de estilo e erros simples; exemplo: um verificador de formatação): não identificado.
- Framework de testes: JUnit 4.13.2 no módulo raiz; suítes Groovy (linguagem de script usada no build e nos testes; exemplo: `DeriveSharedTemplates.groovy`) em forma de script; Velocity 2.4.1 (motor de modelos que substitui variáveis nos arquivos; exemplo: renderizar o controlador) em escopo de teste; os projetos gerados usam JUnit 5.
- Nomes e módulos: suítes com sufixo `Test.groovy`; helper `PartialHarness.groovy`; modelos com `__entity_name__` e `__entity_package_name__`; script novo `DeriveSharedTemplates.groovy`; golden `entity-expected.java`; POM (Project Object Model: arquivo que declara como o projeto é compilado e empacotado; exemplo: `pom.xml`) mínimo do parcial preservado; JAR (Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato do parcial) com 14 modelos.
- Catálogo: o parcial mantém 9 opções e 2 filesets (grupos de arquivos copiados juntos numa geração; exemplo: `fileset-19-partial-src-main-java.xml`); o shell mantém 35 opções e 18 filesets.
- CI (integração contínua: rotina automática que constrói e testa o projeto a cada mudança; exemplo: GitHub Actions): `.github/workflows/ci.yml`, `windows-latest`, JDK 21 (Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: `java` e `javac`) na distribuição Zulu, em cinco passos na ordem shell → parcial → cenário combinado → fixtures → opt-in.
- Fontes: `pom.xml`, `feature-archetype/pom.xml`, `.github/workflows/ci.yml`, `README.md`, `src/test/groovy/run-archetype-post-generate-tests.groovy`, `.specify/memory/constitution.md`, `plan.md`, `spec.md`.

5. Instruções de geração de tarefas
- Leia plan.md, spec.md, os artefatos disponíveis e a constitution.
- Use o tasks template como estrutura.
- Phase 1: Setup.
- Phase 2: Foundational.
- Phase 3+: uma fase por user story, usando a tabela da seção 2.
- Fase final: Polish.
- Nesta feature, Setup e Foundational não têm escopo novo: as Fases 1 e 2 do roadmap (plano de longo prazo em etapas; exemplo: a Fase 3 do roadmap) já estão entregues. Registre apenas a confirmação de pré-requisito; não crie tarefas artificiais.
- Use a tabela da seção 2 como contrato.
- Reproduza a matriz de identidade (tabela que diz quais modelos são cópias e qual é transformado; exemplo: 13 cópias e 1 entidade) nas tarefas do portão de definição.
- Reproduza as colunas Depende de e Testes no tasks.md.
- Inclua a seção "Dependências & Ordem de Execução" com as regras acima.
- Inclua a linha "Tests:" com o resumo da coluna Testes.
- Não invente dependências nem testes.
- Nomeie cada fase de user story como "Phase N: User Story K - Fase M — <nome> (Priority: PM)".
- Não crie fases de feature próprias; não renumere.
- Inclua o bloco PHASE-MAP v1 e o bloco "Como executar por fase da feature" no topo do tasks.md; ele é o Mapa de fases.
- Preserve os nomes e a ordem das fases quando existirem.
- Use o formato `- [ ] T001 [P?] [US?] Descrição com caminho`.
- Use `[P]` (marca de tarefa paralelizável: pode rodar ao mesmo tempo que outra; exemplo: dois arquivos diferentes) apenas em tarefas paralelizáveis, com arquivos diferentes e sem dependência de tarefa incompleta.
- Use `[USn]` (rótulo da user story; exemplo: `[US1]`) apenas nas fases de user story.
- Gere tarefas de teste somente se a spec, o plano, a constitution ou a entrada pedirem TDD ou testes. Nesta feature, a spec e o plano pedem suítes, portões e guarda; portanto, gere tarefas de teste e de atualização de teste nas fases indicadas.
- Se não houver pedido de testes, não gere tarefas de teste.
- Use caminhos exatos de arquivo.
- O arnês deve usar cache (guarda temporária do resultado para não repetir o trabalho; exemplo: a raiz derivada guardada pelo arnês).
- Preserve as verificações de atributos customizados (campos adicionais definidos pelo usuário; exemplo: `custom_entity_attributes_list`) e da condição dos acessórios (regra que decide quando os métodos de acesso são gerados; exemplo: `#if(${enable_lombok_support} == "false")`).
- A entidade derivada deve terminar com CRLF (Carriage Return Line Feed: par de caracteres que marca o fim de uma linha; exemplo: `\r\n`).
- Não antecipe a Fase 4 do roadmap nem o oráculo de paridade (referência que compara a saída do caminho completo com a do parcial; exemplo: comparar as duas saídas geradas).
- Cite `data-model.md` e `Entity.field` nos tasks que implementam campos restritos. Exemplos: `SharedModel.relativePath`, `SharedModel.group`, `DerivationContract.requiredMarkers`, `DerivedEntity.endsWithCrlf`, `DivergenceGuard.copyCount`, `DivergenceGuard.identicalCount`.
- Inclua grafo de dependências (desenho de quem depende de quem; exemplo: Fase 2 depende da Fase 1), exemplos de paralelismo, critérios de teste independentes e MVP (Minimum Viable Product: menor versão que entrega valor; exemplo: a primeira fase demonstrável).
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

6. Metadiretrizes para o Tasks (regras sobre como gerar o arquivo, não requisitos do produto; exemplo: reportar o total de tarefas)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas (trabalho que pode acontecer ao mesmo tempo; exemplo: duas tarefas `[P]` em arquivos diferentes), escopo do MVP e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA (status em que o arquivo é regravado por completo), regenere o tasks.md por completo, renumere (dê novos números na ordem; exemplo: T001, T002...) e reavalie fases, dependências, paralelismo, MVP e critérios de teste.
- Em CRIAÇÃO, crie o tasks.md do zero.
- Não use o tasks.md anterior como base.

Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Spec Kit | Conjunto de comandos que organiza especificação, plano e tarefas; exemplo: `/speckit.tasks`. | Seção 2 |
| Tasks | Comando que transforma o plano em lista de tarefas; exemplo: `/speckit.tasks`. | Seção 2; Metadiretrizes |
| Plano | Documento que descreve a abordagem técnica; exemplo: `plan.md`. | Contexto; Convenções |
| Spec | Documento que descreve o que a feature deve fazer; exemplo: `spec.md`. | Contexto; Convenções |
| Feature | Capacidade nova que o projeto entrega; exemplo: fonte única dos modelos. | Contexto |
| User Story | Necessidade contada do ponto de vista de um ator; exemplo: US1. | Seção 2 |
| Prioridade | Ordem de importância; exemplo: P1. | Seção 2 |
| Fase | Fatia entregável da feature; exemplo: Fase 1. | Seção 2 |
| PHASE-MAP | Tabela que liga cada fase da feature a uma fase do Tasks; exemplo: Fase 1 → Phase 3. | Seção 2 |
| Setup | Fase de preparação; exemplo: a etapa que antecede o trabalho. | Seção 2 |
| Foundational | Fase de base obrigatória; exemplo: a base que bloqueia as histórias. | Seção 2 |
| Polish | Fase final de acabamento; exemplo: revisão e documentação. | Seção 2 |
| MVP | Minimum Viable Product: menor versão que entrega valor; exemplo: a primeira fase demonstrável. | Seção 5 |
| TDD | Test-Driven Development: escrever o teste antes do código; exemplo: o teste que falha antes da implementação. | Seção 2 |
| Groovy | Linguagem de script usada no build e nos testes; exemplo: `DeriveSharedTemplates.groovy`. | Convenções |
| Maven | Ferramenta de build que compila, testa e empacota; exemplo: `mvn install`. | Convenções |
| POM | Project Object Model: arquivo que declara como o projeto é compilado e empacotado; exemplo: `pom.xml`. | Convenções |
| JAR | Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato do parcial. | Convenções |
| Velocity | Motor de modelos que substitui variáveis nos arquivos; exemplo: renderizar o controlador. | Convenções |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: `entity-contract`. | Convenções |
| Suíte | Conjunto de verificações automáticas; exemplo: `PartialTemplatesTest`. | Contexto; Convenções |
| Guarda | Verificação automática que falha quando um estado indesejado volta; exemplo: falhar se uma cópia local reaparecer. | Contexto |
| Derivação | Ato de produzir os modelos do parcial a partir da origem do shell; exemplo: copiar 13 e transformar 1. | Seção 2; Seção 5 |
| Entidade | Representação de um conceito do negócio que vira cadastro; exemplo: a classe `Produto`. | Seção 2 |
| Modelo (template) | Texto usado como molde para gerar arquivos; exemplo: o modelo que vira o controlador. | Contexto |
| Shell | Estrutura inicial comum da aplicação; exemplo: a geração que cria o app com a primeira funcionalidade. | Contexto |
| Parcial | Gerador que acrescenta uma funcionalidade a uma aplicação já existente; exemplo: acrescentar Produto a um app que já tem Cliente. | Contexto |
| Fonte única | Uma só origem para os modelos, consumida pelos dois caminhos; exemplo: os 14 modelos do shell usados pelo parcial. | Contexto |
| Byte a byte | Comparação exata, caractere por caractere; exemplo: os 13 modelos idênticos. | Seção 2 |
| CRLF | Carriage Return Line Feed: par de caracteres que marca o fim de uma linha; exemplo: `\r\n`. | Seção 5 |
| Opt-in | Modo ativado só quando alguém pede explicitamente; exemplo: `-Deda.verify.installed.jar=true`. | Seção 2 |
| Portão (gate) | Checagem automática que bloqueia o avanço quando uma regra falha; exemplo: o teste que exige 14 modelos derivados. | Seção 2 |
| Arnês (harness) | Programa que monta o ambiente de teste e entrega os arquivos a serem verificados; exemplo: `PartialHarness`. | Seção 2 |
| CI | Integração contínua: rotina automática que constrói e testa o projeto a cada mudança; exemplo: GitHub Actions. | Convenções |
| JDK | Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: `java` e `javac`. | Convenções |
| Golden | Arquivo de referência com o resultado esperado; exemplo: `entity-expected.java`. | Seção 2 |
| Opção (flag) | Escolha passada ao gerador para ligar ou desligar uma capacidade; exemplo: `enable_lombok_support`. | Contexto |
| Fileset | Grupo de arquivos copiados juntos numa geração; exemplo: `fileset-19-partial-src-main-java.xml`. | Convenções |
| Atributos customizados | Campos adicionais definidos pelo usuário; exemplo: `custom_entity_attributes_list`. | Seção 5 |
| Contrato | Regra fixa que descreve o que deve ser cumprido; exemplo: a ordem Fase 1 → Fase 7. | Seção 2 |
| Leitor do contrato | Parte do código gerado que localiza e lê o contrato da funcionalidade; exemplo: `ContractJson.java`. | Seção 2 |
| Artefato | Produto final do build; exemplo: o JAR do parcial com 14 modelos. | Seção 2; Convenções |
| Cache | Guarda temporária do resultado para não repetir o trabalho; exemplo: a raiz derivada guardada pelo arnês. | Seção 5 |
| Runner | Programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`. | Convenções |
| Lint | Análise automática de estilo e erros simples; exemplo: um verificador de formatação. | Convenções |
| Constitution | Documento com os princípios obrigatórios do projeto; exemplo: `.specify/memory/constitution.md`. | Seção 2; Seção 5 |
| Roadmap | Plano de longo prazo em etapas; exemplo: a Fase 3 do roadmap. | Seção 5 |
| Migração | Ato de mover um projeto já gerado para a nova estrutura; exemplo: reescrever um app antigo. | Contexto |
| Oráculo de paridade | Referência que compara a saída do caminho completo com a do parcial; exemplo: comparar as duas saídas geradas. | Seção 5 |
| Cópia local | Arquivo de modelo guardado dentro do parcial em vez de vir da origem; exemplo: os 14 arquivos a remover. | Seção 2 |
| Contrato de transformação | Regra fixa que diz o que é copiado e o que é transformado; exemplo: a lista dos 14 caminhos. | Seção 2 |
| Matriz de identidade | Tabela que diz quais modelos são cópias e qual é transformado; exemplo: 13 cópias e 1 entidade. | Seção 5 |
| Condição dos acessórios | Regra que decide quando os métodos de acesso são gerados; exemplo: `#if(${enable_lombok_support} == "false")`. | Seção 5 |
| Autenticação | Processo de provar quem é o usuário; exemplo: campos de usuário e senha. | Seção 2 |
| Normalizada | Sem os blocos de autenticação e com a condição dos acessórios do parcial; exemplo: a entidade derivada. | Seção 2 |
| Divergência | Diferença entre cópias do mesmo modelo; exemplo: uma cópia local que não bate com o shell. | Contexto |
