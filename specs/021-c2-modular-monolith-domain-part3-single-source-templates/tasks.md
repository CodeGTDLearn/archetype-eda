# Tasks: Fonte Única dos Modelos entre Shell e Parcial

**Input**: Design documents from `/specs/021-c2-modular-monolith-domain-part3-single-source-templates/`

**Prerequisites**: `plan.md` (obrigatório), `spec.md` (obrigatório para as user stories), `research.md`, `data-model.md`, `contracts/`, `quickstart.md`.

**Tests**: A spec e o plano pedem suítes (conjuntos de verificações automáticas), portões (checagens que bloqueiam o avanço) e guarda (verificação que falha se um estado indesejado voltar). As Phases 6 a 8 incluem tarefas de teste ou de atualização de teste; as Phases 3 a 5 e 9 incluem validações de derivação, build e artefato.

**Organization**: As tarefas são agrupadas por fase da feature. Cada fase é implementável, testável e demonstrável isoladamente. A ordem é obrigatória: Fase 1 → Fase 7.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: pode rodar em paralelo; exige arquivos diferentes e nenhuma dependência de tarefa incompleta.
- **[Story]**: user story da fase; exemplo: `[US1]`.
- Toda tarefa traz o caminho exato do arquivo ou o alvo do comando.

## Path Conventions

- Módulo raiz: `pom.xml`, `src/main/resources/archetype-resources/`, `src/test/`, `README.md`.
- Projeto separado do parcial: `feature-archetype/`.
- Suítes: `src/test/archetype-post-generate/`.
- Runner: `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- Fixtures: `src/test/resources/projects/`.
- Golden: `src/test/resources/partial/single-source/entity-expected.java`.

## Mapa de fases

Leitura rápida: **Fase** é uma fatia entregável da feature (exemplo: Fase 1); **User Story** é uma necessidade contada do ponto de vista de um ator (exemplo: US1); **PHASE-MAP** é a tabela que liga cada fase da feature a uma fase do Tasks (exemplo: Fase 1 → Phase 3); **derivação** é o ato de produzir os modelos do parcial a partir da origem do shell (exemplo: copiar 13 e transformar 1); **entidade** é a representação de um conceito do negócio que vira cadastro (exemplo: a classe `Produto`); **byte a byte** é a comparação exata, caractere por caractere (exemplo: os 13 modelos idênticos); **autenticação** é o processo de provar quem é o usuário (exemplo: campos de usuário e senha); **normalizada** significa sem os blocos de autenticação e com a condição dos acessórios do parcial (exemplo: a entidade derivada); **condição dos acessórios** é a regra que decide quando os métodos de acesso são gerados (exemplo: `#if(${enable_lombok_support} == "false")`). O glossário no fim do arquivo completa as definições.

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

### Como executar por fase da feature

