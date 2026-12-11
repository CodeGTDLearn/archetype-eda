/speckit.specify

1. Demanda
Individualizar a responsabilidade de modulação (forma de dividir a aplicação em módulos) no procedimento de pré-processamento empacotado (conjunto de instruções que o agente lê do JAR, o arquivo empacotado do archetype). O procedimento deve passar a ter um prompt próprio (instrução que o agente segue) para resolver o sistema de módulo, incluindo a escolha do tipo de módulo, a descoberta do projeto pai, a distinção entre a pasta de destino do domínio e o sandbox (pasta temporária isolada onde o módulo filho é gerado), e o contexto necessário para execução, verificação e relatório. A documentação pública no README.md (documentação pública do projeto) deve ser atualizada em todos os pontos afetados, preservando o comportamento atual do sistema de modulação e a compatibilidade com o procedimento existente.

A entrega é uma mudança de organização e documentação do pré-processamento. Ela não altera o comportamento do pós-processador (script que ajusta arquivos depois da geração), do catálogo (lista de flags do archetype) ou dos templates de contrato (modelos JSON de contrato). O objetivo é tornar a modulação uma responsabilidade explícita, rastreável e fácil de auditar, sem introduzir uma nova capacidade de produto.

2. Contexto do produto e compatibilidade (detectado)
- Produto/domínio: eda-archetype, um Maven Archetype (molde que gera projetos Java a partir de um modelo) que gera módulos de API Spring Boot; o pré-processamento empacotado orienta o agente antes do comando de geração.
- Usuários e papéis: mantenedor do archetype; agente de código (programa que lê o procedimento e executa a geração); operador (pessoa que fornece a spec, ou seja, a especificação da feature); times que geram módulos.
- Funcionalidades existentes relevantes: Gates A-D (verificações obrigatórias antes de seguir); formação do contrato (JSON que descreve a entidade e os campos); inferência de flags; `moduleType` (opção que escolhe o tipo de módulo) com `domain-root` e `domain-child`; sandbox; README público.
- Termos e glossário: modulação; `moduleType`; `targetDomainDir` (pasta do domínio no projeto pai); sandbox; procedimento empacotado; agente de código; JAR; contrato; gate; README; módulo raiz (projeto que recebe domínios filhos); módulo filho (domínio gerado dentro de um módulo raiz); `modulo_resolvido` (estado com tipo, pai, destino do domínio e sandbox).
- Regras e restrições: preservar o comportamento atual de `moduleType`; manter o procedimento como fonte da verdade; manter o README coerente com o procedimento; não alterar pós-processador, catálogo ou templates de contrato; não corrigir as falhas pré-existentes da base; não introduzir stack ou implementação na spec.
- Limites de compatibilidade: o novo prompt entra na cadeia existente; o inventário e a ordem do procedimento são atualizados; os prompts consumidores referenciam o novo dono; a contagem pública passa de 29 para 30 arquivos de procedimento; a distribuição passa de 2/7/10/6/4 para 2/8/10/6/4; a ordem global passa de 19 para 20 documentos.
- Precedentes de sucesso e aceite: a feature 026 de modulação de domínio; os testes de contrato do procedimento; os testes de consistência do README; a constitution (conjunto de princípios do projeto) do projeto.
- Non-goals e premissas: não mudar a semântica de `moduleType`; não mudar o pós-processador, o catálogo ou os templates; não corrigir a base vermelha (base com testes falhando); não transformar a spec em inventário do sistema; a base tem 9 suítes (conjuntos de testes) vermelhas pré-existentes; o README é a documentação pública oficial.
- Fontes: README.md; specs/026-monolith-modular-domain-modulation-support/spec.md; specs/025-remover-mecanismo-logback-elk/spec.md; specs/024-remover-mecanismo-autenticacao-jwt/spec.md; .specify/memory/constitution.md; .specify/init-options.json; .specify/extensions.yml; .specify/extensions/git/extension.yml; .specify/extensions/git/git-config.yml.
- Lacunas: a base já tem 9 suítes vermelhas por encoding (codificação de texto) e drift (desvio entre o esperado e o real); não foi identificado um requisito de produto para corrigi-las nesta feature.

3. Objetivo e valor
Para o mantenedor do archetype, o valor é ter uma responsabilidade de modulação única e auditável, em vez de regras espalhadas. Para o agente de código, o valor é executar o caminho root/child (raiz/filho) sem ambiguidade entre a pasta do domínio no pai e o sandbox. Para o operador e os times, o valor é uma documentação pública que descreve o mesmo procedimento que o agente executa.

4. Atores
- Mantenedor do archetype: define e mantém o procedimento e a documentação.
- Agente de código: lê o procedimento empacotado e opera o archetype.
- Operador: fornece a spec com caso de uso, contrato e destino.
- Time que gera módulos: usa o módulo gerado e consulta o README.

