@echo off
cd /d "%~dp0.."
if not exist bin\classes mkdir bin\classes
javac -encoding UTF-8 -d bin\classes src\UT2\ej2\Main.java
if errorlevel 1 exit /b 1
jar --create --file bin\ej2.jar --main-class UT2.ej2.Main -C bin\classes UT2\ej2
java -jar bin\ej2.jar %*
