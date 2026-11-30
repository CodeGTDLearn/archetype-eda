# Contract — Verificação das Quatro Suítes

**Feature**: 016-remove-legacy-redirect | **Date**: 2026-11-30 | **Spec**: [../spec.md](../spec.md)

Este contrato fixa o comportamento esperado das quatro suítes de verificação (scripts de checagem automática que falham o build, processo de compilação e empacotamento, quando uma regra é violada) depois da feature.

## 1. Suítes abrangidas

| Suíte | Foco principal | Verifica a fonte | Verifica `target/classes` | Verifica o JAR opt-in |
|---|---|---|---|---|
| `PathRenameContractTest` | Raiz, estrutura, corpus e artefato | Sim | Sim | Sim (dono do bloco opt-in) |
| `ProcedureEntryRenameContractTest` | Entrada, índice e nomes | Sim | Sim | Não |
| `ContractRuleRenameContractTest` | Pasta e arquivos de regras | Sim | Sim | Não |
| `ContractTemplateRenameContractTest` | Pasta e arquivos de templates | Sim | Sim | Não |

- A decisão de concentrar a checagem do JAR em `PathRenameContractTest` está em [../research.md](../research.md) (D1).
- As quatro suítes, em conjunto, cobrem a FR-011.

## 2. Regras comuns

### 2.1 Não exigir o stub

- Nenhuma suíte exige a existência do stub (arquivo mínimo que não tem regra própria e só aponta para outro arquivo) para passar.
- Nenhuma suíte lê o conteúdo do redirect para provar a árvore.

### 2.2 Verificar a ausência

- A ausência da raiz legada é verificada em `src/main/resources` e em `target/classes`.
- A verificação usa `!root.isDirectory()`, `!file.isFile()` e `filesOf(root).isEmpty()`.
- As pastas `utils/` e `01-entrada-inicializacao/` não existem vazias.

### 2.3 Não conter referência operacional

- Cabeçalhos, nomes de variáveis, mensagens e listas não tratam o redirect como parte esperada do procedimento.
- O caminho literal `utils/` aparece apenas dentro de guardas anti-drift (guardas automáticas que impedem o retorno de nomes ou caminhos antigos).
- Nomes preferidos: `forbiddenRoot`, `forbiddenEntry`, `forbiddenPackaged`, `forbiddenInstalledEntries`.

### 2.4 Preservar as guardas anti-drift

- As asserções negativas contra os nomes antigos de pasta e de arquivo continuam ativas.
- As duas ocorrências que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest` permanecem.
- A varredura de `README.md`, `pom.xml`, `.specify/templates/*.md`, procedimento e fixtures em `PathRenameContractTest` permanece.
- A guarda não é removida para "limpar" o código.

### 2.5 Verificação opt-in do JAR

- A checagem do JAR instalado roda apenas quando `-Deda.verify.installed.jar=true`.
- Ela verifica 0 entradas `utils/` e 19 arquivos do procedimento com o ponto de entrada novo.
- Ela não vira bloqueio obrigatório do build comum.

### 2.6 Falha identificável

- Toda falha interrompe o build com mensagem que identifica a regra violada.
- A suíte não engole a exceção; o runner (executor que roda as suítes) transforma a falha em erro de build.

## 3. Mapa de verificações

| Verificação | Onde | Resultado esperado |
|---|---|---|
| Contagem 19/13/6/4 | Todas as quatro | 19 arquivos, 13 Markdown, 6 JSON, 4 subpastas |
| Contagem 2/5 | `PathRenameContractTest`, `ProcedureEntryRenameContractTest` | 2 em `01-inicializacao`, 5 em `02-procedimento-do-agente` |
| Índice com 19 linhas | `ProcedureEntryRenameContractTest`, `ContractRuleRenameContractTest`, `ContractTemplateRenameContractTest` | 19 linhas, mesma ordem e papéis |
| Ausência de `utils/` na fonte | Todas as quatro | 0 arquivos e 0 pastas |
| Ausência de `utils/` em `target/classes` | Todas as quatro | 0 entradas após `mvn -B clean test` |
| Ausência de `utils/` no JAR | `PathRenameContractTest` (opt-in) | 0 entradas |
| 19 arquivos no JAR | `PathRenameContractTest` (opt-in) | 19 de 19 |
| Ponto de entrada novo | `PathRenameContractTest` (opt-in) | `llm-maven-flags-inference/01-inicializacao/00-entry-point.md` |
| Guardas anti-drift | Todas as quatro | Nomes antigos proibidos e ausentes |
| `README.md` sem o caminho legado | `PathRenameContractTest` | 0 ocorrências |
| Corpus operacional sem o caminho legado | `PathRenameContractTest` | 0 ocorrências fora das guardas |

## 4. Requisitos cobertos

FR-008, FR-009, FR-010, FR-011, FR-012, FR-013, FR-014, FR-019 e FR-020.

## 5. Fontes

- `specs/016-remove-legacy-redirect/spec.md`
- `specs/016-remove-legacy-redirect/research.md`
- `src/test/archetype-post-generate/PathRenameContractTest.groovy`
- `src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy`
- `src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy`
- `src/test/archetype-post-generate/ContractTemplateRenameContractTest.groovy`
- `src/test/groovy/run-archetype-post-generate-tests.groovy`
