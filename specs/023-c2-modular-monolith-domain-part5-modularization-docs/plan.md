# Implementation Plan: Documentação do Sistema de Modularização C2

**Branch**: `023-c2-modular-monolith-domain-part5-modularization-docs` | **Date**: 2026-12-08 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/023-c2-modular-monolith-domain-part5-modularization-docs/spec.md`

**Note**: Este plano cria o `plan.md` do zero. A spec já existe; a feature é documental e não altera código de produção, catálogo, opções, filesets ou comportamento.

## Summary

Transformar o README na explicação pública e coerente do sistema C2. A entrega cria uma seção única com topologia, duas rotas, núcleo compartilhado, contrato por funcionalidade, fonte única, guarda, oráculo de paridade, limites, testes e integração contínua. A seção inclui um diagrama e um exemplo em que o shell cria `Cliente` e o parcial acrescenta `Produto` ao mesmo app.

A implementação é dividida em 7 fases: três de compatibilidade do teste e do mapa, três de conteúdo do README e uma de guarda anti-drift. O trabalho toca apenas `README.md` e `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy`. Nenhuma dependência, opção, fileset ou código de produção muda.

## Technical Context

**Language/Version**: Java 17 no gerador e nos projetos gerados; JDK 21 no CI; Groovy 4.0.28 nas suítes; Maven 3.9.16. Fontes: `.specify/memory/constitution.md:61`, `README.md:1461-1464`, `.github/workflows/ci.yml:19-24`.

**Primary Dependencies**: Maven Archetype Plugin 3.4.1, `xml-maven-plugin` 1.2.1, `groovy-maven-plugin` 2.1.1, Groovy 4.0.28 e `groovy-json` 4.0.28 (teste). Nenhuma dependência nova. Fontes: `pom.xml:70-200`, `README.md:170`.

**Storage**: sistema de arquivos. O README é um arquivo Markdown na raiz; as suítes leem arquivos do repositório. Nenhum banco de dados. Fontes: `README.md`, `pom.xml`.

**Testing**: 54 suítes Groovy registradas em `src/test/archetype-post-generate/`, executadas pelo runner `src/test/groovy/run-archetype-post-generate-tests.groovy` na fase `test`; 26 fixtures em `src/test/resources/projects/`; 2 diretórios de recurso do parcial em `src/test/resources/partial/`. Comandos de aceite: `mvn -B clean test`, `mvn -B clean install "-Darchetype.test.skip=true"`, `mvn -B -f feature-archetype/pom.xml clean install`, `mvn -B test "-Deda.combined=true"`, `mvn -B test "-Deda.verify.parity=true"`, `mvn -B clean integration-test` e `mvn -B test "-Deda.verify.installed.jar=true"`. Fontes: contagem dos diretórios, `run-archetype-post-generate-tests.groovy:15-84`, `.github/workflows/ci.yml:29-57`.

**Target Platform**: Windows e POSIX; CI em `windows-latest` com JDK 21. Fontes: `.github/workflows/ci.yml`, `README.md`.

**Project Type**: arquétipo Maven com módulo raiz e projeto separado em `feature-archetype/`, além de promptware e documentação pública. Fontes: `pom.xml`, `feature-archetype/pom.xml`, `README.md`.

**Performance Goals**: não há meta de desempenho; a feature é documental e a checagem de consistência roda no build padrão. Fontes: `spec.md` (SC-001 a SC-011), `pom.xml`.

**Constraints**: nenhuma opção nova; catálogo com 35 opções e 18 filesets no shell e 9 opções e 2 filesets no parcial; nenhuma migração; documentação histórica inalterada; nenhum código de produção, catálogo, opção, fileset ou comportamento muda; o README não publica contagens fixas de pastas, suítes, checks ou fixtures. Fontes: `spec.md` (FR-012, FR-017 a FR-023), `.specify/memory/constitution.md`.

**Scale/Scope**: 7 fases; 1 seção nova no README; 1 item no índice; 12 checagens anti-drift; 2 mudanças na checagem de consistência; 1 seção de CI atualizada; 0 dependências novas. Fontes: `spec.md` (SC-001 a SC-011).

**Arquitetura e convenções**: uma única seção por assunto no README, com âncora `name` e `href="#indice"`; âncoras em kebab-case; testes Groovy planos em `src/test/archetype-post-generate/`; nomes `*Test.groovy`; contagens nunca publicadas no README. Paradigma: HÍBRIDO (scripts Groovy procedurais, classes Groovy e templates Java orientados a objeto). Fontes: `README.md:1-160`, `README.md:2258-2265`, `ReadmeConsistencyTest.groovy:1-393`.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Princípio | Regra aplicável | Situação |
|---|---|---|
| I — Modularidade por Chave de Ativação | Toda capacidade opcional é controlada por flag, de forma consistente nas três camadas | ✅ A feature não cria capacidade no gerador; é documental e não altera catálogo, template ou pós-processador |
| II — Convenção Fixa de Nomenclatura | Artefatos de extensão seguem o prefixo e o sufixo fixos da categoria | ✅ A âncora nova segue o padrão kebab-case das âncoras existentes; a suíte continua `ReadmeConsistencyTest.groovy` |
| III — Pacote por Funcionalidade | O código Java gerado é organizado por funcionalidade, nunca por camada | ✅ Nenhum template Java muda |
| IV — Binding Duplo de Configuração | Configuração externalizada existe em variante imutável e mutável, testadas | ✅ Nenhuma configuração do gerador é criada ou alterada |
| V — Credenciais Nunca no Repositório | Nenhum segredo é commitado; valores sensíveis vêm de fora | ✅ Nenhuma credencial é criada, lida ou commitada |
| VI — Validar Antes de Culpar o Código | Reinstalação limpa e completa antes de diagnosticar o scaffolding | ✅ O quickstart valida o build e não altera o código; a ordem shell → parcial permanece documentada |
| Technology Stack & Constraints | Java 17, Maven 3.9.16, Spring Boot 4.0.0 e JUnit 5 nos itens declarados | ✅ Nenhum item da stack é alterado |
| Governance | Emendas exigem processo formal e registro de impacto | ✅ Nenhuma emenda é necessária; a feature é documental |

Nenhuma violação. O Constitution Check é reavaliado após o desenho, na seção final deste documento.

## Project Structure

### Documentation (this feature)

```text
specs/023-c2-modular-monolith-domain-part5-modularization-docs/
├── plan.md              # This file (/speckit.plan command output)
├── research.md          # Phase 0 output (/speckit.plan command)
├── data-model.md        # Phase 1 output (/speckit.plan command)
├── quickstart.md        # Phase 1 output (/speckit.plan command)
├── contracts/
│   ├── readme-system-section.md      # contrato de conteúdo da seção
│   └── readme-consistency-checks.md  # contrato das checagens anti-drift
├── checklists/
│   └── requirements.md  # Saída do /speckit.specify
├── _gen/
│   ├── speckit-gen-plan.md
│   └── speckit-gen-specify.md
└── tasks.md             # Phase 2 output (/speckit.tasks command - NOT created by /speckit.plan)
```

### Source Code (repository root)

```text
README.md                                      # MODIFICADO: índice, mapa, nova seção e seção de CI
src/test/archetype-post-generate/
└── ReadmeConsistencyTest.groovy               # MODIFICADO: checks 3.3, 3.9.11 e bloco 3.10
.github/workflows/
└── ci.yml                                     # REFERÊNCIA: seis passos documentados; sem alteração
```

**Structure Decision**: mantém-se um módulo Maven raiz, sem agregador e sem módulo novo. A documentação vive no `README.md`; a verificação continua na suíte existente `ReadmeConsistencyTest.groovy`, no mesmo padrão e no mesmo runner das 54 suítes atuais. Nenhum código de produção, template, catálogo, opção ou fileset é tocado. O `ci.yml` é apenas fonte de verdade para os seis passos documentados.

## Complexity Tracking

> **Preenchido apenas se o Constitution Check tiver violações a justificar.**

Nenhuma violação de princípio foi identificada. A feature não introduz dependência, opção, fileset ou módulo novo; a complexidade acrescentada é uma seção de documentação e 12 checagens anti-drift na suíte existente.

## Faseamento

FASEAMENTO: DETECTADO (7 fases, via plano (tabela))

| Fase | Nome | User Story | Prioridade | Depende de | Testes |
|---|---|---|---|---|---|
| Fase 1 | Liberar os termos da F4 no teste | US1 | P1 | — | Atualizar o check 3.9.11 de `ReadmeConsistencyTest.groovy`; sem testes novos |
| Fase 2 | Remover a contagem fixa de pastas do README | US2 | P2 | Fase 1 | Sem testes novos; o check 3.3 continua verde |
| Fase 3 | Bloquear contagens de pastas no teste | US3 | P3 | Fase 2 | Ampliar o check 3.3 de `ReadmeConsistencyTest.groovy`; sem testes novos |
| Fase 4 | Abrir a seção do sistema no README | US4 | P4 | Fase 3 | Sem testes novos; validar pela leitura do README |
| Fase 5 | Documentar arquitetura, contrato e fonte única | US5 | P5 | Fase 4 | Sem testes novos; validar pela leitura do README |
| Fase 6 | Documentar oráculo, limites, testes e CI | US6 | P6 | Fase 5 | Sem testes novos; validar pela leitura do README |
| Fase 7 | Guarda anti-drift da nova seção | US7 | P7 | Fase 6 | Acrescentar o bloco 3.10 em `ReadmeConsistencyTest.groovy` com 12 checagens |

Regras do faseamento:

- A ordem é obrigatória: Fase 1 → Fase 7.
- Cada fase é implementável, testável e demonstrável isoladamente.
- Nenhuma fase depende de fase futura.
- Nenhuma fase é renomeada, renumerada, agrupada ou subdividida.
- O vínculo Fase ↔ User Story ↔ Prioridade é fixo: Fase 1 ↔ US1 ↔ P1 até Fase 7 ↔ US7 ↔ P7.
- A coluna `Testes` é o mínimo de cada fase; o aceite completo está na seção `Aceite` de cada fase.

## Fase 1 — Liberar os termos da F4 no teste

**Objetivo**: permitir que o README documente a F4 concluída e o oráculo de paridade, mantendo a proibição da fase anterior da fonte única.

**Entra**:

- Atualização do comentário e da condição do check 3.9.11 em `ReadmeConsistencyTest.groovy`.
- Permissão para "Fase 4" e "oráculo de paridade".
- Manutenção da proibição de "Fase 3".

**Fica para a fase seguinte**: remover a contagem fixa de pastas do README.

**Resultado mensurável**: 1 checagem atualizada; 0 menções a "Fase 3" no README; o README ainda não contém "Fase 4" nem "oráculo de paridade" nesta fase; build verde.

**Depende de**: `—`.

**Fronteiras técnicas**:

- O check 3.9.11 é a única mudança desta fase.
- A condição final é `!text.contains("Fase 3")`; "Fase 4" e "oráculo de paridade" deixam de ser proibidos.
- O comentário explica que a F4 e o oráculo estão concluídos; a Fase 3 permanece proibida para não publicar uma promessa cronológica.
- O README não é alterado nesta fase.

**Entregáveis**:

- `ReadmeConsistencyTest.groovy` com o check 3.9.11 atualizado.
- Saída do build verde com o check 3.9.11 aprovado.

**Passos técnicos**:

1. Abrir `src/test/archetype-post-generate/ReadmeConsistencyTest.groovy` nas linhas 384-389.
2. Substituir o comentário 384-386 pela explicação da nova permissão.
3. Substituir o nome do check por `3.9.11 the README does not promise roadmap Phase 3`.
4. Substituir a condição por `!text.contains("Fase 3")`.
5. Rodar `mvn -B test` e conferir 54/54 suítes.
6. Conferir que o README não contém "Fase 3", "Fase 4" nem "oráculo de paridade".

**Dados e contratos**:

- [contracts/readme-consistency-checks.md](./contracts/readme-consistency-checks.md): seção 1.
- [data-model.md](./data-model.md): `ConsistencyCheck`.
- [quickstart.md](./quickstart.md): cenário 1.

**Aceite**:

- O check 3.9.11 proíbe apenas "Fase 3".
- Inserir "Fase 4" ou "oráculo de paridade" não faz a checagem falhar.
- Inserir "Fase 3" faz a checagem falhar.
- O README permanece inalterado.
- `mvn -B test` passa com 54/54 suítes.

**Validação**:

- `mvn -B test`.
- `Select-String -Path README.md -Pattern 'Fase 3'` retorna 0.
- `Select-String -Path src/test/archetype-post-generate/ReadmeConsistencyTest.groovy -Pattern '3.9.11 the README does not promise roadmap Phase 3'` retorna 1.

**Riscos**:

- Condição ampla demais libera "Fase 3": mitigada por manter a comparação exata `!text.contains("Fase 3")`.
- Nome do check desatualizado: mitigado por substituir o nome junto com a condição.
- README alterado por engano: mitigado por conferir `git diff -- README.md` vazio nesta fase.

## Fase 2 — Remover a contagem fixa de pastas do README

**Objetivo**: retirar do README a contagem fixa "22 pastas" e descrever o mecanismo "1 pasta = 1 cenário".

**Entra**:

- Substituição da linha 680 do mapa.
- Preservação da largura interna da caixa ASCII.

**Fica para a fase seguinte**: impedir que novas contagens de pastas voltem.

**Resultado mensurável**: 0 ocorrências de "22 pastas"; 1 ocorrência de "1 pasta = 1 cenário"; build verde.

**Depende de**: Fase 1.

**Fronteiras técnicas**:

- A linha original é `│    22 pastas                                 │`.
- A linha nova mantém o mesmo número de caracteres e o mesmo alinhamento da caixa.
- O texto novo é `│    1 pasta = 1 cenário                       │`.
- Nenhuma outra linha do mapa é alterada.

**Entregáveis**:

- `README.md` com a linha 680 atualizada.
- Build verde com o check 3.3 ainda sem `pastas`.

**Passos técnicos**:

1. Abrir `README.md` na linha 680.
2. Substituir o conteúdo interno "22 pastas" por "1 pasta = 1 cenário".
3. Ajustar os espaços finais para manter a borda direita alinhada.
4. Rodar `mvn -B test` e conferir 54/54 suítes.
5. Conferir `Select-String -Path README.md -Pattern '22 pastas'` retorna 0.
6. Conferir `Select-String -Path README.md -Pattern '1 pasta = 1 cenário'` retorna 1.

**Dados e contratos**:

- [contracts/readme-system-section.md](./contracts/readme-system-section.md): seção 0 (mapa).
- [contracts/readme-system-section.md](./contracts/readme-system-section.md): seção 0 (mapa).
- [quickstart.md](./quickstart.md): cenário 2.

**Aceite**:

- "22 pastas" não aparece mais.
- "1 pasta = 1 cenário" aparece exatamente 1 vez.
- A caixa ASCII continua legível e alinhada.
- `mvn -B test` passa.

**Validação**:

- `mvn -B test`.
- `Select-String -Path README.md -Pattern '22 pastas'` retorna 0.
- `Select-String -Path README.md -Pattern '1 pasta = 1 cenário'` retorna 1.

**Riscos**:

- Borda da caixa desalinhada: mitigada por manter a mesma largura interna.
- Contagem apenas trocada por 26: mitigada por usar a descrição do mecanismo, não um número.
- Outra contagem de pastas no README: mitigada pela Fase 3.

## Fase 3 — Bloquear contagens de pastas no teste

**Objetivo**: fazer a checagem de consistência falhar se uma contagem fixa de pastas voltar.

**Entra**:

- Ampliação do regex do check 3.3 para incluir `pastas`.
- Atualização do nome do check para "test or fixture counts".

**Fica para a fase seguinte**: abrir a seção do sistema no README.

**Resultado mensurável**: 1 regra ampliada; 0 contagens de pastas no README; build verde.

**Depende de**: Fase 2.

**Fronteiras técnicas**:

- O regex final é `(?m)^.*\b\d+\s+(?:suites|suítes|checks|fixtures|pastas)\b.*$`.
- A regra continua bloqueando suítes, checks e fixtures.
- A regra não bloqueia "1 pasta = 1 cenário", porque não há número antes de "pastas".
- Nenhuma outra checagem é alterada.

**Entregáveis**:

- `ReadmeConsistencyTest.groovy` com o check 3.3 ampliado.
- Build verde com a regra nova.

**Passos técnicos**:

1. Abrir `ReadmeConsistencyTest.groovy` nas linhas 113-117.
2. Substituir o nome do check para `3.3 the README does not hard-code the test or fixture counts`.
3. Acrescentar `pastas` ao grupo do regex.
4. Rodar `mvn -B test` e conferir 54/54 suítes.
5. Inserir temporariamente uma linha "26 pastas" no README, rodar `mvn -B test` e conferir falha do check 3.3.
6. Restaurar o README e rodar `mvn -B test` de novo.

**Dados e contratos**:

- [contracts/readme-consistency-checks.md](./contracts/readme-consistency-checks.md): seção 2.
- [data-model.md](./data-model.md): `ConsistencyCheck`.
- [quickstart.md](./quickstart.md): cenário 3.

**Aceite**:

- O check 3.3 contém `pastas`.
- O README sem contagem de pastas passa.
- Uma linha com "N pastas" faz o check falhar.
- Suítes, checks e fixtures continuam bloqueados.
- `mvn -B test` passa.

**Validação**:

- `mvn -B test`.
- `Select-String -Path src/test/archetype-post-generate/ReadmeConsistencyTest.groovy -Pattern 'fixtures\|pastas'` retorna 1.
- `Select-String -Path README.md -Pattern '^.*\d+\s+pastas.*$'` retorna 0.

**Riscos**:

- Regex amplo demais bloqueia texto legítimo: mitigado por exigir um número antes de "pastas".
- Mutação de teste esquecida no README: mitigada por restaurar e rodar o build de novo.
- Contagem de suítes ou fixtures passa a escapar: mitigada por manter o grupo existente.

## Fase 4 — Abrir a seção do sistema no README

**Objetivo**: criar a visão ponta a ponta do sistema C2, com topologia, duas rotas e exemplo Cliente → Produto.

**Entra**:

- Item no índice, depois de "Archetype Parcial".
- Nova seção `## Sistema de Modularização C2 🧭` com âncora `sistema-de-modularizacao-c2`.
- Subseções 1–3: topologia e limites, duas rotas, exemplo.
- Diagrama das duas rotas.
- Exemplo com `clinica-dr-antonio`, `Cliente` e `Produto`.
- Comandos de instalação do shell e do parcial.

