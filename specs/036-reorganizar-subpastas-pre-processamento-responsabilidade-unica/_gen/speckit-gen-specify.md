/speckit.specify

1. Demanda
O projeto tem um sistema de pré-processamento (conjunto de etapas de leitura e preparação antes da geração) formado por prompts (arquivos de instrução que o agente de código lê e executa em uma etapa) lidos em sequência pela LLM (modelo de linguagem; programa que interpreta texto e gera respostas). Esse sistema vive na pasta `llm-maven-flags-inference`, hoje com cinco subpastas (pastas dentro da pasta principal do procedimento), cada uma com vários arquivos. Um refatoramento recente dividiu cada prompt em responsabilidades únicas e estritas, refletidas no nome do arquivo, mas as subpastas que abrigam esses arquivos não receberam a mesma separação: houve granularização nos arquivos, não nas subpastas.

O objetivo é checar as cinco subpastas e seus arquivos, categorizá-los e reorganizá-los em subpastas com responsabilidade única e estrita. Cada arquivo deve continuar tendo uma única responsabilidade, e cada subpasta deve denotar uma categoria exclusiva, na sequência progressiva do fluxo de pré-processamento e inferência (dedução automática de valores a partir do texto da demanda). A ordem numérica deve existir tanto entre as subpastas quanto entre os arquivos dentro de cada subpasta, refletindo a curva progressiva do sistema. A pasta `04-templates-de-contrato` não deve ter seu conteúdo tocado, porque contém apenas exemplos de contrato (objeto JSON — formato de texto para dados estruturados — que descreve os dados entregues pelo módulo) em JSON, sem prompts em Markdown (formato de texto simples com marcações leves). Um exemplo citado na demanda é o agrupamento dos arquivos relativos à modulação e aos módulos do projeto em uma subpasta exclusiva de gerenciamento de módulos, junto com os arquivos de apoio usados exclusivamente por esses prompts.

Esclarecimentos da demanda (preenchidos pelo usuário):
- A reorganização pode renomear ou renumerar os arquivos existentes, ou só movê-los?: Pode renomear e renumerar.
- As referências internas, mapas e testes devem ser atualizados junto com a movimentação?: Atualizar tudo junto.
- A pasta 04-templates-de-contrato mantém nome, número 04 e posição atuais?: Só o conteúdo intacto.
- Referências normativas compartilhadas ficam em pasta comum ou vão para cada categoria?: Comum para as compartilhadas; exclusivas na categoria.
- O texto dos prompts pode ser editado além do ajuste de caminhos e referências?: Só caminhos e referências.

