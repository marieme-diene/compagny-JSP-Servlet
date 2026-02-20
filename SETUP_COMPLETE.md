# ✅ Configuration terminée - Guide de déploiement

## 📦 Ce qui a été fait

### ✅ 1. Configuration Hibernate
Le fichier `src/main/resources/hibernate.cfg.xml` est configuré avec:
- Driver MySQL: `com.mysql.cj.jdbc.Driver`
- URL: `jdbc:mysql://localhost:3306/company_db`
- Username: `root`
- Password: `root` (à modifier si nécessaire)
- Mode: `update` (création automatique des tables)

### ✅ 2. Script SQL créé
Le fichier `database/create_database.sql` contient le script pour créer la base de données.

### ✅ 3. Scripts de build créés
- `build.bat` - Pour compiler le projet
- `package.bat` - Pour créer le fichier WAR
- `deploy.bat` - Pour déployer automatiquement sur Tomcat

## 🚀 Prochaines étapes

### Étape 1: Installer les prérequis

#### A. Java JDK
1. Télécharger depuis: https://www.oracle.com/java/technologies/downloads/
2. Installer et ajouter au PATH système
3. Vérifier: Ouvrir un nouveau terminal et taper `java -version`

#### B. Apache Maven
1. Télécharger depuis: https://maven.apache.org/download.cgi
2. Extraire dans `C:\Program Files\Apache\maven`
3. Ajouter au PATH système:
   - Variable d'environnement `MAVEN_HOME` = `C:\Program Files\Apache\maven`
   - Ajouter `%MAVEN_HOME%\bin` au PATH
4. Vérifier: Ouvrir un nouveau terminal et taper `mvn -version`

#### C. MySQL Server
1. Télécharger depuis: https://dev.mysql.com/downloads/mysql/
2. Installer et démarrer le service MySQL

#### D. Apache Tomcat
1. Télécharger depuis: https://tomcat.apache.org/download-90.cgi
2. Extraire dans un dossier (ex: `C:\apache-tomcat-9.0.xx`)

### Étape 2: Créer la base de données

**Option A: Via MySQL Command Line**
```bash
mysql -u root -p < database/create_database.sql
```

**Option B: Via MySQL Workbench**
1. Ouvrir MySQL Workbench
2. Se connecter
3. Exécuter: `CREATE DATABASE IF NOT EXISTS company_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;`

**Option C: Via ligne de commande MySQL**
```sql
mysql -u root -p
CREATE DATABASE IF NOT EXISTS company_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
EXIT;
```

### Étape 3: Modifier la configuration Hibernate (si nécessaire)

Si votre mot de passe MySQL n'est pas "root", modifier `src/main/resources/hibernate.cfg.xml`:
```xml
<property name="hibernate.connection.password">VOTRE_MOT_DE_PASSE</property>
```

### Étape 4: Compiler le projet

**Option A: Utiliser le script batch**
```bash
build.bat
```

**Option B: Utiliser Maven directement**
```bash
mvn clean compile
```

### Étape 5: Créer le fichier WAR

**Option A: Utiliser le script batch**
```bash
package.bat
```

**Option B: Utiliser Maven directement**
```bash
mvn clean package
```

Le fichier WAR sera créé dans: `target/company-1.0.war`

### Étape 6: Déployer sur Tomcat

**Option A: Utiliser le script batch**
```bash
deploy.bat
```
Le script vous demandera le chemin du dossier `webapps` de Tomcat.

**Option B: Déploiement manuel**
1. Copier `target/company-1.0.war` vers le dossier `webapps` de Tomcat
   - Exemple: `C:\apache-tomcat-9.0.xx\webapps\company.war`
2. Redémarrer Tomcat

**Option C: Via Manager de Tomcat**
1. Démarrer Tomcat
2. Accéder à: http://localhost:8080/manager/html
3. Se connecter (configurer les identifiants dans `conf/tomcat-users.xml` si nécessaire)
4. Déployer le fichier `target/company-1.0.war`

### Étape 7: Accéder à l'application

Une fois déployé et Tomcat redémarré:
```
http://localhost:8080/company
```

**Identifiants par défaut:**
- Username: `admin`
- Password: `admin`

## 📋 Checklist de vérification

- [ ] Java JDK installé (`java -version` fonctionne)
- [ ] Maven installé (`mvn -version` fonctionne)
- [ ] MySQL installé et démarré
- [ ] Base de données `company_db` créée
- [ ] Configuration Hibernate modifiée si nécessaire
- [ ] Projet compilé avec succès (`mvn clean compile`)
- [ ] WAR créé avec succès (`mvn clean package`)
- [ ] WAR déployé dans `webapps` de Tomcat
- [ ] Tomcat redémarré
- [ ] Application accessible sur http://localhost:8080/company

## 🔍 Vérification de la base de données

Après le premier démarrage de l'application, vérifier que les tables sont créées:

```sql
USE company_db;
SHOW TABLES;
```

Vous devriez voir:
- `products`
- `purchases`
- `sales`

## 📝 Notes importantes

1. **Hibernate créera automatiquement les tables** lors du premier démarrage grâce à `hibernate.hbm2ddl.auto=update`

2. **Les logs** sont disponibles dans:
   - Console (niveau INFO)
   - Fichier: `logs/company.log` (dans le répertoire de travail de Tomcat)

3. **En cas d'erreur de connexion MySQL:**
   - Vérifier que MySQL est démarré
   - Vérifier les identifiants dans `hibernate.cfg.xml`
   - Vérifier que la base de données existe

4. **Pour redémarrer Tomcat:**
   - Windows: Utiliser `shutdown.bat` puis `startup.bat` dans le dossier bin de Tomcat

## 🆘 Support

Consulter les fichiers suivants pour plus d'informations:
- `INSTALLATION.md` - Guide d'installation détaillé
- `QUICK_START.md` - Guide de démarrage rapide
- `README.md` - Documentation du projet
