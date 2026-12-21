**Sequência**: `02-resolucao-das-entradas-do-spec/03-resolver-o-destino-da-entrada.md` → `02-resolucao-das-entradas-do-spec/04-resolver-application-name.md` → `02-resolucao-das-entradas-do-spec/05-resolver-pacote-base.md`
**Entradas**: `spec_validada`
**Entrega**: `application_name`
**Paradas**: `STOP-IN-05`
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Resolver o application name da aplicação

## 1. Dono único

Este prompt é o dono único do `application_name`.

Nenhum outro prompt deriva esse valor: quem precisa consome a entrega.

## 2. Regra

- `APPLICATION NAME` é obrigatório e vem do spec.
- `APPLICATION NAME` nunca é derivado de `entity_name`.
- Application name válido: `^[a-z][a-z0-9]*(-[a-z0-9]+)*$`.
- Application name ausente ou inválido: pare com `STOP-IN-05`.
- O valor é entregue como `application_name`, sem transformação.

## 3. Exemplos

| Spec | `application_name` |
|---|---|
| `APPLICATION NAME: petshop-feliz` | `petshop-feliz` |
| `APPLICATION NAME: clinica-dr-antonio` | `clinica-dr-antonio` |
| `APPLICATION NAME: Pedido_Item` | inválido: pare com `STOP-IN-05` |

## 4. Consumidores

- `02-resolucao-das-entradas-do-spec/05-resolver-pacote-base.md` usa o valor na convenção do pacote.
- `06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md` usa o valor como `artifactId`.
