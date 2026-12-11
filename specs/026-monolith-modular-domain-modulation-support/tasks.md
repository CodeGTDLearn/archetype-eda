# Tasks: Modulação de Domínio com moduleType

**Input**: Design documents from `/specs/026-monolith-modular-domain-modulation-support/`

**Prerequisites**: `plan.md`, `spec.md`, `research.md`, `data-model.md`, `contracts/`, `quickstart.md`

**Tests**: A spec e o plano pedem testes. As tarefas de teste aparecem antes da implementação de cada fase; escreva o teste, confirme que ele falha e só depois implemente.

**Organization**: As tarefas seguem as seis fases da feature. Cada fase tem objetivo, teste independente, tarefas de teste, tarefas de implementação e checkpoint.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: tarefa paralelizável (arquivos diferentes, sem dependência de tarefa incompleta).
- **[Story]**: user story da fase (`US1` a `US6`); Setup, Foundational e Polish não levam esse rótulo.
- Todo task tem caminho exato de arquivo.

## Path Conventions

- Código do archetype: `src/main/groovy/`.
- Catálogo e templates: `src/main/resources/META-INF/` e `src/main/resources/archetype-resources/`.
- Procedimento: `src/main/resources/llm-maven-flags-inference/`.
- Suítes: `src/test/archetype-post-generate/`.
- Runner: `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- Fixtures: `src/test/resources/projects/`.
- Documentação da feature: `specs/026-monolith-modular-domain-modulation-support/`.

## Mapa de fases do SpecKit pleno

PHASE-MAP v1
MODE: PHASED

| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Catálogo e projeto-raiz com tipo de módulo | US1 | P1 | Phase 3 | — | Suítes de catálogo e template; 24 fixtures |
| Fase 2 | Pós-processador com despacho por tipo | US2 | P2 | Phase 4 | Fase 1 | Suíte de handlers; `CoverageRegistryTest`, `ReadmeConsistencyTest` e `PostProcessorPipelineTest` |
| Fase 3 | Domínio-filho com sandbox, cópia seletiva e limpeza | US3 | P3 | Phase 5 | Fase 2 | Suíte do domínio-filho; casos `MOD-01`, `MOD-02`, `MOD-04`, `MOD-05`, `MOD-07`, `MOD-08`, `MOD-09` e `MOD-12` |
| Fase 4 | Pacote, contrato e relatório do domínio-filho | US4 | P4 | Phase 6 | Fase 3 | Suíte de contrato; 21 classes |
| Fase 5 | Procedimento de inferência e geração por tipo | US5 | P5 | Phase 7 | Fase 4 | `ProcedureContractTest` e `HardStopContractTest` |
| Fase 6 | Contrato público e aceite ponta a ponta | US6 | P6 | Phase 8 | Fase 5 | `ReadmeConsistencyTest`; cenários manuais E e F |

FASEAMENTO: DETECTADO (6 fases, via plano (tabela))

Pré-requisitos:
- Phase 1: Setup.
- Phase 2: Foundational.
- Fase final: Polish (depois da Phase 8).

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

Caminho canônico: `/speckit-gen/implement` (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement` Implemente somente a Phase 3: User Story 1 - Fase 1 — Catálogo e projeto-raiz com tipo de módulo. Não execute as demais.

- Fase 2:
  `/speckit.implement` Implemente somente a Phase 4: User Story 2 - Fase 2 — Pós-processador com despacho por tipo. Requer Fase 1. Não execute as demais.

- Fase 3:
  `/speckit.implement` Implemente somente a Phase 5: User Story 3 - Fase 3 — Domínio-filho com sandbox, cópia seletiva e limpeza. Requer Fase 2. Não execute as demais.

- Fase 4:
  `/speckit.implement` Implemente somente a Phase 6: User Story 4 - Fase 4 — Pacote, contrato e relatório do domínio-filho. Requer Fase 3. Não execute as demais.

- Fase 5:
  `/speckit.implement` Implemente somente a Phase 7: User Story 5 - Fase 5 — Procedimento de inferência e geração por tipo. Requer Fase 4. Não execute as demais.

- Fase 6:
  `/speckit.implement` Implemente somente a Phase 8: User Story 6 - Fase 6 — Contrato público e aceite ponta a ponta. Requer Fase 5. Não execute as demais.

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: confirmar a base do repositório antes de tocar no catálogo.

