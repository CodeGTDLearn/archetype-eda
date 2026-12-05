# Quickstart: Validação da Fonte Única dos Modelos

**Feature**: `021-c2-modular-monolith-domain-part3-single-source-templates`
**Plan**: [plan.md](./plan.md)
**Contratos**: [contracts/derivation-contract.md](./contracts/derivation-contract.md), [contracts/build-and-artifact.md](./contracts/build-and-artifact.md), [contracts/test-harness-and-gates.md](./contracts/test-harness-and-gates.md), [contracts/documentation-and-catalog.md](./contracts/documentation-and-catalog.md)
**Data model**: [data-model.md](./data-model.md)

Este roteiro prova a feature ponta a ponta. Ele não substitui as suítes; ele mostra como executar cada fase e o que esperar.

## Pré-requisitos

- JDK 21 (Java Development Kit: conjunto de ferramentas para compilar e rodar Java; exemplo: `java` e `javac`).
- Maven 3.9.16 (ferramenta de build que compila, testa e empacota; exemplo: `mvn install`).
- Groovy 4.0.28 disponível no classpath do build.
- Repositório na raiz `archetype-v2-eda/`.
- Shell e parcial das Fases 1 e 2 do roadmap entregues.
- Nenhuma alteração pendente que você não queira commitar.

**Ordem obrigatória**: shell → parcial → cenário combinado → fixtures → opt-in.

## Preparação

```bash
# na raiz do repositório
mvn -B clean install "-Darchetype.test.skip=true"   # shell + suítes do raiz
mvn -B -f feature-archetype/pom.xml clean install    # parcial
```

A primeira instalação confirma o shell e roda as suítes do módulo raiz. A segunda deriva os 14 modelos, empacota e instala o parcial. Se a segunda falhar, confirme a instalação limpa antes de culpar o código (Princípio VI).

## Cenário 1 — Contrato de transformação

**Objetivo**: provar que a derivação produz 14 modelos, copia 13 byte a byte e transforma somente a entidade.

**Comando**:

```bash
# Windows (PowerShell): use um diretório temporário
$derived = Join-Path $env:TEMP "eda-021-derived"
Remove-Item -Recurse -Force $derived -ErrorAction SilentlyContinue

groovy `
  -Deda.shell.archetype.resources="$PWD/src/main/resources/archetype-resources" `
  -Deda.partial.derived.resources="$derived" `
  feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy
```

```bash
# POSIX
derived="$(mktemp -d)"
groovy \
  -Deda.shell.archetype.resources="$PWD/src/main/resources/archetype-resources" \
  -Deda.partial.derived.resources="$derived" \
  feature-archetype/src/main/groovy/DeriveSharedTemplates.groovy
```

A entrada standalone roda quando `eda.partial.derived.resources` está definida. No build, a entrada usa `project.basedir`.

> Os comandos de conferência abaixo usam `find` e `grep`. No PowerShell, use `Get-ChildItem` e `Select-String` com os mesmos filtros.

**Conferências**:

```bash
# 14 arquivos
find "$derived/archetype-resources" -name '*.java' | wc -l

# 13 idênticos ao shell
diff -r "$PWD/src/main/resources/archetype-resources/src/main/java/__entity_package_name__/__entity_name__Controller.java" \
        "$derived/archetype-resources/src/main/java/__entity_package_name__/__entity_name__Controller.java"

# entidade sem usuário e senha
grep -n "username\|password\|getUsername\|setUsername\|getPassword\|setPassword" \
  "$derived/archetype-resources/src/main/java/__entity_package_name__/__entity_name__.java"

# condição do parcial
grep -n '#if(${enable_lombok_support} == "false")' \
  "$derived/archetype-resources/src/main/java/__entity_package_name__/__entity_name__.java"

# ContractJson na forma do shell
grep -n "ContractJson.class.getPackageName().replace" \
  "$derived/archetype-resources/src/test/java/__entity_package_name__/contract/ContractJson.java"
