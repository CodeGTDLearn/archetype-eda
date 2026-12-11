# Mapa dos arquivos do procedimento e ordem obrigatória de execução

Este mapa é o inventário único dos 30 arquivos e a única fonte da ordem global. O inventário tem 24 Markdown e 6 JSON. A ordem global tem 20 documentos. A distribuição por pasta é 2 / 8 / 10 / 6 / 4. Todos os caminhos são relativos a `llm-maven-flags-inference/`.

## 1. Inventário por pasta

### 01-inicializacao (2 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 1 | `01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md` | Markdown | prompt executável |
| 2 | `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md` | Markdown | documento de enquadramento |

### 02-procedimento-do-agente (8 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 3 | `02-procedimento-do-agente/01-definir-o-papel-do-agente-e-as-restricoes-de-interpretacao-e-execucao.md` | Markdown | documento de enquadramento |
| 4 | `02-procedimento-do-agente/02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md` | Markdown | prompt executável |
| 5 | `02-procedimento-do-agente/03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md` | Markdown | prompt executável |
| 6 | `02-procedimento-do-agente/04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md` | Markdown | prompt executável |
| 7 | `02-procedimento-do-agente/05-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md` | Markdown | prompt executável |
| 8 | `02-procedimento-do-agente/06-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md` | Markdown | prompt executável |
| 9 | `02-procedimento-do-agente/07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md` | Markdown | prompt executável |
| 10 | `02-procedimento-do-agente/08-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md` | Markdown | prompt executável |

### 03-regras-de-formacao-do-contrato (10 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 11 | `03-regras-de-formacao-do-contrato/01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md` | Markdown | prompt executável |
| 12 | `03-regras-de-formacao-do-contrato/02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md` | Markdown | prompt executável |
| 13 | `03-regras-de-formacao-do-contrato/03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md` | Markdown | prompt executável |
| 14 | `03-regras-de-formacao-do-contrato/04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md` | Markdown | prompt executável |
| 15 | `03-regras-de-formacao-do-contrato/05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md` | Markdown | prompt executável |
| 16 | `03-regras-de-formacao-do-contrato/06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md` | Markdown | prompt executável |
| 17 | `03-regras-de-formacao-do-contrato/07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md` | Markdown | prompt executável |
| 18 | `03-regras-de-formacao-do-contrato/08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md` | Markdown | prompt executável |
| 19 | `03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md` | Markdown | prompt executável |
| 20 | `03-regras-de-formacao-do-contrato/10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md` | Markdown | prompt executável |

### 04-templates-de-contrato (6 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 21 | `04-templates-de-contrato/01-schema-contrato.json` | JSON | template de contrato |
| 22 | `04-templates-de-contrato/02-contrato-plano.json` | JSON | template de contrato |
| 23 | `04-templates-de-contrato/03-contrato-objetos-aninhados.json` | JSON | template de contrato |
| 24 | `04-templates-de-contrato/04-contrato-enums.json` | JSON | template de contrato |
| 25 | `04-templates-de-contrato/05-contrato-tipos-do-projeto.json` | JSON | template de contrato |
| 26 | `04-templates-de-contrato/06-contrato-attributes-explicito.json` | JSON | template de contrato |

### 05-referencias-normativas-do-procedimento (4 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 27 | `05-referencias-normativas-do-procedimento/01-definir-o-vocabulario-controlado-das-mensagens-de-parada.md` | Markdown | referência normativa |
| 28 | `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md` | Markdown | referência normativa |
| 29 | `05-referencias-normativas-do-procedimento/03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md` | Markdown | referência normativa |
| 30 | `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md` | Markdown | referência normativa |

## 2. Ordem global de execução

A sequência abaixo é a única ordem aceita. Cada item usa o caminho completo do arquivo.

1. `01-inicializacao/00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md`
2. `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md`
3. `02-procedimento-do-agente/01-definir-o-papel-do-agente-e-as-restricoes-de-interpretacao-e-execucao.md`
4. `02-procedimento-do-agente/02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md`
5. `03-regras-de-formacao-do-contrato/01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md`
6. `03-regras-de-formacao-do-contrato/02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md`
7. `02-procedimento-do-agente/03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md`
8. `02-procedimento-do-agente/04-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md`
9. `03-regras-de-formacao-do-contrato/03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md`
10. `03-regras-de-formacao-do-contrato/04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md`
11. `03-regras-de-formacao-do-contrato/05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md`
12. `03-regras-de-formacao-do-contrato/06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md`
13. `03-regras-de-formacao-do-contrato/07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md`
14. `03-regras-de-formacao-do-contrato/08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md`
15. `03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md`
16. `02-procedimento-do-agente/05-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md`
17. `03-regras-de-formacao-do-contrato/10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md`
18. `02-procedimento-do-agente/06-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md`
19. `02-procedimento-do-agente/07-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md`
20. `02-procedimento-do-agente/08-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md`

## 3. Regra de manutenção

- Todo arquivo novo em `llm-maven-flags-inference/` entra neste mapa.
- Todo arquivo removido sai deste mapa.
- O mapa é a única fonte da ordem global; os prompts não repetem a lista.
- O build valida que os 30 arquivos existem e que o mapa os lista.

## 4. Regra de falha

Arquivo obrigatório ausente → pare com STOP-ENV-02 e reporte. A regra de integridade está em A3 (`05-referencias-normativas-do-procedimento/03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md`).
