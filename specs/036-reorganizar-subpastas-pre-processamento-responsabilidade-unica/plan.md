# Implementation Plan: Reorganização das Subpastas do Procedimento de Inferência por Responsabilidade Única

**Branch**: `036-reorganizar-subpastas-pre-processamento-responsabilidade-unica` | **Date**: 2026-12-21 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/spec.md`

## Summary

Reorganizar o procedimento empacotado (conjunto de instruções lidas pelo agente de código para executar a geração) `src/main/resources/llm-maven-flags-inference/` em subpastas (pastas dentro da pasta principal do procedimento) por categoria de responsabilidade única (cada arquivo ou pasta cuida de um só assunto), com ordem progressiva (sequência que acompanha o fluxo real de uso, do início ao fim) e numerada tanto nas subpastas quanto nos arquivos. A abordagem é estrutural e mecânica: a Fase 1 lê os 54 arquivos atuais e deriva as categorias, os nomes e o mapa de migração; a Fase 2 cria e numera as subpastas; a Fase 3 move, renomeia e renumera os arquivos com transação e rollback (desfazer a operação e restaurar o estado anterior); a Fase 4 atualiza referências cruzadas e o mapa (documento que lista os arquivos do procedimento e fixa a ordem de execução); a Fase 5 atualiza README (documento de apresentação do projeto), testes de contrato (verificações automatizadas que fixam caminho, contagem ou comportamento) e demais verificações; e a Fase 6 prova a integridade final, a não regressão e o conteúdo do JAR (Java ARchive — arquivo empacotado que reúne o artefato e seus recursos) instalado. Os 6 JSON de templates de contrato (objeto JSON — JavaScript Object Notation, formato de texto para dados estruturados — que descreve os dados entregues pelo módulo) mantêm o conteúdo intacto; os textos dos prompts só mudam em caminhos e referências; catálogo de flags (lista completa das opções e regras do procedimento), regras de inferência de negócio (dedução automática de valores a partir do texto da demanda), pós-processador (script que ajusta o projeto depois da geração), comportamento de geração (produção do módulo a partir das flags e do contrato) e constitution (conjunto de princípios do projeto) permanecem inalterados. Nenhuma dependência nova é necessária.

## Technical Context

**Language/Version**: Java 17 no build; JDK 21 (Java Development Kit — kit para desenvolver e executar programas Java) no CI (Continuous Integration — integração contínua, execução automática de build e testes); Groovy 4.0.28 nos scripts; JUnit 4.13.2 nos testes; Maven 3.9.x (ferramenta que compila, testa e empacota projetos Java; versão da constitution: 3.9.16). O `pom.xml` do archetype não fixa versão de compilação; o default do catálogo é `java_version=21` e as fixtures de integração usam 17.

**Primary Dependencies**: Maven Archetype Plugin 3.4.1; archetype-packaging 3.4.1; velocity-engine-core 2.4.1 (escopo de teste); groovy-json 4.0.28 (escopo de teste); groovy-maven-plugin 2.1.1 (Groovy 4.0.28 e groovy-xml); xml-maven-plugin 1.2.1; Spring Boot 4.0.0 (framework que simplifica a criação de aplicações Java) nos módulos gerados. Nenhuma dependência nova prevista.

**Storage**: sistema de arquivos; o procedimento empacotado viaja dentro do JAR; o archetype (molde que gera um projeto de aplicação a partir de um comando) não usa banco de dados.

**Testing**: 48 suítes Groovy (conjuntos de testes) mais 2 helpers em `src/test/archetype-post-generate/`, executadas pelo runner (executor) `src/test/groovy/run-archetype-post-generate-tests.groovy` na fase `test`; 24 fixtures de integração (cenários de geração usados nos testes de integração) em `src/test/resources/projects/`; testes de contrato em `src/test`; CI em três passos: `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"` (contrato do JAR instalado, opcional por propriedade).

**Target Platform**: Windows, Linux e macOS; CI em `windows-latest` com JDK 21 Zulu.

