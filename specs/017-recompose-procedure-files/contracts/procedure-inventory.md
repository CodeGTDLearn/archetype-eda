# Contrato: Inventário e Propriedade do Procedimento

**Feature**: `017-recompose-procedure-files`
**Fonte de verdade**: [spec.md](../spec.md) e [plan.md](../plan.md)
**Data**: 2026-12-02

## Estado final

O procedimento tem 29 arquivos em cinco subpastas: 23 Markdown e 6 JSON, com distribuição 2 / 7 / 10 / 6 / 4.

## Inventário por pasta

As linhas abaixo são a ordem do inventário do mapa, não a ordem de execução.

| Linha | Caminho | Formato | Categoria |
|---|---|---|---|
| 1 | `01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md` | Markdown | prompt executável |
| 2 | `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md` | Markdown | documento de enquadramento |
| 3 | `02-procedimento-do-agente/01-definir-o-papel-do-agente-e-as-restricoes-de-interpretacao-e-execucao.md` | Markdown | documento de enquadramento |
| 4 | `02-procedimento-do-agente/02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md` | Markdown | prompt executável |
| 5 | `02-procedimento-do-agente/03-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md` | Markdown | prompt executável |
| 6 | `02-procedimento-do-agente/04-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md` | Markdown | prompt executável |
| 7 | `02-procedimento-do-agente/05-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md` | Markdown | prompt executável |
| 8 | `02-procedimento-do-agente/06-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md` | Markdown | prompt executável |
| 9 | `02-procedimento-do-agente/07-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md` | Markdown | prompt executável |
| 10 | `03-regras-de-formacao-do-contrato/01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md` | Markdown | prompt executável |
| 11 | `03-regras-de-formacao-do-contrato/02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md` | Markdown | prompt executável |
| 12 | `03-regras-de-formacao-do-contrato/03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md` | Markdown | prompt executável |
| 13 | `03-regras-de-formacao-do-contrato/04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md` | Markdown | prompt executável |
| 14 | `03-regras-de-formacao-do-contrato/05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md` | Markdown | prompt executável |
| 15 | `03-regras-de-formacao-do-contrato/06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md` | Markdown | prompt executável |
| 16 | `03-regras-de-formacao-do-contrato/07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md` | Markdown | prompt executável |
| 17 | `03-regras-de-formacao-do-contrato/08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md` | Markdown | prompt executável |
| 18 | `03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md` | Markdown | prompt executável |
| 19 | `03-regras-de-formacao-do-contrato/10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md` | Markdown | prompt executável |
| 20 | `04-templates-de-contrato/01-schema-contrato.json` | JSON | template de contrato |
| 21 | `04-templates-de-contrato/02-contrato-plano.json` | JSON | template de contrato |
| 22 | `04-templates-de-contrato/03-contrato-objetos-aninhados.json` | JSON | template de contrato |
| 23 | `04-templates-de-contrato/04-contrato-enums.json` | JSON | template de contrato |
| 24 | `04-templates-de-contrato/05-contrato-tipos-do-projeto.json` | JSON | template de contrato |
| 25 | `04-templates-de-contrato/06-contrato-attributes-explicito.json` | JSON | template de contrato |
| 26 | `05-referencias-normativas-do-procedimento/01-definir-o-vocabulario-controlado-das-mensagens-de-parada.md` | Markdown | referência normativa |
| 27 | `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md` | Markdown | referência normativa |
| 28 | `05-referencias-normativas-do-procedimento/03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md` | Markdown | referência normativa |
| 29 | `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md` | Markdown | referência normativa |

## Ordem global de execução

Esta é a única ordem aceita. Cada item usa o caminho completo do arquivo.

1. `01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md`
2. `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`
3. `02-procedimento-do-agente/01-definir-o-papel-do-agente-e-as-restricoes-de-interpretacao-e-execucao.md`
4. `02-procedimento-do-agente/02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md`
5. `03-regras-de-formacao-do-contrato/01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md`
6. `03-regras-de-formacao-do-contrato/02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md`
7. `02-procedimento-do-agente/03-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md`
8. `03-regras-de-formacao-do-contrato/03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md`
9. `03-regras-de-formacao-do-contrato/04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md`
10. `03-regras-de-formacao-do-contrato/05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md`
11. `03-regras-de-formacao-do-contrato/06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md`
12. `03-regras-de-formacao-do-contrato/07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md`
13. `03-regras-de-formacao-do-contrato/08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md`
14. `03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md`
15. `02-procedimento-do-agente/04-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md`
16. `03-regras-de-formacao-do-contrato/10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md`
17. `02-procedimento-do-agente/05-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md`
18. `02-procedimento-do-agente/06-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md`
19. `02-procedimento-do-agente/07-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md`

