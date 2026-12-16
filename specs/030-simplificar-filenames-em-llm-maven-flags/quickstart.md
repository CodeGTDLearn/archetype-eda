# Quickstart: Nomes Curtos para as Quatro Referências Normativas do Procedimento Empacotado

## Pré-requisitos

- JDK 17 ou superior; o CI usa JDK 21.
- Maven 3.9.x.
- PowerShell no Windows, ou shell equivalente em Linux/macOS.
- Executar a partir da raiz do repositório.

## Baseline

```powershell
mvn clean test
```

Esperado: as suítes Groovy passam antes de qualquer edição. O baseline é o estado atual dos testes antes da mudança.

## Cenário 1 — Conferir os quatro nomes

```powershell
$proc = "src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento"
Get-ChildItem $proc -File | Select-Object Name, Length
```

Esperado: quatro arquivos com os nomes novos do contrato `contracts/rename-manifest.md`; nenhum dos quatro nomes antigos como nome de arquivo.

## Cenário 2 — Conferir o mapa

```powershell
$mapa = "src/main/resources/llm-maven-flags-inference/01-inicializacao/01-mapear-os-arquivos-do-procedimento-e-definir-a-ordem-obrigatoria-de-execucao.md"
Select-String -Path $mapa -Pattern "05-referencias-normativas-do-procedimento/0[1-4]-" | Select-Object LineNumber, Line
```

Esperado: 5 linhas afetadas com os nomes novos: 4 entradas do inventário nas posições 27 a 30 e a linha que cita A3 na regra de falha. O mapa mantém 30 entradas e a ordem global.

## Cenário 3 — Conferir a A2

```powershell
$a2 = "src/main/resources/llm-maven-flags-inference/05-referencias-normativas-do-procedimento/02-catalogo-de-paradas-obrigatorias.md"
(Select-String -Path $a2 -Pattern "Dicionário").Count
(Select-String -Path $a2 -Pattern "01-vocabulario-tecnico-das-paradas.md").Count
```

Esperado: 18 linhas de dicionário, todas apontando para o nome novo de A1; 18 códigos e 18 mensagens preservados.

## Cenário 4 — Conferir as referências cruzadas

```powershell
$old = "01-definir-o-vocabulario-controlado-das-mensagens-de-parada|02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens|03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento|04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca"
Get-ChildItem "src/main/resources/llm-maven-flags-inference" -Recurse -Filter *.md |
  Where-Object { $_.Name -notmatch "01-mapear" -and $_.FullName -notmatch "05-referencias-normativas-do-procedimento\\(02|03|04)-" } |
  Select-String -Pattern $old
```

Esperado: zero linhas com nomes antigos nos 20 arquivos do trajeto (incluindo A1). O mapa e A2 são conferidos nas fases 1 e 2.

## Cenário 5 — Conferir as três suítes

```powershell
$suites = @(
  "src/test/archetype-post-generate/BuildArtifactsTest.groovy",
  "src/test/archetype-post-generate/PathRenameContractTest.groovy",
  "src/test/archetype-post-generate/HardStopContractTest.groovy"
)
$suites | Select-String -Pattern "05-referencias-normativas-do-procedimento"
mvn clean test
```

Esperado: 12 linhas com nomes novos; zero nomes antigos em `src/test`; as três suítes passam.

## Cenário 6 — Conferir as specs históricas

```powershell
$specs = @(
  "specs/017-recompose-procedure-files",
  "specs/027-separando-responsabilidade-de-modulacao-no-pre-processamento"
)
$old = "01-definir-o-vocabulario-controlado-das-mensagens-de-parada|02-catalogar-as-paradas-obrigatorias-do-procedimento-e-suas-mensagens|03-declarar-os-arquivos-exigidos-para-a-integridade-do-procedimento|04-estabelecer-as-politicas-de-fontes-da-verdade-proibicoes-determinismo-e-seguranca"
Get-ChildItem $specs -Recurse -Filter *.md | Select-String -Pattern $old
```

Esperado: zero linhas com nomes antigos nos 9 arquivos; 28 linhas com os nomes novos (25 em 017 e 3 em 027). A tabela da `spec.md` e os arquivos `_gen` são registros da migração e ficam fora desta busca.

## Cenário 7 — Instalar e conferir o JAR

```powershell
mvn clean install -Darchetype.test.skip=true
$jar = Get-ChildItem "$env:USERPROFILE\.m2\repository\com\eda-archetype\eda-archetype" -Recurse -Filter *.jar |
  Sort-Object LastWriteTime -Descending | Select-Object -First 1
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [System.IO.Compression.ZipFile]::OpenRead($jar.FullName)
$zip.Entries | Where-Object { $_.FullName -like "*05-referencias-normativas-do-procedimento*" } |
  Select-Object -ExpandProperty FullName
$zip.Dispose()
```

Esperado: o JAR contém os quatro caminhos novos e nenhum dos quatro nomes antigos.

## Fora do gate

- Não executar `mvn clean integration-test`; as fixtures de integração não são critério de aceite desta feature.
- Não editar o README, os 6 JSON de `04-templates-de-contrato/`, `graphify-out/` ou `target/`.
- Não criar redirect, atalho ou cópia de compatibilidade.

## Problemas comuns

- **Colisão de nome**: pare a renomeação e reporte; nenhum arquivo pode ser sobrescrito.
- **Nome antigo em forma curta**: procure o caminho completo e o nome do arquivo; substitua o token exato.
- **JAR desatualizado**: reinstale com `mvn clean install -Darchetype.test.skip=true` antes de concluir.
- **Cópia antiga em `target/`**: rode `mvn clean test`; não edite `target/`.
- **Diferença de maiúsculas**: o sistema de arquivos pode ser insensível; use exatamente os nomes em minúsculas.

## Referências

- `specs/030-simplificar-filenames-em-llm-maven-flags/spec.md`
- `specs/030-simplificar-filenames-em-llm-maven-flags/contracts/rename-manifest.md`
- `specs/030-simplificar-filenames-em-llm-maven-flags/data-model.md`
- `specs/030-simplificar-filenames-em-llm-maven-flags/research.md`