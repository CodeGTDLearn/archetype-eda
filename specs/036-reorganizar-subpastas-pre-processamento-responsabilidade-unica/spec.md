# Feature Specification: Reorganização das Subpastas do Procedimento de Inferência por Responsabilidade Única

**Feature Branch**: `036-reorganizar-subpastas-pre-processamento-responsabilidade-unica`

**Created**: 2026-12-21

**Status**: Draft

**Input**: User description: "Reorganizar as cinco subpastas e os arquivos do procedimento `llm-maven-flags-inference` em subpastas por categoria de responsabilidade única, em ordem progressiva e numerada, renomeando e renumerando arquivos e subpastas, preservando o conteúdo dos 6 JSON de templates de contrato e atualizando referências, mapa, README e testes junto com a movimentação."

## Contexto e Problema

- O archetype (molde que gera um projeto de aplicação a partir de um comando) leva, dentro do artefato distribuído, um procedimento empacotado (conjunto de instruções lido pelo agente de código para executar a geração). Esse procedimento vive na pasta `llm-maven-flags-inference` e orienta a inferência (dedução automática de valores a partir do texto da demanda) de flags (opções que ligam ou desligam capacidades do módulo gerado) e de contrato (objeto JSON — JavaScript Object Notation, formato de texto para dados estruturados — que descreve os dados entregues pelo módulo).
- Hoje o procedimento tem 54 arquivos: 48 Markdown (formato de texto simples com marcações leves) e 6 JSON. Eles estão em cinco subpastas (pastas dentro da pasta principal do procedimento), com 8, 16, 19, 6 e 5 arquivos.
- O documento `01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md` é o mapa (documento que lista os arquivos do procedimento e fixa a ordem de execução), inventário único e fonte única da ordem global, com 43 documentos de execução.
- A pasta `04-templates-de-contrato` contém 6 JSON de exemplo de contrato e não contém prompts (arquivos de instrução que o agente de código lê e executa em uma etapa).
- Um refatoramento recente, registrado na feature 034, dividiu cada prompt em responsabilidades únicas e estritas, refletidas no nome do arquivo, mas não redistribuiu as subpastas. Houve granularização nos arquivos, não nas subpastas: uma subpasta ainda abriga arquivos de categorias diferentes.
- O problema: o mantenedor precisa abrir arquivos de categorias diferentes para encontrar um assunto, e o agente de código lê instruções agrupadas por uma organização antiga, que não denota a responsabilidade real. Um exemplo citado na demanda é o caso dos arquivos relativos à modulação e aos módulos do projeto, hoje aproximadamente na pasta de procedimento do agente, que deveriam ficar em uma subpasta exclusiva de gerenciamento de módulos, junto com os arquivos de apoio usados exclusivamente por esses prompts.
- O valor: localizar uma categoria pelo nome da subpasta e um arquivo pelo nome do arquivo, sem ler vizinhos de outra categoria; reduzir o esforço de manutenção; tornar previsível a leitura pelo agente; preservar o mesmo resultado de inferência e geração.
- O trabalho é organizado em 6 fases (etapas fechadas da entrega, com resultado próprio), descritas nas user stories (descrições curtas de necessidades do usuário) abaixo.

## Clarifications

### Session 2026-12-21

- Q: A reorganização pode renomear ou renumerar os arquivos existentes, ou só movê-los? → A: Pode renomear e renumerar.
- Q: As referências internas, mapas e testes devem ser atualizados junto com a movimentação? → A: Atualizar tudo junto.
- Q: A pasta `04-templates-de-contrato` mantém nome, número 04 e posição atuais? → A: Só o conteúdo intacto; nome, número ou posição podem ser ajustados.
- Q: Referências normativas compartilhadas ficam em pasta comum ou vão para cada categoria? → A: Comum para as compartilhadas; exclusivas na categoria.
- Q: O texto dos prompts pode ser editado além do ajuste de caminhos e referências? → A: Só caminhos e referências.
- Q: As specs históricas que ainda citam caminhos antigos do procedimento devem ser atualizadas nesta entrega? → A: Não; atualizar somente prompts, mapa, README e testes. Specs históricas (especificações de entregas anteriores mantidas como registro) permanecem intactas e ficam explicitamente excluídas da busca por caminhos antigos.
- Q: Se a movimentação ou renomeação falhar no meio (por exemplo, uma colisão de nome), a entrega deve desfazer tudo e voltar à árvore anterior ou apenas parar e relatar sem sobrescrever? → A: Parada com rollback completo (desfazer a operação e restaurar o estado anterior): nenhuma alteração parcial permanece e a árvore anterior é restaurada.
- Q: A aceitação deve incluir reinstalar o artefato e confirmar que o JAR instalado contém a nova árvore e zero caminhos antigos? → A: Sim; reinstalar o artefato e confirmar que o JAR (Java ARchive — arquivo empacotado que reúne o artefato e seus recursos) instalado contém a nova árvore e zero caminhos antigos em uso operacional.
- Q: A lista final de categorias e nomes de subpastas deve ser fixada nesta spec ou derivada na Fase 1? → A: Derivar na Fase 1; a spec exige responsabilidade única, ordem progressiva e nomes descritivos, e o mapa registra o resultado.
- Q: Qual regra objetiva define uma numeração progressiva válida para subpastas e arquivos? → A: Numeração contínua a partir de 01, sem lacunas, com dois dígitos, e ordem numérica igual à ordem real no mapa.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Inventário e categorização das subpastas e arquivos (Priority: P1)

