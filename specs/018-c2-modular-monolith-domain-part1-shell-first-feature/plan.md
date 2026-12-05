# Implementation Plan: Shell C2 + Primeira Funcionalidade no Gerador de Aplicações

**Branch**: `018-c2-modular-monolith-domain-part1-shell-first-feature` | **Date**: 2026-12-03 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/018-c2-modular-monolith-domain-part1-shell-first-feature/spec.md`

**Note**: Este plano foi criado do zero (STATUS DO ARTEFATO: CRIAÇÃO). Ele cobre as três fases especificadas, mas somente a Fase 1 é executada neste ciclo.

## Summary

A feature muda a forma da aplicação gerada. Hoje o gerador cria uma aplicação por entidade e concentra entrada, configuração e autenticação dentro da pasta da entidade. O alvo é o shell C2: uma aplicação, um descritor de build, uma entrada no pacote base, a infraestrutura compartilhada uma única vez e a primeira funcionalidade como pacote.

A abordagem técnica move os templates da entrada e da configuração para a raiz do pacote base; mantém o CRUD na funcionalidade; divide as 7 classes de autenticação em 4 genéricas no núcleo e 3 vinculadas à entidade na funcionalidade; espelha os testes nos mesmos pacotes do código principal; concentra os testes de contrato em um único local da funcionalidade; e ajusta o pós-processador, as suítes, as fixtures e o README. As 35 opções, os 18 conjuntos de arquivos, os 29 arquivos do procedimento empacotado e o comportamento atual são preservados.

O trabalho tem exatamente 3 fases. A Fase 1 entrega o shell C2 e a primeira funcionalidade. A Fase 2 cria o caminho parcial para acrescentar novas funcionalidades. A Fase 3 unifica a origem dos modelos. Este ciclo executa somente a Fase 1; as Fases 2 e 3 ficam especificadas para ciclos futuros.

## Technical Context

**Language/Version**: Java 17 na constitution (documento com os princípios obrigatórios do projeto); JDK 21 no CI (Continuous Integration: execução automática do build a cada mudança); Maven 3.9.x, validado com 3.9.16; Groovy 4.0.28; templates Java, Markdown e JSON. Fontes: `.specify/memory/constitution.md`, `pom.xml`, `README.md` e `.github/workflows/ci.yml`.

**Primary Dependencies**: Maven Archetype Plugin 3.4.1; `archetype-packaging` 3.4.1; `xml-maven-plugin` 1.2.1; `groovy-maven-plugin` 2.1.1; Groovy 4.0.28; `groovy-json` 4.0.28; JUnit 4.13.2; Velocity 2.4.1 em escopo de teste. Nenhuma dependência nova é necessária. Fonte: `pom.xml`.

**Storage**: sistema de arquivos e JAR (Java ARchive: arquivo compactado com código e recursos); o artefato não usa banco de dados. O armazenamento da aplicação gerada não é alterado por esta feature. Fontes: `specs/017-recompose-procedure-files/plan.md` e `spec.md`.

**Testing**: 46 suítes Groovy registradas no runner (programa que executa as suítes) — 48 arquivos, incluindo 2 auxiliares — em `src/test/archetype-post-generate/`; 26 fixtures (cenários fixos com uma combinação de opções) em `src/test/resources/projects/`; testes do projeto gerado em JUnit 5. Comandos de aceite: `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Fontes: `pom.xml`, `README.md`, `src/test/groovy/run-archetype-post-generate-tests.groovy` e contagem dos diretórios.

**Target Platform**: JAR consumido por agentes (programas que leem instruções e executam tarefas) e operadores; Windows e POSIX (família de sistemas operacionais parecidos com Unix/Linux); CI em `windows-latest` com JDK 21. Fontes: `.github/workflows/ci.yml`, `README.md` e `specs/017-recompose-procedure-files/plan.md`.

**Project Type**: archetype Maven (molde que gera projetos) e promptware (conjunto de instruções em texto que um agente lê); um único módulo Maven, sem agregador (descritor de build que agrupa vários módulos). Fontes: `pom.xml`, `README.md` e `spec.md`.

