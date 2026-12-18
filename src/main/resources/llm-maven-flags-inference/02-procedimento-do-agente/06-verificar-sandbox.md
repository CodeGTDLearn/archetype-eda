**Sequência**: `02-procedimento-do-agente/05-resolver-domain-child-e-destino-do-dominio.md` → `02-procedimento-do-agente/06-verificar-sandbox.md` → `02-procedimento-do-agente/07-emitir-coordenadas-do-pacote-base.md`
**Entradas**: `tipo_de_modulo`; `caminhos_do_modulo`; `destino_do_dominio`
**Entrega**: `sandbox_e_verificacao`
**Paradas**: `STOP-IN-04`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Registrar o sandbox e o comando de verificação do módulo

## 1. Sandbox do `domain-child`

- `sandbox` = pasta temporária `archetype-sandbox-*` criada pelo pós-processador em `java.io.tmpdir`.
- O agente registra o caminho; quem cria e remove é o pós-processador.
- O sandbox nunca é o destino final e nunca fica dentro do pai.
- No `domain-root`, `sandbox` é vazio.

## 2. Verificação por tipo

- `domain-root`: `verificacao` = `mvn -f "<output_directory>/pom.xml" test`.
- `domain-child`: `verificacao` = `mvn -f "<projeto_pai>/pom.xml" test`.
- O filho nasce em sandbox e copia para o pai apenas o domínio, as duas árvores de teste e o contrato namespaced.
- O comando do filho roda a partir da raiz do pai e a verificação usa `mvn -q test-compile`.

## 3. Invariante

- Sandbox ou verificação resolvida dentro da árvore do archetype: pare com `STOP-IN-04`.

## 4. Consumidores

- `02-procedimento-do-agente/10-montar-comando-maven-com-flags-validadas.md` consome o sandbox e a verificação.
- `02-procedimento-do-agente/12-verificar-diretorio-pacote-contrato-e-build.md` consome a verificação.
- `02-procedimento-do-agente/13-classificar-entregaveis-e-emitir-relatorio.md` relata o sandbox.
