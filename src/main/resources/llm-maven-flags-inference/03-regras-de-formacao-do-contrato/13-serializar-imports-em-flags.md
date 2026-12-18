**Sequência**: `03-regras-de-formacao-do-contrato/12-serializar-enums-em-flags.md` → `03-regras-de-formacao-do-contrato/13-serializar-imports-em-flags.md` → `03-regras-de-formacao-do-contrato/14-selecionar-valor-final-por-precedencia.md`
**Entradas**: `imports_resolvidos`
**Entrega**: `flags_serializadas`
**Paradas**: Nenhuma
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Serializar os imports em flag

## 1. `custom_entity_attribute_imports`

Formato:

```text
fqn1,fqn2,fqn3
```

A semântica dos imports e FQNs está em `03/09`. A validação está em `03/15`.

## 2. Ordem de serialização dos imports

- Imports: ordem de aparição nos atributos.
- Mesmo contrato → mesmas flags, byte a byte.
