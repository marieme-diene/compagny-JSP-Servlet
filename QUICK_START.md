# Guide de démarrage rapide

## ⚡ Étapes rapides

### 1. Installer Maven (si pas déjà installé)

**Windows:**
1. Télécharger Maven depuis: https://maven.apache.org/download.cgi
2. Extraire dans `C:\Program Files\Apache\maven`
3. Ajouter au PATH système:
   - Variable: `MAVEN_HOME` = `C:\Program Files\Apache\maven`
   - Ajouter à PATH: `%MAVEN_HOME%\bin`
4. Redémarrer le terminal
5. Vérifier: `mvn -version`

**Alternative avec Chocolatey:**
```powershell
choco install maven
```

### 2. Créer la base de données MySQL

```sql
CREATE DATABASE IF NOT EXISTS company_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Ou exécuter le script:
```bash
mysql -u root -p < database/create_database.sql
```

### 3. Configurer Hibernate

Éditer `src/main/resources/hibernate.cfg.xml`:
- Modifier `username` et `password` si nécessaire
- Vérifier l'URL de connexion MySQL

### 4. Compiler et créer le WAR

```bash
mvn clean package
```

Le fichier WAR sera dans: `target/company-1.0.war`

### 5. Déployer sur Tomcat

**Méthode 1: Copie manuelle**
1. Copier `target/company-1.0.war` vers `C:\apache-tomcat-9.0.xx\webapps\`
2. Redémarrer Tomcat

**Méthode 2: Utiliser le script**
```bash
deploy.bat
```

### 6. Accéder à l'application

```
http://localhost:8080/company
```

**Identifiants:** admin / admin

## 📋 Checklist

- [ ] Java JDK installé (`java -version`)
- [ ] Maven installé (`mvn -version`)
- [ ] MySQL installé et démarré
- [ ] Base de données `company_db` créée
- [ ] Hibernate configuré (`hibernate.cfg.xml`)
- [ ] Projet compilé (`mvn clean package`)
- [ ] WAR déployé sur Tomcat
- [ ] Tomcat démarré
- [ ] Application accessible sur http://localhost:8080/company

## 🔧 Commandes utiles

```bash
# Compiler uniquement
mvn clean compile

# Créer le WAR
mvn clean package

# Exécuter les tests
mvn test

# Nettoyer le projet
mvn clean
```

## 🐛 Problèmes courants

**Maven non trouvé:**
- Vérifier le PATH système
- Redémarrer le terminal après installation

**Erreur de connexion MySQL:**
- Vérifier que MySQL est démarré
- Vérifier les identifiants dans `hibernate.cfg.xml`

**404 sur l'application:**
- Vérifier que le WAR est dans `webapps`
- Vérifier le nom du WAR (doit correspondre à l'URL)
- Redémarrer Tomcat
