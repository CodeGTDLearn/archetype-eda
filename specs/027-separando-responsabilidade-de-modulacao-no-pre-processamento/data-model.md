# Data Model — 027 Individualização da Modulação no Pré-Processamento

**Data**: 2026-12-11
**Fase**: 1 (design)

As entidades abaixo são conceituais: descrevem o que o procedimento empacotado carrega e publica. Não há banco de dados; o armazenamento é o sistema de arquivos.

---

## 1. `modulo_resolvido`

Estado único da resolução de módulo, produzido pelo novo prompt e consumido pelos seguintes.

| Campo | Tipo | Obrigatório | Regra |
|---|---|---|---|
| `tipo` | enum `domain-root` \| `domain-child` | sim | Vem de `moduleType`; não pode ser inferido de outro campo. |
| `projeto_pai` | caminho absoluto | só em `domain-child` | Descoberto e validado antes da geração; nunca presumido. |
| `target_domain_dir` | caminho absoluto | sim | Pasta do domínio no projeto pai; distinta de `output_directory`. |
| `sandbox` | caminho absoluto | só em `domain-child` | Pasta temporária isolada; não é o destino final. |
| `output_directory` | caminho absoluto | sim | Pasta de saída da geração; consumida pelo prompt de coordenadas. |
| `verificacao` | comando ou referência | sim | Usado na verificação e no relatório. |

**Relações**:
- `modulo_resolvido` é produzido por `02/03` e consumido por `02/04`, `02/05`, `02/06`, `02/07` e `02/08`.
- Nenhum prompt consome `destino_validado` para decidir modulação; ele é só a validação inicial do destino.

**Regras de validação**:
- RV1: `tipo=domain-child` exige `projeto_pai` e `sandbox` preenchidos.
- RV2: `tipo=domain-root` não exige `projeto_pai` nem `sandbox`.
- RV3: `target_domain_dir` e `output_directory` nunca podem ser o mesmo caminho.
- RV4: `moduleType` fora de `domain-root`/`domain-child` para com parada clara.
- RV5: nenhum caminho pode ficar dentro da árvore do archetype.

**Transições**:
```text
spec_validada ──▶ modulo_resolvido ──▶ coordenadas_modulo ──▶ comando_maven ──▶ modulo_gerado
                        │                                         │
                        └──────────── verificação ◀───────────────┘
```

---

## 2. `inventario_procedimento`

Fonte única: `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`.

| Campo | Antes | Depois | Regra |
|---|---|---|---|
| `total_arquivos` | 29 | 30 | Igual à soma da distribuição. |
| `markdown` | 23 | 24 | Um Markdown novo; os 6 JSON não mudam. |
| `json` | 6 | 6 | Sem alteração. |
| `documentos` | 19 | 20 | Ordem global ganha uma entrada. |
| `distribuicao` | 2/7/10/6/4 | 2/8/10/6/4 | Só a pasta `02` cresce. |
| `entrada_nova` | — | 7 | Antes da preparação das coordenadas. |

**Regras de validação**:
- RV6: soma da distribuição = `total_arquivos`.
- RV7: `markdown + json = total_arquivos`.
- RV8: a ordem global tem exatamente `documentos` entradas, sem repetição de caminho.
- RV9: o item 7 é o novo prompt e todos os seguintes estão deslocados em +1.

---

## 3. `documentacao_publica`

Seções do README afetadas e o que cada uma publica.

| Seção | Publica | Regra |
|---|---|---|
| Estrutura e linha do tempo | 30 arquivos, 24 Markdown, 6 JSON, 2/8/10/6/4, 20 documentos | Deve bater com o mapa. |
| Lista de documentos | Ordem global com 20 entradas | Mesma ordem do mapa. |
| Glossário | Entrada do prompt de modulação | Definição igual à do corpo. |
| Pasta de prompts | 8 arquivos na pasta `02` | Bate com a árvore. |
| Seção de modulação | `targetDomainDir`, `modulo_resolvido`, fronteira com o contrato | Não duplica a regra do prompt. |
| Flag `moduleType` | Resolução e dependência do contexto | Não promete comportamento novo. |
| Allowlist | Seção correta da derivação de `entity_name` | Referência válida. |
| Grafo | `targetDomainDir` e prompt dedicado | Sem nós órfãos. |
| Build | 30 arquivos, 24 Markdown, 6 JSON | Sem referência a 29. |
| Sanity check | 30 arquivos | Sem referência a 29. |

**Regras de validação**:
- RV10: nenhuma seção afetada mantém 29, 23 ou 19 nos pontos citados.
- RV11: contagens do README iguais às do mapa e da árvore.
- RV12: conteúdo fora dos 10 pontos permanece intacto.

---

## 4. `prompt_de_modulacao`

Arquivo novo em `02-procedimento-do-agente/`.

| Campo | Valor |
|---|---|
| Caminho | `02-procedimento-do-agente/03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md` |
| Cabeçalho obrigatório | `Sequência`, `Entradas`, `Entrega`, `Paradas`, `Referências normativas` |
| Entradas | `spec_validada`, `destino_validado` |
| Entrega | `modulo_resolvido` |
| Proibições | não repetir linha de comando, modelo aninhado, materialização do contrato ou listas de caminhos |

**Regras de validação**:
- RV13: os cinco campos de cabeçalho estão nas cinco primeiras linhas, na ordem.
- RV14: o prompt não contém `maven-archetype-plugin:3.4.1:generate`.
- RV15: o prompt não contém o bloco do modelo aninhado (`### 1.2 Campos do POJO`).
- RV16: o prompt não repete a lista de caminhos; referencia o mapa.