# Feature Specification: Remoção do Mecanismo de Autenticação JWT do Archetype

**Feature Branch**: `024-remover-mecanismo-autenticacao-jwt`

**Created**: 2026-12-08

**Status**: Draft

**Input**: User description: "Remover o mecanismo opcional de autenticação JWT do archetype, incluindo flag, classes, chaves, configuração, dependências, fragmentos, testes e fixtures, preservando o exemplo administrativo e mantendo o build e as guardas de contagem verdes."

## Clarifications

### Session 2026-12-08

- Q: A remoção do JWT deve incluir uma emenda formal à constitution do projeto? → A: A - Incluir emenda formal; a constitution 1.1.0 remove o JWT da stack.
- Q: Cada fase deve terminar com o build verde, ou as fases podem ser fatias de verificação que só fecham na Fase 6? → A: B - Fases de verificação; o build completo fecha na Fase 6.
- Q: Quando o operador informar a flag JWT removida, a geração deve continuar sem JWT ou falhar com uma mensagem clara? → A: B - Continuar a geração e ignorar a flag; o módulo nasce sem JWT.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Retirar o JWT do módulo gerado (Priority: P1)

Como mantenedor do archetype, quando removo o JWT do módulo gerado, quero que um módulo novo nasça sem classes de segurança, chaves ou configuração de token, para que ninguém receba uma capacidade que não será mais suportada.

**Why this priority**: é o MVP porque o módulo gerado é o produto que o operador e o desenvolvedor recebem; sem ele, a remoção não entrega valor visível.

**Objetivo**: o módulo gerado deixa de nascer com autenticação JWT.

**Entra**: remoção das classes de segurança, do par de chaves, dos blocos de configuração de token e das dependências de segurança.

**Fica para a fase seguinte**: a flag no catálogo, o conjunto de arquivos das chaves, os contadores, as guardas e a documentação.

**Resultado mensurável**: a árvore gerada não contém pasta de autenticação, par de chaves ou configuração de token; o exemplo administrativo permanece.

**Independent Test**: gerar um módulo com uma fixture sem JWT e inspecionar a árvore; nenhum artefato de JWT deve existir.

**Aceite**: a árvore gerada por uma fixture sem JWT é inspecionada e não contém os artefatos; a bateria integral é fechada na Fase 6.

**Acceptance Scenarios**:

1. **Given** uma fixture sem JWT, **When** o módulo é gerado, **Then** a árvore não contém classes de autenticação, par de chaves, configuração de token ou dependência de segurança.
2. **Given** um operador que informa a flag removida, **When** o módulo é gerado, **Then** a geração conclui e o módulo nasce sem os artefatos de JWT.
3. **Given** o exemplo administrativo, **When** a árvore é inspecionada, **Then** `AdminCredentials` e os arquivos de credenciais administrativas continuam presentes.

---

### User Story 2 - Fase 2 — Retirar o JWT do catálogo e do empacotamento (Priority: P2)

Como mantenedor do archetype, quando removo o JWT do catálogo, quero que o artefato publicado deixe de anunciar a flag e o conjunto de arquivos das chaves, para que o catálogo não prometa uma capacidade inexistente.

**Why this priority**: o catálogo é a fonte da verdade das flags; uma flag órfã mantém a promessa do JWT viva mesmo sem implementação.

**Objetivo**: o catálogo e o artefato empacotado deixam de anunciar a flag e o conjunto de arquivos de JWT.

**Entra**: remoção da flag, do conjunto de arquivos das chaves, renumeração dos conjuntos seguintes e atualização dos contadores para 34 flags e 17 conjuntos.

**Fica para a fase seguinte**: o pós-processador, as guardas, as fixtures e a documentação.

**Resultado mensurável**: o catálogo tem 34 flags e 17 conjuntos de arquivos; nenhuma entidade de catálogo cita JWT.

**Independent Test**: inspecionar o catálogo gerado e contar as flags e os conjuntos; nenhuma entidade cita JWT.

