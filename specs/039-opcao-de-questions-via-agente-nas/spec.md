# Feature Specification: Segunda Opção de Prompt com Opções do Archetype Perguntadas pelo Agente

**Feature Branch**: `039-opcao-de-questions-via-agente-nas`

**Created**: 2026-12-22

**Status**: Draft

**Input**: User description: "Criar uma segunda opção para o tópico de opções do archetype do prompt de manejo do agente no README.md: em vez de transcrever as opções do archetype no prompt, o agente pergunta cada opção ao usuário pelo seu sistema padrão de questões e monta, de forma velada, um segundo fragmento de prompt com o item de opções do archetype, somado ao primeiro fragmento (prompt atual sem o item 6) e fornecido ao pré-processamento, com o mínimo de alteração no sistema e as duas opções documentadas."

## Contexto e Problema

- O Eda Archetype é um archetype (molde que gera um projeto de aplicação a partir de um comando) do tipo Maven (ferramenta que compila o projeto e executa a geração) que gera projetos de aplicação a partir de flags (opções que ligam ou desligam uma capacidade do projeto gerado) e de um contrato (descrição em texto estruturado dos dados que o projeto entrega; por exemplo, nome e preço de um produto). Ele leva dentro do JAR (arquivo empacotado que reúne o artefato e seus recursos) um procedimento empacotado (conjunto de instruções lido pelo agente de código — programa que lê o procedimento e executa a geração) de pré-processamento (conjunto de etapas de leitura e preparação antes da geração) que orienta a inferência (dedução automática dos valores a partir do texto da demanda) de flags e de contrato.
- Papéis: operador (pessoa que fornece o prompt e a spec — especificação da entrega — ao agente); mantenedor do archetype (quem mantém o README.md — arquivo de documentação do projeto —, o prompt e o procedimento); agente de código, por exemplo o OpenCode (ambiente citado no nome do tópico do README.md); o pré-processamento recebe o prompt e aplica as etapas de leitura e preparação.
- O README.md tem o tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” com um prompt (texto de instrução entregue ao agente de código) de uso comum; nesse prompt, o item 6 se chama “OPÇÕES DO ARCHETYPE” (escolhas que podem tirar o archetype do padrão: marcar `[X]` desvia e vazio aplica o default — valor padrão do catálogo, ou seja, o que vale quando a opção fica vazia) e lista as opções do archetype. O prompt está em itens 0 a 8; o item 6 tem subitens de testabilidade, externalização de propriedades, build (processo de compilar, testar e empacotar o artefato) e formato, Git (sistema que guarda o histórico de versões do projeto) e metadados. O catálogo (lista das flags com seus valores padrão) tem 29 flags, e o prompt inicial traz o switch (chave de liga e desliga) de auditoria `relatorio_etapas`. Hoje o sistema do agente lê esse prompt e infere as opções do archetype para o pré-processamento.
- O procedimento empacotado de pré-processamento tem 54 arquivos e continua vindo do JAR; o README.md é documentação, não fonte de execução do procedimento.
- A ideia desta demanda é criar uma segunda opção para esse tópico 6. Nessa segunda opção, em vez de transcrever as opções do archetype no prompt fornecido ao agente, o agente interage com o usuário pela ferramenta de questões (recurso nativo do agente para fazer perguntas com opções ao usuário), perguntando cada uma dessas opções. O tópico ganha a renumeração de todos os itens: o primeiro item passa a ser “Tipos de prompt”, com dois tipos — o primeiro com as opções do archetype transcritas no prompt e o segundo com as opções do archetype perguntadas pelo agente com interação ao usuário — e o segundo item e os restantes, que já existem, seguem a numeração subsequente. Assim, há duas opções de interação previstas na documentação (README.md): uma com as opções do archetype transcritas no prompt e outra com um prompt mais curto e enxuto, que garanta que o agente, de forma determinística (que gera sempre o mesmo resultado para a mesma entrada; por exemplo, a mesma sequência de respostas produz o mesmo texto de opções) o máximo possível, indague o usuário sobre as opções do archetype.
- A segunda opção deve mexer o mínimo possível no sistema atual, evitando disrupções no código ou na estrutura. A sugestão é a criação velada (sem exibição automática ao usuário) de uma transcrição das opções do archetype logo após o usuário responder todos os questionamentos, em um segundo fragmento de prompt (parte de um prompt que pode ser somada a outra parte; segundo fragmento: trecho velado com o item de opções do archetype montado a partir das perguntas e respostas): o primeiro fragmento (prompt atual sem o item 6 de opções do archetype) reúne todos os itens do prompt atuais, exceto o item 6; o segundo fragmento, velado, reúne o item de opções do archetype montado com as questões que o agente de código indaga ao usuário; e a soma dos dois fragmentos é o que se fornece ao sistema de pré-processamento. Assim, continua-se tendo as opções do archetype transcritas, agora em um segundo fragmento que se soma ao primeiro, praticamente igual ao que existe hoje.
- Precedentes de sucesso e aceite: as entregas 034 (fragmentação dos prompts de inferência), 036 (reorganização das subpastas do procedimento) e 037 (auditoria dos selos e etapas do pré-processamento) preservaram o resultado da geração; o aceite compara o resultado antes e depois em cenários de geração; o tópico do prompt traz “O que esperar” e o Sanity Check (verificação automatizada de ponta a ponta do repositório).
- Limites de compatibilidade: o bloco de opções do archetype (item 7 do Tipo 1; fonte canônica no JAR: seção 9 de `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`) é o canal das flags que o corpo do prompt não determina; o comportamento do pré-processamento, do processamento (etapa em que o Maven gera o projeto) e do pós-processamento (etapa que ajusta pastas e arquivos depois da geração) não pode mudar; não criar flag nova no catálogo; a Constitution (conjunto de princípios do projeto) exige capacidade opcional controlada por flag, convenção fixa de nomes para artefatos de extensão e validação de reinstalação limpa antes de culpar o código; a mudança fica restrita ao necessário para as duas opções e não altera o procedimento empacotado no JAR.
- O trabalho é organizado em 5 fases (etapas fechadas da entrega, com resultado próprio), descritas nas user stories (descrições curtas de necessidades do usuário) abaixo.

