<a id="eda-archetype" name="eda-archetype"></a>
# Eda Archetype

<a id="indice" name="indice"></a>
## Índice

- <a href="#tecnologias-utilizadas">Tecnologias Utilizadas 🛠️</a>
  - <a href="#tecnologias-utilizadas-nucleo-do-archetype-build-e-empacotamento">1) Núcleo do Archetype (build e empacotamento)</a>
  - <a href="#tecnologias-utilizadas-templates-e-metadata">2) Templates e Metadata</a>
  - <a href="#tecnologias-utilizadas-scripts-e-automacao">3) Scripts e Automação</a>
  - <a href="#tecnologias-utilizadas-inferencia-agentica-com-ai">4) Inferência Agêntica com IA</a>
  - <a href="#tecnologias-utilizadas-testabilidade">5) Testabilidade</a>


- <a href="#maven-archetype-system">Maven Archetype System 🏗️</a>
  - <a href="#maven-archetype-system-cores">1) Cores ⚛️</a>
    - <a href="#maven-archetype-system-cores-flags-maven-archetype-generate">1.1) Flags p/ 'maven:Archetype:Generate'</a>
    - <a href="#maven-archetype-system-cores-manejo-de-arquivos-groovy">1.2) Manejo de Arquivos c/ Groovy</a>
    - <a href="#maven-archetype-system-cores-testes-relativos-ao-archetype">1.3) Testes Relativos ao Archetype</a>


  - <a href="#maven-archetype-system-fluxo">2) Anatomia dos 3 slots</a>


  - <a href="#maven-archetype-system-velocity">3) Velocity📍</a>


- <a href="#maven-coordinates">Maven Coordinates do Projeto 📍</a>
  - <a href="#maven-coordinates-configuration-project">1) Configuration Project 🔧</a>
  - <a href="#maven-coordinates-pom-xml">2) POM.xml 📝</a>
  - <a href="#maven-coordinates-folder-structure">3) Folder Structure 🗂️</a>


- <a href="#mapa-das-linhas-do-tempo">Mapa das Linhas do Tempo</a>
  - <a href="#mapa-tempo-visao">Visão geral — o ciclo completo</a>
  - <a href="#mapa-tempo-pre">Pré-processamento</a>
  - <a href="#mapa-tempo-processamento">Processamento</a>
  - <a href="#mapa-tempo-pos">Pós-processamento</a>
  - <a href="#mapa-tempo-artefato">Artefato — instalação do archetype no M2</a>


- <a href="#glossario">Glossário</a>
  - <a href="#glossario-conceitos">1) Conceitos que costumam confundir</a>
  - <a href="#glossario-termos">2) Termos</a>


- <a href="#modulacao-da-aplicacao">Modulação da Aplicação</a>
  - <a href="#modulacao-da-aplicacao-modulacao-de-dominio">1) Modulação de Domínio</a>
  - <a href="#modulacao-da-aplicacao-modulacao-com-maven">2) Modulação com Maven</a>
  - <a href="#modulacao-da-aplicacao-modulacao-com-microservicos">3) Modulação com Microserviços</a>
  - <a href="#modulacao-da-aplicacao-nomes-e-identidade">4) Nomes e Identidade da Aplicação</a>
    - <a href="#modularizacao-da-aplicacao-metodologia-monolito-modular">4.1) Metodologia: monolito modular</a>
    - <a href="#modularizacao-da-aplicacao-os-nomes-que-nao-sao-a-mesma-coisa">4.2) Os nomes que não são a mesma coisa</a>
    - <a href="#modularizacao-da-aplicacao-regras-de-inferencia-do-pacote">4.3) Regras de inferência do pacote</a>
    - <a href="#modularizacao-da-aplicacao-exemplo-pet-shop-feliz">4.4) Exemplo: Pet Shop Feliz</a>
    - <a href="#modularizacao-da-aplicacao-exemplo-clinica-do-dr-antonio">4.5) Exemplo: Clínica do Dr. Antônio</a>
    - <a href="#modularizacao-da-aplicacao-combinacoes-e-erros-comuns">4.6) Combinações e erros comuns</a>
    - <a href="#modularizacao-da-aplicacao-o-que-o-gerador-faz-com-esses-nomes">4.7) O que o gerador faz com esses nomes</a>

  
- <a href="#procedimento-para-especificacao-spec">Procedimento para Especificação/Spec</a>
  - <a href="#procedimento-para-especificacao-spec-como-usar-no-opencode-ou-no-github-spec-kit">Como usar no 'OpenCode' OU no 'GitHub Spec Kit'</a>
  - <a href="#exemplo-de-prompt-para-spec">Exemplo de Prompt para Spec</a>
  - <a href="#procedimento-para-especificacao-spec-onde-estao-as-regras-de-formacao-do-contrato">Onde estão as regras de formação do contrato</a>
  - <a href="#procedimento-para-especificacao-spec-onde-usar-cada-abordagem">Onde usar cada abordagem</a>


- <a href="#inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli">Inferência de Contrato e Use-Case: do 'Prompt 
  no Agente' ao 'Maven Archetype Generate' 🧠</a>
  - <a href="#inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-o-que-entra-na-spec-ou-prompt">1) O que entra na Spec ou Prompt</a>
  - <a href="#inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-onde-cada-informacao-vai-parar">2) Onde cada informação vai parar</a>
  - <a href="#inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-o-exemplo-ponta-a-ponta">3) O exemplo, ponta a ponta</a>
  - <a href="#inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-as-tres-regras-que-mais-surpreendem">4) As três regras que mais surpreendem</a>
  - <a href="#inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-o-portao-final-e-o-resultado">5) A Validação final 🚪</a>
  - <a href="#llm-maven-flags-inference">6) Pasta  de Prompts de Inferência: llm-maven-flags-inference</a>
    - <a href="#llm-maven-flags-inference-01-entrada-e-mapa-do-procedimento">01-entrada-e-mapa-do-procedimento</a>
    - <a href="#llm-maven-flags-inference-02-resolucao-das-entradas-do-spec">02-resolucao-das-entradas-do-spec</a>
    - <a href="#llm-maven-flags-inference-03-preparacao-do-agente">03-preparacao-do-agente</a>
    - <a href="#llm-maven-flags-inference-04-classificacao-e-identidade-do-contrato">04-classificacao-e-identidade-do-contrato</a>
    - <a href="#llm-maven-flags-inference-05-gerenciamento-de-modulos">05-gerenciamento-de-modulos</a>
    - <a href="#llm-maven-flags-inference-06-coordenadas-e-destino-da-geracao">06-coordenadas-e-destino-da-geracao</a>
    - <a href="#llm-maven-flags-inference-07-atributos-e-tipos-do-contrato">07-atributos-e-tipos-do-contrato</a>
    - <a href="#llm-maven-flags-inference-08-decisao-e-materializacao-do-contrato">08-decisao-e-materializacao-do-contrato</a>
    - <a href="#llm-maven-flags-inference-09-montagem-do-comando-maven">09-montagem-do-comando-maven</a>
    - <a href="#llm-maven-flags-inference-10-relato-do-contrato">10-relato-do-contrato</a>
    - <a href="#llm-maven-flags-inference-11-execucao-e-relatorio-final">11-execucao-e-relatorio-final</a>
    - <a href="#llm-maven-flags-inference-12-templates-de-contrato">12-templates-de-contrato</a>
    - <a href="#llm-maven-flags-inference-13-referencias-normativas-do-procedimento">13-referencias-normativas-do-procedimento</a>


- <a href="#montagem-dos-arquivos-de-archetype">Montagem do Artefato (Build) 🏗️</a>
  - <a href="#montagem-dos-arquivos-de-archetype-archetype-metadata-xml">1) Archetype-Metadata.xml 🏗️</a>
  - <a href="#montagem-dos-arquivos-de-archetype-archetype-post-generate-groovy">2) Archetype-Post-Generate.groovy 🧬</a>
  - <a href="#montagem-dos-arquivos-de-archetype-auditoria-de-selos-e-etapas">3) Auditoria de selos e etapas 🔍</a>

- <a href="#instalacao">Instalação do Archetype no M2 📦</a>
  - <a href="#instalacao-pre-requisitos">Pré-requisitos</a>
  - <a href="#instalacao-instalar-e-publicar-este-archetype">Instalar e publicar este archetype</a>


- <a href="#acrescentando-novas-flags">Acrescentando Novas Flags ao Catálogo ➕️</a>
  - <a href="#acrescentando-novas-flags-areas-alteradas-pela-adicao">1) Areas alteradas pela adição:</a>
  - <a href="#acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo">2) EXEMPLO PRATICO (na mao) - Flag c/ MANIPULACAO de Pasta e Arquivo:</a>
    - <a href="#acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-1-criar-a-pasta-e-os-arquivos-dentro-do-archetype-resources">PASSO 1 - Criar a pasta e os arquivos dentro do ARCHETYPE-RESOURCES:</a>
    - <a href="#acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-2-criar-a-property-property-38-enable-s3-storage-xml">PASSO 2 - Criar a property 'PROPERTY-38-ENABLE_S3_STORAGE.XML':</a>
    - <a href="#acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-3-registrar-a-entity-da-nova-property-no-archetype-metadata-xml">PASSO 3 - Registrar a ENTITY da nova property no 'ARCHETYPE-METADATA.XML':</a>
    - <a href="#acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-4-criar-os-fileset-xml-um-arquivo-por-fileset">PASSO 4 - Criar os 'FILESET-*.XML' (um arquivo por <code>&lt;fileSet&gt;</code>):</a>
    - <a href="#acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-5-registrar-os-filesets-no-archetype-metadata-xml">PASSO 5 - Registrar os filesets no 'ARCHETYPE-METADATA.XML':</a>
    - <a href="#acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-6-criar-o-variables-nn-s3-storage-groovy">PASSO 6 - Criar o 'VARIABLES-NN-S3-STORAGE.GROOVY':</a>
    - <a href="#acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-7-criar-o-snippet-nn-s3-storage-groovy-a-manobra-real">PASSO 7 - Criar o 'SNIPPET-NN-S3-STORAGE.GROOVY' (a manobra real):</a>
    - <a href="#acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-8-adicionar-na-fixture-de-teste">PASSO 8 - Adicionar na 'FIXTURE' de teste:</a>
    - <a href="#acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-9-recriar-o-archetype-e-testar">PASSO 9 - Recriar o ARCHETYPE e TESTAR:</a>
    - <a href="#acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-resumo-9-arquivos-criados-3-editados-em-2-arquivos-existentes">RESUMO - 9 arquivos CRIADOS + 3 EDITADOS (em 2 arquivos existentes):</a>
    - <a href="#acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-o-que-nao-foi-feito-e-nao-precisa-ser">O QUE NAO FOI FEITO (e nao precisa ser):</a>


  - <a href="#acrescentando-novas-flags-padronizacao">3) Padronização:</a>


- <a href="#testabilidade">Testabilidade: Artefato × Módulo Gerado 🧪</a>
  - <a href="#testabilidade-onde-os-testes-vivem">1) ONDE OS TESTES VIVEM</a>
  - <a href="#testabilidade-o-que-cada-pasta-cobre">2) O QUE CADA PASTA COBRE</a>
  - <a href="#21-schema-test-entidade-contrato-gerado-na-aplicacao">2.1) SCHEMA TEST ENTIDADE-CONTRATO (gerado na aplicacao)</a>
  - <a href="#testabilidade-como-rodar-maven">3) COMO RODAR (Maven)</a>
  - <a href="#testabilidade-verify-groovy-o-hook-pos-build">4) verify.groovy — o hook pós-build 🔬</a>
  - <a href="#testabilidade-trabalhar-com-um-verify-groovy">5) TRABALHAR COM UM <code>verify.groovy</code></a>
  - <a href="#testabilidade-sanity-check-completo-1-comando">6) SANITY CHECK COMPLETO (1 prompt)</a>


- <a href="#prompt-manejo-agente">Prompt para Manejo do Agente (OpenCode) 🧪</a>


- <a href="#flags-do-mvn-archetype-generate">Flags do mvn archetype:generate 🤖</a>
  - <a href="#flags-do-mvn-archetype-generate-onde-cada-efeito-acontece">Onde cada efeito acontece</a>
  - <a href="#flags-do-mvn-archetype-generate-property-built-in-fora-do-catalogo">0. Property built-in (fora do catálogo)</a>
  - <a href="#flags-do-mvn-archetype-generate-projeto">1. Projeto</a>
    - <a href="#flags-do-mvn-archetype-generate-projeto-metadados-do-projeto">1.1 Metadados do projeto</a>
    - <a href="#flags-do-mvn-archetype-generate-projeto-ambiente-de-build">1.2 Ambiente de build</a>
    - <a href="#flags-do-mvn-archetype-generate-projeto-idioma-flags-reservadas">1.3 Idioma — flags reservadas</a>
    - <a href="#flags-do-mvn-archetype-generate-projeto-dependencias-externas">1.4 Dependências externas</a>
  - <a href="#flags-do-mvn-archetype-generate-dominio">2. Domínio</a>
  - <a href="#flags-do-mvn-archetype-generate-servidor-http">3. Servidor HTTP</a>
  - <a href="#flags-do-mvn-archetype-generate-seguranca">4. Segurança</a>
  - <a href="#flags-do-mvn-archetype-generate-repositorio-git">5. Repositório Git</a>
  - <a href="#flags-do-mvn-archetype-generate-produtividade">6. Produtividade</a>
  - <a href="#flags-do-mvn-archetype-generate-observabilidade">7. Observabilidade</a>
  - <a href="#flags-do-mvn-archetype-generate-externalizacao-de-propriedades">8. Externalização de Propriedades</a>
    - <a href="#flags-do-mvn-archetype-generate-externalizacao-de-propriedades-formato-do-arquivo">8.1 Formato do arquivo</a>
    - <a href="#flags-do-mvn-archetype-generate-externalizacao-de-propriedades-sistema-de-binding">8.2 Sistema de binding</a>
    - <a href="#flags-do-mvn-archetype-generate-externalizacao-de-propriedades-testes-do-binding">8.3 Testes do binding</a>
  - <a href="#flags-do-mvn-archetype-generate-estrutura-de-testes">9. Estrutura de testes</a>
  - <a href="#flags-do-mvn-archetype-generate-grafo-de-dependencias">Grafo de dependências</a>


- <a href="#funcionalidades">Funcionalidades do Módulo Gerado 🛠️</a>
  - <a href="#funcionalidades-contratos-a-fonte-da-verdade-do-modulo-da-api">Contratos📜: a 'Fonte da Verdade' do Módulo da API</a>


- <a href="#cronograma-do-projeto">Cronograma do Projeto 🏗️</a>
  - <a href="#cronograma-do-projeto-milestones">1) Milestones 📅</a>
  - <a href="#cronograma-do-projeto-task-planning">2) Task Planning 📝️</a>
  - <a href="#cronograma-do-projeto-concluded-tasks">3) Concluded Tasks ✅</a>
  - <a href="#cronograma-do-projeto-next-version">4) Next Version 🔮️</a>

---












<a id="tecnologias-utilizadas" name="tecnologias-utilizadas"></a>
## Tecnologias Utilizadas 🛠️ <a href="#indice">↑ topo</a>

> Contexto técnico deste projeto; não é fluxo.

* Escopo: as tecnologias **deste projeto** (o gerador). A stack dos projetos **gerados** não faz parte desta seção.

<a id="tecnologias-utilizadas-nucleo-do-archetype-build-e-empacotamento" name="tecnologias-utilizadas-nucleo-do-archetype-build-e-empacotamento"></a>
### 1) Núcleo do Archetype (build e empacotamento) <a href="#indice">↑ topo</a>

| Tecnologia | Versão | Por quê |
|---|---|---|
| **Java** | JDK que roda o Maven (sem `maven.compiler.release` fixado) / 21 (default gerado) | Linguagem base do archetype e dos projetos que ele gera. O `pom.xml` do archetype não fixa a versão de compilação: vale o JDK do build. O default do catálogo é `java_version=21`; as fixtures de integração usam 17. |
| **Apache Maven** | 3.9.x | Coração do projeto: lifecycle, build e distribuição do artefato via `~/.m2`. O archetype **é** um artefato Maven (`packaging=maven-archetype`). |
| **Maven Archetype Plugin** | 3.4.1 | Mecanismo central: `archetype:generate` materializa a árvore do projeto, `archetype:jar` empacota o JAR, `integration-test` valida as fixtures e `update-local-catalog` registra o archetype no catálogo local. |
| **Archetype Packaging** | 3.4.1 | Extension do Maven que habilita o `packaging=maven-archetype` e os **3 slots** do JAR (metadata + resources + post-generate). |

<a id="tecnologias-utilizadas-templates-e-metadata" name="tecnologias-utilizadas-templates-e-metadata"></a>
### 2) Templates e Metadata <a href="#indice">↑ topo</a>

| Tecnologia | Versão | Por quê |
|---|---|---|
| **Apache Velocity** | (via plugin) | Motor de templates do `filtered="true"`: renderiza os placeholders `${...}` nos `archetype-resources/` durante a geração. |
| **XML + XML Entities + XSLT** | - | O catálogo de flags é fragmentado (29 `property-*.xml` + 13 `fileset-*.xml` + DOCTYPE com 42 entities) e materializado por um XSLT identidade — evita um XML monolítico e mantém cada flag revisável isoladamente. |
| **XML Maven Plugin** | 1.2.1 | Executa a transformação XSLT na fase `generate-resources`, gerando o `archetype-metadata.xml` final em `target/classes`. |

**Árvore de templates:** **87 templates** em `src/main/resources/archetype-resources/` (contagem guardada por teste).

<a id="tecnologias-utilizadas-scripts-e-automacao" name="tecnologias-utilizadas-scripts-e-automacao"></a>
### 3) Scripts e Automação <a href="#indice">↑ topo</a>

| Tecnologia | Versão | Por quê |
|---|---|---|
| **Apache Groovy** | 4.0.28 | Linguagem dos scripts do build: pós-processador (`archetype-post-generate.groovy`), compositor e o runner de suíte. Escolhida por rodar nativo dentro do Maven e manipular arquivos/XML com pouca cerimônia. |
| **Groovy Maven Plugin** | 2.1.1 | Executa os scripts Groovy dentro do lifecycle (`process-resources` para compor o pós-processador, `test` para as suítes). |

<a id="tecnologias-utilizadas-inferencia-agentica-com-ai" name="tecnologias-utilizadas-inferencia-agentica-com-ai"></a>
### 4) Inferência Agêntica com IA <a href="#indice">↑ topo</a>

| Tecnologia | Por quê |
|---|---|
| **Markdown empacotado (`llm-maven-flags-inference/`)** | Procedimento de Inferencia: papel do agente, leitura do JAR, regras de formação do contrato e templates. Viaja dentro do JAR. Infere flags do Maven Archetype visando operá-lo a partir das flags inferidas. |
| **JSON** | Formato do contrato de use-case e dos templates de contrato. |
| **SHA-256** | Nome determinístico do arquivo de contrato materializado (hash da forma canônica). |

<a id="tecnologias-utilizadas-testabilidade" name="tecnologias-utilizadas-testabilidade"></a>
### 5) Testabilidade <a href="#indice">↑ topo</a>

| Tecnologia | Versão | Por quê |
|---|---|---|
| **JUnit 4** | 4.13.2 | Uma das três dependências declaradas (com `velocity-engine-core` e `groovy-json`, ambas em `test`) — mas o `surefire` do archetype não roda nada: não existe `*Test.java` no `src/test/java`. As classes JUnit reais viajam no **projeto gerado**. |
| **Groovy (suítes próprias)** | 4.0.28 | As suítes do archetype são scripts Groovy com checks próprios (sem infra JUnit), executados pelo `groovy-maven-plugin` na fase `test` — o build falha se qualquer check falhar. A lista e a contagem ficam em `run-archetype-post-generate-tests.groovy` (fonte da verdade). |








<a id="maven-archetype-system" name="maven-archetype-system"></a>
## Maven Archetype System 🏗️ <a href="#indice">↑ topo</a>

> Anatomia do artefato e da geração; não é uma linha do tempo.

<a id="maven-archetype-system-cores" name="maven-archetype-system-cores"></a>
### 1) Cores ⚛️ <a href="#indice">↑ topo</a>

<a id="maven-archetype-system-cores-flags-maven-archetype-generate" name="maven-archetype-system-cores-flags-maven-archetype-generate"></a>
**1.1) Flags p/ 'maven:Archetype:Generate':**
  * Arquivo: [ARCHETYPE-METADATA.XML](src/main/resources/META-INF/maven/archetype-metadata.xml):
  * Conceito:
    * Arquivo de configuração do archetype
    * Contendo:
      * as propriedades que serao capturadas para o uso no MVN CLI
      * Estrutura do Archetype e seus respectivos arquivos e pastas
  * Formacao do arquivo: Ver o item **'Archetype-Metadata.xml'** desta documentacao
  * Local:
    * [src \ "MAIN" \ resources \ _META-INF_ \ _**"MAVEN"**_ \ ](src/main/resources/META-INF/maven)
    * 02 - Setores (**_FileSet_** + **_RequiredProperties_**):
      * **_Setor 01:_** [_FileSets_](src/main/resources/META-INF/maven/archetype_metadata_filesets)
        * **Distribuicao atual:** **13 arquivos** `fileset-<NN>-<flag>[-parte].xml`, com **um `<fileSet>` por arquivo** (numerados `01` a `13`).
        * **Packaged** Tag:
          * **Conceito:**
            - A tag `packaged` controla como os arquivos serao estruturados
            - durante a geracao do projeto a partir do archetype,
            - especificamente em relacao a estrutura de pacotes Java.
            - Portanto:
              - os arquivos determinados neste _fileSet_
              - serao automaticamente movidos para a estrutura:
                + **"src/main"** OU
                + **"src/test"**

          * **packaged="true":**
            * **Comportamento esperado:**
              - Os arquivos SERAO organizados seguindo
              - a estrutura do _**pacote base do projeto**_
              - Por exemplo:
                + Se o pacote base for _"com.empresa.app"_. Um arquivo:
                  + _'Controller.Java'_ definido em **"src/main/java** / _Controller.java"_
                    + sera movido para _"src/main/java_ / **_com/empresa/app_** / _Controller.java"_
                  + _'ControllerTest.java'_ definido em **"src/test/java** / _ControllerTest.java"_
                    + sera movido para _"src/test/java_ / **_com/empresa/app_** / _ControllerTest.java"_
            * **Casos tipicos:**
              + Arquivos Java (.java)
              + Testes unitarios
              + Recursos especificos de classes.

          * **packaged="false":**
            * **Comportamento esperado:**
              - Os arquivos NAO seguirao a estrutura do _**pacote base do projeto**_
              - Permanecerao exatamente onde foram definidos no archetype
                - _**src/main/resources**_ / _properties_ / _**config.properties**_
            * **Casos Tipicos:**
              - Arquivos de configuracao global (application.properties)
              - Scripts de banco de dados
              - Arquivos de documentacao
              - Recursos estaticos (imagens, CSS, etc)

        * _Filtered_:
          * **Conceito:**
            - E um mecanismo para substituicao de variaveis (placeholders) no arquivo.
            - O Maven aplica o 'motor do velocity' nos elementos anotados por essa tag.
          * **filtered="true":**
            * **Comportamento esperado:**
              - O Maven procura por 'placeholders', nos padroes _**${variavel}**_ no arquivo.
              - Substituindo-os por valores pre-definidos no 'requiredProperties'.
          * **filtered="false":**
            * **Comportamento esperado:**
              - O arquivo seria copiado exatamente como esta.
              - Os placeholders **_${variavel}_** seriam ignorados.

        * _Enconding_:
          * **Conceito:**
            - E crucial para o tratamento correto de caracteres especiais.
          * **encoding="UTF-8":**
            * **Comportamento esperado:**
              - Caracteres como **ç, ã, é** sao processados corretamente.
              - **Emojis** sao mantidos.
              - Idiomas complexos **(chinês, arabe, etc)** sao processados corretamente.
          * **"SEM encoding":**
            * **Comportamento observado:**
              - Pode ocorrer mojibake (corrupcao de caracteres), exemplo:
                - "Configuração" _ficaria_ "ConfiguraÃ§Ã£o"
                - "país" _ficaria_ "paÃ­s"

        * _Outros tipos de Tags_:
          * **Conceito:** tags complementares do `<fileSet>` que configuram aspectos especificos do empacotamento.
            - _directory_: Define o diretorio fonte dos arquivos.
            - _includes_: Define padroes de inclusao de arquivos.
            - _excludes_: Define padroes de exclusao de arquivos.
            - _followSymlinks_: (true/false) - Se deve seguir links simbolicos.
            - _lineEnding_: Define o tipo de quebra de linha (keep, unix, windows, lf, crlf).

        * Estrutura das Tags:
        ```xml
        <fileSet
                filtered="true"
                packaged="true"
                encoding="UTF-8"
                followSymlinks="false"
                lineEnding="unix">
          <directory>src/main/resources</directory>
          <includes>
            <include>**/*.properties</include>
          </includes>
          <excludes>
            <exclude>**/*.tmp</exclude>
          </excludes>
        </fileSet> 
        ```

      * **_Setor 02:_** [_RequiredProperty_](src/main/resources/META-INF/maven/archetype_metadata_required_properties)
         * **Distribuicao atual:** **29 arquivos** `property-<NN>-<flag>.xml` (numerados `02` a `37`, com lacunas), **um por flag**.
         * Conceito:
           - Define propriedades que serao capturadas pelo **_SWITCHES -D_** do Maven CLI
         * Utilidade Pratica:
           - Captura **_SWITCHES -D_** fornecendo-as p/ a 'montagem' do Archetype
         * Caso de uso:
         1. Usuario deve _obrigatoriamente fornecer_ o **_-Denable_minha_flag_** no MVN CLI
            - **defaultValue** AUSENTE
            - Caso contrario, o MAVEN "prompetara"(geracao interativa)
              - Indagando o Switch **_-Denable_minha_flag_** omitido
              ```xml
                <requiredProperty key="enable_minha_flag">
                    <defaultValue></defaultValue>
                </requiredProperty>
              ```
         2. Usuario OMITE (NAO fornece) a Switch o **_-Denable_minha_flag_** do Maven CLI
            - (PROMPT INTERATIVO DO MAVEN) Define value for property 'enable_minha_flag':
               - **defaultValue** PRESENTE
               - MAVEN "nao prompetara"(geracao interativa)
                 - **defaultValue** sera usado
              ```xml
                  <requiredProperty key="enable_minha_flag">
                      <defaultValue>false</defaultValue>
                  </requiredProperty>
              ```

              - Exemplo de OMISSAO DA SWITCH 'enable_minha_flag':
                - mvn archetype:generate -DarchetypeGroupId=seu.grupo

<a id="maven-archetype-system-cores-manejo-de-arquivos-groovy" name="maven-archetype-system-cores-manejo-de-arquivos-groovy"></a>
**1.2) Manejo de Arquivos c/ Groovy (seguido da geracao do archetype):**
  * Arquivo: [ARCHETYPE-POST-GENERATE.GROOVY (GERADO)](target/classes/META-INF/archetype-post-generate.groovy)
  * Conceito:
    * Arquivo Groovy de manejo de pastas/arquivos, **APOS** a geracao do ARchetype
    * Contendo:
      * Codigo Groovy de manejo de pastas/arquivos
      * Formacao do arquivo: Ver item **'Archetype-Post-Generate.groovy'** desta documentacao
    * Local: **NAO existe em `src/`**. O unico artefato final fica em [target/classes/META-INF/](target/classes/META-INF) e viaja dentro do JAR.
  * Visibilidade (importante):
    * `target/` esta no `.gitignore`, e o IDE normalmente o exclui da arvore do projeto — por isso o arquivo **nao aparece** no Project view.
    * Ele so existe depois do build: `mvn clean process-resources` (ou qualquer fase posterior) recria.
    * Para abrir no IDE: `Ctrl+Shift+N` (IntelliJ) e digitar `archetype-post-generate.groovy`; ou abrir direto o caminho acima.
  * Conceito:
    * Script GROOVY nativo (build-time) que COMPOE o `archetype-post-generate.groovy` a partir dos snippets em `META-INF/archetype_post_generate_body/`, `..._variables/`, `..._generators/` e `..._snippets/`.
  * Local:
    * [src \ "MAIN" \ groovy \](src/main/groovy/)
  * Invocado por: `org.codehaus.gmaven:groovy-maven-plugin:2.1.1` (goal `execute`) na fase `process-resources`. Configurado em `pom.xml` (raiz).
  * Output: `target/classes/META-INF/archetype-post-generate.groovy` (gerado a cada build; `mvn clean` apaga, o proximo build recria).

<a id="maven-archetype-system-cores-testes-relativos-ao-archetype" name="maven-archetype-system-cores-testes-relativos-ao-archetype"></a>
**1.3) Testes Relativos ao Archetype:**
  * Local: [src \ "TEST" \ resources \ _projects_ \ _**"BASIC"**_ \ ](src/test/resources/projects/basic)
  * Conceito:
	* Arquivo de propriedades(requiredProperties) do archetype
	* Responsavel pelo _**teste do Archetype**_
	* Esse teste é realizado na fase `integration-test`, depois de `package` (o artefato já está montado).

<a id="maven-archetype-system-fluxo" name="maven-archetype-system-fluxo"></a>
### 2) Anatomia dos 3 slots <a href="#indice">↑ topo</a>

| Slot no JAR | Constante | Obrigatório? |
|---|---|---|
| `META-INF/maven/archetype-metadata.xml` | `ARCHETYPE_DESCRIPTOR` | sim |
| `archetype-resources/` | `ARCHETYPE_RESOURCES` | sim |
| `META-INF/archetype-post-generate.groovy` | `ARCHETYPE_POST_GENERATION_SCRIPT` | opcional |

