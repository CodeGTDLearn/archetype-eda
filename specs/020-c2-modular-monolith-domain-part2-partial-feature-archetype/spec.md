# Feature Specification: Archetype Parcial Standalone para Acrescentar Funcionalidades a Aplicações C2

**Feature Branch**: `020-c2-modular-monolith-domain-part2-partial-feature-archetype`

**Created**: 2026-12-04

**Status**: Draft

**Input**: User description: "Fase 2 do roadmap C2: um archetype parcial standalone que acrescenta uma nova funcionalidade a um app C2 existente, sem recriar app, POM, entrada, configuração, rotas compartilhadas ou autenticação; reutiliza 9 opções existentes; mantém 35 opções e 18 conjuntos de arquivos no shell; contrato por funcionalidade; guarda de pacote; testes, fixture, teste ponta a ponta, integração contínua e documentação corrente, em 12 fases."

## Clarifications

### Session 2026-12-04

- Q: O parcial deve gerar peças de autenticação vinculadas à entidade ao acrescentar uma funcionalidade? → A: Não; a funcionalidade nova é só CRUD e a autenticação permanece no shell.
- Q: O conjunto de teste do parcial deve conter apenas os 10 arquivos de contrato ou também os testes espelhados da funcionalidade? → A: Apenas os 10 arquivos de contrato.
- Q: O que o parcial deve fazer quando a aplicação existente foi gerada sem pasta de testes? → A: Falhar com mensagem clara e limpar o que gerou, preservando a escolha da aplicação.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Geração parcial mínima ponta a ponta (Priority: P1)

Como mantenedor do gerador (molde de projeto que cria outros projetos a partir de um modelo), quando já existe uma aplicação C2 (topologia, forma de organizar as partes de um sistema, em que cada parte é um pacote dentro de uma única aplicação) de API (Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro) com uma funcionalidade (feature: parte do produto que entrega um comportamento de negócio), quero executar um gerador parcial e ver uma segunda funcionalidade simples nascer dentro dessa aplicação, para provar o mecanismo antes de completar o restante.

**Why this priority**: é o MVP (Minimum Viable Product: menor versão que entrega valor de ponta a ponta). Sem ele, o mecanismo de geração parcial não existe e nenhuma fase seguinte pode ser demonstrada.

**Independent Test**: gerar o shell (casca: estrutura inicial comum da aplicação) com uma funcionalidade, instalar o gerador parcial, acrescentar uma segunda funcionalidade simples e conferir a árvore gerada e a compilação.

**Objetivo**: provar o mecanismo com uma geração parcial real, acrescentando uma funcionalidade simples a uma aplicação C2 existente.

**O que entra**:

- Módulo independente (parte do gerador construída e instalada sozinha) com build próprio.
- Coordenadas do artefato (grupo, artefato e versão que identificam o molde) que distingam o parcial do completo.
- Descritor marcado como parcial.
- Os dois conjuntos de arquivos (filesets: grupos de arquivos copiados juntos numa geração) declarados: principal e de teste.
- Modelos mínimos da funcionalidade principal.
- Pós-processador (programa que ajusta o projeto depois da geração) mínimo.
- Acionamento apontando para a raiz da aplicação, com um identificador sentinela (nome inexistente usado só para forçar o modo raiz).

**O que fica para a fase seguinte**: a declaração completa das 9 opções, o POM mínimo, o contrato, as guardas, os testes e a documentação.

**Resultado mensurável**: 1 pacote novo; 0 aplicações; 0 descritores de build (arquivo que declara como o projeto é compilado e empacotado); 0 autenticações (processo de provar quem é o usuário) novas; a aplicação compila.

**Aceite**: gerar o shell com 1 funcionalidade e acrescentar 1 segunda funcionalidade simples; a aplicação continua com uma única entrada e compila.

**Acceptance Scenarios**:

1. **Given** uma aplicação C2 com 1 funcionalidade, **When** o gerador parcial é executado, **Then** existe exatamente 1 pacote novo.
2. **Given** a mesma execução, **When** a árvore é inspecionada, **Then** existem 0 aplicações novas, 0 descritores de build novos e 0 autenticações novas.
3. **Given** a aplicação com duas funcionalidades, **When** ela é compilada, **Then** a compilação passa.

---

### User Story 2 - Fase 2 — Interface de 9 opções reutilizadas e defaults espelhados (Priority: P2)

Como mantenedor do gerador, quando declaro o catálogo do parcial, quero reutilizar exatamente as 9 opções (escolhas passadas ao gerador para ligar ou desligar uma capacidade) já existentes, para que o operador não aprenda uma interface nova e o shell continue intacto.

**Why this priority**: a interface é o contrato de uso do parcial. Errar aqui contamina todas as fases seguintes e quebra a compatibilidade prometida.

**Independent Test**: comparar o catálogo do parcial com o do shell e verificar nomes, tipos, valores padrão e ausência de opções novas.

**Objetivo**: declarar no parcial exatamente as 9 opções existentes, sem criar opção nova e sem alterar o shell.

**O que entra**:

- entity_name.
- entity_package_name.
- enable_custom_entity_attributes.
- custom_entity_attributes_list.
- custom_entity_attribute_imports.
- contract_enum_definitions.
- contract_nested_type_definitions.
- entity_contract_file_path.
- enable_lombok_support (biblioteca que gera getters e setters automaticamente).
- Valores padrão iguais aos do catálogo do shell, inclusive enable_custom_entity_attributes=false.

**O que fica para a fase seguinte**: o uso efetivo das opções nos modelos da funcionalidade.

**Resultado mensurável**: 9 de 9 opções declaradas; 0 opções novas; 35 de 35 opções e 18 de 18 conjuntos de arquivos do shell inalterados.

**Aceite**: comparar o catálogo do parcial com o do shell; nomes, tipos e valores padrão coincidem; nenhuma opção nova aparece.

**Acceptance Scenarios**:

1. **Given** o catálogo do shell, **When** o catálogo do parcial é lido, **Then** as 9 opções existem com os mesmos nomes e tipos.
2. **Given** os valores padrão do shell, **When** os padrões do parcial são comparados, **Then** coincidem, inclusive enable_custom_entity_attributes=false.
3. **Given** o catálogo do shell, **When** a contagem é refeita, **Then** continua com 35 opções e 18 conjuntos de arquivos.

---

### User Story 3 - Fase 3 — POM mínimo estático e fronteira do merge (Priority: P3)

Como mantenedor do gerador, quando o parcial é executado, quero que o POM mínimo do molde seja mesclado no POM da aplicação sem trazer o build do módulo, para que a aplicação continue com um único descritor de build e sem seções indevidas.

**Why this priority**: o POM é a fronteira mais sensível da geração parcial. Se o build do módulo vazar, a aplicação deixa de ser reproduzível.

**Independent Test**: gerar o parcial numa aplicação e comparar o POM antes e depois; construir o módulo isoladamente.

**Objetivo**: separar o POM de build do módulo do POM mínimo que o mecanismo mescla no POM da aplicação.

**O que entra**:

- POM de build do módulo em local próprio, com as dependências de teste do módulo.
- POM estático dentro dos recursos do molde, apenas com modelVersion, coordenadas e packaging.
- Garantia de que nada do build do módulo vaza para a aplicação.

**O que fica para a fase seguinte**: os modelos completos da funcionalidade.

**Resultado mensurável**: 1 POM na aplicação; 0 propriedades, dependências, seções de build, perfis ou relatórios vindos do parcial.

**Aceite**: gerar o parcial numa aplicação e conferir que o POM dela não ganha seções indevidas; o build do módulo funciona isoladamente.

**Acceptance Scenarios**:

1. **Given** uma aplicação C2 gerada, **When** o parcial é executado, **Then** a aplicação continua com 1 POM.
2. **Given** o POM da aplicação, **When** suas seções são comparadas com a versão anterior, **Then** 0 propriedades, dependências, builds, perfis ou relatórios do módulo aparecem.
3. **Given** o módulo isolado, **When** ele é construído, **Then** o build conclui sem depender do build principal.

---

### User Story 4 - Fase 4 — Modelos completos da funcionalidade (Priority: P4)

Como desenvolvedor da funcionalidade, quando o pacote é gerado, quero receber entidade, CRUD (Create, Read, Update, Delete: criar, ler, atualizar e apagar registros) e endpoints, para começar a trabalhar sem montar estrutura à mão.

**Why this priority**: é o conteúdo que dá utilidade ao pacote novo. Sem ele, o parcial só cria uma pasta vazia.

**Independent Test**: gerar uma funcionalidade rica com e sem lombok e conferir compilação, rotas e ausência de duplicação.

**Objetivo**: gerar o pacote da funcionalidade com entidade, CRUD e endpoints, respeitando as opções e sem gerar autenticação.

**O que entra**:

- Atributos customizados e seus imports.
- Enums (lista fechada de valores) e tipos aninhados.
- Lombok ligado e desligado.
- Zero pasta de configuração dentro da funcionalidade.
- Nomes de pastas iguais aos pacotes.

**O que fica para a fase seguinte**: o contrato e os testes de contrato da funcionalidade.

**Resultado mensurável**: com um contrato rico (Long:id e String:nome, mais um enum e um tipo aninhado) o código gerado compila com e sem lombok; 0 pastas de configuração na funcionalidade.

**Aceite**: gerar a funcionalidade rica com lombok ligado e desligado; o CRUD novo responde; a infraestrutura compartilhada não é duplicada.

**Acceptance Scenarios**:

1. **Given** um contrato rico, **When** a funcionalidade é gerada, **Then** o código compila.
2. **Given** lombok desligado, **When** a entidade é inspecionada, **Then** os métodos de acesso existem explicitamente.
3. **Given** a funcionalidade gerada, **When** a árvore é inspecionada, **Then** 0 pastas de configuração aparecem nela.
4. **Given** a aplicação com duas funcionalidades, **When** o CRUD novo é chamado, **Then** ele responde.

---

### User Story 5 - Fase 5 — Contrato por funcionalidade (Priority: P5)

Como mantenedor do gerador, quando uma nova funcionalidade é acrescentada, quero que o contrato (descrição dos dados e das escolhas de uma funcionalidade) em JSON (JavaScript Object Notation: formato de texto para dados estruturados) fique em um local próprio daquela funcionalidade, para que a segunda geração não sobrescreva o contrato da primeira.

