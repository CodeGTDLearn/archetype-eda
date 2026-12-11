# Quickstart: Modulação de Domínio com moduleType

Guia de validação da feature. Ele prova cada fase isoladamente e fecha com os cenários E e F. Não é um guia de implementação: os detalhes de código ficam em `plan.md`, `data-model.md` e nos contratos.

## Pré-requisitos

- JDK 21 e Maven 3.9.16.
- Archetype instalado no repositório local:
  ```powershell
  mvn -B clean install "-Darchetype.test.skip=true"
  ```
- Fixtures de integração disponíveis:
  ```powershell
  mvn -B clean integration-test
  ```
- Editor de texto para conferir pom, classes e README.
- Diretório temporário fora da árvore do projeto para os sandboxes.

## Q1 — Fase 1: catálogo e root

1. Rode as suítes de unidade:
   ```powershell
   mvn -B clean install "-Darchetype.test.skip=true"
   ```
2. Gere um projeto com a fixture `basic` ou com o comando manual:
   ```powershell
   mvn org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate --batch-mode `
     -DarchetypeGroupId=com.eda-archetype -DarchetypeArtifactId=eda-archetype -DarchetypeVersion=0.0.1-SNAPSHOT `
     -DgroupId=it.pkg -DartifactId=basic -Dversion=0.1-SNAPSHOT -Dpackage=it.pkg `
     -Dentity_name=MyEntityName -Dentity_package_name=entitynamepackage `
     -Denable_folder_src_test_java=true `
     -DmoduleType=domain-root `
     "-DoutputDirectory=C:/Temp/archetype-sandbox-basic"
   ```
3. Confira:
   - o pom gerado contém `<edaModuleType>domain-root</edaModuleType>`;
   - o `ApiStarter.java` contém `scanBasePackages = "it.pkg"`;
   - o catálogo tem 30 flags e 45 entidades;
   - a matriz continua com 24 fixtures.

**Esperado**: `ModuleTypeCatalogTest`, `MetadataContractTest` e `FixturesMatrixTest` verdes; o projeto gerado nasce como `domain-root`.

## Q2 — Fase 2: despacho por tipo

1. Rode as suítes de unidade e procure `ModuleTypeDispatchTest`:
   ```powershell
   mvn -B clean install "-Darchetype.test.skip=true"
   ```
