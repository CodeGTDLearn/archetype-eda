# Implementation Plan: Oráculo de Paridade entre as Saídas do Shell e do Parcial

**Branch**: `022-c2-modular-monolith-domain-part4-oraculo-paridade` | **Date**: 2026-12-07 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/spec.md`

**Note**: This template is filled in by the `/speckit.plan` command; its definition describes the execution workflow.

## Summary

Criar um oráculo de paridade (comparação automática entre duas saídas que deveriam ser iguais) entre o caminho completo e o caminho parcial. O plano usa o runner de suítes que já existe: uma suíte nova lê e compara a fatia compartilhada (conjunto de arquivos que os dois caminhos devem produzir iguais) de duas aplicações geradas com o mesmo cenário fixo.

O registro da suíte no runner entra já na Fase 1, junto com o arquivo, porque a checagem de cobertura reprova suíte não registrada; a Fase 2 confirma o registro, a cobertura, a consistência e as contagens.

A comparação real é opt-in (modo ligado só quando pedido explicitamente) por `-Deda.verify.parity=true`; o build padrão roda apenas checagens sintéticas sobre árvores temporárias e não gera aplicação. Uma contraprova (alteração artificial feita de propósito para provar a detecção) fecha a prova, e um passo novo na integração contínua (CI, rotina automática que constrói e testa o projeto a cada mudança) transforma o oráculo em portão (checagem que bloqueia o avanço quando uma regra falha).

Nenhuma dependência, opção ou fileset muda. A entrega é de verificação, com uma única exceção autorizada: a correção da derivação do parcial (Fase 3), descrita em FR-019.

## Technical Context

**Language/Version**: Java 17 no gerador, conforme a constitution (`Version 1.0.0`), com JDK 21 (Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: `javac` e `java`) na CI; `java_version=21` no cenário gerado; Maven 3.9.16; Groovy 4.0.28 (linguagem das suítes e do runner). Fontes: `.specify/memory/constitution.md` (linha 61), `README.md` (linhas 1461–1464), `.github/workflows/ci.yml`.

**Primary Dependencies**: Maven Archetype Plugin 3.4.1, `archetype-packaging` 3.4.1, `xml-maven-plugin` 1.2.1, `groovy-maven-plugin` 2.1.1, Groovy 4.0.28 e `groovy-json` 4.0.28 (teste). Nenhuma dependência nova: a suíte usa apenas `java.nio.file`, `java.util.concurrent` e as classes padrão do Groovy. Fontes: `pom.xml`, `feature-archetype/pom.xml`, `README.md` (linha 204).

**Storage**: sistema de arquivos. As duas aplicações e as duas fatias vivem em diretórios temporários; o artefato (produto final do build; exemplo: o JAR do arquétipo) continua no repositório local Maven. Nenhum banco de dados. Fontes: `spec.md`, `pom.xml`.

**Testing**: suítes Groovy em `src/test/archetype-post-generate/` executadas pelo runner `src/test/groovy/run-archetype-post-generate-tests.groovy` na fase `test`; hoje 53 suítes registradas e 56 arquivos `.groovy`, além de 26 fixtures (cenários fixos de opções; exemplo: `entity-contract`) em `src/test/resources/projects/`. A feature acrescenta 1 suíte e 1 arquivo `.groovy`, e não cria fixture. Comandos de aceite: `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B -f feature-archetype/pom.xml clean install`, `mvn -B test "-Deda.verify.parity=true"`, `mvn -B test "-Deda.combined=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Fontes: contagem do diretório, `src/test/groovy/run-archetype-post-generate-tests.groovy`, `README.md` (linhas 204–205).

**Target Platform**: JAR do arquétipo usado por operadores (pessoa que executa a geração; exemplo: quem gera a aplicação pelo terminal) e agentes de código (programa que lê instruções e executa tarefas); Windows e POSIX (família de sistemas operacionais parecidos com Unix/Linux); CI em `windows-latest` com JDK 21. Fontes: `.github/workflows/ci.yml`, `README.md`.

**Project Type**: arquétipo Maven (molde que gera projetos; exemplo: o gerador que cria a aplicação) e promptware (conjunto de instruções em texto que um agente lê). Módulo raiz com `pom.xml` + projeto Maven separado em `feature-archetype/`, sem agregador. Fontes: `pom.xml`, `feature-archetype/pom.xml`.

