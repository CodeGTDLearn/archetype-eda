# Tasks: Segunda Opção de Prompt com Opções do Archetype Perguntadas pelo Agente

**Input**: Design documents from `/specs/039-opcao-de-questions-via-agente-nas/`

**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/, quickstart.md

**Tests**: Testes de contrato exigidos em `spec.md` e `plan.md` para todas as fases; inclui nova suíte `PromptTypeContractTest.groovy`, atualização de `SpecFlagOptionsContractTest.groovy` e `ReadmeConsistencyTest.groovy`, além da validação final com `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B clean integration-test`.

**Organization**: Tarefas agrupadas por user story para permitir implementação e teste independentes de cada fase.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Pode rodar em paralelo (arquivos diferentes, sem dependência de tarefa incompleta)
- **[Story]**: User story à qual a tarefa pertence (`[US1]`, `[US2]`, `[US3]`, `[US4]`, `[US5]`)
- Inclua caminhos exatos de arquivo nas descrições

## Path Conventions

- Projeto único na raiz: `README.md`, `pom.xml`, `src/main/...`, `src/test/...`
- Documentos da feature em `specs/039-opcao-de-questions-via-agente-nas/`

## Mapa de fases

PHASE-MAP v1
MODE: PHASED

| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Tipos de prompt e renumeração no README.md | US1 | P1 | Phase 3 | — | PromptTypeContractTest (estrutura 0/1/2–9) e SpecFlagOptionsContractTest atualizado (item 7, 19 linhas/18 flags) |
| Fase 2 | Prompt curto do tipo interativo e origem da lista de opções | US2 | P2 | Phase 4 | Fase 1 | PromptTypeContractTest: tipo 2 mais curto, sem bloco de opções, itens 0/1/2–6/8–9 e fonte da lista |
| Fase 3 | Coleta interativa das opções do archetype | US3 | P3 | Phase 5 | Fase 2 | PromptTypeContractTest: prioridade da ferramenta de questões, fallback, campos de texto livre, validação, repetição e valor padrão |
| Fase 4 | Segundo fragmento velado e soma dos dois fragmentos | US4 | P4 | Phase 6 | Fase 3 | PromptTypeContractTest: formato do item 7, inserção entre itens 6 e 8, equivalência textual |
| Fase 5 | Conferência final e prova de não disrupção | US5 | P5 | Phase 7 | Fases 1, 2, 3 e 4 | PromptTypeContractTest (conferência final, pendência, pergunta única de visualização e exibição condicionada); Suítes de contrato do README, `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test`; 54 arquivos/29 flags; nenhuma alteração em `src/main` ou `pom.xml` |

FASEAMENTO: DETECTADO (5 fases, via plano (tabela))

### Como executar por fase da feature

