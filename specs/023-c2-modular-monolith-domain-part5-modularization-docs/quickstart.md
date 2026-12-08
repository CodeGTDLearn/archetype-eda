# Quickstart: Documentação do Sistema de Modularização C2

**Feature**: `023-c2-modular-monolith-domain-part5-modularization-docs`
**Date**: 2026-12-08
**Spec**: [spec.md](./spec.md)

## Pré-requisitos

- Branch: `023-c2-modular-monolith-domain-part5-modularization-docs`.
- Working tree limpo antes de começar.
- Java 17 e Maven 3.9.x; o CI usa JDK 21.
- Build de base verde: `mvn -B test` com 54/54 suítes.

```powershell
git status --short
mvn -B test
```

**Esperado**: working tree limpo; `54/54 suite(s) passed`; `ALL CHECKS PASSED` nas suítes.

## Cenário 1 — Termos da F4 liberados

```powershell
mvn -B test
Select-String -Path README.md -Pattern 'Fase 3'
Select-String -Path README.md -Pattern 'Fase 4'
Select-String -Path README.md -Pattern 'oráculo de paridade'
```

**Esperado**:

- `mvn -B test` passa.
- `Fase 3` retorna 0 ocorrências.
- `Fase 4` e `oráculo de paridade` ainda retornam 0 nesta fase; o README não muda.
- O check `3.9.11 the README does not promise roadmap Phase 3` aparece no log como `PASS`.

## Cenário 2 — Contagem fixa de pastas removida

```powershell
Select-String -Path README.md -Pattern '22 pastas'
Select-String -Path README.md -Pattern '1 pasta = 1 cenário'
mvn -B test
```

**Esperado**:

- `22 pastas` retorna 0.
- `1 pasta = 1 cenário` retorna 1.
- `mvn -B test` passa.

## Cenário 3 — Contagem de pastas bloqueada

```powershell
Copy-Item README.md target/README.backup -Force
Add-Content README.md '26 pastas'
mvn -B test
Copy-Item target/README.backup README.md -Force
mvn -B test
```

**Esperado**:

- A primeira execução falha no check 3.3.
- Depois da restauração, o build volta a passar.
- O README não fica alterado.

## Cenário 4 — Seção aberta e exemplo

```powershell
Select-String -Path README.md -Pattern 'sistema-de-modularizacao-c2','Sistema de Modularização C2','C2','C1','shell','parcial','Cliente','Produto'
Select-String -Path README.md -Pattern 'SHELL','PARCIAL'
Select-String -Path README.md -Pattern 'clinica-dr-antonio','br.com.drantonio'
mvn -B test
```

**Esperado**:

- Todos os tokens da seção, do diagrama e do exemplo aparecem.
- O item do índice aponta para `#sistema-de-modularizacao-c2`.
- `mvn -B test` passa.

## Cenário 5 — Arquitetura, contrato e fonte única

```powershell
Select-String -Path README.md -Pattern 'ApiStarter.java','config/authentication','config/properties','config/routes'
Select-String -Path README.md -Pattern 'fonte única','guarda','13','1 entidade transformada','0 cópias locais'
Select-String -Path README.md -Pattern '35 opções','18 filesets','9 opções','2 filesets'
Select-String -Path README.md -Pattern 'src/test/resources/contracts/contract.json'
mvn -B test
```

**Esperado**:

- Todos os tokens positivos aparecem.
- O caminho antigo `src/test/resources/contracts/contract.json` retorna 0.
- `mvn -B test` passa.

## Cenário 6 — Oráculo, limites, testes e CI

```powershell
Select-String -Path README.md -Pattern 'oráculo de paridade','20 arquivos','-Deda.verify.parity=true','C1','migração','uma funcionalidade por execução'
Select-String -Path README.md -Pattern 'mvn -B clean install "-Darchetype.test.skip=true"'
Select-String -Path README.md -Pattern 'mvn -B -f feature-archetype/pom.xml clean install'
Select-String -Path README.md -Pattern 'mvn -B test "-Deda.combined=true"'
Select-String -Path README.md -Pattern 'mvn -B test "-Deda.verify.parity=true"'
Select-String -Path README.md -Pattern 'mvn -B clean integration-test'
Select-String -Path README.md -Pattern 'mvn -B test "-Deda.verify.installed.jar=true"'
mvn -B test
```

**Esperado**:

- Todos os tokens do oráculo, dos limites e dos seis comandos aparecem.
- A seção de CI não diz mais “dois comandos”.
- `mvn -B test` passa.

## Cenário 7 — Guarda anti-drift

```powershell
mvn -B clean test
Select-String -Path src/test/archetype-post-generate/ReadmeConsistencyTest.groovy -Pattern '3.10.1','3.10.11'
```

**Esperado**:

- `mvn -B clean test` passa com 54/54 suítes.
- O log contém `PASS: 3.10.1` até `PASS: 3.10.11`.

### Contraprova da guarda

```powershell
Copy-Item README.md target/README.backup -Force
(Get-Content README.md -Raw) -replace 'oráculo de paridade','oraculo' | Set-Content README.md -Encoding UTF8
mvn -B test
Copy-Item target/README.backup README.md -Force
mvn -B clean test
```

**Esperado**:

- A execução com o token removido falha no check 3.10.6.
- A restauração e o build final passam.

## Validação final

```powershell
mvn -B clean test
git diff --stat
git status --short
```

**Esperado**:

- `mvn -B clean test` passa com 54/54 suítes.
- O diff toca apenas `README.md`, `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` e os artefatos de `specs/023...`.
- Nenhum código de produção, catálogo, opção, fileset ou comportamento foi alterado.
- A documentação histórica permanece intacta.

## Notas

- A contraprova altera o README temporariamente; restaure antes do build final.
- O `target/README.backup` é descartável e fica fora do controle de versão.
- Não rode `mvn clean install` como aceite da F5; o build de documentação é `mvn -B clean test`.
- Se o build falhar por artefato em cache, valide a instalação limpa do shell e do parcial antes de culpar o código.
