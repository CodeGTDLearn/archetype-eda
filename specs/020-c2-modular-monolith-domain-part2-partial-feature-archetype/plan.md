# Implementation Plan: Archetype Parcial Standalone para Acrescentar Funcionalidades a Aplicações C2

**Branch**: `020-c2-modular-monolith-domain-part2-partial-feature-archetype` | **Date**: 2026-12-04 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/spec.md`

**Note**: Este plano foi criado do zero (STATUS DO ARTEFATO: CRIAÇÃO). Ele descreve as 12 fases internas da Fase 2 do roadmap. As Fases 3 e 4 do roadmap ficam fora deste ciclo. O mecanismo escolhido é a chamada direta do Maven Archetype Plugin apontando para a raiz da aplicação, com um identificador sentinela (nome inexistente usado só para forçar o modo raiz; exemplo: `__eda_partial_sentinel__`). O parcial não usa o wrapper `EdaFeature.java` do plano 019.

## Summary

A Fase 2 do roadmap cria o caminho parcial: uma forma de acrescentar uma funcionalidade (parte do produto que entrega um comportamento de negócio; exemplo: o cadastro de produtos) a uma aplicação C2 (monolito modular em que cada parte é um pacote dentro de uma única aplicação; exemplo: um app com clientes e produtos no mesmo programa) que já existe. O caminho atual, o shell (casca: estrutura inicial comum da aplicação; exemplo: a geração que cria o app com a primeira funcionalidade), continua sendo a única forma de criar a aplicação, o descritor de build (arquivo que declara como o projeto é compilado e empacotado; exemplo: o `pom.xml`), a entrada (classe que inicia a aplicação; exemplo: `ApiStarter`), a configuração, as rotas compartilhadas e a autenticação (processo de provar quem é o usuário; exemplo: entrar com usuário e senha).

A abordagem técnica tem sete partes:

1. Um artefato (produto final da construção; exemplo: o JAR instalável do parcial) separado em `feature-archetype/`, com `pom.xml` próprio, fora do build raiz.
2. Um descritor de arquétipo parcial com `partial="true"`, exatamente 9 opções (flags: escolhas passadas ao gerador para ligar ou desligar uma capacidade; exemplo: `enable_lombok_support`) e 2 conjuntos de arquivos (filesets: grupos de arquivos copiados juntos; exemplo: o conjunto dos testes de contrato).
3. Quatorze modelos (templates: arquivos usados como molde; exemplo: o modelo que vira o controlador): 4 principais e 10 de contrato; 9 dos 10 de contrato são idênticos ao shell.
4. Um pós-processador (programa que ajusta o projeto depois da geração; exemplo: o programa que persiste o contrato) próprio, com o contrato por funcionalidade em `src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json`.
5. Uma guarda (verificação automática que impede um estado indesejado; exemplo: falhar quando o pacote informado não é o da aplicação) que roda no pós-processador, antes dos geradores, e limpa apenas os 4 arquivos principais e os 10 de contrato recém-copiados quando a aplicação é incompatível.
6. A migração do shell para o mesmo local de contrato, com uma única regra de derivação de caminho usada por persistência, testes de esquema e retenção do pacote.
7. Verificações automáticas, cenário combinado (teste do fluxo completo; exemplo: gerar o app, acrescentar a segunda funcionalidade e chamar as duas rotas), CI (Continuous Integration: execução automática do build a cada mudança; exemplo: rodar os testes a cada envio) e documentação corrente.

O trabalho tem exatamente 12 fases. Cada fase entrega um incremento demonstrável. As Fases 3 e 4 do roadmap (fonte única dos modelos e oráculo de paridade — referência usada para comparar resultados; exemplo: gerar o caminho completo para conferir o parcial) não são antecipadas.

## Technical Context

**Language/Version**: Java 17 na constitution (documento com os princípios obrigatórios do projeto); JDK 21 no CI (Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: `java` e `javac`); Maven 3.9.16 (ferramenta de build que compila, testa e empacota; exemplo: o comando `mvn install`); Groovy 4.0.28 (linguagem dos scripts de pós-processamento; exemplo: o script que compõe o pós-processador); modelos em Java, XML (eXtensible Markup Language: formato de texto com marcações para dados; exemplo: o catálogo de opções) e JSON (JavaScript Object Notation: formato de texto para dados estruturados; exemplo: o contrato de uma funcionalidade). Fontes: `.specify/memory/constitution.md`, `pom.xml`, `README.md`, `.github/workflows/ci.yml`.

**Primary Dependencies**: Maven Archetype Plugin 3.4.1 (extensão do Maven que gera projetos a partir de um molde; exemplo: o programa que cria o app); `archetype-packaging` 3.4.1; `xml-maven-plugin` 1.2.1; `groovy-maven-plugin` 2.1.1; Groovy 4.0.28; `groovy-xml` 4.0.28 como dependência do plugin Groovy (lê XML nas suítes) e `groovy-json` 4.0.28 em escopo de teste do módulo raiz; JUnit 4.13.2 (biblioteca de testes do gerador); Velocity 2.4.1 em escopo de teste (motor de modelos que substitui variáveis; exemplo: o programa que preenche o nome da entidade). Nenhuma dependência nova de produção: o parcial reutiliza as versões já fixadas no build raiz. Fontes: `pom.xml`.

**Storage**: sistema de arquivos, POM (Project Object Model: arquivo de configuração do Maven; exemplo: o `pom.xml`) e JAR (Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato instalável do molde). O artefato é identificado por GAV (grupo, artefato e versão que identificam um artefato Maven; exemplo: `com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT`). O gerador não usa banco de dados; o armazenamento da aplicação gerada não muda nesta feature. Fontes: `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`, `spec.md`.

**Testing**: 46 suítes Groovy registradas hoje no runner (programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`) — 48 arquivos `.groovy`, incluindo 2 auxiliares — em `src/test/archetype-post-generate/`; 26 cenários fixos (fixtures: combinações de opções usadas nos testes; exemplo: o cenário `entity-contract`) em `src/test/resources/projects/`; JUnit 5 nos projetos gerados. A Fase 11 acrescenta as suítes do parcial e uma fixture própria; a Fase 12 acrescenta o cenário combinado opt-in. Comandos de aceite: `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B -f feature-archetype/pom.xml clean install`, `mvn -B test "-Deda.combined=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Fontes: `pom.xml`, `README.md`, `src/test/groovy/run-archetype-post-generate-tests.groovy` e contagem dos diretórios.

**Target Platform**: JAR consumido por agentes de código (programa que lê instruções e executa tarefas; exemplo: o agente que monta a geração) e operadores (pessoa que executa a geração); Windows e POSIX (família de sistemas operacionais parecidos com Unix/Linux); CI em `windows-latest` com JDK 21. Fontes: `.github/workflows/ci.yml`, `README.md`, `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`.

**Project Type**: arquétipo Maven (molde que gera projetos) e promptware (conjunto de instruções em texto que um agente lê; exemplo: os documentos que descrevem como gerar o app); o repositório tem um módulo Maven único (parte separada do build; exemplo: o módulo raiz que produz o shell), sem agregador (descritor de build que agrupa vários módulos). A Fase 2 adiciona um projeto Maven separado em `feature-archetype/`, fora do build raiz, sem transformar a raiz em agregador. Fontes: `pom.xml`, `README.md`, `spec.md`.

**Performance Goals**: a feature não tem meta de desempenho própria. A guarda de regressão (verificação que impede piora de desempenho; exemplo: não passar de 10% do tempo base) de no máximo 10% registrada no plano 018 permanece informativa e não é critério de aceite. Fontes: `spec.md`, `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`.

**Constraints**: preservar 35 opções e 18 conjuntos no shell; o parcial tem 9 opções e 2 conjuntos; nenhuma opção nova; `entity_package_name` do parcial é um nome simples, sem pontos, no formato `^[a-z][a-z0-9_]*$`; não migrar projetos já gerados; somente a Fase 2 do roadmap neste ciclo; não alterar documentos históricos nem artefatos do mapa do projeto; confirmar uma instalação limpa antes de culpar o código; a aplicação gerada continua compilando e as rotas das duas funcionalidades respondem. Fontes: `spec.md`, `.specify/memory/constitution.md`.

**Scale/Scope**: 12 fases internas da Fase 2 do roadmap; 1 fase do roadmap executada; 1 pacote de funcionalidade por execução do parcial; 14 modelos (4 principais + 10 de contrato); 2 conjuntos de arquivos; 9 opções; 26 cenários fixos confirmados no repositório; 35 opções e 18 conjuntos no shell. Fontes: `spec.md`, contagem de `src/test/resources/projects` e `src/main/resources/META-INF/maven/`.

**Paradigma**: HÍBRIDO. O projeto combina scripts Groovy, modelos Java e modelos de texto; não é um projeto puramente OOP (Object-Oriented Programming: programação orientada a objetos; exemplo: classes com dados e comportamentos). Fontes: `.specify/memory/constitution.md`.

**Sources**: `.specify/memory/constitution.md`; `pom.xml`; `.github/workflows/ci.yml`; `README.md`; `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/spec.md`; `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`; `src/main/resources/META-INF/maven/archetype-metadata.xml`; `src/main/resources/META-INF/archetype_post_generate_*`; `src/main/resources/archetype-resources/src/{main,test}/java`; `src/test/archetype-post-generate/`; `src/test/resources/projects/`; `.specify/extensions.yml`.

## Constitution Check

*GATE: deve passar antes da Etapa 0 de pesquisa. Revalidar depois do desenho da Etapa 1.*

| Princípio | Como o plano se relaciona | Status |
|---|---|---|
| I. Modularidade por Chave de Ativação | O parcial declara e usa as 9 opções existentes nas camadas de template e de pós-processador. Nenhuma opção nova é criada. O log do pós-processamento é um diagnóstico operacional controlado por uma função própria do parcial, não uma capacidade do produto gerado; ele não vira opção do catálogo. | ✅ PASS |
| II. Convenção Fixa de Nomenclatura para Artefatos de Extensão | Os fragmentos do parcial usam os prefixos `body-`, `variables-`, `generator-` e `snippet-`; o compositor valida os marcadores `// <ARQUIVO-GROOVY>` e os imports declarados. O `pom.xml` e o descritor não são artefatos de extensão. | ✅ PASS |
| III. Pacote por Funcionalidade no Código Gerado | O parcial escreve somente `src/main/java/<pacote base>/<entity_package_name>/` e `src/test/java/<pacote base>/<entity_package_name>/contract/`; o contrato fica em `src/test/resources/<pacote base>/<entity_package_name>/contract/`. Não há pasta de configuração, autenticação ou rota compartilhada dentro da funcionalidade. | ✅ PASS |
| IV. Binding Duplo de Configuração Externalizada | A feature não cria nem altera propriedade externalizada; o parcial não toca a configuração compartilhada. As variantes imutável e mutável continuam como estão no shell. | ✅ PASS |
| V. Credenciais Nunca Entram no Repositório | Nenhuma credencial ou segredo é introduzido. O parcial não gera autenticação; o cenário combinado usa autenticação desligada e H2 em memória (banco de dados que vive só durante o teste; exemplo: o banco criado ao iniciar a aplicação). | ✅ PASS |
| VI. Validar Antes de Culpar o Código | O plano exige instalação limpa do shell e do parcial antes do cenário combinado e da checagem opt-in do JAR instalado. A ordem do CI e o quickstart registram essa regra. | ✅ PASS |

