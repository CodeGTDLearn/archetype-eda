/speckit.specify

1. Demanda

O procedimento empacotado é um conjunto de arquivos de instrução lidos de dentro do JAR (Java Archive: arquivo compactado que reúne o archetype e os recursos que viajam com ele). Ele é executado por um agente (programa que lê instruções e executa tarefas). O procedimento `llm-maven-flags-inference/` precisa ser reorganizado para que cada regra tenha um único dono. Hoje, a porta de entrada `01-inicializacao/00-entry-point.md` mistura validação da entrada, paradas, políticas e integridade; os demais prompts repetem classificações, tipos, formatos e regras de comando. Isso ameaça o determinismo (propriedade em que a mesma entrada produz sempre a mesma saída) da cadeia. A hipótese de recomposição seletiva em 29 arquivos, com dono único por regra, foi confirmada.

A mudança cria uma quinta subpasta, `05-referencias-normativas-do-procedimento/`, com quatro referências normativas (documentos que definem regras, mas não são etapas executáveis). Também cria 17 prompts executáveis (textos que o agente executa em ordem) e 2 documentos de enquadramento (documentos que explicam papel e ordem, sem executar etapas), além de preservar os 6 JSON (JavaScript Object Notation: formato de texto simples para dados estruturados) de `04-templates-de-contrato/`. O inventário público passa de 19 para 29 arquivos, de 13 para 23 Markdown (formato de texto simples com marcações leves) e de quatro para cinco subpastas, com distribuição 2 / 7 / 10 / 6 / 4.

Os 13 Markdown antigos serão removidos depois que a nova cadeia existir. As 11 suítes de verificação (scripts de checagem automática que falham o build (processo de compilar, testar e empacotar)) e a documentação pública serão atualizadas para o novo contrato. As regras serão movidas sem mudança de sentido; somente nomes, referências, contagens e duplicações serão ajustados. Nenhuma correção normativa ou de comportamento entra neste ciclo. A base é o commit (registro de uma versão no Git, sistema que registra versões de arquivos) `e026cf8`, com working tree (árvore de trabalho do Git) limpa.

2. Contexto do produto e compatibilidade (detectado)

