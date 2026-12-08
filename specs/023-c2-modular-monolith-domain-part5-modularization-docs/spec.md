# Feature Specification: Documentação do Sistema de Modularização C2

**Feature Branch**: `023-c2-modular-monolith-domain-part5-modularization-docs`

**Created**: 2026-12-08

**Status**: Draft

**Input**: User description: "F5 macro do roadmap C2: documentar o sistema de modularização de ponta a ponta no README, com diagrama e exemplo Cliente → Produto, atualizar a checagem de consistência e a seção de integração contínua, sem alterar código de produção, catálogo, opções, filesets ou comportamento."

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Liberar os termos da F4 no teste (Priority: P1)

Como mantenedor do gerador, quando a F4 já está concluída, quero que a checagem de consistência do README permita documentar a F4 e o oráculo de paridade, para que a documentação da fase concluída não seja bloqueada por uma regra antiga.

**Why this priority**: é a primeira fatia porque libera o vocabulário necessário para as fases seguintes. Sem ela, a nova seção não pode citar o oráculo nem a fase concluída.

**Independent Test**: rodar a checagem de consistência com o README atual e conferir que ela passa; inserir "Fase 4" ou "oráculo de paridade" e conferir que a checagem continua passando; inserir "Fase 3" e conferir que ela falha.

**Objetivo**: permitir que o README documente a F4 concluída e o oráculo de paridade, mantendo a proibição da fase anterior da fonte única.

**O que entra**:

- A checagem de consistência deixa de proibir "Fase 4" e "oráculo de paridade".
- A proibição de "Fase 3" permanece.
- O comentário da checagem é atualizado para explicar a nova permissão.

**O que fica para a fase seguinte**: remover a contagem fixa de pastas do README.

**Resultado mensurável**: 1 checagem atualizada; 0 menções a "Fase 3" no README; o README ainda não contém "Fase 4" nem "oráculo de paridade" nesta fase; build verde.

**Aceite**: a checagem passa com o README atual; inserir "Fase 4" ou "oráculo de paridade" não faz a checagem falhar; "Fase 3" continua proibida; o README não muda nesta fase.

**Acceptance Scenarios**:

1. **Given** o README atual, **When** a checagem de consistência roda, **Then** ela passa.
2. **Given** o README com "Fase 4" ou "oráculo de paridade", **When** a checagem roda, **Then** ela passa.
3. **Given** o README com "Fase 3", **When** a checagem roda, **Then** ela falha.
4. **Given** o README sem alteração, **When** a fase termina, **Then** o conteúdo do README permanece igual ao da versão anterior.

---

### User Story 2 - Fase 2 — Remover a contagem fixa de pastas do README (Priority: P2)

Como leitor da documentação, quando consulto o mapa do projeto, quero encontrar uma descrição do mecanismo das fixtures em vez de uma contagem fixa que envelhece, para não ser induzido a acreditar em um número desatualizado.

**Why this priority**: a contagem fixa "22 pastas" já está desatualizada e contradiz a árvore atual. A correção é pequena, mas necessária antes de ampliar a documentação.

**Independent Test**: ler a linha do mapa e conferir que ela descreve "1 pasta = 1 cenário"; procurar "22 pastas" e conferir que não existe; rodar a checagem de consistência.

**Objetivo**: retirar do README a contagem fixa "22 pastas" e descrever o mecanismo "1 pasta = 1 cenário".

**O que entra**:

- A linha do mapa que publica "22 pastas" passa a dizer "1 pasta = 1 cenário".

**O que fica para a fase seguinte**: impedir que novas contagens de pastas voltem.

**Resultado mensurável**: 0 ocorrências de "22 pastas"; 1 ocorrência de "1 pasta = 1 cenário"; build verde.

**Aceite**: o README não publica contagem fixa de pastas; o mapa continua legível; a checagem de consistência passa.

**Acceptance Scenarios**:

1. **Given** o README com "22 pastas", **When** a fase termina, **Then** a expressão não aparece mais.
2. **Given** o README final, **When** o mapa é lido, **Then** ele descreve "1 pasta = 1 cenário".
3. **Given** a checagem de consistência, **When** ela roda, **Then** ela passa.

---

### User Story 3 - Fase 3 — Bloquear contagens de pastas no teste (Priority: P3)

Como mantenedor do gerador, quando uma contagem fixa de pastas for reintroduzida no README, quero que a checagem de consistência falhe, para que a documentação não volte a publicar números que envelhecem.

**Why this priority**: sem a guarda, a correção da Fase 2 pode ser desfeita por uma edição futura. A regra fecha a lacuna.

**Independent Test**: rodar a checagem com o README atual e conferir que ela passa; inserir uma linha com um número e a palavra "pastas" e conferir que ela falha; restaurar o README.

**Objetivo**: fazer a checagem de consistência falhar se uma contagem fixa de pastas voltar.

**O que entra**:

- A regra que já bloqueia contagens de suítes, checks e fixtures passa a bloquear também contagens de pastas.

**O que fica para a fase seguinte**: abrir a seção do sistema no README.

**Resultado mensurável**: 1 regra ampliada; 0 contagens de pastas no README; build verde.

**Aceite**: a checagem passa; uma linha com "N pastas" faz a checagem falhar; nenhuma contagem existente é enfraquecida.

**Acceptance Scenarios**:

1. **Given** o README sem contagem de pastas, **When** a checagem roda, **Then** ela passa.
2. **Given** o README com uma linha que publica um número de pastas, **When** a checagem roda, **Then** ela falha.
3. **Given** as contagens de suítes, checks e fixtures, **When** a regra é ampliada, **Then** elas continuam bloqueadas.

---

### User Story 4 - Fase 4 — Abrir a seção do sistema no README (Priority: P4)

Como leitor recém-chegado, quando abro o README, quero encontrar uma visão ponta a ponta do sistema C2, com as duas rotas e um exemplo concreto, para entender como a aplicação nasce e como uma nova funcionalidade é acrescentada.

**Why this priority**: é a primeira parte da seção didática. Sem a visão geral, as subseções de arquitetura e verificação não têm contexto.

**Independent Test**: ler a nova seção e conferir a topologia, as duas rotas, o diagrama e o exemplo Cliente → Produto; conferir o item no índice; rodar a checagem de consistência.

**Objetivo**: criar a visão ponta a ponta do sistema C2, com topologia, duas rotas e exemplo Cliente → Produto.

**O que entra**:

- Item no índice.
- Nova seção com âncora e título.
- Subseções de topologia e limites, duas rotas e exemplo.
- Diagrama das duas rotas convergindo para o mesmo app.
- Exemplo com a aplicação `clinica-dr-antonio`, a entidade `Cliente` e a entidade `Produto`.
- Comandos de instalação do shell e do parcial.

**O que fica para a fase seguinte**: documentar arquitetura, contrato e fonte única.

**Resultado mensurável**: 1 seção; 1 diagrama; 1 exemplo; 2 rotas; 1 aplicação; 2 contratos; 0 mudanças de produção.

**Aceite**: a seção existe; o índice aponta para ela; o exemplo mostra Cliente e Produto; a checagem de consistência passa.

**Acceptance Scenarios**:

1. **Given** o README, **When** o índice é lido, **Then** ele aponta para a seção do sistema C2.
2. **Given** a seção, **When** ela é lida, **Then** ela descreve C2, o shell, o parcial e as duas rotas.
3. **Given** o exemplo, **When** ele é lido, **Then** ele mostra `clinica-dr-antonio`, `Cliente` e `Produto`.
4. **Given** a checagem de consistência, **When** ela roda, **Then** ela passa.

---

### User Story 5 - Fase 5 — Documentar arquitetura, contrato e fonte única (Priority: P5)

Como mantenedor do gerador, quando leio a seção do sistema, quero entender o núcleo compartilhado, o pacote por funcionalidade, o contrato por funcionalidade, a fonte única e a guarda, para saber onde cada peça vive e por que não existem cópias divergentes.

