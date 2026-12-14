# Tasks: Cópia seletiva do módulo filho guiada por política declarada

**Input**: Design documents from `/specs/029-monolith-modular-domain-modulation-refactoring/`

**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/, quickstart.md

**Tests**: The feature specification and plan request test updates for US1 and US2; the checks for US3 and US4 run the existing consistency and contract suites.

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- **Single project (Maven Archetype)**: `src/main/resources/META-INF/`, `src/main/resources/archetype-resources/`, `src/test/archetype-post-generate/`, `src/test/groovy/`, `README.md`, `src/main/resources/llm-maven-flags-inference/`.

## Mapa de fases

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Política declarada de exclusões | US1 | P1 | Phase 3 | — | Atualizar a suíte da política |
| Fase 2 | Cópia seletiva guiada pela política | US2 | P2 | Phase 4 | Fase 1 | Atualizar a suíte do fluxo do filho |
| Fase 3 | README da modulação | US3 | P3 | Phase 5 | Fase 2 | Atualizar a suíte de consistência do README |
| Fase 4 | Procedimento empacotado | US4 | P4 | Phase 6 | Fase 3 | Atualizar a suíte de contrato do procedimento |

FASEAMENTO: DETECTADO (4 fases, via plano (tabela))

**Pré-requisitos**:
- Phase 1: Setup
- Phase 2: Foundational
- Fase final: Polish

**Dependências**:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Phase 3+ (Fase N): depende de Foundational + Depende de.
- Polish: depende de todas as fases de feature.

**Testes**:
- Use a coluna Testes como fonte.
- TDD: tarefas de teste antes da implementação.
- Atualizar suítes existentes: tarefas de atualização na fase indicada.
- Sem testes novos: nenhuma tarefa de teste.
- Não informado: aplicar spec/plan/constitution; default sem testes novos.

## Como executar por fase da feature

