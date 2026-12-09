/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: Remoção do Mecanismo de Autenticação JWT do Archetype
Spec: specs/024-remover-mecanismo-autenticacao-jwt/spec.md
Objetivo: remover o JWT do artefato e do módulo gerado, preservando o exemplo administrativo e mantendo as guardas de contagem e o build verdes.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 na constitution; JDK 21 no CI; Groovy 4.0.28; recursos Markdown e JSON. Fontes: .specify/memory/constitution.md; pom.xml; .github/workflows/ci.yml; specs/017-recompose-procedure-files/plan.md.
- Dependências principais: Maven Archetype Plugin 3.4.1; archetype-packaging 3.4.1; xml-maven-plugin 1.2.1; groovy-maven-plugin 2.1.1; Groovy 4.0.28; groovy-json 4.0.28; JUnit 4.13.2 em escopo de teste; Velocity 2.4.1 em escopo de teste. Fonte: pom.xml.
- Armazenamento: sistema de arquivos e JAR; sem banco de dados para o artefato. Fonte: README.md; specs/017-recompose-procedure-files/plan.md; spec.md.
- Testes: 46 suítes atuais, com alvo de 45 após a remoção; 26 fixtures de integração; runner Groovy na fase test; quatro comandos de aceite. Fontes: src/test/groovy/run-archetype-post-generate-tests.groovy; pom.xml; .github/workflows/ci.yml; spec.md.
- Plataforma-alvo: JAR consumido por agentes e operadores; Windows e POSIX; CI em windows-latest com JDK 21. Fontes: .github/workflows/ci.yml; specs/017-recompose-procedure-files/plan.md; README.md.
- Tipo de projeto: Maven archetype e promptware. Fontes: pom.xml; README.md; specs/017-recompose-procedure-files/plan.md.
- Metas de performance: nenhuma meta própria; a feature não define meta de performance. Fonte: specs/017-recompose-procedure-files/plan.md.
- Restrições: 34 flags, 17 filesets, 61 fragmentos, 108 templates e 45 suítes; manter 26 fixtures e 29 arquivos do procedimento; preservar AdminCredentials e admin_credentials.*; não emendar a constitution (exceção consciente registrada na spec); não adicionar capacidade; fases são fatias de verificação e o build completo fecha na Fase 6. Fontes: spec.md; .specify/memory/constitution.md.
- Escala/escopo: 6 fases; remoção do JWT do artefato e do módulo gerado; 45 suítes e 26 fixtures no fechamento. Fonte: spec.md.
- Arquitetura e convenções: catálogo montado a partir de fragmentos XML; composer que concatena fragmentos Groovy em build-time; filesets que mapeiam templates para a árvore gerada; pós-processador que poda e ajusta a árvore; testes são scripts Groovy avaliados por um runner; fixtures são cenários de integração. Fontes: README.md; src/main/groovy/ArchetypePostGenerateComposer.groovy; src/main/resources/META-INF/maven/archetype-metadata.xml; src/test/groovy/run-archetype-post-generate-tests.groovy.
- Paradigma: HÍBRIDO (scripts Groovy, templates Java, configuração XML e documentos Markdown). Fontes: src/main/groovy; src/main/resources/archetype-resources; README.md.
- Fontes: .specify/memory/constitution.md; specs/017-recompose-procedure-files/plan.md; specs/017-recompose-procedure-files/research.md; README.md; pom.xml; .github/workflows/ci.yml; src/main/groovy/ArchetypePostGenerateComposer.groovy; src/main/resources/META-INF/maven/archetype-metadata.xml; src/test/groovy/run-archetype-post-generate-tests.groovy; specs/024-remover-mecanismo-autenticacao-jwt/spec.md.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
Nenhuma lacuna detectada.

5. Faseamento
FASEAMENTO: DETECTADO (6 fases, via título)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Retirar o JWT do módulo gerado | US1 | P1 | — | Não informado |
| Fase 2 | Retirar o JWT do catálogo e do empacotamento | US2 | P2 | — | Não informado |
| Fase 3 | Retirar o JWT do pós-processador | US3 | P3 | — | Não informado |
| Fase 4 | Retirar o JWT das guardas e fixtures | US4 | P4 | — | Atualizar suítes existentes |
| Fase 5 | Atualizar documentação e procedimento | US5 | P5 | — | Sem testes novos |
| Fase 6 | Provar a ausência e a saúde do build | US6 | P6 | — | Sem testes novos |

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
- Registre a decisão de clarificação: as seis fases são fatias de verificação; o build completo fecha na Fase 6 e as fases intermediárias não precisam ficar verdes.
- Registre a decisão de clarificação: a flag removida é ignorada; a geração continua sem JWT.
- Registre a decisão de clarificação: não há emenda à constitution; a remoção é uma exceção consciente.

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
| Spec | Documento que descreve o que a feature deve fazer. | Contexto da feature |
| Plan | Documento que descreve como implementar a feature. | Status e metadiretrizes |
| Constitution | Documento com os princípios obrigatórios do projeto. | Contexto técnico |
| JWT | Token assinado usado para provar identidade. | Contexto e restrições |
| Flag | Chave que liga ou desliga uma capacidade. | Contexto e restrições |
| Fileset | Grupo de arquivos copiados para o projeto gerado. | Contexto e restrições |
| Pós-processador | Script que ajusta o projeto depois da cópia dos arquivos. | Contexto e arquitetura |
| Fragmento | Parte pequena que compõe o pós-processador. | Contexto e restrições |
| Fixture | Cenário de teste de integração com um conjunto de flags. | Contexto e faseamento |
| Suíte | Script de teste que verifica um contrato. | Contexto e faseamento |
| Guarda | Teste que impede a volta de um defeito ou de um número errado. | Contexto e restrições |
| JAR | Pacote Java que reúne o artefato e seus recursos. | Contexto técnico |
| Maven | Ferramenta que compila, testa e empacota o projeto. | Contexto técnico |
| Groovy | Linguagem de script usada no build e nos testes. | Contexto técnico |
| Velocity | Motor de templates que preenche os arquivos do módulo. | Arquitetura |
| CI | Integração contínua: rotina automática que compila e testa. | Contexto técnico |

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
- Registre no Constitution Check a exceção consciente à cláusula de stack da constitution; não emende a constitution.
- Preserve AdminCredentials e admin_credentials.* na estrutura e no plano de testes.
- Aplique os contadores 34/17/61/108/45 e o escopo do spec.
- Trate as fases como fatias de verificação; o build completo fecha na Fase 6.
- A flag removida é ignorada; não crie um caminho novo de erro para ela.
- Mantenha o procedimento empacotado com 29 arquivos.