**Princípios adicionais**: nenhum. O texto de entrada não trouxe princípio extra, então o plano não acrescenta nenhum.

**Reavaliação pós-desenho**: depois de definir `research.md`, `data-model.md`, `contracts/` e `quickstart.md`, os seis princípios continuam atendidos. Não há violação a justificar no Complexity Tracking. A duplicação temporária dos 14 modelos é uma dívida planejada da Fase 2, não uma violação de princípio; a Fase 3 do roadmap a elimina.

## Project Structure

### Documentation (this feature)

```text
specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/
├── plan.md                          # Este arquivo
├── research.md                      # Fase 0: decisões técnicas
├── data-model.md                    # Fase 1: entidades, invariantes e transições
├── quickstart.md                    # Fase 1: roteiro de validação
├── contracts/
│   ├── generated-tree.md            # Árvore gerada, caminhos e fronteira do POM
│   ├── invocation-and-guard.md      # Acionamento, sentinela, guarda e limpeza
│   ├── post-processor.md            # Composição, derivação do contrato e log
│   ├── verification-suites.md       # Suítes, fixture, comandos e CI
│   └── public-docs.md               # README, procedimento e comentário da opção
├── checklists/
│   └── requirements.md
├── _gen/
│   ├── speckit-gen-plan.md
│   └── speckit-gen-specify.md
└── spec.md
```

`tasks.md` não é criado por este comando; ele pertence ao `/speckit.tasks`.

### Source Code (repository root)

```text
feature-archetype/                                   # NOVO: projeto Maven separado, fora do build raiz
├── pom.xml                                          # GAV do parcial, packaging maven-archetype
├── src/main/groovy/
│   └── PartialFeatureArchetypePostGenerateComposer.groovy   # compositor do pós-processador do parcial
└── src/main/resources/
    ├── META-INF/
    │   ├── maven/
    │   │   ├── archetype-metadata.xml               # agregador com as entidades XML; vira o descritor achatado
    │   │   ├── archetype-metadata-identity.xsl      # transformação de identidade copiada do shell
    │   │   ├── archetype_metadata_required_properties/   # 9 definições
    │   │   └── archetype_metadata_filesets/              # 2 definições
    │   ├── archetype_post_generate_body/            # corpo, caminhos, guarda e funções
    │   ├── archetype_post_generate_variables/       # 6 bindings usados pelo pós-processador
    │   ├── archetype_post_generate_generators/
    │   │   ├── generator-01-contract_enum_definitions.groovy
    │   │   ├── generator-02-contract_nested_type_definitions.groovy
    │   │   ├── generator-03-entity_contract_file_path.groovy
    │   │   └── generator-04-contract_schema_tests.groovy
    │   └── archetype_post_generate_snippets/
    │       └── snippet-20-contract_schema_test.groovy
    └── archetype-resources/
        ├── pom.xml                                  # mínimo, só para o merge do plugin; nunca vira POM da aplicação
        ├── src/main/java/__entity_package_name__/
        │   ├── __entity_name__.java
        │   ├── __entity_name__Controller.java
        │   ├── __entity_name__Repository.java
        │   └── __entity_name__Service.java
        └── src/test/java/__entity_package_name__/contract/
            ├── ContractAttributes.java
            ├── ContractJson.java
            ├── ContractKeyDiscardTest.java
            ├── ContractKeyNormalizationTest.java
            ├── ContractKeys.java
            ├── ContractNames.java
            ├── ContractNavigation.java
            ├── EntityFields.java
            ├── MalformedContractTest.java
            └── TechnicalIdMappingTest.java

src/main/resources/
├── META-INF/
│   ├── maven/archetype_metadata_required_properties/
│   │   └── property-20-entity_contract_file_path.xml   # comentário atualizado
│   ├── archetype_post_generate_body/
│   │   └── body-14-java-source-functions.groovy        # derivação única do contrato (shell)
│   ├── archetype_post_generate_generators/
│   │   ├── generator-03-entity_contract_file_path.groovy   # caminho por funcionalidade
│   │   └── generator-04-contract_schema_tests.groovy       # lê o caminho por funcionalidade
│   └── archetype_post_generate_snippets/
│       └── snippet-20-contract_schema_test.groovy          # verifica o caminho por funcionalidade
└── archetype-resources/src/test/java/__entity_package_name__/contract/
    └── ContractJson.java                              # caminho absoluto derivado do pacote

src/main/resources/llm-maven-flags-inference/
├── 02-procedimento-do-agente/06-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md
└── 03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md

src/test/archetype-post-generate/
├── PartialModuleDefinitionTest.groovy                 # NOVO: definição e comparação com o shell
├── PartialInvocationGuardTest.groovy                  # NOVO: sentinela, guarda e limpeza
├── PartialPostProcessorCompositionTest.groovy         # NOVO: montagem e log
├── PartialPostProcessorBehaviorTest.groovy            # NOVO: POM, caminho e geradores
├── PartialTemplatesTest.groovy                        # NOVO: 4 principais e 10 de contrato
├── PartialHarness.groovy                              # NOVO: helper das suítes do parcial
├── CombinedScenarioTest.groovy                        # NOVO: cenário combinado opt-in
├── CatalogSyncContractTest.groovy                     # atualizado
├── ContractSchemaTestGeneratorTest.groovy             # atualizado
├── ContractTestLayoutTest.groovy                      # atualizado
├── PostProcessorPipelineTest.groovy                   # atualizado
├── SnippetContractSchemaTestTest.groovy               # atualizado
├── SnippetEntityContractTest.groovy                   # atualizado
├── ReadmeConsistencyTest.groovy                       # atualizado
├── CoverageRegistryTest.groovy                        # atualizado
└── BodyVariablesTest.groovy                           # atualizado

src/test/resources/projects/
├── entity-contract/
│   ├── archetype.properties                           # comentário atualizado
│   └── verify.groovy                                  # caminho por funcionalidade
└── custom-attributes/
    └── verify.groovy                                  # pasta de contratos por funcionalidade

src/test/resources/partial/                            # NOVO: fixture do parcial, fora da matriz do shell
└── partial-feature/
    ├── scenario.properties
    ├── sample-contract.json
    └── expected-tree.txt

.github/workflows/ci.yml                               # instala o parcial, roda o combinado e as fixtures
README.md                                              # artefato, comando, 9/2, caminhos, contrato, aviso
```

