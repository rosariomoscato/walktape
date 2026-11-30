$ErrorActionPreference = 'Stop'

$libraryPath = Join-Path $PSScriptRoot '../app/src/main/java/com/walktape/app/ui/screens/library/LibraryScreen.kt'
$detailPath = Join-Path $PSScriptRoot '../app/src/main/java/com/walktape/app/ui/screens/library/DetailScreens.kt'
$library = Get-Content -LiteralPath $libraryPath -Raw -Encoding UTF8
$detail = Get-Content -LiteralPath $detailPath -Raw -Encoding UTF8

$genreScreen = [regex]::Match($detail, '(?m)^fun GenreDetailScreen\([\s\S]*?^\}').Value
if (-not $genreScreen -or $genreScreen -notmatch 'SongRow\(') {
    throw 'INCONCLUSIVE: GenreDetailScreen no longer renders SongRow. Check the probe against the current source.'
}

if ($genreScreen -notmatch 'SongRow\(song,\s*onClick\s*=\s*\{\s*Graph\.playback\.playNow\(listOf\(song\)\)\s*\}') {
    [Console]::Error.WriteLine('FAIL UX01-T02: the genre page lists songs without a tap action; only the heart responds.')
    exit 1
}

if ($library -notmatch 'fun SongRow\([\s\S]*?onClick:\s*\(\(\)\s*->\s*Unit\)\?\s*=\s*null') {
    [Console]::Error.WriteLine('FAIL UX01-T02: SongRow has no optional onClick parameter separate from onSelect.')
    exit 1
}

Write-Output 'PASS UX01-T02: genre rows pass onClick to SongRow, which keeps it separate from selection.'
