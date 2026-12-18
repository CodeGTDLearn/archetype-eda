# flag-option-resolution Specification

## Purpose

Define como o procedimento lê as opções do spec, aplica o fechamento transitivo das dependências, resolve o desempate com o contrato, valida os valores e relata a origem de cada flag resolvida.

## Requirements

### Requirement: A leitura do tópico produz apenas as opções marcadas ou preenchidas

O procedimento SHALL converter em opção cada linha marcada com `X` e cada campo de texto preenchido. Linha desmarcada e campo vazio MUST NOT gerar opção.

#### Scenario: Tópico intocado não gera opção

- **WHEN** o item 6 do spec não tem nenhuma marcação e nenhum campo preenchido
- **THEN** o procedimento produz um conjunto de opções vazio e aplica os defaults do catálogo

#### Scenario: Campo preenchido gera uma opção

- **WHEN** o spec traz `Branch: release` no tópico de Git
- **THEN** o procedimento produz a opção `git_repo_branch=release`

### Requirement: O fechamento transitivo liga os pais necessários

Quando uma opção depende de outra flag, o procedimento SHALL ligar o pai com valor diferente do default, transitivamente, até o topo da cadeia. O procedimento MUST NOT descartar a opção marcada por falta do pai.

#### Scenario: Validação liga a cadeia inteira

- **WHEN** o spec marca somente a linha de validação de binding
- **THEN** o procedimento liga `enable_binding_external_properties`, `enable_default_binding_external_properties` e `enable_binding_external_properties_validation`

#### Scenario: Testes de binding exigem dois pais

- **WHEN** o spec marca somente os testes de binding
- **THEN** o procedimento liga a pasta de testes e o binding externalizado antes de aceitar a opção

### Requirement: A flag ligada por consequência tem origem própria

Toda flag ligada pelo fechamento SHALL ser reportada com origem `SPEC_OPTION_DERIVED`. A flag marcada diretamente MUST ser reportada com origem `SPEC_OPTION`.

#### Scenario: Relatório separa escolha de consequência

- **WHEN** o spec marca apenas a validação de binding
- **THEN** o relatório mostra `enable_binding_external_properties_validation` como `SPEC_OPTION` e os dois pais como `SPEC_OPTION_DERIVED`

### Requirement: O contrato vence a opção na mesma flag

Quando o contrato expressa a chave de uma flag também presente no tópico, o procedimento SHALL manter o valor do contrato e MUST descartar a opção, registrando-a nas fontes descartadas.

#### Scenario: Contrato desliga o que a opção liga

- **WHEN** o spec marca Lombok e o contrato traz `"enable_lombok_support": false`
- **THEN** o procedimento resolve `enable_lombok_support=false` com origem `CONTRACT` e registra a opção descartada

#### Scenario: Contrato ausente deixa a opção valer

- **WHEN** o contrato não traz a chave da flag marcada
- **THEN** o procedimento resolve o valor da opção com origem `SPEC_OPTION`

### Requirement: Valor de opção inválido bloqueia a geração

Um valor de opção que não satisfaz a `validationRegex` do catálogo SHALL bloquear a geração com parada dura e MUST NOT ser substituído em silêncio pelo default.

#### Scenario: Lista de dependências malformada para a geração

- **WHEN** o campo de dependências extras recebe um valor fora do formato `groupId:artifactId:version[:scope]`
- **THEN** o procedimento para com `STOP-OPT-01` e mostra o valor rejeitado e o formato aceito

#### Scenario: Alternativas mutuamente exclusivas marcadas juntas

- **WHEN** o spec marca ao mesmo tempo as linhas de mutabilidade imutável e mutável
- **THEN** o procedimento para com `STOP-OPT-01` e mostra as duas linhas em conflito

### Requirement: O fechamento e a validação usam o mesmo grafo de dependências

O procedimento SHALL resolver o fechamento e validar a coerência a partir de um único conjunto de arestas pai/filho, declarado em uma referência normativa do procedimento.

#### Scenario: Aresta declarada uma única vez

- **WHEN** uma suíte compara as arestas citadas nos prompts com a referência normativa
- **THEN** nenhuma aresta aparece com pai ou filho divergente entre os dois lugares

### Requirement: A entrega do procedimento prova a integridade do tópico

O build SHALL falhar quando o tópico publicar default diferente do catálogo, quando uma flag aberta faltar do tópico, ou quando um arquivo novo do procedimento não estiver no mapa.

#### Scenario: Default divergente quebra o build

- **WHEN** o tópico publica `Default: True` para uma flag cujo `defaultValue` é `false`
- **THEN** a suíte de contrato do prompt falha e aponta a flag divergente

#### Scenario: Arquivo fora do mapa quebra o build

- **WHEN** o prompt novo ou a referência do grafo não aparece no mapa dos arquivos
- **THEN** a suíte de integridade falha e aponta o caminho ausente
