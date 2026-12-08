# Tasks: Documentação do Sistema de Modularização C2

**Input**: Design documents from `/specs/023-c2-modular-monolith-domain-part5-modularization-docs/`

**Prerequisites**: `plan.md` (obrigatório), `spec.md` (obrigatório para as user stories), `research.md`, `data-model.md`, `contracts/`, `quickstart.md`.

**Tests**: Atualizar a suíte existente nas Fases 1, 3 e 7; sem testes novos nas Fases 2, 4, 5 e 6. As tarefas de teste são a própria entrega da fase: alterar o check existente, não criar uma suíte nova.

**Organization**: As tarefas são agrupadas por fase da feature. Cada fase é implementável, testável e demonstrável isoladamente. A ordem é obrigatória: Fase 1 → Fase 7.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: pode rodar em paralelo; exige arquivos diferentes e nenhuma dependência de tarefa incompleta.
- **[Story]**: user story da fase; exemplo: `[US1]`.
- Toda tarefa traz o caminho exato do arquivo ou o alvo do comando.

## Path Conventions

- Módulo raiz: `README.md`, `pom.xml`, `src/test/`, `src/main/resources/`.
- Suítes: `src/test/archetype-post-generate/`.
- Runner: `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- Fixtures: `src/test/resources/projects/`.
- Recursos do parcial: `src/test/resources/partial/`.
- CI: `.github/workflows/ci.yml`.
- Documentação da feature: `specs/023-c2-modular-monolith-domain-part5-modularization-docs/`.

## Mapa de fases

Leitura rápida: **Fase** é uma fatia entregável da feature (exemplo: Fase 1); **User Story** é uma necessidade contada do ponto de vista de um ator (exemplo: US1); **PHASE-MAP** é a tabela que liga cada fase da feature a uma fase do Tasks (exemplo: Fase 1 → Phase 3); **anti-drift** é a guarda que falha quando a documentação se afasta do código (exemplo: a checagem 3.10); **check** é uma verificação numerada dentro de uma suíte (exemplo: 3.9.11); **âncora** é o marcador `name` que permite link direto para uma seção (exemplo: `sistema-de-modularizacao-c2`); **contraprova** é a alteração temporária que prova que a guarda falha (exemplo: inserir "26 pastas" e conferir o erro). O glossário no fim do arquivo completa as definições.

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Liberar os termos da F4 no teste | US1 | P1 | Phase 3 | — | Atualizar o check 3.9.11 de `ReadmeConsistencyTest.groovy`; sem testes novos |
| Fase 2 | Remover a contagem fixa de pastas do README | US2 | P2 | Phase 4 | Fase 1 | Sem testes novos; o check 3.3 continua verde |
| Fase 3 | Bloquear contagens de pastas no teste | US3 | P3 | Phase 5 | Fase 2 | Ampliar o check 3.3 de `ReadmeConsistencyTest.groovy`; sem testes novos |
| Fase 4 | Abrir a seção do sistema no README | US4 | P4 | Phase 6 | Fase 3 | Sem testes novos; validar pela leitura do README |
| Fase 5 | Documentar arquitetura, contrato e fonte única | US5 | P5 | Phase 7 | Fase 4 | Sem testes novos; validar pela leitura do README |
| Fase 6 | Documentar oráculo, limites, testes e CI | US6 | P6 | Phase 8 | Fase 5 | Sem testes novos; validar pela leitura do README |
| Fase 7 | Guarda anti-drift da nova seção | US7 | P7 | Phase 9 | Fase 6 | Acrescentar o bloco 3.10 em `ReadmeConsistencyTest.groovy` com 12 checagens |

FASEAMENTO: DETECTADO (7 fases, via plano (tabela))

### Como executar por fase da feature

Caminho canônico: `/speckit-gen-implement` (pergunta por fase). Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement` Implemente somente a Phase 3: User Story 1 - Fase 1 — Liberar os termos da F4 no teste. Não execute as demais.

