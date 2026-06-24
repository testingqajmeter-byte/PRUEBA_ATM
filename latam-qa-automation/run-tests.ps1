<#
Simple helper to run the project's tests and open the Surefire HTML report if generated.
Usage:
  .\run-tests.ps1                # run tests
  .\run-tests.ps1 -Headless     # pass -Dheadless=true to Maven
  .\run-tests.ps1 -ChromeDriverPath "C:\path\to\chromedriver.exe"
#>
param(
    [switch]$Headless,
    [string]$ChromeDriverPath
)

$project = "latam-qa-automation"
$mvnCmd = "mvn -f $project/pom.xml test"
if ($Headless) { $mvnCmd += " -Dheadless=true" }
if ($ChromeDriverPath) { $mvnCmd += " -Dwebdriver.chrome.driver=\"$ChromeDriverPath\"" }

Write-Host "Running tests: $mvnCmd"
cmd /c $mvnCmd

$report = Join-Path $project "target/site/surefire-report.html"
if (Test-Path $report) {
    Write-Host "Opening report: $report"
    Start-Process $report
} else {
    Write-Host "HTML report not found. See XML files in $project/target/surefire-reports"
}
