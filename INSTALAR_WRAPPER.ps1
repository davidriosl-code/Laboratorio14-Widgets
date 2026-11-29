$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
if (-not (Get-Command java -ErrorAction SilentlyContinue)) {
    $jbr = Join-Path $env:ProgramFiles 'Android\Android Studio\jbr'
    if (Test-Path (Join-Path $jbr 'bin\java.exe')) { $env:JAVA_HOME = $jbr; $env:Path = "$jbr\bin;$env:Path" }
    else { throw 'Instala Android Studio o JDK 17 y configura JAVA_HOME.' }
}
$cache = Join-Path $env:LOCALAPPDATA 'Lab14Widgets\gradle-8.9'
New-Item -ItemType Directory -Path $cache -Force | Out-Null
$zip = Join-Path $cache 'gradle-8.9-bin.zip'
$gradle = Join-Path $cache 'gradle-8.9\bin\gradle.bat'
if (-not (Test-Path $gradle)) {
    $url = 'https://services.gradle.org/distributions/gradle-8.9-bin.zip'
    if (-not (Test-Path $zip)) { Invoke-WebRequest -Uri $url -OutFile $zip -UseBasicParsing }
    $expected = (
    [System.Text.Encoding]::UTF8.GetString(
        (New-Object System.Net.WebClient).DownloadData("$url.sha256")
    ).Trim() -split '\s+'
)[0]
    if ((Get-FileHash $zip -Algorithm SHA256).Hash -ne $expected) { Remove-Item $zip; throw 'SHA256 incorrecto. Vuelve a ejecutar.' }
    Expand-Archive -LiteralPath $zip -DestinationPath $cache -Force
}
$temp = Join-Path $cache 'wrapper-project'
New-Item -ItemType Directory -Path $temp -Force | Out-Null
Set-Content -Path (Join-Path $temp 'settings.gradle') -Value "rootProject.name = 'wrapper-bootstrap'" -Encoding ascii
& $gradle -p $temp wrapper --gradle-version 8.9 --distribution-type bin
if ($LASTEXITCODE -ne 0) { throw 'No se pudo generar el Gradle Wrapper.' }
Copy-Item (Join-Path $temp 'gradlew') . -Force
Copy-Item (Join-Path $temp 'gradlew.bat') . -Force
Copy-Item (Join-Path $temp 'gradle\wrapper\gradle-wrapper.jar') '.\gradle\wrapper\' -Force
Copy-Item (Join-Path $temp 'gradle\wrapper\gradle-wrapper.properties') '.\gradle\wrapper\' -Force
Write-Host 'Gradle Wrapper oficial generado. Abre este proyecto en Android Studio.' -ForegroundColor Green

