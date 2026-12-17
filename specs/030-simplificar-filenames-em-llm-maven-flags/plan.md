# Implementation Plan: Nomes Curtos para as Quatro Referências Normativas do Procedimento Empacotado

**Branch**: `030-simplificar-filenames-em-llm-maven-flags` | **Date**: 2026-12-16 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/030-simplificar-filenames-em-llm-maven-flags/spec.md`

## Summary

Renomear as quatro referências normativas da quinta subpasta do procedimento empacotado e atualizar todas as referências do trajeto. A abordagem é uma renomeação nominal, com substituição por token exato em cinco superfícies: 5 linhas do mapa, 18 linhas de dicionário da A2, 24 linhas de referências cruzadas em 20 arquivos, 12 linhas em 3 suítes de contrato e 28 linhas em 9 arquivos de specs. O conteúdo normativo, as contagens (30 arquivos, 24 Markdown, 6 JSON, 20 documentos e distribuição 2/8/10/6/4) e o comportamento de geração não mudam. O JAR é reinstalado sem executar as fixtures de integração.

## Technical Context

**Language/Version**: Java 17 no build; JDK 21 no CI; Groovy 4.0.28 nos scripts; JUnit 4.13.2 nos testes. Fonte: `pom.xml`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`.

**Primary Dependencies**: `velocity-engine-core` 2.4.1; `groovy-json` 4.0.28; `archetype-packaging` 3.4.1; `groovy-maven-plugin` 2.1.1; `xml-maven-plugin` 1.2.1; `spring-boot-starter-parent` 4.0.0 nos módulos gerados. Fonte: `pom.xml`, `specs/029-monolith-modular-domain-modulation-refactoring/plan.md`.

**Storage**: sistema de arquivos; o archetype não usa banco. Fonte: `pom.xml`, `specs/029-monolith-modular-domain-modulation-refactoring/plan.md`.

**Testing**: suítes Groovy na fase `test` via `run-archetype-post-generate-tests.groovy`; fixtures de integração na fase `integration-test`; JUnit 4.13.2; não há lint local. As três suítes de contrato afetadas são `BuildArtifactsTest`, `PathRenameContractTest` e `HardStopContractTest`. Fonte: `pom.xml`, `.github/workflows/ci.yml`, `README.md`, `spec.md`.

**Target Platform**: Windows, Linux e macOS; CI em `windows-latest` com JDK 21. Fonte: `.github/workflows/ci.yml`.

**Project Type**: Maven Archetype (`packaging=maven-archetype`) que gera módulos de API Spring Boot. Fonte: `pom.xml`, `README.md`.

**Performance Goals**: sem meta específica de latência ou throughput; a renomeação é nominal e linear no número de arquivos e linhas afetadas. Fonte: `spec.md`, `specs/029-monolith-modular-domain-modulation-refactoring/plan.md`.

**Constraints**: preservar `moduleType`, o catálogo e os templates; não adicionar dependências; manter o runner Groovy e as fixtures; o procedimento empacotado é a fonte da verdade; sem JWT. Nesta feature, não alterar o conteúdo normativo além dos tokens de caminho, não renomear as outras 26 unidades, não alterar o README, não editar `graphify-out/` nem `target/` e não executar as fixtures de integração. Fonte: `spec.md`, `.specify/memory/constitution.md`, `specs/029-monolith-modular-domain-modulation-refactoring/plan.md`.

**Scale/Scope**: quatro arquivos renomeados; 5 linhas do mapa; 18 linhas de dicionário da A2; 24 linhas de referências cruzadas em 20 arquivos; 12 linhas em 3 suítes de contrato; 28 linhas em 9 arquivos de specs; 30 arquivos no procedimento, 24 Markdown, 6 JSON, 20 documentos e distribuição 2/8/10/6/4. Fonte: `spec.md`.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio | Aplicação | Status |
|---|---|---|
| I. Modularidade por chave de ativação | A feature não adiciona capacidade opcional; renomeia referências e atualiza caminhos. `moduleType`, flags e catálogo permanecem iguais. | PASS |
| II. Convenção fixa de nomenclatura | As quatro referências não são artefatos de extensão do archetype; o rename preserva numeral de dois dígitos, hífen e extensão `.md`. | PASS |
| III. Pacote por funcionalidade no código gerado | Nenhum código Java gerado é criado, movido ou reorganizado. | N/A |
| IV. Binding duplo de configuração externalizada | Nenhuma propriedade de configuração nova ou alterada. | N/A |
| V. Credenciais nunca entram no repositório | Nenhuma credencial é criada, lida ou exposta. | PASS |
| VI. Validar antes de culpar o código | A validação usa build limpo, reinstalação do JAR e conferência do artefato instalado. | PASS |
| Technology Stack & Constraints | Java 17, Maven 3.9, Spring Boot 4.0 e as dependências atuais não mudam; nenhuma dependência nova. | PASS |

Nenhuma violação; o Complexity Tracking não tem entradas.

