/speckit.specify

1. Demanda

O módulo filho do tipo `domain-child` apresenta dois comportamentos errados na cópia seletiva para o projeto pai. Primeiro, a classe de inicialização do filho, `ApiStarter.java`, é copiada para dentro da pasta do domínio no pai; ela não pode ficar lá. Segundo, a pasta `config/` do domínio é descartada; ela pertence ao domínio e precisa ser copiada inteira, com seus testes.

A correção deve fazer a cópia consultar uma política de exclusões declarada em um único lugar, avaliada a partir da raiz do sandbox, em vez de um filtro fixo que corta qualquer pasta chamada `config`. A política mantém fora os artefatos de identidade do filho e preserva o conteúdo do domínio.

A entrega é dividida em quatro fases: a política declarada, a cópia guiada por ela, o README da modulação e o procedimento empacotado. Os testes e a documentação devem refletir o novo comportamento, e as proteções existentes da cópia devem continuar iguais.

2. Contexto do produto e compatibilidade (detectado)

- Produto/domínio: o EDA Archetype é um molde que gera aplicações organizadas por domínio. A modulação por domínio permite um módulo raiz (`domain-root`) e módulos filhos (`domain-child`).
- Usuários e papéis: mantenedor do archetype, que define a política e aprova a documentação; agente de código, que executa a cópia e atualiza a documentação; operador, que gera o módulo filho e confere o resultado; time que usa o módulo gerado.
- Funcionalidades existentes relevantes: a flag `moduleType` escolhe o tipo de módulo; os quatro tipos reservados são recusados; o filho nasce em sandbox e é copiado para o pai; a cópia inclui o domínio, os testes Java, os recursos de teste e o contrato; hoje a documentação pública declara as exclusões `pom.xml`, `ApiStarter.java` e `config/**`; o contrato é namespaced; hash, lock, journal e rollback protegem a cópia.
- Termos e glossário: módulo, domínio, módulo raiz, módulo filho, sandbox, cópia seletiva, política de exclusões, contrato, pós-processador, procedimento empacotado, agente de código.
- Regras e restrições: preservar o comportamento de `moduleType`; o procedimento empacotado é a fonte da verdade; o README é a documentação pública oficial; não alterar o catálogo nem os templates de contrato; não corrigir problemas pré-existentes fora do escopo; toda capacidade opcional é controlada por flag; os artefatos seguem a convenção de nomes do projeto.
- Limites de compatibilidade: a cópia mantém os mesmos destinos (domínio, testes Java, recursos de teste e contrato); os códigos de aborto existentes continuam válidos; hash, lock, journal e rollback não mudam; as contagens públicas e o catálogo não mudam; o pai continua sem o `pom.xml` e sem o `ApiStarter.java` do filho; o `config/` do domínio passa a ser copiado.
- Precedentes de sucesso e aceite: a feature 026 (modulação de domínio); a feature 027 (responsabilidade de modulação no procedimento); os testes de contrato do procedimento; os testes de consistência do README; a Constitution do projeto.
- Non-goals e premissas: não implementar `maven-*` nem `microservice-*`; não redesenhar sandbox, lock, journal ou rollback; não criar configuração global fora dos domínios; não remover código morto nem atualizar specs históricas; cada domínio tem sua própria pasta `config/`.
- Fontes: README.md, seção de modulação de domínio; specs/026-monolith-modular-domain-modulation-support/spec.md; specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/spec.md; .specify/memory/constitution.md; .specify/init-options.json; .specify/extensions.yml; .specify/extensions/git/extension.yml; .specify/extensions/git/git-config.yml.
- Lacunas: não identificado.

3. Objetivo e valor

Para o mantenedor e o agente de código, o valor é ter uma única política de exclusões, explícita e testável, no lugar de um filtro fixo. Para o operador e o time, o valor é um módulo filho correto, que leva a configuração do domínio e não leva a classe de inicialização do filho. Para a documentação, o valor é o README e o procedimento descreverem o comportamento real.