**Why this priority**: sem local por funcionalidade, o parcial destrói dados da funcionalidade anterior e deixa de ser seguro para uso repetido.

**Independent Test**: gerar duas funcionalidades na mesma aplicação e conferir dois contratos distintos, cada um no seu pacote.

**Objetivo**: dar ao contrato um local próprio por funcionalidade, renderizado a partir dos modelos, em vez de um local compartilhado.

**O que entra**:

- Os 10 modelos de contrato.
- O local src/test/resources/<pacote base>/<entity_package>/contract/contract.json.
- A leitura do contrato relativa ao próprio pacote.

**O que fica para a fase seguinte**: a derivação única do caminho entre os consumidores.

**Resultado mensurável**: 10 de 10 arquivos de contrato no local por funcionalidade; 0 arquivos no local compartilhado antigo; 1 contrato por funcionalidade.

**Aceite**: gerar duas funcionalidades na mesma aplicação; cada uma tem seu contrato; o segundo não sobrescreve o primeiro.

**Acceptance Scenarios**:

1. **Given** uma aplicação com 1 funcionalidade, **When** uma segunda é gerada, **Then** existem 2 contratos em locais distintos.
2. **Given** o contrato da primeira funcionalidade, **When** a segunda é gerada, **Then** o primeiro permanece byte a byte igual.
3. **Given** o pacote de teste de uma funcionalidade, **When** o contrato é lido, **Then** a leitura é relativa ao próprio pacote.

---

### User Story 6 - Fase 6 — Derivação única do caminho do contrato (Priority: P6)

Como mantenedor do gerador, quando o caminho do contrato precisa ser calculado, quero uma única regra compartilhada por persistência, testes de esquema e retenção do pacote, para que os três nunca divirjam.

**Why this priority**: caminhos duplicados são a causa mais provável de contrato gravado num lugar e lido de outro, um defeito silencioso.

**Independent Test**: mudar o pacote da entidade e conferir que os três consumidores acompanham o mesmo local.

**Objetivo**: garantir que persistência do contrato, geração dos testes de esquema e retenção do pacote de contrato usem a mesma derivação de caminho.

**O que entra**:

- Uma única regra de derivação, compartilhada pelos três consumidores.
- Ausência de caminho duplicado ou fixo.

**O que fica para a fase seguinte**: o pós-processador próprio do parcial.

**Resultado mensurável**: 1 derivação; 0 caminhos divergentes; os três consumidores apontam para o mesmo local.

**Aceite**: mudar o pacote da entidade e conferir que os três consumidores acompanham o mesmo local.

**Acceptance Scenarios**:

1. **Given** um pacote de entidade, **When** o caminho é derivado, **Then** persistência, testes de esquema e retenção recebem o mesmo valor.
2. **Given** a mudança do pacote, **When** a derivação é refeita, **Then** os três consumidores mudam juntos.

---

### User Story 7 - Fase 7 — Pós-processador próprio do parcial (Priority: P7)

Como mantenedor do gerador, quando o parcial termina de copiar arquivos, quero um pós-processador próprio que trabalhe a partir da raiz da aplicação, para que os ajustes aconteçam no lugar certo e sem depender de opções que o parcial não declara.

**Why this priority**: o pós-processador do shell assume uma pasta de projeto nova. Reutilizá-lo sem adaptação escreveria no lugar errado.

**Independent Test**: executar o parcial e conferir que os ajustes ocorrem na raiz da aplicação, sem pasta sentinela e com log controlável.

**Objetivo**: ajustar a aplicação existente a partir da raiz do diretório de saída, sem depender de opções que o parcial não declara.

**O que entra**:

- Composição de fragmentos copiados e adaptados.
- Raiz igual ao diretório de saída.
- Ausência da opção de pasta de testes.
- Log do pós-processamento controlado pela função do parcial.

**O que fica para a fase seguinte**: a guarda de pacote.

**Resultado mensurável**: o pós-processamento roda na raiz da aplicação; 0 escritas numa subpasta com o nome do identificador sentinela; o log liga e desliga sem erro.

**Aceite**: executar o parcial e conferir que nenhum arquivo foi escrito fora do pacote da funcionalidade e do local do contrato; o log respeita a opção.

**Acceptance Scenarios**:

1. **Given** a execução do parcial, **When** o pós-processamento roda, **Then** os ajustes ocorrem na raiz da aplicação.
2. **Given** o identificador sentinela, **When** a árvore é inspecionada, **Then** 0 arquivos aparecem numa pasta com esse nome.
3. **Given** o log ligado e desligado, **When** o parcial roda, **Then** os dois casos terminam sem erro.

---

### User Story 8 - Fase 8 — Guarda de pacote e limpeza segura (Priority: P8)

Como operador, quando informo um pacote base (prefixo dos pacotes da aplicação) que não coincide com o da aplicação existente, quero que a geração falhe e desfaça apenas o que acabou de criar, para não deixar lixo nem apagar trabalho alheio.

**Why this priority**: sem a guarda, um erro de digitação espalha arquivos em uma aplicação errada e pode corromper o projeto.

