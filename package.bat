@echo off
echo ========================================
echo Création du fichier WAR pour déploiement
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

echo Création du package WAR...
call mvn clean package

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERREUR lors de la création du package
    pause
    exit /b 1
)

echo.
echo ========================================
echo Package créé avec succès!
echo ========================================
echo.
echo Le fichier WAR se trouve dans: target\company-1.0.war
echo.
echo Pour déployer sur Tomcat:
echo 1. Copiez le fichier target\company-1.0.war vers le dossier webapps de Tomcat
echo 2. Redémarrez Tomcat
echo 3. Accédez à: http://localhost:8080/company
echo.
pause
