# Implementation Plan: Remover o Redirect Legado do Procedimento Empacotado

**Branch**: `016-remove-legacy-redirect` | **Date**: 2026-11-30 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/016-remove-legacy-redirect/spec.md`

**Note**: Este plano foi criado do zero porque `plan.md` não existia.

## Summary

A feature remove o redirect legado (arquivo-ponte mantido no caminho antigo só para apontar para o destino novo) que hoje mantém viva a raiz legada (caminho antigo `utils/` que deixou de ser a raiz do procedimento). O trabalho tem três fases: (1) apagar o arquivo e as pastas vazias e converter as quatro suítes de verificação (scripts de checagem automática que falham o build quando uma regra é violada) para a postura de ausência; (2) purgar as referências textuais residuais ao redirect nas quatro suítes, preservando as guardas anti-drift (guardas automáticas que impedem o retorno de nomes ou caminhos antigos); (3) provar a ausência no JAR instalado (arquivo compactado publicado no repositório local do Maven, ferramenta que compila o projeto e executa os testes) em modo opt-in (modo ativado apenas quando alguém pede explicitamente) e fechar com a bateria de comandos.

O procedimento empacotado (conjunto de 19 arquivos de instrução que o agente, programa que lê instruções e executa tarefas, lê de dentro do JAR) permanece intacto: 19 arquivos, 13 Markdown (formato de texto simples com marcações leves) e 6 JSON (JavaScript Object Notation: formato de texto simples para dados estruturados), em 4 subpastas, com o índice (documento que lista os 19 arquivos, a ordem de leitura e o papel de cada um) mantendo 19 linhas.

## Technical Context

**Language/Version**: Java 17 na constituição do projeto (documento com princípios obrigatórios); JDK (Java Development Kit: conjunto de ferramentas para compilar e executar Java) 21 no CI (Continuous Integration, ou Integração Contínua: rotina automática que compila e testa cada mudança) e ausência de `maven.compiler.release` fixado no `pom.xml` (arquivo de configuração do Maven); Maven 3.9.x; Groovy (linguagem de script que roda dentro do Maven) 4.0.28; recursos Markdown e JSON. Fontes: `.specify/memory/constitution.md`, `README.md`, `pom.xml`, `.github/workflows/ci.yml` e `specs/015-remove-contract-template-prepositions/plan.md`.

**Primary Dependencies**: Maven Archetype Plugin (peça que adiciona uma função ao Maven) 3.4.1; `archetype-packaging` 3.4.1; `xml-maven-plugin` 1.2.1; `groovy-maven-plugin` 2.1.1; Groovy 4.0.28; `groovy-json` 4.0.28; JUnit (biblioteca de testes) 4.13.2; Velocity (motor de templates que preenche placeholders) 2.4.1 em escopo de teste (dependência usada apenas nos testes). Nenhuma dependência nova é necessária. Fonte: `pom.xml`.

**Storage**: sistema de arquivos e JAR; sem banco de dados. O procedimento tem 19 arquivos em 4 subpastas, sendo 13 Markdown e 6 JSON. Fontes: `README.md` e `spec.md`.

**Testing**: 46 suítes Groovy em `src/test/archetype-post-generate`, executadas pelo runner (executor que roda as suítes) `src/test/groovy/run-archetype-post-generate-tests.groovy` na fase `test` (etapa de testes do build); `mvn -B clean test` é o critério de aceite; a verificação do JAR instalado é opt-in por `-Deda.verify.installed.jar=true`. Fontes: `pom.xml`, `README.md`, runner e `spec.md`.

**Target Platform**: JAR consumido por agentes e operadores; Windows e POSIX (padrão de sistemas operacionais parecidos com Unix, como Linux e macOS); CI em `windows-latest` com JDK 21. Fontes: `specs/015-remove-contract-template-prepositions/plan.md`, `.github/workflows/ci.yml` e `README.md`.

**Project Type**: Maven archetype (molde de projeto que gera outros projetos a partir de um modelo) e promptware (documentação que instrui um agente a executar um procedimento). Fontes: `pom.xml`, `README.md` e `specs/015-remove-contract-template-prepositions/plan.md`.

**Performance Goals**: a feature não define meta própria. O plano 015 registra uma guarda de regressão da feature 007, com aumento máximo de 10% sobre a linha de base local de `mvn -B test`; essa guarda não vira critério de aceite desta feature. Fonte: `specs/015-remove-contract-template-prepositions/plan.md`.

**Constraints**: manter 19 arquivos (13 Markdown e 6 JSON), 4 subpastas, 2 arquivos em `01-inicializacao` e 5 em `02-procedimento-do-agente`, e o índice com 19 linhas; remover apenas o redirect legado e as pastas vazias; não criar redirect substituto; não exigir o stub (arquivo mínimo que não tem regra própria e só aponta para outro arquivo) nas quatro suítes; preservar as asserções anti-drift, inclusive as duas que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest`; não alterar `README.md`, `pom.xml`, código de produção ou os 19 arquivos; não reescrever specs; não editar `target/` e `graphify-out/` à mão; manter a verificação do JAR em opt-in. Fonte: `spec.md`.

