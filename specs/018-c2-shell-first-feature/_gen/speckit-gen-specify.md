/speckit.specify

1. Demanda

Planejar a Fase 1 da implantação do C2 no gerador de aplicações. C2 é uma topologia (forma de organizar as partes de um sistema; exemplo: C2) de monolito modular (uma aplicação única, organizada em partes internas bem separadas; exemplo: um app com médicos e enfermeiros) em que cada parte é um pacote (agrupamento nomeado de código com uma fronteira lógica; exemplo: o pacote de médicos) dentro da mesma aplicação. A Fase 1 deve fazer a geração atual nascer nesse formato: uma aplicação, um descritor de build (arquivo que declara como o projeto é compilado e empacotado; o build é o processo de compilar, testar e empacotar; exemplo: o build gera o arquivo executável), uma infraestrutura compartilhada e a primeira funcionalidade (feature: parte do produto que entrega um comportamento de negócio; exemplo: cadastro de médico) como pacote. O gerador continua completo e continua criando o projeto em uma pasta com o nome do Artifact ID dentro do diretório de saída; a geração de novas funcionalidades em uma aplicação existente fica para a Fase 2. A autenticação (processo de provar quem é o usuário; exemplo: entrar com usuário e senha) continua opcional e precisa ser separada entre a parte genérica e a parte vinculada à entidade (representação de um conceito do negócio que vira um cadastro; exemplo: médico).

Decisões já fechadas: não há agregador (descritor de build que agrupa vários módulos, que são partes separadas do sistema; exemplo: o módulo de médicos; no C2 ele não existe); a entrada da aplicação fica no pacote base (Package Base: prefixo dos pacotes da aplicação; exemplo: `br.com.petshopfeliz`); a infraestrutura compartilhada fica uma única vez; a funcionalidade é um pacote. A autenticação genérica (parte que não depende de uma entidade específica; exemplo: conferir a credencial de acesso, que é um dado que prova quem é o usuário; exemplo: a senha ou o código de acesso) vai para o núcleo compartilhado (parte da aplicação usada por todas as funcionalidades; exemplo: configuração e segurança) e a autenticação vinculada à entidade (parte que depende dos dados de uma entidade; exemplo: buscar o usuário na tabela da entidade) fica na funcionalidade. Os testes passam a espelhar os pacotes principais. O contrato (descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade) continua sendo a fonte da verdade, e os testes de contrato (verificações que comparam o código com o contrato; exemplo: comparar o campo `nome` com o tipo declarado) ficam em um único local dentro da funcionalidade. As rotas compartilhadas (endereços que a aplicação expõe para receber chamadas; exemplo: `/api/medicos`) deixam de ficar dentro da funcionalidade. O README (arquivo de apresentação e documentação do projeto) deixa de tratar C1 (topologia de monolito modular em que cada parte é uma biblioteca separada, ou seja, um conjunto de código pronto para ser reutilizado; exemplo: um app com uma biblioteca para médicos e outra para enfermeiros) e C2 como decisão posterior. A organização é por funcionalidade, nunca por tipo de peça técnica, e vale para C1 e C2; a diferença é quem impõe a fronteira: no C1, a ferramenta de build; no C2, a convenção.

Fases seguintes: a Fase 2 cria o caminho parcial (partial: gerador que acrescenta apenas uma parte a um projeto existente; exemplo: gerar só o pacote de uma nova funcionalidade) para novas funcionalidades; a Fase 3 unifica a origem dos modelos (templates: textos usados como molde para gerar arquivos; exemplo: o modelo de um arquivo de configuração). A execução atual cobre somente a Fase 1. A topologia atual, com uma aplicação completa por entidade, não é o destino; a topologia com vários apps foi descartada por parecer uma divisão em aplicações independentes.

2. Contexto do produto e compatibilidade (detectado)