Como mantenedor do archetype (quem mantém a pasta de prompts, o mapa e os testes), quero classificar cada prompt das cinco subpastas em uma categoria de responsabilidade única, para saber exatamente o destino de cada arquivo antes de mover qualquer coisa.

**Why this priority**: é a menor fatia que entrega valor de ponta a ponta (MVP — Minimum Viable Product, menor parte que já entrega utilidade completa). Sem o inventário categorizado, qualquer movimentação seria feita às cegas.

**Independent Test**: ler as cinco subpastas, preencher o inventário categorizado e conferir que todo arquivo aparece uma única vez, com uma categoria, um novo nome e uma nova numeração propostos.

**Objetivo**: ler as cinco subpastas e todos os seus arquivos e produzir o inventário (lista completa e ordenada dos arquivos do procedimento) categorizado, com uma categoria (assunto único que agrupa arquivos de mesma responsabilidade) por futuro agrupamento e o destino de cada arquivo.

**Entra**:
- Leitura de todos os prompts e referências (documentos que fixam uma regra do procedimento) das cinco subpastas.
- Registro, para cada arquivo, de: caminho atual, assunto único, categoria proposta, novo nome e nova numeração.
- Identificação das referências normativas compartilhadas (destino comum) e das exclusivas de uma categoria (destino na categoria).
- Identificação de arquivos de apoio (documentos usados exclusivamente por prompts de uma categoria), como o exemplo de gerenciamento de módulos.
- Registro de que os 6 JSON de `04-templates-de-contrato` são exemplos de dados e não prompts.
- Registro da contagem atual: 54 arquivos, 48 Markdown, 6 JSON e distribuição 8/16/19/6/5.

**Fica para a fase seguinte**: criar, renomear e renumerar subpastas.

**Resultado mensurável**: 100% dos prompts e referências classificados em exatamente uma categoria; lista de categorias ordenada pela sequência do fluxo; 0 arquivo sem categoria ou com duas categorias; contagem atual registrada no inventário.

**Aceite**: cada arquivo aparece uma única vez no inventário; cada categoria tem nome claro; a pasta de templates de contrato fica marcada como conteúdo intacto; as regras de compartilhamento e exclusividade ficam explícitas.

**Acceptance Scenarios**:

1. **Given** as cinco subpastas atuais com 54 arquivos, **When** o mantenedor preenche o inventário, **Then** cada arquivo aparece uma única vez com caminho atual, assunto único, categoria proposta, novo nome e nova numeração.
2. **Given** uma referência normativa usada por prompts de mais de uma categoria, **When** a categorização é aplicada, **Then** ela é marcada para a subpasta comum.
3. **Given** um arquivo de apoio usado só por prompts de gerenciamento de módulos, **When** a categorização é aplicada, **Then** ele é atribuído à categoria de gerenciamento de módulos.
4. **Given** os 6 JSON de `04-templates-de-contrato`, **When** a categorização é aplicada, **Then** eles são marcados como conteúdo intacto e não como prompts.
5. **Given** o inventário preenchido, **When** as categorias são ordenadas, **Then** a ordem segue a sequência progressiva do fluxo, do início da entrada até o relatório final.

---

### User Story 2 - Fase 2 — Nova estrutura de subpastas em ordem progressiva (Priority: P2)

Como mantenedor do archetype, quero uma sequência de subpastas numeradas que siga o fluxo do pré-processamento (conjunto de etapas de leitura e preparação antes da geração), para que a ordem das pastas comunique a ordem real de uso.

