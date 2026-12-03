# Quickstart: Validação da Recomposição do Procedimento

**Feature**: `017-recompose-procedure-files`
**Spec**: [spec.md](./spec.md)
**Plan**: [plan.md](./plan.md)
**Data**: 2026-12-02

## Pré-requisitos

- JDK 17 ou superior instalado.
- Maven 3.9.x instalado; o projeto foi validado com 3.9.16.
- Terminal PowerShell na raiz do repositório.
- Working tree limpa antes de começar.
- Acesso ao arquivo `src/main/resources/llm-maven-flags-inference/`.

## Baseline antes da mudança

1. Registre o estado atual:

```powershell
(Get-ChildItem 'src\main\resources\llm-maven-flags-inference' -Recurse -File).Count
(Get-ChildItem 'src\main\resources\llm-maven-flags-inference' -Recurse -File -Filter *.md).Count
(Get-ChildItem 'src\main\resources\llm-maven-flags-inference' -Recurse -File -Filter *.json).Count
```

2. Registre os hashes dos 6 JSON:

```powershell
Get-ChildItem 'src\main\resources\llm-maven-flags-inference\04-templates-de-contrato' -Filter *.json |
  Get-FileHash -Algorithm SHA256 |
  Select-Object Path, Hash
```

3. Rode a linha de base dos testes:

```powershell
mvn -B clean test
```

O resultado esperado é o build verde com as 46 suítes atuais. Guarde a saída para comparar.

## Fase 1 — Referências normativas

1. Confira os quatro arquivos novos:

```powershell
Get-ChildItem 'src\main\resources\llm-maven-flags-inference\05-referencias-normativas-do-procedimento' -File
```

2. Confira os 20 termos em A1 e os 18 códigos e 18 mensagens em A2.
3. Confira que A2 referencia A1 nas mensagens.
4. Confira que A3 referencia o inventário do mapa e não repete os 29 caminhos.
5. Confira que A4 contém "mesma entrada → mesmas flags" e não repete as regras dos Gates.
6. Recalcule os hashes dos 6 JSON e compare com a linha de base.

**Esperado**: 4 arquivos novos, 0 alteração nos 6 JSON, 0 duplicação do inventário e dos Gates.

## Fase 2 — Cadeia executável

1. Confira os 19 Markdown novos:

```powershell
(Get-ChildItem 'src\main\resources\llm-maven-flags-inference\01-inicializacao' -File -Filter *.md).Count
(Get-ChildItem 'src\main\resources\llm-maven-flags-inference\02-procedimento-do-agente' -File -Filter *.md).Count
(Get-ChildItem 'src\main\resources\llm-maven-flags-inference\03-regras-de-formacao-do-contrato' -File -Filter *.md).Count
```

2. Confira os cinco campos nos 17 prompts:

```powershell
Get-ChildItem 'src\main\resources\llm-maven-flags-inference' -Recurse -File -Filter *.md |
  Where-Object { $_.DirectoryName -notmatch '05-referencias' } |
  Select-String -Pattern '^\*\*Sequência\*\*|^\*\*Entradas\*\*|^\*\*Entrega\*\*|^\*\*Paradas\*\*|^\*\*Referências normativas\*\*' |
  Group-Object Path |
  ForEach-Object { "$($_.Name): $($_.Count)" }
```

Cada prompt executável deve ter 5 campos. O mapa e o papel do agente não entram nessa contagem.

3. Confira o mapa com 29 entradas e a ordem global.
4. Procure o template `mvn ...:generate` e confirme que só aparece em `02/04`.
5. Procure classificação, formatos e precedência fora dos donos e confirme 0 ocorrências.

**Esperado**: 19 Markdown novos, 17 cabeçalhos completos, mapa com 29 entradas, 0 duplicação de dono.

## Fase 3 — Remoção dos antigos

1. Confira o total e a distribuição:

```powershell
$root='src\main\resources\llm-maven-flags-inference'
(Get-ChildItem $root -Recurse -File).Count
Get-ChildItem $root -Directory | ForEach-Object {
  "$($_.Name): $((Get-ChildItem $_.FullName -File).Count)"
}
```

