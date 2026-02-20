# Guide d'installation et de déploiement

## Prérequis

1. **Java JDK 8 ou supérieur**
   - Vérifier l'installation: `java -version`
   - Télécharger depuis: https://www.oracle.com/java/technologies/downloads/

2. **Apache Maven 3.6 ou supérieur**
   - Vérifier l'installation: `mvn -version`
   - Télécharger depuis: https://maven.apache.org/download.cgi
   - Ajouter Maven au PATH système

3. **MySQL Server 8.0 ou supérieur**
   - Télécharger depuis: https://dev.mysql.com/downloads/mysql/
   - Installer et démarrer le service MySQL

4. **Apache Tomcat 9.0 ou supérieur**
   - Télécharger depuis: https://tomcat.apache.org/download-90.cgi
   - Extraire l'archive dans un dossier (ex: `C:\apache-tomcat-9.0.xx`)

## Installation

### Étape 1: Créer la base de données MySQL

#### Option A: Via MySQL Command Line
```bash
mysql -u root -p < database/create_database.sql
```

#### Option B: Via MySQL Workbench
1. Ouvrir MySQL Workbench
2. Se connecter au serveur MySQL
3. Ouvrir le fichier `database/create_database.sql`
4. Exécuter le script

#### Option C: Via ligne de commande MySQL
```sql
CREATE DATABASE IF NOT EXISTS company_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### Étape 2: Configurer Hibernate

Modifier le fichier `src/main/resources/hibernate.cfg.xml` avec vos paramètres MySQL:

```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">VOTRE_MOT_DE_PASSE</property>
<property name="hibernate.connection.url">jdbc:mysql://localhost:3306/company_db?useSSL=false&amp;serverTimezone=UTC</property>
```

### Étape 3: Compiler le projet

#### Option A: Utiliser le script batch (Windows)
```bash
build.bat
```

#### Option B: Utiliser Maven directement
```bash
mvn clean compile
```

### Étape 4: Créer le package WAR

#### Option A: Utiliser le script batch (Windows)
```bash
package.bat
```

#### Option B: Utiliser Maven directement
```bash
mvn clean package
```

Le fichier WAR sera créé dans: `target/company-1.0.war`

### Étape 5: Déployer sur Tomcat

#### Option A: Utiliser le script batch (Windows)
```bash
deploy.bat
```
Le script vous demandera le chemin du dossier `webapps` de Tomcat.

#### Option B: Déploiement manuel
1. Copier le fichier `target/company-1.0.war` vers le dossier `webapps` de Tomcat
2. Renommer le fichier en `company.war` (optionnel)
3. Redémarrer Tomcat

#### Option C: Via l'interface Manager de Tomcat
1. Démarrer Tomcat
2. Accéder à: http://localhost:8080/manager/html
3. Se connecter avec les identifiants configurés dans `conf/tomcat-users.xml`
4. Dans la section "WAR file to deploy", sélectionner le fichier `target/company-1.0.war`
5. Cliquer sur "Deploy"

### Étape 6: Accéder à l'application

Une fois déployé et Tomcat redémarré, accéder à:
```
http://localhost:8080/company
```

**Identifiants par défaut:**
- Username: `admin`
- Password: `admin`

## Vérification

### Vérifier que la base de données est créée
```sql
SHOW DATABASES;
USE company_db;
SHOW TABLES;
```

### Vérifier que les tables sont créées
Hibernate créera automatiquement les tables lors du premier démarrage de l'application grâce à `hibernate.hbm2ddl.auto=update`.

### Vérifier les logs
Les logs sont disponibles dans:
- Console (niveau INFO)
- Fichier: `logs/company.log` (dans le répertoire de travail de Tomcat)

## Dépannage

### Erreur: "Maven n'est pas reconnu"
- Vérifier que Maven est installé: `mvn -version`
- Ajouter Maven au PATH système

### Erreur de connexion à la base de données
- Vérifier que MySQL est démarré
- Vérifier les identifiants dans `hibernate.cfg.xml`
- Vérifier que la base de données `company_db` existe

### Erreur 404 lors de l'accès à l'application
- Vérifier que Tomcat est démarré
- Vérifier que le WAR est déployé dans `webapps`
- Vérifier l'URL: http://localhost:8080/company (remplacer "company" par le nom du WAR)

### Les tables ne sont pas créées
- Vérifier les logs de Tomcat pour les erreurs Hibernate
- Vérifier que la base de données existe
- Vérifier les permissions MySQL de l'utilisateur

## Structure des fichiers après compilation

```
company/
├── target/
│   ├── company-1.0.war          # Fichier WAR à déployer
│   └── classes/                 # Classes compilées
├── database/
│   └── create_database.sql      # Script de création de la base
└── ...
```
