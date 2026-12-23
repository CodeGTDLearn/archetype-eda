# Contract: Tópico do README, numeração e blocos de prompt

**Feature**: `039-opcao-de-questions-via-agente-nas` | **Date**: 2026-12-22

## Objetivo

Fixar a estrutura do tópico `PROMPT PARA MANEJO DO AGENTE (OpenCode)` no `README.md` depois da feature: item 1 `TIPOS DE PROMPT` com subtipos 1.1 e 1.2, renumeração de 0 e 2–9, bloco do tipo 1 com opções transcritas no item 7 e bloco do tipo 2 curto sem o bloco de opções.

## Arquivo e região

- Arquivo: `README.md` (raiz do repositório).
- Região do tópico: do marcador `<a id="prompt-manejo-agente"` (linha do título `# PROMPT PARA MANEJO DO AGENTE (OpenCode)`) até o marcador `<a id="flags-do-mvn-archetype-generate"` (início do tópico seguinte).
- O tópico contém dois blocos de prompt em cercas de código ```` ```text ````: **Tipo 1** (1.1) e **Tipo 2** (1.2). A documentação em prosa ao redor identifica os dois tipos.
- O bloco Tipo 1 é o bloco entre cercas de código ```` ```text ```` que contém a linha "1. TIPOS DE PROMPT" com "[X] 1.1" e "[ ] 1.2".
- O bloco Tipo 2 é o bloco entre cercas de código ```` ```text ```` que contém a linha "1. TIPOS DE PROMPT" com "[ ] 1.1" e "[X] 1.2".
- As instruções de coleta, do fragmento velado, da soma e da conferência final ficam exclusivamente no item "9. INSTRUÇÕES DE EXECUÇÃO" do bloco Tipo 2; o subtipo 1.2 no item 1 apenas identifica o tipo.

## Numeração canônica

| Número novo | Conteúdo | Número anterior |
|---|---|---|
| 0 | `0. PROCEDIMENTO:` (preâmbulo) | 0 (permanece 0) |
| 1 | `1. TIPOS DE PROMPT` com subtipos 1.1 e 1.2 | novo |
| 2 | `2. TIPO DE MÓDULO` | 1 |
| 3 | `3. APPLICATION NAME` | 2 |
| 4 | `4. PACKAGE BASE` | 3 |
| 5 | `5. USE-CASE` | 4 |
| 6 | `6. CONTRATO JSON` | 5 |
| 7 | `7. OPÇÕES DO ARCHETYPE` (somente no tipo 1) | 6 |
| 8 | `8. PASTA DE DESTINO` | 7 |
| 9 | `9. INSTRUÇÕES DE EXECUÇÃO` | 8 |

- O bloco do tipo 1 contém os itens 0, 1, 2, 3, 4, 5, 6, 7, 8 e 9, sem repetição nem lacuna.
- O bloco do tipo 2 contém os itens 0, 1, 2, 3, 4, 5, 6, 8 e 9; o item 7 não é transcrito.
- Os subitens do bloco de opções passam de `6.1`–`6.5` para `7.1`–`7.5`: `7.1 TESTABILIDADE`, `7.2 EXTERNALIZAÇÃO DE PROPERTIES`, `7.3 BUILD E FORMATO`, `7.4 GIT` e `7.5 METADADOS`.

## Item 1 — Tipos de prompt

- O item 1 contém os rótulos dos subtipos:
  - `1.1`: prompt para o agente com as opções do archetype transcritas no prompt.
  - `1.2`: prompt para o agente com as opções do archetype perguntadas pelo agente com interação ao usuário.
- No bloco do tipo 1, a seleção marca 1.1 e indica que as opções estão transcritas no item 7; no bloco do tipo 2, a seleção marca 1.2 e indica a interação com o usuário.
- A documentação do tópico descreve as duas opções de interação e o papel de cada bloco.

## Tipo 1 — invariantes

- O conteúdo dos itens 2–9 é preservado do prompt atual (exceto a renumeração/ajustes de referência); o bloco de opções do item 7 mantém as 19 linhas, as 18 flags, os rótulos, as marcações `[X]` e os valores `(Default: ...)` do catálogo.
- Nenhuma opção do tipo 1 é removida ou renomeada; o tipo 1 não é substituído.
- O bloco do tipo 1 é o prompt completo que reproduz o formato de referência do item 7 para o segundo fragmento velado.

## Tipo 2 — invariantes

- O bloco do tipo 2 não contém linhas de opção com `(Default: ...)` nem a transcrição dos rótulos das 18 flags do bloco de opções.
- O bloco do tipo 2 é mais curto que o bloco do tipo 1 (comparação por linhas ou caracteres, registrada no teste).
- O bloco do tipo 2 contém os itens 0, 1, 2–6, 8 e 9; inclui instruções de coleta, do fragmento velado e da soma (ver `interactive-collection-contract.md` e `veiled-fragment-and-sum-contract.md`).
- O bloco do tipo 2 referencia a lista de opções na fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; `OPÇÕES DO ARCHETYPE`, equivalente ao item 7 do Tipo 1), sem copiá-la.

## Referências de numeração no README

- Referências à numeração do prompt fora dos blocos devem apontar para a nova numeração (por exemplo, `7. OPÇÕES DO ARCHETYPE` e `8. PASTA DE DESTINO`), apontando para a fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1) quando a instrução exigir a origem da lista de perguntas.
- Os bullets de introdução do tópico devem mencionar o item 7 `OPÇÕES DO ARCHETYPE` e a existência dos dois tipos de prompt.

## Verificação (PromptTypeContractTest e SpecFlagOptionsContractTest)

- `PromptTypeContractTest.groovy` (novo, registrado no runner): confirma item 1 com subtipos 1.1/1.2; sequência 0 e 2–9 no tipo 1; ausência do item 7 no bloco tipo 2; blocos tipo 1/tipo 2 presentes; tipo 2 mais curto; ausência de linhas de opção no tipo 2; referência à origem da lista; referências de numeração atualizadas.
- `SpecFlagOptionsContractTest.groovy` (atualizado): localiza o bloco `7. OPÇÕES DO ARCHETYPE` até `8. PASTA DE DESTINO:` no tipo 1 e continua exigindo 19 linhas, 18 flags, rótulos, defaults do catálogo e cascata pai antes do filho.
- `ReadmeConsistencyTest.groovy`: se suas asserções de entradas canônicas/seção do prompt citarem a numeração antiga, devem ser atualizadas para a nova numeração sem perder as demais verificações do README.
- Todas as suítes continuam sendo executadas pelo runner `src/test/groovy/run-archetype-post-generate-tests.groovy`.