**Scale/Scope**: 3 fases; 4 suítes alteradas; 1 arquivo e 2 pastas removidos; 0 arquivos novos; 0 dependências novas; 19 arquivos e 4 subpastas preservados; 46 suítes no total. Fontes: `spec.md` e runner.

**Lacunas**: a única lacuna é a FR-011, que não definia se a checagem opt-in do JAR ficaria duplicada nas quatro suítes ou concentrada em uma. A decisão está em `research.md` (D1) e não há `[NEEDS CLARIFICATION]` em aberto.

**Sources**: `.specify/memory/constitution.md`; `specs/016-remove-legacy-redirect/spec.md`; `specs/015-remove-contract-template-prepositions/plan.md`; `specs/015-remove-contract-template-prepositions/research.md`; `README.md`; `pom.xml`; `.github/workflows/ci.yml`; `src/test/groovy/run-archetype-post-generate-tests.groovy`; `src/test/archetype-post-generate/PathRenameContractTest.groovy`; `src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy`; `src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy`; `src/test/archetype-post-generate/ContractTemplateRenameContractTest.groovy`; `src/main/resources/llm-maven-flags-inference/01-inicializacao/00-entry-point.md`; `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md`.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio | Como o plano se relaciona | Status |
|---|---|---|
| I. Modularidade por Chave de Ativação | A feature não cria nem altera capacidade opcional do archetype; ela remove um arquivo de compatibilidade. Nenhuma flag nova é introduzida. | ✅ PASS |
| II. Convenção Fixa de Nomenclatura para Artefatos de Extensão | Nenhum arquivo de extensão é criado ou renomeado. O único arquivo removido é o redirect legado; os 19 arquivos do procedimento mantêm os nomes. | ✅ PASS |
| III. Pacote por Funcionalidade no Código Gerado | Nenhum pacote Java gerado é alterado. A mudança fica em recursos e suítes de verificação. | ✅ PASS |
| IV. Binding Duplo de Configuração Externalizada | Nenhuma propriedade de configuração externalizada é criada ou alterada. | ✅ PASS |
| V. Credenciais Nunca Entram no Repositório | Nenhuma credencial ou segredo é introduzido. As suítes leem apenas arquivos locais e o JAR instalado. | ✅ PASS |
| VI. Validar Antes de Culpar o Código | A verificação final exige `mvn -B clean install` antes da checagem opt-in do JAR. Se o artefato estiver velho, a correção é reinstalar e repetir, não culpar o código. | ✅ PASS |

**Reavaliação pós-desenho**: depois de definir `research.md`, `data-model.md`, `contracts/` e `quickstart.md`, os seis princípios continuam atendidos. Não há violação a justificar no Complexity Tracking.

## Project Structure

### Documentation (this feature)

```text
specs/016-remove-legacy-redirect/
├── plan.md              # Este arquivo
├── research.md          # Fase 0: decisões técnicas
├── data-model.md        # Fase 1: entidades e invariantes
├── quickstart.md        # Fase 1: roteiro de validação
├── contracts/
│   ├── procedure-layout.md      # Contrato do procedimento empacotado
│   └── suite-verification.md    # Contrato das quatro suítes
├── checklists/
│   └── requirements.md
├── _gen/
│   ├── speckit-gen-plan.md
│   └── speckit-gen-specify.md
└── spec.md
```

`tasks.md` não é criado por este comando; ele pertence ao `/speckit.tasks`.

### Source Code (repository root)

