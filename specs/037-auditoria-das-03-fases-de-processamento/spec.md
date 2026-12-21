# Feature Specification: Auditoria dos Selos e Etapas do Pré-processamento

**Feature Branch**: `037-auditoria-das-03-fases-de-processamento`

**Created**: 2026-12-21

**Status**: Draft

**Input**: User description: "Criar um mecanismo de auditoria sob demanda (switch relatorio_etapas) que comprove, por selos únicos gerados no build e conferidos por um verificador determinístico, que o agente percorreu todos os 43 documentos obrigatórios do pré-processamento, cobrindo também o processamento e o pós-processamento no último ciclo, sem alterar os prompts-fonte, o mapa de 54 arquivos e os testes atuais."

## Contexto e Problema

- O Eda Archetype é um archetype (molde que gera um projeto de aplicação a partir de um comando) Maven que gera módulos de aplicação Java (raiz e filhos de domínio: `domain-root` e `domain-child`) a partir de flags (opções que ligam ou desligam uma capacidade) e de um contrato (objeto JSON — JavaScript Object Notation, formato de texto para dados estruturados — que descreve os dados entregues pelo módulo). O artefato distribuído em JAR (Java ARchive — arquivo empacotado que reúne o artefato e seus recursos) leva um procedimento empacotado (conjunto de instruções lido pelo agente de código — programa que lê o procedimento e executa a geração — para executar a geração).
- O ciclo de geração tem três etapas: pré-processamento (conjunto de etapas de leitura e preparação antes da geração), processamento (etapa em que o Maven — ferramenta que compila o projeto e executa a geração — gera o módulo) e pós-processamento (etapa que ajusta pastas e arquivos depois da geração, feita em Groovy — linguagem de programação usada nos scripts do pós-processamento). O build (processo de compilar, testar e empacotar o artefato) produz o artefato distribuído.
- O pré-processamento vive em `llm-maven-flags-inference/` com 54 arquivos (48 Markdown — formato de texto simples com marcações leves — e 6 JSON) em 13 subpastas, com distribuição 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5. O mapa (documento que lista os arquivos do procedimento e fixa a ordem de execução) do caminho `01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md` é o inventário (lista completa e ordenada dos arquivos do procedimento) único e a fonte única da ordem global, com 43 documentos (41 prompts executáveis e 2 de enquadramento). Os 6 JSON de `12-templates-de-contrato` são exemplos de dados, não prompts (arquivos de instrução que o agente lê e executa em uma etapa). A pasta `13-referencias-normativas-do-procedimento` reúne 5 referências normativas (A1 a A5). O processamento usa `mvn archetype:generate` com 29 flags e 13 filesets (conjuntos de arquivos que o archetype copia para o projeto gerado).
- O pós-processamento já tem a flag `show_archetype_post_generate_log` (padrão `false`), que imprime o relatório de deleção e renomeação. A constitution (conjunto de princípios do projeto) exige capacidade opcional controlada por flag, convenção fixa de nomes para artefatos de extensão, código gerado organizado por funcionalidade, binding duplo de configuração, credenciais nunca no repositório e validação de reinstalação limpa antes de culpar o código.
- O problema: hoje são muitos prompts espalhados em categorias e não há como saber, olhando o resultado, se todos foram lidos. O mantenedor precisa de certeza auditável de que, em um ciclo de geração, o agente percorreu todos os prompts do pré-processamento, nas subpastas de `llm-maven-flags-inference/`, sem pular nenhum.
- A solução deve dar evidência, não confiança: cada prompt termina exibindo um selo único (código curto único que comprova que o prompt foi aberto até o fim), e o conjunto de selos recebidos é confrontado com o inventário esperado. O mecanismo funciona em qualquer harness (ambiente onde o agente executa; por exemplo OpenCode ou Spec Kit), sem depender de log de ferramenta do harness. Deve ser acionado só quando o usuário quiser: um switch (chave de liga e desliga) no prompt inicial liga o relatório; desligado, o fluxo é o de hoje. Guarda-se apenas o último ciclo (o arquivo é sobrescrito), sem histórico.
- O relatório cobre as três etapas no mesmo registro: pré-processamento, processamento e pós-processamento. O resultado final é uma tabela única com etapa, selo, status, contagem de recebidos/esperados e “bate / não bate”. O mecanismo prova que cada prompt foi aberto até o fim e percorrido; não prova que o modelo de linguagem (LLM — Large Language Model — modelo de linguagem que interpreta texto e gera respostas) pensou em cada regra.
- O texto-fonte dos prompts não pode mudar, e o mapa de 54 arquivos e os testes atuais não podem quebrar. O trabalho é organizado em 5 fases (etapas fechadas da entrega, com resultado próprio), descritas nas user stories abaixo.