## Matriz de propriedade

Uma regra só pode ser definida pelo dono indicado. Os demais arquivos apenas a referenciam.

| Regra | Dono | Consumidores principais |
|---|---|---|
| Validação da entrada, Gates A–D, contrato de parada e template canônico | `01/00` | `02/03`, `02/04`, `02/05`, `02/06`, `02/07` |
| Inventário e ordem global | `01/01` | `01/00`, `02/01`, `02/07` |
| Papel e restrições de interpretação do agente | `02/01` | todos os prompts |
| Localização do archetype e carga do catálogo | `02/02` | `02/03`, `02/04`, `02/05` |
| Coordenadas do módulo, destino e parâmetros nativos | `02/03` | `02/04`, `02/05`, `02/07` |
| Template completo `mvn ...:generate` e command line | `02/04` | `02/05` |
| Execução da geração | `02/05` | `02/06` |
| Verificação do diretório, pacote, cópia do contrato e build | `02/06` | `02/07` |
| Classificação dos entregáveis e relatório final | `02/07` | fim da cadeia |
| Classificação das chaves | `03/01` | `03/02`, `03/03`, `03/05` |
| Nome e pacote da entidade | `03/02` | `03/03`, `03/04` |
| Regra normativa do id | `03/03` | `03/04`, `03/05` |
| Sistema de tipos, enums, imports e FQNs | `03/04` | `03/05`, `03/06` |
| Modelo dos objetos aninhados e ordem dos objetos | `03/05` | `03/06` |
| Três formatos serializados e ordem de serialização | `03/06` | `02/04`, `03/07` |
| Precedência, allowlist de inferência e conflitos | `03/07` | `03/08`, `03/10` |
| Regex, tabela crítica sob `### 1.1 Flags críticas` e coerência | `03/08` | `03/09`, `03/10` |
| Materialização, caminho e cópia do contrato | `03/09` | `02/04`, `02/06` |
| Proveniência e fontes descartadas | `03/10` | `02/07` |
| Vocabulário controlado (20 termos) | A1 | A2, `01/00` |
| Catálogo de paradas (18 códigos e 18 mensagens) | A2 | todos os prompts |
| Integridade e artefatos externos obrigatórios | A3 | `02/02` |
| Políticas de fontes da verdade, proibições, determinismo e segurança | A4 | todos os prompts |

## Arquivos removidos

- `01-inicializacao/00-entry-point.md`
- `01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-leitura.md`
- `02-procedimento-do-agente/01-papel-e-restricoes-do-agente.md`
- `02-procedimento-do-agente/02-localizar-e-ler-o-archetype.md`
- `02-procedimento-do-agente/03-regras-obrigatorias-de-geracao.md`
- `02-procedimento-do-agente/04-fluxo-de-execucao-e-verificacao.md`
- `02-procedimento-do-agente/05-entregaveis-e-relatorios.md`
- `03-regras-de-formacao-do-contrato/01-derivar-a-entidade-do-contrato.md`
- `03-regras-de-formacao-do-contrato/02-resolver-tipos-e-enums.md`
- `03-regras-de-formacao-do-contrato/03-derivar-flags-de-tipos-aninhados.md`
- `03-regras-de-formacao-do-contrato/04-aplicar-precedencia-e-validacao.md`
- `03-regras-de-formacao-do-contrato/05-materializar-e-emitir-o-contrato.md`
- `03-regras-de-formacao-do-contrato/06-relatar-proveniencia.md`

## Regras de aceite

- 29 arquivos, 23 Markdown e 6 JSON.
- Distribuição 2 / 7 / 10 / 6 / 4.
- 17 prompts executáveis e 2 documentos de enquadramento.
- 4 referências normativas.
- 0 redirects, stubs ou cópias.
- 0 ocorrências operacionais dos 13 nomes antigos.
- 6 JSON com hash idêntico ao estado inicial.
