# Research: Shell C2 + Primeira Funcionalidade no Gerador de Aplicações

**Feature**: `018-c2-modular-monolith-domain-part1-shell-first-feature`
**Spec**: [spec.md](./spec.md)
**Date**: 2026-12-03
**Status**: Completo; nenhuma lacuna em aberto.

## Contexto

O gerador atual cria uma aplicação por entidade. A entrada, a configuração, as rotas compartilhadas e as 7 classes de autenticação vivem dentro da pasta da entidade; os testes de configuração ficam fisicamente em `src/test/java/<entity_package>/config/properties` e os testes de contrato em `src/test/java/<entity_package>/contract`. O alvo é o shell C2: uma aplicação única, com a entrada e a infraestrutura compartilhada na raiz do pacote base e a primeira funcionalidade em `<pacote base>.<entity_package_name>`.

As duas lacunas registradas no Technical Context são resolvidas por D1 e D2. As demais decisões fixam a estratégia técnica da Fase 1 e as fronteiras das Fases 2 e 3.

## D1 — Meta de desempenho

**Decision**: esta feature não tem meta de desempenho própria. A guarda de regressão de no máximo 10% sobre a linha de base local de `mvn -B test`, registrada no plano 015, permanece informativa e não vira critério de aceite. A aceitação é funcional: os quatro comandos passam, a árvore é conferida e as guardas detectam a estrutura antiga.

**Rationale**: a spec declara a meta de desempenho como lacuna e não define alvo. Criar um alvo agora ampliaria o escopo e misturaria uma decisão de comportamento com uma mudança estrutural.

**Alternatives considered**:
- Adotar 10% como critério: rejeitada, porque a própria spec diz que a guarda do plano 015 não é critério deste ciclo.
- Medir o tempo de todas as suítes: rejeitada, porque não há linha de base medida e o ambiente varia.

**Resolve**: `[NEEDS CLARIFICATION]: metas de performance da feature`.

## D2 — Divisão das 7 peças de autenticação

**Decision**: a divisão é:

| Peça atual | Peça alvo | Grupo | Pacote alvo | Depende da entidade? |
|---|---|---|---|---|
| `${entity_name}SecurityConfig` | `SecurityConfig` | genérica | `${package}.config.authentication` | Não |
| `${entity_name}JwtService` | `JwtService` | genérica | `${package}.config.authentication` | Não |
| `${entity_name}AuthenticationService` | `AuthenticationService` | genérica | `${package}.config.authentication` | Não |
| `${entity_name}AuthenticationController` | `AuthenticationController` | genérica | `${package}.config.authentication` | Não |
| `${entity_name}AuthenticationRepository` | `${entity_name}AuthenticationRepository` | vinculada | `${package}.${entity_package_name}` | Sim |
| `${entity_name}UserDetailsService` | `${entity_name}UserDetailsService` | vinculada | `${package}.${entity_package_name}` | Sim |
| `${entity_name}UserDetails` | `${entity_name}UserDetails` | vinculada | `${package}.${entity_package_name}` | Sim |

**Rationale**: as 4 genéricas não leem nem escrevem campos da entidade. Elas configuram a segurança, emitem o token e recebem a chamada de autenticação. As 3 vinculadas leem a entidade: o repositório busca por `username`, o `UserDetailsService` monta o usuário e o `UserDetails` expõe `getUsername()` e `getPassword()` da entidade. A separação deixa o núcleo reutilizável por qualquer funcionalidade e mantém o vínculo onde ele existe de fato.

**Alternatives considered**:
- Colocar o controller e o service no núcleo e o resto na entidade: é exatamente a divisão escolhida.
- Colocar o `UserDetailsService` no núcleo: rejeitada, porque ele precisa do repositório da entidade e criaria dependência do núcleo para a funcionalidade.
- Colocar o `SecurityConfig` na funcionalidade: rejeitada, porque a segurança é infraestrutura compartilhada e apareceria duplicada em cada funcionalidade.

**Resolve**: `[NEEDS CLARIFICATION]: quais das 7 classes atuais pertencem a cada grupo`.

## D3 — Árvore alvo do shell e da funcionalidade