- Produto/domínio: archetype (molde de projeto que gera outros projetos a partir de um modelo) Maven (ferramenta que compila o projeto e executa os testes) que gera módulos de API (Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro) Spring Boot (estrutura que monta aplicações escritas em Java, uma linguagem de programação) a partir de um caso de uso e de um contrato JSON. O procedimento empacotado dentro do JAR orienta o agente a derivar flags (opções `-D` passadas ao Maven), montar e executar `mvn archetype:generate`, verificar o módulo gerado e emitir o relatório.
- Usuários e papéis: mantenedor do archetype, que edita o procedimento e as guardas; operador ou desenvolvedor, que entrega a spec (documento de especificação de uma funcionalidade) com caso de uso, contrato e pasta de destino; agente de código, que lê o procedimento e executa a cadeia; suítes de verificação, que atuam como guardas automáticas do build.
- Funcionalidades existentes relevantes: procedimento de 19 arquivos em quatro subpastas; porta de entrada `00-entry-point.md` com Gates A–D (portões de verificação que bloqueiam o avanço quando uma condição falha), contrato de parada e template canônico (modelo oficial de texto); mapa dos arquivos e ordem de leitura (documento que lista os arquivos e fixa a ordem); papel do agente; leitura do archetype e do catálogo; regras de geração; fluxo de execução e verificação; entregáveis e relatórios; seis regras de formação do contrato; seis templates de contrato; 18 códigos de parada e 20 termos controlados; suítes estruturais e semânticas; verificação opt-in (modo ativado só quando alguém pede explicitamente) do JAR instalado.
- Termos e glossário: procedimento empacotado, cadeia de prompts, porta de entrada, mapa ou índice, Gates A–D, parada (interrupção obrigatória do procedimento com código e mensagem), referência normativa, prompt executável, documento de enquadramento, anexo (documento de consulta que complementa as regras), dono único (regra que apenas um arquivo pode definir), catálogo (lista de propriedades e arquivos que o archetype conhece), flag, contrato (objeto JSON que descreve a entidade e as escolhas do módulo), proveniência (origem de cada valor: contrato, derivado, inferência ou padrão), serialização (conversão de uma estrutura em texto para gravar ou transportar), suíte, guarda anti-drift (guarda que impede o retorno de nomes antigos) e opt-in.
- Regras e restrições: cada regra deve ter um único dono; regras serão movidas sem alteração de sentido; os 18 códigos, as 18 mensagens e os 20 termos serão preservados; os seis JSON ficam intactos; catálogo, templates e pós-processador (script que ajusta o projeto depois da geração) permanecem inalterados; não haverá redirects (arquivos-ponte que só apontam para outro arquivo) nem cópias de compatibilidade; nenhum objeto `STATE` genérico (objeto único que guardaria todo o estado do procedimento) será introduzido; specs históricas serão preservadas; `target/` e `graphify-out/` não serão editados à mão; a regra geral de determinismo é "mesma entrada → mesmas flags".
- Limites de compatibilidade: o contrato público muda de 19 arquivos, 13 Markdown e quatro pastas para 29 arquivos, 23 Markdown e cinco pastas; as 11 suítes passam a validar o novo inventário; o README e `_gen/speckit-gen-constitution.md` passam a publicar 29 arquivos e cinco subpastas; a entrada continua em `01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md`; os 13 nomes antigos deixam de existir; a verificação opt-in do JAR espera 29 arquivos.
- Precedentes de sucesso e aceite: as specs 014, 015 e 016 mostram renomeações e remoções com atualização de mapa, README e suítes; a spec 007 fixa o contrato de paradas; a spec 005 fixa o contrato de destino; a spec 016 removeu o redirect legado e provou a ausência no JAR. O aceite deste ciclo usa `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`.
- Non-goals e premissas: não corrigir a command line (linha de comando) incompleta; não unificar `STOP-RULE-01`; não alinhar `RAIZ`/`SECUNDARIO` (tipos de módulo: raiz ou secundário) com `central`/`secundário`; não precisar o tratamento de `<entidade>Id`; não definir parada ou padrão para valor explícito inválido; não alinhar cinco precedências e quatro fontes; não revisar fallbacks (valores de reserva) de tipos aninhados; não revisar a nota histórica sobre inferência; não corrigir o typo "Gogar". O build não foi executado durante a planificação; os números de linha são âncoras do estado atual e podem deslocar.
- Fontes: `specs/014-rename-contract-templates/spec.md`, `specs/015-remove-contract-template-prepositions/spec.md`, `specs/016-remove-legacy-redirect/spec.md`, `README.md`, `.specify/memory/constitution.md` e a árvore atual de `src/main/resources/llm-maven-flags-inference/`.
- Lacunas: não identificado — meta de desempenho; não identificado — processo formal de aprovação com múltiplos revisores; não identificado — tempo de execução das 11 suítes; o conteúdo integral dos 23 novos Markdown ainda não existe e será derivado dos intervalos citados na demanda.

3. Objetivo e valor

O objetivo é dar a cada regra um dono único e explícito, para que o agente não encontre duas versões da mesma instrução. Com isso, a cadeia fica determinística, mais fácil de revisar e mais segura para evoluir. O valor aparece para o mantenedor, que passa a corrigir uma regra em um só lugar; para o operador, que recebe um resultado mais previsível; e para o agente, que executa uma sequência clara de entradas e entregas.

4. Atores

- Mantenedor do archetype: cria, move e remove arquivos do procedimento; atualiza as suítes, o README e a constitution (documento de princípios do projeto).
- Operador ou desenvolvedor: entrega a spec com caso de uso, contrato JSON e pasta de destino; confere o módulo gerado.
- Agente de código: lê o procedimento na ordem do mapa, deriva flags, monta o comando, executa a geração, verifica o resultado e reporta.
- Suíte de verificação: executa checagens automáticas e interrompe o build quando uma regra estrutural ou semântica é violada.

