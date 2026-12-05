# Feature Specification: Shell C2 + Primeira Funcionalidade no Gerador de Aplicações

**Feature Branch**: `018-c2-modular-monolith-domain-part1-shell-first-feature`

**Created**: 2026-12-03

**Status**: Draft

**Input**: User description: "Fase 1 da implantação do C2 no gerador de aplicações: uma aplicação, um descritor de build, a infraestrutura compartilhada uma única vez e a primeira funcionalidade como pacote; autenticação separada em parte genérica e parte vinculada à entidade; testes espelhando os pacotes; rotas e README atualizados; Fases 2 e 3 especificadas para ciclos futuros."

## Clarifications

### Session 2026-12-03

- Q: O que deve ir para o núcleo compartilhado no tratamento de rotas? → A: Apenas as definições e constantes de rotas compartilhadas; os controllers e endpoints do CRUD permanecem na funcionalidade.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Shell C2 + 1ª feature (Priority: P1)

Como mantenedor do archetype (molde de projeto que gera outros projetos a partir de um modelo), quando executo a geração atual, quero que a aplicação nasça em C2. C2 é uma topologia (forma de organizar as partes de um sistema) de monolito modular (uma aplicação única, organizada em partes internas bem separadas) em que cada parte é um pacote (agrupamento nomeado de código com uma fronteira lógica) dentro da mesma aplicação. Nessa forma, uma geração produz uma aplicação, um descritor de build (arquivo que declara como o projeto é compilado e empacotado), uma entrada no pacote base (prefixo dos pacotes da aplicação), a infraestrutura compartilhada (parte usada por todas as funcionalidades) uma única vez e a primeira funcionalidade (feature: parte do produto que entrega um comportamento de negócio) como pacote. Quero isso para que o produto deixe de concentrar infraestrutura e autenticação (processo de provar quem é o usuário) dentro da pasta da entidade (representação de um conceito do negócio que vira um cadastro) e passe a ter uma base pronta para receber novas funcionalidades.

**Why this priority**: é a fase que entrega a topologia de destino e a base das fases seguintes. Sem ela, não existe aplicação C2 para o caminho parcial acrescentar funcionalidades nem origem comum de modelos para unificar. Ela entrega valor próprio e não é uma versão mínima descartável.

**Independent Test**: gerar a aplicação com autenticação ligada e desligada, conferir 1 aplicação, 1 descritor de build, 1 entrada no pacote base, 0 pastas de configuração na funcionalidade, os locais dos testes, as rotas, o README e a árvore gerada; executar todas as suítes e fixtures.

**Objetivo**: fazer a geração atual produzir a casca do C2, com uma aplicação, um descritor de build, uma entrada no pacote base, a infraestrutura compartilhada uma única vez e a primeira funcionalidade como pacote.

**O que entra**:

- Mover a entrada da aplicação e a configuração para o pacote base; mover as definições e constantes de rotas compartilhadas (endereços que a aplicação expõe para receber chamadas) para o núcleo, mantendo os controllers e endpoints do CRUD na funcionalidade.
- Separar a autenticação em parte genérica no núcleo e parte vinculada à entidade na funcionalidade.
- Remover a pasta de configuração da funcionalidade.
- Promover os testes a pacotes espelhados, com a mesma divisão de pacotes do código principal.
- Concentrar os testes de contrato (verificações que comparam o código com o contrato, que é a descrição dos dados e das escolhas de uma funcionalidade) em um único local dentro da funcionalidade.
- Ajustar o pós-processador (programa que ajusta o projeto depois da geração), as suítes de verificação (conjuntos de verificações automáticas que interrompem a construção quando uma regra é violada) e as fixtures (cenários de teste fixos com uma combinação de opções).
- Atualizar o README (arquivo de apresentação e documentação do projeto) em quatro pontos: C2 como topologia inicial, pacote base como prefixo, divisão entre núcleo e funcionalidade e local dos testes de contrato.

