# Contrato: suítes e fixtures

**Feature**: `018-c2-modular-monolith-domain-part1-shell-first-feature`
**Escopo**: Fase 1 — shell C2 + primeira funcionalidade
**Fontes**: [spec.md](../spec.md), [plan.md](../plan.md), [research.md](../research.md) (D9, D11)

## 1. Princípio

As suítes e fixtures existentes são atualizadas **no lugar**:

- nenhuma suíte é renomeada, removida ou trocada no runner;
- nenhuma fixture é renomeada ou apagada;
- o runner continua com 46 suítes (48 arquivos, contando `PostProcessorHarness.groovy` e `TemplateRenderer.groovy`);
- a matriz continua com 26 fixtures;
- as guardas continuam capazes de falhar quando um caminho antigo reaparece.

## 2. Suítes que mudam

| Suíte | Mudança | O que continua provando |
|---|---|---|
| `BodyVariablesTest.groovy` | trocar os nomes esperados e os caminhos: `srcMainJavaBaseFolder`, `srcMainJavaConfigFolder`, `srcMainJavaConfigProperties*`, `srcTestJavaConfigProperties*`, `folderJwtPath` | as variáveis de caminho apontam para o núcleo e para a funcionalidade corretos |
| `SnippetAuthenticationTest.groovy` | semear `src/main/java/it/pkg/config/authentication/*` e os 3 arquivos `MyEntity*` em `src/main/java/it/pkg/myentity/`; com `false`, exigir 0 arquivos e 0 chaves; com `true`, exigir os 7 arquivos e as 2 chaves | `snippet-01` remove as duas partes da autenticação |
| `SnippetBindingExternalPropertiesTest.groovy` | `base = src/main/java/it/pkg/config/properties` | os snippets 02–06 removem o módulo de binding do núcleo |
| `SnippetBindingExternalPropertiesTestTest.groovy` | `base = src/test/java/it/pkg/config/properties` | os snippets 07–12 removem os testes do núcleo |
| `SnippetAbsentPropertyTest.groovy` | corrigir a lista de artefatos: autenticação genérica em `it/pkg/config/authentication`, 3 arquivos da entidade, configuração em `it/pkg/config/properties`, testes em `it/pkg/config/properties` | opção ausente continua fail-open e não remove nada além do esperado |
| `SnippetContractSchemaTestTest.groovy` | `contractDirRelative = src/test/java/it/pkg/myentity/contract` | `snippet-20` mantém/remove o diretório único de contrato |
| `PostProcessorPipelineTest.groovy` | semear a pasta genérica + os 3 arquivos da entidade; exigir a remoção dos 4 + 3 arquivos com JWT off | o pipeline composto executa generator antes de snippet e remove a autenticação inteira |
| `ReadmeConsistencyTest.groovy` | acrescentar as quatro asserções de documentação (C2 inicial, pacote base como prefixo, núcleo/funcionalidade, local do contrato) e proibir "decisão posterior" na seção de modularização | o README não volta a tratar C1/C2 como decisão futura |

## 3. Suítes que não mudam, mas precisam passar

| Suíte | Por que continua válida |
|---|---|
| `ComposerTest.groovy` | 15 body + 25 variables + 4 generators + 20 snippets; ordem e idempotência preservadas |
| `BuildArtifactsTest.groovy` | 35 opções, 18 filesets, 29 arquivos de procedimento; nada disso muda |
| `FilesetConsistencyTest.groovy` | 18 fragmentos e 122 arquivos de template; movimentação preserva as contagens |
| `MetadataContractTest.groovy` | catálogo de opções inalterado |
| `TemplateFlagConsistencyTest.groovy` | flags e aliases continuam válidos; `ApiStarter` não é lido por esta suíte |
| `TemplateResourceContractTest.groovy` | recursos continuam filtrados; a suíte não fixa os caminhos movidos |
| `TemplateGuardSemanticsTest.groovy` | guardas de JWT e demais opções continuam iguais |
| `ConfigImportConsistencyTest.groovy` | imports de configuração continuam consistentes |
| `ContractSchemaTestGeneratorTest.groovy` | `generator-04` já grava em `src/test/java/it/pkg/<entity>/contract` |
| `ContractTestLayoutTest.groovy` | o diretório fixo de contrato continua em `__entity_package_name__/contract`; o gerado continua em `it/pkg/<entity>/contract` |
| `EntityContractLombokParityTest.groovy` | os 10 arquivos fixos de contrato não mudam de lugar nem de conteúdo |
| `ProcedureContractTest.groovy` e demais suítes do procedimento | os 29 arquivos empacotados não são tocados |
| `CoverageRegistryTest.groovy` | as 35 opções continuam cobertas |
| `FixturesMatrixTest.groovy` | as 26 fixtures e as assinaturas de flags não mudam |
| `SnippetSrcTestJavaTest.groovy` | `snippet-19` continua apagando `src/test/java` e `src/test/resources` |

## 4. Fixtures que mudam

