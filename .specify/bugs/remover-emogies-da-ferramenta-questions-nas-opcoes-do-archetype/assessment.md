# Bug Assessment: Remover emojis das perguntas e opções do prompt Tipo 2

- **Slug**: remover-emogies-da-ferramenta-questions-nas-opcoes-do-archetype
- **Created**: 2026-12-23
- **Source**: pasted text (sem URL)
- **Verdict**: valid
- **Severity**: medium

## Report (verbatim or summarized)

Relato colado pelo operador (itens 1–10), sem URL; a política de URL não se aplica.

Resumo do relato:

- O `README.md` traz o prompt **Tipo 2 — Prompt curto com opções perguntadas pelo agente**, que prescreve ao archetype informações de pré-processamento processadas e entregues como opções do archetype.
- Nesse prompt, as opções são indagadas por um sistema de indagação horizontalizado do agente de código.
- Hoje existe estilização mínima nessas indagações, com emojis fornecidos tanto no título da indagação (`question`) quanto nas opções (`options[].label`).
- As opções de cada pergunta **não podem ter emoji**; se possível, os emojis também devem ser retirados das perguntas, pois a estilização está atrapalhando a legibilidade.
- O fluxo atual funciona corretamente; o problema é exclusivamente a estilização com emojis, que tornou a operacionalidade das questões ilegível.
- Pedido explícito: retirar os emojis das questões e, principalmente, das opções de cada questão.

Conferência de evidências no repositório atual:

| Afirmação do relato | Evidência no estado atual |
|---|---|
| O padrão da pergunta exige emoji de grupo | `README.md:2805` — `<emoji do grupo> <seção> • <rótulo> (padrão: <valor>)` |
| Há emojis de grupo prescritos | `README.md:2805` — `🧪 Testabilidade`, `🧩 Externalização de Properties`, `🛠️ Build e Formato`, `🌿 Git`, `📝 Metadados` |
| As opções usam emojis | `README.md:2805` — `✅ Sim — marcar [X]` e `⬜ Não — manter padrão` |
| O fallback menciona emoji | `README.md:2806` — `Se o agente ou a ferramenta não suportar emoji ou descrição...` |
| Regra já existente de não usar emoji nas abas | `README.md:2804` — `não usar emoji nas abas` |
| Regra já existente de não contaminar o fragmento velado | `README.md:2807` — `sem emojis ou símbolos extras` |
| O teste atual exige a presença dos emojis | `src/test/archetype-post-generate/PromptTypeContractTest.groovy:263` — exige `🧪`, `🧩`, `🛠️`, `🌿`, `📝`, `✅`, `⬜` em `tipo2` |
| A fonte canônica no JAR não prescreve emojis | `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md:106-153` — apenas chamada única e bloco de opções em texto simples |

## Symptom

Ao executar o prompt Tipo 2 no OpenCode, as perguntas da ferramenta de questões e, principalmente, os rótulos das opções exibem emojis (`<emoji do grupo>`, `✅`, `⬜`), o que prejudica a legibilidade da interação. Esperado: perguntas e opções em texto simples, sem emojis, mantendo ordem, opções, descrições, validação e o segundo fragmento velado sem contaminação.

## Reproduction

Defeito de contrato textual — reproduzível por inspeção (não há falha de runtime):

1. Abrir `README.md` no tópico `Prompt para Manejo do Agente (OpenCode)` e localizar o bloco **Tipo 2** (`README.md:2744-2818`), item 9 `INSTRUÇÕES DE EXECUÇÃO (PARA O AGENTE)`.
2. Ler `README.md:2805`:
   - a pergunta deve seguir `<emoji do grupo> <seção> • <rótulo> (padrão: <valor>)`;
   - são listados os emojis de grupo `🧪`, `🧩`, `🛠️`, `🌿`, `📝`;
   - os rótulos das opções usam `✅ Sim — marcar [X]` e `⬜ Não — manter padrão`.
