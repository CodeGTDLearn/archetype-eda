# Research — Remover o Redirect Legado do Procedimento Empacotado

**Feature**: 016-remove-legacy-redirect | **Date**: 2026-11-30 | **Spec**: [spec.md](./spec.md)

Este documento resolve as decisões técnicas da feature. Todas as lacunas estão fechadas; não resta `NEEDS CLARIFICATION`.

## Contexto

- O procedimento empacotado (conjunto de 19 arquivos de instrução que o agente, programa que lê instruções e executa tarefas, lê de dentro do JAR, o arquivo compactado que reúne o archetype, molde de projeto que gera outros projetos a partir de um modelo, e os recursos que viajam com ele) já vive em `src/main/resources/llm-maven-flags-inference/`.
- O caminho antigo `src/main/resources/utils/` ainda guarda um redirect legado (arquivo-ponte mantido no caminho antigo só para apontar para o destino novo): `01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md`.
- Quatro suítes de verificação (scripts de checagem automática que falham o build, processo de compilação e empacotamento, quando uma regra é violada) ainda exigem o redirect: `PathRenameContractTest`, `ProcedureEntryRenameContractTest`, `ContractRuleRenameContractTest` e `ContractTemplateRenameContractTest`.
- A única lacuna declarada no plano é a FR-011: não estava definido se a checagem opt-in (modo ativado apenas quando alguém pede explicitamente) do JAR instalado ficaria duplicada nas quatro suítes ou concentrada em uma.

## D1 — Onde concentrar a checagem opt-in do JAR

- **Decision**: concentrar a checagem do JAR instalado em `PathRenameContractTest`, que já é a suíte dona do bloco opt-in e das asserções de artefato. As outras três suítes verificam a ausência da raiz legada apenas em `src/main/resources` e em `target/classes` (pasta de saída do build, onde os recursos copiados ficam prontos para o JAR).
- **Rationale**:
  - `PathRenameContractTest` já abre o JAR no bloco `F` e já verifica os 19 arquivos do procedimento; manter a checagem lá evita quatro leituras independentes do mesmo artefato.
  - As outras três suítes são especializadas em nomes de pastas, arquivos e templates; adicionar a elas uma leitura de JAR aumentaria o custo e o risco de divergência entre quatro cópias.
  - A FR-011 é interpretada como cobertura da camada de suítes, não como obrigação de duplicar a mesma leitura em cada arquivo. A camada, como um todo, verifica 0 entradas `utils/` e os 19 arquivos com o ponto de entrada novo.
  - Nenhum arquivo novo é criado; a feature declara 0 arquivos novos.
- **Alternatives considered**:
  - **Duplicar o bloco nas quatro suítes**: rejeitado porque multiplica por quatro a leitura do mesmo JAR e cria quatro cópias do mesmo código, que podem divergir. Se uma leitura estrita da FR-011 for exigida depois, a duplicação pode ser feita em uma feature própria, com o mesmo contrato.
  - **Criar uma suíte compartilhada ou um helper**: rejeitado porque o escopo declara 0 arquivos novos e porque o runner (executor que roda as suítes) tem uma lista fixa de 46 suítes; um helper fora da lista não seria executado automaticamente.

## D2 — Como representar a ausência da raiz legada

- **Decision**: verificar a ausência com `!root.isDirectory()`, `!file.isFile()` e `filesOf(root).isEmpty()`. Usar nomes como `forbiddenRoot`, `forbiddenEntry` e `forbiddenPackaged`; o caminho literal `utils/` aparece apenas dentro de guardas anti-drift (guardas automáticas que impedem o retorno de nomes ou caminhos antigos).
- **Rationale**:
  - A FR-009 proíbe referência operacional ao redirect nas quatro suítes; a FR-014 permite o caminho legado apenas nas guardas anti-drift.
  - Uma asserção de ausência é mais forte do que uma asserção de conteúdo: se o arquivo voltar, a suíte falha.
  - Nomes "forbidden" descrevem a regra (proibido) sem tratar o redirect como parte esperada do procedimento.
