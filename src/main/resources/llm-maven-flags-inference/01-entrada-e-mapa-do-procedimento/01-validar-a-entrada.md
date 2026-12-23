**Sequência**: `início` → `01-entrada-e-mapa-do-procedimento/01-validar-a-entrada.md` → `01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md`
**Entradas**: `spec`
**Entrega**: `spec_validada`
**Paradas**: `STOP-IN-01`, `STOP-IN-02`, `STOP-IN-03`, `STOP-IN-04`, `STOP-IN-05`
**Referências normativas**: `13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`; `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Validar a entrada e autorizar ou bloquear o procedimento

Este é o ponto de entrada do **Procedimento para Especificação** do archetype EDA.

Você está lendo um arquivo que viaja dentro do JAR do archetype:

```text
com.eda-archetype:eda-archetype
```

A partir daqui, o JAR é a fonte da verdade do procedimento. O spec que você recebeu contém apenas as entradas personalizáveis.

## 1. Estrutura da entrada

Toda inferência começa por exatamente um spec com duas partes, nesta ordem:

1. use-case: texto;
2. contrato: objeto JSON.

O contrato vem sempre depois do use-case.

O conteúdo de cada parte tem um dono único:

- use-case: `02-resolucao-das-entradas-do-spec/01-resolver-o-use-case.md`;
- contrato: `02-resolucao-das-entradas-do-spec/02-validar-o-contrato-de-entrada.md`;
- destino: `02-resolucao-das-entradas-do-spec/03-resolver-o-destino-da-entrada.md`.

## 2. Gates

Avalie sempre nesta ordem: Gate A, Gate B, Gate C, Gate D.

Cada gate é uma decisão deste prompt. As regras de conteúdo de cada entrada ficam no prompt dono citado em cada gate.

**Gate A — use-case ausente**

Pare com STOP-IN-01 quando o use-case não existir, estiver em branco ou não tiver marcador.

- Não leia nem avalie o contrato.
- Não derive entidade, atributos ou flags.
- Os marcadores do use-case estão em `02-resolucao-das-entradas-do-spec/01-resolver-o-use-case.md`.

**Gate B — contrato ausente**

Pare com STOP-IN-02 quando o use-case existir e o contrato:

- não existir;
- estiver em branco;
- for `{}`;
- não for um objeto JSON.

Não infira o nome pelo use-case.

Não use default (`MyEntity`).

Não emita `entity_contract_file_path=none`.

- A forma válida do contrato está em `02-resolucao-das-entradas-do-spec/02-validar-o-contrato-de-entrada.md`.

**Gate C — ordem violada**

Pare com STOP-IN-03 quando o contrato aparecer antes do use-case no spec.

A posição do contrato precisa ser maior que a posição da última ocorrência do marcador de use-case.

**Gate D — destino de geração ausente, inválido ou proibido**

Avalie depois dos Gates A, B e C.

Pare com STOP-IN-04 e pergunte — sem derivar e sem executar — quando a pasta de destino:

- não estiver declarada no spec (marcação `PASTA DE DESTINO` ausente);
- for caminho relativo, contiver `~` ou sinalização de fim de arquivo;
- estiver dentro da árvore do archetype.

As regras do destino estão em `02-resolucao-das-entradas-do-spec/03-resolver-o-destino-da-entrada.md`.

**Identidade da aplicação**

Application name ou `PACKAGE BASE` explícito ausente, em branco ou inválido para com STOP-IN-05.

- application name: `02-resolucao-das-entradas-do-spec/04-resolver-application-name.md`;
- package base: `02-resolucao-das-entradas-do-spec/05-resolver-pacote-base.md`.

Nenhum gate admite exceção, contorno ou tentativa de prosseguir.

O que um gate **admite** é a correção da entrada. Um gate acionado interrompe o fluxo e reporta o que falta. O operador pode fornecer a entrada que falta, e o procedimento recomeça do começo. Isso não é exceção — é o caminho normal. O que nenhum gate admite é **prosseguir** com o defeito presente.

## 3. Contrato de Parada Dura

Toda parada dura usa este contrato. A mensagem tem 10 campos e é escrita em português.

| # | Campo | Regra |
|---:|---|---|
| 1 | Código | `STOP-<CATEGORIA>-<NN>`, único, no título |
| 2 | O que aconteceu | Fato objetivo, em uma frase curta |
| 3 | Onde está | Nome legível da seção e caminho, campo ou comando |
| 4 | Por que parou | A regra que exigiu a parada, em linguagem simples |
| 5 | O que não foi executado | Nenhuma derivação, nenhum Maven, nenhum módulo |
| 6 | Opções de correção | 2 ou 3 opções, com exemplo em cada uma |
| 7 | Sugestão | A opção recomendada e o motivo |
| 8 | Como retomar | O que corrigir e de onde recomeçar |
| 9 | O que não fazer | Proibições específicas do caso |
| 10 | Segurança | Não expor segredos, credenciais ou o contrato completo |

Regras de redação:

- Uma ideia por frase.
- Cada frase tem no máximo 20 palavras.
- Use voz ativa: "corrija", "salve", "recomece".
- Traduza a sigla ou o termo técnico na primeira aparição.
- Localize o problema pelo nome legível da seção e pelo caminho.
- Use linguagem neutra e factual; não culpe o operador.
- Dê um exemplo concreto em cada opção.

**Template canônico**

```text
---
> ## PARADA DURA — STOP-XXX
>
> **O que aconteceu:** fato objetivo, em uma frase curta.
> **Onde está:** arquivo, seção, campo ou comando — com nome legível.
> **Por que parou:** a regra em linguagem simples; se citar a seção, dê o nome dela.
> **O que não foi executado:** nada foi gerado; nenhum comando do Maven foi rodado.
>
> **Opções de correção:**
> 1. opção acionável, com exemplo.
> 2. opção acionável, com exemplo.
> 3. opção acionável, quando existir.
>
> **Sugestão:** opção recomendada + motivo em uma linha.
> **Como retomar:** o que corrigir e de onde o procedimento recomeça.
> **O que não fazer:** proibições específicas do caso.
> **Segurança:** não exponha segredos, credenciais ou o contrato completo.
> **Dicionário:** `A1` (`13-referencias-normativas-do-procedimento/01-vocabulario-tecnico-das-paradas.md`).
---
```

A linha `Dicionário` é adicional; não conta como um dos 10 campos.

## 4. O que fazer agora

1. Leia `llm-maven-flags-inference/01-entrada-e-mapa-do-procedimento/02-mapa-dos-arquivos-e-ordem-de-execucao.md`.
2. Siga a ordem indicada no índice.
3. Leia todos os arquivos marcados como obrigatórios antes de derivar ou executar.
4. Só então derive a entidade, os atributos e as flags.
5. Mostre a proveniência antes de executar.
6. Execute o Maven, valide o resultado e entregue o relatório.

## 5. Entradas externas permitidas

O spec é o único arquivo externo que você deve consumir. Ele contém:

- tipo de módulo (`RAIZ` ou `SECUNDARIO`), resolvido em `05-gerenciamento-de-modulos/01-resolver-tipo-de-modulo.md`;
- application name, no marcador `APPLICATION NAME`, resolvido em `02-resolucao-das-entradas-do-spec/04-resolver-application-name.md`;
- package base, no marcador `PACKAGE BASE` (opcional), resolvido em `02-resolucao-das-entradas-do-spec/05-resolver-pacote-base.md`;
- use-case, resolvido em `02-resolucao-das-entradas-do-spec/01-resolver-o-use-case.md`;
- contrato JSON, validado em `02-resolucao-das-entradas-do-spec/02-validar-o-contrato-de-entrada.md`;
- tópico de opções do archetype, na marcação `OPÇÕES` (opcional), resolvido em `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md`;
- pasta de destino da geração, na marcação `PASTA DE DESTINO`, resolvida em `02-resolucao-das-entradas-do-spec/03-resolver-o-destino-da-entrada.md`.

Nada disso é regra do archetype. São dados da geração. A pasta de destino pertence ao spec e **nunca** ao contrato.

`spec_validada` confirma a estrutura do spec e o resultado dos gates; cada prompt dono entrega o valor resolvido da sua entrada.

## 6. Switches dos relatórios opcionais do ciclo de geração

Os relatórios opcionais de diagnóstico e resultado da geração do archetype são controlados por switches declarados no prompt inicial como linhas `chave: valor`. Nenhum switch é flag do catálogo Maven, vira `-D` ou entra no catálogo do archetype. Os relatórios podem ser exibidos antes, durante e depois do ciclo de geração; a ausência de chave vale `false`.

### 6.1 Leitura

- Ligam: `true`, `on` ou `sim`, sem diferenciar maiúsculas de minúsculas.
- Desligam: ausência, `false`, `off`, `nao`, vazio ou qualquer valor inválido, sem acionar parada.
- Se a mesma chave aparecer mais de uma vez, prevalece a última ocorrência.
- Padrão: todos os switches nascem desligados; ausência também vale `false`.

### 6.2 Macrogrupos e sub-blocos

- Macrogrupos agregadores: `relatorio_pre_geracao`, `relatorio_verificacao_pos_geracao` e `relatorio_resultado_da_geracao`.
- Auditoria independente: `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia`.
- Sub-blocos de pré-geração: `relatorio_pre_geracao_coordenadas_do_modulo`, `relatorio_pre_geracao_destino_absoluto_validado`, `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` e `relatorio_pre_geracao_propostas_de_flags_descartadas`.
- Sub-blocos de verificação pós-geração: `relatorio_verificacao_pos_geracao_caminho_absoluto_e_pom_do_modulo`, `relatorio_verificacao_pos_geracao_package_da_entidade_gerada`, `relatorio_verificacao_pos_geracao_copia_byte_a_byte_do_contrato`, `relatorio_verificacao_pos_geracao_resultado_da_compilacao_maven` e `relatorio_verificacao_pos_geracao_dominio_filho_no_projeto_pai`.
- Sub-blocos de resultado da geração: `relatorio_resultado_da_geracao_consumo_de_tokens_por_fase`, `relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate`, `relatorio_resultado_da_geracao_resumo_geral_do_ciclo` e `relatorio_resultado_da_geracao_detalhes_do_dominio_filho`.

Cada macrogrupo é o default dos seus sub-blocos. Um sub-bloco declarado explicitamente vence o macrogrupo; se nem o macrogrupo nem o sub-bloco forem declarados, o sub-bloco vale `false`. Não há propagação entre famílias, e `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia` permanece independente.

Conteúdo exibido por switch (uma linha por switch):

- `relatorio_pre_geracao` — macrogrupo que liga por padrão os quatro relatórios de pré-geração.
- `relatorio_verificacao_pos_geracao` — macrogrupo que liga por padrão os cinco relatórios de verificação pós-geração.
- `relatorio_resultado_da_geracao` — macrogrupo que liga por padrão os quatro relatórios de resultado da geração.
- `relatorio_auditoria_da_trilha_dos_prompts_de_inferencia` — auditoria da trilha dos prompts de inferência do pré-processamento, com comando Maven mascarado, código de saída, log do pós-processamento e tabela única do verificador.
- `relatorio_pre_geracao_coordenadas_do_modulo` — application name, package base, `groupId`, `artifactId`, `package`, pacote completo da entidade e nome do jar.
- `relatorio_pre_geracao_destino_absoluto_validado` — destino absoluto da `PASTA DE DESTINO` e resultado da validação, antes de executar.
- `relatorio_pre_geracao_proveniencia_das_flags_selecionadas` — tabela flag/valor final/fonte/notas, resumo por fonte e avisos condicionais.
- `relatorio_pre_geracao_propostas_de_flags_descartadas` — tabela flag/valor proposto das propostas que não entraram na geração.
- `relatorio_verificacao_pos_geracao_caminho_absoluto_e_pom_do_modulo` — caminho absoluto do módulo gerado e confirmação do `pom.xml`.
- `relatorio_verificacao_pos_geracao_package_da_entidade_gerada` — resultado da validação do `package` no arquivo da entidade gerada.
- `relatorio_verificacao_pos_geracao_copia_byte_a_byte_do_contrato` — resultado da cópia byte a byte do contrato para `src/test/resources/contracts/<dominio>/contract.json`.
- `relatorio_verificacao_pos_geracao_resultado_da_compilacao_maven` — resultado do `mvn clean compile` e caminho absoluto onde compilou.
- `relatorio_verificacao_pos_geracao_dominio_filho_no_projeto_pai` — `mvn -q test-compile` no pai, contrato namespaced e confirmação de que o pai não recebeu `pom.xml` nem `ApiStarter.java` do filho.
- `relatorio_resultado_da_geracao_consumo_de_tokens_por_fase` — tabela estimada de tokens de entrada, saída e total por fase.
- `relatorio_resultado_da_geracao_economia_de_tokens_em_boilerplate` — arquivos gerados e estimativa de tokens economizados frente à escrita manual, em absoluto e percentual.
- `relatorio_resultado_da_geracao_resumo_geral_do_ciclo` — Gates A–D, citação do use-case, destino, command line, validações, compilação, classificação, proveniência e descartadas resumidas, avisos e pendências.
- `relatorio_resultado_da_geracao_detalhes_do_dominio_filho` — alvos copiados, número de arquivos, contrato namespaced, sandbox removido, lock/journal e passos manuais.

### 6.3 Regra de exibição

Os switches controlam somente a exibição. Gates, resolução de opções, derivação, validação, materialização do contrato, geração, verificação e compilação continuam obrigatórios com qualquer combinação de switches.

- O bloco só aparece quando o switch correspondente está ligado; bloco desligado não vaza conteúdo em outro bloco.
- Cada conteúdo tem um dono único de exibição, conforme os prompts donos.
- Nunca são suprimidos pelos switches: paradas duras `STOP-*`, correções de gate, perguntas de confirmação (`STOP-CONF-01`, `STOP-CONF-02` e opções inválidas), falhas de geração, verificação ou compilação, o aviso de chaves com aparência de segredo antes de gravar o contrato e a execução real das etapas.

### 6.4 Bloco destacado de confirmação mínima

Em ciclo concluído com sucesso, quando `relatorio_resultado_da_geracao_resumo_geral_do_ciclo` estiver desligado, exiba o bloco destacado de confirmação mínima:

```text
---
> ## ✅ MÓDULO GERADO COM SUCESSO
>
> - **Entidade:** <entity_name>
> - **Pacote:** <pacote completo da entidade>
> - **Aplicação:** <application name>
> - **Destino:** <destino_validado>
> - **Módulo gerado em:** <destino_validado>/<application name>
> - **Compilação:** concluída com BUILD SUCCESS usando JDK <jdk_usado> (<distribuicao_jdk>), pois o Maven padrão usa JDK <jdk_padrao_maven> e o projeto foi gerado com Java <java_version>.
> - **IntelliJ IDEA:** projeto <application name> aberto.
---
```

- O campo `Destino` é o `destino_validado` da marcação `PASTA DE DESTINO`, inclusive no `domain-child`.
- O campo `Módulo gerado em` é o caminho absoluto do módulo gerado, sempre `<destino_validado>/<application name>` (equivalente a `<destino>/<artifactId>` de `06/03` e `11/02`).
- O campo `Compilação` reporta o resultado real do `mvn clean compile` (`BUILD SUCCESS`), o JDK usado (`<jdk_usado>` e `<distribuicao_jdk>`), o JDK padrão do Maven (`<jdk_padrao_maven>`) e o `java_version` do projeto; preencha com os valores reais do ambiente e da execução, nunca com valores fixos.
- O campo `IntelliJ IDEA` confirma a abertura do projeto gerado no IntelliJ IDEA apenas quando o comando de abertura for executado com sucesso; se não for possível abrir, informe o motivo em vez de afirmar a abertura.
- Quando `relatorio_resultado_da_geracao_resumo_geral_do_ciclo` estiver ligado, o resumo final já confirma o resultado e o bloco não é repetido.
- Em falha, o bloco não aparece; as mensagens de erro ou parada continuam sendo exibidas normalmente.
