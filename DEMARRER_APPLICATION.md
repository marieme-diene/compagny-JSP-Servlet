# 🚀 Guide pour démarrer l'application

## Étapes pour voir votre application

### Étape 1: Vérifier les prérequis

#### ✅ Java JDK
```bash
java -version
```
Doit afficher la version Java (JDK 8 ou supérieur requis)

#### ✅ Maven
```bash
mvn -version
```
Doit afficher la version Maven (3.6+ requis)

#### ✅ MySQL
Vérifier que MySQL est démarré :
- Windows : Vérifier dans les Services Windows
- Ou tester la connexion : `mysql -u root -p`

#### ✅ Tomcat 9+
Vérifier que Tomcat est installé et accessible

---

### Étape 2: Créer la base de données MySQL

**Option A: Via MySQL Command Line**
```bash
mysql -u root -p
```
Puis exécuter :
```sql
CREATE DATABASE IF NOT EXISTS company_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
EXIT;
```

**Option B: Via MySQL Workbench**
1. Ouvrir MySQL Workbench
2. Se connecter
3. Exécuter le script : `database/create_database.sql`
   Ou exécuter directement :
   ```sql
   CREATE DATABASE IF NOT EXISTS company_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

**Option C: Via le script SQL**
```bash
mysql -u root -p < database/create_database.sql
```

---

### Étape 3: Vérifier la configuration Hibernate

Ouvrir `src/main/resources/hibernate.cfg.xml` et vérifier :
- Username MySQL (par défaut: `root`)
- Password MySQL (par défaut: `root` - **à modifier si différent**)
- URL de connexion (par défaut: `localhost:3306`)

---

### Étape 4: Compiler le projet

**Option A: Utiliser le script batch**
```bash
build.bat
```

**Option B: Utiliser Maven directement**
```bash
mvn clean compile
```

---

### Étape 5: Créer le fichier WAR

**Option A: Utiliser le script batch**
```bash
package.bat
```

**Option B: Utiliser Maven directement**
```bash
mvn clean package
```

Le fichier WAR sera créé dans : `target/company-1.0.war`

---

### Étape 6: Déployer sur Tomcat

#### Méthode 1: Utiliser le script batch (Recommandé)
```bash
deploy.bat
```
Le script vous demandera le chemin du dossier `webapps` de Tomcat.
Exemple : `C:\apache-tomcat-9.0.xx\webapps`

#### Méthode 2: Déploiement manuel
1. Copier le fichier `target/company-1.0.war`
2. Le coller dans le dossier `webapps` de Tomcat
   - Exemple : `C:\apache-tomcat-9.0.xx\webapps\company.war`
3. (Optionnel) Renommer en `company.war` pour une URL plus simple

#### Méthode 3: Via Manager de Tomcat
1. Démarrer Tomcat
2. Accéder à : http://localhost:8080/manager/html
3. Se connecter (configurer les identifiants dans `conf/tomcat-users.xml` si nécessaire)
4. Dans "WAR file to deploy", sélectionner `target/company-1.0.war`
5. Cliquer sur "Deploy"

---

### Étape 7: Démarrer Tomcat

#### Windows
1. Ouvrir un terminal dans le dossier `bin` de Tomcat
2. Exécuter :
   ```bash
   startup.bat
   ```
   Ou double-cliquer sur `startup.bat`

#### Vérifier que Tomcat démarre
- Ouvrir : http://localhost:8080
- Vous devriez voir la page d'accueil de Tomcat

---

### Étape 8: Accéder à l'application

Une fois Tomcat démarré et le WAR déployé :

**URL de l'application :**
```
http://localhost:8080/company
```

**Identifiants de connexion :**
- **Username:** `admin`
- **Password:** `admin`

---

## 🔍 Vérification

### Vérifier que les tables sont créées

Après le premier démarrage, vérifier dans MySQL :
```sql
USE company_db;
SHOW TABLES;
```

Vous devriez voir :
- `products`
- `purchases`
- `sales`

### Vérifier les logs

Les logs sont disponibles dans :
- Console Tomcat
- Fichier : `logs/company.log` (dans le répertoire de travail de Tomcat)

---

## 🐛 Dépannage

### Erreur : "Maven non trouvé"
- Installer Maven et l'ajouter au PATH
- Redémarrer le terminal

### Erreur : "Cannot connect to MySQL"
- Vérifier que MySQL est démarré
- Vérifier les identifiants dans `hibernate.cfg.xml`
- Vérifier que la base de données `company_db` existe

### Erreur 404 : "Page not found"
- Vérifier que le WAR est dans `webapps`
- Vérifier le nom du WAR (doit correspondre à l'URL)
- Redémarrer Tomcat
- Vérifier les logs de Tomcat pour les erreurs

### Erreur : "Tables not created"
- Vérifier les logs Hibernate dans la console Tomcat
- Vérifier les permissions MySQL de l'utilisateur
- Vérifier que la base de données existe

---

## 📝 Commandes rapides

```bash
# Compiler et créer le WAR en une commande
mvn clean package

# Vérifier la compilation
mvn clean compile

# Exécuter les tests
mvn test

# Nettoyer le projet
mvn clean
```

---

## ✅ Checklist finale

- [ ] Java JDK installé et vérifié
- [ ] Maven installé et vérifié
- [ ] MySQL installé et démarré
- [ ] Base de données `company_db` créée
- [ ] Configuration Hibernate vérifiée
- [ ] Projet compilé (`mvn clean compile`)
- [ ] WAR créé (`mvn clean package`)
- [ ] WAR déployé dans `webapps` de Tomcat
- [ ] Tomcat démarré
- [ ] Application accessible sur http://localhost:8080/company
- [ ] Connexion réussie avec admin/admin

---

## 🎉 Une fois connecté

Vous pourrez :
1. **Gérer les produits** : Ajouter, lister, supprimer des produits
2. **Gérer les achats** : Enregistrer des achats (le stock est mis à jour automatiquement)
3. **Gérer les ventes** : Enregistrer des ventes (avec vérification du stock disponible)

Bon développement ! 🚀
