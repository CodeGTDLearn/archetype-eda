/speckit.tasks

STATUS DO ARTEFATO: CRIAÇÃO
- tasks.md não existe.
- Ação: criar o tasks.md do zero.

1. Contexto da feature
Feature: Modulação de Domínio com moduleType
Plan: specs/026-monolith-modular-domain-modulation-support/plan.md
Spec: specs/026-monolith-modular-domain-modulation-support/spec.md
Objetivo: introduzir a flag `moduleType` (opção de configuração que escolhe o tipo de módulo), com default `domain-root`, implementar `domain-root` e `domain-child`, recusar os quatro tipos reservados e entregar o domínio filho com sandbox (pasta temporária isolada), lock (arquivo que impede duas execuções), journal (registro do que foi criado), rollback (desfazer o que foi criado), contrato namespaced, procedimento e README atualizados.

2. Mapa de fases do SpecKit pleno

PHASE-MAP v1
MODE: PHASED
| PHASE | NAME | USER STORY | PRIORITY | TASK PHASE | DEPENDS ON | TESTS |
|---|---|---|---|---|---|---|
| Fase 1 | Catálogo e projeto-raiz com tipo de módulo | US1 | P1 | Phase 3 | — | Suítes de catálogo e template; 24 fixtures |
| Fase 2 | Pós-processador com despacho por tipo | US2 | P2 | Phase 4 | Fase 1 | Suíte de handlers; `CoverageRegistryTest`, `ReadmeConsistencyTest` e `PostProcessorPipelineTest` |
| Fase 3 | Domínio-filho com sandbox, cópia seletiva e limpeza | US3 | P3 | Phase 5 | Fase 2 | Suíte do domínio-filho; casos `MOD-01`, `MOD-02`, `MOD-04`, `MOD-05`, `MOD-07`, `MOD-08`, `MOD-09` e `MOD-12` |
| Fase 4 | Pacote, contrato e relatório do domínio-filho | US4 | P4 | Phase 6 | Fase 3 | Suíte de contrato; 21 classes |
| Fase 5 | Procedimento de inferência e geração por tipo | US5 | P5 | Phase 7 | Fase 4 | `ProcedureContractTest` e `HardStopContractTest` |
| Fase 6 | Contrato público e aceite ponta a ponta | US6 | P6 | Phase 8 | Fase 5 | `ReadmeConsistencyTest`; cenários manuais E e F |

FASEAMENTO: DETECTADO (6 fases, via plano (tabela))

Pré-requisitos:
- Phase 1: Setup (preparação do ambiente e da estrutura).
- Phase 2: Foundational (base que bloqueia todas as fases de user story).
- Fase final: Polish (acabamento e validação cruzada), depois da Phase 8.

Dependências:
- Phase 1 Setup: sem dependência.
- Phase 2 Foundational: depende de Setup; bloqueia todas as fases de user story.
- Phase 3+ (Fase N): depende de Foundational + Depende de.
- Polish: depende de todas as fases de feature.

Testes:
- Use a coluna Testes como fonte.
- TDD: tarefas de teste antes da implementação.
- Atualizar suítes existentes: tarefas de atualização na fase indicada.
- Sem testes novos: nenhuma tarefa de teste.
- Não informado: aplicar spec/plan/constitution; default sem testes novos.

## Como executar por fase da feature

Caminho canônico: /speckit-gen/implement (pergunta por fase).
Os prompts abaixo são o fallback manual de uma fase.

- Fase 1:
  `/speckit.implement` Implemente somente a Phase 3: User Story 1 - Fase 1 — Catálogo e projeto-raiz com tipo de módulo. Não execute as demais.

- Fase 2:
  `/speckit.implement` Implemente somente a Phase 4: User Story 2 - Fase 2 — Pós-processador com despacho por tipo. Requer Fase 1. Não execute as demais.

- Fase 3:
  `/speckit.implement` Implemente somente a Phase 5: User Story 3 - Fase 3 — Domínio-filho com sandbox, cópia seletiva e limpeza. Requer Fase 2. Não execute as demais.

- Fase 4:
  `/speckit.implement` Implemente somente a Phase 6: User Story 4 - Fase 4 — Pacote, contrato e relatório do domínio-filho. Requer Fase 3. Não execute as demais.

