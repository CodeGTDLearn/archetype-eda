# Bug Verification: Prompt Tipo 2 com chamada única agrupada, preflight de agente de execução e estilização em texto simples

- **Slug**: prompt-tipo2-perguntas-agrupadas
- **Tested**: 2026-12-23
- **Assessment**: ./assessment.md
- **Fix**: ./fix.md
- **Result**: partial

## Summary

O defeito de contrato textual não se reproduz mais: o bloco Tipo 2 do `README.md` e a §9 do `06-resolver-as-opcoes-de-flags.md` não contêm mais a redação sequencial `uma por vez`/`Pergunte uma opção por vez` e passam a exigir chamada única, abas horizontais, `Confirm`, preflight do agente de execução, estilização em texto simples e fallback agrupado. O `PromptTypeContractTest.groovy` passa com `ALL CHECKS PASSED`, incluindo os novos checks 3.7, 3.8, 3.9 e 6.9, mas a validação é **parcial** porque a reprodução manual interativa no OpenCode (abas/`Confirm`, troca de agente, conflito e fallback na UI) não foi executada nesta sessão e o build completo continua vermelho por 2 suítes pré-existentes e não relacionadas (`ReportSwitchNamingContractTest` e `ReportSwitchReadmeDocumentationContractTest`).

## Checks Performed

| Check | Command / Action | Result | Notes |
|-------|------------------|--------|-------|
| Reproduction (post-fix, contratual) | Inspeção de `README.md` item 9 (Tipo 2), `06-resolver-as-opcoes-de-flags.md` §9, contagens e diff contra `8a110da` | pass | `uma por vez` ausente no Tipo 2; `Pergunte uma opção por vez` ausente na §9; presentes chamada única com 19 perguntas, abas horizontais, `Tab/Shift+Tab`, `Confirm`, proibição de chamada por pergunta, preflight com pergunta exata/`Sim`/`Não`/`Shift+Tab`/`<leader>a`/espera por nova mensagem, estilo em texto simples, fallback agrupado e conflito pós-`Confirm`; apenas os 3 arquivos do escopo alterados |
| Reproduction (post-fix, manual OpenCode) | Checklist interativo do assessment: abrir Tipo 2 no agente `plan`, responder preflight, trocar para `build`, 19 abas + `Confirm`, voltar/alterar resposta, conflito de mutabilidade, resposta inválida, fallback e segundo fragmento velado | not-run | Requer sessão interativa do OpenCode e operador para trocar de agente e navegar nas abas; não disponível nesta sessão; impede marcar o fix como `verified` |
| New / updated tests | `mvn -B clean test` (execução do runner; foco em `PromptTypeContractTest.groovy`) | pass (suíte alvo) / fail (build geral) | `PromptTypeContractTest.groovy` PASSED com `ALL CHECKS PASSED`; checks 2.4, 2.5 (`73 < 89`), 2.6, 3.5, 3.7, 3.8, 3.9, 6.3 e 6.9 passaram; build geral falhou em 55/57 suítes por 2 falhas pré-existentes alheias ao fix |
| Regression suite | `mvn -B clean test` | fail | 55/57 suítes; `ReportSwitchNamingContractTest.groovy` (4 checks) e `ReportSwitchReadmeDocumentationContractTest.groovy` (9 checks) falham porque `README.md:2820` tem `## Tipo 3 — Relatórios opcionais de diagnóstico da geração do archetype (appendice ao prompt inicial):` (commit `8a110da`) e as suítes procuram `### Relatórios opcionais de diagnóstico e resultado da geração do archetype (prompt inicial)`; nenhuma alteração do fix tocou essa seção |
| Install / JAR | `mvn -B clean install "-Darchetype.test.skip=true"` | fail | Mesmas 2 suítes pré-existentes (55/57); o artefato não foi instalado, então `mvn -B test "-Deda.verify.installed.jar=true"` não foi executado |
| Integration test | `mvn -B clean integration-test` | fail | Mesmas 2 suítes pré-existentes (55/57); a fase de integração não foi alcançada |
| Lint / type-check | — | not-run | Projeto não tem linter/type-check separado; a compilação Groovy e as suítes de contrato cobrem a validação sintática |

## Output Excerpts

