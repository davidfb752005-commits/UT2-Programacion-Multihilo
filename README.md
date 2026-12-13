# UT2 - Programación Multihilo y Exclusión Mutua

Proyecto Java para la práctica UT2 (Parte I), 2.º DAM.

## Requisitos
JDK 17+ (javac y jar en PATH). Lanzadores para Windows.

## Estructura
- src/UT2/ej1..ej4: ejercicios independientes, cada uno con Main.
- bin: lanzadores .bat y destino de los JAR generados.
- memoria/GUIA_MEMORIA.md: guía para el análisis técnico.

## Ejecución
Desde la raíz, ejecutar bin\ej1.bat, bin\ej2.bat, bin\ej3.bat o bin\ej4.bat. Cada script compila su ejercicio, genera el JAR y lo ejecuta. Los JAR no se versionan: se generan en el equipo de ejecución.

## Restricciones
Solo Thread, Runnable, sleep(), join(), interrupt(), métodos y bloques synchronized. No se utilizan wait/notify, Semaphore, ReentrantLock, AtomicInteger ni clases de java.util.concurrent.

## Parámetros
Ej. 2 admite duración en ms y número de camiones (por defecto 8000 y 5). Ej. 3 ejecuta dos hilos con 10.000 transferencias de 10 € cada uno. Ej. 4 utiliza 20 zonas y 100-200 entrevistas por zona.

Antes de entregar: ejecutar los cuatro ejercicios, guardar trazas reales, completar los datos personales de la memoria y revisar los JAR generados.
