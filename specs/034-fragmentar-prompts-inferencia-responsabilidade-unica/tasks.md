# Tasks: Fragmentação dos Prompts de Inferência em Arquivos de Responsabilidade Única

**Input**: Design documents from `/specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/`

**Prerequisites**: `plan.md` (obrigatório), `spec.md` (obrigatório), `research.md`, `data-model.md`, `contracts/`, `quickstart.md`

**Tests**: não há pedido de TDD. As tarefas de teste se limitam a atualizar as suítes existentes e reexecutar os cenários de geração.

**Organization**: as tarefas são agrupadas por user story, para que cada fase seja implementável e testável sozinha.

**Termos usados aqui**: **suíte** (script de verificação que falha o build quando uma regra é violada), **fixture** (projeto de teste gerado para provar o molde do archetype) e **build** (processo que compila, testa e empacota o projeto).

## Format: `[ID] [P?] [Story] Descrição com caminho`

- **[P]**: pode rodar em paralelo (arquivos diferentes, sem dependência de tarefa incompleta).
- **[Story]**: user story dona da tarefa (US1 a US5); Setup, Foundational e Polish não levam rótulo.
- Todo caminho é relativo à raiz do projeto.

## Mapa de fases

O bloco abaixo é o **PHASE-MAP** (tabela que liga cada fase da feature à fase de tarefas do Spec Kit) e é o contrato deste arquivo.

PHASE-MAP v1
MODE: PHASED

| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Contrato fragmentado | US1 | P1 | Phase 3 | — | Atualizar verificações de contagem e caminho; reexecutar cenários de geração |
| Fase 2 | Tipo de módulo, application name e pacote base fragmentados | US2 | P2 | Phase 4 | — | Atualizar verificações de contagem e caminho; reexecutar cenários de geração |
| Fase 3 | Use case fragmentado | US3 | P3 | Phase 5 | — | Atualizar verificações de contagem e caminho; reexecutar cenários de geração |
| Fase 4 | Demais arquivos fragmentados | US4 | P4 | Phase 6 | — | Atualizar verificações de contagem e caminho; reexecutar cenários de geração |
| Fase 5 | Inventário, ordem real e testes de contrato | US5 | P5 | Phase 7 | Fase 1, Fase 2, Fase 3, Fase 4 | Executar verificações automatizadas do projeto e cenários de geração |

FASEAMENTO: DETECTADO (5 fases, via plano (tabela))

Pré-requisitos:
- Phase 1: Setup
- Phase 2: Foundational
- Fase final: Polish

Dependências:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Fase 1 a Fase 4: dependem de Foundational.
- Fase 5: depende de Foundational + Fase 1, Fase 2, Fase 3 e Fase 4.
- Polish: depende de todas as fases de feature.

Tests: atualizar as suítes de contrato e reexecutar os cenários existentes; nenhum cenário novo.

## Como executar por fase da feature

