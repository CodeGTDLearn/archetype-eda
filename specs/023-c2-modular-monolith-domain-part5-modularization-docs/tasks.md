# Tasks: DocumentaÃ§Ã£o do Sistema de ModularizaÃ§Ã£o C2

**Input**: Design documents from `/specs/023-c2-modular-monolith-domain-part5-modularization-docs/`

**Prerequisites**: `plan.md` (obrigatÃ³rio), `spec.md` (obrigatÃ³rio para as user stories), `research.md`, `data-model.md`, `contracts/`, `quickstart.md`.

**Tests**: Atualizar a suÃ­te existente nas Fases 1, 3 e 7; sem testes novos nas Fases 2, 4, 5 e 6. As tarefas de teste sÃ£o a prÃ³pria entrega da fase: alterar o check existente, nÃ£o criar uma suÃ­te nova.

**Organization**: As tarefas sÃ£o agrupadas por fase da feature. Cada fase Ã© implementÃ¡vel, testÃ¡vel e demonstrÃ¡vel isoladamente. A ordem Ã© obrigatÃ³ria: Fase 1 â†’ Fase 7.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: pode rodar em paralelo; exige arquivos diferentes e nenhuma dependÃªncia de tarefa incompleta.
- **[Story]**: user story da fase; exemplo: `[US1]`.
- Toda tarefa traz o caminho exato do arquivo ou o alvo do comando.

## Path Conventions

- MÃ³dulo raiz: `README.md`, `pom.xml`, `src/test/`, `src/main/resources/`.
- SuÃ­tes: `src/test/archetype-post-generate/`.
- Runner: `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- Fixtures: `src/test/resources/projects/`.
- Recursos do parcial: `src/test/resources/partial/`.
- CI: `.github/workflows/ci.yml`.
- DocumentaÃ§Ã£o da feature: `specs/023-c2-modular-monolith-domain-part5-modularization-docs/`.

## Mapa de fases

Leitura rÃ¡pida: **Fase** Ã© uma fatia entregÃ¡vel da feature (exemplo: Fase 1); **User Story** Ã© uma necessidade contada do ponto de vista de um ator (exemplo: US1); **PHASE-MAP** Ã© a tabela que liga cada fase da feature a uma fase do Tasks (exemplo: Fase 1 â†’ Phase 3); **anti-drift** Ã© a guarda que falha quando a documentaÃ§Ã£o se afasta do cÃ³digo (exemplo: a checagem 3.10); **check** Ã© uma verificaÃ§Ã£o numerada dentro de uma suÃ­te (exemplo: 3.9.11); **Ã¢ncora** Ã© o marcador `name` que permite link direto para uma seÃ§Ã£o (exemplo: `sistema-de-modularizacao-c2`); **contraprova** Ã© a alteraÃ§Ã£o temporÃ¡ria que prova que a guarda falha (exemplo: inserir "26 pastas" e conferir o erro). O glossÃ¡rio no fim do arquivo completa as definiÃ§Ãµes.

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Liberar os termos da F4 no teste | US1 | P1 | Phase 3 | â€” | Atualizar o check 3.9.11 de `ReadmeConsistencyTest.groovy`; sem testes novos |
| Fase 2 | Remover a contagem fixa de pastas do README | US2 | P2 | Phase 4 | Fase 1 | Sem testes novos; o check 3.3 continua verde |
| Fase 3 | Bloquear contagens de pastas no teste | US3 | P3 | Phase 5 | Fase 2 | Ampliar o check 3.3 de `ReadmeConsistencyTest.groovy`; sem testes novos |
| Fase 4 | Abrir a seÃ§Ã£o do sistema no README | US4 | P4 | Phase 6 | Fase 3 | Sem testes novos; validar pela leitura do README |
| Fase 5 | Documentar arquitetura, contrato e fonte Ãºnica | US5 | P5 | Phase 7 | Fase 4 | Sem testes novos; validar pela leitura do README |
| Fase 6 | Documentar orÃ¡culo, limites, testes e CI | US6 | P6 | Phase 8 | Fase 5 | Sem testes novos; validar pela leitura do README |
| Fase 7 | Guarda anti-drift da nova seÃ§Ã£o | US7 | P7 | Phase 9 | Fase 6 | Acrescentar o bloco 3.10 em `ReadmeConsistencyTest.groovy` com 12 checagens |

FASEAMENTO: DETECTADO (7 fases, via plano (tabela))

### Como executar por fase da feature

Caminho canÃ´nico: `/speckit-gen-implement` (pergunta por fase). Os prompts abaixo sÃ£o o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement` Implemente somente a Phase 3: User Story 1 - Fase 1 â€” Liberar os termos da F4 no teste. NÃ£o execute as demais.

