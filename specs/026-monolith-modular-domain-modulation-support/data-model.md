# Data Model: Modulação de Domínio com moduleType

## Visão geral

O modelo descreve o que o archetype precisa saber para gerar um módulo raiz ou entregar um domínio filho com segurança. As entidades abaixo são conceituais: elas orientam o catálogo, os fragmentos do pós-processador, os contratos e os testes. Não há banco de dados.

```text
Flag moduleType 1 ─────────────── 1 Módulo gerado
Módulo gerado 0..1 ─────────────── 1 Projeto pai        (somente domain-child)
Módulo gerado 1 ────────────────── 1 Sandbox            (somente domain-child)
Sandbox 1 ──────────────────────── 1 Contrato
Execução protegida 1 ───────────── 1 Lock
Execução protegida 1 ───────────── 1 Journal
Execução protegida 1 ───────────── 1 Relatório final
Procedimento empacotado 1 ──────── 29 arquivos
```

## 1. Flag `moduleType`

| Campo | Tipo | Regra | Origem |
|---|---|---|---|
| `key` | texto | `moduleType` | FR-001 |
| `alias` | texto | `module_type` no arquivo e no fragmento interno | Spec, Assumptions |
| `file` | texto | `property-37-module_type.xml` | Convenção |
| `default` | texto | `domain-root` | FR-001 |
| `values` | lista | `domain-root`, `domain-child`, `maven-root`, `maven-child`, `microservice-root`, `microservice-child` | FR-001 |
| `implemented` | lista | `domain-root`, `domain-child` | FR-002 |
| `reserved` | lista | `maven-root`, `maven-child`, `microservice-root`, `microservice-child` | FR-002 |
| `regex` | texto | `^(domain-root|domain-child|maven-root|maven-child|microservice-root|microservice-child)$` | FR-001 |
| `semanticValidation` | texto | handler e procedimento | Spec, Assumptions |

Regras:

- O valor ausente ou vazio assume `domain-root`.
- Um valor reservado aborta com `ERRO [<valor>] MOD-10`.
- Um valor fora da lista aborta com `ERRO [<valor>] MOD-11` e lista os permitidos.
- O regex do catálogo não decide semântica; ele só impede um valor sintaticamente estranho.

## 2. Módulo gerado

| Campo | Tipo | Regra | Origem |
|---|---|---|---|
| `moduleType` | texto | um dos seis valores | FR-001 |
| `groupId` | texto | coordenada do módulo | FR-010 |
| `artifactId` | texto | coordenada do módulo | FR-010 |
| `version` | texto | coordenada do módulo | FR-010 |
| `package` | texto | pacote base | FR-003 |
| `entityName` | texto | nome da entidade | Catálogo |
| `entityPackageName` | texto | nome da pasta do domínio | FR-012 |
| `parent` | referência | obrigatório no `domain-child` | FR-010 |
| `sandbox` | referência | obrigatório no `domain-child` | FR-004 |
| `targets` | lista | alvos da cópia | FR-004 |

Regras:

- `domain-root` declara `<edaModuleType>domain-root</edaModuleType>` e varre o pacote base na classe de inicialização.
- `domain-child` não copia `pom.xml`, `ApiStarter.java` nem `config/**` para o pai.
- O pacote do filho é `<groupId do pai>.<domínio>`; `<domínio>` é o `entityPackageName`.

## 3. Projeto pai

| Campo | Tipo | Regra | Origem |
|---|---|---|---|
| `parentRoot` | caminho | raiz do projeto que recebe o filho | FR-010 |
| `pomPath` | caminho | primeiro `pom.xml` acima do diretório de destino do domínio | Clarification 5 |
| `groupId` | texto | coordenada do pai | FR-010 |
| `artifactId` | texto | coordenada do pai | FR-010 |
| `version` | texto | coordenada do pai | FR-010 |
| `edaModuleType` | texto | precisa ser `domain-root` | FR-010 |
| `hasSpringBootStarterTest` | booleano | dependência de teste presente | FR-010 |
| `hasH2` | booleano | dependência H2 presente | FR-010 |
| `hasFolderSrcTestJava` | booleano | flag ativa no pai | FR-010 |
| `targetDomainDir` | caminho | destino do domínio no pai | FR-012 |

Regras:

