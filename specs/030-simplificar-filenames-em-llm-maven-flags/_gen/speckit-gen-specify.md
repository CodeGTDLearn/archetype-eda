/speckit.specify

1. Demanda
O procedimento empacotado (conjunto de instruções que o agente de código lê do JAR, o arquivo empacotado do archetype) tem, na sua quinta subpasta, quatro referências normativas (documentos que fixam regras do procedimento) com nomes longos. A demanda é encurtar esses quatro nomes e atualizar todas as referências do trajeto, sem alterar o conteúdo dos documentos, a contagem de 30 arquivos, a distribuição 2/8/10/6/4 nem o comportamento de geração.

A mudança alcança o mapa do procedimento, as mensagens de parada, as referências cruzadas dos prompts, as três suítes de contrato que fixam caminhos e os registros históricos em specs (especificações de features já concluídas). O resultado deve ser um único conjunto de nomes novos, sem qualquer referência antiga no trajeto.

Os nomes atuais e os nomes novos são:

| Referência | Nome atual | Nome novo |
|---|---|---|
| A1 | `01-definir-o-vocabulario-controlado-das-mensagens-de-parada.md` | `01-vocabulario-tecnico-das-paradas.md` |
| A2 | `02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md` | `02-catalogo-de-paradas-obrigatorias.md` |
| A3 | `03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md` | `03-arquivos-exigidos-para-integridade.md` |
| A4 | `04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md` | `04-politicas-e-seguranca-do-procedimento.md` |

2. Contexto do produto e compatibilidade (detectado)
- Produto/domínio: um archetype (molde que gera projetos de aplicação a partir de um modelo) distribui um procedimento empacotado de inferência. A quinta subpasta reúne as referências normativas A1 a A4, consultadas pelos prompts.
- Usuários e papéis: mantenedor do archetype; agente de código (programa que lê o procedimento e executa a geração); operador (pessoa que fornece a spec); leitor da documentação pública.
- Funcionalidades existentes relevantes: o procedimento tem 30 arquivos em cinco subpastas, com distribuição 2/8/10/6/4; o mapa lista os 30 caminhos e a ordem; a A1 fixa o vocabulário das paradas; a A2 cataloga 18 códigos de parada e mensagens; a A3 declara os arquivos exigidos para a integridade; a A4 fixa as políticas; três suítes de contrato fixam os caminhos; o README descreve A1 a A4 pelos identificadores, sem os nomes dos arquivos.
- Termos e glossário: referência normativa, inventário (lista completa e ordenada dos arquivos do procedimento), subpasta, agente de código, spec, fase, contrato (JSON que descreve a entidade e os campos), teste de contrato (teste que fixa um caminho ou comportamento esperado), baseline (estado atual dos testes antes da mudança).
- Regras e restrições: preservar o conteúdo das quatro referências; manter 30 arquivos, 24 Markdown, 6 JSON, 20 documentos e a distribuição 2/8/10/6/4; não deixar nomes antigos no trajeto; manter o comportamento de geração; não renomear as outras 26 unidades; não alterar o README, que cita a pasta e os identificadores A1 a A4, não os nomes dos arquivos.
- Limites de compatibilidade: os testes de contrato fixam os caminhos exatos e precisam acompanhar o rename; o mapa é a única fonte do inventário e da ordem; as specs históricas que citam os nomes entram no trajeto; o build usa `mvn clean test` como baseline e `mvn clean install -Darchetype.test.skip=true` para atualizar o JAR sem rodar as fixtures (cenários de geração usados nos testes de integração).
- Precedentes de sucesso e aceite: as features 008 a 017 já renomearam arquivos do procedimento com testes de contrato; a feature 017 reorganizou o procedimento em cinco subpastas; as specs 026, 027 e 029 usam fases nomeadas; a constitution (conjunto de princípios do projeto) não conflita com a mudança.
- Non-goals e premissas: não renomear as outras 26 unidades; não alterar o conteúdo das referências; não alterar o comportamento de geração; não editar `graphify-out` nem `target`; as fixtures de integração não são executadas nesta feature.
- Fontes: `README.md`; `specs/029-monolith-modular-domain-modulation-refactoring/spec.md`; `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/spec.md`; `specs/026-monolith-modular-domain-modulation-support/spec.md`; `.specify/memory/constitution.md`; `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`; `src/test/archetype-post-generate/PathRenameContractTest.groovy`; `src/test/archetype-post-generate/BuildArtifactsTest.groovy`; `src/test/archetype-post-generate/HardStopContractTest.groovy`; o plano cirúrgico que originou a demanda.
- Lacunas: `specs/017-recompose-procedure-files/_gen/speckit-gen-specify.md` pode ser gerado; a suíte de fixtures de integração não é executada nesta feature.

