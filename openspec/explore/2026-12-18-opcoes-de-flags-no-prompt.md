# Opções de flags no prompt de homologação (§7)

- Data: 2026-12-18
- Comando: /openspec/explore
- Branch: 034-fragmentar-prompts-inferencia-responsabilidade-unica
- Slug: fragmentar-prompts-inferencia-responsabilidade-unica

## Contexto

O prompt canônico de homologação manual (README §7) declara as entradas do spec:
tipo de módulo, application name, package base, use-case, contrato JSON e pasta de
destino. Não existe canal para as demais flags do catálogo.

O objetivo explorado é um tópico novo no prompt que liste os recursos representados
pelas flags, deixando o operador optar por eles, em ordem cascateada pela precedência
de dependência.

Grounding: README §7 e seção "Flags do mvn archetype:generate"; as 29
`property-*.xml`; o grafo de dependências; e o procedimento em
`llm-maven-flags-inference/` (prompts de entrada, precedência, validação e comando).

## Perguntas

- Qual conjunto de flags entra no tópico?
- O que acontece quando o operador marca um filho e deixa o pai vazio?
- Como renderizar os quatro campos de texto?
- `api_port` é determinístico pelo use-case?
- Quem vence quando o contrato e a opção divergem na mesma flag?

## Descobertas

- O prompt é dados; o procedimento no JAR é dono de derivação, validação e paradas.
  Um tópico novo só vira recurso real se o JAR souber lê-lo.

- A allowlist de inferência é só `entity_name` (+ `moduleType`), e
  `01-inicializacao/03-resolver-o-use-case.md` §3 proíbe o use-case de fixar flags.
  Logo a linha "A API gerada deve ter amplo suporte a testabilidade" não liga
  `enable_folder_src_test_java` (default `false`): é letra morta.

- Inventário: 29 flags. Dez são determinísticas pelo corpo do prompt
  (`moduleType`, `entity_name`, `entity_package_name`,
  `enable_custom_entity_attributes`, `custom_entity_attributes_list`,
  `custom_entity_attribute_imports`, `contract_enum_definitions`,
  `contract_nested_type_definitions`, `entity_contract_file_path`, `api_port`).
  Dezenove ficam abertas: 13 recursos/escolhas, 4 textos e 2 reservadas sem efeito.

- A cascata não é árvore pura. `enable_binding_external_properties_tests` tem dois
  pais (pasta de testes + ao menos um sub-módulo de binding), e
  `binding_external_properties_mutability` exige o pai e um irmão ligado.

- Os 10 booleanos abertos têm default `false`. A regra "X = desvio; vazio = catálogo"
  cobre todos com uma linha, sem exceção. Só `mutability` é tri-estado.

- O contrato pode carregar chave de catálogo: `03/01` §1 manda tratar como flag e
  `03/14` §3 dá fonte `CONTRACT` com vitória; o template `04/02` usa
  `enable_lombok_support` e `api_port`. Há, portanto, dois canais possíveis.

- `api_port` não é determinístico: o default `8080` coincide com a porta do exemplo.
  Uma porta diferente não tem canal, porque inferir do use-case é proibido.

- A worktree tem refatoração não commitada em `llm-maven-flags-inference/`
  (`01-inicializacao` dividido em 01–07; duplicatas 10/11/13 em
  `02-procedimento-do-agente`; o mapa ainda descreve os 46 nomes antigos).

## Decisoes

- O tópico cobre 18 itens: 13 recursos/escolhas, 4 campos de texto e `api_port`.
- Formato deviation-only: `[X]` marca o desvio; vazio aplica o default do catálogo.
- Campos de texto em Forma A: linha de preenchimento com default anotado; vazio é default.
- `git_repo_url` e `git_repo_branch` ficam indentados sob o checkbox de Git.
- A cascata é expressa por ordem, indentação e anotação de dependência.
- Marcar um filho liga os pais por fechamento transitivo, com nota de proveniência.
- O contrato vence quando expressa a chave; a opção é descartada e registrada em `03/19`.
- Nenhuma precedência nova: `03/01`, `03/14` e o template `04/02` ficam como estão.
- `llm_prompt_language` e `project_i18n_language` ficam fora do tópico.

## Em aberto

- Posição e numeração: tópico como item 6, empurrando destino para 7 e instruções para 8.
- A prosa de testabilidade do item 7 conflita com o default `false` da pasta de testes.
- Drift entre README e catálogo: `ReadmeConsistencyTest` valida contagens, não os
  defaults publicados no prompt.
- O dono novo no JAR (fechamento transitivo + desempate) e o registro no mapa,
  na numeração da refatoração ainda não commitada.
- Se o exemplo do prompt nasce com `[X]` na pasta de testes.

## Proximo passo

Capturar a mudança com `/openspec/propose` no agente de build: artefatos de spec do
tópico, do dono no procedimento e do desempate, mais a regra de manutenção do mapa.
