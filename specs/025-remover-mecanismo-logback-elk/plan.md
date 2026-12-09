# Implementation Plan: Remoção do Suporte Logback/ELK do Archetype

**Branch**: `025-remover-mecanismo-logback-elk` | **Date**: 2026-12-09 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `specs/025-remover-mecanismo-logback-elk/spec.md`

## Summary

Remover por completo o suporte a Logback/ELK do archetype: 12 artefatos da árvore gerada, cinco flags do catálogo, cinco fragmentos de variables, dois snippets, dois fragmentos de body, dependências do pom gerado, duas fixtures exclusivas e as menções na documentação. O resultado tem 29 flags, 15 filesets, 52 fragmentos (12/19/4/17), 96 templates e 24 fixtures. O tema log passa a constar apenas como trabalho futuro, e a constitution avança de 1.1.0 para 1.2.0.

## Technical Context

**Language/Version**: Java 17 no build (JDK 21 no CI); Groovy 4.0.28 nos scripts; JUnit 4.13.2 nos testes. Fonte: `pom.xml`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`.

**Primary Dependencies**: `spring-boot-starter-parent` 4.0.0 nos módulos gerados; `velocity-engine-core` 2.4.1 e `groovy-json` 4.0.28 em escopo de teste; `maven-archetype-plugin` 3.4.1; `xml-maven-plugin` 1.2.1; `groovy-maven-plugin` 2.1.1. Fonte: `pom.xml`.

**Storage**: sistema de arquivos; o archetype não usa banco. As fixtures geram projetos de teste e o pós-processador manipula a árvore de arquivos. Fonte: `pom.xml` e `src/main/resources`.

**Testing**: suítes Groovy na fase `test`; fixtures de integração na fase `integration-test`; JUnit 4.13.2 em escopo de teste; não há lint local. Fontes: `pom.xml`, `.github/workflows/ci.yml`, `README.md`.

**Target Platform**: Windows, Linux e macOS; CI em `windows-latest` com JDK 21. Fonte: `.github/workflows/ci.yml`.

**Project Type**: Maven Archetype (`packaging=maven-archetype`) que gera módulos de API Spring Boot. Fonte: `pom.xml`.

**Performance Goals**: nenhuma meta global; a constitution exige prova para qualquer limite de desempenho. Fonte: `.specify/memory/constitution.md`.

**Constraints**: capacidade opcional atrás de flag; nomenclatura fixa dos artefatos de extensão; contagens guardadas por testes; documentação histórica fora do escopo; credenciais fora do repositório; build e suítes verdes. Fonte: `.specify/memory/constitution.md` e a spec.

**Scale/Scope**: um repositório; após a feature, 29 flags, 15 filesets, 52 fragmentos, 96 templates e 24 fixtures; o procedimento empacotado mantém 29 arquivos. Fonte: a spec e o README.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio | Verificação | Status |
|---|---|---|
| I. Modularidade por Chave de Ativação | A feature remove uma capacidade e sua flag; não adiciona capacidade incondicional. | ✅ PASS |
| II. Convenção Fixa de Nomenclatura | Os 15 filesets são renumerados dentro do padrão `fileset-NN-*`; não há include morto. | ✅ PASS |
| III. Pacote por Funcionalidade | Não altera pacotes do código Java gerado. | ✅ N/A |
| IV. Binding Duplo de Configuração | Não altera o sistema de binding. | ✅ N/A |
| V. Credenciais Nunca no Repositório | Não cria nem move credenciais; apenas remove referências de ELK. | ✅ PASS |
| VI. Validar Antes de Culpar o Código | A validação usa instalação limpa e build completo antes de diagnosticar. | ✅ PASS |
| Technology Stack & Constraints | Logback/ELK saem da stack atual; a emenda 1.1.0 → 1.2.0 antecede as fases de remoção (Foundational). | ✅ PASS com emenda planejada |
| Governance | A emenda será registrada no relatório de impacto; o mantenedor único aprova. | ✅ PASS |

Sem violações a justificar. Complexity Tracking fica vazio.

**Re-check pós-design (Phase 1)**: ✅ PASS. `research.md`, `data-model.md`, `contracts/catalog-contract.md` e `quickstart.md` mantêm os seis princípios e a emenda 1.1.0 → 1.2.0; nenhuma violação nova.

## Project Structure

### Documentation (this feature)

```text
specs/025-remover-mecanismo-logback-elk/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
│   └── catalog-contract.md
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
│       │   │   └── archetype_metadata_filesets/
│       │   └── archetype_post_generate_{body,variables,generators,snippets}/
│       ├── archetype-resources/
│       │   ├── src/main/resources/
│       │   ├── src/test/resources/
│       │   └── docker/
│       └── llm-maven-flags-inference/
└── test/
    ├── archetype-post-generate/
    ├── groovy/run-archetype-post-generate-tests.groovy
    └── resources/projects/
