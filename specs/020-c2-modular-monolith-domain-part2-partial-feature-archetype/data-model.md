# Data Model: Archetype Parcial Standalone — Fase 2

**Feature**: `020-c2-modular-monolith-domain-part2-partial-feature-archetype`  
**Date**: 2026-12-04  
**Plan**: [plan.md](./plan.md)  
**Research**: [research.md](./research.md)

Este documento descreve as “entidades” do gerador parcial. Aqui, “entidade” não é uma tabela de banco: é um conceito do gerador, com nome, dados e invariantes (regras que sempre valem; exemplo: o parcial nunca cria um segundo `pom.xml`). O leitor-alvo é quem está chegando ao projeto e precisa entender o que o parcial manipula antes de ler o código.

## Visão geral

```text
PartialArtifact (o JAR do parcial)
├── PartialDescriptor (partial=true)
│   ├── ReusedOption (9 opções)
│   └── FileSet (2 conjuntos)
├── TemplateModel (14 modelos)
└── PostProcessor (compositor + fragmentos)

GenerationAttempt (uma execução do operador)
├── TargetApplication (o app C2 existente)
├── FeaturePackage (o pacote novo)
├── FeatureContract (o contrato da funcionalidade)
├── GuardResult (o resultado da guarda)
└── CleanupSet (os 14 arquivos + diretórios vazios)

VerificationSuite (as suítes)
└── Fixture (o cenário fixo do parcial)
```

## 1. PartialArtifact

O artefato instalável do parcial.

| Campo | Tipo | Regra |
|---|---|---|
| `groupId` | texto | `com.eda-archetype` |
| `artifactId` | texto | `eda-feature-archetype` |
| `version` | texto | `0.0.1-SNAPSHOT` |
| `packaging` | texto | `maven-archetype` |
| `modulePath` | caminho | `feature-archetype/` |
| `buildCommand` | texto | `mvn -B -f feature-archetype/pom.xml clean install` |
| `hasParent` | booleano | sempre `false` |
| `listedInRootModules` | booleano | sempre `false` |

**Invariantes**:

- O artefato é construído e instalado separadamente do shell.
- O `pom.xml` raiz não lista o parcial como módulo.
- O parcial não declara dependência de produção nem de teste.
- O parcial reutiliza as versões já fixadas no build raiz.

## 2. PartialDescriptor

A configuração do gerador parcial.

| Campo | Tipo | Regra |
|---|---|---|
| `partial` | booleano | sempre `true` |
| `requiredProperties` | lista | exatamente 9 |
| `fileSets` | lista | exatamente 2 (principal e teste) |
| `modules` | lista | vazia; módulos são ignorados no modo parcial |
| `name` | texto | nome do descritor |
| `assembly` | texto | agregador com entidades XML + 9 fragmentos de opção + 2 fragmentos de fileset, achatado por `archetype-metadata-identity.xsl` |

**Invariantes**:

- O descritor é marcado como parcial.
- O descritor empacotado no JAR é o resultado achatado da transformação, sem `DOCTYPE`.
- O conjunto principal está em `src/main/java` e copia `**/*.java`.
- O conjunto de teste está em `src/test/java` e copia `__entity_package_name__/contract/**/*.java`.
- Ambos os conjuntos são `packaged=true` e `filtered=true`.
- Nenhum conjunto copia `pom.xml`, entrada, configuração, rotas compartilhadas ou autenticação.

## 3. ReusedOption

Uma escolha do catálogo do shell que o parcial aceita com o mesmo nome e o mesmo padrão.

| Nome | Tipo | Default | Regex no parcial | Observação |
|---|---|---|---|---|
| `entity_name` | texto | `MyEntity` | `^[A-Z][a-zA-Z0-9_]+$` | nome da entidade |
| `entity_package_name` | texto | `myentity` | `^[a-z][a-z0-9_]*$` | nome simples, sem pontos |
| `enable_custom_entity_attributes` | booleano | `false` | `^(true|false)$` | liga atributos customizados |
| `custom_entity_attributes_list` | lista | `String:name` | regex do shell | `Tipo:nome` separado por vírgula |
| `custom_entity_attribute_imports` | lista | `none` | regex do shell | FQNs dos tipos do projeto |
| `contract_enum_definitions` | lista | `none` | regex do shell | `Tipo:CONSTANTE|CONSTANTE` |
| `contract_nested_type_definitions` | lista | `none` | regex do shell | `Tipo|Campo:Tipo,...` |
| `entity_contract_file_path` | caminho | `none` | `^(none|[^\r\n]*\.json)$` | caminho do contrato de origem |
| `enable_lombok_support` | booleano | `false` | `^(true|false)$` | liga o Lombok |

