/speckit.implement

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PROGRESSO · TASKS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tasks: specs/021-c2-modular-monolith-domain-part3-single-source-templates/tasks.md
Modo: FASEADO (0 de 7 fases de feature concluídas)
Fase inicial desta execução: Fase 1 — Contrato de Transformação da Entidade (Phase 3)

1. Contexto da feature
Feature: Fonte Única dos Modelos entre Shell e Parcial
Plan: specs/021-c2-modular-monolith-domain-part3-single-source-templates/plan.md
Spec: specs/021-c2-modular-monolith-domain-part3-single-source-templates/spec.md
Tasks: specs/021-c2-modular-monolith-domain-part3-single-source-templates/tasks.md
Objetivo: eliminar as 14 cópias locais de modelos (textos usados como molde para gerar arquivos) do parcial (gerador que acrescenta uma funcionalidade a uma aplicação já existente), derivando-as da origem única do shell (estrutura inicial comum da aplicação), com guarda de divergência (verificação que falha quando uma cópia ou transformação extra aparece), testes e documentação.

2. Ordem de parada
- Setup (fase de preparação) e Foundational (fase de base obrigatória): pré-requisito, sem parada.
- Fases de feature (parar após cada uma):
  1. Fase 1 — Contrato de Transformação da Entidade → Phase 3 · pendente
  2. Fase 2 — Build do Parcial Consome a Fonte → Phase 4 · pendente
  3. Fase 3 — Harness Lê a Fonte Sincronizada → Phase 5 · pendente
  4. Fase 4 — Template Gate do Parcial → Phase 6 · pendente
  5. Fase 5 — Remoção das Cópias e Guarda de Divergência → Phase 7 · pendente
  6. Fase 6 — Liberação da Documentação no Teste → Phase 8 · pendente
  7. Fase 7 — Documentação da Fonte Única → Phase 9 · pendente
- Polish (acabamento final): executar após a última fase de feature, sem parada.
- Fonte da ordem, das dependências e dos testes: "Mapa de fases" do tasks.md.
- Em divergência entre este texto e o tasks.md, prevalece o tasks.md.
- Neste texto, "Fase" é a fatia entregável da feature; "Phase" é a fase do arquivo tasks.md. Exemplo: Fase 1 corresponde à Phase 3.

3. Protocolo de execução por fase
FORMATO DAS MENSAGENS
- Toda mensagem ao usuário usa a caixa de 43 `━`, com `CATEGORIA · TÍTULO` e a mensagem dentro.
- Imprima sem cercas de código, com uma linha em branco antes e depois.
- Nos modelos abaixo, `<N>` é o número da fase atual e `<nome>` é o nome da fase atual. Os demais campos entre `<...>` (por exemplo, `<X>`, `<Y>`, `<TOTAL>`, `<comando>`, `<resultado>`, `<lista>`, `<fase>`) são preenchidos com os dados reais no momento da execução.

GATE DE PARADA
- Leia o PHASE-MAP v1 (tabela que liga cada Fase da feature a uma Phase do tasks.md) antes de executar.
- Execute somente a fase atual.
- Não execute a próxima fase sem a resposta da pergunta.
- Antes de iniciar a fase: confirme que as dependências estão concluídas; se não, imprima `PARADA · DEPENDÊNCIA PENDENTE` e pare.
- Ao iniciar, imprima a caixa de início: `ETAPA · SETUP`, `ETAPA · FOUNDATIONAL`, `FASE <N> · <NOME>` ou `ETAPA · POLISH`.
- Implemente as tarefas da fase e marque como [X] cada tarefa concluída no tasks.md.
- Ao concluir a fase: confira que não sobrou tarefa [ ] e rode os testes indicados na coluna Testes.
- Imprima `RELATÓRIO · FASE <N>` com tarefas, testes e arquivos.
- Se sobrar tarefa: imprima `PARADA · TAREFA PENDENTE` e pare; não pergunte sobre a próxima fase.
- Se o teste falhar: imprima `PARADA · TESTE FALHOU` e pare; não pergunte sobre a próxima fase.
- Após cada fase de feature com próxima fase, conte no tasks.md as fases de feature com todas as tarefas [X] (`X` concluídas de `TOTAL`) e chame a ferramenta question uma única vez:
  - header: `Próxima fase`
  - question: `Fase <N> — <nome> concluída - OK.` + quebra de linha + `Fase <N+1> — <nome>? (Clique Enter para Prosseguir...)` + quebra de linha + BLOCO DE HISTÓRICO + quebra de linha + `Fases concluídas: <X> de <TOTAL>`
  - BLOCO DE HISTÓRICO: uma linha por fase de feature, na ordem do PHASE-MAP v1 do tasks.md, no formato `<N> <marcador> <nome>`, com `<N>` alinhado à direita em 2 colunas; e uma linha final `   <marcador> Polish`. Marcadores: `✅` fase com todas as tarefas [X]; `↪️` fase que será executada a seguir; `⏳` nas demais. Recalcule do tasks.md a cada pergunta; sem data, commit (registro no histórico do Git, o controle de versão), teste ou arquivo. Exemplo de 3 fases: ` 1 ✅ <nome>`, ` 2 ↪️ <nome>`, ` 3 ⏳ <nome>`, `   ⏳ Polish`.
  - Expanda o BLOCO DE HISTÓRICO; nunca imprima o nome do bloco.
  - options: `Prosseguir` — `Executar a próxima fase agora.`; `Encerrar aqui` — `Encerrar a execução aqui.`
