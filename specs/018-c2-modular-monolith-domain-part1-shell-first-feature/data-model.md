# Data Model: Shell C2 + Primeira Funcionalidade

**Feature**: `018-c2-modular-monolith-domain-part1-shell-first-feature`
**Spec**: [spec.md](./spec.md)
**Plan**: [plan.md](./plan.md)
**Date**: 2026-12-03

## Visão geral

O modelo descreve a aplicação gerada como uma árvore de arquivos com papéis explícitos. Não há banco de dados nem estado em memória: o "estado" é o sistema de arquivos e o JAR produzido. As entidades abaixo servem para validar a topologia C2, a separação entre núcleo e funcionalidade, a autenticação em duas partes e o espelhamento dos testes.

## Entidades

### AplicacaoGerada

| Campo | Tipo | Regra |
|---|---|---|
| `nomeAplicacao` | texto | o mesmo Application Name em todas as gerações |
| `artifactId` | texto | igual ao Application Name |
| `outputDir` | caminho | diretório de saída informado pelo operador |
| `raiz` | caminho | `<outputDir>/<artifactId>` |
| `totalAplicacoes` | inteiro | 1 por geração |
| `totalDescritoresBuild` | inteiro | 1 por geração |
| `totalArtefatosExecutaveis` | inteiro | 1 por geração |
| `totalFuncionalidades` | inteiro | 1 na Fase 1; N nas fases seguintes |
| `packageBase` | texto | prefixo dos pacotes; nunca igual ao pacote da entidade |
| `javaVersion` | inteiro | 17 ou 21 |

Relações: contém `DescritorBuild`, `ShellC2` e N `Funcionalidade`; é verificada por `SuiteDeVerificacao` e `Fixture`.

### DescritorBuild

| Campo | Tipo | Regra |
|---|---|---|
| `caminho` | caminho | `pom.xml` na raiz |
| `total` | inteiro | exatamente 1 |
| `agregador` | booleano | sempre `false` neste ciclo |

### ShellC2

| Campo | Tipo | Regra |
|---|---|---|
| `packageBase` | texto | raiz dos pacotes da aplicação |
| `entrada` | caminho | `<packageBase>/ApiStarter.java` |
| `configuracao` | caminho | `<packageBase>/config/` |
| `rotas` | caminho | `<packageBase>/config/routes/` |
| `autenticacaoGenerica` | caminho | `<packageBase>/config/authentication/` |
| `totalEntradas` | inteiro | 1 |
| `totalConfiguracaoNaFuncionalidade` | inteiro | 0 |

Relações: contém `NucleoCompartilhado`; é consumido por N `Funcionalidade`.

### NucleoCompartilhado

| Campo | Tipo | Regra |
|---|---|---|
| `configuracao` | lista de caminhos | properties, credenciais e binding |
| `rotasCompartilhadas` | lista de caminhos | `ApiRoutes.java` e `AdminRoutes.java` |
| `autenticacaoGenerica` | lista de peças | 4 peças |
| `ocorrenciasNaFuncionalidade` | inteiro | 0 |

Regras:
- A infraestrutura compartilhada aparece uma única vez, na raiz do pacote base.
- Nenhuma peça do núcleo é copiada para a funcionalidade.
- A configuração externalizada mantém o binding duplo (mutável e imutável).

### Funcionalidade

| Campo | Tipo | Regra |
|---|---|---|
| `nome` | texto | derivado da entidade |
| `pacote` | texto | `<packageBase>.<entity_package_name>` |
| `caminho` | caminho | `<srcMainJava>/<packageBase>/<entity_package_name>` |
| `entidade` | arquivo | `<Entity>.java` |
| `crud` | lista de arquivos | Controller, Service e Repository |
| `autenticacaoVinculada` | lista de peças | 3 peças |
| `pastaConfig` | booleano | sempre `false` |
| `testesContrato` | caminho | `<srcTestJava>/<packageBase>/<entity_package_name>/contract` |

