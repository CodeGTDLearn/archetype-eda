# Implementation Plan: Segunda Opção de Prompt com Opções do Archetype Perguntadas pelo Agente

**Branch**: `039-opcao-de-questions-via-agente-nas` | **Date**: 2026-12-22 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/039-opcao-de-questions-via-agente-nas/spec.md`

## Summary

A feature altera apenas a documentação do README.md (arquivo de documentação do projeto) e os testes de contrato que a verificam. No tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” do README.md, o item 1 passa a ser “Tipos de prompt”, com os subtipos 1.1 (prompt — texto de instrução entregue ao agente de código, programa que lê o procedimento e executa a geração — com as opções do archetype — molde que gera um projeto de aplicação a partir de um comando — transcritas) e 1.2 (prompt com as opções do archetype perguntadas pelo agente com interação ao usuário). O preâmbulo 0. PROCEDIMENTO continua 0 e os itens atuais 1–8 viram 2–9, mantendo o tipo 1 com as 19 linhas das 18 flags do bloco “7. OPÇÕES DO ARCHETYPE” (opções do archetype: escolhas que podem tirar o archetype do padrão).

O tipo 2 é um prompt curto e enxuto, sem transcrever o bloco de opções. O agente pergunta cada opção ao usuário (ferramenta de questões com prioridade; fallback em texto no chat), aplica as regras de resposta livre, validação por campo, repetição de resposta inválida, valor padrão, conferência final e pendência. Depois das respostas, monta o segundo fragmento velado (trecho montado sem exibição automática, com as opções do archetype preenchidas pelas respostas) no mesmo formato do item 7 do tipo 1, insere-o entre o CONTRATO JSON (item 6) e a PASTA DE DESTINO (item 8) e fornece a soma ao pré-processamento (conjunto de etapas de leitura e preparação antes da geração) atual. Nenhum comportamento do pré-processamento, do processamento ou do pós-processamento muda; nenhuma flag nova é criada; o procedimento empacotado no JAR (Java ARchive — arquivo empacotado que reúne o artefato e seus recursos) não é alterado.

A verificação usa o runner (executor de testes) existente de suítes Groovy, com a atualização dos contratos de README afetados pela renumeração e uma nova suíte de contrato dos dois tipos de prompt e das regras de interação. A mudança fica restrita ao README.md, aos testes de contrato e aos documentos desta feature.

## Technical Context

**Language/Version**: Java 17 (linguagem de programação) no build (processo de compilar, testar e empacotar o artefato — arquivo final gerado pelo build); JDK 21 (Java Development Kit — kit para desenvolver e executar programas Java) no CI (Continuous Integration — integração contínua, execução automática de build e testes); Groovy 4.0.28 (linguagem de programação usada nos scripts do build e do pós-processamento — etapa que ajusta pastas e arquivos depois da geração) nos scripts; JUnit 4.13.2 (biblioteca de testes automatizados para Java) nos testes; Maven 3.9.16 (ferramenta que compila, testa e empacota projetos escritos em Java) registrado na constitution (conjunto de princípios do projeto). O pom.xml (arquivo de configuração do build Maven) não fixa versão de compilação (fontes: `.specify/memory/constitution.md`, `pom.xml`, `.github/workflows/ci.yml`, `specs/037-auditoria-das-03-fases-de-processamento/plan.md`).

**Primary Dependencies**: archetype-packaging 3.4.1 e maven-archetype-plugin 3.4.1 (plugins — extensões que adicionam uma função ao Maven — que empacotam o archetype e executam a geração e os testes de integração); maven-surefire-plugin 3.2.5; xml-maven-plugin 1.2.1; groovy-maven-plugin 2.1.1 com Groovy 4.0.28 e groovy-xml 4.0.28; groovy-json 4.0.28 (escopo de teste); velocity-engine-core 2.4.1 (escopo de teste; Velocity — mecanismo de modelos que preenche os templates, ou modelos de texto com espaços a preencher, do archetype); JUnit 4.13.2; Spring Boot 4.0.0 (framework — estrutura reutilizável que serve de base para uma aplicação — que simplifica a criação de aplicações Java) nos módulos gerados (fontes: `pom.xml`, `.specify/memory/constitution.md`). Nenhuma dependência nova é necessária para esta feature (fonte: `spec.md`).

**Storage**: sistema de arquivos; o README.md guarda a documentação e o prompt de manejo do agente; o procedimento empacotado (conjunto de instruções lido pelo agente de código para executar a geração) viaja dentro do JAR, em `src/main/resources/llm-maven-flags-inference/` com 54 arquivos (48 Markdown — formato de texto simples com marcações leves — e 6 JSON — JavaScript Object Notation, formato de texto para dados estruturados); não há banco de dados (fontes: `specs/037-auditoria-das-03-fases-de-processamento/plan.md`, `README.md`, `pom.xml`).

**Testing**: 48 suítes (conjuntos de testes) Groovy mais 2 helpers (arquivos auxiliares de teste) em `src/test/archetype-post-generate/`, executadas pelo runner `src/test/groovy/run-archetype-post-generate-tests.groovy` na fase `test`; 24 fixtures de integração (cenários de geração usados nos testes de integração) em `src/test/resources/projects/`; testes de contrato (verificações automatizadas que fixam caminho, contagem ou comportamento) em `src/test`; CI em três passos: `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"` (fontes: `specs/037-auditoria-das-03-fases-de-processamento/plan.md`, `.github/workflows/ci.yml`).