- Se a ferramenta question não existir: imprima o fallback abaixo e encerre o turno.
- Se a resposta não for `Prosseguir` nem `Encerrar aqui`: imprima `ERRO · RESPOSTA INVÁLIDA`; repita a pergunta uma vez; se continuar inválida, execute o GATE DE SNAPSHOT da seção 6 e imprima `FIM · EXECUÇÃO ENCERRADA` com o resumo.
- Sem próxima fase de feature: imprima `ETAPA · POLISH`, execute o Polish, execute o GATE DE SNAPSHOT da seção 6 e finalize com `FIM · FASES CONCLUÍDAS`.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PRÓXIMA FASE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Fase <N> — <nome> concluída - OK.
Fase <N+1> — <nome>? (Clique Enter para Prosseguir...)
BLOCO DE HISTÓRICO
Fases concluídas: <X> de <TOTAL>

  [1] Prosseguir — executar a próxima fase.
  [2] Encerrar aqui.

Responda apenas com 1 ou 2: _

MODELOS DE MENSAGEM (não imprima esta lista; use o modelo no momento indicado)
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
ETAPA · SETUP
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando o Setup.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
ETAPA · FOUNDATIONAL
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando o Foundational.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
FASE <N> · <NOME>
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando a Fase <N> — <nome>.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
RELATÓRIO · FASE <N>
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tarefas: <X>/<Y> concluídas.
Testes: <comando> — <resultado>.
Arquivos: <lista>.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
ETAPA · POLISH
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Iniciando o Polish.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
FIM · FASES CONCLUÍDAS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Todas as fases de feature e o Polish foram concluídos.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PARADA · DEPENDÊNCIA PENDENTE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
A Fase <X> depende da Fase <Y>, que não está concluída.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PARADA · TAREFA PENDENTE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
A Fase <N> ainda tem tarefas [ ].

Conclua ou reabra a fase antes de seguir.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PARADA · TESTE FALHOU
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
O teste <...> falhou na Fase <N>.

Corrija antes de seguir.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
ERRO · RESPOSTA INVÁLIDA
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Responda apenas com 1 (Prosseguir) ou 2 (Encerrar).

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
FIM · EXECUÇÃO ENCERRADA
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Resumo das fases concluídas:
- <fase>

