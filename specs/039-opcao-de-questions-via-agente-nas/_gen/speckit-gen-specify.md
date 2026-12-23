/speckit.specify

1. Demanda
Hoje, as flags (opções que ligam ou desligam uma capacidade do projeto gerado) gerenciadas pelo pré-processamento (conjunto de etapas de leitura e preparação antes da geração) são acionadas e manejadas por um prompt (texto de instrução entregue ao agente de código — programa que lê o procedimento e executa a geração) fornecido ao agente. O arquivo README.md (arquivo de documentação do projeto) tem o tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” com um prompt de uso comum; nesse prompt, o item 6 se chama “OPÇÕES DO ARCHETYPE” (archetype: molde que gera um projeto de aplicação a partir de um comando) e lista as opções do archetype (escolhas que podem tirar o archetype do padrão: `[X]` desvia e vazio aplica o default — valor padrão do catálogo, ou seja, o que vale quando a opção fica vazia). Hoje o sistema do agente lê esse prompt e, com base no que está nele, infere as opções do archetype para o pré-processamento.

A ideia desta demanda é criar uma segunda opção para esse tópico 6. Nessa segunda opção, em vez de transcrever as opções do archetype no prompt fornecido ao agente, o agente interage com o usuário pelo seu sistema padrão de questões (ferramenta de questões: recurso nativo do agente para fazer perguntas com opções ao usuário), perguntando cada uma dessas opções. Com isso, o tópico ganha a renumeração de todos os itens: o primeiro item passa a ser “Tipos de prompt”, com dois tipos — o primeiro tipo é o prompt para o agente com as opções do archetype transcritas e o segundo tipo é o prompt para o agente com as opções do archetype perguntadas pelo agente com interação ao usuário — e o segundo item e os restantes, que já existem, seguem a numeração subsequente. Dessa forma, há duas opções de interação previstas na documentação (README.md): uma com as opções do archetype transcritas no prompt do agente e outra com um prompt mais curto e enxuto, que garanta que o próprio agente, de forma determinística (que gera sempre o mesmo resultado para a mesma entrada; por exemplo, a mesma sequência de respostas produz o mesmo texto de opções) o máximo possível, indague o usuário sobre as opções do archetype.

Essa segunda opção deve mexer o mínimo possível no sistema atual, evitando disrupções no código ou na estrutura. A sugestão é a criação velada (sem exibição automática ao usuário) de uma transcrição das opções do archetype logo após o momento em que o usuário responde todos os questionamentos, em um segundo fragmento de prompt (parte de um prompt que pode ser somada a outra parte): o primeiro fragmento reúne todos os itens do prompt ao agente que existem hoje, exceto o item 6 de opções do archetype; o segundo fragmento, velado, reúne o item de opções do archetype montado com as questões que o agente de código indaga ao usuário; e a soma dos dois fragmentos é o que se fornece ao sistema de pré-processamento. Assim, continua-se tendo as opções do archetype transcritas, agora em um segundo fragmento que se soma ao primeiro, praticamente igual ao que existe hoje.

Esclarecimentos da demanda (preenchidos pelo usuário):
- De onde o agente obtém a lista de opções do archetype para perguntar ao usuário?: Do prompt atual (item 6).
- Se a ferramenta de perguntas não estiver disponível, o que o agente faz?: Pergunta em texto no chat como fallback (caminho alternativo; por exemplo, imprimir as perguntas no chat quando o recurso principal não está disponível); o sistema de questões do agente é prioridade e o agente deve ser o mais determinístico possível ao usá-lo, sendo a pergunta em texto no chat apenas o fallback para quando o sistema de questões do agente não estiver disponível.
- Se o usuário não responder ou der resposta inválida, o que fazer?: Usar valor padrão; quando a resposta estiver fora do padrão esperado da questão, a pergunta deve ser refeita ao usuário.
- O usuário deve ver o fragmento velado montado antes de seguir?: O usuário deve receber a opção de ver o fragmento velado se tiver interesse; se quiser, ele deve ter essa opção.
- O usuário pode digitar resposta livre fora das opções oferecidas?: Somente quando a opção permitir; fora do padrão daquilo que deve ser respondido na questão, a questão deve ser refeita ao usuário; o usuário fica restrito às opções apresentadas e só deixa de ser parametrizado por essa restrição quando a opção permitir.
- Como garantir que o agente pergunte todas as opções do archetype?: Conferência final (revisão de pendências antes de montar o fragmento; por exemplo, confirmar que todas as opções do archetype foram perguntadas e respondidas).