- **Alternatives considered**:
  - **Manter as asserções de conteúdo e apenas apagar o arquivo**: rejeitado porque a suíte continuaria dependendo do redirect para passar e violaria a FR-008.
  - **Usar apenas `filesOf(root).isEmpty()`**: insuficiente; uma pasta vazia ainda existiria. A combinação com `!root.isDirectory()` cobre o caso da pasta vazia.

## D3 — Como remover o arquivo e as pastas

- **Decision**: remover o arquivo e as pastas com `Remove-Item` do PowerShell (programa de linha de comando do Windows usado para executar scripts e comandos), no próprio diretório, sem `git mv` e sem copiar-e-apagar.
- **Rationale**:
  - O AGENTS.md global proíbe comandos git sem invocação explícita do usuário; apenas os hooks declarados em `.specify/extensions.yml` executam git.
  - `Remove-Item` preserva o conteúdo dos demais arquivos e falha se o caminho não existir, o que ajuda a detectar um estado inesperado.
  - A remoção é feita na fonte; `target/classes` é limpo pelo `mvn -B clean test`, nunca à mão.
- **Alternatives considered**:
  - **`git rm`**: rejeitado por violar a regra de não executar git fora dos hooks.
  - **Apagar `target/classes/utils` à mão**: rejeitado porque `target/` é saída gerada e a FR-018 proíbe edição manual.

## D4 — Como preservar as guardas anti-drift

- **Decision**: manter as asserções negativas existentes contra os nomes antigos de pasta e de arquivo, inclusive as duas que citam `01-entrada-inicializacao` e `prompt-00` em `ProcedureEntryRenameContractTest`. Manter também a varredura de `README.md`, `pom.xml`, `.specify/templates/*.md`, procedimento e fixtures em `PathRenameContractTest`.
- **Rationale**:
  - A FR-012 exige que as guardas continuem ativas; o edge case da spec alerta que a purga textual não pode removê-las.
  - As guardas são a única forma de impedir que o caminho antigo volte em uma feature futura.
  - A varredura de corpus já existe e não precisa de arquivo novo.
- **Alternatives considered**:
  - **Remover todas as menções ao caminho antigo**: rejeitado porque apagaria a guarda anti-drift e violaria a FR-012.
  - **Criar uma guarda centralizada**: rejeitado por exigir arquivo novo e por sair do escopo.

## D5 — Como inspecionar o JAR instalado

- **Decision**: usar `java.util.zip.ZipFile` (classe do Java que abre um arquivo ZIP e permite listar e ler as entradas) dentro de `PathRenameContractTest`, mantendo a propriedade `eda.verify.installed.jar=true` como único gatilho.
- **Rationale**:
  - O bloco opt-in já usa `ZipFile`; não é preciso dependência nova.
  - A propriedade já é o padrão do projeto e a FR-019 exige que a checagem continue opt-in.
  - A asserção pode ser feita com uma regex (expressão regular: padrão de texto usado para encontrar ou validar sequências) sobre os nomes das entradas.
- **Alternatives considered**:
  - **Usar `jar tf` em um script externo**: rejeitado porque o build precisa falhar sozinho; um comando manual não é uma guarda.
  - **Adicionar uma biblioteca de ZIP**: rejeitado por dependência desnecessária.

## D6 — Limite de escopo

- **Decision**: alterar apenas o redirect legado e as quatro suítes. Não alterar `README.md`, `pom.xml`, código de produção, os 19 arquivos do procedimento, `target/`, `graphify-out/` ou specs em `specs/` e `specs/_archive/`.
- **Rationale**:
  - A FR-015 e a FR-016 fixam esse limite; o "Out of Scope" da spec repete a lista.
  - `README.md` e `pom.xml` já não citam o caminho `utils/`; não há motivo para tocá-los.
  - As specs históricas continuam válidas como registro; esta feature supera apenas os requisitos de redirect legado das specs 006, 010 e 011.
