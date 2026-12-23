# Bug Assessment: Nomes dos switches de relatório não descrevem o conteúdo exibido (interface operador-procedimento)

- **Slug**: nomes-dos-switches-de-relatorio
- **Created**: 2026-12-23
- **Source**: pasted text (relatório rico do operador, em português; sem URL)
- **Verdict**: valid
- **Severity**: medium (impacto alto de usabilidade; risco técnico baixo; sem risco de execução, dados ou build)

> **Nota de escopo**: o defeito é de **contrato e documentação** da interface operador-procedimento. A mecânica de leitura dos switches está correta; nenhuma mudança é necessária em geração, verificação, compilação ou catálogo Maven. A renomeação é limpa, sem aliases e sem compatibilidade com os nomes antigos (decisão do relato: switches ainda não validados em uso real).

## Report (verbatim or summarized)

Trechos centrais do relato:

> "Os nomes atuais descrevem fase do fluxo (`pre_execucao`, `verificacao`, `final`) ou usam termo genérico (`etapas`). Os nomes não descrevem o conteúdo que o relatório exibe. O título `Relatórios de saída (opcional)` descreve formato, não objeto. O objeto correto é: relatórios opcionais de diagnóstico e resultado do ciclo de geração do archetype."

> "O switch é a única pista que o operador tem no prompt inicial. Todos os switches nascem desligados. Nome ruim causa três falhas silenciosas: o operador não entende o que está ligando; o operador escolhe o relatório errado; o operador ignora o relatório e perde a visibilidade. Não há erro de execução para denunciar a escolha errada."

> "Título e abertura contradizem o conteúdo: a abertura diz que os relatórios aparecem 'depois da conclusão e entrega do archetype gerado'; porém os relatórios de pré-geração aparecem antes de executar o `mvn archetype:generate`."

> "Contrato fossilizado: os testes atuais fixam exatamente os nomes atuais; o defeito está codificado como se fosse requisito."

Decisões de escopo declaradas no relato:

- Renomeação limpa dos 17 switches, sem aliases e sem compatibilidade com nomes antigos.
- Nenhum switch vira flag Maven; catálogo permanece com 29 flags.
- Tokens de entrega/estado do procedimento (`relatorio_final`, `fontes_descartadas`, `proveniencia`, `sandbox_e_verificacao`) não são renomeados.
- Arquivos históricos arquivados não são reescritos.
- `README.md` passa a ser a referência completa e granular dos grupos de flags, com quatro tópicos numerados por grupo.
- Spec ativa `openspec/specs/report-display-switches/spec.md` é atualizada.

Nomes propostos (tabela completa em **Proposed Remediation**): 3 macrogrupos agregadores, 13 sub-blocos e 1 switch de auditoria independente (`relatorio_auditoria_da_trilha_dos_prompts_de_inferencia`). O relato também propõe 3 novas suítes de contrato e a ampliação de `ReportDisplaySwitchContractTest`.

## Symptom

O operador só enxerga os nomes dos switches no prompt inicial (todos desligados por padrão) e não consegue inferir o conteúdo de cada relatório sem ler o procedimento interno. Além disso, o título/cabeçalho e a abertura do README descrevem formato e momento ("depois da conclusão e entrega") em vez do objeto, e contradizem os relatórios de pré-geração, que aparecem antes do `mvn archetype:generate`. Como não há erro de execução para escolha errada, o operador escolhe o relatório errado ou deixa de ligar relatórios por não entender o que fazem.

Esperado: título, abertura e os 17 nomes descrevem o conteúdo exibido; o README documenta cada grupo de forma granular (o que é, onde aparece, para que serve, como funciona), mantendo o bloco copiável e as regras de leitura/precedência.

## Reproduction

Defeito de texto/contrato — reproduzível por inspeção (não há falha de runtime):