Reavaliação pós-design: o desenho não introduziu código gerado, dependência nova, configuração externalizada ou artefato de extensão; a Constitution Check permanece sem violações.

## Project Structure

### Documentation (this feature)

```text
specs/030-simplificar-filenames-em-llm-maven-flags/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
│   └── rename-manifest.md
├── checklists/
│   └── requirements.md
├── _gen/
│   ├── speckit-gen-plan.md
│   └── speckit-gen-specify.md
└── spec.md
```

### Source Code (repository root)

```text
src/main/resources/llm-maven-flags-inference/
├── 01-inicializacao/
│   ├── 00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md
│   └── 01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md
├── 02-procedimento-do-agente/
│   ├── 01-definir-o-papel-do-agente-e-as-restricoes-de-interpretacao-e-execucao.md
│   ├── 02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md
│   ├── 03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md
│   ├── 04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md
│   ├── 05-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md
│   ├── 06-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md
│   ├── 07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md
│   └── 08-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md
├── 03-regras-de-formacao-do-contrato/
│   ├── 01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md
│   ├── 02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md
│   ├── 03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md
│   ├── 04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md
│   ├── 05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md
│   ├── 06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md
│   ├── 07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md
│   ├── 08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md
│   ├── 09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md
│   └── 10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md
├── 04-templates-de-contrato/
│   └── (6 JSON inalterados)
└── 05-referencias-normativas-do-procedimento/
    ├── 01-vocabulario-tecnico-das-paradas.md
    ├── 02-catalogo-de-paradas-obrigatorias.md
    ├── 03-arquivos-exigidos-para-integridade.md
    └── 04-politicas-e-seguranca-do-procedimento.md

src/test/archetype-post-generate/
├── BuildArtifactsTest.groovy
├── PathRenameContractTest.groovy
└── HardStopContractTest.groovy

src/test/groovy/
└── run-archetype-post-generate-tests.groovy

specs/017-recompose-procedure-files/
├── plan.md
├── spec.md
├── tasks.md
├── contracts/
│   ├── prompt-interface.md
│   └── procedure-inventory.md
└── _gen/
    └── speckit-gen-specify.md

specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/
├── plan.md
├── tasks.md
└── contracts/
    └── mapa-procedimento.md
```

**Structure Decision**: manter a estrutura existente. A mudança fica nos recursos de `src/main/resources/llm-maven-flags-inference/`, nas três suítes Groovy de `src/test/archetype-post-generate/` e nos 9 arquivos de specs de 017 e 027. Nenhuma pasta de código nova é criada. O mapa permanece a única fonte do inventário e da ordem; os 6 JSON de `04-templates-de-contrato/` não são tocados.

## Complexity Tracking

Nenhuma violação da constitution; o Complexity Tracking não tem entradas.

## Faseamento

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Renomear os arquivos e atualizar mapa e testes | US1 | P1 | — | Atualizar as três suítes de contrato existentes |
| Fase 2 | Atualizar as mensagens de parada | US2 | P2 | Fase 1 | Sem testes novos |
| Fase 3 | Atualizar as referências cruzadas do procedimento | US3 | P3 | Fase 1, Fase 2 | Sem testes novos |
| Fase 4 | Atualizar as referências históricas em specs | US4 | P4 | Fase 1, Fase 2, Fase 3 | Sem testes novos |

## Plano técnico por fase

### Fase 1 — Renomear os arquivos e atualizar mapa e testes

**Objetivo**: encurtar os quatro nomes e manter o inventário e os testes de contrato coerentes.

**Entra**:

- Renomear A1, A2, A3 e A4 conforme a tabela de renomeação da spec e o contrato `contracts/rename-manifest.md`.
- Atualizar as 5 linhas do mapa: as quatro entradas do inventário, nas posições 27 a 30, e a linha que cita A3 na regra de falha.
- Atualizar as 12 linhas das três suítes de contrato: 4 linhas em `BuildArtifactsTest`, 4 em `PathRenameContractTest` e 4 em `HardStopContractTest`.
- Preservar o conteúdo normativo das quatro referências; nesta fase, apenas nomes e tokens de caminho do mapa e dos testes mudam.

**Testes e validação**:

- Executar `mvn clean test` e confirmar as três suítes verdes.
- Conferir os quatro caminhos novos e a ausência dos antigos; medir 37, 38, 40 e 43 caracteres.
- Procurar os quatro nomes antigos em `src/test` e obter zero.
- Contar 30 arquivos, 24 Markdown, 6 JSON, 20 documentos e distribuição 2/8/10/6/4.

**Critérios de aceite**: os quatro caminhos e os comprimentos conferem; o mapa lista os nomes novos; as três suítes passam; nenhuma referência antiga fica nos testes.

**Riscos e mitigação**: colisão de nome: parar a renomeação sem sobrescrever; sistema de arquivos insensível a maiúsculas exige nomes exatamente em minúsculas; `target/` pode guardar cópias antigas até um build limpo.

### Fase 2 — Atualizar as mensagens de parada

**Objetivo**: atualizar as 18 referências ao dicionário A1 nas mensagens de parada.

