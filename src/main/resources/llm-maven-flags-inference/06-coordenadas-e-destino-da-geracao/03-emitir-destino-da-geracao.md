**Sequência**: `06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md` → `06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md` → `07-atributos-e-tipos-do-contrato/01-extrair-atributos.md`
**Entradas**: `coordenadas_modulo`; `modulo_resolvido`; `destino_validado`
**Entrega**: `output_directory`
**Paradas**: `STOP-CONF-01`, `STOP-CONF-02`
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Emitir o destino da geração na propriedade nativa

## 1. Propriedade nativa

O destino vai **sempre** na propriedade `outputDirectory` da linha de comando.

- A propriedade é nativa do plugin de geração de archetype e **não** é uma flag do catálogo.
- O valor é o `destino_validado` entregue por `02-resolucao-das-entradas-do-spec/03-resolver-o-destino-da-entrada.md`; não valide o caminho de novo.
- Use barras normais (`/`) no valor emitido, mesmo no Windows, e sem barra final.
- Não use caminho absoluto de usuário ou de máquina no procedimento.
- O módulo nasce em `<destino>/<artifactId>`; não existe movimentação posterior.

## 2. Confirmações do destino

O bloco de confirmação do destino é exibido somente quando o switch `relatorio_pre_geracao_destino_absoluto_validado` estiver ligado no prompt inicial (leitura em `01/01` §6; padrão desligado).

Quando o switch estiver ligado, antes de montar a command line, confirme o destino:

- o destino vem da marcação `PASTA DE DESTINO` do spec — nunca do contrato;
- exiba o destino absoluto ao operador **antes de executar**, junto do resultado da validação.

Independentemente do switch, mantenha as paradas de confirmação:

- se a pasta de destino ainda não existir, pare com `STOP-CONF-01` e pergunte uma vez exibindo o caminho completo; ofereça criar a pasta, escolher outra pasta ou cancelar. Só crie após a confirmação;
- se já existir um módulo com o mesmo nome do artefato, pare com `STOP-CONF-02`. Ofereça "sobrescrever o módulo", "manter o existente e encerrar" ou "escolher outro destino". Nunca apague nada por conta própria.

## 3. Consumidores

- `09-montagem-do-comando-maven/01-montar-template-do-comando-maven.md` emite `-DoutputDirectory`.
- `11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md` valida o diretório gerado.
- `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` relata o destino.
