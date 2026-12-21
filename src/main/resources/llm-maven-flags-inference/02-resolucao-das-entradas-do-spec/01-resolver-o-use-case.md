**Sequência**: `01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md` → `02-resolucao-das-entradas-do-spec/01-resolver-o-use-case.md` → `02-resolucao-das-entradas-do-spec/02-validar-o-contrato-de-entrada.md`
**Entradas**: `spec_validada`
**Entrega**: `use_case_validado`
**Paradas**: `STOP-IN-01`
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Resolver o texto do use case

## 1. Dono único

Este prompt é o dono único do use-case como entrada.

Nenhum outro prompt decide o que é o use-case nem como lê-lo: quem precisa consome `use_case_validado`.

## 2. Marcadores

- use-case: `USE-CASE` ou `USE CASE`.
- Sem marcador reconhecível, a parte é tratada como ausente: pare com `STOP-IN-01` (Gate A de `01/01`).

## 3. Regra

- O spec contém exatamente um use-case, antes do contrato.
- O use-case é texto de negócio: descreve o que o módulo faz para quem o usa.
- O use-case nunca fixa flags, defaults, regex, nomes de propriedades ou caminhos.
- O contrato vence o use-case para o nome da entidade; o use-case serve para desempatar e para justificar a classificação.
- O use-case entregue ao módulo é o texto do spec, sem reescrita e sem resumo técnico.
- O use-case não é fonte de atributos: os atributos vêm do contrato.

## 4. Consumidores

- `04-classificacao-e-identidade-do-contrato/02-resolver-nome-da-entidade.md` usa o texto para desempatar o nome da entidade (opção 2 de `STOP-DER-01`).
- `11-execucao-e-relatorio-final/04-classificar-entregaveis.md` justifica a classificação central ou secundário com base no use-case.
- `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` cita o use-case no resumo final.
