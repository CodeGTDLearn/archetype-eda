param(
    [ValidateSet('Baseline', 'Intended', 'All')]
    [string]$Mode = 'Baseline',

    [ValidateSet('L1', 'L2', 'All')]
    [string]$Layer = 'All',

    [string[]]$Case,

    [switch]$Keep,
    [string]$MavenRepo,
    [switch]$NoBuild,
    [switch]$List,
    [string]$Root
)

Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'

. (Join-Path $PSScriptRoot 'lib\common.ps1')
. (Join-Path $PSScriptRoot 'lib\fixtures.ps1')
. (Join-Path $PSScriptRoot 'lib\matrix.ps1')

$repoRoot = Split-Path -Parent $PSScriptRoot
$matrix = Test-CaseMatrix

if ($List) {
    $matrix | Format-Table Id, Layer, Fixture, Flow, Baseline, Intended, Assert -AutoSize
    exit 0
}

$caseTokens = @()
if ($Case) {
    foreach ($entry in $Case) {
        $caseTokens += @($entry.Split(',') | ForEach-Object { $_.Trim() } | Where-Object { $_ })
    }
}

$selected = @($matrix)
if ($Layer -ne 'All') {
    $selected = @($selected | Where-Object { $_.Layer -eq $Layer })
}
if ($caseTokens.Count -gt 0) {
    $selected = @($selected | Where-Object { $caseTokens -contains $_.Id })
}
if ($selected.Count -eq 0) { throw 'no cases selected' }

$run = New-RunRoot -Root $Root
if ($MavenRepo) { $run.M2 = $MavenRepo }

$java = Get-Command java -ErrorAction SilentlyContinue
if (-not $java) { throw 'java not found' }
$previousPreference = $ErrorActionPreference
$ErrorActionPreference = 'Continue'
$javaVersion = (& java -version 2>&1 | Out-String)
$ErrorActionPreference = $previousPreference
if ($javaVersion -notmatch 'version "21') { throw "Java 21 required: $javaVersion" }

if (-not (Get-Command mvn.cmd -ErrorAction SilentlyContinue)) { throw 'mvn.cmd not found' }
if (-not (Get-Command groovy -ErrorAction SilentlyContinue)) { throw 'groovy not found' }

$tempRoot = [IO.Path]::GetFullPath([IO.Path]::GetTempPath())
$runRoot = [IO.Path]::GetFullPath($run.Root)
if (-not $runRoot.StartsWith($tempRoot, [StringComparison]::OrdinalIgnoreCase)) {
    throw "run root is not under %TEMP%: $runRoot"
}

$probe = Join-Path $run.Cases 'T02'
$current = Split-Path -Parent $probe
while ($current) {
    if (Test-Path -LiteralPath (Join-Path $current 'pom.xml')) { throw "pom.xml above T02: $current" }
    $next = Split-Path -Parent $current
    if ($next -eq $current) { break }
    $current = $next
}

Copy-ProjectToSandbox -RepoRoot $repoRoot -Destination $run.Src

$base = Invoke-Maven -WorkingDirectory $run.Src -M2 $run.M2 -Arguments @('test') -LogPrefix (Join-Path $run.Evidence 'base-test')
"ExitCode: $($base.ExitCode)`n`n$($base.StdOut)`n`n$($base.StdErr)" | Set-Content -LiteralPath (Join-Path $run.Evidence 'BASE-TEST.txt') -Encoding UTF8
$base | ConvertTo-Json -Depth 4 | Set-Content -LiteralPath (Join-Path $run.Evidence 'BASE-TEST.json') -Encoding UTF8

$repoBefore = Get-RepoManifest $repoRoot
$repoBefore | Set-Content -LiteralPath (Join-Path $run.Evidence 'REPO-BEFORE.sha256') -Encoding UTF8
$run | Add-Member -NotePropertyName RepoManifestBefore -NotePropertyValue $repoBefore

if (-not $NoBuild) {
    Build-Archetype -Run $run | Out-Null
}

function Get-MavenOutput {
    param($Result)
    return "$($Result.StdOut)`n$($Result.StdErr)"
}