1. Abrir `README.md:2815-2857`:
   - título `### Relatórios de saída (opcional)`;
   - cabeçalho do bloco `RELATÓRIOS DE SAÍDA (opcional; ausente = false)`;
   - linha `2827`: *"Representam relatorios que sera exibidos depois da conclusao e entrega do arquetype gerado."*;
   - bloco-modelo `2825-2853` com os 17 nomes antigos (`relatorio_pre_execucao`, `relatorio_verificacao`, `relatorio_final`, `relatorio_etapas` e 13 sub-blocos).
2. Contrastar com os prompts donos:
   - `06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md:21-28` exibe o destino **antes de executar** (contradiz a abertura do README);
   - `06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md:35-45`: `relatorio_pre_execucao_identidade` exibe 7 coordenadas do módulo;
   - `10-relato-do-contrato/01-relatar-proveniencia.md:11,60,102`: `relatorio_pre_execucao_proveniencia` exibe tabela de proveniência e avisos condicionais;
   - `10-relato-do-contrato/02-relatar-fontes-descartadas.md:11,37`: `relatorio_pre_execucao_fontes_descartadas` exibe propostas descartadas;
   - `11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md:13,27,53,65,80,84`: `relatorio_verificacao_modulo` exibe caminho absoluto do módulo e confirmação do `pom.xml`; `relatorio_verificacao_contrato` exibe cópia byte a byte; `relatorio_verificacao_compilacao` exibe `mvn clean compile` e onde compilou; `relatorio_verificacao_dominio_filho` exibe `mvn -q test-compile` no pai e integridade do pai;
   - `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md:11,27,38,68`: `relatorio_final_tokens` exibe tabela estimada; `relatorio_final_economia` exibe arquivos gerados e estimativa de tokens economizados em boilerplate; `relatorio_final_resumo` exibe resumo consolidado; `relatorio_final_dominio_filho` exibe detalhes do domínio-filho.
3. Ler `src/main/resources/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md:172-217`:
   - §6 tem regras de leitura, última ocorrência, precedência e independência da auditoria;
   - lista os 17 nomes antigos, mas **não** traz descrição do conteúdo de cada switch;
   - o bloco de confirmação mínima referencia `relatorio_final_resumo` (`:202,216`).
4. Ler `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md:5-54`:
   - `relatorio_etapas` controla selos (`SELO <seal>`), registro `~/.eda-archetype/prompt-audit/last-run.txt`, tabela única com 54 itens (43 obrigatórios), comando Maven mascarado, código de saída, log do pós-processamento, `-Dshow_archetype_post_generate_log=true` e verificador.
5. Conferir os testes que fossilizam os nomes antigos:
   - `src/test/archetype-post-generate/ReportDisplaySwitchContractTest.groovy:18-27` (lista canônica dos 17 nomes antigos), `:38-40`, `:46-50`, `:85-89`, `:99-249`;
   - `src/test/archetype-post-generate/PromptAuditSwitchContractTest.groovy:23,29,54-57`;
   - `src/test/archetype-post-generate/PromptAuditProcedureContractTest.groovy:12,69`;
   - `src/test/archetype-post-generate/ProcedureContractTest.groovy:164-187` (`nonFlagTerms`).
6. Conferir o catálogo: `src/main/resources/META-INF/maven/archetype_metadata_required_properties/*.xml` tem 29 `requiredProperty`; `target/classes/META-INF/maven/archetype-metadata.xml` tem 29 chaves e 0 `relatorio_*`.

Nenhum passo depende de execução do `mvn archetype:generate`; a falha é silenciosa por natureza.

## Suspected Code Paths

Não há código executável causando o defeito; o "código" é o contrato em Markdown, a documentação e os testes:

- `README.md:2815-2857` — título, cabeçalho, abertura contraditória (`:2827`), bloco-modelo copiável com os 17 nomes antigos e ausência da documentação granular por grupo.
- `README.md:1614-1632` — seção de auditoria cita `relatorio_etapas` (`:1625,1629`).
- `README.md:2535,2622` — prompt do Sanity Check cita `relatorio_etapas`.
- `README.md:2737,2800` — exemplos de prompt Tipo 1 e Tipo 2 citam `relatorio_etapas`.
- `README.md:2914-2971` — cenário manual "Teste do relatório de etapas (`relatorio_etapas`)" e anchor `...cenario-g-relatorio-de-etapas`.
- `src/main/resources/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md:172-217` — definição canônica dos switches; título `## 6. Switches dos blocos de saída`; nomes antigos e ausência de descrição por switch.
- `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md:5,7,38` — instrução da auditoria com o nome antigo `relatorio_etapas`.
- Prompts donos (18 arquivos; referências aos nomes antigos):
  - `06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md:35`
  - `06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md:21`
  - `10-relato-do-contrato/01-relatar-proveniencia.md:11,15,60,102`
  - `10-relato-do-contrato/02-relatar-fontes-descartadas.md:11,37`
  - `11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md:13,27,53,65,80,84`
  - `11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md:13,14`
  - `11-execucao-e-relatorio-final/04-classificar-entregaveis.md:11,33`
  - `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md:11,27,38,68,83,97` (o token de entrega da linha `:3` **não** é switch)
  - `05-gerenciamento-de-modulos/04-verificar-sandbox.md:14,31`
  - `04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md:42`
  - `04-classificacao-e-identidade-do-contrato/02-resolver-nome-da-entidade.md:34,37`
  - `07-atributos-e-tipos-do-contrato/01-extrair-atributos.md:67`
  - `07-atributos-e-tipos-do-contrato/03-serializar-atributos.md:30`
  - `07-atributos-e-tipos-do-contrato/04-resolver-tipos.md:15,57,81`
  - `07-atributos-e-tipos-do-contrato/05-resolver-enums.md:17,48`
  - `07-atributos-e-tipos-do-contrato/06-resolver-imports.md:15`
  - `07-atributos-e-tipos-do-contrato/08-serializar-tipos-em-flags.md:27,28`
  - `08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md:16`
- `openspec/specs/report-display-switches/spec.md:10,40,61,81,104,131,147,158,169-177,181,189` — spec ativa fixa os nomes antigos e a redação "novos switches".
- `src/test/archetype-post-generate/ReportDisplaySwitchContractTest.groovy:18-27,38-40,46-50,72,85-89,99-249` — contrato fossilizado dos 17 nomes antigos, título antigo e bloco antigo do README.
- `src/test/archetype-post-generate/ProcedureContractTest.groovy:164-187,188-199` — `nonFlagTerms` inclui 17 nomes antigos (incluindo `relatorio_final` como token de estado) e valida todo termo `flag_like` do procedimento.
- `src/test/archetype-post-generate/PromptAuditSwitchContractTest.groovy:23,29,54-57` — exige `relatorio_etapas` na instrução e no README.
- `src/test/archetype-post-generate/PromptAuditProcedureContractTest.groovy:12,69` — exige `relatorio_etapas` na instrução.
- `src/test/groovy/run-archetype-post-generate-tests.groovy:15-82` — registro das suítes; as três novas suítes precisam entrar aqui.
- `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy:51-76,127-130,352-354` — anti-drift do README (contagens publicadas e proibição de contagens de testes hard-coded); a reescrita não pode quebrá-las.
- `pom.xml:155-164` — `archetype-prompt-audit-stamper` na fase `process-resources` regenera selos e manifesto em `target/classes`.
- `src/main/resources/META-INF/maven/archetype_metadata_required_properties/*.xml` — 29 flags; nenhuma `relatorio_*`; não deve ser alterado.

Ocorrências antigas em arquivos históricos (fora do escopo de reescrita): `openspec/changes/archive/2026-12-22-granularizacao-com-switches-relatorios-finais/`, `openspec/explore/2026-12-22-granularizacao-com-switches-relatorios-finais.md`, `specs/037-auditoria-das-03-fases-de-processamento/`, `specs/039-opcao-de-questions-via-agente-nas/spec.md`, `specs/017-recompose-procedure-files/contracts/prompt-interface.md`.

