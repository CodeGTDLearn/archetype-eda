# Tasks: Remoção do Suporte Logback/ELK do Archetype

**Input**: Design documents from `specs/025-remover-mecanismo-logback-elk/`

**Prerequisites**: `plan.md`, `spec.md`, `research.md`, `data-model.md`, `contracts/`, `quickstart.md`

**Tests**: A spec e o plano pedem atualização de suítes de contrato e fixtures. As tarefas de teste/ajuste são obrigatórias; não há TDD novo.

**Organization**: As tarefas são agrupadas por user story para permitir implementação e teste independentes.

## Mapa de fases

PHASE-MAP v1
MODE: PHASED

| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Artefatos Logback/ELK fora da árvore gerada | US1 | P1 | Phase 3 | Phase 2 | Suítes de fileset/template e fixtures |
| Fase 2 | Flags e pós-processamento de log removidos | US2 | P2 | Phase 4 | Phase 3 | Suítes de catálogo/pós-processador e fixtures |
| Fase 3 | Matriz de fixtures sem resíduos | US3 | P3 | Phase 5 | Phase 4 | `FixturesMatrixTest` |
| Fase 4 | README técnico reconciliado | US4 | P4 | Phase 6 | Phase 4 | `ReadmeConsistencyTest` |
| Fase 5 | Roadmap e log futuro | US5 | P5 | Phase 7 | Phase 4 | Build completo e verificação da constitution |

**Pré-requisitos**: Phase 1: Setup; Phase 2: Foundational; Phase 8: Polish.

**Dependências**: Setup → Foundational → US1 → US2 → (US3, US4, US5 em paralelo) → Polish.

## Como executar por fase da feature

Caminho canônico: `/speckit-gen-implement` (pergunta por fase). Fallback manual:

- Fase 1: `/speckit.implement` Implemente somente a Phase 3: User Story 1 - Fase 1 — Artefatos Logback/ELK fora da árvore gerada. Não execute as demais.
- Fase 2: `/speckit.implement` Implemente somente a Phase 4: User Story 2 - Fase 2 — Flags e pós-processamento de log removidos. Requer Fase 1. Não execute as demais.
- Fase 3: `/speckit.implement` Implemente somente a Phase 5: User Story 3 - Fase 3 — Matriz de fixtures sem resíduos. Requer Fase 2. Não execute as demais.
- Fase 4: `/speckit.implement` Implemente somente a Phase 6: User Story 4 - Fase 4 — README técnico reconciliado. Requer Fase 2. Não execute as demais.
- Fase 5: `/speckit.implement` Implemente somente a Phase 7: User Story 5 - Fase 5 — Roadmap e log futuro. Requer Fase 2. Não execute as demais.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: pode rodar em paralelo (arquivos diferentes, sem dependência de tarefa incompleta).
- **[Story]**: US1..US5 nas fases de user story; ausente em Setup, Foundational e Polish.
- Todo task inclui caminho exato de arquivo.

## Path Conventions

Projeto único: `src/` e `test resources` na raiz do repositório. O artefato usa:
`src/main/groovy/`, `src/main/resources/META-INF/`, `src/main/resources/archetype-resources/`, `src/main/resources/llm-maven-flags-inference/`, `src/test/archetype-post-generate/`, `src/test/groovy/`, `src/test/resources/projects/`.

---

## Phase 1: Setup

**Purpose**: confirmar a base e os comandos antes da remoção.

- [X] T001 Confirmar a branch `025-remover-mecanismo-logback-elk`, o worktree limpo e o baseline `mvn -B clean install "-Darchetype.test.skip=true"` em `pom.xml`; registrar 34 flags, 17 filesets, 61 fragmentos, 108 templates e 26 fixtures.
- [X] T002 [P] Rodar o baseline `mvn -B clean integration-test` a partir de `pom.xml`; confirmar 26 fixtures em `src/test/resources/projects/`.
- [X] T003 [P] Ler `specs/025-remover-mecanismo-logback-elk/quickstart.md` e registrar os comandos de verificação por fase.

