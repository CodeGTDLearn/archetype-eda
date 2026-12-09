# Quickstart: Remoção do Mecanismo de Autenticação JWT do Archetype

**Feature**: `024-remover-mecanismo-autenticacao-jwt`
**Spec**: [spec.md](./spec.md)
**Plan**: [plan.md](./plan.md)
**Contract**: [contracts/removal-contract.md](./contracts/removal-contract.md)

## Pré-requisitos

- JDK 21 disponível.
- Maven 3.9.x disponível.
- Executar a partir da raiz do repositório `archetype-v2-eda`.
- O build usa PowerShell no Windows; os comandos abaixo são portáveis.

## Cenário 1 — Catálogo sem JWT

**Objetivo**: provar que o catálogo tem 34 flags e 17 filesets, sem a flag de JWT.

```powershell
mvn -B clean process-resources
```

**Esperado**:
- 34 arquivos em `src/main/resources/META-INF/maven/archetype_metadata_required_properties`.
- 17 arquivos em `src/main/resources/META-INF/maven/archetype_metadata_filesets`.
- Nenhum arquivo ou entidade de catálogo cita `enable_jwt_authentication`.

## Cenário 2 — Módulo gerado sem JWT

**Objetivo**: gerar um módulo com a fixture `full` e inspecionar a árvore.

```powershell
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B clean integration-test
```

**Esperado**:
- A fixture `full` passa sem JWT.
- O módulo gerado não contém `config/authentication/`.
- O módulo gerado não contém `security/appJwt.key` nem `security/appJwt.pub`.
- O módulo gerado não contém configuração `jwt.*` nem dependências de segurança.
- `AdminCredentials` e `admin_credentials.*` continuam presentes.

## Cenário 3 — Pós-processador sem JWT

**Objetivo**: provar que o script composto não contém os fragmentos de JWT.

```powershell
mvn -B clean process-resources
```

**Esperado**:
- O script `target/classes/META-INF/archetype-post-generate.groovy` é válido.
- O script contém 61 marcadores de fragmento.
- O script não contém `BODY-09`, `VARIABLES-03` nem `SNIPPET-01`.

## Cenário 4 — Malha de testes

**Objetivo**: provar que a malha tem 45 suítes e 26 fixtures.

```powershell
mvn -B clean test
```

**Esperado**:
- 45 suítes passam.
- A suíte `SnippetAuthenticationTest` não existe.
- A matriz de fixtures tem 26 cenários.
- `full` não contém JWT.

## Cenário 5 — Documentação e procedimento

**Objetivo**: provar que a documentação e o procedimento refletem o estado final.

```powershell
mvn -B clean test
```

**Esperado**:
- `ReadmeConsistencyTest` passa.
- `ProcedureContractTest` passa.
- O README publica 34 flags, 17 filesets e 61 fragmentos.
- O procedimento mantém 29 arquivos.
- O exemplo de contrato usa apenas flags existentes.

## Cenário 6 — JAR instalado e ausência de JWT

**Objetivo**: provar o artefato instalado e a ausência de JWT.

```powershell
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B test "-Deda.verify.installed.jar=true"
```

**Esperado**:
- O JAR instalado não contém os artefatos de JWT.
- A checagem opt-in passa.
- A busca por termos de JWT no escopo atual não retorna referência operacional.

## Cenário 7 — Flag removida

**Objetivo**: provar que a flag antiga não reativa o JWT.

```powershell
mvn -B clean install "-Darchetype.test.skip=true"
mvn archetype:generate `
  -DarchetypeGroupId=com.eda-archetype `
  -DarchetypeArtifactId=eda-archetype `
  -DarchetypeVersion=0.0.1-SNAPSHOT `
  -DgroupId=it.pkg `
  -DartifactId=no-jwt `
  -Dversion=0.1-SNAPSHOT `
  -Dpackage=it.pkg `
  -Dentity_name=MyEntity `
  -Dentity_package_name=myentity `
  -Denable_jwt_authentication=true `
  "-DoutputDirectory=C:/Temp/eda-no-jwt"
```

**Esperado**:
- A geração conclui.
- O módulo em `C:/Temp/eda-no-jwt/no-jwt` não contém JWT.
- A flag é ignorada.

## Limpeza

- O destino do Cenário 7 fica fora da árvore do repositório.
- Não é necessário limpar `target/` para validar; cada comando usa `clean` quando indicado.