**Performance Goals**: a feature não tem meta de desempenho própria. A guarda de regressão de no máximo 10% sobre a linha de base local de `mvn -B test`, registrada no plano 015, permanece informativa e não é critério de aceite. Decisão em `research.md` (D1). Fontes: `spec.md` e `specs/017-recompose-procedure-files/plan.md`.

**Constraints**: preservar 35 opções e 18 conjuntos de arquivos; preservar os 29 arquivos do procedimento empacotado; manter o destino `<outputDir>/<artifactId>` (diretório de saída e identificador do artefato); compilar em Java 17 e 21; não introduzir opção, valor de configuração ou biblioteca nova; não migrar projetos já gerados; preservar o comportamento do CRUD (Create, Read, Update, Delete: criar, ler, atualizar e apagar registros) e da autenticação; executar somente a Fase 1 neste ciclo; não reordenar, agrupar ou subdividir as fases; não declarar a Fase 1 como MVP (Minimum Viable Product: menor versão que entrega valor); manter C1 (topologia em que cada parte é uma biblioteca separada) fora deste ciclo. Fontes: `spec.md` e `.specify/memory/constitution.md`.

**Scale/Scope**: 3 fases especificadas; 1 fase executada; 1 aplicação por geração; 1 funcionalidade nesta fase; 4 peças de autenticação genérica e 3 vinculadas à entidade; 35 opções e 18 conjuntos de arquivos preservados; 29 arquivos de procedimento inalterados; 46 suítes e 26 fixtures existentes. Fontes: `spec.md`, `README.md` e contagem dos diretórios.

**Paradigma**: HÍBRIDO. O projeto combina scripts Groovy, templates Java e templates de texto.

**Sources**: `.specify/memory/constitution.md`; `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/spec.md`; `specs/017-recompose-procedure-files/plan.md`; `README.md`; `pom.xml`; `.github/workflows/ci.yml`; `src/test/groovy/run-archetype-post-generate-tests.groovy`; `src/test/archetype-post-generate/`; `src/test/resources/projects/`; `src/main/resources/archetype-resources/`; `src/main/resources/META-INF/maven/archetype_metadata_required_properties/`; `src/main/resources/META-INF/maven/archetype_metadata_filesets/`; `src/main/resources/META-INF/archetype_post_generate_body/`; `src/main/resources/META-INF/archetype_post_generate_snippets/`; `src/main/resources/META-INF/archetype_post_generate_generators/`.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio | Como o plano se relaciona | Status |
|---|---|---|
| I. Modularidade por Chave de Ativação | A autenticação continua inteiramente controlada por `enable_jwt_authentication`: com a opção desligada, as 4 peças genéricas, as 3 peças vinculadas à entidade e o par de chaves são removidos. Nenhuma capacidade opcional nova é criada e nenhuma opção muda de comportamento. | ✅ PASS |
| II. Convenção Fixa de Nomenclatura para Artefatos de Extensão | Os fragmentos do pós-processador continuam com os prefixos `body-`, `snippet-` e `generator-`; os templates movidos ficam dentro de `archetype-resources/` e não são artefatos de extensão. Nenhum arquivo de extensão é renomeado. | ✅ PASS |
| III. Pacote por Funcionalidade no Código Gerado | O CRUD, seus controllers e endpoints, a entidade e a autenticação vinculada à entidade ficam na funcionalidade. O núcleo recebe apenas configuração, definições de rotas compartilhadas e a autenticação genérica. A decisão de clarificação fixou essa fronteira. | ✅ PASS |
| IV. Binding Duplo de Configuração Externalizada | As classes de binding e os testes apenas mudam de pasta; as variantes imutável e mutável continuam existindo e testadas de forma independente. Nenhuma propriedade externalizada é criada ou alterada. | ✅ PASS |
| V. Credenciais Nunca Entram no Repositório | Nenhuma credencial ou segredo é introduzido. As fixtures continuam lendo apenas arquivos locais e o par de chaves de teste já existente. | ✅ PASS |
| VI. Validar Antes de Culpar o Código | A verificação final exige `mvn -B clean install "-Darchetype.test.skip=true"` antes da checagem opt-in do JAR instalado. Se o artefato estiver velho, a correção é reinstalar e repetir. | ✅ PASS |

