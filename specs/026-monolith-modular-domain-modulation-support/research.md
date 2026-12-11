# Research: Modulação de Domínio com moduleType

## Contexto

A feature adiciona uma flag de topologia (`moduleType`) e um fluxo de entrega de domínio filho. O risco principal não é criar um código novo isolado, e sim deixar o projeto pai pela metade quando a cópia falha, apagar um diretório errado ou permitir duas execuções concorrentes. O plano trata a feature como uma cadeia: catálogo, despacho no pós-processador, fluxo do filho, ajuste de pacote e contrato, procedimento e documentação. Nenhuma dependência de produção nova entra.

## Decisões

### D1 — `moduleType` é a flag pública; `module_type` é o alias interno

- **Decisão**: declarar `requiredProperty key="moduleType"`, com default `domain-root` e regex `^(domain-root|domain-child|maven-root|maven-child|microservice-root|microservice-child)$`. O arquivo do catálogo é `property-37-module_type.xml`; o pós-processador lê `properties.moduleType` e expõe o alias interno `module_type`.
- **Racional**: o nome público segue o camelCase pedido na spec; o alias interno segue a convenção snake_case dos demais fragments. O regex do catálogo é sintático, como a spec determina; a validação semântica fica no handler e no procedimento. O teste de nomenclatura do catálogo e o `flagOf` do `CoverageRegistryTest` precisam aceitar o alias `module_type` para a chave `moduleType`.
- **Alternativas consideradas**: validar apenas no handler (o catálogo aceitaria qualquer texto e o erro apareceria tarde); usar `module_type` como nome público (contraria o nome pedido).

### D2 — O root declara o tipo e varre o pacote base

- **Decisão**: publicar `<edaModuleType>${moduleType}</edaModuleType>` no `<properties>` do pom gerado e trocar a anotação do `ApiStarter` para `@SpringBootApplication(scanBasePackages = "${package}")`.
- **Racional**: o root precisa se identificar para o filho validar o pai e precisa enxergar os domínios-filho irmãos. O `package` é o prefixo comum; a varredura do pacote da entidade não alcançaria os irmãos.
- **Alternativas consideradas**: manter `@SpringBootApplication` sem varredura (o root não veria os irmãos); varrer `${package}.${entity_package_name}` (veria só o próprio domínio).

### D3 — O pai é o primeiro `pom.xml` acima do destino

- **Decisão**: subir a partir do destino e usar o primeiro `pom.xml` encontrado. Validar o marcador `edaModuleType`, `groupId`, `artifactId`, `version`, `spring-boot-starter-test`, H2 e `enable_folder_src_test_java`. Se o primeiro pom não for `domain-root`, abortar com `MOD-02` sem continuar subindo.
- **Racional**: a clarificação da spec fecha a ambiguidade de vários poms acima. Continuar subindo poderia copiar o domínio para um projeto que não é o pai imediato.
- **Alternativas consideradas**: procurar o primeiro `domain-root` acima (poderia pular o pai imediato); aceitar qualquer `pom.xml` (copiaria para um projeto comum).

### D4 — O sandbox é o `outputDirectory`, com duas travas

- **Decisão**: o sandbox é o `outputDirectory` do Maven; o nome começa com `archetype-sandbox-`; o pai do sandbox fica dentro de `java.io.tmpdir`; a árvore obrigatória precisa existir; não há fallback silencioso para o diretório temporário do sistema.
- **Racional**: a spec fixa o sandbox e a segunda trava em `java.io.tmpdir`. Sem as duas condições, a limpeza poderia apagar um diretório de trabalho comum.
- **Alternativas consideradas**: usar um diretório fixo em temp (colisão entre execuções); aceitar qualquer `outputDirectory` (risco de remoção destrutiva).

### D5 — Lock e journal ficam no projeto pai

- **Decisão**: usar `<parentRoot>/.archetype-domain-child.lock` e `<parentRoot>/.archetype-domain-child.journal`. O lock só é removido pela execução que o criou; o journal registra alvos, ações e hashes; journal órfão ou lock alheio aborta com `MOD-08`.
- **Racional**: duas execuções no mesmo pai precisam ser impedidas antes da cópia. O journal precisa sobreviver ao fim do sandbox para permitir rollback e diagnóstico de interrupção.
- **Alternativas consideradas**: lock dentro do sandbox (não impede duas execuções com sandboxes diferentes); journal só em memória (não detecta interrupção).

### D6 — Quatro inclusões, hash e rollback

- **Decisão**: copiar a árvore do domínio, `src/test/java`, `src/test/resources` e o contrato. Excluir `pom.xml`, `ApiStarter.java` e `config/**`. Conferir hash SHA-256 entre origem e destino. Em qualquer falha de cópia ou ajuste, executar rollback do que foi criado.
- **Racional**: a spec define as quatro inclusões e as exclusões. O hash prova que o conteúdo chegou inteiro; o rollback impede o pai pela metade.
- **Alternativas consideradas**: copiar o sandbox inteiro (duplicaria pom e configuração); copiar só o código do domínio (perderia testes e contrato).

### D7 — O filho assume o pacote do pai e o contrato fica namespaced

