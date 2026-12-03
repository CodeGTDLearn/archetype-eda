# Research: Recompor o Procedimento Empacotado em 29 Arquivos com Dono Único por Regra

**Feature**: `017-recompose-procedure-files`
**Spec**: [spec.md](./spec.md)
**Date**: 2026-12-02
**Status**: Completo; nenhuma lacuna em aberto.

## Contexto

O procedimento `llm-maven-flags-inference/` tem 19 arquivos em quatro subpastas. A porta de entrada mistura validação, paradas, políticas e integridade; os demais prompts repetem classificação, tipos, formatos e regras de comando. A feature separa as regras em donos únicos, cria 23 Markdown novos em cinco subpastas, remove 13 Markdown antigos e atualiza 11 suítes e a documentação pública.

As duas lacunas registradas no Technical Context são resolvidas por D7 e D8. As demais decisões fixam a estratégia técnica para as cinco fases.

## D1 — Ordem global única no mapa

**Decision**: o mapa `01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md` é a única fonte da ordem global. Ele contém duas visões: o inventário agrupado por pasta (29 entradas, nas linhas 1–29) e a lista da ordem de execução, com os caminhos completos.

**Rationale**: uma única fonte evita que dois arquivos discordem sobre a sequência. O agrupamento por pasta facilita a contagem 2 / 7 / 10 / 6 / 4; a lista separada preserva a ordem real, que intercala `02` e `03`.

**Alternatives considered**:
- Ordem apenas no prompt de entrada: rejeitada, porque a entrada deve ficar sem manifesto.
- Ordem repetida em cada prompt: rejeitada, porque cria 17 cópias sujeitas a drift.
- Ordem apenas por pasta: rejeitada, porque a sequência real não é alfabética.

## D2 — Cabeçalho de cinco campos nos 17 prompts

**Decision**: cada prompt executável recebe Sequência (anterior → atual → próximo), Entradas (valores nomeados), Entrega (valor ou artefato nomeado), Paradas (códigos ou "Nenhuma") e Referências normativas (caminhos ou "Nenhuma"). O primeiro prompt usa "início" na sequência; o último usa "fim".

**Rationale**: os cinco campos tornam explícita a interface de cada etapa e permitem que o agente saiba o que consumir e o que entregar sem ler o arquivo inteiro.

**Alternatives considered**:
- Cabeçalho livre em prosa: rejeitado, porque não é verificável por suíte.
- Cabeçalho apenas nos prompts de `03`: rejeitado, porque os prompts de `01` e `02` também precisam de entradas e entregas nomeadas.

## D3 — Matriz de propriedade das regras

**Decision**: a propriedade fica assim:
- `02/04` — template completo `mvn ...:generate` e montagem da command line.
- `02/05` — execução, consumindo `comando_maven`.
- `03/01` — classificação das chaves em flags, metadados e atributos de negócio.
- `03/02` — nome e pacote da entidade.
- `03/03` — regra normativa do id.
- `03/04` — sistema de tipos, enums, imports e FQNs.
- `03/05` — modelo dos objetos aninhados e ordem dos objetos.
- `03/06` — três formatos serializados e ordem de serialização.
- `03/07` — precedência, allowlist de inferência e conflitos.
- `03/08` — regex, tabela crítica sob `### 1.1 Flags críticas` e coerência.
- `03/09` — materialização, caminho e cópia no mesmo pipeline.
- `03/10` — proveniência e fontes descartadas.

**Rationale**: a matriz transforma "dono único" em uma regra verificável. As suítes podem procurar o conteúdo proibido fora do dono.

**Alternatives considered**:
- Deixar a propriedade implícita no texto: rejeitada, porque não há como testar.
- Concentrar tudo em um arquivo: rejeitada, porque recria o problema da porta de entrada monolítica.

## D4 — Ordem de migração

**Decision**: criar as referências (Fase 1), criar a cadeia executável (Fase 2), remover os antigos (Fase 3), atualizar as suítes (Fase 4) e atualizar a documentação (Fase 5). Nenhum redirect ou cópia de compatibilidade é criado.

**Rationale**: a árvore nunca fica sem dono. Primeiro o novo contrato existe; depois o antigo sai. A remoção antes da criação deixaria regras sem proprietário.

**Alternatives considered**:
- Remover primeiro e criar depois: rejeitada, porque o build e o agente ficariam sem instruções.
- Manter os antigos como stubs: rejeitada pela spec; cria dois donos e viola a restrição.

## D5 — Atualização das 11 suítes no lugar

**Decision**: as 11 suítes são editadas nos arquivos atuais, com os mesmos nomes e o mesmo registro no runner. As expectativas do inventário antigo são substituídas pelas do inventário novo; as guardas anti-drift passam a apontar para os nomes novos. Sete das 11 suítes — as que verificam o inventário — validam a distribuição 2 / 7 / 10 / 6 / 4.

**Rationale**: renomear ou registrar novas suítes quebraria o contrato de execução dos testes. A atualização no lugar preserva o runner e reduz o risco de uma suíte deixar de rodar.

**Alternatives considered**:
- Criar 11 suítes novas e aposentar as antigas: rejeitada pela spec; os nomes devem permanecer.
- Concentrar todas as checagens em uma suíte: rejeitada, porque perde a separação estrutural/semântica e o diagnóstico.

## D6 — Documentação pública

**Decision**: o README publica 29 arquivos, 23 Markdown, 6 JSON, cinco subpastas e a distribuição 2 / 7 / 10 / 6 / 4; o diagrama passa a mostrar 19 documentos na ordem da Fase 2; a subseção `### 05-referencias-normativas-do-procedimento` entra depois de `README.md:922-925` com menos de 800 caracteres. A linha 211 de `_gen/speckit-gen-constitution.md` passa a declarar 29 arquivos e cinco subpastas.

