# Feature Specification: Fonte Única dos Modelos entre Shell e Parcial

**Feature Branch**: `021-c2-modular-monolith-domain-part3-single-source-templates`

**Created**: 2026-12-04

**Status**: Draft

**Input**: User description: "Fase 3 do roadmap: uma fonte única para os 14 modelos entre o shell e o parcial, com guarda contra divergência, documentação e suítes atualizadas; 7 fases; sem opção nova, sem migração e sem mudança de comportamento."

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Contrato de Transformação da Entidade (Priority: P1)

Como mantenedor do gerador, quando o parcial precisa usar os modelos do shell, quero uma regra fixa que derive os 14 modelos e transforme somente a entidade, para que os dois caminhos não mantenham cópias manuais.

**Why this priority**: é a primeira fatia porque define o que é copiado e o que é transformado. Sem ela, o build do parcial não tem uma fonte confiável e as fases seguintes não podem ser demonstradas.

**Independent Test**: executar a derivação em um diretório temporário e conferir 14 modelos, 13 byte a byte (comparação exata, caractere por caractere) idênticos e a entidade sem os campos de usuário e senha.

**Objetivo**: definir a regra fixa (contrato de transformação) que deriva os 14 modelos da origem do shell, incluindo a transformação da entidade que remove os trechos de autenticação e ajusta a condição dos acessórios.

**O que entra**:

- Identificação dos 14 modelos compartilhados: 4 modelos principais e 10 modelos de contrato.
- Regra de derivação que copia 13 modelos sem alteração e transforma somente a entidade.
- Remoção dos dois blocos de autenticação da entidade: campos e construtor (trecho que cria o objeto com os dados iniciais); métodos de acesso de usuário e senha.
- Reescrita da condição dos acessórios (regra que decide quando os métodos de acesso são gerados) para a regra do parcial.
- Validação explícita dos trechos obrigatórios da origem, com falha clara se algum deles desaparecer.
- Garantia de que a entidade derivada preserva a convenção de linha final (a última quebra de linha do arquivo) do parcial.

**O que fica para a fase seguinte**: fazer o build do parcial executar essa derivação e empacotar o resultado.

**Resultado mensurável**: 1 regra de derivação; 14 modelos derivados; 13 byte a byte idênticos à origem; 1 entidade derivada sem os campos de usuário e senha; 0 cópias manuais.

**Aceite**: uma execução da derivação produz os 14 arquivos; a remoção ou a alteração de um trecho obrigatório faz a derivação falhar; a saída do shell permanece inalterada.

**Acceptance Scenarios**:

1. **Given** a origem do shell com os 14 modelos, **When** a derivação é executada, **Then** 14 arquivos são produzidos.
2. **Given** a origem com um trecho obrigatório removido, **When** a derivação é executada, **Then** ela falha com mensagem clara.
3. **Given** a entidade derivada, **When** ela é comparada com a entidade do shell, **Then** apenas os dois blocos de autenticação e a condição dos acessórios diferem.
4. **Given** a geração do shell, **When** a fase termina, **Then** a saída do shell permanece inalterada.

---

### User Story 2 - Fase 2 — Build do Parcial Consome a Fonte (Priority: P2)

Como operador, quando construo o parcial, quero que o artefato (produto final do build) já traga os 14 modelos derivados do shell, para não depender de cópias locais nem de uma etapa manual.

**Why this priority**: é a fase que transforma a regra em produto. O artefato do parcial passa a carregar os modelos certos e a fase seguinte pode testar o que o build realmente entrega.

**Independent Test**: fazer um build limpo do parcial, inspecionar o artefato e conferir 14 modelos, o leitor do contrato com a forma do shell e a entidade sem os campos de usuário e senha.

**Objetivo**: fazer o build do parcial derivar os 14 modelos da origem do shell e incluí-los no artefato do parcial, sem depender das cópias locais.

**O que entra**:

- Etapa de derivação no build do parcial, antes do empacotamento.
- Artefato do parcial com os 14 modelos derivados, sem depender das cópias locais.
- Leitor do contrato na forma de localização do shell.
- Entidade derivada sem os campos de usuário e senha.

**O que fica para a fase seguinte**: fazer o arnês de teste (harness: programa que monta o ambiente de teste e entrega os arquivos a serem verificados) e o portão de verificação lerem a fonte derivada.

