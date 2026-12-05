# Contract: Derivação dos 14 Modelos

**Feature**: `021-c2-modular-monolith-domain-part3-single-source-templates`
**Plan**: [../plan.md](../plan.md)
**Research**: [../research.md](../research.md)
**Data model**: [../data-model.md](../data-model.md)

## 1. Entradas

| Entrada | Padrão | Descrição |
|---|---|---|
| `shellRoot` | `<módulo>/../src/main/resources/archetype-resources` | Árvore do shell que contém os 14 modelos. |
| `outputRoot` | `<módulo>/target/generated-resources` | Diretório que recebe `archetype-resources/...` com os 14 modelos derivados. |
| `eda.shell.archetype.resources` | vazio | Substitui o `shellRoot` quando informado. |
| `eda.partial.derived.resources` | vazio | Substitui o `outputRoot` quando informado. |

O módulo é `feature-archetype/`. A resolução do módulo segue a mesma ideia do compositor: usa `project.basedir` quando o plugin expõe; senão, procura `feature-archetype/` a partir do diretório atual.

**Pré-condição**: a árvore do shell existe e contém os 14 modelos. A ordem shell → parcial é obrigatória para a geração completa; a derivação lê a árvore do shell, não o JAR instalado. Se a árvore do shell não existir, a derivação falha com mensagem clara. A violação da ordem de instalação (parcial antes do shell) é detectada pelo cenário combinado e pelo CI, que instalam o shell primeiro.

## 2. Saídas

O diretório de saída recebe exatamente:

```text
archetype-resources/
├── src/main/java/__entity_package_name__/
│   ├── __entity_name__.java
│   ├── __entity_name__Controller.java
│   ├── __entity_name__Repository.java
│   └── __entity_name__Service.java
└── src/test/java/__entity_package_name__/contract/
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

O POM mínimo (`archetype-resources/pom.xml`) não é produzido pela derivação; ele continua sendo um recurso próprio do parcial.

## 3. Regra de cópia

- 13 modelos são copiados com `Files.copy(..., REPLACE_EXISTING)`.
- A cópia é byte a byte: nenhuma normalização de quebra de linha, codificação ou espaço.
- Os 13 são: controlador, repositório, serviço e os 10 modelos de contrato.
- O `ContractJson.java` é um dos 13; ele fica idêntico ao shell.
- A comparação de aceite é `bytes` iguais, não apenas texto igual.

## 4. Regra de transformação da entidade

A entidade é o único modelo transformado. O script aplica exatamente três mudanças, nesta ordem:

### 4.1 Reescrever a condição inicial dos acessórios do identificador

De:

```velocity
#if(${enable_lombok_support} == "false" && ${enable_custom_entity_attributes} == "true")
```

Para:

```velocity
#if(${enable_lombok_support} == "false")
```

A linha deve ocorrer exatamente uma vez antes do bloco de autenticação. A ocorrência posterior, no bloco de acessórios customizados, é preservada e não é reescrita.

### 4.2 Remover o bloco de campos e construtor de autenticação

Remover o trecho que começa em:

```velocity
#if(${enable_custom_entity_attributes} == "false")
```

e termina no `#end` que precede a linha em branco e o bloco do construtor sem argumentos:

```velocity
#if(${enable_lombok_support} == "false")
##
  public ${entity_name}(){
```

O trecho removido contém:

- `private String username;`
- `private String password;`
- o construtor `public ${entity_name}(Long ${id_field}, String username, String password)`.

A linha em branco depois do `#end` também é removida, para o bloco do construtor sem argumentos ficar imediatamente depois dos dois `##` que o antecedem.

### 4.3 Remover o bloco final de acessórios padrão

Remover o trecho que começa em:

```velocity
## uses de standard attributes / accessors + mutators: id, username and password
```

e termina no `#end` imediatamente antes do `}` final da classe. O trecho removido contém:

- os acessórios do identificador;
- `getUsername`, `setUsername`, `getPassword` e `setPassword`.

O `}` final da classe permanece. A linha em branco anterior ao comentário permanece.

### 4.4 Convenção de linha final

Depois das três mudanças, a entidade derivada deve terminar com exatamente uma quebra de linha CRLF (`\r\n`), que é a convenção do parcial. O `}` final é a última linha de conteúdo.

### 4.5 Resultado esperado

A entidade derivada é byte a byte igual à entidade atual do parcial. Isso é a prova de regressão da Fase 1: a fonte única não muda o que o parcial gera, apenas de onde vem o modelo.

