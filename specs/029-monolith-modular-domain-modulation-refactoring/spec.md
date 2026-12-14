# Feature Specification: Cópia seletiva do módulo filho guiada por política declarada

**Feature Branch**: `029-monolith-modular-domain-modulation-refactoring`

**Created**: 2026-12-14

**Status**: Draft

**Input**: User description: "Corrigir a cópia seletiva do módulo filho domain-child: excluir ApiStarter.java e preservar a pasta config/ do domínio, com uma política declarada, README e procedimento alinhados."

## Clarifications

### Session 2026-12-14

- Q: O contrato namespaced continua sendo copiado para o pai mesmo com a exclusão do conteúdo de `contracts/`? → A: Sim; o contrato é copiado por um passo próprio, e a exclusão de `contracts/` vale só para a cópia genérica.
- Q: Quais são os nove padrões que a política de exclusões deve declarar? → A: Os nove do plano: `pom.xml`; `**/ApiStarter.java`; `src/test/resources/application.properties`; `src/test/resources/application.yml`; `src/test/resources/application.yaml`; `src/test/resources/banner.txt`; `src/test/resources/logback.xml`; `src/test/resources/logback-spring.xml`; `src/test/resources/contracts/**`.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Política declarada de exclusões (Priority: P1)

Como mantenedor do archetype, quero que a política de exclusões da cópia seletiva esteja declarada em um único lugar, para que o comportamento do módulo filho não dependa de filtros espalhados.

**Why this priority**: é a base das fases seguintes; sem a política declarada, a cópia continua ambígua.

**Independent Test**: inspecionar a política e o teste que a cobre; a lista deve ter nove padrões e nenhum `config/**`.

**Objetivo**: declarar o que é identidade do filho e o que é conteúdo do domínio.

**Entra**: a lista de exclusões passa a ter nove padrões; o padrão `config/**` sai; o `ApiStarter.java` vira um padrão que vale em qualquer nível; os recursos de identidade de `src/test/resources` entram na lista; o teste da política acompanha a mudança.

**Fica para a fase seguinte**: a cópia passa a consumir a política.

**Resultado mensurável**: a lista tem nove padrões; o padrão `config/**` não existe; o teste da política passa.

**Aceite**: a lista contém nove padrões; o teste da política passa; nenhum comportamento de cópia muda nesta fase.

**Acceptance Scenarios**:

1. **Given** a política declarada, **When** a equipe a inspeciona, **Then** existem nove padrões e nenhum deles é `config/**`.
2. **Given** a política alterada, **When** o teste da política roda, **Then** ele passa.
3. **Given** o comportamento de cópia antes da fase, **When** a fase termina, **Then** a cópia continua igual.

---

### User Story 2 - Fase 2 — Cópia seletiva guiada pela política (Priority: P2)

Como operador, quero que a cópia do módulo filho use a política declarada, para que o `ApiStarter.java` fique fora e o `config/` do domínio seja copiado.

**Why this priority**: é a fase que corrige os dois sintomas; a política só entrega valor quando a cópia a consome.

**Independent Test**: gerar um módulo filho com `ApiStarter.java` e `config/` no sandbox e inspecionar o projeto pai.

**Objetivo**: aplicar a política à cópia do domínio e das árvores de teste e corrigir os dois sintomas.

**Entra**: a política é avaliada a partir da raiz do sandbox; a cópia do domínio e das árvores de teste consulta a política; a lista declarada é a fonte única; o contrato continua copiado pelo passo próprio; os testes do módulo filho cobrem o `ApiStarter.java` fora e o `config/` dentro.

**Fica para a fase seguinte**: a documentação pública.

**Resultado mensurável**: o `ApiStarter.java` do filho não aparece no pai; a pasta `config/` do domínio e os seus testes aparecem; as três asserções novas falham no comportamento anterior e passam depois; a suíte completa passa.

**Aceite**: os testes do fluxo do módulo filho passam; o teste da política passa; nenhuma regressão nas demais suítes.

**Acceptance Scenarios**:

1. **Given** um módulo filho com `ApiStarter.java`, **When** a cópia termina, **Then** o pai não contém esse arquivo na pasta do domínio.
2. **Given** um módulo filho com `config/`, **When** a cópia termina, **Then** o pai contém a pasta e os testes correspondentes.
3. **Given** o comportamento anterior da cópia, **When** os testes novos rodam, **Then** eles falham antes da correção e passam depois.
4. **Given** a suíte completa, **When** a fase termina, **Then** nenhuma suíte nova falha.

