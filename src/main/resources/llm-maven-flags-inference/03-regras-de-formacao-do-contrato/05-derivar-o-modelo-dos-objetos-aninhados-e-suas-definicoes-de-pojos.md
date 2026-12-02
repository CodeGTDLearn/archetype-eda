**Sequência**: `03-regras-de-formacao-do-contrato/04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md` → `03-regras-de-formacao-do-contrato/05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md` → `03-regras-de-formacao-do-contrato/06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md`
**Entradas**: `tipos_resolvidos`; `atributos_derivados`
**Entrega**: `modelo_aninhado`
**Paradas**: Nenhuma
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Derivar o modelo dos objetos aninhados e suas definições de POJOs

## 1. Objetos aninhados

Um objeto JSON sem tipo declarado vira um POJO.

- O POJO vive em `<package>.<entity_package_name>.nested`.
- A entidade referencia o POJO pelo tipo totalmente qualificado (`<package>.<entity_package_name>.nested.<Tipo>`) e marca o campo com `@Transient`.
- O POJO é gerado apenas quando o tipo aparece em `custom_entity_attributes_list`.

### 1.1 Nome do POJO

O nome é o PascalCase da chave, com acentos normalizados:

```text
endereco -> Endereco
endereço -> Endereco
endereco_complemento -> EnderecoComplemento
```

Um nome que colide com palavra reservada recebe o sufixo `Type`:

```text
class -> ClassType
```

Um nome que começa com dígito recebe o prefixo `Type`.

### 1.2 Campos do POJO

- Os nomes dos campos são as chaves do contrato, normalizadas para camelCase.
- Nomes inválidos são descartados com aviso.
- Nomes duplicados recebem sufixo `_2`, `_3`, ...
- A ordem é a ordem do contrato.
- O pai é emitido antes do filho.

### 1.3 Profundidade

- A entidade é a geração 1.
- Um objeto de topo é a geração 2.
- O limite é 25 gerações por cadeia.
- A geração 26 e seguintes caem em `String` com aviso.

### 1.4 Objetos inválidos

Caem em `String` com aviso:

- objeto vazio;
- nome de tipo inválido;
- nenhum campo válido;
- profundidade acima do limite.

## 2. Interação com a entidade

Um tipo aninhado só chega ao projeto quando aparece em `custom_entity_attributes_list`.

- `Endereco` em `Endereco:endereco` → POJO gerado.
- `Endereco` fora da lista → POJO não gerado.

Não gere POJO órfão.
