# Tasks

## 1. Base do grafo de dependências

- [x] 1.1 Confirmar que a refatoração de `01`/`02` está no HEAD: `git status --porcelain` sem alterações em `src/main/resources/llm-maven-flags-inference/` e o mapa declarando `52 arquivos` e `7 / 16 / 19 / 6 / 4`; verificar por comando e por leitura da linha 3 do mapa.
- [x] 1.2 Criar `05-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md` como dona única das arestas: `enable_folder_src_test_java → enable_binding_external_properties_tests`, `enable_binding_external_properties → enable_default_binding_external_properties`, `enable_default_binding_external_properties → enable_binding_external_properties_validation`, `enable_binding_external_properties → enable_list_binding_external_properties`, `enable_binding_external_properties → enable_map_binding_external_properties`, `enable_binding_external_properties → binding_external_properties_mutability`, `enable_git_support → git_repo_url`, `enable_git_support → git_repo_branch`, mais as duas condições de conjunto (`tests` e `mutability` exigem ao menos um sub-módulo); verificar que as 8 arestas e as 2 condições batem com o grafo publicado no README.

## 2. Prompt dono, entrada e mapa

- [x] 2.1 Criar `01-inicializacao/08-resolver-as-opcoes-de-flags.md` com cabeçalho `**Sequência**` (`01/07` → `01/08` → `02/01`), entradas `spec` e `05/05`, entrega `opcoes_de_flags`, parada `STOP-OPT-01` e as regras de leitura (linha marcada e campo preenchido geram opção; desmarcado e vazio não geram), fechamento transitivo, fontes `SPEC_OPTION` e `SPEC_OPTION_DERIVED` e valor inválido bloqueando; verificar que o arquivo cita as 18 flags, o grafo e a parada, e que não repete mensagem de parada.
- [x] 2.2 Atualizar `01-inicializacao/01-validar-a-entrada.md` §2 para listar o tópico de opções como entrada externa permitida e apontar `01/08` como dono; verificar que os Gates A–D continuam com o mesmo texto e que a lista tem a nova entrada.
- [x] 2.3 Atualizar `01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md`: inserir `01/08` no inventário (posição 8), inserir `05/05` no fim da pasta `05`, renumerar o inventário e a ordem global, e publicar `54 arquivos`, `48 Markdown`, `6 JSON`, `43 documentos` e `8 / 16 / 19 / 6 / 5`; verificar que todo arquivo do disco aparece no mapa e que nenhuma contagem antiga permanece.
- [x] 2.4 Realinhar as suítes que publicam as contagens do procedimento (`BuildArtifactsTest`, `ContractRuleRenameContractTest`, `ContractTemplateRenameContractTest`, `FileRenameContractTest`, `PathRenameContractTest`, `ProcedureContractTest`, `ProcedureEntryRenameContractTest`, `ReadmeConsistencyTest`, `CatalogSyncContractTest`): trocar `52` por `54`, `46` por `48`, `42` por `43` e `7 / 16 / 19 / 6 / 4` por `8 / 16 / 19 / 6 / 5`; verificar que `Select-String -Pattern "52 arquivos|46 Markdown|42 documentos|7 / 16 / 19 / 6 / 4"` em `src/test` e `README.md` só retorna as ocorrências novas.

## 3. Precedência, validação e relatórios

- [x] 3.1 Atualizar `03-regras-de-formacao-do-contrato/14-selecionar-valor-final-por-precedencia.md`: declarar `SPEC_OPTION` e `SPEC_OPTION_DERIVED` como fontes do conjunto disjunto da allowlist, manter o contrato vencendo e mandar a opção descartada para `03/19`; verificar que a escada de 5 níveis não muda e que o texto cita `01/08` e `05/05`.
- [x] 3.2 Atualizar `03-regras-de-formacao-do-contrato/15-validar-flags-contra-regras-do-catalogo.md`: acrescentar a exceção de valor de opção inválido (parada `STOP-OPT-01`, sem default silencioso) e ligar a coerência das opções a `05/05`; verificar que a tabela de flags críticas continua com 10 linhas e que toda linha com `pare` cita código registrado.
- [x] 3.3 Atualizar `03-regras-de-formacao-do-contrato/18-relatar-proveniencia.md` (fontes `SPEC_OPTION` e `SPEC_OPTION_DERIVED` na tabela de colunas e na lista de flags) e `19-relatar-fontes-descartadas.md` (motivo "o contrato expressa a chave"); verificar que os dois nomes de fonte aparecem nos dois arquivos e que o motivo novo está na lista de descarte.
- [x] 3.4 Atualizar `02-procedimento-do-agente/10-montar-template-do-comando-maven.md` para incluir as flags resolvidas pelas opções na linha de comando e no checklist; verificar que o template cita o conjunto `opcoes_de_flags` e que o checklist continua com os itens atuais.

