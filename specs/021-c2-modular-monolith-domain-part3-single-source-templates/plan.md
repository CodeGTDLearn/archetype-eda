# Implementation Plan: Fonte Única dos Modelos entre Shell e Parcial

**Branch**: `021-c2-modular-monolith-domain-part3-single-source-templates` | **Date**: 2026-12-05 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/021-c2-modular-monolith-domain-part3-single-source-templates/spec.md`

**Note**: Este plano foi criado do zero (`STATUS DO ARTEFATO: CRIAÇÃO`). Ele descreve as 7 fases internas da Fase 3 do roadmap. A Fase 4 do roadmap (oráculo de paridade) e as demais fases macro ficam fora deste ciclo. O plano herda as decisões do gen do Specify em [`_gen/speckit-gen-specify.md`](./_gen/speckit-gen-specify.md). A aprovação é do mantenedor único (premissa da spec; a constitution v1.0.0 também assume mantenedor único).

## Summary

A Fase 3 do roadmap elimina as 14 cópias locais dos modelos (templates: textos usados como molde para gerar arquivos) que o parcial (archetype parcial: gerador que acrescenta uma funcionalidade a uma aplicação já existente) mantém hoje. Os 14 modelos passam a ter uma fonte única: a árvore do shell (estrutura inicial comum da aplicação). O build do parcial deriva os 14 modelos da origem do shell, copia 13 byte a byte (comparação exata, caractere por caractere) e transforma somente a entidade (representação de um conceito do negócio que vira cadastro). O leitor do contrato (parte do código gerado que localiza e lê o contrato da funcionalidade) passa a usar a mesma forma de localização do shell e resolve o mesmo recurso.

A abordagem técnica tem sete partes:

1. Uma regra de derivação (contrato de transformação) implementada em um script Groovy de build do parcial.
2. Cópia byte a byte de 13 modelos: controlador, repositório, serviço e os 10 modelos de contrato, incluindo o `ContractJson.java` do shell.
3. Transformação textual da entidade: remoção de dois blocos de autenticação (campos e construtor; métodos de acesso de usuário e senha) e reescrita da condição dos acessórios (regra que decide quando os métodos de acesso são gerados).
4. Validação explícita dos trechos obrigatórios da origem, com falha clara se um deles desaparecer.
5. Integração da derivação no build do parcial (`generate-resources`), antes do empacotamento no JAR.
6. Arnês de teste (harness: programa que monta o ambiente de teste e entrega os arquivos a serem verificados) que lê a fonte derivada, com cache, e mantém o acesso aos recursos próprios do parcial, inclusive o POM mínimo (Project Object Model: arquivo que declara como o projeto é compilado e empacotado).
7. Portão de verificação (gate: checagem automática que bloqueia o avanço quando uma regra falha), guarda de divergência (verificação que falha quando uma cópia ou uma transformação extra aparece), verificação opt-in (modo ativado só quando pedido explicitamente) do artefato instalado e documentação corrente.

O trabalho tem exatamente 7 fases internas. Cada fase é implementável, testável e demonstrável isoladamente. A Fase 1 é a primeira fatia com valor, mas não encerra a feature. A Fase 4 do roadmap não é antecipada. Nenhuma opção nova é criada, nenhum projeto já gerado é migrado e o comportamento do shell não muda. O catálogo do shell permanece com 35 opções (flags: escolhas passadas ao gerador para ligar ou desligar uma capacidade) e 18 conjuntos de arquivos (filesets: grupos de arquivos copiados juntos numa geração); o catálogo do parcial permanece com 9 opções e 2 filesets.

**Atores**:

- **Mantenedor do gerador**: aprova a mudança, escreve e mantém as suítes e a guarda, e revisa o contrato de transformação.
- **Operador**: constrói o shell, constrói o parcial e executa a geração; segue a ordem shell → parcial.
- **Desenvolvedor**: altera os modelos do shell; a derivação leva a mudança ao parcial sem cópia manual.
- **Leitor da documentação**: consulta o README e precisa entender que os 14 modelos vêm de uma única origem.

## Technical Context

**Language/Version**: Java 17 (linguagem de programação usada nos projetos gerados; exemplo: escrever `public class Cliente`) na constitution (documento com os princípios obrigatórios do projeto); JDK 21 (Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: `java` e `javac`) no CI (integração contínua: rotina automática que constrói e testa o projeto a cada mudança; exemplo: GitHub Actions); Maven 3.9.16 (ferramenta de build que compila, testa e empacota; exemplo: `mvn install`); Groovy 4.0.28 (linguagem dos scripts de pós-processamento e da derivação; exemplo: o script que compõe o pós-processador). Modelos em Java, XML (eXtensible Markup Language: formato de texto com marcações para dados; exemplo: o catálogo de opções) e JSON (JavaScript Object Notation: formato de texto para dados estruturados; exemplo: o contrato de uma funcionalidade). Fontes: `.specify/memory/constitution.md`, `pom.xml`, `feature-archetype/pom.xml`, `.github/workflows/ci.yml`.

**Primary Dependencies**: Maven Archetype Plugin 3.4.1 (extensão do Maven que gera projetos a partir de um molde; exemplo: o programa que cria o app); `archetype-packaging` 3.4.1; `xml-maven-plugin` 1.2.1; `groovy-maven-plugin` 2.1.1; Groovy 4.0.28; `groovy-json` 4.0.28 em escopo de teste; JUnit 4.13.2 (biblioteca de testes do gerador); Velocity 2.4.1 em escopo de teste (motor de modelos que substitui variáveis nos arquivos; exemplo: o programa que preenche o nome da entidade). Nenhuma dependência nova de produção: a derivação usa apenas `java.nio.file` do JDK e a biblioteca padrão do Groovy; as versões já fixadas no build raiz e no POM do parcial são reutilizadas. Fontes: `pom.xml`, `feature-archetype/pom.xml`.

**Storage**: sistema de arquivos, POM e JAR (Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato instalável do parcial). O gerador não usa banco de dados; o armazenamento da aplicação gerada não muda nesta feature. Fontes: `feature-archetype/pom.xml`, `spec.md`.

**Testing**: 52 suítes Groovy registradas no runner (programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`), em `src/test/archetype-post-generate/`; 55 arquivos `.groovy` no diretório, incluindo 3 auxiliares (`PartialHarness.groovy`, `PostProcessorHarness.groovy`, `TemplateRenderer.groovy`); 26 cenários fixos (fixtures: combinações de opções usadas nos testes; exemplo: o cenário `entity-contract`) em `src/test/resources/projects/`; JUnit 5 nos projetos gerados. A contagem foi verificada no repositório; o texto de entrada trazia 46 suítes e 48 arquivos, valores desatualizados. A Fase 5 acrescenta 1 suíte de guarda e 1 fixture de entidade esperada, totalizando 53 suítes e 56 arquivos `.groovy`. Comandos de aceite: `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B -f feature-archetype/pom.xml clean install`, `mvn -B test "-Deda.combined=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Fontes: `pom.xml`, `README.md`, `.github/workflows/ci.yml`, `src/test/groovy/run-archetype-post-generate-tests.groovy` e contagem dos diretórios.

**Target Platform**: JAR consumido por agentes de código (programa que lê instruções e executa tarefas; exemplo: o agente que monta a geração) e operadores (pessoa que executa a geração); Windows e POSIX (família de sistemas operacionais parecidos com Unix/Linux); CI em `windows-latest` com JDK 21. Fontes: `.github/workflows/ci.yml`, `README.md`.

**Project Type**: arquétipo Maven (molde que gera projetos; exemplo: o gerador que cria o app) e promptware (conjunto de instruções em texto que um agente lê; exemplo: os comandos do Spec Kit). O repositório tem um módulo Maven único (parte separada do build; exemplo: o módulo raiz que produz o shell) e um projeto Maven separado em `feature-archetype/`, fora do build raiz, sem agregador (descritor de build que agrupa vários módulos; exemplo: um `pom.xml` com `<modules>`). Fontes: `pom.xml`, `feature-archetype/pom.xml`, `README.md`.

**Performance Goals**: a feature não tem meta de desempenho própria. A guarda de regressão (verificação que impede piora de desempenho; exemplo: não passar de 10% do tempo base) de no máximo 10% registrada no plano 018 permanece informativa e não é critério de aceite. A derivação acrescenta um passo de build somente ao parcial; o build do shell não muda. Fontes: `spec.md`, `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`.

**Constraints**: preservar 35 opções e 18 conjuntos no shell; preservar 9 opções e 2 conjuntos no parcial; nenhuma opção nova; não migrar projetos já gerados; somente a Fase 3 do roadmap neste ciclo; não alterar a documentação histórica (registros de ciclos antigos que não devem ser reescritos; exemplo: as specs 001 a 017); confirmar instalação limpa antes de culpar o código; ordem shell → parcial obrigatória; a saída do shell permanece inalterada; a guarda é de fonte e de modelos, não uma comparação byte a byte das saídas geradas. Fontes: `spec.md`, `.specify/memory/constitution.md`.

**Scale/Scope**: 7 fases internas da Fase 3 do roadmap; 14 modelos (4 principais e 10 de contrato); 13 modelos copiados byte a byte e 1 entidade transformada; 35 opções e 18 conjuntos no shell; 9 opções e 2 conjuntos no parcial; 26 cenários fixos; 52 suítes atuais + 1 guarda; 1 pacote de funcionalidade por execução do parcial. Fontes: `spec.md`, `feature-archetype/`, contagem de `src/test/resources/projects` e `src/test/archetype-post-generate`.

**Paradigma**: HÍBRIDO (paradigma que mistura estilos; exemplo: scripts Groovy mais modelos Java). O projeto combina scripts Groovy, modelos Java e modelos de texto; não é um projeto puramente OOP (Object-Oriented Programming: programação orientada a objetos; exemplo: classes com dados e comportamentos). Fontes: `.specify/memory/constitution.md`.

**Sources**: `.specify/memory/constitution.md`; `pom.xml`; `feature-archetype/pom.xml`; `.github/workflows/ci.yml`; `README.md`; `specs/021-c2-modular-monolith-domain-part3-single-source-templates/spec.md`; `specs/021-c2-modular-monolith-domain-part3-single-source-templates/_gen/speckit-gen-specify.md`; `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md`; `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/research.md`; `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`; `src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__.java`; `feature-archetype/src/main/resources/archetype-resources/`; `src/test/archetype-post-generate/PartialHarness.groovy`; `PartialTemplatesTest.groovy`; `PartialModuleDefinitionTest.groovy`; `ReadmeConsistencyTest.groovy`.

## Constitution Check

*GATE: deve passar antes da Etapa 0 de pesquisa. Revalidar depois do desenho da Etapa 1.*

| Princípio | Como o plano se relaciona | Status |
|---|---|---|
| I. Modularidade por Chave de Ativação | A derivação copia os modelos do shell, então todos os ramos `#if` das opções existentes são preservados. A transformação da entidade remove somente os blocos de autenticação que o parcial nunca gerou; ela não cria capacidade nova nem opção nova. O parcial continua com as 9 opções existentes. | ✅ PASS |
| II. Convenção Fixa de Nomenclatura para Artefatos de Extensão | Os 14 modelos derivados mantêm os nomes `__entity_name__*` e `__entity_package_name__`; o script de derivação fica em `src/main/groovy` e não é artefato de extensão. O POM mínimo e o descritor não são renomeados. | ✅ PASS |
| III. Pacote por Funcionalidade no Código Gerado | Os 14 modelos continuam sob `src/main/java/__entity_package_name__/` e `src/test/java/__entity_package_name__/contract/`; a derivação não cria pasta de configuração nem de autenticação. | ✅ PASS |
| IV. Binding Duplo de Configuração Externalizada | A feature não cria nem altera propriedade externalizada; o parcial não toca a configuração compartilhada. As variantes imutável e mutável continuam como estão no shell. | ✅ PASS |
| V. Credenciais Nunca Entram no Repositório | A transformação remove os campos de usuário e senha da entidade do parcial; nenhuma credencial ou segredo é introduzido. O `ContractJson` copiado não contém credenciais. | ✅ PASS |
| VI. Validar Antes de Culpar o Código | O quickstart e o CI exigem instalação limpa do shell e do parcial antes do cenário combinado e da checagem opt-in do JAR instalado. A ordem shell → parcial é preservada. | ✅ PASS |

