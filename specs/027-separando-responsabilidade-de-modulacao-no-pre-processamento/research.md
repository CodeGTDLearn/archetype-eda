# Research — 027 Individualização da Modulação no Pré-Processamento

**Data**: 2026-12-11
**Fase**: 0 (pesquisa e decisões)
**Lacunas abertas**: nenhuma

Este documento registra as decisões técnicas que sustentam o plano. Não repete requisitos da spec.

---

## D1 — Posição do novo prompt na ordem canônica

- **Decision**: o novo prompt entra como entrada 7 da ordem global, logo após `03-regras-de-formacao-do-contrato/02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md` e imediatamente antes de `02-procedimento-do-agente/03-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md`.
- **Rationale**: a modulação resolve tipo, pai, destino do domínio e sandbox; as coordenadas consomem esse resultado. Colocar antes evita que o prompt de coordenadas decida o destino duas vezes. Decisão registrada em `## Clarifications` da spec.
- **Alternatives considered**:
  - Fim da pasta `02` (entrada 15): quebraria a dependência com as coordenadas.
  - Depois das coordenadas (entrada 8): manteria a decisão de destino em dois lugares.

## D2 — Estratégia de numeração dos arquivos da pasta 02

- **Decision**: renumerar `02/03` a `02/07` para `02/04` a `02/08` e nomear o novo arquivo como `03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md`.
- **Rationale**: o mapa declara que a ordem por nome de arquivo é a ordem de execução. Sem renumerar, o nome ficaria fora de ordem e o mapa perderia a garantia.
- **Alternatives considered**:
  - Criar `08-` no fim: quebraria a ordem por nome.
  - Prefixo com letra (ex.: `03a-`): foge da convenção `NN-<slug>.md` e do Princípio II da constitution.

## D3 — Contrato do novo prompt

- **Decision**: entradas `spec_validada` e `destino_validado`; entrega `modulo_resolvido` (tipo, projeto pai, `targetDomainDir`, sandbox e `output_directory`).
- **Rationale**: `destino_validado` já existe desde `01/00`; reaproveitá-lo evita uma segunda validação de destino. O estado novo carrega o que os prompts seguintes precisam.
- **Alternatives considered**:
  - Entregar `coordenadas_modulo`: misturaria modulação com montagem de comando.
  - Guardar o estado em variáveis soltas: dificultaria o consumo único.

## D4 — Como as contagens ficam guardadas

- **Decision**: atualizar os asserts existentes em `ProcedureContractTest.groovy` (17 → 18 prompts; distribuição 2/8/10/6/4) e em `ReadmeConsistencyTest.groovy` (29/23/6 → 30/24/6; distribuição), mantendo a derivação a partir da árvore onde ela já existe.
- **Rationale**: os testes já são a barreira anti-drift; duplicar a lógica criaria uma terceira fonte.
- **Alternatives considered**:
  - Criar uma suíte nova só para a contagem: aumentaria a manutenção sem ganho.
  - Remover os asserts numéricos: perderia a proteção contra drift.

## D5 — Escopo do README

- **Decision**: alterar apenas os 10 pontos citados na spec (estrutura, linha do tempo, glossário, pasta de prompts, seção de modulação, flag, allowlist, grafo, build e sanity check), sem reformatar o restante.
- **Rationale**: o README tem cerca de 3.500 linhas e conteúdo próprio; reformatar geraria ruído e risco de regressão visual.
- **Alternatives considered**:
  - Reescrever as seções: fora do escopo e sem valor para a feature.

## D6 — Baseline das 9 suítes vermelhas

- **Decision**: comparar a lista de suítes que falham antes e depois pelo nome; nenhuma suíte nova pode falhar.
- **Rationale**: a contagem isolada esconde uma falha nova quando outra deixa de falhar. Decisão registrada em `## Clarifications` da spec.
- **Alternatives considered**:
  - Comparar só a quantidade: mascararia trocas de falha.
  - Ignorar a base: perderia o requisito de não piorar.

---

## Observações de implementação

- O novo prompt precisa dos cinco campos de cabeçalho exigidos por `ProcedureContractTest` (`Sequência`, `Entradas`, `Entrega`, `Paradas`, `Referências normativas`).
- Os testes de exclusividade existentes (linha de comando só em `02/04`, modelo aninhado só em `03/05`, materialização só em `03/09`) continuam válidos; o novo prompt não pode repetir esses conteúdos.
- `05/03` não repete caminhos: ele aponta para o mapa. A alteração ali é só a contagem na prosa (29 → 30).
- O renumber afeta 10 arquivos que citam `02-procedimento-do-agente/03-` a `07-` no campo `Sequência` ou em referências.