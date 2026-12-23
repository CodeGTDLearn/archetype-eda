# Bug Assessment: Prompt Tipo 2 pergunta opções condicionais mesmo com a flag pai desligada

- **Slug**: prompt-ao-agente-tipo2-omissao-de-opcoes-condicionais
- **Created**: 2026-12-23
- **Source**: pasted text (sem URL)
- **Verdict**: valid
- **Severity**: medium

## Report (verbatim or summarized)

Relato colado pelo operador (itens 1–8.1), sem URL; a política de URL não se aplica.

Resumo do relato:

- O `README.md` contém o prompt **Tipo 2 — Prompt curto com opções perguntadas pelo agente**, que prescreve informações de pré-processamento ao archetype e entrega as opções do archetype para serem perguntadas ao usuário via sistema de indagação horizontalizado do agente.
- Existem perguntas que eliminam outras: se uma flag pai for desligada/`false`, nenhuma pergunta filha dependente dela deve ser feita.
- Exemplos citados:
  - desligar a externalização de properties (`enable_binding_external_properties = false`) deve impedir as perguntas de binding default, validação, lista, mapa e mutabilidade;
  - desligar o suporte a Git (`enable_git_support = false`) deve impedir as perguntas de URL do remoto e branch.
- No estado atual do sistema, mesmo escolhendo não usar Git, as perguntas relacionadas a Git continuam sendo exibidas nos questionamentos horizontalizados.
- O relato acrescenta que já existe um catálogo de flags que mostra a dependência de uma flag pela outra; esse catálogo é a referência para decidir quando flags filhas devem ser exibidas ou não em função da flag pai estar acionada.

Conferência de evidências no repositório atual:

| Afirmação do relato | Evidência no estado atual |
|---|---|
| O Tipo 2 manda enviar todas as 19 perguntas em uma única chamada, sem pular opções | `README.md:2803` — `envie, em uma única chamada, as 19 perguntas ... uma pergunta por opção e sem pular opções, cobrindo todas as opções do archetype` |
| A cobertura repete a obrigação de enviar todas as opções na mesma chamada | `README.md:2812` — `Cobertura: todas as opções do archetype são enviadas na mesma chamada, uma pergunta por opção, sem pular opções.` |
| A fonte canônica no JAR também exige todas as perguntas em única chamada | `06-resolver-as-opcoes-de-flags.md:111-113` — `19 linhas e 18 flags`; `Envie todas as perguntas em uma única chamada ... sem pular opções` |
| O grafo A5 já declara as dependências pai/filho | `05-grafo-de-dependencias-das-flags.md:14-23` — 8 arestas, incluindo `enable_git_support -> git_repo_url/git_repo_branch` e a cadeia de binding |
| O A5 declara condições de conjunto para binding | `05-grafo-de-dependencias-das-flags.md:25-31` — sub-módulos de binding, duplo pai de `enable_binding_external_properties_tests` e condição de `binding_external_properties_mutability` |
| O A5 não define regra de visibilidade/omissão das perguntas do Tipo 2 | `05-grafo-de-dependencias-das-flags.md:7-52` — descreve uso, arestas, condições e fechamento filho→pai, mas não a filtragem de perguntas |
| A conferência final exige perguntar todas as opções do archetype | `README.md:2816` — `faça a conferência final de todas as opções do archetype, confirmando que foram perguntadas e respondidas` |
| O fallback exige apresentar todas as perguntas numeradas de uma só vez | `README.md:2808` |
| O preflight cita `chamada das 19 opções` | `README.md:2801` |
| Os testes congelam chamada única com 19 perguntas e `sem pular opções` | `PromptTypeContractTest.groovy:208-227` (3.5 e 3.7), `:244` (3.8), `:344-350` (6.9) |

## Symptom

Ao executar o Tipo 2, o agente envia uma única chamada com as 19 perguntas da lista canônica, inclusive as perguntas filhas cuja flag pai está desligada ou cuja condição de conjunto não foi satisfeita. Na prática, mesmo com Git desligado (`enable_git_support = false`) aparecem URL do remoto e branch; mesmo com externalização de properties desligada aparecem default, validação, lista, mapa e mutabilidade. Esperado: perguntar somente as opções elegíveis segundo o grafo A5, omitindo os filhos quando o pai/condição não estiver acionado e mantendo os valores padrão no segundo fragmento velado.

## Reproduction

Defeito de contrato textual — reproduzível por inspeção (não há falha de runtime):

