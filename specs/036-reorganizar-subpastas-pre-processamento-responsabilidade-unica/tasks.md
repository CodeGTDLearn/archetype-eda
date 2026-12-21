# Tasks: Reorganização das Subpastas do Procedimento de Inferência por Responsabilidade Única

**Input**: Design documents from `/specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/`

**Prerequisites**: `plan.md` (obrigatório), `spec.md` (obrigatório), `research.md`, `data-model.md`, `contracts/`, `quickstart.md`

**Tests**: não há pedido de TDD. A coluna `Testes` do PHASE-MAP manda atualizar as suítes de contrato e verificações existentes na Fase 5 e executá-las, com comparação de geração, na Fase 6; não há tarefas de testes novos. As Fases 1 a 4 ficam com `Não informado` e usam o padrão sem testes novos.

**Organization**: as tarefas são agrupadas por user story, para que cada fase seja implementável e testável sozinha.

**Format**: `[ID] [P?] [Story?] Descrição com caminho`

- **[P]**: pode rodar em paralelo (arquivos diferentes, sem dependência de tarefa incompleta).
- **[Story]**: user story dona da tarefa (US1 a US6); Setup, Foundational e Polish não levam rótulo.
- Todo caminho é relativo à raiz do projeto.

**Termos usados aqui**: **PHASE-MAP** (tabela que liga as fases da feature às fases de tarefas), **procedimento empacotado** (conjunto de instruções lido pelo agente de código), **JSON** (JavaScript Object Notation, formato de texto para dados estruturados), **JAR** (Java ARchive, arquivo empacotado que reúne o artefato e seus recursos), **rollback** (desfazer a operação e restaurar o estado anterior) e **teste de contrato** (verificação automatizada que fixa caminho, contagem ou comportamento). Mais termos estão no `Glossário` ao final.

## Mapa de fases

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Inventário e categorização das subpastas e arquivos | US1 | P1 | Phase 3 | — | Não informado |
| Fase 2 | Nova estrutura de subpastas em ordem progressiva | US2 | P2 | Phase 4 | Fase 1 | Não informado |
| Fase 3 | Redistribuição e renumeração dos arquivos | US3 | P3 | Phase 5 | Fase 1, Fase 2 | Não informado |
| Fase 4 | Atualização de referências cruzadas e do mapa | US4 | P4 | Phase 6 | Fase 1, Fase 2, Fase 3 | Não informado |
| Fase 5 | Atualização de README, testes e verificações automatizadas | US5 | P5 | Phase 7 | Fase 4 | Atualizar testes de contrato e verificações automatizadas existentes |
| Fase 6 | Verificação final de integridade e não regressão | US6 | P6 | Phase 8 | Fases 1 a 5 | Executar verificações automatizadas e comparar geração antes/depois |

FASEAMENTO: DETECTADO (6 fases, via plano (tabela))

Pré-requisitos:
- Phase 1: Setup
- Phase 2: Foundational
- Fase final: Polish

Dependências:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Phase 3+ (Fase N): depende de Foundational + Depende de.
- Polish: depende de todas as fases de feature.

Tests: Fases 1 a 4 — Não informado (padrão sem testes novos); Fase 5 — Atualizar testes de contrato e verificações automatizadas existentes; Fase 6 — Executar verificações automatizadas e comparar geração antes/depois.

## Como executar por fase da feature