**Performance Goals**: a feature não declara meta de desempenho própria. O custo é controlado pela separação: o build padrão não gera aplicação; a geração real só roda quando pedida, com 120 s por geração, 120 s por comparação e 600 s para a instalação do parcial. Fontes: `spec.md` (Assumptions, SC-005), decisão registrada em [research.md](./research.md).

**Constraints**: nenhuma opção nova; catálogo (lista de opções e filesets que o gerador conhece) com 35 opções e 18 filesets no shell e 9 opções e 2 filesets no parcial preservados; 0 migração; 26 fixtures preservadas; documentação histórica (registros de ciclos antigos que não devem ser reescritos) inalterada; nenhuma trava existente removida; README inalterado; somente a fatia é comparada. Fontes: `spec.md` (FR-017 a FR-025), `.specify/memory/constitution.md` (Princípios I–VI).

**Scale/Scope**: 5 fases; 1 suíte nova registrada; 20 arquivos comparados por execução do modo real (4 classes principais, 15 arquivos de contrato e 1 contrato de dados, que é a descrição dos dados e das escolhas de uma funcionalidade); 2 aplicações geradas por execução; 1 passo novo na CI; 0 fixture nova. Fontes: `spec.md` (SC-001 a SC-010, FR-013).

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio | Regra aplicável | Situação |
|---|---|---|
| I — Modularidade por Chave de Ativação | Toda capacidade opcional é controlada por flag, de forma consistente nas três camadas | ✅ A feature não cria capacidade no gerador; o modo real é opt-in de build e não altera catálogo, template ou pós-processador |
| II — Convenção Fixa de Nomenclatura | Artefatos de extensão seguem o prefixo e o sufixo fixos da categoria | ✅ A suíte segue o padrão `<Assunto>Test.groovy` do diretório; nenhum artefato novo de build |
| III — Pacote por Funcionalidade | O código Java gerado é organizado por funcionalidade, nunca por camada | ✅ Nenhum template Java muda |
| IV — Binding Duplo de Configuração | Configuração externalizada existe em variante imutável e mutável, testadas | ✅ Nenhuma configuração do gerador é criada ou alterada |
| V — Credenciais Nunca no Repositório | Nenhum segredo é commitado; valores sensíveis vêm de fora | ✅ Nenhuma credencial é criada, lida ou commitada |
| VI — Validar Antes de Culpar o Código | Reinstalação limpa e completa antes de diagnosticar o scaffolding | ✅ O quickstart instala shell e parcial antes de diagnosticar; a suíte instala o parcial e a Fase 3 reforça a ordem shell → parcial |
| Technology Stack & Constraints | Java 17, Maven 3.9.16, Spring Boot 4.0.0 e JUnit 5 nos itens declarados | ✅ Nenhum item da stack é alterado |
| Governance | Emendas exigem processo formal e registro de impacto | ✅ Nenhuma emenda é necessária; a feature é de verificação, com a correção autorizada da derivação do parcial (FR-019) |

Nenhuma violação. O Constitution Check é reavaliado após o desenho, na seção final deste documento.

## Project Structure

### Documentation (this feature)

```text
specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/
├── plan.md              # This file (/speckit.plan command output)
├── research.md          # Phase 0 output (/speckit.plan command)
├── data-model.md        # Phase 1 output (/speckit.plan command)
├── quickstart.md        # Phase 1 output (/speckit.plan command)
├── contracts/           # Phase 1 output (/speckit.plan command)
│   └── parity-oracle.md
├── checklists/
│   └── requirements.md  # Saída do /speckit.specify
└── tasks.md             # Phase 2 output (/speckit.tasks command - NOT created by /speckit.plan)
```

### Source Code (repository root)

```text
src/
└── test/
    ├── archetype-post-generate/
    │   ├── CombinedScenarioTest.groovy      # consultado: helpers e cenário do parcial
    │   ├── ParityOracleTest.groovy          # NOVO: comparador + oráculo opt-in
    │   └── PartialModuleDefinitionTest.groovy  # atualizado: invariante 3.6 alinhada ao término do shell
    ├── groovy/
    │   └── run-archetype-post-generate-tests.groovy  # registro da suíte nova
    └── resources/
        ├── projects/                        # 26 fixtures intactas (0 mudanças)
        └── partial/single-source/
            └── entity-expected.java         # golden atualizado (linha em branco + término)

.github/
└── workflows/
    └── ci.yml                               # passo opt-in de paridade

feature-archetype/
└── src/main/groovy/
    └── DeriveSharedTemplates.groovy         # CORRIGIDO (Fase 3): preserva a linha em branco e o término do template
pom.xml                                      # sem mudança de dependência
```

