# Tasks

## 1. Renomear os 8 arquivos de 02

- [x] 1.1 Renomear com `git mv` `02-procedimento-do-agente/01-definir-o-papel-do-agente-e-as-restricoes-de-interpretacao-e-execucao.md` para `01-definir-papel-e-restricoes-do-agente.md` (75 → 42); verificar listando a pasta, que deve conter o nome novo e não o antigo.
- [x] 1.2 Renomear `02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md` para `02-localizar-archetype-e-carregar-catalogo.md` (84 → 45).
- [x] 1.3 Renomear `03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md` para `03-resolver-modulo-pai-destino-e-sandbox.md` (81 → 43).
- [x] 1.4 Renomear `04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md` para `04-preparar-coordenadas-e-parametros-nativos.md` (84 → 47).
- [x] 1.5 Renomear `05-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md` para `05-montar-comando-maven-com-flags-validadas.md` (79 → 46).
- [x] 1.6 Renomear `06-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md` para `06-executar-geracao-do-modulo-com-maven.md` (64 → 42).
- [x] 1.7 Renomear `07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md` para `07-verificar-diretorio-pacote-contrato-e-build.md` (73 → 49).
- [x] 1.8 Renomear `08-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md` para `08-classificar-entregaveis-e-emitir-relatorio.md` (83 → 48); verificar que a pasta mantém exatamente 8 arquivos, os numerais `01` a `08` e nenhum nome com mais de 49 caracteres.
- [x] 1.9 Confirmar que nenhum dos 8 nomes novos aparece em `oldNames` de `FileRenameContractTest.groovy`; verificar por busca do nome novo no arquivo de teste e retorno zero.

## 2. Atualizar o mapa e os cabeçalhos `**Sequência**`

- [x] 2.1 Atualizar as 8 linhas do inventário no mapa (`01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md`, linhas 18 a 25); verificar que as linhas 18-25 citam os 8 nomes novos na ordem `01` a `08`.
- [x] 2.2 Atualizar as 8 linhas da ordem global no mapa (linhas 68, 69, 72, 73, 81, 83, 84 e 85); verificar que o mapa tem 16 ocorrências `02-procedimento-do-agente/` e nenhuma com nome antigo.
- [x] 2.3 Confirmar que o mapa continua com 30 linhas de tabela, as frases `30 arquivos`, `20 documentos`, `2 / 8 / 10 / 6 / 4` e a marcação de única fonte da ordem global; verificar por leitura das seções 1 e 2.
- [x] 2.4 Atualizar a linha 1 (`**Sequência**`) de `02/02` a `02/08`, que citam caminhos irmãos de `02` (14 ocorrências); verificar por busca que cada arquivo de `02` tem 0 nomes antigos na linha 1.
- [x] 2.5 Atualizar a linha 1 de `03/01`, `03/02`, `03/03`, `03/09` e `03/10` (6 ocorrências); verificar por busca que a pasta `03` não contém mais nenhum caminho antigo de `02`.

## 3. Corrigir referências cruzadas e a posse de `moduleType`

- [x] 3.1 Em `02/05`, trocar a origem do valor de `moduleType` de `02/03` §6 para `02/03` §2; verificar por leitura que a frase cita `02/03` §2 e que §2 de `02/03` é a seção que lê o tipo declarado.
- [x] 3.2 Em `02/05`, trocar a origem da identidade de `02/03` §2 para `02/04` §2; verificar por leitura que §2 de `02/04` é a seção `Identidade do módulo`.
- [x] 3.3 Em `02/06`, trocar a origem de `comando_maven` de `02/04` para `02/05`; verificar por leitura que `02/05` é o arquivo com o template do comando.
- [x] 3.4 Em `02/03` §2, registrar a recusa dos valores reservados (`maven-root`, `maven-child`, `microservice-root`, `microservice-child`) com `STOP-RULE-01`, antes de qualquer comando Maven; verificar que a lista aparece uma única vez no corpus de `02` e `03` (`ProcedureContractTest` deve continuar passando).
- [x] 3.5 Em `02/04` §6, substituir a regra de inferência pelo destino por `moduleType` = `modulo_resolvido.tipo`, mantendo sandbox, cópia para o pai e comando de verificação; verificar por leitura que `02/04` não afirma mais inferir o tipo do destino e que `02/03` segue como dono único.

