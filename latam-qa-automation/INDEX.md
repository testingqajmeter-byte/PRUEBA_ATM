# 📚 Índice Completo del Proyecto LATAM QA Automation

## 📖 Documentación (Lee en este orden)

1. **[README.md](README.md)** ⭐ START HERE
   - Visión general del proyecto
   - Requisitos previos
   - Instrucciones básicas

2. **[QUICK_START.md](QUICK_START.md)** ⚡ MÁS RÁPIDO
   - Inicio en 5 minutos
   - Comandos directos
   - Scripts de ejecución

3. **[RESUMEN.md](RESUMEN.md)** 📋 EJECUTIVO
   - Qué se creó y por qué
   - Características principales
   - Archivos generados

4. **[ARQUITECTURA.md](ARQUITECTURA.md)** 🏗️ TÉCNICO
   - Diagrama de capas
   - Flujos de datos
   - Patrones implementados

5. **[SOLID_PATTERNS.md](SOLID_PATTERNS.md)** 🎯 TEORÍA
   - Cada principio SOLID explicado
   - Patrones de diseño
   - Ejemplos de código

6. **[CASOS_DE_USO.md](CASOS_DE_USO.md)** 💼 PRÁCTICA
   - 14 casos reales
   - Comandos específicos
   - Solución de problemas

7. **[COMANDOS.md](COMANDOS.md)** ⌨️ REFERENCIA
   - Hoja de trucos
   - Comandos frecuentes
   - Tabla resumen

8. **[PUBLICATION.md](PUBLICATION.md)** 🐙 GITHUB
   - Publicar repositorio
   - Pasos exactos
   - URLs finales

9. **[VERIFICACION.md](VERIFICACION.md)** ✅ CHECKLIST
   - Todo lo implementado
   - Requisitos cumplidos
   - Validación final

---

## 📂 Estructura de Carpetas

```
latam-qa-automation/
│
├── 📄 Documentación
│   ├── README.md                  ✓ Principal
│   ├── QUICK_START.md             ✓ Rápido
│   ├── RESUMEN.md                 ✓ Ejecutivo
│   ├── ARQUITECTURA.md            ✓ Técnico
│   ├── SOLID_PATTERNS.md          ✓ Teoría
│   ├── CASOS_DE_USO.md            ✓ Ejemplos
│   ├── COMANDOS.md                ✓ Referencia
│   ├── PUBLICATION.md             ✓ GitHub
│   ├── VERIFICACION.md            ✓ Checklist
│   └── INDEX.md                   ✓ Este archivo
│
├── ⚙️ Configuración
│   ├── pom.xml                    ✓ Maven dependencies
│   ├── application.properties     ✓ Config app
│   ├── .gitignore                 ✓ Git excludes
│   ├── run.bat                    ✓ Script Windows
│   └── run.sh                     ✓ Script Linux/Mac
│
├── 📦 Código Principal
│   └── src/main/java/com/latam/qa/
│       ├── data/
│       │   ├── Person.java                    (Interfaz)
│       │   ├── AbstractPerson.java            (Base abstracta)
│       │   ├── IndividualPerson.java          (Persona física)
│       │   ├── CompanyPerson.java             (Empresa)
│       │   ├── PersonFactory.java             (Factory Pattern)
│       │   ├── PersonDataGenerator.java       (Generador)
│       │   └── TestDataGenerator.java         (Orquestador)
│       │
│       ├── database/
│       │   ├── DatabaseManager.java           (Singleton Pattern)
│       │   └── PersonRepository.java          (Repository Pattern)
│       │
│       ├── ui/pages/
│       │   ├── LatamHomePage.java             (Page Object)
│       │   └── FlightSearchPage.java          (Page Object)
│       │
│       ├── ui/steps/
│       │   └── FlightSearchSteps.java         (Step Definitions)
│       │
│       └── util/
│           └── EmailService.java              (Email - Bonus)
│
├── 🧪 Tests
│   ├── src/test/java/com/latam/qa/
│   │   ├── data/
│   │   │   └── PersonDataGeneratorTest.java   (Tests unitarios)
│   │   │
│   │   └── ui/
│   │       └── CucumberRunner.java            (Test runner)
│   │
│   └── src/test/resources/features/
│       └── flight_search.feature              (Gherkin scenarios)
│
├── 🔧 Recursos
│   └── src/main/resources/
│       └── serenity/
│           └── serenity.properties            (Config Serenity)
│
└── 📤 Salida
    ├── output/                                (Datos generados)
    │   └── latam_test_data.csv               (CSV con datos)
    ├── latam_qa.db                           (Base de datos SQLite)
    └── target/
        └── site/serenity/
            └── index.html                     (Reportes Serenity)
```