## 4. Paradas e integridade

- [x] 4.1 Registrar `STOP-OPT-01` em `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md` com linha no registro e bloco de 10 campos (2 ou 3 opções, exemplo em cada uma, dicionário, frases de até 20 palavras); verificar que o bloco segue o template canônico de `01/01` §0.3.
- [x] 4.2 Atualizar `05-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md` com os dois arquivos novos e as contagens novas; verificar que a lista bate com o mapa.
- [x] 4.3 Ajustar `HardStopContractTest` para a categoria `OPT` (regex do registro e do bloco) e para 19 códigos em 2.1, 2.2 e 2.3; verificar que as três checagens passam e que `STOP-OPT-01` tem exatamente uma mensagem.

## 5. Prompt de homologação no README

- [x] 5.1 Inserir o item 6 no prompt de §7 com os 5 blocos (testabilidade, externalização, build/formato, Git, metadados), 18 flags em 19 linhas e o default anotado em cada linha; verificar que as 18 flags aparecem, que `mutability` ocupa duas linhas e que nenhuma flag determinística ou reservada aparece.
- [x] 5.2 Renumerar o prompt: destino para item 7 e instruções para item 8; remover a linha "A API gerada deve ter amplo suporte a testabilidade" e marcar `[X]` na pasta de testes do exemplo; verificar que o prompt tem `6. OPÇÕES DO ARCHETYPE`, `7. PASTA DE DESTINO` e `8. INSTRUÇÕES DE EXECUÇÃO`.
- [x] 5.3 Atualizar as contagens publicadas no README (`42 documentos`, `52 arquivos`, `46 Markdown`, `7 / 16 / 19 / 6 / 4`) para `43`, `54`, `48` e `8 / 16 / 19 / 6 / 5` em todas as ocorrências; verificar por busca que não sobrou valor antigo.
- [x] 5.4 Atualizar `ReadmeConsistencyTest`: trocar `6. PASTA DE DESTINO` por `7. PASTA DE DESTINO` em 3.4.3 e na lista de entradas obrigatórias, e acrescentar checagens do item 6 (presença, 18 flags e default anotado); verificar que a suíte passa.

## 6. Suítes de contrato das opções

- [x] 6.1 Criar `SpecFlagOptionsContractTest.groovy`: extrair o item 6 do README, validar as 18 flags, comparar cada default com o `defaultValue` do property correspondente, conferir a ordem pai-antes-de-filho e a ausência das determinísticas e reservadas; verificar que a suíte passa e que falha quando um default é alterado de propósito.
- [x] 6.2 Criar `FlagOptionResolutionContractTest.groovy`: validar no `01/08` o fechamento transitivo, as duas fontes, o desempate com o contrato e a citação de `STOP-OPT-01`, e comparar as arestas de `05/05` com o grafo do README; verificar que a suíte passa e que acusa aresta divergente.
- [x] 6.3 Registrar as duas suítes em `src/test/groovy/run-archetype-post-generate-tests.groovy`; verificar que `CoverageRegistryTest` não acusa suíte fora do runner.

## 7. Verificação de integração

- [x] 7.1 Executar `mvn -B clean install`; verificar que todas as suítes e fixtures passam e que o JAR empacota os 54 arquivos, incluindo `01/08` e `05/05`.
- [x] 7.2 Executar `mvn -B test "-Deda.verify.installed.jar=true"`; verificar que o modo opt-in valida os 54 arquivos e os 19 códigos de parada no JAR instalado.
- [x] 7.3 Executar `openspec validate "opcoes-de-flags-no-prompt" --type change`; verificar que passa sem avisos de cenário ou descrição longa.
- [x] 7.4 Buscar resíduos de `6. PASTA DE DESTINO`, `52 arquivos`, `46 Markdown`, `42 documentos` e `7 / 16 / 19 / 6 / 4` em `README.md`, `src/` e `openspec/changes/opcoes-de-flags-no-prompt/`; verificar retorno zero fora dos changes arquivados e de `specs/`.

## Workflow follow-up

- Arquivar a mudança depois da revisão, quando o build e o modo do JAR instalado estiverem verdes.
- Confirmar que o JAR foi reinstalado no repositório local antes de homologar o prompt novo.
