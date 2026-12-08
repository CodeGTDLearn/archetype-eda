# Contrato: Checagens de Consistência do README

**Feature**: `023-c2-modular-monolith-domain-part5-modularization-docs`
**Arquivo**: `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy`
**Runner**: `src/test/groovy/run-archetype-post-generate-tests.groovy`

## 1. Check 3.9.11 — termos da F4

**Antes**:

```groovy
// 3.9.11: "fonte única de modelos" is released for documentation (the
// single-source feature is now the current work). The README still must not
// promise the roadmap Phase 3/Phase 4 or the parity oracle.
check("3.9.11 the README does not promise roadmap Phase 3 or Phase 4",
        !text.contains("Fase 3") && !text.contains("Fase 4") &&
                !text.toLowerCase().contains("oráculo de paridade"))
```

**Depois**:

```groovy
// 3.9.11: the source-single and parity-oracle features are delivered; the
// README may document "Fase 4" and the oracle. Phase 3 remains out of the
// published prose to avoid a chronological promise.
check("3.9.11 the README does not promise roadmap Phase 3",
        !text.contains("Fase 3"))
```

**Contrato**:

- “Fase 4” é permitido.
- “oráculo de paridade” é permitido.
- “Fase 3” continua proibido.
- O README não é alterado nesta checagem.

## 2. Check 3.3 — contagens fixas

**Antes**:

```groovy
check("3.3 the README does not hard-code the test counts: ${hardCoded}", hardCoded.isEmpty())
...
(text =~ /(?m)^.*\b\d+\s+(?:suites|suítes|checks|fixtures)\b.*$/)
```

**Depois**:

```groovy
check("3.3 the README does not hard-code the test or fixture counts: ${hardCoded}", hardCoded.isEmpty())
...
(text =~ /(?m)^.*\b\d+\s+(?:suites|suítes|checks|fixtures|pastas)\b.*$/)
```

**Contrato**:

- Qualquer linha com um número antes de `pastas`, `suites`, `suítes`, `checks` ou `fixtures` falha.
- “1 pasta = 1 cenário” não falha, porque não há número antes de `pastas`.
- A regra não publica nem exige contagem.

## 3. Bloco 3.10 — guarda da nova seção

**Recorte da seção**:

```groovy
def systemStart = text.indexOf('<a id="sistema-de-modularizacao-c2" name=')
def systemEnd = text.indexOf('<a id="acrescentando-novas-flags" name=', systemStart)
def system = (systemStart >= 0 && systemEnd > systemStart)
        ? text.substring(systemStart, systemEnd) : ""
```

**Recorte da CI**:

```groovy
def ciStart = text.indexOf('<a id="testabilidade-como-rodar-maven" name=')
def ciEnd = text.indexOf('<a id="testabilidade-verify-groovy-o-hook-pos-build" name=', ciStart)
def ciSection = (ciStart >= 0 && ciEnd > ciStart)
        ? text.substring(ciStart, ciEnd) : ""
```

**Checagens**:

| ID | Escopo | Condição |
|---|---|---|
| 3.10.1 | `system` | `!system.isEmpty()` |
| 3.10.2 | `system` | contém `C2`, `C1` e `extração futura` |
| 3.10.3 | `system` | contém `shell`, `parcial`, `cria a aplicação` e `acrescenta uma funcionalidade` |
| 3.10.4 | `system` | contém `src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json` e `src/test/java/<pacote base>/<entity_package_name>/contract/` |
| 3.10.5 | `system` | contém `fonte única`, `guarda`, `13`, `1 entidade transformada` e `0 cópias locais` |
| 3.10.6 | `system` | contém `oráculo de paridade`, `20 arquivos` e `-Deda.verify.parity=true` |
| 3.10.7 | `system` | contém `C1`, `migração` e `uma funcionalidade por execução` |
| 3.10.8 | `system` | contém `Cliente`, `Produto`, `clinica-dr-antonio` e `br.com.drantonio` |
| 3.10.9 | `system` | contém `35 opções`, `18 filesets`, `9 opções` e `2 filesets` |
| 3.10.10 | `ciSection` | contém os seis comandos do pipeline em ordem crescente de posição |
| 3.10.11 | `system` | contém `fatia compartilhada`, `não é produção` e `não compara o app inteiro` |
| 3.10.12 | `system` | cada `href="#..."` citado na seção resolve para um `id="..."` existente no README |

**Contrato**:

- As 12 checagens são independentes e têm mensagens próprias.
- Cada checagem falha quando o token correspondente desaparece.
- A checagem 3.10.10 falha também quando os seis comandos aparecem fora de ordem.
- Nenhuma checagem existente é removida ou enfraquecida.
- O bloco é inserido antes do `println ""` final.
- O build imprime `PASS: 3.10.1` até `PASS: 3.10.12`.

## 4. Contraprovas

As contraprovas são feitas em uma cópia controlada do README:

1. Salvar `README.md` em `target/README.backup`.
2. Inserir uma linha com “26 pastas”; rodar `mvn -B test`; esperar falha do check 3.3.
3. Restaurar o README.
4. Inserir “Fase 3”; rodar `mvn -B test`; esperar falha do check 3.9.11.
5. Restaurar o README.
6. Remover “oráculo de paridade”; rodar `mvn -B test`; esperar falha do check 3.10.6.
7. Restaurar o README e rodar `mvn -B clean test` para o aceite final.

## 5. Aceite

- Check 3.9.11 proíbe apenas “Fase 3”.
- Check 3.3 inclui `pastas`.
- Checks 3.10.1-3.10.12 existem e passam.
- As contraprovas falham como esperado.
- `mvn -B clean test` passa com 54/54 suítes.