---

## 🗂️ Archivos por Funcionalidad

### PARTE 1: Generación de Datos

```
CORE
├── Person.java                  (Interfaz - Abstracción)
├── AbstractPerson.java          (Clase base - Herencia)
├── IndividualPerson.java        (Subclase - Polimorfismo)
└── CompanyPerson.java           (Subclase - Polimorfismo)

FACTORY PATTERN
└── PersonFactory.java

GENERADOR
├── PersonDataGenerator.java     (Lógica de validación)
└── TestDataGenerator.java       (Orquestación + Paralelo)

TESTS
└── PersonDataGeneratorTest.java
```

### PARTE 2: Automatización de UI

```
PAGE OBJECTS
├── LatamHomePage.java
└── FlightSearchPage.java

STEP DEFINITIONS
└── FlightSearchSteps.java

FEATURES
└── flight_search.feature

RUNNER
└── CucumberRunner.java
```

### Infraestructura

```
PERSISTENCIA
├── DatabaseManager.java         (Singleton)
└── PersonRepository.java        (Repository)

CONFIGURACIÓN
├── pom.xml
├── application.properties
├── serenity.properties
└── .gitignore

SCRIPTS
├── run.bat
└── run.sh

EMAIL (BONUS)
└── EmailService.java
```

---

## 🎓 Aprendizaje por Archivo

### Si quieres aprender sobre...

**OOP - Encapsulamiento**
→ Abre: `AbstractPerson.java`

**OOP - Abstracción**
→ Abre: `Person.java`

**OOP - Herencia**
→ Abre: `IndividualPerson.java`, `CompanyPerson.java`

**OOP - Polimorfismo**
→ Busca: método `isCompany()` en ambas subclases

**Factory Pattern**
→ Abre: `PersonFactory.java`

**Singleton Pattern**
→ Abre: `DatabaseManager.java`

**Repository Pattern**
→ Abre: `PersonRepository.java`

**SOLID - Single Responsibility**
→ Abre: cualquier archivo (cada uno tiene una responsabilidad)

**SOLID - Open/Closed**
→ Abre: `AbstractPerson.java` (abierto para extensión)

**SOLID - Liskov Substitution**
→ Abre: `PersonFactory.java` (usa indistintamente)

**SOLID - Interface Segregation**
→ Abre: `Person.java` (interfaz pequeña)

**SOLID - Dependency Inversion**
→ Abre: `PersonRepository.java` (depende de abstracciones)

**Cucumber/Gherkin**
→ Abre: `flight_search.feature`

**Serenity**
→ Abre: `FlightSearchSteps.java`, `serenity.properties`

**Generación de datos**
→ Abre: `PersonDataGenerator.java`

**Paralelo**
→ Abre: método `generateDataInParallel()` en `TestDataGenerator.java`

**Base de datos**
→ Abre: `DatabaseManager.java`, `PersonRepository.java`

**Exportación a CSV**
→ Abre: método `exportToCSV()` en `TestDataGenerator.java`

---

## 🚀 Comandos Rápidos por Función