**Aceite**: inspeção do catálogo gerado e contagem de flags e conjuntos.

**Acceptance Scenarios**:

1. **Given** o catálogo gerado, **When** as flags são contadas, **Then** existem 34 flags e nenhuma delas ativa JWT.
2. **Given** o catálogo gerado, **When** os conjuntos de arquivos são contados, **Then** existem 17 conjuntos contíguos e nenhum deles pertence ao JWT.
3. **Given** uma flag antiga de JWT informada pelo operador, **When** o catálogo é consultado, **Then** a flag não é reconhecida.

---

### User Story 3 - Fase 3 — Retirar o JWT do pós-processador (Priority: P3)

Como mantenedor do archetype, quando removo o JWT do pós-processador, quero que o script composto deixe de executar trechos de autenticação, para que a geração não carregue código sem dono.

**Why this priority**: o pós-processador é o que apaga, renomeia e ajusta arquivos; fragmentos órfãos podem recriar ou apagar artefatos por engano.

**Objetivo**: o script composto deixa de conter os fragmentos de JWT.

**Entra**: remoção dos fragmentos de corpo, variáveis e trecho de exclusão; retirada das entradas no compositor e no harness.

**Fica para a fase seguinte**: as guardas, as fixtures e a documentação.

**Resultado mensurável**: o pós-processador tem 61 fragmentos; o script composto não contém marcadores de JWT.

**Independent Test**: inspecionar o script composto e contar os fragmentos; nenhum marcador de JWT deve existir.

**Aceite**: inspeção do script composto e contagem de fragmentos.

**Acceptance Scenarios**:

1. **Given** o script composto, **When** os fragmentos são contados, **Then** existem 61 fragmentos e nenhum deles pertence ao JWT.
2. **Given** um módulo gerado, **When** o pós-processador executa, **Then** nenhuma pasta, chave ou configuração de JWT é criada, apagada ou renomeada por um fragmento de JWT.

---

### User Story 4 - Fase 4 — Retirar o JWT das guardas e fixtures (Priority: P4)

Como mantenedor do archetype, quando removo o JWT da malha de testes, quero que as guardas e as fixtures deixem de exigir a capacidade, para que o build volte a medir apenas o que existe.

**Why this priority**: as guardas impedem a volta do JWT e mantêm os contadores; se ficarem desatualizadas, o build falha ou protege um mecanismo removido.

**Objetivo**: a malha de testes e as fixtures deixam de exigir JWT.

**Entra**: remoção da suíte de autenticação, atualização dos contadores das suítes e das fixtures, ajuste da fixture `full`.

**Fica para a fase seguinte**: a documentação e o procedimento.

**Resultado mensurável**: a malha tem 45 suítes e a matriz tem 26 fixtures; nenhuma suíte ou fixture exige JWT.

**Independent Test**: inspecionar a malha e a matriz; a suíte de JWT não existe, as 26 fixtures estão íntegras e a fixture `full` está sem JWT.

**Aceite**: a malha e a matriz são inspecionadas com sucesso; a bateria completa é executada na Fase 6.

**Acceptance Scenarios**:

1. **Given** a malha de testes, **When** as suítes são contadas, **Then** existem 45 suítes e nenhuma delas é a suíte de JWT.
2. **Given** as 26 fixtures, **When** a matriz é inspecionada, **Then** todas estão sem JWT e `full` não contém JWT.
3. **Given** uma guarda de contagem, **When** o catálogo e o pós-processador são inspecionados, **Then** os números 34, 17 e 61 são os esperados.

---

### User Story 5 - Fase 5 — Atualizar documentação e procedimento (Priority: P5)

Como mantenedor do archetype, quando atualizo a documentação, quero que o README e o exemplo do procedimento descrevam apenas o que existe, para que o operador não siga uma instrução de JWT removida.

**Why this priority**: a documentação é a interface do operador; uma menção antiga induz a flag inexistente e quebra a confiança no procedimento.

**Objetivo**: o README e o exemplo do procedimento não descrevem mais o mecanismo JWT.

