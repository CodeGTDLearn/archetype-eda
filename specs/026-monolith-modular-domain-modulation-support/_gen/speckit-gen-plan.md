/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: Modulação de Domínio com moduleType
Spec: specs/026-monolith-modular-domain-modulation-support/spec.md
Objetivo: introduzir o tipo de módulo `moduleType` (flag = opção de configuração passada na linha de comando) com os fluxos `domain-root` (módulo raiz de um domínio) e `domain-child` (módulo de domínio que nasce dentro de um root), recusar os quatro tipos reservados e entregar o domínio filho no projeto pai com sandbox (pasta temporária isolada), lock (arquivo que impede duas execuções ao mesmo tempo), journal (registro do que foi criado), rollback (desfazer o que foi criado), contrato (arquivo JSON que descreve a entidade; JSON = formato de texto para troca de dados) namespaced e relatório final.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 no build (Java = linguagem de programação; JDK = kit de desenvolvimento Java; o CI usa JDK 21), Groovy 4.0.28 nos scripts (Groovy = linguagem de script que roda dentro do Maven) e JUnit 4.13.2 nos testes (JUnit = biblioteca de testes Java). Fonte: `pom.xml`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`, `specs/025-remover-mecanismo-logback-elk/plan.md`.
- Dependências principais: `spring-boot-starter-parent` 4.0.0 nos módulos gerados (Spring Boot = estrutura que monta aplicações Java com pouca configuração); `velocity-engine-core` 2.4.1 e `groovy-json` 4.0.28 em escopo de teste; `maven-archetype-plugin` 3.4.1; `xml-maven-plugin` 1.2.1; `groovy-maven-plugin` 2.1.1; `groovy-xml` 4.0.28. O `pom.xml` é o arquivo de configuração do Maven (pom = arquivo de configuração do Maven; Maven = ferramenta que compila e empacota projetos Java). Fonte: `pom.xml`.
- Armazenamento: sistema de arquivos; o archetype (archetype = modelo que gera um projeto completo a partir de um molde) não usa banco. As fixtures (fixture = cenário de geração usado nos testes de integração) geram projetos temporários e o filho exige H2 (H2 = banco de dados em memória) no projeto pai. Fonte: `pom.xml`, `src/main/resources`, spec.
- Testes: suítes Groovy na fase `test`, orquestradas por `run-archetype-post-generate-tests.groovy`; fixtures de integração na fase `integration-test`; JUnit 4.13.2 em escopo de teste; não há lint local. Fonte: `pom.xml`, `.github/workflows/ci.yml`, `README.md`.
- Plataforma-alvo: Windows, Linux e macOS; CI (CI = integração contínua: robô que roda o build a cada mudança) em `windows-latest` com JDK 21. Fonte: `.github/workflows/ci.yml`, `specs/025-remover-mecanismo-logback-elk/plan.md`.
- Tipo de projeto: Maven Archetype (`packaging=maven-archetype`) que gera módulos de API (API = interface que outros programas usam para conversar com o sistema) Spring Boot. Fonte: `pom.xml`, `README.md`.
- Metas de performance: nenhuma meta global; a constitution (constitution = documento de princípios e governança do projeto) exige prova para qualquer limite de desempenho. Fonte: `.specify/memory/constitution.md`.
- Restrições: capacidade opcional atrás de flag; nomenclatura fixa dos artefatos de extensão; contagens guardadas por testes; credenciais fora do repositório; build e suítes verdes; após a feature, 30 flags, 45 entidades, 74 fragmentos (19/23/8/24), 96 templates (template = modelo de arquivo com espaços a preencher), 29 arquivos de procedimento e 24 fixtures. Fonte: `.specify/memory/constitution.md` e a spec.
- Escala/escopo: um repositório; a feature altera o catálogo, os templates, o pós-processador (pós-processador = script que roda depois da geração e ajusta os arquivos), os testes, o procedimento empacotado e o README, sem criar um novo produto. Fonte: a spec e o `README.md`.
- Arquitetura e convenções: archetype Maven em três slots (metadados = dados que descrevem a estrutura do projeto; XML = formato de texto com marcadores; `archetype-resources/` e pós-processador Groovy); compositor de fragmentos; runner de suítes; fixtures de integração; procedimento empacotado em `llm-maven-flags-inference/`. Paradigma: HÍBRIDO (OOP = programação orientada a objetos nos módulos gerados; Groovy procedural nos scripts do archetype). Fonte: `README.md`, `pom.xml`, `specs/025-remover-mecanismo-logback-elk/plan.md`.
- Fontes: `pom.xml`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`, `README.md`, `specs/025-remover-mecanismo-logback-elk/plan.md`, `specs/026-monolith-modular-domain-modulation-support/spec.md`.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
Nenhuma lacuna detectada.

