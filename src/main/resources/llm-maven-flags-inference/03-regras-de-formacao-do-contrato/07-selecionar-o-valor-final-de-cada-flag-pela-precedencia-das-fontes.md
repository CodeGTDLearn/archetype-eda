**Sequência**: `03-regras-de-formacao-do-contrato/06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md` → `03-regras-de-formacao-do-contrato/07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md` → `03-regras-de-formacao-do-contrato/08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md`
**Entradas**: `flags_serializadas`; `chaves_classificadas`; `entidade_resolvida`
**Entrega**: `flags_selecionadas`
**Paradas**: `STOP-DER-03`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Selecionar o valor final de cada flag pela precedência das fontes

## 1. Precedência

Da maior para a menor:

1. `CONTRACT` — valor literal do contrato.
2. `CONTRACT_DERIVED` — valor derivado do contrato pelo processo.
3. Semântica da entidade — nome, pacote e atributos derivados.
4. `INFERENCE` — valor proposto a partir do use-case.
5. `DEFAULT` — default do catálogo.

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
- Uma flag que **não** está na allowlist nunca recebe valor inferido. Se o contrato trouxer a chave dela literalmente, a fonte é `CONTRACT` — o valor literal do contrato, não uma inferência.
- Nenhuma flag fora da allowlist pode ser preenchida a partir do use-case. Se a chave existir no contrato, trate-a como literal do contrato (`CONTRACT`). O valor do contrato vence.
- Proposta descartada entra na seção de descartadas do relatório.

## 4. Conflito

Se duas fontes de mesma prioridade divergirem e não houver regra que decida:

1. pare com STOP-DER-03;
2. mostre as duas fontes;
3. mostre as flags afetadas;
4. peça decisão.

Nunca adivinhe.

## 5. Tipo de modulo na precedencia

- `moduleType` explicito no contrato -> `CONTRACT`.
- `moduleType` inferido pelo contexto do destino (FR-015) -> `INFERENCE`.
- Sem valor explicito nem contexto de pai -> `DEFAULT` (`domain-root`).

`entity_name` e `moduleType` sao as flags elegiveis por allowlist de inferencia.