5. Resultado esperado

- 29 arquivos em cinco subpastas, com distribuição 2 / 7 / 10 / 6 / 4: 23 Markdown e 6 JSON.
- 17 prompts executáveis, cada um com os cinco campos de cabeçalho; 2 documentos de enquadramento; 4 referências normativas; 6 JSON intactos.
- Uma única fonte para a ordem global, com 29 entradas e a sequência definida.
- Um único dono para a command line, para a classificação das chaves, para os tipos e enums (lista fechada de valores possíveis), para os imports (declarações que permitem usar classes de outros pacotes), para a precedência, para a validação, para a serialização e para a proveniência.
- Os 13 Markdown antigos removidos, sem redirects e sem cópias de compatibilidade.
- As 11 suítes e a documentação pública alinhadas ao novo contrato.
- Os quatro comandos de verificação passam; a verificação opt-in encontra 29 arquivos no JAR.

6. Escopo

- Incluído: criar a quinta subpasta e as quatro referências normativas; criar os 17 prompts executáveis e os 2 documentos de enquadramento; remover os 13 Markdown antigos; atualizar as 6 suítes estruturais e as 5 suítes semânticas; atualizar `README.md` e `_gen/speckit-gen-constitution.md:211`; preservar os 6 JSON; preservar catálogo, templates e pós-processador; preservar specs históricas; manter `target/` e `graphify-out/` fora de edição manual.
- Fora de escopo:
  - `02-procedimento-do-agente/04-fluxo-de-execucao-e-verificacao.md:48-60` — emitir todas as flags derivadas na command line; é correção normativa, não estrutural.
  - `01-inicializacao/00-entry-point.md:178,684` — unificar as duas definições de `STOP-RULE-01`; exige decisão de comportamento.
  - `01-inicializacao/00-entry-point.md:631; 02-procedimento-do-agente/05-entregaveis-e-relatorios.md:3-21` — alinhar `RAIZ`/`SECUNDARIO` e `central`/`secundário`; é contradição de conteúdo.
  - `03-regras-de-formacao-do-contrato/01-derivar-a-entidade-do-contrato.md:115-143` — precisar o tratamento de `<entidade>Id`; é lacuna normativa.
  - `03-regras-de-formacao-do-contrato/04-aplicar-precedencia-e-validacao.md:31-41` — definir parada ou padrão para valor explícito inválido; é decisão de comportamento.
  - `03-regras-de-formacao-do-contrato/04-aplicar-precedencia-e-validacao.md:5-23; 06-relatar-proveniencia.md:39-48` — alinhar cinco precedências e quatro fontes; é incoerência de conteúdo.
  - `03-regras-de-formacao-do-contrato/03-derivar-flags-de-tipos-aninhados.md:71-75,92-93` — revisar fallbacks que descartam estruturas derivadas; é decisão de design.
  - `02-procedimento-do-agente/02-localizar-e-ler-o-archetype.md:107` — revisar a nota histórica sobre inferência LLM; é texto residual.
  - `03-regras-de-formacao-do-contrato/05-materializar-e-emitir-o-contrato.md:54` — corrigir o typo "Gogar"; não tem efeito estrutural.
  - Criar redirects ou cópias de compatibilidade; introduzir objeto `STATE` genérico; alterar catálogo, templates, pós-processador ou comportamento das regras; reescrever specs históricas; editar `target/` ou `graphify-out/` à mão.
