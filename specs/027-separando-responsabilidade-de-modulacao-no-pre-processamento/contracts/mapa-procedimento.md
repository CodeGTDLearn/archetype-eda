# Contrato — Mapa do procedimento

**Artefato**: `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`
**Versão**: v2 (feature 027)

## Publicação obrigatória

| Item | Valor |
|---|---|
| Arquivos | 30 |
| Markdown | 24 |
| JSON | 6 |
| Documentos na ordem global | 20 |
| Distribuição | 2 / 8 / 10 / 6 / 4 |

## Ordem global

A ordem tem 20 entradas, sem repetição. A entrada 7 é:

```text
02-procedimento-do-agente/03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md
```

As entradas 8 a 20 correspondem às antigas 7 a 19, deslocadas em +1.

## Invariantes

1. O mapa é a única fonte do inventário e da ordem; os prompts não repetem a lista.
2. A distribuição soma 30.
3. Markdown + JSON = 30.
4. O caminho de cada entrada existe na árvore.
5. O nome do arquivo carrega o número que aparece antes dele na pasta.

## Consumidores

- `05-referencias-normativas-do-procedimento/03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md` cita o total (29 → 30) e aponta para o mapa.
- README publica as mesmas contagens.
- `ProcedureContractTest` 1.25 e `ReadmeConsistencyTest` 2.3 / 2.3.1 guardam os números.

## Verificação

```powershell
(Get-ChildItem 'src\main\resources\llm-maven-flags-inference' -Recurse -File).Count          # 30
(Get-ChildItem 'src\main\resources\llm-maven-flags-inference' -Recurse -File -Filter *.md).Count   # 24
(Get-ChildItem 'src\main\resources\llm-maven-flags-inference' -Recurse -File -Filter *.json).Count # 6
```