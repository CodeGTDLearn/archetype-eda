/speckit.specify

1. Demanda

Remover definitivamente o redirect legado (arquivo-ponte que só aponta para outro arquivo) do procedimento empacotado. A remoção abrange o arquivo `src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md` e as pastas `utils/` e `01-entrada-inicializacao/` que ficarem vazias. Nenhum redirect substituto deve ser criado.

Manter `llm-maven-flags-inference/` como a única raiz do procedimento, com os mesmos 19 arquivos, 13 documentos Markdown e 6 JSON, nas mesmas 4 subpastas (`01-inicializacao`, `02-procedimento-do-agente`, `03-regras-de-formacao-do-contrato`, `04-templates-de-contrato`), sendo 2 arquivos em 01 e 5 em 02. O índice continua com 19 linhas.

Atualizar as quatro suítes `PathRenameContractTest`, `ProcedureEntryRenameContractTest`, `ContractRuleRenameContractTest` e `ContractTemplateRenameContractTest`: nenhuma asserção deve exigir o stub e nenhuma referência ao redirect deve permanecer, incluindo os comentários de cabeçalho. As suítes passam a verificar a ausência da raiz legada na árvore-fonte, em `target/classes` e, no modo opt-in, no JAR instalado. A verificação final é `mvn -B clean test`, depois `mvn -B clean install` e `mvn -B test -Deda.verify.installed.jar=true`, confirmando zero entradas `utils/` no JAR, os 19 arquivos preservados e zero ocorrências do caminho `utils/` em `src/`, `README.md` e `pom.xml`, exceto as próprias verificações anti-drift que proíbem esse caminho.