4. Convenções do projeto para a implementação
- Estrutura e caminhos: módulo raiz Maven (ferramenta de build que compila, testa e empacota) em `pom.xml`, que gera o shell; projeto separado em `feature-archetype/`, que gera o parcial; modelos do shell em `src/main/resources/archetype-resources/`; modelos do parcial em `feature-archetype/src/main/resources/archetype-resources/`; suítes (conjuntos de verificações automáticas) em `src/test/archetype-post-generate/`; fixtures (cenários de teste fixos com uma combinação de opções) em `src/test/resources/projects/`; golden (arquivo de referência com o resultado esperado) em `src/test/resources/partial/single-source/entity-expected.java`; runner (programa que executa as suítes) em `src/test/groovy/run-archetype-post-generate-tests.groovy`; README (arquivo de documentação do projeto) na raiz.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` para o shell; `mvn -B -f feature-archetype/pom.xml clean install` para o parcial.
- Testes: `mvn -B clean test`; `mvn -B test "-Deda.combined=true"` (cenário combinado); `mvn -B clean integration-test` (fixtures de integração); `mvn -B test "-Deda.verify.installed.jar=true"` (verificação opt-in (modo ativado só quando pedido explicitamente) do JAR (Java ARchive: arquivo compactado com código e recursos) instalado).
- Lint (análise automática de estilo e erros): não identificado no POM (Project Object Model: arquivo que declara como o projeto é compilado e empacotado), no CI (integração contínua: rotina automática que constrói e testa o projeto a cada mudança) ou no README.
- Framework de testes: JUnit (biblioteca de testes) 4.13.2 no gerador; JUnit 5 nos projetos gerados; suítes Groovy (linguagem de script usada no build e nos testes) executadas pelo runner. Velocity (motor de modelos que substitui variáveis nos arquivos) é usada nos testes do gerador.
- Nomes e módulos: raiz `com.eda-archetype:eda-archetype:0.0.1-SNAPSHOT`; parcial `com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT`; modelos usam `__entity_package_name__` e `__entity_name__`.
- CI: `.github/workflows/ci.yml`, em `windows-latest` com JDK 21 (Java Development Kit: conjunto de ferramentas para compilar e rodar Java); sequência: instalar o shell, instalar o parcial, cenário combinado, fixtures de integração, verificação do JAR instalado.
- Fontes: `pom.xml`, `feature-archetype/pom.xml`, `.github/workflows/ci.yml`, `README.md`, `.specify/memory/constitution.md`, `plan.md` (Structure Decision) e `tasks.md`. `AGENTS.md` não existe na raiz do projeto.

Critério de linguagem e didática (obrigatório):
- Leitor-alvo: estudante do 1º ano de Engenharia da Computação que não conhece o projeto; profissional recém-chegado à empresa; pessoa sem experiência em engenharia de software.
- Use linguagem simples, direta e objetiva; frases curtas; voz ativa.
- Explique cada termo técnico entre parênteses na primeira ocorrência, em linguagem popular e em uma frase.
- Não repita a explicação nas ocorrências seguintes; use o termo sem parênteses.
- Expanda cada sigla na primeira ocorrência.
- Inclua um exemplo curto em todo termo abstrato.
- Inclua a seção "Glossário" com a tabela Termo | Explicação simples | Onde aparece.
- A definição do glossário é a mesma da primeira ocorrência; o glossário é referência, não repetição no corpo.
- Neste texto, "Fase" é a fatia da feature e "Phase" é a fase do tasks.md; não troque os dois nomes.

Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Feature | Funcionalidade que está sendo construída; exemplo: a fonte única dos 14 modelos. | Contexto |
| Fase | Fatia entregável da feature; exemplo: Fase 1. | Ordem de parada |
| Phase | Fase do arquivo tasks.md; exemplo: Phase 3. | Ordem de parada |
| User story (US) | Necessidade contada do ponto de vista de um ator; exemplo: US1. | Ordem de parada |
| Setup | Fase de preparação; exemplo: confirmar o ambiente. | Protocolo |
| Foundational | Fase de base obrigatória; exemplo: confirmar a linha de base. | Protocolo |
| Polish | Fase final de acabamento; exemplo: rodar os portões de aceite. | Protocolo |
| Tasks | Arquivo que lista as tarefas; exemplo: tasks.md. | Contexto |
| Plan | Arquivo que descreve a abordagem técnica; exemplo: plan.md. | Contexto |
| Spec | Arquivo que descreve o comportamento esperado; exemplo: spec.md. | Contexto |
| Constitution | Documento com os princípios obrigatórios do projeto; exemplo: `.specify/memory/constitution.md`. | Convenções |
| Maven | Ferramenta de build que compila, testa e empacota; exemplo: `mvn install`. | Convenções |
| POM | Project Object Model: arquivo que declara como o projeto é compilado e empacotado; exemplo: `pom.xml`. | Convenções |
| Groovy | Linguagem de script usada no build e nos testes; exemplo: `DeriveSharedTemplates.groovy`. | Convenções |
| JUnit | Biblioteca de testes; exemplo: uma classe de teste Java. | Convenções |
| CI | Integração contínua: rotina automática que constrói e testa o projeto a cada mudança; exemplo: GitHub Actions. | Convenções |
| JDK | Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: `java` e `javac`. | Convenções |
| Archetype | Molde que gera projetos; exemplo: o gerador que cria o app. | Contexto |
| Shell | Estrutura inicial comum da aplicação; exemplo: o app com a primeira funcionalidade. | Contexto |
| Parcial | Gerador que acrescenta uma funcionalidade a uma aplicação já existente; exemplo: acrescentar Produto a um app que já tem Cliente. | Contexto |
| Modelo (template) | Texto usado como molde para gerar arquivos; exemplo: o modelo que vira o controlador. | Contexto |
| Derivação | Ato de produzir os modelos do parcial a partir da origem do shell; exemplo: copiar 13 e transformar 1. | Contexto |
| Entidade | Representação de um conceito do negócio que vira cadastro; exemplo: a classe `Produto`. | Contexto |
| Guarda de divergência | Verificação automática que falha quando uma cópia ou uma transformação extra aparece; exemplo: falhar se uma cópia local voltar. | Contexto |
| Suíte | Conjunto de verificações automáticas; exemplo: `PartialTemplatesTest`. | Convenções |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: `entity-contract`. | Convenções |
| Portão (gate) | Checagem automática que bloqueia o avanço quando uma regra falha; exemplo: o teste que exige 14 modelos derivados. | Contexto |
| Opt-in | Modo ativado só quando alguém pede explicitamente; exemplo: `-Deda.verify.installed.jar=true`. | Convenções |
| JAR | Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato do parcial. | Convenções |
| Golden | Arquivo de referência com o resultado esperado; exemplo: `entity-expected.java`. | Convenções |
| Velocity | Motor de modelos que substitui variáveis nos arquivos; exemplo: renderizar o controlador. | Convenções |
| README | Arquivo de apresentação e documentação do projeto. | Convenções |
| CRLF | Carriage Return Line Feed: par de caracteres que marca o fim de uma linha; exemplo: `\r\n`. | Contexto |
| Hook | Gancho automático executado após um comando; exemplo: o commit automático. | Gate de Snapshot |
| Snapshot | Fotografia do estado do projeto; exemplo: um commit automático. | Gate de Snapshot |
| Commit | Registro no histórico do Git; exemplo: `git log -1`. | Gate de Snapshot |
| Git | Controle de versão que guarda o histórico de mudanças. | Gate de Snapshot |
| TDD | Test-Driven Development: escrever o teste antes do código; exemplo: o teste que falha antes da implementação. | Metadiretrizes |
| PHASE-MAP | Tabela que liga cada Fase da feature a uma Phase do tasks.md; exemplo: Fase 1 → Phase 3. | Protocolo |

5. Metadiretrizes para o Implement (não são requisitos do produto)
- Leia tasks.md, plan.md, spec.md e a constitution (documento com os princípios obrigatórios do projeto).
- Siga o "Mapa de fases" e as dependências do tasks.md.
- Implemente por fase, na ordem do tasks.md, parando somente entre fases de feature.
- Respeite os testes indicados na coluna Testes; TDD (Test-Driven Development: escrever o teste antes do código) quando a spec, o plano ou a constitution exigirem.
- Não invente escopo; derive tudo da spec, do plano e do tasks.
- Marque [X] ao concluir cada tarefa.
- Imprima o relatório da fase no bloco `RELATÓRIO · FASE <N>`; não use texto solto.
- Não execute o Polish antes da última fase de feature.

6. Gate de Snapshot (fotografia do estado do projeto; obrigatório e não é fase)
- Execute este gate como última etapa, depois de todas as tarefas e do Polish (quando houver), e antes de qualquer `FIM`.
- Leia `.specify/extensions.yml` e localize `hooks.after_implement`.
- Descarte `enabled: false`; trate `optional` ausente como `true`; ignore hook (gancho automático) com `condition` não vazia.
- Sem hook executável: imprima `AVISO · SNAPSHOT NÃO APLICÁVEL` e vá para o `FIM`.
- Para cada hook obrigatório (`optional: false`), imprima e execute de verdade:
  ## Extension Hooks
  **Automatic Hook**: git
  Executing: `/speckit.git.commit`
  EXECUTE_COMMAND: speckit.git.commit
- Aguarde o término. Se falhar: imprima `PARADA · HOOK FALHOU` e pare; não imprima `FIM`.
- Se o hook terminar com sucesso: imprima `RESULTADO · SNAPSHOT CONCLUÍDO` e a saída de `git log -1 --oneline`.
- Hook opcional (`optional: true`): imprima o bloco de convite e siga para o `FIM`.
