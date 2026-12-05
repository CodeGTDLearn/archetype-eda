# Contrato: árvore gerada

**Feature**: `018-c2-modular-monolith-domain-part1-shell-first-feature`
**Escopo**: Fase 1 — shell C2 + primeira funcionalidade
**Fontes**: [spec.md](../spec.md), [plan.md](../plan.md), [research.md](../research.md) (D3, D4, D5, D6)

## 1. Como ler este contrato

Este documento fixa a forma da árvore. Ele usa dois vocabulários:

- **Caminho de template**: caminho dentro de `src/main/resources/archetype-resources/`. É onde os arquivos vivem no repositório do archetype.
- **Caminho gerado**: caminho dentro de `<outputDir>/<artifactId>/`. É o que o operador vê depois da geração.

Tokens:

| Token | Significado | Exemplo |
|---|---|---|
| `<package>` | Package Base, com pontos | `it.pkg` |
| `<entity_package_name>` | sufixo do pacote da entidade | `myentity` |
| `<Entity>` | nome da entidade | `MyEntity` |
| `<outputDir>` | diretório de saída informado pelo operador | `C:\Temp\destino` |
| `<artifactId>` | identificador do artefato, igual ao Application Name | `my-app` |

O destino continua sendo **`<outputDir>/<artifactId>/`** (FR-010). Nenhuma pasta adicional é criada acima dele.

## 2. Árvore gerada alvo

Exemplo com `package=it.pkg`, `entity_package_name=myentity`, `entity_name=MyEntity` e `enable_jwt_authentication=true`:

```text
<outputDir>/<artifactId>/
├── pom.xml                                      # 1 descritor de build
├── src/main/java/it/pkg/
│   ├── ApiStarter.java                          # 1 entrada, no pacote base
│   ├── config/
│   │   ├── authentication/                      # 4 peças genéricas
│   │   │   ├── AuthenticationController.java
│   │   │   ├── AuthenticationService.java
│   │   │   ├── JwtService.java
│   │   │   └── SecurityConfig.java
│   │   ├── properties/                          # binding + credenciais
│   │   │   ├── ApplicationProperties.java
│   │   │   ├── ApplicationPropertiesRecord.java
│   │   │   ├── credentials/
│   │   │   │   ├── AdminCredentials.java
│   │   │   │   └── AuthenticationCredentials.java
│   │   │   ├── list_properties/
│   │   │   │   ├── ListObjects.java
│   │   │   │   ├── ListProperties.java
│   │   │   │   ├── ListPropertiesImmutable.java
│   │   │   │   └── ListPropertiesRecord.java
│   │   │   └── map_properties/
│   │   │       ├── MapItem.java
│   │   │       ├── MapProperties.java
│   │   │       ├── MapPropertiesImmutable.java
│   │   │       └── MapPropertiesRecord.java
│   │   └── routes/                              # definições compartilhadas
│   │       ├── AdminRoutes.java
│   │       └── ApiRoutes.java
│   └── myentity/                                # 1 funcionalidade
│       ├── MyEntity.java
│       ├── MyEntityController.java              # CRUD + endpoints
│       ├── MyEntityService.java
│       ├── MyEntityRepository.java
│       ├── MyEntityAuthenticationRepository.java  # 3 peças vinculadas
│       ├── MyEntityUserDetails.java
│       └── MyEntityUserDetailsService.java
├── src/test/java/it/pkg/
│   ├── config/properties/                        # 10 testes de configuração
│   │   ├── ApplicationPropertiesRecordTest.java
│   │   ├── ApplicationPropertiesRecordValidationTest.java
│   │   ├── ApplicationPropertiesTest.java
│   │   ├── ApplicationPropertiesValidationTest.java
│   │   ├── list_properties/
│   │   │   ├── ListPropertiesImmutableTest.java
│   │   │   ├── ListPropertiesRecordTest.java
│   │   │   └── ListPropertiesTest.java
│   │   └── map_properties/
│   │       ├── MapPropertiesImmutableTest.java
│   │       ├── MapPropertiesRecordTest.java
│   │       └── MapPropertiesTest.java
│   └── myentity/contract/                         # 1 único local de contrato
│       ├── ContractAttributes.java
│       ├── ContractJson.java
│       ├── ContractKeyDiscardTest.java
│       ├── ContractKeyNormalizationTest.java
│       ├── ContractKeys.java
│       ├── ContractNames.java
│       ├── ContractNavigation.java
│       ├── EntityFields.java
│       ├── MalformedContractTest.java
│       ├── TechnicalIdMappingTest.java
│       └── ...                                    # testes gerados pelo generator-04
├── src/main/resources/
│   ├── application.properties                     # ou application.yml
│   ├── properties/                                # binding externalizado
│   └── security/                                  # só com JWT ligado
│       ├── appJwt.key
│       └── appJwt.pub
└── src/test/resources/                            # fixtures e application de teste
```

