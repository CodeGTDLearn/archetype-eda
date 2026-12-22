/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: Segunda Opção de Prompt com Opções do Archetype Perguntadas pelo Agente (039-opcao-de-questions-via-agente-nas)
Spec: C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261222-141830\specs\039-opcao-de-questions-via-agente-nas\spec.md (especificação da entrega)
Objetivo: Criar uma segunda opção de prompt (texto de instrução entregue ao agente de código — programa que lê o procedimento e executa a geração) no tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” do README.md (arquivo de documentação do projeto): o agente pergunta ao usuário cada opção do archetype (molde que gera um projeto de aplicação a partir de um comando; opções do archetype: escolhas que podem tirar o archetype do padrão), monta um segundo fragmento velado (trecho montado sem exibição automática, com as opções do archetype preenchidas pelas respostas) e o soma ao primeiro fragmento (prompt atual sem as opções do archetype) no lugar do item 7, preservando o pré-processamento (conjunto de etapas de leitura e preparação antes da geração) atual.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 (linguagem de programação) no build (processo de compilar, testar e empacotar o artefato — arquivo final gerado pelo build); JDK 21 (Java Development Kit — kit para desenvolver e executar programas Java) no CI (Continuous Integration — integração contínua, execução automática de build e testes); Groovy 4.0.28 (linguagem de programação usada nos scripts do build e do pós-processamento — etapa que ajusta pastas e arquivos depois da geração) nos scripts; JUnit 4.13.2 (biblioteca de testes automatizados para Java) nos testes; Maven 3.9.16 (ferramenta que compila, testa e empacota projetos escritos em Java) registrado na constitution (conjunto de princípios do projeto). O pom.xml (arquivo de configuração do build Maven) não fixa versão de compilação (fontes: .specify/memory/constitution.md, pom.xml, .github/workflows/ci.yml, specs/037-auditoria-das-03-fases-de-processamento/plan.md).
- Dependências principais: archetype-packaging 3.4.1 e maven-archetype-plugin 3.4.1 (plugins — extensões que adicionam uma função ao Maven — que empacotam o archetype e executam a geração e os testes de integração); maven-surefire-plugin 3.2.5; xml-maven-plugin 1.2.1; groovy-maven-plugin 2.1.1 com Groovy 4.0.28 e groovy-xml 4.0.28; groovy-json 4.0.28 (escopo de teste); velocity-engine-core 2.4.1 (escopo de teste; Velocity — mecanismo de modelos que preenche os templates, ou modelos de texto com espaços a preencher, do archetype); JUnit 4.13.2; Spring Boot 4.0.0 (framework — estrutura reutilizável que serve de base para uma aplicação — que simplifica a criação de aplicações Java) nos módulos gerados (fontes: pom.xml, .specify/memory/constitution.md). Nenhuma dependência nova é necessária para esta feature (fonte: spec 039).
- Armazenamento: sistema de arquivos; o README.md guarda a documentação e o prompt de manejo do agente; o procedimento empacotado (conjunto de instruções lido pelo agente de código para executar a geração) viaja dentro do JAR (Java ARchive — arquivo empacotado que reúne o artefato e seus recursos), em src/main/resources/llm-maven-flags-inference/ com 54 arquivos (48 Markdown — formato de texto simples com marcações leves — e 6 JSON — JavaScript Object Notation, formato de texto para dados estruturados); não há banco de dados (fontes: 037 plan.md, README.md, pom.xml).
- Testes: 48 suítes (conjuntos de testes) Groovy mais 2 helpers (arquivos auxiliares de teste) em src/test/archetype-post-generate/, executadas pelo runner (executor de testes) src/test/groovy/run-archetype-post-generate-tests.groovy na fase test; 24 fixtures de integração (cenários de geração usados nos testes de integração) em src/test/resources/projects/; testes de contrato (verificações automatizadas que fixam caminho, contagem ou comportamento) em src/test; CI em três passos: `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"` (fontes: specs/037-auditoria-das-03-fases-de-processamento/plan.md, .github/workflows/ci.yml).
- Plataforma-alvo: Windows, Linux e macOS; CI em windows-latest com JDK 21 Zulu; o fluxo deve funcionar em qualquer harness (ambiente onde o agente de código executa; por exemplo OpenCode ou Spec Kit) (fontes: 037 plan.md, .github/workflows/ci.yml).
- Tipo de projeto: Maven Archetype (packaging=maven-archetype) que gera módulos de API (Application Programming Interface — interface de programação que permite a outros sistemas usar o módulo) Spring Boot; README.md como documentação; procedimento empacotado com 54 arquivos em 13 subpastas (fontes: pom.xml, README.md, 037 plan.md).
- Metas de performance: sem meta quantitativa (resolvido em specs/037-auditoria-das-03-fases-de-processamento/research.md R1); esta feature altera documentação e texto de prompt, sem requisito de latência; o critério é determinismo (propriedade de gerar sempre o mesmo resultado para a mesma entrada) e equivalência textual (fontes: 037 research.md, spec 039).
- Restrições: o comportamento do pré-processamento, do processamento (etapa em que o Maven gera o projeto) e do pós-processamento não pode mudar; não criar flag (opção que liga ou desliga uma capacidade do projeto gerado) nova no catálogo (lista das flags com seus valores padrão, com 29 flags); a mudança deve ser mínima no código e na estrutura; o tipo 1 deve permanecer intacto; o procedimento empacotado no JAR não pode ser alterado; a constitution exige capacidade opcional controlada por flag, convenção fixa de nomes para artefatos de extensão, código gerado organizado por funcionalidade, binding duplo de configuração (duas formas de ligar a configuração externa: imutável e mutável), credenciais nunca no repositório e validação de reinstalação limpa antes de culpar o código (fontes: spec 039, .specify/memory/constitution.md).
- Escala/escopo: 1 tópico do README.md; 2 tipos de prompt; itens 0 a 9 após a renumeração; 1 bloco de opções do archetype (lista das opções do archetype com marcação de desvio e valor padrão) com subitens de testabilidade, externalização de propriedades, build, Git (sistema que guarda o histórico de versões do projeto) e metadados; 29 flags no catálogo; 54 arquivos no procedimento empacotado (inalterados); 5 fases na spec 039; nenhuma interface web, banco de dados ou serviço externo (fontes: spec 039, README.md).
- Arquitetura e convenções: Eda Archetype (archetype do tipo Maven) com composição em Groovy no build-time (momento da montagem do artefato), processamento via metadata XML (arquivo de definição do catálogo do archetype em formato XML — Extensible Markup Language, texto com marcações) e Velocity, e pós-processamento em Groovy; código gerado organizado por funcionalidade de domínio; convenção fixa de nomes para artefatos de extensão; prompts de pré-processamento em src/main/resources/llm-maven-flags-inference/ com 54 arquivos em 13 subpastas; o README.md é documentação, não fonte de execução do procedimento (fontes: .specify/memory/constitution.md, README.md, 037 plan.md).
- Paradigma: HÍBRIDO — forma de organizar o código que mistura scripts Groovy procedurais (estilo em que o programa é uma sequência de passos) e templates Java orientados a objetos (estilo em que o programa se organiza em classes e objetos) (fonte: 037 plan.md).
- Fontes: `.specify/memory/constitution.md`; `specs/037-auditoria-das-03-fases-de-processamento/plan.md`; `specs/037-auditoria-das-03-fases-de-processamento/research.md`; `.github/workflows/ci.yml`; `pom.xml`; `README.md`; `specs/039-opcao-de-questions-via-agente-nas/spec.md`; `src/main/groovy/`; `src/test/`.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
Nenhuma lacuna detectada.

