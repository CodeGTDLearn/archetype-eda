# Contrato: acionamento, catálogo e guarda

**Feature**: `020-c2-modular-monolith-domain-part2-partial-feature-archetype`  
**Escopo**: como instalar e acionar o parcial, o que o descritor declara, como o plugin escolhe a raiz, quando a guarda roda e o que ela limpa.

## 1. Artefato e instalação

| Item | Valor |
|---|---|
| `groupId` | `com.eda-archetype` |
| `artifactId` | `eda-feature-archetype` |
| `version` | `0.0.1-SNAPSHOT` |
| `packaging` | `maven-archetype` |
| Módulo | `feature-archetype/` |
| Build | `mvn -B -f feature-archetype/pom.xml clean install` |
| Catálogo | agregador + 9 fragmentos de opção + 2 fragmentos de fileset, achatado por `archetype-metadata-identity.xsl` com `xml-maven-plugin:1.2.1` |

O módulo não tem `<parent>` e não é listado no `pom.xml` raiz. O shell é instalado antes:

```bash
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B -f feature-archetype/pom.xml clean install
```

## 2. Comando do shell (para o cenário de aceite)

```bash
mvn -B org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate \
  -DarchetypeGroupId=com.eda-archetype \
  -DarchetypeArtifactId=eda-archetype \
  -DarchetypeVersion=0.0.1-SNAPSHOT \
  -DgroupId=it.e2e \
  -DartifactId=app-clientes \
  -Dversion=0.0.1-SNAPSHOT \
  -Dpackage=it.e2e \
  -Dentity_name=Cliente \
  -Dentity_package_name=cliente \
  -Denable_custom_entity_attributes=true \
  "-Dcustom_entity_attributes_list=Long:id,String:nome" \
  -Denable_jwt_authentication=false \
  -Denable_folder_src_test_java=true \
  -Dentity_contract_file_path=<caminho absoluto do contrato de Cliente> \
  -DoutputDirectory=<pasta de trabalho>
```

O shell gera `<pasta de trabalho>/app-clientes/` com 1 `pom.xml`, 1 `ApiStarter.java`, 1 pacote de Cliente e 1 contrato no pacote de Cliente.

## 3. Comando do parcial

```bash
mvn -B org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate \
  -DarchetypeGroupId=com.eda-archetype \
  -DarchetypeArtifactId=eda-feature-archetype \
  -DarchetypeVersion=0.0.1-SNAPSHOT \
  -DgroupId=it.e2e \
  -DartifactId=__eda_partial_sentinel__ \
  -Dversion=0.0.1-SNAPSHOT \
  -Dpackage=it.e2e \
  -DoutputDirectory=<app> \
  -DinteractiveMode=false \
  -Dentity_name=Produto \
  -Dentity_package_name=produto \
  -Denable_custom_entity_attributes=true \
  "-Dcustom_entity_attributes_list=Long:id,String:nome" \
  -Dcustom_entity_attribute_imports=none \
  -Dcontract_enum_definitions=none \
  -Dcontract_nested_type_definitions=none \
  -Dentity_contract_file_path=<caminho absoluto do contrato de Produto> \
  -Denable_lombok_support=false
```

**Regras do acionamento**:

- `outputDirectory` aponta para a raiz da aplicação, não para uma subpasta.
- `package` é o pacote base da aplicação e precisa coincidir com o `package` do `ApiStarter`.
- `artifactId` é o sentinela `__eda_partial_sentinel__`; ele não vira pasta.
- As 9 opções vêm do catálogo do shell; nenhuma opção nova é aceita.
- No PowerShell, cada `-D` com vírgula deve ficar entre aspas.

## 4. Catálogo do parcial (9 opções e 2 conjuntos)

O catálogo tem duas formas:

| Forma | Onde | Papel |
|---|---|---|
| Fonte | `src/main/resources/META-INF/maven/archetype-metadata.xml` + fragmentos | editável; agregador com entidades XML |
| Empacotada | `target/classes/META-INF/maven/archetype-metadata.xml` | descritor achatado; vai no JAR |