- Fase 2:
  `/speckit.implement` Implemente somente a Phase 4: User Story 2 - Fase 2 â€” Remover a contagem fixa de pastas do README. Requer Fase 1. NÃ£o execute as demais.

- Fase 3:
  `/speckit.implement` Implemente somente a Phase 5: User Story 3 - Fase 3 â€” Bloquear contagens de pastas no teste. Requer Fase 2. NÃ£o execute as demais.

- Fase 4:
  `/speckit.implement` Implemente somente a Phase 6: User Story 4 - Fase 4 â€” Abrir a seÃ§Ã£o do sistema no README. Requer Fase 3. NÃ£o execute as demais.

- Fase 5:
  `/speckit.implement` Implemente somente a Phase 7: User Story 5 - Fase 5 â€” Documentar arquitetura, contrato e fonte Ãºnica. Requer Fase 4. NÃ£o execute as demais.

- Fase 6:
  `/speckit.implement` Implemente somente a Phase 8: User Story 6 - Fase 6 â€” Documentar orÃ¡culo, limites, testes e CI. Requer Fase 5. NÃ£o execute as demais.

- Fase 7:
  `/speckit.implement` Implemente somente a Phase 9: User Story 7 - Fase 7 â€” Guarda anti-drift da nova seÃ§Ã£o. Requer Fase 6. NÃ£o execute as demais.

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Confirmar o ambiente e os prÃ©-requisitos de produto. NÃ£o hÃ¡ escopo novo nesta fase.

- [X] T001 Confirmar os prÃ©-requisitos: branch `023-c2-modular-monolith-domain-part5-modularization-docs`, working tree limpo, `README.md` e `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` presentes, e `mvn -B test` verde com 54/54 suÃ­tes.

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Confirmar a linha de base e os alvos exatos que bloqueiam as histÃ³rias.

**âš ï¸ CRITICAL**: Nenhuma fase de user story comeÃ§a antes desta confirmaÃ§Ã£o.

- [X] T002 Confirmar o mapa e os alvos: 7 fases no `specs/023-c2-modular-monolith-domain-part5-modularization-docs/plan.md`; `README.md:78` (Ã­ndice), `README.md:680` (mapa), `README.md:1597` (inserÃ§Ã£o) e `README.md:2258-2265` (CI); check 3.3 em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy:113-117` e check 3.9.11 em `:384-389`.
- [X] T003 [P] Confirmar a linha de base do catÃ¡logo e do CI: 35 opÃ§Ãµes e 18 filesets no shell, 9 opÃ§Ãµes e 2 filesets no parcial; seis passos na ordem em `.github/workflows/ci.yml`; 0 dependÃªncias novas.

**Checkpoint**: Base confirmada. As fases de user story podem comeÃ§ar na ordem obrigatÃ³ria.

---

## Phase 3: User Story 1 - Fase 1 â€” Liberar os termos da F4 no teste (Priority: P1)

**Goal**: Permitir que o README documente a F4 concluÃ­da e o orÃ¡culo de paridade, mantendo a proibiÃ§Ã£o da fase anterior da fonte Ãºnica.

**Independent Test**: Rodar a checagem de consistÃªncia com o README atual e conferir que ela passa; inserir "Fase 4" ou "orÃ¡culo de paridade" e conferir que continua passando; inserir "Fase 3" e conferir que falha.

### Implementation for User Story 1

- [X] T004 [US1] Atualizar o check 3.9.11 em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy:384-389`: trocar o comentÃ¡rio, renomear para `3.9.11 the README does not promise roadmap Phase 3` e reduzir a condiÃ§Ã£o para `!text.contains("Fase 3")`.
- [X] T005 [US1] Validar a Fase 1 com `mvn -B test`, conferir 54/54 suÃ­tes, `Select-String -Path README.md -Pattern 'Fase 3'` com 0 ocorrÃªncias e `git diff -- README.md` vazio.