2. Contexto do produto e compatibilidade (detectado)
- Produto/domínio: um archetype (molde de projeto que gera outros projetos) Maven, que gera módulos de API Spring Boot, e o seu procedimento empacotado de inferência de flags, formado por documentos e JSON que viajam dentro do JAR (arquivo compactado que empacota o archetype e seus recursos).
- Usuários e papéis: o mantenedor do archetype, que edita o procedimento e as suítes; o operador/agente de código, que lê o procedimento de dentro do JAR para derivar flags e contrato; o autor de specs antigas, que ainda cita o caminho `utils/` e precisa ser redirecionado manualmente para o novo ponto de entrada.
- Funcionalidades existentes relevantes: procedimento com 19 arquivos em 4 subpastas e índice com ordem de leitura; suítes de verificação em Groovy executadas na fase de teste do build; verificação opcional do JAR instalado, ativada somente pela propriedade `eda.verify.installed.jar=true`.
- Termos e glossário: redirect legado (ponteiro mantido no caminho antigo por compatibilidade), raiz legada (`utils/`), stub (arquivo mínimo que só aponta para o destino), árvore-fonte (`src/`), `target/classes` (pasta de saída do build), JAR instalado (artefato publicado no repositório local do Maven), anti-drift (guarda que impede o retorno de nomes ou caminhos antigos), índice (documento que define a ordem de leitura dos 19 arquivos).
- Regras e restrições: manter exatamente 19 arquivos (13 Markdown e 6 JSON) em 4 subpastas, com 2 arquivos em `01-inicializacao` e 5 em `02-procedimento-do-agente`; manter o índice com 19 linhas; não criar redirect substituto; não alterar o conteúdo dos 19 arquivos do procedimento; não alterar `README.md`, `pom.xml` nem código de produção; `target/` e `graphify-out/` são saídas geradas e não podem ser editadas à mão.
- Limites de compatibilidade: a remoção quebra prompts e specs antigos que citam `utils/`; isso é aceito de forma explícita. A correção para esses consumidores é apontar para `llm-maven-flags-inference/01-inicializacao/00-entry-point.md`. As asserções negativas que impedem o retorno dos nomes antigos de pasta e de arquivo devem ser mantidas, inclusive as duas que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest`. As specs existentes em `specs/` e `specs/_archive/` não devem ser reescritas; esta feature supera apenas os requisitos de redirect legado das specs 006, 010 e 011.
- Precedentes de sucesso e aceite: as specs 006, 010, 011, 014 e 015 estabeleceram o padrão de suítes fase-aware (que aceitam o estado antes e depois de cada renomeação), de índice como fonte única da ordem e de verificação do JAR instalado como modo opt-in, não como gate obrigatório. O aceite é a bateria de comandos verde, com contagens e ausências conferidas.
- Non-goals e premissas: fora do escopo renomear ou recriar qualquer arquivo do procedimento, criar um novo atalho de compatibilidade, alterar a documentação pública do produto e reescrever specs históricas. Premissa: os 19 arquivos atuais permanecem válidos sem o redirect e os consumidores antigos serão corrigidos fora deste produto.
- Fontes: `README.md`, `.specify/memory/constitution.md`, `specs/015-remove-contract-template-prepositions/spec.md`, `specs/014-rename-contract-templates/spec.md`, `specs/011-rename-procedure-folders/spec.md`, `specs/006-llm-maven-flags-inference/spec.md`, as quatro suítes citadas em `src/test/archetype-post-generate/` e a conferência da árvore real em `src/main/resources/`.
- Lacunas: não identificado.

3. Objetivo e valor

Para o mantenedor do procedimento e para o agente que o consome a partir do JAR, eliminar o redirect legado resolve uma dívida de compatibilidade que já se prolonga por várias features: o caminho antigo deixa de existir, o procedimento passa a ter uma única raiz e as suítes de verificação deixam de proteger um arquivo que ninguém deve mais usar. O valor é ter um pacote menor, sem caminho duplicado, com a garantia automática de que o caminho antigo não retorne — nem na fonte, nem na saída do build, nem no artefato instalado.

4. Atores
- Mantenedor do archetype: remove o redirect, atualiza as suítes e executa a verificação final.
- Agente de código (consumidor do procedimento): lê apenas `llm-maven-flags-inference/01-inicializacao/00-entry-point.md` e não encontra mais nenhum caminho alternativo.
- Autor de spec antiga: recebe a correção pontual do ponteiro para o novo ponto de entrada; não é atendido por redirect dentro do produto.
- Pipeline de build: executa as suítes e falha se o caminho antigo reaparecer.

5. Resultado esperado
- O caminho `utils/` não existe na árvore-fonte nem em `target/classes` após o build.
- O caminho `utils/` não existe em nenhuma entrada do JAR instalado, inclusive no modo opt-in.
- Nenhum redirect substituto é criado em qualquer outro caminho.
- O procedimento continua com 19 arquivos, 13 Markdown e 6 JSON, nas mesmas 4 subpastas, com 2 arquivos em 01 e 5 em 02.
- O índice continua listando 19 arquivos, na mesma ordem e com os mesmos papéis.
- As quatro suítes citadas não exigem o stub, não citam o redirect e verificam a ausência da raiz legada.
- As asserções negativas contra os nomes antigos de pasta e de arquivo continuam ativas, inclusive as duas que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest`.
- `mvn -B clean test`, `mvn -B clean install` e `mvn -B test -Deda.verify.installed.jar=true` terminam sem falhas.
- `README.md`, `pom.xml`, o código de produção e os 19 arquivos do procedimento permanecem inalterados.

6. Escopo
- Incluído: exclusão do arquivo do redirect legado; exclusão das pastas `utils/` e `01-entrada-inicializacao/` quando ficarem vazias; atualização das quatro suítes citadas; verificação da ausência da raiz legada na fonte, em `target/classes` e no JAR instalado em modo opt-in; execução da bateria final de comandos.
- Fora de escopo: criar qualquer redirect substituto; renomear ou editar os 19 arquivos do procedimento; alterar `README.md`, `pom.xml` e código de produção; reescrever specs existentes em `specs/` e `specs/_archive/`; editar `target/` ou `graphify-out/` à mão; alterar regras de formação do contrato, catálogo, templates ou o índice além da contagem já vigente.
- Premissas: a raiz `llm-maven-flags-inference/` já é a única raiz operacional; os 19 arquivos atuais são suficientes sem o redirect; a quebra de prompts antigos é aceita como consequência intencional; as suítes já possuem padrão de asserção negativa contra nomes antigos; o modo opt-in do JAR continua sendo ativado pela propriedade `eda.verify.installed.jar=true`.