Caminho canônico: `/speckit-gen/implement` (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement` Implemente somente a Phase 3: User Story 1 - Fase 1 — Política declarada de exclusões. Não execute as demais.

- Fase 2:
  `/speckit.implement` Implemente somente a Phase 4: User Story 2 - Fase 2 — Cópia seletiva guiada pela política. Requer Fase 1. Não execute as demais.

- Fase 3:
  `/speckit.implement` Implemente somente a Phase 5: User Story 3 - Fase 3 — README da modulação. Requer Fase 2. Não execute as demais.

- Fase 4:
  `/speckit.implement` Implemente somente a Phase 6: User Story 4 - Fase 4 — Procedimento empacotado. Requer Fase 3. Não execute as demais.

**Mapeamento**:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase ou Phase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Confirmar o contexto da feature e a estrutura existente antes das mudanças.

- [X] T001 [P] Confirm the feature branch and the target directories in `src/main/resources/META-INF/` and `src/test/archetype-post-generate/`.
- [X] T002 [P] Confirm the design artifacts in `specs/029-monolith-modular-domain-modulation-refactoring/plan.md`, `spec.md`, `research.md`, `data-model.md`, `contracts/domain-child-copy-policy.md` and `quickstart.md`.

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Garantir a base verde e o contrato da política antes das fases de user story.

**⚠️ CRITICAL**: Nenhuma fase de user story começa antes desta fase.

- [X] T003 [P] Run the baseline suite with `mvn -B test` via `src/test/groovy/run-archetype-post-generate-tests.groovy` and record the result.
- [X] T004 [P] Confirm the nine patterns and the copy targets in `specs/029-monolith-modular-domain-modulation-refactoring/data-model.md` and `specs/029-monolith-modular-domain-modulation-refactoring/contracts/domain-child-copy-policy.md`.

**Checkpoint**: base verde e contrato conferido; as user stories podem começar.

---

## Phase 3: User Story 1 - Fase 1 — Política declarada de exclusões (Priority: P1)

**Goal**: Declarar a política com nove padrões, sem `config/**`, mantendo o comportamento da cópia inalterado.

**Independent Test**: Inspecionar `body-15` e rodar `BodyVariablesTest`; a lista deve ter nove padrões e nenhum `config/**`.

### Tests for User Story 1

> **NOTE: Write this test FIRST; it must fail before T006.**

- [X] T005 [US1] Update `src/test/archetype-post-generate/BodyVariablesTest.groovy` to assert the exact nine patterns: `pom.xml`; `**/ApiStarter.java`; `src/test/resources/application.properties`; `src/test/resources/application.yml`; `src/test/resources/application.yaml`; `src/test/resources/banner.txt`; `src/test/resources/logback.xml`; `src/test/resources/logback-spring.xml`; `src/test/resources/contracts/**`; and no `config/**`.

### Implementation for User Story 1

- [X] T006 [US1] Update `src/main/resources/META-INF/archetype_post_generate_body/body-15-module-child-inclusions.groovy` with the nine patterns and the identity comment.
- [X] T007 [US1] Run `mvn -B test` and confirm `BodyVariablesTest.groovy` passes; no copy behavior changed.

**Checkpoint**: política declarada e testada; a cópia continua igual.

---

## Phase 4: User Story 2 - Fase 2 — Cópia seletiva guiada pela política (Priority: P2)

**Goal**: Aplicar a política à cópia do domínio e das árvores de teste; o `ApiStarter.java` fica fora e o `config/` do domínio entra.

**Independent Test**: Gerar um módulo filho com `ApiStarter.java` e `config/` no sandbox e inspecionar o projeto pai; rodar `DomainChildFlowTest`.

### Tests for User Story 2

> **NOTE: Write this test FIRST; it must fail before the implementation tasks.**

- [X] T008 [US2] Update `src/test/archetype-post-generate/DomainChildFlowTest.groovy` to create `ApiStarter.java` at the domain root and in a nested package, require `config/` and its tests, require both `ApiStarter.java` files absent, and keep the namespaced `contracts/<domínio>/contract.json` with the old `contracts/contract.json` path absent.

### Implementation for User Story 2

- [X] T009 [US2] Add the matcher helpers and update `moduleChildCopyDirectory` in `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-26-module-child-copy.groovy`.
- [X] T010 [US2] Update `moduleChildCopy` in `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-26-module-child-copy.groovy` to receive the policy and pass the matchers.
- [X] T011 [P] [US2] Update `src/main/resources/META-INF/archetype_post_generate_body/body-19-module-reserved-handlers.groovy` to pass `module_child_exclusions` to `moduleChildCopy`.
- [X] T012 [P] [US2] Update `src/main/resources/META-INF/archetype_post_generate_generators/generator-05-module-child-test-trees.groovy` to remove the hardcoded filters and use the matchers.
- [X] T013 [US2] Run `mvn -B test` and confirm `DomainChildFlowTest.groovy` passes, including the existing hash/lock/journal/rollback checks, with no suite regressions.

**Checkpoint**: US1 e US2 funcionais; `ApiStarter.java` fora e `config/` dentro.

---

## Phase 5: User Story 3 - Fase 3 — README da modulação (Priority: P3)

**Goal**: Alinhar a seção de modulação de domínio do README ao novo comportamento.

**Independent Test**: Ler a seção do README e rodar `ReadmeConsistencyTest`.

### Tests for User Story 3

- [X] T015 [US3] Add the README exclusion assertion to `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` and run it; confirm `**/ApiStarter.java`, no `config/**`, and the "exclusões do filho" label.

### Implementation for User Story 3

- [X] T014 [US3] Update the modulation section in `README.md` with the two exclusions, the "exclusões do filho" label and the `config/` note.

**Checkpoint**: README alinhado à nova regra.

---

## Phase 6: User Story 4 - Fase 4 — Procedimento empacotado (Priority: P4)

**Goal**: Alinhar a verificação por tipo de módulo do procedimento ao novo comportamento.

**Independent Test**: Ler a seção 4 do procedimento e rodar os testes de contrato do procedimento.

### Tests for User Story 4

- [X] T017 [US4] Add the procedure text assertion to `src/test/archetype-post-generate/ProcedureContractTest.groovy` and run `ProcedureContractTest` and `ContractRuleRenameContractTest`.

### Implementation for User Story 4

- [X] T016 [US4] Update section 4 of `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md`.

**Checkpoint**: procedimento alinhado à nova regra.

---

## Phase 7: Polish & Cross-Cutting Concerns

**Purpose**: Validação final e paridade com o CI.

- [X] T018 Run the full suite with `mvn -B test`, including `ModuleTypeDispatchTest`; confirm no regression in `moduleType`.
- [X] T019 Run `mvn -B clean install "-Darchetype.test.skip=true"` and `mvn -B clean integration-test` for CI parity.
- [X] T020 [P] Verify `specs/029-monolith-modular-domain-modulation-refactoring/quickstart.md` links to `spec.md`, `plan.md`, `data-model.md` and `contracts/domain-child-copy-policy.md`; confirm the nine patterns and the contract exception.
- [X] T021 [P] Review the diff and confirm only the planned files changed; no out-of-scope edits.

**Checkpoint**: suíte completa e paridade com o CI verdes; entrega pronta.

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately.
- **Foundational (Phase 2)**: Depends on Setup completion - BLOCKS all user stories.
- **User Story 1 (Phase 3)**: Depends on Foundational; no dependency on other stories.
- **User Story 2 (Phase 4)**: Depends on Foundational and Fase 1.
- **User Story 3 (Phase 5)**: Depends on Foundational and Fase 2.
- **User Story 4 (Phase 6)**: Depends on Foundational and Fase 3.
- **Polish (Phase 7)**: Depends on all desired user stories being complete.

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Foundational (Phase 2) - No dependencies on other stories.
- **User Story 2 (P2)**: Can start after User Story 1 - Depends on the policy.
- **User Story 3 (P3)**: Can start after User Story 2 - Depends on the new copy behavior.
- **User Story 4 (P4)**: Can start after User Story 3 - Depends on the README alignment.

### Within Each User Story

- Tests (if included) MUST be written and FAIL before implementation.
- Policy before copy.
- Copy before documentation.
- Documentation before the final validation.
- Story complete before moving to the next priority.

### Parallel Opportunities

- Setup tasks T001 and T002 can run in parallel.
- Foundational tasks T003 and T004 can run in parallel.
- After T009 and T010, T011 and T012 can run in parallel (different files).
- Polish tasks T020 and T021 can run in parallel.
- The user-story phases are sequential because of the dependency chain.

---

## Parallel Example: User Story 2

```bash
# After T009 and T010, launch the two independent file updates together:
Task: "T011 Update body-19-module-reserved-handlers.groovy to pass module_child_exclusions"
Task: "T012 Update generator-05-module-child-test-trees.groovy to use the matchers"
```

---

## Implementation Strategy

### MVP Funcional (US1 + US2)

1. Complete Phase 1: Setup.
2. Complete Phase 2: Foundational.
3. Complete Phase 3: User Story 1 (policy).
4. Complete Phase 4: User Story 2 (copy fix).
5. **STOP and VALIDATE**: test the two user stories independently.
6. The visible fix is US1 + US2; US1 alone only declares the policy.

### Incremental Delivery

1. Complete Setup + Foundational → Foundation ready.
2. Add US1 → policy declared and tested.
3. Add US2 → copy fixed; validate the parent.
4. Add US3 → README aligned.
5. Add US4 → procedure aligned.
6. Polish → full suite and CI parity.

### Parallel Team Strategy

With multiple developers:

1. Team completes Setup + Foundational together.
2. After US1, one developer does US2 while another reviews the policy contract.
3. After US2, README and procedure can be prepared from the same implemented behavior.
4. The chain is mostly sequential; parallel gains are in T011/T012 and the Polish reviews.

---

## Notes

- [P] tasks = different files, no dependencies.
- [Story] label maps the task to the specific user story.
- Tests for US1 and US2 are written first and must fail before implementation.
- Verify the suite before and after each phase.
- Commit after each phase or logical group.
- Stop at any checkpoint to validate the story independently.
- Avoid vague tasks, same-file conflicts and cross-story dependencies that break independence.

---

## Phase 8: Convergence

- [X] T022 Fix `moduleChildDetectPackage` in `src/main/resources/META-INF/archetype_post_generate_generators/generator-07-module-child-package-rewrite.groovy` to derive the old package from the domain root entity instead of the first nested `.java`, and add a config-class regression to `src/test/archetype-post-generate/DomainChildFlowTest.groovy` per FR-005/FR-006 (partial)
