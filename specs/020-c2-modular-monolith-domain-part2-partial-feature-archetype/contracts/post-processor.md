# Contrato: pós-processador do parcial

**Feature**: `020-c2-modular-monolith-domain-part2-partial-feature-archetype`  
**Escopo**: como o pós-processador do parcial é montado, qual é a regra de raiz, como o contrato é derivado, o que cada gerador faz e como o shell migra.

## 1. Composição

O pós-processador é montado em tempo de build pelo compositor `PartialFeatureArchetypePostGenerateComposer.groovy`, executado pelo `groovy-maven-plugin` na fase `process-resources`. O resultado é gravado em `target/classes/META-INF/archetype-post-generate.groovy` e empacotado no JAR do parcial.

### Ordem canônica

```text
body-01-imports.groovy
body-02-header.groovy
body-03-logging-variables.groovy
body-04-global-variables.groovy
body-05-path-root-variables.groovy
body-06-path-src-main-variables.groovy
body-07-path-src-test-variables.groovy
body-08-partial-guard.groovy
VARIABLES (ordem alfabética dos 6 bindings)
GENERATORS (generator-01, generator-02, generator-03, generator-04)
SNIPPETS (snippet-20)
body-11-footer.groovy
body-12-file-functions.groovy
body-13-folder-functions.groovy
body-14-java-source-functions.groovy
```

### Validações do compositor

- Cada fragmento tem o marcador `// <ARQUIVO-GROOVY>`.
- Os imports ficam em `body-01` e são consolidados.
- Nenhum fragmento cita opção fora das 9 + `package`.
- A ordem é fixa; não há descoberta automática fora dos prefixos.
- O compositor falha se um fragmento obrigatório faltar.

### Por que a guarda vem antes dos geradores

A guarda precisa rodar quando a árvore contém apenas os 14 arquivos copiados pelo plugin. Se rodasse depois de `generator-01`, `generator-02`, `generator-03` ou `generator-04`, a limpeza precisaria remover também enums, tipos aninhados, contrato e testes de esquema. Antes dos geradores, a lista de limpeza é fechada e segura.

## 2. Variáveis e caminhos

### Variáveis globais

```groovy
def project_package = "${properties?.package}".replace('.', '/')
def entity_folder = "${properties?.entity_package_name}"
```

### Raiz

```groovy
Path output = Paths.get(request.outputDirectory)
Path candidate = output.resolve(request.artifactId)
Path projectRootFolder
if (candidate.resolve("pom.xml").toFile().isFile()) {
    projectRootFolder = candidate
} else if (output.resolve("pom.xml").toFile().isFile()) {
    projectRootFolder = output
} else {
    projectRootFolder = candidate
}
```

### Caminhos

```groovy
Path srcMainJava = projectRootFolder.resolve("src/main/java")
Path srcTestJava = projectRootFolder.resolve("src/test/java")
Path srcTestResources = projectRootFolder.resolve("src/test/resources")
```

**Regras**:

- `project_package` é o pacote base com pontos trocados por barras.
- `entity_folder` é o `entity_package_name`; a derivação do contrato troca pontos por barras.
- O parcial não declara `enable_folder_src_test_java`; os caminhos de teste são sempre calculados.
- No caminho suportado, a raiz é a aplicação, não uma pasta sentinela.

## 3. Log

```groovy
final String PARTIAL_LOG_PROPERTY = 'eda.feature.post.generate.log'

boolean partialPostGenerateLogEnabled() {
    return System.getProperty(PARTIAL_LOG_PROPERTY, 'false').toBoolean()
}
```

- As linhas de rastreio dos helpers usam `partialPostGenerateLogEnabled()`.
- O parcial não lê `show_archetype_post_generate_log`.
- A propriedade é interna; não é opção do catálogo.
- O log não altera a árvore.

## 4. Enums e tipos aninhados

### `generator-01-contract_enum_definitions.groovy`

| Entrada | Saída |
|---|---|
| `contract_enum_definitions` | arquivos `enum` em `<base>/<entity>/` ou `<base>/<entity>/nested/` |

