# Feature Specification: Remoção do Suporte Logback/ELK do Archetype

**Feature Branch**: `025-remover-mecanismo-logback-elk`

**Created**: 2026-12-09

**Status**: Draft

**Input**: User description: "Remover por completo o suporte a Logback e ELK do archetype, incluindo catálogo, templates, pós-processador, testes, fixtures e documentação, deixando o tema log apenas como trabalho futuro."

## User Scenarios & Testing *(mandatory)*

**Pré-requisito de governança**: a emenda 1.1.0 → 1.2.0 antecede a US1 e é verificada na US5.

### User Story 1 - Fase 1 — Artefatos Logback/ELK fora da árvore gerada (Priority: P1)

Como mantenedor do archetype, quando removo os artefatos físicos de Logback/ELK, quero que um módulo novo nasça sem arquivos de configuração, pastas ou referências Docker dessas ferramentas, para que o operador não receba uma capacidade que não será suportada.

**Why this priority**: é o MVP porque o módulo gerado é o produto entregue ao operador; sem ele, a remoção não tem efeito visível. A Fase 1 remove a maior parte dos arquivos e deixa a árvore pronta para as fases seguintes.

**Depende de**: —.

**Objetivo**: fazer a árvore gerada nascer sem arquivos de configuração, pastas ou referências Docker de Logback/ELK.

**O que entra**:
- Remover os 12 artefatos Logback/ELK da árvore de templates.
- Remover as referências de ELK do Dockerfile e dos composes Docker, incluindo a rede `api-elk-net`.
- Remover os dois includes de arquivos Logback dos filesets existentes.
- Apagar os filesets 01 e 07 e renumerar os 15 filesets restantes para `01`–`15`.
- Apagar as fixtures exclusivas de Logback e ajustar a matriz de 26 para 24.
- Remover as asserções de ausência de Logback/ELK das fixtures que continuam.
- Atualizar as contagens de filesets e templates nas suítes de contrato.
- Remover as menções de Log Management, ELK, Kibana e Advanced Logging do README gerado.

**O que fica para a fase seguinte**: as cinco flags do catálogo, o pós-processamento, as propriedades inertes das fixtures, a prosa técnica do README e o roadmap/constitution.

**Independent Test**: gerar um módulo com uma fixture sem Logback/ELK e inspecionar a árvore; nenhum arquivo, pasta, dependência ou referência Docker dessas ferramentas deve existir.

**Resultado mensurável**: 96 arquivos em `archetype-resources`, 15 filesets contíguos, 24 fixtures e nenhum artefato Logback/ELK na árvore gerada.

**Aceite**: a árvore gerada não contém arquivos, pastas ou referências Docker de Logback/ELK; os 15 filesets estão contíguos; as 24 fixtures continuam válidas; a fatia de build da fase passa.

**Acceptance Scenarios**:

1. **Given** uma fixture sem Logback/ELK, **When** o módulo é gerado, **Then** a árvore não contém arquivos, pastas, dependências ou referências Docker de Logback/ELK.
2. **Given** a árvore de templates, **When** os arquivos são contados, **Then** existem 96 arquivos e 15 filesets contíguos.
3. **Given** a matriz de fixtures, **When** os cenários são contados, **Then** existem 24 fixtures e as duas fixtures exclusivas de Logback/ELK não existem.
4. **Given** o README gerado, **When** ele é lido, **Then** não há seção de Log Management, ELK, Kibana ou Advanced Logging.

---

### User Story 2 - Fase 2 — Flags e pós-processamento de log removidos (Priority: P2)

Como mantenedor do archetype, quando removo as flags e os trechos de pós-processamento de log, quero que o catálogo deixe de anunciar a capacidade e que o script composto não carregue código sem dono, para que a geração não prometa nem tente ajustar algo inexistente.

**Why this priority**: o catálogo é a fonte da verdade das flags; uma flag órfã mantém a promessa viva. O pós-processador é o que apaga e ajusta arquivos; trechos órfãos podem recriar ou apagar artefatos por engano.

**Depende de**: Fase 1.

**Objetivo**: retirar as cinco flags e todo o código de pós-processamento que poda arquivos de log.

