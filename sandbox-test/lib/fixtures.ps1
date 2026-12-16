Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'

function New-ContractFile {
    param([string]$Path, [string]$EntityName, [string]$Package)

    $payload = [ordered]@{
        entityName = $EntityName
        package    = $Package
        attributes = @(@{ name = 'nome'; value = 'Maria' })
    } | ConvertTo-Json -Depth 6

    New-Item -ItemType Directory -Force -Path (Split-Path -Parent $Path) | Out-Null
    Set-Content -LiteralPath $Path -Value $payload -Encoding UTF8
    return $Path
}

function New-MinimalPom {
    param(
        [string]$Path,
        [switch]$NoMarker,
        [switch]$NoCoordinates,
        [switch]$NoDeps
    )

    $coordinates = if ($NoCoordinates) {
        ''
    } else {
        "  <groupId>archetype.it</groupId>`n  <artifactId>parent-project</artifactId>`n  <version>1.0.0</version>"
    }
    $marker = if ($NoMarker) {
        ''
    } else {
        "  <properties>`n    <edaModuleType>domain-root</edaModuleType>`n  </properties>"
    }
    $deps = if ($NoDeps) {
        ''
    } else {
        "  <dependencies>`n    <dependency><groupId>org.springframework.boot</groupId><artifactId>spring-boot-starter-test</artifactId><scope>test</scope></dependency>`n    <dependency><groupId>com.h2database</groupId><artifactId>h2</artifactId><scope>test</scope></dependency>`n  </dependencies>"
    }

    $xml = "<project xmlns=`"http://maven.apache.org/POM/4.0.0`">`n  <modelVersion>4.0.0</modelVersion>`n$coordinates`n$marker`n$deps`n</project>`n"
    New-Item -ItemType Directory -Force -Path (Split-Path -Parent $Path) | Out-Null
    Set-Content -LiteralPath $Path -Value $xml -Encoding UTF8
}

function New-Parent {
    param(
        $Run,
        [string]$CaseDir,
        [string]$GroupId,
        [string]$Package,
        [string]$ArtifactId = 'parent-app',
        [string]$EntityName = 'Parent',
        [string]$EntityPackageName = 'parent',
        [int]$ConfigFileFormat = 1,
        [string]$TestFlag = 'true',
        [string]$OutputRoot = ''
    )

    if (-not $OutputRoot) { $OutputRoot = Join-Path $CaseDir 'out' }
    New-Item -ItemType Directory -Force -Path $OutputRoot | Out-Null

    $properties = @{
        groupId                    = $GroupId
        artifactId                 = $ArtifactId
        version                    = '1.0.0-SNAPSHOT'
        package                    = $Package
        entity_name                = $EntityName
        entity_package_name        = $EntityPackageName
        moduleType                 = 'domain-root'
        enable_folder_src_test_java = $TestFlag
        config_file_format         = $ConfigFileFormat.ToString()
    }

    $result = Invoke-Generate -Run $Run -OutputDirectory $OutputRoot -Properties $properties -LogPrefix (Join-Path $CaseDir ('parent-' + $ArtifactId))
    $root = Join-Path $OutputRoot $ArtifactId

    [pscustomobject]@{
        Result    = $result
        Root      = $root
        Out       = $OutputRoot
        GroupId   = $GroupId
        Package   = $Package
        ArtifactId = $ArtifactId
    }
}