- Produto/domínio: Gerador de aplicações de API (Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro; exemplo: a lista de operações que o app oferece) para domínios de negócio (áreas do negócio; exemplo: uma clínica). O produto é um archetype (molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica) que cria aplicações com CRUD (Create, Read, Update, Delete: criar, ler, atualizar e apagar registros; exemplo: cadastrar, listar, editar e apagar médicos), autenticação opcional e testes. Hoje cada execução gera uma aplicação completa por entidade; a infraestrutura compartilhada e parte da autenticação ficam dentro da pasta da entidade; os testes não espelham os pacotes; as rotas têm nome de pasta diferente do pacote; o README descreve o alvo de monolito modular, mas ainda trata C1/C2 como decisão posterior.
- Usuários e papéis: Mantenedor do archetype (quem altera e verifica o gerador); operador/desenvolvedor que executa a geração; agente (programa que lê instruções e executa tarefas; exemplo: o programa que lê o procedimento e monta a instrução de geração) que segue o procedimento empacotado (conjunto de instruções que o agente lê para gerar a aplicação; exemplo: o conjunto de 29 arquivos de instrução) e monta o contrato. O README e os documentos de especificação citam o mantenedor e o operador; outros papéis não identificados.
- Funcionalidades existentes relevantes: Geração orientada por opções de configuração (flags: escolhas passadas ao gerador para ligar ou desligar uma capacidade; exemplo: ligar ou desligar a autenticação); contrato que descreve a entidade; CRUD por entidade; autenticação JWT (JSON Web Token: credencial assinada usada para autenticar chamadas; JSON é a abreviação de JavaScript Object Notation, um formato de texto para dados estruturados; exemplo: a credencial que o cliente envia em cada chamada) opcional; testes opcionais; fixtures (cenários de teste fixos com uma combinação de opções; exemplo: um cenário com autenticação ligada e testes desligados) e verificações automáticas; documentação de modularização.
- Termos e glossário: Application Name (nome estável da aplicação; é o mesmo em todas as gerações; exemplo: `petshop-feliz`), Artifact ID (identificador do artefato; o artefato é o produto final do build, como o arquivo que roda a aplicação; no produto, é igual ao Application Name; exemplo: `petshop-feliz`), Entity Package (sufixo do pacote de uma entidade; exemplo: `veterinario`), Entity Class (representação da entidade no código; exemplo: `Veterinario`), monolito modular, C1 e C2.
- Regras e restrições: Um app = um Application Name = um Artifact ID = um JAR (Java ARchive: arquivo compactado que reúne o código executável e seus recursos; exemplo: o arquivo `.jar` que roda a aplicação); N entidades = N pacotes de domínio; cada geração usa o mesmo Application Name; o Package Base nunca é o pacote da entidade; a constituição exige organização por funcionalidade e controle por opções; credenciais nunca entram no repositório. A divisão por funcionalidade vale para C1 e C2; a diferença é quem impõe a fronteira.
- Limites de compatibilidade: O destino continua sendo o diretório de saída com uma pasta nomeada pelo Artifact ID; nenhuma opção, valor de configuração ou biblioteca externa nova; o catálogo (lista de opções e conjuntos de arquivos que o gerador conhece; exemplo: a lista de 35 opções) continua com 35 opções e 18 conjuntos de arquivos (filesets: grupos de arquivos que o gerador copia junto; exemplo: o grupo de arquivos de configuração); o comportamento das opções não muda; o CRUD e a autenticação continuam funcionando; a aplicação gerada compila em Java (linguagem de programação usada pela aplicação gerada; exemplo: a linguagem em que a aplicação é escrita) 17 e 21; projetos já gerados não são migrados.
- Precedentes de sucesso e aceite: As especificações 016 e 017 usam fases com resultado mensurável, teste independente (verificação de que a fase funciona sozinha; exemplo: rodar só a Fase 1 e ver o resultado) e guardas automáticas (verificações que impedem o retorno de um estado indesejado; exemplo: uma verificação que falha se um caminho antigo voltar); o README descreve fixtures e verificações depois da construção; a constituição exige validar antes de culpar o código.
- Non-goals e premissas: Fora do escopo: C1, Kafka (sistema de mensagens entre partes de um sistema; exemplo: o canal de mensagens entre partes), Spring Modulith (biblioteca que organiza módulos dentro de uma aplicação; exemplo: uma biblioteca que separa módulos internos), JPMS (Java Platform Module System: sistema de módulos da linguagem Java; exemplo: o sistema de módulos do Java), agregador, geração de múltiplas funcionalidades, migração (ato de mover um projeto já gerado para a nova estrutura; exemplo: mover um app antigo para a nova estrutura) de projetos, mudança do procedimento do agente e novas opções. Premissas: C2 escolhido; uma aplicação, um descritor de build, sem agregador; o archetype continua completo; a primeira funcionalidade é a única desta fase. Kafka é um eixo de comunicação, não um mecanismo de modularização.
- Fontes: README.md (seções Glossário, Modularização da Aplicação, Testabilidade e Flags); specs/017-recompose-procedure-files/spec.md; specs/016-remove-legacy-redirect/spec.md; specs/015-remove-contract-template-prepositions/spec.md; .specify/memory/constitution.md.
- Lacunas: Não identificados: metas de adoção, tempo de geração, usuários finais da aplicação gerada e critérios de negócio específicos do domínio. Não há spec da feature atual; este texto é a entrada.