- A busca sobe a partir do diretório de destino do domínio e para no primeiro `pom.xml`.
- Se o primeiro pom não tiver o marcador `edaModuleType=domain-root`, aborta com `MOD-02`; não continua subindo.
- Sem `spring-boot-starter-test`, H2 ou `enable_folder_src_test_java=true`, aborta com `MOD-12`.
- Sem `pom.xml` acima, aborta com `MOD-01`.
- Sem o diretório do domínio, aborta com `MOD-03`.

## 4. Sandbox

| Campo | Tipo | Regra | Origem |
|---|---|---|---|
| `path` | caminho | `outputDirectory` do Maven | Assumptions |
| `canonicalPath` | caminho | caminho canônico resolvido | FR-009 |
| `name` | texto | começa com `archetype-sandbox-` | FR-009 |
| `parent` | caminho | dentro de `java.io.tmpdir` | FR-009 |
| `domainTree` | caminho | árvore do domínio gerada | FR-004 |
| `testJavaTree` | caminho | `src/test/java` | FR-004 |
| `testResourcesTree` | caminho | `src/test/resources` | FR-004 |
| `contractFile` | caminho | contrato gerado | FR-012 |
| `lockFile` | caminho | lock no pai | FR-007 |
| `journalFile` | caminho | journal no pai | FR-007 |

Regras de segurança para remoção:

1. O caminho é canônico.
2. O nome começa com `archetype-sandbox-`.
3. O pai do sandbox está dentro de `java.io.tmpdir`.
4. O caminho não é raiz de disco, home nem raiz do projeto pai.
5. Um caminho inválido aborta com `MOD-05`.
6. Uma falha de limpeza aborta com `MOD-09` e informa o caminho para remoção manual.

## 5. Contrato

| Campo | Tipo | Regra | Origem |
|---|---|---|---|
| `path` | caminho | `src/test/resources/contracts/<domínio>/contract.json` | FR-012 |
| `package` | texto | pacote do pai | FR-013 |
| `entity` | texto | entidade descrita | Spec |
| `attributes` | lista | campos de negócio | Spec |
| `contractResource` | texto | `/contracts/<domínio>/contract.json` | FR-012 |

Regras:

- `<domínio>` é o `entity_package_name`, a mesma regra da pasta do domínio criada pelo módulo pai.
- O campo `package` do contrato copiado é reescrito para o pacote do pai.
- Os demais valores de negócio não mudam.
- O `ContractJson.CONTRACT_RESOURCE` aponta para o caminho namespaced.

## 6. Execução protegida

### 6.1 Lock

| Campo | Tipo | Regra |
|---|---|---|
| `path` | caminho | `<parentRoot>/.archetype-domain-child.lock` |
| `owner` | texto | identificador da execução |
| `createdAt` | data/hora | momento da aquisição |
| `releasedBy` | texto | só o dono remove |

### 6.2 Journal

| Campo | Tipo | Regra |
|---|---|---|
| `path` | caminho | `<parentRoot>/.archetype-domain-child.journal` |
| `entries` | lista | alvo, ação, hash e resultado |
| `state` | texto | `open`, `done`, `rolled-back` |
| `orphan` | booleano | journal de execução anterior |

### 6.3 Transições

| Estado | Evento | Próximo estado |
|---|---|---|
| `IDLE` | pai validado | `PARENT_VALIDATED` |
| `PARENT_VALIDATED` | sandbox validado | `SANDBOX_VALIDATED` |
| `SANDBOX_VALIDATED` | lock adquirido | `LOCKED` |
| `LOCKED` | journal aberto | `JOURNAL_OPEN` |
| `JOURNAL_OPEN` | cópia iniciada | `COPYING` |
| `COPYING` | cópia concluída | `ADJUSTING` |
| `ADJUSTING` | ajuste concluído | `CLEANING` |
| `CLEANING` | sandbox removido | `DONE` |
| qualquer estado após `LOCKED` | falha de cópia/ajuste | `ROLLED_BACK` |
| `ROLLED_BACK` | limpeza concluída | `DONE` |
| `ROLLED_BACK` | falha de limpeza | `ABORTED` (`MOD-09`) |
| `IDLE` | journal órfão ou lock alheio | `ABORTED` (`MOD-08`) |
| `IDLE` | sandbox inválido | `ABORTED` (`MOD-05`) |
| `IDLE` | pai inválido | `ABORTED` (`MOD-01`, `MOD-02`, `MOD-03`, `MOD-12`) |

