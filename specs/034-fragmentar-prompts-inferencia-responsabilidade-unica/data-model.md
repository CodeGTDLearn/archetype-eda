# Data Model: Fragmentação dos Prompts de Inferência

**Feature**: `034-fragmentar-prompts-inferencia-responsabilidade-unica` | **Date**: 2026-12-18

Este modelo descreve as entidades do procedimento empacotado que a feature reorganiza. Não há banco de dados: os dados são arquivos e o mapa que os ordena.

## Prompt

Representa um arquivo Markdown executável do procedimento.

| Campo | Tipo | Regra |
|---|---|---|
| `caminho` | texto | Relativo a `llm-maven-flags-inference/`; único no mapa |
| `subpasta` | texto | Uma das cinco: `01-inicializacao`, `02-procedimento-do-agente`, `03-regras-de-formacao-do-contrato`, `04-templates-de-contrato`, `05-referencias-normativas-do-procedimento` |
| `numeral` | inteiro (2 dígitos) | Único dentro da subpasta; reflete a ordem real de uso |
| `assunto` | texto | Um único assunto, expresso por um verbo de decisão no título (FR-001) |
| `entradas` | lista | O que o prompt recebe do anterior |
| `entrega` | texto | O que o prompt produz (FR-016) |
| `paradas` | lista | Códigos de parada que o prompt pode disparar |
| `referencias` | lista | Prompts ou referências normativas citados |
| `categoria` | enum | `prompt executável`, `documento de enquadramento`, `referência normativa`, `template de contrato` |

**Regras de validação**:
- `caminho` aparece exatamente uma vez no mapa (FR-009).
- `assunto` não repete assunto de outro prompt do mesmo núcleo (FR-001, FR-019).
- `título` anuncia `assunto` sem exigir abrir o arquivo (FR-002).
- `categoria = template de contrato` fica fora da fragmentação (FR-017).

## Núcleo

Representa um assunto central da inferência.

| Campo | Tipo | Regra |
|---|---|---|
| `nome` | enum | `contrato`, `use case`, `tipo de módulo`, `application name`, `pacote base`, `entrada e destino` |
| `dono` | referência a Prompt | Um único prompt decide o núcleo (FR-001) |
| `relacionados` | lista | Prompts que citam o núcleo sem decidir |

**Regras de validação**:
- Todo núcleo tem exatamente um `dono`.
- Um `relacionado` não duplica a regra do `dono` (FR-006).

## Mapa

Documento `01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md`.

| Campo | Tipo | Regra |
|---|---|---|
| `inventario` | lista de caminhos | Todos os arquivos do procedimento, cada um uma vez (FR-009) |
| `ordem_global` | lista de caminhos | Sequência real de uso (FR-003) |
| `contagem_markdown` | inteiro | 46 ao final da Fase 5 |
| `contagem_json` | inteiro | 6, sem alteração |
| `distribuicao` | lista de 5 inteiros | `7 / 16 / 19 / 6 / 4` |

**Regras de validação**:
- `inventario` = `ordem_global` em conteúdo, sem sobra nem falta.
- `contagem_markdown` + `contagem_json` = total de arquivos.
- Todo arquivo novo entra no mapa; todo removido sai (regra de manutenção do próprio mapa).

## Inventário

Resumo do mapa usado na validação.

| Campo | Tipo | Regra |
|---|---|---|
| `total_arquivos` | inteiro | 52 na Fase 5 |
| `markdown` | inteiro | 46 |
| `json` | inteiro | 6 |
| `por_subpasta` | lista | 7 / 16 / 19 / 6 / 4 |

## Suíte de contrato

Verificação automatizada que fixa contagem ou caminho.

| Campo | Tipo | Regra |
|---|---|---|
| `nome` | texto | `BuildArtifactsTest`, `PathRenameContractTest` ou `HardStopContractTest` |
| `fixa` | enum | `contagem`, `caminho`, `parada` |
| `valor_esperado` | texto/int | Deve refletir o estado novo na mesma fase da mudança (FR-013) |

**Regras de validação**:
- Nenhuma suíte passa a verificar menos do que verificava (P9).
- Caminho antigo citado em suíte é atualizado para o novo (FR-011).

## Cenário de geração

Entrada usada para provar não regressão.

| Campo | Tipo | Regra |
|---|---|---|
| `spec_entrada` | texto | Spec de homologação já existente |
| `saida_comparavel` | lista | Estrutura de pastas, contrato materializado e linha de comando |

**Regras de validação**:
- A saída antes e depois é comparada (FR-021).
- Diferença só é aceita se for melhora declarada (FR-008).

## Transições de estado

```text
[prompt com N assuntos]
        │  fragmentação (Fase 1..4)
        ▼
[prompts com 1 assunto cada] ──► [mapa atualizado na Fase 5]
        │                                    │
        │                                    ▼
        └──────────────► [suítes de contrato atualizadas]
                                             │
                                             ▼
                                  [JAR reinstalado + cenários comparados]
```

- Um prompt só é removido depois que todos os seus assuntos têm dono.
- O mapa só é reescrito quando a lista de prompts está estável (Fase 5).
- As suítes mudam na mesma fase da mudança que elas verificam.