3. Objetivo e valor

Para o mantenedor do archetype e para quem gera aplicações: fazer a primeira geração já nascer com a topologia C2, para que novas funcionalidades possam ser acrescentadas como pacotes no mesmo app, sem criar um app novo, sem duplicar a infraestrutura compartilhada e sem reescrever a autenticação. A organização é por funcionalidade, nunca por tipo de peça técnica, e vale para C1 e C2. O valor é reduzir duplicação, manter o comportamento atual do CRUD e preparar a extração futura para C1 sem fazer a extração agora.

4. Atores

- Mantenedor do archetype: altera os modelos, ajusta as verificações e aceita a entrega.
- Operador/desenvolvedor: executa a geração e recebe uma aplicação C2 com a primeira funcionalidade.
- Agente: segue o procedimento empacotado e monta o contrato e a instrução de geração; nesta fase, o procedimento não é alterado.

5. Resultado esperado

- Uma execução do gerador produz uma única aplicação, com um único descritor de build e um único artefato executável.
- A entrada da aplicação fica no pacote base e cobre toda a aplicação; a infraestrutura compartilhada (configuração, rotas e a parte genérica da autenticação) é gerada uma única vez no pacote base.
- A funcionalidade da entidade fica em um pacote próprio, com o CRUD e a parte de autenticação que depende da entidade; a funcionalidade não contém pasta de configuração.
- A autenticação genérica fica no núcleo compartilhado; quando a autenticação está desligada, as duas partes e as chaves de assinatura (códigos secretos usados para validar os acessos; exemplo: a chave que valida a credencial de acesso) são removidas.
- Os testes espelham os pacotes principais: os testes de configuração ficam no núcleo e os testes de contrato ficam em um único local dentro da funcionalidade.
- As rotas compartilhadas ficam no núcleo e o nome da pasta coincide com o pacote.
- O README afirma que C2 é a topologia inicial e que C1 é extração futura.
- As opções existentes, o destino de geração, o CRUD e a autenticação continuam funcionando; a aplicação compila em Java 17 e 21 e as rotas continuam respondendo.

6. Escopo

