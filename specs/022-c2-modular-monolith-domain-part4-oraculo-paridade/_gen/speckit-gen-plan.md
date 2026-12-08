/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: Oráculo de Paridade entre as Saídas do Shell e do Parcial
Spec: specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/spec.md
Objetivo: comparar automaticamente a parte da aplicação que os dois caminhos de geração devem produzir igual, e falhar quando houver divergência.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 no gerador (linguagem dos projetos gerados e das classes de apoio; exemplo: uma classe `Cliente`), com JDK 21 (Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: `javac` e `java`) na integração contínua (CI, rotina automática que constrói e testa o projeto a cada mudança); a opção `java_version` dos projetos gerados tem valor padrão 21; Maven 3.9.16 (ferramenta de build que compila, testa e empacota; exemplo: `mvn install`); Groovy 4.0.28 (linguagem dos scripts de verificação e do pipeline de build; exemplo: uma suíte de checagens). Fontes: `README.md` (linhas 1461–1464 e 187–205), `.specify/memory/constitution.md`, `pom.xml`, `.github/workflows/ci.yml`.
- Dependências principais: Maven Archetype Plugin 3.4.1 (extensão do Maven que gera projetos a partir de um molde; exemplo: o programa que cria a aplicação), `archetype-packaging` 3.4.1, `xml-maven-plugin` 1.2.1, `groovy-maven-plugin` 2.1.1, Groovy 4.0.28, `groovy-json` 4.0.28 em escopo de teste, JUnit 4.13.2 e `velocity-engine-core` 2.4.1 em escopo de teste. Nenhuma dependência nova é prevista: a feature é só de verificação. Fontes: `pom.xml`, `feature-archetype/pom.xml`, `README.md` (linha 204).
- Armazenamento: sistema de arquivos. As árvores geradas ficam em diretório temporário, o artefato (produto final do build; exemplo: o JAR do arquétipo) fica no repositório local Maven, e não há banco de dados envolvido. Fontes: `spec.md`, `pom.xml`.
- Testes: 53 suítes (conjuntos de checagens automáticas) Groovy registradas no runner (programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`), 56 arquivos `.groovy` em `src/test/archetype-post-generate/` e 26 cenários fixos (fixtures: combinações de opções usadas nos testes; exemplo: o cenário `entity-contract`) em `src/test/resources/projects/`. Os projetos gerados usam JUnit 5. Comandos de aceite: `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B -f feature-archetype/pom.xml clean install`, `mvn -B test "-Deda.combined=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Fontes: `src/test/groovy/run-archetype-post-generate-tests.groovy` (contagem), `src/test/archetype-post-generate/` (contagem), `src/test/resources/projects/` (contagem), `README.md` (linhas 204–205), `.github/workflows/ci.yml`.
- Plataforma-alvo: JAR consumido por operadores (pessoa que executa a geração; exemplo: quem gera a aplicação pelo terminal) e agentes de código (programa que lê instruções e executa tarefas; exemplo: o agente que monta a geração); Windows e POSIX (família de sistemas operacionais parecidos com Unix/Linux); CI em `windows-latest` com JDK 21. Fontes: `.github/workflows/ci.yml`, `README.md`.
- Tipo de projeto: arquétipo Maven (molde que gera projetos; exemplo: o gerador que cria a aplicação) mais promptware (conjunto de instruções em texto que um agente lê; exemplo: os comandos do Spec Kit). O repositório tem um módulo Maven (parte separada do build; exemplo: o módulo raiz que produz o shell) e um projeto Maven separado em `feature-archetype/`, sem agregador. Fontes: `pom.xml`, `feature-archetype/pom.xml`, `README.md`.
- Metas de performance: a feature não declara meta de desempenho própria. O custo é controlado pela separação: o build padrão executa apenas checagens sintéticas e não gera aplicação; a geração real só roda no modo opt-in (modo ligado só quando pedido explicitamente; exemplo: `-Deda.verify.parity=true`). Fontes: `spec.md` (Assumptions e SC-005).
- Restrições: nenhuma opção nova; o catálogo (lista de opções e filesets que o gerador conhece) do shell mantém 35 opções e 18 filesets (grupos de arquivos copiados juntos numa geração), e o do parcial mantém 9 opções e 2 filesets; 0 migração de projetos já gerados; 26 fixtures preservadas; documentação histórica (registros de ciclos antigos que não devem ser reescritos) inalterada; nenhuma trava existente removida; o README não muda nesta feature; a entrega é somente de verificação. Fontes: `spec.md` (FR-017 a FR-024), `.specify/memory/constitution.md` (P4, P9, P13).
- Escala/escopo: 5 fases; 20 arquivos da fatia comparados por execução do modo real (4 classes principais, 15 arquivos de contrato e 1 contrato de dados, que é a descrição dos dados e das escolhas de uma funcionalidade); 2 aplicações geradas por execução do modo real; 1 suíte nova registrada no runner; 1 passo novo na CI. Fontes: `spec.md` (SC-001 a SC-010, FR-013).
- Arquitetura e convenções: dois caminhos de geração — o shell (estrutura inicial completa da aplicação) e o parcial (gerador que acrescenta uma funcionalidade a uma aplicação já existente). O código gerado é organizado por funcionalidade de domínio, nunca por camada técnica. As verificações do gerador ficam em `src/test/archetype-post-generate/` e são executadas pelo runner na fase `test`; os modos caros são opt-in por propriedade `-D`. A CI instala o shell, depois o parcial, depois roda o cenário combinado (teste que gera o shell e acrescenta uma segunda funcionalidade), as fixtures e as verificações opt-in. Fontes: `.specify/memory/constitution.md` (P7), `README.md` (linhas 2184–2241), `.github/workflows/ci.yml` (linhas 29–52), `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- Fontes consultadas: `.specify/memory/constitution.md`; `specs/021-c2-modular-monolith-domain-part3-single-source-templates/plan.md` (Technical Context e Structure Decision); `specs/021-c2-modular-monolith-domain-part3-single-source-templates/research.md`; `README.md`; `pom.xml`; `feature-archetype/pom.xml`; `.github/workflows/ci.yml`; `src/test/groovy/run-archetype-post-generate-tests.groovy`; contagem de `src/test/archetype-post-generate/` e `src/test/resources/projects/`; `AGENTS.md` global do agente (não existe `AGENTS.md` na raiz do projeto). Não há `docs/` nem ADRs no repositório.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
- [NEEDS CLARIFICATION]: valores concretos do pacote base e da entidade do cenário fixo; a spec afirma apenas que são fixos.
- [NEEDS CLARIFICATION]: comportamento da contagem de 20 arquivos quando o cenário muda de entidade — se é um número constante verificado ou um valor calculado em tempo de execução.
- [NEEDS CLARIFICATION]: tempo aceitável do modo opt-in na CI; a spec não declara meta de desempenho.

5. Faseamento
FASEAMENTO: DETECTADO (5 fases, via título)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Comparador de Fatias e Prova Sintética | US1 | P1 | — | Quatro checagens sintéticas novas |
| Fase 2 | Registro da Suíte no Runner | US2 | P2 | Fase 1 | Atualizar as checagens de cobertura e de consistência |
| Fase 3 | Comparação Ponta a Ponta Opt-in | US3 | P3 | Fase 1 | Checagens novas do comparador real, executadas só no modo opt-in |
| Fase 4 | Contraprova Real | US4 | P4 | Fase 3 | Contraprova real dentro da suíte de paridade |
| Fase 5 | Portão Opt-in na Integração Contínua | US5 | P5 | Fase 3 | Sem testes novos; passo novo na CI |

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
| Arquétipo | Molde que gera projetos; exemplo: o gerador que cria a aplicação. | Contexto técnico |
| Shell | Estrutura inicial completa da aplicação. | Contexto técnico; Faseamento |
| Parcial | Gerador que acrescenta uma funcionalidade a uma aplicação já existente. | Contexto técnico; Faseamento |
| Suíte | Conjuntos de checagens automáticas; exemplo: as checagens de um arquivo de verificação. | Contexto técnico; Fases 1–4 |
| Runner | Programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`. | Contexto técnico; Fase 2 |
| Fixture | Combinações de opções usadas nos testes; exemplo: o cenário `entity-contract`. | Contexto técnico |
| Opt-in | Modo ligado só quando alguém pede explicitamente; exemplo: `-Deda.verify.parity=true`. | Contexto técnico; Fases 3–5 |
| Contraprova | Alteração artificial feita de propósito para provar que a verificação detecta erro. | Fase 4 |
| Contrato de dados | Descrição dos dados e das escolhas de uma funcionalidade. | Contexto técnico; Fase 3 |
| Integração contínua (CI) | Rotina automática que constrói e testa o projeto a cada mudança. | Contexto técnico; Fase 5 |
| Fileset | Grupo de arquivos copiados juntos numa geração. | Contexto técnico |
| Catálogo | Lista de opções e filesets que o gerador conhece. | Contexto técnico |
| Artefato | Produto final do build; exemplo: o JAR do arquétipo. | Contexto técnico |
| Faseamento | Divisão do trabalho em etapas com dependência declarada. | Seção 5 |
| Lacuna | Ponto que a spec não fixa e o plano precisa resolver. | Seção 4 |
