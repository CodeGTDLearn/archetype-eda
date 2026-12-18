# Feature Specification: Fragmentação dos Prompts de Inferência em Arquivos de Responsabilidade Única

**Feature Branch**: `034-fragmentar-prompts-inferencia-responsabilidade-unica`

**Created**: 2026-12-18

**Status**: Draft

**Input**: User description: "Fragmentar os arquivos do procedimento de inferência llm-maven-flags-inference para que cada arquivo tenha uma única responsabilidade, refletida no nome do arquivo e na ordem real de uso, sem redistribuir as pastas nesta entrega."

## Contexto e Problema

- O archetype (molde que gera um projeto a partir de um comando) leva, dentro do JAR (arquivo compactado que reúne o artefato e seus recursos), um procedimento empacotado (conjunto de instruções lido pelo agente de código, que é o programa que executa a geração). Esse procedimento é o que permite inferir (deduzir automaticamente) os valores que alimentam a geração do módulo.
- O procedimento vive em `llm-maven-flags-inference/` e está dividido em cinco subpastas (pastas dentro da pasta principal do procedimento), com trinta arquivos distribuídos em 2/8/10/6/4.
- Os núcleos (assuntos centrais da inferência) mais relevantes hoje são: o contrato (objeto JSON que descreve os dados que o módulo entrega), o use case (descrição do que o módulo faz para quem o usa), o tipo de módulo (classificação do módulo gerado: domínio simples, Maven ou microserviço), o application name (nome da aplicação gerada) e o pacote base (caminho de pastas que agrupa o código gerado).
- O problema: existem arquivos que tratam de mais de um assunto ao mesmo tempo. Por exemplo, um arquivo decide o pacote base, a identidade da aplicação, o destino da geração, as confirmações de destino e o tipo de módulo; outro valida a entrada inteira e, no mesmo lugar, decide o use case, o application name, o pacote base, o contrato e o destino. Quando um assunto muda, o mantenedor precisa mexer em arquivos que também tratam de outros assuntos, e o agente precisa interpretar instruções misturadas.
- O valor: com um assunto por arquivo e o assunto no nome, o mantenedor localiza e corrige um assunto sem ler arquivos vizinhos, e o agente executa instruções curtas e previsíveis.
- Fora desta entrega: a redistribuição dos arquivos em pastas por núcleo (subpasta exclusiva para application name e pacote base, subpasta exclusiva para o use case e subpasta exclusiva para o contrato) fica para a próxima spec.

## Clarifications

### Session 2026-12-18

- Q: Quando um arquivo hoje trata de várias flags, a fragmentação deve criar um arquivo para cada flag individual ou manter juntas as flags de um mesmo assunto? → A: Um arquivo por assunto coeso; flags do mesmo tema permanecem juntas no mesmo arquivo.
- Q: Os seis modelos de contrato em JSON entram na fragmentação ou ficam fora por serem exemplos de dados? → A: Ficam fora; são exemplos de dados e cada um já trata de uma única forma de contrato.
- Q: Os arquivos devem ser renumerados para refletir a ordem real de uso, ou a numeração atual fica como está e só o mapa mostra a ordem? → A: Renumerar todos os prompts pela ordem real de uso.
- Q: Nas referências normativas, o catálogo com 18 códigos e 18 mensagens de parada deve continuar em um único arquivo ou ser dividido item por item? → A: Uma referência por regra; o catálogo de paradas permanece inteiro em um único arquivo.
- Q: Como provar que a inferência ficou igual ou melhor depois da fragmentação? → A: Reexecutar os cenários de geração já existentes e comparar o resultado antes e depois.
- Q: A regra de um assunto por arquivo, em todas as cinco subpastas, vale também para os seis modelos de contrato em JSON? → A: Vale apenas para os prompts; os modelos de contrato em JSON ficam fora.
- Q: A spec deve ter uma seção de Glossário com tabela de termos, ou as definições curtas no texto bastam? → A: Adicionar a seção Glossário com a tabela Termo / Explicação simples / Onde aparece.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Fase 1 — Contrato fragmentado (Priority: P1)

Como mantenedor do archetype, quero que cada arquivo do núcleo de contrato trate de um único assunto, para corrigir uma regra do contrato sem tocar em regras de outros assuntos.

**Objetivo**: separar o núcleo de contrato em arquivos de responsabilidade única.

