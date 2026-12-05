# Tasks: Shell C2 + Primeira Funcionalidade no Gerador de Aplicações

**Feature**: `018-c2-modular-monolith-domain-part1-shell-first-feature`
**Input**: `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`, `spec.md`, `research.md`, `data-model.md`, `contracts/` e `quickstart.md`
**Prerequisites**: `plan.md` (obrigatório), `spec.md` (obrigatório), `research.md`, `data-model.md`, `contracts/` e `.specify/memory/constitution.md`
**Status do artefato**: CRIAÇÃO — `tasks.md` criado do zero.
**Tests**: atualização das suítes e fixtures existentes; nenhum teste novo.

**Organização**: as tarefas são agrupadas por fase da feature (user story). O mapa abaixo é o contrato de faseamento e não deve ser renumerado, agrupado ou subdividido.

## Termos usados

- **Archetype**: molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica.
- **Template**: modelo de texto usado para gerar arquivos; exemplo: o modelo de um arquivo de configuração.
- **Fileset**: conjunto de arquivos que o gerador copia junto; exemplo: o grupo de arquivos de configuração.
- **Pós-processador**: programa que ajusta o projeto depois da geração; exemplo: o programa que apaga pastas quando uma opção está desligada.
- **Suíte**: conjunto de verificações automáticas que interrompem a construção quando uma regra é violada; exemplo: um conjunto de checagens que roda no build.
- **Fixture**: cenário de teste fixo com uma combinação de opções; exemplo: um cenário com autenticação ligada e testes desligados.
- **Contrato**: descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade.
- **Entidade**: conceito do negócio que vira cadastro; exemplo: médico.
- **Pacote**: agrupamento nomeado de código com uma fronteira lógica; exemplo: o pacote de médicos.
- **Núcleo compartilhado**: parte da aplicação usada por todas as funcionalidades; exemplo: configuração e segurança.
- **Funcionalidade**: parte do produto que entrega um comportamento de negócio; exemplo: cadastro de médico.
- **CRUD**: Create, Read, Update, Delete: criar, ler, atualizar e apagar registros; exemplo: cadastrar, listar, editar e apagar médicos.
- **JWT**: JSON Web Token: credencial assinada usada para autenticar chamadas; exemplo: a credencial que o cliente envia em cada chamada.
- **README**: arquivo de apresentação e documentação do projeto.
- **MVP**: Minimum Viable Product: menor versão que entrega valor; exemplo: uma primeira entrega reduzida ao essencial.
- **Autenticação**: processo de provar quem é o usuário; exemplo: entrar com usuário e senha.
- **Rota**: endereço que a aplicação expõe para receber chamadas; exemplo: `/api/medicos`.
- **Descritor de build**: arquivo que declara como o projeto é compilado e empacotado; exemplo: o `pom.xml`.
- **Build**: processo de compilar, testar e empacotar o projeto; exemplo: o build gera o arquivo executável.
- **Maven**: ferramenta de build e gestão de dependências; exemplo: o `mvn` usado nos comandos.
- **Monolito modular**: uma aplicação única, organizada em partes internas bem separadas; exemplo: um app com médicos e enfermeiros.
- **Topologia**: forma de organizar as partes de um sistema; exemplo: C1 ou C2.

## Mapa de fases

```text
PHASE-MAP v1
MODE: PHASED
```

| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Shell C2 + 1ª feature | US1 | P1 | Phase 3 | — | Atualizar as suítes e fixtures existentes |
| Fase 2 | Archetype partial para novas features | US2 | P2 | Phase 4 | Fase 1 | Atualizar as verificações existentes |
| Fase 3 | Fonte única dos templates | US3 | P3 | Phase 5 | Fase 1, Fase 2 | Atualizar as verificações existentes |

**FASEAMENTO: DETECTADO (3 fases, via plano (tabela))**

**Pré-requisitos**:
- Phase 1: Setup (preparação compartilhada).
- Phase 2: Foundational (base obrigatória).
- Fase final: Polish (acabamento e verificação final).

**Dependências**:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Phase 3 (Fase 1): depende de Foundational.
- Phase 4 (Fase 2): depende de Foundational + Fase 1.
- Phase 5 (Fase 3): depende de Foundational + Fase 1 + Fase 2.
- Polish: depende de todas as fases de feature.

