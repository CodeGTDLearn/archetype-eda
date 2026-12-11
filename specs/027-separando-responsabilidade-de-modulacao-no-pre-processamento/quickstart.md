# Quickstart — 027 Individualização da Modulação no Pré-Processamento

**Data**: 2026-12-11
**Fase**: 1 (design)
**Objetivo**: guia de validação. Não contém implementação.

---

## Pré-requisitos

- JDK 17+ e Maven 3.9.x.
- Repositório no branch `027-separando-responsabilidade-de-modulacao-no-pre-processamento`.
- Nenhuma variável de ambiente obrigatória.

---

## Cenário 1 — Inventário e ordem do procedimento

**O que prova**: as contagens publicadas e a posição da nova entrada.

```powershell
Get-ChildItem 'src\main\resources\llm-maven-flags-inference' -Recurse -File |
  Group-Object { $_.Directory.Name } | Select-Object Name, Count
```

**Esperado**:
- Total de 30 arquivos.
- 24 `.md` e 6 `.json`.
- Distribuição 2 / 8 / 10 / 6 / 4.
- A ordem global do mapa tem 20 entradas e o item 7 é o prompt de modulação.

---

## Cenário 2 — Contratos do procedimento e do README

**O que prova**: os testes anti-drift continuam verdes para a feature.

```powershell
mvn -B test "-Dtest=ProcedureContractTest,ReadmeConsistencyTest" -DfailIfNoTests=false
```

**Esperado**:
- `ProcedureContractTest` 1.14 conta 18 prompts.
- `ProcedureContractTest` 1.25 lê a distribuição 2 / 8 / 10 / 6 / 4.
- `ReadmeConsistencyTest` 2.3 lê 30 / 24 / 6 e 2.3.1 lê 2 / 8 / 10 / 6 / 4.
- Nenhum `FAIL` nesses dois arquivos.

---

## Cenário 3 — Base de testes sem piora

**O que prova**: nenhuma suíte nova falha.

```powershell
mvn -B test 2>&1 | Select-String -Pattern 'FAILED|BUILD' | Select-Object -First 40
```

**Esperado**:
- A lista de suítes que falham, comparada por nome com a linha de base, não ganha nenhuma suíte nova.
- As 9 suítes vermelhas pré-existentes podem continuar vermelhas.

---

## Cenário 4 — README publicado

**O que prova**: a documentação não promete números antigos.

```powershell
Select-String -Path README.md -Pattern '29 arquivos|23 Markdown|19 documentos|2 / 7 / 10 / 6 / 4'
```

**Esperado**:
- Nenhuma ocorrência nos 10 pontos afetados.
- O README publica 30 arquivos, 24 Markdown, 6 JSON, 20 documentos e 2/8/10/6/4.

---

## Cenário 5 — Cadeia de prompts coerente

**O que prova**: o novo prompt tem o contrato de cabeçalho e não duplica conteúdo.

```powershell
Get-Content 'src\main\resources\llm-maven-flags-inference\02-procedimento-do-agente\03-resolver-o-sistema-de-modulo-o-projeto-pai-o-destino-do-dominio-e-o-sandbox.md' -TotalCount 5
```

**Esperado**:
- As cinco primeiras linhas são `Sequência`, `Entradas`, `Entrega`, `Paradas` e `Referências normativas`.
- O arquivo entrega `modulo_resolvido`.
- O arquivo não contém `maven-archetype-plugin:3.4.1:generate` nem `### 1.2 Campos do POJO`.

---

## Cenário 6 — JAR instalado

**O que prova**: o procedimento empacotado leva os 30 arquivos.

```powershell
mvn -B install "-DskipTests"
mvn -B test "-Deda.verify.installed.jar=true"
```

**Esperado**:
- O sanity check do README encontra 30 arquivos de procedimento no JAR.
- Nenhuma referência a 29.

---

## Referências

- Contratos: [`contracts/prompt-modulacao.md`](./contracts/prompt-modulacao.md), [`contracts/mapa-procedimento.md`](./contracts/mapa-procedimento.md), [`contracts/readme-publicacao.md`](./contracts/readme-publicacao.md).
- Modelo: [`data-model.md`](./data-model.md).
- Decisões: [`research.md`](./research.md).