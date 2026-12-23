# Quickstart: Validação da Segunda Opção de Prompt

**Feature**: `039-opcao-de-questions-via-agente-nas` | **Date**: 2026-12-22

Guia de validação ponta a ponta da feature. Os critérios detalhados estão em `contracts/readme-prompt-contract.md`, `contracts/interactive-collection-contract.md`, `contracts/veiled-fragment-and-sum-contract.md` e `data-model.md`.

## Pré-requisitos

- Repositório na branch `039-opcao-de-questions-via-agente-nas` (worktree atual ou raiz do projeto).
- JDK 21 e Maven 3.9.x disponíveis; mesma configuração do CI (`.github/workflows/ci.yml`).
- `README.md` editado e suítes de contrato atualizadas/criadas conforme o plano.

## 1. Validar a estrutura do README

1. Abra o `README.md` no tópico “PROMPT PARA MANEJO DO AGENTE (OpenCode)”.
2. Confira:
   - o item 1 `TIPOS DE PROMPT` existe com os subtipos `1.1` (opções transcritas) e `1.2` (opções perguntadas pelo agente);
   - o preâmbulo `0. PROCEDIMENTO` continua 0;
   - os itens atuais aparecem como `2. TIPO DE MÓDULO`, `3. APPLICATION NAME`, `4. PACKAGE BASE`, `5. USE-CASE`, `6. CONTRATO JSON`, `7. OPÇÕES DO ARCHETYPE`, `8. PASTA DE DESTINO` e `9. INSTRUÇÕES DE EXECUÇÃO`;
   - o bloco do tipo 1 contém o item 7 com 19 linhas, 18 flags, marcações `[X]` e valores `(Default: ...)` preservados;
   - o bloco do tipo 2 é mais curto que o tipo 1 e não contém linhas de opção com `(Default: ...)`;
   - as referências de numeração do README apontam para a nova numeração (`7. OPÇÕES DO ARCHETYPE`, `8. PASTA DE DESTINO`).

Resultado esperado: a estrutura e o texto satisfazem `contracts/readme-prompt-contract.md`.

## 2. Validar as regras do tipo 2

No bloco do tipo 2, confira a presença das instruções:

- origem da lista na fonte canônica no JAR (`02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, §9; `OPÇÕES DO ARCHETYPE`, equivalente ao item 7 do Tipo 1);
- prioridade para a ferramenta padrão de questões do agente; pergunta em texto no chat apenas como fallback;
- restrição do usuário às opções apresentadas, salvo nos campos de texto livre (porta, URL, branch, descrição e dependências);
- validação do texto livre pelo padrão do campo; repetição da pergunta quando a resposta está fora do padrão;
- valor padrão quando não há resposta;
- conferência final de todas as opções; pendência perguntada ao usuário e, se continuar sem resposta, valor padrão antes de montar.

Resultado esperado: as regras satisfazem `contracts/interactive-collection-contract.md`.

## 3. Validar o fragmento velado e a soma

No bloco do tipo 2, confira as instruções:

- montar o segundo fragmento velado no mesmo formato do item 7 do tipo 1 (subitens 7.1–7.5, rótulos, `[X]`, valores padrão), preenchido com as respostas;
- inserir o fragmento na posição do item 7, entre o CONTRATO JSON (item 6) e a PASTA DE DESTINO (item 8);
- manter o fragmento velado (sem exibição automática);
- após a conferência final, fazer uma pergunta única oferecendo ao usuário a opção de ver o fragmento; exibir somente se a resposta for sim;
- fornecer a soma dos dois fragmentos ao pré-processamento, com conteúdo de opções equivalente ao tipo 1.

Resultado esperado: as regras satisfazem `contracts/veiled-fragment-and-sum-contract.md`.

## 4. Executar as suítes de contrato

```powershell
mvn -B clean test
```

Resultado esperado: todas as suítes passam, incluindo `PromptTypeContractTest.groovy`, `SpecFlagOptionsContractTest.groovy` e `ReadmeConsistencyTest.groovy`. A suíte nova precisa estar registrada em `src/test/groovy/run-archetype-post-generate-tests.groovy`.

## 5. Comprovar não disrupção e compatibilidade

```powershell
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B clean integration-test
```

Resultado esperado: build, suítes e fixtures de integração passam. Opcionalmente, para conferir o JAR instalado:

```powershell
mvn -B test "-Deda.verify.installed.jar=true"
```

Confirme ainda:
- 29 flags no catálogo (`src/main/resources/META-INF/maven/archetype_metadata_required_properties/` com 29 arquivos de propriedade);
- 54 arquivos no procedimento empacotado (`src/main/resources/llm-maven-flags-inference/`: 48 Markdown e 6 JSON), sem alteração;
- nenhuma alteração em `src/main/`, `pom.xml` e `archetype-resources/`.

## 6. Cenário manual do tipo 2 (verificação de contrato)

1. Escolha um conjunto de respostas para as 18 flags: algumas com desvio do padrão, algumas em branco e uma resposta inválida em campo de texto (por exemplo, porta não numérica).
2. Simule a coleta: a ferramenta de questões deve ser a via principal; a resposta inválida deve refazer a pergunta; o campo vazio deve aplicar o valor padrão.
3. Ao final, confira a conferência final e a pergunta única sobre ver o fragmento velado:
   - resposta “não” → fragmento não exibido;
   - resposta “sim” → fragmento exibido no formato do item 7 do tipo 1.
4. Confira a soma: o fragmento ocupa a posição do item 7, entre o item 6 (CONTRATO JSON) e o item 8 (PASTA DE DESTINO), e o bloco de opções é equivalente ao do tipo 1.

## 7. Cenário manual do tipo 1 (demonstração de ponta a ponta)

1. Copie o bloco do tipo 1 do `README.md`, com o subtipo `1.1` marcado e o item `7. OPÇÕES DO ARCHETYPE`.
2. Confirme que o bloco mantém as 19 linhas/18 flags, os rótulos, as marcações `[X]` e os valores `(Default: ...)` do catálogo.
3. Compare o bloco de opções do tipo 1 com a soma produzida no cenário do tipo 2 e confirme que o conteúdo de opções é textualmente equivalente.

Resultado esperado: o tipo 1 continua utilizável como prompt completo e produz o mesmo conteúdo de opções que o tipo 2.

## Resultado da validação

A feature está aceita quando:
- os contratos das seções 1–3 estão atendidos;
- `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"` e `mvn -B clean integration-test` passam;
- as contagens de 54 arquivos e 29 flags e a ausência de alteração em `src/main/` e `pom.xml` são confirmadas.
