# Quickstart: validar o archetype parcial

**Feature**: `020-c2-modular-monolith-domain-part2-partial-feature-archetype`  
**Uso**: roteiro manual para provar cada fase do plano. Cada cenário é independente e pode ser repetido do zero.

## Antes de começar

### 1. Instalar os dois artefatos

Na raiz do repositório:

```bash
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B -f feature-archetype/pom.xml clean install
```

A ordem importa: o shell primeiro, o parcial depois. Uma instalação limpa evita culpar o código por um JAR velho no cache local.

### 2. Confirmar o que foi instalado

```bash
ls ~/.m2/repository/com/eda-archetype/eda-archetype/0.0.1-SNAPSHOT/
ls ~/.m2/repository/com/eda-archetype/eda-feature-archetype/0.0.1-SNAPSHOT/
```

### 3. Criar uma pasta de trabalho

```bash
mkdir work && cd work
```

Todos os cenários usam essa pasta como `<pasta de trabalho>`.

### Convenções

| Marcador | Significado |
|---|---|
| `<pasta de trabalho>` | pasta temporária onde o app é gerado |
| `<app>` | `<pasta de trabalho>/app-clientes` |
| `<contrato>` | caminho absoluto de um `contract.json` existente |
| `mvn` | Maven 3.9.16 com JDK 21 |
| `~` | pasta do usuário |

Os comandos usam sintaxe POSIX (família de sistemas operacionais parecidos com Unix/Linux; exemplo: Linux e macOS). No PowerShell, troque `cp`, `mkdir -p` e `find` pelos equivalentes e use aspas duplas nos exemplos de `curl`.

## Cenário 1 — geração parcial mínima

**Fase**: 1 (US1)  
**Objetivo**: provar que o parcial acrescenta exatamente 1 pacote a um app existente.

### Passos

1. Gerar o shell com uma funcionalidade:

```bash
mvn -B org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate \
  -DarchetypeGroupId=com.eda-archetype \
  -DarchetypeArtifactId=eda-archetype \
  -DarchetypeVersion=0.0.1-SNAPSHOT \
  -DgroupId=it.e2e -DartifactId=app-clientes -Dversion=0.0.1-SNAPSHOT \
  -Dpackage=it.e2e \
  -Dentity_name=Cliente -Dentity_package_name=cliente \
  -Denable_custom_entity_attributes=true \
  "-Dcustom_entity_attributes_list=Long:id,String:nome" \
  -Denable_jwt_authentication=false \
  -Denable_folder_src_test_java=true \
  -Dentity_contract_file_path=<contrato> \
  -DoutputDirectory=<pasta de trabalho> -DinteractiveMode=false
```

2. Acrescentar a segunda funcionalidade:

```bash
mvn -B org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate \
  -DarchetypeGroupId=com.eda-archetype \
  -DarchetypeArtifactId=eda-feature-archetype \
  -DarchetypeVersion=0.0.1-SNAPSHOT \
  -DgroupId=it.e2e -DartifactId=__eda_partial_sentinel__ -Dversion=0.0.1-SNAPSHOT \
  -Dpackage=it.e2e -DoutputDirectory=<app> -DinteractiveMode=false \
  -Dentity_name=Produto -Dentity_package_name=produto
```

3. Conferir a árvore:

```bash
ls <app>/src/main/java/it/e2e/
```

### Esperado

- `cliente/` e `produto/` existem.
- `produto/` tem 4 arquivos `.java`.
- Nenhuma pasta `__eda_partial_sentinel__`.
- Nenhum `pom.xml` novo.
- Nenhum `ApiStarter.java` novo.
- Nenhuma pasta `config` dentro de `produto/`.

### Se falhar

| Sintoma | Causa provável |
|---|---|
| Pasta `__eda_partial_sentinel__` criada | `outputDirectory` não aponta para a raiz do app ou o `pom.xml` não existe; apague a pasta antes de repetir |
| Pasta `__eda_partial_sentinel__` já existia | uma execução anterior falhou; apague a pasta, senão o plugin gera dentro dela |
| Arquivos no lugar errado | `-Dpackage` diferente do pacote empacotado no shell |
| `OutputFileExists` | já existe arquivo com o mesmo nome; o plugin não sobrescreve |

