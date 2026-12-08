/speckit.specify

1. Demanda

A F5 macro do roadmap C2 é a documentação do sistema de modularização. O README (arquivo de apresentação e documentação do projeto) precisa explicar, de ponta a ponta, como o shell (estrutura inicial que cria a aplicação) e o parcial (gerador que acrescenta uma funcionalidade a uma aplicação existente) produzem e ampliam uma aplicação C2 (topologia em que cada parte é um pacote dentro de uma única aplicação). Hoje a informação está espalhada em seções parciais; a documentação do oráculo de paridade (comparação automática entre duas saídas que deveriam ser iguais) ficou fora da F4 por decisão registrada; e a seção de integração contínua (CI, rotina automática que constrói e testa o projeto a cada mudança) ainda descreve um pipeline antigo.

A entrega deve criar uma seção didática única no README, com diagrama e exemplo passo a passo: o shell cria Cliente; o parcial acrescenta Produto. A seção deve cobrir a topologia C2, as duas rotas, o núcleo compartilhado, o contrato por funcionalidade, a fonte única dos modelos, a guarda contra divergência, o oráculo de paridade, o catálogo de opções e filesets (grupos de arquivos copiados juntos numa geração), os limites, os testes e a integração contínua.

A checagem de consistência do README (verificação automática que compara o README com regras de documentação) deve ser atualizada para permitir os termos da F4 já concluída e para impedir contagens fixas de pastas, suítes, checks e fixtures. Nenhum código de produção, catálogo, opção, fileset ou comportamento do gerador muda.

2. Contexto do produto e compatibilidade (detectado)

- Produto/domínio: archetype Maven (molde que gera projetos a partir de um comando) que produz aplicações Spring Boot com topologia C2: uma aplicação, um POM (Project Object Model: arquivo que declara como o projeto é compilado e empacotado), um jar e N pacotes de domínio.
- Usuários e papéis: mantenedor do gerador (mantém o archetype e a documentação); operador ou desenvolvedor (gera a aplicação e acrescenta funcionalidades); leitor ou recém-chegado (consulta o README para entender e operar o sistema); integração contínua (executa as verificações automáticas).
- Funcionalidades existentes relevantes: o shell C2 com a primeira funcionalidade; o archetype parcial que acrescenta funcionalidades; a fonte única dos 14 modelos com guarda contra divergência; o oráculo de paridade opt-in; o pipeline de integração contínua com instalação, cenário combinado, paridade, fixtures e contrato do JAR instalado.
- Termos e glossário: shell, parcial, C2, C1, fonte única, guarda, oráculo de paridade, fatia compartilhada, opt-in, contrato por funcionalidade, catálogo, fileset, README, teste de consistência, documentação histórica.
- Regras e restrições: nenhuma opção nova; o catálogo do shell permanece com 35 opções e 18 filesets; o do parcial, com 9 opções e 2 filesets; nenhum projeto já gerado é migrado; nenhum comportamento do gerador muda; a documentação histórica não é reescrita; o README não publica contagens fixas de suítes, checks, fixtures ou pastas; C1 fica fora.
- Limites de compatibilidade: o README é o documento público; `_gen` e `specs` são registros históricos; a checagem de consistência precisa continuar verde; o código de produção e o catálogo não são alterados.
- Precedentes de sucesso e aceite: a F4 está concluída e mergeada; o oráculo de paridade já é executado pelo CI; a fonte única já está documentada na seção Archetype Parcial; o parcial já tem seção própria; o shell já tem a seção de modularização; a checagem de consistência já protege contagens e termos proibidos.
- Non-goals e premissas: C1, geração de múltiplas funcionalidades por execução, compartilhamento das 3 peças de autenticação do shell, unificação do POM mínimo com o POM do shell, migração de projetos já gerados, alteração de código de produção, alteração de catálogo e reescrita da documentação histórica ficam fora. O mantenedor único aprova a mudança.
- Fontes: `README.md`; `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/spec.md`; `specs/021-c2-modular-monolith-domain-part3-single-source-templates/spec.md`; `specs/022-c2-modular-monolith-domain-part4-oraculo-paridade/spec.md`; `.specify/memory/constitution.md`. Não há `docs/`, ADRs nem `AGENTS.md` no projeto.
- Lacunas: não há `docs/` nem ADRs; a pasta da F5 ainda não existe; não há processo formal de aprovação por múltiplas pessoas, então se assume mantenedor único.

3. Objetivo e valor

O objetivo é transformar o README na explicação pública, didática e coerente do sistema de modularização C2. O valor é para o mantenedor, que passa a ter uma fonte única de documentação; para o operador, que entende como criar a aplicação e como acrescentar funcionalidades; e para o leitor recém-chegado, que consegue compreender o todo e operar as duas rotas sem procurar informação dispersa. A entrega também fecha a dívida documental deixada pela F4 e mantém a documentação alinhada ao código já verificado.