**Project Type**: Maven Archetype (`packaging=maven-archetype`) que gera módulos de API (Application Programming Interface — interface de programação que permite a outros sistemas usar o módulo) Spring Boot. O procedimento fica em `src/main/resources/llm-maven-flags-inference/`, com 54 arquivos (48 Markdown — formato de texto simples com marcações leves — e 6 JSON) em cinco subpastas com 8, 16, 19, 6 e 5 arquivos.

**Performance Goals**: sem meta própria; a mudança é organizacional e linear no número de arquivos afetados (54), sem dependência nova.

**Constraints**: o mapa em `01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md` é inventário único e fonte única da ordem global, com 43 documentos de execução; os 6 JSON de `04-templates-de-contrato` devem manter o conteúdo intacto (nome, número ou posição da pasta podem mudar); a edição dos textos dos prompts se restringe a caminhos e referências; cada subpasta deve denotar uma categoria e cada arquivo uma responsabilidade única; a numeração de subpastas e arquivos é contínua a partir de 01, sem lacunas, com dois dígitos, e igual à ordem real do mapa; falha no meio da movimentação exige rollback completo, sem estado parcial; catálogo de flags, regras de inferência de negócio, pós-processador, comportamento de geração e constitution permanecem inalterados; provar não regressão e validar o JAR instalado com a árvore nova e zero caminhos antigos em uso operacional; specs históricas ficam intactas e fora da busca por caminhos antigos.

**Scale/Scope**: 54 arquivos atuais; a quantidade final de subpastas e os nomes das categorias são derivados na Fase 1 e registrados no mapa; 6 fases; o escopo inclui prompts, mapa, README, testes, verificações automatizadas e o JAR instalado; nenhuma pasta de código-fonte nova, nenhuma dependência nova.

**Paradigma**: HÍBRIDO (scripts Groovy procedurais e templates Java orientados a objetos).

**Fontes**: `.specify/memory/constitution.md`; `specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/plan.md`; `specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/research.md`; `pom.xml`; `.github/workflows/ci.yml`; `README.md`; `src/main/resources/llm-maven-flags-inference/01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md`; `specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/spec.md`.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio / Regra | Aplicação | Status |
|---|---|---|
| I — Modularidade por Chave de Ativação | Nenhuma capacidade opcional é adicionada; o catálogo de flags não muda. | N/A |
| II — Convenção Fixa de Nomenclatura para Artefatos de Extensão | A convenção de numeral de dois dígitos, hífen e nome descritivo é preservada nas subpastas e nos arquivos; nenhum fragmento de build ou template Java é renomeado. | PASS |
| III — Pacote por Funcionalidade no Código Gerado | Nenhum template Java é criado, movido ou alterado. | N/A |
| IV — Binding Duplo de Configuração Externalizada | Nenhuma classe de binding ou configuração de propriedades é alterada. | N/A |
| V — Credenciais Nunca Entram no Repositório | Nenhum segredo é criado, lido ou exposto; a mudança manipula apenas arquivos do procedimento e documentação. | PASS |
| VI — Validar Antes de Culpar o Código | A validação reinstala o JAR com construção limpa (`mvn -B clean install "-Darchetype.test.skip=true"`) antes de concluir que a mudança não teve efeito. | PASS |
| Technology Stack & Constraints | Java 17/JDK 21, Maven 3.9.x, Spring Boot 4.0.0, Jakarta Validation, JUnit 4.13.2 e runner Groovy 4.0.28 permanecem; nenhuma dependência ou tecnologia nova. | PASS |
| Governance | A constitution não é alterada; nenhuma emenda necessária. | PASS |

Nenhuma violação; o `Complexity Tracking` fica vazio.

Reavaliação pós-design: o desenho não cria pasta de código, dependência ou alteração de comportamento fora do procedimento empacotado; os contratos apenas formalizam a organização, o mapa e a verificação. A Constitution Check permanece sem violações.

## Project Structure

### Documentation (this feature)

```text
specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica/
├── plan.md              # Este arquivo
├── research.md          # Fase 0 — decisões técnicas
├── data-model.md        # Fase 1 — entidades e regras
├── quickstart.md        # Fase 1 — guia de validação
├── contracts/
│   ├── procedure-layout-contract.md   # layout, categorias, numeração e rollback
│   ├── mapping-and-map-contract.md    # inventário, mapa, referências e textos permitidos
│   └── verification-contract.md       # testes, JAR, não regressão e trajeto de busca
├── checklists/
│   └── requirements.md
├── _gen/
│   ├── speckit-gen-specify.md
│   └── speckit-gen-plan.md
└── tasks.md             # Saída da fase seguinte (/speckit.tasks — não criado aqui)
```