**Decision**: a entrada e o núcleo ocupam a raiz do pacote base; a funcionalidade ocupa `<pacote base>.<entity_package_name>`.

```text
<outputDir>/<artifactId>/
├── pom.xml
├── src/main/java/<package>/
│   ├── ApiStarter.java
│   └── config/
│       ├── authentication/     # 4 genéricas
│       ├── properties/         # binding + credenciais
│       └── routes/             # ApiRoutes + AdminRoutes
├── src/main/java/<package>/<entity_package_name>/
│   ├── <Entity>.java
│   ├── <Entity>Controller.java
│   ├── <Entity>Service.java
│   ├── <Entity>Repository.java
│   ├── <Entity>AuthenticationRepository.java
│   ├── <Entity>UserDetails.java
│   └── <Entity>UserDetailsService.java
├── src/test/java/<package>/
│   ├── config/properties/      # 10 testes de configuração
│   └── <entity_package_name>/contract/   # testes de contrato
└── src/test/resources/...
```

**Rationale**: o pacote base é o prefixo comum e o lugar natural da infraestrutura compartilhada. A funcionalidade é um pacote próprio, o que preserva a fronteira por convenção no C2 e prepara a extração futura para C1.

**Alternatives considered**:
- Manter a entrada dentro da funcionalidade: rejeitada, porque a entrada deixa de cobrir toda a aplicação e o shell não existe.
- Criar uma pasta `core/` dentro do pacote base: rejeitada, porque adicionaria um nível que a spec não pede e afastaria a entrada do prefixo.
- Criar um módulo Maven separado para o núcleo: rejeitada, porque C1 está fora deste ciclo.

## D4 — Local das 3 peças vinculadas à entidade

**Decision**: as 3 peças vinculadas à entidade ficam na raiz de `src/main/java/__entity_package_name__/`, junto da entidade e do CRUD. A funcionalidade não tem pasta `config/`.

**Rationale**: a spec proíbe a pasta de configuração na funcionalidade. A autenticação vinculada é uma capacidade da funcionalidade, não uma camada técnica; mantê-la no pacote da funcionalidade preserva a coesão e deixa a remoção por arquivo explícita no pós-processador.

**Alternatives considered**:
- Criar `authentication/` dentro da funcionalidade: rejeitada para evitar subpacote por tipo de peça e manter a funcionalidade como um pacote único.
- Manter em `config/authentication/` dentro da funcionalidade: rejeitada pela FR-004/FR-026.

## D5 — Testes espelhados e local único do contrato

**Decision**: o `fileset-16` passa a `packaged="true"`. Os 10 testes de configuração vão para `src/test/java/config/properties/**` e seus pacotes viram `${package}.config.properties...`. Os testes de contrato ficam em `src/test/java/__entity_package_name__/contract/**`, com o pacote `${package}.${entity_package_name}.contract`; depois da geração, o caminho físico é `<srcTestJava>/<pacote base>/<entity_package_name>/contract`.

O `generator-04` e o `snippet-20` usam a mesma derivação canônica: `<srcTestJava>/<project_package>/<entity_package_name>/contract`, com o pacote da entidade em forma de caminho (pontos viram barras). Para os valores de um único segmento usados pelas fixtures, o caminho coincide com a pasta `__entity_package_name__` do template. Valores com ponto continuam a limitação pré-existente do archetype e não são alterados por esta feature.

**Rationale**: sem `packaged="true"`, os testes físicos não espelham o pacote declarado. Com ele, o caminho físico e o pacote Java coincidem. A mesma derivação no gerador e no snippet elimina as duas cópias que hoje podem existir quando o contrato é persistido.

**Alternatives considered**:
- Manter o fileset sem `packaged` e criar diretórios com o pacote no template: rejeitada, porque o valor do pacote é uma opção e não pode ser fixado no caminho do template.
- Deixar o gerador em `<pacote base>/<entity>/contract` e o snippet em `<entity>/contract`: rejeitada, porque viola o local único.
- Fazer o `snippet-20` usar apenas `entity_package_name` (sem `project_package`): rejeitada, porque o `generator-04` grava em `<pacote base>/<entity>/contract` e as duas pastas divergiriam.

