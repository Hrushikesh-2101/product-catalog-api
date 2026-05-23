# Creates https://github.com/Hrushikesh-2101/product-catalog-api and pushes main.
# Prerequisites: GitHub CLI authenticated (gh auth login)

$ErrorActionPreference = "Stop"
$RepoRoot = Split-Path $PSScriptRoot -Parent
Set-Location $RepoRoot

$gh = Get-Command gh -ErrorAction SilentlyContinue
if (-not $gh) {
    $portable = Join-Path $env:TEMP "gh-cli\gh_2.92.0_windows_amd64\bin\gh.exe"
    if (Test-Path $portable) { $gh = $portable } else { throw "GitHub CLI not found. Run: winget install GitHub.cli" }
} else {
    $gh = $gh.Source
}

& $gh auth status 2>&1 | Out-Null
if ($LASTEXITCODE -ne 0) {
    Write-Host "Not logged in. Run: gh auth login" -ForegroundColor Yellow
    exit 1
}

$repo = "Hrushikesh-2101/product-catalog-api"
$exists = & $gh repo view $repo 2>$null
if ($LASTEXITCODE -ne 0) {
    Write-Host "Creating repository $repo ..."
    & $gh repo create $repo `
        --public `
        --description "Spring Boot REST API for product catalog management with PostgreSQL and Jenkins CI/CD" `
        --source . `
        --remote origin `
        --push
} else {
    Write-Host "Repository exists. Pushing main ..."
    git push -u origin main
}

Write-Host "Done: https://github.com/$repo" -ForegroundColor Green
