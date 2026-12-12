$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $MyInvocation.MyCommand.Path

# Ensure Java and Maven are available (fallback to Apache NetBeans bundled JDK/Maven)
if (-not (Get-Command java -ErrorAction SilentlyContinue)) {
    $nbJdk = "C:\Program Files\Apache NetBeans\jdk"
    if (Test-Path "$nbJdk\bin\java.exe") {
        $env:JAVA_HOME = $nbJdk
        $env:PATH = "$nbJdk\bin;$env:PATH"
    }
}
if (-not (Get-Command mvn -ErrorAction SilentlyContinue)) {
    $nbMvn = "C:\Program Files\Apache NetBeans\java\maven\bin"
    if (Test-Path "$nbMvn\mvn.cmd") {
        $env:PATH = "$nbMvn;$env:PATH"
    }
}

$backendDir = Join-Path $root "backend"
$frontendDir = Join-Path $root "frontend"

Write-Host "Starting Legal Aid & Rights Awareness Portal Backend (http://localhost:8080)..."
Start-Process -FilePath "cmd.exe" -ArgumentList "/k cd /d `"$backendDir`" && mvn spring-boot:run" | Out-Null

if (Get-Command python -ErrorAction SilentlyContinue) {
    Write-Host "Starting Frontend HTTP Server (http://localhost:5500)..."
    Start-Process -FilePath "python" -ArgumentList "-m http.server 5500 --directory `"$frontendDir`"" | Out-Null
}

Write-Host ""
Write-Host "Portal URLs (wait ~8-10 seconds for Spring Boot startup):"
Write-Host "  Full-Stack (Backend + UI): http://localhost:8080/"
Write-Host "  Frontend Dev Server:       http://localhost:5500/"
Write-Host "  Backend Health Check:      http://localhost:8080/api/health"
