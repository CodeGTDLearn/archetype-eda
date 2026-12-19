# Tasks

## 1. Validação, busca e âncora (ETAPA 2, ETAPA 3 e MANOBRA 01)

- [ ] 1.1 No comando externo `C:\Users\edufi\.config\opencode\commands\personal-wp-atualizar-post_meta.md`, ajustar o bullet da ETAPA 2 para exigir linha que inicia com `add_filter` (sem diferenciar maiúsculas) contendo `save_style_css` e inserir o bloco de mapeamento de `MANOBRA`/`TRECHO ESPERADO` dos abortos de validação; verificar por releitura que o texto novo cobre falta de `<?php`, `declare(`, cada função e a âncora.
- [ ] 1.2 Substituir os bullets da ETAPA 3 pelas regras de delimitação de função (ignorando chaves em strings, heredoc/nowdoc e comentários `//`, `#`, `/* */`), busca de trecho dentro do corpo, busca da âncora no arquivo inteiro linha a linha, normalização, zero ocorrências e duas ou mais ocorrências; verificar por releitura que nenhuma regra antiga permaneceu e que `Número de linha nunca é referência` foi mantido.
- [ ] 1.3 Acrescentar na MANOBRA 01 o aborto explícito para âncora inexistente (`Não encontrado`) ou múltipla (`Ambíguo`), com a mesma frase de âncora usada na ETAPA 2 e na ETAPA 3; verificar por releitura que a frase é idêntica nos três pontos.

## 2. Idempotência 02–04 e ABORTOS

- [ ] 2.1 Substituir as duas regras atuais de idempotência 02–04 pela tabela de seis estados do design (aplica, ignora, aborta `Ambíguo`, aborta `Não encontrado`); verificar por releitura que existem os seis cenários e que a regra antiga `Marcador já presente acima da linha` não existe mais.
- [ ] 2.2 Reescrever a seção ABORTOS com o texto-modelo fixo `ABORTO · <MOTIVO>` de seis campos (`MANOBRA`, `FUNÇÃO`, `TRECHO ESPERADO`, `O QUE FOI ENCONTRADO`, `MOTIVO`, `O QUE FAZER`), a regra de preenchimento de `MANOBRA`/`FUNÇÃO` por etapa e a lista de sugestões por motivo com os seis motivos do design; verificar por releitura que `Nunca invente trecho parecido. Nunca aplique o mais próximo.` foi preservado.
- [ ] 2.3 Fixar as decisões residuais da exploração: mapeamento de `MOTIVO` na ETAPA 2 (`Item obrigatório ausente`, exceto `declare( encontrado`), `TRECHO ESPERADO` concreto para `<?php` ausente (`linha inicial \`<?php\``), `declare(` encontrado (`ausência de \`declare(\` no arquivo`) e âncora; verificar por busca no arquivo que as frases aparecem onde são referenciadas.

## 3. Verificação final

- [ ] 3.1 Reler o comando inteiro e conferir os 7 critérios de aceite do plano por cenário (MANOBRA na ETAPA 2, âncora idêntica, zero/ambíguo, formato fixo de aborto, chaves em strings/comentários, seis estados de idempotência, nenhuma alteração fora de ETAPA 2/3, MANOBRA 01, idempotência 02–04 e ABORTOS); verificar também que frontmatter, ETAPA 0, ETAPA 1, blocos PHP das manobras, ETAPA 6 e PROIBIDO ficaram intactos.
- [ ] 3.2 Rodar `openspec validate "destaque-em-avisos-personal-wp-post" --strict` no `PROJECT_ROOT` e verificar que os artefatos de planejamento passam sem erros.

## Workflow follow-up

- Aplicar a mudança no arquivo externo usando o agente de execução; os artefatos desta mudança só descrevem o plano.
- Arquivar a mudança depois que a implementação e a revisão forem concluídas.