function New-Child {
    param(
        $Run,
        [string]$CaseDir,
        [string]$OutputDirectory,
        [string]$GroupId,
        [string]$Package,
        [string]$ArtifactId = 'archetype-sandbox-child',
        [string]$EntityName = 'Child',
        [string]$EntityPackageName = 'child',
        [string]$ContractPath = '',
        [int]$ConfigFileFormat = 1,
        [string]$TestFlag = 'true',
        [string]$ShowLog = 'true',
        [string]$LogSuffix = ''
    )

    New-Item -ItemType Directory -Force -Path $OutputDirectory | Out-Null

    $properties = @{
        groupId                    = $GroupId
        artifactId                 = $ArtifactId
        version                    = '1.0.0-SNAPSHOT'
        package                    = $Package
        entity_name                = $EntityName
        entity_package_name        = $EntityPackageName
        moduleType                 = 'domain-child'
        enable_folder_src_test_java = $TestFlag
        config_file_format         = $ConfigFileFormat.ToString()
        show_archetype_post_generate_log = $ShowLog
    }
    if ($ContractPath) {
        $properties['entity_contract_file_path'] = ($ContractPath -replace '\\', '/')
    }

    $suffix = if ($LogSuffix) { '-' + $LogSuffix } else { '-' + $EntityPackageName }
    $result = Invoke-Generate -Run $Run -OutputDirectory $OutputDirectory -Properties $properties -LogPrefix (Join-Path $CaseDir ('child-' + $ArtifactId + $suffix))
    $root = Join-Path $OutputDirectory $ArtifactId

    [pscustomobject]@{
        Result     = $result
        Root       = $root
        Out        = $OutputDirectory
        ArtifactId = $ArtifactId
        Domain     = $EntityPackageName
    }
}

function New-Root {
    param(
        $Run,
        [string]$CaseDir,
        [string]$GroupId,
        [string]$Package,
        [string]$ArtifactId,
        [string]$EntityName = 'Root',
        [string]$EntityPackageName = 'root',
        [string]$ModuleType = '',
        [string]$TestFlag = 'true',
        [int]$ConfigFileFormat = 1,
        [string]$OutputRoot = ''
    )

    if (-not $OutputRoot) { $OutputRoot = Join-Path $CaseDir 'out' }
    New-Item -ItemType Directory -Force -Path $OutputRoot | Out-Null

    $properties = @{
        groupId                    = $GroupId
        artifactId                 = $ArtifactId
        version                    = '1.0.0-SNAPSHOT'
        package                    = $Package
        entity_name                = $EntityName
        entity_package_name        = $EntityPackageName
        enable_folder_src_test_java = $TestFlag
        config_file_format         = $ConfigFileFormat.ToString()
    }
    if ($ModuleType) { $properties['moduleType'] = $ModuleType }

    $result = Invoke-Generate -Run $Run -OutputDirectory $OutputRoot -Properties $properties -LogPrefix (Join-Path $CaseDir ('root-' + $ArtifactId))
    $root = Join-Path $OutputRoot $ArtifactId

    [pscustomobject]@{
        Result     = $result
        Root       = $root
        Out        = $OutputRoot
        ArtifactId = $ArtifactId
    }
}

function New-SandboxTree {
    param(
        [string]$Path,
        [string]$Package,
        [string]$Domain,
        [string]$ContractPath = ''
    )

    $domainDir = Join-Path $Path ('src/main/java/' + ($Package -replace '\.', '/') + '/' + $Domain)
    $testJava = Join-Path $Path ('src/test/java/' + ($Package -replace '\.', '/') + '/' + $Domain)
    $testResources = Join-Path $Path 'src/test/resources'
    New-Item -ItemType Directory -Force -Path $domainDir, $testJava, $testResources | Out-Null

    Set-Content -LiteralPath (Join-Path $domainDir (($Domain.Substring(0,1).ToUpper() + $Domain.Substring(1)) + '.java')) -Value "package $Package.$Domain;`npublic class $($Domain.Substring(0,1).ToUpper() + $Domain.Substring(1)) {}" -Encoding UTF8
    Set-Content -LiteralPath (Join-Path $testJava 'SmokeTest.java') -Value "package $Package.$Domain;`nclass SmokeTest {}" -Encoding UTF8
    Set-Content -LiteralPath (Join-Path $testResources 'application-test.properties') -Value 'a=1' -Encoding UTF8

    if ($ContractPath) {
        $target = Join-Path $testResources ('contracts/' + $Domain + '/contract.json')
        New-Item -ItemType Directory -Force -Path (Split-Path -Parent $target) | Out-Null
        Copy-Item -LiteralPath $ContractPath -Destination $target -Force
    }
}