**Checkpoint**: base conhecida e comandos confirmados.

---

## Phase 2: Foundational

**Purpose**: fixar o mapa de remoção e emendar a constitution antes de qualquer user story.

- [X] T004 Confirmar em `specs/025-remover-mecanismo-logback-elk/plan.md` as cinco flags, os 12 artefatos, os cinco variables, os dois snippets e os dois bodies a remover.
- [X] T005 [P] Confirmar em `specs/025-remover-mecanismo-logback-elk/contracts/catalog-contract.md` as contagens finais 29/15/52/96/24 e o contrato do módulo sem Logback/ELK.
- [X] T006 [P] Emendar `.specify/memory/constitution.md`: retirar Logback/ELK da stack, registrar o Sync Impact Report e avançar 1.1.0 → 1.2.0; confirmar `**Version**: 1.2.0`.

**Checkpoint**: mapa fechado e constitution em 1.2.0; as user stories podem começar.

---

## Phase 3: User Story 1 - Fase 1 — Artefatos Logback/ELK fora da árvore gerada (Priority: P1) 🎯 MVP

**Goal**: remover os artefatos físicos e o wiring de filesets/fixtures.

**Independent Test**: gerar um módulo sem Logback/ELK e confirmar 96 templates, 15 filesets e 24 fixtures; `ReadmeConsistencyTest` 2.2 verde.

### Tests for User Story 1

- [X] T007 [P] [US1] Atualizar `src/test/archetype-post-generate/FilesetConsistencyTest.groovy`: 17→15 filesets, 108→96 templates e o check `1.3.1` de que a árvore não contém `logback*`, `logstash*` ou `ELK/`.
- [X] T008 [P] [US1] Atualizar 17→15 em `src/test/archetype-post-generate/CatalogSyncContractTest.groovy`, `src/test/archetype-post-generate/DestinationContractTest.groovy` e `src/test/archetype-post-generate/FileRenameContractTest.groovy`.
- [X] T009 [P] [US1] Remover as cinco expectativas de `logback-spring.xml` em `src/test/archetype-post-generate/TemplateGuardSemanticsTest.groovy`.
- [X] T010 [P] [US1] Atualizar 26→24 em `src/test/archetype-post-generate/EntityContractLombokParityTest.groovy`.
- [X] T011 [P] [US1] Remover as asserções de `ELK`, `logback-spring-config` e `logback-spring.xml` de `src/test/resources/projects/minimal/verify.groovy`, `src/test/resources/projects/defaults-only/verify.groovy` e `src/test/resources/projects/basic/verify.groovy`.
- [X] T012 [P] [US1] Remover `"logback"` de `CLUSTERS` em `src/test/archetype-post-generate/FixturesMatrixTest.groovy` e a seção `### logback` de `src/test/resources/projects/README.md`.
- [X] T013 [P] [US1] Apagar `src/test/resources/projects/logback-console-granular/` e `src/test/resources/projects/logback-no-elk/`.

### Implementation for User Story 1

