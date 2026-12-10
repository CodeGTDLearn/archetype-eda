/speckit.specify

1. Demanda
Adicionar ao archetype (modelo que gera um projeto completo a partir de um molde) o tipo de modulação `moduleType` (flag = opção de configuração passada na linha de comando), com default `domain-root` e seis valores: `domain-root`, `domain-child`, `maven-root`, `maven-child`, `microservice-root` e `microservice-child`. Apenas `domain-root` e `domain-child` são implementados; os outros quatro são recusados com mensagem clara, sem criar um novo código de parada dura. O projeto gerado como raiz (`domain-root` = módulo raiz de um domínio) passa a declarar `<edaModuleType>domain-root</edaModuleType>` no pom (arquivo de configuração do Maven, a ferramenta que compila e empacota projetos Java) e a varrer o pacote base inteiro (pacote base = prefixo comum dos pacotes Java do projeto), para enxergar os domínios-filho irmãos.

O `domain-child` (módulo de domínio que nasce dentro de um root) gera em uma pasta temporária isolada (sandbox = pasta onde o módulo nasce antes da cópia) e copia para o projeto pai apenas o código do domínio, os testes de modelo e os testes de schema (testes que conferem o contrato contra o código gerado), além do contrato (arquivo JSON que descreve a entidade e os campos) namespaced em `src/test/resources/contracts/<domínio>/contract.json`. A cópia preserva o conteúdo exato e confere um hash (resumo digital do conteúdo de um arquivo); lock (arquivo que impede duas execuções ao mesmo tempo), journal (registro em disco do que a execução criou, usado para desfazer) e rollback (desfazer o que a execução criou) protegem contra interrupção e cópia parcial. O filho nasce com o pacote do pai, o `ContractJson.CONTRACT_RESOURCE` apontando para o caminho namespaced e um relatório final que lista os passos manuais.

O procedimento empacotado (conjunto de instruções que o agente de IA segue; agente de IA = programa que lê o procedimento e executa a geração) passa a inferir o tipo pelo contexto do destino, validar os valores, montar o comando com `-DmoduleType`, executar o filho a partir da raiz do pai e verificar as duas árvores de teste. A documentação pública publica os seis valores, as contagens novas de flags, entidades e fragmentos, e os cenários de aceite E (raiz + filho) e F (abortos).

2. Contexto do produto e compatibilidade (detectado)
- Produto/domínio: archetype Maven que gera projetos Java de um domínio. O produto tem três camadas: o catálogo de flags, os templates e o pós-processador (script que roda depois da geração e ajusta os arquivos criados). O módulo gerado e o procedimento empacotado são as entregas visíveis ao operador.
- Usuários e papéis: mantenedor do archetype (configura catálogo, pós-processador, testes e documentação); operador (escolhe o tipo de módulo e gera o projeto); agente de IA (lê o procedimento, infere e monta o comando); desenvolvedor (recebe o módulo no projeto pai e conclui os passos manuais).
- Funcionalidades existentes relevantes: catálogo com 29 flags e 29 propriedades; matriz de 24 fixtures (fixture = cenário de geração usado nos testes de integração); pós-processador com 52 fragmentos; procedimento em 29 arquivos (23 Markdown e 6 JSON na distribuição 2/7/10/6/4); contrato com testes de schema; 45 suítes de teste no runner Groovy.
- Termos e glossário: monolito modular (aplicação única dividida em módulos internos); application name (identidade estável do app); package base; entity package (sufixo do pacote da entidade); `domain-root`; `domain-child`; sandbox.
- Regras e restrições: o Princípio I da constitution exige uma flag para toda capacidade opcional; o Princípio II exige prefixo e sufixo fixos nos artefatos de extensão; o Princípio III exige pacote por funcionalidade no código gerado; o Princípio VI exige reinstalação limpa antes de culpar o código; o JWT não faz parte da stack; o logging é o padrão do Spring Boot; o projeto adota mantenedor único para aprovar emendas.
- Limites de compatibilidade: o `domain-root` mantém o fluxo atual e o caminho atual do contrato; raízes antigas sem o marcador são recusadas e exigem ajuste manual; a matriz continua com 24 fixtures; o procedimento continua com 29 arquivos; as contagens finais são 30 flags, 45 entidades e 74 fragmentos (19/23/8/24).
- Precedentes de sucesso e aceite: a spec 017 recompor o procedimento em 29 arquivos; a spec 024 remover o JWT com fases e contadores; a spec 025 remover Logback/ELK mantendo 24 fixtures. Todas usaram fases com resultado mensurável e bateria final.
- Non-goals e premissas: os tipos `maven-root`, `maven-child`, `microservice-root` e `microservice-child` ficam reservados; não há conexão automática de rotas ou beans; o schema do banco é manual; raízes antigas não são migradas; não há rollback automático quando `mvn -q test-compile` falha; o pai precisa de `spring-boot-starter-test` e H2.
- Fontes: `README.md`; `.specify/memory/constitution.md` (versão 1.2.0); `specs/017-recompose-procedure-files/spec.md`; `specs/024-remover-mecanismo-autenticacao-jwt/spec.md`; `specs/025-remover-mecanismo-logback-elk/spec.md`.
- Lacunas: não identificado.