**Testes**:
- Use a coluna Testes como fonte.
- Fase 1: atualizar as suítes de verificação e as fixtures existentes; não criar testes novos.
- Fases 2 e 3: atualizar as verificações existentes; não criar testes novos.
- Não há pedido de TDD (Test-Driven Development: escrever o teste antes do código) neste ciclo.
- Nenhuma fase pode terminar com suíte ou fixture vermelha.

**Escopo deste ciclo**: somente a Fase 1 (Phase 3) é executada. As Fases 2 e 3 ficam registradas nas Phases 4 e 5 como roteiro para ciclos futuros e não devem ser implementadas agora.

### Como executar por fase da feature

Caminho canônico: `/speckit-gen-implement` (pergunta por fase). Os prompts abaixo são a alternativa manual de uma fase.

- Fase 1:
  `/speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Shell C2 + 1ª feature. Não execute as demais.`

- Fase 2:
  `/speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Archetype partial para novas features. Requer Fase 1. Não execute as demais.`

- Fase 3:
  `/speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Fonte única dos templates. Requer Fase 1, Fase 2. Não execute as demais.`

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".
- O comando de implementação detectado é `/speckit.implement`.

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: confirmar a linha de base antes de mover qualquer arquivo.

- [X] T001 [P] Confirmar a linha de base: 35 opções em `src/main/resources/META-INF/maven/archetype_metadata_required_properties/`, 18 conjuntos de arquivos em `src/main/resources/META-INF/maven/archetype_metadata_filesets/`, 46 suítes registradas em `src/test/groovy/run-archetype-post-generate-tests.groovy`, 26 fixtures em `src/test/resources/projects/` e 29 arquivos do procedimento em `src/main/resources/llm-maven-flags-inference/`.
- [X] T002 [P] Estabelecer a linha de base verde com `mvn -B clean test`, usando `pom.xml`, para que qualquer falha posterior seja atribuída à mudança e não ao estado inicial.

**Checkpoint**: contagens e build inicial conhecidos.

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: preparar o pós-processador e os metadados para os caminhos novos. Nada da Phase 3 começa antes desta fase.

**⚠️ CRITICAL**: nenhuma tarefa da Phase 3 começa antes de T003–T011.

- [X] T003 [P] Atualizar `src/main/resources/META-INF/archetype_post_generate_body/body-06-path-src-main-variables.groovy`: criar `srcMainJavaBaseFolder` e `srcMainJavaConfigFolder`; renomear as variáveis `...EntityConfig...` para `...Config...`; apontar `folderJwtPath` para `<srcMainJavaConfigFolder>/authentication`.
- [X] T004 [P] Atualizar `src/main/resources/META-INF/archetype_post_generate_body/body-07-path-src-test-variables.groovy`: criar `srcTestJavaConfigPropertiesFolder`, `srcTestJavaConfigPropertiesListFolder` e `srcTestJavaConfigPropertiesMapFolder` sob `<srcTestJava>/<project_package>/config`.
- [X] T005 [P] Atualizar `src/main/resources/META-INF/archetype_post_generate_body/body-09-path-security-variables.groovy`: apontar a segurança para o núcleo (`<srcMainJavaConfigFolder>/authentication`) e não para a funcionalidade.
- [X] T006 [P] Marcar `src/main/resources/META-INF/maven/archetype_metadata_filesets/fileset-16-enable_folder_src_test_java-src-test-java.xml` com `packaged="true"` para o caminho físico dos testes espelhar o pacote Java.
- [X] T007 Atualizar os snippets de código principal para consumir as variáveis do núcleo, após T003: `snippet-02-enable_binding_external_properties.groovy`, `snippet-03-enable_binding_external_properties-default.groovy`, `snippet-04-enable_binding_external_properties-list.groovy`, `snippet-05-enable_binding_external_properties-map.groovy` e `snippet-06-enable_binding_external_properties-mutability.groovy`, em `src/main/resources/META-INF/archetype_post_generate_snippets/`.
- [X] T008 Atualizar os snippets de testes para consumir as variáveis do núcleo, após T004: `snippet-07-enable_binding_external_properties_tests.groovy`, `snippet-08-enable_binding_external_properties_tests-default.groovy`, `snippet-09-enable_binding_external_properties_tests-list.groovy`, `snippet-10-enable_binding_external_properties_tests-map.groovy`, `snippet-11-enable_binding_external_properties_tests-mutability.groovy` e `snippet-12-enable_binding_external_properties_tests-validated.groovy`, em `src/main/resources/META-INF/archetype_post_generate_snippets/`.
- [X] T009 Atualizar `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-01-enable_jwt_authentication.groovy` para remover, com a autenticação desligada, a pasta `<srcMainJavaConfigFolder>/authentication`, os 3 arquivos `<Entity>AuthenticationRepository.java`, `<Entity>UserDetails.java` e `<Entity>UserDetailsService.java` em `<srcMainJavaEntityFolder>`, e as 2 chaves em `src/main/resources/security/`, após T003 e T005.
- [X] T010 Atualizar `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-20-contract_schema_test.groovy` para usar `<srcTestJava>/<project_package>/<entity_package_name>/contract`, o mesmo caminho do `generator-04`, após T004.
- [X] T011 Confirmar e alinhar `src/main/resources/META-INF/archetype_post_generate_generators/generator-04-contract_schema_tests.groovy` à derivação única `<srcTestJava>/<project_package>/<entity_package_name>/contract`, após T004.

