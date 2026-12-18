# Mapa dos arquivos do procedimento e ordem obrigatória de execução

Este mapa é o inventário único dos 54 arquivos e a única fonte da ordem global. O inventário tem 48 Markdown e 6 JSON. A ordem global tem 43 documentos. A distribuição por pasta é 8 / 16 / 19 / 6 / 5. Todos os caminhos são relativos a `llm-maven-flags-inference/`.

## 1. Inventário por pasta

### 01-inicializacao (8 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 1 | `01-inicializacao/01-validar-a-entrada.md` | Markdown | prompt executável |
| 2 | `01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md` | Markdown | documento de enquadramento |
| 3 | `01-inicializacao/03-resolver-o-use-case.md` | Markdown | prompt executável |
| 4 | `01-inicializacao/04-validar-o-contrato-de-entrada.md` | Markdown | prompt executável |
| 5 | `01-inicializacao/05-resolver-o-destino-da-entrada.md` | Markdown | prompt executável |
| 6 | `01-inicializacao/06-resolver-application-name.md` | Markdown | prompt executável |
| 7 | `01-inicializacao/07-resolver-pacote-base.md` | Markdown | prompt executável |
| 8 | `01-inicializacao/08-resolver-as-opcoes-de-flags.md` | Markdown | prompt executável |

### 02-procedimento-do-agente (16 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 9 | `02-procedimento-do-agente/01-definir-papel-e-restricoes-do-agente.md` | Markdown | documento de enquadramento |
| 10 | `02-procedimento-do-agente/02-localizar-archetype-e-carregar-catalogo.md` | Markdown | prompt executável |
| 11 | `02-procedimento-do-agente/03-resolver-tipo-de-modulo.md` | Markdown | prompt executável |
| 12 | `02-procedimento-do-agente/04-resolver-domain-root.md` | Markdown | prompt executável |
| 13 | `02-procedimento-do-agente/05-resolver-domain-child-e-destino-do-dominio.md` | Markdown | prompt executável |
| 14 | `02-procedimento-do-agente/06-verificar-sandbox.md` | Markdown | prompt executável |
| 15 | `02-procedimento-do-agente/07-emitir-coordenadas-do-pacote-base.md` | Markdown | prompt executável |
| 16 | `02-procedimento-do-agente/08-emitir-coordenadas-do-application-name.md` | Markdown | prompt executável |
| 17 | `02-procedimento-do-agente/09-emitir-destino-da-geracao.md` | Markdown | prompt executável |
| 18 | `02-procedimento-do-agente/10-montar-template-do-comando-maven.md` | Markdown | prompt executável |
| 19 | `02-procedimento-do-agente/11-verificar-checklist-do-comando-maven.md` | Markdown | prompt executável |
| 20 | `02-procedimento-do-agente/12-executar-geracao-do-modulo-com-maven.md` | Markdown | prompt executável |
| 21 | `02-procedimento-do-agente/13-verificar-modulo-gerado.md` | Markdown | prompt executável |
| 22 | `02-procedimento-do-agente/14-tratar-falha-do-modulo.md` | Markdown | prompt executável |
| 23 | `02-procedimento-do-agente/15-classificar-entregaveis.md` | Markdown | prompt executável |
| 24 | `02-procedimento-do-agente/16-emitir-relatorio-final.md` | Markdown | prompt executável |

### 03-regras-de-formacao-do-contrato (19 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 25 | `03-regras-de-formacao-do-contrato/01-classificar-chaves-em-flags-e-atributos.md` | Markdown | prompt executável |
| 26 | `03-regras-de-formacao-do-contrato/02-resolver-nome-da-entidade.md` | Markdown | prompt executável |
| 27 | `03-regras-de-formacao-do-contrato/03-resolver-pacote-da-entidade.md` | Markdown | prompt executável |
| 28 | `03-regras-de-formacao-do-contrato/04-extrair-atributos.md` | Markdown | prompt executável |
| 29 | `03-regras-de-formacao-do-contrato/05-normalizar-atributos.md` | Markdown | prompt executável |
| 30 | `03-regras-de-formacao-do-contrato/06-serializar-atributos.md` | Markdown | prompt executável |
| 31 | `03-regras-de-formacao-do-contrato/07-resolver-tipos.md` | Markdown | prompt executável |
| 32 | `03-regras-de-formacao-do-contrato/08-resolver-enums.md` | Markdown | prompt executável |
| 33 | `03-regras-de-formacao-do-contrato/09-resolver-imports.md` | Markdown | prompt executável |
| 34 | `03-regras-de-formacao-do-contrato/10-derivar-pojos-de-objetos-aninhados.md` | Markdown | prompt executável |
| 35 | `03-regras-de-formacao-do-contrato/11-serializar-tipos-em-flags.md` | Markdown | prompt executável |
| 36 | `03-regras-de-formacao-do-contrato/12-serializar-enums-em-flags.md` | Markdown | prompt executável |
| 37 | `03-regras-de-formacao-do-contrato/13-serializar-imports-em-flags.md` | Markdown | prompt executável |
| 38 | `03-regras-de-formacao-do-contrato/14-selecionar-valor-final-por-precedencia.md` | Markdown | prompt executável |
| 39 | `03-regras-de-formacao-do-contrato/15-validar-flags-contra-regras-do-catalogo.md` | Markdown | prompt executável |
| 40 | `03-regras-de-formacao-do-contrato/16-materializar-contrato.md` | Markdown | prompt executável |
| 41 | `03-regras-de-formacao-do-contrato/17-emitir-caminho-do-contrato.md` | Markdown | prompt executável |
| 42 | `03-regras-de-formacao-do-contrato/18-relatar-proveniencia.md` | Markdown | prompt executável |
| 43 | `03-regras-de-formacao-do-contrato/19-relatar-fontes-descartadas.md` | Markdown | prompt executável |

