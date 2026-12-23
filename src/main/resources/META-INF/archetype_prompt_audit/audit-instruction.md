# Instrução de auditoria dos selos e etapas

Esta instrução acompanha o prompt de entrada empacotado.

## Switch `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia`

- Leia o switch `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia` no prompt inicial.
- Valores que ligam: `true`, `on` ou `sim`, sem diferenciar maiúsculas de minúsculas.
- Valores que mantêm desligado: ausente, `false`, `off`, `nao`, vazio ou qualquer outro valor inválido.
- Padrão: desligado. Com o switch desligado, siga o fluxo atual sem auditoria.
- Com o switch ligado, siga as regras abaixo.

## Selo e registro do último ciclo

- Ao ler um prompt Markdown até o fim, exiba na resposta uma linha `SELO <seal>` com o selo da última linha do arquivo empacotado.
- Grave imediatamente uma linha `prompt|order=<order>|path=<path>|seal=<seal>|status=lido|condition=` no registro `~/.eda-archetype/prompt-audit/last-run.txt`.
- O registro é um arquivo único, UTF-8 sem BOM, uma linha por evento, com valores percent-encoded.
- A primeira linha `prompt` de um novo ciclo trunca o arquivo anterior; não há histórico de ciclos.
- A pasta do registro é artefato de trabalho fora do repositório; a concorrência entre ciclos fica fora do escopo e a última escrita vence.

## Política de cobertura

- Avalie a condição objetiva de cada item `condicional` ou `sob-demanda` declarada no manifesto.
- Para item acionado e lido, grave `status=lido` com o selo do manifesto (para JSON, use o selo do manifesto) e `condition=<condição>`.
- Para item não acionado, grave `prompt|order=<order>|path=<path>|seal=-|status=nao_aplicavel|condition=<condição>`.
- Para arquivo obrigatório ou item acionado sem selo, grave `prompt|order=<order>|path=<path>|seal=-|status=sem_selo|condition=<condição>`.
- Liste todos os 54 itens na tabela única, incluindo os itens `nao_aplicavel`.

## Falha de selo obrigatório e decisão do usuário

- Quando o verificador imprimir `DECISAO_NECESSARIA: falta selo obrigatorio ...`, mostre a falha ao usuário e pergunte se ele quer parar ou continuar.
- Grave no registro do último ciclo a linha `decision|choice=<parar|continuar>|missing=<caminho-ou-ordem>|note=<observação opcional>`; `choice` deve ser `parar` ou `continuar`.
- Se o usuário escolher continuar, mantenha o resultado `NAO BATE` e exiba a decisão na tabela única.
- Se o usuário escolher parar, encerre o ciclo.

## Três etapas: processamento e pós-processamento

- Com `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia` ligado, ao montar o comando Maven, acrescente `-Dshow_archetype_post_generate_log=true` (flag existente, sem criar flag nova no catálogo Maven).
- Após executar o comando Maven, grave no registro `processing|command=<comando Maven completo>|exit=<código de saída inteiro>`.
- Capture o log do pós-processamento emitido pelo pós-processador existente e grave `post|log=<texto do log do pós-processamento>` no registro.
- Exiba o processamento na tabela única com o comando sem os valores das flags (`-Dnome=***`) e o código de saída.
- Com o switch desligado, `show_archetype_post_generate_log` permanece no padrão `false` e o fluxo não muda.

## Verificador e tabela única

- Extraia do JAR o verificador e o manifesto de `META-INF/archetype_prompt_audit/` e execute `java PromptAuditVerifier.java --manifest <manifesto> --record <registro>`.
- Mostre a tabela única e o resultado ao final do ciclo.

## Limite da prova e uso em qualquer harness

- O limite da prova: prova que cada prompt foi aberto até o fim e percorrido; não prova que o modelo de linguagem pensou em cada regra.
- Não há histórico de ciclos; apenas o registro do último ciclo é mantido.
- O fluxo funciona em OpenCode, Spec Kit ou outro harness usando apenas instrução e script, sem depender de log de ferramenta do harness.
- Não altere prompts-fonte, mapa, JSON nem o catálogo Maven.