## Clarifications

### Session 2026-12-21

- Q: Quais arquivos devem ser obrigatórios em todo ciclo de geração? → A: Os 43 documentos da ordem global.
- Q: Como tratar os prompts condicionais e sob-demanda no relatório? → A: Listar todos, marcando os não aplicáveis.
- Q: Onde gravar o registro do último ciclo? → A: Em pasta fixa de trabalho do agente.
- Q: Com `relatorio_etapas` ligado, o log do pós-processamento liga automaticamente? → A: Sim, liga automaticamente.
- Q: Quando faltar um selo obrigatório, o que deve acontecer? → A: Mostrar e perguntar ao usuário.
- Q: Como deve ser decidido que um arquivo condicional ou sob-demanda foi acionado em um ciclo? → A: O manifesto declara a condição objetiva de acionamento de cada arquivo (por exemplo, forma do contrato ou citação da referência) e o agente a avalia no ciclo.
- Q: Quando um prompt condicional ou sob-demanda acionado fica sem selo no registro, isso deve impedir o resultado “bate”? → A: Sim; todo prompt acionado sem selo conta como falta e o resultado é “não bate”.
- Q: Onde o selo deve aparecer para o operador quando o switch `relatorio_etapas` está ligado? → A: Na resposta do agente a cada prompt e também no registro do último ciclo.
- Q: Depois que o agente mostrar a falta de um selo obrigatório e perguntar ao usuário, o que deve acontecer com o ciclo? → A: A resposta do usuário decide: parar o ciclo ou continuar; se continuar, o resultado permanece “não bate” e a decisão é registrada.
- Q: O registro e a tabela podem exibir o comando Maven completo, incluindo os valores das flags derivadas do contrato? → A: O registro local guarda o comando completo; a tabela exibida mostra o comando sem os valores das flags, mais o código de saída.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Auditoria mínima ponta a ponta (Priority: P1)

Como operador (pessoa que fornece o prompt e a spec), quando ligo o switch `relatorio_etapas` no prompt inicial, quero obter de ponta a ponta a prova de que os 43 documentos obrigatórios foram percorridos e ver a tabela única de conferência, para não depender da confiança de que o agente leu tudo.

**Why this priority**: é a menor fatia que já entrega valor de ponta a ponta (MVP — Minimum Viable Product, menor parte que já entrega utilidade completa): selo e manifesto no build, switch no prompt inicial, registro do último ciclo e tabela de conferência. Sem ela, as demais fases não têm base.

**Independent Test**: executar o build, conferir o JAR e o manifesto, rodar um ciclo com o switch desligado e outro com o switch ligado, e conferir o registro e a tabela única.

**Objetivo**: entregar a menor fatia que já dá ao operador certeza auditável de ponta a ponta: selo e manifesto no build, switch no prompt inicial, registro do último ciclo e tabela de conferência.

**Entra**:
- selo curto e único por prompt, derivado de caminho e conteúdo (hash — resumo digital curto calculado a partir do conteúdo do arquivo), anexado como última linha da cópia empacotada no JAR, com os arquivos-fonte intactos;
- manifesto (lista de referência com caminho, selo, ordem e política de cada prompt) com caminho, selo, ordem e política, fora de `llm-maven-flags-inference/`;
- switch `relatorio_etapas` no prompt inicial, padrão desligado, mantendo o fluxo atual quando desligado;
- quando ligado, ao final de cada prompt o agente exibe o selo na resposta e anexa uma linha por prompt ao registro do último ciclo (arquivo único que guarda os selos e etapas do ciclo mais recente e é sobrescrito no ciclo seguinte) no momento da leitura, em arquivo único na pasta fixa de trabalho do agente, sobrescrito a cada ciclo;
- verificador determinístico (script — programa curto que executa uma tarefa — que compara o registro com o manifesto e gera sempre a mesma resposta para a mesma entrada) que gera a tabela única com etapa, caminho, selo, status, contagem de recebidos/esperados e “bate / não bate”;
- funcionamento em qualquer harness, sem log de ferramenta.

**Fica para a fase seguinte**: classificar e exibir os prompts condicionais e sob-demanda como não aplicáveis, conforme a política (regra que define quando um prompt é obrigatório, condicional ou sob demanda).

**Resultado mensurável**: com o switch ligado, 100% dos 43 documentos obrigatórios têm linha de selo no registro e aparecem na tabela; quando todos foram lidos, a contagem recebidos/esperados é 43/43 e o resultado é “bate”; existe 1 arquivo de registro por ciclo, sobrescrito no ciclo seguinte; com o switch desligado, 0 mudança no fluxo atual.

