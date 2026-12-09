# Tasks: RemoÃ§Ã£o do Mecanismo de AutenticaÃ§Ã£o JWT do Archetype

**Input**: Design documents from `/specs/024-remover-mecanismo-autenticacao-jwt/`

**Prerequisites**: `plan.md`, `spec.md`, `research.md`, `data-model.md`, `contracts/`, `quickstart.md`, `.specify/memory/constitution.md`

**Tests**: atualizaÃ§Ã£o de suÃ­tes existentes na Fase 6; nenhum teste novo.

**Organization**: tarefas agrupadas por fase de user story; cada fase tem critÃ©rio de verificaÃ§Ã£o prÃ³prio.

## Mapa de fases

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Retirar o JWT do mÃ³dulo gerado | US1 | P1 | Phase 3 | â€” | Sem testes novos; inspeÃ§Ã£o da Ã¡rvore gerada |
| Fase 2 | Retirar o JWT do catÃ¡logo e do empacotamento | US2 | P2 | Phase 4 | â€” | Sem testes novos; contagem do catÃ¡logo |
| Fase 3 | Retirar o JWT do pÃ³s-processador | US3 | P3 | Phase 5 | â€” | Sem testes novos; inspeÃ§Ã£o do script composto |
| Fase 4 | Retirar o JWT das guardas e fixtures | US4 | P4 | Phase 6 | Fase 1, Fase 2, Fase 3 | Atualizar suÃ­tes existentes; 45 suÃ­tes e 26 fixtures |
| Fase 5 | Atualizar documentaÃ§Ã£o e procedimento | US5 | P5 | Phase 7 | Fase 1, Fase 2, Fase 3, Fase 4 | Sem testes novos; inspeÃ§Ã£o da documentaÃ§Ã£o; as duas suÃ­tes na Fase 6 |
| Fase 6 | Provar a ausÃªncia e a saÃºde do build | US6 | P6 | Phase 8 | Fase 1, Fase 2, Fase 3, Fase 4, Fase 5 | Sem testes novos; executar a bateria de quatro comandos |

Tests: Fase 1â€“3 sem testes novos; Fase 4 atualiza suÃ­tes existentes; Fase 5 sem testes novos (inspeÃ§Ã£o); Fase 6 executa as duas suÃ­tes e a bateria.

## Como executar por fase da feature

- Fase 1:
  `/speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 â€” Retirar o JWT do mÃ³dulo gerado (Priority: P1). NÃ£o execute as demais.`
- Fase 2:
  `/speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 â€” Retirar o JWT do catÃ¡logo e do empacotamento (Priority: P2). NÃ£o execute as demais.`
- Fase 3:
  `/speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 â€” Retirar o JWT do pÃ³s-processador (Priority: P3). NÃ£o execute as demais.`
- Fase 4:
  `/speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 â€” Retirar o JWT das guardas e fixtures (Priority: P4). Requer Fase 1, Fase 2, Fase 3. NÃ£o execute as demais.`
- Fase 5:
  `/speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 â€” Atualizar documentaÃ§Ã£o e procedimento (Priority: P5). Requer Fase 1, Fase 2, Fase 3, Fase 4. NÃ£o execute as demais.`
- Fase 6:
  `/speckit.implement Implemente somente a Phase 8: User Story 6 - Fase 6 â€” Provar a ausÃªncia e a saÃºde do build (Priority: P6). Requer Fase 1, Fase 2, Fase 3, Fase 4, Fase 5. NÃ£o execute as demais.`

## Formato: `[ID] [P?] [Story] DescriÃ§Ã£o`

- **[P]**: pode rodar em paralelo (arquivos diferentes, sem dependÃªncia pendente).
- **[Story]**: US1..US6 nas fases de user story.
- **[ID]**: T001..T055 em ordem de execuÃ§Ã£o.
- Toda tarefa tem caminho exato de arquivo.

## ConvenÃ§Ãµes de caminho