## Clarifications

### Session 2026-12-22

- Q: De onde o agente obtém a lista de opções do archetype para perguntar ao usuário? → A: Do prompt atual (item 6).
- Q: Se a ferramenta de perguntas não estiver disponível, o que o agente faz? → A: Pergunta em texto no chat como fallback (caminho alternativo; por exemplo, imprimir as perguntas no chat quando o recurso principal não está disponível); o sistema de questões do agente é prioridade e o agente deve ser o mais determinístico possível ao usá-lo, sendo a pergunta em texto no chat apenas o fallback para quando o sistema de questões do agente não estiver disponível.
- Q: Se o usuário não responder ou der resposta inválida, o que fazer? → A: Usar valor padrão; quando a resposta estiver fora do padrão esperado da questão, a pergunta deve ser refeita ao usuário.
- Q: O usuário deve ver o fragmento velado montado antes de seguir? → A: O usuário deve receber a opção de ver o fragmento velado se tiver interesse; se quiser, ele deve ter essa opção.
- Q: O usuário pode digitar resposta livre fora das opções oferecidas? → A: Somente quando a opção permitir; fora do padrão daquilo que deve ser respondido na questão, a questão deve ser refeita ao usuário; o usuário fica restrito às opções apresentadas e só deixa de ser parametrizado por essa restrição quando a opção permitir.
- Q: Como garantir que o agente pergunte todas as opções do archetype? → A: Conferência final (revisão de pendências antes de montar o fragmento; por exemplo, confirmar que todas as opções do archetype foram perguntadas e respondidas).
- Q: Ao somar o primeiro e o segundo fragmentos, onde o segundo fragmento (opções do archetype) deve entrar no prompt combinado? → A: No lugar do antigo item 6 (bloco de opções), que após a renumeração é o item 7 (entre o CONTRATO JSON, item 6, e a PASTA DE DESTINO, item 8), mantendo a ordem normativa do prompt.
- Q: Qual regra define quais opções da lista canônica aceitam resposta livre digitada pelo usuário? → A: As opções de preenchimento em texto da lista canônica (porta — número de identificação do serviço na rede; por exemplo, 8080 —, URL — endereço de um recurso na rede; por exemplo, https://github.com/org/repo —, branch — ramo do Git —, descrição e dependências) aceitam resposta livre; as demais ficam restritas às opções oferecidas.
- Q: Como o operador deve receber a opção de ver o fragmento velado depois que ele é montado? → A: Por uma pergunta única após a conferência final; o agente só exibe o fragmento velado se a resposta for sim.
- Q: Como o agente deve validar respostas de texto livre antes de aceitá-las? → A: Pelo padrão do campo da lista canônica (ex.: porta numérica, URL, dependências no formato da lista canônica); valor inválido refaz a pergunta.
- Q: Na renumeração do prompt, o que acontece com o preâmbulo `0. PROCEDIMENTO` e com os itens atuais 1 a 8? → A: O `0. PROCEDIMENTO` permanece 0 (preâmbulo); “1. Tipos de prompt” entra em 1 e os itens atuais 1–8 viram 2–9.
- Q: Depois da renumeração (antigos itens 1–8 viram 2–9), em que posição o segundo fragmento das opções do archetype deve ficar no prompt combinado? → A: No lugar do bloco de opções renumerado (novo item 7, depois do CONTRATO JSON e antes da PASTA DE DESTINO); as referências ao “item 6” passam a nomear o antigo bloco de opções.
- Q: O segundo fragmento velado deve reproduzir o bloco de opções do archetype no mesmo formato do tipo 1, com as marcações e valores resultantes das respostas? → A: Sim; no mesmo formato do tipo 1 (subitens, rótulos, marcações `[X]` e valores padrão do bloco de opções), preenchido com as respostas, de modo que o texto do bloco de opções fique textualmente equivalente ao do tipo 1.
- Q: Quando a conferência final encontrar uma opção do archetype ainda sem resposta, o que o agente deve fazer? → A: Perguntar a opção pendente ao usuário; se continuar sem resposta, aplicar o valor padrão antes de montar o fragmento.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Tipos de prompt e renumeração no README.md (Priority: P1)

Como operador, quero que o tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” no README.md documente o item 1 “Tipos de prompt” com os dois tipos e os itens seguintes renumerados, mantendo o tipo 1 igual ao de hoje, para escolher entre opções transcritas e opções perguntadas pelo agente sem perder o que já existe.

**Why this priority**: é a menor fatia que já entrega valor de ponta a ponta (MVP — Minimum Viable Product, menor parte que já entrega utilidade completa): o operador passa a ver e escolher as duas opções de interação documentadas, e o tipo 1 continua funcionando como hoje.

**Independent Test**: ler o tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” no README.md e conferir que o item 1 tem os dois tipos, que os itens seguintes estão renumerados e que o tipo 1 mantém todas as opções do archetype transcritas.

**Objetivo**: documentar no tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” do README.md o item 1 “Tipos de prompt” com os dois tipos e renumerar os itens seguintes (os atuais 1–8 viram 2–9), mantendo o preâmbulo 0. PROCEDIMENTO em 0 e o tipo 1 (opções do archetype transcritas no prompt) igual ao que existe hoje.

**Entra**:
- o item 1 “Tipos de prompt” com o subtipo 1.1 (prompt para o agente com as opções do archetype transcritas no prompt) e o subtipo 1.2 (prompt para o agente com as opções do archetype perguntadas pelo agente com interação ao usuário);
- a renumeração dos itens atuais 1–8 para 2–9, mantendo o preâmbulo 0. PROCEDIMENTO em 0;
- a documentação das duas opções de interação no README.md;
- o texto do tipo 1 preservado com as opções transcritas.

**Fica para a fase seguinte**: o texto do prompt curto do tipo 2 e a lista de opções que o agente deve perguntar.

**Resultado mensurável**: 100% dos itens do tópico renumerados sem lacuna, com 0. PROCEDIMENTO em 0 e os itens atuais 1–8 em 2–9; 2 tipos de prompt documentados; 0 alteração de conteúdo no tipo 1; 100% das opções do archetype ainda presentes no tipo 1.

**Aceite**: o README.md mostra o item 1 com os dois tipos e os itens seguintes renumerados (atuais 1–8 em 2–9, com 0. PROCEDIMENTO em 0); o tipo 1 contém as opções do archetype transcritas; as duas opções de interação estão descritas na documentação.

**Acceptance Scenarios**:

1. **Given** o tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” no README.md, **When** o leitor procura o primeiro item, **Then** encontra “Tipos de prompt” com os subtipos 1.1 (opções transcritas) e 1.2 (opções perguntadas pelo agente com interação ao usuário).
2. **Given** o tópico com o novo item 1, **When** o leitor percorre os itens seguintes, **Then** o preâmbulo 0. PROCEDIMENTO permanece 0, os antigos itens 1–8 aparecem como 2–9 e a numeração segue em sequência, sem repetição nem lacuna.
3. **Given** o tipo 1, **When** ele é comparado com o prompt anterior, **Then** as opções do archetype continuam transcritas e nenhuma opção foi removida.
4. **Given** o README.md, **When** o leitor consulta a documentação, **Then** as duas opções de interação estão descritas.

---

### User Story 2 - Fase 2 — Prompt curto do tipo interativo e origem da lista de opções (Priority: P2)

Como mantenedor do archetype, quero o prompt curto do tipo 2 (primeiro fragmento) sem as opções do archetype transcritas e com a lista de opções vindo da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), para que o agente saiba exatamente o que perguntar sem carregar a transcrição no prompt.