**Checkpoint**: O teste permite "Fase 4" e "orÃ¡culo de paridade"; "Fase 3" continua proibida; o README nÃ£o mudou.

---

## Phase 4: User Story 2 - Fase 2 â€” Remover a contagem fixa de pastas do README (Priority: P2)

**Goal**: Retirar do README a contagem fixa "22 pastas" e descrever o mecanismo "1 pasta = 1 cenÃ¡rio".

**Independent Test**: Ler a linha do mapa e conferir que ela descreve "1 pasta = 1 cenÃ¡rio"; procurar "22 pastas" e conferir que nÃ£o existe; rodar a checagem de consistÃªncia.

### Implementation for User Story 2

- [X] T006 [US2] Substituir a linha `README.md:680` por `â”‚    1 pasta = 1 cenÃ¡rio                       â”‚`, mantendo a mesma largura interna e o alinhamento da caixa ASCII.
- [X] T007 [US2] Validar a Fase 2 com `mvn -B test`, conferir `Select-String -Path README.md -Pattern '22 pastas'` com 0 ocorrÃªncias e `1 pasta = 1 cenÃ¡rio` com 1 ocorrÃªncia.

**Checkpoint**: O mapa descreve o mecanismo e nÃ£o publica mais a contagem fixa.

---

## Phase 5: User Story 3 - Fase 3 â€” Bloquear contagens de pastas no teste (Priority: P3)

**Goal**: Fazer a checagem de consistÃªncia falhar se uma contagem fixa de pastas voltar.

**Independent Test**: Rodar a checagem com o README atual e conferir que passa; inserir uma linha com um nÃºmero e a palavra "pastas" e conferir que falha; restaurar o README.

### Implementation for User Story 3

- [X] T008 [US3] Ampliar o check 3.3 em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy:113-117`: renomear para `3.3 the README does not hard-code the test or fixture counts` e acrescentar `pastas` ao grupo `(?:suites|suÃ­tes|checks|fixtures|pastas)`.
- [X] T009 [US3] Fazer a contraprova em `README.md`: copiar para `target/README.backup`, inserir uma linha `26 pastas`, rodar `mvn -B test` e conferir a falha do check 3.3; restaurar o README e rodar `mvn -B test` de novo.

**Checkpoint**: O check 3.3 bloqueia contagens de pastas, suÃ­tes, checks e fixtures.

---

## Phase 6: User Story 4 - Fase 4 â€” Abrir a seÃ§Ã£o do sistema no README (Priority: P4)

**Goal**: Criar a visÃ£o ponta a ponta do sistema C2, com topologia, duas rotas e exemplo Cliente â†’ Produto.

**Independent Test**: Ler a nova seÃ§Ã£o e conferir a topologia, as duas rotas, o diagrama e o exemplo; conferir o item no Ã­ndice; rodar a checagem de consistÃªncia.

### Implementation for User Story 4

- [X] T010 [US4] Adicionar o item `- <a href="#sistema-de-modularizacao-c2">Sistema de ModularizaÃ§Ã£o C2 ðŸ§­</a>` no Ã­ndice de `README.md:78`, entre `#archetype-parcial` e `#acrescentando-novas-flags`.
- [X] T011 [US4] Inserir em `README.md:1597`, antes de `<a id="acrescentando-novas-flags" name=`, a Ã¢ncora `sistema-de-modularizacao-c2`, o tÃ­tulo `## Sistema de ModularizaÃ§Ã£o C2 ðŸ§­` e a introduÃ§Ã£o da seÃ§Ã£o.
- [X] T012 [US4] Escrever a subseÃ§Ã£o 1 (topologia e limites) em `README.md` com `C2`, `C1`, `1 app`, `1 POM`, `1 jar`, `N pacotes`, `extraÃ§Ã£o futura`, `sem migraÃ§Ã£o`, `uma funcionalidade por execuÃ§Ã£o`, `35 opÃ§Ãµes`, `18 filesets`, `9 opÃ§Ãµes` e `2 filesets`; citar `data-model.md` (`ReadmeSystemSection`, `Subsection`).
- [X] T013 [US4] Escrever a subseÃ§Ã£o 2 (as duas rotas) em `README.md` com `shell`, `parcial`, `cria a aplicaÃ§Ã£o`, `acrescenta uma funcionalidade`, os dois comandos de instalaÃ§Ã£o, o sentinela `__eda_partial_sentinel__` e o diagrama ASCII das duas rotas.
- [X] T014 [US4] Escrever a subseÃ§Ã£o 3 (exemplo) em `README.md` com `clinica-dr-antonio`, `br.com.drantonio`, `Cliente`, `Produto`, os dois contratos em `src/test/resources/br/com/drantonio/.../contract/contract.json` e a Ã¡rvore final.
- [X] T015 [US4] Validar a Fase 4 com `mvn -B test`, conferir a Ã¢ncora, o Ã­ndice, o diagrama e o exemplo via `Select-String`, e confirmar 0 ocorrÃªncias de "Fase 3".

