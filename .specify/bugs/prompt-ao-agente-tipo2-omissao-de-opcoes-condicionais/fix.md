# Bug Fix: Prompt Tipo 2 com coleta condicional por A5 (omissão de opções dependentes)

- **Slug**: prompt-ao-agente-tipo2-omissao-de-opcoes-condicionais
- **Fixed**: 2026-12-23
- **Assessment**: ./assessment.md
- **Status**: applied

## Summary

O prompt Tipo 2 deixou de exigir uma chamada estática com as 19 perguntas: agora a coleta é condicional por ondas, filtrada pelo grafo A5, e nunca pergunta opções filhas cujo pai esteja desligado ou cuja condição de conjunto não tenha sido satisfeita. As opções não elegíveis não são perguntadas e permanecem com o valor padrão no segundo fragmento velado.

## Changes

| File | Change | Notes |
|------|--------|-------|
| `src/main/resources/llm-maven-flags-inference/13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md` | modified | Nova seção `5. Visibilidade das perguntas condicionais (Tipo 2)` com a regra pai desligado/condição não atendida → omite filho e aplica default; exemplos de Git, properties, validação, mutabilidade e testes de binding. Tabela de 8 arestas e condições de conjunto preservadas. |
| `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md` | modified | §9 passou a referenciar A5 e exigir ondas/chamadas agrupadas apenas com opções elegíveis; opção não elegível assume valor padrão no segundo fragmento. Bloco `text` de 19 linhas/18 flags preservado. |
| `README.md` | modified | Item 9 do Tipo 2 (`README.md:2801-2816`): referência a A5, coleta condicional em ondas, regra de omissão de filhos, fallback por ondas, cobertura de opções aplicáveis, conferência final e preflight ajustados (`separada das chamadas das opções`). |
| `src/test/archetype-post-generate/PromptTypeContractTest.groovy` | modified | Checks `3.5`, `3.7`, `3.8` e `6.9` atualizados; novo check `3.10` para filtragem condicional por A5, omissão de inelegíveis e defaults no fragmento velado. |
| `src/test/archetype-post-generate/FlagOptionResolutionContractTest.groovy` | modified | Novo check `2.5` exige a seção de visibilidade condicional em A5, exemplos de Git/properties e regra de valor padrão. |

## Diff Highlights (optional)

```diff
- - Coleta em chamada única: ... envie, em uma única chamada, as 19 perguntas ... sem pular opções ...
+ - Coleta condicional em ondas: ... envie apenas as perguntas elegíveis ... aplicando o grafo A5 ... nunca pergunte opção filha cujo pai esteja desligado no A5 ou cuja condição de conjunto não tenha sido satisfeita. Envie as perguntas elegíveis em ondas ...
```

```diff
- - Cobertura: todas as opções do archetype são enviadas na mesma chamada, uma pergunta por opção, sem pular opções.
+ - Cobertura: todas as opções aplicáveis (elegíveis pelo A5) são perguntadas na ordem do bloco de opções, uma pergunta por opção e sem pular opções elegíveis; opções não elegíveis não são perguntadas e recebem o valor padrão no segundo fragmento velado.
```

## Tests Added or Updated

- `src/test/archetype-post-generate/PromptTypeContractTest.groovy::3.5` — ordem do bloco, uma pergunta por opção elegível, sem pular opções elegíveis.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy::3.7` — ondas de chamadas agrupadas com abas/`Confirm`, fallback agrupado e proibição de chamada por pergunta.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy::3.8` — preflight separado das chamadas das opções (sem o literal `19 opções`).
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy::3.10` — filtragem condicional por A5, pai desligado, condição de conjunto, filhos elegíveis, opções não elegíveis não perguntadas e valor padrão.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy::6.9` — §9 sem chamada estática das 19 perguntas; presença de A5, ondas, chamadas agrupadas, abas, `Confirm`, pai desligado e valor padrão.
- `src/test/archetype-post-generate/FlagOptionResolutionContractTest.groovy::2.5` — seção de visibilidade condicional em A5, exemplos e regra de default.

## Local Verification

- Commands run: `groovy src/test/archetype-post-generate/PromptTypeContractTest.groovy` → `ALL CHECKS PASSED`.
- Commands run: `groovy src/test/archetype-post-generate/FlagOptionResolutionContractTest.groovy` → `ALL CHECKS PASSED`.
- Commands run: `mvn -B test` → `57/57 suite(s) passed, 0 failed`, `BUILD SUCCESS` (1 min 2 s).
- Manual checks: inspeção do diff confirmou alteração restrita aos 5 arquivos previstos; bloco canônico de 19 linhas/18 flags e blocos Tipo 1/Tipo 2 preservados em estrutura; nenhuma alteração em `pom.xml` ou `archetype-resources/`.

## Deviations from Assessment

Nenhuma.

## Follow-ups

- Verificação manual no OpenCode (não executada neste ciclo): executar o Tipo 2 com `enable_git_support=false` e confirmar ausência de URL/branch; com `enable_binding_external_properties=false` confirmar ausência de default/validação/lista/mapa/mutabilidade; com properties=true e um sub-módulo de binding=true confirmar as perguntas condicionais correspondentes e o fragmento velado com defaults das omitidas.
