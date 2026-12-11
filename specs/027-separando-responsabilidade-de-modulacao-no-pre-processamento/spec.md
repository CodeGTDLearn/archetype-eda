# Feature Specification: Individualização da Responsabilidade de Modulação no Pré-Processamento

**Feature Branch**: `027-separando-responsabilidade-de-modulacao-no-pre-processamento`

**Created**: 2026-12-11

**Status**: Draft

**Input**: User description: "Individualizar a responsabilidade de modulação no procedimento de pré-processamento empacotado do archetype EDA, com um prompt próprio, a distinção entre a pasta de destino do domínio e o sandbox, e a atualização do README em todos os pontos afetados."

## Contexto do produto e compatibilidade

- **Produto/domínio**: o archetype (molde que gera projetos de aplicação a partir de um modelo) distribui um procedimento empacotado — um conjunto de prompts (instruções que o agente segue), lidos do JAR (o arquivo empacotado do archetype) — que orienta o agente antes da geração. A modulação (forma de dividir a aplicação em módulos) é o que esse procedimento passa a resolver em um prompt próprio.
- **Usuários e papéis**: mantenedor do archetype; agente de código (programa que lê o procedimento e executa a geração); operador (pessoa que fornece a spec, ou seja, a especificação da feature); times que usam o módulo gerado.
- **Funcionalidades existentes relevantes**: gates (verificações obrigatórias antes de seguir); formação do contrato (JSON que descreve a entidade e os campos); inferência de flags; `moduleType` (opção que escolhe o tipo de módulo: raiz ou filho) com `domain-root` (módulo raiz) e `domain-child` (módulo filho); sandbox (pasta temporária isolada onde o módulo filho é gerado); README (documentação pública do projeto).
- **Regras e restrições**: preservar o comportamento atual de `moduleType`; manter o procedimento como fonte da verdade; manter o README coerente com o procedimento; não alterar o pós-processador (script que ajusta arquivos depois da geração), o catálogo (lista de flags do archetype) nem os templates de contrato (modelos JSON de contrato); não corrigir as falhas pré-existentes da base.
- **Limites de compatibilidade**: o novo prompt entra na cadeia existente; o inventário (lista completa de arquivos do procedimento) e a ordem são atualizados; os prompts consumidores referenciam o novo dono; a contagem pública passa de 29 para 30 arquivos de procedimento; a distribuição passa de 2/7/10/6/4 para 2/8/10/6/4; a ordem global passa de 19 para 20 documentos.
- **Precedentes de sucesso e aceite**: a feature 026 de modulação de domínio; os testes de contrato do procedimento; os testes de consistência do README; a constitution (conjunto de princípios do projeto).
- **Non-goals e premissas**: não mudar a semântica de `moduleType`; não mudar o pós-processador, o catálogo ou os templates; não corrigir a base vermelha (base com testes falhando); não transformar a spec em inventário do sistema; não adicionar uma variante POSIX (padrão de sistemas operacionais parecidos com Unix) da command line (linha de comando); o README é a documentação pública oficial.
- **Fontes**: README.md; specs/024-remover-mecanismo-autenticacao-jwt/spec.md; specs/025-remover-mecanismo-logback-elk/spec.md; specs/026-monolith-modular-domain-modulation-support/spec.md; .specify/memory/constitution.md; .specify/init-options.json; .specify/extensions.yml; .specify/extensions/git/extension.yml; .specify/extensions/git/git-config.yml.
- **Lacunas**: a base tem 9 suítes (conjuntos de testes) vermelhas pré-existentes por encoding (codificação de texto) e drift (desvio entre o esperado e o real); corrigi-las não é requisito desta feature.

## Clarifications

### Session 2026-12-11

- Q: Onde o novo prompt de modulação entra na ordem canônica dos 20 documentos? → A: Antes da entrada de preparar coordenadas e destino, logo após a entrada de resolver nome e pacote (nova entrada 7).
- Q: Na Fase 1, o README já deve mostrar as novas contagens ou essa atualização fica restrita à Fase 2? → A: A Fase 1 atualiza só inventário, ordem e testes do procedimento; o README muda inteiro na Fase 2.
- Q: Como comprovar que a feature não piora a base com 9 suítes vermelhas? → A: Comparar a lista de suítes que falham antes e depois; nenhuma suíte nova pode falhar e as 9 antigas podem continuar falhando.
- Q: Com o novo prompt dono da modulação, o trecho de destino do prompt atual de coordenadas continua igual? → A: O prompt de coordenadas passa a consumir o estado `modulo_resolvido` e mantém só a mecânica de `outputDirectory`.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Procedimento com dono único de modulação e build no estado da base (Priority: P1)

