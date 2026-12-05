# Tasks: Archetype Parcial Standalone para Acrescentar Funcionalidades a Aplicações C2

**Feature**: `020-c2-modular-monolith-domain-part2-partial-feature-archetype`
**Input**: `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md`, `spec.md`, `research.md`, `data-model.md`, `contracts/` e `quickstart.md`
**Prerequisites**: `plan.md` (obrigatório), `spec.md` (obrigatório), `research.md`, `data-model.md`, `contracts/`, `quickstart.md` e `.specify/memory/constitution.md`
**Status do artefato**: CRIAÇÃO — `tasks.md` criado do zero.
**Tests**: as Fases 1–8 e 10 não pedem testes novos; a Fase 9 atualiza suítes e fixtures existentes; a Fase 11 cria as suítes e a fixture do parcial; a Fase 12 cria o teste ponta a ponta e a integração contínua.

**Organização**: as tarefas são agrupadas por fase da feature (user story). O mapa abaixo é o contrato de fases e não deve ser renumerado, agrupado ou subdividido.

## Termos usados

- **Archetype**: molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica.
- **Parcial**: gerador que acrescenta apenas uma parte a um projeto existente; exemplo: gerar só o pacote de uma nova funcionalidade.
- **Shell**: casca: estrutura inicial comum da aplicação, antes de receber novas funcionalidades; exemplo: a geração que cria o app com a primeira funcionalidade.
- **C2**: monolito modular em que cada parte é um pacote dentro de uma única aplicação; exemplo: um app com clientes e produtos no mesmo programa.
- **Funcionalidade**: parte do produto que entrega um comportamento de negócio; exemplo: cadastro de produtos.
- **Pacote**: agrupamento nomeado de código com uma fronteira lógica; exemplo: o pacote de clientes.
- **Pacote base**: prefixo dos pacotes da aplicação; exemplo: `it.e2e`.
- **POM**: Project Object Model: arquivo de configuração do Maven; exemplo: o `pom.xml`.
- **GAV**: grupo, artefato e versão que identificam um artefato Maven; exemplo: `com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT`.
- **Descritor**: arquivo que declara as opções e os conjuntos de arquivos do gerador; exemplo: `archetype-metadata.xml`.
- **Opção**: escolha passada ao gerador para ligar ou desligar uma capacidade; exemplo: `enable_lombok_support`.
- **Fileset**: conjunto de arquivos que o gerador copia junto; exemplo: o grupo dos testes de contrato.
- **Modelo**: arquivo usado como molde; exemplo: o modelo que vira o controlador.
- **Pós-processador**: programa que ajusta o projeto depois da geração; exemplo: o programa que grava o contrato.
- **Compositor**: programa que junta os fragmentos do pós-processador na ordem correta; exemplo: `PartialFeatureArchetypePostGenerateComposer.groovy`.
- **Guarda**: verificação automática que impede um estado indesejado; exemplo: falhar quando o pacote informado não é o da aplicação.
- **Sentinela**: nome inexistente usado só para forçar o modo raiz; exemplo: `__eda_partial_sentinel__`.
- **Contrato**: descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade.
- **Derivação**: cálculo de um valor a partir de outro; exemplo: montar o caminho do contrato a partir do pacote base.
- **Merge**: junção de arquivos; exemplo: o plugin junta o POM mínimo ao POM da aplicação.
- **Suíte**: conjunto de verificações automáticas que interrompem a construção quando uma regra é violada; exemplo: a suíte que compara o catálogo do parcial com o do shell.
- **Fixture**: cenário de teste fixo com uma combinação de opções; exemplo: o cenário `partial-feature`.
- **Runner**: programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`.
- **CI**: Continuous Integration: execução automática do build e dos testes a cada mudança; exemplo: o fluxo do GitHub Actions.
- **MVP**: Minimum Viable Product: menor versão que entrega valor; exemplo: a Fase 1 desta feature.

## Mapa de fases

```text
PHASE-MAP v1
MODE: PHASED
```

| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Geração parcial mínima ponta a ponta | US1 | P1 | Phase 3 | — | Não informado |
| Fase 2 | Interface de 9 opções reutilizadas e defaults espelhados | US2 | P2 | Phase 4 | Fase 1 | Não informado |
| Fase 3 | POM mínimo estático e fronteira do merge | US3 | P3 | Phase 5 | Fase 2 | Não informado |
| Fase 4 | Modelos completos da funcionalidade | US4 | P4 | Phase 6 | Fase 3 | Não informado |
| Fase 5 | Contrato por funcionalidade | US5 | P5 | Phase 7 | Fase 4 | Não informado |
| Fase 6 | Derivação única do caminho do contrato | US6 | P6 | Phase 8 | Fase 5 | Não informado |
| Fase 7 | Pós-processador próprio do parcial | US7 | P7 | Phase 9 | Fase 6 | Não informado |
| Fase 8 | Guarda de pacote e limpeza segura | US8 | P8 | Phase 10 | Fase 7 | Não informado |
| Fase 9 | Migração do shell para o contrato por funcionalidade | US9 | P9 | Phase 11 | Fase 8 | Atualizar suítes e fixtures existentes |
| Fase 10 | Validação de entrada e acionamento seguro | US10 | P10 | Phase 12 | Fase 9 | Não informado |
| Fase 11 | Suítes do parcial e fixture própria | US11 | P11 | Phase 13 | Fase 10 | Criar suítes e fixture do parcial |
| Fase 12 | Teste ponta a ponta, integração contínua e documentação corrente | US12 | P12 | Phase 14 | Fase 11 | Teste ponta a ponta e integração contínua |

**FASEAMENTO: DETECTADO (12 fases, via títulos das seções de fase)**

**Pré-requisitos**:
- Phase 1: Setup (preparação compartilhada).
- Phase 2: Foundational (base obrigatória).
- Fase final: Polish (acabamento e verificação final).

**Dependências**:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Phase 3 (Fase 1): depende de Foundational.
- Phase 4 (Fase 2): depende de Foundational + Fase 1.
- Phase 5 (Fase 3): depende de Foundational + Fase 2.
- Phase 6 (Fase 4): depende de Foundational + Fase 3.
- Phase 7 (Fase 5): depende de Foundational + Fase 4.
- Phase 8 (Fase 6): depende de Foundational + Fase 5.
- Phase 9 (Fase 7): depende de Foundational + Fase 6.
- Phase 10 (Fase 8): depende de Foundational + Fase 7.
- Phase 11 (Fase 9): depende de Foundational + Fase 8.
- Phase 12 (Fase 10): depende de Foundational + Fase 9.
- Phase 13 (Fase 11): depende de Foundational + Fase 10.
- Phase 14 (Fase 12): depende de Foundational + Fase 11.
- Polish: depende de todas as fases de feature.

**Testes**:
- Use a coluna Testes como fonte.
- Fases 1–8 e 10: nenhuma tarefa de teste novo.
- Fase 9: atualizar as suítes e fixtures existentes que fixam o caminho antigo do contrato.
- Fase 11: criar as 5 suítes, o helper e a fixture do parcial.
- Fase 12: criar o teste ponta a ponta e a ordem do CI.
- Não há pedido de TDD (Test-Driven Development: escrever o teste antes do código) neste ciclo.

**Escopo deste ciclo**: todas as 12 fases da Fase 2 do roadmap. A Fase 3 (fonte única dos modelos) e a Fase 4 (oráculo de paridade) do roadmap ficam fora. Nenhuma fase é MVP além da Fase 1 desta especificação.

### Como executar por fase da feature

Caminho canônico: `/speckit-gen-implement` (pergunta por fase). Os prompts abaixo são a alternativa manual de uma fase.

- Fase 1:
  `/speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Geração parcial mínima ponta a ponta. Não execute as demais.`

- Fase 2:
  `/speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Interface de 9 opções reutilizadas e defaults espelhados. Requer Fase 1. Não execute as demais.`

- Fase 3:
  `/speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — POM mínimo estático e fronteira do merge. Requer Fase 2. Não execute as demais.`

- Fase 4:
  `/speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Modelos completos da funcionalidade. Requer Fase 3. Não execute as demais.`

- Fase 5:
  `/speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Contrato por funcionalidade. Requer Fase 4. Não execute as demais.`

- Fase 6:
  `/speckit.implement Implemente somente a Phase 8: User Story 6 - Fase 6 — Derivação única do caminho do contrato. Requer Fase 5. Não execute as demais.`

- Fase 7:
  `/speckit.implement Implemente somente a Phase 9: User Story 7 - Fase 7 — Pós-processador próprio do parcial. Requer Fase 6. Não execute as demais.`

- Fase 8:
  `/speckit.implement Implemente somente a Phase 10: User Story 8 - Fase 8 — Guarda de pacote e limpeza segura. Requer Fase 7. Não execute as demais.`

- Fase 9:
  `/speckit.implement Implemente somente a Phase 11: User Story 9 - Fase 9 — Migração do shell para o contrato por funcionalidade. Requer Fase 8. Não execute as demais.`

- Fase 10:
  `/speckit.implement Implemente somente a Phase 12: User Story 10 - Fase 10 — Validação de entrada e acionamento seguro. Requer Fase 9. Não execute as demais.`

- Fase 11:
  `/speckit.implement Implemente somente a Phase 13: User Story 11 - Fase 11 — Suítes do parcial e fixture própria. Requer Fase 10. Não execute as demais.`

- Fase 12:
  `/speckit.implement Implemente somente a Phase 14: User Story 12 - Fase 12 — Teste ponta a ponta, integração contínua e documentação corrente. Requer Fase 11. Não execute as demais.`

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".
- O comando de implementação detectado é `/speckit.implement`.

## Format: `[ID] [P?] [Story] Descrição`

- **[P]**: pode rodar em paralelo (arquivos diferentes e sem dependência de tarefa incompleta).
- **[Story]**: user story da tarefa (`[US1]` a `[US12]`); não aparece em Setup, Foundational e Polish.
- Toda tarefa tem um checkbox, um ID `Txxx` e um caminho de arquivo exato.

## Path Conventions

- Módulo raiz (shell): `src/main/resources/`, `src/test/archetype-post-generate/`, `src/test/resources/` e `src/test/groovy/`.
- Módulo parcial: `feature-archetype/`, com `pom.xml` próprio e sem `<parent>`.
- Documentos da feature: `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/`.
- Aplicação de demonstração: `target/it-partial/app-clientes`, criada a partir do `quickstart.md`.
- Tokens de modelo do archetype: `__entity_name__`, `__entity_package_name__` e `${package}`.
- Nos textos de regra, `<pacote base>`, `<entity_package_name>` e `<entity>` são valores calculados em tempo de geração (o `package` informado e o `entity_package_name`), não texto literal a copiar.

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: criar o esqueleto do módulo parcial, sem implementar nenhuma fase da feature.

- [X] T001 Criar a árvore de diretórios do módulo em `feature-archetype/src/main/groovy/`, `feature-archetype/src/main/resources/META-INF/maven/archetype_metadata_required_properties/`, `feature-archetype/src/main/resources/META-INF/maven/archetype_metadata_filesets/`, `feature-archetype/src/main/resources/META-INF/archetype_post_generate_body/`, `feature-archetype/src/main/resources/META-INF/archetype_post_generate_variables/`, `feature-archetype/src/main/resources/META-INF/archetype_post_generate_generators/`, `feature-archetype/src/main/resources/META-INF/archetype_post_generate_snippets/`, `feature-archetype/src/main/resources/archetype-resources/src/main/java/__entity_package_name__/` e `feature-archetype/src/main/resources/archetype-resources/src/test/java/__entity_package_name__/contract/`.
- [X] T002 Criar `feature-archetype/pom.xml` com GAV `com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT`, `packaging=maven-archetype`, sem `<parent>`, com a extensão `archetype-packaging:3.4.1`, `maven-archetype-plugin:3.4.1` em `pluginManagement`, `xml-maven-plugin:1.2.1` e `groovy-maven-plugin:2.1.1` com Groovy 4.0.28; não declarar dependência de produção nem de teste, conforme `data-model.md` §1 `PartialArtifact`.
- [X] T003 Confirmar que `pom.xml` raiz continua com um único módulo e não lista `feature-archetype`; executar `mvn -B -f feature-archetype/pom.xml validate` e exigir sucesso.

**Checkpoint**: o módulo existe, tem build próprio e não interfere no build raiz.

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: preparar a transformação do descritor que todas as fases usam. Nada da Phase 3 começa antes desta fase.

**⚠️ CRITICAL**: nenhuma tarefa da Phase 3 começa antes de T004–T007.

- [X] T004 [P] Copiar `src/main/resources/META-INF/maven/archetype-metadata-identity.xsl` para `feature-archetype/src/main/resources/META-INF/maven/archetype-metadata-identity.xsl`, mantendo a transformação de identidade que achata as entidades XML.
- [X] T005 [P] Configurar `xml-maven-plugin:1.2.1` em `feature-archetype/pom.xml` para rodar em `generate-resources` com `forceCreation=true`, transformar `archetype-metadata.xml` em `target/classes/META-INF/maven/archetype-metadata.xml` e excluir `META-INF/maven/archetype-metadata.xml` da cópia de recursos.
- [X] T006 [P] Criar `feature-archetype/src/main/resources/META-INF/maven/archetype-metadata.xml` com a estrutura `<archetype partial="true">` e as seções `<requiredProperties>` e `<fileSets>` vazias, apenas para validar a transformação.
- [X] T007 Executar `mvn -B -f feature-archetype/pom.xml generate-resources` e exigir `feature-archetype/target/classes/META-INF/maven/archetype-metadata.xml` sem `DOCTYPE` e sem entidade pendente.

**Checkpoint**: o descritor achatado é gerado corretamente; as fases de user story podem começar.

---

## Phase 3: User Story 1 - Fase 1 — Geração parcial mínima ponta a ponta (Priority: P1) 🎯 MVP

**Goal**: provar o mecanismo com uma geração parcial real, acrescentando uma funcionalidade simples a uma aplicação C2 existente.

**Independent Test**: instalar o shell e o parcial, gerar o shell com 1 funcionalidade, acrescentar 1 segunda funcionalidade simples pelo comando direto e conferir 1 pacote novo, 0 aplicações, 0 `pom.xml`, 0 entradas, 0 autenticações e a compilação da aplicação.

**Tests**: não informado; nenhuma tarefa de teste novo nesta fase.

- [X] T008 [US1] Criar os 2 fragmentos de identidade `feature-archetype/src/main/resources/META-INF/maven/archetype_metadata_required_properties/property-13-entity_name.xml` (default `MyEntity`, regex `^[A-Z][a-zA-Z0-9_]+$`) e `property-14-entity_package_name.xml` (default `myentity`, mesma regex do shell nesta fase).
- [X] T009 [US1] Criar os 2 fragmentos de fileset `feature-archetype/src/main/resources/META-INF/maven/archetype_metadata_filesets/fileset-19-partial-src-main-java.xml` (diretório `src/main/java`, inclusão `**/*.java`, `packaged=true`, `filtered=true`, `encoding=UTF-8`) e `fileset-20-partial-src-test-java.xml` (diretório `src/test/java`, inclusão `__entity_package_name__/contract/**/*.java`, mesmas flags), conforme `data-model.md` §4 `FileSet`.
- [X] T010 [US1] Atualizar `feature-archetype/src/main/resources/META-INF/maven/archetype-metadata.xml` para referenciar as 2 opções de identidade e os 2 filesets, mantendo `partial="true"`, conforme `data-model.md` §2 `PartialDescriptor`.
- [X] T011 [US1] Criar `feature-archetype/src/main/resources/archetype-resources/pom.xml` com exatamente `modelVersion`, `groupId`, `artifactId`, `version` e `packaging`; não incluir dependências, build, perfis ou relatórios.
- [X] T012 [P] [US1] Criar o modelo mínimo `feature-archetype/src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__.java` com `id` e um campo simples, sem autenticação e sem pasta de configuração.
- [X] T013 [P] [US1] Criar o modelo mínimo `feature-archetype/src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__Controller.java` com `POST` e `GET`, usando a rota `/api/` + `__entity_name__` em minúsculas + `s`.
- [X] T014 [P] [US1] Criar o modelo mínimo `feature-archetype/src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__Repository.java`.
- [X] T015 [P] [US1] Criar o modelo mínimo `feature-archetype/src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__Service.java`.
- [X] T016 [US1] Criar os fragmentos `feature-archetype/src/main/resources/META-INF/archetype_post_generate_body/body-01-imports.groovy`, `body-02-header.groovy`, `body-03-logging-variables.groovy` e `body-04-global-variables.groovy`, com os imports, o cabeçalho, as variáveis de log e `project_package`/`entity_folder`.
- [X] T017 [US1] Criar os fragmentos `feature-archetype/src/main/resources/META-INF/archetype_post_generate_body/body-05-path-root-variables.groovy`, `body-06-path-src-main-variables.groovy`, `body-07-path-src-test-variables.groovy`, `body-11-footer.groovy`, `body-12-file-functions.groovy`, `body-13-folder-functions.groovy` e `body-14-java-source-functions.groovy`, com a regra de raiz e os caminhos de `src/main/java`, `src/test/java` e `src/test/resources`.
- [X] T018 [US1] Criar `feature-archetype/src/main/groovy/PartialFeatureArchetypePostGenerateComposer.groovy` com a ordem `body-01` a `body-07`, `VARIABLES`, `GENERATORS`, `SNIPPETS`, `body-11` a `body-14`; nesta fase, aceitar grupos vazios de variáveis, geradores e snippets.
- [X] T019 [US1] Executar a instalação limpa `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B -f feature-archetype/pom.xml clean install`; gerar o shell com Cliente e acrescentar Produto pelo comando da seção 3 de `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/contracts/invocation-and-guard.md`, usando `target/it-partial/app-clientes`; exigir 1 pacote novo, 0 `pom.xml`, 0 entradas, 0 autenticações, 0 pasta `config` no pacote novo e `mvn -B -f target/it-partial/app-clientes/pom.xml clean compile` verde; repetir a geração do shell com `-Djava_version=17` em `target/it-partial/app-clientes-17` e com `-Djava_version=21` em `target/it-partial/app-clientes-21`, exigindo `mvn -B -f target/it-partial/app-clientes-17/pom.xml clean compile` e `mvn -B -f target/it-partial/app-clientes-21/pom.xml clean compile` verdes, conforme `quickstart.md` cenário 1 e `data-model.md` §7 `FeaturePackage`.

**Checkpoint**: a Fase 1 está funcional e testável isoladamente; é o MVP desta especificação.

---

## Phase 4: User Story 2 - Fase 2 — Interface de 9 opções reutilizadas e defaults espelhados (Priority: P2)

**Goal**: declarar no parcial exatamente as 9 opções existentes, sem criar opção nova e sem alterar o shell.

**Independent Test**: comparar o catálogo do parcial com o do shell e verificar nomes, tipos, defaults e ausência de opções novas; confirmar 35 opções e 18 conjuntos no shell.

**Tests**: não informado; nenhuma tarefa de teste novo nesta fase.

- [X] T020 [P] [US2] Copiar do shell para `feature-archetype/src/main/resources/META-INF/maven/archetype_metadata_required_properties/` os 7 fragmentos restantes: `property-15-enable_custom_entity_attributes.xml`, `property-16-custom_entity_attributes_list.xml`, `property-17-custom_entity_attribute_imports.xml`, `property-18-contract_enum_definitions.xml`, `property-19-contract_nested_type_definitions.xml`, `property-20-entity_contract_file_path.xml` e `property-32-enable_lombok_support.xml`, mantendo nomes, tipos, defaults e regex do shell.
- [X] T021 [US2] Ajustar `feature-archetype/src/main/resources/META-INF/maven/archetype_metadata_required_properties/property-14-entity_package_name.xml` para default `myentity` e regex `^[a-z][a-z0-9_]*$`, a única diferença planejada em relação ao shell, conforme `data-model.md` §3 `ReusedOption.entity_package_name` e FR-027.
- [X] T022 [US2] Garantir no `feature-archetype/src/main/resources/META-INF/maven/archetype-metadata.xml` as 9 referências de `<requiredProperty>`: `entity_name`, `entity_package_name`, `enable_custom_entity_attributes`, `custom_entity_attributes_list`, `custom_entity_attribute_imports`, `contract_enum_definitions`, `contract_nested_type_definitions`, `entity_contract_file_path` e `enable_lombok_support`, sem duplicar as 2 já criadas na Phase 3.
- [X] T023 [P] [US2] Criar os 6 bindings `feature-archetype/src/main/resources/META-INF/archetype_post_generate_variables/variables-13-entity_name.groovy`, `variables-14-entity_package_name.groovy`, `variables-17-custom_entity_attribute_imports.groovy`, `variables-18-contract_enum_definitions.groovy`, `variables-19-contract_nested_type_definitions.groovy` e `variables-20-entity_contract_file_path.groovy`, com o mesmo conteúdo do shell.
- [X] T024 [US2] Ler o descritor do parcial e o catálogo do shell; exigir 9 de 9 opções, 2 de 2 filesets, defaults iguais (inclusive `enable_custom_entity_attributes=false`), regex estrita de `entity_package_name`, 0 opções novas e 35 opções/18 filesets no shell, conforme `quickstart.md` cenário 2.

**Checkpoint**: a interface do parcial está declarada e espelha o shell, com uma única diferença planejada.

---

## Phase 5: User Story 3 - Fase 3 — POM mínimo estático e fronteira do merge (Priority: P3)

**Goal**: separar o POM de build do módulo do POM mínimo que o plugin mescla no POM da aplicação, sem trazer o build do módulo.

**Independent Test**: gerar o parcial numa aplicação, comparar o POM antes/depois e construir o módulo isoladamente.

**Tests**: não informado; nenhuma tarefa de teste novo nesta fase.

- [X] T025 [P] [US3] Confirmar que `feature-archetype/pom.xml` não declara dependência de produção nem de teste e que o build do módulo fica só nele, conforme `data-model.md` §1 `PartialArtifact` e `contracts/verification-suites.md` §1.
- [X] T026 [P] [US3] Revisar `feature-archetype/src/main/resources/archetype-resources/pom.xml` e remover qualquer elemento além de `modelVersion`, `groupId`, `artifactId`, `version` e `packaging`, conforme `data-model.md` §1 e `contracts/generated-tree.md` §4.
- [X] T027 [US3] Executar o parcial numa cópia de `target/it-partial/app-clientes`; comparar as seções `properties`, `dependencies`, `build`, `profiles`, `reporting` e `distributionManagement` antes/depois; exigir 1 POM, 0 seções do módulo, GAV da aplicação inalterado e `mvn -B -f feature-archetype/pom.xml clean install` verde, conforme `quickstart.md` cenário 3.

**Checkpoint**: o POM da aplicação permanece íntegro e o módulo compila sozinho.

---

## Phase 6: User Story 4 - Fase 4 — Modelos completos da funcionalidade (Priority: P4)

**Goal**: gerar o pacote da funcionalidade com entidade, CRUD e endpoints, respeitando as opções e sem gerar autenticação.

**Independent Test**: gerar uma funcionalidade rica com e sem Lombok e conferir compilação, rotas e ausência de duplicação.

**Tests**: não informado; nenhuma tarefa de teste novo nesta fase.

- [X] T028 [P] [US4] Copiar o modelo completo `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__.java` para `feature-archetype/src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__.java`, removendo qualquer referência a autenticação e a pasta `config`.
- [X] T029 [P] [US4] Copiar `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__Controller.java` para `feature-archetype/src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__Controller.java`, mantendo as rotas `POST`/`GET` e sem peças de autenticação.
- [X] T030 [P] [US4] Copiar `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__Repository.java` para `feature-archetype/src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__Repository.java`.
- [X] T031 [P] [US4] Copiar `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__Service.java` para `feature-archetype/src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__Service.java`.
- [X] T032 [US4] Criar `feature-archetype/src/main/resources/META-INF/archetype_post_generate_generators/generator-01-contract_enum_definitions.groovy` para emitir enums no pacote calculado por `project_package`/`entity_folder` ou no subpacote `nested`, sem sobrescrever arquivo existente e sem ler `enable_folder_src_test_java`.
- [X] T033 [P] [US4] Criar `feature-archetype/src/main/resources/META-INF/archetype_post_generate_generators/generator-02-contract_nested_type_definitions.groovy` para emitir POJOs aninhados no subpacote `nested` do pacote calculado por `project_package`/`entity_folder`, com getters e setters explícitos, sem Lombok e sem JPA.
- [X] T034 [US4] Gerar uma funcionalidade rica (`Long:id`, `String:nome`, um enum e um tipo aninhado) com `enable_lombok_support=true` e `false`; exigir compilação nos dois casos, getters/setters explícitos com Lombok desligado, 0 pasta `config`, rotas `POST`/`GET` respondendo e cada arquivo `.java` na pasta correspondente ao `package` declarado, conforme `quickstart.md` cenário 4.

**Checkpoint**: o pacote novo tem conteúdo útil e compila com e sem Lombok.

---

## Phase 7: User Story 5 - Fase 5 — Contrato por funcionalidade (Priority: P5)

**Goal**: dar ao contrato um local próprio por funcionalidade, renderizado a partir dos modelos, em vez de um local compartilhado.

**Independent Test**: gerar duas funcionalidades na mesma aplicação e conferir dois contratos distintos, cada um no seu pacote, com o primeiro intacto.

**Tests**: não informado; nenhuma tarefa de teste novo nesta fase.

- [X] T035 [P] [US5] Copiar byte a byte do shell para `feature-archetype/src/main/resources/archetype-resources/src/test/java/__entity_package_name__/contract/` os 9 modelos de contrato idênticos: `ContractAttributes.java`, `ContractKeyDiscardTest.java`, `ContractKeyNormalizationTest.java`, `ContractKeys.java`, `ContractNames.java`, `ContractNavigation.java`, `EntityFields.java`, `MalformedContractTest.java` e `TechnicalIdMappingTest.java`.
- [X] T036 [P] [US5] Criar `feature-archetype/src/main/resources/archetype-resources/src/test/java/__entity_package_name__/contract/ContractJson.java` com `CONTRACT_RESOURCE = "contract.json"`, relativo ao próprio pacote, sem citar `contracts/contract.json`, conforme `data-model.md` §5 `TemplateModel`.
- [X] T037 [P] [US5] Criar `feature-archetype/src/main/resources/META-INF/archetype_post_generate_generators/generator-03-entity_contract_file_path.groovy` para copiar `entity_contract_file_path` para `srcTestResources.resolve(project_package).resolve(entity_folder).resolve("contract").resolve("contract.json")`, sem sobrescrever destino existente e sem depender de `enable_folder_src_test_java`.
- [X] T038 [P] [US5] Criar `feature-archetype/src/main/resources/META-INF/archetype_post_generate_generators/generator-04-contract_schema_tests.groovy` para ler o contrato persistido no pacote da funcionalidade e emitir os testes de esquema em `srcTestJava.resolve(project_package).resolve(entity_folder).resolve("contract")`, sem sobrescrever arquivo existente.
- [X] T039 [P] [US5] Criar `feature-archetype/src/main/resources/META-INF/archetype_post_generate_snippets/snippet-20-contract_schema_test.groovy` para manter o pacote de contrato quando há contrato e removê-lo quando não há, usando o caminho por funcionalidade.
- [X] T040 [US5] Gerar Cliente e depois Produto, cada um com contrato próprio; exigir 10 de 10 arquivos de contrato no pacote novo, 0 arquivos no local antigo, 1 contrato por funcionalidade e o contrato de Cliente byte a byte igual ao anterior, conforme `quickstart.md` cenário 5 e `data-model.md` §8 `FeatureContract`.

**Checkpoint**: o parcial pode ser repetido sem destruir o contrato da funcionalidade anterior.

---

## Phase 8: User Story 6 - Fase 6 — Derivação única do caminho do contrato (Priority: P6)

**Goal**: garantir que persistência do contrato, geração dos testes de esquema e retenção do pacote usem a mesma derivação de caminho.

**Independent Test**: mudar o pacote da entidade e conferir que os três consumidores acompanham o mesmo local.

**Tests**: não informado; nenhuma tarefa de teste novo nesta fase.

- [X] T041 [US6] Adicionar `resolveContractFolder(Path root, String basePackage, String entityFolder)` a `feature-archetype/src/main/resources/META-INF/archetype_post_generate_body/body-14-java-source-functions.groovy`, devolvendo `root/<base com barras>/<entityFolder com barras>/contract`, conforme `data-model.md` §9 `ContractPathDerivation`.
- [X] T042 [P] [US6] Refatorar `feature-archetype/src/main/resources/META-INF/archetype_post_generate_generators/generator-03-entity_contract_file_path.groovy` para gravar via `resolveContractFolder(srcTestResources, ...)`, sem caminho inline.
- [X] T043 [P] [US6] Refatorar `feature-archetype/src/main/resources/META-INF/archetype_post_generate_generators/generator-04-contract_schema_tests.groovy` para ler via `resolveContractFolder(srcTestResources, ...).resolve("contract.json")` e gravar via `resolveContractFolder(srcTestJava, ...)`.
- [X] T044 [P] [US6] Refatorar `feature-archetype/src/main/resources/META-INF/archetype_post_generate_snippets/snippet-20-contract_schema_test.groovy` para verificar o contrato via `srcTestResources` e reter/remover o pacote via `srcTestJava`, sempre pela função única.
- [X] T045 [US6] Remover do módulo parcial qualquer literal `contracts/contract.json`, `srcTestResources.resolve("contracts")` ou montagem manual equivalente; exigir 0 ocorrências em `feature-archetype/src/main/resources/META-INF/`.
- [X] T046 [US6] Demonstrar com `entity_package_name=produto` e `entity_package_name=catalogo`; exigir 1 derivação, 0 caminhos divergentes e os três consumidores acompanhando o mesmo sufixo de pacote, conforme `quickstart.md` cenário 6.

**Checkpoint**: o caminho do contrato tem uma única fonte e não pode divergir entre consumidores.

---

## Phase 9: User Story 7 - Fase 7 — Pós-processador próprio do parcial (Priority: P7)

**Goal**: ajustar a aplicação existente a partir da raiz do diretório de saída, sem depender de opções que o parcial não declara.

**Independent Test**: executar o parcial e conferir que os ajustes ocorrem na raiz da aplicação, sem pasta sentinela e com log controlável.

**Tests**: não informado; nenhuma tarefa de teste novo nesta fase.

- [X] T047 [US7] Consolidar em `feature-archetype/src/main/groovy/PartialFeatureArchetypePostGenerateComposer.groovy` a ordem canônica `body-01` a `body-07`, `VARIABLES`, `GENERATORS`, `SNIPPETS`, `body-11` a `body-14`, validando os marcadores `// <ARQUIVO-GROOVY>` e os imports declarados.
- [X] T048 [US7] Implementar `partialPostGenerateLogEnabled()` em `feature-archetype/src/main/resources/META-INF/archetype_post_generate_body/body-03-logging-variables.groovy`, lendo `System.getProperty("eda.feature.post.generate.log", "false")`, sem criar opção de catálogo.
- [X] T049 [US7] Remover do módulo parcial qualquer leitura de `show_archetype_post_generate_log`; exigir 0 ocorrências em `feature-archetype/src/main/resources/META-INF/`.
- [X] T050 [P] [US7] Garantir em `feature-archetype/src/main/resources/META-INF/archetype_post_generate_body/body-05-path-root-variables.groovy` a regra: usar `outputDirectory` + `/` + `artifactId` se essa pasta tiver `pom.xml`; senão usar `outputDirectory` se ele tiver `pom.xml`; senão usar `outputDirectory` + `/` + `artifactId`; usar essa raiz em todos os caminhos.
- [X] T051 [P] [US7] Fazer o compositor exigir os grupos `VARIABLES`, `GENERATORS` e `SNIPPETS` não vazios e falhar se qualquer fragmento citar opção fora das 9 + `package`, conforme `contracts/post-processor.md` §1 e §8.
- [X] T052 [US7] Registrar no log o caminho resolvido do contrato uma única vez, usando `partialPostGenerateLogEnabled()`.
- [X] T053 [US7] Demonstrar o parcial com `-Deda.feature.post.generate.log=true` e `false`; exigir log ligado/desligado sem erro, nenhuma pasta `__eda_partial_sentinel__` e nenhuma opção não declarada lida, conforme `quickstart.md` cenário 7.

