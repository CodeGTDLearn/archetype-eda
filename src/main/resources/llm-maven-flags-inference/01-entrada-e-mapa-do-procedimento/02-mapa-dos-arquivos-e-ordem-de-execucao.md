# Mapa dos arquivos do procedimento e ordem obrigatória de execução

Este mapa é o inventário único dos 54 arquivos e a única fonte da ordem global. O inventário tem 48 Markdown e 6 JSON. A ordem global tem 43 documentos. A distribuição por pasta é 2 / 6 / 2 / 3 / 4 / 3 / 10 / 4 / 2 / 2 / 5 / 6 / 5. Todos os caminhos são relativos a `llm-maven-flags-inference/`.

## 1. Inventário por pasta

### 01-entrada-e-mapa-do-procedimento (2 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 1 | `01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md` | Markdown | prompt executável |
| 2 | `01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md` | Markdown | documento de enquadramento |

### 02-resolucao-das-entradas-do-spec (6 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 3 | `02-resolucao-das-entradas-do-spec/01-resolver-o-use-case.md` | Markdown | prompt executável |
| 4 | `02-resolucao-das-entradas-do-spec/02-validar-o-contrato-de-entrada.md` | Markdown | prompt executável |
| 5 | `02-resolucao-das-entradas-do-spec/03-resolver-o-destino-da-entrada.md` | Markdown | prompt executável |
| 6 | `02-resolucao-das-entradas-do-spec/04-resolver-application-name.md` | Markdown | prompt executável |
| 7 | `02-resolucao-das-entradas-do-spec/05-resolver-pacote-base.md` | Markdown | prompt executável |
| 8 | `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md` | Markdown | prompt executável |

### 03-preparacao-do-agente (2 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 9 | `03-preparacao-do-agente/01-definir-papel-e-restricoes-do-agente.md` | Markdown | documento de enquadramento |
| 10 | `03-preparacao-do-agente/02-localizar-archetype-e-carregar-catalogo.md` | Markdown | prompt executável |

### 04-classificacao-e-identidade-do-contrato (3 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 11 | `04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md` | Markdown | prompt executável |
| 12 | `04-classificacao-e-identidade-do-contrato/02-resolver-nome-da-entidade.md` | Markdown | prompt executável |
| 13 | `04-classificacao-e-identidade-do-contrato/03-resolver-pacote-da-entidade.md` | Markdown | prompt executável |

### 05-gerenciamento-de-modulos (4 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 14 | `05-gerenciamento-de-modulos/01-resolver-tipo-de-modulo.md` | Markdown | prompt executável |
| 15 | `05-gerenciamento-de-modulos/02-resolver-domain-root.md` | Markdown | prompt executável |
| 16 | `05-gerenciamento-de-modulos/03-resolver-domain-child-e-destino-do-dominio.md` | Markdown | prompt executável |
| 17 | `05-gerenciamento-de-modulos/04-verificar-sandbox.md` | Markdown | prompt executável |

### 06-coordenadas-e-destino-da-geracao (3 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 18 | `06-coordenadas-e-destino-da-geracao/01-emitir-coordenadas-do-pacote-base.md` | Markdown | prompt executável |
| 19 | `06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md` | Markdown | prompt executável |
| 20 | `06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md` | Markdown | prompt executável |

### 07-atributos-e-tipos-do-contrato (10 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 21 | `07-atributos-e-tipos-do-contrato/01-extrair-atributos.md` | Markdown | prompt executável |
| 22 | `07-atributos-e-tipos-do-contrato/02-normalizar-atributos.md` | Markdown | prompt executável |
| 23 | `07-atributos-e-tipos-do-contrato/03-serializar-atributos.md` | Markdown | prompt executável |
| 24 | `07-atributos-e-tipos-do-contrato/04-resolver-tipos.md` | Markdown | prompt executável |
| 25 | `07-atributos-e-tipos-do-contrato/05-resolver-enums.md` | Markdown | prompt executável |
| 26 | `07-atributos-e-tipos-do-contrato/06-resolver-imports.md` | Markdown | prompt executável |
| 27 | `07-atributos-e-tipos-do-contrato/07-derivar-pojos-de-objetos-aninhados.md` | Markdown | prompt executável |
| 28 | `07-atributos-e-tipos-do-contrato/08-serializar-tipos-em-flags.md` | Markdown | prompt executável |
| 29 | `07-atributos-e-tipos-do-contrato/09-serializar-enums-em-flags.md` | Markdown | prompt executável |
| 30 | `07-atributos-e-tipos-do-contrato/10-serializar-imports-em-flags.md` | Markdown | prompt executável |

### 08-decisao-e-materializacao-do-contrato (4 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 31 | `08-decisao-e-materializacao-do-contrato/01-selecionar-valor-final-por-precedencia.md` | Markdown | prompt executável |
| 32 | `08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md` | Markdown | prompt executável |
| 33 | `08-decisao-e-materializacao-do-contrato/03-materializar-contrato.md` | Markdown | prompt executável |
| 34 | `08-decisao-e-materializacao-do-contrato/04-emitir-caminho-do-contrato.md` | Markdown | prompt executável |

### 09-montagem-do-comando-maven (2 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 35 | `09-montagem-do-comando-maven/01-montar-template-do-comando-maven.md` | Markdown | prompt executável |
| 36 | `09-montagem-do-comando-maven/02-verificar-checklist-do-comando-maven.md` | Markdown | prompt executável |

### 10-relato-do-contrato (2 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 37 | `10-relato-do-contrato/01-relatar-proveniencia.md` | Markdown | prompt executável |
| 38 | `10-relato-do-contrato/02-relatar-fontes-descartadas.md` | Markdown | prompt executável |