- Premissas: o inventário público passa de 19 para 29 arquivos; a estrutura passa de quatro para cinco subpastas; o resultado tem 23 Markdown e 6 JSON; a cadeia tem 17 prompts executáveis e 2 documentos de enquadramento; os quatro anexos são referências normativas, não etapas executáveis; os seis JSON de `04-templates-de-contrato/` permanecem intactos; catálogo, templates e pós-processador permanecem inalterados; as regras serão movidas sem alteração de sentido; somente nomes, referências, contagens e duplicações serão ajustados; `specs/` preserva seus registros históricos; `graphify-out/` e `target/` não serão editados manualmente; nenhum objeto `STATE` genérico será introduzido; o build não foi executado durante a planificação; a base é `e026cf8` com working tree limpa.
- Alternativas descartadas: decomposição em 28 prompts e seis anexos; apenas redistribuir `03/02` e `03/03` mantendo 19 arquivos; fundir seleção e validação; separar materialização e emissão do caminho.

7. Faseamento

Diretriz de modelagem da especificação (não é um requisito do produto):
- Estruture a especificação em 5 fases ordenadas.
- Cada fase deve virar uma user story independente (história de usuário: descrição de uma necessidade do usuário), com título no formato "User Story N - Fase N — nome da fase (Priority: P1, P2, ...)", preservando o prefixo padrão do template.
- Não crie uma seção "Fases" fora do template; a fase é a própria user story.
- Cada fase deve ser implementável, testável e demonstrável isoladamente, sem depender de fases futuras.
- As fases seguintes são incrementos coesos; não repita o escopo de fases anteriores.
- Cada fase declara: objetivo, o que entra, o que fica para a fase seguinte, resultado mensurável e critérios de aceite próprios.
- Se uma fase não couber em uma execução delimitada do implement, registre o tamanho no resultado mensurável; não subdivida.
- Preserve os nomes e a ordem das fases na especificação gerada.

Guardrails (regras de proteção) de nomenclatura (obrigatórios):
- Mantenha o prefixo "User Story N -".
- Inclua "Fase N — nome da fase" no título.
- Em inglês, use "Phase N — nome da fase".
- Exemplo: ### User Story 1 - Fase 1 — Separar as referências normativas (Priority: P1)
- O número da fase, o da user story e a prioridade devem coincidir: Fase 1 → User Story 1 → P1.
- Use "Fase" em português e "Phase" em inglês; não misture.
- Nunca omita Fase/Phase do título.
- Não coloque o marcador apenas no corpo da user story.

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
- Atualizar os caminhos citados e fazer A2 referenciar A1 nas mensagens.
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

**Why this priority**: é a maior fatia e cria a cadeia que substitui os antigos proprietários. Ela depende das quatro referências da Fase 1 e prepara a remoção da Fase 3. Dentro da fase, o mapa e o papel (P4) dependem dos prompts (P2 e P3).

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
  - `03-regras-de-formacao-do-contrato/01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md` — de `02-localizar-e-ler-o-archetype.md:111-121`, `01-derivar-a-entidade-do-contrato.md:100-113` e `04-aplicar-precedencia-e-validacao.md:68-74`; metadados são informações que descrevem os dados.
  - `03-regras-de-formacao-do-contrato/02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md` — de `01-derivar-a-entidade-do-contrato.md:5-56` e `03-regras-obrigatorias-de-geracao.md:48-61`.
  - `03-regras-de-formacao-do-contrato/03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md` — de `01-derivar-a-entidade-do-contrato.md:58-99,115-138,145-184` e `03-regras-obrigatorias-de-geracao.md:71-74`.
  - `03-regras-de-formacao-do-contrato/04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md` — de `02-resolver-tipos-e-enums.md:5-123,137-153`, `01-derivar-a-entidade-do-contrato.md:139-143` e `03-derivar-flags-de-tipos-aninhados.md:87-91`.
  - `03-regras-de-formacao-do-contrato/05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md` — de `03-derivar-flags-de-tipos-aninhados.md:5-53,121-128`; POJO (Plain Old Java Object: classe simples que só guarda dados).
  - `03-regras-de-formacao-do-contrato/06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md` — de `03-derivar-flags-de-tipos-aninhados.md:55-83,92-111` e `02-resolver-tipos-e-enums.md:125-136`.
  - `03-regras-de-formacao-do-contrato/07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md` — de `04-aplicar-precedencia-e-validacao.md:5-29,76-93`.
  - `03-regras-de-formacao-do-contrato/08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md` — de `04-aplicar-precedencia-e-validacao.md:31-66`.
  - `03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md` — de `05-materializar-e-emitir-o-contrato.md:5-99`, `03-regras-obrigatorias-de-geracao.md:63-69,76-79` e `04-fluxo-de-execucao-e-verificacao.md:42-44`.
  - `03-regras-de-formacao-do-contrato/10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md` — de `06-relatar-proveniencia.md:5-103` e `04-fluxo-de-execucao-e-verificacao.md:5-12`.
