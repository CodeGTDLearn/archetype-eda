/speckit.implement

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PROGRESSO · TASKS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tasks: specs/018-c2-modular-monolith-domain-part1-shell-first-feature/tasks.md
Modo: FASEADO (0 de 3 fases de feature concluídas)
Fase inicial desta execução: Fase 1 — Shell C2 + 1ª feature (Phase 3)

1. Contexto da feature
Feature (funcionalidade: parte do produto que entrega um comportamento de negócio; exemplo: cadastro de médico): Shell C2 + Primeira Funcionalidade no Gerador de Aplicações
Plan (plano técnico: documento que descreve como a feature será implementada): specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md
Spec (especificação: documento que descreve o que a feature deve fazer): specs/018-c2-modular-monolith-domain-part1-shell-first-feature/spec.md
Tasks (lista de tarefas: documento que divide o trabalho em tarefas executáveis): specs/018-c2-modular-monolith-domain-part1-shell-first-feature/tasks.md
Objetivo: fazer a geração atual produzir a casca C2 (topologia — forma de organizar as partes de um sistema — de monolito modular — uma aplicação única, organizada em partes internas bem separadas — em que cada parte é um pacote — agrupamento nomeado de código com uma fronteira lógica — dentro da mesma aplicação), com uma aplicação, um descritor de build (arquivo que declara como o projeto é compilado e empacotado; exemplo: o `pom.xml`), a entrada e a infraestrutura compartilhada (parte da aplicação usada por todas as funcionalidades) no pacote base (prefixo dos pacotes da aplicação; exemplo: `it.pkg`) e a primeira funcionalidade como pacote próprio.

2. Ordem de parada
- Setup (preparação compartilhada) e Foundational (base obrigatória): pré-requisito, sem parada.
- Fases de feature (fatias implementáveis, testáveis e demonstráveis do use case — caso de uso: conjunto de ações que entrega valor a um usuário), parando após cada uma:
  1. Fase 1 — Shell C2 + 1ª feature → Phase 3 (fase do tasks.md que agrupa as tarefas da Fase 1) · pendente (ainda não concluída)
  2. Fase 2 — Archetype partial para novas features → Phase 4 · pendente (Archetype: molde de projeto que gera outros projetos; partial: caminho que acrescenta uma funcionalidade a uma aplicação existente, sem recriá-la; fase fora deste ciclo)
  3. Fase 3 — Fonte única dos templates → Phase 5 · pendente (template: modelo de texto usado para gerar arquivos; fase fora deste ciclo)
- Polish (acabamento e verificação final): executar após a última fase de feature, sem parada.
- Fonte da ordem, das dependências (condições que precisam estar prontas antes) e dos testes: "Mapa de fases" do tasks.md.
- Em divergência entre este texto e o tasks.md, prevalece o tasks.md.

3. Protocolo de execução por fase
FORMATO DAS MENSAGENS
- Toda mensagem ao usuário usa a caixa de 43 `━`, com `CATEGORIA · TÍTULO` e a mensagem dentro.
- Imprima sem cercas, com uma linha em branco antes e depois.

GATE DE PARADA
- Leia o PHASE-MAP v1 (bloco que mapeia as fases da feature para as fases do tasks.md) antes de executar.
- Execute somente a fase atual.
- Não execute a próxima fase sem a resposta da pergunta.
- Antes de iniciar a fase: confirme que as dependências estão concluídas; se não, imprima `PARADA · DEPENDÊNCIA PENDENTE` e pare.
- Ao iniciar, imprima a caixa de início: `ETAPA · SETUP`, `ETAPA · FOUNDATIONAL`, `FASE <N> · <NOME>` ou `ETAPA · POLISH`.
- Implemente as tarefas da fase e marque como [X] cada tarefa concluída no tasks.md.
- Ao concluir a fase: confira que não sobrou tarefa [ ] e rode os testes indicados na coluna Testes.
- Imprima `RELATÓRIO · FASE <N>` com tarefas, testes e arquivos.
- Se sobrar tarefa: imprima `PARADA · TAREFA PENDENTE` e pare; não pergunte sobre a próxima fase.
- Se o teste falhar: imprima `PARADA · TESTE FALHOU` e pare; não pergunte sobre a próxima fase.
- NESTE CICLO, a única fase de feature executável é a Fase 1 (Phase 3). As Phases 4 e 5 estão marcadas no tasks.md como "ROTEIRO — NÃO EXECUTAR NESTE CICLO"; não as execute e não pergunte sobre elas.
- Após a Phase 3, execute o Polish (Phase 6) e finalize com `FIM · FASES CONCLUÍDAS`; não abra a pergunta de próxima fase, porque não há próxima fase autorizada neste ciclo.
- Em ciclos futuros, após cada fase de feature com próxima fase, conte no tasks.md as fases de feature com todas as tarefas [X] (`X` concluídas de `TOTAL`) e chame a ferramenta question (ferramenta que faz uma pergunta ao usuário) uma única vez:
  - header: `Próxima fase`
  - question: `Fase <N> — <nome> concluída - OK.` + quebra de linha + `Fase <N+1> — <nome>? (Clique Enter para Prosseguir...)` + quebra de linha + `Fases concluídas: <X> de <TOTAL>`
  - options: `Prosseguir` — `Executar a próxima fase agora.`; `Encerrar aqui` — `Encerrar a execução aqui.`