function Assert-MavenCode {
    param($Result, [string]$Code)
    $text = Get-MavenOutput $Result
    if (-not $text.Contains('ERRO [') -or -not $text.Contains($Code)) {
        throw "expected $Code; output: $($text.Substring(0, [Math]::Min(500, $text.Length)))"
    }
}

function Assert-MavenOk {
    param($Result)
    $text = Get-MavenOutput $Result
    if ($Result.ExitCode -ne 0) {
        throw "expected exit 0, got $($Result.ExitCode); output: $($text.Substring(0, [Math]::Min(500, $text.Length)))"
    }
    if ($text.Contains('ERRO [')) { throw "unexpected ERRO: $($text.Substring(0, [Math]::Min(500, $text.Length)))" }
}

function Assert-MavenGuard {
    param($Result)
    $text = Get-MavenOutput $Result
    if ($Result.ExitCode -eq 0) { throw 'expected guard failure, got exit 0' }
    if (-not $text.Contains('ERRO [')) { throw "expected ERRO with MOD code; output: $($text.Substring(0, [Math]::Min(500, $text.Length)))" }
}

function Assert-ReportToken {
    param($Result, [string]$Token)
    $text = Get-MavenOutput $Result
    if (-not $text.Contains($Token)) { throw "report missing '$Token'" }
}