**Why this priority**: é o núcleo técnico da explicação. Sem ele, a visão geral não ensina como o sistema é organizado por dentro.

**Independent Test**: ler as subseções 4 a 7 e conferir o núcleo, a funcionalidade, o contrato, a fonte única, a guarda e o catálogo; rodar a checagem de consistência.

**Objetivo**: explicar o núcleo compartilhado, o pacote por funcionalidade, o contrato por funcionalidade, a fonte única e a guarda.

**O que entra**:

- Subseções 4 a 7.
- 4 peças de autenticação genérica no núcleo e 3 vinculadas à entidade.
- Os caminhos do contrato por funcionalidade.
- 14 modelos, 13 idênticos ao shell e 1 entidade transformada.
- 0 cópias locais.
- Catálogo 35/18 no shell e 9/2 no parcial.

**O que fica para a fase seguinte**: documentar oráculo, limites, testes e integração contínua.

**Resultado mensurável**: 4 subseções; 1 contrato por funcionalidade; 14 modelos; 13 + 1; 0 cópias locais; catálogo 35/18 e 9/2.

**Aceite**: a seção explica o núcleo e a funcionalidade; o contrato por funcionalidade; a fonte única e a guarda; o catálogo; a checagem de consistência passa.

**Acceptance Scenarios**:

1. **Given** a seção, **When** o núcleo é lido, **Then** ele mostra `ApiStarter`, `config/authentication`, `config/properties` e `config/routes`.
2. **Given** a seção, **When** o contrato é lido, **Then** ele mostra o local por funcionalidade e a regra de não sobrescrever.
3. **Given** a seção, **When** a fonte única é lida, **Then** ela mostra 14 modelos, 13 idênticos e 1 entidade transformada.
4. **Given** a seção, **When** a guarda é lida, **Then** ela explica que uma cópia ou transformação extra faz a guarda falhar.
5. **Given** a seção, **When** o catálogo é lido, **Then** ele mostra 35 opções e 18 filesets no shell e 9 opções e 2 filesets no parcial.

---

### User Story 6 - Fase 6 — Documentar oráculo, limites, testes e CI (Priority: P6)

Como mantenedor do gerador, quando leio a seção do sistema, quero entender o oráculo de paridade, os limites, os testes e a integração contínua, para saber como a paridade é provada e o que fica fora do sistema.

**Why this priority**: sem essa parte, o leitor não sabe como a equivalência entre os dois caminhos é verificada nem quais promessas o sistema não faz.

**Independent Test**: ler as subseções 8 a 11 e conferir o oráculo, os limites, os seis comandos e a seção de CI; rodar a checagem de consistência.

**Objetivo**: explicar o oráculo de paridade, os limites, o pipeline de testes e a integração contínua, e atualizar a seção de CI para os seis passos.

**O que entra**:

- Subseção do oráculo com 20 arquivos da fatia compartilhada (4 classes principais, 15 arquivos de contrato e 1 contrato JSON).
- Normalização de apenas 3 nomes.
- Os rótulos faltando na esquerda, faltando na direita e conteúdo difere.
- O modo opt-in.
- A lista de limites.
- Os seis comandos.
- A seção de CI atualizada.
- Os links de aprofundamento.

**O que fica para a fase seguinte**: instalar a guarda anti-drift da nova seção.

**Resultado mensurável**: 1 subseção do oráculo; 1 lista de limites; 6 comandos; 1 seção de CI atualizada; 0 contagens fixas; 0 mudanças de produção.

**Aceite**: a seção explica o oráculo e o opt-in; a seção de CI lista os seis passos na ordem; a checagem de consistência passa.

**Acceptance Scenarios**:

1. **Given** a seção, **When** o oráculo é lido, **Then** ele mostra a fatia compartilhada, a normalização, os rótulos, o opt-in e a distinção entre teste e produção.
2. **Given** a seção, **When** os limites são lidos, **Then** C1, a migração, a autenticação compartilhada, o POM único e as múltiplas funcionalidades aparecem como fora de escopo.
3. **Given** a seção de CI, **When** ela é lida, **Then** ela lista os seis comandos na ordem correta.
4. **Given** a checagem de consistência, **When** ela roda, **Then** ela passa.

---

### User Story 7 - Fase 7 — Guarda anti-drift da nova seção (Priority: P7)

Como mantenedor do gerador, quando a nova seção ou a seção de CI for alterada no futuro, quero que a checagem de consistência falhe se um tópico obrigatório desaparecer, para que a documentação não se degrade em silêncio.

**Why this priority**: é a fase de fechamento. Sem a guarda, a seção pode desaparecer ou divergir sem que o build perceba.

**Independent Test**: rodar o build e conferir que as 12 checagens novas passam; remover um token obrigatório de uma cópia da seção e conferir que a checagem correspondente falha; restaurar o README.

**Objetivo**: impedir que a nova seção e o pipeline de CI desapareçam ou divirjam sem falhar o build.

**O que entra**:

- 12 checagens novas para a seção, as duas rotas, o contrato, a fonte única, a guarda, o oráculo, os limites, o exemplo, o catálogo, os seis comandos em ordem, a distinção entre teste e produção e a existência das âncoras citadas.

**O que fica para a fase seguinte**: não há fase seguinte; esta é a fase de fechamento.

**Resultado mensurável**: 12 checagens novas; 0 falhas; 0 contagens fixas; build verde.

**Aceite**: o build passa; as 12 checagens passam; remover um token obrigatório faz a checagem correspondente falhar; nenhuma verificação existente é enfraquecida.

**Acceptance Scenarios**:

1. **Given** a seção completa, **When** o build roda, **Then** as 12 checagens passam.
2. **Given** a seção sem um token obrigatório, **When** a checagem correspondente roda, **Then** ela falha.
3. **Given** as verificações existentes, **When** a nova guarda é instalada, **Then** nenhuma delas é enfraquecida.

---

### Edge Cases