## D6 — Rotas compartilhadas e pasta de rotas

**Decision**: a pasta `config/safe_routes` vira `config/routes`, e o pacote vira `${package}.config.routes`. `ApiRoutes` e `AdminRoutes` ficam no núcleo, com o conteúdo atual preservado. Os controllers e endpoints do CRUD continuam na funcionalidade, com `@RequestMapping("/api/<entity>s")`.

**Rationale**: o nome da pasta passa a coincidir com o pacote, o que remove a divergência atual e atende à regra de comparação entre rota e pacote. As definições compartilhadas ficam no núcleo e os endpoints do CRUD não saem da funcionalidade, conforme a clarificação.

**Alternatives considered**:
- Manter `safe_routes`: rejeitada, porque o nome da pasta não coincide com o pacote.
- Mover o controller do CRUD para o núcleo: rejeitada pela FR-004 e pela clarificação.
- Fazer o controller do CRUD consumir `ApiRoutes`: rejeitada porque `ApiRoutes` contém `/cards`, um valor que não descreve o CRUD atual; mudar o consumo alteraria comportamento fora do escopo.

## D7 — Pós-processador: caminhos e remoção das duas partes

**Decision**: o pós-processador passa a ter os caminhos do núcleo e da funcionalidade separados:

| Variável | Valor |
|---|---|
| `srcMainJavaBaseFolder` | `<srcMainJava>/<project_package>` |
| `srcMainJavaConfigFolder` | `<srcMainJavaBaseFolder>/config` |
| `srcMainJavaConfigPropertiesFolder` | `<srcMainJavaConfigFolder>/properties` |
| `srcMainJavaConfigPropertiesListFolder` | `<...>/properties/list_properties` |
| `srcMainJavaConfigPropertiesMapFolder` | `<...>/properties/map_properties` |
| `srcMainJavaEntityFolder` | `<srcMainJavaBaseFolder>/<entity_package_name>` (sem mudança de nome) |
| `srcTestJavaConfigPropertiesFolder` | `<srcTestJava>/<project_package>/config/properties` |
| `srcTestJavaConfigPropertiesListFolder` | `<...>/config/properties/list_properties` |
| `srcTestJavaConfigPropertiesMapFolder` | `<...>/config/properties/map_properties` |
| `folderJwtPath` | `<srcMainJavaConfigFolder>/authentication` |

Com `enable_jwt_authentication=false`, o `snippet-01` remove:
- a pasta `<srcMainJavaConfigFolder>/authentication`;
- os arquivos `${entity_name}AuthenticationRepository.java`, `${entity_name}UserDetails.java` e `${entity_name}UserDetailsService.java` de `srcMainJavaEntityFolder`;
- `src/main/resources/security/appJwt.key` e `src/main/resources/security/appJwt.pub`.

Os snippets `02` a `12` passam a consumir os nomes `...Config...` (sem `Entity`). O `snippet-20` e o `generator-04` usam o mesmo caminho de contrato de D5.

**Rationale**: a remoção precisa cobrir as duas partes da autenticação. O núcleo deixou de estar dentro da funcionalidade, então os caminhos antigos não existem mais. A renomeação das variáveis evita que um caminho chamado `EntityConfig` aponte para o núcleo.

**Alternatives considered**:
- Manter os nomes antigos e só mudar os valores: rejeitada, porque o nome passaria a mentir e facilitaria uma edição futura no lugar errado.
- Remover a funcionalidade inteira quando a autenticação está desligada: rejeitada, porque apagaria o CRUD.
- Deixar as 3 peças em uma pasta `authentication/` da funcionalidade e apagar a pasta: rejeitada por D4.

## D8 — Invariantes do catálogo e do procedimento

**Decision**: a feature preserva 35 opções, 18 conjuntos de arquivos, os 29 arquivos do procedimento empacotado, a classificação "central/secundário", o destino `<outputDir>/<artifactId>` e o comportamento das opções existentes. Nenhuma opção, valor de configuração ou biblioteca externa nova entra. Nenhum projeto já gerado é migrado.