**Entra**: os arquivos que hoje classificam chaves, resolvem nome e pacote da entidade, extraem e normalizam atributos, resolvem tipos, enums e imports, derivam objetos aninhados, selecionam o valor final por precedência, validam contra o catálogo, materializam o contrato e relatam proveniência.

**Fica para a fase seguinte**: os núcleos de tipo de módulo, application name, pacote base e use case.

**Resultado mensurável**: nenhum arquivo do núcleo de contrato descreve mais de um assunto; cada nome anuncia o assunto; a contagem de arquivos do núcleo cresce conforme a fragmentação; o agente gera o mesmo módulo que gerava antes.

**Aceite**: a leitura de cada arquivo mostra um único assunto; o mapa (documento que lista os arquivos do procedimento e fixa a ordem de execução) lista os arquivos do núcleo na ordem real; a geração permanece determinística (mesma entrada produz a mesma saída); nenhuma regra de precedência se perde.

**Why this priority**: o contrato é o núcleo com maior número de arquivos e o que mais concentra assuntos misturados; fragmentá-lo primeiro já entrega a fatia mínima com valor de ponta a ponta, porque o agente continua gerando o módulo com o mesmo resultado.

**Independent Test**: listar os arquivos do núcleo de contrato, ler título e corpo de cada um e conferir que cada arquivo trata de um único assunto; executar a geração de um módulo com um contrato conhecido e comparar o resultado com o anterior.

**Acceptance Scenarios**:

1. **Given** um arquivo do núcleo de contrato que hoje trata de dois assuntos, **When** o mantenedor aplica a fragmentação, **Then** existem dois arquivos, cada um com um assunto e com o nome anunciando esse assunto.
2. **Given** a fragmentação concluída, **When** o agente executa o procedimento com o mesmo contrato de antes, **Then** o módulo gerado é equivalente ao anterior.
3. **Given** um arquivo fragmentado, **When** o mantenedor lê apenas o nome, **Then** ele sabe qual assunto o arquivo trata.

---

### User Story 2 - Fase 2 — Tipo de módulo, application name e pacote base fragmentados (Priority: P2)

Como mantenedor do archetype, quero que a decisão de tipo de módulo, a de application name e a de pacote base fiquem separadas, para mudar uma delas sem afetar as outras.

**Objetivo**: separar os arquivos que decidem o tipo de módulo, o application name e o pacote base.

**Entra**: os prompts que hoje tratam desses três assuntos, inclusive os que os misturam com resolução de módulo pai, destino da geração, confirmações de destino e preparação de coordenadas.

**Fica para a fase seguinte**: o núcleo de use case.

**Resultado mensurável**: um arquivo por assunto, com nome que anuncia tipo de módulo, application name ou pacote base; nenhum arquivo decide mais de um desses valores.

**Aceite**: cada decisão tem um único lugar; para a mesma spec, o agente chega ao mesmo tipo de módulo, ao mesmo application name e ao mesmo pacote base; as mensagens de parada (códigos e textos que interrompem o procedimento) continuam apontando para o lugar certo.

**Why this priority**: são os três valores que definem a identidade do módulo gerado; misturados, qualquer ajuste de nome de aplicação mexe no pacote e no tipo, o que gera erro silencioso.

**Independent Test**: alterar apenas o pacote base de uma spec de teste e conferir que tipo de módulo e application name não mudam; repetir para cada um dos três valores.

**Acceptance Scenarios**:

1. **Given** um arquivo que decide pacote base, identidade da aplicação, destino e tipo de módulo, **When** a fragmentação é aplicada, **Then** existem arquivos separados, um para cada decisão.
2. **Given** a spec de um módulo, **When** o agente infere os três valores, **Then** cada valor tem um único arquivo responsável e o resultado é igual ao de hoje.
3. **Given** uma entrada inválida de pacote base, **When** o agente interrompe, **Then** a mensagem de parada indica o arquivo do pacote base.

---

### User Story 3 - Fase 3 — Use case fragmentado (Priority: P3)

Como mantenedor do archetype, quero que o uso do caso de uso fique isolado em arquivos próprios, para ajustar a descrição entregue ao módulo sem tocar no contrato nem na identidade.

**Objetivo**: separar o núcleo de use case em arquivos de responsabilidade única.

**Entra**: os prompts que hoje descrevem, resumem ou derivam o use case junto com outros assuntos.

**Fica para a fase seguinte**: os arquivos de inicialização, de procedimento do agente e as referências normativas (documentos que fixam uma regra do procedimento).

