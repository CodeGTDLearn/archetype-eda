**Sequência**: `03-regras-de-formacao-do-contrato/07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md` → `03-regras-de-formacao-do-contrato/08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md` → `03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md`
**Entradas**: `flags_selecionadas`; `catalogo`
**Entrega**: `flags_validadas`
**Paradas**: `STOP-DER-02`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Validar os valores selecionados das flags contra as regras do catálogo

## 1. Validação

Toda flag precisa satisfazer a `validationRegex` do catálogo.

- `FR-006` é o requisito que cria o dicionário de 20 termos técnicos, disponível em `A1` (`05-referencias-normativas-do-procedimento/01-definir-o-vocabulario-controlado-das-mensagens-de-parada.md`).

- Valor válido → mantém valor e fonte.
- Valor inválido → usa o `defaultValue` do catálogo, com nota e aviso.
- A nota registra a rejeição: `valor '...' rejeitado pela regex; default aplicado (FR-006)`.
- O erro é barulhento; nunca há fallback silencioso.
- Exceção: a lista de atributos derivada inválida não usa o default; pare com STOP-DER-02 (ver `03/03` §3).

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
- `entity_contract_file_path` é sempre um caminho `.json`: sem contrato, pare com STOP-IN-02 pelo Gate B de `01/00` §0.
