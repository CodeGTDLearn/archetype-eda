# Implementation Plan: Modulação de Domínio com moduleType

**Branch**: `026-monolith-modular-domain-modulation-support` | **Date**: 2026-12-10 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `specs/026-monolith-modular-domain-modulation-support/spec.md`

## Summary

O archetype (modelo que gera um projeto completo a partir de um molde) ganha a flag (opção de configuração passada na linha de comando) `moduleType`, com default `domain-root` e seis valores. Apenas `domain-root` (módulo raiz de um domínio) e `domain-child` (módulo de domínio que nasce dentro de um root) são implementados. Os quatro tipos reservados abortam com `MOD-10`; um valor fora da lista aborta com `MOD-11`. O root declara `<edaModuleType>domain-root</edaModuleType>` no pom (arquivo de configuração do Maven) e varre o pacote base (prefixo comum dos pacotes Java do projeto). O child nasce em um sandbox (pasta temporária isolada) e copia para o projeto pai apenas o código do domínio, as duas árvores de teste e o contrato (arquivo JSON que descreve a entidade e os campos), com hash (resumo digital do conteúdo), lock (arquivo que impede duas execuções ao mesmo tempo), journal (registro do que foi criado) e rollback (desfazer o que foi criado). O código copiado assume o pacote do pai e o contrato fica em `src/test/resources/contracts/<domínio>/contract.json`. O procedimento empacotado (conjunto de instruções que o agente de IA segue), o README e os cenários E/F completam a entrega. O estado final tem 30 flags, 45 entidades (cada propriedade ou fileset declarado no catálogo), 74 fragmentos (pedaços de script que o compositor junta no pós-processador; 19/23/8/24), 15 filesets (conjuntos de arquivos copiados de uma vez), 96 templates (modelos de arquivo com espaços a preencher), 29 arquivos de procedimento e 24 fixtures (cenários de geração usados nos testes de integração).

## Technical Context

**Language/Version**: Java 17 no build (Java = linguagem de programação; o CI usa JDK 21, o kit de desenvolvimento Java); Groovy 4.0.28 nos scripts (Groovy = linguagem de script que roda dentro do Maven); JUnit 4.13.2 nos testes (JUnit = biblioteca de testes Java). Fonte: `pom.xml`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`, `specs/025-remover-mecanismo-logback-elk/plan.md`.

**Primary Dependencies**: `spring-boot-starter-parent` 4.0.0 nos módulos gerados (Spring Boot = estrutura que monta aplicações Java com pouca configuração); `velocity-engine-core` 2.4.1 (Velocity = motor de templates que preenche os espaços em branco dos modelos) e `groovy-json` 4.0.28 em escopo de teste; `maven-archetype-plugin` 3.4.1; `xml-maven-plugin` 1.2.1; `groovy-maven-plugin` 2.1.1; `groovy-xml` 4.0.28. Fonte: `pom.xml`.

**Storage**: sistema de arquivos; o archetype não usa banco. As fixtures (cenário de geração usado nos testes de integração) geram projetos temporários e o filho exige H2 (banco de dados em memória) no projeto pai. Fonte: `pom.xml`, `src/main/resources`, spec.

**Testing**: suítes Groovy na fase `test`, orquestradas por `run-archetype-post-generate-tests.groovy`; fixtures de integração na fase `integration-test`; JUnit 4.13.2 em escopo de teste; não há lint local. Fonte: `pom.xml`, `.github/workflows/ci.yml`, `README.md`.

**Target Platform**: Windows, Linux e macOS; CI (integração contínua: robô que roda o build a cada mudança) em `windows-latest` com JDK 21. Fonte: `.github/workflows/ci.yml`, `specs/025-remover-mecanismo-logback-elk/plan.md`.

**Project Type**: Maven Archetype (`packaging=maven-archetype`) que gera módulos de API (interface que outros programas usam para conversar com o sistema) Spring Boot. Fonte: `pom.xml`, `README.md`.

**Performance Goals**: nenhuma meta global; a constitution (documento de princípios e governança do projeto) exige prova para qualquer limite de desempenho. Fonte: `.specify/memory/constitution.md`.

**Constraints**: capacidade opcional atrás de flag; nomenclatura fixa dos artefatos de extensão; contagens guardadas por testes; credenciais fora do repositório; build e suítes verdes; o regex do catálogo é sintático e a validação semântica fica no procedimento e no handler. Fonte: constitution e spec.

**Scale/Scope**: um repositório; a feature altera catálogo, templates, pós-processador (script que roda depois da geração e ajusta os arquivos), testes, procedimento empacotado e README; não cria produto novo. Estado final: 30 flags, 45 entidades, 74 fragmentos (19/23/8/24), 15 filesets, 96 templates, 29 arquivos de procedimento e 24 fixtures. Fonte: spec e README.

**Arquitetura e convenções**: archetype Maven em três slots (metadados = dados que descrevem a estrutura do projeto; XML = formato de texto com marcadores; `archetype-resources/` e pós-processador Groovy); compositor de fragmentos em `ArchetypePostGenerateComposer.groovy`; runner de suítes; fixtures de integração; procedimento empacotado em `llm-maven-flags-inference/`. Paradigma: híbrido (OOP = programação orientada a objetos nos módulos gerados; Groovy procedural nos scripts do archetype). Fonte: `README.md`, `pom.xml`, plano 025.

**Fontes**: `pom.xml`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`, `README.md`, `specs/025-remover-mecanismo-logback-elk/plan.md`, `specs/026-monolith-modular-domain-modulation-support/spec.md`.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio | Verificação | Status |
|---|---|---|
| I. Modularidade por Chave de Ativação | O `moduleType` é uma flag; o fluxo do filho só existe quando o tipo é `domain-child`. Nenhuma capacidade nova entra de forma incondicional. | ✅ PASS |
| II. Convenção Fixa de Nomenclatura | Os artefatos novos seguem os prefixos e sufixos existentes: `property-NN-*`, `variables-NN-*`, `snippet-NN-*`, `generator-NN-*`. Nenhum arquivo é selecionado por engano. | ✅ PASS |
| III. Pacote por Funcionalidade | O filho copia a árvore do domínio e reescreve o pacote para o `groupId` do pai; a organização por funcionalidade é preservada. | ✅ PASS |
| IV. Binding Duplo de Configuração | A feature não altera o sistema de binding de propriedades externalizadas. | ✅ N/A |
| V. Credenciais Nunca no Repositório | A feature não cria nem move credenciais; lock, journal e relatório não guardam segredo. | ✅ PASS |
| VI. Validar Antes de Culpar o Código | A validação usa instalação limpa e build completo antes de diagnosticar cache do archetype. | ✅ PASS |
| Technology Stack & Constraints | A feature não adiciona dependência de produção; usa Groovy 4.0.28, JUnit 4.13.2 e o H2 já presente no projeto pai. | ✅ PASS |
| Governance | Não há emenda à constitution; se surgir conflito, o agente sinaliza e propõe alternativas antes de implementar. | ✅ PASS |