```text
src/
├── main/
│   └── resources/
│       ├── llm-maven-flags-inference/        # 19 arquivos, 4 subpastas (inalterado)
│       │   ├── 01-inicializacao/             # 2 arquivos
│       │   ├── 02-procedimento-do-agente/    # 5 arquivos
│       │   ├── 03-regras-de-formacao-do-contrato/ # 6 arquivos
│       │   └── 04-templates-de-contrato/     # 6 arquivos
│       └── utils/                            # REMOVIDO: arquivo e pastas vazias
│           └── 01-entrada-inicializacao/     # REMOVIDO
└── test/
    ├── archetype-post-generate/
    │   ├── PathRenameContractTest.groovy              # alterado
    │   ├── ProcedureEntryRenameContractTest.groovy    # alterado
    │   ├── ContractRuleRenameContractTest.groovy      # alterado
    │   └── ContractTemplateRenameContractTest.groovy  # alterado
    └── groovy/
        └── run-archetype-post-generate-tests.groovy   # inalterado
```

**Structure Decision**: o repositório continua com um módulo Maven único. A documentação da feature fica em `specs/016-remove-legacy-redirect/`. A mudança de produção é apenas a remoção de `src/main/resources/utils/` e do arquivo `prompt-00-leia-este-arquivo-primeiro.md`; nenhum arquivo de produção novo é criado. As alterações de teste ficam restritas às quatro suítes listadas. O runner e a lista de 46 suítes permanecem inalterados. `llm-maven-flags-inference/` continua sendo a única raiz do procedimento.

## Complexity Tracking

Nenhuma violação de princípio foi identificada. A tabela de justificativa de complexidade não se aplica.

## Phase 0: Outline & Research

O resultado está em [research.md](./research.md). As decisões são:

- **D1**: concentrar a checagem opt-in do JAR instalado em `PathRenameContractTest`, que já é a suíte dona das asserções de artefato; as outras três suítes verificam a ausência em `src/main/resources` e em `target/classes`. A FR-011 é interpretada como cobertura da camada de suítes, não como obrigação de quatro leituras independentes do mesmo JAR.
- **D2**: representar a ausência com `!root.isDirectory()`, `!file.isFile()` e `filesOf(root).isEmpty()`, usando nomes como `forbiddenRoot` e `forbiddenEntry`; o caminho literal só aparece dentro de guardas anti-drift.
- **D3**: remover o arquivo e as pastas com `Remove-Item` do PowerShell (ambiente de desenvolvimento), sem `git mv` e sem copiar-e-apagar.
- **D4**: preservar as guardas anti-drift existentes, inclusive as duas ocorrências que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest`.
- **D5**: inspecionar o JAR com `java.util.zip.ZipFile`, sem dependência nova, e manter a propriedade `eda.verify.installed.jar=true`.
- **D6**: limitar o escopo ao redirect e às quatro suítes; não tocar em `README.md`, `pom.xml`, código de produção, nos 19 arquivos ou em specs históricas.
- **D7**: executar os comandos na ordem `mvn -B clean test`, `mvn -B clean install` e `mvn -B test -Deda.verify.installed.jar=true`.
- **D8**: nunca editar `target/` ou `graphify-out/` à mão; um build limpo é a única forma aceita de limpar resíduos.

Todas as lacunas do Technical Context estão resolvidas. Não há `NEEDS CLARIFICATION` em aberto.

## Phase 1: Design & Contracts

- [data-model.md](./data-model.md): define o redirect legado, o procedimento empacotado, o índice, as quatro suítes, a árvore-fonte, `target/classes`, o JAR instalado e a guarda anti-drift, com os invariantes de contagem e de ausência.
- [contracts/procedure-layout.md](./contracts/procedure-layout.md): fixa o contrato de layout do procedimento (raiz, 19 arquivos, 4 subpastas, ponto de entrada e índice com 19 linhas) e a proibição de `utils/`.
- [contracts/suite-verification.md](./contracts/suite-verification.md): fixa o contrato das quatro suítes (sem exigir o stub, sem referência operacional, ausência na fonte e em `target/classes`, guardas anti-drift e verificação opt-in do JAR).
- [quickstart.md](./quickstart.md): roteiro executável para provar cada fase e a bateria final.

## Faseamento

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Remover o redirect e provar a ausência na árvore | US1 | P1 | — | Atualizar as quatro suítes para ausência da raiz legada; mvn -B clean test |
| Fase 2 | Purga total das referências ao redirect nas suítes | US2 | P2 | Fase 1 | Purga textual nas quatro suítes; manter asserções anti-drift; mvn -B clean test |
| Fase 3 | Ausência no JAR instalado e verificação final | US3 | P3 | Fase 1, Fase 2 | Verificação opt-in do JAR; mvn -B clean test, mvn -B clean install e mvn -B test -Deda.verify.installed.jar=true |

## Plano Técnico por Fase

### Fase 1 — Remover o redirect e provar a ausência na árvore (US1, P1)

**Objetivo**: apagar o redirect legado e as pastas vazias, deixar o procedimento com 19 arquivos e manter o build verde.

**Data model**: o redirect legado passa de presente para ausente; a árvore-fonte e `target/classes` passam a não ter `utils/`; o procedimento e o índice não mudam.

**Contracts**: `procedure-layout.md` (contagens e ponto de entrada) e `suite-verification.md` (ausência na fonte e em `target/classes`).

**Quickstart**: cenários 1 e 2.

**Passos**:

1. Apagar `src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md`.
2. Apagar as pastas `01-entrada-inicializacao/` e `utils/` quando ficarem vazias.
3. Em `PathRenameContractTest`, remover as asserções 3.1 a 3.7 que exigem o redirect e trocá-las por asserções de ausência da raiz na fonte e em `target/classes`.
4. Em `ProcedureEntryRenameContractTest`, trocar as asserções 4.1 a 4.5 que exigem o redirect por asserções de ausência da raiz e do arquivo.
5. Em `ContractRuleRenameContractTest`, trocar as asserções 7.1 a 7.3 que exigem o redirect por asserções de ausência.
6. Em `ContractTemplateRenameContractTest`, trocar as asserções 6.1 a 6.3 que exigem o redirect por asserções de ausência.
7. Remover as asserções que dependem do conteúdo do redirect para provar a árvore.
8. Rodar `mvn -B clean test`.

**Critérios de saída**: 0 arquivos sob `utils/`; 0 entradas `utils/` em `target/classes`; 19 arquivos, 13 Markdown e 6 JSON em 4 subpastas, com 2 em `01-inicializacao` e 5 em `02-procedimento-do-agente`; índice com 19 linhas; `mvn -B clean test` verde.

**Dependências**: nenhuma.

### Fase 2 — Purga total das referências ao redirect nas suítes (US2, P2)

**Objetivo**: remover toda menção operacional ao redirect nas quatro suítes, de modo que a única postura seja a de ausência.

**Data model**: as quatro suítes passam de "exigem o stub" para "verificam a ausência"; as guardas anti-drift continuam existindo.

**Contracts**: `suite-verification.md`.

**Quickstart**: cenário 2.

**Passos**:

1. Remover dos cabeçalhos das quatro suítes as frases que tratam o redirect como parte esperada do procedimento.
2. Renomear variáveis, mensagens e nomes de verificações para descrever ausência, não existência; usar nomes como `forbiddenRoot`, `forbiddenEntry` e `forbiddenPackaged`.
3. Remover listas e textos auxiliares que apresentem o redirect como arquivo do procedimento.
4. Manter as asserções negativas contra os nomes antigos de pasta e de arquivo, inclusive as duas que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest`.
5. Manter a verificação de que `README.md` não cita o caminho legado e a varredura anti-drift do corpus operacional.
6. Rodar `mvn -B clean test`.