2. Contexto do produto e compatibilidade (detectado)
- Produto/domínio: Eda Archetype — archetype do tipo Maven (ferramenta que compila o projeto e executa a geração) que gera projetos de aplicação a partir de flags e de um contrato (descrição em texto estruturado dos dados que o projeto entrega; por exemplo, nome e preço de um produto); leva dentro do JAR (arquivo empacotado que reúne o artefato e seus recursos) um procedimento empacotado (conjunto de instruções lido pelo agente de código) de pré-processamento que orienta a inferência (dedução automática dos valores a partir do texto da demanda) de flags e de contrato.
- Usuários e papéis: operador (pessoa que fornece o prompt e a spec — especificação da entrega — ao agente); mantenedor do archetype (quem mantém o README.md, o prompt e o procedimento); agente de código (programa que lê o prompt e executa o procedimento; por exemplo, o OpenCode, ambiente citado no nome do tópico do README.md).
- Funcionalidades existentes relevantes: tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” no README.md com o prompt em itens 0 a 8; item 6 “OPÇÕES DO ARCHETYPE” com subitens de testabilidade, externalização de propriedades, build (processo de compilar, testar e empacotar o artefato) e formato, Git (sistema que guarda o histórico de versões do projeto) e metadados, usando `[X]` para desvio e vazio para o default; procedimento de pré-processamento empacotado com 54 arquivos; catálogo (lista das flags com seus valores padrão) com 29 flags; switch (chave de liga e desliga) de auditoria `relatorio_etapas` no prompt inicial.
- Termos e glossário: prompt, opções do archetype, item 6 “OPÇÕES DO ARCHETYPE”, fragmento velado, primeiro fragmento, segundo fragmento, pré-processamento, flag, default, fallback, ferramenta de questões, conferência final, determinístico.
- Regras e restrições: mexer o mínimo possível no sistema atual; prever as duas opções de interação no README.md; somar os dois fragmentos para fornecer ao pré-processamento o mesmo conteúdo de opções de hoje; a Constitution (conjunto de princípios do projeto) exige capacidade opcional controlada por flag, convenção fixa de nomes para artefatos de extensão e validação de reinstalação limpa antes de culpar o código; o README.md é documentação, não fonte de execução do procedimento.
- Limites de compatibilidade: o bloco de opções do archetype (item 7 do Tipo 1; fonte canônica no JAR: seção 9 de `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`) é o canal das flags que o corpo do prompt não determina; o procedimento continua vindo do JAR; o comportamento do pré-processamento, do processamento (etapa em que o Maven gera o projeto) e do pós-processamento (etapa que ajusta pastas e arquivos depois da geração) não pode mudar; não criar flag nova no catálogo.
- Precedentes de sucesso e aceite: as entregas 034 (fragmentação dos prompts de inferência), 036 (reorganização das subpastas do procedimento) e 037 (auditoria dos selos e etapas do pré-processamento) preservaram o resultado da geração; o aceite compara o resultado antes e depois em cenários de geração; o tópico do prompt traz “O que esperar” e o Sanity Check (verificação automatizada de ponta a ponta do repositório).
- Non-goals e premissas: fora de escopo mudar o pré-processamento, o catálogo de flags, a geração ou o pós-processamento; premissa de que o primeiro fragmento é o prompt atual sem o bloco de opções do archetype (item 7 do Tipo 1), o segundo fragmento reproduz o bloco de opções com as respostas e a soma equivale ao prompt atual.
- Fontes: `README.md`; `.specify/memory/constitution.md`; `specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/spec.md`; `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/spec.md`; `specs/037-auditoria-das-03-fases-de-processamento/spec.md`.
- Lacunas: não identificado no contexto do produto. Pendências da demanda: contradição entre esclarecimentos sobre resposta inválida — um esclarecimento indica usar valor padrão e outro manda refazer a pergunta quando a resposta estiver fora do padrão esperado.

3. Objetivo e valor
Para o operador e o mantenedor do archetype: oferecer duas formas de conduzir o agente — uma com as opções do archetype transcritas no prompt e outra com um prompt curto e enxuto em que o agente pergunta cada opção ao usuário. O valor é reduzir o tamanho do prompt, tornar a coleta das opções guiada e determinística o máximo possível e preservar, sem disrupção, o mesmo conteúdo de opções que o pré-processamento recebe hoje.