**Resultado mensurável**: um arquivo por assunto do use case; o use case entregue ao módulo gerado é rastreável a um único arquivo.

**Aceite**: a leitura mostra um só assunto por arquivo; o resultado do use case é o mesmo ou melhor; nenhuma regra de outro núcleo é duplicada neles.

**Why this priority**: o use case é texto de negócio e não deve carregar regra técnica; isolá-lo reduz o risco de o agente confundir descrição com decisão técnica.

**Independent Test**: trocar apenas o texto do use case em uma spec de teste e conferir que contrato, identidade e destino não mudam.

**Acceptance Scenarios**:

1. **Given** um arquivo que hoje mistura use case com outro assunto, **When** a fragmentação é aplicada, **Then** o use case fica em arquivo próprio, com nome que o anuncia.
2. **Given** duas specs com use case diferente, **When** o agente executa, **Then** apenas o conteúdo do use case muda no resultado.

---

### User Story 4 - Fase 4 — Demais arquivos fragmentados (Priority: P4)

Como mantenedor do archetype, quero aplicar a mesma regra aos arquivos de inicialização, de procedimento do agente e às referências normativas, para não deixar nenhum arquivo com dois assuntos.

**Objetivo**: aplicar a mesma regra aos arquivos de inicialização, de procedimento do agente e às referências normativas.

**Entra**: validação de entrada e destino, mapa, papel e restrições do agente, localização do archetype e do catálogo, resolução de módulo pai, preparação de coordenadas, montagem do comando, execução, verificação e relatório, além das quatro referências normativas.

**Fica para a fase seguinte**: a consolidação do inventário (lista completa e ordenada dos arquivos), da ordem e das verificações automatizadas.

**Resultado mensurável**: nenhum arquivo restante trata de mais de um assunto; cada nome anuncia o assunto; o conteúdo normativo é preservado sem perda.

**Aceite**: cada arquivo tem um assunto; o vocabulário controlado e o catálogo de paradas continuam íntegros; nenhuma referência cruzada aponta para arquivo inexistente.

**Why this priority**: fecha a cobertura da regra; sem esta fase, o procedimento fica com dois padrões diferentes de arquivo.

**Independent Test**: percorrer todos os arquivos das cinco subpastas e conferir, um a um, que o título anuncia um único assunto.

**Acceptance Scenarios**:

1. **Given** um arquivo de inicialização que valida entrada, use case, application name, pacote base, contrato e destino, **When** a fragmentação é aplicada, **Then** cada assunto passa a ter seu arquivo.
2. **Given** as referências normativas, **When** a fragmentação é aplicada, **Then** o conteúdo de cada regra permanece íntegro e cada arquivo trata de uma regra.

---

### User Story 5 - Fase 5 — Inventário, ordem real e testes de contrato (Priority: P5)

Como mantenedor do archetype, quero o inventário, a ordem de uso e as verificações automatizadas coerentes com os arquivos novos, para que o procedimento continue confiável.

**Objetivo**: consolidar o inventário novo, a ordem de uso e a verificação automatizada.

**Entra**: o mapa, as referências cruzadas, as mensagens de parada, os prompts e as verificações automatizadas que fixam contagem e caminhos dos arquivos.

**Fica para a fase seguinte**: não há fase seguinte; a próxima spec é a redistribuição em pastas por núcleo.

**Resultado mensurável**: o mapa lista todos os arquivos na ordem real de uso; a contagem de arquivos do procedimento é conhecida e registrada; as verificações automatizadas passam.

**Aceite**: nenhum arquivo do procedimento fica fora do mapa; nenhum caminho antigo permanece citado; as verificações automatizadas passam; a geração é reproduzível.

**Why this priority**: só faz sentido no fim, quando o conjunto de arquivos já está estável; antes disso, o mapa mudaria a cada fase.

**Independent Test**: comparar o mapa com as pastas do procedimento, conferir que a quantidade de arquivos bate e executar as verificações automatizadas do projeto.

**Acceptance Scenarios**:

1. **Given** o inventário novo, **When** o mapa é lido, **Then** cada arquivo do procedimento aparece exatamente uma vez, na ordem real de uso.
2. **Given** a ordem nova, **When** o agente executa o procedimento, **Then** ele lê os arquivos na sequência correta, sem depender de instrução implícita.
3. **Given** uma verificação automatizada que fixa contagem ou caminho, **When** ela roda após a consolidação, **Then** ela passa com os valores novos.

### Edge Cases

