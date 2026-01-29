@echo off
set "JAVA_HOME=C:\Program Files\BellSoft\LibericaJDK-21-Full"
set "PATH=%JAVA_HOME%\bin;%PATH%"

echo Using JDK: %JAVA_HOME%

if not exist "bin" mkdir bin

echo Compiling...
javac --add-modules javafx.controls -d bin src/com/scientificcalculator/model/CalculatorModel.java src/com/scientificcalculator/controller/CalculatorController.java src/com/scientificcalculator/ScientificCalculatorApp.java

echo Copying resources...
copy src\styles.css bin\styles.css > nul

echo Running...
java --add-modules javafx.controls -cp bin com.scientificcalculator.ScientificCalculatorApp
pause