Sem violações a justificar. O `Complexity Tracking` fica vazio.

**Re-check pós-design (Phase 1)**: ✅ PASS. `research.md`, `data-model.md`, os três contratos e `quickstart.md` mantêm os seis princípios e a stack; nenhuma violação nova.

## Project Structure

### Documentation (this feature)

```text
specs/026-monolith-modular-domain-modulation-support/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
│   ├── module-type-catalog.md
│   ├── domain-child-delivery.md
│   └── procedure-contract.md
├── checklists/
│   └── requirements.md
└── tasks.md              # criado por /speckit.tasks, não por este comando
```

### Source Code (repository root)

```text
src/
├── main/
│   ├── groovy/
│   │   └── ArchetypePostGenerateComposer.groovy
│   └── resources/
│       ├── META-INF/
│       │   ├── maven/
│       │   │   ├── archetype-metadata.xml
│       │   │   ├── archetype_metadata_required_properties/
│       │   │   │   └── property-37-module_type.xml          # novo
│       │   │   └── archetype_metadata_filesets/             # 15 arquivos, sem mudança
│       │   ├── archetype_post_generate_body/
│       │   │   ├── body-08-module-type-variables.groovy     # novo
│       │   │   ├── body-09-module-child-paths.groovy        # novo
│       │   │   ├── body-15-module-child-inclusions.groovy   # novo
│       │   │   ├── body-16-module-sandbox-variables.groovy  # novo
│       │   │   ├── body-17-module-dispatch.groovy           # novo
│       │   │   ├── body-18-module-root-handler.groovy       # novo
│       │   │   └── body-19-module-reserved-handlers.groovy  # novo
│       │   ├── archetype_post_generate_variables/
│       │   │   ├── variables-37-module_type.groovy          # novo
│       │   │   ├── variables-38-module_child_paths.groovy   # novo
│       │   │   ├── variables-39-module_child_inclusions.groovy # novo
│       │   │   └── variables-40-module_sandbox.groovy       # novo
│       │   ├── archetype_post_generate_snippets/
│       │   │   ├── snippet-21-module-abort.groovy           # novo
│       │   │   ├── snippet-22-module-child-parent.groovy    # novo
│       │   │   ├── snippet-23-module-child-sandbox.groovy   # novo
│       │   │   ├── snippet-24-module-child-lock.groovy      # novo
│       │   │   ├── snippet-25-module-child-journal.groovy   # novo
│       │   │   ├── snippet-26-module-child-copy.groovy      # novo
│       │   │   └── snippet-27-module-child-cleanup.groovy   # novo
│       │   └── archetype_post_generate_generators/
│       │       ├── generator-05-module-child-test-trees.groovy  # novo
│       │       ├── generator-06-module-child-contract.groovy    # novo
│       │       ├── generator-07-module-child-package-rewrite.groovy # novo
│       │       └── generator-08-module-child-contract-package.groovy # novo
│       ├── archetype-resources/
│       │   ├── pom.xml                                   # marcador edaModuleType
│       │   └── src/main/java/__entity_package_name__/ApiStarter.java # varredura do pacote base
│       └── llm-maven-flags-inference/                    # 29 arquivos preservados
└── test/
    ├── archetype-post-generate/
    │   ├── ModuleTypeCatalogTest.groovy                  # novo
    │   ├── ModuleTypeDispatchTest.groovy                 # novo
    │   ├── DomainChildFlowTest.groovy                    # novo
    │   ├── DomainChildContractTest.groovy                # novo
    │   ├── CoverageRegistryTest.groovy                   # contagens e allowlist
    │   ├── ReadmeConsistencyTest.groovy                  # contagens
    │   ├── MetadataContractTest.groovy                   # 29 -> 30
    │   ├── BuildArtifactsTest.groovy                     # 29 -> 30
    │   ├── CatalogFragmentContractTest.groovy            # 29 -> 30
    │   ├── CatalogSyncContractTest.groovy                # 29 -> 30
    │   ├── DestinationContractTest.groovy                # 29 -> 30
    │   ├── FileRenameContractTest.groovy                 # 29 -> 30
    │   ├── FixturesMatrixTest.groovy                     # allowlist do moduleType
    │   ├── PostProcessorPipelineTest.groovy              # despacho e relatório
    │   ├── ProcedureContractTest.groovy                  # tokens do procedimento
    │   └── HardStopContractTest.groovy                   # 18 códigos
    ├── groovy/
    │   └── run-archetype-post-generate-tests.groovy      # novas suítes
    └── resources/projects/
        ├── README.md                                     # nota sobre moduleType
        └── basic/verify.groovy                           # marcador e varredura
```