**Fica para a fase seguinte**: documentar arquitetura, contrato e fonte única.

**Resultado mensurável**: 1 seção; 1 diagrama; 1 exemplo; 2 rotas; 1 aplicação; 2 contratos; 0 mudanças de produção.

**Depende de**: Fase 3.

**Fronteiras técnicas**:

- A seção é inserida entre a linha 1596 e a âncora `<a id="acrescentando-novas-flags" name=` da linha 1597.
- A âncora usa kebab-case e o cabeçalho leva o link `↑ topo`.
- O diagrama é um bloco `text` com as duas rotas convergindo para o mesmo app.
- O exemplo usa `clinica-dr-antonio`, package base `br.com.drantonio`, `Cliente` e `Produto`.
- Os contratos do exemplo ficam em `src/test/resources/br/com/drantonio/cliente/contract/contract.json` e `.../produto/contract/contract.json`.
- Nenhuma menção a "Fase 3".

**Entregáveis**:

- `README.md` com o item no índice e a seção aberta.
- Subseções 1–3 completas.
- Diagrama e exemplo.

**Passos técnicos**:

1. Abrir `README.md` na linha 78 e adicionar o item do índice.
2. Abrir `README.md` na linha 1597 e inserir a âncora, o título e a introdução.
3. Escrever a subseção 1 com C2, C1, limites, 35/18 e 9/2.
4. Escrever a subseção 2 com shell, parcial, comandos de instalação, sentinela e diagrama.
5. Escrever a subseção 3 com a tabela do exemplo, os dois contratos e a árvore final.
6. Rodar `mvn -B test` e conferir 54/54 suítes.
7. Conferir que "Fase 3" continua ausente e que nenhuma contagem fixa foi publicada.