**Princípios adicionais**: nenhum. O texto de entrada não trouxe princípio extra, então o plano não acrescenta nenhum.

**Reavaliação pós-desenho**: depois de definir `research.md`, `data-model.md`, `contracts/` e `quickstart.md`, os seis princípios continuam atendidos. Não há violação a justificar no Complexity Tracking. A remoção dos blocos de autenticação é uma decisão de escopo do parcial, não uma capacidade opcional nova: o parcial nunca gerou autenticação e continua sem gerá-la. O `ContractJson` do parcial passa a ser idêntico ao do shell e resolve o mesmo recurso; isso não altera o contrato da funcionalidade.

## Project Structure

### Documentation (this feature)

```text
specs/021-c2-modular-monolith-domain-part3-single-source-templates/
├── plan.md              # Este arquivo
├── research.md          # Fase 0: decisões técnicas
├── data-model.md        # Fase 1: entidades, invariantes e transições
├── quickstart.md        # Fase 1: roteiro de validação
├── contracts/
│   ├── derivation-contract.md        # Regra de derivação e transformação da entidade
│   ├── build-and-artifact.md         # Build do parcial, recursos gerados e artefato
│   ├── test-harness-and-gates.md     # Arnês, portões, guarda e verificação opt-in
│   └── documentation-and-catalog.md  # README, termos permitidos e catálogo
├── _gen/
│   ├── speckit-gen-plan.md
│   └── speckit-gen-specify.md
├── checklists/
│   └── requirements.md
└── spec.md
```

`tasks.md` não é criado por este comando; ele pertence ao `/speckit.tasks`.

### Source Code (repository root)

