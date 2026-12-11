# Feature Specification: Modulação de Domínio com moduleType

**Feature Branch**: `026-monolith-modular-domain-modulation-support`

**Created**: 2026-12-10

**Status**: Draft

**Input**: User description: "Adicionar ao archetype o tipo de modulação `moduleType`, com default `domain-root` e os valores `domain-root`, `domain-child`, `maven-root`, `maven-child`, `microservice-root` e `microservice-child`; implementar `domain-root` e `domain-child`; recusar os quatro tipos reservados; gerar o domínio filho em sandbox e copiar para o pai com lock, journal, rollback e limpeza segura; ajustar pacote e contrato; atualizar o procedimento empacotado, a documentação pública e os cenários de aceite."

## Clarifications

### Session 2026-12-10

- Q: Quais critérios devem definir que um sandbox pode ser apagado com segurança? → A: Caminho canônico, prefixo `archetype-sandbox-`, pai do sandbox dentro de `java.io.tmpdir`, e recusa de raiz de disco, home e raiz do projeto pai.
- Q: O `domain-child` deve exigir que a flag `enable_folder_src_test_java` esteja ativa antes de copiar? → A: Sim; abortar com `MOD-12` quando a flag não estiver ativa, indicando o requisito.
- Q: De onde vem o valor `<domínio>` usado na pasta do filho e no caminho do contrato? → A: Do `entity_package_name`, a mesma regra usada pela pasta do domínio criada pelo módulo pai.
- Q: Qual campo deve alimentar pasta, contrato e pacote do filho? → A: O `entity_package_name` nos três, mantendo a mesma regra do módulo pai.
- Q: Quando houver mais de um `pom.xml` acima do destino, qual deles deve ser tratado como projeto pai? → A: O primeiro `pom.xml` encontrado; se não for `domain-root`, abortar com `MOD-02`, sem continuar subindo.

## User Scenarios & Testing *(mandatory)*

Esta especificação trata do archetype (modelo que gera um projeto completo a partir de um molde). Uma flag (opção de configuração passada na linha de comando) escolhe o tipo de módulo (`moduleType`). O tipo `domain-root` (módulo raiz de um domínio) gera um projeto completo; o tipo `domain-child` (módulo de domínio que nasce dentro de um root) acrescenta um domínio ao projeto pai. O projeto gerado declara o tipo no pom (arquivo de configuração do Maven) e usa o pacote base (prefixo comum dos pacotes Java do projeto) como raiz da varredura de classes.

O fluxo do filho nasce em um sandbox (pasta temporária isolada onde o módulo é gerado antes da cópia) e copia para o pai apenas o domínio e o contrato (arquivo JSON que descreve a entidade e os campos), com testes de schema (testes que conferem o contrato contra o código gerado). A cópia usa hash (resumo digital do conteúdo), lock (arquivo que impede duas execuções ao mesmo tempo), journal (registro do que foi criado) e rollback (desfazer o que a execução criou). O pós-processador (script que roda depois da geração e ajusta os arquivos), as fixtures (cenários de geração usados nos testes de integração), o procedimento (instruções que o agente de IA segue), o agente de IA (programa que executa o procedimento) e o H2 (banco de dados em memória usado nos testes) completam o vocabulário.

### User Story 1 - Fase 1 — Catálogo e projeto-raiz com tipo de módulo (Priority: P1)

Como mantenedor do archetype, quando adiciono o tipo de módulo ao catálogo e ao projeto gerado, quero que todo projeto-raiz se identifique como raiz e enxergue os domínios-filho irmãos, para que a topologia de domínios comece a existir de ponta a ponta.

**Why this priority**: é o MVP porque entrega a menor fatia observável: a flag existe, o default funciona e o projeto gerado nasce coerente com o tipo. Sem esta fase, nenhuma fase seguinte tem onde se apoiar.

**Objetivo**: o archetype aceita a escolha `moduleType` e todo projeto gerado como raiz se identifica como raiz.

**Entra**: a flag `moduleType` no catálogo, com os seis valores e o default `domain-root`; o marcador `<edaModuleType>domain-root</edaModuleType>` no pom gerado; a varredura do pacote base na classe de inicialização do root; a atualização das contagens do catálogo (30 flags e 45 entidades), da matriz de fixtures e do README; os testes de catálogo e de template.