2. Contexto do produto e compatibilidade (detectado)
- Produto/domínio: archetype (molde que gera um projeto de aplicação a partir de um comando) que entrega, aos seus usuários, um procedimento empacotado (conjunto de instruções lido pelo agente de código para executar a geração). O procedimento orienta a inferência de flags (opções que ligam ou desligam capacidades do módulo gerado) e de contrato do módulo.
- Usuários e papéis: mantenedor do archetype (mantém a pasta de prompts, mapas e testes); operador (pessoa que fornece a spec — especificação da feature, ou seja, descrição de uma funcionalidade em uma rodada de trabalho); agente de código (programa que lê o procedimento e executa a geração).
- Funcionalidades existentes relevantes: o procedimento `llm-maven-flags-inference` tem 54 arquivos (48 Markdown e 6 JSON) distribuídos em cinco subpastas com 8, 16, 19, 6 e 5 arquivos; o documento `01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md` é o mapa (documento que lista os arquivos do procedimento e fixa a ordem de execução), inventário único e fonte única da ordem global com 43 documentos de execução; a pasta `04-templates-de-contrato` contém 6 JSON de exemplo; a feature 034 fragmentou os prompts em arquivos de responsabilidade única sem redistribuir as pastas; a feature 030 encurtou os nomes das referências normativas (documentos que fixam uma regra do procedimento); a feature 029 alinhou a política de cópia seletiva do módulo filho.
- Termos e glossário: ver seção Glossário.
- Regras e restrições: a constitution (conjunto de princípios do projeto) exige modularidade por flag e convenção fixa de nomes para artefatos de extensão; cada arquivo tem uma responsabilidade única refletida no nome; a nova distribuição deve criar uma categoria por subpasta, em ordem progressiva e numerada, sem quebrar referências cruzadas nem o encadeamento do procedimento.
- Limites de compatibilidade: o conteúdo dos 6 JSON de `04-templates-de-contrato` deve permanecer intacto; o catálogo de flags e as regras de inferência de negócio não mudam; o comportamento de geração deve permanecer determinístico (propriedade em que a mesma entrada produz a mesma saída) e equivalente ao atual; o procedimento continua sendo lido integralmente pelo agente, arquivo por arquivo; a pasta 04 pode mudar de nome ou número, mas não de conteúdo.
- Precedentes de sucesso e aceite: specs 034 (um assunto por arquivo, mapa e verificações atualizados, geração equivalente), 030 (renomeação com trajeto de referências e testes atualizados) e 029 (política declarada e testes de contrato); suítes de teste de contrato (verificação automatizada que fixa caminho, contagem ou comportamento) do projeto, incluindo o teste de consistência do README (documento de apresentação do projeto) e a verificação de matriz de fixtures.
- Non-goals e premissas: não alterar o conteúdo normativo dos prompts além de caminhos e referências; não alterar o catálogo de flags, os 6 JSON, o pós-processador nem o comportamento de geração; a categorização e a quantidade final de subpastas serão derivadas da leitura dos arquivos, e não de um número fixado na demanda.
- Fontes: `specs/034-fragmentar-prompts-inferencia-responsabilidade-unica/spec.md`, `specs/030-simplificar-filenames-em-llm-maven-flags/spec.md`, `specs/029-monolith-modular-domain-modulation-refactoring/spec.md`, `README.md`, `.specify/memory/constitution.md`, `src/main/resources/llm-maven-flags-inference/01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md`.
- Lacunas: nomes e quantidade final de subpastas não foram prescritos; serão derivados da categorização dos arquivos. Demais campos sem informação adicional: não identificado.

3. Objetivo e valor
O mantenedor precisa localizar uma categoria do procedimento apenas pelo nome da subpasta, e um arquivo apenas pelo nome do arquivo, sem ler vizinhos de outra categoria. O valor é reduzir o esforço de manutenção e tornar previsível a leitura pelo agente, preservando o mesmo resultado de inferência e geração.

4. Atores
- Mantenedor do archetype: cataloga, move, renomeia, renumera e mantém referências, mapas, README e testes coerentes.
- Operador: fornece a spec e continua obtendo o mesmo módulo gerado para a mesma entrada.
- Agente de código: lê as subpastas e os arquivos na ordem progressiva nova sem encontrar caminho inexistente.

5. Resultado esperado
- O procedimento passa a ter subpastas por categoria, em ordem progressiva e numerada, e arquivos numerados em sequência dentro de cada subpasta.
- Cada subpasta denota uma responsabilidade estrita; cada arquivo mantém uma responsabilidade única refletida no nome.
- A pasta de templates de contrato mantém seu conteúdo intacto, ainda que nome ou numeração possam ser ajustados.
- Referências normativas compartilhadas ficam em subpasta comum; referências exclusivas de uma categoria acompanham essa categoria, assim como arquivos de apoio usados exclusivamente por um prompt de categoria.
- Referências internas, mapa, contagens, README e testes de contrato ficam atualizados no mesmo movimento.
- O comportamento de geração e o catálogo de flags permanecem iguais; nenhum caminho antigo permanece em uso operacional.

