/speckit.specify

1. Demanda
O mantenedor do archetype (molde que gera um projeto de aplicação a partir de um comando) precisa de certeza auditável de que, em um ciclo de geração, o agente de código (programa que lê o procedimento e executa a geração), com modelo de linguagem (LLM — Large Language Model — modelo de linguagem que interpreta texto e gera respostas), percorreu todos os prompts (arquivos de instrução que o agente lê e executa em uma etapa) do pré-processamento (conjunto de etapas de leitura e preparação antes da geração), nas subpastas de llm-maven-flags-inference/, sem pular nenhum. Hoje são muitos prompts espalhados em categorias e não há como saber, olhando o resultado, se todos foram lidos.

A solução deve dar evidência, não confiança: cada prompt termina exibindo um selo único (código curto único que comprova que o prompt foi aberto até o fim), e o conjunto de selos recebidos é confrontado com o inventário esperado (lista completa e ordenada dos arquivos do procedimento). O mecanismo deve funcionar em qualquer harness (ambiente onde o agente executa; por exemplo OpenCode ou Spec Kit), sem depender de log de ferramenta do harness. Deve ser acionado só quando o usuário quiser: um switch (chave de liga e desliga) no prompt inicial liga o relatório; desligado, o fluxo é o de hoje. Guarda-se apenas o último ciclo (o arquivo é sobrescrito), sem histórico. O relatório cobre as três etapas: pré-processamento (selos dos prompts), processamento (etapa em que o Maven — ferramenta que compila o projeto e executa a geração — gera o módulo) e pós-processamento (etapa que ajusta pastas e arquivos depois da geração, com o log que já existe), feito em Groovy (linguagem de programação usada nos scripts do pós-processamento).

O mecanismo prova que cada prompt foi aberto até o fim e percorrido; não prova que a LLM pensou em cada regra. O texto-fonte dos prompts não pode mudar, e o mapa (documento que lista os arquivos do procedimento e fixa a ordem de execução), com 54 arquivos, e os testes atuais não podem quebrar. O resultado final é uma tabela única com etapa, selo, status, contagem de recebidos/esperados e “bate / não bate”. O plano detalhado pede: selo gerado no build (processo de compilar, testar e empacotar o artefato) e anexado como última linha da cópia empacotada no JAR (Java ARchive — arquivo empacotado que reúne o artefato e seus recursos), com manifesto (lista de referência com caminho, selo, ordem e política de cada prompt) fora da pasta do procedimento; switch relatorio_etapas (padrão desligado) no prompt inicial; registro do último ciclo (arquivo único que guarda os selos e etapas do ciclo mais recente e é sobrescrito no ciclo seguinte) único e incremental; verificador determinístico (script — programa curto que executa uma tarefa — que compara o registro com o manifesto e gera sempre a mesma resposta para a mesma entrada); e reaproveitamento do show_archetype_post_generate_log existente para o pós-processamento, sem criar flag (opção que liga ou desliga uma capacidade) nova no catálogo Maven. A política (regra que define quando um prompt é obrigatório, condicional ou sob demanda) de cada arquivo integra o manifesto.

Esclarecimentos da demanda (preenchidos pelo usuário):
- Quais arquivos devem ser obrigatórios em todo ciclo de geração?: Os 43 documentos da ordem global.
- Como tratar os prompts condicionais e sob-demanda no relatório?: Listar todos, marcando os não aplicáveis.
- Onde gravar o registro do último ciclo?: Em pasta fixa de trabalho do agente.
- Com relatorio_etapas ligado, o log do pós-processamento liga automaticamente?: Sim, liga automaticamente.
- Quando faltar um selo obrigatório, o que deve acontecer?: Mostrar e perguntar ao usuário.