**Aceite**: o build gera selo e manifesto determinísticos; os arquivos-fonte dos prompts permanecem idênticos; a contagem de 54 arquivos e o mapa são preservados; o fluxo ligado e desligado é demonstrável; a tabela única é exibida ao final.

**Acceptance Scenarios**:

1. **Given** o build concluído, **When** o JAR é inspecionado, **Then** cada prompt tem um selo único como última linha da cópia empacotada, o manifesto cobre caminho, selo, ordem e política fora de `llm-maven-flags-inference/`, e os arquivos-fonte permanecem idênticos.
2. **Given** o switch `relatorio_etapas` desligado, **When** um ciclo normal é executado, **Then** o fluxo e o resultado atuais não mudam.
3. **Given** o switch ligado e os 43 documentos obrigatórios lidos, **When** o ciclo termina, **Then** cada selo foi exibido na resposta do agente, o registro contém os 43 selos em um único arquivo na pasta fixa do agente e a tabela mostra 43/43 e “bate”.
4. **Given** um segundo ciclo com o switch ligado, **When** ele começa, **Then** o registro do ciclo anterior é sobrescrito e apenas o novo ciclo permanece.

---

### User Story 2 - Fase 2 — Política de cobertura e prompts não aplicáveis (Priority: P2)

Como mantenedor do archetype, quero que todos os arquivos do procedimento sejam classificados por política e que os condicionais e sob-demanda apareçam no relatório, para distinguir o que é obrigatório do que não foi acionado neste ciclo.

**Why this priority**: sem a política, a contagem de esperados mistura prompts obrigatórios com exemplos e referências que nem sempre se aplicam, gerando falsas faltas ou falsos “bate”.

**Independent Test**: ler o manifesto e a tabela de um ciclo e conferir que os 54 arquivos aparecem uma única vez, classificados em exatamente uma política, com os não acionados marcados como “não aplicável”.

**Objetivo**: classificar todos os arquivos do procedimento por política e mostrar no relatório os condicionais e sob-demanda como não aplicáveis quando não acionados.

**Entra**:
- política `sempre` para os 43 documentos da ordem global, obrigatórios em todo ciclo;
- política `condicional` para os 6 JSON de templates de contrato;
- política `sob-demanda` para as 5 referências normativas;
- manifesto registrando a política de cada arquivo, a condição objetiva de acionamento quando condicional ou sob-demanda, e a ordem;
- relatório listando todos os prompts, com os condicionais e sob-demanda não acionados marcados como “não aplicável” e os acionados entrando como lidos;
- contagem de esperados refletindo a política, com os 43 obrigatórios sempre cobrados e os demais listados sem contar como falta quando não aplicáveis.

**Fica para a fase seguinte**: o comportamento de falta de selo obrigatório e os cenários de falha do verificador.

**Resultado mensurável**: 100% dos 54 arquivos classificados em exatamente uma política; 100% dos arquivos listados no relatório; 0 condicional ou sob-demanda não acionado aparece como falta; 0 arquivo da pasta fora do manifesto; contagem de 54 arquivos (48 Markdown, 6 JSON) preservada.

**Aceite**: manifesto e relatório distinguem `sempre`, `condicional` e `sob-demanda`; itens não acionados exibem “não aplicável”; os 43 obrigatórios continuam sendo o critério de “bate”.

**Acceptance Scenarios**:

1. **Given** os 54 arquivos do procedimento, **When** o manifesto é lido, **Then** cada arquivo aparece uma única vez, com caminho, selo, ordem e exatamente uma política.
2. **Given** um ciclo em que nenhum prompt condicional ou sob-demanda foi acionado, **When** a tabela é gerada, **Then** esses itens aparecem como “não aplicável” e não contam como falta, e o critério de “bate” continua sendo os 43 obrigatórios.
3. **Given** um prompt condicional ou sob-demanda acionado no ciclo, **When** ele é lido, **Then** aparece como lido com o selo correspondente.
4. **Given** a pasta `llm-maven-flags-inference/`, **When** ela é contada, **Then** continua com 54 arquivos (48 Markdown, 6 JSON) e nenhum arquivo novo foi criado dentro dela.
5. **Given** um prompt condicional ou sob-demanda acionado e sem selo no registro, **When** a tabela é gerada, **Then** ele conta como falta e o resultado é “não bate”.

---

### User Story 3 - Fase 3 — Falha de selo obrigatório e robustez do verificador (Priority: P3)

Como operador, quero que o verificador detecte selos faltando, fora de ordem ou inválidos e que a falta de um selo obrigatório seja mostrada e me pergunte o que fazer, para que nenhuma lacuna passe como sucesso.

**Why this priority**: uma auditoria que esconde falhas não dá certeza; o comportamento de falha é o que transforma a tabela em evidência confiável.

