/speckit.specify

1. Demanda
O projeto mantém um archetype (molde de projeto) que gera módulos de API com um catálogo de flags (chaves de ativação), templates e um pós-processador (script que ajusta o projeto gerado). Hoje existe uma flag opcional de autenticação JWT (JSON Web Token: credencial assinada usada para provar identidade) que distribui classes de segurança, um par de chaves, configuração e testes. A demanda é remover esse mecanismo por completo, sem deixar referências órfãs e sem quebrar as guardas (testes que impedem regressão) de contagem e de catálogo.

A remoção deve abranger a flag, o conjunto de arquivos (fileset: grupo de arquivos copiados para o módulo gerado) das chaves, os fragmentos do pós-processador, as classes Java de autenticação, os arquivos de chave e de credenciais exclusivas, os blocos de configuração e as dependências de segurança. O exemplo genérico de credenciais administrativas e a classe correspondente permanecem, porque outra fixture (cenário de teste de integração) os usa como tipo de exemplo.

O resultado esperado é um artefato sem JWT, com 34 flags, 17 filesets, 61 fragmentos, 108 templates e 45 suítes, mantendo as 26 fixtures e os 29 arquivos do procedimento empacotado. O build e a verificação do JAR (pacote Java instalado) devem continuar verdes. Ficam fora: scripts SQL de demonstração, secrets de Docker que não pertencem ao JWT, roadmap, seção histórica do README, specs antigas e o grafo gerado.

2. Contexto do produto e compatibilidade (detectado)
- Produto/domínio: archetype Maven que gera módulos de API Spring Boot com monólito modular; o mesmo artefato empacota um procedimento de 29 arquivos para agentes.
- Usuários e papéis: mantenedor do archetype (edita catálogo, templates e testes); operador/agente (lê o procedimento e executa a geração); desenvolvedor do módulo gerado; CI (integração contínua: rotina automática que compila e testa).
- Funcionalidades existentes relevantes: catálogo de 35 flags, 18 filesets, 64 fragmentos, 46 suítes e 26 fixtures; a autenticação JWT é uma capacidade opcional com 7 classes, 2 chaves, 4 templates de configuração e testes próprios.
- Termos e glossário: ver Glossário.
- Regras e restrições: a constituição do projeto exige modularidade por flag, convenção fixa de nomes, pacote por funcionalidade, binding duplo de configuração, credenciais fora do repositório e validação antes de culpar o código. As guardas de contagem e de catálogo fazem parte do contrato de build.
- Limites de compatibilidade: preservar 29 arquivos do procedimento, o exemplo `AdminCredentials`/`admin_credentials.*`, as demais flags e o comportamento do módulo gerado; manter Java 17/21, Spring Boot 4.0.0 e os comandos `mvn -B clean test`, `install`, `integration-test` e a checagem opt-in do JAR.
- Precedentes de sucesso e aceite: as features 016 (remoção de redirect legado) e 017 (recomposição do procedimento) atualizaram contadores e guardas sem deixar drift; 46 suítes e 26 fixtures são o padrão de aceite.
- Non-goals e premissas: não remover o exemplo administrativo; não mexer em SQL de demonstração, secrets de Docker não-JWT, roadmap, specs históricas nem grafo gerado; não renumerar properties, variables ou snippets (apenas filesets); a remoção é descrita como um bloco atômico no plano, mas esta spec será faseada.
- Fontes: README.md; .specify/memory/constitution.md; specs/017-recompose-procedure-files/{plan.md,spec.md}; specs/016-remove-legacy-redirect/plan.md; pom.xml; .github/workflows/ci.yml; .specify/init-options.json; .specify/extensions/git/git-config.yml; .opencode/commands/speckit.specify.md.
- Lacunas: não identificado.

3. Objetivo e valor
Para o mantenedor, reduzir a superfície de manutenção e de segurança do artefato, removendo uma capacidade que não será mais suportada. Para o operador e o desenvolvedor, gerar módulos sem autenticação embutida e sem a promessa de uma flag que não existe. O valor é um catálogo menor e coerente, com o mesmo procedimento e as mesmas garantias de build.

4. Atores
- Mantenedor do archetype: decide o escopo, remove os artefatos e atualiza as guardas.
- Operador/agente: executa o procedimento e gera módulos sem JWT.
- Desenvolvedor do módulo: recebe um módulo sem classes, chaves ou configuração de JWT.
- CI: valida contadores, fixtures e JAR instalado.