### 04-templates-de-contrato (6 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 44 | `04-templates-de-contrato/01-schema-contrato.json` | JSON | template de contrato |
| 45 | `04-templates-de-contrato/02-contrato-plano.json` | JSON | template de contrato |
| 46 | `04-templates-de-contrato/03-contrato-objetos-aninhados.json` | JSON | template de contrato |
| 47 | `04-templates-de-contrato/04-contrato-enums.json` | JSON | template de contrato |
| 48 | `04-templates-de-contrato/05-contrato-tipos-do-projeto.json` | JSON | template de contrato |
| 49 | `04-templates-de-contrato/06-contrato-attributes-explicito.json` | JSON | template de contrato |

### 05-referencias-normativas-do-procedimento (5 arquivos)

| # | Caminho | Formato | Categoria |
|---|---|---|---|
| 50 | `05-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md` | Markdown | referência normativa |
| 51 | `05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md` | Markdown | referência normativa |
| 52 | `05-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md` | Markdown | referência normativa |
| 53 | `05-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md` | Markdown | referência normativa |
| 54 | `05-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md` | Markdown | referência normativa |

## 2. Ordem global de execução

A sequência abaixo é a única ordem aceita. Cada item usa o caminho completo do arquivo.

1. `01-inicializacao/01-validar-a-entrada.md`
2. `01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md`
3. `01-inicializacao/03-resolver-o-use-case.md`
4. `01-inicializacao/04-validar-o-contrato-de-entrada.md`
5. `01-inicializacao/05-resolver-o-destino-da-entrada.md`
6. `01-inicializacao/06-resolver-application-name.md`
7. `01-inicializacao/07-resolver-pacote-base.md`
8. `01-inicializacao/08-resolver-as-opcoes-de-flags.md`
9. `02-procedimento-do-agente/01-definir-papel-e-restricoes-do-agente.md`
10. `02-procedimento-do-agente/02-localizar-archetype-e-carregar-catalogo.md`
11. `03-regras-de-formacao-do-contrato/01-classificar-chaves-em-flags-e-atributos.md`
12. `03-regras-de-formacao-do-contrato/02-resolver-nome-da-entidade.md`
13. `03-regras-de-formacao-do-contrato/03-resolver-pacote-da-entidade.md`
14. `02-procedimento-do-agente/03-resolver-tipo-de-modulo.md`
15. `02-procedimento-do-agente/04-resolver-domain-root.md`
16. `02-procedimento-do-agente/05-resolver-domain-child-e-destino-do-dominio.md`
17. `02-procedimento-do-agente/06-verificar-sandbox.md`
18. `02-procedimento-do-agente/07-emitir-coordenadas-do-pacote-base.md`
19. `02-procedimento-do-agente/08-emitir-coordenadas-do-application-name.md`
20. `02-procedimento-do-agente/09-emitir-destino-da-geracao.md`
21. `03-regras-de-formacao-do-contrato/04-extrair-atributos.md`
22. `03-regras-de-formacao-do-contrato/05-normalizar-atributos.md`
23. `03-regras-de-formacao-do-contrato/06-serializar-atributos.md`
24. `03-regras-de-formacao-do-contrato/07-resolver-tipos.md`
25. `03-regras-de-formacao-do-contrato/08-resolver-enums.md`
26. `03-regras-de-formacao-do-contrato/09-resolver-imports.md`
27. `03-regras-de-formacao-do-contrato/10-derivar-pojos-de-objetos-aninhados.md`
28. `03-regras-de-formacao-do-contrato/11-serializar-tipos-em-flags.md`
29. `03-regras-de-formacao-do-contrato/12-serializar-enums-em-flags.md`
30. `03-regras-de-formacao-do-contrato/13-serializar-imports-em-flags.md`
31. `03-regras-de-formacao-do-contrato/14-selecionar-valor-final-por-precedencia.md`
32. `03-regras-de-formacao-do-contrato/15-validar-flags-contra-regras-do-catalogo.md`
33. `03-regras-de-formacao-do-contrato/16-materializar-contrato.md`
34. `03-regras-de-formacao-do-contrato/17-emitir-caminho-do-contrato.md`
35. `02-procedimento-do-agente/10-montar-template-do-comando-maven.md`
36. `02-procedimento-do-agente/11-verificar-checklist-do-comando-maven.md`
37. `03-regras-de-formacao-do-contrato/18-relatar-proveniencia.md`
38. `03-regras-de-formacao-do-contrato/19-relatar-fontes-descartadas.md`
39. `02-procedimento-do-agente/12-executar-geracao-do-modulo-com-maven.md`
40. `02-procedimento-do-agente/13-verificar-modulo-gerado.md`
41. `02-procedimento-do-agente/14-tratar-falha-do-modulo.md`
42. `02-procedimento-do-agente/15-classificar-entregaveis.md`
43. `02-procedimento-do-agente/16-emitir-relatorio-final.md`

## 3. Regra de manutenção

- Todo arquivo novo em `llm-maven-flags-inference/` entra neste mapa.
- Todo arquivo removido sai deste mapa.
- O mapa é a única fonte da ordem global; os prompts não repetem a lista.
- O build valida que os 54 arquivos existem e que o mapa os lista.

## 4. Regra de falha

Arquivo obrigatório ausente → pare com STOP-ENV-02 e reporte. A regra de integridade está em A3 (`05-referencias-normativas-do-procedimento/03-arquivos-exigidos-para-integridade.md`).
