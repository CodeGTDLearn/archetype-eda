# Contract: Arnês, Portões, Guarda e Verificação Opt-in

**Feature**: `021-c2-modular-monolith-domain-part3-single-source-templates`
**Plan**: [../plan.md](../plan.md)
**Research**: [../research.md](../research.md)
**Data model**: [../data-model.md](../data-model.md)

## 1. Arnês de teste

O `PartialHarness` continua sendo um helper (não é suíte) e não declara dependência de teste no módulo parcial. Ele ganha três acessos e mantém a compatibilidade:

| Membro | Entrada | Saída | Uso |
|---|---|---|---|
| `derivedRoot()` | — | diretório temporário com os 14 modelos derivados | visão derivada em cache |
| `derivedTemplate(relative)` | caminho relativo | arquivo na raiz derivada | portões da Fase 4 |
| `partialResource(relative)` | caminho relativo | arquivo na raiz do parcial | POM mínimo |
| `template(relative)` | caminho relativo | arquivo na origem | compatibilidade até a Fase 4 |

**Regras**:

- `derivedRoot()` executa a mesma regra da Fase 1, não copia o `target/`.
- O resultado é guardado em cache por instância; a derivação não se repete a cada chamada.
- O diretório temporário é removido no fim da JVM.
- `derivedTemplate` não lê as cópias locais.
- `partialResource("pom.xml")` continua devolvendo o POM mínimo.
- `template` continua lendo a origem até a Fase 4, para não quebrar as asserções antigas.
- O arnês carrega o script com `GroovyShell.parse` e chama `derive(...)`; a entrada de build do script é ignorada quando o binding não tem `project`.

**Exemplo de uso**:

```groovy
def h = new GroovyClassLoader(this.class.classLoader)
        .parseClass(new File("src/test/archetype-post-generate/PartialHarness.groovy"))
        .newInstance()

def entity = h.derivedTemplate("src/main/java/__entity_package_name__/__entity_name__.java")
def contractJson = h.derivedTemplate("src/test/java/__entity_package_name__/contract/ContractJson.java")
def minimalPom = h.partialResource("pom.xml")
```

## 2. Visão derivada e recursos próprios

| Categoria | Origem | Exemplo |
|---|---|---|
| Modelos derivados | `derivedRoot()` | entidade, controlador, repositório, serviço, 10 de contrato |
| Recursos próprios | `TEMPLATES` | `pom.xml` mínimo |
| Cópias locais | `src/main/resources/archetype-resources` | removidas na Fase 5 |

A separação permite que o arnês leia os modelos derivados e o POM mínimo sem recriar a duplicação.

## 3. Portão de modelos (`PartialTemplatesTest`)

O portão renderiza os 4 modelos principais com Velocity e verifica os 10 de contrato.

**Mudanças da Fase 4**:

| Verificação | Antes | Depois |
|---|---|---|
| Resolvedor | `h.template` | `h.derivedTemplate` |
| `ContractJson` | `CONTRACT_RESOURCE = "contract.json"` | `ContractJson.class.getPackageName().replace('.', '/')` |
| Entidade | sem verificação de autenticação | sem `username`/`password` e com a condição do parcial |
| Identidade | não verificada | `ContractJson` idêntico ao shell |
| Comportamento | Lombok, custom, aninhados, enums | preservado |

**Verificações que não podem ser removidas**:

- os 4 principais existem e renderizam;
- não há template de autenticação nem de configuração;
- custom attributes ligados e desligados;
- Lombok ligado e desligado;
- tipos aninhados e enums;
- os 10 de contrato existem e declaram o pacote da funcionalidade;
- o `ContractKeys` carrega o placeholder da entidade;
- os modelos de contrato não citam `AuthenticationController`.

**Aceite**:

- [ ] O portão lê os 14 modelos da fonte derivada.
- [ ] O `ContractJson` é afirmado na forma do shell.
- [ ] A entidade não tem usuário e senha.
- [ ] A condição dos acessórios é a do parcial.
- [ ] As verificações de comportamento continuam ativas.
- [ ] Nenhuma verificação é removida.
- [ ] O portão passa.

## 4. Portão de definição (`PartialModuleDefinitionTest`)

O portão verifica a forma do módulo sem construir o parcial.

**Mudanças da Fase 4**:

| Verificação | Antes | Depois |
|---|---|---|
| Resolvedor | `h.template` | `h.derivedTemplate` |
| POM mínimo | `h.template("pom.xml")` | `h.partialResource("pom.xml")` |
| Contrato | 9 idênticos + 1 diferença controlada | 10 idênticos, incluindo `ContractJson` |
| Principais | 4 modelos | 3 idênticos + 1 entidade transformada |
| Total | 14 | 14 (13 idênticos + 1 transformado) |
| Opt-in do JAR | 14 modelos | 14 modelos + entidade normalizada + `ContractJson` do shell |

**Verificações que permanecem**:

- GAV `com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT`;
- `packaging=maven-archetype`;
- `partial=true`;
- 9 opções e 2 filesets;
- 9 fragmentos de opção e 2 fragmentos de fileset;
- ausência do caminho antigo do contrato;
- ausência de opção fora das 9 + `package`;
- shell com 35 opções e 18 filesets;
- descritor achatado sem `DOCTYPE`;
- POM do artefato sem dependência de teste.

**Aceite**:

- [ ] O portão lê os 14 modelos da fonte derivada.
- [ ] 10 de contrato são idênticos ao shell.
- [ ] 3 principais são idênticos ao shell.
- [ ] A entidade é a única transformada.
- [ ] 13 de 14 são idênticos ao shell.
- [ ] O POM mínimo continua acessível.
- [ ] A verificação opt-in do JAR passa.
- [ ] O portão passa.

## 5. Guarda de divergência (`PartialSingleSourceGuardTest`)

A guarda é uma suíte nova, registrada no runner do módulo raiz.

**Função principal**:

```groovy
Map violations(File partialSource, File shellRoot, File derivedRoot)
```

**Árvore alternativa**:

- A suíte aceita `-Deda.single.source.tree=<path>` para inspecionar uma árvore alternativa.
- O padrão é a árvore do parcial em `feature-archetype/src/main/resources/archetype-resources/`.
- O quickstart usa essa propriedade para provar que a guarda falha na árvore anterior à remoção.

**Verificações**:

| Verificação | Árvore final | Árvore anterior | Falha esperada |
|---|---:|---:|---|
| Cópias locais dos 14 modelos | 0 | 14 | cópia recolocada |
| Modelos derivados | 14 | 14 | modelo faltando |
| Idênticos ao shell | 13 | 13 | modelo divergente |
| Entidade igual ao golden | sim | sim | transformação extra |
| `ContractJson` igual ao shell | sim | sim | forma relativa |
| Marcadores obrigatórios | presentes | presentes | marcador removido |

**Árvores sintéticas**:

| Cenário | Resultado esperado |
|---|---|
| Árvore anterior à remoção (14 cópias) | falha por encontrar as cópias |
| Árvore final (0 cópias) | passa |
| Cópia recolocada | falha |
| Modelo dos 13 divergente | falha |
| Transformação extra na entidade | falha |
| Marcador obrigatório removido | a derivação falha |

**Golden**:

```text
src/test/resources/partial/single-source/entity-expected.java
```

O golden é a entidade derivada esperada. Ele não tem usuário, senha, construtor de três argumentos nem acessórios de usuário e senha; termina com CRLF.

**Aceite**:

- [ ] A árvore anterior falha.
- [ ] A árvore final passa.
- [ ] Uma cópia recolocada falha.
- [ ] Um modelo divergente falha.
- [ ] Uma transformação extra falha.
- [ ] Um marcador removido falha.
- [ ] A guarda está registrada no runner.

## 6. Verificação opt-in do JAR instalado

A verificação opt-in continua no `PartialModuleDefinitionTest` e roda com:

```bash
mvn -B test "-Deda.verify.installed.jar=true"
```

Ela lê o JAR instalado em `~/.m2/repository/com/eda-archetype/eda-feature-archetype/0.0.1-SNAPSHOT/`.

**Verificações**:

- [ ] O JAR existe.
- [ ] O JAR tem o descritor.
- [ ] O descritor não tem `DOCTYPE`.
- [ ] O descritor declara 9 propriedades.
- [ ] O descritor declara 2 filesets.
- [ ] O JAR tem 14 modelos.
- [ ] O POM do artefato não tem dependência de teste.
- [ ] A entidade do JAR não tem usuário e senha.
- [ ] O `ContractJson` do JAR usa a forma do shell.

A instalação limpa do parcial deve ser confirmada antes de culpar o código (Princípio VI).

## 7. Registro no runner

A guarda entra em `src/test/groovy/run-archetype-post-generate-tests.groovy`:

```groovy
// partial archetype
"src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy",
"src/test/archetype-post-generate/PartialInvocationGuardTest.groovy",
"src/test/archetype-post-generate/PartialPostProcessorCompositionTest.groovy",
"src/test/archetype-post-generate/PartialPostProcessorBehaviorTest.groovy",
"src/test/archetype-post-generate/PartialTemplatesTest.groovy",
"src/test/archetype-post-generate/PartialSingleSourceGuardTest.groovy",
```

O `ReadmeConsistencyTest` confere que toda suíte do diretório está no runner; a guarda precisa estar registrada.

## 8. Comandos

```bash
# suítes do módulo raiz, incluindo a guarda
mvn -B clean test

# instalação do shell (roda as suítes do raiz)
mvn -B clean install "-Darchetype.test.skip=true"

# instalação do parcial
mvn -B -f feature-archetype/pom.xml clean install

# cenário combinado
mvn -B test "-Deda.combined=true"

# fixtures do shell
mvn -B clean integration-test

# checagem opt-in do JAR instalado
mvn -B test "-Deda.verify.installed.jar=true"
```

## 9. Aceite global

- [ ] O arnês lê a fonte derivada e mantém o POM mínimo acessível.
- [ ] O portão de modelos lê a fonte derivada e preserva o comportamento.
- [ ] O portão de definição afirma 13 idênticos e 1 transformado.
- [ ] A guarda detecta cópia, divergência e transformação extra.
- [ ] A guarda falha antes da remoção e passa depois.
- [ ] A verificação opt-in encontra 14 modelos.
- [ ] A suíte completa fica verde.
- [ ] Nenhuma verificação de comportamento é removida.

## 10. Fora deste contrato

- Comparar as saídas geradas byte a byte.
- Criar um segundo runner no módulo parcial.
- Adicionar dependência de teste ao módulo parcial.
- Antecipar a Fase 4 do roadmap.
