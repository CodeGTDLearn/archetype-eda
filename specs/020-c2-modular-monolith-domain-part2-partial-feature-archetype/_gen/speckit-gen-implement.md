/speckit.implement

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PROGRESSO · TASKS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tasks: specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/tasks.md
Modo: FASEADO (0 de 12 fases de feature concluídas)
Fase inicial desta execução: Fase 1 — Geração parcial mínima ponta a ponta (Phase 3)

1. Contexto da feature
Feature: Archetype Parcial Standalone para Acrescentar Funcionalidades a Aplicações C2
Plan: specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md
Spec: specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/spec.md
Tasks: specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/tasks.md
Objetivo: Criar um archetype (molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica) parcial (gerador que acrescenta apenas uma parte a um projeto existente; exemplo: gerar só o pacote de uma nova funcionalidade) standalone (independente: funciona sozinho, sem depender de outro módulo; exemplo: um gerador instalado à parte) que acrescenta uma funcionalidade (parte do produto que entrega um comportamento de negócio; exemplo: cadastro de produtos) a uma aplicação C2 (monolito modular em que cada parte é um pacote dentro de uma única aplicação; exemplo: um app com clientes e produtos no mesmo programa) existente, sem recriar aplicação, POM (Project Object Model: arquivo de configuração do Maven — ferramenta de build, a construção automática do projeto, com compilação e empacotamento; exemplo: o `pom.xml`), entrada (classe que inicia a aplicação; exemplo: `ApiStarter`), configuração (arquivos que ajustam o comportamento da aplicação; exemplo: `application.yml`), rotas compartilhadas (endereços de API usados por mais de uma funcionalidade; exemplo: `/api/health`) ou autenticação (processo de provar quem é o usuário; exemplo: entrar com usuário e senha).

2. Ordem de parada
- Setup (preparação inicial compartilhada; exemplo: criar as pastas do módulo parcial) e Foundational (base obrigatória que bloqueia as fases seguintes; exemplo: preparar a transformação inicial do gerador): pré-requisito, sem parada.
- As fases de feature (etapas ligadas às user stories, histórias de usuário: descrições curtas de uma necessidade; exemplo: US1) abaixo mapeiam para as fases de tarefa do tasks.md (Phase: fase de tarefa; exemplo: Phase 3 reúne T008–T019).
- Termos que aparecem nas fases: interface (conjunto de opções visíveis ao operador; exemplo: as flags do comando); default (valor padrão usado quando o operador não informa nada; exemplo: `false`); merge (junção de arquivos; exemplo: o plugin junta o POM mínimo ao POM da aplicação); modelo (arquivo usado como molde; exemplo: o modelo que vira o controlador); shell (casca: estrutura inicial comum da aplicação, antes de receber novas funcionalidades; exemplo: a geração que cria o app com a primeira funcionalidade); contrato (descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade); derivação (cálculo de um valor a partir de outro; exemplo: montar o caminho do contrato a partir do pacote base).
- Termos que aparecem nas fases (continuação): pós-processador (programa que ajusta o projeto depois da geração; exemplo: o programa que grava o contrato); compositor (programa que junta os fragmentos do pós-processador na ordem correta; exemplo: `PartialFeatureArchetypePostGenerateComposer.groovy`); guarda (verificação automática que impede um estado indesejado; exemplo: falhar quando o pacote informado não é o da aplicação); sentinela (nome inexistente usado só para forçar o modo raiz; exemplo: `__eda_partial_sentinel__`); suíte (conjunto de verificações automáticas que interrompem a construção quando uma regra é violada; exemplo: `PartialModuleDefinitionTest`); fixture (cenário de teste fixo com uma combinação de opções; exemplo: o cenário `partial-feature`); CRUD (Create, Read, Update, Delete: criar, ler, atualizar e apagar registros; exemplo: endpoints de cadastro); Lombok (biblioteca que gera getters e setters automaticamente; exemplo: `@Getter` na entidade); enum (lista fechada de valores; exemplo: status `ATIVO` ou `INATIVO`); API (Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro; exemplo: as rotas `/api/produtos`); H2 (banco de dados que vive só durante o teste; exemplo: o banco criado ao iniciar a aplicação).
- Termos que aparecem nas fases (fim): acionamento (chamada do comando que executa o gerador; exemplo: o `mvn archetype:generate`); integração contínua (execução automática do build e dos testes a cada mudança; exemplo: o fluxo do GitHub Actions); documentação corrente (documentos atuais do projeto, que precisam refletir o código; exemplo: o `README.md`); opção (escolha passada ao gerador para ligar ou desligar uma capacidade; exemplo: `enable_lombok_support`); fileset (conjunto de arquivos que o gerador copia junto; exemplo: o grupo dos testes de contrato); descritor (arquivo que declara as opções e os conjuntos de arquivos do gerador; exemplo: `archetype-metadata.xml`).
- Estado: pendente = tarefa ainda não concluída, marcada com `[ ]`.
- Fases de feature (parar após cada uma):
  1. Fase 1 — Geração parcial mínima ponta a ponta → Phase 3 · pendente
  2. Fase 2 — Interface de 9 opções reutilizadas e defaults espelhados → Phase 4 · pendente
  3. Fase 3 — POM mínimo estático e fronteira do merge → Phase 5 · pendente
  4. Fase 4 — Modelos completos da funcionalidade → Phase 6 · pendente
  5. Fase 5 — Contrato por funcionalidade → Phase 7 · pendente
  6. Fase 6 — Derivação única do caminho do contrato → Phase 8 · pendente
  7. Fase 7 — Pós-processador próprio do parcial → Phase 9 · pendente
  8. Fase 8 — Guarda de pacote e limpeza segura → Phase 10 · pendente
  9. Fase 9 — Migração do shell para o contrato por funcionalidade → Phase 11 · pendente
  10. Fase 10 — Validação de entrada e acionamento seguro → Phase 12 · pendente
  11. Fase 11 — Suítes do parcial e fixture própria → Phase 13 · pendente
  12. Fase 12 — Teste ponta a ponta, integração contínua e documentação corrente → Phase 14 · pendente