- Fase 2:
  `/speckit.implement` Implemente somente a Phase 4: User Story 2 - Fase 2 — Remover a contagem fixa de pastas do README. Requer Fase 1. Não execute as demais.

- Fase 3:
  `/speckit.implement` Implemente somente a Phase 5: User Story 3 - Fase 3 — Bloquear contagens de pastas no teste. Requer Fase 2. Não execute as demais.

- Fase 4:
  `/speckit.implement` Implemente somente a Phase 6: User Story 4 - Fase 4 — Abrir a seção do sistema no README. Requer Fase 3. Não execute as demais.

- Fase 5:
  `/speckit.implement` Implemente somente a Phase 7: User Story 5 - Fase 5 — Documentar arquitetura, contrato e fonte única. Requer Fase 4. Não execute as demais.

- Fase 6:
  `/speckit.implement` Implemente somente a Phase 8: User Story 6 - Fase 6 — Documentar oráculo, limites, testes e CI. Requer Fase 5. Não execute as demais.

- Fase 7:
  `/speckit.implement` Implemente somente a Phase 9: User Story 7 - Fase 7 — Guarda anti-drift da nova seção. Requer Fase 6. Não execute as demais.

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Confirmar o ambiente e os pré-requisitos de produto. Não há escopo novo nesta fase.

- [ ] T001 Confirmar os pré-requisitos: branch `023-c2-modular-monolith-domain-part5-modularization-docs`, working tree limpo, `README.md` e `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` presentes, e `mvn -B test` verde com 54/54 suítes.

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Confirmar a linha de base e os alvos exatos que bloqueiam as histórias.

**⚠️ CRITICAL**: Nenhuma fase de user story começa antes desta confirmação.

- [ ] T002 Confirmar o mapa e os alvos: 7 fases no `specs/023-c2-modular-monolith-domain-part5-modularization-docs/plan.md`; `README.md:78` (índice), `README.md:680` (mapa), `README.md:1597` (inserção) e `README.md:2258-2265` (CI); check 3.3 em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy:113-117` e check 3.9.11 em `:384-389`.
- [ ] T003 [P] Confirmar a linha de base do catálogo e do CI: 35 opções e 18 filesets no shell, 9 opções e 2 filesets no parcial; seis passos na ordem em `.github/workflows/ci.yml`; 0 dependências novas.

**Checkpoint**: Base confirmada. As fases de user story podem começar na ordem obrigatória.

---

## Phase 3: User Story 1 - Fase 1 — Liberar os termos da F4 no teste (Priority: P1)

**Goal**: Permitir que o README documente a F4 concluída e o oráculo de paridade, mantendo a proibição da fase anterior da fonte única.

**Independent Test**: Rodar a checagem de consistência com o README atual e conferir que ela passa; inserir "Fase 4" ou "oráculo de paridade" e conferir que continua passando; inserir "Fase 3" e conferir que falha.

### Implementation for User Story 1

- [ ] T004 [US1] Atualizar o check 3.9.11 em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy:384-389`: trocar o comentário, renomear para `3.9.11 the README does not promise roadmap Phase 3` e reduzir a condição para `!text.contains("Fase 3")`.
- [ ] T005 [US1] Validar a Fase 1 com `mvn -B test`, conferir 54/54 suítes, `Select-String -Path README.md -Pattern 'Fase 3'` com 0 ocorrências e `git diff -- README.md` vazio.

**Checkpoint**: O teste permite "Fase 4" e "oráculo de paridade"; "Fase 3" continua proibida; o README não mudou.

---

## Phase 4: User Story 2 - Fase 2 — Remover a contagem fixa de pastas do README (Priority: P2)

**Goal**: Retirar do README a contagem fixa "22 pastas" e descrever o mecanismo "1 pasta = 1 cenário".