**Resultado mensurável**: build limpo do parcial verde; 14 modelos no artefato; 0 dependência de cópias locais; leitor do contrato com a forma do shell; entidade sem os campos de usuário e senha.

**Aceite**: o build limpo do parcial passa; a inspeção do artefato mostra 14 modelos; o leitor do contrato do artefato usa a forma do shell; a entidade não contém os campos de usuário e senha.

**Acceptance Scenarios**:

1. **Given** a origem do shell disponível, **When** o build limpo do parcial é executado, **Then** o build passa e o artefato contém 14 modelos.
2. **Given** o artefato do parcial, **When** o leitor do contrato é inspecionado, **Then** ele usa a forma de localização do shell.
3. **Given** o artefato do parcial, **When** a entidade é inspecionada, **Then** ela não contém os campos de usuário e senha.
4. **Given** as cópias locais ainda presentes na árvore, **When** o artefato é construído, **Then** ele usa os modelos derivados, não as cópias.

---

### User Story 3 - Fase 3 — Harness Lê a Fonte Sincronizada (Priority: P3)

Como mantenedor do gerador, quando escrevo os testes do parcial, quero que o arnês de teste leia os modelos derivados, para testar o que o build realmente entrega.

**Why this priority**: sem isso, os testes continuariam lendo as cópias locais e não pegariam a mudança. A fase garante que a verificação acompanhe a fonte única.

**Independent Test**: chamar o arnês para a entidade e para o leitor do contrato e conferir os arquivos derivados; conferir que o POM (Project Object Model: arquivo que declara como o projeto é compilado e empacotado) mínimo continua acessível.

**Objetivo**: fazer o arnês de teste ler os modelos derivados, mantendo o acesso aos recursos próprios do parcial, inclusive o POM mínimo.

**O que entra**:

- Acesso aos 14 modelos derivados pela mesma regra da Fase 1.
- Cache (guarda temporária do resultado para não repetir o trabalho) do diretório derivado.
- Acesso separado aos recursos próprios do parcial.
- Comentário e documentação do arnês atualizados.

**O que fica para a fase seguinte**: fazer o portão de verificação dos modelos usar o arnês novo.

**Resultado mensurável**: o arnês retorna a entidade transformada e o leitor do contrato do shell; os recursos próprios continuam acessíveis; 0 leitura de cópias locais.

**Aceite**: a chamada do arnês para a entidade retorna o arquivo transformado; o POM mínimo continua sendo lido; nenhum teste depende de cópia local.

**Acceptance Scenarios**:

1. **Given** a fonte derivada, **When** o arnês é chamado para a entidade, **Then** ele retorna o arquivo transformado.
2. **Given** o parcial, **When** o arnês é chamado para o POM mínimo, **Then** o recurso próprio continua acessível.
3. **Given** a árvore com cópias locais, **When** o arnês é usado, **Then** ele não lê essas cópias.

---

### User Story 4 - Fase 4 — Template Gate do Parcial (Priority: P4)

Como mantenedor do gerador, quando o portão de verificação dos modelos (template gate: checagem automática dos modelos do parcial) roda, quero que ele leia a fonte derivada e afirme a unificação do leitor do contrato, para que a mudança não enfraqueça as verificações de comportamento.

**Why this priority**: é a fase que alinha a verificação ao novo consumo e evita que o teste passe por ler a cópia antiga.

**Independent Test**: rodar o portão e conferir que os 14 modelos vêm da fonte derivada, que o leitor do contrato usa a forma do shell e que as verificações de comportamento continuam ativas.

**Objetivo**: atualizar o portão de verificação dos modelos do parcial para ler os 14 modelos da fonte derivada e afirmar a unificação do leitor do contrato, sem enfraquecer as verificações de comportamento.

**O que entra**:

- Leitura dos 14 modelos pelo arnês novo.
- Verificação do leitor do contrato com a forma do shell.
- Manutenção da verificação de ausência dos campos de usuário e senha.
- Manutenção da verificação do método de acesso do identificador com atributos customizados (campos adicionais definidos pelo usuário) desligados.
- Comentário de abertura do teste atualizado.

**O que fica para a fase seguinte**: remover as cópias locais e instalar a guarda de divergência.

**Resultado mensurável**: portão verde; 14 modelos lidos da fonte derivada; leitor do contrato com a forma do shell; verificações de comportamento preservadas.

