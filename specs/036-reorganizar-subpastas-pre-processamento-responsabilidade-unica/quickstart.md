# Quickstart: validar a reorganização das subpastas do procedimento

**Feature**: `036-reorganizar-subpastas-pre-processamento-responsabilidade-unica`

Guia de validação. Cada passo prova um requisito da spec. Rodar na raiz do projeto (PowerShell no Windows; os comandos equivalentes valem em Linux/macOS).

## Pré-requisitos

- Maven e Java 17 ou 21 disponíveis (o CI usa JDK 21).
- Acesso ao `src/main/resources/llm-maven-flags-inference/`.
- Para o passo 6, o JAR do archetype instalado no repositório local após a mudança.
- Cenários de geração existentes identificados (ver `README.md` e `src/test/resources/projects/`).

## 1. Inventário inicial e contagem

Antes de qualquer movimentação, registrar o estado atual:

```powershell
$proc = "src/main/resources/llm-maven-flags-inference"
Get-ChildItem $proc -Recurse -File |
  Group-Object { Split-Path $_.DirectoryName -Leaf } |
  Select-Object Name, Count
```

Esperado no início: 54 arquivos (48 Markdown e 6 JSON), distribuição `8 / 16 / 19 / 6 / 5` (pasta de templates com 6 JSON).

Registrar também os hashes dos 6 JSON:

```powershell
Get-ChildItem "$proc/*" -Directory |
  Where-Object { $_.Name -like "*templates*" } |
  Get-ChildItem -Filter *.json |
  Get-FileHash -Algorithm SHA256 | Sort-Object Path |
  Format-Table Hash, Path -AutoSize
```

Prova: FR-007, FR-008, FR-009; SC-001.

## 2. Inventário categorizado (Fase 1)

Conferir o inventário de migração produzido na Fase 1 (`contracts/mapping-and-map-contract.md`, MM-01 a MM-06):

- 54 itens, cada arquivo uma única vez;
- cada item com caminho atual, caminho novo, tipo, assunto, categoria, numeração, nome e hash;
- uma categoria por arquivo;
- referências compartilhadas marcadas para a subpasta comum e referências/arquivos de apoio exclusivos para a categoria;
- 6 JSON de templates de contrato marcados com `alteracao_permitida = nenhuma`;
- categorias ordenadas pela sequência real do fluxo.

Prova: FR-001, FR-002, FR-003, FR-005, FR-006, FR-007, FR-008, FR-009; SC-001, SC-002, SC-004.

## 3. Estrutura, categorias e numeração (Fases 2 e 3)

```powershell
Get-ChildItem $proc -Directory | Sort-Object Name | Select-Object -ExpandProperty Name
Get-ChildItem $proc -Directory | ForEach-Object {
  $names = Get-ChildItem $_.FullName -File | Sort-Object Name | Select-Object -ExpandProperty Name
  "=== $($_.Name) ==="; $names
}
```

Conferir:

- cada subpasta tem numeral de dois dígitos contínuo a partir de `01`, sem lacunas e nome descritivo em minúsculas/hífens;
- cada subpasta denota uma única categoria e não está vazia;
- cada arquivo tem numeral de dois dígitos contínuo dentro da subpasta, sem lacunas nem nomes repetidos;
- os 6 JSON de templates de contrato continuam com conteúdo idêntico ao hash registrado no passo 1 (a pasta pode ter outro nome/número);
- nenhuma subpasta antiga vazia permanece e não existe cópia de compatibilidade.

Prova: FR-001, FR-002, FR-003, FR-004, FR-005, FR-006, FR-007, FR-016; SC-002, SC-003, SC-004, SC-012.

## 4. Mapa, contagens e referências (Fase 4)

- Abrir o mapa (novo caminho do antigo `01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md`) e conferir:
  - inventário com todos os arquivos do procedimento, cada um uma vez;
  - ordem global correspondente ao fluxo real, com a contagem de documentos de execução registrada;
  - contagem de Markdown, contagem de JSON (6) e distribuição iguais às da árvore;
  - nenhum caminho antigo em uso operacional.
- Buscar caminhos antigos no trajeto operacional (prompts, mapa, README e testes), excluindo `specs/*/spec.md` históricas, `graphify-out/`, `target/` e registros de migração desta spec:

```powershell
$old = "01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md", "04-templates-de-contrato", "05-referencias-normativas-do-procedimento"
$targets = @($proc, "README.md", "src/test")
foreach ($t in $old) { Select-String -Path $targets -Pattern $t -Recurse -ErrorAction SilentlyContinue }
```

Esperado: 0 resultado em uso operacional; referências cruzadas e mensagens de parada apontando para arquivos existentes.

Prova: FR-009, FR-010, FR-011, FR-012, FR-020; SC-005, SC-006, SC-010.

## 5. Suítes, README e verificações automatizadas (Fase 5)

```powershell
mvn -B clean test
```

Esperado: build verde com todas as suítes de contrato passando; `ReadmeConsistencyTest` e as verificações que fixam caminho/contagem refletindo a árvore nova; 0 caminho antigo em README e testes; catálogo de flags, regras de negócio, pós-processador e templates Java inalterados.

Prova: FR-013, FR-014, FR-018, FR-020; SC-006, SC-007, SC-008, SC-010.

## 6. JAR instalado e não regressão (Fase 6)

```powershell
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B test "-Deda.verify.installed.jar=true"
```

Conferir o JAR instalado (árvore nova presente e 0 caminho antigo em uso operacional) e comparar os cenários de geração existentes com a mesma spec de entrada e as mesmas flags antes e depois:

- estrutura de pastas do módulo gerado;
- contrato materializado;
- linha de comando do archetype.

Esperado: resultado equivalente; 0 divergência; nenhuma alteração nos 6 JSON de templates de contrato, no catálogo, nas regras de negócio, no pós-processador ou na constitution.

Prova: FR-007, FR-014, FR-015, FR-017, FR-018, FR-019, FR-022; SC-007, SC-008, SC-009, SC-011, SC-014.

## 7. Rollback em falha simulada

Simular uma colisão de nome ou falha no meio da movimentação em cópia de trabalho conforme `contracts/verification-contract.md` (VC-07) e conferir:

- a operação é interrompida sem sobrescrever arquivo;
- a árvore final é idêntica à anterior (mesmos caminhos e hashes);
- nenhum estado parcial ou subpasta vazia criada pela tentativa permanece.

Prova: FR-021; SC-013.

## 8. Escopo respeitado

- `src/main/groovy/`, `src/main/resources/META-INF/archetype_post_generate_*`, `src/main/resources/archetype-resources/`, `pom.xml` e `.specify/memory/constitution.md` sem alteração.
- `graphify-out/` e `target/` não editados.
- Specs históricas intactas.
- 6 JSON de templates de contrato com hashes idênticos aos do passo 1.

Prova: FR-007, FR-014, FR-019, FR-020; SC-007, SC-010.