**Independent Test**: Ler a linha do mapa e conferir que ela descreve "1 pasta = 1 cenário"; procurar "22 pastas" e conferir que não existe; rodar a checagem de consistência.

### Implementation for User Story 2

- [ ] T006 [US2] Substituir a linha `README.md:680` por `│    1 pasta = 1 cenário                       │`, mantendo a mesma largura interna e o alinhamento da caixa ASCII.
- [ ] T007 [US2] Validar a Fase 2 com `mvn -B test`, conferir `Select-String -Path README.md -Pattern '22 pastas'` com 0 ocorrências e `1 pasta = 1 cenário` com 1 ocorrência.

**Checkpoint**: O mapa descreve o mecanismo e não publica mais a contagem fixa.

---

## Phase 5: User Story 3 - Fase 3 — Bloquear contagens de pastas no teste (Priority: P3)

**Goal**: Fazer a checagem de consistência falhar se uma contagem fixa de pastas voltar.

**Independent Test**: Rodar a checagem com o README atual e conferir que passa; inserir uma linha com um número e a palavra "pastas" e conferir que falha; restaurar o README.

### Implementation for User Story 3

- [ ] T008 [US3] Ampliar o check 3.3 em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy:113-117`: renomear para `3.3 the README does not hard-code the test or fixture counts` e acrescentar `pastas` ao grupo `(?:suites|suítes|checks|fixtures|pastas)`.
- [ ] T009 [US3] Fazer a contraprova em `README.md`: copiar para `target/README.backup`, inserir uma linha `26 pastas`, rodar `mvn -B test` e conferir a falha do check 3.3; restaurar o README e rodar `mvn -B test` de novo.

**Checkpoint**: O check 3.3 bloqueia contagens de pastas, suítes, checks e fixtures.

---

## Phase 6: User Story 4 - Fase 4 — Abrir a seção do sistema no README (Priority: P4)

**Goal**: Criar a visão ponta a ponta do sistema C2, com topologia, duas rotas e exemplo Cliente → Produto.

**Independent Test**: Ler a nova seção e conferir a topologia, as duas rotas, o diagrama e o exemplo; conferir o item no índice; rodar a checagem de consistência.

### Implementation for User Story 4

- [ ] T010 [US4] Adicionar o item `- <a href="#sistema-de-modularizacao-c2">Sistema de Modularização C2 🧭</a>` no índice de `README.md:78`, entre `#archetype-parcial` e `#acrescentando-novas-flags`.
- [ ] T011 [US4] Inserir em `README.md:1597`, antes de `<a id="acrescentando-novas-flags" name=`, a âncora `sistema-de-modularizacao-c2`, o título `## Sistema de Modularização C2 🧭` e a introdução da seção.
- [ ] T012 [US4] Escrever a subseção 1 (topologia e limites) em `README.md` com `C2`, `C1`, `1 app`, `1 POM`, `1 jar`, `N pacotes`, `extração futura`, `sem migração`, `uma funcionalidade por execução`, `35 opções`, `18 filesets`, `9 opções` e `2 filesets`; citar `data-model.md` (`ReadmeSystemSection`, `Subsection`).
- [ ] T013 [US4] Escrever a subseção 2 (as duas rotas) em `README.md` com `shell`, `parcial`, `cria a aplicação`, `acrescenta uma funcionalidade`, os dois comandos de instalação, o sentinela `__eda_partial_sentinel__` e o diagrama ASCII das duas rotas.
- [ ] T014 [US4] Escrever a subseção 3 (exemplo) em `README.md` com `clinica-dr-antonio`, `br.com.drantonio`, `Cliente`, `Produto`, os dois contratos em `src/test/resources/br/com/drantonio/.../contract/contract.json` e a árvore final.
- [ ] T015 [US4] Validar a Fase 4 com `mvn -B test`, conferir a âncora, o índice, o diagrama e o exemplo via `Select-String`, e confirmar 0 ocorrências de "Fase 3".

**Checkpoint**: A seção está aberta com topologia, rotas e exemplo; o índice aponta para ela.