```

**Esperado**:

- 14 arquivos `.java`.
- Os 13 modelos não-entity são byte a byte iguais ao shell.
- A entidade não tem `username`, `password`, `getUsername`, `setUsername`, `getPassword` nem `setPassword`.
- A entidade tem a condição `#if(${enable_lombok_support} == "false")`.
- O `ContractJson` tem a forma do shell.
- A entidade termina com CRLF.

**Prova de falha**: copie a entidade para um diretório temporário, remova o marcador `## uses de standard attributes / accessors + mutators: id, username and password` e rode a derivação apontando para essa cópia. Esperado: falha com mensagem clara.

**Referências**: [contracts/derivation-contract.md](./contracts/derivation-contract.md), seções 4 e 5.

## Cenário 2 — Build do parcial consome a fonte

**Objetivo**: provar que o build do parcial deriva antes do empacotamento e que o artefato tem 14 modelos.

**Comando**:

```bash
mvn -B -f feature-archetype/pom.xml clean install
```

**Conferências**:

```bash
# diretório gerado
find feature-archetype/target/generated-resources/archetype-resources -name '*.java' | wc -l

# classes empacotadas
find feature-archetype/target/classes/archetype-resources -name '*.java' | wc -l

# conteúdo do JAR
jar tf feature-archetype/target/eda-feature-archetype-0.0.1-SNAPSHOT.jar \
  | grep 'archetype-resources/.*\.java$'

# POM mínimo no JAR
jar tf feature-archetype/target/eda-feature-archetype-0.0.1-SNAPSHOT.jar \
  | grep 'archetype-resources/pom.xml'
```

**Esperado**:

- 14 arquivos no diretório gerado.
- 14 arquivos em `target/classes/archetype-resources`.
- 14 arquivos `.java` no JAR.
- 1 `pom.xml` mínimo no JAR.
- O `ContractJson` do JAR usa a forma do shell.
- A entidade do JAR não tem usuário e senha.
- O catálogo continua com 9 opções e 2 filesets.

**Referências**: [contracts/build-and-artifact.md](./contracts/build-and-artifact.md), seções 2 a 6.

## Cenário 3 — Arnês lê a fonte sincronizada

**Objetivo**: provar que o arnês lê a entidade derivada, o leitor do contrato e o POM mínimo.

**Comando**:

```bash
groovy -e "
def h = new GroovyClassLoader(this.class.classLoader)
  .parseClass(new File('src/test/archetype-post-generate/PartialHarness.groovy')).newInstance()
def entity = h.derivedTemplate('src/main/java/__entity_package_name__/__entity_name__.java')
def json = h.derivedTemplate('src/test/java/__entity_package_name__/contract/ContractJson.java')
def pom = h.partialResource('pom.xml')
println entity.isFile()
println json.isFile()
println pom.isFile()
println entity.getText('UTF-8').contains('username')
println json.getText('UTF-8').contains('ContractJson.class.getPackageName().replace')
"
```

**Esperado**:

```text
true
true
true
false
true
```

- A entidade derivada é legível.
- O `ContractJson` é legível.
- O POM mínimo é legível.
- A entidade não tem `username`.
- O `ContractJson` usa a forma do shell.

**Referências**: [contracts/test-harness-and-gates.md](./contracts/test-harness-and-gates.md), seções 1 e 2.

## Cenário 4 — Portão de modelos

**Objetivo**: provar que o portão lê a fonte derivada e preserva as verificações de comportamento.

**Comando**:

```bash
mvn -B clean test
```

**Esperado**:

- `PartialTemplatesTest` passa.
- `PartialModuleDefinitionTest` passa.
- As verificações de Lombok, atributos customizados, tipos aninhados e enums continuam ativas.
- O `ContractJson` é afirmado na forma do shell.
- A entidade é afirmada sem usuário e senha.
- A contagem de verificações de comportamento não diminuiu.

**Conferência direta**:

```bash
groovy src/test/archetype-post-generate/PartialTemplatesTest.groovy
groovy src/test/archetype-post-generate/PartialModuleDefinitionTest.groovy
```