Caminho canônico: `/speckit-gen/implement` (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement` Implemente somente a Phase 3: User Story 1 - Fase 1 — Tipos de prompt e renumeração no README.md. Não execute as demais.

- Fase 2:
  `/speckit.implement` Implemente somente a Phase 4: User Story 2 - Fase 2 — Prompt curto do tipo interativo e origem da lista de opções. Requer Fase 1. Não execute as demais.

- Fase 3:
  `/speckit.implement` Implemente somente a Phase 5: User Story 3 - Fase 3 — Coleta interativa das opções do archetype. Requer Fase 2. Não execute as demais.

- Fase 4:
  `/speckit.implement` Implemente somente a Phase 6: User Story 4 - Fase 4 — Segundo fragmento velado e soma dos dois fragmentos. Requer Fase 3. Não execute as demais.

- Fase 5:
  `/speckit.implement` Implemente somente a Phase 7: User Story 5 - Fase 5 — Conferência final e prova de não disrupção. Requer Fase 1, Fase 2, Fase 3, Fase 4. Não execute as demais.

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase ou Phase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Preparar a nova suíte de contrato compartilhada e o registro no runner de testes.

- [X] T001 [P] Criar `src/test/archetype-post-generate/PromptTypeContractTest.groovy` com a estrutura mínima da suíte Groovy (leitura de `README.md`, acumulador de falhas e função `check`) no padrão das suítes de `src/test/archetype-post-generate/`.
- [X] T002 [P] Registrar `PromptTypeContractTest.groovy` na lista de suítes de `src/test/groovy/run-archetype-post-generate-tests.groovy`.

**Checkpoint**: A suíte existe e o runner a executa.

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Criar os utilitários compartilhados de leitura do README usados por todas as fases de contrato.

**⚠️ CRITICAL**: Nenhuma fase de user story pode começar antes desta fase.

- [X] T003 Em `src/test/archetype-post-generate/PromptTypeContractTest.groovy`, adicionar os helpers compartilhados: localizar o tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” em `README.md`, separar os blocos `Tipo 1` e `Tipo 2`, identificando o bloco Tipo 1 pelo marcador `[X] 1.1` e o bloco Tipo 2 pelo marcador `[X] 1.2` na linha `1. TIPOS DE PROMPT`, entre cercas de código `text`, extrair os itens numerados e o bloco de opções com 19 linhas/18 flags, citando as regras de `specs/039-opcao-de-questions-via-agente-nas/data-model.md` e `specs/039-opcao-de-questions-via-agente-nas/contracts/readme-prompt-contract.md`.

**Checkpoint**: Os helpers de leitura do README estão prontos e todas as user stories podem ser testadas.

---

## Phase 3: User Story 1 - Fase 1 — Tipos de prompt e renumeração no README.md (Priority: P1)

**Goal**: Documentar no tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” o item 1 “Tipos de prompt” com 1.1/1.2, renumerar os itens atuais 1–8 para 2–9 mantendo 0. PROCEDIMENTO em 0 e preservar o tipo 1 com as opções do archetype transcritas.

**Independent Test**: Ler o tópico em `README.md` e conferir item 1 com os dois subtipos, itens 2–9 na sequência, bloco `7. OPÇÕES DO ARCHETYPE` com 19 linhas/18 flags e o tipo 1 preservado.

### Tests for User Story 1 (contract tests — write first, ensure they fail)

- [X] T004 [P] [US1] Adicionar em `src/test/archetype-post-generate/PromptTypeContractTest.groovy` os checks da Fase 1: item 1 `TIPOS DE PROMPT` com 1.1/1.2, sequência 0/1/2–9, itens/subitens renumerados no bloco Tipo 1 e 19 linhas/18 flags preservadas no item 7.
- [X] T005 [P] [US1] Atualizar `src/test/archetype-post-generate/SpecFlagOptionsContractTest.groovy` para localizar o bloco entre `7. OPÇÕES DO ARCHETYPE` e `8. PASTA DE DESTINO:` no bloco Tipo 1, mantendo as verificações de 19 linhas, 18 flags, rótulos, defaults do catálogo e cascata.
- [X] T006 [P] [US1] Atualizar em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` as asserções de entradas canônicas/numeração do prompt afetadas pela renumeração (`6.` → `7.`, `7.` → `8.`), preservando as demais verificações do README.

### Implementation for User Story 1

- [X] T007 [US1] Editar `README.md` para inserir o item `1. TIPOS DE PROMPT` com 1.1/1.2, renumerar os itens atuais 1–8 para 2–9 e os subitens 6.1–6.5 para 7.1–7.5, preservando o conteúdo das 19 linhas/18 flags do item 7.
- [X] T008 [US1] Atualizar em `README.md` os bullets de introdução do tópico e as referências de numeração do prompt (`6. OPÇÕES DO ARCHETYPE` → `7.`, `7. PASTA DE DESTINO` → `8.`, `item 6` → `item 7` quando atual) nos tópicos e na seção “Procedimento para Especificação/Spec”.
- [X] T009 [US1] Executar `mvn -B clean test` e confirmar que os checks da Fase 1 em `src/test/archetype-post-generate/PromptTypeContractTest.groovy` e `SpecFlagOptionsContractTest.groovy` passam.

**Checkpoint**: O tópico documenta o item 1, a renumeração está completa e o tipo 1 preserva as opções.

---

## Phase 4: User Story 2 - Fase 2 — Prompt curto do tipo interativo e origem da lista de opções (Priority: P2)

**Goal**: Documentar o tipo 2 e montar o primeiro fragmento (prompt curto e enxuto) sem o bloco de opções, obtendo a lista de opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1).

