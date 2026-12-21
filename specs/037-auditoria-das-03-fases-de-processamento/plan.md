# Implementation Plan: Auditoria dos Selos e Etapas do Pré-processamento

**Branch**: `037-auditoria-das-03-fases-de-processamento` | **Date**: 2026-12-21 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/037-auditoria-das-03-fases-de-processamento/spec.md`

## Summary

Adicionar ao archetype uma auditoria sob demanda do procedimento empacotado. No build, um novo script Groovy copia os 54 arquivos de `src/main/resources/llm-maven-flags-inference/` para `target/classes/llm-maven-flags-inference/` e anexa a cada arquivo Markdown uma última linha com um selo curto e único. Os arquivos-fonte não são alterados e os 6 JSON são copiados byte a byte. O mesmo build gera um manifesto fora da pasta do procedimento, em `META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv`, com caminho, selo, ordem, política e condição de acionamento.

O prompt de entrada empacotado recebe, antes do selo, um bloco fixo de instruções do switch `relatorio_etapas` (padrão desligado). Com o switch ligado, o agente de código exibe o selo de cada prompt lido, mantém um único registro do último ciclo em `~/.eda-archetype/prompt-audit/last-run.txt`, registra o comando Maven, o código de saída e o log do pós-processamento (reaproveitando `show_archetype_post_generate_log`), e executa o verificador determinístico `PromptAuditVerifier.java` (fonte Java único, executado em modo source-file, sem dependência nova). O verificador imprime a tabela única com etapa, caminho, selo, status, contagem recebidos/esperados e “bate / não bate”, além do código de saída. Quando falta selo obrigatório, o agente mostra a falha e pergunta ao usuário se para ou continua, mantendo “não bate” e registrando a decisão.

## Technical Context

**Language/Version**: Java 17 no build (processo de compilar, testar e empacotar o artefato); JDK 21 (Java Development Kit — kit para desenvolver e executar programas Java) no CI (Continuous Integration — integração contínua, execução automática de build e testes); Groovy 4.0.28 nos scripts; JUnit 4.13.2 (biblioteca de testes automatizados para Java) nos testes; Maven 3.9.x (versão registrada na constitution — conjunto de princípios do projeto —: 3.9.16). O `pom.xml` não fixa versão de compilação; o valor padrão de `java_version` é 21 e as fixtures de integração (cenários de geração usados nos testes de integração) usam 17.

**Primary Dependencies**: Maven Archetype Plugin 3.4.1 (plugin que executa a geração, o empacotamento e os testes de integração do archetype); archetype-packaging 3.4.1; velocity-engine-core 2.4.1 (escopo de teste); groovy-json 4.0.28 (escopo de teste); groovy-maven-plugin 2.1.1 (Groovy 4.0.28 e groovy-xml); xml-maven-plugin 1.2.1; Spring Boot 4.0.0 (framework — estrutura reutilizável — que simplifica a criação de aplicações Java) nos módulos gerados. Nenhuma dependência nova é adicionada.

**Storage**: sistema de arquivos; o procedimento empacotado (conjunto de instruções lido pelo agente de código — programa que lê o procedimento e executa a geração — para executar a geração) viaja dentro do JAR (Java ARchive — arquivo empacotado que reúne o artefato e seus recursos); o selo fica na última linha da cópia empacotada dos arquivos Markdown e o manifesto fica em `META-INF/archetype_prompt_audit/`, fora de `llm-maven-flags-inference/`; o registro do último ciclo é um arquivo único em `~/.eda-archetype/prompt-audit/last-run.txt`, sobrescrito a cada ciclo; não há banco de dados.

**Testing**: 48 suítes Groovy (conjuntos de testes) mais 2 helpers em `src/test/archetype-post-generate/`, executadas pelo runner (executor de testes) `src/test/groovy/run-archetype-post-generate-tests.groovy` na fase `test`; 24 fixtures de integração em `src/test/resources/projects/`; testes de contrato (verificações automatizadas que fixam caminho, contagem ou comportamento) em `src/test`; CI em três passos: `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"` (contrato do JAR instalado, opcional por propriedade). A spec 037 exige testes e verificações para selos, manifesto, verificador, switch (chave de liga e desliga) e integração das três etapas.