### Source Code (repository root)

```text
src/main/resources/llm-maven-flags-inference/
├── 01-inicializacao/                          # 8 arquivos atuais; prompts e mapa
├── 02-procedimento-do-agente/                 # 16 arquivos atuais; prompts de agente e módulos
├── 03-regras-de-formacao-do-contrato/         # 19 arquivos atuais; prompts de contrato
├── 04-templates-de-contrato/                  # 6 JSON atuais; conteúdo intacto
└── 05-referencias-normativas-do-procedimento/ # 5 referências atuais

src/test/
├── groovy/run-archetype-post-generate-tests.groovy
└── archetype-post-generate/                   # suítes de contrato que fixam caminhos e contagens

README.md                                      # contagens e estrutura do procedimento
```

As subpastas finais e seus nomes são derivados na Fase 1 conforme `contracts/procedure-layout-contract.md`; a árvore acima mostra apenas o estado atual. A raiz `src/main/resources/llm-maven-flags-inference/` e o arquivo do mapa permanecem no procedimento, mudando de caminho quando a categoria exigir.

**Structure Decision**: reutiliza a estrutura existente do procedimento em `src/main/resources/llm-maven-flags-inference/`. Não há criação de módulo de código, dependência ou alteração em `src/main/groovy/ArchetypePostGenerateComposer.groovy`, nos fragmentos `META-INF/archetype_post_generate_*`, nos templates `archetype-resources/` ou no catálogo de flags. A mudança física ocorre dentro da pasta do procedimento; mapa, README e suítes de contrato são atualizados no mesmo movimento; os 6 JSON de `04-templates-de-contrato/` não têm conteúdo editado.

## Faseamento

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Inventário e categorização das subpastas e arquivos | US1 | P1 | — | Não informado |
| Fase 2 | Nova estrutura de subpastas em ordem progressiva | US2 | P2 | Fase 1 | Não informado |
| Fase 3 | Redistribuição e renumeração dos arquivos | US3 | P3 | Fase 1, Fase 2 | Não informado |
| Fase 4 | Atualização de referências cruzadas e do mapa | US4 | P4 | Fase 1, Fase 2, Fase 3 | Não informado |
| Fase 5 | Atualização de README, testes e verificações automatizadas | US5 | P5 | Fase 4 | Atualizar testes de contrato e verificações automatizadas existentes |
| Fase 6 | Verificação final de integridade e não regressão | US6 | P6 | Fases 1 a 5 | Executar verificações automatizadas e comparar geração antes/depois |

## Plano técnico por fase

### Fase 1 — Inventário e categorização das subpastas e arquivos (P1, MVP)

- **Objetivo**: ler as cinco subpastas e os 54 arquivos e produzir o inventário categorizado com o destino de cada arquivo e a lista ordenada de categorias.
- **Entra**: os 54 arquivos atuais (48 Markdown e 6 JSON), com a distribuição 8/16/19/6/5; o mapa atual; o `04-templates-de-contrato/` com 6 JSON.
- **Mudança**: para cada arquivo, registrar caminho atual, assunto único, categoria proposta, novo nome e nova numeração (formato de `contracts/procedure-layout-contract.md`); identificar referências normativas compartilhadas (destino em subpasta comum) e exclusivas (destino na categoria); identificar arquivos de apoio usados exclusivamente por prompts de uma categoria, como o exemplo de gerenciamento de módulos; marcar os 6 JSON de `04-templates-de-contrato/` como conteúdo intacto e não como prompts; ordenar as categorias pela sequência real do fluxo. Nenhum arquivo é movido nesta fase. O inventário pode ser registrado em documento de trabalho da feature (por exemplo, `research.md` ou artefato de categorização indicado nas tarefas), sem tocar em `llm-maven-flags-inference/`.
- **Data model**: `Categoria`, `Subpasta`, `ArquivoDeProcedimento`, `InventarioCategorizado` (ver `data-model.md`).
- **Contracts**: `contracts/procedure-layout-contract.md` e `contracts/mapping-and-map-contract.md`.
- **Validação**: conferir que os 54 arquivos aparecem exatamente uma vez; que cada arquivo tem uma única categoria; que as referências compartilhadas e os arquivos de apoio têm regra de destino explícita; que os 6 JSON estão marcados como intactos; e que a ordem das categorias segue o fluxo. Prova: FR-001, FR-002, FR-003, FR-005, FR-006, FR-007, FR-008, FR-009; SC-001, SC-002, SC-004.