- A nova seção não existe: a checagem de consistência falha.
- A nova seção existe, mas o índice não aponta para ela: a checagem falha.
- A seção não mostra a topologia C2 ou trata C1 como atual: a checagem falha.
- A seção não mostra as duas rotas: a checagem falha.
- A seção não mostra o exemplo Cliente → Produto: a checagem falha.
- A seção não mostra o contrato por funcionalidade: a checagem falha.
- A seção não mostra a fonte única, a guarda ou o catálogo: a checagem falha.
- A seção não mostra o oráculo, o opt-in ou os limites: a checagem falha.
- A seção de CI lista menos de seis passos ou fora de ordem: a checagem falha.
- O README publica uma contagem fixa de pastas, suítes, checks ou fixtures: a checagem falha.
- O README menciona "Fase 3": a checagem falha.
- O README menciona "Fase 4" ou "oráculo de paridade" sem a F4 concluída: a premissa deixa de valer e a documentação deve ser corrigida.
- A documentação histórica é editada: a entrega é rejeitada.
- Nenhum código de produção, catálogo, opção, fileset ou comportamento muda: qualquer mudança fora da documentação e da checagem é rejeitada.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: O README MUST conter uma única seção que explique o sistema C2 de ponta a ponta.
- **FR-002**: A seção MUST descrever a topologia C2 (1 aplicação, 1 POM, 1 jar, N pacotes) e MUST declarar C1 como extração futura fora desta geração.
- **FR-003**: A seção MUST documentar a rota do shell (criar a aplicação e a primeira funcionalidade) e a rota do parcial (acrescentar uma funcionalidade a uma aplicação existente).
- **FR-004**: A seção MUST conter um diagrama das duas rotas convergindo para a mesma aplicação C2.
- **FR-005**: A seção MUST conter um exemplo com a aplicação `clinica-dr-antonio`, a entidade `Cliente` e a entidade `Produto`.
- **FR-006**: A seção MUST explicar o núcleo compartilhado e o pacote por funcionalidade, incluindo as 4 peças de autenticação genérica e as 3 vinculadas à entidade.
- **FR-007**: A seção MUST publicar o local do contrato por funcionalidade e a regra de que um contrato existente não é sobrescrito.
- **FR-008**: A seção MUST explicar a fonte única dos 14 modelos, com 13 idênticos ao shell, 1 entidade transformada e 0 cópias locais.
- **FR-009**: A seção MUST explicar a guarda que falha se uma cópia, uma divergência ou uma transformação extra aparecer.
- **FR-010**: A seção MUST explicar o oráculo de paridade, a fatia compartilhada de 20 arquivos, a normalização de apenas 3 nomes, os 3 rótulos, o modo opt-in e a distinção entre teste e produção.
- **FR-011**: A seção MUST declarar os limites: C1 fora, sem migração de projetos gerados, uma funcionalidade por execução, sem compartilhar as 3 peças de autenticação do shell, sem unificar o POM mínimo com o POM do shell, sem múltiplas funcionalidades por execução e sem comparação byte a byte do app inteiro.
- **FR-012**: A seção MUST publicar o catálogo do shell (35 opções e 18 filesets) e o do parcial (9 opções e 2 filesets), sem opção nova.
- **FR-013**: A seção MUST documentar os testes e a integração contínua com os seis passos atuais, na ordem correta.
- **FR-014**: O índice do README MUST apontar para a nova seção.
- **FR-015**: A checagem de consistência MUST permitir "Fase 4" e "oráculo de paridade".
- **FR-016**: A checagem de consistência MUST continuar proibindo "Fase 3".
- **FR-017**: A checagem de consistência MUST proibir contagens fixas de pastas, suítes, checks e fixtures.
- **FR-018**: O README MUST NOT publicar contagens fixas de pastas, suítes, checks ou fixtures.
- **FR-019**: A seção de CI do README MUST listar os seis passos atuais, na ordem correta.
- **FR-020**: A checagem de consistência MUST guardar os tópicos obrigatórios da nova seção e os seis passos de CI com 12 checagens.
- **FR-021**: Nenhum código de produção, catálogo, opção, fileset ou comportamento do gerador MUST mudar.
- **FR-022**: A documentação histórica MUST permanecer inalterada.
- **FR-023**: Nenhum projeto já gerado MUST ser migrado ou alterado.
- **FR-024**: A nova seção MUST citar apenas âncoras que existem no README (`id="..."`) e MUST NOT citar o caminho antigo do contrato; a conferência é feita pelas checagens 3.10.12 e 3.9.9.
- **FR-025**: A guarda anti-drift MUST falhar quando um token obrigatório da seção ou da CI for removido.
- **FR-026**: O build MUST permanecer verde em todas as fases.

### Key Entities *(include if feature involves data)*

- **Seção do sistema C2**: parte didática do README que explica topologia, rotas, arquitetura, contrato, fonte única, guarda, oráculo, catálogo, limites, testes e CI.
- **Checagem de consistência**: verificação automática que compara o README com as regras de documentação e falha quando um tópico obrigatório desaparece.
- **Pipeline de CI**: sequência de seis passos que instala o shell, instala o parcial, roda o cenário combinado, roda o oráculo, roda as fixtures e valida o JAR instalado.
- **Exemplo Cliente → Produto**: cenário didático em que o shell cria `Cliente` e o parcial acrescenta `Produto` ao mesmo app.
- **Guarda anti-drift**: 12 checagens que impedem a remoção silenciosa de tópicos obrigatórios da seção e da CI.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 1 nova seção no README, 1 item no índice, 1 diagrama e 1 exemplo Cliente → Produto.
- **SC-002**: 0 caminhos antigos de contrato e 0 âncoras citadas inexistentes no README; a conferência é feita pelas checagens 3.9.9 e 3.10.12.
- **SC-003**: 6 passos de CI publicados na ordem correta; 0 passos antigos ou faltantes.
- **SC-004**: 0 contagens fixas de pastas, suítes, checks ou fixtures no README.
- **SC-005**: 12 checagens anti-drift verdes; 0 tópicos obrigatórios sem guarda.
- **SC-006**: 0 mudanças em código de produção, catálogo, opções, filesets ou comportamento.
- **SC-007**: 0 alterações na documentação histórica.
- **SC-008**: 0 menções a "Fase 3" no README; "Fase 4" e "oráculo de paridade" permitidos.
- **SC-009**: As 7 fases são demonstráveis isoladamente, cada uma com resultado mensurável e aceite próprios.
- **SC-010**: 100% dos tópicos obrigatórios presentes: topologia, rotas, núcleo, contrato, fonte única, guarda, oráculo, catálogo, limites, testes e CI.
- **SC-011**: Um leitor consegue identificar as duas rotas e o exemplo Cliente → Produto sem consultar outra seção.

