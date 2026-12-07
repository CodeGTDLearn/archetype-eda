# Tasks: Oráculo de Paridade entre as Saídas do Shell e do Parcial

**Input**: Design documents from `/specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/`

**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/

**Tests**: A feature pede testes explicitamente (FR-007, FR-015 e SC-004), então as tarefas de checagem existem, mas ficam dentro da própria suíte Groovy, sem JUnit.

**Organization**: As tarefas estão agrupadas por user story, para que cada fase possa ser implementada e testada isoladamente.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Pode rodar em paralelo (arquivos diferentes, sem dependência de tarefa incompleta)
- **[Story]**: A user story da tarefa (US1 a US5)
- Todo task cita o caminho exato do arquivo

## Path Conventions

- Módulo Maven raiz na raiz do repositório: `pom.xml`
- Projeto Maven separado do parcial: `feature-archetype/pom.xml`
- Suítes de verificação: `src/test/archetype-post-generate/`
- Runner das suítes: `src/test/groovy/run-archetype-post-generate-tests.groovy`
- Cenários fixos: `src/test/resources/projects/`
- Integração contínua (CI, rotina automática que constrói e testa o projeto a cada mudança): `.github/workflows/ci.yml`

---

## Mapa de fases (PHASE-MAP v1)

```text
PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
| Fase 1 | Comparador de Fatias e Prova Sintética | US1 | P1 | Phase 3 | — | Quatro checagens sintéticas novas |
| Fase 2 | Registro da Suíte no Runner | US2 | P2 | Phase 4 | Fase 1 | Atualizar as checagens de cobertura e de consistência |
| Fase 3 | Comparação Ponta a Ponta Opt-in | US3 | P3 | Phase 5 | Fase 1 | Checagens novas do comparador real, executadas só no modo opt-in |
| Fase 4 | Contraprova Real | US4 | P4 | Phase 6 | Fase 3 | Contraprova real dentro da suíte de paridade |
| Fase 5 | Portão Opt-in na Integração Contínua | US5 | P5 | Phase 7 | Fase 3 | Sem testes novos; passo novo na CI |
```

**Tests**: as quatro checagens sintéticas aparecem dentro da própria suíte, no arquivo `src/test/archetype-post-generate/ParityOracleTest.groovy`; a verificação de cobertura atualiza `src/test/archetype-post-generate/CoverageRegistryTest.groovy`; a contraprova real usa a saída gerada; a Fase 5 não cria teste novo.

### Como executar por fase da feature

- Fase 1: `/speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Comparador de Fatias e Prova Sintética. Não execute as demais.`
- Fase 2: `/speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Registro da Suíte no Runner. Requer Fase 1. Não execute as demais.`
- Fase 3: `/speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Comparação Ponta a Ponta Opt-in. Requer Fase 1. Não execute as demais.`
- Fase 4: `/speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Contraprova Real. Requer Fase 3. Não execute as demais.`
- Fase 5: `/speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Portão Opt-in na Integração Contínua. Requer Fase 3. Não execute as demais.`

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Garantir que os artefatos instalados e a linha de base das suítes estão corretos antes de escrever código.

- [ ] T001 Instalar o shell e o parcial no repositório local Maven rodando `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B -f feature-archetype/pom.xml clean install` a partir de `pom.xml` e `feature-archetype/pom.xml`
- [ ] T002 [P] Registrar a linha de base: conferir 53 suítes na lista `suites` de `src/test/groovy/run-archetype-post-generate-tests.groovy` e `mvn -B clean test` verde

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Criar o esqueleto da suíte que todas as fases seguintes reutilizam.

**CRITICAL**: Nenhuma user story começa antes desta fase, porque todas acrescentam blocos ao mesmo arquivo.

- [ ] T003 Criar `src/test/archetype-post-generate/ParityOracleTest.groovy` com o comentário de abertura (o que a suíte prova e como rodá-la), o helper `check(String name, boolean condition)`, o contador de falhas, o resumo `ALL CHECKS PASSED` e o fechamento com exceção quando houver falha

**Checkpoint**: O arquivo da suíte existe e a implementação das user stories pode começar.

---

## Phase 3: User Story 1 - Fase 1 — Comparador de Fatias e Prova Sintética (Priority: P1) 🎯 MVP

**Goal**: Existir uma rotina que compare duas árvores de arquivos, liste as diferenças com três rótulos e prove a detecção com árvores artificiais.

**Independent Test**: `mvn -B clean test` mostra as quatro checagens e o resumo `ALL CHECKS PASSED`, sem gerar nenhuma aplicação.

