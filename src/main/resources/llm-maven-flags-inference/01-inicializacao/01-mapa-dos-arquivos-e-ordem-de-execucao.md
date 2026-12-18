# Mapa dos arquivos do procedimento e ordem obrigatória de execução

Este mapa é o inventário único dos 39 arquivos e a única fonte da ordem global. O inventário tem 33 Markdown e 6 JSON. A ordem global tem 29 documentos. A distribuição por pasta é 2 / 8 / 19 / 6 / 4. Todos os caminhos são relativos a `llm-maven-flags-inference/`.

## 1. Inventário por pasta

### 01-inicializacao (2 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 1 | `01-inicializacao/00-validacao-da-entrada-e-destino.md` | Markdown | prompt executável |
| 2 | `01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md` | Markdown | documento de enquadramento |

### 02-procedimento-do-agente (8 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 3 | `02-procedimento-do-agente/01-definir-papel-e-restricoes-do-agente.md` | Markdown | documento de enquadramento |
| 4 | `02-procedimento-do-agente/02-localizar-archetype-e-carregar-catalogo.md` | Markdown | prompt executável |
| 5 | `02-procedimento-do-agente/03-resolver-modulo-pai-destino-e-sandbox.md` | Markdown | prompt executável |
| 6 | `02-procedimento-do-agente/04-preparar-coordenadas-e-parametros-nativos.md` | Markdown | prompt executável |
| 7 | `02-procedimento-do-agente/05-montar-comando-maven-com-flags-validadas.md` | Markdown | prompt executável |
| 8 | `02-procedimento-do-agente/06-executar-geracao-do-modulo-com-maven.md` | Markdown | prompt executável |
| 9 | `02-procedimento-do-agente/07-verificar-diretorio-pacote-contrato-e-build.md` | Markdown | prompt executável |
| 10 | `02-procedimento-do-agente/08-classificar-entregaveis-e-emitir-relatorio.md` | Markdown | prompt executável |

### 03-regras-de-formacao-do-contrato (19 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 11 | `03-regras-de-formacao-do-contrato/01-classificar-chaves-em-flags-e-atributos.md` | Markdown | prompt executável |
| 12 | `03-regras-de-formacao-do-contrato/02-resolver-nome-da-entidade.md` | Markdown | prompt executável |
| 13 | `03-regras-de-formacao-do-contrato/03-resolver-pacote-da-entidade.md` | Markdown | prompt executável |
| 14 | `03-regras-de-formacao-do-contrato/04-extrair-atributos.md` | Markdown | prompt executável |
| 15 | `03-regras-de-formacao-do-contrato/05-normalizar-atributos.md` | Markdown | prompt executável |
| 16 | `03-regras-de-formacao-do-contrato/06-serializar-atributos.md` | Markdown | prompt executável |
| 17 | `03-regras-de-formacao-do-contrato/07-resolver-tipos.md` | Markdown | prompt executável |
| 18 | `03-regras-de-formacao-do-contrato/08-resolver-enums.md` | Markdown | prompt executável |
| 19 | `03-regras-de-formacao-do-contrato/09-resolver-imports.md` | Markdown | prompt executável |
| 20 | `03-regras-de-formacao-do-contrato/10-derivar-pojos-de-objetos-aninhados.md` | Markdown | prompt executável |
| 21 | `03-regras-de-formacao-do-contrato/11-serializar-tipos-em-flags.md` | Markdown | prompt executável |
| 22 | `03-regras-de-formacao-do-contrato/12-serializar-enums-em-flags.md` | Markdown | prompt executável |
| 23 | `03-regras-de-formacao-do-contrato/13-serializar-imports-em-flags.md` | Markdown | prompt executável |
| 24 | `03-regras-de-formacao-do-contrato/14-selecionar-valor-final-por-precedencia.md` | Markdown | prompt executável |
| 25 | `03-regras-de-formacao-do-contrato/15-validar-flags-contra-regras-do-catalogo.md` | Markdown | prompt executável |
| 26 | `03-regras-de-formacao-do-contrato/16-materializar-contrato.md` | Markdown | prompt executável |
| 27 | `03-regras-de-formacao-do-contrato/17-emitir-caminho-do-contrato.md` | Markdown | prompt executável |
| 28 | `03-regras-de-formacao-do-contrato/18-relatar-proveniencia.md` | Markdown | prompt executável |
| 29 | `03-regras-de-formacao-do-contrato/19-relatar-fontes-descartadas.md` | Markdown | prompt executável |