- Fase 5:
  `/speckit.implement` Implemente somente a Phase 7: User Story 5 - Fase 5 — Procedimento de inferência e geração por tipo. Requer Fase 4. Não execute as demais.

- Fase 6:
  `/speckit.implement` Implemente somente a Phase 8: User Story 6 - Fase 6 — Contrato público e aceite ponta a ponta. Requer Fase 5. Não execute as demais.

Mapeamento:
- Uma fase de tarefa por fase da feature, na mesma ordem.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase ou Phase.
- Se a coluna Depende de for "—", omita a frase "Requer ...".
- Substitua `/speckit.implement` pelo comando detectado.

3. Artefatos disponíveis
- plan.md: presente
- spec.md: presente
- data-model.md: presente
- contracts/: presente
- research.md: presente
- quickstart.md: presente
- constitution: presente
- tasks template: presente

4. Convenções do projeto para as tarefas
- Estrutura e caminhos: `src/main/groovy/ArchetypePostGenerateComposer.groovy`; `src/main/resources/META-INF/maven/archetype_metadata_required_properties/`; `src/main/resources/META-INF/maven/archetype_metadata_filesets/`; `src/main/resources/META-INF/archetype_post_generate_{body,variables,generators,snippets}/`; `src/main/resources/archetype-resources/`; `src/main/resources/llm-maven-flags-inference/`; `src/test/archetype-post-generate/`; `src/test/groovy/run-archetype-post-generate-tests.groovy`; `src/test/resources/projects/`.
- Build: `mvn -B clean install "-Darchetype.test.skip=true"`.
- Testes: `mvn -B clean integration-test` para as fixtures e `mvn -B test "-Deda.verify.installed.jar=true"` para os checks opcionais.
- Lint: não identificado.
- Framework de testes: runner Groovy das suítes (`run-archetype-post-generate-tests.groovy`), JUnit 4.13.2 em escopo de teste e fixtures do Maven Archetype.
- Nomes e módulos: prefixos fixos `property-NN-*`, `fileset-NN-*`, `body-NN-*`, `variables-NN-*`, `generator-NN-*` e `snippet-NN-*`; fases de tarefa nomeadas `Phase N: User Story K - Fase M — <nome> (Priority: PM)`.
- CI: `.github/workflows/ci.yml`, em `windows-latest` com JDK 21; instala o artefato, roda as fixtures e os checks opcionais.
- Fontes: `pom.xml`, `.github/workflows/ci.yml`, `README.md`, `plan.md`, `spec.md`, `data-model.md`, `research.md`, `quickstart.md`, `contracts/`, `src/main/groovy/ArchetypePostGenerateComposer.groovy` e `src/test/groovy/run-archetype-post-generate-tests.groovy`.

5. Instruções de geração de tarefas
- Leia plan.md, spec.md, os artefatos disponíveis e a constitution.
- Use o tasks template como estrutura.
- Phase 1: Setup.
- Phase 2: Foundational.
- Phase 3+: uma fase por user story, usando a tabela da seção 2.
- Fase final: Polish.
- Use a tabela da seção 2 como contrato.
- Reproduza as colunas Depende de e Testes no tasks.md.
- Inclua a seção "Dependências & Ordem de Execução" com as regras acima.
- Inclua a linha "Tests:" com o resumo da coluna Testes.
- Não invente dependências nem testes.
- Nomeie cada fase de user story como "Phase N: User Story K - Fase M — <nome> (Priority: PM)".
- Não crie fases de feature próprias; não renumere.
- Inclua o bloco PHASE-MAP v1 e o bloco "Como executar por fase da feature" no topo do tasks.md; ele é o Mapa de fases.
- Preserve os nomes e a ordem das fases quando existirem.
- Use o formato - [ ] T001 [P?] [US?] Descrição com caminho.
- Use [P] apenas em tarefas paralelizáveis, com arquivos diferentes e sem dependência de tarefa incompleta.
- Use [USn] apenas nas fases de user story.
- Gere tarefas de teste somente se a spec, o plano, a constitution ou a entrada pedirem TDD/testes.
- Se não houver pedido de testes, não gere tarefas de teste.
- Use caminhos exatos de arquivo.
- Cite `data-model.md` e `Entity.field` nos tasks que implementam campos restritos.
- Inclua grafo de dependências, exemplos de paralelismo, critérios de teste independentes e MVP.
- Não crie uma seção "Faseamento"; use "Mapa de fases".
- Não use tasks.md anterior.
- Não invente escopo; derive tudo da spec, do plano e dos artefatos.
- Respeite a constitution e justifique violações quando o template exigir.