- [x] T001 Confirmar a estrutura e os caminhos do plano em `specs/026-monolith-modular-domain-modulation-support/plan.md` contra o repositório real.
- [x] T002 Confirmar os comandos de build e teste em `pom.xml` e `.github/workflows/ci.yml`.
- [x] T003 Confirmar o runner `src/test/groovy/run-archetype-post-generate-tests.groovy` e o harness `src/test/archetype-post-generate/PostProcessorHarness.groovy`.

**Checkpoint**: a base do repositório está confirmada; nenhuma alteração de produto foi feita.

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: fechar os contratos compartilhados que todas as fases usam.

**⚠️ CRITICAL**: nenhuma user story começa antes de os contratos e as contagens estarem entendidos.

- [x] T004 Confirmar a tabela `MOD-01` a `MOD-12` e os 18 códigos de parada dura em `specs/026-monolith-modular-domain-modulation-support/contracts/domain-child-delivery.md` e `contracts/procedure-contract.md`.
- [x] T005 Confirmar os campos restritos `moduleType`, `parentRoot`, `pomPath`, `targetDomainDir`, `contractFile`, `lockFile`, `journalFile`, `contractResource` e `manualSteps` em `specs/026-monolith-modular-domain-modulation-support/data-model.md`.

**Checkpoint**: os contratos compartilhados estão confirmados; as fases podem começar.

---

## Phase 3: User Story 1 - Fase 1 — Catálogo e projeto-raiz com tipo de módulo (Priority: P1) 🎯 MVP

**Goal**: a flag `moduleType` existe no catálogo, o default é `domain-root` e todo projeto gerado como raiz declara o tipo e varre o pacote base.

**Independent Test**: gerar um projeto com a fixture `basic`, conferir o marcador no pom e `scanBasePackages` no `ApiStarter`, contar as flags/entidades e rodar as 24 fixtures.

### Tests for User Story 1 (write first; expect failure) ⚠️