- Se a ferramenta question não existir: imprima o fallback abaixo e encerre o turno.
- Se a resposta não for `Prosseguir` nem `Encerrar aqui`: imprima `ERRO · RESPOSTA INVÁLIDA`; repita a pergunta uma vez; se continuar inválida, imprima `FIM · EXECUÇÃO ENCERRADA` com o resumo.
- Sem próxima fase de feature autorizada: imprima `ETAPA · POLISH`, execute o Polish e finalize com `FIM · FASES CONCLUÍDAS`.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PRÓXIMA FASE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Fase <N> — <nome> concluída - OK.
Fase <N+1> — <nome>? (Clique Enter para Prosseguir...)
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
- Estrutura e caminhos: módulo Maven (ferramenta de build e gestão de dependências) único `eda-archetype`; templates em `src/main/resources/archetype-resources/`; metadados (dados que descrevem opções e conjuntos de arquivos) em `src/main/resources/META-INF/maven/archetype_metadata_required_properties/` e `src/main/resources/META-INF/maven/archetype_metadata_filesets/`; fragmentos do pós-processador (programa que ajusta o projeto depois da geração) em `src/main/resources/META-INF/archetype_post_generate_body/`, `src/main/resources/META-INF/archetype_post_generate_snippets/` (snippets: trechos de script que compõem o pós-processador) e `src/main/resources/META-INF/archetype_post_generate_generators/`; suítes em `src/test/archetype-post-generate/`; fixtures em `src/test/resources/projects/`; procedimento empacotado em `src/main/resources/llm-maven-flags-inference/`.
- Build: `mvn -B clean test`; instalação `mvn -B clean install "-Darchetype.test.skip=true"`; fixtures `mvn -B clean integration-test`; verificação opt-in do JAR (Java ARchive: arquivo compactado com código e recursos) `mvn -B test "-Deda.verify.installed.jar=true"`.
- Testes: as 46 suítes (conjuntos de verificações automáticas que interrompem a construção quando uma regra é violada) rodam no runner (programa que executa as suítes) `src/test/groovy/run-archetype-post-generate-tests.groovy` na fase `test`; as 26 fixtures (cenários de teste fixos com uma combinação de opções) rodam na fase `integration-test`.
- Lint (análise automática de estilo e de erros simples no código): não identificado; o `pom.xml` não declara plugin de lint.
- Framework de testes: Groovy (linguagem de script que roda dentro do Maven) 4.0.28 nas suítes do archetype; JUnit (biblioteca que organiza e executa testes em Java) 4.13.2 no build do archetype; JUnit 5 nos testes do projeto gerado, conforme a constitution.
- Nomes e módulos: grupo `com.eda-archetype`, artefato `eda-archetype`, versão `0.0.1-SNAPSHOT`, empacotamento `maven-archetype`; pacote base de exemplo `it.pkg`; funcionalidade de exemplo `it.pkg.myentity`; tokens (marcadores substituídos na geração) `__entity_package_name__`, `__entity_name__` e `${package}`.
- CI (Continuous Integration: execução automática do build a cada mudança): `.github/workflows/ci.yml` roda em `windows-latest` com JDK (Java Development Kit: conjunto de ferramentas para compilar e rodar Java) 21 (Zulu) e executa a instalação, as fixtures e a verificação do JAR.
- Fontes: `pom.xml`; `.github/workflows/ci.yml`; `README.md`; `.specify/memory/constitution.md`; `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`; `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/tasks.md`; `AGENTS.md` (ausente na raiz do projeto; valem as diretrizes globais do agente).

Critério de linguagem e didática (obrigatório):
- Leitor-alvo: estudante do 1º ano de Engenharia da Computação que não conhece o projeto; profissional recém-chegado à empresa; pessoa sem experiência em engenharia de software.
- Use linguagem simples, direta e objetiva; frases curtas; voz ativa.
- Explique cada termo técnico entre parênteses na primeira ocorrência, em linguagem popular e em uma frase.
- Não repita a explicação nas ocorrências seguintes; use o termo sem parênteses.
- Expanda cada sigla na primeira ocorrência.
- Inclua um exemplo curto em todo termo abstrato.
- Inclua a seção "Glossário" com a tabela Termo | Explicação simples | Onde aparece.
- A definição do glossário é a mesma da primeira ocorrência; o glossário é referência, não repetição no corpo.