Caminho canônico: `/speckit-gen-implement` (pergunta por fase). Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement` Implemente somente a Phase 3: User Story 1 - Fase 1 — Contrato de Transformação da Entidade. Não execute as demais.

- Fase 2:
  `/speckit.implement` Implemente somente a Phase 4: User Story 2 - Fase 2 — Build do Parcial Consome a Fonte. Requer Fase 1. Não execute as demais.

- Fase 3:
  `/speckit.implement` Implemente somente a Phase 5: User Story 3 - Fase 3 — Harness Lê a Fonte Sincronizada. Requer Fase 2. Não execute as demais.

- Fase 4:
  `/speckit.implement` Implemente somente a Phase 6: User Story 4 - Fase 4 — Template Gate do Parcial. Requer Fase 3. Não execute as demais.

- Fase 5:
  `/speckit.implement` Implemente somente a Phase 7: User Story 5 - Fase 5 — Remoção das Cópias e Guarda de Divergência. Requer Fase 4. Não execute as demais.

- Fase 6:
  `/speckit.implement` Implemente somente a Phase 8: User Story 6 - Fase 6 — Liberação da Documentação no Teste. Requer Fase 5. Não execute as demais.

- Fase 7:
  `/speckit.implement` Implemente somente a Phase 9: User Story 7 - Fase 7 — Documentação da Fonte Única. Requer Fase 6. Não execute as demais.

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Confirmar o ambiente e os pré-requisitos de produto. Não há escopo novo nesta fase.

- [ ] T001 Confirmar os pré-requisitos: Fases 1 e 2 do roadmap (plano de longo prazo em etapas) entregues; branch `021-c2-modular-monolith-domain-part3-single-source-templates`; árvore `src/main/resources/archetype-resources/` com os 14 modelos.

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Confirmar a linha de base e os arquivos que bloqueiam as histórias.

**⚠️ CRITICAL**: Nenhuma fase de user story começa antes desta confirmação.

- [ ] T002 Confirmar o catálogo: 35 opções e 18 filesets em `src/main/resources/META-INF/maven/`; 9 opções e 2 filesets em `feature-archetype/src/main/resources/META-INF/maven/`.
- [ ] T003 [P] Confirmar a linha de base: `mvn -B clean test` verde com 52 suítes em `src/test/archetype-post-generate/`, 26 fixtures (cenários de teste fixos com uma combinação de opções) em `src/test/resources/projects/` e 43 testes na fixture de contrato, conforme `src/test/resources/projects/entity-contract/verify.groovy`.
- [ ] T004 [P] Confirmar que `feature-archetype/pom.xml` e `src/test/groovy/run-archetype-post-generate-tests.groovy` existem.

**Checkpoint**: Base confirmada. As fases de user story podem começar na ordem obrigatória.

---

## Phase 3: User Story 1 - Fase 1 — Contrato de Transformação da Entidade (Priority: P1)

**Goal**: Criar o contrato de transformação que deriva os 14 modelos da origem do shell, copia 13 byte a byte e transforma somente a entidade.

**Independent Test**: Executar a derivação em diretório temporário e conferir 14 modelos, 13 byte a byte idênticos ao shell, a entidade sem usuário/senha, a condição `#if(${enable_lombok_support} == "false")` e o `ContractJson` idêntico ao shell.

### Implementation for User Story 1

- [X] T005 [US1] Criar `feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy` com `derive(File shellRoot, File outputRoot)`, as propriedades `eda.shell.archetype.resources` e `eda.partial.derived.resources`, a entrada de build e a resolução do módulo parcial com `project.basedir` e fallback para `feature-archetype/`.
- [X] T006 [US1] Declarar em `feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy` os 14 caminhos (`SharedModel.relativePath`, `SharedModel.group`) e os marcadores (`DerivationContract.requiredMarkers`) como constantes; ver `data-model.md` (`SharedModel`, `DerivationContract`).
- [X] T007 [US1] Implementar em `feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy` a cópia byte a byte dos 13 modelos com `Files.copy(..., REPLACE_EXISTING)`.
- [X] T008 [US1] Implementar em `feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy` a transformação da entidade: trocar a condição inicial, remover os dois blocos de autenticação e garantir `DerivedEntity.endsWithCrlf`.
- [X] T009 [US1] Implementar em `feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy` a validação da origem do shell, dos marcadores e as mensagens de falha com regra, caminho e ação.
- [X] T010 [US1] Implementar em `feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy` o log final: 14 escritos, 13 copiados, 1 transformado; em falha, lançar exceção.
- [X] T011 [US1] Revisar `specs/021-c2-modular-monolith-domain-part3-single-source-templates/contracts/derivation-contract.md` contra o script e ajustar se necessário.

### Validação da User Story 1

- [X] T012 [US1] Executar a derivação em diretório temporário e conferir 14 modelos; comparar os 13 com `src/main/resources/archetype-resources/` e a entidade com `feature-archetype/src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__.java`.
- [X] T013 [US1] Provar as falhas: remover um marcador em uma cópia temporária de `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__.java`, apontar a origem do shell para um diretório inexistente e inverter a ordem shell → parcial; conferir as mensagens claras.

**Checkpoint**: A derivação produz 14 modelos, 13 cópias e 1 entidade transformada; a árvore do shell não foi alterada.

---

## Phase 4: User Story 2 - Fase 2 — Build do Parcial Consome a Fonte (Priority: P2)

**Goal**: Fazer o build do parcial executar a derivação antes do empacotamento e incluir os 14 modelos no artefato, sem depender das cópias locais.

