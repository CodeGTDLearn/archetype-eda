# report-display-switches Specification

## Purpose

Define como o procedimento lê os switches de exibição declarados no prompt inicial e quais blocos de relatório, avisos e confirmação mínima devem ser exibidos em cada ciclo, sem alterar a execução.

## Requirements

### Requirement: Switches de saída não alteram a execução
O procedimento SHALL ler os switches de exibição no prompt inicial e tratá-los somente como controle de exibição. Nenhum dos switches de exibição MUST virar flag Maven, entrar no catálogo do archetype ou alterar flags resolvidas, command line ou resultado de build; `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia` mantém o comportamento atual, inclusive o acréscimo de `-Dshow_archetype_post_generate_log=true` quando ligado.

#### Scenario: Todos desligados preservam a geração
- **WHEN** um ciclo completo roda com todos os switches ausentes ou `false`
- **THEN** gates, resolução de opções, derivação, validação, materialização do contrato, geração, verificação e compilação executam como hoje e produzem o mesmo módulo, flags, command line e resultado de build

#### Scenario: Combinações dos switches preservam a geração
- **WHEN** o mesmo spec roda com combinações diferentes dos switches de exibição, mantendo `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia` fixo
- **THEN** o módulo gerado, as flags resolvidas, a command line e o resultado de build são idênticos

#### Scenario: Switch não entra no catálogo Maven
- **WHEN** o catálogo Maven e a command line gerada são conferidos
- **THEN** nenhum nome de switch `relatorio_*` aparece no catálogo de 29 flags nem como `-D`

### Requirement: Leitura dos valores dos switches
O procedimento SHALL ligar um switch somente com `true`, `on` ou `sim`, sem diferenciar maiúsculas, e MUST manter desligado com ausência, `false`, `off`, `nao`, vazio ou valor inválido. Quando a chave aparecer repetida, MUST prevalecer a última ocorrência.

#### Scenario: Valores que ligam
- **WHEN** o prompt inicial traz `true`, `on` ou `sim` em qualquer combinação de maiúsculas e minúsculas
- **THEN** o switch fica ligado

#### Scenario: Valores que desligam e inválidos
- **WHEN** a chave está ausente ou traz `false`, `off`, `nao`, valor vazio ou valor inválido
- **THEN** o switch fica desligado sem acionar parada

#### Scenario: Chave repetida
- **WHEN** a mesma chave aparece mais de uma vez no prompt inicial
- **THEN** prevalece o valor da última ocorrência

### Requirement: Precedência entre macrogrupo e sub-bloco
O procedimento SHALL usar cada macrogrupo (`relatorio_pre_geracao`, `relatorio_verificacao_pos_geracao`, `relatorio_resultado_da_geracao`) como default dos seus sub-blocos. Sub-bloco declarado explicitamente MUST vencer o macrogrupo; ausência de ambos MUST valer `false`. Não há propagação entre famílias, e `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia` MUST permanecer independente.

#### Scenario: Macrogrupo liga a família
- **WHEN** o prompt traz `relatorio_resultado_da_geracao: true` sem declarar sub-blocos
- **THEN** tokens, economia, resumo final e domínio-filho ficam ligados

#### Scenario: Sub-bloco explícito vence o macrogrupo
- **WHEN** o prompt traz `relatorio_resultado_da_geracao: true` e `relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate: false`
- **THEN** resumo final, tokens e domínio-filho aparecem e a economia fica de fora

#### Scenario: Ausência de ambos desliga
- **WHEN** nem o macrogrupo nem o sub-bloco são declarados
- **THEN** o sub-bloco fica desligado

#### Scenario: Etapas permanece independente
- **WHEN** `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia: true` e os demais switches estão desligados
- **THEN** a auditoria de selos e etapas funciona isolada
- **WHEN** `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia` está ausente ou `false` e os macrogrupos estão ligados
- **THEN** a auditoria permanece desligada

