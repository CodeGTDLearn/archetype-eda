# Implementation Plan: Fragmentação dos Prompts de Inferência em Arquivos de Responsabilidade Única

**Branch**: `034-fragmentar-prompts-inferencia-responsabilidade-unica` | **Date**: 2026-12-18 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/spec.md`

## Summary

Fragmentar os 24 prompts (textos de instrução que o agente lê e executa) do procedimento empacotado em prompts de responsabilidade única, com o nome anunciando o assunto e a numeração seguindo a ordem real de uso. A abordagem é nominal e estrutural: cada prompt que hoje decide dois ou mais assuntos é dividido em prompts menores, o mapa é reescrito com o inventário e a ordem novos, e as três suítes de contrato que fixam contagem e caminhos são atualizadas no mesmo movimento. As cinco subpastas permanecem, os seis modelos de contrato em JSON ficam intactos e a geração continua determinística: a prova de não regressão são os cenários de geração já existentes. A estimativa de destino é 46 prompts (de 24) e 52 arquivos no procedimento (de 30); a contagem final é confirmada na Fase 5.

## Technical Context

**Language/Version**: Java 17 no build; JDK 21 no CI; Groovy 4.0.28 nos scripts; JUnit 4.13.2 nos testes.

**Primary Dependencies**: `velocity-engine-core` 2.4.1; `groovy-json` 4.0.28; `archetype-packaging` 3.4.1; `groovy-maven-plugin` 2.1.1; `xml-maven-plugin` 1.2.1; `spring-boot-starter-parent` 4.0.0 nos módulos gerados. Nenhuma dependência nova.

**Storage**: sistema de arquivos; o archetype não usa banco de dados.

**Testing**: suítes Groovy na fase `test` via `run-archetype-post-generate-tests.groovy`; fixtures de integração na fase `integration-test`; três suítes de contrato fixam contagem e caminhos: `BuildArtifactsTest`, `PathRenameContractTest` e `HardStopContractTest`.

**Target Platform**: Windows, Linux e macOS; CI em `windows-latest` com JDK 21.

**Project Type**: Maven Archetype (`packaging=maven-archetype`) que gera módulos de API Spring Boot.

**Performance Goals**: sem meta própria; a fragmentação é linear no número de prompts afetados.

**Constraints**: manter as cinco subpastas; não criar subpastas por núcleo; aplicar SoC (separação de responsabilidades: cada parte cuida de um assunto só), com um assunto por prompt e as flags do mesmo tema juntas; renumerar todos os prompts pela ordem real de uso; preservar catálogo de flags, catálogo de paradas, vocabulário controlado, políticas, determinismo e proibições; não adicionar dependências; atualizar as verificações de contagem e caminho; provar não regressão pelos cenários de geração existentes; modelos de contrato em JSON fora da fragmentação.

**Scale/Scope**: 30 arquivos hoje (24 Markdown e 6 JSON) em cinco subpastas, distribuição 2/8/10/6/4; destino estimado 46 prompts e 52 arquivos; cinco fases.

**Fontes**: `pom.xml`, `.github/workflows/ci.yml`, `.specify/memory/constitution.md`, `README.md`, `specs/030-simplificar-filenames-em-llm-maven-flags/plan.md`, `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md`.

**Paradigma**: PROCEDURAL.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio | Aplicação | Status |
|---|---|---|
| P1 — Identidade do gerador | A entrega reorganiza prompts do procedimento; o produto continua gerando módulos de API. | PASS |
| P2 — Precedência da constitution | Nenhuma regra do projeto é contrariada; a constitution segue acima da spec e do plano. | PASS |
| P3 — Fronteira de estilo e workflow | O plano não fixa estilo de código nem processo humano. | PASS |
| P4 — Entrega sem defeito conhecido | Build e suítes precisam ficar verdes ao fim de cada fase. | PASS |
| P5 — Modularidade por flag | Nenhuma flag nova; o catálogo não muda. | N/A |
| P6 — Nomenclatura fixa de artefatos de extensão | Os prompts não são artefatos de build (fragmentos, pós-processador, snippets); a convenção de numeral e hífen é preservada. | N/A |
| P7 — Código gerado por funcionalidade | Nenhum template Java é criado ou movido. | N/A |
| P8 — Reinstalação limpa antes de diagnosticar | A validação reinstala o JAR antes de concluir que a mudança não teve efeito. | PASS |
| P9 — Testes de contrato e regressão | As três suítes de contrato são atualizadas junto; nenhuma trava é removida sem substituta. | PASS |
| P10 — Credenciais fora do repositório | Nenhum segredo é criado, lido ou exposto. | PASS |
| P11 — Dado mínimo e binding duplo | Os modelos de contrato em JSON não mudam. | N/A |
| P12 — Desempenho só com prova | Nenhuma meta de desempenho é declarada. | N/A |
| P13 — Faseamento declarado | Cinco fases nomeadas, cada uma implementável e testável isoladamente; Fase 1 é o MVP. | PASS |
| P14 — Revisão e documentação | Spec, plano, tarefas e checklist coerentes; entrega por pull request. | PASS |
| P15 — Dependências justificadas | Nenhuma dependência nova. | PASS |
| P16 — Ambientes com as mesmas regras | O mesmo comando de build e suíte vale em local e CI. | PASS |
| P17 — Governança de emenda | Nenhuma emenda à constitution é necessária. | N/A |
| P18 — Versão semver | A constitution não é alterada. | N/A |

Nenhuma violação; o Complexity Tracking fica vazio.

Reavaliação pós-design: o desenho não criou pasta nova, dependência nova nem código gerado; os contratos de prompt, mapa e fragmentação apenas formalizam regras que já existiam. A Constitution Check permanece sem violações.

## Project Structure

### Documentation (this feature)

```text
specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/
├── plan.md              # Este arquivo
├── research.md          # Fase 0
├── data-model.md        # Fase 1
├── quickstart.md        # Fase 1
├── contracts/
│   ├── prompt-file-contract.md
│   ├── map-contract.md
│   └── fragmentation-contract.md
├── checklists/
│   └── requirements.md
└── _gen/
    ├── speckit-gen-specify.md
    └── speckit-gen-plan.md
