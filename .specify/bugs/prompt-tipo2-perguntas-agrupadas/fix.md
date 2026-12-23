# Bug Fix: Prompt Tipo 2 com chamada única agrupada, preflight de agente de execução e estilização em texto simples

- **Slug**: prompt-tipo2-perguntas-agrupadas
- **Fixed**: 2026-12-23
- **Assessment**: ./assessment.md
- **Status**: applied

## Summary

O bloco Tipo 2 do `README.md` passou a exigir preflight do agente de execução, coleta das 19 perguntas em uma única chamada (abas horizontais mais `Confirm`, com retorno antes de confirmar), guia de estilização em texto simples compatível com os campos da ferramenta de questões, fallback agrupado em texto e tratamento pós-`Confirm` de respostas inválidas/conflitos de mutabilidade. A prosa da §9 do `06-resolver-as-opcoes-de-flags.md` foi alinhada à chamada única, e o `PromptTypeContractTest.groovy` ganhou os checks 3.7, 3.8, 3.9 e 6.9 sem perder os checks existentes.

## Changes

| File | Change | Notes |
|------|--------|-------|
| `README.md` | modified | Item 9 do bloco Tipo 2 (`README.md:2801-2817`): preflight com `header Agente`, pergunta exata e opções `Sim`/`Não`; coleta em uma única chamada com 19 perguntas/abas/`Confirm` e proibição de chamada por pergunta; estilo em texto simples com limite de 30 caracteres, sem numeração manual, `Type your own answer`, sem `multiple: true` nas exclusivas e sem contaminar o fragmento velado; fallback com todas as perguntas numeradas de uma só vez; conflito/pendência em nova chamada única ou agrupada; cobertura na mesma chamada. |
| `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md` | modified | Substituída apenas a linha 113 da §9 pela instrução de envio de todas as perguntas em uma única chamada, com abas horizontais e retorno antes de confirmar; seções 1–8, tabelas, bloco `text` de 19 linhas e `STOP-OPT-01` preservados. |
| `src/test/archetype-post-generate/PromptTypeContractTest.groovy` | modified | Adicionado helper `hasDelimitedLiteral` e checks 3.7 (chamada única/abas/`Confirm`/proibição/fallback), 3.8 (preflight com literais delimitados), 3.9 (estilização em texto simples/isolamento do fragmento velado) e 6.9 (§9 sem `Pergunte uma opção por vez`, com `única chamada` e abas horizontais). |

Fora do escopo e sem alteração: `pom.xml`, `archetype-resources/`, bloco Tipo 1, seções 1–8 e tabelas do `06-resolver-as-opcoes-de-flags.md`, `specs/039-opcao-de-questions-via-agente-nas/` e demais arquivos.

## Diff Highlights

```diff
--- a/src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md
+++ b/src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md
@@
-- Pergunte uma opção por vez, na ordem do bloco, sem pular opções.
+- Envie todas as perguntas em uma única chamada do sistema de questões, na ordem do bloco, uma pergunta por opção e sem pular opções; a chamada única abre abas horizontais e permite voltar antes de confirmar.
```

```text
README.md (Tipo 2, item 9) — novos blocos principais:
- Preflight de agente de execução ... header Agente ... "Você precisa mudar para agente de execução. Posso mudar?" ... Sim/Não ... Shift+Tab ou <leader>a ... aguarde uma nova mensagem ...
- Coleta em chamada única ... 19 perguntas ... aba horizontal por pergunta ... Confirm ... proibido fazer uma chamada por pergunta ...
- Estilo das perguntas ... texto simples ... header/question/options[].label/options[].description ... no máximo 30 caracteres ... Type your own answer ... não use multiple: true nas perguntas exclusivas ...
- Fallback ... todas as perguntas numeradas de uma só vez ... não pergunte uma por mensagem ...
- Conferência final ... pendência ... nova chamada única / nova chamada agrupada com abas ... valor padrão antes de montar ...
```

## Tests Added or Updated