- Polish (acabamento e verificação final do ciclo; exemplo: rodar a sequência final de build): executar após a última fase de feature, sem parada.
- Fonte da ordem, das dependências e dos testes: "Mapa de fases" do tasks.md.
- Em divergência entre este texto e o tasks.md, prevalece o tasks.md.

3. Protocolo de execução por fase
FORMATO DAS MENSAGENS
- Toda mensagem ao usuário usa a caixa de 43 `━`, com `CATEGORIA · TÍTULO` e a mensagem dentro.
- Imprima sem cercas, com uma linha em branco antes e depois.

GATE DE PARADA
- Leia o PHASE-MAP v1 (mapa de fases do tasks.md; exemplo: a tabela com 12 fases) antes de executar.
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
  - BLOCO DE HISTÓRICO: uma linha por fase de feature, na ordem do PHASE-MAP v1 do tasks.md, no formato `<N> <marcador> <nome>`, com `<N>` alinhado à direita em 2 colunas; e uma linha final `   <marcador> Polish`. Marcadores: `✅` fase com todas as tarefas [X]; `↪️` fase que será executada a seguir; `⏳` nas demais. Recalcule do tasks.md a cada pergunta; sem data, commit, teste ou arquivo. Exemplo de 3 fases: ` 1 ✅ <nome>`, ` 2 ↪️ <nome>`, ` 3 ⏳ <nome>`, `   ⏳ Polish`.
  - Expanda o BLOCO DE HISTÓRICO; nunca imprima o nome do bloco.
  - options: `Prosseguir` — `Executar a próxima fase agora.`; `Encerrar aqui` — `Encerrar a execução aqui.`
- Se a ferramenta question não existir: imprima o fallback (alternativa textual usada quando a ferramenta não existe; exemplo: o bloco de pergunta impresso no chat) abaixo e encerre o turno.
- Se a resposta não for `Prosseguir` nem `Encerrar aqui`: imprima `ERRO · RESPOSTA INVÁLIDA`; repita a pergunta uma vez; se continuar inválida, imprima `FIM · EXECUÇÃO ENCERRADA` com o resumo.
- Sem próxima fase de feature: imprima `ETAPA · POLISH`, execute o Polish e finalize com `FIM · FASES CONCLUÍDAS`.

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
- Estrutura e caminhos: módulo (parte separada do build; exemplo: o módulo raiz que produz o shell) raiz com `src/main/resources/`, `src/test/archetype-post-generate/`, `src/test/resources/` e `src/test/groovy/`; módulo parcial em `feature-archetype/`, com POM próprio e sem `<parent>`, fora do build raiz; documentos da feature em `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/`; aplicação de demonstração em `target/it-partial/app-clientes`.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B -f feature-archetype/pom.xml clean install`.
- Testes: `mvn -B clean test`; `mvn -B clean integration-test`; `mvn -B test "-Deda.combined=true"`; `mvn -B test "-Deda.verify.installed.jar=true"` (JAR: Java ARchive, arquivo compactado com código e recursos; exemplo: o artefato instalável do molde); suíte isolada com `mvn -B test "-Dtest=PartialModuleDefinitionTest"`.
- Lint: não identificado (nenhum plugin de análise estática — checagem automática do código sem executá-lo; exemplo: avisar variável não usada — aparece no `pom.xml` raiz).
- Framework de testes: suítes Groovy (Groovy: linguagem de programação usada nos scripts do build; exemplo: `run-archetype-post-generate-tests.groovy`) executadas pelo runner (Runner: programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`); JUnit (biblioteca de testes automatizados; exemplo: a classe que verifica o catálogo) 4.13.2 no módulo raiz; JUnit 5 nos projetos gerados; Velocity (motor de modelos que substitui variáveis; exemplo: o programa que preenche o nome da entidade) 2.4.1 em escopo de teste para renderizar os modelos.
- Nomes e módulos: Maven 3.9.16; Java 17 no projeto e JDK (Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: `java` e `javac`) 21 no CI; prefixos `body-`, `variables-`, `generator-` e `snippet-`; tokens (marcadores substituídos na geração; exemplo: `__entity_name__`) `__entity_name__`, `__entity_package_name__` e `${package}`; GAV (grupo, artefato e versão que identificam um artefato Maven; exemplo: `com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT`) do parcial; regex (padrão de texto que valida o formato; exemplo: `^[a-z][a-z0-9_]*$`) de `entity_package_name` igual a `^[a-z][a-z0-9_]*$`.
- CI: CI (Continuous Integration: execução automática do build e dos testes a cada mudança; exemplo: o fluxo do GitHub Actions) em `.github/workflows/ci.yml`, em `windows-latest` com JDK 21; nesta feature, a ordem completa (shell, parcial, cenário combinado, fixtures e JAR instalado) entra na Fase 12.
- Fontes: `pom.xml`, `.github/workflows/ci.yml`, `README.md`, `.specify/memory/constitution.md`, `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md`, `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/spec.md`, `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/tasks.md`, `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/data-model.md`, `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/contracts/verification-suites.md`, `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/quickstart.md`, `.specify/templates/tasks-template.md` e as diretrizes globais do agente (`AGENTS.md`).

