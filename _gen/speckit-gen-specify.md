/speckit.specify

1. Demanda

O parcial (archetype parcial: gerador que acrescenta uma funcionalidade a uma aplicação já existente) mantém hoje 14 cópias locais dos modelos (templates: textos usados como molde para gerar arquivos) do shell (estrutura inicial comum da aplicação). Doze cópias são idênticas à origem e duas divergem: a entidade (representação de um conceito do negócio que vira cadastro) e o leitor do contrato (descrição dos dados e das escolhas de uma funcionalidade). Assim, uma alteração na origem não chega ao parcial e a diferença tende a aumentar.

A Fase 3 do roadmap (plano de longo prazo em etapas) quer uma fonte única (uma só origem para os modelos, consumida pelos dois caminhos) para os 14 modelos, com guarda (verificação automática que falha quando um estado indesejado volta) contra divergência (diferença entre cópias do mesmo modelo), documentação e suítes (conjuntos de verificações automáticas) atualizadas. A fase não pode criar opção nova, migrar (migração: ato de mover um projeto já gerado para a nova estrutura) projeto já gerado nem mudar comportamento.

O plano organiza a fase em 7 fases: contrato de transformação da entidade; build (processo de compilar, testar e empacotar) do parcial consumindo a fonte; arnês de teste (harness: programa que monta o ambiente de teste e entrega os arquivos a serem verificados) lendo a fonte sincronizada; portão de verificação (gate: checagem automática que bloqueia o avanço quando uma regra falha) dos modelos; remoção das cópias e guarda de divergência; liberação da documentação no teste; documentação pública. A Fase 4 do roadmap, o oráculo de paridade (referência que compara a saída do caminho completo com a do parcial), fica para o ciclo seguinte e não é antecipada.

2. Contexto do produto e compatibilidade (detectado)

- Produto/domínio: gerador de aplicações de API (Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro) na topologia C2 (monolito modular: uma aplicação única organizada em partes internas bem separadas, em que cada parte é um pacote (agrupamento nomeado de código com uma fronteira lógica)). O shell gera a aplicação com uma primeira funcionalidade; o parcial acrescenta novas funcionalidades a uma aplicação existente.
- Usuários e papéis: mantenedor do gerador (altera a origem dos modelos e as guardas); operador (executa o build e a geração parcial); desenvolvedor da funcionalidade (recebe e usa o código gerado).
- Funcionalidades existentes relevantes: geração do shell com 35 opções (flags: escolhas passadas ao gerador para ligar ou desligar uma capacidade) e 18 filesets (grupos de arquivos copiados juntos numa geração); geração parcial com 9 opções e 2 filesets; contrato por funcionalidade; guarda de pacote (verificação que compara o pacote da aplicação com o pacote pedido) com limpeza segura; 14 modelos no parcial; o parcial mantém um POM (Project Object Model: arquivo que declara como o projeto é compilado e empacotado) mínimo; suítes, fixtures (cenários de teste fixos com uma combinação de opções) e cenário combinado (teste que gera o shell e acrescenta uma segunda funcionalidade); seção do parcial no README (arquivo de apresentação e documentação do projeto).
- Termos e glossário: shell, parcial, modelo, fonte única, divergência, guarda, entidade, contrato, autenticação, build, POM, arnês de teste, portão de verificação, oráculo de paridade.
- Regras e restrições: a origem única é a fonte do shell; a derivação é determinística (a mesma origem produz sempre o mesmo resultado) e falha de forma clara se a estrutura esperada da origem mudar; a entidade derivada remove exatamente os dois blocos de autenticação (processo de provar quem é o usuário) e reescreve a condição dos acessórios (regra que decide quando os métodos de acesso são gerados); os métodos de acesso (métodos que leem e gravam os dados de uma entidade) de usuário e senha saem; os outros 13 modelos são byte a byte (comparação exata, caractere por caractere) idênticos à origem; o leitor do contrato passa à forma de localização do shell; 0 cópias locais permanecem; a guarda falha se uma cópia voltar ou se uma transformação extra aparecer; nenhuma opção nova; o catálogo (lista de opções e filesets que o gerador conhece) do shell permanece com 35 opções e 18 filesets; o catálogo do parcial permanece com 9 opções e 2 filesets; nenhum projeto já gerado é migrado; o comportamento do shell e do parcial é preservado; a Fase 4 não é antecipada.
- Limites de compatibilidade: a saída do shell não muda; a saída do parcial continua válida e equivalente nas partes compartilhadas; o parcial continua como módulo separado (parte do gerador construída e instalada sozinha), construído e instalado depois do shell; a guarda da Fase 3 é de fonte e de modelos, não uma comparação byte a byte das saídas geradas; a documentação histórica (registros de ciclos antigos que não devem ser reescritos) não é reescrita; a integração contínua (CI: rotina automática que constrói e testa o projeto a cada mudança) deve instalar o parcial e rodar as suítes e o cenário combinado; os portões de aceite declarados (build raiz, instalação do shell, build e instalação do parcial, cenário combinado, fixtures e verificação opt-in (modo ativado só quando pedido explicitamente) do artefato (produto final do build) instalado) devem ficar verdes.
- Precedentes de sucesso e aceite: a Fase 1 do roadmap está entregue; a Fase 2 foi concluída com o bloco do catálogo lendo a fonte do parcial; as suítes e fixtures existentes, o cenário combinado e a fixture de contrato com 43 testes são a referência de comportamento.
- Non-goals e premissas: não entregar a Fase 4 ou o oráculo de paridade; não migrar projetos já gerados; não criar opção nova; não entregar C1 (topologia em que cada parte é uma biblioteca separada); não gerar múltiplas funcionalidades por execução; não compartilhar as 3 peças de autenticação do shell; não unificar o POM mínimo do parcial com o POM do shell; não comparar byte a byte as saídas geradas. Premissas: o shell e o parcial são construídos no mesmo diretório de trabalho do projeto; a origem do shell está disponível antes do build do parcial; a ordem shell → parcial é obrigatória; são 14 modelos, sendo 12 idênticos e 2 divergentes no estado inicial; a Fase 2 está concluída; o mantenedor único aprova a mudança.
- Fontes: `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/spec.md`; `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/spec.md`; `specs/017-recompose-procedure-files/spec.md`; `README.md` (visão do produto, seção Archetype Parcial e bloco do parcial); `.specify/memory/constitution.md`. Nenhum ADR ou `docs/` foi encontrado.
- Lacunas: não identificado — métricas de adoção externas, outros consumidores dos modelos além de shell e parcial, e frequência real de divergências em produção.

