**Sequência**: `11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md` → `11-execucao-e-relatorio-final/04-classificar-entregaveis.md` → `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md`
**Entradas**: `modulo_verificado`; `use_case_validado`; `diagnostico_de_falha`
**Entrega**: `classificacao_do_modulo`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Classificar os entregáveis gerados

## 1. Classificação do módulo

A classificação é sempre calculada, independentemente dos switches de relatório. A publicação acontece somente em `relatorio_resultado_da_geracao_resumo_geral_do_ciclo` (`11/05` §3).

Classifique o módulo como **central** ou **secundário**.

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

- `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` publica a classificação no resumo final, sob o switch `relatorio_resultado_da_geracao_resumo_geral_do_ciclo`.