Regras:
- A funcionalidade contém o CRUD com controllers e endpoints.
- A funcionalidade não contém pasta `config/`.
- A funcionalidade contém as 3 peças de autenticação que dependem da entidade.
- Os testes de contrato ficam em um único local dentro da funcionalidade.

### PecaDeAutenticacao

| Campo | Tipo | Regra |
|---|---|---|
| `nomeAtual` | texto | nome com o prefixo da entidade |
| `nomeAlvo` | texto | nome estável |
| `grupo` | enum | `generica` ou `vinculada` |
| `pacote` | texto | núcleo ou funcionalidade |
| `dependeDaEntidade` | booleano | `false` para as genéricas; `true` para as vinculadas |
| `removidaComOpcaoDesligada` | booleano | sempre `true` |

Peças:

| Peça alvo | Grupo | Pacote | Depende da entidade |
|---|---|---|---|
| `SecurityConfig` | genérica | `<packageBase>.config.authentication` | Não |
| `JwtService` | genérica | `<packageBase>.config.authentication` | Não |
| `AuthenticationService` | genérica | `<packageBase>.config.authentication` | Não |
| `AuthenticationController` | genérica | `<packageBase>.config.authentication` | Não |
| `<Entity>AuthenticationRepository` | vinculada | `<packageBase>.<entity_package_name>` | Sim |
| `<Entity>UserDetailsService` | vinculada | `<packageBase>.<entity_package_name>` | Sim |
| `<Entity>UserDetails` | vinculada | `<packageBase>.<entity_package_name>` | Sim |

Regras:
- Exatamente 4 genéricas e 3 vinculadas.
- Com `enable_jwt_authentication=false`, as 7 peças e as 2 chaves não existem.
- O endpoint `/authenticate` e o comportamento não mudam.

### DefinicaoDeRota

| Campo | Tipo | Regra |
|---|---|---|
| `arquivo` | caminho | `<packageBase>/config/routes/ApiRoutes.java` ou `AdminRoutes.java` |
| `pacote` | texto | `<packageBase>.config.routes` |
| `pasta` | texto | `routes`; o nome coincide com o pacote |
| `conteudo` | texto | constantes atuais preservadas |

### EndpointCrud

| Campo | Tipo | Regra |
|---|---|---|
| `controller` | arquivo | `<Entity>Controller.java` na funcionalidade |
| `base` | texto | `/api/<entity>s` |
| `local` | enum | sempre `funcionalidade` |

Regras:
- Nenhum controller ou endpoint do CRUD aparece no núcleo.
- As definições de rotas compartilhadas aparecem no núcleo.

### PacoteDeTeste

| Campo | Tipo | Regra |
|---|---|---|
| `tipo` | enum | `configuracao` ou `contrato` |
| `caminhoFisico` | caminho | espelha o pacote Java |
| `pacote` | texto | `<packageBase>.config.properties...` ou `<packageBase>.<entity_package_name>.contract` |
| `totalConfiguracao` | inteiro | 10 arquivos |
| `totalContratoFixo` | inteiro | 10 arquivos (4 testes + 6 de apoio) |
| `totalContratoCompleto` | inteiro | 27 arquivos (21 testes + 6 de apoio) |
| `localUnicoContrato` | booleano | sempre `true` |

Regras:
- Os testes de configuração ficam no núcleo.
- Os testes de contrato ficam em um único local da funcionalidade.
- O `fileset-16` usa `packaged="true"` para o caminho físico coincidir com o pacote.

### Catalogo

| Campo | Tipo | Regra |
|---|---|---|
| `totalOpcoes` | inteiro | 35 |
| `totalConjuntosArquivos` | inteiro | 18 |
| `opcoesNovas` | inteiro | 0 |
| `valoresConfiguracaoNovos` | inteiro | 0 |
| `bibliotecasNovas` | inteiro | 0 |
| `comportamentoAlterado` | booleano | sempre `false` |

### ProcedimentoEmpacotado