---

### User Story 3 - Fase 3 — README da modulação (Priority: P3)

Como leitor da documentação pública, quero que a seção de modulação de domínio descreva a nova regra, para não seguir uma instrução errada.

**Why this priority**: a documentação pública é o contrato visível; sem ela, o operador aprende a regra antiga.

**Independent Test**: ler a seção de modulação de domínio do README e conferir as duas exclusões e a nota sobre o `config/`.

**Objetivo**: alinhar o README ao novo comportamento.

**Entra**: a seção de modulação de domínio passa a listar duas exclusões (`pom.xml` e `**/ApiStarter.java`), usa o rótulo "exclusões do filho" e registra que o `config/` viaja com o domínio.

**Fica para a fase seguinte**: o procedimento empacotado.

**Resultado mensurável**: a seção cita `**/ApiStarter.java`, não cita `config/**` e usa o rótulo definido; o teste de consistência do README passa.

**Aceite**: a leitura da seção confirma a regra; o teste de consistência do README passa.

**Acceptance Scenarios**:

1. **Given** a seção de modulação de domínio, **When** o leitor procura as exclusões, **Then** encontra `pom.xml` e `**/ApiStarter.java`, sem `config/**`.
2. **Given** a mesma seção, **When** o leitor procura a regra do `config/`, **Then** encontra o registro de que ele viaja com o domínio.
3. **Given** o teste de consistência do README, **When** a fase termina, **Then** ele passa.

---

### User Story 4 - Fase 4 — Procedimento empacotado (Priority: P4)

Como agente de código, quero que o procedimento empacotado verifique a nova regra, para validar o módulo filho corretamente.

**Why this priority**: o procedimento é a fonte da verdade para o agente; sem ele, a verificação continua errada.

**Independent Test**: ler a seção de verificação por tipo de módulo do procedimento e conferir a regra do `ApiStarter.java` e do `config/`.

**Objetivo**: alinhar a verificação do procedimento ao novo comportamento.

**Entra**: a seção de verificação por tipo de módulo passa a declarar que o pai não recebe `pom.xml` nem `ApiStarter.java` e que o `config/` viaja com o domínio.

**Fica para a fase seguinte**: não há; esta é a última fase.

**Resultado mensurável**: a seção de verificação não cita `config/**`; os testes de contrato do procedimento passam.

**Aceite**: a seção descreve a regra; os testes de contrato do procedimento passam.

**Acceptance Scenarios**:

1. **Given** a seção de verificação por tipo de módulo, **When** o agente procura a regra do `domain-child`, **Then** encontra a proibição de `pom.xml` e `ApiStarter.java` e a nota de que o `config/` viaja.
2. **Given** a mesma seção, **When** o agente procura `config/**` como exclusão, **Then** não encontra.
3. **Given** os testes de contrato do procedimento, **When** a fase termina, **Then** eles passam.

### Edge Cases

- Quando o domínio não tem `config/`, a cópia não falha e não cria a pasta.
- Quando o `ApiStarter.java` está em outro nível do domínio, a política o exclui mesmo assim.
- Quando os recursos de identidade aparecem em subpastas de `src/test/resources`, só os do nível raiz são excluídos; os demais são copiados.
- Quando o contrato já existe no pai, o comportamento atual de aborto permanece; a exclusão de `contracts/` não bloqueia a cópia do contrato pelo passo próprio.
- Quando o `config/` contém arquivos e testes, todos são copiados.
- Quando o pai já tem um arquivo de mesmo nome, o aborto atual permanece.
- Quando o sandbox não tem `src/test/resources`, a cópia não falha.
- Quando o `ApiStarter.java` do pai já existe, ele não é tocado; a exclusão vale só para o filho.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: A cópia seletiva MUST consultar a política declarada de exclusões.
- **FR-002**: A política MUST ser avaliada a partir da raiz do sandbox.
- **FR-003**: A política MUST excluir `pom.xml` e qualquer `ApiStarter.java` do filho.
- **FR-004**: A política MUST excluir os recursos de identidade do filho em `src/test/resources` e o conteúdo de `contracts/` da cópia genérica; o contrato namespaced MUST ser copiado por um passo próprio.
- **FR-005**: A cópia MUST preservar a pasta `config/` do domínio, incluindo subpastas e testes.
- **FR-006**: A cópia MUST manter os destinos existentes: domínio, testes Java, recursos de teste e contrato namespaced.
- **FR-007**: A política MUST ter exatamente estes nove padrões e MUST NOT conter `config/**`:
  - `pom.xml`;
  - `**/ApiStarter.java`;
  - `src/test/resources/application.properties`;
  - `src/test/resources/application.yml`;
  - `src/test/resources/application.yaml`;
  - `src/test/resources/banner.txt`;
  - `src/test/resources/logback.xml`;
  - `src/test/resources/logback-spring.xml`;
  - `src/test/resources/contracts/**`.
