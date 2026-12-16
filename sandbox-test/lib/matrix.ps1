Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'

function Get-CaseMatrix {
    $raw = @'
T01|L1|F-C-DOC|—|MOD-05|OK|MOD-05/OK
T02|L1|F-NO-PARENT|SBX|MOD-01|MOD-01|MOD-01
T03|L1|F-C-DOC|—|MOD-05|OK|MOD-05/OK
T04|L1|F-MIN-NOMARK|SBX|MOD-02|MOD-02|MOD-02
T05|L1|F-C-UNDER-CHILD|SBX|MOD-02|MOD-02|MOD-02
T06|L1|F-ROOT-IN-CHILD|—|OK|GUARD|OK/GUARD
T07|L1|F-ROOT-IN-ROOT|—|OK|GUARD|OK/GUARD
T08|L1|F-ROOT-OUT|DEFAULT|OK|OK|MARKER
T09|L1|F-ROOT-OUT|RESERVED|MOD-10|MOD-10|MOD-10
T10|L2|F-L2-UNKNOWN|—|MOD-11|MOD-11|MOD-11
T11|L2|F-L2-EMPTY|—|OK|OK|REPORT-ROOT
T12|L1|F-ROOT-OUT|RESERVED|LEFTOVER|LEFTOVER|DIR-EXISTS
T13|L1|F-MIN-NOMARK|SBX|MOD-02|MOD-02|MOD-02
T14a|L1|F-MIN-NOCOORD|SBX|MOD-02|MOD-02|MOD-02
T14b|L1|F-MIN-NODEP|SBX|MOD-12|MOD-12|MOD-12
T15|L1|F-PARENT|SBX+F2 (test=false)|MOD-12|MOD-12|MOD-12
T16|L2|F-L2-NO-DOMAIN|—|MOD-03|MOD-03|MOD-03
T17|L1|F-PARENT-T17|SBX+F2|OK-NOSCAN|OK-NOSCAN|PATH+SCAN
T18|L2|F-L2-BAD-SANDBOX|—|MOD-05|MOD-05|MOD-05
T19|L1|F-PARENT|SBX (outside)|MOD-01|MOD-01|MOD-01
T20|L2|F-L2-NO-TEST-TREE|—|MOD-12|MOD-12|MOD-12
T21|L2|F-L2-CLEANUP-FAIL|—|MOD-09|MOD-09|MOD-09
T22|L1|F-PARENT|MIXED|EXPECT-OK+EXPECT-ABORT|EXPECT-OK+EXPECT-ABORT|REMOVED+PRESERVED
T23|L1|F-PARENT|SBX+F2 x2 same|MOD-04|MOD-04|MOD-04
T24|L1|F-PARENT-EXISTING|SBX+F2|MOD-06|MOD-06|MOD-06
T25|L1|F-PARENT|SBX+F2 child1 + child2|MOD-06|OK|MOD-06/OK
T26|L1|F-PARENT|SBX+F2 no-contract + existing-contract|MOD-12/MOD-06|MOD-12/MOD-06|MOD-12/MOD-06
T27|L1|F-PARENT|SBX+F2|OK|OK|FILES
T28|L1|F-PARENT|SBX+F2|OK|OK|REWRITE
T29|L2|F-L2-HASH|—|HASH-DIFF|HASH-DIFF|HASH-DIFF
T30|L2|F-L2-REWRITE|—|PREEXISTING-REWRITTEN|PREEXISTING-REWRITTEN|REWRITTEN
T31|L1|F-PARENT-FOREIGN-LOCK|SBX+F2|MOD-07|MOD-07|MOD-07
T32|L1|F-PARENT-ORPHAN-JOURNAL|SBX+F2|MOD-08|MOD-08|MOD-08
T33|L1|F-PARENT-EXISTING|SBX+F2|OK|OK|ROLLBACK
T34|L2|F-L2-CONTRACT-HASH|—|HASH-STALE|HASH-STALE|HASH-STALE
T35|L2|F-L2-FOREIGN-LOCK|—|LOCK-SILENT|LOCK-SILENT|LOCK-SILENT
T36|L1|F-PARENT|REPORT|HIDDEN+TOKENS|HIDDEN+TOKENS|HIDDEN+TOKENS
T37|L1|F-PARENT|SBX+F2|OK|OK|POM-HASH
T38|L1|F-PARENT|SBX+F2|OK|OK|NO-OUTSIDE
'@

    $raw.Trim().Split("`n") | ForEach-Object {
        $line = $_.Trim()
        if (-not $line) { return }
        $parts = $line.Split('|')
        if ($parts.Count -ne 7) { throw "invalid matrix line: $line" }
        [pscustomobject]@{
            Id       = $parts[0]
            Layer    = $parts[1]
            Fixture  = $parts[2]
            Flow     = $parts[3]
            Baseline = $parts[4]
            Intended = $parts[5]
            Assert   = $parts[6]
        }
    }
}

