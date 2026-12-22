# Design

## Context

Ver `proposal.md` — Why. O procedimento empacotado vive em `src/main/resources/llm-maven-flags-inference/` (54 arquivos — 48 Markdown e 6 JSON), com mapa e selos validados pelo build e pelo `ArchetypePromptAuditStamper`.

Restrições do estado atual que moldam o desenho:

- O fonte de `01-validar-a-entrada.md` não contém a instrução de auditoria; ela vive em `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` e é injetada somente na cópia empacotada de `01/01`, antes da linha de selo (`PromptAuditProcedureContractTest` 1.13; `PromptAuditStamperContractTest` 1.17).
- `ProcedureContractTest` 1.4 exige que todo termo em backticks no formato `snake_case` no procedimento seja flag do catálogo ou esteja em `nonFlagTerms`; só `relatorio_final` já está nessa allowlist (como token de pipeline).
- `DestinationContractTest` 5.1 proíbe caminhos absolutos de usuário (`C:\Users\`, `/Users/`, `/home/`) na cópia empacotada do procedimento.
- Testes fixam frases e títulos: `11/05` contém `destino de geração: caminho absoluto` (`DestinationContractTest` 3.3); `06/03` contém `antes de executar` (3.6); `10/01` contém `não é flag` (4.4), `## 1. Quando mostrar` (`ProcedureContractTest` 1.24), `contract_nested_type_definitions` e `Não omita` (`CatalogSyncContractTest` 4.1); toda linha com `pare` cita `STOP-*` (`HardStopContractTest` 4.1); padrões `token:`/`secret:` são proibidos no procedimento (4.4).
- `HardStopContractTest` 1.5/2.1 exigem que `01/01` cite `STOP-IN-01` a `STOP-IN-05` e que A2 declare 19 códigos de parada; o catálogo de 29 flags é exigido por `PromptAuditSwitchContractTest` 1.1, `DestinationContractTest` 6.1 e `CatalogSyncContractTest` 3.1; `PromptAuditSwitchContractTest` 1.3 exige `relatorio_etapas` fora do catálogo; `ReadmeConsistencyTest` valida 54 arquivos, distribuição 2/6/2/3/4/3/10/4/2/2/5/6/5, sete entradas do prompt e 19 linhas no tópico de opções.

## Goals / Non-Goals

**Goals:**
- Definir a leitura, a precedência e a composição dos switches de exibição sem alterar execução ou catálogo Maven.
- Garantir dono único de exibição e bloco destacado de confirmação mínima em sucesso com `relatorio_final_resumo=false`.
- Preservar mensagens críticas (paradas, perguntas, falhas, aviso de segredo) e o inventário de 54 arquivos.
- Cobrir as regras com testes de contrato e documentação do prompt inicial.

**Non-Goals:**
- Criar flags Maven, alterar o catálogo de 29 flags ou o pós-processador.
- Controlar saída de ferramentas do harness ou log do Maven exibido pelo ambiente.
- Criar arquivo novo no procedimento ou mudar a ordem global de execução.
- Mudar o comportamento de `relatorio_etapas` (inclusive `show_archetype_post_generate_log`).

## Decisions

### D1 — Localização da seção de switches

A seção `Switches dos blocos de saída` fica no fonte de `01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md`, ao lado do fluxo de leitura da entrada, sem tocar em `audit-instruction.md`.

- O packaging continua injetando a instrução de auditoria no fim da cópia empacotada de `01/01`, antes do selo; a seção nova é selada como qualquer outro Markdown.
- A seção não pode repetir as frases proibidas `Instrução de auditoria dos selos` nem `EDA-PROMPT-SEAL`.
- Alternativa considerada: colocar as regras em `audit-instruction.md`; rejeitada porque a instrução é do mecanismo de auditoria e o plano pede a seção em `01/01`.

### D2 — Contrato de leitura e precedência

- Chaves de exibição são declaradas no prompt inicial como `chave: valor`, sem virar `-D`.
- Ligam: `true`, `on`, `sim` (case-insensitive). Desligam: ausência, `false`, `off`, `nao`, vazio ou qualquer valor inválido (sem parada). Chave repetida: última ocorrência vence.
- Resolução em dois níveis: `relatorio_pre_execucao`, `relatorio_verificacao` e `relatorio_final` são defaults dos sub-blocos; sub-bloco declarado explicitamente vence o macrogrupo; ausência de ambos resulta em `false`. Não há propagação entre famílias; `relatorio_etapas` permanece independente.
- Lista completa: macrogrupos `relatorio_pre_execucao`, `relatorio_verificacao`, `relatorio_final`, `relatorio_etapas`; sub-blocos de pré-execução `identidade`, `destino`, `proveniencia`, `fontes_descartadas`; de verificação `modulo`, `package`, `contrato`, `compilacao`, `dominio_filho`; do final `tokens`, `economia`, `resumo`, `dominio_filho`.
- Os nomes novos entram em `nonFlagTerms` de `ProcedureContractTest.groovy` (`relatorio_etapas` incluído se citado no procedimento); sem isso o build falha em 1.4.

### D3 — Donos de exibição e condicionamento

| Switch | Dono no procedimento |
|---|---|
| `relatorio_pre_execucao_identidade` | `06/02` §3 |
| `relatorio_pre_execucao_destino` | `06/03` §2 (mantendo `STOP-CONF-01/02` incondicionais) |
| `relatorio_pre_execucao_proveniencia` | `10/01` (tabela, `**Resumo**` e notas condicionais) + regras de `04/02`, `07/01`, `07/03`, `07/04`, `07/05`, `07/06`, `07/08`, `08/02` |
| `relatorio_pre_execucao_fontes_descartadas` | `10/02` |
| `relatorio_verificacao_modulo` | `11/02` §1.1 |
| `relatorio_verificacao_package` | `11/02` §1.2 |
| `relatorio_verificacao_contrato` | `11/02` §1.3 |
| `relatorio_verificacao_compilacao` | `11/02` §1.4 |
| `relatorio_verificacao_dominio_filho` | `11/02` §2 |
| `relatorio_final_tokens` | `11/05` §1 |
| `relatorio_final_economia` | `11/05` §2 |
| `relatorio_final_resumo` | `11/05` §3/§4 + `11/04` |
| `relatorio_final_dominio_filho` | `11/05` §5 + `05/04` |

- `reset` de dono: `10/01` §1/§8 e `10/02` §3 deixam de mandar repetir tabela/resumo no relatório final; o resumo final de proveniência e descartadas pertence a `11/05` §3, sob `relatorio_final_resumo`.
- `11/05` §3 passa a incluir `citação do use-case` e `descartadas resumidas`, conforme descrição de `relatorio_final_resumo`.
- `11/05` §4 vira conferência interna: saídas obrigatórias são executadas e exibidas conforme switch; não gera bloco próprio.
- `11/04` continua calculando a classificação sempre; `11/05` só publica no resumo final.
- Verificações de `11/02`, comparação byte a byte e compilação rodam sempre. `11/03` aparece sempre em falha; com `relatorio_verificacao` ligado entra no bloco de verificação; desligado, permanece mensagem de erro/parada obrigatória.
- `relatorio_etapas` mantém a instrução de auditoria atual e o acréscimo de `-Dshow_archetype_post_generate_log=true` quando ligado.

### D4 — Bloco destacado de confirmação mínima

- Aparece em todo ciclo concluído com sucesso quando `relatorio_final_resumo` estiver desligado.
- Formato reaproveita o padrão destacado (`---` + blockquote `> ## ✅ MÓDULO GERADO COM SUCESSO`), com quatro campos fixos: Entidade, Pacote (pacote completo da entidade), Aplicação e Destino.
- Decisão do usuário para Destino: exibir o `destino_validado` da marcação `PASTA DE DESTINO` (o mesmo valor de `outputDirectory`), inclusive em `domain-child`, onde é o caminho do sandbox; o sandbox/report detalhado do filho continua no bloco de domínio-filho.
- Com `relatorio_final_resumo=true` o bloco não é duplicado; em falha não aparece.
- No texto do procedimento, usar placeholders (ex.: `<destino_validado>`, `<artifactId>`) e não copiar caminho absoluto de usuário (protege `DestinationContractTest` 5.1).

### D5 — Avisos condicionados aos blocos

Decisão do usuário: os avisos de proveniência/descartadas ficam somente dentro dos respectivos blocos.

- `04/02`: o aviso de default `MyEntity` aparece dentro de `relatorio_pre_execucao_proveniencia`.
- `08/02`: a nota/aviso de rejeição pela regex aparece dentro de `relatorio_pre_execucao_proveniencia`; reescrever a frase de "nunca há fallback silencioso" para não contradizer switches desligados (explicitar que a exigência se aplica ao bloco ligado).
- `04/01`: flag inexistente no contrato é ignorada e registrada em `10/02`, exibida conforme `relatorio_pre_execucao_fontes_descartadas`.
- `07/01`, `07/03`, `07/04`, `07/05`, `07/06` e `07/08`: manter o registro de notas e avisos condicionado ao bloco de proveniência (inclusive os avisos de enum e de import); preservar `Não omita` e `contract_nested_type_definitions` em `10/01`.
- O aviso de chaves com aparência de segredo antes de gravar o contrato continua incondicional.

### D6 — Testes e documentação

- Criar suíte de contrato dos switches (ex.: `ReportDisplaySwitchContractTest.groovy`) e registrá-la no runner; a suíte verifica: catálogo com 29 flags e nenhum `relatorio_*`; regras de leitura/precedência no `01/01`; condicionamento dos donos; bloco mínimo; ausência de vazamento; preservação das frases fixadas pelos testes existentes; ausência de caminho absoluto de usuário no texto.
- Atualizar `ProcedureContractTest.groovy` (`nonFlagTerms`) e, se necessário, os testes de README (`ReadmeConsistencyTest`, `PromptAuditSwitchContractTest`).
- Atualizar `README.md` no trecho-modelo do prompt inicial e na documentação do bloco `RELATÓRIOS DE SAÍDA` (padrão `false`, sem alterar o tópico de 19 linhas de opções e sem contagens de testes).
- Manter `PromptAudit*` sem termos de harness/segredo na instrução.
- Rebuild e reinstalação via `mvn clean install`; verificar selos/manifesto e, opcionalmente, `-Deda.verify.installed.jar=true`.

## Risks / Trade-offs

- **Comportamento de LLM não é determinístico** → testes de contrato verificam texto e regras; critérios de exibição dependem de o agente seguir o procedimento. Mitigação: redação explícita por switch, cenários na spec e casos de composição documentados.
- **Avisos suprimidos com blocos desligados** → aceito por decisão do usuário; `MyEntity` default, regex e flag inexistente só aparecem nos blocos. Mitigação: documentar no procedimento e nos testes; manter paradas, falhas e aviso de segredo incondicionais.
- **Quebra de testes por frases fixadas ou allowlist** → mitigação: preservar frases marcadas, atualizar `nonFlagTerms` e rodar as suítes de contrato existentes.
- **Caminho absoluto de usuário no exemplo do bloco mínimo** → mitigação: usar placeholders no procedimento; exemplo concreto só em documentação fora do procedimento empacotado.
- **Colisão de nome `relatorio_final` com token de pipeline** → já está em `nonFlagTerms`; não há conflito de valor, mas exigir cuidado na redação para distinguir o switch do estado de entrega.
- **Harness/AGENTS.md global** pode acrescentar bullets/lista de arquivos fora do JAR; a garantia de "única saída textual" cobre apenas o que o procedimento controla.
- **Destino do spec em `domain-child` aponta para o sandbox** → escolha explícita do usuário; o bloco de domínio-filho continua detalhando sandbox e alvos copiados.

## Migration Plan

- Não há migração de dados nem alteração de catálogo. A mudança é apenas no texto do procedimento, testes e README.
- Rollback: reverter as alterações e reinstalar o JAR anterior com `mvn clean install`.
- Validação: `mvn clean test` (suítes de contrato + runner) e `mvn clean install`; conferir a cópia instalada do JAR e os 54 arquivos selados.
