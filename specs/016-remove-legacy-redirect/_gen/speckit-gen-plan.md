/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: Remover o Redirect Legado do Procedimento Empacotado
Spec: specs/016-remove-legacy-redirect/spec.md
Objetivo: eliminar o redirect legado do procedimento empacotado e deixar llm-maven-flags-inference como a única raiz, preservando os 19 arquivos e o índice.
Contexto: o redirect legado (arquivo-ponte mantido no caminho antigo só para apontar para o destino novo) é um stub (arquivo mínimo que não tem regra própria e só aponta para outro arquivo). Ele mantém viva a raiz legada (caminho antigo utils/ que deixou de ser a raiz do procedimento).
O procedimento empacotado (conjunto de 19 arquivos de instrução que o agente, programa que lê instruções e executa tarefas, lê de dentro do JAR, que é o arquivo compactado que reúne o archetype, molde de projeto que gera outros projetos a partir de um modelo, e os recursos que viajam com ele) tem 19 arquivos e um índice (documento que lista os 19 arquivos, sua ordem de leitura e o papel de cada um).
As quatro suítes de verificação (script, arquivo de comandos executados automaticamente, de checagem que falha o build, processo de compilação e empacotamento, quando uma regra é violada) ainda exigem o stub em asserções (verificações que o script faz e que devem ser verdadeiras).
A prova de ausência cobre a árvore-fonte (conjunto de arquivos do projeto em src/, antes de qualquer build), target/classes (pasta de saída do build, onde os recursos copiados ficam prontos para o JAR) e o JAR instalado (arquivo final publicado no repositório local, que é a pasta do Maven, ferramenta que compila o projeto e executa os testes, e guarda os artefatos no computador).

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 (constituição do projeto, documento com princípios obrigatórios), JDK (Java Development Kit: conjunto de ferramentas para compilar e executar Java) 21 no CI (Continuous Integration, ou Integração Contínua: rotina automática que compila e testa cada mudança) e ausência de maven.compiler.release fixado no pom.xml (arquivo de configuração do Maven); Maven 3.9.x; Groovy (linguagem de script que roda dentro do Maven) 4.0.28; recursos Markdown (formato de texto simples com marcações leves, usado nos documentos do procedimento) e JSON (JavaScript Object Notation: formato de texto simples para dados estruturados). (fontes: .specify/memory/constitution.md; README.md; pom.xml; .github/workflows/ci.yml; specs/015-remove-contract-template-prepositions/plan.md)
- Dependências principais: Maven Archetype Plugin (peça que adiciona uma função ao Maven) 3.4.1; archetype-packaging 3.4.1; xml-maven-plugin 1.2.1; groovy-maven-plugin 2.1.1; groovy 4.0.28; groovy-json 4.0.28; JUnit (biblioteca de testes) 4.13.2; Velocity (motor de templates que preenche placeholders) 2.4.1 em escopo de teste (dependência usada apenas nos testes). Nenhuma dependência nova é necessária. (fonte: pom.xml)
- Armazenamento: sistema de arquivos e JAR; sem banco de dados. O procedimento tem 19 arquivos em 4 subpastas, sendo 13 Markdown e 6 JSON. (fontes: README.md; specs/016-remove-legacy-redirect/spec.md)
- Testes: 46 suítes Groovy em src/test/archetype-post-generate, executadas pelo runner (executor que roda as suítes de verificação) src/test/groovy/run-archetype-post-generate-tests.groovy na fase test (etapa de testes do build); mvn -B clean test é o critério de aceite; a verificação do JAR instalado é opt-in (modo que só é ativado quando alguém pede explicitamente, como -Deda.verify.installed.jar=true). (fontes: pom.xml; README.md; runner; specs/016-remove-legacy-redirect/spec.md)
- Plataforma-alvo: JAR consumido por agentes e operadores; Windows e POSIX (padrão de sistemas operacionais parecidos com Unix, como Linux e macOS); CI em windows-latest com JDK 21. (fontes: specs/015-remove-contract-template-prepositions/plan.md; .github/workflows/ci.yml; README.md)
- Tipo de projeto: Maven archetype / promptware (documentação que instrui um agente a executar um procedimento). (fontes: pom.xml; README.md; specs/015-remove-contract-template-prepositions/plan.md)
- Metas de performance: a feature não define meta própria; o plano 015 registra a guarda de regressão da feature 007, com aumento máximo de 10% sobre a linha de base local de mvn -B test, sem virar critério de aceite. (fonte: specs/015-remove-contract-template-prepositions/plan.md)
- Restrições: manter 19 arquivos (13 Markdown e 6 JSON), 4 subpastas, 2 arquivos em 01-inicializacao e 5 em 02-procedimento-do-agente, e o índice com 19 linhas; remover apenas o redirect legado e as pastas vazias; não criar redirect substituto; não exigir o stub nas quatro suítes; preservar as asserções anti-drift (guarda automática que impede o retorno de nomes ou caminhos antigos), inclusive as duas que citam 01-entrada-inicializacao e prompt-00 em ProcedureEntryRenameContractTest; não alterar README.md, pom.xml, código de produção ou os 19 arquivos; não reescrever specs; não editar target/ e graphify-out/ à mão; manter a verificação do JAR em opt-in. (fonte: specs/016-remove-legacy-redirect/spec.md)
- Escala/escopo: 3 fases; 4 suítes alteradas; 1 arquivo e 2 pastas removidos; 0 arquivos novos; 0 dependências novas; 19 arquivos e 4 subpastas preservados; 46 suítes no total. (fontes: specs/016-remove-legacy-redirect/spec.md; runner)
- Arquitetura e convenções: módulo Maven único; recursos em src/main/resources; catálogo XML (Extensible Markup Language: formato de texto com etiquetas para organizar dados) fragmentado em 35 propriedades (flags do archetype) e 18 filesets (conjuntos de arquivos que o archetype copia para o projeto gerado), ou seja, a lista de flags; templates em archetype-resources; procedimento em llm-maven-flags-inference; suítes Groovy phase-aware (que aceitam o estado antes e depois de cada renomeação); runner como fonte da verdade (lista oficial que o build segue) da lista de suítes; código gerado organizado por funcionalidade. (fontes: README.md; specs/015-remove-contract-template-prepositions/plan.md; specs/016-remove-legacy-redirect/spec.md)
- Paradigma: HÍBRIDO, com templates Java em OOP (Object-Oriented Programming, ou Programação Orientada a Objetos: estilo que organiza o código em classes e objetos), scripts Groovy procedurais (conjunto de passos em ordem, sem classes) e recursos declarativos XML/Markdown/JSON. O projeto não é OOP puro. (fontes: README.md; pom.xml; specs/015-remove-contract-template-prepositions/plan.md)
- Fontes: .specify/memory/constitution.md; specs/016-remove-legacy-redirect/spec.md; specs/015-remove-contract-template-prepositions/plan.md; specs/015-remove-contract-template-prepositions/research.md; README.md; pom.xml; .github/workflows/ci.yml; src/test/groovy/run-archetype-post-generate-tests.groovy; src/test/archetype-post-generate/PathRenameContractTest.groovy; src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy; src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy; src/test/archetype-post-generate/ContractTemplateRenameContractTest.groovy; src/main/resources/llm-maven-flags-inference/01-inicializacao/00-entry-point.md; src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
- [NEEDS CLARIFICATION]: FR-011 não define se a checagem opt-in do JAR instalado deve ser duplicada nas quatro suítes ou concentrada em uma única suíte; o research.md deve registrar a decisão e a justificativa.