Como mantenedor do archetype, quero que o procedimento empacotado tenha um prompt dedicado para a modulação, para que o agente resolva o tipo de módulo, o projeto pai, a pasta do domínio e o sandbox sem reconstruir a regra em vários pontos.

**Why this priority**: é o primeiro incremento. Sem um dono único, os prompts consumidores continuam ambíguos e a documentação pública não tem uma regra estável para descrever.

**Independent Test**: inspecionar o inventário do procedimento e os prompts consumidores; verificar que o contexto root/child (raiz/filho) é distinto; executar as verificações de contrato do procedimento e comparar com a base.

**Entra**: prompt dedicado de modulação; atualização do mapa, da ordem e do inventário; referências nos prompts de preparação das coordenadas, comando, execução, verificação e relatório; testes de contrato que verificam a contagem do inventário; preservação do comportamento de `moduleType`.

**Fica para a fase seguinte**: a atualização da estrutura, da linha do tempo e do glossário do README; esta fase não altera o README.

**Acceptance Scenarios**:

1. **Given** uma spec com `moduleType=domain-child` e um projeto pai válido, **When** o procedimento resolve o contexto do módulo, **Then** o projeto pai, o `targetDomainDir` (pasta do domínio no projeto pai) e o sandbox são distintos e explícitos.
2. **Given** uma spec com `moduleType=domain-root`, **When** o procedimento resolve o contexto, **Then** o módulo usa o destino da spec como saída e nenhum pai é exigido.
3. **Given** o inventário do procedimento, **When** a equipe conta arquivos e documentos, **Then** existem 30 arquivos, 24 Markdown, 6 JSON e 20 documentos na distribuição 2/8/10/6/4.
4. **Given** o procedimento alterado, **When** as verificações de contrato rodam, **Then** a lista de suítes vermelhas não ganha nenhuma suíte nova além das 9 da base.
5. **Given** a ordem canônica do procedimento, **When** o novo prompt de modulação é inserido, **Then** ele ocupa a entrada 7, imediatamente antes da preparação das coordenadas do módulo, e as entradas seguintes são deslocadas.
6. **Given** a preparação das coordenadas, **When** ela monta o `outputDirectory`, **Then** consome o estado `modulo_resolvido` e não repete a regra de pai, destino e sandbox.

---

### User Story 2 - Fase 2 — README: estrutura, linha do tempo e glossário (Priority: P2)

Como leitor da documentação pública, quero que a estrutura, a linha do tempo e o glossário do README reflitam o novo prompt e as contagens, para entender a cadeia sem procurar em vários lugares.

**Why this priority**: depois que o procedimento tem um dono, a documentação pública precisa refletir a estrutura; antes disso, o README descreveria uma organização instável.

**Independent Test**: ler o README e comparar a linha do tempo, as contagens e o glossário com o inventário do procedimento.

**Entra**: tabela de tecnologias; visão geral da linha do tempo; contagens da cadeia de prompts; lista dos documentos na ordem; glossário.

**Fica para a fase seguinte**: a descrição da pasta de prompts e a seção de modulação.

**Acceptance Scenarios**:

1. **Given** o README atualizado, **When** a linha do tempo é lida, **Then** ela declara 20 documentos e o novo prompt na posição correta.
2. **Given** as contagens públicas, **When** elas são comparadas com a árvore, **Then** os valores são 30 arquivos, 24 Markdown, 6 JSON e 2/8/10/6/4.
3. **Given** o glossário, **When** ele é consultado, **Then** existe uma entrada para o prompt de modulação.

---

### User Story 3 - Fase 3 — README: pasta de prompts e seção de modulação (Priority: P3)

Como leitor, quero que a descrição da pasta de prompts e a seção de modulação expliquem o prompt dedicado e a fronteira com a formação do contrato.

**Why this priority**: depois da estrutura, é necessário explicar o papel do novo prompt e evitar que a modulação pareça uma regra de contrato.

**Independent Test**: ler a descrição da pasta e a seção de modulação; conferir as referências ao prompt dedicado e ao estado `modulo_resolvido` (estado com tipo, pai, destino do domínio e sandbox); executar a verificação de consistência da seção.

**Entra**: descrição da pasta de prompts; descrição do 02-procedimento-do-agente; seção de modulação; fronteira das regras de formação do contrato; teste de consistência da seção.

**Fica para a fase seguinte**: a seção da flag `moduleType`, a allowlist e o grafo de dependências.

**Acceptance Scenarios**:

1. **Given** a descrição da pasta de prompts, **When** ela é lida, **Then** cita o prompt dedicado e o estado `modulo_resolvido`.
2. **Given** a seção de modulação, **When** ela é lida, **Then** cita `targetDomainDir` e a fronteira com a formação do contrato.
3. **Given** a seção atualizada, **When** a verificação de consistência roda, **Then** ela passa e não há regra duplicada.

---

### User Story 4 - Fase 4 — README: flags, allowlist e grafo (Priority: P4)

Como mantenedor, quero que a referência da flag `moduleType`, a nota de `entity_name` (nome da entidade) e o grafo de dependências (mapa de quem depende de quem) apontem para o novo dono da modulação.

**Why this priority**: as referências da flag e do grafo precisam ficar coerentes com a nova organização para não induzir o leitor ao erro.

**Independent Test**: ler a seção da flag, a nota de `entity_name` e o grafo; comparar com o prompt de modulação e com a allowlist (lista de permissões).

**Entra**: seção da flag `moduleType`; nota de derivação de `entity_name`; grafo de dependências.

**Fica para a fase seguinte**: as contagens de build e o sanity check.

**Acceptance Scenarios**:

1. **Given** a seção da flag `moduleType`, **When** ela é lida, **Then** declara a resolução e a dependência do contexto.
2. **Given** a nota de derivação de `entity_name`, **When** ela é lida, **Then** cita a seção correta da allowlist.
3. **Given** o grafo de dependências, **When** ele é lido, **Then** usa `targetDomainDir` e o prompt dedicado.

---

### User Story 5 - Fase 5 — README: build e sanity check (Priority: P5)

Como mantenedor, quero que as referências de build (processo de montagem do pacote) e de verificação do JAR instalado usem a nova contagem de arquivos do procedimento.

**Why this priority**: é a última verificação de consistência pública; sem ela, o README pode continuar prometendo 29 arquivos.

**Independent Test**: ler as regras de build e o sanity check (verificação rápida de sanidade); comparar a contagem com o inventário do procedimento.

**Entra**: regras estruturais do build; sanity check completo.

**Fica para a fase seguinte**: não há fase seguinte; esta é a fase final.

**Acceptance Scenarios**:

1. **Given** as regras de build, **When** elas são lidas, **Then** citam 30 arquivos, 24 Markdown e 6 JSON.
2. **Given** o sanity check, **When** ele é lido, **Then** cita 30 arquivos de procedimento.
3. **Given** os dois pontos, **When** eles são comparados com a árvore, **Then** não há referência antiga a 29.

---

### Edge Cases

- O README já tem conteúdo e formatação próprios; a atualização preserva o que não pertence à modulação.
- O inventário do procedimento pode estar dessincronizado; mapa, ordem, contagens e README devem ser atualizados juntos.
- A base já tem suítes vermelhas; a feature não pode acrescentar nenhuma suíte nova à lista de falhas.
- Um contexto `domain-child` sem projeto pai válido deve ser recusado com mensagem clara, sem presumir o pai.
- Um contexto `domain-root` não deve exigir projeto pai nem sandbox.
- O comportamento existente de `moduleType` não pode mudar.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: O procedimento empacotado MUST ter um prompt dedicado que seja o único dono da resolução de modulação.
- **FR-002**: O prompt dedicado MUST distinguir o `targetDomainDir` do `outputDirectory` (pasta de saída) e do sandbox de geração.
- **FR-003**: O prompt dedicado MUST descobrir e validar o projeto pai antes da geração, sem presumir o caminho.
- **FR-004**: Os prompts de preparação das coordenadas, comando, execução, verificação e relatório MUST consumir o mesmo contexto de modulação (`modulo_resolvido`), sem repetir a regra completa; a preparação das coordenadas mantém apenas a mecânica de `outputDirectory`.
- **FR-005**: O inventário e a ordem do procedimento MUST incluir o novo prompt como entrada 7 da ordem canônica, imediatamente antes da preparação das coordenadas do módulo, deslocando as entradas seguintes; as contagens públicas MUST refletir 30 arquivos, 24 Markdown, 6 JSON, 20 documentos e distribuição 2/8/10/6/4.
- **FR-006**: O README MUST descrever o novo prompt, a ordem, as contagens e a fronteira da modulação em todas as seções afetadas: estrutura, linha do tempo, glossário, pasta de prompts, modulação, flag, allowlist, grafo, build e sanity check.
- **FR-007**: A feature MUST preservar o comportamento atual de `moduleType` e MUST NOT alterar o pós-processador, o catálogo ou os templates de contrato.
- **FR-008**: A feature MUST NOT introduzir nenhuma suíte nova falhando: a lista de suítes vermelhas depois da feature MUST conter, no máximo, as mesmas 9 suítes vermelhas da base.
- **FR-009**: A atualização do README MUST preservar o conteúdo e o formato existentes que não pertencem à modulação.
- **FR-010**: O procedimento e o README MUST concordar sobre a verificação e o relatório dos contextos `domain-root` e `domain-child`.

