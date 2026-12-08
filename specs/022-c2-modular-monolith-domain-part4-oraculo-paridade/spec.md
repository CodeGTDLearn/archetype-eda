# Feature Specification: Oráculo de Paridade entre as Saídas do Shell e do Parcial

**Feature Branch**: `022-c2-modular-monolith-domain-part4-oraculo-paridade`

**Created**: 2026-12-07

**Status**: Draft

**Input**: User description: "Criar um oráculo de paridade entre o caminho completo e o caminho parcial: gerar as duas aplicações com o mesmo cenário fixo, comparar apenas a fatia compartilhada, provar a detecção com checagens sintéticas e com uma contraprova real, manter o build padrão sem geração e instalar o passo opt-in na integração contínua; nenhuma opção nova, nenhuma mudança de catálogo, de código de produção ou de comportamento."

## Clarifications

### Session 2026-12-07

- Q: Como a Fase 1 pode terminar com o build padrão verde se a suíte nova, ao ser criada, ainda não está registrada no runner e a checagem de cobertura reprova qualquer suíte não registrada? → A: Registrar a suíte na fase em que ela é criada, antes de qualquer user story; a Fase 1 confirma o registro e a Fase 2 confere cobertura, consistência e contagens.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Comparador de Fatias e Prova Sintética (Priority: P1)

Como mantenedor do gerador (molde que cria projetos a partir de um comando), quando preciso saber se a feature (parte do produto que entrega um comportamento de negócio) gerada pelo caminho completo e a mesma feature gerada pelo caminho parcial são iguais, quero uma rotina que compare a fatia compartilhada (conjunto de arquivos que os dois caminhos devem produzir iguais) e liste as diferenças, para que nenhuma divergência passe sem falha.

**Why this priority**: é o MVP (Minimum Viable Product: menor versão que entrega valor de ponta a ponta). Sem o comparador, nenhuma fase seguinte pode ser demonstrada.

**Independent Test**: montar duas árvores temporárias iguais e conferir que a lista de diferenças fica vazia; alterar uma linha, acrescentar um arquivo e apagar um arquivo, conferindo que cada caso é detectado com o rótulo certo.

**Objetivo**: existir uma rotina que, dadas duas árvores de arquivos, diga se a fatia é igual e liste as diferenças, e que prove a detecção com árvores artificiais.

**O que entra**:

- Levantamento de todos os arquivos de uma raiz.
- Normalização (troca de nomes esperadamente diferentes por marcadores fixos antes de comparar) de pacote base, pacote da entidade e nome da entidade.
- Lista ordenada de diferenças com três rótulos: faltando na esquerda, faltando na direita e conteúdo difere.
- Quatro checagens sintéticas: árvores iguais produzem lista vazia, linha extra produz conteúdo diferente, arquivo extra produz falta na esquerda e arquivo apagado produz falta na direita.
- Checagem de normalização com nomes diferentes de pacote e de entidade nas duas árvores.
- Registro da suíte na lista oficial do runner (ligado na fase em que a suíte é criada e confirmado nesta fase), para que o build padrão a execute e a checagem de cobertura continue verde.
- Resumo de aprovação ao final.

**O que fica para a fase seguinte**: a confirmação da cobertura, da consistência e das contagens.

**Resultado mensurável**: 1 comparador; 4 de 4 checagens sintéticas verdes; 1 checagem de normalização verde; 0 gerações de aplicação acionadas; 1 suíte registrada; 0 suítes órfãs; build padrão verde com resumo de aprovação.

**Aceite**: duas árvores iguais passam sem diferenças; cada uma das três mutações sintéticas é detectada com o rótulo correto; nenhuma checagem é satisfeita por omissão; a suíte aparece exatamente 1 vez na lista oficial do runner e a checagem de cobertura passa.

**Acceptance Scenarios**:

1. **Given** duas árvores temporárias com o mesmo conteúdo, **When** a comparação roda, **Then** a lista de diferenças fica vazia.
2. **Given** uma linha extra em um arquivo da direita, **When** a comparação roda, **Then** a lista traz "conteúdo difere" para esse arquivo.
3. **Given** um arquivo a mais na direita, **When** a comparação roda, **Then** a lista traz "faltando na esquerda".
4. **Given** um arquivo apagado da direita, **When** a comparação roda, **Then** a lista traz "faltando na direita".
5. **Given** nomes diferentes de pacote base, pacote da entidade ou entidade nas duas árvores, **When** a comparação roda, **Then** esses nomes não geram diferença.