6. Escopo
- Incluído: categorizar as cinco subpastas e todos os seus prompts e referências; criar e renomear/renumerar subpastas em ordem progressiva; mover, renomear e renumerar arquivos; separar referências normativas compartilhadas das exclusivas; atualizar caminhos e referências nos prompts, no mapa, nas mensagens de parada, no README e nas verificações automatizadas; registrar contagens e distribuição finais; provar não regressão.
- Fora de escopo: alterar o conteúdo normativo dos prompts além de caminhos e referências; alterar o catálogo de flags, as regras de inferência de negócio, os 6 JSON de templates de contrato, o pós-processador, o comportamento de geração ou a constitution; criar ou remover prompts que não decorram da categorização; corrigir problemas alheios à reorganização.
- Premissas: cada arquivo já tem um único assunto; a redistribuição pode mudar nomes e números; o mapa continua sendo a fonte única do inventário e da ordem global; a verificação automatizada existente é o critério de aceite; `graphify-out/` e `target/` são saídas geradas e ficam fora.

7. Faseamento
Diretriz de modelagem da especificação (não é um requisito do produto):
- Estruture a especificação em 6 fases ordenadas.
- Cada fase deve virar uma user story independente, com título no formato "User Story N - Fase N — <nome> (Priority: PN)", preservando o prefixo padrão do template.
- Não crie uma seção "Fases" fora do template; a fase é a própria user story.
- Cada fase deve ser implementável, testável e demonstrável isoladamente, sem depender de fases futuras.
- A Fase 1 é o MVP: a menor fatia que entrega valor de ponta a ponta.
- As fases seguintes são incrementos coesos; não repita o escopo de fases anteriores.
- Cada fase declara: objetivo, o que entra, o que fica para a fase seguinte, resultado mensurável e critérios de aceite próprios.
- Preserve os nomes e a ordem das fases na especificação gerada.

Guardrails de nomenclatura (obrigatórios):
- Mantenha o prefixo "User Story N -".
- Inclua "Fase N — <nome>" no título.
- Exemplo: ### User Story 1 - Fase 1 — Categorização das subpastas (Priority: P1)
- O número da fase, o da user story e a prioridade devem coincidir: Fase 1 → User Story 1 → P1.
- Use "Fase" em português; não misture com inglês.
- Nunca omita Fase do título.
- Não coloque o marcador apenas no corpo da user story.

### User Story 1 - Fase 1 — Inventário e categorização das subpastas e arquivos (Priority: P1)

Como mantenedor do archetype, quero classificar cada prompt das cinco subpastas em uma categoria de responsabilidade única, para saber exatamente o destino de cada arquivo antes de mover qualquer coisa.

- Objetivo: ler as cinco subpastas e todos os seus arquivos e produzir o inventário categorizado, com uma categoria por futuro agrupamento e o destino de cada arquivo.
- Entra: leitura de todos os prompts e referências das cinco subpastas; registro para cada arquivo de: caminho atual, assunto único, categoria proposta, novo nome e nova numeração; identificação das referências normativas compartilhadas (destino comum) e das exclusivas de uma categoria; identificação de arquivos de apoio usados exclusivamente por prompts de uma categoria, como o exemplo de gerenciamento de módulos; registro de que os 6 JSON de `04-templates-de-contrato` são exemplos de dados e não prompts.
- Fica para a fase seguinte: criar, renomear e renumerar subpastas.
- Resultado mensurável: 100% dos prompts e referências classificados em exatamente uma categoria; lista de categorias ordenada pela sequência do fluxo; 0 arquivo sem categoria ou com duas categorias; inventário com contagem atual (54 arquivos, 48 Markdown e 6 JSON, distribuição 8/16/19/6/5) registrada.
- Aceite: cada arquivo aparece uma única vez no inventário; cada categoria tem nome claro; a pasta de templates de contrato fica marcada como conteúdo intacto; as regras de compartilhamento e exclusividade ficam explícitas.

### User Story 2 - Fase 2 — Nova estrutura de subpastas em ordem progressiva (Priority: P2)