**Checkpoint**: pós-processador e fileset prontos para os caminhos do núcleo.

---

## Phase 3: User Story 1 - Fase 1 — Shell C2 + 1ª feature (Priority: P1)

**Goal**: fazer a geração atual produzir uma aplicação C2 (topologia de monolito modular em que cada parte é um pacote dentro da mesma aplicação), com a entrada e a infraestrutura compartilhada no pacote base e a primeira funcionalidade em um pacote próprio.

**Independent Test**: gerar a aplicação com autenticação ligada e desligada e conferir 1 aplicação, 1 descritor de build, 1 `ApiStarter.java` no pacote base, 0 pastas `config/` na funcionalidade, 4 peças genéricas de autenticação no núcleo, 3 vinculadas na funcionalidade, os testes de configuração no núcleo, o contrato em um único local, as rotas, o README e a árvore gerada; executar as 46 suítes e as 26 fixtures.

**Tests**: atualização das suítes e fixtures existentes; nenhum teste novo.

### Movimentação dos templates

- [X] T012 [P] [US1] Mover `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/ApiStarter.java` para `src/main/resources/archetype-resources/src/main/java/ApiStarter.java`; trocar o pacote para `${package}` e `@ConfigurationPropertiesScan(basePackages = "${package}.config.properties")`.
- [X] T013 [P] [US1] Mover `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/config/properties/**` (`ApplicationProperties.java`, `ApplicationPropertiesRecord.java`, `credentials/`, `list_properties/` e `map_properties/`) para `src/main/resources/archetype-resources/src/main/java/config/properties/**`; trocar os pacotes para `${package}.config.properties...`.
- [X] T014 [P] [US1] Renomear e mover `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/config/safe_routes/AdminRoutes.java` e `.../ApiRoutes.java` para `src/main/resources/archetype-resources/src/main/java/config/routes/`; trocar o pacote para `${package}.config.routes` e preservar as constantes.
- [X] T015 [P] [US1] Renomear e mover as peças genéricas `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/config/authentication/__entity_name__AuthenticationController.java` e `.../__entity_name__AuthenticationService.java` para `src/main/resources/archetype-resources/src/main/java/config/authentication/AuthenticationController.java` e `.../AuthenticationService.java`; remover o prefixo da entidade e o alias de injeção.
- [X] T016 [P] [US1] Renomear e mover as peças genéricas `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/config/authentication/__entity_name__JwtService.java` e `.../__entity_name__SecurityConfig.java` para `src/main/resources/archetype-resources/src/main/java/config/authentication/JwtService.java` e `.../SecurityConfig.java`; manter o cabeçalho `#set( $symbol_dollar = '$' )` e os `@Value("${jwt.*}")` literais.
- [X] T017 [P] [US1] Mover as 3 peças vinculadas `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/config/authentication/__entity_name__AuthenticationRepository.java`, `.../__entity_name__UserDetails.java` e `.../__entity_name__UserDetailsService.java` para a raiz de `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/`; trocar o pacote para `${package}.${entity_package_name}` e remover o import da própria entidade.
- [X] T018 [US1] Remover a pasta vazia `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/config/` depois das movimentações.

### Testes de configuração e contrato

