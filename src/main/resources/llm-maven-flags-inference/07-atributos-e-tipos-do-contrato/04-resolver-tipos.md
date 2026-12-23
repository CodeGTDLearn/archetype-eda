**Sequência**: `07-atributos-e-tipos-do-contrato/03-serializar-atributos.md` → `07-atributos-e-tipos-do-contrato/04-resolver-tipos.md` → `07-atributos-e-tipos-do-contrato/05-resolver-enums.md`
**Entradas**: `atributos_derivados`; `catalogo`
**Entrega**: `tipos_resolvidos`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Resolver o sistema de tipos dos atributos

## 1. Tipo declarado

Quando o atributo declara `type`:

1. `java.lang` tem precedência.
2. Tipo do projeto é preservado.
3. Qualquer outro tipo é rejeitado com aviso (exibido no bloco `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` quando o switch estiver ligado) e o tipo é estimado pelo valor.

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

é rejeitado com aviso (exibido no bloco `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` quando o switch estiver ligado). O tipo volta a ser estimado pelo valor.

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
| objeto | derivado como POJO por `07/07` |
| array/lista | `String` |

Um objeto sem tipo declarado **não** é `String`: ele é derivado como POJO por `07/07`. A linha acima registra o destino final, não um `String` intermediário.

### 2.1 Valor `null`

`null` é aceito e vira `String`. Não existe tipo anulável no archetype:

- o valor `null` no contrato é tratado como a string vazia do tipo `String`;
- registre na proveniência (exibida no bloco `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` quando o switch estiver ligado) que o valor observado era `null` e que o tipo estimado é `String`;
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

## 4. Arrays e listas

A entidade não tem `List<T>`:

- tipo declarado `java.lang` + array → mantém o tipo declarado, com aviso;
- tipo do projeto + array sem constantes MAIÚSCULAS → `String`, com aviso;
- array sem tipo declarado e sem enum → `String`, com aviso.

Nunca invente uma coleção.
