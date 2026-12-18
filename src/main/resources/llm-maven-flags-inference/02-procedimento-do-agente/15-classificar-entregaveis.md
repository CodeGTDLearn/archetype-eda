**Sequência**: `02-procedimento-do-agente/14-tratar-falha-do-modulo.md` → `02-procedimento-do-agente/15-classificar-entregaveis.md` → `02-procedimento-do-agente/16-emitir-relatorio-final.md`
**Entradas**: `modulo_verificado`; `use_case_validado`; `diagnostico_de_falha`
**Entrega**: `classificacao_do_modulo`
**Paradas**: Nenhuma
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Classificar os entregáveis gerados

## 1. Classificação do módulo

Informe se o módulo é **central** ou **secundário**.

A classificação é inferida; o JAR não define esses termos.

### Central

- Concentra a entidade principal do domínio.
- Outros módulos dependem dele.
- Expõe ou publica eventos que outros consomem.

### Secundário

- Apoia o domínio.
- Depende de outros módulos.
- Não é referência para eles.

Justifique em 2 ou 3 linhas, com base no use-case.

## 2. Consumidores

- `02-procedimento-do-agente/16-emitir-relatorio-final.md` publica a classificação no resumo final.