**Target Platform**: Windows, Linux e macOS; CI em `windows-latest` com JDK 21 Zulu; o fluxo deve funcionar em qualquer harness (ambiente onde o agente de código executa; por exemplo OpenCode ou Spec Kit) (fontes: `specs/037-auditoria-das-03-fases-de-processamento/plan.md`, `.github/workflows/ci.yml`).

**Project Type**: Maven Archetype (`packaging=maven-archetype`) que gera módulos de API (Application Programming Interface — interface de programação que permite a outros sistemas usar o módulo) Spring Boot; README.md como documentação; procedimento empacotado com 54 arquivos em 13 subpastas (fontes: `pom.xml`, `README.md`, `specs/037-auditoria-das-03-fases-de-processamento/plan.md`).

**Performance Goals**: sem meta quantitativa (resolvido em `specs/037-auditoria-das-03-fases-de-processamento/research.md` R1); esta feature altera documentação e texto de prompt, sem requisito de latência; o critério é determinismo (propriedade de gerar sempre o mesmo resultado para a mesma entrada) e equivalência textual (fontes: `specs/037-auditoria-das-03-fases-de-processamento/research.md`, `spec.md`).

**Constraints**: o comportamento do pré-processamento, do processamento (etapa em que o Maven gera o projeto) e do pós-processamento não pode mudar; não criar flag (opção que liga ou desliga uma capacidade do projeto gerado) nova no catálogo (lista das flags com seus valores padrão, com 29 flags); a mudança deve ser mínima no código e na estrutura; o tipo 1 deve permanecer intacto; o procedimento empacotado no JAR não pode ser alterado; a constitution exige capacidade opcional controlada por flag, convenção fixa de nomes para artefatos de extensão, código gerado organizado por funcionalidade, binding duplo de configuração (duas formas de ligar a configuração externa: imutável e mutável), credenciais nunca no repositório e validação de reinstalação limpa antes de culpar o código (fontes: `spec.md`, `.specify/memory/constitution.md`).

**Scale/Scope**: 1 tópico do README.md; 2 tipos de prompt; itens 0 a 9 após a renumeração; 1 bloco de opções do archetype (lista das opções do archetype com marcação de desvio e valor padrão) com subitens de testabilidade, externalização de propriedades, build, Git (sistema que guarda o histórico de versões do projeto) e metadados; 29 flags no catálogo; 54 arquivos no procedimento empacotado (inalterados); 5 fases em `spec.md`; nenhuma interface web, banco de dados ou serviço externo (fontes: `spec.md`, `README.md`).

**Paradigma**: HÍBRIDO — forma de organizar o código que mistura scripts Groovy procedurais (estilo em que o programa é uma sequência de passos) e templates Java orientados a objetos (estilo em que o programa se organiza em classes e objetos) (fonte: `specs/037-auditoria-das-03-fases-de-processamento/plan.md`).

