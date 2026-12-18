**Sequência**: `03-regras-de-formacao-do-contrato/08-resolver-enums.md` → `03-regras-de-formacao-do-contrato/09-resolver-imports.md` → `03-regras-de-formacao-do-contrato/10-derivar-pojos-de-objetos-aninhados.md`
**Entradas**: `tipos_resolvidos`; `enums_resolvidos`
**Entrega**: `imports_resolvidos`
**Paradas**: Nenhuma
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Resolver os imports e FQNs dos tipos do projeto

## 1. Imports e FQNs

- `none` quando não houver tipo do projeto com pacote.
- Cada FQN aparece uma vez.
- O template emite um `import` por FQN.
- O import do próprio pacote da entidade é omitido pelo template.
- Dois tipos com o mesmo nome simples e pacotes diferentes geram aviso: a entidade pode não compilar.