## Root Cause Hypothesis

Os switches foram nomeados pela **fase do fluxo** (`pre_execucao`, `verificacao`, `final`) ou por termo genérico (`etapas`), e o README foi escrito em torno do formato/momento do bloco, não do conteúdo de cada relatório. A granularização recente (change arquivada `2026-12-22-granularizacao-com-switches-relatorios-finais`) criou 17 switches com todos os defaults desligados, mas o contrato de nomes foi congelado pelos testes (`ReportDisplaySwitchContractTest`, `PromptAuditSwitchContractTest`, `ProcedureContractTest`) sem uma regra de nomenclatura pelo conteúdo. Agravantes confirmados: a abertura do README afirma exibição apenas "depois da conclusão e entrega", enquanto quatro relatórios de pré-geração aparecem antes de executar o Maven; e o título/cabeçalho não dizem que se trata de diagnóstico e resultado da geração do archetype.

Não há causa em runtime: a leitura de valores, a precedência macrogrupo/sub-bloco, a independência da auditoria e a exibição condicionada já estão implementadas nos prompts (verificado em `01-validar-a-entrada.md` §6 e nos donos). O defeito é de **descoberta e compreensão** da interface operador-procedimento, amplificado por testes que tratam os nomes atuais como requisito.

Confiança: **alta**. Evidências textuais e de teste confirmadas por leitura direta; catálogo confirmado com 29 flags e 0 `relatorio_*`.

## Proposed Remediation

**Preferred**: adotar integralmente a renomeação limpa e a reescrita documental do relato, ponta a ponta, sem tocar na mecânica de exibição.

### 1. Nomes canônicos (17 switches, sem aliases)

| Grupo | Nome atual | Nome novo |
|---|---|---|
| Macrogrupo | `relatorio_pre_execucao` | `relatorio_pre_geracao` |
| Macrogrupo | `relatorio_verificacao` | `relatorio_verificacao_pos_geracao` |
| Macrogrupo | `relatorio_final` | `relatorio_resultado_da_geracao` |
| Auditoria (independente) | `relatorio_etapas` | `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia` |
| Pré-geração | `relatorio_pre_execucao_identidade` | `relatorio_pre_geracao_coordenadas_do_modulo` |
| Pré-geração | `relatorio_pre_execucao_destino` | `relatorio_pre_geracao_destino_absoluto_validado` |
| Pré-geração | `relatorio_pre_execucao_proveniencia` | `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` |
| Pré-geração | `relatorio_pre_execucao_fontes_descartadas` | `relatorio_pre_geracao_propostas_de_flags_descartadas` |
| Verificação pós-geração | `relatorio_verificacao_modulo` | `relatorio_verificacao_pos_geracao_caminho_absoluto_e_pom_do_modulo` |
| Verificação pós-geração | `relatorio_verificacao_package` | `relatorio_verificacao_pos_geracao_package_da_entidade_gerada` |
| Verificação pós-geração | `relatorio_verificacao_contrato` | `relatorio_verificacao_pos_geracao_copia_byte_a_byte_do_contrato` |
| Verificação pós-geração | `relatorio_verificacao_compilacao` | `relatorio_verificacao_pos_geracao_resultado_da_compilacao_maven` |
| Verificação pós-geração | `relatorio_verificacao_dominio_filho` | `relatorio_verificacao_pos_geracao_dominio_filho_no_projeto_pai` |
| Resultado da geração | `relatorio_final_tokens` | `relatorio_resultado_da_geracao_consumo_de_tokens_por_fase` |
| Resultado da geração | `relatorio_final_economia` | `relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate` |
| Resultado da geração | `relatorio_final_resumo` | `relatorio_resultado_da_geracao_resumo_geral_do_ciclo` |
| Resultado da geração | `relatorio_final_dominio_filho` | `relatorio_resultado_da_geracao_detalhes_do_dominio_filho` |