**Reavaliação pós-desenho**: depois de definir `research.md`, `data-model.md`, `contracts/` e `quickstart.md`, os seis princípios continuam atendidos. Não há violação a justificar no Complexity Tracking.

## Project Structure

### Documentation (this feature)

```text
specs/018-c2-modular-monolith-domain-part1-shell-first-feature/
├── plan.md              # Este arquivo
├── research.md          # Fase 0: decisões técnicas
├── data-model.md        # Fase 1: entidades e invariantes
├── quickstart.md        # Fase 1: roteiro de validação
├── contracts/
│   ├── generated-tree.md        # Árvore gerada e mapa de movimentação
│   ├── post-processor.md        # Variáveis, remoções e composição
│   ├── verification-suites.md   # Suítes, fixtures e comandos
│   └── public-docs.md           # README em quatro pontos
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
src/
├── main/
│   └── resources/
│       ├── META-INF/
│       │   ├── maven/
│       │   │   ├── archetype_metadata_filesets/
│       │   │   │   └── fileset-16-enable_folder_src_test_java-src-test-java.xml   # packaged="true"
│       │   │   └── archetype_metadata_required_properties/                        # 35 arquivos, intactos
│       │   ├── archetype_post_generate_body/
│       │   │   ├── body-06-path-src-main-variables.groovy                         # caminhos do núcleo
│       │   │   ├── body-07-path-src-test-variables.groovy                         # caminhos dos testes
│       │   │   └── body-09-path-security-variables.groovy                         # pasta da autenticação
│       │   ├── archetype_post_generate_snippets/
│       │   │   ├── snippet-01-enable_jwt_authentication.groovy                    # remove as duas partes
│       │   │   ├── snippet-02..12-*.groovy                                        # consomem os caminhos novos
│       │   │   └── snippet-20-contract_schema_test.groovy                         # um único local
│       │   └── archetype_post_generate_generators/
│       │       └── generator-04-contract_schema_tests.groovy                      # mesmo local do snippet-20
│       └── archetype-resources/
│           ├── src/main/java/
│           │   ├── ApiStarter.java                                                # entrada no pacote base
│           │   ├── config/
│           │   │   ├── authentication/                                            # 4 peças genéricas
│           │   │   │   ├── AuthenticationController.java
│           │   │   │   ├── AuthenticationService.java
│           │   │   │   ├── JwtService.java
│           │   │   │   └── SecurityConfig.java
│           │   │   ├── properties/                                                # binding + credenciais
│           │   │   └── routes/                                                    # ApiRoutes + AdminRoutes
│           │   └── __entity_package_name__/                                       # funcionalidade
│           │       ├── __entity_name__.java
│           │       ├── __entity_name__Controller.java
│           │       ├── __entity_name__Repository.java
│           │       ├── __entity_name__Service.java
│           │       ├── __entity_name__AuthenticationRepository.java
│           │       ├── __entity_name__UserDetails.java
│           │       └── __entity_name__UserDetailsService.java
│           └── src/test/java/
│               ├── config/properties/                                             # 10 testes de configuração
│               └── __entity_package_name__/contract/                              # testes de contrato
└── test/
    ├── archetype-post-generate/                                                   # 46 suítes
    │   ├── BodyVariablesTest.groovy
    │   ├── SnippetAuthenticationTest.groovy
    │   ├── SnippetBindingExternalPropertiesTest.groovy
    │   ├── SnippetBindingExternalPropertiesTestTest.groovy
    │   ├── SnippetAbsentPropertyTest.groovy
    │   ├── SnippetContractSchemaTestTest.groovy
    │   ├── PostProcessorPipelineTest.groovy
    │   ├── ReadmeConsistencyTest.groovy
    │   └── demais suítes
    └── resources/
        └── projects/                                                              # 26 fixtures
            ├── basic/verify.groovy
            ├── full/verify.groovy
            ├── minimal/verify.groovy
            ├── defaults-only/verify.groovy
            ├── binding-tests-*/verify.groovy
            ├── external-binding-*/verify.groovy
            └── custom-attributes/verify.groovy
```