## Cenário 2 — interface de 9 opções

**Fase**: 2 (US2)  
**Objetivo**: provar que o parcial declara apenas opções existentes.

### Passos

1. Contar as opções do parcial:

```bash
grep -c '<requiredProperty>' feature-archetype/src/main/resources/META-INF/maven/archetype-metadata.xml
```

2. Contar as opções do shell:

```bash
grep -c 'name=' src/main/resources/META-INF/maven/archetype_metadata_required_properties/*.xml
```

3. Rodar a suíte de definição:

```bash
mvn -B test "-Dtest=PartialModuleDefinitionTest"
```

### Esperado

- Parcial: 9 opções.
- Shell: 35 opções.
- Parcial: 2 conjuntos de arquivos.
- Shell: 18 conjuntos.
- Nenhuma opção nova.
- `entity_package_name` do parcial com `^[a-z][a-z0-9_]*$`.

## Cenário 3 — POM mínimo e fronteira do merge

**Fase**: 3 (US3)  
**Objetivo**: provar que o POM da aplicação não ganha o build do módulo.

### Passos

1. Copiar o POM antes:

```bash
cp <app>/pom.xml <pasta de trabalho>/pom-antes.xml
```

2. Executar o Cenário 1.

3. Comparar as seções:

```bash
grep -E '<(properties|dependencies|build|profiles|reporting|distributionManagement)>' <app>/pom.xml
```

4. Contar POMs:

```bash
find <app> -name pom.xml | wc -l
```

### Esperado

- 1 POM.
- 0 seções do módulo.
- GAV da aplicação igual ao anterior.
- Build do módulo presente apenas em `feature-archetype/pom.xml`.

## Cenário 4 — modelos completos

**Fase**: 4 (US4)  
**Objetivo**: provar entidade, CRUD e endpoints com e sem Lombok.

### Passos

1. Gerar com Lombok desligado:

```bash
mvn -B org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate \
  -DarchetypeGroupId=com.eda-archetype \
  -DarchetypeArtifactId=eda-feature-archetype \
  -DarchetypeVersion=0.0.1-SNAPSHOT \
  -DgroupId=it.e2e -DartifactId=__eda_partial_sentinel__ -Dversion=0.0.1-SNAPSHOT \
  -Dpackage=it.e2e -DoutputDirectory=<app> -DinteractiveMode=false \
  -Dentity_name=Produto -Dentity_package_name=produto \
  -Denable_custom_entity_attributes=true \
  "-Dcustom_entity_attributes_list=Long:id,String:nome" \
  -Denable_lombok_support=false
```

2. Conferir os métodos de acesso:

```bash
grep -E 'public .* get|set' <app>/src/main/java/it/e2e/produto/Produto.java
```

3. Gerar de novo numa cópia, agora com Lombok ligado, e compilar:

```bash
mvn -B -f <app>/pom.xml clean compile
```

### Esperado

- 4 arquivos em `produto/`.
- Com Lombok desligado, getters e setters explícitos.
- Com Lombok ligado, anotações e compilação verde.
- 0 pasta `config` na funcionalidade.
- 0 autenticação nova.

## Cenário 5 — contrato por funcionalidade

**Fase**: 5 (US5)  
**Objetivo**: provar que cada funcionalidade tem seu próprio contrato.

### Passos

1. Gerar Cliente com contrato (Cenário 1).
2. Gerar Produto com outro contrato.
3. Listar os contratos:

```bash
find <app>/src/test/resources -name contract.json
```

4. Conferir o contrato antigo:

```bash
find <app>/src/test/resources -path '*contracts/contract.json'
```

### Esperado

- `it/e2e/cliente/contract/contract.json`.
- `it/e2e/produto/contract/contract.json`.
- 0 resultado no caminho antigo.
- Contrato de Cliente byte a byte igual ao anterior.