4. Atores
- Operador: escolhe o tipo de prompt, responde às perguntas do agente (ou deixa sem resposta), pode pedir para ver o fragmento velado e confirma o resultado.
- Agente de código: lê o tipo de prompt escolhido, pergunta cada opção do archetype, refaz a pergunta quando a resposta está fora do padrão esperado (salvo quando a opção permite resposta livre), aplica o valor padrão quando não há resposta, faz a conferência final, monta o segundo fragmento velado e soma os dois fragmentos para o pré-processamento.
- Mantenedor do archetype: mantém o README.md com o item 1 “Tipos de prompt”, os dois tipos, a renumeração dos itens e o prompt curto do tipo interativo.
- Pré-processamento: recebe o prompt somado (primeiro e segundo fragmentos) com o mesmo conteúdo de opções que receberia no tipo com opções transcritas.

5. Resultado esperado
- O tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” no README.md passa a ter o item 1 “Tipos de prompt” com dois subtipos: 1.1 com as opções do archetype transcritas no prompt e 1.2 com as opções do archetype perguntadas pelo agente com interação ao usuário; os demais itens são renumerados na sequência.
- O tipo 1 mantém o prompt com as opções do archetype transcritas, igual ao que existe hoje.
- O tipo 2 apresenta um prompt mais curto e enxuto, sem transcrever as opções do archetype.
- No tipo 2, o agente obtém a lista de opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), pergunta cada opção ao usuário com prioridade para a ferramenta de questões do agente e usa pergunta em texto no chat como fallback.
- Resposta fora do padrão esperado é refeita, salvo quando a opção permitir resposta livre; sem resposta, aplica-se o valor padrão.
- Ao final da coleta, o agente faz a conferência final de todas as opções, monta o segundo fragmento velado no formato do item de opções do archetype e soma o primeiro fragmento (prompt atual sem o bloco de opções do archetype, item 7 do Tipo 1) ao segundo fragmento; o usuário tem a opção de ver o fragmento velado se tiver interesse.
- O pré-processamento recebe o mesmo conteúdo de opções que receberia no tipo 1, com a menor alteração possível no código e na estrutura.

6. Escopo
- Incluído: a segunda opção para o tópico 6 de opções do archetype; a renumeração dos itens do tópico com o item 1 “Tipos de prompt” e os dois tipos; a documentação das duas opções de interação no README.md; o prompt curto do tipo 2; a coleta interativa de cada opção do archetype; o fallback de pergunta em texto no chat; a repetição de resposta fora do padrão; o valor padrão para resposta ausente; a conferência final; a montagem do segundo fragmento velado após todas as respostas; a opção de o usuário ver o fragmento velado; a soma do primeiro e do segundo fragmentos como entrada do pré-processamento.
- Fora de escopo: alterar o comportamento do pré-processamento, do processamento ou do pós-processamento; mudar o catálogo de flags ou criar flag nova; mudar o comportamento de geração; substituir o tipo 1; alterar o procedimento empacotado no JAR; refatorar o sistema além do necessário para as duas opções.
- Premissas: a lista de opções perguntadas vem da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1); o primeiro fragmento é o prompt atual sem o bloco de opções do archetype (item 7 do Tipo 1); o segundo fragmento reproduz o item de opções do archetype com as respostas; a soma dos dois fragmentos é o que o pré-processamento recebe; os dois tipos de prompt coexistem e o tipo 1 permanece como hoje; o README.md é o local da documentação das duas opções.

7. Faseamento
Termos desta seção: Fase (etapa fechada da entrega, com resultado próprio), user story (descrição curta de uma necessidade do usuário), prioridade PN (ordem de importância da história, em que P1 é a mais alta) e MVP (Minimum Viable Product, menor parte que já entrega utilidade completa).

Diretriz de modelagem da especificação (não é um requisito do produto):
- Estruture a especificação em 5 fases ordenadas.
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
- Fase 1 — Tipos de prompt e renumeração no README.md
  - Objetivo: documentar no tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” do README.md o item 1 “Tipos de prompt” com os dois tipos e renumerar os itens seguintes, mantendo o tipo 1 (opções do archetype transcritas no prompt) igual ao que existe hoje.
  - Entra: o item 1 “Tipos de prompt” com o subtipo 1.1 (prompt para o agente com as opções do archetype transcritas no prompt) e o subtipo 1.2 (prompt para o agente com as opções do archetype perguntadas pelo agente com interação ao usuário); a renumeração de todos os itens do tópico; a documentação das duas opções de interação no README.md; o texto do tipo 1 preservado com as opções transcritas.
  - Fica para a fase seguinte: o texto do prompt curto do tipo 2 e a lista de opções que o agente deve perguntar.
  - Resultado mensurável: 100% dos itens do tópico renumerados sem lacuna; 2 tipos de prompt documentados; 0 alteração de conteúdo no tipo 1; 100% das opções do archetype ainda presentes no tipo 1.
  - Aceite: o README.md mostra o item 1 com os dois tipos e os itens seguintes renumerados; o tipo 1 contém as opções do archetype transcritas; as duas opções de interação estão descritas na documentação.