**Fontes**: `.specify/memory/constitution.md`; `specs/037-auditoria-das-03-fases-de-processamento/plan.md`; `specs/037-auditoria-das-03-fases-de-processamento/research.md`; `.github/workflows/ci.yml`; `pom.xml`; `README.md`; `specs/039-opcao-de-questions-via-agente-nas/spec.md`; `src/test/archetype-post-generate/`; `src/test/groovy/run-archetype-post-generate-tests.groovy`.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio / Regra | Aplicação | Status |
|---|---|---|
| I — Modularidade por Chave de Ativação | Nenhuma capacidade nova entra no archetype; as opções continuam controladas pelas 18 flags do catálogo de 29 flags. A escolha entre tipo 1 e tipo 2 é apenas documental no prompt; nenhuma flag nova é criada. | PASS |
| II — Convenção Fixa de Nomenclatura para Artefatos de Extensão | Nenhum artefato de extensão do archetype é criado ou renomeado; o procedimento empacotado e os fragmentos de pós-processamento ficam intactos; a nova suíte segue o padrão `*ContractTest.groovy` das suítes existentes. | PASS |
| III — Pacote por Funcionalidade no Código Gerado | Nenhum template Java/config de `archetype-resources/` é alterado. | N/A |
| IV — Binding Duplo de Configuração Externalizada | Nenhuma classe de binding ou configuração do projeto gerado é alterada. | N/A |
| V — Credenciais Nunca Entram no Repositório | Nenhum segredo é criado ou lido; a documentação e as regras de prompt não incluem credenciais. | PASS |
| VI — Validar Antes de Culpar o Código | A validação reexecuta as suítes de contrato e o fluxo de build limpo; a reinstalação limpa permanece coberta pelos comandos de CI. | PASS |
| Technology Stack & Constraints | Java 17/JDK 21, Maven 3.9.16, Spring Boot 4.0.0, Groovy 4.0.28 e JUnit 4.13.2 permanecem; nenhuma dependência nova; nenhuma alteração em `pom.xml`. | PASS |
| Governance | A constitution não é alterada; nenhuma emenda é necessária. | PASS |

Nenhuma violação; o `Complexity Tracking` fica vazio.

Reavaliação pós-design: o desenho altera apenas README.md e testes de contrato; não toca em `src/main/`, `pom.xml`, no procedimento empacotado nem nos templates gerados. A Constitution Check permanece sem violações.

## Project Structure

### Documentation (this feature)

```text
specs/039-opcao-de-questions-via-agente-nas/
├── plan.md              # Este arquivo
├── research.md          # Fase 0 — decisões técnicas
├── data-model.md        # Fase 1 — entidades e regras
├── quickstart.md        # Fase 1 — guia de validação
├── contracts/
│   ├── readme-prompt-contract.md            # Estrutura do tópico, numeração e blocos tipo 1/tipo 2
│   ├── interactive-collection-contract.md   # Coleta interativa, fallback, respostas e conferência
│   └── veiled-fragment-and-sum-contract.md  # Fragmento velado, inserção no item 7 e soma
├── checklists/
│   └── requirements.md
├── _gen/
└── tasks.md             # Lista de tarefas (/speckit.tasks)
```

### Source Code (repository root)

```text
README.md                                      # EDITADO: tópico PROMPT PARA MANEJO DO AGENTE (OpenCode), item 1,
                                               # renumeração 0/2–9, tipo 1 (opções transcritas), tipo 2 (prompt curto),
                                               # regras de coleta, fragmento velado e soma; referências de numeração
src/test/archetype-post-generate/
├── SpecFlagOptionsContractTest.groovy         # ATUALIZADO: bloco de opções no novo item 7/8 do tipo 1
├── ReadmeConsistencyTest.groovy               # ATUALIZADO se houver asserção de numeração/seção do prompt
└── PromptTypeContractTest.groovy              # NOVO: contrato dos dois tipos de prompt e regras de interação
src/test/groovy/run-archetype-post-generate-tests.groovy # ATUALIZADO: registra a nova suíte

src/main/resources/llm-maven-flags-inference/  # INTOCADO (54 arquivos: 48 Markdown e 6 JSON)
pom.xml                                        # INTOCADO
archetype-resources/                           # INTOCADO
```