Regras preservadas: prefixo `relatorio_`; 3 macrogrupos como default dos seus sub-blocos; sub-bloco explícito vence macrogrupo; ausência = `false`; ligam `true`/`on`/`sim`; desligam `false`/`off`/`nao`/vazio/inválido; chave repetida usa a última; auditoria independente; nenhum switch no catálogo Maven.

### 2. Procedimento e prompts donos

- `01-validar-a-entrada.md` §6: renomear o título para `Switches dos relatórios opcionais do ciclo de geração`; substituir os 17 nomes; manter regras, valores, última ocorrência, precedência e independência; acrescentar descrição de uma linha por switch com o conteúdo exibido; atualizar o bloco mínimo para o novo nome de resumo.
- Renomear apenas referências de switch nos 18 prompts donos listados em **Suspected Code Paths**; **não** tocar nos tokens de entrega/estado (`relatorio_final` em `11/05:3`, `fontes_descartadas`, `proveniencia`, `sandbox_e_verificacao`).
- `audit-instruction.md`: trocar `relatorio_etapas` pelo novo nome; manter o acréscimo automático de `-Dshow_archetype_post_generate_log=true` e o fluxo inalterado quando desligado.

### 3. README

Reescrever a seção de relatórios conforme o relato: novo título `### Relatórios opcionais de diagnóstico e resultado da geração do archetype (prompt inicial)`, novo cabeçalho do bloco-modelo, abertura correta (exibição durante e após o ciclo), bloco copiável com 17 chaves em `false`, regras de leitura/precedência, tabela de referência rápida com as 17 chaves, macrogrupos agregadores, 4 grupos de pré-geração, 5 de verificação pós-geração, 4 de resultado, grupo de auditoria, bloco de confirmação mínima, mensagens nunca suprimidas e cenário manual ampliado (todos desligados, cada família isolada, sub-bloco `false` vencendo macrogrupo `true`, auditoria ligada/desligada, falha de compilação, `domain-child`). Cada grupo funcional documentado com os quatro tópicos numerados fixos (`1. O que é:`, `2. Onde é exibido:`, `3. Para que serve:`, `4. Como funciona:`), sem repetir conteúdo entre grupos; conteúdo completo fica no dono e o resumo aponta para o dono.

Atualizar também as ocorrências do nome antigo da auditoria fora da seção de relatórios: `README.md:1625,1629` (documentação da auditoria), `:2535,2622` (prompt do Sanity Check), `:2737,2800` (exemplos Tipo 1/Tipo 2) e `:2914-2971` (cenário manual). O anchor `...cenario-g-relatorio-de-etapas` não tem links de entrada no repositório; pode ser renomeado ou preservado, desde que o texto visível use o nome novo.

### 4. Spec ativa

Atualizar `openspec/specs/report-display-switches/spec.md` com os 17 nomes novos, a redação sem "novos switches" e o novo nome de resumo no bloco de confirmação mínima. Não reescrever `openspec/changes/archive/` nem documentos históricos de `specs/` e `openspec/explore/`.

### 5. Testes

