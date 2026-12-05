/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature: 018-c2-modular-monolith-domain-part1-shell-first-feature
Plan: specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md
Spec: specs/018-c2-modular-monolith-domain-part1-shell-first-feature/spec.md
Objetivo: fazer a geração atual produzir uma aplicação C2 (topologia — forma de organizar as partes de um sistema — de monolito modular em que cada parte é um pacote dentro da mesma aplicação), com uma única aplicação, um único descritor de build (arquivo que declara como o projeto é compilado e empacotado), uma entrada no pacote base (prefixo dos pacotes da aplicação), a infraestrutura compartilhada (parte usada por todas as funcionalidades) uma única vez e a primeira funcionalidade (feature: parte do produto que entrega um comportamento de negócio) como pacote próprio.

2. Mapa de fases do SpecKit pleno

Legenda da tabela: MODE: PHASED indica que a feature é faseada; PHASE é a fase do mapa; NAME é o nome; USER STORY (história de usuário: descrição curta de uma necessidade) é a origem; PRIORITY é a prioridade, sendo P1 a mais alta e P3 a mais baixa; TASK PHASE é a fase correspondente no tasks.md; DEPENDS ON é a dependência; TESTS é o que deve ser atualizado em testes. US1, US2 e US3 são os identificadores das user stories 1, 2 e 3. Archetype (molde de projeto que gera outros projetos a partir de um modelo) é o tipo de projeto deste repositório.

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Shell C2 + 1ª feature | US1 | P1 | Phase 3 | — | Atualizar as suítes e fixtures existentes |
| Fase 2 | Archetype partial para novas features | US2 | P2 | Phase 4 | Fase 1 | Atualizar as verificações existentes |
| Fase 3 | Fonte única dos templates | US3 | P3 | Phase 5 | Fase 1, Fase 2 | Atualizar as verificações existentes |

FASEAMENTO: DETECTADO (3 fases, via plano (tabela))

Pré-requisitos:
- Phase 1: Setup (preparação compartilhada).
- Phase 2: Foundational (base obrigatória).
- Fase final: Polish (acabamento e verificação final).

Dependências:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Phase 3 (Fase 1): depende de Foundational.
- Phase 4 (Fase 2): depende de Foundational + Fase 1.
- Phase 5 (Fase 3): depende de Foundational + Fase 1 + Fase 2.
- Polish: depende de todas as fases de feature.

Testes:
- Use a coluna Testes como fonte.
- Fase 1: atualizar as suítes de verificação (conjuntos de verificações automáticas que interrompem a construção quando uma regra é violada) e as fixtures (cenários de teste fixos com uma combinação de opções) existentes; não criar testes novos.
- Fases 2 e 3: atualizar as verificações existentes; não criar testes novos.
- Não há pedido de TDD (Test-Driven Development: escrever o teste antes do código) neste ciclo.
- Nenhuma fase pode terminar com suíte ou fixture vermelha.

Neste ciclo, somente a Fase 1 é executada. As Fases 2 e 3 ficam registradas para ciclos futuros e não devem ser implementadas agora.

### Como executar por fase da feature

Caminho canônico: `/speckit-gen-implement` (pergunta por fase). Os prompts abaixo são a alternativa manual de uma fase.

- Fase 1:
  `/speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Shell C2 + 1ª feature. Não execute as demais.`

- Fase 2:
  `/speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Archetype partial para novas features. Requer Fase 1. Não execute as demais.`

- Fase 3:
  `/speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Fonte única dos templates. Requer Fase 1, Fase 2. Não execute as demais.`

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".
- O comando de implementação detectado é `/speckit.implement`.

3. Artefatos disponíveis
- plan.md: presente
- spec.md: presente
- data-model.md: presente
- contracts/: presente
- research.md: presente
- quickstart.md: presente
- constitution: presente
- tasks template: presente

