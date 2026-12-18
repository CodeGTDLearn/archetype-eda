# Tasks

## 1. Renomear os 10 arquivos de 03

- [x] 1.1 Renomear com `git mv` `03-regras-de-formacao-do-contrato/01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md` para `01-classificar-chaves-em-flags-e-atributos.md` (81 → 45); verificar que a pasta contém o nome novo e não o antigo.
- [x] 1.2 Renomear `02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md` para `02-resolver-nome-e-pacote-da-entidade.md` (75 → 40).
- [x] 1.3 Renomear `03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md` para `03-extrair-normalizar-e-serializar-atributos.md` (73 → 47).
- [x] 1.4 Renomear `04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md` para `04-resolver-tipos-enums-e-imports.md` (63 → 37).
- [x] 1.5 Renomear `05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md` para `05-derivar-pojos-de-objetos-aninhados.md` (71 → 41).
- [x] 1.6 Renomear `06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md` para `06-serializar-tipos-enums-e-imports-em-flags.md` (74 → 47).
- [x] 1.7 Renomear `07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md` para `07-selecionar-valor-final-por-precedencia.md` (71 → 44).
- [x] 1.8 Renomear `08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md` para `08-validar-flags-contra-regras-do-catalogo.md` (76 → 45).
- [x] 1.9 Renomear `09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md` para `09-materializar-contrato-e-emitir-caminho.md` (82 → 44).
- [x] 1.10 Renomear `10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md` para `10-relatar-proveniencia-e-fontes-descartadas.md` (77 → 47); verificar que a pasta tem exatamente 10 arquivos, os numerais `01` a `10` e nenhum nome com mais de 47 caracteres.

## 2. Atualizar o mapa e os cabeçalhos `**Sequência**`

- [x] 2.1 Atualizar as 10 linhas do inventário no mapa (`01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md`, linhas 31-40); verificar que as linhas 31-40 citam os 10 nomes novos na ordem `01` a `10`.
- [x] 2.2 Atualizar as 10 linhas da ordem global no mapa (linhas 70, 71, 74, 75, 76, 77, 78, 79, 80 e 82); verificar que o mapa tem 20 ocorrências `03-regras-de-formacao-do-contrato/` e nenhuma com nome antigo.
- [x] 2.3 Confirmar que o mapa continua com 30 linhas de tabela, as frases `30 arquivos`, `20 documentos`, `2 / 8 / 10 / 6 / 4` e a marcação de única fonte da ordem global; verificar por leitura das seções 1 e 2.
- [x] 2.4 Atualizar a linha 1 (`**Sequência**`) de `02-localizar-archetype-e-carregar-catalogo.md`, `02/03`, `02/04`, `02/05` (2 ocorrências) e `02/06`; verificar que a pasta `02-procedimento-do-agente` tem 6 ocorrências de caminho de `03` e nenhuma com nome antigo.
- [x] 2.5 Atualizar a linha 1 de cada um dos 10 arquivos de `03` (24 ocorrências de caminhos irmãos); verificar que nenhum arquivo de `03` cita nome antigo e que as referências cruzadas entre eles continuam apontando para o arquivo certo.

## 3. Atualizar o README

- [x] 3.1 Substituir as 10 linhas da tabela `**Regras de formação do contrato**` (`README.md`, linhas 1118-1127) pelos nomes novos; verificar que cada linha cita um nome existente no disco e mantém a descrição atual.
- [x] 3.2 Confirmar que as 7 menções restantes a `03-regras-de-formacao-do-contrato/` no README (linhas 532, 783, 1114, 1159, 1401, 2238 e 2784) continuam válidas por citar apenas a pasta ou o numeral.
- [x] 3.3 Confirmar que as contagens publicadas no README (`30 arquivos`, `2 / 8 / 10 / 6 / 4`, `20 documentos`) continuam iguais às do mapa; verificar por busca das três frases.

## 4. Realinhar as suítes de contrato

- [x] 4.1 `ContractRuleRenameContractTest.groovy`: substituir a lista `expected03` pelos 10 nomes novos e atualizar o comentário de cabeçalho se ele citar a contagem; verificar que as checagens 1.5, 2.1, 2.2, 2.3, 2.4, 3.2 e 4.1 passam.
- [x] 4.2 `FileRenameContractTest.groovy`: substituir a lista `p03` pelos 10 nomes novos; verificar que as checagens 1.5, 2.1, 2.4, 3.1 e 4.1 passam.
- [x] 4.3 `PathRenameContractTest.groovy`: substituir as 10 linhas de `expected03` (53-62); verificar que os caminhos citados existem no disco.
- [x] 4.4 `BuildArtifactsTest.groovy`: substituir as 10 linhas da lista de `03` (100-109); verificar que a lista tem os 10 nomes novos.
- [x] 4.5 `ProcedureContractTest.groovy`: substituir as 9 referências de caminho (208, 255, 301, 305, 312, 316, 320, 324, 328); verificar que as checagens 1.14, 1.16 e 1.17 continuam passando.
- [x] 4.6 `DestinationContractTest.groovy` (37-38), `HardStopContractTest.groovy` (150) e `CatalogSyncContractTest.groovy` (9, 166): substituir os caminhos lidos; verificar que cada arquivo aberto pela suíte existe em `target/classes`.

## 5. Verificação de integração e do JAR

- [x] 5.1 Buscar os 10 nomes antigos em `src/` e `README.md`, excluindo `specs/`, `graphify-out/` e `target/`; verificar retorno zero.
- [x] 5.2 Confirmar que a distribuição continua `2 / 8 / 10 / 6 / 4`, com 30 arquivos, 24 Markdown e 6 JSON; verificar com a listagem das cinco subpastas.
- [x] 5.3 Executar `mvn clean test`; verificar que todas as suítes passam e que `src/test` não contém nomes antigos de `03`.
- [x] 5.4 Executar `mvn clean install -Darchetype.test.skip=true`; verificar que o JAR instalado contém os 10 nomes novos em `llm-maven-flags-inference/03-regras-de-formacao-do-contrato/` e nenhum dos antigos.
- [x] 5.5 Executar `openspec validate "simplificar-filenames-03-regras-de-formacao" --type change`; verificar que passa com `skip_specs: true`.

## Workflow follow-up

- Arquivar a mudança depois da revisão.
- Verificar o resultado arquivado.
