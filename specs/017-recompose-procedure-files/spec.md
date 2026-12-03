# Feature Specification: Recompor o Procedimento Empacotado em 29 Arquivos com Dono Único por Regra

**Feature Branch**: `017-recompose-procedure-files`

**Created**: 2026-12-02

**Status**: Draft

**Input**: User description: "Reorganizar o procedimento empacotado `llm-maven-flags-inference/` em 29 arquivos (23 Markdown e 6 JSON) distribuídos em cinco subpastas (2 / 7 / 10 / 6 / 4), com um único dono por regra, removendo os 13 Markdown antigos e atualizando as 11 suítes e a documentação pública."

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Separar as referências normativas (Priority: P1)

Como mantenedor do archetype, quando separo o vocabulário, as paradas, a integridade e as políticas em quatro referências normativas, quero que cada uma tenha conteúdo e consumidores explícitos, para que os prompts executáveis deixem de carregar regras transversais misturadas.

**Why this priority**: é a primeira fatia porque as referências são a base dos prompts novos e da remoção dos antigos proprietários. Ela não altera o comportamento: apenas separa regras que hoje estão no mesmo arquivo.

**Depende de**: —.

**Independent Test**: ler os quatro arquivos novos, comparar os 20 termos e os 18 códigos com o texto atual, procurar duplicação do inventário e dos Gates e conferir que os seis JSON não mudaram.

**Objetivo**: criar as quatro referências normativas na quinta subpasta e deixar explícito quem consome cada uma.

**O que entra**:

- Criar `05-referencias-normativas-do-procedimento/01-definir-o-vocabulario-controlado-das-mensagens-de-parada.md` com os mesmos 20 termos e traduções de `00-entry-point.md:130-155`.
- Criar `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md` com o registro dos 18 códigos e das 18 mensagens de `00-entry-point.md:157-612`; preservar campos, exemplos e opções atuais.
- Criar `05-referencias-normativas-do-procedimento/03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md` com a regra de integridade e os artefatos externos obrigatórios de `00-entry-point.md:703-732` e `01-mapa-dos-arquivos-e-ordem-de-leitura.md:64-68`; referenciar o inventário do mapa, sem duplicar os 29 caminhos; manter catálogo, pós-processador e `archetype-resources/` como obrigatórios.
- Criar `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md` com as políticas transversais de `00-entry-point.md:639-650,662-669`, `01-papel-e-restricoes-do-agente.md:28-44`, `02-localizar-e-ler-o-archetype.md:136-142` e `05-materializar-e-emitir-o-contrato.md:94-98`; incluir a regra geral "mesma entrada → mesmas flags"; não repetir as regras específicas dos Gates.
- Atualizar os caminhos citados e fazer a referência de paradas (A2) referenciar a referência de vocabulário (A1) nas mensagens.
- Manter as regras específicas dos Gates no prompt de entrada.

**O que fica para a fase seguinte**: a criação dos 17 prompts executáveis e dos 2 documentos de enquadramento, a remoção dos 13 antigos e a atualização das suítes e da documentação.

**Resultado mensurável**: 4 arquivos novos; 20 termos preservados; 18 códigos e 18 mensagens preservados; 0 duplicação do inventário de 29 caminhos; 0 duplicação das regras dos Gates; 6 JSON inalterados; a quinta subpasta existe.

**Aceite**: os quatro arquivos existem, têm conteúdo próprio e consumidores explícitos; nenhuma referência normativa repete o inventário do mapa nem as regras dos Gates; os seis JSON continuam idênticos.

**Acceptance Scenarios**:

1. **Given** a porta de entrada atual, **When** a Fase 1 é aplicada, **Then** existem os quatro arquivos com os conteúdos definidos.
2. **Given** o vocabulário e o catálogo de paradas, **When** os arquivos A1 e A2 são comparados ao texto atual, **Then** os 20 termos, os 18 códigos e as 18 mensagens permanecem com o mesmo sentido.
3. **Given** o mapa dos arquivos, **When** A3 é lido, **Then** ele referencia o inventário e não repete os 29 caminhos; catálogo, pós-processador e `archetype-resources/` continuam obrigatórios.
4. **Given** as políticas transversais, **When** A4 é lido, **Then** ele contém a regra "mesma entrada → mesmas flags" e não repete as regras específicas dos Gates.
5. **Given** os seis JSON, **When** o conteúdo é comparado, **Then** ele permanece inalterado.

---

### User Story 2 - Fase 2 — Criar a cadeia executável (Priority: P2)

Como mantenedor do archetype, quando crio os 17 prompts executáveis e os 2 documentos de enquadramento, quero que cada etapa tenha entrada e entrega nomeadas e que cada regra tenha um único dono, para que o agente execute a cadeia sem encontrar instruções concorrentes.

**Why this priority**: é a maior fatia e cria a cadeia que substitui os antigos proprietários. Ela depende das quatro referências da Fase 1 e prepara a remoção da Fase 3. Dentro da fase, o mapa e o papel dependem dos prompts de execução e de contrato.

**Depende de**: Fase 1.

**Independent Test**: listar os 19 novos Markdown (7 em `01` e `02`, 10 em `03`, 2 de enquadramento), ler os cinco campos de cabeçalho dos 17 prompts, seguir a ordem do mapa e conferir que command line, classificação, tipos, enums, imports, ordem de objetos, serialização, precedência, validação e proveniência têm um único dono.

**Objetivo**: criar a cadeia executável completa, com fronteiras explícitas entre validação da entrada, leitura do archetype, parâmetros nativos, comando, execução, verificação, relatório e formação do contrato.

**O que entra**:

- Criar os sete prompts de `01-inicializacao/` e `02-procedimento-do-agente/`:
  - `01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md` — de `00-entry-point.md:1-128,614-637`.
  - `02-procedimento-do-agente/02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md` — de `02-localizar-e-ler-o-archetype.md:1-108,123-134`.
  - `02-procedimento-do-agente/03-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md` — de `03-regras-obrigatorias-de-geracao.md:3-42,81-104` e `04-fluxo-de-execucao-e-verificacao.md:31-40`.
  - `02-procedimento-do-agente/04-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md` — de `03-regras-obrigatorias-de-geracao.md:106-141`, `04-fluxo-de-execucao-e-verificacao.md:46-64` e listas de conferência deduplicadas.
  - `02-procedimento-do-agente/05-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md` — de `04-fluxo-de-execucao-e-verificacao.md:46-47,66-68` e `03-regras-obrigatorias-de-geracao.md:104`.
  - `02-procedimento-do-agente/06-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md` — de `04-fluxo-de-execucao-e-verificacao.md:70-136` e `01-papel-e-restricoes-do-agente.md:46-50`.
  - `02-procedimento-do-agente/07-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md` — de `05-entregaveis-e-relatorios.md:3-56` e `00-entry-point.md:652-660`.
- Criar os dez prompts de `03-regras-de-formacao-do-contrato/`:
  - `03-regras-de-formacao-do-contrato/01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md` — de `02-localizar-e-ler-o-archetype.md:111-121`, `01-derivar-a-entidade-do-contrato.md:100-113` e `04-aplicar-precedencia-e-validacao.md:68-74`.
  - `03-regras-de-formacao-do-contrato/02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md` — de `01-derivar-a-entidade-do-contrato.md:5-56` e `03-regras-obrigatorias-de-geracao.md:48-61`.
  - `03-regras-de-formacao-do-contrato/03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md` — de `01-derivar-a-entidade-do-contrato.md:58-99,115-138,145-184` e `03-regras-obrigatorias-de-geracao.md:71-74`.
  - `03-regras-de-formacao-do-contrato/04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md` — de `02-resolver-tipos-e-enums.md:5-123,137-153`, `01-derivar-a-entidade-do-contrato.md:139-143` e `03-derivar-flags-de-tipos-aninhados.md:87-91`.
  - `03-regras-de-formacao-do-contrato/05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md` — de `03-derivar-flags-de-tipos-aninhados.md:5-53,121-128`.
  - `03-regras-de-formacao-do-contrato/06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md` — de `03-derivar-flags-de-tipos-aninhados.md:55-83,92-111` e `02-resolver-tipos-e-enums.md:125-136`.
  - `03-regras-de-formacao-do-contrato/07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md` — de `04-aplicar-precedencia-e-validacao.md:5-29,76-93`.
  - `03-regras-de-formacao-do-contrato/08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md` — de `04-aplicar-precedencia-e-validacao.md:31-66`.
  - `03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md` — de `05-materializar-e-emitir-o-contrato.md:5-99`, `03-regras-obrigatorias-de-geracao.md:63-69,76-79` e `04-fluxo-de-execucao-e-verificacao.md:42-44`.
  - `03-regras-de-formacao-do-contrato/10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md` — de `06-relatar-proveniencia.md:5-103` e `04-fluxo-de-execucao-e-verificacao.md:5-12`.
- Criar os dois documentos de enquadramento:
  - `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md` — mapa com o inventário agrupado por pasta e a ordem global.
  - `02-procedimento-do-agente/01-definir-o-papel-do-agente-e-as-restricoes-de-interpretacao-e-execucao.md` — papel do agente, preservando `01-papel-e-restricoes-do-agente.md:3-26`; as políticas globais ficam em A4.
- O prompt de entrada mantém Gates, contrato de parada e template canônico.
- O prompt de entrada não contém dicionário, mensagens ou manifesto.
- O destino validado pelo Gate D será insumo do prompt de parâmetros nativos.
- O prompt de parâmetros nativos cuida de normalização e confirmações do destino.
- Somente `02-procedimento-do-agente/04-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md` contém o template completo `mvn ...:generate`.
- `05-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md` consome `comando_maven`, sem reproduzir o template.
- A incompletude atual das flags na command line não será corrigida neste ciclo.
- `03/03` possui a regra normativa do id; os demais apenas a referenciam.
- `03/04` possui nomes por tipo, enums e FQNs (nomes completos de classes, com pacote).
- `03/05` não contém regras de imports ou enums; contém a ordem dos objetos.
- `03/06` é o único dono dos três formatos serializados e da ordem de serialização.
- `03/07` possui precedência, allowlist de inferência e conflitos.
- `03/08` possui regex, tabela crítica e regras de coerência; a tabela crítica fica sob `### 1.1 Flags críticas`.
- `03/09` preserva materialização, caminho e cópia no mesmo pipeline.
- O mapa lista 29 arquivos em inventário agrupado por pasta: linhas 1–2 cobrem `01`; linhas 3–9 cobrem `02`; linhas 10–19 cobrem `03`; linhas 20–25 cobrem os JSON; linhas 26–29 cobrem as referências.
- O mapa é a única fonte da ordem global e usa a sequência completa: `01/00` → `01/01` → `02/01` → `02/02` → `03/01` → `03/02` → `02/03` → `03/03` → `03/04` → `03/05` → `03/06` → `03/07` → `03/08` → `03/09` → `02/04` → `03/10` → `02/05` → `02/06` → `02/07`; cada item usa o caminho completo do arquivo, não a forma abreviada.
- Os 17 prompts executáveis recebem os cinco campos: Sequência (anterior → atual → próximo), Entradas (valores nomeados), Entrega (valor ou artefato nomeado), Paradas (códigos ou "Nenhuma") e Referências normativas (caminhos ou "Nenhuma").
- O primeiro prompt usa início na sequência; o último usa fim.

**O que fica para a fase seguinte**: a remoção dos 13 Markdown antigos, a atualização das 11 suítes e a atualização do README e da constitution.