**Entra**:

- Substituir o caminho antigo de A1 pelo novo nas 18 linhas `Dicionário` da A2.
- Manter os 18 códigos, as 18 mensagens, os campos, os exemplos e as opções.
- Manter a A2 na quinta subpasta, com o nome novo.

**Testes e validação**:

- Contar 18 linhas de dicionário com o caminho novo e zero com o antigo.
- Contar 18 códigos e 18 mensagens.
- Comparar o conteúdo antes e depois: apenas o token de caminho de A1 nas 18 linhas muda.
- Executar `mvn clean test` para manter as suítes existentes verdes, sem criar teste novo.

**Critérios de aceite**: a contagem confere; a A2 continua com 18 códigos e 18 mensagens; nenhuma regra ou texto de mensagem muda.

**Riscos e mitigação**: substituir texto fora das linhas de dicionário; limitar a mudança ao token de caminho; não alterar os 18 registros.

### Fase 3 — Atualizar as referências cruzadas do procedimento

**Objetivo**: atualizar as 24 referências cruzadas em 20 arquivos do procedimento.

**Entra**:

- Substituir os quatro caminhos antigos pelos novos nos 20 arquivos com referências, exceto o mapa (Fase 1) e a A2 (Fase 2).
- Incluir a linha de consumidores de A1, que cita A2.
- Manter a ordem, os papéis e o conteúdo normativo dos arquivos; apenas os tokens de caminho mudam.

**Testes e validação**:

- Procurar os quatro nomes antigos nos 20 arquivos e obter zero.
- Contar 24 linhas com os nomes novos.
- Confirmar que o mapa e A2 não são tocados nesta fase.
- Contar 30 arquivos e a distribuição 2/8/10/6/4.
- Executar `mvn clean test`, sem criar teste novo.

**Critérios de aceite**: a busca pelos quatro nomes antigos nesses arquivos retorna zero; a contagem de 24 linhas confere.

**Riscos e mitigação**: referências em forma curta ou sem a pasta; substituir o token exato e revisar as variantes; duas ocorrências na mesma linha contam como uma linha.

### Fase 4 — Atualizar as referências históricas em specs

**Objetivo**: atualizar as 28 referências em 9 arquivos de specs.

**Entra**:

- Substituir os quatro caminhos antigos pelos novos nos 9 arquivos de `specs/017-recompose-procedure-files/` e `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/`.
- Manter o restante do conteúdo das specs; apenas os tokens de caminho mudam.
- Tratar a tabela de mapeamento da spec e os registros `_gen` como registros da migração, fora da busca de aceite.

**Testes e validação**:

- Procurar os quatro nomes antigos nos 9 arquivos e obter zero; contar 28 linhas com os nomes novos.
- Executar `mvn clean test`.
- Executar `mvn clean install -Darchetype.test.skip=true`.
- Conferir o JAR instalado: quatro caminhos novos, zero antigos.
- Não executar `mvn clean integration-test` nem as fixtures de integração.

**Critérios de aceite**: a busca nos 9 arquivos retorna zero; a contagem de 28 linhas confere; o build de contrato passa; o JAR instalado contém os caminhos novos.

**Riscos e mitigação**: JAR antigo no repositório local; reinstalar antes de conferir; não editar `graphify-out/` nem `target/`; não confundir a tabela de mapeamento com referência operacional.

## Riscos e mitigação

- **Nome antigo permanece em forma curta**: buscar o caminho completo e o nome do arquivo; substituir o token exato.
- **Dois nomes antigos na mesma linha**: substituir ambos e manter a contagem de linhas (24 e 28).
- **Sistema de arquivos insensível a maiúsculas**: usar exatamente os nomes em minúsculas e conferir colisões antes de renomear.
- **Cópia antiga em `target/`**: rodar `mvn clean test` antes de concluir; não editar `target/`.
- **JAR desatualizado**: reinstalar com `mvn clean install -Darchetype.test.skip=true` e conferir o artefato.
- **Escopo ampliado**: não renomear as outras 26 unidades, não alterar o README, não alterar os 6 JSON, não editar `graphify-out/` nem executar fixtures.
- **Registro confundido com referência**: a tabela da spec e os arquivos `_gen` citam nomes antigos de propósito; a busca de aceite os exclui.

## Validação

- Baseline: `mvn clean test` verde antes da edição.
- Fase 1: quatro caminhos novos, mapa com 5 linhas, 3 suítes passando, zero nomes antigos em `src/test`.
- Fase 2: 18 linhas de dicionário com o caminho novo de A1, 18 códigos e 18 mensagens.
- Fase 3: 24 linhas em 20 arquivos, zero nomes antigos nesses arquivos, 30 arquivos no procedimento.
- Fase 4: 28 linhas em 9 specs, zero nomes antigos nos 9 arquivos, `mvn clean test` e `mvn clean install -Darchetype.test.skip=true` verdes.
- Artefato: JAR instalado com quatro caminhos novos e zero antigos.
- Fora do gate: fixtures de integração; não executar `mvn clean integration-test`.