**Invariantes**:

- Exatamente 9 opções; nenhuma opção nova.
- Nomes, tipos e defaults espelham o shell.
- A única diferença planejada é a regex de `entity_package_name` (sem pontos).
- O partial não declara `enable_folder_src_test_java`, `api_port`, `enable_jwt_authentication` nem qualquer outra opção do shell.
- O shell continua com 35 opções.

## 4. FileSet

Um grupo de arquivos copiado junto.

| Campo | Principal | Teste |
|---|---|---|
| `directory` | `src/main/java` | `src/test/java` |
| `includes` | `**/*.java` | `__entity_package_name__/contract/**/*.java` |
| `packaged` | `true` | `true` |
| `filtered` | `true` | `true` |
| `encoding` | `UTF-8` | `UTF-8` |

**Invariantes**:

- O conjunto principal gera entidade, CRUD e endpoints.
- O conjunto de teste gera os 10 arquivos de contrato e nenhum outro teste.
- Nenhum conjunto gera autenticação.
- Nenhum conjunto gera pasta de configuração dentro da funcionalidade.

## 5. TemplateModel

Um arquivo usado como molde para gerar um arquivo final.

| Grupo | Quantidade | Caminho no parcial | Regra |
|---|---:|---|---|
| Principal | 4 | `archetype-resources/src/main/java/__entity_package_name__/` | cópia do shell, sem autenticação/configuração |
| Contrato idêntico | 9 | `archetype-resources/src/test/java/__entity_package_name__/contract/` | byte a byte igual ao shell |
| Contrato diferente | 1 (`ContractJson.java`) | mesmo caminho | `CONTRACT_RESOURCE = "contract.json"` |

**Invariantes**:

- Exatamente 14 modelos.
- Os 4 principais são `__entity_name__.java`, `__entity_name__Controller.java`, `__entity_name__Repository.java` e `__entity_name__Service.java`.
- Os 10 de contrato são `ContractAttributes.java`, `ContractJson.java`, `ContractKeyDiscardTest.java`, `ContractKeyNormalizationTest.java`, `ContractKeys.java`, `ContractNames.java`, `ContractNavigation.java`, `EntityFields.java`, `MalformedContractTest.java` e `TechnicalIdMappingTest.java`.
- Nenhum modelo principal contém peça de autenticação.
- Nenhum modelo principal cria pasta de configuração.
- O `ContractJson` do parcial não cita o caminho antigo.

## 6. TargetApplication

O app C2 existente que recebe a funcionalidade.

| Campo | Tipo | Regra |
|---|---|---|
| `root` | caminho | `outputDirectory/<artifactId>` se essa pasta tiver `pom.xml`; senão `outputDirectory` se ele tiver `pom.xml`; senão `outputDirectory/<artifactId>` |
| `pom` | arquivo | exatamente 1 `pom.xml` na raiz |
| `entry` | arquivo | exatamente 1 `ApiStarter.java` em `src/main/java` |
| `basePackage` | texto | `package` declarado no `ApiStarter` |
| `testTree` | diretório | `src/test/resources` existe quando a pasta de testes está ligada |

**Invariantes**:

- O app tem 1 descritor de build.
- O app tem 1 entrada.
- O pacote base do `ApiStarter` coincide com o `package` informado.
- O app pode ter uma ou mais funcionalidades; a nova não recria a base.
- O app não é migrado nem alterado fora do pacote novo e do contrato novo.

## 7. FeaturePackage

O pacote novo acrescentado pelo parcial.

| Campo | Tipo | Regra |
|---|---|---|
| `entityName` | texto | `entity_name` |
| `entityPackageName` | texto | `entity_package_name` |
| `package` | texto | `<basePackage>.<entityPackageName>` |
| `folder` | caminho | `src/main/java/<base com barras>/<entityPackageName>/` |
| `route` | texto | `/api/<entityName em minúsculas>s` |
| `mainFiles` | lista | 4 arquivos |
| `contractFiles` | lista | 10 arquivos |
| `contractFolder` | caminho | `src/test/resources/<base com barras>/<entityPackageName>/contract/` |

**Invariantes**:

- Exatamente 1 pacote novo por execução válida.
- O nome da pasta é igual ao `entity_package_name`.
- A rota usa o nome da entidade em minúsculas; no cenário de aceite, Cliente → `/api/clientes` e Produto → `/api/produtos`.
- A funcionalidade não contém pasta de configuração.
- A funcionalidade não contém autenticação.
- A infraestrutura compartilhada não é duplicada.

