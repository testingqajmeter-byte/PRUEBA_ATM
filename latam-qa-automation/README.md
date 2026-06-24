# LATAM QA Automation

Automatización de pruebas de UI y generación de datos de prueba para LATAM Airlines.

## Descripción

Este proyecto contiene:

- generación de datos de prueba con Java y SQLite
- persistencia local en `latam_qa.db`
- pruebas de interfaz de usuario con Selenium WebDriver y JUnit
- exportación de datos a CSV en `output/`

## Requisitos

- Java 11 o superior
- Maven 3.6 o superior
- Google Chrome o Chromium instalado
- ChromeDriver compatible (opcional si usas WebDriverManager)

## Preparación

1. Abrir PowerShell.
2. Navegar al directorio del proyecto:

```powershell
cd C:\Pruebas_ATM\latam-qa-automation
```

3. Construir el proyecto:

```powershell
mvn clean install
```

## Cómo ejecutar los tests

### Opción 1: Ejecutar con el script local

```powershell
.\run-tests.ps1
```

Esto ejecuta `mvn -f latam-qa-automation/pom.xml test`.

### Opción 2: Ejecutar directamente desde Maven

```powershell
mvn test
```

### Opción 3: Especificar un ChromeDriver local

```powershell
.\run-tests.ps1 -ChromeDriverPath "C:\path\to\chromedriver.exe"
```

O bien, con Maven directo:

```powershell
mvn test -Dwebdriver.chrome.driver="C:\path\to\chromedriver.exe"
```

## Generación de datos de prueba

### Generar datos de prueba secuencialmente

```powershell
mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="50 false"
```

### Generar datos de prueba en paralelo

```powershell
mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="100 true"
```

Los datos generados se exportan a `output/latam_test_data.csv` y también se guardan en `latam_qa.db`.

## Reportes

### Reportes de Maven Surefire

```powershell
mvn surefire-report:report
```

Resultado esperado:

- `target/site/surefire-report.html`

## Estructura del proyecto

```
latam-qa-automation/
├── src/
│   ├── main/java/com/latam/qa/data/
│   ├── main/java/com/latam/qa/database/
│   ├── main/java/com/latam/qa/ui/pages/
│   ├── test/java/com/latam/qa/ui/
│   └── test/resources/
├── output/
├── pom.xml
├── run-tests.ps1
└── latam_qa.db
```

## En qué consiste el test actual

- `src/test/java/com/latam/qa/ui/UITest.java`
- Crea el navegador Chrome en modo incógnito
- Ejecuta tres pruebas básicas de búsqueda de vuelo
- Maneja banner de cookies si está presente

## Notas

- Mantén `latam_qa.db` si deseas conservar los datos generados.
- Borra `target/` si quieres forzar una compilación limpia.
- Si el sitio de LATAM cambia, puede ser necesario actualizar los selectores en `LatamHomePage`.

## Publicación a GitHub

```powershell
git init
git add .
git commit -m "Automation: pruebas y generador de datos"
git branch -M main
git remote add origin https://github.com/YOUR_GITHUB_USER/YOUR_REPO.git
git push -u origin main
```

