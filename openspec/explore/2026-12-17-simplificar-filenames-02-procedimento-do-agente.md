# Simplificar nomes dos arquivos de 02-procedimento-do-agente

- Data: 2026-12-17
- Comando: /openspec/explore
- Branch: 032-simplificar-filenames-02-procedimento-do-agente
- Slug: simplificar-filenames-02-procedimento-do-agente

## Contexto

- O procedimento empacotado tem 30 arquivos em cinco subpastas, com distribuição 2 / 8 / 10 / 6 / 4.
- A subpasta `02-procedimento-do-agente/` tem 8 arquivos, todos Markdown, numerados de `01` a `08`.
- Os nomes atuais têm entre 64 e 84 caracteres; a média é 78.
- A feature `specs/030-simplificar-filenames-em-llm-maven-flags/` já encurtou a subpasta 05 (nomes finais entre 37 e 43 caracteres) e o commit `0607072` encurtou a subpasta 01 (`00-validacao-da-entrada-e-destino.md`, `01-mapa-dos-arquivos-e-ordem-de-execucao.md`). A subpasta 02 é a próxima candidata natural.
- Os prompts usam referência curta por pasta e número (`02/03 §6`, `01/00 §2.1`), que não quebra com renomeação. Só as linhas de cabeçalho `**Sequência**`, o mapa, a A3, o README e os testes de contrato citam caminho completo.

## Perguntas

- O conteúdo de cada arquivo de 02 ainda corresponde ao nome atual?
- Qual o alvo de encurtamento que preserva descritividade?
- Quais pontos do projeto citam esses caminhos completos e precisam acompanhar a renomeação?

## Descobertas

- Auditoria de conteúdo versus nome:
  - `01-definir-o-papel-do-agente-e-as-restricoes-de-interpretacao-e-execucao.md`: coerente (papel, restrições, políticas); o trecho "de interpretação e execução" é redundante.
  - `02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md`: coerente; o nome omite a extração do JAR e a leitura dos templates, que ocupam metade do arquivo.
  - `03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md`: coerente; "sistema de módulo" não é o termo usado no corpo ("resolução de modulação").
  - `04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md`: parcialmente coerente; o §6 trata de `moduleType`, que o próprio `03` §1 declara como responsabilidade exclusiva de 03. Há sobreposição e contradição de dono.
  - `05-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md`: coerente (template, regras de PowerShell, checklist).
  - `06-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md`: coerente (onde executar, projeto pai).
  - `07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md`: coerente; cobre os quatro itens do nome mais falhas e verificação por tipo de módulo.
  - `08-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md`: o nome subestima o conteúdo; a classificação é uma seção de seis, e o peso real é o relatório final.
- Referências cruzadas quebradas ou trocadas em 02:
  - `05` declara que `moduleType` vem de `02/03 §6`; o §6 de 03 é "Entrega" e as regras de `moduleType` estão em `02/04 §6`.
  - `05` declara que a identidade vem de `02/03 §2`; a identidade está em `02/04 §2`.
  - `06` diz consumir `comando_maven` de `02/04`; quem entrega `comando_maven` é `02/05`.
- Referência quebrada fora de 02:
  - A3 (`05-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md`) aponta para `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`, nome que não existe desde o commit `0607072`.
- Teste de contrato desatualizado desde `0607072`:
  - `src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy` ainda espera `00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md` e `01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md` em `p01Names`, e indexa o mapa pelo nome antigo. Com a árvore atual, a checagem 2.1 falha.
- Cobertura das citações por caminho completo (fora de `target/`, `graphify-out/` e `.git/`):
  - Mapa `01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md`: 16 ocorrências (8 no inventário, 8 na ordem global).
  - Prompts do procedimento: 13 ocorrências em 12 arquivos (cabeçalhos `**Sequência**` e referências cruzadas), incluindo `02/02` a `02/08`, `03/01`, `03/02`, `03/03`, `03/09`, `03/10` e A3.
  - Testes de contrato: 37 linhas em 7 suítes — `BuildArtifactsTest` (8), `PathRenameContractTest` (8), `ProcedureEntryRenameContractTest` (8), `ProcedureContractTest` (5), `DestinationContractTest` (4), `CatalogSyncContractTest` (1), `ReadmeConsistencyTest` (3).
  - README: 1 caminho completo (linha 781, arquivo `03`); a tabela de distribuição e o índice usam apenas `02/03`, `02/04` e afins.
  - Specs históricas: 017, 027, 029 e 030, cerca de 20 linhas.
- Restrição de teste que afeta a escolha de nome: `FileRenameContractTest` mantém uma lista `oldNames` de nomes proibidos no corpus operacional, e ela inclui `01-papel-e-restricoes-do-agente.md`. Um nome novo igual a esse voltaria a violar o guarda anti-drift.
- A distribuição 2 / 8 / 10 / 6 / 4, a contagem de 30 arquivos, os 24 Markdown, os 6 JSON e a ordem global não mudam com a renomeação; só tokens de caminho mudam.

## Decisoes

- A renomeação não renumera arquivos: os prefixos `01` a `08` permanecem, e as referências curtas (`02/03 §6`) continuam válidas sem edição.
- O estilo recomendado é verbo no infinitivo mais dois ou três substantivos-chave, mantendo a natureza de passo executável da subpasta 02, com nomes finais entre 28 e 39 caracteres.
- O alvo de corte recomendado fica próximo do exemplo da demanda (73 para 32 caracteres) e da proporção já usada na subpasta 05 pela feature 030 (corte de 40% a 51%).
- Os pontos de atualização obrigatórios são o mapa, os cabeçalhos de sequência e referências cruzadas dos prompts, A3, README e os 7 testes de contrato.
- As specs históricas entram como atualização de consistência documental, seguindo o precedente da feature 030.
- As referências cruzadas trocadas (`02/03 §6`, `02/03 §2`, `02/04` em 06) e a referência quebrada de A3 são achados separados da renomeação e precisam de decisão própria.

## Em aberto

- Adotar a proposta curta (28 a 39 caracteres) ou uma variante equilibrada (38 a 49 caracteres).
- Incluir ou não as specs históricas no trajeto de atualização.
- Corrigir, no mesmo ciclo, as três referências cruzadas trocadas e a referência quebrada de A3.
- Corrigir o `ProcedureEntryRenameContractTest`, hoje desalinhado com a subpasta 01.
- Resolver a sobreposição de `moduleType` entre `02/03` e `02/04`, que hoje se contradizem sobre o dono da decisão.

## Proximo passo

- Fechar o conjunto de nomes curtos e capturar a mudança como proposal, com a tabela de renomeação e o mapa de impacto.
- A implementação fica para o agente de build, via `/openspec/apply`.