- Incluído: A Fase 1, que produz o shell (casca: estrutura inicial comum de uma aplicação, antes de receber novas funcionalidades; exemplo: a estrutura inicial com configuração e autenticação) do C2 e a primeira funcionalidade; separação da autenticação; caminho dos testes; rotas; documentação; atualização das verificações e fixtures; critérios de aceite.
- Fora de escopo: C1; agregador; Kafka; Spring Modulith; JPMS; archetype partial; geração de novas funcionalidades em aplicação existente; fonte única de templates; renomear a entrada da aplicação; novas opções, valores de configuração ou bibliotecas externas; migrar projetos existentes; alterar os 29 arquivos do procedimento do agente; alterar a classificação "central/secundário" (classificação que separa artefatos centrais e secundários no procedimento; exemplo: separar o que é principal do que é acessório).
- Premissas: C2 escolhido; uma aplicação, um descritor de build, sem agregador; o archetype continua completo e gera em uma pasta com o nome do Artifact ID dentro do diretório de saída; a autenticação genérica vai para o núcleo e a autenticação vinculada à entidade fica na funcionalidade; os testes de configuração vão para o núcleo e os de contrato ficam na funcionalidade; o estado de partida é o commit 47116f3 (registro de uma versão em um sistema que guarda o histórico de mudanças; exemplo: o registro `47116f3`), com as alterações da sessão anterior sobre Application Name incorporadas; as Fases 2 e 3 não são executadas neste ciclo.

7. Faseamento

Diretriz de modelagem da especificação (não é um requisito do produto):
- Use exatamente as 3 fases já escritas na demanda, na mesma ordem e com as mesmas fronteiras.
- Cada fase deve virar uma user story independente, com título no formato "User Story N - Fase N — <nome> (Priority: PN)", preservando o prefixo padrão do template.
- Não crie uma seção "Fases" fora do template; a fase é a própria user story.
- Cada fase deve ser implementável, testável e demonstrável isoladamente, sem depender de fases futuras.
- Não declare a Fase 1 como MVP (Minimum Viable Product: menor versão que entrega valor); preserve o valor declarado para cada fase.
- Não reordene, não agrupe e não subdivida as fases.
- Cada fase declara: objetivo, o que entra, o que fica para a fase seguinte, resultado mensurável e critérios de aceite próprios.
- Se uma fase não couber em uma execução delimitada do implement, registre o tamanho no resultado mensurável; não a subdivida.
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

### User Story 1 - Fase 1 — Shell C2 + 1ª feature (Priority: P1)

- Objetivo: Fazer a geração atual produzir a casca do C2: uma aplicação, um descritor de build, uma entrada no pacote base, a infraestrutura compartilhada uma única vez e a primeira funcionalidade como pacote.
- Entra: mover a entrada da aplicação, a configuração e as rotas para o pacote base; separar a autenticação em parte genérica no núcleo e parte vinculada à entidade na funcionalidade; remover a pasta de configuração da funcionalidade; promover os testes a pacotes espelhados (a mesma divisão de pacotes do código principal); concentrar os testes de contrato em um único local dentro da funcionalidade; ajustar o pós-processador (programa que ajusta o projeto depois da geração; exemplo: o programa que apaga pastas quando uma opção está desligada), as suítes de verificação (conjuntos de verificações automáticas que interrompem a construção quando uma regra é violada; exemplo: um conjunto de checagens que roda no build) e as fixtures; atualizar o README em quatro pontos: C2 como topologia inicial, pacote base como prefixo, divisão entre núcleo e funcionalidade e local dos testes de contrato.
- Fica para a fase seguinte: o caminho parcial para acrescentar novas funcionalidades a uma aplicação existente, a autenticação para funcionalidades adicionais e a geração de múltiplas funcionalidades.
- Resultado mensurável: 1 aplicação; 1 descritor de build; 1 entrada no pacote base; 0 pastas de configuração dentro da funcionalidade; 4 peças de autenticação genérica no núcleo; 3 peças de autenticação vinculada à entidade na funcionalidade; 1 local único para os testes de contrato; 0 referências a caminhos antigos nas verificações; 35 opções e 18 conjuntos de arquivos preservados; todas as suítes e fixtures verdes; árvore gerada (conjunto de arquivos e pastas produzidos pela geração; exemplo: as pastas e arquivos que saem da geração) conferida; README atualizado em 4 pontos.
- Aceite: a aplicação gerada compila em Java 17 e 21; o CRUD e a autenticação continuam respondendo; com a autenticação desligada, as duas partes da autenticação e as chaves de assinatura não existem; os testes de configuração e de contrato rodam nos locais definidos; nenhuma opção, valor de configuração ou biblioteca externa nova; nenhum projeto já gerado é migrado.

