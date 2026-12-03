/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: Recompor o Procedimento Empacotado em 29 Arquivos com Dono Único por Regra
Spec: specs/017-recompose-procedure-files/spec.md (documento de especificação da funcionalidade)
Objetivo: reorganizar o procedimento `llm-maven-flags-inference/` em 29 arquivos com um único dono por regra (regra que apenas um arquivo pode definir), preservando o comportamento e atualizando as 11 suítes e a documentação pública.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 (linguagem de programação dos módulos gerados), conforme a constitution (documento de princípios do projeto); JDK (Java Development Kit: conjunto de ferramentas para compilar e executar Java) 21 no CI (Continuous Integration, ou Integração Contínua: rotina automática que compila e testa cada mudança); Maven (ferramenta que compila, testa e empacota o projeto) 3.9.x, validado com 3.9.16; Groovy (linguagem de script que roda dentro do Maven) 4.0.28; recursos Markdown (formato de texto simples com marcações leves) e JSON (JavaScript Object Notation: formato de texto simples para dados estruturados). Fontes: `.specify/memory/constitution.md`, `pom.xml`, `README.md` e `.github/workflows/ci.yml`.
- Dependências principais: Maven Archetype Plugin 3.4.1 (plugin: extensão que adiciona funções ao Maven), `archetype-packaging` 3.4.1, `xml-maven-plugin` 1.2.1, `groovy-maven-plugin` 2.1.1, Groovy 4.0.28, `groovy-json` 4.0.28, JUnit 4.13.2 (biblioteca de testes) e Velocity 2.4.1 (motor que preenche templates (modelos de texto usados como base)) em escopo de teste (dependência usada apenas nos testes). Nenhuma dependência nova é necessária. Fonte: `pom.xml`.
- Armazenamento: sistema de arquivos e JAR (Java Archive: arquivo compactado que reúne o archetype e os recursos que viajam com ele); sem banco de dados. Hoje o procedimento tem 19 arquivos em quatro subpastas; o alvo é 29 arquivos em cinco subpastas, sendo 23 Markdown e 6 JSON. Fontes: `README.md` e `spec.md`.
- Testes: 48 suítes de verificação (scripts de checagem automática que falham o build (processo de compilar, testar e empacotar)) em `src/test/archetype-post-generate`, executadas pelo runner (programa que executa as suítes) `src/test/groovy/run-archetype-post-generate-tests.groovy` na fase `test` (etapa do ciclo de build); `mvn -B clean test` é o comando base; a verificação do JAR instalado é opt-in (modo ativado só quando alguém pede) por `-Deda.verify.installed.jar=true`. Fontes: `pom.xml`, `README.md`, diretório de suítes e `spec.md`.
- Plataforma-alvo: JAR consumido por agentes (programas que leem instruções e executam tarefas) e operadores (pessoas que entregam a spec e conferem o resultado); Windows e POSIX (família de sistemas operacionais parecidos com Unix, como Linux e macOS); CI em `windows-latest` com JDK 21. Fontes: `.github/workflows/ci.yml`, `README.md` e `specs/016-remove-legacy-redirect/plan.md`.
- Tipo de projeto: archetype Maven (molde de projeto que gera outros projetos a partir de um modelo) e promptware (documentação que instrui um agente a executar um procedimento). Fontes: `pom.xml`, `README.md` e `spec.md`.
- Metas de performance: a feature (funcionalidade em desenvolvimento) não define meta própria. O plano 015 registra uma guarda de regressão (checagem que impede piora de desempenho) de no máximo 10% sobre a linha de base (medida de referência para comparação) local de `mvn -B test`; essa guarda não vira critério de aceite desta feature. Fonte: `specs/016-remove-legacy-redirect/plan.md`.
- Restrições: manter exatamente 29 arquivos (23 Markdown e 6 JSON) em cinco subpastas com distribuição 2 / 7 / 10 / 6 / 4; 17 prompts executáveis (textos que o agente executa em ordem), 2 documentos de enquadramento (documentos que explicam papel e ordem, sem executar etapas), 4 referências normativas (documentos que definem regras, mas não são etapas executáveis) e 6 JSON intactos; remover os 13 Markdown antigos sem redirects (arquivos-ponte que só apontam para outro arquivo) nem cópias; atualizar as 11 suítes; atualizar `README.md` e `_gen/speckit-gen-constitution.md:211`; preservar 18 códigos, 18 mensagens, 20 termos, catálogo (lista de propriedades e arquivos que o archetype conhece), templates e pós-processador (script que ajusta o projeto depois da geração); não alterar o comportamento das regras; não reescrever specs históricas; não editar `target/` nem `graphify-out/` à mão. Fonte: `spec.md`.
- Escala/escopo: 5 fases; 23 Markdown novos (4 na Fase 1 e 19 na Fase 2); 13 Markdown removidos; 11 suítes atualizadas; 2 documentos públicos atualizados; 0 dependências novas; 29 arquivos no resultado final. Fontes: `spec.md` e `pom.xml`.
- Arquitetura e convenções: um único módulo Maven (unidade de build do Maven); os recursos do procedimento ficam em `src/main/resources/llm-maven-flags-inference/`; as suítes ficam em `src/test/archetype-post-generate/` e são registradas no runner; o procedimento é lido de dentro do JAR por um agente; a constitution fixa seis princípios, incluindo modularidade por flag e validar antes de culpar o código. Fontes: `pom.xml`, árvore de `src/`, `.specify/memory/constitution.md` e `README.md`.
- Paradigma (forma de organizar o código): HÍBRIDO. O projeto combina scripts Groovy (procedurais), templates Java (orientados a objetos) e templates de texto do archetype.
- Fontes: `.specify/memory/constitution.md`; `specs/017-recompose-procedure-files/spec.md`; `specs/016-remove-legacy-redirect/plan.md`; `README.md`; `pom.xml`; `.github/workflows/ci.yml`; `src/test/groovy/run-archetype-post-generate-tests.groovy`; diretório `src/test/archetype-post-generate/`; árvore de `src/`.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
- [NEEDS CLARIFICATION]: meta de desempenho da feature — a spec não define alvo; a guarda de 10% do plano 015 não é critério deste ciclo.
- [NEEDS CLARIFICATION]: tempo de execução das 11 suítes — não há linha de base medida para comparar antes e depois.