## 7. Relatório final

| Campo | Tipo | Regra |
|---|---|---|
| `targets` | lista | alvos copiados |
| `fileCount` | inteiro | número de arquivos copiados |
| `contractPath` | caminho | contrato namespaced |
| `sandboxPath` | caminho | sandbox usado |
| `lockRemoved` | booleano | lock removido pelo dono |
| `journalRemoved` | booleano | journal removido |
| `manualSteps` | lista | passos que ficam para o desenvolvedor |

Passos manuais obrigatórios:

- Ajustar a classe de inicialização do root, se necessário.
- Ajustar o pom do pai, se necessário.
- Conectar rotas e beans manualmente.
- Criar ou ajustar o schema do banco.
- Rodar `mvn test` no pai.
- Regenerar raízes antigas que não têm o marcador.

## 8. Procedimento empacotado

| Campo | Tipo | Regra |
|---|---|---|
| `fileCount` | inteiro | 29 |
| `markdownCount` | inteiro | 23 |
| `jsonCount` | inteiro | 6 |
| `distribution` | lista | 2 / 7 / 10 / 6 / 4 |
| `hardStops` | inteiro | 18 |
| `inferencePrecedence` | lista | explícito > contexto do destino > default |
| `moduleType` | texto | inferido, validado e enviado com `-DmoduleType` |

Regras:

- O valor explícito do use-case ou do contrato vence a inferência.
- O valor é validado antes do Maven; reservado aborta `MOD-10`, desconhecido `MOD-11`.
- O filho executa a partir da raiz do pai; se o diretório não for o pai, aborta `MOD-01`.
- O root verifica com `mvn clean compile`; o filho verifica com `mvn -q test-compile` no pai.
- Nenhum arquivo é acrescentado ou removido do procedimento.

## Matriz de validação

| Requisito | Regra | Código |
|---|---|---|
| FR-002 | Tipo reservado | `MOD-10` |
| FR-002 | Valor fora da lista | `MOD-11` |
| FR-004 | Sandbox fora do padrão | `MOD-05` |
| FR-009 | Falha de limpeza | `MOD-09` |
| FR-010 | Destino sem `pom.xml` | `MOD-01` |
| FR-010 | Primeiro pom não é `domain-root` | `MOD-02` |
| FR-010 | Diretório do domínio ausente | `MOD-03` |
| FR-010 | Flag de testes desligada ou dependências ausentes | `MOD-12` |
| FR-011 | Diretórios de topo já existem | `MOD-04` |
| FR-011 | Arquivos alvo já existem | `MOD-06` |
| FR-007 | Lock de outra execução | `MOD-07` ou `MOD-08` |
| FR-007 | Journal órfão | `MOD-08` |
| FR-008 | Falha de cópia ou ajuste | rollback, sem código novo |

## Invariantes e contagens

| Invariante | Valor |
|---|---|
| Flags no catálogo | 30 |
| Entidades no DOCTYPE | 45 (30 properties + 15 filesets) |
| Filesets | 15 |
| Fragmentos | 74 (19 body + 23 variables + 8 generators + 24 snippets) |
| Templates | 96 |
| Arquivos do procedimento | 29 (23 Markdown + 6 JSON) |
| Distribuição do procedimento | 2 / 7 / 10 / 6 / 4 |
| Códigos de parada dura | 18 |
| Fixtures | 24 |
| Códigos `MOD-*` | 12 (`MOD-01` a `MOD-12`) |

## Mapa de testes

| Entidade | Suíte |
|---|---|
| Flag `moduleType` e marcador do root | `ModuleTypeCatalogTest`, `MetadataContractTest` |
| Despacho por tipo | `ModuleTypeDispatchTest` |
| Projeto pai, sandbox e execução protegida | `DomainChildFlowTest` |
| Contrato, pacote e relatório | `DomainChildContractTest` |
| Contagens e fragmentos | `CoverageRegistryTest`, `ReadmeConsistencyTest` |
| Procedimento | `ProcedureContractTest`, `HardStopContractTest` |
| Fixtures | `FixturesMatrixTest` e `verify.groovy` de `basic` |