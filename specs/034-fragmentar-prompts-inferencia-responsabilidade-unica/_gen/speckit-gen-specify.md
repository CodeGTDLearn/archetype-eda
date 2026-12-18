/speckit.specify

1. Demanda

A pasta `llm-maven-flags-inference/` guarda a sequência de prompts (textos de instrução que o agente lê e executa) responsável pela inferência (dedução automática de um valor a partir do que foi escrito pelo operador) feita antes da geração do módulo. Essa pasta está dividida em cinco subpastas (pastas dentro da pasta principal do procedimento) e tem núcleos (assuntos centrais da inferência) mais importantes que outros: o contrato (objeto JSON que descreve os dados que o módulo entrega), o use case (descrição do que o módulo faz para quem o usa), o tipo de módulo (classificação do módulo gerado: domínio simples, Maven ou microserviço), o application name (nome da aplicação gerada) e o pacote base (caminho de pastas que agrupa o código gerado).

Hoje existem arquivos que tratam de mais de uma responsabilidade (mais de um assunto no mesmo arquivo): cuidam de mais de uma flag (opção que liga ou desliga uma capacidade do módulo gerado) ou de mais de um aspecto da inferência. O que se quer é fragmentar esses arquivos, deixando uma única responsabilidade por arquivo, exclusivamente uma, e refletir essa responsabilidade no nome do arquivo.

Esta spec trata apenas da fragmentação e da nomeação por responsabilidade. A redistribuição dos arquivos em pastas por núcleo, com subpasta exclusiva para application name e pacote base, subpasta exclusiva para o use case e subpasta exclusiva para o contrato, fica para a próxima spec.

Esclarecimentos da demanda (preenchidos pelo usuário):
- As cinco subpastas atuais continuam existindo depois da mudança?: Nesta spec só há fragmentação; a redistribuição em pastas será feita na próxima spec.
- O resultado da inferência pode mudar depois da fragmentação?: Pode melhorar o resultado.
- A regra de uma responsabilidade vale para quais arquivos?: Todos os arquivos.
- Os nomes dos arquivos mantêm a numeração atual na frente?: A operação deve seguir o fluxo real de uso dos arquivos.
- «Packet Base» significa pacote base do módulo?: Sim, pacote base.

2. Contexto do produto e compatibilidade (detectado)

- Produto/domínio: archetype (molde que gera um projeto a partir de um comando) que cria módulos de API já configurados, com inferência antes do comando, montagem por metadata e ajuste final por script. O procedimento empacotado (conjunto de instruções guardado dentro do JAR e lido pelo agente) é o produto consultado em tempo de uso.
- Usuários e papéis: mantenedor do archetype; operador (pessoa que escreve a spec entregue ao agente); agente de código (programa que lê o procedimento e executa a geração); revisor de pull request.
- Funcionalidades existentes relevantes: procedimento com trinta arquivos em cinco subpastas, distribuídos em 2/8/10/6/4; mapa (documento que lista os arquivos do procedimento e fixa a ordem de execução) como fonte única do inventário e da ordem; catálogo de paradas (lista de códigos e mensagens que interrompem o procedimento); quatro referências normativas identificadas como A1 a A4; seis modelos de contrato em JSON; inferência do contrato, do nome e do pacote da entidade, dos atributos, dos tipos, dos enums, dos objetos aninhados e da precedência de valores.
- Termos e glossário: contrato, flag, parada, mapa, ordem de execução, inventário, núcleo, referência normativa, procedimento empacotado, spec.
- Regras e restrições: o contrato vence a inferência; a inferência é determinística (mesma entrada produz a mesma saída); é proibido inventar valor que o contrato não tem; o mapa é a fonte única da ordem; o conteúdo normativo não se perde em renomeação.
- Limites de compatibilidade: o inventário e os caminhos dos arquivos são fixados por testes de contrato (testes que fixam um caminho ou um comportamento esperado); mudar nomes ou contagem de arquivos exige atualizar esses testes no mesmo movimento; a geração do módulo não pode mudar de comportamento sem intenção declarada.
- Precedentes de sucesso e aceite: as specs de renomeação anteriores mantiveram o conteúdo dos documentos, atualizaram mapa, mensagens de parada, prompts e testes de contrato, e provaram que a geração continuava igual.
- Non-goals e premissas: não criar as pastas por núcleo nesta entrega; não alterar o catálogo de flags; não alterar o catálogo de paradas nem o vocabulário controlado; não transformar esta entrega em inventário retroativo do sistema.
- Fontes lidas: `.specify/memory/constitution.md`; `specs/030-simplificar-filenames-em-llm-maven-flags/spec.md`; `specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento/spec.md`; `specs/006-llm-maven-flags-inference/spec.md`; `README.md`; inventário de `src/main/resources/llm-maven-flags-inference/`.
- Lacunas: o mapeamento explícito de cada núcleo citado na demanda (use case, application name, pacote base) para arquivos atuais não está identificado no inventário lido; a lista final de arquivos resultantes da fragmentação só será conhecida ao final da Fase 1 e seguintes.

