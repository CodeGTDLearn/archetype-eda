# Data Model — Remover o Redirect Legado do Procedimento Empacotado

**Feature**: 016-remove-legacy-redirect | **Date**: 2026-11-30 | **Spec**: [spec.md](./spec.md) | **Research**: [research.md](./research.md)

Este documento descreve as entidades que a feature observa e altera. Não há banco de dados: as entidades são arquivos, pastas e entradas de um JAR (arquivo compactado que reúne o archetype, molde de projeto que gera outros projetos a partir de um modelo, e os recursos que viajam com ele).

## Visão geral

A feature tem três estados principais:

1. **Antes**: a raiz legada `src/main/resources/utils/` existe com 1 arquivo de redirect; as quatro suítes exigem esse arquivo; o JAR instalado carrega a entrada antiga.
2. **Depois da Fase 1**: a raiz legada não existe na fonte nem em `target/classes`; as quatro suítes verificam a ausência; o procedimento e o índice continuam com 19 arquivos e 19 linhas.
3. **Depois da Fase 3**: o JAR instalado tem 0 entradas `utils/` e 19 arquivos do procedimento; a bateria de comandos passa.

## Entidades

### E1 — Redirect legado

| Campo | Tipo | Regra |
|---|---|---|
| Caminho | texto | `src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md` |
| Conteúdo | texto | Ponte para `llm-maven-flags-inference/01-inicializacao/00-entry-point.md` |
| Estado inicial | presente | Existe antes da Fase 1 |
| Estado final | ausente | Não existe depois da Fase 1 |
| Substituto | nenhum | Nenhum arquivo-ponte novo é criado |

**Invariantes**:

- O arquivo não pode existir depois da Fase 1.
- As pastas `utils/` e `01-entrada-inicializacao/` não podem existir vazias depois da Fase 1.
- O conteúdo do redirect não é copiado para nenhum outro arquivo.
- Nenhum redirect substituto é criado em qualquer caminho.

**Requisitos**: FR-001, FR-002, FR-003.

### E2 — Procedimento empacotado

| Campo | Tipo | Regra |
|---|---|---|
| Raiz | pasta | `src/main/resources/llm-maven-flags-inference/` |
| Subpastas | 4 pastas | `01-inicializacao`, `02-procedimento-do-agente`, `03-regras-de-formacao-do-contrato`, `04-templates-de-contrato` |
| Total de arquivos | inteiro | 19 |
| Markdown | inteiro | 13 (formato de texto simples com marcações leves) |
| JSON | inteiro | 6 (JavaScript Object Notation: formato de texto simples para dados estruturados) |
| Arquivos em `01-inicializacao` | inteiro | 2 |
| Arquivos em `02-procedimento-do-agente` | inteiro | 5 |
| Ponto de entrada | texto | `llm-maven-flags-inference/01-inicializacao/00-entry-point.md` |

**Invariantes**:

- A raiz é a única raiz do procedimento.
- Nenhum dos 19 arquivos é renomeado, editado, criado ou removido.
- As contagens 19/13/6/4 e 2/5 são preservadas.
- O procedimento não contém o caminho `utils/`.

**Requisitos**: FR-004, FR-005, FR-007, FR-015.

### E3 — Índice

| Campo | Tipo | Regra |
|---|---|---|
| Caminho | texto | `llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md` |
| Linhas da tabela | inteiro | 19 |
| Ordem | lista | Mesma ordem dos 19 arquivos |
| Papéis | lista | Mesmos papéis de cada arquivo |
| Fonte da ordem | texto | É a única fonte da ordem global |

**Invariantes**:

- O índice continua com 19 linhas.
- A ordem e os papéis não mudam.
- Nenhum caminho `utils/` é listado.

**Requisitos**: FR-006, SC-005.

### E4 — Suíte de verificação

