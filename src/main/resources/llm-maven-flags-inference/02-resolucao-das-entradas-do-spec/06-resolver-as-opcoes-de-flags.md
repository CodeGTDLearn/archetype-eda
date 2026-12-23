**Sequência**: `02-resolucao-das-entradas-do-spec/05-resolver-pacote-base.md` → `02-resolucao-das-entradas-do-spec/06-resolver-as-opcoes-de-flags.md` → `03-preparacao-do-agente/01-definir-papel-e-restricoes-do-agente.md`
**Entradas**: `spec_validada`; grafo de dependências (`A5`)
**Entrega**: `opcoes_de_flags`
**Paradas**: `STOP-OPT-01`
**Referências normativas**: `13-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md`; `13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md`; `13-referencias-normativas-do-procedimento/04-politicas-e-seguranca-do-procedimento.md`

# Resolver as opções de flags declaradas no spec

## 1. Dono único

Este prompt é o dono único do tópico de opções do spec.

Ele não decide default: o default vem do catálogo, aplicado em `08/01`. Ele não decide
precedência: a escolha entre contrato e opção está em `08/01` e `08/02`. Aqui só se lê o
tópico, se aplica o fechamento e se entrega `opcoes_de_flags`.

## 2. Marcador e forma

- Marcador do tópico: `OPÇÕES` ou `OPÇÕES DO ARCHETYPE`.
- Sem marcador, o tópico é opcional: `opcoes_de_flags` fica vazio e o procedimento segue
  com os defaults. Ausência não é parada.
- Marcador presente mas tópico sem nenhuma linha de flag: pare com `STOP-OPT-01`.
- Cabeçalho de bloco (`7.1`, `7.2`, ...) é decorativo; ele agrupa, não mapeia flag.
- Linha de recurso: `[ ] texto (Default: valor)` ou `[X] texto (Default: valor)`.
- Linha de campo: `texto: valor (Default: valor)`, sem checkbox.

## 3. Leitura

- `[X]` gera a opção da linha. `[ ]` não gera opção.
- Campo com texto gera a opção da linha. Campo vazio não gera opção.
- Remova espaços nas pontas do valor; preserve o texto interno.
- Cada linha mapeia uma única flag. O valor quando marcado ou preenchido está na tabela.

| Linha | Flag | Valor quando marcado ou preenchido | Default |
|---|---|---|---|
| Manter a pasta src/test/java e os testes do projeto | `enable_folder_src_test_java` | `true` | False |
| Manter os testes de binding | `enable_binding_external_properties_tests` | `true` | False |
| Habilitar Externalização de Properties | `enable_binding_external_properties` | `true` | False |
| Binding default - simples | `enable_default_binding_external_properties` | `true` | False |
| Validação jakarta | `enable_binding_external_properties_validation` | `true` | False |
| Binding de lista | `enable_list_binding_external_properties` | `true` | False |
| Binding de mapa | `enable_map_binding_external_properties` | `true` | False |
| Somente imutável - record/final | `binding_external_properties_mutability` | `immutable` | none - sem filtro |
| Somente mutável - setters | `binding_external_properties_mutability` | `mutable` | none - sem filtro |
| Usar Java 17 em vez de 21 | `java_version` | `17` | 21 |
| Usar .yml em vez de .properties | `config_file_format` | `2` | 1 - .properties |
| Adicionar Lombok | `enable_lombok_support` | `true` | False |
| Mostrar log do pós-processador | `show_archetype_post_generate_log` | `true` | False |
| Habilitar suporte a Git | `enable_git_support` | `true` | False |
| URL do remoto | `git_repo_url` | texto informado | https://github.com/your-git-user/your-repo.git |
| Branch: | `git_repo_branch` | texto informado | master |
| Dependências extras | `extra_pom_dependencies` | texto informado | false - nenhuma |
| Porta da API | `api_port` | texto informado | 8080 |
| Descrição do projeto | `project_description` | texto informado | "This is my Archetype" |

A coluna Linha e a coluna Default reproduzem os rótulos do bloco `7. OPÇÕES DO ARCHETYPE`
do Tipo 1. O valor de catálogo associado a cada default é resolvido em `08/01`.

As duas linhas de mutabilidade são exclusivas: as duas marcadas pare com `STOP-OPT-01`.

## 4. Fechamento transitivo

- Toda opção é fechada pelas arestas de `A5`, do filho para o pai, até o topo.
- O pai ligado recebe o valor do catálogo: `true` nas booleanas da cadeia, default nas demais.
- A flag marcada no spec recebe a fonte `SPEC_OPTION`.
- A flag ligada pelo fechamento recebe a fonte `SPEC_OPTION_DERIVED`.
- Se o pai já veio do contrato, o fechamento não o sobrescreve; vale o contrato.
- Marcar um pai nunca liga um filho.