Notas específicas da feature:
- Nesta feature, a spec e o plano pedem testes. Crie tarefas de teste para as suítes da coluna Testes e para as suítes citadas no plano.
- Fase 1 / Phase 3: criar `property-37-module_type.xml`, registrar ENTITY e referência no `archetype-metadata.xml`, publicar `<edaModuleType>` no pom, ajustar o `ApiStarter` para `scanBasePackages`, criar `ModuleTypeCatalogTest`, atualizar as contagens de 29 para 30 nos contratos, registrar `moduleType` em `NOT_EXERCISED`, ajustar `basic/verify.groovy` e o README para 30 flags e 45 entidades.
- Fase 2 / Phase 4: criar sete bodies (`body-08`, `body-09`, `body-15` a `body-19`), quatro variables (`variables-37` a `variables-40`), `snippet-21-module-abort`, ajustar o `SECTIONS`, o footer, o harness com `startDir`, o alias `module_type` no `CoverageRegistryTest` e criar `ModuleTypeDispatchTest`; o README passa a 64 fragmentos (19/23/4/18).
- Fase 3 / Phase 5: criar seis snippets (`snippet-22` a `snippet-27`) e dois generators (`generator-05` e `generator-06`), ligar o handler do filho, criar `DomainChildFlowTest` com os oito códigos ativos e as guardas `MOD-03`/`MOD-06`; o README passa a 72 fragmentos (19/23/6/24).
- Fase 4 / Phase 6: criar `generator-07-module-child-package-rewrite` e `generator-08-module-child-contract-package`, ajustar o relatório final e o `ContractJson.CONTRACT_RESOURCE`, criar `DomainChildContractTest` com as 21 classes e a falha injetada; o README passa a 74 fragmentos (19/23/8/24).
- Fase 5 / Phase 7: atualizar os arquivos do procedimento `02/03`, `02/04`, `02/05`, `02/06`, `02/07`, `03/07`, `03/08` e `03/09`; atualizar `CatalogSyncContractTest`, `ProcedureContractTest` e `HardStopContractTest`; preservar 29 arquivos (23 Markdown e 6 JSON na distribuição 2/7/10/6/4) e 18 códigos de parada dura.
- Fase 6 / Phase 8: adicionar a seção "Modulação de Domínio" no README, publicar as contagens, a linha `moduleType`, a aresta `edaModuleType do pai → moduleType → targetDir` e os cenários E e F; atualizar `ReadmeConsistencyTest`.
- Use `data-model.md` para os campos restritos: `moduleType`, `parentRoot`, `pomPath`, `targetDomainDir`, `contractFile`, `lockFile`, `journalFile`, `contractResource` e `manualSteps`.
- Use `contracts/module-type-catalog.md`, `contracts/domain-child-delivery.md` e `contracts/procedure-contract.md` como fonte dos códigos `MOD-01` a `MOD-12`, das mensagens e das invariantes.
- Use `research.md` para as decisões D1 a D10 e `quickstart.md` para os cenários Q1 a Q6 e a bateria completa.

6. Metadiretrizes para o Tasks (não são requisitos do produto)
- Gere o tasks.md conforme o template.
- Valide o formato de todas as tarefas.
- Reporte o total de tarefas, tarefas por user story, oportunidades paralelas, escopo do MVP e validação de formato.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA, regenere o tasks.md por completo, renumere T001... e reavalie fases, dependências, paralelismo, MVP e critérios de teste.
- Em CRIAÇÃO, crie o tasks.md do zero.
- Não use o tasks.md anterior como base.

