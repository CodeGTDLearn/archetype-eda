# Bug Fix: Prompt Tipo 2 aponta para a fonte canônica no JAR (seção 9 do 02/06), remove "item 6 atual" e esclarece "não transcreva a lista"

- **Slug**: correcao-prompt-curto-tipo2-destinado-ao-agente
- **Fixed**: 2026-12-23
- **Assessment**: ./assessment.md
- **Status**: applied

## Summary

O prompt Tipo 2 e a introdução do tópico passaram a apontar para a fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, seção 9), que foi alinhada ao bloco do Tipo 1 (19 linhas/18 flags, rótulos e defaults idênticos). A frase "não transcreva a lista" foi restrita ao prompt curto, e `PromptTypeContractTest.groovy` passou a validar referência, ausência de "item 6 atual", equivalência textual e alinhamento da tabela. A documentação da feature 039 foi atualizada para a mesma fonte.

## Changes

| File | Change | Notes |
|------|--------|-------|
| `README.md` | modified | Introduções do tópico/Tipo 1/Tipo 2 e itens 9 do Tipo 2 apontam para a seção 9 do `02/06`; removeu "item 6 atual"/"item 6"; esclareceu que "não transcreva a lista" vale só para o prompt curto |
| `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md` | modified | Linha 23: `6.1`/`6.2` → `7.1`/`7.2`; tabela §3 com rótulos e defaults do Tipo 1; nova seção 9 com o bloco canônico de 19 linhas/18 flags |
| `src/test/archetype-post-generate/PromptTypeContractTest.groovy` | modified | Checks 2.6 e 5.4 atualizados; nova Fase 6 (6.1–6.8) valida fonte no JAR, equivalência textual, 19 linhas, tabela alinhada, ausência de `6.1`/`6.2` e escopo de "não transcrever" |
| `specs/039-opcao-de-questions-via-agente-nas/spec.md` | modified | Referências normativas trocadas para a fonte canônica no JAR; item 7 do Tipo 1 mantido como formato de referência; glossário/premissas ajustados |
| `specs/039-opcao-de-questions-via-agente-nas/research.md` | modified | Decisões e rationale atualizados para a fonte canônica |
| `specs/039-opcao-de-questions-via-agente-nas/plan.md` | modified | Objetivos, regras e matriz de riscos atualizados |
| `specs/039-opcao-de-questions-via-agente-nas/quickstart.md` | modified | Origem da lista atualizada |
| `specs/039-opcao-de-questions-via-agente-nas/tasks.md` | modified | Descrições de tarefas atualizadas |
| `specs/039-opcao-de-questions-via-agente-nas/data-model.md` | modified | `numeroItem` e `origem` atualizados |
| `specs/039-opcao-de-questions-via-agente-nas/contracts/interactive-collection-contract.md` | modified | Origem, ordem e resposta livre referenciam a fonte canônica no JAR |
| `specs/039-opcao-de-questions-via-agente-nas/contracts/readme-prompt-contract.md` | modified | Item 2 e referências externas atualizados |
| `specs/039-opcao-de-questions-via-agente-nas/_gen/speckit-gen-specify.md` | modified | Único `_gen` com ocorrências; premissas e fases atualizadas (contexto pré-039 "Hoje, o item 6..." preservado como histórico) |

## Diff Highlights (optional)

- `README.md`: `a lista de opções a perguntar vem da seção 9 de llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md, dentro do JAR ...; não transcreva a lista no prompt curto (esta proibição não se aplica ao segundo fragmento velado, que reproduz o bloco).`
- `06-resolver-as-opcoes-de-flags.md`: nova `## 9. Fonte canônica do prompt curto (Tipo 2)` com o bloco `7. OPÇÕES DO ARCHETYPE` (7.1–7.5) idêntico ao Tipo 1.
- `PromptTypeContractTest.groovy`: `6.3 the canonical block is textually equivalent to the Tipo 1 option block` compara o bloco da seção 9 (checkbox normalizado) ao bloco do Tipo 1.

## Tests Added or Updated

- `src/test/archetype-post-generate/PromptTypeContractTest.groovy` ← check 2.6: exige caminho do recurso no JAR, "seção 9" e ausência de "item 6" (fora da referência legítima `CONTRATO JSON (item 6)`).
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy` ← check 5.4: troca a exigência de "item 6 atual" pela referência ao `02/06`.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy` ← checks 6.1–6.8: existência do recurso canônico, seção 9, equivalência textual com o Tipo 1, 19 linhas, rótulos/defaults da tabela alinhados, remoção de `6.1`/`6.2` e escopo da regra "não transcreva".

## Local Verification

- Commands run: `mvn -B test` → 1st run: 53/54 suites, `PromptTypeContractTest` falhou só no check 6.5 (`Branch:` sem dois-pontos na tabela); ajustado o rótulo da tabela.
- Commands run: `mvn -B test` → 2nd run: **54/54 suites passed, 0 failed; BUILD SUCCESS**.
- Manual checks: busca por `item 6 atual` fora do teste negativo não retorna ocorrências; `git diff --stat` mostra 12 arquivos modificados, sem NUL/encoding quebrado.

## Deviations from Assessment

- As três `[NEEDS CLARIFICATION]` do assessment foram resolvidas com o usuário: (1) alinhar a tabela §3 e adicionar a seção 9 no `02/06` do JAR (permitindo alterar `src/main/resources`), (2) atualizar os docs da feature 039, (3) manter o procedimento/JAR sem regressão (54 arquivos/48 MD/6 JSON preservados).
- A correção da documentação de 039 foi além do mínimo em alguns textos normativos (`spec.md`, `plan.md`, `data-model.md`, `_gen/speckit-gen-specify.md`) para eliminar ambiguidade residual; afirmações históricas pré-039 ("Hoje, o item 6 se chama ...") foram preservadas como contexto.
- A equivalência do bloco canônico foi garantida com normalização de checkbox (`[X]` → `[ ]`) no teste, porque o Tipo 1 de exemplo tem `[X]` marcado na primeira opção enquanto a fonte canônica é um template neutro.

## Follow-ups

- Rodar `mvn -B clean install "-Darchetype.test.skip=true"` / `mvn -B clean integration-test` antes de merge, se o fluxo exigir validação de instalação do JAR.
- Monitorar futuras alterações do bloco de opções no README: agora precisam atualizar também a seção 9 do `02/06` (o check 6.3 falha se divergirem).
