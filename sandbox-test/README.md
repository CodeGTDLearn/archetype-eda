# Sandbox test — domínio pai/filho

Suíte isolada para provar o fluxo `domain-root`/`domain-child` do archetype.
O harness copia o projeto para `%TEMP%`, usa um repositório Maven isolado e não altera `src/`.

## Objetivo

- Reproduzir o baseline das topologias e guardas.
- Medir o comportamento pretendido sem tocar no produto.
- Cobrir 39 casos L1 e 10 casos L2.

## Isolamento

- Raiz: `%TEMP%\eda-domain-test\<yyyyMMdd-HHmmss>`.
- Cópia: `pom.xml`, `README.md`, `src` e `specs`.
- Repositório Maven: `<run>/m2` por padrão; use `-MavenRepo` para um repositório já populado.
- Evidência: `<run>/evidence`.
- O repo real não é construído nem alterado.

## Pré-requisitos

- Windows PowerShell 5.1.
- Java 21.
- Maven (`mvn.cmd`).
- Groovy (`groovy`).
- Rede na primeira execução, salvo `-MavenRepo`.

## Quick start

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File sandbox-test/run.ps1 -Mode Baseline
```

Para inspecionar a evidência:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File sandbox-test/run.ps1 -Mode Baseline -Keep
```

## Modos

- `Baseline`: mede o comportamento atual; os dois bloqueios conhecidos aparecem como `MOD-05`/`MOD-06`.
- `Intended`: mede o alvo; T01/T03/T25 e T06/T07 ficam vermelhos até as correções/guards.
- `All`: executa os dois modos.
- `-Layer L1|L2|All` seleciona a camada.
- `-Case T01,T02` seleciona casos.
- `-List` imprime a matriz de 39 IDs.

`GUARD` significa qualquer falha com `ERRO [...] MOD-`.
`EXPECT-OK`/`EXPECT-ABORT` separam as duas pernas dos casos compostos.

## Matriz L1

| ID | Camada | Baseline | Intended |
|---|---|---|---|
| T01 | L1 | MOD-05 | OK |
| T02 | L1 | MOD-01 | MOD-01 |
| T03 | L1 | MOD-05 | OK |
| T04 | L1 | MOD-02 | MOD-02 |
| T05 | L1 | MOD-02 | MOD-02 |
| T06 | L1 | OK | GUARD |
| T07 | L1 | OK | GUARD |
| T08 | L1 | OK | OK |
| T09 | L1 | MOD-10 | MOD-10 |
| T10 | L2 | MOD-11 | MOD-11 |
| T11 | L2 | OK | OK |
| T12 | L1 | LEFTOVER | LEFTOVER |
| T13 | L1 | MOD-02 | MOD-02 |
| T14a | L1 | MOD-02 | MOD-02 |
| T14b | L1 | MOD-12 | MOD-12 |
| T15 | L1 | MOD-12 | MOD-12 |
| T16 | L2 | MOD-03 | MOD-03 |
| T17 | L1 | OK-NOSCAN | OK-NOSCAN |
| T18 | L2 | MOD-05 | MOD-05 |
| T19 | L1 | MOD-01 | MOD-01 |
| T20 | L2 | MOD-12 | MOD-12 |
| T21 | L2 | MOD-09 | MOD-09 |
| T22 | L1 | OK+ABORT | OK+ABORT |
| T23 | L1 | MOD-04 | MOD-04 |
| T24 | L1 | MOD-06 | MOD-06 |
| T25 | L1 | MOD-06 | OK |
| T26 | L1 | MOD-12+MOD-06 | MOD-12+MOD-06 |
| T27 | L1 | OK | OK |
| T28 | L1 | OK | OK |
| T29 | L2 | HASH-DIFF | HASH-DIFF |
| T30 | L2 | REWRITTEN | REWRITTEN |
| T31 | L1 | MOD-07 | MOD-07 |
| T32 | L1 | MOD-08 | MOD-08 |
| T33 | L1 | OK | OK |
| T34 | L2 | HASH-STALE | HASH-STALE |
| T35 | L2 | LOCK-SILENT | LOCK-SILENT |
| T36 | L1 | HIDDEN+TOKENS | HIDDEN+TOKENS |
| T37 | L1 | OK | OK |
| T38 | L1 | OK | OK |

## L2 — pós-processador composto

A Fase 2 adiciona `sandbox-test/L2/Run-ComposedCase.groovy`.
Ela cobre T10, T11, T16, T18, T20, T21, T29, T30, T34 e T35.
A seção será atualizada na Fase 2.

## Evidência

- `<run>/evidence/BASE-TEST.txt`: resultado do `mvn test` na cópia.
- `<run>/evidence/REPO-BEFORE.sha256` e `REPO-AFTER.sha256`.
- `<run>/evidence/RESULTS-<Mode>.md`.
- `<run>/cases/<case>-<variant>/`: logs e árvores antes/depois.
- Use `-Keep` para manter a raiz.

## Troubleshooting

- `Java 21 required`: ajuste o `java` do PATH.
- `run root is not under %TEMP%`: use um caminho temporário.
- `mvn.cmd not found`: instale o Maven ou ajuste o PATH.
- `groovy not found`: instale o Groovy 4.x.
- Falha de download: use `-MavenRepo` com um repositório populado.
- `jar:jar failed`: o `Build-Archetype` cai no fallback `install -DskipTests`; registre o footprint.

## Fora de escopo

- Corrigir P-01/P-02.
- Implementar os guards T06/T07.
- Rodar `mvn clean integration-test` das fixtures.
- Testar UI, rotas, beans e schema de banco.