> O fluxo de uso está no [Mapa das Linhas do Tempo](#mapa-das-linhas-do-tempo).

<a id="maven-archetype-system-velocity" name="maven-archetype-system-velocity"></a>
### 3) Velocity📍 <a href="#indice">↑ topo</a>

* [User Guide](https://velocity.apache.org/engine/2.4.1/user-guide.html)
* [VTL Reference](https://velocity.apache.org/engine/2.4.1/vtl-reference.html)








<a id="maven-coordinates" name="maven-coordinates"></a>
## Maven Coordinates do Projeto 📍 <a href="#indice">↑ topo</a>

> Setup do projeto; não é fluxo.

* [Click to check the Coordinates Documentation](https://maven.apache.org/pom.html#Maven_Coordinates)

<a id="maven-coordinates-configuration-project" name="maven-coordinates-configuration-project"></a>
### 1) Configuration Project 🔧 <a href="#indice">↑ topo</a>

<img alt="" height="303" src="assets/spr_init_config.png" width="300"/>

<a id="maven-coordinates-pom-xml" name="maven-coordinates-pom-xml"></a>
### 2) POM.xml 📝 <a href="#indice">↑ topo</a>

<img alt="" height="140" src="assets/spr_init_pom.png" width="314"/>

<a id="maven-coordinates-folder-structure" name="maven-coordinates-folder-structure"></a>
### 3) Folder Structure 🗂️ <a href="#indice">↑ topo</a>

<img alt="" height="400" src="assets/spr_init_folder_structure.png" width="150"/>











<a id="mapa-das-linhas-do-tempo" name="mapa-das-linhas-do-tempo"></a>
## Mapa das Linhas do Tempo <a href="#indice">↑ topo</a>

> Leia esta seção antes das demais. As linhas do tempo são o mapa; as seções seguintes são os zooms.

<a id="mapa-tempo-visao" name="mapa-tempo-visao"></a>
### 1) Visão geral — o ciclo completo <a href="#indice">↑ topo</a>

```text
🧭  O CICLO COMPLETO — DO PROMPT AO MÓDULO

┌──────────────────────────────────────────────┐
│ USUÁRIO (agente de código: OpenCode)         │
│ prompt:                                       │
│   use-case                                    │
│   package + pasta de destino (path)           │
│   contrato JSON                               │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ PRÉ-PROCESSAMENTO (INFERÊNCIA)               │
│ pasta llm-maven-flags-inference/             │
│ spec → Gates A–D → 43 documentos → contrato    │
│ → flags → comando                            │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ PROCESSAMENTO                                │
│ mvn archetype:generate                       │
│ (flags inferidas no pré-processamento)       │
│ metadata → resources (Velocity)              │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ PÓS-PROCESSAMENTO (GROOVY)                   │
│ modularização                                │
│ manejo de pastas e arquivos                  │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ VERIFICAÇÃO                                  │
│ execução de testes para confirmação          │
│ do módulo gerado                             │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ MÓDULO GERADO                                │
│ módulo de API gerado com o contrato          │
│ e o use case inferidos                       │
│ no pré-processamento                         │
└──────────────────────────────────────────────┘
```

<a id="mapa-tempo-pre" name="mapa-tempo-pre"></a>
### 2) Pré-processamento <a href="#indice">↑ topo</a>

```text
🧠  PRÉ-PROCESSAMENTO (INFERÊNCIA) — A IA ANTES DO COMANDO

┌──────────────────────────────────────────────┐
│ 1. PROMPT DIGITADO PELO USUÁRIO              │
│    no agente de código (OpenCode)            │
│    na spec do Spec Kit                       │
│    use-case + tipo de módulo + package       │
│    + pasta de destino (path) + contrato JSON │
│    validação: Gates A–D                      │
│    (use-case, contrato, ordem, destino)      │
└──────────────────────┬───────────────────────┘
                       ▼
┌────────────────────────────────────────────────────────────────┐
│ 2. CADEIA DE PROMPTS                                           │
│ pasta llm-maven-flags-inference/                               │
│                                                                │
│ 01-entrada-e-mapa-do-procedimento/ (2)                         │
│ 02-resolucao-das-entradas-do-spec/ (6)                         │
│ 03-preparacao-do-agente/ (2)                                   │
│ 04-classificacao-e-identidade-do-contrato/ (3)                 │
│ 05-gerenciamento-de-modulos/ (4)                               │
│ 06-coordenadas-e-destino-da-geracao/ (3)                       │
│ 07-atributos-e-tipos-do-contrato/ (10)                         │
│ 08-decisao-e-materializacao-do-contrato/ (4)                   │
│ 09-montagem-do-comando-maven/ (2)                              │
│ 10-relato-do-contrato/ (2)                                     │
│ 11-execucao-e-relatorio-final/ (5)                             │
│ 12-templates-de-contrato/ (6)                                  │
│ 13-referencias-normativas-do-procedimento/ (5)                 │
│                                                                │
│ 54 arquivos: 48 Markdown + 6 JSON                              │
│ distribuição: 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5 │
│                                                                │
│ 43 documentos, nesta ordem:                                    │
│  1 01/01 validar a entrada                                     │
│  2 01/02 mapear os arquivos                                    │
│  3 02/01 resolver o use case                                   │
│  4 02/02 validar o contrato                                    │
│  5 02/03 resolver o destino                                    │
│  6 02/04 resolver o application name                           │
│  7 02/05 resolver o pacote base                                │
│  8 02/06 resolver as opções                                    │
│  9 03/01 definir o papel do agente                             │
│ 10 03/02 localizar o archetype                                 │
│ 11 04/01 classificar as chaves                                 │
│ 12 04/02 resolver o nome da entidade                           │
│ 13 04/03 resolver o pacote da entidade                         │
│ 14 05/01 resolver o tipo de módulo                             │
│ 15 05/02 resolver o módulo raiz                                │
│ 16 05/03 resolver o pai e o domínio                            │
│ 17 05/04 registrar o sandbox                                   │
│ 18 06/01 emitir o pacote base                                  │
│ 19 06/02 emitir o application name                             │
│ 20 06/03 emitir o destino                                      │
│ 21 07/01 extrair os atributos                                  │
│ 22 07/02 normalizar os atributos                               │
│ 23 07/03 serializar os atributos                               │
│ 24 07/04 resolver os tipos                                     │
│ 25 07/05 resolver os enums                                     │
│ 26 07/06 resolver os imports                                   │
│ 27 07/07 derivar o modelo aninhado                             │
│ 28 07/08 serializar os tipos                                   │
│ 29 07/09 serializar os enums                                   │
│ 30 07/10 serializar os imports                                 │
│ 31 08/01 selecionar os valores                                 │
│ 32 08/02 validar contra o catálogo                             │
│ 33 08/03 materializar o contrato                               │
│ 34 08/04 emitir o caminho                                      │
│ 35 09/01 montar o template do comando                          │
│ 36 09/02 verificar o checklist                                 │
│ 37 10/01 relatar a proveniência                                │
│ 38 10/02 relatar as fontes                                     │
│ 39 11/01 executar a geração                                    │
│ 40 11/02 verificar o módulo                                    │
│ 41 11/03 tratar a falha                                        │
│ 42 11/04 classificar os entregáveis                            │
│ 43 11/05 emitir o relatório                                    │
└──────────────────────────────┬─────────────────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ 3. INFERÊNCIA (LLM)                          │
│    contrato + flags + proveniência           │
│    proveniência = origem de cada flag        │
│    (contrato, derivada, inferência, default) │
│    contrato materializado em disco           │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ 4. COMANDO                                   │
│    montagem da linha                         │
│    mvn archetype:generate                    │
│    execução do comando Maven                 │
└──────────────────────────────────────────────┘
```

<a id="mapa-tempo-processamento" name="mapa-tempo-processamento"></a>
### 3) Processamento <a href="#indice">↑ topo</a>

```text
🔧  PROCESSAMENTO — O MAVEN ARCHETYPE GENERATE
    (flags inferidas no pré-processamento)

┌──────────────────────────────────────────────┐
│ 1. CATÁLOGO DE FLAGS                         │
│    descrições das propriedades e filesets    │
│    no archetype-metadata.xml                 │
│    29 properties + 13 filesets + 42 entities │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ 2. METADATA                                  │
│    archetype-metadata.xml montado pelo       │
│    xml-maven-plugin +                        │
│    archetype-metadata-identity.xsl           │
│    fileSet + requiredProperty                │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ 3. RESOURCES                                 │
│    Velocity substitui ${...} nos templates   │
│    de archetype-resources/ (filtered=true)   │
│    a partir das flags                        │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ 4. ÁRVORE DO MÓDULO                          │
│    projeto gerado no destino: pastas e       │
│    arquivos já renderizados pelo Velocity    │
└──────────────────────────────────────────────┘
```

<a id="mapa-tempo-pos" name="mapa-tempo-pos"></a>
### 4) Pós-processamento <a href="#indice">↑ topo</a>

```text
🧬  PÓS-PROCESSAMENTO (GROOVY) — DEPOIS DA GERAÇÃO
    manejo de pastas e arquivos

┌──────────────────────────────────────────────┐
│ ENTRADAS DO COMPOSER                         │
│                                              │
│ body/ (19)       imports, paths, helpers     │
│ variables/ (22)  flags                       │
│ generators/ (8)  enums, POJOs, contrato      │
│ snippets/ (23)   mantém/exclui/renomeia      │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ COMPOSER                                     │
│ ArchetypePostGenerateComposer.groovy         │
│ usa as 4 entradas acima para montar o        │
│ arquivo final                                │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ archetype-post-generate.groovy               │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ RUNTIME                                      │
│ manejo de pastas e arquivos                  │
│ enums                                        │
│ POJOs                                        │
│ classes aninhadas (nested)                   │
│ contrato                                     │
│ modularização do projeto                     │
└──────────────────────────────────────────────┘
```

<a id="mapa-tempo-artefato" name="mapa-tempo-artefato"></a>
### 5) Artefato — instalação do archetype no M2 <a href="#indice">↑ topo</a>

```text
🧰  ARTEFATO — INSTALAÇÃO DO ARCHETYPE NO M2
    build + testes + instalação; não gera módulo
    (generate-resources → process-resources →
     test → integration-test → install)

┌──────────────────────────────────────────────┐
│ 1. METADATA                                  │
│    archetype-metadata.xml (core + DOCTYPE)   │
│    montado por xml-maven-plugin +            │
│    archetype-metadata-identity.xsl           │
│    a partir de:                              │
│    archetype_metadata_filesets/ (13)         │
│    archetype_metadata_required_properties/   │
│    (29)                                      │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ 2. PÓS-PROCESSADOR                           │
│    archetype-post-generate.groovy            │
│    montado por                               │
│    ArchetypePostGenerateComposer.groovy      │
│    a partir de:                              │
│    body (19)                                 │
│      (archetype_post_generate_body/)        │
│    variables (22)                            │
│      (archetype_post_generate_variables/)   │
│    generators (8)                            │
│      (archetype_post_generate_generators/)  │
│    snippets (23)                             │
│      (archetype_post_generate_snippets/)    │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ 3. TESTES UNITÁRIOS                          │
│    src/test/archetype-post-generate/         │
│    runner:                                   │
│    src/test/groovy/                          │
│    run-archetype-post-generate-tests.groovy  │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ 4. FIXTURES + verify.groovy                  │
│    src/test/resources/projects/              │
│    24 pastas                                 │
│    cada uma com:                             │
│    archetype.properties, goal.txt,           │
│    verify.groovy                             │
└──────────────────────┬───────────────────────┘
                       ▼
┌──────────────────────────────────────────────┐
│ 5. INSTALAÇÃO                                │
│    JAR em ~/.m2/repository/                  │
│    com/eda-archetype/eda-archetype/          │
│    0.0.1-SNAPSHOT/                           │
│    dentro do JAR:                            │
│    META-INF/maven/archetype-metadata.xml     │
│                                              │
│    catálogo local:                           │
│    ~/.m2/repository/archetype-catalog.xml    │
│    (lista o archetype instalado;             │
│    não é o archetype-metadata.xml)           │
└──────────────────────────────────────────────┘
```

<a id="glossario" name="glossario"></a>
## Glossário <a href="#indice">↑ topo</a>

<a id="glossario-conceitos" name="glossario-conceitos"></a>
### 1) Conceitos que costumam confundir <a href="#indice">↑ topo</a>

| Dúvida | Resposta |
|---|---|
| Proveniência | Origem de cada flag: contrato, derivada, inferência ou default. |
| Inferência × comando | Inferência produz contrato/flags; comando monta e executa a linha. |
| Catálogo de flags | Descrições de properties/filesets no `archetype-metadata.xml`. |
| Catálogo local × metadata | `archetype-catalog.xml` no M2 lista archetypes; `archetype-metadata.xml` viaja no JAR. |
| Árvore do módulo | Projeto gerado no destino, não o template. |
| Testes unitários | `src/test/archetype-post-generate/` + runner. |
| Fixtures + `verify.groovy` | `src/test/resources/projects/`; cada pasta tem os três arquivos. |
| `verify.groovy` | Hook do artefato, não do módulo gerado. |

<a id="glossario-termos" name="glossario-termos"></a>
### 2) Termos <a href="#indice">↑ topo</a>

| Termo | Definição |
|---|---|
| Linha do tempo | Sequência didática em cascata; cada passo tem O que é / Entra / Sai / Onde vive. |
| Artefato | O archetype construído e instalado no M2. |
| Módulo gerado | O projeto que sai do `mvn archetype:generate`. |
| Pré-processamento (Inferência) | IA: prompt, Gates, cadeia de prompts, contrato, flags e comando. |
| Processamento | Maven Archetype Generate: metadata + resources. |
| Pós-processamento | Groovy: modularização e manejo de pastas/arquivos. |
| Verificação | Execução de testes para confirmação do módulo gerado. |
| Cadeia de prompts | 13 subpastas e 43 documentos ordenados dentro de `llm-maven-flags-inference/`. |
| Inferência | Derivação do contrato, flags e proveniência. |
| Comando | Montagem e execução do `mvn archetype:generate`. |
| Geração | Metadata + resources + post-generate. |
| Catálogo de flags | Descrições de properties/filesets no `archetype-metadata.xml`. |
| Catálogo local | `archetype-catalog.xml` no M2; lista archetypes instalados. |
| Proveniência | Origem de cada flag. |
| Pipeline do artefato | Fragmentos → XSLT/compositor → JAR → testes → `~/.m2`. |
| Testes do artefato | Suítes unitárias, fixtures e `verify.groovy`. |
| Testes do módulo | JUnit 5 e schema test. |
| `verify.groovy` | Hook da verificação do artefato; não é verificação pós-comando. |
| Application Name | Identidade estável da aplicação; vira `artifactId`. |
| Artifact ID | Coordenada Maven do app; igual ao Application Name. |
| Package Base | Prefixo dos pacotes; vira `groupId` e `package`. |
| Entity Package | Sufixo do pacote da entidade; não entra no package base. |
| Monolito modular | Um app, N módulos/pacotes de domínio, um jar. |

<a id="modulacao-da-aplicacao" name="modulacao-da-aplicacao"></a>
## Modulação da Aplicação 🧱 <a href="#indice">↑ topo</a>

> Como o archetype organiza a aplicação em módulos.

- A flag `moduleType` escolhe o tipo, usando seis valores em três tipos/categorias:
  - domínio (1):
    - `domain-root`
    - `domain-child`
  - Maven (2):
    - `maven-root`
    - `maven-child`
  - Microserviços (3):
    - `microservice-root`
    - `microservice-child`

- **Quem resolve a modulação:** os prompts de `05-gerenciamento-de-modulos/`: `01-resolver-tipo-de-modulo.md` (tipo), `02-resolver-domain-root.md` (caminhos da raiz), `03-resolver-domain-child-e-destino-do-dominio.md` (projeto pai e pasta do domínio) e `04-verificar-sandbox.md` (sandbox e verificação). Eles leem o tipo, descobrem e validam o projeto pai, distinguem o `targetDomainDir` (a pasta do domínio no pai) do `outputDirectory` e registram o sandbox. A saída é o estado `modulo_resolvido`, consumido pelos prompts seguintes: nenhum outro prompt repete a regra.
- `targetDomainDir` e `outputDirectory` nunca são o mesmo caminho; o sandbox é temporário e nunca vira destino final.
- A modulação não forma contrato: as regras de contrato ficam nas categorias `04-classificacao-e-identidade-do-contrato/`, `07-atributos-e-tipos-do-contrato/`, `08-decisao-e-materializacao-do-contrato/` e `10-relato-do-contrato/`; aqui só se resolve o módulo.

- Implementados até o momento:
  - `domain-root`
  - `domain-child` (modulação por domínio)
- Reservados para futura implementação (qualquer um aborta com `ERRO [<valor>] MOD-10`):
  - `maven-root`
  - `maven-child`
  - `microservice-root`
  - `microservice-child`

<a id="modulacao-da-aplicacao-modulacao-de-dominio" name="modulacao-da-aplicacao-modulacao-de-dominio"></a>
<a id="modulacao-de-dominio" name="modulacao-de-dominio"></a>
### 1) Modulação de Domínio <a href="#indice">↑ topo</a>

> Módulos filho/feature/secundário:

- **Ideia**:
  - Como o archetype escolhe o tipo de módulo
  - Entrega um 'módulo filho/feature/secundário'
  - p/ integração ao 'módulo pai/root/primário'?

- **Flag**: `moduleType` (default `domain-root`) com seis valores:
  - Modulação por domínio:
    - `domain-root` e `domain-child`;
  - Modulação por Maven:
    - `maven-root` e `maven-child` — reservados, recusados com `ERRO [<valor>] MOD-10`;
  - Modulação em microsserviços:
    - `microservice-root` e `microservice-child` — reservados, recusados com `ERRO [<valor>] MOD-10`;
  - valor desconhecido: `ERRO [<valor>] MOD-11`, com a lista dos seis valores permitidos.

- **Marcador do pai/root/primário**:
  - `<edaModuleType>domain-root</edaModuleType>` no pom;
  - a classe de inicialização varre o pacote base.

- **Filho/feature/secundário**: gerado em sandbox `archetype-sandbox-*` (dentro de `java.io.tmpdir`) e copiado para o pai.
  - inclusões do domínio em:
    - `src/main/java/<groupId do pai>/<domínio>`
    - `src/test/java`
    - `src/test/resources`
    - `src/test/resources/contracts/<domínio>/contract.json`;
  - exclusões do filho:
    - `pom.xml`
    - `**/ApiStarter.java`;
  - o `config/` pertence ao domínio e é copiado com ele.
  - recursos de identidade do filho (ficam fora do pai):
    - `application*.properties`
    - `application*.yml`
    - `banner.txt`
    - `logback*.xml`.

- **Contrato namespaced**:
  - `src/test/resources/contracts/<domínio>/contract.json`;
  - com o campo `package` reescrito para `<groupId do pai>.<domínio>`.

- **Proteção**:
  - lock `.archetype-domain-child.lock`;
  - journal `.archetype-domain-child.journal` no pai; só o dono remove; journal órfão aborta com `MOD-08`.

- **Rollback**:
  - qualquer falha de cópia ou ajuste desfaz o que foi criado e deixa o pai inalterado.

- **Passos manuais**:
  - classe de inicialização do root, pom do pai, rotas e beans, schema do banco, `mvn test` no pai e regeneração de raízes antigas sem o marcador.

- **Cenários**: E (raiz + filho + `mvn -q test` no pai) e F (cinco abortos) na seção de testabilidade.

- **Contagens públicas**:
  - 29 flags
  - 42 entidades
  - 72 fragmentos:
    - 19 `body/`
    - 22 `variables/`
    - 8 `generators/`
    - 23 `snippets/`
  - 13 filesets
  - 87 templates
  - 54 arquivos de procedimento.

- **Exemplo de 'Menção/Invocação no Agente'**:
  - [PROMPT PARA HOMOLOGAÇÃO MANUAL (Geração via OpenCode) 🧪](#prompt-homologacao-manual-geracao-via-opencode)

<a id="modulacao-da-aplicacao-modulacao-com-maven" name="modulacao-da-aplicacao-modulacao-com-maven"></a>
### 2) Modulação com Maven <a href="#indice">↑ topo</a>

- Valores reservados:
  - `maven-root` (raiz de um multi-módulo Maven)
  - `maven-child` (módulo filho).

- Desenho futuro:
  - o pai agregaria os módulos no `pom.xml` (`<modules>`);
  - o filho entraria como `<module>`;
  - a cópia seletiva e o contrato seguiriam o mesmo desenho do domínio.

- Por enquanto:
  - use `domain-root`/`domain-child`.

<a id="modulacao-da-aplicacao-modulacao-com-microservicos" name="modulacao-da-aplicacao-modulacao-com-microservicos"></a>
### 3) Modulação com Microserviços <a href="#indice">↑ topo</a>

- Valores reservados: `microservice-root` (serviço raiz) e `microservice-child` (serviço derivado).
- Desenho futuro: cada serviço teria deploy e configuração próprios, com contrato e testes isolados; a topologia pai/filho seria opcional.
- Por enquanto: use `domain-root`/`domain-child`.

<a id="modulacao-da-aplicacao-nomes-e-identidade" name="modulacao-da-aplicacao-nomes-e-identidade"></a>
<a id="modularizacao-da-aplicacao" name="modularizacao-da-aplicacao"></a>
### 4) Nomes e Identidade da Aplicação <a href="#indice">↑ topo</a>

> Como um Application Name, um Package Base e N entidades convivem no mesmo app.

<a id="modularizacao-da-aplicacao-metodologia-monolito-modular" name="modularizacao-da-aplicacao-metodologia-monolito-modular"></a>
#### 4.1) Metodologia: monolito modular <a href="#indice">↑ topo</a>

- Um app = um Application Name = um Artifact ID = um jar.
- N entidades = N pacotes de domínio dentro do mesmo app.
- Cada entidade é gerada com o mesmo Application Name; mudam apenas `entity_name` e `entity_package_name`.
- O archetype gera um app por execução. A divisão em N bibliotecas (C1) ou N pacotes (C2) é decisão posterior.

| Topologia | Apps | Módulos | Jars | É monolito modular? |
|---|---|---|---|---|
| C1 | 1 | N bibliotecas Maven | 1 | Sim |
| C2 | 1 | N pacotes | 1 | Sim |
| A | N | N apps independentes | N | Não |
| B | N + POM raiz | N apps | N | Não |

> C1 e C2 são topologias de monolito modular. O archetype atual gera um app; a divisão em N bibliotecas ou N pacotes é decisão posterior.

<a id="modularizacao-da-aplicacao-os-nomes-que-nao-sao-a-mesma-coisa" name="modularizacao-da-aplicacao-os-nomes-que-nao-sao-a-mesma-coisa"></a>
#### 4.2) Os nomes que não são a mesma coisa <a href="#indice">↑ topo</a>

| Nome | O que é | Exemplo Pet Shop |
|---|---|---|
| Application Name | identidade estável do app | `petshop-feliz` |
| Artifact ID | coordenada Maven; igual ao Application Name | `petshop-feliz` |
| Package Base | prefixo dos pacotes; vira `groupId` e `package` | `br.com.petshopfeliz` |
| Entity Package | sufixo do pacote da entidade | `veterinario` |
| Entity Class | classe Java da entidade | `Veterinario` |

- `artifactId` nunca é `entity_name`.
- `package base` nunca é o pacote da entidade.
- `entity_package_name` pode ser explícito no contrato; senão deriva de `entity_name` pela regra mecânica. Inferência a partir do use case só vale para a allowlist (`entity_name` e `moduleType`).

<a id="modularizacao-da-aplicacao-regras-de-inferencia-do-pacote" name="modularizacao-da-aplicacao-regras-de-inferencia-do-pacote"></a>
#### 4.3) Regras de inferência do pacote <a href="#indice">↑ topo</a>

O `PACKAGE BASE` tem duas origens possíveis:

1. **Declarado no prompt (spec)** — o operador escreve a entrada `3. PACKAGE BASE`; o agente usa o valor como está.
2. **Ausente no prompt (spec)** — o agente **infere** (deriva) o valor a partir do `APPLICATION NAME`.

> **“Explícito” aqui significa declarado no prompt/spec que o agente recebe** — não é um valor extraído do contrato JSON.

**Com `PACKAGE BASE` declarado no prompt (spec):**

- `groupId` = `PACKAGE BASE`.
- `package` = `PACKAGE BASE`.
- `artifactId` = `APPLICATION NAME`.
- Pacote da entidade = `PACKAGE BASE + "." + entity_package_name`.
- O valor declarado vence; o `artifactId` não muda.

> **Onde ver isso no prompt:** os [Cenários A–D](#prompt-homologacao-manual-geracao-via-opencode) declaram `3. PACKAGE BASE` preenchido com `br.com.loja`.

**Sem `PACKAGE BASE` no prompt (spec):**

- `ORG_DOMAIN` = `br.com`.
- Segmento = application name sem hífens: `petshop-feliz` → `petshopfeliz`.
- `PACKAGE BASE` = `br.com` + `"."` + `petshopfeliz`.
- `groupId` e `package` = `br.com.petshopfeliz`.
- Pacote da entidade = `br.com.petshopfeliz.veterinario`.

**Precedência:**

- `PACKAGE BASE` declarado e válido vence.
- Ausente + application name presente: deriva.
- Ausente + application name ausente: `STOP-IN-05`.
- `PACKAGE BASE` declarado inválido: `STOP-IN-05`.
- `PACKAGE BASE` terminando em `"." + entity_package_name`: `STOP-IN-05`.

**Regras:**

- `APPLICATION NAME` é obrigatório; nunca vem da entidade.
- Application name válido: `^[a-z][a-z0-9]*(-[a-z0-9]+)*$`.
- Package base válido: `^[a-z][a-z0-9]*(\.[a-z][a-z0-9]*)+$`.

<a id="modularizacao-da-aplicacao-exemplo-pet-shop-feliz" name="modularizacao-da-aplicacao-exemplo-pet-shop-feliz"></a>
#### 4.4) Exemplo: Pet Shop Feliz <a href="#indice">↑ topo</a>

| Item | Valor |
|---|---|
| Application Name | `petshop-feliz` |
| Artifact ID | `petshop-feliz` |
| Package Base derivado | `br.com.petshopfeliz` |
| Pacote da entidade | `br.com.petshopfeliz.veterinario` |
| Entity Class | `Veterinario` |
| `spring.application.name` | `petshop-feliz` |
| Jar | `petshop-feliz-1.0.0-SNAPSHOT.jar` |

```text
groupId=br.com.petshopfeliz
artifactId=petshop-feliz
package=br.com.petshopfeliz
entity_name=Veterinario
entity_package_name=veterinario
```

Override explícito:

- `PACKAGE BASE=br.com.empresa.petshop`.
- Pacote da entidade = `br.com.empresa.petshop.veterinario`.
- `artifactId` continua `petshop-feliz`.

<a id="modularizacao-da-aplicacao-exemplo-clinica-do-dr-antonio" name="modularizacao-da-aplicacao-exemplo-clinica-do-dr-antonio"></a>
#### 4.5) Exemplo: Clínica do Dr. Antônio <a href="#indice">↑ topo</a>

- Domínio: `drantonio.com.br`.
- `PACKAGE BASE=br.com.drantonio`.
- Application Name: `clinica-dr-antonio`.
- Artifact ID: `clinica-dr-antonio`.

| Entity Class | `entity_package_name` | Pacote |
|---|---|---|
| `Medico` | `medico` | `br.com.drantonio.medico` |
| `Enfermeiro` | `enfermeiro` | `br.com.drantonio.enfermeiro` |
| `Paciente` | `paciente` | `br.com.drantonio.paciente` |

- As três gerações usam o mesmo `clinica-dr-antonio`.
- Sem package base explícito, o derivado seria `br.com.clinicadrantonio` e os pacotes `br.com.clinicadrantonio.medico`, `br.com.clinicadrantonio.enfermeiro` e `br.com.clinicadrantonio.paciente`.

<a id="modularizacao-da-aplicacao-combinacoes-e-erros-comuns" name="modularizacao-da-aplicacao-combinacoes-e-erros-comuns"></a>
#### 4.6) Combinações e erros comuns <a href="#indice">↑ topo</a>

| Application Name | `PACKAGE BASE` | `groupId`/`package` | `artifactId` | Pacote da entidade |
|---|---|---|---|---|
| `petshop-feliz` | ausente | `br.com.petshopfeliz` | `petshop-feliz` | `br.com.petshopfeliz.veterinario` |
| `petshop-feliz` | `br.com.empresa.petshop` | `br.com.empresa.petshop` | `petshop-feliz` | `br.com.empresa.petshop.veterinario` |
| `clinica-dr-antonio` | `br.com.drantonio` | `br.com.drantonio` | `clinica-dr-antonio` | `br.com.drantonio.medico` |
| `clinica-dr-antonio` | ausente | `br.com.clinicadrantonio` | `clinica-dr-antonio` | `br.com.clinicadrantonio.medico` |

Erros comuns:

- `artifactId=paciente`: a entidade nomeia o app.
- `package=br.com.drantonio.medico`: pacote duplicado.
- `APPLICATION NAME: ClinicaDrAntonio`: maiúsculas.
- `PACKAGE BASE: br.com.clinica-dr-antonio`: hífen inválido.

<a id="modularizacao-da-aplicacao-o-que-o-gerador-faz-com-esses-nomes" name="modularizacao-da-aplicacao-o-que-o-gerador-faz-com-esses-nomes"></a>
#### 4.7) O que o gerador faz com esses nomes <a href="#indice">↑ topo</a>

- `pom.xml`: `groupId` e `package` = package base; `artifactId` = application name.
- Jar e pasta raiz: application name.
- `spring.application.name`: application name (`${artifactId}`).
- Pacote da entidade: package base + `entity_package_name`.
- Nenhum template muda; `${artifactId}` já carrega o nome.

<a id="procedimento-para-especificacao-spec" name="procedimento-para-especificacao-spec"></a>
## Procedimento para Especificação/Spec <a href="#indice">↑ topo</a>

> Zoom do nó **Spec** do [Mapa das Linhas do Tempo](#mapa-das-linhas-do-tempo).

<a id="procedimento-para-especificacao-spec-como-usar-no-opencode-ou-no-github-spec-kit" name="procedimento-para-especificacao-spec-como-usar-no-opencode-ou-no-github-spec-kit"></a>
### Como usar no 'OpenCode' OU no 'GitHub Spec Kit' <a href="#indice">↑ topo</a>

* O procedimento completo **está empacotado no JAR** do archetype.
* O operador entrega a **spec**(usando, por ex.: 'GitHub Spec Kit') ao agente(por ex.: OpenCode)
  * A Spec devera obrigatoriamente conter (ORDEM OBRIGATORIA):
    * Preambulo `0. PROCEDIMENTO` — ponteiro para o `01/01` (validar o spec de entrada) dentro do JAR; nao e entrada de derivacao
    * Tipo de Modulo (Root/Principal ou Branch/Secundario)
    * Application Name (obrigatorio; identidade estavel do app)
    * PACKAGE BASE (opcional; sem o nome da entidade)
    * Descricao do USE-CASE desejado para o modulo (OBRIGATORIO)
    * O Contrato que sera fornecido pelo modulo a ser criado (OBRIGATORIO)
    * O Local de destino onde o projeto deve ser gerado (OBRIGATORIO)
  * Detalhes tecnicos adicionais:
    * se forem flags do catalogo, vao no contrato;
    * se forem contexto, vao no use-case;
    * instrucoes de execucao (PowerShell, `mvn clean verify`, IDE) sao opcionais e nao sao entradas de derivacao.
  * Nao fazem parte da Spec: `groupId` (= package base), `artifactId` (= application name), `version` do modulo, flags e defaults — o procedimento resolve.
* OBS1: Os procedimentos de Inferencia sao originariamente 'empacotados' na JAR.
* OBS2: O README não é fonte de runtime, sendo ele mera documentacao.

> ⚠️ **Advertência — premissa de entrada obrigatória.**
> Este modelo de prompt só é válido com o preâmbulo, **as _'duas partes'_, _'nesta ordem'_**, mais a **pasta de destino** e as demais entradas do spec (tipo de módulo, application name e package base):
>
> 1. **use-case** (texto) — seção `5. USE-CASE` ou marcador `USE CASE`;
> 2. **contrato JSON** (objeto não vazio) — seção `6. CONTRATO JSON` ou marcador `CONTRATO`;
> 3. **opções do archetype** (opcional) — seção `7. OPÇÕES DO ARCHETYPE`;
> 4. **pasta de destino** (caminho absoluto) — seção `8. PASTA DE DESTINO`.
>
> O procedimento Para e Reporta quando:
>
> - o use-case estiver **AUSENTE** ou em branco (**Gate A**);
> - o contrato estiver **AUSENTE**, em branco, for `{}` ou **'NAO FOR**' um **'OBJETO JSON'** (**Gate B**);
> - o contrato aparecer **ANTES** do use-case (**Gate C**);
> - a pasta de destino estiver **AUSENTE**, for **relativa/ambígua** ou estiver **dentro da árvore do archetype** (**Gate D**).
>
> O preâmbulo `0. PROCEDIMENTO` não é entrada de derivação: é a ordem de leitura do procedimento dentro do JAR.
> As 6 entradas continuam previstas; 5 são obrigatórias e PACKAGE BASE é opcional. Os Gates A–D permanecem inalterados.
>
> Não reordene as seções, não omita o contrato, não use `none` como substituto e não presuma destino.
> A fonte normativa é `01/01` §0, dentro do JAR.


<a id="exemplo-de-prompt-para-spec" name="exemplo-de-prompt-para-spec"></a>
#### Exemplo de Prompt p/ Spec <a href="#indice">↑ topo</a>
- Checar em:
  - [PROMPT PARA HOMOLOGAÇÃO MANUAL (Geração via OpenCode) 🧪](#prompt-homologacao-manual-geracao-via-opencode)

* A ordem é normativa: 
  * Sequencia: 
    * **use-case primeiro**;
    * **contrato depois**;
    * **pasta de destino** em seguida;
  * Sem qualquer uma delas
    * com o contrato antes do use-case
    * ou com destino dentro da árvore do archetype
    * o procedimento para (Gates A, B, C e D de `01/01` §0).
* O agente começa por `llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md`
  * dentro do JAR empacotado/instalado (`com.eda-archetype:eda-archetype`).
* O `-Dpackage` é sempre o **pacote-base**: o archetype concatena `entity_package_name` automaticamente.
  - ✅ `-Dpackage=br.com.petshopfeliz` → `package br.com.petshopfeliz.veterinario;`
  - ❌ `-Dpackage=br.com.petshopfeliz.veterinario` → `package br.com.petshopfeliz.veterinario.veterinario;`
* `entity_package_name` não é entrada da SPEC; o procedimento deriva. Valor explícito no contrato vence.
* A SPEC não informa `groupId`, `artifactId` nem `version` do módulo.
  * O procedimento deriva `groupId` e `package` do package base, `artifactId` do application name e aplica a `version` default.
  * `artifactId=petshop-feliz` (application name), nunca `veterinario`.

<a id="procedimento-para-especificacao-spec-onde-estao-as-regras-de-formacao-do-contrato" name="procedimento-para-especificacao-spec-onde-estao-as-regras-de-formacao-do-contrato"></a>
### Onde estão as regras de formação do contrato <a href="#indice">↑ topo</a>

* O detalhamento do procedimento não vive mais no README. 
* Ele está empacotado no JAR, em `llm-maven-flags-inference/`, e é lido pelo Agente(ex.: Opencode) antes de qualquer derivação.

**Regras de formação do contrato** (`04-classificacao-e-identidade-do-contrato/`, `07-atributos-e-tipos-do-contrato/`, `08-decisao-e-materializacao-do-contrato/` e `10-relato-do-contrato/`):

| Categoria | Arquivo | Papel |
|---|---|---|
| `04-classificacao-e-identidade-do-contrato/` | `01-classificar-chaves-em-flags-e-atributos.md` | classificação das chaves em flags, metadados e atributos de negócio |
| `04-classificacao-e-identidade-do-contrato/` | `02-resolver-nome-da-entidade.md` | nome da entidade derivado do contrato e do spec |
| `04-classificacao-e-identidade-do-contrato/` | `03-resolver-pacote-da-entidade.md` | pacote da entidade derivado do contrato e do pacote base |
| `07-atributos-e-tipos-do-contrato/` | `01-extrair-atributos.md` | extração dos atributos de negócio |
| `07-atributos-e-tipos-do-contrato/` | `02-normalizar-atributos.md` | normalização dos nomes dos atributos |
| `07-atributos-e-tipos-do-contrato/` | `03-serializar-atributos.md` | serialização da lista de atributos e flag de ativação |
| `07-atributos-e-tipos-do-contrato/` | `04-resolver-tipos.md` | sistema de tipos dos atributos |
| `07-atributos-e-tipos-do-contrato/` | `05-resolver-enums.md` | enums dos atributos |
| `07-atributos-e-tipos-do-contrato/` | `06-resolver-imports.md` | imports e FQNs dos tipos do projeto |
| `07-atributos-e-tipos-do-contrato/` | `07-derivar-pojos-de-objetos-aninhados.md` | modelo de objetos aninhados e definições de POJOs |
| `07-atributos-e-tipos-do-contrato/` | `08-serializar-tipos-em-flags.md` | serialização dos tipos aninhados em flag |
| `07-atributos-e-tipos-do-contrato/` | `09-serializar-enums-em-flags.md` | serialização dos enums em flag |
| `07-atributos-e-tipos-do-contrato/` | `10-serializar-imports-em-flags.md` | serialização dos imports em flag |
| `08-decisao-e-materializacao-do-contrato/` | `01-selecionar-valor-final-por-precedencia.md` | valor final de cada flag pela precedência das fontes |
| `08-decisao-e-materializacao-do-contrato/` | `02-validar-flags-contra-regras-do-catalogo.md` | validação dos valores contra as regras do catálogo |
| `08-decisao-e-materializacao-do-contrato/` | `03-materializar-contrato.md` | materialização do contrato no disco |
| `08-decisao-e-materializacao-do-contrato/` | `04-emitir-caminho-do-contrato.md` | caminho emitido e cópia do contrato para o módulo |
| `10-relato-do-contrato/` | `01-relatar-proveniencia.md` | proveniência dos valores selecionados |
| `10-relato-do-contrato/` | `02-relatar-fontes-descartadas.md` | fontes descartadas |
**Templates de contrato** (`llm-maven-flags-inference/12-templates-de-contrato/`):

| Arquivo | Papel |
|---|---|
| `01-schema-contrato.json` | schema permissivo do contrato |
| `02-contrato-plano.json` | exemplo com campos de negócio no topo |
| `03-contrato-objetos-aninhados.json` | exemplo com objetos aninhados |
| `04-contrato-enums.json` | exemplo com enums |
| `05-contrato-tipos-do-projeto.json` | exemplo com tipos do projeto |
| `06-contrato-attributes-explicito.json` | exemplo com `attributes` explícito |

* Campos de negócio viram atributos da entidade; chaves do catálogo viram flags `-D`.
* O contrato pode trazer a coleção `attributes` explícita, que tem precedência sobre os campos avulsos.
* Cada atributo pode declarar o seu `type`; um tipo do projeto é preservado, nomeia o atributo
  e viaja em `custom_entity_attribute_imports` e/ou `contract_enum_definitions`.
* O contrato materializado é copiado para `src/test/resources/contracts/contract.json` no projeto
  gerado (quando `enable_folder_src_test_java = true`) — é a base dos testes de esquema do módulo.

<a id="procedimento-para-especificacao-spec-onde-usar-cada-abordagem" name="procedimento-para-especificacao-spec-onde-usar-cada-abordagem"></a>
### Onde usar cada abordagem <a href="#indice">↑ topo</a>

| Abordagem | Quando usar | Prós | Contras                        |
|---|---|---|--------------------------------|
| OpenCode | Testes rápidos, exploração, validação de ideias | Simples e imediato | Sem rastreabilidade; você cola a cada pedido |
| Spec Kit | Projeto que vai evoluir | Contrato vira artefato versionado; fases seguintes reutilizam | Burocrático                    |

**Em ambos os casos**, o seu modelo mental é o mesmo: descrição em cima,
JSON indentado embaixo. A parte técnica (`stdin`, flags, `-D` na saída)
fica a cargo do procedimento empacotado no JAR -
`llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md` e as regras nas categorias
`llm-maven-flags-inference/04-classificacao-e-identidade-do-contrato/`, `llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/`, `llm-maven-flags-inference/08-decisao-e-materializacao-do-contrato/` e `llm-maven-flags-inference/10-relato-do-contrato/`.



















<a id="llm-maven-flags-inference" name="llm-maven-flags-inference"></a>
## 6) Pasta  de Prompts de Inferência: llm-maven-flags-inference 🧠 <a href="#indice">↑ topo</a>

> Pasta de Prompts de Inferência.

> Zoom da **Cadeia de prompts** do [Mapa das Linhas do Tempo](#mapa-das-linhas-do-tempo).

* **O que é:** a pasta é o **alvo do prompt do agente**.
* **Pelo que responde:** ela responde pelo **pré-processamento** e pelo **procedimento de execução e verificação** que o agente faz depois da linha de comando.
* **A sequência didática:**
  1. O operador escreve o prompt na Spec.
  2. O prompt aponta para o archetype e para esta pasta dentro do JAR.
  3. O agente lê a entrada e o índice.
  4. O agente aplica as regras e materializa o contrato.
  5. O resultado é a linha `mvn archetype:generate`.
* **Fronteira:** o **pré-processamento** termina nessa linha. A geração Maven **começa depois** dela - e a mesma pasta governa o que vem depois: executar, validar o `package`, conferir o contrato copiado, compilar e reportar (`11/01`, `11/02` e `11/03`).

<a id="llm-maven-flags-inference-01-entrada-e-mapa-do-procedimento" name="llm-maven-flags-inference-01-entrada-e-mapa-do-procedimento"></a>
### 01-entrada-e-mapa-do-procedimento <a href="#indice">↑ topo</a>

É a porta de entrada: valida a estrutura do spec (Gates A–D) e fixa o inventário e a ordem global de leitura no mapa.

<a id="llm-maven-flags-inference-02-resolucao-das-entradas-do-spec" name="llm-maven-flags-inference-02-resolucao-das-entradas-do-spec"></a>
### 02-resolucao-das-entradas-do-spec <a href="#indice">↑ topo</a>

Resolve as entradas declaradas no spec: use-case, contrato JSON de entrada, destino, application name, pacote base e opções de flags.

<a id="llm-maven-flags-inference-03-preparacao-do-agente" name="llm-maven-flags-inference-03-preparacao-do-agente"></a>
### 03-preparacao-do-agente <a href="#indice">↑ topo</a>

Define o papel e as restrições do agente e prepara a leitura do JAR: localiza o archetype, verifica a integridade e carrega o catálogo de flags.

<a id="llm-maven-flags-inference-04-classificacao-e-identidade-do-contrato" name="llm-maven-flags-inference-04-classificacao-e-identidade-do-contrato"></a>
### 04-classificacao-e-identidade-do-contrato <a href="#indice">↑ topo</a>

Classifica as chaves do contrato e resolve o nome e o pacote da entidade.

<a id="llm-maven-flags-inference-05-gerenciamento-de-modulos" name="llm-maven-flags-inference-05-gerenciamento-de-modulos"></a>
### 05-gerenciamento-de-modulos <a href="#indice">↑ topo</a>

Resolve a modulação e os módulos: tipo de módulo, `domain-root`, `domain-child`/destino do domínio e sandbox.

<a id="llm-maven-flags-inference-06-coordenadas-e-destino-da-geracao" name="llm-maven-flags-inference-06-coordenadas-e-destino-da-geracao"></a>
### 06-coordenadas-e-destino-da-geracao <a href="#indice">↑ topo</a>

Emite as coordenadas nativas do pacote base e do application name e o destino da geração (`outputDirectory`).

<a id="llm-maven-flags-inference-07-atributos-e-tipos-do-contrato" name="llm-maven-flags-inference-07-atributos-e-tipos-do-contrato"></a>
### 07-atributos-e-tipos-do-contrato <a href="#indice">↑ topo</a>

Deriva os atributos e o sistema de tipos do contrato: extração, normalização, tipos, enums, imports, objetos aninhados e serialização em flags.

<a id="llm-maven-flags-inference-08-decisao-e-materializacao-do-contrato" name="llm-maven-flags-inference-08-decisao-e-materializacao-do-contrato"></a>
### 08-decisao-e-materializacao-do-contrato <a href="#indice">↑ topo</a>

Seleciona o valor final das flags pela precedência, valida contra o catálogo, materializa o contrato e emite seu caminho.

<a id="llm-maven-flags-inference-09-montagem-do-comando-maven" name="llm-maven-flags-inference-09-montagem-do-comando-maven"></a>
### 09-montagem-do-comando-maven <a href="#indice">↑ topo</a>

Monta o template da linha de comando Maven e verifica o checklist antes da execução.

<a id="llm-maven-flags-inference-10-relato-do-contrato" name="llm-maven-flags-inference-10-relato-do-contrato"></a>
### 10-relato-do-contrato <a href="#indice">↑ topo</a>

Relata a proveniência dos valores selecionados e as fontes descartadas.

<a id="llm-maven-flags-inference-11-execucao-e-relatorio-final" name="llm-maven-flags-inference-11-execucao-e-relatorio-final"></a>
### 11-execucao-e-relatorio-final <a href="#indice">↑ topo</a>

Executa a geração, verifica o módulo gerado, trata falhas, classifica os entregáveis e emite o relatório final.

<a id="llm-maven-flags-inference-12-templates-de-contrato" name="llm-maven-flags-inference-12-templates-de-contrato"></a>
### 12-templates-de-contrato <a href="#indice">↑ topo</a>

Traz o schema e os cinco exemplos de contrato em JSON; o conteúdo é intacto e não são prompts.

<a id="llm-maven-flags-inference-13-referencias-normativas-do-procedimento" name="llm-maven-flags-inference-13-referencias-normativas-do-procedimento"></a>
### 13-referencias-normativas-do-procedimento <a href="#indice">↑ topo</a>

Reúne as cinco referências normativas compartilhadas: A1 (vocabulário das paradas), A2 (catálogo das 19 paradas), A3 (arquivos exigidos de integridade), A4 (políticas, proibições, determinismo e segurança) e A5 (grafo de dependências das flags).
<a id="inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli" name="inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli"></a>
## Inferência de Contrato e Use-Case: do 'Prompt no Agente' ao 'Maven Archetype Generate' 🧠 <a href="#indice">↑ topo</a>

> Zoom da **Inferência** do [Mapa das Linhas do Tempo](#mapa-das-linhas-do-tempo).

* **A pergunta:** 
  * o operador entrega um **use case** (texto) + um **contrato JSON**; 
    * o `mvn archetype:generate` resolve **29 flags `-D`** a partir do catálogo.
      * Quem faz a ponte?
* **A resposta:** 
  * o **agente**, seguindo os elementos (prompts + JSONs) empacotados dentro do JAR na pasta `llm-maven-flags-inference/`. 
  * Ele não chuta: 
    * classifica cada chave do contrato, 
    * aplica as regras de formação e 
    * valida tudo contra o catálogo antes de emitir a linha de comando.

<a id="inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-o-que-entra-na-spec-ou-prompt" name="inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-o-que-entra-na-spec-ou-prompt"></a>
### 1) O que entra na Spec ou Prompt <a href="#indice">↑ topo</a>

| Entrada | Exemplo |
|---|---|
| **PROCEDIMENTO** (preâmbulo, não é entrada) | `0. PROCEDIMENTO` — ponteiro para o `01/01` dentro do JAR |
| **Tipo de módulo** | `RAIZ` ou `SECUNDARIO` |
| **Application Name** | `petshop-feliz` — identidade estável; vira `artifactId` |
| **Package base** | `br.com.petshopfeliz` — opcional; prefixo; o archetype concatena `entity_package_name` |
| **Use case** | *"Cadastro de veterinários de um pet shop. API REST na porta 8080."* |
| **Contrato JSON** | objeto JSON completo — corpo abaixo |
| **Opções do archetype** | item 7 do spec: `[X]` marca o desvio do default; vazio aplica o catálogo |
| **PASTA DE DESTINO** | `C:\Temp\eda-sandbox` — caminho absoluto, fora da árvore do archetype |

> Não são entradas da SPEC: `groupId` (= package base), `artifactId` (= application name), `version` do
> módulo. Flags que o corpo do spec não determina entram pelo item 7; as demais o procedimento resolve.

**Exemplo de Contrato JSON:**

```json
{
  "entityName": "Veterinario",
  "attributes": {
    "nome": "Maria",
    "ativo": true,
    "nascimento": "1990-05-14"
  },
  "api_port": 8080
}
```

> A **PASTA DE DESTINO** pertence ao spec, nunca ao contrato.
> Ela viaja na propriedade nativa `outputDirectory` do goal de geração — que **não** é uma flag do catálogo.
> O agente nunca a presume: sem a marcação, ele pergunta.
> Essa regra normativa vive em `llm-maven-flags-inference/`, dentro do JAR; o README apenas a referencia.

<a id="inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-onde-cada-informacao-vai-parar" name="inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-onde-cada-informacao-vai-parar"></a>
### 2) Onde cada informação vai parar <a href="#indice">↑ topo</a>

O agente lê o contrato e separa as chaves em **três destinos** (exemplo com 3 flags do `mvn archetype:generate`):

| Chave do contrato | Destino | Por quê |
|---|---|---|
| `api_port` | **flag literal** (`CONTRACT`) | a chave existe no catálogo → vira `-D` direto |
| `entityName` | **flag derivada** (`CONTRACT_DERIVED`) | meta-chave → nomeia a entidade |
| `nome`, `ativo`, `nascimento` | **atributos da entidade** | não existem no catálogo → viram campos Java |

<a id="inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-o-exemplo-ponta-a-ponta" name="inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-o-exemplo-ponta-a-ponta"></a>
### 3) O exemplo, ponta a ponta <a href="#indice">↑ topo</a>

```text
SPEC: APPLICATION NAME + PACKAGE BASE + USE CASE + CONTRATO
        │
        ├─ APPLICATION NAME = "petshop-feliz" ────▶ -DartifactId=petshop-feliz
        │                                          └─▶ spring.application.name=petshop-feliz
        │
        ├─ PACKAGE BASE = "br.com.petshopfeliz" ──▶ -DgroupId=br.com.petshopfeliz
        │                                          └─▶ -Dpackage=br.com.petshopfeliz
        │
        ├─ entityName = "Veterinario" ────────────▶ -Dentity_name=Veterinario
        │                                          └─▶ -Dentity_package_name=veterinario  (derivado: minúsculas)
        │
        ├─ api_port = 8080 ──────────────────────▶ -Dapi_port=8080                       (CONTRACT: literal)
        │
        ├─ attributes
        │   ├─ nome         = "Ana"             (string)  ─┐
        │   ├─ crm          = "CRMV-12345"      (string)  ─┤
        │   ├─ especialidade = "Dermatologia"   (string)  ─┼─▶ -Dcustom_entity_attributes_list=
        │   ├─ email        = "ana@example.com" (string)  ─┤        String:nome,String:crm,String:especialidade,
        │   └─ ativo        =  true             (boolean) ─┘        String:email,Boolean:ativo
        │                                                           (tipo estimado pelo VALOR, na ordem do contrato)
        │
        ├─ há atributos? ────────────────────────▶ -Denable_custom_entity_attributes=true   (forçado)
        │
        └─ contrato materializado em disco ──────▶ -Dentity_contract_file_path=…/<sha256>.json
```

> O `id` do contrato é uma exceção: ele **não** entra em `custom_entity_attributes_list`.
> O archetype gera sempre o campo técnico `<entidade>Id` (`Long`) e o template descarta
> qualquer atributo chamado `id` — o `id` do contrato corresponde a esse campo técnico
> (`04/03` §1.3).

<a id="inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-as-tres-regras-que-mais-surpreendem" name="inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-as-tres-regras-que-mais-surpreendem"></a>
### 4) As três regras que mais surpreendem <a href="#indice">↑ topo</a>

| Regra | Efeito |
|---|---|
| **O tipo vem do valor** | ·`true`→`Boolean`<br>· inteiro que cabe em `int`→`Integer`<br>·inteiro maior→`Long`<br>·decimal→`Double`<br>·string→`String`<br>·`null`→`String`<br>·objeto→POJO em `<package>.<entity_package_name>.nested`<br>·array→`String` (mas array não vazio de strings **MAIÚSCULAS**→enum, ver `07/01` §4) |
| **Valor explícito vence** | ·um `type` declarado no contrato tem precedência **se** for `java.lang` ou um **tipo do projeto** (ex:`br.com.clinica.convenio.Convenio`)<br>·tipos de fora desse conjunto (ex:`java.time.Instant`, `java.util.List`, `List<String>`) são **rejeitados com aviso** e o tipo volta a ser estimado pelo valor |
| **Flag derivada em cascata** | ·`entity_package_name` vem de `entity_name`<br>·`enable_custom_entity_attributes` é forçado a `true` quando há atributos<br>·`entity_contract_file_path` só é emitido depois de gravar o contrato |

**Precedência** (quem vence quando duas fontes discordam):

```text
CONTRACT  >  CONTRACT_DERIVED  >  semântica da entidade  >  INFERENCE (use case)  >  DEFAULT (catálogo)
```

* Um valor **literal** no contrato nunca é sobrescrito.
* Um valor **inferido do use case** só entra quando o contrato silencia — e só para as flags da allowlist de inferência (`entity_name` e `moduleType`).
* O **default** é o último recurso — e nunca é vazio.

**O que é cada fase** (tabela de apoio):

| Nível | O que é numa frase | Exemplo canônico | Reporta como (07/07) |
|---|---|---|---|
| ① CONTRACT | Valor escrito **literalmente** no JSON pelo operador | `"entityName": "Cliente"` | `CONTRACT` |
| ② CONTRACT_DERIVED | Valor **calculado do contrato** por regra mecânica | `entity_package_name` ← `entity_name` em minúsculas | `CONTRACT_DERIVED` |
| ③ Semântica da entidade | O que o **próprio contrato revela** ser a entidade: nome, pacote, atributos — e o **tipo vem do valor** (`true`→`Boolean`, decimal→`Double`, objeto→POJO em `.nested`, array→`String`) | `"ativo": true` → campo `Boolean ativo` | aparece como `CONTRACT` ou `CONTRACT_DERIVED` — é um **degrau de decisão**, não uma tag do relatório |
| ④ INFERENCE (use case) | Proposta lida do **texto narrativo** — só para flags elegíveis: `entity_name` e `moduleType` estão na allowlist | contrato silencia + use-case menciona "clientes" → `Cliente` | `INFERENCE` (fora da allowlist vai para "descartadas") |
| ⑤ DEFAULT (catálogo) | Valor de fábrica da flag no catálogo | `api_port=8080`, `java_version=21`, `entity_name=MyEntity` | `DEFAULT` |

> **O `id` é campo técnico, não atributo.** O archetype gera sempre o campo `<entidade>Id` (`Long`); o template descarta qualquer atributo chamado `id` ou `<entidade>Id`. O `id` do contrato corresponde a esse campo técnico — ele **não** entra em `custom_entity_attributes_list` nem é listado como atributo derivado (`04/03` §1.3; a mesma regra está na descrição de `custom_entity_attributes_list` no catálogo).

<a id="inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-o-portao-final-e-o-resultado" name="inferencia-de-contrato-e-use-case-do-prompt-ao-maven-cli-o-portao-final-e-o-resultado"></a>
### 5) A Validação final 🚪 <a href="#indice">↑ topo</a>

*   **Regra Geral:**
    * Antes de montar a linha, **cada valor** passa pela `validationRegex` localizada em sua flag 
     (`requiredProperties`). 
    * É importante notar que **todo este fluxo ocorre dentro da LLM**: 
      * o agente não apenas propõe, 
      * mas **constrói e executa** a linha de comando, 
        * apontando para as coordenadas do archetype que deve estar **previamente instalado no repositório local (~/.m2)**.

*   **Validação Estrita:**
    *   valor válido → mantém valor e fonte;
    *   valor inválido → cai no `defaultValue` **com aviso barulhento** (nunca em silêncio).
        *   **Objetivo:** 
          * Garantir que o operador esteja ciente de que 
          * o valor inferido ou fornecido foi rejeitado
          * por não cumprir o contrato técnico da flag
          * forçando o uso do padrão seguro.
        *   *ex.:* derivar `api_port=abc` → a regex `^([1-9][0-9]{3,4})$` rejeita → o valor final vira `8080`.
        * exemplo de codigo `validationRegex'`:
```xml
<requiredProperty key="enable_s3_storage">
    <defaultValue>false</defaultValue>
    <validationRegex>^(true|false)$</validationRegex>   <<< Exemplo
</requiredProperty>
```

*   **Execução pelo Agente:**
    *   O agente materializa o contrato em disco, gera o hash SHA-256 e monta o comando `mvn archetype:generate`.
    *   A execução consome o artefato localmente (`com.eda-archetype:eda-archetype`), garantindo que o comportamento seja o do JAR empacotado e não de arquivos soltos na árvore de desenvolvimento.
    *   O agente valida a árvore gerada e verifica a integridade (compilação via `mvn clean compile`) sem intervenção manual no código.

Uma linha única, sem prompt interativo.
```bash
mvn org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate --batch-mode \
  -DarchetypeGroupId=com.eda-archetype -DarchetypeArtifactId=eda-archetype -DarchetypeVersion=0.0.1-SNAPSHOT \
  -DgroupId=br.com.petshopfeliz -DartifactId=petshop-feliz -Dversion=1.0.0-SNAPSHOT -Dpackage=br.com.petshopfeliz \
  -Dentity_name=Veterinario -Dentity_package_name=veterinario \
  -Denable_custom_entity_attributes=true \
  "-Dcustom_entity_attributes_list=String:nome,String:crm,String:especialidade,String:email,Boolean:ativo" \
  -Dapi_port=8080 -Djava_version=21 \
  "-DoutputDirectory=C:/Temp/eda-sandbox"
```

> ⚠️ **Três notas de ambiente** (revalidadas em 2026-11-23, Maven 3.9.16 + Windows):
> 1. O goal `generate` do `maven-archetype-plugin` **3.4.1** (versão fixa na linha de comando e no `pluginManagement` deste `pom.xml`) declara `executePhase` (`generate-sources`) e `requiresProject=false`: rodar de uma pasta sem `pom.xml` funciona — o Maven usa o "Maven Stub Project (No POM)" (`standalone-pom`). O destino continua vindo de `-DoutputDirectory`.
> 2. No **PowerShell**, coloque **cada `-D` entre aspas**. Sem isso, a vírgula de `custom_entity_attributes_list` é tratada como separador de array e o valor chega truncado (`com.eda-archetype` vira `com`, por exemplo).
> 3. O `-DoutputDirectory` é emitido com **barras normais** (`C:/Temp/eda-sandbox`), mesmo no Windows: é a forma que a regra normativa exige (`06/03` §1).

> O `-DoutputDirectory` mantém o projeto gerado **fora** da árvore do archetype — sem arquivos `untracked` no Git e sem o IDE indexar dois `pom.xml` aninhados. A propriedade é **nativa do plugin de geração de archetype** (não é uma flag do catálogo) e o valor vem da marcação **PASTA DE DESTINO** do spec. O exemplo acima é ilustração; a regra normativa está em `llm-maven-flags-inference/`.

> **Onde está o detalhe de cada coluna?** Em [`src/main/resources/llm-maven-flags-inference/04-classificacao-e-identidade-do-contrato/`](src/main/resources/llm-maven-flags-inference/04-classificacao-e-identidade-do-contrato/) (classificação, nome e pacote da entidade), [`src/main/resources/llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/`](src/main/resources/llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/) (atributos, tipos, enums, imports, aninhados e serialização em flags), [`src/main/resources/llm-maven-flags-inference/08-decisao-e-materializacao-do-contrato/`](src/main/resources/llm-maven-flags-inference/08-decisao-e-materializacao-do-contrato/) (precedência, validação, materialização e caminho) e [`src/main/resources/llm-maven-flags-inference/10-relato-do-contrato/`](src/main/resources/llm-maven-flags-inference/10-relato-do-contrato/) (proveniência e fontes descartadas). O ponto de entrada é `llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md`.


<a id="montagem-dos-arquivos-de-archetype" name="montagem-dos-arquivos-de-archetype"></a>
## Montagem do Artefato (Build) 🏗️ <a href="#indice">↑ topo</a>

> Isto é sobre o build do artefato; não é a geração do módulo.

<a id="montagem-dos-arquivos-de-archetype-archetype-metadata-xml" name="montagem-dos-arquivos-de-archetype-archetype-metadata-xml"></a>
### 1) Archetype-Metadata.xml 🏗️ <a href="#indice">↑ topo</a>

* **OBJETIVO**
  * Manter 1 arquivo final [ARCHETYPE-METADATA.XML](src/main/resources/META-INF/maven/archetype-metadata.xml) consumido pelo (`maven-archetype-plugin`),
    mas organizado no source em modulos menores (**29 arquivos de propriedades + 13 de filesets**).

* **MECANISMO**
  * O XML "core" declara DOCTYPE com (`ENTITY property-<NN>-<flag> SYSTEM ".../property-<NN>-<flag>.xml"`) para cada snippet de propriedade
    e (`ENTITY fileset-<NN>-<flag> SYSTEM ".../fileset-<NN>-<flag>.xml"`) para cada snippet de fileset.
  * O total e **42 entidades** (29 + 13).
  * O corpo referencia as entities como (`&property-<NN>-<flag>;`) (em (`requiredProperties`)) e (`&fileset-<NN>-<flag>;`) (em (`fileSets`)).
  * Resultado: o arquivo-fonte continua sendo um unico XML valido, legivel, com (`&`) no lugar dos blocos.

* **ARTEFATOS A1–A4:**

| # | Artefato | Local | Papel |
|---|----------|-------|-------|
| A1 | Catálogo de flags - `archetype_metadata_required_properties` | `src/main/resources/META-INF/maven/archetype_metadata_required_properties/` | 29 flags: `key`, `defaultValue`, `validationRegex`; descrição e `DEPENDS_ON` em comentário XML |
| A2 | Filesets — `archetype_metadata_filesets` | `src/main/resources/META-INF/maven/archetype_metadata_filesets/` | 13 arquivos, um `<fileSet>` cada; mapeia `archetype-resources/` → árvore do projeto gerado |
| A3 | Core do metadata (Catalogo Montado) | `src/main/resources/META-INF/maven/archetype-metadata.xml` | DOCTYPE com 42 entities (29 `property-<NN>-<flag>` + 13 `fileset-<NN>-<flag>`) |
| A4 | XSLT identidade | `src/main/resources/META-INF/maven/archetype-metadata-identity.xsl` | resolve as entities `SYSTEM` e materializa os blocos inline |

* **PLUGIN** — [`xml-maven-plugin`](https://www.mojohaus.org/xml-maven-plugin/) 1.2.1
  * Fase: (`generate-resources`) (antes do (`maven-archetype-plugin`) ler o metadata).
  * Goal: (`transform`) — aplica XSLT em um input e grava o resultado no outputDir.
  * Input : (`src/main/resources/META-INF/maven/archetype-metadata.xml`)
  * Output: (`${project.build.outputDirectory}/META-INF/maven/archetype-metadata.xml`)
    (ou seja, (`target/classes/META-INF/maven/...`), dentro do JAR do arquetipo).
  * O (`<resources>`) do pom **exclui** o (`archetype-metadata.xml`) da copia convencional,
    garantindo que so a versao transformada va para o classpath.

* **ARCHETYPE-METADATA-IDENTITY.XSL**
  * XSLT 1.0, template identidade: (`<xsl:template match="@*|node()"><xsl:copy><xsl:apply-templates.../></xsl:copy></xsl:template>`).
  * Copia verbatim, forca reescrita do XML — efeito colateral desejado: o parser XSLT resolve as (`SYSTEM`) entities DOCTYPE
    e o output sai com os blocos inline (sem DOCTYPE/entities no XML final).

* **LAYOUT FISICO**
  * [`archetype_metadata_required_properties/`](src/main/resources/META-INF/maven/archetype_metadata_required_properties)
    => **29** (`property-<NN>-<flag>.xml`) (**1 por flag**, numerados `02` a `37`, com lacunas).
  * [`archetype_metadata_filesets/`](src/main/resources/META-INF/maven/archetype_metadata_filesets)
    => **13** (`fileset-<NN>-<flag>[-parte].xml`) (**1 `<fileSet>` por arquivo**, numerados `01` a `13`).
  * [`archetype-metadata-identity.xsl`](src/main/resources/META-INF/maven/archetype-metadata-identity.xsl) => folha de estilo XSLT.
  * [`archetype-metadata.xml`](src/main/resources/META-INF/maven/archetype-metadata.xml) => core (DOCTYPE com 42 entidades + (`&property-<NN>-<flag>;`)/(`&fileset-<NN>-<flag>;`)).

* **FLUXO BUILD**
  * source (`archetype-metadata.xml`) (com (`&entity;`))
    * => (`xml-maven-plugin:transform`) aplica (`archetype-metadata-identity.xsl`)
    * => (`target/classes/META-INF/maven/archetype-metadata.xml`) (XML completo, sem DOCTYPE)
    * => empacotado no JAR do arquetipo
    * => lido pelo (`maven-archetype-plugin`) 3.4.1 em (`mvn archetype:generate`).

<a id="montagem-dos-arquivos-de-archetype-archetype-post-generate-groovy" name="montagem-dos-arquivos-de-archetype-archetype-post-generate-groovy"></a>
### 2) Archetype-Post-Generate.groovy 🧬 <a href="#indice">↑ topo</a>

* **OBJETIVO**
  * Manter 1 arquivo final gerado em (`target/classes/META-INF/archetype-post-generate.groovy`) e consumido pelo (`maven-archetype-plugin`)
    durante o pos-processamento do projeto gerado,
    mas organizado no source em modulos menores (19 arquivos de (`body/`) + 22 de (`variables/`) + 8 de (`generators/`) + 23 de (`snippets/`)).

* **MECANISMO**
  * O arquivo final **nao existe como fonte unica** — ele e remontado a cada build a partir de 4 diretorios.
  * A [`List<String> SECTIONS`](src/main/groovy/ArchetypePostGenerateComposer.groovy) no topo do compositor e a **fonte unica da verdade da ordem**.
  * Resultado: o source continua sendo uma colecao de 72 arquivos `.groovy` granulares, e o arquivo final e remontado sob demanda.
  * Visibilidade: (`target/`) esta no (`.gitignore`) e o IDE normalmente o exclui — o arquivo **nao aparece** na arvore do projeto. Use `mvn clean process-resources` e abra (`target/classes/META-INF/archetype-post-generate.groovy`), ou `Ctrl+Shift+N` no IntelliJ.

* **ARTEFATOS A5–A6:**

| # | Artefato | Local | Papel |
|---|----------|-------|-------|
| A5 | Pós-processador - `body/` + `variables/` + `generators/` + `snippets/` | `src/main/resources/META-INF/archetype_post_generate_{body,variables,generators,snippets}/` | 72 fragmentos Groovy (19 `body/` + 22 `variables/` + 8 `generators/` + 23 `snippets/`) |
| A6 | pós-processador montado | `src/main/groovy/ArchetypePostGenerateComposer.groovy` | remonta A5 em 1 arquivo: ordem canônica + consolidação de imports |

* **PLUGIN** — [`groovy-maven-plugin`](https://groovy.github.io/gmaven/) 2.1.1
  * Fase: (`process-resources`) (imediatamente apos (`xml-maven-plugin:transform`) montar o metadata em (`generate-resources`), e antes do (`package`) e do (`integration-test`)).
  * Goal: (`execute`) — invoca o script Groovy declarado em (`<source>`).
  * Input : [`src/main/groovy/ArchetypePostGenerateComposer.groovy`](src/main/groovy/ArchetypePostGenerateComposer.groovy) (o compositor).
  * Output: (`${project.build.outputDirectory}/META-INF/archetype-post-generate.groovy`)
    (ou seja, (`target/classes/META-INF/...`), dentro do JAR do arquetipo).
  * O (`archetype-post-generate.groovy`) **nao existe** em (`src/main/resources/META-INF/`). O (`BuildArtifactsTest`) 1.4 falha se alguem recriar o monolito; assim o unico arquivo no classpath e o remontado.

* **COMPOSITOR** — [`ArchetypePostGenerateComposer.groovy`](src/main/groovy/ArchetypePostGenerateComposer.groovy)
  * Le os 19 arquivos de (`body/`) na ordem canonica da (`List<String> SECTIONS`); le os diretorios (`variables/`), (`generators/`) e (`snippets/`) em ordem do `NN` via (`listFiles().sort { it.name }`).
  * Aplica **consolidacao de imports** em 3 passos:
    1. Para cada arquivo concatenado, remove (`^import …`) e (`^//[[:space:]]*import`).
    2. Prepende o conteudo de (`archetype_post_generate_body/body-01-imports.groovy`) no topo, aplicando (`replaceAll('/', '')`) em cada linha.
    3. Concatena tudo e grava em (`target/classes/META-INF/archetype-post-generate.groovy`).
  * Sanity check: falha com (`IllegalStateException`) listando o arquivo faltando se qualquer arquivo obrigatorio de (`body/`) estiver ausente, ou se (`variables/`)/(`generators/`)/(`snippets/`) estiverem vazios.

* **LAYOUT FISICO**
  * [`archetype_post_generate_body/`](src/main/resources/META-INF/archetype_post_generate_body)
    => 12 arquivos canonicos (1 imports, 1 header, 1 logging, 1 global-vars, 3 path-vars, 1 binding-artifact-registry, 1 footer, 3 helpers).
  * [`archetype_post_generate_variables/`](src/main/resources/META-INF/archetype_post_generate_variables)
    => 19 (`variables-NN-*.groovy`) (1 por categoria de flag).
  * [`archetype_post_generate_generators/`](src/main/resources/META-INF/archetype_post_generate_generators)
    => 4 (`generator-NN-*.groovy`) (geram fontes Java: enums, tipos aninhados e contrato).
  * [`archetype_post_generate_snippets/`](src/main/resources/META-INF/archetype_post_generate_snippets)
    => 17 (`snippet-NN-*.groovy`) (1 por comportamento condicional).
  * [`ArchetypePostGenerateComposer.groovy`](src/main/groovy/ArchetypePostGenerateComposer.groovy) => o compositor Groovy de build-time.

* **FLUXO BUILD**
  * source 4 diretorios (`body/`)+(`variables/`)+(`generators/`)+(`snippets/`) + (`body-01-imports.groovy`)
    * => (`ArchetypePostGenerateComposer.groovy`) le na ordem da (`List<String> SECTIONS`), consolida imports
    * => (`target/classes/META-INF/archetype-post-generate.groovy`) (Groovy completo, sem duplicacao de imports)
    * => empacotado no JAR do arquetipo
    * => executado pelo (`maven-archetype-plugin`) 3.4.1 em (`mvn archetype:generate`), durante o pos-processamento do projeto gerado.

* **⚠️ ADVERTENCIAS** (particularidades deste mecanismo)
  * **1. Plugin estagnado**: o (`groovy-maven-plugin:2.1.1`) nao recebe release desde **2019-08-04** — risco latente se o (`groovy-bom`) do archetype-plugin migrar para Groovy 5/6.
  * **2. Override de Groovy 4.0.28 via (`<dependencies>`) nao pega**: o gmaven roda em classloader proprio com Groovy 2.4.9 default. O composer funciona com 2.4.9.

* **Regras estruturais:**
  * **Fonte da verdade = fragmentos** (A1, A2, A5); `target/classes/` é gerado a cada build.
  * **Procedimento empacotado:** `llm-maven-flags-inference/` (54 arquivos - 48 Markdown e 6 JSON - em 13 categorias) vive no JAR; o agente lê dali.
  * **Catálogo lido do JAR:** `archetype-metadata.xml` + `archetype_metadata_required_properties/*.xml`; flag nova = 1 property + 1..N filesets + DOCTYPE; `defaultValue` nunca vazio; `validationRegex` na command line.

<a id="montagem-dos-arquivos-de-archetype-auditoria-de-selos-e-etapas" name="montagem-dos-arquivos-de-archetype-auditoria-de-selos-e-etapas"></a>
### 3) Auditoria de selos e etapas 🔍 <a href="#indice">↑ topo</a>

* **SCRIPT DE BUILD** — [`ArchetypePromptAuditStamper.groovy`](src/main/groovy/ArchetypePromptAuditStamper.groovy)
  * Executado pelo `groovy-maven-plugin` na fase `process-resources`.
  * Copia os 54 arquivos de `llm-maven-flags-inference/` para `target/classes/llm-maven-flags-inference/`:
    * os 48 arquivos Markdown recebem na última linha o selo `<!-- EDA-PROMPT-SEAL: <8 hex> -->`;
    * os 6 arquivos JSON são copiados byte a byte, sem linha de selo.
  * Os arquivos-fonte de `llm-maven-flags-inference/` não são alterados.
  * Gera o manifesto em `target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv`, fora de `llm-maven-flags-inference/`, com 54 entradas `order`, `path`, `seal`, `policy` (`sempre`, `condicional` ou `sob-demanda`) e `condition`.
* **INSTRUÇÃO DO SWITCH** — [`audit-instruction.md`](src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md)
  * É injetada somente na cópia empacotada do prompt de entrada `01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md`, antes da linha de selo.
  * O switch `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia` tem padrão desligado; desligado, o fluxo atual não muda.
  * Valores que ligam: `true`, `on` ou `sim`.
  * Trecho-modelo do prompt inicial (fornecido pelo operador; o prompt inicial é externo ao repositório):
```text
relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: false
```
  * Com o switch ligado, o agente exibe `SELO <seal>` em cada prompt lido, grava o registro do último ciclo em `~/.eda-archetype/prompt-audit/last-run.txt` (arquivo único, sobrescrito no início de cada ciclo, sem histórico), liga `-Dshow_archetype_post_generate_log=true` no comando Maven, executa o verificador e mostra a tabela única.
  * Com o switch ligado, o registro guarda o comando Maven completo e o código de saída; a tabela exibida mascara os valores das flags (`-Dnome=***`).
  * O fluxo funciona em OpenCode, Spec Kit ou outro harness usando apenas instrução e script, sem depender de log de ferramenta do harness.
  * Limite da prova: prova que cada prompt foi aberto até o fim e percorrido; não prova que o modelo de linguagem pensou em cada regra.
* **VERIFICADOR** — [`PromptAuditVerifier.java`](src/main/resources/META-INF/archetype_prompt_audit/PromptAuditVerifier.java)
  * Arquivo Java único executado em modo source-file, sem biblioteca externa:
```text
java PromptAuditVerifier.java --manifest <manifesto> --record <registro>
```
  * Compara o registro com o manifesto, classifica os 54 itens (`lido`, `nao_aplicavel`, `faltando`, `fora_de_ordem`, `invalido`), imprime a tabela única e sai com código `0` para `bate`, `1` para `nao_bate` e `2` para uso ou manifesto inválido.
  * Quando falta selo obrigatório, imprime `DECISAO_NECESSARIA: falta selo obrigatorio <path-ou-order>`; o agente mostra a falha e pergunta ao usuário se ele quer parar ou continuar, registrando a decisão em `decision|choice=<parar|continuar>|missing=...`.
<a id="instalacao" name="instalacao"></a>
## Instalação do Archetype no M2 📦 <a href="#indice">↑ topo</a>

> Isto é sobre o artefato instalado no M2; não é o módulo gerado.

<a id="instalacao-pre-requisitos" name="instalacao-pre-requisitos"></a>
### Pré-requisitos <a href="#indice">↑ topo</a>

* **Java 17+** e **Maven 3.9.x** (build/teste validado com Maven 3.9.16 + Java 17.0.2).
  * O default do catálogo é `java_version=21`: um projeto gerado **sem** `-Djava_version` exige Java 21 para compilar.
  * As fixtures de integração usam `java_version=17`.
  * A `constitution.md` e o `specs/001` declaram Java 17; o README não deve tratar 21 como pré-requisito único.
* Conferir a instalação: `mvn -version`.
* Maven 'nao se atualiza' → instalar a versao mais recente:
  * Encontrar a versao mais recente em [Apache Maven](https://maven.apache.org/install.html)
  * Baixar o 'bin.zip', descompactar e atualizar o `PATH` (no Windows).

---

<a id="instalacao-instalar-e-publicar-este-archetype" name="instalacao-instalar-e-publicar-este-archetype"></a>
### Instalar e publicar este archetype <a href="#indice">↑ topo</a>

**a) Instale no repositório local do Maven:**

```bash
mvn clean install
```

* A fase `install` executa, em ordem: as **suítes unitárias** do pós-processador (fase `test`),
  as **fixtures** de integração (fase `integration-test`) e a publicação no repositório local.
  * ⚠️ A fase `integration-test` é **anterior** a `install` → `mvn clean install integration-test`
    roda a suíte de integração **duas vezes**. Use `mvn clean install`.
* Opções:
  * `-Darchetype.test.skip=true` → instala **sem** rodar as fixtures;
  * não há filtro por nome no plugin 3.4.1: `-Darchetype.test.projects` **não existe**.
    Para rodar uma fixture isolada, aponte `-Darchetype.test.projectsDirectory` para um diretório
    que contenha apenas ela (ex.: uma cópia em `target/it-single/`).
* O registro no catálogo local é feito pelo `maven-archetype-plugin:3.4.1:update-local-catalog`,
  disparado na fase `install`.

**b) Resultado da instalação 🎨**

![img.png](assets/archetype-log.png)
**Legenda:**

* **Vermelho:** o nome do archetype criado
* **Verde:** catálogo que registra a instalação
* **Amarelo:** Destino das instalações
* **Azul:** Projeto instalado
* **Cinza:** Plugin de instalação

**c) Localização dos elementos 'Locais' do Maven:**

* Repositorio Local: `%USERPROFILE%\.m2\repository\`
  * Ex.: `C:\Users\<seu-usuario>\.m2\repository\`
* Archetype instalado: `%USERPROFILE%\.m2\repository\com\eda-archetype\eda-archetype\0.0.1-SNAPSHOT\`
* Catalogo de 'Archetypes Locais': `%USERPROFILE%\.m2\repository\archetype-catalog.xml`

**d) Visualizando/Checando a Instalação**
  ![img_1.png](assets/archetype-log_1.png)

**e) Exemplo ilustrativo de seleção no catálogo local**
  ![img_2.png](assets/archetype-log_2.png)
  - A imagem é ilustrativa; o entry deste projeto é `com.eda-archetype:eda-archetype`.
















<a id="acrescentando-novas-flags" name="acrescentando-novas-flags"></a>
## Acrescentando Novas Flags ao Catálogo ➕️ <a href="#indice">↑ topo</a>

> Zoom do eixo **Extensão** do [Mapa das Linhas do Tempo](#mapa-das-linhas-do-tempo).

<a id="acrescentando-novas-flags-areas-alteradas-pela-adicao" name="acrescentando-novas-flags-areas-alteradas-pela-adicao"></a>
### 1) Areas alteradas pela adição: <a href="#indice">↑ topo</a>

   + **Processador:** [_"ARCHETYPE-METADATA"_.XML](src/main/resources/META-INF/maven/archetype-metadata.xml)
     - Local: _"maven"_
       - Root Path: [src/main/resources/META-INF/maven](src/main/resources/META-INF/maven)

  + **Processador Test:** [_"ARCHETYPE-PROPERTIES"_.PROPERTIES](src/test/resources/projects/basic/archetype.properties)
    - Local: _"basic"_
      - Root Path: [src/test/resources/projects/basic](src/test/resources/projects/basic)

  + **Pos-Processador:** [_"ARCHETYPE-POS-GENERATE"_.GROOVY (GERADO)](target/classes/META-INF/archetype-post-generate.groovy)
    - Local: _"META-INF"_
        - Root Path: [src/main/resources/META-INF](src/main/resources/META-INF)

  * **NOTA:**
    * Declare a flag no catálogo canônico
      ([`property-<NN>-<flag>.xml`](src/main/resources/META-INF/maven/archetype_metadata_required_properties/))
      e deixe o procedimento do agente montar a linha de comando a partir de uma
      descrição textual + um contrato JSON.
    * O catálogo é lido **em runtime**:
      + **zero** lista de flags hardcoded.
      + Uma flag nova é reconhecida **sem nenhuma alteração no procedimento**.
    * Veja o passo 1 abaixo, o passo 3 (registro da `ENTITY`) e a seção
      **"Procedimento para Especificação"**.

<a id="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo" name="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo"></a>
### 2) EXEMPLO PRATICO (na mao) - Flag c/ MANIPULACAO de Pasta e Arquivo: <a href="#indice">↑ topo</a>

  * **Cenario:**
    * Flag: `enable_s3_storage`
    * Ela traz **2 arquivos** e **1 pasta**:
      + `src/main/resources/config/s3-storage.properties` (arquivo)
      + `src/main/java/.../config/StorageProperties.java` (arquivo)
      + pasta `src/main/resources/s3/` com `s3-bucket.properties` (pasta)

  * **Total de arquivos tocados:** 9 CRIADOS + 3 EDITADOS (em 2 arquivos existentes)

---

<a id="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-1-criar-a-pasta-e-os-arquivos-dentro-do-archetype-resources" name="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-1-criar-a-pasta-e-os-arquivos-dentro-do-archetype-resources"></a>
#### PASSO 1 - Criar a pasta e os arquivos dentro do ARCHETYPE-RESOURCES: <a href="#indice">↑ topo</a>

  * Primeiro se cria a **pasta** e os **arquivos** que a flag traz.
```bash
src/main/resources/archetype-resources/
├── src/main/resources/               <- JA EXISTE
│   ├── config/                       <- CRIAR
│   │   └── s3-storage.properties     <- CRIAR
│   └── s3/                           <- CRIAR
│       └── s3-bucket.properties      <- CRIAR
├── src/main/java/                    <- JA EXISTE
│   └── config/
│       └── StorageProperties.java    <- CRIAR
```

  * Conteudo de `src/main/resources/config/s3-storage.properties`:
```properties
storage.type=${enable_s3_storage}
storage.bucket=app-uploads
storage.endpoint=http://localhost:9000
```
    - OBS: o `${enable_s3_storage}` aqui **NAO** faz nada.
    - O Velocity so substitui o que esta entre `#if(...)`.

  * Conteudo de `src/main/java/config/StorageProperties.java`:
```java
package ${package}.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "storage")
public class StorageProperties {
    private String type;
    private String bucket;
    private String endpoint;
    // getters e setters
}
```
    - OBS: aqui o `${package}` **FUNCIONA**, porque o arquivo passa pelo Velocity.

  * Conteudo de `src/main/resources/s3/s3-bucket.properties`:
```properties
storage.bucket=app-uploads
storage.endpoint=http://localhost:9000
```

---

<a id="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-2-criar-a-property-property-38-enable-s3-storage-xml" name="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-2-criar-a-property-property-38-enable-s3-storage-xml"></a>
#### PASSO 2 - Criar a property 'PROPERTY-38-ENABLE_S3_STORAGE.XML': <a href="#indice">↑ topo</a>

  * Local: [_archetype_metadata_required_properties_](src/main/resources/META-INF/maven/archetype_metadata_required_properties/)
  * Nome do arquivo: `property-38-enable_s3_storage.xml`
  * Convencao: `property-<NN>-<flag>.xml`, com **um arquivo por flag**.
    * `NN` = proximo numero livre na ordem canonica. O catalogo atual tem **29 arquivos** (`02` a `37`), entao esta flag seria a **`38`**.
  * Conteudo completo (FORMATO OBRIGATORIO):
```xml
<?xml version="1.0" encoding="UTF-8"?>
<!-- PROPERTY-38-ENABLE_S3_STORAGE.XML ___________________________ -->
<!-- FLAG: enable_s3_storage -->
<!--   DESCRIPTION : Habilita o armazenamento de arquivos em S3 -->
<!--                  (MinIO local em desenvolvimento). -->
<!--   PROMPT      : Enable 'S3 Storage' -->
<!--   TYPE        : boolean -->
<!--   DEFAULT     : false -->
<!--   DOMAIN      : true | false -->
<!--   VALIDATION  : ^(true|false)$ -->
<requiredProperty key="enable_s3_storage">
    <defaultValue>false</defaultValue>
    <validationRegex>^(true|false)$</validationRegex>
</requiredProperty>
```
    - **REGRA CRITICA:** o `<defaultValue>` **NUNCA** pode ser vazio.
    - Indentacao: **4 ESPACOS** (nao 8).

---

<a id="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-3-registrar-a-entity-da-nova-property-no-archetype-metadata-xml" name="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-3-registrar-a-entity-da-nova-property-no-archetype-metadata-xml"></a>
#### PASSO 3 - Registrar a ENTITY da nova property no 'ARCHETYPE-METADATA.XML': <a href="#indice">↑ topo</a>

  * Local: [archetype-metadata.xml](src/main/resources/META-INF/maven/archetype-metadata.xml)
  * Sao **DUAS** edicoes neste arquivo:

  * Edicao A - Dentro do `<!DOCTYPE>` (ordem numerica, `02` -> `38` - o `01` e lacuna):
```xml
    <!ENTITY property-36-enable_folder_src_test_java SYSTEM "archetype_metadata_required_properties/property-36-enable_folder_src_test_java.xml">
    <!ENTITY property-38-enable_s3_storage SYSTEM "archetype_metadata_required_properties/property-38-enable_s3_storage.xml">
```

  * Edicao B - Dentro do `<requiredProperties>` (mesma ordem numerica):
```xml
        &property-36-enable_folder_src_test_java;
        &property-38-enable_s3_storage;
```
    - **ATENCAO:** se este passo for esquecido, o arquivo criado no Passo 2 **nunca sera lido**.

---

<a id="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-4-criar-os-fileset-xml-um-arquivo-por-fileset" name="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-4-criar-os-fileset-xml-um-arquivo-por-fileset"></a>
#### PASSO 4 - Criar os 'FILESET-*.XML' (um arquivo por `<fileSet>`): <a href="#indice">↑ topo</a>

  * Local: [_archetype_metadata_filesets_](src/main/resources/META-INF/maven/archetype_metadata_filesets)
  * Convencao: `fileset-<NN>-<flag>[-parte].xml`.
    * `NN` = posicao na ordem canonica dos `<fileSet>` (hoje `01` a `13`); o proximo numero livre seria **`14`**.
      - O `NN` e a **ordem** do `<fileSet>` no bloco `<fileSets>` — e o que torna a ordem visivel no nome do arquivo.
      - Escala **propria** dos filesets: nao reaproveita o `NN` das properties (8 filesets `base-*` nao tem flag, e uma flag pode ter varios filesets).
    * **Um arquivo = um `<fileSet>`**.
    * Quando a mesma flag precisa de varios `<fileSet>`, use um sufixo descritivo
      (`-config`, `-s3`, `-src-main-java-config`, ...).
  * Como a flag traz **2 arquivos e 1 pasta**, crie **3 arquivos**:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!-- FILESET-14-ENABLE_S3_STORAGE-CONFIG.XML ___________________ -->
<!-- S3 / MINIO SUPPORT - CONFIG -->
<fileSet filtered="true" encoding="UTF-8">
    <directory>src/main/resources/config</directory>
    <includes>
        <include>s3-storage.properties</include>
    </includes>
</fileSet>
```

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!-- FILESET-15-ENABLE_S3_STORAGE-SRC-MAIN-JAVA-CONFIG.XML _____ -->
<!-- S3 / MINIO SUPPORT - JAVA CONFIG -->
<fileSet filtered="true" encoding="UTF-8">
    <directory>src/main/java/config</directory>
    <includes>
        <include>StorageProperties.java</include>
    </includes>
</fileSet>
```

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!-- FILESET-16-ENABLE_S3_STORAGE-S3.XML ______________________ -->
<!-- S3 / MINIO SUPPORT - S3 -->
<fileSet filtered="true" encoding="UTF-8">
    <directory>src/main/resources/s3</directory>
    <includes>
        <include>**/*.properties</include>
    </includes>
</fileSet>
```
    - **REGRA:** nunca agrupe varios `<fileSet>` no mesmo arquivo.
    - A associacao com a flag fica no nome do arquivo, nao no agrupamento.

---

<a id="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-5-registrar-os-filesets-no-archetype-metadata-xml" name="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-5-registrar-os-filesets-no-archetype-metadata-xml"></a>
#### PASSO 5 - Registrar os filesets no 'ARCHETYPE-METADATA.XML': <a href="#indice">↑ topo</a>

  * No mesmo arquivo do Passo 3, faca **tres** edicoes no `<fileSets>`
    (uma referencia para cada arquivo criado no Passo 4):
```xml
        &fileset-14-enable_s3_storage-config;
        &fileset-15-enable_s3_storage-src-main-java-config;
        &fileset-16-enable_s3_storage-s3;
```
    - A ordem das referencias deve ser a mesma das entidades no `<!DOCTYPE>`.
    - A ordem e a **ordem numerica** (`14`, `15`, `16`) — o `NN` do nome do arquivo e a posicao no bloco.

---

<a id="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-6-criar-o-variables-nn-s3-storage-groovy" name="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-6-criar-o-variables-nn-s3-storage-groovy"></a>
#### PASSO 6 - Criar o 'VARIABLES-NN-S3-STORAGE.GROOVY': <a href="#indice">↑ topo</a>

  * Local: [_archetype_post_generate_variables_](src/main/resources/META-INF/archetype_post_generate_variables)
  * Nome do arquivo: `variables-NN-s3-storage.groovy` (`NN` = proximo numero livre)
    * Os `variables/` usam hoje `04`–`36` **com lacunas**: livres = `01`, `02`, `03`, `11`, `12`, `15`, `16`, `21`, `24`–`32`, `35`.
  * Objetivo: "ler" a flag e storing em uma variavel Groovy:
```groovy
// -----------------------------------------------------------------------------// VARIABLES-NN-S3-STORAGE.GROOVY -----------------------------------------------
def keep_s3_storage = "${properties?.enable_s3_storage}"
```
    - **CONVENCAO:** o nome da variavel costuma ser `keep_` + nome da flag.
    - O marcador `// VARIABLES-NN-S3-STORAGE.GROOVY` deve ser **exatamente o nome do arquivo em MAIUSCULAS** (o compositor valida no build).

---

<a id="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-7-criar-o-snippet-nn-s3-storage-groovy-a-manobra-real" name="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-7-criar-o-snippet-nn-s3-storage-groovy-a-manobra-real"></a>
#### PASSO 7 - Criar o 'SNIPPET-NN-S3-STORAGE.GROOVY' (a manobra real): <a href="#indice">↑ topo</a>

  * Local: [_archetype_post_generate_snippets_](src/main/resources/META-INF/archetype_post_generate_snippets)
  * Nome do arquivo: `snippet-NN-s3-storage.groovy` (`NN` = proximo numero livre)
  * Aqui esta a **logica condicional** (manipulacao de pasta/arquivo):

  * **CASO 1 - Apagar ARQUIVO:**
```groovy
// -----------------------------------------------------------------------------






// SNIPPET-NN-S3-STORAGE.GROOVY -------------------------------------------------
if (keep_s3_storage == 'false') {

    Path s3PropertiesPath =
            Paths.get(request.outputDirectory,
                    request.artifactId,
                    'src', 'main', 'resources', 'config', 's3-storage.properties')

    log_text += "\nFILE-S3-STORAGE.PROPERTIES:\n $s3PropertiesPath\n"
    deleteFile(s3PropertiesPath.toFile())
}
```

  * **CASO 2 - Apagar PASTA INTEIRA:**
```groovy
// -----------------------------------------------------------------------------






// SNIPPET-NN-S3-STORAGE.GROOVY -------------------------------------------------
if (keep_s3_storage == 'false') {

    Path s3Folder =
            Paths.get(request.outputDirectory,
                    request.artifactId,
                    'src', 'main', 'resources', 's3')

    log_text += "\nFOLDER_S3:\n $s3Folder\n"
    deleteFolder(s3Folder.toFile())
}
```
    - **REGRA IMPORTANTE:** `import` **nao** e declarado no snippet. O compositor remove `import`/`//import` de todos os fragmentos e usa o preludio `archetype_post_generate_body/body-01-imports.groovy`, onde `Path`, `Paths` e `Files` ja estao ativos.
    - Se precisar de um import novo, adicione em `body-01-imports.groovy` como `//import ...` (o compositor remove as barras).

---

<a id="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-8-adicionar-na-fixture-de-teste" name="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-8-adicionar-na-fixture-de-teste"></a>
#### PASSO 8 - Adicionar na 'FIXTURE' de teste: <a href="#indice">↑ topo</a>

  * Local: [archetype.properties](src/test/resources/projects/basic/archetype.properties)
  * Adicionar:
```properties
enable_s3_storage=false
```
    - O nome tem que ser **IDENTICO** ao `<key>` do Passo 2.

---

<a id="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-9-recriar-o-archetype-e-testar" name="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-passo-9-recriar-o-archetype-e-testar"></a>
#### PASSO 9 - Recriar o ARCHETYPE e TESTAR: <a href="#indice">↑ topo</a>

  * O arquivo `archetype-post-generate.groovy` e **GERADO**, nao editado.
  * O arquivo final fica em `target/classes/META-INF/` (fora do git e normalmente fora da arvore do IDE); `mvn clean` apaga e o proximo build recria.
  * O build monta ele a partir das pastas:
```bash
archetype_post_generate_body/          (12 arquivos, ordem fixa)
archetype_post_generate_variables/     (19 arquivos, ordem do NN)
archetype_post_generate_generators/    (4 arquivos, ordem do NN)
archetype_post_generate_snippets/      (17 arquivos, ordem do NN)
```
    - `variables-NN-s3-storage.groovy` entra na ordem do NN.
    - `snippet-NN-s3-storage.groovy` idem.

  * Rodar o build:
```bash
mvn clean install
```

  * Testar a geracao (flag LIGADA):
```bash
mvn archetype:generate \
  -DarchetypeGroupId=com.eda-archetype \
  -DarchetypeArtifactId=eda-archetype \
  -DarchetypeVersion=0.0.1-SNAPSHOT \
  -Denable_s3_storage=true
```
    - Se aparecer a pasta `src/main/resources/s3/` e o `StorageProperties.java` -> FUNCIONOU.

  * Testar a geracao (flag DESLIGADA):
```bash
mvn archetype:generate \
  -DarchetypeGroupId=com.eda-archetype \
  -DarchetypeArtifactId=eda-archetype \
  -DarchetypeVersion=0.0.1-SNAPSHOT \
  -Denable_s3_storage=false
```
    - Os arquivos devem SUMIR do projeto gerado.

---

<a id="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-resumo-9-arquivos-criados-3-editados-em-2-arquivos-existentes" name="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-resumo-9-arquivos-criados-3-editados-em-2-arquivos-existentes"></a>
#### RESUMO - 9 arquivos CRIADOS + 3 EDITADOS (em 2 arquivos existentes): <a href="#indice">↑ topo</a>

| #  | Arquivo | Acao |
|----|---------|------|
| 01 | `archetype-resources/src/main/resources/config/s3-storage.properties` | CRIAR |
| 02 | `archetype-resources/src/main/java/config/StorageProperties.java` | CRIAR |
| 03 | `archetype-resources/src/main/resources/s3/s3-bucket.properties` | CRIAR |
| 04 | `archetype_metadata_required_properties/property-38-enable_s3_storage.xml` | CRIAR |
| 05 | `archetype-metadata.xml` | **EDITAR** (2 pontos: DOCTYPE + requiredProperties) |
| 06 | `archetype_metadata_filesets/fileset-14-enable_s3_storage-config.xml` | CRIAR |
| 07 | `archetype_metadata_filesets/fileset-15-enable_s3_storage-src-main-java-config.xml` | CRIAR |
| 08 | `archetype_metadata_filesets/fileset-16-enable_s3_storage-s3.xml` | CRIAR |
| 09 | `archetype-metadata.xml` | **EDITAR** (1 ponto: fileSets, com 3 referencias) |
| 10 | `archetype_post_generate_variables/variables-NN-s3-storage.groovy` | CRIAR |
| 11 | `archetype_post_generate_snippets/snippet-NN-s3-storage.groovy` | CRIAR |
| 12 | `projects/basic/archetype.properties` | **EDITAR** |

---

<a id="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-o-que-nao-foi-feito-e-nao-precisa-ser" name="acrescentando-novas-flags-exemplo-pratico-na-mao-flag-c-manipulacao-de-pasta-e-arquivo-o-que-nao-foi-feito-e-nao-precisa-ser"></a>
#### O QUE NAO FOI FEITO (e nao precisa ser): <a href="#indice">↑ topo</a>

  * Nenhuma lista de flags adicionada em lugar nenhum
  * Nenhuma edicao no `ArchetypePostGenerateComposer.groovy` (ele le as pastas automaticamente)

  * **O procedimento nao precisa saber que `enable_s3_storage` existe.**
  * Ele le o catalogo em runtime.
  * O catalogo acabou de crescer -> a flag ja existe para o agente.

---

<a id="acrescentando-novas-flags-padronizacao" name="acrescentando-novas-flags-padronizacao"></a>
### 3) Padronização: <a href="#indice">↑ topo</a>

  * **FORMATO OBRIGATORIO** _(o mesmo dos 29 arquivos existentes)_:
```xml
<?xml version="1.0" encoding="UTF-8"?>
<!-- PROPERTY-36-ENABLE_FOLDER_SRC_TEST_JAVA.XML _______________ -->
<!-- FLAG: enable_folder_src_test_java -->
<!--   DESCRIPTION : Habilita a geracao da pasta src/test/java (esqueleto de testes). -->
<!--   PROMPT      : Enable 'Folder src/test/java' -->
<!--   TYPE        : boolean -->
<!--   DEFAULT     : false -->
<!--   DOMAIN      : true | false -->
<!--   DEPENDS_ON  : nao aplicavel -->
<!--   VALIDATION  : ^(true|false)$ -->
<requiredProperty key="enable_folder_src_test_java">
    <defaultValue>false</defaultValue>
    <validationRegex>^(true|false)$</validationRegex>
</requiredProperty>
```
    - **NOMENCLATURA:** `property-<NN>-<flag>.xml` — **um arquivo por flag**.
      + `NN` = posicao na ordem canonica (`02` a `37`, com lacunas; o catalogo tem 29 arquivos).
      + O trecho `<flag>` deve ser **identico** ao `<requiredProperty key="...">`.
    - **REGRA CRITICA**: o `<defaultValue>` **NUNCA** pode ser vazio.
    - **REGRA DE INDENTACAO**: **4 ESPACOS** _(nao 8)_. Veja os 29 arquivos
      existentes em [_archetype_metadata_required_properties_](src/main/resources/META-INF/maven/archetype_metadata_required_properties/)
      como referencia canonica.

  3. Use a _'REQUIRED-PROPERTY'_, c/ o **_VELOCITY_**, no _**'CODIGO'**_ SE _necessario_
  * **Local:** [_src/main/resources/archetype-resources_](src/main/resources/archetype-resources)

  4. Criar o **_'FILE-SET'_** _**(em caso de"MANIPULACAO DE PASTAS OU ARQUIVOS")**_:
  * Criar um 'arquivo.XML'
    * **Local:** [_src/main/resources/META-INF/maven/archetype_metadata_filesets_](src/main/resources/META-INF/maven/archetype_metadata_filesets)

  * Em sua nomenclatura, esse 'arquivo.XML' tera **_'obrigatoriamente'_**:
    * **'fileset-'** como prefixo
    * apos o prefixo, o **'NN'** (2 digitos) — a posicao na ordem canonica dos `<fileSet>`
    * apos o `NN`, o nome exato da _'SWITCH -D'_ criada
    * um sufixo descritivo quando a flag tiver **mais de um** `<fileSet>`
    * Exemplos:
      * fileset-11-enable_folder_src_test_java-src-test-java.xml
      * fileset-08-base-src-main-resources-application.xml
      * 
      * fileset-12-enable_folder_src_test_java-src-test-resources.xml

  * **FORMATO DO ARQUIVO** _(o mesmo dos 13 arquivos de filesets existentes)_:
    * **linha 1**: `<?xml version="1.0" encoding="UTF-8"?>`
    * **linha 2**: o comentario de identificacao — `<!-- FILESET-<NN>-<FLAG>.XML ______ -->`
      (1 espaco apos `<!--` e 1 antes do run de `_`, como nas properties)
    * **linha 3+**: o `<fileSet>` (4 ESPACOS de indentacao nos filhos)
    * **um unico** `<fileSet>` por arquivo

  * **REGRA DE DISTRIBUICAO**: **um arquivo = um `<fileSet>`**
    * Nunca agrupe varios `<fileSet>` no mesmo arquivo.
    * Se a flag precisar de varios `<fileSet>`, crie um arquivo para cada um,
      diferenciando pelo sufixo (ex.: `-src-test-resources`, `-src-test-java`).

  * **REGRA DE INDENTACAO**: **4 ESPACOS** para os filhos do `<fileSet>`; `<fileSet>` na coluna 1
    * Veja os 13 arquivos existentes em [_archetype_metadata_filesets_](src/main/resources/META-INF/maven/archetype_metadata_filesets)
    * como referencia canonica.

  * EXEMPLO 01 - **_'fileSet' de "PASTA"_** criado no arquivo 'fileset-11-enable_folder_src_test_java-src-test-java.xml':
```xml
<?xml version="1.0" encoding="UTF-8"?>
<!-- FILESET-11-ENABLE_FOLDER_SRC_TEST_JAVA-SRC_TEST_JAVA.XML -->
<!-- SRC\TEST\JAVA -->
<fileSet filtered="true" encoding="UTF-8">
    <directory>src/test/java</directory>
    <includes>
        <include>**/*.java</include>
    </includes>
</fileSet>
```

* EXEMPLO 02 - **_'fileSet' de "ARQUIVOS"_** criado no arquivo 'fileset-08-base-src-main-resources-application.xml':
```xml
<?xml version="1.0" encoding="UTF-8"?>
<!-- FILESET-08-BASE-SRC-MAIN-RESOURCES-APPLICATION.XML _____________ -->
<!-- SRC\MAIN\RESOURCES FILES -->
<fileSet filtered="true" encoding="UTF-8">
    <directory>src/main/resources</directory>
    <includes>
        <include>application.yml</include>
        <include>application.properties</include>
        <include>banner.txt</include>
    </includes>
</fileSet>
```

* EXEMPLO 03 - **_'fileSet' de "ARQUIVOS/PROPERTIES"_** criado no arquivo 'fileset-13-enable_folder_src_test_java-src-test-resources-properties.xml':
```xml
<?xml version="1.0" encoding="UTF-8"?>
<!-- FILESET-13-ENABLE_FOLDER_SRC_TEST_JAVA-SRC_TEST_RESOURCES_PROPERTIES.XML  -->
<!-- SRC\TEST\RESOURCES\PROPERTIES -->
<fileSet filtered="true" encoding="UTF-8">
    <directory>src/test/resources/properties</directory>
    <includes>
        <include>**/*.yml</include>
        <include>**/*.properties</include>
    </includes>
</fileSet>
```
  * Quando a flag tem varios `<fileSet>`:
    * Um arquivo `fileset-<NN>-<flag>-<parte>.xml` para cada `<fileSet>`.
    * O sufixo `<parte>` identifica a pasta/arquivo coberto.

  5. **Se** o 'novo Criterio' _realizar **"MANIPULACAO DE PASTAS OU ARQUIVOS"**_:
  * Insira a 'pasta/arquivo' a ser manipulado, dentro do 'ARCHETYPE', EM:
    * **Local:** [_src\ "MAIN" \resources\ "ARCHETYPE-RESOURCES"_](src/main/resources/archetype-resources)

  6. Crie uma **pos generate _'VARIAVEL 'GROOVY' P/ MANIPULACAO'_** do 'arquivo/pasta' (se necessario)
  * Criar um 'arquivo.GROOVY'
    * **Local:** [_src/main/resources/META-INF/archetype_post_generate_variables_](src/main/resources/META-INF/archetype_post_generate_variables)

  * Em sua nomenclatura, esse 'arquivo.GROOVY' tera **_'obrigatoriamente'_**:
    * **'variables-NN-'**(PLURAL) como prefixo (`NN` = proximo numero livre)
    * apos o prefixo, um texto semelhante ao _'SWITCH -D'_ criado
    * Exemplo:
      * variables-36-enable_folder_src_test_java.groovy

  * _Dentro deste 'arquivo.GROOVY'_, a 'property' tera **nome semelhante** ao da _'SWITCH -D'_

  * EXEMPLO:

```groovy
// -----------------------------------------------------------------------------// VARIABLES-36-ENABLE_FOLDER_SRC_TEST_JAVA.GROOVY -----------------------------------------------
def enable_folder_src_test_java = "${properties?.enable_folder_src_test_java}"
```
  * **CONVENCAO** _(nao obrigatoria)_: o nome da variavel costuma ser
    `keep_` + nome da flag, em `snake_case`.
    + `enable_folder_src_test_java` -> `enable_folder_src_test_java`
    + `enable_git_support` -> `keep_git_support`

  7. Crie uma **pos generate _'SNIPPET 'GROOVY' P/ MANIPULACAO'_** do 'arquivo/pasta' (se necessario)
  * Criar um 'arquivo.GROOVY'
    * **Local:** [_src/main/resources/META-INF/archetype_post_generate_snippets_](src/main/resources/META-INF/archetype_post_generate_snippets)

  * Em sua nomenclatura, esse 'arquivo.GROOVY' tera **_'obrigatoriamente'_**:
    * **'snippet-NN-'** como prefixo (`NN` = proximo numero livre)
    * apos o prefixo, um texto semelhante ao _'SWITCH -D'_ criado
    * Exemplo:
      * snippet-19-enable_folder_src_test_java.groovy

  * _Os imports_ não são declarados no fragmento: o compositor remove `import`/`//import` de todos os fragmentos e usa o prelúdio `archetype_post_generate_body/body-01-imports.groovy`. Se precisar de um import novo, adicione-o lá como `//import ...`.
  * Se o fragmento **GERA fontes Java**, use `generator-NN-<flag>.groovy` em `archetype_post_generate_generators/` (mesmas regras de marcador e `NN`).

  * EXEMPLO de remocao de **_"FOLDER"_**:
```groovy

// -----------------------------------------------------------------------------






// SNIPPET-19-ENABLE_FOLDER_SRC_TEST_JAVA.GROOVY -------------------------------
if (enable_folder_src_test_java == 'false') {

    log_text += "\nFOLDER_SRC_TEST_JAVA:\n $srcTestJava\n"
    deleteFolder(srcTestJava.toFile())


    log_text += "\nFOLDER_SRC_TEST_RESOURCES:\n $srcTestResources\n"
    deleteFolder(srcTestResources.toFile())
}
```

  * EXEMPLO de remocao de **_"FOLDER"_**:
```groovy

// -----------------------------------------------------------------------------






// SNIPPET-NN-BINDING-PROPERTIES.GROOVY --------------------------------------------
if (keep_binding_properties == 'false') {

    Path bindingPropertiesPath =
            Paths.get(request.outputDirectory,
                    request.artifactId,
                    'src', 'main', 'java', entity_name, 'config', 'properties')

    log_text += "\nFOLDER_BINDING_PROPERTIES:\n $bindingPropertiesPath\n"

    deleteFolder(bindingPropertiesPath.toFile())
}
```













<a id="testabilidade" name="testabilidade"></a>
## Testabilidade: Artefato × Módulo Gerado 🧪 <a href="#indice">↑ topo</a>

> Duas testabilidades distintas: artefato (build/M2) e módulo gerado.

| Testabilidade | O que cobre | Onde olhar |
|---|---|---|
| Do artefato | suítes, fixtures, `verify.groovy` | seções 1–5 |
| Do módulo gerado | JUnit 5, schema test, cenários | 2.1, 6, 7 |

<a id="testabilidade-onde-os-testes-vivem" name="testabilidade-onde-os-testes-vivem"></a>
### 1) ONDE OS TESTES VIVEM <a href="#indice">↑ topo</a>

  | Pasta | O que é | Executado por | Testa | Fase | Como rodar |
  |---|---|---|---|---|---|
  | `src/test/archetype-post-generate/` | suítes unitárias — scripts Groovy, um por assunto | **Groovy** | o pós-processador **e** o catálogo/templates do Maven | `test` | `mvn test` |
  | `src/test/groovy/` | o runner que executa as suítes | **Groovy** | — | `test` | `mvn test` (o `groovy-maven-plugin` dispara o runner) |
  | `src/test/resources/projects/` | fixtures de integração — **1 subpasta = 1 combinação de flags** | **Maven** | o plugin do Maven **e** o pós-processador (roda dentro do `generate`) | `integration-test` | `mvn clean integration-test` |
  | `archetype-resources/src/test/java/` | classes JUnit que **viajam no projeto gerado** | **Maven** (surefire) | o projeto gerado | `integration-test` (aninhado) | `mvn clean integration-test` (rodam dentro do `verify` de cada fixture) |

  > `mvn clean integration-test` já executa **as quatro linhas**: a fase `test` vem antes de `integration-test`, e o `verify` de cada fixture roda as classes JUnit do projeto gerado.
  > `mvn clean install` faz o mesmo e ainda instala o artefato em `~/.m2`.

<a id="testabilidade-o-que-cada-pasta-cobre" name="testabilidade-o-que-cada-pasta-cobre"></a>
### 2) O QUE CADA PASTA COBRE <a href="#indice">↑ topo</a>

  * **`src/test/archetype-post-generate/`** — é plana, sem subpastas; agrupada por assunto:
    * **Pós-processador** - helpers de arquivo/pasta, variáveis, geradores (enums, POJOs aninhados) e todos os snippets (binding, git, contrato, filetype).
    * **Lado Maven** — fragmentos do catálogo, catálogo montado, filesets × templates, wiring do build (3 slots, `llm-maven-flags-inference/` no JAR).
    * **Templates Velocity** — flags declaradas, guards `#if` vivos, `<include>`/imports resolvidos, paridade `.properties` × `.yml`.
    * **Procedimento e cobertura** — o `llm-maven-flags-inference/` empacotado e o gate que amarra suítes ↔ arquivos ↔ runner.
  * **`src/test/groovy/`** — **não cobre nada por si só.** 
    * Contém **apenas** o runner (`run-archetype-post-generate-tests.groovy`): é o *harness* que avalia cada suíte da 
     pasta acima no mesmo `GroovyShell` e converte um check falho em falha de build. 
    * Não tem asserção própria — a cobertura é a das suítes que ele executa. 
    * Sem ele, `mvn test` roda **zero** testes: as suítes são scripts Groovy, não `*Test.java`, então o `surefire` não as enxerga.
  * **`src/test/resources/projects/`** — uma subpasta por fixture; agrupadas por tema:
    * **Binding externalizado** — default / list / map / mutability / validation.
    * **Binding com testes no projeto gerado**.
    * **Base e defaults** — mínimo, básico, só defaults.
    * **Contrato e tipos do projeto** — imports FQN, enums, persistência do contrato.
    * **Tipos aninhados** — objetos aninhados e casos-limite.
    * **Outros** — formato de config (yml), Java 21, tudo ligado, normalização do `id`.
  * **`archetype-resources/src/test/java/`** — **não cobre o archetype**: 
    * são as **14 classes JUnit fixas que viajam para dentro do projeto gerado**: 10 de binding (`ApplicationProperties*Test`, `ListProperties*Test`, `MapProperties*Test`) e 4 transversais de contrato (`ContractKeyDiscardTest`, `ContractKeyNormalizationTest`, `MalformedContractTest`, `TechnicalIdMappingTest`), além de 6 classes de apoio do contrato.
    * o `generator-04-contract_schema_tests` emite, em runtime, um teste por sujeito do contrato (campos simples, tipos aninhados e enums) quando o `contract.json` foi persistido.
    * Elas só sobrevivem lá quando `enable_folder_src_test_java=true` **e** `enable_binding_external_properties_tests=true` com pelo menos um sub-módulo (`default`/`list`/`map`) ligado; `mutability` e `validation` podam as variantes que não combinam. 
    * Como rodam dentro do `mvn verify` de cada fixture, uma falha nelas aparece como falha da fixture correspondente.

  > **Uma subpasta = um cenário = um vetor de flags.** A *assinatura* de cada fixture (as flags cujo valor **difere do default do catálogo**) fica declarada no cabeçalho `# FIXTURE SIGNATURE` do `archetype.properties` e é verificada por `FixturesMatrixTest.groovy`.
  > Matriz completa (cluster × flags sob teste × o que assere) → [src/test/resources/projects/README.md](src/test/resources/projects/README.md).

<a id="21-schema-test-entidade-contrato-gerado-na-aplicacao" name="21-schema-test-entidade-contrato-gerado-na-aplicacao"></a>
### 2.1) SCHEMA TEST ENTIDADE-CONTRATO (gerado na aplicacao) <a href="#indice">↑ topo</a>

  * **Premissa**: o schema test e um artefato DA APLICACAO GERADA. O archetype apenas o materializa/remove e verifica a entrega.
  * **Ativacao derivada** (sem flag nova): o pacote `src/test/java/<entity_package>/contract/` so existe quando `enable_folder_src_test_java=true` **e** `src/test/resources/contracts/contract.json` foi persistido. Caso contrario, `snippet-20-contract_schema_test.groovy` remove o pacote.
  * **Conteudo**: um arquivo de teste por sujeito - campos simples, cada tipo aninhado e cada enum - mais os arquivos das regras transversais (id tecnico, campos excedentes, round-trip, contrato salvo, contrato malformado, normalizacao de chaves, mapeamento de tipos e reconciliacao de aninhados/enums). Apoio: classes pequenas de leitura de campos, do contrato, de normalizacao de chaves e de navegacao.
  * **Execucao**: pelo ciclo de testes da propria aplicacao (`mvnw test`), para sempre. Cada divergencia produz uma falha propria, agrupada no arquivo de regra, em ordem deterministica, com atributo, tipo esperado/encontrado, direcao (contrato->entidade ou entidade->contrato) e caminho hierarquico.
  * **Regras espelhadas**: `llm-maven-flags-inference/07-atributos-e-tipos-do-contrato/01-extrair-atributos.md` (atributos, precedência `attributes` > `fields` > topo), `04-resolver-tipos.md` e `05-resolver-enums.md` (sistema de tipos e enums) e `07-derivar-pojos-de-objetos-aninhados.md` (modelo aninhado até 25 níveis) — e a regra do `id` em `07-atributos-e-tipos-do-contrato/01-extrair-atributos.md` §1.3, que espelha a descrição de `custom_entity_attributes_list` no catálogo (`id` → `<entidade>Id`, campo técnico, fora de `custom_entity_attributes_list`).
  * **JSON**: Spring Boot 4 usa Jackson 3 (`tools.jackson.databind`), disponivel via `spring-boot-starter-web`; nenhuma dependencia nova entra no `pom.xml` gerado.
  * **Prova no archetype (Frente 02)**: as fixtures `entity-contract`, `custom-nested-objects` e `custom-enums-from-payload` verificam a presenca do pacote, o relatorio surefire verde da aplicacao e a matriz de sabotagem da Frente 02.
  * **Sabotagem coberta**: contrato (chave removida, folha mais profunda renomeada, JSON corrompido), entidade (campo renomeado, campos clandestinos, tipo alterado), enums de topo e aninhado, e multiplas divergencias reportadas uma por falha, em ordem deterministica - mais a paridade Lombok on/off com o mesmo veredito. O contrato da fixture cobre 6 POJOs aninhados em cadeia (7 niveis), enums de topo/aninhado, tipo de projeto sobre array e dois campos do mesmo enum.

<a id="testabilidade-como-rodar-maven" name="testabilidade-como-rodar-maven"></a>
### 3) COMO RODAR (Maven) <a href="#indice">↑ topo</a>

  * **Todos os cenarios** (na raiz do projeto; **nao instala** o artefato em `~/.m2`):
    ```bash
    mvn clean integration-test
    ```
  * **Modo offline** (apos primeira execucao online):
    ```bash
    mvn -o integration-test
    ```
  * NAO use `mvn archetype:integration-test` — esse goal falha com *"Unable to get the archetypes' artifact which should have just been built: you probably launched 'mvn archetype:integration-test' instead of 'mvn integration-test'"*: fora do lifecycle nao existe `package`, logo `project.getArtifact().getFile()` e nulo e o plugin tenta resolver o archetype do repositorio (`~/.m2`).
  * O mesmo comando roda, **antes** das fixtures, as **suites unitarias** do pos-processador (a fase `test` vem antes de `integration-test` no lifecycle).
  * **CI (GitHub Actions) — `.github/workflows/ci.yml`:**
    * Roda em **dois comandos**, na ordem obrigatoria:
      ```bash
      mvn -B clean install "-Darchetype.test.skip=true"   # suites unitarias + instala o artefato
      mvn -B clean integration-test                       # fixtures contra o artefato instalado
      ```
    * A ordem importa: o `archetype:integration-test` resolve o archetype **do repositorio local** (`~/.m2`). Se o `install` rodar depois, as fixtures validam um artefato ausente ou obsoleto.
    * O `install` sozinho roda as suites unitarias; o `-Darchetype.test.skip=true` pula as fixtures para nao duplicar o trabalho.
  * **Knobs do `maven-archetype-plugin:3.4.1`** (user properties):

    | Property | Default efetivo | Para que serve |
    |---|---|---|
    | `archetype.test.skip` | `false` | pula as fixtures |
    | `archetype.test.projectsDirectory` | `target/test-classes/projects` | diretorio das fixtures; aponte para um diretorio contendo **uma so** para isolar |
    | `archetype.test.verifyScript` | `verify` | nome do hook pos-build (busca `.bsh` e `.groovy`) |
    | `archetype.test.localRepositoryPath` | `~/.m2/repository` | repositorio local usado nas invocacoes do projeto gerado |
    | `archetype.test.streamLogs` | `true` | espelha o log do build do projeto gerado no console |

    * **COMO RODAR (OpenCode)**
      * **Todos os cenarios:**
        ```text
           "Rode `mvn clean integration-test` e me diga quais fixtures passaram. Se alguma falhar, me mostre o trecho relevante do log."
        ```
      * **Em modo offline:**
        ```text
           "Rode `mvn -o integration-test` e me confirme que as fixtures passam sem rede."
        ```
      * **Sanity Check Completo:**
        O prompt canonico (passo a passo, formato das tabelas e criterios de falha) esta no fim desta secao.

<a id="testabilidade-verify-groovy-o-hook-pos-build" name="testabilidade-verify-groovy-o-hook-pos-build"></a>
### 4) verify.groovy — o hook pós-build 🔬 <a href="#indice">↑ topo</a>

> Este hook pertence à verificação do artefato; não é a verificação pós-comando do módulo gerado.

  * Script Groovy executado **depois** do `mvn clean verify` da fixture. Atua como **assercao estrutural pos-build** sobre o projeto Spring Boot gerado (NAO e teste unitario) e e **auto-contido** — hardcoda a expectativa e nao depende do JSON copiado.
  * O `maven-archetype-plugin:3.4.1` dispara o hook pelo parametro `postBuildHookScript` (default **`verify`**, user property `archetype.test.verifyScript`): procura `verify.bsh` ou `verify.groovy` na raiz da fixture.
  * **Semantica de falha:** se o script lancar excecao **ou** retornar algo diferente de `null`/`true`, a fixture inteira e marcada como **falha**.
  * O plugin **gera** o projeto em `target/test-classes/projects/<fixture>/project/<artifactId>/` e e esse diretorio que chega ao hook como `basedir` (sem o binding, os scripts caem para `System.getProperty('basedir')`).

  > Detalhe do que cada `verify.groovy` assere → [specs/001-archetype-integration-tests/quickstart.md](specs/001-archetype-integration-tests/quickstart.md).

<a id="testabilidade-trabalhar-com-um-verify-groovy" name="testabilidade-trabalhar-com-um-verify-groovy"></a>
### 5) TRABALHAR COM UM `verify.groovy` <a href="#indice">↑ topo</a>

  * **Rodar uma fixture isolada (com verify automatico):**
    ```txt
    Isole a fixture `entity-contract` num diretorio temporario (copie `src/test/resources/projects/entity-contract` para `target/it-single/entity-contract`), rode `mvn clean integration-test -Darchetype.test.projectsDirectory=target/it-single` e me mostre a saida do `verify.groovy`.
    ```
    - O plugin 3.4.1 **nao** tem filtro por nome; `archetype.test.projectsDirectory` apontando para um diretorio com **uma so** fixture e o unico jeito de rodar apenas ela.
  * **Debug manual do verify (fora do Maven):**
    ```txt
    Debug: rode `groovy -Dbasedir=target/test-classes/projects/entity-contract/project/entity-contract src/test/resources/projects/entity-contract/verify.groovy` e me diga se passou.
    ```
    - `basedir` deve apontar para o **projeto gerado** (nao para `src/test/resources/...`); o script tambem aceita o binding `basedir` do invoker.
    - O `groovy` CLI nao e dependencia declarada do projeto — o Groovy vem do `groovy-maven-plugin`. Sem CLI instalado, rode via `mvn clean integration-test`.
  * **Criar verify para nova fixture:**
    ```txt
    Crie um `verify.groovy` para a fixture `minimal` que valide a entidade padrao: PK `private Long myEntityId;` (com `@Id`/`@GeneratedValue`), mais `private String username;` e `private String password;`, e nenhum import de Lombok.
    ```

<a id="testabilidade-sanity-check-completo-1-comando" name="testabilidade-sanity-check-completo-1-comando"></a>
### 6) SANITY CHECK COMPLETO (1 prompt) <a href="#indice">↑ topo</a>

  * o prompt canônico (passo a passo, formato das tabelas e critérios de falha):
    ```txt
    Faça um sanity check completo do projeto archetype-v2-eda, na ordem:

    1) 🧰 PRÉ-REQUISITOS
      1.1) Ambiente
      - Confirme JDK 21 e Maven 3.9.x instalados.
      - A fixture `java21` gera um projeto com `<java.version>21</java.version>`; com JDK 17 o `mvn clean verify` dela falha.

    2) 📦 INSTALAÇÃO LIMPA E SUÍTES UNITÁRIAS
      2.1) Execução
      - Rode `mvn -B clean install "-Darchetype.test.skip=true"`.
      - Executa as suítes unitárias Groovy da fase `test`.
      - Gera `archetype-metadata.xml`, catálogo, script composto, cópia selada e manifesto.
      - Instala o JAR no repositório local.
      - O `clean` recria `target/classes/META-INF/maven/archetype-metadata.xml`.
      2.2) Evidências obrigatórias
      - Registre TODAS as suítes e TODOS os checks individuais, sempre por `suíte + ID`.
      - Inclua explicitamente as suítes de auditoria:
        - `PromptAuditStamperContractTest`;
        - `PromptAuditVerifierTest`;
        - `PromptAuditProcedureContractTest`;
        - `PromptAuditSwitchContractTest`.
      - Inclua os checks da reorganização do procedimento:
        - 54 arquivos (48 Markdown e 6 JSON);
        - 13 categorias na distribuição `2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5`;
        - mapa com 43 documentos;
        - 41 prompts;
        - 6 JSON de contrato;
        - 5 referências normativas.

    3) 🔗 INTEGRAÇÃO
      3.1) Execução
      - Rode `mvn -B clean integration-test`.
      - Executa todas as fixtures de `src/test/resources/projects/`, incluindo `scenario-a`..`scenario-d`, contra o JAR instalado.
      - Executa os `verify.groovy` das fixtures que os possuem.
      - A fase `test` roda novamente as suítes unitárias; use a execução da etapa 2 como fonte do bloco de unitários.
      3.2) Evidências obrigatórias
      - Registre todas as fixtures.
      - Registre o código de saída do invoker.
      - Registre o status do `verify.groovy` e qualquer falha.

    4) 🫙 JAR INSTALADO
      4.1) Execução
      - Rode `mvn -B test "-Deda.verify.installed.jar=true"`.
      4.2) Checks opt-in obrigatórios
      - Registre TODOS os checks opt-in por `suíte + ID`.
      - `PathRenameContractTest` (3.1-3.4):
        - JAR instalado;
        - 54 arquivos do procedimento;
        - entrada nova;
        - 13 categorias.
      - `HardStopContractTest` (5.1-5.5):
        - JAR instalado;
        - Gates;
        - 19 códigos de parada;
        - `STOP-DER-02`;
        - dicionário.
      - `DestinationContractTest` (7.1-7.2):
        - JAR instalado;
        - regra de destino.
      - `PromptAuditSwitchContractTest` (5.1-5.5):
        - JAR instalado;
        - 54 arquivos;
        - 48 Markdown selados;
        - 6 JSON idênticos aos fontes;
        - manifesto fora de `llm-maven-flags-inference/`.
      - Como há IDs repetidos entre suítes, identifique a suíte e o ID no relatório.

    5) 🔍 AUDITORIA
      5.1) Inspeção dos artefatos
      - Fontes:
        - 54 arquivos (48 Markdown e 6 JSON);
        - 13 categorias na distribuição `2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5`;
        - fontes sem `EDA-PROMPT-SEAL` e sem bloco de auditoria;
        - mapa com 43 documentos;
        - ordem dos 43 obrigatórios no manifesto igual à ordem do mapa.
      - `target/classes/llm-maven-flags-inference/`:
        - 54 arquivos;
        - 48 Markdown terminando em `<!-- EDA-PROMPT-SEAL: <8 hex> -->`;
        - 48 selos únicos;
        - 6 JSON empacotados idênticos byte a byte aos fontes;
        - instrução de auditoria antes do selo no prompt de entrada.
      - Manifesto `target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv`:
        - 54 entradas;
        - 43 `sempre`, 6 `condicional` e 5 `sob-demanda`;
        - 11 condições preenchidas;
        - 54 selos únicos;
        - arquivo fora de `llm-maven-flags-inference/`.
      - JAR instalado:
        - 48 Markdown selados;
        - 6 JSON idênticos aos fontes;
        - `prompt-audit-manifest.tsv` em `META-INF/archetype_prompt_audit/`;
        - `PromptAuditVerifier.java` em `META-INF/archetype_prompt_audit/`;
        - nenhum manifesto dentro de `llm-maven-flags-inference/`.
      - Catálogo Maven:
        - 29 flags preservadas;
        - `show_archetype_post_generate_log` presente;
        - `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia` ausente do catálogo.

      5.2) Verificação CLI do verificador
      5.2.1) Preparação
      - Extraia `PromptAuditVerifier.java` e `prompt-audit-manifest.tsv` do JAR instalado para uma pasta temporária.
      - Crie registros sintéticos na pasta temporária.
      - Execute `java PromptAuditVerifier.java --manifest <manifesto> --record <registro>`.
      5.2.2) Regras
      - Não use nem altere `~/.eda-archetype/prompt-audit/last-run.txt`.
      - Não pergunte nada ao usuário.
      - Trate `DECISAO_NECESSARIA` como saída esperada apenas nos testes negativos.
      - Limpe a pasta temporária ao final.
      5.2.3) Matriz mínima
      - Valide os cenários abaixo, conferindo código de saída e texto da saída:

        | Cenário | Resultado esperado |
        |---|---|
        | 43 obrigatórios válidos, em ordem, + `processing` + `post` | código 0, 43/43, `RESULTADO: BATE` |
        | Tabela do cenário completo | colunas exatas da tabela única, 54 linhas de pré-processamento e resumo final |
        | Falta de selo obrigatório | código 1, `NAO BATE`, `DECISAO_NECESSARIA` |
        | Selo obrigatório fora de ordem | código 1, `fora_de_ordem`, `NAO BATE` |
        | Selo obrigatório inválido | código 1, `invalido`, `NAO BATE` |
        | `nao_aplicavel` em condicional ou sob-demanda | não conta falta; mantém `BATE` |
        | Item acionado com `sem_selo` | código 1, `NAO BATE` |
        | `nao_aplicavel` em item obrigatório | código 1, `invalido`, `NAO BATE` |
        | Registro ausente ou vazio | código 1, 0/43, `NAO BATE` |
        | Linha `decision` com `continuar` ou `parar` | exibida na tabela; `NAO BATE` permanece |
        | `processing` com exit diferente de zero | linha `falhou`; pré-processamento não muda |
        | `processing` com flags | valores mascarados como `-Dnome=***` |
        | `post` presente | linha `pos-processamento` com o log e resultado `ok` |
        | `processing` e `post` ausentes | linhas `pendente`; pré-processamento não muda |
        | Manifesto incompleto ou divergente | código 1, `NAO BATE`, `DIVERGENCIA` |
        | Manifesto malformado ou ausente | código 2 |
        | Linha `prompt` divergente ou com campos faltando | código 1, sem `BATE`, `DIVERGENCIA` |
        | Saída com acentos e log | preservados em UTF-8 |
        | Qualquer saída | contém `Limite da prova` antes do resumo |

      5.2.4) Cobertura complementar
      - Os demais cenários de borda do verificador já são cobrados por `PromptAuditVerifierTest` na etapa 2.

    6) 📊 RELATÓRIO
      - Entregue um sumário final tabelado, 100% em tabelas Markdown, nesta ordem:

      6.1) SETUP
      - Tabela: `Etapa | Comando / Verificação | Resultado Obtido | Status | Tempo`.
      - Inclua os comandos e as inspeções das etapas 1 a 5.

      6.2) UNITÁRIOS
      6.2.1) Resumo geral
      - Tabela: `# | Suite | Total de Checks | Passaram | Falharam | Status`.
      - Inclua linha final de Total.
      6.2.2) Checks por suíte
      - Uma tabela separada para CADA suíte listando TODOS os checks individuais: `ID | Check | Resultado`.
      - Identifique a suíte no título da tabela.
      - Inclua as quatro suítes de auditoria.

      6.3) INTEGRAÇÃO
      - Tabela única com todas as fixtures e linha final de Total: `# | Fixture | Invoker Exit Code | Pós-Build verify.groovy | Verificações do verify.groovy | Status`.

      6.4) JAR INSTALADO
      - Tabela única com todos os checks opt-in e linha final de Total: `# | Suite | ID | Check | Resultado`.

      6.5) AUDITORIA
      6.5.1) Evidências dos artefatos
      - Tabela: `# | Item | Esperado | Resultado Obtido | Status`.
      6.5.2) Matriz CLI
      - Tabela: `# | Cenário | Código Esperado | Código Obtido | Resultado Esperado | Resultado Obtido | Status`.
      6.5.3) Total
      - Inclua linha final de Total.

      6.6) SUMÁRIO FINAL
      - Tabela consolidada por bloco: `UNITÁRIOS`, `INTEGRAÇÃO`, `JAR INSTALADO` e `AUDITORIA`.
      - Inclua a linha `TOTAL GERAL`.
      - Colunas: `Bloco | Escopo | Passaram | Falharam | Diagnóstico / Correção | Confirmação e Tempo`.

      6.7) CRITÉRIOS DE FALHA E SUCESSO
      6.7.1) Falha
      - Mostre o trecho do log.
      - Sugira a correção.
      6.7.2) Sucesso
      - Confirme com 'Tudo verde' e o tempo total gasto.
      6.7.3) Emojis
      - Para testes que passaram use o emoji de 'checado' (verde).
      - Para testes que falharam use o emoji 'X' (vermelho).

      6.8) LIMITE DA PROVA
      - Declare no final: `Limite da prova: prova que cada prompt foi aberto até o fim e percorrido; não prova que o modelo de linguagem pensou em cada regra.`
      - Declare que o ciclo real com agente LLM usando `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: true/false` não faz parte deste Sanity Check automatizado.
      - Declare que esse ciclo pertence à homologação manual da seção `PROMPT PARA HOMOLOGAÇÃO MANUAL (Geração via OpenCode)`.
    ```


<a id="prompt-manejo-agente" name="prompt-manejo-agente"></a>
# Prompt para Manejo do Agente (OpenCode) 🧪 <a href="#indice">↑ topo</a>

  * Estes prompts **simulam o spec** que o operador entrega:
    * tipo de módulo, application name, package base, use case, contrato JSON, opções do archetype e pasta de destino;
    * continuam **manuais** para homologar a inferência do **agente**, mas cada um tem **espelho automatizado** nas fixtures `scenario-a`..`scenario-d`, executadas pelo Sanity Check (§6).
  * São portáveis: o procedimento vem do JAR, não do repositório do EDA.
  * O destino é sempre a `PASTA DE DESTINO`; a identidade Maven (`groupId`, `artifactId`, `version`) continua fora do spec — o procedimento resolve.
  * O tópico traz dois blocos de prompt: 
    * o **Tipo 1** (**1.1**), completo, com as opções do archetype transcritas no item 7, e o **Tipo 2** (**1.2**), curto, 
    * que obtém a lista de opções da fonte canônica no JAR (`llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, seção 9) e pergunta cada opção ao usuário; 
    * o Tipo 1 permanece utilizável como hoje esta e o Tipo 2 é o primeiro fragmento do fluxo interativo.


  ## Tipo 1 — Prompt completo c/ as opções do archetype transcritas no item 7
  * transcreve as opções no item 7 do Tipo 1.
  * O item **7. OPÇÕES DO ARCHETYPE** é o canal das flags que o corpo do prompt não determina: `[X]` marca o desvio e vazio aplica o default do catálogo.
  * Servem para validar o **alinhamento da inferência**: 
    * se o agente derivar as flags erradas, 
    * o projeto gerado sai torto e você percebe antes de rodar `mvn archetype:generate`.

