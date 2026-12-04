param(
    [ValidateSet('All', 'ESC', 'RAC')]
    [string]$Mode = 'All',
    [string]$MainClass = $env:POLLAI_RAC_MAIN
)

$ErrorActionPreference = 'Stop'
$Root = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
$ProjectPath = 'src/main/java/com/example/pollai'
$Sources = @(
    "${ProjectPath}/magazzino/Cibo.java",
    "${ProjectPath}/magazzino/Farmaco.java",
    "${ProjectPath}/magazzino/Magazzino.java",
    "${ProjectPath}/magazzino/Notifica.java",
    "${ProjectPath}/pollaio/Gallina.java",
    "${ProjectPath}/pollaio/Pollaio.java",
    "${ProjectPath}/produzione/DatiProduzione.java",
    "${ProjectPath}/utente/Utente.java",
    "${ProjectPath}/utente/UtenteService.java",
    "${ProjectPath}/magazzino/MagazzinoService.java"
)
$DriverSource = 'src/rac/RacDriver.java'
if (-not $MainClass) { $MainClass = 'com.example.pollai.rac.RacDriver' }

if (-not (Test-Path -LiteralPath (Join-Path $Root 'mvnw.cmd') -PathType Leaf)) {
    throw "Maven Wrapper non trovato: $(Join-Path $Root 'mvnw.cmd')"
}

$OpenJml = $env:OPENJML_BIN
if (-not $OpenJml) {
    $OpenJmlCommand = Get-Command openjml -ErrorAction SilentlyContinue
    if ($OpenJmlCommand) {
        $OpenJml = $OpenJmlCommand.Source
    } else {
        $DefaultOpenJml = 'C:\Dev\openjml-windows-21.0.29\openjml.bat'
        if (Test-Path -LiteralPath $DefaultOpenJml -PathType Leaf) { $OpenJml = $DefaultOpenJml }
    }
}
if (-not $OpenJml) {
    throw 'OpenJML non trovato. Imposta OPENJML_BIN al percorso di openjml.bat.'
}
foreach ($Source in $Sources) {
    $SourcePath = Join-Path (Join-Path $Root 'webapp') $Source
    if (-not (Test-Path -LiteralPath $SourcePath -PathType Leaf)) {
        throw "File sorgente non trovato: $SourcePath"
    }
}
if (($Mode -in 'All', 'RAC') -and -not (Test-Path -LiteralPath (Join-Path (Join-Path $Root 'webapp') $DriverSource) -PathType Leaf)) {
    throw "Driver RAC non trovato: $DriverSource"
}

Write-Host '== Lab 5: preparazione dipendenze Maven =='
Push-Location $Root
try {
    & .\mvnw.cmd -q -ntp -f (Join-Path $Root 'webapp/pom.xml') dependency:copy-dependencies '-DoutputDirectory=target/libs'
    if ($LASTEXITCODE -ne 0) { throw "Copia dipendenze Maven fallita con codice $LASTEXITCODE" }
}
finally {
    Pop-Location
}

$EscFailed = $false
$RacFailed = $false

# ---------------------------------------------------------------- ESC
if ($Mode -in 'All', 'ESC') {
    $Results = @()
    Push-Location (Join-Path $Root 'webapp')
    try {
        foreach ($Source in $Sources) {
            Write-Host "== Lab 5: verifica JML/ESC di $Source =="
            & $OpenJml --esc -cp 'target/libs/*' -sourcepath src/main/java $Source
            $ExitCode = $LASTEXITCODE
            $Results += [pscustomobject]@{
                Source = (Split-Path $Source -Leaf)
                Result = if ($ExitCode -eq 0) { 'PASS' } else { "FAIL ($ExitCode)" }
            }
        }
    }
    finally {
        Pop-Location
    }

    Write-Host '== Risultati ESC =='
    $Results | Format-Table -AutoSize
    if ($Results.Result -match '^FAIL') { $EscFailed = $true }
}

# ---------------------------------------------------------------- RAC
if ($Mode -in 'All', 'RAC') {
    $RacDir = Join-Path $Root 'webapp/target/rac'
    if (Test-Path -LiteralPath $RacDir) { Remove-Item -LiteralPath $RacDir -Recurse -Force }
    New-Item -ItemType Directory -Path $RacDir -Force | Out-Null

    Push-Location (Join-Path $Root 'webapp')
    try {
        Write-Host '== Lab 5: compilazione strumentata JML/RAC =='
        & $OpenJml --rac -cp 'target/libs/*' -sourcepath src/main/java -d $RacDir @Sources $DriverSource
        if ($LASTEXITCODE -ne 0) {
            Write-Host "Compilazione RAC fallita con codice $LASTEXITCODE"
            $RacFailed = $true
        }
        else {
            Write-Host "Classi strumentate in: $RacDir"

            if ($MainClass) {
                # Runtime JML: cerca ricorsivamente i jar di runtime nella cartella di OpenJML
                $OpenJmlHome = Split-Path -Parent $OpenJml
                $RuntimeJars = @(
                    Get-ChildItem -LiteralPath $OpenJmlHome -Recurse -Filter '*.jar' -ErrorAction SilentlyContinue |
                        Where-Object { $_.Name -match 'jmlruntime|openjml' } |
                        ForEach-Object { $_.FullName }
                )
                if ($RuntimeJars.Count -eq 0) {
                    Write-Warning "Nessun jar di runtime JML trovato sotto $OpenJmlHome"
                }
                else {
                    Write-Host "Runtime JML: $($RuntimeJars -join '; ')"
                }

                $ClassPath = (@($RacDir) + $RuntimeJars + 'target/libs/*') -join ';'

                Write-Host "== Lab 5: esecuzione RAC di $MainClass (java -ea) =="
                & java -ea '-Dorg.jmlspecs.openjml.racexceptions=true' -cp $ClassPath $MainClass
                if ($LASTEXITCODE -ne 0) {
                    Write-Host "Esecuzione RAC fallita con codice $LASTEXITCODE (violazione JML o errore runtime)"
                    $RacFailed = $true
                }
                else {
                    Write-Host 'RAC: tutti gli scenari del driver si sono comportati come previsto.'
                }
            }
            else {
                Write-Host 'RAC: nessuna classe main indicata (-MainClass o POLLAI_RAC_MAIN), eseguita solo la compilazione.'
            }
        }
    }
    finally {
        Pop-Location
    }
}

# ---------------------------------------------------------------- Esito
if ($EscFailed) {
    throw 'Una o più verifiche ESC non sono riuscite; consultare i messaggi OpenJML sopra.'
}
if ($RacFailed) {
    throw 'La verifica RAC non è riuscita; consultare i messaggi sopra.'
}