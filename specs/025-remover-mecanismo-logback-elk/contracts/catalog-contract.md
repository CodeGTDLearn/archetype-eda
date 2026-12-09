# Catalog Contract: Remoção do Suporte Logback/ELK

## Escopo

Contrato externo do archetype após a feature. Ele descreve o que o operador pode passar em `-D`, o que o módulo gerado contém e quais contagens a documentação publica. Não descreve implementação interna.

## Flags removidas

| Flag | Valor padrão | Efeito anterior |
|---|---|---|
| `enable_logback_support` | `false` | Ligava o suporte a Logback. |
| `logback_console_type` | `1` | Escolhia o console Logback. |
| `enable_logback_appender_smtp` | `false` | Ligava o appender SMTP. |
| `enable_logback_appender_file` | `false` | Ligava o appender de arquivo. |
| `enable_api_cpanel_elk_log_system` | `false` | Ligava o appender TCP/ELK. |

**Contrato**: as cinco chaves não existem mais no catálogo. Se forem informadas, a geração continua e o módulo nasce sem Logback/ELK.

## Catálogo resultante

| Item | Contrato |
|---|---|
| Flags | 29 |
| Filesets | 15 |
| Sequência de filesets | `01`–`15`, contígua |
| Include morto | 0 |
| Entidade órfã | 0 |

## Módulo gerado

| Item | Contrato |
|---|---|
| Arquivos de configuração de log | 0 |
| Pastas de Logback/ELK | 0 |
| Referências Docker de ELK | 0 |
| Dependências `logstash-logback-encoder`/`janino` | 0 |
| Logging | padrão do Spring Boot |
| Flags de log reconhecidas | 0 |

## Pós-processador

| Item | Contrato |
|---|---|
| Fragmentos totais | 52 |
| Body | 12 |
| Variables | 19 |
| Generators | 4 |
| Snippets | 17 |
| Referências a fragmentos removidos | 0 |

## Fixtures

| Item | Contrato |
|---|---|
| Fixtures ativas | 24 |
| Fixtures exclusivas de Logback/ELK | 0 |
| `full/` | mantida, sem as cinco flags |
| Suítes de snippet de log | 0 |

## Documentação

| Item | Contrato |
|---|---|
| README — flags | 29 |
| README — filesets | 15 |
| README — fragmentos | 52 |
| README — templates | 96 |
| README — menções técnicas a Logback/ELK | 0 |
| Roadmap | log apenas como futuro |
| Constitution | 1.2.0, com a remoção registrada |

## Verificação

- `mvn -B clean install "-Darchetype.test.skip=true"`
- `mvn -B clean integration-test`
- `mvn -B test "-Deda.verify.installed.jar=true"` (após instalar)
- Busca por `logback|Logback|ELK|logstash|Kibana|Elasticsearch` na faixa técnica do README: zero.
- Busca por `logback|elk|ELK` nos `archetype.properties` e no índice de fixtures: zero.