- Projeto Ãºnico: `src/` na raiz.
- CatÃ¡logo: `src/main/resources/META-INF/maven/`.
- PÃ³s-processador: `src/main/resources/META-INF/archetype_post_generate_*/`.
- Templates: `src/main/resources/archetype-resources/`.
- Procedimento: `src/main/resources/llm-maven-flags-inference/`.
- Testes: `src/test/archetype-post-generate/`, `src/test/groovy/`, `src/test/resources/projects/`.

---

## Phase 1: Setup

**Purpose**: confirmar a linha de base e os contratos antes de remover.

- [X] T001 Confirmar a linha de base de `mvn -B clean test` e registrar 46 suÃ­tes/26 fixtures a partir de `src/test/groovy/run-archetype-post-generate-tests.groovy` e `src/test/resources/projects/`
- [X] T002 [P] Conferir o contrato de remoÃ§Ã£o em `specs/024-remover-mecanismo-autenticacao-jwt/contracts/removal-contract.md` e os nÃºmeros em `specs/024-remover-mecanismo-autenticacao-jwt/data-model.md`
- [X] T003 [P] Conferir `AdminCredentials`/`admin_credentials.*` e o fora de escopo em `specs/024-remover-mecanismo-autenticacao-jwt/spec.md` e `specs/024-remover-mecanismo-autenticacao-jwt/plan.md`

**Checkpoint**: linha de base e contratos confirmados.

---

## Phase 2: Foundational

**Purpose**: confirmar a ordem de build e o runner que bloqueiam as fases de user story.

- [X] T004 [P] Confirmar a ordem `process-resources` â†’ `test` â†’ `integration-test` â†’ `install` em `pom.xml` e `.github/workflows/ci.yml`
- [X] T005 [P] Confirmar o runner e a matriz de fixtures em `src/test/groovy/run-archetype-post-generate-tests.groovy` e `src/test/resources/projects/`
- [X] T006 [P] Confirmar os quatro comandos de aceite em `README.md` e `.github/workflows/ci.yml`

**Checkpoint**: fundaÃ§Ã£o pronta; as fases de user story podem comeÃ§ar.

---

## Phase 3: User Story 1 - Fase 1 â€” Retirar o JWT do mÃ³dulo gerado (Priority: P1) ðŸŽ¯ MVP

**Goal**: o mÃ³dulo gerado deixa de nascer com autenticaÃ§Ã£o JWT.

**Independent Test**: gerar o mÃ³dulo com a fixture `full` sem JWT e inspecionar a Ã¡rvore; nenhum artefato de JWT deve existir e `AdminCredentials` deve permanecer.

### Implementation for User Story 1

- [X] T007 [P] [US1] Remover o pacote `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/config/authentication/` com as 7 classes (`SecurityConfig`, `JwtService`, `AuthenticationController`, `AuthenticationService`, `UserDetailsService`, `UserDetails`, `AuthenticationRepository`)
- [X] T008 [P] [US1] Remover `src/main/resources/archetype-resources/src/main/resources/security/appJwt.key` e `src/main/resources/archetype-resources/src/main/resources/security/appJwt.pub`
- [X] T009 [P] [US1] Remover `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/config/properties/credentials/AuthenticationCredentials.java` e manter `AdminCredentials.java` no mesmo diretÃ³rio
- [X] T010 [P] [US1] Remover `src/main/resources/archetype-resources/src/main/resources/protected_properties/application_keys.properties`, `application_keys.yml`, `authentication_credentials.properties` e `authentication_credentials.yml`; manter `admin_credentials.properties` e `admin_credentials.yml`
- [X] T011 [P] [US1] Remover os blocos JWT de `src/main/resources/archetype-resources/src/main/resources/application.properties` e `application.yml`
- [X] T012 [P] [US1] Remover os blocos JWT de `src/main/resources/archetype-resources/src/test/resources/application.properties` e `application.yml`
- [X] T013 [P] [US1] Remover as dependÃªncias de seguranÃ§a de `src/main/resources/archetype-resources/pom.xml`
- [X] T014 [P] [US1] Ajustar `src/test/resources/projects/full/archetype.properties` e `src/test/resources/projects/full/verify.groovy` para o cenÃ¡rio sem JWT
- [X] T015 [US1] Verificar a Ã¡rvore gerada pelo CenÃ¡rio 2 de `specs/024-remover-mecanismo-autenticacao-jwt/quickstart.md`; nÃ£o deve haver pasta de autenticaÃ§Ã£o, chaves, configuraÃ§Ã£o ou dependÃªncias de JWT

