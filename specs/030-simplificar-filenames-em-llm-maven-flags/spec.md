# Feature Specification: Nomes Curtos para as Quatro Referências Normativas do Procedimento Empacotado

**Feature Branch**: `030-simplificar-filenames-em-llm-maven-flags`

**Created**: 2026-12-16

**Status**: Draft

**Input**: User description: "Encurtar os quatro nomes das referências normativas da quinta subpasta do procedimento empacotado e atualizar todas as referências do trajeto — mapa, mensagens de parada, prompts, testes de contrato e specs históricas — sem alterar o conteúdo dos documentos, a contagem de 30 arquivos, a distribuição 2/8/10/6/4 nem o comportamento de geração."

## Contexto e Problema

- O archetype (molde que gera projetos de aplicação a partir de um modelo) é distribuído em um JAR (Java ARchive — arquivo empacotado que reúne o archetype e o procedimento). O JAR leva o procedimento empacotado (conjunto de instruções que o agente lê do JAR). Um agente de código (programa que lê o procedimento e executa a geração) segue essas instruções para gerar o projeto.
- Uma feature (funcionalidade entregue em uma rodada de trabalho; por exemplo, esta renomeação) é descrita por uma spec (especificação da feature; por exemplo, este documento). O operador (pessoa que fornece a spec) entrega a spec, e o agente usa o procedimento para gerar o módulo.
- O procedimento tem 30 arquivos: 24 Markdown (formato de texto simples com marcações leves), 6 JSON (JavaScript Object Notation — formato de texto para dados estruturados) e 20 documentos. A distribuição por subpasta (pasta dentro da pasta principal do procedimento) é 2/8/10/6/4: 2 arquivos na primeira subpasta, 8 na segunda, 10 na terceira, 6 na quarta e 4 na quinta. Os 6 JSON são modelos de contrato (JSON que descreve a entidade e os campos).
- A quinta subpasta, `05-referencias-normativas-do-procedimento/`, reúne as quatro referências normativas (cada uma é um documento que fixa uma regra do procedimento; por exemplo, o catálogo de paradas, que é a lista completa de códigos e mensagens). Os nomes atuais têm de 62 a 87 caracteres; os nomes novos têm de 37 a 43 caracteres.
- As referências são identificadas por A1, A2, A3 e A4, nomes curtos das quatro referências normativas.
- A referência A1 fixa o vocabulário controlado (lista fechada de termos e traduções; por exemplo, os 20 termos de A1).
- A referência A2 cataloga 18 códigos de parada (identificadores curtos da parada; por exemplo, STOP-IN-01) e 18 mensagens de parada (textos que interrompem o procedimento e explicam o motivo; por exemplo, a mensagem do código STOP-IN-01).
- A referência A3 declara os arquivos exigidos para a integridade (conjunto de arquivos que precisa existir para o procedimento funcionar; por exemplo, o catálogo e o pós-processador, que é o script que ajusta o projeto depois da geração).
- A referência A4 fixa as políticas de fontes da verdade (documentos que têm prioridade quando há conflito; por exemplo, o contrato vence a inferência, que é a dedução automática de um valor a partir da spec).
- A referência A4 também fixa as proibições (ações que o agente não pode fazer; por exemplo, inventar um valor que o contrato não tem), o determinismo (propriedade em que a mesma entrada produz a mesma saída; por exemplo, a mesma spec sempre gera as mesmas flags, que são opções passadas ao comando de geração, como `-Ddominio=pedido`) e a segurança (regras que evitam exposição de dados; por exemplo, não copiar credenciais).
- O mapa (documento que lista os arquivos e fixa a ordem; por exemplo, o arquivo 01 da primeira subpasta) é o inventário (lista completa e ordenada dos arquivos do procedimento; por exemplo, as 30 linhas do mapa) único e a única fonte da ordem de execução.
- As 18 mensagens de A2 apontam para A1. Vinte arquivos do procedimento têm 24 linhas de referências cruzadas. Referência cruzada é a citação de um arquivo dentro de outro; por exemplo, um prompt (texto de instrução que o agente executa em uma etapa) que aponta para A4. O mapa e A2 não entram nessas 24 linhas.
- Três suítes (conjuntos de testes) de teste de contrato (cada teste fixa um caminho ou comportamento esperado; por exemplo, uma linha que exige o caminho de A1) fixam os caminhos exatos: `BuildArtifactsTest`, `PathRenameContractTest` e `HardStopContractTest`.
- As specs históricas (especificações de features já concluídas) de `specs/017-recompose-procedure-files/` e `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/` citam os nomes antigos em 28 linhas de 9 arquivos. O trajeto (conjunto de arquivos que citam os nomes) é formado pelo mapa, pelas 18 mensagens, pelos 20 arquivos, pelas três suítes e pelas 9 specs.
- O build (processo de compilar, testar e empacotar) usa o Maven (ferramenta que compila o projeto e executa os testes): `mvn clean test` como baseline (estado atual dos testes antes da mudança; por exemplo, a execução verde antes da edição) e `mvn clean install -Darchetype.test.skip=true` para atualizar o JAR instalado (arquivo empacotado publicado no repositório local) sem rodar as fixtures (cenários de geração usados nos testes de integração).
- O README (documento de apresentação do projeto) cita a pasta e os identificadores A1 a A4 (nomes curtos das quatro referências normativas), não os nomes dos arquivos. Por isso, o README não muda.
- O problema: os nomes longos aumentam o erro de referência e tornam o procedimento difícil de citar.
- O valor: um único conjunto de nomes curtos, coerente no mapa, nas mensagens, nos prompts, nos testes e nas specs, sem perder o conteúdo normativo (regras, termos, códigos, mensagens e políticas que um documento fixa; por exemplo, os 20 termos de A1) nem mudar o comportamento de geração.
- O faseamento (divisão em fases) está nas quatro user stories (histórias de usuário; por exemplo, a Fase 1); cada fase (etapa fechada da entrega, com resultado próprio; por exemplo, a Fase 1 que renomeia os arquivos) tem objetivo, resultado e aceite próprios.

