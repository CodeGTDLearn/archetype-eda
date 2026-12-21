/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: 036-reorganizar-subpastas-pre-processamento-responsabilidade-unica — Reorganização das Subpastas do Procedimento de Inferência por Responsabilidade Única
Spec: specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/spec.md
Objetivo: Reorganizar o procedimento empacotado (conjunto de instruções lidas pelo agente de código para executar a geração) `llm-maven-flags-inference` em subpastas (pastas dentro da pasta principal do procedimento) por categoria de responsabilidade única (cada arquivo ou pasta cuida de um só assunto), em ordem progressiva (sequência que acompanha o fluxo real de uso, do início ao fim) e numerada, preservando o comportamento de geração (produção do módulo a partir das flags — opções que ligam ou desligam capacidades do módulo gerado — e do contrato — objeto JSON que descreve os dados entregues pelo módulo) e o conteúdo dos 6 JSON (JavaScript Object Notation — formato de texto para dados estruturados) de templates de contrato.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 (linguagem de programação usada pelo build e pelos projetos gerados) no build e JDK 21 (Java Development Kit — kit para desenvolver e executar programas Java) no CI (Continuous Integration — integração contínua, execução automática de build e testes); Groovy 4.0.28 (linguagem de script que roda na máquina virtual Java) nos scripts; JUnit 4.13.2 (biblioteca de testes automatizados para Java) nos testes; Maven 3.9.x (ferramenta que compila, testa e empacota projetos Java). O arquivo de build `pom.xml` do archetype não fixa versão de compilação; o default do catálogo é `java_version=21` e as fixtures de integração usam 17.
- Dependências principais: Maven Archetype Plugin 3.4.1; archetype-packaging 3.4.1; velocity-engine-core 2.4.1 (escopo de teste); groovy-json 4.0.28 (escopo de teste); groovy-maven-plugin 2.1.1 (Groovy 4.0.28 e groovy-xml); xml-maven-plugin 1.2.1; Spring Boot 4.0.0 (framework que simplifica a criação de aplicações Java) nos módulos gerados. Nenhuma dependência nova prevista.
- Armazenamento: sistema de arquivos; o procedimento empacotado viaja dentro do JAR (Java ARchive — arquivo empacotado que reúne o artefato e seus recursos); o archetype (molde que gera um projeto de aplicação a partir de um comando) não usa banco de dados.
- Testes: 48 suítes Groovy (conjuntos de testes) mais 2 helpers em `src/test/archetype-post-generate/`, executadas pelo runner `src/test/groovy/run-archetype-post-generate-tests.groovy` na fase `test`; 24 fixtures de integração (cenários de geração usados nos testes de integração) em `src/test/resources/projects/`; testes de contrato (verificações automatizadas que fixam caminho, contagem ou comportamento) em `src/test`; CI em três passos: `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"` (contrato do JAR instalado, opcional por propriedade).
- Plataforma-alvo: Windows, Linux e macOS; CI em `windows-latest` com JDK 21 Zulu.
- Tipo de projeto: Maven Archetype (`packaging=maven-archetype`) que gera módulos de API (Application Programming Interface — interface de programação que permite a outros sistemas usar o módulo) Spring Boot. O procedimento fica em `src/main/resources/llm-maven-flags-inference/`, com 54 arquivos (48 Markdown — formato de texto simples com marcações leves — e 6 JSON) em cinco subpastas com 8, 16, 19, 6 e 5 arquivos.
- Metas de performance: sem meta própria; a mudança é organizacional e linear no número de arquivos afetados, sem dependência nova.
- Restrições: o mapa (documento que lista os arquivos do procedimento e fixa a ordem de execução) em `01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md` é inventário único e fonte única da ordem global, com 43 documentos de execução; os 6 JSON de `04-templates-de-contrato` devem manter o conteúdo intacto (nome, número ou posição da pasta podem mudar); a edição dos textos dos prompts se restringe a caminhos e referências; cada subpasta deve denotar uma categoria e cada arquivo uma responsabilidade única; a numeração de subpastas e arquivos é contínua a partir de 01, sem lacunas, com dois dígitos, e igual à ordem real do mapa; falha no meio da movimentação exige rollback (desfazer a operação e restaurar o estado anterior) completo, sem estado parcial; catálogo de flags (lista completa das opções e regras do procedimento), regras de inferência de negócio (dedução automática de valores a partir do texto da demanda), pós-processador (script que ajusta o projeto depois da geração), comportamento de geração e constitution (conjunto de princípios do projeto) permanecem inalterados; provar não regressão e validar o JAR instalado com a árvore nova e zero caminhos antigos em uso operacional.
- Escala/escopo: 54 arquivos atuais; a quantidade final de subpastas e os nomes das categorias são derivados na Fase 1 e registrados no mapa; 6 fases; o escopo inclui prompts, mapa, README (documento de apresentação do projeto), testes, verificações automatizadas e o JAR instalado.
- Arquitetura e convenções: três camadas — metadados XML (Extensible Markup Language — formato de texto com marcações para dados estruturados) montados por XSLT (Extensible Stylesheet Language Transformations — linguagem para transformar XML) e renderizados com Velocity (motor de templates que substitui `$` e `#` por valores na geração); pós-processador Groovy composto em tempo de build a partir de fragmentos (`body/`, `variables/`, `generators/`, `snippets/`) por `ArchetypePostGenerateComposer.groovy`; procedimento de inferência empacotado em Markdown e JSON, lido por LLM (modelo de linguagem; programa que interpreta texto e gera respostas). Convenção de nomes: numeral de dois dígitos, hífen e nome descritivo em minúsculas; o mapa é a fonte única do inventário e da ordem global; o projeto segue os princípios da constitution (modularidade por flag, convenção fixa de nomenclatura para artefatos de extensão, pacote por funcionalidade no código gerado, validação antes de culpar o código).
- Paradigma: HÍBRIDO (scripts Groovy procedurais e templates Java orientados a objetos).
- Fontes: `.specify/memory/constitution.md`; `specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/plan.md`; `specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/research.md`; `pom.xml`; `.github/workflows/ci.yml`; `README.md`; `src/main/resources/llm-maven-flags-inference/01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md`; `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/spec.md`.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
Nenhuma lacuna detectada.