**Checkpoint**: A seÃ§Ã£o estÃ¡ aberta com topologia, rotas e exemplo; o Ã­ndice aponta para ela.

---

## Phase 7: User Story 5 - Fase 5 â€” Documentar arquitetura, contrato e fonte Ãºnica (Priority: P5)

**Goal**: Explicar o nÃºcleo compartilhado, o pacote por funcionalidade, o contrato por funcionalidade, a fonte Ãºnica e a guarda.

**Independent Test**: Ler as subseÃ§Ãµes 4 a 7 e conferir o nÃºcleo, a funcionalidade, o contrato, a fonte Ãºnica, a guarda e o catÃ¡logo; rodar a checagem de consistÃªncia.

### Implementation for User Story 5

- [X] T016 [US5] Escrever a subseÃ§Ã£o 4 (nÃºcleo e funcionalidade) em `README.md` com `ApiStarter.java`, `config/authentication`, `config/properties`, `config/routes`, `<PACKAGE BASE>.<entity_package_name>`, `4 peÃ§as`, `3 vinculadas` e `nÃ£o tem pasta config`; citar `data-model.md` (`Subsection`).
- [X] T017 [US5] Escrever a subseÃ§Ã£o 5 (contrato por funcionalidade) em `README.md` com `src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json`, `src/test/java/<pacote base>/<entity_package_name>/contract/`, `nÃ£o sobrescreve` e `1 contrato por funcionalidade`.
- [X] T018 [US5] Escrever a subseÃ§Ã£o 6 (fonte Ãºnica e guarda) em `README.md` com `src/main/resources/archetype-resources/`, `14 modelos`, `13`, `1 entidade transformada`, `0 cÃ³pias locais`, `generate-resources`, `target/generated-resources/` e `guarda`.
- [X] T019 [US5] Escrever a subseÃ§Ã£o 7 (catÃ¡logo) em `README.md` com `35 opÃ§Ãµes`, `18 filesets`, `9 opÃ§Ãµes`, `2 filesets`, `nenhuma opÃ§Ã£o nova` e `nÃ£o misturar`.
- [X] T020 [US5] Validar a Fase 5 com `mvn -B test`, conferir os tokens das subseÃ§Ãµes 4â€“7 via `Select-String` e confirmar 0 ocorrÃªncias de `src/test/resources/contracts/contract.json`.

