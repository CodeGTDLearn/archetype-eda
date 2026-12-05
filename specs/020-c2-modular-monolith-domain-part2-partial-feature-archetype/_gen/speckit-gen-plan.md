/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: Archetype Parcial Standalone para Acrescentar Funcionalidades a Aplicações C2
Spec: specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/spec.md
Objetivo: criar um gerador parcial independente que acrescenta uma funcionalidade a uma aplicação C2 existente sem recriar a base, com contrato por funcionalidade, guardas e verificação ponta a ponta.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 na constitution (documento com os princípios obrigatórios do projeto); JDK 21 no CI (Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: o `java` e o `javac`); Maven 3.9.16 (ferramenta de build; exemplo: o comando que compila e empacota o projeto); Groovy 4.0.28 (linguagem dos scripts de pós-processamento); modelos em Java, XML (eXtensible Markup Language: formato de texto com marcações para dados; exemplo: o catálogo de opções) e JSON (JavaScript Object Notation: formato de texto para dados estruturados; exemplo: o contrato de uma funcionalidade). Fontes: `.specify/memory/constitution.md`, `pom.xml`, `README.md`, `.github/workflows/ci.yml`.
- Dependências principais: Maven Archetype Plugin 3.4.1 (extensão que gera projetos a partir de um molde); `archetype-packaging` 3.4.1; `xml-maven-plugin` 1.2.1 (executa a transformação do catálogo XML); `groovy-maven-plugin` 2.1.1; Groovy 4.0.28; `groovy-json` 4.0.28; JUnit 4.13.2 (biblioteca de testes do gerador); Velocity 2.4.1 em escopo de teste (motor de modelos que substitui variáveis nos arquivos; exemplo: o programa que preenche o nome da entidade). Nenhuma dependência de produção nova: o parcial reutiliza as versões já fixadas no build raiz. Fontes: `pom.xml`, `specs/019-partial-feature-archetype/plan.md`.
- Armazenamento: sistema de arquivos e JAR (Java ARchive: arquivo compactado com código e recursos; exemplo: o arquivo instalável do molde). O gerador não usa banco de dados; o armazenamento da aplicação gerada não muda nesta feature. Fontes: `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`, `spec.md`.
- Testes: 46 suítes registradas no runner (48 arquivos `.groovy`, incluindo 2 auxiliares) em `src/test/archetype-post-generate/`; 26 cenários fixos (fixtures: combinações de opções usadas nos testes; exemplo: o cenário `entity-contract`) em `src/test/resources/projects/`; JUnit 5 nos projetos gerados. Comandos de aceite: `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B -f feature-archetype/pom.xml clean install`, `mvn -B test "-Deda.combined=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Fontes: `pom.xml`, `README.md`, `src/test/groovy/run-archetype-post-generate-tests.groovy`, contagem de `src/test/archetype-post-generate/` e `src/test/resources/projects/`.
- Plataforma-alvo: JAR consumido por agentes de código (programa que lê instruções e executa tarefas; exemplo: o agente que monta a geração) e operadores (pessoa que executa a geração); Windows e POSIX (família de sistemas operacionais parecidos com Unix/Linux); CI em `windows-latest` com JDK 21. Fontes: `.github/workflows/ci.yml`, `README.md`, `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`.
- Tipo de projeto: arquétipo Maven (molde que gera projetos) e promptware (conjunto de instruções em texto que um agente lê; exemplo: os documentos que descrevem como gerar a aplicação); o repositório tem um módulo Maven único (parte separada do build; exemplo: o módulo raiz que produz o shell), sem agregador (descritor de build que agrupa vários módulos). A Fase 2 adiciona um projeto Maven separado em `feature-archetype/`, fora do build raiz, sem transformar a raiz em agregador. Fontes: `pom.xml`, `README.md`, `spec.md`.
- Metas de performance: a feature não tem meta própria. A guarda de regressão de no máximo 10% registrada no plano 018 permanece informativa e não é critério de aceite. Fontes: `spec.md`, `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`.
- Restrições: preservar 35 opções e 18 conjuntos de arquivos no shell; o parcial tem 9 opções e 2 conjuntos; nenhuma opção nova; não aceitar nome de pacote de entidade com pontos; não migrar projetos já gerados; executar somente a Fase 2 neste ciclo; não alterar documentos históricos nem artefatos do mapa do projeto; confirmar uma instalação limpa antes de culpar o código; a aplicação gerada continua compilando e as rotas das duas funcionalidades respondem. Fontes: `spec.md`, `.specify/memory/constitution.md`.
- Escala/escopo: 12 fases; 1 pacote de funcionalidade por execução do parcial; 14 modelos (4 principais + 10 de contrato); 2 conjuntos de arquivos; 9 opções; 26 cenários fixos confirmados no repositório; 35 opções e 18 conjuntos no shell. Fontes: `spec.md`, contagem de `src/test/resources/projects` e `src/main/resources/META-INF/maven/`.
- Arquitetura e convenções: topologia C2 (monolito modular em que cada parte é um pacote dentro de uma única aplicação); código gerado organizado por funcionalidade, nunca por camada técnica; infraestrutura compartilhada uma única vez no pacote base; contrato por funcionalidade; fragmentos de pós-processamento nomeados com prefixos fixos (`body-`, `variables-`, `generator-`, `snippet-`); catálogo XML fragmentado e materializado por transformação; sem agregador; o parcial é acionado por `mvn archetype:generate` apontando para a raiz da aplicação, com identificador sentinela. Fontes: `.specify/memory/constitution.md`, `README.md`, `spec.md`, `specs/019-partial-feature-archetype/plan.md`.
- Paradigma: HÍBRIDO. O projeto combina scripts Groovy, modelos Java e modelos de texto; não é um projeto puramente OOP (Object-Oriented Programming: programação orientada a objetos; exemplo: classes com dados e comportamentos). Fontes: `.specify/memory/constitution.md`, `specs/019-partial-feature-archetype/plan.md`.
- Fontes: `.specify/memory/constitution.md`; `pom.xml`; `.github/workflows/ci.yml`; `README.md`; `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/spec.md`; `specs/019-partial-feature-archetype/plan.md`; `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`; `src/main/resources/META-INF/maven/archetype-metadata.xml`; `src/main/resources/META-INF/archetype_post_generate_*`; `src/main/resources/archetype-resources/src/{main,test}/java`; `src/test/archetype-post-generate/`; `src/test/resources/projects/`.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
Nenhuma lacuna detectada.

5. Faseamento
FASEAMENTO: DETECTADO (12 fases, via título)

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

Instruções de faseamento:
- Copie esta tabela para a seção "Faseamento" do plan.md.
- Preencha Depende de e Testes no plan.md.
- Se não houver evidência, use "—" e "Não informado".
- Não invente dependências nem testes.
- Não renumere as fases nem as user stories.
- Mantenha o vínculo Fase ↔ User Story ↔ Prioridade.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase.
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
| Roadmap | Plano de longo prazo em etapas; exemplo: Fase 1, Fase 2, Fase 3. | Contexto da feature |
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica. | Contexto técnico |
| C2 | Monolito modular em que cada parte é um pacote dentro de uma única aplicação. | Contexto técnico |
| C1 | Topologia em que cada parte é uma biblioteca separada; fica fora desta feature. | Contexto técnico |
| Funcionalidade (feature) | Parte do produto que entrega um comportamento de negócio; exemplo: cadastro de cliente. | Contexto da feature; Fases 1 a 12 |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica; exemplo: o pacote de clientes. | Contexto técnico; Fase 1 |
| Pacote base | Prefixo dos pacotes da aplicação; exemplo: br.com.petshopfeliz. | Contexto técnico; Fase 5 |
| Descritor de build | Arquivo que declara como o projeto é compilado e empacotado; exemplo: o POM. | Contexto técnico; Fase 3 |
| POM | Project Object Model: arquivo de configuração do Maven; exemplo: o arquivo que lista dependências e plugins. | Contexto técnico; Fase 3 |
| GAV | Grupo, artefato e versão que identificam um artefato Maven; exemplo: com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT. | Fase 1 |
| Conjunto de arquivos (fileset) | Grupo de arquivos que o gerador copia junto; exemplo: o grupo dos testes de contrato. | Contexto técnico; Fase 1 |
| Pós-processador | Programa que ajusta o projeto depois da geração; exemplo: o programa que cria as verificações de contrato. | Contexto técnico; Fase 7 |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: o cenário `entity-contract`. | Contexto técnico; Fase 11 |
| Suíte de verificação | Conjunto de verificações automáticas que interrompem a construção quando uma regra é violada. | Contexto técnico; Fase 11 |
| Contrato | Descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade. | Contexto técnico; Fase 5 |
| Opção (flag) | Escolha passada ao gerador para ligar ou desligar uma capacidade; exemplo: ligar ou desligar o lombok. | Contexto técnico; Fase 2 |
| Shell (casca) | Estrutura inicial comum de uma aplicação, antes de receber novas funcionalidades. | Contexto técnico; Fase 1 |
| Módulo independente | Parte do gerador que é construída e instalada sozinha, sem depender do build principal. | Contexto técnico; Fase 1 |
| JAR | Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato instalável do molde. | Contexto técnico |
| CI | Continuous Integration: execução automática do build e dos testes a cada mudança; exemplo: o fluxo que roda no GitHub Actions. | Contexto técnico; Fase 12 |
| JUnit | Biblioteca de testes para Java; exemplo: a biblioteca que executa os testes das classes. | Contexto técnico |
| Groovy | Linguagem de programação usada nos scripts do build; exemplo: o script que compõe o pós-processador. | Contexto técnico |
| Maven | Ferramenta de build que compila, testa e empacota; exemplo: o comando `mvn install`. | Contexto técnico |
| Velocity | Motor de modelos que substitui variáveis nos arquivos; exemplo: o programa que preenche o nome da entidade. | Contexto técnico |
| XML | eXtensible Markup Language: formato de texto com marcações para dados; exemplo: o catálogo de opções. | Contexto técnico |
| JSON | JavaScript Object Notation: formato de texto para dados estruturados; exemplo: o contrato de uma funcionalidade. | Contexto técnico |
| OOP | Object-Oriented Programming: programação orientada a objetos; exemplo: classes com dados e comportamentos. | Contexto técnico |
| Híbrido | Paradigma que mistura estilos; exemplo: scripts Groovy mais modelos Java. | Contexto técnico |
| MVP | Minimum Viable Product: menor versão que entrega valor; exemplo: a primeira fatia ponta a ponta. | Fase 1 |
| Parcial | Gerador que acrescenta apenas uma parte a um projeto existente; exemplo: gerar só o pacote de uma nova funcionalidade. | Contexto da feature |
| Oráculo de teste | Referência usada para comparar resultados; exemplo: gerar o app completo para conferir o parcial na Fase 4. | Contexto da feature |
| Guarda | Verificação automática que impede um estado indesejado; exemplo: falhar quando o pacote não coincide. | Fase 8 |
| Lombok | Biblioteca que gera getters e setters automaticamente; exemplo: evita escrever à mão os métodos de acesso. | Fase 2 |
| Enum | Lista fechada de valores; exemplo: status ATIVO ou INATIVO. | Fase 4 |
| CRUD | Create, Read, Update, Delete: criar, ler, atualizar e apagar registros. | Fase 4 |
| API | Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro. | Contexto da feature |
| E2E | End-to-End: teste do fluxo completo, do início ao fim; exemplo: gerar o app, acrescentar a funcionalidade e chamar as rotas. | Fase 12 |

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
- Em REESCRITA COMPLETA, regenere o plan.md por completo e refaça research.md, data-model.md, contracts/ e quickstart.md.
- Em CRIAÇÃO, crie o plan.md do zero.