**Checkpoint**: o pós-processador trabalha na raiz certa e o log é próprio do parcial.

---

## Phase 10: User Story 8 - Fase 8 — Guarda de pacote e limpeza segura (Priority: P8)

**Goal**: impedir que uma geração parcial escreva numa aplicação incompatível, seja por pacote base divergente, seja por ausência de pasta de testes.

**Independent Test**: executar o parcial com pacote divergente numa aplicação com arquivos pré-existentes e conferir falha, limpeza e preservação.

**Tests**: não informado; nenhuma tarefa de teste novo nesta fase.

- [X] T054 [US8] Criar `feature-archetype/src/main/resources/META-INF/archetype_post_generate_body/body-08-partial-guard.groovy` para verificar `entity_package_name` (`^[a-z][a-z0-9_]*$`), exatamente 1 `ApiStarter.java`, o `package` do `ApiStarter` igual ao informado e a existência de `src/test/resources`, conforme `data-model.md` §12 `GuardResult`.
- [X] T055 [US8] Registrar `body-08-partial-guard.groovy` no `SECTIONS` de `feature-archetype/src/main/groovy/PartialFeatureArchetypePostGenerateComposer.groovy` entre `body-07` e `VARIABLES`, antes de qualquer gerador.
- [X] T056 [US8] Implementar em `body-08-partial-guard.groovy` a limpeza segura com a lista fechada de 14 caminhos (4 principais + 10 de contrato) e a remoção de diretórios vazios de baixo para cima, parando antes de `src/main/java` e removendo `src/test/java` somente se ficar vazia, conforme `data-model.md` §13 `CleanupSet`.
- [X] T057 [US8] Emitir mensagens claras para entrada ausente, entrada duplicada, pacote divergente, pasta de testes ausente e nome inválido, com a regra, o caminho examinado e a ação esperada, conforme `contracts/invocation-and-guard.md` §6.
- [X] T058 [US8] Garantir que a guarda roda depois da cópia e antes dos geradores, não apaga arquivo pré-existente e não remove `src/main/java` nem `src/test/java` com conteúdo.
- [X] T059 [US8] Demonstrar com `package=br.com.outro` e com uma cópia sem `src/test/resources`; exigir falha clara, 14 arquivos recém-gerados removidos, diretórios vazios removidos, arquivos pré-existentes intactos e `diff -r` sem diferença, conforme `quickstart.md` cenário 8.