### 04-templates-de-contrato (6 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 30 | `04-templates-de-contrato/01-schema-contrato.json` | JSON | template de contrato |
| 31 | `04-templates-de-contrato/02-contrato-plano.json` | JSON | template de contrato |
| 32 | `04-templates-de-contrato/03-contrato-objetos-aninhados.json` | JSON | template de contrato |
| 33 | `04-templates-de-contrato/04-contrato-enums.json` | JSON | template de contrato |
| 34 | `04-templates-de-contrato/05-contrato-tipos-do-projeto.json` | JSON | template de contrato |
| 35 | `04-templates-de-contrato/06-contrato-attributes-explicito.json` | JSON | template de contrato |

### 05-referencias-normativas-do-procedimento (4 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 36 | `05-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md` | Markdown | referência normativa |
| 37 | `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md` | Markdown | referência normativa |
| 38 | `05-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md` | Markdown | referência normativa |
| 39 | `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md` | Markdown | referência normativa |

## 2. Ordem global de execução

A sequência abaixo é a única ordem aceita. Cada item usa o caminho completo do arquivo.

1. `01-inicializacao/00-validacao-da-entrada-e-destino.md`
2. `01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md`
3. `02-procedimento-do-agente/01-definir-papel-e-restricoes-do-agente.md`
4. `02-procedimento-do-agente/02-localizar-archetype-e-carregar-catalogo.md`
5. `03-regras-de-formacao-do-contrato/01-classificar-chaves-em-flags-e-atributos.md`
6. `03-regras-de-formacao-do-contrato/02-resolver-nome-da-entidade.md`
7. `03-regras-de-formacao-do-contrato/03-resolver-pacote-da-entidade.md`
8. `02-procedimento-do-agente/03-resolver-modulo-pai-destino-e-sandbox.md`
9. `02-procedimento-do-agente/04-preparar-coordenadas-e-parametros-nativos.md`
10. `03-regras-de-formacao-do-contrato/04-extrair-atributos.md`
11. `03-regras-de-formacao-do-contrato/05-normalizar-atributos.md`
12. `03-regras-de-formacao-do-contrato/06-serializar-atributos.md`
13. `03-regras-de-formacao-do-contrato/07-resolver-tipos.md`
14. `03-regras-de-formacao-do-contrato/08-resolver-enums.md`
15. `03-regras-de-formacao-do-contrato/09-resolver-imports.md`
16. `03-regras-de-formacao-do-contrato/10-derivar-pojos-de-objetos-aninhados.md`
17. `03-regras-de-formacao-do-contrato/11-serializar-tipos-em-flags.md`
18. `03-regras-de-formacao-do-contrato/12-serializar-enums-em-flags.md`
19. `03-regras-de-formacao-do-contrato/13-serializar-imports-em-flags.md`
20. `03-regras-de-formacao-do-contrato/14-selecionar-valor-final-por-precedencia.md`
21. `03-regras-de-formacao-do-contrato/15-validar-flags-contra-regras-do-catalogo.md`
22. `03-regras-de-formacao-do-contrato/16-materializar-contrato.md`
23. `03-regras-de-formacao-do-contrato/17-emitir-caminho-do-contrato.md`
24. `02-procedimento-do-agente/05-montar-comando-maven-com-flags-validadas.md`
25. `03-regras-de-formacao-do-contrato/18-relatar-proveniencia.md`
26. `03-regras-de-formacao-do-contrato/19-relatar-fontes-descartadas.md`
27. `02-procedimento-do-agente/06-executar-geracao-do-modulo-com-maven.md`
28. `02-procedimento-do-agente/07-verificar-diretorio-pacote-contrato-e-build.md`
29. `02-procedimento-do-agente/08-classificar-entregaveis-e-emitir-relatorio.md`

## 3. Regra de manutenção

- Todo arquivo novo em `llm-maven-flags-inference/` entra neste mapa.
- Todo arquivo removido sai deste mapa.
- O mapa é a única fonte da ordem global; os prompts não repetem a lista.
- O build valida que os 39 arquivos existem e que o mapa os lista.

## 4. Regra de falha

Arquivo obrigatório ausente → pare com STOP-ENV-02 e reporte. A regra de integridade está em A3 (`05-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md`).
