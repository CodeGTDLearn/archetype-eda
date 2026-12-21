**Sequência**: `02-resolucao-das-entradas-do-spec/01-resolver-o-use-case.md` → `02-resolucao-das-entradas-do-spec/02-validar-o-contrato-de-entrada.md` → `02-resolucao-das-entradas-do-spec/03-resolver-o-destino-da-entrada.md`
**Entradas**: `use_case_validado`
**Entrega**: `contrato_validado`
**Paradas**: `STOP-IN-02`, `STOP-IN-03`
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Validar o contrato JSON de entrada

## 1. Dono único

Este prompt é o dono único do contrato como entrada.

Nenhum outro prompt decide o que é um contrato de entrada válido: quem precisa consome `contrato_validado`.

## 2. Marcadores

- contrato: `CONTRATO` ou `CONTRATO JSON`.
- Sem marcador reconhecível, a parte é tratada como ausente.

## 3. Regra

- O contrato é um objeto JSON não vazio.
- O contrato vem sempre depois do use-case.
- Contrato ausente, em branco, `{}` ou que não seja objeto: pare com `STOP-IN-02` (Gate B de `01/01`).
- Contrato antes do use-case: pare com `STOP-IN-03` (Gate C de `01/01`).
- Nunca infira o nome pelo use-case.
- Nunca use default (`MyEntity`).
- Nunca emita `entity_contract_file_path=none`.
- Não classifique chaves, não derive atributos e não decida flags aqui: a classificação está em `04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md`.

## 4. Consumidores

- `04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md` classifica as chaves do contrato validado.
- `04-classificacao-e-identidade-do-contrato/02-resolver-nome-da-entidade.md` lê o `entity_name` do contrato.
- `08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md` e `08-decisao-e-materializacao-do-contrato/04-emitir-caminho-do-contrato.md` param com `STOP-IN-02` quando o contrato sumiu.