- Fase 2 — Prompt curto do tipo interativo e origem da lista de opções
  - Objetivo: montar o prompt curto do tipo 2 (primeiro fragmento) com os itens do prompt atual exceto o item de opções do archetype transcrito, obtendo a lista de opções a perguntar a partir da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1).
  - Entra: o primeiro fragmento com todos os itens do prompt atual, exceto o bloco “OPÇÕES DO ARCHETYPE” (item 7 do Tipo 1); o prompt curto e enxuto do tipo 2; a origem da lista de opções na fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), com cada opção, seu valor padrão e as opções que permitem resposta livre; a indicação de que o tipo 2 não transcreve as opções do archetype.
  - Fica para a fase seguinte: a interação do agente com o usuário para perguntar cada opção.
  - Resultado mensurável: 0 item de opções do archetype transcrito no primeiro fragmento; 100% das opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1) na lista de perguntas do agente; o tipo 2 mais curto que o tipo 1.
  - Aceite: o tipo 2 lê a lista de opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1); nenhuma opção do archetype fica fora da lista; o texto do tipo 2 não contém a transcrição das opções.
- Fase 3 — Coleta interativa das opções do archetype
  - Objetivo: fazer o agente perguntar ao usuário cada opção do archetype, com prioridade para a ferramenta de questões e texto no chat só como fallback, refazendo resposta fora do padrão e usando valor padrão quando não houver resposta.
  - Entra: a pergunta de cada opção do archetype pelo agente, com prioridade para o sistema padrão de questões do agente e busca do máximo de determinismo; o fallback de pergunta em texto no chat quando a ferramenta de questões não estiver disponível; a restrição do usuário às opções apresentadas, com resposta livre somente quando a opção permitir; a repetição da pergunta quando a resposta estiver fora do padrão esperado; o uso do valor padrão quando não houver resposta.
  - Fica para a fase seguinte: montar o segundo fragmento velado com as respostas e somá-lo ao primeiro fragmento.
  - Resultado mensurável: 100% das opções do archetype perguntadas; 0 opção pulada; 100% das respostas fora do padrão refeitas, exceto nas opções que permitem resposta livre; 100% das opções sem resposta preenchidas com o valor padrão; ferramenta de questões usada em 100% dos casos em que está disponível.
  - Aceite: o agente pergunta todas as opções do archetype; cada pergunta oferece as opções previstas; a ferramenta de questões é a via principal; a pergunta em texto no chat só aparece como fallback; respostas fora do padrão são refeitas e ausências usam o valor padrão.
- Fase 4 — Segundo fragmento velado e soma dos dois fragmentos
  - Objetivo: depois que o usuário responde todos os questionamentos, montar o segundo fragmento velado com o item de opções do archetype preenchido pelas respostas e somá-lo ao primeiro fragmento para entregar ao pré-processamento.
  - Entra: a montagem do segundo fragmento velado com o item de opções do archetype no formato equivalente ao do item 7 do Tipo 1 (fonte canônica no JAR: seção 9 de `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`), com as respostas dadas e os valores padrão; o caráter velado, sem exibição automática ao usuário; a opção de o usuário ver o fragmento velado quando tiver interesse; a soma do primeiro fragmento com o segundo fragmento como entrada do pré-processamento; a equivalência do conteúdo de opções ao que o tipo 1 entrega hoje.
  - Fica para a fase seguinte: a conferência final de todas as opções antes da montagem e a prova de não disrupção no fluxo atual.
  - Resultado mensurável: 1 segundo fragmento montado por ciclo após todas as respostas; 100% das opções do archetype representadas no segundo fragmento; o usuário tem a opção de ver o fragmento velado; o conteúdo somado é equivalente ao prompt atual com o bloco de opções transcrito (item 7 do Tipo 1).
  - Aceite: o segundo fragmento reproduz o item de opções do archetype com as respostas; a soma dos dois fragmentos alimenta o pré-processamento como hoje; o usuário pode ver o fragmento velado se pedir.
