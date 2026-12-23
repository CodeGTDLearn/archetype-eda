#!/usr/bin/env pwsh
# BUG-SNAPSHOT-V1
# Git extension: auto-commit-bug.ps1
# Automatically commit changes after a Spec Kit command completes.
# Checks per-command config keys in git-config.yml before committing.
#
# Usage: auto-commit-bug.ps1 <event_name> [generated_message]
#        auto-commit-bug.ps1 <event_name> -MessageFile <path>
#        auto-commit-bug.ps1 <event_name> -SynopsisFile <path>   (commit_style: snapshot)
#   e.g.: auto-commit-bug.ps1 after_specify
#   e.g.: auto-commit-bug.ps1 after_specify -MessageFile C:\temp\commit-msg.txt  (commit_style: conventional)
#   e.g.: auto-commit-bug.ps1 before_implement -SynopsisFile C:\temp\synopsis.txt (commit_style: snapshot)
#
# -MessageFile is the preferred way to supply an agent-generated commit
# message: it reads the message from a file instead of a shell argument,
# so message content (which may contain quotes, $(...), backticks, etc.)
# is never interpolated into a shell command line.
param(
    [Parameter(Position = 0, Mandatory = $true)]
    [string]$EventName,

    # Optional agent-generated commit message (used when commit_style: conventional is configured).
    # Prefer -MessageFile over passing the message directly as a shell argument.
    [Parameter(Position = 1, Mandatory = $false)]
    [string]$GeneratedMessage = "",

    [Parameter(Mandatory = $false)]
    [string]$MessageFile = "",

    # Optional agent-revised synopsis bullets (used when commit_style: snapshot is configured).
    # Read and deleted before `git add .`, same transport-only pattern as -MessageFile.
    [Parameter(Mandatory = $false)]
    [string]$SynopsisFile = "",

    # Optional agent-authored free-text title (used when commit_style: snapshot is configured).
    # One line; read and deleted before `git add .`, same transport-only pattern.
    [Parameter(Mandatory = $false)]
    [string]$TitleFile = "",

    # Optional agent-authored phase items (used when commit_style: snapshot is configured).
    # One item per line; read and deleted before `git add .`, same transport-only pattern.
    [Parameter(Mandatory = $false)]
    [string]$ItemsFile = ""
)
$ErrorActionPreference = 'Stop'

if ($MessageFile) {
    if (-not (Test-Path $MessageFile -PathType Leaf)) {
        Write-Warning "[specify] Error: message file '$MessageFile' not found"
        exit 1
    }
    $GeneratedMessage = (Get-Content -Path $MessageFile -Raw -Encoding UTF8)
    if ($null -ne $GeneratedMessage) {
        $GeneratedMessage = $GeneratedMessage.TrimEnd("`r", "`n")
    }
    # The message file is a transport-only artifact: its content is now
    # captured above, so remove it immediately. Otherwise, if it was written
    # inside the worktree, it would be picked up as an untracked change by
    # both the "any changes?" check below and by `git add .`, polluting the
    # commit or defeating the no-changes short-circuit even when nothing
    # else changed.
    Remove-Item -Path $MessageFile -Force -ErrorAction SilentlyContinue
}

# Snapshot mode: agent-revised synopsis bullets (transport-only artifact).
# Must be read and deleted BEFORE any `git add .` so the file itself is
# never staged into the snapshot it describes.
$synopsisLines = @()
if ($SynopsisFile) {
    if (-not (Test-Path $SynopsisFile -PathType Leaf)) {
        Write-Warning "[specify] Warning: synopsis file '$SynopsisFile' not found"
    } else {
        $rawSynopsis = (Get-Content -Path $SynopsisFile -Raw -Encoding UTF8)
        if ($rawSynopsis) {
            $synopsisLines = @($rawSynopsis -split "`r?`n" | ForEach-Object {
                ($_ -replace '^\s*-\s*', '').Trim()
            } | Where-Object { $_ })
        }
        Remove-Item -Path $SynopsisFile -Force -ErrorAction SilentlyContinue
    }
}

# Snapshot mode: agent-authored title text (transport-only artifact).
# Must be read and deleted BEFORE any `git add .` so the file itself is
# never staged into the snapshot it describes. The finally block guarantees
# the temporary file is removed even when reading fails.
$titleText = ""
if ($TitleFile) {
    try {
        if (-not (Test-Path $TitleFile -PathType Leaf)) {
            Write-Warning "[specify] Warning: title file '$TitleFile' not found"
        } else {
            $rawTitle = (Get-Content -Path $TitleFile -Raw -Encoding UTF8)
            if ($rawTitle) {
                $titleText = (($rawTitle -split "`r?`n" | Where-Object { $_.Trim() } | Select-Object -First 1) -replace '^\s*-\s*', '').Trim()
            }
        }
    } finally {
        Remove-Item -Path $TitleFile -Force -ErrorAction SilentlyContinue
    }
}

