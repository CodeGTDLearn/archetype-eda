**Sequência**: `02-procedimento-do-agente/04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md` → `03-regras-de-formacao-do-contrato/03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md` → `03-regras-de-formacao-do-contrato/04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md`
**Entradas**: `entidade_resolvida`; `contrato_validado`; `chaves_classificadas`
**Entrega**: `atributos_derivados`
**Paradas**: `STOP-DER-02`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Extrair, normalizar e serializar os atributos de negócio da entidade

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

Quando não houver `attributes` nem `fields`, use os campos de negócio classificados por `03/01` §2.

### 1.3 Exceção do `id` — campo técnico de identidade

O atributo `id` do contrato **não vira atributo comum**. Ele é estrutural:

- o archetype já gera, de forma incondicional, o campo técnico de identidade `<entidade>Id`, sempre `Long`;
- quando o contrato traz `id`, ele corresponde a esse campo técnico;
- o template descarta qualquer atributo cujo nome seja `id` (em qualquer caixa) ou `<entidade>Id`;
- por isso, `id` **não** entra em `custom_entity_attributes_list`: ele não é um campo comum, e o tipo não é estimado pelo valor.

Consequências no relatório:

- não liste `id` como atributo derivado;
- registre o mapeamento na proveniência, na nota do atributo, como `id` → `<entidade>Id` (campo técnico), e não como atributo comum;
- a ausência de `id` no contrato não é erro: o campo técnico continua existindo na entidade.

Essa regra é a mesma da descrição da flag `custom_entity_attributes_list` no catálogo. O `id` é estrutural e o template o descarta.

## 2. Nome do atributo

- O nome deve satisfazer `^[a-z][a-zA-Z0-9_]*$`.
- Normalize acentos e caracteres inválidos.
- Um nome inválido é descartado com aviso.
- Nomes duplicados são descartados com aviso.
- O nome `id`, em qualquer caixa, é reservado: ver §1.3. Ele não vira atributo.

## 3. Lista de atributos

Monte a lista estritamente como:

```text
Type:name,Type:name
```

Regras:

- Sem espaços.
- Na ordem do contrato.
- Cada tipo deve satisfazer `^[A-Z][a-zA-Z0-9_]*$`.
- Cada nome deve satisfazer `^[a-z][a-zA-Z0-9_]*$`.

Exemplo:

```text
Integer:codigo,String:nome,Boolean:ativo
```

Valide a lista final contra a regex do catálogo. Se violar, pare com STOP-DER-02. Não use o `defaultValue` `String:name` como fallback. Mantenha os avisos de nome e tipo já definidos nas seções anteriores. Registre a rejeição na proveniência e não emita a command line.

## 4. Flag de ativação

- `true` sempre que houver atributos derivados.
- `false` quando não houver atributos.

O template da entidade só renderiza os campos no ramo `true`.

## 5. Contrato sem atributos

Se o contrato não tiver `attributes`, `fields` nem campos de negócio:

- não invente atributos;
- mantenha `enable_custom_entity_attributes=false`;
- mantenha `custom_entity_attributes_list` no default do catálogo;
- registre a ausência no relatório.

Se o contrato trouxer **apenas** o atributo `id`, ele não é um atributo comum (ver §1.3). O contrato não tem atributos comuns, e o campo técnico `<entidade>Id` é gerado pelo archetype de qualquer forma. Mantenha `enable_custom_entity_attributes=false`.