**Critérios de saída**: 0 referências operacionais ao redirect e 0 exigências de stub nas quatro suítes; as asserções negativas de nomes antigos seguem presentes e ativas; `mvn -B clean test` verde.

**Dependências**: Fase 1.

### Fase 3 — Ausência no JAR instalado e verificação final (US3, P3)

**Objetivo**: provar que o artefato instalado não carrega a raiz legada e fechar a feature com a bateria completa de comandos.

**Data model**: o JAR instalado passa a ter 0 entradas `utils/` e 19 arquivos do procedimento; o índice mantém 19 linhas.

**Contracts**: `procedure-layout.md` e `suite-verification.md`.

**Quickstart**: cenários 3 e 4.

**Passos**:

1. Em `PathRenameContractTest`, manter o bloco opt-in e trocar as asserções 6.4 e 6.5 por uma asserção de 0 entradas `utils/` no JAR.
2. Manter as asserções 6.1 a 6.3: o artefato existe, tem 19 arquivos do procedimento e o ponto de entrada novo.
3. Rodar `mvn -B clean test`.
4. Rodar `mvn -B clean install`.
5. Rodar `mvn -B test -Deda.verify.installed.jar=true`.
6. Conferir o JAR com `jar tf`: 0 entradas `utils/` e 19 arquivos do procedimento.
7. Conferir que `README.md`, `pom.xml`, o código de produção e os 19 arquivos não mudaram; que nenhuma spec em `specs/` ou `specs/_archive/` foi reescrita; e que nenhum redirect substituto foi criado.

**Critérios de saída**: 0 entradas `utils/` no JAR; 19 de 19 arquivos presentes no artefato; três comandos verdes; 0 ocorrências do caminho legado fora das guardas; escopo intacto.