**Checkpoint**: uma geração inválida não deixa resíduo nem apaga trabalho alheio.

---

## Phase 11: User Story 9 - Fase 9 — Migração do shell para o contrato por funcionalidade (Priority: P9)

**Goal**: alinhar o caminho completo ao novo local do contrato, sem alterar a documentação histórica.

**Independent Test**: gerar o shell, conferir o contrato no novo local, rodar suítes e fixtures e comparar a documentação histórica.

**Tests**: atualização das suítes e fixtures existentes; nenhum teste novo.

### Implementação no shell

- [X] T060 [US9] Adicionar `resolveContractFolder(Path root, String basePackage, String entityFolder)` a `src/main/resources/META-INF/archetype_post_generate_body/body-14-java-source-functions.groovy`.
- [X] T061 [P] [US9] Atualizar `src/main/resources/META-INF/archetype_post_generate_generators/generator-03-entity_contract_file_path.groovy` para gravar em `srcTestResources.resolve(project_package).resolve(entity_folder).resolve("contract").resolve("contract.json")`, manter a guarda `enable_folder_src_test_java=true` e não sobrescrever destino existente.
- [X] T062 [P] [US9] Atualizar `src/main/resources/META-INF/archetype_post_generate_generators/generator-04-contract_schema_tests.groovy` para ler o contrato e gravar os testes via `resolveContractFolder(...)`, mantendo a emissão por assunto.
- [X] T063 [P] [US9] Atualizar `src/main/resources/META-INF/archetype_post_generate_snippets/snippet-20-contract_schema_test.groovy` para verificar o contrato via `srcTestResources` e reter/remover o pacote via `srcTestJava`, usando a função única.
- [X] T064 [P] [US9] Atualizar `src/main/resources/archetype-resources/src/test/java/__entity_package_name__/contract/ContractJson.java` para `CONTRACT_RESOURCE = "/" + ContractJson.class.getPackageName().replace('.', '/') + "/contract.json"`.
- [X] T065 [P] [US9] Atualizar o comentário de `src/main/resources/META-INF/maven/archetype_metadata_required_properties/property-20-entity_contract_file_path.xml` para o caminho `<pacote base>/<entity_package_name>/contract/contract.json`, sem mudar nome, tipo, default ou regex.