- Atualizar `ReportDisplaySwitchContractTest.groovy` (lista nova de 17 nomes, título e bloco novos do README, asserções de texto, precedência, independência da auditoria, bloco mínimo, matriz completa ligado/desligado dos 13 sub-blocos, ausência de vazamento entre famílias, bloco mínimo ausente em falha).
- Atualizar `ProcedureContractTest.groovy`: manter `relatorio_final` em `nonFlagTerms` como token de entrega/estado, remover os 16 nomes antigos que deixam de existir e acrescentar os 17 nomes novos. **Não** substituir `relatorio_final` como se fosse só switch (ver riscos).
- Atualizar `PromptAuditSwitchContractTest.groovy` e `PromptAuditProcedureContractTest.groovy` para o novo nome da auditoria; manter a checagem de que não entra no catálogo Maven e de que o prompt empacotado usa o nome novo.
- Criar e registrar no runner `ReportSwitchNamingContractTest.groovy` (título, bloco com exatamente 17 chaves `: false`, lista canônica, prefixos dos 3 macrogrupos, 13 sub-blocos nas famílias certas, snake_case sem acentos, descrição não vazia por chave, abertura com prompt inicial e ausência = false, proibição de "depois da conclusão e entrega", ausência de nomes antigos em README/01/01/prompts donos/audit-instruction, catálogo com 29 flags e sem `relatorio_*`, seção 6 do 01/01 com os 17 nomes e uma linha de descrição por switch).
- Criar e registrar `ReportSwitchActivationMatrixContractTest.groovy` (cada sub-bloco tem arquivo dono com a frase `somente quando o switch \`<nome>\` estiver ligado`; conteúdo principal preservado; verificações/compilação/classificação/derivação/materialização seguem obrigatórias com switch desligado; falha em `11/03` sempre exibe comando e erro; bloco mínimo de sucesso depende do novo nome de resumo; auditoria independente, acrescenta `-Dshow_archetype_post_generate_log=true` quando ligada e mantém fluxo sem registro quando desligada; `domain-child` só aparece nos switches próprios e `domain-root` mantém blocos vazios; cenário manual do README usa nome novo).
- Criar e registrar `ReportSwitchReadmeDocumentationContractTest.groovy` (3 macrogrupos, 13 subgrupos e auditoria documentados; quatro tópicos numerados com rótulos fixos e texto não vazio/curto por grupo funcional; cada chave em exatamente um grupo; tabela rápida com 17 chaves; bloco-modelo com 17 chaves na ordem canônica; abertura com prompt inicial e ausente = false; proibição de frase contraditória; regras de leitura/precedência/independência/sem flag Maven; cenário manual cobrindo todos os itens do relato).
- `ReadmeConsistencyTest`, `DestinationContractTest` e `CatalogSyncContractTest` não contêm nomes antigos hoje; só ajustar asserções literais se a reescrita do README mudar contagens ou títulos por eles fixados. Preservar as contagens publicadas (29 flags, 42 entidades, 72 fragmentos, 13 filesets, 87 templates, 54 arquivos, distribuição 2/6/2/3/4/3/10/4/2/2/5/6/5) e não introduzir contagem hard-coded de suítes/checks/fixtures.

**Alternatives**:
- Manter os nomes atuais e apenas melhorar a documentação do README: menor churn, mas não resolve a descoberta no prompt inicial (única pista do operador) e mantém os falsos amigos e a colisão com o token `relatorio_etapas`/`relatorio_final`.
- Criar aliases/aceitar nomes antigos e novos: evita quebra de prompts existentes, mas contraria a decisão explícita de evitar dois vocabulários e aumenta a superfície de testes; rejeitada pelo relato.