2. Contexto do produto e compatibilidade (detectado)
- Produto/domínio: Eda Archetype, um archetype Maven que gera módulos de aplicação Java (raiz e filhos de domínio: domain-root e domain-child) a partir de flags e de um contrato (objeto JSON — JavaScript Object Notation, formato de texto para dados estruturados — que descreve os dados entregues pelo módulo); inclui um procedimento empacotado (conjunto de instruções lido pelo agente de código para executar a geração).
- Usuários e papéis: operador (pessoa que fornece o prompt e a spec), agente de código, mantenedor do archetype (quem mantém prompts, mapa, testes e o verificador).
- Funcionalidades existentes relevantes: procedimento empacotado em llm-maven-flags-inference/ com 54 arquivos (48 Markdown — formato de texto simples com marcações leves — e 6 JSON) em 13 subpastas, distribuição 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5. O arquivo 01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md é o inventário único e a fonte única da ordem global, com 43 documentos (41 prompts executáveis e 2 de enquadramento). Os 6 JSON de 12-templates-de-contrato são exemplos de dados, não prompts. A pasta 13-referencias-normativas-do-procedimento reúne 5 referências normativas (A1 a A5). O pós-processamento em Groovy já tem a flag show_archetype_post_generate_log (padrão false), que imprime o relatório de deleção e renomeação. O processamento usa mvn archetype:generate com 29 flags e 13 filesets (conjuntos de arquivos que o archetype copia para o projeto gerado).
- Termos e glossário: selo, manifesto, registro do último ciclo, verificador determinístico, política e switch; definições no Glossário ao final.
- Regras e restrições: constitution (conjunto de princípios do projeto) exige capacidade opcional controlada por flag, convenção fixa de nomes para artefatos de extensão, código gerado organizado por funcionalidade, binding duplo de configuração, credenciais nunca no repositório e validar reinstalação limpa antes de culpar o código. O texto-fonte dos prompts não muda; o mapa de 54 arquivos e os testes atuais continuam valendo; o mecanismo funciona em qualquer harness; switch padrão desligado; guarda só o último ciclo; saídas geradas (target/ e graphify-out/) ficam fora.
- Limites de compatibilidade: preservar 54 arquivos (48 Markdown, 6 JSON), a ordem global de 43 documentos e o conteúdo dos 6 JSON; o manifesto não entra na pasta llm-maven-flags-inference/; nenhuma dependência de log de ferramenta do harness; o pós-processamento reaproveita show_archetype_post_generate_log sem nova flag no catálogo Maven; os testes atuais continuam passando.
- Precedentes de sucesso e aceite: as specs 036, 034 e 030 fixam inventário e mapa como fonte única, testes de contrato que travam contagem e caminho, build limpo com JAR instalado conferido, determinismo (mesma entrada gera mesma saída), 100% dos testes passando, zero referência quebrada, rollback em falha e não edição de target/ e graphify-out/.
- Non-goals e premissas: não guardar histórico de ciclos; não provar que a LLM interpretou cada regra; não depender de log de ferramenta do harness; não alterar o texto-fonte dos prompts; não criar flag nova no catálogo Maven; o switch fica no prompt inicial entregue ao agente; o registro fica em pasta fixa de trabalho do agente.
- Fontes: specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/spec.md; specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/spec.md; specs/030-simplificar-filenames-em-llm-maven-flags/spec.md; README.md; .specify/memory/constitution.md; src/main/resources/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md; src/main/resources/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md; src/main/resources/llm-maven-flags-inference/11-execucao-e-relatorio-final/01-executar-geracao-do-modulo-com-maven.md; src/main/resources/llm-maven-flags-inference/11-execucao-e-relatorio-final/05-emitir-relatorio-final.md.
- Lacunas: não identificado.

3. Objetivo e valor
Dar ao operador e ao mantenedor certeza auditável, sob demanda e em qualquer harness, de que o agente percorreu todos os 43 documentos obrigatórios do pré-processamento em um ciclo de geração, reduzindo o risco de pular prompt em silêncio. O relatório só aparece quando o switch está ligado, e a conferência é objetiva: bate ou não bate.

4. Atores
- Operador (usuário): liga o switch relatorio_etapas no prompt inicial, fornece a spec, consulta a tabela final e responde quando falta selo obrigatório.
- Agente de código: lê cada prompt até o fim, exibe e anota o selo, mantém o registro do último ciclo, liga o log do pós-processamento quando o switch está ligado, executa o verificador e mostra a tabela única.
- Verificador determinístico: compara o registro com o manifesto e informa selos recebidos, faltando, fora de ordem e inválidos.
- Mantenedor do archetype: mantém prompts, mapa, manifesto, verificador e testes.

5. Resultado esperado
- O build gera um selo curto e único por prompt e um manifesto com caminho, selo, ordem e política; o selo é a última linha da cópia empacotada no JAR e os arquivos-fonte ficam intactos.
- Com o switch desligado, o fluxo atual não muda. Com o switch ligado, cada prompt exibe o selo e o agente mantém um registro único do último ciclo, sobrescrito a cada ciclo e atualizado à medida que lê cada prompt.
- Os 43 documentos da ordem global são obrigatórios; prompts condicionais e sob-demanda são listados no relatório, marcados como “não aplicável” quando não acionados.
- O verificador gera uma tabela única com etapa, caminho, selo, status, contagem de recebidos/esperados e “bate / não bate”; se faltar selo obrigatório, mostra a falha e pergunta ao usuário.
- O relatório cobre as três etapas: pré-processamento, processamento (comando Maven e código de saída) e pós-processamento (log existente ligado automaticamente).
- O mecanismo funciona em qualquer harness, sem log de ferramenta, e o trabalho é organizado em 5 fases (etapas fechadas da entrega, com resultado próprio), descritas na seção 7.

