**Sequência**: `03-regras-de-formacao-do-contrato/10-derivar-pojos-de-objetos-aninhados.md` → `03-regras-de-formacao-do-contrato/11-serializar-tipos-em-flags.md` → `03-regras-de-formacao-do-contrato/12-serializar-enums-em-flags.md`
**Entradas**: `modelo_aninhado`
**Entrega**: `nested_type_definitions`
**Paradas**: Nenhuma
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Serializar as definições de tipos aninhados em flag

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
- A precedência do valor explícito está em `03/14`.
- Sem tipo aninhado referenciado, a flag não é emitida na command line. Registre-a na proveniência como `DEFAULT` com a nota `none`, e não a omita do relatório.
- A validação está em `03/15`. Se o valor derivado for rejeitado, use o default com aviso e nota de proveniência.