4. Atores

- Mantenedor do gerador: atualiza o README, a checagem de consistência e a seção de integração contínua.
- Operador ou desenvolvedor: usa o shell e o parcial, seguindo as duas rotas documentadas.
- Leitor ou recém-chegado: consulta o README para entender a topologia, as rotas, o contrato e os limites.
- Integração contínua: executa a checagem de consistência e os demais portões.

5. Resultado esperado

- O README contém uma seção única com a visão ponta a ponta do sistema C2, incluindo diagrama e exemplo Cliente → Produto.
- A seção explica as duas rotas, o núcleo compartilhado, o contrato por funcionalidade, a fonte única, a guarda, o oráculo, o catálogo, os limites, os testes e a integração contínua.
- A checagem de consistência permite os termos da F4 e do oráculo, bloqueia contagens fixas de pastas e continua verde.
- A seção de integração contínua descreve os seis passos atuais, na ordem correta.
- A documentação histórica permanece intacta; nenhum código de produção, catálogo, opção, fileset ou comportamento muda.

6. Escopo

- Incluído: criar a seção do sistema no README; adicionar o item no índice; liberar os termos da F4 no teste de consistência; remover a contagem fixa de pastas; bloquear novas contagens de pastas; atualizar a seção de CI para os seis passos; instalar a guarda anti-drift da nova seção.
- Fora de escopo: C1; geração de múltiplas funcionalidades por execução; compartilhamento das 3 peças de autenticação do shell; unificação do POM mínimo com o POM do shell; migração de projetos já gerados; alteração de código de produção, catálogo, opções, filesets ou comportamento; reescrita da documentação histórica; atualização do cronograma do projeto.
- Premissas: a F4 está concluída; a F5 é a fase macro de documentação; o README é o documento público; nenhuma opção nova é criada; o mantenedor único aprova a mudança; a pasta da F5 ainda não existe e será criada pelo Specify.

7. Faseamento

Diretriz de modelagem da especificação (não é um requisito do produto):
- Estruture a especificação em 7 fases ordenadas.
- Cada fase deve virar uma user story independente, com título no formato "User Story N - Fase N — <nome> (Priority: PN)", preservando o prefixo padrão do template.
- Não crie uma seção "Fases" fora do template; a fase é a própria user story.
- Cada fase deve ser implementável, testável e demonstrável isoladamente, sem depender de fases futuras.
- A Fase 1 é a primeira fatia de compatibilidade, não é MVP e não deve ser declarada como MVP.
- As fases seguintes são incrementos coesos; não repita o escopo de fases anteriores.
- Cada fase declara: objetivo, o que entra, o que fica para a fase seguinte, resultado mensurável e critérios de aceite próprios.
- Preserve os nomes e a ordem das fases na especificação gerada.

Guardrails de nomenclatura (obrigatórios):
- Mantenha o prefixo "User Story N -".
- Inclua "Fase N — <nome>" no título.
- O número da fase, o da user story e a prioridade devem coincidir: Fase 1 → User Story 1 → P1.
- Use "Fase" em português; não misture com "Phase".
- Nunca omita Fase/Phase do título.
- Não coloque o marcador apenas no corpo da user story.

### User Story 1 - Fase 1 — Liberar os termos da F4 no teste (Priority: P1)

- Objetivo: permitir que o README documente a F4 concluída e o oráculo de paridade, mantendo a proibição da fase anterior da fonte única.
- Entra: a checagem de consistência do README deixa de proibir "Fase 4" e "oráculo de paridade"; a proibição de "Fase 3" permanece; o comentário da checagem é atualizado.
- Fica para a fase seguinte: remover a contagem fixa de pastas do README.
- Resultado mensurável: 1 checagem atualizada; 0 menções a "Fase 3" no README; o README ainda não contém "Fase 4" nem "oráculo de paridade" nesta fase; build verde.
- Aceite: a checagem passa com o README atual; inserir "Fase 4" ou "oráculo de paridade" não faz a checagem falhar; "Fase 3" continua proibida; o README não muda nesta fase.

### User Story 2 - Fase 2 — Remover a contagem fixa de pastas do README (Priority: P2)

- Objetivo: retirar do README a contagem fixa "22 pastas" e descrever o mecanismo "1 pasta = 1 cenário".
- Entra: a linha do mapa que publica "22 pastas" passa a dizer "1 pasta = 1 cenário".
- Fica para a fase seguinte: impedir que novas contagens de pastas voltem.
- Resultado mensurável: 0 ocorrências de "22 pastas"; 1 ocorrência de "1 pasta = 1 cenário"; build verde.
- Aceite: o README não publica contagem fixa de pastas; o mapa continua legível; a checagem de consistência passa.