**Target Platform**: Windows, Linux e macOS; CI em `windows-latest` com JDK 21 Zulu; o mecanismo deve funcionar em qualquer harness (ambiente onde o agente de código executa; por exemplo OpenCode ou Spec Kit), sem depender de log de ferramenta do harness.

**Project Type**: Maven Archetype (`packaging=maven-archetype`) que gera módulos de API (Application Programming Interface — interface de programação que permite a outros sistemas usar o módulo) Spring Boot. O procedimento empacotado fica em `src/main/resources/llm-maven-flags-inference/`, com 54 arquivos (48 Markdown — formato de texto simples com marcações leves — e 6 JSON — JavaScript Object Notation, formato de texto para dados estruturados) em 13 subpastas com distribuição 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5; o mapa (documento que lista os arquivos do procedimento e fixa a ordem de execução) tem 43 documentos (41 prompts — arquivos de instrução que o agente lê e executa em uma etapa — executáveis e 2 de enquadramento), e os 6 JSON de `12-templates-de-contrato` são modelos de contrato (objeto JSON que descreve os dados entregues pelo módulo), não prompts.

**Performance Goals**: sem meta quantitativa (resolvido em `research.md` R1): a operação é local e linear sobre 54 arquivos; o critério de aceite é determinismo e integridade, não latência ou taxa de transferência.

**Constraints**: o texto-fonte dos prompts não pode mudar; o mapa de 54 arquivos (48 Markdown, 6 JSON), a ordem global de 43 documentos e o conteúdo dos 6 JSON devem ser preservados; os testes atuais e novos devem passar; não pode existir flag (opção que liga ou desliga uma capacidade) nova no catálogo Maven; o pós-processamento deve reaproveitar `show_archetype_post_generate_log`; não há histórico de ciclos (apenas o registro do último ciclo); o switch `relatorio_etapas` tem padrão desligado no prompt inicial e a instrução do switch não altera os arquivos-fonte; `target/` e `graphify-out/` não são editados; a constitution exige capacidade opcional controlada por flag, convenção fixa de nomes para artefatos de extensão, código gerado organizado por funcionalidade, binding duplo de configuração (duas formas de ligar a configuração externa: imutável e mutável), credenciais nunca no repositório e validação de reinstalação limpa antes de culpar o código.

**Scale/Scope**: 54 arquivos no procedimento, 43 documentos obrigatórios, 6 JSON condicionais, 5 referências normativas sob demanda; um registro único por ciclo; 5 fases na spec 037; nenhuma interface web, banco de dados ou serviço externo; a auditoria roda por ciclo de geração e sob demanda.

**Paradigma**: HÍBRIDO (mistura de scripts Groovy procedurais e templates Java orientados a objetos).

