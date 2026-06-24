# Principios SOLID Implementados

## 1. Single Responsibility Principle (SRP)

Cada clase tiene una única responsabilidad:

- **PersonDataGenerator:** Solo genera datos
- **DatabaseManager:** Solo gestiona la conexión a BD
- **PersonRepository:** Solo accede a datos
- **LatamHomePage:** Solo interactúa con la página de inicio
- **FlightSearchPage:** Solo interactúa con resultados de búsqueda

## 2. Open/Closed Principle (OCP)

Las clases están abiertas para extensión pero cerradas para modificación:

- La interfaz `Person` permite agregar nuevos tipos de personas sin modificar código existente
- Se pueden crear `StudentPerson`, `SeniorPerson` extendiendo `AbstractPerson` sin cambiar el generador

## 3. Liskov Substitution Principle (LSP)

Las subclases pueden reemplazar a la clase base:

- `IndividualPerson` e `CompanyPerson` pueden usarse donde se espera `AbstractPerson`
- Ambas implementan correctamente el contrato de `Person`

```java
Person person1 = new IndividualPerson(...);  // Válido
Person person2 = new CompanyPerson(...);     // Válido
```

## 4. Interface Segregation Principle (ISP)

Interfaz específica sin métodos innecesarios:

- `Person` define solo métodos necesarios
- Las clases no están forzadas a implementar métodos que no necesitan

## 5. Dependency Inversion Principle (DIP)

Las dependencias apuntan hacia abstracciones:

```java
PersonRepository {
    private final DatabaseManager dbManager;  // Inyección de dependencia
    
    public void save(Person person) {
        // Usa la interfaz Person, no la implementación concreta
    }
}
```

# Patrones de Diseño Implementados

## 1. Factory Pattern
**Ubicación:** `PersonFactory.java`

Responsabilidad: Crear instancias de `Person` sin exponer la lógica de creación

```java
Person individual = PersonFactory.createIndividualPerson(...);
Person company = PersonFactory.createCompanyPerson(...);
```

## 2. Singleton Pattern
**Ubicación:** `DatabaseManager.java`

Responsabilidad: Garantizar una única instancia de conexión a BD

```java
DatabaseManager db = DatabaseManager.getInstance();  // Siempre la misma instancia
```

## 3. Repository Pattern
**Ubicación:** `PersonRepository.java`

Responsabilidad: Abstraer el acceso a datos

```java
repository.save(person);
List<Person> persons = repository.findAll();
```

# Ejecución Paralela

**Ubicación:** `TestDataGenerator.generateDataInParallel()`

Utiliza `ExecutorService` para ejecutar la generación en múltiples threads:

```java
ExecutorService executorService = Executors.newFixedThreadPool(4);
// Divide el trabajo entre 4 threads
// Mejora significativamente el tiempo de generación
```

# Almacenamiento en BD

**Tecnología:** SQLite (sin configuración necesaria)

**Ventajas:**
- Sin servidor externo
- Archivo local: `latam_qa.db`
- Compatible con JDBC
- Gestión de transacciones

**Métodos de Repository:**
- `save(Person)` - Guarda una persona
- `findAll()` - Obtiene todas las personas
- `findByCountry(String)` - Busca por país
- `deleteAll()` - Limpia todos los datos

# Exportación a CSV

**Ubicación:** `TestDataGenerator.exportToCSV()`

Genera archivo separado por comas con:
- Headers: FirstName, LastName, Age, DocumentID, City, Country, Language
- Formato estándar CSV para uso en otras herramientas
- Ubicación: `output/latam_test_data.csv`
