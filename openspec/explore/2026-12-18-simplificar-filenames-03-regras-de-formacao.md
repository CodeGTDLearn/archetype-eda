# Encurtamento dos nomes dos 10 prompts de 03-regras-de-formacao-do-contrato

- Data: 2026-12-18
- Comando: /openspec/explore
- Branch: 033-simplificar-filenames-03-regras-de-formacao
- Slug: simplificar-filenames-03-regras-de-formacao

## Contexto

- Subpasta analisada: `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/`, com 10 Markdown numerados `01` a `10`.
- Os nomes atuais têm entre 63 e 82 caracteres (média 75,3); o corpo de cada arquivo tem 42 a 156 linhas.
- A subpasta `05` já foi encurtada pela feature 030 e a `02` pelo change arquivado `2026-12-17-simplificar-filenames-02-procedimento-do-agente`, que fixou o critério "verbo no infinitivo + 2 ou 3 substantivos, 42 a 49 caracteres".
- Os prompts usam referência curta por pasta e número (`03/07` §3, `01/00` §0), que não depende do nome do arquivo.
- A distribuição do procedimento é 2 / 8 / 10 / 6 / 4; os 10 arquivos de `03` são todos `prompt executável` no mapa.

## Perguntas

- O conteúdo de cada arquivo corresponde ao nome atual?
- Qual nome curto preserva descritividade suficiente?
- O que precisa ser atualizado depois da renomeação?

## Descobertas

- O H1 dos 10 arquivos é idêntico ao nome do arquivo em conteúdo; não há nome prometendo um assunto que o corpo não trate.
- Nenhum código de produção (`src/main/java`, `src/main/groovy`, `archetype-resources`, `META-INF`) cita nome de arquivo de `03`: o JAR empacota a pasta inteira e os únicos pontos com nome literal são prompts, README e suítes de contrato.
- Os numerais `01` a `10` são preservados; por isso as referências curtas (`03/07` §3), as fixtures `scenario-a/b/c/d`, `entity-contract`, `custom-*` e as linhas do README que citam só o número continuam válidas.
- Superfície de citação: 115 ocorrências dos 10 nomes, em 25 arquivos (10 deles são os próprios arquivos renomeados). Distribuição: mapa 20, README 10, prompts de `02` 6, prompts de `03` 25, suítes 54.
- O mapa concentra as 20 ocorrências em 20 linhas: 10 linhas do inventário (rows 11-20) e 10 itens da ordem global (5, 6, 9-15 e 17).
- O README cita os nomes completos em 10 linhas de tabela (1118-1127); as demais 7 menções à pasta usam apenas o número.
- As 8 fixtures de `src/test/resources/projects/*/archetype.properties` citam só `03-regras-de-formacao-do-contrato/04`, `/05` ou a pasta; não precisam mudar.
- Incoerência de conteúdo em `03/07`: §3 diz que `entity_name` é a única flag elegível por allowlist; §5 diz que `entity_name` e `moduleType` são as elegíveis.
- Incoerência de conteúdo em `03/07` §5: `moduleType` "inferido pelo contexto do destino (FR-015)" contraria `02/03` §2 e `02/04` §6, que fixam `moduleType` = `modulo_resolvido.tipo`, sem inferência pelo destino.
- Ruído em `03/08` §1: bullet sobre `FR-006` e "dicionário de 20 termos" não pertence à validação de flags; `A1` tem 16 termos.
- Typo em `03/09` §4: "Gogar o contrato" no lugar de "Logar/gravar".
- `FileRenameContractTest` guarda 13 nomes antigos da feature 017; os 10 nomes atuais de `03` não estão nessa lista, então a renomeação não é bloqueada, mas também não fica protegida contra regressão.
- Nenhum nome proposto colide com arquivo existente ou com a lista `oldNames`.

## Decisoes

- Encurtar os 10 nomes mantendo os numerais e o estilo verbo + substantivos, com redução média de 42% (75,3 para 43,9 caracteres).
- 01: `01-classificar-chaves-em-flags-e-atributos.md` (81 para 45).
- 02: `02-resolver-nome-e-pacote-da-entidade.md` (75 para 40).
- 03: `03-extrair-normalizar-e-serializar-atributos.md` (73 para 47).
- 04: `04-resolver-tipos-enums-e-imports.md` (63 para 37).
- 05: `05-derivar-pojos-de-objetos-aninhados.md` (71 para 41).
- 06: `06-serializar-tipos-enums-e-imports-em-flags.md` (74 para 47).
- 07: `07-selecionar-valor-final-por-precedencia.md` (71 para 44).
- 08: `08-validar-flags-contra-regras-do-catalogo.md` (76 para 45).
- 09: `09-materializar-contrato-e-emitir-caminho.md` (82 para 44).
- 10: `10-relatar-proveniencia-e-fontes-descartadas.md` (77 para 47).

## Em aberto

- Aceitar a faixa 37-47 caracteres ou forçar o piso de 40 (por exemplo `04-resolver-sistema-de-tipos-enums-e-imports.md`, 47).
- Em `06`, manter "aninhados" e perder "enums/imports" (`06-serializar-tipos-aninhados-em-flags.md`, 41) ou manter "enums/imports" e perder "aninhados".
- Em `09`, o nome mantém materialização e caminho; a cópia condicional para o módulo (§6) fica só no corpo.
- Incluir os 10 nomes atuais em `oldNames` de `FileRenameContractTest` como guarda anti-drift.
- Corrigir ou não as incoerências de `03/07`, o ruído de `03/08` e o typo de `03/09` neste change ou em outro.

## Proximo passo

- Capturar o change de renomeação (proposal, design, tasks) e implementar depois, com `git mv`, substituição por caminho completo e `mvn clean test`.