Com `enable_jwt_authentication=false`, não existem `config/authentication/`, os 3 arquivos `<Entity>*` de autenticação nem `src/main/resources/security/`. O CRUD e a configuração continuam existindo.

Com `enable_folder_src_test_java=false`, `src/test/java/` e `src/test/resources/` inteiros não existem (snippet-19).

## 3. Árvore de template alvo

```text
src/main/resources/archetype-resources/
├── src/main/java/
│   ├── ApiStarter.java
│   ├── config/
│   │   ├── authentication/
│   │   │   ├── AuthenticationController.java
│   │   │   ├── AuthenticationService.java
│   │   │   ├── JwtService.java
│   │   │   └── SecurityConfig.java
│   │   ├── properties/
│   │   │   ├── ApplicationProperties.java
│   │   │   ├── ApplicationPropertiesRecord.java
│   │   │   ├── credentials/{AdminCredentials,AuthenticationCredentials}.java
│   │   │   ├── list_properties/{ListObjects,ListProperties,ListPropertiesImmutable,ListPropertiesRecord}.java
│   │   │   └── map_properties/{MapItem,MapProperties,MapPropertiesImmutable,MapPropertiesRecord}.java
│   │   └── routes/{AdminRoutes,ApiRoutes}.java
│   └── __entity_package_name__/
│       ├── __entity_name__.java
│       ├── __entity_name__Controller.java
│       ├── __entity_name__Repository.java
│       ├── __entity_name__Service.java
│       ├── __entity_name__AuthenticationRepository.java
│       ├── __entity_name__UserDetails.java
│       └── __entity_name__UserDetailsService.java
└── src/test/java/
    ├── config/properties/...                       # 10 testes
    └── __entity_package_name__/contract/...        # 10 arquivos fixos + gerados
```

O `fileset-10` (`src/main/java`) e o `fileset-16` (`src/test/java`) usam `packaged="true"`. Por isso o caminho de template não repete `<package>`: o plugin prefixa o pacote na geração.

## 4. Matriz de movimentação

### 4.1 Código principal