- **Alternatives considered**:
  - **Atualizar o README para explicar a remoção**: rejeitado porque a FR-015 proíbe alterar o README e o produto não deve documentar um caminho que não existe.

## D7 — Ordem dos comandos de verificação

- **Decision**: executar `mvn -B clean test`, depois `mvn -B clean install` e depois `mvn -B test -Deda.verify.installed.jar=true`.
- **Rationale**:
  - O `clean test` prova a fonte e `target/classes` sem instalar.
  - O `clean install` publica o artefato no repositório local (pasta do Maven que guarda os artefatos no computador).
  - O `test` com a propriedade lê o JAR recém-instalado; sem a instalação anterior, o artefato poderia estar velho.
  - O Princípio VI da constituição (Validar Antes de Culpar o Código) exige reinstalação limpa antes de concluir que a mudança não teve efeito.
- **Alternatives considered**:
  - **Rodar só `mvn -B clean install`**: não ativa a checagem opt-in do JAR.
  - **Rodar a checagem opt-in antes do install**: leria um artefato velho ou ausente.

## D8 — Resíduos de builds anteriores

- **Decision**: exigir `mvn -B clean test` antes de qualquer conferência de `target/classes`; nunca apagar `target/classes/utils` à mão.
- **Rationale**:
  - O edge case da spec diz que uma cópia antiga em `target/classes` deve fazer a verificação falhar até um build limpo.
  - `clean` remove a saída antiga de forma reproduzível; a edição manual de `target/` violaria a FR-018.
- **Alternatives considered**:
  - **Apagar apenas a pasta antiga**: rejeitado porque mascara o problema e não prova que o build limpo funciona.

## Resumo das decisões

| ID | Decisão | Requisitos atendidos |
|---|---|---|
| D1 | Checagem opt-in do JAR concentrada em `PathRenameContractTest` | FR-011, FR-019, SC-002 |
| D2 | Ausência representada por `!isDirectory()`, `!isFile()` e lista vazia | FR-008, FR-009, FR-010, FR-014 |
| D3 | Remoção com `Remove-Item`, sem git | FR-001, FR-002, FR-003 |
| D4 | Guardas anti-drift preservadas | FR-012, FR-014 |
| D5 | Inspeção do JAR com `ZipFile` | FR-011, FR-019 |
| D6 | Escopo restrito ao redirect e às quatro suítes | FR-015, FR-016, FR-017, FR-018 |
| D7 | Ordem `clean test` → `clean install` → `test` opt-in | FR-013, FR-019, SC-007 |
| D8 | Build limpo antes de conferir `target/classes` | FR-018, SC-001 |

## Lacunas resolvidas

- **FR-011**: resolvida por D1. A camada de suítes verifica o JAR por meio de `PathRenameContractTest`; as outras três verificam a fonte e `target/classes`.

## Fontes

- `specs/016-remove-legacy-redirect/spec.md`
- `.specify/memory/constitution.md`
- `specs/015-remove-contract-template-prepositions/plan.md`
- `specs/015-remove-contract-template-prepositions/research.md`
- `README.md`
- `pom.xml`
- `.specify/extensions.yml`
- `src/test/groovy/run-archetype-post-generate-tests.groovy`
- `src/test/archetype-post-generate/PathRenameContractTest.groovy`
- `src/test/archetype-post-generate/ProcedureEntryRenameContractTest.groovy`
- `src/test/archetype-post-generate/ContractRuleRenameContractTest.groovy`
- `src/test/archetype-post-generate/ContractTemplateRenameContractTest.groovy`
- `src/main/resources/utils/01-entrada-inicializacao/prompt-00-leia-este-arquivo-primeiro.md`
- `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md`
