# Arquitectura - LATAM QA Automation

## 📐 Diagrama General

```
┌─────────────────────────────────────────────────────────────┐
│              LATAM QA AUTOMATION PROJECT                      │
└─────────────────────────────────────────────────────────────┘
                            │
        ┌───────────────────┼───────────────────┐
        │                   │                   │
    ┌───▼──────────┐   ┌───▼──────────┐   ┌───▼──────────┐
    │ DATA LAYER   │   │ DATABASE     │   │ UI LAYER     │
    │ (Generation) │   │ (SQLite)     │   │ (Serenity)   │
    └──────────────┘   └──────────────┘   └──────────────┘
        │                   │                   │
        └───────────────────┼───────────────────┘
                            │
                   ┌────────▼────────┐
                   │ OUTPUT (CSV)    │
                   │ REPORTS (HTML)  │
                   └─────────────────┘
```

## 🏗️ Capas de Arquitectura

### 1. DATA LAYER (Generación de Datos)

**Responsabilidad:** Generar datos validados

```
PersonDataGenerator (Core Logic)
  │
  ├─ generates
  │   ├─ IndividualPerson (via Factory)
  │   └─ CompanyPerson (via Factory)
  │
  └─ validates
      ├─ Edad (11-79)
      ├─ Documento (único, formato específico)
      ├─ Nombre+Apellido (combinación única)
      └─ Idioma (país-específico)
```

**Componentes:**
- `Person` (Interfaz)
- `AbstractPerson` (Base)
- `IndividualPerson`, `CompanyPerson` (Implementaciones)
- `PersonFactory` (Creación)
- `PersonDataGenerator` (Lógica)
- `TestDataGenerator` (Orquestación)

**Patrones:**
- Factory: Crear personas
- Singleton: DatabaseManager
- Repository: PersonRepository

### 2. DATABASE LAYER

**Responsabilidad:** Persistencia de datos

```
DatabaseManager (Singleton)
  │
  └─ connection to
      └─ latam_qa.db (SQLite)
          └─ Table: persons
              ├─ id
              ├─ first_name
              ├─ last_name
              ├─ document_id
              ├─ age
              ├─ city
              ├─ country
              ├─ language
              ├─ is_company
              └─ created_at
```

**Operaciones:**
- CREATE: Crear tabla si no existe
- INSERT: Guardar personas
- SELECT: Leer datos
- DELETE: Limpiar datos

### 3. UI LAYER (Automatización)

**Responsabilidad:** Pruebas de UI

```
Cucumber (Test Runner)
  │
  ├─ feature file
  │   └─ flight_search.feature (3 escenarios)
  │
  ├─ step definitions
  │   └─ FlightSearchSteps.java
  │       ├─ @Given (setup)
  │       ├─ @When (acciones)
  │       └─ @Then (validaciones)
  │
  └─ page objects
      ├─ LatamHomePage (búsqueda)
      └─ FlightSearchPage (resultados)
```

**Flujo:**
1. Abre LATAM.com en incógnito
2. Lee datos generados de BD
3. Ingresa datos en formulario
4. Busca vuelo
5. Verifica resultados
6. Genera reporte

## 🔄 Flujo de Datos

### Generación

```
PersonDataGenerator
    ↓ (genera)
Person (IndividualPerson | CompanyPerson)
    ↓ (persiste)
DatabaseManager ← PersonRepository
    ↓ (almacena)
latam_qa.db (tabla: persons)
    ↓ (exporta)
latam_test_data.csv
```

### Tests

```
Cucumber Runner
    ↓ (lee)
PersonRepository
    ↓ (obtiene)
latam_qa.db
    ↓ (usa en)
FlightSearchSteps
    ↓ (ejecuta)
LatamHomePage / FlightSearchPage
    ↓ (genera)
Serenity Reports (HTML)
```

## 🛡️ Aplicación de SOLID

### Single Responsibility
```
PersonDataGenerator → Generar datos
DatabaseManager → Gestionar conexión
PersonRepository → Acceder a datos
LatamHomePage → Interactuar con página
```

### Open/Closed
```
AbstractPerson (cerrado para modificación)
    ↓
IndividualPerson (abierto para extensión)
CompanyPerson (abierto para extensión)
StudentPerson (nueva extensión posible)
```

### Liskov Substitution
```
Person person = new IndividualPerson(...);  ✅
Person person = new CompanyPerson(...);     ✅
Person person = new AbstractPerson(...);    ❌ (abstracta)
```

### Interface Segregation
```
Person (solo métodos necesarios)
  ├─ getFirstName()
  ├─ getLastName()
  ├─ getDocumentId()
  ├─ getAge()
  ├─ getCity()
  ├─ getCountry()
  ├─ getLanguage()
  └─ isCompany()
```

### Dependency Inversion
```
PersonRepository (depende de abstracción)
    ↓
DatabaseManager (implementación)
    ↓ (no al revés)
```

## 🎯 Patrones de Diseño

### Factory Pattern
```
PersonFactory.createIndividualPerson(...)
    ↓
new IndividualPerson(...)

PersonFactory.createCompanyPerson(...)
    ↓
new CompanyPerson(...)
```