**Dados e contratos**:

- [contracts/readme-system-section.md](./contracts/readme-system-section.md): seções 1–3.
- [data-model.md](./data-model.md): `ReadmeSystemSection`, `Subsection`, `Route`, `Example`.
- [quickstart.md](./quickstart.md): cenário 4.

**Aceite**:

- O índice aponta para a nova seção.
- A seção existe com a âncora correta.
- O diagrama mostra as duas rotas.
- O exemplo mostra `clinica-dr-antonio`, `Cliente` e `Produto`.
- `mvn -B test` passa.

**Validação**:

- `mvn -B test`.
- `Select-String -Path README.md -Pattern 'sistema-de-modularizacao-c2','Sistema de Modularização C2','C2','C1','shell','parcial','Cliente','Produto'` encontra todas.
- `Select-String -Path README.md -Pattern 'Fase 3'` retorna 0.

**Riscos**:

- Seção inserida no lugar errado quebra a ordem de leitura: mitigada pela âncora de destino.
- Diagrama desalinhado: mitigado por bloco `text` simples e revisão visual.
- Exemplo contradiz o contrato por funcionalidade: mitigado por usar os caminhos reais do `src/test/resources`.
- Índice duplicado: mitigado por conferir 1 ocorrência do link.

## Fase 5 — Documentar arquitetura, contrato e fonte única