5. Resultado esperado
- O procedimento tem um prompt próprio para o sistema de modulação.
- O prompt distingue o destino do domínio no pai do sandbox de geração.
- O prompt descobre e valida o projeto pai antes de executar a geração.
- Os prompts de comando, execução, verificação e relatório consomem o mesmo contexto de modulação.
- O README descreve o novo prompt, a nova ordem, as contagens e o grafo de dependências (mapa de quem depende de quem).
- Os testes de contrato do procedimento e da documentação não pioram em relação à base.

6. Escopo
- Incluído: um prompt dedicado de modulação; atualização do mapa, da ordem e do inventário (lista completa de arquivos) do procedimento; atualização dos prompts consumidores; atualização dos testes de contrato; atualização do README nos pontos de estrutura, linha do tempo, glossário, pasta de prompts, seção de modulação, flag, allowlist (lista de permissões), grafo, build (processo de montagem do pacote) e sanity check (verificação rápida de sanidade).
- Fora de escopo: mudar o comportamento de `moduleType`; mudar o pós-processador, o catálogo ou os templates de contrato; corrigir as 9 suítes vermelhas pré-existentes; corrigir contagens antigas não relacionadas; adicionar uma variante POSIX (padrão de sistemas operacionais parecidos com Unix) da command line (linha de comando).
- Premissas: o README é a documentação pública oficial; o procedimento empacotado é a fonte da verdade; a mudança de 29 para 30 arquivos é intencional; a base vermelha é conhecida e não deve piorar.

7. Faseamento
Diretriz de modelagem da especificação (não é um requisito do produto):
- Estruture a especificação em 5 fases ordenadas.
- Cada fase deve virar uma user story independente, com título no formato "User Story N - Fase N — <nome> (Priority: PN)", preservando o prefixo padrão do template.
- Não crie uma seção "Fases" fora do template; a fase é a própria user story.
- Cada fase deve ser implementável, testável e demonstrável isoladamente, sem depender de fases futuras.
- Preserve os nomes e a ordem das fases na especificação gerada.
- Não declare a Fase 1 como MVP; preserve o valor e a posição de cada fase.
- Cada fase declara: objetivo, o que entra, o que fica para a fase seguinte, resultado mensurável e critérios de aceite próprios.
- Se uma fase não couber em uma execução delimitada do implement, registre o tamanho no resultado mensurável; não subdivida as fases originárias.

Guardrails de nomenclatura (obrigatórios):
- Mantenha o prefixo "User Story N -".
- Inclua "Fase N — <nome>" no título.
- O número da fase, o da user story e a prioridade devem coincidir: Fase 1 → User Story 1 → P1.
- Use "Fase" em português; não misture com "Phase".
- Nunca omita "Fase" do título.
- Não coloque o marcador apenas no corpo da user story.

### User Story 1 - Fase 1 — Procedimento com dono único de modulação e build no estado da base (Priority: P1)
- Objetivo: tornar a modulação uma responsabilidade única no procedimento empacotado, com o contexto de tipo, pai, destino do domínio e sandbox explícito.
- Entra: prompt dedicado de modulação; atualização do mapa, da ordem e do inventário; referências nos prompts de comando, execução, verificação e relatório; testes de contrato e contagem publicada; preservação do comportamento de `moduleType`.
- Fica para a fase seguinte: a atualização da estrutura, da linha do tempo e do glossário do README.
- Resultado mensurável: o procedimento tem um prompt de modulação próprio; o inventário passa a 30 arquivos, 24 Markdown, 6 JSON, 20 documentos e distribuição 2/8/10/6/4; os prompts consumidores referenciam o novo dono; os testes de contrato não pioram em relação à base.
- Aceite: o prompt de modulação distingue `targetDomainDir` de `outputDirectory` (pasta de saída); o caminho root/child está correto na execução, verificação e relatório; não há contradição root-only (que trate só a raiz); o build fica no estado da base ou melhor.

### User Story 2 - Fase 2 — README: estrutura, linha do tempo e glossário (Priority: P2)
- Objetivo: atualizar a estrutura pública do README para refletir o novo prompt e as novas contagens.
- Entra: tabela de tecnologias; visão geral da linha do tempo; contagens da cadeia de prompts; lista dos documentos na ordem; glossário.
- Fica para a fase seguinte: a descrição da pasta de prompts e a seção de modulação.
- Resultado mensurável: o README declara 20 documentos, 30 arquivos, 24 Markdown, 2/8/10/6/4 e o novo prompt na posição correta da ordem e do glossário.
- Aceite: as contagens do README batem com a árvore e com o mapa; não há referência antiga a 19 documentos ou 29 arquivos nesses pontos.

