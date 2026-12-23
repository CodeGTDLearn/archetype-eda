**Sequência**: `05-gerenciamento-de-modulos/03-resolver-domain-child-e-destino-do-dominio.md` → `05-gerenciamento-de-modulos/04-verificar-sandbox.md` → `06-coordenadas-e-destino-da-geracao/01-emitir-coordenadas-do-pacote-base.md`
**Entradas**: `tipo_de_modulo`; `caminhos_do_modulo`; `destino_do_dominio`
**Entrega**: `sandbox_e_verificacao`
**Paradas**: `STOP-IN-04`
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Registrar o sandbox e o comando de verificação do módulo

## 1. Sandbox do `domain-child`

- `sandbox` = pasta temporária `archetype-sandbox-*` criada pelo pós-processador em `java.io.tmpdir`.
- O agente registra o caminho; quem cria e remove é o pós-processador.
- O sandbox nunca é o destino final e nunca fica dentro do pai.
- O caminho do sandbox é relatado somente dentro do bloco de domínio-filho (`relatorio_resultado_da_geracao_detalhes_do_dominio_filho`) do relatório final; no `domain-root`, fica vazio.

## 2. Verificação por tipo

- `domain-root`: `verificacao` = `mvn -f "<output_directory>/pom.xml" test`.
- `domain-child`: `verificacao` = `mvn -f "<projeto_pai>/pom.xml" test`.
- O filho nasce em sandbox e copia para o pai apenas o domínio, as duas árvores de teste e o contrato namespaced.
- O comando do filho roda a partir da raiz do pai e a verificação usa `mvn -q test-compile`.

## 3. Invariante

- Sandbox ou verificação resolvida dentro da árvore do archetype: pare com `STOP-IN-04`.

## 4. Consumidores

- `09-montagem-do-comando-maven/01-montar-template-do-comando-maven.md` consome o sandbox e a verificação.
- `11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md` consome a verificação.
- `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` relata o sandbox dentro do bloco `relatorio_resultado_da_geracao_detalhes_do_dominio_filho`.
