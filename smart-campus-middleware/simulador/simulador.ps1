param(
    [string]$BaseUrl = "http://localhost:8081",
    [double]$Segundos = 2,
    [int]$Total = 0,
    [int]$PorcentajeAlertas = 10
)

$rangos = @{
    TEMPERATURE = @{ Normal = @(18, 28);   Alto = @(41, 48) }
    HUMIDITY    = @{ Normal = @(35, 60);   Alto = @(72, 90) }
    CO2         = @{ Normal = @(400, 900); Alto = @(1100, 1800) }
    OCCUPANCY   = @{ Normal = @(0, 40);    Alto = $null }
    LIGHT       = @{ Normal = @(200, 600); Alto = $null }
}

function Get-Valor($min, $max) {
    return [math]::Round($min + (Get-Random -Maximum 1.0) * ($max - $min), 1)
}

try {
    $todos = Invoke-RestMethod -Uri "$BaseUrl/api/sensors" -TimeoutSec 5
} catch {
    Write-Host "No puedo leer $BaseUrl/api/sensors. ¿Está arrancada la API?" -ForegroundColor Red
    exit 1
}
$sensores = @($todos | Where-Object { $_.status -eq "ACTIVE" })
if ($sensores.Count -eq 0) {
    Write-Host "No hay sensores ACTIVE en la API." -ForegroundColor Red
    exit 1
}
Write-Host "Simulando $($sensores.Count) sensores contra $BaseUrl (Ctrl+C para parar)`n"

$enviadas = 0
while ($Total -eq 0 -or $enviadas -lt $Total) {
    $sensor = $sensores | Get-Random
    $rango = $rangos[$sensor.type]
    if ($null -eq $rango) { $rango = @{ Normal = @(0, 100); Alto = $null } }

    $alta = $rango.Alto -and ((Get-Random -Maximum 100) -lt $PorcentajeAlertas)
    $limites = if ($alta) { $rango.Alto } else { $rango.Normal }
    $valor = Get-Valor $limites[0] $limites[1]

    $cuerpo = @{
        deviceId  = $sensor.id
        value     = $valor
        timestamp = (Get-Date).ToString("yyyy-MM-ddTHH:mm:ss")
    } | ConvertTo-Json

    $hora = (Get-Date).ToString("HH:mm:ss")
    try {
        $r = Invoke-WebRequest -Uri "$BaseUrl/api/measurements" -Method Post -Body $cuerpo `
            -ContentType "application/json" -UseBasicParsing -TimeoutSec 5
        $marca = if ($alta) { "  ALERTA" } else { "" }
        Write-Host ("{0}  sensor {1,-3} {2,-12} {3,8}  -> {4}{5}" -f $hora, $sensor.id, $sensor.type, $valor, $r.StatusCode, $marca)
    } catch {
        Write-Host "$hora  la API no responde ($($_.Exception.Message))" -ForegroundColor Yellow
    }

    $enviadas++
    Start-Sleep -Milliseconds ([int]($Segundos * 1000))
}
Write-Host "`nEnviadas $enviadas medidas."
