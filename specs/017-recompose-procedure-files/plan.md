# Implementation Plan: Recompor o Procedimento Empacotado em 29 Arquivos com Dono Único por Regra

**Branch**: `017-recompose-procedure-files` | **Date**: 2026-12-02 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/017-recompose-procedure-files/spec.md`

**Note**: Este plano foi criado do zero porque `plan.md` não existia.

## Summary

A feature reorganiza o procedimento empacotado `llm-maven-flags-inference/` para que cada regra tenha um único dono. Hoje a porta de entrada mistura validação, paradas, políticas e integridade, e os demais prompts repetem classificação, tipos, formatos e regras de comando. A mudança cria uma quinta subpasta com quatro referências normativas, 17 prompts executáveis e 2 documentos de enquadramento; preserva os 6 JSON; remove os 13 Markdown antigos; e atualiza as 11 suítes e a documentação pública.

O resultado tem 29 arquivos em cinco subpastas, com distribuição 2 / 7 / 10 / 6 / 4: 23 Markdown e 6 JSON. As regras são movidas sem mudança de sentido. O comportamento do archetype, o catálogo, os templates, o pós-processador e os 6 JSON permanecem intactos. Nenhum redirect ou cópia de compatibilidade é criado.

O trabalho é dividido em cinco fases independentes: separar as referências; criar a cadeia executável; eliminar os antigos proprietários; atualizar as guardas automatizadas; e atualizar a documentação pública. Cada fase tem resultado mensurável e critério de aceite próprios.

## Technical Context

**Language/Version**: Java 17 na constitution; JDK 21 no CI; Maven 3.9.x, validado com 3.9.16; Groovy 4.0.28; recursos Markdown e JSON. Fontes: `.specify/memory/constitution.md`, `pom.xml`, `README.md` e `.github/workflows/ci.yml`.

**Primary Dependencies**: Maven Archetype Plugin 3.4.1; `archetype-packaging` 3.4.1; `xml-maven-plugin` 1.2.1; `groovy-maven-plugin` 2.1.1; Groovy 4.0.28; `groovy-json` 4.0.28; JUnit 4.13.2; Velocity 2.4.1 em escopo de teste. Nenhuma dependência nova é necessária. Fonte: `pom.xml`.

**Storage**: sistema de arquivos e JAR; sem banco de dados. Hoje o procedimento tem 19 arquivos em quatro subpastas; o alvo é 29 arquivos em cinco subpastas, sendo 23 Markdown e 6 JSON. Fontes: `README.md` e `spec.md`.

**Testing**: 46 suítes Groovy registradas no runner (48 arquivos Groovy, incluindo 2 auxiliares) em `src/test/archetype-post-generate`, executadas pelo runner `src/test/groovy/run-archetype-post-generate-tests.groovy` na fase `test`; 11 suítes são afetadas por esta feature. Comandos de aceite: `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Fontes: `pom.xml`, `README.md`, diretório de suítes e `spec.md`.

**Target Platform**: JAR consumido por agentes e operadores; Windows e POSIX; CI em `windows-latest` com JDK 21. Fontes: `.github/workflows/ci.yml`, `README.md` e `specs/016-remove-legacy-redirect/plan.md`.

**Project Type**: archetype Maven e promptware. Fontes: `pom.xml`, `README.md` e `spec.md`.

**Performance Goals**: a feature não define meta própria. A guarda de regressão de no máximo 10% sobre a linha de base local de `mvn -B test`, registrada no plano 015, não é critério de aceite desta feature. Decisão em `research.md` (D7). Fonte: `specs/016-remove-legacy-redirect/plan.md`.

**Constraints**: 29 arquivos (23 Markdown e 6 JSON) em cinco subpastas com distribuição 2 / 7 / 10 / 6 / 4; 17 prompts executáveis com cinco campos; 2 documentos de enquadramento; 4 referências normativas; 6 JSON intactos; remover os 13 Markdown antigos sem redirects; atualizar as 11 suítes; atualizar `README.md` e `_gen/speckit-gen-constitution.md:211`; preservar 18 códigos, 18 mensagens, 20 termos, catálogo, templates e pós-processador; não alterar o comportamento das regras; não reescrever specs históricas; não editar `target/` nem `graphify-out/` à mão. Fonte: `spec.md`.

**Scale/Scope**: 5 fases; 23 Markdown novos; 13 Markdown removidos; 11 suítes atualizadas; 2 documentos públicos atualizados; 0 dependências novas; 29 arquivos no resultado. Fontes: `spec.md` e `pom.xml`.

