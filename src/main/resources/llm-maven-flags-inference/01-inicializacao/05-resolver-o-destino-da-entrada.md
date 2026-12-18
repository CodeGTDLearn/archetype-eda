**Sequência**: `01-inicializacao/04-validar-o-contrato-de-entrada.md` → `01-inicializacao/05-resolver-o-destino-da-entrada.md` → `01-inicializacao/06-resolver-application-name.md`
**Entradas**: `contrato_validado`
**Entrega**: `destino_validado`
**Paradas**: `STOP-IN-04`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Resolver o destino de geração declarado no spec

## 1. Dono único

Este prompt é o dono único do destino como entrada.

Nenhum outro prompt decide o destino: quem precisa consome `destino_validado`.

## 2. Regra

- O destino vem da marcação `PASTA DE DESTINO` do spec — nunca do contrato.
- O destino precisa ser um caminho absoluto.
- Caminho relativo, caminho com `~` ou com sinalização de fim de arquivo é recusado com aviso. Pare com `STOP-IN-04`.
- Destino dentro da árvore do archetype é proibido de forma **absoluta**: não existe confirmação do operador que o autorize. Ao recusar, avise e pergunte onde fica o destino. Se o operador insistir que o destino é a própria pasta do archetype, finalize com `STOP-IN-04`. Se continuar sem informar um destino, faça o mesmo.
- Nunca presuma destino. Não use o diretório de trabalho corrente, a raiz do archetype, `src/`, `target/` ou pasta do próprio archetype.
- Uma sugestão de pasta temporária, fora da árvore do archetype, só pode ser aplicada após confirmação explícita do operador.
- Normalize espaços, barra final e barras invertidas antes de comparar; o formato de emissão do caminho é decidido em `02-procedimento-do-agente/09-emitir-destino-da-geracao.md`.

## 3. Consumidores

- `02-procedimento-do-agente/04-resolver-domain-root.md` e `02-procedimento-do-agente/05-resolver-domain-child-e-destino-do-dominio.md` usam o destino para resolver os caminhos do módulo.
- `02-procedimento-do-agente/09-emitir-destino-da-geracao.md` emite o destino na propriedade nativa `outputDirectory`.
- `02-procedimento-do-agente/13-verificar-modulo-gerado.md` e `02-procedimento-do-agente/16-emitir-relatorio-final.md` usam o destino na verificação e no relatório.