**O que fica para a fase seguinte**: o caminho parcial para acrescentar novas funcionalidades a uma aplicação existente, a autenticação para funcionalidades adicionais e a geração de múltiplas funcionalidades.

**Resultado mensurável**: 1 aplicação; 1 descritor de build; 1 entrada no pacote base; 0 pastas de configuração dentro da funcionalidade; 4 peças de autenticação genérica no núcleo; 3 peças de autenticação vinculada à entidade na funcionalidade; 1 local único para os testes de contrato; 0 referências a caminhos antigos nas verificações; 35 opções e 18 conjuntos de arquivos preservados; todas as suítes e fixtures verdes; árvore gerada conferida; README atualizado em 4 pontos.

**Aceite**: a aplicação gerada compila em Java (linguagem de programação usada pela aplicação gerada) 17 e 21; o CRUD (Create, Read, Update, Delete: criar, ler, atualizar e apagar registros) e a autenticação continuam respondendo; com a autenticação desligada, as duas partes da autenticação e as chaves de assinatura não existem; os testes de configuração e de contrato rodam nos locais definidos; nenhuma opção, valor de configuração ou biblioteca externa nova; nenhum projeto já gerado é migrado.

**Acceptance Scenarios**:

1. **Given** a configuração atual com autenticação ligada, **When** uma geração é executada, **Then** existe 1 aplicação, 1 descritor de build, 1 entrada no pacote base e 1 pacote de funcionalidade.
2. **Given** a aplicação gerada, **When** a árvore é inspecionada, **Then** a infraestrutura compartilhada aparece uma única vez no pacote base e 0 vezes na funcionalidade.
3. **Given** a autenticação desligada, **When** a árvore gerada é inspecionada, **Then** as duas partes da autenticação e as chaves de assinatura não existem.
4. **Given** a aplicação gerada, **When** os testes são localizados, **Then** os testes de configuração estão no núcleo e os testes de contrato estão em um único local da funcionalidade.
5. **Given** a aplicação gerada, **When** as rotas são comparadas com os pacotes, **Then** o nome da pasta de rotas coincide com o pacote, as definições de rotas compartilhadas estão no núcleo e os controllers e endpoints do CRUD continuam na funcionalidade.
6. **Given** o README, **When** ele é lido, **Then** afirma C2 como topologia inicial, C1 (topologia em que cada parte é uma biblioteca separada, ou seja, um conjunto de código pronto para ser reutilizado) como extração futura, o pacote base como prefixo, a divisão entre núcleo e funcionalidade e o local dos testes de contrato.
7. **Given** a aplicação gerada, **When** ela é compilada nas duas versões de linguagem declaradas, **Then** a compilação passa e o CRUD e a autenticação respondem.

---

### User Story 2 - Fase 2 — Archetype partial para novas features (Priority: P2)

Como operador, quando já existe uma aplicação C2 gerada, quero acrescentar uma nova funcionalidade pelo caminho parcial, para que a aplicação cresça sem ser recriada, sem duplicar a infraestrutura compartilhada e sem gerar a autenticação de novo.

**Why this priority**: depende do shell da Fase 1 e só entrega valor depois que a aplicação C2 existe. É a fase que transforma a base em um produto extensível.

**Independent Test**: gerar o shell com 1 funcionalidade, acrescentar 1 segunda funcionalidade pela geração parcial e conferir que a aplicação continua única, que a infraestrutura e a autenticação do shell permanecem intactas e que as rotas das duas funcionalidades respondem.

**Objetivo**: criar o caminho parcial para adicionar novas funcionalidades a uma aplicação C2 já existente, sem recriar a aplicação, sem duplicar a infraestrutura compartilhada e sem gerar autenticação de novo.

**O que entra**:

- Definir o caminho parcial do archetype.
- Aplicar a nova funcionalidade dentro da aplicação existente.
- Manter a infraestrutura compartilhada e a autenticação do shell intactas.
- Preservar o contrato, o CRUD e os testes da nova funcionalidade.
- Atualizar a documentação e as verificações.

**O que fica para a fase seguinte**: a fonte única dos modelos entre o caminho completo e o parcial.

**Resultado mensurável**: uma segunda geração na mesma aplicação acrescenta exatamente 1 pacote de funcionalidade; 0 aplicações novas; 0 descritores de build novos; 0 duplicações de infraestrutura compartilhada; 0 autenticações novas; a funcionalidade anterior permanece intacta; a aplicação continua compilando e testando.

**Aceite**: gerar o shell com 1 funcionalidade e depois acrescentar 1 segunda funcionalidade; as rotas das duas funcionam; a autenticação continua a do shell; os testes da nova funcionalidade ficam no local definido; nenhuma opção nova.

**Acceptance Scenarios**:

1. **Given** uma aplicação C2 com 1 funcionalidade, **When** o caminho parcial gera uma segunda funcionalidade, **Then** existe exatamente 1 pacote novo e 0 aplicações novas.
2. **Given** a segunda geração, **When** a árvore é inspecionada, **Then** existem 0 descritores de build novos e 0 duplicações de infraestrutura compartilhada.
3. **Given** a aplicação com duas funcionalidades, **When** as rotas das duas são chamadas, **Then** ambas respondem.
4. **Given** a autenticação existente no shell, **When** a segunda funcionalidade é acrescentada, **Then** 0 autenticações novas são geradas e a autenticação do shell continua ativa.
5. **Given** a nova funcionalidade, **When** os testes são localizados, **Then** os testes de contrato estão no local definido e nenhuma opção nova foi introduzida.

---

### User Story 3 - Fase 3 — Fonte única dos templates (Priority: P3)

Como mantenedor do archetype, quando o caminho completo e o caminho parcial coexistem, quero uma única origem para os modelos, para que os dois caminhos não mantenham cópias divergentes das mesmas partes.

**Why this priority**: é a fase de fechamento. Ela elimina a duplicação que o caminho parcial poderia introduzir e garante que os dois caminhos evoluam juntos.

**Independent Test**: alterar um modelo na única origem, gerar pelos dois caminhos e conferir que o efeito aparece nos dois, sem cópia manual e com as mesmas partes compartilhadas e a mesma organização de funcionalidade.

**Objetivo**: unificar a origem dos modelos para que o caminho completo e o parcial não mantenham cópias divergentes.

**O que entra**:

- Definir uma única origem para os modelos.
- Fazer o caminho completo e o parcial consumirem essa origem.
- Prever verificações contra divergência.
- Atualizar a documentação e as verificações.

**O que fica para a fase seguinte**: não há fase seguinte; esta é a fase de fechamento.

**Resultado mensurável**: 1 origem de modelos; 0 cópias divergentes entre o caminho completo e o parcial; o shell e o caminho parcial produzem as mesmas partes compartilhadas e a mesma organização de funcionalidade; todas as suítes e fixtures verdes.

**Aceite**: alterar um modelo em uma única origem e ver o efeito nos dois caminhos; nenhuma cópia manual; nenhuma opção nova; documentação alinhada.

**Acceptance Scenarios**:

1. **Given** a fonte única de modelos, **When** um modelo é alterado, **Then** o efeito aparece no caminho completo e no parcial.
2. **Given** os dois caminhos, **When** as partes compartilhadas são comparadas, **Then** existe 1 origem e 0 cópias divergentes.
3. **Given** os dois caminhos, **When** a organização de funcionalidade é comparada, **Then** ambos produzem a mesma organização.
4. **Given** a documentação e as verificações, **When** a fase é concluída, **Then** estão alinhadas e todas as suítes e fixtures passam.

---

### Edge Cases