7. Faseamento
Diretriz de modelagem da especificação (não é um requisito do produto):
- Estruture a especificação em 3 fases ordenadas.
- Cada fase deve virar uma user story independente, com título no formato "User Story N - Fase N — <nome> (Priority: PN)", preservando o prefixo padrão do template.
- Não crie uma seção "Fases" fora do template; a fase é a própria user story.
- Cada fase deve ser implementável, testável e demonstrável isoladamente, sem depender de fases futuras.
- A Fase 1 é o MVP: a menor fatia que entrega valor de ponta a ponta.
- As fases seguintes são incrementos coesos; não repita o escopo de fases anteriores.
- Cada fase declara: objetivo, o que entra, o que fica para a fase seguinte, resultado mensurável e critérios de aceite próprios.
- Se uma fase não couber em uma execução delimitada do implement, subdivida.
- Preserve os nomes e a ordem das fases na especificação gerada.

Guardrails de nomenclatura (obrigatórios):
- Mantenha o prefixo "User Story N -".
- Inclua "Fase N — <nome>" ou "Fase única — <nome>" no título.
- Em inglês, use "Phase N — <nome>"; para demanda atômica, use "Phase 1 — <nome>".
- Exemplo: ### User Story 1 - Fase 1 — Cadastro (Priority: P1)
- Exemplo de fase única: ### User Story 1 - Fase única — Cadastro (Priority: P1)
- O número da fase, o da user story e a prioridade devem coincidir: Fase 1 → User Story 1 → P1.
- Use "Fase" em português e "Phase" em inglês; não misture.
- Nunca omita Fase/Phase do título.
- Não coloque o marcador apenas no corpo da user story.

Conteúdo de cada fase (a fase é a própria user story; não crie uma seção "Fases"):

- Fase 1 — Remoção do redirect e prova de ausência na árvore.
  - Objetivo: apagar o redirect legado e as pastas vazias, deixando o procedimento com 19 arquivos e o build verde.
  - Entra: exclusão de `src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md`; exclusão de `utils/` e de `01-entrada-inicializacao/` quando vazias; nas quatro suítes, substituição da asserção que exige o stub por asserção de ausência da raiz legada em `src/main/resources` e em `target/classes`; remoção das asserções que dependem do conteúdo do redirect para provar a árvore.
  - Fica para a fase seguinte: a purga das citações textuais residuais ao redirect nas suítes (cabeçalhos, nomes de variáveis, mensagens e listas) e a guarda no JAR instalado.
  - Resultado mensurável: 0 arquivos sob `utils/`; 19 arquivos, 13 Markdown e 6 JSON em 4 subpastas, com 2 em `01-inicializacao` e 5 em `02-procedimento-do-agente`; índice com 19 linhas; `mvn -B clean test` verde.
  - Aceite: o caminho `utils/` ausente em `src/main/resources` e em `target/classes`; nenhuma suíte exige o stub para passar; contagens 19/13/6/4 preservadas; nenhum redirect substituto criado.