function Invoke-Assert {
    param($Run, $Case, $Flow, [string]$Expected, [string]$Variant, [string]$RepoRoot)

    $pkg = Get-CasePackage $Case.Id
    $packagePath = $pkg -replace '\.', '/'

    switch ($Case.Id) {
        'T01' {
            if ($Expected -eq 'OK') { Assert-MavenOk $Flow.Main.Result } else { Assert-MavenCode $Flow.Main.Result 'MOD-05' }
        }
        'T03' {
            if ($Expected -eq 'OK') { Assert-MavenOk $Flow.Main.Result } else { Assert-MavenCode $Flow.Main.Result 'MOD-05' }
        }
        'T02' { Assert-MavenCode $Flow.Main.Result 'MOD-01' }
        'T04' { Assert-MavenCode $Flow.Main.Result 'MOD-02' }
        'T05' { Assert-MavenCode $Flow.Main.Result 'MOD-02' }
        'T06' {
            if ($Expected -eq 'GUARD') { Assert-MavenGuard $Flow.Main.Result } else { Assert-MavenOk $Flow.Main.Result }
        }
        'T07' {
            if ($Expected -eq 'GUARD') { Assert-MavenGuard $Flow.Main.Result } else { Assert-MavenOk $Flow.Main.Result }
        }
        'T08' {
            Assert-MavenOk $Flow.Main.Result
            $pom = Join-Path $Flow.Main.Root 'pom.xml'
            Assert-File $pom
            if (-not (Get-Content -LiteralPath $pom -Raw -Encoding UTF8).Contains('<edaModuleType>domain-root</edaModuleType>')) {
                throw 'pom marker missing'
            }
        }
        'T09' { Assert-MavenCode $Flow.Main.Result 'MOD-10' }
        'T12' {
            Assert-MavenCode $Flow.Main.Result 'MOD-10'
            Assert-Dir $Flow.Main.Root
        }
        'T13' { Assert-MavenCode $Flow.Main.Result 'MOD-02' }
        'T14a' { Assert-MavenCode $Flow.Main.Result 'MOD-02' }
        'T14b' { Assert-MavenCode $Flow.Main.Result 'MOD-12' }
        'T15' { Assert-MavenCode $Flow.Main.Result 'MOD-12' }
        'T17' {
            Assert-MavenOk $Flow.Main.Result
            $domain = Join-Path $Flow.Parent.Root ('src/main/java/it/t17/child')
            Assert-Dir $domain
            $api = Join-Path $Flow.Parent.Root 'src/main/java/it/t17/app/parent/ApiStarter.java'
            Assert-File $api
            if (-not (Get-Content -LiteralPath $api -Raw -Encoding UTF8).Contains('scanBasePackages = "it.t17.app"')) {
                throw 'parent scan missing'
            }
        }
        'T19' { Assert-MavenCode $Flow.Main.Result 'MOD-01' }
        'T22' {
            Assert-MavenOk $Flow.Main.Result
            Assert-MavenCode $Flow.Second.Result 'MOD-05'
            Assert-NoDir $Flow.Main.Root
            Assert-Dir $Flow.Second.Root
        }
        'T23' {
            Assert-MavenOk $Flow.Main.Result
            Assert-MavenCode $Flow.Second.Result 'MOD-04'
        }
        'T24' { Assert-MavenCode $Flow.Main.Result 'MOD-06' }
        'T25' {
            if ($Expected -eq 'OK') { Assert-MavenOk $Flow.Second.Result } else { Assert-MavenCode $Flow.Second.Result 'MOD-06' }
        }
        'T26' {
            Assert-MavenCode $Flow.Main.Result 'MOD-12'
            Assert-MavenCode $Flow.Second.Result 'MOD-06'
        }
        'T27' {
            Assert-MavenOk $Flow.Main.Result
            $domain = Join-Path $Flow.Parent.Root ("src/main/java/$packagePath/child")
            Assert-Dir $domain
            Assert-NoFile (Join-Path $domain 'ApiStarter.java')
            Assert-NoFile (Join-Path $domain 'pom.xml')
            Assert-Dir (Join-Path $domain 'config')
            Assert-File (Join-Path $Flow.Parent.Root 'src/test/resources/application.properties')
        }
        'T28' {
            Assert-MavenOk $Flow.Main.Result
            $domain = Join-Path $Flow.Parent.Root ("src/main/java/$packagePath/child")
            $entity = Join-Path $domain 'Child.java'
            Assert-File $entity
            if (-not (Get-Content -LiteralPath $entity -Raw -Encoding UTF8).Contains("package $pkg.child;")) {
                throw 'entity package not rewritten'
            }
            $contract = Join-Path $Flow.Parent.Root 'src/test/resources/contracts/child/contract.json'
            Assert-File $contract
            $contractText = Get-Content -LiteralPath $contract -Raw -Encoding UTF8
            if (-not $contractText.Contains('"package":"' + $pkg + '.child"')) { throw 'contract package not rewritten' }
            if (-not $contractText.Contains('Maria')) { throw 'contract business value missing' }
        }
        'T31' {
            Assert-MavenCode $Flow.Main.Result 'MOD-07'
            Assert-File (Join-Path $Flow.Parent.Root '.archetype-domain-child.lock')
        }
        'T32' {
            Assert-MavenCode $Flow.Main.Result 'MOD-08'
            Assert-File (Join-Path $Flow.Parent.Root '.archetype-domain-child.journal')
        }
        'T33' {
            Assert-MavenCode $Flow.Main.Result 'MOD-06'
            Assert-NoDir (Join-Path $Flow.Parent.Root ("src/main/java/$packagePath/child"))
            Assert-NoFile (Join-Path $Flow.Parent.Root 'src/test/java/child/contract/ContractAttributes.java')
            Assert-File $Flow.Existing
            Assert-NoFile (Join-Path $Flow.Parent.Root '.archetype-domain-child.lock')
            Assert-NoFile (Join-Path $Flow.Parent.Root '.archetype-domain-child.journal')
            Assert-NoDir $Flow.Main.Root
        }
        'T36' {
            $hidden = Get-MavenOutput $Flow.Main.Result
            $visible = Get-MavenOutput $Flow.Second.Result
            if ($hidden.Contains('MODULE_REPORT')) { throw 'report should be hidden' }
            if (-not $visible.Contains('MODULE_REPORT')) { throw 'report should be visible' }
            if (-not $visible.Contains('moduleType=domain-child')) { throw 'report type missing' }
        }
        'T37' {
            Assert-MavenOk $Flow.Main.Result
            $after = Get-FileSha256 (Join-Path $Flow.Parent.Root 'pom.xml')
            if ($after -ne $Flow.PomHashBefore) { throw 'parent pom changed' }
        }
        'T38' {
            Assert-MavenOk $Flow.Main.Result
            $after = Get-RepoManifest $RepoRoot
            $before = $Run.RepoManifestBefore
            if (($after -join "`n") -ne ($before -join "`n")) { throw 'repo manifest changed' }
        }
        default { throw "no L1 assert for $($Case.Id)" }
    }
}