6. Escopo
- Incluído: geração de selos e manifesto no build; switch relatorio_etapas no prompt inicial (padrão desligado); registro único do último ciclo em pasta fixa de trabalho do agente, sobrescrito a cada ciclo e atualizado incrementalmente; lista completa dos prompts com política sempre, condicional e sob-demanda, sendo os 43 documentos da ordem global obrigatórios; verificação determinística com tabela única; regra de falta de selo obrigatório (mostrar e perguntar ao usuário); integração das três etapas, ligando show_archetype_post_generate_log automaticamente; instruções do switch no procedimento; testes e verificações das novas peças.
- Fora de escopo: guardar histórico de ciclos; provar que a LLM pensou em cada regra; depender de log de ferramenta do harness; alterar o texto-fonte dos prompts; criar flag nova no catálogo Maven; alterar o conteúdo dos 6 JSON; editar target/ e graphify-out/; mudar o comportamento de geração do archetype.
- Premissas: os prompts-fonte ficam iguais; o mapa de 54 arquivos continua sendo a fonte única do inventário e da ordem; o switch é declarado pelo operador no prompt inicial; o registro vive em pasta fixa de trabalho do agente; os selos são gerados no build de forma determinística; o relatório é sob demanda.

7. Faseamento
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

### User Story 1 - Fase 1 — Auditoria mínima ponta a ponta (Priority: P1)

- Objetivo: entregar a menor fatia que já dá ao operador certeza auditável de ponta a ponta: selo e manifesto no build, switch no prompt inicial, registro do último ciclo e tabela de conferência.
- Entra: selo curto e único por prompt, derivado de caminho e conteúdo (hash — resumo digital curto calculado a partir do conteúdo do arquivo), anexado como última linha da cópia empacotada no JAR, com os arquivos-fonte intactos; manifesto com caminho, selo, ordem e política, fora de llm-maven-flags-inference/; switch relatorio_etapas no prompt inicial, padrão desligado, mantendo o fluxo atual quando desligado; quando ligado, cada prompt termina exibindo o selo e o agente anexa uma linha por prompt ao registro do último ciclo no momento da leitura, em arquivo único na pasta fixa de trabalho do agente, sobrescrito a cada ciclo; verificador determinístico que compara registro e manifesto e gera a tabela única com etapa, caminho, selo, status, contagem de recebidos/esperados e “bate / não bate”; funcionamento em qualquer harness, sem log de ferramenta.
- Fica para a fase seguinte: classificar e exibir os prompts condicionais e sob-demanda como não aplicáveis, conforme a política.
- Resultado mensurável: com o switch ligado, 100% dos 43 documentos obrigatórios têm linha de selo no registro e aparecem na tabela; quando todos foram lidos, a contagem recebidos/esperados é 43/43 e o resultado é “bate”; existe 1 arquivo de registro por ciclo, sobrescrito no ciclo seguinte; com o switch desligado, 0 mudança no fluxo atual.
- Aceite: o build gera selo e manifesto determinísticos; os arquivos-fonte dos prompts permanecem idênticos; a contagem de 54 arquivos e o mapa são preservados; o fluxo ligado e desligado é demonstrável; a tabela única é exibida ao final.

### User Story 2 - Fase 2 — Política de cobertura e prompts não aplicáveis (Priority: P2)

- Objetivo: classificar todos os arquivos do procedimento por política e mostrar no relatório os condicionais e sob-demanda como não aplicáveis quando não acionados.
- Entra: política sempre para os 43 documentos da ordem global, obrigatórios em todo ciclo; política condicional para os 6 JSON de templates de contrato; política sob-demanda para as 5 referências normativas; manifesto registrando a política de cada arquivo e a ordem; relatório listando todos os prompts, com os condicionais e sob-demanda não acionados marcados como “não aplicável” e os acionados entrando como lidos; contagem de esperados refletindo a política, com os 43 obrigatórios sempre cobrados e os demais listados sem contar como falta quando não aplicáveis.
- Fica para a fase seguinte: o comportamento de falta de selo obrigatório e os cenários de falha do verificador.
- Resultado mensurável: 100% dos 54 arquivos classificados em exatamente uma política; 100% dos arquivos listados no relatório; 0 condicional ou sob-demanda não acionado aparece como falta; 0 arquivo da pasta fora do manifesto; contagem de 54 arquivos (48 Markdown, 6 JSON) preservada.
- Aceite: manifesto e relatório distinguem sempre, condicional e sob-demanda; itens não acionados exibem “não aplicável”; os 43 obrigatórios continuam sendo o critério de “bate”.