**Independent Test**: Fazer um build limpo do parcial, inspecionar o artefato e conferir 14 modelos, o `ContractJson` na forma do shell e a entidade sem usuário/senha.

### Implementation for User Story 2

- [X] T014 [US2] Atualizar `feature-archetype/pom.xml` com a execução `derive-shared-templates` do `groovy-maven-plugin` em `generate-resources`.
- [X] T015 [US2] Adicionar em `feature-archetype/pom.xml` o recurso `${project.build.directory}/generated-resources` depois de `src/main/resources`.
- [X] T016 [US2] Excluir em `feature-archetype/pom.xml` os 14 caminhos locais do recurso `src/main/resources`; manter `archetype-resources/pom.xml` e `META-INF/`.

### Validação da User Story 2

- [X] T017 [P] [US2] Executar `mvn -B -f feature-archetype/pom.xml clean install` e contar 14 `.java` em `feature-archetype/target/generated-resources/archetype-resources/`.
- [X] T018 [P] [US2] Inspecionar `feature-archetype/target/classes/archetype-resources/` e o JAR com `jar tf`; conferir 14 `.java`, 1 `pom.xml`, o descritor `META-INF/maven/archetype-metadata.xml` e 0 duplicados.
- [X] T019 [US2] Conferir o `ContractJson.java` do JAR na forma do shell e a entidade sem usuário/senha.
- [X] T020 [US2] Rodar `mvn -B clean install "-Darchetype.test.skip=true"` e confirmar que o build do shell continua verde e não usa a derivação.
- [X] T021 [US2] Confirmar 35/18 em `src/main/resources/META-INF/maven/` e 9/2 em `feature-archetype/src/main/resources/META-INF/maven/`; 0 opções novas e 0 dependências novas de produção.

**Checkpoint**: O artefato do parcial contém 14 modelos derivados e não depende das cópias locais.

---

## Phase 5: User Story 3 - Fase 3 — Harness Lê a Fonte Sincronizada (Priority: P3)

**Goal**: Fazer o arnês de teste ler os 14 modelos derivados, com cache, e manter o acesso aos recursos próprios do parcial, inclusive o POM mínimo.

**Independent Test**: Chamar o arnês para a entidade, o `ContractJson` e o POM mínimo; conferir os arquivos derivados e o recurso próprio.

### Implementation for User Story 3

- [X] T022 [US3] Adicionar o cache da raiz derivada em `src/test/archetype-post-generate/PartialHarness.groovy`.
- [X] T023 [US3] Implementar `derivedRoot()` em `src/test/archetype-post-generate/PartialHarness.groovy` executando `DeriveSharedTemplates.groovy` com a origem do shell e a saída temporária.
- [X] T024 [US3] Implementar `derivedTemplate(String relative)` em `src/test/archetype-post-generate/PartialHarness.groovy` como `new File(derivedRoot(), relative)`.
- [X] T025 [US3] Implementar `partialResource(String relative)` em `src/test/archetype-post-generate/PartialHarness.groovy` como `new File(TEMPLATES, relative)`.
- [X] T026 [US3] Manter `template(String relative)` em `src/test/archetype-post-generate/PartialHarness.groovy` lendo a origem nesta fase, para não quebrar as suítes antigas.
- [X] T027 [US3] Atualizar o comentário de abertura de `src/test/archetype-post-generate/PartialHarness.groovy`.

### Validação da User Story 3

- [X] T028 [US3] Chamar `derivedTemplate` para a entidade e o `ContractJson`, e `partialResource("pom.xml")`; conferir os três arquivos.
- [X] T029 [US3] Conferir em `src/test/archetype-post-generate/PartialHarness.groovy` que a derivação roda uma vez por instância (cache) e que o diretório temporário é removido no fim da JVM.
- [X] T030 [US3] Rodar `mvn -B clean test` e confirmar as 52 suítes verdes.

**Checkpoint**: O arnês lê a fonte derivada e o POM mínimo; as suítes existentes continuam verdes.

---

## Phase 6: User Story 4 - Fase 4 — Template Gate do Parcial (Priority: P4)