## Cenário 6 — derivação única do caminho

**Fase**: 6 (US6)  
**Objetivo**: provar que persistência, testes de esquema e retenção concordam.

### Passos

1. Gerar uma funcionalidade com `entity_package_name=produto`.
2. Listar contrato e testes:

```bash
find <app>/src/test -path '*produto*' -name '*.json'
find <app>/src/test -path '*produto/contract*' -name '*.java'
```

3. Gerar outra com `entity_package_name=catalogo` no mesmo app.
4. Repetir a listagem para `catalogo`.

### Esperado

- Cada funcionalidade tem 1 contrato no próprio pacote.
- Cada funcionalidade tem 10 arquivos de contrato em `src/test/java`.
- Nenhum arquivo em `src/test/resources/contracts/`.
- Nenhum caminho montado em dois lugares diferentes.

## Cenário 7 — pós-processador próprio e log

**Fase**: 7 (US7)  
**Objetivo**: provar a raiz e o controle de log.

### Passos

1. Gerar com log ligado:

```bash
mvn ... -Deda.feature.post.generate.log=true
```

2. Gerar com log desligado:

```bash
mvn ... -Deda.feature.post.generate.log=false
```

3. Conferir a raiz:

```bash
ls <app>/src/main/java/it/e2e/
```

### Esperado

- Log ligado: linhas de rastreio do pós-processador.
- Log desligado: sem linhas de rastreio.
- Nenhum erro nos dois casos.
- Nenhuma pasta com o nome do sentinela.
- Nenhuma opção não declarada lida.

## Cenário 8 — guarda de pacote e limpeza

**Fase**: 8 (US8)  
**Objetivo**: provar que uma aplicação incompatível não recebe resíduo.

### Passos

1. Guardar uma cópia da árvore:

```bash
cp -r <app> <pasta de trabalho>/app-antes
```

2. Executar o parcial com `package` divergente:

```bash
mvn ... -Dpackage=br.com.outro -Dentity_name=Produto -Dentity_package_name=produto
```

3. Comparar:

```bash
diff -r <app> <pasta de trabalho>/app-antes
```

4. Repetir numa cópia sem `src/test/resources`.

### Esperado

- Falha com mensagem clara.
- 14 arquivos recém-gerados removidos.
- Diretórios vazios removidos.
- Nenhum arquivo pré-existente apagado.
- `diff` sem diferença.
- Nenhum arquivo de teste permanece; `src/test/java` não fica vazia para mascarar a ausência.

## Cenário 9 — migração do shell

**Fase**: 9 (US9)  
**Objetivo**: provar que o shell usa o caminho novo.

### Passos

1. Gerar o shell com contrato.
2. Conferir o caminho:

```bash
find <app>/src/test/resources -name contract.json
```

3. Rodar as suítes atualizadas:

```bash
mvn -B test "-Dtest=ContractTestLayoutTest,ContractSchemaTestGeneratorTest,SnippetContractSchemaTestTest"
```

4. Rodar a fixture de contrato isolada:

```bash
mkdir -p target/it-single
cp -r src/test/resources/projects/entity-contract target/it-single/
mvn -B clean integration-test "-Darchetype.test.projectsDirectory=target/it-single"
```

### Esperado

- Contrato em `it/e2e/cliente/contract/contract.json`.
- 0 referências ao caminho antigo no código e na documentação correntes.
- Fixture `entity-contract` verde.
- Documentação histórica intacta.

## Cenário 10 — validação de entrada

**Fase**: 10 (US10)  
**Objetivo**: provar que entradas inválidas falham cedo.

### Passos

1. Nome com ponto:

```bash
mvn ... -Dentity_name=Produto -Dentity_package_name=produto.fiscal
```

2. Nome simples:

```bash
mvn ... -Dentity_name=Produto -Dentity_package_name=produto
```

3. Sem atributos customizados:

```bash
mvn ... -Dentity_name=Produto -Dentity_package_name=produto \
  -Denable_custom_entity_attributes=false
```