Como mantenedor do archetype, quero uma sequência de subpastas numeradas que siga o fluxo do pré-processamento, para que a ordem das pastas comunique a ordem real de uso.

- Objetivo: definir e aplicar a nova lista de subpastas por categoria, na ordem progressiva do fluxo, renomeando ou renumerando as existentes quando necessário.
- Entra: criação das subpastas das categorias definidas na Fase 1; nomes que denotam a responsabilidade da categoria; numeração das subpastas na sequência progressiva, do início da entrada até o relatório final; renomeação ou renumeração permitidas; preservação do conteúdo dos 6 JSON da pasta de templates de contrato, que pode ter nome ou número ajustado; nenhum arquivo de prompt ainda é movido.
- Fica para a fase seguinte: mover, renomear e renumerar os arquivos dentro das novas subpastas.
- Resultado mensurável: 100% das categorias com uma subpasta própria; ordem das subpastas documentada como progressiva; 0 pasta sem responsabilidade definida; conteúdo dos 6 JSON de templates de contrato idêntico ao estado anterior.
- Aceite: cada subpasta denota uma única categoria; a sequência das subpastas segue o fluxo real; a pasta de templates de contrato permanece com os 6 JSON intactos; nomes de subpastas não se repetem.

### User Story 3 - Fase 3 — Redistribuição e renumeração dos arquivos (Priority: P3)

Como mantenedor do archetype, quero mover e renumerar os arquivos para a subpasta da sua categoria, para que a responsabilidade única valha tanto para o arquivo quanto para a pasta que o abriga.

- Objetivo: redistribuir todos os prompts, referências e arquivos de apoio nas subpastas das categorias correspondentes, renomeando e renumerando cada arquivo na ordem progressiva dentro da subpasta.
- Entra: movimentação de cada arquivo para a subpasta da sua categoria; renomeação e renumeração dos arquivos conforme o inventário aprovado; referências normativas compartilhadas para a subpasta comum; referências e arquivos de apoio exclusivos para a subpasta da categoria que os usa; manutenção do conteúdo dos 6 JSON de templates de contrato; remoção das subpastas antigas vazias após a movimentação, sem criar cópia de compatibilidade.
- Fica para a fase seguinte: atualizar referências cruzadas, mapa e mensagens de parada para os caminhos e a ordem novos.
- Resultado mensurável: 100% dos arquivos na subpasta da sua categoria; 100% das subpastas com apenas arquivos da sua responsabilidade; numeração dos arquivos progressiva dentro de cada subpasta; 0 nome duplicado; conteúdo dos 6 JSON de templates de contrato idêntico ao original.
- Aceite: a árvore mostra uma responsabilidade por subpasta e uma responsabilidade por arquivo; nenhum prompt fora da categoria; cada arquivo tem número e nome coerentes com sua posição; a pasta de templates de contrato mantém o conteúdo intacto.

### User Story 4 - Fase 4 — Atualização de referências cruzadas e do mapa (Priority: P4)

Como agente de código, quero encontrar caminhos e ordem corretos no mapa e nos prompts, para seguir o procedimento sem apontar para arquivo inexistente.

- Objetivo: atualizar todas as referências cruzadas dos prompts, o mapa de inventário e ordem global e as mensagens de parada para os novos caminhos, nomes, números e ordem.
- Entra: substituição de caminhos antigos pelos novos em todos os prompts, nas referências normativas e nas mensagens de parada; atualização do mapa com a lista completa de arquivos, cada um uma única vez, na ordem real de uso; atualização das contagens e da distribuição por subpasta; ajuste restrito a caminhos e referências, sem alterar regras, termos ou textos normativos.
- Fica para a fase seguinte: atualizar README, testes de contrato e demais verificações automatizadas.
- Resultado mensurável: 0 referência cruzada apontando para caminho inexistente; 100% dos arquivos do procedimento listados no mapa uma única vez; ordem global correspondente ao fluxo real; contagem e distribuição finais registradas.
- Aceite: nenhum caminho antigo aparece em uso operacional nos prompts, referências ou mapa; o mapa confere com a árvore de subpastas e arquivos; fora dos tokens de caminho e referência, o conteúdo dos prompts permanece o mesmo.