### 11-execucao-e-relatorio-final (5 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 39 | `11-execucao-e-relatorio-final/01-executar-geracao-do-modulo-com-maven.md` | Markdown | prompt executável |
| 40 | `11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md` | Markdown | prompt executável |
| 41 | `11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md` | Markdown | prompt executável |
| 42 | `11-execucao-e-relatorio-final/04-classificar-entregaveis.md` | Markdown | prompt executável |
| 43 | `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md` | Markdown | prompt executável |

### 12-templates-de-contrato (6 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 44 | `12-templates-de-contrato/01-schema-contrato.json` | JSON | template de contrato |
| 45 | `12-templates-de-contrato/02-contrato-plano.json` | JSON | template de contrato |
| 46 | `12-templates-de-contrato/03-contrato-objetos-aninhados.json` | JSON | template de contrato |
| 47 | `12-templates-de-contrato/04-contrato-enums.json` | JSON | template de contrato |
| 48 | `12-templates-de-contrato/05-contrato-tipos-do-projeto.json` | JSON | template de contrato |
| 49 | `12-templates-de-contrato/06-contrato-attributes-explicito.json` | JSON | template de contrato |

### 13-referencias-normativas-do-procedimento (5 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 50 | `13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md` | Markdown | referência normativa |
| 51 | `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md` | Markdown | referência normativa |
| 52 | `13-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md` | Markdown | referência normativa |
| 53 | `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md` | Markdown | referência normativa |
| 54 | `13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md` | Markdown | referência normativa |

## 2. Ordem global de execução

A sequência abaixo é a única ordem aceita. Cada item usa o caminho completo do arquivo.

1. `01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md`
2. `01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md`
3. `02-resolucao-das-entradas-do-spec/01-resolver-o-use-case.md`
4. `02-resolucao-das-entradas-do-spec/02-validar-o-contrato-de-entrada.md`
5. `02-resolucao-das-entradas-do-spec/03-resolver-o-destino-da-entrada.md`
6. `02-resolucao-das-entradas-do-spec/04-resolver-application-name.md`
7. `02-resolucao-das-entradas-do-spec/05-resolver-pacote-base.md`
8. `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`
9. `03-preparacao-do-agente/01-definir-papel-e-restricoes-do-agente.md`
10. `03-preparacao-do-agente/02-localizar-archetype-e-carregar-catalogo.md`
11. `04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md`
12. `04-classificacao-e-identidade-do-contrato/02-resolver-nome-da-entidade.md`
13. `04-classificacao-e-identidade-do-contrato/03-resolver-pacote-da-entidade.md`
14. `05-gerenciamento-de-modulos/01-resolver-tipo-de-modulo.md`
15. `05-gerenciamento-de-modulos/02-resolver-domain-root.md`
16. `05-gerenciamento-de-modulos/03-resolver-domain-child-e-destino-do-dominio.md`
17. `05-gerenciamento-de-modulos/04-verificar-sandbox.md`
18. `06-coordenadas-e-destino-da-geracao/01-emitir-coordenadas-do-pacote-base.md`
19. `06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md`
20. `06-coordenadas-e-destino-da-geracao/03-emitir-destino-da-geracao.md`
21. `07-atributos-e-tipos-do-contrato/01-extrair-atributos.md`
22. `07-atributos-e-tipos-do-contrato/02-normalizar-atributos.md`
23. `07-atributos-e-tipos-do-contrato/03-serializar-atributos.md`
24. `07-atributos-e-tipos-do-contrato/04-resolver-tipos.md`
25. `07-atributos-e-tipos-do-contrato/05-resolver-enums.md`
26. `07-atributos-e-tipos-do-contrato/06-resolver-imports.md`
27. `07-atributos-e-tipos-do-contrato/07-derivar-pojos-de-objetos-aninhados.md`
28. `07-atributos-e-tipos-do-contrato/08-serializar-tipos-em-flags.md`
29. `07-atributos-e-tipos-do-contrato/09-serializar-enums-em-flags.md`
30. `07-atributos-e-tipos-do-contrato/10-serializar-imports-em-flags.md`
31. `08-decisao-e-materializacao-do-contrato/01-selecionar-valor-final-por-precedencia.md`
32. `08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md`
33. `08-decisao-e-materializacao-do-contrato/03-materializar-contrato.md`
34. `08-decisao-e-materializacao-do-contrato/04-emitir-caminho-do-contrato.md`
35. `09-montagem-do-comando-maven/01-montar-template-do-comando-maven.md`
36. `09-montagem-do-comando-maven/02-verificar-checklist-do-comando-maven.md`
37. `10-relato-do-contrato/01-relatar-proveniencia.md`
38. `10-relato-do-contrato/02-relatar-fontes-descartadas.md`
39. `11-execucao-e-relatorio-final/01-executar-geracao-do-modulo-com-maven.md`
40. `11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md`
41. `11-execucao-e-relatorio-final/03-tratar-falha-do-modulo.md`
42. `11-execucao-e-relatorio-final/04-classificar-entregaveis.md`
43. `11-execucao-e-relatorio-final/05-emitir-relatorio-final.md`

## 3. Regra de manutenção

- Todo arquivo novo em `llm-maven-flags-inference/` entra neste mapa.
- Todo arquivo removido sai deste mapa.
- O mapa é a única fonte da ordem global; os prompts não repetem a lista.
- O build valida que os 54 arquivos existem e que o mapa os lista.

## 4. Regra de falha

Arquivo obrigatório ausente → pare com STOP-ENV-02 e reporte. A regra de integridade está em A3 (`13-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md`).
