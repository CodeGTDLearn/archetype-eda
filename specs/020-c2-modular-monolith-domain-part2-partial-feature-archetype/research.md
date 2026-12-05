# Research: Archetype Parcial Standalone para Acrescentar Funcionalidades a Aplicações C2

**Feature**: `020-c2-modular-monolith-domain-part2-partial-feature-archetype`  
**Date**: 2026-12-04  
**Plan**: [plan.md](./plan.md)  
**Status**: completo — 0 `NEEDS CLARIFICATION` em aberto.

## Contexto

A Fase 2 do roadmap acrescenta um segundo caminho de geração: o caminho parcial (forma de gerar apenas uma parte de um projeto já existente; exemplo: acrescentar a funcionalidade Produto a um app que já tem Cliente). O caminho atual, o shell (casca: estrutura inicial comum da aplicação; exemplo: a geração que cria o app com a primeira funcionalidade), continua criando a aplicação, o descritor de build (arquivo que declara como o projeto é compilado e empacotado; exemplo: o `pom.xml`), a entrada (classe que inicia a aplicação; exemplo: `ApiStarter`), a configuração, as rotas compartilhadas e a autenticação (processo de provar quem é o usuário; exemplo: entrar com usuário e senha).

O parcial precisa ser um artefato (produto final da construção; exemplo: o JAR instalável do parcial) separado, com 9 opções (flags: escolhas passadas ao gerador; exemplo: `enable_lombok_support`) e 2 conjuntos de arquivos (filesets: grupos de arquivos copiados juntos; exemplo: o conjunto do código principal). O contrato (descrição dos dados e das escolhas de uma funcionalidade) passa a ficar dentro do pacote da própria funcionalidade. A geração precisa de guardas (verificações automáticas que impedem um estado indesejado; exemplo: falhar se o pacote não for o da aplicação) e de limpeza (remoção dos arquivos recém-gerados).

As decisões abaixo vêm da spec 020, da constitution, do `pom.xml`, do CI, do README e da inspeção do Maven Archetype Plugin 3.4.1.

## D1 — Construção e instalação separadas

### Contexto

O repositório tem um único módulo Maven (parte separada do build; exemplo: o módulo raiz que produz o shell), sem agregador (descritor de build que agrupa vários módulos). O parcial precisa ser construído e instalado fora da construção principal, para que o shell continue com 35 opções e 18 conjuntos e o parcial tenha o próprio ciclo.

### Decisão

Criar a pasta `feature-archetype/` na raiz do repositório, com um `pom.xml` próprio, sem `<parent>` e sem ser listada como módulo no `pom.xml` raiz.

Identificação do artefato:

```text
groupId:    com.eda-archetype
artifactId: eda-feature-archetype
version:    0.0.1-SNAPSHOT
packaging:  maven-archetype
```

O `pom.xml` do parcial declara a extensão `org.apache.maven.archetype:archetype-packaging:3.4.1`, o plugin `maven-archetype-plugin:3.4.1` em `pluginManagement`, o `xml-maven-plugin:1.2.1` na fase `generate-resources` e o `groovy-maven-plugin:2.1.1` para compor o pós-processador (programa que ajusta o projeto depois da geração) na fase `process-resources`. O `xml-maven-plugin` executa a transformação de identidade (`archetype-metadata-identity.xsl`) sobre o agregador `archetype-metadata.xml` e achata as entidades XML em um descritor único em `target/classes/META-INF/maven/`. O plugin Groovy usa Groovy 4.0.28, a mesma versão já usada no módulo raiz. O parcial não declara dependência de produção nem de teste.

O catálogo segue a convenção do shell: um agregador com entidades XML, 9 fragmentos `property-*.xml`, 2 fragmentos de fileset e a transformação de identidade. O JAR do parcial leva o descritor achatado, sem `DOCTYPE`; o plugin não resolve entidades externas a partir do JAR. O `pom.xml` exclui `META-INF/maven/archetype-metadata.xml` da cópia de recursos, para o agregador não sobrescrever o descritor achatado — o mesmo ajuste que o build raiz já faz.

Comandos:

```bash
# na raiz do repositório
mvn -B -f feature-archetype/pom.xml clean install
```

Ordem de instalação:

```bash
mvn -B clean install "-Darchetype.test.skip=true"   # shell
mvn -B -f feature-archetype/pom.xml clean install    # parcial
```

### Por que

- O parcial é realmente standalone (construído e instalado separadamente), sem alterar o ciclo do shell.
- O `pom.xml` raiz não ganha módulo, perfil nem etapa nova; o shell mantém o catálogo e o comportamento.
- A instalação separada permite que o CI falhe de forma clara em cada etapa.
- O parcial reutiliza as versões já fixadas no build raiz; não há biblioteca nova para o app gerado.

### Alternativas descartadas

- **Transformar a raiz em agregador**: mudaria o build principal, o ciclo de instalação e o risco de o shell depender do parcial.
- **Perfil no `pom.xml` raiz**: não cria um artefato separado de fato e mistura os dois ciclos.
- **Copiar o `pom.xml` do shell**: arrastaria recursos e plugins do shell que o parcial não precisa.

### Consequências

- Existem dois comandos de construção e instalação; o README e o CI precisam registrá-los.
- O `mvn test` do módulo raiz não constrói o parcial; a verificação estática do módulo parcial roda no raiz e o artefato só é instalado no comando próprio.
- Nenhuma dependência de produção é adicionada ao app gerado.

## D2 — Acionamento direto, sentinela e modo raiz

### Contexto

O Maven Archetype Plugin 3.4.1, em modo parcial (`partial=true`), escolhe o destino nesta ordem (comportamento confirmado por decompilação):

1. Se `<outputDirectory>/<artifactId>` existe e contém `pom.xml`, faz o merge do `archetype-resources/pom.xml` nesse `pom.xml` e gera os modelos dentro de `<outputDirectory>/<artifactId>`.
2. Senão, se `<outputDirectory>/pom.xml` existe, faz o merge nesse `pom.xml` e gera os modelos em `<outputDirectory>`.
3. Senão, gera em `<outputDirectory>/<artifactId>` e cria o `pom.xml`.

O plugin sempre processa `archetype-resources/pom.xml`; ele não pode faltar. O merge combina propriedades, dependências, build, perfis e reporting, sem sobrescrever a identificação (groupId, artifactId e version) do POM de destino.

### Decisão

Acionar o plugin diretamente na raiz da aplicação, com um `artifactId` sentinela que não existe como pasta:

```bash
mvn -B org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate \
  -DarchetypeGroupId=com.eda-archetype \
  -DarchetypeArtifactId=eda-feature-archetype \
  -DarchetypeVersion=0.0.1-SNAPSHOT \
  -DgroupId=it.e2e \
  -DartifactId=__eda_partial_sentinel__ \
  -Dversion=0.0.1-SNAPSHOT \
  -Dpackage=it.e2e \
  -DoutputDirectory=<app> \
  -DinteractiveMode=false \
  -Dentity_name=Produto \
  -Dentity_package_name=produto \
  <as 9 opções>
```

Como `<app>/pom.xml` existe e `<app>/__eda_partial_sentinel__` não existe, o plugin escolhe o passo 2 e gera na raiz. Nenhuma pasta com o nome sentinela é criada.

O `package` informado é o pacote base (prefixo dos pacotes da aplicação; exemplo: `it.e2e`). O `artifactId` sentinela não é o nome da funcionalidade e não vira pasta; o nome da funcionalidade vem de `entity_name` e `entity_package_name`.

### Por que

- Um comando único, sem wrapper adicional, reduz a superfície de manutenção.
- O sentinela força o modo raiz de forma determinística, sem depender de o nome da funcionalidade não existir.
- O POM da aplicação é o único descritor de build; o parcial não cria um segundo.

### Alternativas descartadas

- **Usar o nome da funcionalidade como `artifactId`**: criaria o risco de o plugin escolher `<app>/<nome>` caso essa pasta existisse; o sentinela elimina a ambiguidade.
- **Chamar o plugin com `outputDirectory` apontando para uma subpasta**: o pós-processador passaria a trabalhar no lugar errado e o POM seria criado na subpasta.
- **Reutilizar o wrapper do plano 019**: foi rejeitado; a Fase 2 deste ciclo usa o plugin direto.

### Consequências