**Fica para a fase seguinte**: a leitura do tipo pelo pós-processador, o despacho por tipo e qualquer efeito do `domain-child`.

**Resultado mensurável**: o catálogo tem 30 flags e 45 entidades; o projeto gerado pela fixture `basic` contém o marcador `domain-root`; o template da classe de inicialização contém a varredura do pacote base; as 24 fixtures continuam verdes.

**Independent Test**: gerar um projeto com a fixture `basic` e inspecionar o pom e a classe de inicialização; contar as flags e as entidades do catálogo; rodar a bateria de integração das 24 fixtures.

**Aceite**: o catálogo conta 30 flags; o pom gerado contém `<edaModuleType>domain-root</edaModuleType>`; a classe de inicialização varre o pacote base; as suítes de catálogo e de template passam; a matriz continua com 24 fixtures.

**Acceptance Scenarios**:

1. **Given** o catálogo atualizado, **When** as flags são contadas, **Then** existem 30 flags e `moduleType` aparece com os seis valores e o default `domain-root`.
2. **Given** um projeto gerado sem informar o tipo, **When** o pom é lido, **Then** ele contém `<edaModuleType>domain-root</edaModuleType>`.
3. **Given** um projeto-raiz gerado, **When** a classe de inicialização é lida, **Then** ela varre o pacote base inteiro.
4. **Given** as 24 fixtures, **When** a bateria de integração roda, **Then** todas continuam verdes.

---

### User Story 2 - Fase 2 — Pós-processador com despacho por tipo (Priority: P2)

Como mantenedor do archetype, quando o pós-processador passa a ler o tipo de módulo, quero que cada tipo siga o fluxo certo e que os tipos não implementados sejam recusados com mensagem clara, para que a geração nunca produza um resultado ambíguo.

**Why this priority**: o pós-processador é o ponto em que o tipo vira comportamento. Sem ele, a flag é apenas um dado sem efeito.

**Objetivo**: o pós-processador lê o `moduleType`, encaminha o `domain-root` para o fluxo normal, trata o `domain-child` como stub e recusa os quatro tipos reservados e os valores desconhecidos com mensagem clara. O relatório passa a sair depois do handler.

**Entra**: a camada de dados do tipo, dos caminhos do filho, da lista de quatro inclusões e do sandbox; o snippet de aborto padronizado com a tabela `MOD-01` a `MOD-12`; o corpo de despacho; o handler do root; os quatro handlers reservados; o stub do filho; a função de impressão do relatório no footer; os sete novos trechos no compositor; a suíte de handlers; o harness com `startDir`; as allowlists e as contagens em 64 fragmentos (19/23/4/18).

**Fica para a fase seguinte**: a implementação real do `domain-child`, com sandbox, cópia, rollback e limpeza.

**Resultado mensurável**: o `domain-root` executa o fluxo normal; os quatro tipos reservados abortam `MOD-10`; um valor fora da lista aborta `MOD-11`; o default é `domain-root`; o pós-processador tem 64 fragmentos e a suíte cita o snippet de aborto.

**Independent Test**: compor o pós-processador, executar a suíte de handlers com cada tipo e conferir as mensagens; contar os fragmentos do script composto.

**Aceite**: a suíte de handlers cobre o default, os quatro reservados e o valor desconhecido; o texto composto cita o snippet de aborto; o relatório é impresso depois do handler; `CoverageRegistryTest` e `ReadmeConsistencyTest` passam com 64; `PostProcessorPipelineTest` continua verde.

**Acceptance Scenarios**:

1. **Given** um projeto sem tipo explícito, **When** o pós-processador executa, **Then** o fluxo `domain-root` roda e o relatório sai depois do handler.
2. **Given** um dos quatro tipos reservados, **When** o pós-processador executa, **Then** ele aborta com `ERRO [<valor>] MOD-10`.
3. **Given** um valor fora da lista, **When** o pós-processador executa, **Then** ele aborta com `ERRO [<valor>] MOD-11` e lista os valores permitidos.
4. **Given** um `domain-child` antes da Fase 3, **When** o pós-processador executa, **Then** ele aborta como stub com `MOD-10`.

---

### User Story 3 - Fase 3 — Domínio-filho com sandbox, cópia seletiva e limpeza (Priority: P3)

