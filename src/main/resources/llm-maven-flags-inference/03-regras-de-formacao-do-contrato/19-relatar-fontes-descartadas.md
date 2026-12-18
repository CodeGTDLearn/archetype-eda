**Sequência**: `03-regras-de-formacao-do-contrato/18-relatar-proveniencia.md` → `03-regras-de-formacao-do-contrato/19-relatar-fontes-descartadas.md` → `02-procedimento-do-agente/12-executar-geracao-do-modulo-com-maven.md`
**Entradas**: `flags_selecionadas`; `chaves_classificadas`
**Entrega**: `fontes_descartadas`
**Paradas**: Nenhuma
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Relatar as fontes descartadas

## 1. Descartadas

Liste separadamente as propostas descartadas:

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

- Não esconder descartes.
- Não inventar proposta para preencher a tabela.
- Não misturar proposta descartada com valor rejeitado pela regex: rejeitado cai no default e é relatado em `03/18`; descartado não entra na geração.
- Não mostrar segredos.

## 3. Consumo pelo fluxo

A tabela de descartadas acompanha a tabela de proveniência de `03/18`, antes da execução, e volta resumida no relatório final.