A transformação usa `archetype-metadata-identity.xsl` e roda em `generate-resources`. O descritor empacotado não tem `DOCTYPE` nem entidades pendentes. O `pom.xml` exclui o agregador da cópia de recursos; sem isso, o `process-resources` sobrescreveria o descritor achatado. `forceCreation=true` força a regeneração quando só um fragmento muda.

### Opções

| Nome | Tipo | Default | Regex no parcial |
|---|---|---|---|
| `entity_name` | texto | `MyEntity` | `^[A-Z][a-zA-Z0-9_]+$` |
| `entity_package_name` | texto | `myentity` | `^[a-z][a-z0-9_]*$` |
| `enable_custom_entity_attributes` | booleano | `false` | `^(true|false)$` |
| `custom_entity_attributes_list` | lista | `String:name` | regex do shell |
| `custom_entity_attribute_imports` | lista | `none` | regex do shell |
| `contract_enum_definitions` | lista | `none` | regex do shell |
| `contract_nested_type_definitions` | lista | `none` | regex do shell |
| `entity_contract_file_path` | caminho | `none` | `^(none|[^\r\n]*\.json)$` |
| `enable_lombok_support` | booleano | `false` | `^(true|false)$` |

**Diferença planejada**: `entity_package_name` usa `^[a-z][a-z0-9_]*$` (sem pontos). O shell continua com a regex que aceita pontos; o shell não é alterado por esta feature.

### Conjuntos

| Conjunto | Diretório | Inclusão | `packaged` | `filtered` |
|---|---|---|---|---|
| Principal | `src/main/java` | `**/*.java` | `true` | `true` |
| Teste | `src/test/java` | `__entity_package_name__/contract/**/*.java` | `true` | `true` |

**Proibições**:

- Nenhum conjunto de `pom.xml`.
- Nenhum conjunto de autenticação.
- Nenhum conjunto de configuração compartilhada.
- Nenhum conjunto de rotas compartilhadas.
- Nenhuma opção nova.

## 5. Comportamento do plugin 3.4.1

| Situação | Comportamento | Consequência |
|---|---|---|
| `<app>/<artifactId>/pom.xml` existe | usa a subpasta, mesmo que a raiz tenha POM | não ocorre no caminho feliz; ocorre se uma execução anterior deixou a pasta |
| `<app>/pom.xml` existe (e a subpasta não tem POM) | modo parcial usa a raiz | arquivos vão para `<app>` |
| Nenhum POM | cria `<app>/<artifactId>` e um POM | não ocorre no caminho suportado |
| Arquivo de destino já existe | `OutputFileExists` (`Don't override file ...`) | o plugin não sobrescreve |
| `archetype-resources/pom.xml` ausente | falha | o POM mínimo é obrigatório |
| Merge do POM | combina propriedades, dependências, build, perfis e reporting | o POM mínimo não tem nada disso; GAV da aplicação é preservado |

**Ponto importante**: o plugin copia os modelos antes de executar o script de pós-geração. Não existe gancho de pré-validação. Por isso a guarda valida depois da cópia e limpa o que o parcial gerou.

## 6. Ordem do pós-processador e guarda

```text
body-01 imports
body-02 header
body-03 log
body-04 variáveis globais
body-05 raiz
body-06 caminhos de main
body-07 caminhos de test
body-08 GUARDA                     <-- antes de qualquer gerador
VARIABLES (6 bindings)
GENERATORS (01 enums, 02 aninhados, 03 contrato, 04 testes de esquema)
SNIPPETS (20 retenção do pacote de contrato)
body-11 footer
body-12 funções de arquivo
body-13 funções de diretório
body-14 funções de fonte Java
```

### Regras da guarda

| Verificação | Falha quando | Efeito |
|---|---|---|
| `entity_package_name` | não casa `^[a-z][a-z0-9_]*$` | limpa os 14 e lança exceção |
| entrada | não existe exatamente 1 `ApiStarter.java` | limpa os 14 e lança exceção |
| pacote base | `package` do `ApiStarter` difere do `package` informado | limpa os 14 e lança exceção |
| pasta de testes | `src/test/resources` não existe | limpa os 14 e lança exceção |

`src/test/resources` é o marcador porque o shell a apaga quando `enable_folder_src_test_java=false` e o parcial não a cria antes da guarda. A pasta `src/test/java` não serve como marcador: o próprio fileset de teste do parcial pode criá-la.

