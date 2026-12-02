# Tasks: Recompor o Procedimento Empacotado em 29 Arquivos com Dono Único por Regra

**Input**: Design documents from `/specs/017-recompose-procedure-files/`

**Prerequisites**: plan.md (documento de plano técnico), spec.md (documento de especificação funcional), research.md, data-model.md, contracts/, quickstart.md

**Termos usados neste arquivo**: Uma feature (funcionalidade em desenvolvimento) é uma entrega com escopo próprio. Uma suíte (conjunto de verificações automáticas) falha o build (processo de compilar, testar e empacotar) quando o contrato (conjunto de regras e formatos acordados) quebra. O runner (programa que executa as suítes) registra 46 suítes em 48 arquivos Groovy (linguagem de script que roda dentro do Maven, a ferramenta que compila, testa e empacota). Uma user story (história de usuário: relato curto de uma necessidade atendida) organiza o trabalho. Uma Phase (fase interna do tasks.md) agrupa tarefas. Um prompt executável (texto que o agente executa em uma etapa) tem cinco campos. Uma referência normativa (documento que define uma regra, sem executar etapa) é consumida pelos prompts. Um documento de enquadramento (texto que explica papel ou ordem) não executa etapa. O dono único (regra que só um arquivo pode definir) evita instruções concorrentes. Um hash SHA-256 (resumo digital do conteúdo) prova que um arquivo não mudou. Um redirect (arquivo-ponte que só aponta para outro) é proibido. Um fixture (cenário de teste com flags) valida a geração. O modo opt-in (ativado só quando alguém pede) verifica o JAR (arquivo compactado que reúne classes e recursos) instalado. Uma command line (linha de comando executada no terminal) é o comando que o agente monta. Markdown (texto simples com marcações leves) e JSON (formato de dados estruturados) são os formatos do procedimento. Um Gate (portão de verificação) bloqueia o avanço; uma flag (opção `-D` do Maven) configura a geração; FQN (nome completo de uma classe, com pacote), enum (lista fechada de valores), import (declaração que permite usar uma classe de outro pacote), POJO (classe simples que só guarda dados), regex (padrão de texto para validar valor) e metachave (chave que descreve outras chaves) aparecem nas regras do contrato; proveniência (origem de cada valor), catálogo (lista de propriedades e arquivos que o archetype conhece), pós-processador (script que ajusta o projeto depois da geração) e archetype (molde de projeto) completam o vocabulário.

**Tests**: A Fase 4 da feature (Phase 6) atualiza as 11 suítes existentes. As demais fases não têm testes novos informados. Nenhuma suíte nova é criada.

**Organization**: As tarefas são agrupadas por user story. Cada fase entrega um incremento que pode ser validado sozinho.

## Mapa de fases

As fases internas fixas são Setup (preparação), Foundational (fundação compartilhada) e Polish (acabamento). A tabela PHASE-MAP (mapa de fases) liga cada fase da feature a uma Phase.

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Separar as referências normativas | US1 | P1 | Phase 3 | — | Não informado |
| Fase 2 | Criar a cadeia executável | US2 | P2 | Phase 4 | Fase 1 | Não informado |
| Fase 3 | Eliminar os antigos proprietários | US3 | P3 | Phase 5 | Fase 1, Fase 2 | Não informado |
| Fase 4 | Atualizar as guardas automatizadas | US4 | P4 | Phase 6 | Fase 3 | Atualizar as 11 suítes existentes |
| Fase 5 | Atualizar a documentação pública | US5 | P5 | Phase 7 | Fase 3 | Não informado |

FASEAMENTO: DETECTADO (5 fases, via plano (tabela))

## Como executar por fase da feature

