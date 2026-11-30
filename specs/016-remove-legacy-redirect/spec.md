# Feature Specification: Remover o Redirect Legado do Procedimento Empacotado

**Feature Branch**: `016-remove-legacy-redirect`

**Created**: 2026-11-30

**Status**: Draft

**Input**: User description: "Remover definitivamente o redirect legado (arquivo-ponte que só aponta para outro arquivo) do procedimento empacotado. A remoção abrange o arquivo `src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md` e as pastas `utils/` e `01-entrada-inicializacao/` que ficarem vazias. Nenhum redirect substituto deve ser criado."

## Contexto e Problema

- Este produto é um archetype (molde de projeto que gera outros projetos a partir de um modelo). O archetype gera módulos de API (Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro) Spring Boot e carrega, dentro de um JAR (Java Archive: arquivo compactado que reúne o archetype e os recursos que viajam com ele), um procedimento empacotado (conjunto de 19 arquivos de instrução que o agente lê de dentro do JAR). O agente é o programa que lê instruções e executa tarefas.
- O procedimento já foi movido para a raiz `llm-maven-flags-inference/`. Ele tem 19 arquivos: 13 documentos Markdown (formato de texto simples com marcações leves, usado nos documentos do procedimento) e 6 arquivos JSON (JavaScript Object Notation: formato de texto simples para dados estruturados).
- Os 19 arquivos ficam em 4 subpastas: `01-inicializacao` com 2 arquivos, `02-procedimento-do-agente` com 5, `03-regras-de-formacao-do-contrato` com 6 e `04-templates-de-contrato` com 6.
- O índice (documento que lista os 19 arquivos, sua ordem de leitura e o papel de cada um) tem 19 linhas e é a única fonte da ordem de leitura.
- Para não quebrar consumidores antigos, o caminho antigo ainda mantém um redirect legado (arquivo-ponte mantido no caminho antigo só para apontar para o destino novo): `src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md`. Esse arquivo é um stub (arquivo mínimo que não tem regra própria e só aponta para outro arquivo).
- O caminho antigo `utils/` é a raiz legada (caminho antigo `utils/` que deixou de ser a raiz do procedimento). Ele já não é a raiz operacional e só existe por causa do redirect.
- Quatro suítes de verificação (script de checagem automática que falha o build, ou processo de compilação e empacotamento, quando uma regra é violada) ainda tratam o redirect como parte esperada do procedimento: `PathRenameContractTest`, `ProcedureEntryRenameContractTest`, `ContractRuleRenameContractTest` e `ContractTemplateRenameContractTest`. Elas exigem o stub em asserções (verificações que o script faz e que devem ser verdadeiras) e citam o redirect em comentários de cabeçalho, variáveis e mensagens.
- A dívida de compatibilidade já dura várias features. O caminho antigo duplica a raiz, aumenta o pacote e mantém protegido um arquivo que ninguém deve mais usar.
- A remoção quebra prompts (textos de instrução enviados ao agente) e specs (documentos de especificação de funcionalidades) antigos que citam `utils/`. Essa quebra é aceita de forma explícita. A correção para esses consumidores é apontar para `llm-maven-flags-inference/01-inicializacao/00-entry-point.md`, fora deste produto.
- O resultado esperado é uma única raiz, sem caminho duplicado, com uma guarda anti-drift (guarda automática que impede o retorno de nomes ou caminhos antigos) que falha se o caminho antigo voltar na árvore-fonte (conjunto de arquivos do projeto em `src/`, antes de qualquer build), em `target/classes` (pasta de saída do build, onde os recursos copiados ficam prontos para o JAR) ou no artefato instalado (arquivo final publicado no repositório local, a pasta do Maven que guarda os artefatos no computador). A guarda no artefato instalado roda em modo opt-in (modo que só é ativado quando alguém pede explicitamente, como `-Deda.verify.installed.jar=true`, uma propriedade, ou seja, uma opção de configuração passada ao comando).

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Remover o redirect e provar a ausência na árvore (Priority: P1)

