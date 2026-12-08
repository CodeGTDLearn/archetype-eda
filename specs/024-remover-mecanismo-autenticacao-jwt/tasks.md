# Tasks: Remoção do Mecanismo de Autenticação JWT do Archetype

**Input**: Design documents from `/specs/024-remover-mecanismo-autenticacao-jwt/`

**Prerequisites**: `plan.md`, `spec.md`, `research.md`, `data-model.md`, `contracts/`, `quickstart.md`, `.specify/memory/constitution.md`

**Tests**: atualização de suítes existentes na Fase 6; nenhum teste novo.

**Organization**: tarefas agrupadas por fase de user story; cada fase tem critério de verificação próprio.

## Mapa de fases

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Retirar o JWT do módulo gerado | US1 | P1 | Phase 3 | — | Sem testes novos; inspeção da árvore gerada |
| Fase 2 | Retirar o JWT do catálogo e do empacotamento | US2 | P2 | Phase 4 | — | Sem testes novos; contagem do catálogo |
| Fase 3 | Retirar o JWT do pós-processador | US3 | P3 | Phase 5 | — | Sem testes novos; inspeção do script composto |
| Fase 4 | Retirar o JWT das guardas e fixtures | US4 | P4 | Phase 6 | Fase 1, Fase 2, Fase 3 | Atualizar suítes existentes; 45 suítes e 26 fixtures |
| Fase 5 | Atualizar documentação e procedimento | US5 | P5 | Phase 7 | Fase 1, Fase 2, Fase 3, Fase 4 | Sem testes novos; inspeção da documentação; as duas suítes na Fase 6 |
| Fase 6 | Provar a ausência e a saúde do build | US6 | P6 | Phase 8 | Fase 1, Fase 2, Fase 3, Fase 4, Fase 5 | Sem testes novos; executar a bateria de quatro comandos |

Tests: Fase 1–3 sem testes novos; Fase 4 atualiza suítes existentes; Fase 5 sem testes novos (inspeção); Fase 6 executa as duas suítes e a bateria.

## Como executar por fase da feature

- Fase 1:
  `/speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Retirar o JWT do módulo gerado (Priority: P1). Não execute as demais.`
- Fase 2:
  `/speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Retirar o JWT do catálogo e do empacotamento (Priority: P2). Não execute as demais.`
- Fase 3:
  `/speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Retirar o JWT do pós-processador (Priority: P3). Não execute as demais.`
- Fase 4:
  `/speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Retirar o JWT das guardas e fixtures (Priority: P4). Requer Fase 1, Fase 2, Fase 3. Não execute as demais.`
- Fase 5:
  `/speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Atualizar documentação e procedimento (Priority: P5). Requer Fase 1, Fase 2, Fase 3, Fase 4. Não execute as demais.`
- Fase 6:
  `/speckit.implement Implemente somente a Phase 8: User Story 6 - Fase 6 — Provar a ausência e a saúde do build (Priority: P6). Requer Fase 1, Fase 2, Fase 3, Fase 4, Fase 5. Não execute as demais.`

## Formato: `[ID] [P?] [Story] Descrição`

- **[P]**: pode rodar em paralelo (arquivos diferentes, sem dependência pendente).
- **[Story]**: US1..US6 nas fases de user story.
- **[ID]**: T001..T055 em ordem de execução.
- Toda tarefa tem caminho exato de arquivo.

## Convenções de caminho

- Projeto único: `src/` na raiz.
- Catálogo: `src/main/resources/META-INF/maven/`.
- Pós-processador: `src/main/resources/META-INF/archetype_post_generate_*/`.
- Templates: `src/main/resources/archetype-resources/`.
- Procedimento: `src/main/resources/llm-maven-flags-inference/`.
- Testes: `src/test/archetype-post-generate/`, `src/test/groovy/`, `src/test/resources/projects/`.

---

## Phase 1: Setup

**Purpose**: confirmar a linha de base e os contratos antes de remover.