---

## Phase 7: User Story 5 - Fase 5 — Documentar arquitetura, contrato e fonte única (Priority: P5)

**Goal**: Explicar o núcleo compartilhado, o pacote por funcionalidade, o contrato por funcionalidade, a fonte única e a guarda.

**Independent Test**: Ler as subseções 4 a 7 e conferir o núcleo, a funcionalidade, o contrato, a fonte única, a guarda e o catálogo; rodar a checagem de consistência.

### Implementation for User Story 5

- [ ] T016 [US5] Escrever a subseção 4 (núcleo e funcionalidade) em `README.md` com `ApiStarter.java`, `config/authentication`, `config/properties`, `config/routes`, `<PACKAGE BASE>.<entity_package_name>`, `4 peças`, `3 vinculadas` e `não tem pasta config`; citar `data-model.md` (`Subsection`).
- [ ] T017 [US5] Escrever a subseção 5 (contrato por funcionalidade) em `README.md` com `src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json`, `src/test/java/<pacote base>/<entity_package_name>/contract/`, `não sobrescreve` e `1 contrato por funcionalidade`.
- [ ] T018 [US5] Escrever a subseção 6 (fonte única e guarda) em `README.md` com `src/main/resources/archetype-resources/`, `14 modelos`, `13`, `1 entidade transformada`, `0 cópias locais`, `generate-resources`, `target/generated-resources/` e `guarda`.
- [ ] T019 [US5] Escrever a subseção 7 (catálogo) em `README.md` com `35 opções`, `18 filesets`, `9 opções`, `2 filesets`, `nenhuma opção nova` e `não misturar`.
- [ ] T020 [US5] Validar a Fase 5 com `mvn -B test`, conferir os tokens das subseções 4–7 via `Select-String` e confirmar 0 ocorrências de `src/test/resources/contracts/contract.json`.

**Checkpoint**: A arquitetura, o contrato, a fonte única, a guarda e o catálogo estão documentados.

---

## Phase 8: User Story 6 - Fase 6 — Documentar oráculo, limites, testes e CI (Priority: P6)

**Goal**: Explicar o oráculo de paridade, os limites, o pipeline de testes e a integração contínua, e atualizar a seção de CI para os seis passos.

**Independent Test**: Ler as subseções 8 a 11 e conferir o oráculo, os limites, os seis comandos e a seção de CI; rodar a checagem de consistência.

### Implementation for User Story 6

- [ ] T021 [US6] Escrever a subseção 8 (oráculo de paridade) em `README.md` com `oráculo de paridade`, `20 arquivos`, `4 classes principais`, `15 arquivos de contrato`, `1 contrato JSON`, a normalização de `pacote base`, `entity_package_name` e `entity_name`, os três rótulos, `-Deda.verify.parity=true`, `opt-in`, `não é produção` e `não compara o app inteiro`; citar `contracts/readme-system-section.md` (seção 8).
- [ ] T022 [US6] Escrever a subseção 9 (limites e não-objetivos) em `README.md` com `C1`, `migração`, `uma funcionalidade por execução`, `3 peças de autenticação`, `POM mínimo`, `múltiplas funcionalidades` e `byte a byte`; citar `contracts/readme-system-section.md` (seção 9).
- [ ] T023 [US6] Escrever a subseção 10 (testes e CI) em `README.md` com os seis comandos do pipeline e o link para `#testabilidade-como-rodar-maven`.
- [ ] T024 [US6] Escrever a subseção 11 (para se aprofundar) em `README.md` com links para `#modularizacao-da-aplicacao`, `#archetype-parcial`, `#testabilidade`, `#flags-do-mvn-archetype-generate` e `#instalacao`.
- [ ] T025 [US6] Substituir a subseção `CI (GitHub Actions)` de `README.md:2258-2265` para descrever os seis passos atuais, na ordem do `.github/workflows/ci.yml`, sem publicar contagens de suítes, checks ou fixtures.
- [ ] T026 [US6] Validar a Fase 6 com `mvn -B test`, conferir os tokens do oráculo, limites e seis comandos via `Select-String`, e confirmar 0 ocorrências de "Fase 3" e "22 pastas".