**Fontes**: `.specify/memory/constitution.md`; `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/plan.md`; `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/research.md`; `specs/037-auditoria-das-03-fases-de-processamento/spec.md`; `README.md`; `.github/workflows/ci.yml`; `pom.xml`; `src/main/resources/llm-maven-flags-inference/`; `src/main/resources/META-INF/`; `src/test/archetype-post-generate/`; `src/test/resources/projects/`; `src/test/groovy/run-archetype-post-generate-tests.groovy`.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio / Regra | Aplicação | Status |
|---|---|---|
| I — Modularidade por Chave de Ativação | O switch `relatorio_etapas` é opcional, tem padrão desligado e vive no prompt inicial; o pós-processamento reutiliza a flag existente `show_archetype_post_generate_log`; nenhuma flag nova entra no catálogo Maven. | PASS |
| II — Convenção Fixa de Nomenclatura para Artefatos de Extensão | O novo script de build segue o prefixo `Archetype*`; o pacote de auditoria fica em `META-INF/archetype_prompt_audit/`; os nomes atuais de prompts, mapa, fragmentos e templates não mudam. | PASS |
| III — Pacote por Funcionalidade no Código Gerado | Nenhum template Java de `archetype-resources/` é alterado. | N/A |
| IV — Binding Duplo de Configuração Externalizada | Nenhuma classe de binding ou configuração de propriedades do projeto gerado é alterada. | N/A |
| V — Credenciais Nunca Entram no Repositório | Nenhum segredo é criado ou lido; o registro local guarda o comando completo, mas a tabela exibida mostra o comando sem os valores das flags derivadas do contrato. | PASS |
| VI — Validar Antes de Culpar o Código | A validação reinstala o JAR com build limpo e confere o artefato instalado (`mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B test "-Deda.verify.installed.jar=true"`). | PASS |
| Technology Stack & Constraints | Java 17/JDK 21, Groovy 4.0.28, Maven 3.9.x, Spring Boot 4.0.0, JUnit 4.13.2 e runner Groovy permanecem; o verificador é Java de arquivo único em modo source-file, sem dependência nova. | PASS |
| Governance | A constitution não é alterada; nenhuma emenda é necessária. | PASS |

Nenhuma violação; o `Complexity Tracking` fica vazio.

Reavaliação pós-design: o desenho não cria dependência nova, não altera o catálogo de flags nem os templates gerados; o novo build-time e os contratos apenas formalizam a auditoria, o registro e a verificação. A Constitution Check permanece sem violações.

## Project Structure

### Documentation (this feature)

```text
specs/037-auditoria-das-03-fases-de-processamento/
├── plan.md              # Este arquivo
├── research.md          # Fase 0 — decisões técnicas
├── data-model.md        # Fase 1 — entidades e regras
├── quickstart.md        # Fase 1 — guia de validação
├── contracts/
│   ├── prompt-audit-manifest-contract.md    # selo, build-time e manifesto
│   ├── record-and-switch-contract.md        # switch, registro e privacidade
│   ├── verifier-contract.md                 # verificador, tabela e códigos de saída
│   └── procedure-instruction-contract.md    # instrução injetada no procedimento
├── checklists/
│   └── requirements.md
├── _gen/
│   ├── speckit-gen-specify.md
│   └── speckit-gen-plan.md
└── tasks.md             # Saída da fase seguinte (/speckit.tasks — não criado aqui)
```

### Source Code (repository root)

```text
src/main/groovy/
└── ArchetypePromptAuditStamper.groovy       # NOVO: copia e sela o procedimento, gera o manifesto

src/main/resources/META-INF/archetype_prompt_audit/
├── audit-instruction.md                     # NOVO: bloco de instrução do switch injetado na cópia empacotada
└── PromptAuditVerifier.java                 # NOVO: verificador determinístico, Java source-file, sem dependência

src/main/resources/llm-maven-flags-inference/   # 54 arquivos-fonte preservados sem alteração

pom.xml                                      # execução do stamper e exclusão da cópia sem selo
src/test/groovy/run-archetype-post-generate-tests.groovy   # registra as novas suítes
src/test/archetype-post-generate/
├── PromptAuditStamperContractTest.groovy    # NOVO: selos, manifesto, JSON intacto, fonte intacta
├── PromptAuditVerifierTest.groovy           # NOVO: cenários do verificador, tabela, códigos de saída
├── PromptAuditProcedureContractTest.groovy  # NOVO: instrução injetada, switch, registro, privacidade
└── PromptAuditSwitchContractTest.groovy     # NOVO: flag existente, 29 flags, log automático
```

**Structure Decision**: reutiliza a estrutura existente do archetype. A transformação dos prompts acontece no build, em `src/main/groovy/ArchetypePromptAuditStamper.groovy`, executado pelo `groovy-maven-plugin` na fase `process-resources`; `pom.xml` exclui `llm-maven-flags-inference/**` da cópia padrão de recursos para que só a cópia selada chegue a `target/classes`. O verificador e a instrução ficam em `src/main/resources/META-INF/archetype_prompt_audit/`, fora da pasta do procedimento. Nenhum arquivo-fonte de `llm-maven-flags-inference/`, `archetype-resources/` ou dos fragmentos do pós-processador é alterado.

