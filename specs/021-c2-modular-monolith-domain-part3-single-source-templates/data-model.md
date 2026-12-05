# Data Model: Fonte Única dos Modelos entre Shell e Parcial

**Feature**: `021-c2-modular-monolith-domain-part3-single-source-templates`
**Date**: 2026-12-05
**Plan**: [plan.md](./plan.md)
**Research**: [research.md](./research.md)

## Visão geral

O modelo de dados desta feature descreve os 14 modelos compartilhados, a regra que os deriva, a entidade transformada, o artefato do parcial, o leitor do contrato, o arnês, os portões, a guarda, a documentação e o catálogo. Não há banco de dados: todas as entidades são arquivos, diretórios, entradas de POM, registros de suíte ou valores de teste.

A cadeia principal é:

```text
origem do shell
  → derivação (13 cópias + 1 transformação)
  → diretório derivado
  → artefato do parcial (JAR)
  → geração do parcial
  → aplicação gerada
```

## Entidades

### SharedModel (modelo compartilhado)

Representa cada um dos 14 modelos que o parcial usa.

| Campo | Tipo | Descrição |
|---|---|---|
| `relativePath` | texto | Caminho relativo dentro de `archetype-resources/`. |
| `group` | enum | `MAIN` (4 principais) ou `CONTRACT` (10 de contrato). |
| `transform` | enum | `COPY` (13) ou `ENTITY` (1). |
| `sourceBytes` | bytes | Conteúdo do modelo na origem do shell. |
| `derivedBytes` | bytes | Conteúdo depois da derivação. |
| `identicalToShell` | booleano | `true` para os 13; `false` para a entidade. |

**Tabela dos 14 modelos**:

| Grupo | Caminho relativo | Transformação |
|---|---|---|
| Principal | `src/main/java/__entity_package_name__/__entity_name__.java` | `ENTITY` |
| Principal | `src/main/java/__entity_package_name__/__entity_name__Controller.java` | `COPY` |
| Principal | `src/main/java/__entity_package_name__/__entity_name__Repository.java` | `COPY` |
| Principal | `src/main/java/__entity_package_name__/__entity_name__Service.java` | `COPY` |
| Contrato | `src/test/java/__entity_package_name__/contract/ContractAttributes.java` | `COPY` |
| Contrato | `src/test/java/__entity_package_name__/contract/ContractJson.java` | `COPY` |
| Contrato | `src/test/java/__entity_package_name__/contract/ContractKeyDiscardTest.java` | `COPY` |
| Contrato | `src/test/java/__entity_package_name__/contract/ContractKeyNormalizationTest.java` | `COPY` |
| Contrato | `src/test/java/__entity_package_name__/contract/ContractKeys.java` | `COPY` |
| Contrato | `src/test/java/__entity_package_name__/contract/ContractNames.java` | `COPY` |
| Contrato | `src/test/java/__entity_package_name__/contract/ContractNavigation.java` | `COPY` |
| Contrato | `src/test/java/__entity_package_name__/contract/EntityFields.java` | `COPY` |
| Contrato | `src/test/java/__entity_package_name__/contract/MalformedContractTest.java` | `COPY` |
| Contrato | `src/test/java/__entity_package_name__/contract/TechnicalIdMappingTest.java` | `COPY` |

**Regras de validação**:

- São exatamente 14 modelos; 4 principais e 10 de contrato.
- 13 têm `identicalToShell = true`; a entidade tem `identicalToShell = false`.
- Nenhum caminho fora da lista é copiado ou transformado.
- O `ContractJson.java` é `COPY`; ele fica idêntico ao shell e usa a forma absoluta.

**Relações**:

- `SharedModel` pertence a `DerivationContract`.
- `SharedModel` é consumido por `PartialArtifact` e por `TestHarnessView`.

### DerivationContract (contrato de transformação)

Representa a regra fixa que deriva os 14 modelos.

| Campo | Tipo | Descrição |
|---|---|---|
| `shellRoot` | diretório | Árvore `src/main/resources/archetype-resources/` do shell. |
| `outputRoot` | diretório | `target/generated-resources/` do parcial. |
| `models` | lista de `SharedModel` | Os 14 modelos. |
| `requiredMarkers` | lista de texto | Marcadores que devem ocorrer exatamente uma vez na entidade. |
| `finalLineEnding` | texto | `CRLF` para a entidade derivada. |
| `deterministic` | booleano | `true`; a mesma origem produz o mesmo resultado. |

