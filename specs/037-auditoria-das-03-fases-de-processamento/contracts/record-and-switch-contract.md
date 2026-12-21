# Contrato: Switch, Registro do Último Ciclo e Privacidade

**Feature**: `037-auditoria-das-03-fases-de-processamento`

Este contrato fixa como o switch é declarado, onde o registro é gravado, qual é o seu formato e o que pode aparecer na tabela exibida.

## 1. Switch `relatorio_etapas`

- Declarado pelo operador (pessoa que fornece o prompt e a spec) no prompt inicial entregue ao agente de código (programa que lê o procedimento e executa a geração).
- Valores que ligam: `true`, `on`, `sim` (sem diferenciar maiúsculas de minúsculas).
- Valores que mantêm desligado: ausente, `false`, `off`, `nao`, vazio ou qualquer outro valor.
- Padrão: desligado. Desligado, o fluxo atual permanece igual e a auditoria não cria registro nem relatório obrigatório.
- Ligado, o agente segue a instrução injetada no prompt de entrada: exibe o selo de cada prompt lido, registra o ciclo, avalia as condições dos itens condicionais e sob-demanda, liga `show_archetype_post_generate_log` no comando Maven, executa o verificador e mostra a tabela única.
- A instrução do switch existe no prompt inicial (fornecida pelo operador) e no procedimento empacotado (bloco injetado pelo build); os arquivos-fonte dos prompts não são alterados. O prompt inicial é externo ao repositório; o modelo com o switch fica documentado no `README.md`.

## 2. Pasta fixa e arquivo de registro

- Pasta fixa de trabalho do agente: `~/.eda-archetype/prompt-audit/` (o diretório `~` é o diretório home do usuário, resolvido pelo sistema ou pelo verificador).
- Arquivo do último ciclo: `~/.eda-archetype/prompt-audit/last-run.txt`.
- Um único arquivo; o primeiro registro `prompt` de um novo ciclo trunca (substitui por inteiro) o conteúdo do ciclo anterior. Não há arquivo de histórico.
- O registro é UTF-8, uma linha por evento, sem BOM.
- A pasta é um artefato de trabalho do agente, fora do repositório do projeto; não deve ser copiada para o módulo gerado nem para o repositório do archetype.
- Concorrência entre dois ciclos simultâneos no mesmo registro fica fora do escopo; a última escrita vence.

## 3. Formato das linhas

- Linha de comentário: começa com `#` e é ignorada pelo verificador.
- Linha de dados: `tipo|campo=valor|campo=valor|...`.
- Valores são percent-encoded em UTF-8 (`URLEncoder`/`URLDecoder`); exemplo: espaço vira `+` ou `%20`, quebra de linha vira `%0A`, `|` vira `%7C`.
- A ordem dos campos não importa para o verificador, mas os campos obrigatórios de cada tipo precisam existir.

### 3.1 Linha `prompt`

```text
prompt|order=1|path=01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md|seal=a1b2c3d4|status=lido|condition=
prompt|order=44|path=12-templates-de-contrato/01-schema-contrato.json|seal=-|status=nao_aplicavel|condition=Contrato%20de%20entrada%20presente...
prompt|order=2|path=01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md|seal=-|status=sem_selo|condition=
```

- `status=lido`: o arquivo foi aberto até o fim; `seal` deve ser igual ao do manifesto.
- `status=nao_aplicavel`: somente para `condicional` ou `sob-demanda` cuja condição objetiva foi avaliada como falsa; `seal=-`.
- `status=sem_selo`: para arquivo obrigatório ou acionado cujo selo não foi obtido; `seal=-`; conta falta.
- Para `sempre`, o agente grava uma linha `lido` a cada prompt concluído, no momento da leitura, em ordem crescente de `order`; para `condicional` e `sob-demanda`, grava `lido` ou `nao_aplicavel`.

### 3.2 Linha `processing`

```text
processing|command=mvn%20archetype%3Agenerate%20-Dapi_port%3D8080...|exit=0
```

- `command`: comando Maven completo executado, com os valores das flags (incluindo flags derivadas do contrato).
- `exit`: código de saída inteiro do comando.
- Gravada somente com o switch ligado, depois da execução do Maven.

### 3.3 Linha `post`

```text
post|log=...texto%20do%20log%20do%20p%C3%B3s-processamento...
```

- `log`: texto do log emitido pelo pós-processamento existente quando `show_archetype_post_generate_log=true`; quebras de linha são codificadas.
- Gravada somente com o switch ligado, depois do processamento.

### 3.4 Linha `decision`

```text
decision|choice=continuar|missing=11-execucao-e-relatorio-final/05-emitir-relatorio-final.md|note=usuario%20optou%20por%20continuar
decision|choice=parar|missing=11-execucao-e-relatorio-final/05-emitir-relatorio-final.md
```

- `choice`: `parar` ou `continuar`.
- `missing`: caminho (ou ordem) do selo obrigatório faltante que causou a pergunta.
- Gravada pelo agente depois da resposta do usuário; o resultado continua “não bate” quando `choice=continuar`.

## 4. Privacidade e exibição do comando

- O registro local guarda o comando Maven completo (`processing|command=...`) para auditoria local.
- A tabela exibida na sessão pelo verificador mostra o comando sem os valores das flags: cada ocorrência de `-Dnome=valor` vira `-Dnome=***`. Exemplo: `-Dapi_port=8080` vira `-Dapi_port=***`.
- O restante do comando (executável, goal e nomes das flags) pode aparecer, junto com o código de saída.
- Nenhum segredo, credencial ou valor de flag derivado do contrato é impresso na tabela.
- A decisão do usuário (`decision`) e o resultado “não bate” aparecem na tabela única (FR-014).

## 5. Invariantes

- Existe no máximo 1 arquivo de registro por ciclo e nenhum histórico.
- O registro nunca é gravado no repositório nem no módulo gerado.
- Com o switch desligado, nenhum registro é obrigatório e o fluxo atual não muda.
- O registro local pode conter o comando completo; a saída exibida nunca contém os valores das flags.
