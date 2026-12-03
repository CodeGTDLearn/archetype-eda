# Data Model: Recompor o Procedimento Empacotado em 29 Arquivos com Dono Único por Regra

**Feature**: `017-recompose-procedure-files`
**Spec**: [spec.md](./spec.md)
**Plan**: [plan.md](./plan.md)
**Date**: 2026-12-02

## Visão geral

O modelo descreve o procedimento empacotado como uma árvore de arquivos com papéis explícitos. Não há banco de dados nem estado em memória: o "estado" é o conteúdo do sistema de arquivos e o JAR gerado. As entidades abaixo servem para validar a estrutura e a propriedade única das regras.

## Entidades

### ProcedimentoEmpacotado

| Campo | Tipo | Regra |
|---|---|---|
| `raiz` | caminho | `src/main/resources/llm-maven-flags-inference/` |
| `totalArquivos` | inteiro | 29 no estado final |
| `totalMarkdown` | inteiro | 23 no estado final |
| `totalJson` | inteiro | 6 no estado final |
| `totalSubpastas` | inteiro | 5 no estado final |
| `distribuicao` | lista de inteiros | `[2, 7, 10, 6, 4]` |
| `temRedirect` | booleano | sempre `false` |
| `temStateGenerico` | booleano | sempre `false` |

Relações: contém `Subpasta`; é listado por `Mapa`; é verificado por `SuiteDeVerificacao`.

### Subpasta

| Campo | Tipo | Regra |
|---|---|---|
| `nome` | texto | um dos cinco nomes fixos |
| `quantidade` | inteiro | 2, 7, 10, 6 ou 4 |
| `tipoPredominante` | enum | `markdown` ou `json` |

Subpastas:
- `01-inicializacao` — 2 Markdown.
- `02-procedimento-do-agente` — 7 Markdown.
- `03-regras-de-formacao-do-contrato` — 10 Markdown.
- `04-templates-de-contrato` — 6 JSON.
- `05-referencias-normativas-do-procedimento` — 4 Markdown.

### ArquivoDeProcedimento

| Campo | Tipo | Regra |
|---|---|---|
| `caminho` | caminho relativo | único na árvore |
| `subpasta` | referência | uma das cinco |
| `formato` | enum | `markdown` ou `json` |
| `categoria` | enum | `prompt-executavel`, `documento-de-enquadramento`, `referencia-normativa` ou `template-de-contrato` |
| `sequencia` | inteiro ou nulo | 1 a 19 para prompts e documentos de enquadramento; nulo para JSON e referências |
| `regrasQuePossui` | lista de texto | nomes das regras cujo dono é este arquivo; vazio quando não é dono |

Regras:
- Todo arquivo tem exatamente uma categoria.
- Só os 17 prompts executáveis têm os cinco campos de cabeçalho.
- Só os 6 JSON podem ter `formato = json`.
- Nenhum arquivo acumula duas categorias.

### PromptExecutavel

| Campo | Tipo | Regra |
|---|---|---|
| `caminho` | caminho | um dos 17 |
| `sequenciaAnterior` | texto | caminho anterior ou `início` |
| `sequenciaAtual` | inteiro | 1 a 17 |
| `sequenciaProxima` | texto | caminho próximo ou `fim` |
| `entradas` | lista de nomes | valores que o prompt consome |
| `entrega` | texto | valor ou artefato que o prompt produz |
| `paradas` | lista de códigos | códigos de parada ou `Nenhuma` |
| `referenciasNormativas` | lista de caminhos | A1–A4 ou `Nenhuma` |

Regras:
- Os cinco campos são obrigatórios e não podem estar vazios.
- O primeiro prompt usa `início`; o último usa `fim`.
- Nenhum prompt repete o template completo `mvn ...:generate`; apenas `02/04` o contém.

### ReferenciaNormativa

| Campo | Tipo | Regra |
|---|---|---|
| `id` | texto | `A1`, `A2`, `A3` ou `A4` |
| `caminho` | caminho | em `05-referencias-normativas-do-procedimento/` |
| `assunto` | enum | `vocabulario`, `paradas`, `integridade` ou `politicas` |
| `consumidores` | lista de caminhos | prompts que a citam |

Regras:
- A1 contém 20 termos.
- A2 contém 18 códigos e 18 mensagens; cada mensagem referencia A1.
- A3 referencia o inventário do mapa e não repete os 29 caminhos.
- A4 contém as políticas transversais e a regra "mesma entrada → mesmas flags"; não repete as regras específicas dos Gates.

### DocumentoDeEnquadramento

| Campo | Tipo | Regra |
|---|---|---|
| `caminho` | caminho | mapa ou papel do agente |
| `tipo` | enum | `mapa` ou `papel` |
| `conteudo` | texto | explica papel ou ordem, sem executar etapa |

Regras:
- O mapa lista 29 arquivos e é a única fonte da ordem global.
- O papel preserva `01-papel-e-restricoes-do-agente.md:3-26`.
- Nenhum dos dois contém regra que pertença a um prompt executável.

### SuiteDeVerificacao

