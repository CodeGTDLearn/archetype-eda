# Data Model: Auditoria dos Selos e Etapas do Pré-processamento

**Feature**: `037-auditoria-das-03-fases-de-processamento` | **Date**: 2026-12-21

Não há banco de dados. As entidades são artefatos de arquivo: o procedimento empacotado, o manifesto gerado no build, o registro local do último ciclo e a tabela impressa pelo verificador. Os valores são texto UTF-8; os campos de registro usam percent-encoding (codificação de caracteres especiais em `%XX`) para caber em uma linha.

## Selo

Código curto que comprova que um arquivo empacotado foi aberto até o fim.

| Campo | Tipo | Regra |
|---|---|---|
| `valor` | texto (8 hex) | 8 caracteres hexadecimais minúsculos, únicos entre os 54 arquivos |
| `origem` | texto | Caminho relativo do arquivo em `llm-maven-flags-inference/`, com `/` |
| `algoritmo` | texto fixo | `sha256(pathUtf8 + 0x00 + bytesDoArquivoFonte)[0..7]` |
| `linhaEmpacotada` | texto | `<!-- EDA-PROMPT-SEAL: <valor> -->`; última linha dos 48 Markdown empacotados |

**Regras de validação**:
- Todo selo é determinístico: a mesma entrada produz o mesmo selo (FR-001, SC-001).
- Dois arquivos não podem ter o mesmo selo; o build falha se houver colisão.
- O selo dos 6 JSON existe no manifesto e não é anexado ao JSON, para manter o arquivo válido (FR-002, FR-021).

## EntradaDoManifesto

Uma linha do manifesto que descreve um dos 54 arquivos do procedimento.

| Campo | Tipo | Regra |
|---|---|---|
| `order` | inteiro 1..54 | Posição no inventário do mapa; 1..43 são os documentos da ordem global |
| `path` | texto | Caminho relativo a `llm-maven-flags-inference/`; único; com `/` |
| `seal` | texto (8 hex) | Selo do arquivo; obrigatório para 100% das entradas |
| `policy` | enum | `sempre` (43), `condicional` (6) ou `sob-demanda` (5) |
| `condition` | texto | Vazio para `sempre`; condição objetiva obrigatória para `condicional` e `sob-demanda` |

**Regras de validação**:
- Exatamente 54 entradas: 43 `sempre`, 6 `condicional` e 5 `sob-demanda` (FR-003, FR-004, SC-004).
- As 43 primeiras entradas preservam a ordem global do mapa (FR-005).
- A lista de arquivos do manifesto coincide com os 54 arquivos da pasta-fonte; qualquer sobra ou falta falha o build.
- O manifesto fica em `target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv`, fora de `llm-maven-flags-inference/`.

## PoliticaDeCobertura e CondicaoDeAcionamento

Classificação de leitura de cada arquivo e critério objetivo usado pelo agente para decidir se ele foi acionado no ciclo.

| Política | Quantidade | Ordem | Condição de acionamento |
|---|---:|---|---|
| `sempre` | 43 | 1..43 | Vazia; obrigatório em todo ciclo |
| `condicional` | 6 | 44..49 | Tabela de condições dos templates JSON em `contracts/prompt-audit-manifest-contract.md` |
| `sob-demanda` | 5 | 50..54 | Tabela de condições das referências normativas em `contracts/prompt-audit-manifest-contract.md` |

**Regras de validação**:
- `sempre` sempre cobra selo; `condicional` e `sob-demanda` não acionados não contam falta.
- Acionado com selo válido entra como `lido`; acionado sem selo entra como `sem_selo` e conta falta (FR-009, FR-010).

## SwitchRelatorioEtapas

Chave declarada pelo operador no prompt inicial que liga a auditoria sob demanda.

| Campo | Tipo | Regra |
|---|---|---|
| `nome` | texto fixo | `relatorio_etapas` |
| `valor` | enum | `true`, `on` ou `sim` ligam; ausente, `false`, `off`, `nao` ou inválido mantêm desligado |
| `padrao` | booleano | `false` (desligado) |
| `efeitos` | lista | Exibir selo, gravar registro, avaliar condições, ligar `show_archetype_post_generate_log`, executar o verificador e mostrar a tabela |

**Regras de validação**:
- Desligado, o fluxo atual não muda e o registro não é obrigatório (FR-006, SC-003).
- Ligado, a ligação do log do pós-processamento é automática e não cria flag nova no catálogo Maven (FR-016).

## RegistroDoUltimoCiclo

Arquivo único que guarda os selos, as etapas e a decisão do ciclo mais recente.