**Goal**: Atualizar o portão de modelos e o portão de definição para ler os 14 modelos da fonte derivada e afirmar a unificação do leitor do contrato, sem enfraquecer as verificações de comportamento.

**Independent Test**: Rodar os dois portões e conferir 14 modelos da fonte derivada, `ContractJson` na forma do shell, entidade sem usuário/senha e verificações de comportamento ativas.

**Matriz de identidade**: 4 principais = 3 cópias (Controller, Repository, Service) + 1 entidade transformada; 10 de contrato = 10 cópias; total 14 = 13 idênticos + 1 transformado.

### Tests for User Story 4

- [X] T031 [P] [US4] Atualizar `src/test/archetype-post-generate/PartialTemplatesTest.groovy` para renderizar os 4 principais com Velocity e usar `h.derivedTemplate` nos 4 principais e nos 10 de contrato.
- [X] T032 [US4] Atualizar `src/test/archetype-post-generate/PartialTemplatesTest.groovy` para afirmar o `ContractJson` na forma do shell, a entidade sem `username`/`password`, a condição dos acessórios `#if(${enable_lombok_support} == "false")` com atributos customizados desligados e o método de acesso do identificador; ver `data-model.md` (`DerivedEntity`).
- [X] T033 [P] [US4] Atualizar `src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy` para usar `h.derivedTemplate` nos 14 modelos e `h.partialResource("pom.xml")` no POM mínimo.

### Implementation for User Story 4

- [X] T034 [US4] Substituir em `src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy` a "diferença controlada" pela matriz: 10 de contrato idênticos, 3 principais idênticos, 1 entidade transformada e 13 de 14 idênticos.
- [X] T035 [US4] Atualizar a verificação opt-in em `src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy`: 14 modelos, entidade sem usuário/senha e `ContractJson` na forma do shell.
- [X] T036 [US4] Contar as verificações antes/depois em `src/test/archetype-post-generate/PartialTemplatesTest.groovy` e `src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy` e garantir que nenhuma verificação de comportamento foi removida, incluindo o método de acesso do identificador, 9/2, 35/18, ausência de caminho antigo e ausência de opção fora das 9.
- [X] T037 [US4] Rodar `mvn -B clean test`.
- [X] T038 [US4] Revisar o diff de `src/test/archetype-post-generate/PartialTemplatesTest.groovy` e `src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy`.
- [X] T039 [US4] Confirmar que nenhum teste lê as cópias locais em `feature-archetype/src/main/resources/archetype-resources/`.

**Checkpoint**: Os dois portões leem a fonte derivada e preservam as verificações de comportamento.

---

## Phase 7: User Story 5 - Fase 5 — Remoção das Cópias e Guarda de Divergência (Priority: P5)

**Goal**: Remover os 14 modelos locais do parcial e instalar uma guarda que falha se uma cópia voltar ou se a transformação divergir.

**Independent Test**: Conferir 0 cópias locais, 14 derivados, 13 idênticos, a entidade no golden e o `ContractJson` idêntico ao shell; simular uma cópia e conferir que a guarda falha.

### Tests for User Story 5

- [X] T040 [P] [US5] Criar `src/test/resources/partial/single-source/entity-expected.java` a partir da entidade derivada da Fase 1; conferir CRLF e ausência de autenticação.
- [X] T041 [P] [US5] Criar `src/test/archetype-post-generate/PartialSingleSourceGuardTest.groovy` com `violations(File partialSource, File shellRoot, File derivedRoot)`.
- [X] T042 [US5] Implementar em `src/test/archetype-post-generate/PartialSingleSourceGuardTest.groovy` as verificações `DivergenceGuard.copyCount`, `DivergenceGuard.derivedCount`, `DivergenceGuard.identicalCount`, `DivergenceGuard.entityMatchesGolden` e `DivergenceGuard.contractJsonMatchesShell`.
- [X] T043 [US5] Criar em `src/test/archetype-post-generate/PartialSingleSourceGuardTest.groovy` as árvores sintéticas: árvore anterior (14 cópias) falha; árvore final passa; cópia recolocada falha; modelo divergente falha; transformação extra falha; marcador removido faz a derivação falhar.
- [X] T044 [US5] Aceitar em `src/test/archetype-post-generate/PartialSingleSourceGuardTest.groovy` a árvore alternativa `-Deda.single.source.tree=<path>`; o padrão é `feature-archetype/src/main/resources/archetype-resources/`.
- [X] T045 [US5] Registrar `src/test/archetype-post-generate/PartialSingleSourceGuardTest.groovy` em `src/test/groovy/run-archetype-post-generate-tests.groovy`.

