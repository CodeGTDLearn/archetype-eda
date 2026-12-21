# Contrato: Verificador Determinístico, Tabela Única e Códigos de Saída

**Feature**: `037-auditoria-das-03-fases-de-processamento`

## 1. Artefato e invocação

- Fonte: `src/main/resources/META-INF/archetype_prompt_audit/PromptAuditVerifier.java`.
- Empacotamento: `target/classes/META-INF/archetype_prompt_audit/PromptAuditVerifier.java` e dentro do JAR no mesmo caminho, fora de `llm-maven-flags-inference/`.
- Execução: Java em modo source-file, sem biblioteca externa:
  ```text
  java <caminho>/PromptAuditVerifier.java --manifest <manifesto> --record <registro>
  ```
- O agente extrai o verificador e o manifesto do JAR com `jar xf` antes de executar; o manifesto fica no caminho informado na instrução injetada.
- O verificador não escreve no projeto nem no registro; apenas lê os dois arquivos e imprime a saída.
- Padrão de `--record`, quando omitido: `~/.eda-archetype/prompt-audit/last-run.txt`.

## 2. Códigos de saída

| Código | Significado | Quando ocorre |
|---:|---|---|
| 0 | `bate` | 43 selos obrigatórios válidos, na ordem, nenhum acionado sem selo, manifesto íntegro |
| 1 | `nao_bate` | Falta selo obrigatório, selo fora de ordem, selo inválido, acionado sem selo, registro ausente/vazio/ilegível (0 selos recebidos), manifesto ou registro inconsistente para o julgamento |
| 2 | Erro de uso ou entrada | Argumento ausente, manifesto inexistente/ilegível/malformado ou linha malformada no manifesto |

## 3. Regras de classificação

- Para cada uma das 54 entradas do manifesto, procura a linha `prompt` correspondente por `order`/`path`.
- Item `sempre`:
  - linha `lido` com `seal` igual ao do manifesto e na ordem crescente de `order` → `lido`;
  - linha `sem_selo`, selo diferente, selo fora de ordem ou ausência de linha → `faltando`, `invalido` ou `fora_de_ordem`; conta falta.
- Item `condicional` ou `sob-demanda`:
  - `lido` com selo igual → `lido` (acionado e lido);
  - `nao_aplicavel` → `nao_aplicavel`; não conta falta;
  - `sem_selo`, selo diferente ou ausência de linha com condição indicando acionamento → falta; o critério prático é a linha `prompt` ter `status=sem_selo` ou `status=lido` com selo inválido;
  - ausência de linha para item não obrigatório é tratada como `nao_aplicavel` (o agente deve gravar a linha explicitamente).
- `recebidos` = quantidade de itens `sempre` classificados como `lido`; `esperados` = 43.
- `resultado = bate` somente se `recebidos == 43` e nenhum item acionado sem selo e nenhum selo fora de ordem ou inválido.
- Linhas `processing` e `post` presentes entram na tabela; sua ausência não altera o critério de `bate` do pré-processamento, mas é reportada como pendência na etapa correspondente.
- Linhas `decision` são lidas e exibidas na tabela.
- Manifesto com contagem diferente de 54 entradas, caminho/ordem divergente ou entrada faltando/sobrando é inconsistência de julgamento: resultado `NAO BATE`, código 1 e apontamento da divergência; manifesto malformado ou ilegível continua código 2.
- Registro ausente, vazio ou ilegível não é erro de uso: o verificador trata como 0 linhas, `recebidos=0`, `esperados=43`, marca os itens como `faltando`, imprime `RESULTADO: NAO BATE (recebidos/esperados=0/43)` e sai com código 1.
- O verificador é determinístico: a mesma entrada produz a mesma saída e o mesmo código de saída.

## 4. Tabela única

O verificador imprime uma única tabela Markdown/texto com as colunas abaixo (nomes exatos):

```text
| Etapa | Caminho | Selo | Status | Recebidos/Esperados | Resultado |
```

- Linhas do pré-processamento: uma para cada uma das 54 entradas do manifesto, na ordem do manifesto; `Etapa=pre-processamento`, `Caminho=path`, `Selo=seal` (ou `-`), `Status` conforme a classificação, `Recebidos/Esperados` com o acumulado de obrigatórios (ex.: `43/43`) e `Resultado=BATE` ou `NAO BATE`.
- Linha de processamento: `Etapa=processamento`, `Caminho=comando com -Dflag=***`, `Selo=-`, `Status=exit <número>`, `Recebidos/Esperados=-`, `Resultado=ok` ou `falhou`.
- Linha de pós-processamento: `Etapa=pos-processamento`, `Caminho=texto do log`, `Selo=-`, `Status=log`, `Recebidos/Esperados=-`, `Resultado=ok` ou `falhou`.
- Linhas de decisão: exibidas abaixo da tabela ou como linha adicional com `Etapa=decisao`, contendo `choice` e `missing`.
- A saída termina com uma linha de resumo: `RESULTADO: BATE` ou `RESULTADO: NAO BATE (recebidos/esperados=<n>/43)`.
- Valores do comando nunca aparecem: cada `-Dnome=valor` é exibido como `-Dnome=***`.

## 5. Falta de selo obrigatório e pergunta ao usuário

- Quando faltar qualquer item `sempre`, o verificador imprime, antes do resumo, a linha:
  ```text
  DECISAO_NECESSARIA: falta selo obrigatorio <path-ou-order>
  ```
- O agente, ao ver essa linha, mostra a falha ao usuário e pergunta se ele quer **parar** ou **continuar** o ciclo; a decisão vira linha `decision` no registro.
- O verificador apenas lê a linha `decision`: exibe-a na tabela e mantém `NAO BATE` quando `choice=continuar`.
- O verificador nunca transforma falta obrigatória em `bate`; a decisão do usuário não altera o resultado.
- Para item `condicional` ou `sob-demanda` acionado sem selo, o resultado é `NAO BATE` e o código de saída é 1; não é obrigatório acionar a pergunta ao usuário (a regra de pergunta é específica de selo obrigatório).

## 6. Regras de saída e segurança

- Saída em texto UTF-8, independente de harness, sistema operacional ou idioma do terminal.
- A mensagem de erro de uso (código 2) explica os dois parâmetros obrigatórios e não imprime segredo nem conteúdo de contrato.
- O verificador não executa comandos, não lê rede e não altera arquivos.