**Paradigma**: HÍBRIDO. O projeto combina scripts Groovy, templates Java e templates de texto do archetype.

**Sources**: `.specify/memory/constitution.md`; `specs/017-recompose-procedure-files/spec.md`; `specs/016-remove-legacy-redirect/plan.md`; `README.md`; `pom.xml`; `.github/workflows/ci.yml`; `src/test/groovy/run-archetype-post-generate-tests.groovy`; diretório `src/test/archetype-post-generate/`; árvore de `src/`; `src/main/resources/llm-maven-flags-inference/`.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio | Como o plano se relaciona | Status |
|---|---|---|
| I. Modularidade por Chave de Ativação | A feature não cria nem altera capacidade opcional; apenas move regras para donos únicos. Nenhuma flag nova é introduzida e o catálogo permanece intacto. | ✅ PASS |
| II. Convenção Fixa de Nomenclatura para Artefatos de Extensão | Os novos arquivos seguem a convenção de pasta e de nome; os 13 nomes antigos são removidos; as guardas anti-drift passam a apontar para os nomes novos. | ✅ PASS |
| III. Pacote por Funcionalidade no Código Gerado | Nenhum pacote Java gerado é alterado. A mudança fica em recursos do procedimento, suítes e documentação. | ✅ PASS |
| IV. Binding Duplo de Configuração Externalizada | Nenhuma propriedade de configuração externalizada é criada ou alterada. | ✅ PASS |
| V. Credenciais Nunca Entram no Repositório | Nenhuma credencial ou segredo é introduzido. As suítes leem apenas arquivos locais e o JAR instalado. | ✅ PASS |
| VI. Validar Antes de Culpar o Código | A verificação final exige `mvn -B clean install "-Darchetype.test.skip=true"` antes da checagem opt-in do JAR. Se o artefato estiver velho, a correção é reinstalar e repetir. | ✅ PASS |

**Reavaliação pós-desenho**: depois de definir `research.md`, `data-model.md`, `contracts/` e `quickstart.md`, os seis princípios continuam atendidos. Não há violação a justificar no Complexity Tracking.

## Project Structure

### Documentation (this feature)

```text
specs/017-recompose-procedure-files/
├── plan.md              # Este arquivo
├── research.md          # Fase 0: decisões técnicas
├── data-model.md        # Fase 1: entidades e invariantes
├── quickstart.md        # Fase 1: roteiro de validação
├── contracts/
│   ├── procedure-inventory.md    # Inventário, ordem e donos
│   ├── prompt-interface.md       # Cabeçalho dos 17 prompts
│   ├── verification-suites.md    # Contrato das 11 suítes
│   └── public-docs.md            # README e constitution
├── checklists/
│   └── requirements.md
├── _gen/
│   ├── speckit-gen-plan.md
│   └── speckit-gen-specify.md
└── spec.md
```

`tasks.md` não é criado por este comando; ele pertence ao `/speckit.tasks`.

### Source Code (repository root)

