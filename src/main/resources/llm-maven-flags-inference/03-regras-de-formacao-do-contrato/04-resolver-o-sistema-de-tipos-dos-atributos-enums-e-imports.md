**Sequência**: `03-regras-de-formacao-do-contrato/03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md` → `03-regras-de-formacao-do-contrato/04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md` → `03-regras-de-formacao-do-contrato/05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md`
**Entradas**: `atributos_derivados`; `catalogo`
**Entrega**: `tipos_resolvidos`
**Paradas**: Nenhuma
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Resolver o sistema de tipos dos atributos, enums e imports

## 1. Tipo declarado

Quando o atributo declara `type`:

1. `java.lang` tem precedência.
2. Tipo do projeto é preservado.
3. Qualquer outro tipo é rejeitado com aviso e o tipo é estimado pelo valor.

### 1.1 Tipos de `java.lang`

Aceite o nome simples ou o FQN:

```text
String, Integer, Long, Double, Float, Short, Byte,
Boolean, Character, Number, Object, StringBuilder, StringBuffer
```

O FQN é reduzido ao nome simples. O template renderiza o tipo verbatim, sem import adicional.

### 1.2 Tipos do projeto

Um tipo do projeto:

- é um nome de classe (`^[A-Z][A-Za-z0-9_]*$`);
- não é `java.lang`;
- não é um tipo de `java.*`, `javax.*` ou `jakarta.*`;
- não é um nome JDK conhecido sem pacote (`List`, `Map`, `Set`, `Date`, `BigDecimal`, `UUID`, `Optional`, etc.);
- não contém generics (`<`, `>`) nem arrays (`[`).

O tipo do projeto é preservado pelo nome simples. O FQN viaja em `custom_entity_attribute_imports`.

Exemplos:

```text
br.com.clinica.convenio.Convenio -> Convenio
br.com.clinica.pedido.StatusPedido -> StatusPedido
```

### 1.3 Tipos rejeitados

Um tipo fora de `java.lang` e fora do projeto, por exemplo:

```text
java.time.Instant
java.util.List
List<String>
```

é rejeitado com aviso. O tipo volta a ser estimado pelo valor.

## 2. Estimativa pelo valor

Quando não há tipo declarado válido:

| Valor | Tipo |
|---|---|
| `true` / `false` | `Boolean` |
| inteiro que cabe em `int` | `Integer` |
| inteiro maior que `int` | `Long` |
| decimal | `Double` |
| string | `String` |
| `null` | `String` |
| objeto | derivado como POJO por `03/05` |
| array/lista | `String` |

Um objeto sem tipo declarado **não** é `String`: ele é derivado como POJO por `03/05`. A linha acima registra o destino final, não um `String` intermediário.

### 2.1 Valor `null`

`null` é aceito e vira `String`. Não existe tipo anulável no archetype:

- o valor `null` no contrato é tratado como a string vazia do tipo `String`;
- registre na proveniência que o valor observado era `null` e que o tipo estimado é `String`;
- um `null` não invalida o atributo: ele continua sendo um atributo derivado, com valor `null` no contrato materializado.

## 3. Nome do atributo com tipo do projeto

O tipo do projeto nomeia o atributo:

```text
Convenio -> convenio
StatusPedido -> statusPedido
EnderecoCliente -> enderecoCliente
```

- O nome derivado do tipo tem precedência; se já estiver em uso, o segundo atributo mantém o nome do contrato.
- A entidade nunca declara o mesmo campo duas vezes.

## 4. Enums

### 4.1 Sinais de enum

Um enum existe quando:

- um tipo do projeto tem valor textual (o valor observado);
- um tipo do projeto tem `enumValues` ou `values` explícitos;
- um campo sem tipo declarado tem um array não vazio de strings MAIÚSCULAS.

Um array vazio, misto, com minúsculas ou com não-strings não é enum. Ele cai em `String` com aviso.

### 4.2 Nome do enum

- Array de MAIÚSCULAS sem tipo declarado: o nome vem da chave do campo em PascalCase.
  - `status` → `Status`.
- Tipo do projeto declarado: o nome é o nome simples do tipo.
  - `StatusPedido` → `StatusPedido`.

### 4.3 Constantes

As constantes vêm de:

1. `enumValues`, quando presente;
2. `values`, quando `enumValues` não existir;
3. o próprio valor observado.

Cada constante é normalizada para um identificador Java válido:

- maiúsculas;
- caracteres não alfanuméricos viram `_`;
- o resultado deve satisfazer `^[A-Z][A-Z0-9_]*$`.

### 4.4 Pacote do enum

Regras de pacote:

- `Type` sem pacote → pacote da entidade.
- `Type` com pacote → pacote próprio.
- Enum de campo aninhado → marcador `nested.Type`, gerado em `<entity_package>.nested`.

Um arquivo de enum já existente não é sobrescrito; a geração é pulada com aviso.

## 5. Arrays e listas

A entidade não tem `List<T>`:

- tipo declarado `java.lang` + array → mantém o tipo declarado, com aviso;
- tipo do projeto + array sem constantes MAIÚSCULAS → `String`, com aviso;
- array sem tipo declarado e sem enum → `String`, com aviso.

Nunca invente uma coleção.

## 6. Imports e FQNs

- `none` quando não houver tipo do projeto com pacote.
- Cada FQN aparece uma vez.
- O template emite um `import` por FQN.
- O import do próprio pacote da entidade é omitido pelo template.
- Dois tipos com o mesmo nome simples e pacotes diferentes geram aviso: a entidade pode não compilar.