**Objetivo**: explicar o núcleo compartilhado, o pacote por funcionalidade, o contrato por funcionalidade, a fonte única e a guarda.

**Entra**:

- Subseções 4–7.
- 4 peças de autenticação genérica no núcleo e 3 vinculadas à entidade.
- Caminhos do contrato por funcionalidade.
- 14 modelos, 13 idênticos e 1 entidade transformada.
- 0 cópias locais.
- Catálogo 35/18 e 9/2.

**Fica para a fase seguinte**: documentar oráculo, limites, testes e integração contínua.

**Resultado mensurável**: 4 subseções; 1 contrato por funcionalidade; 14 modelos; 13 + 1; 0 cópias locais; catálogo 35/18 e 9/2.

**Depende de**: Fase 4.

**Fronteiras técnicas**:

- A subseção 4 descreve `<PACKAGE BASE>/`, `ApiStarter.java`, `config/authentication`, `config/properties`, `config/routes` e `<PACKAGE BASE>.<entity_package_name>`.
- A subseção 5 descreve o JSON em `src/test/resources/.../contract/contract.json` e os leitores/testes em `src/test/java/.../contract/`.
- A subseção 6 descreve a derivação em `generate-resources` e a saída em `target/generated-resources/`.
- A subseção 7 descreve o catálogo e a proibição de misturar os catálogos.
- Nenhum caminho antigo de contrato é citado.