**Structure Decision**: manter a estrutura existente de archetype Maven em três slots (metadata XML, `archetype-resources/` e pós-processador Groovy). A feature não cria módulo novo: os fragmentos entram nos diretórios atuais, o compositor ganha sete trechos de body e o harness/runner ganham suporte aos novos testes. A numeração usa os próximos slots livres (`08`, `09`, `15`–`19` para body; `37`–`40` para variables; `21`–`27` para snippets; `05`–`08` para generators).

## Faseamento

Cada fase (fatia implementável, testável e demonstrável do use case) entrega valor observável e não depende de fase futura.

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Catálogo e projeto-raiz com tipo de módulo | US1 | P1 | — | Suítes de catálogo e template; 24 fixtures |
| Fase 2 | Pós-processador com despacho por tipo | US2 | P2 | Fase 1 | Suíte de handlers; `CoverageRegistryTest`, `ReadmeConsistencyTest` e `PostProcessorPipelineTest` |
| Fase 3 | Domínio-filho com sandbox, cópia seletiva e limpeza | US3 | P3 | Fase 2 | Suíte do domínio-filho; casos `MOD-01`, `MOD-02`, `MOD-04`, `MOD-05`, `MOD-07`, `MOD-08`, `MOD-09` e `MOD-12` |
| Fase 4 | Pacote, contrato e relatório do domínio-filho | US4 | P4 | Fase 3 | Suíte de contrato; 21 classes |
| Fase 5 | Procedimento de inferência e geração por tipo | US5 | P5 | Fase 4 | `ProcedureContractTest` e `HardStopContractTest` |
| Fase 6 | Contrato público e aceite ponta a ponta | US6 | P6 | Fase 5 | `ReadmeConsistencyTest`; cenários manuais E e F |

Regras do faseamento:

- A Fase 1 é o MVP (menor fatia que entrega valor de ponta a ponta): a flag existe, o default funciona e o projeto gerado nasce coerente com o tipo.
- Nenhuma fase depende de fase futura.
- Cada fase é implementável, testável e demonstrável isoladamente.
- Não há fase criada apenas para testes, documentação ou refatoração.
- As fases são sequenciais; a ordem e os nomes não mudam.

## Phase 0 — Research

Ver `research.md`. Não há `[NEEDS CLARIFICATION]`: o contexto técnico, as clarificações da spec e as contagens fecham as decisões. As decisões registradas são:

- D1: `moduleType` como flag pública, com alias interno `module_type`.
- D2: marcador `<edaModuleType>` e varredura do pacote base no root.
- D3: descoberta do pai pelo primeiro `pom.xml`, sem subir além dele.
- D4: sandbox como `outputDirectory`, com prefixo e segunda trava em `java.io.tmpdir`.
- D5: lock e journal no projeto pai, com remoção apenas pelo dono.
- D6: cópia seletiva de quatro inclusões, com hash e rollback.
- D7: `<domínio>` = `entity_package_name`, pacote do filho = `<groupId do pai>.<domínio>` e contrato namespaced.
- D8: contagens e distribuição dos fragmentos por fase.
- D9: harness, runner e suítes novas sem aumentar as 24 fixtures.
- D10: procedimento e README preservando 29 arquivos e 18 códigos de parada dura.

## Phase 1 — Design & Contracts

