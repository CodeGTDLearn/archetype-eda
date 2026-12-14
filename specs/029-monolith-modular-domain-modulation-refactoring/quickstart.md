# Quickstart: Cópia seletiva do módulo filho guiada por política declarada

## Propósito

Validar de ponta a ponta que o módulo filho `domain-child` não copia o `ApiStarter.java` do filho e preserva a pasta `config/` do domínio, com a política declarada, o README e o procedimento alinhados.

## Pré-requisitos

- JDK 21 (ou Java 17 no build local).
- Maven 3.9.
- PowerShell no Windows.
- Branch `029-monolith-modular-domain-modulation-refactoring`.

## Validação principal

Na raiz do repositório:

```powershell
mvn -B test
```

Esperado:

- 46 de 46 suítes Groovy passam.
- `BodyVariablesTest` confirma os nove padrões e a ausência de `config/**`.
- `DomainChildFlowTest` confirma o `ApiStarter.java` fora e o `config/` dentro.
- `ReadmeConsistencyTest` e os testes de contrato do procedimento passam.

## Validação de paridade com o CI

Opcional; reproduz a esteira do CI:

```powershell
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B clean integration-test
```

Esperado:

- O JAR do archetype é instalado.
- As fixtures de integração passam.
- O check opt-in do JAR instalado continua válido quando habilitado.

## Inspeções manuais

1. Abrir `src/main/resources/META-INF/archetype_post_generate_body/body-15-module-child-inclusions.groovy` e conferir:
   - nove padrões;
   - `config/**` ausente;
   - `**/ApiStarter.java` presente.
2. Abrir `src/test/archetype-post-generate/DomainChildFlowTest.groovy` e conferir:
   - o fixture cria `ApiStarter.java` e `config/`;
   - os checks exigem `config/` e os testes no pai;
   - o check exige `ApiStarter.java` fora.
3. Abrir a seção de modulação de domínio do `README.md` e conferir:
   - duas exclusões (`pom.xml` e `**/ApiStarter.java`);
   - o rótulo "exclusões do filho";
   - a nota de que o `config/` viaja.
4. Abrir a seção 4 do procedimento empacotado e conferir:
   - o pai não recebe `pom.xml` nem `ApiStarter.java`;
   - o `config/` viaja;
   - `config/**` não aparece como exclusão.

## Resultado esperado

- O pai recebe o domínio com `config/` e os testes correspondentes.
- O pai não recebe o `ApiStarter.java` do filho.
- O contrato namespaced continua copiado e reescrito.
- Hash, lock, journal e rollback continuam funcionando.
- Nenhuma suíte nova falha.

## Referências

- [spec.md](./spec.md)
- [plan.md](./plan.md)
- [data-model.md](./data-model.md)
- [contracts/domain-child-copy-policy.md](./contracts/domain-child-copy-policy.md)