3. Objetivo e valor

O objetivo é dar disciplina aos prompts de inferência: cada arquivo passa a tratar de um único assunto, e o nome passa a anunciar esse assunto e a posição no fluxo real de uso. O valor é para o mantenedor, que passa a localizar e corrigir um assunto sem ler arquivos vizinhos, e para o agente de código, que passa a executar instruções curtas, previsíveis e menos sujeitas a interpretação ambígua. O operador também ganha, porque a inferência melhora sem que ele mude a forma de escrever a spec.

4. Atores

- Mantenedor do archetype: fragmenta os arquivos, define o nome de cada um e mantém o mapa coerente.
- Agente de código: lê o procedimento em sequência e aplica as regras de inferência.
- Operador: escreve a spec que alimenta a inferência e espera o mesmo resultado ou melhor.
- Revisor: confere que cada arquivo tem um só assunto e que a geração não regrediu.

5. Resultado esperado

- Cada arquivo do procedimento descreve um único assunto, verificável pela leitura do título e do corpo.
- O nome de cada arquivo anuncia o assunto tratado, sem precisar abrir o arquivo.
- A ordem de leitura dos arquivos corresponde ao fluxo real de uso, não a uma convenção herdada.
- O mapa reflete o inventário novo e a ordem nova.
- O agente continua capaz de gerar o módulo, com resultado igual ou melhor ao de hoje.

6. Escopo

- Incluído: fragmentar todos os arquivos que hoje tratam de mais de um assunto; nomear cada arquivo pela sua responsabilidade; alinhar a ordem ao fluxo real de uso; atualizar o mapa; atualizar as referências cruzadas e os testes de contrato afetados.
- Fora de escopo: criar as subpastas por núcleo (application name e pacote base, use case, contrato) — fica para a próxima spec; alterar regras de negócio da inferência; alterar o catálogo de flags; alterar o catálogo de paradas; alterar o vocabulário controlado; alterar o comportamento de geração por decisão desta feature.
- Premissas: as cinco subpastas atuais permanecem; a quantidade de arquivos pode crescer; o resultado da inferência pode melhorar; nenhum conteúdo normativo se perde na fragmentação.

7. Faseamento

Diretriz de modelagem da especificação (não é um requisito do produto):
- Estruture a especificação em 5 fases ordenadas.
- Cada fase deve virar uma user story independente, com título no formato "User Story N - Fase N — <nome> (Priority: PN)", preservando o prefixo padrão do template.
- Não crie uma seção "Fases" fora do template; a fase é a própria user story.
- Cada fase deve ser implementável, testável e demonstrável isoladamente, sem depender de fases futuras.
- A Fase 1 é o MVP: a menor fatia que entrega valor de ponta a ponta.
- As fases seguintes são incrementos coesos; não repita o escopo de fases anteriores.
- Cada fase declara: objetivo, o que entra, o que fica para a fase seguinte, resultado mensurável e critérios de aceite próprios.
- Se uma fase não couber em uma execução delimitada do implement, subdivida.
- Preserve os nomes e a ordem das fases na especificação gerada.