Como mantenedor do archetype, quando implemento o `domain-child`, quero que o domínio nasça em um sandbox e seja copiado para o pai com proteção contra interrupção e cópia parcial, para que o projeto pai nunca fique pela metade e o sandbox não vire lixo.

**Why this priority**: é o coração da feature. Sem esta fase, o `domain-child` não entrega nada além de uma recusa.

**Objetivo**: o `domain-child` nasce em um sandbox e copia para o projeto pai apenas o domínio, com proteção contra interrupção, conflito e cópia parcial.

**Entra**: a busca e a validação do pom pai, incluindo o marcador `edaModuleType`, o `groupId`, o `artifactId`, a `version` e as dependências de teste `spring-boot-starter-test` e H2; as guardas `MOD-01`, `MOD-02`, `MOD-03`, `MOD-04`, `MOD-06` e `MOD-12`; a validação do sandbox com prefixo `archetype-sandbox-`, pai dentro de `java.io.tmpdir` e estrutura obrigatória; a cópia seletiva das quatro inclusões, com hash; o journal; o lock; o rollback; a remoção forçada apenas com caminho seguro; as seis funções novas e os dois geradores; a suíte do filho; as contagens em 72 fragmentos (19/23/6/24).

**Fica para a fase seguinte**: o ajuste de pacote e contrato e o relatório final.

**Resultado mensurável**: o caminho feliz copia as duas árvores de teste e o contrato; os casos negativos `MOD-01`, `MOD-02`, `MOD-04`, `MOD-05`, `MOD-07`, `MOD-08`, `MOD-09` e `MOD-12` são reproduzidos; o sandbox válido é removido mesmo em aborto e o inválido não é tocado; o pai fica inalterado em todo aborto; o lock só é removido pela execução que o criou; o pós-processador tem 72 fragmentos.

**Independent Test**: preparar um pai `domain-root` com as dependências de teste e um sandbox com a árvore do filho; executar o caminho feliz e cada caso negativo; conferir as duas árvores, o sandbox, o lock e o journal.

**Aceite**: a suíte do filho passa e cobre os oito códigos; as duas árvores de teste existem; o sandbox é removido somente quando o caminho é seguro; o lock de outra execução é preservado; o journal órfão aborta com mensagem; `CoverageRegistryTest` vê os oito ativos e o README conta 72.

**Acceptance Scenarios**:

1. **Given** um pai válido e um sandbox válido, **When** o `domain-child` executa, **Then** as quatro inclusões são copiadas, as duas árvores de teste e o contrato existem e o sandbox é removido.
2. **Given** um destino fora de um projeto `domain-root`, **When** o filho executa, **Then** ele aborta com `MOD-01` e não altera o pai.
3. **Given** um pai sem o marcador ou sem as dependências de teste, **When** o filho executa, **Then** ele aborta com `MOD-02` ou `MOD-12`.
4. **Given** um alvo que já existe, **When** o filho executa, **Then** ele aborta com `MOD-04` e preserva o conteúdo existente.
5. **Given** um sandbox fora do diretório temporário ou com prefixo errado, **When** o filho executa, **Then** ele aborta com `MOD-05` e não remove o sandbox.
6. **Given** uma falha no meio da cópia, **When** o filho executa, **Then** o rollback remove o que foi criado e o sandbox é removido.
7. **Given** um sandbox somente leitura, **When** a limpeza executa, **Then** ela aborta com `MOD-09` e informa o caminho para remoção manual.
8. **Given** um journal órfão ou um lock de outra execução, **When** o filho executa, **Then** ele aborta com `MOD-08` e preserva o lock alheio.
9. **Given** um sandbox sem o contrato ou sem os testes gerados, **When** o filho executa, **Then** ele aborta com `MOD-12`.

---

### User Story 4 - Fase 4 — Pacote, contrato e relatório do domínio-filho (Priority: P4)

Como desenvolvedor do módulo gerado, quando recebo o domínio no projeto pai, quero que o código já esteja no pacote do pai e que o contrato esteja no caminho namespaced, para que eu não precise corrigir pacotes manualmente.

**Why this priority**: sem o ajuste, o código copiado compila no papel, mas não pertence ao pai. O relatório também é o que informa ao desenvolvedor o que ainda é manual.

**Objetivo**: o código copiado assume o pacote do pai, o contrato fica namespaced e o relatório final explica o que ainda é manual.

