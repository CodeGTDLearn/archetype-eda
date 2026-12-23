# Bug Assessment: Prompt Tipo 2: coleta sequencial sem abas, preflight de agente ausente e estilização indefinida

- **Slug**: prompt-tipo2-perguntas-agrupadas
- **Created**: 2026-12-23
- **Source**: pasted text (sem URL)
- **Verdict**: valid
- **Severity**: medium

## Report (verbatim or summarized)

Relato colado pelo operador (itens 1–12), verificado contra o estado atual do repositório (HEAD `8a110da`, branch de trabalho `bugfix/nomes-dos-switches-de-relatorio` antes do hook de avaliação; `git status` limpo). Não há URL, então a política de URL não se aplica.

Pontos centrais do relato:

- O item 9 do bloco **Tipo 2** do tópico `PROMPT PARA MANEJO DO AGENTE (OpenCode)` (`README.md`) e a fonte canônica no JAR (`06-resolver-as-opcoes-de-flags.md`, §9) usam redação sequencial (`uma pergunta por opção`, `uma por vez`, `sem pular opções`), sem exigir que todas as perguntas sejam enviadas juntas em uma única chamada da ferramenta de questões.
- Na prática, no OpenCode, o agente pode interpretar isso como uma chamada por pergunta, produzindo formulário sequencial (`Opção 9 de 19`, depois `Opção 2 de 19`, etc.), sem abas horizontais, sem `Confirm` e sem possibilidade de voltar e alterar respostas.
- O bloco Tipo 2 não verifica se o prompt está sendo executado no agente de execução e não define regras de estilização para as perguntas, gerando apresentação inconsistente.
- O relato propõe como correção: chamada única com as 19 perguntas da lista canônica (uma pergunta por opção, na ordem do bloco, sem pular opções), abrindo uma aba horizontal por pergunta mais a aba final `Confirm`, com navegação `Tab`/`Shift+Tab` ou setas e retorno antes de confirmar; preflight de agente de execução com a pergunta exata `Você precisa mudar para agente de execução. Posso mudar?` e opções literais `Sim`/`Não`; e guia de estilização em texto simples nos campos aceitos pela ferramenta de questões, sem contaminar o segundo fragmento velado.
- O relato também define fallback em texto (quando a ferramenta de questões não existe ou não aceita várias perguntas em uma chamada), tratamento pós-`Confirm` de respostas inválidas e conflitos de mutabilidade (nova chamada única ou agrupada), alteração restrita da prosa da §9 no arquivo do JAR, novos checks em `PromptTypeContractTest.groovy` (3.7, 3.8, 3.9 e 6.9) e verificação automatizada/manual.

Conferência de evidências no repositório atual:

| Afirmação do relato | Evidência no HEAD atual |
|---|---|
| README manda perguntar cada opção com `uma pergunta por opção` | `README.md:2802` |
| README diz `Cobertura: pergunte todas as opções do archetype, uma por vez, sem pular nenhuma.` | `README.md:2807` |
| Fonte canônica no JAR diz `Pergunte uma opção por vez, na ordem do bloco, sem pular opções.` | `06-resolver-as-opcoes-de-flags.md:113` |
| Item 9 do Tipo 2 não tem preflight de agente de execução | `README.md:2793-2812` (nenhum agente `build`/equivalente, `Shift+Tab`, `<leader>a` ou pergunta de troca) |
| Item 9 do Tipo 2 não tem regras de estilização das perguntas | `README.md:2793-2812` (sem `header`, `question`, `options[].label`, `options[].description`, limite de 30 caracteres, proibição de Markdown/HTML/ANSI etc.) |
| Fallback só cobre ferramenta indisponível, não ferramenta que não aceita várias perguntas | `README.md:2803` |
| Testes atuais não cobrem chamada agrupada, preflight, estilização nem §9 sem a frase antiga | `PromptTypeContractTest.groovy` termina em `6.8`; não existem `3.7`, `3.8`, `3.9`, `6.9` |
| Checks existentes citados (2.4, 2.5, 2.6, 3.5, 6.3) existem | `PromptTypeContractTest.groovy:171,172-173,174-181,203-205,266-267` |
| Procedimento tem 54 arquivos (48 Markdown e 6 JSON) e catálogo tem 29 flags | contagem read-only confirmada: 54/48/6 em `src/main/resources/llm-maven-flags-inference`; 29 `property-*.xml` em `src/main/resources/META-INF/maven/archetype_metadata_required_properties` |
| Bloco Tipo 2 é mais curto que o Tipo 1 | `README.md:2744-2813` (70 linhas) contra `README.md:2648-2738` (91 linhas) |

