**Sequência**: `03-regras-de-formacao-do-contrato/05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md` → `03-regras-de-formacao-do-contrato/06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md` → `03-regras-de-formacao-do-contrato/07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md`
**Entradas**: `modelo_aninhado`; `tipos_resolvidos`
**Entrega**: `flags_serializadas`
**Paradas**: Nenhuma
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Serializar as definições de tipos aninhados, enums e imports em flags

## 1. `contract_nested_type_definitions`

Formato:

```text
Tipo|Campo:Tipo,Campo:Tipo;Tipo|Campo:Tipo
```

Exemplo:

```text
Endereco|logradouro:String,numero:Integer;Contato|telefone:String,email:String
```

Regras:

- `none` quando não houver POJO referenciado pela entidade. Esse é o valor efetivo: o `none` é o `defaultValue` do catálogo, e a flag não é emitida na command line.
- A precedência do valor explícito está em `03/07`.
- Sem tipo aninhado referenciado, a flag não é emitida na command line. Registre-a na proveniência como `DEFAULT` com a nota `none`, e não a omita do relatório.
- A validação está em `03/08`. Se o valor derivado for rejeitado, use o default com aviso e nota de proveniência.

## 2. `custom_entity_attribute_imports`

Formato:

```text
fqn1,fqn2,fqn3
```

A semântica dos imports e FQNs está em `03/04` §6. A validação está em `03/08`.

## 3. `contract_enum_definitions`

Formato:

```text
Type:CONSTANT|CONSTANT;Type:CONSTANT
```

Exemplo:

```text
Status:ABERTO|PAGO|CANCELADO;Canal:WEB|APP
```

Regras de serialização:

- `none` quando não houver enum.
- Constantes na ordem de derivação.
- Constantes duplicadas são removidas.

As regras de pacote e de arquivo existente estão em `03/04` §4.4. A validação está em `03/08`.

## 4. Ordem de serialização

- Objetos: a ordem definida em `03/05` §1.2.
- Campos: a ordem definida em `03/05` §1.2.
- Enums: ordem de derivação.
- Imports: ordem de aparição nos atributos.
- Mesmo contrato → mesmas flags, byte a byte.
