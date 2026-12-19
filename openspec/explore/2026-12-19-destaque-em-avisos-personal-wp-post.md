# Revisão do plano de avisos claros no comando personal-wp-atualizar-post_meta

- Data: 2026-12-19
- Comando: /openspec/explore
- Branch: 036-destaque-em-avisos-personal-wp-post
- Slug: destaque-em-avisos-personal-wp-post

## Contexto

- Plano cirúrgico recebido para o comando externo `C:\Users\edufi\.config\opencode\commands\personal-wp-atualizar-post_meta.md`, com 5 pontos (D-01 a D-05) a fechar.
- O arquivo real foi lido inteiro (281 linhas) e as referências de linha do plano conferem.
- Modo explore: nenhum arquivo do comando foi alterado; a worktree recebe apenas este registro.

## Perguntas

- Qual `MOTIVO` usar em cada falha da ETAPA 2: `Item obrigatório ausente` para todos os itens, ou `Função inexistente` para as funções ausentes?
- A âncora "linha que inicia com `add_filter`" significa coluna 0, sem indentação? Se o `post-meta.php` real indentar o `add_filter`, o comando abortará na ETAPA 2.
- A3 deve repetir "(sem diferenciar maiúsculas)" para cumprir o critério de aceite 2, que pede o mesmo texto da ETAPA 2 e da âncora?

## Descobertas

- D-01 confirmado: a ETAPA 2 (linhas 51-58) não define `MANOBRA`, e o bloco ABORTOS (linha 254) exige esse campo; a ETAPA 2 ocorre antes das manobras.
- D-02 confirmado: a ETAPA 2 aceita `add_filter` em qualquer posição (linha 56), enquanto a MANOBRA 01 exige linha que inicia com `add_filter` (linha 74); a regra de zero/ambíguo de hoje só cobre trecho dentro de função (linhas 63-67).
- D-03 confirmado: ABORTOS lista campos soltos (linhas 252-259), sem texto-modelo fixo nem motivos `Limite de função inválido` e `Item obrigatório ausente`.
- D-04 confirmado: a delimitação do corpo por casamento de chaves (linha 62) não manda ignorar chaves em strings, heredoc/nowdoc e comentários.
- D-05 confirmado: as duas regras de idempotência 02-04 (linhas 190-191) se sobrepõem e permitem marcar "aplicada" com o "antes" ainda presente; estados mistos não estão cobertos.
- O novo template A5 nao explicita o mapeamento entre item ausente na ETAPA 2 e `MOTIVO`: `<?php` ausente, funções ausentes e âncora ausente ainda podem cair tanto em `Item obrigatório ausente` quanto em `Função inexistente`/`Não encontrado`.
- A3 diverge levemente de A2 na redação: omite "(sem diferenciar maiúsculas)" ao descrever a linha-âncora.
- "TRECHO ESPERADO igual ao item exigido" fica vago para condições negativas (ausência de `declare(`, presença de `<?php`); o template pede trecho, linha-âncora ou item obrigatório, mas convém fixar a frase de cada caso.
- Várias linhas-âncora passam pela ETAPA 2 (que só checa presença) e só abortam na MANOBRA 01 via A2/A3; isso é coerente com o plano.
- O alvo fica fora deste repositório; a worktree e o snapshot registram apenas a exploração.

## Decisoes

- Manter o escopo do plano: alterar somente ETAPA 2, ETAPA 3, MANOBRA 01, idempotência 02-04 e ABORTOS, sem mudar o comportamento das manobras.
- Alinhar ETAPA 2 e MANOBRA 01 à mesma condição de âncora: linha que inicia com `add_filter` e contém `save_style_css`.
- Estados mistos de idempotência 02-04 (`antes` + `depois`, ou marcador + `antes`) abortam como `Ambíguo`, em vez de reparo silencioso.
- Adotar o texto-modelo fixo de aborto com os 6 campos e `MANOBRA` mapeada na ETAPA 2.
- Nada foi implementado; a execução depende de aprovação do plano e troca para o agente de execução.

## Em aberto

- Fechar o mapeamento explícito de `MOTIVO` para cada item da ETAPA 2.
- Alinhar a redação da âncora em A3 com A2, incluindo a insensibilidade a maiúsculas.
- Definir o `TRECHO ESPERADO` concreto para `<?php` ausente e para `declare(` encontrado.

## Proximo passo

- Revisar estes achados e ajustar o plano se fizer sentido; depois executar a alteração no agente de execução (fora deste repositório).