- [X] T019 [P] [US1] Mover os 4 testes da raiz `ApplicationPropertiesRecordTest.java`, `ApplicationPropertiesRecordValidationTest.java`, `ApplicationPropertiesTest.java` e `ApplicationPropertiesValidationTest.java` de `src/main/resources/archetype-resources/src/test/java/__entity_package_name__/config/properties/` para `src/main/resources/archetype-resources/src/test/java/config/properties/`; trocar os pacotes para `${package}.config.properties`.
- [X] T020 [P] [US1] Mover os 3 testes de `list_properties` (`ListPropertiesImmutableTest.java`, `ListPropertiesRecordTest.java` e `ListPropertiesTest.java`) de `src/main/resources/archetype-resources/src/test/java/__entity_package_name__/config/properties/list_properties/` para `src/main/resources/archetype-resources/src/test/java/config/properties/list_properties/`; trocar os pacotes para `${package}.config.properties.list_properties`.
- [X] T021 [P] [US1] Mover os 3 testes de `map_properties` (`MapPropertiesImmutableTest.java`, `MapPropertiesRecordTest.java` e `MapPropertiesTest.java`) de `src/main/resources/archetype-resources/src/test/java/__entity_package_name__/config/properties/map_properties/` para `src/main/resources/archetype-resources/src/test/java/config/properties/map_properties/`; trocar os pacotes para `${package}.config.properties.map_properties`.
- [X] T022 [US1] Manter os 10 arquivos de contrato em `src/main/resources/archetype-resources/src/test/java/__entity_package_name__/contract/` com o pacote `${package}.${entity_package_name}.contract`; confirmar que `snippet-20` e `generator-04` apontam para o mesmo local e que não existe segunda pasta `contract`.

### Atualização das suítes

- [X] T023 [P] [US1] Atualizar `src/test/archetype-post-generate/BodyVariablesTest.groovy` para os nomes e caminhos `srcMainJavaBaseFolder`, `srcMainJavaConfigFolder`, `srcMainJavaConfigProperties*`, `srcTestJavaConfigProperties*` e `folderJwtPath`.
- [X] T024 [P] [US1] Atualizar `src/test/archetype-post-generate/SnippetAuthenticationTest.groovy`: semear `src/main/java/it/pkg/config/authentication/*` e os 3 arquivos `MyEntity*` em `src/main/java/it/pkg/myentity/`; com `false`, exigir 0 arquivos e 0 chaves; com `true`, exigir os 7 arquivos e as 2 chaves.
- [X] T025 [P] [US1] Atualizar `src/test/archetype-post-generate/SnippetBindingExternalPropertiesTest.groovy` para `base = src/main/java/it/pkg/config/properties`.
- [X] T026 [P] [US1] Atualizar `src/test/archetype-post-generate/SnippetBindingExternalPropertiesTestTest.groovy` para `base = src/test/java/it/pkg/config/properties`.
- [X] T027 [P] [US1] Atualizar `src/test/archetype-post-generate/SnippetAbsentPropertyTest.groovy` para a lista de artefatos: autenticação genérica em `it/pkg/config/authentication`, 3 arquivos da entidade, configuração em `it/pkg/config/properties` e testes em `it/pkg/config/properties`.
- [X] T028 [P] [US1] Atualizar `src/test/archetype-post-generate/SnippetContractSchemaTestTest.groovy` para `contractDirRelative = src/test/java/it/pkg/myentity/contract`.
- [X] T029 [P] [US1] Atualizar `src/test/archetype-post-generate/PostProcessorPipelineTest.groovy`: semear a pasta genérica e os 3 arquivos da entidade; exigir a remoção dos 4 + 3 arquivos com JWT desligado.
- [X] T030 [P] [US1] Atualizar `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` com as quatro asserções de documentação: C2 como topologia inicial, pacote base como prefixo do núcleo e da funcionalidade, divisão núcleo/funcionalidade e local do contrato; proibir "decisão posterior" na seção de modularização.

### Atualização das fixtures