- [x] T006 [P] [US1] Criar `src/test/archetype-post-generate/ModuleTypeCatalogTest.groovy` cobrindo os seis valores, o default `domain-root`, o regex, o marcador `<edaModuleType>` e o `scanBasePackages` de `data-model.md` `moduleType`.
- [x] T007 [US1] Ligar `src/test/archetype-post-generate/ModuleTypeCatalogTest.groovy` em `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- [x] T008 [P] [US1] Atualizar `src/test/archetype-post-generate/MetadataContractTest.groovy` de 29 para 30 flags e de 29 para 30 fragmentos de metadata.
- [x] T009 [P] [US1] Atualizar `src/test/archetype-post-generate/BuildArtifactsTest.groovy` de 29 para 30 required properties e de 29 para 30 defaults.
- [x] T010 [P] [US1] Atualizar `src/test/archetype-post-generate/CatalogFragmentContractTest.groovy` de 29 para 30 e aceitar o alias de arquivo `module_type` para a chave `moduleType`.
- [x] T011 [P] [US1] Atualizar `src/test/archetype-post-generate/CatalogSyncContractTest.groovy` de 29 para 30 properties.
- [x] T012 [P] [US1] Atualizar `src/test/archetype-post-generate/DestinationContractTest.groovy` de 29 para 30 required properties.
- [x] T013 [P] [US1] Atualizar `src/test/archetype-post-generate/FileRenameContractTest.groovy` de 29 para 30 required properties.
- [x] T014 [US1] Adicionar `moduleType` à lista `NOT_EXERCISED` de `src/test/archetype-post-generate/FixturesMatrixTest.groovy`, com a justificativa de que o default é exercitado pelas fixtures e o filho tem suíte dedicada.
- [x] T015 [P] [US1] Atualizar `src/test/resources/projects/basic/verify.groovy` para exigir `<edaModuleType>domain-root</edaModuleType>` e `scanBasePackages = "it.pkg"`.
- [x] T016 [P] [US1] Atualizar `src/test/resources/projects/README.md` com a nota de que `moduleType` usa o default `domain-root` nas 24 fixtures.

### Implementation for User Story 1

- [x] T017 [US1] Criar `src/main/resources/META-INF/maven/archetype_metadata_required_properties/property-37-module_type.xml` com `key="moduleType"`, alias interno `module_type`, `defaultValue=domain-root`, os seis valores `domain-root`, `domain-child`, `maven-root`, `maven-child`, `microservice-root`, `microservice-child` e o regex `^(domain-root|domain-child|maven-root|maven-child|microservice-root|microservice-child)$` de `data-model.md` `moduleType`.
- [x] T018 [US1] Registrar a ENTITY `property-37-module_type` e a referência `&property-37-module_type;` em `src/main/resources/META-INF/maven/archetype-metadata.xml`.
- [x] T019 [P] [US1] Publicar `<edaModuleType>${moduleType}</edaModuleType>` em `src/main/resources/archetype-resources/pom.xml`.
- [x] T020 [P] [US1] Trocar a anotação de `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/ApiStarter.java` para `@SpringBootApplication(scanBasePackages = "${package}")`.
- [x] T021 [US1] Atualizar `README.md` para 30 flags e 45 entidades e incluir a linha `moduleType` na tabela de flags.
- [x] T022 [US1] Rodar `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B clean integration-test`; corrigir as falhas em `src/` e `src/test/`.
- [x] T023 [US1] Checkpoint: gerar a fixture `basic` em `src/test/resources/projects/basic/`, conferir marcador/varredura, `ReadmeConsistencyTest`/`TemplateFlagConsistencyTest` e 24 fixtures.

**Checkpoint**: User Story 1 está funcional e testável isoladamente; é o MVP.

---

## Phase 4: User Story 2 - Fase 2 — Pós-processador com despacho por tipo (Priority: P2)

**Goal**: o pós-processador lê `moduleType`, encaminha `domain-root`, trata `domain-child` como stub e recusa tipos reservados/desconhecidos; o relatório sai depois do handler.

**Independent Test**: compor o pós-processador, executar a suíte de handlers com cada tipo e conferir mensagens e ordem do relatório.

### Tests for User Story 2 (write first; expect failure) ⚠️

- [x] T024 [P] [US2] Criar `src/test/archetype-post-generate/ModuleTypeDispatchTest.groovy` cobrindo default, quatro reservados, desconhecido, stub do filho e ordem do relatório.
- [x] T025 [US2] Ligar `src/test/archetype-post-generate/ModuleTypeDispatchTest.groovy` em `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- [x] T026 [P] [US2] Atualizar `src/test/archetype-post-generate/CoverageRegistryTest.groovy` para resolver o alias `module_type` → `moduleType`, registrar as três variables derivadas em `NON_FLAG_ASSETS` e contar 64 fragmentos (19/23/4/18).
- [x] T027 [P] [US2] Atualizar `src/test/archetype-post-generate/PostProcessorPipelineTest.groovy` para o despacho, os handlers e o relatório depois do handler.
- [x] T028 [P] [US2] Atualizar `src/test/archetype-post-generate/ComposerTest.groovy` para o novo `SECTIONS` e os sete bodies novos.
- [x] T029 [P] [US2] Atualizar `src/test/archetype-post-generate/BodyVariablesTest.groovy` para os novos bodies e variables.

### Implementation for User Story 2

