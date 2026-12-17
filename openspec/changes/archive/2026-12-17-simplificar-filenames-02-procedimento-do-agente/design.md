# Design

## Context

- Ver `proposal.md` para motivação.
- Estado atual relevante:
  - `02-procedimento-do-agente/` tem 8 Markdown numerados `01` a `08`; os 8 nomes têm 64 a 84 caracteres.
  - O mapa (`01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md`) é a única fonte do inventário e da ordem global; ele cita os 8 caminhos de `02` 16 vezes.
  - Os prompts usam referência curta por pasta e número (`02/03 §6`, `01/00 §2.1`), que não depende do nome do arquivo.
  - `FileRenameContractTest` mantém `oldNames` com 13 nomes proibidos; `01-papel-e-restricoes-do-agente.md` está nessa lista.
  - O commit `0607072` renomeou só os 2 arquivos de `01-inicializacao/`; 21 linhas de teste, 7 linhas do `README.md` e 4 referências normativas continuam com os nomes antigos, então `mvn test` falha antes de qualquer mudança nossa.
  - `02/03 §1` declara-se dono único da resolução de modulação e `§2` diz "nunca derive o tipo do contrato, do package ou do destino"; `02/04 §6` diz que o tipo é "inferido pelo contexto do destino". Ambos não podem estar certos.

## Goals / Non-Goals

**Goals:**

- Fechar o conjunto de 8 nomes curtos com um critério verificável de comprimento e forma.
- Deixar o corpus operacional (procedimento, mapa, testes, README) sem nenhuma citação a nomes inexistentes de `01` e `02`.
- Deixar `02/03` e `02/04` coerentes sobre quem decide `moduleType`.

**Non-Goals:**

- Não altera o texto normativo dos 8 arquivos além de referências cruzadas e do dono de `moduleType`.
- Não adiciona novas asserções de contrato (ex.: guarda de comprimento de nome).
- Não toca em `specs/` (registro histórico), `target/` nem `graphify-out/`.

## Decisions

**D1 · Forma do nome: verbo no infinitivo + 2 ou 3 substantivos-chave, 42 a 49 caracteres (incluindo `.md`).**

- A subpasta `02` é uma sequência de passos executáveis; o verbo preserva a natureza de ação que o cabeçalho `**Sequência**` já usa ("definir", "localizar", "resolver", "preparar", "montar", "executar", "verificar", "classificar").
- Alternativa descartada: nomes nominais no estilo de `01/00` (`00-validacao-da-entrada-e-destino.md`). Funciona para um gate único, mas perde a leitura de passo a passo em oito arquivos encadeados.
- Alternativa descartada: faixa 28–39. Em `02`, `03` e `07` ela obrigaria a remover "integridade", "sandbox" ou "contrato", que são exatamente os trechos que o explore identificou como sub-representados nos nomes atuais.
- O limite superior de 49 mantém o nome citável em uma linha de prompt de 80 colunas junto com o prefixo da pasta.

**D2 · Renomear primeiro, substituir depois, sempre por token de caminho completo.**

- Cada arquivo é renomeado com `git mv`, preservando histórico.
- A substituição é por par exato `02-procedimento-do-agente/<nome-antigo>.md` → `.../<nome-novo>.md`, nunca por regex sobre `02/03` ou sobre o numeral.
- Alternativa descartada: reescrever cabeçalhos e corpo junto da renomeação. Misturaria mudança de conteúdo com mudança de nome e impediria a verificação "só tokens de caminho mudaram".

**D3 · `moduleType` pertence a `02/03`; `02/04 §6` consome `modulo_resolvido.tipo`.**

- `02/03` já entrega `modulo_resolvido.tipo`, já se declara dono único e já lê o tipo do spec (`RAIZ`/`SECUNDARIO`), que é a fonte mais próxima da entrada.
- `02/04 §6` passa a consumir o tipo resolvido e mantém apenas o que é da geração: recusa dos valores reservados (`maven-root`, `maven-child`, `microservice-root`, `microservice-child`) antes do Maven, comportamento do sandbox no `domain-child` e comando de verificação.
- Alternativa descartada: dar a posse a `02/04` e mandar `02/03` delegar. Contraria `02/03 §5` ("este prompt apenas lê e traduz o tipo declarado") e faria a inferência pelo destino contradizer o gate de entrada, que já validou o spec.
- Consequência para as citações: `02/05` passa a citar `02/03 §2` para o valor e `02/04 §2` para a identidade; `02/06` cita `02/05` como origem de `comando_maven`.

**D4 · As referências cruzadas trocadas são corrigidas neste change.**

- Elas estão nos arquivos que serão renomeados; deixá-las para depois exigiria um segundo passe nos mesmos arquivos.
- Nenhuma delas altera regra: só corrige o endereço do dono.

**D5 · O drift de `01-inicializacao` entra junto.**

- É o mesmo defeito (citação a nome inexistente) e é pré-existente; sem ele `mvn test` falha e a verificação da renomeação de `02` fica encoberta.
- Escopo de reparo: 21 linhas em 9 suítes, 7 linhas do `README.md` e 4 referências normativas — todas para os nomes já em vigor desde `0607072`.

**D6 · Specs históricas do Spec Kit não são atualizadas.**

- `specs/017`, `027`, `029` e `030` são registro do que foi decidido na época; reescrevê-las apagaria a trilha.
- A busca de verificação exclui `specs/` explicitamente.

**D7 · Nenhuma asserção nova de contrato.**

- O change realinha listas e caminhos existentes; a guarda `oldNames` de `FileRenameContractTest` permanece intacta e nenhum dos 8 nomes novos colide com ela.
- Alternativa descartada: adicionar guarda de comprimento máximo de nome. Seria útil, mas é requisito novo, não parte desta renomeação.

## Risks / Trade-offs

- Nome novo igual a um `oldNames` proibido → mitigado por D1/D7; a colisão mais próxima (`01-papel-e-restricoes-do-agente.md`) difere do escolhido (`01-definir-papel-e-restricoes-do-agente.md`) e será confirmada por busca.
- `target/classes` e o JAR instalado manterem os nomes antigos → `mvn clean` antes dos testes e `mvn install` no fim.
- Edição textual ampla alcançar `specs/` ou `graphify-out/` por engano → toda busca e substituição exclui esses diretórios e é conferida com a contagem por arquivo da proposta.
- A mudança de dono de `moduleType` alterar comportamento → mitigado por manter as guardas de geração em `02/04 §6` e por não tocar nas seções de `02/03` que não são de citação.
- Citações externas ao repositório quebrarem → aceito e declarado como **BREAKING** na proposta; rollback é o revert do commit.

## Migration Plan

1. Renomear os 8 arquivos com `git mv`.
2. Substituir tokens de caminho no mapa, nos prompts, nas suítes e no `README.md`.
3. Corrigir referências cruzadas e posse de `moduleType`.
4. `mvn clean test`, depois `mvn install`, para verificar fonte e artefato.
5. Rollback: `git revert` do commit da mudança restaura nomes e citações juntos.