Regras:

- `Tipo:CONSTANTE|CONSTANTE`; definições separadas por `;`.
- `nested.Tipo` gera em `<base>/<entity>/nested/`.
- Um tipo qualificado com pacote gera no pacote indicado.
- Arquivo existente não é sobrescrito.
- `none` não gera nada.

### `generator-02-contract_nested_type_definitions.groovy`

| Entrada | Saída |
|---|---|
| `contract_nested_type_definitions` | POJOs em `<base>/<entity>/nested/` |

Regras:

- `Tipo|Campo:Tipo,Campo:Tipo`; definições separadas por `;`.
- POJO simples, sem Lombok, sem JPA, com getters e setters explícitos.
- Um tipo não declarado é emitido como está; a compilação falha alto se não existir.
- Arquivo existente não é sobrescrito.
- `none` não gera nada.

## 5. Contrato: persistência, leitura e retenção

### `generator-03-entity_contract_file_path.groovy`

| Entrada | Saída |
|---|---|
| `entity_contract_file_path` | `<srcTestResources>/<base>/<entity>/contract/contract.json` |

Regras:

- Se `entity_contract_file_path` é `none`, vazio ou ausente, não persiste.
- Se a origem não existe, avisa e não persiste.
- Se o destino já existe, não sobrescreve.
- No parcial, grava sempre que a origem existe (não há `enable_folder_src_test_java`).
- No shell, continua guardado por `enable_folder_src_test_java=true`.

### `generator-04-contract_schema_tests.groovy`

| Entrada | Saída |
|---|---|
| `contract.json` persistido | testes de esquema em `<srcTestJava>/<base>/<entity>/contract/` |

Regras:

- Lê o contrato do caminho por funcionalidade.
- Emite um arquivo por assunto: campos simples, tipos aninhados, enums, campos extras, round-trip, contrato salvo, aninhados, enums salvos, mapeamento de tipos e scaffold.
- Não sobrescreve arquivo existente.
- Sem contrato, não gera nada.

### `snippet-20-contract_schema_test.groovy`

| Condição | Ação |
|---|---|
| Contrato persistido | mantém o pacote `<srcTestJava>/<base>/<entity>/contract/` |
| Sem contrato | remove o pacote |

Regras:

- Usa a mesma função de derivação.
- Não remove arquivo fora do pacote de contrato.
- Roda depois dos geradores.

## 6. Derivação única

A função devolve o caminho relativo `<base>/<entity>/contract` sob a raiz recebida. O mesmo sufixo serve para recursos (`src/test/resources`) e para código Java (`src/test/java`); cada consumidor passa a raiz que lhe pertence.

```groovy
Path resolveContractFolder(Path root, String basePackage, String entityFolder) {
    return root
            .resolve((basePackage ?: '').replace('.', '/'))
            .resolve((entityFolder ?: '').trim().replace('.', '/'))
            .resolve('contract')
}
```

### Consumidores

| Consumidor | Raiz | Chamada |
|---|---|---|
| `generator-03` (grava o contrato) | `srcTestResources` | `resolveContractFolder(srcTestResources, basePackage, entity_folder)` |
| `generator-04` (lê o contrato) | `srcTestResources` | `resolveContractFolder(srcTestResources, basePackage, entity_folder).resolve('contract.json')` |
| `generator-04` (grava os testes) | `srcTestJava` | `resolveContractFolder(srcTestJava, basePackage, entity_folder)` |
| `snippet-20` (verifica o contrato) | `srcTestResources` | `resolveContractFolder(srcTestResources, basePackage, entity_folder).resolve('contract.json')` |
| `snippet-20` (retém o pacote) | `srcTestJava` | `resolveContractFolder(srcTestJava, basePackage, entity_folder)` |

**Proibições**:

- Nenhum `srcTestResources.resolve("contracts")`.
- Nenhum `contracts/contract.json` literal.
- Nenhum caminho montado à mão em outro fragmento.
- Nenhum caminho fixo por funcionalidade.

