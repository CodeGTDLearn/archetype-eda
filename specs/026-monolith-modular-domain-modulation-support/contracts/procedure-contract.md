# Contrato: Procedimento Empacotado

## Propósito

Este contrato define como o agente de IA infere, valida, executa e verifica a geração com `moduleType`. Ele preserva os 29 arquivos do procedimento e os 18 códigos de parada dura. É a fonte para `ProcedureContractTest` e `HardStopContractTest`.

## 1. Entradas

| Entrada | Papel |
|---|---|
| Tipo explícito no use-case ou no contrato | vence a inferência |
| Contexto do destino | infere `domain-child` quando o destino está dentro de um `domain-root` |
| Default | `domain-root` |

## 2. Inferência e validação

- O valor explícito vence a inferência.
- O valor inferido é validado antes do Maven.
- Tipo reservado aborta com `MOD-10`.
- Valor desconhecido aborta com `MOD-11` e lista os permitidos.
- O procedimento não adivinha coordenadas nem caminhos do pai.

## 3. Comando

O comando do filho precisa:

- incluir `-DmoduleType=<valor>`;
- usar o `groupId`, `artifactId` e `version` do pai;
- executar a partir da raiz do pai (`projectRoot`);
- apontar o sandbox para o `outputDirectory`;
- manter `requiresProject=false` e a versão fixa do `maven-archetype-plugin`.

Se o diretório de execução não for a raiz do pai, aborta com `MOD-01`.

## 4. Verificação

| Tipo | Verificação |
|---|---|
| `domain-root` | `mvn clean compile` |
| `domain-child` | `mvn -q test-compile` no pai |
| Falha de verificação do filho | reportar sem rollback; a decisão é do mantenedor |

## 5. Preservação

| Item | Valor |
|---|---|
| Arquivos do procedimento | 29 |
| Markdown | 23 |
| JSON | 6 |
| Distribuição | 2 / 7 / 10 / 6 / 4 |
| Códigos de parada dura | 18 |

Nenhum arquivo é acrescentado ou removido.

## 6. Tokens obrigatórios

O procedimento precisa citar:

- `moduleType`;
- os seis valores;
- `archetype-sandbox-`;
- `edaModuleType`;
- `contracts/<domínio>/contract.json`;
- o `package` do contrato;
- `-DmoduleType`;
- `mvn -q test-compile`;
- `spring-boot-starter-test` e H2;
- `projectRoot`.

## 7. Arquivos atualizados

| Arquivo | Mudança |
|---|---|
| `02-procedimento-do-agente/03-...` | ramificação `domain-root`/`domain-child`, `moduleType` nos parâmetros nativos e no destino |
| `02-procedimento-do-agente/04-...` | `-DmoduleType` e coordenadas do pai |
| `02-procedimento-do-agente/05-...` | execução a partir da raiz do pai e `projectRoot` |
| `02-procedimento-do-agente/06-...` | verificação do filho com `mvn -q test-compile` |
| `02-procedimento-do-agente/07-...` | relatório do filho e passos manuais |
| `03-regras-de-formacao-do-contrato/07-...` | `moduleType` na precedência e na allowlist |
| `03-regras-de-formacao-do-contrato/08-...` | linha na tabela crítica |
| `03-regras-de-formacao-do-contrato/09-...` | caminho namespaced do contrato |

## 8. Testes

- `ProcedureContractTest`: tokens, caminhos e contagens.
- `HardStopContractTest`: 18 códigos e 29 arquivos.
- `ReadmeConsistencyTest`: o README aponta para o procedimento e as contagens batem.