- [ ] T001 Confirmar a linha de base de `mvn -B clean test` e registrar 46 suítes/26 fixtures a partir de `src/test/groovy/run-archetype-post-generate-tests.groovy` e `src/test/resources/projects/`
- [ ] T002 [P] Conferir o contrato de remoção em `specs/024-remover-mecanismo-autenticacao-jwt/contracts/removal-contract.md` e os números em `specs/024-remover-mecanismo-autenticacao-jwt/data-model.md`
- [ ] T003 [P] Conferir `AdminCredentials`/`admin_credentials.*` e o fora de escopo em `specs/024-remover-mecanismo-autenticacao-jwt/spec.md` e `specs/024-remover-mecanismo-autenticacao-jwt/plan.md`

**Checkpoint**: linha de base e contratos confirmados.

---

## Phase 2: Foundational

**Purpose**: confirmar a ordem de build e o runner que bloqueiam as fases de user story.

- [ ] T004 [P] Confirmar a ordem `process-resources` → `test` → `integration-test` → `install` em `pom.xml` e `.github/workflows/ci.yml`
- [ ] T005 [P] Confirmar o runner e a matriz de fixtures em `src/test/groovy/run-archetype-post-generate-tests.groovy` e `src/test/resources/projects/`
- [ ] T006 [P] Confirmar os quatro comandos de aceite em `README.md` e `.github/workflows/ci.yml`

**Checkpoint**: fundação pronta; as fases de user story podem começar.

---

## Phase 3: User Story 1 - Fase 1 — Retirar o JWT do módulo gerado (Priority: P1) 🎯 MVP

**Goal**: o módulo gerado deixa de nascer com autenticação JWT.

**Independent Test**: gerar o módulo com a fixture `full` sem JWT e inspecionar a árvore; nenhum artefato de JWT deve existir e `AdminCredentials` deve permanecer.

### Implementation for User Story 1

- [ ] T007 [P] [US1] Remover o pacote `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/config/authentication/` com as 7 classes (`SecurityConfig`, `JwtService`, `AuthenticationController`, `AuthenticationService`, `UserDetailsService`, `UserDetails`, `AuthenticationRepository`)
- [ ] T008 [P] [US1] Remover `src/main/resources/archetype-resources/src/main/resources/security/appJwt.key` e `src/main/resources/archetype-resources/src/main/resources/security/appJwt.pub`
- [ ] T009 [P] [US1] Remover `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/config/properties/credentials/AuthenticationCredentials.java` e manter `AdminCredentials.java` no mesmo diretório
- [ ] T010 [P] [US1] Remover `src/main/resources/archetype-resources/src/main/resources/protected_properties/application_keys.properties`, `application_keys.yml`, `authentication_credentials.properties` e `authentication_credentials.yml`; manter `admin_credentials.properties` e `admin_credentials.yml`
- [ ] T011 [P] [US1] Remover os blocos JWT de `src/main/resources/archetype-resources/src/main/resources/application.properties` e `application.yml`
- [ ] T012 [P] [US1] Remover os blocos JWT de `src/main/resources/archetype-resources/src/test/resources/application.properties` e `application.yml`
- [ ] T013 [P] [US1] Remover as dependências de segurança de `src/main/resources/archetype-resources/pom.xml`
- [ ] T014 [P] [US1] Ajustar `src/test/resources/projects/full/archetype.properties` e `src/test/resources/projects/full/verify.groovy` para o cenário sem JWT
- [ ] T015 [US1] Verificar a árvore gerada pelo Cenário 2 de `specs/024-remover-mecanismo-autenticacao-jwt/quickstart.md`; não deve haver pasta de autenticação, chaves, configuração ou dependências de JWT

**Checkpoint**: User Story 1 (MVP) demonstrável sem JWT.

---

## Phase 4: User Story 2 - Fase 2 — Retirar o JWT do catálogo e do empacotamento (Priority: P2)

**Goal**: o catálogo e o artefato empacotado deixam de anunciar a flag e o fileset de JWT.

**Independent Test**: inspecionar o catálogo gerado; 34 flags, 17 filesets, nenhuma entidade de JWT.

### Implementation for User Story 2