```text
src/
├── main/
│   └── resources/
│       └── llm-maven-flags-inference/                 # 29 arquivos, 5 subpastas
│           ├── 01-inicializacao/                      # 2 arquivos
│           │   ├── 00-validar-o-spec-de-entrada-e-autorizar-ou-bloquear-o-procedimento.md
│           │   └── 01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md
│           ├── 02-procedimento-do-agente/             # 7 arquivos
│           │   ├── 01-definir-o-papel-do-agente-e-as-restricoes-de-interpretacao-e-execucao.md
│           │   ├── 02-localizar-o-archetype-verificar-sua-integridade-e-carregar-o-catalogo-de-flags.md
│           │   ├── 03-preparar-as-coordenadas-do-modulo-o-destino-e-os-parametros-nativos-da-geracao.md
│           │   ├── 04-montar-a-linha-de-comando-do-maven-com-os-parametros-e-as-flags-validadas.md
│           │   ├── 05-executar-a-geracao-do-modulo-com-o-comando-maven-preparado.md
│           │   ├── 06-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md
│           │   └── 07-classificar-os-entregaveis-gerados-e-emitir-o-relatorio-final-do-procedimento.md
│           ├── 03-regras-de-formacao-do-contrato/     # 10 arquivos
│           │   ├── 01-classificar-as-chaves-do-contrato-em-flags-metadados-e-atributos-de-negocio.md
│           │   ├── 02-resolver-o-nome-e-o-pacote-da-entidade-a-partir-do-contrato-e-do-spec.md
│           │   ├── 03-extrair-normalizar-e-serializar-os-atributos-de-negocio-da-entidade.md
│           │   ├── 04-resolver-o-sistema-de-tipos-dos-atributos-enums-e-imports.md
│           │   ├── 05-derivar-o-modelo-dos-objetos-aninhados-e-suas-definicoes-de-pojos.md
│           │   ├── 06-serializar-as-definicoes-de-tipos-aninhados-enums-e-imports-em-flags.md
│           │   ├── 07-selecionar-o-valor-final-de-cada-flag-pela-precedencia-das-fontes.md
│           │   ├── 08-validar-os-valores-selecionados-das-flags-contra-as-regras-do-catalogo.md
│           │   ├── 09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md
│           │   └── 10-relatar-a-proveniencia-dos-valores-selecionados-e-as-fontes-descartadas.md
│           ├── 04-templates-de-contrato/              # 6 JSON intactos
│           │   ├── 01-schema-contrato.json
│           │   ├── 02-contrato-plano.json
│           │   ├── 03-contrato-objetos-aninhados.json
│           │   ├── 04-contrato-enums.json
│           │   ├── 05-contrato-tipos-do-projeto.json
│           │   └── 06-contrato-attributes-explicito.json
│           └── 05-referencias-normativas-do-procedimento/  # 4 arquivos
│               ├── 01-definir-o-vocabulario-controlado-das-mensagens-de-parada.md
│               ├── 02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md
│               ├── 03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md
│               └── 04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md
└── test/
    ├── archetype-post-generate/                       # 11 suítes afetadas
    │   ├── BuildArtifactsTest.groovy
    │   ├── PathRenameContractTest.groovy
    │   ├── ProcedureEntryRenameContractTest.groovy
    │   ├── ContractRuleRenameContractTest.groovy
    │   ├── FileRenameContractTest.groovy
    │   ├── ContractTemplateRenameContractTest.groovy
    │   ├── HardStopContractTest.groovy
    │   ├── DestinationContractTest.groovy
    │   ├── CatalogSyncContractTest.groovy
    │   ├── ProcedureContractTest.groovy
    │   └── ReadmeConsistencyTest.groovy
    └── groovy/
        └── run-archetype-post-generate-tests.groovy   # inalterado
```

**Structure Decision**: o repositório continua com um módulo Maven único. A mudança de produção fica restrita a `src/main/resources/llm-maven-flags-inference/`: quatro Markdown novos na Fase 1, dezenove na Fase 2 e treze remoções na Fase 3. As suítes permanecem em `src/test/archetype-post-generate/`, com os mesmos nomes e o mesmo registro no runner. A documentação pública fica em `README.md` e `_gen/speckit-gen-constitution.md`. Nenhuma dependência nova entra no `pom.xml`.

## Complexity Tracking

Nenhuma violação de princípio foi identificada. A tabela de justificativa de complexidade não se aplica.

## Faseamento

FASEAMENTO: DETECTADO (5 fases, via título)

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Separar as referências normativas | US1 | P1 | — | Não informado |
| Fase 2 | Criar a cadeia executável | US2 | P2 | Fase 1 | Não informado |
| Fase 3 | Eliminar os antigos proprietários | US3 | P3 | Fase 1, Fase 2 | Não informado |
| Fase 4 | Atualizar as guardas automatizadas | US4 | P4 | Fase 3 | Atualizar as 11 suítes existentes |
| Fase 5 | Atualizar a documentação pública | US5 | P5 | Fase 3 | Não informado |

Regras do faseamento:
- A ordem é obrigatória: 1 → 2 → 3 → 4 → 5.
- Cada fase é implementável, testável e demonstrável isoladamente.
- Nenhuma fase antecipa o escopo de uma fase futura.
- A Fase 3 só começa depois que a Fase 2 estiver completa; caso contrário, a árvore fica sem proprietário.
- A Fase 4 só começa depois que a árvore final da Fase 3 existir.
- A Fase 5 não altera código nem guardas; apenas documentação.

## Fase 1 — Separar as referências normativas

**Objetivo**: criar as quatro referências normativas e deixar explícito quem consome cada uma, sem alterar o comportamento.

**Artefatos**:
- `05-referencias-normativas-do-procedimento/01-definir-o-vocabulario-controlado-das-mensagens-de-parada.md` (A1).
- `05-referencias-normativas-do-procedimento/02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens.md` (A2).
- `05-referencias-normativas-do-procedimento/03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento.md` (A3).
- `05-referencias-normativas-do-procedimento/04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca.md` (A4).

