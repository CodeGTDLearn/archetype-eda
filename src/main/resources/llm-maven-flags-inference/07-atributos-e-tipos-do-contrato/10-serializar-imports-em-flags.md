**Sequência**: `07-atributos-e-tipos-do-contrato/09-serializar-enums-em-flags.md` → `07-atributos-e-tipos-do-contrato/10-serializar-imports-em-flags.md` → `08-decisao-e-materializacao-do-contrato/01-selecionar-valor-final-por-precedencia.md`
**Entradas**: `imports_resolvidos`
**Entrega**: `flags_serializadas`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Serializar os imports em flag

## 1. `custom_entity_attribute_imports`

Formato:

```text
fqn1,fqn2,fqn3
```

A semântica dos imports e FQNs está em `07/06`. A validação está em `08/02`.

## 2. Ordem de serialização dos imports

- Imports: ordem de aparição nos atributos.
- Mesmo contrato → mesmas flags, byte a byte.
