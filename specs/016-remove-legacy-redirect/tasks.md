# Tasks: Remover o Redirect Legado do Procedimento Empacotado

**Input**: documentos de desenho em `/specs/016-remove-legacy-redirect/`

**Prerequisites**: plan.md (obrigatório), spec.md (obrigatório), research.md, data-model.md, contracts/, quickstart.md

**Tests**: Fase 1 atualiza as quatro suítes; Fase 2 purga referências e mantém anti-drift; Fase 3 atualiza a checagem opt-in do JAR. Nenhum arquivo de teste novo.

**Organization**: as tarefas são agrupadas por user story (história de usuário: descrição curta de uma necessidade) para permitir implementação e teste independentes.

## Formato: `[ID] [P?] [Story] Descrição`

- **[P]**: pode rodar em paralelo (arquivos diferentes, sem dependência de tarefa incompleta).
- **[Story]**: user story dona da tarefa (`US1`, `US2`, `US3`). Só aparece nas fases de user story.
- **Descrição**: ação clara com o caminho exato do arquivo.

## Mapa de fases

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Remover o redirect e provar a ausência na árvore | US1 | P1 | Phase 3 | — | Atualizar as quatro suítes para ausência da raiz legada; mvn -B clean test |
| Fase 2 | Purga total das referências ao redirect nas suítes | US2 | P2 | Phase 4 | Fase 1 | Purga textual nas quatro suítes; manter asserções anti-drift (guardas automáticas que impedem o retorno de nomes ou caminhos antigos); mvn -B clean test |
| Fase 3 | Ausência no JAR instalado e verificação final | US3 | P3 | Phase 5 | Fase 1, Fase 2 | Verificação opt-in (modo ativado apenas quando alguém pede explicitamente) do JAR; mvn -B clean test, mvn -B clean install e mvn -B test -Deda.verify.installed.jar=true |

FASEAMENTO: DETECTADO (3 fases, via plano (tabela))

### Como executar por fase da feature