### Tabela de renomeação

| Referência | Nome atual | Nome novo |
|---|---|---|
| A1 | `01-definir-o-vocabulario-controlado-das-mensagens-de-parada.md` | `01-vocabulario-tecnico-das-paradas.md` |
| A2 | `02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md` | `02-catalogo-de-paradas-obrigatorias.md` |
| A3 | `03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md` | `03-arquivos-exigidos-para-integridade.md` |
| A4 | `04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md` | `04-politicas-e-seguranca-do-procedimento.md` |

Todos os caminhos são relativos a `llm-maven-flags-inference/`. Os quatro nomes novos preservam o numeral de dois dígitos, a extensão `.md` e a convenção de hífens. O maior nome novo tem 43 caracteres. O corte fica entre 40% e 51%.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Renomear os arquivos e atualizar mapa e testes (Priority: P1)

Como mantenedor do archetype, quando encurto os quatro nomes e atualizo o mapa e as três suítes de contrato, quero que os caminhos novos sejam os únicos usados nesses pontos, para que o inventário e o build continuem coerentes e a geração não mude.

**Why this priority**: é a primeira fatia porque define o destino dos nomes; as fases seguintes só conseguem atualizar as referências depois que os arquivos têm os nomes novos. Ela também mantém o baseline verde antes das demais edições.

**Depende de**: —.

**Independent Test**: listar a quinta subpasta e conferir os quatro caminhos novos e a ausência dos antigos; medir os comprimentos; ler o mapa e conferir as 5 linhas; executar as três suítes; contar o procedimento; procurar os nomes antigos em `src/test`.

**Objetivo**: encurtar os quatro nomes e manter o inventário e os testes de contrato coerentes.

**Entra**:

- Renomear A1 para `01-vocabulario-tecnico-das-paradas.md`, conforme a tabela de renomeação.
- Renomear A2 para `02-catalogo-de-paradas-obrigatorias.md`, conforme a tabela de renomeação.
- Renomear A3 para `03-arquivos-exigidos-para-integridade.md`, conforme a tabela de renomeação.
- Renomear A4 para `04-politicas-e-seguranca-do-procedimento.md`, conforme a tabela de renomeação.
- Atualizar as 5 linhas do mapa: as quatro entradas do inventário, nas posições 27 a 30, e a linha que cita A3 na regra de falha.
- Atualizar as 12 linhas das três suítes de contrato.
- Manter os 30 arquivos, 24 Markdown, 6 JSON, 20 documentos e a distribuição 2/8/10/6/4.
- Preservar o conteúdo normativo das quatro referências; nesta fase, apenas os nomes dos arquivos e as referências do mapa e dos testes mudam.