Observação de plataforma: o comportamento de UI do OpenCode descrito no relato (uma chamada com várias perguntas no array `questions` abre abas horizontais mais `Confirm`; chamada com uma única pergunta é submetida imediatamente e não oferece retorno; campos aceitos `header`, `question`, `options[].label`, `options[].description`, `multiple`, `custom`; limite de 30 caracteres no `header`; `Type your own answer` automático) é premissa do relato sobre o ambiente OpenCode. Não é verificável por teste automatizado deste repositório; a verificação manual no OpenCode está prevista no item 11 do relato.

## Symptom

Ao executar o Tipo 2 no OpenCode, o agente pode tratar `uma por vez` como autorização para uma chamada/pergunta por opção, abrindo formulários sequenciais sem abas, sem `Confirm` e sem volta para alterar respostas; além disso, o prompt não verifica se o agente atual é o de execução nem define regras de estilização das perguntas. Esperado: uma única chamada com as 19 perguntas da lista canônica (uma por opção, na ordem, sem pular), abas horizontais com `Tab`/`Shift+Tab` ou setas e `Confirm`; preflight de agente de execução quando necessário; e guia de estilo em texto simples que não contamine o segundo fragmento velado.

## Reproduction

Defeito de contrato textual — reproduzível por inspeção (não há falha de runtime):

1. Abrir `README.md` no tópico `Prompt para Manejo do Agente (OpenCode)` (`README.md:2627` em diante) e localizar o bloco Tipo 2 entre cercas ```` ```text ```` (`README.md:2744-2813`).
2. Ler o item 9 `INSTRUÇÕES DE EXECUÇÃO (PARA O AGENTE)` (`README.md:2793-2812`):
   - `README.md:2802`: `Use o sistema padrão de questões do agente como prioridade e pergunte cada opção da lista canônica (seção 9 do 06-resolver-as-opcoes-de-flags.md), na ordem do bloco de opções, uma pergunta por opção e sem pular opções; a mesma sequência de respostas produz as mesmas perguntas e o mesmo segundo fragmento velado.`
   - `README.md:2807`: `Cobertura: pergunte todas as opções do archetype, uma por vez, sem pular nenhuma.`
   - Não há menção a chamada única agrupada, abas horizontais, `Confirm`, navegação `Tab`/`Shift+Tab`, proibição de chamada por pergunta, preflight de agente de execução nem regras de estilização.
3. Ler a fonte canônica no JAR, `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9 (`linhas 106-153`), em especial a linha 113: `- Pergunte uma opção por vez, na ordem do bloco, sem pular opções.`
4. Ler `src/test/archetype-post-generate/PromptTypeContractTest.groovy`: o check `3.5` (`linhas 203-205`) só exige os literais soltos `ordem do bloco de opções`, `uma pergunta por opção`, `sem pular opções` e `todas as opções`; não existem checks `3.7`, `3.8`, `3.9` nem `6.9`.
5. Reprodução manual no OpenCode (relatada; não executada nesta avaliação somente leitura): abrir o Tipo 2 no agente `plan`, observar a ausência da pergunta de preflight `Você precisa mudar para agente de execução. Posso mudar?` e, na coleta, formulários sequenciais (`Opção N de 19`) em vez de uma única chamada com 19 abas mais `Confirm`; observar também ausência de padrão visual nas perguntas.

## Suspected Code Paths

