$ErrorActionPreference = "Stop"

$Root = Split-Path -Parent $MyInvocation.MyCommand.Path
$JavaCompilerCommand = Get-Command javac -ErrorAction Stop
$JavaCompiler = $JavaCompilerCommand.Source
$JavaRuntime = Join-Path (Split-Path -Parent $JavaCompiler) "java.exe"

if (-not (Test-Path $JavaRuntime)) {
    throw "Could not find java.exe beside javac at '$JavaCompiler'."
}

$SourceFiles = @(
    Get-ChildItem -Path (Join-Path $Root "lava") -Filter "*.java" -File |
        ForEach-Object { $_.FullName }
)
$TestFiles = @(
    Get-ChildItem -Path (Join-Path $Root "tests") -Filter "*.java" -File -Recurse |
        ForEach-Object { $_.FullName }
)

if ($SourceFiles.Count -eq 0) {
    throw "No Java source files found in the lava directory."
}
if ($TestFiles.Count -eq 0) {
    throw "No Java test files found in the tests directory."
}

$TestOutput = Join-Path $Root "outputs\tests"
$ExampleOutput = Join-Path $Root "outputs\examples"
New-Item -ItemType Directory -Force -Path $TestOutput, $ExampleOutput | Out-Null

Write-Host "Compiling Lava sources and tests to outputs\tests..."
& $JavaCompiler -encoding UTF-8 -d $TestOutput ($SourceFiles + $TestFiles)
if ($LASTEXITCODE -ne 0) {
    exit $LASTEXITCODE
}

$ExampleFiles = @(
    Get-ChildItem -Path (Join-Path $Root "examples") -Filter "*.java" -File -Recurse |
        ForEach-Object { $_.FullName }
)

if ($ExampleFiles.Count -gt 0) {
    Write-Host "Compiling examples to outputs\examples..."
    & $JavaCompiler -encoding UTF-8 -classpath $TestOutput -d $ExampleOutput $ExampleFiles
    if ($LASTEXITCODE -ne 0) {
        exit $LASTEXITCODE
    }
}
else {
    Write-Host "No Java examples found; outputs\examples is ready."
}

Write-Host "Running Lava tests..."
& $JavaRuntime -classpath $TestOutput tests.LavaTests
exit $LASTEXITCODE
