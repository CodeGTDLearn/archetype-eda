# Data Model: Cópia seletiva do módulo filho guiada por política declarada

## Visão geral

A feature não introduz banco de dados nem estado persistido novo. O modelo descreve a política declarada e os alvos da cópia seletiva, que já existem no fluxo do módulo filho.

## Entidades

### ExclusionPolicy

| Campo | Tipo | Regra |
|---|---|---|
| `patterns` | lista de `ExclusionPattern` | exatamente nove padrões; nenhum `config/**` |
| `anchor` | caminho | raiz do sandbox do módulo filho |
| `source` | arquivo | `body-15-module-child-inclusions.groovy` |

### ExclusionPattern

| Campo | Tipo | Regra |
|---|---|---|
| `glob` | texto | padrão glob válido, relativo à raiz do sandbox |
| `category` | enum | `build`, `starter`, `test-resource-identity` ou `contract` |
| `description` | texto | explica o que o padrão mantém fora |

Os nove padrões são:

| # | Glob | Categoria |
|---|---|---|
| 1 | `pom.xml` | build |
| 2 | `**/ApiStarter.java` | starter |
| 3 | `src/test/resources/application.properties` | test-resource-identity |
| 4 | `src/test/resources/application.yml` | test-resource-identity |
| 5 | `src/test/resources/application.yaml` | test-resource-identity |
| 6 | `src/test/resources/banner.txt` | test-resource-identity |
| 7 | `src/test/resources/logback.xml` | test-resource-identity |
| 8 | `src/test/resources/logback-spring.xml` | test-resource-identity |
| 9 | `src/test/resources/contracts/**` | contract |

### CopyTarget

| Campo | Tipo | Regra |
|---|---|---|
| `name` | enum | `domain`, `test-java`, `test-resources` ou `contract` |
| `sourceRoot` | caminho | pasta correspondente no sandbox |
| `targetRoot` | caminho | pasta correspondente no projeto pai |
| `policyApplied` | booleano | verdadeiro para `domain`, `test-java` e `test-resources`; falso para `contract` |

### ChildModule

| Campo | Tipo | Regra |
|---|---|---|
| `domainFolder` | texto | vem de `entity_package_name` |
| `sandbox` | caminho | raiz do módulo filho no sandbox |
| `parent` | caminho | raiz do projeto pai |

### Sandbox

| Campo | Tipo | Regra |
|---|---|---|
| `path` | caminho | pasta temporária com prefixo `archetype-sandbox-` |
| `lock` | caminho | `.archetype-domain-child.lock` no pai |
| `journal` | caminho | `.archetype-domain-child.journal` no pai |

### Contract

| Campo | Tipo | Regra |
|---|---|---|
| `source` | caminho | `src/test/resources/contracts/contract.json` no sandbox |
| `target` | caminho | `src/test/resources/contracts/<domínio>/contract.json` no pai |
| `packageRewrite` | booleano | verdadeiro; o campo `package` é reescrito |

### IdentityResource

| Campo | Tipo | Regra |
|---|---|---|
| `names` | lista | `application.properties`, `application.yml`, `application.yaml`, `banner.txt`, `logback.xml`, `logback-spring.xml` |
| `scope` | texto | apenas o nível raiz de `src/test/resources` |

## Regras de validação

- A política tem exatamente nove padrões; `config/**` não pode existir.
- Cada padrão é um glob válido e é avaliado contra o caminho relativo à raiz do sandbox.
- `ApiStarter.java` é excluído em qualquer nível do domínio.
- A pasta `config/` do domínio, suas subpastas e seus testes são copiados.
- Os recursos de identidade são excluídos apenas no nível raiz de `src/test/resources`; subpastas continuam copiadas.
- O contrato é copiado pelo passo próprio, fora da política; a exclusão de `contracts/**` não o bloqueia.
- Os destinos de cópia continuam os mesmos: domínio, testes Java, recursos de teste e contrato namespaced.
- Hash, lock, journal e rollback permanecem com o comportamento atual.

## Transições de estado

O ciclo da cópia não muda:

1. Descobrir o projeto pai.
2. Validar o sandbox.
3. Adquirir o lock.
4. Abrir o journal.
5. Copiar os alvos (aplicando a política).
6. Reescrever pacotes e contrato.
7. Verificar o hash.
8. Limpar o sandbox e liberar o lock.

Em qualquer falha, o rollback desfaz o que foi criado. A política atua apenas no passo 5.

## Relacionamentos

- `ChildModule` tem um `Sandbox`.
- `ChildModule` tem um ou mais `CopyTarget`.
- `ExclusionPolicy` tem nove `ExclusionPattern`.
- `Contract` é um `CopyTarget` com `policyApplied = false`.
- `IdentityResource` pertence ao escopo de `test-resources`.

## Fora do modelo

- Não há tabela, banco, fila ou cache novo.
- Não há estado persistido entre execuções além do lock e do journal existentes.