**Independent Test**: Ler o bloco do tipo 2 em `README.md` e conferir itens 0/1/2–6/8–9, ausência de linhas de opção, tamanho menor que o tipo 1 e referência à origem da lista.

### Tests for User Story 2

- [X] T010 [US2] Adicionar em `src/test/archetype-post-generate/PromptTypeContractTest.groovy` os checks da Fase 2: bloco Tipo 2 presente, itens 0/1/2–6/8–9, ausência do item 7 e de linhas `(Default: ...)`, tamanho menor que o Tipo 1 e referência à origem da lista na fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1).

### Implementation for User Story 2

- [X] T011 [US2] Adicionar em `README.md` o bloco de prompt do Tipo 2 com os itens 0, 1 (marcando 1.2), 2–6, 8 e 9, sem o bloco de opções, mantendo o tipo 2 mais curto e a referência à lista da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1).
- [X] T012 [US2] Atualizar em `README.md` a introdução do tópico para descrever as duas opções de interação (Tipo 1 transcrito e Tipo 2 interativo) e a relação entre os blocos.
- [X] T013 [US2] Executar `mvn -B clean test` e confirmar que os checks da Fase 2 em `src/test/archetype-post-generate/PromptTypeContractTest.groovy` passam.

**Checkpoint**: O tipo 2 está documentado, curto, sem transcrição de opções e com a origem da lista declarada.

---

## Phase 5: User Story 3 - Fase 3 — Coleta interativa das opções do archetype (Priority: P3)

**Goal**: Tornar determinística a coleta interativa de cada opção do archetype no tipo 2, com prioridade para a ferramenta de questões, fallback em texto no chat, restrição às opções, validação de texto livre, repetição de resposta inválida e valor padrão.

**Independent Test**: Ler as instruções do bloco Tipo 2 em `README.md` e conferir cada regra de coleta, os campos de texto livre, a validação por padrão do campo, a repetição de resposta inválida e o valor padrão.

### Tests for User Story 3

- [X] T014 [US3] Adicionar em `src/test/archetype-post-generate/PromptTypeContractTest.groovy` os checks da Fase 3: prioridade da ferramenta de questões, fallback em texto no chat, restrição às opções, campos de texto livre (porta, URL, branch, descrição e dependências), validação pelo padrão do campo (porta entre 1 e 65535, URL http/https, branch sem espaços, descrição não vazia, dependências no formato da lista canônica), repetição de resposta inválida, valor padrão, ordem fixa do bloco de opções, uma pergunta por opção e mesma sequência de respostas produzindo o mesmo resultado.

### Implementation for User Story 3

- [X] T015 [US3] Adicionar em `README.md`, no item 9 do bloco Tipo 2, as instruções de coleta interativa conforme `specs/039-opcao-de-questions-via-agente-nas/contracts/interactive-collection-contract.md`, sem transcrever o bloco de opções e sem criar flag nova.
- [X] T016 [US3] Executar `mvn -B clean test` e confirmar que os checks da Fase 3 em `src/test/archetype-post-generate/PromptTypeContractTest.groovy` passam.

**Checkpoint**: A coleta interativa do tipo 2 está documentada com todas as regras determinísticas.

---

## Phase 6: User Story 4 - Fase 4 — Segundo fragmento velado e soma dos dois fragmentos (Priority: P4)

**Goal**: Depois das respostas, montar o segundo fragmento velado no formato do item 7 do tipo 1, inseri-lo entre os itens 6 e 8 e fornecer a soma ao pré-processamento.

**Independent Test**: Ler as regras do fragmento velado no bloco Tipo 2 e conferir formato do item 7, inserção entre itens 6 e 8, equivalência textual e caráter velado (sem exibição automática).

