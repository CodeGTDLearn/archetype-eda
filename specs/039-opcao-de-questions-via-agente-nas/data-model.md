# Data Model: Segunda Opção de Prompt com Opções do Archetype Perguntadas pelo Agente

**Feature**: `039-opcao-de-questions-via-agente-nas` | **Date**: 2026-12-22

Este modelo descreve os elementos de documentação e de fluxo do prompt. Não há persistência em banco nem classes de produção; os “dados” são os itens do prompt no README, a lista de opções do archetype, as respostas da coleta, o fragmento velado e a conferência final.

## Entidades

### PromptItem

Representa um item numerado do prompt no tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)”.

| Campo | Tipo | Regra |
|---|---|---|
| `numero` | inteiro 0–9 | O preâmbulo `0. PROCEDIMENTO` permanece 0; o item 1 é `TIPOS DE PROMPT`; os itens atuais 1–8 viram 2–9. |
| `numeroAnterior` | inteiro ou nulo | 0 para o preâmbulo; 1–8 para os itens atuais; nulo para o novo item 1. |
| `titulo` | texto | Preservado para os itens atuais (ex.: `TIPO DE MÓDULO`, `APPLICATION NAME`, `PACKAGE BASE`, `USE-CASE`, `CONTRATO JSON`, `OPÇÕES DO ARCHETYPE`, `PASTA DE DESTINO`, `INSTRUÇÕES DE EXECUÇÃO`); novo título `TIPOS DE PROMPT` no item 1. |
| `subtipo` | texto ou nulo | O item 1 tem os subtipos `1.1` e `1.2`; os demais não têm subtipo. |
| `texto` | texto | O conteúdo normativo do item; no tipo 1, o texto dos itens atuais é preservado, com exceção da numeração e das referências cruzadas. |

**Regras de identidade e unicidade**:
- Cada número de 0 a 9 aparece uma única vez no bloco do tipo 1, sem repetição nem lacuna.
- O número 1 pertence a `TIPOS DE PROMPT` com os subtipos 1.1 e 1.2.
- O número 7 pertence a `OPÇÕES DO ARCHETYPE` no tipo 1 e fica ausente do primeiro fragmento do tipo 2.

### PromptBlock

Representa um bloco de prompt do tópico: o tipo 1 (completo, com opções transcritas) ou o tipo 2 (curto, primeiro fragmento).

| Campo | Tipo | Regra |
|---|---|---|
| `tipo` | `1` ou `2` | O tipo 1 corresponde ao subtipo 1.1; o tipo 2 corresponde ao subtipo 1.2. |
| `itens` | lista de `PromptItem` | Tipo 1: itens 0, 1, 2, 3, 4, 5, 6, 7, 8 e 9. Tipo 2: itens 0, 1, 2, 3, 4, 5, 6, 8 e 9 (sem o 7). |
| `tamanho` | inteiro (linhas ou caracteres) | O tipo 2 deve ser menor que o tipo 1. |
| `opcoesTranscritas` | booleano | Verdadeiro no tipo 1; falso no tipo 2. |

**Relações**: o tipo 2 referencia o `OptionBlock` do tipo 1 (item 7) como fonte da lista de perguntas, sem copiá-lo.

### OptionBlock

Representa o bloco `OPÇÕES DO ARCHETYPE` do tipo 1 (item 7).

| Campo | Tipo | Regra |
|---|---|---|
| `numeroItem` | inteiro | 7 no tipo 1; o antigo número 6 corresponde ao bloco de opções, hoje equivalente à seção 9 do `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md` no JAR. |
| `subitens` | lista 7.1–7.5 | `7.1 TESTABILIDADE`, `7.2 EXTERNALIZAÇÃO DE PROPERTIES`, `7.3 BUILD E FORMATO`, `7.4 GIT`, `7.5 METADADOS`. |
| `linhasDeOpcao` | lista de 19 linhas | Cada linha declara `(Default: ...)` e pertence a uma das 18 flags; o conteúdo de rótulos, marcações e defaults é preservado do tipo 1 atual. |
| `flagsCobertas` | conjunto de 18 flags | As 18 flags opcionais publicadas hoje; o catálogo tem 29 flags e as outras não entram neste bloco. |
| `camposTexto` | conjunto | Porta da API, URL do remoto, branch, descrição do projeto e dependências extras; são as opções que aceitam resposta livre. |
| `marcadorDesvio` | `[X]` | Marca o desvio do padrão; vazio aplica o valor padrão do catálogo. |

**Invariante**: o conteúdo de opções do item 7 do tipo 1 não muda com a feature; apenas o número do item e dos subitens muda na renumeração.

### OptionList

Representa a lista de opções que o agente deve perguntar no tipo 2.

| Campo | Tipo | Regra |
|---|---|---|
| `origem` | Seção 9 do `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md` no JAR / item 7 do tipo 1 | Deriva do bloco `OPÇÕES DO ARCHETYPE` do tipo 1; não é transcrita no tipo 2. |
| `itens` | 18 flags / 19 linhas de opção | Cada opção tem rótulo, valor padrão e, quando aplicável, permissão de resposta livre. |
| `ordem` | ordem do bloco | A ordem das opções e a cascata pai antes do filho são as mesmas do bloco do tipo 1. |

### QuestionAnswer

Representa a resposta do usuário para uma opção durante a coleta do tipo 2.