### Critério de aceite

Mudar `entity_package_name` e conferir que os três consumidores apontam para o mesmo local. O caminho resolvido aparece uma vez no log.

## 7. Migração do shell

### `body-14-java-source-functions.groovy`

Adicionar `resolveContractFolder(Path root, String basePackage, String entityFolder)` como função compartilhada do shell.

### `generator-03` do shell

- Trocar `srcTestResources.resolve("contracts")` por `resolveContractFolder(srcTestResources, ...)`.
- Acrescentar a escrita sem sobrescrita (hoje o destino é sobrescrito) e manter a guarda `enable_folder_src_test_java == 'true'`.
- Atualizar o comentário do caminho.

### `generator-04` do shell

- Trocar `srcTestResources.resolve("contracts").resolve("contract.json")` pela leitura via `resolveContractFolder(srcTestResources, ...).resolve("contract.json")`.
- Trocar a escrita em `srcTestJava.resolve(_entityPackage.replace('.', '/')).resolve("contract")` por `resolveContractFolder(srcTestJava, ...)`.
- Manter a emissão de testes por assunto.

### `snippet-20` do shell

- Trocar a verificação do caminho antigo pela chamada com `srcTestResources` e a remoção do pacote pela chamada com `srcTestJava`.
- Manter a remoção do pacote quando não há contrato.

### `ContractJson` do shell

```java
public static final String CONTRACT_RESOURCE =
        "/" + ContractJson.class.getPackageName().replace('.', '/') + "/contract.json";
```

O caminho é derivado do pacote real da classe, então acompanha o pacote base sem valor fixo. Nomes de pacote de entidade com pontos continuam fora do suporte do shell (limitação anterior); o parcial os rejeita.

### Comentário da opção

`property-20-entity_contract_file_path.xml` passa a dizer que o contrato é copiado para `<pacote base>/<entity_package_name>/contract/contract.json`, e não mais para `src/test/resources/contracts/contract.json`.

### O que não muda no shell

- As 35 opções e os 18 conjuntos.
- A regra de raiz `outputDirectory/artifactId`.
- O comportamento do CRUD.
- O comportamento da autenticação.
- A documentação histórica.
- Projetos já gerados.

## 8. Matriz de opções por fragmento

| Fragmento | Opções lidas |
|---|---|
| `body-04` | `package`, `entity_package_name` |
| `body-08` | `package`, `entity_package_name` |
| `generator-01` | `contract_enum_definitions`, `entity_package_name`, `package` |
| `generator-02` | `contract_nested_type_definitions`, `entity_package_name`, `package` |
| `generator-03` | `entity_contract_file_path`, `entity_package_name`, `package` |
| `generator-04` | `custom_entity_attributes_list`, `enable_custom_entity_attributes`, `contract_enum_definitions`, `contract_nested_type_definitions`, `entity_name`, `entity_package_name`, `package` |
| `snippet-20` | `entity_package_name`, `package` |
| `variables-13/14/17/18/19/20` | as opções lidas pelo pós-processador (`entity_name`, `entity_package_name`, imports, enums, aninhados e caminho do contrato) |

**Regra**: nenhum fragmento lê opção fora das 9 + `package`. Em especial, o parcial não lê `enable_folder_src_test_java`, `api_port`, `enable_jwt_authentication`, `show_archetype_post_generate_log` nem qualquer opção de configuração.

## 9. Erros e avisos

| Situação | Comportamento |
|---|---|
| Fragmento obrigatório ausente | compositor falha no build |
| Marcador `// <ARQUIVO-GROOVY>` ausente | compositor falha no build |
| Import não declarado | compositor falha no build |
| Opção não declarada citada | suíte de composição falha |
| Contrato de origem ausente | aviso; não persiste |
| Contrato de destino existente | aviso; não sobrescreve |
| Arquivo de enum/aninhado existente | aviso; não sobrescreve |
| Pacote desconhecido | aviso; não gera o artefato dependente |
| Guarda falha | limpeza dos 14 + exceção |