---

### User Story 2 - Fase 2 — Registro da Suíte no Runner (Priority: P2)

**Nota**: o registro da suíte é ligado na fase em que a suíte é criada e confirmado na Fase 1; esta fase confirma a cobertura, a consistência e as contagens.

Como mantenedor do gerador, quando a suíte nova estiver pronta, quero confirmar que ela é executada pelo runner oficial e contada pelas verificações do projeto, para que ela não exista apenas no papel.

**Why this priority**: uma suíte executada mas não contada pela cobertura pode passar despercebida. Sem essa conferência, a proteção da Fase 1 não é comprovada no build padrão.

**Independent Test**: rodar o build padrão e conferir que a suíte nova executa e é contada pela cobertura.

**Objetivo**: confirmar que a suíte nova é executada pelo runner oficial, aparece no build padrão e é contada pelas checagens de cobertura (verificação de que toda suíte está registrada e todo arquivo está coberto) e de consistência.

**O que entra**:

- Confirmação de que a suíte nova é contada pela cobertura.
- A suíte é executada logo após o cenário combinado (teste que gera o shell e acrescenta uma segunda funcionalidade).
- As checagens de cobertura continuam verdes.
- A checagem de consistência do README (arquivo de apresentação e documentação do projeto) continua verde.

**O que fica para a fase seguinte**: a comparação real das duas gerações.

**Resultado mensurável**: 1 suíte executada e contada; 0 suítes órfãs; cobertura e consistência do README verdes; o resumo do build padrão inclui a suíte nova.

**Aceite**: as checagens de cobertura passam; a checagem de consistência passa; o build padrão executa a suíte nova; nenhuma contagem é enfraquecida.

**Acceptance Scenarios**:

1. **Given** o build padrão, **When** ele roda, **Then** o resumo informa 54/54 suítes.
2. **Given** a suíte registrada, **When** o build padrão roda, **Then** a suíte nova é executada e o build fica verde.
3. **Given** a checagem de cobertura, **When** ela roda, **Then** ela encontra a suíte nova nos dois lados da amarração e passa.
4. **Given** a checagem de consistência, **When** ela roda, **Then** ela passa sem alteração do README.

---

### User Story 3 - Fase 3 — Comparação Ponta a Ponta Opt-in (Priority: P3)

Como mantenedor do gerador, quando quiser a prova real da paridade, quero gerar as duas aplicações com o mesmo cenário fixo e comparar as fatias, para ver a divergência antes que ela chegue a uma aplicação já gerada.

**Why this priority**: é a fase que troca a prova artificial pela prova da saída real. Sem ela, o comparador existe, mas nunca vê um arquivo gerado pelos dois caminhos.

**Independent Test**: ligar o modo de comparação, gerar as duas aplicações e conferir que a verificação compara 20 arquivos e passa; desligar o modo e conferir que nenhuma aplicação é gerada.

**Objetivo**: gerar uma aplicação pelo caminho completo e outra pelo caminho parcial com o mesmo cenário fixo, extrair a fatia compartilhada das duas e comparar, falhando em qualquer divergência.

**O que entra**:

- Guarda opt-in (modo ativado só quando alguém pede explicitamente) que só executa a geração real quando pedida e imprime aviso de dispensa quando ausente.
- Cenário fixo com pacote base, entidade e opções declaradas.
- O mesmo contrato de dados (descrição dos dados e das escolhas de uma funcionalidade) nos dois caminhos.
- Geração do caminho completo.
- Geração de uma aplicação auxiliar pelo caminho completo e acionamento do parcial sobre ela.
- Extração da fatia com 4 classes principais, 15 arquivos de contrato e 1 contrato de dados, preservando os caminhos relativos.
- Comparação normalizada e relatório com a quantidade de arquivos comparados e com cada diferença.

**O que fica para a fase seguinte**: a contraprova (alteração artificial feita de propósito para provar que a verificação detecta erros) sobre a saída real.

**Resultado mensurável**: 2 aplicações geradas no cenário fixo; 20 arquivos comparados por execução; 0 diferenças quando os caminhos estão em paridade; 0 gerações quando a opção não é pedida; resumo de aprovação com a contagem impressa.