```text
# TAREFA: Gerar módulo com o Maven Archetype EDA

0. PROCEDIMENTO:
- Com o JAR com.eda-archetype:eda-archetype:0.0.1-SNAPSHOT instalado no repositório local, 
- leia llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md
  de dentro do JAR e siga-o antes de derivar.
- Este spec pode ser executado fora da pasta do repositório do archetype.

1. TIPOS DE PROMPT:
[X] 1.1 Prompt para o agente com as opções do archetype transcritas no item 7
[ ] 1.2 Prompt para o agente com as opções do archetype perguntadas pelo agente com interação ao usuário

2. TIPO DE MÓDULO (Dominio Simples):
[X] RAIZ
[ ] SECUNDARIO

3. APPLICATION NAME:
loja-virtual

4. PACKAGE BASE (Obrigatorio - aceita somente underline):
br.com.loja

5. USE-CASE:
- Cadastro de produtos com categoria e fabricante detalhados.
- O cadastro coleta nome do produto, preço, quantidade em estoque,
  os dados da categoria e os dados de origem do fabricante.
- O sistema expõe uma API REST na porta 8080.

6. CONTRATO JSON do módulo:
{
  "nome_produto": "Smartphone",
  "preco": 1500.0,
  "quantidade_estoque": 10,
  "status": ["ATIVO", "CANCELADO"],
  "detalhes_categoria": {
    "nome_categoria": "Eletrônicos",
    "codigo_setor": "E01",
    "fabricante_origem": {
      "nome_empresa": "Tech Corp",
      "cnpj_distribuidor": "12.345.678/0001-99",
      "tipo_origem": ["NACIONAL", "IMPORTADO"]
    }
  }
}

7. OPÇÕES DO ARCHETYPE (marque X só no que quiser tirar do padrão;
   vazio aplica o default do catálogo):

7.1 TESTABILIDADE
[X] Manter a pasta src/test/java e os testes do projeto (Default: False)
    └ [ ] Manter os testes de binding (Default: False)

7.2 EXTERNALIZAÇÃO DE PROPERTIES
[ ] Habilitar Externalização de Properties (Default: False)
    ├ [ ] Binding default - simples (Default: False)
    │   └ [ ] Validação jakarta (Default: False)
    ├ [ ] Binding de lista (Default: False)
    ├ [ ] Binding de mapa (Default: False)
    ├ [ ] Somente imutável - record/final (Default: none - sem filtro)
    └ [ ] Somente mutável - setters (Default: none - sem filtro)

7.3 BUILD E FORMATO
[ ] Usar Java 17 em vez de 21 (Default: 21)
[ ] Usar .yml em vez de .properties (Default: 1 - .properties)
[ ] Adicionar Lombok (Default: False)
[ ] Mostrar log do pós-processador (Default: False)
Dependências extras (groupId:artifactId:version[:scope], separadas por vírgula):
  ______________________________________________ (Default: false - nenhuma)

7.4 GIT
[ ] Habilitar suporte a Git (Default: False)
    URL do remoto: ______________________________ (Default: https://github.com/your-git-user/your-repo.git)
    Branch: _____________________________________ (Default: master)

7.5 METADADOS
Porta da API: ______ (Default: 8080)
Descrição do projeto: __________________________ (Default: "This is my Archetype")

8. PASTA DE DESTINO:
C:\Temp\eda-005-destino-b

9. INSTRUÇÕES DE EXECUÇÃO (PARA O AGENTE):
- O destino de geração vem da marcação PASTA DE DESTINO acima; não presuma destino.
- No PowerShell, coloque cada -D entre aspas (a virgula da lista de atributos quebra o argumento).
- Depois de gerar, rode "mvn clean compile" na pasta do projeto gerado.
- Se o build passar, ABRA O PROJETO NO INTELLIJ automaticamente: "idea64 <pasta_do_projeto_gerado>".
- Quando necessario, use o sistema de 'questions' default deste Agente.
- O PACKAGE BASE e obrigatorio, e nao pode ser o proprio nome da Entidade
- Auditoria da trilha dos prompts de inferência - relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: false
```

  ## Tipo 2 — Prompt curto com opções perguntadas pelo agente: 
  * o bloco abaixo marca o subtipo `1.2`, 
  * não transcreve as opções no prompt curto e obtém a lista canônica no JAR (`llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`, seção 9), textualmente equivalente ao bloco do item 7 do Tipo 1.