**Why this priority**: define o texto que o operador entrega ao agente no tipo 2 e fecha a fonte da lista de opções; sem isso, a interação não tem o que perguntar.

**Independent Test**: ler o prompt do tipo 2 e conferir que ele não contém o bloco de opções do archetype transcrito (item 7 do Tipo 1), que reúne os demais itens do prompt atual e que a lista de opções do agente coincide com a fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1).

**Objetivo**: montar o prompt curto do tipo 2 (primeiro fragmento) com os itens do prompt atual exceto o item de opções do archetype transcrito, obtendo a lista de opções a perguntar a partir da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1).

**Entra**:
- o primeiro fragmento com todos os itens do prompt atual, exceto o bloco “OPÇÕES DO ARCHETYPE” (item 7 do Tipo 1; fonte canônica no JAR: seção 9 de `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`);
- o prompt curto e enxuto do tipo 2;
- a origem da lista de opções na fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), com cada opção, seu valor padrão e as opções que permitem resposta livre;
- a indicação de que o tipo 2 não transcreve as opções do archetype.

**Fica para a fase seguinte**: a interação do agente com o usuário para perguntar cada opção.

**Resultado mensurável**: 0 item de opções do archetype transcrito no primeiro fragmento; 100% das opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1) na lista de perguntas do agente; o tipo 2 mais curto que o tipo 1.

**Aceite**: o tipo 2 lê a lista de opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1); nenhuma opção do archetype fica fora da lista; o texto do tipo 2 não contém a transcrição das opções.

**Acceptance Scenarios**:

1. **Given** o prompt do tipo 2, **When** o texto é lido, **Then** ele contém os itens do prompt atual exceto o item de opções do archetype transcrito.
2. **Given** a fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), **When** a lista de opções do agente é montada, **Then** cada opção da fonte canônica aparece uma única vez, com seu valor padrão e a indicação de resposta livre quando houver.
3. **Given** o prompt do tipo 2 e o prompt do tipo 1, **When** os tamanhos são comparados, **Then** o tipo 2 é mais curto.
4. **Given** o tipo 2, **When** o agente precisa perguntar as opções, **Then** ele obtém a lista da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), sem transcrição no prompt.

---

