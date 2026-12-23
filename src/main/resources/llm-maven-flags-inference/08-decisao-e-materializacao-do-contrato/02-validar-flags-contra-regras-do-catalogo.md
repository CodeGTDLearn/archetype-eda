**Sequência**: `08-decisao-e-materializacao-do-contrato/01-selecionar-valor-final-por-precedencia.md` → `08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md` → `08-decisao-e-materializacao-do-contrato/03-materializar-contrato.md`
**Entradas**: `flags_selecionadas`; `catalogo`
**Entrega**: `flags_validadas`
**Paradas**: `STOP-IN-02`, `STOP-DER-02`, `STOP-OPT-01`
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Validar os valores selecionados das flags contra as regras do catálogo

## 1. Validação

Toda flag precisa satisfazer a `validationRegex` do catálogo.

- `FR-006` é o requisito que cria o dicionário de 20 termos técnicos, disponível em `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).

- Valor válido → mantém valor e fonte.
- Valor inválido → usa o `defaultValue` do catálogo, com nota e aviso exibidos no bloco `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` quando o switch estiver ligado.
- A nota registra a rejeição: `valor '...' rejeitado pela regex; default aplicado (FR-006)`.
- Com o bloco de proveniência ligado, o erro é barulhento; nunca há fallback silencioso dentro do bloco. Com o switch desligado, a validação e o default continuam, sem exibir a nota.
- Exceção: a lista de atributos derivada inválida não usa o default; pare com STOP-DER-02 (ver `07/03` §1).
- Exceção: valor vindo de opção do spec (`SPEC_OPTION` ou `SPEC_OPTION_DERIVED`) não usa o default; pare com STOP-OPT-01 (ver `02/06` §6).

### 1.1 Flags críticas

| Flag | Default | Regex |
|---|---|---|
| `entity_name` | `MyEntity` | `^[A-Z][a-zA-Z0-9_]+$` |
| `entity_package_name` | `myentity` | `^[a-z][a-z0-9_.]+$` |
| `custom_entity_attributes_list` | `String:name` | `^(false\|Tipo:nome(,Tipo:nome)*)$` |
| `custom_entity_attribute_imports` | `none` | FQNs separados por vírgula |
| `contract_enum_definitions` | `none` | `Tipo:CONST\|CONST` separados por `;` |
| `contract_nested_type_definitions` | `none` | `Tipo\|Campo:Tipo` separados por `;` |
| `entity_contract_file_path` | `none` (catálogo; não usado aqui) | `none` ou caminho `.json` |
| `enable_custom_entity_attributes` | `false` | `true` ou `false` |
| `enable_folder_src_test_java` | `false` | `true` ou `false` |
| `moduleType` | `domain-root` | `domain-root`, `domain-child`, `maven-root`, `maven-child`, `microservice-root`, `microservice-child`; reservados recusados |

O catálogo é a autoridade final. As regex acima são um resumo; em caso de divergência, vale o catálogo do JAR.

## 2. Regras de coerência

- `custom_entity_attributes_list` só tem efeito com `enable_custom_entity_attributes=true`.
- `enable_custom_entity_attributes=true` é obrigatório quando há atributos.
- `custom_entity_attribute_imports`, `contract_enum_definitions` e `contract_nested_type_definitions` são derivados apenas quando há atributos.
- `entity_contract_file_path` só produz cópia com `enable_folder_src_test_java=true`.
- `entity_contract_file_path` usa barras normais.
- `entity_contract_file_path` é sempre um caminho `.json`: sem contrato, pare com STOP-IN-02 pelo Gate B de `01/01` §2.
- `enable_binding_external_properties_tests` só tem efeito com `enable_folder_src_test_java=true` e ao menos um sub-módulo de binding ligado (arestas em `A5`, `13/05`).
- `binding_external_properties_mutability` só tem efeito com `enable_binding_external_properties=true` e ao menos um sub-módulo de binding ligado (arestas em `A5`, `13/05`).
- `enable_binding_external_properties_validation` só tem efeito com `enable_default_binding_external_properties=true` (arestas em `A5`, `13/05`).
- O fechamento transitivo já foi aplicado em `02/06`; aqui se confere a coerência, sem reabrir o grafo de `13/05`.