function New-ForeignLock {
    param([string]$ParentRoot)
    Set-Content -LiteralPath (Join-Path $ParentRoot '.archetype-domain-child.lock') -Value "owner=other-execution`ncreatedAt=now" -Encoding UTF8
}

function New-OrphanJournal {
    param([string]$ParentRoot)
    Set-Content -LiteralPath (Join-Path $ParentRoot '.archetype-domain-child.journal') -Value "state=open`nowner=previous-execution`nfile=x" -Encoding UTF8
}

function New-ExistingTargetFile {
    param([string]$ParentRoot, [string]$Package, [string]$Domain)
    $path = Join-Path $ParentRoot ('src/test/java/' + $Domain + '/contract/ContractJson.java')
    New-Item -ItemType Directory -Force -Path (Split-Path -Parent $path) | Out-Null
    Set-Content -LiteralPath $path -Value "package $Package.$Domain.contract;`nclass ContractJson {}" -Encoding UTF8
    return $path
}

function New-ExistingContract {
    param([string]$ParentRoot, [string]$Domain)
    $path = Join-Path $ParentRoot ('src/test/resources/contracts/' + $Domain + '/contract.json')
    New-Item -ItemType Directory -Force -Path (Split-Path -Parent $path) | Out-Null
    Set-Content -LiteralPath $path -Value '{"package":"existing","entity_name":"Existing"}' -Encoding UTF8
    return $path
}

function Get-CasePackage {
    param([string]$CaseId)
    return ('it.' + $CaseId.ToLower())
}

function Invoke-L2Case {
    param($Run, $Case, [string]$Composed)

    $fixture = Join-Path $Run.Cases ($Case.Id + '-l2')
    New-Item -ItemType Directory -Force -Path $fixture | Out-Null
    $script = Join-Path $PSScriptRoot '..\L2\Run-ComposedCase.groovy'
    & groovy $script -Case $Case.Id -Composed $Composed -Fixture $fixture -TempRoot $Run.Root 2>&1 | Set-Content -LiteralPath (Join-Path $fixture 'l2.stdout.log') -Encoding UTF8
    return [pscustomobject]@{ ExitCode = $LASTEXITCODE; Log = (Get-Content -LiteralPath (Join-Path $fixture 'l2.stdout.log') -Raw -ErrorAction SilentlyContinue) }
}

