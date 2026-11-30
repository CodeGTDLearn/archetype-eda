# Contract — Layout do Procedimento Empacotado

**Feature**: 016-remove-legacy-redirect | **Date**: 2026-11-30 | **Spec**: [../spec.md](../spec.md)

Este contrato fixa o que o procedimento empacotado (conjunto de 19 arquivos de instrução que o agente, programa que lê instruções e executa tarefas, lê de dentro do JAR, o arquivo compactado que reúne o archetype, molde de projeto que gera outros projetos a partir de um modelo, e os recursos que viajam com ele) deve conter depois da feature. Ele vale para a árvore-fonte, para `target/classes` (pasta de saída do build, onde os recursos copiados ficam prontos para o JAR) e para o JAR instalado.

## 1. Raiz única

- A única raiz do procedimento é `src/main/resources/llm-maven-flags-inference/`.
- O caminho `src/main/resources/utils/` não existe.
- Nenhum redirect substituto, atalho ou arquivo-ponte é criado.
- O arquivo `src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md` não existe.

## 2. Contagens

| Item | Valor |
|---|---|
| Arquivos totais | 19 |
| Markdown (formato de texto simples com marcações leves) | 13 |
| JSON (JavaScript Object Notation: formato de texto simples para dados estruturados) | 6 |
| Subpastas de primeiro nível | 4 |
| Arquivos em `01-inicializacao` | 2 |
| Arquivos em `02-procedimento-do-agente` | 5 |
| Arquivos em `03-regras-de-formacao-do-contrato` | 6 |
| Arquivos em `04-templates-de-contrato` | 6 |

## 3. Arquivos esperados

```text
llm-maven-flags-inference/
├── 01-inicializacao/
│   ├── 00-entry-point.md
│   └── 01-mapa-dos-arquivos-e-ordem-de-leitura.md
├── 02-procedimento-do-agente/
│   ├── 01-papel-e-restricoes-do-agente.md
│   ├── 02-localizar-e-ler-o-archetype.md
│   ├── 03-regras-obrigatorias-de-geracao.md
│   ├── 04-fluxo-de-execucao-e-verificacao.md
│   └── 05-entregaveis-e-relatorios.md
├── 03-regras-de-formacao-do-contrato/
│   ├── 01-derivar-a-entidade-do-contrato.md
│   ├── 02-resolver-tipos-e-enums.md
│   ├── 03-derivar-flags-de-tipos-aninhados.md
│   ├── 04-aplicar-precedencia-e-validacao.md
│   ├── 05-materializar-e-emitir-o-contrato.md
│   └── 06-relatar-proveniencia.md
└── 04-templates-de-contrato/
    ├── 01-schema-contrato.json
    ├── 02-contrato-plano.json
    ├── 03-contrato-objetos-aninhados.json
    ├── 04-contrato-enums.json
    ├── 05-contrato-tipos-do-projeto.json
    └── 06-contrato-attributes-explicito.json
```

- Nenhum desses arquivos é renomeado, editado, criado ou removido por esta feature.
- O ponto de entrada é `llm-maven-flags-inference/01-inicializacao/00-entry-point.md`.

## 4. Índice

- Caminho: `llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md`.
- A tabela tem 19 linhas, na mesma ordem e com os mesmos papéis.
- O índice é a única fonte da ordem global.
- O índice não lista nenhum caminho `utils/`.

## 5. Equivalência entre as três árvores

| Árvore | Regra |
|---|---|
| Fonte (`src/main/resources/llm-maven-flags-inference/`) | 19 arquivos, 13 Markdown e 6 JSON, 4 subpastas |
| `target/classes/llm-maven-flags-inference/` | Espelha a fonte depois de `mvn -B clean test` |
| JAR instalado | 19 arquivos do procedimento e 0 entradas `utils/` |

- A árvore-fonte e `target/classes` não têm `utils/`.
- O JAR instalado não tem entrada `utils/`.
- O JAR instalado tem o ponto de entrada novo.

## 6. Falha

O build falha quando qualquer regra deste contrato é violada. A mensagem deve identificar a regra (por exemplo, contagem de arquivos, ausência da raiz legada, ausência de entrada no JAR ou preservação do índice).

## 7. Requisitos cobertos

FR-001, FR-002, FR-003, FR-004, FR-005, FR-006, FR-007, FR-010, FR-011, FR-014, FR-019 e FR-020.

## 8. Fontes

- `specs/016-remove-legacy-redirect/spec.md`
- `specs/016-remove-legacy-redirect/data-model.md`
- `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md`
- `src/test/archetype-post-generate/PathRenameContractTest.groovy`