**Resultado mensurável**: 19 novos Markdown desta fase (além dos 4 da Fase 1); 7 prompts em `01` e `02`; 10 prompts em `03`; 2 documentos de enquadramento; mapa com 29 entradas; 17 cabeçalhos completos; 0 duplicação de command line, classificação, enums, imports, ordem de objetos, serialização, precedência, validação e proveniência; os 6 JSON e os 13 antigos ainda coexistem com a nova cadeia.

**Aceite**: os 19 arquivos existem; o mapa tem 29 entradas e uma única ordem; os 17 prompts têm os cinco campos; somente `02/04` contém o template completo; `03/01` é o único dono da classificação; `03/06` é o único dono dos três formatos; `03/05` contém a ordem dos objetos e `03/06` a ordem de serialização.

**Acceptance Scenarios**:

1. **Given** as quatro referências da Fase 1, **When** a Fase 2 é aplicada, **Then** os 7 prompts de `01` e `02`, os 10 prompts de `03` e os 2 documentos de enquadramento existem.
2. **Given** o mapa dos arquivos, **When** ele é lido, **Then** lista 29 arquivos na ordem completa e é a única fonte da ordem global.
3. **Given** os 17 prompts executáveis, **When** o cabeçalho é lido, **Then** cada um tem Sequência, Entradas, Entrega, Paradas e Referências normativas.
4. **Given** o prompt de entrada, **When** seu conteúdo é lido, **Then** ele mantém Gates, contrato de parada e template canônico, sem dicionário, mensagens ou manifesto.
5. **Given** o prompt de parâmetros nativos, **When** o destino é tratado, **Then** ele consome o Gate D, normaliza e confirma o destino.
6. **Given** o prompt de comando, **When** o template é procurado, **Then** somente `02/04` contém o template completo `mvn ...:generate`; `02/05` consome `comando_maven`.
7. **Given** os dez prompts de `03`, **When** as regras são comparadas, **Then** `03/03` é o único dono do id, `03/04` dos tipos e enums, `03/05` dos objetos aninhados, `03/06` dos três formatos e `03/08` da validação.
8. **Given** a árvore após a Fase 2, **When** os arquivos são contados, **Then** há 19 novos Markdown desta fase, os 4 da Fase 1, 6 JSON e os 13 antigos ainda presentes.

---

### User Story 3 - Fase 3 — Eliminar os antigos proprietários (Priority: P3)

Como mantenedor do archetype, quando removo os 13 Markdown antigos, quero que reste somente a nova cadeia, para que nenhum agente encontre dois proprietários para a mesma regra.

**Why this priority**: é a fase que fecha a substituição. Antes dela, os antigos e os novos coexistem; depois dela, a árvore tem apenas o novo contrato.

**Depende de**: Fases 1 e 2.

**Independent Test**: listar a árvore, conferir os 13 caminhos removidos, os 6 JSON preservados, 29 arquivos no total e nenhum redirect ou cópia de compatibilidade.

**Objetivo**: remover exatamente os 13 Markdown antigos e deixar a árvore com 23 Markdown e 6 JSON em cinco subpastas.

**O que entra**:

- Remover os 13 caminhos antigos:
  - `01-inicializacao/00-entry-point.md`
  - `01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md`
  - `02-procedimento-do-agente/01-papel-e-restricoes-do-agente.md`
  - `02-procedimento-do-agente/02-localizar-e-ler-o-archetype.md`
  - `02-procedimento-do-agente/03-regras-obrigatorias-de-geracao.md`
  - `02-procedimento-do-agente/04-fluxo-de-execucao-e-verificacao.md`
  - `02-procedimento-do-agente/05-entregaveis-e-relatorios.md`
  - `03-regras-de-formacao-do-contrato/01-derivar-a-entidade-do-contrato.md`
  - `03-regras-de-formacao-do-contrato/02-resolver-tipos-e-enums.md`
  - `03-regras-de-formacao-do-contrato/03-derivar-flags-de-tipos-aninhados.md`
  - `03-regras-de-formacao-do-contrato/04-aplicar-precedencia-e-validacao.md`
  - `03-regras-de-formacao-do-contrato/05-materializar-e-emitir-o-contrato.md`
  - `03-regras-de-formacao-do-contrato/06-relatar-proveniencia.md`
- Preservar os seis JSON de `04-templates-de-contrato/`.
- Não criar redirects ou cópias de compatibilidade.
- Não manter resumos normativos nos antigos proprietários.
- Não alterar nenhum conteúdo fora de `llm-maven-flags-inference/` neste item.

**O que fica para a fase seguinte**: a atualização das 6 suítes estruturais, das 5 suítes semânticas e da documentação pública.

**Resultado mensurável**: 29 arquivos no total; 23 Markdown; 6 JSON; cinco subpastas com distribuição 2 / 7 / 10 / 6 / 4; 0 ocorrências dos 13 nomes antigos; 0 redirects.

**Aceite**: a árvore tem 29 arquivos e nenhum dos 13 nomes antigos; os seis JSON estão intactos; não há arquivo-ponte nem resumo de compatibilidade.

**Acceptance Scenarios**:

1. **Given** os 13 Markdown antigos, **When** a Fase 3 é aplicada, **Then** os 13 caminhos deixam de existir.
2. **Given** os seis JSON de `04-templates-de-contrato/`, **When** a árvore é contada, **Then** os seis permanecem intactos.
3. **Given** a árvore final, **When** os arquivos são contados, **Then** há 29 arquivos, 23 Markdown e 6 JSON em cinco subpastas, com 2 / 7 / 10 / 6 / 4.
4. **Given** a remoção concluída, **When** qualquer caminho é procurado, **Then** não há redirect, atalho ou cópia de compatibilidade.
5. **Given** o escopo declarado, **When** o diff é inspecionado, **Then** nenhum conteúdo fora de `llm-maven-flags-inference/` foi alterado.