**Structure Decision**: o repositório continua com um módulo Maven único no `pom.xml` raiz. O parcial é um projeto Maven separado em `feature-archetype/`, com `pom.xml` próprio e sem `<parent>`; ele não é listado como módulo no raiz. A mudança de produção do shell fica restrita à derivação do caminho (`body-14`), aos geradores `generator-03` e `generator-04`, ao `snippet-20`, ao `ContractJson` do shell e ao comentário da opção `entity_contract_file_path`. As verificações do parcial ficam no módulo raiz, que já tem o runner e o classpath de teste; o módulo parcial não declara dependência de teste. O README e os dois documentos atuais do procedimento são atualizados; documentos históricos e artefatos do mapa do projeto não são tocados.

## Complexity Tracking

> **Preenchido apenas se o Constitution Check tiver violações a justificar.**

Nenhuma violação de princípio foi identificada. A tabela de justificativa de complexidade não se aplica. A duplicação temporária dos 14 modelos é registrada como dívida planejada da Fase 2 e será removida pela Fase 3 do roadmap; ela não viola a constitution.

## Faseamento

FASEAMENTO: DETECTADO (12 fases, via títulos das seções de fase)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Geração parcial mínima ponta a ponta | US1 | P1 | — | Não informado |
| Fase 2 | Interface de 9 opções reutilizadas e defaults espelhados | US2 | P2 | Fase 1 | Não informado |
| Fase 3 | POM mínimo estático e fronteira do merge | US3 | P3 | Fase 2 | Não informado |
| Fase 4 | Modelos completos da funcionalidade | US4 | P4 | Fase 3 | Não informado |
| Fase 5 | Contrato por funcionalidade | US5 | P5 | Fase 4 | Não informado |
| Fase 6 | Derivação única do caminho do contrato | US6 | P6 | Fase 5 | Não informado |
| Fase 7 | Pós-processador próprio do parcial | US7 | P7 | Fase 6 | Não informado |
| Fase 8 | Guarda de pacote e limpeza segura | US8 | P8 | Fase 7 | Não informado |
| Fase 9 | Migração do shell para o contrato por funcionalidade | US9 | P9 | Fase 8 | Atualizar suítes e fixtures existentes |
| Fase 10 | Validação de entrada e acionamento seguro | US10 | P10 | Fase 9 | Não informado |
| Fase 11 | Suítes do parcial e fixture própria | US11 | P11 | Fase 10 | Criar suítes e fixture do parcial |
| Fase 12 | Teste ponta a ponta, integração contínua e documentação corrente | US12 | P12 | Fase 11 | Teste ponta a ponta e integração contínua |

Regras do faseamento:

- A ordem é obrigatória: Fase 1 → Fase 12.
- Cada fase é implementável, testável e demonstrável isoladamente.
- Nenhuma fase antecipa o escopo de uma fase futura.
- A Fase 1 desta spec pressupõe o shell da Fase 1 do roadmap, já entregue; a coluna `Depende de` mantém `—` conforme a tabela fornecida.
- A Fase 9 atualiza as suítes e fixtures existentes que fixam o caminho antigo do contrato.
- A Fase 11 cria as suítes e a fixture do parcial.
- A Fase 12 executa o teste ponta a ponta e a integração contínua.
- Nenhuma fase é renumerada, agrupada ou subdividida.
- As 12 fases são etapas internas da Fase 2 do roadmap; as Fases 3 e 4 do roadmap permanecem fora.
- Nenhuma fase é tratada como MVP (Minimum Viable Product: menor versão que entrega valor; exemplo: a primeira fatia ponta a ponta) além da Fase 1 desta especificação.
- Neste ciclo, somente a Fase 2 do roadmap é executada.

## Fase 1 — Geração parcial mínima ponta a ponta

**Objetivo**: provar o mecanismo com uma geração parcial real, acrescentando uma funcionalidade simples a uma aplicação C2 existente.

**Depende de**: `—` (pré-condição de produto: shell da Fase 1 do roadmap já entregue).

**Fronteiras técnicas**:

- O parcial escreve apenas o pacote da funcionalidade em `src/main/java`.
- O parcial não escreve aplicação, `pom.xml`, entrada, configuração, rotas compartilhadas nem autenticação.
- O contrato, a guarda, as 9 opções completas, as suítes e a documentação ficam para as fases seguintes.

**Entregáveis**:

- `feature-archetype/pom.xml` com GAV `com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT`, `packaging=maven-archetype`, extensão `archetype-packaging:3.4.1`, `maven-archetype-plugin:3.4.1` em `pluginManagement`, `xml-maven-plugin:1.2.1` na fase `generate-resources` e `groovy-maven-plugin:2.1.1`.
- Descritor `partial="true"` montado a partir dos fragmentos, com os dois conjuntos de arquivos declarados e apenas as opções de identidade (`entity_name`, `entity_package_name`).
- `archetype-metadata-identity.xsl` copiado do shell: a transformação de identidade que achata as entidades XML.
- `archetype-resources/pom.xml` mínimo e descartável.
- 4 modelos principais mínimos: entidade com `id` e um campo simples, controlador com `POST`/`GET`, repositório e serviço.
- Compositor inicial e fragmentos de corpo suficientes para resolver a raiz e o log.
- Comando de acionamento direto com identificador sentinela.

**Passos técnicos**:

1. Criar `feature-archetype/pom.xml` sem `<parent>` e sem ser listado no `pom.xml` raiz.
2. Criar o agregador `archetype-metadata.xml` com `partial="true"`, as entidades XML e as referências aos fragmentos; criar as 2 definições de identidade (`entity_name`, `entity_package_name`) e os 2 fragmentos de fileset. O fileset de teste fica declarado, mas ainda sem arquivos.
3. Copiar `archetype-metadata-identity.xsl` e configurar o `xml-maven-plugin` com `forceCreation=true` na fase `generate-resources`, para transformar o agregador em `target/classes/META-INF/maven/archetype-metadata.xml`; excluir `META-INF/maven/archetype-metadata.xml` da cópia de recursos, para o agregador não sobrescrever o descritor achatado. O JAR leva o descritor achatado, sem `DOCTYPE`.
4. Criar o `archetype-resources/pom.xml` mínimo com `modelVersion`, coordenadas e `packaging`; nada de dependências, build, perfis ou relatórios.
5. Criar os 4 modelos principais mínimos, sem peças de autenticação, configuração ou rotas compartilhadas.
6. Criar `PartialFeatureArchetypePostGenerateComposer.groovy` e os fragmentos de corpo (`body-01` a `body-07`, `body-11` a `body-14`), com a regra de raiz do plugin: `outputDirectory/<artifactId>` se essa pasta tiver `pom.xml`; senão `outputDirectory` se ele tiver `pom.xml`; senão `outputDirectory/<artifactId>`. Nesta fase o compositor aceita grupos vazios de variáveis, geradores e snippets; os grupos entram nas fases seguintes.
7. Demonstrar a chamada direta na raiz da aplicação:
   ```bash
   mvn -B org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate \
     -DarchetypeGroupId=com.eda-archetype \
     -DarchetypeArtifactId=eda-feature-archetype \
     -DarchetypeVersion=0.0.1-SNAPSHOT \
     -DgroupId=it.e2e -DartifactId=__eda_partial_sentinel__ \
     -Dversion=0.0.1-SNAPSHOT -Dpackage=it.e2e \
     -DoutputDirectory=<app> -DinteractiveMode=false \
     -Dentity_name=Produto -Dentity_package_name=produto
   ```
   O identificador sentinela não cria pasta porque a pasta do sentinela não existe e `outputDirectory/pom.xml` existe; o plugin usa a raiz.

