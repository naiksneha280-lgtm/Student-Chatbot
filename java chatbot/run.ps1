# =======================================================
# IntelliBot One-Click Runner (Windows PowerShell / VS Code)
# =======================================================

Write-Host "Checking environment for IntelliBot..." -ForegroundColor Cyan

# 0. Free Port 8080 from any previous stuck run
try {
    $occupied = Get-NetTCPConnection -LocalPort 8080 -ErrorAction SilentlyContinue | Select-Object -ExpandProperty OwningProcess -Unique
    if ($occupied) {
        Write-Host "[CLEANUP] Stopping previous background process on port 8080 (PID $occupied)..." -ForegroundColor Yellow
        Stop-Process -Id $occupied -Force -ErrorAction SilentlyContinue
        Start-Sleep -Milliseconds 800
    }
} catch {
    # Ignore network inspect errors on restricted accounts
}

# 1. Check if mvn is directly in PATH
if (Get-Command mvn -ErrorAction SilentlyContinue) {
    Write-Host "[OK] Found Maven in PATH. Launching IntelliBot..." -ForegroundColor Green
    mvn clean spring-boot:run
    exit $LASTEXITCODE
}

# 2. Check common Maven install locations
$commonPaths = @(
    "C:\Program Files\apache-maven*\bin",
    "C:\apache-maven*\bin",
    "C:\tools\apache-maven*\bin",
    "$env:USERPROFILE\apache-maven*\bin"
)

foreach ($pattern in $commonPaths) {
    $found = Get-Item $pattern -ErrorAction SilentlyContinue | Select-Object -First 1
    if ($found) {
        $mvnExe = Join-Path $found.FullName "mvn.cmd"
        if (Test-Path $mvnExe) {
            Write-Host "[OK] Found Maven at: $($found.FullName)" -ForegroundColor Green
            $env:Path += ";$($found.FullName)"
            mvn clean spring-boot:run
            exit $LASTEXITCODE
        }
    }
}

# 3. If Maven is not installed, download a portable Maven instance automatically
$localMavenDir = Join-Path $PSScriptRoot ".maven"
$portableMvn = Join-Path $localMavenDir "apache-maven-3.9.6\bin\mvn.cmd"

if (-not (Test-Path $portableMvn)) {
    Write-Host "[SETUP] Maven is not installed. Downloading portable Maven (one-time setup, ~10MB)..." -ForegroundColor Yellow
    New-Item -ItemType Directory -Path $localMavenDir -Force | Out-Null
    $zipPath = Join-Path $localMavenDir "maven.zip"
    $url = "https://archive.apache.org/dist/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip"
    
    try {
        [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
        Write-Host "Downloading Maven package from Apache..." -ForegroundColor Cyan
        Invoke-WebRequest -Uri $url -OutFile $zipPath -UseBasicParsing
        Write-Host "Extracting Maven..." -ForegroundColor Cyan
        Expand-Archive -Path $zipPath -DestinationPath $localMavenDir -Force
        Remove-Item $zipPath -Force
        Write-Host "[OK] Portable Maven ready!" -ForegroundColor Green
    } catch {
        Write-Host "[ERROR] Failed to download Maven: $_" -ForegroundColor Red
        Write-Host "Please use the VS Code Play button on IntelliBotApplication.java to run." -ForegroundColor Yellow
        exit 1
    }
}

Write-Host "Launching IntelliBot using Portable Maven..." -ForegroundColor Green
& $portableMvn clean spring-boot:run