## 5. Desempate com o contrato

- O contrato vence a opção na mesma flag.
- A opção descartada não entra na geração e é registrada em `10/02`, com o valor proposto.
- A flag que veio do contrato recebe a fonte `CONTRACT` em `10/01`.

## 6. Validação

- Todo valor gerado precisa satisfazer a `validationRegex` do catálogo.
- Valor fora da regex, alternativa exclusiva duplicada ou tópico presente sem linha de flag
  pare com `STOP-OPT-01`.
- Não aplique default para contornar valor inválido de opção: a escolha foi explícita.
- Campo de texto obrigatório vazio não existe neste tópico: vazio significa ausência.

## 7. Saída

`opcoes_de_flags` é uma lista de triplas:

| Campo | Conteúdo |
|---|---|
| `flag` | nome exato do catálogo |
| `valor` | valor resolvido pela leitura ou pelo fechamento |
| `fonte` | `SPEC_OPTION` ou `SPEC_OPTION_DERIVED` |

A lista entra em `08/01`, que aplica o desempate e o default. Nenhuma opção vira `-D`
diretamente aqui.

## 8. O que não fazer

- Não ler opção do use-case nem do contrato.
- Não inferir flag que o corpo do spec já determinou.
- Não ligar filho a partir do pai.
- Não trocar `SPEC_OPTION` por `INFERENCE`.
- Não listar a pasta de destino como opção.
- Não repetir a mensagem de parada: ela mora em `A2`.

## 9. Fonte canônica do prompt curto (Tipo 2)

Esta seção é a fonte canônica, alcançável no uso externo, da lista de perguntas do
prompt curto (Tipo 2) e do formato do segundo fragmento velado. Ela reproduz o bloco
`7. OPÇÕES DO ARCHETYPE` do Tipo 1 do prompt de manejo, na mesma ordem, com os mesmos
rótulos, subitens, marcações e valores padrão: 19 linhas e 18 flags.

- Aplique o grafo A5 (`13-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md`) para filtrar as perguntas: pergunte somente as opções elegíveis e nunca uma opção filha cujo pai esteja desligado ou cuja condição de conjunto não tenha sido satisfeita.
- Envie as perguntas elegíveis em ondas, em chamadas agrupadas na ordem do bloco, uma pergunta por opção e sem pular opções elegíveis: a primeira chamada reúne as perguntas sem pai no A5 e as independentes; as chamadas seguintes reúnem somente os filhos elegíveis após as respostas anteriores; cada chamada abre abas horizontais e permite voltar antes de confirmar.
- Opção não elegível não é perguntada e assume o valor padrão no segundo fragmento velado.
- Resposta livre: somente porta, URL, branch, descrição e dependências.
- Ao montar o segundo fragmento, preencha as marcações e valores com as respostas e os
  valores padrão; o bloco deve ficar textualmente equivalente ao do Tipo 1.
- Não transcreva este bloco no prompt curto (primeiro fragmento); a transcrição vale
  somente para o segundo fragmento velado.

```text
7. OPÇÕES DO ARCHETYPE (marque X só no que quiser tirar do padrão;
   vazio aplica o default do catálogo):

7.1 TESTABILIDADE
[ ] Manter a pasta src/test/java e os testes do projeto (Default: False)
    └ [ ] Manter os testes de binding (Default: False)

7.2 EXTERNALIZAÇÃO DE PROPERTIES
[ ] Habilitar Externalização de Properties (Default: False)
    ├ [ ] Binding default - simples (Default: False)
    │   └ [ ] Validação jakarta (Default: False)
    ├ [ ] Binding de lista (Default: False)
    ├ [ ] Binding de mapa (Default: False)
    ├ [ ] Somente imutável - record/final (Default: none - sem filtro)
    └ [ ] Somente mutável - setters (Default: none - sem filtro)

7.3 BUILD E FORMATO
[ ] Usar Java 17 em vez de 21 (Default: 21)
[ ] Usar .yml em vez de .properties (Default: 1 - .properties)
[ ] Adicionar Lombok (Default: False)
[ ] Mostrar log do pós-processador (Default: False)
Dependências extras (groupId:artifactId:version[:scope], separadas por vírgula):
  ______________________________________________ (Default: false - nenhuma)

7.4 GIT
[ ] Habilitar suporte a Git (Default: False)
    URL do remoto: ______________________________ (Default: https://github.com/your-git-user/your-repo.git)
    Branch: _____________________________________ (Default: master)

7.5 METADADOS
Porta da API: ______ (Default: 8080)
Descrição do projeto: __________________________ (Default: "This is my Archetype")
```