- **FR-008**: O README MUST listar duas exclusões (`pom.xml` e `**/ApiStarter.java`) e registrar que o `config/` viaja com o domínio.
- **FR-009**: O procedimento empacotado MUST declarar que o pai não recebe `pom.xml` nem `ApiStarter.java` e que o `config/` viaja com o domínio.
- **FR-010**: Os testes MUST cobrir o `ApiStarter.java` fora do pai e o `config/` dentro do pai.
- **FR-011**: A verificação de integridade, o lock, o journal e o rollback MUST permanecer com o comportamento atual.
- **FR-012**: O comportamento de `moduleType` e dos tipos reservados MUST permanecer inalterado.

### Key Entities *(include if feature involves data)*

- **Módulo filho**: domínio gerado dentro do módulo raiz, com a sua própria pasta `config/`.
- **Política de exclusões**: lista declarada que define o que não é copiado do sandbox para o pai.
- **Sandbox**: pasta temporária onde o filho é gerado; é a raiz de avaliação da política.
- **Contrato**: arquivo que descreve a entidade e os campos; continua namespaced no pai e é copiado por um passo próprio, fora da política.
- **Recursos de identidade**: arquivos que carregam a identidade do filho e não devem ir para o pai.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 100% dos módulos filhos gerados não contêm o `ApiStarter.java` do filho na pasta do domínio.
- **SC-002**: 100% dos módulos filhos gerados contêm a pasta `config/` do domínio e os testes correspondentes.
- **SC-003**: A política declarada tem nove padrões e nenhum `config/**`.
- **SC-004**: A suíte do fluxo do módulo filho passa, e a suíte completa não ganha nenhuma falha nova.
- **SC-005**: O README e o procedimento não citam `config/**` como exclusão.
- **SC-006**: Nenhuma regressão nas proteções de integridade, lock, journal ou rollback.

## Assumptions

- Cada domínio tem a sua própria pasta `config/`.
- Uma configuração global futura ficaria na raiz do projeto, fora dos domínios.
- A documentação pública é o README e o procedimento empacotado.
- A base de testes atual é o critério de não regressão.
- Não faz parte do escopo:
  - os tipos reservados `maven-*` e `microservice-*`;
  - o catálogo e os templates de contrato;
  - o redesenho do sandbox, lock, journal e rollback;
  - a configuração global fora dos domínios;
  - a remoção de código morto;
  - a atualização de specs históricas.
- A política declarada é a fonte única para a cópia seletiva.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Módulo | Parte separada da aplicação, com uma responsabilidade própria. | User Story 1 |
| Domínio | Área de negócio que agrupa as regras e os dados de um assunto. | User Story 2 |
| Módulo raiz | Projeto principal que recebe os domínios filhos. | User Story 2 |
| Módulo filho | Domínio gerado dentro do módulo raiz. | User Story 2 |
| Sandbox | Pasta temporária isolada onde o módulo filho é gerado antes da cópia. | Requirements |
| Cópia seletiva | Cópia de apenas uma parte dos arquivos do sandbox para o pai. | User Story 2 |
| Política de exclusões | Lista declarada que diz o que não deve ser copiado. | User Story 1 |
| Contrato | Arquivo que descreve a entidade e os seus campos. | Requirements |
| Procedimento empacotado | Conjunto de instruções que o agente lê para executar a geração. | User Story 4 |
| `ApiStarter.java` | Classe de inicialização do módulo filho. | User Story 2 |
| `config/` | Pasta de configuração que pertence ao domínio. | User Story 2 |