**Dados e contratos**:

- [data-model.md](./data-model.md): `PartialArtifact`, `TargetApplication` e `FeaturePackage` (visão mínima).
- [contracts/generated-tree.md](./contracts/generated-tree.md): seções 1 e 2 (árvore mínima e regra de raiz).
- [contracts/invocation-and-guard.md](./contracts/invocation-and-guard.md): seções 1 a 3 (artefato, chamada e modo raiz).
- [quickstart.md](./quickstart.md): cenário 1.

**Validação**:

- Instalar o shell e o parcial com instalação limpa.
- Gerar o shell com 1 funcionalidade; acrescentar a segunda funcionalidade pelo comando direto.
- Conferir 1 pacote novo, 0 aplicações, 0 `pom.xml` novos, 0 entradas novas e 0 autenticações novas.
- Compilar a aplicação com `mvn -B -f <app>/pom.xml clean compile`.

**Riscos**:

- O plugin exigir `archetype-resources/pom.xml`: mitigado pelo POM mínimo.
- O identificador sentinela criar pasta: mitigado pela regra de raiz e pela conferência da árvore.
- A opção não declarada alterar o template: mitigado pelos modelos mínimos sem ramos de opção nesta fase.

## Fase 2 — Interface de 9 opções reutilizadas e defaults espelhados

**Objetivo**: declarar no parcial exatamente as 9 opções existentes, sem criar opção nova e sem alterar o shell.

**Depende de**: Fase 1.

**Fronteiras técnicas**:

- As 9 opções são declaradas com os mesmos nomes, tipos e valores padrão do shell.
- `entity_package_name` recebe a validação mais estrita `^[a-z][a-z0-9_]*$` (sem pontos), como exige o FR-027.
- O shell continua com 35 opções e 18 conjuntos.

**Entregáveis**:

- 9 fragmentos `property-*.xml` no parcial e as 9 referências no agregador `<requiredProperties>`.
- 6 fragmentos `variables-*.xml`: os bindings que o shell tem para as opções lidas pelo pós-processador.
- 2 fragmentos `fileset-*.xml`.
- Comparação automática entre o catálogo do parcial e o do shell.

**Passos técnicos**:

1. Copiar `entity_name`, `enable_custom_entity_attributes`, `custom_entity_attributes_list`, `custom_entity_attribute_imports`, `contract_enum_definitions`, `contract_nested_type_definitions`, `entity_contract_file_path` e `enable_lombok_support` com os mesmos defaults e regex do shell.
2. Copiar `entity_package_name` com o mesmo default `myentity`, mas trocar a regex para `^[a-z][a-z0-9_]*$`.
3. Declarar as 9 opções no agregador `archetype-metadata.xml`.
4. Criar os bindings que o shell tem para essas opções: `variables-13`, `variables-14`, `variables-17`, `variables-18`, `variables-19` e `variables-20`. `enable_custom_entity_attributes`, `custom_entity_attributes_list` e `enable_lombok_support` são lidas diretamente pelos modelos e pelo `generator-04`, como no shell.
5. Comparar nome, tipo, default e regex de cada opção com o shell; registrar a única diferença planejada (regex de `entity_package_name`).
6. Recontar o shell: 35 opções e 18 conjuntos.

**Dados e contratos**:

- [data-model.md](./data-model.md): `ReusedOption` e a tabela das 9 opções.
- [contracts/invocation-and-guard.md](./contracts/invocation-and-guard.md): seção 4 (catálogo do parcial).
- [quickstart.md](./quickstart.md): cenário 2.

**Validação**:

- Ler o descritor do parcial e conferir 9 opções e 2 conjuntos.
- Comparar os defaults com o catálogo do shell; `enable_custom_entity_attributes=false` deve coincidir.
- Confirmar 0 opções novas e 35/18 no shell.

**Riscos**:

- Drift de default ou tipo: mitigado pela comparação automática.
- A regex mais estrita quebrar um caso do shell: o shell não é alterado; a diferença fica restrita ao parcial.

## Fase 3 — POM mínimo estático e fronteira do merge

**Objetivo**: separar o POM de build do módulo do POM mínimo que o plugin mescla no POM da aplicação, sem trazer o build do módulo.

**Depende de**: Fase 2.

**Fronteiras técnicas**:

- O POM de build do módulo fica em `feature-archetype/pom.xml` e nunca é publicado na aplicação.
- O POM mínimo fica em `feature-archetype/src/main/resources/archetype-resources/pom.xml` e contém apenas `modelVersion`, coordenadas e `packaging`.
- O merge do plugin preserva a identificação (groupId, artifactId e version) do POM de destino.
- O plugin pode reformatar o POM; o critério é semântico: 0 propriedades, dependências, seções de build, perfis ou relatórios do módulo.

**Entregáveis**:

- POM de build do módulo sem dependências de teste; as suítes rodam no módulo raiz.
- POM mínimo estático.
- Verificação semântica do POM antes/depois da geração parcial.

**Passos técnicos**:

1. Congelar o `feature-archetype/pom.xml` com a extensão, o plugin de arquétipo e o plugin Groovy; nenhuma dependência de produção.
2. Congelar o `archetype-resources/pom.xml` com exatamente cinco elementos: `modelVersion`, `groupId`, `artifactId`, `version` e `packaging`.
3. Executar o parcial numa cópia de uma aplicação gerada.
4. Comparar o POM antes/depois por seções: `properties`, `dependencies`, `build`, `profiles`, `reporting` e `distributionManagement`.
5. Conferir que o GAV da aplicação não mudou e que existe 1 POM.
6. Construir o módulo isoladamente com `mvn -B -f feature-archetype/pom.xml clean install`.

**Dados e contratos**:

- [data-model.md](./data-model.md): `PomBoundary`.
- [contracts/generated-tree.md](./contracts/generated-tree.md): seção 4 (fronteira do POM).
- [quickstart.md](./quickstart.md): cenário 3.

**Validação**:

- 1 POM na aplicação.
- 0 seções do módulo no POM da aplicação.
- GAV da aplicação igual ao anterior.
- Build do módulo isolado concluído.

**Riscos**:

- O merge reformatar o POM: aceito; a comparação é semântica.
- O POM mínimo ganhar conteúdo do build: mitigado pela conferência dos cinco elementos.

## Fase 4 — Modelos completos da funcionalidade

**Objetivo**: gerar o pacote da funcionalidade com entidade, CRUD (Create, Read, Update, Delete: criar, ler, atualizar e apagar registros) e endpoints, respeitando as opções e sem gerar autenticação.

**Depende de**: Fase 3.

**Fronteiras técnicas**:

- Os 4 modelos principais substituem os modelos mínimos da Fase 1.
- Atributos customizados, imports, enums (lista fechada de valores; exemplo: `ATIVO`/`INATIVO`) e tipos aninhados são suportados.
- Lombok (biblioteca que gera getters e setters automaticamente) liga e desliga.
- A funcionalidade não contém pasta de configuração nem peças de autenticação.

**Entregáveis**:

- 4 modelos principais completos.
- `generator-01` (enums) e `generator-02` (tipos aninhados) no parcial, com os bindings necessários.
- Demonstração com contrato rico, lombok ligado e desligado.

**Passos técnicos**:

1. Copiar do shell os 4 modelos principais completos: entidade, controlador, repositório e serviço.
2. Remover qualquer referência a templates de autenticação; o parcial não os inclui.
3. Adicionar `generator-01` e `generator-02` ao parcial, sem a opção `enable_folder_src_test_java`.
4. Garantir que os enums e os POJOs aninhados sejam escritos em `<pacote base>/<entity_package_name>/nested` quando aplicável.
5. Gerar uma funcionalidade rica (`Long:id`, `String:nome`, um enum e um tipo aninhado) com `enable_lombok_support=true` e `false`.
6. Conferir compilação, rotas `POST`/`GET` e ausência de pastas `config` na funcionalidade.

**Dados e contratos**:

- [data-model.md](./data-model.md): `TemplateModel`, `FeaturePackage` e `ReusedOption`.
- [contracts/generated-tree.md](./contracts/generated-tree.md): seção 1 (árvore da funcionalidade).
- [contracts/post-processor.md](./contracts/post-processor.md): seção 4 (enums e aninhados).
- [quickstart.md](./quickstart.md): cenário 4.

**Validação**:

- Código compila com lombok ligado e desligado.
- Com lombok desligado, os métodos de acesso existem explicitamente.
- 0 pastas de configuração na funcionalidade.
- O CRUD novo responde quando a aplicação sobe.

**Riscos**:

- Tipos aninhados sem import correto: mitigado pelo uso de nome totalmente qualificado no modelo.
- Lombok desligado sem accessors: mitigado pela verificação dos métodos.
- Duplicação de infraestrutura: mitigada pela lista fechada de 4 modelos.

## Fase 5 — Contrato por funcionalidade

**Objetivo**: dar ao contrato (descrição dos dados e das escolhas de uma funcionalidade) um local próprio por funcionalidade, renderizado a partir dos modelos, em vez de um local compartilhado.

**Depende de**: Fase 4.

**Fronteiras técnicas**:

- O contrato fica em `src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json`.
- O contrato é persistido por `generator-03`, lido por `generator-04` e verificado por `snippet-20`.
- A leitura do contrato é relativa ao próprio pacote.
- Os 10 modelos de contrato entram neste momento.

**Entregáveis**:

- 10 modelos de contrato em `archetype-resources/src/test/java/__entity_package_name__/contract/`.
- `generator-03`, `generator-04` e `snippet-20` no parcial.
- Demonstração com duas funcionalidades e dois contratos distintos.

**Passos técnicos**:

1. Copiar os 10 modelos de contrato do shell; 9 ficam byte a byte iguais.
2. No `ContractJson` do parcial, usar `CONTRACT_RESOURCE = "contract.json"` (relativo ao pacote).
3. Implementar `generator-03` para copiar `entity_contract_file_path` para o novo local, sem sobrescrever um contrato existente.
4. Implementar `generator-04` para ler o contrato persistido no pacote da funcionalidade e emitir os testes de esquema.
5. Implementar `snippet-20` para manter o pacote de contrato quando há contrato e removê-lo quando não há.
6. Gerar Cliente e depois Produto; conferir dois contratos em locais distintos e o primeiro intacto.

**Dados e contratos**:

- [data-model.md](./data-model.md): `FeatureContract`.
- [contracts/post-processor.md](./contracts/post-processor.md): seções 5 e 6 (persistência, leitura e retenção).
- [contracts/generated-tree.md](./contracts/generated-tree.md): seção 3 (local do contrato).
- [quickstart.md](./quickstart.md): cenário 5.

**Validação**:

- 10 de 10 arquivos de contrato no local por funcionalidade.
- 0 arquivos no local compartilhado antigo.
- 1 contrato por funcionalidade; o segundo não sobrescreve o primeiro.
- O contrato da primeira funcionalidade permanece byte a byte igual.

**Riscos**:

- `generator-03` sobrescrever contrato existente: mitigado pela escrita sem sobrescrita.
- `snippet-20` remover o pacote errado: mitigado pela derivação a partir do pacote base e do `entity_package_name`.
- Contrato ausente deixar testes que falham: mitigado pela remoção do pacote.

## Fase 6 — Derivação única do caminho do contrato

**Objetivo**: garantir que persistência do contrato, geração dos testes de esquema e retenção do pacote de contrato usem a mesma derivação de caminho.

**Depende de**: Fase 5.

**Fronteiras técnicas**:

- Uma única função `resolveContractFolder(...)` em `body-14` do parcial.
- A função recebe a raiz (`src/test/resources` ou `src/test/java`) e devolve o mesmo sufixo `<pacote base>/<entityFolder>/contract` sob ela.
- `generator-03`, `generator-04` e `snippet-20` chamam essa função; nenhum deles monta o caminho à mão.
- Nenhum caminho fixo ou duplicado.

**Entregáveis**:

- Função única de derivação no parcial.
- Refatoração dos três consumidores; `generator-04` e `snippet-20` usam as duas raízes.
- Verificação de que o sufixo é o mesmo quando o pacote muda.

**Passos técnicos**:

1. Criar `resolveContractFolder(Path root, String pacoteBase, String entityFolder)` em `body-14`, normalizando pontos em barras no pacote base e no `entityFolder`.
2. Trocar os caminhos inline de `generator-03`, `generator-04` e `snippet-20` pela chamada da função com a raiz certa: `srcTestResources` para o JSON, `srcTestJava` para os arquivos de teste e a retenção.
3. Remover qualquer literal `contracts/contract.json` do parcial.
4. Demonstrar com dois valores de `entity_package_name`; os três consumidores devem acompanhar o mesmo sufixo de pacote.
5. Registrar no log o caminho resolvido uma única vez.

**Dados e contratos**:

- [data-model.md](./data-model.md): `ContractPathDerivation`.
- [contracts/post-processor.md](./contracts/post-processor.md): seção 6 (derivação única).
- [quickstart.md](./quickstart.md): cenário 6.

**Validação**:

- 1 derivação e 0 caminhos divergentes.
- Mudar o pacote da entidade e conferir que persistência, testes de esquema e retenção mudam juntos, cada um com sua raiz.
- 0 ocorrências de caminho fixo no parcial.

**Riscos**:

- Um consumidor continuar com caminho inline: mitigado pela varredura e pela suíte de composição.
- A função receber pacote vazio: mitigada pela validação de pacote conhecido.

## Fase 7 — Pós-processador próprio do parcial

**Objetivo**: ajustar a aplicação existente a partir da raiz do diretório de saída, sem depender de opções que o parcial não declara.

**Depende de**: Fase 6.

**Fronteiras técnicas**:

- O compositor monta o pós-processador a partir de fragmentos copiados e adaptados.
- A raiz é `outputDirectory/<artifactId>` quando essa pasta tem `pom.xml`; senão `outputDirectory` quando ele tem `pom.xml`; senão `outputDirectory/<artifactId>`.
- O parcial não declara `enable_folder_src_test_java` nem qualquer opção fora das 9.
- O log do pós-processamento é controlado pela função própria do parcial.

**Entregáveis**:

- Compositor completo com a ordem canônica dos fragmentos.
- Função de log própria, lida de uma propriedade de sistema interna (não é opção do catálogo).
- Validação de marcadores e imports do compositor.
- Demonstração de log ligado e desligado.

**Passos técnicos**:

1. Definir no compositor a ordem: `body-01` a `body-07`, `VARIABLES`, `GENERATORS`, `SNIPPETS`, `body-11` a `body-14`. A guarda entra como `body-08`, entre `body-07` e `VARIABLES`, na Fase 8.
2. Implementar `partialPostGenerateLogEnabled()` lendo `System.getProperty("eda.feature.post.generate.log", "false")`.
3. Substituir qualquer leitura de `show_archetype_post_generate_log` pela função do parcial.
4. Resolver a raiz com a regra do plugin e usá-la em todos os caminhos.
5. Validar que nenhum fragmento cita opção fora das 9 + `package` e exigir os três grupos (`VARIABLES`, `GENERATORS`, `SNIPPETS`) não vazios, como no shell. Antes da Fase 7, o compositor tolera grupo vazio; a partir daqui, não.
6. Demonstrar o parcial com `-Deda.feature.post.generate.log=true` e `false`.