**Aceite**: o portão passa; a verificação do leitor do contrato usa a forma do shell; as verificações de ausência dos campos de usuário e senha e do método de acesso do identificador continuam ativas; nenhuma verificação é removida para acomodar a mudança.

**Acceptance Scenarios**:

1. **Given** a fonte derivada, **When** o portão roda, **Then** ele lê os 14 modelos e passa.
2. **Given** o leitor do contrato derivado, **When** o portão verifica a localização, **Then** ele exige a forma do shell.
3. **Given** uma entidade com campos de usuário e senha, **When** o portão roda, **Then** ele falha.
4. **Given** uma verificação de comportamento removida, **When** o portão é revisado, **Then** a remoção é rejeitada.

---

### User Story 5 - Fase 5 — Remoção das Cópias e Guarda de Divergência (Priority: P5)

Como mantenedor do gerador, quando a fonte única já está em uso, quero remover as 14 cópias locais e instalar uma guarda, para que uma cópia ou uma transformação extra não volte sem ser notada.

**Why this priority**: é a fase que fecha a duplicação e cria a proteção contra regressão. Sem ela, a fonte única pode ser desfeita por uma cópia futura.

**Independent Test**: conferir 0 modelos locais, 14 derivados, 13 idênticos, a entidade normalizada e o leitor do contrato idêntico; simular uma cópia e conferir que a guarda falha.

**Objetivo**: remover os 14 modelos locais do parcial e instalar uma guarda que falha se uma cópia voltar ou se a transformação divergir.

**O que entra**:

- Remoção dos 14 modelos locais da fonte do parcial.
- 0 modelos locais na fonte do parcial.
- Guarda que verifica 0 cópias, 14 modelos derivados, 13 byte a byte idênticos, entidade normalizada (2 blocos removidos e condição reescrita) e leitor do contrato idêntico ao do shell.
- Verificação opt-in (modo ativado só quando pedido explicitamente) do artefato instalado com 14 modelos.
- Remoção dos diretórios vazios.

**O que fica para a fase seguinte**: liberar a documentação da fonte única no teste de consistência.

**Resultado mensurável**: 0 cópias locais; 14 modelos derivados; 13 idênticos; 1 entidade normalizada; 1 leitor do contrato idêntico; a guarda falha antes da remoção e passa depois; uma cópia extra ou uma transformação extra faz a guarda falhar.

**Aceite**: a pasta de modelos do parcial só tem o POM mínimo; o build ainda empacota 14 modelos; a guarda detecta a cópia antes e a ausência depois; uma cópia ou uma transformação extra faz a guarda falhar.

**Acceptance Scenarios**:

1. **Given** a árvore antes da remoção, **When** a guarda roda, **Then** ela falha por encontrar as 14 cópias.
2. **Given** a árvore final, **When** a guarda roda, **Then** ela passa com 0 cópias e 14 modelos derivados.
3. **Given** uma cópia local recolocada, **When** a guarda roda, **Then** ela falha.
4. **Given** uma transformação extra na entidade, **When** a guarda roda, **Then** ela falha.
5. **Given** o artefato instalado, **When** a verificação opt-in roda, **Then** ela encontra 14 modelos.

---

### User Story 6 - Fase 6 — Liberação da Documentação no Teste (Priority: P6)

Como mantenedor do gerador, quando a documentação da fonte única for publicada, quero que o teste de consistência permita o termo, para que o README possa explicar a mudança.

**Why this priority**: é a fase que remove o bloqueio documental sem liberar a antecipação da Fase 4 do roadmap.

**Independent Test**: rodar o teste de consistência (verificação automática que compara o README com as regras de documentação) com o README atual e conferir que ele passa; inserir "Fase 4" (Fase 4 do roadmap) ou "oráculo de paridade" e conferir que ele falha.

**Objetivo**: permitir que a documentação da fonte única seja publicada, mantendo proibida a antecipação da Fase 4 do roadmap e do oráculo de paridade.

**O que entra**:

- Remoção da proibição do termo "fonte única de modelos" no teste de consistência.
- Manutenção das proibições do termo "Fase 4" (Fase 4 do roadmap) e de "oráculo de paridade".
- README ainda sem a seção `Archetype Parcial` da Fase 3 do roadmap.

**O que fica para a fase seguinte**: documentar a fonte única no README.

**Resultado mensurável**: teste verde com o README atual; o termo "fonte única de modelos" é permitido; o termo "Fase 4" (Fase 4 do roadmap) e "oráculo de paridade" continuam proibidos.