**Marcadores obrigatórios da entidade**:

1. `#if(${enable_lombok_support} == "false" && ${enable_custom_entity_attributes} == "true")`
2. `#if(${enable_custom_entity_attributes} == "false")` (início do bloco de autenticação)
3. `## uses de standard attributes / accessors + mutators: id, username and password`
4. O `#end` final do bloco de acessórios padrão

**Regras de validação**:

- A origem existe e contém os 14 modelos.
- Cada marcador ocorre exatamente uma vez.
- A saída é limpa antes de escrever.
- A ordem de escrita é fixa.
- Nenhum arquivo é escrito na origem do shell.
- O resultado é determinístico: duas execuções produzem os mesmos bytes.

**Falhas**:

- Origem ausente: falha com o caminho examinado e a ordem shell → parcial.
- Modelo ausente: falha com o caminho do modelo.
- Marcador ausente ou duplicado: falha com o nome do marcador e a ação esperada.
- Saída não gravável: falha com o caminho e a ação esperada.

### DerivedEntity (entidade derivada)

Representa a entidade transformada.

| Campo | Tipo | Descrição |
|---|---|---|
| `source` | arquivo | Entidade do shell. |
| `output` | arquivo | Entidade derivada. |
| `removedBlocks` | lista | Os dois blocos de autenticação removidos. |
| `rewrittenGuard` | texto | `#if(${enable_lombok_support} == "false")`. |
| `endsWithCrlf` | booleano | `true`. |
| `sameAsCurrentPartial` | booleano | `true` (prova de regressão da Fase 1). |
| `golden` | arquivo | `src/test/resources/partial/single-source/entity-expected.java` (Fase 5). |

**Invariantes**:

- Não contém `private String username;`.
- Não contém `private String password;`.
- Não contém o construtor `public ${entity_name}(Long ${id_field}, String username, String password)`.
- Não contém `getUsername`, `setUsername`, `getPassword` nem `setPassword`.
- Contém a condição `#if(${enable_lombok_support} == "false")`.
- Termina com exatamente um CRLF.
- É byte a byte igual ao golden na Fase 5.

### PartialArtifact (artefato do parcial)

Representa o JAR do parcial.

| Campo | Tipo | Descrição |
|---|---|---|
| `gav` | texto | `com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT`. |
| `packaging` | texto | `maven-archetype`. |
| `models` | lista | 14 modelos derivados. |
| `minimalPom` | arquivo | `archetype-resources/pom.xml`. |
| `descriptor` | arquivo | `META-INF/maven/archetype-metadata.xml`. |
| `postProcessor` | arquivo | `META-INF/archetype-post-generate.groovy`. |
| `partial` | booleano | `true`. |
| `options` | número | 9. |
| `filesets` | número | 2. |

**Regras de validação**:

- O JAR contém 14 arquivos `.java` em `archetype-resources/`.
- O JAR contém o POM mínimo.
- O JAR contém o descritor achatado, sem `DOCTYPE`.
- O JAR contém o pós-processador composto.
- O JAR não contém dependência de teste.
- A entidade do JAR não tem usuário e senha.
- O `ContractJson.java` do JAR usa a forma do shell.
- O JAR não depende das 14 cópias locais.

### ContractReader (leitor do contrato)

Representa o `ContractJson.java`.

| Campo | Tipo | Descrição |
|---|---|---|
| `className` | texto | `ContractJson`. |
| `resourceExpression` | texto | `"/" + ContractJson.class.getPackageName().replace('.', '/') + "/contract.json"`. |
| `resolvedResource` | caminho | `src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json`. |
| `identicalToShell` | booleano | `true`. |
| `sameResourceAsBefore` | booleano | `true`. |

**Regras de validação**:

- A expressão é a do shell.
- O recurso resolvido é o mesmo local que o `generator-03` grava e o `generator-04` lê.
- O arquivo é byte a byte igual ao do shell.
- Nenhum projeto já gerado é migrado.

### TestHarnessView (visão do arnês)

Representa o acesso do arnês aos modelos derivados e aos recursos próprios.

| Campo | Tipo | Descrição |
|---|---|---|
| `derivedRoot` | diretório | Raiz derivada em cache. |
| `derivedTemplate` | função | Devolve um arquivo da raiz derivada. |
| `partialResource` | função | Devolve um recurso próprio do parcial, como o POM mínimo. |
| `template` | função | Compatibilidade com a origem até a Fase 4. |
| `cached` | booleano | `true`; a derivação roda uma vez por instância. |