**Dados e contratos**:

- [data-model.md](./data-model.md): `PostProcessor` e `PartialLogControl`.
- [contracts/post-processor.md](./contracts/post-processor.md): seções 1 a 3.
- [quickstart.md](./quickstart.md): cenário 7.

**Validação**:

- O pós-processamento roda na raiz da aplicação.
- 0 arquivos aparecem numa pasta com o nome do identificador sentinela.
- O log liga e desliga sem erro.
- Nenhuma opção não declarada é lida.

**Riscos**:

- O compositor perder um fragmento: mitigado pela validação de marcadores e imports.
- O log depender de opção do shell: mitigado pela função própria.
- A raiz apontar para a pasta sentinela: mitigada pela regra `pom.xml` primeiro.

## Fase 8 — Guarda de pacote e limpeza segura

**Objetivo**: impedir que uma geração parcial escreva numa aplicação incompatível, seja por pacote base divergente, seja por ausência de pasta de testes.

**Depende de**: Fase 7.

**Fronteiras técnicas**:

- A guarda roda no pós-processador, depois da cópia do plugin e antes dos geradores `generator-01` a `generator-04`.
- A guarda lê a entrada da aplicação e compara o `package` encontrado com o `package` informado.
- Em divergência ou ausência, remove apenas os 4 arquivos principais e os 10 de contrato recém-copiados e os diretórios vazios.
- A guarda não apaga arquivos pré-existentes.
- A pasta de testes é considerada presente quando `src/test/resources` existe como diretório. O shell apaga essa pasta quando `enable_folder_src_test_java=false`, e o parcial não a cria antes da guarda; por isso ela é um marcador confiável mesmo depois da cópia.

**Entregáveis**:

- `body-08-partial-guard.groovy` e a entrada correspondente no `SECTIONS` do compositor.
- Função de limpeza segura reutilizável.
- Mensagens claras para pacote divergente, entrada ausente e pasta de testes ausente.
- Demonstração com arquivos pré-existentes.

**Passos técnicos**:

1. Criar `body-08-partial-guard.groovy` e registrá-lo no compositor entre `body-07` e `VARIABLES`.
2. Localizar exatamente 1 `ApiStarter.java` em `src/main/java` e ler a declaração `package`.
3. Comparar com `properties?.package`; se ausente, duplicado ou divergente, falhar.
4. Verificar se `src/test/resources` existe como diretório; se não existir, falhar.
5. Construir a lista fechada dos 14 caminhos gerados.
6. Remover os 14 arquivos existentes e, de baixo para cima, os diretórios vazios; parar antes de `src/main/java`; remover `src/test/java` se ficar vazia.
7. Lançar exceção com a regra, o caminho examinado e a ação esperada.
8. Demonstrar com uma aplicação que tem arquivos pré-existentes: a falha mantém os arquivos e remove só o que o parcial gerou.

**Dados e contratos**:

- [data-model.md](./data-model.md): `GenerationAttempt`, `GuardResult` e `CleanupSet`.
- [contracts/invocation-and-guard.md](./contracts/invocation-and-guard.md): seções 5 e 6 (guarda e limpeza).
- [quickstart.md](./quickstart.md): cenário 8.

**Validação**:

- Pacote divergente falha com mensagem clara.
- Arquivos pré-existentes permanecem intactos.
- Os 4 principais e os 10 de contrato gerados não existem após a falha.
- Diretórios vazios removidos.
- Aplicação sem pasta de testes falha e limpa o que gerou.

**Riscos**:

- A guarda rodar depois dos geradores e deixar arquivos extras: mitigado pela ordem `body-08` antes de `VARIABLES` e `GENERATORS`.
- A limpeza apagar arquivo alheio: mitigada pela lista fechada de 14 caminhos.
- `outputDirectory` sem `pom.xml` criar a pasta sentinela: a guarda falha por ausência de `ApiStarter`; a remoção da pasta é manual e documentada.
- A pasta de testes criada pelo plugin mascarar a ausência: mitigada pelo marcador `src/test/resources`, que o parcial não cria antes da guarda.

## Fase 9 — Migração do shell para o contrato por funcionalidade

**Objetivo**: alinhar o caminho completo ao novo local do contrato, sem alterar a documentação histórica.

**Depende de**: Fase 8.

**Fronteiras técnicas**:

- O shell passa a gerar e ler o contrato em `src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json`.
- O shell continua exigindo `enable_folder_src_test_java=true` para persistir o contrato.
- O caminho antigo `src/test/resources/contracts/contract.json` desaparece do código e da documentação corrente.
- A documentação histórica não é alterada.

**Entregáveis**:

- `resolveContractFolder(...)` em `body-14` do shell.
- `generator-03`, `generator-04` e `snippet-20` do shell no novo caminho.
- `ContractJson` do shell com caminho absoluto derivado do próprio pacote.
- Comentário de `entity_contract_file_path` atualizado.
- Suítes e fixtures existentes atualizadas.

**Passos técnicos**:

1. Adicionar a função única de derivação em `body-14` do shell.
2. Atualizar `generator-03` para gravar em `<srcTestResources>/<pacote base>/<entity_folder>/contract/contract.json`, manter a guarda `enable_folder_src_test_java=true` e não sobrescrever um destino existente.
3. Atualizar `generator-04` e `snippet-20` para usar a função.
4. Trocar `CONTRACT_RESOURCE = "/contracts/contract.json"` por:
   ```java
   public static final String CONTRACT_RESOURCE =
           "/" + ContractJson.class.getPackageName().replace('.', '/') + "/contract.json";
   ```
5. Atualizar o comentário de `property-20-entity_contract_file_path.xml`.
6. Atualizar as suítes e fixtures que fixam o caminho antigo: `CatalogSyncContractTest`, `ContractSchemaTestGeneratorTest`, `ContractTestLayoutTest`, `PostProcessorPipelineTest`, `SnippetContractSchemaTestTest`, `SnippetEntityContractTest` e `BodyVariablesTest`.
7. Atualizar os fixtures `entity-contract` e `custom-attributes/verify.groovy`.
8. Demonstrar o shell com 1 funcionalidade e a fixture de contrato com 43 testes verdes.

**Dados e contratos**:

- [data-model.md](./data-model.md): `FeatureContract` e `ContractPathDerivation`.
- [contracts/post-processor.md](./contracts/post-processor.md): seção 7 (migração do shell).
- [contracts/generated-tree.md](./contracts/generated-tree.md): seção 3 (local do contrato).
- [quickstart.md](./quickstart.md): cenário 9.

**Validação**:

- O contrato do shell aparece no local por funcionalidade.
- As suítes e fixtures terminam verdes, incluindo os 43 testes da fixture de contrato.
- 0 referências ao caminho antigo no código e na documentação corrente.
- A documentação histórica permanece inalterada.

**Riscos**:

- Uma suíte ainda fixar o caminho antigo: mitigado pela varredura e pela atualização da lista.
- O `ContractJson` do shell divergir do parcial além do planejado: mitigado pela comparação dos 9 idênticos e do décimo normalizado.
- A migração tocar documento histórico: mitigado pela lista fechada de documentos correntes.

## Fase 10 — Validação de entrada e acionamento seguro

**Objetivo**: rejeitar entradas que quebram a geração parcial e orientar o operador.

**Depende de**: Fase 9.

**Fronteiras técnicas**:

- `entity_package_name` é um nome simples, sem pontos, no formato `^[a-z][a-z0-9_]*$`.
- O acionamento aponta para a raiz da aplicação e usa um identificador sentinela para forçar o modo raiz.
- Os atributos customizados são informados explicitamente; a ausência usa `enable_custom_entity_attributes=false`.
- As mensagens dizem qual regra falhou, qual caminho foi examinado e o que corrigir.

**Entregáveis**:

- Validação de `entity_package_name` no descritor e na guarda.
- Documentação do comando com sentinela.
- Mensagens claras para nome inválido, sentinela e atributos ausentes.
- Demonstração com nome inválido e nome válido.

