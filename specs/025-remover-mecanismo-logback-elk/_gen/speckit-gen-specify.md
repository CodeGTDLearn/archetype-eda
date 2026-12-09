/speckit.specify

1. Demanda

Remover por completo o suporte a Logback e ELK (Elasticsearch, Logstash e Kibana: três ferramentas usadas para coletar, armazenar e visualizar logs) do archetype (molde de projeto que gera outros projetos). A remoção abrange o catálogo de flags (opções de ativação), os templates (arquivos-modelo), o pós-processador (script que ajusta a árvore gerada), os testes, as fixtures (cenários de geração) e a documentação.

O resultado deve ser um archetype que não anuncia, não gera e não testa Logback/ELK. O tema log fica registrado apenas como trabalho futuro. Nenhuma flag nova de log será criada nesta entrega.

2. Contexto do produto e compatibilidade (detectado)

- Produto/domínio: archetype Maven (modelo de projeto Java) que gera módulos de API Spring Boot; o catálogo de flags define capacidades opcionais; o pós-processador ajusta a árvore gerada; as fixtures provam a geração; o README publica as contagens do catálogo, dos filesets e dos fragmentos.
- Usuários e papéis: mantenedor do archetype (remove a capacidade e mantém o build verde); operador (gera módulos e deixa de ver as flags de log); desenvolvedor (recebe o módulo gerado e usa o logging padrão do Spring Boot).
- Funcionalidades existentes relevantes: ativação por flags, catálogo em XML, filesets (agrupamentos que mapeiam arquivos-modelo), pós-processador em Groovy, matriz de fixtures, suítes de contrato e documentação pública.
- Termos e glossário: archetype, flag, catálogo, fileset, pós-processador, fixture, módulo gerado, procedimento empacotado, ELK, Logback, constitution (documento de princípios do projeto).
- Regras e restrições: toda capacidade opcional fica atrás de uma flag; as contagens publicadas são guardadas por testes; o build usa Maven; a documentação histórica não é reescrita; a remoção não pode reintroduzir a capacidade por outro nome.
- Limites de compatibilidade: as cinco flags removidas deixam de existir no contrato público `-D`; a geração continua sem Logback/ELK; os demais comportamentos e flags permanecem inalterados; os módulos gerados continuam compilando e usando o logging padrão do Spring Boot.
- Precedentes de sucesso e aceite: a feature 024 removeu o JWT do catálogo, templates, pós-processador, fixtures e documentação, com contagens guardadas e build verde; as features 016 e 017 mostram o padrão de contagem e de registro histórico.
- Non-goals e premissas: não implementar logging nesta entrega; não reescrever specs, assessments ou bugs históricos; não tocar no grafo gerado (`graphify-out/`); não criar flag substituta.
- Fontes: `specs/024-remover-mecanismo-autenticacao-jwt/spec.md`, `specs/017-recompose-procedure-files/spec.md`, `specs/016-remove-legacy-redirect/spec.md`, `README.md`, `.specify/memory/constitution.md`, `pom.xml`, `.github/workflows/ci.yml` e a árvore de `src/main/resources`.
- Lacunas: nenhuma lacuna crítica identificada.

3. Objetivo e valor

O mantenedor do archetype precisa retirar uma capacidade que não será usada agora. Isso evita prometer logging pronto, reduz a superfície de manutenção e libera a equipe para prioridades anteriores. No futuro, quando o projeto tiver suporte a log, a capacidade poderá ser planejada de forma limpa, sem herdar uma implementação incompleta.

4. Atores

- Mantenedor do archetype: remove artefatos, flags, testes e menções; mantém o build e as guardas verdes.
- Operador: executa a geração e não encontra mais as flags de Logback/ELK.
- Desenvolvedor: recebe um módulo sem configuração de Logback/ELK e usa o logging padrão do Spring Boot.
- Agente de build/CI: executa as suítes e confere as contagens publicadas.

5. Resultado esperado

- O catálogo passa a ter 29 flags e 15 filesets, sem as cinco flags de Logback/ELK.
- O pós-processador passa a ter 52 fragmentos: 12 de body, 19 de variables, 4 de generators e 17 de snippets.
- A árvore de templates passa a ter 96 arquivos.
- A matriz de fixtures passa a ter 24 cenários.
- O README publica 29 flags, 15 filesets, 52 fragmentos e 96 templates; as seções técnicas não citam Logback/ELK.
- O módulo gerado não contém arquivos, dependências ou configuração de Logback/ELK.
- O roadmap mostra log apenas como trabalho futuro; a constitution passa para a versão 1.2.0.

6. Escopo