### Tests for User Story 4

- [X] T017 [US4] Adicionar em `src/test/archetype-post-generate/PromptTypeContractTest.groovy` os checks da Fase 4: formato do segundo fragmento igual ao item 7 do Tipo 1 (subitens 7.1–7.5, rótulos, `[X]`, valores padrão), inserção entre itens 6 e 8, equivalência textual e caráter velado (sem exibição automática).

### Implementation for User Story 4

- [X] T018 [US4] Adicionar em `README.md` as regras do segundo fragmento velado e da soma no item 9 do bloco Tipo 2 (formato do item 7, posição entre CONTRATO JSON e PASTA DE DESTINO, caráter velado, soma ao pré-processamento) conforme `specs/039-opcao-de-questions-via-agente-nas/contracts/veiled-fragment-and-sum-contract.md`.
- [X] T019 [US4] Executar `mvn -B clean test` e confirmar que os checks da Fase 4 em `src/test/archetype-post-generate/PromptTypeContractTest.groovy` passam.

**Checkpoint**: O fragmento velado e a soma estão documentados e verificados pelo contrato.

---

## Phase 7: User Story 5 - Fase 5 — Conferência final e prova de não disrupção (Priority: P5)

**Goal**: Fazer a conferência final das opções antes da montagem e comprovar que a soma dos fragmentos não altera o comportamento atual, com mudança mínima.

**Independent Test**: Ler a regra de conferência/pendência no item 9 do Tipo 2 e conferir a pergunta única de visualização após a conferência e a exibição condicionada ao sim; executar as suítes de contrato, build, instalação e fixtures de integração; conferir 54 arquivos/29 flags e ausência de alteração em `src/main` e `pom.xml`.

### Tests for User Story 5

- [X] T020 [US5] Adicionar em `src/test/archetype-post-generate/PromptTypeContractTest.groovy` os checks da Fase 5: conferência final de todas as opções, pendência perguntada e depois valor padrão antes da montagem, pergunta única de visualização após a conferência final e exibição somente com sim, e cobertura completa dos contratos dos dois tipos de prompt.

### Implementation for User Story 5

- [X] T021 [US5] Adicionar em `README.md` a regra da conferência final e da pendência no item 9 do bloco Tipo 2, a pergunta única de visualização do fragmento velado após a conferência final e a exibição somente se a resposta for sim.
- [X] T022 [US5] Executar `mvn -B clean test` e confirmar todas as suítes de contrato do README (`src/test/archetype-post-generate/PromptTypeContractTest.groovy`, `src/test/archetype-post-generate/SpecFlagOptionsContractTest.groovy` e `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy`).
- [X] T023 [US5] Executar `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B clean integration-test` e confirmar que o build e as fixtures de integração passam.
- [X] T024 [US5] Confirmar 54 arquivos em `src/main/resources/llm-maven-flags-inference/` (48 Markdown e 6 JSON), 29 flags em `src/main/resources/META-INF/maven/archetype_metadata_required_properties/` e ausência de alteração em `src/main/`, `pom.xml` e `archetype-resources/`.

**Checkpoint**: O fluxo completo está coberto por contrato, builds e fixtures; nenhuma disrupção foi introduzida.

---

## Phase 8: Polish & Cross-Cutting Concerns

**Purpose**: Fechar a revisão de documentação, o roteiro manual e a verificação opcional do JAR instalado.

- [X] T025 Conferir (revisão somente leitura) que `README.md` não contém referências antigas à numeração do prompt fora dos blocos, que a referência ao “fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1)” permanece apenas onde o contrato exigir e que a estrutura do tópico está correta; registrar o resultado sem editar o arquivo.
- [X] T026 Executar o roteiro manual de `specs/039-opcao-de-questions-via-agente-nas/quickstart.md` (seções 1–3, cenário manual do tipo 2 e cenário manual do tipo 1) e confirmar os resultados esperados.
- [X] T027 Executar `mvn -B test "-Deda.verify.installed.jar=true"` e confirmar o contrato opcional do JAR instalado.

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: Sem dependência; pode começar imediatamente.
- **Foundational (Phase 2)**: Depende de Setup; bloqueia todas as fases de user story.
- **User Stories (Phase 3–7)**: Dependem de Foundational; seguem a ordem do PHASE-MAP: Fase 1 → Fase 2 → Fase 3 → Fase 4 → Fase 5.
- **Polish (Phase 8)**: Depende de todas as fases de feature.