**Rationale**: a mudança é de forma, não de catálogo. Qualquer alteração nesses números ampliaria o escopo e quebraria as guardas existentes.

**Alternatives considered**:
- Aproveitar a mudança para renomear ou agrupar opções: rejeitada pela FR-011.
- Ajustar o procedimento para descrever a nova árvore: rejeitada pela FR-016; o procedimento já descreve o pacote da entidade como `<pacote base>.<entity_package_name>`, que continua verdadeiro.
- Migrar projetos já gerados: rejeitada pela FR-015.

## D9 — Suítes e fixtures atualizadas no lugar

**Decision**: as suítes e fixtures afetadas são editadas nos arquivos atuais, sem renomear, remover ou trocar o registro no runner.

Suítes atualizadas:
- `BodyVariablesTest.groovy` — novos caminhos de núcleo, testes e autenticação.
- `SnippetAuthenticationTest.groovy` — remoção das 4 peças genéricas, das 3 vinculadas e das chaves.
- `SnippetBindingExternalPropertiesTest.groovy` — caminho do núcleo.
- `SnippetBindingExternalPropertiesTestTest.groovy` — caminho dos testes no núcleo.
- `SnippetAbsentPropertyTest.groovy` — caminhos do núcleo e dos testes.
- `SnippetContractSchemaTestTest.groovy` — caminho único do contrato.
- `PostProcessorPipelineTest.groovy` — pasta de autenticação do núcleo e arquivos da funcionalidade.
- `ReadmeConsistencyTest.groovy` — quatro pontos do README.

Suítes que continuam iguais, mas precisam passar:
- `BuildArtifactsTest.groovy` — 35 opções, 18 conjuntos e 29 arquivos de procedimento.
- `FilesetConsistencyTest.groovy` — 18 fragmentos e 122 arquivos de template.
- `ConfigImportConsistencyTest.groovy` — imports de configuração.
- `ContractSchemaTestGeneratorTest.groovy` — caminho do gerador de contrato.
- `ContractTestLayoutTest.groovy` — limites e forma dos testes de contrato.
- `EntityContractLombokParityTest.groovy` — paridade Lombok.
- `FixturesMatrixTest.groovy` — 26 fixtures.
- `CoverageRegistryTest.groovy` — cobertura das 35 opções.

Fixtures atualizadas:
- `basic` — ausência da autenticação no núcleo e na funcionalidade; árvore de testes.
- `full` — 4 genéricas no núcleo, 3 vinculadas na funcionalidade e SecurityConfig.
- `minimal` e `defaults-only` — ausência da autenticação e dos caminhos antigos.
- `binding-tests-default-only`, `binding-tests-list-only`, `binding-tests-map-only` — caminhos de configuração e `ApiStarter`.
- `external-binding-default-only`, `external-binding-list-only`, `external-binding-map-only`, `external-binding-mutable-only`, `external-binding-validated-only` — caminho de `config/properties`.
- `custom-attributes` — FQN de `AdminCredentials` no núcleo.

**Rationale**: atualizar no lugar preserva o contrato de execução e reduz o risco de uma suíte deixar de rodar. As guardas continuam capazes de falhar se um caminho antigo reaparecer.

**Alternatives considered**:
- Criar suítes novas e aposentar as antigas: rejeitada, porque os nomes e o runner são o contrato de execução.
- Concentrar todas as checagens em uma suíte: rejeitada, porque perde a separação e o diagnóstico.

## D10 — README em quatro pontos

**Decision**: o README é atualizado em quatro pontos:
1. `Modularização da Aplicação §1` — declarar C2 como topologia inicial e C1 como extração futura; remover "decisão posterior" e "o archetype atual gera um app".
2. `Os nomes que não são a mesma coisa` e `Regras de inferência do pacote` — declarar o pacote base como prefixo do núcleo e `<pacote base>.<entity_package_name>` como pacote da funcionalidade.
3. `Núcleo e funcionalidade` — nova subseção curta com a árvore alvo, a divisão 4 + 3 da autenticação, as rotas no núcleo e o CRUD na funcionalidade; atualizar o efeito de `enable_jwt_authentication` (linha 2771).
4. `SCHEMA TEST ENTIDADE-CONTRATO` (linha 2139) — declarar `src/test/java/<pacote base>/<entity_package_name>/contract/` como local único; atualizar o efeito de `enable_folder_src_test_java` (linha 2890) para `src/test/java/<pacote base>/config/properties/`.

