/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: 027-separando-responsabilidade-de-modulacao-no-pre-processamento
Spec: specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/spec.md
Objetivo: individualizar a modulação em um prompt próprio do procedimento empacotado e atualizar o README nos pontos afetados, sem mudar o comportamento de `moduleType`.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 (Java = linguagem de programação) no build; o CI (integração contínua: robô que roda o build a cada mudança) usa JDK 21; Groovy 4.0.28 (linguagem de script que roda dentro do Maven) nos scripts; JUnit 4.13.2 (biblioteca de testes) nos testes. Fonte: `pom.xml`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`, `specs/026-monolith-modular-domain-modulation-support/plan.md`.
- Dependências principais: `velocity-engine-core` 2.4.1 (Velocity = motor de templates que preenche os espaços em branco dos modelos); `groovy-json` 4.0.28; `maven-archetype-plugin` 3.4.1; `xml-maven-plugin` 1.2.1; `groovy-maven-plugin` 2.1.1; `groovy-xml` 4.0.28; `spring-boot-starter-parent` 4.0.0 nos módulos gerados (Spring Boot = estrutura que monta aplicações Java com pouca configuração). Fonte: `pom.xml`.
- Armazenamento: sistema de arquivos; o archetype não usa banco. Os projetos gerados usam H2 (banco de dados em memória) quando têm pai. Fonte: `pom.xml`, `src/main/resources`, spec.
- Testes: suítes Groovy na fase `test`, orquestradas por `run-archetype-post-generate-tests.groovy`; fixtures de integração (cenários que geram projetos temporários) na fase `integration-test`; JUnit 4.13.2 em escopo de teste; não há lint local. Fonte: `pom.xml`, `.github/workflows/ci.yml`, `README.md`.
- Plataforma-alvo: Windows, Linux e macOS; CI em `windows-latest` com JDK 21. Fonte: `.github/workflows/ci.yml`, `specs/026-monolith-modular-domain-modulation-support/plan.md`.
- Tipo de projeto: Maven Archetype (`packaging=maven-archetype`), ou seja, um molde que gera projetos de API Spring Boot a partir de um modelo. Fonte: `pom.xml`, `README.md`.
- Metas de performance: nenhuma meta global; a constitution (documento de princípios e governança do projeto) exige prova para qualquer limite de desempenho. Fonte: `.specify/memory/constitution.md`.
- Restrições: o procedimento empacotado (conjunto de prompts que o agente lê do JAR, o arquivo empacotado do archetype) é a fonte da verdade; contagens são guardadas por testes; `moduleType` não muda; a base tem 9 suítes vermelhas pré-existentes que não devem piorar; não alterar o pós-processador (script que ajusta arquivos depois da geração), o catálogo (lista de flags do archetype) nem os templates de contrato (modelos JSON de contrato). Fonte: spec e constitution.
- Escala/escopo: um repositório; o procedimento tem 29 arquivos (23 Markdown e 6 JSON) e passa a 30 (24 e 6); o README tem cerca de 3.500 linhas. Fonte: `README.md`, `src/main/resources/llm-maven-flags-inference`, spec.
- Arquitetura e convenções: archetype em três slots (metadata XML, `archetype-resources/` e pós-processador Groovy); procedimento em 5 pastas numeradas (`01` a `05`); README é a documentação pública oficial; a documentação e o procedimento devem concordar. Fonte: `README.md`, `specs/026-monolith-modular-domain-modulation-support/plan.md`, estrutura de pastas.
- Paradigma: HÍBRIDO (OOP = programação orientada a objetos nos testes Java/Groovy; scripts procedurais no build). Fonte: `pom.xml`, estrutura de `src/test`.
- Fontes: `pom.xml`; `.github/workflows/ci.yml`; `.specify/memory/constitution.md`; `README.md`; `specs/026-monolith-modular-domain-modulation-support/plan.md`; `src/main/resources/llm-maven-flags-inference/`; árvore de pastas do repositório.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
Nenhuma lacuna detectada.

5. Faseamento
FASEAMENTO: DETECTADO (5 fases, via título)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Procedimento com dono único de modulação e build no estado da base | US1 | P1 | — | Atualizar suítes existentes |
| Fase 2 | README: estrutura, linha do tempo e glossário | US2 | P2 | Fase 1 | Não informado |
| Fase 3 | README: pasta de prompts e seção de modulação | US3 | P3 | Fase 2 | Atualizar suítes existentes |
| Fase 4 | README: flags, allowlist e grafo | US4 | P4 | Fase 3 | Não informado |
| Fase 5 | README: build e sanity check | US5 | P5 | Fase 4 | Não informado |

Instruções de faseamento:
- Copie esta tabela para a seção "Faseamento" do plan.md.
- Preencha Depende de e Testes no plan.md.
- A cadeia de dependências vem do campo "Fica para a fase seguinte" de cada fase na spec.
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
| Spec | Especificação da feature. | Seção 1. |
| Plan | Documento técnico que diz como implementar a spec. | Seções 1 e 6. |
| Constitution | Documento de princípios e governança do projeto. | Seções 2 e 6. |
| Archetype | Molde que gera projetos de aplicação a partir de um modelo. | Seções 1, 2 e 5. |
| JAR | Arquivo empacotado do archetype. | Seção 2. |
| Procedimento empacotado | Conjunto de prompts que o agente lê do JAR. | Seção 2. |
| Pós-processador | Script que ajusta arquivos depois da geração. | Seção 2. |
| Catálogo | Lista de flags do archetype. | Seção 2. |
| Template de contrato | Modelo JSON de contrato. | Seção 2. |
| `moduleType` | Opção que escolhe o tipo de módulo: raiz ou filho. | Seções 1 e 2. |
| Suíte | Conjunto de testes. | Seção 2. |
| Fixture | Cenário de teste que gera um projeto temporário. | Seção 2. |
| CI | Integração contínua: robô que roda o build a cada mudança. | Seção 2. |
| OOP | Programação orientada a objetos. | Seção 2. |
| Fase | Etapa ordenada e testável da entrega. | Seção 5. |
| User story | História de usuário que descreve uma fase. | Seção 5. |
| Technical Context | Seção do plan.md com linguagem, dependências e restrições. | Seção 6. |
| Constitution Check | Checagem das regras da constitution no plan.md. | Seção 6. |
| Complexity Tracking | Registro de violações justificadas no plan.md. | Seção 6. |
| Structure Decision | Decisão de estrutura de pastas no plan.md. | Seção 6. |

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