## 8. FeatureContract

O contrato da funcionalidade.

| Campo | Tipo | Regra |
|---|---|---|
| `sourcePath` | caminho | valor de `entity_contract_file_path` |
| `targetFolder` | caminho | `src/test/resources/<base>/<entityPackageName>/contract/` |
| `targetFile` | arquivo | `contract.json` |
| `persisted` | booleano | `true` quando a origem existe e foi copiada |
| `reader` | texto | `ContractJson` relativo ao pacote (parcial) ou absoluto derivado (shell) |
| `schemaTests` | lista | arquivos emitidos por `generator-04` |

**Invariantes**:

- Cada funcionalidade tem seu próprio contrato.
- O contrato não é compartilhado entre funcionalidades.
- O contrato da funcionalidade anterior nunca é sobrescrito.
- A leitura é relativa ao próprio pacote.
- Sem contrato, o pacote de teste de contrato é removido.
- O local antigo `src/test/resources/contracts/contract.json` não é usado.

## 9. ContractPathDerivation

A regra única que calcula a pasta do contrato.

| Entrada | Tipo | Regra |
|---|---|---|
| `root` | caminho | `src/test/resources` (persistência e leitura do JSON) ou `src/test/java` (testes de esquema e retenção) |
| `basePackage` | texto | `package` da aplicação |
| `entityFolder` | texto | `entity_package_name`; pontos viram barras |

| Saída | Tipo | Regra |
|---|---|---|
| `contractFolder` | caminho | `root/<base com barras>/<entityFolder com barras>/contract` |
| `contractFile` | arquivo | `contractFolder/contract.json`, quando `root` é `src/test/resources` |

**Invariantes**:

- Persistência, testes de esquema e retenção usam a mesma função e o mesmo sufixo `<base>/<entity>/contract`.
- A raiz varia por consumidor: recursos para o JSON, Java para os arquivos de teste.
- Nenhum consumidor monta o caminho à mão.
- Nenhum caminho fixo ou duplicado.
- Mudar o pacote muda os três consumidores juntos.

## 10. PostProcessor

O programa que ajusta a aplicação depois da cópia.

| Campo | Tipo | Regra |
|---|---|---|
| `composer` | arquivo | `PartialFeatureArchetypePostGenerateComposer.groovy` |
| `bodyFragments` | lista | `body-01` a `body-08`, `body-11` a `body-14` |
| `variables` | lista | 6 bindings (`variables-13`, `-14`, `-17`, `-18`, `-19`, `-20`) |
| `generators` | lista | `generator-01` a `generator-04` |
| `snippets` | lista | `snippet-20` |
| `rootRule` | texto | `outputDirectory/<artifactId>` se essa pasta tiver `pom.xml`; senão `outputDirectory` se ele tiver `pom.xml`; senão `outputDirectory/<artifactId>` |
| `logControl` | texto | `partialPostGenerateLogEnabled()` via `eda.feature.post.generate.log` |

**Invariantes**:

- O compositor valida marcadores `// <ARQUIVO-GROOVY>` e imports.
- O pós-processador não lê opção fora das 9 + `package`.
- O log não é uma opção do catálogo.
- A guarda roda antes dos geradores.
- A raiz não é uma pasta sentinela.

## 11. GenerationAttempt

Uma execução do operador.

| Campo | Tipo | Regra |
|---|---|---|
| `invocation` | texto | comando `mvn archetype:generate` |
| `sentinel` | texto | `__eda_partial_sentinel__` |
| `outputDirectory` | caminho | raiz da aplicação |
| `package` | texto | pacote base informado |
| `options` | mapa | as 9 opções |
| `copiedFiles` | lista | 14 arquivos |
| `guardResult` | `GuardResult` | resultado da guarda |
| `outcome` | texto | `accepted`, `failed-cleanup` ou `failed-plugin` |

**Transições**:

```text
requested
  → copied (plugin copiou os 14 arquivos)
  → validated (guarda leu entrada, pacote e pasta de testes)
      → accepted (segue para geradores)
      → failed-cleanup (remove 14 + diretórios vazios e lança exceção)
  → failed-plugin (plugin recusou sobrescrever ou falhou antes do pós-processador)
```

**Invariantes**:

- O sentinela nunca vira pasta.
- Uma execução válida gera exatamente 1 pacote.
- Uma execução inválida falha com mensagem clara.
- A limpeza remove apenas os 14 arquivos gerados e diretórios vazios.
- Arquivos pré-existentes não são apagados.