**Passos técnicos**:
1. Ler a porta de entrada atual e separar os blocos de vocabulário (`00-entry-point.md:130-155`), catálogo de paradas (`00-entry-point.md:157-612`), integridade (`00-entry-point.md:703-732` e `01-mapa-dos-arquivos-e-ordem-de-leitura.md:64-68`) e políticas (`00-entry-point.md:639-650,662-669`, `01-papel-e-restricoes-do-agente.md:28-44`, `02-localizar-e-ler-o-archetype.md:136-142` e `05-materializar-e-emitir-o-contrato.md:94-98`).
2. Criar A1 com os 20 termos e as traduções atuais, sem redefinir.
3. Criar A2 com os 18 códigos e as 18 mensagens, preservando campos, exemplos e opções; fazer cada mensagem referenciar A1.
4. Criar A3 com a regra de integridade e os artefatos externos obrigatórios; referenciar o inventário do mapa, sem repetir os 29 caminhos.
5. Criar A4 com as políticas transversais, incluindo "mesma entrada → mesmas flags"; não repetir as regras específicas dos Gates.
6. Atualizar os caminhos citados nos quatro arquivos e manter as regras dos Gates no prompt de entrada.

**Dados e contratos**: `contracts/procedure-inventory.md` (referências e consumidores); `data-model.md` (entidades A1–A4). Os 6 JSON não são tocados.

**Validação**:
- Contar 4 arquivos novos e 20 termos.
- Comparar os 18 códigos e as 18 mensagens com o texto atual.
- Procurar duplicação do inventário de 29 caminhos e das regras dos Gates.
- Comparar os hashes dos 6 JSON antes e depois.

**Riscos**:
- Mudança acidental de sentido ao mover texto. Mitigação: mover o texto atual, sem reescrever a regra.
- Duplicação do inventário. Mitigação: A3 aponta para o mapa; a lista de 29 caminhos fica só no mapa.

## Fase 2 — Criar a cadeia executável

**Objetivo**: criar os 17 prompts executáveis e os 2 documentos de enquadramento, com um único dono por regra.

**Artefatos**:
- Sete prompts em `01-inicializacao/` e `02-procedimento-do-agente/`.
- Dez prompts em `03-regras-de-formacao-do-contrato/`.
- Dois documentos de enquadramento: o mapa e o papel do agente.

**Passos técnicos**:
1. Extrair o conteúdo dos arquivos antigos nos intervalos citados na spec, sem inventar regra.
2. Criar o mapa com o inventário de 29 arquivos agrupado por pasta (linhas 1–2 para `01`, 3–9 para `02`, 10–19 para `03`, 20–25 para os JSON, 26–29 para as referências) e a ordem global completa, com caminhos completos.
3. Criar o papel do agente preservando `01-papel-e-restricoes-do-agente.md:3-26`; as políticas globais ficam em A4.
4. Criar os 17 prompts com os cinco campos de cabeçalho: Sequência, Entradas, Entrega, Paradas e Referências normativas. O primeiro usa "início"; o último usa "fim".
5. Garantir a propriedade única: `02/04` é o único dono do template `mvn ...:generate`; `03/01` da classificação; `03/03` do id; `03/04` dos tipos, enums e FQNs; `03/05` da ordem dos objetos; `03/06` dos três formatos serializados e da ordem de serialização; `03/07` da precedência, allowlist e conflitos; `03/08` da regex, tabela crítica e coerência; `03/09` da materialização, caminho e cópia; `03/10` da proveniência.
6. Fazer `02/05` consumir `comando_maven`, sem reproduzir o template; fazer `02/03` consumir o destino validado pelo Gate D e tratar normalização e confirmações.
7. Manter Gates, contrato de parada e template canônico no prompt de entrada; remover dicionário, mensagens e manifesto dele.

**Dados e contratos**: `contracts/prompt-interface.md` (formato do cabeçalho e regras); `data-model.md` (prompt, referência, mapa). O inventário de 29 caminhos é a fonte única da ordem.

**Validação**:
- Contar 19 novos Markdown e 2 documentos de enquadramento.
- Ler os 17 cabeçalhos e conferir os cinco campos.
- Conferir 29 entradas no mapa e uma única ordem.
- Procurar duplicação de command line, classificação, enums, imports, ordem de objetos, serialização, precedência, validação e proveniência.