| Campo | Tipo | Regra |
|---|---|---|
| `raiz` | caminho | `src/main/resources/llm-maven-flags-inference/` |
| `totalArquivos` | inteiro | 29 |
| `classificacaoCentralSecundario` | texto | inalterada |
| `alteradoNestaFeature` | booleano | sempre `false` |

### Fixture

| Campo | Tipo | Regra |
|---|---|---|
| `nome` | texto | um dos 26 nomes atuais |
| `archetypeProperties` | arquivo | `archetype.properties` |
| `verify` | arquivo | `verify.groovy` |
| `flags` | lista | combinação fixa de opções |
| `atualizada` | booleano | `true` somente quando referencia caminho antigo |

### SuiteDeVerificacao

| Campo | Tipo | Regra |
|---|---|---|
| `nome` | texto | um dos 46 nomes atuais |
| `registradaNoRunner` | booleano | sempre `true` |
| `tipo` | enum | `estrutural`, `semantica`, `fixture` ou `cobertura` |
| `alvos` | lista de caminhos | arquivos que a suíte lê |
| `assercoes` | lista de texto | o que a suíte prova |

Regras:
- Nenhuma suíte é renomeada, removida ou trocada no runner.
- As suítes que leem caminhos antigos são atualizadas para os caminhos novos.
- As suítes que não leem caminhos antigos continuam iguais e verdes.

### PosProcessador

| Campo | Tipo | Regra |
|---|---|---|
| `fragmentos` | lista de arquivos | body, variables, generators e snippets |
| `caminhosDoNucleo` | lista de variáveis | base, config, properties, authentication |
| `caminhosDaFuncionalidade` | lista de variáveis | entity folder |
| `removeAsDuasPartesDaAutenticacao` | booleano | sempre `true` |
| `novasOpcoes` | inteiro | 0 |
| `caminhoUnicoDoContrato` | booleano | sempre `true` |

### DocumentoPublico

| Campo | Tipo | Regra |
|---|---|---|
| `caminho` | caminho | `README.md` |
| `pontosAtualizados` | inteiro | 4 |
| `c2ComoTopologiaInicial` | booleano | sempre `true` |
| `c1ComoExtracaoFutura` | booleano | sempre `true` |
| `pacoteBaseComoPrefixo` | booleano | sempre `true` |
| `divisaoNucleoFuncionalidade` | booleano | sempre `true` |
| `localDosTestesDeContrato` | texto | `src/test/java/<pacote base>/<entity_package_name>/contract/` |
| `referenciasAntigas` | inteiro | 0 |

### Fase

| Campo | Tipo | Regra |
|---|---|---|
| `numero` | inteiro | 1 a 3 |
| `nome` | texto | nome da user story correspondente |
| `userStory` | texto | US1 a US3 |
| `prioridade` | texto | P1 a P3 |
| `dependeDe` | lista de inteiros | conforme a tabela do plano |
| `executadaNesteCiclo` | booleano | somente a Fase 1 |

## Relações

- `AplicacaoGerada` 1—1 `DescritorBuild`.
- `AplicacaoGerada` 1—1 `ShellC2`.
- `ShellC2` 1—1 `NucleoCompartilhado`.
- `ShellC2` 1—N `Funcionalidade`.
- `Funcionalidade` 1—N `EndpointCrud`.
- `NucleoCompartilhado` 1—N `DefinicaoDeRota`.
- `NucleoCompartilhado` 1—4 `PecaDeAutenticacao` (genéricas).
- `Funcionalidade` 1—3 `PecaDeAutenticacao` (vinculadas).
- `Funcionalidade` 1—N `PacoteDeTeste`.
- `SuiteDeVerificacao` N—N `Fixture`.
- `Fase` 1—N `Funcionalidade` (produz).
- `DocumentoPublico` 1—N `Fase` (documenta).

## Invariantes

