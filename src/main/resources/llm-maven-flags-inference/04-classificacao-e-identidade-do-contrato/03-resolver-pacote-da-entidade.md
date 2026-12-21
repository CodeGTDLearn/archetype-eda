**Sequência**: `04-classificacao-e-identidade-do-contrato/02-resolver-nome-da-entidade.md` → `04-classificacao-e-identidade-do-contrato/03-resolver-pacote-da-entidade.md` → `05-gerenciamento-de-modulos/01-resolver-tipo-de-modulo.md`
**Entradas**: `nome_da_entidade`; `spec_validada`
**Entrega**: `pacote_da_entidade`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Resolver o pacote da entidade a partir do contrato e do package base

## 1. Pacote da entidade

1. Se o contrato declarar `entity_package_name`, use o valor explícito.
2. Caso contrário, derive de `entity_name` em minúsculas.
3. O valor final deve satisfazer `^[a-z][a-z0-9_.]+$`.
4. Nunca use `myentity` silenciosamente.

Exemplos:

| Entidade | `entity_package_name` |
|---|---|
| `Cliente` | `cliente` |
| `PedidoItem` | `pedidoitem` |

O package base já foi resolvido em `02/05`. Não derive novamente.

O valor explícito de `entity_package_name` no contrato vence a derivação de `entity_name`.

O pacote completo da entidade é:

```text
<package base resolvido>.<entity_package_name>
```

## 2. Propriedade obrigatória

### 2.1 `entity_package_name`

- Minúsculas.
- Derivado de `entity_name`, salvo valor explícito no contrato.
- Deve satisfazer a regex do catálogo.
- Não use `myentity` silenciosamente.
- Passe explicitamente, inclusive ao operar o archetype direto.