### User Story 3 - Fase 3 — Coleta interativa das opções do archetype (Priority: P3)

Como operador, quero responder cada opção do archetype pelo sistema de questões do agente (ou por texto no chat quando ele não existir), com repetição de resposta fora do padrão e valor padrão quando eu não responder, para que todas as opções sejam coletadas de forma guiada e determinística, na ordem do bloco de opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), com uma pergunta por opção.

**Why this priority**: é o momento em que as opções deixam de estar transcritas e passam a ser coletadas; sem a coleta completa e validada, o segundo fragmento não tem conteúdo confiável.

**Independent Test**: simular a coleta com a ferramenta de questões disponível e indisponível, com resposta válida, resposta fora do padrão e ausência de resposta, e conferir que todas as opções são perguntadas e tratadas conforme a regra.

**Objetivo**: fazer o agente perguntar ao usuário cada opção do archetype, na ordem do bloco de opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1) e com uma pergunta por opção, com prioridade para a ferramenta de questões e texto no chat só como fallback, refazendo resposta fora do padrão e usando valor padrão quando não houver resposta.

**Entra**:
- a pergunta de cada opção do archetype pelo agente, com prioridade para o sistema padrão de questões do agente, na ordem do bloco de opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), com uma pergunta por opção e sem pular opções;
- o fallback de pergunta em texto no chat quando a ferramenta de questões não estiver disponível;
- a restrição do usuário às opções apresentadas, com resposta livre somente nas opções de preenchimento em texto da lista canônica (porta, URL, branch, descrição e dependências);
- a repetição da pergunta quando a resposta estiver fora do padrão esperado, inclusive nas respostas de texto livre cujo valor não for compatível com o padrão do campo da lista canônica (ex.: porta numérica, URL, dependências no formato da lista canônica);
- o uso do valor padrão quando não houver resposta.

**Fica para a fase seguinte**: montar o segundo fragmento velado com as respostas e somá-lo ao primeiro fragmento.

**Resultado mensurável**: 100% das opções do archetype perguntadas, na ordem do bloco de opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), com uma pergunta por opção e sem pular opções; 0 opção pulada; 100% das respostas fora do padrão refeitas, inclusive nas opções de preenchimento em texto da lista canônica (validadas pelo padrão do campo); 100% das opções sem resposta preenchidas com o valor padrão; ferramenta de questões usada em 100% dos casos em que está disponível; para a mesma sequência de respostas, 100% das execuções produzem a mesma sequência de perguntas e o mesmo conteúdo do segundo fragmento velado.

**Aceite**: o agente pergunta todas as opções do archetype, na ordem do bloco de opções, uma por opção e sem pular opções; cada pergunta oferece as opções previstas; a ferramenta de questões é a via principal; a pergunta em texto no chat só aparece como fallback; respostas fora do padrão são refeitas e ausências usam o valor padrão; a mesma sequência de respostas produz a mesma sequência de perguntas e o mesmo conteúdo do segundo fragmento velado.

**Acceptance Scenarios**:

1. **Given** a ferramenta de questões disponível, **When** o agente inicia a coleta, **Then** ele pergunta cada opção do archetype pela ferramenta de questões.
2. **Given** a ferramenta de questões indisponível, **When** o agente inicia a coleta, **Then** ele pergunta cada opção em texto no chat como fallback.
3. **Given** uma opção que não é de preenchimento em texto, **When** o usuário responde algo fora do padrão esperado, **Then** o agente refaz a pergunta até receber uma resposta válida.
4. **Given** uma opção de preenchimento em texto da lista canônica (por exemplo, a porta da API), **When** o usuário digita um valor próprio compatível com o padrão do campo, **Then** o agente aceita a resposta.
5. **Given** uma opção de preenchimento em texto da lista canônica, **When** o usuário digita um valor incompatível com o padrão do campo, **Then** o agente refaz a pergunta até receber um valor válido.
6. **Given** uma opção sem resposta, **When** o agente conclui a pergunta, **Then** ele aplica o valor padrão da opção.
7. **Given** duas execuções com a mesma sequência de respostas, **When** o agente coleta as opções no tipo 2, **Then** as duas execuções perguntam as opções na ordem do bloco de opções, uma pergunta por opção e sem pular opções, e produzem o mesmo conteúdo do segundo fragmento velado.

---

### User Story 4 - Fase 4 — Segundo fragmento velado e soma dos dois fragmentos (Priority: P4)

Como operador, quero que, depois que eu responder todos os questionamentos, o agente monte o segundo fragmento velado com as opções do archetype e o some ao primeiro fragmento, para manter exatamente o conteúdo que o pré-processamento recebe hoje.

**Why this priority**: materializa a transcrição velada das opções e a soma dos dois fragmentos, que é o que mantém o pré-processamento funcionando sem alteração.

**Independent Test**: responder todas as opções no tipo 2, conferir o segundo fragmento velado montado e a soma com o primeiro fragmento, e comparar o conteúdo de opções com o do tipo 1.

**Objetivo**: depois que o usuário responde todos os questionamentos, montar o segundo fragmento velado com o item de opções do archetype no mesmo formato do tipo 1, preenchido pelas respostas, e somá-lo ao primeiro fragmento para entregar ao pré-processamento.