**Independent Test**: simular registro completo, registro com selo obrigatório faltando, selos fora de ordem e selo inválido, e conferir em cada caso a tabela, o código de saída e a pergunta ao usuário.

**Objetivo**: tornar o verificador robusto a falhas e definir o comportamento quando falta selo obrigatório.

**Entra**:
- verificação de selos recebidos, faltando, fora de ordem e inválidos (selo que não confere com o manifesto);
- saída com erro (código diferente de zero) quando faltar qualquer prompt da política `sempre`;
- quando faltar selo obrigatório, mostrar a falha e perguntar ao usuário o que fazer, sem esconder a falta nem concluir como “bate”; a resposta do usuário decide entre parar o ciclo ou continuar, e, se continuar, o resultado permanece “não bate” e a decisão é registrada;
- tabela única destacando a falta, a contagem de recebidos/esperados e o resultado “não bate”.

**Fica para a fase seguinte**: incluir o processamento e o pós-processamento no mesmo relatório.

**Resultado mensurável**: 100% dos cenários de teste (completo, faltando, fora de ordem e selo inválido) produzem a tabela e o código de saída esperados; 0 caso de falta obrigatória marcado como “bate”; 100% dos casos de falta obrigatória acionam a pergunta ao usuário.

**Aceite**: os cenários de falha são testados; o verificador é determinístico; a falta obrigatória é sempre visível e seguida de pergunta ao usuário.

**Acceptance Scenarios**:

1. **Given** um registro sem um selo obrigatório, **When** o verificador é executado, **Then** ele sai com erro, a tabela mostra a falta, a contagem recebidos/esperados e “não bate”, o usuário é perguntado sobre o que fazer e a resposta decide entre parar o ciclo ou continuar; se continuar, o resultado permanece “não bate” e a decisão é registrada.
2. **Given** selos obrigatórios fora da ordem global, **When** o verificador é executado, **Then** a tabela identifica os selos fora de ordem e o resultado não é “bate”.
3. **Given** um selo que não confere com o manifesto, **When** o verificador é executado, **Then** a tabela identifica o selo inválido e o resultado não é “bate”.
4. **Given** os 43 selos obrigatórios válidos e na ordem, **When** o verificador é executado, **Then** ele sai com sucesso e a tabela mostra 43/43 e “bate”.

---

### User Story 4 - Fase 4 — Relatório das três etapas (Priority: P4)

Como operador, quero o mesmo relatório com pré-processamento, processamento e pós-processamento, para conferir o ciclo completo em uma única tabela, com o log do pós-processamento ligado automaticamente quando o switch está ligado.

**Why this priority**: a auditoria do pré-processamento já é útil, mas a confiança no ciclo completo exige ver também o que o Maven executou e o que o pós-processamento fez.

**Independent Test**: executar um ciclo com o switch ligado e outro com o switch desligado; conferir que a tabela do ciclo ligado mostra as três etapas, o comando, o código de saída e o log do pós-processamento, e que o ciclo desligado não muda.

**Objetivo**: cobrir as três etapas da geração no mesmo relatório: pré-processamento, processamento e pós-processamento.

**Entra**:
- no processamento, registrar o comando Maven completo no registro local e exibir na tabela o comando sem os valores das flags, mais o código de saída;
- no pós-processamento, com `relatorio_etapas` ligado, ligar automaticamente a flag `show_archetype_post_generate_log` existente e adicionar o log ao relatório, sem criar flag nova no catálogo Maven;
- registro e tabela única recebendo as linhas das três etapas, com selo e status próprios quando houver.

**Fica para a fase seguinte**: fechar o fluxo de uso e a prova de preservação do legado.

**Resultado mensurável**: em ciclo com o switch ligado, a tabela única mostra as três etapas (pré-processamento, processamento e pós-processamento); 100% dos ciclos com o switch ligado exibem o comando, o código de saída e o log do pós-processamento; 0 flag nova no catálogo Maven; o switch desligado não altera o fluxo.

**Aceite**: a tabela única consolida as três etapas; o log do pós-processamento aparece automaticamente com o switch ligado; o pós-processador só é tocado para reaproveitar a flag existente.

**Acceptance Scenarios**:

1. **Given** um ciclo com o switch ligado, **When** o relatório é emitido, **Then** a tabela única mostra as três etapas: pré-processamento, processamento (comando sem os valores das flags e código de saída) e pós-processamento.
2. **Given** o switch ligado e `show_archetype_post_generate_log` desligada, **When** o pós-processamento roda, **Then** a flag é ligada automaticamente e o log do pós-processamento aparece no relatório.
3. **Given** o switch desligado, **When** o ciclo roda, **Then** o fluxo não muda e nenhuma flag nova é adicionada ao catálogo Maven.
4. **Given** o catálogo Maven, **When** ele é comparado antes e depois da mudança, **Then** continua com as mesmas 29 flags.