**Structure Decision**: a mudança vive na documentação do repositório (`README.md`) e nos testes de contrato de leitura do README. Nenhum código de produção do archetype, procedimento empacotado, template gerado ou build é alterado. A nova suíte reutiliza o padrão de suíte Groovy sem framework adicional e é registrada no runner existente; os contratos técnicos ficam em `contracts/` e orientam os testes das fases.

## Faseamento

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Tipos de prompt e renumeração no README.md | US1 | P1 | — | PromptTypeContractTest (estrutura 0/1/2–9) e SpecFlagOptionsContractTest atualizado (item 7, 19 linhas/18 flags) |
| Fase 2 | Prompt curto do tipo interativo e origem da lista de opções | US2 | P2 | Fase 1 | PromptTypeContractTest: tipo 2 mais curto, sem bloco de opções, itens 0/1/2–6/8–9 e fonte da lista |
| Fase 3 | Coleta interativa das opções do archetype | US3 | P3 | Fase 2 | PromptTypeContractTest: prioridade da ferramenta de questões, fallback, campos de texto livre, validação, repetição e valor padrão |
| Fase 4 | Segundo fragmento velado e soma dos dois fragmentos | US4 | P4 | Fase 3 | PromptTypeContractTest: formato do item 7, inserção entre itens 6 e 8, equivalência textual |
| Fase 5 | Conferência final e prova de não disrupção | US5 | P5 | Fases 1, 2, 3 e 4 | PromptTypeContractTest (conferência final, pendência, pergunta única de visualização e exibição condicionada); Suítes de contrato do README, `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test`; 54 arquivos/29 flags; nenhuma alteração em `src/main` ou `pom.xml` |

## Plano técnico por fase

### Fase 1 — Tipos de prompt e renumeração no README.md (P1, MVP)

- **Objetivo**: documentar no tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)” o item 1 “Tipos de prompt” com os subtipos 1.1 e 1.2, renumerar os itens atuais 1–8 para 2–9 mantendo o preâmbulo 0. PROCEDIMENTO em 0 e preservar o tipo 1 com as opções do archetype transcritas.
- **Entra**: o bloco de prompt atual do tópico (itens 0 a 8, com o bloco `6. OPÇÕES DO ARCHETYPE`), as referências de numeração do README e as suítes de contrato que leem o README.
- **Mudança**:
  - Inserir o item `1. TIPOS DE PROMPT` com os subtipos `1.1` (opções do archetype transcritas no prompt) e `1.2` (opções do archetype perguntadas pelo agente com interação ao usuário), marcando o tipo correspondente no bloco do prompt.
  - Renumerar os itens do prompt atual: `1. TIPO DE MÓDULO` → `2.`, `2. APPLICATION NAME` → `3.`, `3. PACKAGE BASE` → `4.`, `4. USE-CASE` → `5.`, `5. CONTRATO JSON` → `6.`, `6. OPÇÕES DO ARCHETYPE` → `7.`, `7. PASTA DE DESTINO` → `8.`, `8. INSTRUÇÕES DE EXECUÇÃO` → `9.`; renumerar os subitens `6.1`–`6.5` para `7.1`–`7.5`.
  - Preservar integralmente o conteúdo do bloco de opções (19 linhas que cobrem 18 flags, rótulos, marcações `[X]` e valores `(Default: ...)`) e o restante do texto do tipo 1, alterando somente a numeração e as referências cruzadas.
  - Atualizar as referências do próprio README que citam a numeração do prompt (`6. OPÇÕES DO ARCHETYPE` → `7. OPÇÕES DO ARCHETYPE`, `7. PASTA DE DESTINO` → `8. PASTA DE DESTINO`, `item 6` → `item 7` quando se referirem à numeração atual) e os bullets de introdução do tópico.
  - Atualizar `SpecFlagOptionsContractTest.groovy` para localizar o bloco entre `7. OPÇÕES DO ARCHETYPE` e `8. PASTA DE DESTINO:` no bloco do tipo 1; criar `PromptTypeContractTest.groovy` com as verificações desta fase e registrá-la no runner; ajustar `ReadmeConsistencyTest.groovy` se a lista de entradas canônicas/seção do prompt for afetada.
