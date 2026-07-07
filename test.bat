@echo off
setlocal
cd /d "%~dp0"
set "OUT_DIR=%TEMP%\smart-student-alt-out"
if exist "%OUT_DIR%" rmdir /s /q "%OUT_DIR%"
mkdir "%OUT_DIR%"
javac -d "%OUT_DIR%" src\com\smartstudent\records\*.java src\com\smartstudent\records\exception\*.java src\com\smartstudent\records\formatter\*.java src\com\smartstudent\records\gui\*.java src\com\smartstudent\records\model\*.java src\com\smartstudent\records\service\*.java
if errorlevel 1 (
  echo Build failed.
  pause
  exit /b 1
)
java -cp "%OUT_DIR%" com.smartstudent.records.TestHarness
pause