- [x] T030 [P] [US2] Criar `src/main/resources/META-INF/archetype_post_generate_body/body-08-module-type-variables.groovy` com a leitura de `properties.moduleType`, o default `domain-root`, o alias `module_type` e as listas de `data-model.md` `moduleType`.
- [x] T031 [P] [US2] Criar `src/main/resources/META-INF/archetype_post_generate_body/body-09-module-child-paths.groovy` com `parentRoot` (raiz do projeto pai), `pomPath` (primeiro `pom.xml` acima do destino) e `targetDomainDir` (diretório do domínio no pai) de `data-model.md` `Projeto pai`.
- [x] T032 [P] [US2] Criar `src/main/resources/META-INF/archetype_post_generate_body/body-15-module-child-inclusions.groovy` com as quatro inclusões e as exclusões `pom.xml`, `ApiStarter.java` e `config/**`.
- [x] T033 [P] [US2] Criar `src/main/resources/META-INF/archetype_post_generate_body/body-16-module-sandbox-variables.groovy` com `path` (`outputDirectory`), `canonicalPath`, `name` (prefixo `archetype-sandbox-`), `parent` (dentro de `java.io.tmpdir`), `lockFile` (`<parentRoot>/.archetype-domain-child.lock`) e `journalFile` (`<parentRoot>/.archetype-domain-child.journal`) de `data-model.md` `Sandbox`.
- [x] T034 [P] [US2] Criar `src/main/resources/META-INF/archetype_post_generate_variables/variables-37-module_type.groovy` ligando `properties.moduleType`.
- [x] T035 [P] [US2] Criar `src/main/resources/META-INF/archetype_post_generate_variables/variables-38-module_child_paths.groovy` para os caminhos do filho.
- [x] T036 [P] [US2] Criar `src/main/resources/META-INF/archetype_post_generate_variables/variables-39-module_child_inclusions.groovy` para a lista de inclusões.
- [x] T037 [P] [US2] Criar `src/main/resources/META-INF/archetype_post_generate_variables/variables-40-module_sandbox.groovy` para o sandbox, o lock e o journal.
- [x] T038 [US2] Criar `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-21-module-abort.groovy` com `abortModule(code, detail)` e a tabela `MOD-01` a `MOD-12` dos contratos.
- [x] T039 [US2] Criar `src/main/resources/META-INF/archetype_post_generate_body/body-17-module-dispatch.groovy` com o despacho `domain-root`/`domain-child`/reservado/desconhecido.
- [x] T040 [P] [US2] Criar `src/main/resources/META-INF/archetype_post_generate_body/body-18-module-root-handler.groovy` com o handler do root e a preparação do relatório.
- [x] T041 [P] [US2] Criar `src/main/resources/META-INF/archetype_post_generate_body/body-19-module-reserved-handlers.groovy` com os quatro handlers reservados e o stub do filho.
- [x] T042 [US2] Atualizar `src/main/resources/META-INF/archetype_post_generate_body/body-11-footer.groovy` para imprimir o relatório depois do handler.
- [x] T043 [US2] Atualizar `src/main/groovy/ArchetypePostGenerateComposer.groovy` para inserir os sete bodies no `SECTIONS` na ordem correta.
- [x] T044 [US2] Atualizar `src/test/archetype-post-generate/PostProcessorHarness.groovy` para incluir os bodies de dados, referenciar despacho/handlers no caminho completo e aceitar `startDir`.
- [x] T045 [US2] Atualizar `README.md` para 64 fragmentos e a composição 19 `body/` + 23 `variables/` + 4 `generators/` + 18 `snippets/`.
- [x] T046 [US2] Rodar `mvn -B clean install "-Darchetype.test.skip=true"`; corrigir as falhas em `src/` e `src/test/`.
- [x] T047 [US2] Checkpoint: confirmar `MOD-10` para os quatro reservados, `MOD-11` para valor desconhecido, stub `domain-child` com `MOD-10` e relatório depois do handler em `src/test/archetype-post-generate/ModuleTypeDispatchTest.groovy`

**Checkpoint**: User Story 2 está funcional e testável isoladamente.

---

## Phase 5: User Story 3 - Fase 3 — Domínio-filho com sandbox, cópia seletiva e limpeza (Priority: P3)

**Goal**: o `domain-child` nasce em sandbox, valida o pai, protege a cópia com lock/journal e remove o sandbox com segurança.

**Independent Test**: preparar um pai `domain-root` e um sandbox; executar o caminho feliz e os casos negativos; conferir árvores, sandbox, lock, journal e rollback.

### Tests for User Story 3 (write first; expect failure) ⚠️

