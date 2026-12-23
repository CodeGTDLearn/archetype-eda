# Bug Verification: Prompt Tipo 2 aponta para a fonte canônica no JAR (seção 9 do 02/06), sem "item 6 atual" e com "não transcreva" restrito ao prompt curto

- **Slug**: correcao-prompt-curto-tipo2-destinado-ao-agente
- **Tested**: 2026-12-23
- **Assessment**: ./assessment.md
- **Fix**: ./fix.md
- **Result**: verified

## Summary

O sintoma original não se reproduz: o bloco Tipo 2 extraído do README não contém "item 6 atual" nem referências ao item 6 como origem das opções, aponta para a seção 9 do `02/06` no JAR e restringe a regra "não transcreva" ao prompt curto. A suíte completa (54/54) passou, incluindo os novos checks de equivalência textual e alinhamento da tabela; nenhuma regressão foi encontrada.

## Checks Performed

| Check | Command / Action | Result | Notes |
|-------|------------------|--------|-------|
| Reproduction (post-fix) | Extração do bloco Tipo 2 (`[X] 1.2`) do `README.md` e inspeção programática: `stale_ref=False`, `stale_item6_source=False`, `jar06=True`, `section9=True`, `scope_clarified=True`; arquivo empacotado em `target/classes/.../06-resolver-as-opcoes-de-flags.md` com seção 9 e 19 linhas `(Default: ...)`, sem `6.1`/`6.2` | pass | Equivalente automatizado do passo 2–6 da reprodução do assessment; o uso externo copiando só o Tipo 2 foi simulado pela extração do bloco |
| New / updated tests | `mvn -B test` (roda `PromptTypeContractTest.groovy` via `run-archetype-post-generate-tests.groovy`) | pass | Checks 2.6, 5.4 e 6.1–6.8 passaram |
| Regression suite | `mvn -B test` | pass | 54/54 suítes passaram, 0 failed; BUILD SUCCESS |
| Lint / type-check | não configurado no projeto | skipped | Projeto usa suítes Groovy de contrato; sem linter dedicado |

## Output Excerpts

```text
[archetype-post-generate] ===== PromptTypeContractTest.groovy =====
PASS: 2.6 tipo 2 points to the canonical source in the JAR (section 9 of 02/06) without stale item 6 references
PASS: 5.4 the two prompt types cover the complete contract
PASS: 6.1 the canonical option source exists in the JAR resources
PASS: 6.2 the 02/06 entry carries the canonical source section 9
PASS: 6.3 the canonical block is textually equivalent to the Tipo 1 option block
PASS: 6.4 the canonical block keeps the 19 option lines
PASS: 6.5 the 02/06 table labels match the Tipo 1 option labels: missing []
PASS: 6.6 the 02/06 table defaults match the Tipo 1 default labels
PASS: 6.7 the 02/06 entry drops the old 6.1/6.2 header references
PASS: 6.8 tipo 2 scopes the do-not-transcribe rule to the short prompt, not the veiled fragment
[archetype-post-generate] 54/54 suite(s) passed, 0 failed
[INFO] BUILD SUCCESS
```

Reprodução pós-fix (extração do Tipo 2 e do recurso empacotado):
```text
tipo2_found=True stale_ref=False stale_item6_source=False jar06=True section9=True scope_clarified=True packaged_exists=True packaged_19_defaults=True old_headers=False
```

## Residual Risks

- Não foi executado um ciclo real de prompt com um agente LLM externo (ferramenta de questões + montagem do segundo fragmento velado); a validação cobre o contrato textual do prompt, a fonte canônica empacotada e a equivalência textual via teste de contrato.
- A verificação de instalação/integração do JAR (`mvn -B clean install "-Darchetype.test.skip=true"` / `integration-test`) não foi executada nesta etapa; `mvn -B test` já reconstruiu e copiou os 54 arquivos do procedimento para `target/classes`.
- Futuras alterações no bloco de opções do README exigem atualizar também a seção 9 do `02/06`; o check 6.3 falha se divergirem.

## Recommendation

Fechar o bug como verificado: a reprodução automatizada do sintoma não ocorre mais, os checks novos e a suíte completa (54/54) passam, e não foram observadas regressões. Se desejado, rodar a validação de instalação/integração do JAR e uma homologação manual com agente LLM antes do merge, conforme o fluxo do projeto.
