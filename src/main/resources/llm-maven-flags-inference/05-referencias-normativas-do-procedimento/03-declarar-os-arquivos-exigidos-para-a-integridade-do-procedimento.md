# A3 — Arquivos exigidos para a integridade do procedimento

**Referência normativa**: A3
**Assunto**: `integridade`
**Consumidores**: `02-procedimento-do-agente/02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md`

## Regra de integridade

Antes de derivar, confirme que o JAR contém todos os arquivos listados no mapa do procedimento. O mapa é a única fonte do inventário e da ordem; este documento não repete os 29 caminhos.

O JAR também precisa conter, obrigatoriamente:

- `META-INF/maven/archetype-metadata.xml`;
- `META-INF/archetype-post-generate.groovy`;
- `archetype-resources/`.

Se qualquer item obrigatório faltar, pare com STOP-ENV-02 e reporte o JAR como incompleto.

## Regra de falha

- Arquivo obrigatório ausente → pare com STOP-ENV-02 e reporte.
- Arquivo opcional ausente → avise e siga usando o consolidado.

## Referência ao inventário

O inventário e a ordem global estão em `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`. Consulte o mapa; não mantenha uma segunda lista de caminhos.
