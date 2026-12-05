# Contrato: árvore gerada e fronteira do POM

**Feature**: `020-c2-modular-monolith-domain-part2-partial-feature-archetype`  
**Escopo**: o que o parcial escreve, o que ele nunca escreve, onde o contrato fica e como o POM da aplicação é preservado.

## 1. Árvore antes e depois

### Antes: aplicação C2 com uma funcionalidade

```text
<app>/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/
    │   │   └── <pacote base>/
    │   │       ├── ApiStarter.java
    │   │       ├── config/                  # infraestrutura compartilhada
    │   │       └── cliente/                 # funcionalidade existente
    │   │           ├── Cliente.java
    │   │           ├── ClienteController.java
    │   │           ├── ClienteRepository.java
    │   │           └── ClienteService.java
    │   └── resources/
    └── test/
        ├── java/<pacote base>/cliente/contract/
        │   ├── ContractJson.java
        │   └── ... (9 arquivos de contrato)
        └── resources/<pacote base>/cliente/contract/
            └── contract.json
```

### Depois: aplicação com a segunda funcionalidade

```text
<app>/
├── pom.xml                                  # MESMO arquivo; nenhuma seção do módulo
└── src/
    ├── main/
    │   ├── java/
    │   │   └── <pacote base>/
    │   │       ├── ApiStarter.java          # MESMA entrada
    │   │       ├── config/                  # MESMA infraestrutura
    │   │       ├── cliente/                 # INTACTA
    │   │       │   ├── Cliente.java
    │   │       │   ├── ClienteController.java
    │   │       │   ├── ClienteRepository.java
    │   │       │   └── ClienteService.java
    │   │       └── produto/                 # NOVO: exatamente 1 pacote
    │   │           ├── Produto.java
    │   │           ├── ProdutoController.java
    │   │           ├── ProdutoRepository.java
    │   │           └── ProdutoService.java
    │   └── resources/                       # INTACTO
    └── test/
        ├── java/<pacote base>/
        │   ├── cliente/contract/            # INTACTO
        │   │   ├── ContractJson.java
        │   │   └── ... (9 arquivos)
        │   └── produto/contract/            # NOVO: 10 arquivos
        │       ├── ContractAttributes.java
        │       ├── ContractJson.java
        │       ├── ContractKeyDiscardTest.java
        │       ├── ContractKeyNormalizationTest.java
        │       ├── ContractKeys.java
        │       ├── ContractNames.java
        │       ├── ContractNavigation.java
        │       ├── EntityFields.java
        │       ├── MalformedContractTest.java
        │       └── TechnicalIdMappingTest.java
        └── resources/<pacote base>/
            ├── cliente/contract/contract.json   # INTACTO
            └── produto/contract/contract.json   # NOVO
```

**Regra de ouro**: a diferença entre “antes” e “depois” é somente o pacote novo e o contrato novo. Nenhum outro arquivo compartilhado muda.

## 2. Regra de raiz e identificador sentinela

O plugin 3.4.1, em modo parcial, escolhe o destino nesta ordem:

| Condição | Destino | Efeito |
|---|---|---|
| `<outputDirectory>/<artifactId>/pom.xml` existe | `<outputDirectory>/<artifactId>` | gera na subpasta |
| `<outputDirectory>/pom.xml` existe | `<outputDirectory>` | gera na raiz |
| nenhum dos dois | `<outputDirectory>/<artifactId>` | cria a subpasta e o POM |

O parcial usa `artifactId=__eda_partial_sentinel__`. Como a pasta com esse nome não existe e `<app>/pom.xml` existe, o plugin escolhe a raiz. O sentinela não vira pasta.

O pós-processador usa a mesma regra:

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

**Proibições**:

- Nenhuma pasta `<app>/__eda_partial_sentinel__/`.
- Nenhum `pom.xml` dentro de subpasta criada pelo parcial.
- Nenhum arquivo fora de `<app>/src/main/java/<base>/<entity>/`, `<app>/src/test/java/<base>/<entity>/contract/` e `<app>/src/test/resources/<base>/<entity>/contract/`.

## 3. Local do contrato

```text
<app>/src/test/resources/<pacote base com barras>/<entity_package_name>/contract/contract.json
```

Exemplo com `package=it.e2e` e `entity_package_name=produto`:

```text
<app>/src/test/resources/it/e2e/produto/contract/contract.json
```

**Regras**:

- Cada funcionalidade tem seu próprio `contract.json`.
- O contrato da funcionalidade anterior não é sobrescrito.
- O caminho antigo `<app>/src/test/resources/contracts/contract.json` não é usado.
- O `ContractJson` do parcial lê `"contract.json"` relativo ao próprio pacote.
- O `ContractJson` do shell lê o caminho absoluto derivado do próprio pacote.
- Persistência, testes de esquema e retenção usam a mesma função de derivação.

## 4. Fronteira do POM

### O que o parcial faz

O plugin sempre processa `feature-archetype/src/main/resources/archetype-resources/pom.xml` e faz merge no POM da aplicação. O POM mínimo tem apenas:

```xml
<project>
  <modelVersion>4.0.0</modelVersion>
  <groupId>com.eda-archetype.feature</groupId>
  <artifactId>feature-resource</artifactId>
  <version>0.0.1-SNAPSHOT</version>
  <packaging>jar</packaging>
</project>
```

### O que não pode aparecer no POM da aplicação

| Seção | Esperado |
|---|---|
| `<properties>` do módulo | 0 |
| `<dependencies>` do módulo | 0 |
| `<build>` do módulo | 0 |
| `<profiles>` do módulo | 0 |
| `<reporting>` do módulo | 0 |
| `<distributionManagement>` do módulo | 0 |
| GAV da aplicação | inalterado |
| Quantidade de POMs | 1 |

### Comparação

- A comparação é semântica, por seção e por elemento.
- O plugin pode reformatar o POM; isso é aceito.
- O GAV da aplicação não pode mudar.
- O build do módulo fica em `feature-archetype/pom.xml` e não vaza.

## 5. Identidade dos 14 modelos

| Grupo | Quantidade | Regra de comparação |
|---|---:|---|
| Principais | 4 | cópia do shell; sem autenticação, configuração ou rotas compartilhadas |
| Contrato idêntico | 9 | byte a byte igual ao shell |
| Contrato diferente | 1 | `ContractJson.java`; diferença só em `CONTRACT_RESOURCE` |

### `ContractJson` do shell

```java
public static final String CONTRACT_RESOURCE =
        "/" + ContractJson.class.getPackageName().replace('.', '/') + "/contract.json";
```

### `ContractJson` do parcial

```java
public static final String CONTRACT_RESOURCE = "contract.json";
```

As duas formas apontam para o mesmo lugar lógico. Nenhuma cita `/contracts/contract.json`.

## 6. O que o parcial nunca escreve

- Aplicação nova.
- `pom.xml` novo.
- Entrada (`ApiStarter`) nova.
- Configuração compartilhada.
- Rotas compartilhadas.
- Autenticação (`AuthenticationRepository`, `UserDetails`, `UserDetailsService`, `JwtService`, `SecurityConfig`).
- Pasta `config` dentro da funcionalidade.
- Segunda funcionalidade na mesma execução.
- Migração de projeto já gerado.

## 7. Migração do shell

| Arquivo | Antes | Depois |
|---|---|---|
| `generator-03` | `src/test/resources/contracts/contract.json` | `src/test/resources/<base>/<entity>/contract/contract.json` |
| `generator-04` | lê `contracts/contract.json` | lê o caminho por funcionalidade |
| `snippet-20` | verifica `contracts/contract.json` | verifica o caminho por funcionalidade |
| `ContractJson` do shell | `"/contracts/contract.json"` | caminho absoluto derivado do pacote |
| `property-20` | comentário do caminho antigo | comentário do caminho por funcionalidade |

**Fora da migração**:

- Documentos históricos.
- Artefatos do mapa do projeto.
- Projetos já gerados.
- Comportamento do CRUD e da autenticação.

## 8. Contagens de aceite

| Item | Esperado |
|---|---:|
| Pacotes novos por execução válida | 1 |
| Aplicações novas | 0 |
| POMs novos | 0 |
| Entradas novas | 0 |
| Autenticações novas | 0 |
| Pastas `config` na funcionalidade | 0 |
| Contratos por funcionalidade | 1 |
| Contratos no local antigo | 0 |
| Arquivos removidos pela guarda em falha | 14 |
| Arquivos pré-existentes apagados | 0 |