**Why this priority**: define o esqueleto onde as fases seguintes distribuem os arquivos; depende apenas do inventário da Fase 1.

**Independent Test**: listar as subpastas na ordem numérica e conferir que cada uma denota uma categoria e que a sequência acompanha o fluxo real; conferir que os 6 JSON de templates de contrato estão intactos.

**Objetivo**: definir e aplicar a nova lista de subpastas por categoria, na ordem progressiva do fluxo, renomeando ou renumerando as existentes quando necessário.

**Entra**:
- Criação das subpastas das categorias definidas na Fase 1.
- Nomes que denotam a responsabilidade da categoria.
- Numeração das subpastas na sequência progressiva, do início da entrada até o relatório final.
- Renomeação ou renumeração das subpastas existentes permitidas.
- Preservação do conteúdo dos 6 JSON da pasta de templates de contrato, que pode ter nome ou número ajustado.
- Nenhum arquivo de prompt ainda é movido.

**Fica para a fase seguinte**: mover, renomear e renumerar os arquivos dentro das novas subpastas.

**Resultado mensurável**: 100% das categorias com uma subpasta própria; ordem das subpastas documentada como progressiva; 0 subpasta sem responsabilidade definida; conteúdo dos 6 JSON de templates de contrato idêntico ao estado anterior.

**Aceite**: cada subpasta denota uma única categoria; a sequência das subpastas segue o fluxo real; a pasta de templates de contrato permanece com os 6 JSON intactos; nomes de subpastas não se repetem.

**Acceptance Scenarios**:

1. **Given** as categorias definidas na Fase 1, **When** as subpastas são criadas ou renomeadas, **Then** cada categoria tem exatamente uma subpasta com nome que denota sua responsabilidade.
2. **Given** a nova lista de subpastas, **When** a numeração é lida em ordem, **Then** a sequência é progressiva e acompanha o fluxo real de uso.
3. **Given** a pasta de templates de contrato, **When** nome ou número são ajustados, **Then** o conteúdo dos 6 JSON permanece idêntico ao estado anterior.
4. **Given** as novas subpastas, **When** os nomes são comparados, **Then** não há nomes repetidos.

---

### User Story 3 - Fase 3 — Redistribuição e renumeração dos arquivos (Priority: P3)

Como mantenedor do archetype, quero mover e renumerar os arquivos para a subpasta da sua categoria, para que a responsabilidade única valha tanto para o arquivo quanto para a pasta que o abriga.

**Why this priority**: é a fase que produz a árvore final; depende das subpastas criadas na Fase 2 e do inventário da Fase 1.

**Independent Test**: percorrer a árvore e conferir que cada arquivo está na subpasta da sua categoria, com nome e número coerentes com a posição dentro dela; conferir que os 6 JSON de templates de contrato não mudaram.

**Objetivo**: redistribuir todos os prompts, referências e arquivos de apoio nas subpastas das categorias correspondentes, renomeando e renumerando cada arquivo na ordem progressiva dentro da subpasta.

**Entra**:
- Movimentação de cada arquivo para a subpasta da sua categoria.
- Renomeação e renumeração dos arquivos conforme o inventário aprovado.
- Referências normativas compartilhadas para a subpasta comum.
- Referências e arquivos de apoio exclusivos para a subpasta da categoria que os usa.
- Manutenção do conteúdo dos 6 JSON de templates de contrato.
- Remoção das subpastas antigas vazias após a movimentação, sem criar cópia de compatibilidade.

**Fica para a fase seguinte**: atualizar referências cruzadas, mapa e mensagens de parada para os caminhos e a ordem novos.

**Resultado mensurável**: 100% dos arquivos na subpasta da sua categoria; 100% das subpastas com apenas arquivos da sua responsabilidade; numeração dos arquivos progressiva dentro de cada subpasta; 0 nome duplicado; conteúdo dos 6 JSON de templates de contrato idêntico ao original.

**Aceite**: a árvore mostra uma responsabilidade por subpasta e uma responsabilidade por arquivo; nenhum prompt fora da categoria; cada arquivo tem número e nome coerentes com sua posição; a pasta de templates de contrato mantém o conteúdo intacto.

**Acceptance Scenarios**:

1. **Given** o inventário categorizado e as subpastas da Fase 2, **When** os arquivos são movidos, **Then** cada arquivo fica na subpasta da sua categoria e nenhum permanece na subpasta antiga.
2. **Given** os arquivos movidos, **When** a numeração de cada subpasta é lida, **Then** os números são progressivos e refletem a ordem real de uso dentro da categoria.
3. **Given** referências normativas compartilhadas e exclusivas, **When** a distribuição termina, **Then** as compartilhadas estão na subpasta comum e as exclusivas estão na subpasta da sua categoria.
4. **Given** as subpastas antigas esvaziadas, **When** a movimentação termina, **Then** elas são removidas e não existe cópia de compatibilidade.
5. **Given** os 6 JSON de templates de contrato, **When** a árvore final é conferida, **Then** o conteúdo deles permanece idêntico ao original.

---

### User Story 4 - Fase 4 — Atualização de referências cruzadas e do mapa (Priority: P4)

Como agente de código (programa que lê o procedimento e executa a geração), quero encontrar caminhos e ordem corretos no mapa e nos prompts, para seguir o procedimento sem apontar para arquivo inexistente.

**Why this priority**: sem esta fase a árvore nova existe, mas o procedimento cita caminhos antigos e para de encadear a leitura; depende das Fases 1 a 3.

**Independent Test**: procurar caminhos antigos nos prompts, nas referências e no mapa; contar as entradas do mapa e comparar com a árvore real; conferir que as regras e os textos normativos permanecem iguais fora dos tokens de caminho e referência.

**Objetivo**: atualizar todas as referências cruzadas dos prompts, o mapa de inventário e ordem global e as mensagens de parada para os novos caminhos, nomes, números e ordem.

**Entra**:
- Substituição de caminhos antigos pelos novos em todos os prompts, nas referências normativas e nas mensagens de parada.
- Atualização do mapa com a lista completa de arquivos, cada um uma única vez, na ordem real de uso.
- Atualização das contagens e da distribuição por subpasta.
- Ajuste restrito a caminhos e referências, sem alterar regras, termos ou textos normativos.

**Fica para a fase seguinte**: atualizar README, testes de contrato e demais verificações automatizadas.

**Resultado mensurável**: 0 referência cruzada apontando para caminho inexistente; 100% dos arquivos do procedimento listados no mapa uma única vez; ordem global correspondente ao fluxo real; contagem e distribuição finais registradas.

**Aceite**: nenhum caminho antigo aparece em uso operacional nos prompts, referências ou mapa; o mapa confere com a árvore de subpastas e arquivos; fora dos tokens de caminho e referência, o conteúdo dos prompts permanece o mesmo.

**Acceptance Scenarios**:

1. **Given** a árvore reorganizada da Fase 3, **When** as referências cruzadas são atualizadas, **Then** 100% delas apontam para arquivos existentes.
2. **Given** o mapa atualizado, **When** suas entradas são comparadas com a árvore, **Then** cada arquivo aparece uma única vez, na ordem real de uso, e a contagem e a distribuição conferem.
3. **Given** um prompt antes e depois da atualização, **When** os dois textos são comparados, **Then** apenas tokens de caminho e referência mudaram.
4. **Given** uma mensagem de parada, **When** ela é lida após a atualização, **Then** ela aponta para o arquivo que contém a regra que gerou a parada.

---

### User Story 5 - Fase 5 — Atualização de README, testes e verificações automatizadas (Priority: P5)

Como mantenedor do archetype, quero README (documento de apresentação do projeto), testes de contrato (verificação automatizada que fixa caminho, contagem ou comportamento) e verificações automatizadas alinhados à nova árvore, para que o build (processo de compilar, testar e empacotar) comprove a coerência da reorganização.

**Why this priority**: fecha a consistência verificável do trajeto; depende dos caminhos e da ordem já fixados na Fase 4.

**Independent Test**: executar as verificações automatizadas do projeto e conferir que as contagens e os caminhos publicados no README e nos testes coincidem com a árvore real.

**Objetivo**: atualizar toda documentação e verificação automatizada que fixe contagem, caminho, listagem de arquivos ou distribuição do procedimento.

**Entra**:
- Atualização do README e das seções que publicam contagens e estrutura do procedimento.
- Atualização dos testes de contrato e das verificações que fixam caminhos, contagens, listas de arquivos obrigatórios, sequência global e referências cruzadas.
- Atualização das listas internas do procedimento usadas para integridade.
- Preservação do catálogo de flags e das regras de negócio.

**Fica para a fase seguinte**: verificação final de integridade e não regressão da inferência e da geração.

**Resultado mensurável**: 100% das verificações automatizadas passando; 0 caminho antigo em README, testes e documentos do procedimento, exceto registros de migração desta spec (especificação da feature); contagens e distribuição do README iguais às da árvore real.

