/speckit.implement

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📊 PROGRESSO · TASKS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tasks: specs/037-auditoria-das-03-fases-de-processamento/tasks.md
Modo: FASEADO (0 de 5 fases de feature concluídas)
Fase inicial desta execução: Fase 1 — Auditoria mínima ponta a ponta (Phase 3)

1. Contexto da feature
Feature: Auditoria dos Selos e Etapas do Pré-processamento
Plan: specs/037-auditoria-das-03-fases-de-processamento/plan.md
Spec: specs/037-auditoria-das-03-fases-de-processamento/spec.md
Tasks: specs/037-auditoria-das-03-fases-de-processamento/tasks.md
Objetivo: Executar a feature (funcionalidade entregue em uma rodada de trabalho) descrita na spec 037 (especificação da feature; descrição do que deve ser entregue), seguindo o plan (plano técnico da feature) e o tasks.md (lista de tarefas), em fases (fatias implementáveis, testáveis e demonstráveis do use case — caso de uso, tarefa que o sistema resolve), com testes e sem alterar os arquivos protegidos do procedimento.

Termos usados neste texto: **archetype** (molde que gera um projeto de aplicação a partir de um comando), **constitution** (conjunto de princípios do projeto), **user story** (descrição curta de uma necessidade do usuário; aqui cada fase é uma user story), **Setup** (conjunto inicial de tarefas de preparação do projeto), **Foundational** (conjunto de tarefas básicas que bloqueia as fases de user story), **Polish** (fase final de acabamento e validações cruzadas), **Mapa de fases** (tabela que liga cada fase da feature à fase de tarefas e à user story), **PHASE-MAP v1** (bloco do tasks.md que contém o Mapa de fases no formato versão 1), **fase de tarefas** (fase do tasks.md que agrupa tarefas; aqui Phase 1 a Phase 8), **faseado** (dividido em fases; neste texto, o modo FASEADO executa as fases em ordem), **TDD** (Test-Driven Development; desenvolvimento guiado por testes: escrever o teste antes do código), **Implement** (execução das tarefas do tasks.md pelo agente de código), **agente de código** (programa que lê o procedimento e executa a geração), **harness** (ambiente onde o agente de código executa; por exemplo OpenCode ou Spec Kit), **ferramenta question** (recurso do ambiente para fazer uma pergunta com opções ao usuário), **pré-processamento** (conjunto de etapas de leitura e preparação antes da geração), **selo** (código curto único que comprova que o prompt foi aberto até o fim), **prompt** (arquivo de instrução que o agente lê e executa em uma etapa), **manifesto** (lista de referência com caminho, selo, ordem e política de cada prompt), **política** (regra que define quando um prompt é obrigatório, condicional ou sob demanda), **registro do último ciclo** (arquivo único que guarda os selos e etapas do ciclo mais recente e é sobrescrito no ciclo seguinte), **verificador determinístico** (script que compara o registro com o manifesto e gera sempre a mesma resposta para a mesma entrada), **script** (programa curto que executa uma tarefa), **processamento** (etapa em que o Maven gera o módulo), **pós-processamento** (etapa que ajusta pastas e arquivos depois da geração), **Maven** (ferramenta que compila, testa e empacota projetos escritos em Java), **Java** (linguagem de programação), **Groovy** (linguagem de programação usada nos scripts do build e do pós-processamento), **build** (processo de compilar, testar e empacotar o artefato), **JAR** (Java ARchive; arquivo empacotado que reúne o artefato e seus recursos), **Gate de Snapshot** (verificação final obrigatória que executa hooks e registra o snapshot do repositório), **hook** (gatilho automático configurado em arquivo de extensões do projeto), **snapshot** (registro automático do estado do repositório em um commit), **commit** (registro de mudanças no Git — sistema de controle de versão) e **Glossário** (lista de termos com explicação simples).

