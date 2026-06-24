# Casos de Uso - LATAM QA Automation

## Caso de Uso 1: Generar 50 registros de pasajeros

**Contexto:** QA necesita datos de prueba para ejecutar tests manuales

**Pasos:**
1. Abre terminal en la carpeta del proyecto
2. Ejecuta:
```bash
mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="50 false"
```

**Resultado:**
- Archivo: `output/latam_test_data.csv`
- Base de datos: `latam_qa.db`
- 50 registros generados y almacenados

**Verifica:**
- Abre el CSV con Excel
- Los datos están validados y sin repetidos

---

## Caso de Uso 2: Generar 1000 registros en paralelo (rápido)

**Contexto:** Necesitas muchos datos rápido para pruebas de volumen

**Pasos:**
1. Terminal en el proyecto
2. Ejecuta:
```bash
mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="1000 true"
```

**Resultado:**
- 1000 registros generados 4x más rápido
- Usa 4 threads automáticamente
- Mismo CSV y BD que el caso anterior

**Diferencia:**
- Caso 1 (secuencial): ~2 minutos para 1000
- Caso 2 (paralelo): ~30 segundos para 1000

---

## Caso de Uso 3: Ejecutar automatización de búsqueda de vuelos

**Contexto:** QA quiere ejecutar tests UI automatizados

**Pasos:**
1. Asegúrate de tener ChromeDriver descargado
2. Terminal en el proyecto
3. Ejecuta:
```bash
mvn test
```

**Resultado:**
- Se ejecutan 3 casos de prueba
- Genera reportes en HTML
- Abre navegador en incógnito automáticamente

**Ver Reportes:**
```bash
mvn serenity:aggregate
```
- Abre: `target/site/serenity/index.html`

---

## Caso de Uso 4: Integración completa (Datos + Tests)

**Contexto:** Ciclo completo de QA

**Pasos:**
1. Generar datos:
```bash
mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="100 false"
```

2. Ejecutar tests (que usan esos datos):
```bash
mvn test
```

3. Ver resultados:
```bash
mvn serenity:aggregate
```

**Flujo:**
- Datos generados → Almacenados en BD
- Tests leen datos de BD
- Usan datos en pruebas de UI
- Generan reportes

---

## Caso de Uso 5: Verificar datos en base de datos

**Contexto:** QA necesita auditar qué datos se generaron

**Opción 1 - Con cliente SQLite:**
```bash
# Descargar SQLite Browser o similar
# Abrir latam_qa.db
# Ver tabla: persons
```

**Opción 2 - Con línea de comandos:**
```bash
sqlite3 latam_qa.db "SELECT COUNT(*) FROM persons;"
sqlite3 latam_qa.db "SELECT * FROM persons LIMIT 5;"
```

**Opción 3 - Con Java:**
```java
PersonRepository repo = new PersonRepository();
List<Person> all = repo.findAll();
for (Person p : all) {
    System.out.println(p);
}
```

---

## Caso de Uso 6: Generar datos solo de empresas

**Contexto:** Quieres verificar únicamente validaciones de empresas

**Modifica TestDataGenerator.java:**
```java
public void generateData(int numberOfRecords) throws SQLException {
    for (int i = 0; i < numberOfRecords; i++) {
        Person person = dataGenerator.generateCompanyPerson(); // Solo empresas
        generatedPersons.add(person);
        personRepository.save(person);
    }
}
```

Luego ejecuta normalmente.

---

## Caso de Uso 7: Filtrar datos por país

**Contexto:** QA quiere solo pasajeros de Brasil para pruebas

**Código:**
```java
PersonRepository repo = new PersonRepository();
List<Person> brazilians = repo.findByCountry("Brasil");
```

---

## Caso de Uso 8: Limpiar BD antes de nuevas generaciones

**Contexto:** Quieres una BD limpia sin datos antiguos

**En Java:**
```java
PersonRepository repo = new PersonRepository();
repo.deleteAll(); // Borra todo
```

**O elimina el archivo:**
```bash
rm latam_qa.db  # Linux/Mac
del latam_qa.db # Windows
```

---

## Caso de Uso 9: Entender la arquitectura OOP

**Contexto:** Developer quiere aprender sobre los pilares OOP

**Lee:**
1. `src/main/java/com/latam/qa/data/Person.java` - Interfaz (Abstracción)
2. `src/main/java/com/latam/qa/data/AbstractPerson.java` - Clase base (Herencia)
3. `src/main/java/com/latam/qa/data/IndividualPerson.java` - Implementación (Polimorfismo)
4. Cada clase tiene encapsulamiento

---

## Caso de Uso 10: Entender patrones de diseño

**Contexto:** Developer quiere ver patrones en acción

**Factory Pattern:**
```
PersonFactory.createIndividualPerson(...) 
→ Retorna IndividualPerson
```

**Singleton Pattern:**
```
DatabaseManager.getInstance() 
→ Siempre la misma instancia
```

**Repository Pattern:**
```
PersonRepository.save(person)
PersonRepository.findAll()
```

---

## Caso de Uso 11: Ejecutar tests específicos

**Contexto:** Solo quieres ejecutar una prueba

```bash
# Con etiqueta Cucumber
mvn test -Dcucumber.filter.tags="@valid"
```

---

## Caso de Uso 12: Troubleshooting - ChromeDriver no funciona

**Problema:** "ChromeDriver no encontrado"

**Solución:**
1. Descargar de: https://chromedriver.chromium.org/
2. Extraer y copiar a: `C:\Users\tu-usuario\AppData\Local\Programs\ChromeDriver`
3. O agregar al PATH del sistema

---

## Caso de Uso 13: Tests fallan por cambios en LATAM.com

**Problema:** Selectores cambieron en la página

**Solución:**
1. Editar `LatamHomePage.java`
2. Actualizar XPath de elementos
3. Ejecutar nuevamente

---

## Caso de Uso 14: Publicar en GitHub

**Contexto:** Compartir proyecto con equipo

```bash
git init
git add .
git commit -m "Initial commit"
git remote add origin https://github.com/tu-usuario/latam-qa-automation.git
git push -u origin main
```

**Resultado:**
- Repositorio público compartible
- Link: `github.com/tu-usuario/latam-qa-automation`

---

## Resumen de Comandos Rápidos

| Caso | Comando |
|------|---------|
| Generar 50 datos | `mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="50 false"` |
| Generar 100 en paralelo | `mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="100 true"` |
| Tests UI | `mvn test` |
| Ver reportes | `mvn serenity:aggregate` |
| Limpiar compilación | `mvn clean` |
| Instalar dependencias | `mvn install` |
| Ver datos BD | `sqlite3 latam_qa.db "SELECT * FROM persons LIMIT 10;"` |

---

**¡Listo para empezar!**