3. Objetivo e valor

Para o mantenedor do gerador, uma alteração em um modelo deve chegar aos dois caminhos sem cópia manual. Para o operador, o build do parcial deve entregar os mesmos modelos do shell sem etapa artesanal. Para o desenvolvedor, o código gerado deve continuar consistente com a origem. O valor é reduzir o risco de divergência silenciosa, diminuir a manutenção e aumentar a confiança de que shell e parcial evoluem juntos.

4. Atores

- Mantenedor do gerador: altera a origem dos modelos, mantém a guarda contra divergência e atualiza a documentação e as suítes.
- Operador: executa o build e a geração parcial e conta com modelos derivados da mesma origem do shell.
- Desenvolvedor da funcionalidade: usa o código gerado e conta com a mesma organização e as mesmas partes compartilhadas do shell.

5. Resultado esperado

- Alterar um modelo na origem e ver o efeito nos dois caminhos, sem cópia manual.
- 1 origem; 14 modelos derivados; 13 byte a byte idênticos; 1 entidade normalizada; 1 leitor de contrato idêntico ao do shell.
- 0 cópias locais no parcial; a guarda falha se uma cópia ou uma transformação extra voltar.
- A saída do shell não muda; a saída do parcial continua válida e equivalente nas partes compartilhadas.
- O README documenta a fonte única; suítes, fixtures, cenário combinado e portões de aceite ficam verdes.

6. Escopo

- Incluído: a regra de derivação dos 14 modelos; a transformação da entidade; a unificação do leitor do contrato; o build do parcial; o arnês de teste e o portão de verificação dos modelos; a remoção das 14 cópias; a guarda contra divergência; a documentação e o teste de consistência.
- Fora de escopo: a Fase 4 e o oráculo de paridade; migração de projetos já gerados; opção nova; C1; geração de múltiplas funcionalidades por execução; compartilhar as 3 peças de autenticação do shell; unificar o POM mínimo do parcial com o POM do shell; comparação byte a byte das saídas geradas; alteração da documentação histórica.
- Premissas: a Fase 1 e a Fase 2 estão entregues; o shell e o parcial são construídos no mesmo diretório de trabalho do projeto; a origem do shell está disponível antes do build do parcial; a ordem shell → parcial é obrigatória; são 14 modelos, sendo 12 idênticos e 2 divergentes no estado inicial; o shell é a origem única; a guarda da fase é de fonte e de modelos; o parcial continua como módulo separado; o mantenedor único aprova a mudança.