### Fase 2 — Nova estrutura de subpastas em ordem progressiva (P2)

- **Objetivo**: criar e renomear/renumerar as subpastas das categorias derivadas na Fase 1 na ordem progressiva do fluxo.
- **Entra**: o inventário categorizado e a lista ordenada de categorias da Fase 1.
- **Mudança**: criar as subpastas das categorias; aplicar prefixo de dois dígitos contínuo a partir de 01, sem lacunas (exemplo: `01-...`, `02-...`), com nome descritivo em minúsculas e hífens; renomear ou renumerar subpastas existentes quando necessário; preservar o conteúdo dos 6 JSON da pasta de templates de contrato, que pode ter nome ou número ajustado; não mover arquivos de prompt ainda.
- **Data model**: `Categoria` e `Subpasta` consolidados (ver `data-model.md`).
- **Contracts**: `contracts/procedure-layout-contract.md`.
- **Validação**: conferir que cada categoria tem exatamente uma subpasta; que a numeração é contínua, de dois dígitos e sem lacunas; que a ordem das subpastas corresponde ao fluxo real; que os nomes não colidem; e que o hash do conteúdo dos 6 JSON é idêntico ao estado anterior. Prova: FR-001, FR-002, FR-003, FR-004, FR-007; SC-002, SC-003, SC-007.

### Fase 3 — Redistribuição e renumeração dos arquivos (P3)

- **Objetivo**: mover, renomear e renumerar todos os arquivos para as subpastas das suas categorias, com rollback completo em qualquer falha.
- **Entra**: inventário aprovado da Fase 1 e subpastas criadas na Fase 2.
- **Mudança**: mover cada prompt, referência e arquivo de apoio para a subpasta da sua categoria; renomear e renumerar conforme o inventário, com numeração contínua de dois dígitos a partir de 01 dentro de cada subpasta; colocar referências normativas compartilhadas na subpasta comum e referências/arquivos de apoio exclusivos na subpasta da categoria; manter o conteúdo dos 6 JSON de templates de contrato; remover as subpastas antigas vazias, sem criar cópia de compatibilidade; validar colisões de nome antes de mover e registrar a transação (origem, destino, hashes, estado) para rollback completo em caso de qualquer erro, inclusive em sistema de arquivos insensível a maiúsculas e minúsculas.
- **Data model**: `ArquivoDeProcedimento`, `Movimentacao` e `TransacaoDeMovimentacao` (ver `data-model.md`).
- **Contracts**: `contracts/procedure-layout-contract.md` e `contracts/mapping-and-map-contract.md`.
- **Validação**: conferir 100% dos arquivos na subpasta da categoria; nenhum prompt fora da categoria; numeração progressiva sem lacunas e sem duplicidade; nenhum arquivo antigo remanescente; conteúdo dos 6 JSON idêntico ao original; e árvore restaurada em falha simulada. Prova: FR-001, FR-003, FR-004, FR-005, FR-006, FR-007, FR-008, FR-016, FR-021; SC-001, SC-003, SC-004, SC-007, SC-012, SC-013.

### Fase 4 — Atualização de referências cruzadas e do mapa (P4)