### Requirement: Blocos de pré-execução controlados por switches
O procedimento SHALL exibir os blocos de pré-execução apenas pelos switches da família: identidade (`relatorio_pre_geracao_coordenadas_do_modulo`), destino (`relatorio_pre_geracao_destino_absoluto_validado`), proveniência e notas condicionais (`relatorio_pre_geracao_proveniencia_das_flags_selecionadas`) e fontes descartadas (`relatorio_pre_geracao_propostas_de_flags_descartadas`). Gates, resolução de opções, derivação, validação e materialização do contrato MUST continuar rodando com os switches desligados.

#### Scenario: Identidade e destino aparecem antes da command line
- **WHEN** apenas os switches de identidade e destino estão ligados
- **THEN** a identidade da aplicação e o destino absoluto com o resultado da validação são exibidos antes da command line
- **AND** `STOP-CONF-01` e `STOP-CONF-02` continuam sendo exibidos mesmo com os switches desligados

#### Scenario: Proveniência completa e notas condicionais
- **WHEN** apenas `relatorio_pre_geracao_proveniencia_das_flags_selecionadas: true` está ligado
- **THEN** aparecem a tabela `flag / valor final / fonte / notas`, a linha `**Resumo**` e as notas condicionais: `contract_nested_type_definitions` nunca omitida, `id` → `<entidade>Id` (campo técnico), justificativa do `entity_name` inferido, valor rejeitado pela regex e aviso de `MyEntity`

#### Scenario: Fontes descartadas completas
- **WHEN** apenas `relatorio_pre_geracao_propostas_de_flags_descartadas: true` está ligado
- **THEN** aparece antes da execução somente a tabela `flag / valor proposto` das propostas descartadas

#### Scenario: Desligados ainda executam
- **WHEN** todos os switches de pré-execução estão desligados
- **THEN** Gates A–D, resolução de opções, derivação, validação, materialização do contrato e Maven continuam rodando e nenhum bloco de pré-execução é exibido

### Requirement: Verificação controlada por switches e falhas sempre visíveis
O procedimento SHALL exibir cada resultado de verificação sob seu sub-switch (`relatorio_verificacao_pos_geracao_pos_geracao_caminho_absoluto_e_pom_do_modulo`, `relatorio_verificacao_pos_geracao_pos_geracao_package_da_entidade_gerada`, `relatorio_verificacao_pos_geracao_pos_geracao_copia_byte_a_byte_do_contrato`, `relatorio_verificacao_pos_geracao_pos_geracao_resultado_da_compilacao_maven`, `relatorio_verificacao_pos_geracao_pos_geracao_dominio_filho_no_projeto_pai`), mantendo todas as verificações e a comparação byte a byte sempre executadas. Falhas de verificação ou compilação MUST exibir comando e erro relevante, e o diagnóstico de `11/03` MUST aparecer sempre em falha.

#### Scenario: Cada sub-switch exibe o seu bloco
- **WHEN** apenas `relatorio_verificacao_pos_geracao_pos_geracao_caminho_absoluto_e_pom_do_modulo: true` está ligado
- **THEN** aparece somente o caminho absoluto do módulo com a confirmação do `pom.xml`, sem package, contrato, compilação ou domínio-filho

#### Scenario: Verificações continuam rodando desligadas
- **WHEN** todos os switches de verificação estão desligados
- **THEN** a validação do módulo e do `package`, a comparação byte a byte do contrato e o `mvn clean compile` continuam sendo executados

#### Scenario: Falha sempre visível
- **WHEN** a compilação ou a verificação falha com `relatorio_verificacao_pos_geracao` desligado
- **THEN** o comando, a saída relevante e o diagnóstico detalhado aparecem como mensagem de erro ou parada obrigatória
- **WHEN** a falha ocorre com `relatorio_verificacao_pos_geracao` ligado
- **THEN** o diagnóstico detalhado entra no bloco de verificação