**Checkpoint**: A arquitetura, o contrato, a fonte Ãºnica, a guarda e o catÃ¡logo estÃ£o documentados.

---

## Phase 8: User Story 6 - Fase 6 â€” Documentar orÃ¡culo, limites, testes e CI (Priority: P6)

**Goal**: Explicar o orÃ¡culo de paridade, os limites, o pipeline de testes e a integraÃ§Ã£o contÃ­nua, e atualizar a seÃ§Ã£o de CI para os seis passos.

**Independent Test**: Ler as subseÃ§Ãµes 8 a 11 e conferir o orÃ¡culo, os limites, os seis comandos e a seÃ§Ã£o de CI; rodar a checagem de consistÃªncia.

### Implementation for User Story 6

- [X] T021 [US6] Escrever a subseÃ§Ã£o 8 (orÃ¡culo de paridade) em `README.md` com `orÃ¡culo de paridade`, `20 arquivos`, `4 classes principais`, `15 arquivos de contrato`, `1 contrato JSON`, a normalizaÃ§Ã£o de `pacote base`, `entity_package_name` e `entity_name`, os trÃªs rÃ³tulos, `-Deda.verify.parity=true`, `opt-in`, `nÃ£o Ã© produÃ§Ã£o` e `nÃ£o compara o app inteiro`; citar `contracts/readme-system-section.md` (seÃ§Ã£o 8).
- [X] T022 [US6] Escrever a subseÃ§Ã£o 9 (limites e nÃ£o-objetivos) em `README.md` com `C1`, `migraÃ§Ã£o`, `uma funcionalidade por execuÃ§Ã£o`, `3 peÃ§as de autenticaÃ§Ã£o`, `POM mÃ­nimo`, `mÃºltiplas funcionalidades` e `byte a byte`; citar `contracts/readme-system-section.md` (seÃ§Ã£o 9).
- [X] T023 [US6] Escrever a subseÃ§Ã£o 10 (testes e CI) em `README.md` com os seis comandos do pipeline e o link para `#testabilidade-como-rodar-maven`.
- [X] T024 [US6] Escrever a subseÃ§Ã£o 11 (para se aprofundar) em `README.md` com links para `#modularizacao-da-aplicacao`, `#archetype-parcial`, `#testabilidade`, `#flags-do-mvn-archetype-generate` e `#instalacao`.
- [X] T025 [US6] Substituir a subseÃ§Ã£o `CI (GitHub Actions)` de `README.md:2258-2265` para descrever os seis passos atuais, na ordem do `.github/workflows/ci.yml`, sem publicar contagens de suÃ­tes, checks ou fixtures.
- [X] T026 [US6] Validar a Fase 6 com `mvn -B test`, conferir os tokens do orÃ¡culo, limites e seis comandos via `Select-String`, e confirmar 0 ocorrÃªncias de "Fase 3" e "22 pastas".

**Checkpoint**: O orÃ¡culo, os limites, os testes e a CI estÃ£o documentados e a seÃ§Ã£o de CI reflete o workflow.

---

## Phase 9: User Story 7 - Fase 7 â€” Guarda anti-drift da nova seÃ§Ã£o (Priority: P7)

**Goal**: Impedir que a nova seÃ§Ã£o e o pipeline de CI desapareÃ§am ou divirjam sem falhar o build.

**Independent Test**: Rodar o build e conferir que as 12 checagens novas passam; remover um token obrigatÃ³rio de uma cÃ³pia da seÃ§Ã£o e conferir que a checagem correspondente falha; restaurar o README.

### Implementation for User Story 7