5. Faseamento
FASEAMENTO: DETECTADO (5 fases, via título)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Tipos de prompt e renumeração no README.md | US1 | P1 | — | Não informado |
| Fase 2 | Prompt curto do tipo interativo e origem da lista de opções | US2 | P2 | — | Não informado |
| Fase 3 | Coleta interativa das opções do archetype | US3 | P3 | — | Não informado |
| Fase 4 | Segundo fragmento velado e soma dos dois fragmentos | US4 | P4 | — | Não informado |
| Fase 5 | Conferência final e prova de não disrupção | US5 | P5 | — | Não informado |

Instruções de faseamento:
- Copie esta tabela para a seção "Faseamento" do plan.md.
- Preencha Depende de e Testes no plan.md.
- Se não houver evidência, use "—" e "Não informado".
- Não invente dependências nem testes.
- Não renumere as fases nem as user stories.
- Mantenha o vínculo Fase ↔ User Story ↔ Prioridade.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase ou Phase.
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
| Feature | Entrega descrita pela spec. | Contexto da feature |
| Spec | Especificação da entrega. | Contexto da feature |
| Prompt | Texto de instrução entregue ao agente de código. | Contexto da feature |
| Agente de código | Programa que lê o procedimento e executa a geração. | Contexto da feature |
| OpenCode | Ambiente do agente de código citado no nome do tópico do README.md. | Contexto da feature |
| README.md | Arquivo de documentação do projeto. | Contexto da feature |
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Contexto da feature |
| Opções do archetype | Escolhas que podem tirar o archetype do padrão. | Contexto da feature |
| Segundo fragmento velado | Trecho montado sem exibição automática, com as opções do archetype preenchidas pelas respostas. | Contexto da feature |
| Primeiro fragmento | Prompt atual sem as opções do archetype. | Contexto da feature |
| Pré-processamento | Conjunto de etapas de leitura e preparação antes da geração. | Contexto da feature |
| Java | Linguagem de programação. | Contexto técnico |
| Build | Processo de compilar, testar e empacotar o artefato. | Contexto técnico |
| Artefato | Arquivo final gerado pelo build. | Contexto técnico |
| JDK | Java Development Kit; kit para desenvolver e executar programas Java. | Contexto técnico |
| CI | Continuous Integration; integração contínua, execução automática de build e testes. | Contexto técnico |
| Groovy | Linguagem de programação usada nos scripts do build e do pós-processamento. | Contexto técnico |
| Pós-processamento | Etapa que ajusta pastas e arquivos depois da geração. | Contexto técnico |
| JUnit | Biblioteca de testes automatizados para Java. | Contexto técnico |
| Maven | Ferramenta que compila, testa e empacota projetos escritos em Java. | Contexto técnico |
| Constitution | Conjunto de princípios do projeto. | Contexto técnico |
| pom.xml | Arquivo de configuração do build Maven. | Contexto técnico |
| Plugin | Extensão que adiciona uma função ao Maven. | Contexto técnico |
| Template | Modelo de texto com espaços a preencher. | Contexto técnico |
| Velocity | Mecanismo de modelos que preenche os templates do archetype. | Contexto técnico |
| Spring Boot | Framework (estrutura reutilizável que serve de base para uma aplicação) que simplifica a criação de aplicações Java. | Contexto técnico |
| Framework | Estrutura reutilizável que serve de base para uma aplicação. | Contexto técnico |
| Procedimento empacotado | Conjunto de instruções lido pelo agente de código para executar a geração. | Contexto técnico |
| JAR | Java ARchive; arquivo empacotado que reúne o artefato e seus recursos. | Contexto técnico |
| Markdown | Formato de texto simples com marcações leves. | Contexto técnico |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Contexto técnico |
| Suíte | Conjunto de testes. | Contexto técnico |
| Helper | Arquivo auxiliar de teste. | Contexto técnico |
| Runner | Executor de testes. | Contexto técnico |
| Fixture de integração | Cenário de geração usado nos testes de integração. | Contexto técnico |
| Teste de contrato | Verificação automatizada que fixa caminho, contagem ou comportamento. | Contexto técnico |
| Harness | Ambiente onde o agente de código executa; por exemplo OpenCode ou Spec Kit. | Contexto técnico |
| Spec Kit | Ambiente de comandos de especificação citado como exemplo de harness. | Contexto técnico |
| API | Application Programming Interface; interface de programação que permite a outros sistemas usar o módulo. | Contexto técnico |
| Determinismo | Propriedade de gerar sempre o mesmo resultado para a mesma entrada. | Contexto técnico |
| Processamento | Etapa em que o Maven gera o projeto. | Contexto técnico |
| Flag | Opção que liga ou desliga uma capacidade do projeto gerado. | Contexto técnico |
| Catálogo | Lista das flags com seus valores padrão. | Contexto técnico |
| Binding duplo de configuração | Duas formas de ligar a configuração externa: imutável e mutável. | Contexto técnico |
| Bloco de opções do archetype | Lista das opções do archetype com marcação de desvio e valor padrão. | Contexto técnico |
| Git | Sistema que guarda o histórico de versões do projeto. | Contexto técnico |
| Build-time | Momento da montagem do artefato. | Contexto técnico |
| Metadata XML | Arquivo de definição do catálogo do archetype em formato XML. | Contexto técnico |
| XML | Extensible Markup Language; texto com marcações. | Contexto técnico |
| Paradigma | Forma de organizar o código. | Contexto técnico |
| Procedural | Estilo em que o programa é uma sequência de passos. | Contexto técnico |
| Orientado a objetos | Estilo em que o programa se organiza em classes e objetos. | Contexto técnico |
| Fase | Etapa fechada da entrega, com resultado próprio. | Faseamento |
| User story | Descrição curta de uma necessidade do usuário. | Faseamento |
| plan.md | Arquivo do plano técnico da feature. | Status / Metadiretrizes |
| research.md | Documento que resolve lacunas técnicas do plano. | Metadiretrizes |
| data-model.md | Documento do modelo de dados da feature. | Metadiretrizes |
| contracts/ | Pasta com os contratos do plano. | Metadiretrizes |
| quickstart.md | Guia rápido de validação da feature. | Metadiretrizes |
| Technical Context | Seção do plan.md com o contexto técnico. | Metadiretrizes |
| Constitution Check | Seção do plan.md que confere o plano contra os princípios do projeto. | Metadiretrizes |
| Complexity Tracking | Seção do plan.md que justifica complexidade ou violações. | Metadiretrizes |
| Project Structure | Seção do plan.md com a estrutura do projeto. | Metadiretrizes |
| Structure Decision | Decisão da estrutura registrada no plan.md. | Metadiretrizes |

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