Como mantenedor do archetype, quando apago o redirect legado e as pastas que ficam vazias, quero que o procedimento tenha uma única raiz e que o build continue verde, para que o caminho antigo deixe de existir na fonte e na saída do build.

**Why this priority**: é a menor fatia que entrega valor de ponta a ponta. Sem o arquivo e sem as pastas, o caminho antigo desaparece da árvore e do pacote. As fases seguintes só limpam textos e ampliam a guarda.

**Independent Test**: apagar o redirect e as pastas vazias, rodar `mvn -B clean test` e conferir que `utils/` não existe em `src/main/resources` nem em `target/classes`, que o procedimento mantém 19 arquivos e que o índice mantém 19 linhas.

**Objetivo**: apagar o redirect legado e as pastas vazias, deixar o procedimento com 19 arquivos e manter o build verde.

**O que entra**:

- Exclusão de `src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md`.
- Exclusão da pasta `utils/` e da pasta `01-entrada-inicializacao/` quando ficarem vazias.
- Nas quatro suítes citadas, substituição da asserção que exige o stub por asserção de ausência da raiz legada em `src/main/resources` e em `target/classes`.
- Remoção das asserções que dependem do conteúdo do redirect para provar a árvore.

**O que fica para a fase seguinte**: a purga das citações textuais residuais ao redirect nas suítes (cabeçalhos, nomes de variáveis, mensagens e listas) e a guarda no JAR instalado.

**Resultado mensurável**: 0 arquivos sob `utils/`; 19 arquivos, 13 Markdown e 6 JSON em 4 subpastas, com 2 em `01-inicializacao` e 5 em `02-procedimento-do-agente`; índice com 19 linhas; `mvn -B clean test` verde.

**Acceptance Scenarios**:

1. **Given** o arquivo do redirect legado, **When** a fase é aplicada, **Then** o arquivo não existe mais, e as pastas `utils/` e `01-entrada-inicializacao/` também não existem quando ficam vazias.
2. **Given** a árvore-fonte e a saída do build, **When** o build é executado do zero, **Then** o caminho `utils/` não existe em `src/main/resources` nem em `target/classes`.
3. **Given** as quatro suítes citadas, **When** elas são executadas, **Then** nenhuma asserção exige a existência do stub e todas passam.
4. **Given** o procedimento empacotado, **When** a árvore é contada, **Then** há 19 arquivos, 13 Markdown e 6 JSON em 4 subpastas, com 2 arquivos em `01-inicializacao` e 5 em `02-procedimento-do-agente`.
5. **Given** o índice, **When** ele é lido, **Then** continua com 19 linhas, na mesma ordem e com os mesmos papéis.
6. **Given** a remoção concluída, **When** qualquer caminho do projeto é procurado, **Then** nenhum redirect substituto foi criado.

---

### User Story 2 - Fase 2 — Purga total das referências ao redirect nas suítes (Priority: P2)

Como mantenedor do archetype, quando removo toda menção ao redirect nas quatro suítes, quero que a única postura delas seja a de ausência, para que nenhuma suíte proteja um arquivo que não deve existir e para que a leitura do código não sugira um caminho alternativo.

**Why this priority**: completa a mudança de postura das suítes. A Fase 1 já remove o arquivo; esta fase garante que nenhuma asserção, variável, mensagem ou comentário trate o redirect como parte do procedimento.

**Independent Test**: ler as quatro suítes e conferir que não há referência operacional ao redirect, que a ausência da raiz legada é verificada nas duas árvores e que as asserções negativas contra nomes antigos continuam ativas; rodar `mvn -B clean test`.

**Objetivo**: remover toda menção operacional ao redirect nas quatro suítes citadas, de modo que a única postura seja a de ausência.

**O que entra**:

- Purga de comentários de cabeçalho, variáveis, mensagens de saída, listas de arquivos e textos auxiliares que citem o redirect ou o stub.
- Manutenção das asserções negativas contra os nomes antigos de pasta e de arquivo, inclusive as duas que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest`.
- Ajuste de nomes de verificações para descrever ausência, não existência.

**O que fica para a fase seguinte**: a verificação do JAR instalado em modo opt-in e o fechamento com a bateria completa de comandos.

**Resultado mensurável**: 0 referências operacionais ao redirect e 0 exigências de stub nas quatro suítes; as asserções negativas de nomes antigos seguem presentes e ativas; `mvn -B clean test` verde.

**Acceptance Scenarios**:

1. **Given** as quatro suítes, **When** os arquivos são lidos por inteiro, **Then** não há referência operacional ao redirect, inclusive nos comentários de cabeçalho, nos nomes de variáveis, nas mensagens e nas listas.
2. **Given** as quatro suítes, **When** elas verificam a árvore, **Then** a ausência da raiz legada é verificada em `src/main/resources` e em `target/classes`.
3. **Given** as asserções negativas de nomes antigos, **When** as suítes são executadas, **Then** os nomes antigos de pasta e de arquivo continuam proibidos, inclusive os dois casos que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest`.
4. **Given** a fase concluída, **When** o diff (lista de diferenças entre os arquivos atuais e os anteriores) é inspecionado, **Then** nenhum arquivo do projeto além das quatro suítes foi alterado.

---

### User Story 3 - Fase 3 — Ausência no JAR instalado e verificação final (Priority: P3)

Como mantenedor do archetype, quando verifico o artefato instalado e executo a bateria completa de comandos, quero provar que o pacote publicado não carrega o caminho antigo, para encerrar a dívida de compatibilidade com evidência no artefato e não apenas na árvore.

**Why this priority**: é a fase de fechamento. Ela cobre a saída final do produto, o JAR instalado no repositório local, e confirma que as fases anteriores não quebraram nenhuma contagem nem nenhuma guarda.

**Independent Test**: executar `mvn -B clean test`, `mvn -B clean install` e `mvn -B test -Deda.verify.installed.jar=true`, depois abrir o JAR instalado e conferir 0 entradas `utils/` e 19 de 19 arquivos do procedimento.

**Objetivo**: provar que o artefato instalado não carrega a raiz legada e fechar a feature com a bateria completa de comandos.

**O que entra**:

- No modo opt-in, verificação de 0 entradas `utils/` no JAR instalado e dos 19 arquivos do procedimento com o ponto de entrada novo.
- Execução de `mvn -B clean test`, `mvn -B clean install` e `mvn -B test -Deda.verify.installed.jar=true`.
- Conferência final de 19 arquivos, índice com 19 linhas, zero ocorrências do caminho legado em `src/`, `README.md` e `pom.xml`, exceto as próprias guardas anti-drift, e nenhuma alteração em `README.md`, `pom.xml`, código de produção ou nos 19 arquivos.

**O que fica para a fase seguinte**: não há fase seguinte; esta é a fase de fechamento.

**Resultado mensurável**: 0 entradas `utils/` no JAR; 19 de 19 arquivos presentes no artefato; três comandos verdes; 0 ocorrências do caminho legado fora das guardas.

**Acceptance Scenarios**:

1. **Given** o JAR instalado, **When** o modo opt-in é ativado, **Then** o artefato tem 0 entradas `utils/` e 19 de 19 arquivos do procedimento, com o ponto de entrada `llm-maven-flags-inference/01-inicializacao/00-entry-point.md`.
2. **Given** a bateria de comandos, **When** os três comandos são executados na ordem definida, **Then** `mvn -B clean test`, `mvn -B clean install` e `mvn -B test -Deda.verify.installed.jar=true` terminam sem falhas.
3. **Given** o projeto após a bateria, **When** `src/`, `README.md` e `pom.xml` são procurados, **Then** há 0 ocorrências do caminho `utils/`, exceto as guardas anti-drift que proíbem esse caminho.
4. **Given** o procedimento e o índice, **When** a conferência final é feita, **Then** os 19 arquivos e as 19 linhas do índice permanecem íntegros.
5. **Given** o escopo declarado, **When** o diff final é inspecionado, **Then** nenhum arquivo fora do escopo foi tocado e nenhuma spec em `specs/` ou `specs/_archive/` foi reescrita.