5. Resultado esperado
- Nenhuma flag, classe, chave, bloco de configuração, dependência, fragmento, suíte ou fixture operacional cita JWT.
- O catálogo tem 34 flags e 17 filesets; o pós-processador tem 61 fragmentos; a árvore de templates tem 108 arquivos; a malha tem 45 suítes.
- As 26 fixtures, incluindo `full`, passam sem JWT.
- `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"` passam.
- `AdminCredentials` e `admin_credentials.*` continuam disponíveis.

6. Escopo
- Incluído: remoção da flag, do fileset, dos fragmentos, das classes de autenticação, das chaves, das credenciais exclusivas, dos blocos de configuração, das dependências, dos testes, das fixtures e das menções na documentação e no procedimento.
- Fora de escopo: remoção de `AdminCredentials`/`admin_credentials.*`; scripts SQL; secrets de Docker não-JWT; roadmap; seção legada `enable_jwt`; specs históricas; grafo gerado; renumeração de properties, variables e snippets.
- Premissas: filesets são renumerados para manter a contiguidade; as lacunas de numeração das properties, variables e snippets permanecem; a pasta de propriedades protegidas continua existindo por causa do exemplo administrativo; a seção “Segurança” do README pode ficar vazia nesta entrega.

7. Faseamento
Diretriz de modelagem da especificação (não é um requisito do produto):
- Estruture a especificação em 6 fases ordenadas.
- Cada fase deve virar uma user story independente, com título no formato "User Story N - Fase N — <nome> (Priority: PN)", preservando o prefixo padrão do template.
- Não crie uma seção "Fases" fora do template; a fase é a própria user story.
- Cada fase deve ser implementável, testável e demonstrável isoladamente, sem depender de fases futuras.
- A Fase 1 é o MVP: a menor fatia que entrega valor de ponta a ponta.
- As fases seguintes são incrementos coesos; não repita o escopo de fases anteriores.
- Cada fase declara: objetivo, o que entra, o que fica para a fase seguinte, resultado mensurável e critérios de aceite próprios.
- Se uma fase não couber em uma execução delimitada do implement, subdivida.
- Preserve os nomes e a ordem das fases na especificação gerada.

Guardrails de nomenclatura (obrigatórios):
- Mantenha o prefixo "User Story N -".
- Inclua "Fase N — <nome>" ou "Fase única — <nome>" no título.
- Em inglês, use "Phase N — <nome>"; para demanda atômica, use "Phase 1 — <nome>".
- Exemplo: ### User Story 1 - Fase 1 — Cadastro (Priority: P1)
- Exemplo de fase única: ### User Story 1 - Fase única — Cadastro (Priority: P1)
- O número da fase, o da user story e a prioridade devem coincidir: Fase 1 → User Story 1 → P1.
- Use "Fase" em português e "Phase" em inglês; não misture.
- Nunca omita Fase/Phase do título.
- Não coloque o marcador apenas no corpo da user story.

Conteúdo de cada fase (a fase é a própria user story; não crie uma seção "Fases"):

Fase 1 — Retirar o JWT do módulo gerado (Priority: P1)
- Objetivo: o módulo gerado deixa de nascer com autenticação JWT.
- Entra: remoção das classes de segurança, do par de chaves, dos blocos de configuração `jwt.*` e das dependências de segurança do `pom.xml`.
- Fica para a fase seguinte: a flag no catálogo, o fileset das chaves, os contadores, as guardas e a documentação.
- Resultado mensurável: a árvore gerada não contém pasta de autenticação, chaves ou chaves `jwt.*`; `AdminCredentials` e `admin_credentials.*` permanecem.
- Aceite: a árvore gerada por uma fixture sem JWT é inspecionada e não contém os artefatos; a bateria integral é fechada na Fase 6.

Fase 2 — Retirar o JWT do catálogo e do empacotamento (Priority: P2)
- Objetivo: o catálogo e o JAR deixam de anunciar a flag e o fileset de JWT.
- Entra: remoção da flag, do fileset, renumeração dos filesets seguintes e atualização dos contadores para 34 flags e 17 filesets.
- Fica para a fase seguinte: o pós-processador, as guardas, as fixtures e a documentação.
- Resultado mensurável: o catálogo tem 34 flags e 17 filesets; nenhuma entidade de catálogo cita JWT.
- Aceite: inspeção do catálogo gerado e contagem de properties e filesets.

Fase 3 — Retirar o JWT do pós-processador (Priority: P3)
- Objetivo: o script composto deixa de conter os fragmentos de JWT.
- Entra: remoção dos fragmentos de corpo, variáveis e snippet; retirada das entradas no compositor e no harness.
- Fica para a fase seguinte: as guardas, as fixtures e a documentação.
- Resultado mensurável: o pós-processador tem 61 fragmentos; o script composto não contém marcadores de JWT.
- Aceite: inspeção do script composto e contagem de fragmentos.