**Fica para a fase seguinte**: atualizar as 18 linhas de dicionário da A2.

**Resultado mensurável**: os quatro caminhos novos existem e os antigos não existem; o maior nome tem 43 caracteres; as três suítes passam; zero nomes antigos em `src/test`; o procedimento mantém 30 arquivos e a distribuição 2/8/10/6/4.

**Aceite**: os quatro caminhos e os comprimentos conferem (37, 38, 40 e 43 caracteres); o mapa lista os nomes novos; as três suítes passam; nenhuma referência antiga fica nos testes.

**Acceptance Scenarios**:

1. **Given** a quinta subpasta com os quatro nomes antigos, **When** a Fase 1 é aplicada, **Then** existem exatamente os quatro nomes novos, com extensão `.md` e numerais `01` a `04`, e nenhum dos quatro nomes antigos permanece como nome de arquivo.
2. **Given** os quatro nomes novos, **When** os comprimentos são medidos, **Then** eles têm 37, 38, 40 e 43 caracteres; o maior tem 43; o corte fica entre 40% e 51%.
3. **Given** o mapa, **When** ele é lido, **Then** lista 30 arquivos, com os quatro caminhos novos nas posições 27 a 30 e a referência a A3 na regra de falha atualizada, mantendo a ordem global.
4. **Given** as três suítes de contrato, **When** elas são executadas com os caminhos novos, **Then** as três passam e não há nome antigo em `src/test`.
5. **Given** o procedimento após a Fase 1, **When** os arquivos são contados, **Then** há 30 arquivos, 24 Markdown, 6 JSON, 20 documentos e a distribuição 2/8/10/6/4.

---

### User Story 2 - Fase 2 — Atualizar as mensagens de parada (Priority: P2)

Como mantenedor do archetype, quando substituo o caminho de A1 nas 18 mensagens de parada de A2, quero que o catálogo aponte para o dicionário novo, para que o agente encontre o vocabulário sem caminho quebrado.

**Why this priority**: A2 é o único catálogo de paradas; se ele apontar para o nome antigo, o agente perde a ligação com A1. A fase é independente das referências dos prompts.

**Depende de**: Fase 1.

**Independent Test**: contar as 18 linhas de dicionário de A2; conferir o caminho novo nas 18 e o antigo em zero; contar 18 códigos e 18 mensagens; comparar o restante do conteúdo.

**Objetivo**: atualizar as 18 referências ao dicionário A1 nas mensagens de parada.

**Entra**:

- Substituir o caminho antigo de A1 pelo novo nas 18 linhas `Dicionário` da A2.
- Manter os 18 códigos, as 18 mensagens, os campos, os exemplos e as opções.
- Manter a A2 na quinta subpasta, com o nome novo.

**Fica para a fase seguinte**: atualizar as referências cruzadas dos prompts.

**Resultado mensurável**: 18 ocorrências do caminho novo de A1; zero do antigo; a A2 continua com 18 códigos e 18 mensagens.

**Aceite**: a contagem confere; a A2 continua com 18 códigos e 18 mensagens; nenhuma regra ou texto de mensagem muda.

**Acceptance Scenarios**:

1. **Given** a A2 com 18 linhas de dicionário apontando para o nome antigo de A1, **When** a Fase 2 é aplicada, **Then** as 18 linhas apontam para o nome novo e zero linhas apontam para o antigo.
2. **Given** a A2 atualizada, **When** os códigos e as mensagens são contados, **Then** há 18 códigos e 18 mensagens.
3. **Given** a A2 antes e depois da fase, **When** o conteúdo é comparado, **Then** apenas o token de caminho de A1 nas 18 linhas de dicionário mudou; termos, campos, exemplos, opções e textos das mensagens permanecem iguais.
4. **Given** a A1, **When** ela é lida, **Then** continua com os 20 termos e o nome novo.

---

### User Story 3 - Fase 3 — Atualizar as referências cruzadas do procedimento (Priority: P3)