**Regras de validação**:

- `derivedTemplate` devolve a entidade transformada e o `ContractJson` na forma do shell.
- `partialResource("pom.xml")` devolve o POM mínimo.
- A visão derivada não lê as cópias locais.
- O diretório temporário é removido no fim da JVM.

### ModelGate (portão de modelos)

Representa o `PartialTemplatesTest` e o `PartialModuleDefinitionTest`.

| Campo | Tipo | Descrição |
|---|---|---|
| `name` | texto | Nome da suíte. |
| `readsDerived` | booleano | `true` depois da Fase 4. |
| `modelCount` | número | 14. |
| `behaviorChecks` | lista | Verificações de comportamento preservadas. |
| `identityChecks` | lista | 13 idênticos, 1 transformado. |
| `optInJar` | booleano | `true` no portão de definição. |

**Regras de validação**:

- Lê a fonte derivada, não as cópias locais.
- O `ContractJson` é afirmado na forma do shell.
- A entidade é afirmada sem usuário e senha.
- As verificações de comportamento continuam ativas.
- Nenhuma verificação é removida para acomodar a mudança.
- A verificação opt-in do JAR continua passando.

### DivergenceGuard (guarda de divergência)

Representa o `PartialSingleSourceGuardTest`.

| Campo | Tipo | Descrição |
|---|---|---|
| `partialSource` | diretório | `feature-archetype/src/main/resources/archetype-resources/`. |
| `shellRoot` | diretório | Origem do shell. |
| `derivedRoot` | diretório | Saída derivada temporária. |
| `treeOverride` | texto | `eda.single.source.tree`, opcional; inspeciona uma árvore alternativa. |
| `copyCount` | número | 0 na árvore final; 14 na árvore anterior. |
| `derivedCount` | número | 14. |
| `identicalCount` | número | 13. |
| `entityMatchesGolden` | booleano | `true`. |
| `contractJsonMatchesShell` | booleano | `true`. |
| `syntheticViolations` | lista | Cópia, divergência e transformação extra. |

**Regras de validação**:

- Falha se uma cópia local voltar.
- Falha se um dos 13 divergir do shell.
- Falha se uma transformação extra aparecer na entidade.
- Falha se a entidade não bater com o golden.
- Falha se o `ContractJson` não for o do shell.
- Passa na árvore final com 0 cópias e 14 derivados.
- Falha na árvore anterior com 14 cópias.

### DocumentationRule (regra de documentação)

Representa o que o README pode e não pode dizer.

| Campo | Tipo | Descrição |
|---|---|---|
| `allowedTerms` | lista | `fonte única de modelos`. |
| `forbiddenTerms` | lista | `Fase 3`, `Fase 4`, `oráculo de paridade`. |
| `section` | texto | `Archetype Parcial`. |
| `historicalDocsUntouched` | booleano | `true`. |

**Regras de validação**:

- O termo "fonte única de modelos" é permitido.
- "Fase 3", "Fase 4" e "oráculo de paridade" continuam proibidos.
- A seção `Archetype Parcial` documenta a origem, a transformação, a ausência de cópias e a guarda.
- A documentação histórica não muda.

### CatalogInvariant (invariante de catálogo)

Representa os números que não podem mudar.

| Campo | Tipo | Descrição |
|---|---|---|
| `shellOptions` | número | 35. |
| `shellFilesets` | número | 18. |
| `partialOptions` | número | 9. |
| `partialFilesets` | número | 2. |
| `newOptions` | número | 0. |
| `newRuntimeDependencies` | número | 0. |

**Regras de validação**:

- O shell mantém 35 opções e 18 filesets.
- O parcial mantém 9 opções e 2 filesets.
- Nenhuma opção nova é criada.
- Nenhuma dependência nova de produção é adicionada.
- A saída do shell permanece inalterada.

### AcceptanceGate (portão de aceite)

Representa os comandos que precisam ficar verdes.

| Campo | Tipo | Descrição |
|---|---|---|
| `rootTest` | comando | `mvn -B clean test`. |
| `shellInstall` | comando | `mvn -B clean install "-Darchetype.test.skip=true"`. |
| `partialInstall` | comando | `mvn -B -f feature-archetype/pom.xml clean install`. |
| `combined` | comando | `mvn -B test "-Deda.combined=true"`. |
| `fixtures` | comando | `mvn -B clean integration-test`. |
| `installedJar` | comando | `mvn -B test "-Deda.verify.installed.jar=true"`. |