---

### Edge Cases

- O redirect é apagado, mas a pasta `utils/` ou a pasta `01-entrada-inicializacao/` permanece vazia: o resultado viola a demanda; as duas pastas devem deixar de existir quando vazias.
- `target/classes` ainda guarda uma cópia antiga de `utils/` por causa de um build anterior: a verificação deve falhar até um build limpo; o aceite exige `mvn -B clean test` antes da conferência.
- O JAR instalado foi construído antes da remoção e continua com o caminho antigo: a verificação opt-in deve falhar; a correção é reinstalar com `mvn -B clean install` e repetir a checagem, seguindo o princípio de validar antes de culpar o código.
- Alguém cria um redirect substituto em outro caminho, por exemplo na raiz de recursos: a mudança viola a demanda e deve ser rejeitada.
- Uma suíte continua exigindo o stub para passar: a Fase 1 não foi concluída; a asserção deve ser convertida em verificação de ausência.
- A purga textual remove também as asserções negativas de nomes antigos: a guarda anti-drift é perdida; os dois casos que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest` devem permanecer.
- A contagem de 19 arquivos, de 13 Markdown, de 6 JSON ou de 4 subpastas muda: o resultado viola o invariante (regra que não pode mudar); a mudança deve ser rejeitada.
- O índice deixa de listar 19 linhas ou muda a ordem e os papéis: o resultado viola o invariante; a mudança deve ser rejeitada.
- O conteúdo de um dos 19 arquivos muda: o resultado sai do escopo; a mudança deve ser rejeitada.
- `README.md`, `pom.xml`, o código de produção ou uma spec histórica é alterado: o resultado sai do escopo; a mudança deve ser rejeitada.
- `target/` ou `graphify-out/` é editado à mão: o resultado viola a restrição de saída gerada; a mudança deve ser rejeitada.
- Um prompt ou uma spec antiga cita `utils/` e deixa de funcionar: a quebra é aceita; a correção é apontar para o novo ponto de entrada fora deste produto, sem criar redirect.
- O caminho é comparado com diferença de maiúsculas e minúsculas: a checagem deve considerar o caminho exato `utils/`.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: O arquivo `src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md` MUST ser removido.
- **FR-002**: As pastas `src/main/resources/utils/` e `src/main/resources/utils/01-entrada-inicializacao/` MUST ser removidas quando ficarem vazias.
- **FR-003**: Nenhum redirect substituto, atalho ou arquivo-ponte MUST ser criado em qualquer caminho do projeto.
- **FR-004**: `llm-maven-flags-inference/` MUST permanecer como a única raiz do procedimento, com exatamente 19 arquivos, sendo 13 Markdown e 6 JSON.
- **FR-005**: O procedimento MUST manter as 4 subpastas `01-inicializacao`, `02-procedimento-do-agente`, `03-regras-de-formacao-do-contrato` e `04-templates-de-contrato`, com 2 arquivos em `01-inicializacao` e 5 em `02-procedimento-do-agente`.
- **FR-006**: O índice `llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md` MUST continuar com 19 linhas, na mesma ordem e com os mesmos papéis.
- **FR-007**: Nenhum dos 19 arquivos do procedimento MUST ser renomeado, editado, criado ou removido; apenas o redirect legado sai.
- **FR-008**: As quatro suítes `PathRenameContractTest`, `ProcedureEntryRenameContractTest`, `ContractRuleRenameContractTest` e `ContractTemplateRenameContractTest` MUST NOT exigir a existência do stub para passar.
- **FR-009**: As quatro suítes MUST NOT conter referência operacional ao redirect legado ou ao stub, inclusive em comentários de cabeçalho, nomes de variáveis, mensagens de saída e listas. Ocorrências do caminho legado são permitidas apenas dentro de guardas anti-drift que proíbem esse caminho.
- **FR-010**: As quatro suítes MUST verificar a ausência da raiz legada em `src/main/resources` e em `target/classes`.
- **FR-011**: No modo opt-in ativado por `-Deda.verify.installed.jar=true`, as suítes MUST verificar 0 entradas `utils/` no JAR instalado e os 19 arquivos do procedimento com o ponto de entrada `llm-maven-flags-inference/01-inicializacao/00-entry-point.md`.
- **FR-012**: As asserções negativas contra os nomes antigos de pasta e de arquivo MUST permanecer ativas, inclusive as duas que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest`.
- **FR-013**: `mvn -B clean test`, depois `mvn -B clean install` e depois `mvn -B test -Deda.verify.installed.jar=true` MUST terminar sem falhas.
- **FR-014**: MUST haver 0 ocorrências do caminho `utils/` em `src/`, `README.md` e `pom.xml`, exceto as próprias guardas anti-drift nas quatro suítes que proíbem esse caminho.
- **FR-015**: `README.md`, `pom.xml`, o código de produção e os 19 arquivos do procedimento MUST permanecer inalterados.
- **FR-016**: As specs existentes em `specs/` e `specs/_archive/` MUST NOT ser reescritas; esta feature supera apenas os requisitos de redirect legado das specs 006, 010 e 011.
- **FR-017**: Consumidores antigos que citam `utils/` MUST ser corrigidos fora deste produto, apontando para `llm-maven-flags-inference/01-inicializacao/00-entry-point.md`; nenhum redirect dentro do produto MUST atender esses consumidores.
- **FR-018**: As pastas `target/` e `graphify-out/` MUST NOT ser editadas à mão; elas são saídas geradas.
- **FR-019**: A verificação do JAR instalado MUST continuar sendo opt-in, ativada somente pela propriedade `eda.verify.installed.jar=true`, e MUST NOT virar um bloqueio obrigatório do build comum.
- **FR-020**: A falha em qualquer uma das guardas de contagem, de ausência da raiz legada ou de preservação do conteúdo MUST interromper o build com mensagem que identifique a regra violada.

