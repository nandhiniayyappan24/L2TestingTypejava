# Build pipeline for L2 Java metric fixture branches
$ErrorActionPreference = "Stop"
$root = Split-Path -Parent $PSScriptRoot
Set-Location $root

$report = @{ status = "unknown"; steps = @() }

function Add-Step($name, $cmd) {
    Write-Host "==> $name"
    $proc = Start-Process -FilePath "cmd.exe" -ArgumentList "/c", $cmd -NoNewWindow -Wait -PassThru
    $script:report.steps += @{ name = $name; command = $cmd; ok = ($proc.ExitCode -eq 0) }
    if ($proc.ExitCode -ne 0) { throw "$name failed" }
}

try {
    Add-Step "compile" "mvn -q -DskipTests compile"
    Add-Step "test" "mvn -q test"
    Add-Step "jacoco" "mvn -q jacoco:report"
    Add-Step "pmd" "mvn -q pmd:pmd"
    Add-Step "checkstyle" "mvn -q checkstyle:checkstyle"
    Add-Step "spotbugs" "mvn -q spotbugs:spotbugs"
    $report.status = "pass"
} catch {
    $report.status = "fail"
    Write-Error $_
}

$report | ConvertTo-Json -Depth 5 | Set-Content build_report.json
Write-Host ($report | ConvertTo-Json -Depth 3)
if ($report.status -ne "pass") { exit 1 }
