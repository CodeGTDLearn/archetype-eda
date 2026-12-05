# Contrato: pós-processador

**Feature**: `018-c2-modular-monolith-domain-part1-shell-first-feature`
**Escopo**: Fase 1 — shell C2 + primeira funcionalidade
**Fontes**: [spec.md](../spec.md), [plan.md](../plan.md), [research.md](../research.md) (D7)

## 1. Composição

O pós-processador continua montado a partir de quatro diretórios:

| Diretório | Arquivos | Papel |
|---|---|---|
| `archetype_post_generate_body/` | 15 | imports, variáveis globais, caminhos, funções |
| `archetype_post_generate_variables/` | 25 | leitura das opções |
| `archetype_post_generate_generators/` | 4 | escrita de fontes variáveis |
| `archetype_post_generate_snippets/` | 20 | remoção/ajuste pós-geração |

A ordem canônica é:

```text
body-03 .. body-10
variables-03 ..
generator-01 .. generator-04
snippet-01 .. snippet-20
body-11 .. body-15
```

Regras:

- Nenhum fragmento é adicionado, removido, renomeado ou renumerado.
- Os prefixos `body-`, `variables-`, `generator-` e `snippet-` permanecem (Princípio II).
- A composição continua idempotente e o script composto continua Groovy válido.
- Os generators continuam antes dos snippets; o `snippet-20` depende do `generator-03`/`generator-04` já terem rodado.

## 2. Variáveis de caminho

### 2.1 Núcleo

| Variável | Definição | Exemplo gerado |
|---|---|---|
| `srcMainJava` | `projectRootFolder/src/main/java` | `<project>/src/main/java` |
| `srcMainJavaBaseFolder` | `srcMainJava/project_package` | `<project>/src/main/java/it/pkg` |
| `srcMainJavaConfigFolder` | `srcMainJavaBaseFolder/config` | `<project>/src/main/java/it/pkg/config` |
| `srcMainJavaConfigPropertiesFolder` | `.../config/properties` | `<project>/src/main/java/it/pkg/config/properties` |
| `srcMainJavaConfigPropertiesListFolder` | `.../properties/list_properties` | `<project>/src/main/java/it/pkg/config/properties/list_properties` |
| `srcMainJavaConfigPropertiesMapFolder` | `.../properties/map_properties` | `<project>/src/main/java/it/pkg/config/properties/map_properties` |
| `folderJwtPath` | `srcMainJavaConfigFolder/authentication` | `<project>/src/main/java/it/pkg/config/authentication` |
| `srcMainResources` | `projectRootFolder/src/main/resources` | `<project>/src/main/resources` |
| `srcMainResourcesProperties` | `srcMainResources/properties` | `<project>/src/main/resources/properties` |

### 2.2 Funcionalidade

| Variável | Definição | Exemplo gerado |
|---|---|---|
| `srcMainJavaEntityFolder` | `srcMainJavaBaseFolder/entity_folder` | `<project>/src/main/java/it/pkg/myentity` |
| `entity_folder` | valor de `entity_package_name` | `myentity` |
| `config_folder` | constante `config` | `config` |
| `properties_folder` | constante `properties` | `properties` |
| `authentication_folder` | constante `authentication` | `authentication` |

`srcMainJavaEntityFolder` mantém o nome e deixa de ser calculado a partir de `srcMainJava.resolve(project_package).resolve(entity_folder)`; passa a ser `srcMainJavaBaseFolder.resolve(entity_folder)`.

### 2.3 Testes

| Variável | Definição | Exemplo gerado |
|---|---|---|
| `srcTestJava` | `projectRootFolder/src/test/java` | `<project>/src/test/java` |
| `srcTestJavaConfigPropertiesFolder` | `srcTestJava/project_package/config/properties` | `<project>/src/test/java/it/pkg/config/properties` |
| `srcTestJavaConfigPropertiesListFolder` | `.../config/properties/list_properties` | `<project>/src/test/java/it/pkg/config/properties/list_properties` |
| `srcTestJavaConfigPropertiesMapFolder` | `.../config/properties/map_properties` | `<project>/src/test/java/it/pkg/config/properties/map_properties` |
| `srcTestResources` | `projectRootFolder/src/test/resources` | `<project>/src/test/resources` |

### 2.4 Renomeações

| Nome atual | Nome alvo | Motivo |
|---|---|---|
| `srcMainJavaEntityConfigFolder` | `srcMainJavaConfigFolder` | a configuração não pertence mais à entidade |
| `srcMainJavaEntityConfigPropertiesFolder` | `srcMainJavaConfigPropertiesFolder` | idem |
| `srcMainJavaEntityConfigPropertiesListFolder` | `srcMainJavaConfigPropertiesListFolder` | idem |
| `srcMainJavaEntityConfigPropertiesMapFolder` | `srcMainJavaConfigPropertiesMapFolder` | idem |
| `srcTestJavaEntityConfigPropertiesFolder` | `srcTestJavaConfigPropertiesFolder` | os testes de configuração moram no núcleo |
| `srcTestJavaEntityConfigPropertiesListFolder` | `srcTestJavaConfigPropertiesListFolder` | idem |
| `srcTestJavaEntityConfigPropertiesMapFolder` | `srcTestJavaConfigPropertiesMapFolder` | idem |