**Aceite**: com a opção ligada, a verificação gera as duas aplicações, compara a fatia e passa; com a opção desligada, ela apenas imprime a dispensa e retorna; qualquer arquivo faltando, sobrando ou divergente faz a verificação falhar listando cada diferença.

**Acceptance Scenarios**:

1. **Given** a opção de paridade ligada, **When** a verificação roda, **Then** ela gera as duas aplicações e compara a fatia compartilhada.
2. **Given** os dois caminhos em paridade, **When** a comparação roda, **Then** a lista de diferenças fica vazia e a verificação informa a quantidade de arquivos comparados.
3. **Given** a opção de paridade desligada, **When** o build padrão roda, **Then** a verificação imprime a dispensa e não gera nenhuma aplicação.
4. **Given** um arquivo da fatia ausente em um dos caminhos, **When** a comparação roda, **Then** a verificação falha e lista a falta.

---

### User Story 4 - Fase 4 — Contraprova Real (Priority: P4)

Como mantenedor do gerador, quando a comparação real passar, quero provar que ela falharia com uma alteração, para não confiar em uma verificação que aprova tudo.

**Why this priority**: uma verificação que nunca falha é pior que nenhuma verificação, porque cria falsa confiança. Esta fase fecha essa lacuna.

**Independent Test**: alterar uma linha de uma cópia da fatia gerada pelo caminho completo e conferir que a comparação acusa a diferença.

**Objetivo**: provar que o comparador detecta divergência na saída real, e não apenas nas árvores artificiais.

**O que entra**:

- Alteração artificial de uma cópia da fatia gerada pelo caminho completo.
- Nova comparação que deve acusar a diferença.
- A verificação falha se a alteração passar despercebida.

**O que fica para a fase seguinte**: o portão (checagem automática que bloqueia o avanço quando uma regra falha) na integração contínua.

**Resultado mensurável**: 1 alteração artificial; 1 diferença detectada; 0 aprovações falso-positivas.

**Aceite**: a verificação imprime a aprovação específica da contraprova; se a árvore alterada for considerada igual, a verificação falha.

**Acceptance Scenarios**:

1. **Given** as duas fatias em paridade, **When** a contraprova roda, **Then** a verificação imprime a aprovação da contraprova.
2. **Given** a fatia do caminho completo com uma linha a mais em uma classe principal, **When** a comparação roda, **Then** a lista de diferenças não fica vazia.
3. **Given** um comparador que ignora a alteração, **When** a contraprova roda, **Then** a verificação falha.

---

### User Story 5 - Fase 5 — Portão Opt-in na Integração Contínua (Priority: P5)

Como mantenedor do gerador, quando a comparação real estiver provada, quero que ela rode sozinha a cada mudança, para que a divergência seja barrada antes de entrar na linha principal.

**Why this priority**: é a fase de fechamento. Sem o portão, a comparação depende de alguém lembrar de rodá-la.

**Independent Test**: ler a ordem dos passos do pipeline (rotina de construção e teste automática) e conferir o passo de paridade entre o cenário combinado e as fixtures (cenários de teste fixos com uma combinação de opções).

**Objetivo**: a comparação real deixa de ser uma execução manual e passa a ser portão permanente, bloqueando a linha principal quando os dois caminhos divergem.

**O que entra**:

- Passo opt-in na integração contínua (CI, rotina automática que constrói e testa o projeto a cada mudança).
- Ordem definida: depois do cenário combinado e antes das fixtures.
- Nenhuma mudança de código de produção, catálogo ou comportamento.

**O que fica para a fase seguinte**: não há fase seguinte; esta é a fase de fechamento.

**Resultado mensurável**: 1 passo novo no pipeline; 1 execução verde do workflow com o passo; 0 opções novas; 35 de 35 opções e 18 de 18 filesets (grupos de arquivos copiados juntos numa geração) do shell e 9 de 9 opções e 2 de 2 filesets do parcial preservados.

**Aceite**: o passo aparece 1 vez, na ordem definida; o workflow fica verde com o passo; o catálogo e as saídas permanecem inalterados; os demais portões continuam verdes.

**Acceptance Scenarios**:

1. **Given** o pipeline, **When** os passos são lidos, **Then** o passo de paridade aparece depois do cenário combinado e antes das fixtures.
2. **Given** o pipeline completo, **When** o workflow roda, **Then** ele fica verde com o passo de paridade.
3. **Given** o catálogo (lista de opções e filesets que o gerador conhece) do shell e do parcial, **When** as contagens são refeitas, **Then** permanecem 35 opções e 18 filesets no shell e 9 opções e 2 filesets no parcial.
4. **Given** as duas saídas geradas, **When** elas são inspecionadas, **Then** permanecem iguais às da versão anterior.

---

### Edge Cases

- Uma árvore gerada está incompleta: a verificação falha e lista cada arquivo faltante, sem aprovar por omissão.
- Um caminho produz um arquivo a mais na fatia: a verificação falha e aponta a sobra.
- O conteúdo de um arquivo muda apenas em espaço, quebra de linha ou comentário: a verificação falha, porque a normalização cobre apenas os três nomes esperadamente diferentes.
- Os nomes de pacote base, pacote da entidade e entidade diferem entre os caminhos: a verificação não acusa diferença por causa deles.
- O modo de comparação real não foi pedido: a verificação imprime a dispensa e retorna sem gerar aplicações.
- A geração do parcial falha por ordem invertida (parcial antes do shell) ou por artefato em cache: a verificação falha; a correção é instalar de forma limpa antes de culpar o código.
- A alteração artificial da contraprova não é detectada: a verificação falha, porque um comparador que aprova a mutação não serve como prova.
- O passo da integração contínua roda fora de ordem: o portão não vale como prova; a ordem é parte do aceite.
- O servidor de integração contínua está com o artefato desatualizado: a verificação falha; reinstalação limpa deve ser confirmada antes de diagnosticar o código.
- Uma trava existente é removida para acomodar a mudança: a remoção é rejeitada.
- A suíte nova é criada e o registro é esquecido: a checagem de cobertura falha; por isso o registro faz parte da Fase 1.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: O oráculo MUST comparar somente a fatia compartilhada das duas gerações, e MUST ignorar o restante das aplicações.
- **FR-002**: O oráculo MUST gerar duas aplicações com o mesmo cenário fixo: uma pelo caminho completo e uma pelo caminho parcial.
- **FR-003**: O oráculo MUST normalizar somente o pacote base, o pacote da entidade e o nome da entidade, e MUST NOT normalizar espaços, quebras de linha ou comentários.
- **FR-004**: O oráculo MUST produzir uma lista ordenada de diferenças com três rótulos distintos: faltando na esquerda, faltando na direita e conteúdo difere.
- **FR-005**: O oráculo MUST passar quando não houver diferenças e MUST informar a quantidade de arquivos comparados.
- **FR-006**: O oráculo MUST falhar e listar cada diferença quando houver arquivo faltante, arquivo extra ou conteúdo diferente.
- **FR-007**: O build padrão MUST executar quatro checagens sintéticas: árvores iguais, linha extra, arquivo extra e arquivo faltante.
- **FR-008**: O build padrão MUST NOT acionar geração real de aplicação.
- **FR-009**: A suíte nova MUST ser registrada exatamente 1 vez na lista oficial do runner, imediatamente após o cenário combinado, na fase em que a suíte é criada, antes de qualquer user story, e confirmada na Fase 1, para manter o build padrão verde.
- **FR-010**: Na Fase 2, a confirmação da cobertura, da consistência e das contagens MUST manter as checagens de cobertura e a checagem de consistência do README verdes, sem exigir alteração do README e sem enfraquecer contagens.
- **FR-011**: O modo de comparação real MUST ser opt-in, MUST imprimir aviso de dispensa e MUST retornar sem gerar aplicações quando não for pedido.
- **FR-012**: O cenário fixo MUST usar o pacote base `it.parity` e a entidade `Produto` no pacote `produto`, atributos customizados (campos adicionais definidos pelo usuário) ligados, suporte a Lombok (biblioteca que gera métodos de acesso automaticamente) desligado, pasta de testes de Java ligada, autenticação JWT (JSON Web Token: formato de credencial assinada para provar identidade) desligada e Java 21; os dois caminhos MUST receber o mesmo contrato de dados.
- **FR-013**: A fatia comparada MUST ter 4 classes principais, 15 arquivos de contrato (10 fixos e 5 testes) e 1 contrato de dados, com os caminhos relativos preservados.
- **FR-014**: O caminho parcial MUST gerar uma aplicação auxiliar pelo caminho completo e acionar o parcial sobre ela.
- **FR-015**: A verificação MUST aplicar uma contraprova com alteração artificial sobre uma cópia da fatia gerada pelo caminho completo e MUST falhar se a alteração não for detectada.
- **FR-016**: A integração contínua MUST executar o passo de paridade depois do cenário combinado e antes das fixtures.
- **FR-017**: A feature MUST NOT alterar catálogo, opções, filesets ou comportamento do shell e do parcial, exceto a correção autorizada da derivação do parcial descrita em FR-019.
- **FR-018**: O catálogo do shell MUST permanecer com 35 opções e 18 filesets; o do parcial, com 9 opções e 2 filesets; nenhuma opção nova MUST ser criada.
- **FR-019**: Nenhum projeto já gerado MUST ser migrado ou alterado, e a saída do shell MUST permanecer igual à da versão anterior. A saída do parcial MUST permanecer igual, exceto pela correção autorizada da derivação: a entidade derivada passou a preservar a linha em branco antes do construtor e o término do template do shell, o que a torna igual à do shell.
- **FR-020**: A matriz de fixtures MUST permanecer com 26 cenários.
- **FR-021**: Nenhuma trava existente MUST ser removida ou enfraquecida para acomodar a mudança.
- **FR-022**: A documentação histórica (registros de ciclos antigos que não devem ser reescritos) MUST permanecer inalterada.
- **FR-023**: Os portões existentes — build raiz, instalação do shell e do parcial, cenário combinado, fixtures e verificação opt-in do artefato instalado (produto final do build) — MUST continuar verdes com o passo novo.
- **FR-024**: O README MUST NOT ser alterado nesta feature; a documentação do oráculo fica para etapa posterior.
- **FR-025**: A Fase 2 MUST confirmar o registro, a cobertura, a consistência e as contagens; nenhuma fase da feature pode depender de um build padrão vermelho.

