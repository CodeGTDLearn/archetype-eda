# Proposal

## Why

O comando `personal-wp-atualizar-post_meta` aborta na dúvida, mas cinco pontos deixam o aviso de aborto e a busca de trechos ambíguos: a ETAPA 2 não informa `MANOBRA`, a validação aceita `add_filter` em posição diferente da inserção, o bloco ABORTOS não tem formato fixo, a delimitação de função ignora chaves em strings/comentários e a idempotência 02–04 tem regras sobrepostas. Isso pode gerar abortos vagos ou duplicação de linhas/marcadores.

## What Changes

- ETAPA 2: exigir a âncora como linha que inicia com `add_filter` (sem diferenciar maiúsculas) contendo `save_style_css`; mapear `MANOBRA` e `TRECHO ESPERADO` em todo aborto de validação.
- ETAPA 3: delimitar o corpo da função ignorando chaves em strings, heredoc/nowdoc e comentários; procurar a âncora no arquivo inteiro linha a linha; fechar gatilhos de zero e de duas ou mais ocorrências para função, trecho e âncora.
- MANOBRA 01: abortar explicitamente quando a âncora não existir ou houver mais de uma, sob `Não encontrado` ou `Ambíguo`.
- Idempotência 02–04: tabela de decisão com seis estados (aplica, ignorada, aborta por `Ambíguo` ou `Não encontrado`); estados mistos (`antes` + `depois`, ou marcador + `antes`) abortam como `Ambíguo`.
- ABORTOS: texto-modelo fixo com os seis campos obrigatórios, motivos completos (`Item obrigatório ausente` e `Limite de função inválido` além dos existentes) e sugestões de `O QUE FAZER` por motivo.
- Alinhar redação dos avisos: incluir "(sem diferenciar maiúsculas)" em toda descrição da âncora e fixar o `TRECHO ESPERADO` de `<?php` ausente e de `declare(` encontrado; falhas da ETAPA 2 usam `Item obrigatório ausente`, e `Função inexistente` fica reservado à ETAPA 3.

## Capabilities

### New Capabilities

- `post-meta-command-abort-guidance`: regras do comando `personal-wp-atualizar-post_meta` para validação inicial, busca de função/trecho/âncora, idempotência das manobras 02–04 e formato dos avisos de aborto.

### Modified Capabilities

## Impact

- Arquivo afetado: `C:\Users\edufi\.config\opencode\commands\personal-wp-atualizar-post_meta.md` (fora deste repositório).
- Não altera código, APIs ou dependências do projeto; só o texto do comando e os artefatos de planejamento em `openspec/changes/destaque-em-avisos-personal-wp-post/`.