| Item | Origem no template | Destino no template | Ajuste de conteúdo |
|---|---|---|---|
| Entrada | `src/main/java/__entity_package_name__/ApiStarter.java` | `src/main/java/ApiStarter.java` | `package ${package};` e `@ConfigurationPropertiesScan(basePackages = "${package}.config.properties")` |
| Configuração | `src/main/java/__entity_package_name__/config/properties/**` | `src/main/java/config/properties/**` | trocar `${package}.${entity_package_name}.config` por `${package}.config` |
| Rotas | `src/main/java/__entity_package_name__/config/safe_routes/**` | `src/main/java/config/routes/**` | `package ${package}.config.routes;`; conteúdo das constantes preservado |
| Auth genérica — controller | `.../config/authentication/__entity_name__AuthenticationController.java` | `src/main/java/config/authentication/AuthenticationController.java` | classe `AuthenticationController`; remover o prefixo da entidade e o alias de injeção |
| Auth genérica — service | `.../__entity_name__AuthenticationService.java` | `.../AuthenticationService.java` | classe `AuthenticationService`; `@Service` sem `value`; injetar `JwtService` |
| Auth genérica — JWT | `.../__entity_name__JwtService.java` | `.../JwtService.java` | classe `JwtService`; `@Service` sem `value` |
| Auth genérica — segurança | `.../__entity_name__SecurityConfig.java` | `.../SecurityConfig.java` | classe `SecurityConfig`; beans e `/authenticate` preservados |
| Auth vinculada — repositório | `.../config/authentication/__entity_name__AuthenticationRepository.java` | `src/main/java/__entity_package_name__/__entity_name__AuthenticationRepository.java` | `package ${package}.${entity_package_name};`; remover import da própria entidade |
| Auth vinculada — UserDetails | `.../__entity_name__UserDetails.java` | `.../__entity_name__UserDetails.java` | `package ${package}.${entity_package_name};`; remover import da própria entidade |
| Auth vinculada — UserDetailsService | `.../__entity_name__UserDetailsService.java` | `.../__entity_name__UserDetailsService.java` | `package ${package}.${entity_package_name};`; `@Service` sem alias |
| CRUD | `src/main/java/__entity_package_name__/{__entity_name__,__entity_name__Controller,__entity_name__Service,__entity_name__Repository}.java` | sem mudança de caminho | nenhum; os controllers e endpoints permanecem na funcionalidade |

Regra de conteúdo:

- As 4 peças genéricas **não** importam `${package}.${entity_package_name}.*`.
- As 3 peças vinculadas podem importar a entidade, mas, na raiz da funcionalidade, o import vira desnecessário e deve ser removido.
- O endpoint `POST /authenticate` e as constantes de `ApiRoutes`/`AdminRoutes` não mudam.
- Os templates continuam filtrados por Velocity. Preservar o cabeçalho `#set( $symbol_dollar = '$' )` em `SecurityConfig.java`, porque `@Value("${jwt.public.key}")` e `@Value("${jwt.private.key}")` são texto literal para o Spring, não variável de Velocity.

### 4.2 Testes

| Item | Origem no template | Destino no template | Ajuste de conteúdo |
|---|---|---|---|
| Testes de configuração | `src/test/java/__entity_package_name__/config/properties/**` | `src/test/java/config/properties/**` | pacotes `${package}.config.properties...`; caminho físico passa a espelhar o pacote com `fileset-16 packaged="true"` |
| Testes de contrato | `src/test/java/__entity_package_name__/contract/**` | sem mudança de caminho | pacote `${package}.${entity_package_name}.contract`; o `generator-04` grava no mesmo local |

O `fileset-16` deve declarar:

```xml
<fileSet filtered="true" encoding="UTF-8" packaged="true">
    <directory>src/test/java</directory>
    <includes>
        <include>**/*.java</include>
    </includes>
</fileSet>
```

Sem `packaged="true"`, o teste fica em `src/test/java/<entity_package_name>/...` e o pacote declarado aponta para `${package}.config.properties`, quebrando a regra "teste espelha pacote".

### 4.3 Local canônico do contrato

As duas partes usam a mesma derivação:

```text
<srcTestJava>/<project_package>/<entity_package_name>/contract
```

Onde `project_package` é o Package Base com pontos convertidos em barras. Exemplo: `src/test/java/it/pkg/myentity/contract`.

- O `generator-04` já usa `srcTestJava.resolve(_entityPackage.replace('.', '/')).resolve("contract")`.
- O `snippet-20` deve usar a mesma derivação, incluindo o `project_package`.
- Os 10 arquivos fixos de contrato chegam ao mesmo lugar porque o `fileset-16` é `packaged="true"`.
- Não pode existir uma segunda pasta `contract` em `src/test/java` (FR-008).