- **Objetivo**: atualizar todas as referências cruzadas dos prompts, as referências normativas, as mensagens de parada e o mapa para os caminhos, nomes, números e ordem novos.
- **Entra**: árvore reorganizada da Fase 3 e mapa de migração antigo → novo da Fase 1.
- **Mudança**: substituir caminhos antigos pelos novos em todos os prompts, referências normativas e mensagens de parada, apenas no token de caminho/referência; reescrever o mapa com a lista completa dos 54 arquivos, cada um uma única vez, na ordem real de uso; atualizar contagens e distribuição por subpasta; manter o mapa como fonte única do inventário e da ordem global; não editar regras, termos ou textos normativos.
- **Data model**: `Mapa`, `Referencia` e `InventarioCategorizado` finalizados (ver `data-model.md`).
- **Contracts**: `contracts/mapping-and-map-contract.md` e `contracts/verification-contract.md`.
- **Validação**: conferir 0 referência cruzada apontando para caminho inexistente; mapa com todos os arquivos uma única vez e ordem igual ao fluxo; contagem e distribuição iguais à árvore; e diff textual dos prompts mostrando somente tokens de caminho/referência alterados. Prova: FR-009, FR-010, FR-011, FR-012, FR-020; SC-005, SC-006, SC-010.

### Fase 5 — Atualização de README, testes e verificações automatizadas (P5)

- **Objetivo**: alinhar README, testes de contrato e verificações automatizadas que fixam caminho, contagem, listagem, sequência ou distribuição à nova árvore.
- **Entra**: árvore da Fase 3, mapa e referências atualizados na Fase 4, e o levantamento das suítes que fixam caminhos/contagens do procedimento.
- **Mudança**: atualizar no README as contagens e a estrutura publicadas do procedimento; atualizar as suítes de contrato e verificações que citam caminhos antigos, contagens, listas de arquivos obrigatórios, sequência global ou referências cruzadas (por exemplo, `BuildArtifactsTest`, `PathRenameContractTest`, `HardStopContractTest`, `ProcedureContractTest`, `ProcedureEntryRenameContractTest`, `CatalogSyncContractTest`, `ContractRuleRenameContractTest`, `ContractTemplateRenameContractTest`, `DestinationContractTest`, `FileRenameContractTest`, `ReadmeConsistencyTest` e demais suítes afetadas que o levantamento identificar); atualizar as listas internas de integridade do procedimento; preservar catálogo de flags e regras de negócio.
- **Data model**: `Verificacao` e `EvidenciaNaoRegressao` (ver `data-model.md`).
- **Contracts**: `contracts/verification-contract.md`.
- **Validação**: executar `mvn -B clean test` e conferir todas as suítes verdes; conferir que README e testes não citam caminhos antigos em uso operacional (exceto registros de migração desta spec); conferir que contagens e distribuição publicadas coincidem com a árvore real; conferir que o catálogo de flags permanece inalterado. Prova: FR-013, FR-014, FR-018, FR-020; SC-006, SC-007, SC-008, SC-010.

### Fase 6 — Verificação final de integridade e não regressão (P6)

- **Objetivo**: provar que a reorganização preserva conteúdo normativo, progressividade, determinismo e resultado equivalente de geração, inclusive no JAR instalado.
- **Entra**: árvore final, mapa, README, testes e verificações atualizados das Fases 1 a 5.
- **Mudança**: nenhuma alteração de escopo; executar a verificação final: reler a árvore conferindo progressividade de subpastas e arquivos; confirmar os 6 JSON de templates de contrato idênticos ao original; buscar caminhos antigos no trajeto operacional (prompts, mapa, README e testes), excluindo specs históricas, registros de migração e saídas geradas; executar as verificações automatizadas; reinstalar o JAR com `mvn -B clean install "-Darchetype.test.skip=true"`; conferir o JAR instalado (árvore nova presente e zero caminhos antigos em uso operacional), inclusive com `mvn -B test "-Deda.verify.installed.jar=true"`; comparar o resultado de geração para a mesma spec e as mesmas flags antes e depois; confirmar que catálogo, regras de negócio, pós-processador e constitution não foram alterados.
- **Data model**: `Verificacao` e `EvidenciaNaoRegressao`.
- **Contracts**: `contracts/verification-contract.md`.
- **Validação**: todas as verificações automatizadas passando; 0 caminho antigo operacional; 0 divergência de geração para a mesma entrada; 0 alteração nos 6 JSON de templates de contrato; ordem de subpastas e arquivos claramente progressiva; JAR instalado conforme `contracts/verification-contract.md`. Prova: FR-014, FR-015, FR-017, FR-018, FR-019, FR-020, FR-022; SC-003, SC-007, SC-008, SC-009, SC-010, SC-011, SC-014.

