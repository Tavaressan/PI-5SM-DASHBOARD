@echo off
setlocal
set "SCRIPT_DIR=%~dp0"
if "%SCRIPT_DIR:~-1%"=="\" set "SCRIPT_DIR=%SCRIPT_DIR:~0,-1%"

if "%DOCKER_TTY%"=="" (
  set "DOCKER_TTY=-it"
)

echo Running Gradle task inside Docker container...
docker run --rm %DOCKER_TTY% ^
  -v "%SCRIPT_DIR%:/app" ^
  -v "gradle-user-home:/home/gradle/.gradle" ^
  -w /app ^
  gradle:8.9-jdk17 ^
  gradle %*
endlocal
