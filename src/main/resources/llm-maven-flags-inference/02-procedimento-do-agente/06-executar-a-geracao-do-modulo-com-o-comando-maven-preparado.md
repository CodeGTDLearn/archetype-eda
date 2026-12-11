**Sequência**: `03-regras-de-formacao-do-contrato/10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md` → `02-procedimento-do-agente/06-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md` → `02-procedimento-do-agente/07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md`
**Entradas**: `comando_maven`; `destino_validado`; `modulo_resolvido`
**Entrega**: `modulo_gerado`
**Paradas**: `STOP-EXEC-01`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Executar a geração do módulo com o comando Maven preparado

Use o `comando_maven` entregue por `02/04`. Não reproduza o template completo; apenas execute o comando.

## 1. Onde executar

Execute de qualquer diretório. O goal é invocado com a versão fixa `maven-archetype-plugin:3.4.1`. Ele declara `requiresProject=false` e `executePhase=generate-sources`, então uma pasta vazia funciona. O Maven usa o "Maven Stub Project (No POM)" (`standalone-pom`). O pin impede que outra versão resolvida no `~/.m2` mude esse comportamento. O destino de saída é outra coisa: ele diz onde o módulo nasce, não onde o Maven roda.

Se a falha vier do catálogo ou do pós-processador, pare com STOP-EXEC-01.

## 2. Projeto pai (`domain-child`)

- Execute o comando a partir da raiz do pai (`projectRoot`): o primeiro `pom.xml` acima do destino.
- Se o diretorio de execucao nao for a raiz do pai, interrompa antes do Maven com aviso (`MOD-01` no pos-processador).
- O filho e gerado no sandbox e o pos-processador valida o pai, copia e limpa o sandbox.
- O relatorio do filho lista os alvos, o contrato, o sandbox, o lock, o journal e os passos manuais.
