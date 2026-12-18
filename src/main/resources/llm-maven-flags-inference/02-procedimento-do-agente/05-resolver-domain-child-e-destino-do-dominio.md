**Sequência**: `02-procedimento-do-agente/04-resolver-domain-root.md` → `02-procedimento-do-agente/05-resolver-domain-child-e-destino-do-dominio.md` → `02-procedimento-do-agente/06-verificar-sandbox.md`
**Entradas**: `tipo_de_modulo`; `destino_validado`
**Entrega**: `destino_do_dominio`
**Paradas**: `STOP-IN-04`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Resolver o projeto pai e o destino do domínio no módulo filho

## 1. Condição de uso

Este prompt só decide caminhos quando `tipo_de_modulo` é `domain-child`.

No `domain-root`, siga para `02-procedimento-do-agente/06-verificar-sandbox.md`.

## 2. Projeto pai

1. `output_directory` = `destino_validado`.
2. Suba a partir de `output_directory` até encontrar um `pom.xml`.
3. Leia o `pom.xml` e confirme o marcador `<edaModuleType>domain-root</edaModuleType>`.
4. Sem `pom.xml` acima, ou sem o marcador, pare com `STOP-IN-04` e reporte o caminho percorrido.

Nunca presuma o pai: não use o diretório corrente, a raiz do repositório nem o caminho do archetype.

## 3. Destino do domínio no pai

- Leia `groupId` do `pom.xml` do pai.
- `target_domain_dir` = `<projeto_pai>/src/main/java/<groupId em pastas>/<domínio>`.
- O `<domínio>` é a pasta de domínio informada no spec (nome da entidade em kebab-case).

## 4. Invariantes

- `target_domain_dir` e `output_directory` nunca são o mesmo caminho.
- Nenhum caminho resolvido pode ficar dentro da árvore do archetype; nesse caso, pare com `STOP-IN-04`.
- O prompt não repete a linha de comando, o modelo aninhado, a materialização do contrato nem a ordem global do mapa.

## 5. Consumidores

- `02-procedimento-do-agente/06-verificar-sandbox.md` registra o sandbox e a verificação do filho.
- `02-procedimento-do-agente/10-montar-comando-maven-com-flags-validadas.md` consome `output_directory`.
