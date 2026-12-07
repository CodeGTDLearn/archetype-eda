/speckit.specify

1. Demanda
Criar um oráculo de paridade (referência automática que compara duas saídas e diz se são iguais) entre o caminho completo de geração e o caminho parcial. Hoje a feature gerada pelo caminho completo e a mesma feature gerada pelo caminho parcial nunca são comparadas; uma divergência de arquivo ou de conteúdo passa sem falha. O oráculo deve gerar as duas aplicações com o mesmo cenário fixo e comparar apenas a fatia compartilhada (conjunto de arquivos que os dois caminhos devem produzir iguais).

A comparação roda em modo opt-in (modo ligado só quando pedido explicitamente) e precisa provar que detecta divergência, inclusive por uma contraprova com alteração artificial. O build padrão continua barato: executa apenas as checagens sintéticas do comparador e não aciona geração real. O portão também entra na integração contínua (CI, rotina automática que constrói e testa a cada mudança).

Não há mudança de comportamento do produto: nenhuma opção nova, nenhuma alteração de catálogo (lista de opções do gerador) e nenhuma alteração no código de produção. A entrega é uma verificação adicional que falha quando os dois caminhos divergem.

2. Contexto do produto e compatibilidade (detectado)
- Produto/domínio: um gerador (molde que cria projetos a partir de um comando) de módulos de API (Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro) em arquitetura C2 (monolito modular: cada parte é um pacote dentro de uma única aplicação). Há dois caminhos: o shell (estrutura inicial completa da aplicação) e o parcial (gerador que acrescenta uma funcionalidade a uma aplicação já existente).
- Usuários e papéis: o mantenedor do gerador, que aprova e revisa; o operador, que gera aplicações e funcionalidades; o agente de código, que executa o procedimento empacotado; os times que geram módulos.
- Funcionalidades existentes relevantes: geração pelo caminho completo com 35 opções e 18 filesets (grupos de arquivos copiados juntos numa geração); geração parcial com 9 opções e 2 filesets; fonte única dos modelos entre shell e parcial, com guarda contra divergência de fonte; cenário combinado (teste que gera o shell e acrescenta uma segunda funcionalidade); fixtures (cenários de teste fixos com uma combinação de opções); verificação opt-in do artefato instalado.
- Termos e glossário: shell, parcial, fatia compartilhada, contrato de dados (descrição dos dados e das escolhas de uma funcionalidade), guarda, portão de verificação, opt-in, suíte, runner, normalização, contraprova, documentação histórica.
- Regras e restrições: a guarda da feature anterior é de fonte e de modelos, não uma comparação byte a byte (exata, caractere por caractere) das saídas geradas; a Fase 4 do roadmap — o oráculo de paridade — foi explicitamente deixada de fora daquela feature; a prova de detecção é obrigatória; nenhuma trava existente pode ser removida; instalação limpa antes de diagnosticar.
- Limites de compatibilidade: nenhuma opção nova; 35 de 35 opções e 18 de 18 filesets do shell preservados; 9 de 9 opções e 2 de 2 filesets do parcial preservados; 0 projetos já gerados migrados; 0 mudanças na saída do shell e do parcial; a matriz de fixtures permanece com 26 cenários; a documentação histórica não é reescrita.
- Precedentes de sucesso e aceite: build raiz, instalação do shell, build e instalação do parcial, cenário combinado, fixtures e verificação opt-in ficam verdes; suítes imprimem resumo final de aprovação; cada suíte é registrada no runner e coberta pelas checagens de cobertura e de consistência do README.
- Non-goals e premissas: documentar o oráculo no README é etapa posterior; liberar os termos proibidos na checagem de consistência do README é etapa posterior; extrair os helpers de geração para um harness compartilhado é refatoração opcional; criar fixture permanente de paridade não é necessário; unificar os assets do pós-processador (programa que ajusta o projeto depois da geração) dos dois caminhos está fora do escopo.
- Fontes: `specs/021-c2-modular-monolith-domain-part3-single-source-templates/spec.md`, `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/spec.md`, `specs/018-c2-modular-monolith-domain-part1-shell-first-feature/spec.md` (nome), `README.md` (seções de testes e Archetype Parcial), `_gen/speckit-gen-constitution.md`, `AGENTS.md`, `.github/workflows/ci.yml` (comportamento observável da ordem dos passos).
- Lacunas: não identificado o número de arquivos comparáveis quando o cenário muda de entidade; não identificado o tempo aceitável do modo opt-in na CI (não há meta de desempenho declarada).

3. Objetivo e valor
Para o mantenedor e para o operador do gerador: provar, de forma automática e repetível, que a mesma funcionalidade gerada pelos dois caminhos é igual na parte que deveria ser igual. O valor é confiança: uma divergência passa a ser falha visível, e não descoberta tardia em uma aplicação já gerada.