Como agente de código, quando leio os 20 arquivos do procedimento com referências cruzadas, quero encontrar os nomes novos em todas as 24 linhas, para seguir de um arquivo a outro sem caminho quebrado.

**Why this priority**: os prompts são a cadeia que o agente executa; uma referência antiga interrompe a leitura. O mapa e A2 já foram atualizados nas fases anteriores.

**Depende de**: Fases 1 e 2.

**Independent Test**: procurar os quatro nomes antigos nos 20 arquivos; conferir zero; contar 24 linhas com os nomes novos; conferir que o mapa e A2 não são tocados nesta fase; contar 30 arquivos.

**Objetivo**: atualizar as 24 referências cruzadas em 20 arquivos do procedimento.

**Entra**:

- Substituir os quatro caminhos antigos pelos novos nos 20 arquivos com referências, exceto o mapa (Fase 1) e a A2 (Fase 2).
- Incluir a linha de consumidores de A1, que cita A2.
- Manter a ordem, os papéis e o conteúdo normativo dos arquivos; apenas os tokens de caminho mudam.

**Fica para a fase seguinte**: atualizar as referências históricas em specs.

**Resultado mensurável**: zero nomes antigos nos 20 arquivos desta fase; 24 linhas com os nomes novos.

**Aceite**: a busca pelos quatro nomes antigos nesses arquivos retorna zero; a contagem de 24 linhas confere.

**Acceptance Scenarios**:

1. **Given** os 20 arquivos com 24 linhas de referências cruzadas, **When** a Fase 3 é aplicada, **Then** as 24 linhas usam os nomes novos e zero usam os antigos.
2. **Given** o mapa e a A2, **When** a Fase 3 é aplicada, **Then** eles não são alterados nesta fase.
3. **Given** a linha de consumidores de A1, **When** ela é lida, **Then** aponta para o nome novo de A2.
4. **Given** o procedimento após a Fase 3, **When** os arquivos são contados, **Then** há 30 arquivos e a distribuição 2/8/10/6/4 permanece.
5. **Given** um prompt com referência a A3 ou A4, **When** o caminho é seguido, **Then** o arquivo de destino existe com o nome novo.

---

### User Story 4 - Fase 4 — Atualizar as referências históricas em specs (Priority: P4)

Como leitor da documentação, quando consulto as specs históricas de 017 e 027, quero encontrar os mesmos nomes novos do procedimento, para não seguir um caminho que não existe mais.

**Why this priority**: é a última fase; fecha a consistência do trajeto. As specs históricas citam os nomes em 28 linhas de 9 arquivos e são consultadas por leitores.

**Depende de**: Fases 1, 2 e 3.

**Independent Test**: procurar os quatro nomes antigos nos 9 arquivos; conferir zero; contar 28 linhas com os nomes novos; comparar o restante do conteúdo; conferir que o mapa, as mensagens, os prompts e os testes já usam os nomes novos.

**Objetivo**: atualizar as 28 referências em 9 arquivos de specs.

**Entra**:

- Substituir os quatro caminhos antigos pelos novos nos 9 arquivos de `specs/017-recompose-procedure-files/` e `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/`.
- Manter o restante do conteúdo das specs; apenas os tokens de caminho mudam.

**Fica para a fase seguinte**: não há; esta é a última fase.

**Resultado mensurável**: zero nomes antigos nos 9 arquivos de specs do trajeto; 28 linhas com os nomes novos.

**Aceite**: a busca nos 9 arquivos retorna zero; a contagem de 28 linhas confere.

**Acceptance Scenarios**:

1. **Given** os 9 arquivos de specs com 28 linhas de referências, **When** a Fase 4 é aplicada, **Then** as 28 linhas usam os nomes novos e zero usam os antigos.
2. **Given** as specs de 017 e 027, **When** os quatro nomes antigos são procurados, **Then** a busca retorna zero.
3. **Given** as specs antes e depois da fase, **When** o conteúdo é comparado, **Then** apenas os tokens de caminho mudaram; o restante do texto permanece.
4. **Given** o trajeto completo, **When** os quatro nomes antigos são procurados no mapa, nas mensagens, nos prompts, nos testes e nos 9 arquivos de specs, **Then** a busca retorna zero, exceto na tabela de mapeamento desta spec e nos registros gerados a partir dela.
5. **Given** o build de contrato, **When** ele é executado após a Fase 4, **Then** passa e o JAR instalado contém os quatro caminhos novos.

