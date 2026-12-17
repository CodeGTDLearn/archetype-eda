# Data Model: Nomes Curtos para as Quatro Referências Normativas do Procedimento Empacotado

## Visão geral

A feature não cria entidade de domínio em código. O modelo abaixo descreve os artefatos e as invariantes que a renomeação precisa preservar. A fonte é a `spec.md`; os caminhos e as contagens são o contrato de compatibilidade.

## Entidades

### 1. Referência normativa renomeada

| Campo | Tipo | Regra |
|---|---|---|
| `id` | texto | `A1`, `A2`, `A3` ou `A4`. |
| `nome_antigo` | caminho | Nome atual da referência na quinta subpasta. |
| `nome_novo` | caminho | Nome de destino da tabela de renomeação. |
| `comprimento_antigo` | inteiro | 62, 72, 70 e 87 caracteres. |
| `comprimento_novo` | inteiro | 37, 38, 40 e 43 caracteres. |
| `corte_percentual` | decimal | 40,3%, 47,2%, 42,9% e 50,6%; todos entre 40% e 51%. |
| `papel` | texto | Vocabulário, catálogo de paradas, integridade ou políticas. |
| `consumidores` | lista | Arquivos que citam a referência. |
| `invariante_de_conteudo` | texto | Regras, termos, códigos, mensagens, exemplos e opções permanecem; só tokens de caminho mudam. |

Relações: cada referência pode ser citada pelo mapa, por prompts, por suítes de contrato e por specs históricas.

### 2. Procedimento empacotado

| Campo | Valor |
|---|---|
| `total_arquivos` | 30 |
| `markdown` | 24 |
| `json` | 6 |
| `documentos` | 20 |
| `distribuicao` | 2 / 8 / 10 / 6 / 4 |
| `subpastas` | 5 |
| `fonte_do_inventario` | mapa da primeira subpasta |

Relações: o procedimento contém quatro referências renomeadas e 26 unidades que não mudam.

### 3. Entrada do mapa

| Campo | Tipo | Regra |
|---|---|---|
| `posicao` | inteiro | 1 a 30. |
| `caminho` | caminho | Caminho completo relativo a `llm-maven-flags-inference/`. |
| `formato` | texto | Markdown ou JSON. |
| `categoria` | texto | Prompt, documento de enquadramento, template ou referência. |
| `afetada` | booleano | Verdadeiro nas posições 27 a 30 e na linha de A3 da regra de falha. |

Invariantes: 30 entradas; ordem global inalterada; as posições 27 a 30 recebem os quatro nomes novos; a linha que cita A3 também recebe o nome novo.

### 4. Linha de dicionário da A2

| Campo | Tipo | Regra |
|---|---|---|
| `codigo` | texto | Um dos 18 códigos de parada; não muda. |
| `mensagem` | texto | Texto da parada; não muda. |
| `linha_dicionario` | texto | Aponta para A1; recebe o caminho novo. |
| `total` | inteiro | 18 linhas, 18 códigos e 18 mensagens. |

Invariantes: 18 ocorrências do caminho novo de A1; zero do antigo; campos, exemplos e opções preservados.

### 5. Linha de suíte de contrato

| Campo | Tipo | Regra |
|---|---|---|
| `suite` | texto | `BuildArtifactsTest`, `PathRenameContractTest` ou `HardStopContractTest`. |
| `linhas` | inteiro | 4 por suíte; 12 no total. |
| `caminho` | caminho | Caminho exato de uma referência A1 a A4. |
| `resultado` | texto | A suíte deve passar com os caminhos novos. |

Invariantes: 12 linhas com nomes novos; zero nomes antigos em `src/test`.

### 6. Referência em spec histórica

| Campo | Tipo | Regra |
|---|---|---|
| `arquivo` | caminho | Um dos 9 arquivos de 017 e 027. |
| `linhas` | inteiro | 25 linhas em 6 arquivos de 017 e 3 linhas em 3 arquivos de 027. |
| `total` | inteiro | 28 linhas em 9 arquivos. |
| `conteudo` | texto | Só o token de caminho muda; o restante do texto permanece. |

Invariantes: zero nomes antigos nos 9 arquivos; 28 linhas com os nomes novos.

### 7. JAR instalado

| Campo | Tipo | Regra |
|---|---|---|
| `caminho` | artefato | JAR publicado no repositório local. |
| `entradas_novas` | inteiro | 4 caminhos novos. |
| `entradas_antigas` | inteiro | 0 nomes antigos. |
| `comando` | texto | `mvn clean install -Darchetype.test.skip=true`. |

Invariantes: o JAR reflete os nomes novos; as fixtures de integração não são executadas.

### 8. Registro da migração

| Campo | Tipo | Regra |
|---|---|---|
| `tabela_da_spec` | texto | Tabela de renomeação da `spec.md`; pode citar os quatro nomes antigos. |
| `arquivos_gen` | lista | Snapshots em `_gen`; podem citar os nomes antigos. |
| `fora_do_trajeto` | lista | `graphify-out/` e `target/`; não são editados. |
| `busca_de_aceite` | texto | Exclui os registros acima; cobre mapa, mensagens, prompts, testes e 9 specs. |

Invariantes: nenhum arquivo operacional usa nomes antigos; os registros são a única exceção autorizada.

## Regras de validação

1. Os quatro nomes novos existem na quinta subpasta; os quatro antigos não existem como nome de arquivo.
2. O procedimento mantém 30 arquivos, 24 Markdown, 6 JSON, 20 documentos e distribuição 2/8/10/6/4.
3. O mapa mantém 30 entradas e a ordem global; as posições 27 a 30 e a linha de A3 usam os nomes novos.
4. A A2 mantém 18 códigos, 18 mensagens e 18 linhas de dicionário apontando para A1.
5. Os 20 arquivos mantêm 24 linhas de referências cruzadas, todas com nomes novos.
6. As 3 suítes mantêm 12 linhas, todas com nomes novos, e passam.
7. Os 9 arquivos de specs mantêm 28 linhas, todas com nomes novos.
8. O conteúdo normativo não muda além dos tokens de caminho.
9. O README, `graphify-out/`, `target/` e os 6 JSON não são editados.
10. As fixtures de integração não são executadas; o install usa `-Darchetype.test.skip=true`.
11. O JAR instalado contém os quatro caminhos novos e zero antigos.

## Fluxo de aplicação

| Etapa | Entrada | Saída | Depende de |
|---|---|---|---|
| Fase 1 | Quatro nomes antigos; mapa; suítes | Quatro nomes novos; mapa atualizado; 12 linhas de teste | — |
| Fase 2 | A2 com 18 linhas de dicionário | 18 linhas apontando para A1 novo | Fase 1 |
| Fase 3 | 20 arquivos com 24 linhas | 24 linhas com nomes novos | Fases 1 e 2 |
| Fase 4 | 9 arquivos de specs com 28 linhas | 28 linhas com nomes novos; JAR instalado | Fases 1, 2 e 3 |

## Matriz de contagens

| Superfície | Arquivos | Linhas | Nomes antigos permitidos |
|---|---|---|---|
| Quinta subpasta | 4 | — | 0 como nome de arquivo |
| Mapa | 1 | 5 | 0 |
| A2 | 1 | 18 | 0 |
| Prompts e documentos | 20 | 24 | 0 |
| Suítes de contrato | 3 | 12 | 0 |
| Specs históricas | 9 | 28 | 0 |
| Spec desta feature | 1 | 4 (tabela) | 4 (registro) |
| `_gen` | 2 | — | Registro |
| `graphify-out/` e `target/` | — | — | Fora do trajeto |