- Fase 5 — Conferência final e prova de não disrupção
  - Objetivo: fazer a conferência final de todas as opções antes de montar o fragmento e comprovar que a soma dos fragmentos não altera o comportamento atual, com mudança mínima no sistema.
  - Entra: a conferência final, ao final da coleta, para confirmar que todas as opções do archetype foram perguntadas e respondidas antes de montar o segundo fragmento; a demonstração ponta a ponta do tipo 1 e do tipo 2; a mudança mínima no código e na estrutura; a preservação do comportamento do pré-processamento, do processamento e do pós-processamento; a documentação das duas opções no README.md.
  - Fica para a fase seguinte: não há fase seguinte; esta é a última fase.
  - Resultado mensurável: 100% das opções conferidas na conferência final antes da montagem; 0 opção sem resposta na conferência; 100% dos cenários atuais continuando a passar; 0 alteração no comportamento do pré-processamento, do processamento e do pós-processamento; 2 opções de interação documentadas e demonstráveis.
  - Aceite: a conferência final acontece antes de montar o fragmento; o tipo 1 e o tipo 2 são demonstráveis; o fluxo atual não sofre disrupção; a mudança fica restrita ao necessário.

A spec criada pelo `/speckit.specify` preenche `User Scenarios & Testing`, `Requirements`, `Success Criteria` e `Assumptions`; não omita `Assumptions`.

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
| Flag | Opção que liga ou desliga uma capacidade do projeto gerado. | Demanda |
| Pré-processamento | Conjunto de etapas de leitura e preparação antes da geração. | Demanda |
| Prompt | Texto de instrução entregue ao agente de código. | Demanda |
| Agente de código | Programa que lê o procedimento e executa a geração. | Demanda |
| README.md | Arquivo de documentação do projeto. | Demanda |
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Demanda |
| Opções do archetype | Escolhas que podem tirar o archetype do padrão: `[X]` desvia e vazio aplica o default. | Demanda |
| Default | Valor padrão do catálogo: o que vale quando a opção fica vazia. | Demanda |
| Ferramenta de questões | Recurso nativo do agente para fazer perguntas com opções ao usuário. | Demanda |
| Determinístico | Que gera sempre o mesmo resultado para a mesma entrada. | Demanda |
| Fragmento de prompt | Parte de um prompt que pode ser somada a outra parte. | Demanda |
| Velado | Sem exibição automática ao usuário. | Demanda |
| Primeiro fragmento | Prompt atual sem o bloco de opções do archetype (item 7 do Tipo 1). | Demanda |
| Segundo fragmento | Trecho velado com o item de opções do archetype montado a partir das perguntas e respostas. | Demanda |
| Fallback | Caminho alternativo usado quando o principal não está disponível. | Demanda |
| Conferência final | Revisão de pendências antes de montar o fragmento. | Demanda |
| Maven | Ferramenta que compila o projeto e executa a geração. | Contexto do produto |
| Contrato | Descrição em texto estruturado dos dados que o projeto entrega. | Contexto do produto |
| JAR | Arquivo empacotado que reúne o artefato e seus recursos. | Contexto do produto |
| Procedimento empacotado | Conjunto de instruções lido pelo agente de código. | Contexto do produto |
| Inferência | Dedução automática dos valores a partir do texto da demanda. | Contexto do produto |
| Spec | Especificação da entrega. | Contexto do produto |
| OpenCode | Ambiente do agente de código citado no nome do tópico do README.md. | Contexto do produto |
| Catálogo | Lista das flags com seus valores padrão. | Contexto do produto |
| Constitution | Conjunto de princípios do projeto. | Contexto do produto |
| Processamento | Etapa em que o Maven gera o projeto. | Contexto do produto |
| Pós-processamento | Etapa que ajusta pastas e arquivos depois da geração. | Contexto do produto |
| Sanity Check | Verificação automatizada de ponta a ponta do repositório. | Contexto do produto |
| Build | Processo de compilar, testar e empacotar o artefato. | Contexto do produto |
| Git | Sistema que guarda o histórico de versões do projeto. | Contexto do produto |
| Switch | Chave de liga e desliga. | Contexto do produto |
| Fase | Etapa fechada da entrega, com resultado próprio. | Faseamento |
| User story | Descrição curta de uma necessidade do usuário. | Faseamento |
| Prioridade PN | Ordem de importância da história, em que P1 é a mais alta. | Faseamento |
| MVP | Minimum Viable Product; menor parte que já entrega utilidade completa. | Faseamento |
| Specify | Comando que cria a especificação da feature a partir deste texto. | Fechamento |
| Marcador [NEEDS CLARIFICATION] | Marca em inglês que pede esclarecimento sobre uma decisão crítica. | Metadiretrizes |
| GIT_BRANCH_NAME | Parâmetro que fixa o nome da branch da feature. | Metadiretrizes |
| SPECIFY_FEATURE_DIRECTORY | Parâmetro que fixa a pasta da spec da feature. | Metadiretrizes |
| Branch | Ramo do git que reúne as mudanças de uma entrega. | Metadiretrizes |
| Worktree | Cópia de trabalho separada do mesmo repositório git. | Metadiretrizes |
| spec.md | Arquivo da especificação dentro da pasta da feature. | Metadiretrizes |
| Hook | Gancho automático executado antes de um comando. | Metadiretrizes |
| before_specify | Hook executado antes do comando de especificação. | Metadiretrizes |
| gitk | Janela gráfica do git para visualizar branches. | Metadiretrizes |