### Implementation for User Story 5

- [X] T046 [P] [US5] Remover os 14 arquivos em `feature-archetype/src/main/resources/archetype-resources/...`; manter o `pom.xml` mínimo.
- [X] T047 [US5] Remover os diretórios vazios em `feature-archetype/src/main/resources/archetype-resources/`.
- [X] T048 [P] [US5] Remover as exclusões dos 14 caminhos do `feature-archetype/pom.xml`.
- [X] T049 [US5] Rodar `mvn -B clean test`; a guarda passa com 0 cópias e o total é 53 suítes.
- [X] T050 [US5] Rodar `mvn -B -f feature-archetype/pom.xml clean install` e `mvn -B test "-Deda.verify.installed.jar=true"`.
- [X] T051 [US5] Confirmar que a árvore do parcial tem somente o POM mínimo em `feature-archetype/src/main/resources/archetype-resources/`.

**Checkpoint**: 0 cópias locais; a guarda detecta cópia, divergência e transformação extra.

---

## Phase 8: User Story 6 - Fase 6 — Liberação da Documentação no Teste (Priority: P6)

**Goal**: Permitir que a documentação da fonte única seja publicada, mantendo proibida a antecipação da Fase 4 do roadmap e do oráculo de paridade.

**Independent Test**: Rodar o teste de consistência com o `README.md` atual; inserir "fonte única de modelos" e conferir que passa; inserir "Fase 4" e "oráculo de paridade" e conferir que falha.

### Tests for User Story 6

- [X] T052 [US6] Atualizar `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` na verificação 3.9.11: remover a proibição de "fonte única de modelos".
- [X] T053 [US6] Manter em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` as proibições de "Fase 4" (Fase 4 do roadmap) e "oráculo de paridade".
- [X] T054 [US6] Adicionar em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` um comentário explicando o termo liberado e os termos ainda proibidos.

### Implementation for User Story 6

- [X] T055 [US6] Provar o teste positivo com "fonte única de modelos" em uma cópia do `README.md`.
- [X] T056 [US6] Provar os testes negativos com "Fase 4" e "oráculo de paridade"; restaurar o `README.md`.
- [X] T057 [US6] Rodar `mvn -B clean test` e confirmar que o `README.md` não mudou e que as demais verificações (9/2, 35/18, contrato por funcionalidade, merge do POM, caminho antigo e contagem) continuam ativas.

**Checkpoint**: "fonte única de modelos" é permitido; "Fase 4" (Fase 4 do roadmap) e "oráculo de paridade" continuam proibidos.

---

## Phase 9: User Story 7 - Fase 7 — Documentação da Fonte Única (Priority: P7)

**Goal**: Documentar no `README.md` que os 14 modelos vêm de uma única origem, como a entidade é transformada e que existe guarda contra cópias.

**Independent Test**: Ler a seção `Archetype Parcial` e conferir a fonte única, a transformação, a ausência de cópias e a guarda; rodar o teste de consistência.

### Implementation for User Story 7

- [X] T058 [US7] Atualizar `README.md`, seção `Archetype Parcial`, com o item da fonte única: origem, 13 cópias + 1 transformação, 0 cópias locais, guarda, `ContractJson` e derivação no build.

### Validação da User Story 7

- [X] T059 [US7] Conferir em `README.md` que o texto não menciona "Fase 4" (Fase 4 do roadmap) nem "oráculo de paridade".
- [X] T060 [US7] Rodar `mvn -B clean test` e o teste de consistência do `README.md`, conferindo o catálogo 9/2, o contrato por funcionalidade, o merge do POM e o comando.
- [X] T061 [US7] Confirmar que `specs/_archive/` e as specs históricas não mudaram.
- [X] T062 [US7] Conferir a seção `Archetype Parcial` e os termos esperados: `fonte única de modelos`, `14 modelos`, `13 idênticos`, `entidade transformada`, `0 cópias locais`, `guarda de divergência` e `ContractJson`.
- [X] T063 [US7] Confirmar que o `README.md` é a única documentação corrente alterada.

