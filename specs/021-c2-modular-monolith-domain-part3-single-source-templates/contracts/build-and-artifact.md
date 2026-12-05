# Contract: Build do Parcial e Artefato

**Feature**: `021-c2-modular-monolith-domain-part3-single-source-templates`
**Plan**: [../plan.md](../plan.md)
**Research**: [../research.md](../research.md)
**Data model**: [../data-model.md](../data-model.md)

## 1. Módulo e ciclo

O parcial continua sendo um projeto Maven separado:

```text
feature-archetype/
├── pom.xml
├── src/main/groovy/
│   ├── PartialFeatureArchetypePostGenerateComposer.groovy
│   └── DeriveSharedTemplates.groovy
└── src/main/resources/
    ├── META-INF/
    └── archetype-resources/
        └── pom.xml
```

O módulo não é listado como `<module>` no `pom.xml` raiz. O `pom.xml` do parcial não tem `<parent>`. O GAV é `com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT`, com `packaging=maven-archetype`.

## 2. Execuções do build

| Fase | Execução | O que faz |
|---|---|---|
| `generate-resources` | `xml-maven-plugin:transform` | Achata o agregador `archetype-metadata.xml` no descritor. |
| `generate-resources` | `groovy-maven-plugin:execute` (`derive-shared-templates`) | Deriva os 14 modelos para `target/generated-resources/archetype-resources/`. |
| `process-resources` | `maven-resources-plugin:resources` (padrão) | Copia `src/main/resources` e `target/generated-resources` para `target/classes`. |
| `process-resources` | `groovy-maven-plugin:execute` (compositor) | Monta `target/classes/META-INF/archetype-post-generate.groovy`. |
| `package` | empacotador do arquétipo | Produz o JAR com `archetype-resources/` e `META-INF/`. |

A ordem `generate-resources` → `process-resources` → `package` é obrigatória. A derivação precisa rodar antes da cópia de recursos.

## 3. Recursos e exclusões

O `feature-archetype/pom.xml` declara:

```xml
<resources>
  <resource>
    <directory>src/main/resources</directory>
    <excludes>
      <exclude>META-INF/maven/archetype-metadata.xml</exclude>
      <!-- Fase 2: as 14 cópias locais ainda existem, mas não entram no artefato. -->
      <exclude>archetype-resources/src/main/java/__entity_package_name__/__entity_name__.java</exclude>
      <exclude>archetype-resources/src/main/java/__entity_package_name__/__entity_name__Controller.java</exclude>
      <exclude>archetype-resources/src/main/java/__entity_package_name__/__entity_name__Repository.java</exclude>
      <exclude>archetype-resources/src/main/java/__entity_package_name__/__entity_name__Service.java</exclude>
      <exclude>archetype-resources/src/test/java/__entity_package_name__/contract/ContractAttributes.java</exclude>
      <exclude>archetype-resources/src/test/java/__entity_package_name__/contract/ContractJson.java</exclude>
      <exclude>archetype-resources/src/test/java/__entity_package_name__/contract/ContractKeyDiscardTest.java</exclude>
      <exclude>archetype-resources/src/test/java/__entity_package_name__/contract/ContractKeyNormalizationTest.java</exclude>
      <exclude>archetype-resources/src/test/java/__entity_package_name__/contract/ContractKeys.java</exclude>
      <exclude>archetype-resources/src/test/java/__entity_package_name__/contract/ContractNames.java</exclude>
      <exclude>archetype-resources/src/test/java/__entity_package_name__/contract/ContractNavigation.java</exclude>
      <exclude>archetype-resources/src/test/java/__entity_package_name__/contract/EntityFields.java</exclude>
      <exclude>archetype-resources/src/test/java/__entity_package_name__/contract/MalformedContractTest.java</exclude>
      <exclude>archetype-resources/src/test/java/__entity_package_name__/contract/TechnicalIdMappingTest.java</exclude>
    </excludes>
  </resource>
  <resource>
    <directory>${project.build.directory}/generated-resources</directory>
  </resource>
</resources>
```

Regras:

- O POM mínimo (`archetype-resources/pom.xml`) continua em `src/main/resources` e não é excluído.
- Os 14 modelos vêm de `target/generated-resources`.
- As exclusões são temporárias: existem na Fase 2 e são removidas na Fase 5, quando as cópias forem apagadas.
- O diretório gerado é copiado para `target/classes/archetype-resources/`, que é o conteúdo do JAR.
- O `META-INF/maven/archetype-metadata.xml` continua excluído da cópia para não sobrescrever o descritor achatado.

## 4. Conteúdo do artefato

O JAR do parcial deve conter:

```text
META-INF/
├── maven/
│   ├── archetype-metadata.xml            # descritor achatado, sem DOCTYPE
│   └── ...                               # fragmentos de catálogo
└── archetype-post-generate.groovy        # pós-processador composto
archetype-resources/
├── pom.xml                               # POM mínimo
├── src/main/java/__entity_package_name__/
│   ├── __entity_name__.java              # derivada
│   ├── __entity_name__Controller.java    # derivada
│   ├── __entity_name__Repository.java    # derivada
│   └── __entity_name__Service.java       # derivada
└── src/test/java/__entity_package_name__/contract/
    └── ...                               # 10 modelos derivados
```

**Contagens de aceite**:

| Item | Quantidade |
|---|---:|
| Modelos `.java` em `archetype-resources/` | 14 |
| Modelos principais | 4 |
| Modelos de contrato | 10 |
| POM mínimo | 1 |
| Opções declaradas | 9 |
| Filesets declarados | 2 |
| Dependências de teste no POM do artefato | 0 |

## 5. Filesets

Os 2 filesets do parcial continuam apontando para os mesmos caminhos:

| Fileset | Caminho | Conteúdo |
|---|---|---|
| `fileset-19-partial-src-main-java.xml` | `src/main/java/__entity_package_name__/` | 4 modelos principais |
| `fileset-20-partial-src-test-java.xml` | `src/test/java/__entity_package_name__/contract/` | 10 modelos de contrato |

A derivação não muda os filesets; ela muda a origem dos arquivos que eles copiam.

## 6. Leitor do contrato no artefato

O `ContractJson.java` do artefato deve conter:

```java
public static final String CONTRACT_RESOURCE =
        "/" + ContractJson.class.getPackageName().replace('.', '/') + "/contract.json";
```

O recurso resolvido é `src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json`. O local do contrato não muda; apenas a forma de localização passa a ser a do shell.

## 7. Comandos

```bash
# 1) shell (instala e roda as suítes do módulo raiz)
mvn -B clean install "-Darchetype.test.skip=true"

# 2) parcial (deriva, empacota e instala)
mvn -B -f feature-archetype/pom.xml clean install

# 3) cenário combinado (opt-in, depois das duas instalações)
mvn -B test "-Deda.combined=true"

# 4) fixtures do shell
mvn -B clean integration-test

# 5) checagem opt-in do JAR instalado
mvn -B test "-Deda.verify.installed.jar=true"
```

A ordem é obrigatória. A checagem opt-in lê o JAR instalado; ela precisa do passo 2 concluído. O cenário combinado precisa dos passos 1 e 2.

## 8. Aceite

- [ ] `mvn -B -f feature-archetype/pom.xml clean install` passa.
- [ ] O diretório `target/generated-resources/archetype-resources/` contém 14 `.java`.
- [ ] `target/classes/archetype-resources/` contém 14 `.java`.
- [ ] O JAR contém 14 `.java`, o POM mínimo, o descritor e o pós-processador.
- [ ] O JAR não contém as 14 cópias locais.
- [ ] O `ContractJson.java` do JAR usa a forma do shell.
- [ ] A entidade do JAR não tem usuário e senha.
- [ ] O POM do artefato não tem dependência de teste.
- [ ] O shell continua com 35 opções e 18 filesets.
- [ ] O parcial continua com 9 opções e 2 filesets.
- [ ] Nenhuma dependência nova de produção.
- [ ] A saída do shell não muda.

## 9. Fora deste contrato

- Mudar os filesets.
- Mudar o GAV do parcial.
- Transformar o parcial em agregador.
- Adicionar dependência de teste ao módulo parcial.
- Antecipar a Fase 4 do roadmap.