## Faseamento

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Auditoria mínima ponta a ponta | US1 | P1 | — | Não informado |
| Fase 2 | Política de cobertura e prompts não aplicáveis | US2 | P2 | — | Não informado |
| Fase 3 | Falha de selo obrigatório e robustez do verificador | US3 | P3 | — | Não informado |
| Fase 4 | Relatório das três etapas | US4 | P4 | — | Não informado |
| Fase 5 | Fluxo em qualquer harness e preservação do legado | US5 | P5 | — | Não informado |

## Plano técnico por fase

### Fase 1 — Auditoria mínima ponta a ponta (P1, MVP)

- **Objetivo**: entregar a menor fatia ponta a ponta: selo e manifesto no build, switch no prompt inicial, registro do último ciclo e tabela de conferência.
- **Entra**: os 54 arquivos-fonte do procedimento, o mapa, o prompt de entrada empacotado e o `pom.xml`.
- **Mudança**: criar `ArchetypePromptAuditStamper.groovy` para clonar `llm-maven-flags-inference/` em `target/classes/` preservando os 6 JSON byte a byte, acrescentar aos 48 Markdown um selo de 8 caracteres hexadecimais (derivado do caminho relativo e do conteúdo, com verificação de unicidade) e gerar o manifesto TSV em `META-INF/archetype_prompt_audit/`. Criar `PromptAuditVerifier.java` com a tabela única mínima e o switch `relatorio_etapas` na instrução injetada no prompt de entrada. Definir o registro único em `~/.eda-archetype/prompt-audit/last-run.txt`, sobrescrito no primeiro registro de cada ciclo e atualizado em acréscimo a cada prompt lido. Com o switch desligado, nada muda no fluxo atual. O passo a passo vinculante está em `contracts/prompt-audit-manifest-contract.md` e `contracts/record-and-switch-contract.md`.
- **Data model**: `Selo`, `Manifesto`, `EntradaDoManifesto`, `SwitchRelatorioEtapas`, `RegistroDoUltimoCiclo`, `LinhaDeRegistro`, `TabelaUnica` (ver `data-model.md`).
- **Contracts**: `contracts/prompt-audit-manifest-contract.md`, `contracts/record-and-switch-contract.md`, `contracts/verifier-contract.md`, `contracts/procedure-instruction-contract.md`.
- **Validação**: `mvn -B clean test` com as novas suítes; conferir 43 selos obrigatórios no registro, contagem 43/43, resultado “bate” e sobrescrita no segundo ciclo. Prova: FR-001, FR-002, FR-003, FR-005, FR-006, FR-007, FR-008, FR-011, FR-012, FR-018; SC-001, SC-003, SC-009, SC-012.

### Fase 2 — Política de cobertura e prompts não aplicáveis (P2)

- **Objetivo**: classificar os 54 arquivos em `sempre`, `condicional` e `sob-demanda` e listar todos na tabela, marcando “não aplicável” quando não acionados.
- **Entra**: o manifesto e a tabela da Fase 1; a tabela de condições objetivas dos 6 JSON e das 5 referências normativas.
- **Mudança**: o stamper lê o mapa como fonte única da ordem e valida 43 documentos obrigatórios, 6 JSON e 5 referências normativas (ordem 1 a 54). O manifesto grava a política e a condição objetiva de acionamento para condicionais e sob-demanda. O verificador lista os 54 itens, aceita linhas `nao_aplicavel` sem contar falta e mantém os 43 obrigatórios como critério de “bate”; quando um acionado aparece como `sem_selo`, conta falta. As condições objetivas estão na tabela de `contracts/prompt-audit-manifest-contract.md`.
- **Data model**: `EntradaDoManifesto`, `PoliticaDeCobertura`, `CondicaoDeAcionamento`, `LinhaDeRegistro` (ver `data-model.md`).
- **Contracts**: `contracts/prompt-audit-manifest-contract.md`, `contracts/verifier-contract.md`.
- **Validação**: conferir 54 entradas no manifesto, distribuição 43/6/5, condição não vazia nos 11 itens não obrigatórios, 0 falta indevida para `nao_aplicavel` e falta correta para acionado sem selo. Prova: FR-003, FR-004, FR-005, FR-009, FR-010; SC-004, SC-005.