## 5. Regras de nomenclatura

| Regra | Verificação |
|---|---|
| 1 aplicação por geração | 1 `pom.xml` na raiz e 1 `ApiStarter.java` |
| 1 entrada | `ApiStarter.java` em `<package>/`, nunca em `<package>/<entity_package_name>/` |
| Núcleo uma vez | `config/authentication`, `config/properties` e `config/routes` só em `<package>/config/` |
| Funcionalidade sem `config` | não existe `<package>/<entity_package_name>/config/` |
| Pasta de rotas = pacote | pasta `routes`, pacote `<package>.config.routes`; nunca `safe_routes` |
| CRUD na funcionalidade | `*Controller.java` do CRUD só em `<package>/<entity_package_name>/` |
| 4 + 3 de autenticação | 4 genéricas no núcleo; 3 na funcionalidade |
| Testes espelhados | `src/test/java/<package path>/...` corresponde ao `package` declarado |
| Contrato único | 1 pasta `contract` em `src/test/java` |
| Pacote base ≠ pacote da entidade | `<package>` não termina em `.<entity_package_name>` |
| Destino | `<outputDir>/<artifactId>` |

## 6. Contagens preservadas

| Item | Valor | Onde é verificado |
|---|---|---|
| Opções do catálogo | 35 | `BuildArtifactsTest`, `MetadataContractTest` |
| Conjuntos de arquivos | 18 | `FilesetConsistencyTest`, `BuildArtifactsTest` |
| Arquivos de template | 122 | `FilesetConsistencyTest` |
| Arquivos do procedimento | 29 (23 Markdown + 6 JSON) | `ProcedureContractTest`, `ReadmeConsistencyTest` |
| Suítes | 46 + 2 auxiliares | runner e `ReadmeConsistencyTest` |
| Fixtures | 26 | `FixturesMatrixTest` |
| Testes de configuração | 10 | árvore e fixtures de binding |
| Arquivos fixos de contrato | 10 (4 testes + 6 de apoio) | `EntityContractLombokParityTest` |
| Autenticação | 4 genéricas + 3 vinculadas + 2 chaves | `SnippetAuthenticationTest`, fixture `full` |

Movimentar arquivos não altera essas contagens. Criar, renomear ou apagar um template fora da matriz acima altera e deve ser rejeitado.

## 7. Guardas de aceite

Procurar os caminhos antigos nos locais de verificação e no README:

```text
src/main/java/it/pkg/myentity/config/
src/test/java/myentity/
safe_routes
MyEntitySecurityConfig
```

Resultado esperado: **0 ocorrências** em `src/test/archetype-post-generate/`, `src/test/resources/projects/` e `README.md`.

Âncoras positivas mínimas:

```text
src/main/java/it/pkg/ApiStarter.java
src/main/java/it/pkg/config/authentication/SecurityConfig.java
src/main/java/it/pkg/config/properties/ApplicationProperties.java
src/main/java/it/pkg/config/routes/ApiRoutes.java
src/main/java/it/pkg/myentity/MyEntity.java
src/main/java/it/pkg/myentity/MyEntityAuthenticationRepository.java
src/main/java/it/pkg/myentity/MyEntityUserDetails.java
src/main/java/it/pkg/myentity/MyEntityUserDetailsService.java
src/test/java/it/pkg/config/properties/ApplicationPropertiesTest.java
src/test/java/it/pkg/myentity/contract/ContractJson.java
```

## 8. Fora de escopo

- Criar um segundo caminho de geração (Fase 2).
- Unificar a origem dos templates (Fase 3).
- Migrar projetos já gerados.
- Criar módulos Maven, agregador, C1, Kafka, Spring Modulith ou JPMS.
- Adicionar opção, valor de configuração ou biblioteca.
