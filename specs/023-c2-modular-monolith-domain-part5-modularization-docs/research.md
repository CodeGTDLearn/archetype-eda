# Research: Documentação do Sistema de Modularização C2

**Feature**: `023-c2-modular-monolith-domain-part5-modularization-docs`
**Date**: 2026-12-08
**Spec**: [spec.md](./spec.md)

## Objetivo

Registrar as decisões técnicas que fecham o plano da F5. A feature é documental: não altera código de produção, catálogo, opções, filesets ou comportamento. As decisões abaixo cobrem o conteúdo do README, a posição da nova seção, o vocabulário permitido, a estratégia de teste e a atualização da seção de CI.

## D1 — Posição da nova seção

**Decision**: inserir a seção `## Sistema de Modularização C2 🧭` entre a seção `## Archetype Parcial` (linha 1597) e a âncora `acrescentando-novas-flags`.

**Rationale**: o leitor já viu o shell na seção de modularização e o parcial na seção anterior; a nova seção consolida os dois caminhos antes de entrar na manutenção do catálogo. A posição preserva o fluxo “entender → operar → manter”.

**Alternatives considered**:

- Dentro de `## Modularização da Aplicação`: misturaria nomes e topologia com operação e contrato; rejeitado.
- Depois do `## Cronograma do Projeto`: ficaria fora do fluxo natural de leitura; rejeitado.
- Só ampliar `## Archetype Parcial`: não cobriria a rota do shell nem o oráculo; rejeitado.

## D2 — Estrutura da seção

**Decision**: usar 11 subseções: topologia e limites; duas rotas; exemplo Cliente → Produto; núcleo e funcionalidade; contrato por funcionalidade; fonte única e guarda; catálogo; oráculo de paridade; limites e não-objetivos; testes e CI; links de aprofundamento.

**Rationale**: cada subseção tem um único assunto, um `Pronto quando` verificável e um vínculo direto com a lista de tópicos da F5. A estrutura permite que as 11 checagens anti-drift apontem para tokens estáveis.

**Alternatives considered**:

- Um único bloco de prosa: difícil de verificar e de manter; rejeitado.
- Páginas separadas: o projeto usa o README como documento público; criar páginas novas ampliaria o escopo; rejeitado.
- Reaproveitar só as seções existentes: não haveria visão ponta a ponta; rejeitado.

## D3 — Vocabulário de fases no README

**Decision**: permitir “Fase 4” e “oráculo de paridade”; continuar proibindo “Fase 3”.

**Rationale**: a F4 está concluída e mergeada; a documentação precisa citar o oráculo. A “Fase 3” permanece proibida porque o teste existente a trata como promessa cronológica e a nova seção não precisa dela para explicar o sistema.

**Alternatives considered**:

- Permitir “Fase 3” e “Fase 4”: liberaria uma menção que o teste ainda protege; rejeitado.
- Remover o check 3.9.11: perderia a proteção contra promessas antecipadas; rejeitado.
- Não mencionar fases: a seção ainda precisa do oráculo; a permissão de “Fase 4” é necessária; rejeitado.

## D4 — Contagem fixa de pastas

**Decision**: remover “22 pastas” do mapa e substituir por “1 pasta = 1 cenário”; ampliar o check 3.3 para bloquear `pastas`.

**Rationale**: a árvore atual tem 26 fixtures; qualquer número fixo envelhece. O check 3.3 já bloqueia suítes, checks e fixtures; incluir `pastas` fecha a lacuna com o mesmo padrão.

**Alternatives considered**:

- Atualizar para “26 pastas”: continuaria sendo um número que envelhece; rejeitado.
- Deixar “22 pastas” e criar um check separado só para esse número: duplicaria a regra; rejeitado.
- Remover a linha do mapa: perderia a explicação da estrutura; rejeitado.

## D5 — Estratégia de teste

**Decision**: estender `ReadmeConsistencyTest.groovy` com as checagens 3.10.1–3.10.11; não criar suíte nova.

**Rationale**: a suíte já é a dona das regras anti-drift do README; o runner já a executa; não é preciso registrar uma suíte nova nem alterar contagens. A mudança mantém 54 suítes e 57 arquivos `.groovy`.

**Alternatives considered**:

- Criar `SystemSectionContractTest.groovy`: adicionaria uma suíte e uma entrada no runner, sem ganho; rejeitado.
- Usar um lint externo de Markdown: adicionaria dependência e não verificaria os tokens de domínio; rejeitado.
- Não adicionar guarda: a seção poderia desaparecer em silêncio; rejeitado.

## D6 — Recorte das checagens

**Decision**: recortar a seção pela âncora `sistema-de-modularizacao-c2` até a âncora `acrescentando-novas-flags`; recortar a CI pela âncora `testabilidade-como-rodar-maven` até `testabilidade-verify-groovy-o-hook-pos-build`.