---

### User Story 5 - Fase 5 — Fluxo em qualquer harness e preservação do legado (Priority: P5)

Como mantenedor do archetype, quero que o fluxo funcione em qualquer harness e que os prompts-fonte, o mapa de 54 arquivos e os testes atuais permaneçam válidos, para fechar a entrega sem regressão.

**Why this priority**: é a última fase; fecha o uso ponta a ponta e prova que a auditoria não alterou o produto nem o procedimento existente.

**Independent Test**: executar o fluxo ligado e desligado em mais de um harness usando apenas instrução e script; comparar os prompts-fonte, o mapa e os testes atuais; conferir o JAR instalado.

**Objetivo**: fechar o fluxo de uso em qualquer harness e comprovar que o texto-fonte dos prompts, o mapa de 54 arquivos e os testes atuais permanecem válidos.

**Entra**:
- instrução do switch no prompt inicial e no procedimento, orientando exibir o selo ao final, anotar incrementalmente, ligar o log do pós-processamento, rodar o verificador e mostrar a tabela única;
- declaração explícita do limite (prova que o prompt foi aberto até o fim e percorrido; não prova que a LLM pensou em cada regra);
- verificação de que os prompts-fonte não mudaram e de que o mapa de 54 arquivos (48 Markdown, 6 JSON) e a ordem global de 43 documentos são preservados;
- testes atuais passando;
- cobertura de testes para selos, manifesto, verificador, switch e integração das três etapas;
- conferência do JAR instalado;
- ausência de histórico de ciclos e de dependência de log de ferramenta do harness.

**Fica para a fase seguinte**: não há fase seguinte; esta é a última fase.

**Resultado mensurável**: 100% das verificações atuais e novas passando; 0 alteração no texto-fonte dos prompts; 54 arquivos e 43 documentos preservados; 1 arquivo de registro do último ciclo sobrescrito por ciclo; 0 dependência de harness; fluxo demonstrável em OpenCode e Spec Kit usando apenas instrução e script.

**Aceite**: o fluxo ligado e desligado é demonstrado em mais de um harness; as provas de impacto passam; o JAR instalado contém selos e manifesto; o limite da prova fica documentado.

**Acceptance Scenarios**:

1. **Given** o mesmo procedimento em dois harness diferentes, **When** o switch é ligado, **Then** o fluxo funciona usando apenas instrução e script, sem log de ferramenta do harness.
2. **Given** os prompts-fonte, o mapa e os testes atuais, **When** a entrega é comparada com o estado anterior, **Then** há 0 alteração no texto-fonte dos prompts, o mapa mantém 54 arquivos (48 Markdown, 6 JSON) e 43 documentos, e os testes atuais passam.
3. **Given** o JAR instalado, **When** ele é inspecionado, **Then** contém os selos nas cópias empacotadas e o manifesto fora de `llm-maven-flags-inference/`.
4. **Given** o relatório do ciclo, **When** ele é lido, **Then** o limite da prova está declarado: prova que o prompt foi aberto até o fim e percorrido, não prova que a LLM pensou em cada regra.

### Edge Cases