- [x] T048 [P] [US3] Criar `src/test/archetype-post-generate/DomainChildFlowTest.groovy` cobrindo o caminho feliz, os oito códigos ativos e as guardas `MOD-03`/`MOD-06`.
- [x] T049 [US3] Ligar `src/test/archetype-post-generate/DomainChildFlowTest.groovy` em `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- [x] T050 [P] [US3] Atualizar `src/test/archetype-post-generate/CoverageRegistryTest.groovy` para os oito códigos ativos e a allowlist dos novos snippets/generators.

### Implementation for User Story 3

- [x] T051 [P] [US3] Criar `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-22-module-child-parent.groovy` com a busca do primeiro `pom.xml`, as validações de `data-model.md` `Projeto pai` e as paradas `MOD-01`, `MOD-02`, `MOD-03` e `MOD-12`.
- [x] T052 [P] [US3] Criar `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-23-module-child-sandbox.groovy` com as regras de `data-model.md` `Sandbox` e as paradas `MOD-05`/`MOD-12`.
- [x] T053 [P] [US3] Criar `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-24-module-child-lock.groovy` com aquisição, dono e liberação do `lockFile`; paradas `MOD-07`/`MOD-08`.
- [x] T054 [P] [US3] Criar `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-25-module-child-journal.groovy` com abertura, leitura e estado do `journalFile`; journal órfão para `MOD-08`.
- [x] T055 [US3] Criar `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-26-module-child-copy.groovy` copiando a árvore do domínio e chamando os dois generators; conferir hash e disparar rollback em `MOD-04`/`MOD-06` (depende de T057 e T058).
- [x] T056 [P] [US3] Criar `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-27-module-child-cleanup.groovy` com a remoção segura do sandbox e a parada `MOD-09`.
- [x] T057 [P] [US3] Criar `src/main/resources/META-INF/archetype_post_generate_generators/generator-05-module-child-test-trees.groovy` com a função que copia `src/test/java` e `src/test/resources` para o pai.
- [x] T058 [P] [US3] Criar `src/main/resources/META-INF/archetype_post_generate_generators/generator-06-module-child-contract.groovy` com a função que copia o contrato para o pai.
- [x] T059 [US3] Atualizar `src/main/resources/META-INF/archetype_post_generate_body/body-19-module-reserved-handlers.groovy`: o handler do filho chama as seis funções e deixa de ser stub.
- [x] T060 [P] [US3] Atualizar `src/main/resources/META-INF/archetype_post_generate_body/body-09-module-child-paths.groovy`, `src/main/resources/META-INF/archetype_post_generate_body/body-15-module-child-inclusions.groovy` e `src/main/resources/META-INF/archetype_post_generate_body/body-16-module-sandbox-variables.groovy` para expor os caminhos, as inclusões e o sandbox usados pelas funções.
- [x] T061 [US3] Atualizar `README.md` para 72 fragmentos (19/23/6/24).
- [x] T062 [US3] Rodar `mvn -B clean install "-Darchetype.test.skip=true"`; corrigir as falhas em `src/` e `src/test/`.
- [x] T063 [US3] Checkpoint: confirmar caminho feliz, sandbox removido, lock/journal, preservação do lock alheio, rollback e os oito códigos ativos em `src/test/archetype-post-generate/DomainChildFlowTest.groovy`

**Checkpoint**: User Story 3 está funcional e testável isoladamente.

---

## Phase 6: User Story 4 - Fase 4 — Pacote, contrato e relatório do domínio-filho (Priority: P4)

**Goal**: o código copiado assume o pacote do pai, o contrato fica namespaced e o relatório final lista o que ainda é manual.

**Independent Test**: executar o filho, conferir o pacote de cada `.java`, o caminho e o `package` do contrato, as 21 classes e o relatório; injetar falha no ajuste e conferir o rollback.

### Tests for User Story 4 (write first; expect failure) ⚠️

- [x] T064 [P] [US4] Criar `src/test/archetype-post-generate/DomainChildContractTest.groovy` cobrindo as 21 classes, o caminho `contracts/<domínio>/contract.json`, o `package` e a falha injetada.
- [x] T065 [US4] Ligar `src/test/archetype-post-generate/DomainChildContractTest.groovy` em `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- [x] T066 [P] [US4] Atualizar `src/test/archetype-post-generate/CoverageRegistryTest.groovy` para os generators novos e a contagem de 74 fragmentos.

### Implementation for User Story 4