```text
feature-archetype/
├── pom.xml                                           # ATUALIZADO: derivação em generate-resources,
│                                                     #   recurso gerado e exclusões das cópias locais
├── src/main/groovy/
│   ├── PartialFeatureArchetypePostGenerateComposer.groovy   # existente, sem mudança
│   └── DeriveSharedTemplates.groovy                  # NOVO: regra de derivação dos 14 modelos
└── src/main/resources/
    ├── META-INF/                                     # existente, sem mudança
    └── archetype-resources/
        ├── pom.xml                                   # mantido: POM mínimo do parcial
        ├── src/main/java/__entity_package_name__/
        │   ├── __entity_name__.java                  # REMOVIDO na Fase 5 (vem da derivação)
        │   ├── __entity_name__Controller.java        # REMOVIDO na Fase 5 (vem da derivação)
        │   ├── __entity_name__Repository.java        # REMOVIDO na Fase 5 (vem da derivação)
        │   └── __entity_name__Service.java           # REMOVIDO na Fase 5 (vem da derivação)
        └── src/test/java/__entity_package_name__/contract/
            ├── ContractAttributes.java               # REMOVIDO na Fase 5 (vem da derivação)
            ├── ContractJson.java                     # REMOVIDO na Fase 5 (vem da derivação)
            ├── ContractKeyDiscardTest.java           # REMOVIDO na Fase 5 (vem da derivação)
            ├── ContractKeyNormalizationTest.java     # REMOVIDO na Fase 5 (vem da derivação)
            ├── ContractKeys.java                     # REMOVIDO na Fase 5 (vem da derivação)
            ├── ContractNames.java                    # REMOVIDO na Fase 5 (vem da derivação)
            ├── ContractNavigation.java               # REMOVIDO na Fase 5 (vem da derivação)
            ├── EntityFields.java                     # REMOVIDO na Fase 5 (vem da derivação)
            ├── MalformedContractTest.java            # REMOVIDO na Fase 5 (vem da derivação)
            └── TechnicalIdMappingTest.java           # REMOVIDO na Fase 5 (vem da derivação)

src/main/resources/archetype-resources/               # origem única; NÃO muda nesta feature
└── src/main/java/__entity_package_name__/
    └── __entity_name__.java                          # base da transformação

src/test/archetype-post-generate/
├── PartialHarness.groovy                             # ATUALIZADO: derivedRoot, derivedTemplate,
│                                                     #   partialResource e cache
├── PartialTemplatesTest.groovy                       # ATUALIZADO: portão lê a fonte derivada
├── PartialModuleDefinitionTest.groovy                # ATUALIZADO: identidade dos 14 modelos
├── PartialSingleSourceGuardTest.groovy               # NOVO: guarda de cópias e divergência
└── ...                                               # demais suítes existentes, sem mudança

src/test/groovy/run-archetype-post-generate-tests.groovy   # ATUALIZADO: registra a guarda

src/test/resources/partial/single-source/
└── entity-expected.java                              # NOVO: entidade esperada (golden)

README.md                                             # ATUALIZADO: seção Archetype Parcial
.github/workflows/ci.yml                              # sem mudança: a ordem já é shell → parcial
```

**Structure Decision**: o repositório continua com um módulo Maven único no `pom.xml` raiz. O parcial continua como projeto Maven separado em `feature-archetype/`, com `pom.xml` próprio e sem `<parent>`. A derivação é um passo de build do parcial, em `generate-resources`, e escreve em `target/generated-resources/archetype-resources/`; esse diretório é adicionado como recurso e copiado para `target/classes/archetype-resources/`, que é o que o empacotador do arquétipo leva ao JAR. As 14 cópias locais ficam excluídas do recurso de origem na Fase 2 e são removidas na Fase 5. As verificações ficam no módulo raiz, que já tem o runner e o classpath de teste; o módulo parcial não declara dependência de teste. A origem única é a árvore `src/main/resources/archetype-resources/` do shell. O README e as suítes correntes são atualizados; documentos históricos, artefatos do mapa do projeto e a saída do shell não são tocados.

## Complexity Tracking

> **Preenchido apenas se o Constitution Check tiver violações a justificar.**

Nenhuma violação de princípio foi identificada. A tabela de justificativa de complexidade não se aplica. A derivação é uma consequência direta da fonte única e da eliminação de cópias; ela não introduz opção, dependência de produção ou mudança de comportamento.

## Faseamento

FASEAMENTO: DETECTADO (7 fases, via plano (tabela))

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Contrato de Transformação da Entidade | US1 | P1 | — | Derivação em diretório temporário; 14 modelos; 13 byte a byte idênticos; entidade normalizada |
| Fase 2 | Build do Parcial Consome a Fonte | US2 | P2 | Fase 1 | Build limpo do parcial; artefato com 14 modelos; inspeção do leitor do contrato |
| Fase 3 | Harness Lê a Fonte Sincronizada | US3 | P3 | Fase 2 | Chamada do arnês para a entidade e o leitor do contrato; POM mínimo acessível |
| Fase 4 | Template Gate do Parcial | US4 | P4 | Fase 3 | Execução do portão; 14 modelos da fonte derivada; verificações de comportamento preservadas |
| Fase 5 | Remoção das Cópias e Guarda de Divergência | US5 | P5 | Fase 4 | Guarda antes e depois da remoção; verificação opt-in do artefato instalado |
| Fase 6 | Liberação da Documentação no Teste | US6 | P6 | Fase 5 | Teste de consistência do README; inserção de termos proibidos |
| Fase 7 | Documentação da Fonte Única | US7 | P7 | Fase 6 | Leitura da seção Archetype Parcial; teste de consistência |

Regras do faseamento:

- A ordem é obrigatória: Fase 1 → Fase 7.
- Cada fase é implementável, testável e demonstrável isoladamente.
- Nenhuma fase antecipa o escopo de uma fase futura.
- Nenhuma fase é renumerada, agrupada ou subdividida.
- O vínculo Fase ↔ User Story ↔ Prioridade é fixo: Fase 1 ↔ US1 ↔ P1, e assim por diante até Fase 7 ↔ US7 ↔ P7.
- A Fase 1 é a primeira fatia demonstrável, mas não encerra a feature e não é tratada como MVP (Minimum Viable Product: menor versão que entrega valor).
- As 7 fases são etapas internas da Fase 3 do roadmap; a Fase 4 do roadmap e as demais fases macro ficam fora.
- As dependências da tabela são obrigatórias; a coluna `Depende de` não pode voltar para `—` nas Fases 2 a 7.
- A coluna `Testes` é o mínimo de cada fase; o aceite completo está na seção `Aceite` de cada fase.

## Fase 1 — Contrato de Transformação da Entidade

**Objetivo**: definir a regra fixa que deriva os 14 modelos da origem do shell e transforma somente a entidade, removendo os trechos de autenticação e ajustando a condição dos acessórios.

**Depende de**: `—` (pré-condição de produto: Fases 1 e 2 do roadmap entregues; a árvore do shell disponível).

**Fronteiras técnicas**:

- A regra é textual e determinística; ela não renderiza Velocity e não depende de opção.
- A regra copia 13 modelos byte a byte e transforma somente `__entity_name__.java`.
- O `ContractJson.java` é copiado do shell e fica idêntico; o parcial passa a usar a forma absoluta derivada do próprio pacote.
- A regra valida os trechos obrigatórios antes de transformar; se um trecho desaparecer, ela falha com mensagem clara.
- A regra não escreve na árvore do shell; a saída é um diretório separado.
- A regra não cria opção, não migra projeto gerado e não altera o comportamento do shell.

**Entregáveis**:

- `feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy` com:
  - a lista fechada dos 14 caminhos relativos;
  - a função `derive(File shellRoot, File outputRoot)`;
  - a entrada de build, que usa `project.basedir` quando o plugin a expõe;
  - as propriedades `eda.shell.archetype.resources` e `eda.partial.derived.resources`, com padrões seguros;
  - a validação dos marcadores e as mensagens de falha.
- A demonstração em diretório temporário, sem tocar no repositório.
- O registro da regra nos contratos: [contracts/derivation-contract.md](./contracts/derivation-contract.md).

**Passos técnicos**:

1. Criar o script com a resolução do módulo parcial semelhante à do compositor: usar `project.basedir` quando existir; senão, procurar `feature-archetype/` a partir do diretório atual.
2. Resolver a origem do shell: `${eda.shell.archetype.resources}` quando informada; senão `<módulo>/../src/main/resources/archetype-resources`.
3. Resolver a saída: `${eda.partial.derived.resources}` quando informada; senão `<módulo>/target/generated-resources`.
4. Declarar os 14 caminhos relativos e os marcadores como constantes acessíveis à função `derive` (por exemplo, `static final` ou `@Field`), não como variável local do script:
   - principais: `src/main/java/__entity_package_name__/__entity_name__.java`, `__entity_name__Controller.java`, `__entity_name__Repository.java`, `__entity_name__Service.java`;
   - contrato: os 10 arquivos `Contract*.java`, `EntityFields.java`, `MalformedContractTest.java` e `TechnicalIdMappingTest.java` em `src/test/java/__entity_package_name__/contract/`.
5. Validar que a origem do shell existe e que os 14 arquivos existem; falhar com regra, caminho e ação se a origem ou um arquivo faltar (ordem shell → parcial).
6. Validar os marcadores da entidade, cada um exatamente uma vez:
   - a linha `#if(${enable_lombok_support} == "false" && ${enable_custom_entity_attributes} == "true")`;
   - o início do bloco de campos e construtor de autenticação `#if(${enable_custom_entity_attributes} == "false")`;
   - o comentário `## uses de standard attributes / accessors + mutators: id, username and password`;
   - o `#end` final do bloco de acessórios padrão.
7. Limpar a saída antes de escrever; copiar os 13 modelos com `Files.copy(..., REPLACE_EXISTING)` para preservar os bytes.
8. Transformar a entidade:
   - trocar a condição inicial dos acessórios do identificador para `#if(${enable_lombok_support} == "false")`;
   - remover o bloco de campos e construtor de autenticação;
   - remover os métodos de acesso de usuário e senha do bloco final de acessórios padrão, preservando o método de acesso do identificador; manter o `#end` do bloco;
   - garantir que o arquivo termina com exatamente uma quebra de linha CRLF, a convenção do parcial.
9. Escrever os 14 arquivos sob `<saída>/archetype-resources/...`; não escrever o POM mínimo, que continua sendo recurso próprio do parcial.
10. Reportar no log: 14 escritos, 13 copiados, 1 transformado. Em falha, lançar exceção com a regra, o caminho e a ação.
11. Demonstrar em diretório temporário e comparar:
    - 13 modelos iguais ao shell;
    - entidade igual à entidade atual do parcial (prova de regressão);
    - `ContractJson.java` igual ao shell.

**Dados e contratos**:

- [data-model.md](./data-model.md): `SharedModel`, `DerivationContract` e `DerivedEntity`.
- [contracts/derivation-contract.md](./contracts/derivation-contract.md): seções 1 a 5.
- [quickstart.md](./quickstart.md): cenário 1.

**Aceite**:

- Uma execução da derivação produz os 14 arquivos.
- 13 arquivos são byte a byte idênticos à origem do shell.
- A entidade derivada não contém `username`, `password`, o construtor de três argumentos nem os acessórios de usuário e senha; preserva o método de acesso do identificador.
- A condição dos acessórios do identificador é `#if(${enable_lombok_support} == "false")`.
- A entidade derivada é byte a byte idêntica à entidade atual do parcial, incluindo a quebra de linha final CRLF.
- O `ContractJson.java` derivado é byte a byte idêntico ao do shell e contém a forma `ContractJson.class.getPackageName().replace('.', '/')`.
- Remover ou alterar um trecho obrigatório faz a derivação falhar com mensagem clara.
- A origem do shell ausente ou a ordem shell → parcial invertida faz a derivação falhar com mensagem clara.
- A saída do shell permanece inalterada; nenhum arquivo é escrito sob `src/main/resources/archetype-resources/` do shell.
- 0 cópias manuais são criadas.

**Validação**:

- Executar a derivação em um diretório temporário.
- Comparar os 13 modelos não-entity com a origem do shell.
- Comparar a entidade derivada com a entidade atual do parcial (prova de regressão).
- Comparar o `ContractJson.java` derivado com o do shell.
- Conferir a contagem: 14 principais + contrato; 4 principais; 10 de contrato.
- Conferir a quebra de linha final da entidade com uma leitura de bytes.
- Provar a falha removendo um marcador em uma cópia temporária da entidade.
- Provar a falha com origem do shell inexistente e com a ordem shell → parcial invertida.

**Riscos**:

- Mudança futura na entidade do shell remover um marcador: mitigada pela validação exata e pela mensagem clara.
- Normalização acidental de quebra de linha nos 13 copiados: mitigada pela cópia byte a byte.
- Transformação que muda o comportamento: mitigada pela comparação com a entidade atual do parcial.
- A origem do shell não estar disponível: mitigada pela falha clara e pela ordem shell → parcial no quickstart.

## Fase 2 — Build do Parcial Consome a Fonte

**Objetivo**: fazer o build do parcial executar a derivação antes do empacotamento e incluir os 14 modelos derivados no artefato, sem depender das cópias locais.

**Depende de**: Fase 1.

**Fronteiras técnicas**:

- A derivação roda em `generate-resources`, antes da cópia de recursos e do empacotamento.
- O diretório gerado é adicionado como recurso; o POM mínimo continua vindo da árvore do parcial.
- Na Fase 2, as 14 cópias locais ainda existem na árvore, mas ficam excluídas do recurso de origem para não competir com a derivação. A remoção física é da Fase 5.
- Nenhuma dependência nova de produção; o script usa o JDK e o Groovy já presentes.
- O build do shell não muda.

**Entregáveis**:

- `feature-archetype/pom.xml` com:
  - a execução `derive-shared-templates` do `groovy-maven-plugin` em `generate-resources`;
  - o diretório `${project.build.directory}/generated-resources` como recurso;
  - as exclusões dos 14 caminhos locais no recurso `src/main/resources`;
  - a ordem dos recursos que deixa o POM mínimo na origem e os modelos no diretório gerado.
- O artefato do parcial com 14 modelos derivados, POM mínimo, descritor e pós-processador.
- A verificação de build que conta 14 modelos e confere a forma do `ContractJson`.

**Passos técnicos**:

1. Adicionar a execução do `groovy-maven-plugin` em `generate-resources`, apontando para `src/main/groovy/DeriveSharedTemplates.groovy`.
2. Passar as propriedades `eda.shell.archetype.resources` e `eda.partial.derived.resources` quando necessário; os padrões cobrem a execução normal a partir da raiz ou de `feature-archetype/`.
3. Adicionar o recurso `${project.build.directory}/generated-resources` depois do recurso `src/main/resources`.
4. Excluir do recurso `src/main/resources` os 14 caminhos de modelo, para o artefato usar somente a derivação.
5. Manter `src/main/resources/archetype-resources/pom.xml` e `src/main/resources/META-INF/` sem exclusão.
6. Rodar `mvn -B -f feature-archetype/pom.xml clean install`.
7. Inspecionar `target/classes/archetype-resources/` e o JAR:
   - 14 arquivos `.java`;
   - 4 principais e 10 de contrato;
   - 1 `pom.xml` mínimo;
   - nenhum modelo duplicado;
   - nenhuma pasta `api` ou `config`.
8. Conferir o `ContractJson.java` do artefato com a forma do shell.
9. Conferir que o build do shell (`mvn -B clean install "-Darchetype.test.skip=true"`) continua verde e não usa a derivação.

**Dados e contratos**:

- [data-model.md](./data-model.md): `PartialArtifact` e `ContractReader`.
- [contracts/build-and-artifact.md](./contracts/build-and-artifact.md): seções 1 a 4.
- [quickstart.md](./quickstart.md): cenário 2.

**Aceite**:

- O build limpo do parcial passa.
- O artefato contém 14 modelos derivados.
- O artefato contém o POM mínimo e o descritor do parcial.
- O artefato não depende das 14 cópias locais.
- O `ContractJson.java` do artefato usa a forma do shell.
- A entidade do artefato não contém usuário e senha.
- O shell continua com 35 opções e 18 conjuntos, e o parcial com 9 opções e 2 conjuntos.
- 0 opções novas; 0 dependências novas de produção.

**Validação**:

- `mvn -B -f feature-archetype/pom.xml clean install`
- `jar tf` ou equivalente para listar o conteúdo do JAR; contar 14 `.java`.
- Conferir o `ContractJson.java` extraído do JAR.
- Conferir que a execução do shell não produz os arquivos derivados.
- Executar o cenário combinado somente depois de instalar o shell e o parcial.

**Riscos**:

- O diretório de recursos gerado não ser copiado antes do empacotamento: mitigado pela fase `generate-resources` e pela inspeção do JAR.
- Duplicação entre a cópia local e a derivada: mitigada pelas exclusões e pela contagem de 14.
- `target/` antigo mascarar o resultado: mitigado por `clean` e pela limpeza da saída da derivação.
- Execução a partir de outro diretório: mitigada pela resolução do módulo e pelas propriedades de caminho.

## Fase 3 — Harness Lê a Fonte Sincronizada

**Objetivo**: fazer o arnês de teste ler os 14 modelos derivados, com cache, e manter o acesso aos recursos próprios do parcial, inclusive o POM mínimo.

**Depende de**: Fase 2.

**Fronteiras técnicas**:

- O arnês ganha uma visão derivada; os portões só mudam para ela na Fase 4.
- A visão derivada é produzida pela mesma regra da Fase 1, não por uma cópia do `target/`.
- O acesso aos recursos próprios do parcial continua separado.
- As suítes existentes continuam verdes nesta fase.

**Entregáveis**:

- `PartialHarness` com:
  - `derivedRoot()`: raiz derivada em cache, criada uma vez por instância;
  - `derivedTemplate(relative)`: arquivo da raiz derivada;
  - `partialResource(relative)`: arquivo da raiz de recursos do parcial;
  - `template(relative)`: compatibilidade com as suítes que ainda leem a origem, até a Fase 4.
- A demonstração de que:
  - `derivedTemplate` devolve a entidade transformada;
  - `derivedTemplate` devolve o `ContractJson` na forma do shell;
  - `partialResource("pom.xml")` devolve o POM mínimo.
- O comentário de abertura do arnês atualizado.

**Passos técnicos**:

1. Adicionar ao `PartialHarness` um campo de cache para a raiz derivada.
2. Implementar `derivedRoot()`:
   - criar um diretório temporário;
   - avaliar o script `DeriveSharedTemplates.groovy` com a origem do shell e a saída temporária;
   - guardar o resultado;
   - marcar o diretório para remoção no fim da JVM.
3. Implementar `derivedTemplate(String relative)` como `new File(derivedRoot(), relative)`.
4. Implementar `partialResource(String relative)` como `new File(TEMPLATES, relative)`.
5. Manter `template(String relative)` como leitura da origem nesta fase, para não quebrar as asserções antigas antes da Fase 4.
6. Atualizar o comentário do arnês: ele monta a visão derivada sem exigir o build do módulo.
7. Demonstrar a chamada do arnês para a entidade, o leitor do contrato e o POM mínimo.
8. Rodar `mvn -B clean test` e confirmar que as 52 suítes continuam verdes.

**Dados e contratos**:

- [data-model.md](./data-model.md): `TestHarnessView`.
- [contracts/test-harness-and-gates.md](./contracts/test-harness-and-gates.md): seções 1 e 2.
- [quickstart.md](./quickstart.md): cenário 3.

**Aceite**:

- O arnês devolve a entidade transformada.
- O arnês devolve o `ContractJson` na forma do shell.
- O POM mínimo continua acessível.
- O arnês não lê as cópias locais pela visão derivada.
- A derivação é executada uma vez por instância do arnês (cache).
- Nenhum teste existente quebra nesta fase.
- 0 leitura de cópias locais pela visão derivada.

**Validação**:

- Chamar `derivedTemplate` para a entidade e o leitor do contrato.
- Chamar `partialResource("pom.xml")`.
- Conferir que a entidade derivada não contém usuário e senha.
- Rodar a suíte completa.
- Conferir que o diretório temporário é removido no fim da JVM.

**Riscos**:

- A derivação ser repetida a cada chamada: mitigada pelo cache.
- O diretório temporário vazar: mitigado pela remoção no fim da JVM.
- O arnês depender do `target/` do build: mitigado pela execução da mesma regra a partir da origem.
- A mudança do arnês quebrar suítes antigas: mitigada por manter `template()` na origem até a Fase 4.

## Fase 4 — Template Gate do Parcial

**Objetivo**: atualizar o portão de verificação dos modelos do parcial para ler os 14 modelos da fonte derivada e afirmar a unificação do leitor do contrato, sem enfraquecer as verificações de comportamento.