4. Atores

- Mantenedor do archetype: define a política de exclusões e aprova a documentação.
- Agente de código: executa a cópia seletiva e atualiza o README e o procedimento.
- Operador: gera o módulo filho e verifica o resultado no projeto pai.
- Time que usa o módulo: consome o domínio com a sua configuração.

5. Resultado esperado

- O módulo filho copiado para o pai contém a pasta `config/` do domínio e os testes correspondentes.
- O módulo filho não contém o `ApiStarter.java` do filho na pasta do domínio.
- A cópia consulta uma política declarada de exclusões, avaliada a partir da raiz do sandbox.
- O README e o procedimento descrevem a nova regra.
- Os testes de regressão cobrem os dois sintomas.
- Hash, lock, journal e rollback continuam funcionando.

6. Escopo

- Incluído: a política declarada de exclusões; a cópia guiada por ela; a preservação do `config/` do domínio; a exclusão do `ApiStarter.java`; o README; o procedimento; os testes de regressão.
- Fora de escopo: os tipos reservados `maven-*` e `microservice-*`; o catálogo e os templates de contrato; o redesenho do sandbox, lock, journal e rollback; a configuração global fora dos domínios; a remoção de código morto; a atualização de specs históricas.
- Premissas: cada domínio tem a sua própria pasta `config/`; uma configuração global futura ficaria na raiz do projeto, fora dos domínios; a documentação pública é o README e o procedimento empacotado; a base de testes atual é o critério de não regressão.

7. Faseamento

Diretriz de modelagem da especificação (não é um requisito do produto):
- Estruture a especificação em quatro fases ordenadas.
- Cada fase deve virar uma user story independente, com título no formato "User Story N - Fase N — <nome> (Priority: PN)", preservando o prefixo padrão do template.
- Não crie uma seção "Fases" fora do template; a fase é a própria user story.
- Cada fase deve ser implementável, testável e demonstrável isoladamente, sem depender de fases futuras.
- As fases seguintes são incrementos coesos; não repita o escopo de fases anteriores.
- Cada fase declara: objetivo, o que entra, o que fica para a fase seguinte, resultado mensurável e critérios de aceite próprios.
- Preserve os nomes e a ordem das fases na especificação gerada.

Guardrails de nomenclatura (obrigatórios):
- Mantenha o prefixo "User Story N -".
- Inclua "Fase N — <nome>" no título.
- Use "Fase" em português; não misture idiomas no marcador.
- Exemplo: ### User Story 1 - Fase 1 — Política declarada de exclusões (Priority: P1)
- O número da fase, o da user story e a prioridade devem coincidir: Fase 1 → User Story 1 → P1.
- Nunca omita Fase do título.
- Não coloque o marcador apenas no corpo da user story.

### User Story 1 - Fase 1 — Política declarada de exclusões (Priority: P1)

Como mantenedor do archetype, quero que a política de exclusões da cópia seletiva esteja declarada em um único lugar, para que o comportamento do módulo filho não dependa de filtros espalhados.

**Objetivo**: declarar o que é identidade do filho e o que é conteúdo do domínio.

**Entra**: a lista de exclusões passa a ter nove padrões; o padrão `config/**` sai; o `ApiStarter.java` vira um padrão que vale em qualquer nível; os recursos de identidade de `src/test/resources` entram na lista; o teste da política acompanha a mudança.

**Fica para a fase seguinte**: a cópia passa a consumir a política.

**Resultado mensurável**: a lista tem nove padrões; o padrão `config/**` não existe; o teste da política passa.

**Aceite**: a lista contém nove padrões; o teste da política passa; nenhum comportamento de cópia muda nesta fase.

### User Story 2 - Fase 2 — Cópia seletiva guiada pela política (Priority: P2)

Como operador, quero que a cópia do módulo filho use a política declarada, para que o `ApiStarter.java` fique fora e o `config/` do domínio seja copiado.

