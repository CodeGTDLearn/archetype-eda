# Contrato: verificações, fixture e CI

**Feature**: `020-c2-modular-monolith-domain-part2-partial-feature-archetype`  
**Escopo**: suítes novas, suítes existentes atualizadas, fixture (cenário fixo; exemplo: `partial-feature`), comandos e ordem do CI (Continuous Integration: execução automática do build a cada mudança; exemplo: rodar os testes a cada envio).

## 1. Princípios

- As verificações do parcial usam o runner (programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`) do módulo raiz.
- O módulo parcial não declara dependência de teste; ele é um artefato de empacotamento.
- A verificação estática do shell lê os fontes do módulo parcial **sem construí-lo**; o descritor achatado é conferido na checagem opt-in do JAR instalado.
- O cenário combinado usa os artefatos instalados no repositório local.
- A fixture do parcial fica em `src/test/resources/partial/`, fora da matriz de fixtures do shell.
- Nenhuma contagem de verificações é publicada no README.

## 2. Suítes novas

| Suíte | Categoria | Escopo | O que prova | Fase |
|---|---|---|---|---|
| `PartialModuleDefinitionTest.groovy` | definição | shell | GAV `com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT`; `partial=true`; 9 opções; 2 conjuntos; 14 modelos; 9 contratos idênticos; diferença controlada do `ContractJson`; 0 caminho antigo; nenhuma opção nova; shell com 35/18. O descritor achatado e a ausência de `DOCTYPE` ficam na checagem do JAR instalado | 11 |
| `PartialInvocationGuardTest.groovy` | acionamento | parcial | sentinela não cria pasta; raiz correta; guarda de pacote; guarda de pasta de testes; nome inválido; limpeza dos 14; arquivos pré-existentes intactos | 11 |
| `PartialPostProcessorCompositionTest.groovy` | montagem | parcial | compositor junta os fragmentos na ordem; marcadores e imports válidos; log próprio; nenhuma opção não declarada | 11 |
| `PartialPostProcessorBehaviorTest.groovy` | comportamento | parcial | POM mínimo; derivação única; `generator-03` não sobrescreve; `generator-04` lê o caminho novo; `snippet-20` mantém/remove | 11 |
| `PartialTemplatesTest.groovy` | modelos | parcial | 4 principais renderizam com Lombok/custom ligados e desligados; 10 de contrato presentes; `ContractJson` relativo; enums/aninhados gerados | 11 |
| `CombinedScenarioTest.groovy` | combinado | shell + parcial | shell com Cliente; parcial acrescenta Produto; árvore; build; rotas `/api/clientes` e `/api/produtos`; guardas. Retorna cedo sem `-Deda.combined=true` | 12 |

### Helper

| Arquivo | Papel |
|---|---|
| `PartialHarness.groovy` | monta uma aplicação temporária, instala/aciona o parcial, lê a árvore e expõe contagens para as suítes |

## 3. Suítes existentes atualizadas

| Suíte | Motivo |
|---|---|
| `CatalogSyncContractTest.groovy` | caminho do contrato e comparação shell × parcial |
| `ContractSchemaTestGeneratorTest.groovy` | leitura do contrato no caminho por funcionalidade |
| `ContractTestLayoutTest.groovy` | layout do pacote de contrato no novo local |
| `PostProcessorPipelineTest.groovy` | pipeline do shell com a função de derivação |
| `SnippetContractSchemaTestTest.groovy` | `snippet-20` no caminho por funcionalidade |
| `SnippetEntityContractTest.groovy` | `generator-03` no caminho por funcionalidade |
| `BodyVariablesTest.groovy` | variáveis de caminho do shell |
| `ReadmeConsistencyTest.groovy` | tópicos do parcial e ausência do caminho antigo |
| `CoverageRegistryTest.groovy` | novo helper e novos assets |

`FixturesMatrixTest.groovy` não muda: ele varre `src/test/resources/projects/`, e a fixture do parcial fica em `src/test/resources/partial/`.

**Fora da atualização**:

- Documentos históricos.
- Artefatos do mapa do projeto.
- Projetos já gerados.
- Comportamento do CRUD e da autenticação.

## 4. Fixture do parcial

```text
src/test/resources/partial/partial-feature/
├── scenario.properties      # app + 9 opções + contrato
├── sample-contract.json     # origem do contrato usada pelo harness
└── expected-tree.txt        # caminhos e contagens esperadas
```

### `scenario.properties` (conteúdo mínimo)

```properties
app.shell.entity=Cliente
app.shell.package=cliente
partial.entity=Produto
partial.package=produto
partial.enable_custom_entity_attributes=true
partial.custom_entity_attributes_list=Long:id,String:nome
partial.custom_entity_attribute_imports=none
partial.contract_enum_definitions=none
partial.contract_nested_type_definitions=none
partial.entity_contract_file_path=<contrato de Produto>
partial.enable_lombok_support=false
```

### `expected-tree.txt` (conteúdo mínimo)

```text
src/main/java/<base>/produto/Produto.java
src/main/java/<base>/produto/ProdutoController.java
src/main/java/<base>/produto/ProdutoRepository.java
src/main/java/<base>/produto/ProdutoService.java
src/test/java/<base>/produto/contract/ContractAttributes.java
src/test/java/<base>/produto/contract/ContractJson.java
src/test/java/<base>/produto/contract/ContractKeyDiscardTest.java
src/test/java/<base>/produto/contract/ContractKeyNormalizationTest.java
src/test/java/<base>/produto/contract/ContractKeys.java
src/test/java/<base>/produto/contract/ContractNames.java
src/test/java/<base>/produto/contract/ContractNavigation.java
src/test/java/<base>/produto/contract/EntityFields.java
src/test/java/<base>/produto/contract/MalformedContractTest.java
src/test/java/<base>/produto/contract/TechnicalIdMappingTest.java
src/test/resources/<base>/produto/contract/contract.json
```

### Contagens

| Item | Esperado |
|---|---:|
| Pacotes novos | 1 |
| Arquivos principais novos | 4 |
| Arquivos de contrato novos | 10 |
| Contratos novos | 1 |
| Aplicações novas | 0 |
| POMs novos | 0 |
| Entradas novas | 0 |
| Autenticações novas | 0 |

## 5. Comandos

### Desenvolvimento

```bash
mvn -B clean test
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B -f feature-archetype/pom.xml clean install
```

### Cenário combinado

```bash
mvn -B test "-Deda.combined=true"
```

O combinado assume que o shell e o parcial já estão instalados. Ele é opt-in para não alongar o `mvn test` comum.

### Fixtures do shell

```bash
mvn -B clean integration-test
```

### Checagem opt-in do JAR instalado

```bash
mvn -B test "-Deda.verify.installed.jar=true"
```

Confere o descritor achatado sem `DOCTYPE` no JAR instalado, as 9 opções, os 2 conjuntos, os 14 modelos e a ausência de dependência de teste no POM do artefato.

### Log do parcial

```bash
mvn ... -Deda.feature.post.generate.log=true
mvn ... -Deda.feature.post.generate.log=false
```

## 6. Ordem do CI

```text
1. mvn -B clean install "-Darchetype.test.skip=true"   # shell + suítes do raiz
2. mvn -B -f feature-archetype/pom.xml clean install    # parcial
3. mvn -B test "-Deda.combined=true"                    # cenário combinado
4. mvn -B clean integration-test                        # fixtures do shell
5. mvn -B test "-Deda.verify.installed.jar=true"        # checagem opt-in
```

**Por que essa ordem**:

- O passo 1 instala o shell e roda as suítes do raiz, incluindo a verificação estática do parcial.
- O passo 2 instala o parcial no repositório local.
- O passo 3 usa os dois artefatos instalados.
- O passo 4 mantém a cobertura das fixtures do shell.
- O passo 5 confirma o JAR instalado, conforme o Princípio VI (validar antes de culpar o código).

## 7. Cobertura dos requisitos

| Requisito | Fase | Verificação principal |
|---|---|---|
| FR-001, FR-002, FR-003 | 1, 8, 12 | `PartialInvocationGuardTest`, `CombinedScenarioTest` |
| FR-004 | 5 | `PartialTemplatesTest` |
| FR-005 | 2, 11 | `PartialModuleDefinitionTest` |
| FR-006 | 2, 12 | `PartialModuleDefinitionTest`, varredura final |
| FR-007, FR-008 | 1, 11 | `PartialModuleDefinitionTest` |
| FR-009, FR-010 | 2, 11 | `PartialModuleDefinitionTest` |
| FR-011, FR-012, FR-013, FR-014 | 4, 11 | `PartialTemplatesTest` |
| FR-015, FR-016 | 3, 11 | `PartialPostProcessorBehaviorTest` |
| FR-017, FR-018 | 7, 11 | `PartialPostProcessorCompositionTest` |
| FR-019, FR-020, FR-021 | 8, 11 | `PartialInvocationGuardTest` |
| FR-022 | 5, 6, 11 | `PartialPostProcessorBehaviorTest` |
| FR-023 | 6, 11 | `PartialPostProcessorBehaviorTest` |
| FR-024, FR-025 | 9 | suítes e fixtures atualizadas |
| FR-026 | 9, 12 | `ReadmeConsistencyTest`, varredura final |
| FR-027 | 2, 10, 11 | `PartialModuleDefinitionTest` |
| FR-028 | 8, 10, 11 | `PartialInvocationGuardTest` |
| FR-029 | 1, 10, 11 | `PartialInvocationGuardTest` |
| FR-030 | 10, 11 | `PartialTemplatesTest` |
| FR-031 | 4, 11 | `PartialTemplatesTest` |
| FR-032, FR-033, FR-034, FR-035 | 12 | `CombinedScenarioTest`, CI |
| FR-036 | 11, 12 | suítes, combinado |
| FR-037 | 4, 12 | `PartialTemplatesTest`, combinado |
| FR-038 | 4, 9, 12 | suítes existentes, combinado |
| FR-039, FR-040, FR-041 | todas | revisão de escopo e varredura |
| FR-042 | 9 | fixture `entity-contract` com 43 testes |
| FR-043 | 8 | `PartialInvocationGuardTest` |

## 8. Contagens esperadas

| Item | Antes | Depois |
|---|---:|---:|
| Suítes registradas no runner | 46 | 52 |
| Arquivos `.groovy` em `src/test/archetype-post-generate/` | 48 | 55 |
| Auxiliares | 2 | 3 (`PartialHarness` incluído) |
| Fixtures do shell em `src/test/resources/projects/` | 26 | 26 |
| Fixtures do parcial em `src/test/resources/partial/` | 0 | 1 |

**Nota**: as contagens acima são de planejamento e pertencem ao plano/contrato, não ao README. O README não publica contagens de verificações.

## 9. Gate de cobertura

- O `CoverageRegistryTest` continua varrendo `src/main` e excluindo `archetype-resources`.
- O módulo `feature-archetype/` fica fora de `src/main`; ele não entra no gate.
- As suítes do parcial provam o módulo parcial sem alterar o gate.
- Nenhuma ferramenta de cobertura nova é adicionada.

## 10. Critérios de falha

Uma verificação falha quando:

- O descritor do parcial não tem 9 opções ou 2 conjuntos.
- Uma opção nova aparece.
- O shell perde 35 opções ou 18 conjuntos.
- O POM da aplicação ganha uma seção do módulo.
- O contrato aparece no local antigo.
- A guarda apaga arquivo pré-existente.
- A guarda deixa um dos 14 arquivos para trás.
- O sentinela vira pasta.
- O log depende de uma opção não declarada.
- Uma rota não corresponde ao pacote no cenário de aceite.
- A documentação corrente cita o caminho antigo.
- A documentação histórica é alterada.