- [X] T014 [P] [US1] Apagar `src/main/resources/archetype-resources/src/main/resources/logback-spring.xml` e `src/main/resources/archetype-resources/src/test/resources/logback-test.xml`.
- [X] T015 [P] [US1] Apagar os sete XML de `src/main/resources/archetype-resources/src/main/resources/logback-spring-config/` (`appender-console-granular.xml`, `appender-console-layouts-granular.xml`, `appender-console-tabular.xml`, `appender-rolfile-file.xml`, `appender-smtp-email.xml`, `appender-tcp-elk-logstash.xml`, `logback-imports.xml`).
- [X] T016 [P] [US1] Apagar `src/main/resources/archetype-resources/ELK/logstash_config/logstash.yml`, `src/main/resources/archetype-resources/ELK/logstash_config/pipeline/logstash.conf` e `src/main/resources/archetype-resources/docker/elk-compose.yml`.
- [X] T017 [P] [US1] Remover `COPY ELK ./ELK/` de `src/main/resources/archetype-resources/docker/api_Dockerfile`.
- [X] T018 [P] [US1] Remover `api-elk-net` e o include `elk-compose.yml` de `src/main/resources/archetype-resources/docker/docker-compose.yml`, `src/main/resources/archetype-resources/docker/api-compose.yml` e `src/main/resources/archetype-resources/docker/nginx-compose.yml`.
- [X] T019 [US1] Apagar `src/main/resources/META-INF/maven/archetype_metadata_filesets/fileset-01-enable_api_cpanel_elk_log_system.xml` e `fileset-07-enable_logback_support.xml`; remover os includes de Logback de `fileset-11-base-src-main-resources-application.xml` e `fileset-16-enable_folder_src_test_java-src-test-resources.xml`; renumerar os 15 filesets (`02→01` até `17→15`) e atualizar `src/main/resources/META-INF/maven/archetype-metadata.xml`.
- [X] T020 [P] [US1] Atualizar `README.md:233` de 17 para 15 arquivos de filesets e confirmar `ReadmeConsistencyTest` 2.2 em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy`.
- [X] T021 [P] [US1] Remover `Log Management: ELK`, `Kibana` e a seção Advanced Logging de `src/main/resources/archetype-resources/README.md`.
- [X] T022 [US1] Rodar `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B clean integration-test`; confirmar 96 templates, 15 filesets, 24 fixtures, `ReadmeConsistencyTest` 2.2 e o logging padrão do Spring Boot no módulo gerado.

**Checkpoint**: a árvore gerada não contém Logback/ELK; a Fase 1 está pronta.

---

## Phase 4: User Story 2 - Fase 2 — Flags e pós-processamento de log removidos (Priority: P2)

**Goal**: remover as cinco flags, os fragmentos e o código de poda.

**Independent Test**: catálogo com 29 flags/29 propriedades, pós-processador com 52 fragmentos, pom sem dependências Logback.

### Tests for User Story 2

- [X] T023 [P] [US2] Atualizar mensagem e comparação 34→29 em `src/test/archetype-post-generate/MetadataContractTest.groovy`.
- [X] T024 [P] [US2] Atualizar 34→29 em `src/test/archetype-post-generate/BuildArtifactsTest.groovy`.
- [X] T025 [P] [US2] Atualizar 34→29 em `src/test/archetype-post-generate/CatalogFragmentContractTest.groovy`.
- [X] T026 [P] [US2] Atualizar 34→29 em `src/test/archetype-post-generate/CatalogSyncContractTest.groovy`.
- [X] T027 [P] [US2] Atualizar 34→29 em `src/test/archetype-post-generate/DestinationContractTest.groovy`.
- [X] T028 [P] [US2] Atualizar 34→29 em `src/test/archetype-post-generate/FileRenameContractTest.groovy`.
- [X] T029 [P] [US2] Atualizar 19→17 e remover os artefatos Logback/ELK de `src/test/archetype-post-generate/SnippetAbsentPropertyTest.groovy`.
- [X] T030 [P] [US2] Remover as cinco flags de `baseFlags` em `src/test/archetype-post-generate/PostProcessorPipelineTest.groovy`.
- [X] T031 [P] [US2] Remover as cinco flags da allowlist em `src/test/archetype-post-generate/ProcedureContractTest.groovy`.
- [X] T032 [P] [US2] Remover a expectativa de `logstash-logback-encoder` em `src/test/archetype-post-generate/TemplateGuardSemanticsTest.groovy`.

### Implementation for User Story 2

- [X] T033 [P] [US2] Apagar `src/main/resources/META-INF/maven/archetype_metadata_required_properties/property-11-enable_api_cpanel_elk_log_system.xml`, `property-28-enable_logback_support.xml`, `property-29-logback_console_type.xml`, `property-30-enable_logback_appender_smtp.xml` e `property-31-enable_logback_appender_file.xml`; remover ENTITYs e refs de `src/main/resources/META-INF/maven/archetype-metadata.xml`.
- [X] T034 [P] [US2] Apagar `src/main/resources/META-INF/archetype_post_generate_variables/variables-11-enable_api_cpanel_elk_log_system.groovy`, `variables-28-enable_logback_support.groovy`, `variables-29-logback_console_type.groovy`, `variables-30-enable_logback_appender_smtp.groovy` e `variables-31-enable_logback_appender_file.groovy`.
- [X] T035 [P] [US2] Apagar `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-13-enable_api_cpanel_elk_log_system.groovy`, `snippet-17-enable_logback_support.groovy`, `src/test/archetype-post-generate/SnippetCpanelTest.groovy` e `src/test/archetype-post-generate/SnippetLogbackTest.groovy`; remover as linhas do runner em `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- [X] T036 [P] [US2] Apagar `src/main/resources/META-INF/archetype_post_generate_body/body-08-path-logback-variables.groovy` e `body-15-elk-functions.groovy`; remover `rootELKFolder` de `body-05-path-root-variables.groovy`.
- [X] T037 [US2] Remover body-08/body-15 de `SECTIONS` em `src/main/groovy/ArchetypePostGenerateComposer.groovy`; ajustar `src/test/archetype-post-generate/PostProcessorHarness.groovy`, `ComposerTest.groovy`, `BodyVariablesTest.groovy` e `BodyFunctionsTest.groovy`.
- [X] T038 [P] [US2] Remover o bloco `logstash-logback-encoder`/`janino` de `src/main/resources/archetype-resources/pom.xml`.
- [X] T039 [US2] Remover as cinco flags do cabeçalho de `src/test/resources/projects/full/archetype.properties`.
- [X] T040 [P] [US2] Atualizar as contagens 34→29, 61→52, 14→12, 24→19 e 19→17 em `README.md` (linhas 1125, 1364, 1369 e 1376).
- [X] T041 [US2] Rodar `mvn -B clean install "-Darchetype.test.skip=true"`; confirmar 29 flags, 29 propriedades, 52 fragmentos e 17 snippets.

