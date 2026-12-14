# Implementation Plan: Cópia seletiva do módulo filho guiada por política declarada

**Branch**: `029-monolith-modular-domain-modulation-refactoring` | **Date**: 2026-12-14 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/029-monolith-modular-domain-modulation-refactoring/spec.md`

## Summary

Refatorar a cópia seletiva do módulo filho `domain-child` para consumir uma política declarada de exclusões, avaliada a partir da raiz do sandbox. A política mantém fora `pom.xml`, qualquer `ApiStarter.java` do filho e os recursos de identidade; preserva a pasta `config/` do domínio e o contrato namespaced, que continua copiado por um passo próprio. A entrega tem quatro fases: política declarada, cópia guiada pela política, README e procedimento empacotado. Testes e documentação acompanham a mudança; hash, lock, journal e rollback permanecem iguais.

## Technical Context

**Language/Version**: Java 17 no build; JDK 21 no CI; Groovy 4.0.28 nos scripts; JUnit 4.13.2 nos testes. Fonte: `pom.xml`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`.

**Primary Dependencies**: `velocity-engine-core` 2.4.1; `groovy-json` 4.0.28; `archetype-packaging` 3.4.1; `groovy-maven-plugin` 2.1.1; `xml-maven-plugin` 1.2.1; `spring-boot-starter-parent` 4.0.0 nos módulos gerados. Fonte: `pom.xml`, `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/plan.md`.

**Storage**: sistema de arquivos; o archetype não usa banco. Fonte: `pom.xml`, `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/plan.md`.

**Testing**: suítes Groovy na fase `test` via `run-archetype-post-generate-tests.groovy`; fixtures de integração na fase `integration-test`; JUnit 4.13.2; não há lint local. Fonte: `pom.xml`, `.github/workflows/ci.yml`, `README.md`.

**Target Platform**: Windows, Linux e macOS; CI em `windows-latest` com JDK 21. Fonte: `.github/workflows/ci.yml`.

**Project Type**: Maven Archetype (`packaging=maven-archetype`) que gera módulos de API Spring Boot. Fonte: `pom.xml`, `README.md`.

**Performance Goals**: sem meta específica; a cópia é linear no número de arquivos e de padrões; a validação é funcional. Decisão registrada em [research.md](./research.md).

**Constraints**: preservar `moduleType`, o catálogo e os templates; não adicionar dependências; manter o runner Groovy e as fixtures; sem lint local; o procedimento empacotado é a fonte da verdade; sem JWT. Fonte: `spec.md`, `.specify/memory/constitution.md`.

**Scale/Scope**: uma feature de refatoração da cópia seletiva, em quatro fases, sem meta de volume. Fonte: `spec.md`.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio | Aplicação | Status |
|---|---|---|
| I. Modularidade por chave de ativação | A feature não adiciona capacidade opcional; `moduleType` e as flags continuam iguais. | PASS |
| II. Convenção fixa de nomenclatura | A feature edita fragmentos e testes existentes; não cria artefato de extensão com nome novo. | PASS |
| III. Pacote por funcionalidade | O `config/` continua dentro do domínio; nenhum código Java gerado é reorganizado por camada. | PASS |
| IV. Binding duplo de configuração externalizada | Nenhuma propriedade de configuração nova. | N/A |
| V. Credenciais nunca entram no repositório | Nenhuma credencial é criada ou exposta. | PASS |
| VI. Validar antes de culpar o código | A validação usa a instalação limpa e o runner já previstos. | PASS |
| Technology Stack & Constraints | Java 17, Maven 3.9 e as dependências atuais não mudam; nenhuma dependência nova. | PASS |

Nenhuma violação; o Complexity Tracking não tem entradas.

## Project Structure

### Documentation (this feature)

