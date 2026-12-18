# Design

## Context

Ver `proposal.md` — Why. O que molda a solução:

- O procedimento vive em `llm-maven-flags-inference/` e é a fonte da verdade; o prompt do README é dado de entrada.
- A allowlist de inferência é fechada (`entity_name`, `moduleType`) e `01/03` proíbe o use-case de fixar flags.
- O catálogo tem 29 properties, cada um com `defaultValue` e `validationRegex`, e não declara dependências.
- O grafo pai/filho existe hoje em texto no README e, parcialmente, em `03/15` §2.
- A branch carrega refatoração não commitada de `01` e `02`: o layout alvo é 52 arquivos (7/16/19/6/4).

## Goals / Non-Goals

**Goals:**

- Um canal declarativo, no spec, para as 18 flags que o corpo do prompt não determina.
- Um único dono para as arestas pai/filho, consumido pela leitura e pela validação.
- Falha barulhenta quando o operador informa valor inválido ou combinação impossível.
- Prova de integridade no build: default publicado, cobertura das 18 flags e registro no mapa.

**Non-Goals:**

- Inferir opção a partir do use-case ou do contrato.
- Gerar o item 6 a partir do catálogo em tempo de build.
- Alterar a semântica das 8 flags derivadas do contrato.
- Criar fixture de integração nova.

## Decisions

### D1 — O tópico é o item 6, entre o contrato e o destino

Manter 0–5 intactos preserva os Gates A–D de `01/01`: use-case antes do contrato, destino por último. Destino vira 7 e instruções viram 8.

- Alternativa descartada: item 8 depois das instruções — separaria dado de instrução e quebraria a leitura de cima para baixo.
- Alternativa descartada: antes do use-case — o operador escolheria recursos antes de descrever o módulo.

### D2 — Uma linha por desvio, com o default anotado

Todos os 10 booleanos abertos têm default `false`; uma linha por flag cobre os dois estados sem par default/alternativa.

- Alternativa descartada: duas linhas por flag — dobra a seção e cria estado "nenhuma das duas".
- Exceção: `mutability` é tri-estado e ocupa duas linhas, ambas desmarcadas por padrão.

### D3 — Campos de texto são campo puro

`api_port`, `project_description`, `extra_pom_dependencies`, `git_repo_url` e `git_repo_branch` usam preenchimento direto, vazio = default. Um checkbox extra criaria estado ambíguo (marcado e vazio).

- Alternativa descartada: checkbox + campo — duas decisões por linha, sem leitura única para `X` sem texto.

### D4 — Leitura e fechamento no prompt de entrada, não na precedência

O novo `01/08` lê o item 6, aplica o fechamento transitivo e entrega `opcoes_de_flags`. `03/14` apenas consome o conjunto, sem conhecer a seção.

- Motivo: o fechamento é resolução de entrada, não de contrato; mantê-lo em `03/14` misturaria as duas fontes.
- Consequência: `01/08` não precisa do catálogo; precisa só do grafo de `05/05`. O default continua sendo aplicado em `03/14`.

### D5 — Arestas pai/filho em uma referência normativa única

Nova `05/05-grafo-de-dependencias-das-flags.md` declara cada aresta uma vez, com a condição de conjunto (por exemplo, "ao menos um sub-módulo de binding"). `01/08` e `03/15` leem a mesma referência.

- Alternativa descartada: atributo `dependsOn` nos `property-*.xml` — exigiria mudar o esquema do catálogo e o XSLT.
- Alternativa descartada: manter o grafo no README — o README não viaja no JAR e o procedimento não pode depender dele.

### D6 — Fontes novas sem mexer na escada de precedência

`SPEC_OPTION` e `SPEC_OPTION_DERIVED` são fontes de um conjunto disjunto da allowlist de inferência. O contrato continua vencendo: se a chave existe no contrato, a opção é descartada e registrada em `03/19`.

- Motivo: `03/14` §3 já diz que chave de catálogo no contrato é `CONTRACT`; não há necessidade de novo nível.
- Consequência: o valor final só usa `SPEC_OPTION` quando a flag está ausente do contrato.

### D7 — Valor inválido é parada dura

`STOP-OPT-01` bloqueia a geração para valor fora da `validationRegex`, alternativas exclusivas marcadas juntas e campo de texto obrigatório vazio quando exigido pela escolha.

- Alternativa descartada: default com aviso (comportamento de `03/15`) — descartaria em silêncio uma escolha explícita do operador.
- O catálogo continua sendo a autoridade da regex; a parada só acrescenta o momento (antes do Maven).

### D8 — O exemplo nasce coerente com a prosa

A linha "A API gerada deve ter amplo suporte a testabilidade" sai do item 8, e o exemplo marca `[X]` na pasta de testes. Assim o item 6 é a única fonte de testabilidade e o exemplo demonstra o uso.

- Alternativa descartada: manter a prosa — ela não tem efeito e contradiz o default `false`.

### D9 — Integridade provada por suíte, não por geração

Uma suíte Groovy lê o item 6 do README, extrai flag, valor default e marcação, e compara com os 29 properties e com `05/05`. Outra confirma o mapa.

- Alternativa descartada: gerar o item 6 no build — o README é documento editorial, com agrupamento e texto que não saem do catálogo.
- Efeito: default divergente, flag ausente ou arquivo fora do mapa quebram `mvn test`.

## Risks / Trade-offs

- [Dois canais para a mesma flag confundem o operador] → a linha do tópico diz o default, e a opção descartada aparece no relatório com o valor do contrato que venceu.
- [Fechamento surpreende ao gerar mais código do que o marcado] → a indentação e a anotação de dependência avisam antes; o relatório separa `SPEC_OPTION` de `SPEC_OPTION_DERIVED`.
- [A refatoração de `01`/`02` ainda não está commitada] → os tasks citam o layout de 52 arquivos e começam verificando o mapa; a implementação só roda depois que a refatoração estiver no HEAD.
- [Drift entre README e catálogo] → suíte D9 falha o build no primeiro default divergente.
- [Renumeração quebra spec externo] → marcado como BREAKING no proposal; sem redirect, como as renomeações anteriores.
- [Seção longa (19 linhas) polui o prompt] → agrupamento em 5 blocos (testabilidade, externalização, build/formato, Git, metadados) e nada marcado por padrão.

## Migration Plan

1. Implementar depois que a refatoração de `01`/`02` estiver no HEAD; o mapa é a primeira verificação.
2. Publicar o prompt novo e a referência `05/05`; atualizar o mapa e as citações em `01/01`, `03/14`, `03/15`, `03/18`, `03/19` e `02/10`.
3. Atualizar as suítes de contrato e rodar `mvn -B clean install` mais o modo `-Deda.verify.installed.jar=true`.
4. Reinstalar o JAR no repositório local: o procedimento novo viaja no artefato.
5. Rollback: reverter os arquivos de documentação e procedimento; não há estado persistido nem migração de dados.
