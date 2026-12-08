# Data Model: Remoção do Mecanismo de Autenticação JWT do Archetype

**Feature**: `024-remover-mecanismo-autenticacao-jwt`
**Spec**: [spec.md](./spec.md)
**Plan**: [plan.md](./plan.md)

## Visão geral

A feature não cria um modelo de dados de aplicação. Ela altera o modelo do **artefato** (catálogo, filesets, fragmentos, fixtures, suítes e procedimento). As entidades abaixo descrevem o estado final e as invariantes verificáveis.

## Entidades

### Catálogo de flags

| Campo | Estado final | Regra |
|---|---|---|
| `flags` | 34 | Nenhuma flag ativa JWT. |
| `defaultValue` | 34 valores | Todo item tem default. |
| `validationRegex` | 34 regexes | Todo item tem validação. |
| `filesets` | 17 | Sequência contígua `01..17`. |
| `entidades XML` | 17 | Cada entidade aponta para um fragmento existente. |

**Mapeamento da remoção**:

| Item removido | Estado final |
|---|---|
| `property-03-enable_jwt_authentication.xml` | ausente |
| `fileset-15-enable_jwt_authentication.xml` | ausente |
| `fileset-16..18` | renumerados para `15..17` |

### Pós-processador

| Campo | Estado final | Regra |
|---|---|---|
| `fragmentos` | 61 | `body` 14, `variables` 24, `generators` 4, `snippets` 19. |
| `body-09` | ausente | Fora de `SECTIONS` e de `BODY_FILES`. |
| `variables-03` | ausente | Nenhum binding de JWT. |
| `snippet-01` | ausente | Nenhuma poda de JWT. |
| `marcadores` | 61 | Todo fragmento tem marcador. |

### Módulo gerado

| Elemento | Estado final | Regra |
|---|---|---|
| Pacote `config/authentication/` | ausente | Sete classes removidas. |
| Par de chaves `security/appJwt.*` | ausente | Dois arquivos removidos. |
| Configuração JWT | ausente | Sem chaves `jwt.*`. |
| Dependências de segurança | ausentes | Sem starter de segurança, teste de segurança ou resource server. |
| `AdminCredentials` | presente | Mantido para a fixture `custom-attributes`. |
| `admin_credentials.properties/.yml` | presentes | Mantidos; sem segredo real. |

### Procedimento empacotado

| Campo | Estado final | Regra |
|---|---|---|
| Arquivos | 29 | 23 Markdown e 6 JSON. |
| Exemplo de contrato | sem JWT | Usa uma flag existente. |
| Histórico/roadmap | intactos | Fora do escopo. |

### Malha de testes

| Campo | Estado final | Regra |
|---|---|---|
| Suítes | 45 | A suíte de autenticação não existe. |
| Fixtures | 26 | `full` sem JWT. |
| Comandos de aceite | 4 | test, install, integration-test, opt-in. |

## Invariantes

1. O catálogo tem exatamente 34 flags e 17 filesets.
2. A sequência de filesets é contígua e cada entidade XML aponta para um fragmento existente.
3. O pós-processador tem exatamente 61 fragmentos e nenhum marcador de JWT.
4. O módulo gerado não contém classes, chaves, configuração ou dependências de JWT.
5. `AdminCredentials` e `admin_credentials.*` continuam disponíveis.
6. O procedimento mantém 29 arquivos e não cita a flag removida no exemplo atual.
7. A malha tem 45 suítes e 26 fixtures; `full` não tem JWT.
8. Nenhum include de fileset fica morto, nenhuma entidade de catálogo fica órfã e nenhum marcador de teste fica órfão.
9. Os quatro comandos de aceite passam.
10. A flag removida, quando informada, não reativa o JWT e não bloqueia a geração.

## Regras de validação

| Regra | Verificação |
|---|---|
| Contagem de flags | 34 arquivos de property e 34 blocos no catálogo. |
| Contagem de filesets | 17 arquivos, 17 entidades e 17 referências. |
| Contiguidade | `01..17`, sem lacuna. |
| Contagem de fragmentos | 61 marcadores no script composto. |
| Ausência de JWT | Busca no escopo atual sem resultado operacional. |
| Exemplo administrativo | Classe e arquivos administrativos presentes. |
| Build | Quatro comandos verdes. |

## Transições de estado

Não há transição de dados de aplicação. A única transição é a do artefato: **estado atual com JWT** → **estado final sem JWT**, com os contadores e as invariantes acima.
