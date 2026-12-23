**Sequência**: `07-atributos-e-tipos-do-contrato/04-resolver-tipos.md` → `07-atributos-e-tipos-do-contrato/05-resolver-enums.md` → `07-atributos-e-tipos-do-contrato/06-resolver-imports.md`
**Entradas**: `tipos_resolvidos`
**Entrega**: `enums_resolvidos`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Resolver os enums dos atributos

## 1. Sinais de enum

Um enum existe quando:

- um tipo do projeto tem valor textual (o valor observado);
- um tipo do projeto tem `enumValues` ou `values` explícitos;
- um campo sem tipo declarado tem um array não vazio de strings MAIÚSCULAS.

Um array vazio, misto, com minúsculas ou com não-strings não é enum. Ele cai em `String`; o aviso é exibido no bloco `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` quando o switch estiver ligado.

## 2. Nome do enum

- Array de MAIÚSCULAS sem tipo declarado: o nome vem da chave do campo em PascalCase.
  - `status` → `Status`.
- Tipo do projeto declarado: o nome é o nome simples do tipo.
  - `StatusPedido` → `StatusPedido`.

## 3. Constantes

As constantes vêm de:

1. `enumValues`, quando presente;
2. `values`, quando `enumValues` não existir;
3. o próprio valor observado.

Cada constante é normalizada para um identificador Java válido:

- maiúsculas;
- caracteres não alfanuméricos viram `_`;
- o resultado deve satisfazer `^[A-Z][A-Z0-9_]*$`.

## 4. Pacote do enum

Regras de pacote:

- `Type` sem pacote → pacote da entidade.
- `Type` com pacote → pacote próprio.
- Enum de campo aninhado → marcador `nested.Type`, gerado em `<entity_package>.nested`.

Um arquivo de enum já existente não é sobrescrito; a geração é pulada e o aviso é exibido no bloco `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` quando o switch estiver ligado.