2. Ordem de parada
- Setup e Foundational: pré-requisito, sem parada.
- Fases de feature (parar após cada uma):
  1. Fase 1 — Auditoria mínima ponta a ponta → Phase 3 · pendente
  2. Fase 2 — Política de cobertura e prompts não aplicáveis → Phase 4 · pendente
  3. Fase 3 — Falha de selo obrigatório e robustez do verificador → Phase 5 · pendente
  4. Fase 4 — Relatório das três etapas → Phase 6 · pendente
  5. Fase 5 — Fluxo em qualquer harness e preservação do legado → Phase 7 · pendente
- Polish: executar após a última fase de feature, sem parada.
- Fonte da ordem, das dependências e dos testes: "Mapa de fases" do tasks.md.
- Em divergência entre este texto e o tasks.md, prevalece o tasks.md.

FORMATO DAS MENSAGENS
- Toda mensagem ao usuário usa a caixa de 43 `━`, com `<ÍCONE> <CATEGORIA> · <TÍTULO>` e a mensagem dentro.
- Imprima sem cercas, com uma linha em branco antes e depois.
- Listas de itens são sempre verticalizadas, um item por linha; nunca inline.
- Subitens de um rótulo usam três espaços e `-`.
- Ícones por categoria: `🎯` FASE · `🧭` ETAPA · `📋` RELATÓRIO · `✅` FIM · `⏸️` PARADA · `❌` ERRO · `⚠️` AVISO · `❓` PERGUNTA · `📊` PROGRESSO · `🚀` EXECUÇÃO · `🏁` RESULTADO.

3. Protocolo de execução por fase
GATE DE PARADA
- Leia o PHASE-MAP v1 antes de executar.
- Execute somente a fase atual.
- Não execute a próxima fase sem a resposta da pergunta.
- Antes de iniciar a fase: confirme que as dependências estão concluídas; se não, imprima `PARADA · DEPENDÊNCIA PENDENTE` e pare.
- Ao iniciar, imprima a caixa de início: `ETAPA · SETUP`, `ETAPA · FOUNDATIONAL`, `FASE <N> · <NOME>` ou `ETAPA · POLISH`.
- Implemente somente as tarefas `[ ]` da fase e marque como [X] cada tarefa concluída no tasks.md.
- Ao concluir a fase: confira que não sobrou tarefa [ ] e rode os testes indicados na coluna Testes.
- Se sobrar tarefa: imprima `PARADA · TAREFA PENDENTE` e pare; não pergunte sobre a próxima fase.
- Se o teste falhar: imprima `PARADA · TESTE FALHOU` e pare; não pergunte sobre a próxima fase.
- Imprima a caixa de conclusão `FASE <N> · <NOME>` com `✅ Concluída: <resumo em 1 frase>.`; derive o resumo das tarefas concluídas e do resultado dos testes; não invente.
- Imprima `RELATÓRIO · FASE <N>` com tarefas, testes e arquivos.
- Após cada fase de feature com próxima fase, conte no tasks.md as fases de feature com todas as tarefas [X] (`X` concluídas de `TOTAL`) e chame a ferramenta question uma única vez:
  - header: `Próxima fase`
  - question: `Fase <N> — <nome> concluída - OK.` + quebra de linha + `Fase <N+1> — <nome>? Escolha uma opção.` + quebra de linha + BLOCO DE HISTÓRICO + quebra de linha + `Fases concluídas: <X> de <TOTAL>`
  - BLOCO DE HISTÓRICO: uma linha por fase de feature, na ordem do PHASE-MAP v1 do tasks.md, no formato `<N> <marcador> <nome>`, com `<N>` alinhado à direita em 2 colunas; e uma linha final `   <marcador> Polish`. Marcadores: `✅` fase com todas as tarefas [X]; `↪️` fase que será executada a seguir; `⏳` nas demais. Recalcule do tasks.md a cada pergunta; sem data, commit, teste ou arquivo. Exemplo de 3 fases: ` 1 ✅ <nome>`, ` 2 ↪️ <nome>`, ` 3 ⏳ <nome>`, `   ⏳ Polish`.
  - Expanda o histórico; nunca imprima o nome do bloco.
  - options:
    - `Prosseguir` — `Executar a próxima fase agora.`
    - `Prosseguir até o final` — `Executar todas as fases restantes sem pedir confirmação.`
    - `Encerrar aqui` — `Encerrar a execução aqui.`