- Arquivo que trata de um assunto e apenas cita outro de passagem: a citação não conta como segunda responsabilidade; o critério é o assunto que o arquivo decide.
- Arquivo que trata de duas variantes do mesmo assunto (por exemplo, dois formatos do mesmo dado): continua sendo um único assunto.
- Fragmentação que produz arquivos muito pequenos, com uma única regra: aceitável, desde que o nome anuncie a regra e o mapa mantenha a ordem.
- Assunto que hoje não tem arquivo próprio, mas aparece espalhado em vários arquivos: deve existir um único dono para o assunto, e os demais arquivos passam a apontar para ele.
- Colisão de nome após fragmentação: o nome precisa continuar único e descritivo, mesmo quando dois assuntos têm nomes parecidos.
- Catálogo ou lista com muitos itens (por exemplo, 18 códigos de parada): continua sendo um único assunto; dividir item por item não é fragmentação.
- Aumento da contagem de arquivos: o inventário e as verificações que fixam a contagem precisam refletir o número novo, sem sobra nem falta.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: O procedimento MUST ter, ao final da entrega, exatamente um assunto por prompt, em todas as cinco subpastas; os modelos de contrato em JSON ficam fora desta regra.
- **FR-002**: O nome de cada arquivo MUST anunciar o assunto que ele trata, sem exigir a leitura do corpo.
- **FR-003**: A ordem dos arquivos no mapa MUST corresponder ao fluxo real de uso, e não a uma convenção herdada.
- **FR-004**: O mantenedor MUST conseguir identificar o arquivo de um assunto apenas pelo nome.
- **FR-005**: A fragmentação MUST preservar integralmente o conteúdo normativo: vocabulário controlado, catálogo de paradas, políticas, proibições, determinismo e segurança.
- **FR-006**: A fragmentação MUST NOT alterar o catálogo de flags nem as regras de inferência de negócio; a mudança é de organização, não de comportamento decidido.
- **FR-007**: A inferência MUST continuar determinística: a mesma spec produz o mesmo resultado antes e depois da fragmentação.
- **FR-008**: O resultado da inferência MUST ser igual ou melhor do que o atual; nenhuma regressão de resultado é aceitável.
- **FR-009**: O mapa MUST listar todos os arquivos do procedimento, cada um uma única vez.
- **FR-010**: O inventário MUST registrar a contagem final de arquivos por subpasta, distinguindo os prompts fragmentados dos modelos de contrato não alterados.
- **FR-011**: Toda referência cruzada entre arquivos MUST apontar para caminho existente após a fragmentação.
- **FR-012**: As mensagens de parada MUST continuar apontando para o arquivo que contém a regra que gerou a parada.
- **FR-013**: As verificações automatizadas que fixam contagem ou caminho MUST ser atualizadas no mesmo movimento da fragmentação.
- **FR-014**: As cinco subpastas MUST permanecer; criar subpastas por núcleo é proibido nesta entrega.
- **FR-015**: Um arquivo que apenas cita outro assunto MUST NOT ser considerado como tendo duas responsabilidades.
- **FR-016**: Cada arquivo MUST declarar, de forma explícita, o que recebe e o que entrega, para que o encadeamento seja verificável.
- **FR-017**: A fragmentação MUST cobrir todos os prompts do procedimento, inclusive as referências normativas; os modelos de contrato em JSON MUST ficar fora da fragmentação, por já tratarem de uma única forma de contrato.
- **FR-018**: O agente MUST conseguir executar o procedimento do início ao fim sem instrução fora dos arquivos do procedimento.
- **FR-019**: A unidade de fragmentação MUST ser o assunto coeso: flags do mesmo tema permanecem juntas no mesmo arquivo, e uma flag isolada MUST NOT gerar arquivo próprio.
- **FR-020**: A numeração de cada prompt MUST ser recalculada para refletir a ordem real de uso; nenhum prompt mantém numeral que contradiga essa ordem.
- **FR-021**: A prova de não regressão MUST usar os cenários de geração já existentes, comparando o resultado obtido antes e depois da fragmentação.

### Key Entities