- Criar os dois documentos de enquadramento:
  - `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md` — mapa com o inventário agrupado por pasta e a ordem global.
  - `02-procedimento-do-agente/01-definir-o-papel-do-agente-e-as-restricoes-de-interpretacao-e-execucao.md` — papel do agente, preservando `01-papel-e-restricoes-do-agente.md:3-26`; as políticas globais ficam em A4.
- O prompt de entrada mantém Gates, contrato de parada e template canônico.
- O prompt de entrada não contém dicionário, mensagens ou manifesto (lista de arquivos).
- O destino validado pelo Gate D será insumo do prompt de parâmetros nativos.
- O prompt de parâmetros nativos cuida de normalização e confirmações do destino.
- Somente `02-procedimento-do-agente/04-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md` contém o template completo `mvn ...:generate`.
- `05-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md` consome `comando_maven`, sem reproduzir o template.
- A incompletude atual das flags na command line não será corrigida neste ciclo.
- `03/03` possui a regra normativa do id; os demais apenas a referenciam.
- `03/04` possui nomes por tipo, enums e FQNs (Fully Qualified Names: nomes completos de classes, com pacote).
- `03/05` não contém regras de imports ou enums; contém a ordem dos objetos.
- `03/06` é o único dono dos três formatos serializados e da ordem de serialização.
- `03/07` possui precedência, allowlist (lista fechada do que é permitido) de inferência e conflitos.
- `03/08` possui regex (expressão regular: padrão de texto usado para validar um valor), tabela crítica e regras de coerência; a tabela crítica fica sob `### 1.1 Flags críticas`.
- `03/09` preserva materialização, caminho e cópia no mesmo pipeline (sequência encadeada de etapas).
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
5. **Given** o escopo declarado, **When** o diff (lista de diferenças entre os arquivos) é inspecionado, **Then** nenhum conteúdo fora de `llm-maven-flags-inference/` foi alterado.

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
  - `PathRenameContractTest.groovy:39-146,180-193` — novo entry point (ponto de entrada), 29 caminhos, cinco subseções e JAR com 29.
  - `ProcedureEntryRenameContractTest.groovy:22-136` — contrato atual para duas entradas e sete arquivos de `02`.
  - `ContractRuleRenameContractTest.groovy:22-220` — dez arquivos de `03`, 29 caminhos e papéis atualizados.
  - `FileRenameContractTest.groovy:36-230` — nomes atuais, contagens, anti-drift e catálogo preservado.
  - `ContractTemplateRenameContractTest.groovy:31-190` — JSON nas linhas 20–25 do índice e demais contagens.
- Atualizar as cinco suítes semânticas:
  - `HardStopContractTest.groovy:8-139` — ler mensagens em A2, dicionário em A1 e Gates no novo entry point.
  - `DestinationContractTest.groovy:36-139` — entrada `01/00`; nativos `02/03`; comando `02/04`; execução `02/05`; relatório `02/07`; classificação `03/01`; proveniência `03/10`.
  - `CatalogSyncContractTest.groovy:9-171` — validação em `03/08`; tabela sob `### 1.1`; identidade nativa em `02/03`.
  - `ProcedureContractTest.groovy:151-263` — modelo aninhado em `03/05`; metachaves (chaves que descrevem outras chaves) em `03/01`; novas guardas de cadeia.
  - `ReadmeConsistencyTest.groovy:157-246` — novo entry point; plugin (extensão que adiciona funções ao Maven) em `02/04`; `requiresProject` em `02/05`.