**Aceite**: o teste passa sem alterar o README; inserir "Fase 4" (Fase 4 do roadmap) ou "oráculo de paridade" ainda faz o teste falhar.

**Acceptance Scenarios**:

1. **Given** o README atual, **When** o teste de consistência roda, **Then** ele passa.
2. **Given** o README com "fonte única de modelos", **When** o teste roda, **Then** ele passa.
3. **Given** o README com "Fase 4" (Fase 4 do roadmap), **When** o teste roda, **Then** ele falha.
4. **Given** o README com "oráculo de paridade", **When** o teste roda, **Then** ele falha.

---

### User Story 7 - Fase 7 — Documentação da Fonte Única (Priority: P7)

Como leitor da documentação, quando consulto o README, quero entender que os 14 modelos vêm de uma única origem e que existe guarda, para não procurar cópias que não existem mais.

**Why this priority**: é a fase de fechamento. A documentação passa a refletir o contrato verificado e encerra a feature.

**Independent Test**: ler a seção Archetype Parcial e conferir a fonte única, a transformação da entidade, a ausência de cópias e a guarda; rodar o teste de consistência.

**Objetivo**: documentar no README que os 14 modelos vêm de uma única origem, como a entidade é transformada e que existe guarda contra cópias.

**O que entra**:

- Item na seção Archetype Parcial com a origem única dos 14 modelos.
- Explicação da transformação da entidade e da ausência de cópias.
- Referência à guarda que detecta divergência.
- Texto sem menção à Fase 4 do roadmap ou ao oráculo de paridade.
- Terminologia simples e direta.

**O que fica para a fase seguinte**: não há fase seguinte; esta é a fase de fechamento.

**Resultado mensurável**: README documenta 1 origem, 14 modelos, 0 cópias, a transformação da entidade e a guarda; teste de consistência verde; 0 menções à Fase 4 do roadmap ou ao oráculo de paridade.

**Aceite**: a seção Archetype Parcial contém a fonte única e a guarda; o teste de consistência passa; a documentação histórica não muda; os portões de aceite passam.

**Acceptance Scenarios**:

1. **Given** o README final, **When** a seção Archetype Parcial é lida, **Then** ela contém a fonte única, a transformação da entidade e a guarda.
2. **Given** o README final, **When** "Fase 4" (Fase 4 do roadmap) ou "oráculo de paridade" é procurado, **Then** não há menção.
3. **Given** o teste de consistência, **When** ele roda, **Then** passa.
4. **Given** a documentação histórica, **When** a fase termina, **Then** ela permanece inalterada.

---

### Edge Cases