| Campo | Tipo | Regra |
|---|---|---|
| Nome | texto | `PathRenameContractTest`, `ProcedureEntryRenameContractTest`, `ContractRuleRenameContractTest`, `ContractTemplateRenameContractTest` |
| Exige o stub | booleano | Falso depois da Fase 1 |
| Referência operacional ao redirect | booleano | Falso depois da Fase 2 |
| Verifica ausência na fonte | booleano | Verdadeiro em todas as quatro |
| Verifica ausência em `target/classes` | booleano | Verdadeiro em todas as quatro |
| Verifica o JAR instalado | booleano | Verdadeiro apenas em `PathRenameContractTest`, no modo opt-in |
| Preserva guardas anti-drift | booleano | Verdadeiro em todas as quatro |

**Invariantes**:

- Nenhuma suíte exige a existência do stub para passar.
- Nenhuma suíte contém referência operacional ao redirect ou ao stub.
- As guardas anti-drift contra os nomes antigos continuam ativas.
- As duas ocorrências que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest` permanecem.

**Requisitos**: FR-008, FR-009, FR-010, FR-011, FR-012.

### E5 — Árvore-fonte

| Campo | Tipo | Regra |
|---|---|---|
| Raiz | pasta | `src/` |
| Caminho proibido | texto | `src/main/resources/utils/` |
| Estado final | ausente | 0 arquivos e 0 pastas sob o caminho proibido |
| Ocorrências do caminho legado | inteiro | 0, exceto guardas anti-drift |

**Invariantes**:

- O caminho `src/main/resources/utils/` não existe depois da Fase 1.
- Nenhuma ocorrência de `utils/` em `src/`, `README.md` ou `pom.xml`, exceto as guardas anti-drift que proíbem o caminho.
- `README.md`, `pom.xml` e o código de produção não mudam.

**Requisitos**: FR-010, FR-014, FR-015.

### E6 — `target/classes`

| Campo | Tipo | Regra |
|---|---|---|
| Caminho | pasta | `target/classes/` |
| Caminho proibido | texto | `target/classes/utils/` |
| Estado final | ausente | 0 entradas sob o caminho proibido após `mvn -B clean test` |
| Origem | build | Cópia dos recursos de `src/main/resources` |

**Invariantes**:

- O caminho `target/classes/utils/` não existe após um build limpo.
- `target/` não é editado à mão.
- O espelho de `llm-maven-flags-inference/` continua com 19 arquivos.

**Requisitos**: FR-010, FR-018, SC-001.

### E7 — JAR instalado

| Campo | Tipo | Regra |
|---|---|---|
| Caminho | texto | `~/.m2/repository/com/eda-archetype/eda-archetype/0.0.1-SNAPSHOT/eda-archetype-0.0.1-SNAPSHOT.jar` |
| Entradas `utils/` | inteiro | 0 |
| Arquivos do procedimento | inteiro | 19 |
| Ponto de entrada | texto | `llm-maven-flags-inference/01-inicializacao/00-entry-point.md` |
| Gatilho | propriedade | `-Deda.verify.installed.jar=true` |
| Modo | opt-in | Não é bloqueio obrigatório do build comum |

**Invariantes**:

- 0 entradas `utils/` no artefato instalado.
- 19 de 19 arquivos do procedimento presentes.
- O ponto de entrada novo existe.
- A checagem só roda quando a propriedade é `true`.

**Requisitos**: FR-011, FR-013, FR-019, SC-002, SC-007.

### E8 — Guarda anti-drift

| Campo | Tipo | Regra |
|---|---|---|
| Nome | texto | Guarda que impede o retorno de nomes ou caminhos antigos |
| Local | lista | As quatro suítes e a varredura de corpus operacional |
| Padrões | lista | `utils/`, `prompt-0[0-5]`, `indice-01`, `01-entrada-inicializacao`, `prompt-00` |
| Resultado esperado | inteiro | 0 ocorrências fora das próprias guardas |

**Invariantes**:

- As guardas continuam ativas depois da purga textual.
- Uma ocorrência inesperada falha o build com mensagem que identifica a regra violada.
- As guardas não são removidas para "limpar" o código.

**Requisitos**: FR-009, FR-012, FR-014, FR-020.

## Relacionamentos

```text
E1 Redirect legado
  └── removido na Fase 1
        ├── E5 Árvore-fonte deixa de ter utils/
        ├── E6 target/classes deixa de ter utils/
        └── E4 Suítes passam a verificar ausência