### Key Entities

- **Fatia compartilhada**: conjunto de arquivos que os dois caminhos devem produzir iguais; tem 4 classes principais, 15 arquivos de contrato e 1 contrato de dados.
- **Árvore gerada**: aplicação produzida por um dos caminhos, com o restante que fica fora da comparação.
- **Comparador**: rotina que normaliza, lê e compara duas árvores e produz a lista de diferenças.
- **Diferença**: registro de um arquivo que falta, sobra ou tem conteúdo diferente, identificado por caminho relativo e rótulo.
- **Cenário fixo**: combinação de pacote base, entidade, contrato de dados e opções usada nos dois caminhos.
- **Contraprova**: alteração artificial sobre a fatia real, usada para provar a detecção.
- **Portão**: passo automático na integração contínua que bloqueia a linha principal quando há divergência.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 1 comparador disponível; 4 de 4 checagens sintéticas verdes; 1 checagem de normalização verde; 0 gerações acionadas no build padrão.
- **SC-002**: 20 arquivos comparados por execução do modo real; 0 diferenças quando os dois caminhos estão em paridade.
- **SC-003**: 100% dos casos de divergência (arquivo faltante, arquivo extra e conteúdo diferente) são detectados com o rótulo correto.
- **SC-004**: 1 de 1 alteração artificial na saída real é detectada pela contraprova.
- **SC-005**: 0 gerações quando o modo real não é pedido; a dispensa é informada em toda execução do build padrão.
- **SC-006**: 1 suíte registrada no runner já na Fase 1 e confirmada na Fase 2; 0 suítes órfãs; cobertura e consistência do README verdes.
- **SC-007**: 1 passo de paridade no pipeline, na ordem definida; workflow verde.
- **SC-008**: 0 opções novas; 35 de 35 opções e 18 de 18 filesets do shell e 9 de 9 opções e 2 de 2 filesets do parcial preservados; 0 projetos já gerados migrados.
- **SC-009**: 26 de 26 fixtures preservadas; 0 alterações na documentação histórica.
- **SC-010**: As 5 fases são demonstráveis isoladamente, cada uma com resultado mensurável e aceite próprios.

## Assumptions