- A autenticação está desligada e sobra alguma peça de autenticação ou chave de assinatura na árvore: a remoção está incompleta e a entrega deve falhar.
- Os testes estão desligados: a árvore não deve conter estrutura de testes e deve continuar válida.
- A combinação autenticação ligada e testes desligados é gerada: as duas escolhas devem ser respeitadas ao mesmo tempo.
- A aplicação é compilada na versão de linguagem mais antiga e na mais nova: as duas compilações devem passar.
- O nome da pasta de rotas diverge do pacote: a regra de coincidência foi violada e a entrega deve falhar.
- Um controller ou endpoint do CRUD aparece no núcleo: a organização por funcionalidade foi violada e a entrega deve falhar.
- O pacote base é igual ao pacote da entidade: a restrição foi violada e a entrega deve falhar.
- A infraestrutura compartilhada aparece também dentro da funcionalidade: há duplicação e a entrega deve falhar.
- Os testes de contrato aparecem em mais de um local: o local único foi violado e a entrega deve falhar.
- Uma suíte ou fixture ainda referencia um caminho antigo: a verificação deve falhar.
- O README ainda trata C1 e C2 como decisão posterior: o critério de documentação não foi cumprido.
- Um projeto já gerado é aberto por esta feature: ele não deve ser migrado nem alterado.
- O contrato descreve mais de uma entidade: a geração de múltiplas funcionalidades está fora desta fase; a fase valida o shell com uma funcionalidade.
- O build reutiliza um artefato antigo em cache: uma reinstalação limpa deve ser confirmada antes de culpar o código, conforme o princípio "Validar Antes de Culpar o Código".
- Uma fase é declarada MVP (Minimum Viable Product: menor versão que entrega valor), reordenada, agrupada ou subdividida: a diretriz de faseamento foi violada e a entrega deve ser corrigida.
- Uma opção existente muda de comportamento: a mudança sai do escopo e deve ser rejeitada.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: Cada execução do gerador MUST produzir uma única aplicação, com um único descritor de build e um único artefato executável.
- **FR-002**: A entrada da aplicação MUST residir no pacote base e MUST cobrir toda a aplicação.
- **FR-003**: A infraestrutura compartilhada — configuração, definições de rotas compartilhadas e a parte genérica da autenticação — MUST ser gerada uma única vez no pacote base e MUST NOT ser duplicada dentro da funcionalidade.
- **FR-004**: A funcionalidade MUST ocupar um pacote próprio, com o CRUD (incluindo os controllers e endpoints) e a parte da autenticação que depende da entidade, e MUST NOT conter pasta de configuração.
- **FR-005**: A autenticação genérica MUST ficar no núcleo compartilhado; a autenticação vinculada à entidade MUST ficar na funcionalidade.
- **FR-006**: Com a autenticação desligada, as duas partes da autenticação e as chaves de assinatura MUST NOT existir na árvore gerada.
- **FR-007**: Os testes MUST espelhar os pacotes principais; os testes de configuração MUST ficar no núcleo.
- **FR-008**: Os testes de contrato MUST ficar em um único local dentro da funcionalidade; MUST NOT existir cópia em outro local.
- **FR-009**: As definições e constantes de rotas compartilhadas MUST ficar no núcleo; os controllers e endpoints do CRUD MUST permanecer na funcionalidade; o nome da pasta de rotas MUST coincidir com o nome do pacote.
- **FR-010**: O destino MUST continuar sendo o diretório de saída com uma pasta nomeada pelo Artifact ID.
- **FR-011**: O catálogo MUST permanecer com 35 opções e 18 conjuntos de arquivos; nenhuma opção, valor de configuração ou biblioteca externa nova MUST ser introduzida; o comportamento das opções MUST permanecer inalterado.
- **FR-012**: O CRUD e a autenticação MUST continuar funcionando; a aplicação gerada MUST compilar nas duas versões de linguagem declaradas (Java 17 e 21) e as rotas MUST continuar respondendo.
- **FR-013**: O README MUST declarar C2 como topologia inicial e C1 como extração futura, o pacote base como prefixo, a divisão entre núcleo e funcionalidade e o local dos testes de contrato.
- **FR-014**: O pós-processador, as suítes de verificação e as fixtures MUST ser ajustados à nova estrutura, MUST preservar a cobertura das opções e MUST NOT referenciar caminhos antigos.
- **FR-015**: Projetos já gerados MUST NOT ser migrados nem alterados por esta feature.
- **FR-016**: O procedimento empacotado MUST permanecer com 29 arquivos, inalterado; a classificação "central/secundário" MUST NOT ser alterada.
- **FR-017**: A organização MUST ser por funcionalidade, nunca por tipo de peça técnica, e MUST valer para C1 e C2; no C1, a fronteira é imposta pela ferramenta de build; no C2, pela convenção.
- **FR-018**: Cada geração MUST usar o mesmo Application Name; o Package Base MUST NOT ser o pacote da entidade.
- **FR-019**: A Fase 2 MUST criar o caminho parcial que acrescenta uma funcionalidade a uma aplicação existente; MUST NOT recriar a aplicação, MUST NOT duplicar a infraestrutura compartilhada e MUST NOT gerar autenticação nova.
- **FR-020**: A Fase 3 MUST unificar a origem dos modelos; o caminho completo e o parcial MUST consumir a mesma origem; MUST NOT haver cópias divergentes.
- **FR-021**: Cada fase MUST ser implementável, testável e demonstrável isoladamente, sem depender de fases futuras.
- **FR-022**: A Fase 1 MUST entregar 4 peças de autenticação genérica no núcleo e 3 peças de autenticação vinculada à entidade na funcionalidade.
- **FR-023**: As fases MUST NOT ser reordenadas, agrupadas ou subdivididas; a Fase 1 MUST NOT ser declarada MVP.
- **FR-024**: Neste ciclo de execução, C1, agregador, Kafka, Spring Modulith, JPMS, caminho parcial executável, fonte única executável de modelos, geração de múltiplas funcionalidades e migração de projetos MUST NOT ser entregues; as Fases 2 e 3 permanecem apenas especificadas para ciclos futuros.
- **FR-025**: A árvore gerada MUST ser conferida e todas as suítes e fixtures MUST terminar verdes.
- **FR-026**: A Fase 1 MUST remover a pasta de configuração da funcionalidade e MUST concentrar a configuração no núcleo.
- **FR-027**: A Fase 1 MUST fazer os testes espelharem a divisão de pacotes do código principal.
- **FR-028**: Nenhuma mudança de comportamento fora da estrutura MUST ser introduzida; o comportamento atual do CRUD, das opções e da autenticação MUST ser preservado.