---

### User Story 4 - Fase 4 — Atualizar as guardas automatizadas (Priority: P4)

Como mantenedor do archetype, quando atualizo as 11 suítes para o novo inventário e para a propriedade única das regras, quero que o build passe a proteger a nova cadeia, para que uma regressão estrutural ou semântica seja detectada automaticamente.

**Why this priority**: é a fase que transforma a nova árvore em contrato verificado. Sem ela, a mudança fica sem guarda e pode regredir.

**Depende de**: Fase 3.

**Independent Test**: executar os quatro comandos de verificação, conferir a distribuição 2 / 7 / 10 / 6 / 4, os 29 caminhos, os 17 cabeçalhos e a ausência de proprietários duplicados.

**Objetivo**: substituir a lógica das 6 suítes estruturais e das 5 suítes semânticas para que elas validem somente o novo contrato.

**O que entra**:

- Atualizar as seis suítes estruturais:
  - `BuildArtifactsTest.groovy:78-119` — novo índice, 29 caminhos, cinco categorias e contagens.
  - `PathRenameContractTest.groovy:39-146,180-193` — novo entry point, 29 caminhos, cinco subseções e JAR com 29.
  - `ProcedureEntryRenameContractTest.groovy:22-136` — contrato atual para duas entradas e sete arquivos de `02`.
  - `ContractRuleRenameContractTest.groovy:22-220` — dez arquivos de `03`, 29 caminhos e papéis atualizados.
  - `FileRenameContractTest.groovy:36-230` — nomes atuais, contagens, anti-drift e catálogo preservado.
  - `ContractTemplateRenameContractTest.groovy:31-190` — JSON nas linhas 20–25 do índice e demais contagens.
- Atualizar as cinco suítes semânticas:
  - `HardStopContractTest.groovy:8-139` — ler mensagens em A2, dicionário em A1 e Gates no novo entry point.
  - `DestinationContractTest.groovy:36-139` — entrada `01/00`; nativos `02/03`; comando `02/04`; execução `02/05`; relatório `02/07`; classificação `03/01`; proveniência `03/10`.
  - `CatalogSyncContractTest.groovy:9-171` — validação em `03/08`; tabela sob `### 1.1`; identidade nativa em `02/03`.
  - `ProcedureContractTest.groovy:151-263` — modelo aninhado em `03/05`; metachaves em `03/01`; novas guardas de cadeia.
  - `ReadmeConsistencyTest.groovy:157-246` — novo entry point; plugin em `02/04`; `requiresProject` em `02/05`.
- As sete suítes que verificam o inventário validam a distribuição 2 / 7 / 10 / 6 / 4 entre as cinco pastas.
- As verificações opt-in do JAR esperam 29 arquivos.
- A lógica de migrações antigas é substituída pelo contrato atual.
- Os nomes das suítes e seu registro no runner permanecem inalterados.
- `HardStopContractTest` compara os códigos do corpus com o registro de A2.
- `HardStopContractTest` preserva as validações das 18 mensagens e 20 traduções.
- `DestinationContractTest` lê a distinção do diretório de execução em `02/05`.
- `ProcedureContractTest` verifica os cinco campos de cabeçalho nos 17 prompts.
- `ProcedureContractTest` exige command line completa somente em `02/04`.
- `ProcedureContractTest` exige classificação somente em `03/01`.
- `ProcedureContractTest` exige os três formatos serializados somente em `03/06`.
- Essas guardas falham nos 13 arquivos atuais e passam após as Fases 1 a 3.

**O que fica para a fase seguinte**: a atualização do README e da constitution, sem novas mudanças de código ou de guardas.

**Resultado mensurável**: 11 suítes atualizadas; 29 arquivos; 23 Markdown; 6 JSON; distribuição 2 / 7 / 10 / 6 / 4; 17 cabeçalhos; command line somente em `02/04`; classificação somente em `03/01`; três formatos somente em `03/06`; JAR opt-in com 29 arquivos; quatro comandos verdes.

**Aceite**: as seis suítes estruturais e as cinco semânticas validam somente o novo inventário; os quatro comandos passam; as guardas falham na árvore antiga e passam na nova.

**Acceptance Scenarios**:

1. **Given** a árvore da Fase 3, **When** `mvn -B clean test` é executado, **Then** todas as suítes Groovy passam.
2. **Given** a árvore da Fase 3, **When** `mvn -B clean install "-Darchetype.test.skip=true"` é executado, **Then** as suítes passam e o JAR é instalado.
3. **Given** a árvore da Fase 3, **When** `mvn -B clean integration-test` é executado, **Then** todas as fixtures passam.
4. **Given** o JAR instalado, **When** `mvn -B test "-Deda.verify.installed.jar=true"` é executado, **Then** o JAR contém os 29 arquivos e as referências.
5. **Given** as sete suítes que verificam o inventário, **When** elas são lidas, **Then** validam a distribuição 2 / 7 / 10 / 6 / 4 e não mantêm a lógica de migrações antigas.
6. **Given** os 17 prompts, **When** `ProcedureContractTest` é executado, **Then** ele encontra os cinco campos e nenhum proprietário duplicado.
7. **Given** os 13 arquivos antigos, **When** as novas guardas são aplicadas à árvore antiga, **Then** elas falham, provando que detectam a estrutura antiga.
8. **Given** os nomes das suítes e o runner, **When** o registro é comparado, **Then** ambos permanecem inalterados.

---

### User Story 5 - Fase 5 — Atualizar a documentação pública (Priority: P5)

Como mantenedor do archetype, quando atualizo o README e a constitution para publicar 29 arquivos e cinco subpastas, quero que a documentação acompanhe a nova cadeia, para que nenhum leitor encontre caminhos antigos ou contagens desatualizadas.

**Why this priority**: é a fase de fechamento. Ela alinha o contrato documental ao contrato verificado pelas suítes e encerra a feature.