**Rationale**: as âncoras são estáveis e já fazem parte da convenção do README. O recorte evita falsos positivos de outras seções e não depende de números de linha.

**Alternatives considered**:

- Usar o README inteiro: uma menção em outra seção poderia satisfazer a checagem; rejeitado.
- Usar números de linha: quebrariam a cada edição; rejeitado.
- Usar `##` headings: as âncoras são mais específicas; rejeitado.

## D7 — Conteúdo do exemplo

**Decision**: usar `clinica-dr-antonio`, package base `br.com.drantonio`, `Cliente` e `Produto`; contratos em `src/test/resources/br/com/drantonio/cliente/contract/contract.json` e `.../produto/contract/contract.json`.

**Rationale**: o exemplo da clínica já existe na seção de modularização e é familiar ao leitor. Usar o mesmo app para duas funcionalidades demonstra exatamente o C2: um app, um POM, dois pacotes e dois contratos.

**Alternatives considered**:

- Criar um app novo: exigiria explicar outro domínio; rejeitado.
- Usar `petshop-feliz`: o exemplo já é usado para nomes, mas a clínica ilustra melhor múltiplas funcionalidades; rejeitado.
- Usar placeholders genéricos: menos didático; rejeitado.

## D8 — Diagrama

**Decision**: usar um bloco `text` com duas linhas de rotas convergindo para o mesmo app.

**Rationale**: o README usa diagramas ASCII em blocos `text`; não há dependência de imagens ou Mermaid. O diagrama é simples, alinhado e verificável por leitura.

**Alternatives considered**:

- Imagem em `assets/`: adicionaria binário e não seria verificável por texto; rejeitado.
- Mermaid: não é usado no README e pode não renderizar em todos os leitores; rejeitado.
- Diagrama em tabela: menos claro para duas rotas; rejeitado.

## D9 — Seção de CI

**Decision**: atualizar a subseção `CI (GitHub Actions)` de `README.md:2258-2265` para os seis passos atuais; a subseção 10 da nova seção resume os seis comandos e linka para a seção de CI.

**Rationale**: o workflow atual tem seis passos; a seção existente ainda diz “dois comandos”. A fonte detalhada continua sendo a seção de Testabilidade, e a nova seção apenas resume e aponta para ela.

**Alternatives considered**:

- Deixar a seção de CI com dois passos: contradição direta com o workflow; rejeitado.
- Duplicar os seis comandos em dois lugares sem link: risco de drift; rejeitado.
- Remover a seção de CI antiga: perderia o detalhe existente; rejeitado.

## D10 — Contagens publicadas

**Decision**: a nova seção pode publicar 35/18, 9/2, 14 modelos, 13 + 1 e 20 arquivos; não pode publicar contagens de suítes, checks, fixtures ou pastas.

**Rationale**: as contagens de catálogo e da fatia são estáveis e já são verificadas por checks existentes (2.1, 2.2, 3.9.5, 3.9.6). As contagens de testes e fixtures mudam com frequência e são proibidas pelo check 3.3.

**Alternatives considered**:

- Omitir todas as contagens: reduziria a precisão didática; rejeitado.
- Publicar 54/54 e 26 fixtures: violaria o check 3.3; rejeitado.
- Publicar só 35/18: deixaria o parcial sem referência; rejeitado.

## D11 — Escopo de código

**Decision**: alterar apenas `README.md` e `ReadmeConsistencyTest.groovy`; `ci.yml` é referência, não é alterado.

**Rationale**: a feature é documental. O `ci.yml` já tem os seis passos; a documentação deve refleti-lo, não mudá-lo.

**Alternatives considered**:

- Alterar o `ci.yml` para caber na documentação: mudaria comportamento e violaria FR-021; rejeitado.
- Criar um novo arquivo de documentação: ampliaria o escopo; rejeitado.
- Atualizar specs históricas: violaria FR-022; rejeitado.

## D12 — Documentação histórica

**Decision**: não editar `specs/018`, `specs/020`, `specs/021` nem `specs/022`; a única documentação nova é `specs/023`.

**Rationale**: a constitution e a spec preservam os registros históricos. A F5 documenta o sistema no README e registra o próprio ciclo em `specs/023`.

**Alternatives considered**:

- Corrigir os specs antigos: reescreveria história; rejeitado.
- Mover conteúdo antigo para o README: duplicaria e criaria drift; rejeitado.
- Criar uma pasta `docs/`: não existe convenção no projeto; rejeitado.

## Lacunas

Nenhuma. Todas as decisões estão fechadas e não há `[NEEDS CLARIFICATION]`.

## Fontes

- `specs/023-c2-modular-monolith-domain-part5-modularization-docs/spec.md`
- `README.md`
- `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy`
- `.github/workflows/ci.yml`
- `.specify/memory/constitution.md`
- `specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/spec.md` e `plan.md`
- `specs/021-c2-modular-monolith-domain-part3-single-source-templates/spec.md`
- `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/spec.md`