- O operador precisa informar `outputDirectory` e `package` corretamente.
- O comando é mais longo; a documentação corrente precisa trazê-lo completo.
- A raiz segue a ordem do plugin: `outputDirectory/<artifactId>` se tiver `pom.xml`; senão `outputDirectory` se tiver `pom.xml`; senão `outputDirectory/<artifactId>`.

## D3 — Cópia do plugin, guarda pós-cópia e limpeza

### Contexto

A decompilação do plugin 3.4.1 mostra que, no modo parcial, o método de processamento passa `true` para o parâmetro que, em `processTemplate`, **recusa** sobrescrever: se o arquivo de destino existe, o plugin lança `OutputFileExists` com a mensagem `Don't override file ...`. No modo completo, o mesmo parâmetro é `false` e o plugin apenas avisa e pula o arquivo. Portanto:

- O parcial **não sobrescreve** arquivo existente; ele falha antes de escrever aquele arquivo.
- O plugin copia os modelos antes de executar o script de pós-geração; não existe um gancho de pré-validação no plugin.
- Uma colisão de mesmo nome aborta a geração antes do pós-processador; uma divergência de pacote base não é detectada pelo plugin e precisa da guarda.

### Decisão

A guarda roda no pós-processador, depois da cópia do plugin e antes dos geradores (`generator-01` a `generator-04`) e do `snippet-20`. Ela:

1. valida `entity_package_name`;
2. lê o `package` do único `ApiStarter.java` e compara com o `package` informado;
3. verifica se `src/test/resources` existe (marcador de pasta de testes ligada);
4. em falha, remove exatamente os 4 arquivos principais e os 10 de contrato recém-copiados e os diretórios vazios;
5. lança uma exceção com a regra, o caminho examinado e a ação esperada.

A guarda é implementada em `body-08-partial-guard.groovy`, inserido na ordem do compositor antes de `VARIABLES` e `GENERATORS`. Assim, nenhum enum, tipo aninhado, contrato ou teste de esquema foi criado ainda; a limpeza só precisa tratar os 14 arquivos copiados.

### Por que

- O plugin não oferece pré-validação; a única forma de impedir uma aplicação incompatível sem wrapper é validar depois da cópia e limpar.
- Rodar a guarda antes dos geradores mantém a lista de limpeza fechada em 14 arquivos.
- A recusa de sobrescrita do plugin já protege o caso de mesmo nome; a guarda cobre a divergência de pacote e a ausência da pasta de testes.

### Alternativas descartadas

- **Wrapper com staging**: rejeitado neste ciclo; o mecanismo é o plugin direto.
- **Confiar no `OutputFileExists` para tudo**: ele só cobre colisão de nome; não compara o pacote base nem a pasta de testes.
- **Limpar depois dos geradores**: exigiria remover enums, aninhados, contrato e testes de esquema, ampliando o risco de apagar arquivo alheio.

### Consequências

- O fluxo tem uma janela em que os arquivos copiados existem antes da validação; uma falha de I/O nessa janela pode deixar resíduo. O risco é tratado como recuperação manual documentada, não como rollback automático.
- A mensagem de erro precisa ser clara, porque o operador verá a falha depois da cópia.
- A limpeza usa uma lista fechada de caminhos; nunca varre a aplicação inteira.

## D4 — Quatorze modelos e identidade do contrato

### Contexto

O parcial precisa de 4 modelos principais e 10 modelos de contrato. O shell já tem esses modelos, mas a Fase 3 do roadmap (fonte única) só virá depois; na Fase 2, o parcial precisa ser standalone e não pode depender do build do shell.

### Decisão

Copiar os 14 modelos para `feature-archetype/src/main/resources/archetype-resources/`:

```text
src/main/java/__entity_package_name__/
├── __entity_name__.java
├── __entity_name__Controller.java
├── __entity_name__Repository.java
└── __entity_name__Service.java

src/test/java/__entity_package_name__/contract/
├── ContractAttributes.java
├── ContractJson.java
├── ContractKeyDiscardTest.java
├── ContractKeyNormalizationTest.java
├── ContractKeys.java
├── ContractNames.java
├── ContractNavigation.java
├── EntityFields.java
├── MalformedContractTest.java
└── TechnicalIdMappingTest.java
```

Regras de identidade:

| Grupo | Quantidade | Regra |
|---|---:|---|
| Modelos principais | 4 | cópia do shell, sem peças de autenticação, configuração ou rotas compartilhadas |
| Modelos de contrato idênticos | 9 | comparação byte a byte com o shell |
| Modelo de contrato diferente | 1 (`ContractJson.java`) | difere apenas na forma de localizar o contrato |

O `ContractJson.java` do shell localiza o contrato pelo caminho absoluto derivado do próprio pacote:

```java
public static final String CONTRACT_RESOURCE =
        "/" + ContractJson.class.getPackageName().replace('.', '/') + "/contract.json";
```

O `ContractJson.java` do parcial usa o caminho relativo ao próprio pacote:

```java
public static final String CONTRACT_RESOURCE = "contract.json";
```

As duas formas apontam para o mesmo lugar lógico: `src/test/resources/<pacote base com barras>/<entity_package_name>/contract/contract.json`. Nenhuma das duas cita o caminho antigo `src/test/resources/contracts/contract.json`.

O `archetype-resources/pom.xml` do parcial é mínimo e existe só para satisfazer o `processPomWithMerge` do plugin. Ele não declara dependência, etapa, perfil, propriedade de ambiente nem reporting.

### Por que

- O parcial fica standalone e não depende do JAR ou do build do shell.
- A comparação byte a byte dos 9 modelos prova que a única diferença planejada é a localização do contrato.
- O caminho relativo do parcial funciona porque o `ContractJson` e o `contract.json` estão no mesmo pacote de teste.
- O caminho absoluto do shell funciona para qualquer pacote base porque é calculado a partir do próprio pacote da classe.

### Alternativas descartadas

- **Apontar o parcial para os modelos do shell**: quebraria o requisito de artefato standalone e criaria dependência de build.
- **Usar links simbólicos ou uma pasta compartilhada**: não funciona de forma confiável no Windows e antecipa a Fase 3 do roadmap.
- **Gerar o `ContractJson` no pós-processador**: ele é um modelo fixo, não um arquivo que varia com as opções.

### Consequências

- Existe duplicação temporária de 14 modelos; a Fase 3 do roadmap vai unificar a origem.
- A verificação estática do shell compara os 9 modelos e a diferença controlada do décimo.
- O `ContractJson` do shell muda; os outros 9 modelos do shell não.

## D5 — Contrato por funcionalidade e derivação única

### Contexto

O shell grava o contrato em `src/test/resources/contracts/contract.json`. Duas funcionalidades no mesmo app colidiriam nesse caminho. O parcial precisa de um local por funcionalidade, e os três consumidores (persistência, testes de esquema e retenção) precisam concordar.

### Decisão

O contrato fica em:

```text
src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json
```

A derivação é uma função única em `body-14`, com a raiz como parâmetro:

```groovy
Path resolveContractFolder(Path root, String basePackage, String entityFolder) {
    return root
            .resolve((basePackage ?: '').replace('.', '/'))
            .resolve((entityFolder ?: '').trim().replace('.', '/'))
            .resolve('contract')
}
```

Consumidores:

| Consumidor | Raiz | Uso da função |
|---|---|---|
| `generator-03` | `src/test/resources` | resolve a pasta de destino e grava `contract.json` sem sobrescrever |
| `generator-04` | `src/test/resources` e `src/test/java` | lê `contract.json` e grava os testes de esquema no mesmo sufixo de pacote |
| `snippet-20` | `src/test/java` | resolve a pasta e decide manter ou remover o pacote de teste |

No shell, `generator-03` continua guardado por `enable_folder_src_test_java=true`. No parcial, não há essa opção; o `generator-03` grava sempre que `entity_contract_file_path` aponta para um arquivo existente.

### Por que

- O local por funcionalidade evita colisão entre Cliente e Produto.
- Uma função única elimina a causa mais provável de contrato gravado num lugar e lido de outro.
- O parcial não depende de opções que não declara.

### Alternativas descartadas

- **Manter o caminho antigo**: a segunda funcionalidade sobrescreveria o contrato da primeira.
- **Usar um caminho fixo novo compartilhado**: continuaria colidindo entre funcionalidades.
- **Duplicar a regra em cada consumidor**: aumenta o risco de divergência silenciosa.

### Consequências