### User Story 5 - Fase 5 — Atualização de README, testes e verificações automatizadas (Priority: P5)

Como mantenedor do archetype, quero README, testes de contrato e verificações automatizadas alinhados à nova árvore, para que o build comprove a coerência da reorganização.

- Objetivo: atualizar toda documentação e verificação automatizada que fixe contagem, caminho, listagem de arquivos ou distribuição do procedimento.
- Entra: atualização do README e das seções que publicam contagens e estrutura do procedimento; atualização dos testes de contrato e das verificações que fixam caminhos, contagens, listas de arquivos obrigatórios, sequência global e referências cruzadas; atualização das listas internas do procedimento usadas para integridade; preservação do catálogo de flags e das regras de negócio.
- Fica para a fase seguinte: verificação final de integridade e não regressão da inferência e da geração.
- Resultado mensurável: 100% das verificações automatizadas passando; 0 caminho antigo em README, testes e documentos do procedimento, exceto registros de migração desta spec; contagens e distribuição do README iguais às da árvore real.
- Aceite: as verificações de contrato, de consistência do README, de cobertura e de mapa passam; nenhuma mensagem de parada aponta para arquivo inexistente; o catálogo de flags permanece inalterado.

### User Story 6 - Fase 6 — Verificação final de integridade e não regressão (Priority: P6)

Como operador, quero confirmar que a reorganização não mudou o resultado da inferência nem da geração, para continuar usando o procedimento com confiança.

- Objetivo: provar que a nova organização preserva o conteúdo normativo, a ordem real de uso, o determinismo e o resultado equivalente da geração.
- Entra: releitura da árvore final conferindo progressividade das subpastas e dos arquivos; conferência de que os 6 JSON de templates de contrato estão intactos; busca de caminhos antigos em todo o trajeto; execução das verificações automatizadas do projeto; comparação do resultado de geração para a mesma entrada antes e depois; confirmação de que catálogo, regras de negócio, pós-processador e constitution não foram alterados.
- Fica para a fase seguinte: não há fase seguinte; esta é a última fase.
- Resultado mensurável: 100% das verificações automatizadas passando; 0 caminho antigo operacional; 0 divergência de resultado na geração para a mesma entrada; 0 alteração nos 6 JSON de templates de contrato; ordem de subpastas e arquivos claramente progressiva.
- Aceite: todos os critérios mensuráveis das fases anteriores continuam válidos; a mesma spec e as mesmas flags produzem o mesmo módulo, os mesmos arquivos e o mesmo contrato; o procedimento é executável do início ao fim sem instrução fora dos arquivos do procedimento.

