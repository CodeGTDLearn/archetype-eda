**Sequência**: `07-atributos-e-tipos-do-contrato/10-serializar-imports-em-flags.md` → `08-decisao-e-materializacao-do-contrato/01-selecionar-valor-final-por-precedencia.md` → `08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md`
**Entradas**: `flags_serializadas`; `chaves_classificadas`; `nome_da_entidade`; `pacote_da_entidade`
**Entrega**: `flags_selecionadas`
**Paradas**: `STOP-DER-03`
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Selecionar o valor final de cada flag pela precedência das fontes

## 1. Precedência

Da maior para a menor:

1. `CONTRACT` - valor literal do contrato.
2. `CONTRACT_DERIVED` - valor derivado do contrato pelo processo.
3. Semântica da entidade - nome, pacote e atributos derivados.
4. `INFERENCE` - valor proposto a partir do use-case.
5. `DEFAULT` - default do catálogo.

A semântica da entidade pode carregar fontes diferentes:

| Flag | Fonte |
|---|---|
| `entity_name` explícito no contrato | `CONTRACT` |
| `entity_name` inferido do use-case | `INFERENCE` |
| `entity_package_name` derivado | `CONTRACT_DERIVED` |
| `custom_entity_attributes_list` derivado | `CONTRACT_DERIVED` |
| `enable_custom_entity_attributes` forçado | `CONTRACT_DERIVED` |

## 2. Regra do valor explícito

- Um valor explícito no contrato vence qualquer derivação e qualquer inferência.
- Isso vale para `custom_entity_attribute_imports`, `contract_enum_definitions` e `contract_nested_type_definitions`.
- Quando o valor explícito existe, não sobrescreva.

## 3. Inferência

- A inferência só pode propor valores para flags elegíveis.
- `entity_name` é a única flag elegível por allowlist.
- Uma flag que **não** está na allowlist nunca recebe valor inferido. Se o contrato trouxer a chave dela literalmente, a fonte é `CONTRACT` - o valor literal do contrato, não uma inferência.
- Nenhuma flag fora da allowlist pode ser preenchida a partir do use-case. Se a chave existir no contrato, trate-a como literal do contrato (`CONTRACT`). O valor do contrato vence.
- Proposta descartada entra na seção de descartadas do relatório.

## 4. Conflito

Se duas fontes de mesma prioridade divergirem e não houver regra que decida:

1. pare com STOP-DER-03;
2. mostre as duas fontes;
3. mostre as flags afetadas;
4. peça decisão.

Nunca adivinhe.

## 5. Tipo de módulo na precedência

- `moduleType` explícito no contrato → `CONTRACT`.
- `moduleType` inferido pelo contexto do destino → `INFERENCE`.
- Sem valor explícito nem contexto de pai → `DEFAULT` (`domain-root`).

`entity_name` e `moduleType` são as flags elegíveis por allowlist de inferência.

## 6. Opções do spec

As opções do tópico do spec chegam em `opcoes_de_flags` de `02/06` e usam duas fontes:

| Fonte | Significado |
|---|---|
| `SPEC_OPTION` | linha marcada ou campo preenchido no tópico |
| `SPEC_OPTION_DERIVED` | flag ligada pelo fechamento transitivo de `A5` (`13/05`) |

- O conjunto das opções é disjunto da allowlist de inferência: nenhuma flag do tópico recebe `INFERENCE`.
- Para essas flags, a ordem efetiva é `CONTRACT` > `SPEC_OPTION` / `SPEC_OPTION_DERIVED` > `DEFAULT`.
- Se o contrato expressar a chave, o valor do contrato vence e a opção é descartada em `10/02`.
- O fechamento já foi aplicado em `02/06`; aqui não se reabre o grafo.
- Sem contrato e sem opção, entra o default do catálogo com fonte `DEFAULT`.
