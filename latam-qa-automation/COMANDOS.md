# Referencia Rápida de Comandos

## 🚀 GENERAR DATOS

**50 registros (secuencial):**
```bash
mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="50 false"
```

**100 registros (4 threads paralelos):**
```bash
mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="100 true"
```

**Personalizado (N registros, paralelo/secuencial):**
```bash
mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="N true/false"
```

**Resultado:** `output/latam_test_data.csv` + `latam_qa.db`

---

## 🧪 EJECUTAR TESTS

**Todos los tests:**
```bash
mvn test
```

**Tests específicos:**
```bash
mvn test -Dtest=PersonDataGeneratorTest
```

**Con salida detallada:**
```bash
mvn test -X
```

---

## 📊 REPORTES

**Generar reportes Serenity:**
```bash
mvn serenity:aggregate
```

**Ubicación:** `target/site/serenity/index.html`

**Abrir reportes (Windows):**
```bash
start target/site/serenity/index.html
```

**Abrir reportes (Linux):**
```bash
xdg-open target/site/serenity/index.html
```

**Abrir reportes (Mac):**
```bash
open target/site/serenity/index.html
```

---

## 🔧 COMPILACIÓN Y BUILD

**Limpiar y compilar:**
```bash
mvn clean install
```

**Solo compilar:**
```bash
mvn compile
```

**Limpiar archivos generados:**
```bash
mvn clean
```

**Skip tests durante build:**
```bash
mvn clean install -DskipTests
```

---

## 📁 BASE DE DATOS

**Ver todos los datos:**
```bash
sqlite3 latam_qa.db "SELECT * FROM persons;"
```

**Contar registros:**
```bash
sqlite3 latam_qa.db "SELECT COUNT(*) FROM persons;"
```

**Ver datos de un país:**
```bash
sqlite3 latam_qa.db "SELECT * FROM persons WHERE country = 'Colombia';"
```

**Ver solo empresas:**
```bash
sqlite3 latam_qa.db "SELECT * FROM persons WHERE is_company = 1;"
```

**Exportar a CSV desde BD:**
```bash
sqlite3 -header -csv latam_qa.db "SELECT * FROM persons;" > export.csv
```

**Limpiar BD:**
```bash
rm latam_qa.db
```

---

## 📝 CSV Y ARCHIVOS

**Ver CSV generado:**
```bash
cat output/latam_test_data.csv
```

**Contar líneas en CSV:**
```bash
wc -l output/latam_test_data.csv
```

**Ver primeras 5 líneas:**
```bash
head -5 output/latam_test_data.csv
```

---

## 🐙 GIT Y GITHUB

**Inicializar repositorio:**
```bash
git init
```

**Agregar todos los archivos:**
```bash
git add .
```

**Commit inicial:**
```bash
git commit -m "Initial commit"
```

**Agregar remoto (reemplaza URL):**
```bash
git remote add origin https://github.com/tu-usuario/latam-qa-automation.git
```

**Cambiar a rama main:**
```bash
git branch -M main
```

**Subir a GitHub:**
```bash
git push -u origin main
```

**Ver estado:**
```bash
git status
```

**Ver log:**
```bash
git log --oneline
```

---

## 🔍 DIAGNOSTICO

**Ver versión Maven:**
```bash
mvn --version
```

**Ver versión Java:**
```bash
java -version
```

**Ver dependencias:**
```bash
mvn dependency:tree
```

**Generar dependencies report:**
```bash
mvn site:site
```

---

## 📦 DEPENDENCIAS

**Actualizar todas las dependencias:**
```bash
mvn versions:use-latest-versions
```

**Verificar vulnerabilidades:**
```bash
mvn dependency-check:check
```

---

## ⚡ SCRIPTS INTERACTIVOS

**Windows (menú):**
```bash
run.bat
```

**Linux/Mac (menú):**
```bash
chmod +x run.sh
./run.sh
```

---

## 💾 RESPALDAR DATOS

**Copiar BD antes de limpiar:**
```bash
cp latam_qa.db latam_qa_backup.db
```

**Copiar CSV generado:**
```bash
cp output/latam_test_data.csv output/latam_test_data_backup.csv
```

---

## 🔐 SEGURIDAD

**Verificar .gitignore:**
```bash
git check-ignore -v *
```

**Ver archivos que se van a subir:**
```bash
git ls-files
```

---

## 🐛 DEBUG

**Ejecutar con debug:**
```bash
mvn -X test
```

**Verbose output:**
```bash
mvn -e test
```

---

## 📚 AYUDA

**Help de Maven:**
```bash
mvn help:active-profiles
```

**Ver plugins disponibles:**
```bash
mvn help:describe
```

---

## ⏱️ TIEMPO DE EJECUCIÓN

**Medir tiempo de generación de datos:**
```bash
time mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="100 false"
```

**Comparar secuencial vs paralelo:**
```bash
time mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="100 false"
time mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="100 true"
```

---

## 📋 TAREAS COMUNES

| Tarea | Comando |
|-------|---------|
| Setup inicial | `mvn clean install` |
| Generar 50 datos | `mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="50 false"` |
| Generar 100 paralelo | `mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="100 true"` |
| Tests | `mvn test` |
| Reportes | `mvn serenity:aggregate` |
| Ver BD | `sqlite3 latam_qa.db "SELECT COUNT(*) FROM persons;"` |
| Ver CSV | `head -10 output/latam_test_data.csv` |
| Git commit | `git add . && git commit -m "message"` |
| Git push | `git push origin main` |
| Limpiar | `mvn clean` |

---

**¡Copiar y pegar fácilmente!**