- [X] T031 [P] [US1] Atualizar `src/test/resources/projects/basic/verify.groovy` para `src/main/java/it/pkg/config/authentication` (ausente) e para a árvore de testes nova.
- [X] T032 [P] [US1] Atualizar `src/test/resources/projects/full/verify.groovy` para `src/main/java/it/pkg/config/authentication/SecurityConfig.java` e para as 7 peças de autenticação (4 no núcleo + 3 na funcionalidade).
- [X] T033 [P] [US1] Atualizar `src/test/resources/projects/minimal/verify.groovy` e `src/test/resources/projects/defaults-only/verify.groovy` para os caminhos `src/main/java/it/pkg/config/...` e `src/main/java/it/pkg/ApiStarter.java`, mantendo a entidade em `it/pkg/...`.
- [X] T034 [P] [US1] Atualizar `src/test/resources/projects/binding-tests-default-only/verify.groovy`, `src/test/resources/projects/binding-tests-list-only/verify.groovy` e `src/test/resources/projects/binding-tests-map-only/verify.groovy` para `mainPkg=it/pkg/config/properties`, `testPkg=src/test/java/it/pkg/config/properties` e `src/main/java/it/pkg/ApiStarter.java`.
- [X] T035 [P] [US1] Atualizar `src/test/resources/projects/external-binding-default-only/verify.groovy`, `src/test/resources/projects/external-binding-list-only/verify.groovy`, `src/test/resources/projects/external-binding-map-only/verify.groovy`, `src/test/resources/projects/external-binding-mutable-only/verify.groovy` e `src/test/resources/projects/external-binding-validated-only/verify.groovy` para `mainPkg=it/pkg/config/properties`.
- [X] T036 [P] [US1] Atualizar `src/test/resources/projects/custom-attributes/verify.groovy`: trocar o FQN para `it.pkg.config.properties.credentials.AdminCredentials`, o caminho para `src/main/java/it/pkg/config/properties/credentials/AdminCredentials.java` e o `package` do arquivo referenciado para `it.pkg.config.properties.credentials`.

### Documentação pública

- [X] T037 [US1] Atualizar `README.md` nos quatro pontos de `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/contracts/public-docs.md`: C2 como topologia inicial e C1 (topologia em que cada parte é uma biblioteca separada) como extração futura; pacote base como prefixo do núcleo e da funcionalidade; subseção núcleo/funcionalidade e efeito de `enable_jwt_authentication`; local único do contrato e efeito de `enable_folder_src_test_java`.

### Aceite da Fase 1

- [X] T038 [US1] Executar `mvn -B clean test` (arquivo `pom.xml`) e exigir as 46 suítes verdes.
- [X] T039 [US1] Executar `mvn -B clean install "-Darchetype.test.skip=true"` (arquivo `pom.xml`) e exigir a instalação limpa do artefato.
- [X] T040 [US1] Executar `mvn -B clean integration-test` (arquivo `pom.xml`) e exigir as 26 fixtures verdes.
- [X] T041 [US1] Executar `mvn -B test "-Deda.verify.installed.jar=true"` (arquivo `pom.xml`) e exigir os 29 arquivos do procedimento no JAR instalado.
- [X] T042 [US1] Procurar `it/pkg/myentity/config/`, `src/test/java/myentity/`, `safe_routes` e `MyEntitySecurityConfig` em `src/test/archetype-post-generate/`, `src/test/resources/projects/` e `README.md`; exigir 0 ocorrências.
- [X] T043 [US1] Conferir a árvore gerada contra `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/contracts/generated-tree.md` nos cenários A (autenticação ligada), B (autenticação desligada), C (testes espelhados) e D (binding), conforme `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/quickstart.md`.

**Checkpoint**: a Fase 1 está funcional e testável isoladamente; as Fases 2 e 3 continuam apenas especificadas.

---

## Phase 4: User Story 2 - Fase 2 — Archetype partial para novas features (Priority: P2)

> **ROTEIRO — NÃO EXECUTAR NESTE CICLO.** Esta fase fica registrada para um ciclo futuro. Somente a Phase 3 é executada agora.

**Goal**: criar o caminho parcial que acrescenta uma funcionalidade a uma aplicação C2 existente, sem recriar a aplicação, sem duplicar a infraestrutura compartilhada e sem gerar autenticação nova.

**Independent Test**: gerar o shell com 1 funcionalidade, acrescentar 1 segunda funcionalidade pelo caminho parcial e conferir 1 pacote novo, 0 aplicações novas, 0 descritores de build novos, 0 duplicações de núcleo, 0 autenticações novas e as duas rotas respondendo.

**Tests**: atualização das verificações existentes; nenhum teste novo.

- [ ] T044 [US2] Definir o caminho parcial do archetype conforme `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md` §Fase 2, registrando os metadados em `src/main/resources/META-INF/maven/` (nome do novo fileset a definir no ciclo da Fase 2).
- [ ] T045 [US2] Reutilizar os templates da funcionalidade em `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/` no caminho parcial, sem escrever `pom.xml`, `ApiStarter.java`, `config/` ou autenticação.
- [ ] T046 [US2] Adicionar verificações em `src/test/archetype-post-generate/` (arquivo a definir) que provem 1 pacote novo, 0 aplicações, 0 `pom.xml`, 0 duplicações de núcleo e 0 autenticações novas.
- [ ] T047 [US2] Atualizar `README.md` e as suítes de `src/test/archetype-post-generate/` para o caminho parcial.