### User Story 3 - Fase 3 — Falha de selo obrigatório e robustez do verificador (Priority: P3)

- Objetivo: tornar o verificador robusto a falhas e definir o comportamento quando falta selo obrigatório.
- Entra: verificação de selos recebidos, faltando, fora de ordem e inválidos (selo que não confere com o manifesto); saída com erro (código diferente de zero) quando faltar qualquer prompt da política sempre; quando faltar selo obrigatório, mostrar a falha e perguntar ao usuário o que fazer, sem esconder a falta nem concluir como “bate”; tabela única destacando a falta, a contagem de recebidos/esperados e o resultado “não bate”.
- Fica para a fase seguinte: incluir o processamento e o pós-processamento no mesmo relatório.
- Resultado mensurável: 100% dos cenários de teste (completo, faltando, fora de ordem e selo inválido) produzem a tabela e o código de saída esperados; 0 caso de falta obrigatória marcado como “bate”; 100% dos casos de falta obrigatória acionam a pergunta ao usuário.
- Aceite: os cenários de falha são testados; o verificador é determinístico; a falta obrigatória é sempre visível e seguida de pergunta ao usuário.

### User Story 4 - Fase 4 — Relatório das três etapas (Priority: P4)

- Objetivo: cobrir as três etapas da geração no mesmo relatório: pré-processamento, processamento e pós-processamento.
- Entra: no processamento, registrar o comando Maven executado e o código de saída; no pós-processamento, com relatorio_etapas ligado, ligar automaticamente a flag show_archetype_post_generate_log existente e adicionar o log ao relatório, sem criar flag nova no catálogo Maven; registro e tabela única recebendo as linhas das três etapas, com selo e status próprios quando houver.
- Fica para a fase seguinte: fechar o fluxo de uso e a prova de preservação do legado.
- Resultado mensurável: em ciclo com o switch ligado, a tabela única mostra as três etapas (pré-processamento, processamento e pós-processamento); 100% dos ciclos com o switch ligado exibem o comando, o código de saída e o log do pós-processamento; 0 flag nova no catálogo Maven; o switch desligado não altera o fluxo.
- Aceite: a tabela única consolida as três etapas; o log do pós-processamento aparece automaticamente com o switch ligado; o pós-processador só é tocado para reaproveitar a flag existente.

### User Story 5 - Fase 5 — Fluxo em qualquer harness e preservação do legado (Priority: P5)

