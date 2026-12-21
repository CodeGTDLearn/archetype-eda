---
description: "Lista de tarefas da feature Auditoria dos Selos e Etapas do Pré-processamento"
---

# Tasks: Auditoria dos Selos e Etapas do Pré-processamento

**Input**: Documentos de design em `specs/037-auditoria-das-03-fases-de-processamento/`

**Prerequisites**: plan.md (obrigatório), spec.md (obrigatório para user stories), research.md, data-model.md, contracts/, quickstart.md, `.specify/memory/constitution.md`

**Tests**: A coluna `Testes` do Mapa de fases (tabela que liga cada fase da feature — funcionalidade entregue em uma rodada de trabalho — à fase de tarefas e à user story — descrição curta de uma necessidade do usuário; aqui cada fase — etapa fechada da entrega, com resultado próprio — é uma user story) está como `Não informado` nas 5 fases. Aplico a spec (especificação da feature; descrição do que deve ser entregue), o plan (plano técnico da feature) e a constitution (conjunto de princípios do projeto): a spec 037 (FR-022, SC-010) e o plan (Testing; research R9) exigem testes para as peças novas e para a integração das três etapas. Por isso há tarefas de teste no início de cada fase de user story. TDD (Test-Driven Development; desenvolvimento guiado por testes: escrever o teste antes do código): escreva o teste, veja-o falhar e só depois implemente.

**Organization**: As tarefas são agrupadas por user story para permitir implementação e teste independentes. Cada user story traz um teste independente (forma de provar que uma user story funciona sozinha). A Fase 1 é o MVP (Minimum Viable Product; menor parte que já entrega utilidade completa).

## Formato das tarefas

- `[ID]`: número sequencial `T001`, `T002`, ... na ordem de execução.
- `[P]`: tarefa paralela (tarefa que pode rodar ao mesmo tempo que outra, em arquivo diferente e sem dependência) — só entra quando é seguro executar em paralelo.
- `[Story]`: user story dona da tarefa (`[US1]`, `[US2]`, ...); Setup, Foundational e Polish não levam label de história.
- **Checkpoint**: ponto de parada para validar uma user story.
- Toda tarefa começa com `- [ ]`, tem ID, labels opcionais e descrição com o caminho exato do arquivo.

## Mapa de fases

As fases de tarefas seguem o template: **Setup** (conjunto inicial de tarefas de preparação do projeto), **Foundational** (conjunto de tarefas básicas que bloqueia as fases de user story), uma fase por user story e **Polish** (fase final de acabamento e validações cruzadas). O bloco abaixo é o **PHASE-MAP v1** (tabela que liga cada fase da feature à fase de tarefas e à user story).

PHASE-MAP v1
MODE: PHASED

| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Auditoria mínima ponta a ponta | US1 | P1 | Phase 3 | — | Não informado |
| Fase 2 | Política de cobertura e prompts não aplicáveis | US2 | P2 | Phase 4 | — | Não informado |
| Fase 3 | Falha de selo obrigatório e robustez do verificador | US3 | P3 | Phase 5 | — | Não informado |
| Fase 4 | Relatório das três etapas | US4 | P4 | Phase 6 | — | Não informado |
| Fase 5 | Fluxo em qualquer harness e preservação do legado | US5 | P5 | Phase 7 | — | Não informado |

FASEAMENTO: DETECTADO (5 fases, via plano (tabela))

Pré-requisitos:
- Phase 1: Setup
- Phase 2: Foundational
- Fase final: Polish

Dependências:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Phase 3+ (Fase N): depende de Foundational + Depende de.
- Polish: depende de todas as fases de feature.

Testes:
- Use a coluna Testes como fonte.
- TDD: tarefas de teste antes da implementação.
- Atualizar suítes existentes: tarefas de atualização na fase indicada.
- Sem testes novos: nenhuma tarefa de teste.
- Não informado: aplicar spec/plan/constitution; default sem testes novos.

Tests: Fases 1 a 5 — Não informado (aplicar spec/plan/constitution; a spec 037 e o plan exigem testes, com TDD; ver tarefas de teste em cada fase).

### Como executar por fase da feature