- Um registro ausente, vazio ou ilegível: o verificador trata como 0 selos recebidos, mostra 0/43, “não bate” e sai com código 1.
- Um selo obrigatório ausente: a tabela mostra a falta, o resultado é “não bate”, o código de saída é diferente de zero e o usuário é perguntado sobre o que fazer; a resposta decide entre parar o ciclo ou continuar, e a decisão é registrada.
- Selos fora de ordem ou selos inválidos (que não conferem com o manifesto): a tabela identifica o problema e o resultado não é “bate”.
- Um prompt condicional ou sob-demanda não acionado: aparece como “não aplicável” e não conta como falta; quando acionado, entra como lido; se acionado e sem selo, conta como falta e o resultado é “não bate”.
- Um novo ciclo com o switch ligado: o registro do ciclo anterior é sobrescrito; nenhum histórico é mantido.
- O switch ausente, desligado ou com valor inválido: prevalece o padrão desligado e o fluxo atual não muda.
- Manifesto ausente, incompleto ou fora de sincronia com a pasta: a verificação não declara “bate” e aponta a divergência.
- Um arquivo novo, removido ou renomeado em `llm-maven-flags-inference/` sem atualização do mapa e do manifesto: a contagem e o mapa acusam a divergência e o build falha.
- JAR instalado antigo, sem selos ou sem manifesto: a conferência do artefato instalado falha e exige reinstalação limpa, conforme a constitution.
- `target/` e `graphify-out/`: são saídas geradas e ficam fora do trajeto; não são editadas.
- Os 6 JSON de `12-templates-de-contrato`: o conteúdo permanece intacto.
- Comando Maven com flags derivadas do contrato: o registro local guarda o comando completo; a tabela exibida mostra o comando sem os valores das flags e o código de saída.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: O build MUST gerar um selo curto e único por prompt, derivado de forma determinística do caminho e do conteúdo do arquivo.
- **FR-002**: O selo MUST ser anexado como última linha apenas da cópia empacotada no JAR; os arquivos-fonte dos prompts MUST permanecer idênticos.
- **FR-003**: O manifesto MUST conter caminho, selo, ordem, política e, quando condicional ou sob-demanda, a condição objetiva de acionamento de 100% dos 54 arquivos, e MUST ficar fora de `llm-maven-flags-inference/`, preservando a contagem de 54 arquivos na pasta.
- **FR-004**: A política MUST classificar os 43 documentos da ordem global como `sempre`, os 6 JSON de templates de contrato como `condicional` e as 5 referências normativas como `sob-demanda`.
- **FR-005**: O manifesto MUST preservar a ordem global dos 43 documentos; o mapa MUST continuar sendo a fonte única do inventário e da ordem.
- **FR-006**: O switch `relatorio_etapas` MUST ser declarado no prompt inicial e MUST ter padrão desligado; desligado, o fluxo atual MUST permanecer inalterado.
- **FR-007**: Com o switch ligado, cada prompt MUST terminar com o selo no texto empacotado, o agente MUST exibir esse selo na resposta de cada prompt e MUST anexar uma linha por prompt ao registro do último ciclo no momento da leitura (incremental).
- **FR-008**: O registro do último ciclo MUST ser um arquivo único em pasta fixa de trabalho do agente, sobrescrito a cada ciclo, sem histórico.
- **FR-009**: O relatório MUST listar todos os arquivos; o agente MUST avaliar a condição objetiva de acionamento declarada no manifesto para prompts condicionais e sob-demanda; os não acionados MUST aparecer como “não aplicável”, e os acionados MUST entrar como lidos.
- **FR-010**: A contagem de esperados MUST sempre cobrar os 43 documentos obrigatórios; condicionais e sob-demanda não acionados MUST NOT contar como falta; todo prompt condicional ou sob-demanda acionado sem selo MUST contar como falta; o resultado “bate” MUST exigir os 43 selos obrigatórios válidos e na ordem e nenhum acionado sem selo.
- **FR-011**: O verificador determinístico MUST comparar o registro com o manifesto e classificar selos recebidos, faltando, fora de ordem e inválidos, produzindo sempre a mesma resposta para a mesma entrada.
- **FR-012**: O verificador MUST gerar uma tabela única com etapa, caminho, selo, status, contagem de recebidos/esperados e “bate / não bate”.
- **FR-013**: O verificador MUST sair com código diferente de zero quando faltar qualquer prompt da política `sempre` ou qualquer prompt condicional ou sob-demanda acionado, e MUST NOT marcar “bate” nesse caso.
- **FR-014**: Quando faltar selo obrigatório, o agente MUST mostrar a falha e perguntar ao usuário o que fazer, sem esconder a falta; a resposta do usuário MUST decidir entre parar o ciclo ou continuar; se continuar, o resultado MUST permanecer “não bate” e a decisão MUST ser registrada no registro do último ciclo e exibida na tabela única.
- **FR-015**: O registro local MUST guardar, na etapa de processamento, o comando Maven completo e o código de saída; a tabela exibida MUST mostrar o comando sem os valores das flags e o código de saída.
- **FR-016**: O relatório MUST incluir a etapa de pós-processamento reaproveitando `show_archetype_post_generate_log`; com `relatorio_etapas` ligado, essa flag MUST ser ligada automaticamente, sem criar flag nova no catálogo Maven.
- **FR-017**: O registro e a tabela única MUST consolidar as três etapas: pré-processamento, processamento e pós-processamento.
- **FR-018**: Com o switch ligado, o agente MUST executar o verificador e mostrar a tabela única ao final do ciclo.
- **FR-019**: O mecanismo MUST funcionar em qualquer harness usando apenas instrução e script, sem depender de log de ferramenta do harness.
- **FR-020**: O limite da prova MUST ficar explícito: prova que cada prompt foi aberto até o fim e percorrido; não prova que a LLM pensou em cada regra.
- **FR-021**: O texto-fonte dos prompts MUST NOT ser alterado; o mapa de 54 arquivos (48 Markdown, 6 JSON), a ordem global de 43 documentos e o conteúdo dos 6 JSON MUST ser preservados; os testes atuais MUST continuar passando.
- **FR-022**: As novas peças (selos, manifesto, verificador, switch e integração das três etapas) MUST ter testes e verificações; o JAR instalado MUST conter os selos e o manifesto.
- **FR-023**: `target/` e `graphify-out/` MUST NOT ser editados; o comportamento de geração do archetype MUST permanecer o mesmo.
- **FR-024**: Não deve existir histórico de ciclos nem flag nova no catálogo Maven; apenas o registro do último ciclo é mantido.
- **FR-025**: A instrução do switch MUST existir no prompt inicial e no procedimento empacotado, sem alterar os arquivos-fonte dos prompts.

