/speckit.specify

1. Demanda

Esta feature detalha a Fase 2 do roadmap C2 (plano de longo prazo em etapas) do gerador de aplicações: um archetype (molde de projeto que gera outros projetos a partir de um modelo) parcial e independente, capaz de acrescentar uma nova funcionalidade (feature: parte do produto que entrega um comportamento de negócio) a uma aplicação C2 (topologia, forma de organizar as partes de um sistema, em que cada parte é um pacote dentro de uma única aplicação) já existente. O mecanismo de produção é esse gerador parcial; a alternativa de "gerar uma aplicação completa em pasta temporária e copiar o resultado" fica reservada, apenas, como oráculo de teste (comparação de referência) da Fase 4.

A Fase 2 não pode antecipar a Fase 3 (fonte única dos modelos entre os caminhos completo e parcial) nem a Fase 4 (oráculo de paridade entre os dois caminhos). O gerador parcial reutiliza 9 opções (escolhas passadas ao gerador para ligar ou desligar uma capacidade) já existentes; nenhuma opção nova é criada, e o catálogo do gerador completo permanece com 35 opções e 18 conjuntos de arquivos (filesets: grupos de arquivos copiados juntos numa geração).

O resultado deve acrescentar exatamente um pacote de funcionalidade por execução, sem recriar a aplicação, o descritor de build (arquivo que declara como o projeto é compilado e empacotado), a entrada da aplicação, a configuração, as rotas compartilhadas ou a autenticação (processo de provar quem é o usuário). O contrato (descrição dos dados e das escolhas de uma funcionalidade) passa a ter um local por funcionalidade, para que a geração de uma nova funcionalidade não sobrescreva o contrato da anterior.

2. Contexto do produto e compatibilidade (detectado)