```text
specs/029-monolith-modular-domain-modulation-refactoring/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
│   └── domain-child-copy-policy.md
├── checklists/
│   └── requirements.md
├── _gen/
│   ├── speckit-gen-plan.md
│   └── speckit-gen-specify.md
└── spec.md
```

### Source Code (repository root)

```text
src/main/groovy/
└── ArchetypePostGenerateComposer.groovy

src/main/resources/META-INF/
├── archetype_post_generate_body/
│   ├── body-15-module-child-inclusions.groovy
│   └── body-19-module-reserved-handlers.groovy
├── archetype_post_generate_snippets/
│   └── snippet-26-module-child-copy.groovy
└── archetype_post_generate_generators/
    └── generator-05-module-child-test-trees.groovy

src/main/resources/archetype-resources/
└── src/main/java/__entity_package_name__/ApiStarter.java

src/main/resources/llm-maven-flags-inference/
└── 02-procedimento-do-agente/
    └── 07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md

src/test/archetype-post-generate/
├── BodyVariablesTest.groovy
├── DomainChildFlowTest.groovy
├── ProcedureContractTest.groovy
└── ReadmeConsistencyTest.groovy

src/test/groovy/
└── run-archetype-post-generate-tests.groovy

README.md
```

**Structure Decision**: manter a estrutura existente. A mudança fica nos fragmentos do pós-processador, nos testes Groovy e na documentação; nenhuma pasta de código nova é criada. O contrato de design da política fica em `contracts/domain-child-copy-policy.md`.

## Faseamento

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Política declarada de exclusões | US1 | P1 | — | Atualizar a suíte da política |
| Fase 2 | Cópia seletiva guiada pela política | US2 | P2 | Fase 1 | Atualizar a suíte do fluxo do filho |
| Fase 3 | README da modulação | US3 | P3 | Fase 2 | Atualizar a suíte de consistência do README |
| Fase 4 | Procedimento empacotado | US4 | P4 | Fase 3 | Atualizar a suíte de contrato do procedimento |

## Plano técnico por fase

### Fase 1 - Política declarada de exclusões

- Atualizar `body-15-module-child-inclusions.groovy`: nove padrões, sem `config/**`, com `**/ApiStarter.java` e os recursos de identidade de `src/test/resources` e `contracts/**`.
- Atualizar `BodyVariablesTest.groovy` para conferir os nove padrões e a ausência de `config/**`.
- Não alterar o comportamento da cópia nesta fase; a política é apenas declarada e testada.

### Fase 2 - Cópia seletiva guiada pela política

- Substituir `moduleChildHasConfigSegment` em `snippet-26-module-child-copy.groovy` pela compilação dos padrões e pela checagem do caminho relativo à raiz do sandbox.
- Ajustar `moduleChildCopyDirectory`, `moduleChildCopy`, `moduleChildCopyTestTrees` e `moduleChildCopyTestResources` para receber o sandbox e os padrões/compilados.
- Atualizar a chamada de `moduleChildCopy` em `body-19-module-reserved-handlers.groovy` para passar a lista declarada.
- Atualizar `generator-05-module-child-test-trees.groovy` para remover as listas hardcoded e usar a política.
- Atualizar `DomainChildFlowTest.groovy` para criar `ApiStarter.java` no fixture, exigir `config/` e os testes no pai e exigir o `ApiStarter.java` fora.
- Manter hash, lock, journal e rollback sem mudança.

### Fase 3 - README da modulação

- Atualizar a seção de modulação de domínio do `README.md`: duas exclusões (`pom.xml` e `**/ApiStarter.java`), rótulo "exclusões do filho" e nota de que o `config/` viaja.
- Conferir o teste de consistência do README.

### Fase 4 - Procedimento empacotado

- Atualizar a seção 4 do procedimento: o pai não recebe `pom.xml` nem `ApiStarter.java`; o `config/` viaja.
- Conferir os testes de contrato do procedimento.

## Complexity Tracking

Nenhuma violação da constitution; não há entradas a justificar.