3. Objetivo e valor
O mantenedor ganha uma forma segura de gerar domínios filhos dentro de um projeto raiz, sem duplicar o pom, sem sobrescrever código existente e sem deixar lixo quando algo falha. O operador ganha uma escolha explícita de topologia (`moduleType`), com recusa clara para o que ainda não existe. O desenvolvedor recebe o domínio já no pacote do pai, com o contrato no caminho namespaced e um relatório que diz o que ainda é manual. O agente de IA ganha um procedimento que infere o tipo, valida antes de executar e verifica o resultado.

4. Atores
- Mantenedor do archetype: mantém o catálogo, o pós-processador, as suítes e a documentação pública.
- Operador: informa o tipo de módulo, executa a geração e confere o relatório final.
- Agente de IA: lê o procedimento, infere o tipo pelo destino, monta o comando e classifica os entregáveis.
- Desenvolvedor do módulo gerado: recebe o domínio no projeto pai e conclui a conexão de rotas, beans e schema.

5. Resultado esperado
- Um projeto gerado como `domain-root` declara `<edaModuleType>domain-root</edaModuleType>` no pom e varre o pacote base inteiro na classe de inicialização.
- Um `domain-child` copia apenas o domínio, as duas árvores de teste e o contrato namespaced; o pai não ganha `pom.xml`, `ApiStarter.java` nem `config/**` do filho.
- O contrato do filho fica em `src/test/resources/contracts/<domínio>/contract.json`, com o `package` do pai e o `ContractJson.CONTRACT_RESOURCE` namespaced.
- Os quatro tipos reservados abortam com `ERRO [<valor>] MOD-10`; um valor fora da lista aborta com `MOD-11`; pai inválido, sandbox inválido e conflito de alvo têm mensagens próprias.
- O sandbox só é removido quando o caminho é seguro; em aborto, o pai fica inalterado; o lock só é removido pela execução que o criou.
- O procedimento descreve a inferência, a validação, o comando, o diretório de execução, a verificação e o relatório para os dois tipos.
- A documentação pública e as contagens ficam consistentes com o novo catálogo.

6. Escopo
- Incluído: a flag pública `moduleType` com os seis valores e default `domain-root`; o marcador `<edaModuleType>` no pom gerado; a varredura do pacote base no root; o despacho por tipo no pós-processador; o fluxo `domain-child` com descoberta do pai, sandbox, cópia seletiva de quatro inclusões, hash, lock, journal, rollback e limpeza segura; o ajuste de pacote, contrato e imports; o relatório final do filho; a atualização do procedimento empacotado; a documentação pública; as suítes e as contagens.
- Fora de escopo: implementar `maven-root`, `maven-child`, `microservice-root` e `microservice-child`; conectar rotas e beans automaticamente; criar o schema do banco; migrar raízes antigas; oferecer modo `dryRun`; fazer rollback automático quando o `mvn -q test-compile` falhar; atualizar o grafo gerado; emendar a constitution; limpar o roadmap do README; remover arquivos vazios do workspace; trocar o default do remoto git.
- Premissas: a flag pública é `moduleType`, em camelCase, e o arquivo interno usa o alias `module_type`; o sandbox é o `outputDirectory` do Maven; o `agent_temp_root` é o pai do sandbox e `java.io.tmpdir` é a segunda trava; não há fallback silencioso para o temp do sistema; a lista de inclusão tem quatro itens e exclui `ApiStarter.java` e `config/**`; o root precisa de `spring-boot-starter-test` e H2; o lock só é removido por quem o criou; o procedimento continua com 29 arquivos; as contagens finais são 30 flags, 45 entidades, 74 fragmentos (19/23/8/24), 96 templates e 29 arquivos de procedimento; o regex do catálogo é sintático e a validação semântica é do procedimento e do handler.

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

