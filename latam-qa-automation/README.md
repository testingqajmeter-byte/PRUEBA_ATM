# LATAM QA Automation - Proyecto de Pruebas Automatizadas

Proyecto de automatización de pruebas para LATAM Airlines que incluye generación de datos de prueba ficticios y automatización de UI.

## Estructura del Proyecto

```
latam-qa-automation/
├── src/
│   ├── main/
│   │   ├── java/com/latam/qa/
│   │   │   ├── data/           # Generación de datos (OOP, Patrones, SOLID)
│   │   │   ├── database/       # Gestión de base de datos SQLite
│   │   │   └── ui/
│   │   │       ├── pages/      # Page Objects
│   │   │       └── steps/      # Step Definitions
│   │   └── resources/
│   │       └── serenity/       # Configuración de Serenity
│   └── test/
│       ├── java/              # Test runners
│       └── resources/
│           └── features/      # Archivos Gherkin
├── output/                     # Datos generados en CSV
└── pom.xml                     # Dependencias Maven

```

## Características Implementadas

### PARTE 1: Generación de Datos

✅ **Pilares OOP:**
- Encapsulamiento: Clases con atributos privados y getters
- Abstracción: Interfaz `Person` y clase abstracta `AbstractPerson`
- Herencia: `IndividualPerson` y `CompanyPerson` extienden `AbstractPerson`
- Polimorfismo: Implementación del método `isCompany()` diferente en cada subclase

✅ **Patrones de Diseño:**
- Factory Pattern: `PersonFactory` para crear instancias de personas
- Singleton Pattern: `DatabaseManager` con instancia única
- Repository Pattern: `PersonRepository` para acceso a datos

✅ **Principios SOLID:**
- S: Cada clase tiene una única responsabilidad
- O: Clases abiertas para extensión, cerradas para modificación
- L: CompanyPerson y IndividualPerson pueden reemplazar AbstractPerson
- I: Interfaz segmentada Person
- D: Inyección de dependencias en Repository

✅ **Validaciones de Datos:**
- Nombres y apellidos únicos por combinación
- Edad: 11-79 años
- Documentos: Formato específico por tipo de persona
- Idioma: No español en países diferentes a Colombia
- Datos almacenados en SQLite

✅ **Funcionalidades:**
- Generación configurable de N registros
- Exportación a CSV
- Ejecución en paralelo con múltiples threads
- Gestión de datos persistente en BD

### PARTE 2: Automatización de UI

✅ **Casos de Prueba (Serenity + Cucumber):**
1. Búsqueda exitosa de vuelos con datos válidos
2. Búsqueda con destino inexistente
3. Búsqueda con fecha anterior

✅ **Características:**
- Modo incógnito automático
- Gestión de cookies
- Integración con datos generados en Parte 1
- Reportes HTML de Serenity

## Instalación y Requisitos

### Requisitos Previos
- Java 11+
- Maven 3.6+
- Chrome/Chromium
- ChromeDriver (compatibles con tu versión de Chrome)

### Instalación

```bash
# Clonar el repositorio
git clone <repository-url>
cd latam-qa-automation

# Descargar dependencias
mvn clean install

# Descargar ChromeDriver
# Descargarlo desde: https://chromedriver.chromium.org/
# Colocarlo en el PATH del sistema o en el proyecto
```

## Ejecución

### 1. Generar Datos de Prueba (Secuencial)
```bash
mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="50 false"
```
- Genera 50 registros y los exporta a `output/latam_test_data.csv`

### 2. Generar Datos en Paralelo
```bash
mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="100 true"
```
- Genera 100 registros usando 4 threads

### 3. Ejecutar Tests de Automatización
```bash
mvn test
```

### 4. Ejecutar Tests Específicos
```bash
mvn test -Dcucumber.filter.tags="@search-valid"
```

### 5. Generar Reportes de Serenity
```bash
mvn serenity:aggregate
# Los reportes se generan en: target/site/serenity/index.html
```

## Base de Datos

- **Tipo:** SQLite
- **Ubicación:** `latam_qa.db` (en el directorio raíz del proyecto)
- **Tabla:** `persons` con campos: id, first_name, last_name, document_id, age, city, country, language, is_company, created_at

### Consultas de Ejemplo

```sql
-- Ver todos los registros
SELECT * FROM persons;

-- Ver personas por país
SELECT * FROM persons WHERE country = 'Colombia';

-- Ver solo empresas
SELECT * FROM persons WHERE is_company = 1;

-- Contar registros
SELECT COUNT(*) FROM persons;
```

## Archivos Generados

- **CSV:** `output/latam_test_data.csv` - Datos de prueba en formato CSV
- **Reportes:** `target/site/serenity/index.html` - Reportes HTML de ejecución
- **BD:** `latam_qa.db` - Base de datos SQLite

## Notas Importantes

- Los tests de UI requieren conexión a internet
- Chrome debe estar instalado
- El sitio web de LATAM puede cambiar y requerir actualizaciones en los selectores
- El modo incógnito evita interferencias de cookies
- La ejecución en paralelo mejora significativamente la generación de datos

## Estructura de Carpetas Limpia

Solo se incluyen archivos necesarios para la ejecución. No hay código de prueba o comentarios innecesarios.

## Contribuciones

Este es un proyecto de prueba de concepto para LATAM Airlines.
