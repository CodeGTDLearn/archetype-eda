# spec-flag-options Specification

## Purpose

Define o contrato de entrada do prompt de homologação: quais flags opcionais o spec publica, em que forma, com qual default e em qual ordem de dependência, para que o operador escolha recursos sem conhecer o catálogo.

## Requirements

### Requirement: O tópico publica somente flags que o corpo do prompt não determina

O tópico de opções SHALL listar exatamente 18 flags: 13 recursos ou escolhas, 4 campos de texto e `api_port`. O tópico MUST NOT listar flags resolvidas pelo corpo do prompt nem as duas flags reservadas sem efeito.

#### Scenario: Flags determinísticas ficam fora do tópico

- **WHEN** o spec é montado a partir do modelo do prompt
- **THEN** `moduleType`, `entity_name`, `entity_package_name`, `enable_custom_entity_attributes`, `custom_entity_attributes_list`, `custom_entity_attribute_imports`, `contract_enum_definitions`, `contract_nested_type_definitions` e `entity_contract_file_path` não aparecem no tópico

#### Scenario: Flags reservadas ficam fora do tópico

- **WHEN** o catálogo é comparado com o tópico
- **THEN** `llm_prompt_language` e `project_i18n_language` não aparecem, porque não alteram o módulo gerado

### Requirement: Cada linha declara o default do catálogo

Toda linha do tópico SHALL declarar o `defaultValue` do catálogo entre parênteses, com o texto `Default:`. O default declarado MUST ser igual ao valor do catálogo.

#### Scenario: Default publicado coincide com o catálogo

- **WHEN** uma linha do tópico é comparada com o fragmento de property correspondente
- **THEN** o valor anotado em `Default:` é idêntico ao `defaultValue` do catálogo

### Requirement: Marcação única representa desvio do default

Uma linha de recurso booleano SHALL usar `[ ]` e `[X]`. `[X]` MUST significar o valor oposto ao default; `[ ]` MUST significar ausência de escolha e aplicação do default.

#### Scenario: Nada marcado aplica o catálogo

- **WHEN** nenhuma linha do tópico está marcada
- **THEN** nenhuma opção é enviada ao procedimento e todas as flags ficam com o default do catálogo

#### Scenario: Um X liga o recurso

- **WHEN** a linha `[ ] Habilitar Externalização de Properties (Default: False)` é marcada com `X`
- **THEN** a opção resolve `enable_binding_external_properties=true`

### Requirement: Campos de texto usam campo puro com default anotado

Um campo de texto SHALL ser uma linha de preenchimento com o default anotado e sem checkbox. Vazio MUST equivaler ao default; preenchido MUST valer o texto informado, sem normalização.

#### Scenario: Campo vazio mantém o default

- **WHEN** a linha `Porta da API: ______ (Default: 8080)` fica vazia
- **THEN** `api_port` recebe `8080`

#### Scenario: Campo preenchido vale o texto

- **WHEN** a linha `Porta da API: ______ (Default: 8080)` recebe `9090`
- **THEN** a opção resolve `api_port=9090`

### Requirement: A ordem do tópico respeita a dependência

O tópico SHALL apresentar cada pai antes dos filhos. Filhos MUST aparecer indentados sob o pai, e `git_repo_url` e `git_repo_branch` MUST aparecer sob `enable_git_support`.

#### Scenario: Testes de binding aparecem depois dos dois pais

- **WHEN** o tópico é lido de cima para baixo
- **THEN** `enable_binding_external_properties_tests` aparece depois de `enable_folder_src_test_java` e de `enable_binding_external_properties`

#### Scenario: Campos de Git ficam sob o recurso de Git

- **WHEN** o tópico é lido
- **THEN** `git_repo_url` e `git_repo_branch` estão indentados sob `enable_git_support`

### Requirement: Escolha multi-valor ocupa uma linha por alternativa

Uma flag com mais de dois valores SHALL declarar uma linha por alternativa não default. As alternativas MUST ser mutuamente exclusivas e MUST deixar o valor default implícito.

#### Scenario: Mutabilidade tem duas linhas

- **WHEN** o tópico apresenta `binding_external_properties_mutability`
- **THEN** existem as linhas `Somente imutável` e `Somente mutável`, ambas desmarcadas por padrão, e `none` não aparece como linha

### Requirement: O tópico ocupa o item 6 e desloca os seguintes

O prompt de homologação SHALL manter os itens 0 a 5 e SHALL inserir o tópico como item 6. A pasta de destino MUST passar a item 7 e as instruções de execução a item 8.

#### Scenario: Destino continua depois do contrato

- **WHEN** o prompt renumerado é lido
- **THEN** o item 7 é `PASTA DE DESTINO` e o item 8 é `INSTRUÇÕES DE EXECUÇÃO`, mantendo o contrato antes do destino