**Files likely to change**:
- `src/main/resources/llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md`
- `src/main/resources/llm-maven-flags-inference/06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md`
- `src/main/resources/llm-maven-flags-inference/06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md`
- `src/main/resources/llm-maven-flags-inference/10-relato-do-contrato/01-relatar-proveniencia.md`
- `src/main/resources/llm-maven-flags-inference/10-relato-do-contrato/02-relatar-fontes-descartadas.md`
- `src/main/resources/llm-maven-flags-inference/11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md`
- `src/main/resources/llm-maven-flags-inference/11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md`
- `src/main/resources/llm-maven-flags-inference/11-execucao-e-relatorio-final/04-classificar-entregaveis.md`
- `src/main/resources/llm-maven-flags-inference/11-execucao-e-relatorio-final/05-emitir-relatorio-final.md`
- `src/main/resources/llm-maven-flags-inference/05-gerenciamento-de-modulos/04-verificar-sandbox.md`
- `src/main/resources/llm-maven-flags-inference/04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md`
- `src/main/resources/llm-maven-flags-inference/04-classificacao-e-identidade-do-contrato/02-resolver-nome-da-entidade.md`
- `src/main/resources/llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/01-extrair-atributos.md`
- `src/main/resources/llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/03-serializar-atributos.md`
- `src/main/resources/llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/04-resolver-tipos.md`
- `src/main/resources/llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/05-resolver-enums.md`
- `src/main/resources/llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/06-resolver-imports.md`
- `src/main/resources/llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/08-serializar-tipos-em-flags.md`
- `src/main/resources/llm-maven-flags-inference/08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md`
- `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md`
- `README.md`
- `openspec/specs/report-display-switches/spec.md`
- `src/test/archetype-post-generate/ReportDisplaySwitchContractTest.groovy`
- `src/test/archetype-post-generate/ProcedureContractTest.groovy`
- `src/test/archetype-post-generate/PromptAuditSwitchContractTest.groovy`
- `src/test/archetype-post-generate/PromptAuditProcedureContractTest.groovy`
- `src/test/archetype-post-generate/ReportSwitchNamingContractTest.groovy` (novo)
- `src/test/archetype-post-generate/ReportSwitchActivationMatrixContractTest.groovy` (novo)
- `src/test/archetype-post-generate/ReportSwitchReadmeDocumentationContractTest.groovy` (novo)
- `src/test/groovy/run-archetype-post-generate-tests.groovy`

**Tests to add or update**:
- Contrato de nomes e ausência de nomes antigos nos arquivos ativos, com cuidado para não confundir o token de entrega `relatorio_final` com o switch antigo.
- Matriz ligado/desligado dos 13 sub-blocos, independência da auditoria e não vazamento entre famílias.
- Documentação granular do README com os quatro tópicos obrigatórios e bloco-modelo canônico.
- Preservação das verificações obrigatórias com switches desligados e exibição incondicional de falha em `11/03`.
- Regressão do catálogo: 29 flags, nenhuma `relatorio_*`.
- Verificação de que os selos e o manifesto em `target/classes` são regenerados pelo build.

## Risks & Considerations