### Key Entities

- **Redirect legado**: arquivo-ponte que existe no caminho antigo apenas para apontar ao novo ponto de entrada; é o único arquivo removido nesta feature.
- **Procedimento empacotado**: conjunto de 19 arquivos em 4 subpastas, 13 Markdown e 6 JSON, que viaja no JAR e é lido pelo agente.
- **Índice**: documento que lista os 19 arquivos, a ordem de leitura e o papel de cada um; tem 19 linhas e é a única fonte da ordem.
- **Suíte de verificação**: script de checagem automática que falha o build quando uma regra é violada.
- **Árvore-fonte**: conjunto de arquivos do projeto em `src/`, antes de qualquer build.
- **`target/classes`**: pasta de saída do build, onde os recursos copiados ficam prontos para o JAR.
- **JAR instalado**: artefato publicado no repositório local, verificado apenas no modo opt-in.
- **Guarda anti-drift**: asserção que proíbe o retorno de um nome ou caminho antigo; permanece mesmo depois da remoção do redirect.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 0 arquivos sob `utils/` na árvore-fonte e 0 entradas `utils/` em `target/classes` após um build limpo.
- **SC-002**: 0 entradas `utils/` no JAR instalado no modo opt-in.
- **SC-003**: 0 redirects substitutos criados em qualquer caminho do projeto.
- **SC-004**: 19 de 19 arquivos preservados, sendo 13 Markdown e 6 JSON, em 4 subpastas, com 2 arquivos em `01-inicializacao` e 5 em `02-procedimento-do-agente`.
- **SC-005**: 19 de 19 linhas do índice preservadas, na mesma ordem e com os mesmos papéis.
- **SC-006**: 0 asserções que exigem o stub e 0 referências operacionais ao redirect nas quatro suítes; as guardas anti-drift contra os nomes antigos continuam ativas.
- **SC-007**: 3 de 3 comandos da bateria final terminam sem falhas, na ordem `mvn -B clean test`, `mvn -B clean install` e `mvn -B test -Deda.verify.installed.jar=true`.
- **SC-008**: 0 ocorrências do caminho `utils/` em `src/`, `README.md` e `pom.xml`, exceto as guardas anti-drift que proíbem esse caminho.
- **SC-009**: 0 alterações em `README.md`, `pom.xml`, no código de produção e nos 19 arquivos do procedimento.
- **SC-010**: 0 specs reescritas em `specs/` e `specs/_archive/`.
- **SC-011**: 100% das verificações das quatro suítes passam nos três comandos da bateria final.

