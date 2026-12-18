# Design

## Context

- Ver `proposal.md` para motivação.
- Estado atual relevante:
  - `03-regras-de-formacao-do-contrato/` tem 10 Markdown numerados `01` a `10`; os nomes têm 63 a 82 caracteres (média 75,3).
  - O H1 dos 10 arquivos é idêntico ao nome atual em conteúdo; o corpo de cada um cobre o assunto prometido.
  - O mapa (`01-inicializacao/01-mapa-dos-arquivos-e-ordem-de-execucao.md`) lista os 10 caminhos 20 vezes: inventário nas linhas 31-40 e ordem global nas linhas 70, 71, 74-80 e 82.
  - Os prompts usam referência curta por pasta e número (`03/07` §3, `03/01` §2, `01/00` §0), que não depende do nome do arquivo.
  - Nenhum código de produção cita nome de arquivo de `03`: o JAR empacota a pasta inteira. As citações literais estão só em prompts, `README.md` e 8 suítes de contrato.
  - As 8 fixtures de `src/test/resources/projects/*/archetype.properties` citam apenas `03-regras-de-formacao-do-contrato/04`, `/05` ou a pasta; os numerais são preservados, então elas não mudam.
  - `FileRenameContractTest` mantém `oldNames` com 13 nomes da feature 017; os 10 nomes atuais de `03` não estão nessa lista.
  - O change `2026-12-17-simplificar-filenames-02-procedimento-do-agente` fixou o critério "verbo no infinitivo + 2 ou 3 substantivos-chave, 42 a 49 caracteres".

## Goals / Non-Goals

**Goals:**

- Fechar o conjunto de 10 nomes curtos com um critério verificável de comprimento e forma.
- Deixar o corpus operacional (procedimento, mapa, README e suítes) sem nenhuma citação a nomes inexistentes de `03`.
- Manter os numerais `01` a `10` e todas as referências curtas válidas.

**Non-Goals:**

- Não altera o texto normativo dos 10 arquivos além do cabeçalho `**Sequência**`.
- Não corrige as incoerências de conteúdo de `03/07`, `03/08` e `03/09`; elas ficam registradas na exploração e em outro change.
- Não adiciona guarda de comprimento nem inclui os nomes antigos em `oldNames`.
- Não toca em `specs/` (registro histórico), `target/`, `graphify-out/` nem changes arquivados.

## Decisions

**D1 — Forma do nome: verbo no infinitivo + 2 ou 3 substantivos-chave, 36 a 47 caracteres (incluindo `.md`).**

- A subpasta `03` é uma sequência de passos executáveis; o verbo preserva a natureza de ação que o cabeçalho `**Sequência**` já usa ("classificar", "resolver", "extrair", "derivar", "serializar", "selecionar", "validar", "materializar", "relatar").
- Faixa 36-47 em vez de 42-49 de `02`: `04` perde precisão se for forçado a 42 (`04-resolver-sistema-de-tipos-enums-e-imports.md`, 47, repete "sistema de tipos" sem ganho); 36 mantém "tipos", "enums" e "imports", que são os três assuntos do arquivo.
- Alternativa descartada: nomes nominais no estilo de `01/00` (`00-validacao-da-entrada-e-destino.md`). Perde a leitura de passo a passo em dez arquivos encadeados.
- Alternativa descartada: cortar para menos de 36. Em `03` e `06` obrigaria a remover "normalizar", "enums" ou "imports", que são donos de seções inteiras.

**D2 — Renomear primeiro, substituir depois, sempre por token de caminho completo.**

- Cada arquivo é renomeado com `git mv`, preservando histórico.
- A substituição é por par exato `<pasta>/<nome-antigo>.md` → `<pasta>/<nome-novo>.md`, nunca por regex sobre `03/07` ou sobre o numeral.
- Alternativa descartada: reescrever cabeçalhos e corpo junto da renomeação. Misturaria mudança de conteúdo com mudança de nome e impediria a verificação "só tokens de caminho mudaram".

**D3 — `06` mantém "enums" e "imports" e perde "aninhados".**

- O arquivo é dono de três flags (`contract_nested_type_definitions`, `custom_entity_attribute_imports`, `contract_enum_definitions`) e da ordem de serialização. "Aninhados" é o assunto de `05` e permanece no H1 de `06`.
- Alternativa descartada: `06-serializar-tipos-aninhados-em-flags.md` (41). Perderia dois dos três formatos serializados.

**D4 — `09` mantém materialização e caminho; a cópia para o módulo fica no corpo.**

- A cópia para `src/test/resources/contracts/<dominio>/contract.json` é condicional a `enable_folder_src_test_java=true` (§6) e já está detalhada no corpo.
- Alternativa descartada: incluir "cópia" no nome. Passaria de 49 e criaria um nome que promete mais do que o passo principal.

**D5 — `oldNames` não recebe os 10 nomes atuais.**

- A lista de `FileRenameContractTest` guarda os nomes anteriores à feature 017. Incluir os nomes de `03` seria uma asserção nova, não parte desta renomeação.
- Consequência aceita: uma regressão que reintroduza um nome antigo de `03` não é pega pela guarda atual; o build continua validando existência e contagem pelo mapa.

**D6 — Specs históricas do Spec Kit não são atualizadas.**

- `specs/017` e `specs/030` são registro do que foi decidido na época; reescrevê-las apagaria a trilha.
- A busca de verificação exclui `specs/` explicitamente.

**D7 — Nenhuma asserção nova de contrato.**

- O change realinha listas e caminhos existentes; `ContractRuleRenameContractTest` continua verificando 10 arquivos, 10 papéis no H1 e 10 linhas do mapa.

## Risks / Trade-offs

- Nome novo igual a um `oldNames` proibido → os 10 nomes propostos foram buscados e não colidem; a busca final confirma zero ocorrências.
- `target/classes` e o JAR instalado manterem os nomes antigos → `mvn clean` antes dos testes e `mvn install` no fim.
- Substituição textual ampla alcançar `specs/` ou `graphify-out/` por engano → toda busca e substituição exclui esses diretórios e é conferida com a contagem por arquivo da proposta.
- Suítes com listas fixas quebrarem por esquecimento → a tarefa de teste percorre as 8 suítes e roda `mvn clean test`.
- Citações externas ao repositório quebrarem → aceito e declarado como **BREAKING** na proposta; rollback é o revert do commit da mudança.

## Migration Plan

1. Renomear os 10 arquivos com `git mv`.
2. Substituir tokens de caminho no mapa, nos prompts de `02` e `03` e no `README.md`.
3. Realinhar as 8 suítes de contrato.
4. `mvn clean test`, depois `mvn install`, para verificar fonte e artefato.
5. Rollback: `git revert` do commit da mudança restaura nomes e citações juntos.

## Open Questions

- Nenhuma pendente para o escopo de renomeação.
