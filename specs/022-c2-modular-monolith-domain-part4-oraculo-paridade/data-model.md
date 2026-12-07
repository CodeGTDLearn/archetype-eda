# Data Model: Oráculo de Paridade entre as Saídas do Shell e do Parcial

**Feature**: `022-c2-modular-monolith-domain-part4-oraculo-paridade`
**Date**: 2026-12-07

A feature não tem entidade de negócio. Os "dados" aqui são estruturas de verificação: a fatia comparada, o retrato de uma árvore, a diferença encontrada, o cenário fixo e a contraprova.

## Slice

Conjunto fechado de caminhos relativos que os dois caminhos devem produzir iguais.

| Campo | Tipo | Regra |
|---|---|---|
| `paths` | lista de texto | Lista fechada, sem curingas; caminhos relativos com barras `/` |

Invariantes:

- Tem exatamente 20 caminhos: 4 em `src/main/java/it/parity/produto/`, 15 em `src/test/java/it/parity/produto/contract/` e 1 em `src/test/resources/it/parity/produto/contract/contract.json`.
- Os 4 principais são `Produto.java`, `ProdutoController.java`, `ProdutoRepository.java` e `ProdutoService.java`.
- Os 10 fixos de contrato são `ContractAttributes.java`, `ContractJson.java`, `ContractKeyDiscardTest.java`, `ContractKeyNormalizationTest.java`, `ContractKeys.java`, `ContractNames.java`, `ContractNavigation.java`, `EntityFields.java`, `MalformedContractTest.java` e `TechnicalIdMappingTest.java`.
- Os 5 testes gerados são `SimpleAttributeFieldsTest.java`, `NoExtraEntityFieldTest.java`, `ContractRoundTripTest.java`, `SavedContractMatchesGeneratedModelTest.java` e `ContractTypeMappingTest.java`.
- O caminho do contrato não depende do nome da entidade; quando o cenário mudar de entidade, só mudam os caminhos que carregam `it/parity/produto`.

## SnapshotEntry

Retrato normalizado de um arquivo.

| Campo | Tipo | Regra |
|---|---|---|
| `relativePath` | texto | Caminho relativo à raiz comparada, barras `/` |
| `normalizedText` | texto | Conteúdo lido em UTF-8 com os três nomes substituídos por rótulos |

Invariantes:

- Um `SnapshotEntry` existe por arquivo lido.
- O texto normalizado é o mesmo para os dois caminhos quando não há divergência real.

## DifferenceKind

Enumeração dos três rótulos da spec.

| Valor | Texto impresso | Significado |
|---|---|---|
| `MISSING_IN_LEFT` | `faltando na esquerda` | O arquivo existe na direita e não na esquerda |
| `MISSING_IN_RIGHT` | `faltando na direita` | O arquivo existe na esquerda e não na direita |
| `CONTENT_DIFFERS` | `conteúdo difere` | O arquivo existe dos dois lados com texto normalizado diferente |

## Difference

Uma linha do relatório.

| Campo | Tipo | Regra |
|---|---|---|
| `kind` | `DifferenceKind` | Um dos três valores |
| `relativePath` | texto | Caminho relativo que sofreu a diferença |

Invariantes:

- A lista de diferenças é ordenada por `relativePath` e, no empate, por `kind`.
- Um mesmo caminho pode gerar no máximo uma diferença: falta na esquerda, falta na direita ou conteúdo difere.
- A lista vazia significa paridade.

## ParityScenario

Conjunto fixo de entradas das duas gerações.

| Campo | Tipo | Valor |
|---|---|---|
| `basePackage` | texto | `it.parity` |
| `entityName` | texto | `Produto` |
| `entityPackage` | texto | `produto` |
| `contract` | texto JSON | `{"entityName":"Produto","attributes":[{"name":"id","value":1},{"name":"nome","value":"Cadeira"}]}` |
| `customAttributes` | texto | `Long:id,String:nome` |
| `fullArtifactId` | texto | `app-parity-full` |
| `partialAppArtifactId` | texto | `app-parity-partial` |
| `partialSentinelArtifactId` | texto | `__eda_partial_sentinel__` |
| `auxEntityName` | texto | `Cliente` |
| `auxEntityPackage` | texto | `cliente` |
| `javaVersion` | texto | `21` |

Invariantes:

- O mesmo arquivo de contrato é usado nas duas gerações.
- As opções do caminho completo e do caminho parcial são as da spec (FR-012).
- A entidade da aplicação auxiliar é diferente da entidade comparada.
- A comparação real passa o mesmo `ParityScenario` para os dois lados; a checagem sintética de normalização usa um conjunto de nomes por lado.

## ParityReport

Resultado de uma comparação.

| Campo | Tipo | Regra |
|---|---|---|
| `comparedFiles` | inteiro | Igual a 20 no cenário fixo |
| `differences` | lista de `Difference` | Ordenada; vazia em paridade |
| `passed` | booleano | Verdadeiro somente quando `differences` está vazia |

Invariantes:

- O relatório imprime a contagem antes das diferenças.
- O resumo `ALL CHECKS PASSED` só aparece quando todas as checagens passam.

## MutationProbe

Contraprova da Fase 4.

| Campo | Tipo | Regra |
|---|---|---|
| `targetPath` | texto | `src/main/java/it/parity/produto/Produto.java` na cópia da esquerda |
| `appendedLine` | texto | `// parity probe` |
| `expectedKind` | `DifferenceKind` | `CONTENT_DIFFERS` |

Invariantes:

- A mutação ocorre somente na cópia, nunca na aplicação gerada nem no repositório.
- A comparação seguinte precisa devolver pelo menos uma diferença; lista vazia faz a verificação falhar.

## Relações

```text
ParityScenario ──gera──> duas aplicações ──extrai──> Slice (esquerda) + Slice (direita)
Slice ──lê──> SnapshotEntry[] ──compara──> Difference[] ──resume──> ParityReport
MutationProbe ──altera──> Slice (esquerda) ──compara──> Difference[] não vazia
```

## Validação derivada dos requisitos

| Regra | Requisito |
|---|---|
| Comparar somente a fatia | FR-001 |
| Duas gerações no mesmo cenário | FR-002 |
| Normalizar apenas três nomes | FR-003 |
| Três rótulos distintos e lista ordenada | FR-004 |
| Contagem impressa e resumo de aprovação | FR-005 |
| Falha com cada diferença listada | FR-006 |
| Quatro checagens sintéticas no build padrão | FR-007 |
| Build padrão sem geração | FR-008 |
| Registro único no runner, após o cenário combinado, já na Fase 1 | FR-009 |
| Confirmação do registro na Fase 2, com cobertura e consistência verdes sem alterar README | FR-010 |
| Fase 1 registra; Fase 2 confirma; nenhuma fase com build vermelho | FR-025 |
| Modo real opt-in com dispensa | FR-011 |
| Cenário fixo e mesmo contrato | FR-012 |
| Fatia de 4 + 15 + 1 | FR-013 |
| Aplicação auxiliar e acionamento do parcial | FR-014 |
| Contraprova real | FR-015 |
| Passo de CI na ordem definida | FR-016 |