Caminho canônico: /speckit-gen-implement (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement Implemente somente a Phase 3: User Story 1 - Fase 1 — Separar as referências normativas. Não execute as demais.`

- Fase 2:
  `/speckit.implement Implemente somente a Phase 4: User Story 2 - Fase 2 — Criar a cadeia executável. Requer Fase 1. Não execute as demais.`

- Fase 3:
  `/speckit.implement Implemente somente a Phase 5: User Story 3 - Fase 3 — Eliminar os antigos proprietários. Requer Fase 1, Fase 2. Não execute as demais.`

- Fase 4:
  `/speckit.implement Implemente somente a Phase 6: User Story 4 - Fase 4 — Atualizar as guardas automatizadas. Requer Fase 3. Não execute as demais.`

- Fase 5:
  `/speckit.implement Implemente somente a Phase 7: User Story 5 - Fase 5 — Atualizar a documentação pública. Requer Fase 3. Não execute as demais.`

## Formato das tarefas

- `- [ ]` é a caixa de marcação.
- `T001` é o identificador sequencial.
- `[P]` indica tarefa paralelizável: arquivos diferentes e nenhuma dependência de tarefa incompleta.
- `[USn]` indica a user story; use somente nas fases de user story.
- Cada descrição termina com o caminho exato do arquivo ou diretório afetado.

## Convenções de caminho

- Procedimento: `src/main/resources/llm-maven-flags-inference/`
- Suítes: `src/test/archetype-post-generate/`
- Runner: `src/test/groovy/run-archetype-post-generate-tests.groovy`
- Documentação pública: `README.md` e `_gen/speckit-gen-constitution.md`
- Artefatos de planejamento: `specs/017-recompose-procedure-files/`

---

## Phase 1: Setup (Infraestrutura Compartilhada)

**Purpose**: registrar o estado de partida e confirmar que o ambiente reproduz o baseline antes de qualquer mudança.

- [X] T001 [P] Registrar a linha de base em `src/main/resources/llm-maven-flags-inference/`: 19 arquivos, 13 Markdown e 6 JSON em quatro subpastas com distribuição 2 / 5 / 6 / 6.
- [X] T002 [P] Calcular e registrar os hashes SHA-256 dos 6 JSON em `src/main/resources/llm-maven-flags-inference/04-templates-de-contrato/` com `Get-FileHash -Algorithm SHA256`.
- [X] T003 [P] Executar `mvn -B clean test` a partir de `pom.xml` e registrar que as 46 suítes registradas passam antes da mudança.

**Checkpoint**: baseline registrado; a árvore tem 19 arquivos e as 46 suítes passam.

---

## Phase 2: Foundational (Pré-requisitos Bloqueantes)

**Purpose**: confirmar os contratos que todas as fases de user story usam. Nenhuma tarefa de user story começa antes deste checkpoint.

- [X] T004 [P] Confirmar em `specs/017-recompose-procedure-files/contracts/procedure-inventory.md` os 29 caminhos finais, a ordem global de 19 documentos, os 13 removidos e a matriz de donos; não alterar o arquivo.
- [X] T005 [P] Confirmar em `specs/017-recompose-procedure-files/contracts/prompt-interface.md` os cinco campos de cabeçalho e o formato da Sequência (início → atual → próximo); não alterar o arquivo.
- [X] T006 [P] Confirmar em `specs/017-recompose-procedure-files/data-model.md` as entidades, os campos restritos e as invariantes I1–I16, incluindo a distribuição 2 / 7 / 10 / 6 / 4; não alterar o arquivo.

**Checkpoint**: fundação pronta; as fases de user story podem começar.

---

## Phase 3: User Story 1 - Fase 1 — Separar as referências normativas (Priority: P1)

**Goal**: criar as quatro referências normativas na quinta subpasta e deixar explícito quem consome cada uma, sem alterar o comportamento.

**Independent Test**: ler os quatro arquivos novos, comparar os 20 termos e os 18 códigos e 18 mensagens com o texto atual, procurar duplicação do inventário e dos Gates e conferir que os 6 JSON não mudaram.

**MVP** (Minimum Viable Product, ou Produto Mínimo Viável: menor entrega que já gera valor): esta é a menor entrega de valor da feature, depois de Setup e Foundational.

### Implementação da User Story 1

- [X] T007 [P] [US1] Criar `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/01-definir-o-vocabulario-controlado-das-mensagens-de-parada.md` com os 20 termos e as traduções de `00-entry-point.md:130-155`; registrar `ReferenciaNormativa.id = A1`, `ReferenciaNormativa.assunto = vocabulario` e a lista de consumidores em `ReferenciaNormativa.consumidores` (data-model.md).
- [X] T008 [P] [US1] Criar `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md` com os 18 códigos e as 18 mensagens de `00-entry-point.md:157-612`; preservar campos, exemplos e opções; fazer cada mensagem referenciar A1; usar `ReferenciaNormativa.assunto = paradas`.
- [X] T009 [P] [US1] Criar `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md` com a regra de integridade de `00-entry-point.md:703-732` e `01-mapa-dos-arquivos-e-ordem-de-leitura.md:64-68`; referenciar o inventário do novo mapa em `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md` sem repetir os 29 caminhos; manter catálogo, pós-processador e `archetype-resources/` obrigatórios; usar `ReferenciaNormativa.assunto = integridade`.
- [X] T010 [P] [US1] Criar `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md` com as políticas transversais de `00-entry-point.md:639-650,662-669`, `01-papel-e-restricoes-do-agente.md:28-44`, `02-localizar-e-ler-o-archetype.md:136-142` e `05-materializar-e-emitir-o-contrato.md:94-98`; incluir a regra "mesma entrada → mesmas flags"; não repetir as regras específicas dos Gates; usar `ReferenciaNormativa.assunto = politicas`.
- [X] T011 [US1] Revisar as quatro referências: A2 cita A1 em todas as mensagens; A3 aponta para o inventário do mapa; A4 não repete os Gates; atualizar os caminhos citados em `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/`. Depende de T007–T010.
- [X] T012 [US1] Validar a Fase 1: 4 arquivos, 20 termos, 18 códigos, 18 mensagens, 0 duplicação do inventário e dos Gates, 6 JSON com hash igual a T002 em `src/main/resources/llm-maven-flags-inference/`. Depende de T011.

**Checkpoint**: as quatro referências existem, têm consumidores explícitos e os 6 JSON estão intactos.

---

## Phase 4: User Story 2 - Fase 2 — Criar a cadeia executável (Priority: P2)

**Goal**: criar os 17 prompts executáveis e os 2 documentos de enquadramento, com um único dono por regra e com a ordem global definida pelo mapa.

**Independent Test**: listar os 19 novos Markdown (7 em `01` e `02`, 10 em `03`, 2 de enquadramento), ler os cinco campos de cabeçalho dos 17 prompts, seguir a ordem do mapa e conferir que command line, classificação, tipos, enums, imports, ordem de objetos, serialização, precedência, validação e proveniência têm um único dono.

### Implementação da User Story 2

- [X] T013 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md` a partir de `00-entry-point.md:1-128,614-637`; manter Gates, contrato de parada e template canônico; não incluir dicionário, mensagens ou manifesto; incluir os cinco campos de `contracts/prompt-interface.md`.
- [X] T014 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md` a partir de `02-localizar-e-ler-o-archetype.md:1-108,123-134`; incluir os cinco campos; consumir A3 e A4 quando aplicável.
- [X] T015 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/03-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md` a partir de `03-regras-obrigatorias-de-geracao.md:3-42,81-104` e `04-fluxo-de-execucao-e-verificacao.md:31-40`; consumir o destino validado pelo Gate D; tratar normalização e confirmações; incluir os cinco campos.
- [X] T016 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/04-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md` a partir de `03-regras-obrigatorias-de-geracao.md:106-141`, `04-fluxo-de-execucao-e-verificacao.md:46-64` e das listas de conferência deduplicadas; ser o único dono do template completo `mvn ...:generate`; incluir os cinco campos.
- [X] T017 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/05-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md` a partir de `04-fluxo-de-execucao-e-verificacao.md:46-47,66-68` e `03-regras-obrigatorias-de-geracao.md:104`; consumir `comando_maven` sem reproduzir o template; incluir os cinco campos.
- [X] T018 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/06-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md` a partir de `04-fluxo-de-execucao-e-verificacao.md:70-136` e `01-papel-e-restricoes-do-agente.md:46-50`; incluir os cinco campos.
- [X] T019 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/07-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md` a partir de `05-entregaveis-e-relatorios.md:3-56` e `00-entry-point.md:652-660`; incluir os cinco campos.
- [X] T020 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md` a partir de `02-localizar-e-ler-o-archetype.md:111-121`, `01-derivar-a-entidade-do-contrato.md:100-113` e `04-aplicar-precedencia-e-validacao.md:68-74`; ser o único dono da classificação; incluir os cinco campos.
- [X] T021 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md` a partir de `01-derivar-a-entidade-do-contrato.md:5-56` e `03-regras-obrigatorias-de-geracao.md:48-61`; incluir os cinco campos.
- [X] T022 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md` a partir de `01-derivar-a-entidade-do-contrato.md:58-99,115-138,145-184` e `03-regras-obrigatorias-de-geracao.md:71-74`; ser o único dono da regra normativa do id; incluir os cinco campos.
- [X] T023 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md` a partir de `02-resolver-tipos-e-enums.md:5-123,137-153`, `01-derivar-a-entidade-do-contrato.md:139-143` e `03-derivar-flags-de-tipos-aninhados.md:87-91`; ser o dono dos nomes por tipo, enums, imports e FQNs; incluir os cinco campos.
- [X] T024 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md` a partir de `03-derivar-flags-de-tipos-aninhados.md:5-53,121-128`; ser o dono do modelo de objetos aninhados e da ordem dos objetos; não incluir regras de imports ou enums; incluir os cinco campos.
- [X] T025 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md` a partir de `03-derivar-flags-de-tipos-aninhados.md:55-83,92-111` e `02-resolver-tipos-e-enums.md:125-136`; ser o único dono dos três formatos serializados e da ordem de serialização; incluir os cinco campos.
- [X] T026 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md` a partir de `04-aplicar-precedencia-e-validacao.md:5-29,76-93`; ser o dono da precedência, da allowlist de inferência e dos conflitos; incluir os cinco campos.
- [X] T027 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md` a partir de `04-aplicar-precedencia-e-validacao.md:31-66`; ser o dono da regex, da tabela crítica sob `### 1.1 Flags críticas` e das regras de coerência; incluir os cinco campos.
- [X] T028 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md` a partir de `05-materializar-e-emitir-o-contrato.md:5-99`, `03-regras-obrigatorias-de-geracao.md:63-69,76-79` e `04-fluxo-de-execucao-e-verificacao.md:42-44`; preservar materialização, caminho e cópia no mesmo pipeline; incluir os cinco campos.
- [X] T029 [P] [US2] Criar `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md` a partir de `06-relatar-proveniencia.md:5-103` e `04-fluxo-de-execucao-e-verificacao.md:5-12`; ser o dono da proveniência e das fontes descartadas; incluir os cinco campos.
- [X] T030 [US2] Criar `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md` com o inventário de 29 arquivos agrupado por pasta (2 / 7 / 10 / 6 / 4) e a ordem global `01/00 → 01/01 → 02/01 → 02/02 → 03/01 → 03/02 → 02/03 → 03/03 → 03/04 → 03/05 → 03/06 → 03/07 → 03/08 → 03/09 → 02/04 → 03/10 → 02/05 → 02/06 → 02/07`, com os caminhos completos; ser a única fonte da ordem. Depende de T013–T029.
- [X] T031 [US2] Criar `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/01-definir-o-papel-do-agente-e-as-restricoes-de-interpretacao-e-execucao.md` preservando `01-papel-e-restricoes-do-agente.md:3-26`; remeter as políticas globais a A4. Depende de T013–T029.
- [X] T032 [US2] Validar os 19 Markdown novos: 7 em `01` e `02`, 10 em `03`, 2 de enquadramento; 17 cabeçalhos completos; mapa com 29 entradas e uma única ordem em `src/main/resources/llm-maven-flags-inference/`. Depende de T030–T031.
- [X] T033 [US2] Validar a propriedade única em `src/main/resources/llm-maven-flags-inference/`: template completo só em `02/04`; `02/05` consome `comando_maven`; classificação só em `03/01`; id só em `03/03`; tipos, enums, imports e FQNs só em `03/04`; ordem dos objetos em `03/05`; três formatos e ordem de serialização só em `03/06`; precedência, allowlist e conflitos em `03/07`; regex, tabela `### 1.1` e coerência em `03/08`; materialização, caminho e cópia em `03/09`; proveniência em `03/10`. Depende de T013–T029.
- [X] T034 [US2] Confirmar a coexistência em `src/main/resources/llm-maven-flags-inference/`: 19 novos + 4 da Fase 1 + 6 JSON + 13 antigos = 42 arquivos; 0 remoções nesta fase; hashes dos 6 JSON iguais a T002. Depende de T030–T031.

**Checkpoint**: a cadeia executável existe, o mapa é a única fonte da ordem e nenhuma regra tem dois donos.

---

## Phase 5: User Story 3 - Fase 3 — Eliminar os antigos proprietários (Priority: P3)

**Goal**: remover exatamente os 13 Markdown antigos e deixar a árvore com 23 Markdown e 6 JSON em cinco subpastas.

**Independent Test**: listar a árvore, conferir os 13 caminhos removidos, os 6 JSON preservados, 29 arquivos no total e nenhum redirect ou cópia de compatibilidade.

### Implementação da User Story 3

- [X] T035 [P] [US3] Remover `src/main/resources/llm-maven-flags-inference/01-inicializacao/00-entry-point.md` e `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md` com `Remove-Item -LiteralPath`; não criar redirect.
- [X] T036 [P] [US3] Remover os cinco arquivos de `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/`: `01-papel-e-restricoes-do-agente.md`, `02-localizar-e-ler-o-archetype.md`, `03-regras-obrigatorias-de-geracao.md`, `04-fluxo-de-execucao-e-verificacao.md` e `05-entregaveis-e-relatorios.md`; não criar redirect.
- [X] T037 [P] [US3] Remover os seis arquivos de `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/`: `01-derivar-a-entidade-do-contrato.md`, `02-resolver-tipos-e-enums.md`, `03-derivar-flags-de-tipos-aninhados.md`, `04-aplicar-precedencia-e-validacao.md`, `05-materializar-e-emitir-o-contrato.md` e `06-relatar-proveniencia.md`; não criar redirect.
- [X] T038 [US3] Validar a árvore final: 29 arquivos, 23 Markdown, 6 JSON, cinco subpastas com 2 / 7 / 10 / 6 / 4; 0 ocorrências dos 13 nomes; 6 JSON com hash igual a T002; 0 redirects, stubs ou cópias; diff da fase restrito a `src/main/resources/llm-maven-flags-inference/`. Depende de T035–T037.

**Checkpoint**: a árvore tem 29 arquivos e somente a nova cadeia.

---

## Phase 6: User Story 4 - Fase 4 — Atualizar as guardas automatizadas (Priority: P4)

**Goal**: atualizar as 6 suítes estruturais e as 5 suítes semânticas para validar somente o novo inventário e a propriedade única das regras.

**Independent Test**: executar os quatro comandos de verificação, conferir a distribuição 2 / 7 / 10 / 6 / 4, os 29 caminhos, os 17 cabeçalhos e a ausência de proprietários duplicados.

### Atualização das 11 suítes existentes

- [X] T039 [P] [US4] Atualizar `src/test/archetype-post-generate/BuildArtifactsTest.groovy` para o novo índice: 29 caminhos, cinco categorias, 23 Markdown, 6 JSON e distribuição 2 / 7 / 10 / 6 / 4.
- [X] T040 [P] [US4] Atualizar `src/test/archetype-post-generate/PathRenameContractTest.groovy` para o novo entry point, 29 caminhos, cinco subseções e JAR opt-in com 29 arquivos.
- [X] T041 [P] [US4] Atualizar `src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy` para o contrato atual: duas entradas em `01` e sete arquivos em `02`.
- [X] T042 [P] [US4] Atualizar `src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy` para os dez arquivos de `03`, os 29 caminhos e os papéis atualizados.
- [X] T043 [P] [US4] Atualizar `src/test/archetype-post-generate/FileRenameContractTest.groovy` para os nomes atuais, as contagens, a guarda anti-drift dos 13 nomes antigos e o catálogo preservado.
- [X] T044 [P] [US4] Atualizar `src/test/archetype-post-generate/ContractTemplateRenameContractTest.groovy` para os 6 JSON nas linhas 20–25 do índice e as demais contagens.
- [X] T045 [P] [US4] Atualizar `src/test/archetype-post-generate/HardStopContractTest.groovy` para ler mensagens em A2, dicionário em A1 e Gates no novo entry point; preservar as validações das 18 mensagens e das 20 traduções.
- [X] T046 [P] [US4] Atualizar `src/test/archetype-post-generate/DestinationContractTest.groovy` para a entrada `01/00`, os nativos `02/03`, o comando `02/04`, a execução `02/05` com a distinção do diretório de execução, o relatório `02/07`, a classificação `03/01` e a proveniência `03/10`.
- [X] T047 [P] [US4] Atualizar `src/test/archetype-post-generate/CatalogSyncContractTest.groovy` para a validação em `03/08`, a tabela sob `### 1.1` e a identidade nativa em `02/03`.
- [X] T048 [P] [US4] Atualizar `src/test/archetype-post-generate/ProcedureContractTest.groovy` para o modelo aninhado em `03/05`, as metachaves em `03/01`, os cinco campos nos 17 prompts, a command line completa só em `02/04`, a classificação só em `03/01` e os três formatos só em `03/06`.
- [X] T049 [P] [US4] Atualizar `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` para o novo entry point, o plugin em `02/04`, o `requiresProject` em `02/05` e as contagens públicas coerentes.
- [X] T050 [US4] Confirmar que `src/test/groovy/run-archetype-post-generate-tests.groovy` mantém as 46 suítes registradas e que os 11 nomes não mudaram; nenhuma suíte nova ou removida. Depende de T039–T049.
- [X] T051 [US4] Provar a falha deliberada em `src/test/archetype-post-generate/`: executar as guardas atualizadas contra uma cópia temporária da árvore antiga, fora do repositório, e confirmar falha por contagem, distribuição, nome antigo e dono duplicado; a árvore real não pode ser alterada. Depende de T039–T049.
- [X] T052 [US4] Executar `mvn -B clean test` a partir de `pom.xml` e confirmar as 46 suítes verdes. Depende de T050–T051.
- [X] T053 [US4] Executar `mvn -B clean install "-Darchetype.test.skip=true"` a partir de `pom.xml` e confirmar a instalação do JAR. Depende de T052.
- [X] T054 [US4] Executar `mvn -B clean integration-test` a partir de `pom.xml` e confirmar as fixtures. Depende de T053.
- [X] T055 [US4] Executar `mvn -B test "-Deda.verify.installed.jar=true"` a partir de `pom.xml` e confirmar 29 arquivos no JAR instalado. Depende de T053.

**Checkpoint**: as 11 suítes protegem a nova árvore; os quatro comandos passam e as guardas falham na árvore antiga.

---

## Phase 7: User Story 5 - Fase 5 — Atualizar a documentação pública (Priority: P5)

**Goal**: publicar 29 arquivos, 23 Markdown, 6 JSON e cinco subpastas no README e na constitution, com a nova ordem de 19 documentos e as quatro referências normativas.

**Independent Test**: ler o README e `_gen/speckit-gen-constitution.md`, conferir as contagens 29 / 23 / 5, a distribuição 2 / 7 / 10 / 6 / 4, a nova ordem, os caminhos atualizados e a ausência de referências operacionais aos 13 nomes antigos.

**Nota**: os números de linha são âncoras do estado atual. Use os títulos, os textos e os caminhos como referência principal; se um número deslocar, localize pelo conteúdo.

### Implementação da User Story 5

- [X] T056 [US5] Atualizar `README.md:501-516` para as contagens 2 / 7 / 10 / 6 / 4 e substituir o diagrama de dez passos pela ordem de 19 documentos.
- [X] T057 [US5] Atualizar `README.md:706` para cinco pastas e 19 documentos ordenados.
- [X] T058 [US5] Atualizar os caminhos de entrada em `README.md:729,761,773,813-814,869,948,1098,2066,2120,2192,2257` para os novos donos; 0 referências operacionais aos 13 nomes antigos.
- [X] T059 [US5] Substituir `README.md:833-838` pela tabela das dez regras de formação do contrato e seus papéis.
- [X] T060 [US5] Atualizar `README.md:905,1094` para os novos proprietários de execução e de parâmetros.
- [X] T061 [US5] Atualizar `README.md:1219` para 29 arquivos em cinco categorias.
- [X] T062 [US5] Atualizar `README.md:1942` para atributos, sistema de tipos e modelo aninhado.
- [X] T063 [US5] Acrescentar após `README.md:922-925` a subseção `### 05-referencias-normativas-do-procedimento`, descrevendo as quatro referências em menos de 800 caracteres, sem repetir os 29 caminhos.
- [X] T064 [P] [US5] Atualizar `_gen/speckit-gen-constitution.md:211` para 29 arquivos e cinco subpastas.
- [X] T065 [US5] Validar a documentação em `README.md` e `_gen/speckit-gen-constitution.md`: contagens 29 / 23 / 6 / 5, distribuição 2 / 7 / 10 / 6 / 4, diagrama com 19 documentos, 11 caminhos, dez regras, subseção `05` com menos de 800 caracteres, constitution com 29 arquivos e 0 referências operacionais aos 13 nomes. Depende de T056–T064.

**Checkpoint**: README e constitution publicam o novo contrato; nenhum leitor encontra caminho antigo.

---

## Phase 8: Polish (Acabamento e Preocupações Transversais)

**Purpose**: reexecutar a verificação completa, auditar o fora de escopo e validar o roteiro de aceite.

- [X] T066 Reexecutar os quatro comandos de aceite na ordem a partir de `pom.xml`: `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`.
- [X] T067 Auditar a árvore final em `src/main/resources/llm-maven-flags-inference/`: 29 arquivos, 23 Markdown, 6 JSON, 2 / 7 / 10 / 6 / 4; 0 nomes antigos; 6 JSON com hash de T002; 17 cabeçalhos; template só em `02/04`; classificação só em `03/01`; três formatos só em `03/06`.
- [X] T068 Executar o roteiro de `specs/017-recompose-procedure-files/quickstart.md` e registrar os resultados de cada fase.
- [X] T069 Auditar o fora de escopo: nenhum dos nove itens corrigido; nenhum `STATE` genérico; `target/`, `graphify-out/` e specs históricas intocados; catálogo, templates e pós-processador inalterados em `pom.xml` e `src/main/resources/`.

**Checkpoint**: a feature está concluída e o escopo permaneceu cirúrgico.

---

## Dependências & Ordem de Execução

### Dependências entre fases

- **Setup (Phase 1)**: sem dependência; começa imediatamente.
- **Foundational (Phase 2)**: depende do Setup; bloqueia todas as user stories.
- **US1 (Phase 3)**: depende de Foundational.
- **US2 (Phase 4)**: depende de Foundational e de US1.
- **US3 (Phase 5)**: depende de Foundational, US1 e US2.
- **US4 (Phase 6)**: depende de Foundational e US3.
- **US5 (Phase 7)**: depende de Foundational e US3.
- **Polish (Phase 8)**: depende de todas as fases de feature.

Grafo: `Setup → Foundational → US1 → US2 → US3 → {US4, US5} → Polish`.

### Dependências entre user stories

- **US1 (P1)**: pode começar depois de Foundational; não depende de outra história.
- **US2 (P2)**: depende de US1; dentro dela, os 17 prompts vêm antes do mapa e do papel.
- **US3 (P3)**: depende de US1 e US2; a remoção só começa com a cadeia nova completa.
- **US4 (P4)**: depende de US3; as 11 suítes só apontam para a árvore final.
- **US5 (P5)**: depende de US3; pode rodar em paralelo com US4.
- **Polish**: depende de US4 e US5.

### Ordem dentro de cada user story

- **US1**: T007–T010 em paralelo; T011 depois; T012 depois de T011.
- **US2**: T013–T029 em paralelo; T030 e T031 depois; T032–T034 depois.
- **US3**: T035–T037 em paralelo; T038 depois.
- **US4**: T039–T049 em paralelo; T050–T055 em sequência.
- **US5**: T056–T063 em sequência porque editam o mesmo `README.md`; T064 em paralelo; T065 depois.
- **Polish**: T066 primeiro; T067–T069 depois.

### Oportunidades de paralelismo

- Setup: T001–T003 podem rodar juntos.
- Foundational: T004–T006 podem rodar juntos.
- US1: T007–T010 criam arquivos diferentes e podem rodar juntos.
- US2: T013–T029 criam 17 arquivos diferentes e podem rodar juntos.
- US3: T035–T037 removem pastas diferentes e podem rodar juntos.
- US4: T039–T049 editam 11 arquivos diferentes e podem rodar juntos.
- US5: T064 edita a constitution e pode rodar junto com a sequência do README.

## Exemplos de paralelismo

### User Story 1

```text
T007 cria A1 (vocabulário)
T008 cria A2 (paradas)
T009 cria A3 (integridade)
T010 cria A4 (políticas)
Depois: T011 revisa as referências cruzadas; T012 valida.
```

### User Story 2

```text
T013–T029 criam os 17 prompts em paralelo.
Depois: T030 cria o mapa e T031 cria o papel.
Depois: T032–T034 validam cabeçalhos, propriedade única e coexistência.
```

### User Story 3

```text
T035 remove os 2 antigos de 01.
T036 remove os 5 antigos de 02.
T037 remove os 6 antigos de 03.
Depois: T038 valida a árvore de 29 arquivos.
```

### User Story 4

```text
T039–T049 atualizam as 11 suítes em paralelo.
Depois: T050 confirma o runner; T051 prova a falha na árvore antiga.
Depois: T052–T055 rodam os quatro comandos em sequência.
```

### User Story 5

```text
T056–T063 atualizam o README em sequência.
T064 atualiza a constitution em paralelo.
Depois: T065 valida contagens, ordem, subseção e nomes antigos.
```

## Estratégia de implementação

### MVP primeiro (somente User Story 1)

1. Concluir Phase 1: Setup.
2. Concluir Phase 2: Foundational.
3. Concluir Phase 3: User Story 1.
4. Parar e validar: os 4 arquivos existem, os 20 termos, os 18 códigos e as 18 mensagens estão preservados e os 6 JSON não mudaram.
5. Só então avançar para US2.

### Entrega incremental

1. Setup + Foundational: baseline e contratos confirmados.
2. US1: referências normativas (MVP).
3. US2: cadeia executável.
4. US3: remoção dos antigos.
5. US4 e US5 em paralelo: guardas e documentação.
6. Polish: verificação final.

### Estratégia com equipe paralela

1. Todos concluem Setup + Foundational juntos.
2. Uma pessoa conduz US1; depois US2; depois US3.
3. Depois de US3, uma pessoa conduz US4 e outra conduz US5.
4. As duas frentes se encontram no Polish.

## Notas

- `[P]` marca tarefas com arquivos diferentes e sem dependência de tarefa incompleta.
- `[USn]` liga a tarefa à user story; Setup, Foundational e Polish não usam esse rótulo.
- Cada user story termina em um checkpoint que pode ser validado sozinho.
- Em US4, a prova de falha na árvore antiga deve ser feita antes de considerar a fase concluída.
- Os números de linha de `README.md`, `_gen/speckit-gen-constitution.md` e dos arquivos antigos são âncoras; use o conteúdo e os títulos para localizar o trecho.
- Não execute comandos git; o snapshot é responsabilidade do fluxo de hooks do projeto.
- Evite tarefas vagas, conflito no mesmo arquivo e dependência entre histórias que quebre a independência.
- Pare em cada checkpoint para validar a história antes de seguir.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Tarefa | Unidade de trabalho com identificador e caminho. | Todo o arquivo |
| User Story | História de usuário: relato curto de uma necessidade atendida. | Organização e fases 3–7 |
| Phase | Fase interna do tasks.md. | Mapa de fases e fases 1–8 |
| Setup | Fase de preparação do ambiente e da estrutura. | Phase 1 |
| Foundational | Fase de fundação compartilhada por todas as histórias. | Phase 2 |
| Polish | Fase de acabamento e conferência final. | Phase 8 |
| MVP | Minimum Viable Product, ou Produto Mínimo Viável: menor entrega que já gera valor. | Phase 3 |
| Suíte | Conjunto de verificações automáticas que falha o build. | Tests e Phase 6 |
| Runner | Programa que executa as suítes. | T003, T050 |
| Build | Processo de compilar, testar e empacotar. | Termos usados e Phase 1 |
| Maven | Ferramenta que compila, testa e empacota o projeto. | Termos usados e comandos |
| Groovy | Linguagem de script que roda dentro do Maven. | Termos usados e Phase 6 |
| JAR | Arquivo compactado que reúne classes e recursos. | Termos usados e US4 |
| Markdown | Formato de texto simples com marcações leves. | Termos usados e fases 1–5 |
| JSON | Formato de texto simples para dados estruturados. | Termos usados e fases 1–5 |
| Hash SHA-256 | Resumo digital do conteúdo de um arquivo. | T002, T012, T038 |
| Prompt executável | Texto que o agente executa em uma etapa da cadeia. | Termos usados e US2 |
| Referência normativa | Documento que define uma regra, sem executar etapa. | Termos usados e US1 |
| Documento de enquadramento | Texto que explica papel ou ordem, sem executar etapa. | Termos usados e US2 |
| Dono único | Regra que apenas um arquivo pode definir. | Termos usados e todo o arquivo |
| Gate | Portão de verificação que bloqueia o avanço. | Termos usados e T013 |
| Contrato | Conjunto de regras e formatos acordados. | Termos usados e US2 |
| Catálogo | Lista de propriedades e arquivos que o archetype conhece. | Termos usados e T009 |
| Pós-processador | Script que ajusta o projeto depois da geração. | Termos usados e T009 |
| Archetype | Molde de projeto que gera outros projetos. | Termos usados e T009 |
| Redirect | Arquivo-ponte que só aponta para outro arquivo. | Termos usados e T035–T037 |
| Fixture | Cenário de teste com uma combinação de flags. | Termos usados e T054 |
| Opt-in | Modo ativado só quando alguém pede explicitamente. | Termos usados e US4 |
| FQN | Nome completo de uma classe, com pacote. | Termos usados e T023 |
| Enum | Lista fechada de valores possíveis. | Termos usados e T023 |
| Import | Declaração que permite usar uma classe de outro pacote. | Termos usados e T023 |
| POJO | Classe simples que só guarda dados. | Termos usados e T024 |
| Regex | Padrão de texto usado para validar um valor. | Termos usados e T027 |
| Metachave | Chave que descreve outras chaves. | Termos usados e T048 |
| Proveniência | Origem de cada valor: contrato, derivado, inferência ou padrão. | Termos usados e T046 |
| Flag | Opção `-D` passada ao Maven. | Termos usados e US2 |
| Command line | Linha de comando executada no terminal. | US2 e US4 |