- **Data model**: `PromptItem` (numeração antiga → nova), `PromptBlock` (tipo 1), `OptionBlock` (item 7, 19 linhas/18 flags) — detalhes em `data-model.md`.
- **Contracts**: `contracts/readme-prompt-contract.md`.
- **Validação**: `PromptTypeContractTest` confirma a sequência 0, 1, 2–9, os subtipos 1.1/1.2 e a preservação do texto do item 7; `SpecFlagOptionsContractTest` confirma 19 linhas, 18 flags, defaults do catálogo e cascata; `ReadmeConsistencyTest` confirma contagens e convenções do README; nenhum arquivo de `src/main` ou `pom.xml` é alterado.

### Fase 2 — Prompt curto do tipo interativo e origem da lista de opções (P2)

- **Objetivo**: documentar o tipo 2 e montar o primeiro fragmento (prompt curto e enxuto) com os itens do prompt atual exceto o bloco de opções, obtendo a lista de opções a perguntar da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1).
- **Entra**: o tópico com o item 1, os itens renumerados e o bloco de opções de referência da Fase 1.
- **Mudança**:
  - Adicionar ao tópico o bloco de prompt do **tipo 2**, com os itens `0. PROCEDIMENTO`, `1. TIPOS DE PROMPT` (marcando 1.2), `2. TIPO DE MÓDULO`, `3. APPLICATION NAME`, `4. PACKAGE BASE`, `5. USE-CASE`, `6. CONTRATO JSON`, `8. PASTA DE DESTINO` e `9. INSTRUÇÕES DE EXECUÇÃO`; o item 7 não é transcrito.
  - Reaproveitar o texto normativo dos itens existentes do tipo 1, omitindo somente o bloco de opções; manter o tipo 2 mais curto que o tipo 1 e sem nenhuma das 19 linhas de opção com `(Default: ...)`.
  - Incluir no tipo 2 a instrução de origem da lista: as opções a perguntar são as da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; `OPÇÕES DO ARCHETYPE`, equivalente ao item 7 do Tipo 1), com valor padrão e a indicação dos campos de texto livre; não copiar a lista para o prompt curto.
  - Atualizar a introdução do tópico para descrever as duas opções de interação (tipo 1 transcrito e tipo 2 interativo) e a relação entre os dois blocos.
- **Data model**: `PromptBlock` (tipo 2), `OptionList` (fonte no item 7 do tipo 1) — detalhes em `data-model.md`.
- **Contracts**: `contracts/readme-prompt-contract.md`.
- **Validação**: `PromptTypeContractTest` confirma itens/números do tipo 2, ausência de linhas de opção, tamanho menor que o tipo 1, referência à origem da lista e sequência normativa.

### Fase 3 — Coleta interativa das opções do archetype (P3)

- **Objetivo**: tornar determinística a coleta interativa de cada opção do archetype pelo agente no tipo 2, com prioridade para a ferramenta de questões, fallback em texto no chat, restrição às opções, validação de respostas livres, repetição de resposta inválida e valor padrão quando não houver resposta.
- **Entra**: o bloco do tipo 2 da Fase 2 e a lista de opções do item 7 do tipo 1.
- **Mudança**:
  - Adicionar ao item 9 do bloco do tipo 2 as instruções de coleta: perguntar cada opção da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1); usar a ferramenta padrão de questões do agente como prioridade e o texto no chat somente como fallback; perguntar na ordem do bloco de opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), uma pergunta por opção e sem pular opções; a mesma sequência de respostas deve produzir a mesma sequência de perguntas e o mesmo segundo fragmento.
  - Restringir o usuário às opções apresentadas, salvo nos campos de preenchimento em texto da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1) (porta, URL, branch, descrição e dependências), que aceitam resposta livre; validar a resposta livre pelo padrão do campo (porta entre 1 e 65535; URL http/https; branch sem espaços; descrição não vazia; dependências no formato da lista canônica); refazer a pergunta quando a resposta estiver fora do padrão; aplicar o valor padrão quando não houver resposta.
  - Manter as instruções dentro do bloco do tipo 2, sem criar flag nova, sem alterar o procedimento empacotado e sem alterar o comportamento do pré-processamento, do processamento ou do pós-processamento.
