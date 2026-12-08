---

description: "Task list for feature 022-c2-modular-monolith-domain-part4-oraculo-paridade"
---

# Tasks: Oráculo de Paridade entre as Saídas do Shell e do Parcial

**Feature**: `022-c2-modular-monolith-domain-part4-oraculo-paridade`

**Input**: documentos de desenho em `specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/`.

**Prerequisites**: `plan.md` (obrigatório), `spec.md` (obrigatório), `research.md`, `data-model.md`, `contracts/parity-oracle.md`, `quickstart.md` e `.specify/memory/constitution.md` (versão 1.0.0).

**Tests**: a spec pede testes em FR-007, FR-015 e SC-004 e exige a fronteira de fases de FR-025. Resumo da coluna Testes: Fase 1 — quatro checagens sintéticas + normalização; registro no runner. Fase 2 — conferir cobertura, consistência e contagens. Fase 3 — checagens novas do comparador real, executadas só no modo opt-in. Fase 4 — contraprova real dentro da suíte de paridade. Fase 5 — sem testes novos; passo novo na CI.

## Mapa de fases

```text
PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Comparador de Fatias e Prova Sintética | US1 | P1 | Phase 3 | — | Quatro checagens sintéticas + normalização; registro no runner |
| Fase 2 | Registro da Suíte no Runner | US2 | P2 | Phase 4 | Fase 1 | Conferir cobertura, consistência e contagens |
| Fase 3 | Comparação Ponta a Ponta Opt-in | US3 | P3 | Phase 5 | Fase 1 | Checagens novas do comparador real, executadas só no modo opt-in |
| Fase 4 | Contraprova Real | US4 | P4 | Phase 6 | Fase 3 | Contraprova real dentro da suíte de paridade |
| Fase 5 | Portão Opt-in na Integração Contínua | US5 | P5 | Phase 7 | Fase 3 | Sem testes novos; passo novo na CI |
```

FASEAMENTO: DETECTADO (5 fases, via plano (tabela))

Pré-requisitos:
- Phase 1: Setup
- Phase 2: Foundational
- Fase final: Polish

Dependências:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Phase 3+ (Fase N): depende de Foundational + Depende de.
- Polish: depende de todas as fases de feature.

Testes:
- Use a coluna Testes como fonte.
- TDD (Test-Driven Development: prática de escrever o teste antes do código) quando a spec, o plano ou a constitution exigirem.
- Atualizar suítes existentes: tarefas de atualização na fase indicada.
- Sem testes novos: nenhuma tarefa de teste.
- Não informado: aplicar spec/plano/constitution; padrão sem testes novos.

**Nota de fronteira**: o registro é ligado no Foundational (T006), junto com a criação do arquivo; a Fase 1 (T016) confirma o registro. A coluna Testes da Fase 1 cobre a confirmação.

## Como executar por fase da feature