5. Metadiretrizes para o Implement (não são requisitos do produto)
- Leia tasks.md, plan.md, spec.md e a constitution (documento com os princípios obrigatórios do projeto).
- Siga o "Mapa de fases" e as dependências do tasks.md.
- Implemente por fase, na ordem do tasks.md, parando somente entre fases de feature.
- Neste ciclo, execute Setup, Foundational, Fase 1 (Phase 3) e Polish; não execute as Phases 4 e 5.
- Respeite os testes indicados na coluna Testes; TDD (Test-Driven Development: escrever o teste antes do código) quando a spec, o plano ou a constitution exigirem — não há pedido de TDD neste ciclo.
- Não invente escopo; derive tudo da spec, do plano e do tasks.
- Marque [X] ao concluir cada tarefa.
- Imprima o relatório da fase no bloco `RELATÓRIO · FASE <N>`; não use texto solto.
- Não execute o Polish antes da última fase de feature do ciclo.

Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Feature (funcionalidade) | Parte do produto que entrega um comportamento de negócio; exemplo: cadastro de médico. | Seção 1 |
| Plan | Plano técnico: documento que descreve como a feature será implementada. | Seção 1 |
| Spec | Especificação: documento que descreve o que a feature deve fazer. | Seção 1 |
| Tasks | Lista de tarefas: documento que divide o trabalho em tarefas executáveis. | Seção 1 |
| C2 | Topologia de monolito modular em que cada parte é um pacote dentro da mesma aplicação. | Seção 1 |
| Topologia | Forma de organizar as partes de um sistema; exemplo: C1 ou C2. | Seção 1 |
| Monolito modular | Uma aplicação única, organizada em partes internas bem separadas; exemplo: um app com médicos e enfermeiros. | Seção 1 |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica; exemplo: o pacote de médicos. | Seção 1 |
| Descritor de build | Arquivo que declara como o projeto é compilado e empacotado; exemplo: o `pom.xml`. | Seção 1 |
| Infraestrutura compartilhada | Parte da aplicação usada por todas as funcionalidades; exemplo: configuração e segurança. | Seção 1 |
| Pacote base | Prefixo dos pacotes da aplicação; exemplo: `it.pkg`. | Seção 1 |
| Setup | Preparação compartilhada que acontece antes das fases de feature. | Seção 2 |
| Foundational | Base obrigatória que bloqueia as fases de feature até ficar pronta. | Seção 2 |
| Fase | Fatia implementável, testável e demonstrável do use case. | Seção 2 |
| Use case | Caso de uso: conjunto de ações que entrega valor a um usuário; exemplo: cadastrar médicos. | Seção 2 |
| Phase | Fase do arquivo de tarefas; exemplo: Phase 3 agrupa as tarefas da Fase 1. | Seção 2 |
| Pendente | Ainda não concluído. | Seção 2 |
| Dependência | Condição que precisa estar pronta antes de uma tarefa ou fase; exemplo: a Fase 2 depende da Fase 1. | Seção 2 |
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo. | Seção 2 |
| Archetype partial | Caminho que acrescenta uma funcionalidade a uma aplicação existente, sem recriá-la. | Seção 2 |
| Template | Modelo de texto usado para gerar arquivos; exemplo: o modelo de um arquivo de configuração. | Seção 2 |
| Polish | Acabamento e verificação final, depois da última fase de feature. | Seção 2 |
| PHASE-MAP | Bloco que mapeia as fases da feature para as fases do tasks.md. | Seção 3 |
| Question | Ferramenta que faz uma pergunta ao usuário e devolve a resposta. | Seção 3 |
| Maven | Ferramenta de build e gestão de dependências; exemplo: o `mvn` usado nos comandos. | Seção 4 |
| Metadados | Dados que descrevem opções e conjuntos de arquivos do gerador. | Seção 4 |
| Pós-processador | Programa que ajusta o projeto depois da geração; exemplo: o programa que apaga pastas quando uma opção está desligada. | Seção 4 |
| Snippet | Trecho de script que compõe o pós-processador; exemplo: o trecho que remove a autenticação. | Seção 4 |
| Suíte | Conjunto de verificações automáticas que interrompem a construção quando uma regra é violada. | Seção 4 |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: autenticação ligada e testes desligados. | Seção 4 |
| Runner | Programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`. | Seção 4 |
| Lint | Análise automática de estilo e de erros simples no código. | Seção 4 |
| Groovy | Linguagem de script que roda dentro do Maven. | Seção 4 |
| JUnit | Biblioteca que organiza e executa testes em Java. | Seção 4 |
| JDK | Java Development Kit: conjunto de ferramentas para compilar e rodar Java. | Seção 4 |
| CI | Continuous Integration: execução automática do build a cada mudança. | Seção 4 |
| JAR | Java ARchive: arquivo compactado com código e recursos. | Seção 4 |
| Token | Marcador substituído na geração; exemplo: `__entity_name__`. | Seção 4 |
| Constitution | Documento com os princípios obrigatórios do projeto. | Seção 5 |
| TDD | Test-Driven Development: escrever o teste antes do código. | Seção 5 |
