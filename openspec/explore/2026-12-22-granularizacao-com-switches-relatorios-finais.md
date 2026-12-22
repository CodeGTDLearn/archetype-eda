# Switches de exibição dos relatórios do ciclo do archetype EDA

- Data: 2026-12-22
- Comando: /openspec/explore
- Branch: 038-granularizacao-com-switches-relatorios-finais
- Slug: granularizacao-com-switches-relatorios-finais

## Contexto

O ciclo do archetype EDA hoje exibe três blocos fixos: pré-execução (identidade,
destino, proveniência e fontes descartadas), verificação (módulo, package, cópia
do contrato, compilação e domínio-filho) e relatório final (tokens, economia,
resumo, classificação e domínio-filho). Só `relatorio_etapas` é configurável no
prompt inicial, com padrão desligado.

A proposta explorada transforma cada bloco em switch de exibição no prompt
inicial, com macrogrupos e sub-blocos, mantendo execução, gates, derivação,
validação, materialização do contrato, geração, verificação e compilação
intactas. Todos os switches nascem `false`; em sucesso, com
`relatorio_final_resumo=false`, aparece apenas um bloco destacado de confirmação
mínima.

## Perguntas

- A arquitetura de macrogrupos + sub-blocos com precedência
  sub-bloco > macrogrupo > `false` cobre todas as exibições do procedimento?
- Onde ficam as regras dos novos switches dentro do JAR?
- O que os testes de contrato existentes fixam nesses arquivos?
- Quais avisos de proveniência podem sumir quando o bloco é desligado?
- Qual é o "destino" exibido no bloco mínimo em `domain-root` e `domain-child`?

## Descobertas

- O dono real da instrução de auditoria é
  `src/main/resources/META-INF/archetype_prompt_audit/audit-instruction.md`, não
  o fonte de `01-validar-a-entrada.md`.
  - O `ArchetypePromptAuditStamper` injeta essa instrução apenas na cópia
    empacotada de `01/01`, antes da linha de selo.
  - `PromptAuditProcedureContractTest` 1.13 e `PromptAuditStamperContractTest`
    1.17 exigem que o fonte de `01/01` continue sem o bloco de auditoria e sem
    selo.
  - A seção "Switches dos blocos de saída" pode ir no fonte de `01/01` ou no
    `audit-instruction.md`; o local escolhido muda o selo do arquivo e quais
    testes leem a seção.

- `ProcedureContractTest` 1.4 falha o build para qualquer token em backticks no
  formato `snake_case` que não seja flag do catálogo nem esteja em
  `nonFlagTerms`.
  - `relatorio_final` já está em `nonFlagTerms` como token de pipeline.
  - Os demais nomes novos (`relatorio_pre_execucao`, `relatorio_verificacao`,
    sub-blocos `relatorio_*`) e `relatorio_etapas` (se citado no procedimento)
    precisam entrar em `nonFlagTerms` ou o build quebra.
  - O plano não cita essa allowlist nem a suíte `ProcedureContractTest`.

- O exemplo de caminho do bloco de confirmação
  (`C:\Users\<usuario>\...`) não pode ser copiado para arquivo do procedimento
  nem para a instrução de auditoria.
  - `DestinationContractTest` 5.1 proíbe `C:\Users\`, `/Users/` e `/home/` na
    cópia empacotada do procedimento.
  - Usar placeholder (`<destino>/<artifactId>`) no texto do procedimento.

- Testes existentes fixam frases e títulos que precisam sobreviver à reescrita:
  - `DestinationContractTest` 3.3: `11/05` contém
    `destino de geração: caminho absoluto`.
  - `DestinationContractTest` 3.6: `06/03` contém `antes de executar`.
  - `DestinationContractTest` 4.4: `10/01` contém `não é flag`.
  - `CatalogSyncContractTest` 4.1: `10/01` contém
    `contract_nested_type_definitions` e `Não omita`.
  - `ProcedureContractTest` 1.24: `## 1. Quando mostrar` existe só em `10/01`.
  - `HardStopContractTest` 4.1: toda linha com a palavra `pare` precisa citar
    código `STOP-*` registrado.
  - `HardStopContractTest` 4.4: o procedimento não pode conter padrão de segredo
    do tipo `token:` ou `secret:`.
  - `PromptAudit*`: a instrução de auditoria não pode citar termos internos de
    harness nem `password`, `secret` ou `api_key`.

- `10/01` §1 e §8 e `10/02` §3 ainda dizem que a tabela/resumo "volta no
  relatório final".
  - O plano concentra o resumo final em `11/05` sob `relatorio_final_resumo`.
  - Esses pontos precisam ser reescritos para dono único e coerência com
    `relatorio_pre_execucao_*` e `relatorio_final_resumo` desligados.
  - `10/01` afirma que tabela e command line são "obrigatórias"; com switches
    desligados, a exibição deixa de ser obrigatória.