## Riscos e mitigação

| Risco | Impacto | Mitigação |
|---|---|---|
| Categoria ambígua entre dois assuntos | Arquivo no destino errado | Critério de assunto único por arquivo; inventário revisado na Fase 1; regra de referências compartilhadas versus exclusivas em `procedure-layout-contract.md` |
| Colisão de nomes ou diferença de maiúsculas/minúsculas no Windows | Sobrescrita ou falha parcial | Validar unicidade de destino antes de mover; transação com rollback completo; nenhuma cópia de compatibilidade |
| Numeração com lacuna ou número fora de dois dígitos | Ordem progressiva quebrada | Regra contínua 01..N e conferência por regex na Fase 2/3 e na Fase 6 |
| Referência cruzada quebrada após renomear/renumerar | Agente lê caminho inexistente | Substituição por token exato do mapa de migração; busca de caminho antigo e 0 referência quebrada na Fase 4 |
| Template JSON editado por engano | Contrato de exemplo alterado | Marcar 6 JSON como conteúdo intacto; validar 6 hashes antes e depois; pasta pode mudar de nome/número sem editar conteúdo |
| Texto normativo alterado além de caminhos/referências | Regra de negócio muda sem intenção | Diff restrito a tokens de caminho/referência; revisão por prompt e contrato de texto permitido |
| Contagens fixas em testes e README quebram o build | CI vermelho | Atualizar todas as suítes e o README na Fase 5; rodar `mvn -B clean test` e conferir contagens |
| JAR antigo em cache mascara a validação | Falso diagnóstico | Construção limpa e reinstalação antes da checagem do JAR instalado (Princípio VI) |
| Rollback incompleto em falha de movimentação | Árvore parcialmente alterada | Transação com journal e validação de colisões; simular falha e conferir restauração idêntica |
| Specs históricas ou saídas geradas geram falso positivo na busca | Busca de caminho antigo inflada | Excluir specs históricas, registros de migração, `graphify-out/` e `target/` do trajeto de busca |
| Gradiente de leitura piorar após a nova ordem | Agente executa fora de sequência | Ordem das categorias e dos arquivos derivada do fluxo real na Fase 1 e conferida no mapa na Fase 4 |

## Validação

- **Inventário e categorização**: conferir 54 arquivos (48 Markdown e 6 JSON) com uma única categoria cada; distribuição inicial 8/16/19/6/5 registrada.
- **Estrutura e numeração**: conferir subpastas e arquivos com dois dígitos contínuos a partir de 01, sem lacunas nem nomes duplicados; cada subpasta com uma única categoria.
- **Conteúdo preservado**: comparar hashes dos 6 JSON de templates de contrato antes e depois; conferir que os prompts só mudaram em caminhos e referências.
- **Mapa e referências**: conferir mapa com todos os arquivos uma única vez, ordem real, contagem e distribuição iguais à árvore; 0 referência para caminho inexistente; 0 caminho antigo em uso operacional.
- **Suítes e README**: `mvn -B clean test` verde; `ReadmeConsistencyTest` e demais suítes de contrato atualizadas; contagens publicadas iguais às da árvore.
- **JAR instalado**: `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B test "-Deda.verify.installed.jar=true"`; conferir no JAR a árvore nova e 0 caminho antigo operacional.
- **Não regressão**: executar os cenários de geração existentes com a mesma spec e as mesmas flags antes e depois e comparar estrutura de pastas, contrato materializado e linha de comando; resultado equivalente.
- **Rollback**: simular colisão/falha no meio da movimentação conforme `contracts/verification-contract.md` e conferir árvore idêntica à anterior, sem estado parcial.

## Complexity Tracking