- [x] T067 [P] [US4] Criar `src/main/resources/META-INF/archetype_post_generate_generators/generator-07-module-child-package-rewrite.groovy` para reescrever `package` e `import` de todos os `.java` copiados para `<groupId do pai>.<domínio>`; falha dispara rollback.
- [x] T068 [P] [US4] Criar `src/main/resources/META-INF/archetype_post_generate_generators/generator-08-module-child-contract-package.groovy` para gravar `contractFile` em `src/test/resources/contracts/<domínio>/contract.json`, reescrever o `package` do contrato e remover o contrato antigo.
- [x] T069 [US4] Atualizar `src/main/resources/META-INF/archetype_post_generate_body/body-18-module-root-handler.groovy` e `src/main/resources/META-INF/archetype_post_generate_body/body-19-module-reserved-handlers.groovy` para o relatório com `targets`, `fileCount`, `contractPath`, `sandboxPath`, `lockRemoved`, `journalRemoved` e `manualSteps` de `data-model.md` `Relatório final`.
- [x] T070 [US4] Atualizar `src/main/resources/archetype-resources/src/test/java/__entity_package_name__/contract/ContractJson.java` para `CONTRACT_RESOURCE = "/contracts/<domínio>/contract.json"`.
- [x] T071 [US4] Atualizar `README.md` para 74 fragmentos (19/23/8/24).
- [x] T072 [US4] Rodar `mvn -B clean install "-Darchetype.test.skip=true"`; corrigir as falhas em `src/` e `src/test/`.
- [x] T073 [US4] Checkpoint: confirmar pacote do pai, contrato namespaced, 21 classes, falha injetada com rollback e tokens do relatório em `src/test/archetype-post-generate/DomainChildContractTest.groovy`

**Checkpoint**: User Story 4 está funcional e testável isoladamente.

---

## Phase 7: User Story 5 - Fase 5 — Procedimento de inferência e geração por tipo (Priority: P5)

**Goal**: o procedimento infere `moduleType`, valida antes do Maven, monta o comando com as coordenadas do pai, executa o filho a partir da raiz do pai e verifica com `mvn -q test-compile`.

**Independent Test**: ler os 29 arquivos do procedimento, conferir tokens e contagens, rodar `ProcedureContractTest` e `HardStopContractTest`.

### Tests for User Story 5 (write first; expect failure) ⚠️

- [x] T074 [P] [US5] Atualizar `src/test/archetype-post-generate/ProcedureContractTest.groovy` para `moduleType`, os seis valores, `archetype-sandbox-`, `edaModuleType`, `contracts/<domínio>/contract.json`, `package`, `-DmoduleType`, `mvn -q test-compile`, `spring-boot-starter-test`/H2 e `projectRoot`.
- [x] T075 [P] [US5] Atualizar `src/test/archetype-post-generate/HardStopContractTest.groovy` para manter os 18 códigos de parada dura e os 29 arquivos.
- [x] T076 [P] [US5] Atualizar `src/test/archetype-post-generate/CatalogSyncContractTest.groovy` para a décima linha crítica (`moduleType`): 3 literais e 7 descritivas.

### Implementation for User Story 5

