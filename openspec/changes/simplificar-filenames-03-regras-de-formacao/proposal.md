# Proposal

## Why

- Os 10 arquivos de `03-regras-de-formacao-do-contrato/` têm entre 63 e 82 caracteres (média 75,3), o que torna o caminho difícil de citar em prompts, README e suítes de contrato.
- A subpasta é a próxima candidata natural: a `05` já foi encurtada pela feature 030 e a `02` pelo change `2026-12-17-simplificar-filenames-02-procedimento-do-agente`.
- O conteúdo dos 10 arquivos foi conferido: o H1 corresponde ao nome atual, então a renomeação não exige reescrever o texto normativo.

## What Changes

- Renomear os 10 arquivos de `03-regras-de-formacao-do-contrato/`, mantendo os numerais `01` a `10`:

| # | Nome atual | Tam. | Nome novo | Tam. | Corte |
|---|---|---|---|---|---|
| 01 | `01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md` | 81 | `01-classificar-chaves-em-flags-e-atributos.md` | 45 | 44% |
| 02 | `02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md` | 75 | `02-resolver-nome-e-pacote-da-entidade.md` | 40 | 47% |
| 03 | `03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md` | 73 | `03-extrair-normalizar-e-serializar-atributos.md` | 47 | 36% |
| 04 | `04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md` | 63 | `04-resolver-tipos-enums-e-imports.md` | 37 | 41% |
| 05 | `05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md` | 71 | `05-derivar-pojos-de-objetos-aninhados.md` | 41 | 42% |
| 06 | `06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md` | 74 | `06-serializar-tipos-enums-e-imports-em-flags.md` | 47 | 36% |
| 07 | `07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md` | 71 | `07-selecionar-valor-final-por-precedencia.md` | 44 | 38% |
| 08 | `08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md` | 76 | `08-validar-flags-contra-regras-do-catalogo.md` | 45 | 41% |
| 09 | `09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md` | 82 | `09-materializar-contrato-e-emitir-caminho.md` | 44 | 46% |
| 10 | `10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md` | 77 | `10-relatar-proveniencia-e-fontes-descartadas.md` | 47 | 39% |

- Atualizar as 115 ocorrências dos nomes, por par exato de caminho completo:
  - mapa `01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md` — 20 linhas (inventário 31-40 e ordem global 70, 71, 74-80, 82).
  - `README.md` — 10 linhas da tabela (1118-1127).
  - prompts de `02` — 5 arquivos, 6 ocorrências no cabeçalho `**Sequência**`.
  - prompts de `03` — 10 arquivos, 25 ocorrências no cabeçalho `**Sequência**`.
  - suítes de contrato — 8 arquivos, 54 ocorrências.
- Realinhar as listas fixas de `ContractRuleRenameContractTest`, `FileRenameContractTest`, `PathRenameContractTest` e `BuildArtifactsTest`, e os caminhos lidos por `ProcedureContractTest`, `DestinationContractTest`, `HardStopContractTest` e `CatalogSyncContractTest`.
- **BREAKING**: prompt, spec ou documento externo ao repositório que cite os caminhos antigos de `03` passa a apontar para arquivos inexistentes. Não haverá redirect nem cópia de compatibilidade.

Fora do escopo:

- Alterar o texto normativo dos 10 arquivos além dos caminhos citados no cabeçalho `**Sequência**`.
- Corrigir as incoerências de conteúdo encontradas (`03/07` §3 × §5, ruído de `FR-006` em `03/08` §1, typo `Gogar` em `03/09` §4).
- Renomear as demais subpastas, os templates JSON de `04` ou os arquivos de `05`.
- Atualizar as specs históricas do Spec Kit (`017`, `030`), `graphify-out/`, `target/` e changes arquivados.
- Adicionar os 10 nomes antigos a `oldNames` de `FileRenameContractTest`.
- Alterar a distribuição `2 / 8 / 10 / 6 / 4`, a contagem de 30 arquivos e a ordem global.

## Capabilities

### New Capabilities

Nenhuma. A mudança não altera comportamento do sistema: a ordem global de 20 documentos, as 30 unidades e a distribuição 2/8/10/6/4 permanecem idênticos. Só nomes de arquivo e citações mudam.

### Modified Capabilities

Nenhuma. O projeto não possui specs OpenSpec (`openspec list --specs` retorna vazio) e não há requisito de comportamento a alterar. Por isso o change declara `skip_specs: true` em `.openspec.yaml`.

## Impact

- `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/` — 10 arquivos renomeados.
- `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md` — 20 linhas.
- `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/` — 5 cabeçalhos.
- `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/` — 10 cabeçalhos.
- `README.md` — 10 linhas da tabela de regras.
- `src/test/archetype-post-generate/` — 8 suítes com caminhos e listas literais.
- Invariantes preservados: numerais `01` a `10` mantidos, de modo que as referências curtas (`03/07` §3) e as fixtures que citam só o número continuam válidas.
- Nenhum código de produção cita os nomes: o JAR empacota a pasta inteira. O JAR precisa ser reinstalado para transportar os caminhos novos.