**Structure Decision**: mantém-se um módulo Maven raiz, sem agregador e sem módulo novo. A verificação fica no módulo raiz, no mesmo diretório e no mesmo padrão das 53 suítes atuais, porque o runner já compila e executa scripts Groovy com o classpath de teste. A comparação é feita em diretórios temporários criados pela própria suíte, para não sujar o repositório. Os helpers Maven da suíte são copiados de `CombinedScenarioTest.groovy` em vez de extraídos para um harness compartilhado: a extração é refatoração e está fora do escopo da feature. O shell não é alterado.

**Exceção autorizada (Fase 3)**: o oráculo provou que a entidade derivada divergia da do shell em dois pontos — a linha em branco antes do construtor e o término do arquivo. A derivação `feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy` foi corrigida para preservar a linha em branco e o término do template do shell, tornando as duas saídas iguais. A trava `3.6` de `src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy` passou de "exatamente um CRLF" para "término igual ao do template do shell", com o golden `src/test/resources/partial/single-source/entity-expected.java` alinhado; a checagem não foi enfraquecida: continua rejeitando CRLF duplo e agora exige igualdade com o shell.

## Complexity Tracking

> **Preenchido apenas se o Constitution Check tiver violações a justificar.**

Nenhuma violação de princípio foi identificada. A feature não introduz dependência, opção, fileset ou módulo novo; a complexidade acrescentada é uma suíte de verificação e um passo de CI.

## Faseamento

FASEAMENTO: DETECTADO (5 fases, via plano (tabela))

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Comparador de Fatias e Prova Sintética | US1 | P1 | — | Quatro checagens sintéticas + normalização; registro no runner |
| Fase 2 | Registro da Suíte no Runner | US2 | P2 | Fase 1 | Conferir cobertura, consistência e contagens |
| Fase 3 | Comparação Ponta a Ponta Opt-in | US3 | P3 | Fase 1 | Checagens novas do comparador real, executadas só no modo opt-in |
| Fase 4 | Contraprova Real | US4 | P4 | Fase 3 | Contraprova real dentro da suíte de paridade |
| Fase 5 | Portão Opt-in na Integração Contínua | US5 | P5 | Fase 3 | Sem testes novos; passo novo na CI |

Regras do faseamento:

- A ordem é obrigatória: Fase 1 → Fase 5.
- Cada fase é implementável, testável e demonstrável isoladamente.
- Nenhuma fase depende de fase futura.
- Nenhuma fase é renomeada, renumerada, agrupada ou subdividida.
- O vínculo Fase ↔ User Story ↔ Prioridade é fixo: Fase 1 ↔ US1 ↔ P1 até Fase 5 ↔ US5 ↔ P5.
- A coluna `Testes` é o mínimo de cada fase; o aceite completo está na seção `Aceite` de cada fase.

## Fase 1 — Comparador de Fatias e Prova Sintética

**Objetivo**: existir uma rotina que, dadas duas árvores de arquivos, diga se a fatia compartilhada é igual e liste as diferenças, e que prove a detecção com árvores artificiais.

**Entra**:

- Leitura de todos os arquivos de uma raiz.
- Normalização (troca de nomes esperadamente diferentes por rótulos fixos antes de comparar) de pacote base, pacote da entidade e nome da entidade.
- Lista ordenada de diferenças com três rótulos: `faltando na esquerda`, `faltando na direita` e `conteúdo difere`.
- Quatro checagens sintéticas: árvores iguais, linha extra, arquivo extra e arquivo apagado.
- Checagem de normalização com nomes diferentes de pacote e de entidade nas duas árvores.
- Confirmação do registro da suíte na lista oficial do runner; o registro é ligado no Foundational do tasks.md, junto com o arquivo, imediatamente após o cenário combinado, para manter o build padrão verde.
- Resumo `ALL CHECKS PASSED` ao final.

**Fica para a fase seguinte**: a confirmação da cobertura, da consistência e das contagens.

