# Research: Nomes Curtos para as Quatro Referências Normativas do Procedimento Empacotado

## Decisões

### Renomeação nominal com substituição por token exato

- **Decision**: renomear A1, A2, A3 e A4 para os nomes novos da spec e substituir apenas os tokens de caminho antigos nas superfícies do trajeto.
- **Rationale**: o conteúdo normativo das quatro referências é invariante; mudar apenas o token reduz o risco de alterar regras, termos, códigos ou mensagens. A extensão `.md`, o numeral de dois dígitos e a convenção de hífens são preservados.
- **Alternatives considered**:
  - Recriar os arquivos com o conteúdo reescrito: rejeitado; pode introduzir mudança de conteúdo.
  - Renomear as outras 26 unidades: rejeitado; está fora do escopo.

### Mapa como fonte única do inventário e da ordem

- **Decision**: atualizar as 5 linhas do mapa: as quatro entradas do inventário, nas posições 27 a 30, e a linha que cita A3 na regra de falha.
- **Rationale**: o mapa é a única fonte do inventário dos 30 arquivos e da ordem global. As quatro entradas novas mantêm a posição, o formato Markdown e a categoria de referência normativa.
- **Alternatives considered**:
  - Atualizar apenas as quatro entradas e deixar a linha de A3: rejeitado; a referência de A3 ficaria quebrada.
  - Listar os 30 arquivos em outro documento: rejeitado; duplicaria o inventário.

### A2 com 18 linhas de dicionário

- **Decision**: substituir o caminho antigo de A1 nas 18 linhas `Dicionário` da A2, mantendo 18 códigos e 18 mensagens.
- **Rationale**: cada mensagem de parada aponta para o vocabulário de A1; a troca do caminho mantém a ligação sem tocar no texto da mensagem.
- **Alternatives considered**:
  - Atualizar só uma linha representativa: rejeitado; as 18 mensagens ficariam com caminhos mistos.
  - Remover a referência a A1: rejeitado; quebraria a ligação normativa.

### Vinte arquivos e 24 linhas de referências cruzadas

- **Decision**: atualizar 24 linhas em 20 arquivos, excluindo o mapa (Fase 1) e a A2 (Fase 2), e incluindo a linha de consumidores de A1.
- **Rationale**: os prompts precisam encontrar os arquivos novos; a separação por fase evita editar o mesmo arquivo duas vezes.
- **Alternatives considered**:
  - Atualizar todos os arquivos de uma vez: rejeitado; misturaria as fases e dificultaria a conferência.
  - Não atualizar a linha de consumidores de A1: rejeitado; a referência a A2 ficaria antiga.

### Três suítes de contrato com 12 linhas

- **Decision**: atualizar 4 linhas em `BuildArtifactsTest`, 4 em `PathRenameContractTest` e 4 em `HardStopContractTest`, totalizando 12 linhas.
- **Rationale**: as três suítes fixam caminhos exatos; sem a atualização, o build de contrato falharia com os nomes novos.
- **Alternatives considered**:
  - Criar uma suíte nova só para o rename: rejeitado; o escopo não prevê teste novo e as suítes existentes já cobrem os caminhos.
  - Remover as asserções de caminho: rejeitado; enfraqueceria o contrato.

### Nove arquivos de specs e 28 linhas

- **Decision**: atualizar 25 linhas em 6 arquivos de `specs/017-recompose-procedure-files/` e 3 linhas em 3 arquivos de `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/`.
- **Rationale**: as specs históricas são consultadas por leitores e precisam citar os nomes que existem no procedimento. O total de 28 linhas e 9 arquivos é o trajeto declarado.
- **Alternatives considered**:
  - Reescrever as specs: rejeitado; o escopo muda apenas os tokens de caminho.
  - Ignorar as specs históricas: rejeitado; deixaria referências antigas no trajeto.

### Registros da migração fora da busca de aceite

- **Decision**: a tabela de mapeamento da spec, os arquivos `_gen` e as saídas `graphify-out/` e `target/` não entram na busca de nomes antigos; os dois últimos também não são editados.
- **Rationale**: a tabela e os `_gen` são registros históricos da migração; `graphify-out/` e `target/` são saídas geradas. A busca operacional cobre o mapa, as mensagens, os prompts, os testes e os 9 arquivos de specs.
- **Alternatives considered**:
  - Apagar a tabela da spec: rejeitado; perderia o registro da migração.
  - Editar `graphify-out/` ou `target/`: rejeitado; são saídas geradas e estão fora do escopo.

### Baseline, build de contrato e JAR

- **Decision**: usar `mvn clean test` como baseline e validação; no fim, executar `mvn clean install -Darchetype.test.skip=true` e conferir o JAR instalado. Não executar as fixtures de integração.
- **Rationale**: é o caminho já usado pelo projeto; o install com `-Darchetype.test.skip=true` atualiza o artefato sem rodar as fixtures.
- **Alternatives considered**:
  - Rodar `mvn clean integration-test`: rejeitado; as fixtures não são gate desta feature.
  - Conferir apenas o código-fonte: rejeitado; o JAR instalado também precisa refletir os nomes novos.

### Sistema de arquivos insensível a maiúsculas

- **Decision**: aplicar exatamente os nomes em minúsculas e verificar colisões antes de renomear.
- **Rationale**: o repositório pode ser usado no Windows; a comparação de nomes não deve depender de maiúsculas e minúsculas.
- **Alternatives considered**:
  - Usar nomes com maiúsculas: rejeitado; violaria os nomes fixados na spec.

### Performance

- **Decision**: sem meta específica de latência ou throughput; a renomeação é linear no número de arquivos e linhas afetadas.
- **Rationale**: a mudança é textual e não altera o caminho de geração; não há requisito de produto que justifique uma meta.
- **Alternatives considered**:
  - Meta de tempo por arquivo: rejeitada; não há requisito que a justifique.

## Lacunas resolvidas

- Nenhuma lacuna de contexto técnico: a spec, a constitution, `pom.xml`, `README.md`, o CI e o plano da feature 029 cobrem linguagem, dependências, testes, plataforma, tipo de projeto, restrições e escala.
- A distinção entre referência operacional e registro da migração está documentada na spec e no contrato `contracts/rename-manifest.md`.

## Fontes

- `specs/030-simplificar-filenames-em-llm-maven-flags/spec.md`
- `.specify/memory/constitution.md`
- `specs/029-monolith-modular-domain-modulation-refactoring/plan.md`
- `specs/029-monolith-modular-domain-modulation-refactoring/research.md`
- `pom.xml`
- `README.md`
- `.github/workflows/ci.yml`
- `.specify/init-options.json`
- `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`
- `src/test/archetype-post-generate/BuildArtifactsTest.groovy`
- `src/test/archetype-post-generate/PathRenameContractTest.groovy`
- `src/test/archetype-post-generate/HardStopContractTest.groovy`
- `specs/017-recompose-procedure-files/`
- `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/`
