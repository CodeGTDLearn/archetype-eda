/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: Auditoria dos Selos e Etapas do Pré-processamento
Spec: specs/037-auditoria-das-03-fases-de-processamento/spec.md
Objetivo: Dar ao operador e ao mantenedor do archetype (molde que gera um projeto de aplicação a partir de um comando) certeza auditável, sob demanda e em qualquer harness (ambiente onde o agente de código — programa que lê o procedimento e executa a geração — executa; por exemplo OpenCode ou Spec Kit), de que o agente percorreu todos os 43 documentos obrigatórios do pré-processamento (conjunto de etapas de leitura e preparação antes da geração), com selos únicos (códigos curtos únicos que comprovam que cada prompt — arquivo de instrução que o agente lê e executa em uma etapa — foi aberto até o fim), manifesto (lista de referência com caminho, selo, ordem e política — regra que define quando um prompt é obrigatório, condicional ou sob demanda — de cada prompt), registro do último ciclo (arquivo único que guarda os selos e etapas do ciclo mais recente e é sobrescrito no ciclo seguinte) e verificador determinístico (script — programa curto que executa uma tarefa — que compara o registro com o manifesto e gera sempre a mesma resposta para a mesma entrada), cobrindo pré-processamento, processamento (etapa em que o Maven — ferramenta que compila, testa e empacota projetos escritos em Java, linguagem de programação — gera o módulo) e pós-processamento (etapa que ajusta pastas e arquivos depois da geração, feita em Groovy — linguagem de programação usada nos scripts do pós-processamento), conforme a spec 037 (especificação da feature, ou seja, a descrição do que deve ser entregue; feature é uma funcionalidade entregue em uma rodada de trabalho).

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 no build (processo de compilar, testar e empacotar o artefato); JDK 21 (Java Development Kit — kit para desenvolver e executar programas Java) no CI (Continuous Integration — integração contínua, execução automática de build e testes); Groovy 4.0.28 nos scripts; JUnit 4.13.2 (biblioteca de testes automatizados para Java) nos testes; Maven 3.9.x (versão registrada na constitution — conjunto de princípios do projeto —: 3.9.16). O arquivo de configuração do Maven (pom.xml) não fixa versão de compilação; o valor padrão de java_version é 21 e as fixtures de integração (cenários de geração usados nos testes de integração) usam 17. [Fontes: .specify/memory/constitution.md; pom.xml; specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md]
- Dependências principais: Maven Archetype Plugin 3.4.1 (plugin que executa a geração, o empacotamento e os testes de integração do archetype); archetype-packaging 3.4.1; velocity-engine-core 2.4.1 (escopo de teste); groovy-json 4.0.28 (escopo de teste); groovy-maven-plugin 2.1.1 (Groovy 4.0.28 e groovy-xml); xml-maven-plugin 1.2.1; Spring Boot 4.0.0 (framework — estrutura reutilizável — que simplifica a criação de aplicações Java) nos módulos gerados. [Fontes: pom.xml; .specify/memory/constitution.md; specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md]
- Armazenamento: sistema de arquivos; o procedimento empacotado (conjunto de instruções lido pelo agente de código para executar a geração) viaja dentro do JAR (Java ARchive — arquivo empacotado que reúne o artefato e seus recursos); o selo fica na última linha da cópia empacotada e o manifesto fica fora de llm-maven-flags-inference/; o registro do último ciclo é um arquivo único em pasta fixa de trabalho do agente, sobrescrito a cada ciclo; o archetype não usa banco de dados. [Fontes: spec 037; specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md; README.md]
- Testes: 48 suítes Groovy (conjuntos de testes) mais 2 helpers em src/test/archetype-post-generate/, executadas pelo runner (executor de testes) src/test/groovy/run-archetype-post-generate-tests.groovy na fase test; 24 fixtures de integração em src/test/resources/projects/; testes de contrato (verificações automatizadas que fixam caminho, contagem ou comportamento) em src/test; CI em três passos: mvn -B clean install "-Darchetype.test.skip=true", mvn -B clean integration-test e mvn -B test "-Deda.verify.installed.jar=true" (contrato do JAR instalado, opcional por propriedade). A spec 037 exige testes e verificações para selos, manifesto, verificador, switch (chave de liga e desliga) e integração das três etapas. [Fontes: .github/workflows/ci.yml; pom.xml; specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md; spec 037]
- Plataforma-alvo: Windows, Linux e macOS; CI em windows-latest com JDK 21 Zulu; o mecanismo deve funcionar em qualquer harness, sem depender de log de ferramenta do harness. [Fontes: .github/workflows/ci.yml; specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md; spec 037]
- Tipo de projeto: Maven Archetype (packaging=maven-archetype) que gera módulos de API (Application Programming Interface — interface de programação que permite a outros sistemas usar o módulo) Spring Boot. O procedimento empacotado fica em src/main/resources/llm-maven-flags-inference/, com 54 arquivos (48 Markdown — formato de texto simples com marcações leves — e 6 JSON — JavaScript Object Notation, formato de texto para dados estruturados) em 13 subpastas com distribuição 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5; o mapa (documento que lista os arquivos do procedimento e fixa a ordem de execução) tem 43 documentos (41 prompts executáveis e 2 de enquadramento), e os 6 JSON de 12-templates-de-contrato são modelos de contrato (objeto JSON que descreve os dados entregues pelo módulo), não prompts. [Fontes: spec 037; README.md; estrutura de pastas de src/main/resources/llm-maven-flags-inference/]
- Metas de performance: [NEEDS CLARIFICATION]: a spec 037 e os documentos consultados não fixam meta de latência, taxa de transferência ou tempo máximo para percorrer os 54 arquivos, gerar o relatório ou executar o verificador. [Fontes: spec 037; specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md]
- Restrições: o texto-fonte dos prompts não pode mudar; o mapa de 54 arquivos (48 Markdown, 6 JSON), a ordem global de 43 documentos e o conteúdo dos 6 JSON devem ser preservados; os testes atuais e novos devem passar; não pode existir flag (opção que liga ou desliga uma capacidade) nova no catálogo Maven; o pós-processamento deve reaproveitar show_archetype_post_generate_log; não há histórico de ciclos (apenas o registro do último ciclo); o switch relatorio_etapas tem padrão desligado no prompt inicial e a instrução do switch não altera os arquivos-fonte; target/ e graphify-out/ não são editados; a constitution exige capacidade opcional controlada por flag, convenção fixa de nomes para artefatos de extensão, código gerado organizado por funcionalidade, binding duplo de configuração (duas formas de ligar a configuração externa: imutável e mutável), credenciais nunca no repositório e validação de reinstalação limpa antes de culpar o código. [Fontes: spec 037; .specify/memory/constitution.md]
- Escala/escopo: 54 arquivos no procedimento, 43 documentos obrigatórios, 6 JSON condicionais, 5 referências normativas sob demanda; um registro único por ciclo; 5 fases na spec 037; nenhuma interface web, banco de dados ou serviço externo; a auditoria roda por ciclo de geração e sob demanda. [Fontes: spec 037]
- Arquitetura e convenções: Maven Archetype com camada de composição Groovy no build-time (momento da montagem do artefato) (ArchetypePostGenerateComposer.groovy), metadata XML (Extensible Markup Language — formato de texto com marcações para dados estruturados) + Velocity (motor de templates — modelos de arquivo com espaços a substituir — que substitui `$` e `#` por valores na geração) e pós-processamento; 29 flags e 13 filesets (conjuntos de arquivos que o archetype copia para o projeto gerado); fragmentos archetype_post_generate_{body,variables,generators,snippets}; procedimento empacotado lido pelo agente; testes de contrato em Groovy e verificação anti-drift (teste que impede números e textos publicados de ficarem desatualizados) do README (documento de apresentação do projeto); o repositório não tem ADRs (registros de decisão de arquitetura) nem pasta docs; target/ e graphify-out/ são saídas geradas e ficam fora do trajeto; o procedimento tem 13 subpastas numeradas com distribuição 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5; mantenedor único. [Fontes: README.md; pom.xml; specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md; specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/research.md; .specify/memory/constitution.md; spec 037]
- Paradigma: HÍBRIDO (mistura de scripts Groovy procedurais e templates Java orientados a objetos). [Fontes: specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md; specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/research.md]
- Fontes: .specify/memory/constitution.md; specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md; specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/research.md; specs/037-auditoria-das-03-fases-de-processamento/spec.md; README.md; .github/workflows/ci.yml; pom.xml; estrutura de pastas de src/main/resources/llm-maven-flags-inference/, src/main/resources/META-INF/, src/test/archetype-post-generate/, src/test/resources/projects/ e src/test/groovy/run-archetype-post-generate-tests.groovy.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
- [NEEDS CLARIFICATION]: metas de performance da auditoria — a spec 037 e os documentos consultados não fixam latência, taxa de transferência ou tempo máximo para percorrer os 54 arquivos, gerar o relatório ou executar o verificador.