5. Faseamento
FASEAMENTO: DETECTADO (6 fases, via título)

As fases (etapas fechadas da entrega, com resultado próprio) abaixo foram detectadas nos títulos das user stories (descrições curtas de necessidades do usuário) da spec, com prioridade (importância relativa) e dependências.

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Inventário e categorização das subpastas e arquivos | US1 | P1 | — | Não informado |
| Fase 2 | Nova estrutura de subpastas em ordem progressiva | US2 | P2 | Fase 1 | Não informado |
| Fase 3 | Redistribuição e renumeração dos arquivos | US3 | P3 | Fase 1, Fase 2 | Não informado |
| Fase 4 | Atualização de referências cruzadas e do mapa | US4 | P4 | Fase 1, Fase 2, Fase 3 | Não informado |
| Fase 5 | Atualização de README, testes e verificações automatizadas | US5 | P5 | Fase 4 | Atualizar testes de contrato e verificações automatizadas existentes |
| Fase 6 | Verificação final de integridade e não regressão | US6 | P6 | Fases 1 a 5 | Executar verificações automatizadas e comparar geração antes/depois |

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
| Procedimento empacotado | Conjunto de instruções lidas pelo agente de código para executar a geração. | Seção 1 e Seção 2 |
| Subpasta | Pasta dentro da pasta principal do procedimento. | Seção 2 |
| Responsabilidade única | Cada arquivo ou pasta cuida de um só assunto. | Seção 2 |
| Ordem progressiva | Sequência que acompanha o fluxo real de uso, do início ao fim. | Seção 2 e Seção 5 |
| Inferência | Dedução automática de valores a partir do texto da demanda. | Seção 2 |
| Flag | Opções que ligam ou desligam capacidades do módulo gerado. | Seção 1, Seção 2 e Seção 6 |
| Contrato | Objeto JSON que descreve os dados entregues pelo módulo. | Seção 1, Seção 2 e Seção 6 |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Seção 1, Seção 2 e Seção 6 |
| Markdown | Formato de texto simples com marcações leves. | Seção 2 |
| Mapa | Documento que lista os arquivos do procedimento e fixa a ordem de execução. | Seção 2 e Seção 6 |
| README | Documento de apresentação do projeto. | Seção 2 e Seção 6 |
| Teste de contrato | Verificação automatizada que fixa caminho, contagem ou comportamento. | Seção 2 e Seção 5 |
| Verificação automatizada | Verificação que fixa caminho, contagem ou comportamento. | Seção 2, Seção 5 e Seção 6 |
| JUnit | Biblioteca de testes automatizados para Java. | Seção 2 |
| JAR | Java ARchive; arquivo empacotado que reúne o artefato e seus recursos. | Seção 2 e Seção 6 |
| Maven | Ferramenta que compila, testa e empacota projetos Java. | Seção 1 e Seção 2 |
| Maven Archetype Plugin | Plugin que executa a geração, o empacotamento e os testes de integração do archetype. | Seção 2 |
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Seção 2 e Seção 6 |
| Velocity | Motor de templates que substitui `$` e `#` por valores na geração. | Seção 2 |
| XML | Extensible Markup Language; formato de texto com marcações para dados estruturados. | Seção 2 |
| XSLT | Extensible Stylesheet Language Transformations; linguagem para transformar XML. | Seção 2 |
| Groovy | Linguagem de script que roda na máquina virtual Java. | Seção 2 |
| Java | Linguagem de programação usada pelo build e pelos projetos gerados. | Seção 1 e Seção 2 |
| JDK | Java Development Kit; kit para desenvolver e executar programas Java. | Seção 2 |
| CI | Continuous Integration; integração contínua, execução automática de build e testes. | Seção 2 |
| Spring Boot | Framework que simplifica a criação de aplicações Java. | Seção 2 |
| API | Application Programming Interface; interface de programação que permite a outros sistemas usar o módulo. | Seção 2 |
| LLM | Modelo de linguagem; programa que interpreta texto e gera respostas. | Seção 2 |
| Constitution | Conjunto de princípios do projeto. | Seção 2 e Seção 6 |
| Pós-processador | Script que ajusta o projeto depois da geração. | Seção 2 |
| Catálogo de flags | Lista completa das opções e regras do procedimento. | Seção 2 |
| Geração | Produção do módulo a partir das flags e do contrato. | Seção 2 |
| Rollback | Ato de desfazer a operação e restaurar o estado anterior. | Seção 2 |
| Suíte de teste | Conjunto de testes executados juntos. | Seção 2 |
| Fixture de integração | Cenário de geração usado nos testes de integração. | Seção 2 |
| Paradigma híbrido | Mistura de scripts procedurais em Groovy e classes Java orientadas a objetos. | Seção 2 |
| Fase | Etapa fechada da entrega, com resultado próprio. | Seção 5 |
| User story | Descrição curta de uma necessidade do usuário. | Seção 5 e Seção 6 |
| Prioridade | Importância relativa de uma fase ou história. | Seção 5 e Seção 6 |
| Lacuna | Informação que falta e precisa ser esclarecida. | Seção 4 |
| plan.md | Documento do plano técnico da feature. | Status e Seção 6 |
| research.md | Documento de pesquisa e decisões técnicas da feature. | Seção 6 |
| data-model.md | Documento com o modelo de dados da feature. | Seção 6 |
| quickstart.md | Guia rápido de validação da feature. | Seção 6 |
| Constitution Check | Checagem das regras da constitution contra o plano. | Seção 6 |
| Complexity Tracking | Registro de complexidade adicionada e sua justificativa. | Seção 6 |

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