#### Scenario: Verificação específica do domínio-filho
- **WHEN** o módulo é `domain-child` e `relatorio_verificacao_pos_geracao_pos_geracao_dominio_filho_no_projeto_pai: true` está ligado
- **THEN** aparecem o `mvn -q test-compile` no pai, o contrato namespaced e a confirmação de que o pai não recebeu `pom.xml` nem `ApiStarter.java`
- **WHEN** o switch está desligado
- **THEN** a verificação do pai continua sendo executada sem exibir o bloco

### Requirement: Relatório final controlado por switches
O procedimento SHALL exibir tokens por `relatorio_resultado_da_geracao_consumo_de_tokens_por_fase`, economia por `relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate`, resumo final por `relatorio_resultado_da_geracao_resumo_geral_do_ciclo` e relatório do domínio-filho por `relatorio_resultado_da_geracao_detalhes_do_dominio_filho`. A classificação de `11/04` MUST ser calculada sempre e publicada somente no resumo final; o checklist de saídas obrigatórias de `11/05` permanece conferência interna, sem bloco próprio.

#### Scenario: Só o macrogrupo final ligado
- **WHEN** `relatorio_resultado_da_geracao: true` está ligado sem sub-blocos explícitos
- **THEN** tokens, economia, resumo final e domínio-filho aparecem, sem pré-execução e sem verificação detalhada

#### Scenario: Tokens e economia
- **WHEN** `relatorio_resultado_da_geracao_consumo_de_tokens_por_fase: true` está ligado
- **THEN** aparece a tabela de tokens por etapa marcada como estimativa
- **WHEN** `relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate: true` está ligado
- **THEN** aparecem os arquivos gerados, a estimativa de boilerplate e a economia absoluta e percentual

#### Scenario: Resumo final completo
- **WHEN** `relatorio_resultado_da_geracao_resumo_geral_do_ciclo: true` está ligado
- **THEN** o resumo final traz Gates, citação do use-case, destino, command line, package, contrato, compilação, classificação, proveniência resumida, descartadas resumidas, avisos e pendências

#### Scenario: Relatório do domínio-filho
- **WHEN** o módulo é `domain-child` e `relatorio_resultado_da_geracao_detalhes_do_dominio_filho: true` está ligado
- **THEN** aparecem os alvos copiados, a quantidade de arquivos, o contrato namespaced, o sandbox removido, o lock e o journal, e os passos manuais
- **WHEN** o módulo é `domain-root`
- **THEN** o bloco do domínio-filho fica vazio

#### Scenario: Classificação calculada mesmo sem publicação
- **WHEN** `relatorio_resultado_da_geracao_resumo_geral_do_ciclo` está desligado
- **THEN** a classificação do módulo continua sendo calculada internamente, mas não é publicada

### Requirement: Bloco destacado de confirmação mínima
Em ciclo concluído com sucesso, quando `relatorio_resultado_da_geracao_resumo_geral_do_ciclo` estiver desligado, o procedimento SHALL exibir um bloco destacado de confirmação mínima com entidade, pacote completo da entidade, aplicação e destino do spec (`destino_validado` da marcação `PASTA DE DESTINO`). O bloco MUST NOT aparecer em falha nem ser duplicado quando o resumo final estiver ligado.

#### Scenario: Todos os switches desligados
- **WHEN** o ciclo termina com sucesso e todos os switches estão desligados
- **THEN** a saída textual final do procedimento é apenas o bloco destacado com Entidade, Pacote, Aplicação e Destino
- **AND** em `domain-child` o Destino é o `destino_validado` do spec

#### Scenario: Resumo final ligado não duplica
- **WHEN** `relatorio_resultado_da_geracao_resumo_geral_do_ciclo: true` e o ciclo termina com sucesso
- **THEN** o próprio resumo final confirma o resultado e nenhum bloco extra de confirmação aparece

#### Scenario: Falha não exibe confirmação
- **WHEN** a geração, a verificação ou a compilação falha ou uma parada dura é acionada
- **THEN** o bloco de confirmação não aparece e as mensagens de erro ou parada são exibidas normalmente