- [ ] T016 [P] [US2] Remover `src/main/resources/META-INF/maven/archetype_metadata_required_properties/property-03-enable_jwt_authentication.xml`
- [ ] T017 [P] [US2] Remover `src/main/resources/META-INF/maven/archetype_metadata_filesets/fileset-15-enable_jwt_authentication.xml`
- [ ] T018 [P] [US2] Renomear `fileset-16-enable_folder_src_test_java-src-test-java.xml` para `fileset-15-...`, `fileset-17-...-src-test-resources.xml` para `fileset-16-...` e `fileset-18-...-properties.xml` para `fileset-17-...` em `src/main/resources/META-INF/maven/archetype_metadata_filesets/`; atualizar os comentários internos
- [ ] T019 [US2] Atualizar `src/main/resources/META-INF/maven/archetype-metadata.xml` para remover as entidades e referências de `property-03` e `fileset-15` e refletir a renumeração
- [ ] T020 [US2] Verificar `src/main/resources/META-INF/maven/archetype-metadata.xml` e `src/main/resources/META-INF/maven/archetype_metadata_filesets/`: 34 flags, 17 filesets contíguos, nenhuma entidade de JWT e nenhum include morto

**Checkpoint**: catálogo e pacote sem JWT.

---

## Phase 5: User Story 3 - Fase 3 — Retirar o JWT do pós-processador (Priority: P3)

**Goal**: o script composto deixa de conter os fragmentos de JWT.

**Independent Test**: inspecionar o script composto; 61 fragmentos, nenhum marcador de JWT.

### Implementation for User Story 3

- [ ] T021 [P] [US3] Remover `src/main/resources/META-INF/archetype_post_generate_body/body-09-path-security-variables.groovy`
- [ ] T022 [P] [US3] Remover `src/main/resources/META-INF/archetype_post_generate_variables/variables-03-enable_jwt_authentication.groovy`
- [ ] T023 [P] [US3] Remover `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-01-enable_jwt_authentication.groovy`
- [ ] T024 [P] [US3] Remover `body-09-path-security-variables.groovy` da lista `SECTIONS` em `src/main/groovy/ArchetypePostGenerateComposer.groovy`
- [ ] T025 [P] [US3] Remover `body-09-path-security-variables.groovy` da lista `BODY_FILES` em `src/test/archetype-post-generate/PostProcessorHarness.groovy`
- [ ] T026 [US3] Verificar o script composto em `target/classes/META-INF/archetype-post-generate.groovy`: 61 marcadores e nenhum marcador de JWT

**Checkpoint**: pós-processador sem JWT.

---

## Phase 6: User Story 4 - Fase 4 — Retirar o JWT das guardas e fixtures (Priority: P4)

**Goal**: a malha de testes e as fixtures deixam de exigir JWT.

**Independent Test**: a malha tem 45 suítes, a suíte de JWT não existe, a matriz tem 26 fixtures e `full` está sem JWT.

### Tests for User Story 4 (atualização de suítes existentes)