**Dependências**: Fase 1 e Fase 2.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo. | Summary; Technical Context; Project Structure |
| JAR | Arquivo compactado que reúne o archetype e os recursos que viajam com ele. | Summary; Technical Context; Plano Técnico por Fase |
| Procedimento empacotado | Conjunto de 19 arquivos de instrução que o agente lê de dentro do JAR. | Summary; Technical Context; Contracts |
| Agente | Programa que lê instruções e executa tarefas. | Summary; Technical Context |
| Redirect legado | Arquivo-ponte mantido no caminho antigo só para apontar para o destino novo. | Summary; Faseamento; Plano Técnico por Fase |
| Stub | Arquivo mínimo que não tem regra própria e só aponta para outro arquivo. | Technical Context; Phase 0 |
| Raiz legada | Caminho antigo `utils/` que deixou de ser a raiz do procedimento. | Summary; Plano Técnico por Fase |
| Árvore-fonte | Conjunto de arquivos do projeto em `src/`, antes de qualquer build. | Summary; Technical Context; Fase 1 |
| Build | Processo de compilação e empacotamento. | Technical Context; Plano Técnico por Fase |
| `target/classes` | Pasta de saída do build, onde os recursos copiados ficam prontos para o JAR. | Technical Context; Fase 1 |
| Suíte de verificação | Script de checagem automática que falha o build quando uma regra é violada. | Technical Context; Contracts; Plano Técnico por Fase |
| Script | Arquivo de comandos executados automaticamente. | Technical Context; Contracts |
| Asserção | Verificação que o script faz e que deve ser verdadeira. | Technical Context; Contracts; Fase 1 |
| Anti-drift | Guarda automática que impede o retorno de nomes ou caminhos antigos. | Technical Context; Phase 0; Fase 2 |
| Opt-in | Modo que só é ativado quando alguém pede explicitamente, como `-Deda.verify.installed.jar=true`. | Technical Context; Fase 3 |
| Índice | Documento que lista os 19 arquivos, sua ordem de leitura e o papel de cada um. | Summary; Fase 1 |
| Markdown | Formato de texto simples com marcações leves, usado nos documentos do procedimento. | Summary; Technical Context |
| JSON | JavaScript Object Notation: formato de texto simples para dados estruturados. | Summary; Technical Context |
| Maven | Ferramenta que compila o projeto e executa os testes. | Summary; Technical Context; Fase 3 |
| JDK | Java Development Kit: conjunto de ferramentas para compilar e executar Java. | Technical Context |
| CI | Continuous Integration (Integração Contínua): rotina automática que compila e testa cada mudança. | Technical Context |
| Groovy | Linguagem de script que roda dentro do Maven. | Technical Context |
| OOP | Object-Oriented Programming (Programação Orientada a Objetos): estilo que organiza o código em classes e objetos. | Technical Context |
| XML | Extensible Markup Language: formato de texto com etiquetas para organizar dados. | Technical Context |
| Plugin | Peça que adiciona uma função ao Maven. | Technical Context |
| Velocity | Motor de templates que preenche placeholders. | Technical Context |
| JUnit | Biblioteca de testes. | Technical Context |
| Runner | Executor que roda as suítes de verificação. | Technical Context; Project Structure |
| POSIX | Padrão de sistemas operacionais parecidos com Unix, como Linux e macOS. | Technical Context |
| Promptware | Documentação que instrui um agente a executar um procedimento. | Technical Context |
| Phase-aware | Que aceita o estado antes e depois de cada renomeação. | Technical Context |
| Fileset | Conjunto de arquivos que o archetype copia para o projeto gerado. | Technical Context |
| `pom.xml` | Arquivo de configuração do Maven. | Technical Context |
| Constituição do projeto | Documento com princípios obrigatórios. | Technical Context; Constitution Check |
| Repositório local | Pasta do Maven que guarda os artefatos no computador. | Summary; Technical Context |
| User Story | História de usuário: descrição curta de uma necessidade. | Faseamento |
| P1/P2/P3 | Nível de importância; P1 é o mais crítico e P3 o menos crítico. | Faseamento |
| ZipFile | Classe do Java que abre um arquivo ZIP e permite listar e ler as entradas. | Phase 0; Fase 3 |
| PowerShell | Programa de linha de comando do Windows usado para executar scripts e comandos. | Phase 0; Fase 1 |
| Regex | Expressão regular: padrão de texto usado para encontrar ou validar sequências. | Phase 0; Contracts |
| Diff | Lista de diferenças entre os arquivos atuais e os anteriores. | Fase 3 |