### User Story 2 - Fase 2 — Archetype partial para novas features (Priority: P2)

- Objetivo: Criar o caminho parcial para adicionar novas funcionalidades a uma aplicação C2 já existente, sem recriar a aplicação, sem duplicar a infraestrutura compartilhada e sem gerar autenticação de novo.
- Entra: definir o caminho parcial do archetype; aplicar a nova funcionalidade dentro da aplicação existente; manter a infraestrutura compartilhada e a autenticação do shell intactas; preservar o contrato, o CRUD e os testes da nova funcionalidade; atualizar a documentação e as verificações.
- Fica para a fase seguinte: a fonte única dos templates entre o caminho completo e o parcial.
- Resultado mensurável: uma segunda geração na mesma aplicação acrescenta exatamente 1 pacote de funcionalidade; 0 aplicações novas; 0 descritores de build novos; 0 duplicações de infraestrutura compartilhada; 0 autenticações novas; a funcionalidade anterior permanece intacta; a aplicação continua compilando e testando.
- Aceite: gerar o shell com 1 funcionalidade e depois acrescentar 1 segunda funcionalidade; as rotas das duas funcionam; a autenticação continua a do shell; os testes da nova funcionalidade ficam no local definido; nenhuma opção nova.

### User Story 3 - Fase 3 — Fonte única dos templates (Priority: P3)