4. Convenções do projeto para as tarefas
- Estrutura e caminhos: módulo Maven (ferramenta de build e gestão de dependências) único `eda-archetype`; templates (modelos de texto usados para gerar arquivos) do gerador em `src/main/resources/archetype-resources/`; metadados de filesets (conjuntos de arquivos que o gerador copia junto) em `src/main/resources/META-INF/maven/archetype_metadata_filesets/`; fragmentos do pós-processador (programa que ajusta o projeto depois da geração) em `src/main/resources/META-INF/archetype_post_generate_{body,variables,generators,snippets}/`; suítes em `src/test/archetype-post-generate/`; fixtures em `src/test/resources/projects/<fixture>/`.
- Build (processo de compilar, testar e empacotar): `mvn -B clean install "-Darchetype.test.skip=true"`; `mvn -B clean integration-test`; `mvn -B clean test`; `mvn -B test "-Deda.verify.installed.jar=true"`.
- Testes: JUnit 4.13.2 (framework de testes para Java) no projeto gerado, via surefire (plugin do Maven que executa os testes); suítes em Groovy 4.0.28 (linguagem de script que roda dentro do Maven) no executor `src/test/groovy/run-archetype-post-generate-tests.groovy`; fixtures do `maven-archetype-plugin` 3.4.1 com `verify.groovy`.
- Lint: não identificado (não há plugin ou configuração de lint, a análise automática de estilo e de erros simples, no `pom.xml`, o arquivo de configuração do Maven).
- Framework de testes: JUnit 4.13.2, Groovy 4.0.28 e `maven-archetype-plugin` 3.4.1.
- Nomes e módulos: templates usam `__entity_name__`, `__entity_package_name__`, `${package}` e `${entity_package_name}`; os prefixos `body-` (corpo), `variables-` (variáveis), `generator-` (geradores) e `snippet-` (fragmentos) organizam o pós-processador; a ordem é body → variables → generators → snippets.
- CI (Continuous Integration: execução automática do build a cada mudança): `.github/workflows/ci.yml`, `windows-latest`, JDK 21 (Java Development Kit: conjunto de ferramentas para compilar e rodar Java); roda `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`.
- Fontes: `pom.xml`, `.github/workflows/ci.yml`, `README.md` (arquivo de apresentação e documentação do projeto), `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`, `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/contracts/`, `.specify/memory/constitution.md` e `.specify/templates/tasks-template.md`.

5. Instruções de geração de tarefas
- Leia plan.md, spec.md, os artefatos disponíveis e a constitution.
- Use o tasks template como estrutura.
- Phase 1: Setup.
- Phase 2: Foundational.
- Phase 3+: uma fase por user story, usando a tabela da seção 2.
- Fase final: Polish.
- Use a tabela da seção 2 como contrato.
- Reproduza as colunas Depende de e Testes no tasks.md.
- Inclua a seção "Dependências & Ordem de Execução" com as regras acima.
- Inclua a linha "Tests:" com o resumo: "atualização das suítes e fixtures existentes; nenhum teste novo".
- Não invente dependências nem testes.
- Nomeie cada fase de user story como "Phase N: User Story K - Fase M — <nome> (Priority: PM)".
- Não crie fases de feature próprias; não renumere.
- Inclua o bloco PHASE-MAP v1 e o bloco "Como executar por fase da feature" no topo do tasks.md; ele é o Mapa de fases.
- Preserve os nomes e a ordem das fases quando existirem.
- Use o formato `- [ ] T001 [P?] [US?] Descrição com caminho`.
- Use [P] apenas em tarefas paralelizáveis, com arquivos diferentes e sem dependência de tarefa incompleta.
- Use [USn] apenas nas fases de user story.
- Gere tarefas de teste somente se a spec, o plano, a constitution ou a entrada pedirem TDD/testes. Nesta feature, a coluna Testes pede atualização das suítes e fixtures existentes; gere tarefas de atualização, não testes novos.
- Use caminhos exatos de arquivo.
- Cite `data-model.md` e `Entity.field` nos tasks que implementam campos restritos.
- Inclua grafo de dependências, exemplos de paralelismo, critérios de teste independentes e a estratégia de entrega incremental. Não declare MVP (Minimum Viable Product: menor versão que entrega valor): a Fase 1 não é MVP e nenhuma fase deve receber esse rótulo.
- Não crie uma seção "Faseamento"; use "Mapa de fases".
- Não use tasks.md anterior.
- Não invente escopo; derive tudo da spec, do plano e dos artefatos.
- Respeite a constitution e justifique violações quando o template exigir.

Escopo obrigatório da Fase 1 (derivar de `plan.md` §Fase 1, `contracts/generated-tree.md`, `contracts/post-processor.md`, `contracts/verification-suites.md` e `contracts/public-docs.md`):
- Mover `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/ApiStarter.java` para `src/main/resources/archetype-resources/src/main/java/ApiStarter.java`; trocar o pacote para `${package}` e o `@ConfigurationPropertiesScan` (anotação do Spring, framework Java para construir aplicações, que manda procurar classes de configuração) para `${package}.config.properties`.
- Mover `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/config/properties/**` e `.../config/safe_routes/**` para `src/main/resources/archetype-resources/src/main/java/config/{properties,routes}/**`; renomear `safe_routes` para `routes`; trocar os pacotes para `${package}.config.properties...` e `${package}.config.routes`.
- Renomear e mover as 4 peças genéricas de autenticação (processo de provar quem é o usuário) (`AuthenticationController`, `AuthenticationService`, `JwtService`, `SecurityConfig`) de `.../__entity_package_name__/config/authentication/` para `src/main/resources/archetype-resources/src/main/java/config/authentication/`.
- Mover as 3 peças vinculadas à entidade (conceito do negócio que vira cadastro) (`__entity_name__AuthenticationRepository`, `__entity_name__UserDetails`, `__entity_name__UserDetailsService`) para a raiz de `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/`; remover a pasta `config/` da funcionalidade.
- Marcar `src/main/resources/META-INF/maven/archetype_metadata_filesets/fileset-16-enable_folder_src_test_java-src-test-java.xml` como `packaged="true"` (atributo que faz o plugin prefixar o pacote no caminho gerado); mover os 10 testes de configuração de `.../src/test/java/__entity_package_name__/config/properties/**` para `src/main/resources/archetype-resources/src/test/java/config/properties/**` e trocar seus pacotes para `${package}.config.properties...`.
- Manter os testes de contrato (descrição dos dados e das escolhas de uma funcionalidade) em `src/main/resources/archetype-resources/src/test/java/__entity_package_name__/contract/**` com o pacote `${package}.${entity_package_name}.contract`; alinhar `snippet-20` ao `generator-04` no caminho `<srcTestJava>/<project_package>/<entity_package_name>/contract`.
- Ajustar `body-06-path-src-main-variables.groovy`, `body-07-path-src-test-variables.groovy`, `body-09-path-security-variables.groovy`, os snippets (fragmentos de script) `02` a `12` e o `snippet-01`.
- Atualizar as suítes e fixtures listadas em `contracts/verification-suites.md`.
- Atualizar o README nos 4 pontos de `contracts/public-docs.md`.
- Executar os 4 comandos de aceite na ordem: `mvn -B clean test`; `mvn -B clean install "-Darchetype.test.skip=true"`; `mvn -B clean integration-test`; `mvn -B test "-Deda.verify.installed.jar=true"`.