# Snapshot mode: agent-authored phase items (transport-only artifact).
# One item per line, emitted verbatim under the phase section. Must be read
# and deleted BEFORE any `git add .` so the file itself is never staged.
$itemLines = @()
if ($ItemsFile) {
    if (-not (Test-Path $ItemsFile -PathType Leaf)) {
        Write-Warning "[specify] Warning: items file '$ItemsFile' not found"
    } else {
        $rawItems = (Get-Content -Path $ItemsFile -Raw -Encoding UTF8)
        if ($rawItems) {
            $parsedItems = @($rawItems -split "`r?`n" | ForEach-Object {
                ($_ -replace '^\s*-\s*', '').TrimEnd()
            })
            $firstItem = 0
            while ($firstItem -lt $parsedItems.Count -and -not $parsedItems[$firstItem].Trim()) { $firstItem++ }
            $lastItem = $parsedItems.Count - 1
            while ($lastItem -ge $firstItem -and -not $parsedItems[$lastItem].Trim()) { $lastItem-- }
            if ($lastItem -ge $firstItem) { $itemLines = @($parsedItems[$firstItem..$lastItem]) }
        }
        Remove-Item -Path $ItemsFile -Force -ErrorAction SilentlyContinue
    }
}

function Find-ProjectRoot {
    param([string]$StartDir)
    $current = Resolve-Path $StartDir
    while ($true) {
        foreach ($marker in @('.specify', '.git')) {
            if (Test-Path (Join-Path $current $marker)) {
                return $current
            }
        }
        $parent = Split-Path $current -Parent
        if ($parent -eq $current) { return $null }
        $current = $parent
    }
}

$repoRoot = Find-ProjectRoot -StartDir $PSScriptRoot
if (-not $repoRoot) { $repoRoot = Get-Location }
Set-Location $repoRoot

# Check if git is available
if (-not (Get-Command git -ErrorAction SilentlyContinue)) {
    Write-Warning "[specify] Error: Git not found; auto-commit aborted"
    exit 1
}

# Temporarily relax ErrorActionPreference so git stderr warnings
# (e.g. CRLF notices on Windows) do not become terminating errors.
$savedEAP = $ErrorActionPreference
$ErrorActionPreference = 'Continue'
try {
    git rev-parse --is-inside-work-tree 2>$null | Out-Null
    $isRepo = $LASTEXITCODE -eq 0
} finally {
    $ErrorActionPreference = $savedEAP
}
if (-not $isRepo) {
    Write-Warning "[specify] Warning: Not a Git repository; skipped auto-commit"
    exit 0
}

# Read per-command config from git-config.yml
$configFile = Join-Path $repoRoot ".specify/extensions/git/git-config.yml"
$enabled = $false
$commitMsg = ""
$commitStyle = "fixed"
# Snapshot title prefix; overridden by snapshot_prefix in git-config.yml.
# Built from a code point so this script stays pure ASCII (PS 5.1 reads
# BOM-less scripts as ANSI and would corrupt a literal emoji).
$snapPrefix = [string][char]::ConvertFromUtf32(0x1F4F8)

if (Test-Path $configFile) {
    # Snapshot title prefix (top-level scalar key); own pass so the
    # commit_style loop below may break early.
    foreach ($line in Get-Content $configFile -Encoding UTF8) {
        if ($line -match '^snapshot_prefix:\s*(.+)$') {
            $pfxVal = $matches[1].Trim() -replace '^["'']', '' -replace '["'']$', ''
            if ($pfxVal) { $snapPrefix = $pfxVal }
            break
        }
    }

    # Top-level scalar key: commit_style (fixed | conventional | snapshot)
    foreach ($line in Get-Content $configFile -Encoding UTF8) {
        if ($line -match '^commit_style:\s*(.+)$') {
            $styleVal = (($matches[1] -replace '\s+#.*$', '').Trim()) -replace '^["'']' -replace '["'']$'
            if ($styleVal) {
                $styleVal = $styleVal.ToLower()
                if ($styleVal -eq 'fixed' -or $styleVal -eq 'conventional' -or $styleVal -eq 'snapshot') {
                    $commitStyle = $styleVal
                } else {
                    Write-Warning "[specify] Warning: unknown commit_style '$styleVal' in git-config.yml (expected 'fixed', 'conventional' or 'snapshot'); defaulting to 'fixed'"
                }
            }
            break
        }
    }

    # Parse YAML to find auto_commit section
    $inAutoCommit = $false
    $inEvent = $false
    $defaultEnabled = $false

    foreach ($line in Get-Content $configFile -Encoding UTF8) {
        # Detect auto_commit: section
        if ($line -match '^auto_commit:') {
            $inAutoCommit = $true
            $inEvent = $false
            continue
        }

        # Exit auto_commit section on next top-level key
        if ($inAutoCommit -and $line -match '^[a-z]') {
            break
        }

        if ($inAutoCommit) {
            # Check default key
            if ($line -match '^\s+default:\s*(.+)$') {
                $val = $matches[1].Trim().ToLower()
                if ($val -eq 'true') { $defaultEnabled = $true }
            }

            # Detect our event subsection
            if ($line -match "^\s+${EventName}:") {
                $inEvent = $true
                continue
            }

            # Inside our event subsection
            if ($inEvent) {
                # Exit on next sibling key (2-space indent, not 4+)
                if ($line -match '^\s{2}[a-z]' -and $line -notmatch '^\s{4}') {
                    $inEvent = $false
                    continue
                }
                if ($line -match '\s+enabled:\s*(.+)$') {
                    $val = $matches[1].Trim().ToLower()
                    if ($val -eq 'true') { $enabled = $true }
                    if ($val -eq 'false') { $enabled = $false }
                }
                if ($line -match '\s+message:\s*(.+)$') {
                    $commitMsg = $matches[1].Trim() -replace '^["'']' -replace '["'']$'
                }
            }
        }
    }

    # If event-specific key not found, use default
    if (-not $enabled -and $defaultEnabled) {
        $hasEventKey = Select-String -Path $configFile -Pattern "^\s*${EventName}:" -Quiet
        if (-not $hasEventKey) {
            $enabled = $true
        }
    }
} else {
    # No config file -- auto-commit disabled by default
    exit 0
}