- Todas as suítes validam a distribuição 2 / 7 / 10 / 6 / 4 entre as cinco pastas.
- As verificações opt-in do JAR esperam 29 arquivos.
- A lógica de migrações antigas é substituída pelo contrato atual.
- Os nomes das suítes e seu registro no runner (programa que executa as suítes) permanecem inalterados.
- `HardStopContractTest` compara os códigos do corpus (conjunto de arquivos analisados) com o registro de A2.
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
3. **Given** a árvore da Fase 3, **When** `mvn -B clean integration-test` é executado, **Then** todas as fixtures (cenários de teste com combinações de flags) passam.
4. **Given** o JAR instalado, **When** `mvn -B test "-Deda.verify.installed.jar=true"` é executado, **Then** o JAR contém os 29 arquivos e as referências.
5. **Given** as 11 suítes, **When** elas são lidas, **Then** validam a distribuição 2 / 7 / 10 / 6 / 4 e não mantêm a lógica de migrações antigas.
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

Critério de linguagem e didática (obrigatório):
- Leitor-alvo: estudante do 1º ano de Engenharia da Computação que não conhece o projeto; profissional recém-chegado à empresa; pessoa sem experiência em engenharia de software.
- Use linguagem simples, direta e objetiva; frases curtas; voz ativa.
- Explique cada termo técnico entre parênteses na primeira ocorrência, em linguagem popular e em uma frase.
- Não repita a explicação nas ocorrências seguintes; use o termo sem parênteses.
- Expanda cada sigla na primeira ocorrência.
- Inclua um exemplo curto em todo termo abstrato.
- Inclua a seção "Glossário" com a tabela Termo | Explicação simples | Onde aparece.
- A definição do glossário é a mesma da primeira ocorrência; o glossário é referência, não repetição no corpo.

Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo. | Seções 1, 2 e 3 |
| Procedimento empacotado | Conjunto de arquivos de instrução que um agente lê de dentro do JAR. | Seções 1, 2 e 5 |
| JAR | Arquivo compactado que reúne o archetype e os recursos que viajam com ele. | Seções 1, 2 e 5 |
| Agente | Programa que lê instruções e executa tarefas. | Seções 1, 2 e 4 |
| Prompt executável | Texto de instrução que o agente executa em uma etapa da cadeia. | Seções 1, 2, 5 e 7 |
| Markdown | Formato de texto simples com marcações leves. | Seções 1, 2 e 5 |
| JSON | Formato de texto simples para dados estruturados. | Seções 1, 2 e 5 |
| Gate | Portão de verificação que bloqueia o avanço quando uma condição falha. | Seções 2 e 7 |
| Parada | Interrupção obrigatória do procedimento com código e mensagem. | Seções 2 e 7 |
| Referência normativa | Documento que define uma regra, mas não é uma etapa executável. | Seções 1, 2, 5 e 7 |
| Documento de enquadramento | Documento que explica o papel ou a ordem, sem executar etapas. | Seções 1, 2 e 7 |
| Anexo | Documento de consulta que complementa as regras. | Seções 1 e 6 |
| Dono único | Regra que apenas um arquivo pode definir. | Seções 1, 2, 5 e 7 |
| Catálogo | Lista de propriedades e arquivos que o archetype conhece. | Seções 2, 6 e 7 |
| Flag | Opção `-D` passada ao Maven. | Seções 2, 5 e 7 |
| Contrato | Objeto JSON que descreve a entidade e as escolhas do módulo. | Seções 2 e 7 |
| Proveniência | Origem de cada valor: contrato, derivado, inferência ou padrão. | Seções 2, 5 e 7 |
| Serialização | Conversão de uma estrutura em texto para gravar ou transportar. | Seções 2, 5 e 7 |
| Suíte de verificação | Script de checagem automática que falha o build. | Seções 2, 4, 5 e 7 |
| Guarda anti-drift | Guarda que impede o retorno de nomes antigos. | Seções 2 e 7 |
| Opt-in | Modo ativado só quando alguém pede explicitamente. | Seções 2 e 5 |
| Determinismo | Propriedade em que a mesma entrada produz sempre a mesma saída. | Seções 1, 2 e 3 |
| Mapa ou índice | Documento que lista os arquivos e fixa a ordem de leitura. | Seções 2, 5 e 7 |
| Build | Processo de compilar, testar e empacotar. | Seções 2 e 7 |
| Pós-processador | Script que ajusta o projeto depois da geração. | Seções 2 e 6 |
| Redirect | Arquivo-ponte que só aponta para outro arquivo. | Seções 2 e 6 |
| STATE genérico | Objeto único que guardaria todo o estado do procedimento; proibido. | Seções 2 e 6 |
| FQN | Nome completo de uma classe, com pacote. | Seção 7 |
| POJO | Classe simples que só guarda dados. | Seção 7 |
| Enum | Lista fechada de valores possíveis. | Seção 7 |
| Import | Declaração que permite usar uma classe de outro pacote. | Seção 7 |
| Regex | Padrão de texto usado para validar um valor. | Seção 7 |
| Fixture | Cenário de teste com uma combinação de flags. | Seção 7 |
| Command line | Linha de comando executada no terminal. | Seções 5 e 7 |
| Spec | Documento de especificação de uma funcionalidade. | Seções 2 e 4 |
| Constitution | Documento de princípios do projeto. | Seções 4, 5 e 7 |
| Commit | Registro de uma versão no Git. | Seções 1 e 2 |
| Working tree | Árvore de trabalho do Git. | Seções 1 e 2 |
| Maven | Ferramenta que compila o projeto e executa os testes. | Seção 2 |
| API | Forma padronizada de um programa oferecer funções a outro. | Seção 2 |
| Spring Boot | Estrutura que monta aplicações escritas na linguagem Java. | Seção 2 |
| Java | Linguagem de programação usada pelos módulos gerados. | Seção 2 |
| Git | Sistema que registra versões de arquivos. | Seções 1 e 2 |
| Metadados | Informações que descrevem os dados. | Seção 7 |
| Plugin | Extensão que adiciona funções ao Maven. | Seção 7 |
| Fallback | Valor de reserva. | Seção 2 |
| Template | Modelo de texto usado como base. | Seções 2 e 7 |
| Manifesto | Lista de arquivos. | Seção 7 |
| Metachave | Chave que descreve outras chaves. | Seção 7 |

Metadiretrizes para o Specify (não são requisitos do produto):
- Este texto é a descrição da feature; produza a especificação a partir dele.
- Foque em WHAT e WHY; não detalhe stack, frameworks, APIs ou estrutura de código. Se a demanda citar stack, preserve apenas como restrição declarada.
- Requisitos funcionais testáveis; critérios de sucesso mensuráveis e agnósticos de tecnologia.
- Máximo de 3 marcadores [NEEDS CLARIFICATION], apenas para decisões críticas.
- Registre premissas e não amplie o escopo.
- Preserve nomes, números e restrições citados na demanda.
- Use o contexto do produto apenas para WHAT/WHY e compatibilidade.
- Não copie stack, frameworks, APIs, schemas ou estrutura de código.
- Não copie requisitos de outras features; use o contexto para termos, papéis e compatibilidade.
- Não transforme a spec em inventário retroativo do sistema.
- Preserve os limites de compatibilidade citados.
- Aplique os guardrails de nomenclatura; a lógica de faseamento depende de Fase/Phase no título.