**Checkpoint**: catálogo e pós-processador sem Logback/ELK; a Fase 2 está pronta.

---

## Phase 5: User Story 3 - Fase 3 — Matriz de fixtures sem resíduos (Priority: P3)

**Goal**: remover as cinco flags inertes das fixtures restantes.

**Independent Test**: busca vazia por `logback|elk|ELK` nos `archetype.properties` e no índice; `FixturesMatrixTest` verde.

- [X] T042 [P] [US3] Remover as cinco linhas de flags de `src/test/resources/projects/basic/archetype.properties`, `binding-tests-default-only/archetype.properties`, `binding-tests-list-only/archetype.properties`, `binding-tests-map-only/archetype.properties`, `config-yml/archetype.properties` e `custom-attributes/archetype.properties`.
- [X] T043 [P] [US3] Remover as cinco linhas de flags de `src/test/resources/projects/custom-enums-from-payload/archetype.properties`, `custom-nested-edge-cases/archetype.properties`, `custom-nested-objects/archetype.properties`, `entity-contract/archetype.properties`, `external-binding-default-only/archetype.properties` e `external-binding-list-only/archetype.properties`.
- [X] T044 [P] [US3] Remover as cinco linhas de flags de `src/test/resources/projects/external-binding-map-only/archetype.properties`, `external-binding-mutable-only/archetype.properties`, `external-binding-validated-only/archetype.properties`, `full/archetype.properties`, `id-normalization/archetype.properties`, `java21/archetype.properties` e `minimal/archetype.properties`.
- [X] T045 [P] [US3] Remover as cinco flags da linha de `full/` em `src/test/resources/projects/README.md`.
- [X] T046 [US3] Rodar `mvn -B clean install "-Darchetype.test.skip=true"` e buscar `logback|elk|ELK` em `src/test/resources/projects`; confirmar `FixturesMatrixTest` verde e 24 fixtures.