3. Ler `README.md:2806`: o fallback ainda condiciona o texto simples à falta de suporte a `emoji ou descrição`.
4. Ler `src/test/archetype-post-generate/PromptTypeContractTest.groovy:245-263`: o check `3.9` congela a presença dos sete emojis em `PromptTypeContractTest.groovy:263`.
5. Reprodução manual no OpenCode (relatada; não executada nesta avaliação somente leitura): abrir o Tipo 2 no agente de execução, confirmar o preflight e observar, nas 19 abas, emojis no texto de cada pergunta e nos rótulos das opções.

## Suspected Code Paths

- `README.md:2805` — causa direta: exige `<emoji do grupo>`, lista emojis de grupo e prescreve `✅`/`⬜` nos rótulos das opções.
- `README.md:2806` — cláusula de degradação cita `emoji`; deve refletir que o contrato agora é sem emoji (mantendo a degradação para falta de suporte a descrição).
- `README.md:2804` — já proíbe emoji nas abas e define o padrão de `header`; preservar.
- `README.md:2807` — já exige que o segundo fragmento velado fique sem emojis ou símbolos extras; preservar.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy:245-263` — check `3.9`; a linha `263` exige a presença dos sete emojis em `tipo2`, contradizendo o comportamento desejado.
- `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md:106-153` — §9 e bloco canônico não contêm emojis; não há alteração necessária.
- `.specify/bugs/prompt-tipo2-perguntas-agrupadas/assessment.md` (histórico) — registra a introdução dos emojis no bug anterior; é registro histórico e não deve ser editado.

## Root Cause Hypothesis

Confiança: **alta**. O bug anterior de agrupamento das perguntas (`prompt-tipo2-perguntas-agrupadas`, commit `114cd16`) introduziu, em `README.md:2805`, um guia de estilização que tornou os emojis parte obrigatória do contrato: `<emoji do grupo>` no texto da pergunta, cinco emojis de grupo e `✅`/`⬜` nos rótulos das opções. O check `3.9` de `PromptTypeContractTest.groovy:263` foi atualizado para exigir exatamente esses sete emojis, de modo que o contrato e o teste hoje reforçam o comportamento indesejado em vez de proibi-lo. A causa é de texto/contrato, não de lógica de geração: o Tipo 2 funciona, mas a estilização prevista compromete a legibilidade das questões e opções.

Severidade **média**: impacto direto de usabilidade na coleta interativa das 19 opções (caminho principal do Tipo 2), porém sem risco de dados, build, geração ou catálogo; a correção fica restrita a documentação, teste de contrato e nenhuma mudança de lógica.

## Proposed Remediation

**Preferred**: remover a prescrição de emojis das perguntas e opções em `README.md` e ajustar o contrato de teste:

1. Em `README.md:2805`:
   - trocar o padrão da pergunta de `<emoji do grupo> <seção> • <rótulo> (padrão: <valor>)` para `<seção> • <rótulo> (padrão: <valor>)` (mantendo o literal `(padrão: <valor>)` exigido pelo check `3.9`);
   - remover a lista de emojis de grupo (`🧪`, `🧩`, `🛠️`, `🌿`, `📝`);
   - declarar explicitamente que a pergunta e as opções não usam emoji;
   - trocar os exemplos de rótulo `✅ Sim — marcar [X]` e `⬜ Não — manter padrão` por `Sim — marcar [X]` e `Não — manter padrão`, sem “símbolo semântico” nem emoji;
   - preservar as descrições (`Valor: mutable`, `Mantém: none - sem filtro`) e os exemplos de exclusividade (`Exclusivo com 7.2.4 Imutável`, `Exclusivo com 7.2.5 Mutável`).
2. Em `README.md:2806`: remover `emoji ou` da cláusula de degradação, mantendo o fallback de texto simples para ausência de suporte a `descrição`.
3. Preservar integralmente `README.md:2804` (abas sem emoji, limite de 30 caracteres, padrão de `header`) e `README.md:2807` (fragmento velado sem emojis ou símbolos extras).
4. Em `PromptTypeContractTest.groovy`, check `3.9`:
   - inverter a verificação de presença de emojis (`linha 263`) para ausência dos sete emojis em `tipo2` e ausência de `<emoji do grupo>`;
   - exigir orientação explícita de texto simples sem emoji nas perguntas e opções;
   - manter os checks existentes de texto simples, `header`, `question`, `options[].label`, `options[].description`, limite de 30 caracteres, proibição de Markdown/HTML/ANSI, numeração manual, `Type your own answer`, `multiple: true`, descrições, exemplos de exclusividade e isolamento do segundo fragmento velado.
5. Não alterar `06-resolver-as-opcoes-de-flags.md`, o bloco Tipo 1 nem outras seções do `README.md`.

**Alternatives** (optional):
- **Manter emojis nas perguntas e remover apenas das opções**: atende ao mínimo pedido (“principalmente das opções”), mas ignora o pedido explícito de retirar também do questionamento e mantém a poluição visual nas abas/perguntas; trade-off desfavorável.
- **Remover também o separador `•` e usar texto puramente linear** (`<seção> - <rótulo> (padrão: <valor>)`): mais legível em terminais restritos, porém vai além do pedido de remoção de emojis; decidir apenas se desejado.

**Files likely to change**:
- `README.md`
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy`