### Key Entities

- **Selo**: código curto único que comprova que o prompt foi aberto até o fim; fica na última linha da cópia empacotada no JAR, é exibido na resposta do agente a cada prompt e é gravado no registro do último ciclo.
- **Manifesto**: lista de referência com caminho, selo, ordem, política e condição objetiva de acionamento (quando condicional ou sob-demanda) de cada um dos 54 arquivos, fora de `llm-maven-flags-inference/`.
- **Política**: classificação de cada arquivo em `sempre` (43 documentos obrigatórios), `condicional` (6 JSON) ou `sob-demanda` (5 referências normativas).
- **Registro do último ciclo**: arquivo único, em pasta fixa de trabalho do agente, com uma linha por prompt lido e as linhas de processamento e pós-processamento; sobrescrito a cada ciclo.
- **Verificador determinístico**: script que compara o registro com o manifesto e produz a tabela única e o código de saída.
- **Tabela única**: resultado da conferência com etapa, caminho, selo, status, contagem recebidos/esperados e “bate / não bate”; na etapa de processamento mostra o comando sem os valores das flags e o código de saída.
- **Switch `relatorio_etapas`**: chave declarada no prompt inicial, padrão desligado, que liga a coleta, o log do pós-processamento e o relatório.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 100% dos prompts têm selo único e entrada no manifesto; 0 prompt sem selo ou sem política.
- **SC-002**: 0 alteração no texto-fonte dos prompts; 0 alteração no conteúdo dos 6 JSON; 54 arquivos (48 Markdown, 6 JSON) e a ordem global de 43 documentos preservados.
- **SC-003**: Com o switch desligado, 0 mudança observável no fluxo; com o switch ligado e todos os obrigatórios lidos, 100% dos 43 selos obrigatórios aparecem no registro na ordem e a contagem é 43/43.
- **SC-004**: 100% dos 54 arquivos classificados em exatamente uma política e listados no relatório; 0 condicional ou sob-demanda não acionado contado como falta.
- **SC-005**: Em 100% dos ciclos completos o resultado é “bate”; em 100% dos casos de falta de selo obrigatório ou de prompt condicional ou sob-demanda acionado o resultado é “não bate” e o código de saída é diferente de zero; nos casos de falta de selo obrigatório o usuário é perguntado.
- **SC-006**: 100% dos cenários de selos fora de ordem e selos inválidos são identificados pela tabela e não resultam em “bate”.
- **SC-007**: Em 100% dos ciclos com o switch ligado, a tabela única mostra as três etapas, o comando sem os valores das flags, o código de saída e o log do pós-processamento; 0 flag nova no catálogo Maven.
- **SC-008**: O mecanismo funciona em pelo menos 2 harness diferentes usando apenas instrução e script, com 0 dependência de log de ferramenta do harness.
- **SC-009**: Existe 1 único arquivo de registro por ciclo na pasta fixa do agente, sobrescrito no ciclo seguinte, com 0 histórico de ciclos mantido.
- **SC-010**: 100% das verificações atuais e novas passam; o JAR instalado contém selos e manifesto; 0 edição em `target/` e `graphify-out/`.
- **SC-011**: 100% do relatório e das instruções de uso declaram o limite da prova: prova que o prompt foi aberto até o fim e percorrido, não prova que a LLM pensou em cada regra.
- **SC-012**: Com o switch ligado, 100% dos selos são exibidos na resposta do agente a cada prompt e gravados no registro do último ciclo no momento da leitura.
- **SC-013**: Em 100% dos casos de falta de selo obrigatório, a resposta do usuário é aplicada (parar ou continuar) e registrada; quando ele escolhe continuar, 100% dos casos mantêm “não bate” e exibem a decisão na tabela única.

## Assumptions

