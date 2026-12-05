/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

O plan.md é o plano técnico (documento que descreve como a feature será implementada).

1. Contexto da feature
Feature (funcionalidade: parte do produto que entrega um comportamento de negócio): Shell C2 + Primeira Funcionalidade no Gerador de Aplicações.
Spec (especificação: documento que descreve o que a feature deve fazer): specs/018-c2-modular-monolith-domain-part1-shell-first-feature/spec.md.
Objetivo: fazer a geração atual produzir a casca (shell: estrutura inicial comum de uma aplicação) do C2 — topologia (forma de organizar as partes de um sistema) de monolito modular (uma aplicação única, organizada em partes internas bem separadas) em que cada parte é um pacote (agrupamento nomeado de código com uma fronteira lógica) —, com uma aplicação, um descritor de build (arquivo que declara como o projeto é compilado e empacotado), uma entrada no pacote base (prefixo dos pacotes da aplicação), a infraestrutura compartilhada (parte da aplicação usada por todas as funcionalidades) uma única vez e a primeira funcionalidade como pacote, preservando as 35 opções (flags: escolhas passadas ao gerador para ligar ou desligar uma capacidade), os 18 conjuntos de arquivos (filesets: grupos de arquivos que o gerador copia junto) e o comportamento atual.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java (linguagem de programação usada pelo projeto e pelos apps gerados) 17 na constituição (documento com os princípios obrigatórios do projeto); JDK (Java Development Kit: conjunto de ferramentas para compilar e rodar Java) 21 no CI (Continuous Integration: integração contínua, execução automática do build — processo de compilar, testar e empacotar o projeto — a cada mudança); Maven (ferramenta de build e gestão de dependências) 3.9.x, validado com 3.9.16; Groovy (linguagem de script que roda dentro do Maven) 4.0.28; templates Java e recursos Markdown (formato de texto simples com marcações) e JSON (JavaScript Object Notation: formato de texto para dados estruturados). Fontes: `.specify/memory/constitution.md`, `pom.xml`, `README.md`, `.github/workflows/ci.yml` e `specs/017-recompose-procedure-files/plan.md`.
- Dependências principais: Maven Archetype Plugin 3.4.1 (extensão do Maven que gera projetos a partir de um molde); `archetype-packaging` 3.4.1 (extensão que habilita o empacotamento de archetype); `xml-maven-plugin` 1.2.1 (plugin — peça que acrescenta uma função ao Maven — que transforma XML, formato de texto estruturado); `groovy-maven-plugin` 2.1.1 (plugin que executa scripts Groovy); Groovy 4.0.28; `groovy-json` 4.0.28; JUnit 4.13.2 (biblioteca de testes); Velocity 2.4.1 (motor de templates — modelos de texto usados para gerar arquivos) em escopo de teste. Nenhuma dependência nova é necessária. Fonte: `pom.xml`.
- Armazenamento: sistema de arquivos e JAR (Java ARchive: arquivo compactado com código e recursos); o artefato (produto final do build) não usa banco de dados. O armazenamento da aplicação gerada não é alterado por esta feature. Fontes: `specs/017-recompose-procedure-files/plan.md` e `spec.md`.
- Testes: 46 suítes (conjuntos de verificações automáticas) Groovy registradas no runner (programa que executa as suítes) — 48 arquivos, incluindo 2 auxiliares — em `src/test/archetype-post-generate/`; 26 fixtures (cenários fixos com uma combinação de opções) em `src/test/resources/projects/`; testes do projeto gerado em JUnit 5; comandos `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Fontes: `pom.xml`, `README.md`, `src/test/groovy/run-archetype-post-generate-tests.groovy` e contagem dos diretórios.
- Plataforma-alvo: JAR consumido por agentes (programas que leem instruções e executam tarefas) e operadores; Windows e POSIX (família de sistemas operacionais parecidos com Unix/Linux); CI em `windows-latest` com JDK 21. Fontes: `.github/workflows/ci.yml`, `README.md` e `specs/017-recompose-procedure-files/plan.md`.
- Tipo de projeto: archetype Maven (molde que gera projetos) e promptware (conjunto de instruções em texto que um agente lê); um único módulo Maven, sem agregador (descritor de build que agrupa vários módulos). Fontes: `pom.xml`, `README.md` e `spec.md`.
- Metas de performance: [NEEDS CLARIFICATION] — a spec não define meta; o plano 017 registra uma guarda de regressão (verificação que impede piora) de no máximo 10% sobre a linha de base local do plano 015, mas ela não é critério de aceite desta feature. Ver seção 4. Fontes: `spec.md` e `specs/017-recompose-procedure-files/plan.md`.
- Restrições: preservar 35 opções e 18 conjuntos de arquivos; preservar os 29 arquivos do procedimento empacotado (conjunto de instruções que o agente lê); manter o destino `<outputDir>/<artifactId>` (diretório de saída onde o projeto é criado e identificador do artefato); compilar em Java 17 e 21; não introduzir opção, valor de configuração ou biblioteca nova; não migrar (mover para a nova estrutura) projetos já gerados; preservar o comportamento do CRUD (Create, Read, Update, Delete: criar, ler, atualizar e apagar registros) e da autenticação (processo de provar quem é o usuário); executar somente a Fase (etapa do trabalho com entrega própria) 1 neste ciclo; não reordenar, agrupar ou subdividir as fases; não declarar a Fase 1 como MVP (Minimum Viable Product: menor versão que entrega valor); manter C1 (topologia em que cada parte é uma biblioteca — conjunto de código pronto para ser reutilizado — separada) fora deste ciclo. Fontes: `spec.md` e `.specify/memory/constitution.md`.
- Escala/escopo: 3 fases especificadas; 1 fase executada; 1 aplicação por geração; 1 funcionalidade nesta fase; 35 opções e 18 conjuntos de arquivos preservados; 29 arquivos de procedimento inalterados; 46 suítes e 26 fixtures existentes. Fontes: `spec.md`, `README.md` e contagem dos diretórios.
- Arquitetura e convenções: o projeto tem três camadas — inferência de entrada (prompt/procedimento), metadata XML (metadata: dados que descrevem o projeto) + Velocity e pós-processamento (etapa que ajusta o projeto depois da geração) Groovy; o catálogo é fragmentado em 35 `property-*.xml` e 18 `fileset-*.xml` e montado por XSLT (transformação de XML); o código gerado é organizado por funcionalidade, nunca por camada técnica; a configuração externalizada tem binding duplo (oferecer a configuração em variante imutável e mutável); credenciais (dados que provam quem é o usuário) ficam fora do repositório; antes de culpar o código, confirmar uma reinstalação limpa do archetype. No C2, a aplicação é única, o pacote base concentra o núcleo compartilhado (parte da aplicação usada por todas as funcionalidades) e cada funcionalidade é um pacote. Fontes: `.specify/memory/constitution.md`, `README.md`, `pom.xml` e `spec.md`.
- Paradigma: HÍBRIDO — o projeto combina scripts Groovy, templates Java e templates de texto. Fonte: `specs/017-recompose-procedure-files/plan.md`.
- Fontes: `.specify/memory/constitution.md`; `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/spec.md`; `specs/017-recompose-procedure-files/plan.md`; `README.md`; `pom.xml`; `.github/workflows/ci.yml`; `src/test/groovy/run-archetype-post-generate-tests.groovy`; `src/test/archetype-post-generate/`; `src/test/resources/projects/`; `src/main/resources/llm-maven-flags-inference/`; `src/main/resources/META-INF/maven/archetype_metadata_required_properties/`; `src/main/resources/META-INF/maven/archetype_metadata_filesets/`.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
- [NEEDS CLARIFICATION]: metas de performance da feature não estão definidas na spec; o plano 017 registra uma guarda de 10% sobre a linha de base local do plano 015, mas ela não é critério de aceite desta feature.
- [NEEDS CLARIFICATION]: a spec fixa 4 peças de autenticação genérica no núcleo e 3 vinculadas à entidade na funcionalidade, mas não nomeia quais das 7 classes atuais de autenticação pertencem a cada grupo; o research (documento de decisões técnicas) deve mapear a divisão.

5. Faseamento
FASEAMENTO: DETECTADO (3 fases, via título)

User Story (história de usuário: descrição curta de uma necessidade) e Prioridade (ordem de importância; P1 é a mais alta). US1, US2 e US3 significam User Story 1, 2 e 3.

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Shell C2 + 1ª feature | US1 | P1 | — | Atualizar as suítes e fixtures existentes |
| Fase 2 | Archetype partial para novas features | US2 | P2 | Fase 1 | Atualizar as verificações existentes |
| Fase 3 | Fonte única dos templates | US3 | P3 | Fase 1, Fase 2 | Atualizar as verificações existentes |

O nome "Archetype partial" significa gerador parcial: ele acrescenta apenas uma parte a um projeto existente.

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
- Cubra, por fase, o data model (modelo de dados), os contracts (contratos) e o quickstart (roteiro rápido de validação) quando aplicável.

6. Metadiretrizes para o Plan (não são requisitos do produto)
- Leia o spec.md e a constituição.
- Gere plan.md, research.md, data-model.md, contracts/ e quickstart.md.
- Preencha o Technical Context (contexto técnico) com o contexto detectado.
- Resolva as lacunas no research.md.
- Faça o Constitution Check (checagem da constituição) e justifique violações no Complexity Tracking (registro de complexidade).
- Defina Project Structure (estrutura do projeto) e Structure Decision (decisão de estrutura) com base no repositório existente.
- Reutilize arquitetura, dependências e convenções de teste existentes.
- Não reespecifique requisitos nem invente escopo.
- Organize o plano conforme o faseamento da seção 5.
- Inclua a tabela de faseamento da seção 5 no plan.md, na seção "Faseamento".
- Mantenha as colunas Depende de e Testes na tabela do plan.md.
- Considere os princípios e restrições da seção 3 no Technical Context, no Constitution Check e no Complexity Tracking.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA (regeneração total), regenere o plan.md por completo e refaça research.md, data-model.md, contracts/ e quickstart.md.
- Em CRIAÇÃO, crie o plan.md do zero.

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
| Java | Linguagem de programação usada pelo projeto e pelos apps gerados. | 2 |
| JDK | Java Development Kit: conjunto de ferramentas para compilar e rodar Java. | 2 |
| CI | Continuous Integration: integração contínua, execução automática do build a cada mudança. | 2 |
| Build | Processo de compilar, testar e empacotar o projeto. | 2 |
| Maven | Ferramenta de build e gestão de dependências. | 2 |
| Groovy | Linguagem de script que roda dentro do Maven. | 2 |
| Markdown | Formato de texto simples com marcações. | 2 |
| JSON | JavaScript Object Notation: formato de texto para dados estruturados. | 2 |
| Plugin | Peça que acrescenta uma função ao Maven. | 2 |
| JUnit | Biblioteca de testes. | 2 |
| Template | Modelo de texto usado para gerar arquivos. | 2; 5 |
| JAR | Java ARchive: arquivo compactado com código e recursos. | 2 |
| Artefato | Produto final do build. | 2 |
| Suíte | Conjunto de verificações automáticas. | 2 |
| Runner | Programa que executa as suítes. | 2 |
| Fixture | Cenário fixo com uma combinação de opções. | 2; 5 |
| POSIX | Família de sistemas operacionais parecidos com Unix/Linux. | 2 |
| Agente | Programa que lê instruções e executa tarefas. | 2 |
| Archetype | Molde que gera projetos. | 2 |
| Promptware | Conjunto de instruções em texto que um agente lê. | 2 |
| Agregador | Descritor de build que agrupa vários módulos. | 2 |
| Performance | Desempenho: tempo e recursos que o build consome. | 2 |
| Guarda de regressão | Verificação que impede piora. | 2 |
| Flag (opção) | Escolha passada ao gerador para ligar ou desligar uma capacidade. | 1; 2 |
| Fileset (conjunto de arquivos) | Grupo de arquivos que o gerador copia junto. | 1; 2 |
| outputDir | Diretório de saída onde o projeto é criado. | 2 |
| artifactId | Identificador do artefato. | 2 |
| CRUD | Create, Read, Update, Delete: criar, ler, atualizar e apagar registros. | 2 |
| Autenticação | Processo de provar quem é o usuário. | 2 |
| MVP | Minimum Viable Product: menor versão que entrega valor. | 2 |
| Migração | Ato de mover um projeto já gerado para a nova estrutura. | 2 |
| C1 | Topologia em que cada parte é uma biblioteca separada. | 2 |
| Biblioteca | Conjunto de código pronto para ser reutilizado. | 2 |
| Fase | Etapa do trabalho com entrega própria. | 2; 5 |
| XML | Formato de texto estruturado. | 2 |
| Metadata | Dados que descrevem o projeto. | 2 |
| XSLT | Transformação de XML. | 2 |
| Pós-processamento | Etapa que ajusta o projeto depois da geração. | 2 |
| Binding duplo | Oferecer a configuração em variante imutável e mutável. | 2 |
| Credencial | Dado que prova quem é o usuário. | 2 |
| Topologia | Forma de organizar as partes de um sistema. | 1; 2 |
| Monolito modular | Uma aplicação única, organizada em partes internas bem separadas. | 1; 2 |
| C2 | Topologia de monolito modular em que cada parte é um pacote dentro da mesma aplicação. | 1; 2 |
| Shell (casca) | Estrutura inicial comum de uma aplicação. | 1; 5 |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica. | 1; 2 |
| Núcleo compartilhado | Parte da aplicação usada por todas as funcionalidades. | 2 |
| Funcionalidade (feature) | Parte do produto que entrega um comportamento de negócio. | 1; 2; 5 |
| User story | História de usuário: descrição curta de uma necessidade. | 5 |
| Prioridade | Ordem de importância; P1 é a mais alta. | 5 |
| Partial (parcial) | Gerador que acrescenta apenas uma parte a um projeto existente. | 5 |
| Spec | Especificação: documento que descreve o que a feature deve fazer. | 1 |
| Plan | Plano técnico: documento que descreve como a feature será implementada. | 6 |
| Constituição | Documento com os princípios obrigatórios do projeto. | 2; 6 |
| Research | Documento de decisões técnicas. | 4; 6 |
| Data model | Modelo de dados. | 6 |
| Contracts | Contratos. | 6 |
| Quickstart | Roteiro rápido de validação. | 6 |