**Structure Decision**: o repositório continua com um módulo Maven único. A mudança de produção fica restrita a `src/main/resources/archetype-resources/src/{main,test}/java`, aos fragmentos do pós-processador em `src/main/resources/META-INF/archetype_post_generate_*`, ao `fileset-16` e às suítes/fixtures. A entrada e o núcleo passam a ocupar a raiz do pacote base; a funcionalidade continua em `<pacote base>.<entity_package_name>`. O `pom.xml` do archetype não ganha dependência. O README é atualizado em quatro pontos.

## Complexity Tracking

Nenhuma violação de princípio foi identificada. A tabela de justificativa de complexidade não se aplica.

## Faseamento

FASEAMENTO: DETECTADO (3 fases, via título)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Shell C2 + 1ª feature | US1 | P1 | — | Atualizar as suítes e fixtures existentes |
| Fase 2 | Archetype partial para novas features | US2 | P2 | Fase 1 | Atualizar as verificações existentes |
| Fase 3 | Fonte única dos templates | US3 | P3 | Fase 1, Fase 2 | Atualizar as verificações existentes |

Regras do faseamento:
- A ordem é obrigatória: 1 → 2 → 3.
- Cada fase é implementável, testável e demonstrável isoladamente.
- Nenhuma fase antecipa o escopo de uma fase futura.
- A Fase 2 só começa depois que o shell da Fase 1 estiver completo.
- A Fase 3 só começa depois que o caminho parcial da Fase 2 existir.
- A Fase 1 não é MVP; ela entrega valor próprio e não é descartável.
- Nenhuma fase é renumerada, agrupada ou subdividida.
- Neste ciclo, somente a Fase 1 é executada; as Fases 2 e 3 permanecem apenas especificadas.

## Fase 1 — Shell C2 + 1ª feature

**Objetivo**: fazer a geração atual produzir uma aplicação C2, com a entrada e a infraestrutura compartilhada no pacote base e a primeira funcionalidade em um pacote próprio.

**Artefatos**:
- `src/main/java/ApiStarter.java` — entrada no pacote base.
- `src/main/java/config/authentication/{AuthenticationController,AuthenticationService,JwtService,SecurityConfig}.java` — 4 peças genéricas.
- `src/main/java/config/properties/**` — binding e credenciais no núcleo.
- `src/main/java/config/routes/{ApiRoutes,AdminRoutes}.java` — definições de rotas compartilhadas.
- `src/main/java/__entity_package_name__/{__entity_name__,__entity_name__Controller,__entity_name__Repository,__entity_name__Service,__entity_name__AuthenticationRepository,__entity_name__UserDetails,__entity_name__UserDetailsService}.java` — funcionalidade.
- `src/test/java/config/properties/**` — testes de configuração no núcleo.
- `src/test/java/__entity_package_name__/contract/**` — testes de contrato em um único local da funcionalidade.
- `fileset-16` com `packaged="true"`.
- Fragmentos do pós-processador ajustados.
- Suítes, fixtures e README atualizados.

**Passos técnicos**:
1. Mover `ApiStarter.java` de `__entity_package_name__/ApiStarter.java` para `src/main/java/ApiStarter.java`; trocar o pacote para `${package}` e o `@ConfigurationPropertiesScan` para `${package}.config.properties`.
2. Mover `config/properties/**` e `config/safe_routes/**` de dentro de `__entity_package_name__/` para `src/main/java/config/`; renomear `safe_routes` para `routes`; trocar os pacotes para `${package}.config.properties...` e `${package}.config.routes`.
3. Renomear e mover as 4 peças genéricas de autenticação para `src/main/java/config/authentication/`, removendo as variáveis de entidade dos templates: `SecurityConfig`, `JwtService`, `AuthenticationService` e `AuthenticationController`. O endpoint `/authenticate` e o comportamento permanecem.
4. Mover as 3 peças vinculadas à entidade — `${entity_name}AuthenticationRepository`, `${entity_name}UserDetails` e `${entity_name}UserDetailsService` — para a raiz de `__entity_package_name__/`; remover a pasta `config/` da funcionalidade.
5. Marcar `fileset-16` como `packaged="true"`; mover os 10 testes de configuração para `src/test/java/config/properties/**` e trocar seus pacotes para `${package}.config.properties...`; manter os testes de contrato em `src/test/java/__entity_package_name__/contract/**` com o pacote `${package}.${entity_package_name}.contract`.
6. Ajustar os caminhos do pós-processador: criar `srcMainJavaBaseFolder` e `srcMainJavaConfigFolder`; apontar `folderJwtPath` para o núcleo; trocar as variáveis `...EntityConfig...` por `...Config...` em `body-06`, `body-07` e `body-09`; atualizar os snippets `02` a `12`.
7. Fazer `snippet-01` remover, com a autenticação desligada, a pasta genérica, os 3 arquivos vinculados à entidade e o par de chaves; fazer `snippet-20` e `generator-04` usarem o mesmo caminho `<srcTestJava>/<pacote base>/<entity_package_name>/contract`.
8. Atualizar as suítes e fixtures listadas em `contracts/verification-suites.md`; atualizar o README nos quatro pontos de `contracts/public-docs.md`; executar os quatro comandos de aceite.