- Os prompts-fonte ficam iguais; o conteúdo dos 6 JSON de templates de contrato permanece intacto.
- A instrução do switch e a exibição do selo não alteram o texto-fonte dos prompts; elas acompanham a cópia empacotada e o prompt inicial entregue pelo operador.
- O mapa de 54 arquivos continua sendo a fonte única do inventário e da ordem global de 43 documentos; os 43 documentos são obrigatórios em todo ciclo.
- Os prompts condicionais e sob-demanda são listados no relatório e marcados como “não aplicável” quando não acionados.
- O switch `relatorio_etapas` é declarado pelo operador no prompt inicial e tem padrão desligado. O prompt inicial é externo ao repositório e o modelo com o switch fica documentado no `README.md`.
- O registro do último ciclo vive em pasta fixa de trabalho do agente e é sobrescrito a cada ciclo.
- Os selos são gerados no build de forma determinística.
- O relatório é sob demanda e não mantém histórico de ciclos.
- O mecanismo funciona em qualquer harness, sem depender de log de ferramenta do harness.
- O pós-processamento reaproveita `show_archetype_post_generate_log` sem nova flag no catálogo Maven.
- O registro local é um artefato de trabalho do agente e a tabela exibida evita expor os valores das flags derivadas do contrato.
- `target/` e `graphify-out/` são saídas geradas, ficam fora do trajeto e não são editadas.
- A mesma entrada produz os mesmos selos e o mesmo resultado de verificação.
- A constitution não conflita com a mudança e permanece inalterada; o mantenedor único aprova a entrega.

## Out of Scope

- Guardar histórico de ciclos.
- Provar que a LLM pensou ou interpretou cada regra.
- Depender de log de ferramenta do harness.
- Alterar o texto-fonte dos prompts.
- Criar flag nova no catálogo Maven.
- Alterar o conteúdo dos 6 JSON de templates de contrato.
- Editar `target/` ou `graphify-out/`.
- Mudar o comportamento de geração do archetype.
- Corrigir problemas alheios à auditoria de selos e etapas.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Contexto e Problema |
| Agente de código | Programa que lê o procedimento e executa a geração. | Contexto e Problema |
| LLM | Large Language Model; modelo de linguagem que interpreta texto e gera respostas. | Contexto e Problema |
| Prompt | Arquivo de instrução que o agente lê e executa em uma etapa. | Contexto e Problema |
| Pré-processamento | Conjunto de etapas de leitura e preparação antes da geração. | Contexto e Problema |
| Selo | Código curto único que comprova que o prompt foi aberto até o fim. | Contexto e Problema |
| Inventário | Lista completa e ordenada dos arquivos do procedimento. | Contexto e Problema |
| Harness | Ambiente onde o agente executa; por exemplo OpenCode ou Spec Kit. | Contexto e Problema |
| Switch | Chave de liga e desliga. | Contexto e Problema |
| Maven | Ferramenta que compila o projeto e executa a geração. | Contexto e Problema |
| Processamento | Etapa em que o Maven gera o módulo. | Contexto e Problema |
| Groovy | Linguagem de programação usada nos scripts do pós-processamento. | Contexto e Problema |
| Pós-processamento | Etapa que ajusta pastas e arquivos depois da geração. | Contexto e Problema |
| Build | Processo de compilar, testar e empacotar o artefato. | Contexto e Problema |
| JAR | Java ARchive; arquivo empacotado que reúne o artefato e seus recursos. | Contexto e Problema |
| Manifesto | Lista de referência com caminho, selo, ordem e política de cada prompt. | Contexto e Problema |
| Política | Regra que define quando um prompt é obrigatório, condicional ou sob demanda. | Contexto e Problema |
| Registro do último ciclo | Arquivo único que guarda os selos e etapas do ciclo mais recente e é sobrescrito no ciclo seguinte. | Contexto e Problema |
| Verificador determinístico | Script que compara o registro com o manifesto e gera sempre a mesma resposta para a mesma entrada. | Contexto e Problema |
| Script | Programa curto que executa uma tarefa. | Contexto e Problema |
| Flag | Opção que liga ou desliga uma capacidade. | Contexto e Problema |
| Mapa | Documento que lista os arquivos do procedimento e fixa a ordem de execução. | Contexto e Problema |
| Contrato | Objeto JSON que descreve os dados entregues pelo módulo. | Contexto e Problema |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Contexto e Problema |
| Procedimento empacotado | Conjunto de instruções lido pelo agente de código para executar a geração. | Contexto e Problema |
| Markdown | Formato de texto simples com marcações leves. | Contexto e Problema |
| Fileset | Conjunto de arquivos que o archetype copia para o projeto gerado. | Contexto e Problema |
| Constitution | Conjunto de princípios do projeto. | Contexto e Problema |
| Fase | Etapa fechada da entrega, com resultado próprio. | Contexto e Problema |
| Hash | Resumo digital curto calculado a partir do conteúdo do arquivo. | User Story 1 |
