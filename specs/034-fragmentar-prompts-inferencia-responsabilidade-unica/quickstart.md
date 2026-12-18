# Quickstart: validar a fragmentação dos prompts

**Feature**: `034-fragmentar-prompts-inferencia-responsabilidade-unica`

Guia de validação. Cada passo prova um requisito da spec. Rodar na raiz do projeto.

## Pré-requisitos

- `git` e Maven disponíveis.
- JAR do archetype instalado no repositório local antes de comparar resultados.
- Cenários de geração existentes identificados (specs de homologação do `README.md`).

## 1. Inventário e contagem

```powershell
Get-ChildItem src/main/resources/llm-maven-flags-inference -Recurse -File |
  Group-Object DirectoryName |
  Select-Object Name, Count
```

Esperado ao fim da Fase 5: `7 / 16 / 19 / 6 / 4`, total 52 arquivos.

Prova: FR-009, FR-010, SC-003.

## 2. Um assunto por prompt

Para cada prompt, ler o título e o bloco `Entrega`:

```powershell
Get-ChildItem src/main/resources/llm-maven-flags-inference -Recurse -Filter *.md |
  ForEach-Object { $_.Name; Select-String -Path $_.FullName -Pattern '^\*\*Entrega\*\*' }
```

Esperado: um título com um verbo de decisão e uma `Entrega` por arquivo.

Prova: FR-001, FR-002, FR-016, SC-001, SC-002.

## 3. Ordem real de uso

Abrir `01-inicializacao/02-mapa-dos-arquivos-e-ordem-de-execucao.md` e conferir:

- inventário com todos os arquivos, cada um uma vez;
- ordem global igual à sequência real;
- nenhum caminho antigo.

Prova: FR-003, FR-009, FR-011, SC-003, SC-004.

## 4. Referências e paradas

```powershell
Select-String -Path "src/main/resources/llm-maven-flags-inference/**/*.md" -Pattern "03-regras-de-formacao-do-contrato/0[0-9]-" |
  Select-Object Path, LineNumber, Line
```

Esperado: nenhum caminho inexistente; mensagens de parada apontando para o dono da regra.

Prova: FR-011, FR-012.

## 5. Suítes de contrato

```powershell
mvn -B clean test
```

Esperado: verde, com as três suítes lendo a contagem e os caminhos novos.

Prova: FR-013, P9.

## 6. Artefato e não regressão

```powershell
mvn -B clean install -Darchetype.test.skip=true
```

Depois, executar os cenários de geração existentes com a mesma spec de entrada e comparar:

- estrutura de pastas do módulo gerado;
- contrato materializado;
- linha de comando do archetype.

Esperado: resultado igual ao de antes da fragmentação, ou melhora declarada.

Prova: FR-008, FR-021, SC-005, SC-007.

## 7. Escopo respeitado

- Cinco subpastas presentes, nenhuma pasta nova por núcleo (FR-014).
- Seis JSON de `04-templates-de-contrato/` inalterados (FR-017).
- Conteúdo normativo de A1 a A4 presente (FR-005).
