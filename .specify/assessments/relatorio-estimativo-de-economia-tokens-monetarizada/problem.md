# Problem Definition: Economia de tokens do archetype sem leitura monetária

- **Slug**: relatorio-estimativo-de-economia-tokens-monetarizada
- **Created**: 2026-12-23
- **Inputs used**: intake.md, research.md

## Problem Statement

Quando os relatórios opcionais de resultado da geração estão ligados, o operador do `archetype-v2-eda` recebe a economia de tokens apenas em quantidade (e, no relatório de boilerplate, em percentual), sem uma leitura direta do seu valor monetário. Isso obriga o operador a interpretar e converter os números por conta própria para demonstrar o benefício financeiro do archetype, enfraquecendo a comunicação da economia gerada ao usuário.

## Affected Users & Stakeholders

- **Users**: operador/mantenedor do `archetype-v2-eda` que lê os relatórios opcionais no prompt inicial — hoje vê tokens por etapa e percentual de economia, mas não um valor em dinheiro; precisa converter manualmente para perceber o benefício financeiro (fonte: `README.md:2885-2886,2973-2987`; `intake.md:13-27`; `.specify/bugs/nomes-dos-switches-de-relatorio/assessment.md:17`).
- **Stakeholders**: mantenedor/dono do projeto — decide se vale investir na evolução dos relatórios e responde pela documentação e contratos [NEEDS CLARIFICATION: identidade formal e papel não informados].
- **Stakeholders**: audiência final do relatório [NEEDS CLARIFICATION: o destinatário do valor monetário é apenas o operador que executa o prompt inicial ou também outra audiência, como cliente/consumidor do archetype?].

## Goals

- Tornar explícito em valor monetário o benefício da economia de tokens que o archetype já estima, complementando — sem substituir — a leitura em quantidade de tokens e percentual.
- Reduzir o esforço manual do operador para interpretar e comunicar a economia gerada pelo archetype.
- Deixar visível a premissa do valor exibido (base de comparação, unidade de preço e moeda), preservando a transparência de que se trata de uma estimativa.
- Não introduzir regressão na geração do módulo nem nos relatórios existentes.

## Non-Goals

- Alterar a geração do módulo, as 29 flags Maven, a command line ou o catálogo do archetype.
- Remover ou substituir os relatórios atuais de consumo de tokens por fase e de economia em boilerplate (absoluto/percentual).
- Criar telemetria, histórico entre ciclos ou comparação de execuções.
- Reduzir o consumo real de tokens da LLM — o objetivo é evidenciar a economia já obtida, não otimizá-la.

## Success Metrics

- Com os relatórios ligados, o operador consegue identificar um valor monetário de economia ao final do ciclo sem cálculo manual (baseline: inexistente — os relatórios exibem apenas tokens e percentual; pesquisa em `11/05` e `README.md:2885-2886`).
- O valor monetário exibido é coerente com as contagens de tokens de entrada e saída já apresentadas por etapa (baseline: não se aplica — não há valor monetário hoje).
- A premissa do cálculo fica explícita no relatório: base de comparação, unidade de preço e moeda (baseline: apenas a marcação `**estimativa**`, sem moeda nem preço — `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md:23`).
- Nenhuma mudança em flags Maven, command line, build ou resultado do módulo quando os relatórios estão ligados/desligados (baseline: contrato atual de switches display-only, `openspec/specs/report-display-switches/spec.md:9-22`).
- Sinal qualitativo: o operador relata que a economia financeira do archetype ficou compreensível e comunicável (baseline: desconhecida — sem telemetria e switches ainda não validados em uso real, `.specify/bugs/nomes-dos-switches-de-relatorio/assessment.md:9`).

## Cost of Inaction

Os relatórios continuam limitados a tokens e percentual; o operador segue fazendo conversão manual (ou deixando de lado a dimensão financeira), e a economia gerada pelo archetype permanece pouco visível e sujeita a subvalorização na comunicação ao usuário. Como os switches são display-only e ainda sem uso validado, o custo da inação é de legibilidade e oportunidade, sem impacto em geração ou build.

## Open Questions

- [NEEDS CLARIFICATION: qual baseline deve valer — a escrita manual do boilerplate (relatório atual de economia) ou o arquétipo inteiro feito exclusivamente por LLM (texto do intake)?]
- [NEEDS CLARIFICATION: qual a natureza das "terceira e quarta opções" citadas no intake — valores numéricos de input/output no prompt inicial, flags booleanas, ou outro mecanismo?]
- [NEEDS CLARIFICATION: qual unidade de preço (por token, por mil ou por milhão de tokens), qual moeda (BRL, USD) e qual formato/arredondamento?]
- [NEEDS CLARIFICATION: o preço é único para qualquer modelo ou varia por modelo de LLM? Tokens de cache/entrada cached devem ser tratados?]
- [NEEDS CLARIFICATION: as novas informações valem para o relatório de consumo de tokens por fase, para o de economia em boilerplate, ou para ambos? O valor aparece por etapa/fase ou só como total?]
- [NEEDS CLARIFICATION: como estimar o cenário "exclusivamente pela LLM" (se esse for o baseline) e como separar tokens de entrada e saída por fase?]
- [NEEDS CLARIFICATION: quando as novas opções estiverem ausentes ou inválidas, o comportamento atual (exibir somente tokens/percentual) deve permanecer inalterado?]
- [NEEDS CLARIFICATION: espera-se cálculo determinístico fora do LLM ou basta o agente estimar e formatar o valor em moeda?]
- [NEEDS CLARIFICATION: os preços ficam fixos embutidos no procedimento/documentação ou são fornecidos pelo operador a cada ciclo?]
- [NEEDS CLARIFICATION: existe gatilho pontual ou demanda externa para monetizar a economia agora, ou é evolução incremental do relatório?]
