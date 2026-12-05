$ErrorActionPreference = 'Stop'
$Root = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
$MavenWrapper = Join-Path $Root 'mvnw.cmd'

if (-not (Test-Path -LiteralPath $MavenWrapper -PathType Leaf)) {
    throw "Maven Wrapper non trovato: $MavenWrapper"
}

Write-Host '== Lab 4: test, JaCoCo e copertura =='
Push-Location $Root
try {
    & .\mvnw.cmd -B -ntp -f (Join-Path $Root 'webapp/pom.xml') clean verify
    if ($LASTEXITCODE -ne 0) { throw "Maven/JaCoCo terminato con codice $LASTEXITCODE" }

    Write-Host '== Lab 4: mutation testing con PIT =='
    & .\mvnw.cmd -B -ntp -f (Join-Path $Root 'webapp/pom.xml') -Ppitest test-compile pitest:mutationCoverage
    if ($LASTEXITCODE -ne 0) { throw "PIT terminato con codice $LASTEXITCODE" }
}
finally {
    Pop-Location
}

Write-Host "Report JaCoCo: $(Join-Path $Root 'webapp/target/site/jacoco/index.html')"
Write-Host "Report PIT:    $(Join-Path $Root 'webapp/target/pit-reports')"