Caminho canônico: `/speckit-gen/implement` (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement` Implemente somente a Phase 3: User Story 1 - Fase 1 — Contrato fragmentado. Não execute as demais.

- Fase 2:
  `/speckit.implement` Implemente somente a Phase 4: User Story 2 - Fase 2 — Tipo de módulo, application name e pacote base fragmentados. Não execute as demais.

- Fase 3:
  `/speckit.implement` Implemente somente a Phase 5: User Story 3 - Fase 3 — Use case fragmentado. Não execute as demais.

- Fase 4:
  `/speckit.implement` Implemente somente a Phase 6: User Story 4 - Fase 4 — Demais arquivos fragmentados. Não execute as demais.

- Fase 5:
  `/speckit.implement` Implemente somente a Phase 7: User Story 5 - Fase 5 — Inventário, ordem real e testes de contrato. Requer Fase 1, Fase 2, Fase 3 e Fase 4. Não execute as demais.

---

## Phase 1: Setup (Infraestrutura compartilhada)

**Purpose**: fixar o estado de partida antes de qualquer divisão.

- [X] T001 [P] Rodar a linha de base das suítes com `mvn -B clean test -Deda.verify.installed.jar=true` e registrar o resultado em `pom.xml` (referência de build do projeto)
- [X] T002 [P] Copiar o inventário atual (30 arquivos, 2/8/10/6/4) de `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md` para o rascunho de trabalho da sessão
- [X] T003 [P] Registrar a saída de referência dos cenários de geração em `src/test/resources/projects/scenario-a`, `scenario-b`, `scenario-c` e `scenario-d`

---

## Phase 2: Foundational (Pré-requisitos bloqueantes)

**Purpose**: confirmar os contratos e o mapa de divisão antes de tocar nos prompts.

**⚠️ CRITICAL**: nenhuma user story começa antes desta fase.

- [X] T004 Revisar e aceitar o critério de corte em `specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/contracts/fragmentation-contract.md`
- [X] T005 Revisar o formato obrigatório de prompt em `specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/contracts/prompt-file-contract.md`
- [X] T006 Confirmar em `specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/research.md` as divisões planejadas (R2) e a ordem real de uso (R4)

**Checkpoint**: critérios fechados; as fases de user story podem começar.

---

## Phase 3: User Story 1 - Fase 1 — Contrato fragmentado (Priority: P1) 🎯 MVP

**Goal**: dividir os dez prompts de `03-regras-de-formacao-do-contrato/` em prompts de responsabilidade única.

**Independent Test**: ler título e `Entrega` de cada prompt da subpasta e conferir um assunto por arquivo; rodar a geração com um contrato conhecido e comparar com a referência.

- [X] T007 [P] [US1] Dividir `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/02-resolver-nome-e-pacote-da-entidade.md` em dois prompts: nome da entidade e pacote da entidade
- [X] T008 [P] [US1] Dividir `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/03-extrair-normalizar-e-serializar-atributos.md` em extrair, normalizar e serializar atributos
- [X] T009 [P] [US1] Dividir `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/04-resolver-tipos-enums-e-imports.md` em tipos, enums e imports
- [X] T010 [P] [US1] Dividir `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/06-serializar-tipos-enums-e-imports-em-flags.md` em tipos, enums e imports em flags
- [X] T011 [P] [US1] Dividir `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/09-materializar-contrato-e-emitir-caminho.md` em materializar contrato e emitir caminho
- [X] T012 [P] [US1] Dividir `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/10-relatar-proveniencia-e-fontes-descartadas.md` em proveniência e fontes descartadas
- [X] T013 [US1] Renumerar os prompts de `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/` em `01..19` e atualizar o campo `Sequência` de cada um (depende de T007–T012)
- [X] T014 [US1] Atualizar `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md` com os caminhos novos da subpasta de contrato (depende de T013)
- [X] T015 [US1] Atualizar contagem e caminhos da subpasta de contrato em `src/test/archetype-post-generate/` nas suítes `BuildArtifactsTest`, `PathRenameContractTest` e `HardStopContractTest` (depende de T014)
- [X] T016 [US1] Rodar `mvn -B clean test` e os cenários de referência de `src/test/resources/projects/`; comparar com T003 (depende de T015)

**Checkpoint**: subpasta de contrato com um assunto por prompt, mapa e suítes coerentes.

---

## Phase 4: User Story 2 - Fase 2 — Tipo de módulo, application name e pacote base fragmentados (Priority: P2)

**Goal**: separar as decisões de identidade do módulo.

**Independent Test**: alterar apenas o pacote base numa spec de teste e conferir que tipo de módulo e application name não mudam.

- [X] T017 [P] [US2] Dividir `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/04-preparar-coordenadas-e-parametros-nativos.md` em quatro prompts: pacote base, application name, destino da geração e tipo de módulo
- [X] T018 [P] [US2] Dividir `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/03-resolver-modulo-pai-destino-e-sandbox.md` em domain-root, domain-child com destino e verificação de sandbox
- [X] T019 [US2] Extrair de `src/main/resources/llm-maven-flags-inference/01-inicializacao/00-validacao-da-entrada-e-destino.md` os prompts de application name e de pacote base
- [X] T020 [US2] Atualizar as mensagens de parada e as referências cruzadas dos prompts novos em `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md` (depende de T017–T019)
- [X] T021 [US2] Atualizar `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md` e as três suítes em `src/test/archetype-post-generate/` (depende de T020)
- [X] T022 [US2] Executar a geração alterando só o pacote base em `src/test/resources/projects/scenario-a` e registrar que tipo de módulo e application name ficaram iguais (depende de T021)

**Checkpoint**: cada decisão de identidade tem um único prompt dono.

**Registro T022**: geração de `scenario-a` com apenas o pacote base trocado (`it.pkg` → `br.com.fase2check`) gerou `artifactId=scenario-a` e `<edaModuleType>domain-root</edaModuleType>`; tipo de módulo e application name permaneceram iguais.

---

## Phase 5: User Story 3 - Fase 3 — Use case fragmentado (Priority: P3)

**Goal**: isolar o uso do caso de uso em prompt próprio.

**Independent Test**: trocar apenas o texto do use case e conferir que contrato, identidade e destino não mudam.

- [X] T023 [US3] Extrair de `src/main/resources/llm-maven-flags-inference/01-inicializacao/00-validacao-da-entrada-e-destino.md` o prompt de use case
- [X] T024 [US3] Ajustar o novo prompt de use case para declarar `Entradas` e `Entrega` conforme `specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/contracts/prompt-file-contract.md` (depende de T023)
- [X] T025 [US3] Atualizar `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md`, as referências do use case e as três suítes; validar com `mvn -B clean test` (depende de T024)

**Checkpoint**: o use case tem um único dono e é rastreável a um arquivo.

---

## Phase 6: User Story 4 - Fase 4 — Demais arquivos fragmentados (Priority: P4)

**Goal**: aplicar a regra ao restante do procedimento.

**Independent Test**: percorrer as cinco subpastas e conferir, um a um, que o título anuncia um único assunto.

- [X] T026 [P] [US4] Dividir `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/05-montar-comando-maven-com-flags-validadas.md` em template e checklist
- [X] T027 [P] [US4] Dividir `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/07-verificar-diretorio-pacote-contrato-e-build.md` em verificação e falha/compilação
- [X] T028 [P] [US4] Dividir `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/08-classificar-entregaveis-e-emitir-relatorio.md` em classificação e relatório
- [X] T029 [US4] Extrair de `src/main/resources/llm-maven-flags-inference/01-inicializacao/00-validacao-da-entrada-e-destino.md` os prompts restantes: validação de entrada, contrato de entrada e destino
- [X] T030 [US4] Revisar e, se necessário, ajustar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/01-definir-papel-e-restricoes-do-agente.md`, `02-localizar-archetype-e-carregar-catalogo.md` e `06-executar-geracao-do-modulo-com-maven.md`
- [X] T031 [US4] Conferir que `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/` permanece com quatro arquivos, um assunto cada
- [X] T032 [US4] Renumerar as subpastas afetadas e atualizar `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md` (depende de T026–T031)
- [X] T033 [US4] Atualizar as três suítes em `src/test/archetype-post-generate/` e validar com `mvn -B clean test` (depende de T032)

**Checkpoint**: nenhum prompt do procedimento com dois assuntos.

---

## Phase 7: User Story 5 - Fase 5 — Inventário, ordem real e testes de contrato (Priority: P5)

**Goal**: consolidar inventário, ordem real e verificação automatizada.

**Independent Test**: comparar o mapa com as pastas, conferir a contagem e rodar as suítes.

- [X] T034 [US5] Reescrever `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md` com o inventário novo (46 prompts, 52 arquivos, 7/16/19/6/4) e a ordem real de uso
- [X] T035 [US5] Atualizar as três suítes em `src/test/archetype-post-generate/` para a contagem e os caminhos finais (depende de T034)
- [X] T036 [US5] Procurar caminhos antigos em `src/main/resources/llm-maven-flags-inference/` e em `src/test/archetype-post-generate/`; corrigir todas as ocorrências (depende de T034)
- [X] T037 [US5] Rodar `mvn -B clean test` e conferir as três suítes verdes em `src/test/archetype-post-generate/` (depende de T035, T036)
- [X] T038 [US5] Rodar `mvn -B clean install -Darchetype.test.skip=true` a partir de `pom.xml` e os cenários de `src/test/resources/projects/`; comparar com a referência de T003 (depende de T037)

**Registro T038/T051**: o estado anterior à fragmentação (commit `f35c50f`) e o estado atual geraram os cenários A–D com 69 arquivos idênticos, mesmos caminhos e mesmo SHA256. O mapa final (`01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md`) registra 52 arquivos, 46 Markdown, 6 JSON e 42 documentos na distribuição 7 / 16 / 19 / 6 / 4. O JAR atual foi reinstalado depois da comparação.

**Checkpoint**: inventário, ordem e suítes coerentes; geração reproduzível.

---

## Phase 8: Polish e preocupações transversais

**Purpose**: fechar consistência fora do caminho crítico.

- [X] T039 [P] Revisar `README.md` e ajustar qualquer menção à contagem ou aos caminhos do procedimento
- [X] T040 [P] Revisar a consistência dos termos nos prompts de `src/main/resources/llm-maven-flags-inference/` (prompt, assunto, núcleo, mapa)
- [X] T041 Consolidar a contagem final e registrá-la em `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md` (depende de T038)
- [X] T042 [P] Conferir que `src/main/resources/llm-maven-flags-inference/04-templates-de-contrato/` mantém os 6 JSON inalterados e que a pasta do procedimento continua com as cinco subpastas (FR-014, FR-017)
- [X] T043 Conferir que todo prompt novo em `src/main/resources/llm-maven-flags-inference/` traz `Entradas`, `Entrega`, `Paradas` e `Referências`, conforme `specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/contracts/prompt-file-contract.md` (FR-016)
- [X] T044 [P] Amostrar cinco assuntos em `src/main/resources/llm-maven-flags-inference/` e confirmar que o nome do arquivo basta para localizá-los (FR-004, SC-002, SC-006)

---

## Dependências & Ordem de Execução

### Ordem das fases

```text
Phase 1 Setup
   ↓
Phase 2 Foundational
   ↓
Phase 3 (US1) ─┐
Phase 4 (US2) ─┤
Phase 5 (US3) ─┼──► Phase 7 (US5)
Phase 6 (US4) ─┘
   ↓
Phase 8 Polish
```

- As fases 3 a 6 podem rodar em ordens diferentes, desde que o mapa e as suítes sejam atualizados na mesma fase.
- A Fase 7 depende de todas as anteriores porque fecha a contagem e a ordem.
- O Polish depende da Fase 7.

### Dependências por tarefa

- T007–T012 independentes entre si; T013 depende das seis.
- T014 depende de T013; T015 depende de T014; T016 depende de T015.
- T017–T019 independentes; T020 depende das três; T021 depende de T020; T022 depende de T021.
- T023 é independente; T024 depende de T023; T025 de T024.
- T026–T031 independentes; T032 depende delas; T033 de T032.
- T034 depende de T033; T035 e T036 de T034; T037 de T035 e T036; T038 de T037.
- T039 e T040 independentes; T041 depende de T038.
- T042 e T044 independentes; T043 depende de T026–T029 e T023.

### Exemplos de paralelismo

- Fase 1: T001, T002 e T003 em paralelo, porque tocam arquivos diferentes.
- Fase 3: T007 a T012 em paralelo; uma pessoa por arquivo de origem.
- Fase 4: T017, T018 e T019 em paralelo, com um arquivo de origem cada.
- Fase 6: T026, T027 e T028 em paralelo.
- Polish: T039, T040, T042 e T044 em paralelo.

### Critério de teste independente por story

- **US1**: subpasta de contrato com 19 prompts, um assunto cada; geração igual à referência.
- **US2**: mudar só o pacote base não altera tipo de módulo nem application name.
- **US3**: mudar só o use case não altera contrato, identidade nem destino.
- **US4**: todas as cinco subpastas com um assunto por prompt; referências íntegras.
- **US5**: mapa e pastas batem; suítes verdes; geração reproduzível.

## Estratégia de implementação

- **MVP**: Phase 3 (US1). Entrega a fragmentação do maior núcleo e prova o padrão de nome e de mapa com o menor risco.
- **Entrega incremental**: US2, US3 e US4 acrescentam núcleos; US5 fecha o inventário.
- **Parada por fase**: cada fase termina com build, suítes e comparação de cenário antes da próxima.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Prompt | Texto de instrução que o agente lê e executa. | Cabeçalho e fases |
| Fixture | Projeto de teste gerado para provar o molde do archetype. | Termos usados aqui |
| Suíte | Script de verificação que falha o build quando uma regra é violada. | Termos usados aqui |
| Build | Processo que compila, testa e empacota o projeto. | Termos usados aqui |
| CI | Integração contínua: robô que roda build e testes a cada mudança. | Convenções |
| Lint | Ferramenta que checa estilo e erros simples. | Convenções (não identificado) |
| Fase | Fatia da feature que pode ser entregue sozinha. | Mapa de fases |
| User story | História de usuário que descreve a fase em linguagem de uso. | Mapa de fases |
| MVP | Menor fatia que já entrega valor de ponta a ponta. | Estratégia de implementação |
| PHASE-MAP | Tabela que liga cada fase da feature à fase de tarefas do Spec Kit. | Mapa de fases |
| Phase | Fase de tarefas do template do Spec Kit; não é fase do produto. | Mapa de fases |
---

## Phase 9: Convergence

- [X] T045 Estender a atualização de contagem e caminho a todas as suítes de `src/test/archetype-post-generate/` que fixam 30 arquivos e os caminhos antigos de `03-regras-de-formacao-do-contrato/` (FR-013, partial)
---

## Phase 10: Convergence

- [X] T046 Reescrever as expectativas de contagem e caminho de `PathRenameContractTest`, `FileRenameContractTest`, `ProcedureEntryRenameContractTest`, `HardStopContractTest` e `ContractTemplateRenameContractTest` para 39 arquivos, 33 Markdown, 19 prompts em `03-regras-de-formacao-do-contrato/` e 29 documentos de execução (FR-013, partial; CRITICAL de build)
- [X] T047 Ajustar `ProcedureContractTest` em `src/test/archetype-post-generate/ProcedureContractTest.groovy` para 27 prompts e para os três formatos serializados em `11-serializar-tipos-em-flags.md`, `12-serializar-enums-em-flags.md` e `13-serializar-imports-em-flags.md` (FR-001, partial)
- [X] T048 Ajustar `ContractRuleRenameContractTest` em `src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy` para não tratar as constantes `Entradas` e `Entrega` como flags do catálogo (FR-016, partial)
- [X] T049 Ajustar `ReadmeConsistencyTest` em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` para o novo desenho do procedimento e dos cenários A a D (FR-011, partial)

---

## Phase 11: Convergence

- [X] T050 Corrigir os sites de `STOP-DER-02`, `STOP-DER-03` e `STOP-DER-04` no catálogo A2 para `03/06`+`03/15`, `03/14` e `03/16`+`03/17`, respectivamente (FR-012, partial; HIGH)
- [X] T051 Registrar a saída de referência dos cenários A–D a partir do estado anterior à fragmentação e comparar com a geração atual, documentando as diferenças (FR-021, SC-005, partial; HIGH)
- [X] T052 Corrigir a opção 3 de `STOP-ENV-03` no A2 para 29 propriedades e 13 filesets, coerente com o catálogo (FR-012, contradicts; MEDIUM)
- [X] T053 Substituir a contagem fixa "19 arquivos" da opção 2 de `STOP-ENV-02` por instrução baseada no mapa (FR-012, partial; MEDIUM)
- [X] T054 Remover a contagem fixa "30 caminhos" do A3 e citar o mapa como única fonte do inventário (FR-010, partial; MEDIUM)
- [X] T055 Trocar, em `02/07` e `02/08`, a reimplementação da derivação de `entity_package_name` por citação a `03/03` (RC-06 do contrato de prompt, partial; MEDIUM)

---

## Phase 12: Convergence

- [ ] T056 Declarar `STOP-IN-02` no campo `Paradas` de `03-regras-de-formacao-do-contrato/02-resolver-nome-da-entidade.md`, `15-validar-flags-contra-regras-do-catalogo.md` e `17-emitir-caminho-do-contrato.md`, que já o disparam no corpo (FR-016, RC-04, partial; MEDIUM)
- [ ] T057 Acrescentar ao corpo de `02-procedimento-do-agente/08-emitir-coordenadas-do-application-name.md` a guarda de `STOP-IN-05` já declarada no `Paradas` (RC-04, partial; LOW)
- [ ] T058 Ajustar `02-procedimento-do-agente/13-verificar-modulo-gerado.md`: remover `STOP-EXEC-01` do `Paradas` e trocar a reexecução do zero pela citação a `02/14` (RC-04, RC-06, partial; LOW)
- [ ] T059 Trocar a cláusula de emissão de `01-inicializacao/05-resolver-o-destino-da-entrada.md` por citação a `02/09`, dono do formato de `outputDirectory` (RC-06, partial; LOW)