### Atualização das suítes existentes

- [X] T066 [P] [US9] Atualizar `src/test/archetype-post-generate/CatalogSyncContractTest.groovy` para o caminho novo e para a comparação shell × parcial.
- [X] T067 [P] [US9] Atualizar `src/test/archetype-post-generate/ContractSchemaTestGeneratorTest.groovy` para ler o contrato no caminho por funcionalidade.
- [X] T068 [P] [US9] Atualizar `src/test/archetype-post-generate/ContractTestLayoutTest.groovy` para o layout do pacote de contrato no novo local.
- [X] T069 [P] [US9] Atualizar `src/test/archetype-post-generate/PostProcessorPipelineTest.groovy` para o pipeline do shell com a função de derivação.
- [X] T070 [P] [US9] Atualizar `src/test/archetype-post-generate/SnippetContractSchemaTestTest.groovy` para `snippet-20` no caminho por funcionalidade.
- [X] T071 [P] [US9] Atualizar `src/test/archetype-post-generate/SnippetEntityContractTest.groovy` para `generator-03` no caminho por funcionalidade.
- [X] T072 [P] [US9] Atualizar `src/test/archetype-post-generate/BodyVariablesTest.groovy` para as variáveis de caminho do shell.

### Fixtures e aceite

- [X] T073 [US9] Atualizar `src/test/resources/projects/entity-contract/archetype.properties`, `src/test/resources/projects/entity-contract/verify.groovy` e `src/test/resources/projects/custom-attributes/verify.groovy` para o caminho por funcionalidade.
- [X] T074 [US9] Gerar o shell com 1 funcionalidade e rodar as suítes e a fixture de contrato; exigir o contrato no novo local, 43 testes verdes na fixture `entity-contract`, 0 referências ao caminho antigo no código e na documentação corrente e documentação histórica inalterada, conforme `quickstart.md` cenário 9 e FR-042.