**Entra**: atualização das contagens 34/17/61, remoção das menções ao mecanismo e troca do exemplo de contrato por uma flag existente.

**Fica para a fase seguinte**: a prova final de ausência e saúde do build.

**Resultado mensurável**: a inspeção da documentação e do procedimento passa; a busca por termos de JWT no escopo atual fica vazia; as duas guardas são executadas na Fase 6.

**Independent Test**: inspecionar o README e o exemplo do procedimento e buscar termos de JWT no escopo atual; as duas guardas rodam na Fase 6.

**Aceite**: a inspeção passa e a busca fica vazia; as duas guardas são executadas na Fase 6.

**Acceptance Scenarios**:

1. **Given** o README, **When** as contagens são lidas, **Then** ele publica 34 flags, 17 conjuntos e 61 fragmentos.
2. **Given** o exemplo do procedimento, **When** o contrato é lido, **Then** ele não cita a flag removida e usa apenas flags existentes.
3. **Given** uma busca por termos de JWT no escopo atual, **When** ela é executada, **Then** não há referência operacional.

---

### User Story 6 - Fase 6 — Provar a ausência e a saúde do build (Priority: P6)

Como mantenedor do archetype, quando fecho a remoção, quero uma prova completa de que o artefato e o módulo não têm JWT e de que o build continua saudável, para que a entrega seja verificável por qualquer pessoa.

**Why this priority**: é a fase de fechamento; sem ela, a remoção é uma soma de inspeções parciais.

**Objetivo**: comprovar que o artefato e o módulo não têm JWT e que todo o build permanece saudável.

**Entra**: execução dos quatro comandos de aceite, busca por termos de JWT e conferência dos contadores 34/17/61/108/45.

**Fica para a fase seguinte**: não há; a entrega é final.

**Resultado mensurável**: os quatro comandos passam; zero referências operacionais a JWT; os contadores conferem.

**Independent Test**: executar a bateria completa e conferir a ausência de JWT no artefato instalado e no módulo gerado.

**Aceite**: a bateria completa passa, incluindo a checagem do artefato instalado.

**Acceptance Scenarios**:

1. **Given** o repositório atualizado, **When** a bateria de testes unitários executa, **Then** ela passa.
2. **Given** o artefato instalado, **When** a checagem de artefato executa, **Then** ela não encontra JWT.
3. **Given** as 26 fixtures, **When** a bateria de integração executa, **Then** todas passam.
4. **Given** os contadores finais, **When** eles são conferidos, **Then** são 34 flags, 17 conjuntos, 61 fragmentos, 108 templates e 45 suítes.

---

### Edge Cases