- Fase 2 — Nenhuma referência ao redirect nas suítes.
  - Objetivo: remover toda menção ao redirect nas quatro suítes citadas, de modo que a única postura seja a de ausência.
  - Entra: purga de comentários de cabeçalho, variáveis, mensagens de saída, listas de arquivos e textos auxiliares que citem o redirect ou o stub; manutenção das asserções negativas contra os nomes antigos de pasta e de arquivo, inclusive as duas que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest`; ajuste de nomes de verificações para descrever ausência, não existência.
  - Fica para a fase seguinte: a verificação do JAR instalado em modo opt-in e o fechamento com a bateria completa de comandos.
  - Resultado mensurável: 0 ocorrências do caminho legado e 0 exigências de stub nas quatro suítes; as asserções negativas de nomes antigos seguem presentes e ativas; `mvn -B clean test` verde.
  - Aceite: leitura das quatro suítes sem qualquer referência ao redirect, inclusive nos cabeçalhos; ausência da raiz legada verificada nas duas árvores; nomes antigos de pasta e arquivo ainda proibidos; nenhum outro arquivo do projeto alterado.

- Fase 3 — Ausência no JAR instalado e verificação final.
  - Objetivo: provar que o artefato instalado não carrega a raiz legada e fechar a feature com a bateria completa de comandos.
  - Entra: no modo opt-in, verificação de 0 entradas `utils/` no JAR instalado e dos 19 arquivos do procedimento com o ponto de entrada novo; execução de `mvn -B clean test`, `mvn -B clean install` e `mvn -B test -Deda.verify.installed.jar=true`; conferência final de 19 arquivos, índice com 19 linhas, zero ocorrências do caminho legado em `src/`, `README.md` e `pom.xml`, exceto as próprias guardas anti-drift, e nenhuma alteração em `README.md`, `pom.xml`, código de produção ou nos 19 arquivos.
  - Fica para a fase seguinte: não há fase seguinte; esta é a fase de fechamento.
  - Resultado mensurável: 0 entradas `utils/` no JAR; 19 de 19 arquivos presentes no artefato; três comandos verdes; 0 ocorrências do caminho legado fora das guardas.
  - Aceite: as quatro suítes passam nos três comandos; o JAR instalado não contém a raiz legada; os 19 arquivos e o índice permanecem íntegros; nenhum arquivo fora do escopo foi tocado; nenhuma spec em `specs/` ou `specs/_archive/` foi reescrita.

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
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo. | Seções 2 e 4 |
| JAR | Arquivo compactado que reúne o archetype e os recursos que viajam com ele. | Seções 2, 5 e 7 |
| Procedimento empacotado | Conjunto de 19 arquivos de instrução que o agente lê de dentro do JAR. | Seções 1, 2 e 7 |
| Redirect legado | Arquivo-ponte mantido no caminho antigo só para apontar para o destino novo. | Seções 1, 2, 5 e 7 |
| Stub | Arquivo mínimo que não tem regra própria e só aponta para outro arquivo. | Seções 1, 2, 5 e 7 |
| Raiz legada | Caminho antigo `utils/` que deixou de ser a raiz do procedimento. | Seções 1, 2, 5 e 7 |
| Árvore-fonte | Conjunto de arquivos do projeto em `src/`, antes de qualquer build. | Seções 2, 5 e 7 |
| `target/classes` | Pasta de saída do build, onde os recursos copiados ficam prontos para o JAR. | Seções 2, 5 e 7 |
| Suíte de verificação | Script de checagem automática que falha o build quando uma regra é violada. | Seções 2, 5 e 7 |
| Anti-drift | Guarda automática que impede o retorno de nomes ou caminhos antigos. | Seções 2, 5 e 7 |
| Opt-in | Modo que só é ativado quando alguém pede explicitamente, como `-Deda.verify.installed.jar=true`. | Seções 2, 5 e 7 |
| Índice | Documento que lista os 19 arquivos, sua ordem de leitura e o papel de cada um. | Seções 2, 5 e 7 |
| Markdown | Formato de texto simples com marcações leves, usado nos documentos do procedimento. | Seções 1, 2 e 7 |

Metadiretrizes para o Specify (não são requisitos do produto):
- Este texto é a descrição da feature; produza a especificação a partir dele.
- Foque em WHAT e WHY; não detalhe stack, frameworks, APIs ou estrutura de código. Se a demanda citar stack, preserve apenas como restrição declarada.
- Requisitos funcionais testáveis; critérios de sucesso mensuráveis e agnósticos de tecnologia.
- Máximo de 3 marcadores [NEEDS CLARIFICATION], apenas para decisões críticas.
- Registre premissas e não amplie o escopo.
- Preserve nomes, números e restrições citados na demanda.
- Use o contexto do produto apenas para WHAT/WHY e compatibilidade.
- Não copie stack, frameworks, APIs, schemas ou estrutura de código.
- Não copie requisitos de outras features; use o contexto para termos, papéis e compatibilidade.
- Não transforme a spec em inventário retroativo do sistema.
- Preserve os limites de compatibilidade citados.
- Aplique os guardrails de nomenclatura; a lógica de faseamento depende de Fase/Phase no título.
