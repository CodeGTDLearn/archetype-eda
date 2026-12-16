/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature (funcionalidade entregue em uma rodada de trabalho): Nomes Curtos para as Quatro Referências Normativas do Procedimento Empacotado
Spec (especificação da feature; por exemplo, este documento): specs/030-simplificar-filenames-em-llm-maven-flags/spec.md
Objetivo: Encurtar os nomes das quatro referências normativas da quinta subpasta do procedimento empacotado e atualizar todas as referências do trajeto, sem mudar o conteúdo normativo, as contagens nem o comportamento de geração.

Termos usados neste texto:
- Archetype (molde que gera projetos de aplicação a partir de um modelo): o projeto que este repositório mantém.
- JAR (Java ARchive — arquivo empacotado que reúne o archetype e o procedimento): o arquivo que leva o procedimento para a máquina que gera o projeto.
- Procedimento empacotado (conjunto de instruções que o agente de código lê do JAR): os 30 arquivos em `llm-maven-flags-inference/`.
- Agente de código (programa que lê o procedimento e executa a geração): o programa que consome o procedimento.
- Referência normativa (documento que fixa uma regra do procedimento): uma das quatro referências A1 a A4.
- Subpasta (pasta dentro da pasta principal do procedimento): por exemplo, `05-referencias-normativas-do-procedimento/`.
- Inventário (lista completa e ordenada dos arquivos do procedimento): por exemplo, as 30 linhas do mapa.
- Trajeto (conjunto de arquivos que citam os nomes do procedimento): o mapa, as 18 mensagens de parada, os 20 arquivos com referências cruzadas, as 3 suítes de contrato e as 9 specs históricas.
- Conteúdo normativo (regras, termos, códigos, mensagens e políticas que um documento fixa): por exemplo, os 20 termos de A1.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java (linguagem de programação usada nos módulos gerados) 17 no build (processo de compilar, testar e empacotar); JDK (Java Development Kit — conjunto de ferramentas para compilar e executar Java) 21 no CI (integração contínua — execução automática dos testes a cada mudança); Maven (ferramenta que compila, testa e empacota o projeto) 3.9.16; Groovy (linguagem de script que roda na plataforma Java) 4.0.28 nos scripts; JUnit (biblioteca de testes para Java) 4.13.2 nos testes. Fontes: `pom.xml`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`, `specs/029-monolith-modular-domain-modulation-refactoring/plan.md`.
- Dependências principais: `velocity-engine-core` 2.4.1 (Velocity — motor de templates que gera texto a partir de um modelo); `groovy-json` 4.0.28; `archetype-packaging` 3.4.1; `groovy-maven-plugin` 2.1.1 e `xml-maven-plugin` 1.2.1 (plugins — extensões que adicionam funções ao Maven); `spring-boot-starter-parent` 4.0.0 nos módulos gerados (Spring Boot — estrutura que monta aplicações Java). Os 6 JSON (JavaScript Object Notation — formato de texto para dados estruturados) são templates de contrato (JSON que descreve a entidade e os campos). Fontes: `pom.xml`, `specs/029-monolith-modular-domain-modulation-refactoring/plan.md`.
- Armazenamento: sistema de arquivos; o archetype não usa banco. Fontes: `pom.xml`, `specs/029-monolith-modular-domain-modulation-refactoring/plan.md`.
- Testes: suítes (conjuntos de testes) Groovy na fase `test` via runner (programa que executa as suítes) `run-archetype-post-generate-tests.groovy`; fixtures de integração (cenários que geram um projeto de ponta a ponta) na fase `integration-test`; JUnit 4.13.2; não há lint (análise automática de estilo e erros simples). As três suítes de contrato (testes que fixam caminhos exatos; por exemplo, uma linha que exige o caminho de A1) são `BuildArtifactsTest`, `PathRenameContractTest` e `HardStopContractTest`. O baseline (estado atual dos testes antes da mudança) é `mvn clean test` verde. Fontes: `pom.xml`, `.github/workflows/ci.yml`, `README.md`, `spec.md`.
- Plataforma-alvo: Windows, Linux e macOS; CI em `windows-latest` com JDK 21. Fonte: `.github/workflows/ci.yml`.
- Tipo de projeto: Maven Archetype (`packaging=maven-archetype`) que gera módulos (partes do projeto que podem ser geradas separadamente) de API (interface de programação de aplicações — forma padronizada de um programa oferecer funções a outro) Spring Boot. Fontes: `pom.xml`, `README.md`.
- Metas de performance: sem meta específica de tempo de resposta ou capacidade de carga; a mudança é nominal e não altera a geração. Fontes: `spec.md`, `specs/029-monolith-modular-domain-modulation-refactoring/plan.md`.
- Restrições: preservar `moduleType`, o catálogo (lista de propriedades e arquivos que o archetype conhece) e os templates (modelos de texto usados na geração); não adicionar dependências (bibliotecas ou recursos externos que o projeto usa); manter o runner Groovy e as fixtures; o procedimento empacotado é a fonte da verdade; sem JWT (JSON Web Token — credencial digital que foi removida do projeto). Fontes: `spec.md`, `.specify/memory/constitution.md`, `specs/029-monolith-modular-domain-modulation-refactoring/plan.md`.
- Escala/escopo: quatro arquivos renomeados, 5 linhas do mapa, 18 linhas de dicionário da A2, 24 linhas de referências cruzadas em 20 arquivos, 12 linhas em 3 suítes de contrato e 28 linhas em 9 arquivos de specs; o procedimento mantém 30 arquivos, 24 Markdown (formato de texto simples com marcações leves), 6 JSON e a distribuição 2/8/10/6/4. Fonte: `spec.md`.
- Arquitetura e convenções: manter a estrutura existente; a mudança fica nos recursos de `src/main/resources/llm-maven-flags-inference/`, nas suítes Groovy de `src/test/archetype-post-generate/` e em `specs/`; nenhuma pasta de código nova. O mapa é a única fonte do inventário e da ordem. Fontes: `specs/029-monolith-modular-domain-modulation-refactoring/plan.md`, `spec.md`, `README.md`.
- Paradigma: HÍBRIDO (mistura de estilos); o projeto combina scripts Groovy procedurais (estilo em que o código é uma sequência de passos) no build e código Java OOP (programação orientada a objetos — estilo em que o código é organizado em classes e objetos) gerado. Fontes: `.specify/memory/constitution.md`, `pom.xml`.
- Fontes: `specs/030-simplificar-filenames-em-llm-maven-flags/spec.md`; `.specify/feature.json`; `.specify/memory/constitution.md`; `specs/029-monolith-modular-domain-modulation-refactoring/plan.md`; `specs/029-monolith-modular-domain-modulation-refactoring/research.md`; `pom.xml`; `README.md`; `.github/workflows/ci.yml`; `.specify/init-options.json`.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
Nenhuma lacuna detectada.

5. Faseamento
FASEAMENTO: DETECTADO (4 fases, via título)

Fase (etapa fechada da entrega, com resultado próprio): cada fase tem uma user story (história de usuário; por exemplo, US1) e uma prioridade (ordem de importância; P1 é a mais alta).

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Renomear os arquivos e atualizar mapa e testes | US1 | P1 | — | Atualizar as três suítes de contrato existentes |
| Fase 2 | Atualizar as mensagens de parada | US2 | P2 | Fase 1 | Sem testes novos |
| Fase 3 | Atualizar as referências cruzadas do procedimento | US3 | P3 | Fase 1, Fase 2 | Sem testes novos |
| Fase 4 | Atualizar as referências históricas em specs | US4 | P4 | Fase 1, Fase 2, Fase 3 | Sem testes novos |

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
| Archetype | Molde que gera projetos de aplicação a partir de um modelo. | Contexto da feature e contexto técnico |
| JAR | Arquivo empacotado que reúne o archetype e o procedimento. | Contexto da feature |
| Procedimento empacotado | Conjunto de instruções que o agente de código lê do JAR. | Contexto da feature e contexto técnico |
| Agente de código | Programa que lê o procedimento e executa a geração. | Contexto da feature |
| Referência normativa | Documento que fixa uma regra do procedimento. | Contexto da feature |
| Subpasta | Pasta dentro da pasta principal do procedimento. | Contexto da feature |
| Inventário | Lista completa e ordenada dos arquivos do procedimento. | Contexto da feature e contexto técnico |
| Trajeto | Conjunto de arquivos que citam os nomes do procedimento. | Contexto da feature |
| Conteúdo normativo | Regras, termos, códigos, mensagens e políticas que um documento fixa. | Contexto da feature |
| Feature | Funcionalidade entregue em uma rodada de trabalho. | Contexto da feature |
| Spec | Especificação da feature. | Contexto da feature |
| Java | Linguagem de programação usada nos módulos gerados. | Contexto técnico |
| Build | Processo de compilar, testar e empacotar. | Contexto técnico |
| JDK | Java Development Kit — conjunto de ferramentas para compilar e executar Java. | Contexto técnico |
| CI | Integração contínua — execução automática dos testes a cada mudança. | Contexto técnico |
| Maven | Ferramenta que compila, testa e empacota o projeto. | Contexto técnico |
| Groovy | Linguagem de script que roda na plataforma Java. | Contexto técnico |
| JUnit | Biblioteca de testes para Java. | Contexto técnico |
| Velocity | Motor de templates que gera texto a partir de um modelo. | Contexto técnico |
| Plugin | Extensão que adiciona funções ao Maven. | Contexto técnico |
| Spring Boot | Estrutura que monta aplicações Java. | Contexto técnico |
| API | Interface de programação de aplicações — forma padronizada de um programa oferecer funções a outro. | Contexto técnico |
| JSON | JavaScript Object Notation — formato de texto para dados estruturados. | Contexto técnico |
| Template | Modelo de texto usado como base para gerar outro texto. | Contexto técnico |
| Contrato | JSON que descreve a entidade e os campos. | Contexto técnico |
| Suíte | Conjunto de testes. | Contexto técnico |
| Runner | Programa que executa as suítes. | Contexto técnico |
| Fixture | Cenário de geração usado nos testes de integração. | Contexto técnico |
| Lint | Análise automática de estilo e erros simples. | Contexto técnico |
| Teste de contrato | Teste que fixa um caminho ou comportamento esperado. | Contexto técnico |
| Baseline | Estado atual dos testes antes da mudança. | Contexto técnico |
| Módulo | Parte do projeto que pode ser gerada separadamente. | Contexto técnico |
| Catálogo | Lista de propriedades e arquivos que o archetype conhece. | Contexto técnico |
| Dependência | Biblioteca ou recurso externo que o projeto usa. | Contexto técnico |
| JWT | JSON Web Token — credencial digital que foi removida do projeto. | Contexto técnico |
| Markdown | Formato de texto simples com marcações leves. | Contexto técnico |
| Arquitetura | Organização das partes do projeto. | Contexto técnico |
| Paradigma | Estilo principal de organização do código. | Contexto técnico |
| Híbrido | Mistura de estilos. | Contexto técnico |
| Procedural | Estilo em que o código é uma sequência de passos. | Contexto técnico |
| OOP | Programação orientada a objetos — estilo em que o código é organizado em classes e objetos. | Contexto técnico |
| Fase | Etapa fechada da entrega, com resultado próprio. | Faseamento |
| User story | História de usuário; por exemplo, US1. | Faseamento |
| Prioridade | Ordem de importância; P1 é a mais alta. | Faseamento |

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
