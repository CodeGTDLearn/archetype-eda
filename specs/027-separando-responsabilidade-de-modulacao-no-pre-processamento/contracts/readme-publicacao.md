# Contrato — Publicação do README

**Artefato**: `README.md`
**Versão**: v1 (feature 027)

## Números publicados

| Ponto | Valor obrigatório |
|---|---|
| Arquivos do procedimento | 30 |
| Markdown | 24 |
| JSON | 6 |
| Documentos na ordem | 20 |
| Distribuição | 2 / 8 / 10 / 6 / 4 |
| Pasta `02-procedimento-do-agente` | 8 arquivos |

## Pontos afetados

1. **Estrutura** — diagrama da cadeia de prompts com os números acima.
2. **Linha do tempo** — 20 documentos; novo prompt na posição 7.
3. **Glossário** — entrada do prompt de modulação.
4. **Pasta de prompts** — descrição da pasta `02` com 8 arquivos.
5. **Seção de modulação** — prompt dedicado, `modulo_resolvido` e `targetDomainDir`.
6. **Flag `moduleType`** — resolução e dependência do contexto.
7. **Allowlist** — nota de `entity_name` apontando a seção correta.
8. **Grafo** — `targetDomainDir` e prompt dedicado.
9. **Build** — 30 arquivos, 24 Markdown, 6 JSON.
10. **Sanity check** — 30 arquivos.

## Invariantes

- Nenhum dos 10 pontos mantém 29, 23 ou 19.
- Contagens iguais às do mapa e da árvore.
- Conteúdo fora dos 10 pontos não muda.
- A definição do glossário é a mesma da primeira ocorrência no corpo.

## Verificação

- `ReadmeConsistencyTest` 2.3, 2.3.1 e 2.6.
- Busca por `29 arquivos`, `23 Markdown` e `19 documentos` nos pontos afetados.