**Checkpoint**: O README documenta a fonte única e a guarda; a documentação histórica permanece intacta.

---

## Phase 10: Polish & Cross-Cutting Concerns

**Purpose**: Validação final e portões de aceite. Não crie escopo novo.

**CI**: a sequência T064-T069 é a mesma do CI (integração contínua: rotina automática que constrói e testa o projeto a cada mudança; exemplo: GitHub Actions), que usa JDK 21 (Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: `java` e `javac`).

- [X] T064 Rodar `mvn -B clean test` na raiz do repositório (`pom.xml`).
- [X] T065 Rodar `mvn -B clean install "-Darchetype.test.skip=true"` na raiz do repositório (`pom.xml`).
- [X] T066 Rodar `mvn -B -f feature-archetype/pom.xml clean install`.
- [X] T067 Rodar `mvn -B test "-Deda.combined=true"` na raiz do repositório (`pom.xml`).
- [X] T068 Rodar `mvn -B clean integration-test` na raiz do repositório (`pom.xml`).
- [X] T069 Rodar `mvn -B test "-Deda.verify.installed.jar=true"` na raiz do repositório (`pom.xml`).
- [X] T070 Revisar e executar a sequência de aceite de `specs/021-c2-modular-monolith-domain-part3-single-source-templates/quickstart.md`.
- [X] T071 Confirmar 35/18 em `src/main/resources/META-INF/maven/`, 9/2 em `feature-archetype/src/main/resources/META-INF/maven/`, 53 suítes, 56 arquivos `.groovy`, 0 opções novas, 0 dependências novas de produção, 0 projetos gerados migrados, 0 entregas de C1, 0 geração de múltiplas funcionalidades por execução, 0 compartilhamento das 3 peças de autenticação do shell, 0 unificação do POM mínimo com o POM do shell e 0 comparação byte a byte das saídas geradas.

---

## Dependências e Ordem de Execução

### Phase Dependencies

- **Setup (Phase 1)**: sem dependência.
- **Foundational (Phase 2)**: depende de Setup; bloqueia as fases de user story.
- **Fase 1 / US1 (Phase 3)**: depende de Foundational.
- **Fase 2 / US2 (Phase 4)**: depende de Foundational + Fase 1.
- **Fase 3 / US3 (Phase 5)**: depende de Foundational + Fase 2.
- **Fase 4 / US4 (Phase 6)**: depende de Foundational + Fase 3.
- **Fase 5 / US5 (Phase 7)**: depende de Foundational + Fase 4.
- **Fase 6 / US6 (Phase 8)**: depende de Foundational + Fase 5.
- **Fase 7 / US7 (Phase 9)**: depende de Foundational + Fase 6.
- **Polish (Phase 10)**: depende de todas as 7 fases de feature.

### User Story Dependencies

- **US1 (P1)**: primeira fatia; não depende de outra user story.
- **US2 (P2)**: depende de US1.
- **US3 (P3)**: depende de US2.
- **US4 (P4)**: depende de US3.
- **US5 (P5)**: depende de US4.
- **US6 (P6)**: depende de US5.
- **US7 (P7)**: depende de US6.

As fases de feature são sequenciais. Não trate as user stories como paralelas entre si; o paralelismo existe apenas dentro de uma fase, entre tarefas `[P]` com arquivos diferentes.

### Within Each User Story

- Tarefas de teste ou de atualização de teste antes das tarefas de implementação quando a fase tiver as duas.
- Modelos e constantes antes da transformação.
- Derivação antes do build.
- Arnês antes dos portões.
- Portões antes da remoção das cópias.
- Remoção antes da guarda final.
- Documentação depois da liberação do termo no teste.

### Parallel Opportunities

- T003 e T004: confirmações independentes de linha de base.
- T017 e T018: duas inspeções do artefato depois do build.
- T031 e T033: dois portões em arquivos diferentes.
- T040 e T041: golden e guarda em arquivos diferentes.
- T046 e T048: remoção das cópias e remoção das exclusões do POM em arquivos diferentes.

