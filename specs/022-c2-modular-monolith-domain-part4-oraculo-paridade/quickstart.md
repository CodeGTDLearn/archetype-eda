# Quickstart: Oráculo de Paridade entre as Saídas do Shell e do Parcial

**Feature**: `022-c2-modular-monolith-domain-part4-oraculo-paridade`
**Date**: 2026-12-07

Guia de validação. Ele mostra como provar, na prática, que o oráculo funciona. Detalhes de implementação ficam em [plan.md](./plan.md) e nas tarefas.

## Pré-requisitos

- Windows ou POSIX (família de sistemas operacionais parecidos com Unix/Linux) com Maven 3.9.16 e JDK 21 (Java Development Kit: conjunto de ferramentas para compilar e rodar Java).
- Executar tudo a partir da raiz do repositório.
- Os artefatos do shell e do parcial instalados no repositório local Maven.

```powershell
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B -f feature-archetype/pom.xml clean install
```

## Cenário 1 — Build padrão sem geração

Prova que o build diário continua barato e que a suíte nova está registrada. O registro é feito na Fase 1; a Fase 2 apenas confirma o registro, a cobertura, a consistência e as contagens.

```powershell
mvn -B clean test
```

Esperado:

- 54 de 54 suítes passam.
- A suíte `ParityOracleTest.groovy` aparece no log.
- A suíte imprime `SKIP: ParityOracleTest runs only with -Deda.verify.parity=true` (a partir da Fase 3, quando a guarda opt-in entra).
- Nenhuma aplicação é gerada; nenhum diretório `app-parity-*` é criado no repositório.

## Cenário 2 — Comparação real em paridade

Prova que os dois caminhos produzem a mesma fatia.

```powershell
mvn -B test "-Deda.verify.parity=true"
```

Esperado:

- As duas aplicações são geradas em diretório temporário.
- O log informa `compared files: 20`.
- O log informa `differences: 0`.
- O log termina com `ALL CHECKS PASSED`.
- O repositório continua limpo (`git status` sem arquivos novos).

## Cenário 3 — Contraprova real

Prova que o comparador falha quando deveria. A suíte já faz isso automaticamente no mesmo comando do cenário 2.

Esperado no log do cenário 2:

```text
PASS: the oracle detects a mutated feature file
```

Para uma prova manual da falha, altere uma cópia da fatia antes de comparar (por exemplo, acrescente `// parity probe` ao final de `Produto.java` na cópia) e rode de novo: a verificação deve falhar com `conteúdo difere: src/main/java/it/parity/produto/Produto.java`.

## Cenário 4 — Gate na integração contínua

Prova que o portão roda sozinho a cada mudança.

1. Abra `.github/workflows/ci.yml` e confirme o passo `Parity oracle (opt-in)` entre `Combined end-to-end scenario (opt-in)` e `Integration fixtures`.

```powershell
Select-String -Path '.github/workflows/ci.yml' -Pattern 'eda.verify.parity=true'
```

2. Abra o pull request para `main` (ou publique em `main`) e confira o workflow verde no GitHub Actions.

Esperado: 1 ocorrência da propriedade; workflow verde com o passo.

## Cenário 5 — Regressão vizinha

Prova que os portões existentes continuam verdes.

```powershell
mvn -B test "-Deda.combined=true"
mvn -B clean integration-test
mvn -B test "-Deda.verify.installed.jar=true"
```

Esperado:

- Cenário combinado verde.
- Fixtures verdes (26 cenários).
- Verificação do JAR instalado verde.
- `git status` sem mudanças em `src/test/resources/projects/` e sem mudança no `README.md`.

## Diagnóstico rápido

| Sintoma | Causa provável | Ação |
|---|---|---|
| `SKIP` aparece mesmo com a propriedade ligada | Propriedade escrita com erro de digitação | Usar exatamente `-Deda.verify.parity=true` |
| Diferença em todos os arquivos da fatia | Normalização não aplicada ou ordem errada | Conferir a ordem da tabela de normalização em `contracts/parity-oracle.md` |
| `faltando na direita` em muitos arquivos | Parcial não instalado ou instalação desatualizada | Reinstalar o parcial e rodar de novo |
| Aplicação não gerada | Artefato do shell ausente no repositório local | Rodar o primeiro comando de instalação acima |
| Build falha na checagem de cobertura | Suíte registrada duas vezes ou contagem desatualizada | Conferir 1 registro no runner e a contagem 54 |
| Mutação não detetada | Normalização cobrindo comentário | Revisar a normalização: só os três nomes são substituídos |

## Limpeza

Os diretórios temporários são removidos no fim da suíte. Se algo sobrar, apague manualmente:

```powershell
Get-ChildItem -Path ([System.IO.Path]::GetTempPath()) -Filter 'eda-parity-*' -Directory |
    Remove-Item -Recurse -Force
```
