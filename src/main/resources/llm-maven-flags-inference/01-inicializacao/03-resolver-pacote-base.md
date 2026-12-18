**Sequência**: `01-inicializacao/02-resolver-application-name.md` → `01-inicializacao/03-resolver-pacote-base.md` → `02-procedimento-do-agente/01-definir-papel-e-restricoes-do-agente.md`
**Entradas**: `application_name`
**Entrega**: `pacote_base`
**Paradas**: `STOP-IN-05`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Resolver o pacote base da aplicação

## 1. Dono único

Este prompt é o dono único do `pacote_base`.

Nenhum outro prompt deriva esse valor: quem precisa consome a entrega.

## 2. Regra

- `PACKAGE BASE` explícito vence a convenção.
- Sem `PACKAGE BASE`, derive `ORG_DOMAIN + "." + application name sem hífens`.
- `ORG_DOMAIN` é a configuração fixa do produto: `br.com`.
- Package base válido: `^[a-z][a-z0-9]*(\.[a-z][a-z0-9]*)+$`.
- `PACKAGE BASE` explícito inválido: pare com `STOP-IN-05`.
- `PACKAGE BASE` explícito inválido nunca cai na convenção.
- O valor é entregue como `pacote_base`, já resolvido.

## 3. Exemplos

| Application name | `PACKAGE BASE` no spec | `pacote_base` |
|---|---|---|
| `petshop-feliz` | ausente | `br.com.petshopfeliz` |
| `clinica-dr-antonio` | `br.com.drantonio` | `br.com.drantonio` |

## 4. Consumidores

- `02-procedimento-do-agente/07-emitir-coordenadas-do-pacote-base.md` usa o valor como `groupId` e `package`.
- `03-regras-de-formacao-do-contrato/03-resolver-pacote-da-entidade.md` consome o valor e não deriva de novo.