7. Faseamento

Diretriz de modelagem da especificação (não é um requisito do produto):
- Estruture a especificação em 7 fases ordenadas, exatamente as fases descritas nesta demanda.
- Cada fase deve virar uma user story (história de usuário: descrição curta de uma necessidade) independente, com título no formato "User Story N - Fase N — <nome> (Priority: PN)", preservando o prefixo padrão do template.
- Não crie uma seção "Fases" fora do template; a fase é a própria user story.
- Cada fase deve ser implementável, testável e demonstrável isoladamente, sem depender de fases futuras.
- As fases seguintes são incrementos coesos; não repita o escopo de fases anteriores.
- Cada fase declara: objetivo, o que entra, o que fica para a fase seguinte, resultado mensurável e critérios de aceite próprios.
- Preserve os nomes, a ordem e as fronteiras das fases da demanda; não subdivida, não agrupe e não reordene.
- Não declare a Fase 1 como MVP (Minimum Viable Product: menor versão que entrega valor).
- Se uma fase não couber em uma execução delimitada da implementação, registre o tamanho no resultado mensurável em vez de subdividir.
- Fase sem resultado mensurável recebe [NEEDS CLARIFICATION].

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

### User Story 1 - Fase 1 — Contrato de Transformação da Entidade (Priority: P1)

**Objetivo**: definir a regra fixa (contrato de transformação) que deriva os 14 modelos da origem do shell, incluindo a transformação da entidade que remove os trechos de autenticação e ajusta a condição dos acessórios.

**Entra**:

- Identificação dos 14 modelos compartilhados: 4 modelos principais e 10 modelos de contrato.
- Regra de derivação que copia 13 modelos sem alteração e transforma somente a entidade.
- Remoção dos dois blocos de autenticação da entidade: campos e construtor (trecho que cria o objeto com os dados iniciais); métodos de acesso de usuário e senha.
- Reescrita da condição dos acessórios para a regra do parcial.
- Validação explícita dos trechos obrigatórios da origem, com falha clara se algum deles desaparecer.
- Garantia de que a entidade derivada preserva a convenção de linha final (a última quebra de linha do arquivo) do parcial.

**Fica para a fase seguinte**: fazer o build do parcial executar essa derivação e empacotar o resultado.

**Resultado mensurável**: 1 regra de derivação; 14 modelos derivados; 13 byte a byte idênticos à origem; 1 entidade derivada sem os campos de usuário e senha; 0 cópias manuais.

**Aceite**: uma execução da derivação produz os 14 arquivos; a remoção ou a alteração de um trecho obrigatório faz a derivação falhar; a saída do shell permanece inalterada.

---

### User Story 2 - Fase 2 — Build do Parcial Consome a Fonte (Priority: P2)

**Objetivo**: fazer o build do parcial derivar os 14 modelos da origem do shell e incluí-los no artefato do parcial, sem depender das cópias locais.

**Entra**:

- Etapa de derivação no build do parcial, antes do empacotamento.
- Artefato do parcial com os 14 modelos derivados, sem depender das cópias locais.
- Leitor do contrato na forma de localização do shell.
- Entidade derivada sem os campos de usuário e senha.

**Fica para a fase seguinte**: fazer o arnês de teste e o portão de verificação lerem a fonte derivada.

**Resultado mensurável**: build limpo do parcial verde; 14 modelos no artefato; 0 dependência de cópias locais; leitor do contrato com a forma do shell; entidade sem os campos de usuário e senha.

**Aceite**: o build limpo do parcial passa; a inspeção do artefato mostra 14 modelos; o leitor do contrato do artefato usa a forma do shell; a entidade não contém os campos de usuário e senha.

---

### User Story 3 - Fase 3 — Harness Lê a Fonte Sincronizada (Priority: P3)

**Objetivo**: fazer o arnês de teste ler os modelos derivados, mantendo o acesso aos recursos próprios do parcial, inclusive o POM mínimo.

**Entra**:

- Acesso aos 14 modelos derivados pela mesma regra da Fase 1.
- Cache (guarda temporária do resultado para não repetir o trabalho) do diretório derivado.
- Acesso separado aos recursos próprios do parcial.
- Comentário e documentação do arnês atualizados.