**Dados e contratos**: `contracts/generated-tree.md` (árvore e mapa de movimentação); `contracts/post-processor.md` (variáveis, remoções e composição); `contracts/verification-suites.md` (suítes, fixtures e comandos); `contracts/public-docs.md` (README). `data-model.md` fixa as entidades e as invariantes.

**Validação**:
- Gerar com autenticação ligada e desligada; conferir 1 aplicação, 1 `pom.xml`, 1 entrada no pacote base e 1 pacote de funcionalidade.
- Conferir 4 peças genéricas no núcleo, 3 vinculadas à entidade na funcionalidade e 0 pastas `config/` na funcionalidade.
- Conferir os testes de configuração no núcleo e os de contrato em um único local da funcionalidade.
- Conferir o nome da pasta de rotas igual ao pacote e os controllers/endpoints do CRUD na funcionalidade.
- Conferir 35 opções, 18 conjuntos de arquivos e 29 arquivos de procedimento.
- Executar `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`.
- Procurar caminhos antigos nas suítes, fixtures e README e obter 0 ocorrências.

**Riscos**:
- Caminho de teste fora do pacote por causa do `fileset-16`. Mitigação: marcar `packaged="true"` e conferir a árvore gerada.
- Autenticação desligada deixando peça órfã na funcionalidade. Mitigação: `snippet-01` remove as duas partes e o teste cobre os 7 arquivos e as chaves.
- Injeção da autenticação genérica quebrar por depender da entidade. Mitigação: as 4 genéricas não importam classes da funcionalidade; o `UserDetailsService` da funcionalidade é descoberto em tempo de execução.
- Suíte ou fixture esquecer um caminho antigo. Mitigação: varredura global por `myentity/config`, `safe_routes`, `src/test/java/myentity` e `<Entity>/config/authentication`.
- Artefato antigo em cache mascarar o resultado. Mitigação: build limpo e reinstalação antes da checagem opt-in, conforme o Princípio VI.

## Fase 2 — Archetype partial para novas features

**Objetivo**: criar o caminho parcial que acrescenta uma funcionalidade a uma aplicação C2 existente, sem recriar a aplicação, sem duplicar a infraestrutura compartilhada e sem gerar autenticação nova.

**Pré-condição**: Fase 1 completa e shell C2 gerado.

**Fronteiras técnicas**:
- A segunda geração escreve somente o pacote `<pacote base>.<entity_package_name>` da nova funcionalidade: entidade, CRUD, controllers/endpoints e testes de contrato.
- O caminho parcial não escreve `pom.xml`, entrada da aplicação, configuração, rotas compartilhadas nem autenticação.
- A autenticação do shell permanece a única; nenhuma peça nova de autenticação é gerada.
- A funcionalidade anterior permanece intacta; a aplicação continua única, compilando e testando.
- Nenhuma opção nova é criada; o catálogo continua com 35 opções e 18 conjuntos de arquivos.
- O contrato da nova funcionalidade precisa de um local por funcionalidade para não sobrescrever o contrato da primeira; essa decisão de armazenamento pertence ao ciclo da Fase 2.

**Entregáveis**:
- Caminho parcial documentado e executável.
- Templates da funcionalidade reutilizados pelo caminho parcial.
- Verificações que provam 1 pacote novo, 0 aplicações novas, 0 descritores novos, 0 duplicações de infraestrutura e 0 autenticações novas.
- Documentação e suítes atualizadas.

