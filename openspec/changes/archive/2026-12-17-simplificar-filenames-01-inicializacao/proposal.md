# Proposal

## Why

- Os dois nomes da subpasta `01-inicializacao/` têm 70 e 82 caracteres, o que torna o arquivo difícil de citar em prompts, testes e documentação.
- O nome do mapa está em modo verbal ("mapear... e definir..."), enquanto seu título e seu papel são nominais ("Mapa dos arquivos do procedimento e ordem obrigatória de execução").
- O nome do arquivo de entrada não deixa ver o Gate D (destino), que é uma das quatro validações que ele executa.
- O precedente da feature `030-simplificar-filenames-em-llm-maven-flags` já fixou a faixa de corte (40% a 51%) para a quinta subpasta; a primeira subpasta ainda não passou por isso.

## What Changes

- Renomear `01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md` (70) para `01-inicializacao/00-validacao-da-entrada-e-destino.md` (33, corte de 53%).
- Renomear `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md` (82) para `01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md` (43, corte de 48%).
- Atualizar as 10 linhas de caminho nos 6 arquivos do procedimento que citam os dois nomes: o próprio mapa (4), o próprio arquivo de entrada (2) e as quatro referências normativas `05/01` a `05/04` (1 cada).
- Atualizar as 21 linhas de caminho nas 10 suítes Groovy de contrato em `src/test/archetype-post-generate/`.
- Atualizar as 7 linhas do `README.md` que citam o caminho completo do arquivo de entrada.
- **BREAKING**: qualquer prompt, spec ou documento externo ao repositório que cite os caminhos antigos por extenso passa a apontar para arquivos inexistentes. Não haverá redirect, atalho nem cópia de compatibilidade.

Fora do escopo:

- Alterar o conteúdo normativo dos dois arquivos: só tokens de caminho mudam.
- Renomear as outras 28 unidades do procedimento.
- Atualizar as specs do Spec Kit em `specs/` (017, 027, 030).
- Editar `graphify-out/` e `target/` (saídas geradas).

## Capabilities

### New Capabilities

Nenhuma. A mudança não altera comportamento do sistema: os Gates A–D, a ordem global de 20 documentos, as 30 unidades e a distribuição 2/8/10/6/4 permanecem idênticos. Só nomes de arquivo mudam.

### Modified Capabilities

Nenhuma. O projeto não possui specs OpenSpec (`openspec list --specs` retorna vazio), e não há requisito de comportamento a alterar. Por isso o change declara `skip_specs: true` em `.openspec.yaml`.

## Impact

- `src/main/resources/llm-maven-flags-inference/01-inicializacao/` — dois arquivos renomeados.
- `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/` — quatro linhas de "Consumidores"/referência ao inventário.
- `src/test/archetype-post-generate/` — 10 suítes fixam os caminhos literais.
- `README.md` — 7 linhas com o caminho completo do ponto de entrada.
- Invariantes preservados: numerais `00` e `01` mantidos, de modo que os 25 atalhos `01/00` e `01/01` no procedimento, no catálogo de paradas e nos testes continuam válidos.
- JAR: precisa ser reinstalado para transportar os caminhos novos.
