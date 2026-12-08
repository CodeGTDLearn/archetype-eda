# Contract: Oráculo de Paridade

**Feature**: `022-c2-modular-monolith-domain-part4-oraculo-paridade`
**Type**: contrato de verificação (não é API pública de serviço)

O projeto é um arquétipo (molde que gera projetos). A interface exposta aqui é a da verificação: como ativá-la, qual cenário ela usa, o que compara e o que imprime.

## 1. Contrato de ativação

| Item | Regra |
|---|---|
| Propriedade | `eda.verify.parity` |
| Valor que liga | `true`, exatamente |
| Ausente ou diferente | imprimir `SKIP: ParityOracleTest runs only with -Deda.verify.parity=true` e não gerar nada |
| Comando | `mvn -B test "-Deda.verify.parity=true"` |

Invariantes:

- Sem a propriedade, nenhuma aplicação é gerada.
- Com a propriedade, as duas aplicações são geradas no mesmo cenário.

## 2. Contrato do cenário fixo

Parâmetros das duas gerações:

| Parâmetro | Caminho completo | Caminho parcial |
|---|---|---|
| `archetypeGroupId` | `com.eda-archetype` | `com.eda-archetype` |
| `archetypeArtifactId` | `eda-archetype` | `eda-feature-archetype` |
| `archetypeVersion` | `0.0.1-SNAPSHOT` | `0.0.1-SNAPSHOT` |
| `groupId` | `it.parity` | `it.parity` |
| `artifactId` | `app-parity-full` | `__eda_partial_sentinel__` |
| `package` | `it.parity` | `it.parity` |
| `entity_name` | `Produto` | `Produto` |
| `entity_package_name` | `produto` | `produto` |
| `enable_custom_entity_attributes` | `true` | `true` |
| `custom_entity_attributes_list` | `Long:id,String:nome` | `Long:id,String:nome` |
| `custom_entity_attribute_imports` | `none` | `none` |
| `contract_enum_definitions` | `none` | `none` |
| `contract_nested_type_definitions` | `none` | `none` |
| `entity_contract_file_path` | mesmo arquivo | mesmo arquivo |
| `enable_lombok_support` | `false` | `false` |
| `enable_folder_src_test_java` | `true` | não se aplica |
| `enable_jwt_authentication` | `false` | não se aplica |
| `java_version` | `21` | não se aplica |
| `interactiveMode` | `false` | `false` |
| `version` | `0.0.1-SNAPSHOT` | `0.0.1-SNAPSHOT` |
| `outputDirectory` | `<temp>/full` | `<aplicação auxiliar>` |

A aplicação auxiliar do caminho parcial é gerada pelo caminho completo com `artifactId=app-parity-partial`, `entity_name=Cliente`, `entity_package_name=cliente`, `version=0.0.1-SNAPSHOT` e `outputDirectory=<temp>/partial`; o parcial é acionado sobre ela com `outputDirectory` apontando para essa aplicação.

Contrato de dados usado nas duas gerações:

```json
{"entityName":"Produto","attributes":[{"name":"id","value":1},{"name":"nome","value":"Cadeira"}]}
```

Invariantes:

- O mesmo arquivo é usado nos dois caminhos, sem cópia divergente.
- Nenhuma opção de catálogo fora da tabela é passada; `version`, `outputDirectory` e `interactiveMode` são parâmetros padrão do Maven e não entram na contagem de opções.

## 3. Contrato da fatia comparada

20 caminhos relativos, sem curingas:

```text
src/main/java/it/parity/produto/Produto.java
src/main/java/it/parity/produto/ProdutoController.java
src/main/java/it/parity/produto/ProdutoRepository.java
src/main/java/it/parity/produto/ProdutoService.java
src/test/java/it/parity/produto/contract/ContractAttributes.java
src/test/java/it/parity/produto/contract/ContractJson.java
src/test/java/it/parity/produto/contract/ContractKeyDiscardTest.java
src/test/java/it/parity/produto/contract/ContractKeyNormalizationTest.java
src/test/java/it/parity/produto/contract/ContractKeys.java
src/test/java/it/parity/produto/contract/ContractNames.java
src/test/java/it/parity/produto/contract/ContractNavigation.java
src/test/java/it/parity/produto/contract/EntityFields.java
src/test/java/it/parity/produto/contract/MalformedContractTest.java
src/test/java/it/parity/produto/contract/TechnicalIdMappingTest.java
src/test/java/it/parity/produto/contract/SimpleAttributeFieldsTest.java
src/test/java/it/parity/produto/contract/NoExtraEntityFieldTest.java
src/test/java/it/parity/produto/contract/ContractRoundTripTest.java
src/test/java/it/parity/produto/contract/SavedContractMatchesGeneratedModelTest.java
src/test/java/it/parity/produto/contract/ContractTypeMappingTest.java
src/test/resources/it/parity/produto/contract/contract.json
```

Invariantes:

- Nada fora da lista é comparado, incluindo `Cliente`, `config`, `ApiStarter` e o POM (Project Object Model: arquivo que declara como o projeto é compilado e empacotado).
- Arquivo faltante na lista faz a verificação falhar; arquivo extra fora da lista não é lido.
- A fatia é copiada para um diretório temporário antes de comparar.

## 4. Contrato da comparação

Normalização, nesta ordem:

| Ordem | Alvo | Rótulo |
|---|---|---|
| 1 | `it/parity` | `__base_path__` |
| 2 | `it.parity` | `__base__` |
| 3 | `produto` (pacote da entidade) | `__entity_package__` |
| 4 | `Produto` (nome da entidade) | `__entity__` |

`normalizeText(text, basePackage, entityPackage, entityName)` normaliza um texto com um conjunto de nomes. `snapshot(File root, Map names)` normaliza uma árvore; o mapa tem as chaves `basePackage`, `entityPackage` e `entityName`. `differences(File left, File right, Map leftNames, Map rightNames)` normaliza cada lado com o seu conjunto e compara os dois snapshots. A comparação real passa o mesmo `ParityScenario` nos dois lados; a checagem sintética passa `[basePackage:"it.parity", entityPackage:"produto", entityName:"Produto"]` à esquerda e `[basePackage:"it.outro", entityPackage:"outra", entityName:"Outro"]` à direita.

Regras:

- Espaços, quebras de linha e comentários não são normalizados.
- A leitura é sempre em UTF-8.
- Rótulos das diferenças: `faltando na esquerda`, `faltando na direita`, `conteúdo difere`.
- Cada diferença imprime `<rótulo>: <caminho relativo>`.
- A lista é ordenada por caminho e depois por rótulo.
- Nomes diferentes entre os lados não geram diferença, porque cada lado é normalizado com o seu próprio conjunto.

Relatório esperado em paridade:

```text
[parity] compared files: 20
[parity] differences: 0
ALL CHECKS PASSED
```

## 5. Contrato do runner e da integração contínua

Runner (`src/test/groovy/run-archetype-post-generate-tests.groovy`):

- A suíte é registrada exatamente 1 vez.
- A posição é imediatamente após `CombinedScenarioTest.groovy`.
- O registro entra na fase em que a suíte é criada, junto com o arquivo; a Fase 1 confirma o registro e a Fase 2 confere a cobertura, a consistência e as contagens.
- A suíte roda no build padrão e imprime a dispensa do modo real.

CI (`.github/workflows/ci.yml`):

| Ordem | Passo | Comando |
|---|---|---|
| 1 | Install the shell archetype (runs the unit suites) | `mvn -B clean install "-Darchetype.test.skip=true"` |
| 2 | Install the partial archetype | `mvn -B -f feature-archetype/pom.xml clean install` |
| 3 | Combined end-to-end scenario (opt-in) | `mvn -B test "-Deda.combined=true"` |
| 4 | Parity oracle (opt-in) | `mvn -B test "-Deda.verify.parity=true"` |
| 5 | Integration fixtures | `mvn -B clean integration-test` |
| 6 | Installed JAR contract (opt-in) | `mvn -B test "-Deda.verify.installed.jar=true"` |

Invariantes:

- O passo 4 aparece exatamente 1 vez.
- O passo 4 vem depois do passo 3 e antes do passo 5.
- O nome do job não muda.

## 6. Contrato da contraprova

| Item | Regra |
|---|---|
| Alvo | Cópia da fatia do caminho completo |
| Arquivo | `src/main/java/it/parity/produto/Produto.java` |
| Alteração | Acrescentar a linha `// parity probe` ao final |
| Comparação | Repetir a comparação com a mesma normalização |
| Resultado esperado | Pelo menos 1 diferença, com rótulo `conteúdo difere` |
| Mensagem de sucesso | `PASS: the oracle detects a mutated feature file` |
| Falha | Lista vazia após a mutação |

Invariantes:

- A aplicação gerada e o repositório não são alterados.
- Um comparador que aprova a árvore mutada faz a verificação falhar.

## 7. Contrato de regressão (o que não pode mudar)

| Item | Garantia |
|---|---|
| Opções do shell | 35 opções e 18 filesets |
| Opções do parcial | 9 opções e 2 filesets |
| Fixtures | 26 cenários em `src/test/resources/projects/` |
| Projetos já gerados | 0 migrações |
| Saída do shell | inalterada |
| Saída do parcial | alinhada à do shell pela correção autorizada da derivação (FR-019) |
| Derivação do parcial (`DeriveSharedTemplates.groovy`) | corrigida na Fase 3: a entidade derivada preserva a linha em branco e o término do template do shell |
| Trava 3.6 de `PartialModuleDefinitionTest` | passou de "exatamente um CRLF" para "término igual ao do template do shell"; não foi enfraquecida (rejeita CRLF duplo e exige igualdade com o shell) |
| Travas de cobertura e de README | preservadas, apenas contagens atualizadas |
| README | sem alteração |
| Documentação histórica | sem alteração |
| Dependências | nenhuma nova |
