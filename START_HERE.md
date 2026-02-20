# 🚀 GUIDE DE DÉMARRAGE RAPIDE

## Pour voir votre application, suivez ces étapes :

### ⚠️ PRÉREQUIS (À installer si pas déjà fait)

1. **Java JDK 8+** 
   - Télécharger : https://www.oracle.com/java/technologies/downloads/
   - Installer et ajouter au PATH

2. **Apache Maven 3.6+**
   - Télécharger : https://maven.apache.org/download.cgi
   - Extraire et ajouter au PATH

3. **MySQL Server 8.0+**
   - Télécharger : https://dev.mysql.com/downloads/mysql/
   - Installer et démarrer le service

4. **Apache Tomcat 9+**
   - Télécharger : https://tomcat.apache.org/download-90.cgi
   - Extraire dans un dossier (ex: `C:\apache-tomcat-9.0.xx`)

---

## 📋 ÉTAPES POUR DÉMARRER

### 1️⃣ Créer la base de données MySQL

**Via MySQL Workbench (Recommandé) :**
1. Ouvrir MySQL Workbench
2. Se connecter
3. Exécuter cette commande :
   ```sql
   CREATE DATABASE IF NOT EXISTS company_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

**Via ligne de commande :**
```bash
mysql -u root -p
```
Puis :
```sql
CREATE DATABASE IF NOT EXISTS company_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
EXIT;
```

---

### 2️⃣ Vérifier la configuration MySQL

Ouvrir le fichier : `src/main/resources/hibernate.cfg.xml`

Vérifier/modifier si nécessaire :
- **Username** : `root` (ou votre utilisateur MySQL)
- **Password** : `root` (ou votre mot de passe MySQL)
- **URL** : `localhost:3306` (si MySQL est sur un autre serveur, modifier)

---

### 3️⃣ Compiler et créer le WAR

**Ouvrir un terminal dans le dossier du projet** et exécuter :

```bash
mvn clean package
```

**OU utiliser le script batch :**
```bash
package.bat
```

Le fichier `company-1.0.war` sera créé dans le dossier `target/`

---

### 4️⃣ Déployer sur Tomcat

**Méthode simple :**
1. Copier le fichier `target/company-1.0.war`
2. Le coller dans le dossier `webapps` de Tomcat
   - Exemple : `C:\apache-tomcat-9.0.xx\webapps\company.war`
3. (Optionnel) Renommer en `company.war` pour une URL plus simple

**OU utiliser le script :**
```bash
deploy.bat
```

---

### 5️⃣ Démarrer Tomcat

1. Ouvrir un terminal dans le dossier `bin` de Tomcat
2. Exécuter :
   ```bash
   startup.bat
   ```
   OU double-cliquer sur `startup.bat`

3. Attendre que Tomcat démarre (vous verrez "Server startup" dans la console)

4. Vérifier que Tomcat fonctionne : http://localhost:8080

---

### 6️⃣ Accéder à votre application

**URL :**
```
http://localhost:8080/company
```

**Identifiants :**
- Username : `admin`
- Password : `admin`

---

## ✅ VÉRIFICATIONS

### Vérifier que tout fonctionne :

1. **Tomcat démarre** → http://localhost:8080 affiche la page d'accueil Tomcat
2. **Application accessible** → http://localhost:8080/company affiche la page de connexion
3. **Connexion réussie** → Vous voyez la page d'accueil avec les menus
4. **Base de données** → Les tables sont créées automatiquement au premier démarrage

### Vérifier les tables MySQL :

```sql
USE company_db;
SHOW TABLES;
```

Vous devriez voir : `products`, `purchases`, `sales`

---

## 🐛 PROBLÈMES COURANTS

### "Maven non trouvé"
- Installer Maven et l'ajouter au PATH système
- Redémarrer le terminal

### "Erreur de connexion MySQL"
- Vérifier que MySQL est démarré (Services Windows)
- Vérifier les identifiants dans `hibernate.cfg.xml`
- Vérifier que la base `company_db` existe

### "404 Not Found"
- Vérifier que le WAR est dans `webapps`
- Vérifier le nom du WAR (doit correspondre à l'URL)
- Redémarrer Tomcat

### "Tables non créées"
- Vérifier les logs de Tomcat (console)
- Vérifier les permissions MySQL
- Vérifier que la base de données existe

---

## 📞 AIDE

Consultez les fichiers suivants :
- `DEMARRER_APPLICATION.md` - Guide détaillé
- `QUICK_START.md` - Démarrage rapide
- `INSTALLATION.md` - Guide d'installation complet
- `SETUP_COMPLETE.md` - Configuration terminée

---

## 🎯 RÉSUMÉ DES COMMANDES

```bash
# 1. Créer la base de données (dans MySQL)
CREATE DATABASE company_db;

# 2. Compiler et créer le WAR
mvn clean package

# 3. Copier le WAR vers Tomcat webapps
# (Copier manuellement target/company-1.0.war vers webapps/)

# 4. Démarrer Tomcat
# (Dans le dossier bin de Tomcat : startup.bat)

# 5. Accéder à l'application
# http://localhost:8080/company
```

**Bon développement ! 🚀**