function Invoke-Flow {
    param($Run, $Case, [string]$Variant = '')

    $caseDirName = if ($Variant) { $Case.Id + '-' + $Variant } else { $Case.Id }
    $caseDir = Join-Path $Run.Cases $caseDirName
    New-Item -ItemType Directory -Force -Path $caseDir | Out-Null
    $pkg = Get-CasePackage $Case.Id
    $result = [ordered]@{
        CaseDir       = $caseDir
        Parent        = $null
        Parent2       = $null
        Main          = $null
        Second        = $null
        Root          = $null
        Existing      = $null
        PomHashBefore = ''
        Out           = $null
    }

    $fixture = $Case.Fixture
    $flow = $Case.Flow

    switch ($fixture) {
        'F-C-DOC' {
            $parent = New-Parent -Run $Run -CaseDir $caseDir -GroupId $pkg -Package $pkg
            $result.Parent = $parent
            $result.PomHashBefore = Get-FileSha256 (Join-Path $parent.Root 'pom.xml')
            $contract = New-ContractFile -Path (Join-Path $caseDir 'contracts\child.json') -EntityName 'Child' -Package $pkg
            $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $pkg -Package $pkg -ArtifactId 'child-app' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 1 -ShowLog 'true'
            $result.Main = $child
        }
        'F-C-SBX' {
            $parent = New-Parent -Run $Run -CaseDir $caseDir -GroupId $pkg -Package $pkg
            $result.Parent = $parent
            $result.PomHashBefore = Get-FileSha256 (Join-Path $parent.Root 'pom.xml')
            $contract = New-ContractFile -Path (Join-Path $caseDir 'contracts\child.json') -EntityName 'Child' -Package $pkg
            $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $pkg -Package $pkg -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 1 -ShowLog 'true'
            $result.Main = $child
        }
        'F-C-SBX-F2' {
            $parent = New-Parent -Run $Run -CaseDir $caseDir -GroupId $pkg -Package $pkg
            $result.Parent = $parent
            $result.PomHashBefore = Get-FileSha256 (Join-Path $parent.Root 'pom.xml')
            $contract = New-ContractFile -Path (Join-Path $caseDir 'contracts\child.json') -EntityName 'Child' -Package $pkg
            $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $pkg -Package $pkg -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 2 -ShowLog 'true'
            $result.Main = $child
        }
        'F-NO-PARENT' {
            $out = Join-Path $caseDir 'out'
            $contract = New-ContractFile -Path (Join-Path $caseDir 'contracts\child.json') -EntityName 'Child' -Package $pkg
            $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory $out -GroupId $pkg -Package $pkg -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 1 -ShowLog 'true'
            $result.Main = $child
        }
        'F-MIN-NOMARK' {
            $plain = Join-Path $caseDir 'plain'
            New-Item -ItemType Directory -Force -Path $plain | Out-Null
            New-MinimalPom -Path (Join-Path $plain 'pom.xml') -NoMarker
            $contract = New-ContractFile -Path (Join-Path $caseDir 'contracts\child.json') -EntityName 'Child' -Package $pkg
            $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $plain 'target') -GroupId $pkg -Package $pkg -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 1 -ShowLog 'true'
            $result.Main = $child
        }
        'F-MIN-NOCOORD' {
            $plain = Join-Path $caseDir 'plain'
            New-Item -ItemType Directory -Force -Path $plain | Out-Null
            New-MinimalPom -Path (Join-Path $plain 'pom.xml') -NoCoordinates
            $contract = New-ContractFile -Path (Join-Path $caseDir 'contracts\child.json') -EntityName 'Child' -Package $pkg
            $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $plain 'target') -GroupId $pkg -Package $pkg -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 1 -ShowLog 'true'
            $result.Main = $child
        }
        'F-MIN-NODEP' {
            $plain = Join-Path $caseDir 'plain'
            New-Item -ItemType Directory -Force -Path $plain | Out-Null
            New-MinimalPom -Path (Join-Path $plain 'pom.xml') -NoDeps
            $contract = New-ContractFile -Path (Join-Path $caseDir 'contracts\child.json') -EntityName 'Child' -Package $pkg
            $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $plain 'target') -GroupId $pkg -Package $pkg -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 1 -ShowLog 'true'
            $result.Main = $child
        }
        'F-C-UNDER-CHILD' {
            $parent = New-Parent -Run $Run -CaseDir $caseDir -GroupId $pkg -Package $pkg
            $result.Parent = $parent
            $contract = New-ContractFile -Path (Join-Path $caseDir 'contracts\child.json') -EntityName 'Child' -Package $pkg
            $doc = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $pkg -Package $pkg -ArtifactId 'child-app' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 1 -ShowLog 'true'
            $under = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $doc.Root 'target') -GroupId $pkg -Package $pkg -ArtifactId 'archetype-sandbox-under' -EntityName 'Under' -EntityPackageName 'under' -ContractPath $contract -ConfigFileFormat 2 -ShowLog 'true'
            $result.Main = $under
        }
        'F-ROOT-IN-CHILD' {
            $parent = New-Parent -Run $Run -CaseDir $caseDir -GroupId $pkg -Package $pkg
            $result.Parent = $parent
            $contract = New-ContractFile -Path (Join-Path $caseDir 'contracts\child.json') -EntityName 'Child' -Package $pkg
            $doc = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $pkg -Package $pkg -ArtifactId 'child-app' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 1 -ShowLog 'true'
            $root = New-Root -Run $Run -CaseDir $caseDir -GroupId $pkg -Package $pkg -ArtifactId 'nested-root' -EntityName 'Root' -EntityPackageName 'root' -ModuleType 'domain-root' -OutputRoot (Join-Path $doc.Root 'nested-root')
            $result.Main = $root
        }
        'F-ROOT-IN-ROOT' {
            $parent = New-Parent -Run $Run -CaseDir $caseDir -GroupId $pkg -Package $pkg
            $result.Parent = $parent
            $root = New-Root -Run $Run -CaseDir $caseDir -GroupId $pkg -Package $pkg -ArtifactId 'nested-root' -EntityName 'Root' -EntityPackageName 'root' -ModuleType 'domain-root' -OutputRoot (Join-Path $parent.Root 'nested-root')
            $result.Main = $root
        }
        'F-ROOT-OUT' {
            $moduleType = if ($flow -eq 'RESERVED') { 'maven-root' } else { '' }
            $artifactId = if ($flow -eq 'RESERVED') { 'reserved-root' } else { 'default-root' }
            $root = New-Root -Run $Run -CaseDir $caseDir -GroupId $pkg -Package $pkg -ArtifactId $artifactId -EntityName 'Root' -EntityPackageName 'root' -ModuleType $moduleType
            $result.Main = $root
        }
        'F-PARENT' {
            $groupId = $pkg
            $package = $pkg
            $parent = New-Parent -Run $Run -CaseDir $caseDir -GroupId $groupId -Package $package
            $result.Parent = $parent
            $result.PomHashBefore = Get-FileSha256 (Join-Path $parent.Root 'pom.xml')
            $contract = New-ContractFile -Path (Join-Path $caseDir 'contracts\child.json') -EntityName 'Child' -Package $package

            switch ($flow) {
                'SBX' {
                    $outside = Join-Path $caseDir 'outside'
                    $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory $outside -GroupId $groupId -Package $package -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 1 -ShowLog 'true'
                    $result.Main = $child
                }
                'SBX (outside)' {
                    $outside = Join-Path $caseDir 'outside'
                    $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory $outside -GroupId $groupId -Package $package -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 1 -ShowLog 'true'
                    $result.Main = $child
                }
                'SBX+F2 (test=false)' {
                    $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $groupId -Package $package -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 2 -TestFlag 'false' -ShowLog 'true'
                    $result.Main = $child
                }
                'SBX+F2' {
                    $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $groupId -Package $package -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 2 -ShowLog 'true'
                    $result.Main = $child
                }
                'MIXED' {
                    $first = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $groupId -Package $package -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 2 -ShowLog 'true'
                    $second = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $groupId -Package $package -ArtifactId 'child-app' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 1 -ShowLog 'true' -LogSuffix 'abort'
                    $result.Main = $first
                    $result.Second = $second
                }
                'REPORT' {
                    $parent2 = New-Parent -Run $Run -CaseDir $caseDir -GroupId $groupId -Package $package -OutputRoot (Join-Path $caseDir 'out2')
                    $contract2 = New-ContractFile -Path (Join-Path $caseDir 'contracts\child2.json') -EntityName 'Child' -Package $package
                    $hidden = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $groupId -Package $package -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 2 -ShowLog 'false' -LogSuffix 'hidden'
                    $visible = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent2.Root 'target') -GroupId $groupId -Package $package -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract2 -ConfigFileFormat 2 -ShowLog 'true' -LogSuffix 'visible'
                    $result.Parent2 = $parent2
                    $result.Main = $hidden
                    $result.Second = $visible
                }
                'SBX+F2 x2 same' {
                    $first = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $groupId -Package $package -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 2 -ShowLog 'true'
                    $second = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $groupId -Package $package -ArtifactId 'archetype-sandbox-child2' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 2 -ShowLog 'true' -LogSuffix 'second'
                    $result.Main = $first
                    $result.Second = $second
                }
                'SBX+F2 child1 + child2' {
                    $first = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $groupId -Package $package -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 2 -ShowLog 'true'
                    $contract2 = New-ContractFile -Path (Join-Path $caseDir 'contracts\child2.json') -EntityName 'Child2' -Package $package
                    $second = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $groupId -Package $package -ArtifactId 'archetype-sandbox-child2' -EntityName 'Child2' -EntityPackageName 'child2' -ContractPath $contract2 -ConfigFileFormat 2 -ShowLog 'true' -LogSuffix 'second'
                    $result.Main = $first
                    $result.Second = $second
                }
                'SBX+F2 no-contract + existing-contract' {
                    $first = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $groupId -Package $package -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath '' -ConfigFileFormat 2 -ShowLog 'true' -LogSuffix 'no-contract'
                    $existing = New-ExistingContract -ParentRoot $parent.Root -Domain 'child2'
                    $contract2 = New-ContractFile -Path (Join-Path $caseDir 'contracts\child2.json') -EntityName 'Child2' -Package $package
                    $second = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $groupId -Package $package -ArtifactId 'archetype-sandbox-child2' -EntityName 'Child2' -EntityPackageName 'child2' -ContractPath $contract2 -ConfigFileFormat 2 -ShowLog 'true' -LogSuffix 'existing-contract'
                    $result.Existing = $existing
                    $result.Main = $first
                    $result.Second = $second
                }
                default { throw "unsupported F-PARENT flow: $flow" }
            }
        }
        'F-PARENT-T17' {
            $groupId = 'it.t17'
            $package = 'it.t17.app'
            $parent = New-Parent -Run $Run -CaseDir $caseDir -GroupId $groupId -Package $package
            $result.Parent = $parent
            $result.PomHashBefore = Get-FileSha256 (Join-Path $parent.Root 'pom.xml')
            $contract = New-ContractFile -Path (Join-Path $caseDir 'contracts\child.json') -EntityName 'Child' -Package $package
            $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $groupId -Package $package -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 2 -ShowLog 'true'
            $result.Main = $child
        }
        'F-PARENT-EXISTING' {
            $parent = New-Parent -Run $Run -CaseDir $caseDir -GroupId $pkg -Package $pkg
            $result.Parent = $parent
            $result.PomHashBefore = Get-FileSha256 (Join-Path $parent.Root 'pom.xml')
            $result.Existing = New-ExistingTargetFile -ParentRoot $parent.Root -Package $pkg -Domain 'child'
            $contract = New-ContractFile -Path (Join-Path $caseDir 'contracts\child.json') -EntityName 'Child' -Package $pkg
            $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $pkg -Package $pkg -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 2 -ShowLog 'true'
            $result.Main = $child
        }
        'F-PARENT-FOREIGN-LOCK' {
            $parent = New-Parent -Run $Run -CaseDir $caseDir -GroupId $pkg -Package $pkg
            $result.Parent = $parent
            $result.PomHashBefore = Get-FileSha256 (Join-Path $parent.Root 'pom.xml')
            New-ForeignLock -ParentRoot $parent.Root
            $contract = New-ContractFile -Path (Join-Path $caseDir 'contracts\child.json') -EntityName 'Child' -Package $pkg
            $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $pkg -Package $pkg -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 2 -ShowLog 'true'
            $result.Main = $child
        }
        'F-PARENT-ORPHAN-JOURNAL' {
            $parent = New-Parent -Run $Run -CaseDir $caseDir -GroupId $pkg -Package $pkg
            $result.Parent = $parent
            $result.PomHashBefore = Get-FileSha256 (Join-Path $parent.Root 'pom.xml')
            New-OrphanJournal -ParentRoot $parent.Root
            $contract = New-ContractFile -Path (Join-Path $caseDir 'contracts\child.json') -EntityName 'Child' -Package $pkg
            $child = New-Child -Run $Run -CaseDir $caseDir -OutputDirectory (Join-Path $parent.Root 'target') -GroupId $pkg -Package $pkg -ArtifactId 'archetype-sandbox-child' -EntityName 'Child' -EntityPackageName 'child' -ContractPath $contract -ConfigFileFormat 2 -ShowLog 'true'
            $result.Main = $child
        }
        default { throw "unsupported fixture: $fixture" }
    }

    $result.Out = $caseDir
    return [pscustomobject]$result
}
