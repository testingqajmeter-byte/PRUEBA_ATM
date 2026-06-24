@echo off
REM Script para ejecutar el proyecto LATAM QA Automation

echo.
echo ===== LATAM QA Automation =====
echo.
echo 1. Generar datos (secuencial)
echo 2. Generar datos (paralelo)
echo 3. Ejecutar tests automatizados
echo 4. Generar reportes
echo.

setlocal enabledelayedexpansion

set /p choice="Selecciona una opcion: "

if "%choice%"=="1" (
    echo Generando 50 registros...
    mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="50 false"
) else if "%choice%"=="2" (
    echo Generando 100 registros en paralelo...
    mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="100 true"
) else if "%choice%"=="3" (
    echo Ejecutando tests...
    mvn test
) else if "%choice%"=="4" (
    echo Generando reportes...
    mvn serenity:aggregate
    echo Reportes en: target/site/serenity/index.html
) else (
    echo Opcion invalida
)

pause
