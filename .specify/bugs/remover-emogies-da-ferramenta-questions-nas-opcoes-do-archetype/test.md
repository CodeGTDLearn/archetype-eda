# Bug Verification: Remover emojis das perguntas e opções do prompt Tipo 2

- **Slug**: remover-emogies-da-ferramenta-questions-nas-opcoes-do-archetype
- **Tested**: 2026-12-23
- **Assessment**: ./assessment.md
- **Fix**: ./fix.md
- **Result**: partial

## Summary

O defeito contratual não se reproduz mais: o bloco Tipo 2 do `README.md` não prescreve emojis nas perguntas nem nas opções, e o check `3.9` de `PromptTypeContractTest.groovy` passou a proibir os sete emojis e `<emoji do grupo>`. Todas as 9 suítes relacionadas ao `README.md` passaram, mas a validação é **parcial** porque a reprodução manual na UI do OpenCode (passo 5 do assessment) não foi executada nesta sessão.

## Checks Performed

| Check | Command / Action | Result | Notes |
|-------|------------------|--------|-------|
| Reproduction (post-fix, textual 1–4) | Inspeção de `README.md:2805-2806` e execução do check `3.9` (`PromptTypeContractTest.groovy`) | pass | Padrão sem emoji, rótulos `Sim`/`Não` em texto simples, fallback sem menção a emoji e ausência de `<emoji do grupo>` e dos sete emojis no bloco Tipo 2 |
| Reproduction (post-fix, manual 5) | Abrir o Tipo 2 no OpenCode e conferir as 19 abas/perguntas na UI | not-run | Requer sessão interativa do OpenCode; não disponível nesta sessão |
| New / updated tests | `groovy src/test/archetype-post-generate/PromptTypeContractTest.groovy` | pass | `ALL CHECKS PASSED`, incluindo o check `3.9` atualizado |
| Regression suite | 8 suítes que leem `README.md` (`ReadmeConsistencyTest`, `FlagOptionResolutionContractTest`, `SpecFlagOptionsContractTest`, `ReportSwitchReadmeDocumentationContractTest`, `ReportSwitchNamingContractTest`, `ReportSwitchActivationMatrixContractTest`, `ReportDisplaySwitchContractTest`, `PromptAuditSwitchContractTest`) | pass | 8/8 com `ALL CHECKS PASSED` |
| Lint / type-check | — | not-run | Projeto não possui etapa de lint/type-check configurada no `pom.xml`; o check é textual/Groovy |

## Output Excerpts

```text
PASS: 3.9 tipo 2 defines plain-text question styling within tool fields without emoji and without contaminating the veiled fragment
ALL CHECKS PASSED
```

```text
PromptTypeContractTest.groovy => exit 0 :: ALL CHECKS PASSED
ReadmeConsistencyTest.groovy => exit 0 :: ALL CHECKS PASSED
FlagOptionResolutionContractTest.groovy => exit 0 :: ALL CHECKS PASSED
SpecFlagOptionsContractTest.groovy => exit 0 :: ALL CHECKS PASSED
ReportSwitchReadmeDocumentationContractTest.groovy => exit 0 :: ALL CHECKS PASSED
ReportSwitchNamingContractTest.groovy => exit 0 :: ALL CHECKS PASSED
ReportSwitchActivationMatrixContractTest.groovy => exit 0 :: ALL CHECKS PASSED
ReportDisplaySwitchContractTest.groovy => exit 0 :: ALL CHECKS PASSED
PromptAuditSwitchContractTest.groovy => exit 0 :: ALL CHECKS PASSED
```

## Residual Risks

- A reprodução manual na UI do OpenCode não foi executada; a confirmação visual de que as perguntas e os rótulos das opções aparecem sem emoji na ferramenta real permanece pendente.
- Emojis em títulos e índices do `README.md` fora do bloco Tipo 2 permanecem por estarem fora do escopo do defeito.

## Recommendation

Correção contratual e regressões verificadas: o bloco Tipo 2 não prescreve emojis e todas as suítes relacionadas ao `README.md` passam. Realizar a verificação visual no OpenCode do Tipo 2 para fechar como `verified`; até lá, manter como `partial`.