**Checkpoint**: User Story 1 (MVP) demonstrÃ¡vel sem JWT.

---

## Phase 4: User Story 2 - Fase 2 â€” Retirar o JWT do catÃ¡logo e do empacotamento (Priority: P2)

**Goal**: o catÃ¡logo e o artefato empacotado deixam de anunciar a flag e o fileset de JWT.

**Independent Test**: inspecionar o catÃ¡logo gerado; 34 flags, 17 filesets, nenhuma entidade de JWT.

### Implementation for User Story 2

- [X] T016 [P] [US2] Remover `src/main/resources/META-INF/maven/archetype_metadata_required_properties/property-03-enable_jwt_authentication.xml`
- [X] T017 [P] [US2] Remover `src/main/resources/META-INF/maven/archetype_metadata_filesets/fileset-15-enable_jwt_authentication.xml`
- [X] T018 [P] [US2] Renomear `fileset-16-enable_folder_src_test_java-src-test-java.xml` para `fileset-15-...`, `fileset-17-...-src-test-resources.xml` para `fileset-16-...` e `fileset-18-...-properties.xml` para `fileset-17-...` em `src/main/resources/META-INF/maven/archetype_metadata_filesets/`; atualizar os comentÃ¡rios internos
- [X] T019 [US2] Atualizar `src/main/resources/META-INF/maven/archetype-metadata.xml` para remover as entidades e referÃªncias de `property-03` e `fileset-15` e refletir a renumeraÃ§Ã£o
- [X] T020 [US2] Verificar `src/main/resources/META-INF/maven/archetype-metadata.xml` e `src/main/resources/META-INF/maven/archetype_metadata_filesets/`: 34 flags, 17 filesets contÃ­guos, nenhuma entidade de JWT e nenhum include morto

**Checkpoint**: catÃ¡logo e pacote sem JWT.

---

## Phase 5: User Story 3 - Fase 3 â€” Retirar o JWT do pÃ³s-processador (Priority: P3)

**Goal**: o script composto deixa de conter os fragmentos de JWT.

**Independent Test**: inspecionar o script composto; 61 fragmentos, nenhum marcador de JWT.

### Implementation for User Story 3

- [X] T021 [P] [US3] Remover `src/main/resources/META-INF/archetype_post_generate_body/body-09-path-security-variables.groovy`
- [X] T022 [P] [US3] Remover `src/main/resources/META-INF/archetype_post_generate_variables/variables-03-enable_jwt_authentication.groovy`
- [X] T023 [P] [US3] Remover `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-01-enable_jwt_authentication.groovy`
- [X] T024 [P] [US3] Remover `body-09-path-security-variables.groovy` da lista `SECTIONS` em `src/main/groovy/ArchetypePostGenerateComposer.groovy`
- [X] T025 [P] [US3] Remover `body-09-path-security-variables.groovy` da lista `BODY_FILES` em `src/test/archetype-post-generate/PostProcessorHarness.groovy`
- [X] T026 [US3] Verificar o script composto em `target/classes/META-INF/archetype-post-generate.groovy`: 61 marcadores e nenhum marcador de JWT

**Checkpoint**: pÃ³s-processador sem JWT.

---

## Phase 6: User Story 4 - Fase 4 â€” Retirar o JWT das guardas e fixtures (Priority: P4)

**Goal**: a malha de testes e as fixtures deixam de exigir JWT.