**Depende de**: Fase 3.

**Independent Test**: ler o README e `_gen/speckit-gen-constitution.md`, conferir as contagens 29 / 23 / 5, a distribuição 2 / 7 / 10 / 6 / 4, a nova ordem, os caminhos atualizados e a ausência de referências operacionais aos 13 nomes antigos.

**Objetivo**: atualizar a documentação pública para publicar 29 arquivos, 23 Markdown, 6 JSON e cinco subpastas, com a nova cadeia e as quatro referências normativas.

**O que entra**:

- Atualizar `README.md:501-516` para as contagens 2 / 7 / 10 / 6 / 4.
- Substituir o diagrama de dez passos pela ordem definida na Fase 2, com 19 documentos ordenados.
- Atualizar `README.md:706` para cinco pastas e 19 documentos ordenados.
- Atualizar os caminhos de entrada em `README.md:729,761,773,813-814,869,948,1098,2066,2120,2192,2257`.
- Substituir `README.md:833-838` pelas dez regras e respectivos papéis.
- Atualizar `README.md:905,1094` para os novos proprietários de execução e parâmetros.
- Atualizar `README.md:1219` para 29 arquivos em cinco categorias.
- Atualizar `README.md:1942` para atributos, sistema de tipos e modelo aninhado.
- Acrescentar, após `README.md:922-925`, a subseção `### 05-referencias-normativas-do-procedimento`.
- A subseção descreve as quatro referências em menos de 800 caracteres.
- Atualizar `_gen/speckit-gen-constitution.md:211` para 29 arquivos e cinco subpastas.

**O que fica para a fase seguinte**: não há fase seguinte; esta é a fase de fechamento.

**Resultado mensurável**: README com contagens 2 / 7 / 10 / 6 / 4; diagrama com 19 documentos ordenados; 11 caminhos de entrada atualizados; dez regras e papéis; novos proprietários de execução e parâmetros; 29 arquivos em cinco categorias; atributos, tipos e modelo aninhado; subseção `05` com menos de 800 caracteres; constitution com 29 arquivos e cinco subpastas; 0 referências operacionais aos 13 nomes antigos.

**Aceite**: a documentação pública publica 29 arquivos, 23 Markdown, 6 JSON e cinco subpastas; nenhuma referência operacional usa os 13 nomes antigos; os quatro comandos continuam verdes.

**Acceptance Scenarios**:

1. **Given** o README, **When** as contagens são lidas, **Then** ele publica 2 / 7 / 10 / 6 / 4 e 29 arquivos em cinco categorias.
2. **Given** o diagrama da cadeia, **When** ele é lido, **Then** mostra a ordem de 19 documentos definida na Fase 2, sem os dez passos antigos.
3. **Given** os caminhos de entrada, **When** eles são procurados no README, **Then** todos apontam para os novos proprietários e nenhum usa os 13 nomes antigos.
4. **Given** as dez regras de formação do contrato, **When** a tabela do README é lida, **Then** ela lista os dez arquivos e seus papéis.
5. **Given** a subseção `05-referencias-normativas-do-procedimento`, **When** ela é lida, **Then** descreve as quatro referências em menos de 800 caracteres.
6. **Given** `_gen/speckit-gen-constitution.md:211`, **When** a linha é lida, **Then** ela declara 29 arquivos e cinco subpastas.
7. **Given** a documentação final, **When** os 13 nomes antigos são procurados, **Then** não há referência operacional a eles.
8. **Given** os quatro comandos de verificação, **When** eles são executados após a Fase 5, **Then** todos passam.

---

### Edge Cases

