/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: Remoção do Suporte Logback/ELK do Archetype
Spec: specs/025-remover-mecanismo-logback-elk/spec.md
Objetivo: remover por completo Logback e ELK do archetype, deixando o tema log apenas como trabalho futuro.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 no build (JDK 21 no CI); os módulos gerados usam Spring Boot 4.0.0; os scripts de build e o runner de suítes usam Groovy 4.0.28; os testes usam JUnit 4.13.2. Fontes: `pom.xml`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`.
- Dependências principais: `spring-boot-starter-parent` 4.0.0 nos projetos gerados; `velocity-engine-core` 2.4.1 e `groovy-json` 4.0.28 em escopo de teste; `maven-archetype-plugin` 3.4.1; `xml-maven-plugin` 1.2.1; `groovy-maven-plugin` 2.1.1. Fonte: `pom.xml`.
- Armazenamento: sistema de arquivos; o archetype não usa banco. As fixtures geram projetos de teste e o pós-processador manipula a árvore de arquivos. Fonte: `pom.xml` e `src/main/resources`.
- Testes: suítes Groovy executadas pelo runner na fase `test`; fixtures de integração executadas pelo `maven-archetype-plugin` na fase `integration-test`; JUnit 4.13.2 em escopo de teste; não há lint local. Fontes: `pom.xml`, `.github/workflows/ci.yml`, `README.md`.
- Plataforma-alvo: Windows, Linux e macOS; o CI usa `windows-latest` com JDK 21. Fonte: `.github/workflows/ci.yml`.
- Tipo de projeto: Maven Archetype (`packaging=maven-archetype`) que gera módulos de API Spring Boot. Fonte: `pom.xml`.
- Metas de performance: nenhuma meta global; a constitution só aceita limite de desempenho com teste ou métrica que o prove. Fonte: `.specify/memory/constitution.md`.
- Restrições: toda capacidade opcional fica atrás de uma flag; os artefatos de extensão seguem nomenclatura fixa; as contagens publicadas são guardadas por testes; documentação histórica não é reescrita; credenciais nunca entram no repositório; o build e as suítes precisam ficar verdes. Fonte: `.specify/memory/constitution.md` e a spec.
- Escala/escopo: um repositório; após a feature, 29 flags, 15 filesets, 52 fragmentos, 96 templates e 24 fixtures; o procedimento empacotado mantém 29 arquivos. Fonte: a spec e o README.
- Arquitetura e convenções: três slots do artefato (metadata XML, `archetype-resources/` e pós-processador Groovy); o pós-processador é composto por body, variables, generators e snippets; a matriz de fixtures prova a geração; o README publica as contagens. Fontes: `README.md`, `pom.xml` e `src/main/resources`.
- Paradigma: HÍBRIDO — templates Java orientados a objetos e scripts Groovy procedurais.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
Nenhuma lacuna detectada.

5. Faseamento
FASEAMENTO: DETECTADO (5 fases, via título)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Artefatos Logback/ELK fora da árvore gerada | US1 | P1 | — | Suítes de fileset/template e fixtures |
| Fase 2 | Flags e pós-processamento de log removidos | US2 | P2 | Fase 1 | Suítes de catálogo/pós-processador e fixtures |
| Fase 3 | Matriz de fixtures sem resíduos | US3 | P3 | Fase 2 | `FixturesMatrixTest` |
| Fase 4 | README técnico reconciliado | US4 | P4 | Fase 2 | `ReadmeConsistencyTest` |
| Fase 5 | Roadmap e constitution com o log no futuro | US5 | P5 | Fase 2 | Build completo e conferência da constitution |

Instruções de faseamento:
- Copie esta tabela para a seção "Faseamento" do plan.md.
- Preencha Depende de e Testes no plan.md.
- Se não houver evidência, use "—" e "Não informado".
- Não invente dependências nem testes.
- Não renumere as fases nem as user stories.
- Mantenha o vínculo Fase ↔ User Story ↔ Prioridade.
- Preserve os nomes e a ordem; não renomeie.
- Use "Fase" em português.
- Produza uma seção de plano técnico por fase.
- Cada fase deve ser implementável, testável e demonstrável isoladamente.
- Declare as dependências entre as fases.
- Não deixe preocupações de fases futuras vazarem para fases anteriores.
- Cubra, por fase, o data model, os contracts e o quickstart quando aplicável.

Critério de linguagem e didática (obrigatório):
- Leitor-alvo: estudante do 1º ano de Engenharia da Computação que não conhece o projeto; profissional recém-chegado à empresa; pessoa sem experiência em engenharia de software.
- Use linguagem simples, direta e objetiva; frases curtas; voz ativa.
- Explique cada termo técnico entre parênteses na primeira ocorrência, em linguagem popular e em uma frase.
- Não repita a explicação nas ocorrências seguintes; use o termo sem parênteses.
- Expanda cada sigla na primeira ocorrência.
- Inclua um exemplo curto em todo termo abstrato.
- Inclua a seção "Glossário" com a tabela Termo | Explicação simples | Onde aparece.
- A definição do glossário é a mesma da primeira ocorrência; o glossário é referência, não repetição no corpo.

Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo. | Seção 1 e 2 |
| Flag | Opção de ativação passada na linha de comando; liga ou desliga uma capacidade. | Seção 2 |
| Catálogo | Lista oficial das flags, com valor padrão e validação. | Seção 2 |
| Fileset | Agrupamento que mapeia arquivos-modelo para a árvore do projeto gerado. | Seção 2 |
| Pós-processador | Script que apaga, renomeia ou ajusta arquivos depois da geração. | Seção 2 |
| Fixture | Cenário de teste que combina flags e verifica o projeto gerado. | Seção 2 |
| Módulo gerado | Projeto final entregue ao operador e ao desenvolvedor. | Seção 1 e 2 |
| Logback | Biblioteca de logging que registra mensagens do sistema. | Seção 1 |
| ELK | Conjunto Elasticsearch, Logstash e Kibana para coletar, armazenar e visualizar logs. | Seção 1 |
| Constitution | Documento de princípios e restrições do projeto. | Seção 2 |
| Maven | Ferramenta que compila, testa e empacota projetos Java. | Seção 2 |
| JAR | Arquivo compactado que reúne o artefato e seus recursos. | Seção 2 |
| Groovy | Linguagem usada nos scripts de build e no pós-processador. | Seção 2 |
| Velocity | Motor de templates que preenche os arquivos-modelo do archetype. | Seção 2 |

6. Metadiretrizes para o Plan (não são requisitos do produto)
- Leia o spec.md e a constitution.
- Gere plan.md, research.md, data-model.md, contracts/ e quickstart.md.
- Preencha o Technical Context com o contexto detectado.
- Resolva as lacunas no research.md.
- Faça o Constitution Check e justifique violações no Complexity Tracking.
- Defina Project Structure e Structure Decision com base no repositório existente.
- Reutilize arquitetura, dependências e convenções de teste existentes.
- Não reespecifique requisitos nem invente escopo.
- Organize o plano conforme o faseamento da seção 5.
- Inclua a tabela de faseamento da seção 5 no plan.md, na seção "Faseamento".
- Mantenha as colunas Depende de e Testes na tabela do plan.md.
- Considere os princípios e restrições da seção 3 no Technical Context, no Constitution Check e no Complexity Tracking.
- Siga o status do artefato e a ação indicada no início do texto.
- Em CRIAÇÃO, crie o plan.md do zero.
