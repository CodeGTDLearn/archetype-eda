**Sequência**: `07-atributos-e-tipos-do-contrato/02-normalizar-atributos.md` → `07-atributos-e-tipos-do-contrato/03-serializar-atributos.md` → `07-atributos-e-tipos-do-contrato/04-resolver-tipos.md`
**Entradas**: `atributos_normalizados`; `catalogo`
**Entrega**: `atributos_derivados`
**Paradas**: `STOP-DER-02`
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Serializar a lista de atributos e definir a flag de ativação

## 1. Lista de atributos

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

Valide a lista final contra a regex do catálogo. Se violar, pare com STOP-DER-02. Não use o `defaultValue` `String:name` como fallback. Mantenha os avisos de nome e tipo já definidos nas seções anteriores. Registre a rejeição na proveniência (exibida no bloco `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` quando o switch estiver ligado) e não emita a command line.

## 2. Flag de ativação

- `true` sempre que houver atributos derivados.
- `false` quando não houver atributos.

O template da entidade só renderiza os campos no ramo `true`.

## 3. Contrato sem atributos

Se o contrato não tiver `attributes`, `fields` nem campos de negócio:

- não invente atributos;
- mantenha `enable_custom_entity_attributes=false`;
- mantenha `custom_entity_attributes_list` no default do catálogo;
- registre a ausência no relatório.

Se o contrato trouxer **apenas** o atributo `id`, ele não é um atributo comum (ver `07/01` §1.3). O contrato não tem atributos comuns, e o campo técnico `<entidade>Id` é gerado pelo archetype de qualquer forma. Mantenha `enable_custom_entity_attributes=false`.