**Referências**: [contracts/test-harness-and-gates.md](./contracts/test-harness-and-gates.md), seções 3 e 4.

## Cenário 5 — Remoção das cópias e guarda

**Objetivo**: provar 0 cópias locais, 14 derivados, 13 idênticos, entidade normalizada e guarda ativa.

### Antes da remoção

Copie a árvore de modelos do parcial para um diretório temporário:

```bash
# Windows (PowerShell)
$pre = Join-Path $env:TEMP "eda-021-pre-removal"
Remove-Item -Recurse -Force $pre -ErrorAction SilentlyContinue
Copy-Item -Recurse `
  "feature-archetype/src/main/resources/archetype-resources" `
  $pre
```

```bash
# POSIX
pre="$(mktemp -d)"
cp -R feature-archetype/src/main/resources/archetype-resources "$pre/"
```

Rode a guarda apontando para a árvore anterior:

```bash
mvn -B test "-Deda.single.source.tree=$pre"
```

**Esperado**: a guarda falha porque encontra as 14 cópias locais. Isso prova que ela detecta a duplicação.

### Depois da remoção

```bash
mvn -B clean test
mvn -B test "-Deda.verify.installed.jar=true"
```

**Esperado**:

- A guarda passa com 0 cópias e 14 modelos derivados.
- O JAR instalado tem 14 modelos.
- A entidade do JAR não tem usuário e senha.
- O `ContractJson` do JAR usa a forma do shell.
- A árvore do parcial tem somente o POM mínimo em `archetype-resources/`.

**Conferência da árvore final**:

```bash
find feature-archetype/src/main/resources/archetype-resources -name '*.java'
```

**Esperado**: nenhuma saída (0 arquivos `.java`).

**Referências**: [contracts/test-harness-and-gates.md](./contracts/test-harness-and-gates.md), seções 5 e 6.

## Cenário 6 — Liberação do termo de documentação

**Objetivo**: provar que "fonte única de modelos" é permitido e que "Fase 3", "Fase 4" e "oráculo de paridade" continuam proibidos.

**Comando**:

```bash
mvn -B clean test
```

**Esperado**: `ReadmeConsistencyTest` passa com o README atual.

**Teste positivo**:

1. Faça uma cópia de segurança do `README.md`.
2. Insira `fonte única de modelos` na seção `Archetype Parcial`.
3. Rode `mvn -B clean test`.
4. Esperado: passa.
5. Restaure o `README.md`.

**Teste negativo**:

1. Insira `Fase 4` na seção `Archetype Parcial`.
2. Rode `mvn -B clean test`.
3. Esperado: falha.
4. Repita com `oráculo de paridade` e com `Fase 3`.
5. Restaure o `README.md`.

**Referências**: [contracts/documentation-and-catalog.md](./contracts/documentation-and-catalog.md), seções 1 e 2.

## Cenário 7 — Documentação da fonte única

**Objetivo**: provar que o README documenta a origem, a transformação, a ausência de cópias e a guarda.

**Comando**:

```bash
mvn -B clean test
```

**Conferência**:

```bash
# a seção existe
grep -n "Archetype Parcial" README.md

# os termos esperados
grep -n "fonte única de modelos\|14 modelos\|13 idênticos\|entidade transformada\|0 cópias locais\|guarda de divergência\|ContractJson" README.md

# os termos proibidos não aparecem
grep -n "Fase 3\|Fase 4\|oráculo de paridade" README.md
```

**Esperado**:

- A seção `Archetype Parcial` contém a fonte única, a transformação, a ausência de cópias e a guarda.
- O `ReadmeConsistencyTest` passa.
- Nenhuma menção a "Fase 3", "Fase 4" ou "oráculo de paridade".
- A documentação histórica não mudou.

**Referências**: [contracts/documentation-and-catalog.md](./contracts/documentation-and-catalog.md), seção 3.

## Sequência completa de aceite

