**Sequência**: `02-procedimento-do-agente/02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md` → `03-regras-de-formacao-do-contrato/01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md` → `03-regras-de-formacao-do-contrato/02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md`
**Entradas**: `contrato_validado`; `catalogo`
**Entrega**: `chaves_classificadas`
**Paradas**: Nenhuma
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md`; `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md`

# Classificar as chaves do contrato em flags, metadados e atributos de negócio

## 1. Separação do contrato

- Chave que existe no catálogo → flag.
- `entityName`, `entity`, `package`, `description`, `attributes`, `fields` → meta-chave.
- Qualquer outra chave de topo → campo de negócio.

Atenção:

- `entity_name` é flag e também fonte do nome da entidade.
- `entity_package_name` é flag.
- `package` no contrato é meta; o package base vem do spec.

## 2. Campos de negócio

Quando não há `attributes` nem `fields`, use as chaves de topo que:

- não existem no catálogo de flags;
- não são meta-chaves (`entityName`, `entity`, `package`, `description`, `attributes`, `fields`).

A marcação `PASTA DE DESTINO` não é chave de contrato: ela pertence ao spec e nunca vira atributo da entidade. A lista de meta-chaves permanece exatamente a acima.

Atenção:

- `entity_name` é flag; ela não vira atributo.
- `entity_package_name` é flag; ela não vira atributo.
- Chaves de negócio viram atributos, mesmo que o valor seja um objeto ou um array.

## 3. Flags não definidas no catálogo

Uma chave do contrato que não existe no catálogo é campo de negócio, não flag.

- Ela pode virar atributo.
- Ela nunca vira `-D` solto.
- Se o contrato tentar impor uma flag inexistente, ignore com aviso.