### User Story 3 - Fase 3 — README: pasta de prompts e seção de modulação (Priority: P3)
- Objetivo: explicar, na documentação pública, que a modulação tem um prompt dedicado e uma fronteira clara em relação à formação do contrato.
- Entra: descrição da pasta de prompts; descrição do 02-procedimento-do-agente; seção de modulação; fronteira das regras de formação do contrato; teste de consistência da seção.
- Fica para a fase seguinte: a seção da flag `moduleType`, a allowlist e o grafo de dependências.
- Resultado mensurável: o README cita o prompt dedicado e o estado `modulo_resolvido`; a seção de modulação cita `targetDomainDir`; a fronteira com o contrato fica explícita.
- Aceite: as seções não duplicam a regra; o teste de consistência da seção de modulação passa.

### User Story 4 - Fase 4 — README: flags, allowlist e grafo (Priority: P4)
- Objetivo: alinhar a referência da flag `moduleType`, a nota de `entity_name` (nome da entidade) e o grafo de dependências ao novo dono da modulação.
- Entra: seção da flag `moduleType`; nota de derivação de `entity_name`; grafo de dependências.
- Fica para a fase seguinte: as contagens de build e o sanity check.
- Resultado mensurável: a seção da flag declara a resolução e a dependência do contexto; a nota cita a seção correta da allowlist; o grafo usa `targetDomainDir` e o prompt dedicado.
- Aceite: a documentação da flag, da allowlist e do grafo fica coerente entre si e com o procedimento.

### User Story 5 - Fase 5 — README: build e sanity check (Priority: P5)
- Objetivo: atualizar as referências de build e de verificação do JAR instalado para a nova contagem de arquivos do procedimento.
- Entra: regras estruturais do build; sanity check completo.
- Fica para a fase seguinte: não há fase seguinte; esta é a fase final.
- Resultado mensurável: o README cita 30 arquivos de procedimento nos dois pontos; não há referência antiga a 29.
- Aceite: as referências de build e sanity check batem com a árvore e com o inventário.

A spec criada pelo /speckit.specify preenche User Scenarios & Testing, Requirements, Success Criteria e Assumptions; não omita Assumptions.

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
| Modulação | Forma de dividir a aplicação em módulos. | Seção 2 e Fase 1. |
| moduleType | Opção que escolhe o tipo de módulo: raiz ou filho. | Seção 2 e Fase 1. |
| targetDomainDir | Pasta do domínio dentro do projeto pai. | Seção 2 e Fase 1. |
| Sandbox | Pasta temporária isolada onde o módulo filho é gerado. | Seção 2 e Fase 1. |
| Procedimento empacotado | Conjunto de instruções que o agente lê do JAR. | Seção 2 e Fase 1. |
| Agente de código | Programa que lê o procedimento e executa a geração. | Seção 2. |
| JAR | Arquivo empacotado do archetype. | Seção 2. |
| Contrato | JSON que descreve a entidade e os campos. | Seção 2. |
| Gate | Verificação obrigatória antes de seguir. | Seção 2. |
| README | Documentação pública do projeto. | Seção 2 e Fases 2 a 5. |
| Módulo raiz | Projeto que recebe domínios filhos. | Seção 2 e Fase 1. |
| Módulo filho | Domínio gerado dentro de um módulo raiz. | Seção 2 e Fase 1. |
| modulo_resolvido | Estado com tipo, pai, destino do domínio e sandbox. | Seção 2 e Fase 1. |
| Prompt | Instrução que o agente segue. | Seção 1 e Fase 1. |
| Pós-processador | Script que ajusta arquivos depois da geração. | Seção 1. |
| Catálogo | Lista de flags do archetype. | Seção 1. |
| Template de contrato | Modelo JSON de contrato. | Seção 1. |
| Maven Archetype | Molde que gera projetos Java a partir de um modelo. | Seção 2. |
| Spec | Especificação da feature. | Seção 2. |
| Suíte | Conjunto de testes. | Seção 2. |
| Base vermelha | Base com testes falhando. | Seção 2. |
| Inventário | Lista completa de arquivos do procedimento. | Seção 6. |
| Allowlist | Lista de permissões. | Seção 6. |
| Sanity check | Verificação rápida de sanidade. | Seção 6. |

Metadiretrizes para o Specify (não são requisitos do produto):
- Identidade da feature (não é um requisito do produto): o usuário forneceu explicitamente `GIT_BRANCH_NAME: 027-separando-responsabilidade-de-modulacao-no-pre-processamento` e `SPECIFY_FEATURE_DIRECTORY: specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento`; use exatamente esses valores e não gere short name nem numeração próprios.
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
- Aplique os guardrails de nomenclatura; a lógica de faseamento depende de Fase no título.