**Validação**:
- Gerar o shell com 1 funcionalidade e acrescentar 1 segunda funcionalidade.
- Conferir exatamente 1 pacote novo; 0 aplicações e 0 `pom.xml` novos; 0 duplicações de núcleo; 0 autenticações novas.
- Chamar as rotas das duas funcionalidades e confirmar as duas respostas.
- Executar os quatro comandos de aceite.

**Riscos**:
- Sobrescrever o shell. Mitigação: o caminho parcial só escreve o pacote da nova funcionalidade.
- Duplicar autenticação. Mitigação: o caminho parcial não emite peças de autenticação.
- Copiar templates da funcionalidade e criar divergência. Mitigação: a Fase 3 unifica a origem.

## Fase 3 — Fonte única dos templates

**Objetivo**: unificar a origem dos modelos para que o caminho completo e o parcial não mantenham cópias divergentes.

**Pré-condição**: Fases 1 e 2 completas.

**Fronteiras técnicas**:
- Existir uma única origem para os templates da funcionalidade e do núcleo.
- O caminho completo e o parcial consomem a mesma origem.
- Verificações comparam as duas saídas e falham se houver divergência.
- Nenhuma opção nova, nenhuma migração de projeto já gerado e nenhuma mudança de comportamento.

**Entregáveis**:
- Origem única de modelos.
- Caminho completo e parcial consumindo essa origem.
- Guarda contra divergência.
- Documentação e suítes atualizadas.

**Validação**:
- Alterar um modelo na única origem e gerar pelos dois caminhos.
- Conferir o mesmo efeito nos dois, sem cópia manual.
- Conferir 1 origem e 0 cópias divergentes.
- Executar os quatro comandos de aceite.

**Riscos**:
- A origem única virar um terceiro conjunto de cópias. Mitigação: a guarda compara as saídas dos dois caminhos.
- A Fase 2 congelar uma cópia. Mitigação: a Fase 3 é o gate de fechamento e não aceita cópia divergente.

## Phase 0: Outline & Research

O resultado está em [research.md](./research.md). As decisões são:

- **D1**: a feature não tem meta de desempenho própria; a guarda de 10% do plano 015 fica informativa.
- **D2**: as 7 peças de autenticação se dividem em 4 genéricas (`SecurityConfig`, `JwtService`, `AuthenticationService`, `AuthenticationController`) e 3 vinculadas à entidade (`AuthenticationRepository`, `UserDetails`, `UserDetailsService`).
- **D3**: o shell ocupa a raiz do pacote base; a funcionalidade ocupa `<pacote base>.<entity_package_name>`.
- **D4**: as 3 peças vinculadas à entidade ficam na raiz da funcionalidade, não em uma pasta `config/`.
- **D5**: `fileset-16` passa a `packaged="true"`; os testes de configuração vão para o núcleo e os de contrato para `<pacote base>/<entity_package_name>/contract`.
- **D6**: a pasta de rotas vira `config/routes` e o pacote `${package}.config.routes`; definições no núcleo, controllers/endpoints na funcionalidade.
- **D7**: o pós-processador ganha caminhos de núcleo e remove as duas partes da autenticação quando a opção está desligada.
- **D8**: 35 opções, 18 conjuntos de arquivos, 29 arquivos de procedimento e o destino são invariantes.
- **D9**: as 46 suítes e as 26 fixtures são atualizadas no lugar, sem renomear nem remover.
- **D10**: o README é atualizado em quatro pontos e não trata C1/C2 como decisão posterior.
- **D11**: a verificação segue a ordem `clean test` → `clean install` → `clean integration-test` → `test` opt-in.
- **D12**: as Fases 2 e 3 ficam especificadas para ciclos futuros; nenhuma entrega executável delas entra neste ciclo.
- **D13**: não há compatibilidade retroativa nem migração de projeto já gerado; a mudança vale para novas gerações.

As duas lacunas do Technical Context estão resolvidas por D1 e D2. Não há `NEEDS CLARIFICATION` em aberto.

## Phase 1: Design & Contracts