3. Objetivo e valor
Para o mantenedor, o agente e o leitor, nomes curtos e objetivos reduzem erro de referência e tornam o procedimento mais fácil de citar. O valor é ter um único conjunto de nomes novos, coerente no mapa, nas mensagens, nos prompts, nos testes e nas specs, sem perder o conteúdo normativo.

4. Atores
- Mantenedor do archetype: decide os nomes, revisa o plano e valida o build.
- Agente de código: lê o procedimento e encontra as referências sem ambiguidade.
- Operador: fornece a spec e usa o procedimento para gerar o módulo.
- Leitor da documentação: consulta o README e as specs e encontra os mesmos nomes.

5. Resultado esperado
- Os quatro arquivos da quinta subpasta têm nomes novos, com corte de 40% a 51% no comprimento.
- Nenhuma referência antiga permanece no mapa, nas mensagens, nos prompts, nos testes ou nas specs.
- O procedimento mantém 30 arquivos e a distribuição 2/8/10/6/4.
- O build de contrato passa com os caminhos novos.
- O JAR instalado é atualizado com os nomes novos, sem rodar as fixtures.

6. Escopo
- Incluído: renomear A1, A2, A3 e A4; atualizar as 5 linhas do mapa; atualizar as 18 linhas de dicionário da A2; atualizar as 24 linhas de referências cruzadas em 20 arquivos; atualizar as 12 linhas das 3 suítes de contrato; atualizar as 28 linhas em 9 arquivos de specs.
- Fora de escopo: as outras 26 unidades do procedimento; o conteúdo das referências; o comportamento de geração; `graphify-out`; `target`; as fixtures de integração.
- Premissas: o baseline `mvn clean test` está verde antes da edição; os testes de contrato fixam caminhos exatos; o README não cita os quatro nomes; as specs históricas entram no trajeto; o install final usa `-Darchetype.test.skip=true`.

7. Faseamento
Diretriz de modelagem da especificação (não é um requisito do produto):
- Estruture a especificação nas 4 fases originárias, na mesma ordem e com os mesmos nomes.
- Cada fase vira uma user story independente, com título `User Story N - Fase N — <nome> (Priority: PN)`.
- Não crie uma seção "Fases" fora do template; a fase é a própria user story.
- Cada fase declara objetivo, o que entra, o que fica para a fase seguinte, resultado mensurável e aceite.
- Não subdivida, não reagrupe e não declare a Fase 1 como MVP.
- Preserve os nomes e a ordem das fases.
- A Fase 4 é a última; não há fase seguinte.

### User Story 1 - Fase 1 — Renomear os arquivos e atualizar mapa e testes (Priority: P1)

- **Objetivo:** encurtar os quatro nomes e manter o inventário e os testes de contrato coerentes.
- **Entra:** renomear A1, A2, A3 e A4 conforme a tabela; atualizar as 5 linhas do mapa; atualizar as 12 linhas das 3 suítes de contrato.
- **Fica para a fase seguinte:** atualizar as 18 linhas de dicionário da A2.
- **Resultado mensurável:** os quatro caminhos novos existem e os antigos não existem; o maior nome tem 43 caracteres; `mvn clean test` passa; zero nomes antigos em `src/test`.
- **Aceite:** os quatro caminhos e os comprimentos conferem; o mapa lista os nomes novos; as três suítes passam; nenhuma referência antiga fica nos testes.

### User Story 2 - Fase 2 — Atualizar as mensagens de parada (Priority: P2)

