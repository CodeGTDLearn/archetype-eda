# Bug Verification: Prompt Tipo 2 com coleta condicional por A5

- **Slug**: prompt-ao-agente-tipo2-omissao-de-opcoes-condicionais
- **Tested**: 2026-12-23
- **Assessment**: ./assessment.md
- **Fix**: ./fix.md
- **Result**: partial

## Summary

O defeito contratual não se reproduz mais: o Tipo 2 e a §9 canônica passaram a filtrar perguntas pelo grafo A5, coletar em ondas agrupadas e omitir filhos cuja flag pai está desligada ou cuja condição de conjunto não foi satisfeita, aplicando default no fragmento velado. Os testes de contrato e a suíte completa (`57/57`) passaram; a validação é **parcial** porque a reprodução manual no OpenCode (perguntas exibidas na UI) não foi executada nesta sessão.

## Checks Performed

| Check | Command / Action | Result | Notes |
|-------|------------------|--------|-------|
| Reproduction (post-fix, textual/automatizada) | Inspeção de `README.md:2803,2812`, `06-resolver-as-opcoes-de-flags.md:113-115` e A5 `:54-68`; checks `3.10` e `2.5` | pass | Coleta condicional em ondas, referência a A5, omissão de filhos com pai desligado/condição não atendida, opções não elegíveis não perguntadas e valor padrão no fragmento velado; exemplos Git/properties em A5 |
| Reproduction (post-fix, manual OpenCode) | Executar o Tipo 2 no OpenCode com `enable_git_support=false` e `enable_binding_external_properties=false` e conferir abas/perguntas | not-run | Requer sessão interativa do OpenCode; não disponível nesta sessão |
| New / updated tests | `groovy src/test/archetype-post-generate/PromptTypeContractTest.groovy` e `groovy src/test/archetype-post-generate/FlagOptionResolutionContractTest.groovy` | pass | Ambos com `ALL CHECKS PASSED` |
| Regression suite | `mvn -B test` | pass | `57/57 suite(s) passed, 0 failed`, `BUILD SUCCESS`; inclui `PromptTypeContractTest`, `FlagOptionResolutionContractTest`, `ReadmeConsistencyTest` e `ProcedureContractTest` |
| Lint / type-check | — | not-run | Projeto não possui etapa de lint/type-check configurada no `pom.xml`; validação é por suítes Groovy de contrato |

## Output Excerpts

```text
PromptTypeContractTest.groovy => exit 0 :: ALL CHECKS PASSED
FlagOptionResolutionContractTest.groovy => exit 0 :: ALL CHECKS PASSED
ReadmeConsistencyTest.groovy => exit 0 :: ALL CHECKS PASSED
ProcedureContractTest.groovy => exit 0 :: ALL CHECKS PASSED
```

```text
[archetype-post-generate] PASSED: FlagOptionResolutionContractTest.groovy
[archetype-post-generate] PASSED: PromptTypeContractTest.groovy
[archetype-post-generate] 57/57 suite(s) passed, 0 failed
[INFO] BUILD SUCCESS
```

## Residual Risks

- A reprodução manual na UI do OpenCode não foi executada; a filtragem condicional em ondas depende de o agente consumir A5 e aplicar corretamente as ondas no sistema de questões real.
- O comportamento visual das chamadas agrupadas por onda e dos defaults das opções omitidas no segundo fragmento velado não foi observado manualmente.
- Documentos históricos (`specs/039-opcao-de-questions-via-agente-nas/` e bugs anteriores) continuam mencionando 19 perguntas/chamada única por serem registros anteriores.

## Recommendation

Contrato, testes de condicionalidade e suíte completa (`57/57`) verificados; o sintoma contratual de perguntar filhos com pai desligado não reproduz no código/documentação. Realizar a verificação manual no OpenCode do Tipo 2 (Git desligado sem URL/branch; properties desligada sem filhos de binding; properties ligada com sub-módulo ligado exibindo os condicionais) para fechar como `verified`; até lá, manter como `partial`.
