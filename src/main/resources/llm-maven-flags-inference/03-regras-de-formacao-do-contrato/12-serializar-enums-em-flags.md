**Sequência**: `03-regras-de-formacao-do-contrato/11-serializar-tipos-em-flags.md` → `03-regras-de-formacao-do-contrato/12-serializar-enums-em-flags.md` → `03-regras-de-formacao-do-contrato/13-serializar-imports-em-flags.md`
**Entradas**: `enums_resolvidos`
**Entrega**: `enum_definitions`
**Paradas**: Nenhuma
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Serializar as definições de enums em flag

## 1. `contract_enum_definitions`

Formato:

```text
Type:CONSTANT|CONSTANT;Type:CONSTANT
```

Exemplo:

```text
Status:ABERTO|PAGO|CANCELADO;Canal:WEB|APP
```

Regras de serialização:

- `none` quando não houver enum.
- Constantes na ordem de derivação.
- Constantes duplicadas são removidas.

As regras de pacote e de arquivo existente estão em `03/08` §4. A validação está em `03/15`.

## 2. Ordem de serialização dos enums

- Enums: ordem de derivação.
- Mesmo contrato → mesmas flags, byte a byte.
