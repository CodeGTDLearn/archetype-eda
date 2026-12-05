# Quickstart: validar a Fase 1

**Feature**: `018-c2-modular-monolith-domain-part1-shell-first-feature`
**Escopo**: Fase 1 — shell C2 + primeira funcionalidade
**Uso**: roteiro para o ciclo de implementação. Este documento não altera código; ele diz o que conferir e como provar.

## 1. Pré-requisitos

- JDK 21 (CI) e Maven 3.9.x.
- O artefato do archetype instalado no repositório local antes das fixtures.
- Branch `018-c2-modular-monolith-domain-part1-shell-first-feature`.
- Working tree limpo o suficiente para distinguir o que é artefato de planejamento do que é código.

## 2. Leitura antes de executar

Confirmar que os artefatos de planejamento estão presentes:

```text
specs/018-c2-modular-monolith-domain-part1-shell-first-feature/spec.md
specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md
specs/018-c2-modular-monolith-domain-part1-shell-first-feature/research.md
specs/018-c2-modular-monolith-domain-part1-shell-first-feature/data-model.md
specs/018-c2-modular-monolith-domain-part1-shell-first-feature/contracts/generated-tree.md
specs/018-c2-modular-monolith-domain-part1-shell-first-feature/contracts/post-processor.md
specs/018-c2-modular-monolith-domain-part1-shell-first-feature/contracts/verification-suites.md
specs/018-c2-modular-monolith-domain-part1-shell-first-feature/contracts/public-docs.md
specs/018-c2-modular-monolith-domain-part1-shell-first-feature/quickstart.md
```

Conferir:

- 3 fases, sem reordenação, agrupamento ou subdivisão;
- Fase 1 como única executada neste ciclo;
- nenhuma fase declarada MVP;
- 35 opções, 18 filesets, 122 templates e 29 arquivos de procedimento.

## 3. Cenário A — autenticação ligada (`full`)

**Objetivo**: provar o shell completo com as 7 peças de autenticação.

1. Isolar a fixture:

   ```text
   copiar src/test/resources/projects/full para target/it-single/full
   ```

2. Rodar:

   ```bash
   mvn -B clean integration-test "-Darchetype.test.projectsDirectory=target/it-single"
   ```

3. Conferir na árvore gerada:

   - 1 `pom.xml` e 1 `ApiStarter.java` em `src/main/java/it/pkg/`;
   - `src/main/java/it/pkg/config/authentication/SecurityConfig.java`;
   - `JwtService.java`, `AuthenticationService.java` e `AuthenticationController.java` no mesmo pacote;
   - `src/main/java/it/pkg/myentity/MyEntityAuthenticationRepository.java`;
   - `MyEntityUserDetails.java` e `MyEntityUserDetailsService.java` na raiz da funcionalidade;
   - 0 pasta `src/main/java/it/pkg/myentity/config/`;
   - `src/main/resources/security/appJwt.key` e `appJwt.pub`;
   - `jwt.private.key` e `jwt.public.key` em `application.properties`/`application.yml`;
   - `POST /authenticate` responde;
   - o CRUD responde em `/api/myentitys`.

4. O `verify.groovy` da fixture deve passar sem alteração de expectativa além dos caminhos novos.

## 4. Cenário B — autenticação desligada (`basic`)

**Objetivo**: provar a remoção das duas partes e das chaves.

1. Isolar `src/test/resources/projects/basic` em `target/it-single/basic`.
2. Rodar o mesmo comando do Cenário A.
3. Conferir:

   - `src/main/java/it/pkg/config/authentication/` não existe;
   - `MyEntityAuthenticationRepository.java`, `MyEntityUserDetails.java` e `MyEntityUserDetailsService.java` não existem;
   - `src/main/resources/security/` não existe;
   - `src/main/java/it/pkg/ApiStarter.java`, a entidade e o CRUD continuam existindo;
   - a aplicação compila e o CRUD responde;
   - 0 pasta `config/` na funcionalidade.

## 5. Cenário C — testes espelhados, JWT ligado (`full`)

**Objetivo**: provar o `fileset-16 packaged="true"` e o local único do contrato.

1. Ainda com a fixture `full`:

   ```text
   src/test/java/it/pkg/config/properties/ApplicationPropertiesTest.java
   src/test/java/it/pkg/config/properties/list_properties/ListPropertiesTest.java
   src/test/java/it/pkg/config/properties/map_properties/MapPropertiesTest.java
   ```

2. Conferir que o `package` declarado no arquivo corresponde ao caminho físico:

   - `package it.pkg.config.properties;`
   - `package it.pkg.config.properties.list_properties;`
   - `package it.pkg.config.properties.map_properties;`

3. Com um contrato persistido (fixture `entity-contract`), conferir:

   ```text
   src/test/java/it/pkg/contractentity/contract/
   ```

   - 27 arquivos: 21 testes + 6 de apoio;
   - 43 testes verdes no surefire;
   - 0 outra pasta `contract` em `src/test/java`.

4. Conferir que os testes de configuração rodam no núcleo e que a aplicação continua subindo o contexto Spring.