**Resultado mensurável**: 1 comparador; 4 de 4 checagens sintéticas verdes; 1 checagem de normalização verde; 0 gerações de aplicação acionadas; 1 suíte registrada; 0 suítes órfãs; build padrão verde.

**Depende de**: `—`.

**Fronteiras técnicas**:

- A suíte é um script Groovy sem JUnit, no mesmo padrão das demais.
- A normalização recebe quatro parâmetros: o texto, o pacote base, o pacote da entidade e o nome da entidade. Cada lado da comparação usa o seu próprio conjunto de nomes; a comparação real passa o mesmo `ParityScenario` nos dois lados.
- A ordem de substituição é: caminho do pacote base (`it/parity`), pacote base (`it.parity`), pacote da entidade (`produto`) e nome da entidade (`Produto`), do mais longo para o mais curto; o caminho vem antes do pacote para não deixar barras órfãs.
- A comparação lê em UTF-8 e devolve caminhos relativos com barras `/`.
- A lista de diferenças é ordenada por caminho e depois por rótulo.
- Não há acesso ao repositório fora de diretórios temporários.

**Entregáveis**:

- `src/test/archetype-post-generate/ParityOracleTest.groovy` com `normalizeText`, `snapshot`, `differences` e o bloco de checagens sintéticas.
- Helpers `check(String name, boolean condition)` e fechamento com exceção quando houver falha.
- Registro da suíte na lista oficial do runner, após o cenário combinado.

**Passos técnicos**:

1. Criar o arquivo com o comentário de abertura explicando o que a suíte prova e como executá-la.
2. Implementar `normalizeText(String text, String basePackage, String entityPackage, String entityName)` com as quatro substituições, na ordem do mais longo para o mais curto, usando marcadores estáveis `__base_path__`, `__base__`, `__entity_package__` e `__entity__`.
3. Implementar `snapshot(File root, Map names)` que percorre a raiz, lê cada arquivo em UTF-8, aplica `normalizeText(text, names.basePackage, names.entityPackage, names.entityName)` e devolve um mapa `caminho relativo → texto normalizado`.
4. Implementar `differences(File left, File right, Map leftNames, Map rightNames)` que chama `snapshot(left, leftNames)` e `snapshot(right, rightNames)`, compara os dois mapas e devolve a lista ordenada com os três rótulos.
5. Montar duas árvores temporárias idênticas e afirmar lista vazia.
6. Acrescentar uma linha na árvore da direita e afirmar `conteúdo difere`.
7. Acrescentar um arquivo na árvore da direita e afirmar `faltando na esquerda`.
8. Apagar um arquivo da árvore da direita e afirmar `faltando na direita`.
9. Acrescentar uma checagem com nomes de pacote e de entidade diferentes nas duas árvores, com um conjunto de nomes por lado, e afirmar lista vazia.
10. Imprimir `ALL CHECKS PASSED` quando nenhuma checagem falhar; lançar exceção caso contrário.
11. Acrescentar `"src/test/archetype-post-generate/ParityOracleTest.groovy"` após `CombinedScenarioTest.groovy` na lista `suites` do runner.
12. Rodar `mvn -B clean test` e conferir 54/54 suítes no resumo.

**Dados e contratos**:

- [data-model.md](./data-model.md): `Slice`, `SnapshotEntry`, `Difference`, `DifferenceKind`.
- [contracts/parity-oracle.md](./contracts/parity-oracle.md): seções 4, 5 e 6.
- [quickstart.md](./quickstart.md): cenário 1.

**Aceite**:

- Duas árvores iguais passam sem diferenças.
- Cada uma das três mutações sintéticas é detetada com o rótulo correto.
- Nomes diferentes de pacote base, pacote da entidade ou entidade não geram diferença.
- A suíte aparece exatamente 1 vez na lista oficial; a checagem de cobertura passa.
- `mvn -B clean test` passa e imprime `ALL CHECKS PASSED`.
- Nenhuma geração de aplicação é acionada.

**Validação**:

- Rodar `mvn -B clean test`.
- Conferir as quatro checagens, a checagem de normalização e o resumo no log.
- Conferir 54/54 suítes no resumo do runner.
- Conferir que o log não contém chamada de geração Maven.

**Riscos**:

- Substituição em ordem errada deixa barras órfãs: mitigada pela ordem do mais longo para o mais curto e pela checagem de nomes diferentes.
- Texto lido com codificação errada gera diferença falsa: mitigada pela leitura explícita em UTF-8.
- Checagem que aprova por omissão: mitigada pelo caso de mutação obrigatório.
- Registro esquecido: a checagem de cobertura falha; mitigada por registrar a suíte na mesma fase em que o arquivo é criado.

## Fase 2 — Registro da Suíte no Runner

**Nota**: o registro é ligado no Foundational do tasks.md, junto com o arquivo; a Fase 1 confirma o registro e esta fase confirma a cobertura, a consistência e as contagens.

**Objetivo**: confirmar que a suíte nova é executada pelo runner, aparece no build padrão e é contada pelas checagens de cobertura (verificação de que toda suíte está registrada e todo arquivo está coberto) e de consistência.

**Entra**:

- Confirmação da suíte na lista oficial do runner, registrada no Foundational do tasks.md e confirmada na Fase 1, imediatamente após o cenário combinado.
- Execução da suíte no build padrão (ela roda as checagens sintéticas nesta fase).
- Checagens de cobertura e de consistência do README verdes sem alteração do README.
- Contagem de 54 suítes confirmada no resumo do runner.

**Fica para a fase seguinte**: a comparação real das duas gerações.

**Resultado mensurável**: 1 suíte registrada e confirmada; 0 suítes órfãs; cobertura e consistência verdes; o resumo do build padrão inclui a suíte nova.

**Depende de**: Fase 1.

**Fronteiras técnicas**:

- O registro é ligado no Foundational do tasks.md e confirmado na Fase 1; a Fase 2 confere a execução e a cobertura da suíte, sem repetir a checagem de registro.
- `CoverageRegistryTest` amarra suítes, arquivos e runner; a Fase 2 confirma que a suíte nova está nos dois lados da amarração sem alterar a regra.
- `ReadmeConsistencyTest` continua proibindo menções antecipadas de documentação; o README não muda.
- Nenhuma contagem fixa de suítes é removida; a contagem 54 é confirmada.

**Entregáveis**:

- Confirmação da execução e da cobertura da suíte no runner.
- Confirmação das contagens derivadas pelas checagens de cobertura e de consistência.

**Passos técnicos**:

1. Conferir 1 ocorrência de `"src/test/archetype-post-generate/ParityOracleTest.groovy"` após `CombinedScenarioTest.groovy` na lista `suites`.
2. Rodar `mvn -B clean test` e conferir as checagens de cobertura e de consistência.
3. Ajustar apenas as contagens do lado das checagens, preservando as regras: nenhuma verificação removida ou enfraquecida.
4. Conferir o resumo final do runner com 54 suítes.

**Dados e contratos**:

- [contracts/parity-oracle.md](./contracts/parity-oracle.md): seção 5.

**Aceite**:

- O registro aparece exatamente 1 vez na lista oficial, depois do cenário combinado.
- As checagens de cobertura passam e encontram a suíte nova nos dois lados.
- A checagem de consistência do README passa sem alteração do README.
- O build padrão executa a suíte nova.
- Nenhuma contagem é enfraquecida.

**Validação**:

- `mvn -B clean test`.
- Conferir `1` ocorrência de `ParityOracleTest.groovy` no runner.
- Conferir 54/54 suítes no resumo do runner.

**Riscos**:

- Registro removido ou duplicado: a checagem de cobertura falha; mitigado por conferir 1 ocorrência antes de rodar o build.
- A suíte nova imprimir algo que a checagem de consistência do README proíba: mitigada por manter o texto sem os termos proibidos.

## Fase 3 — Comparação Ponta a Ponta Opt-in

**Objetivo**: gerar uma aplicação pelo caminho completo e outra pelo caminho parcial com o mesmo cenário fixo, extrair a fatia compartilhada das duas e comparar, falhando em qualquer divergência.

**Entra**:

- Guarda opt-in por `-Deda.verify.parity=true`, com mensagem `SKIP` e dispensa quando ausente.
- Cenário fixo: pacote base `it.parity`, entidade `Produto` no pacote `produto`, contrato `{"entityName":"Produto","attributes":[{"name":"id","value":1},{"name":"nome","value":"Cadeira"}]}`, atributos customizados ligados (`Long:id,String:nome`), importações `none`, enums `none`, tipos aninhados `none`, Lombok desligado, pasta de testes ligada, autenticação JWT desligada e `java_version=21`.
- Geração do caminho completo em `app-parity-full`.
- Geração de uma aplicação auxiliar completa com as mesmas opções do caminho completo, `Cliente`/`cliente` e o contrato de `Cliente` do cenário combinado em `app-parity-partial`, e acionamento do parcial sobre ela com `Produto`.
- Extração da fatia de cada aplicação para um diretório temporário, preservando caminhos relativos.
- Comparação normalizada, relatório com a contagem e resumo de aprovação.

**Fica para a fase seguinte**: a contraprova com alteração artificial sobre a saída real.

**Resultado mensurável**: 2 aplicações geradas; 20 arquivos comparados; 0 diferenças em paridade; 0 gerações sem a opção; contagem impressa.

**Depende de**: Fase 1.

**Fronteiras técnicas**:

- Helpers `mavenCommand`, `runProcess`, `deleteTree` e `deleteTreeWithRetry` copiados de `CombinedScenarioTest.groovy`, com tempo limite de 120 s por geração e 600 s para a instalação do parcial.
- A instalação do parcial roda no repositório: `mvn -B -f feature-archetype/pom.xml clean install`.
- O parcial recebe `-DartifactId=__eda_partial_sentinel__` e `-DoutputDirectory` apontando para a aplicação auxiliar.
- A fatia copiada tem 4 classes principais em `src/main/java/it/parity/produto/`, 15 arquivos em `src/test/java/it/parity/produto/contract/` e 1 `contract.json` em `src/test/resources/it/parity/produto/contract/`.
- O contrato usado nos dois caminhos é o mesmo arquivo, byte a byte.
- A comparação usa a normalização da Fase 1; nada é comparado fora da fatia.

**Entregáveis**:

- Bloco opt-in, cenário e geração no `ParityOracleTest.groovy`.
- `featureSlice(File app)` que copia a fatia para um diretório temporário.

**Passos técnicos**:

1. Envolver o bloco real no ramo `if` (propriedade igual a `true`) e a dispensa no ramo `else` (`println "SKIP: ..."`), mantendo as checagens sintéticas e o fechamento fora do bloco.
2. Copiar `mavenCommand`, `runProcess`, `deleteTree` e `deleteTreeWithRetry` da suíte combinada.
3. Criar `tempRoot` com `File.createTempDir("eda-parity-", "")` e os diretórios `full` e `partial`.
4. Escrever o contrato do `Produto` no diretório temporário, definir `def scenarioNames = [basePackage: "it.parity", entityPackage: "produto", entityName: "Produto"]` e reutilizar o mesmo arquivo nas duas gerações.
5. Gerar a aplicação completa com `maven-archetype-plugin:3.4.1:generate`, `-DarchetypeArtifactId=eda-archetype`, grupo `it.parity`, artefato `app-parity-full`, pacote `it.parity`, entidade `Produto`, pacote da entidade `produto` e as opções do cenário.
6. Gerar a aplicação auxiliar completa com as mesmas opções do passo 5, trocando `artifactId`, `entity_name`, `entity_package_name` e o contrato de `Cliente`.
7. Instalar o parcial e acioná-lo sobre a aplicação auxiliar, com o artefato sentinela e as 9 opções.
8. Copiar a fatia das duas aplicações para `fullSlice` e `partialSlice`.
9. Comparar com `differences(fullSlice, partialSlice, scenarioNames, scenarioNames)`, imprimir a contagem e cada diferença.
10. Registrar `check(...)` com a lista vazia; o fechamento da suíte imprime `ALL CHECKS PASSED` quando todas as checagens passam.
11. Limpar os diretórios temporários no bloco `finally`.

**Dados e contratos**:

- [data-model.md](./data-model.md): `ParityScenario`, `ParityReport`.
- [contracts/parity-oracle.md](./contracts/parity-oracle.md): seções 1, 2, 3 e 4.
- [quickstart.md](./quickstart.md): cenários 2 e 3.

**Aceite**:

- Com a opção ligada, a verificação gera as duas aplicações e compara a fatia.
- Em paridade, a lista de diferenças fica vazia e a contagem de 20 arquivos é impressa.
- Com a opção desligada, a verificação imprime a dispensa e não gera aplicação.
- Arquivo faltante, extra ou com conteúdo diferente faz a verificação falhar listando cada diferença.