- O caminho antigo deve desaparecer do código e da documentação correntes; as suítes existentes que o fixam precisam ser atualizadas.
- O `ContractJson` do shell e o do parcial diferem só na localização.
- A verificação precisa cobrir os três consumidores com o mesmo valor.

## D6 — Pós-processador próprio, raiz e log

### Contexto

O pós-processador do shell assume `projectRootFolder = outputDirectory/artifactId` e lê `show_archetype_post_generate_log`, opção que o parcial não declara.

### Decisão

O parcial tem compositor e fragmentos próprios em `feature-archetype/src/main/resources/META-INF/`:

```text
archetype_post_generate_body/
├── body-01-imports.groovy
├── body-02-header.groovy
├── body-03-logging-variables.groovy
├── body-04-global-variables.groovy
├── body-05-path-root-variables.groovy
├── body-06-path-src-main-variables.groovy
├── body-07-path-src-test-variables.groovy
├── body-08-partial-guard.groovy
├── body-11-footer.groovy
├── body-12-file-functions.groovy
├── body-13-folder-functions.groovy
└── body-14-java-source-functions.groovy
archetype_post_generate_variables/     # 6 bindings usados pelo pós-processador
archetype_post_generate_generators/    # 01, 02, 03, 04
archetype_post_generate_snippets/      # 20
```

Regra de raiz, espelhando o plugin:

```groovy
Path output = Paths.get(request.outputDirectory)
Path candidate = output.resolve(request.artifactId)
Path projectRootFolder
if (candidate.resolve("pom.xml").toFile().isFile()) {
    projectRootFolder = candidate
} else if (output.resolve("pom.xml").toFile().isFile()) {
    projectRootFolder = output
} else {
    projectRootFolder = candidate
}
```

Log próprio:

```groovy
final String PARTIAL_LOG_PROPERTY = 'eda.feature.post.generate.log'
boolean partialPostGenerateLogEnabled() {
    return System.getProperty(PARTIAL_LOG_PROPERTY, 'false').toBoolean()
}
```

A propriedade é interna e não é opção do catálogo. O operador pode ligá-la com `-Deda.feature.post.generate.log=true`.

### Por que

- A raiz espelha o plugin, então o pós-processador funciona no modo raiz.
- O parcial não lê opção que não declara.
- O log é diagnóstico, não uma capacidade do produto gerado; não deve virar flag do catálogo.

### Alternativas descartadas

- **Reutilizar o pós-processador do shell**: ele lê opções que o parcial não declara e assume uma pasta de projeto nova.
- **Declarar `show_archetype_post_generate_log` no parcial**: criaria uma opção nova, violando o FR-005.
- **Log sempre ligado**: poluiria a saída e não permitiria demonstrar o controle.

### Consequências

- O compositor precisa validar os marcadores e imports, como o do shell.
- O log liga e desliga sem erro.
- O nome do sentinela não aparece como pasta.

## D7 — Migração do shell e documentação

### Contexto

O caminho antigo aparece no `ContractJson` do shell, nos geradores, no `snippet-20`, nas suítes, nos fixtures e no README. A Fase 2 precisa alinhar o shell ao novo local sem reescrever a história.

### Decisão

Atualizar no shell:

- `body-14` com a função única de derivação;
- `generator-03`, `generator-04` e `snippet-20` para usar a função;
- `ContractJson` para o caminho absoluto derivado do pacote;
- `property-20-entity_contract_file_path.xml` para o comentário novo;
- suítes e fixtures existentes que fixam o caminho antigo;
- README e os dois documentos correntes do procedimento.

Não alterar documentos históricos (`specs/_archive/`, specs de ciclos anteriores, contratos antigos e registros de bugs) nem artefatos do mapa do projeto (`graphify-out/`).

### Por que

- Dois padrões de contrato no mesmo repositório quebrariam a Fase 3 do roadmap.
- A documentação corrente precisa ensinar o caminho novo; a histórica é registro.

### Alternativas descartadas

- **Migrar projetos já gerados**: fora de escopo (FR-039).
- **Reescrever a documentação histórica**: violaria o FR-026.
- **Deixar o shell no caminho antigo**: criaria dois padrões.

### Consequências

- A fixture `entity-contract` continua com 43 testes verdes, agora no novo local.
- A varredura do caminho antigo precisa excluir documentos históricos e o mapa do projeto.
- O README não publica contagem de verificações.

