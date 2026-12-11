# Implementation Plan: Individualização da Modulação no Pré-Processamento

**Branch**: `027-separando-responsabilidade-de-modulacao-no-pre-processamento` | **Date**: 2026-12-11 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/spec.md`

## Summary

Criar um prompt dedicado que resolve o sistema de módulo (`moduleType`), o projeto pai, o `targetDomainDir` e o sandbox, entregando o estado `modulo_resolvido` para os prompts seguintes. O prompt entra na posição 7 da ordem canônica, o que exige renumerar os atuais `02/03` a `02/07` e atualizar o mapa, os testes de contrato e o README. O comportamento de `moduleType`, o pós-processador, o catálogo e os templates de contrato não mudam.

## Technical Context

**Language/Version**: Java 17 no build; JDK 21 no CI; Groovy 4.0.28 nos scripts; JUnit 4.13.2 nos testes. Fonte: `pom.xml`, `.github/workflows/ci.yml`.

**Primary Dependencies**: `velocity-engine-core` 2.4.1; `groovy-json` 4.0.28; `maven-archetype-plugin` 3.4.1; `xml-maven-plugin` 1.2.1; `groovy-maven-plugin` 2.1.1; `groovy-xml` 4.0.28; `spring-boot-starter-parent` 4.0.0 nos módulos gerados. Fonte: `pom.xml`.

**Storage**: sistema de arquivos; o archetype não usa banco. Fonte: `pom.xml`, `src/main/resources`.

**Testing**: suítes Groovy na fase `test` via `run-archetype-post-generate-tests.groovy`; fixtures de integração na fase `integration-test`; JUnit 4.13.2; não há lint local. Fonte: `pom.xml`, `.github/workflows/ci.yml`, `README.md`.

**Target Platform**: Windows, Linux e macOS; CI em `windows-latest` com JDK 21. Fonte: `.github/workflows/ci.yml`.

**Project Type**: Maven Archetype (`packaging=maven-archetype`) que gera módulos de API Spring Boot. Fonte: `pom.xml`, `README.md`.

**Performance Goals**: nenhuma meta global; a constitution exige prova para qualquer limite de desempenho. Fonte: `.specify/memory/constitution.md`.

**Constraints**: procedimento empacotado é a fonte da verdade; contagens guardadas por testes; `moduleType` não muda; 9 suítes vermelhas pré-existentes não podem piorar; não alterar pós-processador, catálogo ou templates de contrato. Fonte: spec e constitution.

**Scale/Scope**: um repositório; o procedimento vai de 29 para 30 arquivos (24 Markdown e 6 JSON), de 19 para 20 documentos e de 2/7/10/6/4 para 2/8/10/6/4; o README tem cerca de 3.500 linhas. Fonte: `README.md`, `src/main/resources/llm-maven-flags-inference`, spec.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio | Aplicação | Status |
|---|---|---|
| I. Modularidade por chave de ativação | A feature não adiciona capacidade opcional; `moduleType` e as flags continuam iguais. | PASS |
| II. Convenção fixa de nomenclatura | O novo prompt usa `NN-<descrição>.md` e a numeração por pasta é preservada. | PASS |
| III. Pacote por funcionalidade | Não há código Java gerado por esta feature. | N/A |
| IV. Binding duplo de configuração | Não há propriedade de configuração nova. | N/A |
| V. Credenciais fora do repositório | Nenhuma credencial é criada ou exposta. | PASS |
| VI. Validar antes de culpar o código | Não há mudança no scaffolding; a validação usa a instalação limpa já prevista. | N/A |

Nenhuma violação; o `Complexity Tracking` fica sem linhas.

## Project Structure

### Documentation (this feature)

```text
specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/
├── plan.md              # This file (/speckit.plan command output)
├── research.md          # Phase 0 output (/speckit.plan command)
├── data-model.md        # Phase 1 output (/speckit.plan command)
├── quickstart.md        # Phase 1 output (/speckit.plan command)
├── contracts/           # Phase 1 output (/speckit.plan command)
└── tasks.md             # Phase 2 output (/speckit.tasks command - NOT created by /speckit.plan)
```

### Source Code (repository root)

```text
src/main/resources/llm-maven-flags-inference/
├── 01-inicializacao/                          # 2 arquivos
├── 02-procedimento-do-agente/                 # 7 → 8 arquivos
├── 03-regras-de-formacao-do-contrato/         # 10 arquivos
├── 04-templates-de-contrato/                  # 6 arquivos JSON
└── 05-referencias-normativas-do-procedimento/ # 4 arquivos

