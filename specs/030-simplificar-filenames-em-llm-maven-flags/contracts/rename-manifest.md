# Contract: Manifesto de Renomeação das Referências Normativas

**Feature**: `030-simplificar-filenames-em-llm-maven-flags`

**Tipo de contrato**: contrato de caminhos do procedimento empacotado. Não há API externa nesta feature; o contrato fixa os nomes, as superfícies e as verificações que o agente e o build devem respeitar.

## 1. Tabela de renomeação

| Referência | Nome antigo | Nome novo | Antes | Depois | Corte |
|---|---|---|---:|---:|---:|
| A1 | `01-definir-o-vocabulario-controlado-das-mensagens-de-parada.md` | `01-vocabulario-tecnico-das-paradas.md` | 62 | 37 | 40,3% |
| A2 | `02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md` | `02-catalogo-de-paradas-obrigatorias.md` | 72 | 38 | 47,2% |
| A3 | `03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md` | `03-arquivos-exigidos-para-integridade.md` | 70 | 40 | 42,9% |
| A4 | `04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md` | `04-politicas-e-seguranca-do-procedimento.md` | 87 | 43 | 50,6% |

Todos os caminhos são relativos a `llm-maven-flags-inference/05-referencias-normativas-do-procedimento/`. Os nomes novos preservam o numeral de dois dígitos, a extensão `.md` e a convenção de hífens. O maior nome novo tem 43 caracteres.

## 2. Superfícies afetadas

| Superfície | Arquivos | Linhas | Regra |
|---|---:|---:|---|
| Mapa do procedimento | 1 | 5 | Quatro entradas do inventário, posições 27 a 30, e a linha que cita A3 na regra de falha. |
| Dicionário da A2 | 1 | 18 | Cada uma das 18 linhas `Dicionário` aponta para o nome novo de A1. |
| Referências cruzadas | 20 | 24 | Exceto mapa e A2; inclui a linha de consumidores de A1. |
| Suítes de contrato | 3 | 12 | 4 linhas em `BuildArtifactsTest`, 4 em `PathRenameContractTest` e 4 em `HardStopContractTest`. |
| Specs históricas | 9 | 28 | 25 linhas em 6 arquivos de `specs/017-recompose-procedure-files/` e 3 linhas em 3 arquivos de `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/`. |

## 3. Contrato de busca e substituição

1. Buscar o caminho completo e o nome do arquivo, sem depender de maiúsculas e minúsculas.
2. Substituir o token exato, preservando o restante do texto.
3. Quando duas ocorrências estiverem na mesma linha, substituir as duas e contar a linha uma única vez.
4. Não substituir nomes antigos que apareçam como parte de outro nome ou em texto histórico fora das superfícies listadas.
5. Não criar redirect, atalho ou cópia de compatibilidade.

## 4. Invariantes

- 30 arquivos no procedimento; 24 Markdown; 6 JSON; 20 documentos; distribuição 2/8/10/6/4.
- 4 arquivos na quinta subpasta; 4 nomes novos; 0 nomes antigos como nome de arquivo.
- 30 entradas no mapa; ordem global inalterada; posições 27 a 30 com os nomes novos.
- 18 códigos, 18 mensagens e 18 linhas de dicionário na A2.
- 24 linhas em 20 arquivos de referências cruzadas.
- 12 linhas em 3 suítes de contrato.
- 28 linhas em 9 arquivos de specs históricas.
- Conteúdo normativo preservado; apenas tokens de caminho mudam.
- README, os 6 JSON de `04-templates-de-contrato/`, `graphify-out/` e `target/` não são editados.
- As fixtures de integração não são executadas.
- O JAR instalado contém os quatro caminhos novos e zero nomes antigos.

## 5. Exceções de registro

A tabela de renomeação da `spec.md`, os arquivos `_gen` e este contrato podem citar os nomes antigos porque são registros da migração. Eles não contam como referências operacionais. `graphify-out/` e `target/` também podem conter nomes antigos; são saídas geradas e não entram na busca de aceite.

## 6. Verificação de aceite

| Verificação | Comando ou ação | Esperado |
|---|---|---|
| Nomes novos existem | Listar a quinta subpasta | 4 arquivos com os nomes da tabela. |
| Nomes antigos não existem | Listar a quinta subpasta | 0 arquivos com os nomes antigos. |
| Mapa | Ler as 5 linhas afetadas | 4 entradas e a linha de A3 com os nomes novos. |
| A2 | Contar linhas `Dicionário` | 18 com o nome novo de A1; 0 com o antigo. |
| Referências cruzadas | Buscar nos 20 arquivos | 24 linhas com nomes novos; 0 antigos. |
| Suítes de contrato | Buscar em `src/test` | 12 linhas com nomes novos; 0 antigos. |
| Specs históricas | Buscar nos 9 arquivos | 28 linhas com nomes novos; 0 antigos. |
| Build de contrato | `mvn clean test` | Suítes verdes. |
| JAR instalado | `mvn clean install -Darchetype.test.skip=true` e conferir o artefato | 4 caminhos novos; 0 antigos. |
| Fora do gate | Não executar `mvn clean integration-test` | Fixtures não executadas. |