## D8 — Verificações, fixture, cenário combinado e CI

### Contexto

O runner do módulo raiz já executa 46 suítes e o classpath de teste tem Groovy, `groovy-json` e Velocity. O CI instala o shell, roda as fixtures e faz a checagem opt-in do JAR.

### Decisão

Manter as suítes no módulo raiz. Criar 5 suítes do parcial + 1 helper + 1 suíte combinada:

| Suíte | Categoria | O que prova |
|---|---|---|
| `PartialModuleDefinitionTest` | definição | GAV, `partial=true`, 9 opções, 2 conjuntos, 14 modelos, 9 contratos idênticos, diferença controlada do `ContractJson`, ausência do caminho antigo, sem opção nova |
| `PartialInvocationGuardTest` | acionamento | sentinela, raiz, guarda, limpeza e mensagens |
| `PartialPostProcessorCompositionTest` | montagem | ordem, marcadores, imports, log e ausência de opção não declarada |
| `PartialPostProcessorBehaviorTest` | comportamento | POM mínimo, derivação única, `generator-03/04`, `snippet-20` |
| `PartialTemplatesTest` | modelos | 4 principais e 10 de contrato com lombok/custom ligados e desligados |
| `PartialHarness` | helper | montagem e execução das suítes |
| `CombinedScenarioTest` | combinado | shell + parcial, árvore, build, rotas e guardas |

A fixture `src/test/resources/partial/partial-feature/` tem `scenario.properties`, `sample-contract.json` e `expected-tree.txt`. Ela fica fora de `src/test/resources/projects/` para não entrar na matriz de fixtures do shell. As suítes usam o harness e não declaram dependência no módulo parcial.

Ordem do CI:

```text
1. mvn -B clean install "-Darchetype.test.skip=true"   # shell + suítes do raiz
2. mvn -B -f feature-archetype/pom.xml clean install    # parcial
3. mvn -B test "-Deda.combined=true"                    # cenário combinado
4. mvn -B clean integration-test                        # fixtures do shell
5. mvn -B test "-Deda.verify.installed.jar=true"        # checagem opt-in
```

### Por que

- Reutiliza o runner e as dependências existentes; não cria um segundo build de teste.
- A verificação estática do shell lê o módulo parcial sem construí-lo.
- O combinado prova o fluxo real; as fixtures do shell continuam rodando.
- A ordem shell → parcial → combinado respeita a dependência e o Princípio VI.

### Alternativas descartadas

- **Colocar as suítes no módulo parcial**: exigiria dependências novas e um segundo runner.
- **Só usar fixtures**: fixture não chama rotas HTTP.
- **Job separado no CI**: duplicaria checkout, JDK e instalação.

### Consequências

- O CI fica mais longo; o combinado é opt-in localmente.
- O app precisa de H2 em memória e de argumentos de datasource na inicialização.
- O teste precisa tratar porta ocupada, timeout e processo órfão.

## D9 — Fronteira do POM

### Contexto

O plugin sempre processa `archetype-resources/pom.xml` e faz merge no POM da aplicação. O POM mínimo não pode trazer o build do módulo.

### Decisão

O `archetype-resources/pom.xml` contém apenas:

```xml
<project>
  <modelVersion>4.0.0</modelVersion>
  <groupId>com.eda-archetype.feature</groupId>
  <artifactId>feature-resource</artifactId>
  <version>0.0.1-SNAPSHOT</version>
  <packaging>jar</packaging>
</project>
```

Sem `<parent>`, `<properties>`, `<dependencies>`, `<build>`, `<profiles>`, `<reporting>` ou `<distributionManagement>`. O merge preserva o GAV da aplicação. O critério de aceite é semântico: 0 seções do módulo no POM da aplicação; reformatação é aceita.

### Por que

- A aplicação continua com 1 POM e 0 seções indevidas.
- O build do módulo fica isolado em `feature-archetype/pom.xml`.

### Alternativas descartadas

- **Copiar o POM do shell**: traria plugins e dependências indevidas.
- **Não ter `archetype-resources/pom.xml`**: o plugin falha no modo parcial.

### Consequências

- O POM da aplicação pode ser reformatado pelo merge; a comparação é por seções.
- O POM mínimo nunca é copiado como arquivo separado para a aplicação.