Fora de escopo (não gerar tarefas):
- C1 (topologia em que cada parte é uma biblioteca separada), agregador (descritor de build que agrupa vários módulos), Kafka (plataforma de comunicação por eventos), Spring Modulith (biblioteca de modularização do Spring) e JPMS (Java Platform Module System: sistema de módulos do Java).
- Fases 2 e 3 executáveis neste ciclo.
- Geração de múltiplas funcionalidades.
- Migração de projetos já gerados.
- Novas opções, valores de configuração ou bibliotecas externas.
- Renomear a entrada da aplicação.
- Alterar os 29 arquivos do procedimento empacotado (conjunto de instruções que viaja no JAR, o arquivo compactado com o código).

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo da primeira fase executável e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em CRIAÇÃO, crie o tasks.md do zero.
- Não use o tasks.md anterior como base.
- Registre que as Phases 4 e 5 são roteiro para ciclos futuros; somente a Phase 3 será executada neste ciclo.
- Não declare MVP.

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
| Aplicação C2 | Topologia de monolito modular em que cada parte é um pacote dentro da mesma aplicação. | Contexto |
| Monolito modular | Uma aplicação única, organizada em partes internas bem separadas. | Contexto |
| Topologia | Forma de organizar as partes de um sistema. | Contexto |
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo. | Seção 2 |
| Autenticação | Processo de provar quem é o usuário. | Seção 5 |
| Entidade | Conceito do negócio que vira cadastro. | Seção 5 |
| Contrato | Descrição dos dados e das escolhas de uma funcionalidade. | Seção 5 |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica. | Contexto; Seção 5 |
| Descritor de build | Arquivo que declara como o projeto é compilado e empacotado. | Contexto |
| Pacote base | Prefixo dos pacotes da aplicação. | Contexto |
| Infraestrutura compartilhada | Parte da aplicação usada por todas as funcionalidades. | Contexto |
| Funcionalidade (feature) | Parte do produto que entrega um comportamento de negócio. | Contexto; Seção 2 |
| Suíte de verificação | Conjunto de verificações automáticas que interrompem a construção quando uma regra é violada. | Seção 2 |
| Fixture | Cenário de teste fixo com uma combinação de opções. | Seção 2 |
| TDD | Test-Driven Development: escrever o teste antes do código. | Seção 2 |
| Maven | Ferramenta de build e gestão de dependências. | Seção 4 |
| Template | Modelo de texto usado para gerar arquivos. | Seção 4 |
| Fileset | Conjunto de arquivos que o gerador copia junto. | Seção 4 |
| Pós-processador | Programa que ajusta o projeto depois da geração. | Seção 4 |
| Groovy | Linguagem de script que roda dentro do Maven. | Seção 4 |
| JUnit | Framework de testes para Java. | Seção 4 |
| Surefire | Plugin do Maven que executa os testes. | Seção 4 |
| CI | Continuous Integration: execução automática do build a cada mudança. | Seção 4 |
| JDK | Java Development Kit: conjunto de ferramentas para compilar e rodar Java. | Seção 4 |
| Lint | Análise automática de estilo e de erros simples no código. | Seção 4 |
| User story | História de usuário: descrição curta de uma necessidade. | Seção 2 |
| MVP | Minimum Viable Product: menor versão que entrega valor. | Seção 5 |
| C1 | Topologia em que cada parte é uma biblioteca separada. | Seção 5 |
| Agregador | Descritor de build que agrupa vários módulos. | Seção 5 |
| Kafka | Plataforma de comunicação por eventos. | Seção 5 |
| Spring Modulith | Biblioteca de modularização do Spring. | Seção 5 |
| JPMS | Java Platform Module System: sistema de módulos do Java. | Seção 5 |