**Checkpoint futuro**: não aplicável neste ciclo.

---

## Phase 5: User Story 3 - Fase 3 — Fonte única dos templates (Priority: P3)

> **ROTEIRO — NÃO EXECUTAR NESTE CICLO.** Esta fase fica registrada para um ciclo futuro. Depende da Fase 2.

**Goal**: unificar a origem dos modelos para que o caminho completo e o parcial não mantenham cópias divergentes.

**Independent Test**: alterar um modelo na única origem, gerar pelos dois caminhos e conferir o mesmo efeito nos dois, sem cópia manual e sem divergência.

**Tests**: atualização das verificações existentes; nenhum teste novo.

- [ ] T048 [US3] Definir a origem única dos templates conforme `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md` §Fase 3, tocando `src/main/resources/archetype-resources/` e `src/main/resources/META-INF/maven/`.
- [ ] T049 [US3] Fazer o caminho completo e o parcial consumirem a mesma origem, sem cópia divergente em `src/main/resources/archetype-resources/`.
- [ ] T050 [US3] Adicionar a guarda de divergência em `src/test/archetype-post-generate/` (arquivo a definir) que compara as saídas dos dois caminhos.
- [ ] T051 [US3] Atualizar `README.md` e as suítes de `src/test/archetype-post-generate/` para a origem única.

**Checkpoint futuro**: não aplicável neste ciclo.

---

## Phase 6: Polish & Cross-Cutting Concerns

**Purpose**: fechamento da Fase 1; não antecipa as Fases 2 e 3.

- [X] T052 [P] Auditar as invariantes I1–I20 de `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/data-model.md`: 1 aplicação, 1 `pom.xml`, 1 `ApiStarter.java`, 4 + 3 peças de autenticação, 0 pasta `config/` na funcionalidade, 1 local de contrato, 35 opções, 18 filesets, 122 templates, 29 arquivos de procedimento, 46 suítes e 26 fixtures, usando `src/main/resources/archetype-resources/`, `src/main/resources/META-INF/maven/`, `src/test/archetype-post-generate/` e `src/test/resources/projects/`.
- [X] T053 [P] Executar o roteiro de `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/quickstart.md` nos cenários A–F e registrar o resultado.
- [X] T054 Confirmar em `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/tasks.md` que as Phases 4 e 5 permanecem roteiro, que nenhuma entrega das Fases 2 e 3 foi implementada e que nenhuma fase foi declarada MVP.

**Checkpoint**: Fase 1 fechada; Fases 2 e 3 preservadas para ciclos futuros.

### Registro de validação da Fase 1 (Phase 3)

Executado em 2026-12-03, branch `018-c2-modular-monolith-domain-part1-shell-first-feature`.

| Cenário / comando | Evidência | Resultado |
|---|---|---|
| A — autenticação ligada (`full`) | 1 `pom.xml`, 1 `ApiStarter.java` no pacote base, 4 peças genéricas em `config/authentication`, 3 vinculadas em `myentity/`, 0 pasta `myentity/config/`, 2 chaves e 2 propriedades `jwt.*` | ✅ |
| B — autenticação desligada (`basic`) | 0 peça genérica, 0 peça vinculada, 0 chave, 0 pasta `security/`; `ApiStarter`, entidade e CRUD presentes | ✅ |
| C — testes espelhados e contrato único (`full`, `entity-contract`) | pacotes `it.pkg.config.properties...` no caminho físico; `src/test/java/it/pkg/contractentity/contract` com 27 arquivos e 1 única pasta `contract` | ✅ |
| D — binding e propriedades (8 fixtures) | caminhos `src/main/java/it/pkg/config/properties` e `src/test/java/it/pkg/config/properties`; 0 pasta `myentity/config/` | ✅ |
| E — matriz | `mvn -B clean test` — 46/46 suítes; `mvn -B clean integration-test` — 26/26 fixtures | ✅ |
| F — JAR instalado | `mvn -B test "-Deda.verify.installed.jar=true"` — 29 arquivos do procedimento no JAR | ✅ |
| Instalação limpa | `mvn -B clean install "-Darchetype.test.skip=true"` | ✅ |
| Varredura estática | `it/pkg/myentity/config/`, `src/test/java/myentity/`, `safe_routes`, `MyEntitySecurityConfig` — 0 ocorrências | ✅ |
| Contagens | 35 opções, 18 filesets, 122 templates, 29 arquivos de procedimento, 46 suítes, 26 fixtures | ✅ |

