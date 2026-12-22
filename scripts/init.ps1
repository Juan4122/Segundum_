$ErrorActionPreference = 'Stop'
$path = Join-Path (Split-Path $PSScriptRoot -Parent) '.env'
if (Test-Path $path) { throw 'Ya existe .env. Se conserva sin modificar.' }
$rng = [Security.Cryptography.RandomNumberGenerator]::Create()
function New-SegundumSecret {
    $bytes = New-Object byte[] 32
    $rng.GetBytes($bytes)
    return [Convert]::ToBase64String($bytes).Replace('+','A').Replace('/','B').TrimEnd('=')
}
try {
    $jwt = New-Object byte[] 32
    $rng.GetBytes($jwt)
    @(
        "MYSQL_ROOT_PASSWORD=$(New-SegundumSecret)"
        "RABBITMQ_PASSWORD=$(New-SegundumSecret)"
        "SEGUNDUM_KEY=$([Convert]::ToBase64String($jwt))"
        'GITHUB_CLIENT_ID='
        'GITHUB_CLIENT_SECRET='
    ) | Out-File -FilePath $path -Encoding ascii -NoClobber
} finally { $rng.Dispose() }
Write-Host 'Creado .env para uso local.'