**Checkpoint**: O oráculo, os limites, os testes e a CI estão documentados e a seção de CI reflete o workflow.

---

## Phase 9: User Story 7 - Fase 7 — Guarda anti-drift da nova seção (Priority: P7)

**Goal**: Impedir que a nova seção e o pipeline de CI desapareçam ou divirjam sem falhar o build.

**Independent Test**: Rodar o build e conferir que as 12 checagens novas passam; remover um token obrigatório de uma cópia da seção e conferir que a checagem correspondente falha; restaurar o README.

### Implementation for User Story 7

- [ ] T027 [US7] Inserir em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy`, antes do `println ""` final, os recortes `systemStart`/`systemEnd`/`system` e `ciStart`/`ciEnd`/`ciSection`, e as checagens 3.10.1 a 3.10.5; citar `contracts/readme-consistency-checks.md` (seção 3) e `data-model.md` (`ConsistencyCheck`; o campo `scope`).
- [ ] T028 [US7] Acrescentar em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` as checagens 3.10.6 a 3.10.12, incluindo o oráculo, os limites, o exemplo, o catálogo, os seis comandos da CI em ordem crescente (3.10.10), a distinção teste/produção e a existência das âncoras citadas (3.10.12).
- [ ] T029 [US7] Validar a Fase 7 com `mvn -B clean test`, conferir 54/54 suítes e `PASS: 3.10.1` até `PASS: 3.10.12` no log.
- [ ] T030 [US7] Fazer a contraprova da guarda: copiar `README.md` para `target/README.backup`, remover "oráculo de paridade", rodar `mvn -B test` e conferir a falha do check 3.10.6; restaurar o README, remover o link `#instalacao`, rodar de novo e conferir a falha do check 3.10.12; restaurar e rodar `mvn -B clean test`.

**Checkpoint**: As 12 checagens anti-drift passam e falham quando um token obrigatório desaparece.

---

## Phase 10: Polish & Cross-Cutting Concerns

**Purpose**: Verificação final da feature; nenhuma alteração de produção.

- [ ] T031 [P] Rodar `mvn -B clean test` e confirmar 54/54 suítes.
- [ ] T032 [P] Rodar `git status --short` e `git diff --stat`; confirmar que o diff toca apenas `README.md`, `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` e `specs/023-c2-modular-monolith-domain-part5-modularization-docs/`.
- [ ] T033 [P] Confirmar que `specs/018`, `specs/020`, `specs/021` e `specs/022` permanecem intactas; 0 mudanças em código de produção, catálogo, opções, filesets ou comportamento; 0 opções novas.

**Checkpoint**: Feature concluída, build verde e escopo preservado.

---

## Dependências & Ordem de Execução

### Phase Dependencies

- **Setup (Phase 1)**: sem dependência; começa imediatamente.
- **Foundational (Phase 2)**: depende do Setup; bloqueia todas as fases de user story.
- **User Stories (Phase 3–9)**: cada uma depende da anterior, conforme o PHASE-MAP; a ordem é Fase 1 → Fase 7.
- **Polish (Phase 10)**: depende de todas as fases de feature.

### User Story Dependencies

- **User Story 1 (P1)**: depende do Foundational; sem dependência de outra história.
- **User Story 2 (P2)**: depende da Fase 1.
- **User Story 3 (P3)**: depende da Fase 2.
- **User Story 4 (P4)**: depende da Fase 3.
- **User Story 5 (P5)**: depende da Fase 4.
- **User Story 6 (P6)**: depende da Fase 5.
- **User Story 7 (P7)**: depende da Fase 6.

### Within Each User Story