4. Atores
- Mantenedor do gerador: roda a verificação, recebe a lista de diferenças e corrige a fonte.
- Operador: gera aplicações e funcionalidades e depende de que os dois caminhos produzam a mesma fatia.
- Integração contínua: executa o portão a cada mudança e bloqueia a linha principal quando há divergência.
- Agente de código: lê o resultado da verificação e usa a lista de diferenças para orientar a correção.

5. Resultado esperado
- Duas árvores geradas com o mesmo cenário fixo, uma por cada caminho, são comparadas somente na fatia compartilhada.
- Quando as fatias são iguais, a verificação passa e informa quantos arquivos comparou.
- Quando um arquivo falta, sobra ou tem conteúdo diferente, a verificação falha e lista cada diferença com um rótulo que distingue falta, sobra e conteúdo diferente.
- Uma alteração artificial aplicada a uma das fatias é detectada, provando que o comparador não aprova por omissão.
- O build padrão não gera aplicações e continua rápido; o modo de comparação real só roda quando pedido.
- A verificação aparece como portão na integração contínua, depois do cenário combinado.

6. Escopo
- Incluído: comparador de fatias com normalização de nomes esperadamente diferentes; provas sintéticas de igualdade, alteração, arquivo extra e arquivo faltante; registro da suíte nova no runner; comparação real opt-in das duas gerações; contraprova com alteração artificial; passo opt-in na integração contínua.
- Fora de escopo: documentar a paridade no README; liberar termos proibidos na checagem de consistência do README; renomear o job da integração contínua; extrair os helpers de geração para um harness compartilhado; criar fixture permanente de paridade; alterar a spec histórica da feature anterior; unificar os assets do pós-processador dos dois caminhos; alterar código de produção, catálogo, opções, filesets ou comportamento; migrar projetos já gerados.
- Premissas: o cenário fixo usa um pacote base e uma entidade discriminados na própria demanda, com atributos customizados (campos adicionais definidos pelo usuário) ligados, suporte a Lombok (biblioteca que gera métodos de acesso automaticamente) desligado, pasta de testes de Java ligada, autenticação JWT (JSON Web Token: formato de credencial assinada para provar identidade) desligada e Java 21; a fatia compartilhada tem 4 classes principais, 15 arquivos de contrato gerados (10 fixos e 5 testes) e 1 contrato de dados; com autenticação desligada o caminho completo remove as 3 classes de autenticação; a normalização cobre apenas pacote base, pacote da entidade e nome da entidade, sem normalizar espaços, quebras de linha ou comentários; a integração contínua já instala o shell e o parcial antes do passo novo; a fonte única atual já produz a mesma fatia nos dois caminhos, e o oráculo apenas prova isso.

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
- Inclua "Fase N — <nome>" no título.
- Exemplo: ### User Story 1 - Fase 1 — Comparador de Fatias (Priority: P1)
- O número da fase, o da user story e a prioridade devem coincidir: Fase 1 → User Story 1 → P1.
- Use "Fase" (não misture com "Phase").
- Nunca omita Fase do título.
- Não coloque o marcador apenas no corpo da user story.

### User Story 1 - Fase 1 — Comparador de Fatias e Prova Sintética (Priority: P1)

- Objetivo: existir uma rotina que, dadas duas árvores de arquivos, diga se a fatia compartilhada é igual e liste as diferenças, e que prove a detecção com árvores artificiais.
- Entra: levantamento de todos os arquivos de uma raiz; normalização de pacote base, pacote da entidade e nome da entidade por marcadores fixos, para não comparar nomes esperadamente diferentes; lista ordenada de diferenças com três rótulos (faltando na esquerda, faltando na direita, conteúdo difere); quatro checagens sintéticas — árvores iguais produzem lista vazia, linha extra produz conteúdo diferente, arquivo extra produz falta na esquerda, arquivo apagado produz falta na direita; resumo de aprovação ao final.
- Fica para a fase seguinte: o registro da suíte no runner, para que o build padrão a execute oficialmente.
- Resultado mensurável: 1 comparador; 4 checagens sintéticas verdes; 0 gerações de aplicação acionadas; build padrão verde com resumo de aprovação.
- Aceite: duas árvores iguais passam sem diferenças; cada uma das três mutações sintéticas é detectada com o rótulo correto; nenhuma checagem é satisfeita por omissão.

