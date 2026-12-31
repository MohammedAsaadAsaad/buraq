# Buraq Windows Environment Setup (PowerShell)
$ErrorActionPreference = 'Stop'
Write-Host "==> Buraq Windows Environment Setup"
Write-Host "    Recommended packages (winget):"
Write-Host "    winget install -e --id LLVM.LLVM"
Write-Host "    winget install -e --id BrechtSanders.WinLibs.POSIX.UCRT"
if (-not $env:BURAQ_HOME) { $env:BURAQ_HOME = (Get-Location).Path }
if (-not $env:QUDS_HOME)  { $env:QUDS_HOME  = Join-Path (Split-Path $env:BURAQ_HOME) 'quds' }
$env:PATH = "$env:QUDS_HOME\build;$env:BURAQ_HOME\tools\buraq_cli\dist;$env:PATH"
Write-Host "Buraq Windows environment configured! Run: buraq doctor"