### Key Entities

- **Aplicação gerada**: unidade executável produzida por uma execução do gerador; nesta feature, passa a ser uma única aplicação C2 com uma primeira funcionalidade.
- **Shell C2**: estrutura inicial comum da aplicação, com entrada no pacote base, configuração, definições de rotas compartilhadas e autenticação genérica.
- **Núcleo compartilhado**: parte da aplicação usada por todas as funcionalidades; concentra configuração, definições de rotas compartilhadas e a parte genérica da autenticação.
- **Funcionalidade**: pacote que entrega um comportamento de negócio; contém o CRUD com seus controllers e endpoints, a autenticação vinculada à entidade e os testes de contrato.
- **Entidade**: conceito do domínio (área do negócio) que vira cadastro e dá origem ao pacote da funcionalidade.
- **Contrato**: descrição dos dados e das escolhas de uma funcionalidade; permanece a fonte da verdade.
- **Autenticação**: capacidade opcional dividida em parte genérica, no núcleo, e parte vinculada à entidade, na funcionalidade.
- **Descritor de build**: arquivo único que declara como a aplicação é compilada e empacotada.
- **Catálogo**: conjunto de 35 opções e 18 conjuntos de arquivos que o gerador conhece; permanece inalterado.
- **Árvore gerada**: conjunto de arquivos e pastas produzidos pela geração; é conferida contra caminhos antigos e duplicações.
- **Verificações**: suítes e fixtures que protegem a estrutura, as opções e o comportamento atual.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 100% das gerações de aceite produzem 1 aplicação, 1 descritor de build e 1 artefato executável.
- **SC-002**: 0 ocorrências de infraestrutura compartilhada duplicada por aplicação gerada; 1 única ocorrência no pacote base.
- **SC-003**: Com a autenticação desligada, 0 peças de autenticação e 0 chaves de assinatura presentes na árvore gerada.
- **SC-004**: 35 de 35 opções e 18 de 18 conjuntos de arquivos preservados; 0 mudanças de comportamento observadas na matriz de regressão com CRUD e autenticação ligados e desligados.
- **SC-005**: 100% das suítes de verificação e das fixtures terminam verdes.
- **SC-006**: A aplicação gerada compila nas duas versões de linguagem declaradas e as rotas do CRUD continuam respondendo.
- **SC-007**: 1 local único para os testes de contrato; 0 testes de contrato fora dele; testes de configuração somente no núcleo.
- **SC-008**: O README contém os 4 pontos atualizados e 0 afirmações que tratem C1 e C2 como decisão posterior.
- **SC-009**: 0 opções, valores de configuração ou bibliotecas externas novas; 0 projetos já gerados migrados.
- **SC-010**: 3 de 3 fases demonstráveis isoladamente, cada uma com resultado mensurável e critério de aceite próprios.
- **SC-011**: 100% das pastas de rotas com nome igual ao pacote correspondente; 100% dos controllers e endpoints do CRUD permanecem na funcionalidade.
- **SC-012**: 0 referências a caminhos antigos nas suítes e fixtures.

