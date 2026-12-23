# Bug Fix: Nomes dos switches de relatório agora descrevem o conteúdo exibido

- **Slug**: nomes-dos-switches-de-relatorio
- **Fixed**: 2026-12-23
- **Assessment**: ./assessment.md
- **Status**: applied

## Summary

Os 17 switches de relatório foram renomeados de forma limpa (sem aliases), e o README, o procedimento canônico, os prompts donos, a instrução de auditoria, a spec ativa e os testes de contrato passaram a descrever o conteúdo exibido em vez da fase do fluxo. A mecânica de leitura, precedência, independência da auditoria, catálogo Maven de 29 flags e comportamento de geração/verificação/compilação permaneceu inalterada.

## Changes

| File | Change | Notes |
|------|--------|-------|
| `src/main/resources/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md` | modified | Título da §6, 17 nomes novos, uma linha de descrição por switch, bloco mínimo ligado ao novo resumo |
| `src/main/resources/llm-maven-flags-inference/06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md` | modified | Renomeação do switch de coordenadas |
| `src/main/resources/llm-maven-flags-inference/06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md` | modified | Renomeação do switch de destino |
| `src/main/resources/llm-maven-flags-inference/10-relato-do-contrato/01-relatar-proveniencia.md` | modified | Renomeação do switch de proveniência e do resumo |
| `src/main/resources/llm-maven-flags-inference/10-relato-do-contrato/02-relatar-fontes-descartadas.md` | modified | Renomeação do switch de descartadas e do resumo |
| `src/main/resources/llm-maven-flags-inference/11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md` | modified | Renomeação dos cinco switches de verificação; cláusula de bloco vazio no `domain-root` |
| `src/main/resources/llm-maven-flags-inference/11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md` | modified | Renomeação do macrogrupo de verificação |
| `src/main/resources/llm-maven-flags-inference/11-execucao-e-relatorio-final/04-classificar-entregaveis.md` | modified | Renomeação do switch de resumo |
| `src/main/resources/llm-maven-flags-inference/11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` | modified | Renomeação dos quatro switches de resultado; token de entrega `relatorio_final` preservado |
| `src/main/resources/llm-maven-flags-inference/05-gerenciamento-de-modulos/04-verificar-sandbox.md` | modified | Renomeação do switch de detalhes do domínio-filho |
| `src/main/resources/llm-maven-flags-inference/04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md` | modified | Renomeação do switch de propostas descartadas |
| `src/main/resources/llm-maven-flags-inference/04-classificacao-e-identidade-do-contrato/02-resolver-nome-da-entidade.md` | modified | Renomeação do switch de proveniência |
| `src/main/resources/llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/01-extrair-atributos.md` | modified | Renomeação do switch de proveniência |
| `src/main/resources/llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/03-serializar-atributos.md` | modified | Renomeação do switch de proveniência |
| `src/main/resources/llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/04-resolver-tipos.md` | modified | Renomeação do switch de proveniência |
| `src/main/resources/llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/05-resolver-enums.md` | modified | Renomeação do switch de proveniência |
| `src/main/resources/llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/06-resolver-imports.md` | modified | Renomeação do switch de proveniência |
| `src/main/resources/llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/08-serializar-tipos-em-flags.md` | modified | Renomeação do switch de proveniência |
| `src/main/resources/llm-maven-flags-inference/08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md` | modified | Renomeação do switch de proveniência |
| `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md` | modified | Auditoria renomeada; acréscimo automático de `-Dshow_archetype_post_generate_log=true` preservado |
| `README.md` | modified | Nova seção de relatórios com bloco-modelo, tabela rápida, 3 macros, 14 grupos funcionais, regras, bloco mínimo, mensagens não suprimidas e cenário manual ampliado; ocorrências antigas atualizadas |
| `openspec/specs/report-display-switches/spec.md` | modified | 17 nomes novos e redação sem "novos switches" |
| `src/test/archetype-post-generate/ReportDisplaySwitchContractTest.groovy` | modified | Lista canônica nova, asserções de texto/bloco/README, matriz de ativação, não vazamento e independência da auditoria |
| `src/test/archetype-post-generate/ProcedureContractTest.groovy` | modified | `nonFlagTerms` atualizado; `relatorio_final` mantido como token de estado e os 17 nomes novos adicionados |
| `src/test/archetype-post-generate/PromptAuditSwitchContractTest.groovy` | modified | Nome novo da auditoria e ausência do antigo no README |
| `src/test/archetype-post-generate/PromptAuditProcedureContractTest.groovy` | modified | Nome novo na instrução, ausência do antigo e checagens do prompt empacotado |
| `src/test/archetype-post-generate/ReportSwitchNamingContractTest.groovy` | added | Título, bloco com 17 chaves, nomes canônicos, prefixos, snake_case, descrições, ausência de nomes antigos e catálogo de 29 flags |
| `src/test/archetype-post-generate/ReportSwitchActivationMatrixContractTest.groovy` | added | Dono e frase condicional dos 13 sub-blocos, conteúdo preservado, verificações obrigatórias, falha sempre visível, auditoria e domínio-filho |
| `src/test/archetype-post-generate/ReportSwitchReadmeDocumentationContractTest.groovy` | added | Documentação granular, quatro tópicos fixos, tabela rápida, bloco-modelo, regras e cenário manual |
| `src/test/groovy/run-archetype-post-generate-tests.groovy` | modified | Registro das três novas suítes |

Artefatos gerados pelo build (não versionados como fonte): `target/classes/` com 48 Markdown selados, `target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv` e o JAR instalado em `~/.m2/repository/com/eda-archetype/eda-archetype/0.0.1-SNAPSHOT/`.

## Diff Highlights