Caminho canônico: `/speckit-gen/implement` (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Auditoria mínima ponta a ponta. Não execute as demais.`

- Fase 2:
  `/speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Política de cobertura e prompts não aplicáveis. Não execute as demais.`

- Fase 3:
  `/speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Falha de selo obrigatório e robustez do verificador. Não execute as demais.`

- Fase 4:
  `/speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Relatório das três etapas. Não execute as demais.`

- Fase 5:
  `/speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Fluxo em qualquer harness e preservação do legado. Não execute as demais.`

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase ou Phase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".
- Substitua `<IMPLEMENT_COMMAND>` pelo comando detectado em `## SAÍDA`.

## Convenções do projeto para as tarefas

- **Estrutura e caminhos**: o projeto é um archetype (molde que gera um projeto de aplicação a partir de um comando) Maven de módulo único na raiz. O build (processo de compilar, testar e empacotar o artefato) roda com Maven (ferramenta que compila, testa e empacota projetos escritos em Java — linguagem de programação). O ciclo tem pré-processamento (conjunto de etapas de leitura e preparação antes da geração), processamento (etapa em que o Maven gera o módulo) e pós-processamento (etapa que ajusta pastas e arquivos depois da geração); os scripts do build e do pós-processamento usam Groovy (linguagem de programação usada nos scripts do build e do pós-processamento). O stamper (script de build que copia e sela o procedimento) fica em `src/main/groovy/ArchetypePromptAuditStamper.groovy`; os outros arquivos planejados são `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` e `src/main/resources/META-INF/archetype_prompt_audit/PromptAuditVerifier.java`; os 54 arquivos de `src/main/resources/llm-maven-flags-inference/` permanecem sem alteração. A configuração fica em `pom.xml` (arquivo de configuração do Maven). Os testes ficam em `src/test/groovy/run-archetype-post-generate-tests.groovy` (runner — executor de testes) e `src/test/archetype-post-generate/` (suítes — conjuntos de testes); as novas suítes são `PromptAuditStamperContractTest.groovy`, `PromptAuditVerifierTest.groovy`, `PromptAuditProcedureContractTest.groovy` e `PromptAuditSwitchContractTest.groovy`. As fixtures (cenários de teste montados para uma verificação) ficam em `src/test/resources/projects/`. Os documentos da feature ficam em `specs/037-auditoria-das-03-fases-de-processamento/`.
- **Build**: `mvn -B clean install "-Darchetype.test.skip=true"` (passo do CI — Continuous Integration; integração contínua, execução automática de build e testes — em `.github/workflows/ci.yml`); não há `mvnw` nem `mvnw.cmd` no repositório.
- **Testes**: `mvn -B clean test` (executa o runner e as suítes Groovy em `src/test/archetype-post-generate/`); `mvn -B clean integration-test` (24 fixtures de integração — cenários de geração usados nos testes de integração — pelo Maven Archetype Plugin — plugin que executa a geração e os testes de integração do archetype); `mvn -B test "-Deda.verify.installed.jar=true"` (contrato do JAR — Java ARchive; arquivo empacotado que reúne o artefato e seus recursos — instalado, opcional por propriedade).
- **Lint**: não identificado (não há configuração de lint — análise automática de estilo e erros no código — no projeto).
- **Framework de testes** (estrutura que organiza e executa testes): runner Groovy próprio com 48 suítes e 2 helpers (arquivos auxiliares de teste); JUnit 4.13.2 (biblioteca de testes automatizados para Java) para `**/*Test.java` via surefire (plugin do Maven que executa os testes JUnit); 24 fixtures de integração.
- **Nomes e módulos**: módulo único `com.eda-archetype:eda-archetype:0.0.1-SNAPSHOT` (`packaging=maven-archetype`); scripts de build em Groovy; suítes de contrato `*Test.groovy` registradas no runner; pacote de auditoria `META-INF/archetype_prompt_audit/`.
- **CI**: `.github/workflows/ci.yml`, `windows-latest`, JDK 21 (Java Development Kit; kit para desenvolver e executar programas Java) Zulu; passos `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`.
- **Mapa e dados**: o mapa (documento que lista os arquivos do procedimento e fixa a ordem de execução) é `src/main/resources/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md`, com 54 arquivos (48 Markdown — formato de texto simples com marcações leves — e 6 JSON — JavaScript Object Notation; formato de texto para dados estruturados) e 43 documentos obrigatórios. O selo (código curto único que comprova que o prompt — arquivo de instrução que o agente lê e executa em uma etapa — foi aberto até o fim) tem 8 caracteres hexadecimais (sistema numérico de base 16, com dígitos de 0 a 9 e letras de a a f) minúsculos, derivado por SHA-256 (algoritmo de hash usado para gerar o selo) de um hash (resumo digital curto calculado a partir do conteúdo do arquivo) do caminho e do conteúdo. O manifesto (lista de referência com caminho, selo, ordem e política — regra que define quando um prompt é obrigatório, condicional ou sob demanda — de cada prompt) fica em `META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv`, fora de `llm-maven-flags-inference/`. O switch (chave de liga e desliga) `relatorio_etapas` tem padrão desligado. O registro do último ciclo (arquivo único que guarda os selos e etapas do ciclo mais recente e é sobrescrito no ciclo seguinte) fica em `~/.eda-archetype/prompt-audit/last-run.txt`, com linhas `tipo|campo=valor`, percent-encoding (codificação de caracteres especiais em `%XX` para caber em uma linha) e UTF-8 (codificação de texto que representa acentos e caracteres especiais). O verificador determinístico (script — programa curto que executa uma tarefa — que compara o registro com o manifesto e gera sempre a mesma resposta para a mesma entrada) é `PromptAuditVerifier.java`, em modo source-file (execução direta do arquivo `.java` sem compilar antes). O agente de código (programa que lê o procedimento e executa a geração) roda em qualquer harness (ambiente onde o agente de código executa; por exemplo OpenCode ou Spec Kit). Flag (opção que liga ou desliga uma capacidade) nova no catálogo Maven é proibida; a flag existente `show_archetype_post_generate_log` é reaproveitada. Contrato (documento que fixa uma interface ou regra; os documentos desta feature ficam em `contracts/`) e `data-model.md` são a fonte das regras de campo.
- **Limite da prova**: a auditoria prova que cada prompt foi aberto até o fim e percorrido; não prova que o modelo de linguagem (programa que interpreta texto e gera respostas) pensou em cada regra.
- **Fontes**: `specs/037-auditoria-das-03-fases-de-processamento/plan.md`; `spec.md`; `research.md`; `data-model.md`; `contracts/`; `quickstart.md`; `.specify/memory/constitution.md`; `.specify/templates/tasks-template.md`; `pom.xml`; `.github/workflows/ci.yml`; `README.md`.

---

## Phase 1: Setup (Infraestrutura compartilhada)

**Purpose**: Preparar a estrutura do build e os arquivos novos do pacote de auditoria, sem tocar nos arquivos-fonte do procedimento.

- [X] T001 Criar o esqueleto de `src/main/groovy/ArchetypePromptAuditStamper.groovy` com as constantes dos caminhos da pasta-fonte (`src/main/resources/llm-maven-flags-inference/`), da cópia empacotada (`target/classes/llm-maven-flags-inference/`), do manifesto (`target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv`) e da instrução (`src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md`); adicionar em `pom.xml` a execução `archetype-prompt-audit-stamper` do `groovy-maven-plugin` na fase `process-resources` com `<source>${project.basedir}/src/main/groovy/ArchetypePromptAuditStamper.groovy</source>`.
- [X] T002 [P] Criar `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` com o título e os cabeçalhos fixos das seções exigidas por `contracts/procedure-instruction-contract.md` §2 (switch e padrão desligado; selo e registro; condições; log do pós-processamento; verificador e tabela; decisão do usuário; limite da prova; harness), ainda sem conteúdo de implementação.
- [X] T003 [P] Criar `src/main/resources/META-INF/archetype_prompt_audit/PromptAuditVerifier.java` como arquivo Java único em modo source-file, sem biblioteca externa, com `main(String[] args)` que aceita `--manifest <caminho>` e `--record <caminho>` (padrão `~/.eda-archetype/prompt-audit/last-run.txt`) e sai com código `2` e mensagem explicando os parâmetros obrigatórios quando faltar argumento ou arquivo (contrato `contracts/verifier-contract.md` §1, §2, §6).

**Checkpoint**: Estrutura nova criada; arquivos-fonte do procedimento intactos.

---

## Phase 2: Foundational (Pré-requisitos bloqueantes)

**Purpose**: Núcleo compartilhado que todas as user stories usam: cópia selada dos 54 arquivos, manifesto no formato do contrato e leitura determinística do verificador.

**⚠️ CRITICAL**: Nenhuma user story começa antes de esta fase terminar.

- [X] T004 Implementar em `src/main/groovy/ArchetypePromptAuditStamper.groovy` o selo e a cópia: calcular `material = UTF-8(relativePath) + byte 0x00 + bytes(arquivoFonte)` e `seal = hexMinusculo(SHA-256(material))[0..7]` com `valor` de 8 caracteres hexadecimais minúsculos, únicos entre os 54 arquivos; limpar `target/classes/llm-maven-flags-inference/`; copiar os 48 Markdown com a última linha `<!-- EDA-PROMPT-SEAL: <valor> -->` sem alterar o arquivo-fonte, e copiar os 6 JSON byte a byte; falhar o build com mensagem clara se a contagem 54 arquivos / 48 Markdown / 6 JSON divergir ou se houver selo repetido (contrato `contracts/prompt-audit-manifest-contract.md` §2, §3, §6; `data-model.md` `Selo.valor`, `.origem`, `.algoritmo`, `.linhaEmpacotada`).
- [X] T005 Excluir `llm-maven-flags-inference/**` da cópia padrão em `<resources>` de `pom.xml` para que apenas a cópia selada do stamper chegue a `target/classes/llm-maven-flags-inference/` (depende de T004; contrato `contracts/prompt-audit-manifest-contract.md` §1).
- [X] T006 Implementar em `src/main/groovy/ArchetypePromptAuditStamper.groovy` a gravação do manifesto em `target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv`, fora de `llm-maven-flags-inference/`: cabeçalho `# EDA-PROMPT-AUDIT MANIFEST v1` e 54 linhas `entry|order=<1..54>|path=<caminho>|seal=<8 dígitos hexadecimais>|policy=<política>|condition=<texto>`, com valores percent-encoded em UTF-8; usar ordem 1 a 54 do inventário do mapa e política `sempre` nas ordens 1 a 43, `condicional` nas ordens 44 a 49 e `sob-demanda` nas ordens 50 a 54; nesta fase `condition=` fica vazio para os itens não obrigatórios até a Fase 2 (T018) preencher as condições objetivas; falhar se o manifesto não for gravado (depende de T004; contrato §4; `data-model.md` `EntradaDoManifesto.order`, `.path`, `.seal`, `.policy`, `.condition`).
- [X] T007 [P] Implementar em `src/main/resources/META-INF/archetype_prompt_audit/PromptAuditVerifier.java` a leitura do manifesto e do registro: ignorar linhas que começam com `#`, ler linhas `tipo|campo=valor|...`, decodificar valores com percent-encoding UTF-8 e validar os campos obrigatórios por tipo (`prompt`: `order`, `path`, `status`; `processing`: `command`, `exit`; `post`: `log`; `decision`: `choice`, `missing`); usar `--record` padrão `~/.eda-archetype/prompt-audit/last-run.txt`; sair com código `2` em erro de uso ou manifesto inexistente/ilegível/malformado e tratar registro ausente, vazio ou ilegível como 0 linhas (`NAO BATE`, código `1`); não escrever arquivos, não executar comandos e não ler rede (contrato `contracts/verifier-contract.md` §1–§3, §6; `data-model.md` `LinhaDeRegistro`).

**Checkpoint**: Fundação pronta — as fases de user story podem começar.

---

## Phase 3: User Story 1 - Fase 1 — Auditoria mínima ponta a ponta (Priority: P1) 🎯 MVP

**Goal**: entregar a menor fatia ponta a ponta: selo e manifesto no build, switch no prompt inicial, registro do último ciclo e tabela única de conferência.

**Teste independente**: executar o build, conferir o JAR e o manifesto, rodar um ciclo com o switch desligado e outro com o switch ligado, e conferir o registro e a tabela única.

### Testes para User Story 1 (TDD — escrever antes da implementação) ⚠️

> **NOTA: Escreva estes testes primeiro, veja-os falhar antes de implementar.**

- [X] T008 [P] [US1] Criar `src/test/archetype-post-generate/PromptAuditStamperContractTest.groovy` cobrindo a Fase 1: 54 arquivos na pasta-fonte e 54 em `target/classes/llm-maven-flags-inference/` (48 Markdown e 6 JSON); cada Markdown empacotado termina em `<!-- EDA-PROMPT-SEAL: [0-9a-f]{8} -->`; os 48 selos são únicos; os 6 JSON são idênticos byte a byte ao fonte; os 54 arquivos-fonte não contêm `EDA-PROMPT-SEAL` nem o bloco de auditoria; o selo é determinístico (`sha256(pathUtf8 + 0x00 + bytes)[0..7]`); o prompt de entrada empacotado tem o bloco de instrução antes do selo; o manifesto existe em `target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv`, fora de `llm-maven-flags-inference/`, com 54 entradas de caminho, selo, ordem e política.
- [X] T009 [P] [US1] Criar `src/test/archetype-post-generate/PromptAuditVerifierTest.groovy` cobrindo a Fase 1: a saída contém a tabela única com as colunas exatas `Etapa`, `Caminho`, `Selo`, `Status`, `Recebidos/Esperados` e `Resultado`; com manifesto e registro dos 43 itens `sempre` (`status=lido`, selo do manifesto e ordem crescente), a saída mostra `43/43`, `RESULTADO: BATE` e código de saída `0`; sem um selo obrigatório, mostra `RESULTADO: NAO BATE` e código `1`; a mesma entrada produz exatamente a mesma saída.
- [X] T010 [P] [US1] Criar `src/test/archetype-post-generate/PromptAuditProcedureContractTest.groovy` cobrindo a Fase 1: `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` contém o switch `relatorio_etapas` com padrão desligado (`true`, `on` ou `sim` ligam; ausente, `false`, `off`, `nao` ou valor inválido mantêm desligado), o caminho `~/.eda-archetype/prompt-audit/last-run.txt`, a exibição `SELO <seal>` em cada prompt lido, a gravação incremental de `prompt|order=...|path=...|seal=...|status=lido|condition=...` com a primeira linha `prompt` de um novo ciclo truncando o anterior, o comando `java PromptAuditVerifier.java --manifest <manifesto> --record <registro>` e a tabela única; o prompt de entrada empacotado `target/classes/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md` contém o bloco antes da linha de selo e o arquivo-fonte correspondente permanece sem o bloco e sem selo (contratos `contracts/record-and-switch-contract.md` §1–§3 e `contracts/procedure-instruction-contract.md` §1–§3).
- [X] T011 [US1] Registrar no runner `src/test/groovy/run-archetype-post-generate-tests.groovy` as suítes `PromptAuditStamperContractTest.groovy`, `PromptAuditVerifierTest.groovy` e `PromptAuditProcedureContractTest.groovy` na lista `suites`, mantendo o total de entradas igual ao número de arquivos de suíte em `src/test/archetype-post-generate/` (depende de T008, T009 e T010; `CoverageRegistryTest.groovy`).

### Implementação para User Story 1

- [X] T012 [P] [US1] Preencher `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` com a instrução mínima do switch e do registro: ler `relatorio_etapas` no prompt inicial e, se ausente/desligado/inválido, manter o fluxo atual; se ligado, exibir `SELO <seal>` na resposta de cada prompt Markdown lido até o fim, gravar imediatamente `prompt|order=<order>|path=<path>|seal=<seal>|status=lido|condition=` em `~/.eda-archetype/prompt-audit/last-run.txt` (UTF-8 sem BOM — marca opcional no início de um arquivo de texto —, linha `tipo|campo=valor`, valores percent-encoded, primeira linha `prompt` do ciclo trunca o arquivo anterior, sem histórico), executar `java PromptAuditVerifier.java --manifest <manifesto> --record <registro>` e mostrar a tabela única e o resultado; declarar que a pasta é artefato de trabalho fora do repositório e que a concorrência entre ciclos fica fora do escopo (a última escrita vence) (contratos `contracts/record-and-switch-contract.md` §1–§3.1 e `contracts/procedure-instruction-contract.md` §2; `data-model.md` `SwitchRelatorioEtapas.nome`, `.valor`, `.padrao`, `.efeitos` e `RegistroDoUltimoCiclo.caminho`, `.formato`, `.ciclo`, `.historico`, `.concorrencia`).
- [X] T013 [P] [US1] Implementar em `src/main/groovy/ArchetypePromptAuditStamper.groovy` a injeção do conteúdo de `audit-instruction.md` somente na cópia empacotada do prompt de entrada `01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md`, antes da linha de selo: arquivo-fonte + duas quebras de linha + bloco de instrução + duas quebras de linha + `<!-- EDA-PROMPT-SEAL: <seal> -->` como última linha; os outros 47 Markdown empacotados (42 documentos e 5 referências) recebem apenas o selo, os 6 JSON continuam cópia byte a byte e nenhum dos 54 arquivos-fonte muda (contrato `contracts/prompt-audit-manifest-contract.md` §3 e `contracts/procedure-instruction-contract.md` §1; `data-model.md` `InstrucaoDeAuditoria.origem`, `.destino`, `.conteudo`, `.fonte`).
- [X] T014 [P] [US1] Implementar em `src/main/resources/META-INF/archetype_prompt_audit/PromptAuditVerifier.java` a verificação mínima e a tabela única: classificar cada item `sempre` como `lido` quando houver linha `prompt` com `status=lido`, `seal` igual ao do manifesto e ordem crescente de `order`, ou `faltando` caso contrário; contar `recebidos` (0 a 43) e `esperados = 43`; definir `resultado = bate` somente com os 43 obrigatórios válidos e `codigoSaida` `0` para `bate` e `1` para `nao_bate`; imprimir uma linha por item do manifesto com as colunas exatas `Etapa`, `Caminho`, `Selo`, `Status`, `Recebidos/Esperados` e `Resultado`, e a linha final `RESULTADO: BATE` ou `RESULTADO: NAO BATE (recebidos/esperados=<n>/43)` (contrato `contracts/verifier-contract.md` §2–§4; `data-model.md` `ResultadoDaVerificacao.statusPorItem`, `.recebidos`, `.esperados`, `.resultado`, `.codigoSaida`, `.linhasDaTabela`).
- [X] T015 [US1] Validar a Fase 1 com `mvn -B clean test`, conferindo as três suítes novas verdes, 43/43 e `BATE` no ciclo completo, sobrescrita do registro no segundo ciclo e fluxo inalterado com o switch desligado (critérios da Fase 1 em `plan.md` linhas 114-121; FR-001, FR-002, FR-003, FR-005, FR-006, FR-007, FR-008, FR-011, FR-012, FR-018; SC-001, SC-003, SC-009, SC-012).

**Checkpoint**: User Story 1 funciona de ponta a ponta e pode ser validada sozinha (MVP).

---

## Phase 4: User Story 2 - Fase 2 — Política de cobertura e prompts não aplicáveis (Priority: P2)

**Goal**: classificar os 54 arquivos em `sempre`, `condicional` e `sob-demanda` e listar todos na tabela, marcando `nao_aplicavel` quando não acionados.

**Teste independente**: ler o manifesto e a tabela de um ciclo e conferir que os 54 arquivos aparecem uma única vez, classificados em exatamente uma política, com os não acionados marcados como `nao_aplicavel`.

### Testes para User Story 2 (TDD — escrever antes da implementação) ⚠️

> **NOTA: Escreva estes testes primeiro, veja-os falhar antes de implementar.**

- [X] T016 [P] [US2] Estender `src/test/archetype-post-generate/PromptAuditStamperContractTest.groovy` com verificações da Fase 2: manifesto com exatamente 54 linhas `entry` (43 `sempre` ordem 1–43, 6 `condicional` ordem 44–49, 5 `sob-demanda` ordem 50–54), caminhos únicos iguais aos 54 da pasta-fonte, ordem global dos 43 documentos igual à ordem do mapa `src/main/resources/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md`, `condition` vazia nos 43 itens `sempre` e preenchida nos 11 itens não obrigatórios conforme as condições objetivas de `contracts/prompt-audit-manifest-contract.md` §5.2–§5.3, 54 selos únicos de 8 dígitos hexadecimais, os totais 54 arquivos / 48 Markdown / 6 JSON / 43 documentos / 6 condicionais / 5 sob-demanda, e testar as regras de falha do stamper (mapa ausente/divergente, arquivo novo/removido/renomeado em `src/main/resources/llm-maven-flags-inference/`, contagem diferente de 54/48/6/43/6/5 e selo repetido) com fixture temporária, confirmando mensagem clara e falha do build.
- [X] T017 [P] [US2] Estender `src/test/archetype-post-generate/PromptAuditVerifierTest.groovy` com verificações da Fase 2: a tabela lista as 54 entradas na ordem do manifesto; linhas `status=nao_aplicavel` em `condicional`/`sob-demanda` não contam falta e mantêm `BATE` quando os 43 obrigatórios estão válidos; ausência de linha em item não obrigatório é tratada como `nao_aplicavel`; item acionado com `status=sem_selo` ou selo divergente conta falta e resulta `NAO BATE` com código `1`; `nao_aplicavel` em item `sempre` é inválido e resulta `NAO BATE` com código `1`; manifesto incompleto ou fora de sincronia (entrada faltando/sobrando, caminho ou ordem divergente) gera `NAO BATE` e código `1`; manifesto malformado ou ilegível gera código `2` (contrato `contracts/verifier-contract.md` §2–§4; SC-004, SC-005).

### Implementação para User Story 2

- [X] T018 [P] [US2] Atualizar `src/main/groovy/ArchetypePromptAuditStamper.groovy` para ler o mapa de `01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md` como fonte única da ordem, validar contra a árvore os totais 54 arquivos (48 Markdown, 6 JSON), 43 documentos, 6 condicionais, 5 sob-demanda e a distribuição 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5, e gravar no manifesto `policy` (`sempre`, `condicional` ou `sob-demanda`) e `condition` objetiva das tabelas de `contracts/prompt-audit-manifest-contract.md` §5.2–§5.3 (vazia somente para `sempre`); falhar o build com mensagem clara quando a pasta-fonte, o mapa ou os selos divergirem (contrato §4–§6; `data-model.md` `EntradaDoManifesto.order`, `.path`, `.seal`, `.policy`, `.condition`, `PoliticaDeCobertura`, `CondicaoDeAcionamento`).
- [X] T019 [P] [US2] Atualizar `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` com a política de cobertura: avaliar a condição objetiva de cada item `condicional` ou `sob-demanda` declarada no manifesto; gravar `status=lido` (acionado e lido, com o selo do manifesto para JSON), `status=nao_aplicavel` (não acionado, `seal=-`, com a condição) ou `status=sem_selo` (acionado sem selo, `seal=-`); listar todos os 54 itens na tabela única (contrato `contracts/record-and-switch-contract.md` §3.1; FR-009, FR-010; `data-model.md` `LinhaDeRegistro` tipo `prompt`: `order`, `path`, `status`, `seal`, `condition`).
- [X] T020 [P] [US2] Atualizar `src/main/resources/META-INF/archetype_prompt_audit/PromptAuditVerifier.java` para listar e classificar as 54 entradas do manifesto: `sempre` exige `lido` com selo igual; `condicional` e `sob-demanda` aceitam `lido`, `nao_aplicavel` (não conta falta) ou `sem_selo`/selo divergente (conta falta), e ausência de linha é tratada como `nao_aplicavel`; `nao_aplicavel` em item `sempre` é inválido; manter `esperados = 43` e `resultado = bate` somente com os 43 obrigatórios válidos e nenhum acionado sem selo (contrato `contracts/verifier-contract.md` §3–§4; `data-model.md` `ResultadoDaVerificacao.statusPorItem`, `.recebidos`, `.esperados`, `.resultado`).
- [X] T021 [US2] Validar a Fase 2 com `mvn -B clean test`, conferindo 54 entradas no manifesto (43/6/5), 11 condições não vazias, 0 falta indevida para `nao_aplicavel` e falta correta para acionado sem selo (critérios da Fase 2 em `plan.md` linhas 123-130; FR-003, FR-004, FR-005, FR-009, FR-010; SC-004, SC-005).

**Checkpoint**: User Stories 1 e 2 funcionam; os 54 itens aparecem classificados e os não aplicáveis não geram falsa falta.

---

## Phase 5: User Story 3 - Fase 3 — Falha de selo obrigatório e robustez do verificador (Priority: P3)

**Goal**: detectar selos faltando, fora de ordem ou inválidos, mostrar a falha e perguntar ao usuário o que fazer; nunca marcar `BATE` com falta obrigatória.

**Teste independente**: simular registro completo, registro com selo obrigatório faltando, selos fora de ordem e selo inválido, e conferir em cada caso a tabela, o código de saída e a pergunta ao usuário.

### Testes para User Story 3 (TDD — escrever antes da implementação) ⚠️

> **NOTA: Escreva estes testes primeiro, veja-os falhar antes de implementar.**

- [X] T022 [P] [US3] Estender `src/test/archetype-post-generate/PromptAuditVerifierTest.groovy` com cenários de falha: falta de selo obrigatório (linha ausente ou `sem_selo`) gera status `faltando`, código `1`, `RESULTADO: NAO BATE` e linha `DECISAO_NECESSARIA: falta selo obrigatorio <path-ou-order>`; selos obrigatórios fora da ordem global geram status `fora_de_ordem`, código `1` e `NAO BATE`; selo diferente do manifesto gera status `invalido`, código `1` e `NAO BATE`; linha `decision|choice=continuar|missing=...` aparece como `Etapa=decisao` com `choice` e `missing` e o resultado continua `NAO BATE`; linha `decision|choice=parar|missing=...` também aparece; nenhum cenário de falta obrigatória resulta `BATE`; registro ausente, vazio ou ilegível gera 0/43, status `faltando`, `RESULTADO: NAO BATE` e código `1` (contrato `contracts/verifier-contract.md` §2–§5; SC-005, SC-006, SC-013).
- [X] T023 [P] [US3] Estender `src/test/archetype-post-generate/PromptAuditProcedureContractTest.groovy` com verificações da Fase 3: a instrução manda mostrar a falha e perguntar ao usuário se ele quer **parar** ou **continuar** quando o verificador imprimir `DECISAO_NECESSARIA: falta selo obrigatorio ...`; gravar `decision|choice=<parar|continuar>|missing=<caminho-ou-ordem>` e `note` opcional; se `continuar`, manter `NAO BATE` e exibir a decisão na tabela; se `parar`, encerrar o ciclo (contratos `contracts/record-and-switch-contract.md` §3.4 e `contracts/procedure-instruction-contract.md` §2).

### Implementação para User Story 3

- [X] T024 [P] [US3] Atualizar `src/main/resources/META-INF/archetype_prompt_audit/PromptAuditVerifier.java` com a classificação completa por item (`lido`, `nao_aplicavel`, `faltando`, `fora_de_ordem`, `invalido`), a contagem correta de faltas, a impressão de `DECISAO_NECESSARIA: falta selo obrigatorio <path-ou-order>` antes do resumo quando faltar item `sempre`, a leitura e exibição de linhas `decision` como linha `Etapa=decisao` com `choice` e `missing`, o código `1` para qualquer `NAO BATE` e `0` somente para `BATE`, sem nunca converter falta obrigatória em `BATE` mesmo com `choice=continuar` (contrato `contracts/verifier-contract.md` §2–§5; `data-model.md` `ResultadoDaVerificacao.decisaoNecessaria`, `LinhaDeRegistro` tipo `decision`: `choice`, `missing`, `note`).
- [X] T025 [P] [US3] Atualizar `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` com a regra de decisão: ao ver `DECISAO_NECESSARIA`, mostrar a falha ao usuário e perguntar se ele quer parar ou continuar; gravar a linha `decision` correspondente no registro do último ciclo; se continuar, manter o resultado `NAO BATE` e a decisão na tabela única; se parar, encerrar o ciclo (contrato `contracts/record-and-switch-contract.md` §3.4; FR-014; SC-013).
- [X] T026 [US3] Validar a Fase 3 com `mvn -B clean test`, conferindo os cenários completo, falta obrigatória, fora de ordem, selo inválido e acionado sem selo, com tabela, mensagem de decisão, código de saída e decisão registrada (critérios da Fase 3 em `plan.md` linhas 132-139; FR-011, FR-012, FR-013, FR-014; SC-005, SC-006, SC-013).

**Checkpoint**: O verificador é robusto a falhas e nenhuma falta obrigatória passa como sucesso.

---

## Phase 6: User Story 4 - Fase 4 — Relatório das três etapas (Priority: P4)

**Goal**: consolidar pré-processamento, processamento e pós-processamento no mesmo registro e na mesma tabela, ligando `show_archetype_post_generate_log` automaticamente com o switch ligado e sem criar flag nova.

**Teste independente**: executar um ciclo com o switch ligado e outro com o switch desligado; conferir que a tabela do ciclo ligado mostra as três etapas, o comando sem valores de flags, o código de saída e o log do pós-processamento, e que o ciclo desligado não muda.

### Testes para User Story 4 (TDD — escrever antes da implementação) ⚠️

> **NOTA: Escreva estes testes primeiro, veja-os falhar antes de implementar.**

- [X] T027 [P] [US4] Criar `src/test/archetype-post-generate/PromptAuditSwitchContractTest.groovy` cobrindo a Fase 4: `show_archetype_post_generate_log` continua entre as 29 flags do catálogo `target/classes/META-INF/maven/archetype-metadata.xml`; nenhuma flag nova e nenhum `relatorio_etapas` são adicionados ao catálogo Maven; a instrução manda acrescentar `-Dshow_archetype_post_generate_log=true` ao comando Maven quando `relatorio_etapas` está ligado e não criar flag nova; a instrução manda gravar `processing|command=<comando completo>|exit=<código>` e `post|log=<log do pós-processamento>` no registro; com o switch desligado, `show_archetype_post_generate_log` permanece no padrão `false` e o fluxo não muda (contratos `contracts/record-and-switch-contract.md` §1, §3.2, §3.3, §4 e `contracts/prompt-audit-manifest-contract.md`; FR-015, FR-016, FR-024; SC-007).
- [X] T028 [US4] Registrar `PromptAuditSwitchContractTest.groovy` no runner `src/test/groovy/run-archetype-post-generate-tests.groovy` na lista `suites`, mantendo o total de entradas igual ao número de arquivos de suíte em `src/test/archetype-post-generate/` (depende de T027; `CoverageRegistryTest.groovy`).
- [X] T029 [P] [US4] Estender `src/test/archetype-post-generate/PromptAuditVerifierTest.groovy` com verificações da Fase 4: linhas `processing|command=...|exit=0` e `post|log=...` aparecem na tabela única com `Etapa=processamento` (comando com cada `-Dnome=valor` exibido como `-Dnome=***`, `Status=exit 0`, `Resultado=ok` ou `falhou`) e `Etapa=pos-processamento` (log, `Status=log`, `Resultado=ok` ou `falhou`); ausência de `processing`/`post` é reportada como pendência sem alterar o critério de `BATE` do pré-processamento; valores das flags nunca aparecem na saída; as três etapas aparecem consolidadas na mesma tabela (contrato `contracts/verifier-contract.md` §3–§4; FR-012, FR-015, FR-017; SC-007).

### Implementação para User Story 4

- [X] T030 [P] [US4] Atualizar `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` com as instruções das três etapas: ao montar o comando Maven, acrescentar `-Dshow_archetype_post_generate_log=true` quando `relatorio_etapas` estiver ligado; após executar, gravar `processing|command=<comando Maven completo>|exit=<código de saída inteiro>` no registro; capturar o log do pós-processamento emitido pelo pós-processador existente e gravar `post|log=<texto do log>`; exibir o processamento sem os valores das flags (`-Dnome=***`) e com o código de saída; não criar flag nova no catálogo Maven nem alterar o pós-processador (contratos `contracts/record-and-switch-contract.md` §3.2–§3.4 e §4, e `contracts/procedure-instruction-contract.md` §2; FR-015, FR-016, FR-017).
- [X] T031 [P] [US4] Atualizar `src/main/resources/META-INF/archetype_prompt_audit/PromptAuditVerifier.java` para incluir as linhas `processing` e `post` do registro na tabela única: `Etapa=processamento` com o comando tendo cada `-Dflag=valor` mascarado para `-Dflag=***`, `Status=exit <número>`, `Resultado=ok` quando `exit=0` ou `falhou` caso contrário; `Etapa=pos-processamento` com o log, `Status=log`, `Resultado=ok`/`falhou`; reportar ausência como pendência sem mudar o critério de `BATE` do pré-processamento e nunca imprimir valores de flags (contrato `contracts/verifier-contract.md` §3–§4; `data-model.md` `LinhaDeRegistro` tipos `processing` (`command`, `exit`) e `post` (`log`), `ResultadoDaVerificacao.linhasDaTabela`).
- [X] T032 [US4] Validar a Fase 4 com `mvn -B clean test`, conferindo a tabela com as três etapas, o comando sem valores de flags, o código de saída, o log do pós-processamento, as 29 flags no catálogo e o fluxo inalterado com o switch desligado (critérios da Fase 4 em `plan.md` linhas 141-148; FR-015, FR-016, FR-017; SC-007).

**Checkpoint**: As três etapas do ciclo aparecem na mesma tabela única e o log do pós-processamento liga automaticamente.

---

## Phase 7: User Story 5 - Fase 5 — Fluxo em qualquer harness e preservação do legado (Priority: P5)

**Goal**: fechar o fluxo em qualquer harness usando apenas instrução e script, declarar o limite da prova e provar que prompts-fonte, mapa, JSON e testes atuais permanecem válidos, inclusive no JAR instalado.

**Teste independente**: executar o fluxo ligado e desligado em mais de um harness usando apenas instrução e script; comparar prompts-fonte, mapa e testes atuais; conferir o JAR instalado.

### Testes para User Story 5 (TDD — escrever antes da implementação) ⚠️

> **NOTA: Escreva estes testes primeiro, veja-os falhar antes de implementar.**

- [X] T033 [P] [US5] Estender `src/test/archetype-post-generate/PromptAuditProcedureContractTest.groovy` com verificações da Fase 5: a instrução contém o limite da prova (prova que cada prompt foi aberto até o fim e percorrido; não prova que o modelo de linguagem pensou em cada regra), declara ausência de histórico (apenas o registro do último ciclo), cita `META-INF/archetype_prompt_audit/`, `java PromptAuditVerifier.java`, `show_archetype_post_generate_log` e `relatorio_etapas`, e não referencia log de ferramenta de harness; os 54 arquivos-fonte (48 Markdown e 6 JSON), o mapa com 43 documentos e a distribuição 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5 permanecem iguais e sem `EDA-PROMPT-SEAL` nem bloco de auditoria; o prompt de entrada empacotado termina na linha de selo (contratos `contracts/procedure-instruction-contract.md` §2–§3; FR-019, FR-020, FR-021, FR-025; SC-002, SC-008, SC-011).
- [X] T034 [P] [US5] Estender `src/test/archetype-post-generate/PromptAuditSwitchContractTest.groovy` com verificações da Fase 5: o fluxo ligado e desligado é demonstrável em OpenCode e Spec Kit usando apenas instrução e script, sem depender de log de ferramenta do harness; a instrução não cita nomes de ferramentas internas de harness nem segredo; as 4 suítes novas estão registradas no runner; o `README.md` contém o trecho-modelo do prompt inicial com `relatorio_etapas` e o padrão desligado; e, sob `-Deda.verify.installed.jar=true`, o JAR instalado em `~/.m2/repository/com/eda-archetype/eda-archetype/0.0.1-SNAPSHOT/eda-archetype-0.0.1-SNAPSHOT.jar` contém os 48 Markdown selados, os 6 JSON idênticos ao fonte e o manifesto em `META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv` fora de `llm-maven-flags-inference/` (FR-019, FR-022; SC-008, SC-010, SC-011; `plan.md` validação).

### Implementação para User Story 5

- [X] T035 [P] [US5] Atualizar `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` para declarar o limite da prova (prova que cada prompt foi aberto até o fim e percorrido; não prova que o modelo de linguagem pensou em cada regra), a ausência de histórico, o caminho `META-INF/archetype_prompt_audit/` para extrair o verificador e o manifesto do JAR, a independência de log de ferramenta do harness e a execução em OpenCode, Spec Kit ou outro harness usando apenas instrução e script; garantir que o bloco não manda alterar prompts-fonte, mapa, JSON ou catálogo Maven (contrato `contracts/procedure-instruction-contract.md` §2–§3; FR-019, FR-020, FR-025; SC-008, SC-011).
- [X] T036 [P] [US5] Atualizar `README.md` somente nas seções que descrevem a montagem do artefato e a auditoria de selos e etapas: novo script de build `ArchetypePromptAuditStamper.groovy`, manifesto em `META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv`, switch `relatorio_etapas` (padrão desligado), incluir o trecho-modelo do prompt inicial com `relatorio_etapas` (padrão desligado; `true`, `on` ou `sim` ligam), registro `~/.eda-archetype/prompt-audit/last-run.txt` (último ciclo, sobrescrito), verificador `PromptAuditVerifier.java` em modo source-file; preservar as contagens publicadas (29 flags, 42 entidades, 72 fragmentos, 13 filesets, 87 templates, 54 arquivos) e não escrever contagem de suítes, checks ou fixtures em texto (FR-019, FR-020, FR-022; SC-008, SC-011; `ReadmeConsistencyTest.groovy`).
- [X] T037 [US5] Executar `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`; confirmar 100% das suítes atuais e novas verdes, 54 arquivos (48 Markdown e 6 JSON), 43 documentos, 29 flags, JAR instalado com selos e manifesto, e nenhuma edição em `target/` ou `graphify-out/` (critérios da Fase 5 em `plan.md` linhas 150-157; FR-019, FR-020, FR-021, FR-022, FR-023, FR-024, FR-025; SC-002, SC-008, SC-010, SC-011).

**Checkpoint**: O fluxo fecha em qualquer harness e o legado está preservado.

---

## Phase 8: Polish & Cross-Cutting Concerns

**Purpose**: Melhorias e validações que cruzam todas as user stories.

- [X] T038 [P] Executar os roteiros de `specs/037-auditoria-das-03-fases-de-processamento/quickstart.md` (seções 1 a 6): hash dos 54 arquivos-fonte antes e depois, 54 arquivos empacotados (48 selados e 6 JSON idênticos), manifesto 54 entradas com 43/6/5 e 11 condições, cenários completo/faltando/fora de ordem/inválido/nao_aplicavel/acionado sem selo, switch ligado e desligado com as três etapas e JAR instalado (FR-022; SC-001 a SC-013).
- [X] T039 [P] Conferir o escopo final: `src/main/resources/llm-maven-flags-inference/` com 54 arquivos (48 Markdown e 6 JSON) sem arquivo novo nem alteração, catálogo Maven com 29 flags e sem `relatorio_etapas`, `target/` e `graphify-out/` não editados (saídas geradas) e as 4 suítes novas registradas no runner (FR-021, FR-023, FR-024; SC-002, SC-010).

**Checkpoint**: Entrega validada contra o quickstart e o escopo preservado.

---

## Dependências & Ordem de Execução

### Dependências entre fases

- **Setup (Phase 1)**: sem dependência; pode começar imediatamente.
- **Foundational (Phase 2)**: depende de Setup; bloqueia todas as fases de user story.
- **User Stories (Phase 3+)**: todas dependem de Foundational; na tabela PHASE-MAP v1, a coluna `DEPENDS ON` é `—` para as 5 fases, ou seja, não há dependência lógica de uma user story em outra.
  - **User Story 1 (P1, Phase 3)**: pode começar após Foundational; é o MVP.
  - **User Story 2 (P2, Phase 4)**: pode começar após Foundational; é independente em valor, mas na prática edita os mesmos arquivos da US1.
  - **User Story 3 (P3, Phase 5)**: pode começar após Foundational; é independente em valor, mas na prática edita os mesmos arquivos da US2.
  - **User Story 4 (P4, Phase 6)**: pode começar após Foundational; é independente em valor, mas na prática edita os mesmos arquivos da US3.
  - **User Story 5 (P5, Phase 7)**: pode começar após Foundational; é independente em valor, mas na prática edita os mesmos arquivos da US4.
- **Polish (Phase 8)**: depende de todas as fases de feature.

### User Story Dependencies

- **User Story 1 (P1)**: começa após Foundational (Phase 2); `DEPENDS ON = —`; sem dependência de outra história.
- **User Story 2 (P2)**: começa após Foundational (Phase 2); `DEPENDS ON = —`; integra com a US1 no mesmo verificador e manifesto.
- **User Story 3 (P3)**: começa após Foundational (Phase 2); `DEPENDS ON = —`; integra com a US2 no mesmo verificador.
- **User Story 4 (P4)**: começa após Foundational (Phase 2); `DEPENDS ON = —`; integra com a US3 na mesma tabela.
- **User Story 5 (P5)**: começa após Foundational (Phase 2); `DEPENDS ON = —`; valida o conjunto das histórias anteriores.
- **Atenção de arquivo**: as Fases 3 a 7 editam os mesmos arquivos (`ArchetypePromptAuditStamper.groovy`, `audit-instruction.md`, `PromptAuditVerifier.java` e as suítes). Por isso, execute as fases em ordem de prioridade (P1 → P2 → P3 → P4 → P5); o paralelismo seguro é apenas entre arquivos diferentes dentro da mesma fase.

### Within Each User Story

- Os testes (quando existem) vêm antes da implementação e devem falhar antes de implementar.
- O selo/manifesto e o verificador são a base antes das instruções e das telas de saída.
- O núcleo de cada fase deve passar antes de avançar para a próxima prioridade.
- Pare em cada checkpoint para validar a user story isoladamente.

### Grafo de dependências das tarefas

```text
Phase 1 (T001–T003)
  -> Phase 2 (T004–T007)
       -> Phase 3 (US1: T008–T015) 🎯 MVP
            -> Phase 4 (US2: T016–T021)
                 -> Phase 5 (US3: T022–T026)
                      -> Phase 6 (US4: T027–T032)
                           -> Phase 7 (US5: T033–T037)
                                -> Phase 8 (Polish: T038–T039)
```

- T005 e T006 dependem de T004 (mesmo arquivo do stamper).
- T011 depende de T008, T009 e T010 (as suítes precisam existir para entrar no runner).
- T015 depende de T012, T013 e T014.
- T018, T019 e T020 dependem de T016 e T017 e das tarefas da Fase 3.
- T024 e T025 dependem de T022 e T023.
- T028 depende de T027 (suite criada antes de registrar no runner).
- T030 e T031 dependem de T029.
- T032 depende de T030 e T031; T037 depende de T033–T036.
- T035 e T036 dependem de T033 e T034 (TDD: testes antes da implementação).
- T038 e T039 dependem de todas as fases anteriores.

### Oportunidades de paralelismo

- Na Fase 1: T002 e T003 podem rodar em paralelo (arquivos diferentes).
- Na Fase 2: T007 pode rodar em paralelo com T004–T006 (arquivo do verificador é diferente do stamper e do `pom.xml`).
- Na Fase 3 (US1): T008, T009 e T010 podem rodar em paralelo; depois T012, T013 e T014 podem rodar em paralelo.
- Na Fase 4 (US2): T016 e T017 podem rodar em paralelo; depois T018, T019 e T020 podem rodar em paralelo.
- Na Fase 5 (US3): T022 e T023 podem rodar em paralelo; depois T024 e T025 podem rodar em paralelo.
- Na Fase 6 (US4): T027 e T029 podem rodar em paralelo; depois T030 e T031 podem rodar em paralelo.
- Na Fase 7 (US5): T033 e T034 podem rodar em paralelo; depois de os testes existirem, T035 e T036 podem rodar em paralelo (arquivos diferentes).
- No Polish: T038 e T039 podem rodar em paralelo (verificações independentes).

---

## Exemplo de paralelismo: User Story 1

```text
# Testes da Fase 1 em paralelo (arquivos diferentes):
Tarefa: T008 Criar PromptAuditStamperContractTest.groovy
Tarefa: T009 Criar PromptAuditVerifierTest.groovy
Tarefa: T010 Criar PromptAuditProcedureContractTest.groovy

# Implementação da Fase 1 em paralelo (arquivos diferentes):
Tarefa: T012 Preencher audit-instruction.md
Tarefa: T013 Injetar instrução na cópia empacotada do prompt de entrada
Tarefa: T014 Implementar verificação mínima e tabela única no verificador
```

---

## Estratégia de implementação

### MVP primeiro (User Story 1 apenas)

1. Complete a Phase 1: Setup.
2. Complete a Phase 2: Foundational (CRÍTICO — bloqueia todas as histórias).
3. Complete a Phase 3: User Story 1.
4. **PARE e VALIDE**: teste a User Story 1 isoladamente com `mvn -B clean test` e os cenários da Fase 1.
5. Entregue/demonstre o MVP se estiver pronto.

### Entrega incremental

1. Setup + Foundational → fundação pronta.
2. Adicione User Story 1 → teste isoladamente → entregue/demonstre (MVP).
3. Adicione User Story 2 → teste isoladamente → entregue/demonstre.
4. Adicione User Story 3 → teste isoladamente → entregue/demonstre.
5. Adicione User Story 4 → teste isoladamente → entregue/demonstre.
6. Adicione User Story 5 → teste isoladamente → entregue/demonstre.
7. Cada história agrega valor sem quebrar as anteriores.

### Estratégia de equipe paralela

Com mais de uma pessoa:

1. A equipe conclui Setup + Foundational em conjunto.
2. Depois de Foundational, as histórias podem ser trabalhadas em paralelo em valor, mas os arquivos compartilhados (`ArchetypePromptAuditStamper.groovy`, `audit-instruction.md`, `PromptAuditVerifier.java`, suítes e runner) impedem edição simultânea segura; prefira dividir por arquivos dentro da mesma fase ou executar em ordem P1 → P5.
3. Cada história termina e integra de forma independente.

---

## Notas

- Tarefas `[P]` = arquivos diferentes, sem dependência de tarefa incompleta.
- `[USn]` mapeia a tarefa para a user story, para rastreabilidade.
- Cada user story deve ser completável e testável isoladamente.
- Verifique que os testes falham antes de implementar.
- Tarefas de validação (T015, T021, T026, T032, T037, T038 e T039) fecham cada fase e conferem o critério de aceite.
- Pare em qualquer checkpoint para validar a história independentemente.
- Evite: tarefas vagas, conflito no mesmo arquivo e dependência entre histórias que quebre a independência.
- Não altere `src/main/resources/llm-maven-flags-inference/`, `target/` nem `graphify-out/`; o comportamento de geração do archetype deve permanecer o mesmo.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Feature | Funcionalidade entregue em uma rodada de trabalho. | Tests e Glossário |
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Convenções do projeto |
| Plan | Plano técnico da feature. | Tests |
| Spec | Especificação da feature; descrição do que deve ser entregue. | Tests |
| Constitution | Conjunto de princípios do projeto. | Tests e Prerequisites |
| User story | Descrição curta de uma necessidade do usuário; aqui cada fase é uma user story. | Tests e Dependências |
| Fase | Etapa fechada da entrega, com resultado próprio. | Mapa de fases |
| Mapa de fases | Tabela que liga cada fase da feature à fase de tarefas e à user story. | Tests e Mapa de fases |
| Setup | Conjunto inicial de tarefas de preparação do projeto. | Mapa de fases |
| Foundational | Conjunto de tarefas básicas que bloqueia as fases de user story. | Mapa de fases |
| Polish | Fase final de acabamento e validações cruzadas. | Mapa de fases |
| MVP | Minimum Viable Product; menor parte que já entrega utilidade completa. | Organization e Phase 3 |
| TDD | Test-Driven Development; desenvolvimento guiado por testes: escrever o teste antes do código. | Tests e fases de teste |
| Build | Processo de compilar, testar e empacotar o artefato. | Convenções do projeto |
| Maven | Ferramenta que compila, testa e empacota projetos escritos em Java. | Convenções do projeto |
| Java | Linguagem de programação. | Convenções do projeto |
| Groovy | Linguagem de programação usada nos scripts do build e do pós-processamento. | Convenções do projeto |
| Pré-processamento | Conjunto de etapas de leitura e preparação antes da geração. | Convenções do projeto |
| Processamento | Etapa em que o Maven gera o módulo. | Convenções do projeto |
| Pós-processamento | Etapa que ajusta pastas e arquivos depois da geração. | Convenções do projeto |
| Mapa | Documento que lista os arquivos do procedimento e fixa a ordem de execução. | Convenções do projeto |
| Markdown | Formato de texto simples com marcações leves. | Convenções do projeto |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Convenções do projeto |
| Selo | Código curto único que comprova que o prompt foi aberto até o fim. | Convenções do projeto |
| Prompt | Arquivo de instrução que o agente lê e executa em uma etapa. | Convenções do projeto |
| Agente de código | Programa que lê o procedimento e executa a geração. | Convenções do projeto |
| Manifesto | Lista de referência com caminho, selo, ordem e política de cada prompt. | Convenções do projeto |
| Política | Regra que define quando um prompt é obrigatório, condicional ou sob demanda. | Convenções do projeto |
| Switch | Chave de liga e desliga. | Convenções do projeto |
| Registro do último ciclo | Arquivo único que guarda os selos e etapas do ciclo mais recente e é sobrescrito no ciclo seguinte. | Convenções do projeto |
| Script | Programa curto que executa uma tarefa. | Convenções do projeto |
| Verificador determinístico | Script que compara o registro com o manifesto e gera sempre a mesma resposta para a mesma entrada. | Convenções do projeto |
| Hash | Resumo digital curto calculado a partir do conteúdo do arquivo. | Convenções do projeto |
| Hexadecimal | Sistema numérico de base 16, com dígitos de 0 a 9 e letras de a a f. | Convenções do projeto |
| SHA-256 | Algoritmo de hash usado para gerar o selo. | Convenções do projeto |
| Percent-encoding | Codificação de caracteres especiais em `%XX` para caber em uma linha. | Convenções do projeto |
| Harness | Ambiente onde o agente de código executa; por exemplo OpenCode ou Spec Kit. | Convenções do projeto |
| Flag | Opção que liga ou desliga uma capacidade. | Convenções do projeto |
| Contrato | Documento que fixa uma interface ou regra; os documentos desta feature ficam em `contracts/`. | Convenções do projeto |
| Fixture | Cenário de teste montado para uma verificação. | Convenções do projeto |
| Modo source-file | Execução direta do arquivo `.java` sem compilar antes. | Convenções do projeto |
| Runner | Executor de testes. | Convenções do projeto |
| Suíte | Conjunto de testes. | Convenções do projeto |
| CI | Continuous Integration; integração contínua, execução automática de build e testes. | Convenções do projeto |
| JDK | Java Development Kit; kit para desenvolver e executar programas Java. | Convenções do projeto |
| JAR | Java ARchive; arquivo empacotado que reúne o artefato e seus recursos. | Convenções do projeto |
| Lint | Análise automática de estilo e erros no código. | Convenções do projeto |
| JUnit | Biblioteca de testes automatizados para Java. | Convenções do projeto |
| Maven Archetype Plugin | Plugin que executa a geração e os testes de integração do archetype. | Convenções do projeto |
| Fixture de integração | Cenário de geração usado nos testes de integração. | Convenções do projeto |
| pom.xml | Arquivo de configuração do Maven. | Convenções do projeto |
| Tarefa paralela [P] | Tarefa que pode rodar ao mesmo tempo que outra, em arquivo diferente e sem dependência. | Formato das tarefas |
| Teste independente | Forma de provar que uma user story funciona sozinha. | Organization |
| Checkpoint | Ponto de parada para validar uma user story. | Formato das tarefas e fases |
| Faseamento | Divisão do trabalho em fases. | Mapa de fases |
| Stamper | Script de build que copia e sela o procedimento. | Convenções do projeto |
| Framework de testes | Estrutura que organiza e executa testes. | Convenções do projeto |
| Surefire | Plugin do Maven que executa os testes JUnit. | Convenções do projeto |
| UTF-8 | Codificação de texto que representa acentos e caracteres especiais. | Convenções do projeto |
| BOM | Marca opcional no início de um arquivo de texto. | Tarefa T012 |
| Modelo de linguagem | Programa que interpreta texto e gera respostas. | Convenções do projeto e Tarefa T033 |

## Phase 9: Convergence

- [X] T040 Emitir no relatório de `PromptAuditVerifier.java` a declaração do limite da prova antes da linha final de resumo e adicionar verificação em `PromptAuditVerifierTest.groovy` per SC-011/FR-020 (partial)
- [X] T041 Forçar saída UTF-8 no verificador `PromptAuditVerifier.java` e adicionar teste com texto acentuado no relatório em `PromptAuditVerifierTest.groovy` per plan: R5 (partial)
- [X] T042 Explicitar em `audit-instruction.md` que arquivo obrigatório ou acionado sem selo grava `status=sem_selo` com `seal=-` e adicionar verificação em `PromptAuditProcedureContractTest.groovy` per FR-014 (partial)
- [X] T043 Validar em `PromptAuditVerifier.java` os campos obrigatórios e a correspondência de `path`/`order` das linhas `prompt` do registro, sem aceitar linha inconsistente como `lido`/`BATE`, e cobrir com teste em `PromptAuditVerifierTest.groovy` per FR-011 (partial)
- [X] T044 Revisar e justificar ou remover a propriedade de teste `eda.promptAudit.testForceSeal` e os overrides de caminho do script de produção `ArchetypePromptAuditStamper.groovy`, isolando a costura de fixture em teste ou documentando-a per tasks T016 (unrequested)
