# Quickstart — Remover o Redirect Legado do Procedimento Empacotado

**Feature**: 016-remove-legacy-redirect | **Date**: 2026-11-30 | **Spec**: [spec.md](./spec.md)

Este roteiro prova que a feature funciona de ponta a ponta. Ele não substitui as suítes; ele mostra como executá-las e o que conferir.

## Pré-requisitos

- Repositório na raiz `C:\DEV\SCRIPTS\archetype-v2-eda` (ou no diretório equivalente).
- JDK (Java Development Kit: conjunto de ferramentas para compilar e executar Java) 21 disponível.
- Maven (ferramenta que compila o projeto e executa os testes) 3.9.x disponível.
- PowerShell no Windows ou shell POSIX (padrão de sistemas operacionais parecidos com Unix, como Linux e macOS).
- Nenhuma alteração manual em `target/` ou `graphify-out/`; essas pastas são saídas geradas.

## Cenário 0 — Linha de base (opcional)

Execute antes de qualquer alteração para registrar o estado inicial.

```powershell
$root = 'src/main/resources/llm-maven-flags-inference'
$files = Get-ChildItem $root -Recurse -File
"total=$($files.Count)"
"md=$(($files | Where-Object Extension -eq '.md').Count)"
"json=$(($files | Where-Object Extension -eq '.json').Count)"
Get-ChildItem $root -Directory | Select-Object -ExpandProperty Name
(Get-ChildItem "$root/01-inicializacao" -File).Count
(Get-ChildItem "$root/02-procedimento-do-agente" -File).Count
Test-Path 'src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md'
```

**Esperado antes da feature**: 19 arquivos, 13 Markdown, 6 JSON, 4 subpastas, 2 arquivos em `01-inicializacao`, 5 em `02-procedimento-do-agente`, e `True` para o redirect.

## Cenário 1 — Fase 1: remoção e ausência na árvore

Depois de remover o redirect e as pastas vazias, valide a fonte e a saída do build.

```powershell
mvn -B clean test
```

```powershell
Test-Path 'src/main/resources/utils'
Test-Path 'src/main/resources/utils/01-entrada-inicializacao'
Test-Path 'target/classes/utils'
Test-Path 'src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md'
```

**Esperado**: os quatro comandos retornam `False`; `mvn -B clean test` termina com sucesso; as contagens do Cenário 0 continuam 19/13/6/4 e 2/5.

## Cenário 2 — Fase 2: purga textual e guardas anti-drift

Verifique as quatro suítes.

```powershell
$suites = @(
  'src/test/archetype-post-generate/PathRenameContractTest.groovy',
  'src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy',
  'src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy',
  'src/test/archetype-post-generate/ContractTemplateRenameContractTest.groovy'
)
Select-String -Path $suites -Pattern 'utils/'
Select-String -Path $suites -Pattern 'legacy redirect|redirect legado|stub'
```

**Esperado**:

- O primeiro comando só encontra ocorrências dentro de guardas anti-drift (por exemplo, a asserção que proíbe `utils/`).
- O segundo comando não encontra referência operacional ao redirect ou ao stub.
- As duas ocorrências que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest` continuam presentes como guardas.
- `mvn -B clean test` continua verde.

## Cenário 3 — Fase 3: JAR instalado e bateria final

Execute os três comandos na ordem.

```powershell
mvn -B clean test
mvn -B clean install
mvn -B test -Deda.verify.installed.jar=true
```

Inspecione o JAR instalado.

```powershell
$jar = Join-Path $env:USERPROFILE '.m2/repository/com/eda-archetype/eda-archetype/0.0.1-SNAPSHOT/eda-archetype-0.0.1-SNAPSHOT.jar'
Test-Path $jar
(jar tf $jar | Select-String '^utils/').Count
(jar tf $jar | Select-String '^llm-maven-flags-inference/.+\.(md|json)$').Count
jar tf $jar | Select-String 'llm-maven-flags-inference/01-inicializacao/00-entry-point.md'
```

**Esperado**:

- O JAR existe.
- `0` entradas `utils/`.
- `19` arquivos do procedimento.
- O ponto de entrada novo aparece.

## Cenário 4 — Escopo e integridade final

Confira o procedimento, o índice e o escopo.

```powershell
$root = 'src/main/resources/llm-maven-flags-inference'
$files = Get-ChildItem $root -Recurse -File
"total=$($files.Count) md=$(($files | Where-Object Extension -eq '.md').Count) json=$(($files | Where-Object Extension -eq '.json').Count)"
(Get-ChildItem "$root/01-inicializacao" -File).Count
(Get-ChildItem "$root/02-procedimento-do-agente" -File).Count
(Get-Content "$root/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md" | Select-String '^\| \d+ \|').Count
Select-String -Path 'README.md','pom.xml' -Pattern 'utils/'
```

**Esperado**:

- 19 arquivos, 13 Markdown, 6 JSON, 2 em `01-inicializacao`, 5 em `02-procedimento-do-agente`.
- 19 linhas de tabela no índice.
- 0 ocorrências de `utils/` em `README.md` e `pom.xml`.
- Nenhum redirect substituto criado.
- `README.md`, `pom.xml`, o código de produção e os 19 arquivos do procedimento inalterados.
- Nenhuma spec em `specs/` ou `specs/_archive/` reescrita.

Para conferir o escopo, inspecione o diff no seu cliente Git. Este roteiro não executa comandos git.

## Resultados esperados

| Verificação | Resultado |
|---|---|
| Arquivos sob `src/main/resources/utils/` | 0 |
| Entradas `utils/` em `target/classes` | 0 |
| Entradas `utils/` no JAR instalado | 0 |
| Arquivos do procedimento no JAR | 19 de 19 |
| Contagem do procedimento | 19 arquivos, 13 Markdown, 6 JSON, 4 subpastas |
| Contagem de `01-inicializacao` | 2 |
| Contagem de `02-procedimento-do-agente` | 5 |
| Linhas do índice | 19 |
| Suítes que exigem o stub | 0 |
| Referências operacionais ao redirect nas suítes | 0 |
| Guardas anti-drift ativas | Sim, inclusive as duas de `ProcedureEntryRenameContractTest` |
| `mvn -B clean test` | Passa |
| `mvn -B clean install` | Passa |
| `mvn -B test -Deda.verify.installed.jar=true` | Passa |

## Problemas comuns

| Sintoma | Causa provável | Correção |
|---|---|---|
| `target/classes/utils` ainda existe | Build antigo, sem `clean` | Rodar `mvn -B clean test`; não apagar à mão |
| JAR instalado ainda tem `utils/` | Artefato velho no repositório local | Rodar `mvn -B clean install` e repetir a checagem opt-in |
| Pasta `utils/` ou `01-entrada-inicializacao/` vazia | Remoção incompleta | Remover as pastas vazias; a FR-002 exige a ausência |
| Suíte ainda exige o stub | Fase 1 incompleta | Trocar a asserção de existência por asserção de ausência |
| Guarda anti-drift sumiu | Purga textual agressiva | Restaurar as asserções negativas, inclusive as duas de `ProcedureEntryRenameContractTest` |
| Contagem diferente de 19/13/6/4 | Arquivo criado ou removido fora do escopo | Reverter a mudança e conferir o contrato de layout |

## Fontes

- `specs/016-remove-legacy-redirect/spec.md`
- `specs/016-remove-legacy-redirect/plan.md`
- `specs/016-remove-legacy-redirect/research.md`
- `specs/016-remove-legacy-redirect/data-model.md`
- `specs/016-remove-legacy-redirect/contracts/procedure-layout.md`
- `specs/016-remove-legacy-redirect/contracts/suite-verification.md`