2. Gere com cada tipo reservado e confira a mensagem:
   ```powershell
   mvn org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate --batch-mode `
     -DarchetypeGroupId=com.eda-archetype -DarchetypeArtifactId=eda-archetype -DarchetypeVersion=0.0.1-SNAPSHOT `
     -DgroupId=it.pkg -DartifactId=reservado -Dversion=0.1-SNAPSHOT -Dpackage=it.pkg `
     -Dentity_name=MyEntityName -Dentity_package_name=entitynamepackage `
     -DmoduleType=maven-root `
     "-DoutputDirectory=C:/Temp/archetype-sandbox-reservado"
   ```
3. Repita com `-DmoduleType=foo` para o valor desconhecido.
4. Confira que o relatório do root sai depois do handler.

**Esperado**: `ERRO [maven-root] MOD-10` para cada tipo reservado; `ERRO [foo] MOD-11` com a lista dos seis valores; `domain-child` ainda é stub nesta fase e aborta com `MOD-10`.

## Q3 — Fase 3: fluxo do domínio filho

1. Gere um pai `domain-root` com `enable_folder_src_test_java=true` em um diretório de trabalho.
2. A partir da raiz do pai, gere o filho:
   ```powershell
   mvn org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate --batch-mode `
     -DarchetypeGroupId=com.eda-archetype -DarchetypeArtifactId=eda-archetype -DarchetypeVersion=0.0.1-SNAPSHOT `
     -DgroupId=br.com.petshopfeliz -DartifactId=veterinario -Dversion=1.0.0-SNAPSHOT `
     -Dpackage=br.com.petshopfeliz -Dentity_name=Veterinario -Dentity_package_name=veterinario `
     -Denable_folder_src_test_java=true `
     -DmoduleType=domain-child `
     "-DoutputDirectory=C:/Temp/archetype-sandbox-veterinario"
   ```
3. Confira:
   - as duas árvores de teste e o contrato existem no pai;
   - `pom.xml`, `ApiStarter.java` e `config/**` do filho não aparecem no pai;
   - o sandbox foi removido;
   - o lock e o journal foram removidos;
   - o relatório lista alvos, arquivos, contrato, sandbox e passos manuais.
4. Repita os casos negativos:
   - sem `pom.xml` acima: `MOD-01`;
   - primeiro pom não é `domain-root`: `MOD-02`;
   - diretório do domínio ausente: `MOD-03`;
   - alvo já existe: `MOD-04`;
   - sandbox com prefixo errado ou fora de `java.io.tmpdir`: `MOD-05`;
   - journal órfão ou lock alheio: `MOD-08`;
   - sandbox somente leitura: `MOD-09`;
   - flag de testes desligada ou dependências ausentes: `MOD-12`.

**Esperado**: `DomainChildFlowTest` verde com os oito códigos ativos; o pai fica inalterado em todo aborto.

## Q4 — Fase 4: pacote, contrato e relatório

1. Execute o cenário feliz do Q3.
2. Confira:
   - todos os `.java` copiados usam o pacote do pai;
   - o contrato está em `src/test/resources/contracts/veterinario/contract.json`;
   - o campo `package` do contrato é o pacote do pai;
   - as 21 classes de teste aparecem nas duas árvores;
   - o relatório contém os tokens de alvos, testes, contrato, arquivos, sandbox e lock/journal.
3. Injete uma falha no ajuste (por exemplo, deixe um arquivo alvo somente leitura) e repita.
4. Confira que os alvos criados foram removidos e o pai voltou ao estado anterior.

**Esperado**: `DomainChildContractTest` verde; nenhum `.java` mantém o pacote do sandbox; a falha injetada dispara rollback.

## Q5 — Fase 5: procedimento

1. Confira os tokens no procedimento:
   ```powershell
   Select-String -Path src/main/resources/llm-maven-flags-inference -Pattern 'moduleType|archetype-sandbox-|edaModuleType|contracts/|mvn -q test-compile|projectRoot' -Recurse
   ```
2. Rode:
   ```powershell
   mvn -B clean install "-Darchetype.test.skip=true"
   ```
3. Confira a contagem:
   ```powershell
   $p = 'src/main/resources/llm-maven-flags-inference'
   (Get-ChildItem $p -Recurse -File).Count
   (Get-ChildItem $p -Recurse -File -Filter *.md).Count
   (Get-ChildItem $p -Recurse -File -Filter *.json).Count
   ```

**Esperado**: 29 arquivos, 23 Markdown e 6 JSON na distribuição 2/7/10/6/4; `ProcedureContractTest` verde; `HardStopContractTest` mantém os 18 códigos.

## Q6 — Fase 6: README e aceite ponta a ponta

1. Leia a seção “Modulação de Domínio” do README e confira os seis valores, o marcador, o sandbox, as quatro inclusões, o contrato, o rollback, o lock, o journal, os tipos reservados, a conexão manual, o schema do banco e a exigência de testes no pai.
2. Confira as contagens publicadas:
   - 30 flags;
   - 45 entidades;
   - 74 fragmentos (19/23/8/24);
   - 15 filesets;
   - 96 templates;
   - 29 arquivos de procedimento.
3. Execute o cenário E (raiz + filho) e rode `mvn -q test` no pai.
4. Execute o cenário F e confira as cinco mensagens: `MOD-01`, `MOD-04`, `MOD-10`, `MOD-11` e `MOD-12`.

**Esperado**: `ReadmeConsistencyTest` verde; o `mvn -q test` do pai passa; o cenário F não altera o pai.

## Bateria completa

```powershell
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B clean integration-test
mvn -B test "-Deda.verify.installed.jar=true"
```

## Problemas comuns

- **O comportamento não mudou**: confirme a instalação limpa antes de culpar o código (Princípio VI da constitution). Um archetype em cache no `~/.m2` pode servir a versão antiga.
- **Valor truncado no PowerShell**: coloque cada `-D` entre aspas, principalmente os que têm vírgula.
- **Sandbox não removido**: confira o prefixo, o pai em `java.io.tmpdir` e as permissões; o código `MOD-09` informa o caminho para remoção manual.
- **Pai errado**: o primeiro `pom.xml` acima do destino manda; se ele não for `domain-root`, o fluxo para com `MOD-02`.