---

### Edge Cases

- Um nome novo colide com um arquivo existente: a renomeação deve parar e reportar a colisão; nenhum arquivo pode ser sobrescrito.
- O sistema de arquivos é insensível a maiúsculas e minúsculas (por exemplo, Windows): os nomes novos devem ser exatamente os especificados, em minúsculas.
- A extensão `.md` ou o numeral de dois dígitos muda durante a renomeação: o resultado viola a demanda; a mudança deve ser rejeitada.
- Uma das outras 26 unidades é renomeada ou alterada: a mudança sai do escopo; deve ser rejeitada.
- O conteúdo normativo de A1, A2, A3 ou A4 muda além do token de caminho: o resultado viola o invariante; a mudança deve ser rejeitada.
- A A2 perde um dos 18 códigos, uma das 18 mensagens, um campo, um exemplo ou uma opção: a fase 2 está incompleta; a mudança deve ser rejeitada.
- O mapa lista 29 ou 31 entradas, muda a ordem global ou deixa de ser a única fonte do inventário: a mudança deve ser rejeitada.
- Um dos quatro nomes antigos permanece em um dos 20 arquivos, nas três suítes ou nos 9 arquivos de specs: a atualização está incompleta.
- Um arquivo do trajeto tem duas ocorrências de nomes antigos na mesma linha: as duas são substituídas e a linha continua contando como uma, para preservar as contagens de 24 e 28 linhas.
- Uma referência usa apenas o nome do arquivo, sem a pasta, ou usa uma forma abreviada: o token exato deve ser substituído, preservando o restante do texto.
- A busca encontra nomes antigos na tabela de mapeamento desta spec ou no prompt gerado em `specs/_gen/`: são registros da migração, não referências operacionais; a aceitação os exclui.
- A busca encontra nomes antigos em `graphify-out/`: é saída gerada e não entra no trajeto; não editar.
- A busca encontra nomes antigos em `target/`: é saída de build; não editar; um build limpo resolve cópias antigas.
- O JAR instalado foi construído antes da mudança e ainda tem os nomes antigos: a verificação falha; a correção é reinstalar com `mvn clean install -Darchetype.test.skip=true` e repetir a checagem.
- O README é alterado para citar os nomes novos: o README não cita os nomes dos arquivos; a alteração sai do escopo.
- As fixtures de integração são executadas: elas não são critério de aceite desta feature; a execução sai do escopo.
- Uma fase é aplicada fora de ordem, por exemplo, atualizar as specs antes de renomear os arquivos: o trajeto fica inconsistente; a mudança deve ser rejeitada.
- A constitution (conjunto de princípios do projeto) é alterada: ela não conflita com a mudança e não entra no escopo; a alteração deve ser rejeitada.
- O build falha por ambiente, cache do Maven ou JAR desatualizado: validar a reinstalação limpa antes de culpar o código, conforme o princípio "Validar Antes de Culpar o Código".

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: A referência A1 MUST ser renomeada de acordo com a tabela de renomeação para `01-vocabulario-tecnico-das-paradas.md`.
- **FR-002**: A referência A2 MUST ser renomeada de acordo com a tabela de renomeação para `02-catalogo-de-paradas-obrigatorias.md`.
- **FR-003**: A referência A3 MUST ser renomeada de acordo com a tabela de renomeação para `03-arquivos-exigidos-para-integridade.md`.
- **FR-004**: A referência A4 MUST ser renomeada de acordo com a tabela de renomeação para `04-politicas-e-seguranca-do-procedimento.md`.
- **FR-005**: Os quatro nomes antigos MUST NOT permanecer como nome de arquivo em `05-referencias-normativas-do-procedimento/`.
- **FR-006**: A quinta subpasta MUST manter exatamente 4 arquivos; o procedimento MUST manter 30 arquivos, 24 Markdown, 6 JSON, 20 documentos e a distribuição 2/8/10/6/4.
- **FR-007**: As outras 26 unidades do procedimento MUST manter nomes, conteúdo, posições e papéis.
- **FR-008**: O conteúdo normativo das quatro referências MUST permanecer: A1 com os 20 termos; A2 com os 18 códigos e as 18 mensagens; A3 com a regra de integridade; A4 com as políticas. Apenas tokens de caminho podem mudar.
- **FR-009**: O mapa MUST listar os 30 arquivos, com os quatro caminhos novos nas posições 27 a 30, e MUST atualizar a linha que cita A3 na regra de falha; MUST permanecer a única fonte do inventário e da ordem global.
- **FR-010**: A A2 MUST ter 18 linhas de dicionário apontando para o caminho novo de A1 e zero linhas apontando para o antigo.
- **FR-011**: Os 20 arquivos do procedimento com referências cruzadas, exceto o mapa e a A2, MUST usar somente os nomes novos nas 24 linhas; zero nomes antigos MUST permanecer nesses arquivos.
- **FR-012**: As três suítes de contrato MUST usar os nomes novos nas 12 linhas e MUST passar; zero nomes antigos MUST permanecer em `src/test`.
- **FR-013**: Os 9 arquivos de specs de `specs/017-recompose-procedure-files/` e `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/` MUST usar os nomes novos nas 28 linhas; zero nomes antigos MUST permanecer nesses arquivos.
- **FR-014**: Os nomes novos MUST ter 37, 38, 40 e 43 caracteres; o maior MUST ter 43; o corte MUST ficar entre 40% e 51%.
- **FR-015**: O README MUST permanecer inalterado.
- **FR-016**: O comportamento de geração MUST permanecer: a mesma spec e as mesmas flags produzem os mesmos módulos, arquivos e contrato.
- **FR-017**: Nenhum arquivo MUST ser criado, removido ou movido além das quatro renomeações; nenhum redirect ou cópia de compatibilidade MUST ser criado.
- **FR-018**: `graphify-out/` e `target/` MUST NOT ser editados.
- **FR-019**: O JAR instalado MUST conter os quatro caminhos novos e zero nomes antigos.
- **FR-020**: As fixtures de integração MUST NOT ser executadas nesta feature.
- **FR-021**: O baseline MUST ser `mvn clean test` verde antes da edição; o install final MUST usar `-Darchetype.test.skip=true`.
- **FR-022**: A tabela de mapeamento desta spec e os registros gerados a partir dela MUST ser os únicos lugares autorizados a citar os nomes antigos; os demais arquivos do trajeto MUST usar somente os nomes novos.
- **FR-023**: As substituições MUST usar o token exato do caminho, preservando o restante do texto; duas ocorrências na mesma linha contam como uma única linha nas contagens de 24 e 28.
- **FR-024**: Se houver colisão de nome, o procedimento MUST parar sem sobrescrever nenhum arquivo.
- **FR-025**: A constitution MUST NOT ser alterada.