**Entregáveis**:

- `README.md` com as subseções 4–7.

**Passos técnicos**:

1. Abrir a seção `sistema-de-modularizacao-c2` após a subseção 3.
2. Acrescentar a subseção 4 com o núcleo e a funcionalidade.
3. Acrescentar a subseção 5 com o contrato por funcionalidade.
4. Acrescentar a subseção 6 com a fonte única e a guarda.
5. Acrescentar a subseção 7 com o catálogo.
6. Rodar `mvn -B test` e conferir 54/54 suítes.
7. Conferir que o caminho antigo `src/test/resources/contracts/contract.json` não aparece.

**Dados e contratos**:

- [contracts/readme-system-section.md](./contracts/readme-system-section.md): seções 4–7.
- [data-model.md](./data-model.md): `Subsection`, `ReadmeSystemSection`.
- [quickstart.md](./quickstart.md): cenário 5.

**Aceite**:

- A seção explica o núcleo e a funcionalidade.
- O contrato por funcionalidade aparece com o caminho correto.
- A fonte única mostra 14 modelos, 13 idênticos e 1 entidade transformada.
- A guarda explica a falha por cópia, divergência ou transformação extra.
- O catálogo mostra 35/18 e 9/2.
- `mvn -B test` passa.

**Validação**:

- `mvn -B test`.
- `Select-String -Path README.md -Pattern 'ApiStarter','config/authentication','config/properties','config/routes','fonte única','guarda','13','1 entidade transformada','0 cópias locais','35 opções','18 filesets','9 opções','2 filesets'` encontra todas.
- `Select-String -Path README.md -Pattern 'src/test/resources/contracts/contract.json'` retorna 0.

**Riscos**:

- Duplicar detalhes já existentes na seção Archetype Parcial: mitigado por escrever uma visão de sistema e linkar a seção detalhada.
- Citar caminho antigo: mitigado pela checagem negativa.
- Números de catálogo errados: mitigados pelos checks 2.1, 2.2, 3.9.5 e 3.9.6 já existentes.

## Fase 6 — Documentar oráculo, limites, testes e CI

**Objetivo**: explicar o oráculo de paridade, os limites, o pipeline de testes e a integração contínua, e atualizar a seção de CI para os seis passos.

**Entra**:

- Subseções 8–11.
- Oráculo com 20 arquivos da fatia compartilhada, 3 nomes normalizados, 3 rótulos, opt-in e distinção teste/produção.
- Lista de limites.
- Seis comandos.
- Seção de CI atualizada.
- Links de aprofundamento.

**Fica para a fase seguinte**: instalar a guarda anti-drift da nova seção.