$commitStyle = 'snapshot'

if (-not $enabled) {
    exit 0
}

# Check if there are changes to commit
# Relax ErrorActionPreference so CRLF warnings on stderr do not terminate.
$savedEAP = $ErrorActionPreference
$ErrorActionPreference = 'Continue'
try {
    git diff --quiet HEAD 2>$null; $d1 = $LASTEXITCODE
    git diff --cached --quiet 2>$null; $d2 = $LASTEXITCODE
    $untracked = git ls-files --others --exclude-standard 2>$null
} finally {
    $ErrorActionPreference = $savedEAP
}

if ($d1 -eq 0 -and $d2 -eq 0 -and -not $untracked) {
    Write-Host "[specify] No changes to commit after $EventName" -ForegroundColor DarkGray
    exit 0
}

# ---------------------------------------------------------------------------
# Snapshot mode (commit_style: snapshot)
#
# A rollback snapshot taken BEFORE the next command runs: it freezes the state
# left by the previous phase. The title classifies the frozen phase from the
# staged diff (never from hook order, since /analyze and /checklist may run
# in either order). The body carries the synopsis (inherited from the previous
# snapshot, or supplied via -SynopsisFile), a "Concluído" ledger for the frozen
# phase, the next command, and the staged --stat.
# ---------------------------------------------------------------------------
if ($commitStyle -eq 'snapshot') {

    function Test-StagedMatch {
        param([string[]]$Paths, [string]$Pattern)
        foreach ($p in $Paths) { if ($p -match $Pattern) { return $true } }
        return $false
    }

    # Read a " - **Name**: value" metadata field from a Markdown report.
    function Get-MarkdownField {
        param([string]$Path, [string]$Name)
        if (-not $Path -or -not (Test-Path -LiteralPath $Path)) { return '' }
        $pattern = '^\s*-\s*\*\*' + [regex]::Escape($Name) + '\*\*:\s*(.+)$'
        foreach ($l in (Get-Content -LiteralPath $Path -Encoding UTF8)) {
            if ($l -match $pattern) { return $matches[1].Trim() }
        }
        return ''
    }

    # Emoji kept out of the literal script text (non-BMP code points).
    $emBullet  = [char]::ConvertFromUtf32(0x1F4CB)   # clipboard
    $emCheck   = [char]0x2705                        # check mark
    $emPin     = [char]::ConvertFromUtf32(0x1F4CC)   # pushpin
    $emFolder  = [char]::ConvertFromUtf32(0x1F4C2)   # open folder
    $emDash    = [char]0x2014                        # em dash
    $emPoint   = [char]::ConvertFromUtf32(0x1F449)   # pointing hand
    $emArrow   = [string][char]0x27A1 + [string][char]0xFE0F  # emoji arrow
    $emLoop    = [char]::ConvertFromUtf32(0x1F502)   # clockwise arrows
    $emOptional = [char]::ConvertFromUtf32(0x1F44D)  # thumbs up
    $emMandatory = [char]::ConvertFromUtf32(0x1FAF5) # index pointing at viewer

    # Shorten a task/requirement text to a 2-3 word summary. Deterministic:
    # drops cited file paths and code ticks and leading modal verbs, cuts at
    # the first separator, then caps the result at 48 characters.
    function Compress-ItemText {
        param([string]$Text)
        $hadPath = $Text -match '`[^`]+`'
        $t = $Text -replace '`[^`]+`', ' '
        $t = $t -replace '`', ''
        $t = $t -replace '^(System|The system|O sistema)\s+(MUST|DEVE|deve)\s+', ''
        foreach ($sep in @(' - ', ': ', '. ', ' (')) {
            $i = $t.IndexOf($sep)
            if ($i -gt 0) { $t = $t.Substring(0, $i) }
        }
        $t = ($t -replace '\s+', ' ').Trim()
        if ($hadPath) {
            $t = ($t -creplace '\s+(em|no|na|de|do|da|para|com|in|at|to|from|using)$', '').Trim()
        }
        $t = $t.TrimEnd(',', ';', '.', ':')
        if ($t) { $t = $t.Substring(0, 1).ToUpperInvariant() + $t.Substring(1) }
        if ($t.Length -gt 48) {
            $t = $t.Substring(0, 48)
            $sp = $t.LastIndexOf(' ')
            if ($sp -gt 20) { $t = $t.Substring(0, $sp) }
            $t = $t.TrimEnd(',', ';', '.', ':') + [char]0x2026
        }
        if (-not $t) { return [char]0x2B1C }
        return $t
    }

    # Shorten a title subject to a character budget, cutting on a word boundary.
    function Limit-SubjectText {
        param([string]$Text, [int]$Max)
        $t = (($Text -replace '\s+', ' ').Trim())
        $t = ($t -replace '^["`]+|["`]+$', '').Trim()
        $t = $t.TrimEnd(',', ';', '.', ':')
        if ($t.Length -gt $Max) {
            $cut = $t.Substring(0, [Math]::Min($Max, $t.Length))
            $space = $cut.LastIndexOf(' ')
            if ($space -gt 20) {
                $cut = $cut.Substring(0, $space)
            } else {
                $cut = $t.Substring(0, [Math]::Max(1, $Max - 1))
            }
            $cut = ($cut -replace '(?i)\s+(de|da|do|das|dos|e|em|no|na|nos|nas|para|com|por)$', '').TrimEnd(',', ';', '.', ':')
            $t = $cut + [char]0x2026
        }
        if ($t) { $t = $t.Substring(0, 1).ToUpperInvariant() + $t.Substring(1) }
        return $t
    }

    # First Markdown H1 from a file, or empty when absent.
    function Get-ArtifactHeading {
        param([string]$Path)
        if (-not $Path -or -not (Test-Path -LiteralPath $Path)) { return '' }
        foreach ($l in (Get-Content -LiteralPath $Path -Encoding UTF8)) {
            if ($l -match '^#\s+(.+)$') { return $matches[1].Trim() }
        }
        return ''
    }

    function Get-BugFile {
        param([string]$Name)
        if (-not $bugDir) { return '' }
        return (Join-Path $bugDir $Name)
    }

    function Get-BugSlugName {
        if (-not $bugDir) { return '' }
        return (Split-Path -Leaf $bugDir)
    }

    # Descriptive subject for the frozen bug phase from the report H1.
    function Get-SnapshotSubject {
        param([string]$Phase)
        $raw = ''
        switch ($Phase) {
            'Bug Assess' { $raw = Get-ArtifactHeading (Get-BugFile 'assessment.md') }
            'Bug Fix'    { $raw = Get-ArtifactHeading (Get-BugFile 'fix.md') }
            'Bug Test'   { $raw = Get-ArtifactHeading (Get-BugFile 'test.md') }
            default      { $raw = Get-ArtifactHeading (Get-BugFile 'assessment.md') }
        }
        $raw = $raw -replace '^Bug Assessment:\s*', ''
        $raw = $raw -replace '^Bug Fix:\s*', ''
        $raw = $raw -replace '^Bug Verification:\s*', ''
        $raw = $raw -replace ('^\s*' + [regex]::Escape([string][char]0x2705) + '\s*'), ''
        $raw = (($raw -replace '\s+', ' ').Trim())
        if (-not $raw) { $raw = Get-BugSlugName }
        if (-not $raw) { $raw = 'Relatorio de bug' }
        return (Limit-SubjectText -Text $raw -Max 48)
    }

    # Flow lines: Bug Assess -> Bug Fix -> Bug Test -> PR/merge.
    function Get-FlowLines {
        param([string]$Phase, [string]$Mandatory, [string]$Optional)
        $flow = @('Bug Assess', 'Bug Fix', 'Bug Test', 'PR/merge')
        $mandatoryStep = ''
        switch ($Mandatory) {
            '/speckit.bug.fix'  { $mandatoryStep = 'Bug Fix' }
            '/speckit.bug.test' { $mandatoryStep = 'Bug Test' }
            'PR'                { $mandatoryStep = 'PR/merge' }
            'PR/merge'          { $mandatoryStep = 'PR/merge' }
        }
        $stop = 0
        switch ($Phase) {
            'Bug Assess' { $stop = 1 }
            'Bug Fix'    { $stop = 2 }
            'Bug Test'   { $stop = 3 }
            default      { $stop = 0 }
        }
        if ($mandatoryStep) {
            $index = [array]::IndexOf($flow, $mandatoryStep)
            if ($index -ge 0) { $stop = [Math]::Max($stop, $index) }
        }
        $lines = @()
        for ($i = 0; $i -le $stop; $i++) {
            $step = $flow[$i]
            $icon = $emArrow
            if ($i -eq 0) { $icon = $emLoop }
            elseif ($mandatoryStep -and $step -eq $mandatoryStep) { $icon = $emMandatory }
            $annotation = ''
            if ($mandatoryStep -and $step -eq $mandatoryStep) {
                if ($Mandatory -eq 'PR' -or $Mandatory -eq 'PR/merge') { $annotation = ' (Revisar/abrir PR)' }
                else { $annotation = " (Obrigatorio: $Mandatory)" }
            }
            $lines += (' ' * $i) + $icon + ' ' + $step + $annotation
        }
        return $lines
    }

    # First-snapshot synopsis derived from assessment.md.
    function Get-SynopsisFromAssessment {
        $result = @()
        $assessmentPath = Get-BugFile 'assessment.md'
        if (-not $assessmentPath -or -not (Test-Path -LiteralPath $assessmentPath)) { return $result }
        $heading = Get-ArtifactHeading $assessmentPath
        if ($heading) {
            $title = $heading -replace '^Bug Assessment:\s*', ''
            $title = (($title -replace '\s+', ' ').Trim())
            if ($title) { $result += (Limit-SubjectText -Text $title -Max 120) }
        }
        $verdict = Get-MarkdownField $assessmentPath 'Verdict'
        $severity = Get-MarkdownField $assessmentPath 'Severity'
        if ($verdict -or $severity) {
            $vs = @()
            if ($verdict) { $vs += "Veredito: $verdict" }
            if ($severity) { $vs += "Severidade: $severity" }
            $result += ($vs -join ' - ')
        }
        $lines = @(Get-Content -LiteralPath $assessmentPath -Encoding UTF8)
        $inSymptom = $false
        $symptom = ''
        foreach ($l in $lines) {
            if ($l -match '^##\s+(Symptom|Summary)\b') { $inSymptom = $true; continue }
            if ($inSymptom -and $l -match '^#{1,2}\s+') { break }
            if ($inSymptom) {
                $t = $l.Trim()
                if ($t -and -not $t.StartsWith('>') -and -not $t.StartsWith('|')) {
                    $symptom = (($symptom + ' ' + $t) -replace '\s+', ' ').Trim()
                    if ($symptom.Length -ge 120) { break }
                }
            }
        }
        if ($symptom) {
            if ($symptom.Length -gt 200) { $symptom = $symptom.Substring(0, 200).TrimEnd() + '...' }
            $result += $symptom
        }
        return $result
    }

    # --- stage everything so the diffs below are authoritative -------------
    $savedEAP = $ErrorActionPreference
    $ErrorActionPreference = 'Continue'
    try {
        $out = git add . 2>&1 | Out-String
        if ($LASTEXITCODE -ne 0) { throw "git add failed: $out" }
    } catch {
        Write-Warning "[specify] Error: $_"
        exit 1
    } finally {
        $ErrorActionPreference = $savedEAP
    }

    $staged = @(git diff --cached --name-only 2>$null | Where-Object { $_ -and $_.Trim() })
    if (-not $staged -or $staged.Count -eq 0) {
        Write-Host "[specify] No staged changes after $EventName" -ForegroundColor DarkGray
        exit 0
    }

    # --- bug directory resolved from the staged path .specify/bugs/<slug>/... ---
    $bugDir = $null
    $bugRel = ($staged | Where-Object { $_ -match '^\.specify/bugs/([^/]+)/' } | Select-Object -First 1)
    if ($bugRel -and $bugRel -match '^\.specify/bugs/([^/]+)/') {
        $candidate = Join-Path $repoRoot (".specify/bugs/" + $matches[1])
        if (Test-Path -LiteralPath $candidate -PathType Container) {
            $bugDir = (Resolve-Path -LiteralPath $candidate).Path
        }
    }
    if (-not $bugDir) {
        $bugsRoot = Join-Path $repoRoot '.specify/bugs'
        if (Test-Path -LiteralPath $bugsRoot -PathType Container) {
            $dirs = @(Get-ChildItem -LiteralPath $bugsRoot -Directory -ErrorAction SilentlyContinue)
            if ($dirs.Count -eq 1) {
                $bugDir = $dirs[0].FullName
            } elseif ($dirs.Count -gt 1) {
                $newest = $dirs | Sort-Object LastWriteTime -Descending | Select-Object -First 1
                if ($newest) { $bugDir = $newest.FullName }
            }
        }
    }
    $bugSlug = ''
    if ($bugDir) { $bugSlug = Split-Path -Leaf $bugDir }

    # --- frozen phase: hook event narrows the candidates, staged diff decides ---
    $phaseOrder = @('Bug Assess', 'Bug Fix', 'Bug Test')
    $phaseOfEvent = @{
        'bug_assess' = 'Bug Assess'
        'bug_fix'    = 'Bug Fix'
        'bug_test'   = 'Bug Test'
    }

    function Get-FrozenPhaseCandidates {
        param([string]$Name)
        if ($Name -match '^after_bug_(.+)$') {
            $phase = $phaseOfEvent["bug_" + $matches[1]]
            if ($phase) { return @($phase) }
            return @()
        }
        if ($Name -match '^before_bug_(.+)$') {
            $phase = $phaseOfEvent["bug_" + $matches[1]]
            if (-not $phase) { return @() }
            $index = [array]::IndexOf($phaseOrder, $phase)
            if ($index -le 0) { return @() }
            return @($phaseOrder[0..($index - 1)])
        }
        return @()
    }

    function Get-DetectedPhases {
        $detected = @()
        foreach ($p in $staged) {
            $rel = $p -replace '\\', '/'
            if ($bugSlug) {
                $prefix = '^\.specify/bugs/' + [regex]::Escape($bugSlug) + '/'
                if ($rel -notmatch $prefix) { continue }
            }
            if ($rel -match '/assessment\.md$') { $detected += 'Bug Assess' }
            elseif ($rel -match '/fix\.md$') { $detected += 'Bug Fix' }
            elseif ($rel -match '/test\.md$') { $detected += 'Bug Test' }
        }
        [array]::Reverse($detected)
        return $detected
    }

    $candidates = @(Get-FrozenPhaseCandidates $EventName)
    $detectedPhases = @(Get-DetectedPhases)
    $frozenPhase = 'Bug Assess'
    if ($EventName -match '^after_bug_' -and $candidates.Count -gt 0) {
        $frozenPhase = $candidates[0]
    } elseif ($candidates.Count -gt 0) {
        foreach ($phase in $detectedPhases) {
            if ($candidates -contains $phase) { $frozenPhase = $phase; break }
        }
    } elseif ($detectedPhases.Count -gt 0) {
        $frozenPhase = $detectedPhases[0]
    }

    # --- metadata read from the bug reports --------------------------------
    $assessmentPath = Get-BugFile 'assessment.md'
    $fixPath = Get-BugFile 'fix.md'
    $testPath = Get-BugFile 'test.md'
    $verdict = Get-MarkdownField $assessmentPath 'Verdict'
    $severity = Get-MarkdownField $assessmentPath 'Severity'
    $fixStatus = Get-MarkdownField $fixPath 'Status'
    $testResult = Get-MarkdownField $testPath 'Result'

    # --- per-phase title summary -------------------------------------------
    $summary = ''
    switch ($frozenPhase) {
        'Bug Assess' { $summary = 'assessment.md' }
        'Bug Fix'    { $summary = "$($staged.Count) arquivos" }
        'Bug Test'   {
            if ($testResult) { $summary = $testResult } else { $summary = 'test.md' }
        }
        default      { $summary = "$($staged.Count) arquivos" }
    }

    # --- phase items: agent-supplied, or derived from the bug artifacts ----
    $phaseItems = @()
    if ($itemLines.Count -gt 0) {
        $phaseItems = @($itemLines)
    } else {
        switch ($frozenPhase) {
            'Bug Assess' {
                if ($verdict) { $phaseItems += "$emCheck Verdict: $verdict" }
                if ($severity) { $phaseItems += "$emCheck Severity: $severity" }
                if ($phaseItems.Count -eq 0 -and (Test-Path -LiteralPath $assessmentPath)) {
                    $phaseItems += "$emCheck assessment.md"
                }
            }
            'Bug Fix' {
                $changes = @()
                if ($fixPath -and (Test-Path -LiteralPath $fixPath)) {
                    $inChanges = $false
                    foreach ($l in (Get-Content -LiteralPath $fixPath -Encoding UTF8)) {
                        if ($l -match '^##\s+Changes\b') { $inChanges = $true; continue }
                        if ($inChanges -and $l -match '^#{1,2}\s+') { break }
                        if ($inChanges -and $l -match '^\s*\|') {
                            $cells = @($l.Trim().Trim('|') -split '\|')
                            if ($cells.Count -ge 1) {
                                $first = $cells[0].Trim().Trim('`')
                                if ($first -and $first -notmatch '^-+$' -and $first -notmatch '^(File|Arquivo)$') {
                                    $change = ''
                                    if ($cells.Count -ge 2) { $change = $cells[1].Trim() }
                                    if ($change -and $change -notmatch '^-+$') { $changes += "$first ($change)" }
                                    else { $changes += $first }
                                }
                            }
                        }
                    }
                }
                if ($changes.Count -eq 0) {
                    $changes = @($staged | Where-Object { $_ -notmatch '^\.specify/bugs/' } | Sort-Object)
                }
                foreach ($c in $changes) { $phaseItems += "$emCheck $c" }
                if ($phaseItems.Count -eq 0) { $phaseItems += "$emCheck fix.md" }
            }
            'Bug Test' {
                $checks = @()
                if ($testPath -and (Test-Path -LiteralPath $testPath)) {
                    $inChecks = $false
                    foreach ($l in (Get-Content -LiteralPath $testPath -Encoding UTF8)) {
                        if ($l -match '^##\s+Checks Performed\b') { $inChecks = $true; continue }
                        if ($inChecks -and $l -match '^#{1,2}\s+') { break }
                        if ($inChecks -and $l -match '^\s*\|') {
                            $cells = @($l.Trim().Trim('|') -split '\|')
                            if ($cells.Count -ge 3) {
                                $name = $cells[0].Trim()
                                $res = $cells[2].Trim()
                                if ($name -and $name -notmatch '^-+$' -and $name -notmatch '^Check$') {
                                    if ($res -and $res -notmatch '^-+$') { $checks += "${name}: $res" } else { $checks += $name }
                                }
                            }
                        }
                    }
                }
                foreach ($c in $checks) { $phaseItems += "$emCheck $c" }
                if ($phaseItems.Count -eq 0) { $phaseItems += "$emCheck test.md" }
            }
        }
    }

    # >>> SNAPSHOT-TITLE-V2 >>>
    # Compose: <prefix> Bug <phase>: "<subject>"[ (<details>)]
    $defaultSubject = Get-SnapshotSubject -Phase $frozenPhase
    $details = $summary
    switch ($frozenPhase) {
        'Bug Assess' { $details = $summary }
        'Bug Fix'    { $details = $summary }
        'Bug Test'   { $details = $summary }
        default      { $details = $summary }
    }

    $subject = $defaultSubject
    if ($titleText) {
        $subject = $titleText.Substring(0, 1).ToUpperInvariant() + $titleText.Substring(1)
    }
    $subject = $subject.Replace('"', "'")

    $phaseShort = $frozenPhase -replace '^Bug\s+', ''
    $titleHead = "$snapPrefix Bug ${phaseShort}: "
    $suffix = ''
    if ($details) { $suffix = " ($details)" }
    $allowed = 72 - $titleHead.Length - 2 - $suffix.Length
    if ($allowed -lt 1) { $allowed = 1 }
    $subject = Limit-SubjectText -Text $subject -Max ([Math]::Min(48, $allowed))
    $title = "$titleHead`"$subject`"$suffix"
    # <<< SNAPSHOT-TITLE-V2 <<<

    # --- synopsis: assessment.md on the first snapshot, inherited afterwards ---
    $synopsis = @()
    if ($synopsisLines.Count -gt 0) {
        $synopsis = @($synopsisLines)
    } else {
        if ($frozenPhase -eq 'Bug Assess') {
            $synopsis = @(Get-SynopsisFromAssessment)
        }
        if ($synopsis.Count -eq 0) {
            $prevBody = @()
            $ErrorActionPreference = 'Continue'
            try { $prevBody = @(git log -1 --format=%B 2>$null) } finally { $ErrorActionPreference = $savedEAP }
            $inSynopsis = $false
            foreach ($l in $prevBody) {
                if ($l -match '^Sinopse:?\s*$') { $inSynopsis = $true; continue }
                if ($inSynopsis) {
                    if ($l -match '^(Entregas|Conclu)' -or ($l -notmatch '^\s*-\s' -and $l -match '\S')) { break }
                    if ($l -match '^\s*-\s*(.+)$') {
                        $synLine = $matches[1] -replace ('^' + [regex]::Escape($emBullet) + '\s*'), ''
                        if ($synLine.Trim()) { $synopsis += $synLine.Trim() }
                    }
                }
            }
        }
        if ($synopsis.Count -eq 0) { $synopsis = @(Get-SynopsisFromAssessment) }
    }
    # dedupe + cap at 6
    $synFinal = @()
    $seen = @{}
    foreach ($s in $synopsis) {
        $key = $s.ToLower()
        if (-not $seen.ContainsKey($key)) { $seen[$key] = $true; $synFinal += $s }
        if ($synFinal.Count -ge 6) { break }
    }

    # --- "Entregas Concluidas" ledger for the bug phases -------------------
    $doneLines = @()
    if ($bugDir) {
        if (Test-Path -LiteralPath $assessmentPath) {
            if ($verdict -or $severity) {
                $doneLines += "Bug Assess: $verdict / $severity"
            } else {
                $doneLines += 'Bug Assess: assessment.md'
            }
        }
        if (Test-Path -LiteralPath $fixPath) {
            if ($fixStatus) { $doneLines += "Bug Fix: $fixStatus" } else { $doneLines += 'Bug Fix: fix.md' }
        }
        if (Test-Path -LiteralPath $testPath) {
            if ($testResult) { $doneLines += "Bug Test: $testResult" } else { $doneLines += 'Bug Test: test.md' }
        }
    }
    $currentPrefix = "$frozenPhase" + ':'
    for ($i = 0; $i -lt $doneLines.Count; $i++) {
        if ($doneLines[$i].StartsWith($currentPrefix)) { $doneLines[$i] = "$($doneLines[$i]) (Current)" }
    }

    # --- next command, from the hook event name ----------------------------
    $nextMandatory = ''
    $nextOptional = ''
    $nextSpecial = @()
    switch ($EventName) {
        'after_bug_assess' { $nextMandatory = '/speckit.bug.fix' }
        'after_bug_fix'    { $nextMandatory = '/speckit.bug.test' }
        'after_bug_test'   { $nextMandatory = 'PR' }
        default {
            if ($EventName -match '^before_bug_(.+)$') { $nextMandatory = "/speckit.bug.$($matches[1])" }
        }
    }

    # --- assemble body -----------------------------------------------------
    $bodyParts = @()
    if ($synFinal.Count -gt 0) {
        $bodyParts += 'Sinopse:'
        foreach ($s in $synFinal) { $bodyParts += "$emBullet $s" }
        $bodyParts += ''
    }
    if ($phaseItems.Count -gt 0) {
        $sectionHeader = ''
        switch ($frozenPhase) {
            'Bug Assess' { $sectionHeader = 'Bug Assess:' }
            'Bug Fix'    { $sectionHeader = 'Bug Fix:' }
            'Bug Test'   { $sectionHeader = 'Bug Test:' }
        }
        if ($sectionHeader) {
            $bodyParts += $sectionHeader
            foreach ($it in $phaseItems) { $bodyParts += $it }
            $bodyParts += ''
        }
    }
    if ($doneLines.Count -gt 0) {
        $bodyParts += 'Entregas Concluidas:'
        foreach ($d in $doneLines) { $bodyParts += "$emPin $d" }
        $bodyParts += ''
    }
    if ($nextMandatory -or $nextOptional -or $nextSpecial.Count -gt 0) {
        $bodyParts += 'SpecKit Fluxo:'
        $bodyParts += Get-FlowLines $frozenPhase $nextMandatory $nextOptional
        foreach ($s in $nextSpecial) { $bodyParts += "$emPoint $s" }
        $bodyParts += ''
    }
    $stat = (git diff --cached --stat 2>$null | Out-String).Trim()
    if ($stat) {
        $bodyParts += 'Local:'
        foreach ($sl in ($stat -split "`r?`n")) {
            if ($sl.Trim()) { $bodyParts += "$emFolder $($sl.Trim())" }
        }
    }
    $body = (($bodyParts -join "`n")).TrimEnd()

    # --- commit the snapshot ------------------------------------------------
    # Pass the message through a file: the title now contains double quotes,
    # and Windows PowerShell 5.1 splits native arguments with embedded quotes.
    $msgFile = Join-Path ([IO.Path]::GetTempPath()) ("speckit-bug-snapshot-" + [guid]::NewGuid().ToString("N") + ".txt")
    [IO.File]::WriteAllText($msgFile, ($title + "`n`n" + $body), (New-Object System.Text.UTF8Encoding($false)))
    $ErrorActionPreference = 'Continue'
    try {
        $out = git commit -q -F $msgFile 2>&1 | Out-String
        if ($LASTEXITCODE -ne 0) { throw "git commit failed: $out" }
    } catch {
        Write-Warning "[specify] Error: $_"
        exit 1
    } finally {
        Remove-Item -LiteralPath $msgFile -Force -ErrorAction SilentlyContinue
        $ErrorActionPreference = $savedEAP
    }

    Write-Host "[OK] Bug snapshot committed ($frozenPhase): $title"
    exit 0
}