**O que entra**:
- Apagar as cinco propriedades do catálogo e do agregador: `enable_logback_support`, `logback_console_type`, `enable_logback_appender_smtp`, `enable_logback_appender_file` e `enable_api_cpanel_elk_log_system`.
- Apagar os cinco fragmentos de variables correspondentes.
- Apagar os snippets 13 e 17 e as suítes `SnippetCpanelTest` e `SnippetLogbackTest`; remover as entradas do runner.
- Apagar os fragmentos de body 08 e 15; remover suas entradas do compositor, do harness e das suítes de body.
- Remover as dependências `logstash-logback-encoder` e `janino` do pom gerado.
- Remover as cinco flags da assinatura da fixture `full`.
- Atualizar as contagens de flags e fragmentos nas suítes e no README.

**O que fica para a fase seguinte**: a limpeza das propriedades inertes das 19 fixtures e a linha da fixture `full` no índice.

**Independent Test**: inspecionar o catálogo montado, o script composto e o pom gerado; nenhuma flag, fragmento ou dependência de Logback/ELK deve existir.

**Resultado mensurável**: 29 flags, 29 propriedades, 52 fragmentos (12 de body, 19 de variables, 4 de generators e 17 de snippets), 17 snippets e nenhuma dependência Logback no pom gerado.

**Aceite**: o catálogo tem 29 flags e 29 fragmentos; o pós-processador tem 52 fragmentos; a fixture `full` não lista as cinco flags; a fatia de build da fase passa.

**Acceptance Scenarios**:

1. **Given** o catálogo montado, **When** as flags são contadas, **Then** existem 29 flags e nenhuma delas ativa Logback/ELK.
2. **Given** o pós-processador composto, **When** os fragmentos são contados, **Then** existem 52 fragmentos e nenhum marcador de Logback/ELK.
3. **Given** o pom gerado, **When** as dependências são lidas, **Then** `logstash-logback-encoder` e `janino` não existem.
4. **Given** um operador que informa uma flag removida, **When** a geração executa, **Then** ela continua e o módulo nasce sem Logback/ELK.

---

### User Story 3 - Fase 3 — Matriz de fixtures sem resíduos (Priority: P3)

Como mantenedor do archetype, quando limpo as propriedades inertes das fixtures, quero que a matriz não declare flags que não existem mais, para que a leitura da matriz reflita apenas o catálogo atual.

**Why this priority**: as fixtures são a prova viva do catálogo; uma flag inerte na fixture sugere que a capacidade ainda existe e pode mascarar uma regressão.

**Depende de**: Fase 2.

**Objetivo**: remover as cinco flags inertes das fixtures restantes.

**O que entra**:
- Remover as cinco linhas de flags de 19 arquivos `archetype.properties`.
- Remover as cinco flags da linha da fixture `full` no índice da matriz.

**O que fica para a fase seguinte**: a prosa técnica do README e o roadmap/constitution.

**Independent Test**: buscar as cinco flags nos `archetype.properties` e no índice da matriz; nenhuma ocorrência deve existir, e `FixturesMatrixTest` deve passar.

**Resultado mensurável**: nenhuma fixture declara as cinco flags; a matriz continua com 24 cenários.

**Aceite**: a busca por `logback`, `elk` ou `ELK` nos `archetype.properties` e no índice fica vazia; `FixturesMatrixTest` passa.

**Acceptance Scenarios**:

1. **Given** as 24 fixtures, **When** as propriedades são lidas, **Then** nenhuma declara as cinco flags removidas.
2. **Given** o índice da matriz, **When** a linha da fixture `full` é lida, **Then** ela não lista as cinco flags.
3. **Given** a matriz completa, **When** `FixturesMatrixTest` executa, **Then** ele passa.

---

### User Story 4 - Fase 4 — README técnico reconciliado (Priority: P4)

Como mantenedor do archetype, quando atualizo as contagens e os exemplos técnicos do README, quero que a documentação descreva apenas o que existe, para que o operador não siga uma instrução de uma capacidade removida.

**Why this priority**: o README é a interface pública do projeto; números e exemplos desatualizados quebram a confiança e induzem a flags inexistentes.

**Depende de**: Fase 2.

**Objetivo**: alinhar as contagens e os exemplos técnicos do README com o estado real do projeto.