function Test-CaseMatrix {
    $matrix = Get-CaseMatrix
    if ($matrix.Count -ne 39) { throw "matrix count is $($matrix.Count), expected 39" }
    $ids = @($matrix | ForEach-Object { $_.Id })
    if (($ids | Select-Object -Unique).Count -ne 39) { throw "matrix IDs are not unique" }

    $fixtures = @(
        'F-ROOT-OUT', 'F-PARENT', 'F-PARENT-T17', 'F-NO-PARENT',
        'F-MIN-NOMARK', 'F-MIN-NOCOORD', 'F-MIN-NODEP',
        'F-C-DOC', 'F-C-SBX', 'F-C-SBX-F2', 'F-C-UNDER-CHILD',
        'F-ROOT-IN-CHILD', 'F-ROOT-IN-ROOT',
        'F-PARENT-FOREIGN-LOCK', 'F-PARENT-ORPHAN-JOURNAL', 'F-PARENT-EXISTING',
        'F-L2-UNKNOWN', 'F-L2-EMPTY', 'F-L2-NO-DOMAIN', 'F-L2-BAD-SANDBOX',
        'F-L2-NO-TEST-TREE', 'F-L2-CLEANUP-FAIL', 'F-L2-HASH', 'F-L2-REWRITE',
        'F-L2-CONTRACT-HASH', 'F-L2-FOREIGN-LOCK'
    )
    $flows = @(
        'DOC', 'SBX', 'SBX (outside)', 'SBX+F2', 'SBX+F2 (test=false)', 'DEFAULT', 'RESERVED',
        'MIXED', 'REPORT', 'SBX+F2 x2 same', 'SBX+F2 child1 + child2',
        'SBX+F2 no-contract + existing-contract', '—'
    )
    $asserts = @(
        'MOD-05/OK', 'MOD-01', 'MOD-02', 'OK/GUARD', 'MARKER', 'MOD-10',
        'MOD-11', 'REPORT-ROOT', 'DIR-EXISTS', 'MOD-12', 'MOD-03',
        'PATH+SCAN', 'MOD-05', 'MOD-09', 'REMOVED+PRESERVED', 'MOD-04',
        'MOD-06', 'MOD-06/OK', 'MOD-12/MOD-06', 'FILES', 'REWRITE',
        'HASH-DIFF', 'REWRITTEN', 'MOD-07', 'MOD-08', 'ROLLBACK',
        'HASH-STALE', 'LOCK-SILENT', 'HIDDEN+TOKENS', 'POM-HASH', 'NO-OUTSIDE'
    )

    foreach ($case in $matrix) {
        if ($fixtures -notcontains $case.Fixture) { throw "unknown fixture '$($case.Fixture)' in $($case.Id)" }
        if ($flows -notcontains $case.Flow) { throw "unknown flow '$($case.Flow)' in $($case.Id)" }
        if ($asserts -notcontains $case.Assert) { throw "unknown assert '$($case.Assert)' in $($case.Id)" }
    }

    return $matrix
}