- Objetivo: fechar o fluxo de uso em qualquer harness e comprovar que o texto-fonte dos prompts, o mapa de 54 arquivos e os testes atuais permanecem válidos.
- Entra: instrução do switch no prompt inicial e no procedimento, orientando exibir o selo ao final, anotar incrementalmente, ligar o log do pós-processamento, rodar o verificador e mostrar a tabela única; declaração explícita do limite (prova que o prompt foi aberto até o fim e percorrido; não prova que a LLM pensou em cada regra); verificação de que os prompts-fonte não mudaram e de que o mapa de 54 arquivos (48 Markdown, 6 JSON) e a ordem global de 43 documentos são preservados; testes atuais passando; cobertura de testes para selos, manifesto, verificador, switch e integração das três etapas; conferência do JAR instalado; ausência de histórico de ciclos e de dependência de log de ferramenta do harness.
- Fica para a fase seguinte: não há fase seguinte; esta é a última fase.
- Resultado mensurável: 100% das verificações atuais e novas passando; 0 alteração no texto-fonte dos prompts; 54 arquivos e 43 documentos preservados; 1 arquivo de registro do último ciclo sobrescrito por ciclo; 0 dependência de harness; fluxo demonstrável em OpenCode e Spec Kit usando apenas instrução e script.
- Aceite: o fluxo ligado e desligado é demonstrado em mais de um harness; as provas de impacto passam; o JAR instalado contém selos e manifesto; o limite da prova fica documentado.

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
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Seção 1 |
| Agente de código | Programa que lê o procedimento e executa a geração. | Seção 1 |
| LLM | Large Language Model; modelo de linguagem que interpreta texto e gera respostas. | Seção 1 |
| Prompt | Arquivo de instrução que o agente lê e executa em uma etapa. | Seção 1 |
| Pré-processamento | Conjunto de etapas de leitura e preparação antes da geração. | Seção 1 |
| Selo | Código curto único que comprova que o prompt foi aberto até o fim. | Seção 1 |
| Inventário | Lista completa e ordenada dos arquivos do procedimento. | Seção 1 |
| Harness | Ambiente onde o agente executa; por exemplo OpenCode ou Spec Kit. | Seção 1 |
| Switch | Chave de liga e desliga. | Seção 1 |
| Maven | Ferramenta que compila o projeto e executa a geração. | Seção 1 |
| Processamento | Etapa em que o Maven gera o módulo. | Seção 1 |
| Groovy | Linguagem de programação usada nos scripts do pós-processamento. | Seção 1 |
| Pós-processamento | Etapa que ajusta pastas e arquivos depois da geração. | Seção 1 |
| Build | Processo de compilar, testar e empacotar o artefato. | Seção 1 |
| JAR | Java ARchive; arquivo empacotado que reúne o artefato e seus recursos. | Seção 1 |
| Manifesto | Lista de referência com caminho, selo, ordem e política de cada prompt. | Seção 1 |
| Política | Regra que define quando um prompt é obrigatório, condicional ou sob demanda. | Seção 1 |
| Registro do último ciclo | Arquivo único que guarda os selos e etapas do ciclo mais recente e é sobrescrito no ciclo seguinte. | Seção 1 |
| Verificador determinístico | Script que compara o registro com o manifesto e gera sempre a mesma resposta para a mesma entrada. | Seção 1 |
| Script | Programa curto que executa uma tarefa. | Seção 1 |
| Flag | Opção que liga ou desliga uma capacidade. | Seção 1 |
| Mapa | Documento que lista os arquivos do procedimento e fixa a ordem de execução. | Seção 1 |
| Contrato | Objeto JSON que descreve os dados entregues pelo módulo. | Seção 2 |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Seção 2 |
| Procedimento empacotado | Conjunto de instruções lido pelo agente de código para executar a geração. | Seção 2 |
| Markdown | Formato de texto simples com marcações leves. | Seção 2 |
| Fileset | Conjunto de arquivos que o archetype copia para o projeto gerado. | Seção 2 |
| Constitution | Conjunto de princípios do projeto. | Seção 2 |
| Fase | Etapa fechada da entrega, com resultado próprio. | Seção 5 |
| Hash | Resumo digital curto calculado a partir do conteúdo do arquivo. | Seção 7 |

Metadiretrizes para o Specify (não são requisitos do produto):
- Identidade da feature (não é um requisito do produto): o usuário forneceu explicitamente `GIT_BRANCH_NAME: 037-auditoria-das-03-fases-de-processamento` e `SPECIFY_FEATURE_DIRECTORY: specs/037-auditoria-das-03-fases-de-processamento`; use exatamente esses valores e não gere short name nem numeração próprios.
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
- Ação obrigatória pós-hook before_specify (não é requisito do produto e NÃO deve ser copiada para spec.md): assim que o hook `before_specify` (`speckit.git.feature`) criar a branch e fizer o checkout nela, antes de escrever `spec.md`, execute nesta ordem: (1) confirme a pós-condição por git: `git -C "C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261221-150610" rev-parse --is-inside-work-tree` deve retornar `true` e `git -C "C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261221-150610" symbolic-ref -q --short HEAD` deve retornar exatamente `037-auditoria-das-03-fases-de-processamento`; se falhar, o nome divergir ou o HEAD estiver destacado, não ofereça e siga; (2) verifique se o gitk existe com `Get-Command gitk -ErrorAction SilentlyContinue`; se ausente, não ofereça e siga em silêncio; (3) com gitk disponível, chame a ferramenta `question` uma única vez com header `Visualizar branch`, pergunta `Abrir o gitk --all agora para visualizar a branch 037-auditoria-das-03-fases-de-processamento nesta worktree?` e opções `Abrir gitk --all` (abre a janela no repositório da worktree e segue para a spec) e `Continuar sem abrir` (segue para a spec sem abrir a janela); se a ferramenta `question` não existir ou falhar, imprima o bloco `━━━ PERGUNTA · VISUALIZAR BRANCH ━━━`, com a pergunta e as opções `[1]` e `[2]` descritas, encerre o turno e retome conforme a resposta; não repita a oferta; (4) se a resposta for `Abrir gitk --all`, execute `Start-Process -FilePath "gitk" -ArgumentList "--all" -WorkingDirectory "C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261221-150610"` sem `-Wait` e siga para a spec sem esperar a janela fechar; se a abertura falhar, imprima o bloco `━━━ AVISO · GITK NÃO ABRIU ━━━` com o motivo e siga; (5) em qualquer outro caso, siga para a spec sem abrir o gitk.