Conteúdo de cada fase (a fase é a própria user story; não crie uma seção "Fases"): cada fase declara Objetivo, Entra, Fica para a fase seguinte, Resultado mensurável e Aceite.

### User Story 1 - Fase 1 — Catálogo e projeto-raiz com tipo de módulo (Priority: P1)

- Objetivo: o archetype aceita a escolha `moduleType` e todo projeto gerado como raiz se identifica como raiz. É o MVP porque entrega a menor fatia observável: a flag existe, o valor default funciona e o projeto gerado nasce coerente com o tipo.
- Entra: a flag `moduleType` no catálogo, com os seis valores e o default `domain-root`; o marcador `<edaModuleType>domain-root</edaModuleType>` no pom gerado; a varredura do pacote base na classe de inicialização do root; a atualização das contagens do catálogo (30 flags e 45 entidades), da matriz de fixtures e do README; os testes de catálogo e de template.
- Fica para a fase seguinte: a leitura do tipo pelo pós-processador, o despacho por tipo e qualquer efeito do `domain-child`.
- Resultado mensurável: o catálogo tem 30 flags e 45 entidades; o projeto gerado pela fixture `basic` contém o marcador `domain-root`; o template da classe de inicialização contém a varredura do pacote base; as 24 fixtures continuam verdes.
- Aceite: o catálogo conta 30 flags; o pom gerado contém `<edaModuleType>domain-root</edaModuleType>`; a classe de inicialização varre o pacote base; as suítes de catálogo e de template passam; a matriz continua com 24 fixtures.

### User Story 2 - Fase 2 — Pós-processador com despacho por tipo (Priority: P2)

- Objetivo: o pós-processador lê o `moduleType`, encaminha o `domain-root` para o fluxo normal, trata o `domain-child` como stub e recusa os quatro tipos reservados e os valores desconhecidos com mensagem clara. O relatório passa a sair depois do handler.
- Entra: a camada de dados do tipo, dos caminhos do filho, da lista de quatro inclusões e do sandbox; o snippet de aborto padronizado com a tabela `MOD-01` a `MOD-12`; o corpo de despacho; o handler do root; os quatro handlers reservados; o stub do filho; a função de impressão do relatório no footer; os sete novos trechos no compositor; a suíte de handlers; o harness com `startDir`; as allowlists e as contagens em 64 fragmentos (19/23/4/18).
- Fica para a fase seguinte: a implementação real do `domain-child`, com sandbox, cópia, rollback e limpeza.
- Resultado mensurável: o `domain-root` executa o fluxo normal; os quatro tipos reservados abortam `MOD-10`; um valor fora da lista aborta `MOD-11`; o default é `domain-root`; o pós-processador tem 64 fragmentos e a suíte cita o snippet de aborto.
- Aceite: a suíte de handlers cobre o default, os quatro reservados e o valor desconhecido; o texto composto cita o snippet de aborto; o relatório é impresso depois do handler; `CoverageRegistryTest` e `ReadmeConsistencyTest` passam com 64; `PostProcessorPipelineTest` continua verde.

### User Story 3 - Fase 3 — Domínio-filho com sandbox, cópia seletiva e limpeza (Priority: P3)