**Aceite**: as verificações de contrato, de consistência do README, de cobertura e de mapa passam; nenhuma mensagem de parada aponta para arquivo inexistente; o catálogo de flags permanece inalterado.

**Acceptance Scenarios**:

1. **Given** a árvore reorganizada e o mapa atualizado, **When** as verificações automatizadas são executadas, **Then** todas passam.
2. **Given** o README atualizado, **When** suas contagens e sua distribuição são comparadas com a árvore, **Then** os valores coincidem.
3. **Given** os testes de contrato, **When** eles são lidos, **Then** eles usam somente os caminhos novos e zero caminhos antigos em uso operacional.
4. **Given** o catálogo de flags, **When** a Fase 5 termina, **Then** ele permanece inalterado.

---

### User Story 6 - Fase 6 — Verificação final de integridade e não regressão (Priority: P6)

Como operador (pessoa que fornece a spec, ou seja, a especificação da feature), quero confirmar que a reorganização não mudou o resultado da inferência nem da geração, para continuar usando o procedimento com confiança.

**Why this priority**: é a última fase; valida o conjunto inteiro e comprova que a mudança foi apenas de organização.

**Independent Test**: executar a geração para uma mesma entrada antes e depois, comparar o resultado; executar todas as verificações automatizadas; conferir a árvore final e a integridade dos 6 JSON.

**Objetivo**: provar que a nova organização preserva o conteúdo normativo, a ordem real de uso, o determinismo (propriedade em que a mesma entrada produz a mesma saída) e o resultado equivalente da geração.

**Entra**:
- Releitura da árvore final conferindo progressividade das subpastas e dos arquivos.
- Conferência de que os 6 JSON de templates de contrato estão intactos.
- Busca de caminhos antigos em todo o trajeto.
- Execução das verificações automatizadas do projeto.
- Reinstalação do artefato e conferência do JAR instalado: árvore nova presente e zero caminhos antigos em uso operacional.
- Comparação do resultado de geração para a mesma entrada antes e depois.
- Confirmação de que catálogo, regras de negócio, pós-processador e constitution (conjunto de princípios do projeto) não foram alterados.

**Fica para a fase seguinte**: não há fase seguinte; esta é a última fase.

**Resultado mensurável**: 100% das verificações automatizadas passando; 0 caminho antigo operacional; 0 divergência de resultado na geração para a mesma entrada; 0 alteração nos 6 JSON de templates de contrato; ordem de subpastas e arquivos claramente progressiva.

**Aceite**: todos os critérios mensuráveis das fases anteriores continuam válidos; a mesma spec e as mesmas flags produzem o mesmo módulo, os mesmos arquivos e o mesmo contrato; o procedimento é executável do início ao fim sem instrução fora dos arquivos do procedimento.

**Acceptance Scenarios**:

1. **Given** a mesma spec e as mesmas flags, **When** a geração é executada antes e depois da reorganização, **Then** o módulo, os arquivos e o contrato produzidos são equivalentes.
2. **Given** a árvore final, **When** as subpastas e os arquivos são lidos em ordem numérica, **Then** a ordem é claramente progressiva.
3. **Given** os 6 JSON de templates de contrato, **When** seu conteúdo é comparado com o original, **Then** nenhuma alteração é encontrada.
4. **Given** o procedimento completo, **When** o agente de código o executa do início ao fim, **Then** ele não depende de instrução fora dos arquivos do procedimento.

### Edge Cases