### User Story 3 - Fase 3 — Bloquear contagens de pastas no teste (Priority: P3)

- Objetivo: fazer a checagem de consistência falhar se uma contagem fixa de pastas voltar.
- Entra: a regra que já bloqueia contagens de suítes, checks e fixtures passa a bloquear também contagens de pastas.
- Fica para a fase seguinte: abrir a seção do sistema no README.
- Resultado mensurável: 1 regra ampliada; 0 contagens de pastas no README; build verde.
- Aceite: a checagem passa; uma linha com "N pastas" faz a checagem falhar; nenhuma contagem existente é enfraquecida.

### User Story 4 - Fase 4 — Abrir a seção do sistema no README (Priority: P4)

- Objetivo: criar a visão ponta a ponta do sistema C2, com topologia, duas rotas e exemplo Cliente → Produto.
- Entra: item no índice; nova seção; subseções de topologia e limites, duas rotas e exemplo; diagrama; exemplo com a aplicação `clinica-dr-antonio`, a entidade `Cliente` e a entidade `Produto`; comandos de instalação do shell e do parcial.
- Fica para a fase seguinte: documentar arquitetura, contrato e fonte única.
- Resultado mensurável: 1 seção; 1 diagrama; 1 exemplo; 2 rotas; 1 aplicação; 2 contratos; 0 mudanças de produção.
- Aceite: a seção existe; o índice aponta para ela; o exemplo mostra Cliente e Produto; a checagem de consistência passa.

### User Story 5 - Fase 5 — Documentar arquitetura, contrato e fonte única (Priority: P5)

- Objetivo: explicar o núcleo compartilhado, o pacote por funcionalidade, o contrato por funcionalidade, a fonte única e a guarda.
- Entra: subseções 4 a 7; 4 peças de autenticação genérica no núcleo e 3 vinculadas à entidade; os caminhos do contrato por funcionalidade; 14 modelos, 13 idênticos ao shell e 1 entidade transformada; 0 cópias locais; catálogo 35/18 no shell e 9/2 no parcial.
- Fica para a fase seguinte: documentar oráculo, limites, testes e integração contínua.
- Resultado mensurável: 4 subseções; 1 contrato por funcionalidade; 14 modelos; 13 + 1; 0 cópias locais; catálogo 35/18 e 9/2.
- Aceite: a seção explica o núcleo e a funcionalidade; o contrato por funcionalidade; a fonte única e a guarda; o catálogo; a checagem de consistência passa.

### User Story 6 - Fase 6 — Documentar oráculo, limites, testes e CI (Priority: P6)

- Objetivo: explicar o oráculo de paridade, os limites, o pipeline de testes e a integração contínua, e atualizar a seção de CI para os seis passos.
- Entra: subseção do oráculo com 20 arquivos da fatia compartilhada (4 classes principais, 15 arquivos de contrato e 1 contrato JSON); normalização de apenas 3 nomes; os rótulos faltando na esquerda, faltando na direita e conteúdo difere; o modo opt-in; a lista de limites; os seis comandos; a seção de CI atualizada; os links de aprofundamento.
- Fica para a fase seguinte: instalar a guarda anti-drift da nova seção.
- Resultado mensurável: 1 subseção do oráculo; 1 lista de limites; 6 comandos; 1 seção de CI atualizada; 0 contagens fixas; 0 mudanças de produção.
- Aceite: a seção explica o oráculo e o opt-in; a seção de CI lista os seis passos na ordem; a checagem de consistência passa.

### User Story 7 - Fase 7 — Guarda anti-drift da nova seção (Priority: P7)

- Objetivo: impedir que a nova seção e o pipeline de CI desapareçam ou divirjam sem falhar o build.
- Entra: 11 checagens novas para a seção, as duas rotas, o contrato, a fonte única, a guarda, o oráculo, os limites, o exemplo, o catálogo, os seis comandos e a distinção entre teste e produção.
- Fica para a fase seguinte: não há fase seguinte; esta é a fase de fechamento.
- Resultado mensurável: 11 checagens novas; 0 falhas; 0 contagens fixas; build verde.
- Aceite: o build passa; as 11 checagens passam; remover um token obrigatório faz a checagem correspondente falhar; nenhuma verificação existente é enfraquecida.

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

Metadiretrizes para o Specify (não são requisitos do produto):
- Identidade da feature (não é um requisito do produto): o usuário forneceu explicitamente `GIT_BRANCH_NAME: 023-c2-modular-monolith-domain-part5-modularization-docs` e `SPECIFY_FEATURE_DIRECTORY: specs/023-c2-modular-monolith-domain-part5-modularization-docs`; use exatamente esses valores e não gere short name nem numeração próprios.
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
- A spec criada pelo `/speckit.specify` preenche `User Scenarios & Testing`, `Requirements`, `Success Criteria` e `Assumptions`; não omita `Assumptions`.