### Fase 3 — Falha de selo obrigatório e robustez do verificador (P3)

- **Objetivo**: tornar o verificador robusto a faltas, fora de ordem e selos inválidos, com a regra de pergunta ao usuário.
- **Entra**: manifesto, registro e verificador da Fase 2.
- **Mudança**: o verificador classifica cada item em `lido`, `nao_aplicavel`, `faltando`, `fora_de_ordem` ou `invalido`; sai com código diferente de zero quando falta obrigatório ou acionado sem selo e nunca marca “bate” nesses casos. Quando falta selo obrigatório, imprime o sinal de decisão necessário; a instrução injetada manda o agente mostrar a falha e perguntar ao usuário se para ou continua. Se continuar, o agente acrescenta uma linha `decision` ao registro, o resultado permanece “não bate” e a decisão aparece na tabela. Detalhes em `contracts/verifier-contract.md` e `contracts/record-and-switch-contract.md`.
- **Data model**: `ResultadoDaVerificacao`, `ResultadoDaVerificacao.statusPorItem`, `LinhaDeRegistro` (tipo `decision`: `choice`, `missing`, `note`) (ver `data-model.md`).
- **Contracts**: `contracts/verifier-contract.md`, `contracts/record-and-switch-contract.md`, `contracts/procedure-instruction-contract.md`.
- **Validação**: cenários completo, selo obrigatório faltando, selo fora de ordem, selo inválido e acionado sem selo; conferir tabela, mensagem de decisão, código de saída e registro de decisão. Prova: FR-011, FR-012, FR-013, FR-014; SC-005, SC-006, SC-013.

### Fase 4 — Relatório das três etapas (P4)

- **Objetivo**: consolidar pré-processamento, processamento e pós-processamento no mesmo registro e na mesma tabela.
- **Entra**: registro e tabela das Fases 1 a 3; flag existente `show_archetype_post_generate_log`.
- **Mudança**: a instrução do switch manda o agente registrar no registro local a linha `processing` com o comando Maven completo e o código de saída; a tabela exibida mostra o comando com os valores das flags mascarados (`=***`) e o código de saída. Com `relatorio_etapas` ligado, o agente liga automaticamente `show_archetype_post_generate_log` no comando Maven; o pós-processador existente emite o log e o agente grava a linha `post` no registro. Nenhuma flag nova é criada no catálogo Maven; o pós-processador não é alterado. Detalhes em `contracts/record-and-switch-contract.md` e `contracts/verifier-contract.md`.
- **Data model**: `LinhaDeRegistro` (tipos `processing` com `command` e `exit`; `post` com `log`), `ResultadoDaVerificacao.linhasDaTabela` e `TabelaUnica` (ver `data-model.md`).
- **Contracts**: `contracts/record-and-switch-contract.md`, `contracts/verifier-contract.md`, `contracts/procedure-instruction-contract.md`.
- **Validação**: conferir tabela com as três etapas, comando sem valores de flags, código de saída, log do pós-processamento e 29 flags no catálogo; conferir que o switch desligado não muda o fluxo. Prova: FR-015, FR-016, FR-017; SC-007.

### Fase 5 — Fluxo em qualquer harness e preservação do legado (P5)