Acceptance Scenarios:
1. **Given** duas árvores temporárias com o mesmo conteúdo, **When** a comparação roda, **Then** a lista de diferenças fica vazia.
2. **Given** uma linha extra em um arquivo da direita, **When** a comparação roda, **Then** a lista traz "conteúdo difere" para esse arquivo.
3. **Given** um arquivo a mais na direita, **When** a comparação roda, **Then** a lista traz "faltando na esquerda".
4. **Given** um arquivo apagado da direita, **When** a comparação roda, **Then** a lista traz "faltando na direita".
5. **Given** nomes diferentes de pacote base, pacote da entidade ou entidade nas duas árvores, **When** a comparação roda, **Then** esses nomes não geram diferença.

### User Story 2 - Fase 2 — Registro da Suíte no Runner (Priority: P2)

- Objetivo: a suíte nova passa a ser executada pelo runner oficial, aparece no build padrão e é contada pelas checagens de cobertura e de consistência.
- Entra: inclusão da suíte na lista oficial do runner; a suíte é executada logo após o cenário combinado; as checagens de cobertura (suítes, arquivos e runner amarrados) continuam verdes; a checagem de consistência do README continua verde.
- Fica para a fase seguinte: a comparação real das duas gerações.
- Resultado mensurável: 1 suíte registrada; 0 suítes órfãs; cobertura e consistência do README verdes; o resumo do build padrão inclui a suíte nova.
- Aceite: o registro aparece exatamente 1 vez na lista oficial; as checagens de cobertura passam; a checagem de consistência passa; o build padrão executa a suíte nova.

Acceptance Scenarios:
1. **Given** o runner oficial, **When** a lista de suítes é lida, **Then** a suíte nova aparece 1 vez, depois do cenário combinado.
2. **Given** a suíte registrada, **When** o build padrão roda, **Then** a suíte nova é executada e o build fica verde.
3. **Given** a checagem de cobertura, **When** ela roda, **Then** ela encontra a suíte nova nos dois lados da amarração e passa.
4. **Given** a checagem de consistência, **When** ela roda, **Then** ela passa sem alteração do README.

### User Story 3 - Fase 3 — Comparação Ponta a Ponta Opt-in (Priority: P3)

- Objetivo: gerar uma aplicação pelo caminho completo e outra pelo caminho parcial com o mesmo cenário fixo, extrair a fatia compartilhada das duas e comparar, falhando em qualquer divergência.
- Entra: guarda opt-in que só executa a geração real quando pedida e imprime aviso de dispensa quando ausente; cenário fixo com pacote base, entidade e opções declaradas; o mesmo contrato de dados nos dois caminhos; geração do caminho completo; geração de uma aplicação auxiliar pelo caminho completo e acionamento do parcial sobre ela; extração da fatia com 4 classes principais, 15 arquivos de contrato e 1 contrato de dados, preservando os caminhos relativos; comparação normalizada; relatório com a quantidade de arquivos comparados e com cada diferença.
- Fica para a fase seguinte: a contraprova com alteração artificial sobre a saída real.
- Resultado mensurável: 2 aplicações geradas no cenário fixo; 20 arquivos comparados por execução; 0 diferenças quando os caminhos estão em paridade; 0 gerações quando a opção não é pedida; resumo de aprovação com a contagem impressa.
- Aceite: com a opção ligada, a verificação gera as duas aplicações, compara a fatia e passa; com a opção desligada, ela apenas imprime a dispensa e retorna; qualquer arquivo faltando, sobrando ou divergente faz a verificação falhar listando cada diferença.

Acceptance Scenarios:
1. **Given** a opção de paridade ligada, **When** a verificação roda, **Then** ela gera as duas aplicações e compara a fatia compartilhada.
2. **Given** os dois caminhos em paridade, **When** a comparação roda, **Then** a lista de diferenças fica vazia e a verificação informa a quantidade de arquivos comparados.
3. **Given** a opção de paridade desligada, **When** o build padrão roda, **Then** a verificação imprime a dispensa e não gera nenhuma aplicação.
4. **Given** um arquivo da fatia ausente em um dos caminhos, **When** a comparação roda, **Then** a verificação falha e lista a falta.

### User Story 4 - Fase 4 — Contraprova Real (Priority: P4)

- Objetivo: provar que o comparador detecta divergência na saída real, e não apenas nas árvores artificiais.
- Entra: alteração artificial de uma cópia da fatia gerada pelo caminho completo; nova comparação que deve acusar a diferença; a verificação falha se a alteração passar despercebida.
- Fica para a fase seguinte: o portão na integração contínua.
- Resultado mensurável: 1 alteração artificial; 1 diferença detectada; 0 aprovações falso-positivas.
- Aceite: a verificação imprime a aprovação específica da contraprova; se a árvore alterada for considerada igual, a verificação falha.