- **Decisão**: `<domínio>` é o `entity_package_name`; o pacote do filho é `<groupId do pai>.<domínio>`; reescrever `package` e `import` dos `.java` copiados; gravar o contrato em `src/test/resources/contracts/<domínio>/contract.json`; reescrever o campo `package` do contrato; apontar `ContractJson.CONTRACT_RESOURCE` para esse caminho.
- **Racional**: a clarificação da spec fixa o `entity_package_name` nas três pontas (pasta, contrato e pacote). O caminho namespaced evita colisão entre domínios e mantém a regra do módulo pai.
- **Alternativas consideradas**: usar o `artifactId` como nome do domínio (não segue a regra do pai); manter o pacote do sandbox (o código não pertenceria ao pai).

### D8 — Contagens e distribuição dos fragmentos

- **Decisão**: adicionar 7 bodies, 4 variables, 4 generators e 7 snippets. As fases fecham em 64 (19/23/4/18), 72 (19/23/6/24) e 74 (19/23/8/24) fragmentos. O estado final tem 30 flags, 45 entidades, 15 filesets, 96 templates, 29 arquivos de procedimento e 24 fixtures.
- **Racional**: a aritmética vem da spec e fecha com os diretórios atuais (12 bodies, 19 variables, 4 generators, 17 snippets). Cada fase adiciona exatamente os artefatos que precisa.
- **Alternativas consideradas**: concentrar tudo em uma fase (contraria o faseamento); criar um diretório novo (quebraria a convenção de nomenclatura).

### D9 — Suítes novas, harness com `startDir` e 24 fixtures

- **Decisão**: criar `ModuleTypeCatalogTest`, `ModuleTypeDispatchTest`, `DomainChildFlowTest` e `DomainChildContractTest`; ligar todas ao runner; adicionar `startDir` ao `PostProcessorHarness`; manter as 24 fixtures; registrar `moduleType` em `NOT_EXERCISED` no `FixturesMatrixTest`; fazer `basic/verify.groovy` exigir o marcador e a varredura.
- **Racional**: as fixtures atuais não têm um projeto pai real nem sandbox; o fluxo do filho precisa de uma suíte própria. O runner e o `CoverageRegistryTest` exigem que toda suíte e todo fragmento sejam referenciados.
- **Alternativas consideradas**: criar uma fixture de filho (exigiria uma fixture de pai e mudaria a matriz de 24); validar só manualmente (sem gate de regressão).

### D10 — Procedimento e README preservam o contrato público

- **Decisão**: atualizar os arquivos do procedimento citados na spec (`02/03`, `02/04`, `02/05`, `02/06`, `02/07`, `03/07`, `03/08`, `03/09`), preservando 29 arquivos (23 Markdown e 6 JSON na distribuição 2/7/10/6/4) e os 18 códigos de parada dura. Atualizar o README com a seção “Modulação de Domínio”, as contagens, a tabela de flags, o grafo e os cenários E/F.
- **Racional**: o procedimento é o contrato que o agente de IA segue; o README é o contrato do operador. Os testes `ProcedureContractTest`, `HardStopContractTest` e `ReadmeConsistencyTest` guardam os dois.
- **Alternativas consideradas**: documentar só no README (o procedimento ficaria desatualizado); criar um arquivo novo no procedimento (quebraria a contagem de 29).

## Evidências do repositório

- Catálogo atual: 29 arquivos `property-*.xml` e 15 `fileset-*.xml`; o DOCTYPE tem 44 entities. Fonte: `src/main/resources/META-INF/maven/`.
- Pós-processador atual: 12 bodies, 19 variables, 4 generators e 17 snippets, total 52. Fonte: `src/main/resources/META-INF/archetype_post_generate_*`.
- Templates atuais: 96 arquivos. Fonte: `src/main/resources/archetype-resources`.
- Fixtures atuais: 24. Fonte: `src/test/resources/projects`.
- Procedimento atual: 29 arquivos (23 Markdown e 6 JSON), distribuição 2/7/10/6/4. Fonte: `src/main/resources/llm-maven-flags-inference`.
- `ApiStarter.java` hoje usa apenas `@SpringBootApplication`, sem `scanBasePackages`. Fonte: `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/ApiStarter.java`.
- O pom gerado já tem um bloco `<properties>` com `java.version`. Fonte: `src/main/resources/archetype-resources/pom.xml`.
- Contagens fixas em testes: `MetadataContractTest` (29), `BuildArtifactsTest` (29), `CatalogFragmentContractTest` (29), `CatalogSyncContractTest` (29), `DestinationContractTest` (29) e `FileRenameContractTest` (29).
- Comandos de aceite: `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Fonte: `.github/workflows/ci.yml`.
- Compositor: `SECTIONS` em `ArchetypePostGenerateComposer.groovy`; `PostProcessorHarness` lista os bodies avaliados por snippet.

## Lacunas

Nenhum `[NEEDS CLARIFICATION]`. O escopo, as clarificações, os códigos de parada e as contagens estão fechados na spec. Os nomes dos arquivos de lock e journal são uma decisão de plano (D5) e ficam documentados no contrato `domain-child-delivery.md`; não são uma lacuna de produto.