Caminho canônico: `/speckit-gen/implement` (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement` Implemente somente a Phase 3: User Story 1 - Fase 1 — Inventário e categorização das subpastas e arquivos. Não execute as demais.

- Fase 2:
  `/speckit.implement` Implemente somente a Phase 4: User Story 2 - Fase 2 — Nova estrutura de subpastas em ordem progressiva. Requer Fase 1. Não execute as demais.

- Fase 3:
  `/speckit.implement` Implemente somente a Phase 5: User Story 3 - Fase 3 — Redistribuição e renumeração dos arquivos. Requer Fase 1, Fase 2. Não execute as demais.

- Fase 4:
  `/speckit.implement` Implemente somente a Phase 6: User Story 4 - Fase 4 — Atualização de referências cruzadas e do mapa. Requer Fase 1, Fase 2, Fase 3. Não execute as demais.

- Fase 5:
  `/speckit.implement` Implemente somente a Phase 7: User Story 5 - Fase 5 — Atualização de README, testes e verificações automatizadas. Requer Fase 4. Não execute as demais.

- Fase 6:
  `/speckit.implement` Implemente somente a Phase 8: User Story 6 - Fase 6 — Verificação final de integridade e não regressão. Requer Fases 1 a 5. Não execute as demais.

---

## Phase 1: Setup (Infraestrutura compartilhada)

**Purpose**: fixar a linha de base antes de qualquer movimentação do procedimento.

- [X] T001 Criar `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` com o cabeçalho do inventário, a contagem inicial (54 arquivos, 48 Markdown, 6 JSON, distribuição 8/16/19/6/5), a lista dos 6 JSON de `src/main/resources/llm-maven-flags-inference/04-templates-de-contrato/` e os hashes SHA-256 deles.
- [X] T002 Registrar em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` a saída de referência dos cenários de geração existentes de `src/test/resources/projects/` (estrutura de pastas, contrato materializado e linha de comando) para comparação na Fase 6.

---

## Phase 2: Foundational (Pré-requisitos bloqueantes)

**Purpose**: confirmar contratos e modelo de dados antes de iniciar as histórias.

**⚠️ CRITICAL**: nenhuma user story começa antes desta fase.

- [X] T003 [P] Revisar e confirmar `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/contracts/procedure-layout-contract.md` e `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/contracts/mapping-and-map-contract.md` contra `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/spec.md`.
- [X] T004 [P] Revisar e confirmar `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/contracts/verification-contract.md` e `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/data-model.md` contra `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/spec.md`.
- [X] T005 [P] Preparar em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` a seção de inventário categorizado com as colunas obrigatórias de `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/contracts/mapping-and-map-contract.md` (MM-01 a MM-06).

**Checkpoint**: contratos e formato do inventário confirmados; as fases de user story podem começar.

---

## Phase 3: User Story 1 - Fase 1 — Inventário e categorização das subpastas e arquivos (Priority: P1) 🎯 MVP

**Goal**: ler as cinco subpastas e os 54 arquivos e produzir o inventário categorizado com o destino de cada arquivo e a lista ordenada de categorias.

**Independent Test**: ler as cinco subpastas, preencher o inventário categorizado e conferir que todo arquivo aparece uma única vez, com uma categoria, um novo nome e uma nova numeração propostos.

- [X] T006 [US1] Ler os 48 arquivos Markdown atuais em `src/main/resources/llm-maven-flags-inference/` e registrar em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md`, para cada arquivo, caminho atual, assunto único, categoria proposta, novo nome e nova numeração, conforme `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/contracts/mapping-and-map-contract.md`.
- [X] T007 [US1] Identificar em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` as referências normativas compartilhadas e exclusivas de `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/` e os arquivos de apoio usados exclusivamente por prompts de uma categoria, incluindo o exemplo de gerenciamento de módulos.
- [X] T008 [US1] Marcar em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` os 6 JSON de `src/main/resources/llm-maven-flags-inference/04-templates-de-contrato/` como conteúdo intacto e não como prompts, com hash registrado e `alteracao_permitida=nenhuma`.
- [X] T009 [US1] Derivar e ordenar em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` a lista de categorias e subpastas pela sequência real do fluxo, com numeral contínuo de dois dígitos a partir de 01 e nome descritivo em minúsculas e hífens.
- [X] T010 [US1] Revisar `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` até que os 54 itens apareçam uma única vez, com 0 arquivo sem categoria ou com duas categorias, regras de compartilhamento e exclusividade explícitas e contagem atual registrada.

**Checkpoint**: inventário categorizado completo e revisado; nenhum arquivo de `src/main/resources/llm-maven-flags-inference/` foi movido nesta fase.

---

## Phase 4: User Story 2 - Fase 2 — Nova estrutura de subpastas em ordem progressiva (Priority: P2)

**Goal**: criar e renomear/renumerar as subpastas das categorias derivadas na Fase 1 na ordem progressiva do fluxo.

**Independent Test**: listar as subpastas na ordem numérica e conferir que cada uma denota uma categoria e que a sequência acompanha o fluxo real; conferir que os 6 JSON de templates de contrato estão intactos.

- [X] T011 [US2] Criar em `src/main/resources/llm-maven-flags-inference/` as subpastas de categoria na ordem definida em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md`, com numeral contínuo de dois dígitos a partir de 01 e nome descritivo em minúsculas e hífens.
- [X] T012 [US2] Renomear ou renumerar as subpastas existentes em `src/main/resources/llm-maven-flags-inference/` conforme `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md`, incluindo a pasta de templates de contrato se o inventário indicar novo nome ou número, sem editar o conteúdo dos 6 JSON.
- [X] T013 [US2] Conferir em `src/main/resources/llm-maven-flags-inference/` que cada categoria tem exatamente uma subpasta, sem nomes repetidos ou lacunas de numeração, e comparar os hashes dos 6 JSON de templates de contrato com o baseline de `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md`.

**Checkpoint**: subpastas de categoria criadas e numeradas; conteúdo dos 6 JSON intacto; nenhum arquivo de prompt movido ainda.

---

## Phase 5: User Story 3 - Fase 3 — Redistribuição e renumeração dos arquivos (Priority: P3)

**Goal**: mover, renomear e renumerar todos os arquivos para as subpastas das suas categorias, com rollback completo em qualquer falha.

**Independent Test**: percorrer a árvore e conferir que cada arquivo está na subpasta da sua categoria, com nome e número coerentes com a posição dentro dela; conferir que os 6 JSON de templates de contrato não mudaram.

- [X] T014 [US3] Validar em `src/main/resources/llm-maven-flags-inference/` colisões de destino (incluindo diferenças apenas de maiúsculas/minúsculas) contra `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md`; criar o snapshot/journal da árvore anterior e registrar a transação (`origem`, `destino`, `hash_origem`, `hash_destino`, `estado`) em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md`, conforme `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/contracts/procedure-layout-contract.md` (PL-13 a PL-16) e `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/data-model.md` (`TransacaoDeMovimentacao`), antes de mover qualquer arquivo.
- [X] T015 [US3] Executar a movimentação, renomeação e renumeração dos arquivos de `src/main/resources/llm-maven-flags-inference/` para as subpastas de categoria conforme `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md`, mantendo o conteúdo dos 6 JSON e usando a transação registrada em T014.
- [X] T016 [US3] Mover as referências normativas compartilhadas para a subpasta comum e as referências/arquivos de apoio exclusivos para a subpasta da categoria em `src/main/resources/llm-maven-flags-inference/`, conforme as regras explícitas de `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md`.
- [X] T017 [US3] Remover as subpastas antigas vazias de `src/main/resources/llm-maven-flags-inference/` após a movimentação bem-sucedida, sem criar cópia de compatibilidade e sem remover arquivos das subpastas de categoria.
- [X] T018 [US3] Conferir em `src/main/resources/llm-maven-flags-inference/` que 100% dos arquivos estão na subpasta da categoria, a numeração é contínua de dois dígitos a partir de 01 e os hashes dos 6 JSON são idênticos ao baseline de `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md`.
- [X] T019 [US3] Simular colisão ou falha de movimentação conforme `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/contracts/verification-contract.md` (VC-07) usando o snapshot/journal criado em T014; confirmar que o rollback restaurou a árvore anterior sem estado parcial, registrar o resultado em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` e confirmar que `src/main/resources/llm-maven-flags-inference/` segue íntegro.

**Checkpoint**: árvore final com uma categoria por subpasta e um arquivo na categoria certa; rollback comprovado; 6 JSON intactos.

---

## Phase 6: User Story 4 - Fase 4 — Atualização de referências cruzadas e do mapa (Priority: P4)

**Goal**: atualizar todas as referências cruzadas dos prompts, as referências normativas, as mensagens de parada e o mapa para os caminhos, nomes, números e ordem novos.

**Independent Test**: procurar caminhos antigos nos prompts, nas referências e no mapa; contar as entradas do mapa e comparar com a árvore real; conferir que as regras e os textos normativos permanecem iguais fora dos tokens de caminho e referência.

- [X] T020 [US4] Atualizar em `src/main/resources/llm-maven-flags-inference/` as referências cruzadas e mensagens de parada dos prompts e referências normativas, substituindo tokens antigos pelos novos segundo `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` e `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/contracts/mapping-and-map-contract.md`.
- [X] T021 [US4] Reescrever o mapa no caminho novo indicado em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` (origem `src/main/resources/llm-maven-flags-inference/01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md`) com os 54 arquivos, cada um uma única vez, ordem real de uso, contagem de Markdown, contagem de JSON (6) e distribuição final por subpasta.
- [X] T022 [US4] Conferir em `src/main/resources/llm-maven-flags-inference/` e no mapa atualizado que 0 referência cruzada aponta para caminho inexistente, que o mapa lista cada arquivo uma única vez e que o diff dos prompts mostra apenas tokens de caminho e referência alterados.
- [X] T023 [US4] Atualizar em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` as contagens e a distribuição finais conferidas contra a árvore real e registrar 0 caminho antigo operacional nos prompts, referências e mapa.

**Checkpoint**: mapa e referências coerentes com a árvore; 0 referência quebrada; texto normativo preservado fora dos tokens de caminho e referência.

---

## Phase 7: User Story 5 - Fase 5 — Atualização de README, testes e verificações automatizadas (Priority: P5)

**Goal**: alinhar README, testes de contrato e verificações automatizadas que fixam caminho, contagem, listagem, sequência ou distribuição à nova árvore.

**Independent Test**: executar as verificações automatizadas do projeto e conferir que as contagens e os caminhos publicados no README e nos testes coincidem com a árvore real.

- [X] T024 [P] [US5] Atualizar em `README.md` as contagens e a estrutura publicadas do procedimento conforme a árvore e o mapa finais.
- [X] T025 [P] [US5] Atualizar `src/test/archetype-post-generate/BuildArtifactsTest.groovy` para os caminhos e as contagens novos do procedimento.
- [X] T026 [P] [US5] Atualizar `src/test/archetype-post-generate/PathRenameContractTest.groovy` para os caminhos novos do procedimento.
- [X] T027 [P] [US5] Atualizar `src/test/archetype-post-generate/HardStopContractTest.groovy` para os caminhos e as referências normativas novos do procedimento.
- [X] T028 [P] [US5] Atualizar em `src/test/archetype-post-generate/` as demais suítes que fixam caminhos, contagens, listas de arquivos obrigatórios, sequência global ou referências cruzadas do procedimento (`ProcedureContractTest.groovy`, `ProcedureEntryRenameContractTest.groovy`, `CatalogSyncContractTest.groovy`, `ContractRuleRenameContractTest.groovy`, `ContractTemplateRenameContractTest.groovy`, `DestinationContractTest.groovy`, `FileRenameContractTest.groovy`, `ReadmeConsistencyTest.groovy`); registrar em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` que nenhuma outra suíte em `src/test/archetype-post-generate/` cita caminho ou contagem do procedimento.
- [X] T029 [US5] Atualizar em `src/main/resources/llm-maven-flags-inference/` as listas internas e as referências de integridade do procedimento (por exemplo, a referência normativa de arquivos exigidos) para os caminhos novos, preservando `src/main/resources/META-INF/maven/archetype-metadata.xml`.
- [X] T030 [US5] Executar `mvn -B clean test` a partir de `pom.xml` e corrigir em `src/test/archetype-post-generate/` ou `README.md` qualquer caminho ou contagem antiga que faça suíte falhar.
- [X] T031 [US5] Conferir em `README.md` e `src/test/archetype-post-generate/` que não há caminho antigo em uso operacional (exceto registros de migração desta spec) e que `pom.xml` e `src/main/resources/META-INF/maven/archetype-metadata.xml` permanecem inalterados.

**Checkpoint**: `mvn -B clean test` verde; README e testes alinhados à árvore; catálogo de flags preservado.

---

## Phase 8: User Story 6 - Fase 6 — Verificação final de integridade e não regressão (Priority: P6)

**Goal**: provar que a reorganização preserva conteúdo normativo, progressividade, determinismo e resultado equivalente de geração, inclusive no JAR instalado.

**Independent Test**: executar a geração para uma mesma entrada antes e depois, comparar o resultado; executar todas as verificações automatizadas; conferir a árvore final e a integridade dos 6 JSON.

- [X] T032 [US6] Reler a árvore final em `src/main/resources/llm-maven-flags-inference/` e conferir progressividade das subpastas e arquivos, uma categoria por subpasta, ausência de subpastas antigas vazias e 0 arquivo fora de categoria.
- [X] T033 [US6] Conferir os hashes dos 6 JSON de templates de contrato em `src/main/resources/llm-maven-flags-inference/` contra o baseline de `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` e registrar que 0 alteração de conteúdo ocorreu.
- [X] T034 [US6] Buscar caminhos antigos em `src/main/resources/llm-maven-flags-inference/`, `README.md` e `src/test/archetype-post-generate/` (excluindo specs históricas, `graphify-out/`, `target/`, caches e registros de migração desta spec) e registrar 0 ocorrência operacional em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md`.
- [X] T035 [US6] Executar `mvn -B clean test` a partir de `pom.xml` e confirmar 100% das verificações automatizadas passando.
- [X] T036 [US6] Executar `mvn -B clean install "-Darchetype.test.skip=true"` a partir de `pom.xml`; localizar o repositório Maven local conforme o ambiente (Windows: `%USERPROFILE%\.m2\repository`; Linux/macOS: `~/.m2/repository`), conferir no JAR `com/eda-archetype/eda-archetype/0.0.1-SNAPSHOT/eda-archetype-0.0.1-SNAPSHOT.jar` a árvore nova e 0 caminho antigo operacional, e executar `mvn -B test "-Deda.verify.installed.jar=true"` a partir de `pom.xml`.
- [X] T037 [US6] Comparar os cenários de geração existentes de `src/test/resources/projects/` com a mesma spec e as mesmas flags antes e depois, registrar a equivalência (estrutura, contrato materializado e linha de comando) em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` e confirmar 0 divergência.
- [X] T038 [US6] Confirmar que `src/main/groovy/ArchetypePostGenerateComposer.groovy`, `src/main/resources/META-INF/archetype_post_generate_*`, `src/main/resources/archetype-resources/`, `src/main/resources/META-INF/maven/archetype-metadata.xml`, `pom.xml` e `.specify/memory/constitution.md` permanecem inalterados; registrar a checagem em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md`.

**Checkpoint**: todas as verificações automatizadas passam; JAR instalado contém a árvore nova; geração equivalente; escopo preservado.

---

## Phase 9: Polish & Cross-Cutting Concerns

**Purpose**: fechar o registro da migração e validar o roteiro rápido.

- [X] T039 Atualizar `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md` com o registro final da migração (inventário, transação, hashes, evidências de validação e exceções de caminho antigo) e revisar a coerência com `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/spec.md` e `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md`.
- [X] T040 Executar a validação final do roteiro `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/quickstart.md` nos passos aplicáveis e registrar o resultado em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/categorization.md`.

---

## Dependencies & Ordem de Execução

### Phase Dependencies

- **Setup (Phase 1)**: sem dependência; pode começar imediatamente.
- **Foundational (Phase 2)**: depende de Setup; bloqueia todas as fases de user story.
- **User Stories (Phase 3 a Phase 8)**: dependem de Foundational e das dependências declaradas no PHASE-MAP.
  - Fase 1 / US1 (Phase 3, P1): só Foundational.
  - Fase 2 / US2 (Phase 4, P2): Foundational + Fase 1.
  - Fase 3 / US3 (Phase 5, P3): Foundational + Fase 1, Fase 2.
  - Fase 4 / US4 (Phase 6, P4): Foundational + Fase 1, Fase 2, Fase 3.
  - Fase 5 / US5 (Phase 7, P5): Foundational + Fase 4 (e, transitivamente, Fases 1 a 3).
  - Fase 6 / US6 (Phase 8, P6): Foundational + Fases 1 a 5.
- **Polish (Phase 9)**: depende de todas as fases de feature.

### User Story Dependencies

- **US1 (P1)**: pode começar depois de Foundational (Phase 2); sem dependência de outra história.
- **US2 (P2)**: pode começar depois de Foundational e da US1; é independente das demais histórias.
- **US3 (P3)**: pode começar depois de Foundational e das US1 e US2.
- **US4 (P4)**: pode começar depois de Foundational e das US1, US2 e US3.
- **US5 (P5)**: pode começar depois de Foundational e da US4.
- **US6 (P6)**: pode começar depois de Foundational e das US1 a US5.

### Within Each User Story

- Tarefas de teste (quando existirem) devem falhar antes da implementação.
- Inventário antes de mover; subpastas antes dos arquivos; movimentação antes de referências; referências antes de README e testes; tudo antes da verificação final.
- A história fica completa antes de avançar para a próxima prioridade.

### Parallel Opportunities

- T003, T004 e T005 (Foundational) podem rodar em paralelo por mexerem em arquivos diferentes.
- T024, T025, T026, T027 e T028 (Phase 7) podem rodar em paralelo por atualizarem arquivos diferentes: `README.md`, `BuildArtifactsTest.groovy`, `PathRenameContractTest.groovy`, `HardStopContractTest.groovy` e as demais suítes.
- Depois de Foundational, as histórias podem começar em paralelo quando não houver dependência declarada; na prática, a ordem recomendada é P1 → P2 → P3 → P4 → P5 → P6.

---

## Parallel Example: User Story 5

```text
Task: "Atualizar README.md com as contagens e a estrutura finais"
Task: "Atualizar src/test/archetype-post-generate/BuildArtifactsTest.groovy"
Task: "Atualizar src/test/archetype-post-generate/PathRenameContractTest.groovy"
Task: "Atualizar src/test/archetype-post-generate/HardStopContractTest.groovy"
Task: "Atualizar as demais suítes em src/test/archetype-post-generate/"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup.
2. Complete Phase 2: Foundational (bloqueia todas as histórias).
3. Complete Phase 3: User Story 1 (Fase 1) — inventário e categorização.
4. **STOP and VALIDATE**: conferir 54 arquivos classificados uma única vez, categorias ordenadas e 6 JSON marcados como intactos.
5. Demonstrar o inventário categorizado antes de mover qualquer arquivo.

### Incremental Delivery

1. Setup + Foundational → base pronta.
2. US1 → inventário categorizado → validar (MVP).
3. US2 → subpastas criadas e numeradas → validar hashes dos 6 JSON.
4. US3 → arquivos movidos e renumerados com rollback → validar árvore.
5. US4 → referências e mapa atualizados → validar 0 referência quebrada.
6. US5 → README, testes e verificações alinhados → `mvn -B clean test` verde.
7. US6 → verificação final, JAR instalado e não regressão → liberar.

### Parallel Team Strategy

Com mais de uma pessoa:

1. A equipe conclui Setup + Foundational em conjunto.
2. Depois de Foundational, a Phase 7 pode paralelizar a atualização de `README.md` e das suítes em arquivos diferentes.
3. As fases de feature seguem a ordem e as dependências do PHASE-MAP para evitar conflito de arquivos.

---

## Notes

- `[P]` = tarefas com arquivos diferentes e sem dependência de tarefa incompleta.
- `[USn]` = user story dona da tarefa; Setup, Foundational e Polish não levam rótulo.
- Cada fase de user story é implementável e testável isoladamente.
- Não há tarefas de teste novo; as tarefas de teste existentes são de atualização/execução nas Fases 5 e 6.
- Não crie seção "Faseamento"; este arquivo usa "Mapa de fases" e o PHASE-MAP v1 como contrato.
- Não edite `graphify-out/`, `target/`, caches de extensão, specs históricas, pós-processador, templates Java nem o catálogo de flags.

---

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| PHASE-MAP v1 | Bloco que mapeia fases, user stories, prioridades, dependências e testes. | Mapa de fases e Dependencies |
| Procedimento empacotado | Conjunto de instruções lido pelo agente de código para executar a geração. | Termos usados aqui |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Termos usados aqui |
| JAR | Java ARchive; arquivo empacotado que reúne o artefato e seus recursos. | Termos usados aqui |
| Rollback | Ato de desfazer a operação e restaurar o estado anterior. | Termos usados aqui e T019 |
| Teste de contrato | Verificação automatizada que fixa caminho, contagem ou comportamento. | Termos usados aqui e Phase 7 |
| Setup | Fase inicial de preparação do ambiente e da estrutura. | Phase 1 e Mapa de fases |
| Foundational | Fase de pré-requisitos que bloqueia todas as fases de user story. | Phase 2 e Mapa de fases |
| Polish | Fase final de acabamento e verificação depois de todas as fases de feature. | Phase 9 e Mapa de fases |
| User Story / US | Descrição curta de uma necessidade do usuário; US1 a US6 identificam as seis histórias. | Mapa de fases e fases de user story |
| Fase | Etapa fechada da entrega, com resultado próprio. | Mapa de fases e corpo do arquivo |
| Prioridade | Importância relativa de uma fase ou história (P1 é a mais crítica). | Mapa de fases |
| tasks.md | Documento de tarefas gerado pelo comando `/speckit.tasks`. | Cabeçalho e arquivo inteiro |
| plan.md | Documento do plano técnico da feature. | Prerequisites e Phase 9 |
| spec.md | Documento da especificação da feature. | Prerequisites e Phase 9 |
| data-model.md | Documento com o modelo de dados da feature. | Phase 2 e Prerequisites |
| research.md | Documento de pesquisa e decisões técnicas da feature. | Prerequisites e `## Mapa de fases` |
| quickstart.md | Guia rápido de validação da feature. | Prerequisites e Phase 9 |
| contracts/ | Pasta com os contratos técnicos da feature. | Phase 2 e Prerequisites |
| categorization.md | Documento de trabalho do inventário e das evidências da reorganização. | Phase 1 a Phase 9 |
| Maven | Ferramenta que compila, testa e empacota projetos Java. | Phase 7 e Phase 8 |
| Suíte de teste | Conjunto de testes executados juntos. | Phase 7 |
| Fixture de integração | Cenário de geração usado nos testes de integração. | Phase 1 e Phase 8 |
| README | Documento de apresentação do projeto. | Phase 7 |
| Catálogo de flags | Lista completa das opções e regras do procedimento. | Phase 7 e Notes |
| Constitution | Conjunto de princípios do projeto. | Phase 8 e Notes |

## Phase 10: Convergence

- [X] T041 Atualizar no comentário de cabeçalho de `src/test/archetype-post-generate/ProcedureContractTest.groovy` as referências curtas antigas `02/10` e `03/01` para `09/01` e `04/01` per FR-020/SC-010 (partial)