- A mudança vem antes da validação.
- Nas Fases 1, 3 e 7, a mudança é no check existente; não há teste separado da mudança.
- A contraprova altera o README temporariamente e restaura antes do build final.

### Parallel Opportunities

- T003 pode rodar em paralelo com T002 (alvos diferentes).
- T031, T032 e T033 podem rodar em paralelo no Polish.
- As demais tarefas da mesma fase editam o mesmo arquivo e são sequenciais.

---

## Parallel Example: Foundational e Polish

```bash
# Foundational: mapa/âncoras e catálogo/CI são alvos diferentes
Task: "Confirmar o mapa e os alvos em README.md e ReadmeConsistencyTest.groovy"
Task: "Confirmar 35/18, 9/2 e os seis passos do ci.yml"

# Polish: build, diff e integridade histórica são verificações independentes
Task: "Rodar mvn -B clean test"
Task: "Conferir git status e git diff --stat"
Task: "Conferir specs/018..022 intactas e 0 mudanças de produção"
```

---

## Implementation Strategy

### Primeira fatia (User Story 1)

1. Concluir Phase 1: Setup.
2. Concluir Phase 2: Foundational.
3. Concluir Phase 3: User Story 1.
4. **PARAR e VALIDAR**: rodar `mvn -B test` e conferir a permissão de "Fase 4".
5. Esta feature não declara MVP; a Fase 1 é a primeira fatia de compatibilidade.

### Entrega incremental

1. Fase 1: libera o vocabulário.
2. Fase 2: corrige a contagem de pastas.
3. Fase 3: bloqueia a contagem de pastas.
4. Fase 4: abre a seção com topologia, rotas e exemplo.
5. Fase 5: documenta arquitetura, contrato e fonte única.
6. Fase 6: documenta oráculo, limites, testes e CI.
7. Fase 7: instala a guarda anti-drift.
8. Polish: verifica build, diff e integridade histórica.

Cada fase acrescenta valor sem quebrar a anterior; a ordem é obrigatória.

---

## Notes

- `[P]` = arquivos diferentes e sem dependência de tarefa incompleta.
- `[Story]` liga a tarefa à user story para rastreabilidade.
- Cada fase é completável e testável isoladamente.
- Não criar suíte nova; a suíte existente é `ReadmeConsistencyTest.groovy`.
- Não alterar `.github/workflows/ci.yml`; ele é fonte de verdade dos seis passos.
- Não alterar `specs/018` a `specs/022`; são registros históricos.
- Evitar tarefas vagas e conflitos no mesmo arquivo.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Fase | Fatia do trabalho implementável, testável e demonstrável sozinha. | Mapa de fases |
| User Story | Descrição curta de uma necessidade de quem usa o sistema. | Mapa de fases |
| Prioridade (P) | Ordem de importância; P1 vem antes de P2. | Mapa de fases |
| Tarefa (T) | Menor unidade executável do tasks.md, com caminho de arquivo. | Todo o documento |
| Check | Verificação numerada dentro de uma suíte. | Fases 1, 3 e 7 |
| Suíte | Conjunto de verificações automáticas em um arquivo `.groovy`. | Convenções |
| Runner | Programa que executa todas as suítes Groovy do projeto. | Convenções |
| Anti-drift | Guarda que falha quando a documentação se afasta do código. | Fase 7 |
| Âncora | Marcador `name` no HTML que permite link direto para uma seção. | Fases 4–6 |
| Contraprova | Alteração temporária que prova que a guarda falha. | Fases 3 e 7 |
| CI | Integração contínua: execução automática de build e testes. | Fase 6 |
| Polish | Fase final de verificação e acabamento. | Phase 10 |
| README | Arquivo de apresentação e documentação do projeto. | Todo o documento |
| Catálogo | Lista de opções e filesets que o gerador conhece. | Fase 5 |
| Fileset | Grupo de arquivos copiados juntos numa geração. | Fase 5 |
