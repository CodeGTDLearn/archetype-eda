/speckit.implement

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PROGRESSO · TASKS
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Tasks: specs/017-recompose-procedure-files/tasks.md
Modo: FASEADO (0 de 5 fases de feature concluídas)
Fase inicial desta execução: Fase 1 — Separar as referências normativas (Phase 3)

1. Contexto da feature
Feature: Recompor o Procedimento Empacotado em 29 Arquivos com Dono Único por Regra
Plan: specs/017-recompose-procedure-files/plan.md
Spec: specs/017-recompose-procedure-files/spec.md
Tasks: specs/017-recompose-procedure-files/tasks.md
Objetivo: reorganizar o procedimento empacotado `llm-maven-flags-inference/` em 29 arquivos com um único dono por regra (regra que apenas um arquivo pode definir), preservando o comportamento e atualizando as 11 suítes e a documentação pública.

2. Ordem de parada
- Setup (Phase 1) e Foundational (Phase 2): pré-requisito, sem parada. Setup é a preparação do ambiente; Foundational é a fundação compartilhada por todas as histórias.
- Fases de feature (parar após cada uma):
  1. Fase 1 — Separar as referências normativas → Phase 3 · pendente
  2. Fase 2 — Criar a cadeia executável → Phase 4 · pendente
  3. Fase 3 — Eliminar os antigos proprietários → Phase 5 · pendente
  4. Fase 4 — Atualizar as guardas automatizadas → Phase 6 · pendente
  5. Fase 5 — Atualizar a documentação pública → Phase 7 · pendente
- Polish (Phase 8): executar após a última fase de feature, sem parada. Polish é o acabamento e a conferência final.
- Fonte da ordem, das dependências e dos testes: "Mapa de fases" do tasks.md.
- Em divergência entre este texto e o tasks.md, prevalece o tasks.md.

3. Protocolo de execução por fase
FORMATO DAS MENSAGENS
- Toda mensagem ao usuário usa a caixa de 43 `━`, com `CATEGORIA · TÍTULO` e a mensagem dentro.
- Imprima sem cercas, com uma linha em branco antes e depois.

GATE DE PARADA
- Leia o PHASE-MAP v1 (mapa de fases: tabela que liga cada fase da feature a uma Phase interna do tasks.md) antes de executar.
- Execute somente a fase atual.
- Não execute a próxima fase sem a resposta da pergunta.
- Antes de iniciar a fase: confirme que as dependências estão concluídas; se não, imprima `PARADA · DEPENDÊNCIA PENDENTE` e pare.
- Ao iniciar, imprima a caixa de início: `ETAPA · SETUP`, `ETAPA · FOUNDATIONAL`, `FASE <N> · <NOME>` ou `ETAPA · POLISH`.
- Implemente as tarefas da fase e marque como [X] cada tarefa concluída no tasks.md.
- Ao concluir a fase: confira que não sobrou tarefa [ ] e rode os testes indicados na coluna Testes.
- Imprima `RELATÓRIO · FASE <N>` com tarefas, testes e arquivos.
- Se sobrar tarefa: imprima `PARADA · TAREFA PENDENTE` e pare; não pergunte sobre a próxima fase.
- Se o teste falhar: imprima `PARADA · TESTE FALHOU` e pare; não pergunte sobre a próxima fase.
- Após cada fase de feature com próxima fase, chame a ferramenta question uma única vez:
  - header: `Próxima fase`
  - question: `Fase <N> — <nome> concluída. Ir para a Fase <N+1> — <nome>?`
  - options: `Sim` — `Executar a próxima fase agora.`; `Não` — `Encerrar aqui.`
- Se a ferramenta question não existir: imprima o fallback abaixo e encerre o turno.
- Se a resposta não for `Sim` nem `Não`: imprima `ERRO · RESPOSTA INVÁLIDA`; repita a pergunta uma vez; se continuar inválida, imprima `FIM · EXECUÇÃO ENCERRADA` com o resumo.
- Sem próxima fase de feature: imprima `ETAPA · POLISH`, execute o Polish e finalize com `FIM · FASES CONCLUÍDAS`.

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
PRÓXIMA FASE
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Fase <N> — <nome> concluída. Ir para a Fase <N+1> — <nome>?

  [1] Sim — executar a próxima fase.
  [2] Não — encerrar aqui.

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
Responda apenas com 1 (Sim) ou 2 (Não).

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
FIM · EXECUÇÃO ENCERRADA
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
Resumo das fases concluídas:
- <fase>

