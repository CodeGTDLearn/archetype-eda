# Contract: Coleta interativa das opções do archetype (tipo 2)

**Feature**: `039-opcao-de-questions-via-agente-nas` | **Date**: 2026-12-22

## Objetivo

Fixar as regras que o bloco do tipo 2 (prompt curto) deve instruir o agente a cumprir para coletar as opções do archetype pelo usuário, sem transcrever o bloco de opções no prompt.

## Origem da lista

- A lista de opções a perguntar é a da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; `OPÇÕES DO ARCHETYPE`, equivalente ao item 7 do Tipo 1), com cada rótulo, seu valor padrão e a indicação de resposta livre.
- O bloco do tipo 2 referencia essa origem e não transcreve as opções; o teste confirma a referência e a ausência das linhas de opção.

## Regras obrigatórias no bloco do tipo 2

1. **Prioridade e ordem determinística**: usar o sistema padrão de questões do agente para perguntar cada opção do archetype, na ordem do bloco de opções da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1), uma pergunta por opção e sem pular opções; a mesma sequência de respostas deve produzir a mesma sequência de perguntas e o mesmo segundo fragmento velado.
2. **Fallback em texto**: se a ferramenta de questões não estiver disponível, perguntar em texto no chat; o texto no chat é apenas o caminho alternativo.
3. **Restrição às opções**: o usuário fica restrito às opções apresentadas.
4. **Resposta livre**: somente os campos de preenchimento em texto da fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1) (porta, URL, branch, descrição e dependências) aceitam resposta livre.
5. **Validação do texto livre**: validar pelo padrão do campo: porta numérica entre 1 e 65535; URL válida com esquema `http` ou `https`; `branch` como nome de branch Git válido sem espaços em branco; descrição como texto não vazio; dependências no formato `groupId:artifactId:version[:scope]`, separadas por vírgula. Resposta incompatível refaz a pergunta; campo vazio é ausência de resposta e aplica o valor padrão.
6. **Resposta fora do padrão**: refazer a pergunta ao usuário quando a resposta estiver fora do padrão esperado (inclusive nos campos de texto livre).
7. **Ausência de resposta**: aplicar o valor padrão da opção quando não houver resposta.
8. **Cobertura**: perguntar todas as opções do archetype; nenhuma opção pode ser pulada.

## Conferência final e pendências

- Ao final da coleta, antes de montar o segundo fragmento, o agente confirma que todas as opções do archetype foram perguntadas e respondidas.
- Para cada opção ainda sem resposta, o agente pergunta a opção pendente ao usuário; se continuar sem resposta, aplica o valor padrão antes de montar o fragmento velado.

## Invariantes de escopo

- As regras ficam exclusivamente no item 9 "INSTRUÇÕES DE EXECUÇÃO" do bloco do tipo 2; o subtipo 1.2 no item 1 apenas identifica o tipo.
- Nenhuma flag nova, nenhuma alteração no procedimento empacotado e nenhuma alteração no comportamento do pré-processamento, do processamento ou do pós-processamento.
- O bloco do tipo 2 continua sem a transcrição do bloco de opções e mais curto que o tipo 1.

## Verificação (PromptTypeContractTest)

- Confirmar que o bloco do tipo 2 contém as oito regras obrigatórias e a regra de conferência/pendência (por palavras-chave estáveis definidas no contrato de teste).
- Confirmar que o bloco do tipo 2 cita a origem da lista na fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; equivalente ao item 7 do Tipo 1) e não contém linhas de opção com `(Default: ...)`.
- Confirmar que a menção aos campos de texto livre inclui porta, URL, branch, descrição e dependências, e que os critérios de validação (porta entre 1 e 65535; URL http/https; branch sem espaços; descrição não vazia; dependências no formato da lista canônica) e a repetição da resposta inválida estão documentados.
- Confirmar que o bloco do tipo 2 contém a ordem fixa do bloco de opções, uma pergunta por opção e a regra de mesma sequência de respostas → mesmo resultado.