### Key Entities

- **Referência normativa renomeada**: uma das quatro referências A1 a A4, com nome antigo, nome novo, comprimento, papel e consumidores preservados.
- **Procedimento empacotado**: conjunto de 30 arquivos em cinco subpastas, com 24 Markdown, 6 JSON, 20 documentos e distribuição 2/8/10/6/4.
- **Mapa**: documento com 30 entradas, quatro delas renomeadas nas posições 27 a 30, e a ordem global inalterada.
- **Mensagem de parada**: uma das 18 linhas de dicionário de A2, que aponta para A1.
- **Suíte de contrato**: uma das três suítes que fixam os caminhos (`BuildArtifactsTest`, `PathRenameContractTest` e `HardStopContractTest`), com 12 linhas ao todo.
- **Spec histórica**: um dos 9 arquivos de 017 e 027, com 28 linhas de referências ao todo.
- **JAR instalado**: artefato publicado no repositório local, que deve conter os quatro caminhos novos.
- **Trajeto**: conjunto formado pelo mapa, pelas mensagens de parada, pelos prompts, pelos testes e pelas specs históricas; é o alvo da atualização.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 4 de 4 referências renomeadas; 0 nomes antigos permanecem como nome de arquivo na quinta subpasta.
- **SC-002**: 4 de 4 nomes novos com 37, 38, 40 e 43 caracteres; o maior tem 43; o corte fica entre 40% e 51%.
- **SC-003**: 30 de 30 arquivos, 24 Markdown, 6 JSON, 20 documentos e distribuição 2/8/10/6/4.
- **SC-004**: 5 de 5 linhas do mapa com os nomes novos; 30 de 30 entradas; ordem global inalterada.
- **SC-005**: 18 de 18 linhas de dicionário de A2 com o caminho novo de A1; 0 com o antigo; 18 códigos e 18 mensagens preservados.
- **SC-006**: 24 de 24 linhas de referências cruzadas em 20 arquivos com os nomes novos; 0 nomes antigos nesses arquivos.
- **SC-007**: 12 de 12 linhas das três suítes com os nomes novos; 0 nomes antigos em `src/test`; 3 de 3 suítes passam.
- **SC-008**: 28 de 28 linhas em 9 arquivos de specs com os nomes novos; 0 nomes antigos nesses 9 arquivos.
- **SC-009**: 0 mudanças no conteúdo normativo além dos tokens de caminho, nas outras 26 unidades, no README e no comportamento de geração.
- **SC-010**: O JAR instalado contém 4 de 4 caminhos novos e 0 nomes antigos.
- **SC-011**: 0 edições em `graphify-out/` e `target/`; 0 fixtures de integração executadas.
- **SC-012**: 0 nomes antigos no mapa, nas mensagens, nos prompts, nos testes e nos 9 arquivos de specs; a única exceção é a tabela de mapeamento desta spec e os registros gerados a partir dela.