- Se a resposta for `Prosseguir até o final`: execute a próxima fase de feature e todas as seguintes ainda pendentes, na ordem do tasks.md, sem chamar a pergunta de próxima fase; após cada `RELATÓRIO · FASE <N>`, recalcule do tasks.md o bloco de histórico e reimprima-o na caixa `PROGRESSO · FASES`, com a fase concluída em `✅`, a próxima em `↪️`, as demais em `⏳`, a linha final do Polish e `Fases concluídas: <X> de <TOTAL>`; na última fase de feature, nessa mesma reimpressão, use todas as fases em `✅` e o Polish em `↪️`, antes de `ETAPA · POLISH`.
- Se a ferramenta question não existir: imprima o fallback abaixo e encerre o turno.
- Se a resposta não for `Prosseguir`, `Prosseguir até o final` nem `Encerrar aqui`, e também não for `1`, `2` ou `3`: imprima `ERRO · RESPOSTA INVÁLIDA`; repita a pergunta uma vez; se continuar inválida, execute o GATE DE SNAPSHOT da seção 6 e imprima `FIM · EXECUÇÃO ENCERRADA` com o resumo.
- Sem próxima fase de feature: imprima `ETAPA · POLISH`, execute o Polish, reimprima `PROGRESSO · FASES` com todas as fases de feature e a linha final do Polish em `✅` e `Fases concluídas: <X> de <TOTAL>`, execute o GATE DE SNAPSHOT da seção 6 e finalize com `FIM · FASES CONCLUÍDAS`.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
❓ PERGUNTA · PRÓXIMA FASE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Fase <N> — <nome> concluída - OK.
Fase <N+1> — <nome>? Escolha uma opção.
<histórico: uma linha por fase, no formato <N> <marcador> <nome>; Polish no final>
Fases concluídas: <X> de <TOTAL>

  [1] Prosseguir — executar a próxima fase.
  [2] Prosseguir até o final — executar todas as fases restantes sem perguntar.
  [3] Encerrar aqui.

Responda apenas com 1, 2 ou 3: _

MODELOS DE MENSAGEM (não imprima esta lista; use o modelo no momento indicado)
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🧭 ETAPA · SETUP
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando o Setup.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🧭 ETAPA · FOUNDATIONAL
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando o Foundational.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🎯 FASE <N> · <NOME>
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando a Fase <N> — <nome>.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🎯 FASE <N> · <NOME>
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
✅ Concluída: <resumo em 1 frase>.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📋 RELATÓRIO · FASE <N>
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
➡️ Tarefas: <X>/<Y> concluídas.
➡️ Testes: <comando> — <resultado>.
➡️ Arquivos:
   - <arquivo 1>;
   - <arquivo 2>;
   - <arquivo 3>.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
🧭 ETAPA · POLISH
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando o Polish.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
✅ FIM · FASES CONCLUÍDAS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Todas as fases de feature e o Polish foram concluídos.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
⏸️ PARADA · DEPENDÊNCIA PENDENTE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
A Fase <X> depende da Fase <Y>, que não está concluída.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
⏸️ PARADA · TAREFA PENDENTE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
A Fase <N> ainda tem tarefas [ ].

Conclua ou reabra a fase antes de seguir.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
⏸️ PARADA · TESTE FALHOU
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
O teste <...> falhou na Fase <N>.

Corrija antes de seguir.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
❌ ERRO · RESPOSTA INVÁLIDA
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Responda apenas com 1 (Prosseguir), 2 (Prosseguir até o final) ou 3 (Encerrar).

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
✅ FIM · EXECUÇÃO ENCERRADA
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Resumo das fases concluídas:
- <fase>

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📊 PROGRESSO · FASES
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
<histórico: uma linha por fase de feature no formato `<N> <marcador> <nome>`, com `<N>` alinhado à direita em 2 colunas; `✅` concluída, `↪️` próxima, `⏳` demais e indeterminada; e a linha final `   <marcador> Polish`>
Fases concluídas: <X> de <TOTAL>