**Checkpoint**: o shell e o parcial usam o mesmo local de contrato; o caminho antigo não é mais referência corrente.

---

## Phase 12: User Story 10 - Fase 10 — Validação de entrada e acionamento seguro (Priority: P10)

**Goal**: rejeitar entradas que quebram a geração parcial e orientar o operador.

**Independent Test**: executar o parcial com nome inválido e com nome válido e comparar resultado, limpeza e quantidade de pacotes.

**Tests**: não informado; nenhuma tarefa de teste novo nesta fase.

- [X] T075 [P] [US10] Confirmar a regex `^[a-z][a-z0-9_]*$` em `feature-archetype/src/main/resources/META-INF/maven/archetype_metadata_required_properties/property-14-entity_package_name.xml`.
- [X] T076 [P] [US10] Revalidar `entity_package_name` em `feature-archetype/src/main/resources/META-INF/archetype_post_generate_body/body-08-partial-guard.groovy` antes dos geradores e usar a limpeza segura em caso de falha.
- [X] T077 [P] [US10] Documentar em `README.md` o identificador sentinela `__eda_partial_sentinel__`, o `outputDirectory` na raiz da aplicação e a ordem dos parâmetros do comando do parcial.
- [X] T078 [P] [US10] Confirmar em `feature-archetype/src/main/resources/META-INF/maven/archetype_metadata_required_properties/property-15-enable_custom_entity_attributes.xml` o default `false` e garantir que a ausência de atributos customizados não deixa lixo, conforme `data-model.md` §3 `ReusedOption.enable_custom_entity_attributes`.
- [X] T079 [US10] Demonstrar nome com ponto (`produto.fiscal`), nome simples (`produto`) e ausência de atributos customizados; exigir falha clara com 0 resíduo, 1 pacote no caso válido, default `false` e 0 pasta `__eda_partial_sentinel__`, conforme `quickstart.md` cenário 10.