# In conventional mode, the commit message must be supplied by the agent
# (via the GeneratedMessage argument); never fall back to the fixed message.
if ($commitStyle -eq 'conventional') {
    if ($GeneratedMessage) {
        $commitMsg = $GeneratedMessage
    } else {
        Write-Warning "[specify] Error: commit_style is 'conventional' but no generated commit message was supplied; aborting auto-commit (pass -MessageFile <path>, or a raw message as arg 2, or set commit_style: fixed)"
        exit 1
    }
}

# Derive a human-readable command name from the event
$commandName = $EventName -replace '^after_', '' -replace '^before_', ''
$phase = if ($EventName -match '^before_') { 'before' } else { 'after' }

# Use custom message if configured, otherwise default
if (-not $commitMsg) {
    $commitMsg = "[Spec Kit] Auto-commit $phase $commandName"
}

# Stage and commit
# Relax ErrorActionPreference so CRLF warnings on stderr do not terminate,
# while still allowing redirected error output to be captured for diagnostics.
$savedEAP = $ErrorActionPreference
$ErrorActionPreference = 'Continue'
try {
    $out = git add . 2>&1 | Out-String
    if ($LASTEXITCODE -ne 0) { throw "git add failed: $out" }
    $out = git commit -q -m $commitMsg 2>&1 | Out-String
    if ($LASTEXITCODE -ne 0) { throw "git commit failed: $out" }
} catch {
    Write-Warning "[specify] Error: $_"
    exit 1
} finally {
    $ErrorActionPreference = $savedEAP
}

Write-Host "[OK] Changes committed $phase $commandName"