## Assumptions

- O produto é um gerador de aplicações de API (Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro); esta feature muda a forma da aplicação gerada, não o domínio de negócio.
- C2 foi escolhido; o produto gera uma aplicação única, com um descritor de build e nenhum agregador.
- O archetype continua completo e continua criando o projeto em uma pasta com o nome do Artifact ID dentro do diretório de saída.
- A primeira funcionalidade é a única gerada nesta fase.
- A autenticação genérica vai para o núcleo e a autenticação vinculada à entidade fica na funcionalidade.
- Os testes de configuração vão para o núcleo e os testes de contrato ficam em um único local da funcionalidade.
- O estado de partida é o commit `47116f3`, com as alterações da sessão anterior sobre Application Name incorporadas.
- A especificação documenta as três fases; este ciclo executa somente a Fase 1, e as Fases 2 e 3 ficam para ciclos futuros.
- Nenhuma fase é tratada como MVP; cada fase entrega valor próprio e pode ser demonstrada isoladamente.
- O ambiente consegue gerar e compilar a aplicação nas duas versões de linguagem declaradas, Java 17 e 21.
- Projetos já gerados permanecem fora do escopo e não são migrados.
- A topologia atual, com uma aplicação completa por entidade, não é o destino; a topologia com vários apps foi descartada por parecer uma divisão em aplicações independentes.
- Kafka é um eixo de comunicação, não um mecanismo de modularização.

## Out of Scope