Metadiretrizes para o Specify (não são requisitos do produto):
- Identidade da feature (não é um requisito do produto): o usuário forneceu explicitamente `GIT_BRANCH_NAME: 039-opcao-de-questions-via-agente-nas` e `SPECIFY_FEATURE_DIRECTORY: specs/039-opcao-de-questions-via-agente-nas`; use exatamente esses valores e não gere short name nem numeração próprios.
- Este texto é a descrição da feature; produza a especificação a partir dele.
- Foque em WHAT e WHY; não detalhe stack, frameworks, APIs ou estrutura de código. Se a demanda citar stack, preserve apenas como restrição declarada.
- Requisitos funcionais testáveis; critérios de sucesso mensuráveis e agnósticos de tecnologia.
- Máximo de 3 marcadores [NEEDS CLARIFICATION], apenas para decisões críticas.
- Registre premissas e não amplie o escopo.
- Preserve nomes, números e restrições citados na demanda.
- Use os esclarecimentos da seção 1 como parte da demanda; não os ignore nem os trate como requisitos de outra feature.
- Use o contexto do produto apenas para WHAT/WHY e compatibilidade.
- Não copie stack, frameworks, APIs, schemas ou estrutura de código.
- Não copie requisitos de outras features; use o contexto para termos, papéis e compatibilidade.
- Não transforme a spec em inventário retroativo do sistema.
- Preserve os limites de compatibilidade citados.
- Aplique os guardrails de nomenclatura; a lógica de faseamento depende de Fase/Phase no título.
- Ação obrigatória pós-hook before_specify (não é requisito do produto e NÃO deve ser copiada para spec.md): assim que o hook `before_specify` (`speckit.git.feature`) criar a branch e fizer o checkout nela, antes de escrever `spec.md`, execute nesta ordem: (1) confirme a pós-condição por git: `git -C "C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261222-141830" rev-parse --is-inside-work-tree` deve retornar `true` e `git -C "C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261222-141830" symbolic-ref -q --short HEAD` deve retornar exatamente `039-opcao-de-questions-via-agente-nas`; se falhar, o nome divergir ou o HEAD estiver destacado, não ofereça e siga; (2) verifique se o gitk existe com `Get-Command gitk -ErrorAction SilentlyContinue`; se ausente, não ofereça e siga em silêncio; (3) com gitk disponível, chame a ferramenta `question` uma única vez com header `Visualizar branch`, pergunta `Abrir o gitk --all agora para visualizar a branch 039-opcao-de-questions-via-agente-nas nesta worktree?` e opções `Abrir gitk --all` (abre a janela no repositório da worktree e segue para a spec) e `Continuar sem abrir` (segue para a spec sem abrir a janela); se a ferramenta `question` não existir ou falhar, imprima o bloco `━━━ PERGUNTA · VISUALIZAR BRANCH ━━━`, com a pergunta e as opções `[1]` e `[2]` descritas, encerre o turno e retome conforme a resposta; não repita a oferta; (4) se a resposta for `Abrir gitk --all`, execute `Start-Process -FilePath "gitk" -ArgumentList "--all" -WorkingDirectory "C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261222-141830"` sem `-Wait` e siga para a spec sem esperar a janela fechar; se a abertura falhar, imprima o bloco `━━━ AVISO · GITK NÃO ABRIU ━━━` com o motivo e siga; (5) em qualquer outro caso, siga para a spec sem abrir o gitk.