**Independent Test**: executar o parcial com pacote divergente numa aplicação com arquivos pré-existentes e conferir falha, limpeza e preservação.

**Objetivo**: impedir que uma geração parcial escreva numa aplicação incompatível, seja por pacote base divergente, seja por ausência de pasta de testes.

**O que entra**:

- Leitura da entrada da aplicação.
- Comparação com o pacote informado.
- Em divergência ou ausência, remoção apenas dos 4 arquivos principais e dos 10 arquivos de contrato recém-gerados.
- Remoção de diretórios vazios.
- Verificação da presença da pasta de testes, reaproveitando a mesma limpeza segura.
- Falha explícita.

**O que fica para a fase seguinte**: a migração do shell para o novo local do contrato.

**Resultado mensurável**: 0 arquivos inesperados apagados; 0 pacotes parciais deixados para trás; 0 estruturas de teste criadas em aplicação sem pasta de testes; falha com mensagem clara.

**Aceite**: cenário com arquivos pré-existentes e pacote divergente termina em falha, mantém os arquivos pré-existentes e remove só o que o parcial acabou de gerar.

**Acceptance Scenarios**:

1. **Given** uma aplicação com pacote A, **When** o parcial é executado com pacote B, **Then** a execução falha com mensagem clara.
2. **Given** arquivos pré-existentes na aplicação, **When** a falha acontece, **Then** os arquivos pré-existentes permanecem intactos.
3. **Given** o pacote divergente, **When** a limpeza termina, **Then** os 4 arquivos principais e os 10 de contrato gerados na execução não existem e os diretórios vazios foram removidos.
4. **Given** uma aplicação sem pasta de testes, **When** o parcial é executado, **Then** a execução falha e os arquivos gerados são removidos.

---

### User Story 9 - Fase 9 — Migração do shell para o contrato por funcionalidade (Priority: P9)

Como mantenedor do gerador, quando o local do contrato muda, quero alinhar o caminho completo ao novo local e atualizar o que é corrente, para que os dois caminhos falem a mesma língua sem reescrever a história.

**Why this priority**: deixar o shell no caminho antigo criaria dois padrões de contrato e quebraria a Fase 3 antes de ela começar.

**Independent Test**: gerar o shell, conferir o contrato no novo local, rodar suítes e fixtures e comparar a documentação histórica.

**Objetivo**: alinhar o caminho completo ao novo local do contrato, sem alterar a documentação histórica.

**O que entra**:

- Persistência do contrato, geração dos testes de esquema e retenção do pacote no shell.
- Leitura do contrato.
- Suítes e fixtures.
- README e documentação corrente.
- Comentário da opção do caminho do contrato.

**O que fica para a fase seguinte**: a validação de entrada do parcial.

**Resultado mensurável**: fixture de contrato com 43 testes verde no novo local; 0 referências ao caminho antigo no código e na documentação corrente; arquivos históricos inalterados.

**Aceite**: gerar o shell e conferir o contrato no local por funcionalidade; rodar as suítes e fixtures; comparar a documentação histórica e verificar que não mudou.

**Acceptance Scenarios**:

1. **Given** o shell com 1 funcionalidade, **When** o contrato é gerado, **Then** ele aparece no local por funcionalidade.
2. **Given** as suítes e fixtures, **When** elas rodam, **Then** terminam verdes, incluindo os 43 testes da fixture de contrato.
3. **Given** a documentação histórica, **When** a migração termina, **Then** ela permanece inalterada.
4. **Given** o código e a documentação corrente, **When** eles são procurados, **Then** 0 referências ao caminho antigo aparecem.

---

### User Story 10 - Fase 10 — Validação de entrada e acionamento seguro (Priority: P10)

Como operador, quando informo um nome de pacote de entidade inválido, quero uma falha clara com limpeza, para corrigir a entrada sem deixar resíduo.

**Why this priority**: nomes com pontos quebram o conjunto de arquivos empacotado. Validar cedo evita depuração confusa.

**Independent Test**: executar o parcial com nome inválido e com nome válido e comparar resultado, limpeza e quantidade de pacotes.

**Objetivo**: rejeitar entradas que quebram a geração parcial e orientar o operador.

**O que entra**:

- entity_package_name como nome simples, sem pontos, no formato ^[a-z][a-z0-9_]*$.
- Identificador sentinela.
- Atributos customizados informados explicitamente.
- Mensagens claras de erro.

**O que fica para a fase seguinte**: as suítes do parcial e a fixture.

**Resultado mensurável**: nome com ponto falha com limpeza e mensagem clara; nome simples passa; 1 pacote por execução válida.

**Aceite**: tentar um nome inválido e conferir a falha e a limpeza; repetir com um nome válido e conferir 1 pacote.

**Acceptance Scenarios**:

1. **Given** entity_package_name com ponto, **When** o parcial roda, **Then** falha com mensagem clara e remove o que gerou.
2. **Given** entity_package_name simples, **When** o parcial roda, **Then** gera exatamente 1 pacote.
3. **Given** a ausência de atributos customizados informados, **When** o parcial roda, **Then** usa o padrão enable_custom_entity_attributes=false.

---

