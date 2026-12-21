**Sequência**: `05-gerenciamento-de-modulos/01-resolver-tipo-de-modulo.md` → `05-gerenciamento-de-modulos/02-resolver-domain-root.md` → `05-gerenciamento-de-modulos/03-resolver-domain-child-e-destino-do-dominio.md`
**Entradas**: `tipo_de_modulo`; `destino_validado`
**Entrega**: `caminhos_do_modulo`
**Paradas**: `STOP-IN-04`
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Resolver os caminhos do módulo raiz

## 1. Condição de uso

Este prompt só decide caminhos quando `tipo_de_modulo` é `domain-root`.

No `domain-child`, siga para `05-gerenciamento-de-modulos/03-resolver-domain-child-e-destino-do-dominio.md`.

## 2. Regra do `domain-root`

- `output_directory` = `destino_validado`.
- `projeto_pai` = vazio; `sandbox` = vazio.
- `target_domain_dir` = `output_directory`.
- `verificacao` = `mvn -f "<output_directory>/pom.xml" test`.

## 3. Invariantes

- `target_domain_dir` e `output_directory` nunca são o mesmo caminho.
- Nenhum caminho resolvido pode ficar dentro da árvore do archetype; nesse caso, pare com `STOP-IN-04`.
- O prompt não repete a linha de comando, o modelo aninhado, a materialização do contrato nem a ordem global do mapa.

## 4. Consumidores

- `05-gerenciamento-de-modulos/04-verificar-sandbox.md` registra o sandbox e a verificação.
- `09-montagem-do-comando-maven/01-montar-template-do-comando-maven.md` consome `output_directory`.