**Independent Test**: a malha tem 45 suÃ­tes, a suÃ­te de JWT nÃ£o existe, a matriz tem 26 fixtures e `full` estÃ¡ sem JWT.

### Tests for User Story 4 (atualizaÃ§Ã£o de suÃ­tes existentes)

- [X] T027 [US4] Remover `src/test/archetype-post-generate/SnippetAuthenticationTest.groovy`
- [X] T028 [US4] Remover a entrada `src/test/archetype-post-generate/SnippetAuthenticationTest.groovy` de `src/test/groovy/run-archetype-post-generate-tests.groovy`
- [X] T029 [P] [US4] Atualizar `src/test/archetype-post-generate/BodyVariablesTest.groovy`: remover `body-09` da lista de arquivos, remover `filePathAppKey`, `filePathAppPub` e `folderJwtPath` dos nomes e remover as checagens 1.9â€“1.11
- [X] T030 [P] [US4] Atualizar `src/test/archetype-post-generate/ComposerTest.groovy`: remover os marcadores `BODY-09`, `VARIABLES-03` e `SNIPPET-01`
- [X] T031 [P] [US4] Atualizar `src/test/archetype-post-generate/PostProcessorPipelineTest.groovy`: remover `enable_jwt_authentication`, os seeds de autenticaÃ§Ã£o, a checagem 2.4 e trocar a Ã¢ncora `SNIPPET-01` por `SNIPPET-02-ENABLE_BINDING_EXTERNAL_PROPERTIES`
- [X] T032 [P] [US4] Atualizar `src/test/archetype-post-generate/SnippetAbsentPropertyTest.groovy`: 20â†’19 snippets e remover os trÃªs artefatos de autenticaÃ§Ã£o
- [X] T033 [P] [US4] Atualizar `src/test/archetype-post-generate/TemplateFlagConsistencyTest.groovy`: remover as seÃ§Ãµes 5 e 6 e a menÃ§Ã£o a JWT no cabeÃ§alho
- [X] T034 [P] [US4] Atualizar `src/test/archetype-post-generate/TemplateGuardSemanticsTest.groovy`: remover as trÃªs expectativas de JWT
- [X] T035 [P] [US4] Atualizar `src/test/archetype-post-generate/TemplateResourceContractTest.groovy`: remover 1.6/1.7, ajustar os flags do renderer e manter 1.8
- [X] T036 [P] [US4] Atualizar `src/test/archetype-post-generate/ConfigImportConsistencyTest.groovy`: remover 2.2/2.3 e ajustar o comentÃ¡rio para citar apenas `admin_credentials.yml`
- [X] T037 [P] [US4] Atualizar `src/test/archetype-post-generate/FilesetConsistencyTest.groovy`: 18â†’17, 122â†’108 e remover a seÃ§Ã£o 4 do fileset `security/`
- [X] T038 [P] [US4] Atualizar `src/test/archetype-post-generate/BuildArtifactsTest.groovy`: 35â†’34 properties e 35â†’34 defaults
- [X] T039 [P] [US4] Atualizar `src/test/archetype-post-generate/MetadataContractTest.groovy`: 35â†’34 flags e 35â†’34 fragmentos
- [X] T040 [P] [US4] Remover `enable_jwt_authentication=false` dos 20 fixtures em `src/test/resources/projects/` (todos exceto `full`, `defaults-only`, `scenario-a`, `scenario-b`, `scenario-c` e `scenario-d`), confirmar que `full` jÃ¡ foi ajustado na US1 e atualizar `src/test/resources/projects/README.md`
- [X] T041 [US4] Verificar em `src/test/groovy/run-archetype-post-generate-tests.groovy` e `src/test/resources/projects/`: 45 suÃ­tes, 26 fixtures, `full` sem JWT e contadores 34/17/61; validar `FixturesMatrixTest`

**Checkpoint**: malha e fixtures sem JWT.

---

## Phase 7: User Story 5 - Fase 5 â€” Atualizar documentaÃ§Ã£o e procedimento (Priority: P5)

**Goal**: o README e o exemplo do procedimento nÃ£o descrevem mais o mecanismo JWT.