### Esperado

- Nome com ponto: falha com a regra, o valor e a ação esperada; 0 resíduo.
- Nome simples: 1 pacote.
- Sem atributos: padrão `false`, sem lixo.
- 0 pasta com o nome do sentinela.

## Cenário 11 — suítes e fixture do parcial

**Fase**: 11 (US11)  
**Objetivo**: provar que as verificações automáticas protegem o contrato.

### Passos

1. Rodar as suítes do parcial:

```bash
mvn -B test "-Dtest=Partial*Test"
```

2. Rodar a suíte que consome a fixture:

```bash
mvn -B test "-Dtest=PartialPostProcessorBehaviorTest"
```

3. Conferir as contagens planejadas:

```bash
cat src/test/resources/partial/partial-feature/expected-tree.txt
```

4. Introduzir uma alteração indevida no descritor (por exemplo, remover uma opção) e repetir:

```bash
mvn -B test "-Dtest=PartialModuleDefinitionTest"
```

### Esperado

- Suítes verdes no estado correto.
- Fixture com 1 pacote, 4 arquivos principais, 10 de contrato e 1 contrato.
- A alteração indevida faz a suíte falhar.

## Cenário 12 — ponta a ponta e CI

**Fase**: 12 (US12)  
**Objetivo**: provar o fluxo completo numa aplicação real.

### Passos

1. Gerar o shell com Cliente (Cenário 1), com `Long:id,String:nome` e um contrato de Cliente.
2. Acrescentar Produto (Cenário 4), com `Long:id,String:nome` e um contrato de Produto diferente.
3. Compilar e testar:

```bash
mvn -B -f <app>/pom.xml clean test
```

4. Empacotar:

```bash
mvn -B -f <app>/pom.xml package -DskipTests
```

5. Subir o app em porta livre com H2 em memória:

```bash
java -jar <app>/target/app-clientes-0.0.1-SNAPSHOT.jar \
  --server.port=0 \
  --spring.datasource.url=jdbc:h2:mem:eda
```

6. Chamar as duas rotas (troque `<porta>` pela porta escolhida):

```bash
curl -X POST http://localhost:<porta>/api/clientes -H "Content-Type: application/json" -d '{"nome":"Maria"}'
curl -X POST http://localhost:<porta>/api/produtos -H "Content-Type: application/json" -d '{"nome":"Cadeira"}'
curl http://localhost:<porta>/api/clientes
curl http://localhost:<porta>/api/produtos
```

7. Rodar o cenário combinado automatizado:

```bash
mvn -B test "-Deda.combined=true"
```

8. Rodar a ordem do CI:

```bash
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B -f feature-archetype/pom.xml clean install
mvn -B test "-Deda.combined=true"
mvn -B clean integration-test
mvn -B test "-Deda.verify.installed.jar=true"
```

### Esperado

- 1 pacote novo; 0 aplicação, POM, entrada ou autenticação duplicados.
- `mvn test` verde no app.
- `POST` devolve o registro criado; `GET` devolve a lista nas duas rotas.
- Processo encerrado no `finally`; nenhum processo órfão.
- CI verde na ordem indicada.

## Checklist final de aceite

| Item | Esperado |
|---|---:|
| Pacotes novos por execução | 1 |
| Aplicações novas | 0 |
| POMs novos | 0 |
| Entradas novas | 0 |
| Autenticações novas | 0 |
| Contratos por funcionalidade | 1 |
| Contratos no local antigo | 0 |
| Arquivos removidos pela guarda em falha | 14 |
| Arquivos pré-existentes apagados pela guarda | 0 |
| Pastas com o nome do sentinela | 0 |
| Opções do parcial | 9 |
| Conjuntos do parcial | 2 |
| Opções do shell | 35 |
| Conjuntos do shell | 18 |
| Referências ao caminho antigo no código e docs correntes | 0 |
| Documentos históricos alterados | 0 |
| Mapa do projeto alterado | 0 |