## Assumptions

- O baseline `mvn clean test` está verde antes da edição.
- Os testes de contrato fixam caminhos exatos; por isso, as três suítes precisam acompanhar a renomeação.
- O README cita a pasta e os identificadores A1 a A4, não os nomes dos arquivos; ele permanece inalterado.
- As specs históricas entram no trajeto: 9 arquivos e 28 linhas em 017 e 027.
- Os 6 arquivos de 017 são `plan.md` (8 linhas), `spec.md` (4), `tasks.md` (4), `contracts/prompt-interface.md` (1), `contracts/procedure-inventory.md` (4) e `_gen/speckit-gen-specify.md` (4); os 3 arquivos de 027 são `plan.md` (1), `tasks.md` (1) e `contracts/mapa-procedimento.md` (1).
- As três suítes são `BuildArtifactsTest`, `PathRenameContractTest` e `HardStopContractTest`, com 4 linhas cada.
- Os 20 arquivos da Fase 3 são `01-inicializacao/00`, `02-procedimento-do-agente/01` a `08`, `03-regras-de-formacao-do-contrato/01` a `10` e `05-referencias-normativas-do-procedimento/01`; o mapa e a A2 ficam nas fases 1 e 2.
- O install final usa `mvn clean install -Darchetype.test.skip=true`; as fixtures de integração não são executadas nesta feature.
- Os nomes novos não colidem com nomes existentes e podem ser aplicados no sistema de arquivos em uso, inclusive em caso de insensibilidade a maiúsculas e minúsculas.
- Os nomes novos preservam a extensão `.md`, o numeral de dois dígitos e a convenção de hífens das demais subpastas.
- A tabela de mapeamento desta spec e os registros gerados a partir dela são os únicos lugares autorizados a citar os nomes antigos; a busca de aceite os exclui. Sem essa exclusão, a própria spec falharia o critério por citar os nomes antigos na tabela.
- `graphify-out/` é uma saída gerada e fica fora do trajeto; `target/` é saída de build e também fica fora.
- O ambiente tem Maven disponível e consegue instalar o artefato no repositório local.
- A constitution não conflita com a mudança e permanece inalterada.
- O projeto tem mantenedor único para aprovação, conforme a constitution vigente.
- A mesma entrada produz as mesmas flags e os mesmos artefatos; o comportamento de geração não muda.

## Out of Scope