- `README.md:2793-2812` — item 9 do bloco Tipo 2; contém o contrato de coleta interativa. Defeitos diretos em `README.md:2802` (não exige chamada única e permite interpretação de uma chamada por pergunta) e `README.md:2807` (`uma por vez`). Ausência de preflight de agente de execução e de estilização em todo o item 9. Fallback parcial em `README.md:2803`; validação em `README.md:2804-2806`; regras do segundo fragmento velado em `README.md:2808-2812` (a Preservar e complementar com o tratamento pós-`Confirm`).
- `README.md:2744-2813` — bloco Tipo 2 completo (70 linhas no HEAD); `README.md:2648-2738` — bloco Tipo 1 (91 linhas) e `README.md:2694-2725` — bloco `7. OPÇÕES DO ARCHETYPE` do Tipo 1, referência textual do segundo fragmento velado (não alterar o Tipo 1).
- `README.md:2735` — linha genérica do Tipo 1 sobre `questions`; permanece inalterada (escopo proíbe alterar Tipo 1).
- `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md:106-153` — §9 `Fonte canônica do prompt curto (Tipo 2)`; frase defeituosa em `:113`; bloco `text` das 19 linhas em `:120-153` (deve permanecer textualmente equivalente ao bloco do Tipo 1 — check 6.3). Seções 1–8 (`:9-104`), tabelas (`:34-54`), paradas `STOP-OPT-01` (`:22,59,79-80`) não devem ser alteradas.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy:171` — check 2.4: `!tipo2.contains("(Default: ")` (proíbe `(Default: ` no bloco Tipo 2).
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy:172-173` — check 2.5: exige `tipo2.readLines().size() < tipo1.readLines().size()` (hoje 70 < 91).
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy:174-181` — check 2.6: exige referência à fonte canônica (`06-resolver-as-opcoes-de-flags.md`, `seção 9`, `OPÇÕES DO ARCHETYPE`, `item 7`, `tipo 1`) e ausência de `item 6` fora de `CONTRATO JSON (item 6)` e de `item 6 atual`.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy:189-207` — checks 3.1–3.6 (Fase 3); `3.5` em `:203-205` exige uma pergunta por opção; `3.6` em `:206-207` exige determinismo.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy:212-249` — checks da Fase 4 (segundo fragmento velado) e Fase 5 (conferência final, pendências, pergunta única de visualização).
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy:254-284` — checks da Fase 6 (fonte canônica no JAR); `6.3` em `:266-267` exige equivalência textual do bloco canônico com o bloco do Tipo 1; `6.8` em `:282-284` delimita a regra de não transcrever; não há `6.9`.
- `src/test/groovy/run-archetype-post-generate-tests.groovy:62` — `PromptTypeContractTest.groovy` já está registrado no runner; não deve ser necessário alterar o runner.
- `specs/039-opcao-de-questions-via-agente-nas/contracts/interactive-collection-contract.md:16,41` e demais documentos históricos da 039 — descrevem o contrato anterior (`uma pergunta por opção`, sem chamada única); fora do escopo desta correção por decisão expressa do relato (não alterar specs históricas 039).

## Root Cause Hypothesis

Confiança: **alta**. O defeito decorre de três lacunas de contrato textual, todas visíveis no HEAD:

1. **Redação sequencial ambígua**: `README.md:2802` (`uma pergunta por opção`), `README.md:2807` (`uma por vez`) e `06-resolver-as-opcoes-de-flags.md:113` (`Pergunte uma opção por vez`) não exigem que todas as perguntas sejam enviadas juntas em uma única chamada da ferramenta de questões. No OpenCode (conforme o relato), apenas uma chamada com várias perguntas no array `questions` cria abas horizontais com uma aba por pergunta e a aba final `Confirm`, permitindo voltar; uma chamada com pergunta única é submetida imediatamente e não oferece navegação para voltar. A redação atual, portanto, induz o formulário sequencial `Opção N de 19` e impede edição de respostas anteriores.
2. **Ausência de preflight de agente**: o item 9 não verifica se o prompt está sendo executado no agente de execução (`build` no OpenCode ou equivalente). O agente não possui ferramenta nativa para trocar o próprio perfil; a troca depende do operador (`Shift+Tab` ou `<leader>a`) e de nova mensagem para retomar, mas esse contrato não está escrito.
3. **Ausência de guia de estilização compatível com a ferramenta**: não há regras para usar apenas texto simples nos campos realmente aceitos (`header`, `question`, `options[].label`, `options[].description`, além de `multiple` e `custom` quando expostos), respeitar o limite de 30 caracteres do cabeçalho, evitar emoji nas abas, numeração manual duplicada, opção manual de resposta livre, Markdown/HTML/ANSI e `multiple: true` nas perguntas exclusivas. Também faltam: cobertura do fallback para ferramenta que não aceita várias perguntas em uma chamada (com todas as perguntas numeradas de uma só vez), tratamento pós-`Confirm` de respostas inválidas/conflito de mutabilidade em nova chamada única ou agrupada, e regra explícita de que o estilo não contamina o segundo fragmento velado.

Os testes atuais não fecham essas lacunas: `3.5` aceita palavras-chave soltas e não distingue chamada única de chamada por pergunta; não existem `3.7`, `3.8`, `3.9` nem `6.9`. A frase defeituosa da §9 foi congelada como fonte canônica sem teste que a proíba.

Severidade **média**: impacto alto de usabilidade e consistência no fluxo interativo do Tipo 2 (caminho principal da coleta de opções), mas sem risco de dados, execução, build ou catálogo; a correção fica restrita a documentação/contrato, uma linha de prosa no recurso do JAR e testes, sem alterar lógica de pré-processamento, processamento ou pós-processamento.

## Proposed Remediation

**Preferred**: aplicar a correção em três arquivos, respeitando os limites de escopo do relato:

### 1. `README.md` — item 9 do bloco Tipo 2 (`README.md:2793-2812`)

**a) Preflight do agente de execução (antes das regras de coleta):**