**Regras de validação**:

- Todos os comandos ficam verdes.
- A ordem shell → parcial é respeitada.
- A instalação limpa é confirmada antes de culpar o código.
- A checagem opt-in roda depois da instalação do parcial.

### RoadmapPhase (fase do roadmap)

Representa o recorte deste ciclo.

| Campo | Tipo | Descrição |
|---|---|---|
| `macroPhase` | texto | Fase 3 do roadmap. |
| `internalPhases` | número | 7. |
| `outOfScope` | lista | Fase 4 do roadmap, C1, múltiplas funcionalidades, autenticação compartilhada, POM único, comparação byte a byte das saídas, migração, documentação histórica. |
| `approval` | texto | Mantenedor único aprova. |

**Regras de validação**:

- As 7 fases internas são executadas na ordem.
- A Fase 4 do roadmap e as demais fases macro ficam fora.
- A aprovação é do mantenedor único.
- Nenhuma fase futura vaza para uma fase anterior.

## Transições de estado

### Derivação

| Estado | Evento | Próximo estado | Condição |
|---|---|---|---|
| `SOURCE_READY` | validar origem | `SOURCE_VALID` | Os 14 modelos existem. |
| `SOURCE_VALID` | validar marcadores | `CONTRACT_VALID` | Cada marcador ocorre exatamente uma vez. |
| `CONTRACT_VALID` | limpar saída | `OUTPUT_CLEAN` | A saída pode ser limpa. |
| `OUTPUT_CLEAN` | copiar 13 | `COPIED` | Cópia byte a byte concluída. |
| `COPIED` | transformar entidade | `TRANSFORMED` | A entidade termina com CRLF e não tem autenticação. |
| `TRANSFORMED` | gravar 14 | `DERIVED` | Os 14 arquivos existem. |
| Qualquer estado | falha | `FAILED` | Mensagem clara com regra, caminho e ação. |

### Artefato

| Estado | Evento | Próximo estado | Condição |
|---|---|---|---|
| `DERIVED` | copiar recursos | `RESOURCES_COPIED` | O diretório gerado vira `target/classes/archetype-resources/`. |
| `RESOURCES_COPIED` | empacotar | `PACKAGED` | O JAR contém 14 modelos, POM mínimo, descritor e pós-processador. |
| `PACKAGED` | instalar | `INSTALLED` | O JAR está no repositório local. |
| `INSTALLED` | verificar opt-in | `VERIFIED` | O JAR instalado tem 14 modelos e a entidade normalizada. |

### Guarda

| Estado | Evento | Próximo estado | Condição |
|---|---|---|---|
| `PRE_REMOVAL` | rodar guarda | `FAIL_EXPECTED` | 14 cópias locais encontradas. |
| `POST_REMOVAL` | rodar guarda | `PASS_EXPECTED` | 0 cópias, 14 derivados, 13 idênticos, entidade no golden. |
| `POST_REMOVAL` | recolocar cópia | `FAIL_EXPECTED` | A cópia é detectada. |
| `POST_REMOVAL` | transformação extra | `FAIL_EXPECTED` | A transformação extra é detectada. |
| `POST_REMOVAL` | remover marcador | `FAIL_EXPECTED` | A derivação falha. |

## Invariantes globais

1. São exatamente 14 modelos; 4 principais e 10 de contrato.
2. 13 modelos são byte a byte idênticos ao shell; a entidade é a única transformada.
3. O `ContractJson.java` é idêntico ao shell e resolve o mesmo recurso.
4. A entidade derivada não tem usuário, senha, construtor de três argumentos nem acessórios de usuário e senha.
5. A entidade derivada termina com CRLF.
6. A árvore final do parcial tem 0 cópias locais dos 14 modelos.
7. O artefato do parcial tem 14 modelos derivados.
8. O catálogo do shell tem 35 opções e 18 filesets; o do parcial tem 9 opções e 2 filesets.
9. Nenhuma opção nova e nenhuma dependência nova de produção.
10. Nenhum projeto já gerado é migrado.
11. A saída do shell permanece inalterada.
12. A documentação histórica permanece inalterada.
13. A guarda é de fonte e de modelos, não uma comparação byte a byte das saídas geradas.
14. A aprovação é do mantenedor único.
