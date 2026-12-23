# Bug Assessment: Prompt Tipo 2 aponta para "item 6 atual" inexistente e instrução "não transcreva a lista" conflita com a equivalência do segundo fragmento

- **Slug**: correcao-prompt-curto-tipo2-destinado-ao-agente
- **Created**: 2026-12-23
- **Source**: pasted text
- **Verdict**: valid
- **Severity**: medium

## Report (verbatim or summarized)

Transcrição do relato, verificada contra o estado atual do repositório (HEAD `eb8ca9e`, que inclui os commits `6f562c8`, PR #34/`3d15134` e PR #33):

- A feature 039 inseriu `1. TIPOS DE PROMPT` e renumerou os itens do prompt de 1–8 para 2–9.
- O bloco de opções do archetype, que antes era o item 6, virou o item 7 do Tipo 1.
- O Tipo 2 (prompt curto) não contém o item 7; nele, o item 6 é `CONTRATO JSON`.
- Ainda assim, o Tipo 2 e a introdução do tópico referenciam "o item 6 atual do prompt" como origem da lista de opções.
- A frase "não transcreva a lista" está dentro das instruções de execução do Tipo 2, podendo conflitar com a exigência de o segundo fragmento ser textualmente equivalente ao bloco do Tipo 1.
- A tabela do procedimento no JAR (`06-resolver-as-opcoes-de-flags.md:34-54`) tem 19 linhas/18 flags, mas seus rótulos/defaults divergem textualmente do bloco do Tipo 1; e a linha 23 ainda cita cabeçalhos `6.1`, `6.2`.
- Os testes (`PromptTypeContractTest.groovy`) cristalizaram a frase defeituosa em vez de validar uma fonte alcançável e a equivalência.
- A ausência do tópico `OPÇÕES` é opcional no procedimento (segue com defaults), o que permite falha silenciosa.

## Symptom

No uso externo, ao copiar apenas o prompt Tipo 2, o agente é instruído a buscar a lista de opções no "item 6 atual do prompt" — que no próprio Tipo 2 é o `CONTRATO JSON`, não o bloco `OPÇÕES DO ARCHETYPE`. Esperava-se que o Tipo 2 apontasse uma fonte explícita e alcançável fora do repositório para as 19 linhas/18 flags (rótulos, defaults, ordem e campos de resposta livre) e que o segundo fragmento reproduzisse o bloco do Tipo 1 textualmente equivalente.

## Reproduction

1. Abrir `README.md` na seção `Prompt para Manejo do Agente (OpenCode)`.
2. Copiar apenas o bloco `Tipo 2` (`[X] 1.2`, linhas 2744–2813 no HEAD atual).
3. Observar que o bloco tem itens `0, 1, 2–6, 8, 9`; o item `6` é `CONTRATO JSON` e não existe item `7`.
4. Ler as instruções do item 9: `README.md:2801` cita "item 6 atual do prompt (OPÇÕES DO ARCHETYPE, renumerado como item 7 do Tipo 1)" e "não transcreva a lista"; `README.md:2802` cita "item 6 atual/item 7 do Tipo 1"; `README.md:2804` cita "do item 6".
5. Ler `README.md:2808`: exige segundo fragmento "no mesmo formato do item 7 do Tipo 1 ... textualmente equivalente ao do Tipo 1".
6. Conferir o procedimento no JAR (`src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`): a linha 23 ainda cita `6.1`, `6.2`; a tabela das linhas 34–54 não é textualmente igual ao bloco do Tipo 1 (ex.: `Binding default` vs `Binding default - simples`; `Java 17 em vez de 21` vs `Usar Java 17 em vez de 21`; defaults crus `false`/`21`/`1` vs `False`/`21`/`1 - .properties`; `Descrição do projeto` default sem aspas vs `"This is my Archetype"` com aspas no Tipo 1).
7. Executar a suíte `PromptTypeContractTest.groovy` (via `run-archetype-post-generate-tests.groovy`): os checks 2.6 e 5.4 passam porque exigem a frase "item 6 atual", sem validar fonte alcançável nem equivalência.

Observação de deriva de linhas: o relato foi feito sobre `6f562c8`; o HEAD atual `eb8ca9e` ("README: títulos Tipo 1 e Tipo 2 adicionados") deslocou o bloco em +7 linhas. Mapeamento atual:

- introdução do tópico: `README.md:2635-2638` (referência em `2637`);
- introdução do Tipo 2: `README.md:2740-2742` (referência em `2742`);
- bloco Tipo 1: `README.md:2648-2738`; item 7 de opções: `README.md:2694-2725`;
- bloco Tipo 2: `README.md:2744-2813`; referências quebradas em `2801`, `2802`, `2804`; equivalência em `2808`; inserção em `2809`.

## Suspected Code Paths

- `README.md:2637` — introdução do tópico afirma que o Tipo 2 "obtém a lista de opções do item 6 atual do prompt (renumerado como item 7 do Tipo 1)".
- `README.md:2642` — introdução do Tipo 1 repete "obtém a lista do item 6 atual do prompt (renumerado como item 7 do Tipo 1)".
- `README.md:2742` — introdução do Tipo 2 repete a mesma referência ao "item 6 atual".
- `README.md:2801` — instrução do Tipo 2 aponta a origem da lista para "item 6 atual do prompt" e contém "não transcreva a lista".
- `README.md:2802` — instrução do Tipo 2 pede perguntar "cada opção do item 6 atual/item 7 do Tipo 1".
- `README.md:2804` — restringe resposta livre a campos "do item 6".
- `README.md:2808-2809` — exige segundo fragmento no formato do item 7 do Tipo 1, textualmente equivalente, inserido entre CONTRATO JSON (item 6) e PASTA DE DESTINO (item 8) (estas duas referências estão corretas).
- `README.md:2694-2725` — bloco canônico do Tipo 1 (19 linhas/18 flags, subitens 7.1–7.5); única cópia navegável no repositório do EDA.
- `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md:19-21` — marcador `OPÇÕES`/`OPÇÕES DO ARCHETYPE`; ausência do tópico é opcional e o procedimento segue com defaults (permite falha silenciosa).
- `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md:23` — cita cabeçalhos antigos `6.1`, `6.2`.
- `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md:34-54` — tabela com 19 linhas/18 flags, porém não textualmente equivalente ao bloco do Tipo 1.
- `src/main/resources/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md:165` — declara o tópico de opções como opcional, resolvido em `02/06`; não há parada por ausência.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy:171` — check 2.4 só verifica ausência de `(Default: ...)` no Tipo 2.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy:174-176` — check 2.6 exige a frase defeituosa `item 6 atual`.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy:240-244` — check 5.4 repete a exigência de `item 6 atual`.
- `specs/039-opcao-de-questions-via-agente-nas/` — documentação histórica da feature 039 que originou a expressão "item 6 atual" (research.md, spec.md, plan.md, quickstart.md, tasks.md, data-model.md, contracts/*, _gen/*).

## Root Cause Hypothesis

Confiança: **alta**. A expressão "item 6 atual" nasceu na documentação de planejamento da feature 039 como referência à numeração antiga do prompt (quando o bloco de opções era o item 6, antes da renumeração para 7 no Tipo 1). A implementação transcreveu essa expressão normativamente para o prompt Tipo 2, onde o item 6 passou a ser `CONTRATO JSON` e o item 7 não existe — a referência só é resolvível dentro do Tipo 1 do README do repositório do EDA, não no uso externo do prompt curto. Em paralelo, a frase "não transcreva a lista" descreve o prompt curto, mas está colocada como instrução de execução ao agente ao lado da exigência de montar um segundo fragmento textualmente equivalente ao bloco do Tipo 1, criando ambiguidade. Os testes foram escritos sob o mesmo pressuposto do `research.md` e apenas verificaram a presença da frase ("item 6 atual"), cristalizando o defeito. O procedimento no JAR (tabela do `02/06`) é alcançável no uso externo, mas seus rótulos/defaults divergem textualmente do bloco do Tipo 1, então apenas trocar a referência para "tabela do 02/06" ainda não satisfaz a equivalência textual exigida em `README.md:2808`.

## Proposed Remediation

**Preferred**: Definir uma fonte canônica única e alcançável no uso externo para a lista de perguntas e para o formato do segundo fragmento, e alinhar o prompt Tipo 2 a ela. Concretamente:

1. Tornar o procedimento no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`) a fonte canônica interativa: incluir/ajustar uma seção com as 19 linhas/18 flags na forma exata do bloco do Tipo 1 (subitens 7.1–7.5, rótulos, ordem, defaults e indicação de resposta livre), ou alinhar a tabela §3 para que os rótulos/defaults coincidam textualmente com `README.md:2694-2725`. Corrigir a linha 23 (`6.1`, `6.2` → `7.1`, `7.2`).
2. No `README.md`, remover toda referência a "item 6 atual"/"item 6" como origem das opções (`2637`, `2642`, `2742`, `2801`, `2802`, `2804`) e apontar explicitamente o caminho no JAR (`llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, seção canônica), com instrução de montar o segundo fragmento no formato do item 7 do Tipo 1 textualmente equivalente ao bloco `7. OPÇÕES DO ARCHETYPE`.
3. Reescrever a instrução do Tipo 2 para deixar explícito que "não transcrever a lista" se refere apenas ao prompt curto (primeiro fragmento), e não ao segundo fragmento velado — que deve reproduzir o bloco de opções com as respostas e defaults.
4. Atualizar a documentação histórica da feature 039 (ou marcar como histórica/superseded, sem reescrever silenciosamente o histórico) para não propagar a referência quebrada.

**Alternatives** (optional):
- **Empacotar a lista canônica diretamente no Tipo 2 (cauda do prompt curto)**: elimina a dependência de documento externo, mas contraria o objetivo de prompt curto/sem transcrição e aumenta o tamanho do Tipo 2 — trade-off desfavorável.
- **Fazer o Tipo 2 apontar para o bloco do Tipo 1 do README do repositório do EDA**: simples, mas quebra o requisito de portabilidade no uso externo (o prompt deve rodar fora do repositório do archetype), então inviável como fonte principal.
- **Duplicar a lista canônica em um novo arquivo dedicado no JAR** (ex.: `.../06-.../opcoes-do-archetype.txt`) referenciado pelo README e pelo procedimento: reduz acoplamento com a tabela §3 existente, porém adiciona um arquivo ao JAR e um artefato a manter sincronizado.

**Files likely to change**:
- `README.md`
- `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md` (ou novo recurso no JAR, se for adotada a alternativa de arquivo dedicado)
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy`
- `specs/039-opcao-de-questions-via-agente-nas/spec.md`
- `specs/039-opcao-de-questions-via-agente-nas/research.md`
- `specs/039-opcao-de-questions-via-agente-nas/plan.md`
- `specs/039-opcao-de-questions-via-agente-nas/quickstart.md`
- `specs/039-opcao-de-questions-via-agente-nas/tasks.md`
- `specs/039-opcao-de-questions-via-agente-nas/data-model.md`
- `specs/039-opcao-de-questions-via-agente-nas/contracts/interactive-collection-contract.md`
- `specs/039-opcao-de-questions-via-agente-nas/contracts/readme-prompt-contract.md`
- `specs/039-opcao-de-questions-via-agente-nas/_gen/*`

**Tests to add or update**:
- Atualizar `PromptTypeContractTest.groovy` check 2.4/2.6/5.4: remover a exigência de "item 6 atual"; validar que o Tipo 2 **não** contém `item 6 atual` nem referência a `item 6` como origem de opções.
- Novo check: o Tipo 2 aponta uma fonte explícita e alcançável no JAR (caminho do recurso em `src/main/resources/...`) para a lista de opções.
- Novo check: o recurso referenciado existe no classpath/JAR e contém as 19 linhas/18 flags com rótulos, defaults, ordem e campos de resposta livre textualmente equivalentes ao bloco `7. OPÇÕES DO ARCHETYPE` do Tipo 1.
- Novo check: a instrução de "não transcrever" está claramente associada ao prompt curto/primeiro fragmento, sem proibir a reprodução no segundo fragmento velado; a exigência de equivalência textual permanece.
- Manter/rodar checks de regressão do Tipo 1 (19 linhas/18 flags, subitens 7.1–7.5), `SpecFlagOptionsContractTest.groovy`, `ReadmeConsistencyTest.groovy` e demais suítes do runner.
- Verificar que o procedimento no JAR permanece coerente (sem referências `6.1`/`6.2` no `02/06`) e que nenhum teste existente de integridade do JAR/procedimento quebra.

## Risks & Considerations

- O `02/06` é parte do procedimento empacotado no JAR; alterar a tabela/rótulos exige conferir se outras suítes de contrato ou o contrato de parada `STOP-OPT-01` dependem do texto atual (o parser do procedimento lê o spec, não a tabela, mas há testes de documentação do JAR).
- A equivalência textual é sensível a espaços, aspas, maiúsculas e rótulos (`This is my Archetype` com aspas vs sem; `false` vs `False`); qualquer fonte canônica precisa ser idêntica ao bloco do Tipo 1, não apenas semanticamente equivalente.
- A falha é silenciosa por design no procedimento (ausência de `OPÇÕES` = defaults), então o teste precisa travar a referência e a equivalência, não apenas a presença de palavras-chave.
- Há deriva de numeração de linhas entre o relato (`6f562c8`) e o HEAD (`eb8ca9e`); a correção deve localizar por conteúdo/marcadores, não por número de linha fixo.
- A documentação em `specs/039-...` é registro histórico da feature já integrada; alinhar ou marcar como histórica evita reabrir ambiguidade, mas não deve alterar o contrato vigente no README.
- A instrução "não transcreva a lista" precisa de redação inequívoca para não induzir o agente a omitir o bloco no segundo fragmento velado.

## Open Questions

- [NEEDS CLARIFICATION: a fonte canônica deve ser a própria tabela §3 de `06-resolver-as-opcoes-de-flags.md` alinhada ao bloco do Tipo 1, ou um novo recurso dedicado no JAR com a transcrição exata do bloco?]
- [NEEDS CLARIFICATION: a documentação histórica de `specs/039-...` deve ser corrigida ou apenas marcada como superseded/histórica?]
- [NEEDS CLARIFICATION: há restrição de não alterar `src/main/resources` (procedimento/JAR) nesta correção, ou a fonte canônica no JAR é permitida?]