1. Abrir `README.md` no tópico `Prompt para Manejo do Agente (OpenCode)` e localizar o bloco **Tipo 2** (`README.md:2744-2818`), item 9 `INSTRUÇÕES DE EXECUÇÃO (PARA O AGENTE)`.
2. Ler `README.md:2803` e `README.md:2812`: o contrato manda enviar, em uma única chamada, as 19 perguntas da lista canônica, uma pergunta por opção e `sem pular opções`, cobrindo todas as opções do archetype.
3. Ler a fonte canônica no JAR (`src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md:106-118`), em especial a linha `113`, que repete `Envie todas as perguntas em uma única chamada ... sem pular opções`.
4. Ler o grafo A5 (`src/main/resources/llm-maven-flags-inference/13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md:14-31`): as arestas `enable_git_support -> git_repo_url`, `enable_git_support -> git_repo_branch`, `enable_binding_external_properties -> enable_default_binding_external_properties` (e demais filhos de binding) e as condições de conjunto existem, mas não há regra ligando essas dependências à omissão de perguntas do Tipo 2.
5. Ler `src/test/archetype-post-generate/PromptTypeContractTest.groovy`: os checks `3.5`, `3.7` e `6.9` exigem `19 perguntas`, `sem pular opções` e chamada única; o check `3.8` exige `separada da chamada das 19 opções`.
6. Reprodução manual no OpenCode (relatada; não executada nesta avaliação somente leitura): executar o Tipo 2 com todos os booleanos no padrão `false` e observar perguntas de URL/branch (Git) e de filhos de binding mesmo com os pais desligados.

## Suspected Code Paths

