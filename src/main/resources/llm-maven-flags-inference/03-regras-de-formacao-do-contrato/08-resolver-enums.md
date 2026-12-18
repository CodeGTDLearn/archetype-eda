**Sequência**: `03-regras-de-formacao-do-contrato/07-resolver-tipos.md` → `03-regras-de-formacao-do-contrato/08-resolver-enums.md` → `03-regras-de-formacao-do-contrato/09-resolver-imports.md`
**Entradas**: `tipos_resolvidos`
**Entrega**: `enums_resolvidos`
**Paradas**: Nenhuma
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Resolver os enums dos atributos

## 1. Sinais de enum

Um enum existe quando:

- um tipo do projeto tem valor textual (o valor observado);
- um tipo do projeto tem `enumValues` ou `values` explícitos;
- um campo sem tipo declarado tem um array não vazio de strings MAIÚSCULAS.

Um array vazio, misto, com minúsculas ou com não-strings não é enum. Ele cai em `String` com aviso.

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

Um arquivo de enum já existente não é sobrescrito; a geração é pulada com aviso.