- **Objetivo**: fechar o fluxo em qualquer harness e provar que prompts-fonte, mapa, JSON e testes atuais permanecem válidos.
- **Entra**: artefatos das Fases 1 a 4 e o repositório completo.
- **Mudança**: consolidar a instrução do switch no prompt de entrada empacotado (sem alterar os prompts-fonte), documentando o limite da prova, a ausência de histórico, o registro único, o uso do verificador Java em modo source-file e a independência de log de ferramenta do harness. Atualizar o `README.md` apenas nas seções que descrevem a montagem do artefato e a auditoria, preservando as contagens publicadas. Conferir a cópia instalada do JAR e registrar a cobertura das novas peças nas suítes existentes; a concorrência entre ciclos simultâneos fica fora do escopo (último registro vence). Documentar no `README.md` o trecho-modelo do prompt inicial com o switch `relatorio_etapas` (padrão desligado).
- **Data model**: `InstrucaoDeAuditoria`, `EvidenciaDeImpacto` (ver `data-model.md`).
- **Contracts**: `contracts/procedure-instruction-contract.md`, `contracts/prompt-audit-manifest-contract.md`, `contracts/verifier-contract.md`.
- **Validação**: executar `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`; comparar fontes dos prompts e 6 JSON; conferir 54 arquivos, 43 documentos, 5 fases e o fluxo ligado/desligado em mais de um harness. Prova: FR-019, FR-020, FR-021, FR-022, FR-023, FR-024, FR-025; SC-002, SC-008, SC-010, SC-011.

## Riscos e mitigação

| Risco | Impacto | Mitigação |
|---|---|---|
| Cópia padrão de recursos sobrescrever os selos | Selo some no JAR | Excluir `llm-maven-flags-inference/**` da cópia padrão e deixar o stamper gravar a única cópia em `target/classes`. |
| Selo quebrar JSON de template | Testes de schema e contrato falham | Copiar os 6 JSON byte a byte; registrar o selo deles apenas no manifesto. |
| Manifesto dentro da pasta do procedimento | Contagem de 54 arquivos quebra | Gravar o manifesto em `META-INF/archetype_prompt_audit/`, fora de `llm-maven-flags-inference/`. |
| Instrução alterar prompt-fonte | Violação de FR-021 e dos testes de contrato | Injetar a instrução somente na cópia empacotada do prompt de entrada, antes do selo; manter o fonte intacto. |
| Verificador depender de harness ou biblioteca | Falha em outro harness ou máquina | Usar Java de arquivo único em modo source-file, sem biblioteca externa; entrada e saída em arquivo e texto. |
| Valores de flags derivados do contrato aparecerem na tabela | Exposição de dados | Guardar o comando completo só no registro local; o verificador mascara `-Dflag=valor` para `-Dflag=***` na tabela. |
| Falta obrigatória escondida como sucesso | Auditoria falsa | Verificador sai com código diferente de zero, sinaliza pergunta e nunca permite “bate” com falta obrigatória. |
| Escrita do registro não ser sobrescrita | Histórico indevido | Primeira linha do ciclo trunca o arquivo; a instrução proíbe histórico e o verificador ignora ciclos antigos. |
| Testes existentes de contagem/conteúdo quebrarem | CI vermelho | Rodar `mvn -B clean test` e `mvn -B clean integration-test`; manter 54 arquivos, 43 documentos e 29 flags; atualizar apenas as suítes que fixam o novo artefato. |
| JAR antigo em cache mascarar a validação | Falso diagnóstico | Reinstalação limpa e checagem do JAR instalado, conforme o Princípio VI. |

## Validação