- Um prompt novo repete uma regra que já tem dono em outro arquivo: a mudança viola o princípio de dono único e deve ser rejeitada.
- Uma referência normativa duplica o inventário de 29 caminhos: A3 deve apenas apontar para o mapa, sem repetir a lista.
- Os 18 códigos, as 18 mensagens ou os 20 termos mudam de sentido durante a movimentação: a mudança sai do escopo e deve ser rejeitada.
- Um dos seis JSON de `04-templates-de-contrato/` é alterado: o conteúdo é invariante e deve permanecer idêntico.
- Um dos 13 nomes antigos permanece na árvore, no README ou em uma suíte: a remoção está incompleta.
- Um redirect ou arquivo-ponte é criado para manter compatibilidade: a mudança viola a restrição e deve ser rejeitada.
- O mapa lista 28 ou 30 entradas, ou duas ordens diferentes: o mapa deixa de ser a única fonte da ordem global.
- Um dos 17 prompts executáveis não tem um dos cinco campos de cabeçalho: a cadeia fica incompleta.
- O prompt de execução (`02/05`) reproduz o template `mvn ...:generate`: há dois donos da command line; a mudança deve ser rejeitada.
- A classificação das chaves aparece em mais de um arquivo de `03`: `03/01` deixa de ser o único dono.
- Os três formatos serializados aparecem fora de `03/06`: `03/06` deixa de ser o único dono.
- Uma suíte passa na árvore antiga: a guarda não detecta a estrutura antiga e precisa ser corrigida.
- Uma suíte é renomeada ou deixa de ser registrada no runner: o contrato de execução dos testes é quebrado.
- `target/classes` ainda guarda cópias antigas por causa de um build anterior: a verificação deve falhar até um build limpo; a correção é rodar `mvn -B clean test`.
- O JAR instalado foi construído antes da mudança e continua com os nomes antigos: a verificação opt-in deve falhar; a correção é reinstalar com `mvn -B clean install "-Darchetype.test.skip=true"` e repetir a checagem.
- Os números de linha citados na demanda deslocam porque o arquivo mudou: a implementação deve usar o conteúdo e os nomes como âncoras, não confiar apenas no número da linha.
- O sistema de arquivos é insensível a maiúsculas e minúsculas: os nomes novos devem ser exatamente os especificados, em minúsculas.
- Uma fase é aplicada fora de ordem, por exemplo remover os antigos antes de criar os novos: a árvore fica sem proprietário e a mudança deve ser rejeitada.
- Uma correção normativa dos nove itens fora do plano é introduzida: a mudança sai do escopo e deve ser separada em outro ciclo.
- `specs/`, `target/` ou `graphify-out/` são editados à mão: a mudança viola as restrições de preservação e deve ser rejeitada.
- O build falha por ambiente, cache do Maven ou JAR desatualizado: validar a reinstalação limpa antes de culpar o código, conforme o princípio "Validar Antes de Culpar o Código".

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: O procedimento `llm-maven-flags-inference/` MUST conter exatamente 29 arquivos em cinco subpastas, com distribuição 2 / 7 / 10 / 6 / 4, sendo 23 Markdown e 6 JSON.
- **FR-002**: A quinta subpasta MUST ser `05-referencias-normativas-do-procedimento/` e MUST conter as quatro referências normativas descritas na Fase 1.
- **FR-003**: A referência de vocabulário MUST preservar os 20 termos e as traduções atuais; a referência de paradas MUST preservar os 18 códigos, as 18 mensagens, os campos, os exemplos e as opções atuais.
- **FR-004**: A referência de paradas MUST referenciar a referência de vocabulário nas mensagens e MUST atualizar os caminhos citados.
- **FR-005**: A referência de integridade MUST referenciar o inventário do mapa sem duplicar os 29 caminhos e MUST manter catálogo, pós-processador e `archetype-resources/` como obrigatórios.
- **FR-006**: A referência de políticas MUST conter as políticas transversais, a regra geral "mesma entrada → mesmas flags" e MUST NOT repetir as regras específicas dos Gates.
- **FR-007**: A cadeia MUST conter 17 prompts executáveis, sendo 7 nas subpastas `01-inicializacao/` e `02-procedimento-do-agente/` e 10 em `03-regras-de-formacao-do-contrato/`.
- **FR-008**: A cadeia MUST conter 2 documentos de enquadramento: o mapa dos arquivos e o papel do agente.
- **FR-009**: O mapa MUST listar 29 arquivos, agrupados por pasta, e MUST ser a única fonte da ordem global.
- **FR-010**: O mapa MUST usar a ordem `01/00` → `01/01` → `02/01` → `02/02` → `03/01` → `03/02` → `02/03` → `03/03` → `03/04` → `03/05` → `03/06` → `03/07` → `03/08` → `03/09` → `02/04` → `03/10` → `02/05` → `02/06` → `02/07`, com os caminhos completos dos arquivos.
- **FR-011**: Cada um dos 17 prompts executáveis MUST ter os cinco campos de cabeçalho: Sequência, Entradas, Entrega, Paradas e Referências normativas.
- **FR-012**: O primeiro prompt MUST usar "início" na sequência; o último MUST usar "fim".
- **FR-013**: O prompt de entrada MUST manter os Gates, o contrato de parada e o template canônico; MUST NOT conter dicionário, mensagens ou manifesto.
- **FR-014**: O destino validado pelo Gate D MUST ser insumo do prompt de parâmetros nativos; esse prompt MUST tratar normalização e confirmações do destino.
- **FR-015**: Somente `02-procedimento-do-agente/04-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md` MUST conter o template completo `mvn ...:generate`; o prompt de execução MUST consumir `comando_maven` sem reproduzir o template.
- **FR-016**: A regra normativa do id MUST ter um único dono em `03/03`; os demais arquivos MUST apenas referenciá-la.
- **FR-017**: `03/04` MUST possuir os nomes por tipo, os enums e os FQNs; `03/05` MUST NOT conter regras de imports ou enums.
- **FR-018**: `03/06` MUST ser o único dono dos três formatos serializados e da ordem de serialização; `03/05` MUST conter a ordem dos objetos.
- **FR-019**: `03/07` MUST possuir a precedência, a allowlist de inferência e os conflitos; `03/08` MUST possuir a regex, a tabela crítica e as regras de coerência; a tabela crítica MUST ficar sob `### 1.1 Flags críticas`.
- **FR-020**: `03/09` MUST preservar materialização, caminho e cópia no mesmo pipeline; `03/10` MUST possuir a proveniência e as fontes descartadas.
- **FR-021**: Os 13 Markdown antigos MUST ser removidos exatamente como listados na Fase 3; os 6 JSON de `04-templates-de-contrato/` MUST permanecer intactos.
- **FR-022**: Nenhum redirect, atalho ou cópia de compatibilidade MUST ser criado; nenhum resumo normativo MUST permanecer nos antigos proprietários.
- **FR-023**: Nenhum conteúdo fora de `llm-maven-flags-inference/` MUST ser alterado na Fase 3.
- **FR-024**: As 6 suítes estruturais e as 5 suítes semânticas MUST ser atualizadas para validar somente o novo inventário e a propriedade única das regras.
- **FR-025**: As sete suítes que verificam o inventário MUST validar a distribuição 2 / 7 / 10 / 6 / 4; as verificações opt-in do JAR MUST esperar 29 arquivos.
- **FR-026**: A lógica de migrações antigas MUST ser substituída pelo contrato atual; os nomes das suítes e o registro no runner MUST permanecer inalterados.
- **FR-027**: `HardStopContractTest` MUST ler mensagens em A2, dicionário em A1 e Gates no novo entry point; MUST preservar as validações das 18 mensagens e 20 traduções.
- **FR-028**: `DestinationContractTest` MUST ler a entrada em `01/00`, os nativos em `02/03`, o comando em `02/04`, a execução em `02/05`, o relatório em `02/07`, a classificação em `03/01` e a proveniência em `03/10`; MUST ler a distinção do diretório de execução em `02/05`.
- **FR-029**: `CatalogSyncContractTest` MUST validar `03/08`, a tabela sob `### 1.1` e a identidade nativa em `02/03`; `ProcedureContractTest` MUST verificar os cinco campos nos 17 prompts e exigir command line completa somente em `02/04`, classificação somente em `03/01` e os três formatos somente em `03/06`; `ReadmeConsistencyTest` MUST validar o novo entry point, o plugin em `02/04` e `requiresProject` em `02/05`.
- **FR-030**: As guardas novas MUST falhar nos 13 arquivos atuais e passar após as Fases 1 a 3.
- **FR-031**: O README MUST publicar 29 arquivos, 23 Markdown, 6 JSON e cinco subpastas, com a distribuição 2 / 7 / 10 / 6 / 4 e a nova ordem de 19 documentos.
- **FR-032**: O README MUST atualizar os caminhos de entrada, as dez regras e papéis, os proprietários de execução e parâmetros, os atributos, o sistema de tipos e o modelo aninhado.
- **FR-033**: O README MUST conter a subseção `### 05-referencias-normativas-do-procedimento`, com menos de 800 caracteres.
- **FR-034**: `_gen/speckit-gen-constitution.md:211` MUST declarar 29 arquivos e cinco subpastas.
- **FR-035**: Nenhuma referência operacional aos 13 nomes antigos MUST permanecer após a Fase 5.
- **FR-036**: Os nove itens listados como fora do plano MUST NOT ser corrigidos neste ciclo: command line incompleta, `STOP-RULE-01`, `RAIZ`/`SECUNDARIO`, `<entidade>Id`, valor explícito inválido, cinco precedências e quatro fontes, fallbacks de tipos aninhados, nota histórica de inferência e typo "Gogar".
- **FR-037**: Nenhum objeto `STATE` genérico MUST ser introduzido; catálogo, templates, pós-processador e comportamento das regras MUST permanecer inalterados.
- **FR-038**: Specs históricas MUST NOT ser reescritas; `target/` e `graphify-out/` MUST NOT ser editados à mão.
- **FR-039**: Os quatro comandos de verificação MUST terminar sem falhas: `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`.