- Incluído: remover os 12 artefatos Logback/ELK da árvore gerada; remover a pasta ELK e o compose ELK; ajustar o Docker; remover as cinco flags do catálogo; remover cinco fragmentos de variables, dois snippets e dois fragmentos de body; ajustar o compositor e o harness; remover as dependências Logback do pom gerado; atualizar as contagens e guardas das suítes; remover as duas fixtures exclusivas; limpar as fixtures restantes; reconciliar o README técnico; mover o log para o roadmap futuro; emendar a constitution; apagar a imagem de escala de log.
- Fora de escopo: implementar logging; criar flag nova; reescrever specs, assessments ou bugs históricos; atualizar `graphify-out/`; alterar outras flags ou comportamentos; mexer em segredos, SQL de demonstração ou Docker não relacionado a ELK.
- Premissas: os 15 filesets restantes serão renumerados para manter a sequência contígua; a fixture `full/` continua como "tudo ligado", agora sem Logback/ELK; a constitution será emendada de 1.1.0 para 1.2.0; não existe lint neste projeto; o graphify será atualizado manualmente pelo usuário.

7. Faseamento

Diretriz de modelagem da especificação (não é um requisito do produto):
- Estruture a especificação em 5 fases ordenadas.
- Cada fase deve virar uma user story independente, com título no formato "User Story N - Fase N — <nome> (Priority: PN)".
- Não crie uma seção "Fases" fora do template; a fase é a própria user story.
- Cada fase deve ser implementável, testável e demonstrável isoladamente, sem depender de fases futuras.
- A Fase 1 é o MVP: a menor fatia que entrega valor de ponta a ponta.
- As fases seguintes são incrementos coesos; não repita o escopo de fases anteriores.
- Cada fase declara: objetivo, o que entra, o que fica para a fase seguinte, resultado mensurável e critérios de aceite próprios.
- Preserve os nomes e a ordem das fases na especificação gerada.

Guardrails de nomenclatura (obrigatórios):
- Mantenha o prefixo "User Story N -".
- Inclua "Fase N — <nome>" no título.
- Use "Fase" em português; não misture com "Phase".
- O número da fase, o da user story e a prioridade devem coincidir: Fase 1 → User Story 1 → P1.
- Nunca omita Fase do título.
- Não coloque o marcador apenas no corpo da user story.

### User Story 1 - Fase 1 — Artefatos Logback/ELK fora da árvore gerada (Priority: P1)

**Objetivo**: fazer a árvore gerada nascer sem arquivos de configuração, pastas ou dependências de Logback/ELK.

**Depende de**: —.

**Entra**:
- Remover os 12 artefatos Logback/ELK: `logback-spring.xml`, `logback-test.xml`, os sete XML de `logback-spring-config/`, os dois arquivos de `ELK/logstash_config/` e `docker/elk-compose.yml`.
- Remover as referências de ELK do Dockerfile e dos composes Docker, incluindo a rede `api-elk-net`.
- Remover os dois includes de arquivos Logback dos filesets existentes.
- Apagar os filesets 01 e 07 e renumerar os 15 filesets restantes para `01`–`15`.
- Apagar as fixtures `logback-console-granular/` e `logback-no-elk/` e ajustar a contagem de 26 para 24.
- Remover as asserções de ausência de Logback/ELK das fixtures `minimal`, `defaults-only` e `basic`.
- Atualizar as contagens de filesets e templates nas suítes de contrato.
- Remover as menções de Log Management, ELK, Kibana e Advanced Logging do README gerado.

**Fica para a fase seguinte**: as cinco flags do catálogo, o pós-processamento, as propriedades inertes das fixtures, a prosa técnica do README e o roadmap/constitution.

**Resultado mensurável**: 96 arquivos em `archetype-resources`, 15 filesets contíguos, 24 fixtures e nenhum arquivo Logback/ELK na árvore gerada.

**Aceite**: a árvore gerada não contém arquivos, pastas ou referências Docker de Logback/ELK; os 15 filesets estão contíguos; as 24 fixtures continuam válidas; a fatia de build da fase passa.

### User Story 2 - Fase 2 — Flags e pós-processamento de log removidos (Priority: P2)

**Objetivo**: retirar as cinco flags e todo o código de pós-processamento que poda arquivos de log.

**Depende de**: Fase 1.

**Entra**:
- Apagar as propriedades `enable_logback_support`, `logback_console_type`, `enable_logback_appender_smtp`, `enable_logback_appender_file` e `enable_api_cpanel_elk_log_system` do catálogo e do agregador.
- Apagar os cinco fragmentos de variables correspondentes.
- Apagar os snippets 13 e 17 e as suítes `SnippetCpanelTest` e `SnippetLogbackTest`; remover as entradas do runner.
- Apagar os fragmentos de body 08 e 15; remover suas entradas do compositor, do harness e das suítes de body.
- Remover as dependências `logstash-logback-encoder` e `janino` do pom gerado.
- Remover as cinco flags da assinatura da fixture `full`.
- Atualizar as contagens de flags e fragmentos nas suítes e no README.

**Fica para a fase seguinte**: a limpeza das propriedades inertes das 19 fixtures e a linha da fixture `full` no índice.