- C1, a topologia em que cada parte é uma biblioteca separada.
- Agregador, descritor de build que agrupa vários módulos.
- Kafka, Spring Modulith e JPMS.
- O caminho parcial executável da Fase 2 e a fonte única executável da Fase 3; ambos ficam especificados para ciclos futuros.
- Geração de múltiplas funcionalidades em uma única execução.
- Renomear a entrada da aplicação.
- Novas opções, valores de configuração ou bibliotecas externas.
- Migração de projetos existentes.
- Alteração dos 29 arquivos do procedimento empacotado do agente.
- Alteração da classificação "central/secundário".
- Alteração do comportamento das opções existentes ou do CRUD atual.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Topologia | Forma de organizar as partes de um sistema; exemplo: C2. | Contexto; Fase 1 |
| Monolito modular | Uma aplicação única, organizada em partes internas bem separadas; exemplo: um app com médicos e enfermeiros. | Contexto; Fase 1 |
| C2 | Topologia de monolito modular em que cada parte é um pacote dentro da mesma aplicação. | Contexto; Fase 1 |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica; exemplo: o pacote de médicos. | Fase 1 |
| Entidade | Representação de um conceito do negócio que vira um cadastro; exemplo: médico. | Fase 1 |
| Módulo | Parte separada do sistema; exemplo: o módulo de médicos. | Contexto; Fora de escopo |
| Biblioteca | Conjunto de código pronto para ser reutilizado; exemplo: uma biblioteca de datas. | Contexto; Fase 1 |
| Domínio | Área do negócio; exemplo: uma clínica. | Contexto |
| Descritor de build | Arquivo que declara como o projeto é compilado e empacotado. | Fase 1 |
| Build | Processo de compilar, testar e empacotar o projeto; exemplo: o build gera o arquivo executável. | Fase 1; Fora de escopo |
| Funcionalidade (feature) | Parte do produto que entrega um comportamento de negócio; exemplo: cadastro de médico. | Fases 1–3 |
| Autenticação | Processo de provar quem é o usuário; exemplo: entrar com usuário e senha. | Fase 1 |
| Credencial | Dado que prova quem é o usuário; exemplo: a senha ou o código de acesso. | Contexto |
| Agregador | Descritor de build que agrupa vários módulos; no C2 ele não existe. | Fase 1; Fora de escopo |
| Núcleo compartilhado (base) | Parte da aplicação usada por todas as funcionalidades; exemplo: configuração e segurança. | Fase 1 |
| Autenticação genérica | Parte da autenticação que não depende de uma entidade específica; exemplo: conferir a credencial de acesso. | Fase 1 |
| Autenticação vinculada à entidade | Parte da autenticação que depende dos dados de uma entidade; exemplo: buscar o usuário na tabela da entidade. | Fase 1 |
| Contrato | Descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade. | Fases 1–2 |
| Teste de contrato | Verificação que compara o código com o contrato; exemplo: comparar o campo `nome` com o tipo declarado. | Fase 1 |
| Rota | Endereço que a aplicação expõe para receber chamadas; exemplo: `/api/medicos`. | Fase 1 |
| README | Arquivo de apresentação e documentação do projeto. | Fase 1 |
| C1 | Topologia de monolito modular em que cada parte é uma biblioteca separada; exemplo: um app com uma biblioteca para médicos e outra para enfermeiros. | Contexto; Fase 1 |
| Partial (parcial) | Gerador que acrescenta apenas uma parte a um projeto existente; exemplo: gerar só o pacote de uma nova funcionalidade. | Fase 2 |
| Template (modelo) | Texto usado como molde para gerar arquivos; exemplo: o modelo de um arquivo de configuração. | Fase 3 |
| API | Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro; exemplo: a lista de operações que o app oferece. | Contexto |
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica. | Contexto |
| CRUD | Create, Read, Update, Delete: criar, ler, atualizar e apagar registros; exemplo: cadastrar, listar, editar e apagar médicos. | Fase 1 |
| Opção de configuração (flag) | Escolha passada ao gerador para ligar ou desligar uma capacidade; exemplo: ligar ou desligar a autenticação. | Fase 1 |
| JWT | JSON Web Token: credencial assinada usada para autenticar chamadas; JSON é a abreviação de JavaScript Object Notation, um formato de texto para dados estruturados; exemplo: a credencial que o cliente envia em cada chamada. | Fase 1 |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: um cenário com autenticação ligada e testes desligados. | Fase 1 |
| Agente | Programa que lê instruções e executa tarefas; exemplo: o programa que lê o procedimento e monta a instrução de geração. | Contexto |
| Procedimento empacotado | Conjunto de instruções que o agente lê para gerar a aplicação; exemplo: o conjunto de 29 arquivos de instrução. | Fora de escopo |
| Application Name | Nome estável da aplicação; é o mesmo em todas as gerações; exemplo: `petshop-feliz`. | Fase 1 |
| Artefato | Produto final do build; exemplo: o arquivo que roda a aplicação. | Fase 1 |
| Artifact ID | Identificador do artefato; no produto, é igual ao Application Name; exemplo: `petshop-feliz`. | Fase 1 |
| Package Base | Prefixo dos pacotes da aplicação; exemplo: `br.com.petshopfeliz`. | Fase 1 |
| Entity Package | Sufixo do pacote de uma entidade; exemplo: `veterinario`. | Fase 1 |
| Entity Class | Representação da entidade no código; exemplo: `Veterinario`. | Fase 1 |
| JAR | Java ARchive: arquivo compactado que reúne o código executável e seus recursos; exemplo: o arquivo `.jar` que roda a aplicação. | Fase 1 |
| Catálogo | Lista de opções e conjuntos de arquivos que o gerador conhece; exemplo: a lista de 35 opções. | Fase 1 |
| Conjunto de arquivos (fileset) | Grupo de arquivos que o gerador copia junto; exemplo: o grupo de arquivos de configuração. | Fase 1 |
| Java | Linguagem de programação usada pela aplicação gerada; exemplo: a linguagem em que a aplicação é escrita. | Fase 1 |
| Teste independente | Verificação de que a fase funciona sozinha; exemplo: rodar só a Fase 1 e ver o resultado. | Fases 1–3 |
| MVP | Minimum Viable Product: menor versão que entrega valor; exemplo: uma primeira entrega reduzida ao essencial. | Requisitos; Premissas |
| Guarda | Verificação automática que impede o retorno de um estado indesejado; exemplo: uma verificação que falha se um caminho antigo voltar. | Fase 3 |
| Kafka | Sistema de mensagens entre partes de um sistema; exemplo: o canal de mensagens entre partes. | Fora de escopo |
| Spring Modulith | Biblioteca que organiza módulos dentro de uma aplicação; exemplo: uma biblioteca que separa módulos internos. | Fora de escopo |
| JPMS | Java Platform Module System: sistema de módulos da linguagem Java; exemplo: o sistema de módulos do Java. | Fora de escopo |
| Migração | Ato de mover um projeto já gerado para a nova estrutura; exemplo: mover um app antigo para a nova estrutura. | Fora de escopo |
| Shell (casca) | Estrutura inicial comum de uma aplicação, antes de receber novas funcionalidades; exemplo: a estrutura inicial com configuração e autenticação. | Fase 1 |
| Classificação "central/secundário" | Classificação que separa artefatos centrais e secundários no procedimento; exemplo: separar o que é principal do que é acessório. | Fora de escopo |
| Commit | Registro de uma versão em um sistema que guarda o histórico de mudanças; exemplo: o registro `47116f3`. | Premissas |
| Suíte de verificação | Conjunto de verificações automáticas que interrompem a construção quando uma regra é violada; exemplo: um conjunto de checagens que roda no build. | Fase 1 |
| Pós-processador | Programa que ajusta o projeto depois da geração; exemplo: o programa que apaga pastas quando uma opção está desligada. | Fase 1 |
| Árvore gerada | Conjunto de arquivos e pastas produzidos pela geração; exemplo: as pastas e arquivos que saem da geração. | Fase 1 |
| Chave de assinatura | Códigos secretos usados para validar os acessos; exemplo: a chave que valida a credencial de acesso. | Fase 1 |