5. Faseamento
FASEAMENTO: DETECTADO (5 fases, via título)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Separar as referências normativas | US1 | P1 | — | Não informado |
| Fase 2 | Criar a cadeia executável | US2 | P2 | Fase 1 | Não informado |
| Fase 3 | Eliminar os antigos proprietários | US3 | P3 | Fase 1, Fase 2 | Não informado |
| Fase 4 | Atualizar as guardas automatizadas | US4 | P4 | Fase 3 | Atualizar as 11 suítes existentes |
| Fase 5 | Atualizar a documentação pública | US5 | P5 | Fase 3 | Não informado |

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
- Cubra, por fase, o data model (modelo de dados), os contracts (contratos) e o quickstart (roteiro rápido) quando aplicável.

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
| Maven | Ferramenta que compila, testa e empacota o projeto. | Seção 2 |
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo. | Seções 1, 2 e 5 |
| JAR | Arquivo compactado que reúne o archetype e os recursos que viajam com ele. | Seções 1 e 2 |
| Markdown | Formato de texto simples com marcações leves. | Seções 1, 2 e 5 |
| JSON | Formato de texto simples para dados estruturados. | Seções 1, 2 e 5 |
| JDK | Conjunto de ferramentas para compilar e executar Java. | Seção 2 |
| CI | Rotina automática que compila e testa cada mudança. | Seção 2 |
| Groovy | Linguagem de script que roda dentro do Maven. | Seção 2 |
| Plugin | Extensão que adiciona funções ao Maven. | Seção 2 |
| Suíte de verificação | Script de checagem automática que falha o build. | Seções 2, 4 e 5 |
| Build | Processo de compilar, testar e empacotar. | Seção 2 |
| Runner | Programa que executa as suítes. | Seção 2 |
| Opt-in | Modo ativado só quando alguém pede explicitamente. | Seção 2 |
| POSIX | Família de sistemas operacionais parecidos com Unix. | Seção 2 |
| Prompt executável | Texto que o agente executa em uma etapa da cadeia. | Seções 1, 2 e 5 |
| Documento de enquadramento | Documento que explica papel ou ordem, sem executar etapas. | Seções 1 e 2 |
| Referência normativa | Documento que define uma regra, mas não é uma etapa executável. | Seções 1 e 2 |
| Dono único | Regra que apenas um arquivo pode definir. | Seções 1, 4 e 5 |
| Catálogo | Lista de propriedades e arquivos que o archetype conhece. | Seção 2 |
| Pós-processador | Script que ajusta o projeto depois da geração. | Seção 2 |
| Redirect | Arquivo-ponte que só aponta para outro arquivo. | Seção 2 |
| Spec | Documento de especificação de uma funcionalidade. | Seções 1 e 4 |
| Constitution | Documento de princípios do projeto. | Seção 2 |
| Guarda de regressão | Checagem que impede piora de desempenho. | Seção 2 |
| Linha de base | Medida de referência para comparação. | Seção 2 |
| Fase do build | Etapa do ciclo de build do Maven. | Seção 2 |
| Escopo de teste | Dependência usada apenas nos testes. | Seção 2 |
| Módulo Maven | Unidade de build do Maven. | Seção 2 |
| Paradigma | Forma de organizar o código; aqui é híbrida. | Seção 2 |
| Promptware | Documentação que instrui um agente a executar um procedimento. | Seção 2 |
| Template | Modelo de texto usado como base. | Seção 2 |

6. Metadiretrizes para o Plan (não são requisitos do produto)
- Leia o spec.md e a constitution.
- Gere plan.md, research.md, data-model.md, contracts/ e quickstart.md.
- Preencha o Technical Context (contexto técnico) com o contexto detectado.
- Resolva as lacunas no research.md.
- Faça o Constitution Check (checagem da constitution) e justifique violações no Complexity Tracking (registro de complexidade).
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
