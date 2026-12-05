# Contrato: documentação corrente

**Feature**: `020-c2-modular-monolith-domain-part2-partial-feature-archetype`  
**Escopo**: o que muda no README, nos dois documentos correntes do procedimento e no comentário da opção do contrato. Documentos históricos ficam de fora.

## 1. Princípios

- A documentação corrente ensina o caminho novo do contrato e o uso do parcial.
- A documentação histórica (`specs/_archive/`, specs de ciclos anteriores, registros de bugs) não é reescrita.
- Os artefatos do mapa do projeto (`graphify-out/`) não são tocados.
- Projetos já gerados não são migrados.
- O README não publica contagem de verificações nem contagem de suítes.
- O README não promete a Fase 3 nem a Fase 4 do roadmap.

## 2. README.md

### 2.1 Seções que mudam

| Seção atual | Mudança | Motivo |
|---|---|---|
| Índice | entradas novas para o parcial | o leitor precisa achar o assunto |
| Tecnologias Utilizadas | nenhuma linha nova; o parcial reutiliza as versões do build raiz | evitar dependência fantasma |
| Maven Coordinates do Projeto | acrescentar as coordenadas do parcial | o operador precisa instalar o artefato |
| Instalação do Archetype no M2 | acrescentar o comando do parcial e a ordem shell → parcial | dois artefatos, dois comandos |
| Montagem do Artefato (Build) | acrescentar a fronteira do POM mínimo | o leitor precisa saber que o POM da aplicação não ganha o build do módulo |
| Testabilidade: Artefato × Módulo Gerado | trocar o caminho do contrato e registrar a fixture do parcial | o caminho antigo deixa de existir |
| Flags do mvn archetype:generate | acrescentar o bloco do parcial no fim, sem misturar com o catálogo do shell | 35 opções do shell × 9 do parcial |
| Procedimento para Especificação/Spec | exemplos de contrato no caminho novo | os exemplos são copiados pelo leitor |

### 2.2 Conteúdo novo obrigatório

**Coordenadas e instalação**

```text
com.eda-archetype:eda-feature-archetype:0.0.1-SNAPSHOT
mvn -B -f feature-archetype/pom.xml clean install
```

Ordem:

```bash
mvn -B clean install "-Darchetype.test.skip=true"   # shell
mvn -B -f feature-archetype/pom.xml clean install    # parcial
```

**Comando do parcial**

O README traz o comando com o sentinela, `outputDirectory` na raiz da aplicação e as 9 opções. O comando aparece em bloco copiável, com a nota de que no PowerShell os `-D` com vírgula ficam entre aspas.

**Aviso sobre o POM**

Uma frase curta: o parcial faz merge do POM mínimo no `pom.xml` da aplicação; o POM pode ser reformatado; nenhuma seção do build do módulo é copiada; o GAV da aplicação não muda.

**Contrato por funcionalidade**

```text
src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json
```

Uma frase: cada funcionalidade tem seu próprio contrato e o contrato anterior nunca é sobrescrito.

### 2.3 O que não pode aparecer no README

- `src/test/resources/contracts/contract.json` como caminho corrente.
- Contagem de suítes ou de verificações.
- Promessa de fonte única de modelos.
- Promessa de oráculo de paridade.
- Promessa de migração automática de projetos já gerados.
- Opção nova.
- Instrução para editar arquivo gerado à mão.
- Contagem de fixtures.

### 2.4 Verificação

`ReadmeConsistencyTest` precisa falhar quando:

- o README cita o caminho antigo do contrato;
- o README não cita o artefato do parcial;
- o README não cita o comando do parcial;
- o README não cita as 9 opções e os 2 conjuntos;
- o README publica contagem de verificações;
- o README promete a Fase 3 ou a Fase 4 do roadmap.

## 3. Procedimento: `02-procedimento-do-agente/06`

**Arquivo**: `src/main/resources/llm-maven-flags-inference/02-procedimento-do-agente/06-verificar-o-diretorio-gerado-o-pacote-a-copia-do-contrato-e-o-build.md`

### 3.1 Trecho atual

```text
### 1.3 Validar o contrato copiado

Quando `enable_folder_src_test_java=true`, confirme:

src/test/resources/contracts/contract.json
```

### 3.2 Trecho novo

