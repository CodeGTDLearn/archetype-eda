# Quickstart: Remoção do Suporte Logback/ELK do Archetype

## Pré-requisitos

- Java 17 ou superior (o CI usa JDK 21).
- Maven 3.9.x.
- Repositório limpo e branch `025-remover-mecanismo-logback-elk`.
- Acesso ao repositório Maven local ou rede para resolver as dependências do build.

## Validação por fase

### Foundational — Emenda da constitution

1. Confirmar `**Version**: 1.2.0` em `.specify/memory/constitution.md`.
2. Confirmar o Sync Impact Report no topo do arquivo.
3. Confirmar que a stack não cita mais Logback/ELK.
4. Confirmar que nenhum artefato de log foi removido ainda (as remoções começam na Fase 1).

**Esperado**: constitution em 1.2.0 com a emenda registrada; árvore de templates ainda intacta.

### Fase 1 — Artefatos fora da árvore

1. Confirmar a ausência dos 12 artefatos Logback/ELK em `src/main/resources/archetype-resources/`.
2. Confirmar 96 arquivos em `src/main/resources/archetype-resources/`.
3. Confirmar 15 filesets contíguos em `src/main/resources/META-INF/maven/archetype_metadata_filesets/`.
4. Confirmar 24 diretórios em `src/test/resources/projects/`.
5. Confirmar que `README.md` publica 15 arquivos de filesets.
6. Rodar `mvn -B clean install "-Darchetype.test.skip=true"`.
7. Rodar `mvn -B clean integration-test`.

**Esperado**: build e fatia de integração verdes; nenhuma referência Docker a ELK; o módulo gerado herda o logging padrão do Spring Boot (nenhum `logback*` ou `ELK/`).

### Fase 2 — Flags e pós-processamento

1. Confirmar 29 flags no catálogo montado em `target/classes/META-INF/maven/archetype-metadata.xml`.
2. Confirmar 52 fragmentos em `src/main/resources/META-INF/archetype_post_generate_*`.
3. Confirmar a ausência de `snippet-13`, `snippet-17`, `body-08` e `body-15`.
4. Confirmar a ausência de `logstash-logback-encoder` e `janino` no `archetype-resources/pom.xml`.
5. Rodar `mvn -B clean install "-Darchetype.test.skip=true"`.

**Esperado**: 29 flags, 29 `<requiredProperty>`, 52 fragmentos e pom gerado sem dependências de log.

### Fase 3 — Matriz de fixtures

1. Buscar `logback|elk|ELK` em `src/test/resources/projects/*/archetype.properties`.
2. Buscar os mesmos termos em `src/test/resources/projects/README.md`.
3. Rodar `mvn -B clean install "-Darchetype.test.skip=true"`.

**Esperado**: buscas vazias; `FixturesMatrixTest` verde; 24 fixtures.

### Fase 4 — README técnico

1. Buscar `34 flags|34 arquivos|17 filesets|17 arquivos|51 entidades|61 fragmentos|14 arquivos canonicos|4 path-vars|4 helpers|01 a 17` no `README.md`.
2. Buscar `enable_logback|logback_console|Logback|logstash|Kibana|Elasticsearch` na faixa técnica (`README.md` linhas 177–2937).
3. Rodar `mvn -B clean install "-Darchetype.test.skip=true"`.
4. Confirmar que `README.md` publica 96 templates.

**Esperado**: buscas vazias; `ReadmeConsistencyTest` verde; contagens 29/15/52/96.

### Fase 5 — Roadmap e constitution

1. Buscar `\[x\] Log|log-scale|Fluxo do ELK` no `README.md`.
2. Confirmar `11. Log (futuro - não implementado)` no roadmap.
3. Confirmar `**Version**: 1.2.0` e o Sync Impact Report em `.specify/memory/constitution.md`.
4. Rodar `mvn -B clean install`.

**Esperado**: log apenas como futuro; constitution 1.2.0; build completo verde.

### Cenário extra — flag removida

```bash
mvn archetype:generate -B \
  -DarchetypeGroupId=com.eda-archetype \
  -DarchetypeArtifactId=eda-archetype \
  -DarchetypeVersion=0.0.1-SNAPSHOT \
  -DgroupId=it.pkg \
  -DartifactId=removed-flag-check \
  -Dpackage=it.pkg \
  -Dversion=0.1-SNAPSHOT \
  -Denable_logback_support=true \
  -Denable_api_cpanel_elk_log_system=true \
  -DoutputDirectory=<temp>
```

**Esperado**: exit 0; nenhum arquivo, pasta ou dependência Logback/ELK em `removed-flag-check`.

## Bateria completa

```bash
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B clean integration-test
mvn -B test "-Deda.verify.installed.jar=true"
```

**Esperado**:
- Build e suítes unitárias verdes.
- Fixtures de integração verdes.
- Checagem do artefato instalado verde.
- Nenhuma referência operacional a Logback/ELK no módulo gerado ou na documentação técnica.
- `graphify-out/`, specs/assessments/bugs históricos, scripts SQL e segredos não-ELK intactos.

## Sinais de alerta

- Arquivo `logback-*` ou pasta `ELK/` no módulo gerado.
- Fileset com lacuna ou include morto.
- Contagem diferente de 29/15/52/96/24.
- README técnico ainda citando Logback/ELK.
- Constitution ainda em 1.1.0.
- Suíte falhando por dependência de flag removida.
