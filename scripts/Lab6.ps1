$ErrorActionPreference = 'Stop'
$Root = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
$JptServiceDir = if ($env:JPT_SERVICE_DIR) { $env:JPT_SERVICE_DIR } else { 'C:\Dev\AMBER\jpt_service' }
$JptServiceUrl = if ($env:JPT_SERVICE_URL) { $env:JPT_SERVICE_URL } else { 'http://127.0.0.1:5001/' }
$StartTimeout = if ($env:JPT_START_TIMEOUT) { [int]$env:JPT_START_TIMEOUT } else { 120 }
$ServiceProcess = $null

try {
    if (-not (Test-Path -LiteralPath (Join-Path $Root 'mvnw.cmd') -PathType Leaf)) {
        throw "Maven Wrapper non trovato: $(Join-Path $Root 'mvnw.cmd')"
    }
    if (-not (Test-Path -LiteralPath (Join-Path $JptServiceDir 'service.py') -PathType Leaf)) {
        throw "jpt-service non trovato in '$JptServiceDir'. Imposta JPT_SERVICE_DIR alla directory che contiene service.py."
    }

    Write-Host '== Lab 6: installazione/verifica di JMH AMBER nel repository Maven locale =='
    Push-Location $Root
    try {
        $InstallArgs = @(
            '-B',
            '-ntp',
            '-f', (Join-Path $Root 'pom.xml'),
            'install:install-file',
            "-Dfile=$(Join-Path $Root 'libs/jmh-core-1.37-all.jar')",
            '-DgroupId=org.openjdk.jmh',
            '-DartifactId=jmh-core',
            '-Dversion=1.37-extended',
            '-Dpackaging=jar'
        )
        & .\mvnw.cmd @InstallArgs
        if ($LASTEXITCODE -ne 0) { throw "Installazione JMH fallita con codice $LASTEXITCODE" }
    }
    finally {
        Pop-Location
    }

    $ServicePython = Join-Path $JptServiceDir '.venv/Scripts/python.exe'
    if (-not (Test-Path -LiteralPath $ServicePython -PathType Leaf)) {
        $PythonCommand = Get-Command python -ErrorAction SilentlyContinue
        if (-not $PythonCommand) { $PythonCommand = Get-Command py -ErrorAction SilentlyContinue }
        if (-not $PythonCommand) { throw 'Python non trovato. Installa Python 3 o crea .venv in jpt-service.' }
        $ServicePython = $PythonCommand.Source
    }

    $Requirements = Join-Path $JptServiceDir 'requirements.txt'
    if (Test-Path -LiteralPath $Requirements -PathType Leaf) {
        Write-Host '== Lab 6: installazione dipendenze Python di jpt-service =='
        if ((Split-Path $ServicePython -Leaf) -eq 'py.exe') {
            & $ServicePython -3 -m pip install -r $Requirements
        } else {
            & $ServicePython -m pip install -r $Requirements
        }
        if ($LASTEXITCODE -ne 0) { throw "Installazione dipendenze Python fallita con codice $LASTEXITCODE" }
    }

    Write-Host '== Lab 6: avvio jpt-service =='
    $ServiceProcess = Start-Process -FilePath $ServicePython `
        -ArgumentList @((Join-Path $JptServiceDir 'service.py')) `
        -WorkingDirectory $JptServiceDir -WindowStyle Hidden -PassThru

    $Uri = [Uri]$JptServiceUrl
    $Deadline = (Get-Date).AddSeconds($StartTimeout)
    $Ready = $false
    Write-Host "Attendo jpt-service su $JptServiceUrl (timeout: ${StartTimeout}s)..."
    while ((Get-Date) -lt $Deadline) {
        $ServiceProcess.Refresh()
        if ($ServiceProcess.HasExited) { throw 'jpt-service è terminato prima di avviarsi.' }
        $Client = [System.Net.Sockets.TcpClient]::new()
        try {
            $Connect = $Client.BeginConnect($Uri.Host, $Uri.Port, $null, $null)
            if ($Connect.AsyncWaitHandle.WaitOne(1000, $false) -and $Client.Connected) {
                $Ready = $true
                break
            }
        }
        catch { }
        finally { $Client.Dispose() }
        Start-Sleep -Seconds 2
    }
    if (-not $Ready) { throw "jpt-service non è pronto entro ${StartTimeout}s." }

    Write-Host '== Lab 6: lifecycle AMBER/JMH =='
        $Domains = if ($env:JMH_DOMAINS) { $env:JMH_DOMAINS -split ',' } else {
        'produzione','application','pollaio','salute','utente','magazzino'
    }
    Push-Location $Root
    try {
        foreach ($d in $Domains) {
            Write-Host "== Lab 6: benchmark dominio '$d' =="
            & .\mvnw.cmd -B -ntp -f (Join-Path $Root 'webapp/pom.xml') -Pamber test-compile exec:exec `
                "-Djmh.includes=com.example.pollai.benchmark.$d.*" "-Djmh.result=target/jmh-$d.json"
            if ($LASTEXITCODE -ne 0) { throw "Benchmark '$d' fallito con codice $LASTEXITCODE" }
        }
    }
    finally {
        Pop-Location
    }
}
finally {
    if ($ServiceProcess -and -not $ServiceProcess.HasExited) {
        Stop-Process -Id $ServiceProcess.Id -Force -ErrorAction SilentlyContinue
        $ServiceProcess.WaitForExit()
    }
}
