# Research: Remoção do Suporte Logback/ELK do Archetype

## Contexto

A feature remove uma capacidade opcional existente. O risco principal não é criar código novo, e sim deixar referências órfãs em camadas diferentes: catálogo, filesets, pós-processador, fixtures, testes de contrato e documentação. O plano trata a remoção como uma cadeia de consumidores até a fonte.

## Decisões

### D1 — Remover os artefatos físicos antes das flags

- **Decisão**: a Fase 1 apaga os 12 artefatos Logback/ELK e ajusta filesets, Docker e fixtures; a Fase 2 remove as flags e o pós-processamento.
- **Racional**: a árvore gerada é o produto visível. Remover os arquivos primeiro elimina a maior parte da superfície e deixa um estado verificável para a fase seguinte.
- **Alternativas consideradas**: remover as flags primeiro (deixaria templates e pós-processador referenciando símbolos inexistentes); remover tudo em uma única fase (aumentaria o risco de um diff grande e difícil de validar).

### D2 — Tratar a Fase 2 como bloco atômico

- **Decisão**: as cinco flags, os cinco variables, os dois snippets, os dois bodies, o compositor, o harness, o pom e as contagens são alterados no mesmo bloco; os testes rodam ao fim da fase.
- **Racional**: uma flag sem consumidor ou um consumidor sem flag quebra os contratos de catálogo e de pós-processador. A ordem consumidores → catálogo é de segurança; a causa continua sendo a flag do catálogo.
- **Alternativas consideradas**: manter as flags como placeholders inertes (contraria o objetivo de remoção completa); remover o catálogo primeiro (quebra `MetadataContractTest` e `CatalogFragmentContractTest` no meio da fase).

### D3 — Renumerar os filesets para `01`–`15`

- **Decisão**: apagar os filesets 01 e 07 e renumerar os 15 restantes, atualizando ENTITYs, paths e referências do agregador.
- **Racional**: `FilesetConsistencyTest` exige sequência contígua; a nomenclatura fixa é uma regra da constitution.
- **Alternativas consideradas**: manter lacunas (falha na suíte de consistência); criar filesets vazios para preencher os buracos (aumentaria artefatos sem função).

### D4 — Manter a fixture `full` sem as cinco flags

- **Decisão**: `full/` continua sendo o cenário com todas as capacidades restantes; sua assinatura e a linha do índice perdem apenas as cinco flags removidas.
- **Racional**: a fixture é a prova de combinação de flags; removê-la reduziria a cobertura. O cenário deixa de exercitar Logback/ELK, que não existe mais.
- **Alternativas consideradas**: apagar `full/` (perderia a cobertura de combinação); criar uma fixture substituta (não há capacidade nova para exercitar).

### D5 — Reconciliar as contagens publicadas

- **Decisão**: o estado final publica 29 flags, 15 filesets, 52 fragmentos (12/19/4/17), 96 templates e 24 fixtures.
- **Racional**: os testes de contrato e o README usam esses números como promessa verificável. A remoção de 5 flags, 2 filesets, 5 variables, 2 snippets, 2 bodies e 2 fixtures explica cada número.
- **Alternativas consideradas**: atualizar só os testes e deixar o README antigo (quebra `ReadmeConsistencyTest`); atualizar só o README e deixar os testes antigos (quebra as suítes de contrato).

### D6 — Separar documentação técnica de documentação histórica

- **Decisão**: reconciliar o README raiz, o README gerado, o roadmap e a constitution; não reescrever `specs/`, `.specify/assessments/` nem `.specify/bugs/`.
- **Racional**: o README descreve o estado atual; os registros históricos descrevem o que foi construído em cada momento. Reescrevê-los falsifica o histórico e não altera o produto.
- **Alternativas consideradas**: apagar todas as menções históricas (perda de rastreabilidade); deixar o README técnico antigo (documentação incorreta).

### D7 — Emendar a constitution de 1.1.0 para 1.2.0

- **Decisão**: retirar Logback/ELK da stack atual, registrar o Sync Impact Report e avançar a versão em MINOR.
- **Racional**: a constitution atual declara Logback com ELK opcional; a remoção altera a stack e exige emenda formal. A mudança é MINOR porque não redefine um princípio.
- **Alternativas consideradas**: deixar a stack desatualizada (contradiz o produto); tratar como PATCH (não reflete a mudança de restrição).

### D8 — Não criar flag substituta

- **Decisão**: nenhuma flag nova de log entra nesta entrega.
- **Racional**: o objetivo é remover, não substituir. O módulo gerado usa o logging padrão do Spring Boot.
- **Alternativas consideradas**: criar `enable_logging` (anteciparia uma decisão de produto que o usuário quer deixar para o futuro).

## Evidências do repositório

- Catálogo atual: 34 propriedades e 17 filesets; após a feature, 29 e 15. Fonte: `src/main/resources/META-INF/maven/`.
- Pós-processador atual: 14 body, 24 variables, 4 generators e 19 snippets; após, 12/19/4/17. Fonte: `src/main/resources/META-INF/archetype_post_generate_*`.
- Templates atuais: 108 arquivos; após, 96. Fonte: `src/main/resources/archetype-resources`.
- Fixtures atuais: 26; após, 24. Fonte: `src/test/resources/projects`.
- Constitution atual: 1.1.0; a emenda planejada é 1.2.0. Fonte: `.specify/memory/constitution.md`.
- Comandos de aceite: `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Fonte: `.github/workflows/ci.yml`.

## Lacunas

Nenhum `[NEEDS CLARIFICATION]`. O escopo, as contagens, as fases e os limites de compatibilidade estão definidos na spec.