- Um arquivo já tem responsabilidade única, mas cita outro assunto de passagem: a citação não é nova responsabilidade; o critério é o assunto que o arquivo decide.
- Uma referência normativa é usada por uma única categoria: ela vai para a subpasta dessa categoria, e não para a subpasta comum.
- Um arquivo de apoio é usado por prompts de mais de uma categoria: ele permanece na subpasta comum, não em uma categoria exclusiva.
- Dois arquivos ou subpastas recebem nomes iguais ou diferentes apenas por maiúsculas e minúsculas (sistema de arquivos insensível a caixa): a colisão deve parar a operação, reverter por completo para a árvore anterior e reportar o conflito, sem sobrescrever arquivo.
- Qualquer falha no meio de uma movimentação, renomeação ou renumeração: o rollback completo é executado, a árvore anterior é restaurada e nenhuma alteração parcial permanece.
- Uma categoria não recebe nenhum arquivo: nenhuma subpasta vazia é mantida.
- A pasta de templates de contrato tem nome ou número ajustado: o conteúdo dos 6 JSON continua idêntico e as referências ao caminho novo são atualizadas.
- Um caminho antigo permanece em um prompt, teste, mapa ou README: a fase correspondente está incompleta e deve ser corrigida.
- Um arquivo do procedimento tem duas responsabilidades no inventário: ele deve ser tratado antes da Fase 2, sem criar categoria ambígua.
- O build usa um artefato antigo em cache ou saída gerada (`target/`, `graphify-out/`): a saída gerada não entra no trajeto e não deve ser editada; a validação usa uma construção limpa.
- Um registro de migração desta spec ou uma spec histórica cita nomes antigos: são as únicas exceções autorizadas; a busca de aceite os exclui.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: O procedimento MUST ser reorganizado em subpastas por categoria, cada uma com uma responsabilidade única e exclusiva, em ordem progressiva e numerada; a lista final de categorias e os nomes das subpastas MUST ser derivados na Fase 1 e registrados no mapa.
- **FR-002**: Cada subpasta MUST denotar uma única categoria, com nome que permita ao mantenedor identificar o assunto sem abrir os arquivos.
- **FR-003**: Cada arquivo MUST manter uma única responsabilidade, refletida no nome do arquivo; renomear e renumerar arquivos e subpastas MUST ser permitido.
- **FR-004**: A numeração das subpastas e dos arquivos dentro de cada subpasta MUST ser progressiva: contínua a partir de 01, sem lacunas, com dois dígitos, e a ordem numérica MUST ser igual à ordem real no mapa.
- **FR-005**: Referências normativas compartilhadas MUST ficar em subpasta comum; referências normativas exclusivas de uma categoria MUST ficar na subpasta dessa categoria.
- **FR-006**: Arquivos de apoio usados exclusivamente por prompts de uma categoria MUST ficar na subpasta dessa categoria.
- **FR-007**: Os 6 JSON da pasta de templates de contrato MUST manter o conteúdo intacto; o nome, o número ou a posição da pasta podem ser ajustados, desde que o conteúdo não mude.
- **FR-008**: 100% dos prompts e referências do procedimento MUST ser classificados em exatamente uma categoria antes de qualquer movimentação.
- **FR-009**: O inventário MUST registrar, para cada arquivo, caminho atual, assunto único, categoria, novo nome e nova numeração, e MUST registrar a contagem e a distribuição finais.
- **FR-010**: Todas as referências cruzadas dos prompts, referências normativas, mensagens de parada e mapa MUST apontar para caminhos existentes; 0 referência quebrada é aceita.
- **FR-011**: O mapa MUST listar todos os arquivos do procedimento, cada um uma única vez, na ordem real de uso, e MUST permanecer a fonte única do inventário e da ordem global.
- **FR-012**: A edição do texto dos prompts MUST se restringir a caminhos e referências; regras, termos, códigos e o texto das mensagens de parada (exceto tokens de caminho e referência) e o conteúdo normativo MUST permanecer inalterados.
- **FR-013**: O README, os testes de contrato e as verificações automatizadas que fixam caminho, contagem, listagem de arquivos, sequência ou distribuição MUST ser atualizados no mesmo movimento da reorganização.
- **FR-014**: O catálogo de flags, as regras de inferência de negócio, o pós-processador, a constitution e o comportamento de geração MUST permanecer inalterados.
- **FR-015**: A inferência e a geração MUST continuar determinísticas: a mesma spec e as mesmas flags MUST produzir o mesmo módulo, os mesmos arquivos e o mesmo contrato antes e depois.
- **FR-016**: As subpastas antigas esvaziadas MUST ser removidas; nenhuma cópia de compatibilidade ou atalho MUST ser criado.
- **FR-017**: O procedimento MUST continuar legível e executável do início ao fim pelo agente de código, arquivo por arquivo, na ordem progressiva nova, sem instrução fora dos arquivos do procedimento.
- **FR-018**: 100% das verificações automatizadas do projeto MUST passar ao final da entrega.
- **FR-019**: As saídas geradas (`target/`, `graphify-out/`, caches de extensão) MUST NOT ser editadas e MUST ficar fora do trajeto de aceite.
- **FR-020**: As únicas referências a caminhos antigos autorizadas MUST ser os registros de migração desta spec, os arquivos gerados a partir dela e as specs históricas existentes, que permanecem intactas e são excluídas da busca de aceite.
- **FR-021**: Se qualquer movimentação, renomeação ou renumeração falhar no meio, a operação MUST ser revertida por completo (rollback), restaurando a árvore anterior, sem deixar alteração parcial e sem sobrescrever arquivo.
- **FR-022**: A aceitação MUST reinstalar o artefato e confirmar que o JAR instalado contém a nova árvore de subpastas e arquivos e zero caminhos antigos em uso operacional.