---

## Dependências & Ordem de Execução

### Dependências entre fases

- **Phase 1 Setup**: sem dependência; pode começar imediatamente.
- **Phase 2 Foundational**: depende da Phase 1; bloqueia a Phase 3.
- **Phase 3 (Fase 1 / US1)**: depende da Phase 2; é a única fase executada neste ciclo.
- **Phase 4 (Fase 2 / US2)**: depende da Phase 2 + Fase 1; roteiro para ciclo futuro.
- **Phase 5 (Fase 3 / US3)**: depende da Phase 2 + Fase 1 + Fase 2; roteiro para ciclo futuro.
- **Phase 6 Polish**: depende da Phase 3; não substitui as fases futuras.

### Dependências entre user stories

- **US1 (P1 / Fase 1)**: começa depois da Phase 2. Não depende de US2 nem de US3.
- **US2 (P2 / Fase 2)**: depende de US1. Não executar neste ciclo.
- **US3 (P3 / Fase 3)**: depende de US1 e US2. Não executar neste ciclo.

### Dentro da Fase 1 (Phase 3)

1. Movimentar os templates (T012–T018).
2. Ajustar os testes de configuração e confirmar o contrato (T019–T022).
3. Atualizar as suítes (T023–T030).
4. Atualizar as fixtures (T031–T036).
5. Atualizar o README (T037).
6. Rodar os quatro comandos de aceite (T038–T041).
7. Fazer a varredura estática e conferir a árvore (T042–T043).

### Oportunidades de paralelismo

- Na Phase 1, T001 e T002 podem rodar em paralelo.
- Na Phase 2, T003, T004, T005 e T006 podem rodar em paralelo; T007 e T008 depois de T003/T004; T009 depois de T003/T005; T010 e T011 depois de T004.
- Na Phase 3, as movimentações T012–T017 podem rodar em paralelo porque tocam arquivos diferentes; T018 fecha a pasta.
- As suítes T023–T030 podem ser escritas em paralelo depois das movimentações.
- As fixtures T031–T036 podem ser escritas em paralelo depois das movimentações.
- T038–T041 são sequenciais por causa da ordem de aceite.

---

## Parallel Example: User Story 1

```bash
# Movimentações independentes (arquivos diferentes):
Task: "T012 Mover ApiStarter.java"
Task: "T013 Mover config/properties"
Task: "T014 Mover safe_routes para routes"
Task: "T015 Mover AuthenticationController e AuthenticationService"
Task: "T016 Mover JwtService e SecurityConfig"
Task: "T017 Mover as 3 peças vinculadas à entidade"

# Atualizações independentes de suítes:
Task: "T023 BodyVariablesTest.groovy"
Task: "T024 SnippetAuthenticationTest.groovy"
Task: "T025 SnippetBindingExternalPropertiesTest.groovy"
Task: "T026 SnippetBindingExternalPropertiesTestTest.groovy"
Task: "T027 SnippetAbsentPropertyTest.groovy"
Task: "T028 SnippetContractSchemaTestTest.groovy"
Task: "T029 PostProcessorPipelineTest.groovy"
Task: "T030 ReadmeConsistencyTest.groovy"
```

---

## Implementation Strategy

### Escopo deste ciclo

- Executar Phase 1, Phase 2, Phase 3 e Phase 6.
- Não executar Phase 4 (Fase 2) nem Phase 5 (Fase 3).
- Nenhuma fase é MVP; a Fase 1 entrega valor próprio e não é descartável.

### Critérios de teste independentes

- **Fase 1 (US1)**: gerar com autenticação ligada e desligada; conferir 1 aplicação, 1 `pom.xml`, 1 `ApiStarter.java`, 4 + 3 peças de autenticação, 0 pasta `config/` na funcionalidade, testes de configuração no núcleo, contrato em 1 local, rotas e README; rodar as 46 suítes e as 26 fixtures.
- **Fase 2 (US2)**: gerar o shell com 1 funcionalidade e acrescentar 1 segunda; conferir 1 pacote novo, 0 aplicações, 0 `pom.xml`, 0 duplicações de núcleo, 0 autenticações novas e as duas rotas.
- **Fase 3 (US3)**: alterar 1 modelo na origem única e conferir o mesmo efeito nos dois caminhos, com 0 cópias divergentes.

### Entrega incremental

1. Fechar Setup + Foundational.
2. Entregar a Fase 1 (Phase 3) com o shell C2 e a primeira funcionalidade.
3. Validar com os quatro comandos e com o quickstart.
4. Registrar as Fases 2 e 3 como roteiro, sem implementá-las.