E2 Procedimento empacotado
  ├── contém E3 Índice
  ├── é espelhado em E6 target/classes
  └── é empacotado em E7 JAR instalado

E4 Suítes
  ├── verificam E5 e E6
  ├── verificam E7 no modo opt-in (PathRenameContractTest)
  └── contêm E8 Guardas anti-drift
```

## Transições de estado

| Entidade | Estado antes | Evento | Estado depois |
|---|---|---|---|
| E1 Redirect legado | presente | Fase 1: remoção | ausente |
| E4 Suítes | exigem o stub | Fase 1: asserções de ausência | não exigem o stub |
| E4 Suítes | citam o redirect | Fase 2: purga textual | sem referência operacional |
| E7 JAR instalado | pode carregar `utils/` | Fase 3: `clean install` + opt-in | 0 entradas `utils/` |
| E5 Árvore-fonte | contém `utils/` | Fase 1: remoção | sem `utils/` |
| E6 `target/classes` | pode conter `utils/` | Fase 1: `clean test` | sem `utils/` |

## Regras de validação

| Regra | Condição de falha | Requisito |
|---|---|---|
| V1 | O arquivo do redirect ainda existe | FR-001 |
| V2 | A pasta `utils/` ou `01-entrada-inicializacao/` existe vazia | FR-002 |
| V3 | Um redirect substituto foi criado | FR-003 |
| V4 | O procedimento não tem 19 arquivos ou perdeu 13 Markdown / 6 JSON | FR-004 |
| V5 | As 4 subpastas ou as contagens 2/5 mudaram | FR-005 |
| V6 | O índice não tem 19 linhas ou mudou a ordem/papéis | FR-006 |
| V7 | Um dos 19 arquivos foi renomeado, editado, criado ou removido | FR-007 |
| V8 | Uma suíte ainda exige o stub | FR-008 |
| V9 | Uma suíte cita o redirect fora de uma guarda anti-drift | FR-009 |
| V10 | Uma suíte não verifica a ausência em `src/main/resources` ou `target/classes` | FR-010 |
| V11 | O JAR instalado tem entrada `utils/` ou não tem os 19 arquivos | FR-011 |
| V12 | As guardas anti-drift foram removidas | FR-012 |
| V13 | Um dos três comandos falha | FR-013 |
| V14 | Há ocorrência de `utils/` em `src/`, `README.md` ou `pom.xml` fora das guardas | FR-014 |
| V15 | `README.md`, `pom.xml`, código de produção ou os 19 arquivos mudaram | FR-015 |
| V16 | Uma spec em `specs/` ou `specs/_archive/` foi reescrita | FR-016 |
| V17 | Um consumidor antigo foi atendido por um redirect dentro do produto | FR-017 |
| V18 | `target/` ou `graphify-out/` foi editado à mão | FR-018 |
| V19 | A checagem do JAR virou bloqueio obrigatório do build comum | FR-019 |
| V20 | Uma falha de guarda não interrompe o build com mensagem identificável | FR-020 |

## Fontes

- `specs/016-remove-legacy-redirect/spec.md`
- `specs/016-remove-legacy-redirect/research.md`
- `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md`
- `src/test/archetype-post-generate/PathRenameContractTest.groovy`
- `src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy`
- `src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy`
- `src/test/archetype-post-generate/ContractTemplateRenameContractTest.groovy`