```text
# TAREFA: Gerar módulo com o Maven Archetype EDA

0. PROCEDIMENTO:
- Com o JAR com.eda-archetype:eda-archetype:0.0.1-SNAPSHOT instalado no repositório local,
- leia llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md
  de dentro do JAR e siga-o antes de derivar.
- Este spec pode ser executado fora da pasta do repositório do archetype.

1. TIPOS DE PROMPT:
[ ] 1.1 Prompt para o agente com as opções do archetype transcritas no item 7
[X] 1.2 Prompt para o agente com as opções do archetype perguntadas pelo agente com interação ao usuário

2. TIPO DE MÓDULO (Dominio Simples):
[X] RAIZ
[ ] SECUNDARIO

3. APPLICATION NAME:
loja-virtual

4. PACKAGE BASE (Obrigatorio - aceita somente underline):
br.com.loja

5. USE-CASE:
- Cadastro de produtos com categoria e fabricante detalhados.
- O cadastro coleta nome do produto, preço, quantidade em estoque,
  os dados da categoria e os dados de origem do fabricante.
- O sistema expõe uma API REST na porta 8080.

6. CONTRATO JSON do módulo:
{
  "nome_produto": "Smartphone",
  "preco": 1500.0,
  "quantidade_estoque": 10,
  "status": ["ATIVO", "CANCELADO"],
  "detalhes_categoria": {
    "nome_categoria": "Eletrônicos",
    "codigo_setor": "E01",
    "fabricante_origem": {
      "nome_empresa": "Tech Corp",
      "cnpj_distribuidor": "12.345.678/0001-99",
      "tipo_origem": ["NACIONAL", "IMPORTADO"]
    }
  }
}

8. PASTA DE DESTINO:
C:\Temp\eda-005-destino-b

9. INSTRUÇÕES DE EXECUÇÃO (PARA O AGENTE):
- O destino de geração vem da marcação PASTA DE DESTINO acima; não presuma destino.
- No PowerShell, coloque cada -D entre aspas (a virgula da lista de atributos quebra o argumento).
- Depois de gerar, rode "mvn clean compile" na pasta do projeto gerado.
- Se o build passar, ABRA O PROJETO NO INTELLIJ automaticamente: "idea64 <pasta_do_projeto_gerado>".
- Quando necessario, use o sistema de 'questions' default deste Agente.
- O PACKAGE BASE e obrigatorio, e nao pode ser o proprio nome da Entidade
- Auditoria da trilha dos prompts de inferência - relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: false
- Preflight de agente de execução (antes das regras de coleta): execute este prompt no agente de execução (no OpenCode, agente build ou equivalente do ambiente). Se o agente atual não for o de execução, faça uma pergunta única pelo sistema de questões, separada das chamadas das opções, com header Agente, texto exato "Você precisa mudar para agente de execução. Posso mudar?" e opções literais Sim e Não; resposta fora dessas opções refaz a pergunta. Se a resposta for Sim, informe que você não troca o próprio perfil sozinho, oriente o operador a trocar para o agente de execução usando Shift+Tab ou <leader>a no OpenCode (ou atalho equivalente) e aguarde uma nova mensagem do operador antes de continuar. Se a resposta for Não, encerre sem executar o fluxo. Se a ferramenta de questões não estiver disponível no agente atual, faça esse mesmo preflight em texto no chat. Se já estiver no agente de execução, não faça essa pergunta e siga o fluxo normalmente.
- A lista de opções a perguntar vem da seção 9 de llm-maven-flags-inference/02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md, dentro do JAR (fonte canônica textualmente equivalente ao bloco 7. OPÇÕES DO ARCHETYPE do Tipo 1), com cada rótulo, valor padrão, ordem e a indicação das opções que aceitam resposta livre; não transcreva a lista no prompt curto (esta proibição não se aplica ao segundo fragmento velado, que reproduz o bloco). A condicionalidade das perguntas vem do grafo A5 (llm-maven-flags-inference/13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md), dentro do JAR.
- Coleta condicional em ondas: use o sistema padrão de questões do agente como prioridade e envie apenas as perguntas elegíveis da lista canônica (seção 9 do 06-resolver-as-opcoes-de-flags.md), na ordem do bloco de opções, uma pergunta por opção e sem pular opções elegíveis, aplicando o grafo A5 (13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md): nunca pergunte opção filha cujo pai esteja desligado no A5 ou cuja condição de conjunto não tenha sido satisfeita. Envie as perguntas elegíveis em ondas: a primeira chamada agrupada reúne as perguntas sem pai no A5 e as independentes; as chamadas seguintes agrupadas reúnem somente os filhos elegíveis após as respostas anteriores. Cada onda usa em uma única chamada agrupada uma aba horizontal por pergunta e uma aba final Confirm, com navegação por Tab/Shift+Tab ou setas, permitindo voltar e alterar respostas antes de confirmar. É proibido fazer uma chamada por pergunta ou perguntar uma opção após a outra em chamadas separadas. A mesma sequência de respostas produz as mesmas perguntas elegíveis e o mesmo segundo fragmento velado.
- Estilo das perguntas (somente nas perguntas da ferramenta; texto simples, cosmético e degradável): o sistema de questões do OpenCode aceita apenas texto simples nos campos header, question, options[].label e options[].description, além de multiple e custom quando expostos pela ferramenta; não é possível controlar cor, fonte, alinhamento, layout, Markdown rico, HTML ou ANSI. A ferramenta numera as opções automaticamente e já oferece Type your own answer; não use numeração manual nos rótulos nem opção manual de resposta livre. O header deve ter no máximo 30 caracteres (recomendado até 12), ser único e determinístico e não usar emoji nas abas; padrão aceitável: 7.1 Testes, 7.1 Binding, 7.2 Properties, 7.2 Default, 7.2 Validação, 7.2 Lista, 7.2 Mapa, 7.2 Imutável, 7.2 Mutável, 7.3 Java, 7.3 Formato, 7.3 Lombok, 7.3 Log, 7.3 Dependências, 7.4 Git, 7.4 URL, 7.4 Branch, 7.5 Porta, 7.5 Descrição.
- A pergunta (question) deve seguir o padrão <seção> • <rótulo> (padrão: <valor>), usando (padrão: ...) e nunca o rótulo em inglês Default no bloco Tipo 2; não use emoji nas perguntas. Os rótulos das opções (options[].label) usam texto curto, sem emoji, como Sim — marcar [X] e Não — manter padrão; as descrições (options[].description) trazem efeito ou default, como Valor: mutable ou Mantém: none - sem filtro. Nas duas perguntas de mutabilidade, a descrição avisa que são exclusivas entre si (exemplos: Exclusivo com 7.2.4 Imutável e Exclusivo com 7.2.5 Mutável).
- Não use multiple: true nas perguntas exclusivas; a seleção permanece única. Se custom estiver exposto, use custom: false somente nas opções que não aceitam texto livre e custom: true nas cinco de texto livre (porta, URL, branch, descrição e dependências), sem depender disso no contrato. Nas cinco opções de texto livre, a pergunta informa formato, faixa e default, e o valor digitado entra em Type your own answer. Se o agente ou a ferramenta não suportar descrição, use o texto simples equivalente sem perder ordem, opções ou semântica.
- A estilização vale somente para as perguntas da ferramenta e não pode contaminar o segundo fragmento velado, que deve permanecer exatamente no formato do item 7 do Tipo 1, sem emojis ou símbolos extras, com [X] e os valores padrão originais.
- Fallback: se a ferramenta de questões não estiver disponível ou não aceitar várias perguntas em uma chamada, pergunte em texto no chat; o texto no chat é só o caminho alternativo. Nesse fallback, siga as mesmas ondas e a filtragem condicional do A5: apresente em uma só mensagem apenas as perguntas elegíveis de cada onda, numeradas; não pergunte uma por mensagem; aguarde a resposta completa do usuário antes da próxima onda e mantenha o mesmo padrão visual, aplicando as mesmas regras de validação, conflito e default.
- O usuário fica restrito às opções apresentadas; somente porta, URL, branch, descrição e dependências da lista de opções aceitam resposta livre.
- Texto livre: porta entre 1 e 65535; URL http/https; branch sem espaços; descrição não vazia; dependências no formato groupId:artifactId:version[:scope] separadas por vírgula. Resposta incompatível refaz a pergunta; campo vazio é ausência de resposta e aplica o valor padrão.
- Resposta fora do padrão: refaça a pergunta; sem resposta: aplique o valor padrão da opção.
- Cobertura: todas as opções aplicáveis (elegíveis pelo A5) são perguntadas na ordem do bloco de opções, uma pergunta por opção e sem pular opções elegíveis; opções não elegíveis não são perguntadas e recebem o valor padrão no segundo fragmento velado.
- Após as respostas, monte o segundo fragmento velado no mesmo formato do item 7 do Tipo 1 (subitens 7.1–7.5, rótulos, marcações [X] e valores padrão), preenchido com as respostas e os valores padrão; o bloco de opções deve ficar textualmente equivalente ao do Tipo 1.
- Insira o segundo fragmento na posição do item 7, entre o CONTRATO JSON (item 6) e a PASTA DE DESTINO (item 8), mantendo a ordem normativa do prompt; forneça a soma do primeiro fragmento com o segundo ao pré-processamento.
- O segundo fragmento é velado: não o exiba automaticamente ao usuário.
- Antes de montar o segundo fragmento, faça a conferência final de todas as opções aplicáveis do archetype, confirmando que as elegíveis foram perguntadas e respondidas e que as não elegíveis permanecem no valor padrão; como cada onda só retorna as respostas após o Confirm, trate resposta inválida ou conflito de exclusividade depois: se houver apenas uma pendência, faça nova chamada única; se houver mais de uma, faça nova chamada agrupada com abas; para cada pendente, se continuar sem resposta, aplique o valor padrão antes de montar o fragmento velado.
- Após a conferência final, faça uma pergunta única oferecendo ao usuário a opção de ver o fragmento velado; exiba o fragmento somente se a resposta for sim; se a resposta for não, não exiba e continue o fluxo. A oferta é feita uma única vez por ciclo.
```

  ## Tipo 3 — Relatórios opcionais de diagnóstico da geração do archetype (appendice ao prompt inicial):
  * Os relatórios opcionais de diagnóstico e resultado da geração do archetype
  * Eles são exibidos **durante e após** o ciclo de geração, antes e depois de executar o `mvn archetype:generate`. 
  * Eles são declarados no prompt inicial entregue ao agente como linhas `chave: valor`; ausente = false. Ausência de chave vale `false`.
  * Copie o bloco abaixo para o prompt inicial e ligue apenas os relatórios desejados. 
    * Sem esse bloco, todos os relatórios ficam desligados. 
    * Os switches controlam somente a exibição: 
      * gates, derivação, validação, materialização do contrato, geração, verificação e compilação continuam obrigatórios.