- A origem do shell não está disponível: a derivação falha com mensagem clara e não gera um artefato incompleto.
- A ordem shell → parcial é invertida: o build do parcial falha com mensagem clara.
- Um trecho obrigatório da origem desaparece: a derivação falha em vez de produzir uma entidade parcial.
- Uma cópia local volta: a guarda falha.
- Uma transformação extra aparece na entidade: a guarda falha.
- Um dos 13 modelos compartilhados diverge da origem: a guarda falha.
- O leitor do contrato continua na forma relativa: o portão de verificação falha.
- A entidade derivada mantém os campos de usuário e senha: o portão de verificação falha.
- O artefato instalado está desatualizado: a verificação opt-in falha; uma reinstalação limpa deve ser confirmada antes de culpar o código.
- O build usa uma cópia antiga em cache: a verificação falha; a correção é rodar um build limpo.
- Um modelo desaparece do artefato: a contagem de 14 falha.
- O README menciona "Fase 4" (Fase 4 do roadmap) ou "oráculo de paridade": o teste de consistência falha.
- O README não documenta a fonte única: o aceite da Fase 7 falha.
- Uma opção nova é criada: os testes de catálogo falham.
- Um projeto já gerado é alterado: a restrição de não migração é violada.
- A saída do shell muda: as suítes de comportamento falham.
- A pasta de modelos do parcial contém outro modelo além do POM mínimo: a guarda falha.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: Os 14 modelos do parcial MUST ter uma única origem: a fonte do shell.
- **FR-002**: A derivação MUST ser determinística (a mesma origem produz sempre o mesmo resultado).
- **FR-003**: A derivação MUST copiar 13 modelos sem alteração e transformar somente a entidade.
- **FR-004**: A entidade derivada MUST remover exatamente os dois blocos de autenticação (campos e construtor; métodos de acesso de usuário e senha) e MUST reescrever a condição dos acessórios para a regra do parcial.
- **FR-005**: A derivação MUST validar os trechos obrigatórios da origem e MUST falhar com mensagem clara se algum deles estiver ausente.
- **FR-006**: A entidade derivada MUST preservar a convenção de linha final do parcial.
- **FR-007**: O build do parcial MUST executar a derivação antes do empacotamento.
- **FR-008**: O artefato do parcial MUST conter os 14 modelos derivados e MUST NOT depender das cópias locais.
- **FR-009**: O leitor do contrato do parcial MUST usar a mesma forma de localização do shell e MUST resolver o mesmo recurso.
- **FR-010**: O POM mínimo do parcial MUST permanecer na fonte do parcial; somente os 14 modelos MUST ser removidos.
- **FR-011**: O arnês de teste MUST ler os modelos derivados e MUST manter o acesso aos recursos próprios do parcial.
- **FR-012**: O arnês de teste MUST reutilizar o resultado da derivação, sem exigir cópia manual.
- **FR-013**: O portão de verificação dos modelos MUST ler os 14 modelos da fonte derivada.
- **FR-014**: O portão de verificação MUST afirmar a unificação do leitor do contrato com a forma do shell.
- **FR-015**: O portão de verificação MUST manter as verificações de ausência dos campos de usuário e senha e do método de acesso do identificador com atributos customizados desligados.
- **FR-016**: O portão de verificação MUST NOT remover ou enfraquecer uma verificação de comportamento para acomodar a mudança.
- **FR-017**: Os 14 modelos locais MUST ser removidos da fonte do parcial.
- **FR-018**: A guarda de divergência MUST verificar 0 cópias locais, 14 modelos derivados, 13 byte a byte idênticos, a entidade normalizada e o leitor do contrato idêntico ao do shell.
- **FR-019**: A guarda MUST falhar se uma cópia local voltar, se um modelo divergir ou se uma transformação extra aparecer.
- **FR-020**: A verificação opt-in do artefato instalado MUST encontrar 14 modelos.
- **FR-021**: A guarda MUST falhar na árvore anterior à remoção e MUST passar na árvore final, provando que detecta a cópia.
- **FR-022**: O teste de consistência do README MUST permitir o termo "fonte única de modelos".
- **FR-023**: O teste de consistência do README MUST continuar proibindo o termo "Fase 4" (Fase 4 do roadmap) e "oráculo de paridade".
- **FR-024**: O README MUST documentar a origem única dos 14 modelos, a transformação da entidade, a ausência de cópias e a guarda.
- **FR-025**: O README MUST NOT mencionar a Fase 4 do roadmap ou o oráculo de paridade.
- **FR-026**: O catálogo do shell MUST permanecer com 35 opções (flags: escolhas passadas ao gerador para ligar ou desligar uma capacidade) e 18 filesets (grupos de arquivos copiados juntos numa geração).
- **FR-027**: O catálogo do parcial MUST permanecer com 9 opções e 2 filesets.
- **FR-028**: Nenhuma opção nova MUST ser introduzida.
- **FR-029**: Nenhum projeto já gerado MUST ser migrado ou alterado.
- **FR-030**: A saída do shell MUST permanecer inalterada.
- **FR-031**: A saída do parcial MUST permanecer válida e MUST usar os modelos derivados em todas as partes compartilhadas com o shell.
- **FR-032**: O parcial MUST continuar como módulo separado (parte do gerador construída e instalada sozinha), construído e instalado depois do shell.
- **FR-033**: A guarda da Fase 3 do roadmap MUST ser de fonte e de modelos, não uma comparação byte a byte das saídas geradas.
- **FR-034**: A documentação histórica (registros de ciclos antigos que não devem ser reescritos) MUST permanecer inalterada.
- **FR-035**: As suítes e os portões de aceite declarados MUST ficar verdes: build raiz, instalação do shell, build e instalação do parcial, cenário combinado (teste que gera o shell e acrescenta uma segunda funcionalidade), fixtures (cenários de teste fixos com uma combinação de opções) e verificação opt-in do artefato instalado.
- **FR-036**: A feature MUST NOT entregar a Fase 4 do roadmap, o oráculo de paridade (referência que compara a saída do caminho completo com a do parcial), C1 (topologia em que cada parte é uma biblioteca separada), geração de múltiplas funcionalidades por execução, compartilhamento das 3 peças de autenticação do shell, unificação do POM mínimo com o POM do shell ou comparação byte a byte das saídas geradas.
- **FR-037**: A derivação MUST falhar com mensagem clara se a origem do shell não estiver disponível ou se a ordem shell → parcial for violada.
- **FR-038**: A integração contínua MUST instalar o shell e o parcial, MUST rodar as suítes e o cenário combinado e MUST manter os portões de aceite declarados verdes.