5. Faseamento
FASEAMENTO: DETECTADO (6 fases, via título)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Catálogo e projeto-raiz com tipo de módulo | US1 | P1 | — | Suítes de catálogo e template; 24 fixtures |
| Fase 2 | Pós-processador com despacho por tipo | US2 | P2 | Fase 1 | Suíte de handlers; `CoverageRegistryTest`, `ReadmeConsistencyTest` e `PostProcessorPipelineTest` |
| Fase 3 | Domínio-filho com sandbox, cópia seletiva e limpeza | US3 | P3 | Fase 2 | Suíte do domínio-filho; casos `MOD-01`, `MOD-02`, `MOD-04`, `MOD-05`, `MOD-07`, `MOD-08`, `MOD-09` e `MOD-12` |
| Fase 4 | Pacote, contrato e relatório do domínio-filho | US4 | P4 | Fase 3 | Suíte de contrato; 21 classes |
| Fase 5 | Procedimento de inferência e geração por tipo | US5 | P5 | Fase 4 | `ProcedureContractTest` e `HardStopContractTest` |
| Fase 6 | Contrato público e aceite ponta a ponta | US6 | P6 | Fase 5 | `ReadmeConsistencyTest`; cenários manuais E e F |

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
| moduleType | Nome da opção que escolhe o tipo de módulo. | Seção 1 |
| Flag | Opção de configuração passada na linha de comando. | Seção 1 |
| domain-root | Módulo raiz de um domínio. | Seção 1 |
| domain-child | Módulo de domínio que nasce dentro de um root. | Seção 1 |
| Sandbox | Pasta temporária isolada onde o módulo nasce antes da cópia. | Seção 1 |
| Lock | Arquivo que impede duas execuções ao mesmo tempo. | Seção 1 |
| Journal | Registro em disco do que a execução criou. | Seção 1 |
| Rollback | Ato de desfazer o que a execução criou. | Seção 1 |
| Contrato | Arquivo JSON que descreve a entidade e os campos. | Seção 1 |
| JSON | Formato de texto para troca de dados. | Seção 1 |
| Java | Linguagem de programação. | Seção 2 |
| JDK | Kit de desenvolvimento Java. | Seção 2 |
| Groovy | Linguagem de script que roda dentro do Maven. | Seção 2 |
| JUnit | Biblioteca de testes Java. | Seção 2 |
| Maven | Ferramenta que compila e empacota projetos Java. | Seção 2 |
| Pom | Arquivo de configuração do Maven. | Seção 2 |
| Spring Boot | Estrutura que monta aplicações Java com pouca configuração. | Seção 2 |
| Velocity | Motor de templates que preenche os espaços em branco dos modelos. | Seção 2 |
| XML | Formato de texto com marcadores. | Seção 2 |
| CI | Integração contínua: robô que roda o build a cada mudança. | Seção 2 |
| H2 | Banco de dados em memória. | Seção 2 |
| API | Interface que outros programas usam para conversar com o sistema. | Seção 2 |
| OOP | Programação orientada a objetos. | Seção 2 |
| Archetype | Modelo que gera um projeto completo a partir de um molde. | Seção 2 |
| Fixture | Cenário de geração usado nos testes de integração. | Seção 2 |
| Template | Modelo de arquivo com espaços a preencher. | Seção 2 |
| Metadados | Dados que descrevem a estrutura do projeto. | Seção 2 |
| Pós-processador | Script que roda depois da geração e ajusta os arquivos. | Seção 2 |
| Constitution | Documento de princípios e governança do projeto. | Seção 2 |
| plan.md | Arquivo do plano técnico. | Seção 6 |
| research.md | Registro das decisões e dúvidas resolvidas. | Seção 6 |
| data-model.md | Modelo de dados do plano. | Seção 6 |
| contracts/ | Pasta de contratos do plano. | Seção 6 |
| quickstart.md | Guia rápido de validação. | Seção 6 |