Caminho canônico: `/speckit-gen-implement` (pergunta por fase). Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Remover o redirect e provar a ausência na árvore. Não execute as demais.`

- Fase 2:
  `/speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Purga total das referências ao redirect nas suítes. Não execute as demais.`

- Fase 3:
  `/speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Ausência no JAR instalado e verificação final. Requer Fase 1, Fase 2. Não execute as demais.`

---

## Phase 1: Setup (Infraestrutura Compartilhada)

**Propósito**: registrar a linha de base antes de qualquer alteração. Nenhum código é alterado nesta fase.

- [X] T001 Confirmar a linha de base do procedimento em `src/main/resources/llm-maven-flags-inference/`: 19 arquivos, 13 Markdown (formato de texto simples com marcações leves), 6 JSON (JavaScript Object Notation: formato de texto simples para dados estruturados), 4 subpastas, 2 arquivos em `01-inicializacao/`, 5 arquivos em `02-procedimento-do-agente/` e 19 linhas de tabela no índice `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md`.

```powershell
$root = 'src/main/resources/llm-maven-flags-inference'
$files = Get-ChildItem $root -Recurse -File
"total=$($files.Count) md=$(($files | Where-Object Extension -eq '.md').Count) json=$(($files | Where-Object Extension -eq '.json').Count)"
(Get-ChildItem $root -Directory).Count
(Get-ChildItem "$root/01-inicializacao" -File).Count
(Get-ChildItem "$root/02-procedimento-do-agente" -File).Count
(Get-Content "$root/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md" | Select-String '^\| \d+ \|').Count
```

Esperado: `total=19 md=13 json=6`, `4`, `2`, `5`, `19`.

- [X] T002 Confirmar o estado de partida do redirect legado (arquivo-ponte mantido no caminho antigo só para apontar para o destino novo) e do escopo em `README.md` e `pom.xml`. Registrar os hashes SHA256 de `README.md`, `pom.xml` e dos 19 arquivos do procedimento para a conferência de escopo em T027.

```powershell
Test-Path 'src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md'
Select-String -Path 'README.md','pom.xml' -Pattern 'utils/'
Get-FileHash -Algorithm SHA256 -Path 'README.md','pom.xml'
Get-ChildItem 'src/main/resources/llm-maven-flags-inference' -Recurse -File | Get-FileHash -Algorithm SHA256
```

Esperado: `True` para o redirect e 0 ocorrências de `utils/` nos dois arquivos.

- [X] T003 Confirmar o runner (executor que roda as suítes) em `src/test/groovy/run-archetype-post-generate-tests.groovy`: 46 suítes registradas, incluindo `PathRenameContractTest.groovy`, `ProcedureEntryRenameContractTest.groovy`, `ContractRuleRenameContractTest.groovy` e `ContractTemplateRenameContractTest.groovy`.

```powershell
$runner = Get-Content 'src/test/groovy/run-archetype-post-generate-tests.groovy' -Raw
(Get-ChildItem 'src/test/archetype-post-generate' -File -Filter *.groovy | Where-Object { $runner.Contains($_.Name) }).Count
```

Esperado: `46`.

**Checkpoint**: a linha de base está registrada e nenhum arquivo foi alterado.

---

## Phase 2: Foundational (Pré-requisitos Bloqueantes)

**Propósito**: fechar o contrato de layout e o mapa de asserções antes de tocar nas suítes. Nenhum código é alterado nesta fase.

- [X] T004 Conferir o contrato de layout em `specs/016-remove-legacy-redirect/contracts/procedure-layout.md` §3 contra os 19 caminhos reais de `src/main/resources/llm-maven-flags-inference/`. O contrato é a fonte dos caminhos; o índice é a fonte da ordem.

- [X] T005 Mapear os blocos de asserção (verificações que o script faz e que devem ser verdadeiras) que exigem o redirect e serão substituídos por ausência:
  - `src/test/archetype-post-generate/PathRenameContractTest.groovy`: bloco `C`, checks `3.1` a `3.7`.
  - `src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy`: bloco `4. Legacy redirect`, checks `4.1` a `4.5`.
  - `src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy`: bloco `7. Legacy redirect`, checks `7.1` a `7.3`.
  - `src/test/archetype-post-generate/ContractTemplateRenameContractTest.groovy`: bloco `6. Legacy redirect`, checks `6.1` a `6.3`.
  - `src/test/archetype-post-generate/PathRenameContractTest.groovy`: bloco `F` opt-in, checks `6.4` e `6.5` (tratados na Fase 3).

- [X] T006 Listar as guardas anti-drift (guardas automáticas que impedem o retorno de nomes ou caminhos antigos) que devem sobreviver à purga textual:
  - `entryOld` (`prompt-00-leia-este-arquivo-primeiro.md`) em `ProcedureEntryRenameContractTest.groovy`.
  - Os padrões `prompt-0[0-5]` e `indice-01` no bloco `5` de `ProcedureEntryRenameContractTest.groovy`.
  - As duas referências a `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest.groovy` (checks `2.2` e `3.3`).
  - A varredura de `README.md`, `pom.xml`, `.specify/templates/*.md`, procedimento e fixtures no bloco `E` de `PathRenameContractTest.groovy`.

**Checkpoint**: o contrato e o mapa de asserções estão fechados; as guardas a preservar estão identificadas.

---

## Phase 3: User Story 1 - Fase 1 — Remover o redirect e provar a ausência na árvore (Priority: P1) — MVP

**Goal**: apagar o redirect legado e as pastas vazias, deixar o procedimento com 19 arquivos e manter o build (processo de compilação e empacotamento) verde.

**Independent Test**: apagar o redirect e as pastas vazias, rodar `mvn -B clean test` e conferir 0 arquivos sob `utils/` em `src/main/resources` e 0 entradas `utils/` em `target/classes` (pasta de saída do build, onde os recursos copiados ficam prontos para o JAR, arquivo compactado que reúne o archetype e os recursos que viajam com ele), 19 arquivos e 19 linhas no índice.

### Testes da User Story 1 (atualização das suítes existentes; nenhum arquivo novo)

- [X] T007 [P] [US1] Em `src/test/archetype-post-generate/PathRenameContractTest.groovy`, substituir o bloco `C` (checks `3.1` a `3.7`) por verificações de ausência da raiz legada em `src/main/resources` e em `target/classes`. Usar `!root.isDirectory()`, `!new File(root, entry).isFile()` e `filesOf(root).isEmpty()`. Não ler o conteúdo do redirect e não exigir o stub (arquivo mínimo que não tem regra própria e só aponta para outro arquivo).

- [X] T008 [P] [US1] Em `src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy`, substituir o bloco `4. Legacy redirect` (checks `4.1` a `4.5`) por verificações de ausência da raiz legada e do arquivo antigo em `src/main/resources` e em `target/classes`, no mesmo padrão de T007.

- [X] T009 [P] [US1] Em `src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy`, substituir o bloco `7. Legacy redirect` (checks `7.1` a `7.3`) por verificações de ausência da raiz legada em `src/main/resources` e em `target/classes`.

- [X] T010 [P] [US1] Em `src/test/archetype-post-generate/ContractTemplateRenameContractTest.groovy`, substituir o bloco `6. Legacy redirect` (checks `6.1` a `6.3`) por verificações de ausência da raiz legada em `src/main/resources` e em `target/classes`.

- [X] T011 [US1] Rodar `mvn -B clean test` e confirmar o vermelho esperado: as quatro suítes falham porque o redirect ainda existe. Não alterar código para "consertar" essa falha.

**Checkpoint de teste**: as quatro suítes já descrevem a ausência e falham apenas porque o redirect ainda está na árvore.

### Implementação da User Story 1

- [X] T012 [US1] Remover `src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md` e, quando ficarem vazias, as pastas `src/main/resources/utils/01-entrada-inicializacao/` e `src/main/resources/utils/`. Usar `Remove-Item` do PowerShell (programa de linha de comando do Windows usado para executar scripts e comandos). Não usar git e não criar redirect substituto.

```powershell
Remove-Item -LiteralPath 'src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md' -Force
Remove-Item -LiteralPath 'src/main/resources/utils/01-entrada-inicializacao' -Force
Remove-Item -LiteralPath 'src/main/resources/utils' -Force
```

- [X] T013 [US1] Rodar `mvn -B clean test` e confirmar o verde: 19 arquivos, 13 Markdown, 6 JSON, 4 subpastas, 2 em `01-inicializacao`, 5 em `02-procedimento-do-agente`, 19 linhas no índice, `src/main/resources/utils` ausente e `target/classes/utils` ausente.

```powershell
mvn -B clean test
Test-Path 'src/main/resources/utils'
Test-Path 'target/classes/utils'
```

- [X] T014 [US1] Confirmar que nenhum redirect substituto foi criado em `src/main/resources/`: 0 ocorrências de `prompt-00-leia-este-arquivo-primeiro.md` e de `01-entrada-inicializacao` fora das guardas anti-drift das quatro suítes; 0 arquivos novos no procedimento.

**Checkpoint**: a User Story 1 está completa. O caminho antigo não existe na fonte nem em `target/classes`, e o build limpo passa.

---

## Phase 4: User Story 2 - Fase 2 — Purga total das referências ao redirect nas suítes (Priority: P2)

**Goal**: remover toda menção operacional ao redirect nas quatro suítes, de modo que a única postura seja a de ausência.

**Independent Test**: ler as quatro suítes e conferir 0 referência operacional ao redirect, ausência verificada em `src/main/resources` e em `target/classes`, e guardas anti-drift ativas; rodar `mvn -B clean test`.

### Implementação da User Story 2

- [X] T015 [P] [US2] Em `src/test/archetype-post-generate/PathRenameContractTest.groovy`, purgar o cabeçalho (linhas que tratam o redirect como parte esperada do procedimento), renomear as variáveis `legacy` e `legacyPackaged` para `forbiddenRoot` e `forbiddenPackaged`, e ajustar mensagens e nomes de verificações para descrever ausência. O literal `utils/` só pode aparecer nas guardas que proíbem esse caminho (blocos de ausência e bloco `E`).

- [X] T016 [P] [US2] Em `src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy`, purgar o cabeçalho, renomear `legacyRoot` e `legacy` para `forbiddenRoot` e `forbiddenEntry`, remover a variável `legacyText` que ficar sem uso e ajustar mensagens. Preservar `entryOld`, os padrões `prompt-0[0-5]` e `indice-01` e as duas referências a `01-entrada-inicializacao` e `prompt-00` (checks `2.2` e `3.3`).

- [X] T017 [P] [US2] Em `src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy`, purgar o cabeçalho, renomear as variáveis da raiz legada para `forbiddenRoot` e `forbiddenEntry`, remover a variável `legacyText` que ficar sem uso e ajustar mensagens.

- [X] T018 [P] [US2] Em `src/test/archetype-post-generate/ContractTemplateRenameContractTest.groovy`, purgar o cabeçalho, renomear as variáveis da raiz legada para `forbiddenRoot` e `forbiddenEntry`, remover a variável `legacyText` que ficar sem uso e ajustar mensagens.

- [X] T019 [US2] Verificar as guardas anti-drift com as varreduras do cenário 2 de `specs/016-remove-legacy-redirect/quickstart.md`. O primeiro comando só pode encontrar `utils/` dentro de guardas; o segundo não pode encontrar referência operacional a redirect ou stub. Não remover guardas para "limpar" o código.

```powershell
$suites = @(
  'src/test/archetype-post-generate/PathRenameContractTest.groovy',
  'src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy',
  'src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy',
  'src/test/archetype-post-generate/ContractTemplateRenameContractTest.groovy'
)
Select-String -Path $suites -Pattern 'utils/'
Select-String -Path $suites -Pattern 'legacy redirect|redirect legado|stub'
```

- [X] T020 [US2] Rodar `mvn -B clean test` e confirmar o verde.

**Checkpoint**: as User Stories 1 e 2 estão completas. As quatro suítes não exigem o stub, não têm referência operacional e mantêm as guardas.

---

## Phase 5: User Story 3 - Fase 3 — Ausência no JAR instalado e verificação final (Priority: P3)

**Goal**: provar que o artefato instalado não carrega a raiz legada e fechar a feature com a bateria completa de comandos.

**Independent Test**: executar `mvn -B clean test`, `mvn -B clean install` e `mvn -B test -Deda.verify.installed.jar=true`, depois abrir o JAR instalado e conferir 0 entradas `utils/` e 19 de 19 arquivos do procedimento.

### Implementação da User Story 3

- [X] T021 [US3] Em `src/test/archetype-post-generate/PathRenameContractTest.groovy`, no bloco `F` opt-in, manter os checks `6.1` a `6.3` e substituir `6.4` e `6.5` por uma verificação de 0 entradas que casem com `^utils/` no JAR instalado, usando `java.util.zip.ZipFile` (classe do Java que abre um arquivo ZIP e permite listar e ler as entradas). Manter o gatilho `eda.verify.installed.jar=true` e não tornar a checagem obrigatória no build comum.

- [X] T022 [US3] Rodar `mvn -B clean test` e confirmar o verde.

- [X] T023 [US3] Rodar `mvn -B clean install` e confirmar que o artefato foi publicado no repositório local (pasta do Maven que guarda os artefatos no computador).

- [X] T024 [US3] Rodar `mvn -B test -Deda.verify.installed.jar=true` e confirmar o verde com a checagem opt-in ativa.

- [X] T025 [US3] Inspecionar o JAR instalado e confirmar 0 entradas `utils/`, 19 arquivos do procedimento e o ponto de entrada `llm-maven-flags-inference/01-inicializacao/00-entry-point.md`.

```powershell
$jar = Join-Path $env:USERPROFILE '.m2/repository/com/eda-archetype/eda-archetype/0.0.1-SNAPSHOT/eda-archetype-0.0.1-SNAPSHOT.jar'
Test-Path $jar
(jar tf $jar | Select-String '^utils/').Count
(jar tf $jar | Select-String '^llm-maven-flags-inference/.+\.(md|json)$').Count
jar tf $jar | Select-String 'llm-maven-flags-inference/01-inicializacao/00-entry-point.md'
```

Esperado: `True`, `0`, `19` e o caminho do ponto de entrada.

**Checkpoint**: as três user stories estão completas e o artefato publicado está limpo.

---

## Phase 6: Polish & Cross-Cutting Concerns

**Propósito**: fechar a verificação de escopo e repetir as conferências finais.

- [X] T026 [P] Executar os cenários 3 e 4 de `specs/016-remove-legacy-redirect/quickstart.md`: 0 entradas `utils/` no JAR, 19 arquivos, 19 linhas no índice, 2 arquivos em `01-inicializacao`, 5 em `02-procedimento-do-agente` e 0 ocorrências de `utils/` em `README.md` e `pom.xml`.

- [X] T027 [P] Conferir o escopo e a integridade: os hashes de `README.md`, `pom.xml` e dos 19 arquivos do procedimento continuam iguais aos registrados em T002; nenhuma spec em `specs/` ou `specs/_archive/` foi reescrita; nenhum arquivo em `target/` ou `graphify-out/` foi editado à mão.

- [X] T028 Executar a varredura final em `src/`, `README.md` e `pom.xml` e confirmar 0 ocorrências de `utils/` fora das guardas anti-drift das quatro suítes; confirmar 0 redirect substituto; reportar o resultado de SC-001 a SC-011 de `specs/016-remove-legacy-redirect/spec.md`.

**Checkpoint**: a feature está fechada, o escopo está intacto e os critérios de sucesso estão reportados.

---

## Dependências & Ordem de Execução

### Dependências entre fases

- **Setup (Phase 1)**: sem dependência; pode começar imediatamente.
- **Foundational (Phase 2)**: depende do Setup e bloqueia todas as fases de user story.
- **User Story 1 (Phase 3)**: depende do Foundational.
- **User Story 2 (Phase 4)**: depende do Foundational e da Fase 1.
- **User Story 3 (Phase 5)**: depende do Foundational, da Fase 1 e da Fase 2.
- **Polish (Phase 6)**: depende de todas as fases de feature.

### Dependências entre user stories

- **US1 (P1)**: sem dependência de outra história.
- **US2 (P2)**: depende da US1; sem a remoção do arquivo, a purga textual não tem alvo final.
- **US3 (P3)**: depende da US1 e da US2; o JAR só fica limpo depois das duas.

### Dentro de cada user story

- Testes antes da implementação: T007 a T010 vêm antes de T012 (TDD, ou Test-Driven Development: escrever o teste antes da implementação).
- T011 é o vermelho esperado; T013 é o verde depois da remoção.
- Na US2, a purga (T015 a T018) vem antes da conferência das guardas (T019) e do build (T020).
- Na US3, a atualização do bloco opt-in (T021) vem antes dos três comandos, que são sequenciais (T022, T023, T024).

### Oportunidades de paralelismo

- T007, T008, T009 e T010 tocam arquivos diferentes e podem rodar em paralelo.
- T015, T016, T017 e T018 tocam arquivos diferentes e podem rodar em paralelo.
- T026 e T027 são leituras e podem rodar em paralelo.
- Nenhuma user story pode rodar em paralelo com outra: US2 depende da US1 e US3 depende das duas.

### Exemplo de paralelismo na Fase 1 (US1)

```text
Tarefa: substituir o bloco C de PathRenameContractTest.groovy
Tarefa: substituir o bloco 4 de ProcedureEntryRenameContractTest.groovy
Tarefa: substituir o bloco 7 de ContractRuleRenameContractTest.groovy
Tarefa: substituir o bloco 6 de ContractTemplateRenameContractTest.groovy
```

### Exemplo de paralelismo na Fase 2 (US2)

```text
Tarefa: purgar PathRenameContractTest.groovy
Tarefa: purgar ProcedureEntryRenameContractTest.groovy
Tarefa: purgar ContractRuleRenameContractTest.groovy
Tarefa: purgar ContractTemplateRenameContractTest.groovy
```

---

## Estratégia de Implementação

### MVP primeiro (somente a User Story 1)

1. Concluir Phase 1 (Setup).
2. Concluir Phase 2 (Foundational).
3. Concluir Phase 3 (US1).
4. **PARAR e VALIDAR**: rodar o Independent Test da US1.
5. Só então seguir para a US2.

### Entrega incremental

1. Setup + Foundational: linha de base e contrato fechados.
2. US1: redirect removido, ausência provada na fonte e em `target/classes`.
3. US2: purga textual concluída, guardas anti-drift ativas.
4. US3: JAR instalado verificado no modo opt-in e bateria final verde.
5. Cada história entrega valor sem quebrar a anterior.

### Escopo do MVP

- O MVP é a US1 (Phase 3), depois de Setup e Foundational. Ele já entrega a raiz única e o build verde.

---

## Notas

- `[P]` significa arquivos diferentes e nenhuma dependência de tarefa incompleta.
- `[Story]` amarra a tarefa à user story para rastreabilidade.
- Não criar arquivos de teste novos: as quatro suítes existentes são as donas das verificações.
- Não alterar `README.md`, `pom.xml`, o código de produção ou os 19 arquivos do procedimento.
- Não editar `target/` nem `graphify-out/` à mão; `mvn -B clean test` é a única forma aceita de limpar resíduos.
- Não executar comandos git: a remoção usa `Remove-Item` e o versionamento é tratado pelos hooks do projeto.
- Parar em cada checkpoint para validar a história de forma independente.

---

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Suíte de verificação | Script de checagem automática que falha o build quando uma regra é violada. | Tests; T003; T007–T010; T015–T020 |
| Redirect legado | Arquivo-ponte mantido no caminho antigo só para apontar para o destino novo. | Tests; T002; T012; T021 |
| Raiz legada | Caminho antigo `utils/` que deixou de ser a raiz do procedimento. | Mapa de fases; T007–T010; T015–T018 |
| Stub | Arquivo mínimo que não tem regra própria e só aponta para outro arquivo. | T007; T019 |
| Anti-drift | Guarda automática que impede o retorno de nomes ou caminhos antigos. | Mapa de fases; T006; T016; T019 |
| Asserção | Verificação que o script faz e que deve ser verdadeira. | T005; T007–T010 |
| JAR | Arquivo compactado que reúne o archetype e os recursos que viajam com ele. | Independent Test da US1; T021–T025 |
| `target/classes` | Pasta de saída do build, onde os recursos copiados ficam prontos para o JAR. | Independent Test da US1; T013; T026 |
| Build | Processo de compilação e empacotamento. | Goal da US1; T013; T020 |
| Opt-in | Modo que só é ativado quando alguém pede explicitamente, como `-Deda.verify.installed.jar=true`. | Mapa de fases; T021; T024 |
| Índice | Documento que lista os 19 arquivos, sua ordem de leitura e o papel de cada um. | T001; T013; T026 |
| Markdown | Formato de texto simples com marcações leves, usado nos documentos do procedimento. | T001; T013 |
| JSON | JavaScript Object Notation: formato de texto simples para dados estruturados. | T001; T013 |
| Maven | Ferramenta que compila o projeto e executa os testes. | T013; T020; T022–T024 |
| Groovy | Linguagem de script que roda dentro do Maven. | T003 |
| Runner | Executor que roda as suítes de verificação. | T003 |
| TDD | Test-Driven Development: escrever o teste antes da implementação. | Dependências & Ordem de Execução |
| MVP | Minimum Viable Product: a menor entrega que já tem valor. | Phase 3; Estratégia de Implementação |
| PowerShell | Programa de linha de comando do Windows usado para executar scripts e comandos. | T012 |
| `ZipFile` | Classe do Java que abre um arquivo ZIP e permite listar e ler as entradas. | T021 |