```text
### 1.3 Validar o contrato copiado

Quando `enable_folder_src_test_java=true`, confirme:

src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json

O contrato fica no pacote da própria funcionalidade. O arquivo deve ser byte a
byte igual ao contrato materializado.
```

### 3.3 Regras

- O caminho antigo não aparece mais no documento.
- A regra de `enable_folder_src_test_java=true` continua valendo para o shell.
- O documento não descreve o parcial; ele descreve o caminho do contrato.
- O restante do documento (destino, `package`, compilação, falhas) não muda.
- Nenhuma parada (`STOP-EXEC-01`) é criada, renomeada ou removida.

## 4. Procedimento: `03-regras-de-formacao-do-contrato/09`

**Arquivo**: `src/main/resources/llm-maven-flags-inference/03-regras-de-formacao-do-contrato/09-materializar-o-contrato-emitir-seu-caminho-e-decidir-sua-copia-para-o-modulo.md`

### 4.1 Trecho atual

```text
## 6. Cópia no projeto gerado

O pós-processador copia o contrato para:

src/test/resources/contracts/contract.json
```

### 4.2 Trecho novo

```text
## 6. Cópia no projeto gerado

O pós-processador copia o contrato para:

src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json

Cada funcionalidade tem seu próprio contrato. Um contrato existente não é
sobrescrito.
```

### 4.3 Regras

- O caminho antigo não aparece mais no documento.
- As condições de cópia continuam: `entity_contract_file_path` existe e não é `none`; `enable_folder_src_test_java=true` no shell.
- A regra de caminho absoluto e a regex `^[^\r\n]*\.json$` não mudam.
- A parada `STOP-DER-04` não muda.
- O documento não descreve o parcial; ele descreve o caminho do contrato.

## 5. Comentário da opção `entity_contract_file_path`

**Arquivo**: `src/main/resources/META-INF/maven/archetype_metadata_required_properties/property-20-entity_contract_file_path.xml`

### 5.1 Antes

O comentário descreve a cópia para `src/test/resources/contracts/contract.json`.

### 5.2 Depois

O comentário descreve a cópia para `src/test/resources/<pacote base>/<entity_package_name>/contract/contract.json` e diz que o contrato existente não é sobrescrito.

### 5.3 Regras

- O nome, o tipo, o default e a regex da opção não mudam.
- O comportamento do shell continua guardado por `enable_folder_src_test_java=true`.
- O shell continua com 35 opções.
- O comentário não descreve o parcial.

## 6. Documentos que não mudam

| Documento | Por quê |
|---|---|
| `specs/_archive/**` | histórico |
| Specs de ciclos anteriores (`specs/018-*`, ...) | histórico |
| `.specify/bugs/**` | registro de bug |
| `graphify-out/**` | mapa do projeto |
| `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/spec.md` | fonte de requisitos |
| `specs/020-c2-modular-monolith-domain-part2-partial-feature-archetype/plan.md` | este plano |
| Artefatos gerados em projetos existentes | fora de escopo (FR-039) |

## 7. Varredura final

Comando de conferência (excluir histórico e o mapa do projeto):

```powershell
Get-ChildItem -Recurse -File |
  Where-Object { $_.FullName -notmatch '\\specs\\(018|019|_archive)\\|\\graphify-out\\|\\target\\|\\.git\\' } |
  Select-String -Pattern 'src/test/resources/contracts/contract.json'
```

**Critério**: 0 ocorrências no código e na documentação correntes.

Ocorrências permitidas:

- documentos históricos;
- registros de bug;
- o mapa do projeto;
- este contrato e o `research.md`, que citam o caminho antigo para descrever a migração.

## 8. Critérios de aceite da documentação

| Critério | Esperado |
|---|---|
| README cita o artefato do parcial | sim |
| README cita o comando do parcial | sim |
| README cita 9 opções e 2 conjuntos | sim |
| README cita o contrato por funcionalidade | sim |
| README avisa sobre o merge do POM | sim |
| README publica contagem de verificações | não |
| README promete Fase 3 ou Fase 4 do roadmap | não |
| Documento `06` cita o caminho novo | sim |
| Documento `09` cita o caminho novo | sim |
| Comentário de `entity_contract_file_path` cita o caminho novo | sim |
| Caminho antigo no código e na documentação correntes | 0 |
| Documentos históricos alterados | 0 |
| Mapa do projeto alterado | 0 |
