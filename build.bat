@echo off
chcp 65001 >nul
title DiscordBasic Builder
cd /d "%~dp0"

set MAVEN_HOME=C:\ProgramData\chocolatey\lib\maven\apache-maven-3.9.16

where /q java
if %errorlevel% neq 0 (
    echo [ERROR] Java not found. Install JDK 21 or later.
    pause
    exit /b 1
)

for /f "tokens=3" %%i in ('java -version 2^>^&1 ^| findstr /i "version"') do (
    set JAVA_VER=%%i
)
echo [OK] Java %JAVA_VER:"=%

if not exist "%MAVEN_HOME%\bin\mvn.cmd" (
    echo [ERROR] Maven not found at %MAVEN_HOME%
    echo        Install via: choco install maven
    pause
    exit /b 1
)
echo [OK] Maven 3.9.16

echo.
echo building DiscordBasic...
"%MAVEN_HOME%\bin\mvn.cmd" clean package -q

if %errorlevel% equ 0 (
    if not exist build mkdir build
    copy /Y "target\DiscordBasic.jar" "build\DiscordBasic.jar" >nul
    echo.
    echo [OK] build success - build\DiscordBasic.jar
) else (
    echo.
    echo [ERROR] build failed
)
pause
