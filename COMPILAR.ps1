$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
$jbr = Join-Path $env:ProgramFiles 'Android\Android Studio\jbr'
if (Test-Path (Join-Path $jbr 'bin\java.exe')) { $env:JAVA_HOME = $jbr; $env:Path = "$jbr\bin;$env:Path" }
if (-not (Test-Path '.\gradlew.bat')) { & .\INSTALAR_WRAPPER.ps1 }
if (-not (Test-Path 'local.properties')) {
    $sdk = $env:ANDROID_HOME
    if (-not $sdk) { $sdk = Join-Path $env:LOCALAPPDATA 'Android\Sdk' }
    if (-not (Test-Path $sdk)) { throw 'Android SDK no encontrado. Instala SDK API 35 desde Android Studio.' }
    $sdk = $sdk.Replace('\','/')
    Set-Content -Path 'local.properties' -Value "sdk.dir=$sdk" -Encoding ascii
}
& .\gradlew.bat :app:assembleDebug :app:testDebugUnitTest --stacktrace
if ($LASTEXITCODE -ne 0) { throw 'La compilación o las pruebas no pasaron. Revisa el error.' }
Write-Host 'APK: app\build\outputs\apk\debug\app-debug.apk' -ForegroundColor Green