## Assumptions

- A raiz `llm-maven-flags-inference/` já é a única raiz operacional do procedimento.
- Os 19 arquivos atuais são suficientes sem o redirect; nenhum conteúdo precisa ser movido para outro arquivo.
- A quebra de prompts e specs antigos que citam `utils/` é uma consequência intencional e aceita.
- As quatro suítes já possuem o padrão de asserção negativa contra nomes antigos; a mudança reaproveita esse padrão.
- O modo opt-in do JAR continua sendo ativado pela propriedade `eda.verify.installed.jar=true` e não é bloqueio obrigatório do build comum.
- O build limpo remove qualquer resíduo antigo de `target/classes`; resíduos de builds anteriores não contam como estado final.
- A correção dos consumidores antigos acontece fora deste produto e não gera trabalho de compatibilidade dentro do archetype.
- O ambiente de build tem Maven (ferramenta que compila o projeto e executa os testes) disponível e consegue instalar o artefato no repositório local.

## Out of Scope

- Criar qualquer redirect substituto, atalho ou arquivo de compatibilidade.
- Renomear, criar, remover ou editar qualquer um dos 19 arquivos do procedimento.
- Alterar `README.md`, `pom.xml` ou o código de produção.
- Reescrever specs existentes em `specs/` e `specs/_archive/`.
- Editar `target/` ou `graphify-out/` à mão.
- Alterar regras de formação do contrato, catálogo, templates ou o índice além da contagem já vigente.
- Corrigir prompts ou specs antigos que citam `utils/`; a correção é externa ao produto.
- Transformar a verificação do JAR instalado em bloqueio obrigatório do build comum.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo. | Contexto e Problema; Cenários e Testes |
| JAR | Arquivo compactado que reúne o archetype e os recursos que viajam com ele. | Contexto e Problema; Requisitos; Critérios de Sucesso |
| Procedimento empacotado | Conjunto de 19 arquivos de instrução que o agente lê de dentro do JAR. | Contexto e Problema; Requisitos |
| Redirect legado | Arquivo-ponte mantido no caminho antigo só para apontar para o destino novo. | Contexto e Problema; Cenários e Testes; Requisitos |
| Stub | Arquivo mínimo que não tem regra própria e só aponta para outro arquivo. | Contexto e Problema; Cenários e Testes; Requisitos |
| Raiz legada | Caminho antigo `utils/` que deixou de ser a raiz do procedimento. | Contexto e Problema; Cenários e Testes; Requisitos |
| Árvore-fonte | Conjunto de arquivos do projeto em `src/`, antes de qualquer build. | Contexto e Problema; Cenários e Testes; Requisitos |
| `target/classes` | Pasta de saída do build, onde os recursos copiados ficam prontos para o JAR. | Contexto e Problema; Cenários e Testes; Requisitos |
| Suíte de verificação | Script de checagem automática que falha o build quando uma regra é violada. | Contexto e Problema; Cenários e Testes; Requisitos |
| Anti-drift | Guarda automática que impede o retorno de nomes ou caminhos antigos. | Contexto e Problema; Requisitos; Critérios de Sucesso |
| Opt-in | Modo que só é ativado quando alguém pede explicitamente, como `-Deda.verify.installed.jar=true`. | Contexto e Problema; Requisitos; Critérios de Sucesso |
| Índice | Documento que lista os 19 arquivos, sua ordem de leitura e o papel de cada um. | Contexto e Problema; Cenários e Testes; Requisitos |
| Markdown | Formato de texto simples com marcações leves, usado nos documentos do procedimento. | Contexto e Problema; Requisitos |