**Depende de**: Fase 3.

**Fronteiras técnicas**:

- O portão lê a fonte derivada; ele não lê as cópias locais.
- As verificações de comportamento (Lombok ligado e desligado, atributos customizados ligados e desligados, tipos aninhados, enums, ausência de autenticação e de configuração, método de acesso do identificador) permanecem.
- O portão de definição deixa de afirmar a "diferença controlada" do `ContractJson` e passa a afirmar a identidade com o shell.
- Nenhuma verificação é removida para acomodar a mudança.

**Entregáveis**:

- `PartialTemplatesTest.groovy` atualizado:
  - usa `h.derivedTemplate` para os 4 modelos principais e os 10 de contrato;
  - afirma que o `ContractJson` usa a forma do shell;
  - afirma que a entidade não tem usuário e senha e usa a condição do parcial;
  - afirma que o método de acesso do identificador permanece com atributos customizados desligados;
  - mantém as verificações de comportamento.
- `PartialModuleDefinitionTest.groovy` atualizado:
  - usa `h.derivedTemplate` para os 14 modelos e `h.partialResource("pom.xml")` para o POM mínimo;
  - afirma 10 modelos de contrato idênticos ao shell, incluindo o `ContractJson`;
  - afirma 3 modelos principais idênticos e 1 entidade transformada;
  - mantém 9/2, 35/18, ausência de caminho antigo e ausência de opção fora das 9;
  - mantém a verificação opt-in do JAR e acrescenta a entidade normalizada e o `ContractJson` na forma do shell.
- O comentário de abertura dos dois portões atualizado.

**Passos técnicos**:

1. Em `PartialTemplatesTest`, trocar o resolvedor de template para `h.derivedTemplate`.
2. Atualizar a asserção do `ContractJson` para a forma `ContractJson.class.getPackageName().replace('.', '/')`.
3. Acrescentar verificações:
   - ausência de `username` e `password` na entidade derivada;
   - presença da condição `#if(${enable_lombok_support} == "false")`;
   - presença do método de acesso do identificador com atributos customizados desligados;
   - `ContractJson` byte a byte idêntico ao shell;
   - entidade derivada byte a byte idêntica ao golden da Fase 5 (ou à entidade atual do parcial, até o golden existir).
4. Em `PartialModuleDefinitionTest`, trocar `h.template` por `h.derivedTemplate` para os 14 modelos.
5. Trocar as asserções 3.2 a 3.5 pela matriz nova:
   - 10 de contrato idênticos ao shell;
   - 3 principais idênticos ao shell;
   - 1 entidade transformada;
   - 13 de 14 idênticos ao shell.
6. Atualizar a verificação opt-in:
   - 14 modelos no JAR;
   - entidade sem usuário e senha;
   - `ContractJson` na forma do shell.
7. Contar as verificações antes e depois; a contagem não pode diminuir nas verificações de comportamento.
8. Rodar `mvn -B clean test` e revisar o diff dos dois portões.

**Dados e contratos**:

- [data-model.md](./data-model.md): `ModelGate` e `SharedModel`.
- [contracts/test-harness-and-gates.md](./contracts/test-harness-and-gates.md): seções 3 e 4.
- [quickstart.md](./quickstart.md): cenário 4.

**Aceite**:

- O portão lê os 14 modelos da fonte derivada e passa.
- O `ContractJson` é afirmado na forma do shell.
- A entidade derivada não tem usuário e senha e usa a condição do parcial.
- O método de acesso do identificador permanece com atributos customizados desligados.
- As verificações de comportamento continuam ativas e com a mesma semântica.
- O portão de definição passa com a matriz nova (13 idênticos, 1 transformado).
- Nenhum teste lê as cópias locais.
- Nenhuma verificação é removida para acomodar a mudança.
- A verificação opt-in do JAR continua passando.

**Validação**:

- `mvn -B clean test`
- Conferir a contagem de verificações dos dois portões antes/depois.
- Conferir que a entidade e o `ContractJson` vêm da raiz derivada.
- Executar a verificação opt-in depois de instalar o parcial.

**Riscos**:

- Remover uma verificação de comportamento sem perceber: mitigada pela contagem e pela revisão do diff.
- A raiz derivada não estar disponível: mitigada pelo cache e pela falha clara.
- O golden divergir da entidade atual: mitigado pela prova de regressão da Fase 1.
- O portão de definição continuar lendo a origem: mitigado pela troca explícita para `derivedTemplate`.

## Fase 5 — Remoção das Cópias e Guarda de Divergência

**Objetivo**: remover os 14 modelos locais do parcial e instalar uma guarda que falha se uma cópia voltar ou se a transformação divergir.

**Depende de**: Fase 4.

**Fronteiras técnicas**:

- Somente os 14 modelos são removidos; o POM mínimo permanece.
- A guarda verifica a árvore de origem do parcial e a saída derivada.
- A guarda falha na árvore anterior à remoção e passa na árvore final.
- A guarda falha se uma cópia voltar, se um dos 13 divergir ou se uma transformação extra aparecer.
- A verificação opt-in do artefato instalado continua encontrando 14 modelos.
- Os diretórios vazios são removidos.

**Entregáveis**:

- Remoção dos 14 arquivos em `feature-archetype/src/main/resources/archetype-resources/...`.
- Remoção das exclusões que apontavam para os 14 arquivos no `feature-archetype/pom.xml`.
- `src/test/archetype-post-generate/PartialSingleSourceGuardTest.groovy` com:
  - 0 cópias na árvore do parcial;
  - 14 modelos derivados;
  - 13 byte a byte idênticos ao shell;
  - entidade igual ao golden;
  - `ContractJson` igual ao shell;
  - detecção sintética de cópia, divergência e transformação extra;
  - prova de falha na árvore anterior e de sucesso na árvore final.