**Rationale**: a documentação é o contrato público lido por mantenedores e operadores. Se ela ficar atrás do código, o usuário encontra caminhos que não existem.

**Alternatives considered**:
- Atualizar só o README: rejeitada, porque a constitution também publica o inventário.
- Publicar 29 arquivos sem a distribuição por pasta: rejeitada, porque a distribuição é o critério de aceite.

## D7 — Meta de desempenho

**Decision**: esta feature não tem meta de desempenho própria. A guarda de regressão de no máximo 10% sobre a linha de base local de `mvn -B test`, registrada no plano 015, permanece informativa e não vira critério de aceite. A aceitação é funcional: os quatro comandos passam e as guardas detectam a estrutura antiga.

**Rationale**: a spec declara a meta de desempenho como lacuna e não define alvo. Criar um alvo agora ampliaria o escopo e misturaria uma decisão de comportamento com uma mudança estrutural.

**Alternatives considered**:
- Adotar 10% como critério: rejeitada, porque a própria spec diz que a guarda do plano 015 não é critério deste ciclo.
- Medir tempo de todas as suítes: rejeitada por D8.

**Resolve**: `[NEEDS CLARIFICATION]: meta de desempenho da feature`.

## D8 — Tempo de execução das 11 suítes

**Decision**: não há limite de tempo para as 11 suítes. O tempo é registrado apenas como diagnóstico, se houver suspeita de regressão. A validação usa o resultado funcional dos comandos.

**Rationale**: não existe linha de base medida; um limite arbitrário produziria falhas instáveis. As suítes são checagens de conteúdo, não testes de carga.

**Alternatives considered**:
- Fixar um teto em segundos: rejeitada, porque não há baseline e o ambiente varia.
- Comparar com a execução anterior: rejeitada, porque não há medição anterior registrada.

**Resolve**: `[NEEDS CLARIFICATION]: tempo de execução das 11 suítes`.

## D9 — Ordem dos comandos de verificação

**Decision**: executar na ordem:
1. `mvn -B clean test`.
2. `mvn -B clean install "-Darchetype.test.skip=true"`.
3. `mvn -B clean integration-test`.
4. `mvn -B test "-Deda.verify.installed.jar=true"`.

**Rationale**: a checagem opt-in lê o JAR instalado; por isso a instalação precisa vir antes. O build limpo evita que `target/classes` ou um JAR velho mascarem o resultado.

**Alternatives considered**:
- Rodar a checagem opt-in antes da instalação: rejeitada, porque leria um artefato antigo.
- Rodar só `clean test`: rejeitada, porque não prova a ausência dos nomes antigos no JAR.

## D10 — Âncoras de implementação

**Decision**: usar nomes de arquivo, títulos, conteúdo e contagens como âncoras. Os números de linha citados na spec são referências do estado atual e podem deslocar; não são a única fonte.

**Rationale**: os arquivos serão reescritos e divididos; um número de linha deixa de apontar para o mesmo trecho. O conteúdo é estável.

**Alternatives considered**:
- Confiar apenas nos números de linha: rejeitada, porque a própria spec avisa que eles podem deslocar.

## D11 — Preservação dos 6 JSON

**Decision**: os seis JSON de `04-templates-de-contrato/` não são editados. A verificação compara o hash de cada arquivo antes e depois das Fases 1 a 3.

**Rationale**: os JSON são o formato de contrato consumido pelo agente e pelos exemplos; qualquer mudança alteraria o comportamento.

**Alternatives considered**:
- Reformatar os JSON: rejeitada, porque não há necessidade estrutural e o conteúdo é invariante.
- Copiar os JSON para a nova pasta: rejeitada, porque criaria duplicação.

## D12 — Remoção sem compatibilidade

**Decision**: os 13 Markdown antigos são removidos com `Remove-Item`, sem redirect, sem stub e sem cópia. Nenhum resumo normativo permanece neles.

**Rationale**: a spec proíbe redirects e cópias; um stub manteria dois donos e impediria a guarda anti-drift de provar a ausência.

**Alternatives considered**:
- Redirect para o novo caminho: rejeitada explicitamente pela spec.
- Manter um índice antigo: rejeitada, porque duplicaria o mapa.

## D13 — Guardas anti-drift

**Decision**: as guardas anti-drift passam a citar os nomes novos e continuam capazes de falhar se um nome antigo reaparecer. A verificação de falha deliberada usa uma cópia temporária da árvore antiga, sem alterar a árvore real.

**Rationale**: a guarda só é confiável se for vista falhando. A cópia temporária prova a detecção sem sujar o repositório.

**Alternatives considered**:
- Confiar apenas na leitura do código da suíte: rejeitada, porque não prova que a asserção dispara.
- Editar a árvore real para testar: rejeitada, porque arrisca o estado do repositório.

## Lacunas

Nenhuma. D7 e D8 resolvem as duas lacunas do Technical Context; as demais decisões são fechadas pelas restrições da spec.

## Fontes

- `specs/017-recompose-procedure-files/spec.md`.
- `.specify/memory/constitution.md`.
- `specs/016-remove-legacy-redirect/plan.md`.
- `specs/015-remove-contract-template-prepositions/plan.md` (guarda de 10%).
- `README.md`.
- `pom.xml`.
- `.github/workflows/ci.yml`.
- `src/test/groovy/run-archetype-post-generate-tests.groovy`.
- Árvore de `src/main/resources/llm-maven-flags-inference/` e `src/test/archetype-post-generate/`.