**Riscos**:
- Duplicação de regra ao dividir arquivos. Mitigação: matriz de propriedade em `contracts/procedure-inventory.md`.
- Deslocamento dos números de linha. Mitigação: usar nomes e conteúdo como âncoras, como registrado em `research.md` (D10).

## Fase 3 — Eliminar os antigos proprietários

**Objetivo**: remover os 13 Markdown antigos e deixar somente a nova cadeia, sem redirects.

**Artefatos removidos**:
- Os dois arquivos de `01-inicializacao/`.
- Os cinco arquivos de `02-procedimento-do-agente/`.
- Os seis arquivos de `03-regras-de-formacao-do-contrato/`.

**Passos técnicos**:
1. Confirmar que a Fase 2 deixou os 19 Markdown novos completos e que o mapa lista os 29 arquivos.
2. Remover exatamente os 13 caminhos listados na spec, sem `git mv` e sem cópia de compatibilidade.
3. Preservar os 6 JSON de `04-templates-de-contrato/`.
4. Não alterar nada fora de `llm-maven-flags-inference/` nesta fase.

**Dados e contratos**: `contracts/procedure-inventory.md` (lista de remoções); `data-model.md` (invariante de 29 arquivos).

**Validação**:
- Contar 29 arquivos, 23 Markdown, 6 JSON e a distribuição 2 / 7 / 10 / 6 / 4.
- Procurar os 13 nomes antigos e obter 0 ocorrências.
- Comparar os hashes dos 6 JSON.
- Confirmar que não há redirect, atalho ou resumo de compatibilidade.

**Riscos**:
- Remover antes de a cadeia nova estar completa. Mitigação: gate de entrada da fase (Fase 2 concluída).
- Deixar referências antigas em outros arquivos. Mitigação: varredura por nome e por caminho.

## Fase 4 — Atualizar as guardas automatizadas

**Objetivo**: atualizar as 6 suítes estruturais e as 5 semânticas para validar o novo contrato, mantendo nomes e registro no runner.

**Suítes estruturais**:
- `BuildArtifactsTest.groovy:78-119` — novo índice, 29 caminhos, cinco categorias e contagens.
- `PathRenameContractTest.groovy:39-146,180-193` — novo entry point, 29 caminhos, cinco subseções e JAR com 29.
- `ProcedureEntryRenameContractTest.groovy:22-136` — duas entradas e sete arquivos de `02`.
- `ContractRuleRenameContractTest.groovy:22-220` — dez arquivos de `03`, 29 caminhos e papéis.
- `FileRenameContractTest.groovy:36-230` — nomes atuais, contagens, anti-drift e catálogo.
- `ContractTemplateRenameContractTest.groovy:31-190` — JSON nas linhas 20–25 do índice e demais contagens.

**Suítes semânticas**:
- `HardStopContractTest.groovy:8-139` — mensagens em A2, dicionário em A1 e Gates no novo entry point; 18 mensagens e 20 traduções.
- `DestinationContractTest.groovy:36-139` — entrada `01/00`; nativos `02/03`; comando `02/04`; execução `02/05`; relatório `02/07`; classificação `03/01`; proveniência `03/10`.
- `CatalogSyncContractTest.groovy:9-171` — validação em `03/08`; tabela sob `### 1.1`; identidade nativa em `02/03`.
- `ProcedureContractTest.groovy:151-263` — modelo aninhado em `03/05`; metachaves em `03/01`; cinco campos nos 17 prompts; command line só em `02/04`; classificação só em `03/01`; três formatos só em `03/06`.
- `ReadmeConsistencyTest.groovy:157-246` — novo entry point; plugin em `02/04`; `requiresProject` em `02/05`.

**Passos técnicos**:
1. Substituir as expectativas do inventário antigo pelas do inventário novo.
2. Atualizar as guardas anti-drift para os nomes novos, sem perder a capacidade de detectar os antigos.
3. Fazer as sete suítes que verificam o inventário validarem a distribuição 2 / 7 / 10 / 6 / 4.
4. Fazer as verificações opt-in do JAR esperarem 29 arquivos.
5. Remover a lógica de migrações antigas; manter nomes das suítes e registro no runner.
6. Confirmar que as guardas novas falham na árvore antiga e passam na árvore nova.

**Dados e contratos**: `contracts/verification-suites.md` (suíte, tipo, alvo e asserções); `data-model.md` (suíte e invariantes).

**Validação**:
- Executar `mvn -B clean test`.
- Executar `mvn -B clean install "-Darchetype.test.skip=true"`.
- Executar `mvn -B clean integration-test`.
- Executar `mvn -B test "-Deda.verify.installed.jar=true"`.