### Tests for User Story 1

> **NOTE**: As checagens abaixo são a própria prova da Fase 1 e devem falhar antes da implementação funcionar.

- [ ] T004 [US1] Implementar `normalizeText(String text, String basePackage, String entityPackage, String entityName)` em `src/test/archetype-post-generate/ParityOracleTest.groovy`, substituindo nesta ordem `it/parity` → `__base_path__`, `it.parity` → `__base__`, `produto` → `__entity_package__` e `Produto` → `__entity__`
- [ ] T005 [US1] Implementar `snapshot(File root)` em `src/test/archetype-post-generate/ParityOracleTest.groovy`, lendo cada arquivo em UTF-8 e devolvendo um mapa `caminho relativo com barras / → texto normalizado`
- [ ] T006 [US1] Implementar `differences(File left, File right, String basePackage, String entityPackage, String entityName)` em `src/test/archetype-post-generate/ParityOracleTest.groovy`, com os rótulos `faltando na esquerda`, `faltando na direita` e `conteúdo difere`, em lista ordenada por caminho e depois por rótulo
- [ ] T007 [US1] Acrescentar em `src/test/archetype-post-generate/ParityOracleTest.groovy` a checagem de duas árvores temporárias idênticas que produz lista de diferenças vazia
- [ ] T008 [US1] Acrescentar em `src/test/archetype-post-generate/ParityOracleTest.groovy` a checagem de linha extra na árvore da direita que produz `conteúdo difere`
- [ ] T009 [US1] Acrescentar em `src/test/archetype-post-generate/ParityOracleTest.groovy` a checagem de arquivo extra na árvore da direita que produz `faltando na esquerda`
- [ ] T010 [US1] Acrescentar em `src/test/archetype-post-generate/ParityOracleTest.groovy` a checagem de arquivo apagado da árvore da direita que produz `faltando na direita`
- [ ] T011 [US1] Acrescentar em `src/test/archetype-post-generate/ParityOracleTest.groovy` a checagem de nomes de pacote base, pacote da entidade e entidade diferentes nas duas árvores que não gera diferença
- [ ] T012 [US1] Rodar `mvn -B clean test` e confirmar as quatro checagens, o resumo `ALL CHECKS PASSED` e nenhuma chamada de geração Maven em `src/test/archetype-post-generate/ParityOracleTest.groovy`

**Checkpoint**: A Fase 1 da feature está pronta e demonstrável sozinha; o build padrão continua sem gerar aplicação.

---

## Phase 4: User Story 2 - Fase 2 — Registro da Suíte no Runner (Priority: P2)

**Goal**: A suíte nova passa a ser executada pelo build padrão, é contada pelas checagens de cobertura e imprime a dispensa do modo real.

**Independent Test**: A lista oficial de suítes contém `ParityOracleTest.groovy` uma única vez; `mvn -B clean test` passa com 54 de 54 suítes e imprime `SKIP`.

- [ ] T013 [US2] Adicionar a guarda opt-in (modo ligado só quando pedido explicitamente) no topo de `src/test/archetype-post-generate/ParityOracleTest.groovy`: quando `System.getProperty("eda.verify.parity")` não for `true`, imprimir `SKIP: ParityOracleTest runs only with -Deda.verify.parity=true` e retornar
- [ ] T014 [US2] Registrar `src/test/archetype-post-generate/ParityOracleTest.groovy` na lista `suites` de `src/test/groovy/run-archetype-post-generate-tests.groovy`, imediatamente após `CombinedScenarioTest.groovy`
- [ ] T015 [US2] Atualizar as contagens verificadas em `src/test/archetype-post-generate/CoverageRegistryTest.groovy` e em `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` para 54 suítes e 57 arquivos `.groovy`, sem remover ou enfraquecer nenhuma regra e sem alterar `README.md`
- [ ] T016 [US2] Rodar `mvn -B clean test` a partir de `src/test/groovy/run-archetype-post-generate-tests.groovy` e conferir 54 de 54 suítes, a mensagem `SKIP` e as checagens de cobertura e de consistência verdes

**Checkpoint**: A suíte roda no build padrão e nada é gerado sem a opção.

---

## Phase 5: User Story 3 - Fase 3 — Comparação Ponta a Ponta Opt-in (Priority: P3)

**Goal**: Gerar as duas aplicações com o mesmo cenário fixo, extrair a fatia compartilhada e comparar, falhando em qualquer divergência.

