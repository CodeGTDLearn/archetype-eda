**Sequência**: `07-atributos-e-tipos-do-contrato/05-resolver-enums.md` → `07-atributos-e-tipos-do-contrato/06-resolver-imports.md` → `07-atributos-e-tipos-do-contrato/07-derivar-pojos-de-objetos-aninhados.md`
**Entradas**: `tipos_resolvidos`; `enums_resolvidos`
**Entrega**: `imports_resolvidos`
**Paradas**: Nenhuma
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Resolver os imports e FQNs dos tipos do projeto

## 1. Imports e FQNs

- `none` quando não houver tipo do projeto com pacote.
- Cada FQN aparece uma vez.
- O template emite um `import` por FQN.
- O import do próprio pacote da entidade é omitido pelo template.
- Dois tipos com o mesmo nome simples e pacotes diferentes geram aviso (exibido no bloco `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` quando o switch estiver ligado): a entidade pode não compilar.