- **Objetivo:** atualizar as 18 referências ao dicionário A1 nas mensagens de parada.
- **Entra:** substituir o caminho antigo de A1 pelo novo nas 18 linhas "Dicionário" da A2.
- **Fica para a fase seguinte:** atualizar as referências cruzadas dos prompts.
- **Resultado mensurável:** 18 ocorrências do caminho novo; zero do antigo.
- **Aceite:** a contagem confere; a A2 continua com 18 códigos e 18 mensagens.

### User Story 3 - Fase 3 — Atualizar as referências cruzadas do procedimento (Priority: P3)

- **Objetivo:** atualizar as 24 referências cruzadas em 20 arquivos do procedimento.
- **Entra:** substituir os quatro caminhos antigos pelos novos nos 20 arquivos com referências, exceto o mapa (Fase 1) e a A2 (Fase 2).
- **Fica para a fase seguinte:** atualizar as referências históricas em specs.
- **Resultado mensurável:** zero nomes antigos nos 20 arquivos desta fase.
- **Aceite:** a busca pelos quatro nomes antigos nesses arquivos retorna zero.

### User Story 4 - Fase 4 — Atualizar as referências históricas em specs (Priority: P4)

- **Objetivo:** atualizar as 28 referências em 9 arquivos de specs.
- **Entra:** substituir os quatro caminhos antigos pelos novos nos 9 arquivos de `specs/017-recompose-procedure-files/` e `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/`.
- **Fica para a fase seguinte:** não há; esta é a última fase.
- **Resultado mensurável:** zero nomes antigos em `specs/`; 28 linhas com os nomes novos.
- **Aceite:** a busca em `specs/` retorna zero; a contagem de 28 linhas confere.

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
| Archetype | Molde que gera projetos de aplicação a partir de um modelo. | Contexto |
| JAR | Arquivo empacotado que reúne o archetype e o procedimento. | Demanda e Contexto |
| Procedimento empacotado | Conjunto de instruções que o agente lê do JAR. | Demanda e Contexto |
| Referência normativa | Documento que fixa uma regra do procedimento. | Demanda e Fase 1 |
| Inventário | Lista completa e ordenada dos arquivos do procedimento. | Contexto e Fase 1 |
| Subpasta | Pasta dentro da pasta principal do procedimento. | Demanda e Contexto |
| Agente de código | Programa que lê o procedimento e executa a geração. | Contexto |
| Spec | Especificação da feature. | Contexto e Fase 4 |
| Fase | Etapa fechada da entrega, com resultado próprio. | Faseamento |
| Contrato | JSON que descreve a entidade e os campos. | Contexto |
| Teste de contrato | Teste que fixa um caminho ou comportamento esperado. | Contexto e Fase 1 |
| Baseline | Estado atual dos testes antes da mudança. | Contexto e Fase 1 |

Metadiretrizes para o Specify (não são requisitos do produto):
- Identidade da feature (não é um requisito do produto): o usuário forneceu explicitamente `GIT_BRANCH_NAME: 030-simplificar-filenames-em-llm-maven-flags` e `SPECIFY_FEATURE_DIRECTORY: specs/030-simplificar-filenames-em-llm-maven-flags`; use exatamente esses valores e não gere short name nem numeração próprios.
- Este texto é a descrição da feature; produza a especificação a partir dele.
- Foque em WHAT e WHY; não detalhe stack, frameworks, APIs ou estrutura de código.
- Requisitos funcionais testáveis; critérios de sucesso mensuráveis e agnósticos de tecnologia.
- Máximo de 3 marcadores `[NEEDS CLARIFICATION]`, apenas para decisões críticas.
- Registre premissas e não amplie o escopo.
- Preserve nomes, números e restrições citados na demanda.
- Use o contexto do produto apenas para WHAT/WHY e compatibilidade.
- Não copie requisitos de outras features; use o contexto para termos, papéis e compatibilidade.
- Não transforme a spec em inventário retroativo do sistema.
- Preserve os limites de compatibilidade citados.
- Aplique os guardrails de nomenclatura; a lógica de faseamento depende de Fase/Phase no título.
- A spec criada preenche `User Scenarios & Testing`, `Requirements`, `Success Criteria` e `Assumptions`; não omita `Assumptions`.