- **Data model**: `QuestionAnswer` e os estados de coleta (pendente, perguntada, válida, inválida, padrão) — detalhes em `data-model.md`.
- **Contracts**: `contracts/interactive-collection-contract.md`.
- **Validação**: `PromptTypeContractTest` confirma a presença das regras e campos obrigatórios, a ausência de transcrição do bloco de opções no tipo 2 e a consistência das referências de numeração.

### Fase 4 — Segundo fragmento velado e soma dos dois fragmentos (P4)

- **Objetivo**: depois que o usuário responde todos os questionamentos, montar o segundo fragmento velado no mesmo formato do item 7 do tipo 1, preenchido com as respostas, e inseri-lo no lugar do bloco de opções renumerado como item 7, entre o CONTRATO JSON (item 6) e a PASTA DE DESTINO (item 8), fornecendo a soma ao pré-processamento.
- **Entra**: as regras de coleta da Fase 3 e o bloco de opções do tipo 1 da Fase 1.
- **Mudança**:
  - Adicionar ao item 9 do bloco do tipo 2 as regras do segundo fragmento velado: mesmo formato do item 7 do tipo 1 (subitens 7.1–7.5, rótulos, marcações `[X]` e valores padrão), preenchido com as respostas dadas e os valores padrão, com texto textualmente equivalente ao bloco do tipo 1.
  - Determinar a inserção do segundo fragmento na posição do item 7 (entre o item 6 CONTRATO JSON e o item 8 PASTA DE DESTINO), preservando a ordem normativa do prompt e a soma como entrada do pré-processamento.
  - Manter o caráter velado (sem exibição automática); a oferta de visualização e a exibição condicionada ficam na Fase 5.
- **Data model**: `VeiledFragment` e `CombinedPrompt` — detalhes em `data-model.md`.
- **Contracts**: `contracts/veiled-fragment-and-sum-contract.md`, `contracts/readme-prompt-contract.md`.
- **Validação**: `PromptTypeContractTest` confirma o formato de referência do item 7, a posição entre itens 6 e 8, a equivalência textual do bloco de opções e o caráter velado; `quickstart.md` descreve o cenário manual de verificação.

### Fase 5 — Conferência final e prova de não disrupção (P5)

- **Objetivo**: fazer a conferência final de todas as opções antes da montagem do fragmento e comprovar que a soma dos fragmentos não altera o comportamento atual, com a menor mudança possível no código e na estrutura.
- **Entra**: as Fases 1 a 4 e o repositório existente.
- **Mudança**:
  - Acrescentar ao item 9 do bloco do tipo 2 a regra da conferência final: ao final da coleta, confirmar que todas as opções do archetype foram perguntadas e respondidas; para cada opção ainda sem resposta, perguntar a pendente ao usuário e, se continuar sem resposta, aplicar o valor padrão antes de montar o segundo fragmento.
  - Após a conferência final, fazer uma pergunta única oferecendo ao usuário a opção de ver o fragmento velado e exibir somente se a resposta for sim; caso contrário, manter o fragmento velado.
  - Consolidar as referências ao tipo 1 e ao tipo 2 no README e fechar as asserções das suítes de contrato; garantir que `ReadmeConsistencyTest`, `SpecFlagOptionsContractTest` e `PromptTypeContractTest` cubram o fluxo completo e que a nova suíte esteja registrada no runner.
  - Confirmar que nenhum arquivo de `src/main/`, `pom.xml`, procedimento empacotado, fragmentos de pós-processamento ou templates gerados foi alterado; confirmar 54 arquivos do procedimento, 29 flags do catálogo e os cenários atuais.
