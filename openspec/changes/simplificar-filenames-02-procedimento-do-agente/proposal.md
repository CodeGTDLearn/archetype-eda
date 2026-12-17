# Proposal

## Why

- Os 8 arquivos de `02-procedimento-do-agente/` têm entre 64 e 84 caracteres (média 77,9), o que torna o caminho difícil de citar em prompts, testes e documentação.
- A subpasta é a próxima candidata natural: a `05` já foi encurtada pela feature 030 (37 a 43 caracteres) e a `01` pelo commit `0607072`.
- O commit `0607072` renomeou os dois arquivos de `01-inicializacao/` sem atualizar as citações, então 21 linhas de `01` já apontam para nomes inexistentes e `mvn test` falha hoje.
- Três referências cruzadas dentro de `02` estão trocadas e a sobreposição de dono de `moduleType` entre `02/03` e `02/04` se contradiz.

## What Changes

- Renomear os 8 arquivos de `02-procedimento-do-agente/`, mantendo os numerais `01` a `08`:

| # | Nome atual | Tam. | Nome novo | Tam. | Corte |
|---|---|---|---|---|---|
| 01 | `01-definir-o-papel-do-agente-e-as-restricoes-de-interpretacao-e-execucao.md` | 75 | `01-definir-papel-e-restricoes-do-agente.md` | 42 | 44% |
| 02 | `02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md` | 84 | `02-localizar-archetype-e-carregar-catalogo.md` | 45 | 46% |
| 03 | `03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md` | 81 | `03-resolver-modulo-pai-destino-e-sandbox.md` | 43 | 47% |
| 04 | `04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md` | 84 | `04-preparar-coordenadas-e-parametros-nativos.md` | 47 | 44% |
| 05 | `05-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md` | 79 | `05-montar-comando-maven-com-flags-validadas.md` | 46 | 42% |
| 06 | `06-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md` | 64 | `06-executar-geracao-do-modulo-com-maven.md` | 42 | 34% |
| 07 | `07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md` | 73 | `07-verificar-diretorio-pacote-contrato-e-build.md` | 49 | 33% |
| 08 | `08-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md` | 83 | `08-classificar-entregaveis-e-emitir-relatorio.md` | 48 | 42% |

- Atualizar as 37 ocorrências de caminho completo dentro do procedimento: mapa (16), `02/02` a `02/08` (14), `03/01`, `03/02`, `03/03`, `03/09`, `03/10` (6) e `05/03` (1).
- Atualizar as 37 linhas de 7 suítes de contrato e a linha 781 do `README.md`.
- Corrigir as referências cruzadas trocadas: `02/05` cita `moduleType` de `02/03 §6` e identidade de `02/03 §2`; `02/06` cita `comando_maven` de `02/04`.
- Corrigir a referência quebrada de A3 (`05/03`) para o mapa vigente.
- Resolver a sobreposição de `moduleType`: `02/03` é o dono único da decisão e `02/04 §6` passa a consumir `modulo_resolvido.tipo` em vez de inferir o tipo do destino.
- Reparar o drift de `01-inicializacao` deixado pelo `0607072`: 21 linhas em 9 suítes, 7 linhas do `README.md` e 4 referências normativas.
- Realinhar `ProcedureEntryRenameContractTest` (`p01Names`, `index`, `p02Names`).
- **BREAKING**: prompt, spec ou documento externo ao repositório que cite os caminhos antigos de `02` ou de `01` passa a apontar para arquivos inexistentes. Não haverá redirect nem cópia de compatibilidade.

Fora do escopo:

- Alterar o conteúdo normativo dos 8 arquivos, exceto as referências cruzadas e o dono de `moduleType`.
- Renomear as outras 24 unidades do procedimento.
- Atualizar as specs históricas do Spec Kit (`017`, `027`, `029`, `030`).
- Editar `graphify-out/` e `target/` (saídas geradas).
- Alterar a distribuição `2 / 8 / 10 / 6 / 4`, a contagem de 30 arquivos e a ordem global.

## Capabilities

### New Capabilities

Nenhuma. A mudança não altera comportamento do sistema: os Gates A–D, a ordem global de 20 documentos, as 30 unidades e a distribuição 2/8/10/6/4 permanecem idênticos. Só nomes de arquivo e citações mudam.

### Modified Capabilities

Nenhuma. O projeto não possui specs OpenSpec (`openspec list --specs` retorna vazio), e não há requisito de comportamento a alterar. Por isso o change declara `skip_specs: true` em `.openspec.yaml`.

## Impact

- `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/` — 8 arquivos renomeados.
- `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md` — 16 ocorrências de caminho de `02` no inventário e na ordem global.
- `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/` — 6 ocorrências em 5 arquivos de cabeçalho `**Sequência**`.
- `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/` — 4 arquivos de `01` e 1 ocorrência de `02` em A3.
- `src/test/archetype-post-generate/` — 9 suítes fixam caminhos literais e nomes em listas; 2 suítes montam o caminho do mapa.
- `README.md` — 8 linhas (7 de `01`, 1 de `02`).
- Invariantes preservados: numerais `01` a `08` mantidos, de modo que as referências curtas (`02/03 §6`) continuam válidas.
- JAR: precisa ser reinstalado para transportar os caminhos novos.