```text
RELATÓRIOS OPCIONAIS DE DIAGNÓSTICO E RESULTADO DA GERAÇÃO DO ARCHETYPE (ausente = false)

# Macrogrupos agregadores (ligam por padrão todos os sub-relatórios da família)
relatorio_pre_geracao: false
relatorio_verificacao_pos_geracao: false
relatorio_resultado_da_geracao: false

# Auditoria independente dos macrogrupos
relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: false

# Sub-blocos de pré-geração (vencem o macrogrupo quando declarados)
relatorio_pre_geracao_coordenadas_do_modulo: false
relatorio_pre_geracao_destino_absoluto_validado: false
relatorio_pre_geracao_proveniencia_das_flags_selecionadas: false
relatorio_pre_geracao_propostas_de_flags_descartadas: false

# Sub-blocos de verificação pós-geração
relatorio_verificacao_pos_geracao_caminho_absoluto_e_pom_do_modulo: false
relatorio_verificacao_pos_geracao_package_da_entidade_gerada: false
relatorio_verificacao_pos_geracao_copia_byte_a_byte_do_contrato: false
relatorio_verificacao_pos_geracao_resultado_da_compilacao_maven: false
relatorio_verificacao_pos_geracao_dominio_filho_no_projeto_pai: false

# Sub-blocos de resultado da geração
relatorio_resultado_da_geracao_consumo_de_tokens_por_fase: false
relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate: false
relatorio_resultado_da_geracao_resumo_geral_do_ciclo: false
relatorio_resultado_da_geracao_detalhes_do_dominio_filho: false
```