```text
RELATÓRIOS OPCIONAIS DE DIAGNÓSTICO E RESULTADO DA GERAÇÃO DO ARCHETYPE (ausente = false)

# Macrogrupos agregadores (ligam por padrão todos os sub-relatórios da família)
relatorio_pre_geracao: false
relatorio_verificacao_pos_geracao: false
relatorio_resultado_da_geracao: false

# Auditoria independente dos macrogrupos
relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: false
```

```text
- `relatorio_pre_geracao` — macrogrupo que liga por padrão os quatro relatórios de pré-geração.
- `relatorio_verificacao_pos_geracao` — macrogrupo que liga por padrão os cinco relatórios de verificação pós-geração.
- `relatorio_resultado_da_geracao` — macrogrupo que liga por padrão os quatro relatórios de resultado da geração.
...
```

## Tests Added or Updated

- `ReportDisplaySwitchContractTest.groovy` — atualizado para os 17 nomes novos, título/bloco novos do README, matriz completa dos 13 sub-blocos, ausência de vazamento entre famílias, bloco mínimo ausente em falha e independência da auditoria.
- `ProcedureContractTest.groovy` — `nonFlagTerms` mantém `relatorio_final` (token de entrega/estado), remove os 16 nomes antigos restantes e inclui os 17 nomes novos.
- `PromptAuditSwitchContractTest.groovy` — fixa o nome novo da auditoria fora do catálogo Maven, o acréscimo automático do log e o README com padrão desligado.
- `PromptAuditProcedureContractTest.groovy` — fixa o nome novo na instrução e a ausência do antigo; preserva as checagens do prompt empacotado e selo.
- `ReportSwitchNamingContractTest.groovy` — novo; trava a nomenclatura, o bloco-modelo, descrições, prefixos, snake_case, ausência de nomes antigos nos ativos e catálogo de 29 flags.
- `ReportSwitchActivationMatrixContractTest.groovy` — novo; trava dono/frase de cada sub-bloco, conteúdo principal, obrigatoriedade das verificações/classificação/derivação, falha sempre visível, bloco mínimo, auditoria independente e `domain-child`/`domain-root`.
- `ReportSwitchReadmeDocumentationContractTest.groovy` — novo; trava os 3 macrogrupos, os 14 grupos funcionais, os quatro tópicos numerados, a tabela rápida, o bloco-modelo, as regras e o cenário manual.
- `run-archetype-post-generate-tests.groovy` — registra as três novas suítes.

## Local Verification

- Commands run: `mvn clean test -B` → **BUILD SUCCESS**, 57/57 suítes passaram, 0 falhas.
- Commands run: `mvn clean install -B` → **BUILD SUCCESS**, 57/57 suítes passaram, fixtures de integração passaram e o JAR atualizado foi instalado no repositório local.
- Manual checks:
  - varredura de nomes antigos nos ativos (`README.md`, `src/main/resources`, `openspec/specs`): única ocorrência legítima é `**Entrega**: \`relatorio_final\`` em `05-emitir-relatorio-final.md:3`;
  - catálogo Maven: 29 flags, 0 chaves `relatorio_*`;
  - `target/classes`: 48 Markdown selados, manifesto regenerado;
  - `target/classes` e JAR instalado: prompt de entrada com o nome novo da auditoria, sem o antigo, e última linha de selo presente.

## Deviations from Assessment

- **Contagem de grupos documentados** (questão aberta do assessment): o README documenta o grupo de macrogrupos agregadores em um bloco com os quatro tópicos e 14 grupos funcionais (13 sub-blocos + auditoria), totalizando 15 blocos e cobrindo as 17 chaves; os testes separam "14 grupos funcionais" de "bloco dos 3 macrogrupos".
- **Literal de abertura** (questão aberta): a abertura e o cabeçalho do bloco contêm `ausente = false` e também `Ausência de chave vale \`false\``, satisfazendo as duas redações.
- **Token `relatorio_final`** (questão aberta): preservado como token de entrega/estado em `11/05:3` e em `ProcedureContractTest.nonFlagTerms`; a varredura de nomes antigos usa limite de token completo, então `relatorio_verificacao` não colide com os novos `relatorio_verificacao_pos_geracao*`.
- **Históricos** (questão aberta): `openspec/changes/archive/`, `openspec/explore/2026-12-22-...`, `specs/037-...`, `specs/039-...` e `specs/017-...` foram preservados sem reescrita; a guarda de nomes antigos limita-se aos arquivos ativos.
- **Acréscimo em `11/02`**: incluída a cláusula de que o bloco de verificação do domínio-filho fica vazio no `domain-root`, exigida pelo critério de aceite de blocos vazios no `domain-root`; é a única alteração de conteúdo além de renomeação/documentação.
- **README fora da seção de relatórios**: atualizadas as ocorrências antigas em `:1625`, `:1629`, `:2535`, `:2622`, `:2737`, `:2800` e no cenário manual, exigidas pela aceitação de ausência de nomes antigos em arquivos ativos.
- **Testes de README/destino/catálogo**: `ReadmeConsistencyTest`, `DestinationContractTest` e `CatalogSyncContractTest` não precisaram de alteração porque não fixavam os nomes antigos; as contagens publicadas foram preservadas.

## Follow-ups

- Executar `mvn -B test -Deda.verify.installed.jar=true` quando se quiser o modo opt-in de verificação do JAR instalado (o JAR já foi reinstalado e foi conferido manualmente).
- Os documentos históricos em `specs/037-...`, `specs/039-...`, `specs/017-...`, `openspec/explore/` e `openspec/changes/archive/` continuam citando os nomes antigos por desenho; migrá-los, se desejado, é uma mudança documental separada.