- **I1**: cada geração produz exatamente 1 aplicação, 1 `pom.xml` e 1 artefato executável.
- **I2**: existe exatamente 1 entrada de aplicação, na raiz do pacote base.
- **I3**: a infraestrutura compartilhada aparece 1 vez no núcleo e 0 vezes na funcionalidade.
- **I4**: a funcionalidade não tem pasta `config/`.
- **I5**: existem 4 peças de autenticação genérica no núcleo e 3 vinculadas à entidade na funcionalidade.
- **I6**: com a autenticação desligada, existem 0 peças de autenticação e 0 chaves de assinatura.
- **I7**: os testes espelham os pacotes principais; os 10 testes de configuração ficam no núcleo.
- **I8**: os testes de contrato ficam em 1 único local da funcionalidade e em 0 outros locais.
- **I9**: o nome da pasta de rotas coincide com o pacote; os controllers e endpoints do CRUD ficam na funcionalidade.
- **I10**: o destino é `<outputDir>/<artifactId>`.
- **I11**: o catálogo tem 35 opções e 18 conjuntos de arquivos; 0 opções, valores ou bibliotecas novas.
- **I12**: a aplicação compila em Java 17 e 21; o CRUD e a autenticação respondem.
- **I13**: o README contém os 4 pontos e 0 afirmações que tratem C1/C2 como decisão posterior.
- **I14**: as 46 suítes e as 26 fixtures são atualizadas no lugar; 0 referências a caminhos antigos; todas verdes.
- **I15**: projetos já gerados não são migrados nem alterados.
- **I16**: o procedimento empacotado tem 29 arquivos e não é alterado.
- **I17**: a organização é por funcionalidade, nunca por tipo de peça técnica; vale para C1 e C2.
- **I18**: o pacote base nunca é igual ao pacote da entidade.
- **I19**: as Fases 2 e 3 não são executadas neste ciclo e não são antecipadas.
- **I20**: nenhuma fase é declarada MVP, reordenada, agrupada ou subdividida.

## Transições de estado da árvore

| Momento | Apps | Poms | Funcionalidades | Auth genérica | Auth vinculada | Testes de configuração | Testes de contrato | Origens de template |
|---|---|---|---|---|---|---|---|---|
| Estado inicial | 1 por entidade | 1 | 1 (dentro da entidade) | 0 | 7 | `<entity>/config/properties` | `<entity>/contract` | 1 (completa) |
| Após Fase 1 | 1 | 1 | 1 | 4 | 3 | `<packageBase>/config/properties` | `<packageBase>/<entity>/contract` | 1 (completa) |
| Após Fase 2 | 1 | 1 | N | 4 | 3 (só a primeira) | `<packageBase>/config/properties` | 1 local por funcionalidade | 2 (completa + parcial) |
| Após Fase 3 | 1 | 1 | N | 4 | 3 (só a primeira) | `<packageBase>/config/properties` | 1 local por funcionalidade | 1 (única) |

## Regras de validação

| Regra | Verificação | Falha esperada |
|---|---|---|
| 1 aplicação | contar diretórios de projeto gerados | mais de 1 aplicação |
| 1 descritor | contar `pom.xml` na raiz | mais de 1 `pom.xml` |
| 1 entrada | contar `ApiStarter.java` no pacote base | entrada duplicada ou ausente |
| Núcleo único | procurar `config/` na funcionalidade | pasta de configuração na funcionalidade |
| Autenticação 4 + 3 | contar as peças nos dois locais | peça no grupo errado |
| Autenticação desligada | gerar com `enable_jwt_authentication=false` | peça ou chave órfã |
| Testes espelhados | comparar caminho físico e pacote | teste fora do pacote |
| Contrato único | procurar pastas `contract` na árvore | mais de 1 local |
| Rotas | comparar nome da pasta e pacote | `safe_routes` ou pacote divergente |
| CRUD na funcionalidade | procurar `Controller` no núcleo | controller no núcleo |
| Catálogo | contar opções e filesets | 35 ou 18 alterados |
| Procedimento | contar arquivos | 29 alterados |
| Java 17/21 | compilar as duas versões | falha de compilação |
| README | procurar os 4 pontos | ponto ausente ou caminho antigo |
| Suítes/fixtures | executar os quatro comandos | suíte vermelha |
| Migração | abrir um projeto já gerado | projeto alterado |
