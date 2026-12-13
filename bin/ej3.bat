@echo off
cd /d "%~dp0.."
if not exist bin\classes mkdir bin\classes
javac -encoding UTF-8 -d bin\classes src\UT2\ej3\Main.java
if errorlevel 1 exit /b 1
jar --create --file bin\ej3.jar --main-class UT2.ej3.Main -C bin\classes UT2\ej3
java -jar bin\ej3.jar