**Entra**: a reescrita de `package` e `import` quando o pacote do sandbox difere do `groupId` do pai; o `ContractJson.CONTRACT_RESOURCE` apontando para `/contracts/<domínio>/contract.json`; a reescrita do campo `package` do contrato copiado; o relatório com alvos, número de arquivos, contrato, sandbox, lock e journal removidos; os avisos sobre a classe de inicialização do root, o pom do pai, a conexão manual de rotas e beans, o schema do banco, o `mvn test` no pai e a necessidade de regenerar raízes antigas; a integração do ajuste e do relatório no handler; a suíte de contrato com as 21 classes; as contagens em 74 fragmentos (19/23/8/24).

**Fica para a fase seguinte**: o procedimento empacotado e a documentação pública.

**Resultado mensurável**: nenhum `.java` copiado mantém o pacote do sandbox; o contrato está em `contracts/<domínio>/contract.json` com o `package` do pai; as 21 classes de teste aparecem nas duas árvores; uma falha injetada no ajuste remove os alvos; o pós-processador tem 74 fragmentos.

**Independent Test**: executar o cenário do filho e conferir o pacote de cada `.java`, o caminho do contrato, o `package` do contrato, as 21 classes e o relatório; injetar uma falha no ajuste e conferir o rollback.

**Aceite**: a suíte de contrato passa; o relatório contém os tokens de alvos, testes, contrato, arquivos, sandbox e lock/journal; a falha injetada no ajuste dispara rollback; `CoverageRegistryTest` e `ReadmeConsistencyTest` passam com 74.

**Acceptance Scenarios**:

1. **Given** um filho copiado, **When** os arquivos Java são lidos, **Then** todos usam o pacote do pai e nenhum mantém o pacote do sandbox.
2. **Given** o contrato copiado, **When** o caminho e o conteúdo são lidos, **Then** ele está em `contracts/<domínio>/contract.json` e o campo `package` é o do pai.
3. **Given** o código copiado, **When** as duas árvores de teste são contadas, **Then** as 21 classes aparecem nas duas.
4. **Given** uma falha injetada no ajuste, **When** o handler executa, **Then** os alvos são removidos e o pai volta ao estado anterior.

---

### User Story 5 - Fase 5 — Procedimento de inferência e geração por tipo (Priority: P5)

Como agente de IA, quando recebo um pedido de geração, quero inferir o tipo pelo destino, validar os valores e executar o filho a partir da raiz do pai, para que a geração funcione sem eu adivinhar coordenadas ou caminhos.

**Why this priority**: o procedimento é o contrato que o agente segue. Se ele não conhece o tipo, a feature fica dependente de conhecimento externo.

**Objetivo**: o procedimento empacotado infere o tipo pelo contexto do destino, valida os valores antes do Maven, monta o comando com as coordenadas do pai, executa o filho a partir da raiz do pai e verifica o resultado com relatório próprio.

**Entra**: a inferência de `moduleType` no prompt de entrada, com precedência do valor explícito do use-case ou do contrato; a ramificação `domain-root`/`domain-child` nos parâmetros nativos e no destino; a exigência do diretório do pai no `02/05`; `-DmoduleType` e as coordenadas do pai no template de comando; `moduleType` na precedência e na allowlist de inferência do `03/07`; a linha nova na tabela crítica do `03/08`; o caminho namespaced do contrato no `03/09`; a verificação com `mvn -q test-compile` e o relatório do `02/06` e do `02/07`; a atualização do `ProcedureContractTest`; a preservação dos 29 arquivos (23 Markdown e 6 JSON na distribuição 2/7/10/6/4).

**Fica para a fase seguinte**: o contrato público no README e os cenários manuais de aceite.

**Resultado mensurável**: o procedimento cita `moduleType`, os seis valores, `archetype-sandbox-`, `edaModuleType`, `contracts/<domínio>/contract.json`, o `package` do contrato, `-DmoduleType`, `mvn -q test-compile` e `spring-boot-starter-test`/H2; o `HardStopContractTest` mantém os 18 códigos; a contagem de arquivos do procedimento continua 29.

**Independent Test**: ler os 29 arquivos do procedimento e conferir os tokens e as contagens; executar o `ProcedureContractTest` e o `HardStopContractTest`.