- `data-model.md`: entidades Flag `moduleType`, Módulo gerado, Projeto pai, Sandbox, Contrato, Execução protegida, Relatório final e Procedimento empacotado; regras de validação, relações e transições.
- `contracts/module-type-catalog.md`: contrato público da flag e do marcador do root.
- `contracts/domain-child-delivery.md`: contrato do pai, do sandbox, da cópia, do relatório e dos códigos `MOD-01` a `MOD-12`.
- `contracts/procedure-contract.md`: contrato de inferência, comando, execução e verificação do procedimento.
- `quickstart.md`: cenários Q1 a Q6 por fase e bateria completa.

## Plano Técnico por Fase

### Fase 1 — Catálogo e projeto-raiz com tipo de módulo

**Objetivo**: o archetype aceita a escolha `moduleType` e todo projeto gerado como raiz se identifica como raiz e varre o pacote base.

**Depende de**: —.

**Mudanças**:

- Criar `property-37-module_type.xml` em `archetype_metadata_required_properties/` com:
  - `key="moduleType"`;
  - `defaultValue=domain-root`;
  - `validationRegex=^(domain-root|domain-child|maven-root|maven-child|microservice-root|microservice-child)$`.
- Registrar a ENTITY `property-37-module_type` no DOCTYPE e a referência `&property-37-module_type;` em `<requiredProperties>` do `archetype-metadata.xml`.
- Ajustar a checagem de nome do `CatalogFragmentContractTest` para aceitar o alias `module_type` no arquivo e `moduleType` na chave.
- Atualizar o template `archetype-resources/pom.xml` para publicar `<edaModuleType>${moduleType}</edaModuleType>` em `<properties>`.
- Atualizar `archetype-resources/src/main/java/__entity_package_name__/ApiStarter.java` para `@SpringBootApplication(scanBasePackages = "${package}")`.
- Atualizar as contagens publicadas: 30 flags, 45 entidades (30 properties + 15 filesets) e a tabela de flags do README.
- Atualizar `src/test/resources/projects/README.md` com a nota de que `moduleType` usa o default `domain-root` nas 24 fixtures.
- Adicionar `moduleType` à lista `NOT_EXERCISED` do `FixturesMatrixTest` com a justificativa: o default é exercitado por todas as fixtures; o valor `domain-child` tem suíte dedicada.
- Atualizar `basic/verify.groovy` para exigir o marcador `<edaModuleType>domain-root</edaModuleType>` e a varredura `scanBasePackages = "it.pkg"`.

**Dados, contratos e quickstart**:

- Data model: “Flag moduleType” e “Módulo gerado”.
- Contrato: `contracts/module-type-catalog.md`.
- Quickstart: Q1.

**Testes e verificação**:

- Criar `ModuleTypeCatalogTest` e ligá-lo ao runner: seis valores, default, regex, marcador no pom e varredura no `ApiStarter`.
- Atualizar de 29 para 30: `MetadataContractTest`, `BuildArtifactsTest`, `CatalogFragmentContractTest`, `CatalogSyncContractTest`, `DestinationContractTest` e `FileRenameContractTest`.
- Atualizar `ReadmeConsistencyTest` (30 flags) e `TemplateFlagConsistencyTest` (nenhum token morto).
- Rodar `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B clean integration-test`.

**Aceite**:

- O catálogo conta 30 flags; `moduleType` aparece com os seis valores e default `domain-root`.
- O pom gerado contém `<edaModuleType>domain-root</edaModuleType>`.
- A classe de inicialização varre o pacote base.
- As suítes de catálogo e template passam; a matriz continua com 24 fixtures.

**Fica para a fase seguinte**: a leitura do tipo pelo pós-processador, o despacho por tipo e qualquer efeito do `domain-child`.

### Fase 2 — Pós-processador com despacho por tipo

**Objetivo**: o pós-processador lê o `moduleType`, encaminha o `domain-root` para o fluxo normal, trata o `domain-child` como stub e recusa os quatro tipos reservados e os valores desconhecidos com mensagem clara. O relatório passa a sair depois do handler.

**Depende de**: Fase 1.

**Mudanças**:

- Criar sete bodies:
  - `body-08-module-type-variables.groovy`: lê `properties.moduleType`, aplica o default `domain-root`, define `module_type`, a lista dos seis valores e a lista dos quatro reservados.
  - `body-09-module-child-paths.groovy`: calcula o pom do pai, a raiz do pai, o diretório do domínio, as duas árvores de teste e o caminho do contrato.
  - `body-15-module-child-inclusions.groovy`: declara as quatro inclusões e as exclusões (`pom.xml`, `ApiStarter.java`, `config/**`).
  - `body-16-module-sandbox-variables.groovy`: calcula o sandbox, o `agent_temp_root`, o lock e o journal.
  - `body-17-module-dispatch.groovy`: corpo de despacho por tipo e chamada do handler.
  - `body-18-module-root-handler.groovy`: handler do root e preparação do relatório.
  - `body-19-module-reserved-handlers.groovy`: quatro handlers reservados e o stub do filho.