**Checkpoint**: matriz de fixtures limpa.

---

## Phase 6: User Story 4 - Fase 4 — README técnico reconciliado (Priority: P4)

**Goal**: alinhar contagens, exemplos e seções técnicas do README.

**Independent Test**: faixa técnica sem Logback/ELK; `ReadmeConsistencyTest` verde.

- [X] T047 [US4] Atualizar `README.md` com 29 flags, 15 filesets, 44 entidades, 12 bodies, 19 variables, 17 snippets, 52 fragmentos e `**96 templates**`; corrigir as lacunas do catálogo e trocar os exemplos Logback/ELK por Docker/binding.
- [X] T048 [US4] Remover as flags Logback/ELK de `README.md` na tabela de camadas, na seção 8 de observabilidade e no grafo de dependências; remover o bullet de Logback da testabilidade.
- [X] T049 [US4] Rodar `ReadmeConsistencyTest` e a busca de `enable_logback|logback_console|Logback|logstash|Kibana|Elasticsearch` na faixa técnica de `README.md`; confirmar zero ocorrências e o check 2.6 (`**96 templates**`).

**Checkpoint**: README técnico coerente com o catálogo.

---

## Phase 7: User Story 5 - Fase 5 — Roadmap e log futuro (Priority: P5)

**Goal**: registrar o log apenas como futuro e confirmar a constitution já emendada.

**Independent Test**: sem `[x] Log`, `Fluxo do ELK` ou `log-scale`; constitution em 1.2.0.

- [X] T050 [P] [US5] Remover o bloco `- [x] Log` de `README.md`; substituir o bloco `11. Log` por `11. Log (futuro - não implementado)`; apagar `assets/log-scale.png`.
- [X] T051 [US5] Rodar a busca por `\[x\] Log|log-scale|Fluxo do ELK` em `README.md`; confirmar a constitution em 1.2.0 (emenda do Foundational) e rodar `mvn -B clean install`.

**Checkpoint**: log apenas como futuro; constitution em 1.2.0.

---

## Phase 8: Polish & Cross-Cutting Concerns

**Purpose**: validar a entrega completa.

- [X] T052 Rodar `mvn -B clean install` a partir de `pom.xml`; confirmar build, suítes unitárias e instalação verdes.
- [X] T053 Rodar `mvn -B clean integration-test`; confirmar as 24 fixtures verdes.
- [X] T054 Rodar `mvn -B test "-Deda.verify.installed.jar=true"`; confirmar o artefato instalado sem Logback/ELK.
- [X] T055 Executar a validação de `specs/025-remover-mecanismo-logback-elk/quickstart.md`; confirmar o Foundational e os cenários das cinco fases.
- [X] T056 Confirmar as contagens finais 29/15/52/96/24 em `specs/025-remover-mecanismo-logback-elk/contracts/catalog-contract.md` e a ausência de Logback/ELK na árvore gerada.
- [X] T057 [P] Executar o cenário “flag removida” de `quickstart.md`: gerar `removed-flag-check` com `-Denable_logback_support=true` e `-Denable_api_cpanel_elk_log_system=true`; confirmar exit 0 e ausência de Logback/ELK.
- [X] T058 Confirmar que a entrega não tocou `graphify-out/`, specs/assessments/bugs históricos, scripts SQL de demonstração e segredos Docker não-ELK: revisar `git diff --name-only` e buscar `logback|elk|ELK` fora dos caminhos da feature.

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: sem dependência.
- **Foundational (Phase 2)**: depende de Setup; emenda a constitution (T006) e bloqueia as user stories.
- **US1 (Phase 3)**: depende de Foundational.
- **US2 (Phase 4)**: depende de US1.
- **US3, US4, US5 (Phases 5–7)**: dependem de US2; podem rodar em paralelo.
- **Polish (Phase 8)**: depende de todas as user stories.