Nenhuma violação da constitution; nada a justificar.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Procedimento empacotado | Conjunto de instruções lidas pelo agente de código para executar a geração. | Summary e Technical Context |
| Subpasta | Pasta dentro da pasta principal do procedimento. | Summary e Plano técnico por fase |
| Responsabilidade única | Cada arquivo ou pasta cuida de um só assunto. | Summary |
| Ordem progressiva | Sequência que acompanha o fluxo real de uso, do início ao fim. | Summary e Faseamento |
| Categoria | Assunto único que agrupa arquivos de mesma responsabilidade. | Fase 1 e Plano técnico por fase |
| Inferência | Dedução automática de valores a partir do texto da demanda. | Summary e Technical Context |
| Flag | Opções que ligam ou desligam capacidades do módulo gerado. | Summary e Technical Context |
| Contrato | Objeto JSON que descreve os dados entregues pelo módulo. | Summary e Fase 1 |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Summary e Technical Context |
| Markdown | Formato de texto simples com marcações leves. | Technical Context |
| Mapa | Documento que lista os arquivos do procedimento e fixa a ordem de execução. | Summary e Plano técnico por fase |
| README | Documento de apresentação do projeto. | Summary e Fase 5 |
| Teste de contrato | Verificação automatizada que fixa caminho, contagem ou comportamento. | Summary e Fase 5 |
| Verificação automatizada | Verificação que fixa caminho, contagem ou comportamento. | Summary e Fase 5 |
| JUnit | Biblioteca de testes automatizados para Java. | Technical Context |
| JAR | Java ARchive; arquivo empacotado que reúne o artefato e seus recursos. | Summary e Fase 6 |
| Maven | Ferramenta que compila, testa e empacota projetos Java. | Technical Context |
| Maven Archetype Plugin | Plugin que executa a geração, o empacotamento e os testes de integração do archetype. | Technical Context |
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Technical Context |
| Velocity | Motor de templates que substitui `$` e `#` por valores na geração. | Technical Context |
| XML | Extensible Markup Language; formato de texto com marcações para dados estruturados. | Technical Context |
| XSLT | Extensible Stylesheet Language Transformations; linguagem para transformar XML. | Technical Context |
| Groovy | Linguagem de script que roda na máquina virtual Java. | Technical Context |
| Java | Linguagem de programação usada pelo build e pelos projetos gerados. | Technical Context |
| JDK | Java Development Kit; kit para desenvolver e executar programas Java. | Technical Context |
| CI | Continuous Integration; integração contínua, execução automática de build e testes. | Technical Context |
| Spring Boot | Framework que simplifica a criação de aplicações Java. | Technical Context |
| API | Application Programming Interface; interface de programação que permite a outros sistemas usar o módulo. | Technical Context |
| LLM | Modelo de linguagem; programa que interpreta texto e gera respostas. | Technical Context |
| Constitution | Conjunto de princípios do projeto. | Constitution Check e Summary |
| Pós-processador | Script que ajusta o projeto depois da geração. | Summary e Technical Context |
| Catálogo de flags | Lista completa das opções e regras do procedimento. | Summary e Technical Context |
| Geração | Produção do módulo a partir das flags e do contrato. | Summary |
| Rollback | Ato de desfazer a operação e restaurar o estado anterior. | Summary e Fase 3 |
| Suíte de teste | Conjunto de testes executados juntos. | Technical Context |
| Fixture de integração | Cenário de geração usado nos testes de integração. | Technical Context |
| Paradigma híbrido | Mistura de scripts procedurais em Groovy e classes Java orientadas a objetos. | Technical Context |
| Fase | Etapa fechada da entrega, com resultado próprio. | Faseamento e Plano técnico por fase |
| User story | Descrição curta de uma necessidade do usuário. | Faseamento |
| Prioridade | Importância relativa de uma fase ou história. | Faseamento |
| Lacuna | Informação que falta e precisa ser esclarecida. | Fase 1 e research.md |
| Inventário | Lista completa e ordenada dos arquivos do procedimento. | Fase 1 e data-model.md |
| plan.md | Documento do plano técnico da feature. | Documentação da feature |
| research.md | Documento de pesquisa e decisões técnicas da feature. | Documentação da feature |
| data-model.md | Documento com o modelo de dados da feature. | Documentação da feature |
| quickstart.md | Guia rápido de validação da feature. | Documentação da feature |
| Constitution Check | Checagem das regras da constitution contra o plano. | Constitution Check |
| Complexity Tracking | Registro de complexidade adicionada e sua justificativa. | Complexity Tracking |
