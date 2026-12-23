# A5 - Grafo de dependências das flags

**Referência normativa**: A5
**Assunto**: `dependencias`
**Consumidores**: `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`; `08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md`

## Uso

Este documento é a única fonte das arestas pai/filho entre flags. Nenhum prompt repete a
lista: quem precisa de uma aresta consome `A5`. Aresta que não aparece aqui não existe.

## 1. Arestas

| Pai | Filho | Condição |
|---|---|---|
| `enable_folder_src_test_java` | `enable_binding_external_properties_tests` | exige ao menos um sub-módulo de binding ligado |
| `enable_binding_external_properties` | `enable_default_binding_external_properties` | — |
| `enable_default_binding_external_properties` | `enable_binding_external_properties_validation` | — |
| `enable_binding_external_properties` | `enable_list_binding_external_properties` | — |
| `enable_binding_external_properties` | `enable_map_binding_external_properties` | — |
| `enable_binding_external_properties` | `binding_external_properties_mutability` | exige ao menos um sub-módulo de binding ligado |
| `enable_git_support` | `git_repo_url` | — |
| `enable_git_support` | `git_repo_branch` | — |

## 2. Condições de conjunto

- Sub-módulo de binding: `enable_default_binding_external_properties`,
  `enable_list_binding_external_properties` ou `enable_map_binding_external_properties`.
- `enable_binding_external_properties_tests` tem dois pais: a pasta de testes e a cadeia de
  binding. Sem os dois, a flag não tem efeito.
- `binding_external_properties_mutability` age sobre as variantes dos sub-módulos ligados.

## 3. Regras de fechamento

- Marcar um filho liga o pai, transitivamente, até o topo da cadeia.
- Ligar um pai nunca liga um filho: a direção é sempre filho → pai.
- A flag ligada por consequência recebe a fonte `SPEC_OPTION_DERIVED`; a marcada no spec
  recebe `SPEC_OPTION`.
- O fechamento aplica o valor do catálogo ao pai: `true` para as flags booleanas da cadeia
  e o default do catálogo para as demais.

## 4. Fronteira

Ficam fora do grafo, porque o corpo do prompt ou o contrato já os determina:

- `moduleType`, `entity_name`, `entity_package_name`;
- `enable_custom_entity_attributes`, `custom_entity_attributes_list`,
  `custom_entity_attribute_imports`, `contract_enum_definitions`,
  `contract_nested_type_definitions`, `entity_contract_file_path`.

`api_port` é opção do spec, mas não tem aresta: não depende de nenhuma flag e nenhuma flag
depende dela.

## 5. Visibilidade das perguntas condicionais (Tipo 2)

- No prompt curto (Tipo 2), a pergunta de uma flag filha só é exibida quando todas as suas
  dependências de pai e de condição de conjunto estão satisfeitas pela resposta da flag pai.
- Flag pai desligada (`false`, inclusive o default) ou condição de conjunto não atendida
  omite a pergunta filha; a opção omitida não é perguntada e assume o valor padrão no segundo
  fragmento velado.
- `enable_git_support` desligado omite `git_repo_url` e `git_repo_branch`.
- `enable_binding_external_properties` desligado omite `enable_default_binding_external_properties`,
  `enable_binding_external_properties_validation`, `enable_list_binding_external_properties`,
  `enable_map_binding_external_properties` e `binding_external_properties_mutability`.
- `enable_default_binding_external_properties` desligado omite
  `enable_binding_external_properties_validation`.
- Sem ao menos um sub-módulo de binding ligado, omite `binding_external_properties_mutability`
  e `enable_binding_external_properties_tests`; sem `enable_folder_src_test_java` ligado,
  omite `enable_binding_external_properties_tests`.