**Independent Test**: `mvn -B test "-Deda.verify.parity=true"` gera as duas aplicações, imprime `compared files: 20`, `differences: 0` e `ALL CHECKS PASSED`; `mvn -B clean test` imprime `SKIP`.

### Implementation for User Story 3

- [ ] T017 [US3] Copiar os helpers `mavenCommand`, `runProcess` e `deleteTreeWithRetry` de `src/test/archetype-post-generate/CombinedScenarioTest.groovy` para `src/test/archetype-post-generate/ParityOracleTest.groovy`, com 120 s por geração e 600 s para a instalação do parcial
- [ ] T018 [US3] Definir o cenário fixo em `src/test/archetype-post-generate/ParityOracleTest.groovy` conforme `ParityScenario` de `data-model.md`: pacote base `it.parity`, entidade `Produto`, pacote `produto`, atributos `Long:id,String:nome`, importações `none`, enums `none`, tipos aninhados `none`, Lombok desligado, pasta de testes ligada, autenticação JWT desligada e `java_version=21`
- [ ] T019 [US3] Escrever o contrato `{"entityName":"Produto","attributes":[{"name":"id","value":1},{"name":"nome","value":"Cadeira"}]}` em arquivo temporário único e reutilizá-lo nas duas gerações em `src/test/archetype-post-generate/ParityOracleTest.groovy`
- [ ] T020 [US3] Implementar em `src/test/archetype-post-generate/ParityOracleTest.groovy` a geração do caminho completo `app-parity-full` com as opções da tabela da seção 2 de `contracts/parity-oracle.md`
- [ ] T021 [US3] Implementar em `src/test/archetype-post-generate/ParityOracleTest.groovy` a geração da aplicação auxiliar `app-parity-partial` com `Cliente`/`cliente`, a instalação `mvn -B -f feature-archetype/pom.xml clean install` e o acionamento do parcial com `Produto`, artefato sentinela e as 9 opções
- [ ] T022 [US3] Implementar `featureSlice(File app)` em `src/test/archetype-post-generate/ParityOracleTest.groovy`, copiando os 20 caminhos de `Slice.paths` em `data-model.md` para um diretório temporário, com caminhos relativos preservados
- [ ] T023 [US3] Comparar as duas fatias em `src/test/archetype-post-generate/ParityOracleTest.groovy`, imprimir `compared files` e cada diferença, falhar quando a lista não estiver vazia, imprimir `ALL CHECKS PASSED` quando estiver e limpar os diretórios temporários no bloco `finally`
- [ ] T024 [US3] Rodar `mvn -B test "-Deda.verify.parity=true"` e conferir 20 arquivos comparados, 0 diferenças e `ALL CHECKS PASSED`; rodar `mvn -B clean test` e conferir `SKIP`

**Checkpoint**: A comparação real funciona e é opt-in; o build padrão segue rápido.

---

## Phase 6: User Story 4 - Fase 4 — Contraprova Real (Priority: P4)

**Goal**: Provar que o comparador detecta divergência na saída real.

**Independent Test**: A suíte imprime `PASS: the oracle detects a mutated feature file` na mesma execução do modo real.

- [ ] T025 [US4] Acrescentar em `src/test/archetype-post-generate/ParityOracleTest.groovy`, logo após a comparação positiva, a mutação que acrescenta a linha `// parity probe` ao final de `src/main/java/it/parity/produto/Produto.java` na cópia `fullSlice` e afirma que `differences(...)` devolve lista não vazia, imprimindo `PASS: the oracle detects a mutated feature file`
- [ ] T026 [US4] Rodar `mvn -B test "-Deda.verify.parity=true"` e conferir, em `src/test/archetype-post-generate/ParityOracleTest.groovy`, a contagem de 20 arquivos e a aprovação da contraprova; confirmar que uma lista vazia após a mutação faria a verificação falhar

**Checkpoint**: A detecção está provada na saída real, não apenas em árvores artificiais.

---

## Phase 7: User Story 5 - Fase 5 — Portão Opt-in na Integração Contínua (Priority: P5)

**Goal**: A comparação real passa a rodar sozinha a cada mudança.

**Independent Test**: `.github/workflows/ci.yml` contém 1 passo `Parity oracle (opt-in)` entre o cenário combinado e as fixtures, e o workflow fica verde.

