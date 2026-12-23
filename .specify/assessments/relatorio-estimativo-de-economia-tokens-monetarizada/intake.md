# Idea Intake: Relatório de economia de tokens monetarizada

- **Slug**: relatorio-estimativo-de-economia-tokens-monetarizada
- **Created**: 2026-12-23
- **Source**: pasted text
- **Type**: improvement

## Idea (as captured)

> 1. atualmente Eu possuo um conjunto de flags que geram relatório.
> 2. Os relatórios são gerados no final do arquetype gerado.
> 3. Assim, uma vez gerado o archetype, eu posso ver esses relatórios com essas informações, apontando sobre a geração e como ela ocorreu.
> 4. Dentre esses relatórios, existe um relatório estimativo que aponta consumo de tokens.
> 5. Esse consumo de tokens estimativo tem como alvo o arquetype gerado, onde a ideia seria mostrar ao usuário que o arquetype gerado gera economia de tokens.
> 5.1 Isso deriva da ideia de que a LLM só está sendo acionada em processos de pré-processamento, preponderantemente acionada em processos de pré-processamento, não em processo de geração do arquetário.
> 5.2 O processo de geração do archetype é feito pelo Maven no processamento e no pós-processamento.
> 6. Assim, a ideia é mostrar para o usuário que existe uma economia de tokens.
> 7. As duas suítes que permitem a exibição desse relatório de economia de tokens são essas aqui listadas abaixo:
> - relatorio_resultado_da_geracao_consumo_de_tokens_por_fase: false
> - relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate: false
> 8. A ideia para esse intake é nós acrescentarmos uma terceira e quarta opção:
> 8.1 Essa terceira opção teria um valor que representaria o input, Sendo esta a terceira opção.
> 8.2 Essa quarta opção teria um valor que representaria o output, sendo essa a quarta opção.
> 9. Dessa forma, o relatório agora exibiria essa economia de tokens quantificada num determinado valor monetário.
> 10. A ideia aqui seria mostrar a economia de dinheiro e não somente a economia de tokens.
> 11. O sistema faria esse cálculo estimativo baseado nos tokens que seriam gerados caso esse archetype em seu pré-processamento, processamento e pós-processamento fosse feito exclusivamente pela LLM.
> 12. A ideia desse intake é deixar essa medição de economia não somente demonstrada em quantidade de tokens, mas também em valor monetário de economia em tokens.

## Restated

Adicionar duas novas opções de precificação (valor de input e valor de output de tokens) ao relatório estimativo de economia de tokens gerado ao final do archetype, permitindo converter a economia de tokens em valor monetário. O cálculo estimativo usaria como base os tokens que seriam consumidos caso o pré-processamento, o processamento e o pós-processamento do archetype fossem feitos exclusivamente por uma LLM.

## Origin & Context

- **Raised by**: usuário do projeto `archetype-v2-eda` nesta sessão de intake (2026-12-23); identidade formal [NEEDS CLARIFICATION: nome/papel].
- **Trigger**: intenção declarada de demonstrar ao usuário a economia gerada pelo archetype não apenas em quantidade de tokens, mas também em valor monetário. Evento ou demanda externa específica que originou a ideia agora [NEEDS CLARIFICATION: existe algum gatilho pontual?].

## First-Glance Unknowns

- [NEEDS CLARIFICATION: as duas novas opções são flags que recebem valores numéricos de preço (por token, por milhão de tokens?) informados pelo usuário, ou flags que apenas habilitam o cálculo usando uma tabela de preços interna?]
- [NEEDS CLARIFICATION: quais nomes e formatos dessas terceira e quarta opções (valores em qual moeda: BRL, USD; aceita centavos/fração)?]
- [NEEDS CLARIFICATION: o preço de input e output deve ser configurável por modelo de LLM ou um único par de valores vale para qualquer modelo?]
- [NEEDS CLARIFICATION: as novas opções se aplicam às duas suítes de relatório listadas (`consumo_de_tokens_por_fase` e `economia_de_tokens_em_boilerplate`), ou apenas a uma delas?]
- [NEEDS CLARIFICATION: como a estimativa de tokens "se tudo fosse feito exclusivamente pela LLM" é calculada — reaproveita a estimativa existente, inclui input e output por fase, e como separa tokens de input dos de output?]
- [NEEDS CLARIFICATION: quando as novas opções não são informadas ou a flag principal está `false`, o comportamento atual deve permanecer inalterado?]
- [NEEDS CLARIFICATION: o valor monetário deve aparecer apenas como total do relatório ou também por fase (pré-processamento, processamento, pós-processamento)?]
- [NEEDS CLARIFICATION: há requisito de taxa de câmbio ou de atualização dinâmica de preços, ou os valores são fixos fornecidos pelo usuário no momento da geração?]