- [ ] T027 [US4] Remover `src/test/archetype-post-generate/SnippetAuthenticationTest.groovy`
- [ ] T028 [US4] Remover a entrada `src/test/archetype-post-generate/SnippetAuthenticationTest.groovy` de `src/test/groovy/run-archetype-post-generate-tests.groovy`
- [ ] T029 [P] [US4] Atualizar `src/test/archetype-post-generate/BodyVariablesTest.groovy`: remover `body-09` da lista de arquivos, remover `filePathAppKey`, `filePathAppPub` e `folderJwtPath` dos nomes e remover as checagens 1.9–1.11
- [ ] T030 [P] [US4] Atualizar `src/test/archetype-post-generate/ComposerTest.groovy`: remover os marcadores `BODY-09`, `VARIABLES-03` e `SNIPPET-01`
- [ ] T031 [P] [US4] Atualizar `src/test/archetype-post-generate/PostProcessorPipelineTest.groovy`: remover `enable_jwt_authentication`, os seeds de autenticação, a checagem 2.4 e trocar a âncora `SNIPPET-01` por `SNIPPET-02-ENABLE_BINDING_EXTERNAL_PROPERTIES`
- [ ] T032 [P] [US4] Atualizar `src/test/archetype-post-generate/SnippetAbsentPropertyTest.groovy`: 20→19 snippets e remover os três artefatos de autenticação
- [ ] T033 [P] [US4] Atualizar `src/test/archetype-post-generate/TemplateFlagConsistencyTest.groovy`: remover as seções 5 e 6 e a menção a JWT no cabeçalho
- [ ] T034 [P] [US4] Atualizar `src/test/archetype-post-generate/TemplateGuardSemanticsTest.groovy`: remover as três expectativas de JWT
- [ ] T035 [P] [US4] Atualizar `src/test/archetype-post-generate/TemplateResourceContractTest.groovy`: remover 1.6/1.7, ajustar os flags do renderer e manter 1.8
- [ ] T036 [P] [US4] Atualizar `src/test/archetype-post-generate/ConfigImportConsistencyTest.groovy`: remover 2.2/2.3 e ajustar o comentário para citar apenas `admin_credentials.yml`
- [ ] T037 [P] [US4] Atualizar `src/test/archetype-post-generate/FilesetConsistencyTest.groovy`: 18→17, 122→108 e remover a seção 4 do fileset `security/`
- [ ] T038 [P] [US4] Atualizar `src/test/archetype-post-generate/BuildArtifactsTest.groovy`: 35→34 properties e 35→34 defaults
- [ ] T039 [P] [US4] Atualizar `src/test/archetype-post-generate/MetadataContractTest.groovy`: 35→34 flags e 35→34 fragmentos
- [ ] T040 [P] [US4] Remover `enable_jwt_authentication=false` dos 20 fixtures em `src/test/resources/projects/` (todos exceto `full`, `defaults-only`, `scenario-a`, `scenario-b`, `scenario-c` e `scenario-d`), confirmar que `full` já foi ajustado na US1 e atualizar `src/test/resources/projects/README.md`
- [ ] T041 [US4] Verificar em `src/test/groovy/run-archetype-post-generate-tests.groovy` e `src/test/resources/projects/`: 45 suítes, 26 fixtures, `full` sem JWT e contadores 34/17/61; validar `FixturesMatrixTest`

**Checkpoint**: malha e fixtures sem JWT.

---

## Phase 7: User Story 5 - Fase 5 — Atualizar documentação e procedimento (Priority: P5)

**Goal**: o README e o exemplo do procedimento não descrevem mais o mecanismo JWT.

**Independent Test**: `ReadmeConsistencyTest` e `ProcedureContractTest` passam; a busca por JWT no escopo atual fica vazia.

### Implementation for User Story 5

- [ ] T042 [P] [US5] Atualizar `README.md`: 34 flags, 17 filesets, 61 fragmentos, remover as menções ao mecanismo atual e manter roadmap/histórico
- [ ] T043 [P] [US5] Atualizar `src/main/resources/llm-maven-flags-inference/04-templates-de-contrato/02-contrato-plano.json`: trocar a flag JWT por uma flag existente na descrição e no exemplo
- [ ] T044 [US5] Inspecionar `README.md` e `src/main/resources/llm-maven-flags-inference/04-templates-de-contrato/02-contrato-plano.json`; as duas suítes de documentação são executadas na Fase 8 (T046)
- [ ] T045 [US5] Verificar `src/main/resources/llm-maven-flags-inference/` e `src/main/resources/llm-maven-flags-inference/04-templates-de-contrato/02-contrato-plano.json`: 29 arquivos, exemplo sem JWT e busca atual sem referência operacional

**Checkpoint**: documentação e procedimento alinhados.

---

## Phase 8: User Story 6 - Fase 6 — Provar a ausência e a saúde do build (Priority: P6)

**Goal**: comprovar que o artefato e o módulo não têm JWT e que o build permanece saudável.

**Independent Test**: os quatro comandos passam, a busca por JWT fica vazia e os contadores conferem.

### Implementation for User Story 6

- [ ] T046 [US6] Executar `mvn -B clean test` e confirmar 45 suítes em `src/test/groovy/run-archetype-post-generate-tests.groovy`
- [ ] T047 [US6] Executar `mvn -B clean install "-Darchetype.test.skip=true"` usando `pom.xml`
- [ ] T048 [US6] Executar `mvn -B clean integration-test` e confirmar 26 fixtures em `src/test/resources/projects/`
- [ ] T049 [US6] Executar `mvn -B test "-Deda.verify.installed.jar=true"` usando `pom.xml`
- [ ] T050 [US6] Executar a busca por termos de JWT em `src/`, `README.md` e `src/main/resources/llm-maven-flags-inference/` e conferir 34/17/61/108/45
- [ ] T051 [US6] Executar os Cenários 1–7 de `specs/024-remover-mecanismo-autenticacao-jwt/quickstart.md` e confirmar os resultados

