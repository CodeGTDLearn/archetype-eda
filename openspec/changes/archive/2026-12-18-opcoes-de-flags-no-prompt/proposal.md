# Proposal

## Why

- O prompt de homologação (`README.md` §7) declara apenas tipo de módulo, application name, package base, use-case, contrato e destino. As demais flags do catálogo não têm canal.
- A linha "A API gerada deve ter amplo suporte a testabilidade" não produz efeito: a allowlist de inferência é `entity_name` e `moduleType`, e `01-inicializacao/03-resolver-o-use-case.md` §3 proíbe o use-case de fixar flags. `enable_folder_src_test_java` nasce `false` e o schema test nem é gerado.
- A única alternativa é escrever chave de catálogo no contrato. Isso mistura dados de negócio com configuração e depende de o operador conhecer o nome técnico de cada flag.
- Sem canal, o operador não consegue pedir binding externalizado, Lombok, Git, formato de configuração ou pasta de testes sem conhecer o catálogo.

## What Changes

- Novo item **6. OPÇÕES DO ARCHETYPE** no prompt de homologação, com 18 flags em cascata:
  - 13 recursos/escolhas: `enable_folder_src_test_java`, `enable_binding_external_properties_tests`, `enable_binding_external_properties`, `enable_default_binding_external_properties`, `enable_binding_external_properties_validation`, `enable_list_binding_external_properties`, `enable_map_binding_external_properties`, `binding_external_properties_mutability`, `java_version`, `config_file_format`, `enable_lombok_support`, `show_archetype_post_generate_log`, `enable_git_support`;
  - 4 campos de texto: `extra_pom_dependencies`, `git_repo_url`, `git_repo_branch`, `project_description`;
  - 1 campo técnico: `api_port`.
- Semântica deviation-only: `[X]` marca o desvio, vazio aplica o `defaultValue` do catálogo; campo vazio aplica o default.
- Cascata expressa por ordem, indentação e anotação de dependência; `git_repo_url` e `git_repo_branch` indentados sob `enable_git_support`.
- Renumerar o prompt: destino passa a item 7 e instruções de execução a item 8.
- Novo prompt dono `01-inicializacao/08-resolver-as-opcoes-de-flags.md`, que lê o item 6 e entrega `opcoes_de_flags`.
- Fechamento transitivo: marcar um filho liga os pais necessários e registra a consequência na proveniência.
- Desempate: quando o contrato expressa a chave, o valor do contrato vence e a opção entra em fontes descartadas. Nenhuma precedência nova.
- Nova referência normativa `05-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md`, dona única das arestas pai/filho, consumida pelo prompt novo e por `03/15`.
- Atualizar o mapa dos arquivos, `03/14`, `03/15`, `03/18`, `03/19`, `02/10` e as suítes de contrato.
- **BREAKING**: a numeração dos itens do prompt muda. Spec externo que cite "7. INSTRUÇÕES DE EXECUÇÃO" passa a apontar para "PASTA DE DESTINO".

Fora do escopo:

- Alterar o valor default de qualquer flag no catálogo.
- Expor `llm_prompt_language` e `project_i18n_language`, que não alteram o módulo gerado.
- Implementar opções para as flags que o corpo do prompt já determina (`moduleType`, `entity_*`, `enable_custom_entity_attributes`, `custom_entity_*`, `contract_*`, `entity_contract_file_path`).
- Mudar `03/01` (chave de catálogo no contrato vira flag) ou o template `04/02`.
- Adicionar fixture nova de integração: `full` já cobre o vetor com todas as flags ligadas.

## Capabilities

### New Capabilities

- `spec-flag-options`: o contrato de entrada do prompt de homologação — quais flags opcionais o spec publica, em que forma, com qual default e em qual ordem de dependência.
- `flag-option-resolution`: como o procedimento lê as opções, aplica fechamento transitivo, resolve o desempate com o contrato, valida e relata a proveniência.

### Modified Capabilities

- Nenhuma. O projeto não possui specs OpenSpec (`openspec list --specs` retorna vazio); não há requisito existente a alterar.

## Impact

- `README.md` — §7: novo item 6, renumeração dos itens 6 e 7, exemplos e "O que esperar".
- `src/main/resources/llm-maven-flags-inference/01-inicializacao/08-resolver-as-opcoes-de-flags.md` — novo prompt dono.
- `src/main/resources/llm-maven-flags-inference/01-inicializacao/01-validar-a-entrada.md` — lista de entradas externas permitidas.
- `src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/05-grafo-de-dependencias-das-flags.md` — nova referência.
- `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/14-selecionar-valor-final-por-precedencia.md` — fonte `SPEC_OPTION` e desempate.
- `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/15-validar-flags-contra-regras-do-catalogo.md` — coerência e fechamento.
- `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/18-relatar-proveniencia.md` e `19-relatar-fontes-descartadas.md` — origem das flags ligadas por consequência e das opções descartadas.
- `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/10-montar-template-do-comando-maven.md` — flags resolvidas na linha de comando.
- Mapa dos arquivos: 52 → 54 arquivos (46 → 48 Markdown), distribuição 8/16/19/6/5, ordem global 42 → 43.
- `src/test/archetype-post-generate/` — suítes de contrato do prompt, do mapa, do fechamento e do desempate.
- O JAR precisa ser reconstruído e reinstalado para transportar o prompt novo e a referência.
- Depende da refatoração em andamento de `01` e `02` (layout de 52 arquivos); os caminhos citados pressupõem essa numeração.