| Campo | Tipo | Regra |
|---|---|---|
| `caminho` | caminho | `~/.eda-archetype/prompt-audit/last-run.txt`, resolvido a partir do diretório home do usuário |
| `formato` | texto | UTF-8; linhas `tipo|campo=valor|...`; valores percent-encoded; `#` inicia comentário |
| `ciclo` | estado | Ausente → aberto na primeira linha → substituído por inteiro no primeiro registro do próximo ciclo |
| `historico` | política | Nenhum; apenas o último ciclo permanece |
| `concorrencia` | política | Fora do escopo; se dois ciclos escreverem ao mesmo tempo, a última escrita vence |

## LinhaDeRegistro

Cada linha do registro tem um `tipo` e campos `chave=valor`.

| Tipo | Campos obrigatórios | Campos opcionais | Regra |
|---|---|---|---|
| `prompt` | `order`, `path`, `status` | `seal`, `condition` | `status` em `lido`, `nao_aplicavel` ou `sem_selo`; `seal` do manifesto em `lido`; `-` em `nao_aplicavel` e `sem_selo` |
| `processing` | `command`, `exit` | — | `command` é o comando Maven completo; `exit` é o código de saída inteiro |
| `post` | `log` | — | `log` é o texto do log do pós-processamento, com quebras codificadas |
| `decision` | `choice`, `missing` | `note` | `choice` em `parar` ou `continuar`; `missing` é o caminho ou a ordem do selo obrigatório faltante |

**Regras de validação**:
- A primeira linha `prompt` de um novo ciclo trunca o arquivo anterior.
- Linhas `prompt` de obrigatórios são gravadas uma a uma, no momento da leitura (incremental).
- `nao_aplicavel` só é válido para `condicional` ou `sob-demanda`; para `sempre` é inválido.
- `processing` e `post` só existem em ciclo com o switch ligado.
- A linha `decision` só aparece depois de uma pergunta ao usuário causada por falta de selo obrigatório (FR-014, SC-013).

## ResultadoDaVerificacao e TabelaUnica

Saída determinística do verificador sobre um par manifesto + registro.

| Campo | Tipo | Regra |
|---|---|---|
| `statusPorItem` | mapa | Para cada uma das 54 entradas: `lido`, `nao_aplicavel`, `faltando`, `fora_de_ordem` ou `invalido` |
| `recebidos` | inteiro | Quantidade de selos obrigatórios válidos recebidos (0 a 43) |
| `esperados` | inteiro | Sempre 43 para o critério de “bate” |
| `resultado` | enum | `bate` ou `nao_bate` |
| `codigoSaida` | inteiro | `0` para `bate`; `1` para `nao_bate`; `2` para erro de uso ou arquivo inválido |
| `decisaoNecessaria` | booleano | `true` quando falta algum selo obrigatório |
| `linhasDaTabela` | lista | Uma linha por item do manifesto, mais as linhas de processamento, pós-processamento e decisão |

**Regras de validação**:
- `resultado = bate` somente com 43 selos obrigatórios válidos, na ordem, e nenhum acionado sem selo (FR-010, FR-011, FR-013).
- A tabela única tem as colunas `Etapa`, `Caminho`, `Selo`, `Status`, `Recebidos/Esperados` e `Resultado`, e cobre as três etapas (FR-012, FR-017).
- O valor de flag derivado do contrato não aparece na tabela: o comando é exibido com `-Dflag=***` (FR-015).
- A mesma entrada de manifesto e registro produz exatamente a mesma saída (FR-011).

## InstrucaoDeAuditoria

Bloco fixo injetado na cópia empacotada do prompt de entrada antes da linha de selo.

| Campo | Tipo | Regra |
|---|---|---|
| `origem` | arquivo | `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` |
| `destino` | arquivo empacotado | `target/classes/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md`, antes do selo |
| `conteudo` | texto | Switch, exibição do selo, registro, condições, log do pós-processamento, verificador, tabela, pergunta ao usuário, decisão, privacidade, limite da prova e independência de harness |
| `fonte` | arquivo-fonte | Permanece sem a instrução e sem o selo |

**Regras de validação**:
- O prompt de entrada empacotado continua terminando na linha de selo.
- Os 54 arquivos-fonte e os 6 JSON-fonte permanecem idênticos (FR-021, FR-025).

## EvidenciaDeImpacto

Registro verificável de que a entrega preservou o legado.

| Campo | Tipo | Regra |
|---|---|---|
| `fontesDePrompts` | hashes | Iguais antes e depois para os 54 arquivos-fonte |
| `mapa` | contagem | 54 arquivos, 48 Markdown, 6 JSON, 43 documentos |
| `catalogoDeFlags` | contagem | 29 flags, sem flag nova |
| `jarInstalado` | verificação | Contém os 48 Markdown selados e o manifesto fora da pasta do procedimento |
| `suites` | resultado | 100% das suítes atuais e novas passando |
