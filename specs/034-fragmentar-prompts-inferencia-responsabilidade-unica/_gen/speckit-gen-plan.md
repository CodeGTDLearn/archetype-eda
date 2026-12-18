/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: Fragmentação dos Prompts de Inferência em Arquivos de Responsabilidade Única
Spec: specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/spec.md
Objetivo: fragmentar os prompts do procedimento de inferência para que cada prompt trate de um único assunto, com o nome anunciando o assunto e a numeração refletindo a ordem real de uso.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 no build; JDK 21 no CI; Groovy 4.0.28 nos scripts; JUnit 4.13.2 nos testes. Fonte: `pom.xml`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`.
- Dependências principais: `velocity-engine-core` 2.4.1; `groovy-json` 4.0.28; `archetype-packaging` 3.4.1; `groovy-maven-plugin` 2.1.1; `xml-maven-plugin` 1.2.1; `spring-boot-starter-parent` 4.0.0 nos módulos gerados. Fonte: `pom.xml`, `specs/030-simplificar-filenames-em-llm-maven-flags/plan.md`.
- Armazenamento: sistema de arquivos; o archetype não usa banco de dados. Fonte: `pom.xml`, `specs/030-simplificar-filenames-em-llm-maven-flags/plan.md`.
- Testes: suítes Groovy na fase `test` via `run-archetype-post-generate-tests.groovy`; fixtures de integração na fase `integration-test`; três suítes de contrato fixam contagem e caminhos do procedimento (`BuildArtifactsTest`, `PathRenameContractTest`, `HardStopContractTest`). Fonte: `pom.xml`, `README.md`, `specs/030-simplificar-filenames-em-llm-maven-flags/plan.md`.
- Plataforma-alvo: Windows, Linux e macOS; CI em `windows-latest` com JDK 21. Fonte: `.github/workflows/ci.yml`.
- Tipo de projeto: Maven Archetype (`packaging=maven-archetype`) que gera módulos de API Spring Boot. Fonte: `pom.xml`, `README.md`.
- Metas de performance: sem meta específica de latência ou throughput; a fragmentação é uma reorganização de prompts, com custo linear no número de arquivos afetados. Fonte: `spec.md`.
- Restrições: manter as cinco subpastas; não criar subpastas por núcleo nesta entrega; um assunto por prompt, com as flags do mesmo tema juntas; renumerar todos os prompts pela ordem real de uso; preservar catálogo de flags, catálogo de paradas, vocabulário controlado, políticas, determinismo e proibições; não adicionar dependências; atualizar as verificações que fixam contagem e caminhos; provar não regressão pelos cenários de geração existentes; os modelos de contrato em JSON ficam fora da fragmentação. Fonte: `spec.md` (FR-001 a FR-021, SC-001 a SC-007), `.specify/memory/constitution.md`.
- Escala/escopo: hoje são trinta arquivos em cinco subpastas, distribuídos em 2/8/10/6/4 (24 Markdown e 6 JSON); a fragmentação aumenta a quantidade de Markdown e mantém os 6 JSON; cinco fases. Fonte: `spec.md`, inventário de `src/main/resources/llm-maven-flags-inference/`, `specs/030-simplificar-filenames-em-llm-maven-flags/spec.md`.
- Arquitetura e convenções: o procedimento é lido em sequência pelo agente; cada prompt abre com a sequência, as entradas, a entrega, as paradas e as referências normativas; o mapa é a fonte única do inventário e da ordem; as referências normativas A1 a A4 fixam vocabulário, paradas, integridade e políticas. Fonte: `src/main/resources/llm-maven-flags-inference/`, `README.md`, `specs/030-simplificar-filenames-em-llm-maven-flags/spec.md`.
- Paradigma: PROCEDURAL. Fonte: `src/main/groovy/ArchetypePostGenerateComposer.groovy`, `src/test/groovy/run-archetype-post-generate-tests.groovy`, `pom.xml`.

3. Decisões e restrições adicionais
- Design de código: SoC — separação de responsabilidades.

4. Lacunas
- [NEEDS CLARIFICATION]: mapeamento definitivo de cada núcleo (use case, application name, pacote base) para os prompts atuais; a spec cita exemplos, não uma tabela fechada.
- [NEEDS CLARIFICATION]: contagem final de prompts do procedimento após a fragmentação; depende das decisões de fragmentação de cada fase.

5. Faseamento
FASEAMENTO: DETECTADO (5 fases, via título)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Contrato fragmentado | US1 | P1 | — | Atualizar as verificações de contagem e caminho afetadas; reexecutar os cenários de geração existentes |
| Fase 2 | Tipo de módulo, application name e pacote base fragmentados | US2 | P2 | — | Atualizar as verificações de contagem e caminho afetadas; reexecutar os cenários de geração existentes |
| Fase 3 | Use case fragmentado | US3 | P3 | — | Atualizar as verificações de contagem e caminho afetadas; reexecutar os cenários de geração existentes |
| Fase 4 | Demais arquivos fragmentados | US4 | P4 | — | Atualizar as verificações de contagem e caminho afetadas; reexecutar os cenários de geração existentes |
| Fase 5 | Inventário, ordem real e testes de contrato | US5 | P5 | Fase 1, Fase 2, Fase 3, Fase 4 | Executar as verificações automatizadas do projeto e os cenários de geração existentes |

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
| Prompt | Texto de instrução que o agente lê e executa. | Seções 1 e 2 |
| Procedimento empacotado | Conjunto de instruções guardado dentro do JAR e lido pelo agente. | Seção 2 |
| JAR | Arquivo compactado que reúne o artefato e seus recursos. | Seção 2 |
| Núcleo | Assunto central da inferência, como contrato ou tipo de módulo. | Seções 1, 2 e 4 |
| Mapa | Documento que lista os arquivos do procedimento e fixa a ordem de execução. | Seção 2 |
| Archetype | Molde que gera um projeto a partir de um comando. | Seção 2 |
| Fixture | Projeto de teste gerado para provar o molde. | Seção 2 |
| Suíte de contrato | Verificação automática que fixa um caminho ou uma contagem esperada. | Seção 2 |
| Determinismo | Propriedade em que a mesma entrada produz a mesma saída. | Seção 2 |
| Assunto coeso | Tema único de um arquivo, com as flags do mesmo tema juntas. | Seções 2 e 5 |
| SoC | Separação de responsabilidades: cada parte cuida de um assunto só. | Seção 3 |
| Fase | Fatia da feature que pode ser entregue sozinha. | Seção 5 |
| User story | História de usuário que descreve a fase em linguagem de uso. | Seção 5 |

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
- Em CRIAÇÃO, crie o plan.md do zero.