- Exigir que o prompt seja executado no agente de execução; no OpenCode, citar o agente `build` ou o equivalente do ambiente.
- Se o agente atual não for o de execução, fazer **uma pergunta única** pelo sistema de questões (separada da chamada das 19 opções):
  - `header` curto: `Agente`
  - texto exato: `Você precisa mudar para agente de execução. Posso mudar?`
  - opções literais: `Sim` e `Não`
  - resposta fora dessas opções: refazer a pergunta.
- Se a resposta for `Sim`: informar que o agente não troca o próprio perfil sozinho; orientar o operador a trocar para o agente de execução usando `Shift+Tab` ou `<leader>a` no OpenCode (ou atalho equivalente); **aguardar uma nova mensagem do operador** antes de continuar.
- Se a resposta for `Não`: encerrar sem executar o fluxo.
- Se a ferramenta de questões não estiver disponível no agente atual: fazer o mesmo preflight em texto no chat.
- Se o agente já estiver no agente de execução: **não** fazer a pergunta; seguir o fluxo normalmente.

**b) Coleta em chamada única e abas horizontais:**

- Manter o sistema padrão de questões do agente como prioridade e enviar, em **uma única chamada**, todas as perguntas da lista canônica da §9 do `06-resolver-as-opcoes-de-flags.md`, na ordem do bloco de opções, **uma pergunta por opção**, **sem pular opções** (todas as opções do archetype).
- Explicar que a chamada única abre uma aba horizontal por pergunta e uma aba final `Confirm`, com navegação por `Tab`/`Shift+Tab` ou setas, permitindo voltar e alterar respostas antes de confirmar.
- Proibir expressamente fazer uma chamada por pergunta ou perguntar uma opção após a outra em chamadas separadas.
- Manter a regra de determinismo: a mesma sequência de respostas produz as mesmas perguntas e o mesmo segundo fragmento velado.

**c) Estilização das perguntas (somente nas perguntas da ferramenta):**

- O sistema de questões do OpenCode aceita apenas **texto simples** nos campos `header`, `question`, `options[].label` e `options[].description`, além de `multiple` e `custom` quando expostos pela ferramenta; não é possível controlar cor, fonte, alinhamento, layout, Markdown rico, HTML ou ANSI.
- A ferramenta numera as opções automaticamente e já oferece `Type your own answer`; portanto, os rótulos não devem conter numeração manual nem opção manual de resposta livre.
- `header`: máximo de 30 caracteres, valor recomendado até 12, único e determinístico, sem emoji nas abas para não alargar a fileira de 19 abas. Padrão aceitável (19 cabeçalhos, um por opção): `7.1 Testes`, `7.1 Binding`, `7.2 Properties`, `7.2 Default`, `7.2 Validação`, `7.2 Lista`, `7.2 Mapa`, `7.2 Imutável`, `7.2 Mutável`, `7.3 Java`, `7.3 Formato`, `7.3 Lombok`, `7.3 Log`, `7.3 Dependências`, `7.4 Git`, `7.4 URL`, `7.4 Branch`, `7.5 Porta`, `7.5 Descrição`.
- Texto da pergunta (`question`): padrão `<emoji do grupo> <seção> • <rótulo> (padrão: <valor>)`, usando `(padrão: ...)` e **nunca** `(Default: ...)` no bloco Tipo 2 (o check 2.4 proíbe o literal `(Default: `). Emojis de grupo sugeridos: 🧪 Testabilidade, 🧩 Externalização de Properties, 🛠️ Build e Formato, 🌿 Git, 📝 Metadados.
- Rótulos das opções (`options[].label`): símbolo semântico + texto curto, por exemplo `✅ Sim — marcar [X]` e `⬜ Não — manter padrão`.
- Descrições (`options[].description`): trazer efeito ou default, por exemplo `Valor: mutable` ou `Mantém: none - sem filtro`; nas duas perguntas de mutabilidade, avisar que são exclusivas entre si, com exemplos como `Exclusivo com 7.2.4 Imutável` e `Exclusivo com 7.2.5 Mutável`.
- Não usar `multiple: true` nas perguntas exclusivas; a seleção deve permanecer única. Se `custom` estiver exposto, pode-se usar `custom: false` somente nas opções que não aceitam texto livre e `custom: true` nas cinco de texto livre (porta, URL, branch, descrição e dependências), mas o contrato **não deve depender** disso.
- Nas cinco opções de texto livre, o texto da pergunta deve informar formato, faixa e default, com o valor digitado em `Type your own answer`.
- A estilização vale somente para as perguntas da ferramenta e **não pode contaminar o segundo fragmento velado**, que deve permanecer exatamente no formato do item 7 do Tipo 1, sem emojis ou símbolos extras, com `[X]` e `(Default: ...)` originais.
- O estilo deve ser cosmético e degradável: se o agente ou a ferramenta não suportar emoji ou descrição, usar o texto simples equivalente sem perder ordem, opções ou semântica.