- [x] T077 [P] [US5] Atualizar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/03-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md` para a ramificação `domain-root`/`domain-child`, `moduleType` e a exigência do diretório do pai, seguindo a heurística de FR-015.
- [x] T078 [P] [US5] Atualizar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/04-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md` com `-DmoduleType` e as coordenadas do pai.
- [x] T079 [P] [US5] Atualizar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/05-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md` para executar o filho a partir da raiz do pai, usar `projectRoot` e abortar com `MOD-01`.
- [x] T080 [P] [US5] Atualizar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/06-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md` para `mvn -q test-compile` no filho e `mvn clean compile` no root.
- [x] T081 [P] [US5] Atualizar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/07-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md` com o relatório do filho e os passos manuais.
- [x] T082 [P] [US5] Atualizar `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md` com `moduleType` na precedência e na allowlist.
- [x] T083 [P] [US5] Atualizar `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md` com a linha de `moduleType` na tabela crítica.
- [x] T084 [P] [US5] Atualizar `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md` com o caminho namespaced do contrato.
- [x] T085 [US5] Rodar `mvn -B clean install "-Darchetype.test.skip=true"`; corrigir as falhas e conferir 29 arquivos (23 Markdown e 6 JSON na distribuição 2/7/10/6/4) em `src/main/resources/llm-maven-flags-inference/`
- [x] T086 [US5] Checkpoint: confirmar tokens, 18 hard stops, `projectRoot`, `MOD-01`, `mvn -q test-compile` e `mvn clean compile` em `src/main/resources/llm-maven-flags-inference/`

**Checkpoint**: User Story 5 está funcional e testável isoladamente.

---

## Phase 8: User Story 6 - Fase 6 — Contrato público e aceite ponta a ponta (Priority: P6)

**Goal**: o README publica a modulação e os cenários E/F provam o fluxo completo e os abortos.

**Independent Test**: ler a seção nova, conferir as contagens, rodar `ReadmeConsistencyTest`, o cenário E com `mvn -q test` no pai e o cenário F com as cinco mensagens.

### Tests for User Story 6 (write first; expect failure) ⚠️

- [x] T087 [P] [US6] Atualizar `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` com os checks da seção "Modulação de Domínio", dos seis valores e das contagens 30/45/74/15/96/29.

### Implementation for User Story 6

- [x] T088 [US6] Adicionar a seção "Modulação de Domínio" em `README.md` com os seis valores, o marcador do pai, o sandbox, as quatro inclusões, o contrato namespaced, o rollback, o lock, o journal, os tipos reservados, a conexão manual, o schema do banco e a exigência de testes no pai.
- [x] T089 [US6] Publicar em `README.md` as contagens 30 flags, 45 entidades, 74 fragmentos (19/23/8/24), 15 filesets, 96 templates e 29 arquivos de procedimento.
- [x] T090 [US6] Adicionar a linha `moduleType` na tabela de flags e a aresta `edaModuleType do pai → moduleType → targetDir` no grafo de `README.md`.
- [x] T091 [US6] Adicionar os cenários E (raiz + filho + `mvn -q test` no pai) e F (`MOD-01`, `MOD-04`, `MOD-10`, `MOD-11`, `MOD-12`) em `README.md`.
- [x] T092 [US6] Corrigir o texto da allowlist de inferência em `README.md`.
- [x] T093 [US6] Rodar `mvn -B clean install "-Darchetype.test.skip=true"` e o `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy`; corrigir as falhas em `README.md` e validar os cenários E/F.
- [x] T094 [US6] Checkpoint: confirmar a seção, as contagens, os cenários E/F e a busca vazia pelo texto antigo da allowlist em `README.md`

**Checkpoint**: User Story 6 está funcional e testável isoladamente.

---

## Phase 9: Polish & Cross-Cutting Concerns

**Purpose**: validação final e reconciliação.

- [x] T095 Rodar a bateria completa: `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"` usando `pom.xml` e `.github/workflows/ci.yml`
- [x] T096 [P] Fazer uma checagem somente leitura de contagens, tokens, caminhos e textos antigos em `src/`, `README.md` e `specs/026-monolith-modular-domain-modulation-support/`.
- [x] T097 Executar os cenários Q1 a Q6 de `specs/026-monolith-modular-domain-modulation-support/quickstart.md` e registrar os resultados.
- [x] T098 Reconciliar `research.md`, `data-model.md` e `contracts/` se alguma decisão de implementação tiver mudado; não alterar o escopo.
- [x] T099 Revisar o Constitution Check e o `Complexity Tracking` de `specs/026-monolith-modular-domain-modulation-support/plan.md`; confirmar que não há violação.
- [x] T100 Validar o formato de todas as tarefas, os checkpoints e o `PHASE-MAP v1`; corrigir IDs, rótulos `[P]`/`[USn]` e caminhos em `specs/026-monolith-modular-domain-modulation-support/tasks.md`

**Checkpoint**: a feature está pronta para a validação final e para o fechamento.

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: sem dependência.
- **Foundational (Phase 2)**: depende de Setup; bloqueia todas as user stories.
- **US1 (Phase 3)**: depende de Foundational; é o MVP.
- **US2 (Phase 4)**: depende de US1.
- **US3 (Phase 5)**: depende de US2.
- **US4 (Phase 6)**: depende de US3.
- **US5 (Phase 7)**: depende de US4.
- **US6 (Phase 8)**: depende de US5.
- **Polish (Phase 9)**: depende de US1 a US6.

### User Story Dependencies

- **US1 (P1)**: sem dependência de outra user story.
- **US2 (P2)**: depende de US1.
- **US3 (P3)**: depende de US2.
- **US4 (P4)**: depende de US3.
- **US5 (P5)**: depende de US4.
- **US6 (P6)**: depende de US5.
- As user stories são sequenciais por causa do `DEPENDS ON` do PHASE-MAP; não trate as histórias como paralelas.

### Within Each User Story

- Testes antes da implementação; confirme que o teste falha.
- Dados e variáveis antes dos handlers.
- Funções de validação antes da cópia.
- Na US3, T055 depende de T057 e T058; crie os generators antes da cópia.
- Cópia antes do ajuste de pacote/contrato.
- Relatório depois do handler.
- Checkpoint antes da próxima user story.