Guardrails de nomenclatura (obrigatórios):
- Mantenha o prefixo "User Story N -".
- Inclua "Fase N — <nome>" ou "Fase única — <nome>" no título.
- Em inglês, use "Phase N — <nome>"; para demanda atômica, use "Phase 1 — <nome>".
- Exemplo: ### User Story 1 - Fase 1 — Cadastro (Priority: P1)
- Exemplo de fase única: ### User Story 1 - Fase única — Cadastro (Priority: P1)
- O número da fase, o da user story e a prioridade devem coincidir: Fase 1 → User Story 1 → P1.
- Use "Fase" em português e "Phase" em inglês; não misture.
- Nunca omita Fase/Phase do título.
- Não coloque o marcador apenas no corpo da user story.

Conteúdo de cada fase (a fase é a própria user story; não crie uma seção "Fases"):

Fase 1 — Contrato fragmentado
- Objetivo: separar o núcleo de contrato em arquivos de responsabilidade única.
- Entra: os arquivos que hoje classificam chaves, resolvem nome e pacote da entidade, extraem atributos, resolvem tipos, enums e imports, derivam objetos aninhados, aplicam precedência de valores, validam contra o catálogo, materializam o contrato e relatam proveniência.
- Fica para a fase seguinte: os núcleos de tipo de módulo, application name, pacote base e use case.
- Resultado mensurável: nenhum arquivo do núcleo de contrato descreve mais de um assunto; cada nome anuncia o assunto; a contagem de arquivos do núcleo cresce conforme a fragmentação; o agente gera o mesmo módulo que gerava antes.
- Aceite: leitura de cada arquivo mostra um único assunto; o mapa lista os arquivos do núcleo na ordem real; a geração permanece determinística; nenhuma regra de precedência se perde.

Fase 2 — Tipo de módulo, application name e pacote base fragmentados
- Objetivo: separar os arquivos que decidem o tipo de módulo, o application name e o pacote base.
- Entra: os prompts que hoje tratam desses três assuntos, inclusive os que os misturam com resolução de destino ou de coordenadas.
- Fica para a fase seguinte: o núcleo de use case.
- Resultado mensurável: um arquivo por assunto, com nome que anuncia tipo de módulo, application name ou pacote base; nenhum arquivo decide mais de um desses valores.
- Aceite: cada decisão tem um único lugar; o agente chega ao mesmo tipo de módulo, ao mesmo application name e ao mesmo pacote base para a mesma spec; as mensagens de parada continuam apontando para o lugar certo.

Fase 3 — Use case fragmentado
- Objetivo: separar o núcleo de use case em arquivos de responsabilidade única.
- Entra: os prompts que hoje descrevem, resumem ou derivam o use case junto com outros assuntos.
- Fica para a fase seguinte: os arquivos de inicialização, de procedimento do agente e as referências normativas.
- Resultado mensurável: um arquivo por assunto do use case; o use case entregue ao módulo gerado é rastreável a um único arquivo.
- Aceite: a leitura mostra um só assunto por arquivo; o resultado do use case é o mesmo ou melhor; nenhuma regra de outro núcleo é duplicada nele.

Fase 4 — Demais arquivos fragmentados
- Objetivo: aplicar a mesma regra aos arquivos de inicialização, de procedimento do agente e às referências normativas.
- Entra: validação de entrada e destino, mapa, papel e restrições do agente, localização do archetype e do catálogo, resolução de módulo pai, preparação de coordenadas, montagem do comando, execução, verificação e relatório, além das quatro referências normativas.
- Fica para a fase seguinte: a consolidação do inventário, da ordem e dos testes.
- Resultado mensurável: nenhum arquivo restante trata de mais de um assunto; cada nome anuncia o assunto; o conteúdo normativo é preservado sem perda.
- Aceite: cada arquivo tem um assunto; o vocabulário controlado e o catálogo de paradas continuam íntegros; nenhuma referência cruzada aponta para arquivo inexistente.

