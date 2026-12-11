# Tasks: 027 — Individualização da Responsabilidade de Modulação no Pré-Processamento

**Input**: Design documents from `/specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/`

**Prerequisites**: plan.md (required), spec.md (required), research.md, data-model.md, contracts/, quickstart.md

**Tests**: a coluna Testes do PHASE-MAP pede "Atualizar suítes existentes" nas fases 1 e 3. Não há TDD novo; as tarefas de teste atualizam as suítes de contrato existentes.

**Organization**: tarefas agrupadas por user story para implementação e teste independentes.

## Mapa de fases do SpecKit pleno

```text
PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Procedimento com dono único de modulação e build no estado da base | US1 | P1 | Phase 3 | — | Atualizar suítes existentes |
| Fase 2 | README: estrutura, linha do tempo e glossário | US2 | P2 | Phase 4 | Fase 1 | Não informado |
| Fase 3 | README: pasta de prompts e seção de modulação | US3 | P3 | Phase 5 | Fase 2 | Atualizar suítes existentes |
| Fase 4 | README: flags, allowlist e grafo | US4 | P4 | Phase 6 | Fase 3 | Não informado |
| Fase 5 | README: build e sanity check | US5 | P5 | Phase 7 | Fase 4 | Não informado |
```

### Como executar por fase da feature

- Fase 1: `/speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Procedimento com dono único de modulação e build no estado da base. Não execute as demais.`
- Fase 2: `/speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — README: estrutura, linha do tempo e glossário. Requer Fase 1. Não execute as demais.`
- Fase 3: `/speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — README: pasta de prompts e seção de modulação. Requer Fase 2. Não execute as demais.`
- Fase 4: `/speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — README: flags, allowlist e grafo. Requer Fase 3. Não execute as demais.`
- Fase 5: `/speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — README: build e sanity check. Requer Fase 4. Não execute as demais.`

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: registrar a linha de base antes de qualquer edição

- [X] T001 [P] Registrar a linha de base das suítes com `mvn -B test` e anotar os nomes das 9 suítes que já falham
- [X] T002 [P] Confirmar a árvore atual do procedimento em `src/main/resources/llm-maven-flags-inference/`: 29 arquivos, 23 Markdown, 6 JSON e distribuição 2/7/10/6/4

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: o mapa é a única fonte do inventário e da ordem; nada depois dele é confiável sem esta atualização

**⚠️ CRITICAL**: nenhuma fase de user story começa antes desta tarefa

- [X] T003 Atualizar `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`: 30 arquivos, 24 Markdown, 6 JSON, 20 documentos, distribuição 2/8/10/6/4, incluindo o novo prompt como entrada 7 e deslocando as seguintes

**Checkpoint**: o mapa aponta para um estado que ainda não existe; as fases seguintes o materializam

---

## Phase 3: User Story 1 - Fase 1 — Procedimento com dono único de modulação e build no estado da base (Priority: P1)

**Goal**: criar o prompt dedicado de modulação, renumerar a pasta 02 e propagar o estado `modulo_resolvido`

**Independent Test**: `mvn -B test "-Dtest=ProcedureContractTest"` conta 18 prompts, os 5 campos de cabeçalho e a distribuição 2/8/10/6/4; a árvore tem 30/24/6

### Tests for User Story 1

- [X] T004 [US1] Atualizar `src/test/archetype-post-generate/ProcedureContractTest.groovy`: 17 → 18 prompts no check 1.14 e distribuição 2/8/10/6/4 no check 1.25
- [X] T005 [US1] Atualizar `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy`: 29/23/6 → 30/24/6 no check 2.3 e 2/7/10/6/4 → 2/8/10/6/4 no check 2.3.1

### Implementation for User Story 1

- [X] T006 [US1] Criar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md` com as cinco primeiras linhas `**Sequência**`, `**Entradas**`, `**Entrega**`, `**Paradas**`, `**Referências normativas**`; entradas `spec_validada` e `destino_validado`; entrega `modulo_resolvido` com `tipo`, `projeto_pai`, `target_domain_dir`, `sandbox`, `output_directory` e `verificacao`
- [X] T007 [US1] Renomear `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/07-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md` para `08-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md`
- [X] T008 [US1] Renomear `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/06-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md` para `07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md`
- [X] T009 [US1] Renomear `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/05-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md` para `06-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md`
- [X] T010 [US1] Renomear `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/04-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md` para `05-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md`
- [X] T011 [US1] Renomear `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/03-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md` para `04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md`
- [X] T012 [US1] Reescrever cada campo `**Sequência**` a partir da ordem do mapa (T003), sem substituir número por número; corrigir as referências nos 10 arquivos (caminhos relativos a `src/main/resources/llm-maven-flags-inference/`): `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`, `02-procedimento-do-agente/04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md`, `02-procedimento-do-agente/05-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md`, `02-procedimento-do-agente/06-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md`, `02-procedimento-do-agente/07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md`, `02-procedimento-do-agente/08-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md`, `03-regras-de-formacao-do-contrato/02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md`, `03-regras-de-formacao-do-contrato/03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md`, `03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md` e `03-regras-de-formacao-do-contrato/10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md`
- [X] T013 [US1] Ajustar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md`: consumir `modulo_resolvido` e manter apenas a mecânica de `outputDirectory`
- [X] T014 [US1] Atualizar `02/05`, `02/06`, `02/07` e `02/08` para referenciar `modulo_resolvido` sem repetir a regra de pai, destino e sandbox
- [X] T015 [US1] Atualizar `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md`: 29 → 30 caminhos