**Rationale**: o README é o contrato público lido por mantenedores e operadores. Se ele continuar dizendo que C1/C2 são decisão posterior ou apontar a pasta antiga, a documentação contradiz a árvore gerada.

**Alternatives considered**:
- Atualizar só a seção de modularização: rejeitada, porque os caminhos de autenticação e de testes continuariam antigos.
- Reescrever o README inteiro: rejeitada pelo escopo cirúrgico e pelo risco de regressão editorial.

## D11 — Ordem da verificação

**Decision**: executar na ordem:
1. `mvn -B clean test`.
2. `mvn -B clean install "-Darchetype.test.skip=true"`.
3. `mvn -B clean integration-test`.
4. `mvn -B test "-Deda.verify.installed.jar=true"`.

**Rationale**: a checagem opt-in lê o JAR instalado; por isso a instalação precisa vir antes. O build limpo evita que `target/classes` ou um JAR velho mascarem o resultado. É o Princípio VI em prática.

**Alternatives considered**:
- Rodar a checagem opt-in antes da instalação: rejeitada, porque leria um artefato antigo.
- Rodar só `clean test`: rejeitada, porque não prova a árvore gerada nem o JAR.

## D12 — Fronteira das Fases 2 e 3 neste ciclo

**Decision**: este ciclo executa somente a Fase 1. A Fase 2 fica especificada como o caminho parcial que acrescenta uma funcionalidade sem tocar no shell, no `pom.xml`, na configuração, nas rotas compartilhadas ou na autenticação. A Fase 3 fica especificada como a origem única de modelos consumida pelos dois caminhos. Nenhuma entrega executável de F2/F3 entra neste ciclo. C1, agregador, Kafka, Spring Modulith, JPMS, geração de múltiplas funcionalidades e migração ficam fora.

**Rationale**: a spec exige três fases com valor próprio e proíbe reordenar, agrupar, subdividir ou declarar MVP. A Fase 1 não depende de nenhuma entrega futura.

**Alternatives considered**:
- Antecipar o caminho parcial para a Fase 1: rejeitada pela FR-019/FR-024.
- Tratar a Fase 1 como MVP: rejeitada pela FR-023.
- Unificar os templates já na Fase 1: rejeitada pela FR-020/FR-024.

## D13 — Sem compatibilidade e sem migração

**Decision**: os caminhos antigos não recebem redirect, stub ou cópia de compatibilidade. Projetos já gerados não são abertos, migrados ou alterados. A árvore antiga serve apenas de referência histórica e de alvo das guardas de falha deliberada.

**Rationale**: manter dois caminhos criaria dois donos e impediria a guarda de provar a ausência do caminho antigo. A migração está fora do escopo por decisão da spec.

**Alternatives considered**:
- Criar uma pasta de compatibilidade: rejeitada, porque duplicaria a infraestrutura.
- Migrar automaticamente: rejeitada pela FR-015.

## Lacunas

Nenhuma. D1 e D2 resolvem as duas lacunas do Technical Context; as demais decisões são fechadas pelas restrições da spec.

## Fontes

- `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/spec.md`.
- `.specify/memory/constitution.md`.
- `specs/017-recompose-procedure-files/plan.md`.
- `specs/015-remove-contract-template-prepositions/plan.md` (guarda de 10%).
- `README.md`.
- `pom.xml`.
- `.github/workflows/ci.yml`.
- `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- `src/test/archetype-post-generate/`.
- `src/test/resources/projects/`.
- `src/main/resources/archetype-resources/`.
- `src/main/resources/META-INF/maven/archetype_metadata_filesets/`.
- `src/main/resources/META-INF/maven/archetype_metadata_required_properties/`.
- `src/main/resources/META-INF/archetype_post_generate_body/`.
- `src/main/resources/META-INF/archetype_post_generate_snippets/`.
- `src/main/resources/META-INF/archetype_post_generate_generators/`.