Fase 5 — Inventário, ordem real e testes de contrato
- Objetivo: consolidar o inventário novo, a ordem de uso e a verificação automatizada.
- Entra: o mapa, as referências cruzadas, as mensagens de parada, os prompts e os testes de contrato que fixam contagem e caminhos.
- Fica para a fase seguinte: não há fase seguinte; a próxima spec é a redistribuição em pastas por núcleo.
- Resultado mensurável: o mapa lista todos os arquivos na ordem real de uso; a contagem de arquivos do procedimento é conhecida e registrada; as suítes de contrato passam.
- Aceite: nenhum arquivo do procedimento fica fora do mapa; nenhum caminho antigo permanece citado; as suítes de contrato executam verdes; a geração é reproduzível.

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
| Prompt | Texto de instrução que o agente lê e executa. | Seção 1 |
| Inferência | Dedução automática de um valor a partir do que foi escrito pelo operador. | Seção 1 |
| Subpasta | Pasta dentro da pasta principal do procedimento. | Seção 1 |
| Núcleo | Assunto central da inferência, como contrato ou tipo de módulo. | Seção 1 |
| Contrato | Objeto JSON que descreve os dados que o módulo entrega. | Seção 1 |
| Use case | Descrição do que o módulo faz para quem o usa. | Seção 1 |
| Tipo de módulo | Classificação do módulo gerado: domínio simples, Maven ou microserviço. | Seção 1 |
| Application name | Nome da aplicação gerada. | Seção 1 |
| Pacote base | Caminho de pastas que agrupa o código gerado. | Seção 1 |
| Responsabilidade | Assunto único de que um arquivo trata. | Seção 1 |
| Flag | Opção que liga ou desliga uma capacidade do módulo gerado. | Seção 1 |
| Archetype | Molde que gera um projeto a partir de um comando. | Seção 2 |
| Procedimento empacotado | Conjunto de instruções guardado dentro do JAR e lido pelo agente. | Seção 2 |
| Operador | Pessoa que escreve a spec entregue ao agente. | Seção 2 |
| Agente de código | Programa que lê o procedimento e executa a geração. | Seção 2 |
| Mapa | Documento que lista os arquivos do procedimento e fixa a ordem de execução. | Seção 2 |
| Ordem de execução | Sequência em que o agente lê e aplica os arquivos. | Seção 2 |
| Parada | Código e mensagem que interrompem o procedimento. | Seção 2 |
| Referência normativa | Documento que fixa uma regra do procedimento. | Seção 2 |
| Inventário | Lista completa e ordenada dos arquivos. | Seção 2 |
| Teste de contrato | Teste que fixa um caminho ou um comportamento esperado. | Seção 2 |
| Spec | Documento que descreve a feature a ser entregue. | Seção 2 |
| JAR | Arquivo compactado que reúne o artefato e seus recursos. | Seção 2 |

Metadiretrizes para o Specify (não são requisitos do produto):
- Identidade da feature (não é um requisito do produto): o usuário forneceu explicitamente `GIT_BRANCH_NAME: 034-fragmentar-prompts-inferencia-responsabilidade-unica` e `SPECIFY_FEATURE_DIRECTORY: specs/034-fragmentar-prompts-inferencia-responsabilidade-unica`; use exatamente esses valores e não gere short name nem numeração próprios.
- Este texto é a descrição da feature; produza a especificação a partir dele.
- Foque em WHAT e WHY; não detalhe stack, frameworks, APIs ou estrutura de código. Se a demanda citar stack, preserve apenas como restrição declarada.
- Requisitos funcionais testáveis; critérios de sucesso mensuráveis e agnósticos de tecnologia.
- Máximo de 3 marcadores [NEEDS CLARIFICATION], apenas para decisões críticas.
- Registre premissas e não amplie o escopo.
- Preserve nomes, números e restrições citados na demanda.
- Use os esclarecimentos da seção 1 como parte da demanda; não os ignore nem os trate como requisitos de outra feature.
- Use o contexto do produto apenas para WHAT/WHY e compatibilidade.
- Não copie stack, frameworks, APIs, schemas ou estrutura de código.
- Não copie requisitos de outras features; use o contexto para termos, papéis e compatibilidade.
- Não transforme a spec em inventário retroativo do sistema.
- Preserve os limites de compatibilidade citados.
- Aplique os guardrails de nomenclatura; a lógica de faseamento depende de Fase/Phase no título.
- A spec criada preenche `User Scenarios & Testing`, `Requirements`, `Success Criteria` e `Assumptions`; não omita `Assumptions`.