- Objetivo: o `domain-child` nasce em um sandbox e copia para o projeto pai apenas o domínio, com proteção contra interrupção, conflito e cópia parcial. O pai nunca fica pela metade e o sandbox não vira lixo.
- Entra: a busca e a validação do pom pai, incluindo o marcador `edaModuleType`, o `groupId`, o `artifactId`, a `version` e as dependências de teste `spring-boot-starter-test` e H2 (banco de dados em memória usado nos testes); as guardas `MOD-01`, `MOD-02`, `MOD-03`, `MOD-04`, `MOD-06` e `MOD-12`; a validação do sandbox com prefixo `archetype-sandbox-`, pai dentro de `java.io.tmpdir` e estrutura obrigatória; a cópia seletiva das quatro inclusões, com hash; o journal; o lock; o rollback; a remoção forçada apenas com caminho seguro; as seis funções novas e os dois geradores; a suíte do filho; as contagens em 72 fragmentos (19/23/6/24).
- Fica para a fase seguinte: o ajuste de pacote e contrato e o relatório final.
- Resultado mensurável: o caminho feliz copia as duas árvores de teste e o contrato; os casos negativos `MOD-01`, `MOD-02`, `MOD-04`, `MOD-05`, `MOD-07`, `MOD-08`, `MOD-09` e `MOD-12` são reproduzidos; o sandbox válido é removido mesmo em aborto e o inválido não é tocado; o pai fica inalterado em todo aborto; o lock só é removido pela execução que o criou; o pós-processador tem 72 fragmentos.
- Aceite: a suíte do filho passa e cobre os oito códigos; as duas árvores de teste existem; o sandbox é removido somente quando o caminho é seguro; o lock de outra execução é preservado; o journal órfão aborta com mensagem; `CoverageRegistryTest` vê os oito ativos e o README conta 72.

### User Story 4 - Fase 4 — Pacote, contrato e relatório do domínio-filho (Priority: P4)

- Objetivo: o código copiado assume o pacote do pai, o contrato fica namespaced e o relatório final explica o que ainda é manual. A cópia deixa de carregar o pacote do sandbox.
- Entra: a reescrita de `package` e `import` quando o pacote do sandbox difere do `groupId` do pai; o `ContractJson.CONTRACT_RESOURCE` apontando para `/contracts/<domínio>/contract.json`; a reescrita do campo `package` do contrato copiado; o relatório com alvos, número de arquivos, contrato, sandbox, lock e journal removidos; os avisos sobre a classe de inicialização do root, o pom do pai, a conexão manual de rotas e beans, o schema do banco, o `mvn test` no pai e a necessidade de regenerar raízes antigas; a integração do ajuste e do relatório no handler; a suíte de contrato com as 21 classes; as contagens em 74 fragmentos (19/23/8/24).
- Fica para a fase seguinte: o procedimento empacotado e a documentação pública.
- Resultado mensurável: nenhum `.java` copiado mantém o pacote do sandbox; o contrato está em `contracts/<domínio>/contract.json` com o `package` do pai; as 21 classes de teste aparecem nas duas árvores; uma falha injetada no ajuste remove os alvos; o pós-processador tem 74 fragmentos.
- Aceite: a suíte de contrato passa; o relatório contém os tokens de alvos, testes, contrato, arquivos, sandbox e lock/journal; a falha injetada no ajuste dispara rollback; `CoverageRegistryTest` e `ReadmeConsistencyTest` passam com 74.

### User Story 5 - Fase 5 — Procedimento de inferência e geração por tipo (Priority: P5)

- Objetivo: o procedimento empacotado infere o tipo pelo contexto do destino, valida os valores antes do Maven, monta o comando com as coordenadas do pai, executa o filho a partir da raiz do pai e verifica o resultado com relatório próprio.
- Entra: a inferência de `moduleType` no prompt de entrada, com precedência do valor explícito do use-case ou do contrato; a ramificação `domain-root`/`domain-child` nos parâmetros nativos e no destino; a exigência do diretório do pai no `02/05`; `-DmoduleType` e as coordenadas do pai no template de comando; `moduleType` na precedência e na allowlist de inferência do `03/07`; a linha nova na tabela crítica do `03/08`; o caminho namespaced do contrato no `03/09`; a verificação com `mvn -q test-compile` e o relatório do `02/06` e do `02/07`; a atualização do `ProcedureContractTest`; a preservação dos 29 arquivos (23 Markdown e 6 JSON na distribuição 2/7/10/6/4).
- Fica para a fase seguinte: o contrato público no README e os cenários manuais de aceite.
- Resultado mensurável: o procedimento cita `moduleType`, os seis valores, `archetype-sandbox-`, `edaModuleType`, `contracts/<domínio>/contract.json`, o `package` do contrato, `-DmoduleType`, `mvn -q test-compile` e `spring-boot-starter-test`/H2; o `HardStopContractTest` mantém os 18 códigos; a contagem de arquivos do procedimento continua 29.
- Aceite: o `ProcedureContractTest` passa com os tokens novos; o `02/05` contém `domain-child` e `projectRoot`; o `03/07` cita `moduleType` na precedência; o `03/08` cita `moduleType` na tabela crítica; o `02/07` cita o filho e `mvn -q test-compile`; o root mantém `mvn clean compile`.