### Singleton Pattern
```
DatabaseManager.getInstance()
    ↓
static instance (primera vez: new)
    ↓
(siempre retorna la misma)
```

### Repository Pattern
```
PersonRepository.save(person)
PersonRepository.findAll()
PersonRepository.findByCountry(country)
PersonRepository.deleteAll()
    ↓
Abstrae la lógica de persistencia
```

## 📊 Validaciones

```
Input Data
    ↓
PersonDataGenerator.validate()
    ├─ Edad: 11 ≤ age ≤ 79
    ├─ Documento: Formato específico
    │   ├─ Empresa: Inicia "9"
    │   ├─ Menor: Inicia "11"
    │   └─ Mayor: 8-12 dígitos
    ├─ Nombre+Apellido: No repetir
    ├─ Documento: No repetir
    └─ Idioma: País-específico
    ↓
Valid Person
```

## ⚡ Concurrencia (Paralelo)

```
TestDataGenerator.generateDataInParallel(100, 4)
    ↓
ExecutorService.newFixedThreadPool(4)
    ├─ Thread 1: Registros 0-24
    ├─ Thread 2: Registros 25-49
    ├─ Thread 3: Registros 50-74
    └─ Thread 4: Registros 75-99
    ↓
synchronized(generatedPersons)
    ↓
Guardar todos sin conflictos
```

## 🔌 Dependencias

```
Maven POM
    ├─ Serenity BDD (Automatización)
    ├─ Cucumber (Scenarios)
    ├─ Selenium (WebDriver)
    ├─ SQLite (Base de datos)
    ├─ JavaFaker (Datos ficticios)
    ├─ OpenCSV (Exportación)
    └─ JUnit (Testing)
```

## 📁 Estructura Física

```
src/main/java/com/latam/qa/
├── data/                           (Generación)
│   ├── Person.java
│   ├── AbstractPerson.java
│   ├── IndividualPerson.java
│   ├── CompanyPerson.java
│   ├── PersonFactory.java
│   ├── PersonDataGenerator.java
│   └── TestDataGenerator.java
├── database/                       (Persistencia)
│   ├── DatabaseManager.java
│   └── PersonRepository.java
├── ui/pages/                       (Page Objects)
│   ├── LatamHomePage.java
│   └── FlightSearchPage.java
└── ui/steps/                       (Step Definitions)
    └── FlightSearchSteps.java

src/test/java/com/latam/qa/
├── data/
│   └── PersonDataGeneratorTest.java
└── ui/
    └── CucumberRunner.java

src/test/resources/features/
└── flight_search.feature

src/main/resources/
└── serenity/
    └── serenity.properties
```

## 🔐 Flujo de Seguridad

```
Input (Usuario)
    ↓
Validación (PersonDataGenerator)
    ↓
Sanitización (preparadas)
    ↓
BD (SQLite - local)
    ↓
Exportación (CSV)
    ↓
Sin datos sensibles
```

## 🎭 Modos de Ejecución

```
MODO 1: Secuencial
    └─ mvn exec:java ... "50 false"
       └─ ~2 min para 1000 registros

MODO 2: Paralelo
    └─ mvn exec:java ... "100 true"
       └─ ~30 seg para 1000 registros
       └─ 4 threads por defecto

MODO 3: Tests
    └─ mvn test
       └─ 3 escenarios UI
       └─ Reportes HTML

MODO 4: Reportes
    └─ mvn serenity:aggregate
       └─ Dashboard completo
```

## 📈 Escalabilidad

**Datos:**
- 100-1000 registros: Secuencial OK
- 1000+ registros: Usar paralelo
- Máximo: Limitado por RAM y BD

**Tests:**
- 3 escenarios actuales
- Extensible: Agregar más features
- Paralelo: Serenity soporta

## 🔄 Ciclo de Vida

```
1. SETUP
   └─ mvn clean install

2. GENERACIÓN
   └─ mvn exec:java ... (elige secuencial/paralelo)
   └─ Crea latam_qa.db

3. TESTS
   └─ mvn test
   └─ Lee datos de latam_qa.db
   └─ Ejecuta en LatamAirlines.com

4. REPORTES
   └─ mvn serenity:aggregate
   └─ Genera target/site/serenity/

5. EXPORTACIÓN
   └─ Exportar CSV
   └─ output/latam_test_data.csv

6. PUBLICACIÓN
   └─ git push a GitHub
```

## 💡 Decisiones de Diseño

| Decisión | Razón |
|----------|-------|
| SQLite | Sin servidor, local, simple |
| Factory Pattern | Encapsular creación |
| Singleton DB | Una conexión únicamente |
| Repository | Abstracción de persistencia |
| Serenity+Cucumber | BDD, reportes, mantenibilidad |
| Paralelo opcional | Mejor rendimiento |
| CSV exportable | Compatible con Excel |
| OOP completo | Mejor arquitectura |
| SOLID 5/5 | Mantenible y extensible |

## ✅ Principios Aplicados

✓ Separación de responsabilidades
✓ Abstracción de detalles
✓ Reutilización de código
✓ Mantenibilidad
✓ Testabilidad
✓ Escalabilidad
✓ Seguridad
✓ Documentación

---

**Arquitectura moderna, limpia y profesional.**
