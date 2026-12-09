# Data Model: Remoção do Suporte Logback/ELK do Archetype

## Visão geral

A feature não introduz banco de dados. O “modelo de dados” é o conjunto de artefatos de configuração e de teste que descrevem o archetype e o módulo gerado. As entidades abaixo são conceituais; a persistência é o sistema de arquivos.

## Entidades

### Catálogo de flags

| Campo | Tipo | Regra |
|---|---|---|
| `key` | texto | Nome da flag `-D`; único no catálogo. |
| `defaultValue` | texto | Obrigatório; nunca vazio. |
| `validationRegex` | texto | Obrigatório; valida o valor da flag. |
| `category` | texto | Agrupamento documental (ex.: observabilidade). |
| `status` | enum | `active` ou `removed`. Cinco flags passam a `removed` e saem do arquivo. |

**Regras**: o catálogo final tem 29 flags; nenhuma das cinco flags removidas aparece em propriedades, variáveis, snippets ou docs técnicas.

### Fileset

| Campo | Tipo | Regra |
|---|---|---|
| `nn` | inteiro (2 dígitos) | Sequência contígua `01`–`15` após a remoção. |
| `directory` | caminho | Diretório de origem em `archetype-resources/`. |
| `includes` | lista | Padrões de arquivos incluídos; nenhum include pode ficar sem arquivo. |
| `entity` | texto | Nome da ENTITY no agregador; deve casar com o arquivo. |

**Relações**: cada fileset mapeia um ou mais arquivos-modelo; cada arquivo-modelo pertence a pelo menos um fileset.

### Fragmento do pós-processador

| Campo | Tipo | Regra |
|---|---|---|
| `kind` | enum | `body`, `variable`, `generator` ou `snippet`. |
| `nn` | inteiro (2 dígitos) | Ordem de composição; documental no body. |
| `marker` | texto | Marcador `// <ARQUIVO>.GROOVY` obrigatório. |
| `ownerFlag` | texto ou nulo | Flag que justifica o fragmento; nulo para peças estruturais. |
| `status` | enum | `active` ou `removed`. |

**Regras**: 52 fragmentos ativos no final (12 body, 19 variables, 4 generators, 17 snippets); nenhum fragmento referencia as cinco flags removidas; o compositor e o harness não citam fragmentos removidos.

### Fixture

| Campo | Tipo | Regra |
|---|---|---|
| `name` | texto | Nome da pasta; único na matriz. |
| `flags` | mapa | Flags da fixture; não pode declarar flags removidas. |
| `cluster` | texto | Agrupamento da matriz. |
| `verify` | script | Verificação pós-build; deve passar sem Logback/ELK. |
| `status` | enum | `active` ou `removed`. |

**Regras**: 24 fixtures ativas; `full/` permanece e não lista as cinco flags; `logback-console-granular/` e `logback-no-elk/` são removidas.

### Módulo gerado

| Campo | Tipo | Regra |
|---|---|---|
| `tree` | árvore de arquivos | Sem `logback-spring.xml`, `logback-test.xml`, `logback-spring-config/`, `ELK/` ou `docker/elk-compose.yml`. |
| `pom` | XML | Sem `logstash-logback-encoder` e `janino`. |
| `logging` | comportamento | Logging padrão do Spring Boot. |
| `flags` | catálogo aplicado | Não reconhece as cinco flags removidas; geração continua se forem informadas. |

### Documentação pública

| Campo | Tipo | Regra |
|---|---|---|
| `readmeCounts` | mapa | 29 flags, 15 filesets, 52 fragmentos, 96 templates. |
| `technicalMentions` | lista | Zero menções a Logback/ELK na faixa técnica. |
| `roadmap` | texto | Log apenas como trabalho futuro. |
| `constitutionVersion` | texto | 1.2.0 após a emenda. |

## Relações

```text
Catálogo 1 ── N Variables
Catálogo 1 ── N Snippets        (quando a flag poda arquivos)
Catálogo 1 ── N Bodies          (paths/helpers)
Fileset  1 ── N Arquivos-modelo
Fixture  1 ── N Flags           (combinação de cenário)
Módulo   1 ── N Flags aplicadas
Documentação 1 ── 1 Estado do catálogo/fragmentos/templates
```

## Regras de validação

- 29 flags e 29 `<requiredProperty>` no catálogo montado.
- 15 filesets contíguos, sem include morto e sem entidade órfã.
- 52 fragmentos: 12/19/4/17.
- 96 arquivos em `archetype-resources`.
- 24 fixtures, todas verdes.
- Zero artefatos Logback/ELK no módulo gerado.
- README com as contagens 29/15/52/96 e zero menções técnicas.
- Constitution em 1.2.0, com a remoção registrada.

## Transições de estado

| Entidade | Antes | Depois |
|---|---|---|
| Flag | 34 flags, 5 de log | 29 flags, 0 de log |
| Fileset | 17, com 01 e 07 de log | 15, contíguos `01`–`15` |
| Fragmento | 61 (14/24/4/19) | 52 (12/19/4/17) |
| Fixture | 26, 2 exclusivas de log | 24, sem flags de log |
| Módulo | Podia nascer com Logback/ELK | Nasce sem Logback/ELK |
| Constitution | 1.1.0 com Logback/ELK | 1.2.0 sem Logback/ELK |