2. Confira que os 13 nomes antigos não existem:

```powershell
$old = @(
  '00-entry-point.md',
  '01-mapa-dos-arquivos-e-ordem-de-leitura.md',
  '01-papel-e-restricoes-do-agente.md',
  '02-localizar-e-ler-o-archetype.md',
  '03-regras-obrigatorias-de-geracao.md',
  '04-fluxo-de-execucao-e-verificacao.md',
  '05-entregaveis-e-relatorios.md',
  '01-derivar-a-entidade-do-contrato.md',
  '02-resolver-tipos-e-enums.md',
  '03-derivar-flags-de-tipos-aninhados.md',
  '04-aplicar-precedencia-e-validacao.md',
  '05-materializar-e-emitir-o-contrato.md',
  '06-relatar-proveniencia.md'
)
Get-ChildItem $root -Recurse -File | Where-Object { $old -contains $_.Name }
```

3. Recalcule os hashes dos 6 JSON e compare com a linha de base.
4. Confirme que não há redirect, stub ou cópia de compatibilidade.

**Esperado**: 29 arquivos, 23 Markdown, 6 JSON, distribuição 2 / 7 / 10 / 6 / 4, 0 nomes antigos, 6 JSON idênticos.

## Fase 4 — Guardas automatizadas

1. Rode os quatro comandos, nesta ordem:

```powershell
mvn -B clean test
mvn -B clean install "-Darchetype.test.skip=true"
mvn -B clean integration-test
mvn -B test "-Deda.verify.installed.jar=true"
```

2. Confira que as 11 suítes mantêm os nomes e o registro no runner.
3. Confira a distribuição 2 / 7 / 10 / 6 / 4 nas suítes.
4. Rode a prova de falha deliberada em uma cópia temporária da árvore antiga e confirme que as guardas falham.
5. Confirme que o JAR opt-in contém 29 arquivos.

**Esperado**: quatro comandos verdes; guardas novas falham na árvore antiga e passam na nova; JAR com 29 arquivos.

## Fase 5 — Documentação pública

1. Confira as contagens no README:

```powershell
Select-String -Path 'README.md' -Pattern '29 arquivos|23 Markdown|2 / 7 / 10 / 6 / 4|05-referencias-normativas'
```

2. Confira a linha 211 da constitution:

```powershell
(Get-Content '_gen\speckit-gen-constitution.md')[210]
```

3. Meça a subseção `05` e confirme menos de 800 caracteres.
4. Procure os 13 nomes antigos no README e na constitution e confirme 0 referências operacionais.
5. Reexecute os quatro comandos de aceite.

**Esperado**: README e constitution publicam 29 arquivos e cinco subpastas; diagrama com 19 documentos; 0 referências antigas; comandos verdes.

## Problemas comuns

| Sintoma | Causa provável | Ação |
|---|---|---|
| Suíte falha com contagem 19 | `target/classes` ou JAR antigo | Rode `mvn -B clean test` e reinstale. |
| JAR opt-in não tem 29 arquivos | Instalação anterior à mudança | Rode `mvn -B clean install "-Darchetype.test.skip=true"` e repita. |
| Nome antigo encontrado | Remoção incompleta ou referência residual | Procure o nome na árvore, no README e nas suítes. |
| Número de linha não corresponde | O arquivo foi reescrito | Use nome e conteúdo como âncora, não a linha. |
| Guarda passa na árvore antiga | Asserção não dispara | Corrija a guarda e repita a prova de falha. |
| JSON com hash diferente | Conteúdo foi alterado | Restaure o JSON original; ele é invariante. |

## Critério de conclusão

A feature está concluída quando:

- 29 arquivos existem na distribuição 2 / 7 / 10 / 6 / 4.
- 17 prompts têm os cinco campos.
- O mapa tem 29 entradas e uma única ordem.
- Os 13 nomes antigos não existem.
- Os 6 JSON estão intactos.
- As 11 suítes passam nos quatro comandos.
- O JAR opt-in contém 29 arquivos.
- README e constitution publicam o novo contrato.