**Regras de leitura e precedência**

- Ligam: `true`, `on` ou `sim`, sem diferenciar maiúsculas de minúsculas.
- Desligam: ausência, `false`, `off`, `nao`, vazio ou qualquer valor inválido, sem acionar parada.
- Chave repetida usa a última ocorrência.
- Cada macrogrupo é o default dos sub-blocos; sub-bloco explícito vence o macrogrupo; ausência de ambos vale `false`.
- Não há propagação entre famílias; a auditoria é independente dos macrogrupos.
- Nenhum switch vira flag Maven nem entra no catálogo do archetype.

**Referência rápida**

| Chave | Grupo | Momento | O que exibe |
|---|---|---|---|
| `relatorio_pre_geracao` | Macrogrupo agregador | Não se aplica | Liga por padrão os quatro relatórios de pré-geração |
| `relatorio_verificacao_pos_geracao` | Macrogrupo agregador | Não se aplica | Liga por padrão os cinco relatórios de verificação pós-geração |
| `relatorio_resultado_da_geracao` | Macrogrupo agregador | Não se aplica | Liga por padrão os quatro relatórios de resultado da geração |
| `relatorio_pre_geracao_coordenadas_do_modulo` | Pré-geração — Coordenadas do módulo | Antes da command line | application name, package base, `groupId`, `artifactId`, `package`, pacote completo da entidade e nome do jar |
| `relatorio_pre_geracao_destino_absoluto_validado` | Pré-geração — Destino absoluto validado | Antes de executar | destino absoluto da `PASTA DE DESTINO` e resultado da validação |
| `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` | Pré-geração — Proveniência das flags selecionadas | Antes de executar | tabela flag/valor final/fonte/notas, resumo por fonte e avisos condicionais |
| `relatorio_pre_geracao_propostas_de_flags_descartadas` | Pré-geração — Propostas de flags descartadas | Antes de executar | tabela flag/valor proposto das propostas que não entraram na geração |
| `relatorio_verificacao_pos_geracao_caminho_absoluto_e_pom_do_modulo` | Verificação — Caminho absoluto e pom do módulo | Após gerar | caminho absoluto do módulo gerado e confirmação do `pom.xml` |
| `relatorio_verificacao_pos_geracao_package_da_entidade_gerada` | Verificação — Package da entidade gerada | Após gerar | resultado da validação do `package` no arquivo da entidade gerada |
| `relatorio_verificacao_pos_geracao_copia_byte_a_byte_do_contrato` | Verificação — Cópia byte a byte do contrato | Após gerar | resultado da cópia byte a byte do contrato para `src/test/resources/contracts/<dominio>/contract.json` |
| `relatorio_verificacao_pos_geracao_resultado_da_compilacao_maven` | Verificação — Resultado da compilação Maven | Após gerar | resultado do `mvn clean compile` e caminho absoluto onde compilou |
| `relatorio_verificacao_pos_geracao_dominio_filho_no_projeto_pai` | Verificação — Domínio-filho no projeto pai | Após gerar, em `domain-child` | `mvn -q test-compile` no pai, contrato namespaced e confirmação de que o pai não recebeu `pom.xml` nem `ApiStarter.java` do filho |
| `relatorio_resultado_da_geracao_consumo_de_tokens_por_fase` | Resultado — Consumo de tokens por fase | Final do ciclo | tabela estimada de tokens de entrada, saída e total por fase |
| `relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate` | Resultado — Economia de tokens em boilerplate | Final do ciclo | arquivos gerados e estimativa de tokens economizados frente à escrita manual, em absoluto e percentual |
| `relatorio_resultado_da_geracao_resumo_geral_do_ciclo` | Resultado — Resumo geral do ciclo | Final do ciclo | Gates A–D, citação do use-case, destino, command line, validações, compilação, classificação, proveniência e descartadas resumidas, avisos e pendências |
| `relatorio_resultado_da_geracao_detalhes_do_dominio_filho` | Resultado — Detalhes do domínio-filho | Final do ciclo, em `domain-child` | alvos copiados, número de arquivos, contrato namespaced, sandbox removido, lock/journal e passos manuais |
| `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia` | Auditoria — Trilha dos prompts de inferência | Durante a leitura dos prompts e no final do ciclo | `SELO <seal>`, tabela única com 54 itens e 43 obrigatórios, comando Maven mascarado, código de saída, log do pós-processamento e resultado do verificador |

