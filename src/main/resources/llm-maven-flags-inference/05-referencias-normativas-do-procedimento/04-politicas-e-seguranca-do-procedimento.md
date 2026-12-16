# A4 — Políticas de fontes da verdade, proibições, determinismo e segurança

**Referência normativa**: A4
**Assunto**: `politicas`
**Consumidores**: todos os 17 prompts executáveis (inventário em `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`)

## Fontes da verdade

Use, nesta ordem:

1. o catálogo de flags dentro do JAR;
2. os arquivos de `llm-maven-flags-inference/`;
3. os templates e o pós-processador dentro do JAR;
4. o spec, apenas para as entradas personalizáveis.

Não use o `README.md` como fonte de runtime.

Não use código de motor, CLI ou script externo para redescobrir semântica de flags. As regras estão em `llm-maven-flags-inference/03-regras-de-formacao-do-contrato/`.

## Proibições

- Não escrever o módulo à mão.
- Não editar código gerado, inclusive o `package`.
- Não inventar flags, defaults ou regex.
- Não gerar se faltar um arquivo obrigatório.
- Não expor segredos do contrato.
- Não usar o README, nem qualquer motor, CLI ou script externo, como substitutos deste procedimento.
- Não começar a inferência sem use-case e contrato, nesta ordem.
- Se faltar uma regra, pare com STOP-RULE-01; diga qual regra falta; mostre o trecho do contrato que a exigiu; não improvise.

## Determinismo

A mesma entrada produz as mesmas flags. Não use aleatoriedade, relógio, estado oculto ou preferência pessoal para escolher valores. Se duas fontes de mesma prioridade divergirem, pare com STOP-DER-03.

## Segurança

- O contrato é persistido e versionado.
- Não coloque credenciais no contrato.
- Se houver chaves com aparência de segredo, avise antes de gravar.
- Nunca imprima o conteúdo integral do contrato no relatório.