### Key Entities

- **Prompt**: arquivo de instrução que o agente de código lê e executa em uma etapa; tem um assunto único, um nome que o anuncia, o que recebe e o que entrega.
- **Subpasta de categoria**: pasta dentro da pasta principal do procedimento que denota uma única categoria.
- **Categoria**: assunto único que agrupa arquivos de mesma responsabilidade, em ordem progressiva no fluxo.
- **Arquivo de apoio**: documento usado exclusivamente por prompts de uma categoria; acompanha essa categoria.
- **Referência normativa**: documento que fixa uma regra do procedimento; pode ser compartilhada (subpasta comum) ou exclusiva (subpasta da categoria).
- **Inventário**: lista completa e ordenada dos arquivos do procedimento, com caminho atual, assunto, categoria, novo nome e nova numeração.
- **Mapa**: documento único que lista os arquivos do procedimento e fixa a ordem global de execução.
- **Mensagem de parada**: texto que interrompe o procedimento e explica o motivo, apontando para o arquivo que contém a regra.
- **Verificação automatizada**: prova que fixa contagem, caminho ou comportamento esperado do procedimento.
- **Registro de migração**: trecho desta spec e dos arquivos gerados a partir dela que cita caminhos antigos para documentar a mudança.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 100% dos prompts e referências classificados em exatamente uma categoria; 0 arquivo sem categoria ou com duas categorias.
- **SC-002**: 100% das subpastas existentes com uma única categoria e nome que a identifica; 0 subpasta sem responsabilidade definida.
- **SC-003**: 100% dos arquivos renomeados e renumerados conforme o inventário; numeração contínua a partir de 01, sem lacunas e com dois dígitos, em 100% das subpastas e arquivos; 0 nome duplicado.
- **SC-004**: 100% das referências normativas e arquivos de apoio no destino correto (comum para compartilhados, categoria para exclusivos).
- **SC-005**: 0 referência cruzada apontando para caminho inexistente em prompts, referências normativas, mensagens de parada e mapa.
- **SC-006**: 100% dos arquivos listados no mapa uma única vez, na ordem real de uso; contagem e distribuição do mapa e do README iguais às da árvore real.
- **SC-007**: 0 alteração de conteúdo nos 6 JSON de templates de contrato; 0 alteração no catálogo de flags, nas regras de negócio, no pós-processador, na constitution e no comportamento de geração.
- **SC-008**: 100% das verificações automatizadas do projeto passando ao final da entrega.
- **SC-009**: 0 divergência no resultado de geração para a mesma spec e as mesmas flags antes e depois da reorganização.
- **SC-010**: 0 caminho antigo em uso operacional em prompts, mapa, README e testes; as únicas exceções são os registros de migração desta spec e as specs históricas, que permanecem intactas e fora da busca de aceite.
- **SC-011**: 100% do procedimento executável pelo agente de código do início ao fim, na ordem progressiva nova, sem instrução externa.
- **SC-012**: 0 subpasta antiga vazia remanescente e 0 cópia de compatibilidade criada.
- **SC-013**: Em 100% das falhas simuladas de movimentação, renomeação ou renumeração, a árvore final é idêntica à anterior; 0 estado parcial permanece.
- **SC-014**: 100% da árvore nova presente no JAR instalado e 0 caminho antigo em uso operacional nesse artefato.

## Assumptions

- Cada arquivo do procedimento já tem um único assunto; os arquivos de contrato em JSON são exemplos de dados e não entram na regra de responsabilidade de prompt.
- A reorganização pode mudar nomes, números e posições de subpastas e arquivos; o conteúdo dos 6 JSON de templates de contrato é o único conteúdo que precisa permanecer byte a byte idêntico sem qualquer edição.
- A redação dos prompts só pode ser editada em caminhos e referências; nenhuma regra de negócio será reescrita.
- O mapa continua sendo a fonte única do inventário e da ordem global de execução.
- A quantidade final de subpastas e os nomes das categorias serão derivados da leitura dos arquivos na Fase 1, não fixados de antemão.
- Não serão mantidas subpastas vazias após a movimentação.
- As verificações automatizadas existentes são o critério de aceite para contagem, caminho e comportamento.
- A forma de comprovar não regressão é executar os cenários de geração existentes com a mesma entrada antes e depois e comparar os resultados.
- `graphify-out/` e `target/` são saídas geradas, ficam fora do trajeto e não são editadas.
- O procedimento continua sendo lido integralmente pelo agente, arquivo por arquivo, sem atalhos.
- A constitution não conflita com a mudança e permanece inalterada.