### Key Entities

- **Procedimento empacotado**: conjunto de arquivos de instrução que o agente lê de dentro do JAR; nesta feature, passa de 19 para 29 arquivos.
- **Referência normativa**: documento que define uma regra, mas não é executado como etapa; nesta feature, são quatro arquivos na quinta subpasta.
- **Prompt executável**: texto que o agente executa em uma etapa da cadeia; nesta feature, são 17 arquivos com cabeçalho de cinco campos.
- **Documento de enquadramento**: documento que explica papel ou ordem, sem executar etapas; nesta feature, são o mapa e o papel do agente.
- **Mapa ou índice**: documento que lista os 29 arquivos e fixa a ordem global de leitura.
- **Suíte estrutural**: script que verifica inventário, caminhos, contagens e nomes; nesta feature, são seis suítes.
- **Suíte semântica**: script que verifica conteúdo, interfaces e propriedade única das regras; nesta feature, são cinco suítes.
- **Contrato de parada**: conjunto de 18 códigos e 18 mensagens que interrompem o procedimento.
- **Catálogo**: lista de propriedades e arquivos que o archetype conhece; permanece inalterado.
- **JAR instalado**: artefato publicado no repositório local; a verificação opt-in deve encontrar 29 arquivos.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 29 de 29 arquivos presentes, sendo 23 Markdown e 6 JSON, em cinco subpastas com 2 / 7 / 10 / 6 / 4.
- **SC-002**: 4 de 4 referências normativas criadas; 20 de 20 termos, 18 de 18 códigos e 18 de 18 mensagens preservados; 0 duplicação do inventário e dos Gates.
- **SC-003**: 17 de 17 prompts executáveis com os cinco campos de cabeçalho; 2 de 2 documentos de enquadramento; mapa com 29 de 29 entradas e uma única ordem global.
- **SC-004**: 13 de 13 Markdown antigos removidos; 0 ocorrências operacionais dos 13 nomes antigos; 0 redirects ou cópias de compatibilidade.
- **SC-005**: 11 de 11 suítes atualizadas; 0 lógica de migrações antigas; nomes das suítes e registro no runner inalterados.
- **SC-006**: 100% das verificações das 11 suítes passam nos quatro comandos de aceite.
- **SC-007**: O JAR instalado, no modo opt-in, contém 29 de 29 arquivos e as referências normativas.
- **SC-008**: README e constitution publicam 29 arquivos e cinco subpastas; a subseção `05` tem menos de 800 caracteres; 0 referências operacionais aos 13 nomes antigos.
- **SC-009**: 0 alterações nos 6 JSON, no catálogo, nos templates, no pós-processador, nas specs históricas, em `target/` ou em `graphify-out/`.
- **SC-010**: 0 correções dos nove itens fora do plano; 0 introdução de objeto `STATE` genérico.
- **SC-011**: 100% das guardas novas falham na árvore antiga e passam na árvore nova.
- **SC-012**: Cada uma das 5 fases é demonstrável isoladamente com seu próprio resultado mensurável e critério de aceite.

## Assumptions

- O estado de partida é o commit `e026cf8`, com working tree limpa e o procedimento de 19 arquivos em quatro subpastas.
- Os 13 nomes antigos são exatamente os listados na Fase 3; os 6 JSON de `04-templates-de-contrato/` são os únicos JSON do procedimento.
- Os 20 termos, os 18 códigos e as 18 mensagens atuais são a base normativa e não mudam de sentido.
- As 11 suítes existentes são as seis estruturais e as cinco semânticas nomeadas na Fase 4.
- O modo opt-in do JAR continua sendo ativado por `-Deda.verify.installed.jar=true` e não vira bloqueio obrigatório do build comum.
- O ambiente de build tem Maven disponível e consegue instalar o artefato no repositório local.
- O build não foi executado durante a planificação; os números de linha são âncoras do estado atual e podem deslocar.
- A correção dos nove itens fora do plano exige decisões de comportamento ou de conteúdo e será tratada em outro ciclo.
- Specs históricas, planos, tarefas e saída gerada não são corpus operacional e permanecem fora da atualização.
- O README e `_gen/speckit-gen-constitution.md:211` são os únicos documentos públicos a atualizar neste ciclo.
- O projeto tem mantenedor único para aprovação, conforme a constitution vigente.
- A regra de determinismo "mesma entrada → mesmas flags" é a referência para as políticas transversais.