**Validação**:

- `mvn -B clean install "-Darchetype.test.skip=true"`.
- `mvn -B -f feature-archetype/pom.xml clean install`.
- `mvn -B test "-Deda.verify.parity=true"`.
- `mvn -B clean test` para conferir a dispensa.

**Riscos**:

- Cache de artefato desatualizado: mitigado pela ordem instalar → testar e pela mensagem do quickstart.
- Diferença por nome de pacote ou entidade: mitigada pela normalização da Fase 1.
- Alto consumo de tempo no build padrão: mitigado pela guarda opt-in.

## Fase 4 — Contraprova Real

**Objetivo**: provar que o comparador deteta divergência na saída real, e não apenas nas árvores artificiais.

**Entra**:

- Alteração artificial de uma cópia da fatia gerada pelo caminho completo.
- Nova comparação que deve acusar a diferença.
- Falha da verificação quando a alteração passar despercebida.

**Fica para a fase seguinte**: o portão na integração contínua.

**Resultado mensurável**: 1 alteração artificial; 1 diferença detetada; 0 aprovações falso-positivas.

**Depende de**: Fase 3.

**Fronteiras técnicas**:

- A alteração acontece na cópia `fullSlice`, nunca na aplicação gerada nem no repositório.
- A linha acrescentada é um comentário neutro no arquivo da entidade.
- A comparação usa a mesma normalização e o mesmo cenário da Fase 3.

**Entregáveis**:

- Bloco de contraprova na suíte, imediatamente após a comparação positiva.

**Passos técnicos**:

1. Depois da comparação positiva, acrescentar uma linha ao arquivo `Produto.java` de `fullSlice`.
2. Rodar `differences(fullSlice, partialSlice, scenarioNames, scenarioNames)` de novo e afirmar que a lista não está vazia.
3. Imprimir `PASS: the oracle detects a mutated feature file` quando a mutação for detetada.
4. Falhar quando a mutação passar despercebida.

**Dados e contratos**:

- [data-model.md](./data-model.md): `MutationProbe`.
- [contracts/parity-oracle.md](./contracts/parity-oracle.md): seção 6.

**Aceite**:

- A contraprova imprime a aprovação específica.
- A lista de diferenças não fica vazia depois da mutação.
- Um comparador que ignora a alteração faz a verificação falhar.

**Validação**:

- Executar o modo real e conferir as duas mensagens: contagem de 20 arquivos e aprovação da contraprova.

**Riscos**:

- Mutação aplicada na árvore errada: mitigada por mutar apenas a cópia.
- Comparador que normaliza o comentário: mitigado pela normalização restrita a três nomes.

## Fase 5 — Portão Opt-in na Integração Contínua

**Objetivo**: a comparação real deixa de ser execução manual e passa a ser portão permanente, bloqueando a linha principal quando os dois caminhos divergem.

**Entra**:

- Passo `Parity oracle (opt-in)` em `.github/workflows/ci.yml`, com `mvn -B test "-Deda.verify.parity=true"`.
- Ordem: depois de `Combined end-to-end scenario (opt-in)` e antes de `Integration fixtures`.

**Fica para a fase seguinte**: não há fase seguinte; é a fase de fechamento.

**Resultado mensurável**: 1 passo novo; workflow verde; 0 opções novas; 35/18 e 9/2 preservados.

**Depende de**: Fase 3.

**Fronteiras técnicas**:

- O primeiro passo da CI já instala o shell e roda as suítes unitárias; o segundo instala o parcial.
- O passo novo não duplica instalação.
- O nome do job não muda.

**Entregáveis**:

- Passo novo no workflow.

**Passos técnicos**:

1. Inserir o passo entre o cenário combinado e as fixtures.
2. Registrar no comentário do passo que ele depende dos dois artefatos instalados acima.
3. Conferir 1 ocorrência de `eda.verify.parity=true` no arquivo.

**Dados e contratos**:

- [contracts/parity-oracle.md](./contracts/parity-oracle.md): seção 5.

**Aceite**:

- O passo aparece 1 vez, na ordem definida.
- O workflow fica verde com o passo.
- O catálogo e as saídas permanecem inalterados.
- Os demais portões continuam verdes.