**Resultado mensurável**: 1 subseção do oráculo; 1 lista de limites; 6 comandos; 1 seção de CI atualizada; 0 contagens fixas; 0 mudanças de produção.

**Depende de**: Fase 5.

**Fronteiras técnicas**:

- O oráculo é descrito como teste, não produção.
- A fatia tem 20 arquivos: 4 classes principais, 15 arquivos de contrato e 1 contrato JSON.
- A normalização cobre apenas pacote base, `entity_package_name` e `entity_name`.
- Os rótulos são `faltando na esquerda`, `faltando na direita` e `conteúdo difere`.
- O comando opt-in é `mvn -B test "-Deda.verify.parity=true"`.
- A seção de CI em `README.md:2258-2265` passa de dois para seis passos, na ordem do `.github/workflows/ci.yml:29-57`.
- Nenhuma contagem de suítes, checks ou fixtures é publicada.

**Entregáveis**:

- `README.md` com as subseções 8–11.
- `README.md` com a seção de CI atualizada.

**Passos técnicos**:

1. Abrir a seção `sistema-de-modularizacao-c2` após a subseção 7.
2. Acrescentar a subseção 8 com o oráculo.
3. Acrescentar a subseção 9 com os limites.
4. Acrescentar a subseção 10 com os seis comandos e o link para a seção de CI.
5. Acrescentar a subseção 11 com os links de aprofundamento.
6. Abrir `README.md:2258-2265` e substituir "dois comandos" pelos seis passos.
7. Rodar `mvn -B test` e conferir 54/54 suítes.
8. Conferir os seis comandos e a ausência de "22 pastas" e "Fase 3".

**Dados e contratos**:

- [contracts/readme-system-section.md](./contracts/readme-system-section.md): seções 8–11 e contrato de CI.
- [data-model.md](./data-model.md): `Subsection`, `CiPipeline`.
- [contracts/readme-system-section.md](./contracts/readme-system-section.md): seções 8 e 9.
- [quickstart.md](./quickstart.md): cenário 6.

**Aceite**:

- A seção explica o oráculo e o opt-in.
- Os limites estão declarados.
- A seção de CI lista os seis passos na ordem.
- O README não publica contagens de suítes, checks ou fixtures.
- `mvn -B test` passa.

**Validação**:

- `mvn -B test`.
- `Select-String -Path README.md -Pattern 'oráculo de paridade','20 arquivos','-Deda.verify.parity=true','C1','migração','uma funcionalidade por execução'` encontra todas.
- `Select-String -Path README.md -Pattern 'mvn -B -f feature-archetype/pom.xml clean install','mvn -B test "-Deda.combined=true"','mvn -B test "-Deda.verify.parity=true"','mvn -B test "-Deda.verify.installed.jar=true"'` encontra todas.

**Riscos**:

- Duplicar a seção de CI em dois lugares: mitigado por manter a seção de CI como fonte detalhada e a subseção 10 como resumo com link.
- Descrever o oráculo como produção: mitigado por exigir "não é produção" e "não compara o app inteiro".
- Ordem dos comandos errada: mitigada pela conferência contra `.github/workflows/ci.yml:29-57`.

## Fase 7 — Guarda anti-drift da nova seção

**Objetivo**: impedir que a nova seção e o pipeline de CI desapareçam ou divirjam sem falhar o build.

**Entra**:

- Bloco 3.10 em `ReadmeConsistencyTest.groovy` com 12 checagens.
- Recorte da seção por âncoras e recorte da seção de CI.
- Checagens de tópicos, exemplo, catálogo, seis comandos e distinção teste/produção.