- [X] T027 [US7] Inserir em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy`, antes do `println ""` final, os recortes `systemStart`/`systemEnd`/`system` e `ciStart`/`ciEnd`/`ciSection`, e as checagens 3.10.1 a 3.10.5; citar `contracts/readme-consistency-checks.md` (seÃ§Ã£o 3) e `data-model.md` (`ConsistencyCheck`; o campo `scope`).
- [X] T028 [US7] Acrescentar em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` as checagens 3.10.6 a 3.10.12, incluindo o orÃ¡culo, os limites, o exemplo, o catÃ¡logo, os seis comandos da CI em ordem crescente (3.10.10), a distinÃ§Ã£o teste/produÃ§Ã£o e a existÃªncia das Ã¢ncoras citadas (3.10.12).
- [X] T029 [US7] Validar a Fase 7 com `mvn -B clean test`, conferir 54/54 suÃ­tes e `PASS: 3.10.1` atÃ© `PASS: 3.10.12` no log.
- [X] T030 [US7] Fazer a contraprova da guarda: copiar `README.md` para `target/README.backup`, remover "orÃ¡culo de paridade", rodar `mvn -B test` e conferir a falha do check 3.10.6; restaurar o README, remover o link `#instalacao`, rodar de novo e conferir a falha do check 3.10.12; restaurar e rodar `mvn -B clean test`.

**Checkpoint**: As 12 checagens anti-drift passam e falham quando um token obrigatÃ³rio desaparece.

---

## Phase 10: Polish & Cross-Cutting Concerns

**Purpose**: VerificaÃ§Ã£o final da feature; nenhuma alteraÃ§Ã£o de produÃ§Ã£o.

- [X] T031 [P] Rodar `mvn -B clean test` e confirmar 54/54 suÃ­tes.
- [X] T032 [P] Rodar `git status --short` e `git diff --stat`; confirmar que o diff toca apenas `README.md`, `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` e `specs/023-c2-modular-monolith-domain-part5-modularization-docs/`.
- [X] T033 [P] Confirmar que `specs/018`, `specs/020`, `specs/021` e `specs/022` permanecem intactas; 0 mudanÃ§as em cÃ³digo de produÃ§Ã£o, catÃ¡logo, opÃ§Ãµes, filesets ou comportamento; 0 opÃ§Ãµes novas.

**Checkpoint**: Feature concluÃ­da, build verde e escopo preservado.

---

## DependÃªncias & Ordem de ExecuÃ§Ã£o

### Phase Dependencies

- **Setup (Phase 1)**: sem dependÃªncia; comeÃ§a imediatamente.
- **Foundational (Phase 2)**: depende do Setup; bloqueia todas as fases de user story.
- **User Stories (Phase 3â€“9)**: cada uma depende da anterior, conforme o PHASE-MAP; a ordem Ã© Fase 1 â†’ Fase 7.
- **Polish (Phase 10)**: depende de todas as fases de feature.

### User Story Dependencies

- **User Story 1 (P1)**: depende do Foundational; sem dependÃªncia de outra histÃ³ria.
- **User Story 2 (P2)**: depende da Fase 1.
- **User Story 3 (P3)**: depende da Fase 2.
- **User Story 4 (P4)**: depende da Fase 3.
- **User Story 5 (P5)**: depende da Fase 4.
- **User Story 6 (P6)**: depende da Fase 5.
- **User Story 7 (P7)**: depende da Fase 6.

### Within Each User Story

- A mudanÃ§a vem antes da validaÃ§Ã£o.
- Nas Fases 1, 3 e 7, a mudanÃ§a Ã© no check existente; nÃ£o hÃ¡ teste separado da mudanÃ§a.
- A contraprova altera o README temporariamente e restaura antes do build final.

### Parallel Opportunities

- T003 pode rodar em paralelo com T002 (alvos diferentes).
- T031, T032 e T033 podem rodar em paralelo no Polish.
- As demais tarefas da mesma fase editam o mesmo arquivo e sÃ£o sequenciais.

---

## Parallel Example: Foundational e Polish

```bash
# Foundational: mapa/Ã¢ncoras e catÃ¡logo/CI sÃ£o alvos diferentes
Task: "Confirmar o mapa e os alvos em README.md e ReadmeConsistencyTest.groovy"
Task: "Confirmar 35/18, 9/2 e os seis passos do ci.yml"

# Polish: build, diff e integridade histÃ³rica sÃ£o verificaÃ§Ãµes independentes
Task: "Rodar mvn -B clean test"
Task: "Conferir git status e git diff --stat"
Task: "Conferir specs/018..022 intactas e 0 mudanÃ§as de produÃ§Ã£o"
```