5. Faseamento
FASEAMENTO: DETECTADO (3 fases, via título)

Cada User Story (história de usuário: descrição curta de uma necessidade) é uma fase. P1 é a prioridade mais crítica; P3 é a menos crítica.

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Remover o redirect e provar a ausência na árvore | US1 | P1 | — | Atualizar as quatro suítes para ausência da raiz legada; mvn -B clean test |
| Fase 2 | Purga total das referências ao redirect nas suítes | US2 | P2 | Fase 1 | Purga textual nas quatro suítes; manter asserções anti-drift; mvn -B clean test |
| Fase 3 | Ausência no JAR instalado e verificação final | US3 | P3 | Fase 1, Fase 2 | Verificação opt-in do JAR; mvn -B clean test, mvn -B clean install e mvn -B test -Deda.verify.installed.jar=true |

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
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo. | 1; 2 |
| JAR | Arquivo compactado que reúne o archetype e os recursos que viajam com ele. | 1; 2; 4; 5 |
| Procedimento empacotado | Conjunto de 19 arquivos de instrução que o agente lê de dentro do JAR. | 1; 2 |
| Agente | Programa que lê instruções e executa tarefas. | 1; 2 |
| Redirect legado | Arquivo-ponte mantido no caminho antigo só para apontar para o destino novo. | 1; 2; 5 |
| Stub | Arquivo mínimo que não tem regra própria e só aponta para outro arquivo. | 1; 2 |
| Raiz legada | Caminho antigo utils/ que deixou de ser a raiz do procedimento. | 1; 2 |
| Árvore-fonte | Conjunto de arquivos do projeto em src/, antes de qualquer build. | 1; 2 |
| Build | Processo de compilação e empacotamento. | 1; 2 |
| target/classes | Pasta de saída do build, onde os recursos copiados ficam prontos para o JAR. | 1; 2 |
| Suíte de verificação | Script de checagem automática que falha o build quando uma regra é violada. | 1; 2; 4; 5 |
| Script | Arquivo de comandos executados automaticamente. | 1; 2 |
| Asserção | Verificação que o script faz e que deve ser verdadeira. | 1; 2; 5 |
| Anti-drift | Guarda automática que impede o retorno de nomes ou caminhos antigos. | 2; 5 |
| Opt-in | Modo que só é ativado quando alguém pede explicitamente, como -Deda.verify.installed.jar=true. | 2; 4; 5 |
| Índice | Documento que lista os 19 arquivos, sua ordem de leitura e o papel de cada um. | 1; 2 |
| Markdown | Formato de texto simples com marcações leves, usado nos documentos do procedimento. | 2 |
| JSON | JavaScript Object Notation: formato de texto simples para dados estruturados. | 2 |
| Maven | Ferramenta que compila o projeto e executa os testes. | 1; 2; 5 |
| JDK | Java Development Kit: conjunto de ferramentas para compilar e executar Java. | 2 |
| CI | Continuous Integration (Integração Contínua): rotina automática que compila e testa cada mudança. | 2 |
| Groovy | Linguagem de script que roda dentro do Maven. | 2 |
| OOP | Object-Oriented Programming (Programação Orientada a Objetos): estilo que organiza o código em classes e objetos. | 2 |
| XML | Extensible Markup Language: formato de texto com etiquetas para organizar dados. | 2 |
| Plugin | Peça que adiciona uma função ao Maven. | 2 |
| Velocity | Motor de templates que preenche placeholders. | 2 |
| JUnit | Biblioteca de testes. | 2 |
| Runner | Executor que roda as suítes de verificação. | 2 |
| POSIX | Padrão de sistemas operacionais parecidos com Unix, como Linux e macOS. | 2 |
| Promptware | Documentação que instrui um agente a executar um procedimento. | 2 |
| Phase-aware | Que aceita o estado antes e depois de cada renomeação. | 2 |
| Fileset | Conjunto de arquivos que o archetype copia para o projeto gerado. | 2 |
| pom.xml | Arquivo de configuração do Maven. | 2 |
| Constituição do projeto | Documento com princípios obrigatórios. | 2 |
| Repositório local | Pasta do Maven que guarda os artefatos no computador. | 1 |
| User Story | História de usuário: descrição curta de uma necessidade. | 5 |
| P1/P2/P3 | Nível de importância; P1 é o mais crítico e P3 o menos crítico. | 5 |

6. Metadiretrizes para o Plan (não são requisitos do produto)
- Leia o spec.md e a constitution.
- Gere plan.md, research.md, data-model.md, contracts/ e quickstart.md.
- Preencha o Technical Context (contexto técnico) com o contexto detectado.
- Resolva as lacunas no research.md.
- Faça o Constitution Check (checagem de conformidade com a constituição) e justifique violações no Complexity Tracking (registro de complexidade que precisa de justificativa).
- Defina Project Structure (estrutura do projeto) e Structure Decision (decisão de estrutura) com base no repositório existente.
- Reutilize arquitetura, dependências e convenções de teste existentes.
- Não reespecifique requisitos nem invente escopo.
- Organize o plano conforme o faseamento da seção 5.
- Inclua a tabela de faseamento da seção 5 no plan.md, na seção "Faseamento".
- Mantenha as colunas Depende de e Testes na tabela do plan.md.
- Considere os princípios e restrições da seção 3 no Technical Context, no Constitution Check e no Complexity Tracking.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA, regenere o plan.md por completo e refaça research.md, data-model.md, contracts/ e quickstart.md.
- Em CRIAÇÃO, crie o plan.md do zero.