**Fica para a fase seguinte**: não há fase seguinte; esta é a fase de fechamento.

**Resultado mensurável**: 12 checagens novas; 0 falhas; 0 contagens fixas; build verde.

**Depende de**: Fase 6.

**Fronteiras técnicas**:

- O recorte da seção vai da âncora `sistema-de-modularizacao-c2` até a âncora `acrescentando-novas-flags`.
- O recorte da CI vai da âncora `testabilidade-como-rodar-maven` até a âncora `testabilidade-verify-groovy-o-hook-pos-build`.
- As checagens 3.10.1–3.10.12 usam `contains` de tokens estáveis, sem números de linha; a 3.10.10 compara as posições e a 3.10.12 compara as âncoras com os `id="..."` do README.
- Nenhuma checagem existente é removida ou enfraquecida.

**Entregáveis**:

- `ReadmeConsistencyTest.groovy` com o bloco 3.10 e as 12 checagens.

**Passos técnicos**:

1. Abrir `ReadmeConsistencyTest.groovy` antes do `println ""` final.
2. Declarar `systemStart`, `systemEnd`, `system` e `ciStart`, `ciEnd`, `ciSection`.
3. Acrescentar 3.10.1 para a seção existir.
4. Acrescentar 3.10.2 para C2 atual e C1 futura.
5. Acrescentar 3.10.3 para as duas rotas.
6. Acrescentar 3.10.4 para o contrato por funcionalidade.
7. Acrescentar 3.10.5 para a fonte única e a guarda.
8. Acrescentar 3.10.6 para o oráculo e o opt-in.
9. Acrescentar 3.10.7 para os limites.
10. Acrescentar 3.10.8 para o exemplo Cliente → Produto.
11. Acrescentar 3.10.9 para o catálogo.
12. Acrescentar 3.10.10 para os seis comandos da CI.
13. Acrescentar 3.10.11 para a distinção teste/produção e 3.10.12 para a existência das âncoras citadas.
14. Rodar `mvn -B clean test` e conferir 54/54 suítes e as 12 checagens.
15. Fazer uma contraprova: remover um token de uma cópia do README, rodar o teste e conferir a falha; restaurar o README.

**Dados e contratos**:

- [contracts/readme-consistency-checks.md](./contracts/readme-consistency-checks.md): seção 3.
- [data-model.md](./data-model.md): `ConsistencyCheck`; o campo `scope`.
- [quickstart.md](./quickstart.md): cenário 7.

**Aceite**:

- As 12 checagens aparecem no log e passam.
- Remover um token obrigatório faz a checagem correspondente falhar.
- Nenhuma verificação existente é enfraquecida.
- `mvn -B clean test` passa com 54/54 suítes.

**Validação**:

- `mvn -B clean test`.
- Conferir `PASS: 3.10.1` até `PASS: 3.10.12` no log.
- Contraprova com remoção de token e restauração do README.

**Riscos**:

- Recorte por âncora falha se a âncora mudar: mitigado por usar as âncoras estáveis e a checagem 3.10.1.
- Checagem ampla demais aceita seção incompleta: mitigada por 12 checagens separadas.
- Contraprova deixa o README alterado: mitigada por cópia de segurança e restauração antes do build final.

## Constitution Check — Reavaliação pós-desenho

| Princípio | Situação pós-desenho |
|---|---|
| I — Modularidade por Chave de Ativação | ✅ Nenhuma capacidade nova; apenas documentação e teste |
| II — Convenção Fixa de Nomenclatura | ✅ Âncora em kebab-case; suíte existente preservada |
| III — Pacote por Funcionalidade | ✅ Nenhum template Java alterado |
| IV — Binding Duplo de Configuração | ✅ Nenhuma configuração alterada |
| V — Credenciais Nunca no Repositório | ✅ Nenhuma credencial criada ou lida |
| VI — Validar Antes de Culpar o Código | ✅ Quickstart valida o build; nenhum código de produção alterado |
| Technology Stack & Constraints | ✅ Nenhum item da stack alterado |
| Governance | ✅ Nenhuma emenda necessária |

Nenhuma violação. O plano está pronto para gerar `research.md`, `data-model.md`, `contracts/` e `quickstart.md`.
