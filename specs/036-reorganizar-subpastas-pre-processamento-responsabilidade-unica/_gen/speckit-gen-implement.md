/speckit.implement

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📊 PROGRESSO · TASKS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tasks: specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/tasks.md
Modo: FASEADO (0 de 6 fases de feature concluídas)
Fase inicial desta execução: Fase 1 — Inventário e categorização das subpastas e arquivos (Phase 3)

1. Contexto da feature
Feature: 036-reorganizar-subpastas-pre-processamento-responsabilidade-unica — Reorganização das Subpastas do Procedimento de Inferência por Responsabilidade Única
Plan: specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md
Spec: specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/spec.md
Tasks: specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/tasks.md
Objetivo: Reorganizar o procedimento empacotado (conjunto de instruções lido pelo agente de código para executar a geração) `llm-maven-flags-inference` em subpastas (pastas dentro da pasta principal do procedimento) por categoria de responsabilidade única, em ordem progressiva e numerada, preservando os 6 JSON de templates de contrato e atualizando referências, mapa, README, testes e o JAR instalado.

2. Ordem de parada
- Setup e Foundational: pré-requisito, sem parada.
- Fases de feature (parar após cada uma):
  1. Fase 1 — Inventário e categorização das subpastas e arquivos → Phase 3 · pendente
  2. Fase 2 — Nova estrutura de subpastas em ordem progressiva → Phase 4 · pendente
  3. Fase 3 — Redistribuição e renumeração dos arquivos → Phase 5 · pendente
  4. Fase 4 — Atualização de referências cruzadas e do mapa → Phase 6 · pendente
  5. Fase 5 — Atualização de README, testes e verificações automatizadas → Phase 7 · pendente
  6. Fase 6 — Verificação final de integridade e não regressão → Phase 8 · pendente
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
- Estrutura e caminhos: procedimento em `src/main/resources/llm-maven-flags-inference/` (54 arquivos: 48 Markdown — formato de texto simples com marcações leves — e 6 JSON, nas cinco subpastas atuais); documentação e artefatos da feature em `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/`; suítes em `src/test/archetype-post-generate/`; fixtures de integração em `src/test/resources/projects/` (24); `README.md` na raiz.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B clean integration-test` (Maven — ferramenta que compila, testa e empacota projetos Java; CI — Continuous Integration, integração contínua, em `windows-latest` com JDK 21 — Java Development Kit, kit para desenvolver e executar programas Java).
- Testes: `mvn -B clean test` (runner Groovy — linguagem de script que roda na máquina virtual Java — `src/test/groovy/run-archetype-post-generate-tests.groovy`; 48 suítes — conjuntos de testes — e 2 helpers em `src/test/archetype-post-generate/`); contrato do JAR instalado com `mvn -B test "-Deda.verify.installed.jar=true"`.
- Lint: não identificado.
- Framework de testes: runner Groovy próprio com `GroovyShell`; JUnit 4.13.2 em escopo de teste no `pom.xml`; 24 fixtures de integração via Maven Archetype Plugin.
- Nomes e módulos: `packaging=maven-archetype`; procedimento `llm-maven-flags-inference`; nomes de prompts no padrão `NN-nome-descritivo.md` (numeral de dois dígitos, minúsculas e hífens) e subpastas no padrão `NN-categoria`; arquivos de código-fonte, pós-processador, templates Java e catálogo de flags não mudam.
- CI: `.github/workflows/ci.yml` — `runs-on: windows-latest`, JDK 21 Zulu, três passos: `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test`, `mvn -B test "-Deda.verify.installed.jar=true"`.
- Fontes: `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md`, `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/spec.md`, `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/tasks.md`, `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/data-model.md`, `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/research.md`, `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/quickstart.md`, `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/contracts/`, `pom.xml`, `.github/workflows/ci.yml`, `README.md`, `.specify/memory/constitution.md`, `.specify/templates/tasks-template.md`.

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
| Plan | Documento do plano técnico da feature. | Seção 1 |
| Spec | Documento da especificação da feature. | Seção 1 |
| Tasks | Documento de tarefas da feature. | Seção 1 e Progresso |
| Objetivo | Resultado que a feature quer alcançar. | Seção 1 |
| Fase | Etapa fechada da entrega, com resultado próprio. | Seção 2 e Ordem de parada |
| Fase de feature | Fase da user story no PHASE-MAP, executada como Phase 3 a Phase 8. | Seção 2 |
| PHASE-MAP v1 | Bloco que mapeia fases, user stories, prioridades, dependências e testes. | Seção 2 e Protocolo |
| Progresso | Quantidade de fases de feature concluídas em relação ao total. | Cabeçalho e Protocolo |
| Setup | Fase inicial de preparação do ambiente e da estrutura. | Seção 2 e Protocolo |
| Foundational | Fase de pré-requisitos que bloqueia todas as fases de user story. | Seção 2 e Protocolo |
| Polish | Fase final de acabamento e verificação depois de todas as fases de feature. | Seção 2 e Protocolo |
| Parada | Momento em que a execução para para perguntar ou avisar. | Seção 2 e Protocolo |
| Task | Item de trabalho numerado em `tasks.md` com checkbox `[ ]` ou `[X]`. | Seção 2 e Seção 5 |
| `[X]` | Marca de tarefa concluída. | Protocolo e Metadiretrizes |
| Question | Ferramenta de pergunta ao usuário usada no gate de parada e no hook opcional. | Protocolo e Gate de Snapshot |
| Hook | Ação automática configurada em `.specify/extensions.yml`. | Gate de Snapshot |
| Snapshot | Registro de commit de fechamento da etapa. | Gate de Snapshot |
| JAR | Java ARchive; arquivo empacotado que reúne o artefato e seus recursos. | Seção 4 |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Seção 4 |
| Markdown | Formato de texto simples com marcações leves. | Seção 4 |
| README | Documento de apresentação do projeto. | Seção 4 |
| Maven | Ferramenta que compila, testa e empacota projetos Java. | Seção 4 |
| Groovy | Linguagem de script que roda na máquina virtual Java. | Seção 4 |
| JDK | Java Development Kit; kit para desenvolver e executar programas Java. | Seção 4 |
| CI | Continuous Integration; integração contínua, execução automática de build e testes. | Seção 4 |
| Suíte de teste | Conjunto de testes executados juntos. | Seção 4 |
| Fixture de integração | Cenário de geração usado nos testes de integração. | Seção 4 |
| User story | Descrição curta de uma necessidade do usuário. | Seção 2 |
| Constitution | Conjunto de princípios do projeto. | Seção 5 |
| categorization.md | Documento de trabalho do inventário e das evidências da reorganização. | Seção 4 |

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