- **Data model**: `FinalConference` e `ValidationEvidence` (evidência de validação) — detalhes em `data-model.md`.
- **Contracts**: `contracts/readme-prompt-contract.md`, `contracts/interactive-collection-contract.md`, `contracts/veiled-fragment-and-sum-contract.md`.
- **Validação**: `PromptTypeContractTest` confirma a conferência final, a pendência, a pergunta única de visualização e a exibição condicionada ao sim; executar `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e, quando aplicável, `mvn -B test "-Deda.verify.installed.jar=true"`; conferir README e contagens; confirmar ausência de alteração em `src/main/` e `pom.xml`.

## Riscos e mitigação

| Risco | Impacto | Mitigação |
|---|---|---|
| Quebrar contratos existentes que citam `6. OPÇÕES DO ARCHETYPE` ou `7. PASTA DE DESTINO` | Suítes de README falham na renumeração | Atualizar `SpecFlagOptionsContractTest` e verificar `ReadmeConsistencyTest`; procurar todas as referências de numeração do prompt no README antes de fechar a Fase 1. |
| Duplicar ou alterar o texto das opções no tipo 1 | Violação do tipo 1 intacto e dos 18 flags | Mover apenas a numeração e as referências; preservar as 19 linhas com `(Default: ...)` e os rótulos; validar por suíte de contrato. |
| Transcrição acidental de opções no tipo 2 | Tipo 2 deixa de ser curto e perde a característica interativa | Contrato proíbe linhas de opção com `(Default: ...)` e rótulos do bloco no bloco tipo 2; teste de tamanho compara tipo 2 < tipo 1. |
| Ambiguidade entre "fonte canônica no JAR" e "item 7 renumerado" | Agente ou operador procura o bloco errado | Usar a referência explícita à fonte canônica no JAR (seção 9 do `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, equivalente ao item 7 do Tipo 1) na documentação e nos contratos; testar a referência. |
| Instruções de coleta ausentes ou vagas | Comportamento não determinístico na interação | Listar as regras obrigatórias no contrato de coleta e verificar cada regra por teste de contrato. |
| Exibição automática indevida do fragmento velado | Violação de FR-014 e do caráter velado | Regra explícita na documentação e no contrato: pergunta única após a conferência final; exibir somente com resposta sim. |
| Alteração acidental no procedimento empacotado/JAR | Disrupção do pré-processamento e violação de FR-017/FR-018 | Escopo restrito a README e testes; conferir contagem de 54 arquivos e ausência de alteração em `src/main/`. |
| Nova suíte não registrada no runner | Teste não executa e README acusa suíte não conectada | Registrar `PromptTypeContractTest.groovy` em `run-archetype-post-generate-tests.groovy` na Fase 1. |
| Teste de contrato depende de trecho ambíguo do README | Falso negativo ou falso positivo | Fixar no contrato os delimitadores e rótulos exatos (item 7, itens 6/8, subtipos 1.1/1.2) e validar com `mvn -B clean test`. |

## Validação

- **Estrutura do README**: item 1 com subtipos 1.1/1.2; sequência 0, 1, 2–9 sem lacuna; tipo 1 com item 7 contendo 19 linhas/18 flags e defaults do catálogo; tipo 2 sem linhas de opção e menor que o tipo 1; referências de numeração atualizadas.
- **Regras do tipo 2**: fonte da lista na seção 9 do `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md` no JAR (equivalente ao item 7 do Tipo 1); ferramenta de questões prioritária; ordem fixa do bloco de opções, uma pergunta por opção e mesma sequência de respostas produzindo o mesmo segundo fragmento; fallback em texto no chat; restrição às opções; campos de texto livre (porta, URL, branch, descrição e dependências); validação por padrão do campo; repetição de resposta inválida; valor padrão para ausência; conferência final; pendência perguntada e depois valor padrão; fragmento velado no formato do item 7; inserção entre itens 6 e 8; equivalência textual; pergunta única após a conferência; exibição somente com sim.
- **Compatibilidade**: `mvn -B clean test` verde; `mvn -B clean install "-Darchetype.test.skip=true"` verde; `mvn -B clean integration-test` verde; opcionalmente `mvn -B test "-Deda.verify.installed.jar=true"` verde; 29 flags no catálogo; 54 arquivos do procedimento preservados; nenhuma alteração em `src/main/` e `pom.xml`.
- **Manual**: `quickstart.md` descreve o roteiro de verificação do tópico e dos fluxos manuais dos tipos 1 e 2 sem gravar arquivos extras.

## Complexity Tracking