$variants = if ($Mode -eq 'All') { @('Baseline', 'Intended') } else { @($Mode) }
$results = New-Object System.Collections.Generic.List[object]

foreach ($variant in $variants) {
    foreach ($caseItem in $selected) {
        if ($caseItem.Layer -eq 'L2' -and -not (Test-Path -LiteralPath (Join-Path $PSScriptRoot 'L2\Run-ComposedCase.groovy'))) {
            $results.Add([pscustomobject]@{ Case = $caseItem.Id; Variant = $variant; Status = 'SKIP'; Detail = 'L2 harness not built' })
            continue
        }

        $caseDir = Join-Path $run.Cases ($caseItem.Id + '-' + $variant)
        New-Item -ItemType Directory -Force -Path $caseDir | Out-Null
        (Get-Tree $caseDir) | Set-Content -LiteralPath (Join-Path $caseDir 'tree-before.txt') -Encoding UTF8

        $expected = if ($variant -eq 'Intended') { $caseItem.Intended } else { $caseItem.Baseline }
        $status = 'PASS'
        $detail = ''

        try {
            if ($caseItem.Layer -eq 'L2') {
                $composed = Join-Path $run.Src 'target\classes\META-INF\archetype-post-generate.groovy'
                $l2 = Invoke-L2Case -Run $run -Case $caseItem -Composed $composed
                if ($l2.ExitCode -ne 0) { throw "L2 failed: $($l2.Log)" }
            } else {
                $flow = Invoke-Flow -Run $run -Case $caseItem -Variant $variant
                Invoke-Assert -Run $run -Case $caseItem -Flow $flow -Expected $expected -Variant $variant -RepoRoot $repoRoot
            }
        } catch {
            $status = 'FAIL'
            $detail = $_.Exception.Message
        }

        (Get-Tree $caseDir) | Set-Content -LiteralPath (Join-Path $caseDir 'tree-after.txt') -Encoding UTF8
        "Status: $status`nVariant: $variant`nExpected: $expected`nDetail: $detail" | Set-Content -LiteralPath (Join-Path $caseDir 'exit.txt') -Encoding UTF8
        $status | Set-Content -LiteralPath (Join-Path $caseDir 'asserts.txt') -Encoding UTF8
        $results.Add([pscustomobject]@{ Case = $caseItem.Id; Variant = $variant; Status = $status; Detail = $detail })
    }
}

$repoAfter = Get-RepoManifest $repoRoot
$repoAfter | Set-Content -LiteralPath (Join-Path $run.Evidence 'REPO-AFTER.sha256') -Encoding UTF8
$repoSame = (($repoBefore -join "`n") -eq ($repoAfter -join "`n"))

$results | Format-Table Case, Variant, Status, Detail -AutoSize

$resultLines = @('# Sandbox test results', '', "Mode: $Mode", "Layer: $Layer", '')
foreach ($result in $results) {
    $resultLines += "- $($result.Case) [$($result.Variant)]: $($result.Status) $($result.Detail)"
}
$resultLines | Set-Content -LiteralPath (Join-Path $run.Evidence "RESULTS-$Mode.md") -Encoding UTF8

$matrixLines = @('# Matrix', '', '| ID | Layer | Fixture | Flow | Baseline | Intended | Assert |', '|---|---|---|---|---|---|---|')
foreach ($matrixCase in $matrix) {
    $matrixLines += "| $($matrixCase.Id) | $($matrixCase.Layer) | $($matrixCase.Fixture) | $($matrixCase.Flow) | $($matrixCase.Baseline) | $($matrixCase.Intended) | $($matrixCase.Assert) |"
}
$matrixLines | Set-Content -LiteralPath (Join-Path $run.Evidence 'MATRIX.md') -Encoding UTF8

"Repo manifest equal: $repoSame" | Set-Content -LiteralPath (Join-Path $run.Evidence 'REPO-STATUS.txt') -Encoding UTF8

$failed = @($results | Where-Object { $_.Status -eq 'FAIL' })
$exitCode = if ($failed.Count -gt 0) { 1 } else { 0 }

if (-not $Keep) {
    Remove-Item -LiteralPath $run.Root -Recurse -Force -ErrorAction SilentlyContinue
}

exit $exitCode