```text
PASS: 2.4 tipo 2 has no option line with (Default: ...)
PASS: 2.5 tipo 2 is shorter than tipo 1 by lines: 73 < 89
PASS: 2.6 tipo 2 points to the canonical source in the JAR (section 9 of 02/06) without stale item 6 references
PASS: 3.5 tipo 2 asks all options in the fixed order, one question per option, without skipping
PASS: 3.7 tipo 2 requires a single grouped call with horizontal tabs, Confirm and grouped text fallback
PASS: 3.8 tipo 2 requires the execution-agent preflight with exact question, literal options and switch guidance
PASS: 3.9 tipo 2 defines plain-text question styling within tool fields without contaminating the veiled fragment
PASS: 6.3 the canonical block is textually equivalent to the Tipo 1 option block
PASS: 6.9 the 02/06 section 9 replaces the sequential wording with single-call tabs
[archetype-post-generate] PASSED: PromptTypeContractTest.groovy
[archetype-post-generate] 55/57 suite(s) passed, 2 failed
[INFO] BUILD FAILURE
```

```text
FAIL: 1.1 the report section has the new title with the required concepts
FAIL: 1.1 the report section exists
4 CHECK(S) FAILED
[archetype-post-generate] FAILED: ReportSwitchNamingContractTest.groovy
9 CHECK(S) FAILED
[archetype-post-generate] FAILED: ReportSwitchReadmeDocumentationContractTest.groovy
```

```text
tipo2_total_lines=75; tipo1_total_lines=91
tipo2_has_old_uma_por_vez=False; tipo2_has_single_call=True; tipo2_has_19=True
tipo2_has_tabs=True; tipo2_has_confirm=True; tipo2_has_nav=True
tipo2_has_preflight_q=True; tipo2_has_options_sim_nao=True; tipo2_has_switch=True
tipo2_has_wait=True; tipo2_has_skip=True; tipo2_has_style_fields=True
tipo2_has_fallback_all=True; tipo2_has_conflict=True; tipo2_has_DefaultPrefix=False
canonical_has_old_phrase=False; canonical_has_single_call=True; canonical_has_abas=True; canonical_has_voltar=True
canonical_19_option_lines=19
procedure_total=54; md=48; json=6
catalog_fragments=29
```

```text
changed_vs_assess_base (8a110da..HEAD):
.specify/bugs/prompt-tipo2-perguntas-agrupadas/assessment.md
.specify/bugs/prompt-tipo2-perguntas-agrupadas/fix.md
README.md
src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md
src/test/archetype-post-generate/PromptTypeContractTest.groovy
prohibited_diff (pom.xml, archetype-resources, specs/039): <vazio>
```

## Residual Risks

- **Validação interativa não exercitada**: comportamento de UI do OpenCode (uma chamada com múltiplas perguntas abrindo abas + `Confirm`, navegação/retorno, preflight no agente `plan`, troca para `build`, aviso de conflito, nova chamada agrupada e fallback em texto) foi verificado apenas no contrato textual e nos testes automatizados; a reprodução manual do item 11 do assessment continua pendente.
- **Build completo vermelho por regressão pré-existente**: os 2 suites de switches de relatórios falham por divergência de título em `README.md:2820` introduzida por `8a110da`, fora do escopo deste bug; isso bloqueou `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e a verificação opt-in do JAR instalado.
- **Renderização dependente da plataforma**: largura de emojis e das 19 abas depende do terminal/versão do OpenCode; o contrato prevê degradação para texto simples sem perda de ordem/opções/semântica, mas isso não foi observado em execução real.
- **Documentação histórica da 039**: mantém a redação antiga (`uma pergunta por opção`) por decisão explícita de não alterar `specs/039-opcao-de-questions-via-agente-nas/`; não é fonte canônica vigente.

## Recommendation

**Hold (parcial)** — a correção do contrato textual está aplicada e comprovada pelo `PromptTypeContractTest.groovy` (`ALL CHECKS PASSED`, incluindo 3.7, 3.8, 3.9 e 6.9) e pela inspeção pós-fix; o sintoma original de redação sequencial não se reproduz nos arquivos. Antes de fechar como `verified`, executar o checklist manual no OpenCode (preflight/agente `plan`→`build`, 19 abas + `Confirm`, retorno/edição, conflito, fallback e segundo fragmento velado) e tratar em ciclo separado a divergência de título dos relatórios de switches que mantém 2 suítes pré-existentes vermelhas e bloqueia `install`/`integration-test`; depois reexecutar os comandos de build. Se o checklist interativo revelar que a UI ainda abre perguntas sequenciais ou não aplica o preflight, reabrir e rodar `/speckit.bug.assess` com a nova evidência.
