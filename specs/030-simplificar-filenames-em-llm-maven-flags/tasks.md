# Tasks: Nomes Curtos para as Quatro Referências Normativas do Procedimento Empacotado

**Input**: Design documents from `/specs/030-simplificar-filenames-em-llm-maven-flags/`

**Prerequisites**: `plan.md`, `spec.md`, `research.md`, `data-model.md`, `contracts/rename-manifest.md`, `quickstart.md`

**Tests**: A Fase 1 atualiza 12 linhas nas três suítes de contrato existentes; as Fases 2, 3 e 4 não criam testes novos. Não há TDD nesta feature.

**Organization**: As tarefas são agrupadas por user story para que cada fase possa ser implementada, testada e validada isoladamente.

**Nota**: A spec proíbe rotular a Fase 1 como MVP. Não use o rótulo MVP na Phase 3.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: tarefa paralelizável; arquivos diferentes e sem dependência de tarefa incompleta.
- **[Story]**: user story da tarefa; use `[US1]`, `[US2]`, `[US3]` ou `[US4]` somente nas fases de user story.
- **Description**: ação clara com caminho exato de arquivo.

## Path Conventions

- Procedimento: `src/main/resources/llm-maven-flags-inference/`
- Suítes de contrato: `src/test/archetype-post-generate/`
- Specs históricas: `specs/017-recompose-procedure-files/` e `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/`
- Artefatos da feature: `specs/030-simplificar-filenames-em-llm-maven-flags/`

## PHASE-MAP v1

MODE: PHASED

| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Renomear os arquivos e atualizar mapa e testes | US1 | P1 | Phase 3 | — | Atualizar as três suítes de contrato existentes |
| Fase 2 | Atualizar as mensagens de parada | US2 | P2 | Phase 4 | Fase 1 | Sem testes novos |
| Fase 3 | Atualizar as referências cruzadas do procedimento | US3 | P3 | Phase 5 | Fase 1, Fase 2 | Sem testes novos |
| Fase 4 | Atualizar as referências históricas em specs | US4 | P4 | Phase 6 | Fase 1, Fase 2, Fase 3 | Sem testes novos |

FASEAMENTO: DETECTADO (4 fases, via plano (tabela))

## Como executar por fase da feature