---

## Parallel Example

```text
# Fase 4 (US2): depois do build, as duas inspeções podem rodar juntas.
Task: "Contar 14 .java em feature-archetype/target/generated-resources/archetype-resources/"
Task: "Inspecionar feature-archetype/target/classes/archetype-resources/ e o JAR"

# Fase 6 (US4): os dois portões estão em arquivos diferentes.
Task: "Atualizar PartialTemplatesTest.groovy"
Task: "Atualizar PartialModuleDefinitionTest.groovy"

# Fase 7 (US5): o golden e a guarda estão em arquivos diferentes.
Task: "Criar entity-expected.java"
Task: "Criar PartialSingleSourceGuardTest.groovy"
```

---

## Implementation Strategy

### Primeira fatia demonstrável

1. Concluir Setup e Foundational.
2. Concluir a Fase 1 / US1: contrato de transformação.
3. **PARAR e VALIDAR** a derivação em diretório temporário.
4. A Fase 1 é a primeira fatia demonstrável, mas não é o MVP (Minimum Viable Product: menor versão que entrega valor; exemplo: a primeira fase demonstrável) da feature; a feature só fecha na Fase 7.

### Entrega incremental

1. Fase 1: contrato de transformação.
2. Fase 2: build do parcial consome a fonte.
3. Fase 3: arnês lê a fonte sincronizada.
4. Fase 4: portões leem a fonte derivada.
5. Fase 5: cópias removidas e guarda instalada.
6. Fase 6: documentação liberada no teste.
7. Fase 7: documentação publicada.
8. Polish: sequência de aceite completa.

### Fora de escopo

- Fase 4 do roadmap e oráculo de paridade.
- Migração de projetos já gerados.
- Opção nova, dependência nova de produção ou mudança de comportamento.
- Alteração da documentação histórica.
- Comparação byte a byte das saídas geradas.

---

## Notes