Acceptance Scenarios:
1. **Given** as duas fatias em paridade, **When** a contraprova roda, **Then** a verificação imprime a aprovação da contraprova.
2. **Given** a fatia do caminho completo com uma linha a mais em uma classe principal, **When** a comparação roda, **Then** a lista de diferenças não fica vazia.
3. **Given** um comparador que ignora a alteração, **When** a contraprova roda, **Then** a verificação falha.

### User Story 5 - Fase 5 — Portão Opt-in na Integração Contínua (Priority: P5)

- Objetivo: a comparação real deixa de ser uma execução manual e passa a ser portão permanente, bloqueando a linha principal quando os dois caminhos divergem.
- Entra: passo opt-in na integração contínua; ordem definida (depois do cenário combinado, antes das fixtures); nenhuma mudança de código de produção, catálogo ou comportamento.
- Fica para a fase seguinte: não há fase seguinte; esta é a fase de fechamento.
- Resultado mensurável: 1 passo novo no pipeline; 1 execução verde do workflow com o passo; 0 opções novas; 35 de 35 opções e 18 de 18 filesets do shell e 9 de 9 opções e 2 de 2 filesets do parcial preservados.
- Aceite: o passo aparece 1 vez, na ordem definida; o workflow fica verde com o passo; o catálogo e as saídas permanecem inalterados; os demais portões continuam verdes.

Acceptance Scenarios:
1. **Given** o pipeline, **When** os passos são lidos, **Then** o passo de paridade aparece depois do cenário combinado e antes das fixtures.
2. **Given** o pipeline completo, **When** o workflow roda, **Then** ele fica verde com o passo de paridade.
3. **Given** o catálogo do shell e do parcial, **When** as contagens são refeitas, **Then** permanecem 35 opções e 18 filesets no shell e 9 opções e 2 filesets no parcial.
4. **Given** as duas saídas geradas, **When** elas são inspecionadas, **Then** permanecem iguais às da versão anterior.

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
| Oráculo de paridade | Referência automática que compara duas saídas e diz se são iguais. | Demanda; Fase 3 |
| Fatia compartilhada | Conjunto de arquivos que os dois caminhos devem produzir iguais. | Demanda; Fases 1–3 |
| Shell | Estrutura inicial completa da aplicação, gerada pelo caminho completo. | Demanda; Fases 3–5 |
| Parcial | Gerador que acrescenta uma funcionalidade a uma aplicação já existente. | Demanda; Fases 3–5 |
| Integração contínua (CI) | Rotina automática que constrói e testa o projeto a cada mudança. | Contexto; Fase 5 |
| Suíte | Conjunto de verificações automáticas. | Contexto; Fase 2 |
| Runner | Programa que executa as suítes do projeto. | Contexto; Fase 2 |
| Opt-in | Modo ativado só quando alguém pede explicitamente. | Demanda; Fase 3 |
| Normalização | Troca de nomes esperadamente diferentes por marcadores fixos antes de comparar. | Fase 1; Fase 3 |
| Contrato de dados | Descrição dos dados e das escolhas de uma funcionalidade. | Contexto; Fase 3 |
| Contraprova | Alteração artificial feita de propósito para provar que a verificação detecta erros. | Fase 4 |
| Portão de verificação (gate) | Checagem automática que bloqueia o avanço quando uma regra falha. | Contexto; Fase 5 |
| Fixture | Cenário de teste fixo com uma combinação de opções. | Contexto; Fora de escopo |
| Catálogo | Lista de opções e filesets que o gerador conhece. | Contexto; Fase 5 |
| Opção (flag) | Escolha passada ao gerador para ligar ou desligar uma capacidade. | Contexto; Fase 5 |
| Fileset | Grupo de arquivos copiados juntos numa geração. | Contexto; Fase 5 |
| Atributos customizados | Campos adicionais definidos pelo usuário. | Escopo |
| Lombok | Biblioteca que gera métodos de acesso automaticamente. | Escopo |
| Autenticação JWT | Formato de credencial assinada para provar identidade. | Escopo |
| API | Interface de Programação de Aplicações: forma padronizada de um programa oferecer funções a outro. | Contexto |
| C2 | Monolito modular: cada parte é um pacote dentro de uma única aplicação. | Contexto |
| Byte a byte | Comparação exata, caractere por caractere. | Contexto; Fora de escopo |
| Documentação histórica | Registros de ciclos antigos que não devem ser reescritos. | Contexto; Fora de escopo |

Metadiretrizes para o Specify (não são requisitos do produto):
- Identidade da feature (não é um requisito do produto): o usuário forneceu explicitamente `GIT_BRANCH_NAME: 022-c2-modular-monolith-domain-part4-oraculo-paridade` e `SPECIFY_FEATURE_DIRECTORY: specs/022-c2-modular-monolith-domain-part4-oraculo-paridade`; use exatamente esses valores e não gere short name nem numeração próprios.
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