## Out of Scope

- Emitir todas as flags derivadas na command line: é correção normativa, não estrutural.
- Unificar as duas definições de `STOP-RULE-01`: exige decisão de comportamento.
- Alinhar `RAIZ`/`SECUNDARIO` e `central`/`secundário`: é contradição de conteúdo.
- Precisar o tratamento de `<entidade>Id`: é lacuna normativa.
- Definir parada ou padrão para valor explícito inválido: é decisão de comportamento.
- Alinhar cinco precedências e quatro fontes: é incoerência de conteúdo.
- Revisar fallbacks que descartam estruturas derivadas: é decisão de design.
- Revisar a nota histórica sobre inferência: é texto residual.
- Corrigir o typo "Gogar": não tem efeito estrutural.
- Criar redirects, atalhos ou cópias de compatibilidade.
- Introduzir objeto `STATE` genérico.
- Alterar catálogo, templates, pós-processador ou comportamento das regras.
- Reescrever specs históricas, planos, tarefas ou saída gerada.
- Editar `target/` ou `graphify-out/` à mão.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo. | Contexto; Fases 1–5 |
| Procedimento empacotado | Conjunto de arquivos de instrução que o agente lê de dentro do JAR. | Fases 1–5 |
| JAR | Arquivo compactado que reúne o archetype e os recursos que viajam com ele. | Fases 4–5 |
| Agente | Programa que lê instruções e executa tarefas. | Fases 1–5 |
| Prompt executável | Texto de instrução que o agente executa em uma etapa da cadeia. | Fase 2 |
| Markdown | Formato de texto simples com marcações leves. | Fases 1, 3 e 5 |
| JSON | Formato de texto simples para dados estruturados. | Fases 1, 3 e 5 |
| Gate | Portão de verificação que bloqueia o avanço quando uma condição falha. | Fase 2 |
| Parada | Interrupção obrigatória do procedimento com código e mensagem. | Fases 1 e 2 |
| Referência normativa | Documento que define uma regra, mas não é uma etapa executável. | Fase 1 |
| Documento de enquadramento | Documento que explica o papel ou a ordem, sem executar etapas. | Fase 2 |
| Dono único | Regra que apenas um arquivo pode definir. | Fases 1–4 |
| Catálogo | Lista de propriedades e arquivos que o archetype conhece. | Fases 1, 3 e 4 |
| Flag | Opção `-D` passada ao Maven. | Fases 2 e 4 |
| Contrato | Objeto JSON que descreve a entidade e as escolhas do módulo. | Fase 2 |
| Proveniência | Origem de cada valor: contrato, derivado, inferência ou padrão. | Fase 2 |
| Serialização | Conversão de uma estrutura em texto para gravar ou transportar. | Fase 2 |
| Suíte de verificação | Script de checagem automática que falha o build. | Fase 4 |
| Guarda anti-drift | Guarda que impede o retorno de nomes antigos. | Fase 4 |
| Opt-in | Modo ativado só quando alguém pede explicitamente. | Fase 4 |
| Determinismo | Propriedade em que a mesma entrada produz sempre a mesma saída. | Fases 1 e 2 |
| Mapa ou índice | Documento que lista os arquivos e fixa a ordem de leitura. | Fase 2 |
| Build | Processo de compilar, testar e empacotar. | Fases 4 e 5 |
| Pós-processador | Script que ajusta o projeto depois da geração. | Fases 1, 3 e 4 |
| Redirect | Arquivo-ponte que só aponta para outro arquivo. | Fase 3 |
| STATE genérico | Objeto único que guardaria todo o estado do procedimento; proibido. | Fase 4 |
| FQN | Nome completo de uma classe, com pacote. | Fase 2 |
| POJO | Classe simples que só guarda dados. | Fase 2 |
| Enum | Lista fechada de valores possíveis. | Fase 2 |
| Import | Declaração que permite usar uma classe de outro pacote. | Fase 2 |
| Regex | Padrão de texto usado para validar um valor. | Fase 2 |
| Fixture | Cenário de teste com uma combinação de flags. | Fase 4 |
| Command line | Linha de comando executada no terminal. | Fases 2 e 4 |
| Spec | Documento de especificação de uma funcionalidade. | Contexto e Fase 2 |
| Constitution | Documento de princípios do projeto. | Fase 5 |
| Commit | Registro de uma versão no Git. | Contexto |
| Working tree | Árvore de trabalho do Git. | Contexto |
| Maven | Ferramenta que compila o projeto e executa os testes. | Contexto e Fase 4 |
| API | Forma padronizada de um programa oferecer funções a outro. | Contexto |
| Spring Boot | Estrutura que monta aplicações escritas na linguagem Java. | Contexto |
| Java | Linguagem de programação usada pelos módulos gerados. | Contexto |
| Git | Sistema que registra versões de arquivos. | Contexto |
| Metadados | Informações que descrevem os dados. | Fase 2 |
| Plugin | Extensão que adiciona funções ao Maven. | Fase 4 |
| Fallback | Valor de reserva. | Fase 2 |
| Template | Modelo de texto usado como base. | Fase 2 |
| Manifesto | Lista de arquivos. | Fase 2 |
| Metachave | Chave que descreve outras chaves. | Fase 4 |
