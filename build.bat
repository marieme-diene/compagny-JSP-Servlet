@echo off
echo ========================================
echo Compilation du projet Company
echo ========================================
echo.

REM Vérifier si Maven est installé
where mvn >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo ERREUR: Maven n'est pas installé ou n'est pas dans le PATH
    echo.
    echo Veuillez installer Maven depuis: https://maven.apache.org/download.cgi
    echo Ou ajouter Maven au PATH système
    pause
    exit /b 1
)

echo Nettoyage et compilation...
call mvn clean compile

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERREUR lors de la compilation
    pause
    exit /b 1
)

echo.
echo ========================================
echo Compilation réussie!
echo ========================================
pause