Os nomes com `Entity` não podem continuar apontando para o núcleo: o nome passaria a mentir e facilitaria uma edição no lugar errado.

## 3. Snippets de configuração (02–12)

Os snippets `02` a `06` (código principal) e `07` a `12` (testes) continuam com o mesmo comportamento e passam a consumir as variáveis sem `Entity`.

| Snippet | Variáveis consumidas |
|---|---|
| `snippet-02-enable_binding_external_properties` | `srcMainJavaConfigProperties{,List,Map}Folder`, `srcMainResourcesProperties` |
| `snippet-03-...-default` | `srcMainJavaConfigPropertiesFolder` |
| `snippet-04-...-list` | `srcMainJavaConfigPropertiesListFolder` |
| `snippet-05-...-map` | `srcMainJavaConfigPropertiesMapFolder` |
| `snippet-06-...-mutability` | `srcMainJavaConfigProperties{,List,Map}Folder` |
| `snippet-07-enable_binding_external_properties_tests` | `srcTestJavaConfigPropertiesFolder`, `srcTestResourcesPropertiesFolder` |
| `snippet-08-...-tests-default` | `srcTestJavaConfigPropertiesFolder` |
| `snippet-09-...-tests-list` | `srcTestJavaConfigPropertiesListFolder` |
| `snippet-10-...-tests-map` | `srcTestJavaConfigPropertiesMapFolder` |
| `snippet-11-...-tests-mutability` | `srcTestJavaConfigProperties{,List,Map}Folder` |
| `snippet-12-...-tests-validated` | `srcTestJavaConfigPropertiesFolder` |

Nenhuma condição muda. Só o caminho muda.

## 4. Snippet-01 — autenticação desligada

Com `enable_jwt_authentication == 'false'`, o snippet deve remover **as duas partes** e as chaves:

```text
<srcMainJavaConfigFolder>/authentication/                     # 4 peças genéricas
<srcMainJavaEntityFolder>/<Entity>AuthenticationRepository.java
<srcMainJavaEntityFolder>/<Entity>UserDetails.java
<srcMainJavaEntityFolder>/<Entity>UserDetailsService.java
<srcMainResources>/security/appJwt.key
<srcMainResources>/security/appJwt.pub
```

Contrato:

- A pasta genérica é removida inteira.
- Os 3 arquivos da funcionalidade são removidos individualmente; a funcionalidade e o CRUD permanecem.
- As 2 chaves são removidas.
- Cada remoção registra o caminho em `log_text`.
- Com `true`, nada é removido e os 7 arquivos + 2 chaves existem.
- A ausência da opção (`'null'`) é fail-open: nada é removido.

## 5. Snippet-20 e generator-04 — contrato

### 5.1 Derivação única

```text
contractDir = <srcTestJava>/<project_package>/<entity_package_name>/contract
```

Exemplo: `src/test/java/it/pkg/myentity/contract`.

### 5.2 Regras

- `generator-04` grava os testes variáveis nesse diretório (comportamento atual preservado).
- `snippet-20` remove exatamente esse diretório quando não há contrato persistido.
- Quando há contrato persistido, `snippet-20` mantém o diretório.
- Os 10 arquivos fixos chegam ao mesmo diretório pelo `fileset-16 packaged="true"`.
- O diretório pode ser recalculado com `project_package` (string com `/`) ou com `project_package.replace('.', '/')`; o resultado é o mesmo.
- O `entity_package_name` é usado como veio do catálogo. Para os valores de um único segmento usados pelas fixtures, o caminho coincide com a pasta `__entity_package_name__` do template. Valores com ponto continuam a limitação pré-existente do archetype e não são alterados por esta feature.
- `snippet-19` continua removendo `src/test/java` e `src/test/resources` inteiros quando `enable_folder_src_test_java=false`; o `snippet-20` não pode falhar nesse caso.

## 6. Matriz de falha

| Situação | Efeito esperado | Como a suíte detecta |
|---|---|---|
| Variável antiga (`...EntityConfig...`) ainda usada | `MissingPropertyException` no harness | `SnippetBindingExternalProperties*Test`, `PostProcessorPipelineTest` |
| `folderJwtPath` ainda aponta para a entidade | pasta genérica não é removida | `SnippetAuthenticationTest` |
| Snippet-01 remove só a pasta | 3 arquivos órfãos na funcionalidade | `SnippetAuthenticationTest`, `full`/`basic` |
| Snippet-01 remove a funcionalidade inteira | CRUD desaparece | `SnippetAuthenticationTest`, fixture `basic` |
| Snippet-20 sem `project_package` | pasta de contrato errada / órfã | `SnippetContractSchemaTestTest`, fixture `entity-contract` |
| Generator-04 e snippet-20 divergem | duas pastas de contrato | `ContractTestLayoutTest`, `entity-contract` |
| `fileset-16` sem `packaged` | teste fora do pacote | fixture `binding-tests-*`, `entity-contract` |

## 7. Fora de escopo

- Criar variável nova de opção.
- Alterar a ordem ou o número de fragmentos.
- Alterar o comportamento dos snippets `13`–`19`.
- Criar caminho parcial de geração (Fase 2).