- `src/test/resources/partial/single-source/entity-expected.java`: entidade esperada (golden).
- Registro da guarda em `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- Atualização de qualquer suíte que ainda leia a origem (nenhuma deve sobrar depois da Fase 4).
- A árvore alternativa `-Deda.single.source.tree=<path>` é aceita pela guarda; o padrão é `feature-archetype/src/main/resources/archetype-resources/`.

**Passos técnicos**:

1. Criar o golden a partir da entidade derivada da Fase 1; revisar que ele não tem usuário, senha, construtor de três argumentos nem acessórios de usuário e senha, e que termina com CRLF.
2. Criar a guarda com uma função `violations(File partialSource, File shellRoot, File derivedRoot)`.
3. Verificar a árvore real:
   - 0 dos 14 caminhos existem em `feature-archetype/src/main/resources/archetype-resources`;
   - 14 arquivos na saída derivada;
   - 13 iguais ao shell;
   - entidade igual ao golden;
   - `ContractJson` igual ao shell.
4. Criar árvores sintéticas em diretório temporário:
   - uma com uma cópia local recolocada: a guarda deve falhar;
   - uma com uma transformação extra na entidade: a guarda deve falhar;
   - uma com um dos 13 modelos divergente: a guarda deve falhar;
   - uma com um marcador obrigatório removido: a derivação deve falhar.
5. Provar o "antes e depois":
   - montar uma cópia temporária da árvore anterior à remoção (os 14 arquivos) e rodar a guarda: ela falha por encontrar as cópias;
   - rodar a guarda na árvore final: ela passa.
6. Remover os 14 arquivos e os diretórios vazios; manter o `pom.xml` mínimo.
7. Remover as exclusões do POM que apontavam para os 14 arquivos.
8. Registrar a guarda no runner.
9. Rodar:
   - `mvn -B clean test`;
   - `mvn -B -f feature-archetype/pom.xml clean install`;
   - `mvn -B test "-Deda.verify.installed.jar=true"`.

**Dados e contratos**:

- [data-model.md](./data-model.md): `DivergenceGuard` e `PartialArtifact`.
- [contracts/test-harness-and-gates.md](./contracts/test-harness-and-gates.md): seções 5 e 6.
- [contracts/build-and-artifact.md](./contracts/build-and-artifact.md): seção 4.
- [quickstart.md](./quickstart.md): cenário 5.

**Aceite**:

- A pasta de modelos do parcial contém somente o POM mínimo.
- O build ainda empacota 14 modelos derivados.
- A guarda detecta as cópias na árvore anterior e passa na árvore final.
- Uma cópia recolocada, um modelo divergente ou uma transformação extra fazem a guarda falhar.
- A verificação opt-in do artefato instalado encontra 14 modelos.
- 0 diretórios vazios sobrando.
- A suíte completa fica verde; a saída do shell permanece inalterada.

**Validação**:

- `mvn -B clean test`
- `mvn -B -f feature-archetype/pom.xml clean install`
- `mvn -B test "-Deda.verify.installed.jar=true"`
- Conferir a árvore do parcial: `pom.xml` e mais nenhum `.java` em `archetype-resources`.
- Conferir a árvore derivada: 14 `.java`.
- Conferir a árvore sintética com cópia: a guarda falha.

**Riscos**:

- Remover um arquivo ainda referenciado: mitigado pela Fase 4, que troca os portões para a fonte derivada, e por uma varredura global.
- O golden divergir da entidade: mitigado pela prova de regressão da Fase 1 e pela revisão do golden.
- A guarda ficar acoplada à implementação: mitigada pelo golden e por verificações independentes.
- `target/` antigo mascarar o resultado: mitigado por `clean`.

## Fase 6 — Liberação da Documentação no Teste

**Objetivo**: permitir que a documentação da fonte única seja publicada, mantendo proibida a antecipação da Fase 4 do roadmap e do oráculo de paridade.

**Depende de**: Fase 5.

**Fronteiras técnicas**:

- Somente o teste de consistência do README muda; o README em si ainda não ganha a seção da Fase 3.
- O termo "fonte única de modelos" passa a ser permitido.
- "Fase 4" (Fase 4 do roadmap) e "oráculo de paridade" continuam proibidos; a spec só autoriza o termo "fonte única de modelos", e o README documenta o mecanismo sem o rótulo da fase do roadmap.
- As demais verificações do README (9 opções, 2 filesets, contrato por funcionalidade, merge do POM, caminho antigo e contagem de verificações) permanecem.

**Entregáveis**:

- `ReadmeConsistencyTest.groovy` atualizado na verificação 3.9.11:
  - remove a cláusula que proíbe "fonte única de modelos";
  - mantém a proibição de "Fase 4";
  - mantém a proibição de "oráculo de paridade".
- Comentário explicando o termo liberado e os termos ainda proibidos.
- O README permanece inalterado nesta fase.

**Passos técnicos**:

1. Atualizar a verificação 3.9.11 do `ReadmeConsistencyTest`.
2. Rodar o teste com o README atual; ele passa.
3. Inserir temporariamente "fonte única de modelos" em uma cópia do README e provar que o teste passa.
4. Inserir temporariamente "Fase 4" e "oráculo de paridade" e provar que o teste falha.
5. Remover as cópias temporárias.
6. Rodar `mvn -B clean test`.

**Dados e contratos**:

- [data-model.md](./data-model.md): `DocumentationRule`.
- [contracts/documentation-and-catalog.md](./contracts/documentation-and-catalog.md): seções 1 e 2.
- [quickstart.md](./quickstart.md): cenário 6.

**Aceite**:

- O teste passa com o README atual.
- O termo "fonte única de modelos" é permitido.
- "Fase 4" (Fase 4 do roadmap) e "oráculo de paridade" continuam fazendo o teste falhar.
- O README não muda nesta fase.
- As demais verificações do README não enfraquecem.

**Validação**:

- `mvn -B clean test`
- Teste negativo com "Fase 4" e "oráculo de paridade".
- Teste positivo com "fonte única de modelos".

**Riscos**:

- Liberar mais do que o previsto: mitigado pelas três cláusulas exatas e pelos testes negativos.
- Liberar "Fase 4" por engano: mitigado pela cláusula explícita.
- O README atual já conter um termo proibido: mitigado pela execução do teste antes da mudança.

## Fase 7 — Documentação da Fonte Única

**Objetivo**: documentar no README que os 14 modelos vêm de uma única origem, como a entidade é transformada e que existe guarda contra cópias.

**Depende de**: Fase 6.

**Fronteiras técnicas**:

- Somente a seção `Archetype Parcial` do README muda.
- A documentação histórica não é reescrita.
- O texto não menciona "Fase 4" (Fase 4 do roadmap) nem "oráculo de paridade".
- O catálogo de 9 opções e 2 filesets, o contrato por funcionalidade, o merge do POM e o comando continuam documentados.

**Entregáveis**:

- Um item na seção `Archetype Parcial` com:
  - a origem única dos 14 modelos no shell;
  - a cópia de 13 modelos e a transformação da entidade;
  - a ausência de cópias locais;
  - a guarda que detecta divergência;
  - a forma do leitor do contrato e o mesmo recurso resolvido;
  - a derivação no build, antes do empacotamento.
- A verificação de leitura da seção e o teste de consistência verdes.

**Passos técnicos**:

1. Abrir a seção `Archetype Parcial` no README.
2. Acrescentar o item da fonte única, em linguagem simples e direta.
3. Explicar a transformação da entidade e a ausência de cópias.
4. Referenciar a guarda e a derivação no build.
5. Não mencionar "Fase 4" (Fase 4 do roadmap) nem "oráculo de paridade".
6. Rodar o teste de consistência do README.
7. Rodar `mvn -B clean test`.

**Dados e contratos**:

- [data-model.md](./data-model.md): `DocumentationRule`.
- [contracts/documentation-and-catalog.md](./contracts/documentation-and-catalog.md): seções 1 e 3.
- [quickstart.md](./quickstart.md): cenário 7.

**Aceite**:

- A seção `Archetype Parcial` contém a fonte única, a transformação da entidade, a ausência de cópias e a guarda.
- O teste de consistência passa.
- 0 menções a "Fase 4" (Fase 4 do roadmap) ou "oráculo de paridade".
- A documentação histórica permanece inalterada.
- Os portões de aceite passam.

**Validação**:

- Ler a seção `Archetype Parcial`.
- Rodar o teste de consistência.
- Procurar os termos proibidos.
- Confirmar que a documentação histórica não mudou.

**Riscos**:

- O texto divergir do contrato: mitigado pelas verificações de termos.
- Documentar uma fase futura: mitigado pelos termos proibidos.
- Tocar um documento histórico: mitigado pela lista fechada de arquivos correntes.

## Fora de escopo

- Fase 4 do roadmap: oráculo de paridade entre o caminho completo e o parcial.
- Migração ou alteração de projetos já gerados.
- Criação de opção nova ou alteração das 35 opções e 18 filesets do shell.
- Alteração das 9 opções e 2 filesets do parcial.
- C1: a topologia em que cada parte é uma biblioteca separada.
- Geração de múltiplas funcionalidades por execução.
- Compartilhamento das 3 peças de autenticação do shell com o parcial.
- Unificação do POM mínimo do parcial com o POM do shell.
- Comparação byte a byte das saídas geradas.
- Alteração da documentação histórica.
- Alteração do comportamento ou da saída do shell.
- Dependência nova de produção.
- Reexecução da Fase 2 do roadmap ou mudança do local do contrato.
- As demais fases macro do roadmap.

## Riscos e mitigações

| Risco | Mitigação |
|---|---|
| A entidade do shell mudar e um marcador desaparecer | Validação exata dos marcadores; falha com mensagem clara; contrato de derivação documentado. |
| A cópia byte a byte normalizar quebra de linha | `Files.copy` sem transformação; comparação byte a byte nos 13. |
| A transformação da entidade mudar o comportamento | Comparação com a entidade atual do parcial; golden na Fase 5. |
| O `ContractJson` relativo voltar | Cópia do shell; portão e guarda exigem a forma absoluta. |
| O diretório gerado não entrar no JAR | Recurso gerado declarado no POM; inspeção do JAR; contagem de 14. |
| As cópias locais vencerem o recurso gerado | Exclusões explícitas na Fase 2; remoção na Fase 5; guarda de 0 cópias. |
| O arnês reler a origem por engano | `derivedTemplate` explícito; portões trocados na Fase 4; guarda. |
| A guarda remover verificação de comportamento | Contagem antes/depois; revisão do diff; critérios de aceite por fase. |
| O README liberar termos futuros | Teste negativo com "Fase 4" (Fase 4 do roadmap) e "oráculo de paridade". |
| O artefato em cache mascarar o resultado | Instalação limpa e ordem shell → parcial → combinado, conforme o Princípio VI. |
| A origem do shell não estar disponível | Falha clara; ordem shell → parcial no quickstart e no CI. |

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Fonte única | Uma só origem para os modelos, consumida pelos dois caminhos; exemplo: os 14 modelos do shell usados pelo parcial. | Summary; Faseamento |
| Shell | Estrutura inicial comum da aplicação; exemplo: a geração que cria o app com a primeira funcionalidade. | Summary; Fase 1 |
| Parcial | Gerador que acrescenta uma funcionalidade a uma aplicação já existente; exemplo: acrescentar Produto a um app que já tem Cliente. | Summary; Fase 2 |
| Modelo (template) | Texto usado como molde para gerar arquivos; exemplo: o modelo que vira o controlador. | Summary; Fase 1 |
| Derivação | Ato de produzir os modelos do parcial a partir da origem do shell; exemplo: copiar 13 e transformar 1. | Summary; Fase 1 |
| Contrato de transformação | Regra fixa que diz o que é copiado e o que é transformado; exemplo: a lista dos 14 caminhos. | Fase 1 |
| Byte a byte | Comparação exata, caractere por caractere; exemplo: os 13 modelos idênticos. | Fase 1; Fase 5 |
| Entidade | Representação de um conceito do negócio que vira cadastro; exemplo: a classe `Produto`. | Fase 1 |
| Contrato | Descrição dos dados e das escolhas de uma funcionalidade; exemplo: o `contract.json`. | Fase 2 |
| Leitor do contrato | Parte do código gerado que localiza e lê o contrato da funcionalidade; exemplo: `ContractJson.java`. | Fase 2; Fase 4 |
| Autenticação | Processo de provar quem é o usuário; exemplo: entrar com usuário e senha. | Fase 1 |
| Condição dos acessórios | Regra que decide quando os métodos de acesso são gerados; exemplo: `#if(${enable_lombok_support} == "false")`. | Fase 1 |
| Métodos de acesso | Métodos que leem e gravam os dados de uma entidade; exemplo: `getNome` e `setNome`. | Fase 1 |
| Build | Processo de compilar, testar e empacotar; exemplo: `mvn install`. | Fase 2 |
| POM | Project Object Model: arquivo que declara como o projeto é compilado e empacotado; exemplo: o `pom.xml`. | Fase 2; Fase 3 |
| JAR | Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato instalável do parcial. | Fase 2 |
| Artefato | Produto final do build; exemplo: o JAR do parcial com 14 modelos. | Fase 2; Fase 5 |
| Arnês de teste (harness) | Programa que monta o ambiente de teste e entrega os arquivos a serem verificados; exemplo: o helper que devolve a entidade derivada. | Fase 3 |
| Cache | Guarda temporária do resultado para não repetir o trabalho; exemplo: a raiz derivada guardada pelo arnês. | Fase 3 |
| Portão de verificação (gate) | Checagem automática que bloqueia o avanço quando uma regra falha; exemplo: o teste que exige 14 modelos derivados. | Fase 4 |
| Guarda de divergência | Verificação automática que falha quando uma cópia ou uma transformação extra aparece; exemplo: falhar se uma cópia local voltar. | Fase 5 |
| Opt-in | Modo ativado só quando alguém pede explicitamente; exemplo: a verificação do JAR instalado. | Fase 5 |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: o cenário `entity-contract`. | Technical Context |
| Suíte | Conjunto de verificações automáticas que interrompem a construção quando uma regra é violada. | Technical Context |
| CI | Integração contínua: rotina automática que constrói e testa o projeto a cada mudança; exemplo: GitHub Actions. | Technical Context |
| Catálogo | Lista de opções e filesets que o gerador conhece; exemplo: os 35 fragmentos de opção do shell. | Technical Context; Fase 2 |
| Opção (flag) | Escolha passada ao gerador para ligar ou desligar uma capacidade; exemplo: `enable_lombok_support`. | Technical Context |
| Fileset | Grupo de arquivos copiados juntos numa geração; exemplo: o conjunto do código principal. | Technical Context |
| Documentação histórica | Registros de ciclos antigos que não devem ser reescritos; exemplo: as specs 001 a 017. | Fora de escopo |
| Oráculo de paridade | Referência que compara a saída do caminho completo com a do parcial; fica para a Fase 4 do roadmap. | Fora de escopo |
| Fase | Fatia de uma feature que pode ser entregue sozinha; exemplo: a Fase 1 entrega o contrato de derivação. | Faseamento |