| Fixture | Linha/expressão atual | Alvo |
|---|---|---|
| `basic` | `src/main/java/it/pkg/myentity/config/authentication` (ausente) | `src/main/java/it/pkg/config/authentication` |
| `full` | `src/main/java/it/pkg/myentity/config/authentication/MyEntitySecurityConfig.java` | `src/main/java/it/pkg/config/authentication/SecurityConfig.java` |
| `minimal` | `src/main/java/it/pkg/myentity/config/...` e `src/main/java/it/pkg/myentity/ApiStarter.java` | `src/main/java/it/pkg/config/...` e `src/main/java/it/pkg/ApiStarter.java` |
| `defaults-only` | `src/main/java/it/pkg/myentity/config/...` | `src/main/java/it/pkg/config/...` |
| `binding-tests-default-only` | `mainPkg=it/pkg/myentity/config/properties`, `testPkg=src/test/java/myentity/config/properties`, `src/main/java/it/pkg/myentity/ApiStarter.java` | `mainPkg=it/pkg/config/properties`, `testPkg=src/test/java/it/pkg/config/properties`, `src/main/java/it/pkg/ApiStarter.java` |
| `binding-tests-list-only` | idem | idem |
| `binding-tests-map-only` | idem | idem |
| `external-binding-default-only` | `mainPkg=it/pkg/myentity/config/properties` | `mainPkg=it/pkg/config/properties` |
| `external-binding-list-only` | idem | idem |
| `external-binding-map-only` | idem | idem |
| `external-binding-mutable-only` | idem | idem |
| `external-binding-validated-only` | idem | idem |
| `custom-attributes` | `it.pkg.contractentity.config.properties.credentials.AdminCredentials` e `src/main/java/it/pkg/contractentity/config/properties/credentials/AdminCredentials.java` | `it.pkg.config.properties.credentials.AdminCredentials` e `src/main/java/it/pkg/config/properties/credentials/AdminCredentials.java`; o `package` do arquivo também passa a `it.pkg.config.properties.credentials` |

Pontos de atenção:

- Em `custom-attributes`, o import da entidade e o `package` do arquivo referenciado mudam juntos. Atualizar só um dos dois deixa a fixture vermelha.
- Em `full`, o caminho do `SecurityConfig` muda de nome e de pasta. O arquivo esperado passa a ser `SecurityConfig.java`.
- Em `minimal`, a lista "optional module must be pruned" contém caminhos da configuração; todos passam para `it/pkg/config/...`. A entrada e a entidade continuam em `it/pkg/...`.
- Em `defaults-only`, a lista de módulos omitidos também contém caminhos da configuração; todos passam para `it/pkg/config/...`.

## 5. Fixtures que não mudam

| Fixture | Por que continua válida |
|---|---|
| `entity-contract` | varre `src/test/java` recursivamente e procura `/contract/`; o pacote surefire continua `it.pkg.contractentity.contract` |
| `custom-enums-from-payload` | procura a pasta de contrato recursivamente |
| `custom-nested-objects` | procura a pasta de contrato recursivamente |
| `custom-nested-edge-cases` | procura a pasta de contrato recursivamente |
| `id-normalization` | valida a entidade e a ausência de contrato órfão; não fixa o caminho de configuração |
| `config-yml` | valida o formato do arquivo de configuração; não fixa o caminho de autenticação |
| `java21` | valida a versão de linguagem; não fixa o caminho de configuração |
| `logback-console-granular`, `logback-no-elk` | validam logback; não fixam autenticação/configuração |
| `scenario-a`, `scenario-b`, `scenario-c`, `scenario-d` | validam o cenário do README e as rotas; não fixam o caminho de configuração |
| `basic` (restante) | valida dependência extra, árvore de testes e entidade; só o caminho da autenticação muda |

## 6. Comandos de aceite

Ordem obrigatória (D11):

```text
1. mvn -B clean test
2. mvn -B clean install "-Darchetype.test.skip=true"
3. mvn -B clean integration-test
4. mvn -B test "-Deda.verify.installed.jar=true"
```

- O passo 1 roda as 46 suítes.
- O passo 2 instala o artefato e roda as suítes de novo.
- O passo 3 roda as 26 fixtures contra o artefato instalado.
- O passo 4 lê o JAR instalado e valida o procedimento empacotado.

Fixture isolada (o plugin 3.4.1 não tem filtro por nome):

```text
1. Copiar src/test/resources/projects/<fixture> para target/it-single/<fixture>.
2. Rodar mvn -B clean integration-test "-Darchetype.test.projectsDirectory=target/it-single".
```

## 7. Checklist de aceite

- [ ] `mvn -B clean test` verde.
- [ ] `mvn -B clean install "-Darchetype.test.skip=true"` verde.
- [ ] `mvn -B clean integration-test` verde com as 26 fixtures.
- [ ] `mvn -B test "-Deda.verify.installed.jar=true"` verde.
- [ ] 46 suítes registradas e verdes.
- [ ] 35 opções, 18 filesets, 122 templates e 29 arquivos de procedimento preservados.
- [ ] 0 ocorrências de `it/pkg/myentity/config/`, `src/test/java/myentity/`, `safe_routes` e `MyEntitySecurityConfig` em `src/test/` e no `README.md`.
- [ ] Fixture `entity-contract` continua com 27 arquivos de contrato e 43 testes verdes.
- [ ] Fixture `full` continua com as 2 chaves e o `SecurityConfig` no núcleo.
- [ ] Fixture `basic` continua sem autenticação e sem pasta `config` na funcionalidade.