**Entra**:
- a montagem do segundo fragmento velado com o item de opções do archetype no mesmo formato do tipo 1 (subitens, rótulos, marcações `[X]` e valores padrão do bloco de opções), preenchido com as respostas dadas e os valores padrão;
- o caráter velado, sem exibição automática ao usuário;
- a soma do primeiro fragmento com o segundo fragmento como entrada do pré-processamento, com o segundo fragmento no lugar do bloco de opções renumerado como item 7 (entre o CONTRATO JSON, item 6, e a PASTA DE DESTINO, item 8), mantendo a ordem normativa do prompt;
- a equivalência do conteúdo de opções ao que o tipo 1 entrega hoje.

**Fica para a fase seguinte**: a conferência final de todas as opções antes da montagem, a pergunta única de visualização do fragmento velado após a conferência e a prova de não disrupção no fluxo atual.

**Resultado mensurável**: 1 segundo fragmento montado por ciclo após todas as respostas; 100% das opções do archetype representadas no segundo fragmento; o conteúdo somado é textualmente equivalente ao bloco de opções do tipo 1.

**Aceite**: o segundo fragmento reproduz o bloco de opções do archetype no mesmo formato do tipo 1, com as respostas; a soma dos dois fragmentos alimenta o pré-processamento como hoje, com o segundo fragmento no lugar do bloco de opções renumerado como item 7 (entre o CONTRATO JSON, item 6, e a PASTA DE DESTINO, item 8).

**Acceptance Scenarios**:

1. **Given** todas as opções respondidas no tipo 2, **When** a coleta termina, **Then** o agente monta 1 segundo fragmento velado com o item de opções do archetype no mesmo formato do tipo 1 (subitens, rótulos, marcações `[X]` e valores padrão), preenchido com as respostas.
2. **Given** o segundo fragmento montado, **When** ele é somado ao primeiro fragmento, **Then** a entrada do pré-processamento contém o bloco de opções textualmente equivalente ao do tipo 1, com o segundo fragmento na posição do bloco de opções renumerado como item 7 (entre os itens 6 e 8).

---

### User Story 5 - Fase 5 — Conferência final e prova de não disrupção (Priority: P5)

Como mantenedor do archetype, quero que o agente faça a conferência final das opções antes de montar o fragmento e que o fluxo atual seja demonstrado sem disrupção, com a menor alteração possível no código e na estrutura, para fechar a entrega com segurança.

**Why this priority**: é a última fase; fecha a garantia de que nenhuma opção fica sem resposta na conferência e prova que as duas opções funcionam sem alterar o comportamento atual.

**Independent Test**: executar a coleta com todas as opções, conferir a conferência final antes da montagem; responder “não” e depois “sim” à pergunta única de visualização do fragmento velado e conferir que ele só é exibido quando a resposta é “sim”; demonstrar o tipo 1 e o tipo 2 de ponta a ponta e comparar o comportamento do pré-processamento, do processamento e do pós-processamento com o estado anterior.

**Objetivo**: fazer a conferência final de todas as opções antes de montar o fragmento, oferecer ao usuário a opção de ver o fragmento velado após a conferência e comprovar que a soma dos fragmentos não altera o comportamento atual, com mudança mínima no sistema.

**Entra**:
- a conferência final, ao final da coleta, para confirmar que todas as opções do archetype foram perguntadas e respondidas antes de montar o segundo fragmento e, para cada opção ainda sem resposta, perguntar a pendente ao usuário e, se continuar sem resposta, aplicar o valor padrão antes de montar o segundo fragmento;
- a oferta de visualização do fragmento velado por pergunta única após a conferência final, com exibição somente se a resposta for sim;
- a demonstração ponta a ponta do tipo 1 e do tipo 2;
- a mudança mínima no código e na estrutura;
- a preservação do comportamento do pré-processamento, do processamento e do pós-processamento;
- a documentação das duas opções no README.md.

**Fica para a fase seguinte**: não há fase seguinte; esta é a última fase.

**Resultado mensurável**: 100% das opções conferidas na conferência final antes da montagem; 100% das opções pendentes perguntadas na conferência e, se sem resposta, preenchidas com o valor padrão; 0 opção sem resposta na conferência; 100% dos cenários atuais continuando a passar; 0 alteração no comportamento do pré-processamento, do processamento e do pós-processamento; 2 opções de interação documentadas e demonstráveis; 100% dos usuários recebem a pergunta única sobre ver o fragmento velado após a conferência final, com exibição somente se a resposta for sim.

**Aceite**: a conferência final acontece antes de montar o fragmento e trata toda opção pendente (pergunta a pendente; se continuar sem resposta, aplica o valor padrão); o tipo 1 e o tipo 2 são demonstráveis; o fluxo atual não sofre disrupção; a mudança fica restrita ao necessário; o agente oferece a pergunta única de visualização do fragmento velado após a conferência, exibindo somente se a resposta for sim.

**Acceptance Scenarios**:

1. **Given** a coleta em andamento, **When** o usuário termina de responder, **Then** o agente faz a conferência final de todas as opções antes de montar o segundo fragmento.
2. **Given** uma opção não respondida na conferência final, **When** a conferência identifica a pendência, **Then** o agente pergunta a opção pendente ao usuário e, se continuar sem resposta, aplica o valor padrão antes de montar o fragmento.
3. **Given** o tipo 1 e o tipo 2, **When** os dois são demonstrados de ponta a ponta, **Then** ambos produzem o mesmo conteúdo de opções para o pré-processamento.
4. **Given** o estado anterior do sistema, **When** a mudança é comparada, **Then** o comportamento do pré-processamento, do processamento e do pós-processamento permanece o mesmo e a mudança fica restrita ao necessário.
5. **Given** o fragmento velado montado e a conferência final concluída, **When** o agente faz a pergunta única e o usuário responde que não quer vê-lo, **Then** o fragmento velado não é exibido.
6. **Given** o fragmento velado montado e a conferência final concluída, **When** o agente faz a pergunta única e o usuário responde que quer vê-lo, **Then** o agente exibe o fragmento velado.

---

### Edge Cases

- Ferramenta de questões indisponível: o agente pergunta em texto no chat como fallback.
- Resposta fora do padrão esperado: a pergunta é refeita; a resposta livre só é aceita nas opções de preenchimento em texto da lista canônica (porta, URL, branch, descrição e dependências), validadas pelo padrão do campo.
- Resposta de texto livre incompatível com o padrão do campo (ex.: porta não numérica): a pergunta é refeita.
- Opção sem resposta: aplica-se o valor padrão.
- Opção sem valor padrão explícito: aplica-se o valor padrão do catálogo.
- Pergunta única sobre ver o fragmento velado: o agente a faz após a conferência final; se a resposta for sim, exibe; caso contrário, não exibe automaticamente.
- Fonte canônica no JAR (seção 9 de `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, equivalente ao item 7 do Tipo 1) com opção nova: a lista de perguntas do agente acompanha a fonte canônica.
- Tipo 1 ausente ou alterado: o tipo 1 permanece com as opções transcritas e não é substituído.
- Fragmento velado com resposta diferente do padrão: o texto do segundo fragmento reflete a resposta dada com a marcação do tipo 1 (por exemplo, `[X]` no desvio do padrão).
- Conferência final com pendência: o agente pergunta a opção pendente ao usuário; se continuar sem resposta, aplica o valor padrão antes de montar o fragmento.
- Mudança que exija alterar o procedimento empacotado no JAR: fora de escopo; a mudança fica restrita ao necessário.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: O tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” no README.md MUST ter o item 1 “Tipos de prompt” com o subtipo 1.1 (opções do archetype transcritas no prompt) e o subtipo 1.2 (opções do archetype perguntadas pelo agente com interação ao usuário).
- **FR-002**: O preâmbulo 0. PROCEDIMENTO MUST permanecer 0 e os itens atuais 1–8 MUST ser renumerados para 2–9 na sequência, sem lacuna, após a inclusão do item 1 “Tipos de prompt”.
- **FR-003**: O tipo 1 MUST permanecer com as opções do archetype transcritas e 100% das opções atuais, sem alteração de conteúdo.
- **FR-004**: O tipo 2 MUST apresentar um prompt curto e enxuto, sem transcrever as opções do archetype.
- **FR-005**: O primeiro fragmento do tipo 2 MUST conter todos os itens do prompt atual, exceto o bloco “OPÇÕES DO ARCHETYPE” (item 7 do Tipo 1).
- **FR-006**: O agente MUST obter a lista de opções a perguntar da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), com cada opção, seu valor padrão e a indicação das opções que permitem resposta livre (as opções de preenchimento em texto da lista canônica: porta, URL, branch, descrição e dependências).
- **FR-007**: No tipo 2, o agente MUST perguntar cada opção do archetype ao usuário, com prioridade para a ferramenta de questões do agente, na ordem do bloco de opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), com uma pergunta por opção e sem pular opções.
- **FR-008**: Quando a ferramenta de questões não estiver disponível, o agente MUST perguntar em texto no chat como fallback.
- **FR-009**: O usuário MUST ficar restrito às opções apresentadas, salvo nas opções de preenchimento em texto da lista canônica (porta, URL, branch, descrição e dependências), que aceitam resposta livre.
- **FR-010**: Quando a resposta estiver fora do padrão esperado da questão, o agente MUST refazer a pergunta ao usuário, inclusive nas respostas de texto livre cujo valor não for compatível com o padrão do campo da lista canônica: porta numérica entre 1 e 65535, URL válida com esquema `http` ou `https`, `branch` como nome de branch Git válido sem espaços em branco, descrição como texto não vazio e dependências no formato `groupId:artifactId:version[:scope]` separadas por vírgula; vazio conta como ausência de resposta e aplica o valor padrão.
- **FR-011**: Quando não houver resposta, o agente MUST aplicar o valor padrão da opção.
- **FR-012**: Antes de montar o segundo fragmento, o agente MUST fazer a conferência final de todas as opções do archetype; para cada opção ainda sem resposta, o agente MUST perguntar a opção pendente ao usuário e, se continuar sem resposta, MUST aplicar o valor padrão antes de montar o segundo fragmento.
- **FR-013**: Depois que o usuário responder todos os questionamentos, o agente MUST montar o segundo fragmento velado com o item de opções do archetype no mesmo formato do tipo 1 (subitens, rótulos, marcações `[X]` e valores padrão do bloco de opções), preenchido com as respostas dadas e os valores padrão, de modo que o texto do bloco de opções fique textualmente equivalente ao do tipo 1.
- **FR-014**: O segundo fragmento MUST ser velado (sem exibição automática ao usuário); após a conferência final, o agente MUST fazer uma pergunta única oferecendo ao usuário a opção de vê-lo e MUST exibi-lo somente se a resposta for sim.
- **FR-015**: O agente MUST somar o primeiro fragmento e o segundo fragmento como entrada do pré-processamento, com conteúdo de opções equivalente ao do tipo 1 e o segundo fragmento no lugar do bloco de opções renumerado como item 7 (entre o CONTRATO JSON, item 6, e a PASTA DE DESTINO, item 8), mantendo a ordem normativa do prompt.
- **FR-016**: O README.md MUST documentar as duas opções de interação (opções transcritas e opções perguntadas pelo agente com interação ao usuário).
- **FR-017**: O comportamento do pré-processamento, do processamento e do pós-processamento MUST permanecer inalterado; MUST NOT ser criada flag nova no catálogo.
- **FR-018**: A mudança MUST ser a mínima necessária no código e na estrutura, MUST NOT substituir o tipo 1 e MUST NOT alterar o procedimento empacotado no JAR.
- **FR-019**: O fluxo MUST ser demonstrável de ponta a ponta no tipo 1 e no tipo 2, e os cenários atuais MUST continuar passando.
- **FR-020**: O tipo 2 MUST funcionar sem depender da ferramenta de questões, usando o fallback em texto no chat.

### Key Entities

- **Tipo de prompt**: uma das duas opções de interação do tópico; tipo 1 (opções transcritas) e tipo 2 (opções perguntadas pelo agente).
- **Item 7 “OPÇÕES DO ARCHETYPE” (Tipo 1)**: lista atual das opções do archetype com marcação de desvio e valor padrão; é o formato de referência do segundo fragmento, e sua fonte canônica no JAR (seção 9 de `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`) alimenta a lista de perguntas do tipo 2.
- **Lista de opções a perguntar**: conjunto de opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), com valor padrão e permissão de resposta livre (campos de preenchimento em texto: porta, URL, branch, descrição e dependências), usada pela coleta do tipo 2.
- **Primeiro fragmento**: itens do prompt atual exceto o bloco de opções do archetype (item 7 do Tipo 1).
- **Segundo fragmento velado**: item de opções do archetype montado no mesmo formato do tipo 1 (subitens, rótulos, marcações `[X]` e valores padrão), com as respostas após a coleta, sem exibição automática ao usuário, inserido no lugar do bloco de opções renumerado como item 7 (entre os itens 6 e 8) na soma.
- **Respostas da coleta**: valores escolhidos ou digitados pelo usuário, ou valores padrão aplicados.
- **Conferência final**: verificação de que todas as opções foram perguntadas e respondidas antes da montagem.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 100% dos itens do tópico renumerados sem lacuna (0. PROCEDIMENTO em 0 e itens atuais 1–8 em 2–9); 2 tipos de prompt documentados no README.md.
- **SC-002**: 0 alteração de conteúdo no tipo 1; 100% das opções do archetype preservadas no tipo 1.
- **SC-003**: O tipo 2 é mais curto que o tipo 1 e tem 0 item de opções do archetype transcrito.
- **SC-004**: 100% das opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1) estão na lista de perguntas do agente; 0 opção fora da lista.
- **SC-005**: 100% das opções do archetype perguntadas; 0 opção pulada.
- **SC-006**: 100% das perguntas feitas pela ferramenta de questões quando ela está disponível; quando indisponível, 0 pergunta pela ferramenta e 100% pelo fallback em texto no chat.
- **SC-007**: 100% das respostas fora do padrão refeitas, inclusive nas opções de preenchimento em texto da lista canônica (porta, URL, branch, descrição e dependências), cujo valor deve ser compatível com o padrão do campo; 100% das opções sem resposta preenchidas com o valor padrão.
- **SC-008**: 100% das opções conferidas na conferência final antes da montagem; 100% das opções pendentes perguntadas na conferência e, se sem resposta, preenchidas com o valor padrão; 0 opção sem resposta na conferência.
- **SC-009**: 1 segundo fragmento velado montado por ciclo após todas as respostas; 100% das opções representadas nele; 0 exibição automática.
- **SC-010**: 100% dos usuários recebem a pergunta única sobre ver o fragmento velado após a conferência final; 100% dos pedidos de ver o fragmento velado atendidos e 0 exibição sem resposta sim.
- **SC-011**: 100% do bloco de opções da soma dos fragmentos textualmente equivalente ao do tipo 1 (subitens, rótulos, marcações `[X]` e valores padrão), com o segundo fragmento na posição do bloco de opções renumerado como item 7 (entre os itens 6 e 8).
- **SC-012**: 0 alteração no comportamento do pré-processamento, do processamento e do pós-processamento; 0 flag nova no catálogo.
- **SC-013**: 100% dos cenários atuais passando; tipo 1 e tipo 2 demonstráveis de ponta a ponta.
- **SC-014**: As duas opções de interação documentadas no README.md e demonstráveis.
- **SC-015**: Para a mesma sequência de respostas, 100% das execuções produzem a mesma sequência de perguntas e o mesmo conteúdo do segundo fragmento velado.

## Assumptions

- A lista de opções perguntadas vem da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1).
- O primeiro fragmento é o prompt atual sem o bloco de opções do archetype (item 7 do Tipo 1).
- O segundo fragmento reproduz o item de opções do archetype com as respostas.
- A soma dos dois fragmentos é o que o pré-processamento recebe.
- Os dois tipos de prompt coexistem e o tipo 1 permanece como hoje.
- O README.md é o local da documentação das duas opções.
- Sem resposta significa opção em branco, que usa o valor padrão; resposta fora do padrão esperado é refeita, conciliando os esclarecimentos registrados.
- As respostas do usuário e os valores padrão preenchem o segundo fragmento no mesmo formato do tipo 1 (subitens, rótulos, marcações `[X]` e valores padrão do bloco de opções).
- As opções que aceitam resposta livre são os campos de preenchimento em texto da lista canônica (porta, URL, branch, descrição e dependências), validadas pelo padrão do campo; as demais ficam restritas às opções oferecidas.
- A oferta de ver o fragmento velado é feita por pergunta única após a conferência final; o fragmento só é exibido se o usuário quiser.
- Na conferência final, opção ainda sem resposta é perguntada ao usuário; se continuar sem resposta, recebe o valor padrão antes da montagem.
- O preâmbulo 0. PROCEDIMENTO permanece 0; os itens atuais 1–8 viram 2–9 com a inclusão de “1. Tipos de prompt”.
- O procedimento empacotado no JAR continua sendo a fonte de execução; o README.md é documentação.
- A constitution não conflita com a mudança e permanece inalterada; o mantenedor único aprova a entrega.
- A mudança fica restrita ao necessário para as duas opções, sem refatoração além disso.

## Out of Scope

- Alterar o comportamento do pré-processamento, do processamento ou do pós-processamento.
- Mudar o catálogo de flags ou criar flag nova.
- Mudar o comportamento de geração.
- Substituir o tipo 1.
- Alterar o procedimento empacotado no JAR.
- Refatorar o sistema além do necessário para as duas opções.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Contexto e Problema |
| Maven | Ferramenta que compila o projeto e executa a geração. | Contexto e Problema |
| Flag | Opção que liga ou desliga uma capacidade do projeto gerado. | Contexto e Problema |
| Contrato | Descrição em texto estruturado dos dados que o projeto entrega. | Contexto e Problema |
| JAR | Arquivo empacotado que reúne o artefato e seus recursos. | Contexto e Problema |
| Procedimento empacotado | Conjunto de instruções lido pelo agente de código. | Contexto e Problema |
| Agente de código | Programa que lê o procedimento e executa a geração. | Contexto e Problema |
| Pré-processamento | Conjunto de etapas de leitura e preparação antes da geração. | Contexto e Problema |
| Inferência | Dedução automática dos valores a partir do texto da demanda. | Contexto e Problema |
| Operador | Pessoa que fornece o prompt e a spec ao agente. | Contexto e Problema |
| Spec | Especificação da entrega. | Contexto e Problema |
| Mantenedor do archetype | Quem mantém o README.md, o prompt e o procedimento. | Contexto e Problema |
| README.md | Arquivo de documentação do projeto. | Contexto e Problema |
| OpenCode | Ambiente citado no nome do tópico do README.md. | Contexto e Problema |
| Prompt | Texto de instrução entregue ao agente de código. | Contexto e Problema |
| Opções do archetype | Escolhas que podem tirar o archetype do padrão: `[X]` desvia e vazio aplica o default. | Contexto e Problema |
| Default | Valor padrão do catálogo: o que vale quando a opção fica vazia. | Contexto e Problema |
| Build | Processo de compilar, testar e empacotar o artefato. | Contexto e Problema |
| Git | Sistema que guarda o histórico de versões do projeto. | Contexto e Problema |
| Catálogo | Lista das flags com seus valores padrão. | Contexto e Problema |
| Switch | Chave de liga e desliga. | Contexto e Problema |
| Ferramenta de questões | Recurso nativo do agente para fazer perguntas com opções ao usuário. | Contexto e Problema |
| Determinístico | Que gera sempre o mesmo resultado para a mesma entrada. | Contexto e Problema |
| Fragmento de prompt | Parte de um prompt que pode ser somada a outra parte. | Contexto e Problema |
| Velado | Sem exibição automática ao usuário. | Contexto e Problema |
| Primeiro fragmento | Prompt atual sem o bloco de opções do archetype (item 7 do Tipo 1). | Contexto e Problema |
| Segundo fragmento | Trecho velado com o item de opções do archetype montado a partir das perguntas e respostas. | Contexto e Problema |
| Sanity Check | Verificação automatizada de ponta a ponta do repositório. | Contexto e Problema |
| Processamento | Etapa em que o Maven gera o projeto. | Contexto e Problema |
| Pós-processamento | Etapa que ajusta pastas e arquivos depois da geração. | Contexto e Problema |
| Constitution | Conjunto de princípios do projeto. | Contexto e Problema |
| Fallback | Caminho alternativo usado quando o principal não está disponível. | Clarifications |
| Conferência final | Revisão de pendências antes de montar o fragmento. | Clarifications |
| Fase | Etapa fechada da entrega, com resultado próprio. | Contexto e Problema |
| User story | Descrição curta de uma necessidade do usuário. | Contexto e Problema |
| MVP | Minimum Viable Product; menor parte que já entrega utilidade completa. | User Story 1 |
| Porta | Número de identificação do serviço na rede; por exemplo, 8080. | Clarifications |
| URL | Endereço de um recurso na rede; por exemplo, https://github.com/org/repo. | Clarifications |
| Branch | Ramo do Git. | Clarifications |