4. Convenções do projeto para a implementação
- Estrutura e caminhos: módulo Maven único `com.eda-archetype:eda-archetype:0.0.1-SNAPSHOT`, com empacotamento `maven-archetype`; o procedimento fica em `src/main/resources/llm-maven-flags-inference/`; as suítes ficam em `src/test/archetype-post-generate/`; o runner fica em `src/test/groovy/run-archetype-post-generate-tests.groovy`; a documentação pública fica em `README.md` e `_gen/speckit-gen-constitution.md`.
- Build: `mvn -B clean test` para compilar e testar; `mvn -B clean install "-Darchetype.test.skip=true"` para instalar o artefato.
- Testes: `mvn -B clean test` executa as 46 suítes Groovy registradas; `mvn -B clean integration-test` executa as fixtures (cenários de geração); `mvn -B test "-Deda.verify.installed.jar=true"` executa a verificação opt-in do JAR instalado.
- Lint: não identificado no `pom.xml` nem no CI; não há plugin de lint, formatter ou type-check configurado.
- Framework de testes: as suítes do procedimento são scripts Groovy (linguagem de script que roda dentro do Maven) executadas pelo `groovy-maven-plugin` 2.1.1 por meio de um runner próprio; JUnit 4.13.2 está declarado para testes Java, sem suíte Java neste escopo.
- Nomes e módulos: arquivos do procedimento numerados com prefixo de pasta (`01-inicializacao` a `05-referencias-normativas-do-procedimento`); prompts com os cinco campos de cabeçalho; suítes com sufixo `Test.groovy`.
- CI: `.github/workflows/ci.yml`, runner `windows-latest` (Windows hospedado pelo GitHub), JDK 21 Zulu com cache Maven, passos `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B clean integration-test`.
- Fontes: `pom.xml`; `.github/workflows/ci.yml`; `.specify/memory/constitution.md`; `plan.md`; `spec.md`; `tasks.md`; `quickstart.md`; `data-model.md`; `README.md`.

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
| Implement | Comando que executa as tarefas de um plano, fase por fase. | Primeira linha e seção 3 |
| Feature | Entrega com escopo próprio, como esta reorganização do procedimento. | Progresso e seção 1 |
| Tasks | Lista de tarefas que define a ordem e o estado do trabalho. | Progresso e seção 1 |
| Plan | Documento que registra as decisões técnicas e as dependências. | Seção 1 |
| Spec | Documento que registra as histórias de usuário e as prioridades. | Seção 1 |
| Fase | Fatia do trabalho que pode ser implementada, testada e demonstrada sozinha. | Seção 2 |
| Phase | Fase interna do tasks.md; agrupa as tarefas de uma etapa. | Seção 2 |
| User Story | História de usuário: necessidade contada do ponto de vista de um papel. | Seção 2 |
| Setup | Etapa de preparação do ambiente e da estrutura. | Seção 2 |
| Foundational | Etapa de fundação compartilhada por todas as histórias. | Seção 2 |
| Polish | Etapa de acabamento e conferência final. | Seção 2 |
| PHASE-MAP | Tabela que liga cada fase da feature a uma Phase do tasks.md. | Seção 3 |
| Maven | Ferramenta que compila, testa e empacota o projeto. | Seção 4 |
| Groovy | Linguagem de script que roda dentro do Maven. | Seção 4 |
| Suíte | Conjunto de verificações automáticas que falha o build quando o contrato quebra. | Seção 4 |
| Runner | Programa que executa as suítes. | Seção 4 |
| Fixture | Cenário de teste com uma combinação de flags. | Seção 4 |
| JAR | Arquivo compactado que reúne classes e recursos. | Seção 4 |
| CI | Continuous Integration, ou Integração Contínua: rotina automática que compila e testa cada mudança. | Seção 4 |

5. Metadiretrizes para o Implement (não são requisitos do produto)
- Leia tasks.md, plan.md, spec.md e a constitution (documento de princípios do projeto).
- Siga o "Mapa de fases" e as dependências do tasks.md.
- Implemente por fase, na ordem do tasks.md, parando somente entre fases de feature.
- Respeite os testes indicados na coluna Testes; TDD (Test-Driven Development, ou Desenvolvimento Guiado por Testes: escrever o teste antes do código) quando a spec, o plano ou a constitution exigirem.
- Não invente escopo; derive tudo da spec, do plano e do tasks.
- Marque [X] ao concluir cada tarefa.
- Imprima o relatório da fase no bloco `RELATÓRIO · FASE <N>`; não use texto solto.
- Não execute o Polish antes da última fase de feature.