**Independent Test**: `ReadmeConsistencyTest` e `ProcedureContractTest` passam; a busca por JWT no escopo atual fica vazia.

### Implementation for User Story 5

- [X] T042 [P] [US5] Atualizar `README.md`: 34 flags, 17 filesets, 61 fragmentos, remover as menÃ§Ãµes ao mecanismo atual e manter roadmap/histÃ³rico
- [X] T043 [P] [US5] Atualizar `src/main/resources/llm-maven-flags-inference/04-templates-de-contrato/02-contrato-plano.json`: trocar a flag JWT por uma flag existente na descriÃ§Ã£o e no exemplo
- [X] T044 [US5] Inspecionar `README.md` e `src/main/resources/llm-maven-flags-inference/04-templates-de-contrato/02-contrato-plano.json`; as duas suÃ­tes de documentaÃ§Ã£o sÃ£o executadas na Fase 8 (T046)
- [X] T045 [US5] Verificar `src/main/resources/llm-maven-flags-inference/` e `src/main/resources/llm-maven-flags-inference/04-templates-de-contrato/02-contrato-plano.json`: 29 arquivos, exemplo sem JWT e busca atual sem referÃªncia operacional

**Checkpoint**: documentaÃ§Ã£o e procedimento alinhados.

---

## Phase 8: User Story 6 - Fase 6 â€” Provar a ausÃªncia e a saÃºde do build (Priority: P6)

**Goal**: comprovar que o artefato e o mÃ³dulo nÃ£o tÃªm JWT e que o build permanece saudÃ¡vel.

**Independent Test**: os quatro comandos passam, a busca por JWT fica vazia e os contadores conferem.

### Implementation for User Story 6

- [X] T046 [US6] Executar `mvn -B clean test` e confirmar 45 suÃ­tes em `src/test/groovy/run-archetype-post-generate-tests.groovy`
- [X] T047 [US6] Executar `mvn -B clean install "-Darchetype.test.skip=true"` usando `pom.xml`
- [X] T048 [US6] Executar `mvn -B clean integration-test` e confirmar 26 fixtures em `src/test/resources/projects/`
- [X] T049 [US6] Executar `mvn -B test "-Deda.verify.installed.jar=true"` usando `pom.xml`
- [X] T050 [US6] Executar a busca por termos de JWT em `src/`, `README.md` e `src/main/resources/llm-maven-flags-inference/` e conferir 34/17/61/108/45
- [X] T051 [US6] Executar os CenÃ¡rios 1â€“7 de `specs/024-remover-mecanismo-autenticacao-jwt/quickstart.md` e confirmar os resultados

**Checkpoint**: prova final concluÃ­da.

---

## Phase 9: Polish & Cross-Cutting Concerns

**Purpose**: revisar o resultado e evitar drift fora do escopo.

- [X] T052 [P] Conferir os contadores finais contra `specs/024-remover-mecanismo-autenticacao-jwt/contracts/removal-contract.md` e `data-model.md`
- [X] T053 [P] Confirmar que `src/main/resources/archetype-resources/src/main/resources/db_scripts/`, `docker/api-compose.yml`, `graphify-out/` e specs histÃ³ricas (exceto `specs/024-remover-mecanismo-autenticacao-jwt/`) nÃ£o foram alterados fora do escopo; `README.md` e `specs/024-remover-mecanismo-autenticacao-jwt/` sÃ£o alteraÃ§Ãµes intencionais
- [X] T054 [P] Revisar `README.md` e `src/main/resources/llm-maven-flags-inference/` para garantir que nÃ£o restou referÃªncia operacional a JWT
- [X] T055 [P] Confirmar a constitution 1.1.0 e o registro da emenda em `.specify/memory/constitution.md` e `specs/024-remover-mecanismo-autenticacao-jwt/plan.md`; verificar que JWT nÃ£o estÃ¡ na stack

---

## DependÃªncias & Ordem de ExecuÃ§Ã£o

