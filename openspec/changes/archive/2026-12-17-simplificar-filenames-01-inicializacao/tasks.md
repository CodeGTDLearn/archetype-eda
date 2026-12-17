# Tasks

## 1. Renomear os arquivos e atualizar o mapa

- [x] 1.1 Renomear `src/main/resources/llm-maven-flags-inference/01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md` para `00-validacao-da-entrada-e-destino.md`; verificar listando a pasta, que deve conter o nome novo e não o antigo.
- [x] 1.2 Renomear `01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md` para `01-mapa-dos-arquivos-e-ordem-de-execucao.md`; verificar que a pasta mantém exatamente 2 arquivos.
- [x] 1.3 Atualizar as 4 linhas do mapa que citam os caminhos antigos — linhas 11-12 (inventário) e 66-67 (ordem global); verificar com busca que o arquivo tem 4 ocorrências dos nomes novos e 0 dos antigos.
- [x] 1.4 Confirmar que o mapa continua com 30 linhas de tabela, a distribuição `2 / 8 / 10 / 6 / 4` e as frases `30 arquivos` e `20 documentos`; verificar por leitura das seções 1 e 2.

## 2. Atualizar as referências nos demais prompts

- [x] 2.1 Atualizar as 2 linhas do arquivo de entrada que citam o mapa — linha 1 (`**Sequência**`) e linha 142 (`Leia .../01-mapear...`); verificar que o arquivo não contém mais o nome antigo.
- [x] 2.2 Atualizar 1 linha em cada referência normativa: `05/01-vocabulario-tecnico-das-paradas.md` (linha 5), `05/02-catalogo-de-paradas-obrigatorias.md` (linha 5), `05/03-arquivos-exigidos-para-integridade.md` (linha 26) e `05/04-politicas-e-seguranca-do-procedimento.md` (linha 5); verificar 4 ocorrências dos nomes novos e 0 das antigas.
- [x] 2.3 Verificar que a pasta `llm-maven-flags-inference/` inteira não contém nenhum dos dois nomes antigos, e que os atalhos `01/00` e `01/01` continuam presentes.

## 3. Atualizar o README

- [x] 3.1 Substituir o caminho do ponto de entrada nas 7 linhas do `README.md`: 1098, 1158, 1401, 2364, 2425, 2501 e 2570; verificar que o nome novo aparece 7 vezes e o antigo 0.
- [x] 3.2 Confirmar que as linhas 539-540 (`1 01/00 validar a entrada` e `2 01/01 mapear os arquivos`) seguem válidas, pois os numerais não mudaram; verificar por leitura do diagrama da seção 2.

## 4. Atualizar as suítes de contrato

- [x] 4.1 Atualizar `BuildArtifactsTest.groovy` (linhas 79, 90, 91) e `PathRenameContractTest.groovy` (linhas 43, 44, 75, 76, 77); verificar que os 8 paths usam os nomes novos.
- [x] 4.2 Atualizar `ProcedureEntryRenameContractTest.groovy` (linhas 27, 31, 32); verificar que a lista `p01Names` reflete os dois nomes novos.
- [x] 4.3 Atualizar `HardStopContractTest.groovy` (linhas 11, 190) e `DestinationContractTest.groovy` (linhas 32, 145); verificar que os 4 paths usam o nome novo do arquivo de entrada.
- [x] 4.4 Atualizar `ReadmeConsistencyTest.groovy` (linhas 188, 312); verificar que `prompt00Path` e o `File` do prompt 00 apontam para o nome novo.
- [x] 4.5 Atualizar as 4 linhas restantes: `ContractRuleRenameContractTest.groovy` (59), `ContractTemplateRenameContractTest.groovy` (14), `FileRenameContractTest.groovy` (17) e `ProcedureContractTest.groovy` (281, que exclui o mapa da lista de prompts); verificar por leitura de cada linha.
- [x] 4.6 Executar `mvn clean test`; verificar que as 10 suítes passam e que não há nome antigo em `src/test`.

## 5. Verificação de integração e do JAR

- [x] 5.1 Buscar os dois nomes antigos em `src/` e `README.md`; verificar retorno zero.
- [x] 5.2 Executar `mvn clean install -Darchetype.test.skip=true`; verificar que o JAR instalado contém os caminhos novos e nenhum dos antigos.
- [x] 5.3 Executar `openspec validate "simplificar-filenames-01-inicializacao" --type change`; verificar que passa com `skip_specs: true`.

## Workflow follow-up

- Arquivar a mudança depois da revisão.
- Verificar o resultado arquivado.