**Checkpoint**: o procedimento tem 30 arquivos, a ordem tem 20 entradas e o prompt de modulação entrega `modulo_resolvido`

---

## Phase 4: User Story 2 - Fase 2 — README: estrutura, linha do tempo e glossário (Priority: P2)

**Goal**: publicar a nova estrutura, a ordem de 20 documentos e o glossário

**Independent Test**: o README declara 30 arquivos, 24 Markdown, 6 JSON, 20 documentos e 2/8/10/6/4, e lista a nova entrada 7

- [ ] T016 [US2] Atualizar o diagrama da cadeia de prompts em `README.md`: 30 arquivos, 24 Markdown, 6 JSON e distribuição 2/8/10/6/4
- [ ] T017 [US2] Atualizar a lista da ordem global em `README.md` para 20 documentos, com o novo prompt na posição 7
- [ ] T018 [US2] Atualizar a tabela-resumo e o glossário em `README.md` com a entrada do prompt de modulação

**Checkpoint**: as contagens do README batem com o mapa e com a árvore

---

## Phase 5: User Story 3 - Fase 3 — README: pasta de prompts e seção de modulação (Priority: P3)

**Goal**: explicar o prompt dedicado e a fronteira com a formação do contrato

**Independent Test**: as seções citam `modulo_resolvido` e `targetDomainDir`, e não duplicam a regra

- [ ] T019 [US3] Descrever a pasta `02-procedimento-do-agente` com 8 arquivos em `README.md`
- [ ] T020 [US3] Atualizar a seção de modulação em `README.md` com o prompt dedicado, `modulo_resolvido`, `targetDomainDir` e a fronteira com a formação do contrato
- [ ] T021 [US3] Rodar `mvn -B test "-Dtest=ReadmeConsistencyTest"` e a verificação de consistência da seção de modulação; atualizar a suíte se a seção publicar contagem e remover regra duplicada em `README.md`

**Checkpoint**: a seção de modulação não promete comportamento novo

---

## Phase 6: User Story 4 - Fase 4 — README: flags, allowlist e grafo (Priority: P4)

**Goal**: alinhar a flag `moduleType`, a nota de `entity_name` e o grafo de dependências

**Independent Test**: a flag declara a resolução, a nota aponta a allowlist correta e o grafo usa `targetDomainDir`

- [ ] T022 [US4] Atualizar a seção da flag `moduleType` em `README.md` para declarar a resolução e a dependência do contexto
- [ ] T023 [US4] Corrigir a nota de derivação de `entity_name` em `README.md` para apontar a seção correta da allowlist
- [ ] T024 [US4] Atualizar o grafo de dependências em `README.md` para usar `targetDomainDir` e o prompt dedicado

**Checkpoint**: flag, allowlist e grafo ficam coerentes entre si

---

## Phase 7: User Story 5 - Fase 5 — README: build e sanity check (Priority: P5)

**Goal**: remover as referências antigas a 29 nos pontos de build e verificação

**Independent Test**: o README cita 30 arquivos nos dois pontos e nenhum 29

- [ ] T025 [US5] Atualizar as regras de build em `README.md`: 30 arquivos, 24 Markdown e 6 JSON
- [ ] T026 [US5] Atualizar o sanity check do JAR instalado em `README.md` para 30 arquivos
- [ ] T027 [US5] Remover referências antigas a 29 nos 10 pontos afetados de `README.md`

**Checkpoint**: nenhum ponto afetado promete 29 arquivos

---

## Phase 8: Polish & Cross-Cutting Concerns

**Purpose**: fechar a validação da feature

- [ ] T028 Comparar a lista de suítes vermelhas com a linha de base de T001 e confirmar que nenhuma suíte nova falha
- [ ] T029 Executar os cenários de `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/quickstart.md`
- [ ] T030 Buscar `29 arquivos`, `23 Markdown`, `19 documentos` e `2 / 7 / 10 / 6 / 4` em `README.md` e em `src/main/resources/llm-maven-flags-inference/`; conferir com `git diff --name-only` que `moduleType`, pós-processador, catálogo, templates de contrato e as seções do README fora dos 10 pontos não mudaram