## 6. Cenário D — binding e propriedades

**Objetivo**: provar que os snippets 02–12 continuam removendo o módulo certo.

| Fixture | O que conferir |
|---|---|
| `binding-tests-default-only` | `src/test/java/it/pkg/config/properties/ApplicationPropertiesTest.java` existe; list/map não existem |
| `binding-tests-list-only` | `src/test/java/it/pkg/config/properties/list_properties/ListPropertiesTest.java` existe; default/map não existem |
| `binding-tests-map-only` | `src/test/java/it/pkg/config/properties/map_properties/MapPropertiesTest.java` existe; default/list não existem |
| `external-binding-default-only` | `src/main/java/it/pkg/config/properties/ApplicationProperties.java` existe |
| `external-binding-list-only` | `.../list_properties/ListProperties.java` existe |
| `external-binding-map-only` | `.../map_properties/MapProperties.java` existe |
| `external-binding-mutable-only` | variante mutável presente; imutável ausente |
| `external-binding-validated-only` | validação presente; classes sem validação ausentes |

Em todos: 0 pasta `src/main/java/it/pkg/myentity/config/`.

## 7. Cenário E — matriz completa

Rodar as 46 suítes e as 26 fixtures:

```bash
mvn -B clean test
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B clean integration-test
```

Conferir:

- 46 suítes verdes;
- 26 fixtures verdes;
- 35 opções, 18 filesets, 122 templates e 29 arquivos de procedimento;
- 0 ocorrências dos caminhos antigos em `src/test/` e no `README.md`;
- `ComposerTest` com 15 body + 25 variables + 4 generators + 20 snippets.

## 8. Cenário F — JAR instalado

```bash
mvn -B test "-Deda.verify.installed.jar=true"
```

Conferir:

- o JAR instalado é lido, não o `target/classes`;
- os 29 arquivos do procedimento estão presentes;
- os Gates A–D, os 18 códigos de parada e a regra de destino continuam válidos.

Se falhar, reinstalar antes de culpar o código (Princípio VI):

```bash
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B test "-Deda.verify.installed.jar=true"
```

## 9. Verificação estática final

Procurar caminhos antigos:

```text
it/pkg/myentity/config/
src/test/java/myentity/
safe_routes
MyEntitySecurityConfig
```

Resultado: 0 ocorrências em:

```text
src/test/archetype-post-generate/
src/test/resources/projects/
README.md
```

Procurar as âncoras novas:

```text
src/main/java/it/pkg/ApiStarter.java
src/main/java/it/pkg/config/authentication/SecurityConfig.java
src/main/java/it/pkg/config/properties/ApplicationProperties.java
src/main/java/it/pkg/config/routes/ApiRoutes.java
src/main/java/it/pkg/myentity/MyEntity.java
src/main/java/it/pkg/myentity/MyEntityAuthenticationRepository.java
src/test/java/it/pkg/config/properties/ApplicationPropertiesTest.java
src/test/java/it/pkg/myentity/contract/ContractJson.java
```

## 10. Critério de pronto

- [ ] 1 aplicação, 1 `pom.xml`, 1 `ApiStarter.java`.
- [ ] 4 peças genéricas no núcleo + 3 vinculadas na funcionalidade.
- [ ] 0 pasta `config/` na funcionalidade.
- [ ] Autenticação desligada: 0 peças e 0 chaves.
- [ ] Testes de configuração no núcleo; contrato em 1 local único.
- [ ] Rotas: pasta `routes` = pacote `.routes`; CRUD na funcionalidade.
- [ ] Java 17 e 21 compilam; CRUD e autenticação respondem.
- [ ] 35 opções, 18 filesets, 122 templates, 29 arquivos de procedimento.
- [ ] 46 suítes e 26 fixtures verdes.
- [ ] README com os 4 pontos e 0 caminhos antigos.
- [ ] Nenhum projeto já gerado migrado.
- [ ] Fases 2 e 3 apenas especificadas; nenhuma entrega executável delas.

## 11. Problemas comuns

| Sintoma | Causa provável | Correção |
|---|---|---|
| `MissingPropertyException` no harness | snippet ainda usa variável `...EntityConfig...` | trocar pela variável nova definida em `body-06`/`body-07` |
| Teste de configuração fora do pacote | `fileset-16` sem `packaged="true"` | marcar o fileset e regerar |
| Pasta `contract` duplicada | `snippet-20` sem `project_package` | alinhar com `generator-04` |
| Autenticação desligada deixa arquivo | `snippet-01` não remove os 3 arquivos da funcionalidade | ampliar a remoção e cobrir na suíte |
| Fixture `full` falha no `SecurityConfig` | caminho/nome antigos no `verify.groovy` | atualizar para `config/authentication/SecurityConfig.java` |
| Fixture `custom-attributes` falha no import | FQN antigo de `AdminCredentials` | atualizar import, path e `package` juntos |
| Resultado estranho no JAR | artefato antigo em cache | build limpo + reinstalação antes da checagem opt-in |
