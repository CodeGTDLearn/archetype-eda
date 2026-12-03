**Sequência**: `03-regras-de-formacao-do-contrato/01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md` → `03-regras-de-formacao-do-contrato/02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md` → `02-procedimento-do-agente/03-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md`
**Entradas**: `chaves_classificadas`; `spec_validada`
**Entrega**: `entidade_resolvida`
**Paradas**: `STOP-DER-01`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Resolver o nome e o pacote da entidade a partir do contrato e do spec

## 1. Entradas

- Spec: tipo de módulo, application name, package base resolvido em `01/00`, use-case, contrato JSON e pasta de destino da geração, na marcação `PASTA DE DESTINO`.
- Catálogo de flags do JAR: usado para separar flags de campos de negócio.
- Contrato JSON: pode declarar `attributes`, `fields` ou campos de negócio no topo.

O package base nunca vem do contrato. O contrato pode ter uma chave `package`, mas ela é meta-chave e não substitui o `-Dpackage` do spec.

## 2. Nome da entidade

Antes de resolver o nome, confirme que o contrato existe e é objeto JSON.

Se não for, pare com STOP-IN-02 pelo Gate B de `01/00` §0. Não infira o nome pelo use-case e não use default.

Resolva o nome nesta ordem:

1. `entity_name` no contrato.
2. `entityName` no contrato.
3. `entity` no contrato.
4. Inferência a partir do use-case.
5. Default do catálogo (`MyEntity`).

Regras:

- O valor explícito vence qualquer inferência.
- O valor inferido do use-case precisa ser justificado.
- O default só entra quando o use-case **não trouxer nenhum nome** de entidade: use-case vazio de nome, sem candidato único.
- Se o use-case trouxer **mais de um** nome candidato, pare com STOP-DER-01 e pergunte. Faça o mesmo quando não der para inferir a entidade principal.
- Nunca use `MyEntity` silenciosamente: quando o default for aplicado, registre-o na proveniência como `DEFAULT` e notifique o operador.
- O nome final deve satisfazer `^[A-Z][a-zA-Z0-9_]+$`.

Se o contrato não trouxer o nome e o use-case for ambíguo, pare com STOP-DER-01 e pergunte.

## 3. Pacote da entidade

1. Se o contrato declarar `entity_package_name`, use o valor explícito.
2. Caso contrário, derive de `entity_name` em minúsculas.
3. O valor final deve satisfazer `^[a-z][a-z0-9_.]+$`.
4. Nunca use `myentity` silenciosamente.

Exemplos:

| Entidade | `entity_package_name` |
|---|---|
| `Cliente` | `cliente` |
| `PedidoItem` | `pedidoitem` |

O package base já foi resolvido em `01/00` §2.1. Não derive novamente.

O valor explícito de `entity_package_name` no contrato vence a derivação de `entity_name`.

O pacote completo da entidade é:

```text
<package base resolvido>.<entity_package_name>
```

## 4. Propriedades obrigatórias

### 4.1 `entity_name`

- PascalCase.
- Deve satisfazer a regex do catálogo.
- Não use `MyEntity` silenciosamente.
- Se o contrato não trouxer o nome e o use-case for ambíguo, pergunte.

### 4.2 `entity_package_name`

- Minúsculas.
- Derivado de `entity_name`, salvo valor explícito no contrato.
- Deve satisfazer a regex do catálogo.
- Não use `myentity` silenciosamente.
- Passe explicitamente, inclusive ao operar o archetype direto.