## 12. GuardResult

O resultado da guarda de pacote.

| Campo | Tipo | Regra |
|---|---|---|
| `entryFound` | booleano | exatamente 1 `ApiStarter.java` |
| `entryPackage` | texto | `package` lido do `ApiStarter` |
| `expectedPackage` | texto | `package` informado |
| `packageMatches` | booleano | `entryPackage == expectedPackage` |
| `testTreePresent` | booleano | `src/test/resources` existe |
| `entityPackageValid` | booleano | `^[a-z][a-z0-9_]*$` |
| `message` | texto | regra, caminho e ação esperada |

**Invariantes**:

- Entrada ausente ou duplicada falha.
- Pacote divergente falha.
- Pasta de testes ausente falha.
- Nome de pacote inválido falha.
- Toda falha usa a mesma limpeza segura.

## 13. CleanupSet

A lista fechada do que a guarda pode remover.

| Grupo | Quantidade | Caminhos |
|---|---:|---|
| Principais | 4 | `<root>/src/main/java/<base>/<entity>/<Entity>.java`, `...Controller.java`, `...Repository.java`, `...Service.java` |
| Contrato | 10 | `<root>/src/test/java/<base>/<entity>/contract/<10 nomes>.java` |
| Diretórios | variável | `<entity>/contract`, `<entity>`, diretórios vazios acima até `src/main/java` e, se ficar vazia, `src/test/java` |

**Invariantes**:

- A lista é fechada; nenhum caminho fora dela é removido.
- Só remove arquivos que o parcial acabou de gerar.
- Só remove diretórios vazios.
- Nunca remove `src/main/java`. Remove `src/test/java` somente se ela ficar vazia.
- Nunca remove arquivo pré-existente.

## 14. VerificationSuite

Uma suíte automática do parcial.

| Campo | Tipo | Regra |
|---|---|---|
| `name` | texto | nome do arquivo `.groovy` |
| `category` | texto | definição, acionamento, montagem, comportamento, modelos ou combinado |
| `location` | caminho | `src/test/archetype-post-generate/` |
| `registered` | booleano | presente no runner |
| `usesHarness` | booleano | usa `PartialHarness` quando precisa montar a árvore |

**Invariantes**:

- As suítes ficam no módulo raiz.
- O módulo parcial não declara dependência de teste.
- Toda suíte nova é registrada no runner.
- Nenhuma contagem de verificações é publicada no README.

## 15. Fixture

Um cenário fixo do parcial.

| Campo | Tipo | Regra |
|---|---|---|
| `name` | texto | `partial-feature` |
| `location` | caminho | `src/test/resources/partial/partial-feature/` |
| `properties` | arquivo | `scenario.properties` com as 9 opções |
| `contract` | arquivo | `sample-contract.json` usado como origem do contrato |
| `expectedTree` | arquivo | `expected-tree.txt` com caminhos e contagens |
| `app` | `TargetApplication` | app temporário gerado pelo harness |
| `expectedPackages` | número | 1 pacote novo |
| `expectedContracts` | número | 1 contrato no pacote novo |

**Invariantes**:

- A fixture tem contagens esperadas explícitas.
- A fixture não depende de artefato em cache; a instalação limpa vem antes.
- A fixture não publica contagem no README.

## Invariantes globais

1. O parcial nunca cria aplicação, `pom.xml`, entrada, configuração, rotas compartilhadas ou autenticação.
2. O parcial nunca cria opção nova.
3. O shell continua com 35 opções e 18 conjuntos.
4. O parcial tem 9 opções e 2 conjuntos.
5. O contrato tem um local por funcionalidade.
6. O caminho do contrato tem uma única derivação.
7. A guarda remove apenas o que o parcial gerou.
8. A documentação histórica não é alterada.
9. Projetos já gerados não são migrados.
10. As Fases 3 e 4 do roadmap não são antecipadas.

## Resumo de contagens

| Item | Quantidade |
|---|---:|
| Opções do parcial | 9 |
| Conjuntos do parcial | 2 |
| Modelos principais | 4 |
| Modelos de contrato | 10 |
| Modelos totais | 14 |
| Contratos idênticos ao shell | 9 |
| Contratos diferentes | 1 (`ContractJson`) |
| Arquivos removidos pela guarda | 14 |
| Opções do shell | 35 |
| Conjuntos do shell | 18 |
| Cenários fixos existentes | 26 |
