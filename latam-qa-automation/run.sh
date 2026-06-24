#!/bin/bash

echo ""
echo "===== LATAM QA Automation ====="
echo ""
echo "1. Generar datos (secuencial)"
echo "2. Generar datos (paralelo)"
echo "3. Ejecutar tests automatizados"
echo "4. Generar reportes"
echo ""

read -p "Selecciona una opcion: " choice

case $choice in
    1)
        echo "Generando 50 registros..."
        mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="50 false"
        ;;
    2)
        echo "Generando 100 registros en paralelo..."
        mvn exec:java -Dexec.mainClass="com.latam.qa.data.TestDataGenerator" -Dexec.args="100 true"
        ;;
    3)
        echo "Ejecutando tests..."
        mvn test
        ;;
    4)
        echo "Generando reportes..."
        mvn serenity:aggregate
        echo "Reportes en: target/site/serenity/index.html"
        ;;
    *)
        echo "Opcion invalida"
        ;;
esac
