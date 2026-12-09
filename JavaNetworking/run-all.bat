@echo off
setlocal
cd /d "%~dp0"

where javac >nul 2>nul
if errorlevel 1 (
    echo javac was not found. Install JDK and configure PATH.
    exit /b 1
)

javac *.java
if errorlevel 1 exit /b 1

echo Running InetAddressDemo...
java InetAddressDemo

echo.
echo Running URLDemo...
java URLDemo

echo.
echo Running URLConnectionDemo...
java URLConnectionDemo

echo.
echo Running NetworkDemo...
java NetworkDemo