| Campo | Tipo | Regra |
|---|---|---|
| `nome` | texto | um dos 11 nomes atuais |
| `tipo` | enum | `estrutural` ou `semantica` |
| `alvos` | lista de caminhos | arquivos que a suíte lê |
| `assercoes` | lista de texto | o que a suíte prova |
| `registradaNoRunner` | booleano | sempre `true` |

Regras:
- Seis estruturais e cinco semânticas.
- Nenhuma suíte é renomeada ou removida do runner.
- As sete suítes que verificam o inventário validam a distribuição 2 / 7 / 10 / 6 / 4.
- As guardas novas falham na árvore antiga e passam na árvore nova.

### DocumentoPublico

| Campo | Tipo | Regra |
|---|---|---|
| `caminho` | caminho | `README.md` ou `_gen/speckit-gen-constitution.md` |
| `contagens` | lista de inteiros | 29, 23, 6 e 5 |
| `distribuicao` | lista de inteiros | `[2, 7, 10, 6, 4]` |
| `subsecao05` | texto | presente no README, com menos de 800 caracteres |
| `referenciasAntigas` | inteiro | 0 referências operacionais aos 13 nomes antigos |

### Fase

| Campo | Tipo | Regra |
|---|---|---|
| `numero` | inteiro | 1 a 5 |
| `nome` | texto | nome da user story correspondente |
| `userStory` | texto | US1 a US5 |
| `prioridade` | texto | P1 a P5 |
| `dependeDe` | lista de inteiros | conforme a tabela do plano |
| `entregaveis` | lista de caminhos | artefatos produzidos |
| `aceite` | lista de critérios | critérios próprios da fase |

## Relações

- `ProcedimentoEmpacotado` 1—N `Subpasta` 1—N `ArquivoDeProcedimento`.
- `Mapa` 1—N `ArquivoDeProcedimento` (lista o inventário).
- `PromptExecutavel` N—N `ReferenciaNormativa` (consome).
- `SuiteDeVerificacao` N—N `ArquivoDeProcedimento` (verifica).
- `Fase` 1—N `ArquivoDeProcedimento` (produz ou remove).
- `DocumentoPublico` 1—N `Subpasta` (publica contagens).

## Invariantes

- **I1**: o estado final tem 29 arquivos.
- **I2**: 23 são Markdown e 6 são JSON.
- **I3**: a distribuição é 2 / 7 / 10 / 6 / 4.
- **I4**: existem 17 prompts executáveis e 2 documentos de enquadramento.
- **I5**: existem 4 referências normativas.
- **I6**: os 6 JSON de `04-templates-de-contrato/` são idênticos aos atuais.
- **I7**: os 13 Markdown antigos não existem no estado final.
- **I8**: não há redirect, stub ou cópia de compatibilidade.
- **I9**: cada regra tem um único dono.
- **I10**: o mapa tem 29 entradas e uma única ordem global.
- **I11**: os 17 prompts têm os cinco campos de cabeçalho.
- **I12**: 18 códigos, 18 mensagens e 20 termos são preservados.
- **I13**: as 11 suítes mantêm nomes e registro no runner.
- **I14**: a verificação opt-in do JAR encontra 29 arquivos.
- **I15**: nenhum objeto `STATE` genérico é introduzido.
- **I16**: nenhum conteúdo fora de `llm-maven-flags-inference/` muda na Fase 3.

## Transições de estado da árvore

| Momento | Arquivos | Markdown | JSON | Distribuição | Observação |
|---|---|---|---|---|---|
| Estado inicial | 19 | 13 | 6 | 2 / 5 / 6 / 6 / 0 | quatro subpastas |
| Após Fase 1 | 23 | 17 | 6 | 2 / 5 / 6 / 6 / 4 | quatro referências novas |
| Após Fase 2 | 42 | 36 | 6 | 4 / 12 / 16 / 6 / 4 | novos e antigos coexistem |
| Após Fase 3 | 29 | 23 | 6 | 2 / 7 / 10 / 6 / 4 | estado final da árvore |
| Após Fase 4 | 29 | 23 | 6 | 2 / 7 / 10 / 6 / 4 | suítes atualizadas |
| Após Fase 5 | 29 | 23 | 6 | 2 / 7 / 10 / 6 / 4 | documentação atualizada |

A transição de fase é uma ordem de trabalho, não um estado em tempo de execução. O procedimento não guarda estado entre execuções.

## Regras de validação

- Contar arquivos e comparar com I1–I3.
- Listar caminhos e comparar com o inventário de `contracts/procedure-inventory.md`.
- Procurar os 13 nomes antigos e exigir 0 ocorrências.
- Comparar o hash dos 6 JSON antes e depois.
- Ler os 17 cabeçalhos e exigir os cinco campos.
- Procurar o template `mvn ...:generate` fora de `02/04` e exigir 0 ocorrências.
- Procurar classificação fora de `03/01`, formatos fora de `03/06` e precedência fora de `03/07`.
- Confirmar que as 11 suítes estão no runner.
- Confirmar 29 entradas no JAR no modo opt-in.
- Confirmar que a subseção `05` do README tem menos de 800 caracteres.