5. Faseamento
FASEAMENTO: DETECTADO (5 fases, via título)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Auditoria mínima ponta a ponta | US1 | P1 | — | Não informado |
| Fase 2 | Política de cobertura e prompts não aplicáveis | US2 | P2 | — | Não informado |
| Fase 3 | Falha de selo obrigatório e robustez do verificador | US3 | P3 | — | Não informado |
| Fase 4 | Relatório das três etapas | US4 | P4 | — | Não informado |
| Fase 5 | Fluxo em qualquer harness e preservação do legado | US5 | P5 | — | Não informado |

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
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Contexto da feature e Contexto técnico |
| Harness | Ambiente onde o agente de código executa; por exemplo OpenCode ou Spec Kit. | Contexto da feature e Contexto técnico |
| Agente de código | Programa que lê o procedimento e executa a geração. | Contexto da feature e Contexto técnico |
| Pré-processamento | Conjunto de etapas de leitura e preparação antes da geração. | Contexto da feature |
| Selo | Código curto único que comprova que o prompt foi aberto até o fim. | Contexto da feature e Contexto técnico |
| Prompt | Arquivo de instrução que o agente lê e executa em uma etapa. | Contexto da feature e Contexto técnico |
| Manifesto | Lista de referência com caminho, selo, ordem e política de cada prompt. | Contexto da feature e Contexto técnico |
| Política | Regra que define quando um prompt é obrigatório, condicional ou sob demanda. | Contexto da feature |
| Registro do último ciclo | Arquivo único que guarda os selos e etapas do ciclo mais recente e é sobrescrito no ciclo seguinte. | Contexto da feature e Contexto técnico |
| Verificador determinístico | Script que compara o registro com o manifesto e gera sempre a mesma resposta para a mesma entrada. | Contexto da feature |
| Script | Programa curto que executa uma tarefa. | Contexto da feature |
| Processamento | Etapa em que o Maven gera o módulo. | Contexto da feature |
| Maven | Ferramenta que compila, testa e empacota projetos escritos em Java. | Contexto da feature e Contexto técnico |
| Java | Linguagem de programação. | Contexto da feature |
| Pós-processamento | Etapa que ajusta pastas e arquivos depois da geração. | Contexto da feature |
| Groovy | Linguagem de programação usada nos scripts do pós-processamento. | Contexto da feature e Contexto técnico |
| Spec | Especificação da feature; descrição do que deve ser entregue. | Contexto da feature |
| Feature | Funcionalidade entregue em uma rodada de trabalho. | Contexto da feature |
| Build | Processo de compilar, testar e empacotar o artefato. | Contexto técnico |
| JDK | Java Development Kit; kit para desenvolver e executar programas Java. | Contexto técnico |
| CI | Continuous Integration; integração contínua, execução automática de build e testes. | Contexto técnico |
| JUnit | Biblioteca de testes automatizados para Java. | Contexto técnico |
| Fixture de integração | Cenário de geração usado nos testes de integração. | Contexto técnico |
| Maven Archetype Plugin | Plugin que executa a geração, o empacotamento e os testes de integração do archetype. | Contexto técnico |
| Spring Boot | Framework que simplifica a criação de aplicações Java. | Contexto técnico |
| Procedimento empacotado | Conjunto de instruções lido pelo agente de código para executar a geração. | Contexto técnico |
| JAR | Java ARchive; arquivo empacotado que reúne o artefato e seus recursos. | Contexto técnico |
| Suíte | Conjunto de testes. | Contexto técnico |
| Runner | Executor de testes. | Contexto técnico |
| Teste de contrato | Verificação automatizada que fixa caminho, contagem ou comportamento. | Contexto técnico |
| Switch | Chave de liga e desliga. | Contexto técnico |
| API | Application Programming Interface; interface de programação que permite a outros sistemas usar o módulo. | Contexto técnico |
| Markdown | Formato de texto simples com marcações leves. | Contexto técnico |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Contexto técnico |
| Mapa | Documento que lista os arquivos do procedimento e fixa a ordem de execução. | Contexto técnico |
| Contrato | Objeto JSON que descreve os dados entregues pelo módulo. | Contexto técnico |
| Flag | Opção que liga ou desliga uma capacidade. | Contexto técnico |
| Binding duplo | Duas formas de ligar a configuração externa: imutável e mutável. | Contexto técnico |
| Constitution | Conjunto de princípios do projeto. | Contexto técnico |
| Build-time | Momento da montagem do artefato. | Contexto técnico |
| XML | Extensible Markup Language; formato de texto com marcações para dados estruturados. | Contexto técnico |
| Velocity | Motor de templates que substitui `$` e `#` por valores na geração. | Contexto técnico |
| Template | Modelo de arquivo com espaços a substituir. | Contexto técnico |
| Fileset | Conjunto de arquivos que o archetype copia para o projeto gerado. | Contexto técnico |
| Verificação anti-drift | Teste que impede números e textos publicados de ficarem desatualizados. | Contexto técnico |
| README | Documento de apresentação do projeto. | Contexto técnico |
| ADR | Registro de decisão de arquitetura. | Contexto técnico |
| Paradigma híbrido | Mistura de scripts Groovy procedurais e templates Java orientados a objetos. | Contexto técnico |