---

## Notes

- `[P]` = tarefas com arquivos diferentes e sem dependência de tarefa incompleta.
- `[USn]` mapeia a tarefa para a user story correspondente.
- Não criar testes novos; atualizar as suítes e fixtures existentes.
- Não usar `tasks.md` anterior como base.
- Não declarar MVP.
- Os caminhos de template usam os tokens do archetype (`${package}`, `${entity_package_name}`, `__entity_name__`).
- A Fase 1 não deve antecipar o caminho parcial nem a origem única dos templates.

---

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica. | Termos usados; Phase 4 |
| Template | Modelo de texto usado para gerar arquivos; exemplo: o modelo de um arquivo de configuração. | Termos usados; Phase 3 |
| Fileset | Conjunto de arquivos que o gerador copia junto; exemplo: o grupo de arquivos de configuração. | Termos usados; Phase 2 |
| Pós-processador | Programa que ajusta o projeto depois da geração; exemplo: o programa que apaga pastas quando uma opção está desligada. | Termos usados; Phase 2 |
| Suíte | Conjunto de verificações automáticas que interrompem a construção quando uma regra é violada; exemplo: um conjunto de checagens que roda no build. | Termos usados; Phase 3 |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: um cenário com autenticação ligada e testes desligados. | Termos usados; Phase 3 |
| Contrato | Descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade. | Termos usados; Phase 3 |
| Entidade | Conceito do negócio que vira cadastro; exemplo: médico. | Termos usados; Phase 3 |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica; exemplo: o pacote de médicos. | Termos usados; Phase 3 |
| Núcleo compartilhado | Parte da aplicação usada por todas as funcionalidades; exemplo: configuração e segurança. | Termos usados; Phase 3 |
| Funcionalidade | Parte do produto que entrega um comportamento de negócio; exemplo: cadastro de médico. | Termos usados; Phase 3 |
| CRUD | Create, Read, Update, Delete: criar, ler, atualizar e apagar registros; exemplo: cadastrar, listar, editar e apagar médicos. | Termos usados; Phase 3 |
| JWT | JSON Web Token: credencial assinada usada para autenticar chamadas; exemplo: a credencial que o cliente envia em cada chamada. | Termos usados; Phase 2 |
| README | Arquivo de apresentação e documentação do projeto. | Termos usados; Phase 3 |
| MVP | Minimum Viable Product: menor versão que entrega valor; exemplo: uma primeira entrega reduzida ao essencial. | Termos usados; Implementation Strategy |
| Autenticação | Processo de provar quem é o usuário; exemplo: entrar com usuário e senha. | Termos usados; Phase 2 |
| Rota | Endereço que a aplicação expõe para receber chamadas; exemplo: `/api/medicos`. | Termos usados; Phase 3 |
| Descritor de build | Arquivo que declara como o projeto é compilado e empacotado; exemplo: o `pom.xml`. | Termos usados; Phase 3 |
| Build | Processo de compilar, testar e empacotar o projeto; exemplo: o build gera o arquivo executável. | Termos usados; Phase 1 |
| Maven | Ferramenta de build e gestão de dependências; exemplo: o `mvn` usado nos comandos. | Termos usados; Phase 1 |
| Monolito modular | Uma aplicação única, organizada em partes internas bem separadas; exemplo: um app com médicos e enfermeiros. | Termos usados; Phase 3 |
| Topologia | Forma de organizar as partes de um sistema; exemplo: C1 ou C2. | Termos usados; Phase 3 |
| C2 | Topologia de monolito modular em que cada parte é um pacote dentro da mesma aplicação. | Phase 3; Phase 4 |
| C1 | Topologia em que cada parte é uma biblioteca separada. | Phase 3 |
| Fase | Etapa do trabalho com entrega própria. | Mapa de fases |
| User story | História de usuário: descrição curta de uma necessidade. | Mapa de fases |
| Prioridade | Ordem de importância; P1 é a mais alta. | Mapa de fases |

---

## Phase 7: Convergence

- [X] T055 Atualizar `src/test/resources/projects/custom-attributes/sample-contract-for-archetype-test.json` para declarar o atributo `credenciais` com o tipo `it.pkg.config.properties.credentials.AdminCredentials`, removendo a referência ao caminho antigo `it.pkg.contractentity.config.properties.credentials`, per FR-014/SC-012 (partial)