**Checkpoint**: entradas inválidas falham cedo e entradas válidas geram exatamente 1 pacote.

---

## Phase 13: User Story 11 - Fase 11 — Suítes do parcial e fixture própria (Priority: P11)

**Goal**: proteger o contrato do parcial com verificações automáticas e um cenário fixo.

**Independent Test**: rodar as suítes e a fixture do parcial isoladamente e conferir sucesso e contagens esperadas.

**Tests**: criar as 5 suítes, o helper e a fixture do parcial; nenhuma contagem de verificações vai para o README.

- [X] T080 [US11] Criar `src/test/archetype-post-generate/PartialHarness.groovy` para montar uma aplicação temporária, instalar/acionar o parcial, ler a árvore e expor contagens para as suítes.
- [X] T081 [P] [US11] Criar `src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy` para provar GAV, `partial=true`, 9 opções, 2 filesets, 14 modelos, 9 contratos idênticos, diferença controlada do `ContractJson`, 0 caminho antigo, 0 opção nova e 35/18 no shell; incluir a checagem condicional do JAR instalado quando `eda.verify.installed.jar=true`.
- [X] T082 [P] [US11] Criar `src/test/archetype-post-generate/PartialInvocationGuardTest.groovy` para provar sentinela, raiz, guarda de pacote, guarda de pasta de testes, nome inválido, pacote já existente, repetição com o mesmo nome, limpeza dos 14 e arquivos pré-existentes intactos.
- [X] T083 [P] [US11] Criar `src/test/archetype-post-generate/PartialPostProcessorCompositionTest.groovy` para provar ordem, marcadores, imports, log próprio e ausência de opção não declarada.
- [X] T084 [P] [US11] Criar `src/test/archetype-post-generate/PartialPostProcessorBehaviorTest.groovy` para provar POM mínimo, derivação única, `generator-03` sem sobrescrita, `generator-04` no caminho novo e `snippet-20` mantendo/removendo.
- [X] T085 [P] [US11] Criar `src/test/archetype-post-generate/PartialTemplatesTest.groovy` para provar 4 modelos principais com Lombok/custom ligados e desligados, 10 modelos de contrato, `ContractJson` relativo e enums/aninhados gerados.
- [X] T086 [US11] Registrar as 5 suítes no array `suites` de `src/test/groovy/run-archetype-post-generate-tests.groovy`, depois de `PartialHarness` existir.
- [X] T087 [P] [US11] Atualizar `src/test/archetype-post-generate/CoverageRegistryTest.groovy` para reconhecer o helper e os novos assets, sem incluir `feature-archetype/` no gate de cobertura.
- [X] T088 [P] [US11] Criar `src/test/resources/partial/partial-feature/scenario.properties`, `src/test/resources/partial/partial-feature/sample-contract.json` e `src/test/resources/partial/partial-feature/expected-tree.txt`, com as 9 opções, o contrato de amostra e as contagens esperadas, conforme `data-model.md` §15 `Fixture`.
- [X] T089 [US11] Executar `mvn -B test "-Dtest=Partial*Test"` e conferir as suítes verdes; executar a fixture e exigir 1 pacote, 4 arquivos principais, 10 de contrato e 1 contrato, conforme `quickstart.md` cenário 11.
- [X] T090 [US11] Alterar `partial="true"` para `partial="false"` em `feature-archetype/src/main/resources/META-INF/maven/archetype-metadata.xml`, executar `mvn -B -f feature-archetype/pom.xml clean install` e repetir `mvn -B test "-Dtest=PartialModuleDefinitionTest"`; exigir falha da verificação e reverter a alteração para `partial="true"`.
- [X] T091 [US11] Executar `mvn -B test "-Deda.verify.installed.jar=true"` e exigir o descritor achatado sem `DOCTYPE`, 9 opções, 2 filesets, 14 modelos e nenhuma dependência de teste no POM do artefato.

**Checkpoint**: as suítes e a fixture protegem o parcial e falham quando o contrato é violado.

---

## Phase 14: User Story 12 - Fase 12 — Teste ponta a ponta, integração contínua e documentação corrente (Priority: P12)

**Goal**: provar o fluxo completo numa aplicação real e manter a entrega protegida e documentada.

**Independent Test**: executar o cenário combinado e conferir as duas rotas respondendo, a árvore intacta e a integração contínua verde.

**Tests**: criar o teste ponta a ponta e a ordem do CI; atualizar a suíte de documentação.

