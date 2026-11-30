$ErrorActionPreference = 'Stop'

$sourcePath = Join-Path $PSScriptRoot '../app/src/main/java/com/walktape/app/ui/components/ListeningHistorySheet.kt'
$source = Get-Content -LiteralPath $sourcePath -Raw -Encoding UTF8

if ($source -notmatch '\bitems\((?:history|rows),\s*key\s*=\s*\{\s*it\.(?:event\.)?eventId\s*\}\)' -or
    $source -notmatch 'Text\((?:row|event)\.title\b' -or
    $source -notmatch 'Graph\.scrobbleSender\.trigger\(') {
    throw 'INCONCLUSIVE: expected baseline history rows and retry control were not found.'
}

if ($source -notmatch '\bGraph\.playback\.playNow\s*\(' -and
    $source -notmatch '\b(?:clickable|IconButton)\s*\(') {
    [Console]::Error.WriteLine('FAIL UX01-T06: history renders event rows, but exposes neither a row tap nor a play button and never calls Graph.playback.playNow.')
    exit 1
}

if ($source -notmatch 'Graph\.playback\.playNow\(listOf\(song\)\)' -or
    $source -notmatch 'clickable\(onClick\s*=\s*onPlay\)' -or
    $source -notmatch 'IconButton\(onClick\s*=\s*onPlay,' -or
    $source -notmatch 'R\.string\.selection_play_now') {
    [Console]::Error.WriteLine('FAIL UX01-T06: the row and its labeled play button must both invoke the play-now action.')
    exit 1
}

Write-Output 'PASS UX01-T06: the row and labeled play button invoke the same Graph.playback.playNow action.'
