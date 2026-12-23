# Bug Fix: Remover emojis das perguntas e opções do prompt Tipo 2

- **Slug**: remover-emogies-da-ferramenta-questions-nas-opcoes-do-archetype
- **Fixed**: 2026-12-23
- **Assessment**: ./assessment.md
- **Status**: applied

## Summary

O prompt Tipo 2 no `README.md` deixou de prescrever emojis nas perguntas e nas opções: o padrão da pergunta ficou `<seção> • <rótulo> (padrão: <valor>)`, os rótulos de opção passaram a usar texto simples (`Sim — marcar [X]` / `Não — manter padrão`) e o fallback não menciona mais suporte a emoji. O check `3.9` de `PromptTypeContractTest.groovy` foi invertido para proibir os sete emojis e `<emoji do grupo>` no bloco Tipo 2.

## Changes

| File | Change | Notes |
|------|--------|-------|
| `README.md` | modified | `README.md:2805-2806`: removidos `<emoji do grupo>`, a lista de emojis de grupo (`🧪`, `🧩`, `🛠️`, `🌿`, `📝`) e os emojis dos exemplos de opção (`✅`, `⬜`); adicionada orientação explícita de perguntas e opções sem emoji; fallback ajustado para `não suportar descrição`. Preservados `README.md:2804` e `README.md:2807`. |
| `src/test/archetype-post-generate/PromptTypeContractTest.groovy` | modified | Check `3.9` atualizado para exigir ausência de `<emoji do grupo>` e dos sete emojis no bloco Tipo 2, além das orientações `não use emoji nas perguntas` e `sem emoji, como`. |

## Diff Highlights (optional)

```diff
-- A pergunta (question) deve seguir o padrão <emoji do grupo> <seção> • <rótulo> (padrão: <valor>), ... emojis de grupo: 🧪 Testabilidade, 🧩 Externalização de Properties, 🛠️ Build e Formato, 🌿 Git, 📝 Metadados. Os rótulos das opções (options[].label) usam símbolo semântico e texto curto, como ✅ Sim — marcar [X] e ⬜ Não — manter padrão; ...
+- A pergunta (question) deve seguir o padrão <seção> • <rótulo> (padrão: <valor>), ... não use emoji nas perguntas. Os rótulos das opções (options[].label) usam texto curto, sem emoji, como Sim — marcar [X] e Não — manter padrão; ...
-- ... Se o agente ou a ferramenta não suportar emoji ou descrição, use o texto simples equivalente ...
+- ... Se o agente ou a ferramenta não suportar descrição, use o texto simples equivalente ...
```

```diff
-check("3.9 tipo 2 defines plain-text question styling within tool fields without contaminating the veiled fragment",
+check("3.9 tipo 2 defines plain-text question styling within tool fields without emoji and without contaminating the veiled fragment",
                 ...
-                ["🧪", "🧩", "🛠️", "🌿", "📝", "✅", "⬜"].every { tipo2.contains(it) })
+                tipo2Lower.contains("não use emoji nas perguntas") &&
+                tipo2Lower.contains("sem emoji, como") &&
+                !tipo2Lower.contains("<emoji do grupo>") &&
+                !["🧪", "🧩", "🛠️", "🌿", "📝", "✅", "⬜"].any { tipo2.contains(it) })
```

## Tests Added or Updated

- `src/test/archetype-post-generate/PromptTypeContractTest.groovy` — check `3.9`: proíbe `<emoji do grupo>` e os emojis `🧪`, `🧩`, `🛠️`, `🌿`, `📝`, `✅`, `⬜` no bloco Tipo 2 e exige texto simples sem emoji nas perguntas e opções, preservando as demais regras de estilo e o isolamento do segundo fragmento velado.

## Local Verification

- Commands run: `groovy src/test/archetype-post-generate/PromptTypeContractTest.groovy` → `ALL CHECKS PASSED` (todos os checks `1.1`–`6.9`, incluindo `3.9`).
- Commands run: `groovy src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` → `ALL CHECKS PASSED`.
- Manual checks: inspeção do diff confirmou que apenas `README.md` (linhas 2805–2806) e `PromptTypeContractTest.groovy` (check `3.9`) foram alterados; `06-resolver-as-opcoes-de-flags.md`, bloco Tipo 1 e `README.md:2804,2807` permaneceram intactos; nenhum emoji foi removido de outras seções do `README.md`.

## Deviations from Assessment

Nenhuma.

## Follow-ups

- Verificação manual no OpenCode (não executada neste ciclo): abrir o Tipo 2 no agente de execução, confirmar o preflight e conferir que as 19 perguntas e os rótulos das opções aparecem sem emoji.
- Registros históricos em `.specify/bugs/prompt-tipo2-perguntas-agrupadas/` ainda mencionam os emojis; permanecem inalterados de propósito.