## D10 — Validação de entrada e acionamento seguro

### Contexto

`entity_package_name` com pontos quebra o conjunto de arquivos empacotado. O shell permite pontos; o parcial não pode permitir, porque o nome vira pasta e pacote ao mesmo tempo.

### Decisão

- `entity_package_name` no parcial usa `^[a-z][a-z0-9_]*$`.
- O descritor valida cedo; a guarda revalida antes dos geradores e usa a limpeza segura.
- O acionamento usa o sentinela `__eda_partial_sentinel__`.
- Atributos customizados são informados explicitamente; a ausência usa `enable_custom_entity_attributes=false`.
- As mensagens dizem a regra, o caminho examinado e a ação esperada.

### Por que

- Validar cedo evita depuração confusa e resíduo.
- O sentinela elimina a ambiguidade do modo raiz.
- O padrão `false` mantém o comportamento do shell.

### Alternativas descartadas

- **Corrigir a regex do shell**: fora de escopo; o shell continua com a limitação.
- **Aceitar pontos e converter em barras**: mudaria o significado do pacote e quebraria a coincidência com a pasta.

### Consequências

- A única diferença de opção entre shell e parcial é a regex de `entity_package_name`.
- A suíte precisa registrar essa diferença planejada.

## Fatos verificados

- O Maven Archetype Plugin 3.4.1 tem o campo `partial` no descritor e o modo parcial descrito em D2/D3 (decompilação de `archetype-descriptor`, `archetype-common` e do plugin).
- No modo parcial, o plugin passa `true` ao parâmetro que recusa sobrescrita; um arquivo existente produz `OutputFileExists` (`Don't override file ...`).
- O plugin sempre processa `archetype-resources/pom.xml` e o merge não sobrescreve a identificação do POM de destino.
- O repositório tem 26 pastas em `src/test/resources/projects`; o README registra 22 e está desatualizado.
- O runner tem 46 suítes registradas (48 arquivos `.groovy`, 2 auxiliares).
- O caminho antigo aparece no shell, nas suítes, nos fixtures e no README; a Fase 2 o remove do código e da documentação correntes.
- O app gerado usa H2 e Spring Security condicional; com `enable_jwt_authentication=false`, as rotas ficam abertas e o H2 pode ser configurado por argumentos de inicialização.
- O `CoverageRegistryTest` varre `src/main` e exclui `archetype-resources`; o módulo `feature-archetype/` fica fora do gate.

## Riscos residuais

| Risco | Mitigação |
|---|---|
| O plugin mudar de comportamento em outra versão | versão fixada em 3.4.1 no comando e no `pom.xml`; suítes de definição e combinado |
| Uma colisão de mesmo nome abortar a cópia e deixar arquivos anteriores | o plugin recusa sobrescrever; a recuperação manual é documentada |
| O contrato antigo voltar em uma suíte ou documento | varredura global e verificação estática do caminho antigo |
| O POM da aplicação ser reformatado | comparação semântica por seções; GAV preservado |
| O combinado ficar instável por porta ou processo | porta livre, espera com timeout, `destroy` no `finally`, H2 em memória |
| O artefato em cache mascarar o resultado | instalação limpa e ordem shell → parcial → combinado, conforme o Princípio VI |
| `outputDirectory` sem `pom.xml` | o plugin cria `<outputDirectory>/__eda_partial_sentinel__`; a guarda falha por ausência de `ApiStarter` e a remoção dessa pasta é manual e documentada |

## Próximos artefatos

- [data-model.md](./data-model.md): entidades, invariantes e transições.
- [contracts/generated-tree.md](./contracts/generated-tree.md): árvore gerada, caminhos e fronteira do POM.
- [contracts/invocation-and-guard.md](./contracts/invocation-and-guard.md): acionamento, sentinela, guarda e limpeza.
- [contracts/post-processor.md](./contracts/post-processor.md): composição, derivação do contrato, geradores e log.
- [contracts/verification-suites.md](./contracts/verification-suites.md): suítes, fixture, comandos e CI.
- [contracts/public-docs.md](./contracts/public-docs.md): README, procedimento e comentário da opção.
- [quickstart.md](./quickstart.md): roteiro de validação.