Fase 4 — Retirar o JWT das guardas e fixtures (Priority: P4)
- Objetivo: a malha de testes e as fixtures deixam de exigir JWT.
- Entra: remoção da suíte de autenticação, atualização dos contadores das suítes e das fixtures, ajuste da fixture `full`.
- Fica para a fase seguinte: a documentação e o procedimento.
- Resultado mensurável: a malha tem 45 suítes; as 26 fixtures, incluindo `full`, passam sem JWT.
- Aceite: `mvn -B clean test` e `mvn -B clean integration-test` verdes.

Fase 5 — Atualizar documentação e procedimento (Priority: P5)
- Objetivo: o README e o exemplo do procedimento não descrevem mais o mecanismo JWT.
- Entra: contagens 34/17/61, remoção das menções ao mecanismo e troca do exemplo de contrato por uma flag existente.
- Fica para a fase seguinte: a prova final de ausência e saúde do build.
- Resultado mensurável: `ReadmeConsistencyTest` e `ProcedureContractTest` verdes; a busca por termos de JWT no escopo atual fica vazia.
- Aceite: inspeção dos documentos e execução das duas suítes.

Fase 6 — Provar a ausência e a saúde do build (Priority: P6)
- Objetivo: comprovar que o artefato e o módulo não têm JWT e que todo o build permanece saudável.
- Entra: execução dos quatro comandos de build, busca por termos de JWT e conferência dos contadores 34/17/61/108/45.
- Fica para a fase seguinte: não há; a entrega é final.
- Resultado mensurável: os quatro comandos passam; zero referências operacionais a JWT; contadores conferem.
- Aceite: bateria completa, incluindo a checagem opt-in do JAR instalado.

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
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo. | Demanda e contexto |
| Flag | Chave de ativação que liga ou desliga uma capacidade. | Demanda e fases |
| Fileset | Grupo de arquivos copiados para o projeto gerado. | Demanda e Fase 2 |
| Pós-processador | Script que ajusta o projeto depois da cópia dos arquivos. | Demanda e Fase 3 |
| Fragmento | Parte pequena que compõe o pós-processador. | Demanda e Fase 3 |
| Fixture | Cenário de teste de integração com um conjunto de flags. | Contexto e Fase 4 |
| Suíte | Script de teste que verifica um contrato. | Contexto e Fase 4 |
| Guarda | Teste que impede a volta de um defeito ou de um número errado. | Demanda e Fase 4 |
| JAR | Pacote Java que reúne o artefato e seus recursos. | Demanda e Fase 6 |
| JWT | Token assinado usado para provar identidade. | Demanda |
| Contrato | JSON de entrada que descreve a entidade e as flags. | Contexto e Fase 5 |
| CI | Integração contínua: rotina automática que compila e testa. | Contexto |
| Maven | Ferramenta que compila, testa e empacota o projeto. | Contexto e Fase 6 |
| Velocity | Motor de templates que preenche os arquivos do módulo. | Contexto |
| Hard-stop | Parada obrigatória do procedimento quando falta uma regra. | Contexto |

Metadiretrizes para o Specify (não são requisitos do produto):
- Identidade da feature (não é um requisito do produto): o usuário forneceu explicitamente `GIT_BRANCH_NAME: 024-remover-mecanismo-autenticacao-jwt` e `SPECIFY_FEATURE_DIRECTORY: specs/024-remover-mecanismo-autenticacao-jwt`; use exatamente esses valores e não gere short name nem numeração próprios.
- Este texto é a descrição da feature; produza a especificação a partir dele.
- Foque em WHAT e WHY; não detalhe stack, frameworks, APIs ou estrutura de código. Se a demanda citar stack, preserve apenas como restrição declarada.
- Requisitos funcionais testáveis; critérios de sucesso mensuráveis e agnósticos de tecnologia.
- Máximo de 3 marcadores [NEEDS CLARIFICATION], apenas para decisões críticas.
- Registre premissas e não amplie o escopo.
- Preserve nomes, números e restrições citados na demanda.
- Use o contexto do produto apenas para WHAT/WHY e compatibilidade.
- Não copie stack, frameworks, APIs, schemas ou estrutura de código.
- Não copie requisitos de outras features; use o contexto para termos, papéis e compatibilidade.
- Não transforme a spec em inventário retroativo do sistema.
- Preserve os limites de compatibilidade citados.
- Preencha as seções User Scenarios & Testing, Requirements, Success Criteria e Assumptions; não omita Assumptions.
- Aplique os guardrails de nomenclatura; a lógica de faseamento depende de Fase/Phase no título.