### Key Entities

- **Prompt de modulação**: dono único do tipo de módulo, do projeto pai, do destino do domínio e do sandbox.
- **Contexto de resolução de módulo**: conjunto de tipo, pai, `targetDomainDir`, saída/sandbox e comando de verificação.
- **Inventário do procedimento**: lista, ordem, distribuição e contagens dos arquivos do procedimento.
- **Documentação pública**: README e suas seções afetadas.
- **Comportamento existente de `moduleType`**: invariante que não pode ser alterado por esta feature.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: Um leitor ou agente identifica exatamente um dono da modulação no procedimento em 100% das referências verificadas.
- **SC-002**: Em todos os cenários `domain-root` e `domain-child`, o destino do domínio e o sandbox são distinguíveis sem ambiguidade.
- **SC-003**: O inventário do procedimento e o README concordam com 30 arquivos, 24 Markdown, 6 JSON, 20 documentos e distribuição 2/8/10/6/4.
- **SC-004**: As seções afetadas do README citam o prompt dedicado e não mantêm referências antigas a 19 documentos ou 29 arquivos nesses pontos.
- **SC-005**: Nenhuma suíte nova aparece falhando: a lista de suítes vermelhas comparada por nome antes e depois contém, no máximo, as mesmas 9 suítes da base.
- **SC-006**: O mantenedor consegue rastrear a regra de modulação até um único prompt e uma única seção pública.

## Assumptions

- O README é a documentação pública oficial do produto.
- O procedimento empacotado é a fonte da verdade para o agente.
- A mudança de 29 para 30 arquivos de procedimento é intencional.
- A base tem 9 suítes vermelhas pré-existentes; corrigi-las não faz parte desta feature.
- O comportamento de `moduleType`, do pós-processador, do catálogo e dos templates de contrato permanece o mesmo.
- As specs 026, 025 e 024 e a constitution continuam válidas.
- O conteúdo atual do README é preservado fora dos pontos afetados pela modulação.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Modulação | Forma de dividir a aplicação em módulos. | Contexto e Fase 1. |
| `moduleType` | Opção que escolhe o tipo de módulo: raiz ou filho. | Contexto e Fase 1. |
| `targetDomainDir` | Pasta do domínio dentro do projeto pai. | Fase 1. |
| Sandbox | Pasta temporária isolada onde o módulo filho é gerado. | Contexto e Fase 1. |
| Procedimento empacotado | Conjunto de instruções que o agente lê do JAR. | Contexto e Fase 1. |
| Agente de código | Programa que lê o procedimento e executa a geração. | Contexto. |
| JAR | Arquivo empacotado do archetype. | Contexto e Fase 5. |
| Contrato | JSON que descreve a entidade e os campos. | Contexto. |
| Gate | Verificação obrigatória antes de seguir. | Contexto. |
| README | Documentação pública do projeto. | Contexto e Fases 2 a 5. |
| Módulo raiz | Projeto que recebe domínios filhos. | Contexto e Fase 1. |
| Módulo filho | Domínio gerado dentro de um módulo raiz. | Contexto e Fase 1. |
| `modulo_resolvido` | Estado com tipo, pai, destino do domínio e sandbox. | Fase 1, Fase 3 e FR-004. |
| Prompt | Instrução que o agente segue. | Contexto e Fase 1. |
| Pós-processador | Script que ajusta arquivos depois da geração. | Contexto. |
| Catálogo | Lista de flags do archetype. | Contexto. |
| Template de contrato | Modelo JSON de contrato. | Contexto. |
| Archetype | Molde que gera projetos de aplicação a partir de um modelo. | Contexto. |
| Spec | Especificação da feature. | Contexto. |
| Suíte | Conjunto de testes. | Contexto e Assumptions. |
| Inventário | Lista completa de arquivos do procedimento. | Contexto e Fase 1. |
| Allowlist | Lista de permissões. | Fase 4. |
| Sanity check | Verificação rápida de sanidade. | Fase 5. |
| Build | Processo de montagem do pacote. | Fase 5. |
| Grafo de dependências | Mapa de quem depende de quem. | Fase 4. |