# Research: Fragmentação dos Prompts de Inferência

**Feature**: `034-fragmentar-prompts-inferencia-responsabilidade-unica` | **Date**: 2026-12-18

Este documento resolve as duas lacunas `[NEEDS CLARIFICATION]` do plano e fixa as regras técnicas da fragmentação.

## R1 — Mapeamento dos núcleos para os prompts atuais

**Decisão**: os cinco núcleos citados na demanda vivem hoje em três pontos do procedimento, e não em arquivos dedicados.

| Núcleo | Onde vive hoje | Evidência |
|---|---|---|
| Contrato | `03-regras-de-formacao-do-contrato/` (10 prompts) | Cabeçalhos `Entradas`/`Entrega` de cada prompt e o mapa global |
| Tipo de módulo | `02-procedimento-do-agente/03` e `04` | `03` tem a seção "Ler o tipo de módulo"; `04` tem a seção "Tipo de modulo (`moduleType`)" |
| Application name | `01-inicializacao/00` e `02-procedimento-do-agente/04` | `00` tem "Identidade da aplicação"; `04` tem "Identidade do módulo (propriedades nativas)" |
| Pacote base | `01-inicializacao/00`, `02-procedimento-do-agente/04` e `03-regras/02` | `04` tem "Regra do `package`" e "Coerência do pacote"; `03/02` resolve o pacote da entidade |
| Use case | `01-inicializacao/00` | A validação de entrada trata o use case junto com identidade, contrato e destino |

**Rationale**: a leitura do mapa (`01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md`) e dos títulos de seção mostra que o núcleo de contrato já tem pasta própria, mas identidade, tipo de módulo e use case estão diluídos em prompts de validação e de preparação. Fragmentar sem criar pastas novas significa separar esses assuntos dentro das subpastas atuais.

**Alternativas consideradas**:
- Criar já as subpastas por núcleo: rejeitada porque a spec declara isso fora de escopo (FR-014).
- Deixar identidade e use case onde estão: rejeitada porque são exatamente os arquivos com mais de um assunto.

## R2 — Contagem final de prompts

**Decisão**: destino de 46 prompts Markdown e 52 arquivos no procedimento, com distribuição 7 / 16 / 19 / 6 / 4.

| Subpasta | Hoje (Markdown) | Destino | Origem da mudança |
|---|---|---|---|
| `01-inicializacao` | 2 | 7 | `00` se divide em 6 assuntos (entrada/gates, application name, pacote base, use case, contrato, destino); `01` permanece |
| `02-procedimento-do-agente` | 8 | 16 | `03` → 3; `04` → 4; `05` → 2; `07` → 2; `08` → 2; `01`, `02`, `06` permanecem |
| `03-regras-de-formacao-do-contrato` | 10 | 19 | `02` → 2; `03` → 3; `04` → 3; `06` → 3; `09` → 2; `10` → 2; `01`, `05`, `07`, `08` permanecem |
| `04-templates-de-contrato` | 6 JSON | 6 JSON | Intocados, por FR-017 |
| `05-referencias-normativas-do-procedimento` | 4 | 4 | Catálogo e vocabulário são assuntos únicos |

**Rationale**: a contagem sai do número de assuntos decididos por prompt, não de um alvo arbitrário. Cada divisão corresponde a um verbo de decisão no título atual: `resolver nome e pacote` são dois; `extrair, normalizar e serializar` são três; `resolver tipos, enums e imports` são três. Prompts com um verbo só (`classificar`, `selecionar`, `validar`) permanecem.

**Alternativas consideradas**:
- Um prompt por flag: rejeitada pelo esclarecimento da sessão de 2026-12-18 e por FR-019; geraria dezenas de arquivos de uma regra.
- Manter 24 prompts e apenas renomear: rejeitada porque não resolve a responsabilidade múltipla.

## R3 — Regra de corte: o que conta como um assunto

**Decisão**: um assunto é o que o prompt **decide** ou **produz**, expresso por um verbo no título.

- Divide quando o título tem dois ou mais verbos de decisão com objetos distintos (`resolver nome e pacote`, `materializar contrato e emitir caminho`).
- Não divide quando a variedade é interna ao mesmo assunto (três formas de contrato, dezoito códigos de parada, quatro tipos de verificação do mesmo artefato).
- Citação de outro assunto no corpo não conta como segunda responsabilidade (FR-015).

**Rationale**: mantém a leitura em sequência e evita prompts triviais. O critério é verificável: basta ler o título e o bloco `Entrega` de cada prompt.

**Alternativas consideradas**:
- Dividir por seção (`##`) do documento: rejeitada porque seções internas de um mesmo assunto não são responsabilidades diferentes.
- Dividir por item de lista: rejeitada; transformaria catálogos em dezenas de arquivos.

## R4 — Renumeração e ordem

**Decisão**: cada subpasta recebe numeração `01..N` na ordem real de uso; o mapa guarda a ordem global, que continua intercalando subpastas.

- O numeral de dois dígitos e o hífen do padrão atual são preservados.
- A ordem global continua sendo a sequência em que o agente precisa dos valores: validação da entrada → papel do agente → catálogo → contrato → identidade e destino → verificação → comando → execução → relatório.
- O mapa é reescrito primeiro na Fase 5, depois que a lista de prompts está estável.

**Rationale**: a numeração por subpasta evita numerais de três dígitos e mantém a leitura local previsível; a ordem global continua no mapa, que é a fonte única.

**Alternativas consideradas**:
- Numeração global única (01..46): rejeitada porque exigiria renumerar a cada inserção em qualquer pasta.
- Manter a numeração atual: rejeitada pelo esclarecimento da sessão de 2026-12-18.

## R5 — Prova de não regressão

**Decisão**: a prova são os cenários de geração já existentes, executados antes e depois da fragmentação, com comparação do módulo gerado.

- Antes de cada fase, guardar o resultado dos cenários existentes (estrutura de pastas, contrato materializado e linha de comando).
- Depois da fase, reexecutar e comparar.
- Diferença aceitável: melhora declarada; qualquer outra diferença bloqueia a fase.

**Rationale**: é a única prova barata e repetível que já existe no repositório; evita inventar métrica nova (P12).

**Alternativas consideradas**:
- Criar cenário novo só para esta feature: rejeitada por custo e por duplicar cobertura.
- Revisão manual sem comparação: rejeitada por não ser repetível.

## R6 — Modelos de contrato em JSON

**Decisão**: os seis arquivos de `04-templates-de-contrato/` não são tocados.

**Rationale**: são exemplos de dados, cada um com uma forma de contrato; não são prompts e já têm um assunto por arquivo.

**Alternativas consideradas**:
- Renomear junto: rejeitada porque mudaria caminhos citados sem ganho de responsabilidade.