### Limpeza segura

A guarda remove exatamente:

```text
<app>/src/main/java/<base>/<entity>/<Entity>.java
<app>/src/main/java/<base>/<entity>/<Entity>Controller.java
<app>/src/main/java/<base>/<entity>/<Entity>Repository.java
<app>/src/main/java/<base>/<entity>/<Entity>Service.java
<app>/src/test/java/<base>/<entity>/contract/ContractAttributes.java
<app>/src/test/java/<base>/<entity>/contract/ContractJson.java
<app>/src/test/java/<base>/<entity>/contract/ContractKeyDiscardTest.java
<app>/src/test/java/<base>/<entity>/contract/ContractKeyNormalizationTest.java
<app>/src/test/java/<base>/<entity>/contract/ContractKeys.java
<app>/src/test/java/<base>/<entity>/contract/ContractNames.java
<app>/src/test/java/<base>/<entity>/contract/ContractNavigation.java
<app>/src/test/java/<base>/<entity>/contract/EntityFields.java
<app>/src/test/java/<base>/<entity>/contract/MalformedContractTest.java
<app>/src/test/java/<base>/<entity>/contract/TechnicalIdMappingTest.java
```

Depois remove, de baixo para cima, somente diretórios vazios. Para antes de `src/main/java`; remove `src/test/java` se ela ficar vazia. Nunca remove `src/main/java`.

**Nunca remove**:

- Arquivo que não está na lista.
- Arquivo pré-existente.
- Pasta com conteúdo.
- `src/main/java`.
- `src/test/java` com conteúdo.
- `src/test/resources`.

### Mensagens

| Caso | Mensagem (resumo) |
|---|---|
| Entrada ausente | `GUARDA_PARCIAL: não encontrei ApiStarter.java em <caminho>. A geração foi desfeita.` |
| Entrada duplicada | `GUARDA_PARCIAL: encontrei <n> ApiStarter.java; esperava 1. A geração foi desfeita.` |
| Pacote divergente | `GUARDA_PARCIAL: o ApiStarter declara <encontrado>, mas o pacote informado é <esperado>. A geração foi desfeita.` |
| Pasta de testes ausente | `GUARDA_PARCIAL: src/test/resources não existe; a aplicação foi gerada sem pasta de testes. A geração foi desfeita.` |
| Nome inválido | `GUARDA_PARCIAL: entity_package_name "<valor>" não casa ^[a-z][a-z0-9_]*$. A geração foi desfeita.` |
| Colisão de nome | `OutputFileExists: Don't override file <caminho>` (mensagem do plugin) |
| Contrato existente | `ENTITY_CONTRACT: <destino> já existe; o contrato não foi sobrescrito.` |

## 7. Log do parcial

O log é controlado pela função própria:

```groovy
final String PARTIAL_LOG_PROPERTY = 'eda.feature.post.generate.log'
boolean partialPostGenerateLogEnabled() {
    return System.getProperty(PARTIAL_LOG_PROPERTY, 'false').toBoolean()
}
```

Uso:

```bash
mvn ... -Deda.feature.post.generate.log=true
mvn ... -Deda.feature.post.generate.log=false
```

**Regras**:

- A propriedade não é opção do catálogo.
- O parcial não lê `show_archetype_post_generate_log`.
- O log liga e desliga sem erro.
- O log não altera a árvore gerada.

## 8. Casos de aceite do acionamento

| Cenário | Resultado esperado |
|---|---|
| App com 1 funcionalidade, pacote correto | 1 pacote novo; 0 aplicação/POM/entrada/autenticação novas |
| `entity_package_name` com ponto | falha clara; 14 arquivos removidos; 0 resíduo |
| Pacote base divergente | falha clara; arquivos pré-existentes intactos; 14 removidos |
| App sem `src/test/resources` | falha clara; 14 removidos; nenhuma estrutura de teste criada |
| Mesmo `entity_name` repetido | plugin falha com `OutputFileExists`; nenhum arquivo existente sobrescrito |
| Contrato de destino já existe | `generator-03` não sobrescreve; aviso claro |
| Sentinela | nenhuma pasta com o nome do sentinela |
| Log ligado/desligado | os dois casos terminam sem erro |
