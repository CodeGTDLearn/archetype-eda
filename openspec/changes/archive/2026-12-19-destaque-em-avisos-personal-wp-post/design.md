# Design

## Context

Ver `proposal.md - Why`. O alvo é o comando em Markdown `personal-wp-atualizar-post_meta.md` (281 linhas, fora deste repositório), organizado em ETAPA 0–6, MANOBRAS 01–04, ABORTOS e PROIBIDO. O comando é executado por um agente que lê o texto; portanto, as "regras" são o próprio contrato de comportamento.

Restrições do plano aprovado na exploração:
- Alterar somente ETAPA 2, ETAPA 3, MANOBRA 01, idempotência 02–04 e ABORTOS.
- Não mudar frontmatter, ETAPA 0, ETAPA 1, blocos PHP das manobras, ETAPA 6 e PROIBIDO.
- Manter o estilo enxuto e em português do documento.

## Goals / Non-Goals

**Goals:**
- Tornar a condição da linha-âncora idêntica em validação, busca e aborto.
- Garantir `MANOBRA` e motivo preenchidos em todo aborto.
- Cobrir todos os estados de idempotência 02–04 sem duplicação silenciosa.
- Delimitar função sem cair em chaves de strings, heredoc/nowdoc e comentários.

**Non-Goals:**
- Alterar o comportamento das manobras 01–04 ou os blocos PHP inseridos.
- Mudar a ETAPA 6 (entrega A/B/C), a ETAPA 0/1/5 ou PROIBIDO.
- Criar comandos ou arquivos auxiliares.

## Decisions

- **Âncora única em todo o comando:** "linha que inicia com `add_filter` (sem diferenciar maiúsculas) e contém `save_style_css`". Alternativa descartada: aceitar `add_filter` indentado ou em qualquer posição; poderia inserir o bloco no lugar errado e reabrir ambiguidade.
- **Mapeamento de `MOTIVO`:** falhas da ETAPA 2 usam `Item obrigatório ausente` (exceto `declare(`, que tem motivo próprio); `Função inexistente`, `Não encontrado`, `Ambíguo` e `Limite de função inválido` ficam para ETAPA 3 e MANOBRA 01. Isso separa "validação de arquivo" de "busca estrutural".
- **Mapeamento de `MANOBRA` na ETAPA 2:** `01, 02, 03 e 04` para falta de `<?php` ou `declare(`; `02 e 03` para falta de `blocksy_render_post_author_details`; `04` para falta de `blocksy_render_post_author_avatar`; `01` para falta da linha-âncora. Com `FUNÇÃO: —` e `TRECHO ESPERADO` igual ao item exigido.
- **`TRECHO ESPERADO` em condições negativas:** para `<?php` ausente, "linha inicial `<?php`"; para `declare(` encontrado, "ausência de `declare(` no arquivo"; para âncora, "linha que inicia com `add_filter` (sem diferenciar maiúsculas) contendo `save_style_css`".
- **Delimitação de função:** casamento de chaves a partir do `{` da declaração, ignorando chaves em strings, heredoc/nowdoc e comentários `//`, `#`, `/* */`; se não fechar, aborta `Limite de função inválido`.
- **Idempotência 02–04:** tabela de seis estados. Estados mistos (`antes` + marcador; `antes` + `depois`) abortam `Ambíguo` em vez de reparo. Alternativa descartada: manter "marcador presente = aplicada", que esconde parcialidade.
- **Template fixo de aborto:** bloco `ABORTO · <MOTIVO>` com seis campos e lista de sugestões `O QUE FAZER` por motivo; inclui `Item obrigatório ausente` e `Limite de função inválido`.

## Risks / Trade-offs

- **Âncora sem indentação** → se o `post-meta.php` real indentar `add_filter`, o comando aborta com aviso claro; mitigação: o aborto orienta conferir o arquivo e o texto não finge sucesso.
- **Arquivo alvo fora do repositório** → sem diff/rollback versionado por este repo; mitigação: conferir o arquivo inteiro após editar e manter o plano como referência de rollback manual.
- **Texto-modelo longo dentro do comando** → risco de duplicar regras; mitigação: manter uma única definição de cada regra e só referenciar nas demais etapas.
- **Deriva de redação entre ETAPA 2, ETAPA 3 e MANOBRA 01** → mitigação: replicar literalmente a mesma frase de âncora nos quatro pontos (ETAPA 2, ETAPA 3, MANOBRA 01 e ABORTOS).

## Migration Plan

1. Aplicar as edições no comando externo via agente de execução, na ordem da seção 5 do plano (ETAPA 2 → ETAPA 3 → MANOBRA 01 → idempotência 02–04 → ABORTOS).
2. Reler o arquivo inteiro e verificar os 7 critérios de aceite do plano, inclusive ausência da regra antiga "Marcador já presente acima da linha".
3. Rollback: restaurar do backup manual do `.md` original.
