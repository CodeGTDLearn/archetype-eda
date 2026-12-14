/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: Cópia seletiva do módulo filho guiada por política declarada
Spec: specs/029-monolith-modular-domain-modulation-refactoring/spec.md
Objetivo: corrigir a cópia seletiva do módulo filho `domain-child`, excluindo o `ApiStarter.java` do filho e preservando a pasta `config/` do domínio, com política declarada, README e procedimento alinhados.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 no build; JDK 21 (kit de desenvolvimento Java) no CI; Groovy 4.0.28 (linguagem de script usada nos bastidores) nos scripts; JUnit 4.13.2 (biblioteca de testes Java) nos testes. Fonte: `pom.xml`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`.
- Dependências principais: `velocity-engine-core` 2.4.1; `groovy-json` 4.0.28; `archetype-packaging` 3.4.1; `groovy-maven-plugin` 2.1.1; `xml-maven-plugin` 1.2.1; `spring-boot-starter-parent` 4.0.0 nos módulos gerados. Fonte: `pom.xml`, `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/plan.md`.
- Armazenamento: sistema de arquivos; o archetype não usa banco. Fonte: `pom.xml`, `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/plan.md`.
- Testes: suítes Groovy (conjuntos de testes) na fase `test` via `run-archetype-post-generate-tests.groovy`; fixtures (cenários de geração usados nos testes de integração) na fase `integration-test`; JUnit 4.13.2; não há lint (análise automática de estilo e erros) local. Fonte: `pom.xml`, `.github/workflows/ci.yml`, `README.md`, `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/plan.md`.
- Plataforma-alvo: Windows, Linux e macOS; CI (integração contínua; build e testes automáticos) em `windows-latest` com JDK 21. Fonte: `.github/workflows/ci.yml`, `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/plan.md`.
- Tipo de projeto: Maven Archetype (molde que gera projetos a partir de um modelo; `packaging=maven-archetype`) que gera módulos de API Spring Boot. Fonte: `pom.xml`, `README.md`, `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/plan.md`.
- Metas de performance: [NEEDS CLARIFICATION]: não há metas de latência ou throughput declaradas para esta feature.
- Restrições: preservar `moduleType`, o catálogo e os templates; não adicionar dependências; manter o runner Groovy e as fixtures; sem lint local; o procedimento empacotado é a fonte da verdade. Fonte: `spec.md`, `.specify/memory/constitution.md`, `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/plan.md`.
- Escala/escopo: uma feature de refatoração da cópia seletiva, em quatro fases, sem meta de volume. Fonte: `spec.md`.
- Arquitetura e convenções: Maven Archetype com composição Groovy, metadata XML + Velocity e pós-processador (script que ajusta arquivos depois da geração) Groovy; pacote por funcionalidade; flags de ativação; convenção fixa de nomes; paradigma híbrido (templates Java OOP e scripts Groovy procedurais). Fonte: `README.md`, `.specify/memory/constitution.md`, `pom.xml`, `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/plan.md`.
- Fontes: `pom.xml`; `.github/workflows/ci.yml`; `.specify/memory/constitution.md`; `README.md`; `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/plan.md`; `specs/026-monolith-modular-domain-modulation-support/spec.md`; `specs/029-monolith-modular-domain-modulation-refactoring/spec.md`.

3. Decisões e restrições adicionais
- Nenhuma informada.

4. Lacunas
- [NEEDS CLARIFICATION]: metas de performance não declaradas; a feature não define latência ou throughput.

5. Faseamento
FASEAMENTO: DETECTADO (4 fases, via título)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Política declarada de exclusões | US1 | P1 | — | Atualizar a suíte da política |
| Fase 2 | Cópia seletiva guiada pela política | US2 | P2 | Fase 1 | Atualizar a suíte do fluxo do filho |
| Fase 3 | README da modulação | US3 | P3 | Fase 2 | Atualizar a suíte de consistência do README |
| Fase 4 | Procedimento empacotado | US4 | P4 | Fase 3 | Atualizar a suíte de contrato do procedimento |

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
| Maven Archetype | Molde que gera projetos a partir de um modelo. | Seção 2 |
| Groovy | Linguagem de script usada nos bastidores do archetype. | Seção 2 |
| JDK | Kit de desenvolvimento Java. | Seção 2 |
| CI | Integração contínua; build e testes automáticos. | Seção 2 |
| JUnit | Biblioteca de testes Java. | Seção 2 |
| Fixture | Cenário de geração usado nos testes de integração. | Seção 2 |
| Lint | Análise automática de estilo e erros. | Seção 2 |
| Pós-processador | Script que ajusta arquivos depois da geração. | Seção 2 |
| Sandbox | Pasta temporária onde o módulo filho é gerado. | Seção 5 |
| Política de exclusões | Lista declarada do que não é copiado. | Seção 5 |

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