### User Story Dependencies

- **User Story 1 (P1)**: Pode começar após Foundational (Phase 2); sem dependência de outras histórias.
- **User Story 2 (P2)**: Depende de Fase 1 (US1).
- **User Story 3 (P3)**: Depende de Fase 2 (US2).
- **User Story 4 (P4)**: Depende de Fase 3 (US3).
- **User Story 5 (P5)**: Depende de Fases 1, 2, 3 e 4 (US1 a US4).

### Within Each User Story

- Testes de contrato devem ser escritos e falhar antes da implementação.
- Primeiro as asserções em `PromptTypeContractTest.groovy`/`SpecFlagOptionsContractTest.groovy`, depois a edição correspondente em `README.md`, depois a execução de `mvn -B clean test`.
- A história só avança depois que seus checks de contrato passam.

### Parallel Opportunities

- Setup: T001 e T002 podem rodar em paralelo (arquivos diferentes).
- User Story 1: T004, T005 e T006 podem rodar em paralelo (três arquivos de teste diferentes).
- Não há paralelismo entre fases de feature: as dependências do PHASE-MAP são sequenciais.

---

## Parallel Example: User Story 1

```bash
# Testes da Fase 1 em arquivos diferentes (executar após Foundational):
Task: "T004 [US1] Adicionar checks da Fase 1 em src/test/archetype-post-generate/PromptTypeContractTest.groovy"
Task: "T005 [US1] Atualizar SpecFlagOptionsContractTest.groovy para o item 7/8 do Tipo 1"
Task: "T006 [US1] Atualizar ReadmeConsistencyTest.groovy para a nova numeração do prompt"
```

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Completar Phase 1: Setup.
2. Completar Phase 2: Foundational.
3. Completar Phase 3: User Story 1 (Fase 1 — Tipos de prompt e renumeração no README.md).
4. **STOP and VALIDATE**: testar a Fase 1 independentemente com `mvn -B clean test`.
5. Demonstrar o tópico com o item 1, a renumeração e o tipo 1 preservado.

### Incremental Delivery

1. Setup + Foundational → base de contrato pronta.
2. User Story 1 → testar independentemente → MVP.
3. User Story 2 → testar independentemente → tipo 2 curto documentado.
4. User Story 3 → testar independentemente → coleta interativa documentada.
5. User Story 4 → testar independentemente → fragmento velado e soma documentados.
6. User Story 5 → testar independentemente → conferência final e prova de não disrupção.

### Parallel Team Strategy

As fases de feature são sequenciais por dependência (Fase 1 → Fase 2 → Fase 3 → Fase 4 → Fase 5); o paralelismo fica restrito às tarefas marcadas com `[P]` dentro de Setup e da User Story 1.

---

## Notes

- `[P]` tasks = arquivos diferentes, sem dependência de tarefa incompleta.
- `[Story]` label mapeia a tarefa para a user story correspondente.
- Cada user story deve ser completável e testável de forma independente dentro da sua fase.
- Verifique os testes falhando antes da implementação.
- Faça commit após cada tarefa ou grupo lógico.
- Pare em cada checkpoint para validar a história independentemente.
- Evite: tarefas vagas, conflitos no mesmo arquivo, dependências entre histórias que quebrem a independência.

---

## Phase 9: Convergence

- [X] T028 Adicionar em `src/test/archetype-post-generate/PromptTypeContractTest.groovy` checks das referências de numeração atualizadas no README e dos bullets de introdução do tópico (item 7 `OPÇÕES DO ARCHETYPE` e os dois tipos de prompt), per plan: readme-prompt-contract verification (partial)