### Requirement: Dono único de exibição e ausência de vazamento
Cada conteúdo SHALL ter um único dono de exibição: proveniência completa em `relatorio_pre_geracao_proveniencia_das_flags_selecionadas`; resumida em `relatorio_resultado_da_geracao_resumo_geral_do_ciclo`; descartadas completas em `relatorio_pre_geracao_propostas_de_flags_descartadas`; resumidas em `relatorio_resultado_da_geracao_resumo_geral_do_ciclo`; verificação detalhada em `relatorio_verificacao_pos_geracao_*`; resultado resumido da compilação e classificação em `relatorio_resultado_da_geracao_resumo_geral_do_ciclo`. Bloco desligado MUST NOT vazar conteúdo em outro bloco.

#### Scenario: Composição só com proveniência
- **WHEN** apenas `relatorio_pre_geracao_proveniencia_das_flags_selecionadas: true` está ligado
- **THEN** aparecem a tabela de proveniência antes da geração e o bloco destacado de confirmação ao final, sem identidade, destino, descartadas, verificação, tokens, economia ou resumo final

#### Scenario: Sem vazamento entre blocos
- **WHEN** um switch de bloco está desligado
- **THEN** o conteúdo desse bloco não aparece por outro bloco nem pelo bloco de confirmação mínima

### Requirement: Mensagens não suprimidas e avisos condicionados
Os switches MUST NOT suprimir paradas duras `STOP-*`, correções de gate, perguntas de confirmação (`STOP-CONF-01`, `STOP-CONF-02` e opções inválidas), falhas de geração, verificação ou compilação, aviso de chaves com aparência de segredo antes de gravar o contrato nem a execução real das etapas. Os avisos de default `MyEntity`, rejeição por regex e flag inexistente do contrato SHALL aparecer somente dentro dos blocos de proveniência ou fontes descartadas correspondentes.

#### Scenario: Paradas, gates e perguntas continuam visíveis
- **WHEN** qualquer switch está desligado e uma parada dura, correção de gate ou pergunta de confirmação é acionada
- **THEN** a parada, a correção de gate ou a pergunta é exibida normalmente

#### Scenario: Aviso de segredo continua visível
- **WHEN** o contrato tem chaves com aparência de segredo e todos os switches de relatório estão desligados
- **THEN** o aviso antes de gravar o contrato é exibido normalmente

#### Scenario: Avisos da proveniência condicionados
- **WHEN** `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` está desligado
- **THEN** o aviso de `MyEntity` e a rejeição por regex não aparecem
- **WHEN** `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` está ligado
- **THEN** esses avisos aparecem dentro do bloco de proveniência

#### Scenario: Aviso de flag inexistente condicionado
- **WHEN** `relatorio_pre_geracao_propostas_de_flags_descartadas` está desligado
- **THEN** o aviso de flag inexistente não aparece
- **WHEN** `relatorio_pre_geracao_propostas_de_flags_descartadas` está ligado
- **THEN** esse aviso aparece dentro da tabela de fontes descartadas

### Requirement: Inventário, documentação e testes preservados
O procedimento MUST preservar o inventário de 54 arquivos (48 Markdown e 6 JSON) e o mapa, sem arquivo novo; o rebuild MUST regerar selos e manifesto e reinstalar o JAR. A documentação do prompt inicial SHALL declarar o bloco de switches com padrão desligado, e os testes de contrato SHALL fixar as regras desta capability.

#### Scenario: Inventário intacto no rebuild
- **WHEN** o build valida o mapa e o stamper
- **THEN** os 54 arquivos existem sem arquivo novo no mapa, com selos e manifesto regenerados e o JAR reinstalado

#### Scenario: Documentação e testes dos switches
- **WHEN** a suíte de contrato roda
- **THEN** o README documenta o bloco `RELATÓRIOS DE SAÍDA` com ausência valendo `false`, os switches não entram no catálogo Maven e as regras de leitura, precedência, bloco mínimo e não vazamento estão cobertas