**Aceite**: o `ProcedureContractTest` passa com os tokens novos; o `02/05` contém `domain-child` e `projectRoot`; o `03/07` cita `moduleType` na precedência; o `03/08` cita `moduleType` na tabela crítica; o `02/07` cita o filho e `mvn -q test-compile`; o root mantém `mvn clean compile`.

**Acceptance Scenarios**:

1. **Given** um destino dentro de um projeto `domain-root`, **When** o agente infere o tipo, **Then** o valor é `domain-child`.
2. **Given** um `moduleType` explícito no use-case ou no contrato, **When** o agente resolve o valor, **Then** o valor explícito vence a inferência.
3. **Given** um dos quatro tipos reservados, **When** o agente valida antes do Maven, **Then** ele aborta com `MOD-10`.
4. **Given** um filho, **When** o comando é montado, **Then** ele usa as coordenadas do pai, o sandbox e o diretório do pai como local de execução.
5. **Given** um filho gerado, **When** a verificação executa, **Then** ela roda `mvn -q test-compile` no pai e reporta o resultado sem rollback.
6. **Given** o procedimento empacotado, **When** os arquivos são contados, **Then** continuam 29, com 23 Markdown, 6 JSON e a distribuição 2/7/10/6/4.

---

### User Story 6 - Fase 6 — Contrato público e aceite ponta a ponta (Priority: P6)

Como operador, quando leio o README e executo os cenários de aceite, quero entender os seis valores e provar o fluxo raiz + filho e os abortos, para que eu use a feature sem conhecer o código interno.

**Why this priority**: a documentação e os cenários são o contrato público da feature. Sem eles, a capacidade existe, mas não é operável.

**Objetivo**: a documentação pública descreve a modulação e os cenários E e F provam o fluxo completo e os abortos.

**Entra**: a seção "Modulação de Domínio" no README, com os seis valores, o marcador do pai, o sandbox, as quatro inclusões, o contrato namespaced, o rollback, o lock, o journal, os tipos reservados, a conexão manual, o schema do banco e a exigência de testes no pai; as contagens públicas em 30 flags, 45 entidades, 74 fragmentos (19/23/8/24), 15 filesets, 96 templates e 29 arquivos de procedimento; a linha `moduleType` na tabela de flags e a aresta `edaModuleType do pai → moduleType → targetDir` no grafo; os cenários E (raiz + filho + `mvn -q test` no pai) e F (cinco abortos); os checks do `ReadmeConsistencyTest`; a correção do texto da allowlist de inferência no README.

**Fica para a fase seguinte**: nada; a implementação dos tipos Maven e microservice continua fora do escopo.

**Resultado mensurável**: o README publica os seis valores e os tokens da modulação; o cenário E é executado e o `mvn -q test` do pai passa; o cenário F reproduz `MOD-01`, `MOD-04`, `MOD-10`, `MOD-11` e `MOD-12`; o `ReadmeConsistencyTest` está verde.

**Independent Test**: ler a seção nova do README e conferir os tokens e as contagens; executar o cenário E e o cenário F; rodar o `ReadmeConsistencyTest`.

**Aceite**: a seção existe e cita os seis valores; as contagens do README batem com o catálogo; o cenário E passa; o cenário F reproduz as cinco mensagens; a busca pelo texto antigo da allowlist fica vazia.

**Acceptance Scenarios**:

1. **Given** o README atualizado, **When** a seção de modulação é lida, **Then** ela cita os seis valores e os tokens da modulação.
2. **Given** o catálogo e o README, **When** as contagens são comparadas, **Then** 30 flags, 45 entidades e 74 fragmentos aparecem nos dois.
3. **Given** um ambiente limpo, **When** o cenário E é executado, **Then** o root e o filho são gerados e o `mvn -q test` do pai passa.
4. **Given** um ambiente limpo, **When** o cenário F é executado, **Then** as cinco mensagens `MOD-01`, `MOD-04`, `MOD-10`, `MOD-11` e `MOD-12` são reproduzidas sem alterar o pai.

---

### Edge Cases