Critério de linguagem e didática (obrigatório):
- Leitor-alvo: estudante do 1º ano de Engenharia da Computação que não conhece o projeto; profissional recém-chegado à empresa; pessoa sem experiência em engenharia de software.
- Use linguagem simples, direta e objetiva; frases curtas; voz ativa.
- Explique cada termo técnico entre parênteses na primeira ocorrência, em linguagem popular e em uma frase.
- Não repita a explicação nas ocorrências seguintes; use o termo sem parênteses.
- Expanda cada sigla na primeira ocorrência.
- Inclua um exemplo curto em todo termo abstrato.
- Inclua a seção "Glossário" com a tabela Termo | Explicação simples | Onde aparece.
- A definição do glossário é a mesma da primeira ocorrência; o glossário é referência, não repetição no corpo.

Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| moduleType | Nome da opção que escolhe o tipo de módulo. | Seção 1 |
| Flag | Opção de configuração passada na linha de comando. | Seção 1 |
| domain-root | Módulo raiz de um domínio. | Seção 1 |
| domain-child | Módulo de domínio que nasce dentro de um root. | Seção 1 |
| Sandbox | Pasta temporária isolada onde o módulo nasce antes da cópia. | Seção 1 |
| Lock | Arquivo que impede duas execuções ao mesmo tempo. | Seção 1 |
| Journal | Registro em disco do que a execução criou, usado para desfazer. | Seção 1 |
| Rollback | Ato de desfazer o que a execução criou. | Seção 1 |
| Contrato | Arquivo JSON que descreve a entidade e os campos. | Seção 1 |
| JSON | Formato de texto para troca de dados. | Seção 1 |
| PHASE-MAP | Tabela que liga cada fase da feature à fase de tarefas. | Seção 2 |
| Fase | Fatia implementável, testável e demonstrável do use case. | Seção 2 |
| User Story | História de usuário que descreve uma fatia de valor. | Seção 2 |
| Prioridade | Ordem de importância da fase. | Seção 2 |
| MVP | Menor fatia que entrega valor de ponta a ponta. | Seção 2 |
| Setup | Preparação do ambiente e da estrutura. | Seção 2 |
| Foundational | Base que precisa estar pronta antes das user stories. | Seção 2 |
| Polish | Acabamento e validação cruzada no fim do fluxo. | Seção 2 |
| TDD | Desenvolvimento guiado por teste: o teste vem antes do código. | Seção 2 |
| Task | Tarefa pequena e verificável do tasks.md. | Seção 5 |
| Paralelismo | Duas tarefas que podem rodar ao mesmo tempo sem conflito. | Seção 5 |
| Dependência | Tarefa ou fase que precisa estar pronta antes de outra. | Seção 2 |
| Maven | Ferramenta que compila e empacota projetos Java. | Seção 4 |
| Pom | Arquivo de configuração do Maven. | Seção 4 |
| Java | Linguagem de programação. | Seção 4 |
| JDK | Kit de desenvolvimento Java. | Seção 4 |
| Groovy | Linguagem de script que roda dentro do Maven. | Seção 4 |
| JUnit | Biblioteca de testes Java. | Seção 4 |
| Spring Boot | Estrutura que monta aplicações Java com pouca configuração. | Seção 4 |
| Velocity | Motor de templates que preenche os espaços em branco dos modelos. | Seção 4 |
| XML | Formato de texto com marcadores. | Seção 4 |
| CI | Integração contínua: robô que roda o build a cada mudança. | Seção 4 |
| H2 | Banco de dados em memória. | Seção 4 |
| API | Interface que outros programas usam para conversar com o sistema. | Seção 4 |
| OOP | Programação orientada a objetos. | Seção 4 |
| Archetype | Modelo que gera um projeto completo a partir de um molde. | Seção 4 |
| Fixture | Cenário de geração usado nos testes de integração. | Seção 4 |
| Template | Modelo de arquivo com espaços a preencher. | Seção 4 |
| Pós-processador | Script que roda depois da geração e ajusta os arquivos. | Seção 4 |
| Hash | Resumo digital do conteúdo de um arquivo. | Seção 4 |
| Fileset | Conjunto de arquivos que o archetype copia de uma vez. | Seção 4 |
| Fragmento | Pedaço de script que o compositor junta no pós-processador. | Seção 4 |
| Constitution | Documento de princípios e governança do projeto. | Seção 5 |
| tasks.md | Arquivo que lista as tarefas da feature. | Seção 6 |
| plan.md | Arquivo do plano técnico. | Seção 1 |
| spec.md | Arquivo da especificação da feature. | Seção 1 |
| research.md | Registro das decisões e dúvidas resolvidas. | Seção 3 |
| data-model.md | Modelo de dados do plano. | Seção 3 |
| contracts/ | Pasta de contratos do plano. | Seção 3 |
| quickstart.md | Guia rápido de validação. | Seção 3 |