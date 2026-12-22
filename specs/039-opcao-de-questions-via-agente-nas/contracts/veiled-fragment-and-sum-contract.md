# Contract: Segundo fragmento velado e soma dos fragmentos

**Feature**: `039-opcao-de-questions-via-agente-nas` | **Date**: 2026-12-22

## Objetivo

Fixar como o bloco do tipo 2 instrui o agente a montar o segundo fragmento velado a partir das respostas, inseri-lo no lugar do item 7 e fornecer a soma ao pré-processamento sem alterar o comportamento atual.

## Formato do segundo fragmento velado

- Mesmo formato do bloco `7. OPÇÕES DO ARCHETYPE` do tipo 1: subitens `7.1`–`7.5`, rótulos, marcações `[X]` e valores padrão do bloco de opções.
- Preenchido com as respostas dadas e os valores padrão aplicados; reflete a resposta diferente do padrão com a marcação do tipo 1 (por exemplo, `[X]` no desvio).
- Textualmente equivalente ao bloco de opções do tipo 1; a comparação de conteúdo de opções é feita com o tipo 1, não com um formato resumido ou lista livre.
- O fragmento é montado pelo agente como texto da execução; não cria arquivo novo no repositório nem exige persistência.

## Posição e soma

- O segundo fragmento é inserido na posição do item 7, entre o CONTRATO JSON (item 6) e a PASTA DE DESTINO (item 8), preservando a ordem normativa do prompt.
- A soma do primeiro fragmento (itens 0, 1, 2–6, 8 e 9 do tipo 2) com o segundo fragmento é a entrada fornecida ao pré-processamento.
- O conteúdo de opções da soma é equivalente ao do tipo 1; o comportamento do pré-processamento, do processamento e do pós-processamento permanece inalterado; nenhuma flag nova é criada.

## Caráter velado e visualização

- O segundo fragmento não é exibido automaticamente ao usuário.
- Após a conferência final, o agente faz uma pergunta única oferecendo ao usuário a opção de ver o fragmento velado.
- O agente exibe o fragmento velado somente se a resposta for sim; se a resposta for não, o fragmento não é exibido e o fluxo continua.
- A oferta é feita uma única vez por ciclo.

## Verificação (PromptTypeContractTest e quickstart)

- `PromptTypeContractTest.groovy` confirma no bloco do tipo 2: o formato de referência (subitens `7.1`–`7.5`, rótulos, `[X]`, valores padrão), a inserção entre o CONTRATO JSON e a PASTA DE DESTINO na posição do item 7, a equivalência textual com o bloco do tipo 1, o caráter velado, a pergunta única após a conferência final e a exibição condicionada ao sim.
- `quickstart.md` descreve o cenário manual: responder opções, conferir a conferência final, responder não/sim à oferta de visualização e verificar a soma e a equivalência.
- Nenhum arquivo de `src/main/`, `pom.xml` ou do procedimento empacotado é alterado; 54 arquivos do procedimento e 29 flags do catálogo permanecem.