**Tests to add or update**:
- `PromptTypeContractTest.groovy` — check `3.9` atualizado para proibir os emojis (`🧪`, `🧩`, `🛠️`, `🌿`, `📝`, `✅`, `⬜`) e `<emoji do grupo>` no bloco Tipo 2, exigindo texto simples sem emoji nas perguntas e opções.
- Manter e confirmar os checks existentes `2.4` (sem `(Default: ` no Tipo 2), `2.5` (Tipo 2 mais curto que Tipo 1), `2.6`, `3.1–3.8`, `4.x`, `5.x`, `6.1–6.9`.
- Verificação automatizada sugerida: `mvn -B clean test` (ou o runner dos testes `archetype-post-generate`) com `PromptTypeContractTest` retornando `ALL CHECKS PASSED`.
- Verificação manual no OpenCode: executar o Tipo 2 e confirmar que as 19 perguntas e os respectivos rótulos de opção aparecem sem emoji.

## Risks & Considerations

- **Teste acoplado ao contrato**: `PromptTypeContractTest.groovy:263` hoje exige os emojis; se o `README.md` for alterado sem atualizar o teste, o check `3.9` falha. Alterar os dois no mesmo ciclo.
- **Restrições de formato do check `3.9`**: preservar os literais `(padrão: <valor>)`, `valor: mutable`, `mantém: none - sem filtro`, `Exclusivo com 7.2.4 Imutável`, `Exclusivo com 7.2.5 Mutável`, `texto simples`, `no máximo 30 caracteres`, `recomendado até 12`, `sem emojis ou símbolos extras` (fragmento velado) e os campos `header`, `question`, `options[].label`, `options[].description`.
- **Limite de linhas do Tipo 2**: o check `2.5` exige Tipo 2 mais curto que Tipo 1; a edição deve permanecer nas mesmas linhas (`2805-2806`), sem aumentar a contagem.
- **Escopo do pedido**: os emojis em títulos e índices do `README.md` fora do bloco Tipo 2 (ex.: `🧪`, `🛠️`, `📝` em títulos de seção) não fazem parte deste defeito e não devem ser removidos neste ciclo.
- **Registro histórico**: `.specify/bugs/prompt-tipo2-perguntas-agrupadas/` mantém referências aos emojis por se tratar de avaliação histórica; não editar.
- **Verificação de UI**: a ausência visual dos emojis no OpenCode depende de verificação manual; o teste automatizado valida apenas o contrato textual do README e do teste.
- **Sem risco de runtime**: não há alteração de código de geração, processamento, catálogo de flags ou arquivos do JAR.

## Open Questions

- [NEEDS CLARIFICATION: manter o separador tipográfico `•` e o travessão `—` nos exemplos de pergunta/rótulo (não são emojis) ou substituí-los por texto linear simples? A correção preferida apenas remove os emojis.]