A spec criada pelo `/speckit.specify` preenche `User Scenarios & Testing`, `Requirements`, `Success Criteria` e `Assumptions`; não omita `Assumptions`.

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
| Pré-processamento | Conjunto de etapas de leitura e preparação antes da geração. | Seção 1 |
| Prompt | Arquivo de instrução que o agente de código lê e executa em uma etapa. | Seção 1 |
| Agente de código | Programa que lê o procedimento e executa a geração. | Seção 1 |
| LLM | Modelo de linguagem; programa que interpreta texto e gera respostas. | Seção 1 |
| Subpasta | Pasta dentro da pasta principal do procedimento. | Seção 1 |
| Inferência | Dedução automática de valores a partir do texto da demanda. | Seção 1 |
| Contrato | Objeto JSON que descreve os dados entregues pelo módulo. | Seção 1 |
| JSON | JavaScript Object Notation; formato de texto para dados estruturados. | Seção 1 |
| Markdown | Formato de texto simples com marcações leves. | Seção 1 |
| Archetype | Molde que gera um projeto de aplicação a partir de um comando. | Seção 2 |
| Procedimento empacotado | Conjunto de instruções lido pelo agente de código para executar a geração. | Seção 2 |
| Flag | Opção que liga ou desliga uma capacidade do módulo gerado. | Seção 2 |
| Spec | Especificação da feature; descrição de uma funcionalidade em uma rodada de trabalho. | Seção 2 |
| Feature | Funcionalidade entregue em uma rodada de trabalho. | Seção 2 |
| Mapa | Documento que lista os arquivos do procedimento e fixa a ordem de execução. | Seção 2 |
| Referência normativa | Documento que fixa uma regra do procedimento. | Seção 2 |
| Constitution | Conjunto de princípios do projeto. | Seção 2 |
| Determinismo | Propriedade em que a mesma entrada produz a mesma saída. | Seção 2 |
| Teste de contrato | Verificação automatizada que fixa caminho, contagem ou comportamento. | Seção 2 |
| README | Documento de apresentação do projeto. | Seção 2 |
| User story | Descrição curta de uma necessidade do usuário. | Faseamento |
| Fase | Etapa fechada da entrega, com resultado próprio. | Faseamento |
| Geração | Produção do projeto ou módulo a partir das flags e do contrato. | Resultado esperado |

Metadiretrizes para o Specify (não são requisitos do produto):
- Identidade da feature (não é um requisito do produto): o usuário forneceu explicitamente `GIT_BRANCH_NAME: 036-reorganizar-subpastas-pre-processamento-responsabilidade-unica` e `SPECIFY_FEATURE_DIRECTORY: specs/036-reorganizar-subpastas-pre-processamento-responsabilidade-unica`; use exatamente esses valores e não gere short name nem numeração próprios.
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
- Aplique os guardrails de nomenclatura; a lógica de faseamento depende de Fase no título.
- Ação obrigatória pós-hook before_specify (não é requisito do produto e NÃO deve ser copiada para spec.md): assim que o hook `before_specify` (`speckit.git.feature`) criar a branch e fizer o checkout nela, antes de escrever `spec.md`, execute nesta ordem: (1) confirme a pós-condição por git: `git -C "C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261221-120342" rev-parse --is-inside-work-tree` deve retornar `true` e `git -C "C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261221-120342" symbolic-ref -q --short HEAD` deve retornar exatamente `036-reorganizar-subpastas-pre-processamento-responsabilidade-unica`; se falhar, o nome divergir ou o HEAD estiver destacado, não ofereça e siga; (2) verifique se o gitk existe com `Get-Command gitk -ErrorAction SilentlyContinue`; se ausente, não ofereça e siga em silêncio; (3) com gitk disponível, chame a ferramenta `question` uma única vez com header `Visualizar branch`, pergunta `Abrir o gitk --all agora para visualizar a branch 036-reorganizar-subpastas-pre-processamento-responsabilidade-unica nesta worktree?` e opções `Abrir gitk --all` (abre a janela no repositório da worktree e segue para a spec) e `Continuar sem abrir` (segue para a spec sem abrir a janela); se a ferramenta `question` não existir ou falhar, imprima o bloco `━━━ PERGUNTA · VISUALIZAR BRANCH ━━━`, com a pergunta e as opções `[1]` e `[2]` descritas, encerre o turno e retome conforme a resposta; não repita a oferta; (4) se a resposta for `Abrir gitk --all`, execute `Start-Process -FilePath "gitk" -ArgumentList "--all" -WorkingDirectory "C:\DEV\SCRIPTS\archetype-v2-eda-wt-20261221-120342"` sem `-Wait` e siga para a spec sem esperar a janela fechar; se a abertura falhar, imprima o bloco `━━━ AVISO · GITK NÃO ABRIU ━━━` com o motivo e siga; (5) em qualquer outro caso, siga para a spec sem abrir o gitk.