4. Convenções do projeto para a implementação
- Estrutura e caminhos: projeto Maven de módulo único na raiz, com o código-fonte em `src/main` e os testes em `src/test`. A estrutura real confirmada tem `src/main/groovy/ArchetypePostGenerateComposer.groovy`, `src/main/resources/llm-maven-flags-inference/` com 54 arquivos (48 Markdown — formato de texto simples com marcações leves — e 6 JSON — JavaScript Object Notation; formato de texto para dados estruturados), `src/main/resources/META-INF/` com os fragmentos do pós-processador e `src/test/archetype-post-generate/` com 48 suítes atuais e 2 helpers (arquivos auxiliares de teste). Arquivos planejados nesta feature: `src/main/groovy/ArchetypePromptAuditStamper.groovy`, `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` e `src/main/resources/META-INF/archetype_prompt_audit/PromptAuditVerifier.java` (modo source-file — execução direta do arquivo `.java` sem compilar antes). Os 54 arquivos de `src/main/resources/llm-maven-flags-inference/` permanecem sem alteração; a configuração fica em `pom.xml` (arquivo de configuração do Maven); os testes ficam em `src/test/groovy/run-archetype-post-generate-tests.groovy` (runner — executor de testes) e `src/test/archetype-post-generate/` (suítes — conjuntos de testes), com as novas suítes `PromptAuditStamperContractTest.groovy`, `PromptAuditVerifierTest.groovy`, `PromptAuditProcedureContractTest.groovy` e `PromptAuditSwitchContractTest.groovy`; as fixtures (cenários de teste montados para uma verificação) ficam em `src/test/resources/projects/` (24 fixtures de integração — cenários de geração usados nos testes de integração); os documentos da feature ficam em `specs/037-auditoria-das-03-fases-de-processamento/`.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` (passo do CI — Continuous Integration; integração contínua, execução automática de build e testes — em `.github/workflows/ci.yml`); não há `mvnw` nem `mvnw.cmd` no repositório.
- Testes: `mvn -B clean test` (executa o runner e as suítes Groovy em `src/test/archetype-post-generate/`); `mvn -B clean integration-test` (24 fixtures de integração pelo Maven Archetype Plugin — plugin que executa a geração e os testes de integração do archetype); `mvn -B test "-Deda.verify.installed.jar=true"` (contrato do JAR instalado, opcional por propriedade; contrato é um documento que fixa uma interface ou regra, e os documentos desta feature ficam em `contracts/`).
- Lint: não identificado (não há configuração de lint — análise automática de estilo e erros no código — no projeto).
- Framework de testes (estrutura que organiza e executa testes): runner Groovy próprio (`src/test/groovy/run-archetype-post-generate-tests.groovy`) com 48 suítes e 2 helpers; JUnit 4.13.2 (biblioteca de testes automatizados para Java) para `**/*Test.java` via surefire (plugin do Maven que executa os testes JUnit); 24 fixtures de integração.
- Nomes e módulos: módulo único `com.eda-archetype:eda-archetype:0.0.1-SNAPSHOT` (`packaging=maven-archetype`); scripts de build em Groovy; suítes de contrato `*Test.groovy` registradas no runner; pacote de auditoria `META-INF/archetype_prompt_audit/`.
- CI: `.github/workflows/ci.yml`, `windows-latest`, JDK 21 (Java Development Kit; kit para desenvolver e executar programas Java) Zulu; passos `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`.
- Fontes: `specs/037-auditoria-das-03-fases-de-processamento/plan.md`, `spec.md`, `tasks.md`, `data-model.md`, `research.md`, `contracts/`, `quickstart.md`, `.specify/memory/constitution.md`, `.specify/templates/tasks-template.md`, `pom.xml`, `.github/workflows/ci.yml` e `README.md`; `AGENTS.md`: não identificado (arquivo ausente na raiz do projeto).

5. Metadiretrizes para o Implement (não são requisitos do produto)
- Leia tasks.md, plan.md, spec.md e a constitution.
- Siga o "Mapa de fases" e as dependências do tasks.md.
- Implemente por fase, na ordem do tasks.md; pare entre fases até o usuário escolher `Prosseguir até o final`; a partir dessa escolha, siga sem perguntar.
- Respeite os testes indicados na coluna Testes; TDD quando a spec, o plano ou a constitution exigirem.
- Não invente escopo; derive tudo da spec, do plano e do tasks.
- Marque [X] ao concluir cada tarefa.
- Imprima o relatório da fase no bloco `RELATÓRIO · FASE <N>`; não use texto solto.
- Não execute o Polish antes da última fase de feature.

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
| Feature | Funcionalidade entregue em uma rodada de trabalho. | Seção 1 |
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Seção 1 |
| Spec | Especificação da feature; descrição do que deve ser entregue. | Seção 1 |
| Plan | Plano técnico da feature. | Seção 1 |
| Tasks | Lista de tarefas da feature. | Seção 1 |
| Constitution | Conjunto de princípios do projeto. | Seção 1 |
| Fase | Fatia implementável, testável e demonstrável do use case. | Seção 1 |
| Use case | Caso de uso, tarefa que o sistema resolve. | Seção 1 |
| User story | Descrição curta de uma necessidade do usuário; aqui cada fase é uma user story. | Seção 1 |
| Setup | Conjunto inicial de tarefas de preparação do projeto. | Seção 1 |
| Foundational | Conjunto de tarefas básicas que bloqueia as fases de user story. | Seção 1 |
| Polish | Fase final de acabamento e validações cruzadas. | Seção 1 |
| Mapa de fases | Tabela que liga cada fase da feature à fase de tarefas e à user story. | Seção 1 |
| PHASE-MAP v1 | Bloco do tasks.md que contém o Mapa de fases no formato versão 1. | Seção 1 |
| Fase de tarefas | Fase do tasks.md que agrupa tarefas; aqui Phase 1 a Phase 8. | Seção 1 |
| Faseado | Dividido em fases; neste texto, o modo FASEADO executa as fases em ordem. | Seção 1 |
| TDD | Test-Driven Development; desenvolvimento guiado por testes: escrever o teste antes do código. | Seção 1 |
| Implement | Execução das tarefas do tasks.md pelo agente de código. | Seção 1 |
| Agente de código | Programa que lê o procedimento e executa a geração. | Seção 1 |
| Harness | Ambiente onde o agente de código executa; por exemplo OpenCode ou Spec Kit. | Seção 1 |
| Ferramenta question | Recurso do ambiente para fazer uma pergunta com opções ao usuário. | Seção 1 |
| Pré-processamento | Conjunto de etapas de leitura e preparação antes da geração. | Seção 1 e Seção 4 |
| Selo | Código curto único que comprova que o prompt foi aberto até o fim. | Seção 1 |
| Prompt | Arquivo de instrução que o agente lê e executa em uma etapa. | Seção 1 |
| Manifesto | Lista de referência com caminho, selo, ordem e política de cada prompt. | Seção 1 |
| Política | Regra que define quando um prompt é obrigatório, condicional ou sob demanda. | Seção 1 |
| Registro do último ciclo | Arquivo único que guarda os selos e etapas do ciclo mais recente e é sobrescrito no ciclo seguinte. | Seção 1 |
| Verificador determinístico | Script que compara o registro com o manifesto e gera sempre a mesma resposta para a mesma entrada. | Seção 1 |
| Script | Programa curto que executa uma tarefa. | Seção 1 |
| Processamento | Etapa em que o Maven gera o módulo. | Seção 1 |
| Pós-processamento | Etapa que ajusta pastas e arquivos depois da geração. | Seção 1 |
| Maven | Ferramenta que compila, testa e empacota projetos escritos em Java. | Seção 1 e Seção 4 |
| Java | Linguagem de programação. | Seção 1 |
| Groovy | Linguagem de programação usada nos scripts do build e do pós-processamento. | Seção 1 |
| Build | Processo de compilar, testar e empacotar o artefato. | Seção 1 |
| JAR | Java ARchive; arquivo empacotado que reúne o artefato e seus recursos. | Seção 1 |
| Gate de Snapshot | Verificação final obrigatória que executa hooks e registra o snapshot do repositório. | Seção 1 e Seção 6 |
| Hook | Gatilho automático configurado em arquivo de extensões do projeto. | Seção 1 e Seção 6 |
| Snapshot | Registro automático do estado do repositório em um commit. | Seção 1 e Seção 6 |
| Commit | Registro de mudanças no Git — sistema de controle de versão. | Seção 1 |
| Git | Sistema de controle de versão. | Seção 1 |
| Glossário | Lista de termos com explicação simples. | Seção 1 e final |
| Markdown | Formato de texto simples com marcações leves. | Seção 4 |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Seção 4 |
| Modo source-file | Execução direta do arquivo `.java` sem compilar antes. | Seção 4 |
| Runner | Executor de testes. | Seção 4 |
| Suíte | Conjunto de testes. | Seção 4 |
| Helpers | Arquivos auxiliares de teste. | Seção 4 |
| Fixture | Cenário de teste montado para uma verificação. | Seção 4 |
| Fixture de integração | Cenário de geração usado nos testes de integração. | Seção 4 |
| Contrato | Documento que fixa uma interface ou regra; os documentos desta feature ficam em `contracts/`. | Seção 4 |
| CI | Continuous Integration; integração contínua, execução automática de build e testes. | Seção 4 |
| Lint | Análise automática de estilo e erros no código. | Seção 4 |
| Framework de testes | Estrutura que organiza e executa testes. | Seção 4 |
| JUnit | Biblioteca de testes automatizados para Java. | Seção 4 |
| Surefire | Plugin do Maven que executa os testes JUnit. | Seção 4 |
| Maven Archetype Plugin | Plugin que executa a geração e os testes de integração do archetype. | Seção 4 |
| JDK | Java Development Kit; kit para desenvolver e executar programas Java. | Seção 4 |
| pom.xml | Arquivo de configuração do Maven. | Seção 4 |

6. Gate de Snapshot (obrigatório; não é fase)
- Execute este gate como última etapa, depois de todas as tarefas e do Polish (quando houver), e antes de qualquer `FIM`.
- Leia `.specify/extensions.yml` e localize `hooks.after_implement`.
- Descarte `enabled: false`; trate `optional` ausente como `true`; ignore hook com `condition` não vazia.
- Sem hook executável: imprima `⚠️ AVISO · SNAPSHOT NÃO APLICÁVEL` e vá para o `FIM`.
- Para cada hook obrigatório (`optional: false`), imprima e execute de verdade:
  ## Extension Hooks
  **Automatic Hook**: <extension>
  Executing: `/<command>`
  EXECUTE_COMMAND: <command>
- Aguarde o término. Se falhar: imprima `⏸️ PARADA · HOOK FALHOU` e pare; não imprima `FIM`.
- Se o hook terminar com sucesso: imprima `🏁 RESULTADO · SNAPSHOT CONCLUÍDO` e a saída de `git log -1 --oneline`.
- Hook opcional (`optional: true`): para cada hook opcional, chame a ferramenta `question` uma única vez:
  - header: `Hook opcional`
  - question: `Executar o hook opcional <command>?`
  - options: `Executar` — `Executar o hook agora.`; `Ignorar` — `Seguir para o FIM sem executar.`
- Sem a ferramenta `question`: imprima o bloco abaixo e encerre o turno; retome após a resposta.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
❓ PERGUNTA · HOOK OPCIONAL
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Executar o hook opcional <command>?

  [1] Executar
  [2] Ignorar

Responda apenas com 1 ou 2: _

- Se `Executar` ou `1`: execute o hook, aguarde o término e trate falha como `⏸️ PARADA · HOOK FALHOU`; em sucesso, imprima `🏁 RESULTADO · SNAPSHOT CONCLUÍDO` e a saída de `git log -1 --oneline`; depois siga para o `FIM`.
- Se `Ignorar` ou `2`: siga para o `FIM`.