```

### Source Code (repository root)

```text
src/main/resources/llm-maven-flags-inference/
├── 01-inicializacao/                     # 2 → 7 prompts (entrada, app name, pacote, use case, contrato, destino, mapa)
├── 02-procedimento-do-agente/            # 8 → 16 prompts
├── 03-regras-de-formacao-do-contrato/    # 10 → 19 prompts
├── 04-templates-de-contrato/             # 6 JSON — intocados
└── 05-referencias-normativas-do-procedimento/  # 4 → 4 prompts

src/test/
├── groovy/run-archetype-post-generate-tests.groovy
└── archetype-post-generate/              # suítes de contrato a atualizar
```

**Structure Decision**: reutiliza a estrutura existente do procedimento em `src/main/resources/llm-maven-flags-inference/`, com as cinco subpastas mantidas e sem pasta nova por núcleo. A fragmentação acontece dentro de cada subpasta; apenas o mapa, os prompts e as suítes de contrato mudam.

## Faseamento

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Contrato fragmentado | US1 | P1 | — | Atualizar as verificações de contagem e caminho afetadas; reexecutar os cenários de geração existentes |
| Fase 2 | Tipo de módulo, application name e pacote base fragmentados | US2 | P2 | — | Atualizar as verificações de contagem e caminho afetadas; reexecutar os cenários de geração existentes |
| Fase 3 | Use case fragmentado | US3 | P3 | — | Atualizar as verificações de contagem e caminho afetadas; reexecutar os cenários de geração existentes |
| Fase 4 | Demais arquivos fragmentados | US4 | P4 | — | Atualizar as verificações de contagem e caminho afetadas; reexecutar os cenários de geração existentes |
| Fase 5 | Inventário, ordem real e testes de contrato | US5 | P5 | Fase 1, Fase 2, Fase 3, Fase 4 | Executar as verificações automatizadas do projeto e os cenários de geração existentes |

## Plano técnico por fase

### Fase 1 — Contrato fragmentado (P1, MVP)

- **Objetivo**: dividir os dez prompts de `03-regras-de-formacao-do-contrato/` em prompts de responsabilidade única.
- **Entra**: `01-classificar-chaves-em-flags-e-atributos`; `02-resolver-nome-e-pacote-da-entidade`; `03-extrair-normalizar-e-serializar-atributos`; `04-resolver-tipos-enums-e-imports`; `05-derivar-pojos-de-objetos-aninhados`; `06-serializar-tipos-enums-e-imports-em-flags`; `07-selecionar-valor-final-por-precedencia`; `08-validar-flags-contra-regras-do-catalogo`; `09-materializar-contrato-e-emitir-caminho`; `10-relatar-proveniencia-e-fontes-descartadas`.
- **Mudança**: 10 → 19 prompts. Divisões previstas: `02` em nome e pacote da entidade; `03` em extrair, normalizar e serializar atributos; `04` em tipos, enums e imports; `06` em tipos, enums e imports em flags; `09` em materializar contrato e emitir caminho; `10` em proveniência e fontes descartadas. Ficam inteiros: `01`, `05`, `07`, `08`.
- **Data model**: entidade `Prompt` ganha o campo `assunto` único; `Contrato` mantém as regras de precedência e validação.
- **Contracts**: `prompt-file-contract.md` aplicado a cada prompt novo; `fragmentation-contract.md` como critério de divisão.
- **Validação**: leitura de título e corpo de cada prompt; mapa atualizado para a subpasta; suítes de contagem e caminho atualizadas; cenários de geração reexecutados.

### Fase 2 — Tipo de módulo, application name e pacote base (P2)

- **Objetivo**: separar as decisões de identidade do módulo.
- **Entra**: `01-inicializacao/00-validacao-da-entrada-e-destino.md` (partes de identidade e destino); `02-procedimento-do-agente/03-resolver-modulo-pai-destino-e-sandbox.md`; `02-procedimento-do-agente/04-preparar-coordenadas-e-parametros-nativos.md`.
- **Mudança**: 3 → 9 prompts. `04` se divide em pacote base, application name, destino da geração e tipo de módulo; `03` se divide em domain-root, domain-child com destino e verificação de sandbox; a parte de identidade de `00` vira application name e pacote base próprios.
- **Data model**: `Núcleo` de identidade passa a ter quatro donos: tipo de módulo, application name, pacote base e destino.
- **Contracts**: cada decisão com um único arquivo dono; nenhuma regra duplicada entre eles.
- **Validação**: alterar só um dos três valores numa spec de teste e provar que os outros dois não mudam; mensagens de parada apontando para o arquivo dono.

### Fase 3 — Use case fragmentado (P3)

- **Objetivo**: isolar o uso do caso de uso.
- **Entra**: a parte de use case de `01-inicializacao/00-validacao-da-entrada-e-destino.md`.
- **Mudança**: a parte de use case de `00` vira 1 prompt próprio, com o assunto isolado; a menção de use case em `02-procedimento-do-agente/01-definir-papel-e-restricoes-do-agente.md` é citação de passagem e não conta como segunda responsabilidade (FR-015).
- **Data model**: `Prompt` de use case com assunto único e rastreável a um só arquivo.
- **Validação**: trocar apenas o texto do use case e conferir que contrato, identidade e destino não mudam.

### Fase 4 — Demais arquivos fragmentados (P4)

- **Objetivo**: aplicar a regra ao restante do procedimento.
- **Entra**: `02-procedimento-do-agente/01`, `02`, `05`, `06`, `07`, `08`; `01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md`; os três assuntos restantes de `01-inicializacao/00` (validação de entrada, contrato de entrada, destino); os quatro arquivos de `05-referencias-normativas-do-procedimento/`.
- **Mudança**: 11 → 17 prompts. `05` (montar comando) se divide em template e checklist; `07` (verificar) se divide em verificação e falha/compilação; `08` (entregáveis e relatório) se divide em classificação e relatório; os três assuntos restantes de `00` viram prompts próprios. As referências normativas permanecem inteiras, porque catálogo e vocabulário são assuntos únicos.
- **Data model**: nenhum campo novo; a lista de prompts fechada nesta fase.
- **Validação**: nenhum prompt com dois assuntos; conteúdo normativo preservado; nenhuma referência cruzada apontando para arquivo inexistente.

### Fase 5 — Inventário, ordem real e testes de contrato (P5)

- **Objetivo**: consolidar inventário, ordem e verificação automatizada.
- **Entra**: o mapa, as referências cruzadas, as mensagens de parada, os prompts e as três suítes de contrato.
- **Mudança**: mapa reescrito com 46 prompts e 52 arquivos, na ordem real de uso; numeração 01..N por pasta; suítes atualizadas para a contagem e os caminhos novos; mensagens de parada ajustadas.
- **Data model**: `Mapa` e `Inventário` fechados com a contagem final.
- **Validação**: mapa × pastas sem sobra nem falta; suítes verdes; JAR reinstalado sem rodar fixtures; cenários de geração comparados antes e depois.

## Riscos e mitigação

| Risco | Impacto | Mitigação |
|---|---|---|
| Fragmentação excessiva produzir prompts triviais | Leitura em sequência piora | Agrupar por assunto coeso; uma flag isolada não vira prompt (FR-019) |
| Renumeração quebrar referências cruzadas | Paradas e mapa apontam para caminho inexistente | Atualizar mapa, referências e mensagens na mesma fase; conferência por busca de caminho antigo |
| Contagem fixa nas suítes quebrar o build | CI vermelho | Atualizar as três suítes na mesma fase da mudança (FR-013) |
| Perda de conteúdo normativo na divisão | Regra desaparece sem aviso | Comparar corpo do prompt original com os novos antes de remover o antigo |
| Modelos JSON entrarem por engano | Escopo cresce sem necessidade | FR-017 e `fragmentation-contract.md` excluem JSON explicitamente |
| Resultado da inferência mudar | Regressão silenciosa | Prova pelos cenários existentes (FR-021) antes de fechar cada fase |

## Validação

- **Contagem e inventário**: listar as pastas e comparar com o mapa; conferir 46 prompts e 52 arquivos na Fase 5.
- **Assunto único**: ler título e corpo de cada prompt; um assunto por arquivo, sem regra de outro núcleo duplicada.
- **Ordem real**: seguir o mapa e conferir que a sequência corresponde ao uso do agente.
- **Referências**: buscar caminhos antigos em prompts, mensagens e suítes; nenhum resultado.
- **Suítes**: `mvn clean test` verde; as três suítes de contrato com os valores novos.
- **Artefato**: `mvn clean install -Darchetype.test.skip=true` e reexecução dos cenários de geração, comparando o resultado com o de antes da fragmentação.

## Complexity Tracking

Nenhuma violação da constitution; nada a justificar.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Prompt | Texto de instrução que o agente lê e executa. | Summary |
| Procedimento empacotado | Conjunto de instruções guardado dentro do JAR e lido pelo agente. | Summary |
| JAR | Arquivo compactado que reúne o artefato e seus recursos. | Validação |
| Núcleo | Assunto central da inferência, como contrato ou tipo de módulo. | Plano técnico por fase |
| Mapa | Documento que lista os arquivos do procedimento e fixa a ordem de execução. | Fase 5 |
| Archetype | Molde que gera um projeto a partir de um comando. | Technical Context |
| Fixture | Projeto de teste gerado para provar o molde. | Technical Context |
| Suíte de contrato | Verificação automática que fixa um caminho ou uma contagem esperada. | Validação |
| Determinismo | Propriedade em que a mesma entrada produz a mesma saída. | Summary |
| Assunto coeso | Tema único de um prompt, com as flags do mesmo tema juntas. | Constraints |
| SoC | Separação de responsabilidades: cada parte cuida de um assunto só. | Constraints |
| Fase | Fatia da feature que pode ser entregue sozinha. | Faseamento |
| User story | História de usuário que descreve a fase em linguagem de uso. | Faseamento |
| MVP | Menor fatia que já entrega valor de ponta a ponta. | Plano técnico por fase |