- **Arquivo de prompt**: unidade do procedimento; tem um assunto, um nome que o anuncia, o que recebe e o que entrega.
- **Núcleo**: assunto central da inferência; agrupa arquivos que tratam do mesmo tema, como contrato, use case, tipo de módulo, application name e pacote base.
- **Mapa**: inventário ordenado dos arquivos; é a fonte única da ordem de execução.
- **Inventário**: lista completa dos arquivos com a contagem por subpasta.
- **Verificação automatizada**: prova que fixa contagem, caminho ou comportamento esperado do procedimento.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 100% dos arquivos do procedimento tratam de um único assunto, comprovado pela leitura do título e do corpo de cada um.
- **SC-002**: 100% dos nomes de arquivo permitem a um mantenedor identificar o assunto sem abrir o arquivo, em um teste com pelo menos cinco assuntos escolhidos ao acaso.
- **SC-003**: 100% dos arquivos aparecem no mapa, cada um uma única vez, na ordem real de uso.
- **SC-004**: 0 referências cruzadas apontam para caminho inexistente ao final da entrega.
- **SC-005**: A geração de um módulo com a mesma spec produz o mesmo resultado antes e depois da fragmentação, em 100% dos cenários de geração já existentes.
- **SC-006**: Em uma amostra de cinco assuntos, 100% deles são localizados abrindo um único arquivo, contra vários arquivos antes da mudança.
- **SC-007**: 100% das verificações automatizadas do projeto passam ao final da entrega.

## Assumptions

- As cinco subpastas atuais permanecem; a redistribuição em pastas por núcleo será tratada em uma spec seguinte.
- A contagem de arquivos pode crescer; o inventário e as verificações passam a refletir o número novo.
- O resultado da inferência pode melhorar, mas não pode piorar.
- O padrão de nome atual (numeral de dois dígitos, hífen e nome descritivo) é mantido, e todos os prompts são renumerados conforme a ordem real de uso.
- A citação de outro assunto em um arquivo não configura segunda responsabilidade; o critério é o assunto que o arquivo decide.
- O procedimento continua sendo lido integralmente pelo agente, arquivo por arquivo, sem atalhos.
- Nenhum conteúdo normativo se perde: o texto de cada regra migra para o arquivo dono do assunto.
- As verificações automatizadas existentes são a referência de aceite para contagem, caminho e comportamento.
- A ordem real de uso é a ordem em que o agente precisa dos valores para gerar o módulo, começando pela entrada e terminando no relatório.

## Glossário

| Termo | Explicação simples | Onde aparece |
|---|---|---|
| Prompt | Texto de instrução que o agente lê e executa. | Contexto e seção 1 |
| Inferência | Dedução automática de um valor a partir do que foi escrito pelo operador. | Contexto e seção 1 |
| Operador | Pessoa que escreve a spec entregue ao agente. | Contexto |
| Subpasta | Pasta dentro da pasta principal do procedimento. | Contexto |
| Núcleo | Assunto central da inferência, como contrato ou tipo de módulo. | Contexto |
| Contrato | Objeto JSON que descreve os dados que o módulo entrega. | Contexto |
| Use case | Descrição do que o módulo faz para quem o usa. | Contexto |
| Tipo de módulo | Classificação do módulo gerado: domínio simples, Maven ou microserviço. | Contexto |
| Application name | Nome da aplicação gerada. | Contexto |
| Pacote base | Caminho de pastas que agrupa o código gerado. | Contexto |
| Flag | Opção que liga ou desliga uma capacidade do módulo gerado. | FR-006 |
| Archetype | Molde que gera um projeto a partir de um comando. | Contexto |
| Procedimento empacotado | Conjunto de instruções guardado dentro do JAR e lido pelo agente. | Contexto |
| Agente de código | Programa que lê o procedimento e executa a geração. | Contexto |
| JAR | Arquivo compactado que reúne o artefato e seus recursos. | Contexto |
| Mapa | Documento que lista os arquivos do procedimento e fixa a ordem de execução. | Fase 1 e FR-003 |
| Ordem de execução | Sequência em que o agente lê e aplica os arquivos. | Fase 5 |
| Parada | Código e mensagem que interrompem o procedimento. | Fase 2 e FR-012 |
| Referência normativa | Documento que fixa uma regra do procedimento. | Fase 3 e Fase 4 |
| Inventário | Lista completa e ordenada dos arquivos. | Fase 4, Fase 5 e FR-010 |
| Verificação automatizada | Prova que fixa contagem, caminho ou comportamento esperado do procedimento. | Fase 5 e FR-013 |
| Assunto coeso | Tema único de um arquivo, com as flags do mesmo tema juntas. | FR-019 |
| Determinismo | Propriedade em que a mesma entrada produz a mesma saída. | Fase 1 e FR-007 |