### User Story 11 - Fase 11 — Suítes do parcial e fixture própria (Priority: P11)

Como mantenedor do gerador, quando altero o parcial, quero verificações automáticas e um cenário fixo que me avisem de regressões, para evoluir sem medo.

**Why this priority**: sem suítes, cada mudança futura pode quebrar o descritor, a guarda ou o caminho do contrato sem ninguém perceber.

**Independent Test**: rodar as suítes e a fixture do parcial isoladamente e conferir sucesso e contagens esperadas.

**Objetivo**: proteger o contrato do parcial com verificações automáticas e um cenário fixo.

**O que entra**:

- Suítes que conferem o descritor (9 opções e 2 conjuntos de arquivos).
- Verificação do POM mínimo.
- Verificação da guarda de pacote.
- Verificação da derivação do caminho.
- Verificação da geração de uma segunda funcionalidade.
- Fixture com contagens esperadas.

**O que fica para a fase seguinte**: o teste ponta a ponta combinado, a integração contínua e a documentação corrente.

**Resultado mensurável**: todas as suítes do parcial verdes; fixture gera o número esperado de arquivos e pacotes.

**Aceite**: rodar as suítes e a fixture isoladamente e obter sucesso; uma mudança indevida no descritor ou na guarda faz a verificação falhar.

**Acceptance Scenarios**:

1. **Given** o módulo do parcial, **When** as suítes rodam, **Then** todas terminam verdes.
2. **Given** a fixture, **When** ela roda, **Then** as contagens de arquivos e pacotes coincidem com o esperado.
3. **Given** uma alteração indevida no descritor ou na guarda, **When** as suítes rodam, **Then** a verificação falha.

---

### User Story 12 - Fase 12 — Teste ponta a ponta, integração contínua e documentação corrente (Priority: P12)

Como mantenedor do gerador, quando a Fase 2 termina, quero um cenário completo protegido pela integração contínua e uma documentação coerente, para que a entrega seja confiável e reutilizável.

**Why this priority**: é a fase de fechamento. Ela transforma as peças em uma entrega verificável de ponta a ponta e evita que a próxima pessoa aprenda o caminho errado.

**Independent Test**: executar o cenário combinado e conferir as duas rotas respondendo, a árvore intacta e a integração contínua verde.

**Objetivo**: provar o fluxo completo numa aplicação real e manter a entrega protegida e documentada.

**O que entra**:

- Geração do shell com 1 funcionalidade.
- Instalação do parcial.
- Inclusão de 1 segunda funcionalidade.
- Autenticação desligada e pasta de testes ligada.
- Teste de fumaça embutido que inicia a aplicação em porta aleatória e chama as rotas /api/clientes e /api/produtos.
- Integração contínua que instala o módulo, roda as suítes do parcial e o teste ponta a ponta.
- Cobertura do gate restrita ao código principal do shell.
- README, documentação de inferência de opções e comentário da opção do contrato atualizados.

**O que fica para a fase seguinte**: não há fase seguinte nesta especificação; a Fase 3 do roadmap permanece fora.

**Resultado mensurável**: 1 pacote novo; 0 aplicações, 0 descritores de build e 0 autenticações duplicadas; árvore da aplicação intacta; testes verdes; as duas rotas respondem; integração contínua verde.

**Aceite**: executar o cenário combinado do início ao fim e obter as duas rotas respondendo com uma única aplicação e um único descritor de build; conferir que a documentação corrente descreve o novo local do contrato.

**Acceptance Scenarios**:

1. **Given** o shell com 1 funcionalidade, **When** o parcial acrescenta a segunda, **Then** existe 1 pacote novo e 0 duplicações de aplicação, POM, entrada, configuração, rotas compartilhadas ou autenticação.
2. **Given** a aplicação com duas funcionalidades e autenticação desligada, **When** o teste de fumaça roda em porta aleatória, **Then** /api/clientes e /api/produtos respondem.
3. **Given** a árvore da aplicação, **When** ela é comparada com a versão anterior à segunda geração, **Then** só o pacote novo e o contrato novo aparecem.
4. **Given** a integração contínua, **When** o fluxo completo roda, **Then** instalação, suítes do parcial e teste ponta a ponta terminam verdes.
5. **Given** a documentação corrente, **When** ela é lida, **Then** descreve o novo local do contrato e o uso do parcial.

---

### Edge Cases