**Passos técnicos**:

1. Confirmar a regex `^[a-z][a-z0-9_]*$` no fragmento de `entity_package_name` do parcial.
2. Revalidar o nome na guarda, antes dos geradores, e usar a limpeza segura em caso de falha.
3. Documentar o identificador sentinela e a ordem dos parâmetros do comando.
4. Garantir que a ausência de atributos customizados use `enable_custom_entity_attributes=false` e não deixe lixo.
5. Demonstrar:
   - nome com ponto falha com mensagem clara e sem resíduo;
   - nome simples gera exatamente 1 pacote;
   - atributos ausentes usam o padrão `false`.

**Dados e contratos**:

- [data-model.md](./data-model.md): `ReusedOption`, `GenerationAttempt` e `InputValidation`.
- [contracts/invocation-and-guard.md](./contracts/invocation-and-guard.md): seções 2, 4, 6 e 8.
- [quickstart.md](./quickstart.md): cenário 10.

**Validação**:

- Nome com ponto falha com limpeza e mensagem clara.
- Nome simples passa e gera 1 pacote.
- Sem atributos customizados, o padrão é `false`.
- 0 pastas com o nome do sentinela.

**Riscos**:

- A regex do descritor e a da guarda divergirem: mitigado por uma única constante compartilhada na suíte.
- O operador chamar o plugin sem o sentinela e criar pasta: mitigado pela documentação e pela demonstração.

## Fase 11 — Suítes do parcial e fixture própria

**Objetivo**: proteger o contrato do parcial com verificações automáticas e um cenário fixo.

**Depende de**: Fase 10.

**Fronteiras técnicas**:

- As suítes ficam no módulo raiz, que já tem o runner e o classpath de teste.
- O módulo parcial não declara dependência de teste.
- A fixture do parcial tem contagens esperadas de arquivos e pacotes.
- Nenhuma contagem de verificações é publicada no README.

**Entregáveis**:

- `PartialModuleDefinitionTest`: GAV, `partial=true`, 9 opções, 2 conjuntos, 14 modelos, 9 contratos idênticos, diferença controlada do `ContractJson`, ausência do caminho antigo, sem opção nova.
- `PartialInvocationGuardTest`: sentinela, raiz, guarda, limpeza e mensagens.
- `PartialPostProcessorCompositionTest`: ordem, marcadores, imports, log e ausência de opção não declarada.
- `PartialPostProcessorBehaviorTest`: POM mínimo, derivação única, `generator-03/04`, `snippet-20`.
- `PartialTemplatesTest`: 4 principais e 10 de contrato com lombok/custom ligados e desligados.
- `PartialHarness`: helper de montagem e execução.
- Fixture `src/test/resources/partial/partial-feature/` com `scenario.properties`, `sample-contract.json` e `expected-tree.txt`.
- Checagem opt-in do JAR instalado: descritor achatado sem `DOCTYPE`, 9/2, 14 modelos e nenhuma dependência de teste.

**Passos técnicos**:

1. Criar as 5 suítes e o helper em `src/test/archetype-post-generate/`.
2. Registrar as suítes no runner.
3. Atualizar `CoverageRegistryTest` para reconhecer o helper e os novos assets.
4. Criar a fixture `partial-feature` com as 9 opções, um contrato de amostra e as contagens esperadas.
5. Rodar `mvn -B test` e conferir todas as suítes verdes.
6. Introduzir uma alteração indevida no descritor ou na guarda e confirmar que a suíte falha.

**Dados e contratos**:

- [contracts/verification-suites.md](./contracts/verification-suites.md): seções 2 a 4.
- [data-model.md](./data-model.md): `VerificationSuite` e `Fixture`.
- [quickstart.md](./quickstart.md): cenário 11.

**Validação**:

- Todas as suítes do parcial verdes.
- A fixture gera o número esperado de arquivos e pacotes.
- Uma alteração indevida no descritor ou na guarda faz a verificação falhar.
- A checagem opt-in do JAR instalado confere o descritor achatado sem `DOCTYPE`.

**Riscos**:

- A suíte duplicar regras do shell e ficar frágil: mitigado pelo uso do harness e de comparações normalizadas.
- A fixture depender de artefato em cache: mitigado pela instalação limpa antes da execução.
- O módulo parcial ganhar dependência de teste: mitigado pela regra de arquitetura.

## Fase 12 — Teste ponta a ponta, integração contínua e documentação corrente

**Objetivo**: provar o fluxo completo numa aplicação real e manter a entrega protegida e documentada.

**Depende de**: Fase 11.

**Fronteiras técnicas**:

- O cenário combinado gera o shell com 1 funcionalidade, instala o parcial e acrescenta 1 segunda funcionalidade.
- A autenticação fica desligada e a pasta de testes ligada.
- O teste de fumaça inicia a aplicação em porta aleatória e chama as rotas `/api/clientes` e `/api/produtos` (API: Interface de Programação de Aplicações; exemplo: o endereço que um programa chama para pedir dados).
- A integração contínua instala o módulo, roda as suítes do parcial e o teste ponta a ponta.
- O gate de cobertura cobre apenas o código principal do shell.
- O README, a documentação de inferência de opções e o comentário da opção do contrato são atualizados.

**Entregáveis**:

- `CombinedScenarioTest.groovy` opt-in com `-Deda.combined=true`.
- `ci.yml` com a ordem shell → parcial → combinado → fixtures → opt-in.
- README e documentos correntes atualizados.
- Varredura final do caminho antigo.

**Passos técnicos**:

1. Criar `CombinedScenarioTest` com pasta temporária, geração do shell com Cliente (`Long:id,String:nome`, autenticação desligada, pasta de testes ligada, contrato próprio), instalação do parcial, inclusão de Produto com os mesmos atributos e contrato próprio, e conferência da árvore. A suíte retorna cedo quando `eda.combined` não é `true`.
2. Comparar o POM antes/depois; exigir 1 POM e 0 seções do módulo.
3. Rodar `mvn -B test` no app; os testes de contrato das duas funcionalidades passam.
4. Empacotar e iniciar o app com H2 em memória e porta livre; chamar `POST`/`GET` de `/api/clientes` e `/api/produtos`.
5. Encerrar o processo no `finally` e limpar a pasta temporária.
6. Atualizar o CI na ordem:
   ```text
   1. mvn -B clean install "-Darchetype.test.skip=true"
   2. mvn -B -f feature-archetype/pom.xml clean install
   3. mvn -B test "-Deda.combined=true"
   4. mvn -B clean integration-test
   5. mvn -B test "-Deda.verify.installed.jar=true"
   ```
7. Atualizar o README com o artefato, o comando, as 9 opções, os 2 conjuntos, os caminhos, o contrato por funcionalidade e o aviso sobre o POM.
8. Atualizar os dois documentos correntes do procedimento e o comentário da opção.
9. Varrer o código e a documentação correntes por `src/test/resources/contracts/contract.json`; exigir 0 ocorrências.
10. Conferir que os documentos históricos e o mapa do projeto estão intactos.

**Dados e contratos**:

- [contracts/verification-suites.md](./contracts/verification-suites.md): seções 5 e 6.
- [contracts/public-docs.md](./contracts/public-docs.md): seções 1 a 4.
- [quickstart.md](./quickstart.md): cenário 12.

**Validação**:

- 1 pacote novo; 0 aplicações, 0 descritores de build e 0 autenticações duplicadas.
- Árvore da aplicação intacta, exceto o pacote novo e o contrato novo.
- Testes verdes; as duas rotas respondem.
- Integração contínua verde.
- Documentação corrente descreve o novo local e o uso do parcial.

**Riscos**:

- O combinado ficar instável por porta, processo ou H2: mitigado por porta livre, timeout, `destroy` no `finally` e H2 em memória.
- O README publicar contagem de verificações: mitigado pela revisão e pela suíte de documentação.
- A Fase 2 antecipar a Fase 3 do roadmap: mitigado pela duplicação registrada e pela ausência de fonte única.

## Etapa 0: Pesquisa e decisões

O resultado está em [research.md](./research.md). As decisões são:

- **D1**: o parcial é um projeto Maven separado em `feature-archetype/`, com `pom.xml` próprio e catálogo montado por `xml-maven-plugin`, fora do build raiz; instalação `mvn -B -f feature-archetype/pom.xml clean install`.
- **D2**: o parcial é acionado por `mvn archetype:generate` direto na raiz da aplicação, com `artifactId` sentinela; o plugin usa a raiz quando ela tem `pom.xml` e a pasta do sentinela não tem POM; se a pasta do sentinela tiver POM, usa a pasta.
- **D3**: o plugin parcial não sobrescreve arquivo existente; ele falha com `OutputFileExists`. A guarda roda no pós-processador, depois da cópia e antes dos geradores, e limpa os 14 arquivos.
- **D4**: o parcial tem 14 modelos copiados; 9 dos 10 de contrato são idênticos ao shell; o `ContractJson` difere só na localização.
- **D5**: o contrato fica em `src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json`; a derivação é única no parcial e no shell.
- **D6**: o pós-processador do parcial tem compositor, fragmentos e função de log próprios; não lê opção fora das 9.
- **D7**: o shell migra para o novo local; documentos históricos não são tocados.
- **D8**: as verificações ficam no módulo raiz; a fixture é própria; o combinado é opt-in; o CI instala shell e parcial.
- **D9**: o POM mínimo tem só cinco elementos; o merge é aceito, mas nenhuma seção do módulo vaza.
- **D10**: `entity_package_name` do parcial é validado com `^[a-z][a-z0-9_]*$`; o sentinela e os atributos explícitos fazem parte do acionamento seguro.

Não há `NEEDS CLARIFICATION` em aberto.

## Etapa 1: Desenho e contratos

- [data-model.md](./data-model.md): entidades, relações, invariantes e transições.
- [contracts/generated-tree.md](./contracts/generated-tree.md): árvore antes/depois, caminhos, raiz e fronteira do POM.
- [contracts/invocation-and-guard.md](./contracts/invocation-and-guard.md): chamada, sentinela, catálogo, guarda e limpeza.
- [contracts/post-processor.md](./contracts/post-processor.md): composição, derivação do contrato, geradores, log e migração do shell.
- [contracts/verification-suites.md](./contracts/verification-suites.md): suítes, fixture, comandos e CI.
- [contracts/public-docs.md](./contracts/public-docs.md): README, procedimento e comentário da opção.
- [quickstart.md](./quickstart.md): roteiro de validação passo a passo.

**Reavaliação pós-desenho**: os contratos não introduzem dependência nova de produção, não alteram as 35 opções e 18 conjuntos do shell, não corrigem a limitação de pacote com pontos no shell e não tocam o comportamento do CRUD ou da autenticação. Os seis princípios continuam atendidos.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Roadmap | Plano de longo prazo em etapas; exemplo: Fase 1, Fase 2, Fase 3. | Summary; Faseamento |
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica. | Summary |
| C2 | Monolito modular em que cada parte é um pacote dentro de uma única aplicação. | Summary |
| C1 | Topologia em que cada parte é uma biblioteca separada; fica fora desta feature. | Summary |
| Funcionalidade (feature) | Parte do produto que entrega um comportamento de negócio; exemplo: cadastro de clientes. | Summary; Fases 1 a 12 |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica; exemplo: o pacote de clientes. | Summary; Fase 1 |
| Pacote base | Prefixo dos pacotes da aplicação; exemplo: `br.com.petshopfeliz`. | Technical Context; Fase 5 |
| Descritor de build | Arquivo que declara como o projeto é compilado e empacotado; exemplo: o POM. | Summary; Fase 3 |
| POM | Project Object Model: arquivo de configuração do Maven; exemplo: o arquivo que lista dependências e plugins. | Technical Context; Fase 3 |
| GAV | Grupo, artefato e versão que identificam um artefato Maven; exemplo: `com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT`. | Fase 1 |
| Conjunto de arquivos (fileset) | Grupo de arquivos que o gerador copia junto; exemplo: o grupo dos testes de contrato. | Summary; Fase 1 |
| Pós-processador | Programa que ajusta o projeto depois da geração; exemplo: o programa que persiste o contrato. | Summary; Fase 7 |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: o cenário `entity-contract`. | Technical Context; Fase 11 |
| Suíte de verificação | Conjunto de verificações automáticas que interrompem a construção quando uma regra é violada. | Technical Context; Fase 11 |
| Contrato | Descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade. | Summary; Fase 5 |
| Opção (flag) | Escolha passada ao gerador para ligar ou desligar uma capacidade; exemplo: ligar ou desligar o lombok. | Summary; Fase 2 |
| Shell (casca) | Estrutura inicial comum de uma aplicação, antes de receber novas funcionalidades. | Summary; Fase 9 |
| Módulo independente | Parte do gerador que é construída e instalada sozinha, sem depender do build principal. | Summary; Fase 1 |
| JAR | Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato instalável do molde. | Technical Context |
| CI | Continuous Integration: execução automática do build e dos testes a cada mudança; exemplo: o fluxo que roda no GitHub Actions. | Technical Context; Fase 12 |
| JUnit | Biblioteca de testes para Java; exemplo: a biblioteca que executa os testes das classes. | Technical Context |
| Groovy | Linguagem de programação usada nos scripts do build; exemplo: o script que compõe o pós-processador. | Technical Context |
| Maven | Ferramenta de build que compila, testa e empacota; exemplo: o comando `mvn install`. | Technical Context |
| Velocity | Motor de modelos que substitui variáveis nos arquivos; exemplo: o programa que preenche o nome da entidade. | Technical Context |
| XML | eXtensible Markup Language: formato de texto com marcações para dados; exemplo: o catálogo de opções. | Technical Context |
| JSON | JavaScript Object Notation: formato de texto para dados estruturados; exemplo: o contrato de uma funcionalidade. | Technical Context |
| OOP | Object-Oriented Programming: programação orientada a objetos; exemplo: classes com dados e comportamentos. | Technical Context |
| Híbrido | Paradigma que mistura estilos; exemplo: scripts Groovy mais modelos Java. | Technical Context |
| MVP | Minimum Viable Product: menor versão que entrega valor; exemplo: a primeira fatia ponta a ponta. | Faseamento |
| Parcial | Gerador que acrescenta apenas uma parte a um projeto existente; exemplo: gerar só o pacote de uma nova funcionalidade. | Summary |
| Oráculo de teste | Referência usada para comparar resultados; exemplo: gerar o app completo para conferir o parcial na Fase 4 do roadmap. | Summary |
| Guarda | Verificação automática que impede um estado indesejado; exemplo: falhar quando o pacote não coincide. | Summary; Fase 8 |
| Lombok | Biblioteca que gera getters e setters automaticamente; exemplo: evita escrever à mão os métodos de acesso. | Summary; Fase 4 |
| Enum | Lista fechada de valores; exemplo: status `ATIVO` ou `INATIVO`. | Fase 4 |
| CRUD | Create, Read, Update, Delete: criar, ler, atualizar e apagar registros. | Fase 4 |
| API | Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro. | Fase 12 |
| E2E | End-to-End: teste do fluxo completo, do início ao fim; exemplo: gerar o app, acrescentar a funcionalidade e chamar as rotas. | Fase 12 (como "teste ponta a ponta") |
| Sentinela | Nome inexistente usado só para forçar o modo raiz da geração. | Summary; Fase 1 |
| Limpeza | Remoção dos arquivos recém-gerados; exemplo: apagar os 14 arquivos da funcionalidade que falhou. | Fase 8 |
| Cenário combinado | Teste que executa o fluxo completo, do início ao fim; exemplo: gerar o app, acrescentar a segunda funcionalidade e chamar as rotas. | Fase 12 |
| Documentação histórica | Registros de ciclos antigos que não devem ser reescritos; exemplo: specs arquivadas. | Fase 9 |
| Gate de cobertura | Verificação automática que exige uma porcentagem mínima de código testado. | Fase 12 |
| Mapa do projeto | Documentos que descrevem a estrutura do projeto; exemplo: os gráficos de dependência. | Fase 12 |