**Macrogrupos agregadores**

#### Grupo Macrogrupos agregadores
Chaves: `relatorio_pre_geracao`, `relatorio_verificacao_pos_geracao`, `relatorio_resultado_da_geracao`

1. O que é: ligação padrão dos relatórios de uma família.
2. Onde é exibido: não se aplica; cada sub-relatório aparece no seu próprio momento.
3. Para que serve: ligar todos os sub-relatórios de uma família sem declarar cada um.
4. Como funciona: ligado vale como default dos sub-blocos da família; desligado mantém os sub-blocos desligados salvo declaração explícita; o sub-bloco explícito vence o macrogrupo.

#### Grupo Pré-geração — Coordenadas do módulo
Chave: `relatorio_pre_geracao_coordenadas_do_modulo`

1. O que é: confirmação das coordenadas do módulo que será gerado.
2. Onde é exibido: após a resolução das coordenadas e antes de montar a command line.
3. Para que serve: conferir application name, package base, `groupId`, `artifactId`, `package`, pacote completo da entidade e nome do jar.
4. Como funciona: herda `relatorio_pre_geracao`; ligado exibe os sete campos, desligado não exibe; sub-bloco explícito vence o macrogrupo.

#### Grupo Pré-geração — Destino absoluto validado
Chave: `relatorio_pre_geracao_destino_absoluto_validado`

1. O que é: confirmação do destino absoluto da `PASTA DE DESTINO` e do resultado da validação.
2. Onde é exibido: antes de executar a geração.
3. Para que serve: conferir o caminho que receberá o módulo antes de executar o Maven.
4. Como funciona: herda `relatorio_pre_geracao`; ligado exibe o destino validado, desligado não exibe; sub-bloco explícito vence o macrogrupo; as paradas `STOP-CONF-01` e `STOP-CONF-02` continuam sempre visíveis.

#### Grupo Pré-geração — Proveniência das flags selecionadas
Chave: `relatorio_pre_geracao_proveniencia_das_flags_selecionadas`

1. O que é: proveniência das flags selecionadas para a geração.
2. Onde é exibido: antes de executar a geração.
3. Para que serve: conferir a tabela flag/valor final/fonte/notas, o resumo por fonte e os avisos condicionais.
4. Como funciona: herda `relatorio_pre_geracao`; ligado exibe a tabela e o resumo, desligado suprime a exibição mas mantém derivação e validação; sub-bloco explícito vence o macrogrupo.

#### Grupo Pré-geração — Propostas de flags descartadas
Chave: `relatorio_pre_geracao_propostas_de_flags_descartadas`

1. O que é: propostas de flags descartadas que não entraram na geração.
2. Onde é exibido: antes de executar a geração, ao lado da proveniência.
3. Para que serve: conferir a tabela flag/valor proposto do que foi descartado.
4. Como funciona: herda `relatorio_pre_geracao`; ligado exibe a tabela, desligado não exibe; sub-bloco explícito vence o macrogrupo.

#### Grupo Verificação — Caminho absoluto e pom do módulo
Chave: `relatorio_verificacao_pos_geracao_caminho_absoluto_e_pom_do_modulo`

1. O que é: caminho absoluto do módulo gerado e confirmação do `pom.xml`.
2. Onde é exibido: após gerar o módulo.
3. Para que serve: conferir onde o módulo nasceu e se a raiz tem `pom.xml`.
4. Como funciona: herda `relatorio_verificacao_pos_geracao`; ligado exibe caminho e confirmação, desligado não exibe; sub-bloco explícito vence o macrogrupo; a verificação continua obrigatória.

#### Grupo Verificação — Package da entidade gerada
Chave: `relatorio_verificacao_pos_geracao_package_da_entidade_gerada`

1. O que é: resultado da validação do `package` no arquivo da entidade gerada.
2. Onde é exibido: após gerar o módulo.
3. Para que serve: conferir se o pacote da entidade não duplica o nome da entidade.
4. Como funciona: herda `relatorio_verificacao_pos_geracao`; ligado exibe o resultado, desligado não exibe; sub-bloco explícito vence o macrogrupo; a validação continua obrigatória e a falha é sempre visível.

#### Grupo Verificação — Cópia byte a byte do contrato
Chave: `relatorio_verificacao_pos_geracao_copia_byte_a_byte_do_contrato`

1. O que é: resultado da cópia byte a byte do contrato para `src/test/resources/contracts/<dominio>/contract.json`.
2. Onde é exibido: após gerar o módulo.
3. Para que serve: conferir a integridade do contrato copiado.
4. Como funciona: herda `relatorio_verificacao_pos_geracao`; ligado exibe o resultado ou o aviso de origem ausente, desligado não exibe; sub-bloco explícito vence o macrogrupo; a comparação continua obrigatória.

#### Grupo Verificação — Resultado da compilação Maven
Chave: `relatorio_verificacao_pos_geracao_resultado_da_compilacao_maven`

1. O que é: resultado do `mvn clean compile` e caminho absoluto onde compilou.
2. Onde é exibido: após gerar o módulo.
3. Para que serve: conferir o sucesso da compilação e o local de execução.
4. Como funciona: herda `relatorio_verificacao_pos_geracao`; ligado exibe o resultado e o caminho, desligado não exibe; sub-bloco explícito vence o macrogrupo; a compilação continua obrigatória e, em falha, comando, saída e diagnóstico são sempre visíveis.

#### Grupo Verificação — Domínio-filho no projeto pai
Chave: `relatorio_verificacao_pos_geracao_dominio_filho_no_projeto_pai`

1. O que é: verificação do domínio-filho no projeto pai com `mvn -q test-compile`, contrato namespaced e confirmação de que o pai não recebeu `pom.xml` nem `ApiStarter.java` do filho.
2. Onde é exibido: após gerar, em `domain-child`.
3. Para que serve: conferir a integridade do projeto pai.
4. Como funciona: herda `relatorio_verificacao_pos_geracao`; ligado exibe comando, contrato namespaced e confirmação, desligado não exibe; sub-bloco explícito vence o macrogrupo; a verificação do pai continua obrigatória; em `domain-root` o bloco fica vazio.

#### Grupo Resultado — Consumo de tokens por fase
Chave: `relatorio_resultado_da_geracao_consumo_de_tokens_por_fase`

1. O que é: tabela estimada de consumo de tokens de entrada, saída e total por fase.
2. Onde é exibido: no final do ciclo.
3. Para que serve: conferir o custo estimado de cada fase da geração.
4. Como funciona: herda `relatorio_resultado_da_geracao`; ligado exibe a tabela marcada como estimativa, desligado não exibe; sub-bloco explícito vence o macrogrupo.

#### Grupo Resultado — Economia de tokens em boilerplate
Chave: `relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate`

1. O que é: arquivos gerados e estimativa de tokens economizados em boilerplate frente à escrita manual, em absoluto e percentual.
2. Onde é exibido: no final do ciclo.
3. Para que serve: conferir a economia de tokens gerada pelo archetype.
4. Como funciona: herda `relatorio_resultado_da_geracao`; ligado exibe arquivos e estimativa absoluta e percentual, desligado não exibe; sub-bloco explícito vence o macrogrupo.

#### Grupo Resultado — Resumo geral do ciclo
Chave: `relatorio_resultado_da_geracao_resumo_geral_do_ciclo`

1. O que é: resumo consolidado do ciclo com Gates A–D, citação do use-case, destino, command line, validações, compilação, classificação, proveniência e descartadas resumidas, avisos e pendências.
2. Onde é exibido: no final do ciclo.
3. Para que serve: conferir o resultado completo do ciclo em um único bloco.
4. Como funciona: herda `relatorio_resultado_da_geracao`; ligado exibe o resumo e dispensa o bloco destacado de confirmação mínima, desligado não exibe e libera o bloco mínimo em sucesso; sub-bloco explícito vence o macrogrupo; em falha o bloco mínimo não aparece.

#### Grupo Resultado — Detalhes do domínio-filho
Chave: `relatorio_resultado_da_geracao_detalhes_do_dominio_filho`

1. O que é: detalhes do domínio-filho com alvos copiados, número de arquivos, contrato namespaced, sandbox removido, lock/journal e passos manuais.
2. Onde é exibido: no final do ciclo, em `domain-child`.
3. Para que serve: conferir o que foi copiado e o que ficou como passo manual.
4. Como funciona: herda `relatorio_resultado_da_geracao`; ligado exibe os detalhes, desligado não exibe; sub-bloco explícito vence o macrogrupo; em `domain-root` o bloco fica vazio.

#### Grupo Auditoria — Trilha dos prompts de inferência
Chave: `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia`

1. O que é: auditoria da trilha dos prompts de inferência do pré-processamento, com processamento Maven e pós-processamento.
2. Onde é exibido: linhas `SELO <seal>` durante a leitura dos prompts e tabela única ao final do ciclo.
3. Para que serve: provar que os 43 documentos obrigatórios foram lidos e mostrar comando Maven mascarado, código de saída e log do pós-processamento.
4. Como funciona: é independente dos macrogrupos; ligado exibe `SELO <seal>`, grava `~/.eda-archetype/prompt-audit/last-run.txt`, acrescenta `-Dshow_archetype_post_generate_log=true` e executa o verificador; desligado mantém o fluxo sem auditoria e sem criar registro.

**Bloco destacado de confirmação mínima**

Em ciclo concluído com sucesso, quando `relatorio_resultado_da_geracao_resumo_geral_do_ciclo` estiver desligado, aparece o bloco destacado de confirmação mínima com Entidade, Pacote, Aplicação, Destino (`destino_validado` da `PASTA DE DESTINO`), Módulo gerado em (`<destino_validado>/<application name>`), Compilação (resultado real, JDK usado e `java_version` do projeto) e IntelliJ IDEA (confirmação de abertura do projeto); com o resumo ligado, o bloco não é duplicado; em falha, não aparece.

```text
---
> ## ✅ MÓDULO GERADO COM SUCESSO
>
> - **Entidade:** <entity_name>
> - **Pacote:** <pacote completo da entidade>
> - **Aplicação:** <application name>
> - **Destino:** <destino_validado>
> - **Módulo gerado em:** <destino_validado>/<application name>
> - **Compilação:** concluída com BUILD SUCCESS usando JDK <jdk_usado> (<distribuicao_jdk>), pois o Maven padrão usa JDK <jdk_padrao_maven> e o projeto foi gerado com Java <java_version>.
> - **IntelliJ IDEA:** projeto <application name> aberto.
---
```

**Mensagens nunca suprimidas pelos switches**

Nunca são suprimidos pelos switches: paradas duras `STOP-*`, correções de gate, perguntas de confirmação (`STOP-CONF-01`, `STOP-CONF-02` e opções inválidas), falhas de geração, verificação ou compilação, o aviso de chaves com aparência de segredo antes de gravar o contrato e a execução real das etapas.

**Cenário manual de validação**

| Cenário | Prompt inicial (trecho) | O que conferir |
|---|---|---|
| Todos desligados | omitir o bloco ou manter todos os switches `false` | nenhum relatório opcional aparece; em sucesso, apenas o bloco destacado de confirmação mínima |
| Família pré-geração isolada | `relatorio_pre_geracao: true` | os quatro relatórios de pré-geração aparecem antes da command line; nenhum de verificação ou resultado |
| Família verificação pós-geração isolada | `relatorio_verificacao_pos_geracao: true` | os cinco relatórios de verificação aparecem após gerar; nenhum de pré-geração ou resultado |
| Família resultado da geração isolada | `relatorio_resultado_da_geracao: true` | os quatro relatórios de resultado aparecem no final; nenhum de pré-geração ou verificação |
| Sub-bloco `false` vence macrogrupo `true` | `relatorio_pre_geracao: true` e `relatorio_pre_geracao_propostas_de_flags_descartadas: false` | os outros três relatórios de pré-geração aparecem e as propostas descartadas ficam de fora |
| Auditoria ligada | `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: true` | linhas `SELO <seal>`, tabela única, `-Dshow_archetype_post_generate_log=true`, código de saída e log do pós-processamento |
| Auditoria desligada | `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: false` ou ausente | sem linhas de selo, sem tabela de auditoria e sem criar ou alterar `last-run.txt` |
| Falha de compilação | qualquer combinação de switches | o comando, a saída relevante e o diagnóstico aparecem sempre; o bloco de confirmação mínima não aparece |
| `domain-child` | `relatorio_verificacao_pos_geracao_dominio_filho_no_projeto_pai: true` e `relatorio_resultado_da_geracao_detalhes_do_dominio_filho: true` | `mvn -q test-compile` no pai, contrato namespaced, integridade do pai e detalhes do domínio-filho aparecem; no `domain-root` os blocos ficam vazios |

Comportamento detalhado: `01-validar-a-entrada.md` §6.

  * **O que esperar:**
    * o exemplo marca `[X]` só em "Manter a pasta src/test/java"; as demais opções ficam no default do catálogo;
    * a opção marcada resolve `enable_folder_src_test_java=true`, e o schema test entidade-contrato nasce com o contrato persistido;
    * os mesmos 4 atributos do Cenário A **mais** o objeto aninhado e o enum aninhado;
      * `application name=loja-virtual`;
      * `artifactId=loja-virtual`;
      * `custom_entity_attributes_list=String:nome_produto,Double:preco,Integer:quantidade_estoque,Status:status,DetalhesCategoria:detalhesCategoria`;
      * `contract_nested_type_definitions=DetalhesCategoria|nomeCategoria:String,codigoSetor:String,fabricanteOrigem:FabricanteOrigem;FabricanteOrigem|nomeEmpresa:String,cnpjDistribuidor:String,tipoOrigem:TipoOrigem`;
      * `contract_enum_definitions=Status:ATIVO|CANCELADO;nested.TipoOrigem:NACIONAL|IMPORTADO`.
    * Os POJOs nascem em `br.com.loja.produto.nested`, com campos em **camelCase** e o pai emitido antes do filho:
      * `DetalhesCategoria` (`nomeCategoria`, `codigoSetor`, `fabricanteOrigem`) e
      * `FabricanteOrigem` (`nomeEmpresa`, `cnpjDistribuidor`, `tipoOrigem`).
    * O enum aninhado `TipoOrigem` nasce em `br.com.loja.produto.nested` com `NACIONAL` e `IMPORTADO`; o enum de topo `Status` fica em `br.com.loja.produto` com `ATIVO` e `CANCELADO`.
    * Na entidade, o campo do objeto aninhado é referenciado por **FQN** e marcado com `@Transient`.
    * **Sinal de alerta:**
      * se o agente devolver `detalhes_categoria` como `String`, a profundidade não foi reconhecida;
      * se `tipo_origem` vier como `String` ou o agente não emitir `nested.TipoOrigem`, o enum aninhado não foi reconhecido;
      * o contrato tem 2 níveis (filho + neto) e a regra manda virar POJO.














<a id="prompt-homologacao-manual-geracao-via-opencode-cenario-e-raiz-mais-filho" name="prompt-homologacao-manual-geracao-via-opencode-cenario-e-raiz-mais-filho"></a>
#### 1) Cenário E — raiz + filho + `mvn -q test` no pai <a href="#indice"> topo</a>

1. Gere a raiz com `-DmoduleType=domain-root` (default) em `C:\Temp\eda-006-raiz`.
2. Gere o filho com `-DmoduleType=domain-child` a partir da raiz do pai; o destino aponta para um sandbox `archetype-sandbox-*`.
3. O pós-processador valida o pai, copia o domínio, as duas árvores de teste e o contrato namespaced, e remove o sandbox.
4. Rode `mvn -q test` no pai.

**O que esperar:** o domínio aparece em `src/main/java/<groupId do pai>/<domínio>`; o contrato em `src/test/resources/contracts/<domínio>/contract.json`; o pai compila e os testes passam; o relatório lista alvos, arquivos, contrato, sandbox, lock, journal e passos manuais.

<a id="prompt-homologacao-manual-geracao-via-opencode-cenario-f-cinco-abortos" name="prompt-homologacao-manual-geracao-via-opencode-cenario-f-cinco-abortos"></a>
#### 2) Cenário F — cinco abortos <a href="#indice">↑ topo</a>

| Aborto | Como provocar | Mensagem esperada |
|---|---|---|
| `MOD-01` | gerar o filho fora de um projeto pai | `ERRO [destino sem pom.xml acima] MOD-01` |
| `MOD-04` | gerar duas vezes o mesmo domínio no pai | `ERRO [<destino do domínio>] MOD-04` |
| `MOD-10` | usar um tipo reservado | `ERRO [maven-root] MOD-10` |
| `MOD-11` | usar um valor fora da lista | `ERRO [<valor>] MOD-11` |
| `MOD-12` | desligar `enable_folder_src_test_java` | `ERRO [enable_folder_src_test_java=false] MOD-12` |

**O que esperar:** o pai fica inalterado em todos os abortos; o sandbox válido é removido e o inválido não é tocado.

<a id="prompt-homologacao-manual-geracao-via-opencode-cenario-g-auditoria-da-trilha-dos-prompts-de-inferencia" name="prompt-homologacao-manual-geracao-via-opencode-cenario-g-auditoria-da-trilha-dos-prompts-de-inferencia"></a>
#### 3) Teste da auditoria da trilha dos prompts de inferência (`relatorio_auditoria_da_trilha_dos_prompts_de_inferencia`) <a href="#indice">↑ topo</a>

**Objetivo:** provar que a auditoria da trilha dos prompts de inferência aparece com `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: true` e não aparece com `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: false`.

**Importante:**
- `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia` é um switch do prompt inicial, não uma flag Maven.
- Não use `-Drelatorio_auditoria_da_trilha_dos_prompts_de_inferencia=true` no comando Maven.
- Valores que ligam: `true`, `on` ou `sim`.
- Valores que mantêm desligado: ausente, `false`, `off`, `nao`, vazio ou valor inválido.
- Com o switch ligado, o agente acrescenta automaticamente `-Dshow_archetype_post_generate_log=true` ao comando Maven.

**3.1. Ligar a auditoria**
- No prompt da seção `PROMPT PARA HOMOLOGAÇÃO MANUAL (Geração via OpenCode)`, troque a linha final do bloco para:
  ```text
  relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: true
  ```
- Execute um ciclo de geração em um novo destino.
- Confira na resposta do agente:
  - linhas `SELO <seal>` durante a leitura dos prompts;
  - tabela única com pré-processamento, processamento e pós-processamento;
  - comando Maven com as flags mascaradas (`-Dnome=***`);
  - código de saída do Maven;
  - log do pós-processamento.
- Confira no disco:
  - existe um único arquivo `~/.eda-archetype/prompt-audit/last-run.txt`;
  - o registro contém linhas `prompt|...`, `processing|...` e `post|...`;
  - o registro é sobrescrito a cada novo ciclo, sem histórico.

**3.2. Conferir com o verificador**
- Execute na raiz do repositório:
  ```powershell
  java target/classes/META-INF/archetype_prompt_audit/PromptAuditVerifier.java `
    --manifest target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv `
    --record "$HOME\.eda-archetype\prompt-audit\last-run.txt"
  ```
- Critério de aprovação:
  - com todos os obrigatórios lidos: `43/43` e `RESULTADO: BATE`;
  - com falta obrigatória: `NAO BATE`, `DECISAO_NECESSARIA` e código de saída `1`.

**3.3. Desligar a auditoria**
- Anote a data ou o hash de `~/.eda-archetype/prompt-audit/last-run.txt`, se o arquivo existir.
- Inicie um novo ciclo com:
  ```text
  relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: false
  ```
  ou omita a linha `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia`.
- Confira:
  - o agente não exibe linhas `SELO <seal>`;
  - o agente não exibe a tabela de auditoria;
  - o agente não executa o verificador como parte do fluxo;
  - o fluxo normal de geração continua funcionando;
  - `last-run.txt` não é criado nem alterado nesse ciclo.
- O arquivo do ciclo anterior pode continuar existindo; desligar o switch não apaga o registro anterior.

**3.4. Testar a sobrescrita**
- Execute um segundo ciclo com `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: true`.
- Confirme que o conteúdo de `last-run.txt` foi substituído pelo novo ciclo, sem histórico.

**3.5. Matriz de ligar/desligar por família**
- Todos os switches desligados: nenhum relatório opcional é exibido; em sucesso, apenas o bloco destacado de confirmação mínima.
- Cada família ligada isoladamente: `relatorio_pre_geracao: true` exibe só a pré-geração; `relatorio_verificacao_pos_geracao: true` exibe só a verificação pós-geração; `relatorio_resultado_da_geracao: true` exibe só o resultado da geração.
- Sub-bloco `false` vencendo macrogrupo `true`: `relatorio_pre_geracao: true` com `relatorio_pre_geracao_propostas_de_flags_descartadas: false` mantém os outros três relatórios de pré-geração e omite as propostas descartadas.
- Auditoria ligada e desligada: `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: true` exibe selos, tabela, verificador e `last-run.txt`; `false` ou ausente mantém o fluxo sem auditoria e sem criar registro.
- Falha de compilação: com qualquer combinação de switches, o comando, a saída relevante e o diagnóstico são exibidos; o bloco de confirmação mínima não aparece.
- `domain-child`: os blocos de verificação do domínio-filho e de detalhes do domínio-filho só aparecem com os switches próprios; no `domain-root`, ficam vazios.

<a id="flags-do-mvn-archetype-generate" name="flags-do-mvn-archetype-generate"></a>
## Flags do mvn archetype:generate 🤖 <a href="#indice">↑ topo</a>

> Referência das flags usadas nos nós Inferência e Geração.

* **NOTA**: as flags se dividem em *de pergunta* (aparecem no prompt interativo do archetype:generate) e *de
  resposta* (vão no archetype.properties do perfil de teste). A flag entity_package_name é **derivada** pelo
  agente e nunca chega ao usuário na command line gerada — mas, como toda `<requiredProperty>`, o
  `archetype:generate` **interativo** ainda a pergunta (com o default `myentity` pré-preenchido); só
  `--batch-mode` ou `-D` explícito a dispensam.

<a id="flags-do-mvn-archetype-generate-onde-cada-efeito-acontece" name="flags-do-mvn-archetype-generate-onde-cada-efeito-acontece"></a>
### Onde cada efeito acontece <a href="#indice">↑ topo</a>

| Camada | Onde age | Flags com efeito nesta camada |
|---|---|---|
| **Velocity** (`filtered="true"`) | conteúdo dos arquivos de `archetype-resources/` | `api_port`, `java_version`, `project_description`, `entity_name`, `entity_package_name`, `custom_entity_attributes_list`, `custom_entity_attribute_imports`, `contract_nested_type_definitions`, `enable_lombok_support`, `enable_folder_src_test_java`, `moduleType`, `enable_binding_external_properties` + `enable_binding_external_properties_validation`, `git_repo_url`, `git_repo_branch` |
| **Pós-processador** (`archetype-post-generate.groovy`) | mantém / exclui / renomeia na árvore gerada | `enable_git_support`, `enable_binding_external_properties*`, `config_file_format`, `enable_folder_src_test_java`, `extra_pom_dependencies`, `entity_contract_file_path`, `contract_enum_definitions`, `contract_nested_type_definitions`, `show_archetype_post_generate_log` |
| **Catálogo** (`archetype-metadata.xml`) | resolve as flags `-D` (CLI > `defaultValue` > prompt) | todas as 29 |

> `enable_lombok_support` é consumida apenas pelo Velocity — não tem fragmento em `archetype_post_generate_variables/` nem snippet. O mesmo vale para `api_port`, `java_version`, `project_description`, `git_repo_url` e `git_repo_branch`; a flag Lombok é a que troca anotações em 3 templates.

<a id="flags-do-mvn-archetype-generate-property-built-in-fora-do-catalogo" name="flags-do-mvn-archetype-generate-property-built-in-fora-do-catalogo"></a>
### 0. Property built-in (fora do catálogo) <a href="#indice">↑ topo</a>

* **`groupId`**
  * Padrão: — (o procedimento passa o package base)
  * Efeito: coordenada Maven do projeto; o procedimento usa o package base resolvido.
  * Sem dependência.

* **`artifactId`**
  * Padrão: — (o procedimento passa o application name)
  * Efeito: nome do projeto, da pasta raiz, do jar e de `spring.application.name`; nunca é o `entity_name`.
  * Sem dependência.

* **`version`**
  * Padrão: `1.0.0-SNAPSHOT` (o procedimento aplica)
  * Efeito: versão do projeto e do jar.
  * Sem dependência.

* **`package`**
  * Padrão: — (o `archetype:generate` exige o valor; não há `<requiredProperty>` correspondente)
  * Efeito: pacote-base de todos os pacotes Java gerados — o archetype **concatena** `entity_package_name` automaticamente (`<package>.<entity_package_name>`).
    * ✅ `-Dpackage=br.com.petshopfeliz` → `package br.com.petshopfeliz.veterinario;`
    * ❌ `-Dpackage=br.com.petshopfeliz.veterinario` → `package br.com.petshopfeliz.veterinario.veterinario;`
  * Sem dependência.

<a id="flags-do-mvn-archetype-generate-projeto" name="flags-do-mvn-archetype-generate-projeto"></a>
### 1. Projeto <a href="#indice">↑ topo</a>

<a id="flags-do-mvn-archetype-generate-projeto-metadados-do-projeto" name="flags-do-mvn-archetype-generate-projeto-metadados-do-projeto"></a>
#### 1.1 Metadados do projeto <a href="#indice">↑ topo</a>

* **`project_description`**
  * Padrão: `This is my Archetype`
  * Efeito: escreve a `<description>` do `pom.xml` e o texto do `README.md`.
  * Sem dependência.

* **`moduleType`**
  * Padrão: `domain-root`
  * Efeito: escolhe o tipo de módulo; `domain-root` publica `<edaModuleType>domain-root</edaModuleType>` no pom e varre o pacote base; `domain-child` segue o fluxo do filho; os quatro tipos reservados abortam com `MOD-10`; valor fora da lista aborta com `MOD-11`.
  * Sem dependência.

* **`show_archetype_post_generate_log`**
  * Padrão: `false`
  * Efeito: quando `true`, imprime no console todo o relatório de deleção/renomeação acumulado no pós-processador.
  * Sem dependência.

<a id="flags-do-mvn-archetype-generate-projeto-ambiente-de-build" name="flags-do-mvn-archetype-generate-projeto-ambiente-de-build"></a>
#### 1.2 Ambiente de build <a href="#indice">↑ topo</a>

* **`java_version`**
  * Padrão: `21` (aceita `17` ou `21`)
  * Efeito: define `<java.version>` no `pom.xml`; o `maven.compiler.release` é derivado pelo parent do Spring Boot.
  * Sem dependência.

<a id="flags-do-mvn-archetype-generate-projeto-idioma-flags-reservadas" name="flags-do-mvn-archetype-generate-projeto-idioma-flags-reservadas"></a>
#### 1.3 Idioma — flags reservadas <a href="#indice">↑ topo</a>

* **`llm_prompt_language`**
  * Padrão: `pt`
  * Efeito: **reservada** — hoje nenhum componente lê a flag; o script externo recebe apenas a descrição e o contrato. Não altera arquivos nem o prompt.
  * Sem dependência.

* **`project_i18n_language`**
  * Padrão: `pt`
  * Efeito: **reservada para i18n futura** — hoje não há resources de i18n no template e a flag não altera o projeto gerado. O `MetadataContractTest` a mantém explicitamente como declarada e não consumida.
  * Sem dependência.