- **`relatorio_final` é switch e token de entrega/estado.** O relato §6.1 diz "substituir os 17 nomes em `nonFlagTerms`", mas o §9 e a linha `11/05:3` (`**Entrega**: relatorio_final`) exigem preservar o token. Em `ProcedureContractTest`, manter `relatorio_final` em `nonFlagTerms`, remover os outros 16 nomes antigos e acrescentar os 17 nomes novos; a varredura de nomes antigos deve permitir `relatorio_final` no token de entrega.
- **Colisão de prefixo na varredura de nomes antigos.** `relatorio_verificacao` é prefixo de todos os novos `relatorio_verificacao_pos_geracao*`. A proibição de nomes antigos precisa comparar o nome completo (idealmente o token entre backticks ou limite de palavra), nunca `contains("relatorio_verificacao")`; caso contrário, os próprios nomes novos falham na guarda.
- **Ocorrências antigas no README fora da seção de relatórios.** Além de `2815-2857` e `2914-2971`, existem `relatorio_etapas` em `:1625,1629,2535,2622,2737,2800`. A aceitação "nenhum nome antigo em arquivos ativos" e o teste de nomes exigem atualizá-las; o relato §4.7 não as enumera todas.
- **Históricos não devem ser reescritos.** `openspec/changes/archive/2026-12-22-...`, `openspec/explore/...`, `specs/037-...`, `specs/039-...` e `specs/017-...` mantêm os nomes antigos por serem registro histórico; a varredura final e os testes devem excluí-los explicitamente. Confirmar se `specs/037` etc. são tratados como históricos (recomendado: sim).
- **Contagens e anti-drift do README.** `ReadmeConsistencyTest` valida contagens publicadas e proíbe números hard-coded de suítes/checks/fixtures; a nova seção não pode alterar o restante do README nem introduzir contagens desse tipo. `PromptTypeContractTest` e os cortes de `singlePrompt` dependem da posição relativa dos blocos 7/8 do prompt; inserir a seção no lugar atual preserva os cortes.
- **Consistência interna do relato a resolver antes da implementação:** (a) o número de grupos documentados oscila entre 14, 15 linhas na tabela §4.4 e 17 chaves; (b) o texto proposto da abertura diz "Ausência de chave vale `false`", enquanto os testes propostos exigem a literal "ausente = false" (que só aparece no cabeçalho do bloco). Alinhar os testes ao texto final ou ajustar a abertura para conter as duas expressões.
- **Bloco-modelo agrupa a auditoria sob `# Macrogrupos`.** A auditoria é independente e não agrega sub-relatórios; convém marcá-la em comentário próprio (ex.: `# Auditoria (independente)`) para não sugerir que ela segue a precedência dos macrogrupos. O teste deve continuar exigindo exatamente 17 chaves com `: false`.
- **Renomeação sem aliases é breaking change de prompt.** Prompts antigos com os nomes atuais não ligarão nada (silenciosamente, pois ausência = `false`). É a decisão explícita do relato ("switches ainda não validados em uso real"); registrar no release/README que os nomes antigos não são reconhecidos.
- **Selos e manifesto:** o stamper roda em `process-resources` (`pom.xml:155-164`), então `mvn clean test` regenera selos/manifesto em `target/classes`. Porém `test` não reinstala o JAR; se a validação incluir o JAR instalado (`-Deda.verify.installed.jar=true`), é necessário `mvn clean install` antes. A spec ativa fala em reinstalar o JAR.
- **Nomes longos** (até ~52 caracteres) aumentam pouco o prompt/README, sem impacto funcional; não foi encontrado limite de tamanho nos testes. Ainda assim, manter as descrições de uma linha curtas na seção 6 do `01/01` para não piorar a legibilidade.
- **Guardas existentes do `01/01`:** `ReportDisplaySwitchContractTest` proíbe caminho de usuário, `EDA-PROMPT-SEAL` e padrões de segredo no arquivo; as novas descrições por switch não podem introduzir esses textos. Novos termos entre backticks no procedimento precisam ser flag do catálogo ou constar em `ProcedureContractTest.nonFlagTerms`.

## Open Questions

- [NEEDS CLARIFICATION: como ficam os macrogrupos na documentação com quatro tópicos e na contagem "14 grupos funcionais" de §6.4? A tabela §4.4 tem 3 macros + 13 sub-blocos + auditoria; os testes propostos falam em 14 grupos e "cada chave em exatamente um grupo". Recomendação: documentar os 3 macrogrupos em seção própria (com quatro tópicos ou tabela) e contar como 14 grupos funcionais apenas os 13 sub-blocos + auditoria; ajustar a redação do teste para cobrir as 17 chaves.]
- [NEEDS CLARIFICATION: a abertura do README deve conter literalmente `ausente = false` (como em §6.4) ou basta `Ausência de chave vale \`false\`` (como em §3.1)? Recomendação: incluir a expressão literal no início da seção para satisfazer ambos os testes sem ambiguidade.]
- [NEEDS CLARIFICATION: confirmar que o token de entrega/estado `relatorio_final` permanece permitido em `11/05:3` e em `ProcedureContractTest.nonFlagTerms`, e que a varredura de nomes antigos compara nomes completos (para não condenar `relatorio_verificacao_pos_geracao*` por prefixo). A recomendação é sim para ambos.]
- [NEEDS CLARIFICATION: `specs/037-auditoria-das-03-fases-de-processamento/`, `specs/039-opcao-de-questions-via-agente-nas/`, `specs/017-recompose-procedure-files/` e `openspec/explore/2026-12-22-...` são considerados históricos e ficam fora da renomeação? Recomendação: sim, junto com `openspec/changes/archive/`; a varredura de nomes antigos deve limitar-se a README, procedimento, audit-instruction, spec ativa, testes e `target/classes`/JAR.]