**O que entra**:
- Atualizar catálogo, filesets, entidades, bodies, variables e snippets nas seções de anatomia, montagem e acréscimo de flags.
- Atualizar a lista de lacunas do catálogo.
- Trocar os exemplos Logback/ELK por exemplos de Docker/binding.
- Remover as flags Logback/ELK da tabela de camadas, da seção de observabilidade e do grafo de dependências.
- Remover a menção a Logback da seção de testabilidade.

**O que fica para a fase seguinte**: o roadmap e a constitution.

**Independent Test**: ler a faixa técnica do README e buscar termos de Logback/ELK; nenhuma ocorrência deve existir, e `ReadmeConsistencyTest` deve passar.

**Resultado mensurável**: o README publica 29 flags, 15 filesets, 44 entidades, 12 bodies, 19 variables e 17 snippets; a faixa técnica não contém Logback/ELK.

**Aceite**: a busca de termos Logback/ELK na faixa técnica fica vazia; `ReadmeConsistencyTest` passa.

**Acceptance Scenarios**:

1. **Given** o README, **When** as contagens são lidas, **Then** ele publica 29 flags, 15 filesets, 52 fragmentos e 96 templates.
2. **Given** a faixa técnica, **When** ela é buscada por Logback/ELK, **Then** não há ocorrência.
3. **Given** a suíte de consistência, **When** `ReadmeConsistencyTest` executa, **Then** ele passa.

---

### User Story 5 - Fase 5 — Roadmap e log futuro (Priority: P5)

Como mantenedor do archetype, quando movo o log para o trabalho futuro com a constitution já emendada, quero que o projeto registre a remoção e não trate a capacidade como concluída, para que a próxima implementação de log parta de uma base limpa.

**Why this priority**: o roadmap e a constitution são a memória do projeto; manter Logback/ELK como concluído contradiz a entrega e confunde a próxima fase.

**Depende de**: Fase 2.

**Objetivo**: registrar o log apenas como trabalho futuro e confirmar a constitution já emendada.

**O que entra**:
- Remover o bloco `- [x] Log` das tarefas concluídas.
- Substituir o bloco `11. Log` da programação futura por `11. Log (futuro - não implementado)`, sem o fluxo ELK.
- Apagar `assets/log-scale.png`.
- Confirmar a constitution já emendada em 1.2.0 (emenda feita no pré-requisito de governança).

**O que fica para a fase seguinte**: não há; a entrega é final.

**Independent Test**: ler o roadmap e a constitution; o log deve aparecer apenas como futuro, e a constitution deve registrar a remoção.

**Resultado mensurável**: o roadmap só cita log como futuro; a constitution já está em 1.2.0; a imagem não existe; o build completo passa.

**Aceite**: não há `[x] Log`, `Fluxo do ELK` ou `log-scale`; a constitution já está em 1.2.0; o build completo passa.

**Acceptance Scenarios**:

1. **Given** o roadmap, **When** as tarefas concluídas são lidas, **Then** não há `[x] Log`.
2. **Given** a programação futura, **When** o bloco de log é lido, **Then** ele diz `11. Log (futuro - não implementado)` e não descreve o fluxo ELK.
3. **Given** a constitution, **When** a stack é lida, **Then** Logback/ELK não aparecem como capacidade atual e a versão já é 1.2.0.

### Edge Cases

