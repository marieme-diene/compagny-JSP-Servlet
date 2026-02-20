@echo off
echo ========================================
echo Déploiement sur Tomcat
echo ========================================
echo.

REM Vérifier si Maven est installé
where mvn >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo ERREUR: Maven n'est pas installé ou n'est pas dans le PATH
    pause
    exit /b 1
)

REM Demander le chemin de Tomcat
set /p TOMCAT_HOME="Entrez le chemin du dossier webapps de Tomcat (ex: C:\apache-tomcat-9.0.xx\webapps): "

if not exist "%TOMCAT_HOME%" (
    echo ERREUR: Le dossier spécifié n'existe pas: %TOMCAT_HOME%
    pause
    exit /b 1
)

echo.
echo Création du package WAR...
call mvn clean package

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERREUR lors de la création du package
    pause
    exit /b 1
)

echo.
echo Copie du fichier WAR vers Tomcat...
copy /Y target\company-1.0.war "%TOMCAT_HOME%\company.war"

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERREUR lors de la copie du fichier
    pause
    exit /b 1
)

echo.
echo ========================================
echo Déploiement réussi!
echo ========================================
echo.
echo Le fichier WAR a été copié vers: %TOMCAT_HOME%\company.war
echo.
echo IMPORTANT: Redémarrez Tomcat pour que les changements prennent effet
echo.
echo Une fois Tomcat redémarré, accédez à: http://localhost:8080/company
echo.
pause