- [ ] T027 [US5] Inserir em `.github/workflows/ci.yml` o passo `Parity oracle (opt-in)` com `mvn -B test "-Deda.verify.parity=true"`, entre `Combined end-to-end scenario (opt-in)` e `Integration fixtures`, com comentário dizendo que ele usa os dois artefatos instalados acima
- [ ] T028 [US5] Conferir em `.github/workflows/ci.yml` exatamente 1 ocorrência de `eda.verify.parity=true` e a ordem dos passos com `Select-String`
- [ ] T029 [US5] Rodar localmente a sequência do workflow — `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B -f feature-archetype/pom.xml clean install`, `mvn -B test "-Deda.combined=true"`, `mvn -B test "-Deda.verify.parity=true"` e `mvn -B clean integration-test` — e confirmar tudo verde, sem mudança de catálogo em `src/test/archetype-post-generate/MetadataContractTest.groovy`

**Checkpoint**: O portão está instalado e os demais portões continuam verdes.

---

## Phase 8: Polish & Cross-Cutting Concerns

**Purpose**: Fechar a feature sem tocar no que está fora do escopo.

- [ ] T030 [P] Validar o contrato de regressão de `contracts/parity-oracle.md` seção 7: 26 cenários em `src/test/resources/projects/`, `README.md` sem alteração, 0 opção nova e 35/18 e 9/2 preservados nos testes de catálogo
- [ ] T031 [P] Executar os cenários 1 a 5 de `quickstart.md` e registrar os resultados esperados: `SKIP` no build padrão, `compared files: 20`, `differences: 0`, aprovação da contraprova e workflow com o passo de paridade
- [ ] T032 Conferir a contagem final de suítes e arquivos em `src/test/groovy/run-archetype-post-generate-tests.groovy` e em `src/test/archetype-post-generate/`, e confirmar 54 suítes e 57 arquivos `.groovy`

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: sem dependência; pode começar imediatamente
- **Foundational (Phase 2)**: depende de Setup; bloqueia todas as user stories
- **User Stories (Phase 3 a 7)**: dependem de Foundational
  - US1 (P1) e depois US2 (P2)
  - US3 (P3) depende da Fase 1 (US1)
  - US4 (P4) depende de US3
  - US5 (P5) depende de US3
- **Polish (Phase 8)**: depende de todas as user stories concluídas

### User Story Dependencies

- **User Story 1 (P1)**: começa após Foundational; não depende de outra história
- **User Story 2 (P2)**: começa após Foundational; depende da suíte criada em US1
- **User Story 3 (P3)**: começa após Foundational; usa o comparador de US1
- **User Story 4 (P4)**: começa após US3; reutiliza a fatia gerada
- **User Story 5 (P5)**: começa após US3; publica o comando da suíte na CI

### Within Each User Story

- US1: normalização, depois retrato, depois comparação, depois as quatro checagens na ordem igual, linha extra, arquivo extra e arquivo apagado
- US2: guarda opt-in, depois registro no runner, depois contagens, depois a execução do build
- US3: helpers, depois cenário, depois contrato, depois as duas gerações, depois a extração, depois a comparação
- US4: mutação, depois a reexecução
- US5: passo, depois a verificação do arquivo, depois a execução local da ordem

### Parallel Opportunities

- T002 pode rodar em paralelo com T001
- T030 e T031 podem rodar em paralelo ao final
- Dentro de uma user story, os blocos mexem no mesmo arquivo e por isso não são paralelizáveis

---

## Parallel Example: Setup

```text
Task: "Instalar o shell e o parcial no repositório local Maven"
Task: "Registrar a linha de base com 53 suítes e mvn -B clean test"
```

## Parallel Example: Polish

```text
Task: "Validar o contrato de regressão (26 fixtures, README sem alteração)"
Task: "Executar os cenários 1 a 5 de quickstart.md"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Completar Phase 1: Setup
2. Completar Phase 2: Foundational
3. Completar Phase 3: User Story 1
4. **STOP and VALIDATE**: rodar `mvn -B clean test` e conferir as quatro checagens e `ALL CHECKS PASSED`
5. O comparador já serve como prova local, mesmo antes de entrar no runner

### Incremental Delivery

1. Setup e Foundational deixam o esqueleto pronto
2. US1 entrega o comparador e a prova sintética (MVP)
3. US2 entrega o registro no build padrão
4. US3 entrega a comparação real opt-in
5. US4 entrega a contraprova real
6. US5 entrega o portão na CI
7. Cada fase acrescenta valor sem quebrar as anteriores

---

## Notes

- [P] indica arquivos diferentes e nenhuma dependência de tarefa incompleta
- [USn] aparece apenas nas fases de user story
- Toda tarefa cita o caminho exato do arquivo
- Nenhuma tarefa cria opção, fileset, fixture, dependência ou módulo novo
- O README e a documentação histórica não são alterados
