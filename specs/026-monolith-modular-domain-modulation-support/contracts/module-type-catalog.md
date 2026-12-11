# Contrato: Catálogo do `moduleType`

## Propósito

Este contrato define o que o catálogo e o projeto gerado prometem ao operador e ao pós-processador. Ele é a fonte para `ModuleTypeCatalogTest`, `MetadataContractTest` e `TemplateFlagConsistencyTest`.

## Flag pública

| Item | Valor |
|---|---|
| Chave | `moduleType` |
| Alias interno | `module_type` |
| Arquivo do catálogo | `property-37-module_type.xml` |
| Default | `domain-root` |
| Valores | `domain-root`, `domain-child`, `maven-root`, `maven-child`, `microservice-root`, `microservice-child` |
| Implementados | `domain-root`, `domain-child` |
| Reservados | `maven-root`, `maven-child`, `microservice-root`, `microservice-child` |
| Regex | `^(domain-root\|domain-child\|maven-root\|maven-child\|microservice-root\|microservice-child)$` |
| Validação semântica | Handler do pós-processador e procedimento |

## Projeto raiz (`domain-root`)

O projeto gerado como raiz precisa cumprir três promessas:

1. O pom contém `<edaModuleType>domain-root</edaModuleType>`.
2. A classe de inicialização usa `@SpringBootApplication(scanBasePackages = "${package}")`.
3. O restante do fluxo atual do archetype continua igual.

## Tipos reservados

| Valor | Resultado |
|---|---|
| `maven-root` | `ERRO [maven-root] MOD-10` |
| `maven-child` | `ERRO [maven-child] MOD-10` |
| `microservice-root` | `ERRO [microservice-root] MOD-10` |
| `microservice-child` | `ERRO [microservice-child] MOD-10` |

## Valor desconhecido

- Um valor fora da lista aborta com `ERRO [<valor>] MOD-11`.
- A mensagem lista os seis valores permitidos.

## Despacho

| Entrada | Fluxo |
|---|---|
| ausente ou vazio | `domain-root` |
| `domain-root` | fluxo normal + handler do root |
| `domain-child` | handler do filho (stub na Fase 2) |
| reservado | `MOD-10` |
| desconhecido | `MOD-11` |

## Ordem do relatório

- O handler roda primeiro.
- O footer imprime o relatório depois do handler.
- O relatório do root é mínimo; o do filho lista alvos, arquivos, contrato, sandbox, lock, journal e passos manuais.

## Testes

- `ModuleTypeCatalogTest`: seis valores, default, regex, marcador e varredura.
- `MetadataContractTest`: 30 flags e 45 entidades.
- `TemplateFlagConsistencyTest`: nenhum token de flag morto.
- `FixturesMatrixTest`: `moduleType` no allowlist `NOT_EXERCISED`.
- `basic/verify.groovy`: marcador e varredura no projeto gerado.