- `src/test/archetype-post-generate/PromptTypeContractTest.groovy::3.7` — valida chamada única com 19 perguntas, abas horizontais, `Tab/Shift+Tab`, `Confirm` (via literal delimitado), proibição de chamada por pergunta, fallback com todas as perguntas numeradas de uma só vez e nova chamada única/agrupada.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy::3.8` — valida agente de execução (`build`), `header Agente`, pergunta exata delimitada por aspas, opções literais `Sim`/`Não` com literais delimitados via `hasDelimitedLiteral`, `Shift+Tab`, `<leader>a`, troca de perfil, espera por nova mensagem, encerramento no `Não`, fallback em texto e pulo do preflight quando já está no agente de execução.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy::3.9` — valida texto simples, campos aceitos, limite de 30 caracteres, proibição de Markdown/HTML/ANSI, numeração manual, `Type your own answer`, `(padrão: <valor>)`, descrições com default/exclusividade, ausência de `multiple: true` nas exclusivas, emojis de grupo/símbolos e não contaminação do segundo fragmento velado.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy::6.9` — valida remoção de `Pergunte uma opção por vez` do documento canônico e presença de `única chamada`, `uma pergunta por opção`, `sem pular opções`, `abas horizontais` e `voltar antes de confirmar` na §9.
- Checks existentes preservados e passando, incluindo 2.4, 2.5, 2.6, 3.5 e 6.3.

## Local Verification

- Commands run: `mvn -B clean test` → **BUILD FAILURE** em 55/57 suítes; `PromptTypeContractTest.groovy` **PASSED** com `ALL CHECKS PASSED` (incluindo 3.7, 3.8, 3.9 e 6.9). As 2 falhas são pré-existentes e não relacionadas: `ReportSwitchNamingContractTest.groovy` (4 checks) e `ReportSwitchReadmeDocumentationContractTest.groovy` (9 checks), que procuram o título `### Relatórios opcionais de diagnóstico e resultado da geração do archetype (prompt inicial)` enquanto o commit `8a110da` deixou `README.md:2820` como `## Tipo 3 — Relatórios opcionais de diagnóstico da geração do archetype (appendice ao prompt inicial):`.
- Commands run: `mvn -B clean install "-Darchetype.test.skip=true"` → **BUILD FAILURE** nas mesmas 2 suítes pré-existentes (55/57); o artefato não foi instalado, então `mvn -B test "-Deda.verify.installed.jar=true"` não foi executado.
- Commands run: `mvn -B clean integration-test` → **BUILD FAILURE** nas mesmas 2 suítes pré-existentes (55/57); a fase de integração não foi alcançada.
- Manual checks: inspeção confirmou apenas os 3 arquivos do escopo modificados; `pom.xml` e `archetype-resources/` sem diff; Tipo 1 com 91 linhas inalterado e Tipo 2 com 75 linhas (`< 91`); ausência de `(Default: ` no bloco Tipo 2; única ocorrência de `item 6` no literal válido `CONTRATO JSON (item 6)`; procedimento com 54 arquivos (48 Markdown e 6 JSON) na fonte e em `target/classes`; catálogo com 29 fragmentos `property-*.xml`; bloco canônico de 19 linhas e equivalência textual com o Tipo 1 preservados; `target/classes` contém a nova linha da §9 e não contém a frase antiga.
- Manual checks (pendente): validação interativa no OpenCode (preflight no agente `plan`, troca para `build`, 19 abas + `Confirm`, navegação/retorno, conflito de mutabilidade, fallback em texto e segundo fragmento velado) não foi executada nesta sessão; requer ambiente interativo OpenCode e está prevista no item 11 do assessment.

## Deviations from Assessment

Nenhum desvio de escopo ou de conteúdo na remediação aplicada. As duas falhas pré-existentes de suítes de relatórios de switches (introduzidas por `8a110da` no título da seção de relatórios do `README.md`) não foram corrigidas por estarem fora do escopo deste bug e por poderem corresponder a trabalho em andamento do usuário.

## Follow-ups

- Tratar em ciclo separado a divergência entre `README.md:2820` (`## Tipo 3 — ...`) e o título esperado por `ReportSwitchNamingContractTest.groovy:70` e `ReportSwitchReadmeDocumentationContractTest.groovy:32` (restaurar o título antigo ou atualizar as duas suítes para a nova estrutura), com aprovação do usuário.
- Após as suítes pré-existentes voltarem ao verde, reexecutar `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e, opcionalmente, `mvn -B test "-Deda.verify.installed.jar=true"`; confirmar também o `PromptTypeContractTest` com `ALL CHECKS PASSED` no JAR instalado.
- Executar a verificação manual no OpenCode descrita no assessment (preflight, chamada única com 19 abas/`Confirm`, alteração de resposta antes de confirmar, conflito de mutabilidade, resposta inválida, fallback e segundo fragmento velado no formato exato do Tipo 1).
