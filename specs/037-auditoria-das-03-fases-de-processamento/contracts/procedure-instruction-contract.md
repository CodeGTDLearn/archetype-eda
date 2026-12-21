# Contrato: Instrução do Switch no Procedimento Empacotado

**Feature**: `037-auditoria-das-03-fases-de-processamento`

Este contrato fixa o bloco de instrução que o build injeta no prompt de entrada empacotado sem alterar os arquivos-fonte dos prompts.

## 1. Origem e destino

| Item | Caminho | Regra |
|---|---|---|
| Modelo da instrução | `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` | Novo arquivo; contém o bloco fixo em português |
| Prompt de entrada | `src/main/resources/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md` | Fonte intocada |
| Destino empacotado | `target/classes/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md` | Fonte + duas quebras + bloco de instrução + duas quebras + linha de selo |
| Demais 42 documentos | `target/classes/llm-maven-flags-inference/` | Fonte + quebra + linha de selo; sem bloco de instrução |
| 5 referências normativas | `target/classes/llm-maven-flags-inference/13-referencias-normativas-do-procedimento/` | Fonte Markdown + linha de selo |
| 6 JSON de template | `target/classes/llm-maven-flags-inference/12-templates-de-contrato/` | Cópia byte a byte sem selo |

## 2. Conteúdo obrigatório do bloco

O texto do bloco deve orientar o agente, em linguagem simples, a:

1. Ler o switch `relatorio_etapas` no prompt inicial; se ausente, `false`, `off`, `nao` ou inválido, seguir o fluxo atual sem auditoria.
2. Quando ligado:
   - em cada prompt Markdown lido até o fim, exibir na resposta uma linha `SELO <seal>` com o selo da última linha do arquivo;
   - gravar imediatamente a linha `prompt` correspondente no registro `~/.eda-archetype/prompt-audit/last-run.txt`; a primeira linha `prompt` de um novo ciclo trunca o arquivo anterior;
   - avaliar a condição objetiva de cada item `condicional` e `sob-demanda` declarada no manifesto e gravar `status=lido` (acionado e lido) ou `status=nao_aplicavel` (não acionado); para JSON acionado, usar o selo do manifesto;
   - gravar `status=sem_selo` quando o arquivo obrigatório ou acionado não trouxer selo;
   - ao montar o comando Maven, acrescentar `-Dshow_archetype_post_generate_log=true` (flag existente, sem criar flag nova) e, após executar, gravar `processing` com o comando completo e o código de saída;
   - capturar o log do pós-processamento emitido pelo pós-processador e gravar a linha `post`;
   - extrair do JAR o verificador e o manifesto em `META-INF/archetype_prompt_audit/` e executar `java PromptAuditVerifier.java --manifest <manifesto> --record <registro>`;
   - mostrar a tabela única e o resultado; se o verificador imprimir `DECISAO_NECESSARIA: falta selo obrigatorio ...`, mostrar a falha e perguntar ao usuário se ele quer **parar** ou **continuar**; se continuar, gravar `decision|choice=continuar|missing=...` e manter “não bate”; se parar, gravar `decision|choice=parar|missing=...` e encerrar o ciclo;
   - mostrar o comando Maven na tabela sem os valores das flags (`-Dnome=***`); o registro local pode guardar o comando completo;
   - declarar o limite: a auditoria prova que cada prompt foi aberto até o fim e percorrido, não prova que o modelo de linguagem pensou em cada regra;
   - declarar que não há histórico de ciclos, apenas o registro do último ciclo;
   - não depender de log de ferramenta do harness; funciona em OpenCode, Spec Kit ou outro harness usando apenas instrução e script.
3. O bloco não pode mandar alterar prompts-fonte, mapa, JSON ou catálogo Maven.

## 3. Invariantes de validação

- O texto-fonte do prompt de entrada e os demais 53 arquivos-fonte não contêm `EDA-PROMPT-SEAL` nem o texto do bloco de auditoria.
- A cópia empacotada do prompt de entrada contém o bloco de instrução antes da última linha `<!-- EDA-PROMPT-SEAL: <seal> -->`.
- A pasta-fonte e a cópia empacotada mantêm 54 arquivos (48 Markdown e 6 JSON) e a distribuição 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5.
- O bloco cita o caminho do registro, o caminho `META-INF/archetype_prompt_audit/`, o comando `java PromptAuditVerifier.java`, a flag `show_archetype_post_generate_log`, o switch `relatorio_etapas` e a frase de limite da prova.
- O bloco não contém referência a log de ferramenta de harness (por exemplo, nomes de ferramentas internas de um harness específico) nem segredo.
- O prompt de entrada empacotado continua terminando na linha de selo; nenhum texto vem depois dela.