| Quiero... | Archivo | Comando |
|-----------|---------|---------|
| Generar datos | - | `mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="50 false"` |
| Tests | CucumberRunner | `mvn test` |
| Reportes | - | `mvn serenity:aggregate` |
| Ver BD | - | `sqlite3 latam_qa.db "SELECT COUNT(*) FROM persons;"` |
| Ver CSV | - | `cat output/latam_test_data.csv` |
| Compilar | pom.xml | `mvn clean install` |
| Limpiar | - | `mvn clean` |

---

## ✨ Características Implementadas

### ✅ Parte 1: Datos
- [x] OOP - 4 pilares
- [x] SOLID - 5 principios
- [x] Patrones - 3 patrones
- [x] BD - SQLite
- [x] CSV - Exportación
- [x] Paralelo - Opcional
- [x] Email - Estructura

### ✅ Parte 2: Automatización
- [x] Serenity
- [x] Cucumber
- [x] 3 casos de prueba
- [x] POM
- [x] Incógnito
- [x] Reportes

---

## 📊 Estadísticas del Proyecto

```
Archivos de código:        13
Archivos de tests:         2
Archivos de configuración: 5
Documentación:             9
Scripts:                   2
Total:                     31 archivos

Líneas de código:          ~1500
Clases:                    10+
Interfaces:                1
Patrones:                  3
Principios SOLID:          5/5
Casos de prueba:           3
```

---

## 📝 Próximos Pasos

### 1️⃣ Primero
- Leer: `README.md`
- Requisitos: Java 11+, Maven

### 2️⃣ Segundo
- Ejecutar: `mvn clean install`

### 3️⃣ Tercero
- Generar datos: `mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="50 false"`

### 4️⃣ Cuarto
- Ver resultados: `cat output/latam_test_data.csv`

### 5️⃣ Quinto
- Tests: `mvn test`

### 6️⃣ Sexto
- Reportes: `mvn serenity:aggregate`

### 7️⃣ Séptimo
- Publicar: Ver `PUBLICATION.md`

---

## 🔗 Relaciones entre Archivos

```
TestDataGenerator.java
    ├─→ PersonDataGenerator.java
    ├─→ PersonFactory.java
    ├─→ PersonRepository.java
    └─→ DatabaseManager.java
        └─→ latam_qa.db

FlightSearchSteps.java
    ├─→ TestDataGenerator.java
    ├─→ LatamHomePage.java
    └─→ FlightSearchPage.java

flight_search.feature
    └─→ FlightSearchSteps.java

CucumberRunner.java
    └─→ flight_search.feature
```

---

## 🎁 Bonus Implementados

- ✅ BD persistente
- ✅ Gestión de datos (limpiar, filtrar)
- ✅ CSV exportable
- ✅ 5 SOLID (no solo 2)
- ✅ 3 Patrones (Factory, Singleton, Repository)
- ✅ Ejecución paralela
- ✅ Email (estructura)
- ✅ Tests unitarios

---

## 💾 Para Guardar

**Guarda estos links:**
```
Código: latam-qa-automation/
Datos: output/latam_test_data.csv
BD: latam_qa.db
Reportes: target/site/serenity/index.html
```

---

## ❓ Preguntas Frecuentes

**¿Dónde está la documentación principal?**
→ README.md

**¿Cómo inicio rápido?**
→ QUICK_START.md

**¿Cómo ejecuto?**
→ COMANDOS.md

**¿Dónde está el código de datos?**
→ src/main/java/com/latam/qa/data/

**¿Dónde están los tests?**
→ src/test/java/com/latam/qa/

**¿Cómo publico en GitHub?**
→ PUBLICATION.md

**¿Qué patrones se usaron?**
→ SOLID_PATTERNS.md

**¿Cuál es la arquitectura?**
→ ARQUITECTURA.md

---

**¡Proyecto completamente documentado y listo para usar!** 🎉
