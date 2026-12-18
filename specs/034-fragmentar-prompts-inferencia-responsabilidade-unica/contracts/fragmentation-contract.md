# Contrato: regra de fragmentação

**Feature**: `034-fragmentar-prompts-inferencia-responsabilidade-unica`

Este contrato decide o que pode e o que não pode ser dividido. Ele evita fragmentação trivial e perda de conteúdo normativo.

## Quando dividir

- **RF-01**: o título atual tem dois ou mais verbos de decisão com objetos distintos (`resolver nome e pacote`).
- **RF-02**: o prompt decide valores de núcleos diferentes (`application name` e tipo de módulo no mesmo arquivo).
- **RF-03**: o prompt valida e também decide (`validar entrada` e `resolver destino`).

## Quando não dividir

- **RF-04**: a variedade é interna ao mesmo assunto (três formas de contrato, dezoito códigos de parada).
- **RF-05**: o prompt só cita outro assunto de passagem (FR-015).
- **RF-06**: o arquivo é template de contrato em JSON (FR-017).
- **RF-07**: o arquivo é referência normativa de uma regra só (vocabulário, catálogo, integridade, políticas).

## Regras de execução

- **RF-08**: só remover o prompt antigo depois que todos os seus assuntos têm dono e o mapa cita os novos.
- **RF-09**: preservar o texto normativo entre o antigo e os novos; nada de reescrever regra de negócio (FR-005).
- **RF-10**: renumerar `01..N` dentro da subpasta pela ordem real de uso (FR-020).
- **RF-11**: manter o título no formato `<numeral>-<assunto-em-minusculas-com-hifen>.md`.
- **RF-12**: atualizar `Sequência`, referências cruzadas e mensagens de parada na mesma fase da divisão.
- **RF-13**: atualizar as suítes de contrato na mesma fase da mudança que elas verificam (FR-013).

## Critério de pronto por prompt

1. O título anuncia um assunto.
2. O corpo decide ou produz apenas esse assunto.
3. `Entradas`, `Entrega`, `Paradas` e `Referências` estão preenchidos.
4. O mapa cita o caminho novo.
5. Nenhum caminho antigo permanece citado.