- Criar quatro variables:
  - `variables-37-module_type.groovy` (flag `moduleType`);
  - `variables-38-module_child_paths.groovy` (derivado, sem flag pública);
  - `variables-39-module_child_inclusions.groovy` (derivado);
  - `variables-40-module_sandbox.groovy` (derivado).
- Criar `snippet-21-module-abort.groovy` com a função `abortModule(code, detail)` e a tabela `MOD-01` a `MOD-12`.
- Atualizar o `SECTIONS` do `ArchetypePostGenerateComposer.groovy`: dados novos antes de `VARIABLES`; despacho e handlers depois de `SNIPPETS`; footer depois do handler.
- Atualizar `body-11-footer.groovy` para imprimir o relatório produzido pelo handler.
- Atualizar o `PostProcessorHarness` para incluir os bodies de dados no `BODY_FILES`, referenciar os bodies de despacho/handlers no caminho de execução completa e aceitar `startDir` na descoberta do pai.
- Atualizar `CoverageRegistryTest`: resolver o alias `module_type` → `moduleType` no `flagOf`; as três variables derivadas entram em `NON_FLAG_ASSETS` com justificativa; a contagem vai a 64 (19/23/4/18).
- Atualizar o README para 64 fragmentos e a composição 19 `body/` + 23 `variables/` + 4 `generators/` + 18 `snippets/`.
- Criar `ModuleTypeDispatchTest` e ligá-lo ao runner: default, quatro reservados, valor desconhecido, stub do filho e ordem do relatório.

**Regras do despacho**:

- `domain-root` (ou propriedade ausente/vazia) executa o fluxo normal e o handler do root.
- `domain-child` executa o stub e aborta com `MOD-10` nesta fase.
- `maven-root`, `maven-child`, `microservice-root` e `microservice-child` abortam com `ERRO [<valor>] MOD-10`.
- Valor fora da lista aborta com `ERRO [<valor>] MOD-11` e lista os valores permitidos.

**Dados, contratos e quickstart**:

- Data model: “Execução protegida” (estado inicial) e “Relatório final”.
- Contrato: `contracts/module-type-catalog.md` (despacho e erros).
- Quickstart: Q2.

**Testes e verificação**:

- `ModuleTypeDispatchTest` cobre default, quatro reservados, desconhecido e stub.
- `PostProcessorPipelineTest`, `ComposerTest`, `BodyVariablesTest` e `CoverageRegistryTest` passam.
- `ReadmeConsistencyTest` passa com 64 fragmentos.
- O texto composto cita o snippet de aborto e o relatório sai depois do handler.

**Aceite**:

- A suíte de handlers cobre o default, os quatro reservados e o valor desconhecido.
- O texto composto cita o snippet de aborto.
- O relatório é impresso depois do handler.
- `CoverageRegistryTest` e `ReadmeConsistencyTest` passam com 64; `PostProcessorPipelineTest` continua verde.

**Fica para a fase seguinte**: a implementação real do `domain-child`, com sandbox, cópia, rollback e limpeza.

### Fase 3 — Domínio-filho com sandbox, cópia seletiva e limpeza

**Objetivo**: o `domain-child` nasce em um sandbox e copia para o projeto pai apenas o domínio, com proteção contra interrupção, conflito e cópia parcial.

**Depende de**: Fase 2.

**Mudanças**:

- Criar seis snippets com as funções do fluxo:
  - `snippet-22-module-child-parent.groovy`: busca o primeiro `pom.xml` acima do destino, valida `edaModuleType`, `groupId`, `artifactId`, `version`, `spring-boot-starter-test`, H2 e `enable_folder_src_test_java`; aborta com `MOD-01`, `MOD-02`, `MOD-03` ou `MOD-12`.
  - `snippet-23-module-child-sandbox.groovy`: valida caminho canônico, prefixo `archetype-sandbox-`, pai dentro de `java.io.tmpdir` e árvore obrigatória; aborta com `MOD-05` ou `MOD-12`.
  - `snippet-24-module-child-lock.groovy`: adquire e libera o lock; aborta com `MOD-07`/`MOD-08` e preserva o lock de outra execução.
  - `snippet-25-module-child-journal.groovy`: grava e lê o journal; journal órfão aborta com `MOD-08`; fornece a lista para rollback.
  - `snippet-26-module-child-copy.groovy`: copia a árvore do domínio, chama os dois generators para as duas árvores de teste e o contrato, confere o hash, aborta com `MOD-04`/`MOD-06` e dispara rollback em falha.
  - `snippet-27-module-child-cleanup.groovy`: remove o sandbox somente quando o caminho é seguro; falha de limpeza aborta com `MOD-09`.
- Criar dois generators:
  - `generator-05-module-child-test-trees.groovy`: define a função que copia as duas árvores de teste (`src/test/java` e `src/test/resources`) para o destino do pai.
  - `generator-06-module-child-contract.groovy`: define a função que copia o contrato para o destino do pai.