| Campo | Tipo | Regra |
|---|---|---|
| `opcao` | referência à `OptionList` | Cada opção da lista é perguntada; nenhuma opção é pulada. |
| `resposta` | valor escolhido, texto livre ou vazio | Nos campos de texto livre, o texto é validado pelo padrão do campo; nas demais opções, a resposta fica restrita às opções oferecidas. |
| `estado` | `pendente`, `perguntada`, `valida`, `invalida`, `padrao` | Resposta fora do padrão volta a `perguntada`; ausência de resposta gera `padrao` com o valor padrão. |
| `origem` | `ferramentaQuestoes` ou `textoChat` | A ferramenta de questões é a prioridade; texto no chat é apenas fallback. |
| `valorFinal` | valor da opção | Corresponde à resposta válida ou ao valor padrão do catálogo. |

**Transições de estado**:
1. `pendente` → `perguntada` ao iniciar a pergunta (ferramenta de questões ou fallback em texto).
2. `perguntada` → `valida` quando a resposta é aceita.
3. `perguntada` → `invalida` quando a resposta está fora do padrão; em seguida volta a `perguntada` para refazer.
4. `perguntada` → `padrao` quando não há resposta; o `valorFinal` é o valor padrão.
5. Na conferência final, `pendente` volta a `perguntada`; se continuar sem resposta, vira `padrao`.

### FinalConference

Representa a conferência final antes de montar o segundo fragmento.

| Campo | Tipo | Regra |
|---|---|---|
| `opcoesVerificadas` | lista de `QuestionAnswer` | 100% das opções do archetype conferidas. |
| `pendencias` | lista de opções sem resposta | Para cada pendência, perguntar a opção ao usuário; se continuar sem resposta, aplicar o valor padrão. |
| `concluida` | booleano | Verdadeira somente quando não sobra pendência sem tratamento. |

**Invariante**: a conferência acontece antes de montar o segundo fragmento; com pendência tratada, o fluxo segue para a montagem.

### VeiledFragment

Representa o segundo fragmento velado montado após a coleta.

| Campo | Tipo | Regra |
|---|---|---|
| `formato` | igual ao item 7 do tipo 1 | Subitens 7.1–7.5, rótulos, marcações `[X]` e valores padrão; texto textualmente equivalente ao bloco de opções do tipo 1. |
| `conteudo` | texto | Preenchido com as respostas válidas e os valores padrão; reflete a resposta dada (por exemplo, `[X]` no desvio do padrão). |
| `velado` | booleano | Sem exibição automática ao usuário. |
| `ofertaVisualizacao` | pergunta única | Feita após a conferência final: o usuário pode ver o fragmento; exibir somente se a resposta for sim. |
| `posicao` | item 7 | Inserido entre o CONTRATO JSON (item 6) e a PASTA DE DESTINO (item 8). |

### CombinedPrompt

Representa a soma do primeiro e do segundo fragmentos fornecida ao pré-processamento.

| Campo | Tipo | Regra |
|---|---|---|
| `primeiroFragmento` | `PromptBlock` do tipo 2 | Itens 0, 1, 2–6, 8 e 9; sem o item 7. |
| `segundoFragmento` | `VeiledFragment` | Inserido na posição do item 7. |
| `itensFinais` | sequência 0–9 | Ordem normativa preservada: 0, 1, 2–6, 7 (fragmento velado), 8, 9. |
| `equivalenciaOpcoes` | verdadeiro | O bloco de opções da soma é textualmente equivalente ao bloco do tipo 1. |
| `efeitosNoPreprocessamento` | nenhum | O comportamento do pré-processamento, do processamento e do pós-processamento não muda; nenhuma flag nova. |

### ValidationEvidence

Representa a evidência de que a entrega não causou disrupção.

| Campo | Tipo | Regra |
|---|---|---|
| `testes` | resultados de suítes | `PromptTypeContractTest`, `SpecFlagOptionsContractTest`, `ReadmeConsistencyTest` e demais suítes passam. |
| `comandos` | saídas de build | `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B clean integration-test` sem falha. |
| `contagens` | 54 arquivos / 29 flags | Procedimento empacotado com 54 arquivos (48 Markdown e 6 JSON) e catálogo com 29 flags preservados. |
| `arquivosIntactos` | lista de caminhos | Nenhuma alteração em `src/main/`, `pom.xml` nem `archetype-resources/`. |

## Relações

- `PromptBlock` (tipo 1) contém `OptionBlock` no item 7.
- `PromptBlock` (tipo 2) referencia `OptionBlock` como origem de `OptionList`, sem copiar o bloco.
- `QuestionAnswer` pertence a `OptionList`; o conjunto de respostas alimenta `FinalConference` e `VeiledFragment`.
- `VeiledFragment` é inserido em `CombinedPrompt` na posição do item 7.
- `ValidationEvidence` comprova as invariantes de escopo e de não disrupção.

## Regras transversais

- O prompt do tipo 1 preserva 100% das opções atuais e o texto do bloco de opções; a feature não altera o procedimento empacotado nem o catálogo de flags.
- O tipo 2 não transcreve as opções e é mais curto que o tipo 1.
- O fragmento velado não é exibido automaticamente; a exibição depende de resposta sim a uma pergunta única após a conferência final.
- A soma mantém a ordem normativa do prompt e é equivalente ao tipo 1 no bloco de opções.
- Nenhuma entidade cria estado persistente no repositório; o fragmento velado é texto produzido pelo agente na execução do prompt.
