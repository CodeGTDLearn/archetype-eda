# Removal Contract: JWT Mechanism

**Feature**: `024-remover-mecanismo-autenticacao-jwt`
**Spec**: [../spec.md](../spec.md)
**Plan**: [../plan.md](../plan.md)

## Objetivo

Definir o contrato observável da remoção do JWT: o que deve existir, o que deve desaparecer e como validar o resultado sem depender de detalhes internos.

## 1. Contrato do catálogo

| Item | Contrato |
|---|---|
| Flags | 34 |
| Filesets | 17 |
| Flag JWT | ausente |
| Fileset de JWT | ausente |
| Sequência de filesets | contígua `01..17` |
| Entidades XML | 17, todas apontando para fragmentos existentes |
| Default e validação | presentes em todas as 34 flags |

**Violação**: contagem diferente, lacuna na sequência, entidade órfã ou flag JWT presente.

## 2. Contrato do módulo gerado

| Item | Contrato |
|---|---|
| Pacote de autenticação | ausente |
| Par de chaves JWT | ausente |
| Configuração JWT | ausente |
| Dependências de segurança | ausentes |
| `AdminCredentials` | presente |
| `admin_credentials.properties/.yml` | presentes |
| Demais flags e comportamentos | inalterados |

**Violação**: qualquer artefato de JWT no módulo, ausência do exemplo administrativo ou mudança em comportamento não-JWT.

## 3. Contrato do pós-processador

| Item | Contrato |
|---|---|
| Fragmentos | 61 |
| `body-09` | ausente |
| `variables-03` | ausente |
| `snippet-01` | ausente |
| Marcadores | 61, sem marcador de JWT |
| Script composto | válido e sem referência aos fragmentos removidos |

**Violação**: contagem diferente, marcador de JWT, referência no compositor ou no harness ou script inválido.

## 4. Contrato da malha de testes

| Item | Contrato |
|---|---|
| Suítes | 45 |
| Suíte de autenticação | ausente |
| Fixtures | 26 |
| `full` | sem JWT |
| Contadores | 34/17/61/108/45 |
| Comandos | `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test`, `mvn -B test "-Deda.verify.installed.jar=true"` |

**Violação**: contagem diferente, suíte de JWT presente, fixture `full` com JWT ou comando vermelho.

## 5. Contrato da documentação e do procedimento

| Item | Contrato |
|---|---|
| README | publica 34 flags, 17 filesets e 61 fragmentos |
| Procedimento | mantém 29 arquivos |
| Exemplo de contrato | usa apenas flags existentes |
| Referências operacionais a JWT | zero no escopo atual |
| Histórico, roadmap e specs antigas | intactos |

**Violação**: contagem errada, exemplo com flag removida, arquivo do procedimento removido ou referência operacional a JWT.

## 6. Contrato da flag removida

| Entrada | Contrato |
|---|---|
| Flag JWT informada | ignorada |
| Geração | continua |
| Módulo | nasce sem JWT |
| Erro novo | não é criado |

**Violação**: a flag reativa o JWT, bloqueia a geração ou cria um caminho de erro inexistente.

## 7. Não-objetivos

- Não remover `AdminCredentials` nem `admin_credentials.*`.
- Não alterar SQL de demonstração, secrets de Docker não-JWT, roadmap, seção histórica do README, specs antigas ou grafo gerado.
- Não renumerar `property-`, `variables-` ou `snippet-`.
- Não adicionar capacidade, dependência ou fase nova.
- Não emendar a constitution.

## 8. Critério de aceite

O contrato é aceito quando todos os itens acima passam e os quatro comandos de aceite estão verdes, sem include morto, entidade órfã ou marcador órfão.