- Objetivo: Unificar a origem dos modelos para que o caminho completo e o parcial não mantenham cópias divergentes.
- Entra: definir uma única origem para os modelos; fazer o caminho completo e o parcial consumirem essa origem; prever verificações contra divergência; atualizar a documentação e as verificações.
- Fica para a fase seguinte: não há fase seguinte; esta é a fase de fechamento.
- Resultado mensurável: 1 origem de modelos; 0 cópias divergentes entre o caminho completo e o parcial; o shell e o caminho parcial produzem as mesmas partes compartilhadas e a mesma organização de funcionalidade; todas as suítes e fixtures verdes.
- Aceite: alterar um modelo em uma única origem e ver o efeito nos dois caminhos; nenhuma cópia manual; nenhuma opção nova; documentação alinhada.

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
| Topologia | Forma de organizar as partes de um sistema; exemplo: C2. | Demanda; Contexto |
| Monolito modular | Uma aplicação única, organizada em partes internas bem separadas; exemplo: um app com médicos e enfermeiros. | Demanda; Contexto |
| C2 | Topologia de monolito modular em que cada parte é um pacote dentro da mesma aplicação. | Demanda; Contexto; Fase 1 |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica; exemplo: o pacote de médicos. | Demanda; Resultado; Fases |
| Entidade | Representação de um conceito do negócio que vira um cadastro; exemplo: médico. | Demanda; Contexto |
| Módulo | Parte separada do sistema; exemplo: o módulo de médicos. | Demanda; Contexto |
| Biblioteca | Conjunto de código pronto para ser reutilizado; exemplo: uma biblioteca de datas. | Demanda; Contexto |
| Domínio | Área do negócio; exemplo: uma clínica. | Contexto |
| Descritor de build | Arquivo que declara como o projeto é compilado e empacotado. | Demanda; Contexto; Fase 1 |
| Build | Processo de compilar, testar e empacotar o projeto; exemplo: o build gera o arquivo executável. | Demanda; Contexto |
| Funcionalidade (feature) | Parte do produto que entrega um comportamento de negócio; exemplo: cadastro de médico. | Demanda; Fases |
| Autenticação | Processo de provar quem é o usuário; exemplo: entrar com usuário e senha. | Demanda; Contexto; Resultado; Fases |
| Credencial | Dado que prova quem é o usuário; exemplo: a senha ou o código de acesso. | Demanda; Contexto |
| Agregador | Descritor de build que agrupa vários módulos; no C2 ele não existe. | Demanda; Escopo |
| Núcleo compartilhado (base) | Parte da aplicação usada por todas as funcionalidades; exemplo: configuração e segurança. | Demanda; Resultado; Fase 1 |
| Autenticação genérica | Parte da autenticação que não depende de uma entidade específica; exemplo: conferir a credencial de acesso. | Demanda; Resultado; Fase 1 |
| Autenticação vinculada à entidade | Parte da autenticação que depende dos dados de uma entidade; exemplo: buscar o usuário na tabela da entidade. | Demanda; Resultado; Fase 1 |
| Contrato | Descrição dos dados e das escolhas de uma funcionalidade; exemplo: a lista de campos e tipos de uma entidade. | Demanda; Contexto |
| Teste de contrato | Verificação que compara o código com o contrato; exemplo: comparar o campo `nome` com o tipo declarado. | Demanda; Resultado; Fase 1 |
| Rota | Endereço que a aplicação expõe para receber chamadas; exemplo: `/api/medicos`. | Demanda; Resultado |
| README | Arquivo de apresentação e documentação do projeto. | Demanda; Resultado; Fase 1 |
| C1 | Topologia de monolito modular em que cada parte é uma biblioteca separada; exemplo: um app com uma biblioteca para médicos e outra para enfermeiros. | Demanda; Contexto; Fase 1 |
| Partial (parcial) | Gerador que acrescenta apenas uma parte a um projeto existente; exemplo: gerar só o pacote de uma nova funcionalidade. | Demanda; Fase 2 |
| Template (modelo) | Texto usado como molde para gerar arquivos; exemplo: o modelo de um arquivo de configuração. | Demanda; Fase 3 |
| API | Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro; exemplo: a lista de operações que o app oferece. | Contexto; Resultado |
| Archetype | Molde de projeto que gera outros projetos a partir de um modelo; exemplo: um molde que cria um app de clínica. | Contexto |
| CRUD | Create, Read, Update, Delete: criar, ler, atualizar e apagar registros; exemplo: cadastrar, listar, editar e apagar médicos. | Contexto; Resultado; Fases |
| Opção de configuração (flag) | Escolha passada ao gerador para ligar ou desligar uma capacidade; exemplo: ligar ou desligar a autenticação. | Contexto; Escopo |
| JWT | JSON Web Token: credencial assinada usada para autenticar chamadas; JSON é a abreviação de JavaScript Object Notation, um formato de texto para dados estruturados; exemplo: a credencial que o cliente envia em cada chamada. | Contexto; Fase 1 |
| Fixture | Cenário de teste fixo com uma combinação de opções; exemplo: um cenário com autenticação ligada e testes desligados. | Contexto; Fases |
| Agente | Programa que lê instruções e executa tarefas; exemplo: o programa que lê o procedimento e monta a instrução de geração. | Contexto; Atores |
| Procedimento empacotado | Conjunto de instruções que o agente lê para gerar a aplicação; exemplo: o conjunto de 29 arquivos de instrução. | Contexto; Escopo |
| Application Name | Nome estável da aplicação; é o mesmo em todas as gerações; exemplo: `petshop-feliz`. | Contexto; Escopo |
| Artefato | Produto final do build; exemplo: o arquivo que roda a aplicação. | Contexto; Resultado; Fase 1 |
| Artifact ID | Identificador do artefato; no produto, é igual ao Application Name; exemplo: `petshop-feliz`. | Contexto; Escopo |
| Package Base | Prefixo dos pacotes da aplicação; exemplo: `br.com.petshopfeliz`. | Demanda; Contexto |
| Entity Package | Sufixo do pacote de uma entidade; exemplo: `veterinario`. | Contexto |
| Entity Class | Representação da entidade no código; exemplo: `Veterinario`. | Contexto |
| JAR | Java ARchive: arquivo compactado que reúne o código executável e seus recursos; exemplo: o arquivo `.jar` que roda a aplicação. | Contexto |
| Catálogo | Lista de opções e conjuntos de arquivos que o gerador conhece; exemplo: a lista de 35 opções. | Contexto |
| Conjunto de arquivos (fileset) | Grupo de arquivos que o gerador copia junto; exemplo: o grupo de arquivos de configuração. | Contexto |
| Java | Linguagem de programação usada pela aplicação gerada; exemplo: a linguagem em que a aplicação é escrita. | Contexto; Resultado; Escopo |
| Teste independente | Verificação de que a fase funciona sozinha; exemplo: rodar só a Fase 1 e ver o resultado. | Contexto |
| Guarda | Verificação automática que impede o retorno de um estado indesejado; exemplo: uma verificação que falha se um caminho antigo voltar. | Contexto; Fase 3 |
| Kafka | Sistema de mensagens entre partes de um sistema; exemplo: o canal de mensagens entre partes. | Escopo |
| Spring Modulith | Biblioteca que organiza módulos dentro de uma aplicação; exemplo: uma biblioteca que separa módulos internos. | Escopo |
| JPMS | Java Platform Module System: sistema de módulos da linguagem Java; exemplo: o sistema de módulos do Java. | Escopo |
| Migração | Ato de mover um projeto já gerado para a nova estrutura; exemplo: mover um app antigo para a nova estrutura. | Contexto; Escopo |
| Shell (casca) | Estrutura inicial comum de uma aplicação, antes de receber novas funcionalidades; exemplo: a estrutura inicial com configuração e autenticação. | Escopo; Fase 1 |
| Classificação "central/secundário" | Classificação que separa artefatos centrais e secundários no procedimento; exemplo: separar o que é principal do que é acessório. | Escopo |
| Commit | Registro de uma versão em um sistema que guarda o histórico de mudanças; exemplo: o registro `47116f3`. | Escopo |
| Suíte de verificação | Conjunto de verificações automáticas que interrompem a construção quando uma regra é violada; exemplo: um conjunto de checagens que roda no build. | Fase 1 |
| Pós-processador | Programa que ajusta o projeto depois da geração; exemplo: o programa que apaga pastas quando uma opção está desligada. | Fase 1 |
| Árvore gerada | Conjunto de arquivos e pastas produzidos pela geração; exemplo: as pastas e arquivos que saem da geração. | Fase 1 |
| Chave de assinatura | Códigos secretos usados para validar os acessos; exemplo: a chave que valida a credencial de acesso. | Resultado; Fase 1 |

Metadiretrizes para o Specify (não são requisitos do produto):
- Este texto é a descrição da feature; produza a especificação a partir dele.
- Foque em WHAT e WHY; não detalhe stack, frameworks, APIs ou estrutura de código. Se a demanda citar stack, preserve apenas como restrição declarada.
- Requisitos funcionais testáveis; critérios de sucesso mensuráveis e agnósticos de tecnologia.
- Máximo de 3 marcadores [NEEDS CLARIFICATION], apenas para decisões críticas.
- Registre premissas e não amplie o escopo.
- Preserve nomes, números e restrições citados na demanda.
- Use o contexto do produto apenas para WHAT/WHY e compatibilidade.
- Não copie stack, frameworks, APIs, schemas ou estrutura de código.
- Não copie requisitos de outras features; use o contexto para termos, papéis e compatibilidade.
- Não transforme a spec em inventário retroativo do sistema.
- Preserve os limites de compatibilidade citados.
- Aplique os guardrails de nomenclatura; a lógica de faseamento depende de Fase/Phase no título.