- [data-model.md](./data-model.md): entidades, relações, invariantes e transições da árvore.
- [contracts/generated-tree.md](./contracts/generated-tree.md): a árvore alvo, o mapa de movimentação e as regras de caminho.
- [contracts/post-processor.md](./contracts/post-processor.md): as variáveis, as remoções e a composição dos fragmentos.
- [contracts/verification-suites.md](./contracts/verification-suites.md): as suítes, as fixtures e os comandos de aceite.
- [contracts/public-docs.md](./contracts/public-docs.md): os quatro pontos do README e as asserções.
- [quickstart.md](./quickstart.md): roteiro de validação por cenário e comandos de aceite.

**Reavaliação pós-desenho**: os contratos não introduzem dependência nova, não alteram opções e não tocam o comportamento do CRUD ou da autenticação. Os seis princípios continuam atendidos.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Java | Linguagem de programação usada pelo projeto e pelos apps gerados. | Technical Context; Fase 1 |
| JDK | Java Development Kit: conjunto de ferramentas para compilar e rodar Java. | Technical Context |
| CI | Continuous Integration: execução automática do build a cada mudança. | Technical Context |
| Build | Processo de compilar, testar e empacotar o projeto. | Summary; Fase 1 |
| Maven | Ferramenta de build e gestão de dependências. | Technical Context |
| Groovy | Linguagem de script que roda dentro do Maven. | Technical Context |
| JSON | JavaScript Object Notation: formato de texto para dados estruturados. | Technical Context |
| Template | Modelo de texto usado para gerar arquivos. | Summary; Fase 1 |
| Archetype | Molde que gera projetos. | Summary; Fases 1–3 |
| JAR | Java ARchive: arquivo compactado com código e recursos. | Technical Context |
| Artefato | Produto final do build. | Technical Context; Fase 1 |
| Suíte | Conjunto de verificações automáticas. | Technical Context; Fase 1 |
| Runner | Programa que executa as suítes. | Technical Context |
| Fixture | Cenário fixo com uma combinação de opções. | Technical Context; Fase 1 |
| C2 | Topologia de monolito modular em que cada parte é um pacote dentro da mesma aplicação. | Summary; Fases 1–3 |
| Monolito modular | Uma aplicação única, organizada em partes internas bem separadas. | Summary |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica. | Summary; Fase 1 |
| Núcleo compartilhado | Parte da aplicação usada por todas as funcionalidades. | Summary; Fase 1 |
| Funcionalidade (feature) | Parte do produto que entrega um comportamento de negócio. | Summary; Fases 1–3 |
| Shell (casca) | Estrutura inicial comum de uma aplicação. | Summary; Fase 1 |
| Entidade | Representação de um conceito do negócio que vira um cadastro. | Fase 1 |
| Autenticação genérica | Parte da autenticação que não depende de uma entidade. | Summary; Fase 1 |
| Autenticação vinculada à entidade | Parte da autenticação que depende dos dados de uma entidade. | Summary; Fase 1 |
| Rota | Endereço que a aplicação expõe para receber chamadas. | Fase 1 |
| Opção (flag) | Escolha passada ao gerador para ligar ou desligar uma capacidade. | Technical Context; Fase 1 |
| Fileset (conjunto de arquivos) | Grupo de arquivos que o gerador copia junto. | Technical Context; Fase 1 |
| Pós-processador | Programa que ajusta o projeto depois da geração. | Summary; Fase 1 |
| Descritor de build | Arquivo único que declara como a aplicação é compilada e empacotada. | Summary; Fase 1 |
| Package Base | Prefixo dos pacotes da aplicação. | Summary; Fase 1 |
| Entity Package | Sufixo do pacote de uma entidade. | Fase 1 |
| Contrato | Descrição dos dados e das escolhas de uma funcionalidade. | Summary; Fase 1 |
| Teste de contrato | Verificação que compara o código com o contrato. | Summary; Fase 1 |
| README | Arquivo de apresentação e documentação do projeto. | Fase 1 |
| MVP | Minimum Viable Product: menor versão que entrega valor. | Technical Context; Faseamento |
| Migração | Ato de mover um projeto já gerado para a nova estrutura. | Technical Context |
| Fase | Etapa do trabalho com entrega própria. | Faseamento |
| User story | História de usuário: descrição curta de uma necessidade. | Faseamento |
| Prioridade | Ordem de importância; P1 é a mais alta. | Faseamento |
