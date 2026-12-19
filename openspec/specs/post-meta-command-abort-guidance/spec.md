# post-meta-command-abort-guidance Specification

## Purpose

Define o comportamento do comando `personal-wp-atualizar-post_meta` para validação inicial, busca de função/trecho/âncora, idempotência das manobras 02–04 e formato dos avisos de aborto.

## Requirements

### Requirement: Validação inicial consistente com a âncora real
O comando MUST abortar antes das manobras se faltar `<?php`, qualquer uma das funções `blocksy_render_post_author_details` ou `blocksy_render_post_author_avatar`, ou a linha que inicia com `add_filter` (sem diferenciar maiúsculas) e contém `save_style_css`. Também MUST abortar se o arquivo contiver `declare(`.

#### Scenario: Item obrigatório ausente
- **WHEN** o arquivo não contém a declaração da função `blocksy_render_post_author_avatar`
- **THEN** o comando aborta na ETAPA 2 com `MANOBRA: 04` e `TRECHO ESPERADO` igual ao item exigido

#### Scenario: Âncora fora do início da linha
- **WHEN** a linha com `add_filter` e `save_style_css` não inicia com `add_filter`
- **THEN** o comando aborta na ETAPA 2 por ausência da linha-âncora, com `MANOBRA: 01`

#### Scenario: Declare encontrado
- **WHEN** o arquivo contém `declare(`
- **THEN** o comando aborta na ETAPA 2 com `MANOBRA: 01, 02, 03 e 04` e motivo `declare( encontrado`

### Requirement: Busca estrutural de função, trecho e âncora
O comando MUST delimitar o corpo da função por casamento de chaves a partir do `{`, ignorando chaves em strings, heredoc/nowdoc e comentários `//`, `#` e `/* */`. O trecho MUST ser procurado só dentro do corpo da função; a âncora MUST ser procurada no arquivo inteiro, linha a linha. Zero ocorrências e duas ou mais ocorrências de função, trecho ou âncora MUST abortar; número de linha nunca é referência.

#### Scenario: Chave em string ou comentário
- **WHEN** o corpo da função contém `{` ou `}` dentro de string, heredoc/nowdoc ou comentário
- **THEN** a delimitação ignora esses caracteres e continua até a chave de fechamento real

#### Scenario: Função sem fechamento
- **WHEN** o corpo da função não pode ser delimitado até o fim do arquivo
- **THEN** o comando aborta com motivo `Limite de função inválido`

#### Scenario: Ocorrência ambígua
- **WHEN** a função, o trecho ou a âncora aparece duas ou mais vezes
- **THEN** o comando aborta com motivo `Ambíguo`

#### Scenario: Ocorrência ausente
- **WHEN** a função, o trecho ou a âncora não aparece nenhuma vez
- **THEN** o comando aborta com motivo correspondente (`Função inexistente`, `Não encontrado` ou `Item obrigatório ausente` na ETAPA 2)

### Requirement: Aborto da MANOBRA 01 por âncora inválida
A MANOBRA 01 MUST abortar conforme a ETAPA 3 quando a linha-âncora não existir ou houver mais de uma linha que inicia com `add_filter` (sem diferenciar maiúsculas) e contém `save_style_css`. O motivo MUST ser `Não encontrado` quando não houver âncora e `Ambíguo` quando houver mais de uma.

#### Scenario: Âncora inexistente
- **WHEN** a MANOBRA 01 não encontra a linha-âncora no arquivo
- **THEN** o comando aborta com `MANOBRA: 01` e motivo `Não encontrado`

#### Scenario: Mais de uma âncora
- **WHEN** a MANOBRA 01 encontra duas ou mais linhas-âncora
- **THEN** o comando aborta com `MANOBRA: 01` e motivo `Ambíguo`

### Requirement: Aviso de aborto com formato fixo
Todo aborto MUST entregar exatamente o bloco fixo `ABORTO · <MOTIVO>` com os campos `MANOBRA`, `FUNÇÃO`, `TRECHO ESPERADO`, `O QUE FOI ENCONTRADO`, `MOTIVO` e `O QUE FAZER`, sem entregar o arquivo e sem executar a ETAPA 6. Na ETAPA 2, `MANOBRA` MUST ser mapeada pelo item ausente; nas demais etapas é a manobra em processamento. Sem função aplicável, `FUNÇÃO` é `—`.

#### Scenario: Aborto na ETAPA 2
- **WHEN** falta a função `blocksy_render_post_author_details`
- **THEN** o bloco de aborto informa `MANOBRA: 02 e 03`, `FUNÇÃO: —` e o item exigido em `TRECHO ESPERADO`

#### Scenario: Motivo do aborto
- **WHEN** o comando aborta por qualquer motivo da lista (`Não encontrado`, `Ambíguo`, `Função inexistente`, `Item obrigatório ausente`, `Limite de função inválido` ou `declare( encontrado`)
- **THEN** o campo `O QUE FAZER` traz a sugestão correspondente ao motivo e nenhum arquivo é entregue

### Requirement: Idempotência completa das manobras 02 a 04
Antes de alterar, o comando MUST classificar as manobras 02–04 conforme a tabela de seis estados: aplica quando há exatamente um "antes", nenhum "depois" e nenhum marcador; ignora quando há exatamente um "depois" e nenhum "antes"; aborta como `Ambíguo` quando há "antes" e marcador, "antes" e "depois", ou duas ou mais ocorrências de "antes" ou "depois"; aborta como `Não encontrado` quando não há "antes" nem "depois". O comando MUST nunca duplicar linha ou marcador.

#### Scenario: Aplica a manobra
- **WHEN** há exatamente uma linha "antes", nenhuma linha "depois" e nenhum marcador
- **THEN** o comando substitui "antes" por "depois" e insere o marcador acima

#### Scenario: Manobra já aplicada
- **WHEN** a linha "antes" está ausente e há exatamente uma linha "depois"
- **THEN** a manobra é registrada como ignorada e não é duplicada

#### Scenario: Estado misto
- **WHEN** há "antes" e marcador, ou "antes" e "depois" simultaneamente
- **THEN** o comando aborta com motivo `Ambíguo`

#### Scenario: Trecho ausente
- **WHEN** não há linha "antes" nem linha "depois"
- **THEN** o comando aborta com motivo `Não encontrado`