Caminho canônico: `/speckit-gen-implement` (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.
Antes de qualquer fase de user story, execute Setup + Foundational.

- Fase 1:
  `/speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Comparador de Fatias e Prova Sintética. Não execute as demais.`

- Fase 2:
  `/speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Registro da Suíte no Runner. Requer Fase 1. Não execute as demais.`

- Fase 3:
  `/speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Comparação Ponta a Ponta Opt-in. Requer Fase 1. Não execute as demais.`

- Fase 4:
  `/speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Contraprova Real. Requer Fase 3. Não execute as demais.`

- Fase 5:
  `/speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Portão Opt-in na Integração Contínua. Requer Fase 3. Não execute as demais.`

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase ou Phase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".
- Substitua o comando pelo comando detectado em `## SAÍDA` (neste projeto: /speckit.implement).

## Contexto

Esta feature cria um oráculo de paridade (comparação automática entre duas saídas que deveriam ser iguais) entre dois caminhos do gerador:

- Shell (caminho completo): gera a estrutura inicial completa da aplicação, por exemplo com a entidade `Produto`.
- Parcial (caminho parcial): gerador que acrescenta a mesma funcionalidade `Produto` a uma aplicação que já existe.

Os dois caminhos devem produzir os mesmos 20 arquivos da fatia compartilhada (conjunto de arquivos que os dois caminhos devem produzir iguais): 4 classes principais, 15 arquivos de contrato e 1 contrato de dados (descrição dos dados e das escolhas de uma funcionalidade). Antes de comparar, a verificação aplica uma normalização (troca de nomes esperadamente diferentes por marcadores fixos antes de comparar) em três nomes: pacote base, pacote da entidade e nome da entidade.

A verificação vive em uma suíte (conjunto de verificações automáticas, normalmente um arquivo por assunto) Groovy (linguagem de script que roda na máquina virtual Java) executada pelo runner (programa que executa as suítes do projeto). O build padrão roda só checagens sintéticas (árvores artificiais); a comparação real é opt-in (modo ligado só quando alguém pede explicitamente) por `-Deda.verify.parity=true`. A contraprova (alteração artificial feita de propósito para provar que a verificação detecta erro) fecha a prova na Fase 4.

Nada de produção muda: nenhuma opção, fileset (grupo de arquivos copiados juntos numa geração) ou template. A entrega é de verificação, com uma única exceção autorizada: a correção da derivação do parcial (FR-019), que alinha a saída do parcial à do shell.

## Formato: `[ID] [P?] [US?] Descrição`

- **[P]**: tarefa que pode rodar em paralelo; exige arquivo diferente e nenhuma dependência de tarefa incompleta.
- **[USn]**: user story dona da tarefa; aparece somente nas fases de user story.
- Toda tarefa termina com um caminho de arquivo exato.
- Exemplo correto: `- [ ] T011 [US1] Acrescentar a checagem de linha extra em src/test/archetype-post-generate/ParityOracleTest.groovy`.
- Exemplo errado: `- [ ] Acrescentar a checagem` (sem ID, sem caminho).

## Convenções de caminho

- Módulo raiz Maven (ferramenta que compila, testa e empacota projetos Java): `pom.xml`.
- Projeto Maven separado do parcial: `feature-archetype/pom.xml`.
- Suítes: `src/test/archetype-post-generate/<Assunto>Test.groovy`.
- Runner: `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- Fixtures (cenários de teste fixos): `src/test/resources/projects/`.
- Integração contínua (CI, rotina automática que constrói e testa o projeto a cada mudança): `.github/workflows/ci.yml`.
- Comandos: `mvn -B clean install "-Darchetype.test.skip=true"` (shell), `mvn -B -f feature-archetype/pom.xml clean install` (parcial), `mvn -B clean test` (build padrão), `mvn -B test "-Deda.verify.parity=true"` (comparação real), `mvn -B test "-Deda.combined=true"` (cenário combinado) e `mvn -B clean integration-test` (fixtures).
- Stack de execução: Java 21, Maven 3.9.16 e Groovy 4.0.28. As suítes do projeto não usam JUnit (biblioteca padrão de testes para Java); o runner avalia cada script Groovy.

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: preparar o ambiente e registrar a linha de base antes de criar a suíte.

**Objetivo**: provar que o projeto está verde antes da feature e que os números de partida são conhecidos.

- [X] T001 Instalar o shell com `mvn -B clean install "-Darchetype.test.skip=true"` a partir da raiz (`pom.xml`); confirmar `BUILD SUCCESS`, as 53 suítes verdes no resumo de `src/test/groovy/run-archetype-post-generate-tests.groovy` e o artefato (produto final do build) `com.eda-archetype:eda-archetype:0.0.1-SNAPSHOT` no repositório local Maven.
- [X] T002 Instalar o parcial com `mvn -B -f feature-archetype/pom.xml clean install`; confirmar `BUILD SUCCESS` e o artefato `com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT` instalado. Ordem obrigatória: shell antes do parcial (constitution, Princípio VI).
- [X] T003 [P] Registrar a linha de base das suítes: 53 entradas na lista `suites` de `src/test/groovy/run-archetype-post-generate-tests.groovy`, 56 arquivos `.groovy` em `src/test/archetype-post-generate/` (53 suítes + 3 helpers: `PartialHarness.groovy`, `PostProcessorHarness.groovy` e `TemplateRenderer.groovy`) e 26 pastas de fixture em `src/test/resources/projects/`; guardar os números para comparar no fim.
- [X] T004 [P] Registrar a linha de base do catálogo (lista de opções e filesets que o gerador conhece) e das fixtures: 35 opções e 18 filesets no shell, 9 opções e 2 filesets no parcial, e 26 fixtures em `src/test/resources/projects/`; conferir esses números nas checagens `3.1` e `3.2` de `src/test/archetype-post-generate/CatalogSyncContractTest.groovy`, `2.1` e `2.2` de `src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy` e na contagem de pastas de `src/test/resources/projects/`.

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: criar o esqueleto da suíte de paridade e ligá-lo ao runner, para que nenhuma fase seguinte deixe o build padrão vermelho.

**Objetivo**: a suíte nova existe, executa no build padrão e imprime o resumo de aprovação; a checagem de cobertura continua verde.

**CRÍTICO**: nenhuma user story começa antes desta fase terminar.

- [X] T005 Criar `src/test/archetype-post-generate/ParityOracleTest.groovy` com (a) comentário de abertura explicando o que a suíte prova e como executá-la (`mvn -B test "-Deda.verify.parity=true"`), (b) contador `int failures = 0` e helper `check(String name, boolean condition)` que imprime `PASS: <nome>` ou `FAIL: <nome>` e incrementa `failures`, e (c) fechamento que imprime `ALL CHECKS PASSED` quando `failures == 0` ou `${failures} CHECK(S) FAILED` e lança exceção quando `failures > 0`.
- [X] T006 Registrar `"src/test/archetype-post-generate/ParityOracleTest.groovy"` exatamente 1 vez na lista `suites` de `src/test/groovy/run-archetype-post-generate-tests.groovy`, imediatamente depois de `"src/test/archetype-post-generate/CombinedScenarioTest.groovy"` (`contracts/parity-oracle.md`, seção 5). O registro entra aqui, junto com o arquivo, porque a checagem de cobertura reprova suíte não registrada (FR-009, FR-025).
- [X] T007 Rodar `mvn -B clean test` e confirmar: 54/54 suítes, `0 failed`, a suíte nova executando e imprimindo `ALL CHECKS PASSED`, e a checagem de cobertura (`src/test/archetype-post-generate/CoverageRegistryTest.groovy`) verde.

**Checkpoint**: fundação pronta; as user stories podem começar.

---

## Phase 3: User Story 1 - Fase 1 — Comparador de Fatias e Prova Sintética (Priority: P1) — MVP

**Goal**: existir uma rotina que, dadas duas árvores de arquivos, diga se a fatia compartilhada é igual e liste as diferenças, e que prove a detecção com árvores artificiais.

**Independent Test**: montar duas árvores temporárias iguais e conferir que a lista de diferenças fica vazia; alterar uma linha, acrescentar um arquivo e apagar um arquivo, conferindo o rótulo certo em cada caso; rodar `mvn -B clean test` e ver `ALL CHECKS PASSED` sem nenhuma geração de aplicação.

**Depende de**: `—`.

**Tests**: quatro checagens sintéticas + normalização; registro no runner.

### Implementação do comparador

- [X] T008 [US1] Implementar `normalizeText(String text, String basePackage, String entityPackage, String entityName)` em `src/test/archetype-post-generate/ParityOracleTest.groovy`, substituindo na ordem do mais longo para o mais curto: `it/parity` → `__base_path__`, `it.parity` → `__base__`, `produto` → `__entity_package__` e `Produto` → `__entity__` (`contracts/parity-oracle.md`, seção 4; `data-model.md` → `SnapshotEntry.normalizedText`). Não normalizar espaços, quebras de linha nem comentários (FR-003).
- [X] T009 [US1] Implementar `snapshot(File root, Map names)` (retrato do conteúdo de uma árvore de arquivos) em `src/test/archetype-post-generate/ParityOracleTest.groovy`, percorrendo a raiz, lendo cada arquivo em UTF-8 (formato padrão de texto), aplicando `normalizeText(text, names.basePackage, names.entityPackage, names.entityName)` e devolvendo um `Map<String,String>` de caminho relativo com barras `/` para texto normalizado (`data-model.md` → `SnapshotEntry.relativePath` e `SnapshotEntry.normalizedText`).
- [X] T010 [US1] Implementar `differences(File left, File right, Map leftNames, Map rightNames)` em `src/test/archetype-post-generate/ParityOracleTest.groovy`, chamando `snapshot(left, leftNames)` e `snapshot(right, rightNames)` e comparando os dois snapshots; devolver uma lista ordenada por `relativePath` e, no empate, por rótulo; cada item tem `kind` (`faltando na esquerda`, `faltando na direita` ou `conteúdo difere`) e `relativePath` (`data-model.md` → `Difference.kind`, `Difference.relativePath` e `DifferenceKind`; FR-004).

### Checagens sintéticas (testes da User Story 1)

- [X] T011 [US1] Acrescentar em `src/test/archetype-post-generate/ParityOracleTest.groovy` a checagem sintética 1: montar duas árvores temporárias idênticas e afirmar que `differences(...)` devolve lista vazia (aceite 1).
- [X] T012 [US1] Acrescentar em `src/test/archetype-post-generate/ParityOracleTest.groovy` a checagem sintética 2: acrescentar uma linha em um arquivo da árvore da direita e afirmar que a lista traz `conteúdo difere` para esse caminho (aceite 2).
- [X] T013 [US1] Acrescentar em `src/test/archetype-post-generate/ParityOracleTest.groovy` a checagem sintética 3: acrescentar um arquivo na árvore da direita e afirmar que a lista traz `faltando na esquerda` (aceite 3).
- [X] T014 [US1] Acrescentar em `src/test/archetype-post-generate/ParityOracleTest.groovy` a checagem sintética 4: apagar um arquivo da árvore da direita e afirmar que a lista traz `faltando na direita` (aceite 4).
- [X] T015 [US1] Acrescentar em `src/test/archetype-post-generate/ParityOracleTest.groovy` a checagem de normalização: montar duas árvores temporárias com os mesmos caminhos e nomes diferentes (`it.parity`/`produto`/`Produto` à esquerda e `it.outro`/`outra`/`Outro` à direita); chamar `differences(left, right, [basePackage:"it.parity", entityPackage:"produto", entityName:"Produto"], [basePackage:"it.outro", entityPackage:"outra", entityName:"Outro"])` e afirmar lista vazia (aceite 5).

### Confirmação do registro

- [X] T016 [US1] Conferir 1 ocorrência de `"src/test/archetype-post-generate/ParityOracleTest.groovy"` na lista `suites` de `src/test/groovy/run-archetype-post-generate-tests.groovy`, logo após `CombinedScenarioTest.groovy`; rodar `mvn -B clean test` e confirmar 54/54 suítes, `ALL CHECKS PASSED` e nenhuma chamada de `maven-archetype-plugin:generate` no log (FR-007, FR-008, FR-009).

**Checkpoint**: comparador e prova sintética funcionando; o build padrão continua sem geração.

---

## Phase 4: User Story 2 - Fase 2 — Registro da Suíte no Runner (Priority: P2)

**Goal**: confirmar que a suíte nova está registrada, é executada pelo runner e é contada pelas checagens de cobertura e de consistência.

**Independent Test**: ler a lista oficial de suítes, conferir a presença única da suíte nova e rodar `mvn -B clean test`; a checagem de cobertura e a de consistência ficam verdes.

**Depende de**: Fase 1.

**Tests**: conferir cobertura, consistência e contagens.

- [X] T017 [US2] Conferir no log de `mvn -B clean test` que `ParityOracleTest.groovy` executa imediatamente após `CombinedScenarioTest.groovy` e antes das suítes de snippets; a checagem estática de 1 ocorrência fica em T016 (FR-009), e esta checagem de execução pertence à FR-025.
- [X] T018 [US2] Rodar `mvn -B clean test` e confirmar as checagens de cobertura em `src/test/archetype-post-generate/CoverageRegistryTest.groovy`: `2.1` (54 suítes registradas = 54 arquivos de suíte no disco, sem duplicata), `2.2` (nenhuma suíte órfã) e `3.1` (toda entrada do runner existe no disco).
- [X] T019 [US2] Confirmar que `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` fica verde sem alterar `README.md` e que a checagem `3.3` (o README não fixa contagens de teste) continua verde (FR-010, FR-024).
- [X] T020 [US2] Confirmar no resumo de `mvn -B clean test`, gerado por `src/test/groovy/run-archetype-post-generate-tests.groovy`, a linha `54/54 suite(s) passed, 0 failed` e que `src/test/archetype-post-generate/ParityOracleTest.groovy` imprime suas checagens e `ALL CHECKS PASSED` no build padrão (antes da guarda opt-in da Fase 3); nenhuma contagem ou verificação é removida ou enfraquecida (FR-025).

**Checkpoint**: User Stories 1 e 2 verdes; o registro está confirmado nos dois lados da amarração.

---

## Phase 5: User Story 3 - Fase 3 — Comparação Ponta a Ponta Opt-in (Priority: P3)

**Goal**: gerar uma aplicação pelo caminho completo e outra pelo caminho parcial com o mesmo cenário fixo, extrair a fatia compartilhada das duas e comparar, falhando em qualquer divergência.

**Independent Test**: com `-Deda.verify.parity=true`, gerar as duas aplicações e conferir que a verificação compara 20 arquivos e passa; sem a opção, conferir `SKIP` e nenhuma aplicação gerada.

**Depende de**: Fase 1.

**Tests**: checagens novas do comparador real, executadas só no modo opt-in.

### Guarda opt-in e infraestrutura

- [X] T021 [US3] Adicionar a guarda opt-in em `src/test/archetype-post-generate/ParityOracleTest.groovy` logo depois das checagens sintéticas e antes de qualquer geração: quando `System.getProperty("eda.verify.parity") != "true"`, imprimir `SKIP: ParityOracleTest runs only with -Deda.verify.parity=true` e não gerar nada; quando for `true`, executar o bloco real no ramo `else`. Não usar `return`; as checagens sintéticas e o fechamento ficam fora do bloco. Não colocar a guarda acima das checagens sintéticas: FR-007 exige que o build padrão as execute (FR-008, FR-011; `contracts/parity-oracle.md`, seção 1).
- [X] T022 [US3] Copiar para `src/test/archetype-post-generate/ParityOracleTest.groovy` os helpers `mavenCommand`, `runProcess`, `deleteTree` e `deleteTreeWithRetry` de `src/test/archetype-post-generate/CombinedScenarioTest.groovy`, sem alterar a suíte combinada; usar limite de 120 s por geração e 600 s para a instalação do parcial (`research.md`, R3 e R5).
- [X] T023 [US3] Declarar em `src/test/archetype-post-generate/ParityOracleTest.groovy` os valores fixos de `data-model.md` → `ParityScenario`: `basePackage` `it.parity`, `entityName` `Produto`, `entityPackage` `produto`, `contract` `{"entityName":"Produto","attributes":[{"name":"id","value":1},{"name":"nome","value":"Cadeira"}]}`, `customAttributes` `Long:id,String:nome`, `fullArtifactId` `app-parity-full`, `partialAppArtifactId` `app-parity-partial`, `partialSentinelArtifactId` `__eda_partial_sentinel__`, `auxEntityName` `Cliente`, `auxEntityPackage` `cliente` e `javaVersion` `21`; escrever o contrato uma única vez em um arquivo do diretório temporário e reutilizar o mesmo arquivo nas duas gerações (FR-012).
- [X] T024 [US3] Criar em `src/test/archetype-post-generate/ParityOracleTest.groovy` o diretório temporário com `File.createTempDir("eda-parity-", "")`, os subdiretórios `full` e `partial`, e um bloco `finally` que remove a raiz com `deleteTreeWithRetry`, sem tocar no repositório (`research.md`, R8).
- [X] T025 [US3] Implementar `featureSlice(File app)` em `src/test/archetype-post-generate/ParityOracleTest.groovy`, copiando para um diretório temporário exatamente os 20 caminhos de `data-model.md` → `Slice.paths` (lista fechada em `contracts/parity-oracle.md`, seção 3: 4 arquivos em `src/main/java/it/parity/produto/`, 15 em `src/test/java/it/parity/produto/contract/` e `src/test/resources/it/parity/produto/contract/contract.json`), preservando os caminhos relativos; falhar listando cada caminho ausente (FR-001, FR-013).

### Geração e comparação real

- [X] T026 [US3] Gerar a aplicação completa em `<temp>/full` com `org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate` e as opções de `contracts/parity-oracle.md`, seção 2: `archetypeGroupId=com.eda-archetype`, `archetypeArtifactId=eda-archetype`, `archetypeVersion=0.0.1-SNAPSHOT`, `groupId=it.parity`, `artifactId=app-parity-full`, `version=0.0.1-SNAPSHOT`, `package=it.parity`, `entity_name=Produto`, `entity_package_name=produto`, `enable_custom_entity_attributes=true`, `custom_entity_attributes_list=Long:id,String:nome`, `custom_entity_attribute_imports=none`, `contract_enum_definitions=none`, `contract_nested_type_definitions=none`, `entity_contract_file_path=<arquivo do T023>`, `enable_lombok_support=false`, `enable_folder_src_test_java=true`, `enable_jwt_authentication=false`, `java_version=21`, `interactiveMode=false` e `outputDirectory=<temp>/full`; limite de 120 s.
- [X] T027 [US3] Gerar a aplicação auxiliar em `<temp>/partial` pelo caminho completo com as mesmas opções do T026, trocando `artifactId=app-parity-partial`, `entity_name=Cliente`, `entity_package_name=cliente` e `entity_contract_file_path=<contrato Cliente>`; o contrato de `Cliente` é `{"entityName":"Cliente","attributes":[{"name":"id","value":1},{"name":"nome","value":"Maria"}]}`; instalar o parcial com `mvn -B -f feature-archetype/pom.xml clean install` (600 s) e acioná-lo sobre a aplicação auxiliar com `archetypeGroupId=com.eda-archetype`, `archetypeArtifactId=eda-feature-archetype`, `archetypeVersion=0.0.1-SNAPSHOT`, `groupId=it.parity`, `artifactId=__eda_partial_sentinel__`, `version=0.0.1-SNAPSHOT`, `package=it.parity`, `interactiveMode=false`, `outputDirectory=<aplicação auxiliar>` e as 9 opções da tabela do parcial (`entity_name=Produto`, `entity_package_name=produto`, `enable_custom_entity_attributes=true`, `custom_entity_attributes_list=Long:id,String:nome`, `custom_entity_attribute_imports=none`, `contract_enum_definitions=none`, `contract_nested_type_definitions=none`, `entity_contract_file_path=<arquivo do T023>`, `enable_lombok_support=false`); limite de 120 s (FR-014).
- [X] T028 [US3] Em `src/test/archetype-post-generate/ParityOracleTest.groovy`, extrair as duas fatias com `featureSlice(fullApp)` e `featureSlice(partialApp)` para `fullSlice` e `partialSlice`; declarar `def scenarioNames = [basePackage: "it.parity", entityPackage: "produto", entityName: "Produto"]` e comparar com `differences(fullSlice, partialSlice, scenarioNames, scenarioNames)`, imprimir `[parity] compared files: <n>` (20 no cenário fixo), cada diferença como `<rótulo>: <caminho>` e `[parity] differences: <n>`; registrar `check("the two paths produce the same feature slice", differences.isEmpty())`; o fechamento da suíte imprime `ALL CHECKS PASSED` quando todas as checagens passam (`data-model.md` → `ParityReport.comparedFiles`, `ParityReport.differences` e `ParityReport.passed`; `contracts/parity-oracle.md`, seção 4; FR-005, FR-006).

### Validação da User Story 3

- [X] T029 [US3] Validar a comparação real: rodar `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B -f feature-archetype/pom.xml clean install`; rodar `mvn -B test "-Deda.verify.parity=true"` e conferir `compared files: 20` e `differences: 0`; rodar `mvn -B clean test` e conferir `SKIP: ParityOracleTest runs only with -Deda.verify.parity=true` e nenhum diretório `app-parity-*` criado no repositório (FR-011).

**Checkpoint**: comparação real funciona no modo opt-in e o build padrão continua barato e sem geração.

---

## Phase 6: User Story 4 - Fase 4 — Contraprova Real (Priority: P4)

**Goal**: provar que o comparador detecta divergência na saída real, e não apenas nas árvores artificiais.

**Independent Test**: alterar uma linha de uma cópia da fatia gerada pelo caminho completo e conferir que a comparação acusa a diferença.

**Depende de**: Fase 3.

**Tests**: contraprova real dentro da suíte de paridade.

- [X] T030 [US4] Depois da comparação positiva em `src/test/archetype-post-generate/ParityOracleTest.groovy`, acrescentar a linha `// parity probe` ao final de `fullSlice/src/main/java/it/parity/produto/Produto.java` (cópia da fatia), nunca na aplicação gerada nem no repositório (`data-model.md` → `MutationProbe.targetPath` e `MutationProbe.appendedLine`; `contracts/parity-oracle.md`, seção 6).
- [X] T031 [US4] Rodar `differences(fullSlice, partialSlice, scenarioNames, scenarioNames)` de novo em `src/test/archetype-post-generate/ParityOracleTest.groovy` e afirmar que a lista tem pelo menos 1 diferença com `kind` `conteúdo difere` para `src/main/java/it/parity/produto/Produto.java` (`data-model.md` → `MutationProbe.expectedKind`); imprimir `PASS: the oracle detects a mutated feature file` quando a mutação for detectada e falhar quando a lista ficar vazia (FR-015).
- [X] T032 [US4] Validar a contraprova em `src/test/archetype-post-generate/ParityOracleTest.groovy`: rodar `mvn -B test "-Deda.verify.parity=true"` e conferir no log `[parity] compared files: 20` e `PASS: the oracle detects a mutated feature file`; confirmar que a aplicação gerada e o repositório não foram alterados (FR-015, SC-004).

**Checkpoint**: a contraprova prova que a verificação falha quando deveria.

---

## Phase 7: User Story 5 - Fase 5 — Portão Opt-in na Integração Contínua (Priority: P5)

**Goal**: a comparação real deixa de ser execução manual e passa a ser portão (checagem automática que bloqueia o avanço quando uma regra falha) permanente na CI.

**Independent Test**: ler a ordem dos passos de `.github/workflows/ci.yml` e conferir o passo de paridade entre o cenário combinado e as fixtures; o workflow (arquivo que descreve os passos automáticos da CI) fica verde com o passo.

**Depende de**: Fase 3.

**Tests**: sem testes novos; passo novo na CI.

- [X] T033 [US5] Inserir em `.github/workflows/ci.yml` o passo `Parity oracle (opt-in)` com `run: mvn -B test "-Deda.verify.parity=true"`, imediatamente depois do passo `Combined end-to-end scenario (opt-in)` e antes do passo `Integration fixtures`, com um comentário informando que ele depende dos dois artefatos (shell e parcial) instalados acima (`contracts/parity-oracle.md`, seção 5; FR-016).
- [X] T034 [P] [US5] Conferir em `.github/workflows/ci.yml` exatamente 1 ocorrência de `eda.verify.parity=true`, a ordem `Install the shell archetype` → `Install the partial archetype` → `Combined end-to-end scenario (opt-in)` → `Parity oracle (opt-in)` → `Integration fixtures` → `Installed JAR contract (opt-in)` e que o nome do job (conjunto de passos que roda junto na CI) `build + suites + partial + e2e + fixtures` não mudou.
- [X] T035 [P] [US5] Rodar `mvn -B clean test` e confirmar os portões de catálogo e fixtures preservados: `3.1` (35 opções) e `3.2` (18 filesets) de `src/test/archetype-post-generate/CatalogSyncContractTest.groovy`, `2.1` (9 opções) e `2.2` (2 filesets) de `src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy`, e 26 pastas em `src/test/resources/projects/` com o índice de `src/test/resources/projects/README.md` listando todas (FR-017, FR-018, FR-020).
- [X] T036 [US5] Depois de abrir o pull request para `main` (ou publicar em `main`), conferir no GitHub Actions 1 execução verde do workflow de `.github/workflows/ci.yml` com o passo novo e os demais portões verdes (FR-023, SC-007). A abertura do pull request é uma ação do mantenedor; nenhum comando de versionamento roda sem pedido explícito.

**Checkpoint**: o portão de paridade roda sozinho a cada mudança.

---

## Phase 8: Polish & Cross-Cutting Concerns

**Purpose**: fechar a feature com a validação completa, a regressão vizinha e a auditoria de escopo.

- [X] T037 Rodar `mvn -B clean test` a partir da raiz (`pom.xml`) e confirmar 54/54 suítes, `0 failed`, a mensagem `SKIP: ParityOracleTest runs only with -Deda.verify.parity=true` e nenhum diretório `app-parity-*` no repositório.
- [X] T038 Instalar o shell com `mvn -B clean install "-Darchetype.test.skip=true"` e o parcial com `mvn -B -f feature-archetype/pom.xml clean install`; rodar a cadeia de aceite de `specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/quickstart.md`: `mvn -B test "-Deda.verify.parity=true"`, `mvn -B test "-Deda.combined=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`; confirmar todas verdes e `26` fixtures em `src/test/resources/projects/`.
- [X] T039 [P] Auditar a regressão com `git status --porcelain`: a lista de arquivos alterados contém `src/test/archetype-post-generate/ParityOracleTest.groovy`, `src/test/groovy/run-archetype-post-generate-tests.groovy`, `.github/workflows/ci.yml`, `feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy`, `src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy`, `src/test/resources/partial/single-source/entity-expected.java` e os documentos desta feature em `specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/`; `README.md`, `src/test/resources/projects/`, `src/main/`, `pom.xml` e `feature-archetype/pom.xml` sem alteração; nenhuma pasta de migração; nenhum arquivo em `specs/` fora de `specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/` alterado (documentação histórica) (FR-017 a FR-024).
- [X] T040 [P] Reavaliar a constitution (`.specify/memory/constitution.md`, Princípios I a VI) contra as mudanças: a feature não cria opção, fileset, dependência nem template; a suíte segue `<Assunto>Test.groovy`; a instalação segue shell → parcial. Registrar que nenhuma violação existe e que nenhuma justificativa de complexidade é necessária.
- [X] T041 Limpar diretórios temporários `eda-parity-*` que sobrarem em `%TEMP%` com `Get-ChildItem -Path ([System.IO.Path]::GetTempPath()) -Filter 'eda-parity-*' -Directory | Remove-Item -Recurse -Force` e confirmar que `src/test/resources/projects/` e a raiz do repositório continuam sem artefatos gerados.

---

## Dependências & Ordem de Execução

### Dependências entre fases

- **Setup (Phase 1)**: sem dependência; começa imediatamente.
- **Foundational (Phase 2)**: depende do Setup; bloqueia todas as user stories.
- **User Stories (Phase 3+)**: dependem do Foundational e da coluna `Depende de` de cada fase.
- **Polish (Phase 8)**: depende de todas as fases de feature.

### Dependências entre user stories

| Fase da feature | User story | Priority | Depende de |
|---|---|---|---|
| Fase 1 | US1 — Comparador de Fatias e Prova Sintética | P1 | — |
| Fase 2 | US2 — Registro da Suíte no Runner | P2 | Fase 1 |
| Fase 3 | US3 — Comparação Ponta a Ponta Opt-in | P3 | Fase 1 |
| Fase 4 | US4 — Contraprova Real | P4 | Fase 3 |
| Fase 5 | US5 — Portão Opt-in na Integração Contínua | P5 | Fase 3 |

### Grafo de dependências

```text
Phase 1: Setup
  └──> Phase 2: Foundational
         └──> Phase 3: US1 (Fase 1) — MVP
                ├──> Phase 4: US2 (Fase 2)
                └──> Phase 5: US3 (Fase 3)
                       ├──> Phase 6: US4 (Fase 4)
                       └──> Phase 7: US5 (Fase 5)

Phase 8: Polish (depois de todas as fases de feature)
```

### Dentro de cada user story

- As funções do comparador vêm antes das checagens que as chamam: a suíte é um script Groovy e a checagem precisa da função para executar.
- A suíte só é registrada no runner na mesma fase em que o arquivo é criado (Foundational), para o build padrão nunca ficar vermelho.
- A comparação real só entra depois da prova sintética e da confirmação do registro.
- A contraprova só entra depois da comparação real positiva.
- O passo de CI só entra depois da comparação real (Fase 3); a contraprova (US4) pode andar em paralelo com o portão (US5).
- Cada fase termina com o build padrão verde e com o resultado mensurável do plano.

### Oportunidades paralelas

- `T003` e `T004` (Setup): linhas de base independentes, sem escrita no projeto.
- `T017` (US2) consome o log de `mvn -B clean test`; roda depois de T018/T020, não em paralelo.
- `T034` (US5) e `T035` (US5): leitura do workflow em paralelo com os portões de catálogo e fixtures.
- `T039` e `T040` (Polish): auditoria de escopo e revisão da constitution em paralelo.
- US2 e US3 podem andar em paralelo depois de US1: US2 só lê e roda o build; US3 edita a suíte.
- US4 e US5 podem andar em paralelo depois de US3: US4 edita a suíte; US5 edita o workflow.

---

## Exemplos de paralelismo

```text
# Setup: duas linhas de base independentes
Tarefa: "Registrar 53 suítes, 56 arquivos .groovy e 26 fixtures"
Tarefa: "Registrar 35/18 no shell, 9/2 no parcial e 26 fixtures"

# US5: workflow e catálogo
Tarefa: "Conferir 1 ocorrência de eda.verify.parity=true e a ordem dos passos"
Tarefa: "Conferir 35/18 no shell, 9/2 no parcial e 26 fixtures"

# Duas pessoas depois de US3
Pessoa A: "Phase 6: contraprova real"
Pessoa B: "Phase 7: portão opt-in na CI"
```

---

## Estratégia de Implementação

### MVP First (User Story 1 Only)

1. Complete a Phase 1: Setup.
2. Complete a Phase 2: Foundational (crítica; bloqueia todas as stories).
3. Complete a Phase 3: User Story 1 — comparador + quatro checagens sintéticas + normalização.
4. **PARE e VALIDE**: rodar `mvn -B clean test`, conferir 54/54, `ALL CHECKS PASSED` e nenhuma geração.
5. Demonstre o comparador e a prova sintética. Esse é o MVP (Minimum Viable Product: menor versão que entrega valor de ponta a ponta).

### Incremental Delivery

| Entrega | Fases | Valor entregue |
|---|---|---|
| MVP | Setup + Foundational + US1 | Comparador de fatias e prova sintética no build padrão |
| +US2 | Phase 4 | Registro confirmado, cobertura e consistência verdes |
| +US3 | Phase 5 | Comparação real opt-in das duas gerações |
| +US4 | Phase 6 | Prova de que a verificação detecta uma mutação real |
| +US5 | Phase 7 | Portão automático na integração contínua |
| Fechamento | Phase 8 | Regressão vizinha, escopo preservado e limpeza |

### Parallel Team Strategy

Com mais de uma pessoa:

1. A equipe conclui Setup + Foundational junta.
2. Depois de US1, uma pessoa confirma o runner (US2) e outra faz a comparação real (US3).
3. Depois de US3, uma pessoa faz a contraprova (US4) e outra instala o portão na CI (US5).
4. O Polish fecha com a validação completa.

---

## Notas

- `[P]` marca tarefas com arquivos diferentes e sem dependência de tarefa incompleta.
- `[USn]` liga a tarefa à user story; fora das fases de user story, não aparece.
- Cada user story é completável e testável sozinha; pare em cada checkpoint para validar.
- Não há commit automático: o versionamento só acontece por pedido explícito do usuário.
- Não altere `README.md`, `src/test/resources/projects/`, `pom.xml` de dependências, catálogo, opções ou filesets; a única alteração de produção autorizada é a correção da derivação do parcial (FR-019).
- As mensagens de log são parte do aceite: `[parity] compared files: 20`, `[parity] differences: 0`, `ALL CHECKS PASSED`, `SKIP: ParityOracleTest runs only with -Deda.verify.parity=true` e `PASS: the oracle detects a mutated feature file`.

---

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Oráculo de paridade | Comparação automática entre duas saídas que deveriam ser iguais; exemplo: saída do shell e saída do parcial. | Contexto; Fases 1–5 |
| Fatia compartilhada | Conjunto de arquivos que os dois caminhos devem produzir iguais. | Contexto; Fases 1 e 3 |
| Shell (caminho completo) | Estrutura inicial completa da aplicação, gerada pelo caminho completo. | Contexto; Fases 1, 3 e 5 |
| Parcial (caminho parcial) | Gerador que acrescenta uma funcionalidade a uma aplicação já existente. | Contexto; Fases 1, 3 e 5 |
| Suíte | Conjunto de verificações automáticas, normalmente um arquivo por assunto. | Fases 1 e 2 |
| Runner | Programa que executa as suítes do projeto. | Fase 1; Convenções |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: `entity-contract`. | Fase 1; Fase 5 |
| Opt-in | Modo ligado só quando alguém pede explicitamente. | Contexto; Fases 3 e 5 |
| Contraprova | Alteração artificial feita de propósito para provar que a verificação detecta erro. | Contexto; Fase 4 |
| Normalização | Troca de nomes esperadamente diferentes por marcadores fixos antes de comparar. | Fase 1; Fase 3 |
| Portão | Checagem automática que bloqueia o avanço quando uma regra falha. | Fase 5 |
| Integração contínua (CI) | Rotina automática que constrói e testa o projeto a cada mudança. | Contexto; Fase 5 |
| Catálogo | Lista de opções e filesets que o gerador conhece. | Fase 1; Fase 5 |
| Fileset | Grupo de arquivos copiados juntos numa geração. | Contexto; Fase 1; Fase 5 |
| Artefato | Produto final do build; exemplo: o JAR do arquétipo. | Fase 1; Fase 3 |
| Contrato de dados | Descrição dos dados e das escolhas de uma funcionalidade. | Contexto; Fase 3 |
| POM (Project Object Model) | Arquivo que declara como o projeto é compilado e empacotado. | Convenções |
| TDD (Test-Driven Development) | Prática de escrever o teste antes do código. | Mapa de fases; Notas |
| Maven | Ferramenta que compila, testa e empacota projetos Java. | Contexto; Convenções |
| Groovy | Linguagem de script que roda na máquina virtual Java. | Contexto; Convenções |
| JDK (Java Development Kit) | Conjunto de ferramentas para compilar e rodar Java. | Convenções |
| JUnit | Biblioteca padrão de testes para Java. | Convenções |
| MVP (Minimum Viable Product) | Menor versão que entrega valor de ponta a ponta. | Estratégia de Implementação |
| Snapshot | Retrato do conteúdo de uma árvore de arquivos, com os nomes normalizados. | Fase 1; Fase 3 |
| Workflow | Arquivo que descreve os passos automáticos da integração contínua. | Fase 5 |
| Job | Conjunto de passos que roda junto na integração contínua. | Fase 5 |

---

## Phase 9: Convergence

- [X] T042 Registrar a exceção autorizada da derivação do parcial em `spec.md` (Assumptions e FR-019) e em `plan.md`: `DeriveSharedTemplates.groovy` passou a preservar a linha em branco antes do construtor e o término do template do shell, o que altera a saída do parcial para igualá-la à do shell; reescrever FR-017/FR-019 para refletir a correção autorizada, sem remover o MUST de que o restante das saídas permanece inalterado, per FR-017, FR-019 (contradicts)
- [X] T043 Registrar em `plan.md` e em `contracts/parity-oracle.md` que a trava `3.6` de `src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy` passou de "exatamente um CRLF" para "término igual ao do template do shell", com `src/test/resources/partial/single-source/entity-expected.java` alinhado ao novo contrato, declarando que a verificação não foi enfraquecida, per FR-021 (contradicts)
- [X] T044 Atualizar a seção `Project Structure` de `plan.md` para listar `feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy`, `src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy` e `src/test/resources/partial/single-source/entity-expected.java`, removendo a marca "parcial: sem mudança", per plan: Project Structure (unrequested)

---

## Phase 10: Convergence

- [X] T045 Alinhar `tasks.md` à exceção autorizada de FR-019: trocar no `Contexto` a frase "A entrega é somente de verificação" por uma frase que registre a correção autorizada da derivação do parcial e ajustar a nota de `Notas` que proíbe alterar código de produção para admitir a mesma exceção, per FR-019 (contradicts)
- [X] T046 Corrigir a lista de arquivos esperados de T039 em `tasks.md` para incluir `feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy`, `src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy` e `src/test/resources/partial/single-source/entity-expected.java`, removendo a afirmação de que `feature-archetype/src/main/` permaneceu sem alteração, per T039, FR-017 (partial)