## 4. Reparar o drift de `01-inicializacao` no procedimento

- [x] 4.1 Atualizar a linha 5 de `05/01`, `05/02` e `05/04` e a linha 26 de `05/03` para os nomes vigentes `00-validacao-da-entrada-e-destino.md` e `01-mapa-dos-arquivos-e-ordem-de-execucao.md`; verificar que `05/03` (A3) aponta para o mapa existente e que a pasta `05` tem 0 nomes antigos de `01`.
- [x] 4.2 Buscar os nomes antigos de `01` em `src/main/resources/llm-maven-flags-inference/`; verificar retorno zero.

## 5. Atualizar as suítes de contrato

- [x] 5.1 `ProcedureEntryRenameContractTest.groovy`: corrigir `index` (linha 27), `p01Names` (31-32), `p02Names` (35-42) e `expectedPaths` (44); verificar que as checagens 1.5, 1.6, 2.1, 2.2, 3.1, 3.3 e 3.4 passam.
- [x] 5.2 `BuildArtifactsTest.groovy`: corrigir as 3 linhas de `01` (79, 90, 91) e as 8 linhas da lista de `02` (92 a 99); verificar que a lista tem os 8 nomes novos.
- [x] 5.3 `PathRenameContractTest.groovy`: corrigir as 5 linhas de `01` (43, 44, 75, 76, 77) e as 8 linhas de `02` (45 a 52); verificar por leitura que `entryRelative` e `mapRelative` usam os nomes vigentes.
- [x] 5.4 `ProcedureContractTest.groovy`: corrigir as 5 linhas de `02` (282, 294, 296, 297, 347) e a linha 281 (exclusão do mapa); verificar que as checagens 1.14, 1.16 e 1.17 passam com os nomes novos.
- [x] 5.5 `DestinationContractTest.groovy` (32 a 36), `ReadmeConsistencyTest.groovy` (188, 273, 275, 312, 314) e `CatalogSyncContractTest.groovy` (167); verificar que os caminhos e nomes citados existem no disco.
- [x] 5.6 `FileRenameContractTest.groovy` (17), `HardStopContractTest.groovy` (11, 190), `ContractRuleRenameContractTest.groovy` (59) e `ContractTemplateRenameContractTest.groovy` (14): corrigir os caminhos de `01`; verificar que as checagens 2.1, 3.1 e 3.2 de `FileRenameContractTest` passam.
- [x] 5.7 Executar `mvn clean test`; verificar que todas as suítes passam e que `src/test` não contém mais nomes antigos de `01` nem de `02`.

## 6. Atualizar o README

- [x] 6.1 Substituir as 7 linhas de `01` em `README.md` (1098, 1158, 1401, 2364, 2425, 2501, 2570) pelos nomes vigentes; verificar que o nome antigo de entrada aparece 0 vezes.
- [x] 6.2 Substituir a linha 781 pelo caminho novo de `02/03`; verificar que a busca por `02-procedimento-do-agente/` no README retorna só o nome novo.
- [x] 6.3 Confirmar que as contagens publicadas no README (`30 arquivos`, `2 / 8 / 10 / 6 / 4`, `20 documentos`) continuam iguais às do mapa; verificar por busca das três frases.

## 7. Verificação de integração e do JAR

- [x] 7.1 Buscar os 10 nomes antigos (8 de `02` mais os 2 de `01`) em `src/` e `README.md`; verificar retorno zero.
- [x] 7.2 Confirmar que a distribuição continua `2 / 8 / 10 / 6 / 4`, com 30 arquivos, 24 Markdown e 6 JSON; verificar com a listagem das cinco subpastas.
- [x] 7.3 Executar `mvn clean install -Darchetype.test.skip=true`; verificar que o JAR instalado contém os 8 nomes novos em `llm-maven-flags-inference/02-procedimento-do-agente/` e nenhum dos antigos.
- [x] 7.4 Executar `openspec validate "simplificar-filenames-02-procedimento-do-agente" --type change`; verificar que passa com `skip_specs: true`.

## Workflow follow-up

- Arquivar a mudança depois da revisão.
- Verificar o resultado arquivado.