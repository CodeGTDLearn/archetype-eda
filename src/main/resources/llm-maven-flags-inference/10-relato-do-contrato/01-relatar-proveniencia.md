**Sequência**: `09-montagem-do-comando-maven/02-verificar-checklist-do-comando-maven.md` → `10-relato-do-contrato/01-relatar-proveniencia.md` → `10-relato-do-contrato/02-relatar-fontes-descartadas.md`
**Entradas**: `flags_validadas`; `flags_selecionadas`; `contrato_materializado`
**Entrega**: `proveniencia`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Relatar a proveniência dos valores selecionados

## 1. Quando mostrar

A tabela completa de proveniência e a linha `**Resumo**` são exibidas somente quando o switch `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` estiver ligado no prompt inicial (leitura em `01/01` §6; padrão desligado).

Quando o switch estiver ligado, mostre a tabela antes de executar o `mvn archetype:generate`.

O resumo de proveniência no relatório final pertence a `11/05` §3, sob o switch `relatorio_resultado_da_geracao_resumo_geral_do_ciclo`.

A tabela não substitui a command line. Quando exibidas, as duas seguem obrigatórias.

## 2. Quais flags listar

Liste:

1. todas as flags que entram na command line;
2. todas as flags derivadas do contrato;
3. todas as flags rejeitadas pela regex;
4. todas as flags ligadas por fechamento transitivo.

Não é necessário listar todas as 35 flags do catálogo. Flags que ficaram no default e não afetam a geração podem ficar de fora da tabela principal.

A pasta de destino da geração não é flag. Ela não aparece nesta tabela e não recebe fonte de proveniência. É relatada em campo próprio, junto da command line executada.

Se uma flag rejeitada caiu no default, ela aparece com a nota da rejeição.

Não omita `contract_nested_type_definitions` quando o valor for `none`: registre a linha com fonte `DEFAULT` e nota `sem objetos aninhados`.

## 3. Colunas

| Coluna | Conteúdo |
|---|---|
| `flag` | nome da flag |
| `valor final` | valor que será usado |
| `fonte` | `CONTRACT`, `CONTRACT_DERIVED`, `SPEC_OPTION`, `SPEC_OPTION_DERIVED`, `INFERENCE` ou `DEFAULT` |
| `notas` | rejeição, derivação, aviso ou justificativa curta |

## 4. Fontes

| Fonte | Significado |
|---|---|
| `CONTRACT` | valor literal do contrato |
| `CONTRACT_DERIVED` | valor derivado do contrato pelo processo |
| `SPEC_OPTION` | valor marcado ou preenchido no tópico de opções do spec |
| `SPEC_OPTION_DERIVED` | valor ligado pelo fechamento transitivo de `A5` |
| `INFERENCE` | valor inferido a partir do use-case |
| `DEFAULT` | valor do catálogo |

Uma flag derivada que violou a regex e caiu no default aparece como `DEFAULT`, com a nota da rejeição.

## 5. Notas

As notas e os avisos condicionais (justificativa do `entity_name` inferido, valor rejeitado pela regex, aviso de `MyEntity` e mapeamento do `id`) aparecem somente dentro deste bloco de proveniência. Com o switch `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` desligado, a derivação e a validação continuam, mas essas notas não são exibidas.

Inclua nota quando:

- o valor foi derivado;
- a flag foi ligada por fechamento transitivo;
- o valor foi rejeitado pela regex;
- o valor foi inferido;
- o valor explícito venceu uma derivação;
- um tipo foi rejeitado;
- um atributo foi descartado;
- um POJO ou enum não pôde ser gerado;
- o atributo `id` do contrato foi mapeado no campo técnico `<entidade>Id` (ver `07/01` §1.3). Nesse caso, a nota diz `id` → `<entidade>Id` (campo técnico) e o atributo **não** é listado como atributo derivado comum.
- a lista de atributos derivada foi rejeitada e a parada STOP-DER-02 foi acionada.

Notas devem ser curtas e factuais.

## 6. Resumo

Termine com a linha exata:

```text
**Resumo**: <c> CONTRACT / <d> CONTRACT_DERIVED / <s> SPEC_OPTION / <sd> SPEC_OPTION_DERIVED / <i> INFERENCE / <x> DEFAULT / <n> descartada(s)
```

Exemplo:

```text
**Resumo**: 8 CONTRACT / 4 CONTRACT_DERIVED / 3 SPEC_OPTION / 2 SPEC_OPTION_DERIVED / 1 INFERENCE / 22 DEFAULT / 2 descartada(s)
```

## 7. O que não fazer

- Com o bloco de proveniência ligado, não esconder rejeições; com o switch desligado, a tabela não é exibida.
- Não listar campos de negócio como flags.
- Não listar a pasta de destino como flag, nem inventar fonte para ela.
- Não inventar uma fonte.
- Não mostrar segredos.
- Não usar a tabela para substituir a validação real.

## 8. Consumo pelo fluxo

Com o switch `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` ligado, monte a tabela e a linha `**Resumo**` antes de executar. O resumo de proveniência no relatório final é publicado por `11/05` §3, sob `relatorio_resultado_da_geracao_resumo_geral_do_ciclo`. A tabela não substitui a command line. Com o switch desligado, a derivação, a validação e a execução continuam obrigatórias.
