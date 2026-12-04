@echo off
title AI Tourism Planner - Server
set "JAVA_HOME=C:\Users\ASUS-USER\.jdks\openjdk-21.0.2"
set "PATH=%JAVA_HOME%\bin;C:\Users\ASUS-USER\AppData\Local\Programs\IntelliJ IDEA 2026.3\plugins\maven-plugin\lib\maven3\bin;%PATH%"

echo ==================================================
echo   AI Tourism Planner basladilir...
echo   Server acilandan sonra brauzerde: http://localhost:8080
echo ==================================================

cd /d "%~dp0"
start "" http://localhost:8080
call mvn spring-boot:run
pause
