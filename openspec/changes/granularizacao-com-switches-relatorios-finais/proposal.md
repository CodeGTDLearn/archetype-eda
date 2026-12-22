# Proposal

## Why

O ciclo do archetype EDA sempre exibe três grandes blocos de relatório (pré-execução, verificação e relatório final), deixando a saída longa mesmo quando o operador só quer o resultado da geração. A única exceção hoje é `relatorio_etapas`, que controla apenas a auditoria de selos.

A mudança transforma cada bloco em switch opcional do prompt inicial, com padrão desligado, para que o operador ligue apenas o que quer ver. Toda a execução — gates, derivação, validação, materialização do contrato, geração, verificação e compilação — permanece obrigatória e inalterada.

## What Changes

- Adicionar switches de exibição no prompt inicial, com macrogrupos e sub-blocos:
  - `relatorio_pre_execucao` com `relatorio_pre_execucao_identidade`, `relatorio_pre_execucao_destino`, `relatorio_pre_execucao_proveniencia` e `relatorio_pre_execucao_fontes_descartadas`;
  - `relatorio_verificacao` com `relatorio_verificacao_modulo`, `relatorio_verificacao_package`, `relatorio_verificacao_contrato`, `relatorio_verificacao_compilacao` e `relatorio_verificacao_dominio_filho`;
  - `relatorio_final` com `relatorio_final_tokens`, `relatorio_final_economia`, `relatorio_final_resumo` e `relatorio_final_dominio_filho`;
  - `relatorio_etapas` permanece independente e inalterado no comportamento.
- Aplicar a regra de leitura: ausência, `false`, `off`, `nao`, vazio ou inválido desligam; `true`, `on` ou `sim` ligam, sem diferenciar maiúsculas; chave repetida usa a última ocorrência; sub-bloco explícito vence o macrogrupo; sem declaração, `false`.
- Condicionar cada exibição ao respectivo switch nos prompts donos do procedimento, mantendo execução e verificações sempre obrigatórias.
- Exibir, em todo ciclo concluído com sucesso e com `relatorio_final_resumo=false`, um bloco destacado de confirmação mínima com entidade, pacote, aplicação e o destino do spec (`PASTA DE DESTINO`); quando o resumo final estiver ligado, não duplicar o bloco.
- No relatório final, o resumo passa a incluir citação do use-case e descartadas resumidas; a classificação continua sendo calculada sempre e só é publicada no resumo; o checklist de saídas obrigatórias vira conferência interna.
- Manter sempre visíveis falhas, paradas duras, perguntas de confirmação, correções de gate e aviso de chaves com aparência de segredo.
- Manter os avisos de proveniência e descartadas (default `MyEntity`, rejeição por regex e flag inexistente no contrato) dentro dos respectivos blocos; desligados os blocos, esses avisos ficam suprimidos.
- Preservar o inventário de 54 arquivos do procedimento e o mapa; o rebuild regenera os selos e o manifesto e reinstala o JAR; nenhum switch vira flag Maven nem entra no catálogo do archetype.
- Atualizar os testes de contrato e a documentação do prompt inicial; reconstruir e reinstalar o JAR.

## Capabilities

### New Capabilities

- `report-display-switches`: comportamento dos switches de exibição do prompt inicial que controlam os blocos de relatório do ciclo, incluindo precedência, bloco destacado de confirmação mínima e garantias de execução e de mensagens não suprimidas.

### Modified Capabilities

<!-- Nenhuma capability existente muda de requisito; os switches de exibição são um contrato novo. -->

## Impact

- Procedimento empacotado em `src/main/resources/llm-maven-flags-inference/`:
  - entrada e regras de leitura dos switches em `01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md`;
  - condicionamento em `06-coordenadas-e-destino-da-geracao/02-emitir-coordenadas-do-application-name.md` e `03-emitir-destino-da-geracao.md`;
  - registro do sandbox do domínio-filho em `05-gerenciamento-de-modulos/04-verificar-sandbox.md`;
  - relatos em `10-relato-do-contrato/01-relatar-proveniencia.md` e `02-relatar-fontes-descartadas.md`;
  - execução e relatório em `11-execucao-e-relatorio-final/02-verificar-modulo-gerado.md`, `03-tratar-falha-do-modulo.md`, `04-classificar-entregaveis.md` e `05-emitir-relatorio-final.md`;
  - ajustes de redação nos donos de avisos de proveniência/descartadas (`04-classificacao-e-identidade-do-contrato/01-classificar-chaves-em-flags-e-atributos.md`, `02-resolver-nome-da-entidade.md`, `07-atributos-e-tipos-do-contrato/01-extrair-atributos.md`, `03-serializar-atributos.md`, `04-resolver-tipos.md`, `05-resolver-enums.md`, `06-resolver-imports.md`, `08-serializar-tipos-em-flags.md`, `08-decisao-e-materializacao-do-contrato/02-validar-flags-contra-regras-do-catalogo.md`).
- Testes de contrato em `src/test/archetype-post-generate/`, incluindo a allowlist de termos do procedimento em `ProcedureContractTest.groovy` e a cobertura dos novos switches.
- `README.md`, no trecho-modelo do prompt inicial e na documentação dos switches.
- Sem alteração no catálogo Maven (29 flags), nos 6 JSON, no mapa de 54 arquivos e no pós-processador.