**d) Fallback, validação, conflitos e cobertura:**

- Manter o fallback para quando a ferramenta de questões não existir **ou** não aceitar várias perguntas em uma chamada: perguntar em texto no chat, apresentar todas as perguntas numeradas de uma só vez, não perguntar uma por mensagem, aguardar a resposta completa do usuário, manter o mesmo padrão visual e aplicar as mesmas regras de validação, conflito e default.
- Manter as regras de validação dos campos de texto livre: porta entre 1 e 65535; URL http/https; branch sem espaços; descrição não vazia; dependências no formato `groupId:artifactId:version[:scope]` separadas por vírgula; resposta fora do padrão refaz a pergunta.
- Como a chamada única só retorna as respostas após o `Confirm`, tratar respostas inválidas ou conflitos de exclusividade **depois**: se houver apenas uma pendência, fazer nova chamada única; se houver mais de uma, fazer nova chamada agrupada com abas; se continuar sem resposta, aplicar o valor padrão antes de montar o segundo fragmento.
- Cobertura: todas as opções do archetype são enviadas na mesma chamada, uma pergunta por opção, sem pular nenhuma.
- Preservar as palavras-chave já exigidas pelos testes existentes: `ordem do bloco de opções`, `uma pergunta por opção`, `sem pular opções`, `todas as opções`, `mesma sequência de respostas`, `segundo fragmento`, `valor padrão`, `refaz a pergunta`, `pendente`, `se continuar sem resposta`, `valor padrão antes de montar`, `pergunta única`, `após a conferência final`, `ver o fragmento velado`, `uma única vez por ciclo`, `contrato json (item 6)`, `pasta de destino (item 8)`, `posição do item 7`, `[X]`, `não transcreva a lista no prompt curto`, `não se aplica ao segundo fragmento`, entre outros literais verificados no arquivo de teste.

### 2. `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md` — §9 (linha 113)

Substituir apenas a linha:

> `- Pergunte uma opção por vez, na ordem do bloco, sem pular opções.`

por instrução equivalente a:

> `- Envie todas as perguntas em uma única chamada do sistema de questões, na ordem do bloco, uma pergunta por opção e sem pular opções; a chamada única abre abas horizontais e permite voltar antes de confirmar.`

Não alterar o bloco `text` das 19 linhas (`:120-153`), as tabelas (`:34-54`), as seções 1–8 (`:9-104`) nem as paradas `STOP-OPT-01` (`:22,59,79-80`), preservando a equivalência textual com o bloco do Tipo 1 (check 6.3) e a contagem de 54 arquivos (48 Markdown e 6 JSON).

### 3. `src/test/archetype-post-generate/PromptTypeContractTest.groovy`

Manter todos os checks atuais, inclusive `3.5`, e acrescentar:

- **Check 3.7**: validar chamada única agrupada, abas horizontais, `Tab`/`Shift+Tab`, `Confirm`, proibição de chamada por pergunta e fallback com todas as perguntas numeradas de uma só vez (uma única mensagem).
- **Check 3.8**: validar agente de execução (`build` ou equivalente), a pergunta exata `Você precisa mudar para agente de execução. Posso mudar?`, opções literais `Sim` e `Não`, orientação de troca por `Shift+Tab` ou `<leader>a`, regra de aguardar nova mensagem e regra de pular o preflight quando já estiver no agente de execução. Usar literais delimitados/regex com fronteira ou aspas, não substrings soltas, para evitar que `sim` case com `assim` ou que `tab` case com `tabela`.
- **Check 3.9**: validar cabeçalho com limite de 30 caracteres, texto simples, ausência de Markdown/HTML/ANSI, proibição de numeração manual, uso de descrição, `Type your own answer` sem opção manual, ausência de `multiple: true` nas perguntas exclusivas e regra de que a estilização não se aplica ao segundo fragmento velado.
- **Check 6.9**: validar que o documento canônico não contém mais `Pergunte uma opção por vez` e que a §9 contém `única chamada` e referência a abas.
- Continuar passando: `2.4` (sem `(Default: ` no bloco Tipo 2), `2.5` (Tipo 2 mais curto que Tipo 1), `2.6` (sem referência antiga a item 6), `6.3` (equivalência textual do bloco canônico com o bloco do Tipo 1), `6.4` (19 linhas no bloco canônico) e demais checks.

Verificação automatizada esperada: `mvn -B clean test`; depois `mvn -B clean install "-Darchetype.test.skip=true"`; depois `mvn -B clean integration-test`; opcionalmente após o install, `mvn -B test "-Deda.verify.installed.jar=true"`. Conferir `PromptTypeContractTest` com `ALL CHECKS PASSED`, 54 arquivos no procedimento (48 Markdown e 6 JSON), 29 flags no catálogo, e ausência de alteração em `pom.xml`, `archetype-resources/`, bloco Tipo 1 e seções 1–8 do `06-resolver-as-opcoes-de-flags.md`.

### Verificação manual no OpenCode (resumo do item 11 do relato)

- Abrir o Tipo 2 no agente `plan` e confirmar a pergunta `Você precisa mudar para agente de execução. Posso mudar?` com `Sim`/`Não`; testar resposta inválida refazendo a pergunta; responder `Sim`, confirmar que o agente orienta a troca e aguarda; trocar para o agente `build` e confirmar que o preflight não se repete.
- Confirmar uma única chamada com 19 perguntas e 19 abas horizontais mais `Confirm`; cabeçalhos com até 30 caracteres e sem emoji; navegação com `Tab`/`Shift+Tab` e setas; retorno a uma pergunta anterior com alteração da resposta antes do `Confirm`; numeração automática sem duplicação; ausência de opção manual `Type your own answer`; presença dos emojis de grupo, de `(padrão: ...)`, de opções com ✅/⬜ e de descrições com default e aviso de exclusividade.
- Testar conflito marcando as duas linhas de mutabilidade e verificar que o agente detecta o conflito e refaz as pendências em nova chamada agrupada; testar resposta inválida em campo de texto livre e campo sem resposta com aplicação do default.
- Confirmar que o segundo fragmento velado permanece no formato exato do Tipo 1, sem emojis ou símbolos de estilo, com `[X]` e `(Default: ...)`; confirmar a pergunta única de visualização após a conferência final; simular a ferramenta de questões indisponível para conferir o fallback com todas as perguntas numeradas em uma única mensagem.

**Alternatives** (optional):

- **Manter apenas a correção no README e deixar a §9 do JAR como está**: menor escopo, mas a fonte canônica continuaria dizendo `Pergunte uma opção por vez`, contradizendo o Tipo 2 e falhando o check 6.9; trade-off desfavorável.
- **Extrair o guia de estilo para um novo arquivo no JAR**: reduziria o tamanho do Tipo 2, mas amplia o escopo para um novo recurso empacotado (além dos três arquivos autorizados) e aumenta a manutenção; contraria os limites do relato.
- **Reperguntar pendências sequencialmente após o `Confirm`**: mudança menor, mas não cumpre a exigência de nova chamada agrupada com abas quando há mais de uma pendência; trade-off desfavorável.

**Files likely to change**:
- `README.md`
- `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy`