**Fica para a fase seguinte**: fazer o portão de verificação dos modelos usar o arnês novo.

**Resultado mensurável**: o arnês retorna a entidade transformada e o leitor do contrato do shell; os recursos próprios continuam acessíveis; 0 leitura de cópias locais.

**Aceite**: a chamada do arnês para a entidade retorna o arquivo transformado; o POM mínimo continua sendo lido; nenhum teste depende de cópia local.

---

### User Story 4 - Fase 4 — Template Gate do Parcial (Priority: P4)

**Objetivo**: atualizar o portão de verificação dos modelos (template gate) do parcial para ler os 14 modelos da fonte derivada e afirmar a unificação do leitor do contrato, sem enfraquecer as verificações de comportamento.

**Entra**:

- Leitura dos 14 modelos pelo arnês novo.
- Verificação do leitor do contrato com a forma do shell.
- Manutenção da verificação de ausência dos campos de usuário e senha.
- Manutenção da verificação do método de acesso do identificador com atributos customizados (campos adicionais definidos pelo usuário) desligados.
- Comentário de abertura do teste atualizado.

**Fica para a fase seguinte**: remover as cópias locais e instalar a guarda de divergência.

**Resultado mensurável**: portão verde; 14 modelos lidos da fonte derivada; leitor do contrato com a forma do shell; verificações de comportamento preservadas.

**Aceite**: o portão passa; a verificação do leitor do contrato usa a forma do shell; as verificações de ausência dos campos de usuário e senha e do método de acesso do identificador continuam ativas; nenhuma verificação é removida para acomodar a mudança.

---

### User Story 5 - Fase 5 — Remoção das Cópias e Guarda de Divergência (Priority: P5)

**Objetivo**: remover os 14 modelos locais do parcial e instalar uma guarda que falha se uma cópia voltar ou se a transformação divergir.

**Entra**:

- Remoção dos 14 modelos locais da fonte do parcial.
- 0 modelos locais na fonte do parcial.
- Guarda que verifica 0 cópias, 14 modelos derivados, 13 byte a byte idênticos, entidade normalizada (2 blocos removidos e condição reescrita) e leitor do contrato idêntico ao do shell.
- Verificação opt-in do artefato instalado com 14 modelos.
- Remoção dos diretórios vazios.

**Fica para a fase seguinte**: liberar a documentação da fonte única no teste de consistência.

**Resultado mensurável**: 0 cópias locais; 14 modelos derivados; 13 idênticos; 1 entidade normalizada; 1 leitor do contrato idêntico; a guarda falha antes da remoção e passa depois; uma cópia extra ou uma transformação extra faz a guarda falhar.

**Aceite**: a pasta de modelos do parcial só tem o POM mínimo; o build ainda empacota 14 modelos; a guarda detecta a cópia antes e a ausência depois; uma cópia ou uma transformação extra faz a guarda falhar.

---

### User Story 6 - Fase 6 — Liberação da Documentação no Teste (Priority: P6)

**Objetivo**: permitir que a documentação da fonte única seja publicada, mantendo proibida a antecipação da Fase 4 e do oráculo de paridade.

**Entra**:

- Remoção da proibição do termo "fonte única de modelos" no teste de consistência (verificação automática que compara o README com as regras de documentação).
- Manutenção das proibições de "Fase 4" e de "oráculo de paridade".
- README ainda sem a seção da Fase 3.

**Fica para a fase seguinte**: documentar a fonte única no README.

**Resultado mensurável**: teste verde com o README atual; o termo "fonte única de modelos" é permitido; "Fase 4" e "oráculo de paridade" continuam proibidos.

**Aceite**: o teste passa sem alterar o README; inserir "Fase 4" ou "oráculo de paridade" ainda faz o teste falhar.

---

### User Story 7 - Fase 7 — Documentação da Fonte Única (Priority: P7)

**Objetivo**: documentar no README que os 14 modelos vêm de uma única origem, como a entidade é transformada e que existe guarda contra cópias.

**Entra**:

- Item na seção Archetype Parcial com a origem única dos 14 modelos.
- Explicação da transformação da entidade e da ausência de cópias.
- Referência à guarda que detecta divergência.
- Texto sem menção à Fase 4 ou ao oráculo de paridade.
- Terminologia simples e direta.

**Fica para a fase seguinte**: não há fase seguinte; esta é a fase de fechamento.