- O shell e o parcial já são construídos e instalados antes do passo novo na integração contínua.
- O oráculo provou que a fonte única divergia na entidade derivada (linha em branco antes do construtor e término do arquivo); a derivação do parcial foi corrigida na Fase 3 e é a única alteração autorizada de produção.
- O cenário fixo usa um pacote base e uma entidade fixos, com atributos customizados ligados, Lombok desligado, pasta de testes ligada, autenticação JWT desligada e Java 21.
- Com a autenticação desligada, o caminho completo remove as 3 classes de autenticação da funcionalidade; o caminho parcial nunca as gera.
- A fatia compartilhada tem 4 classes principais, 15 arquivos de contrato (10 fixos e 5 testes) e 1 contrato de dados.
- A normalização cobre apenas pacote base, pacote da entidade e nome da entidade.
- O modo real é opt-in e não há meta de desempenho declarada para ele.
- Nenhum código de produção, opção de catálogo ou comportamento do shell muda; a entrega é de verificação, exceto a correção autorizada da derivação do parcial (FR-019).
- A documentação do oráculo no README fica para etapa posterior.
- O registro da suíte no runner entra na fase em que a suíte é criada, porque a checagem de cobertura reprova suíte não registrada; a Fase 1 confirma o registro e a Fase 2 confere as contagens.
- O mantenedor único aprova a mudança.

## Out of Scope

- Documentar o oráculo de paridade no README.
- Liberar os termos proibidos na checagem de consistência do README.
- Renomear o job da integração contínua.
- Extrair os helpers de geração para um harness compartilhado.
- Criar fixture permanente de paridade.
- Alterar a spec histórica da feature anterior.
- Unificar os assets do pós-processador (programa que ajusta o projeto depois da geração) dos dois caminhos.
- Comparar as aplicações inteiras, o POM (Project Object Model: arquivo que declara como o projeto é compilado e empacotado) ou as peças de autenticação.
- Alterar código de produção, catálogo, opções, filesets ou comportamento, exceto a correção autorizada da derivação do parcial (FR-019).
- Migrar projetos já gerados.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Oráculo de paridade | Referência automática que compara duas saídas e diz se são iguais. | Título; Fase 3 |
| Fatia compartilhada | Conjunto de arquivos que os dois caminhos devem produzir iguais. | Fases 1–3; Requisitos |
| Shell | Estrutura inicial completa da aplicação, gerada pelo caminho completo. | Título; Fases 3–5 |
| Parcial | Gerador que acrescenta uma funcionalidade a uma aplicação já existente. | Título; Fases 3–5 |
| Integração contínua (CI) | Rotina automática que constrói e testa o projeto a cada mudança. | Fase 5; Requisitos |
| Suíte | Conjunto de verificações automáticas. | Fases 1–2 |
| Runner | Programa que executa as suítes do projeto. | Fases 1–2 |
| Opt-in | Modo ativado só quando alguém pede explicitamente. | Fase 3; Requisitos |
| Normalização | Troca de nomes esperadamente diferentes por marcadores fixos antes de comparar. | Fase 1; Fase 3 |
| Contrato de dados | Descrição dos dados e das escolhas de uma funcionalidade. | Fase 3; Requisitos |
| Contraprova | Alteração artificial feita de propósito para provar que a verificação detecta erros. | Fase 4; Requisitos |
| Portão | Checagem automática que bloqueia o avanço quando uma regra falha. | Fase 5; Requisitos |
| Fixture | Cenário de teste fixo com uma combinação de opções. | Fase 5; Requisitos |
| Catálogo | Lista de opções e filesets que o gerador conhece. | Fase 5; Requisitos |
| Opção (flag) | Escolha passada ao gerador para ligar ou desligar uma capacidade. | Fase 5; Requisitos |
| Fileset | Grupo de arquivos copiados juntos numa geração. | Fase 5; Requisitos |
| Atributos customizados | Campos adicionais definidos pelo usuário. | Requisitos |
| Lombok | Biblioteca que gera métodos de acesso automaticamente. | Requisitos |
| Autenticação JWT | Formato de credencial assinada para provar identidade. | Requisitos |
| POM (Project Object Model) | Arquivo que declara como o projeto é compilado e empacotado. | Fora de escopo |
| Cobertura | Verificação de que toda suíte está registrada e todo arquivo está coberto. | Fases 1–2 |
| C2 | Monolito modular: cada parte é um pacote dentro de uma única aplicação. | Referência (contexto do produto) |
| Byte a byte | Comparação exata, caractere por caractere. | Fora de escopo |
| Documentação histórica | Registros de ciclos antigos que não devem ser reescritos. | Requisitos; Fora de escopo |
| Artefato | Produto final do build. | Requisitos |