Nenhuma violação da constitution; nada a justificar.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Prompt | Texto de instrução entregue ao agente de código. | Summary e Technical Context |
| Agente de código | Programa que lê o procedimento e executa a geração. | Summary e Technical Context |
| README.md | Arquivo de documentação do projeto. | Summary e Project Structure |
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Summary e Technical Context |
| Opções do archetype | Escolhas que podem tirar o archetype do padrão. | Summary |
| Segundo fragmento velado | Trecho montado sem exibição automática, com as opções do archetype preenchidas pelas respostas. | Summary e Fase 4 |
| Pré-processamento | Conjunto de etapas de leitura e preparação antes da geração. | Summary |
| JAR | Java ARchive; arquivo empacotado que reúne o artefato e seus recursos. | Summary e Technical Context |
| Java | Linguagem de programação. | Technical Context |
| Build | Processo de compilar, testar e empacotar o artefato. | Technical Context |
| Artefato | Arquivo final gerado pelo build. | Technical Context |
| JDK | Java Development Kit; kit para desenvolver e executar programas Java. | Technical Context |
| CI | Continuous Integration; integração contínua, execução automática de build e testes. | Technical Context |
| Groovy | Linguagem de programação usada nos scripts do build e do pós-processamento. | Technical Context |
| Pós-processamento | Etapa que ajusta pastas e arquivos depois da geração. | Technical Context |
| JUnit | Biblioteca de testes automatizados para Java. | Technical Context |
| Maven | Ferramenta que compila, testa e empacota projetos escritos em Java. | Technical Context |
| Constitution | Conjunto de princípios do projeto. | Technical Context e Constitution Check |
| pom.xml | Arquivo de configuração do build Maven. | Technical Context |
| Plugin | Extensão que adiciona uma função ao Maven. | Technical Context |
| Template | Modelo de texto com espaços a preencher. | Technical Context |
| Velocity | Mecanismo de modelos que preenche os templates do archetype. | Technical Context |
| Spring Boot | Framework (estrutura reutilizável que serve de base para uma aplicação) que simplifica a criação de aplicações Java. | Technical Context |
| Framework | Estrutura reutilizável que serve de base para uma aplicação. | Technical Context |
| Procedimento empacotado | Conjunto de instruções lido pelo agente de código para executar a geração. | Technical Context |
| Markdown | Formato de texto simples com marcações leves. | Technical Context |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Technical Context |
| Suíte | Conjunto de testes. | Technical Context e Riscos |
| Helper | Arquivo auxiliar de teste. | Technical Context |
| Runner | Executor de testes. | Technical Context e Riscos |
| Fixture de integração | Cenário de geração usado nos testes de integração. | Technical Context |
| Teste de contrato | Verificação automatizada que fixa caminho, contagem ou comportamento. | Technical Context |
| Harness | Ambiente onde o agente de código executa; por exemplo OpenCode ou Spec Kit. | Technical Context |
| Spec Kit | Ambiente de comandos de especificação citado como exemplo de harness. | Technical Context |
| API | Application Programming Interface; interface de programação que permite a outros sistemas usar o módulo. | Technical Context |
| Determinismo | Propriedade de gerar sempre o mesmo resultado para a mesma entrada. | Technical Context |
| Processamento | Etapa em que o Maven gera o projeto. | Technical Context |
| Flag | Opção que liga ou desliga uma capacidade do projeto gerado. | Technical Context |
| Catálogo | Lista das flags com seus valores padrão. | Technical Context |
| Binding duplo de configuração | Duas formas de ligar a configuração externa: imutável e mutável. | Technical Context |
| Bloco de opções do archetype | Lista das opções do archetype com marcação de desvio e valor padrão. | Technical Context e Fase 1 |
| Git | Sistema que guarda o histórico de versões do projeto. | Technical Context |
| Paradigma | Forma de organizar o código. | Technical Context |
| Procedural | Estilo em que o programa é uma sequência de passos. | Technical Context |
| Orientado a objetos | Estilo em que o programa se organiza em classes e objetos. | Technical Context |
| Fase | Etapa fechada da entrega, com resultado próprio. | Faseamento |
| User story | Descrição curta de uma necessidade do usuário. | Faseamento |
| MVP | Minimum Viable Product; menor parte que já entrega utilidade completa. | Fase 1 |
| plan.md | Arquivo do plano técnico da feature. | Project Structure |
| research.md | Documento que resolve lacunas técnicas do plano. | Project Structure |
| data-model.md | Documento do modelo de dados da feature. | Project Structure |
| contracts/ | Pasta com os contratos do plano. | Project Structure |
| quickstart.md | Guia rápido de validação da feature. | Project Structure |