- O que acontece quando o destino do filho está fora de um projeto `domain-root`? A geração aborta com `MOD-01` e não altera nada.
- O que acontece quando o pai não tem o marcador `edaModuleType` (inclusive quando há um `domain-root` mais acima)? A geração usa o primeiro `pom.xml` encontrado e aborta com `MOD-02`, sem continuar subindo.
- O que acontece quando o pai não tem `spring-boot-starter-test` ou H2? A geração aborta com `MOD-12` e diz qual dependência falta.
- O que acontece quando a flag de pasta de testes está desligada? A geração aborta com `MOD-12` e indica que `enable_folder_src_test_java` precisa estar ativa.
- O que acontece quando o diretório do domínio não existe no pai? A geração aborta com `MOD-03`.
- O que acontece quando o alvo do domínio já existe? A geração aborta com `MOD-04` e preserva o conteúdo existente.
- O que acontece quando um arquivo alvo já existe? A geração aborta com `MOD-06` e lista os arquivos.
- O que acontece quando o sandbox está fora do diretório temporário ou tem prefixo errado? A geração aborta com `MOD-05` e não remove o sandbox.
- O que acontece quando a limpeza do sandbox falha? A geração aborta com `MOD-09` e informa o caminho para remoção manual.
- O que acontece quando a execução anterior deixou um journal ou um lock? A geração aborta com `MOD-08`; o lock de outra execução é preservado.
- O que acontece quando a cópia falha no meio? O rollback remove o que foi criado e o sandbox é removido.
- O que acontece quando o pacote do sandbox difere do `groupId` do pai? O ajuste reescreve `package` e `import` de todos os `.java` copiados.
- O que acontece quando uma raiz antiga não tem o marcador? Ela é recusada e exige ajuste manual; não há migração automática.
- O que acontece quando o `mvn -q test-compile` falha no pai? O procedimento reporta a falha sem rollback; a decisão é do mantenedor.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: O catálogo MUST expor a flag `moduleType` com os valores `domain-root`, `domain-child`, `maven-root`, `maven-child`, `microservice-root` e `microservice-child`, e default `domain-root`.
- **FR-002**: O sistema MUST implementar apenas `domain-root` e `domain-child`; os quatro tipos reservados MUST abortar com `ERRO [<valor>] MOD-10`, e um valor fora da lista MUST abortar com `ERRO [<valor>] MOD-11`.
- **FR-003**: Todo projeto gerado como `domain-root` MUST declarar `<edaModuleType>domain-root</edaModuleType>` no pom e MUST varrer o pacote base inteiro na classe de inicialização.
- **FR-004**: O `domain-child` MUST gerar em um sandbox com prefixo `archetype-sandbox-` e MUST copiar para o pai apenas o código do domínio, as duas árvores de teste e o contrato.
- **FR-005**: A cópia MUST excluir `pom.xml`, `ApiStarter.java` e `config/**` do filho no projeto pai.
- **FR-006**: A cópia MUST preservar o conteúdo e conferir um hash entre origem e destino.
- **FR-007**: A execução MUST usar lock e journal para impedir duas execuções simultâneas e detectar interrupção; o lock MUST ser removido apenas pela execução que o criou.
- **FR-008**: Em falha de cópia ou de ajuste, o sistema MUST executar rollback do que foi criado e MUST deixar o pai inalterado.
- **FR-009**: O sandbox MUST ser removido somente quando o caminho for seguro, assim definido: caminho canônico, nome com prefixo `archetype-sandbox-`, pai do sandbox dentro de `java.io.tmpdir`, e caminho diferente da raiz de disco, da home e da raiz do projeto pai. Um caminho inválido MUST abortar com `MOD-05`, e uma falha de limpeza MUST abortar com `MOD-09`.
- **FR-010**: O `domain-child` MUST exigir `enable_folder_src_test_java` ativa e MUST validar o pai antes de copiar: marcador `edaModuleType`, `groupId`, `artifactId`, `version` e as dependências `spring-boot-starter-test` e H2. A busca do pai MUST subir a partir do diretório de destino do domínio no projeto pai (a pasta que receberá o domínio, não o sandbox/`outputDirectory`) e usar o primeiro `pom.xml` encontrado; se ele não for `domain-root`, MUST abortar com `MOD-02`, sem continuar subindo. A ausência da flag ou das dependências MUST abortar com `MOD-12`; diretório do domínio ausente MUST abortar com `MOD-03`; destino sem nenhum `pom.xml` acima MUST abortar com `MOD-01`.
- **FR-011**: O sistema MUST abortar com `MOD-04` quando os diretórios de topo do domínio já existirem e com `MOD-06` quando arquivos alvo já existirem.
- **FR-012**: O código copiado MUST assumir o pacote do pai; `<domínio>` MUST ser o `entity_package_name`, a mesma regra usada pela pasta do domínio criada pelo módulo pai; o pacote do filho MUST ser `<groupId do pai>.<domínio>`; o contrato MUST ficar em `src/test/resources/contracts/<domínio>/contract.json` e o `ContractJson.CONTRACT_RESOURCE` MUST apontar para esse caminho.
- **FR-013**: O campo `package` do contrato copiado MUST ser reescrito para o pacote do pai, sem alterar os demais valores de negócio.
- **FR-014**: O handler do `domain-child` MUST emitir um relatório final com alvos, número de arquivos, contrato, sandbox, lock e journal removidos, e MUST listar os passos manuais (classe de inicialização do root, pom do pai, rotas e beans, schema do banco, `mvn test` no pai e regeneração de raízes antigas).
- **FR-015**: O procedimento empacotado MUST inferir `moduleType` pelo contexto do destino — `domain-child` quando o diretório de destino do domínio estiver dentro de um projeto `domain-root`; caso contrário, `domain-root` —, MUST dar precedência ao valor explícito do use-case ou do contrato e MUST validar o valor antes de executar o Maven.
- **FR-016**: O procedimento MUST incluir `-DmoduleType` no comando, MUST usar as coordenadas do pai e MUST executar o filho a partir da raiz do pai; se o diretório não for o pai, MUST abortar com `MOD-01`.
- **FR-017**: O procedimento MUST verificar o filho com `mvn -q test-compile` no pai e MUST reportar o resultado sem rollback; para o root, MUST manter `mvn clean compile`.
- **FR-018**: O procedimento MUST preservar os 29 arquivos existentes (23 Markdown e 6 JSON na distribuição 2/7/10/6/4) e os 18 códigos de parada dura.
- **FR-019**: A documentação pública MUST descrever os seis valores, o marcador, o sandbox, as quatro inclusões, o contrato namespaced, o rollback, o lock, o journal, os tipos reservados, a conexão manual, o schema do banco e a exigência de testes no pai.
- **FR-020**: As contagens públicas MUST ser 30 flags, 45 entidades, 74 fragmentos (19/23/8/24), 15 filesets, 96 templates e 29 arquivos de procedimento, e MUST bater com o catálogo e o pós-processador.