- O conteúdo descrito para `relatorio_final_resumo` inclui "citação do use-case"
  e "descartadas resumidas", que não existem hoje em `11/05` §3.
  - Hoje `11/05` §3 lista Gates, destino, command line, package, contrato,
    compilação, classificação, proveniência resumida e avisos/pendências.
  - `10/02` §3 já remete a um resumo de descartadas no relatório final, mas
    `11/05` não o enumera.
  - São acréscimos implícitos do plano ao resumo final.

- Há avisos ligados à proveniência que o plano manda condicionar ao bloco:
  - `04/02` manda "notifique o operador" quando o default `MyEntity` é aplicado.
  - `08/02` chama a rejeição por regex de "erro barulhento; nunca há fallback
    silencioso".
  - `04/01` manda "ignore com aviso" flag inexistente no contrato.
  - Com `relatorio_pre_execucao_proveniencia=false` (ou
    `relatorio_pre_execucao_fontes_descartadas=false`), esses avisos deixam de
    aparecer. Ou são avisos que sobrevivem aos switches (como falhas/segredo),
    ou o texto desses arquivos precisa deixar claro que a notificação pertence
    ao bloco.

- O bloco mínimo pede "pasta de destino criada".
  - Em `domain-root`, o módulo nasce em `<destino>/<artifactId>` (`06/03` §1).
  - Em `domain-child`, o filho nasce no sandbox e é copiado para o pai
    (`05/04`, `11/01` §2); o sandbox fica no relatório de domínio-filho.
  - Falta definir se "Destino" no bloco mínimo é o destino do spec
    (`PASTA DE DESTINO`), a pasta do módulo (`<destino>/<artifactId>`) ou o
    destino final do domínio no pai.

- O plano não menciona testes nem README no escopo de alteração.
  - O repositório usa suítes Groovy de contrato e o runner exige que toda suíte
    nova em `src/test/archetype-post-generate/` esteja registrada.
  - `ReadmeConsistencyTest` valida contagens e o bloco de opções do prompt
    (19 linhas); `PromptAuditSwitchContractTest` 4.1 exige que o README
    documente `relatorio_etapas`, "prompt inicial" e "desligado".
  - Nenhum teste atual fixa `Saídas obrigatórias` em `11/05` §4; a troca para
    "executadas e exibidas conforme switch" não quebra teste existente.

- O inventário de 54 arquivos (48 Markdown, 6 JSON) e o mapa permanecem
  intactos; alterações em Markdown existentes mudam os selos e o manifesto
  automaticamente no rebuild.
  - `relatorio_etapas` continua independente e mantém
    `-Dshow_archetype_post_generate_log=true` quando ligado.

- O `AGENTS.md` global/harness pode acrescentar bullets e lista de arquivos
  modificados fora do JAR; a "única saída textual" do ciclo só é garantida para
  o que o procedimento controla.

## Decisoes

- Todos os switches de relatório nascem `false`; ausência também vale `false`.
- Valores `true`, `on` e `sim` ligam; `false`, `off`, `nao`, vazio, ausente ou
  inválido desligam, sem diferenciar maiúsculas; chave repetida usa a última
  ocorrência.
- Macrogrupos ligam os sub-blocos por padrão; sub-bloco declarado explicitamente
  vence o macrogrupo; `relatorio_etapas` é independente.
- Os switches controlam apenas exibição; gates, derivação, validação,
  materialização do contrato, geração, verificação e compilação continuam
  obrigatórios.
- Em sucesso, com `relatorio_final_resumo=false`, exibir o bloco destacado de
  confirmação mínima com entidade, pacote, aplicação e destino; com o resumo
  ligado, não duplicar.
- Cada conteúdo tem um único dono de exibição; proveniência e descartadas
  completas ficam na pré-execução e as resumidas no resumo final.
- Falhas, paradas duras, perguntas, correções de gate e aviso de segredo nunca
  são suprimidos pelos switches.
- Nenhum switch vira flag Maven nem entra no catálogo do archetype; o mapa de 54
  arquivos e o teste de integridade são preservados.

## Em aberto

- Localização da seção de switches: fonte de `01/01` ou `audit-instruction.md`
  injetado.
- Avisos de `MyEntity`, rejeição por regex e flag inexistente: sobrevivem aos
  switches ou pertencem ao bloco de proveniência/descartadas?
- Definição do campo "Destino" no bloco mínimo para `domain-root` e
  `domain-child`.
- Inclusão de "citação do use-case" e "descartadas resumidas" no resumo final.
- Escopo de testes e README: atualizar `nonFlagTerms`, criar/estender suítes de
  contrato dos switches e documentar o bloco-modelo no README.

## Proximo passo

Capturar a mudança com `/openspec/propose` no agente de build, incorporando as
decisões e resolvendo os pontos em aberto antes da implementação.
