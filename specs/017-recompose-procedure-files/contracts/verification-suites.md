# Contrato: Suítes de Verificação

**Feature**: `017-recompose-procedure-files`
**Fonte de verdade**: [spec.md](../spec.md), Fase 4
**Data**: 2026-12-02

## Aplicação

As 11 suítes abaixo são atualizadas no lugar. Os nomes e o registro no runner permanecem iguais. As 6 primeiras são estruturais; as 5 últimas são semânticas. As 37 suítes restantes não são afetadas.

## Suítes estruturais

| Suíte | Alvo principal | O que deve provar |
|---|---|---|
| `BuildArtifactsTest.groovy` | inventário e `target/classes` | 29 caminhos, cinco categorias, 23 Markdown, 6 JSON e distribuição 2 / 7 / 10 / 6 / 4. |
| `PathRenameContractTest.groovy` | caminhos e JAR | novo entry point, 29 caminhos, cinco subseções e JAR com 29 arquivos. |
| `ProcedureEntryRenameContractTest.groovy` | `01-inicializacao/` | duas entradas em `01` e sete arquivos em `02`. |
| `ContractRuleRenameContractTest.groovy` | `03-regras-de-formacao-do-contrato/` | dez arquivos em `03`, 29 caminhos e papéis atualizados. |
| `FileRenameContractTest.groovy` | nomes e anti-drift | nomes atuais, contagens, ausência dos 13 nomes antigos e catálogo preservado. |
| `ContractTemplateRenameContractTest.groovy` | `04-templates-de-contrato/` | os 6 JSON nas linhas 20–25 do índice e as demais contagens. |

## Suítes semânticas

| Suíte | Alvo principal | O que deve provar |
|---|---|---|
| `HardStopContractTest.groovy` | A1, A2 e entry point | 18 mensagens em A2, dicionário em A1, Gates no novo entry point, 18 códigos e 20 traduções preservados. |
| `DestinationContractTest.groovy` | destino e execução | entrada em `01/00`; nativos em `02/03`; comando em `02/04`; execução em `02/05`; relatório em `02/07`; classificação em `03/01`; proveniência em `03/10`; distinção do diretório de execução em `02/05`. |
| `CatalogSyncContractTest.groovy` | catálogo e validação | validação em `03/08`; tabela crítica sob `### 1.1`; identidade nativa em `02/03`. |
| `ProcedureContractTest.groovy` | conteúdo e propriedade única | modelo aninhado em `03/05`; metachaves em `03/01`; cinco campos nos 17 prompts; command line completa só em `02/04`; classificação só em `03/01`; três formatos só em `03/06`. |
| `ReadmeConsistencyTest.groovy` | README e procedimento | novo entry point; plugin em `02/04`; `requiresProject` em `02/05`; contagens públicas coerentes. |

## Regras comuns

- As sete suítes que verificam o inventário validam a distribuição 2 / 7 / 10 / 6 / 4: `BuildArtifactsTest`, `ContractRuleRenameContractTest`, `ContractTemplateRenameContractTest`, `FileRenameContractTest`, `PathRenameContractTest`, `ProcedureEntryRenameContractTest` e `ReadmeConsistencyTest`.
- As verificações opt-in do JAR esperam 29 arquivos.
- A lógica de migrações antigas é substituída pelo contrato atual.
- As guardas anti-drift continuam capazes de detectar os 13 nomes antigos.
- As guardas novas falham na árvore antiga e passam na árvore nova.
- Os nomes das suítes e o registro no runner não mudam.
- Nenhuma suíte nova é registrada; nenhuma suíte atual é removida.

## Condições de falha

A suíte deve falhar quando:

- O total de arquivos for diferente de 29.
- A distribuição for diferente de 2 / 7 / 10 / 6 / 4.
- Um dos 13 nomes antigos reaparecer.
- Um dos 17 prompts não tiver os cinco campos.
- O template `mvn ...:generate` aparecer fora de `02/04`.
- A classificação aparecer fora de `03/01`.
- Os três formatos serializados aparecerem fora de `03/06`.
- A tabela crítica não estiver sob `### 1.1`.
- O JAR opt-in não tiver 29 arquivos.
- Um dos 6 JSON mudar de conteúdo.

## Verificação de aceite

| Comando | O que prova |
|---|---|
| `mvn -B clean test` | As 46 suítes, incluindo as 11 atualizadas, passam. |
| `mvn -B clean install "-Darchetype.test.skip=true"` | As suítes passam e o JAR é instalado. |
| `mvn -B clean integration-test` | As fixtures passam com o novo procedimento. |
| `mvn -B test "-Deda.verify.installed.jar=true"` | O JAR instalado contém 29 arquivos e as referências. |

## Evidência de que a guarda detecta a árvore antiga

A prova é feita em uma cópia temporária da árvore antiga, fora do repositório. A suíte atualizada é executada contra a cópia e deve falhar. A árvore real não é alterada. O resultado esperado é:

- Falha por contagem diferente de 29.
- Falha por distribuição diferente de 2 / 7 / 10 / 6 / 4.
- Falha por nome antigo presente.
- Falha por template ou classificação em local proibido.

Depois da prova, a cópia temporária é descartada.