### Key Entities *(include if feature involves data)*

- **Módulo gerado**: projeto ou domínio criado pelo archetype. Tem tipo (`domain-root` ou `domain-child`), pacote, coordenadas e, no caso do filho, um projeto pai e um conjunto de alvos.
- **Projeto pai**: projeto `domain-root` que recebe o domínio filho. É o primeiro `pom.xml` encontrado acima do destino; tem `groupId`, `artifactId`, `version`, marcador `edaModuleType` e dependências de teste.
- **Sandbox**: pasta temporária onde o filho nasce. Tem prefixo, localização sob o diretório temporário e uma árvore obrigatória.
- **Contrato**: arquivo JSON que descreve a entidade e os campos. Tem um `package` e um caminho namespaced no projeto pai; o segmento `<domínio>` vem do `entity_package_name`, a mesma regra da pasta do domínio criada pelo módulo pai.
- **Execução protegida**: conjunto formado por lock e journal. Registra o que foi criado e permite desfazer ou detectar interrupção.
- **Relatório final**: resumo da execução do filho. Lista alvos, arquivos, contrato, limpeza e passos manuais.
- **Procedimento empacotado**: conjunto de 29 arquivos que o agente de IA segue. Contém a inferência, a validação, o comando, a verificação e o relatório.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: Um projeto-raiz gerado em uma execução contém o marcador de tipo e a varredura do pacote base; as 24 fixtures continuam verdes.
- **SC-002**: Um domínio filho gerado em uma execução entrega as duas árvores de teste e o contrato namespaced; nenhum arquivo de configuração do filho aparece no pai.
- **SC-003**: 100% dos abortos previstos (`MOD-01`, `MOD-02`, `MOD-03`, `MOD-04`, `MOD-05`, `MOD-06`, `MOD-07`, `MOD-08`, `MOD-09`, `MOD-10`, `MOD-11` e `MOD-12`) deixam o pai inalterado e não deixam cópia parcial.
- **SC-004**: 100% das tentativas com os quatro tipos reservados são recusadas com a mensagem `ERRO [<valor>] MOD-10`.
- **SC-005**: As contagens públicas e internas coincidem em 30 flags, 45 entidades e 74 fragmentos (19/23/8/24).
- **SC-006**: O procedimento continua com 29 arquivos e 18 códigos de parada dura; nenhum arquivo é acrescentado ou removido.
- **SC-007**: O operador executa o cenário E seguindo apenas o README e obtém o `mvn -q test` do pai verde na primeira tentativa.
- **SC-008**: O cenário F reproduz as cinco mensagens de aborto previstas sem intervenção manual no projeto pai.