- O pacote da nova funcionalidade já existe na aplicação: a geração falha sem sobrescrever nenhum arquivo existente.
- O pacote base informado diverge do pacote da entrada da aplicação: a guarda falha e remove apenas o que a execução gerou.
- A entrada da aplicação não existe: a guarda trata como pacote ausente e falha.
- entity_package_name contém ponto: a validação falha e limpa os arquivos gerados.
- O contrato não informa Long:id: o teste TechnicalIdMappingTest do pacote da funcionalidade falha, conforme FR-012 e FR-042.
- A pasta de testes da aplicação está desligada: o parcial falha com mensagem clara e limpa o que gerou, sem criar estrutura de testes.
- A autenticação está desligada na aplicação: o parcial não gera autenticação nova e não recria chaves.
- A geração é repetida com o mesmo nome de entidade: a segunda execução falha por arquivo existente.
- O módulo do parcial está desatualizado no repositório local de artefatos: uma reinstalação limpa deve ser confirmada antes de culpar o código.
- Uma funcionalidade anterior tem contrato no local antigo: a migração do shell não altera projetos já gerados; apenas o shell passa a gerar no local novo.
- Um teste de fumaça encontra a porta ocupada: a porta aleatória evita o conflito.
- Uma pasta não corresponde ao pacote declarado: a verificação de correspondência entre a pasta e o package falha.
- A documentação histórica é editada por engano: a migração deve ser revertida e limitada à documentação corrente.
- A aplicação é compilada nas duas versões de linguagem declaradas: as duas compilações devem passar.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: Cada execução do gerador parcial MUST acrescentar exatamente 1 pacote de funcionalidade à aplicação existente.
- **FR-002**: O gerador parcial MUST NOT criar aplicação, descritor de build, entrada, configuração, rotas compartilhadas ou autenticação.
- **FR-003**: A infraestrutura compartilhada e a autenticação do shell MUST permanecer intactas após a geração parcial.
- **FR-004**: O contrato MUST ter um local próprio por funcionalidade e MUST NOT ser compartilhado entre funcionalidades.
- **FR-005**: O gerador parcial MUST reutilizar as 9 opções existentes e MUST NOT introduzir opção nova.
- **FR-006**: O catálogo do shell MUST permanecer com 35 opções e 18 conjuntos de arquivos.
- **FR-007**: O gerador parcial MUST ser um artefato independente, com descritor próprio e build próprio.
- **FR-008**: O descritor do parcial MUST ser marcado como parcial e MUST declarar os dois conjuntos de arquivos, um principal e um de teste, ambos filtrados e empacotados.
- **FR-009**: As 9 opções reutilizadas MUST ser entity_name, entity_package_name, enable_custom_entity_attributes, custom_entity_attributes_list, custom_entity_attribute_imports, contract_enum_definitions, contract_nested_type_definitions, entity_contract_file_path e enable_lombok_support.
- **FR-010**: Os valores padrão do parcial MUST espelhar os do shell, inclusive enable_custom_entity_attributes=false.
- **FR-011**: O conjunto principal MUST gerar entidade, CRUD e endpoints; MUST NOT gerar peças de autenticação nem testes.
- **FR-012**: O conjunto de teste MUST gerar os 10 arquivos de contrato e MUST NOT gerar outros testes.
- **FR-013**: A funcionalidade gerada MUST NOT conter pasta de configuração.
- **FR-014**: Os nomes das pastas do código gerado MUST coincidir com os nomes dos pacotes (exemplo: o pacote it.e2e.cliente fica em src/main/java/it/e2e/cliente).
- **FR-015**: O POM mínimo mesclado MUST conter apenas modelVersion, coordenadas e packaging; MUST NOT trazer propriedades, dependências, seções de build, perfis ou relatórios do módulo.
- **FR-016**: O POM de build do módulo MUST ficar separado e MUST NOT vazar para a aplicação.
- **FR-017**: O pós-processador do parcial MUST trabalhar a partir da raiz do diretório de saída e MUST NOT depender da opção de pasta de testes.
- **FR-018**: O log do pós-processamento do parcial MUST ser controlado pela função própria do parcial.
- **FR-019**: O parcial MUST ler a entrada da aplicação e comparar o pacote encontrado com o pacote informado.
- **FR-020**: Em divergência ou ausência de pacote, o parcial MUST falhar e MUST remover apenas os 4 arquivos principais e os 10 arquivos de contrato gerados na execução.
- **FR-021**: A limpeza MUST remover diretórios vazios e MUST NOT apagar arquivos inesperados; a regra vale para os gatilhos de FR-020, FR-028 e FR-043.
- **FR-022**: A leitura do contrato MUST ser relativa ao próprio pacote da funcionalidade.
- **FR-023**: A derivação do caminho do contrato MUST ser única e compartilhada por persistência, testes de esquema e retenção do pacote.
- **FR-024**: O shell MUST passar a gerar e ler o contrato no local por funcionalidade.
- **FR-025**: As suítes e fixtures do shell MUST ser atualizadas ao novo local do contrato e MUST NOT referenciar o caminho antigo.
- **FR-026**: A documentação corrente MUST ser atualizada; a documentação histórica MUST permanecer inalterada.
- **FR-027**: entity_package_name MUST ser um nome simples, sem pontos, no formato ^[a-z][a-z0-9_]*$.
- **FR-028**: Nome de pacote de entidade inválido MUST produzir falha clara e limpeza dos arquivos gerados.
- **FR-029**: O acionamento do parcial MUST apontar para a raiz da aplicação e MUST usar um identificador sentinela para forçar o modo raiz.
- **FR-030**: Os atributos customizados MUST ser informados explicitamente, e a ausência deles MUST usar enable_custom_entity_attributes=false.
- **FR-031**: O suporte a lombok MUST ser declarado; com lombok desligado, a entidade MUST ter métodos de acesso explícitos.
- **FR-032**: O cenário combinado MUST gerar o shell com 1 funcionalidade, instalar o parcial e acrescentar 1 segunda funcionalidade.
- **FR-033**: O teste de fumaça MUST iniciar a aplicação em porta aleatória e MUST chamar as rotas /api/clientes e /api/produtos.
- **FR-034**: A integração contínua MUST instalar o módulo do parcial, rodar as suítes do parcial e o cenário combinado.
- **FR-035**: O gate de cobertura MUST cobrir apenas o código principal do shell e MUST NOT incluir o módulo do parcial.
- **FR-036**: Todas as suítes e fixtures MUST terminar verdes.
- **FR-037**: A aplicação gerada MUST compilar com java_version=17 e com java_version=21.
- **FR-038**: O comportamento atual do CRUD e da autenticação MUST ser preservado.
- **FR-039**: Projetos já gerados MUST NOT ser migrados nem alterados por esta feature.
- **FR-040**: A feature MUST NOT antecipar a Fase 3 do roadmap (fonte única dos modelos) nem a Fase 4 (oráculo de paridade entre caminho completo e parcial).
- **FR-041**: A feature MUST NOT entregar C1 (topologia em que cada parte é uma biblioteca separada), geração de múltiplas funcionalidades por execução ou migração de aplicações.
- **FR-042**: A fixture de contrato MUST permanecer com 43 testes verdes após a migração do shell.
- **FR-043**: Quando a aplicação de destino não tiver pasta de testes, o parcial MUST falhar com mensagem que informe a ausência da pasta e MUST remover apenas os arquivos que gerou.