## Assumptions

- A F4 está concluída e mergeada; o oráculo de paridade já é executado pelo CI.
- A F5 é a fase macro de documentação do roadmap C2; a pasta da feature ainda não existia e foi criada por este Specify.
- O README é o documento público; `_gen` e `specs` são registros históricos e não são reescritos.
- Nenhuma opção nova é criada; o catálogo do shell permanece com 35 opções e 18 filesets; o do parcial, com 9 opções e 2 filesets.
- Nenhum projeto já gerado é migrado; nenhum comportamento do gerador muda.
- A checagem de consistência é a fonte de verdade para a documentação e deve continuar verde.
- O mantenedor único aprova a mudança.
- Não há `docs/`, ADRs nem `AGENTS.md` no projeto; o contexto vem do README, das specs 020, 021 e 022 e da constitution.
- O pipeline de CI tem seis passos: shell, parcial, cenário combinado, oráculo, fixtures e JAR instalado.
- A nova seção não menciona "Fase 3"; a proibição dessa fase permanece no teste.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| F5 macro | 5ª fase de longo prazo do roadmap C2; documentação do sistema. | Demanda; Fase 4 |
| README | Arquivo de apresentação e documentação do projeto. | Demanda; Fases 1–7 |
| Shell | Estrutura inicial que cria a aplicação. | Demanda; Fases 4–6 |
| Parcial | Gerador que acrescenta uma funcionalidade a uma aplicação existente. | Demanda; Fases 4–6 |
| C2 | Topologia em que cada parte é um pacote dentro de uma única aplicação. | Demanda; Fase 4 |
| C1 | Topologia em que cada parte é uma biblioteca Maven separada; extração futura. | Demanda; Fases 4 e 6 |
| Fonte única | Uma só origem para os modelos, consumida pelos dois caminhos. | Demanda; Fases 5 e 7 |
| Guarda | Verificação automática que falha quando um estado indesejado volta. | Demanda; Fases 5 e 7 |
| Oráculo de paridade | Comparação automática entre duas saídas que deveriam ser iguais. | Demanda; Fases 6 e 7 |
| Fatia compartilhada | Conjunto de arquivos que os dois caminhos devem produzir iguais. | Fase 6 |
| Opt-in | Modo ligado só quando alguém pede explicitamente. | Fase 6 |
| Contrato por funcionalidade | Descrição dos dados e escolhas de uma funcionalidade, guardada no pacote dela. | Fase 5 |
| Catálogo | Lista de opções e filesets que o gerador conhece. | Fase 5 |
| Fileset | Grupo de arquivos copiados juntos numa geração. | Fase 5 |
| Integração contínua (CI) | Rotina automática que constrói e testa o projeto a cada mudança. | Fase 6 |
| Teste de consistência | Verificação automática que compara o README com regras de documentação. | Fases 1–3 e 7 |
| Documentação histórica | Registros de ciclos antigos que não devem ser reescritos. | Escopo |
| Modelo (template) | Texto usado como molde para gerar arquivos. | Fase 5 |