- **Flag removida informada pelo operador**: a geração continua e a flag é ignorada; o módulo nasce sem Logback/ELK.
- **Fixture `full`**: continua existindo como cenário com todas as capacidades restantes; não deve listar as cinco flags removidas.
- **Filesets**: a sequência deve ficar contígua em `01`–`15`; não pode sobrar include morto nem entidade órfã.
- **Documentação histórica**: specs, assessments e bugs antigos podem citar Logback/ELK; ficam fora do escopo e não são reescritos.
- **Grafo gerado**: `graphify-out/` é saída de build e será atualizado manualmente; não entra na entrega.
- **Docker não relacionado**: segredos e serviços que não pertencem ao ELK permanecem intactos.
- **Sem lint local**: a verificação usa o build e as suítes existentes; não se inventa um linter.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: The catalog MUST NOT declare `enable_logback_support`, `logback_console_type`, `enable_logback_appender_smtp`, `enable_logback_appender_file` or `enable_api_cpanel_elk_log_system`.
- **FR-002**: A generated module MUST NOT contain Logback/ELK configuration files, folders, dependencies or Docker references.
- **FR-003**: Supplying a removed flag MUST NOT create or reactivate Logback/ELK artifacts; generation MUST continue.
- **FR-004**: The catalog MUST expose 29 flags and 15 filesets.
- **FR-005**: Filesets MUST remain contiguous and consistent with catalog entities.
- **FR-006**: The post-processor MUST contain 52 fragments: 12 body, 19 variables, 4 generators and 17 snippets, with no Logback/ELK fragment.
- **FR-007**: The composer and the test harness MUST NOT reference removed body, variable or snippet fragments.
- **FR-008**: The test mesh MUST remove the two Logback/ELK snippet suites and update affected counts.
- **FR-009**: The fixture matrix MUST contain 24 fixtures, and all MUST pass without Logback/ELK.
- **FR-010**: The `full` fixture MUST exercise a module without Logback/ELK.
- **FR-011**: Generated modules MUST NOT carry logging configuration of their own (`logback-spring.xml`, `logback-test.xml`, `logback-spring-config/`); logging MUST come from the Spring Boot default behavior.
- **FR-012**: The README MUST publish 29 flags, 15 filesets, 52 fragments and 96 templates, and MUST NOT describe Logback/ELK as a current capability in its technical sections.
- **FR-013**: The roadmap MUST describe log only as future work, not as a completed capability.
- **FR-014**: The constitution MUST remove Logback/ELK from the current stack, record the amendment and advance to version 1.2.0.
- **FR-015**: No dead fileset include, orphan catalog entity or orphan test marker MAY remain.
- **FR-016**: Historical specs, assessments, bugs, `graphify-out/`, SQL demonstration scripts and non-ELK Docker secrets MUST remain untouched.
- **FR-017**: All non-Logback/ELK flags and behaviors MUST remain unchanged.
- **FR-018**: The existing build and acceptance checks MUST remain green.

### Key Entities *(include if feature involves data)*

- **Catálogo de flags**: lista oficial das capacidades opcionais, com valor padrão e validação; é a fonte da verdade do que o archetype oferece.
- **Fileset**: agrupamento que mapeia arquivos-modelo para a árvore do módulo gerado.
- **Pós-processador**: script composto por fragmentos que ajusta a árvore gerada.
- **Fixture**: cenário de integração que combina flags e verifica o módulo gerado.
- **Módulo gerado**: saída entregue ao operador e ao desenvolvedor.
- **Documentação pública**: README, roadmap e constitution que descrevem o produto e suas regras.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 100% of generated modules in the acceptance fixtures contain zero Logback/ELK artifacts.
- **SC-002**: The catalog exposes exactly 29 flags and 15 filesets.
- **SC-003**: The post-processor exposes exactly 52 fragments (12/19/4/17).
- **SC-004**: The template tree exposes exactly 96 files.
- **SC-005**: The test mesh has 24 fixtures and 100% of them pass without Logback/ELK.
- **SC-006**: The README publishes the counts 29/15/52/96 and has zero technical mentions of Logback/ELK.
- **SC-007**: The roadmap shows log only as future work; no completed Logback/ELK block remains.
- **SC-008**: The constitution records the removal and reports version 1.2.0.
- **SC-009**: The existing unit, install, integration and installed-artifact checks pass.
- **SC-010**: Supplying a removed flag produces no error and no Logback/ELK artifact.

## Assumptions

- Filesets are renumbered to keep the catalog sequence contiguous; property, variable and fragment numbering may keep existing gaps.
- The `full` fixture remains the "all remaining capabilities on" scenario, now without Logback/ELK.
- The constitution currently at 1.1.0 is amended to 1.2.0 (MINOR) and the amendment is recorded.
- Historical specs, assessments, bugs and `graphify-out/` are out of scope and remain untouched.
- No new logging flag is introduced; the generated module relies on the Spring Boot default logging.
- There is no local lint; verification uses the existing Maven build, contract suites and fixtures.
