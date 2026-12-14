# Research: Cópia seletiva do módulo filho guiada por política declarada

## Decisões

### Política ancorada na raiz do sandbox

- **Decision**: avaliar cada padrão contra o caminho relativo à raiz do sandbox.
- **Rationale**: `pom.xml` fica na raiz do projeto filho; `ApiStarter.java` fica dentro do pacote do domínio; o `config/` do domínio precisa sobreviver. Uma âncora única elimina a ambiguidade entre "config do módulo" e "config do domínio".
- **Alternatives considered**:
  - Avaliar relativo à raiz copiada: rejeitado porque qualquer segmento `config` continuaria sendo cortado.
  - Filtrar por nome de arquivo/diretório em qualquer lugar: rejeitado porque `config` é conteúdo legítimo do domínio.

### Padrões glob com o JDK

- **Decision**: compilar os padrões com `java.nio.file.FileSystems.getDefault().getPathMatcher("glob:<padrão>")` e comparar o caminho relativo.
- **Rationale**: o JDK já está disponível; não há dependência nova; o comportamento foi verificado no Windows (separador `\`) e cobre `**` para qualquer nível.
- **Alternatives considered**:
  - Regex própria: mais código e mais risco de divergência entre sistemas.
  - Biblioteca de glob externa: dependência nova sem necessidade.

### Nove padrões declarados

- **Decision**: a política tem exatamente nove padrões:
  - `pom.xml`;
  - `**/ApiStarter.java`;
  - `src/test/resources/application.properties`;
  - `src/test/resources/application.yml`;
  - `src/test/resources/application.yaml`;
  - `src/test/resources/banner.txt`;
  - `src/test/resources/logback.xml`;
  - `src/test/resources/logback-spring.xml`;
  - `src/test/resources/contracts/**`.
- **Rationale**: cobre a identidade do filho (build, inicialização e recursos de teste) sem tocar no conteúdo do domínio. `config/**` não entra.
- **Alternatives considered**:
  - Manter `config/**`: rejeitado; o `config/` pertence ao domínio.
  - Excluir só o `ApiStarter.java` da raiz: rejeitado; o arquivo pode aparecer em outro nível.

### Contrato namespaced em passo próprio

- **Decision**: a exclusão de `src/test/resources/contracts/**` vale para a cópia genérica; o contrato continua copiado e reescrito pelo passo próprio.
- **Rationale**: o contrato é um artefato namespaced, não um recurso de teste comum. A separação evita duplicação e preserva o comportamento atual.
- **Alternatives considered**:
  - Copiar o `contracts/` inteiro pela árvore genérica: rejeitado; o destino e o nome do contrato são calculados.

### Recursos de identidade no nível raiz

- **Decision**: os padrões de `src/test/resources` casam apenas o nível raiz; arquivos em subpastas continuam copiados.
- **Rationale**: preserva o comportamento atual e evita excluir recursos de teste do domínio que por acaso tenham o mesmo nome.
- **Alternatives considered**:
  - Excluir `application*` em qualquer nível: rejeitado; amplo demais.

### Performance

- **Decision**: sem meta de latência ou throughput específica; a avaliação da política é linear no número de arquivos multiplicado pelo número de padrões (nove).
- **Rationale**: o custo dominante continua sendo a leitura/escrita dos arquivos e o hash; a árvore de um domínio é pequena. A validação é funcional, não de performance.
- **Alternatives considered**:
  - Meta de tempo por arquivo: rejeitada por não haver requisito de produto que a justifique.

### Testes

- **Decision**: validar com `mvn -B test` (runner das suítes Groovy) e, para paridade com o CI, com `mvn -B clean install "-Darchetype.test.skip=true"` seguido de `mvn -B clean integration-test`.
- **Rationale**: é o caminho já usado pelo projeto; o `DomainChildFlowTest` cobre os dois sintomas, e o `BodyVariablesTest` cobre a política.
- **Alternatives considered**:
  - Teste manual de geração: rejeitado como validação principal; a suíte já exercita o fluxo composto.

## Lacunas resolvidas

- **Metas de performance**: resolvida acima; não há meta específica e o custo é linear.

## Fontes

- `specs/029-monolith-modular-domain-modulation-refactoring/spec.md`
- `README.md`
- `.specify/memory/constitution.md`
- `pom.xml`
- `.github/workflows/ci.yml`
- `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/plan.md`