### Key Entities

- **Aplicação C2 existente**: aplicação única com um descritor de build, infraestrutura no pacote base e uma ou mais funcionalidades em pacotes próprios; é o alvo do gerador parcial.
- **Gerador parcial**: artefato independente que acrescenta uma funcionalidade a uma aplicação existente, sem recriar a base.
- **Descritor parcial**: configuração do gerador parcial, marcada como parcial, com 9 opções reutilizadas e 2 conjuntos de arquivos.
- **Opção reutilizada**: escolha do catálogo do shell que o parcial aceita com o mesmo nome e o mesmo padrão.
- **Conjunto de arquivos**: grupo de arquivos copiados numa geração; o parcial tem um principal e um de teste.
- **Contrato por funcionalidade**: descrição dos dados e das escolhas de uma funcionalidade, guardada no pacote de teste daquela funcionalidade.
- **Guarda de pacote**: verificação que compara o pacote da aplicação com o pacote pedido e desfaz a geração em caso de divergência.
- **Pós-processador do parcial**: programa que ajusta a aplicação depois da cópia, a partir da raiz do diretório de saída.
- **Suíte do parcial**: conjunto de verificações automáticas do módulo parcial.
- **Fixture**: cenário de teste fixo com uma combinação de opções e contagens esperadas.
- **Teste ponta a ponta**: verificação do fluxo completo, da geração do shell à resposta das duas rotas.
- **Shell**: estrutura inicial comum gerada pelo caminho completo, usada como ponto de partida do parcial.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 100% das execuções de aceite acrescentam 1 pacote de funcionalidade e 0 aplicações, 0 descritores de build e 0 autenticações novas.
- **SC-002**: 0 ocorrências de infraestrutura compartilhada duplicada após a geração parcial.
- **SC-003**: 9 de 9 opções reutilizadas declaradas; 0 opções novas; 35 de 35 opções e 18 de 18 conjuntos de arquivos do shell preservados.
- **SC-004**: 1 POM na aplicação e 0 seções de build do módulo vazadas.
- **SC-005**: 10 de 10 arquivos de contrato no local por funcionalidade e 0 no local compartilhado antigo.
- **SC-006**: 1 derivação de caminho e 0 caminhos divergentes entre os três consumidores.
- **SC-007**: 0 arquivos inesperados apagados pela guarda e 0 resíduos após falha.
- **SC-008**: 100% das suítes e fixtures verdes, incluindo os 43 testes da fixture de contrato.
- **SC-009**: 0 referências ao caminho antigo do contrato no código e na documentação corrente.
- **SC-010**: 0 alterações na documentação histórica.
- **SC-011**: 100% das execuções válidas geram 1 pacote; 100% das inválidas falham com mensagem clara e limpeza.
- **SC-012**: As rotas /api/clientes e /api/produtos respondem no cenário combinado.
- **SC-013**: A integração contínua fica verde no fluxo completo.
- **SC-014**: 2 de 4 fases do roadmap permanecem não executadas: as Fases 3 e 4; a Fase 1 já foi entregue e a Fase 2 é esta feature.
- **SC-015**: 0 projetos já gerados migrados.

## Assumptions

