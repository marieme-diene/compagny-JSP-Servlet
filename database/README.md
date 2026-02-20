# Scripts de base de données

## Création de la base de données

### Option 1: Via MySQL Command Line
```bash
mysql -u root -p < create_database.sql
```

### Option 2: Via MySQL Workbench
1. Ouvrir MySQL Workbench
2. Se connecter au serveur MySQL
3. Ouvrir le fichier `create_database.sql`
4. Exécuter le script

### Option 3: Via ligne de commande MySQL
```sql
CREATE DATABASE IF NOT EXISTS company_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## Configuration

Assurez-vous que les paramètres dans `src/main/resources/hibernate.cfg.xml` correspondent à votre installation MySQL :
- `hibernate.connection.username` : votre nom d'utilisateur MySQL (par défaut: root)
- `hibernate.connection.password` : votre mot de passe MySQL (par défaut: root)
- `hibernate.connection.url` : l'URL de connexion (par défaut: jdbc:mysql://localhost:3306/company_db)

## Note

Avec `hibernate.hbm2ddl.auto=update`, Hibernate créera automatiquement les tables lors du premier démarrage de l'application. Vous n'avez donc besoin que de créer la base de données vide.
