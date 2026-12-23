# Decision: Economia de tokens do archetype sem leitura monetária

- **Slug**: relatorio-estimativo-de-economia-tokens-monetarizada
- **Decided**: 2026-12-23
- **Verdict**: kill
- **Artifacts reviewed**: intake.md, research.md, problem.md (concept.md ausente)

## Scorecard

| Criterion | Rating | Justification |
|-----------|--------|---------------|
| Problem validity | adequate | A lacuna de legibilidade existe (relatórios exibem tokens/percentual, não moeda — `README.md:2885-2886`; `11/05:11-34`), mas é preferência declarada do mantenedor; switches ainda não validados em uso real e sem demanda observada (`.specify/bugs/nomes-dos-switches-de-relatorio/assessment.md:9`). |
| Evidence strength | weak | Fatos internos são sólidos, porém a proposta depende de premissas não verificadas (`ASSUMPTION` para preços/câmbio), tem demanda apenas declarada e baseline divergente não resolvido (escrita manual do boilerplate vs. LLM nas três fases). |
| Value vs. inaction | weak | O custo de inação é apenas de legibilidade/comunicação; não há impacto em geração, build ou flags Maven. Os relatórios atuais já entregam tokens por fase e percentual de economia (`problem.md` — Cost of Inaction). |
| Feasibility / appetite | weak | Sem `concept.md`; exigiria mexer em relatório instruído por LLM com contratos congelados em 17 switches booleanos e 4+ suítes de teste. O mantenedor decidiu explicitamente que o gasto de tokens/esforço não compensa. |
| Strategic fit | unknown | A constituição não trata do tema; o projeto mantém switches apenas como controle de exibição (display-only). |
| Risk posture | weak | Valor monetário sobre estimativa produzida pelo próprio LLM, sem tokenizer/cálculo determinístico (`11/05:23,31-34`), introduziria falsa precisão; preços/câmbio voláteis e risco de divergência com as contagens de tokens existentes. |

## Verdict & Rationale

**Kill.** O mantenedor do projeto decidiu encerrar a ideia em 2026-12-23: o gasto de tokens e esforço para produzir o relatório monetário não compensa a perda de determinismo que a mudança introduziria. O valor em dinheiro herdaria a natureza não determinística da estimativa feita pelo LLM, sem baseline fechado (escrita manual do boilerplate no relatório atual vs. arquétipo inteiro feito exclusivamente por LLM no intake) e sujeito a preços e câmbio voláteis, tudo isso para um ganho restrito de legibilidade e com custo de contrato/testes desproporcional. A ideação é encerrada e o assessment permanece apenas como registro para referência futura.