### User Story 6 - Fase 6 — Contrato público e aceite ponta a ponta (Priority: P6)

- Objetivo: a documentação pública descreve a modulação e os cenários E e F provam o fluxo completo e os abortos. O operador consegue seguir o README sem conhecer o código interno.
- Entra: a seção "Modulação de Domínio" no README, com os seis valores, o marcador do pai, o sandbox, as quatro inclusões, o contrato namespaced, o rollback, o lock, o journal, os tipos reservados, a conexão manual, o schema do banco e a exigência de testes no pai; as contagens públicas em 30 flags, 45 entidades, 74 fragmentos (19/23/8/24), 15 filesets, 96 templates e 29 arquivos de procedimento; a linha `moduleType` na tabela de flags e a aresta `edaModuleType do pai → moduleType → targetDir` no grafo; os cenários E (raiz + filho + `mvn -q test` no pai) e F (cinco abortos); os checks do `ReadmeConsistencyTest`; a correção do texto da allowlist de inferência no README.
- Fica para a fase seguinte: nada; a implementação dos tipos Maven e microservice continua fora do escopo.
- Resultado mensurável: o README publica os seis valores e os tokens da modulação; o cenário E é executado e o `mvn -q test` do pai passa; o cenário F reproduz `MOD-01`, `MOD-04`, `MOD-10`, `MOD-11` e `MOD-12`; o `ReadmeConsistencyTest` está verde.
- Aceite: a seção existe e cita os seis valores; as contagens do README batem com o catálogo; o cenário E passa; o cenário F reproduz as cinco mensagens; a busca pelo texto antigo da allowlist fica vazia.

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
| Archetype | Modelo que gera um projeto completo a partir de um molde. | Seção 1 |
| Flag | Opção de configuração passada na linha de comando. | Seção 1 |
| Maven | Ferramenta que compila e empacota projetos Java. | Seção 1 |
| domain-root | Módulo raiz de um domínio. | Seção 1 |
| Pom | Arquivo de configuração do Maven. | Seção 1 |
| Pacote base | Prefixo comum dos pacotes Java do projeto. | Seção 1 |
| Sandbox | Pasta temporária isolada onde o módulo nasce antes da cópia. | Seção 1 |
| Hash | Resumo digital do conteúdo de um arquivo. | Seção 1 |
| Lock | Arquivo que impede duas execuções ao mesmo tempo. | Seção 1 |
| Journal | Registro em disco do que a execução criou, usado para desfazer. | Seção 1 |
| Rollback | Ato de desfazer o que a execução criou. | Seção 1 |
| domain-child | Módulo de domínio que nasce dentro de um root. | Seção 1 |
| Contrato | Arquivo JSON que descreve a entidade e os campos. | Seção 1 |
| Teste de schema | Teste que confere o contrato contra o código gerado. | Seção 1 |
| Procedimento | Conjunto de instruções empacotado que o agente de IA segue. | Seção 1 |
| Agente de IA | Programa que lê o procedimento e executa a geração. | Seção 1 |
| Pós-processador | Script que roda depois da geração e ajusta os arquivos criados. | Seção 2 |
| Fixture | Cenário de geração usado nos testes de integração. | Seção 2 |
| Monolito modular | Aplicação única dividida em módulos internos. | Seção 2 |
| H2 | Banco de dados em memória usado nos testes. | Fase 3 |

Metadiretrizes para o Specify (não são requisitos do produto):
- Identidade da feature (não é um requisito do produto): o usuário forneceu explicitamente `GIT_BRANCH_NAME: 026-monolith-modular-domain-modulation-support` e `SPECIFY_FEATURE_DIRECTORY: specs/026-monolith-modular-domain-modulation-support`; use exatamente esses valores e não gere short name nem numeração próprios.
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