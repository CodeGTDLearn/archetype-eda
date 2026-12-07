# Research: Oráculo de Paridade entre as Saídas do Shell e do Parcial

**Feature**: `022-c2-modular-monolith-domain-part4-oraculo-paridade`
**Date**: 2026-12-07
**Spec**: [spec.md](./spec.md)

Este documento resolve as lacunas de planejamento (`NEEDS CLARIFICATION`) e a decisão de fronteira entre as Fases 1 e 2, e registra as decisões técnicas da feature. Cada decisão traz o motivo e as alternativas descartadas.

## R1 — Valores concretos do cenário fixo

**Lacuna da spec**: "valores concretos do pacote base e da entidade do cenário fixo; a spec afirma apenas que são fixos."

**Decision**: pacote base `it.parity`; entidade `Produto`, pacote da entidade `produto`; contrato `{"entityName":"Produto","attributes":[{"name":"id","value":1},{"name":"nome","value":"Cadeira"}]}`; demais opções: `enable_custom_entity_attributes=true`, `custom_entity_attributes_list=Long:id,String:nome`, `custom_entity_attribute_imports=none`, `contract_enum_definitions=none`, `contract_nested_type_definitions=none`, `enable_lombok_support=false`, `enable_folder_src_test_java=true`, `enable_jwt_authentication=false`, `java_version=21`.

**Rationale**: o nome `it.parity` separa o cenário dos demais (`it.e2e` no cenário combinado) e deixa claro no log que a árvore é descartável. A entidade `Produto` e o pacote `produto` já são usados pelo parcial no cenário combinado, então o mesmo contrato exercita o caminho já conhecido. A aplicação auxiliar usa `Cliente`/`cliente`, que é o pré-requisito real do parcial.

**Alternatives considered**:

- Reutilizar `it.e2e`: descartado para não confundir os logs das duas suítes.
- Usar outra entidade (por exemplo, `Pedido`): descartado porque aumenta a superfície de template e não acrescenta prova.
- Criar fixture permanente em `src/test/resources/projects/`: descartado; a spec mantém 26 fixtures e proíbe fixture nova nesta feature.

## R2 — Contagem de 20 arquivos: constante ou calculada

**Lacuna da spec**: "comportamento da contagem de 20 arquivos quando o cenário muda de entidade — se é um número constante verificado ou um valor calculado em tempo de execução."

**Decision**: a fatia é uma lista fechada de caminhos relativos com nomes fixos (4 modelos principais, 10 modelos de contrato fixos, 5 testes de schema e 1 `contract.json`). A contagem é calculada a partir da lista e afirmada igual a 20 no cenário fixo. Quando o cenário mudar de entidade, basta trocar o nome da entidade e o pacote da entidade nos caminhos; a contagem continua 20 porque os nomes de arquivo do contrato não dependem da entidade.

**Rationale**: uma lista fechada prova presença e ausência; um número solto só prova tamanho. A contagem calculada evita duplicar a mesma informação em dois lugares.

**Alternatives considered**:

- Contar diretórios em tempo de execução, sem lista: descartado; passaria com arquivo extra dentro da fatia.
- Fixar 20 como constante isolada: descartado; não detecta troca de arquivo por outro.

## R3 — Tempo aceitável do modo real

**Lacuna da spec**: "tempo aceitável do modo opt-in na CI; a spec não declara meta de desempenho."

**Decision**: nenhuma meta de desempenho é declarada. A suíte usa limites de segurança (tempo máximo) para não travar o build: 120 s por geração de aplicação, 120 s por comparação e 600 s para a instalação do parcial. O tempo medido não é critério de aceite.

**Rationale**: a feature não declara meta de desempenho; o limite de segurança é proteção contra processo travado, não meta de qualidade.

**Alternatives considered**:

- Declarar meta de tempo: descartado; a feature não mede desempenho e não precisa de um número sem prova.
- Sem limite algum: descartado; um `mvn` travado bloquearia a CI até o limite do job.

## R4 — Onde a verificação vive

**Decision**: uma suíte Groovy nova em `src/test/archetype-post-generate/ParityOracleTest.groovy`, registrada no runner existente.

**Rationale**: o runner já executa scripts Groovy na fase `test`; a suíte segue o padrão das 53 existentes e entra nas checagens de cobertura sem infraestrutura nova.

**Alternatives considered**:

- Suíte JUnit no `src/test/java`: descartado; o `surefire` do arquétipo não roda testes desse diretório e o padrão do projeto é Groovy.
- Estender `CombinedScenarioTest`: descartado; mistura dois gates e encarece o existente.

## R5 — Reutilização dos helpers Maven

**Decision**: copiar `mavenCommand`, `runProcess`, `deleteTree` e `deleteTreeWithRetry` de `CombinedScenarioTest.groovy` para a suíte nova.

**Rationale**: a extração para um harness compartilhado é refatoração e está fora do escopo. Copiar mantém a suíte autossuficiente e não altera a suíte existente.

**Alternatives considered**:

- Extrair um `MavenHarness.groovy`: descartado pela spec (fora de escopo).
- Importar a suíte combinada: descartado; ela executa o cenário inteiro ao ser carregada.

