/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: Documentação do Sistema de Modularização C2
Spec: `specs/023-c2-modular-monolith-domain-part5-modularization-docs/spec.md`
Objetivo: transformar o README na explicação pública e coerente do sistema C2, com diagrama, exemplo Cliente → Produto, contrato por funcionalidade, fonte única, guarda, oráculo, limites, testes e integração contínua.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 no gerador e nos projetos gerados; JDK 21 no CI; Groovy 4.0.28 nas suítes; Maven 3.9.16. Fontes: `.specify/memory/constitution.md:61`, `README.md:1461-1464`, `.github/workflows/ci.yml:19-24`.
- Dependências principais: Maven Archetype Plugin 3.4.1, `xml-maven-plugin` 1.2.1, `groovy-maven-plugin` 2.1.1, Groovy 4.0.28 e `groovy-json` 4.0.28 (teste). Nenhuma dependência nova nesta feature. Fontes: `pom.xml:70-200`, `README.md:170`.
- Armazenamento: sistema de arquivos; o README é um arquivo Markdown na raiz; as suítes leem arquivos do repositório. Nenhum banco de dados. Fontes: `README.md`, `pom.xml`.
- Testes: 54 suítes Groovy registradas em `src/test/archetype-post-generate/`, executadas pelo runner `src/test/groovy/run-archetype-post-generate-tests.groovy` na fase `test`; 26 fixtures em `src/test/resources/projects/`; 2 diretórios de recurso do parcial em `src/test/resources/partial/`. Comandos de aceite: `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B -f feature-archetype/pom.xml clean install`, `mvn -B test "-Deda.combined=true"`, `mvn -B test "-Deda.verify.parity=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Fontes: contagem dos diretórios, `run-archetype-post-generate-tests.groovy:15-84`, `.github/workflows/ci.yml`.
- Plataforma-alvo: Windows e POSIX; CI em `windows-latest` com JDK 21. Fontes: `.github/workflows/ci.yml`, `README.md`.
- Tipo de projeto: arquétipo Maven com módulo raiz e projeto separado em `feature-archetype/`, além de promptware e documentação pública. Fontes: `pom.xml`, `feature-archetype/pom.xml`, `README.md`.
- Metas de performance: não há meta de desempenho; a feature é documental e a checagem de consistência roda no build padrão. Fontes: `spec.md` (SC-001 a SC-011), `pom.xml`.
- Restrições: nenhuma opção nova; catálogo com 35 opções e 18 filesets no shell e 9 opções e 2 filesets no parcial; nenhuma migração; documentação histórica inalterada; nenhum código de produção, catálogo, opção, fileset ou comportamento muda; o README não publica contagens fixas de pastas, suítes, checks ou fixtures. Fontes: `spec.md` (FR-012, FR-017 a FR-023), `.specify/memory/constitution.md`.
- Escala/escopo: 7 fases; 1 seção nova no README; 1 item no índice; 11 checagens anti-drift; 2 mudanças na checagem de consistência; 1 seção de CI atualizada; 0 dependências novas. Fontes: `spec.md` (SC-001 a SC-011).
- Arquitetura e convenções: uma única seção por assunto no README, com âncora `name` e `href="#indice"`; âncoras em kebab-case; testes Groovy planos em `src/test/archetype-post-generate/`; nomes `*Test.groovy`; contagens nunca publicadas no README. Paradigma: HÍBRIDO (scripts Groovy procedurais, classes Groovy e templates Java orientados a objeto). Fontes: `README.md:1-160`, `README.md:2258-2265`, `ReadmeConsistencyTest.groovy:1-393`.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
Nenhuma lacuna detectada.

5. Faseamento
FASEAMENTO: DETECTADO (7 fases, via título)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Liberar os termos da F4 no teste | US1 | P1 | — | Atualizar o check 3.9.11 de `ReadmeConsistencyTest.groovy`; sem testes novos |
| Fase 2 | Remover a contagem fixa de pastas do README | US2 | P2 | Fase 1 | Sem testes novos; o check 3.3 continua verde |
| Fase 3 | Bloquear contagens de pastas no teste | US3 | P3 | Fase 2 | Ampliar o check 3.3 de `ReadmeConsistencyTest.groovy`; sem testes novos |
| Fase 4 | Abrir a seção do sistema no README | US4 | P4 | Fase 3 | Sem testes novos; validar pela leitura do README |
| Fase 5 | Documentar arquitetura, contrato e fonte única | US5 | P5 | Fase 4 | Sem testes novos; validar pela leitura do README |
| Fase 6 | Documentar oráculo, limites, testes e CI | US6 | P6 | Fase 5 | Sem testes novos; validar pela leitura do README |
| Fase 7 | Guarda anti-drift da nova seção | US7 | P7 | Fase 6 | Acrescentar o bloco 3.10 em `ReadmeConsistencyTest.groovy` com 11 checagens |

Instruções de faseamento:
- Copie esta tabela para a seção "Faseamento" do plan.md.
- Preencha Depende de e Testes no plan.md.
- Se não houver evidência, use "—" e "Não informado".
- Não invente dependências nem testes.
- Não renumere as fases nem as user stories.
- Mantenha o vínculo Fase ↔ User Story ↔ Prioridade.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase.
- Produza uma seção de plano técnico por fase.
- Cada fase deve ser implementável, testável e demonstrável isoladamente.
- Declare as dependências entre as fases.
- Não deixe preocupações de fases futuras vazarem para fases anteriores.
- Cubra, por fase, o data model, os contracts e o quickstart quando aplicável.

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
| F5 macro | 5ª fase de longo prazo do roadmap C2; documentação do sistema. | Contexto da feature |
| README | Arquivo de apresentação e documentação do projeto. | Contexto técnico; Fase 2 |
| Shell | Estrutura inicial que cria a aplicação. | Contexto técnico; Fases 4–6 |
| Parcial | Gerador que acrescenta uma funcionalidade a uma aplicação existente. | Contexto técnico; Fases 4–6 |
| C2 | Topologia em que cada parte é um pacote dentro de uma única aplicação. | Contexto técnico; Fase 4 |
| C1 | Topologia em que cada parte é uma biblioteca Maven separada; extração futura. | Fases 4 e 6 |
| Fonte única | Uma só origem para os modelos, consumida pelos dois caminhos. | Fases 5 e 7 |
| Guarda | Verificação automática que falha quando um estado indesejado volta. | Fases 5 e 7 |
| Oráculo de paridade | Comparação automática entre duas saídas que deveriam ser iguais. | Fases 6 e 7 |
| Fatia compartilhada | Conjunto de arquivos que os dois caminhos devem produzir iguais. | Fase 6 |
| Opt-in | Modo ligado só quando alguém pede explicitamente. | Fase 6 |
| Suíte | Conjunto de verificações automáticas. | Contexto técnico; Fases 1, 3 e 7 |
| Runner | Programa que executa as suítes do projeto. | Contexto técnico |
| Integração contínua (CI) | Rotina automática que constrói e testa o projeto a cada mudança. | Fase 6 |
| Teste de consistência | Verificação automática que compara o README com regras de documentação. | Fases 1–3 e 7 |
| Checagem anti-drift | Verificação que falha quando um tópico documentado desaparece. | Fase 7 |
| Documentação histórica | Registros de ciclos antigos que não devem ser reescritos. | Restrições |
| Catálogo | Lista de opções e filesets que o gerador conhece. | Restrições; Fase 5 |
| Fileset | Grupo de arquivos copiados juntos numa geração. | Restrições; Fase 5 |
| Paradigma híbrido | Mistura de estilos de programação no mesmo projeto. | Contexto técnico |

6. Metadiretrizes para o Plan (não são requisitos do produto)
- Leia o spec.md e a constitution.
- Gere plan.md, research.md, data-model.md, contracts/ e quickstart.md.
- Preencha o Technical Context com o contexto detectado.
- Resolva as lacunas no research.md.
- Faça o Constitution Check e justifique violações no Complexity Tracking.
- Defina Project Structure e Structure Decision com base no repositório existente.
- Reutilize arquitetura, dependências e convenções de teste existentes.
- Não reespecifique requisitos nem invente escopo.
- Organize o plano conforme o faseamento da seção 5.
- Inclua a tabela de faseamento da seção 5 no plan.md, na seção "Faseamento".
- Mantenha as colunas Depende de e Testes na tabela do plan.md.
- Considere os princípios e restrições da seção 3 no Technical Context, no Constitution Check e no Complexity Tracking.
- Siga o status do artefato e a ação indicada no início do texto.
- Em CRIAÇÃO, crie o plan.md do zero.