### Key Entities

- **Modelo compartilhado**: cada um dos 14 modelos que o parcial usa; 4 são principais e 10 são de contrato.
- **Contrato de transformação**: regra fixa que deriva os 14 modelos e transforma a entidade; 13 cópias e 1 transformação.
- **Origem única**: a fonte do shell de onde os 14 modelos são derivados.
- **Entidade derivada**: a entidade do shell sem os dois blocos de autenticação e com a condição dos acessórios do parcial.
- **Leitor do contrato**: parte do código gerado que localiza e lê o contrato da funcionalidade.
- **Parcial**: gerador que acrescenta uma funcionalidade a uma aplicação já existente.
- **Shell**: estrutura inicial comum da aplicação, usada como ponto de partida do parcial.
- **Guarda de divergência**: verificação automática que falha quando uma cópia ou uma transformação extra aparece.
- **Suíte de verificação**: conjunto de verificações automáticas que interrompem a construção quando uma regra é violada.
- **Documentação corrente**: README e demais documentos atuais que descrevem o produto.
- **Oráculo de paridade**: referência de comparação entre as saídas do caminho completo e do parcial; fica para a Fase 4 do roadmap.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 1 origem única; 14 modelos derivados; 13 byte a byte idênticos; 1 entidade normalizada.
- **SC-002**: 0 cópias locais dos 14 modelos na fonte do parcial.
- **SC-003**: 0 opções novas; 35 de 35 opções e 18 de 18 filesets do shell preservados; 9 de 9 opções e 2 de 2 filesets do parcial preservados.
- **SC-004**: 0 projetos já gerados migrados; 0 mudanças de comportamento; a saída do shell permanece inalterada.
- **SC-005**: A guarda falha quando uma cópia ou uma transformação extra é introduzida e passa na árvore final.
- **SC-006**: 100% das suítes, fixtures, do cenário combinado e dos portões de aceite declarados ficam verdes.
- **SC-007**: O README documenta a fonte única; 0 menções à Fase 4 do roadmap ou ao oráculo de paridade.
- **SC-008**: 0 alterações na documentação histórica.
- **SC-009**: O artefato do parcial contém 14 modelos; o leitor do contrato usa a forma do shell.
- **SC-010**: A guarda é de fonte e de modelos, não uma comparação byte a byte das saídas geradas.
- **SC-011**: As 7 fases são demonstráveis isoladamente, cada uma com resultado mensurável e aceite próprios.

## Assumptions

- A Fase 1 e a Fase 2 do roadmap estão entregues.
- O shell e o parcial são construídos no mesmo diretório de trabalho do projeto.
- A origem do shell está disponível antes do build do parcial; a ordem shell → parcial é obrigatória.
- São 14 modelos: 4 principais e 10 de contrato; no estado inicial, 12 são idênticos e 2 divergem.
- O shell é a origem única dos modelos.
- A guarda da Fase 3 do roadmap é de fonte e de modelos; a paridade byte a byte das saídas geradas é a Fase 4 do roadmap.
- Nenhum projeto já gerado é migrado ou alterado.
- A documentação histórica não é reescrita.
- O mantenedor único aprova a mudança.
- As suítes, fixtures e o cenário combinado existentes são a referência de aceite; a fixture de contrato tem 43 testes, verificados por `src/test/resources/projects/entity-contract/verify.groovy:123`.
- O POM mínimo continua sendo um recurso próprio do parcial, fora dos 14 modelos.

## Out of Scope