Caminho canônico: `/speckit-gen/implement` (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement` Implemente somente a Phase 3: User Story 1 - Fase 1 — Renomear os arquivos e atualizar mapa e testes. Não execute as demais.

- Fase 2:
  `/speckit.implement` Implemente somente a Phase 4: User Story 2 - Fase 2 — Atualizar as mensagens de parada. Requer Fase 1. Não execute as demais.

- Fase 3:
  `/speckit.implement` Implemente somente a Phase 5: User Story 3 - Fase 3 — Atualizar as referências cruzadas do procedimento. Requer Fase 1, Fase 2. Não execute as demais.

- Fase 4:
  `/speckit.implement` Implemente somente a Phase 6: User Story 4 - Fase 4 — Atualizar as referências históricas em specs. Requer Fase 1, Fase 2, Fase 3. Não execute as demais.

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Confirmar o baseline e o inventário antes das edições.

- [X] T001 Executar `mvn clean test` a partir da raiz do repositório (`pom.xml`) e registrar o baseline verde.
- [X] T002 Conferir no mapa `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md` os 30 arquivos, 24 Markdown, 6 JSON, 20 documentos e a distribuição 2/8/10/6/4.
- [X] T003 Conferir as três suítes `src/test/archetype-post-generate/BuildArtifactsTest.groovy`, `src/test/archetype-post-generate/PathRenameContractTest.groovy` e `src/test/archetype-post-generate/HardStopContractTest.groovy`.

**Checkpoint**: Baseline e inventário conhecidos; a Fase 2 pode começar.

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Fixar o contrato da renomeação antes de qualquer user story.

**⚠️ CRITICAL**: nenhuma user story começa antes desta fase.

- [X] T004 Ler `specs/030-simplificar-filenames-em-llm-maven-flags/contracts/rename-manifest.md` e `specs/030-simplificar-filenames-em-llm-maven-flags/data-model.md`; confirmar os quatro pares de nomes, os comprimentos 37/38/40/43 e o corte de 40% a 51%.
- [X] T005 Conferir que os quatro nomes novos não existem em `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/` antes de renomear.
- [X] T006 Conferir no mapa `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md` as posições 27 a 30 e a linha que cita A3 na regra de falha; registrar que o mapa é a única fonte do inventário e da ordem.
- [X] T007 Conferir em `specs/030-simplificar-filenames-em-llm-maven-flags/data-model.md` as contagens 5 linhas do mapa, 18 linhas da A2, 24 linhas em 20 arquivos, 12 linhas em 3 suítes e 28 linhas em 9 specs.
- [X] T008 Confirmar em `specs/030-simplificar-filenames-em-llm-maven-flags/plan.md` e `specs/030-simplificar-filenames-em-llm-maven-flags/quickstart.md` que o install final usa `mvn clean install -Darchetype.test.skip=true` e que as fixtures de integração não são executadas.

**Checkpoint**: Contrato, contagens e comandos conhecidos; as user stories podem começar.

---

## Phase 3: User Story 1 - Fase 1 — Renomear os arquivos e atualizar mapa e testes (Priority: P1)

**Goal**: Encurtar os quatro nomes e manter o inventário e os testes de contrato coerentes.

**Independent Test**: listar a quinta subpasta e conferir os quatro caminhos novos e a ausência dos antigos; medir os comprimentos; ler o mapa e conferir as 5 linhas; executar as três suítes; contar 30 arquivos e a distribuição 2/8/10/6/4.

### Implementation for User Story 1

- [X] T009 [P] [US1] Renomear `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/01-definir-o-vocabulario-controlado-das-mensagens-de-parada.md` para `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`.
- [X] T010 [P] [US1] Renomear `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md` para `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`.
- [X] T011 [P] [US1] Renomear `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md` para `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md`.
- [X] T012 [P] [US1] Renomear `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md` para `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`.
- [X] T013 [US1] Atualizar as 5 linhas do mapa em `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`: quatro entradas do inventário nas posições 27 a 30 e a linha que cita A3 na regra de falha; usar `data-model.md` `MapEntry.caminho`.
- [X] T014 [P] [US1] Atualizar as 4 linhas de `src/test/archetype-post-generate/BuildArtifactsTest.groovy` com os quatro caminhos novos.
- [X] T015 [P] [US1] Atualizar as 4 linhas de `src/test/archetype-post-generate/PathRenameContractTest.groovy` com os quatro caminhos novos.
- [X] T016 [P] [US1] Atualizar as 4 linhas de `src/test/archetype-post-generate/HardStopContractTest.groovy` com os caminhos novos de A1 e A2.
- [X] T017 [US1] Verificar em `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/` os quatro nomes novos, a ausência dos antigos, os comprimentos 37/38/40/43 e a distribuição 2/8/10/6/4.
- [X] T018 [US1] Executar `mvn clean test` a partir da raiz (`pom.xml`) e confirmar as três suítes de contrato verdes.
- [X] T019 [US1] Procurar os quatro nomes antigos em `src/test/` e confirmar zero ocorrências.

**Checkpoint**: Fase 1 completa; caminhos, mapa e testes coerentes.

---

## Phase 4: User Story 2 - Fase 2 — Atualizar as mensagens de parada (Priority: P2)

**Goal**: Atualizar as 18 referências ao dicionário A1 nas mensagens de parada.

**Independent Test**: contar as 18 linhas `Dicionário` de A2; conferir o caminho novo nas 18 e o antigo em zero; contar 18 códigos e 18 mensagens; comparar o restante do conteúdo.

### Implementation for User Story 2

- [ ] T020 [US2] Substituir o caminho antigo de A1 pelo novo nas 18 linhas `Dicionário` de `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; preservar 18 códigos, 18 mensagens, campos, exemplos e opções; usar `data-model.md` `StopDictionaryLine.linha_dicionario`.
- [ ] T021 [US2] Verificar em `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md` 18 ocorrências do caminho novo de A1, zero do antigo, 18 códigos e 18 mensagens; comparar o restante do conteúdo.
- [ ] T022 [US2] Executar `mvn clean test` a partir da raiz (`pom.xml`) e confirmar as suítes existentes verdes, sem criar teste novo.

**Checkpoint**: Fase 2 completa; A2 aponta para o dicionário novo.

---

## Phase 5: User Story 3 - Fase 3 — Atualizar as referências cruzadas do procedimento (Priority: P3)

**Goal**: Atualizar as 24 referências cruzadas em 20 arquivos do procedimento.

**Independent Test**: procurar os quatro nomes antigos nos 20 arquivos e obter zero; contar 24 linhas com os nomes novos; confirmar 30 arquivos e a distribuição 2/8/10/6/4.

### Implementation for User Story 3

- [ ] T023 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md`; atualizar 2 linhas e preservar o restante.
- [ ] T024 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/01-definir-o-papel-do-agente-e-as-restricoes-de-interpretacao-e-execucao.md`; atualizar 1 linha.
- [ ] T025 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md`; atualizar 2 linhas.
- [ ] T026 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md`; atualizar 1 linha.
- [ ] T027 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md`; atualizar 1 linha.
- [ ] T028 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/05-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md`; atualizar 1 linha.
- [ ] T029 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/06-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md`; atualizar 1 linha.
- [ ] T030 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md`; atualizar 1 linha.
- [ ] T031 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/08-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md`; atualizar 1 linha.
- [ ] T032 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md`; atualizar 1 linha.
- [ ] T033 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md`; atualizar 1 linha.
- [ ] T034 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md`; atualizar 1 linha.
- [ ] T035 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md`; atualizar 1 linha.
- [ ] T036 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md`; atualizar 1 linha.
- [ ] T037 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md`; atualizar 1 linha.
- [ ] T038 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md`; atualizar 1 linha.
- [ ] T039 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md`; atualizar 2 linhas.
- [ ] T040 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md`; atualizar 2 linhas.
- [ ] T041 [P] [US3] Substituir os quatro caminhos antigos pelos novos em `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md`; atualizar 1 linha.
- [ ] T042 [P] [US3] Substituir os quatro caminhos antigos pelos novos na linha de consumidores de `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`; atualizar 1 linha.
- [ ] T043 [US3] Procurar os quatro nomes antigos nos 20 arquivos listados em `specs/030-simplificar-filenames-em-llm-maven-flags/data-model.md`; confirmar zero ocorrências, 24 linhas com nomes novos, 30 arquivos e a distribuição 2/8/10/6/4.
- [ ] T044 [US3] Executar `mvn clean test` a partir da raiz (`pom.xml`) e confirmar as suítes verdes, sem criar teste novo.

**Checkpoint**: Fase 3 completa; 20 arquivos e 24 linhas coerentes.

---

## Phase 6: User Story 4 - Fase 4 — Atualizar as referências históricas em specs (Priority: P4)

**Goal**: Atualizar as 28 referências em 9 arquivos de specs.

**Independent Test**: procurar os quatro nomes antigos nos 9 arquivos e obter zero; contar 28 linhas com os nomes novos; executar `mvn clean test` e `mvn clean install -Darchetype.test.skip=true`; conferir o JAR instalado.

### Implementation for User Story 4

- [ ] T045 [P] [US4] Substituir os quatro caminhos antigos pelos novos em `specs/017-recompose-procedure-files/plan.md`; atualizar 8 linhas e preservar o restante.
- [ ] T046 [P] [US4] Substituir os quatro caminhos antigos pelos novos em `specs/017-recompose-procedure-files/spec.md`; atualizar 4 linhas e preservar o restante.
- [ ] T047 [P] [US4] Substituir os quatro caminhos antigos pelos novos em `specs/017-recompose-procedure-files/tasks.md`; atualizar 4 linhas e preservar o restante.
- [ ] T048 [P] [US4] Substituir os quatro caminhos antigos pelos novos em `specs/017-recompose-procedure-files/contracts/prompt-interface.md`; atualizar 1 linha.
- [ ] T049 [P] [US4] Substituir os quatro caminhos antigos pelos novos em `specs/017-recompose-procedure-files/contracts/procedure-inventory.md`; atualizar 4 linhas.
- [ ] T050 [P] [US4] Substituir os quatro caminhos antigos pelos novos em `specs/017-recompose-procedure-files/_gen/speckit-gen-specify.md`; atualizar 4 linhas.
- [ ] T051 [P] [US4] Substituir os quatro caminhos antigos pelos novos em `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/plan.md`; atualizar 1 linha.
- [ ] T052 [P] [US4] Substituir os quatro caminhos antigos pelos novos em `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/tasks.md`; atualizar 1 linha.
- [ ] T053 [P] [US4] Substituir os quatro caminhos antigos pelos novos em `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/contracts/mapa-procedimento.md`; atualizar 1 linha.
- [ ] T054 [US4] Procurar os quatro nomes antigos nos 9 arquivos de `specs/017-recompose-procedure-files/` e `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/`; confirmar zero ocorrências e 28 linhas com nomes novos; usar `data-model.md` `HistoricalSpecReference.linhas`.
- [ ] T055 [US4] Executar `mvn clean test` a partir da raiz (`pom.xml`) e confirmar o build de contrato verde.
- [ ] T056 [US4] Executar `mvn clean install -Darchetype.test.skip=true` a partir da raiz (`pom.xml`); não executar `mvn clean integration-test`.
- [ ] T057 [US4] Inspecionar o JAR instalado em `$env:USERPROFILE\.m2\repository\com\eda-archetype\eda-archetype` e confirmar os quatro caminhos novos e zero nomes antigos.

**Checkpoint**: Fase 4 completa; specs, build e JAR coerentes.

---

## Phase 7: Polish & Cross-Cutting Concerns

**Purpose**: Validação final do trajeto e das restrições de escopo.

- [ ] T058 [P] Confirmar que `README.md` não foi alterado e que não cita os nomes dos arquivos renomeados.
- [ ] T059 [P] Confirmar que `graphify-out/` e `target/` não foram editados.
- [ ] T060 [P] Confirmar que nenhuma fixture de integração de `src/test/resources/projects/` foi executada e que `mvn clean integration-test` não entrou no fluxo.
- [ ] T061 [P] Confirmar em `src/main/resources/llm-maven-flags-inference/` as outras 26 unidades intactas e as contagens 30/24/6/20/2/8/10/6/4.
- [ ] T062 [P] Confirmar que nenhum redirect, atalho ou cópia de compatibilidade foi criado em `src/main/resources/llm-maven-flags-inference/`.
- [ ] T063 Executar a validação de `specs/030-simplificar-filenames-em-llm-maven-flags/quickstart.md` do início ao fim.
- [ ] T064 Procurar os quatro nomes antigos no mapa, na A2, nos 20 arquivos, nas 3 suítes e nos 9 arquivos de specs em `src/main/resources/llm-maven-flags-inference/` e `specs/`; confirmar zero, exceto na tabela de mapeamento da `spec.md` e nos registros `_gen`.
- [ ] T065 Revisar `src/main/resources/META-INF/`, `src/main/groovy/` e `src/main/resources/archetype-resources/` para confirmar que catálogo, templates, pós-processador e comportamento de geração não mudaram.

**Checkpoint**: Trajeto consistente e escopo preservado.

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: sem dependência; pode começar imediatamente.
- **Foundational (Phase 2)**: depende de Setup; bloqueia todas as user stories.
- **User Stories (Phase 3+)**: dependem de Foundational e das dependências da tabela PHASE-MAP.
- **Polish (Phase 7)**: depende de todas as fases de feature.

### User Story Dependencies

- **User Story 1 (P1)**: começa após Foundational; não depende de outra user story.
- **User Story 2 (P2)**: começa após Foundational e a Fase 1.
- **User Story 3 (P3)**: começa após Foundational e as Fases 1 e 2.
- **User Story 4 (P4)**: começa após Foundational e as Fases 1, 2 e 3.

### Within Each User Story

- Fase 1: renomear os quatro arquivos antes de atualizar o mapa; as três suítes podem ser atualizadas em paralelo; o build vem depois.
- Fase 2: atualizar as 18 linhas da A2 antes de contar e comparar.
- Fase 3: as 20 atualizações de arquivos podem rodar em paralelo; a busca e o build vêm depois.
- Fase 4: as 9 atualizações de specs podem rodar em paralelo; a busca, o build, o install e o JAR vêm depois.

### Parallel Opportunities

- Fase 1: T009, T010, T011 e T012 em paralelo; T014, T015 e T016 em paralelo.
- Fase 3: T023 a T042 em paralelo, pois são arquivos diferentes.
- Fase 4: T045 a T053 em paralelo, pois são arquivos diferentes.
- Polish: T058 a T062 em paralelo.

### Tests

- Fase 1: 12 linhas em 3 suítes existentes; 4 linhas por suíte.
- Fases 2, 3 e 4: sem testes novos.
- Não há TDD nesta feature.

---

## Parallel Example: User Story 1

```text
T009 [P] [US1] Renomear A1 para 01-vocabulario-tecnico-das-paradas.md
T010 [P] [US1] Renomear A2 para 02-catalogo-de-paradas-obrigatorias.md
T011 [P] [US1] Renomear A3 para 03-arquivos-exigidos-para-integridade.md
T012 [P] [US1] Renomear A4 para 04-politicas-e-seguranca-do-procedimento.md
```

## Parallel Example: User Story 3

```text
T023 [P] [US3] Atualizar 01-inicializacao/00
T024 [P] [US3] Atualizar 02-procedimento-do-agente/01
T025 [P] [US3] Atualizar 02-procedimento-do-agente/02
...
T042 [P] [US3] Atualizar 05-referencias-normativas-do-procedimento/01
```

## Parallel Example: User Story 4

```text
T045 [P] [US4] Atualizar specs/017-recompose-procedure-files/plan.md
T046 [P] [US4] Atualizar specs/017-recompose-procedure-files/spec.md
T047 [P] [US4] Atualizar specs/017-recompose-procedure-files/tasks.md
...
T053 [P] [US4] Atualizar specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/contracts/mapa-procedimento.md
```

---

## Implementation Strategy

### Primeira fatia (Fase 1)

1. Complete Phase 1: Setup.
2. Complete Phase 2: Foundational.
3. Complete Phase 3: User Story 1.
4. Pare e valide a Fase 1 isoladamente.

### Entrega incremental

1. Complete Setup + Foundational → base pronta.
2. Adicione a Fase 1 → valide os arquivos, o mapa e as suítes.
3. Adicione a Fase 2 → valide as 18 mensagens de parada.
4. Adicione a Fase 3 → valide as 24 referências em 20 arquivos.
5. Adicione a Fase 4 → valide as 28 referências em 9 specs, o build e o JAR.
6. Finalize com Polish.

### Estratégia paralela

- A Fase 1 pode paralelizar os quatro renames e as três suítes.
- A Fase 3 pode paralelizar os 20 arquivos.
- A Fase 4 pode paralelizar os 9 arquivos de specs.
- As fases seguem a ordem de dependência da tabela PHASE-MAP.

---

## Notes

- `[P]` indica tarefas em arquivos diferentes, sem dependência de tarefa incompleta.
- `[USn]` liga a tarefa à user story.
- Cada user story tem um teste independente descrito na fase.
- Não use o rótulo MVP na Phase 3; a spec proíbe declarar a Fase 1 como MVP.
- Não edite `README.md`, `graphify-out/`, `target/`, os 6 JSON de `04-templates-de-contrato/` nem as outras 26 unidades.
- Não execute `mvn clean integration-test`.
- A tabela de mapeamento da `spec.md` e os registros `_gen` podem citar nomes antigos; não os trate como referências operacionais.
- Use caminhos exatos e preserve o conteúdo normativo; apenas tokens de caminho mudam.

Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Spec | Especificação da feature. | Contexto |
| Plan | Plano técnico da feature. | Contexto |
| Tasks | Lista de tarefas da feature. | Contexto |
| Fase | Etapa fechada da entrega, com resultado próprio. | PHASE-MAP |
| User story | História de usuário; por exemplo, US1. | PHASE-MAP |
| Prioridade | Ordem de importância; P1 é a mais alta. | PHASE-MAP |
| Phase | Fase de tarefa do SpecKit; por exemplo, Phase 3. | PHASE-MAP |
| PHASE-MAP | Tabela que liga cada fase da feature a uma fase de tarefa. | PHASE-MAP |
| Setup | Fase de preparação do projeto. | Phase 1 |
| Foundational | Fase de base que bloqueia as user stories. | Phase 2 |
| Polish | Fase final de acabamento. | Phase 7 |
| Task | Tarefa; unidade de trabalho do tasks.md. | Todas as fases |
| [P] | Marca de tarefa paralelizável. | Tarefas |
| [USn] | Marca que liga a tarefa à user story n. | Tarefas |
| Checkpoint | Ponto de parada para validar uma fase. | Fases |
| TDD | Test-driven development; escrever o teste antes do código. | Tests |
| Teste | Verificação automática de um comportamento esperado. | Tests |
| Suíte | Conjunto de testes. | Tests |
| Fixture | Cenário de geração usado nos testes de integração. | Phase 7 |
| Build | Processo de compilar, testar e empacotar. | Phase 1 |
| Maven | Ferramenta que compila, testa e empacota o projeto. | Phase 1 |
| JAR | Arquivo empacotado que reúne o archetype e o procedimento. | Phase 6 |
| Groovy | Linguagem de script que roda na plataforma Java. | Phase 1 |
| JUnit | Biblioteca de testes para Java. | Phase 1 |
| Runner | Programa que executa as suítes. | Phase 1 |
| Lint | Análise automática de estilo e erros simples. | Phase 1 |
| CI | Integração contínua; execução automática dos testes a cada mudança. | Phase 1 |
| Markdown | Formato de texto simples com marcações leves. | Phase 1 |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Phase 1 |
| Contrato | JSON que descreve a entidade e os campos. | Phase 2 |
| Inventário | Lista completa e ordenada dos arquivos do procedimento. | Phase 2 |
| Trajeto | Conjunto de arquivos que citam os nomes do procedimento. | Phase 7 |
| Procedimento empacotado | Conjunto de instruções que o agente de código lê do JAR. | Contexto |
| Archetype | Molde que gera projetos de aplicação a partir de um modelo. | Contexto |
| Agente de código | Programa que lê o procedimento e executa a geração. | Contexto |
| Baseline | Estado atual dos testes antes da mudança. | Phase 1 |
| Template | Modelo de texto usado como base para gerar outro texto. | Phase 2 |
| Implement | Comando que executa as tarefas; por exemplo, `/speckit.implement`. | Como executar |

---

## Phase 8: Convergence

- [ ] T066 [US2] Concluir a Fase 2: executar a tarefa T020 e substituir o caminho antigo de A1 pelo novo nas 18 linhas `Dicionário` de `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; validar 18 ocorrências novas, zero antigas, 18 códigos e 18 mensagens per FR-010 (missing).
- [ ] T067 [US3] Concluir a Fase 3: executar as tarefas T023 a T042 e atualizar as 24 linhas de referências cruzadas nos 20 arquivos de `src/main/resources/llm-maven-flags-inference/`; confirmar zero nomes antigos per FR-011 (missing).
- [ ] T068 [US4] Concluir a Fase 4: executar as tarefas T045 a T053 e atualizar as 28 linhas nos 9 arquivos de `specs/017-recompose-procedure-files/` e `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/`; confirmar zero nomes antigos per FR-013 (missing).
- [ ] T069 Concluir o Polish: executar as tarefas T058 a T065, validar `specs/030-simplificar-filenames-em-llm-maven-flags/quickstart.md`, confirmar README/`graphify-out/`/`target/` intactos e nenhuma fixture executada, instalar o JAR com `mvn clean install -Darchetype.test.skip=true` em `$env:USERPROFILE\.m2\repository\com\eda-archetype\eda-archetype` e conferir quatro caminhos novos e zero antigos per FR-019, SC-010 e SC-012 (partial).