**Checkpoint**: prova final concluída.

---

## Phase 9: Polish & Cross-Cutting Concerns

**Purpose**: revisar o resultado e evitar drift fora do escopo.

- [ ] T052 [P] Conferir os contadores finais contra `specs/024-remover-mecanismo-autenticacao-jwt/contracts/removal-contract.md` e `data-model.md`
- [ ] T053 [P] Confirmar que `src/main/resources/archetype-resources/src/main/resources/db_scripts/`, `docker/api-compose.yml`, `graphify-out/` e specs históricas (exceto `specs/024-remover-mecanismo-autenticacao-jwt/`) não foram alterados fora do escopo; `README.md` e `specs/024-remover-mecanismo-autenticacao-jwt/` são alterações intencionais
- [ ] T054 [P] Revisar `README.md` e `src/main/resources/llm-maven-flags-inference/` para garantir que não restou referência operacional a JWT
- [ ] T055 [P] Confirmar a constitution 1.1.0 e o registro da emenda em `.specify/memory/constitution.md` e `specs/024-remover-mecanismo-autenticacao-jwt/plan.md`; verificar que JWT não está na stack

---

## Dependências & Ordem de Execução

### Phase Dependencies

- **Setup (Phase 1)**: sem dependência.
- **Foundational (Phase 2)**: depende de Setup; bloqueia todas as fases de user story.
- **User Stories (Phase 3–8)**: dependem de Foundational; US1, US2 e US3 podem rodar em paralelo; US4 depende de US1/US2/US3; US5 depende de US1–US4; US6 depende de US1–US5.
- **Polish (Phase 9)**: depende de todas as fases de feature.

### User Story Dependencies

- **US1 (P1)**: pode começar após Foundational; sem dependência de outra story.
- **US2 (P2)**: pode começar após Foundational; sem dependência de outra story.
- **US3 (P3)**: pode começar após Foundational; sem dependência de outra story.
- **US4 (P4)**: depende de US1, US2 e US3.
- **US5 (P5)**: depende de US1, US2, US3 e US4.
- **US6 (P6)**: depende de US1, US2, US3, US4 e US5.

### Within Each User Story

- Remoção antes da verificação.
- Configuração antes do fixture.
- Suítes antes da verificação final.
- Documentação antes da prova final.

### Parallel Opportunities

- T002/T003; T004/T005/T006.
- T007–T014 (US1) podem rodar em paralelo, exceto T015.
- T016/T017/T018 podem rodar em paralelo; T019 depende delas.
- T021–T025 podem rodar em paralelo; T026 depende delas.
- T029–T040 podem rodar em paralelo; T041 depende delas.
- T042/T043 podem rodar em paralelo; T044/T045 dependem delas.
- T052/T053/T054/T055 podem rodar em paralelo.

---

## Parallel Example: User Story 1

```bash
# Remoções independentes da US1:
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
4. **STOP and VALIDATE**: inspecionar a árvore gerada sem JWT.
5. As fases seguintes continuam a remoção.

### Incremental Delivery

1. US1 entrega o módulo sem JWT.
2. US2 remove o catálogo e o fileset.
3. US3 remove o pós-processador.
4. US4 ajusta guardas e fixtures.
5. US5 atualiza documentação e procedimento.
6. US6 prova a ausência e a saúde do build.

### Nota sobre as fases

- A Fase 1 é o MVP.
- As seis fases são fatias de verificação; o build completo fecha na Fase 6 (Phase 8).
- A flag removida é ignorada; a geração continua sem JWT.
- A constitution foi emendada na versão 1.1.0; o JWT saiu da stack e não há exceção.

---

## Notes

- [P] = arquivos diferentes, sem dependência pendente.
- [USn] = rastreabilidade da user story.
- Nenhum teste novo; as suítes existentes são atualizadas na US4.
- Cada fase tem um critério de verificação próprio.
- Não altere SQL, Docker não-JWT, roadmap, histórico do README, specs antigas ou grafo gerado.