### User Story Dependencies

- **US1 (P1)**: sem dependência de outra story.
- **US2 (P2)**: depende de US1.
- **US3 (P3)**: depende de US2.
- **US4 (P4)**: depende de US2.
- **US5 (P5)**: depende de US2.

### Within Each User Story

- Testes/ajustes de suíte antes das remoções.
- Remoções de arquivos antes de atualizar o compositor/harness.
- Verificação da fase ao final.
- US1 e US2 são blocos atômicos: a suíte completa roda no checkpoint, não entre tarefas.

### Parallel Opportunities

- Foundational: T006 (constitution) em paralelo com T004–T005; a emenda precede as user stories.
- US1: T007–T013 (testes/fixtures) em paralelo; T014–T018 (artefatos/Docker) em paralelo; T020–T021 (docs) em paralelo; T019 depois das deleções; T022 ao final.
- US2: T023–T032 (testes) em paralelo; T033–T036, T038–T040 em paralelo; T037 depois de T036; T041 ao final.
- US3: T042–T045 em paralelo; T046 ao final.
- US4: T047 e T048 no mesmo arquivo; sequenciais; T049 ao final.
- US5: T050; T051 ao final.

## Parallel Example: User Story 1

```bash
# Testes/fixtures
Task: "T007 FilesetConsistencyTest 17→15 e 108→96"
Task: "T008 CatalogSync/Destination/FileRename 17→15"
Task: "T009 TemplateGuardSemanticsTest sem logback-spring"
Task: "T010 EntityContractLombokParityTest 26→24"
Task: "T011 verify de minimal/defaults-only/basic"
Task: "T012 FixturesMatrixTest e índice sem logback"
Task: "T013 apagar as duas fixtures"

# Artefatos e Docker
Task: "T014 apagar logback-spring.xml e logback-test.xml"
Task: "T015 apagar os sete XML de logback-spring-config"
Task: "T016 apagar ELK e elk-compose"
Task: "T017 remover COPY ELK do Dockerfile"
Task: "T018 remover api-elk-net dos composes"
```

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Concluir Phase 1 Setup.
2. Concluir Phase 2 Foundational.
3. Concluir Phase 3 (US1).
4. **PARAR e VALIDAR**: 96 templates, 15 filesets, 24 fixtures e `ReadmeConsistencyTest` 2.2.
5. Demonstrar o módulo sem Logback/ELK.

### Incremental Delivery

1. US1 remove os artefatos físicos.
2. US2 remove flags e pós-processamento.
3. US3, US4 e US5 reconciliam fixtures, README e constitution.
4. Polish fecha o build e a checagem do JAR instalado.

## Notes

- `[P]` = arquivos diferentes e sem dependência de tarefa incompleta.
- `[USn]` = vínculo com a user story; ausente em Setup, Foundational e Polish.
- Cada fase termina com checkpoint verificável.
- Não criar tarefas fora do escopo; não usar `tasks.md` anterior.
- Commitar após cada tarefa ou grupo lógico.

## Phase 9: Convergence

- [X] T059 Revisar `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/config/safe_routes/AdminRoutes.java` e remover a constante `ADMIN_KIBANA` (rota `/admin_kibana`), sem referências no código, ou registrar a justificativa da permanência, para o módulo gerado não carregar resíduo de ELK per SC-001 (partial)
- [X] T060 Atualizar o comentário de `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-14-enable_docker_support.groovy:11`, que cita o já removido `elk-compose.yml`, per FR-006 (partial)
- [X] T061 Atualizar os comentários de `src/test/archetype-post-generate/TemplateResourceContractTest.groovy:8-10`, que descrevem templates Logback inexistentes, per FR-008 (partial)