---

## Dependências & Ordem de Execução

### Phase Dependencies

- **Setup (Phase 1)**: sem dependência.
- **Foundational (Phase 2)**: depende do Setup; bloqueia todas as fases de user story.
- **User Stories (Phase 3 a 7)**: dependem do Foundational; a Fase 2 depende da Fase 1, a Fase 3 da Fase 2, e assim por diante.
- **Polish (Phase 8)**: depende de todas as fases.

### User Story Dependencies

- **User Story 1 (P1)**: começa após o Foundational; sem dependência de outra história.
- **User Story 2 (P2)**: começa após a US1.
- **User Story 3 (P3)**: começa após a US2.
- **User Story 4 (P4)**: começa após a US3.
- **User Story 5 (P5)**: começa após a US4.

### Within Each User Story

- Atualizar as suítes de contrato antes da implementação da US1.
- Criar o prompt antes de renumerar os arquivos.
- Renumerar de `07` para `03`, em ordem decrescente, para não colidir com nomes existentes.
- Corrigir as referências cruzadas antes de ajustar os consumidores.

### Parallel Opportunities

- T001 e T002 podem rodar juntos.
- T004 e T005 podem rodar juntos.

---

## Parallel Example: User Story 1

```text
Task: "Atualizar ProcedureContractTest para 18 prompts e 2/8/10/6/4"
Task: "Atualizar ReadmeConsistencyTest para 30/24/6 e 2/8/10/6/4"
```

---

## Implementation Strategy

### Primeiro incremento (Fase 1)

1. Concluir o Setup e o Foundational.
2. Concluir a Fase 1 (US1).
3. Validar com `ProcedureContractTest` e com a contagem da árvore.

### Entrega incremental

1. Setup + Foundational deixam o mapa pronto.
2. Fase 1 entrega o procedimento completo e testável.
3. Fase 2 entrega a estrutura pública.
4. Fase 3 entrega a seção de modulação.
5. Fase 4 entrega flag, allowlist e grafo.
6. Fase 5 fecha as contagens de build e sanity check.

### Estratégia com várias pessoas

1. Uma pessoa conclui o Foundational.
2. Depois dele, a Fase 1 bloqueia as demais; as fases 2 a 5 podem ser distribuídas em sequência por arquivo distinto.

---

## Notes

- [P] = arquivos diferentes e sem dependência de tarefa incompleta.
- [USn] mapeia a tarefa à user story.
- Não alterar `moduleType`, pós-processador, catálogo ou templates de contrato.
- Comparar as suítes por nome, não por quantidade.
## Phase 9: Convergence

- [ ] T031 Atualizar `src/test/archetype-post-generate/BuildArtifactsTest.groovy` para 30 arquivos, 24 Markdown, 6 JSON e distribuição 2/8/10/6/4 per FR-005 (partial)
- [ ] T032 Atualizar `src/test/archetype-post-generate/DestinationContractTest.groovy` para 30 arquivos, 24 Markdown, 6 JSON e distribuição 2/8/10/6/4 per FR-005 (partial)
- [ ] T033 Atualizar `src/test/archetype-post-generate/PathRenameContractTest.groovy` para a lista de 30 caminhos, a distribuição 2/8/10/6/4 e as linhas do mapa per FR-005 (partial)
- [ ] T034 Atualizar `src/test/archetype-post-generate/HardStopContractTest.groovy` para 30 arquivos, 24 Markdown, 6 JSON e distribuição 2/8/10/6/4 per FR-005 (partial)
- [ ] T035 Atualizar `src/test/archetype-post-generate/CatalogSyncContractTest.groovy` para a distribuição empacotada 2/8/10/6/4 per FR-005 (partial)
- [ ] T036 Atualizar `src/test/archetype-post-generate/FileRenameContractTest.groovy` para 30 arquivos, 24 Markdown, 6 JSON, 2/8/10/6/4 e o índice com 30 linhas per FR-005 (partial)
- [ ] T037 Atualizar `src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy` para 8 arquivos na pasta `02`, 30 linhas no índice, 20 documentos e os novos nomes `04`–`08` per FR-005 (partial)
- [ ] T038 Atualizar `src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy` para as linhas 11–20, 30 arquivos e distribuição 2/8/10/6/4 per FR-005 (partial)
- [ ] T039 Atualizar `src/test/archetype-post-generate/ContractTemplateRenameContractTest.groovy` para as linhas 21–26, 30 arquivos e distribuição 2/8/10/6/4 per FR-005 (partial)
- [ ] T040 Ajustar `src/test/archetype-post-generate/ProcedureContractTest.groovy`: reconhecer `modulo_resolvido` como estado e mover a linha de comando exclusiva para `02/05` per FR-001 (partial)
- [ ] T041 Ajustar `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` (3.6.3–3.7.11) para os caminhos `02/04`–`02/06` per FR-006 (partial)