5. Metadiretrizes para o Implement (não são requisitos do produto)
- Leia tasks.md, plan.md, spec.md e a constitution (documento com os princípios obrigatórios do projeto; exemplo: `.specify/memory/constitution.md`).
- Siga o "Mapa de fases" e as dependências do tasks.md.
- Implemente por fase, na ordem do tasks.md, parando somente entre fases de feature.
- Respeite os testes indicados na coluna Testes; TDD (Test-Driven Development: escrever o teste antes do código; exemplo: criar a suíte antes da implementação) quando a spec, o plano ou a constitution exigirem.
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
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica. | Contexto da feature |
| Parcial | Gerador que acrescenta apenas uma parte a um projeto existente; exemplo: gerar só o pacote de uma nova funcionalidade. | Contexto da feature |
| Standalone | Independente: funciona sozinho, sem depender de outro módulo; exemplo: um gerador instalado à parte. | Contexto da feature |
| C2 | Monolito modular em que cada parte é um pacote dentro de uma única aplicação; exemplo: um app com clientes e produtos no mesmo programa. | Contexto da feature |
| Funcionalidade | Parte do produto que entrega um comportamento de negócio; exemplo: cadastro de produtos. | Contexto da feature |
| POM | Project Object Model: arquivo de configuração do Maven — ferramenta de build, a construção automática do projeto, com compilação e empacotamento; exemplo: o `pom.xml`. | Contexto da feature; Convenções |
| Maven | Ferramenta de build, a construção automática do projeto, com compilação e empacotamento; exemplo: o comando `mvn install`. | Contexto da feature; Convenções |
| Build | Construção automática do projeto; exemplo: o comando `mvn install`. | Contexto da feature; Convenções |
| Entrada | Classe que inicia a aplicação; exemplo: `ApiStarter`. | Contexto da feature |
| Configuração | Arquivos que ajustam o comportamento da aplicação; exemplo: `application.yml`. | Contexto da feature |
| Rotas compartilhadas | Endereços de API usados por mais de uma funcionalidade; exemplo: `/api/health`. | Contexto da feature |
| Autenticação | Processo de provar quem é o usuário; exemplo: entrar com usuário e senha. | Contexto da feature |
| Setup | Preparação inicial compartilhada; exemplo: criar as pastas do módulo parcial. | Ordem de parada |
| Foundational | Base obrigatória que bloqueia as fases seguintes; exemplo: preparar a transformação inicial do gerador. | Ordem de parada |
| User story | História de usuário: descrição curta de uma necessidade; exemplo: US1. | Ordem de parada |
| Fase de feature | Etapa ligada a uma user story; exemplo: Fase 1. | Ordem de parada |
| Phase | Fase de tarefa do tasks.md; exemplo: Phase 3 reúne T008–T019. | Ordem de parada |
| Interface | Conjunto de opções visíveis ao operador; exemplo: as flags do comando. | Ordem de parada |
| Default | Valor padrão usado quando o operador não informa nada; exemplo: `false`. | Ordem de parada |
| Merge | Junção de arquivos; exemplo: o plugin junta o POM mínimo ao POM da aplicação. | Ordem de parada |
| Modelo | Arquivo usado como molde; exemplo: o modelo que vira o controlador. | Ordem de parada |
| Shell | Casca: estrutura inicial comum da aplicação, antes de receber novas funcionalidades; exemplo: a geração que cria o app com a primeira funcionalidade. | Ordem de parada |
| Contrato | Descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade. | Ordem de parada |
| Derivação | Cálculo de um valor a partir de outro; exemplo: montar o caminho do contrato a partir do pacote base. | Ordem de parada |
| Pós-processador | Programa que ajusta o projeto depois da geração; exemplo: o programa que grava o contrato. | Ordem de parada |
| Compositor | Programa que junta os fragmentos do pós-processador na ordem correta; exemplo: `PartialFeatureArchetypePostGenerateComposer.groovy`. | Ordem de parada |
| Guarda | Verificação automática que impede um estado indesejado; exemplo: falhar quando o pacote informado não é o da aplicação. | Ordem de parada |
| Sentinela | Nome inexistente usado só para forçar o modo raiz; exemplo: `__eda_partial_sentinel__`. | Ordem de parada |
| Suíte | Conjunto de verificações automáticas que interrompem a construção quando uma regra é violada; exemplo: `PartialModuleDefinitionTest`. | Ordem de parada; Convenções |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: o cenário `partial-feature`. | Ordem de parada |
| CRUD | Create, Read, Update, Delete: criar, ler, atualizar e apagar registros; exemplo: endpoints de cadastro. | Ordem de parada |
| Lombok | Biblioteca que gera getters e setters automaticamente; exemplo: `@Getter` na entidade. | Ordem de parada |
| Enum | Lista fechada de valores; exemplo: status `ATIVO` ou `INATIVO`. | Ordem de parada |
| API | Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro; exemplo: as rotas `/api/produtos`. | Ordem de parada |
| H2 | Banco de dados que vive só durante o teste; exemplo: o banco criado ao iniciar a aplicação. | Ordem de parada |
| Acionamento | Chamada do comando que executa o gerador; exemplo: o `mvn archetype:generate`. | Ordem de parada |
| Integração contínua | Execução automática do build e dos testes a cada mudança; exemplo: o fluxo do GitHub Actions. | Ordem de parada |
| Documentação corrente | Documentos atuais do projeto, que precisam refletir o código; exemplo: o `README.md`. | Ordem de parada |
| Opção | Escolha passada ao gerador para ligar ou desligar uma capacidade; exemplo: `enable_lombok_support`. | Ordem de parada |
| Fileset | Conjunto de arquivos que o gerador copia junto; exemplo: o grupo dos testes de contrato. | Ordem de parada |
| Descritor | Arquivo que declara as opções e os conjuntos de arquivos do gerador; exemplo: `archetype-metadata.xml`. | Ordem de parada |
| Pendente | Tarefa ainda não concluída, marcada com `[ ]`. | Ordem de parada |
| Polish | Acabamento e verificação final do ciclo; exemplo: rodar a sequência final de build. | Ordem de parada |
| PHASE-MAP | Mapa de fases do tasks.md; exemplo: a tabela com 12 fases. | Protocolo |
| Fallback | Alternativa textual usada quando a ferramenta não existe; exemplo: o bloco de pergunta impresso no chat. | Protocolo |
| Módulo | Parte separada do build; exemplo: o módulo raiz que produz o shell. | Convenções |
| Análise estática | Checagem automática do código sem executá-lo; exemplo: avisar variável não usada. | Convenções |
| Groovy | Linguagem de programação usada nos scripts do build; exemplo: `run-archetype-post-generate-tests.groovy`. | Convenções |
| Runner | Programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`. | Convenções |
| JUnit | Biblioteca de testes automatizados; exemplo: a classe que verifica o catálogo. | Convenções |
| Velocity | Motor de modelos que substitui variáveis; exemplo: o programa que preenche o nome da entidade. | Convenções |
| JDK | Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: `java` e `javac`. | Convenções |
| Token | Marcador substituído na geração; exemplo: `__entity_name__`. | Convenções |
| GAV | Grupo, artefato e versão que identificam um artefato Maven; exemplo: `com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT`. | Convenções |
| Regex | Padrão de texto que valida o formato; exemplo: `^[a-z][a-z0-9_]*$`. | Convenções |
| CI | Continuous Integration: execução automática do build e dos testes a cada mudança; exemplo: o fluxo do GitHub Actions. | Convenções |
| JAR | Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato instalável do molde. | Convenções |
| Constitution | Documento com os princípios obrigatórios do projeto; exemplo: `.specify/memory/constitution.md`. | Metadiretrizes |
| TDD | Test-Driven Development: escrever o teste antes do código; exemplo: criar a suíte antes da implementação. | Metadiretrizes |