- Os generators novos definem funções; eles não executam no topo do script. O handler do filho chama as funções depois da validação do pai, do sandbox, do lock e do journal.
- Atualizar `body-19-module-reserved-handlers.groovy`: o handler do filho chama as seis funções e deixa de ser stub.
- Atualizar `body-09`, `body-15` e `body-16` para expor os caminhos, as inclusões e o sandbox usados pelas funções.
- Atualizar as contagens para 72 fragmentos (19/23/6/24): +6 snippets e +2 generators.
- Criar `DomainChildFlowTest` e ligá-lo ao runner; cobrir os oito códigos ativos: `MOD-01`, `MOD-02`, `MOD-04`, `MOD-05`, `MOD-07`, `MOD-08`, `MOD-09` e `MOD-12`.
- Atualizar `CoverageRegistryTest` para os oito códigos ativos e o README para 72.

**Regras do fluxo**:

- O pai é o primeiro `pom.xml` encontrado acima do destino; se não for `domain-root`, aborta com `MOD-02` sem continuar subindo.
- O sandbox é o `outputDirectory` do Maven; o pai do sandbox é o `agent_temp_root` e `java.io.tmpdir` é a segunda trava.
- A cópia só inclui domínio, `src/test/java`, `src/test/resources` e contrato; `pom.xml`, `ApiStarter.java` e `config/**` ficam fora.
- O lock e o journal ficam no pai; o lock só é removido pela execução que o criou.
- Qualquer falha de cópia ou ajuste executa rollback e deixa o pai no estado anterior.

**Dados, contratos e quickstart**:

- Data model: “Projeto pai”, “Sandbox” e “Execução protegida”.
- Contrato: `contracts/domain-child-delivery.md`.
- Quickstart: Q3.

**Testes e verificação**:

- `DomainChildFlowTest` cobre caminho feliz, os oito códigos exigidos e as guardas `MOD-03` e `MOD-06`.
- As duas árvores de teste e o contrato existem no pai após o caminho feliz.
- O sandbox válido é removido mesmo em aborto; o inválido não é tocado.
- O pai fica inalterado em todo aborto; o lock alheio é preservado.
- `CoverageRegistryTest` vê os oito ativos; o README conta 72.

**Aceite**:

- A suíte do filho passa e cobre os oito códigos.
- As duas árvores de teste existem.
- O sandbox é removido somente quando o caminho é seguro.
- O lock de outra execução é preservado.
- Journal órfão aborta com mensagem.
- `CoverageRegistryTest` vê os oito ativos e o README conta 72.

**Fica para a fase seguinte**: o ajuste de pacote e contrato e o relatório final.

### Fase 4 — Pacote, contrato e relatório do domínio-filho

**Objetivo**: o código copiado assume o pacote do pai, o contrato fica namespaced e o relatório final explica o que ainda é manual.

**Depende de**: Fase 3.

**Mudanças**:

- Criar `generator-07-module-child-package-rewrite.groovy`: define a função que reescreve `package` e `import` de todos os `.java` copiados quando o pacote do sandbox difere do `<groupId>` do pai; falha dispara rollback.
- Criar `generator-08-module-child-contract-package.groovy`: define a função que grava o contrato em `src/test/resources/contracts/<domínio>/contract.json` e reescreve o campo `package` para o pacote do pai; `<domínio>` é o `entity_package_name`. O contrato antigo de `src/test/resources/contracts/contract.json` é removido depois da reescrita.
- Os dois generators novos definem funções chamadas pelo handler do filho, depois da cópia.
- Atualizar `body-18`/`body-19` para o relatório final com alvos, número de arquivos, contrato, sandbox, lock e journal removidos.
- Incluir no relatório os passos manuais: classe de inicialização do root, pom do pai, conexão manual de rotas e beans, schema do banco, `mvn test` no pai e regeneração de raízes antigas.
- Atualizar `ContractJson.CONTRACT_RESOURCE` no código gerado para `/contracts/<domínio>/contract.json`.
- Atualizar as contagens para 74 fragmentos (19/23/8/24): +2 generators.
- Criar `DomainChildContractTest` e ligá-lo ao runner; cobrir as 21 classes, o caminho do contrato, o `package` do contrato e a falha injetada no ajuste.
- Atualizar `CoverageRegistryTest` e `ReadmeConsistencyTest` para 74.

**Dados, contratos e quickstart**:

- Data model: “Contrato” e “Relatório final”.
- Contrato: `contracts/domain-child-delivery.md` (pacote, contrato e relatório).
- Quickstart: Q4.

**Testes e verificação**:

- Nenhum `.java` copiado mantém o pacote do sandbox.
- O contrato está em `contracts/<domínio>/contract.json` com o `package` do pai.
- As 21 classes aparecem nas duas árvores.
- Uma falha injetada no ajuste remove os alvos e restaura o pai.
- `CoverageRegistryTest` e `ReadmeConsistencyTest` passam com 74.

**Aceite**:

- A suíte de contrato passa.
- O relatório contém os tokens de alvos, testes, contrato, arquivos, sandbox e lock/journal.
- A falha injetada no ajuste dispara rollback.
- `CoverageRegistryTest` e `ReadmeConsistencyTest` passam com 74.

**Fica para a fase seguinte**: o procedimento empacotado e a documentação pública.

### Fase 5 — Procedimento de inferência e geração por tipo

**Objetivo**: o procedimento empacotado infere o tipo pelo contexto do destino, valida os valores antes do Maven, monta o comando com as coordenadas do pai, executa o filho a partir da raiz do pai e verifica o resultado com relatório próprio.

**Depende de**: Fase 4.

**Mudanças**:

- Atualizar `02-procedimento-do-agente/03-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md`: ramificação `domain-root`/`domain-child`, `moduleType` nos parâmetros nativos e no destino, exigência do diretório do pai.
- Atualizar `02-procedimento-do-agente/04-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md`: `-DmoduleType` e coordenadas do pai.
- Atualizar `02-procedimento-do-agente/05-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md`: executar o filho a partir da raiz do pai; `projectRoot`; abortar com `MOD-01` se o diretório não for o pai.
- Atualizar `02-procedimento-do-agente/06-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md`: verificação do filho com `mvn -q test-compile`; root mantém `mvn clean compile`.
- Atualizar `02-procedimento-do-agente/07-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md`: relatório do filho e passos manuais.
- Atualizar `03-regras-de-formacao-do-contrato/07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md`: `moduleType` na precedência e na allowlist de inferência.
- Atualizar `03-regras-de-formacao-do-contrato/08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md`: linha nova na tabela crítica.
- Atualizar `03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md`: caminho namespaced do contrato.
- Atualizar `CatalogSyncContractTest` para a décima linha crítica (`moduleType`): 3 linhas literais e 7 descritivas.
- Atualizar `ProcedureContractTest` para os tokens novos e `HardStopContractTest` para manter os 18 códigos.
- Preservar os 29 arquivos (23 Markdown e 6 JSON na distribuição 2/7/10/6/4).

**Dados, contratos e quickstart**:

- Data model: “Procedimento empacotado”.
- Contrato: `contracts/procedure-contract.md`.
- Quickstart: Q5.

**Testes e verificação**:

- `ProcedureContractTest` passa com `moduleType`, os seis valores, `archetype-sandbox-`, `edaModuleType`, `contracts/<domínio>/contract.json`, o `package` do contrato, `-DmoduleType`, `mvn -q test-compile` e `spring-boot-starter-test`/H2.
- `HardStopContractTest` mantém os 18 códigos.
- A contagem do procedimento continua 29 (23 Markdown, 6 JSON, 2/7/10/6/4).

**Aceite**:

- O `ProcedureContractTest` passa com os tokens novos.
- O `02/05` contém `domain-child` e `projectRoot`.
- O `03/07` cita `moduleType` na precedência.
- O `03/08` cita `moduleType` na tabela crítica.
- O `02/07` cita o filho e `mvn -q test-compile`.
- O root mantém `mvn clean compile`.

**Fica para a fase seguinte**: o contrato público no README e os cenários manuais de aceite.

### Fase 6 — Contrato público e aceite ponta a ponta

**Objetivo**: a documentação pública descreve a modulação e os cenários E e F provam o fluxo completo e os abortos.

**Depende de**: Fase 5.

**Mudanças**:

- Criar a seção “Modulação de Domínio” no README com os seis valores, o marcador do pai, o sandbox, as quatro inclusões, o contrato namespaced, o rollback, o lock, o journal, os tipos reservados, a conexão manual, o schema do banco e a exigência de testes no pai.
- Publicar as contagens: 30 flags, 45 entidades, 74 fragmentos (19/23/8/24), 15 filesets, 96 templates e 29 arquivos de procedimento.
- Adicionar a linha `moduleType` na tabela de flags e a aresta `edaModuleType do pai → moduleType → targetDir` no grafo.
- Adicionar os cenários E (raiz + filho + `mvn -q test` no pai) e F (cinco abortos: `MOD-01`, `MOD-04`, `MOD-10`, `MOD-11` e `MOD-12`).
- Atualizar os checks do `ReadmeConsistencyTest`.
- Corrigir o texto da allowlist de inferência no README.

**Dados, contratos e quickstart**:

- Data model: “Relatório final” e “Procedimento empacotado”.
- Contratos: os três contratos da feature.
- Quickstart: Q6 e bateria completa.

**Testes e verificação**:

- A seção existe e cita os seis valores e os tokens da modulação.
- As contagens do README batem com o catálogo e o pós-processador.
- O cenário E passa com o `mvn -q test` do pai verde.
- O cenário F reproduz `MOD-01`, `MOD-04`, `MOD-10`, `MOD-11` e `MOD-12` sem alterar o pai.
- A busca pelo texto antigo da allowlist fica vazia.

**Aceite**:

- O README publica os seis valores e os tokens da modulação.
- O cenário E é executado e o `mvn -q test` do pai passa.
- O cenário F reproduz as cinco mensagens.
- O `ReadmeConsistencyTest` está verde.

**Fica para a fase seguinte**: nada; a implementação dos tipos Maven e microservice continua fora do escopo.

## Riscos e Mitigação

| Risco | Efeito | Mitigação |
|---|---|---|
| Cópia parcial no pai | Projeto quebrado e difícil de limpar | Journal, hash e rollback na mesma execução; teste com falha injetada. |
| Pai errado (primeiro `pom.xml` não é `domain-root`) | Domínio copiado para o lugar errado | Abortar com `MOD-02` sem continuar subindo; teste com pai aninhado. |
| Sandbox apagado por engano | Perda de arquivo fora do sandbox | Caminho canônico, prefixo, pai em `java.io.tmpdir` e recusa de raiz/home/projeto; `MOD-05`/`MOD-09`. |
| Lock de outra execução removido | Duas execuções concorrentes | Lock com dono; só o dono remove; teste de lock alheio. |
| Contagens divergentes | `CoverageRegistryTest` e `ReadmeConsistencyTest` falham | Atualizar as contagens na mesma fase em que os arquivos entram. |
| Procedimento ou README desatualizado | Operador segue instrução antiga | `ProcedureContractTest`, `HardStopContractTest` e `ReadmeConsistencyTest` como gates. |

## Complexity Tracking

> Sem violações constitucionais que exijam justificativa.

| Violation | Why Needed | Simpler Alternative Rejected Because |
|-----------|------------|-------------------------------------|
| — | — | — |

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| moduleType | Nome da opção que escolhe o tipo de módulo. | Resumo |
| Flag | Opção de configuração passada na linha de comando. | Resumo |
| domain-root | Módulo raiz de um domínio. | Resumo |
| domain-child | Módulo de domínio que nasce dentro de um root. | Resumo |
| Sandbox | Pasta temporária isolada onde o módulo nasce antes da cópia. | Resumo |
| Lock | Arquivo que impede duas execuções ao mesmo tempo. | Resumo |
| Journal | Registro em disco do que a execução criou, usado para desfazer. | Resumo |
| Rollback | Ato de desfazer o que a execução criou. | Resumo |
| Contrato | Arquivo JSON que descreve a entidade e os campos. | Resumo |
| JSON | Formato de texto para troca de dados. | Resumo |
| Java | Linguagem de programação. | Contexto técnico |
| JDK | Kit de desenvolvimento Java. | Contexto técnico |
| Groovy | Linguagem de script que roda dentro do Maven. | Contexto técnico |
| JUnit | Biblioteca de testes Java. | Contexto técnico |
| Maven | Ferramenta que compila e empacota projetos Java. | Contexto técnico |
| Pom | Arquivo de configuração do Maven. | Contexto técnico |
| Spring Boot | Estrutura que monta aplicações Java com pouca configuração. | Contexto técnico |
| Velocity | Motor de templates que preenche os espaços em branco dos modelos. | Contexto técnico |
| XML | Formato de texto com marcadores. | Contexto técnico |
| CI | Integração contínua: robô que roda o build a cada mudança. | Contexto técnico |
| H2 | Banco de dados em memória. | Contexto técnico |
| API | Interface que outros programas usam para conversar com o sistema. | Contexto técnico |
| OOP | Programação orientada a objetos. | Contexto técnico |
| Archetype | Modelo que gera um projeto completo a partir de um molde. | Resumo |
| Fixture | Cenário de geração usado nos testes de integração. | Contexto técnico |
| Template | Modelo de arquivo com espaços a preencher. | Estrutura |
| Metadados | Dados que descrevem a estrutura do projeto. | Contexto técnico |
| Pós-processador | Script que roda depois da geração e ajusta os arquivos. | Contexto técnico |
| Procedimento empacotado | Conjunto de instruções que o agente de IA segue. | Resumo |
| Constitution | Documento de princípios e governança do projeto. | Contexto técnico |
| Hash | Resumo digital do conteúdo de um arquivo. | Resumo |
| Entidade | Cada propriedade ou fileset declarado no catálogo. | Resumo |
| Fileset | Conjunto de arquivos que o archetype copia de uma vez. | Resumo |
| Fragmento | Pedaço de script que o compositor junta no pós-processador. | Faseamento |
| Fase | Fatia implementável, testável e demonstrável do use case. | Faseamento |
| MVP | Menor fatia que entrega valor de ponta a ponta. | Faseamento |
| Contrato público | Promessa que o README e o procedimento fazem ao operador. | Fase 6 |
| plan.md | Arquivo do plano técnico. | Estrutura |
| research.md | Registro das decisões e dúvidas resolvidas. | Phase 0 |
| data-model.md | Modelo de dados do plano. | Phase 1 |
| contracts/ | Pasta de contratos do plano. | Phase 1 |
| quickstart.md | Guia rápido de validação. | Phase 1 |