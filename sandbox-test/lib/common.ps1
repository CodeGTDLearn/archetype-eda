Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'

function New-RunRoot {
    param([string]$Root)

    if (-not $Root) {
        $Root = Join-Path ([IO.Path]::GetTempPath()) ('eda-domain-test\' + (Get-Date -Format 'yyyyMMdd-HHmmss'))
    }

    $Root = [IO.Path]::GetFullPath($Root)
    foreach ($dir in @($Root, (Join-Path $Root 'src'), (Join-Path $Root 'm2'), (Join-Path $Root 'evidence'), (Join-Path $Root 'cases'))) {
        New-Item -ItemType Directory -Force -Path $dir | Out-Null
    }

    [pscustomobject]@{
        Root     = $Root
        Src      = Join-Path $Root 'src'
        M2       = Join-Path $Root 'm2'
        Evidence = Join-Path $Root 'evidence'
        Cases    = Join-Path $Root 'cases'
    }
}

function Copy-ProjectToSandbox {
    param([string]$RepoRoot, [string]$Destination)

    New-Item -ItemType Directory -Force -Path $Destination | Out-Null
    foreach ($item in @('pom.xml', 'README.md', 'src', 'specs')) {
        $source = Join-Path $RepoRoot $item
        if (-not (Test-Path -LiteralPath $source)) { continue }
        if ((Get-Item -LiteralPath $source).PSIsContainer) {
            Copy-Item -LiteralPath $source -Destination $Destination -Recurse -Force
        } else {
            Copy-Item -LiteralPath $source -Destination $Destination -Force
        }
    }
}

function Invoke-Maven {
    param(
        [string]$WorkingDirectory,
        [string[]]$Arguments,
        [string]$M2,
        [string]$LogPrefix
    )

    $stdout = "$LogPrefix.stdout.log"
    $stderr = "$LogPrefix.stderr.log"
    $all = @('-q', '-B', "-Dmaven.repo.local=$M2") + $Arguments
    $command = 'mvn.cmd ' + ($all -join ' ')

    Push-Location $WorkingDirectory
    try {
        $out = & mvn.cmd @all 2> $stderr
        $code = $LASTEXITCODE
        ($out -join [Environment]::NewLine) | Set-Content -LiteralPath $stdout -Encoding UTF8
    } finally {
        Pop-Location
    }

    $err = ''
    if (Test-Path -LiteralPath $stderr) {
        $err = Get-Content -LiteralPath $stderr -Raw -Encoding UTF8
    }

    [pscustomobject]@{
        ExitCode = $code
        StdOut   = (($out -join [Environment]::NewLine))
        StdErr   = $err
        Command  = $command
    }
}

function Build-Archetype {
    param($Run)

    $src = $Run.Src
    $m2 = $Run.M2

    $process = Invoke-Maven -WorkingDirectory $src -M2 $m2 -Arguments @('process-resources') -LogPrefix (Join-Path $Run.Evidence 'build-process-resources')
    if ($process.ExitCode -ne 0) { throw "process-resources failed: $($process.StdErr)" }

    $jar = Invoke-Maven -WorkingDirectory $src -M2 $m2 -Arguments @('jar:jar') -LogPrefix (Join-Path $Run.Evidence 'build-jar')
    if ($jar.ExitCode -ne 0) { throw "jar:jar failed: $($jar.StdErr)" }

    $artifact = Join-Path $src 'target\eda-archetype-0.0.1-SNAPSHOT.jar'
    if (-not (Test-Path -LiteralPath $artifact)) { throw "JAR missing: $artifact" }

    $install = Invoke-Maven -WorkingDirectory $src -M2 $m2 -Arguments @('org.apache.maven.plugins:maven-install-plugin:3.1.1:install-file', "-Dfile=$artifact", '-DpomFile=pom.xml') -LogPrefix (Join-Path $Run.Evidence 'build-install')
    if ($install.ExitCode -ne 0) { throw "install-file failed: $($install.StdErr)" }

    $installed = Join-Path $m2 'com\eda-archetype\eda-archetype\0.0.1-SNAPSHOT\eda-archetype-0.0.1-SNAPSHOT.jar'
    if (-not (Test-Path -LiteralPath $installed)) { throw "installed JAR missing: $installed" }
    return $installed
}

function Invoke-Generate {
    param(
        $Run,
        [string]$OutputDirectory,
        [hashtable]$Properties,
        [string]$LogPrefix
    )

    $args = @(
        '--batch-mode',
        'org.apache.maven.plugins:maven-archetype-plugin:3.4.1:generate',
        '-DarchetypeGroupId=com.eda-archetype',
        '-DarchetypeArtifactId=eda-archetype',
        '-DarchetypeVersion=0.0.1-SNAPSHOT',
        "-DoutputDirectory=$OutputDirectory"
    )
    foreach ($key in $Properties.Keys) {
        $args += "-D$key=$($Properties[$key])"
    }

    Invoke-Maven -WorkingDirectory $Run.Root -M2 $Run.M2 -Arguments $args -LogPrefix $LogPrefix
}

function New-Evidence {
    param([string]$Root, [string]$CaseId)

    $dir = Join-Path $Root $CaseId
    New-Item -ItemType Directory -Force -Path $dir | Out-Null
    return $dir
}

function Get-Tree {
    param([string]$Path)

    if (-not (Test-Path -LiteralPath $Path)) { return @() }
    $base = (Resolve-Path -LiteralPath $Path).Path
    Get-ChildItem -LiteralPath $Path -Recurse -File |
        ForEach-Object { $_.FullName.Substring($base.Length).TrimStart('\') } |
        Sort-Object
}

function Get-FileSha256 {
    param([string]$Path)

    if (-not (Test-Path -LiteralPath $Path -PathType Leaf)) { return '' }
    return (Get-FileHash -LiteralPath $Path -Algorithm SHA256).Hash
}

function Get-RepoManifest {
    param([string]$RepoRoot)

    $lines = New-Object System.Collections.Generic.List[string]
    foreach ($item in @('pom.xml', 'README.md', 'src', 'specs')) {
        $path = Join-Path $RepoRoot $item
        if (-not (Test-Path -LiteralPath $path)) { continue }
        if ((Get-Item -LiteralPath $path).PSIsContainer) {
            Get-ChildItem -LiteralPath $path -Recurse -File | ForEach-Object {
                $rel = $_.FullName.Substring($RepoRoot.Length).TrimStart('\')
                $lines.Add((Get-FileSha256 $_.FullName) + '  ' + $rel)
            }
        } else {
            $lines.Add((Get-FileSha256 $path) + '  ' + $item)
        }
    }
    return ($lines | Sort-Object)
}

function Assert-Exit {
    param($Result, [int]$Expected, [string]$Label)
    if ($Result.ExitCode -ne $Expected) { throw "$Label expected exit $Expected, got $($Result.ExitCode)" }
}

function Assert-OutputContains {
    param($Result, [string]$Text, [string]$Label = 'output')
    $haystack = "$($Result.StdOut)`n$($Result.StdErr)"
    if (-not $haystack.Contains($Text)) { throw "$Label missing '$Text'" }
}

function Assert-File {
    param([string]$Path)
    if (-not (Test-Path -LiteralPath $Path -PathType Leaf)) { throw "file missing: $Path" }
}

function Assert-NoFile {
    param([string]$Path)
    if (Test-Path -LiteralPath $Path) { throw "file should not exist: $Path" }
}

function Assert-Dir {
    param([string]$Path)
    if (-not (Test-Path -LiteralPath $Path -PathType Container)) { throw "dir missing: $Path" }
}

function Assert-NoDir {
    param([string]$Path)
    if (Test-Path -LiteralPath $Path) { throw "dir should not exist: $Path" }
}

function Assert-Sha256Equal {
    param([string]$Left, [string]$Right)
    if ((Get-FileSha256 $Left) -ne (Get-FileSha256 $Right)) { throw "hash mismatch: $Left vs $Right" }
}

function Write-Result {
    param([string]$Path, [string]$CaseId, [string]$Status, [string]$Detail)
    "$CaseId|$Status|$Detail" | Add-Content -LiteralPath $Path -Encoding UTF8
}
