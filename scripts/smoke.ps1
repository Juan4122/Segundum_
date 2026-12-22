$ErrorActionPreference = 'Stop'
$base = 'http://127.0.0.1:8080'
$id = [guid]::NewGuid().ToString('N')
$login = @{email="demo-$id@example.org"; clave=[guid]::NewGuid().ToString('N')}
$user = $login.Clone()
$user.nombre = 'Demo'
$user.apellidos = 'Local'
$user.fechaNacimiento = '2000-01-01'
$user.telefono = '000000000'
$user.gitHubLogin = "demo-$id"
function Send-SegundumJson($route, $data) {
    Invoke-RestMethod -Uri "$base/$route" -Method Post -ContentType 'application/json' -Body ($data | ConvertTo-Json) -TimeoutSec 20
}
$null = Send-SegundumJson 'usuarios/create' $user
$session = Send-SegundumJson 'auth/login' $login
if ($session -is [string]) { $session = $session | ConvertFrom-Json }
if (!$session.token) { throw 'No se recibio un JWT.' }
$headers = @{Authorization="Bearer $($session.token)"}
foreach ($route in 'usuarios/ping','productos/ping') {
    $result = Invoke-WebRequest -UseBasicParsing -Uri "$base/$route" -Headers $headers -MaximumRedirection 0 -TimeoutSec 20
    if ($result.StatusCode -ne 200) { throw "Fallo en $route" }
    Write-Host "OK $route"
}