### Phase Dependencies

- **Setup (Phase 1)**: sem dependÃªncia.
- **Foundational (Phase 2)**: depende de Setup; bloqueia todas as fases de user story.
- **User Stories (Phase 3â€“8)**: dependem de Foundational; US1, US2 e US3 podem rodar em paralelo; US4 depende de US1/US2/US3; US5 depende de US1â€“US4; US6 depende de US1â€“US5.
- **Polish (Phase 9)**: depende de todas as fases de feature.

### User Story Dependencies

- **US1 (P1)**: pode comeÃ§ar apÃ³s Foundational; sem dependÃªncia de outra story.
- **US2 (P2)**: pode comeÃ§ar apÃ³s Foundational; sem dependÃªncia de outra story.
- **US3 (P3)**: pode comeÃ§ar apÃ³s Foundational; sem dependÃªncia de outra story.
- **US4 (P4)**: depende de US1, US2 e US3.
- **US5 (P5)**: depende de US1, US2, US3 e US4.
- **US6 (P6)**: depende de US1, US2, US3, US4 e US5.

### Within Each User Story

- RemoÃ§Ã£o antes da verificaÃ§Ã£o.
- ConfiguraÃ§Ã£o antes do fixture.
- SuÃ­tes antes da verificaÃ§Ã£o final.
- DocumentaÃ§Ã£o antes da prova final.

### Parallel Opportunities

- T002/T003; T004/T005/T006.
- T007â€“T014 (US1) podem rodar em paralelo, exceto T015.
- T016/T017/T018 podem rodar em paralelo; T019 depende delas.
- T021â€“T025 podem rodar em paralelo; T026 depende delas.
- T029â€“T040 podem rodar em paralelo; T041 depende delas.
- T042/T043 podem rodar em paralelo; T044/T045 dependem delas.
- T052/T053/T054/T055 podem rodar em paralelo.

---

## Parallel Example: User Story 1

```bash
# RemoÃ§Ãµes independentes da US1:
Task: "Remover o pacote config/authentication/ em src/main/resources/archetype-resources/src/main/java/__entity_package_name__/"
Task: "Remover appJwt.key e appJwt.pub em src/main/resources/archetype-resources/src/main/resources/security/"
Task: "Remover AuthenticationCredentials.java em src/main/resources/archetype-resources/src/main/java/__entity_package_name__/config/properties/credentials/"
Task: "Remover application_keys.* e authentication_credentials.* em protected_properties/"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup.
2. Complete Phase 2: Foundational.
3. Complete Phase 3: US1.
4. **STOP and VALIDATE**: inspecionar a Ã¡rvore gerada sem JWT.
5. As fases seguintes continuam a remoÃ§Ã£o.

### Incremental Delivery

1. US1 entrega o mÃ³dulo sem JWT.
2. US2 remove o catÃ¡logo e o fileset.
3. US3 remove o pÃ³s-processador.
4. US4 ajusta guardas e fixtures.
5. US5 atualiza documentaÃ§Ã£o e procedimento.
6. US6 prova a ausÃªncia e a saÃºde do build.

### Nota sobre as fases

- A Fase 1 Ã© o MVP.
- As seis fases sÃ£o fatias de verificaÃ§Ã£o; o build completo fecha na Fase 6 (Phase 8).
- A flag removida Ã© ignorada; a geraÃ§Ã£o continua sem JWT.
- A constitution foi emendada na versÃ£o 1.1.0; o JWT saiu da stack e nÃ£o hÃ¡ exceÃ§Ã£o.

---

## Notes

- [P] = arquivos diferentes, sem dependÃªncia pendente.
- [USn] = rastreabilidade da user story.
- Nenhum teste novo; as suÃ­tes existentes sÃ£o atualizadas na US4.
- Cada fase tem um critÃ©rio de verificaÃ§Ã£o prÃ³prio.
- NÃ£o altere SQL, Docker nÃ£o-JWT, roadmap, histÃ³rico do README, specs antigas ou grafo gerado.
