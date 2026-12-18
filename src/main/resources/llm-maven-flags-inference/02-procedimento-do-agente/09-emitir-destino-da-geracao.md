**Sequência**: `02-procedimento-do-agente/08-emitir-coordenadas-do-application-name.md` → `02-procedimento-do-agente/09-emitir-destino-da-geracao.md` → `03-regras-de-formacao-do-contrato/04-extrair-atributos.md`
**Entradas**: `coordenadas_modulo`; `modulo_resolvido`; `destino_validado`
**Entrega**: `output_directory`
**Paradas**: `STOP-IN-04`, `STOP-CONF-01`, `STOP-CONF-02`
**Referências normativas**: `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Emitir o destino da geração na propriedade nativa

## 1. Propriedade nativa

O destino vai **sempre** na propriedade `outputDirectory` da linha de comando, com o caminho absoluto confirmado no spec. A propriedade é nativa do plugin de geração de archetype e **não** é uma flag do catálogo.

- O valor precisa ser um caminho absoluto. Caminho relativo, caminho com `~` ou com sinalização de fim de arquivo é recusado com aviso. Pare com `STOP-IN-04`.
- Use barras normais (`/`) no valor emitido, mesmo no Windows. O caminho do destino é normalizado para barras normais antes de comparar e de emitir.
- Sem barra final e sem quebra de linha. Normalize espaços e barra final antes de comparar e de emitir.
- Destino dentro da árvore do archetype é proibido, sem exceção. Pare com `STOP-IN-04`.
- Não use caminho absoluto de usuário ou de máquina no procedimento.
- O módulo nasce em `<destino>/<artifactId>`; não existe movimentação posterior.

## 2. Confirmações do destino

Antes de montar a command line, confirme o destino:

- o destino vem da marcação `PASTA DE DESTINO` do spec — nunca do contrato;
- o destino é absoluto e está fora da árvore do archetype;
- exiba o destino absoluto ao operador **antes de executar**, junto do resultado da validação;
- se o destino estiver dentro da árvore do archetype, recuse com aviso e pergunte onde fica o destino; se o operador insistir, finalize o fluxo com `STOP-IN-04`;
- se a pasta de destino ainda não existir, pare com `STOP-CONF-01` e pergunte uma vez exibindo o caminho completo; ofereça criar a pasta, escolher outra pasta ou cancelar. Só crie após a confirmação;
- se já existir um módulo com o mesmo nome do artefato, pare com `STOP-CONF-02`. Ofereça "sobrescrever o módulo", "manter o existente e encerrar" ou "escolher outro destino". Nunca apague nada por conta própria.

## 3. Consumidores

- `02-procedimento-do-agente/10-montar-comando-maven-com-flags-validadas.md` emite `-DoutputDirectory`.
- `02-procedimento-do-agente/12-verificar-diretorio-pacote-contrato-e-build.md` valida o diretório gerado.
- `02-procedimento-do-agente/13-classificar-entregaveis-e-emitir-relatorio.md` relata o destino.