## Assumptions

- O mantenedor do archetype é o único aprovador de mudanças e emendas, conforme a constitution vigente.
- O `domain-root` mantém o fluxo atual e o caminho atual do contrato; a compatibilidade com raízes antigas é manual.
- O sandbox é o `outputDirectory` do Maven; o pai do sandbox é o `agent_temp_root`, e `java.io.tmpdir` é a segunda trava. Não há fallback silencioso para o diretório temporário do sistema.
- “Destino do domínio” é a pasta que receberá o domínio no projeto pai; o sandbox é o `outputDirectory` do Maven; os dois não são o mesmo caminho.
- O pai precisa de `spring-boot-starter-test` e H2 para receber o filho; sem eles, a geração aborta com `MOD-12`.
- A lista de inclusão tem quatro itens e exclui `ApiStarter.java` e `config/**`.
- O lock só é removido pela execução que o criou; journal e lock detectam interrupção e abortam na próxima execução.
- Os quatro tipos reservados (`maven-root`, `maven-child`, `microservice-root` e `microservice-child`) não serão implementados neste ciclo.
- Não há conexão automática de rotas ou beans, criação de schema de banco, migração de raízes antigas, modo `dryRun` nem rollback automático quando o `mvn -q test-compile` falha.
- Ficam fora do escopo deste ciclo: atualizar o grafo gerado, emendar a constitution, limpar o roadmap do README, remover arquivos vazios do workspace e trocar o default do remoto git.
- O regex do catálogo para `moduleType` é sintático; a validação semântica é do procedimento e do handler.
- As contagens finais são 30 flags, 45 entidades, 74 fragmentos (19/23/8/24), 96 templates e 29 arquivos de procedimento.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Archetype | Modelo que gera um projeto completo a partir de um molde. | User Scenarios & Testing |
| Flag | Opção de configuração passada na linha de comando. | User Scenarios & Testing |
| Maven | Ferramenta que compila e empacota projetos Java. | User Scenarios & Testing |
| domain-root | Módulo raiz de um domínio. | User Scenarios & Testing |
| Pom | Arquivo de configuração do Maven. | User Scenarios & Testing |
| Pacote base | Prefixo comum dos pacotes Java do projeto. | User Scenarios & Testing |
| Sandbox | Pasta temporária isolada onde o módulo nasce antes da cópia. | User Scenarios & Testing |
| Hash | Resumo digital do conteúdo de um arquivo. | User Scenarios & Testing |
| Lock | Arquivo que impede duas execuções ao mesmo tempo. | User Scenarios & Testing |
| Journal | Registro em disco do que a execução criou, usado para desfazer. | User Scenarios & Testing |
| Rollback | Ato de desfazer o que a execução criou. | User Scenarios & Testing |
| domain-child | Módulo de domínio que nasce dentro de um root. | User Scenarios & Testing |
| Contrato | Arquivo JSON que descreve a entidade e os campos. | User Scenarios & Testing |
| Teste de schema | Teste que confere o contrato contra o código gerado. | User Scenarios & Testing |
| Procedimento | Conjunto de instruções empacotado que o agente de IA segue. | User Scenarios & Testing |
| Agente de IA | Programa que lê o procedimento e executa a geração. | User Scenarios & Testing |
| Pós-processador | Script que roda depois da geração e ajusta os arquivos criados. | User Scenarios & Testing |
| Fixture | Cenário de geração usado nos testes de integração. | User Scenarios & Testing |
| entity_package_name | Campo que nomeia a pasta do domínio, seguindo a mesma regra do módulo pai. | Clarifications; FR-012; Contrato |
| H2 | Banco de dados em memória usado nos testes. | User Scenarios & Testing |