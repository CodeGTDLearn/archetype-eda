**Sequência**: `03-regras-de-formacao-do-contrato/03-resolver-pacote-da-entidade.md` → `02-procedimento-do-agente/03-resolver-tipo-de-modulo.md` → `02-procedimento-do-agente/04-resolver-domain-root.md`
**Entradas**: `spec_validada`
**Entrega**: `tipo_de_modulo`
**Paradas**: `STOP-RULE-01`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Resolver o tipo de módulo declarado no spec

## 1. Dono único

Este prompt é o dono único do tipo de módulo.

Nenhum outro prompt decide o `moduleType`: quem precisa consome `tipo_de_modulo`.

## 2. Ler o tipo de módulo

O spec declara o tipo em `RAIZ` ou `SECUNDARIO`. Converta:

| Spec | `moduleType` | `tipo` |
|---|---|---|
| `RAIZ` | `domain-root` | `domain-root` |
| `SECUNDARIO` | `domain-child` | `domain-child` |

- Tipo ausente ou fora da tabela: pare com `STOP-RULE-01` e mostre os dois valores aceitos.
- Os valores reservados do catálogo (`maven-root`, `maven-child`, `microservice-root`, `microservice-child`) e qualquer valor fora dos seis permitidos são recusados com `STOP-RULE-01` antes de qualquer comando Maven.
- Nunca derive o tipo do contrato, do package ou do destino.

## 3. Consumidores

- `02-procedimento-do-agente/04-resolver-domain-root.md` atende o `domain-root`.
- `02-procedimento-do-agente/05-resolver-domain-child-e-destino-do-dominio.md` atende o `domain-child`.
- `02-procedimento-do-agente/06-verificar-sandbox.md` entrega o sandbox e a verificação do tipo.
- `02-procedimento-do-agente/10-montar-comando-maven-com-flags-validadas.md` emite `-DmoduleType`.
