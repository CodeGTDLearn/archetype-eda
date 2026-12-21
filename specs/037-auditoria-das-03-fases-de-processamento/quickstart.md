# Quickstart: validar a auditoria dos selos e etapas do pré-processamento

**Feature**: `037-auditoria-das-03-fases-de-processamento`

Guia de validação. Cada passo prova um requisito da spec e referencia os contratos e o modelo de dados em vez de repetir detalhes. Rodar na raiz do projeto (PowerShell no Windows; os comandos equivalentes valem em Linux/macOS).

## Pré-requisitos

- Java 17 ou 21 e Maven disponíveis (o CI usa JDK 21 Zulu).
- Acesso a `src/main/resources/llm-maven-flags-inference/` e a `src/main/resources/META-INF/archetype_prompt_audit/`.
- Para o passo 6, o JAR do archetype instalado no repositório local.

## 1. Fonte intacta e cópia empacotada selada

1. Registrar o hash dos 54 arquivos-fonte antes do build:
   ```powershell
   $proc = "src/main/resources/llm-maven-flags-inference"
   Get-ChildItem $proc -Recurse -File | Sort-Object FullName | Get-FileHash -Algorithm SHA256
   ```
2. Rodar `mvn -B clean process-resources` e repetir o hash dos fontes: os valores devem ser iguais.
3. Conferir a cópia empacotada:
   ```powershell
   $packaged = "target/classes/llm-maven-flags-inference"
   Get-ChildItem $packaged -Recurse -File | Measure-Object   # 54 arquivos
   Get-ChildItem $packaged -Recurse -Filter *.md | ForEach-Object {
     Get-Content $_.FullName -Encoding UTF8 -Tail 1
   }
   ```
   Esperado: 48 Markdown, 6 JSON, 54 arquivos; cada Markdown termina em `<!-- EDA-PROMPT-SEAL: <8 hex> -->`; os 6 JSON são idênticos ao fonte e continuam válidos.
4. Conferir que o prompt de entrada empacotado tem o bloco de instrução antes do selo; os 54 arquivos-fonte não contêm `EDA-PROMPT-SEAL` nem o bloco.
- Prova: FR-001, FR-002, FR-021, FR-025; SC-001, SC-002; contrato `contracts/prompt-audit-manifest-contract.md` e `contracts/procedure-instruction-contract.md`.

## 2. Manifesto completo e fora da pasta do procedimento

```powershell
Get-Content "target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv" -Encoding UTF8
```

Conferir:
- 54 linhas `entry`, ordem 1 a 54, caminhos únicos;
- 43 `sempre` (ordem 1 a 43), 6 `condicional` (44 a 49), 5 `sob-demanda` (50 a 54);
- `condition` vazia nos 43 obrigatórios e preenchida nos 11 não obrigatórios;
- 54 selos únicos de 8 hex;
- o manifesto está em `META-INF/archetype_prompt_audit/`, não em `llm-maven-flags-inference/`.
- Prova: FR-003, FR-004, FR-005; SC-004; contrato `contracts/prompt-audit-manifest-contract.md`.

## 3. Verificador: cenário completo e falhas

Extrair o verificador e o manifesto para uma pasta temporária (ou usar os caminhos de `target/classes`) e executar com um registro de teste na pasta fixa `~/.eda-archetype/prompt-audit/last-run.txt`:

```powershell
java target/classes/META-INF/archetype_prompt_audit/PromptAuditVerifier.java `
  --manifest target/classes/META-INF/archetype_prompt_audit/prompt-audit-manifest.tsv `
  --record "$HOME/.eda-archetype/prompt-audit/last-run.txt"
```

Cenários mínimos a validar (detalhes em `contracts/verifier-contract.md` e `contracts/record-and-switch-contract.md`):

| Cenário | Registro | Saída esperada |
|---|---|---|
| Completo | 43 linhas `lido` na ordem + processamento + pós | código 0, tabela com 43/43 e `RESULTADO: BATE` |
| Sem selo obrigatório | uma linha `lido` faltando ou `sem_selo` | código 1, `NAO BATE`, linha `DECISAO_NECESSARIA: falta selo obrigatorio ...` |
| Fora de ordem | duas linhas obrigatórias trocadas | código 1, status `fora_de_ordem`, `NAO BATE` |
| Selo inválido | selo diferente do manifesto | código 1, status `invalido`, `NAO BATE` |
| Condicional não acionado | linha `status=nao_aplicavel` | não conta falta; continua `BATE` se os 43 obrigatórios estiverem válidos |
| Acionado sem selo | linha `status=sem_selo` em condicional | conta falta, código 1, `NAO BATE` |

- A tabela única deve ter as colunas `Etapa`, `Caminho`, `Selo`, `Status`, `Recebidos/Esperados` e `Resultado`.
- O comando Maven exibido deve mostrar `-Dnome=***` no lugar de `-Dnome=valor`.
- Prova: FR-009, FR-010, FR-011, FR-012, FR-013, FR-014, FR-015, FR-017; SC-005, SC-006, SC-007, SC-013.

## 4. Switch, registro e três etapas

1. Conferir a instrução injetada: switch `relatorio_etapas` (padrão desligado), caminho `~/.eda-archetype/prompt-audit/last-run.txt`, uma linha por prompt no momento da leitura, primeira escrita trunca o ciclo anterior, linhas `processing`, `post` e `decision`, pergunta ao usuário quando falta selo obrigatório, log do pós-processamento e limite da prova.
2. Executar um ciclo com o switch desligado: o fluxo atual não muda.
3. Executar um ciclo com o switch ligado: conferir a tabela com linhas de pré-processamento, processamento (comando mascarado e código de saída) e pós-processamento (log); conferir que `show_archetype_post_generate_log=true` foi usado e que o catálogo Maven continua com 29 flags.
4. Simular falta obrigatória e responder `continuar`: conferir linha `decision` no registro, decisão exibida na tabela e resultado mantido em `NAO BATE`.
- Prova: FR-006, FR-007, FR-008, FR-014, FR-015, FR-016, FR-017, FR-018; SC-003, SC-009, SC-012, SC-013; contratos `contracts/record-and-switch-contract.md` e `contracts/procedure-instruction-contract.md`.

## 5. Suítes, compatibilidade e JAR instalado

```powershell
mvn -B clean test
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B clean integration-test
mvn -B test "-Deda.verify.installed.jar=true"
```

Esperado:
- 100% das suítes atuais e novas verdes (`PromptAuditStamperContractTest`, `PromptAuditVerifierTest`, `PromptAuditProcedureContractTest`, `PromptAuditSwitchContractTest`);
- 54 arquivos (48 Markdown, 6 JSON), 43 documentos e 29 flags preservados;
- JAR instalado contém os 48 Markdown selados e o manifesto em `META-INF/archetype_prompt_audit/`;
- `target/` e `graphify-out/` fora do trajeto de alteração.
- Prova: FR-019, FR-020, FR-021, FR-022, FR-023, FR-024; SC-002, SC-008, SC-010, SC-011; contrato `contracts/verifier-contract.md` e `contracts/procedure-instruction-contract.md`.

## 6. Limite da prova e independência de harness

- Conferir que o relatório e a instrução declaram: a auditoria prova que cada prompt foi aberto até o fim e percorrido; não prova que o modelo de linguagem pensou em cada regra.
- Conferir que o fluxo não depende de log de ferramenta do harness e que o mesmo procedimento é demonstrável em OpenCode e Spec Kit com instrução e script.
- Prova: FR-019, FR-020; SC-008, SC-011.