## Out of Scope

- Alterar o conteúdo normativo dos prompts além de caminhos e referências.
- Alterar o catálogo de flags, as regras de inferência de negócio, o pós-processador, o comportamento de geração ou a constitution.
- Alterar o conteúdo dos 6 JSON de templates de contrato.
- Criar ou remover prompts que não decorram da categorização.
- Criar cópias de compatibilidade, atalhos ou redirecionamentos.
- Editar `graphify-out/`, `target/` ou caches de extensão.
- Corrigir problemas alheios à reorganização de subpastas.
- Atualizar specs históricas, incluindo as que citam caminhos antigos do procedimento; elas permanecem intactas e são explicitamente excluídas da busca por caminhos antigos, que se limita a prompts, mapa, README e testes.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Pré-processamento | Conjunto de etapas de leitura e preparação antes da geração. | Contexto e User Story 2 |
| Prompt | Arquivo de instrução que o agente de código lê e executa em uma etapa. | Contexto, User Story 1 e FR-001 |
| Agente de código | Programa que lê o procedimento e executa a geração. | Contexto e User Story 4 |
| LLM | Modelo de linguagem; programa que interpreta texto e gera respostas. | Contexto |
| Subpasta | Pasta dentro da pasta principal do procedimento. | Contexto e User Story 2 |
| Inferência | Dedução automática de valores a partir do texto da demanda. | Contexto e FR-015 |
| Contrato | Objeto JSON que descreve os dados entregues pelo módulo. | Contexto e User Story 6 |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Contexto e Edge Cases |
| Markdown | Formato de texto simples com marcações leves. | Contexto |
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Contexto |
| Procedimento empacotado | Conjunto de instruções lido pelo agente de código para executar a geração. | Contexto |
| Flag | Opção que liga ou desliga uma capacidade do módulo gerado. | Contexto e FR-014 |
| Spec | Especificação da feature; descrição de uma funcionalidade em uma rodada de trabalho. | User Story 5 e FR-015 |
| Feature | Funcionalidade entregue em uma rodada de trabalho. | Contexto e Clarifications |
| Operador | Pessoa que fornece a spec. | User Story 6 |
| Mapa | Documento que lista os arquivos do procedimento e fixa a ordem de execução. | Contexto e FR-011 |
| Referência normativa | Documento que fixa uma regra do procedimento. | Contexto e FR-005 |
| Arquivo de apoio | Documento usado exclusivamente por prompts de uma categoria. | User Story 1, FR-006 e Key Entities |
| Categoria | Assunto único que agrupa arquivos de mesma responsabilidade. | User Story 1 e FR-001 |
| Inventário | Lista completa e ordenada dos arquivos do procedimento. | User Story 1 e FR-009 |
| Constitution | Conjunto de princípios do projeto. | User Story 6 e FR-014 |
| Determinismo | Propriedade em que a mesma entrada produz a mesma saída. | User Story 6 e FR-015 |
| Teste de contrato | Verificação automatizada que fixa caminho, contagem ou comportamento. | User Story 5 e FR-013 |
| README | Documento de apresentação do projeto. | User Story 5 e FR-013 |
| User story | Descrição curta de uma necessidade do usuário. | Contexto |
| Fase | Etapa fechada da entrega, com resultado próprio. | Contexto e User Stories |
| MVP | Minimum Viable Product; menor parte que já entrega utilidade completa. | User Story 1 |
| Build | Processo de compilar, testar e empacotar. | User Story 5 |
| Mensagem de parada | Texto que interrompe o procedimento e explica o motivo. | User Story 4 e Key Entities |
| Registro de migração | Trecho desta spec e dos arquivos gerados a partir dela que cita caminhos antigos. | FR-020 e Edge Cases |
| Spec histórica | Especificação de uma entrega anterior mantida como registro. | Clarifications, FR-020, SC-010 e Out of Scope |
| Rollback | Ato de desfazer a operação e restaurar o estado anterior. | Clarifications, FR-021, SC-013 e Edge Cases |
| JAR | Java ARchive; arquivo empacotado que reúne o artefato e seus recursos. | Clarifications, FR-022, SC-014 e User Story 6 |
| Numeração progressiva | Sequência contínua a partir de 01, sem lacunas, com dois dígitos, igual à ordem real no mapa. | Clarifications, FR-004 e SC-003 |