### Parallel Opportunities

- Setup: T001 a T003 são leitura; podem ser feitas em sequência curta.
- US1: T006, T008 a T013, T015 e T016 tocam arquivos diferentes e podem ser paralelos; T007 depende de T006; T017/T018 são sequenciais; T019/T020 podem ser paralelos.
- US2: T024, T026 a T029 e T030 a T037 tocam arquivos diferentes e podem ser paralelos; T038/T039/T042/T043/T044 são sequenciais.
- US3: T048 e T050 podem ser paralelos; T051 a T054, T056 a T058 e T060 podem ser paralelos; T055/T059 são sequenciais.
- US4: T064 e T066 podem ser paralelos; T067/T068 podem ser paralelos; T069/T070 são sequenciais.
- US5: T074 a T084 podem ser paralelos por arquivo; T085 depende de todos.
- US6: as tarefas de README (T088 a T092) mexem no mesmo arquivo; faça em sequência. T087 pode ser escrita antes; T093 depende de todas.
- Polish: T096 pode rodar em paralelo com a leitura de T095; T095/T097/T098/T099/T100 são sequenciais.

---

## Parallel Example: User Story 2

```text
T030 body-08-module-type-variables.groovy
T031 body-09-module-child-paths.groovy
T032 body-15-module-child-inclusions.groovy
T033 body-16-module-sandbox-variables.groovy
T034 variables-37-module_type.groovy
T035 variables-38-module_child_paths.groovy
T036 variables-39-module_child_inclusions.groovy
T037 variables-40-module_sandbox.groovy
```

## Parallel Example: User Story 3

```text
T051 snippet-22-module-child-parent.groovy
T052 snippet-23-module-child-sandbox.groovy
T053 snippet-24-module-child-lock.groovy
T054 snippet-25-module-child-journal.groovy
T056 snippet-27-module-child-cleanup.groovy
T057 generator-05-module-child-test-trees.groovy
T058 generator-06-module-child-contract.groovy
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup.
2. Complete Phase 2: Foundational.
3. Complete Phase 3: US1.
4. **STOP and VALIDATE**: gerar a fixture `basic`, conferir marcador/varredura, contar 30 flags/45 entidades e rodar as 24 fixtures.
5. O MVP é a Fase 1; não avance sem o checkpoint.

### Incremental Delivery

1. US1: catálogo e root (MVP).
2. US2: despacho por tipo.
3. US3: sandbox, cópia, lock, journal, rollback e limpeza.
4. US4: pacote, contrato e relatório.
5. US5: procedimento.
6. US6: README e cenários E/F.
7. Polish: bateria completa, quickstart e reconciliação.

### Sequential Strategy

As user stories têm dependência declarada no PHASE-MAP. A ordem é US1 → US2 → US3 → US4 → US5 → US6. Não abra fases futuras antes do checkpoint da fase atual.

---

## Notes

- `[P]` só vale para arquivos diferentes e sem dependência de tarefa incompleta.
- `[USn]` só aparece nas fases de user story.
- Não leia nem use um `tasks.md` anterior; este é o primeiro.
- Não altere `target/`; ele é gerado pelo build.
- Não rode comandos git; o fluxo do projeto não versiona automaticamente nesta etapa.
- Use `mvn -B clean install "-Darchetype.test.skip=true"` antes de diagnosticar cache do archetype (Princípio VI da constitution).
- Os caminhos de contrato e os campos restritos vêm de `data-model.md` e `contracts/`; não invente nomes.
- Os testes citados no PHASE-MAP são o contrato; se uma suíte não existir, crie-a na fase indicada.
- Commit não faz parte destas tarefas; o fechamento é feito pelo fluxo do projeto.

---

## Phase 10: Convergence

- [x] T101 Excluir `config/**` da copia do dominio para o pai per FR-005 (contradicts)
- [x] T102 Executar os cenarios E e F ponta a ponta com o arquetipo instalado e registrar o resultado per SC-007, SC-008 (partial)
- [x] T103 Estender a conferencia de hash as arvores de teste e ao contrato per FR-006 (partial)

---

## Phase 11: Convergence

- [x] T104 Registrar o hash e o resultado de cada entrada do journal per FR-007 (partial)
- [x] T105 Reconciliar o contrato e o README com a exclusao dos recursos de identidade do filho per FR-004 (contradicts)