- A Fase 1 do roadmap está entregue no commit 765dfa9 (merge do PR #15), com uma aplicação C2, um descritor de build, a infraestrutura no pacote base e a primeira funcionalidade como pacote.
- Existe uma aplicação C2 com pelo menos 1 funcionalidade para receber a nova.
- O módulo parcial é independente e é construído e instalado separadamente do build principal.
- O parcial exige que a aplicação de destino tenha pasta de testes; o cenário de aceite usa a pasta ligada e o parcial não muda essa escolha.
- O contrato de referência do cenário combinado inclui Long:id e String:nome, com atributos customizados informados explicitamente.
- O ambiente consegue instalar e executar o gerador e compilar a aplicação gerada nas duas versões de linguagem declaradas.
- A documentação histórica inclui specs arquivadas, specs de ciclos anteriores, contratos antigos e registros de bugs; ela não é reescrita nesta feature.
- A Fase 3 (fonte única dos modelos) e a Fase 4 (oráculo de paridade) ficam para ciclos futuros e não são antecipadas.
- C1, geração de múltiplas funcionalidades por execução e migração de projetos já gerados permanecem fora do escopo.
- A alternativa "gerar uma aplicação completa em pasta temporária e copiar o resultado" não é mecanismo de produção; fica reservada ao oráculo de teste da Fase 4.
- Nenhuma fase é tratada como MVP além da Fase 1 desta especificação; as demais entregam incrementos próprios.

## Out of Scope

- Fase 3 do roadmap: fonte única dos modelos entre caminho completo e parcial.
- Fase 4 do roadmap: oráculo de paridade completo × parcial.
- C1, a topologia em que cada parte é uma biblioteca separada.
- Geração de múltiplas funcionalidades por execução.
- Migração ou alteração de aplicações já geradas.
- Opções novas ou alteração das 35 opções e dos 18 conjuntos de arquivos.
- Alteração da documentação histórica.
- Alteração do comportamento atual do CRUD e da autenticação.
- "Aplicação completa em pasta temporária e cópia" como mecanismo de produção.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Roadmap | Plano de longo prazo em etapas; exemplo: Fase 1, Fase 2, Fase 3. | Contexto; Assumptions |
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica. | Título; Fase 1 |
| C2 | Topologia de monolito modular em que cada parte é um pacote dentro da mesma aplicação. | Título; Fase 1 |
| C1 | Topologia em que cada parte é uma biblioteca separada. | Out of Scope |
| Funcionalidade (feature) | Parte do produto que entrega um comportamento de negócio; exemplo: cadastro de cliente. | Fases 1 a 12 |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica; exemplo: o pacote de clientes. | Fase 1 |
| Pacote base | Prefixo dos pacotes da aplicação; exemplo: br.com.petshopfeliz. | Fase 5; Fase 8 |
| Descritor de build | Arquivo que declara como o projeto é compilado e empacotado; exemplo: o POM. | Fase 1; Fase 3 |
| Autenticação | Processo de provar quem é o usuário; exemplo: entrar com usuário e senha. | Fase 1; Fase 4 |
| Contrato | Descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade. | Fase 5 |
| Opção (flag) | Escolha passada ao gerador para ligar ou desligar uma capacidade; exemplo: ligar ou desligar a autenticação. | Fase 2 |
| Catálogo | Lista de opções e conjuntos de arquivos que o gerador conhece; exemplo: as 35 opções do shell. | Fase 2 |
| Conjunto de arquivos (fileset) | Grupo de arquivos que o gerador copia junto; exemplo: o grupo de arquivos de configuração. | Fase 1 |
| Pós-processador | Programa que ajusta o projeto depois da geração; exemplo: o programa que apaga pastas quando uma opção está desligada. | Fase 7 |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: um cenário com autenticação ligada. | Fase 11 |
| Suíte de verificação | Conjunto de verificações automáticas que interrompem a construção quando uma regra é violada. | Fase 11 |
| Oráculo de teste | Referência usada para comparar resultados; exemplo: gerar o app completo para conferir o parcial. | Assumptions |
| Paridade | Igualdade de resultado entre dois caminhos de geração. | Out of Scope |
| Shell (casca) | Estrutura inicial comum de uma aplicação, antes de receber novas funcionalidades. | Fase 1; Fase 12 |
| Módulo independente | Parte do gerador que é construída e instalada sozinha, sem depender do build principal. | Fase 1 |
| Coordenadas do artefato | Grupo, artefato e versão que identificam o molde; exemplo: com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT. | Fase 1 |
| Identificador sentinela | Nome inexistente usado só para forçar o modo raiz da geração. | Fase 1; Fase 10 |
| MVP | Minimum Viable Product: menor versão que entrega valor; exemplo: a primeira fatia ponta a ponta. | Fase 1 |
| Lombok | Biblioteca que gera getters e setters automaticamente; exemplo: evita escrever à mão os métodos de acesso. | Fase 2; Fase 4 |
| Enum | Lista fechada de valores; exemplo: status ATIVO ou INATIVO. | Fase 4 |
| CRUD | Create, Read, Update, Delete: criar, ler, atualizar e apagar registros. | Fase 4; Fase 12 |
| API | Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro. | Fase 1 |
| JSON | JavaScript Object Notation: formato de texto para dados estruturados. | Fase 5 |
| Rota | Endereço que a aplicação expõe para receber chamadas; exemplo: /api/clientes. | Fase 12 |
| Integração contínua (CI) | Rotina automática que constrói e testa o projeto a cada mudança. | Fase 12 |
| Gate de cobertura | Verificação automática que exige uma porcentagem mínima de código testado. | Fase 12 |
| Documentação histórica | Registros de ciclos antigos que não devem ser reescritos; exemplo: specs arquivadas. | Fase 9 |