**Resultado mensurável**: README documenta 1 origem, 14 modelos, 0 cópias, a transformação da entidade e a guarda; teste de consistência verde; 0 menções à Fase 4 ou ao oráculo de paridade.

**Aceite**: a seção Archetype Parcial contém a fonte única e a guarda; o teste de consistência passa; a documentação histórica não muda; os portões de aceite passam.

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
| Roadmap | Plano de longo prazo em etapas. | Demanda |
| Parcial | Gerador que acrescenta uma funcionalidade a uma aplicação já existente. | Demanda; Fases 1–7 |
| Shell | Estrutura inicial comum da aplicação. | Demanda; Fases 1–5 |
| Modelo (template) | Texto usado como molde para gerar arquivos. | Demanda; Fases 1–7 |
| Fonte única | Uma só origem para os modelos, consumida pelos dois caminhos. | Demanda; Fases 1–7 |
| Divergência | Diferença entre cópias do mesmo modelo. | Demanda; Fase 5 |
| Guarda | Verificação automática que falha quando um estado indesejado volta. | Demanda; Fases 1, 4, 5 e 7 |
| Entidade | Representação de um conceito do negócio que vira cadastro. | Demanda; Fases 1–5 |
| Contrato | Descrição dos dados e das escolhas de uma funcionalidade. | Demanda; Fases 1–5 |
| Autenticação | Processo de provar quem é o usuário. | Contexto; Fases 1, 2 e 5 |
| Build | Processo de compilar, testar e empacotar. | Demanda; Contexto; Fases 1, 2, 5 e 7 |
| POM (Project Object Model) | Arquivo que declara como o projeto é compilado e empacotado. | Contexto; Fases 3 e 5 |
| Arnês de teste (harness) | Programa que monta o ambiente de teste e entrega os arquivos a serem verificados. | Demanda; Fase 3 |
| Portão de verificação (gate) | Checagem automática que bloqueia o avanço quando uma regra falha. | Demanda; Fase 4 |
| Byte a byte | Comparação exata, caractere por caractere. | Contexto; Fases 1, 2 e 5 |
| Suíte | Conjunto de verificações automáticas. | Demanda; Contexto; Fase 7 |
| Fixture | Cenário de teste fixo com uma combinação de opções. | Contexto; Fase 7 |
| Integração contínua (CI) | Rotina automática que constrói e testa o projeto a cada mudança. | Contexto |
| Opt-in | Modo ativado só quando alguém pede explicitamente. | Contexto; Fase 5 |
| Oráculo de paridade | Referência que compara a saída do caminho completo com a do parcial. | Demanda; Fases 6 e 7 |
| Migração | Ato de mover um projeto já gerado para a nova estrutura. | Demanda; Escopo |
| Opção (flag) | Escolha passada ao gerador para ligar ou desligar uma capacidade. | Contexto; Escopo |
| Fileset | Grupo de arquivos copiados juntos numa geração. | Contexto |
| Catálogo | Lista de opções e filesets que o gerador conhece. | Contexto |
| C2 | Topologia de monolito modular em que cada parte é um pacote dentro da mesma aplicação. | Contexto |
| C1 | Topologia em que cada parte é uma biblioteca separada. | Contexto; Escopo |
| API | Forma padronizada de um programa oferecer funções a outro. | Contexto |
| Pacote | Agrupamento nomeado de código com uma fronteira lógica. | Contexto |
| Artefato | Produto final do build. | Contexto; Fases 2 e 5 |
| README | Arquivo de apresentação e documentação do projeto. | Contexto; Fases 6 e 7 |
| Condição dos acessórios | Regra que decide quando os métodos de acesso são gerados. | Contexto; Fase 1 |
| Métodos de acesso | Métodos que leem e gravam os dados de uma entidade. | Contexto; Fases 1, 2 e 4 |
| Documentação histórica | Registros de ciclos antigos que não devem ser reescritos. | Contexto; Fase 7 |
| Cenário combinado | Teste que gera o shell e acrescenta uma segunda funcionalidade. | Contexto |
| Guarda de pacote | Verificação que compara o pacote da aplicação com o pacote pedido. | Contexto |
| Atributos customizados | Campos adicionais definidos pelo usuário. | Fase 4 |
| Cache | Guarda temporária do resultado para não repetir o trabalho. | Fase 3 |
| Teste de consistência | Verificação automática que compara o README com as regras de documentação. | Fases 6 e 7 |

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