```

**Structure Decision**: manter a estrutura existente de archetype Maven em três slots (metadata XML, `archetype-resources/` e pós-processador Groovy). A feature é uma remoção, não uma reorganização: os arquivos saem dos diretórios atuais, os filesets são renumerados e as suítes/fixtures são ajustadas no lugar.

## Faseamento

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Artefatos Logback/ELK fora da árvore gerada | US1 | P1 | — | Suítes de fileset/template e fixtures |
| Fase 2 | Flags e pós-processamento de log removidos | US2 | P2 | Fase 1 | Suítes de catálogo/pós-processador e fixtures |
| Fase 3 | Matriz de fixtures sem resíduos | US3 | P3 | Fase 2 | `FixturesMatrixTest` |
| Fase 4 | README técnico reconciliado | US4 | P4 | Fase 2 | `ReadmeConsistencyTest` |
| Fase 5 | Roadmap e log futuro | US5 | P5 | Fase 2 | Build completo e verificação da constitution |

## Phase 0 — Research

Ver `research.md`. Não há `[NEEDS CLARIFICATION]`; as decisões são: remover artefatos físicos primeiro, tratar a Fase 2 como bloco atômico, renumerar filesets, manter `full` sem as cinco flags, reconciliar contagens e deixar documentação histórica intacta.

## Phase 1 — Design & Contracts

- `data-model.md`: entidades Catálogo, Fileset, Fragmento, Fixture, Módulo Gerado e Documentação, com regras de contagem e relações.
- `contracts/catalog-contract.md`: contrato externo do catálogo pós-remoção (29 flags, 15 filesets, sequência `01`–`15`, módulo sem Logback/ELK).
- `quickstart.md`: cenários de validação por fase e bateria completa.

## Plano Técnico por Fase

### Foundational — Emenda da constitution

**Objetivo**: emendar `.specify/memory/constitution.md` antes de qualquer remoção de Logback/ELK.

**Mudança**: retirar Logback/ELK da stack atual, registrar o Sync Impact Report e avançar 1.1.0 → 1.2.0.

**Verificação**: `**Version**: 1.2.0` e a stack sem Logback/ELK.

### Fase 1 — Artefatos Logback/ELK fora da árvore gerada

**Objetivo**: remover os artefatos físicos e o wiring de filesets/fixtures que os sustentam.

**Mudanças**:
- Apagar `logback-spring.xml`, `logback-test.xml`, os sete XML de `logback-spring-config/`, os dois arquivos de `ELK/logstash_config/` e `docker/elk-compose.yml`.
- Remover `COPY ELK` do `api_Dockerfile`, a rede `api-elk-net` e o include `elk-compose.yml` dos composes.
- Apagar os filesets 01 e 07; remover os includes de Logback de `fileset-11` e `fileset-16`; renomear os 15 filesets restantes para `01`–`15` e atualizar ENTITYs, paths e refs.
- Apagar as fixtures `logback-console-granular/` e `logback-no-elk/`; ajustar `FixturesMatrixTest` e `EntityContractLombokParityTest` (26 → 24).
- Remover as asserções de ausência de Logback/ELK de `minimal`, `defaults-only` e `basic`.
- Atualizar as contagens de filesets/templates em `FilesetConsistencyTest`, `CatalogSyncContractTest`, `DestinationContractTest` e `FileRenameContractTest`; remover as expectativas de `logback-spring.xml` em `TemplateGuardSemanticsTest`.
- Atualizar `README.md:233` de 17 para 15 arquivos de filesets, para manter `ReadmeConsistencyTest` 2.2 verde já na Fase 1.
- Remover Log Management/ELK/Kibana/Advanced Logging do `archetype-resources/README.md`.

**Verificação**: `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B clean integration-test`; 96 arquivos em `archetype-resources`, 15 filesets contíguos, 24 fixtures; `ReadmeConsistencyTest` 2.2 verde.

### Fase 2 — Flags e pós-processamento de log removidos

**Objetivo**: remover as cinco flags, os fragmentos que as leem e o código que poda log.

**Mudanças**:
- Apagar `property-11`, `property-28`, `property-29`, `property-30`, `property-31` e as ENTITYs/refs no `archetype-metadata.xml`.
- Apagar `variables-11`, `variables-28`, `variables-29`, `variables-30`, `variables-31`.
- Apagar `snippet-13`, `snippet-17`, `SnippetCpanelTest` e `SnippetLogbackTest`; remover as linhas do runner.
- Apagar `body-08` e `body-15`; remover `rootELKFolder` de `body-05`; ajustar `SECTIONS`, `PostProcessorHarness`, `ComposerTest`, `BodyVariablesTest` e `BodyFunctionsTest`.
- Remover as dependências `logstash-logback-encoder` e `janino` do template de `pom.xml`.
- Remover as cinco flags da assinatura de `full/archetype.properties`.
- Atualizar `MetadataContractTest`, `BuildArtifactsTest`, `CatalogFragmentContractTest`, `CatalogSyncContractTest`, `DestinationContractTest`, `FileRenameContractTest`, `SnippetAbsentPropertyTest`, `PostProcessorPipelineTest` e `ProcedureContractTest`; atualizar as contagens no README.

**Atomicidade**: a fase é um bloco fechado; os testes rodam ao fim, nunca entre itens. A ordem consumidores → catálogo é de segurança, não de causa.

**Verificação**: 29 flags, 29 `<requiredProperty>`, 52 fragmentos (12/19/4/17), 17 snippets, sem dependências Logback no pom gerado.

### Fase 3 — Matriz de fixtures sem resíduos

**Objetivo**: remover as cinco flags inertes das fixtures e do índice.

**Mudanças**:
- Remover as cinco linhas de flags de 19 `archetype.properties`.
- Remover as cinco flags da linha de `full/` em `src/test/resources/projects/README.md`.

**Verificação**: busca vazia por `logback|elk|ELK` nos `archetype.properties` e no índice; `FixturesMatrixTest` passa.

### Fase 4 — README técnico reconciliado

**Objetivo**: alinhar contagens, exemplos e seções técnicas.

**Mudanças**:
- Atualizar 34→29 flags, 17→15 filesets, 51→44 entities, 14→12 bodies, 24→19 variables, 19→17 snippets, 61→52 fragmentos.
- Atualizar a lista de lacunas do catálogo e os exemplos de filesets/variables/snippets.
- Remover as flags Logback/ELK da tabela de camadas, da seção 8 de observabilidade e do grafo de dependências; remover o bullet de Logback da testabilidade.

**Verificação**: `Select-String` da faixa técnica sem termos Logback/ELK; `ReadmeConsistencyTest` passa, incluindo o check 2.6 da contagem de templates.

### Fase 5 — Roadmap e log futuro

**Objetivo**: registrar o log apenas como futuro e confirmar a constitution já emendada.

**Mudanças**:
- Remover o bloco `- [x] Log` das tarefas concluídas.
- Substituir o bloco `11. Log` por `11. Log (futuro - não implementado)`, sem o fluxo ELK.
- Apagar `assets/log-scale.png`.
- Confirmar a constitution já emendada em 1.2.0.

**Verificação**: busca vazia por `[x] Log`, `Fluxo do ELK` e `log-scale`; constitution em 1.2.0; `mvn -B clean install` passa.

## Complexity Tracking

> Sem violações constitucionais que exijam justificativa.