**Riscos**:
- `target/` ou JAR desatualizado mascarar o resultado. Mitigação: build limpo e reinstalação antes da checagem opt-in.
- Guarda que passa na árvore antiga. Mitigação: teste de falha deliberada registrado no aceite da fase.

## Fase 5 — Atualizar a documentação pública

**Objetivo**: publicar 29 arquivos, 23 Markdown, 6 JSON e cinco subpastas no README e na constitution, sem referências operacionais aos 13 nomes antigos.

**Passos técnicos**:
1. Atualizar `README.md:501-516` para as contagens 2 / 7 / 10 / 6 / 4.
2. Substituir o diagrama de dez passos pela ordem de 19 documentos da Fase 2.
3. Atualizar `README.md:706` para cinco pastas e 19 documentos ordenados.
4. Atualizar os caminhos de entrada em `README.md:729,761,773,813-814,869,948,1098,2066,2120,2192,2257`.
5. Substituir `README.md:833-838` pelas dez regras e respectivos papéis.
6. Atualizar `README.md:905,1094` para os novos proprietários de execução e parâmetros.
7. Atualizar `README.md:1219` para 29 arquivos em cinco categorias.
8. Atualizar `README.md:1942` para atributos, sistema de tipos e modelo aninhado.
9. Acrescentar, após `README.md:922-925`, a subseção `### 05-referencias-normativas-do-procedimento`, com menos de 800 caracteres.
10. Atualizar `_gen/speckit-gen-constitution.md:211` para 29 arquivos e cinco subpastas.

**Dados e contratos**: `contracts/public-docs.md` (seções, contagens e limites).

**Validação**:
- Conferir as contagens 29 / 23 / 5 e a distribuição 2 / 7 / 10 / 6 / 4.
- Conferir o diagrama com 19 documentos na ordem da Fase 2.
- Procurar os 13 nomes antigos e obter 0 referências operacionais.
- Medir a subseção `05` e confirmar menos de 800 caracteres.
- Reexecutar os quatro comandos de aceite.

**Riscos**:
- Referência operacional esquecida em outra seção do README. Mitigação: varredura global pelos 13 nomes e pelos caminhos antigos.
- Subseção `05` acima de 800 caracteres. Mitigação: medir antes de fechar a fase.

## Phase 0: Outline & Research

O resultado está em [research.md](./research.md). As decisões são:

- **D1**: o mapa é a única fonte da ordem global; o inventário é agrupado por pasta e a ordem é uma lista separada.
- **D2**: os 17 prompts usam os cinco campos de cabeçalho; o primeiro usa "início" e o último usa "fim".
- **D3**: a matriz de propriedade fixa um dono por regra, de `02/04` a `03/10`.
- **D4**: a ordem de migração é referências → prompts → remoção → suítes → documentação; não há redirect.
- **D5**: as 11 suítes são atualizadas no lugar; nomes e runner permanecem.
- **D6**: o README publica as contagens, a ordem e a subseção `05`; a constitution publica 29 arquivos e cinco subpastas.
- **D7**: a feature não tem meta de desempenho; a guarda de 10% do plano 015 fica informativa.
- **D8**: não há limite de tempo para as 11 suítes; a validação é funcional, não temporal.
- **D9**: a verificação segue a ordem `clean test` → `clean install` → `clean integration-test` → `test` opt-in.
- **D10**: a implementação usa nomes e conteúdo como âncoras, não números de linha.

As duas lacunas do Technical Context estão resolvidas por D7 e D8. Não há `NEEDS CLARIFICATION` em aberto.

## Phase 1: Design & Contracts

- [data-model.md](./data-model.md): entidades, relações, invariantes e regras de validação.
- [contracts/procedure-inventory.md](./contracts/procedure-inventory.md): os 29 caminhos, a ordem e a matriz de donos.
- [contracts/prompt-interface.md](./contracts/prompt-interface.md): os cinco campos de cabeçalho e as regras de sequência.
- [contracts/verification-suites.md](./contracts/verification-suites.md): as 11 suítes e o que cada uma deve provar.
- [contracts/public-docs.md](./contracts/public-docs.md): as seções do README e a linha da constitution.
- [quickstart.md](./quickstart.md): roteiro de validação por fase e comandos de aceite.

**Reavaliação pós-desenho**: os contratos não introduzem dependência nova, não alteram flags e não tocam o código gerado. Os seis princípios continuam atendidos.