**Objetivo**: aplicar a política à cópia do domínio e das árvores de teste e corrigir os dois sintomas.

**Entra**: a política é avaliada a partir da raiz do sandbox; a cópia do domínio e das árvores de teste consulta a política; a chamada do fluxo recebe a lista declarada; os testes do módulo filho cobrem o `ApiStarter.java` fora e o `config/` dentro.

**Fica para a fase seguinte**: a documentação pública.

**Resultado mensurável**: o `ApiStarter.java` do filho não aparece no pai; a pasta `config/` do domínio e os seus testes aparecem; as três asserções novas falham no comportamento anterior e passam depois; a suíte completa passa.

**Aceite**: os testes do fluxo do módulo filho passam; o teste da política passa; nenhuma regressão nas demais suítes.

### User Story 3 - Fase 3 — README da modulação (Priority: P3)

Como leitor da documentação pública, quero que a seção de modulação de domínio descreva a nova regra, para não seguir uma instrução errada.

**Objetivo**: alinhar o README ao novo comportamento.

**Entra**: a seção de modulação de domínio passa a listar duas exclusões (`pom.xml` e `**/ApiStarter.java`), usa o rótulo "exclusões do filho" e registra que o `config/` viaja com o domínio.

**Fica para a fase seguinte**: o procedimento empacotado.

**Resultado mensurável**: a seção cita `**/ApiStarter.java`, não cita `config/**` e usa o rótulo definido; o teste de consistência do README passa.

**Aceite**: a leitura da seção confirma a regra; o teste de consistência do README passa.

### User Story 4 - Fase 4 — Procedimento empacotado (Priority: P4)

Como agente de código, quero que o procedimento empacotado verifique a nova regra, para validar o módulo filho corretamente.

**Objetivo**: alinhar a verificação do procedimento ao novo comportamento.

**Entra**: a seção de verificação por tipo de módulo passa a declarar que o pai não recebe `pom.xml` nem `ApiStarter.java` e que o `config/` viaja com o domínio.

**Fica para a fase seguinte**: não há; esta é a última fase.

**Resultado mensurável**: a seção de verificação não cita `config/**`; os testes de contrato do procedimento passam.

**Aceite**: a seção descreve a regra; os testes de contrato do procedimento passam.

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
| Módulo | Parte separada da aplicação, com uma responsabilidade própria. | Seções 2 e 5 |
| Domínio | Área de negócio que agrupa as regras e os dados de um assunto. | Seções 1 e 2 |
| Módulo raiz | Projeto principal que recebe os domínios filhos. | Seção 2 |
| Módulo filho | Domínio gerado dentro do módulo raiz. | Seções 1 e 2 |
| Sandbox | Pasta temporária isolada onde o módulo filho é gerado antes da cópia. | Seções 2 e 5 |
| Cópia seletiva | Cópia de apenas uma parte dos arquivos do sandbox para o pai. | Seção 2 |
| Política de exclusões | Lista declarada que diz o que não deve ser copiado. | Seções 1 e 2 |
| Contrato | Arquivo que descreve a entidade e os seus campos. | Seção 2 |
| Pós-processador | Script que ajusta os arquivos depois da geração. | Seção 2 |
| Procedimento empacotado | Conjunto de instruções que o agente lê para executar a geração. | Seções 2 e 6 |
| Agente de código | Programa que lê o procedimento e executa a geração. | Seção 2 |
| `ApiStarter.java` | Classe de inicialização do módulo filho. | Seções 1 e 5 |
| `config/` | Pasta de configuração que pertence ao domínio. | Seções 1 e 5 |

Metadiretrizes para o Specify (não são requisitos do produto):
- Identidade da feature (não é um requisito do produto): o usuário forneceu explicitamente `GIT_BRANCH_NAME: 029-monolith-modular-domain-modulation-refactoring` e `SPECIFY_FEATURE_DIRECTORY: specs/029-monolith-modular-domain-modulation-refactoring`; use exatamente esses valores e não gere short name nem numeração próprios.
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