- `README.md:2803` — núcleo do defeito: exige `19 perguntas` em `uma única chamada` e `sem pular opções`, cobrindo `todas as opções do archetype`; deve passar a filtrar perguntas condicionais por A5.
- `README.md:2812` — `Cobertura` repete a obrigação de enviar todas as opções na mesma chamada; precisa falar em opções elegíveis/aplicáveis e omitir as não elegíveis com default.
- `README.md:2801` — preflight cita `separada da chamada das 19 opções`; ajustar para as chamadas das opções.
- `README.md:2808` — fallback manda apresentar `todas as perguntas numeradas de uma só vez`; precisa aplicar a mesma filtragem condicional por ondas/grupos.
- `README.md:2816` — conferência final exige confirmar que todas as opções foram perguntadas; precisa conferir apenas as opções aplicáveis e tratar as omitidas como default.
- `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md:106-118` — §9 canônica; linha `111` (`19 linhas e 18 flags`) descreve o bloco do fragmento velado, e linha `113` exige chamada única sem pular opções; deve referenciar A5 e a coleta condicional em ondas.
- `src/main/resources/llm-maven-flags-inference/13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md:7-52` — A5 já contém as 8 arestas e as condições de conjunto; falta a regra de visibilidade das perguntas do Tipo 2 (pai desligado/condição não satisfeita → filho não perguntado).
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy:208-227` — checks `3.5` e `3.7` congelam `19 perguntas`, `sem pular opções` e chamada única; precisam validar coleta condicional por ondas e não exigir perguntas inelegíveis.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy:228-244` — check `3.8` exige `separada da chamada das 19 opções`.
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy:344-350` — check `6.9` exige `única chamada` e `sem pular opções` na §9; precisa alinhar à nova regra condicional.
- `src/test/archetype-post-generate/FlagOptionResolutionContractTest.groovy:70-89` — valida as 8 arestas e as condições de conjunto em A5; pode ganhar check da nova seção de visibilidade sem perder as asserções existentes.
- `openspec/specs/report-display-switches/spec.md` e `specs/039-opcao-de-questions-via-agente-nas/` — documentação histórica/arquivada da feature anterior; não é fonte vigente do comportamento do prompt curto e não deve ser alterada neste ciclo.

## Root Cause Hypothesis

Confiança: **alta**. A correção anterior do Tipo 2 (`prompt-tipo2-perguntas-agrupadas`) impôs, para evitar formulários sequenciais sem abas, a regra absoluta de enviar todas as 19 perguntas em uma única chamada, `uma pergunta por opção e sem pular opções`. Essa regra foi escrita sem considerar o grafo A5 (`05-grafo-de-dependencias-das-flags.md`), que já declara as 8 arestas pai/filho e as condições de conjunto (sub-módulos de binding, duplo pai de `enable_binding_external_properties_tests` e condição de `binding_external_properties_mutability`), mas apenas para fechamento/validação, não para decidir visibilidade das perguntas. Como o contrato manda enviar tudo de uma vez e a ferramenta de questões recebe todas as perguntas antes de conhecer as respostas, o agente pergunta filhos mesmo quando o pai fica `false` (Git, properties). Os testes `3.5`, `3.7`, `3.8` e `6.9` reforçam esse comportamento estático ao exigir 19 perguntas sem pulo.

Severidade **média**: impacto direto de usabilidade e clareza na coleta interativa do Tipo 2 (perguntas irrelevantes obrigam o operador a responder ou ignorar abas que não deveriam existir), porém sem risco de dados, build, geração ou catálogo; a correção fica restrita a contrato documental no README/JAR, regra no A5 e testes de contrato.

## Proposed Remediation

**Preferred**: tornar a coleta do Tipo 2 condicional conforme o grafo A5, substituindo a chamada estática das 19 perguntas por ondas de perguntas elegíveis:

1. **A5 (`05-grafo-de-dependencias-das-flags.md`)**: acrescentar uma seção de visibilidade das perguntas condicionais do Tipo 2 (sem mexer nas 8 arestas nem nas condições de conjunto existentes):
   - uma pergunta filha só é exibida quando todas as suas dependências de pai/condição em A5 estão satisfeitas (pai acionado/true e condição de conjunto atendida);
   - pai desligado ou condição não satisfeita → filho **não é perguntado** e assume o valor padrão no segundo fragmento velado;
   - exemplos de aplicação: `enable_git_support` desligado omite URL/branch; `enable_binding_external_properties` desligado omite default/validação/lista/mapa/mutabilidade; `enable_default_binding_external_properties` desligado omite validação; sem sub-módulo de binding ligado, omite mutabilidade e `enable_binding_external_properties_tests`; sem pasta de testes ligada, omite `enable_binding_external_properties_tests`.
2. **`06-resolver-as-opcoes-de-flags.md` §9**: atualizar a prosa (linhas 108-118) sem alterar o bloco `text` de 19 linhas/18 flags:
   - manter a §9 como fonte canônica do bloco do segundo fragmento velado (19 linhas/18 flags);
   - substituir a regra de chamada única das 19 perguntas por coleta condicional consumindo A5 (`13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md`): primeira chamada/onda com as perguntas sem pai (raiz) e independentes; chamadas seguintes agrupadas apenas com os filhos elegíveis após as respostas das ondas anteriores; nunca perguntar filho inelegível; no fragmento velado, opções não perguntadas ficam no padrão `[ ]`/valor default e o bloco continua textualmente equivalente ao Tipo 1.
3. **`README.md` item 9 do Tipo 2**:
   - substituir `19 perguntas`/`sem pular opções, cobrindo todas as opções` por: coletar apenas as perguntas elegíveis por A5, em ondas; cada onda usa uma única chamada agrupada com abas horizontais e `Confirm` (nunca uma chamada por pergunta); proibir perguntar filhos com pai desligado/condição não atendida; manter a proibição de chamada por pergunta e a navegação `Tab/Shift+Tab`/`Confirm`;
   - ajustar o fallback (`README.md:2808`) para exibir em texto apenas as perguntas elegíveis de cada onda, não as 19 de uma vez;
   - ajustar `Cobertura` (`README.md:2812`) para "todas as opções aplicáveis/elegíveis são perguntadas; as não elegíveis não são perguntadas e recebem o valor padrão no segundo fragmento";
   - ajustar preflight (`README.md:2801`) de `separada da chamada das 19 opções` para `separada das chamadas das opções`;
   - ajustar conferência final (`README.md:2816`) para validar as opções perguntadas e preencher defaults das omitidas; manter determinismo: mesma sequência de respostas → mesmas perguntas elegíveis e mesmo segundo fragmento;
   - preservar o estilo sem emoji (já corrigido), a lista de headers apenas para perguntas exibidas e o bloco Tipo 1 intacto.
4. **Testes (`PromptTypeContractTest.groovy`)**:
   - atualizar `3.5` para ordem do bloco + uma pergunta por opção elegível + sem pular opções aplicáveis;
   - atualizar `3.7` para coleta em ondas/chamadas agrupadas (com `Confirm`/abas) e fallback agrupado por onda, removendo a exigência de `19 perguntas` fixas;
   - atualizar `3.8` para referenciar chamadas das opções (sem `19 opções`);
   - adicionar check específico de condicionalidade (ex.: `3.10`) exigindo referência a A5/`05-grafo-de-dependencias-das-flags.md`, omissão de filho com pai desligado/não elegível, exemplos Git/properties e default das opções omitidas no fragmento velado;
   - atualizar `6.9` para validar a §9 com coleta condicional por A5 e sem a exigência estática de `todas as perguntas em uma única chamada`;
   - manter `2.4` (sem `(Default: ` no Tipo 2), `2.5` (Tipo 2 mais curto que Tipo 1), `2.6`, `6.3` (bloco canônico equivalente ao Tipo 1) e `6.4` (19 linhas no bloco canônico).
5. **Teste de grafo (`FlagOptionResolutionContractTest.groovy`)**: acrescentar asserção de que A5 contém a regra de visibilidade/omissão condicional para o Tipo 2, mantendo as asserções das 8 arestas e das duas condições de conjunto.

**Alternatives** (optional):
- **Manter uma única chamada com as 19 perguntas e apenas ocultar/desabilitar visualmente as inelegíveis**: preservaria o literal de chamada única, mas a ferramenta de questões do OpenCode não oferece condicional/lógica dentro da mesma chamada; as abas continuariam existindo (mesmo que desabilitadas), contrariando o relato de não fazer as perguntas filhas; trade-off desfavorável.
- **Manter tudo em uma chamada e filtrar somente no pós-processamento**: não resolve a UX (operador continua vendo perguntas irrelevantes) e só evita aplicar respostas; não atende ao sintoma; trade-off desfavorável.
- **Perguntar uma por uma dinamicamente**: permite condicionalidade total, mas reintroduz o formulário sequencial sem abas que a correção anterior eliminou; preferível usar ondas agrupadas.

**Files likely to change**:
- `README.md`
- `src/main/resources/llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`
- `src/main/resources/llm-maven-flags-inference/13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md`
- `src/test/archetype-post-generate/PromptTypeContractTest.groovy`
- `src/test/archetype-post-generate/FlagOptionResolutionContractTest.groovy`

**Tests to add or update**:
- `PromptTypeContractTest.groovy` — checks `3.5`, `3.7`, `3.8`, novo check de condicionalidade (ex.: `3.10`) e `6.9`.
- `FlagOptionResolutionContractTest.groovy` — check da seção de visibilidade condicional em A5.
- Verificação automatizada: `mvn -B test` (ou runner `archetype-post-generate`) com `PromptTypeContractTest`, `FlagOptionResolutionContractTest`, `ProcedureContractTest`, `DestinationContractTest` e `ReadmeConsistencyTest` em `ALL CHECKS PASSED`.
- Verificação manual no OpenCode: executar o Tipo 2 com `enable_git_support=false` e confirmar ausência de URL/branch; com `enable_binding_external_properties=false` confirmar ausência de default/validação/lista/mapa/mutabilidade; com properties=true e um sub-módulo=true confirmar exibição das perguntas condicionais correspondentes e do fragmento velado com defaults das omitidas.

## Risks & Considerations

- **Conflito com o contrato de chamada única**: a regra anterior (`prompt-tipo2-perguntas-agrupadas`) exige uma única chamada com 19 perguntas; a correção precisa reescrever explicitamente essa parte e atualizar `3.5`, `3.7`, `3.8` e `6.9`, senão os testes falham por contradição.
- **Ferramenta de questões sem lógica condicional dentro da chamada**: a filtragem exige ondas/chamadas agrupadas; é preciso manter a proibição de chamada por pergunta (uma pergunta por chamada) para não regredir na UX de abas/`Confirm`.
- **Condições de conjunto**: `enable_binding_external_properties_tests` depende de dois pais (pasta de testes e pelo menos um sub-módulo de binding) e `binding_external_properties_mutability` depende de pelo menos um sub-módulo de binding; a regra não pode ser apenas "pai direto" ou omitir perguntas válidas.
- **Determinismo e fragmento velado**: opções omitidas precisam receber o default no segundo fragmento; o bloco de 19 linhas/18 flags deve continuar textualmente equivalente ao Tipo 1 (`6.3`/`6.4`), sem contaminar com emojis ou observações.
- **Tamanho do Tipo 2**: check `2.5` exige Tipo 2 mais curto que Tipo 1; a prosa condicional deve ser concisa.
- **A5 é fonte única das arestas**: evitar copiar a tabela de 8 arestas no README/06; referenciar `13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md` e manter a tabela/condições de A5 intactas (os testes `2.2`/`2.3` de `FlagOptionResolutionContractTest` leem as arestas e `sub-módulo`).
- **Documentação histórica**: `specs/039-opcao-de-questions-via-agente-nas/` e `.specify/bugs/prompt-tipo2-perguntas-agrupadas/` continuam mencionando 19 perguntas/chamada única por serem registros anteriores; não editar.
- **Estado do workspace**: há alterações não commitadas de outra tarefa em `README.md`, `01-validar-a-entrada.md`, `05-emitir-relatorio-final.md` e dois testes; o hook pós-avaliação pode incluí-las no commit se forem mantidas no mesmo working tree.

## Open Questions

- [NEEDS CLARIFICATION: confirmar que a coleta em ondas agrupadas (primeira chamada com perguntas raiz/independentes; chamadas seguintes só com filhos elegíveis; cada onda uma chamada com abas/`Confirm`) substitui a exigência literal de uma única chamada com as 19 perguntas; não é possível omitir perguntas condicionalmente dentro de uma única chamada da ferramenta de questões.]
- [NEEDS CLARIFICATION: confirmar que, quando o pai está desligado, o filho não é perguntado e fica com o valor padrão no segundo fragmento velado (ex.: `[ ]` e `(Default: ...)` no bloco de 19 linhas), em vez de ser marcado como `[X]` ou receber outra indicação.]
