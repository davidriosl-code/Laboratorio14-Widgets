param([switch]$Publico)
$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
$owner = 'davidriosl-code'
$repo = 'Laboratorio14-Widgets'
foreach ($tool in @('git','gh')) { if (-not (Get-Command $tool -ErrorAction SilentlyContinue)) { throw "Instala $tool antes de publicar." } }
$login = (& gh api user --jq '.login' 2>$null)
if ($LASTEXITCODE -ne 0 -or $login -ne $owner) { throw "Cuenta incorrecta o no autenticada: '$login'. Ejecuta gh auth login o gh auth switch --hostname github.com --user $owner." }
if (-not (Test-Path '.git')) { throw 'Primero realiza los commits indicados en docs/COMMITS.md; no publiques todo en un único commit.' }
$top = (& git rev-parse --show-toplevel).Replace('\','/')
if ($top -ne ($PSScriptRoot.Replace('\','/'))) { throw 'Directorio Git incorrecto.' }
if (& git status --porcelain) { throw 'Hay cambios sin guardar. Completa tus commits primero.' }
$origin = (& git remote get-url origin 2>$null)
if ($LASTEXITCODE -eq 0) {
    if ($origin -notin @("https://github.com/$owner/$repo.git", "https://github.com/$owner/$repo", "git@github.com:$owner/$repo.git")) { throw "Origen no autorizado: $origin" }
    & git push -u origin main
    if ($LASTEXITCODE -ne 0) { throw 'Push fallido.' }
} else {
    & gh repo view "$owner/$repo" --json name 2>$null | Out-Null
    if ($LASTEXITCODE -eq 0) { throw 'El repositorio ya existe. Revisa su contenido antes de asociarlo.' }
    $visibility = if ($Publico) { '--public' } else { '--private' }
    & gh repo create "$owner/$repo" $visibility --source . --remote origin --push
    if ($LASTEXITCODE -ne 0) { throw 'No se pudo crear el repositorio independiente.' }
}
Write-Host "https://github.com/$owner/$repo" -ForegroundColor Green