<a id="flags-do-mvn-archetype-generate-projeto-dependencias-externas" name="flags-do-mvn-archetype-generate-projeto-dependencias-externas"></a>
#### 1.4 Dependências externas <a href="#indice">↑ topo</a>

* **`extra_pom_dependencies`**
  * Padrão: `false`
  * Efeito: quando não é `false`, o pós-processador lê o `pom.xml` gerado linha a linha e insere cada `groupId:artifactId:version[:scope]` dentro da primeira tag `<dependencies>` encontrada. Sem `scope` → assume `compile`.
  * Sem dependência.

<a id="flags-do-mvn-archetype-generate-dominio" name="flags-do-mvn-archetype-generate-dominio"></a>
### 2. Domínio <a href="#indice">↑ topo</a>

* **`entity_name`**
  * Padrão: `MyEntity`
  * Efeito: nomeia as **classes** da entidade em `src/main/java/<package>/<entity_package_name>/` — `<entity_name>.java`, `<entity_name>Controller.java`, `<entity_name>Service.java` e `<entity_name>Repository.java`. A **pasta** é `entity_package_name`, **não** `entity_name`. Validação `^[A-Z][a-zA-Z0-9_]+$`.
  * Sem dependência.
  * *Derivação:* o agente (`llm-maven-flags-inference/04-classificacao-e-identidade-do-contrato/02-resolver-nome-da-entidade.md` §2) resolve o nome
    **a partir do contrato** (campo `entityName`/`entity_name`/`entity`) e, na ausência dele,
    aceita a inferência do use-case — `entity_name` e `moduleType` são as flags da *allowlist* de
    inferência (`07/04` §3). O default do catálogo só entra como último recurso:
    quando o use-case **não trouxer nenhum nome** de entidade. Se trouxer mais de um
    candidato, o agente **para e pergunta** — nunca adota `MyEntity` em silêncio.

* **`entity_package_name`**
  * Padrão: `myentity` (literal do catálogo — o default nunca pode ser vazio)
  * Efeito: o archetype **usa o valor verbatim** como pacote (não há `${entity_name,,}` no
    template). Passar `-Dentity_package_name=<entity_name em minúsculas>` é o que faz o
    pacote acompanhar o nome da entidade.
  * *Derivação:* quando o contrato não traz `entity_package_name`, o agente o deriva do nome
    resolvido da entidade (em minúsculas) — fonte `CONTRACT_DERIVED` no relatório de
    proveniência (`04/02` §3).
  * **Depende de:** `entity_name`

* **`enable_custom_entity_attributes`**
  * Padrão: `false`
  * Efeito: habilita a inclusão de campos extras na entidade.
  * Sem dependência.
  * *Derivação:* o agente o **força** a `true` sempre que o contrato traz atributos — sem
    isso o template nem renderiza os campos (`04/03` §4).

* **`custom_entity_attributes_list`**
  * Padrão: `String:name`
  * Efeito: cada par `Tipo:nome` gera um campo na entidade.
  * O `id` é estrutural: o campo e `<entity_name em camelCase>Id` (ex.: `KitchenChef` -> `kitchenChefId`; `PET` -> `petId`). O `id` do contrato corresponde a esse campo técnico e **nao** entra na lista.
  * **Depende de:** `enable_custom_entity_attributes = true`
  * *Derivação:* o agente monta a lista **a partir do contrato**, no formato estrito
    `Tipo:nome,Tipo:nome` (sem espaços, na ordem do contrato). O **tipo é estimado pelo
    valor** do atributo (`Boolean`, `Integer`, `Long`, `Double`, `String`, e `null` → `String`);
    um `type`
    declarado no contrato tem precedência quando é um tipo de `java.lang` **ou um tipo do
    projeto** (fora de `java.lang`). Um tipo do projeto é referenciado pelo nome simples e
    **nomeia o atributo pelo próprio tipo** (`EnderecoCliente` → `enderecoCliente`). Um
    `type` fora dessas duas categorias (ex.: `java.time.Instant`, `List<String>`) é
    rejeitado com **aviso** e o valor volta a ser estimado pelo valor do atributo.
    Um **objeto JSON aninhado** não cai nessa estimativa: ele é derivado como POJO em
    `<package>.<entity_package_name>.nested` (ver `contract_nested_type_definitions`).

* **`custom_entity_attribute_imports`**
  * Padrão: `none`
  * Efeito: lista de FQNs dos **tipos do projeto** referenciados pela entidade — o template
    emite um `import` para cada um (o import do próprio pacote da entidade é omitido).
  * **Depende de:** `enable_custom_entity_attributes = true`
  * *Derivação:* preenchida pelo agente a partir do contrato: cada atributo com `type`
    fora de `java.lang` **e com pacote declarado** contribui com seu FQN.
  * Validação: `none` ou uma lista de FQNs separados por vírgula.

* **`contract_enum_definitions`**
  * Padrão: `none`
  * Efeito: os **enums** que o pós-processador gera no projeto gerado, no formato
    `Tipo:CONSTANTE|CONSTANTE` (vários enums separados por `;`).
  * **Depende de:** `enable_custom_entity_attributes = true`
  * *Derivação:* preenchida pelo agente a partir do contrato. Um enum é reconhecido
    quando: (a) um tipo do projeto tem **valor textual**; (b) um tipo do projeto tem
    `enumValues`/`values` explícitos; ou (c) um campo **sem tipo declarado** tem um
    array não vazio de strings **MAIÚSCULAS** — neste caso o nome do enum vem da chave
    do campo em PascalCase (`status` → `Status`). As constantes vêm de `enumValues`/`values`
    quando declaradas; caso contrário, do próprio valor observado (`"ATIVO"` → `ATIVO`).
    Um `Tipo` sem pacote é gerado no pacote da entidade; um `Tipo` com pacote é gerado no
    próprio pacote; o marcador relativo `nested.Tipo` gera o enum em `<entity_package>.nested`.
    Um arquivo de enum já existente **não é sobrescrito**.
  * Validação: `none` ou uma lista de definições no formato acima.

* **`contract_nested_type_definitions`**
  * Padrão: `none`
  * Efeito: os **POJOs** que o pós-processador gera para os objetos aninhados do contrato,
    no formato `Tipo|Campo:Tipo,Campo:Tipo` (vários separados por `;`), no pacote
    `<package>.<entity_package_name>.nested`.
  * **Depende de:** `enable_custom_entity_attributes = true`
  * *Derivação:* preenchida pelo agente a partir do contrato: cada objeto aninhado vira
    um POJO; a entidade o referencia pelo nome totalmente qualificado e marca o campo com
    `@Transient`. O **agente** só emite a definição de um tipo que aparece em `custom_entity_attributes_list` (`04/01` §1 e `07/07`) — o `generator-02` não faz essa checagem: o gate dele é apenas `contract_nested_type_definitions != none`.
  * Objeto vazio, nome inválido, nenhum campo válido ou profundidade acima de **25 gerações**
    → `String` com aviso. POJO já existente **não é sobrescrito**.
  * Validação: `none` ou uma lista de definições no formato acima.

* **`entity_contract_file_path`**
  * Padrão: `none`
  * Efeito: caminho do arquivo JSON do contrato do módulo — **absoluto** (é o que o agente
    emite, `07/06` §5) **ou relativo** (aceito pelo catálogo e resolvido pelo
    `generator-03` via `resolveExistingFileWalkingUp`). É preenchido pelo
    agente, que grava o contrato com nome determinístico (SHA-256 da forma canônica) em
    `%LOCALAPPDATA%\eda-archetype\contracts\<sha256>.json` (no POSIX: `$XDG_CACHE_HOME` ou
    `~/.cache`) e emite o caminho aqui (`07/06` §2-§5).
    Quando o arquivo existe **E** `enable_folder_src_test_java = true`, o pós-processador
    copia o contrato para `src/test/resources/contracts/contract.json` no projeto gerado —
    o contrato passa a ser a **base do módulo** e a referência dos testes de esquema futuros.
  * Validação: `none` ou um caminho (absoluto ou relativo) para arquivo `.json`.
  * **Depende de:** `enable_folder_src_test_java = true` (a pasta de contratos pertence à
    árvore de testes)

<a id="flags-do-mvn-archetype-generate-servidor-http" name="flags-do-mvn-archetype-generate-servidor-http"></a>
### 3. Servidor HTTP <a href="#indice">↑ topo</a>

* **`api_port`**
  * Padrão: `8080`
  * Efeito: define `server.port` no `application.properties`/`.yml`. Validação `^([1-9][0-9]{3,4})$`.
  * Sem dependência.

<a id="flags-do-mvn-archetype-generate-seguranca" name="flags-do-mvn-archetype-generate-seguranca"></a>
### 4. Segurança <a href="#indice">↑ topo</a>

* Nenhuma flag de segurança é publicada nesta versão.

<a id="flags-do-mvn-archetype-generate-repositorio-git" name="flags-do-mvn-archetype-generate-repositorio-git"></a>
### 5. Repositório Git <a href="#indice">↑ topo</a>

* **`enable_git_support`**
  * Padrão: `false`
  * Efeito: quando `true`, renomeia `git_temp/` → `.git/` e `gitignore` → `.gitignore`. O `git_temp/config` já vem com o remote `origin` e o branch preenchidos por Velocity (ver `git_repo_url` e `git_repo_branch`). Quando `false`, deleta ambos.
  * Sem dependência.

* **`git_repo_url`**
  * Padrão: `https://github.com/your-git-user/your-repo.git`
  * Efeito: **renderizado pelo Velocity** em dois lugares — `url = <url>` na seção `[remote "origin"]` do `.git/config` gerado e o link `Git Repo:` do `README.md` gerado. **Nenhum comando `git` é executado** pelo archetype.
  * **Depende de:** `enable_git_support = true`

* **`git_repo_branch`**
  * Padrão: `master`
  * Efeito: **renderizado pelo Velocity** no `.git/config` gerado — `[branch "<branch>"]` e `merge = refs/heads/<branch>`. **Nenhum comando `git` é executado** pelo archetype.
  * **Depende de:** `enable_git_support = true`

<a id="flags-do-mvn-archetype-generate-produtividade" name="flags-do-mvn-archetype-generate-produtividade"></a>
### 6. Produtividade <a href="#indice">↑ topo</a>

* **`enable_lombok_support`**
  * Padrão: `false`
  * Efeito: injeta `org.projectlombok:lombok` no `pom.xml` e exclui o Lombok do jar executável no `spring-boot-maven-plugin`. Não há `annotationProcessorPaths` explícito.
  * É consumida apenas pelo Velocity (não tem fragmento em `archetype_post_generate_variables/` nem snippet): 3 templates do `archetype-resources/` trocam anotações Lombok por getters/setters explícitos - a entidade, o `pom.xml` e o `README.md` gerado. `api_port`, `java_version`, `project_description`, `git_repo_url` e `git_repo_branch` também são consumidas só pelo Velocity, mas não trocam anotações.
  * Sem dependência.

<a id="flags-do-mvn-archetype-generate-observabilidade" name="flags-do-mvn-archetype-generate-observabilidade"></a>
### 7. Observabilidade <a href="#indice">↑ topo</a>

* Nenhuma flag de observabilidade nesta versão: o módulo gerado usa o logging padrão do Spring Boot.

<a id="flags-do-mvn-archetype-generate-externalizacao-de-propriedades" name="flags-do-mvn-archetype-generate-externalizacao-de-propriedades"></a>
### 8. Externalização de Propriedades <a href="#indice">↑ topo</a>

<a id="flags-do-mvn-archetype-generate-externalizacao-de-propriedades-formato-do-arquivo" name="flags-do-mvn-archetype-generate-externalizacao-de-propriedades-formato-do-arquivo"></a>
#### 8.1 Formato do arquivo <a href="#indice">↑ topo</a>

* **`config_file_format`**
  * Padrão: `1`
  * Efeito: `1` = deleta todos os `.yml` de `src/main/resources/` e `src/test/resources/` recursivamente; `2` = deleta todos os `.properties`. Apenas um formato sobrevive.
  * Sem dependência.

<a id="flags-do-mvn-archetype-generate-externalizacao-de-propriedades-sistema-de-binding" name="flags-do-mvn-archetype-generate-externalizacao-de-propriedades-sistema-de-binding"></a>
#### 8.2 Sistema de binding <a href="#indice">↑ topo</a>

* **`enable_binding_external_properties`**
  * Padrão: `false`
  * Efeito: liga o sistema inteiro. Quando `false` (ou quando nenhum sub-módulo está ligado), deleta `config/properties/`, `list_properties/`, `map_properties/` e os arquivos `application_list.*` / `application_map.*`.
  * Sem dependência.

* **`enable_default_binding_external_properties`**
  * Padrão: `false`
  * Efeito: mantém `ApplicationProperties.java` e `ApplicationPropertiesRecord.java` na pasta `config/properties/`. Quando `false`, ambos são deletados.
  * **Depende de:** `enable_binding_external_properties = true`

* **`enable_list_binding_external_properties`**
  * Padrão: `false`
  * Efeito: mantém a pasta `config/properties/list_properties/` com `ListObjects.java`, `ListProperties.java`, `ListPropertiesImmutable.java`, `ListPropertiesRecord.java` e os resources `application_list.*`.
  * **Depende de:** `enable_binding_external_properties = true`

* **`enable_map_binding_external_properties`**
  * Padrão: `false`
  * Efeito: mantém a pasta `config/properties/map_properties/` com `MapItem.java`, `MapProperties.java`, `MapPropertiesImmutable.java`, `MapPropertiesRecord.java` e os resources `application_map.*`.
  * **Depende de:** `enable_binding_external_properties = true`

* **`binding_external_properties_mutability`**
  * Padrão: `none`
  * Efeito: `immutable` = mantém apenas as variantes imutáveis (record/campos `final` + constructor binding); `mutable` = mantém apenas as variantes mutáveis (bean com setters); `none` = mantém todas as variantes. Age sobre as classes `.java` do main e do test, deletando as que não combinam com a escolha.
  * **Depende de:** `enable_binding_external_properties = true` **E** pelo menos um dos três sub-módulos ligado

* **`enable_binding_external_properties_validation`**
  * Padrão: `false`
  * Efeito: quando `false`, deleta `ApplicationPropertiesValidationTest.java` e `ApplicationPropertiesRecordValidationTest.java` do projeto de testes.
  * Efeito no `pom.xml`: quando `true` (com `enable_binding_external_properties=true`), o template **injeta** `spring-boot-starter-validation`.
  * **Depende de:** `enable_default_binding_external_properties = true`

<a id="flags-do-mvn-archetype-generate-externalizacao-de-propriedades-testes-do-binding" name="flags-do-mvn-archetype-generate-externalizacao-de-propriedades-testes-do-binding"></a>
#### 8.3 Testes do binding <a href="#indice">↑ topo</a>

* **`enable_binding_external_properties_tests`**
  * Padrão: `false`
  * Efeito: quando `false`, deleta `src/test/java/<Entity>/config/properties/` e `src/test/resources/properties/` inteiros.
  * **Depende de:** `enable_folder_src_test_java = true` **E** pelo menos um sub-módulo de binding ligado

<a id="flags-do-mvn-archetype-generate-estrutura-de-testes" name="flags-do-mvn-archetype-generate-estrutura-de-testes"></a>
### 9. Estrutura de testes <a href="#indice">↑ topo</a>

* **`enable_folder_src_test_java`**
  * Padrão: `false`
  * Efeito: quando `false`, deleta `src/test/java/` e `src/test/resources/` inteiros.
    Quando `true`, o `pom.xml` gerado recebe `h2` (scope `runtime`) e
    `spring-boot-starter-test` (scope `test`).
    Sem dependência.
  * **Consequência:** a pasta `src/test/resources/contracts/` — onde o contrato do
    módulo é persistido — **só existe quando esta flag é `true`**. Com a flag `false` não há
    pasta de contratos e o contrato não é persistido.

<a id="flags-do-mvn-archetype-generate-grafo-de-dependencias" name="flags-do-mvn-archetype-generate-grafo-de-dependencias"></a>
### Grafo de dependências <a href="#indice">↑ topo</a>

```text
enable_folder_src_test_java = true
  └─→ enable_binding_external_properties_tests

enable_binding_external_properties = true
  ├─→ enable_default_binding_external_properties = true
  │     └─→ enable_binding_external_properties_validation = true
  ├─→ enable_list_binding_external_properties = true
  ├─→ enable_map_binding_external_properties = true
  └─→ binding_external_properties_mutability (none | immutable | mutable)

enable_git_support = true
  ├─→ git_repo_url
  └─→ git_repo_branch

enable_custom_entity_attributes = true
  ├─→ custom_entity_attributes_list
  ├─→ custom_entity_attribute_imports
  ├─→ contract_enum_definitions
  └─→ contract_nested_type_definitions

entity_name
  └─→ entity_package_name (derivada pelo agente a partir de entity_name)

enable_folder_src_test_java = true
  └─→ entity_contract_file_path (contrato copiado para src/test/resources/contracts/)

moduleType = domain-child
  ├─→ dono: prompts 05/01 a 05/04 (tipo, pai, targetDomainDir, sandbox e verificação)
  ├─→ pai: primeiro pom.xml com <edaModuleType>domain-root</edaModuleType>
  ├─→ targetDomainDir: src/main/java/<groupId do pai>/<dominio>
  ├─→ sandbox: pasta temporária archetype-sandbox-* (nunca o destino final)
```
















<a id="funcionalidades" name="funcionalidades"></a>
## Funcionalidades do Módulo Gerado 🛠️ <a href="#indice">↑ topo</a>

> Isto é sobre o módulo entregue; não é o artefato.

  <a id="funcionalidades-contratos-a-fonte-da-verdade-do-modulo-da-api" name="funcionalidades-contratos-a-fonte-da-verdade-do-modulo-da-api"></a>

### Contratos📜: a 'Fonte da Verdade' do Módulo da API <a href="#indice">↑ topo</a>

  * **1. Raciocínio central**:
    * o contrato nasce do desenho da tela (Design de Front-End) e é a fonte da verdade do módulo da API que alimenta essa tela.
    * a entidade é a classe que representa esse módulo: a expressão programática do contrato.
    * o ciclo é: desenho da tela → contrato → módulo da API → tela.
    * é um ciclo fechado: cada etapa depende da anterior.
    * se a entidade se separar do contrato, o ciclo se rompe.
    * a tela passa a receber dado errado, incompleto ou nenhum dado.
    * por isso a conferência protege o ciclo, e não apenas confere campos.

  ```text
        DESENHO DA TELA 
 (High/Low Definition Prototype)
               │
               │ 1. o Prototipo diz o que a tela/Front-End precisa
               │    um contrato JSON sera a fonte de dados da tela
               ▼
           EXTRACAO 
           CONTRATO   ◄── Contrato extraido a partir da HD/LD prototype
               │          O Contrato e a 'fonte da verdade'(provedor) do módulo
               │
               │ 2. o contrato diz o que o módulo entrega/serve/prove ao Front-End
               ▼
         MÓDULO DA API (Provedor de Dados ao Front-End)
               │
               │ 3. o módulo entrega os dados, obedecendo ao contrato,
               │    Servindo/Provendo ao Front-End(Client) os dados
               ▼
           FRONT-END
            (TELA)
               │
               │ 4. a tela cumpre sua funcao ao USER
               │    consumindo os dados providos pela API(Contrato)
               └──────────────► volta ao desenho: o ciclo recomeça
  ```

  * **2. O que faz**:
    * quando há contrato salvo e a pasta de testes habilitada, a aplicação nasce com um teste automático.
    * a cada execução, ele confere se a entidade continua fiel ao contrato.
    * se alguém mudar um dos dois, o teste falha.
    * a falha aponta o campo, o motivo e o sentido da diferença.

  * **3. Como funciona**:
    * o teste lê o contrato salvo no próprio projeto.
    * depois compara com a entidade, campo por campo.
    * vale nos dois sentidos: nada do contrato pode faltar; nada da entidade pode sobrar.
    * objetos dentro de objetos e listas de valores fixos também entram na conferência.
    * havendo vários problemas, todos aparecem juntos, em ordem previsível.

  * **4. Para quem serve**:
    * para quem usa o módulo gerado: entidade e contrato não se desencontram com o tempo.
    * para quem mantém o archetype: todo módulo novo já sai com a conferência funcionando.
    * para o front-end: os dados que chegam continuam sendo os combinados no desenho.

  * **5. Quando ele existe**:
    * apenas quando a pasta de testes está habilitada e o contrato foi salvo.
    * sem contrato, o teste não é criado.
    * nesse caso, o projeto segue compilando e passando normalmente.

  * **6. Detalhes técnicos**:
    * onde o teste vive, o que cobre e como a entrega é provada: <a href="#21-schema-test-entidade-contrato-gerado-na-aplicacao">Testabilidade → 2.1) SCHEMA TEST ENTIDADE-CONTRATO</a>.
<a id="cronograma-do-projeto" name="cronograma-do-projeto"></a>
## Cronograma do Projeto 🏗️ <a href="#indice">↑ topo</a>

> Roadmap; fora do fluxo.

<a id="cronograma-do-projeto-milestones" name="cronograma-do-projeto-milestones"></a>
### 1) Milestones 📅 <a href="#indice">↑ topo</a>

* CRUD
  - Basic
  - Advanced

* Integration Testes
  - Repo
  - Service
  - Controller

  * DB's for Tests
    - H2
    - TestContainer

* Externalized Configurations
  - App properties
  - Excecoes
  - Mensagens
  - I18N
  - Rotas
    - etc...

* Type Safe 'Externalized Properties/Configuration' Binding
  - Filetypes:
    - .proprerties
    - .yml
  - Types:
    - Simple
    - List
    - Map
  - Mutable / Immutable
  - Validation

* Good Practices
  - Pageable
  - HATEOAS

* DTO
  - Tipos
    - Request
    - Response
    - Entity protection

* Mapper

* Exceptions
  - Global
  - Customizadas
  - Segurança
  - Autenticação

* BeanValidation
  - Exceções
  - Validações Personalizadas
    - Pattern Regex

* Cache

* I18N

* Testes de Contratos
  - Contratos
    - JSON
  - SchemaValidator
    - JSONSchema

* Documentação
- Swagger

* Database
  - DBs:
    - MongoDB
    - MySQL
    - Postgres
  - DDL
    - Hibernate
    - Flyway
  - Persistence
    - Spring Data
    - JDBC
    - JDBC Clients

* Autenticação (Spring Security)
  - JWT:
    - Simples
    - Oauth Server
  - OAuth2
    - GitHub
    - Google
    - Facebook

* DevOps
  - Docker
    - Folder
    - Dockerfiles
    - Docker Secrets
    - Docker-Compose
  - DevSecOps:
    - ![dev-sec-ops.png](assets/dev-sec-ops.png)
  - CI/CD
  - CloudFlare
  - AWS

* Seguranca
  - SAST (Static Application Security Testing)
    - Credentials:
      - GitGuardian:
        - dificil instalacao
        - Freemium
      - GitLeaks:
        - facil instalacao
        - Open-source
        - Depende de regras personalizadas, para credenciais customizidas
  - Proxy Reverso (Nginx)

* Modularidade

* Performance
  - Load Balancer (Nginx)
  - Cache
  - CDN
  - Virtual Threads

* API Proxies  (Internal UI Clients)
  - DB
  - Docker (Portainer)
  - Spring actuator (graphana)
  - Documentacao (swagger)
  - Log Kibana (logstash + Elasticsearch)

<a id="cronograma-do-projeto-task-planning" name="cronograma-do-projeto-task-planning"></a>
### 2) Task Planning 📝️ <a href="#indice">↑ topo</a>

1. DTO
  - Libraries
    - MapStruct (AutoAPI)
    - MyBatis (Guang)
    - ModelMapper
  - Request / Response
  - AbstractDto
    - Public class to facilitate DTO creation (Guang)

2. Lombok
  - AutoAPI
  - Guang

3. Database Versioning
  - FlyWay
  - Liquibase (AutoAPI)

4. Documentation
  - Swagger (AutoAPI + Guang)
  - Montagem Automática de README.md

5. Testing
  - DataBuilder (Guang)
  - CustomUtils (Guang)
    - Convert Java object to JSON string
    - Handle conversion failure with RuntimeException
  - TestController (Guang)
    - Unit testing with:
      - `@Transactional`
      - Mockito
  - Test-Db:
    - H2
    - TestContainer

6. Service
  - Transactional (Guang)
  - Dto-Mapper (Guang)
  - Apache Commons BeanUtils (Guang)
    - Copy properties from object to entity

7. Controller
  - @Validated on DTO (Guang)
    - BeanValidation
  - Pageable (Guang)
  - Dto-Mapper (Guang)

8. Repository
  - JPA Repository (AutoAPI + Guang)
  - CRUD Repository (AutoAPI)
  - JpaSpecificationExecutor (Guang)
  - Transactions (ACID)

9. Entities
  - POJO
  - Records

10. Safety
  - Input:
    - sanitizing/encode (replace)
    - filtering (block)
  - Shield Dtos:
    - BeanValidation REGEX
  - OWASP
  - Sanitização de URL:
    - pré despatcherServlet
    - Header Request

11. Log (futuro - não implementado)

12. Health Check
  - Actuator

13. API Proxies (Internal UI Clients)
  - DBA Client
  - Docker (Portainer)
  - Spring actuator (graphana)
  - Documentacao (swagger)
  - Log Kibana (logstash + Elasticsearch)

14. Type Safe Externalized Properties/Configuration Binding
  - Application.propriedades
  - Mensagens:
    - Gerais
    - Excecoes
  - I18N (Traducoes)
  - Rotas

<a id="cronograma-do-projeto-concluded-tasks" name="cronograma-do-projeto-concluded-tasks"></a>
### 3) Concluded Tasks ✅ <a href="#indice">↑ topo</a>

- [ ] Credentials protection (removida do archetype na v2; retomada junto com Seguranca)
  - [x] Gitleaks / GitGuardian (Alternative Approaches)
    - CONS:
      - GitGuardian:
        - is not free
        - Must be installed locally
      - GitLeaks:
        - dont works 'efficiently' with Custom-Credentials
  - [x] **'Encrypted Folder + Global GitIgnore'** _(Chosen Approach)_
    - [x] Encripted Folder:
      - Win10 BitLocker
      - ALL **Credentials-Files** (any sensitive data) must be storaged on this folder 'individually'
      - The folder will encrypt All its content automatically (files + subfolders)
      - This folder:
        - "IS NOT VERSIONED/COMMITTED" _(MUST be inserted in GitIgnore Global)_
        - 'dont belong' to any project
        - is not inside any project
        - is not inside any folder, from any project
      - Example:
        - <img alt="credentials-flow" height="140" src="assets/credentials-approuch.png" width="364"/>
    - [x] **GitIgnore-Global**:
      - Will detect (excluding for any commit):
      - Global GitIgnore CLI:
        - _Creating_ an "Global GitIgnore" **'NOT CREATED YET'**:
          - _git config --global core.excludesfile C:\your-path\.gitignore_global_
        - _Finding_ an **'ALREADY EXISTING FILE'**:
          - _git config --global core.excludesfile_
        - _GitIgnore-Global_ **'HELP'** can be found, in: 
          - [GitHub - Global GitIgnore Documentation](https://gist.github.com/subfuzion/db7f57fff2fb6998a16c)
      - Example:
        - <img alt="GitIgnore-Global" height="72" src="assets/git-ignore-global.png" width="75"/>

      - Exclusion 'keywords'(fragment-word in begin/middle/end), such as:
          * docker_secret
          * dockersecret
          * secret
          * authorization
          * authentication
          * secret
          * secretkey
          * credential
          * token
          * etc...
    - [x] **_'Protected-properties-folder'_**
      - App Folder for 'sensitive-properties'
      - These 'sensitive-properties' will data from receive "Environment_Variables"
      - These "Environment_Variables" will be extracted from the **'Credentials-Files'**
      - All **'Credentials-Files'** will be stored in a **'Windows Encrypted Folder'**

- [x] Type Safe 'Externalized Properties/Configuration' Binding
  - Types:
    - Constructor Binding (Immutable)
      - Record (native: no setters + canonical constructor + only constants[finals])
        - OBS: Implicit Canonical constructor not allow @ConstructorBinding annotation
      - Class (no setters + canonical constructor + only constants[finals])
        - OBS: All arguments constructor (canonical constructor in Records)
    - JavaBean Binding (Mutable)
      - No arguments constructor (implicit default constructor)
      - Setter mandatory
      - Only Classes (with setters/mutators)
  - **_'Context Scanning'_**:
    - Constructor Binding + JavaBean Binding:
        * EnableConfigurationProperties (define the class to be scanned)
        * _ConfigurationPropertiesScan_ (define the package to be scanned)
    -  JavaBean Binding:
        * Stereotype Annotations: Component or Configuration
  - File Types:
    - Properties
    - YAML
  - Formats:
    - Simple
    - Map
    - List
  - Validation:
    - Spring-Validation
      - jakarta.validation.constraints
    - Externalization of Messages Absence - Explanation:
      - Mensagens de 'falha de validacao' serao hardcoded
      - Pois, servem apenas para 'Log' ou 'debug' da API (Internal Messages)
      - Nao destinando-se ao 'output'(User/Admin Messages) da API
      - Nao sendo entao, objeto de I18N ou Externalizacao

  - [ ] TestDB
    - H2
    - TestContainer

- [ ] CPanel - API Proxies (UI Clients)
  - [ ] Log Kibana (ELK - Elasticsearch + Logstash + Kibana)
  - [ ] Docker (Portainer)
  - [ ] DB (DB-Client)
  - [ ] Documentacao (Swagger)
  - [ ] Spring actuator (Graphana)

<a id="cronograma-do-projeto-next-version" name="cronograma-do-projeto-next-version"></a>
### 4) Next Version 🔮️ <a href="#indice">↑ topo</a>

  - JpaSpecificationExecutor
  - Upload
  - Download
  - Oauth2 (Google + Facebook + Linkedin)
  - Swagger
  - Performance (ECache + Virtual Threads)
  - Multi-Tenant
  - Modularity (Java)
  - "Feature" Generation/Automation
  - "Component" Generation
  - Stripe
  - Document/PDF Visualizer
  - 2FA Authentication
  - Passwordless Authentication
  - UbyKey (OTP)