**Validação**:

- `Select-String` no workflow.
- Execução do workflow no GitHub Actions.

**Riscos**:

- Instalar duas vezes o parcial: evitado por reaproveitar os passos anteriores.
- Passo antes da instalação: evitado pela ordem explícita.

## Fora de escopo

- Documentar o oráculo no README.
- Liberar os termos proibidos na checagem de consistência do README.
- Renomear o job da CI.
- Extrair os helpers de geração para um harness compartilhado.
- Criar fixture permanente de paridade.
- Alterar a spec histórica da feature anterior.
- Unificar os assets do pós-processador (programa que ajusta o projeto depois da geração) dos dois caminhos.
- Comparar as aplicações inteiras, o POM (Project Object Model: arquivo que declara como o projeto é compilado e empacotado) ou as peças de autenticação.
- Alterar código de produção, catálogo, opções, filesets ou comportamento, exceto a correção autorizada da derivação do parcial (FR-019).
- Migrar projetos já gerados.

## Riscos e mitigações

| Risco | Efeito | Mitigação |
|---|---|---|
| Artefato desatualizado no repositório local | Diferença falsa ou falta de arquivo | Instalar shell e parcial antes de rodar; mensagem no quickstart |
| Nome de pacote ou entidade não normalizado | Diferença falsa em todos os arquivos | Normalização dos três nomes, na ordem do mais longo para o mais curto |
| Build padrão ficar caro | Suíte cotidiana lenta | Guarda opt-in; só checagens sintéticas por padrão |
| Comparador que aprova por omissão | Falsa confiança | Quatro checagens sintéticas, checagem de normalização e contraprova real |
| Contagem de 20 arquivos desatualizar | Ausência de arquivo passa | Lista fechada da fatia e falha quando a contagem ou o conteúdo divergir |
| Registro da suíte esquecido na Fase 1 | Checagem de cobertura falha e o build fica vermelho | Registrar na mesma fase em que a suíte é criada; a Fase 2 confirma 1 ocorrência |
| Passo de CI fora de ordem | Portão inválido | Ordem explícita no contrato |

## Constitution Check (reavaliação pós-desenho)

O desenho não introduz opção, fileset, dependência, módulo ou template novo. A verificação usa o runner existente, respeita a nomenclatura `<Assunto>Test.groovy`, mantém a organização por funcionalidade e repete na CI o mesmo comando executado localmente. Os seis princípios da constitution ratificada (I–VI) continuam atendidos, a stack declarada não muda e nenhuma emenda é necessária; nenhuma justificativa de complexidade é requerida.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Oráculo de paridade | Comparação automática entre duas saídas que deveriam ser iguais; exemplo: shell e parcial. | Summary |
| Fatia compartilhada | Conjunto de arquivos que os dois caminhos devem produzir iguais. | Summary; Fase 3 |
| Shell | Estrutura inicial completa da aplicação. | Technical Context; Fase 3 |
| Parcial | Gerador que acrescenta uma funcionalidade a uma aplicação já existente. | Technical Context; Fase 3 |
| Suíte | Conjuntos de checagens automáticas; exemplo: um arquivo de verificação por assunto. | Technical Context; Fases 1–2 |
| Runner | Programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`. | Technical Context; Fases 1–2 |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: `entity-contract`. | Technical Context |
| Opt-in | Modo ligado só quando alguém pede explicitamente. | Fase 3 |
| Contraprova | Alteração artificial feita de propósito para provar que a verificação deteta erro. | Fase 4 |
| Normalização | Troca de nomes esperadamente diferentes por rótulos fixos antes de comparar. | Fase 1 |
| Portão | Checagem automática que bloqueia o avanço quando uma regra falha. | Fase 5 |
| Integração contínua (CI) | Rotina automática que constrói e testa o projeto a cada mudança. | Technical Context; Fase 5 |
| Catálogo | Lista de opções e filesets que o gerador conhece. | Constraints |
| Fileset | Grupo de arquivos copiados juntos numa geração. | Constraints |
| Artefato | Produto final do build; exemplo: o JAR do arquétipo. | Storage |
| Contrato de dados | Descrição dos dados e das escolhas de uma funcionalidade. | Technical Context; Fase 3 |
| Harness | Programa que monta o ambiente de teste e entrega os arquivos a serem verificados. | Fora de escopo |