**Resultado mensurável**: 29 flags, 29 propriedades, 52 fragmentos (12/19/4/17), 17 snippets e nenhuma dependência Logback no pom gerado.

**Aceite**: o catálogo tem 29 flags e 29 fragmentos; o pós-processador tem 52 fragmentos; a fixture `full` não lista as cinco flags; a fatia de build da fase passa.

### User Story 3 - Fase 3 — Matriz de fixtures sem resíduos (Priority: P3)

**Objetivo**: remover as cinco flags inertes das fixtures restantes.

**Depende de**: Fase 2.

**Entra**:
- Remover as cinco linhas de flags de 19 arquivos `archetype.properties`.
- Remover as cinco flags da linha da fixture `full` no índice da matriz.

**Fica para a fase seguinte**: a prosa técnica do README e o roadmap/constitution.

**Resultado mensurável**: nenhuma fixture declara as cinco flags; a matriz continua com 24 cenários.

**Aceite**: a busca por `logback`, `elk` ou `ELK` nos `archetype.properties` e no índice fica vazia; `FixturesMatrixTest` passa.

### User Story 4 - Fase 4 — README técnico reconciliado (Priority: P4)

**Objetivo**: alinhar as contagens e os exemplos técnicos do README com o estado real do projeto.

**Depende de**: Fase 2.

**Entra**:
- Atualizar catálogo, filesets, entidades, bodies, variables e snippets nas seções de anatomia, montagem e acréscimo de flags.
- Atualizar a lista de lacunas do catálogo.
- Trocar os exemplos Logback/ELK por exemplos de Docker/binding.
- Remover as flags Logback/ELK da tabela de camadas, da seção de observabilidade e do grafo de dependências.
- Remover a menção a Logback da seção de testabilidade.

**Fica para a fase seguinte**: o roadmap e a constitution.

**Resultado mensurável**: o README publica 29 flags, 15 filesets, 44 entidades, 12 bodies, 19 variables e 17 snippets; a faixa técnica não contém Logback/ELK.

**Aceite**: a busca de termos Logback/ELK na faixa técnica fica vazia; `ReadmeConsistencyTest` passa.

### User Story 5 - Fase 5 — Roadmap e constitution com o log no futuro (Priority: P5)

**Objetivo**: registrar o log apenas como trabalho futuro e retirar a promessa atual da constitution.

**Depende de**: Fase 2.

**Entra**:
- Remover o bloco `- [x] Log` das tarefas concluídas.
- Substituir o bloco `11. Log` da programação futura por `11. Log (futuro - não implementado)`, sem o fluxo ELK.
- Apagar `assets/log-scale.png`.
- Emendar a constitution para retirar Logback/ELK da stack atual, registrar a emenda e elevar a versão para 1.2.0.

**Fica para a fase seguinte**: não há; a entrega é final.

**Resultado mensurável**: o roadmap só cita log como futuro; a constitution está em 1.2.0; a imagem não existe; o build completo passa.

**Aceite**: não há `[x] Log`, `Fluxo do ELK` ou `log-scale`; a constitution registra a remoção; o build completo passa.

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
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo. | Seções 1, 2 e 3 |
| Flag | Opção de ativação passada na linha de comando; liga ou desliga uma capacidade. | Seções 1, 2 e 5 |
| Catálogo | Lista oficial das flags, com valor padrão e validação. | Seções 2 e 5 |
| Fileset | Agrupamento que mapeia arquivos-modelo para a árvore do projeto gerado. | Seções 2 e 5 |
| Pós-processador | Script que apaga, renomeia ou ajusta arquivos depois da geração. | Seções 1, 2 e 5 |
| Fixture | Cenário de teste que combina flags e verifica o projeto gerado. | Seções 1, 2 e 5 |
| Módulo gerado | Projeto final entregue ao operador e ao desenvolvedor. | Seções 2, 3 e 5 |
| Logback | Biblioteca de logging que registra mensagens do sistema. | Seções 1 e 5 |
| ELK | Conjunto Elasticsearch, Logstash e Kibana para coletar, armazenar e visualizar logs. | Seções 1 e 5 |
| Constitution | Documento de princípios e restrições do projeto. | Seções 2, 5 e 6 |
| Maven | Ferramenta que compila, testa e empacota projetos Java. | Seção 2 |
| JAR | Arquivo compactado que reúne o archetype e seus recursos. | Seção 2 |

Metadiretrizes para o Specify (não são requisitos do produto):
- Identidade da feature (não é um requisito do produto): o usuário forneceu explicitamente `GIT_BRANCH_NAME: 025-remover-mecanismo-logback-elk` e `SPECIFY_FEATURE_DIRECTORY: specs/025-remover-mecanismo-logback-elk`; use exatamente esses valores e não gere short name nem numeração próprios.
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
- Aplique os guardrails de nomenclatura; a lógica de faseamento depende de Fase/Phase no título.
