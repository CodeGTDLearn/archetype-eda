**Sequência**: `10-relato-do-contrato/01-relatar-proveniencia.md` → `10-relato-do-contrato/02-relatar-fontes-descartadas.md` → `11-execucao-e-relatorio-final/01-executar-geracao-do-modulo-com-maven.md`
**Entradas**: `flags_selecionadas`; `chaves_classificadas`
**Entrega**: `fontes_descartadas`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Relatar as fontes descartadas

## 1. Descartadas

A tabela de propostas descartadas é exibida somente quando o switch `relatorio_pre_geracao_propostas_de_flags_descartadas` estiver ligado no prompt inicial (leitura em `01/01` §6; padrão desligado).

Quando o switch estiver ligado, liste separadamente as propostas descartadas:

| flag | valor proposto |
|---|---|
| ... | ... |

Uma proposta é descartada quando:

- a flag não existe no catálogo;
- a flag não é elegível para inferência;
- o valor não veio do contrato nem da allowlist;
- a opção do spec perdeu para o valor do contrato na mesma flag.

Uma lista de atributos inválida não é uma proposta descartada: ela para com STOP-DER-02 e não entra nesta tabela.

## 2. O que não fazer

- Com o switch ligado, não esconder descartes; com o switch desligado, a tabela não é exibida e o registro interno continua.
- Não inventar proposta para preencher a tabela.
- Não misturar proposta descartada com valor rejeitado pela regex: rejeitado cai no default e é relatado em `10/01`; descartado não entra na geração.
- Não mostrar segredos.

## 3. Consumo pelo fluxo

A tabela de descartadas acompanha a tabela de proveniência de `10/01`, antes da execução, quando o switch `relatorio_pre_geracao_propostas_de_flags_descartadas` estiver ligado. O resumo de descartadas no relatório final pertence a `11/05` §3, sob `relatorio_resultado_da_geracao_resumo_geral_do_ciclo`.