- [X] T092 [P] [US12] Criar `src/test/archetype-post-generate/CombinedScenarioTest.groovy` com pasta temporária, geração do shell com Cliente (`Long:id`, `String:nome`, autenticação desligada, pasta de testes ligada, contrato próprio), instalação do parcial, inclusão de Produto com contrato próprio, conferência da árvore, comparação do POM antes/depois (1 POM e 0 seções do módulo), `mvn -B test` no app, empacotamento, H2 em memória, porta aleatória, chamadas `POST`/`GET` à API em `/api/clientes` e `/api/produtos` e encerramento no `finally`, com remoção da pasta temporária; retornar cedo quando `eda.combined` não for `true`.
- [X] T093 [P] [US12] Atualizar `.github/workflows/ci.yml` para a ordem: `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B -f feature-archetype/pom.xml clean install`, `mvn -B test "-Deda.combined=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`.
- [X] T094 [P] [US12] Atualizar `README.md` conforme `contracts/public-docs.md` §2: coordenadas e instalação do parcial, comando com sentinela, 9 opções e 2 filesets, contrato por funcionalidade, aviso do merge do POM e ausência de contagem de verificações e de promessa das Fases 3/4 do roadmap.
- [X] T095 [P] [US12] Atualizar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/06-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md` para o caminho `<pacote base>/<entity_package_name>/contract/contract.json`, mantendo `enable_folder_src_test_java=true` e as paradas existentes.
- [X] T096 [P] [US12] Atualizar `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md` para o caminho por funcionalidade, mantendo `STOP-DER-04` e as condições de cópia.
- [X] T097 [P] [US12] Atualizar `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` para falhar quando o README citar o caminho antigo, não citar o artefato/comando/9 opções/2 filesets, publicar contagem de verificações ou prometer as Fases 3/4 do roadmap.
- [X] T098 [US12] Varrer o código e a documentação corrente por `src/test/resources/contracts/contract.json`, excluindo os documentos de projeto da própria feature (`specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md`, `spec.md`, `research.md`, `data-model.md`, `quickstart.md` e `contracts/`), `specs/018-*`, `specs/019-*`, `specs/_archive/`, `.specify/bugs/`, `graphify-out/`, `target/` e `.git/`; exigir 0 ocorrências.
- [X] T099 [US12] Confirmar que `specs/_archive/`, as specs de ciclos anteriores, `.specify/bugs/`, `graphify-out/`, os projetos já gerados e o comportamento do CRUD/autenticação não foram alterados; confirmar que a Fase 3 (fonte única) e a Fase 4 (oráculo de paridade) do roadmap não foram antecipadas.
- [X] T100 [US12] Executar o cenário combinado `mvn -B test "-Deda.combined=true"` e a ordem completa do CI; exigir 1 pacote novo, 0 aplicações/POM/entrada/autenticação duplicados, árvore intacta exceto pacote e contrato novos, duas rotas respondendo, testes verdes e CI verde, conforme `quickstart.md` cenário 12.

**Checkpoint**: a Fase 2 do roadmap está provada de ponta a ponta, protegida pelo CI e documentada.

---

## Phase 15: Polish & Cross-Cutting Concerns

**Purpose**: fechamento do ciclo; não antecipa as Fases 3 e 4 do roadmap.

- [X] T101 Executar a sequência final em `pom.xml`: `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B -f feature-archetype/pom.xml clean install`, `mvn -B clean integration-test`, `mvn -B test "-Deda.combined=true"` e `mvn -B test "-Deda.verify.installed.jar=true"`; registrar o resultado de cada comando.
- [X] T102 [P] Auditar as invariantes de `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/data-model.md` §Invariantes globais e o resumo de contagens: 9 opções e 2 filesets no parcial; 35 opções e 18 filesets no shell; 14 modelos; 9 contratos idênticos; 1 `ContractJson` diferente; 14 arquivos removidos pela guarda; 1 fixture do parcial; 26 fixtures do shell.
- [X] T103 [P] Auditar o escopo final: 0 projetos já gerados migrados, 0 documentos históricos alterados, 0 artefatos de `graphify-out/` alterados, 0 opções novas, 0 promessas das Fases 3/4 do roadmap e nenhuma alteração no comportamento do CRUD ou da autenticação; 0 topologia C1 e 0 geração de múltiplas funcionalidades por execução.

**Checkpoint**: o ciclo está fechado, verificado e sem antecipação de escopo.

---

## Dependências & Ordem de Execução

### Dependências entre fases

- **Phase 1 Setup**: sem dependência; pode começar imediatamente.
- **Phase 2 Foundational**: depende da Phase 1; bloqueia todas as fases de user story.
- **Phase 3 (Fase 1 / US1)**: depende da Phase 2; é o MVP.
- **Phase 4 (Fase 2 / US2)**: depende da Fase 1.
- **Phase 5 (Fase 3 / US3)**: depende da Fase 2.
- **Phase 6 (Fase 4 / US4)**: depende da Fase 3.
- **Phase 7 (Fase 5 / US5)**: depende da Fase 4.
- **Phase 8 (Fase 6 / US6)**: depende da Fase 5.
- **Phase 9 (Fase 7 / US7)**: depende da Fase 6.
- **Phase 10 (Fase 8 / US8)**: depende da Fase 7.
- **Phase 11 (Fase 9 / US9)**: depende da Fase 8.
- **Phase 12 (Fase 10 / US10)**: depende da Fase 9.
- **Phase 13 (Fase 11 / US11)**: depende da Fase 10.
- **Phase 14 (Fase 12 / US12)**: depende da Fase 11.
- **Phase 15 Polish**: depende da Phase 14.

### Dependências entre user stories

- **US1 (P1 / Fase 1)**: começa depois da Phase 2; não depende de outra user story.
- **US2 (P2 / Fase 2)**: depende de US1.
- **US3 (P3 / Fase 3)**: depende de US2.
- **US4 (P4 / Fase 4)**: depende de US3.
- **US5 (P5 / Fase 5)**: depende de US4.
- **US6 (P6 / Fase 6)**: depende de US5.
- **US7 (P7 / Fase 7)**: depende de US6.
- **US8 (P8 / Fase 8)**: depende de US7.
- **US9 (P9 / Fase 9)**: depende de US8.
- **US10 (P10 / Fase 10)**: depende de US9.
- **US11 (P11 / Fase 11)**: depende de US10.
- **US12 (P12 / Fase 12)**: depende de US11.

**Atenção**: neste ciclo, as user stories não são independentes entre si. A ordem do plano é obrigatória porque todas compartilham o mesmo descritor, o mesmo compositor e o mesmo caminho de contrato. Cada fase continua tendo um critério de teste independente.

### Dentro de cada user story

1. Criar ou ajustar os modelos e os fragmentos antes de ligar o compositor.
2. Ligar o compositor e os geradores antes de demonstrar a fase.
3. Atualizar as suítes e fixtures somente depois que o comportamento estiver estável.
4. Fechar a fase com a demonstração e o checkpoint.

### Ordem detalhada por fase

- **Phase 3 (US1)**: T008/T009/T011 em paralelo; T010 depois de T008/T009; T012–T015 em paralelo; T016/T017 depois de T010; T018 depois de T016/T017; T019 depois de T018.
- **Phase 4 (US2)**: T020 e T023 em paralelo; T021 depois de T020; T022 depois de T020/T021; T024 depois de T022/T023.
- **Phase 5 (US3)**: T025/T026 em paralelo; T027 depois de T025/T026.
- **Phase 6 (US4)**: T028–T031 em paralelo; T032/T033 em paralelo; T034 depois de todos.
- **Phase 7 (US5)**: T035/T036 em paralelo; T037–T039 em paralelo depois de T035/T036; T040 depois de todos.
- **Phase 8 (US6)**: T041 primeiro; T042–T044 em paralelo; T045 depois; T046 depois.
- **Phase 9 (US7)**: T047 primeiro; T048/T049 depois; T050/T051 em paralelo; T052 depois de T048; T053 depois de todos.
- **Phase 10 (US8)**: T054 primeiro; T055 depois; T056/T057 depois de T054; T058 depois; T059 depois.
- **Phase 11 (US9)**: T060 primeiro; T061–T065 em paralelo; T066–T072 em paralelo depois de T061–T063; T073 depois de T065; T074 depois de todos.
- **Phase 12 (US10)**: T075–T078 em paralelo; T079 depois.
- **Phase 13 (US11)**: T080 primeiro; T081–T085 e T088 em paralelo; T086 depois de T081–T085; T087 depois de T080; T089 depois de T086–T088; T090/T091 depois.
- **Phase 14 (US12)**: T092–T097 em paralelo; T098 depois de T094–T096; T099 depois; T100 depois.
- **Phase 15 (Polish)**: T101 primeiro; T102/T103 em paralelo depois.

### Oportunidades de paralelismo

- **Setup**: T001 → T002 → T003; não há paralelismo real.
- **Foundational**: T004, T005 e T006 podem rodar em paralelo; T007 depende dos três.
- **US1**: os 4 modelos T012–T015 são arquivos diferentes; os fragmentos T016/T017 também são arquivos diferentes.
- **US4**: as 4 cópias de modelos T028–T031 são independentes; `generator-01` e `generator-02` também.
- **US5**: os 9 contratos e o `ContractJson` são arquivos diferentes; os 3 geradores/snippet também.
- **US9**: as 7 suítes T066–T072 são arquivos diferentes e podem ser atualizadas em paralelo.
- **US11**: as 5 suítes T081–T085 são arquivos diferentes; a fixture T088 também é independente.
- **US12**: README, CI, os dois documentos de procedimento e as duas suítes são arquivos diferentes.
- **Polish**: T102 e T103 são auditorias somente leitura e podem rodar em paralelo.

---

## Parallel Example: User Story 1

```bash
# Modelos mínimos independentes (arquivos diferentes):
Task: "T012 Criar __entity_name__.java mínimo"
Task: "T013 Criar __entity_name__Controller.java mínimo"
Task: "T014 Criar __entity_name__Repository.java mínimo"
Task: "T015 Criar __entity_name__Service.java mínimo"

