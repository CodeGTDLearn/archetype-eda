/speckit.plan

STATUS DO ARTEFATO: CRIAÇÃO
- plan.md não existe.
- Ação: criar o plan.md do zero.

1. Contexto da feature
Feature: Fonte Única dos Modelos entre Shell e Parcial
Spec: specs/021-c2-modular-monolith-domain-part3-single-source-templates/spec.md
Objetivo: fazer o parcial consumir os 14 modelos a partir de uma única origem no shell, com guarda contra divergência, documentação e suítes atualizadas, sem opção nova, sem migração e sem mudança de comportamento.

2. Contexto técnico do projeto (detectado)
- Linguagem/versão: Java 17 (linguagem de programação usada nos projetos gerados; exemplo: escrever `public class Cliente`) na constitution (documento com os princípios obrigatórios do projeto; exemplo: o arquivo que define as regras do gerador); JDK 21 (conjunto de ferramentas para compilar e rodar Java; exemplo: `java` e `javac`) no CI (integração contínua: rotina automática que constrói e testa o projeto a cada mudança; exemplo: GitHub Actions); Maven 3.9.16 (ferramenta de build — processo de compilar, testar e empacotar; exemplo: `mvn install`); Groovy 4.0.28 (linguagem dos scripts de pós-processamento; exemplo: o script que compõe o pós-processador, programa que ajusta o projeto depois da geração); modelos em Java, XML (eXtensible Markup Language: formato de texto com marcações para dados; exemplo: o catálogo de opções) e JSON (JavaScript Object Notation: formato de texto para dados estruturados; exemplo: o contrato de uma funcionalidade). Fontes: `.specify/memory/constitution.md`, `pom.xml`, `.github/workflows/ci.yml`.
- Dependências principais: Maven Archetype Plugin 3.4.1 (extensão do Maven que gera projetos a partir de um molde; exemplo: o programa que cria o app); `archetype-packaging` 3.4.1; `xml-maven-plugin` 1.2.1; `groovy-maven-plugin` 2.1.1; Groovy 4.0.28; `groovy-json` 4.0.28 em escopo de teste; JUnit 4.13.2 (biblioteca de testes do gerador); Velocity 2.4.1 em escopo de teste (motor de modelos que substitui variáveis nos arquivos; exemplo: o programa que preenche o nome da entidade). Nenhuma dependência nova de produção: a feature reutiliza as versões já fixadas no build raiz. Fontes: `pom.xml`, `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md`.
- Armazenamento: sistema de arquivos, POM (Project Object Model: arquivo que declara como o projeto é compilado e empacotado; exemplo: o `pom.xml`) e JAR (Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato instalável do molde). O gerador não usa banco de dados; o armazenamento da aplicação gerada não muda nesta feature. Fontes: `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md`, `spec.md`.
- Testes: 46 suítes (conjuntos de verificações automáticas que interrompem a construção quando uma regra é violada) Groovy registradas no runner (programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`), em `src/test/archetype-post-generate/`; 26 cenários fixos (fixtures: combinações de opções usadas nos testes; exemplo: o cenário `entity-contract`) em `src/test/resources/projects/`; JUnit 5 nos projetos gerados. Comandos de aceite: `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B -f feature-archetype/pom.xml clean install`, `mvn -B test "-Deda.combined=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Fontes: `pom.xml`, `README.md`, `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md`, contagem dos diretórios.
- Plataforma-alvo: JAR consumido por agentes de código (programa que lê instruções e executa tarefas; exemplo: o agente que monta a geração) e operadores (pessoa que executa a geração); Windows e POSIX (família de sistemas operacionais parecidos com Unix/Linux); CI em `windows-latest` com JDK 21. Fontes: `.github/workflows/ci.yml`, `README.md`, `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md`.
- Tipo de projeto: arquétipo Maven (molde que gera projetos; exemplo: o gerador que cria o app) e promptware (conjunto de instruções em texto que um agente lê; exemplo: os comandos do Spec Kit); o repositório tem um módulo Maven único (parte separada do build; exemplo: o módulo raiz que produz o shell), sem agregador (descritor de build que agrupa vários módulos). Fontes: `pom.xml`, `README.md`, `spec.md`.
- Metas de performance: a feature não tem meta própria. A guarda de regressão (verificação que impede piora de desempenho; exemplo: não passar de 10% do tempo base) de no máximo 10% registrada no plano 018 permanece informativa e não é critério de aceite. Fontes: `spec.md`, `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`.
- Restrições: preservar 35 opções (flags: escolhas passadas ao gerador para ligar ou desligar uma capacidade; exemplo: `enable_lombok_support`) e 18 conjuntos de arquivos (filesets: grupos de arquivos copiados juntos numa geração; exemplo: o conjunto do código principal) no shell; o parcial mantém 9 opções e 2 conjuntos; nenhuma opção nova; não migrar projetos já gerados; somente a Fase 3 do roadmap neste ciclo; não alterar documentação histórica (registros de ciclos antigos que não devem ser reescritos; exemplo: as specs 001 a 017); confirmar instalação limpa antes de culpar o código; ordem shell → parcial obrigatória; a saída do shell permanece inalterada. Fontes: `spec.md`, `.specify/memory/constitution.md`.
- Escala/escopo: 7 fases internas (fatia de uma feature que pode ser entregue sozinha; exemplo: a Fase 1 entrega o contrato de derivação) da Fase 3 do roadmap; 14 modelos (4 principais e 10 de contrato); 35 opções e 18 conjuntos no shell; 9 opções e 2 conjuntos no parcial; 26 cenários fixos; 1 pacote de funcionalidade por execução do parcial. Fontes: `spec.md`, `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md`.
- Arquitetura e convenções: topologia C2 (monolito modular: uma aplicação única organizada em partes internas bem separadas, em que cada parte é um pacote, agrupamento nomeado de código com uma fronteira lógica); código gerado por funcionalidade, nunca por camada técnica; catálogo (lista de opções e conjuntos que o gerador conhece) XML fragmentado e materializado por transformação; fragmentos de pós-processamento com prefixos `body-`, `variables-`, `generator-` e `snippet-`; o parcial continua como módulo separado, construído e instalado depois do shell. Fontes: `.specify/memory/constitution.md`, `README.md`, `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md`.
- Paradigma: PARADIGMA: HÍBRIDO (paradigma que mistura estilos; exemplo: scripts Groovy mais modelos Java). Fontes: `.specify/memory/constitution.md`, `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md`.
- Fontes: `.specify/memory/constitution.md`; `pom.xml`; `.github/workflows/ci.yml`; `README.md`; `specs/021-c2-modular-monolith-domain-part3-single-source-templates/spec.md`; `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md`; `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/research.md`; `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/plan.md`.

3. Decisões e restrições adicionais
Nenhuma informada.

4. Lacunas
Nenhuma lacuna detectada.

5. Faseamento
FASEAMENTO: DETECTADO (7 fases, via título)
Fase (fatia de uma feature que pode ser entregue sozinha; exemplo: a Fase 1 entrega o contrato de derivação). User Story (história de usuário: descrição curta de uma necessidade; exemplo: "como mantenedor, quero derivar os modelos").

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Contrato de Transformação da Entidade | US1 | P1 | — | Derivação em diretório temporário; comparação dos 14 modelos |
| Fase 2 | Build do Parcial Consome a Fonte | US2 | P2 | — | Build limpo do parcial; inspeção do artefato |
| Fase 3 | Harness Lê a Fonte Sincronizada | US3 | P3 | — | Chamada do arnês; leitura do POM mínimo |
| Fase 4 | Template Gate do Parcial | US4 | P4 | — | Execução do portão; verificações de comportamento preservadas |
| Fase 5 | Remoção das Cópias e Guarda de Divergência | US5 | P5 | — | Guarda antes e depois da remoção; verificação opt-in |
| Fase 6 | Liberação da Documentação no Teste | US6 | P6 | — | Teste de consistência do README; inserção de termos proibidos |
| Fase 7 | Documentação da Fonte Única | US7 | P7 | — | Leitura da seção Archetype Parcial; teste de consistência |

Instruções de faseamento:
- Copie esta tabela para a seção "Faseamento" do plan.md.
- Preencha Depende de e Testes no plan.md.
- Se não houver evidência, use "—" e "Não informado".
- Não invente dependências nem testes.
- Não renumere as fases nem as user stories.
- Mantenha o vínculo Fase ↔ User Story ↔ Prioridade.
- Preserve os nomes e a ordem exatamente como detectados; não renomeie.
- Use o idioma detectado: Fase ou Phase.
- Produza uma seção de plano técnico por fase.
- Cada fase deve ser implementável, testável e demonstrável isoladamente.
- Declare as dependências entre as fases.
- Não deixe preocupações de fases futuras vazarem para fases anteriores.
- Cubra, por fase, o data model, os contracts e o quickstart quando aplicável.

Critério de linguagem e didática (obrigatório):
- Leitor-alvo: estudante do 1º ano de Engenharia da Computação que não conhece o projeto; profissional recém-chegado à empresa; pessoa sem experiência em engenharia de software.
- Use linguagem simples, direta e objetiva; frases curtas; voz ativa.
- Explique cada termo técnico entre parênteses na primeira ocorrência, em linguagem popular e em uma frase.
- Não repita a explicação nas ocorrências seguintes; use o termo sem parênteses.
- Expanda cada sigla na primeira ocorrência.
- Inclua um exemplo curto em todo termo abstrato.
- Inclua a seção "Glossário" com a tabela Termo | Explicação simples | Onde aparece.
- A definição do glossário é a mesma da primeira ocorrência; o glossário é referência, não repetição no corpo.

Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Build | Processo de compilar, testar e empacotar; exemplo: `mvn install`. | Contexto técnico — Linguagem/versão; Dependências principais |
| CI | Integração contínua: rotina automática que constrói e testa o projeto a cada mudança; exemplo: GitHub Actions. | Contexto técnico — Linguagem/versão; Plataforma-alvo |
| Java | Linguagem de programação usada nos projetos gerados; exemplo: escrever `public class Cliente`. | Contexto técnico — Linguagem/versão |
| JDK | Conjunto de ferramentas para compilar e rodar Java; exemplo: `java` e `javac`. | Contexto técnico — Linguagem/versão; Plataforma-alvo |
| Maven | Ferramenta de build que compila, testa e empacota; exemplo: `mvn install`. | Contexto técnico — Linguagem/versão |
| Groovy | Linguagem dos scripts de pós-processamento; exemplo: o script que compõe o pós-processador. | Contexto técnico — Linguagem/versão |
| Pós-processador | Programa que ajusta o projeto depois da geração; exemplo: o script Groovy que reorganiza pastas. | Contexto técnico — Linguagem/versão |
| XML | eXtensible Markup Language: formato de texto com marcações para dados; exemplo: o catálogo de opções. | Contexto técnico — Linguagem/versão; Arquitetura e convenções |
| JSON | JavaScript Object Notation: formato de texto para dados estruturados; exemplo: o contrato de uma funcionalidade. | Contexto técnico — Linguagem/versão |
| Constitution | Documento com os princípios obrigatórios do projeto; exemplo: o arquivo que define as regras do gerador. | Contexto técnico — Linguagem/versão |
| Maven Archetype Plugin | Extensão do Maven que gera projetos a partir de um molde; exemplo: o programa que cria o app. | Contexto técnico — Dependências principais |
| Velocity | Motor de modelos que substitui variáveis nos arquivos; exemplo: o programa que preenche o nome da entidade. | Contexto técnico — Dependências principais |
| JUnit | Biblioteca de testes do gerador; exemplo: a biblioteca que executa os testes das classes. | Contexto técnico — Dependências principais; Testes |
| POM | Project Object Model: arquivo que declara como o projeto é compilado e empacotado; exemplo: o `pom.xml`. | Contexto técnico — Armazenamento; Testes |
| JAR | Java ARchive: arquivo compactado com código e recursos; exemplo: o artefato instalável do molde. | Contexto técnico — Armazenamento; Plataforma-alvo |
| Suíte | Conjunto de verificações automáticas que interrompem a construção quando uma regra é violada. | Contexto técnico — Testes |
| Runner | Programa que executa as suítes; exemplo: `run-archetype-post-generate-tests.groovy`. | Contexto técnico — Testes |
| Fixture | Combinação de opções usada nos testes; exemplo: o cenário `entity-contract`. | Contexto técnico — Testes |
| Agente de código | Programa que lê instruções e executa tarefas; exemplo: o agente que monta a geração. | Contexto técnico — Plataforma-alvo |
| POSIX | Família de sistemas operacionais parecidos com Unix/Linux. | Contexto técnico — Plataforma-alvo |
| Operador | Pessoa que executa a geração; exemplo: quem roda o comando do parcial. | Contexto técnico — Plataforma-alvo |
| Arquétipo Maven | Molde que gera projetos; exemplo: o gerador que cria o app. | Contexto técnico — Tipo de projeto |
| Promptware | Conjunto de instruções em texto que um agente lê; exemplo: os comandos do Spec Kit. | Contexto técnico — Tipo de projeto |
| Módulo Maven | Parte separada do build; exemplo: o módulo raiz que produz o shell. | Contexto técnico — Tipo de projeto |
| Agregador | Descritor de build que agrupa vários módulos; exemplo: um `pom.xml` com `<modules>`. | Contexto técnico — Tipo de projeto |
| Guarda de regressão | Verificação que impede piora de desempenho; exemplo: não passar de 10% do tempo base. | Contexto técnico — Metas de performance |
| Opção (flag) | Escolha passada ao gerador para ligar ou desligar uma capacidade; exemplo: `enable_lombok_support`. | Contexto técnico — Restrições |
| Fileset | Grupo de arquivos copiados juntos numa geração; exemplo: o conjunto do código principal. | Contexto técnico — Restrições |
| Documentação histórica | Registros de ciclos antigos que não devem ser reescritos; exemplo: as specs 001 a 017. | Contexto técnico — Restrições |
| Fase | Fatia de uma feature que pode ser entregue sozinha; exemplo: a Fase 1 entrega o contrato de derivação. | Contexto técnico — Escala/escopo; Faseamento |
| C2 | Monolito modular: uma aplicação única organizada em partes internas bem separadas, em que cada parte é um pacote, agrupamento nomeado de código com uma fronteira lógica. | Contexto técnico — Arquitetura e convenções |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica; exemplo: `cliente`. | Contexto técnico — Arquitetura e convenções |
| Catálogo | Lista de opções e conjuntos que o gerador conhece; exemplo: os 35 fragmentos de opção do shell. | Contexto técnico — Arquitetura e convenções |
| Híbrido | Paradigma que mistura estilos; exemplo: scripts Groovy mais modelos Java. | Contexto técnico — Paradigma |
| User Story | História de usuário: descrição curta de uma necessidade; exemplo: "como mantenedor, quero derivar os modelos". | Faseamento |
| Arnês de teste (harness) | Programa que monta o ambiente de teste e entrega os arquivos a serem verificados; exemplo: o helper que devolve a entidade derivada. | Faseamento — Testes |
| Portão de verificação (gate) | Checagem automática que bloqueia o avanço quando uma regra falha; exemplo: o teste que exige 14 modelos derivados. | Faseamento — Testes |
| Opt-in | Modo ativado só quando alguém pede explicitamente; exemplo: a verificação do JAR instalado. | Faseamento — Testes |
| Fonte única | Uma só origem para os modelos, consumida pelos dois caminhos; exemplo: os 14 modelos do shell usados pelo parcial. | Contexto da feature; Faseamento |
| Guarda de divergência | Verificação automática que falha quando uma cópia ou uma transformação extra aparece; exemplo: falhar se uma cópia local voltar. | Contexto da feature; Faseamento |

6. Metadiretrizes para o Plan (não são requisitos do produto)
- Leia o spec.md e a constitution.
- Gere plan.md, research.md, data-model.md, contracts/ e quickstart.md.
- Preencha o Technical Context com o contexto detectado.
- Resolva as lacunas no research.md.
- Faça o Constitution Check e justifique violações no Complexity Tracking.
- Defina Project Structure e Structure Decision com base no repositório existente.
- Reutilize arquitetura, dependências e convenções de teste existentes.
- Não reespecifique requisitos nem invente escopo.
- Organize o plano conforme o faseamento da seção 5.
- Inclua a tabela de faseamento da seção 5 no plan.md, na seção "Faseamento".
- Mantenha as colunas Depende de e Testes na tabela do plan.md.
- Considere os princípios e restrições da seção 3 no Technical Context, no Constitution Check e no Complexity Tracking.
- Siga o status do artefato e a ação indicada no início do texto.
- Em REESCRITA COMPLETA, regenere o plan.md por completo e refaça research.md, data-model.md, contracts/ e quickstart.md.
- Em CRIAÇÃO, crie o plan.md do zero.