- Renomear as outras 26 unidades do procedimento.
- Alterar o conteúdo normativo das quatro referências além dos tokens de caminho.
- Alterar o comportamento de geração, o catálogo, os templates de contrato ou o pós-processador.
- Alterar o README.
- Editar `graphify-out/` ou `target/`.
- Executar as fixtures de integração.
- Criar redirects, atalhos ou cópias de compatibilidade.
- Corrigir problemas normativos alheios a esta renomeação.
- Reescrever o sentido das specs históricas; apenas os tokens de caminho mudam.
- Criar ou remover arquivos do procedimento além das quatro renomeações.
- Alterar os identificadores A1 a A4 ou o nome da pasta `05-referencias-normativas-do-procedimento/`.
- Alterar os 6 JSON de `04-templates-de-contrato/`.
- Alterar a constitution.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Archetype | Molde que gera projetos de aplicação a partir de um modelo. | Contexto |
| Feature | Funcionalidade entregue em uma rodada de trabalho. | Contexto |
| Operador | Pessoa que fornece a spec. | Contexto |
| JAR | Arquivo empacotado que reúne o archetype e o procedimento. | Demanda e Contexto |
| Procedimento empacotado | Conjunto de instruções que o agente lê do JAR. | Demanda e Contexto |
| Referência normativa | Documento que fixa uma regra do procedimento. | Demanda e Fase 1 |
| Inventário | Lista completa e ordenada dos arquivos do procedimento. | Contexto e Fase 1 |
| Subpasta | Pasta dentro da pasta principal do procedimento. | Demanda e Contexto |
| Agente de código | Programa que lê o procedimento e executa a geração. | Contexto |
| Spec | Especificação da feature. | Contexto e Fase 4 |
| Fase | Etapa fechada da entrega, com resultado próprio. | Faseamento |
| Contrato | JSON que descreve a entidade e os campos. | Contexto |
| Pós-processador | Script que ajusta o projeto depois da geração. | Contexto |
| Flag | Opção passada ao comando de geração, como `-Ddominio=pedido`. | Contexto |
| Teste de contrato | Teste que fixa um caminho ou comportamento esperado. | Contexto e Fase 1 |
| Baseline | Estado atual dos testes antes da mudança. | Contexto e Fase 1 |
| Markdown | Formato de texto simples com marcações leves. | Contexto e Fase 1 |
| JSON | JavaScript Object Notation — formato de texto para dados estruturados. | Contexto e Fase 1 |
| Prompt | Texto de instrução que o agente executa em uma etapa. | Contexto e Fase 3 |
| Suíte | Conjunto de testes. | Contexto e Fase 1 |
| Mensagem de parada | Texto que interrompe o procedimento e explica o motivo. | Contexto e Fase 2 |
| Código de parada | Identificador curto da parada, como STOP-IN-01. | Contexto e Fase 2 |
| Referência cruzada | Citação de um arquivo dentro de outro. | Contexto e Fase 3 |
| Mapa | Documento que lista os arquivos e fixa a ordem. | Contexto e Fase 1 |
| Build | Processo de compilar, testar e empacotar. | Contexto e Fase 1 |
| Maven | Ferramenta que compila o projeto e executa os testes. | Contexto |
| Fixture | Cenário de geração usado nos testes de integração. | Assumptions |
| JAR instalado | Arquivo empacotado publicado no repositório local. | Contexto e Fase 1 |
| README | Documento de apresentação do projeto. | Contexto |
| Constitution | Conjunto de princípios do projeto. | Fase 4 e Assumptions |
| Conteúdo normativo | Regras, termos, códigos, mensagens e políticas que um documento fixa. | Contexto e Fase 1 |
| Vocabulário controlado | Lista fechada de termos e traduções. | Contexto |
| Catálogo | Lista completa de códigos e mensagens. | Contexto |
| Integridade | Conjunto de arquivos que precisa existir para o procedimento funcionar. | Contexto |
| Determinismo | Propriedade em que a mesma entrada produz a mesma saída. | Contexto e Fase 4 |
| Fontes da verdade | Documentos que têm prioridade quando há conflito. | Contexto |
| Segurança | Regras que evitam exposição de dados. | Contexto |
| Proibição | Ação que o agente não pode fazer. | Contexto |
| Trajeto | Conjunto de arquivos que citam os nomes do procedimento. | Contexto e Fases 1–4 |
| Distribuição 2/8/10/6/4 | 2, 8, 10, 6 e 4 arquivos na primeira, segunda, terceira, quarta e quinta subpastas. | Contexto e Fase 1 |