# Fragmentos de corpo independentes:
Task: "T016 Criar body-01 a body-04"
Task: "T017 Criar body-05 a body-07 e body-11 a body-14"
```

## Parallel Example: User Story 9

```bash
# Atualizações independentes de suítes:
Task: "T066 CatalogSyncContractTest.groovy"
Task: "T067 ContractSchemaTestGeneratorTest.groovy"
Task: "T068 ContractTestLayoutTest.groovy"
Task: "T069 PostProcessorPipelineTest.groovy"
Task: "T070 SnippetContractSchemaTestTest.groovy"
Task: "T071 SnippetEntityContractTest.groovy"
Task: "T072 BodyVariablesTest.groovy"
```

## Parallel Example: User Story 11

```bash
# Suítes novas independentes:
Task: "T081 PartialModuleDefinitionTest.groovy"
Task: "T082 PartialInvocationGuardTest.groovy"
Task: "T083 PartialPostProcessorCompositionTest.groovy"
Task: "T084 PartialPostProcessorBehaviorTest.groovy"
Task: "T085 PartialTemplatesTest.groovy"
Task: "T088 Fixture partial-feature"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Completar Phase 1: Setup.
2. Completar Phase 2: Foundational (CRÍTICO — bloqueia todas as user stories).
3. Completar Phase 3: User Story 1.
4. **PARAR e VALIDAR**: rodar o cenário 1 do `quickstart.md` e conferir 1 pacote novo, 0 aplicações, 0 `pom.xml`, 0 entradas, 0 autenticações e a compilação.
5. Só então seguir para a Fase 2 da feature (US2).

### Entrega incremental

1. Fechar Setup + Foundational → base pronta.
2. Entregar US1 → validar o MVP.
3. Entregar US2 → validar a interface de 9 opções.
4. Entregar US3 → validar a fronteira do POM.
5. Entregar US4 → validar os modelos completos.
6. Entregar US5 e US6 → validar o contrato por funcionalidade e a derivação única.
7. Entregar US7 e US8 → validar o pós-processador e a guarda.
8. Entregar US9 → validar a migração do shell.
9. Entregar US10 e US11 → validar a entrada e as suítes.
10. Entregar US12 → validar o fluxo completo, o CI e a documentação.
11. Fechar com Polish.

### Parallel Team Strategy

- Não dividir user stories entre pessoas: a ordem é sequencial e compartilha os mesmos arquivos de descritor e compositor.
- O paralelismo permitido é dentro da fase, nos arquivos marcados com `[P]`.
- Se houver mais de uma pessoa, separar por grupos de arquivos diferentes: modelos, suítes, fixtures e documentação.

---

## Notes

- `[P]` = tarefas com arquivos diferentes e sem dependência de tarefa incompleta.
- `[USn]` mapeia a tarefa para a user story correspondente.
- Não usar `tasks.md` anterior como base.
- Não criar testes novos fora das Fases 9, 11 e 12.
- Não alterar documentos históricos, `graphify-out/` ou projetos já gerados.
- Não antecipar a Fase 3 (fonte única dos modelos) nem a Fase 4 (oráculo de paridade) do roadmap.
- Os caminhos de modelo usam os tokens do archetype (`__entity_name__`, `__entity_package_name__` e `${package}`).
- A aplicação de demonstração é `target/it-partial/app-clientes`; ela não faz parte do repositório.
- Não executar comandos git dentro das tarefas; o hook `after_tasks` do Spec Kit cuida do snapshot.

---

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica. | Termos usados; Phase 1 |
| Parcial | Gerador que acrescenta apenas uma parte a um projeto existente; exemplo: gerar só o pacote de uma nova funcionalidade. | Termos usados; Phase 3 |
| Shell | Casca: estrutura inicial comum da aplicação, antes de receber novas funcionalidades. | Termos usados; Phase 11 |
| C2 | Monolito modular em que cada parte é um pacote dentro de uma única aplicação. | Termos usados; Phase 3 |
| Funcionalidade | Parte do produto que entrega um comportamento de negócio; exemplo: cadastro de produtos. | Termos usados; Phase 6 |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica; exemplo: o pacote de clientes. | Termos usados; Phase 3 |
| Pacote base | Prefixo dos pacotes da aplicação; exemplo: `it.e2e`. | Termos usados; Phase 7 |
| POM | Project Object Model: arquivo de configuração do Maven; exemplo: o `pom.xml`. | Termos usados; Phase 5 |
| GAV | Grupo, artefato e versão que identificam um artefato Maven. | Termos usados; Phase 1 |
| Descritor | Arquivo que declara as opções e os conjuntos de arquivos do gerador; exemplo: `archetype-metadata.xml`. | Termos usados; Phase 2 |
| Opção | Escolha passada ao gerador para ligar ou desligar uma capacidade; exemplo: `enable_lombok_support`. | Termos usados; Phase 4 |
| Fileset | Conjunto de arquivos que o gerador copia junto; exemplo: o grupo dos testes de contrato. | Termos usados; Phase 3 |
| Modelo | Arquivo usado como molde; exemplo: o modelo que vira o controlador. | Termos usados; Phase 6 |
| Pós-processador | Programa que ajusta o projeto depois da geração; exemplo: o programa que grava o contrato. | Termos usados; Phase 9 |
| Compositor | Programa que junta os fragmentos do pós-processador na ordem correta. | Termos usados; Phase 9 |
| Guarda | Verificação automática que impede um estado indesejado; exemplo: falhar quando o pacote não coincide. | Termos usados; Phase 10 |
| Sentinela | Nome inexistente usado só para forçar o modo raiz; exemplo: `__eda_partial_sentinel__`. | Termos usados; Phase 3 |
| Contrato | Descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade. | Termos usados; Phase 7 |
| Derivação | Cálculo de um valor a partir de outro; exemplo: montar o caminho do contrato a partir do pacote base. | Termos usados; Phase 8 |
| Merge | Junção de arquivos; exemplo: o plugin junta o POM mínimo ao POM da aplicação. | Termos usados; Phase 5 |
| Suíte | Conjunto de verificações automáticas que interrompem a construção quando uma regra é violada. | Termos usados; Phase 13 |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: o cenário `partial-feature`. | Termos usados; Phase 13 |
| Runner | Programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`. | Termos usados; Phase 13 |
| CI | Continuous Integration: execução automática do build e dos testes a cada mudança. | Termos usados; Phase 14 |
| MVP | Minimum Viable Product: menor versão que entrega valor; exemplo: a Fase 1 desta feature. | Termos usados; Phase 3 |
| TDD | Test-Driven Development: escrever o teste antes do código. | Mapa de fases |
| CRUD | Create, Read, Update, Delete: criar, ler, atualizar e apagar registros. | Phase 6 |
| Lombok | Biblioteca que gera getters e setters automaticamente. | Phase 6 |
| Enum | Lista fechada de valores; exemplo: status `ATIVO` ou `INATIVO`. | Phase 6 |
| API | Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro. | Phase 14 |
| JAR | Java ARchive: arquivo compactado com código e recursos. | Phase 13 |
| Groovy | Linguagem de programação usada nos scripts do build. | Phase 1 |
| Fase | Etapa da feature; exemplo: Fase 1. | Mapa de fases |
| User Story | História de usuário: descrição curta de uma necessidade; exemplo: US1. | Mapa de fases |
| Prioridade | Ordem de importância; P1 é a mais alta. | Mapa de fases |
