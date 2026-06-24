# Guía Rápida - LATAM QA Automation

## Inicio Rápido

### Prerequisitos
- Java 11 o superior
- Maven 3.6+
- Chrome instalado
- ChromeDriver (descargable de https://chromedriver.chromium.org/)

### Paso 1: Configurar Proyecto
```bash
mvn clean install
```

### Paso 2: Generar Datos de Prueba
**Opción A - Secuencial (50 registros):**
```bash
mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="50 false"
```

**Opción B - Paralelo (100 registros, 4 threads):**
```bash
mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="100 true"
```

Resultado: `output/latam_test_data.csv`

### Paso 3: Ejecutar Tests Automatizados
```bash
mvn test
```

### Paso 4: Ver Reportes
```bash
mvn serenity:aggregate
```
Abre: `target/site/serenity/index.html`

## O Usa los Scripts Rápidos

Windows:
```bash
run.bat
```

Linux/Mac:
```bash
chmod +x run.sh
./run.sh
```

## Estructura de Datos Generados

Archivo CSV con columnas:
```
FirstName, LastName, Age, DocumentID, City, Country, Language
```

Ejemplo:
```
Juan, García, 25, 1123456789, Bogotá, Colombia, Español
Acme Corp, , 0, 987654321, Medellín, Colombia, Español
```

## Base de Datos

SQLite ubicada en: `latam_qa.db`

Ver datos con cualquier cliente SQLite o:
```bash
sqlite3 latam_qa.db "SELECT * FROM persons LIMIT 10;"
```

## Casos de Test Automatizados

1. **Test 1:** Búsqueda exitosa con datos válidos
2. **Test 2:** Búsqueda con destino inexistente (error esperado)
3. **Test 3:** Búsqueda con fecha pasada (error esperado)

## Solución de Problemas

**Error de ChromeDriver:**
- Descargar ChromeDriver compatible con tu versión de Chrome
- Colocar en PATH o especificar ruta en serenity.properties

**Error de conexión a LATAM:**
- Verificar conexión a internet
- Sitio web puede haber cambiado selectores
- Revisar consola para detalles de error

**Error de puertos:**
- Si el puerto está ocupado, modificar serenity.properties

## Archivos Clave

- `pom.xml` - Dependencias del proyecto
- `TestDataGenerator.java` - Generador de datos
- `FlightSearchSteps.java` - Tests automatizados
- `flight_search.feature` - Casos de test (Gherkin)
- `PersonRepository.java` - Acceso a datos
- `DatabaseManager.java` - Gestión BD

## Principios Implementados

✓ OOP: Encapsulamiento, Abstracción, Herencia, Polimorfismo
✓ SOLID: Todos los 5 principios
✓ Patrones: Factory, Singleton, Repository
✓ Ejecución paralela
✓ Base de datos persistente
✓ Exportación a CSV
