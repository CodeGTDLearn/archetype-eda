**Sequência**: `06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md` → `07-atributos-e-tipos-do-contrato/01-extrair-atributos.md` → `07-atributos-e-tipos-do-contrato/02-normalizar-atributos.md`
**Entradas**: `entidade_resolvida`; `contrato_validado`; `chaves_classificadas`
**Entrega**: `atributos_extraidos`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Extrair os atributos de negócio da entidade

## 1. Extração dos atributos

A fonte dos atributos, nesta ordem:

1. `attributes`, quando presente.
2. `fields`, quando `attributes` não existir.
3. Campos de negócio do topo, quando não houver coleção explícita.

### 1.1 Formas aceitas de `attributes`

Objeto (mapa nome → valor):

```json
{
  "attributes": {
    "nome": "Maria Silva",
    "ativo": true
  }
}
```

Lista de objetos:

```json
{
  "attributes": [
    {"name": "nome", "value": "Maria Silva"},
    {"name": "ativo", "value": true}
  ]
}
```

Na lista, o nome pode vir de `name`, `attribute` ou `field`; o valor pode vir de `value` ou `default`.

Lista de strings:

```json
{
  "attributes": ["nome", "ativo"]
}
```

### 1.2 Campos de negócio

Quando não houver `attributes` nem `fields`, use os campos de negócio classificados por `04/01` §2.

### 1.3 Exceção do `id` — campo técnico de identidade

O atributo `id` do contrato **não vira atributo comum**. Ele é estrutural:

- o archetype já gera, de forma incondicional, o campo técnico de identidade `<entidade>Id`, sempre `Long`;
- quando o contrato traz `id`, ele corresponde a esse campo técnico;
- o template descarta qualquer atributo cujo nome seja `id` (em qualquer caixa) ou `<entidade>Id`;
- por isso, `id` **não** entra em `custom_entity_attributes_list`: ele não é um campo comum, e o tipo não é estimado pelo valor.

Consequências no relatório:

- não liste `id` como atributo derivado;
- registre o mapeamento na proveniência, na nota do atributo, como `id` → `<entidade>Id` (campo técnico), e não como atributo comum; essa nota é exibida dentro do bloco `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` quando o switch estiver ligado;
- a ausência de `id` no contrato não é erro: o campo técnico continua existindo na entidade.

Essa regra é a mesma da descrição da flag `custom_entity_attributes_list` no catálogo. O `id` é estrutural e o template o descarta.
