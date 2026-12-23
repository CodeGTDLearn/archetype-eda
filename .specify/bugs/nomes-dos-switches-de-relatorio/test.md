# Bug Verification: Nomes dos switches de relatório descrevem o conteúdo exibido

- **Slug**: nomes-dos-switches-de-relatorio
- **Tested**: 2026-12-23
- **Assessment**: ./assessment.md
- **Fix**: ./fix.md
- **Result**: verified

## Summary

O defeito textual/contratual não se reproduz mais: README, procedimento canônico, prompts donos, instrução de auditoria, spec ativa e testes usam os 17 nomes novos, com descrições de conteúdo, bloco-modelo válido e ausência de nomes antigos nos ativos (preservado apenas o token de entrega `relatorio_final` em `11/05:3`). As suítes de contrato novas e atualizadas passam, a suíte completa (`mvn clean test -B`) passa com 57/57 suítes e a verificação opt-in do JAR instalado também passa sem regressões. O catálogo Maven permanece com 29 flags e nenhuma `relatorio_*`.

## Checks Performed

| Check | Command / Action | Result | Notes |
|-------|------------------|--------|-------|
| Reproduction (post-fix) | Inspeção manual de `README.md`, `01-validar-a-entrada.md`, `audit-instruction.md`, 18 prompts donos, `openspec/specs/report-display-switches/spec.md` e catálogo | pass | Título/bloco novos presentes; 17 chaves `: false`; 17 descrições de uma linha no §6; frase contraditória ausente; únicos hits de nomes antigos: `**Entrega**: \`relatorio_final\`` em `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md:3` (token de estado, não switch); catálogo fonte com 29 `requiredProperty`. |
| New / updated tests | `mvn clean test -B` | pass | 57/57 suítes, 0 falhas. Inclui `ReportDisplaySwitchContractTest`, `ProcedureContractTest`, `PromptAuditSwitchContractTest`, `PromptAuditProcedureContractTest` e as três suítes novas (`ReportSwitchNamingContractTest`, `ReportSwitchActivationMatrixContractTest`, `ReportSwitchReadmeDocumentationContractTest`). |
| Regression suite | `mvn -B test "-Deda.verify.installed.jar=true"` | pass | 57/57 suítes, 0 falhas; checks opt-in do JAR instalado passaram (54 arquivos do procedimento, 48 Markdown selados, manifesto e catálogo sem `relatorio_*`). |
| Build artifacts / seals | Inspeção de `target/classes` e do JAR instalado | pass | 48/48 Markdown selados; manifesto presente; prompt empacotado e JAR com nome novo da auditoria, sem o antigo; catálogo do JAR sem chave `relatorio_*`. |
| Lint / type-check | — | not-run | Projeto não tem linter/type-check separado; a compilação Groovy e as suítes de contrato cobrem a validação sintática. |

## Output Excerpts

```text
[archetype-post-generate] 57/57 suite(s) passed, 0 failed
[INFO] BUILD SUCCESS
```

```text
[archetype-post-generate] 57/57 suite(s) passed, 0 failed
PASS: 5.2 the installed JAR carries 54 procedure files (48 Markdown and 6 JSON)
PASS: 5.3 the installed JAR carries the 48 sealed Markdown files: 0
PASS: 5.4 the installed JAR carries the 6 JSON identical to source
PASS: 5.5 the installed JAR carries the manifest outside llm-maven-flags-inference/
[INFO] BUILD SUCCESS
```

```text
README block key lines: 17, all false: True
01/01 one-line switch descriptions: 17
active old-name hits: 1 (only **Entrega**: `relatorio_final` in 05-emitir-relatorio-final.md:3)
target/classes packaged md: 48, sealed: 48
target catalog flags: 29, relatorio_*: 0
installed jar entry: new audit=True, old audit=False
installed jar manifest present: True
```

## Residual Risks

- Não foi executado um ciclo real com agente LLM ligando/desligando os switches para observar a saída no chat; o assessment já registrava que a reprodução é textual/contratual e que o comportamento dos switches é executado pelo agente que lê os prompts. Os testes verificam o contrato, os donos, as frases condicionais e a documentação; o cenário manual do README permanece como validação de ponta a ponta do agente.
- Nomes antigos permanecem intencionalmente em documentos históricos (`specs/037-...`, `specs/039-...`, `specs/017-...`, `openspec/explore/` e `openspec/changes/archive/`). Prompts antigos com os nomes antigos não ligam mais nada (renomeação sem aliases, decisão de escopo aceita).
- A verificação opt-in do JAR instalado depende do artefato instalado no repositório local (`mvn clean install`); o `mvn clean test` isolado não reinstala o JAR.

## Recommendation

Fechar o bug — verificado. As etapas de reprodução por inspeção foram exercitadas após a correção, as suítes novas/atualizadas e a regressão completa passaram (57/57), sem regressões no catálogo Maven (29 flags, 0 `relatorio_*`) nem nos artefatos selados/empacotados.