- Fase 4 do roadmap: oráculo de paridade entre o caminho completo e o parcial.
- Migração ou alteração de projetos já gerados.
- Criação de opção nova ou alteração das 35 opções e 18 filesets do shell.
- Alteração das 9 opções e 2 filesets do parcial.
- C1, a topologia em que cada parte é uma biblioteca separada.
- Geração de múltiplas funcionalidades por execução.
- Compartilhamento das 3 peças de autenticação do shell com o parcial.
- Unificação do POM mínimo do parcial com o POM do shell.
- Comparação byte a byte das saídas geradas.
- Alteração da documentação histórica.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Roadmap | Plano de longo prazo em etapas. | Premissas; Fora de escopo |
| Parcial | Gerador que acrescenta uma funcionalidade a uma aplicação já existente. | Título; Fases 1–7 |
| Shell | Estrutura inicial comum da aplicação. | Título; Fases 1–7 |
| Modelo (template) | Texto usado como molde para gerar arquivos. | Título; Fases 1–7 |
| Fonte única | Uma só origem para os modelos, consumida pelos dois caminhos. | Título; Fases 1–7 |
| Divergência | Diferença entre cópias do mesmo modelo. | Fase 5; Requisitos |
| Cópia local | Arquivo de modelo guardado dentro do parcial em vez de vir da origem. | Fases 2 e 5; Requisitos |
| Guarda | Verificação automática que falha quando um estado indesejado volta. | Fases 5 e 7; Requisitos |
| Entidade | Representação de um conceito do negócio que vira cadastro. | Fases 1–5 |
| Contrato de dados | Descrição dos dados e das escolhas de uma funcionalidade. | Fases 1–5 |
| Contrato de transformação | Regra fixa que diz o que é copiado e o que é transformado; exemplo: a lista dos 14 caminhos. | Fase 1; Requisitos |
| Autenticação | Processo de provar quem é o usuário. | Fase 1; Requisitos |
| Build | Processo de compilar, testar e empacotar. | Fases 2 e 5 |
| POM (Project Object Model) | Arquivo que declara como o projeto é compilado e empacotado. | Fase 3; Requisitos |
| Arnês de teste (harness) | Programa que monta o ambiente de teste e entrega os arquivos a serem verificados. | Fase 3 |
| Portão de verificação (gate) | Checagem automática que bloqueia o avanço quando uma regra falha. | Fase 4 |
| Byte a byte | Comparação exata, caractere por caractere. | Fase 1; Fase 2; Fase 5 |
| Suíte | Conjunto de verificações automáticas. | Premissas; Requisitos |
| Fixture | Cenário de teste fixo com uma combinação de opções. | Requisitos |
| Integração contínua (CI) | Rotina automática que constrói e testa o projeto a cada mudança. | Requisitos |
| Opt-in | Modo ativado só quando alguém pede explicitamente. | Fase 5 |
| Oráculo de paridade | Referência que compara a saída do caminho completo com a do parcial. | Fase 6; Fora de escopo |
| Migração | Ato de mover um projeto já gerado para a nova estrutura. | Requisitos; Fora de escopo |
| Opção (flag) | Escolha passada ao gerador para ligar ou desligar uma capacidade. | Requisitos |
| Fileset | Grupo de arquivos copiados juntos numa geração. | Requisitos |
| Catálogo | Lista de opções e filesets que o gerador conhece. | Requisitos |
| C2 | Topologia de monolito modular em que cada parte é um pacote dentro da mesma aplicação. | Referência (contexto do produto) |
| C1 | Topologia em que cada parte é uma biblioteca separada. | Fora de escopo |
| API | Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro. | Referência (contexto do produto) |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica. | Referência (contexto do produto) |
| Artefato | Produto final do build. | Fase 2; Fase 5 |
| README | Arquivo de apresentação e documentação do projeto. | Fases 6 e 7 |
| Condição dos acessórios | Regra que decide quando os métodos de acesso são gerados. | Fase 1 |
| Métodos de acesso | Métodos que leem e gravam os dados de uma entidade. | Fase 1; Fase 4 |
| Documentação histórica | Registros de ciclos antigos que não devem ser reescritos. | Requisitos; Fora de escopo |
| Cenário combinado | Teste que gera o shell e acrescenta uma segunda funcionalidade. | Requisitos |
| Guarda de pacote | Verificação que compara o pacote da aplicação com o pacote pedido. | Referência (contexto do produto) |
| Atributos customizados | Campos adicionais definidos pelo usuário. | Fase 4 |
| Cache | Guarda temporária do resultado para não repetir o trabalho. | Fase 3 |
| Teste de consistência | Verificação automática que compara o README com as regras de documentação. | Fases 6 e 7 |