- **Flag removida informada pelo operador**: a geração continua e a flag é ignorada; o módulo nasce sem JWT e a flag não reativa a capacidade.
- **Fixture `full`**: era a única com JWT ligado; deve continuar existindo como cenário sem JWT.
- **Exemplo administrativo**: `AdminCredentials` é usado como tipo por outra fixture; não pode ser removido junto com o JWT.
- **Renumeração de conjuntos**: os conjuntos de arquivos precisam ficar contíguos; os números de properties, variáveis e fragmentos podem manter lacunas.
- **Pasta de propriedades protegidas**: continua existindo apenas com o exemplo administrativo; não pode ficar vazia.
- **Documentação histórica**: specs antigas e seção histórica do README podem citar JWT; ficam fora do escopo e não são reescritas.
- **Seção de segurança do README**: pode ficar vazia nesta entrega; não se cria uma flag nova para preenchê-la.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: The archetype MUST NOT declare a JWT activation flag in its catalog.
- **FR-002**: A generated module MUST NOT contain authentication classes, a JWT key pair, JWT configuration keys, or security dependencies.
- **FR-003**: Supplying the removed flag MUST NOT create or reactivate JWT artifacts; generation MUST continue and the flag MUST be ignored.
- **FR-004**: The catalog MUST expose 34 flags and 17 filesets.
- **FR-005**: The filesets MUST remain contiguous and consistent with the catalog entities.
- **FR-006**: The post-processor MUST contain 61 fragments and no JWT body, variable, or snippet fragment.
- **FR-007**: The composer and the test harness MUST NOT reference removed fragments.
- **FR-008**: The test mesh MUST contain 45 suites, with no JWT suite.
- **FR-009**: The fixture matrix MUST contain 26 fixtures, and all MUST pass without JWT.
- **FR-010**: The `full` fixture MUST exercise a module without JWT.
- **FR-011**: `AdminCredentials` and the administrative credentials example MUST remain available.
- **FR-012**: The protected properties folder MUST remain present with only the administrative example.
- **FR-013**: Public documentation MUST publish the counts 34 flags, 17 filesets, and 61 fragments, and MUST NOT describe JWT as a current capability.
- **FR-014**: The packaged procedure MUST keep 29 files and MUST NOT cite the removed flag in its current examples.
- **FR-015**: The four existing acceptance checks MUST pass: unit, install, integration, and installed-artifact verification.
- **FR-016**: An operational search in the current scope MUST return zero JWT references.
- **FR-017**: All non-JWT flags and behaviors MUST remain unchanged, verified by the 45 suites and 26 fixtures.
- **FR-018**: No dead fileset include, orphan catalog entity, or orphan test marker MAY remain.
- **FR-019**: Historical specs, SQL demonstration scripts, non-JWT Docker secrets, roadmap, and the generated graph MUST remain untouched.
- **FR-020**: The README security section MAY remain empty; no new security flag is introduced.
- **FR-021**: The feature MUST amend the constitution stack clause to remove JWT and MUST record the amendment in the constitution sync impact report.
- **FR-022**: Each phase MUST declare its own verification slice; the complete build MAY remain red until Phase 6.

### Key Entities *(include if feature involves data)*

- **Catálogo de flags**: lista de capacidades opcionais, com valor padrão e validação; é a fonte da verdade do que o archetype oferece.
- **Fileset (conjunto de arquivos)**: agrupamento que mapeia arquivos-modelo para a árvore do módulo gerado.
- **Pós-processador**: script composto por fragmentos que ajusta a árvore gerada.
- **Fixture**: cenário de integração que combina flags e verifica o módulo gerado.
- **Módulo gerado**: saída entregue ao operador e ao desenvolvedor.
- **Procedimento empacotado**: conjunto de 29 arquivos que orienta o agente a gerar o módulo.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 100% of generated modules in the acceptance fixtures contain zero JWT artifacts.
- **SC-002**: The catalog exposes exactly 34 flags and 17 filesets.
- **SC-003**: The post-processor exposes exactly 61 fragments.
- **SC-004**: The template tree exposes exactly 108 files.
- **SC-005**: The test mesh exposes exactly 45 suites and 26 fixtures, with 100% passing.
- **SC-006**: The four acceptance checks pass without a single failure.
- **SC-007**: The packaged procedure keeps exactly 29 files and zero current JWT references.
- **SC-008**: `AdminCredentials` and the administrative credentials example remain available.
- **SC-009**: The current scope contains zero operational JWT references, dead fileset includes, orphan catalog entities, and orphan test markers.

## Assumptions

- The administrative credentials example is kept intentionally because another fixture uses it as a type example.
- Filesets are renumbered to keep the catalog sequence contiguous; properties, variables, and fragments keep their existing numbering gaps.
- The removal is one atomic block; the six phases are verification slices, and the complete build closes only in Phase 6.
- The four existing acceptance checks remain the gate: unit tests, install, integration tests, and installed-artifact verification.
- The README security section may remain empty after the removal; no new security flag is introduced to fill it.
- Historical specs, SQL demonstration scripts, non-JWT Docker secrets, roadmap text, and the generated graph are out of scope and remain untouched.
- The constitution was amended to 1.1.0 to remove JWT from the stack; the exception without amendment was discarded.
- No new capability is added; the only product change is the removal of JWT and the update of its dependent artifacts.