- `[P]` exige arquivos diferentes e nenhuma dependência de tarefa incompleta.
- `[USn]` aparece apenas nas fases de user story.
- Cada fase termina com um checkpoint verificável.
- Não use `tasks.md` anterior como base.
- Não antecipe a Fase 4 do roadmap.
- Respeite a constitution e as restrições de escopo.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Fase | Fatia entregável da feature; exemplo: Fase 1. | Mapa de fases; todas as fases |
| User Story | Necessidade contada do ponto de vista de um ator; exemplo: US1. | Mapa de fases |
| Prioridade | Ordem de importância; exemplo: P1. | Mapa de fases |
| PHASE-MAP | Tabela que liga cada fase da feature a uma fase do Tasks; exemplo: Fase 1 → Phase 3. | Mapa de fases |
| Setup | Fase de preparação; exemplo: confirmar o ambiente. | Phase 1 |
| Foundational | Fase de base obrigatória; exemplo: confirmar a linha de base. | Phase 2 |
| Polish | Fase final de acabamento; exemplo: rodar os portões de aceite. | Phase 10 |
| Derivação | Ato de produzir os modelos do parcial a partir da origem do shell; exemplo: copiar 13 e transformar 1. | Phase 3 |
| Entidade | Representação de um conceito do negócio que vira cadastro; exemplo: a classe `Produto`. | Phase 3 |
| Modelo (template) | Texto usado como molde para gerar arquivos; exemplo: o modelo que vira o controlador. | Phase 3 |
| Shell | Estrutura inicial comum da aplicação; exemplo: a geração que cria o app com a primeira funcionalidade. | Phase 1 |
| Parcial | Gerador que acrescenta uma funcionalidade a uma aplicação já existente; exemplo: acrescentar Produto a um app que já tem Cliente. | Phase 2 |
| Fonte única | Uma só origem para os modelos, consumida pelos dois caminhos; exemplo: os 14 modelos do shell usados pelo parcial. | Phase 9 |
| Byte a byte | Comparação exata, caractere por caractere; exemplo: os 13 modelos idênticos. | Phase 3 |
| CRLF | Carriage Return Line Feed: par de caracteres que marca o fim de uma linha; exemplo: `\r\n`. | Phase 3 |
| Arnês (harness) | Programa que monta o ambiente de teste e entrega os arquivos a serem verificados; exemplo: `PartialHarness`. | Phase 5 |
| Portão (gate) | Checagem automática que bloqueia o avanço quando uma regra falha; exemplo: o teste que exige 14 modelos derivados. | Phase 6 |
| Guarda | Verificação automática que falha quando um estado indesejado volta; exemplo: falhar se uma cópia local reaparecer. | Phase 7 |
| Golden | Arquivo de referência com o resultado esperado; exemplo: `entity-expected.java`. | Phase 7 |
| Opt-in | Modo ativado só quando alguém pede explicitamente; exemplo: `-Deda.verify.installed.jar=true`. | Phase 7 |
| Suíte | Conjunto de verificações automáticas; exemplo: `PartialTemplatesTest`. | Phase 2 |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: `entity-contract`. | Phase 2 |
| Build | Processo de compilar, testar e empacotar; exemplo: `mvn install`. | Phase 2 |
| POM | Project Object Model: arquivo que declara como o projeto é compilado e empacotado; exemplo: `pom.xml`. | Phase 4 |
| JAR | Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato do parcial. | Phase 4 |
| Maven | Ferramenta de build que compila, testa e empacota; exemplo: `mvn install`. | Phase 2 |
| Groovy | Linguagem de script usada no build e nos testes; exemplo: `DeriveSharedTemplates.groovy`. | Phase 3 |
| Velocity | Motor de modelos que substitui variáveis nos arquivos; exemplo: renderizar o controlador. | Phase 6 |
| CI | Integração contínua: rotina automática que constrói e testa o projeto a cada mudança; exemplo: GitHub Actions. | Phase 10 |
| JDK | Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: `java` e `javac`. | Phase 10 |
| Runner | Programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`. | Phase 5 |
| Contrato de transformação | Regra fixa que diz o que é copiado e o que é transformado; exemplo: a lista dos 14 caminhos. | Phase 3 |
| Leitor do contrato | Parte do código gerado que localiza e lê o contrato da funcionalidade; exemplo: `ContractJson.java`. | Phase 6 |
| MVP | Minimum Viable Product: menor versão que entrega valor; exemplo: a primeira fase demonstrável. | Implementation Strategy |
| Matriz de identidade | Tabela que diz quais modelos são cópias e qual é transformado; exemplo: 13 cópias e 1 entidade. | Phase 6 |
| Cópia local | Arquivo de modelo guardado dentro do parcial em vez de vir da origem; exemplo: os 14 arquivos a remover. | Phase 7 |
| Atributos customizados | Campos adicionais definidos pelo usuário; exemplo: `custom_entity_attributes_list`. | Phase 6 |
| Condição dos acessórios | Regra que decide quando os métodos de acesso são gerados; exemplo: `#if(${enable_lombok_support} == "false")`. | Phase 6 |
| Cache | Guarda temporária do resultado para não repetir o trabalho; exemplo: a raiz derivada guardada pelo arnês. | Phase 5 |
| Constitution | Documento com os princípios obrigatórios do projeto; exemplo: `.specify/memory/constitution.md`. | Notes |
| Roadmap | Plano de longo prazo em etapas; exemplo: a Fase 3 do roadmap. | Fora de escopo |
| Migração | Ato de mover um projeto já gerado para a nova estrutura; exemplo: reescrever um app antigo. | Fora de escopo |
| Oráculo de paridade | Referência que compara a saída do caminho completo com a do parcial; exemplo: comparar as duas saídas geradas. | Fora de escopo |
| Divergência | Diferença entre cópias do mesmo modelo; exemplo: uma cópia local que não bate com o shell. | Phase 7 |
| Normalizada | Sem os blocos de autenticação e com a condição dos acessórios do parcial; exemplo: a entidade derivada. | Phase 3 |
| Autenticação | Processo de provar quem é o usuário; exemplo: campos de usuário e senha. | Phase 3 |

## Phase 11: Convergence

- [ ] T072 Fazer a guarda enumerar a árvore de modelos do parcial e falhar com qualquer modelo além do POM mínimo, não só com os 14 caminhos conhecidos, per spec: Edge Cases (partial)
