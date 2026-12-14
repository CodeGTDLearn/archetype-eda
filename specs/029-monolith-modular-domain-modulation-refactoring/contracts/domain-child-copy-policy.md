# Contract: Política de exclusões da cópia do módulo filho

## Propósito

Definir o contrato observável da política que a cópia seletiva do `domain-child` consulta. O contrato descreve o formato da política e o resultado esperado no projeto pai, sem detalhar a implementação.

## Escopo

- Aplica-se à cópia do domínio, de `src/test/java` e de `src/test/resources`.
- Não se aplica ao contrato namespaced, que tem passo próprio.
- A âncora de avaliação é a raiz do sandbox do módulo filho.

## Formato da política

- A política é uma lista declarada de padrões glob.
- A lista tem exatamente nove padrões.
- Cada padrão é avaliado contra o caminho relativo à raiz do sandbox.
- Um padrão que casa com um arquivo impede a cópia desse arquivo.
- `config/**` não faz parte da política.

## Padrões

| # | Padrão | Efeito |
|---|---|---|
| 1 | `pom.xml` | mantém o build do filho fora do pai |
| 2 | `**/ApiStarter.java` | mantém a classe de inicialização do filho fora, em qualquer nível |
| 3 | `src/test/resources/application.properties` | mantém a identidade do filho no nível raiz |
| 4 | `src/test/resources/application.yml` | mantém a identidade do filho no nível raiz |
| 5 | `src/test/resources/application.yaml` | mantém a identidade do filho no nível raiz |
| 6 | `src/test/resources/banner.txt` | mantém a identidade do filho no nível raiz |
| 7 | `src/test/resources/logback.xml` | mantém a identidade do filho no nível raiz |
| 8 | `src/test/resources/logback-spring.xml` | mantém a identidade do filho no nível raiz |
| 9 | `src/test/resources/contracts/**` | mantém a cópia genérica de contratos fora; o contrato namespaced tem passo próprio |

## Matriz de comportamento

| Arquivo no sandbox | Padrão que casa | Resultado no pai |
|---|---|---|
| `pom.xml` | 1 | não é copiado |
| `src/main/java/<pacote>/<dominio>/ApiStarter.java` | 2 | não é copiado |
| `src/main/java/<pacote>/<dominio>/config/**` | nenhum | é copiado |
| `src/main/java/<pacote>/<dominio>/config/**/*Test.java` | nenhum | é copiado |
| `src/test/resources/application.properties` | 3 | não é copiado |
| `src/test/resources/application-test.properties` | nenhum | é copiado |
| `src/test/resources/<subpasta>/application.properties` | nenhum | é copiado |
| `src/test/resources/contracts/contract.json` | 9 | não é copiado pela cópia genérica |
| contrato namespaced | passo próprio | é copiado e reescrito |

## Contrato namespaced

- O contrato é copiado para `src/test/resources/contracts/<domínio>/contract.json` no pai.
- O campo `package` é reescrito para o pacote do pai.
- A exclusão de `src/test/resources/contracts/**` vale apenas para a cópia genérica.

## Proteções existentes

- Hash, lock, journal e rollback continuam com o comportamento atual.
- Um destino já existente continua abortando com o código atual.
- Um sandbox inválido continua abortando com o código atual.

## Exemplos

1. **Dado** um filho com `ApiStarter.java` e `config/`, **quando** a cópia termina, **então** o pai não tem o `ApiStarter.java` e tem o `config/` com seus testes.
2. **Dado** um filho com `src/test/resources/application.properties`, **quando** a cópia termina, **então** o `application.properties` do pai é preservado.
3. **Dado** um filho com contrato, **quando** a cópia termina, **então** o contrato aparece no caminho namespaced com o `package` reescrito.

## Fora do contrato

- A implementação da checagem, o tipo do comparador e os nomes das funções internas.
- O redesenho do sandbox, lock, journal ou rollback.
- A remoção de código morto ou a atualização de specs históricas.