- Produto/domínio: gerador de aplicações de API (Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro), com foco na forma da aplicação gerada, não no domínio de negócio dessa aplicação.
- Usuários e papéis: mantenedor do gerador, que cria, instala e valida o molde; operador, que executa a geração sobre uma aplicação existente; desenvolvedor, que recebe o pacote gerado.
- Funcionalidades existentes relevantes: Fase 1 do roadmap entregue no commit 765dfa9 (merge do PR #15), com uma aplicação C2, um descritor de build, a infraestrutura compartilhada no pacote base (prefixo dos pacotes da aplicação) e a primeira funcionalidade como pacote; catálogo de 35 opções e 18 conjuntos de arquivos; pós-processador (programa que ajusta o projeto depois da geração); contrato em JSON (JavaScript Object Notation: formato de texto para dados estruturados) por entidade; suítes de verificação (conjuntos de checagens automáticas) e fixtures (cenários de teste fixos com uma combinação de opções).
- Termos e glossário: C2, shell (casca: estrutura inicial comum da aplicação), pacote base, funcionalidade, contrato, opção, fileset, pós-processador, fixture, suíte, parcial, oráculo de paridade.
- Regras e restrições: toda capacidade opcional depende de uma opção; arquivos que estendem o molde seguem nomenclatura fixa; o código gerado é organizado por funcionalidade, nunca por camada técnica; uma reinstalação limpa deve ser confirmada antes de culpar o código; nenhuma credencial entra no repositório; nenhum projeto já gerado é migrado.
- Limites de compatibilidade: 35 opções e 18 conjuntos de arquivos do shell inalterados; 9 opções reutilizadas pelo parcial; nenhuma opção nova; comportamento atual do CRUD (Create, Read, Update, Delete: criar, ler, atualizar e apagar registros) e da autenticação preservado; documentação histórica intocada.
- Precedentes de sucesso e aceite: Fase 1 com todas as suítes e fixtures verdes; fixture de contrato com 43 testes; geração completa compilando nas duas versões de linguagem declaradas.
- Non-goals e premissas: Fases 3 e 4 do roadmap fora; C1 (topologia em que cada parte é uma biblioteca separada) fora; geração de múltiplas funcionalidades por execução fora; migração de aplicações existentes fora; "aplicação completa em pasta temporária e cópia" não é produção.
- Fontes: specs/018-c2-modular-monolith-domain-part1-shell-first-feature/spec.md; specs/017-recompose-procedure-files/spec.md; README.md; .specify/memory/constitution.md; AGENTS.md.
- Lacunas: não identificado o tamanho exato de cada artefato em linhas; o repositório já contém a pasta specs/019-partial-feature-archetype, cujo conteúdo não foi lido por regra deste comando, pois a especificação da feature atual não é fonte.

3. Objetivo e valor

Para o mantenedor, entregar um caminho de extensão separado, que evolui sem tocar no caminho completo e sem criar cópias divergentes prematuras. Para o operador, acrescentar funcionalidades a uma aplicação viva sem recriar nada e sem duplicar infraestrutura. O valor é deixar de ter um produto de geração única e passar a ter uma base C2 extensível.

4. Atores

- Mantenedor do gerador: cria, instala e valida o gerador parcial e mantém os dois caminhos coerentes.
- Operador: executa a geração parcial sobre uma aplicação C2 existente para acrescentar uma funcionalidade.
- Desenvolvedor da funcionalidade: recebe o pacote novo, o contrato e os testes já organizados.

5. Resultado esperado

- Uma execução do parcial acrescenta 1 pacote de funcionalidade e 0 aplicações, 0 descritores de build e 0 autenticações novas.
- A infraestrutura compartilhada e a autenticação do shell permanecem intactas.
- O contrato de cada funcionalidade fica em local próprio e não sobrescreve o da funcionalidade anterior.
- A aplicação continua compilando, testando e respondendo nas rotas das duas funcionalidades.
- O catálogo do shell permanece com 35 opções e 18 conjuntos de arquivos.

6. Escopo

- Incluído: módulo gerador parcial independente; descritor parcial com 9 opções reutilizadas; POM mínimo mesclado; modelos da funcionalidade; contrato por funcionalidade; pós-processador próprio; guarda de pacote; validação de entrada; migração do shell para o novo local do contrato; testes, fixture, teste ponta a ponta, integração contínua e documentação corrente.
- Fora de escopo: Fase 3 do roadmap; Fase 4 do roadmap; C1; geração de múltiplas funcionalidades por execução; migração de aplicações já geradas; opções novas; alteração das 35 opções e dos 18 conjuntos de arquivos; alteração da documentação histórica; "aplicação completa em pasta temporária e cópia" como mecanismo de produção.
- Premissas: a Fase 1 do roadmap está entregue; existe uma aplicação C2 com 1 funcionalidade; o módulo parcial é independente e é construído e instalado separadamente; o ambiente consegue instalar e executar o gerador.

7. Faseamento

Diretriz de modelagem da especificação (não é um requisito do produto):
- Estruture a especificação em 12 fases ordenadas.
- Cada fase deve virar uma user story independente, com título no formato "User Story N - Fase N — <nome> (Priority: PN)", preservando o prefixo padrão do template.
- Não crie uma seção "Fases" fora do template; a fase é a própria user story.
- Cada fase deve ser implementável, testável e demonstrável isoladamente, sem depender de fases futuras.
- A Fase 1 é o MVP (Minimum Viable Product: menor versão que entrega valor de ponta a ponta): a menor fatia que gera uma funcionalidade real numa aplicação existente.
- As fases seguintes são incrementos coesos; não repita o escopo de fases anteriores.
- Cada fase declara: objetivo, o que entra, o que fica para a fase seguinte, resultado mensurável e critérios de aceite próprios.
- Preserve os nomes e a ordem das fases na especificação gerada.
- Nota de fronteira: as 4 fases originárias do roadmap continuam sendo as fronteiras macro. A Fase 1 do roadmap já foi entregue e é pré-requisito; esta especificação detalha somente a Fase 2 do roadmap, subdividida nas 12 fases abaixo. As Fases 3 e 4 do roadmap permanecem fora e nenhuma fase abaixo as antecipa. Nesta seção, "Fase N" designa a subfase N da Fase 2 do roadmap.

Guardrails de nomenclatura (obrigatórios):
- Mantenha o prefixo "User Story N -".
- Inclua "Fase N — <nome>" no título.
- Em inglês, use "Phase N — <nome>".
- Exemplo: ### User Story 1 - Fase 1 — Geração parcial mínima ponta a ponta (Priority: P1)
- O número da fase, o da user story e a prioridade devem coincidir: Fase 1 → User Story 1 → P1.
- Use "Fase" em português e "Phase" em inglês; não misture.
- Nunca omita Fase/Phase do título.
- Não coloque o marcador apenas no corpo da user story.

### User Story 1 - Fase 1 — Geração parcial mínima ponta a ponta (Priority: P1)

- Objetivo: provar o mecanismo com uma geração parcial real, acrescentando uma funcionalidade simples a uma aplicação C2 existente.
- Entra: módulo independente com build próprio; coordenadas do artefato (grupo, artefato e versão que identificam o molde); descritor marcado como parcial; os dois conjuntos de arquivos (principal e de teste) declarados; modelos mínimos da funcionalidade principal; pós-processador mínimo; acionamento apontando para a raiz da aplicação, com um identificador sentinela (nome inexistente usado só para forçar o modo raiz).
- Fica para a fase seguinte: a declaração completa das 9 opções, o POM mínimo, o contrato, as guardas, os testes e a documentação.
- Resultado mensurável: 1 pacote novo; 0 aplicações; 0 descritores de build; 0 autenticações novas; a aplicação compila.
- Aceite: gerar o shell com 1 funcionalidade e acrescentar 1 segunda funcionalidade simples; a aplicação continua com uma única entrada e compila.

### User Story 2 - Fase 2 — Interface de 9 opções reutilizadas e defaults espelhados (Priority: P2)

- Objetivo: declarar no parcial exatamente as 9 opções existentes, sem criar opção nova e sem alterar o shell.
- Entra: entity_name; entity_package_name; enable_custom_entity_attributes; custom_entity_attributes_list; custom_entity_attribute_imports; contract_enum_definitions; contract_nested_type_definitions; entity_contract_file_path; enable_lombok_support (biblioteca que gera getters e setters automaticamente). Os valores padrão espelham o catálogo do shell, inclusive enable_custom_entity_attributes=false.
- Fica para a fase seguinte: o uso efetivo das opções nos modelos da funcionalidade.
- Resultado mensurável: 9 de 9 opções declaradas; 0 opções novas; 35 de 35 opções e 18 de 18 conjuntos de arquivos do shell inalterados.
- Aceite: comparar o catálogo do parcial com o do shell; nomes, tipos e valores padrão coincidem; nenhuma opção nova aparece.

### User Story 3 - Fase 3 — POM mínimo estático e fronteira do merge (Priority: P3)

- Objetivo: separar o POM de build do módulo do POM mínimo que o mecanismo mescla no POM da aplicação.
- Entra: POM de build do módulo em local próprio (com dependências de teste do módulo); POM estático dentro dos recursos do molde, apenas com modelVersion, coordenadas e packaging; garantia de que nada do build do módulo vaza para a aplicação.
- Fica para a fase seguinte: os modelos completos da funcionalidade.
- Resultado mensurável: 1 POM na aplicação; 0 propriedades, dependências, seções de build, perfis ou relatórios vindos do parcial.
- Aceite: gerar o parcial numa aplicação e conferir que o POM dela não ganha seções indevidas; o build do módulo funciona isoladamente.

### User Story 4 - Fase 4 — Modelos completos da funcionalidade (Priority: P4)

- Objetivo: gerar o pacote da funcionalidade com entidade, CRUD, endpoints, peças de autenticação vinculadas à entidade e testes espelhados, respeitando as opções.
- Entra: atributos customizados, imports, enums (lista fechada de valores), tipos aninhados, lombok; zero pasta de configuração dentro da funcionalidade; nomes de pastas iguais aos pacotes.
- Fica para a fase seguinte: o contrato e os testes de contrato da funcionalidade.
- Resultado mensurável: com um contrato rico (Long:id e String:nome, mais um enum e um tipo aninhado) o código gerado compila com e sem lombok; 0 pastas de configuração na funcionalidade.
- Aceite: gerar a funcionalidade rica com lombok ligado e desligado; o CRUD novo responde; a infraestrutura compartilhada não é duplicada.

### User Story 5 - Fase 5 — Contrato por funcionalidade (Priority: P5)

- Objetivo: dar ao contrato um local próprio por funcionalidade, renderizado a partir dos modelos, em vez de um local compartilhado.
- Entra: os 10 modelos de contrato; o local src/test/resources/<pacote base>/<entity_package>/contract/contract.json; a leitura do contrato relativa ao próprio pacote.
- Fica para a fase seguinte: a derivação única do caminho entre os consumidores.
- Resultado mensurável: 10 de 10 arquivos de contrato no local por funcionalidade; 0 arquivos no local compartilhado antigo; 1 contrato por funcionalidade.
- Aceite: gerar duas funcionalidades na mesma aplicação; cada uma tem seu contrato; o segundo não sobrescreve o primeiro.

### User Story 6 - Fase 6 — Derivação única do caminho do contrato (Priority: P6)

- Objetivo: garantir que persistência do contrato, geração dos testes de esquema e retenção do pacote de contrato usem a mesma derivação de caminho.
- Entra: uma única regra de derivação, compartilhada pelos três consumidores; ausência de caminho duplicado ou fixo.
- Fica para a fase seguinte: o pós-processador próprio do parcial.
- Resultado mensurável: 1 derivação; 0 caminhos divergentes; os três consumidores apontam para o mesmo local.
- Aceite: mudar o pacote da entidade e conferir que os três consumidores acompanham o mesmo local.

### User Story 7 - Fase 7 — Pós-processador próprio do parcial (Priority: P7)

- Objetivo: ajustar a aplicação existente a partir da raiz do diretório de saída, sem depender de opções que o parcial não declara.
- Entra: composição de fragmentos copiados e adaptados; raiz igual ao diretório de saída; ausência da opção de pasta de testes; log do pós-processamento controlado pela função do parcial.
- Fica para a fase seguinte: a guarda de pacote.
- Resultado mensurável: o pós-processamento roda na raiz da aplicação; 0 escritas numa subpasta com o nome do identificador sentinela; o log liga e desliga sem erro.
- Aceite: executar o parcial e conferir que nenhum arquivo foi escrito fora do pacote da funcionalidade e do local do contrato; o log respeita a opção.

### User Story 8 - Fase 8 — Guarda de pacote e limpeza segura (Priority: P8)

- Objetivo: impedir que uma geração parcial escreva numa aplicação cujo pacote base não coincide com o pacote pedido.
- Entra: leitura da entrada da aplicação; comparação com o pacote informado; em divergência ou ausência, remoção apenas dos 4 arquivos principais e dos 10 arquivos de contrato recém-gerados; remoção de diretórios vazios; falha explícita.
- Fica para a fase seguinte: a migração do shell para o novo local do contrato.
- Resultado mensurável: 0 arquivos inesperados apagados; 0 pacotes parciais deixados para trás; falha com mensagem clara.
- Aceite: cenário com arquivos pré-existentes e pacote divergente termina em falha, mantém os arquivos pré-existentes e remove só o que o parcial acabou de gerar.

### User Story 9 - Fase 9 — Migração do shell para o contrato por funcionalidade (Priority: P9)

- Objetivo: alinhar o caminho completo ao novo local do contrato, sem alterar a documentação histórica.
- Entra: persistência do contrato, geração dos testes de esquema e retenção do pacote no shell; leitura do contrato; suítes e fixtures; README e documentação corrente; comentário da opção do caminho do contrato.
- Fica para a fase seguinte: a validação de entrada do parcial.
- Resultado mensurável: fixture de contrato com 43 testes verde no novo local; 0 referências ao caminho antigo no código e na documentação corrente; arquivos históricos inalterados.
- Aceite: gerar o shell e conferir o contrato no local por funcionalidade; rodar as suítes e fixtures; comparar a documentação histórica e verificar que não mudou.

### User Story 10 - Fase 10 — Validação de entrada e acionamento seguro (Priority: P10)

- Objetivo: rejeitar entradas que quebram a geração parcial e orientar o operador.
- Entra: entity_package_name como nome simples, sem pontos, no formato ^[a-z][a-z0-9_]*$; identificador sentinela; atributos customizados informados explicitamente; mensagens claras de erro.
- Fica para a fase seguinte: as suítes do parcial e a fixture.
- Resultado mensurável: nome com ponto falha com limpeza e mensagem clara; nome simples passa; 1 pacote por execução válida.
- Aceite: tentar um nome inválido e conferir a falha e a limpeza; repetir com um nome válido e conferir 1 pacote.

### User Story 11 - Fase 11 — Suítes do parcial e fixture própria (Priority: P11)

- Objetivo: proteger o contrato do parcial com verificações automáticas e um cenário fixo.
- Entra: suítes que conferem o descritor (9 opções e 2 conjuntos de arquivos), o POM mínimo, a guarda de pacote, a derivação do caminho e a geração de uma segunda funcionalidade; fixture com contagens esperadas.
- Fica para a fase seguinte: o teste ponta a ponta combinado, a integração contínua e a documentação corrente.
- Resultado mensurável: todas as suítes do parcial verdes; fixture gera o número esperado de arquivos e pacotes.
- Aceite: rodar as suítes e a fixture isoladamente e obter sucesso; uma mudança indevida no descritor ou na guarda faz a verificação falhar.

### User Story 12 - Fase 12 — Teste ponta a ponta, integração contínua e documentação corrente (Priority: P12)

- Objetivo: provar o fluxo completo numa aplicação real e manter a entrega protegida e documentada.
- Entra: geração do shell com 1 funcionalidade; instalação do parcial; inclusão de 1 segunda funcionalidade; autenticação desligada e pasta de testes ligada; teste de fumaça embutido que inicia a aplicação em porta aleatória e chama as rotas /api/clientes e /api/produtos; integração contínua que instala o módulo, roda as suítes do parcial e o teste ponta a ponta; cobertura do gate restrita ao código principal do shell; README, documentação de inferência de opções e comentário da opção do contrato atualizados.
- Fica para a fase seguinte: não há fase seguinte nesta especificação; a Fase 3 do roadmap permanece fora.
- Resultado mensurável: 1 pacote novo; 0 aplicações, 0 descritores de build e 0 autenticações duplicadas; árvore da aplicação intacta; testes verdes; as duas rotas respondem; integração contínua verde.
- Aceite: executar o cenário combinado do início ao fim e obter as duas rotas respondendo com uma única aplicação e um único descritor de build; conferir que a documentação corrente descreve o novo local do contrato.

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
| Roadmap | Plano de longo prazo em etapas; exemplo: Fase 1, Fase 2, Fase 3. | Demanda; Contexto |
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica. | Demanda |
| C2 | Topologia de monolito modular em que cada parte é um pacote dentro da mesma aplicação. | Demanda; Fases 1 e 12 |
| C1 | Topologia em que cada parte é uma biblioteca separada; exemplo: uma biblioteca para médicos e outra para enfermeiros. | Contexto; Escopo |
| Funcionalidade (feature) | Parte do produto que entrega um comportamento de negócio; exemplo: cadastro de cliente. | Demanda; Fases 1 a 12 |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica; exemplo: o pacote de clientes. | Demanda; Fase 1 |
| Pacote base | Prefixo dos pacotes da aplicação; exemplo: br.com.petshopfeliz. | Contexto; Fase 5 |
| Descritor de build | Arquivo que declara como o projeto é compilado e empacotado; exemplo: o POM. | Demanda; Fase 3 |
| Autenticação | Processo de provar quem é o usuário; exemplo: entrar com usuário e senha. | Demanda; Fases 4 e 12 |
| Contrato | Descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade. | Demanda; Fase 5 |
| Opção (flag) | Escolha passada ao gerador para ligar ou desligar uma capacidade; exemplo: ligar ou desligar a autenticação. | Demanda; Fase 2 |
| Catálogo | Lista de opções e conjuntos de arquivos que o gerador conhece; exemplo: as 35 opções do shell. | Demanda; Contexto |
| Conjunto de arquivos (fileset) | Grupo de arquivos que o gerador copia junto; exemplo: o grupo de arquivos de configuração. | Demanda; Fase 1 |
| Pós-processador | Programa que ajusta o projeto depois da geração; exemplo: o programa que apaga pastas quando uma opção está desligada. | Contexto; Fase 7 |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: um cenário com autenticação ligada. | Contexto; Fase 11 |
| Suíte de verificação | Conjunto de verificações automáticas que interrompem a construção quando uma regra é violada. | Contexto; Fase 11 |
| Oráculo de teste | Referência usada para comparar resultados; exemplo: gerar o app completo para conferir o parcial. | Demanda; Escopo |
| Paridade | Igualdade de resultado entre dois caminhos de geração. | Demanda; Escopo |
| Shell (casca) | Estrutura inicial comum de uma aplicação, antes de receber novas funcionalidades. | Contexto; Fase 12 |
| Módulo independente | Parte do gerador que é construída e instalada sozinha, sem depender do build principal. | Fase 1 |
| Coordenadas do artefato | Grupo, artefato e versão que identificam o molde; exemplo: com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT. | Fase 1 |
| Identificador sentinela | Nome inexistente usado só para forçar o modo raiz da geração. | Fases 1 e 10 |
| MVP | Minimum Viable Product: menor versão que entrega valor; exemplo: a primeira fatia ponta a ponta. | Faseamento; Fase 1 |
| Lombok | Biblioteca que gera getters e setters automaticamente; exemplo: evita escrever à mão os métodos de acesso. | Fase 2; Fase 4 |
| Enum | Lista fechada de valores; exemplo: status ATIVO ou INATIVO. | Fase 4 |
| CRUD | Create, Read, Update, Delete: criar, ler, atualizar e apagar registros. | Contexto; Fases 4 e 12 |
| API | Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro. | Contexto |
| JSON | JavaScript Object Notation: formato de texto para dados estruturados. | Contexto; Fase 5 |
| Rota | Endereço que a aplicação expõe para receber chamadas; exemplo: /api/clientes. | Contexto; Fase 12 |
| Integração contínua (CI) | Rotina automática que constrói e testa o projeto a cada mudança. | Fase 12 |
| Gate de cobertura | Verificação automática que exige uma porcentagem mínima de código testado. | Fase 12 |
| Documentação histórica | Registros de ciclos antigos que não devem ser reescritos; exemplo: specs arquivadas. | Contexto; Fase 9 |

Metadiretrizes para o Specify (não são requisitos do produto):
- Este texto é a descrição da feature; produza a especificação a partir dele.
- Foque em WHAT e WHY; não detalhe stack, frameworks, APIs ou estrutura de código. Se a demanda citar stack, preserve apenas como restrição declarada.
- Requisitos funcionais testáveis; critérios de sucesso mensuráveis e agnósticos de tecnologia.
- Máximo de 3 marcadores [NEEDS CLARIFICATION], apenas para decisões críticas. Nesta demanda, nenhuma decisão deve ficar em aberto.
- Registre premissas e não amplie o escopo.
- Preserve nomes, números e restrições citados na demanda.
- Use o contexto do produto apenas para WHAT/WHY e compatibilidade.
- Não copie stack, frameworks, APIs, schemas ou estrutura de código.
- Não copie requisitos de outras features; use o contexto para termos, papéis e compatibilidade.
- Não transforme a spec em inventário retroativo do sistema.
- Preserve os limites de compatibilidade citados.
- Aplique os guardrails de nomenclatura; a lógica de faseamento depende de Fase/Phase no título.
