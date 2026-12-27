@echo off
setlocal
cd /d "%~dp0"
chcp 65001 >nul
set "JAVA=java.exe"
if exist "%ProgramFiles%\Visual Paradigm 18.1\jre\bin\java.exe" set "JAVA=%ProgramFiles%\Visual Paradigm 18.1\jre\bin\java.exe"
"%JAVA%" -Dfile.encoding=UTF-8 -jar University.jar %*
if not "%~1"=="--no-pause" pause