## 5. Validação dos trechos obrigatórios

Antes de transformar, o script valida que cada marcador ocorre exatamente uma vez:

| Marcador | Onde | Falha |
|---|---|---|
| `#if(${enable_lombok_support} == "false" && ${enable_custom_entity_attributes} == "true")` | Condição inicial dos acessórios (antes do bloco de autenticação); a ocorrência posterior, no bloco de acessórios customizados, é preservada | Deve haver 1 ocorrência antes e 1 depois do bloco de autenticação. Se a contagem mudar, o shell mudou a condição e a derivação não pode continuar. |
| `#if(${enable_custom_entity_attributes} == "false")` | Início do bloco de autenticação | O bloco de autenticação sumiu ou foi duplicado. |
| `## uses de standard attributes / accessors + mutators: id, username and password` | Início do bloco final de acessórios | O bloco final sumiu ou foi duplicado. |
| `#end` seguido de `}` final | Fim do bloco final | O fechamento da classe mudou. |

A validação da condição inicial é sensível ao contexto: a primeira ocorrência (antes do bloco de autenticação) é reescrita; a segunda (no bloco de acessórios customizados, depois do bloco de autenticação) é preservada. Por isso a regra aceita exatamente duas ocorrências totais, uma de cada lado, em vez de exigir uma única ocorrência global.

A validação também confere:

- os 14 arquivos existem na origem;
- a condição inicial ocorre uma vez antes do bloco de autenticação e a ocorrência dos acessórios customizados ocorre uma vez depois dele;
- a entidade tem o `}` final;
- a saída pode ser limpa e escrita.

## 6. Mensagens de falha

As mensagens devem dizer a regra, o caminho examinado e a ação esperada. Exemplos:

```text
Shell archetype resources not found at <path>.
Build the shell first (mvn -B clean install "-Darchetype.test.skip=true")
and run the partial build from the repository root.
```

```text
Shared model <relative> not found in the shell source <path>.
The shell tree is incomplete; restore the model before building the partial.
```

```text
Required marker '<marker>' occurs <n> times in <file>; expected exactly 1.
The shell template changed; update contracts/derivation-contract.md
before building the partial.
```

Para a condição inicial dos acessórios, a mensagem distingue as ocorrências: informa quantas aparecem antes e depois do bloco de autenticação e exige exatamente uma de cada lado.

```text
Cannot clean the derived output <path>.
Remove the stale directory and run the partial build again.
```

## 7. Determinismo

- A ordem dos 14 caminhos é fixa.
- A saída é limpa antes de escrever.
- Não há data, hora, número aleatório ou ordem de diretório.
- Duas execuções com a mesma origem produzem os mesmos bytes.
- A derivação não escreve na árvore do shell.
- A derivação não lê o `target/` do shell.

## 8. Exemplo de transformação

**Antes (shell)**:

```velocity
#if(${enable_lombok_support} == "false" && ${enable_custom_entity_attributes} == "true")
  public Long get${id_suffix}() {
    return this.${id_field};
  }
#end

#if(${enable_custom_entity_attributes} == "false")
  private String username;
  private String password;

  #if(${enable_lombok_support} == "false")
  public ${entity_name}(Long ${id_field}, String username, String password) {
    this.${id_field} = ${id_field};
    this.username = username;
    this.password = password;
  }
  #end
#end
```

**Depois (parcial)**:

```velocity
#if(${enable_lombok_support} == "false")
  public Long get${id_suffix}() {
    return this.${id_field};
  }
#end
```

## 9. Aceite

- [ ] Uma execução produz 14 arquivos.
- [ ] 13 arquivos são byte a byte idênticos ao shell.
- [ ] A entidade é byte a byte idêntica à entidade atual do parcial.
- [ ] A entidade não tem usuário, senha, construtor de três argumentos nem acessórios de usuário e senha.
- [ ] A condição inicial dos acessórios é a do parcial.
- [ ] A entidade termina com CRLF.
- [ ] O `ContractJson.java` é byte a byte idêntico ao shell.
- [ ] Remover ou alterar um marcador faz a derivação falhar com mensagem clara.
- [ ] A árvore do shell não é alterada.
- [ ] A execução é determinística.

## 10. Fora deste contrato

- Renderizar os modelos com Velocity.
- Criar opção nova.
- Migrar projeto já gerado.
- Comparar as saídas geradas byte a byte (Fase 4 do roadmap).
- Unificar o POM mínimo com o POM do shell.
- Compartilhar as 3 peças de autenticação do shell.