src/test/archetype-post-generate/
├── ProcedureContractTest.groovy               # inventário, ordem e distribuição
├── ReadmeConsistencyTest.groovy               # contagens publicadas no README
└── ...                                        # demais suítes (sem alteração)

README.md                                      # documentação pública
```

**Structure Decision**: manter a estrutura existente. O novo prompt entra em `02-procedimento-do-agente/` como `03-`, e os atuais `03-` a `07-` passam a `04-` a `08-`; a ordem por nome de arquivo continua sendo a ordem de execução. Nenhuma pasta ou arquivo de código novo é criado.

## Faseamento

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Procedimento com dono único de modulação e build no estado da base | US1 | P1 | — | Atualizar suítes existentes |
| Fase 2 | README: estrutura, linha do tempo e glossário | US2 | P2 | Fase 1 | Não informado |
| Fase 3 | README: pasta de prompts e seção de modulação | US3 | P3 | Fase 2 | Atualizar suítes existentes |
| Fase 4 | README: flags, allowlist e grafo | US4 | P4 | Fase 3 | Não informado |
| Fase 5 | README: build e sanity check | US5 | P5 | Fase 4 | Não informado |

## Plano técnico por fase

### Fase 1 — Procedimento com dono único de modulação

- Criar `02-procedimento-do-agente/03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md`, com os cinco campos de cabeçalho: `Sequência`, `Entradas`, `Entrega`, `Paradas` e `Referências normativas`.
- Entradas do novo prompt: `spec_validada` e `destino_validado`; entrega: `modulo_resolvido` com tipo, projeto pai, `targetDomainDir`, sandbox e `output_directory`.
- Renumerar `02/03` a `02/07` para `02/04` a `02/08` e corrigir `Sequência` e referências cruzadas nos 10 arquivos que citam esses caminhos.
- Atualizar o mapa `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`: 30 arquivos, 24 Markdown, 6 JSON, 20 documentos, distribuição 2/8/10/6/4 e nova entrada 7.
- Atualizar `05-referencias-normativas-do-procedimento/03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md` (29 → 30 caminhos).
- Ajustar `02/04` (coordenadas) para consumir `modulo_resolvido` e manter apenas a mecânica de `outputDirectory`.
- Ajustar `02/05`, `02/06`, `02/07` e `02/08` para referenciar `modulo_resolvido` sem repetir a regra.
- Atualizar `ProcedureContractTest.groovy` (17 → 18 prompts; distribuição 2/8/10/6/4) e `ReadmeConsistencyTest.groovy` (29/23/6 → 30/24/6; distribuição).
- Não alterar gates, `moduleType`, pós-processador, catálogo ou templates.

### Fase 2 — README: estrutura, linha do tempo e glossário

- Atualizar o diagrama da cadeia de prompts: 30 arquivos, 24 Markdown, 6 JSON, distribuição 2/8/10/6/4.
- Atualizar a lista da ordem global para 20 documentos, inserindo o novo prompt como item 7 e deslocando os seguintes.
- Atualizar a tabela-resumo e o glossário com a entrada do novo prompt.

### Fase 3 — README: pasta de prompts e seção de modulação

- Descrever a pasta `02-procedimento-do-agente` com 8 arquivos.
- Explicar o prompt dedicado, o estado `modulo_resolvido` e a fronteira com a formação do contrato.
- Citar `targetDomainDir` e evitar duplicar a regra.

### Fase 4 — README: flags, allowlist e grafo

- Atualizar a seção da flag `moduleType` para declarar a resolução e a dependência do contexto.
- Corrigir a nota de derivação de `entity_name` para apontar a seção certa da allowlist.
- Atualizar o grafo de dependências para usar `targetDomainDir` e o prompt dedicado.

### Fase 5 — README: build e sanity check

- Atualizar as regras de build para 30 arquivos, 24 Markdown e 6 JSON.
- Atualizar o sanity check do JAR instalado para 30 arquivos.
- Remover qualquer referência antiga a 29 nesses pontos.

## Complexity Tracking

> **Fill ONLY if Constitution Check has violations that must be justified**

Nenhuma violação detectada; nenhuma justificativa necessária.