```bash
mvn -B clean test
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B -f feature-archetype/pom.xml clean install
mvn -B test "-Deda.combined=true"
mvn -B clean integration-test
mvn -B test "-Deda.verify.installed.jar=true"
```

**Esperado**: todos os comandos verdes. A ordem shell → parcial é obrigatória. A checagem opt-in roda depois da instalação do parcial.

## Resultado final

- 1 origem única: a árvore do shell.
- 14 modelos derivados.
- 13 byte a byte idênticos.
- 1 entidade transformada.
- 0 cópias locais.
- 1 guarda de divergência.
- 1 leitor do contrato na forma do shell.
- 35 opções e 18 filesets no shell; 9 opções e 2 filesets no parcial.
- 0 opções novas.
- 0 projetos migrados.
- README atualizado; documentação histórica intacta.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Fonte única | Uma só origem para os modelos, consumida pelos dois caminhos; exemplo: os 14 modelos do shell usados pelo parcial. | Título; Resultado final |
| Shell | Estrutura inicial comum da aplicação; exemplo: a geração que cria o app com a primeira funcionalidade. | Pré-requisitos; Cenário 1 |
| Parcial | Gerador que acrescenta uma funcionalidade a uma aplicação já existente; exemplo: acrescentar Produto a um app que já tem Cliente. | Pré-requisitos; Cenário 2 |
| Modelo (template) | Texto usado como molde para gerar arquivos; exemplo: o modelo que vira o controlador. | Cenário 1 |
| Derivação | Ato de produzir os modelos do parcial a partir da origem do shell; exemplo: copiar 13 e transformar 1. | Cenário 1 |
| Byte a byte | Comparação exata, caractere por caractere; exemplo: os 13 modelos idênticos. | Cenário 1; Cenário 5 |
| Entidade | Representação de um conceito do negócio que vira cadastro; exemplo: a classe `Produto`. | Cenário 1 |
| Contrato | Descrição dos dados e das escolhas de uma funcionalidade; exemplo: o `contract.json`. | Cenário 2 |
| Leitor do contrato | Parte do código gerado que localiza e lê o contrato da funcionalidade; exemplo: `ContractJson.java`. | Cenário 2; Cenário 4 |
| Build | Processo de compilar, testar e empacotar; exemplo: `mvn install`. | Cenário 2 |
| POM | Project Object Model: arquivo que declara como o projeto é compilado e empacotado; exemplo: o `pom.xml`. | Cenário 2; Cenário 3 |
| JAR | Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato instalável do parcial. | Cenário 2 |
| Artefato | Produto final do build; exemplo: o JAR do parcial com 14 modelos. | Cenário 2; Cenário 5 |
| Arnês de teste (harness) | Programa que monta o ambiente de teste e entrega os arquivos a serem verificados; exemplo: o helper que devolve a entidade derivada. | Cenário 3 |
| Cache | Guarda temporária do resultado para não repetir o trabalho; exemplo: a raiz derivada guardada pelo arnês. | Cenário 3 |
| Portão de verificação (gate) | Checagem automática que bloqueia o avanço quando uma regra falha; exemplo: o teste que exige 14 modelos derivados. | Cenário 4 |
| Guarda de divergência | Verificação automática que falha quando uma cópia ou uma transformação extra aparece; exemplo: falhar se uma cópia local voltar. | Cenário 5 |
| Opt-in | Modo ativado só quando alguém pede explicitamente; exemplo: a verificação do JAR instalado. | Cenário 5 |
| Suíte | Conjunto de verificações automáticas que interrompem a construção quando uma regra é violada. | Preparação |
| CI | Integração contínua: rotina automática que constrói e testa o projeto a cada mudança; exemplo: GitHub Actions. | Preparação |
| Fase | Fatia de uma feature que pode ser entregue sozinha; exemplo: a Fase 1 entrega o contrato de derivação. | Pré-requisitos |
| Oráculo de paridade | Referência que compara a saída do caminho completo com a do parcial; fica para a Fase 4 do roadmap. | Termos proibidos |