**Tests to add or update**:
- `PromptTypeContractTest.groovy` — checks 3.7 (chamada única, abas, `Confirm`, proibição de chamada por pergunta, fallback agrupado em texto), 3.8 (preflight do agente de execução com literais delimitados), 3.9 (estilização em texto simples, limite de 30, sem numeração manual, `Type your own answer`, sem `multiple: true` nas exclusivas, isolamento do segundo fragmento velado) e 6.9 (remoção de `Pergunte uma opção por vez` na §9; presença de `única chamada` e abas).
- Manter e confirmar os checks existentes 2.4, 2.5, 2.6, 3.5, 3.6, 4.x, 5.x, 6.1–6.8.
- Verificação automatizada completa: `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e, após o install, opcionalmente `mvn -B test "-Deda.verify.installed.jar=true"`.

## Risks & Considerations

- **Largura da fileira de 19 abas** em terminais estreitos: mitigada por cabeçalhos curtos (recomendado até 12 caracteres) e sem emoji.
- **Variação de largura de emojis** conforme o terminal: o estilo é cosmético e opcional; degradar para texto simples equivalente sem perder ordem, opções ou semântica.
- **Validação de conflito apenas após o `Confirm`**: mitigada por aviso prévio nas descrições das duas perguntas de mutabilidade e por nova chamada agrupada com abas para as pendências.
- **Impossibilidade de editar respostas dentro da mesma chamada após o `Confirm`**: exige nova chamada para pendências/conflitos; o fluxo deve prever isso.
- **Troca de agente não é programática no OpenCode**: depende do operador (`Shift+Tab` ou `<leader>a`) e de nova mensagem para retomar; o agente deve pausar e aguardar, sem tentar trocar o próprio perfil.
- **Campo `custom` não garantido** em todo schema ou ferramenta: não pode ser dependência do contrato nem dos testes; a orientação deve ser condicional.
- **Alteração da §9 em recurso empacotado no JAR**: limitada à prosa da §9; não altera lógica de pré-processamento, processamento ou pós-processamento; preservar 54 arquivos (48 Markdown e 6 JSON) e 29 flags; suítes de procedimento/JAR (ex.: `ProcedureContractTest`, `ProcedureEntryRenameContractTest`, `MetadataContractTest`) devem continuar passando.
- **Restrições de formato impostas pelos testes atuais**: o check 2.4 proíbe o literal `(Default: ` em qualquer ponto do bloco Tipo 2, então nem exemplos de proibição podem escrevê-lo; usar `(padrão: ...)`. O check 2.5 exige Tipo 2 estritamente mais curto que Tipo 1 (hoje 70 < 91 linhas; margem de 20 linhas) — a prosa nova deve ser concisa ou reaproveitar linhas. O extrator de blocos `text` do teste não suporta cercas aninhadas dentro do bloco Tipo 2, e `extractNumberedItems` captura linhas iniciadas por `^(\d)\.\s+` na coluna 0; evitar linhas numeradas nesse formato dentro do item 9 para não quebrar o check 2.2. O check 2.6 proíbe `item 6` fora do literal `CONTRATO JSON (item 6)`.
- **Verificação de UI dependente do OpenCode**: chamada única com abas/`Confirm`, comportamento de pergunta única e troca de agente não são verificáveis por teste automatizado deste repositório; precisam da verificação manual descrita no item 11 do relato.
- **Documentação histórica da 039**: permanece com a redação antiga (`uma pergunta por opção`) por decisão expressa de não alterar `specs/039-opcao-de-questions-via-agente-nas/`; não deve ser tratada como fonte canônica vigente nesta correção.

## Open Questions

- [NEEDS CLARIFICATION: os 19 cabeçalhos, os emojis de grupo, o texto exato das descrições e os exemplos de exclusividade (`Exclusivo com 7.2.4 Imutável` / `Exclusivo com 7.2.5 Mutável`) devem ser literais obrigatórios nos testes ou apenas exemplos/validação estrutural (limite de 30 caracteres, texto simples, presença de descrição)? O relato os apresenta como padrão/exemplos e o check 3.9 descrito é estrutural.]
- [NEEDS CLARIFICATION: no fallback em texto no chat, qual numeração/rótulo exato deve ser usado para manter o `mesmo padrão visual` (por exemplo, 19 perguntas numeradas 1–19 com seção, default e aviso de exclusividade), e isso deve ser fixado por teste ou apenas por inspeção manual?]
- [NEEDS CLARIFICATION: confirmar se os exemplos de numeração de exclusividade (`7.2.4 Imutável`, `7.2.5 Mutável`) correspondem à numeração efetiva das 19 perguntas ou se devem ser ajustados à posição real das linhas de mutabilidade no bloco.]