---

## Implementation Strategy

### Primeira fatia (User Story 1)

1. Concluir Phase 1: Setup.
2. Concluir Phase 2: Foundational.
3. Concluir Phase 3: User Story 1.
4. **PARAR e VALIDAR**: rodar `mvn -B test` e conferir a permissÃ£o de "Fase 4".
5. Esta feature nÃ£o declara MVP; a Fase 1 Ã© a primeira fatia de compatibilidade.

### Entrega incremental

1. Fase 1: libera o vocabulÃ¡rio.
2. Fase 2: corrige a contagem de pastas.
3. Fase 3: bloqueia a contagem de pastas.
4. Fase 4: abre a seÃ§Ã£o com topologia, rotas e exemplo.
5. Fase 5: documenta arquitetura, contrato e fonte Ãºnica.
6. Fase 6: documenta orÃ¡culo, limites, testes e CI.
7. Fase 7: instala a guarda anti-drift.
8. Polish: verifica build, diff e integridade histÃ³rica.

Cada fase acrescenta valor sem quebrar a anterior; a ordem Ã© obrigatÃ³ria.

---

## Notes

- `[P]` = arquivos diferentes e sem dependÃªncia de tarefa incompleta.
- `[Story]` liga a tarefa Ã  user story para rastreabilidade.
- Cada fase Ã© completÃ¡vel e testÃ¡vel isoladamente.
- NÃ£o criar suÃ­te nova; a suÃ­te existente Ã© `ReadmeConsistencyTest.groovy`.
- NÃ£o alterar `.github/workflows/ci.yml`; ele Ã© fonte de verdade dos seis passos.
- NÃ£o alterar `specs/018` a `specs/022`; sÃ£o registros histÃ³ricos.
- Evitar tarefas vagas e conflitos no mesmo arquivo.

## GlossÃ¡rio

| Termo | ExplicaÃ§Ã£o simples | Onde aparece |
|---|---|---|
| Fase | Fatia do trabalho implementÃ¡vel, testÃ¡vel e demonstrÃ¡vel sozinha. | Mapa de fases |
| User Story | DescriÃ§Ã£o curta de uma necessidade de quem usa o sistema. | Mapa de fases |
| Prioridade (P) | Ordem de importÃ¢ncia; P1 vem antes de P2. | Mapa de fases |
| Tarefa (T) | Menor unidade executÃ¡vel do tasks.md, com caminho de arquivo. | Todo o documento |
| Check | VerificaÃ§Ã£o numerada dentro de uma suÃ­te. | Fases 1, 3 e 7 |
| SuÃ­te | Conjunto de verificaÃ§Ãµes automÃ¡ticas em um arquivo `.groovy`. | ConvenÃ§Ãµes |
| Runner | Programa que executa todas as suÃ­tes Groovy do projeto. | ConvenÃ§Ãµes |
| Anti-drift | Guarda que falha quando a documentaÃ§Ã£o se afasta do cÃ³digo. | Fase 7 |
| Ã‚ncora | Marcador `name` no HTML que permite link direto para uma seÃ§Ã£o. | Fases 4â€“6 |
| Contraprova | AlteraÃ§Ã£o temporÃ¡ria que prova que a guarda falha. | Fases 3 e 7 |
| CI | IntegraÃ§Ã£o contÃ­nua: execuÃ§Ã£o automÃ¡tica de build e testes. | Fase 6 |
| Polish | Fase final de verificaÃ§Ã£o e acabamento. | Phase 10 |
| README | Arquivo de apresentaÃ§Ã£o e documentaÃ§Ã£o do projeto. | Todo o documento |
| CatÃ¡logo | Lista de opÃ§Ãµes e filesets que o gerador conhece. | Fase 5 |
| Fileset | Grupo de arquivos copiados juntos numa geraÃ§Ã£o. | Fase 5 |