- **Fonte preservada**: hash dos 54 arquivos-fonte de `llm-maven-flags-inference/` antes e depois igual; os prompts-fonte não contêm selo nem instrução de auditoria.
- **Cópia empacotada**: 54 arquivos em `target/classes/llm-maven-flags-inference/` (48 Markdown selados + 6 JSON idênticos ao fonte); 48 selos únicos no manifesto; 6 JSON válidos.
- **Manifesto**: 54 entradas, ordem 1 a 54, políticas 43 `sempre` / 6 `condicional` / 5 `sob-demanda`, condições não vazias nos 11 itens não obrigatórios; fora da pasta do procedimento.
- **Verificador**: cenários completo, faltando obrigatório, fora de ordem, inválido, acionado sem selo e não aplicável; códigos de saída, tabela única, sinal de decisão e decisão registrada.
- **Instrução e switch**: prompt de entrada empacotado contém a instrução antes do selo; switch desligado não altera o fluxo; ligado exibe selo, grava registro incremental, liga `show_archetype_post_generate_log`, registra processamento e pós-processamento e executa o verificador.
- **Compatibilidade**: `mvn -B clean test` verde; `mvn -B clean install "-Darchetype.test.skip=true"` verde; `mvn -B clean integration-test` verde; `mvn -B test "-Deda.verify.installed.jar=true"` verde; 29 flags no catálogo; mapa com 54 arquivos e 43 documentos; `target/` e `graphify-out/` não editados.
- **Harness**: o mesmo fluxo é demonstrável em OpenCode e Spec Kit usando apenas instrução e script, sem log de ferramenta do harness.

## Complexity Tracking

Nenhuma violação da constitution; nada a justificar.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Summary e Technical Context |
| Harness | Ambiente onde o agente de código executa; por exemplo OpenCode ou Spec Kit. | Summary e Technical Context |
| Agente de código | Programa que lê o procedimento e executa a geração. | Summary e Technical Context |
| Procedimento empacotado | Conjunto de instruções lido pelo agente de código para executar a geração. | Summary e Technical Context |
| Pré-processamento | Conjunto de etapas de leitura e preparação antes da geração. | Summary e Fase 1 |
| Prompt | Arquivo de instrução que o agente lê e executa em uma etapa. | Technical Context e Fases |
| Selo | Código curto único que comprova que o prompt foi aberto até o fim. | Summary e Fases |
| Manifesto | Lista de referência com caminho, selo, ordem e política de cada prompt. | Summary e Fases |
| Política | Regra que define quando um prompt é obrigatório, condicional ou sob demanda. | Summary e Fase 2 |
| Registro do último ciclo | Arquivo único que guarda os selos e etapas do ciclo mais recente e é sobrescrito no ciclo seguinte. | Summary e Fases |
| Verificador determinístico | Script que compara o registro com o manifesto e gera sempre a mesma resposta para a mesma entrada. | Summary e Fases |
| Script | Programa curto que executa uma tarefa. | Summary e Technical Context |
| Switch | Chave de liga e desliga. | Summary e Fases |
| Maven | Ferramenta que compila, testa e empacota projetos escritos em Java. | Technical Context e Fases |
| Groovy | Linguagem de programação usada nos scripts do build e do pós-processamento. | Technical Context |
| Java | Linguagem de programação. | Summary e Technical Context |
| JAR | Java ARchive; arquivo empacotado que reúne o artefato e seus recursos. | Summary e Technical Context |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Technical Context |
| Markdown | Formato de texto simples com marcações leves. | Technical Context |
| Mapa | Documento que lista os arquivos do procedimento e fixa a ordem de execução. | Technical Context e Fases |
| Contrato | Objeto JSON que descreve os dados entregues pelo módulo. | Technical Context |
| Flag | Opção que liga ou desliga uma capacidade. | Summary e Fases |
| Constitution | Conjunto de princípios do projeto. | Technical Context e Constitution Check |
| Build | Processo de compilar, testar e empacotar o artefato. | Summary e Technical Context |
| Build-time | Momento da montagem do artefato. | Project Structure |
| Suíte | Conjunto de testes. | Technical Context e Fases |
| Fixture de integração | Cenário de geração usado nos testes de integração. | Technical Context |
| Teste de contrato | Verificação automatizada que fixa caminho, contagem ou comportamento. | Technical Context |
| Verificação anti-drift | Teste que impede números e textos publicados de ficarem desatualizados. | Riscos e mitigação |
| Binding duplo | Duas formas de ligar a configuração externa: imutável e mutável. | Technical Context |