## R6 — Ordem da normalização

**Decision**: substituir, do mais longo para o mais curto: caminho do pacote base (`it/parity`), pacote base (`it.parity`), pacote da entidade (`produto`), nome da entidade (`Produto`).

**Rationale**: substituir `it.parity` antes de `it/parity` deixaria barras órfãs; a ordem longa primeiro elimina isso. `produto` e `Produto` diferem por caixa, então não se sobrepõem.

**Alternatives considered**:

- Normalizar por expressão regular sensível a limites de palavra: descartado; mais difícil de explicar e de manter.
- Não normalizar: descartado; os dois caminhos usam pacotes e entidades diferentes por construção.

## R7 — Rótulos das diferenças

**Decision**: três rótulos, em português, como na spec: `faltando na esquerda`, `faltando na direita`, `conteúdo difere`; cada linha é `<rótulo>: <caminho relativo>`, ordenada por caminho e depois por rótulo.

**Rationale**: a spec fixa os três rótulos; a ordenação torna o relatório estável e comparável entre execuções.

**Alternatives considered**:

- Rótulos em inglês: descartado; a spec e o restante do projeto usam português.
- Lista sem ordenação: descartado; dificulta a leitura e a comparação de logs.

## R8 — Extração da fatia

**Decision**: `featureSlice(File app)` copia para um diretório temporário os arquivos sob `src/main/java/it/parity/produto/`, `src/test/java/it/parity/produto/contract/` e `src/test/resources/it/parity/produto/contract/contract.json`, preservando caminhos relativos.

**Rationale**: comparar as fatias extraídas, e não as aplicações inteiras, cumpre FR-001 e evita ruído de `Cliente`, `config`, POM e entrada da aplicação.

**Alternatives considered**:

- Comparar as aplicações inteiras: descartado; o shell tem arquivos que o parcial não deve ter.
- Comparar direto sem copiar: descartado; a contraprova precisa de uma cópia mutável.

## R9 — Instalação e ordem

**Decision**: a suíte assume shell e parcial instalados; a instalação do parcial (`mvn -B -f feature-archetype/pom.xml clean install`) roda dentro da suíte, como no cenário combinado, porque o passo da CI de instalação do parcial existe, mas o desenvolvedor local pode rodar só a suíte.

**Rationale**: rodar a suíte isolada precisa funcionar; a instalação é idempotente e curta.

**Alternatives considered**:

- Exigir instalação manual: descartado; fácil de esquecer e gera diagnóstico falso.
- Instalar o shell dentro da suíte: descartado; 600 s e risco de ciclo dentro do próprio build.

## R10 — Registro no runner e contagens

**Decision**: registrar a suíte após `CombinedScenarioTest.groovy` já na Fase 1, junto com o arquivo; a Fase 2 confirma o registro e atualiza apenas as contagens verificadas pelas checagens de cobertura e de consistência, preservando todas as regras.

**Rationale**: o registro em ordem mantém o agrupamento dos cenários opt-in; registrar na mesma fase do arquivo mantém o build padrão verde; a atualização mínima evita enfraquecer travas.

**Alternatives considered**:

- Registrar no fim da lista: descartado; quebra o agrupamento lógico.
- Relaxar a checagem de cobertura: descartado; remover trava é proibido.

## R11 — Cenário da contraprova

**Decision**: mutar a cópia da fatia do caminho completo, acrescentando a linha `// parity probe` ao final de `Produto.java`, e comparar de novo.

**Rationale**: o comentário não altera semântica do Java, mas altera o texto; como a normalização cobre apenas três nomes, a diferença precisa aparecer.

**Alternatives considered**:

- Mutar a árvore do parcial: descartado; a cópia do completo é a mais fácil de restaurar.
- Mutar o `contract.json`: descartado; um JSON alterado poderia ser normalizado de outro jeito e esconde a prova de texto.

## R12 — Fronteira entre registro e confirmação

**Decision**: o registro da suíte no runner entra na fase de criação da suíte (Foundational no tasks.md), junto com o arquivo; a Fase 1 confirma o registro e a Fase 2 confirma a cobertura, a consistência e as contagens.

**Rationale**: a checagem de cobertura reprova suíte não registrada; sem o registro na fase de criação, o build padrão ficaria vermelho e a fase não seria demonstrável. A Fase 2 mantém valor ao confirmar a amarração e as contagens.

**Alternatives considered**:

- Manter o registro na Fase 2 e aceitar o build vermelho: descartado; contraria o critério de build padrão verde.
- Desenvolver a suíte fora do diretório varrido e movê-la na Fase 2: descartado; adiciona um passo de movimentação sem ganho.
- Relaxar a checagem de cobertura: descartado; remover trava é proibido.

## Resumo das lacunas

| Lacuna | Situação | Decisão |
|---|---|---|
| Valores do cenário fixo | Resolvida | R1 |
| Contagem de 20 arquivos | Resolvida | R2 |
| Tempo do modo real | Resolvida | R3 |
| Fronteira entre registro e confirmação | Resolvida | R12 |

Nenhuma `NEEDS CLARIFICATION` permanece aberta.
