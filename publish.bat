@echo off
set "JAVA_HOME=C:\Program Files\BellSoft\LibericaJDK-21-Full"
set "JPACKAGE=%JAVA_HOME%\bin\jpackage.exe"
set "VERSION=1.0.0"

echo Building JAR...
if not exist "dist" mkdir dist
"%JAVA_HOME%\bin\jar.exe" --create --file dist\ScientificCalculator.jar --main-class com.scientificcalculator.ScientificCalculatorApp -C bin .

echo Packaging into App Image...
"%JPACKAGE%" ^
  --verbose ^
  --type app-image ^
  --input dist ^
  --dest output ^
  --name "ScientificCalculator" ^
  --main-jar ScientificCalculator.jar ^
  --main-class com.scientificcalculator.ScientificCalculatorApp ^
  --app-version %VERSION% ^
  --vendor "StudentProject" ^
  --module-path "%JAVA_HOME%\jmods" ^
  --add-modules javafx.controls > package_log.txt 2>&1

type package_log.txt
echo Done! Output log in package_log.txt
pause
