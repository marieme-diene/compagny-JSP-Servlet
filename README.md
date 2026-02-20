# Projet Company - Gestion de Stock

Application web Java pour la gestion des produits, achats et ventes d'une entreprise.

## Technologies utilisées

- Java Servlet API
- JSP (JavaServer Pages)
- Hibernate ORM
- MySQL
- Maven
- JUnit 5
- SLF4J / Logback

## Structure du projet

```
company/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/groupeisi/company/
│   │   │       ├── controller/     # Servlets
│   │   │       ├── dao/           # Accès aux données
│   │   │       ├── dto/          # Data Transfer Objects
│   │   │       ├── entities/    # Entités JPA
│   │   │       ├── filter/       # Filtres de sécurité
│   │   │       ├── mapper/      # Mappers DTO/Entity
│   │   │       └── service/     # Logique métier
│   │   ├── resources/
│   │   │   ├── hibernate.cfg.xml  # Configuration Hibernate
│   │   │   └── logback.xml       # Configuration des logs
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   └── web.xml       # Configuration web
│   │       ├── index.jsp         # Page de connexion
│   │       ├── welcome.jsp       # Page d'accueil
│   │       ├── products.jsp      # Gestion des produits
│   │       ├── purchases.jsp     # Gestion des achats
│   │       └── sales.jsp         # Gestion des ventes
│   └── test/
│       └── java/
│           └── com/groupeisi/company/service/  # Tests unitaires
└── pom.xml
```

## Configuration

### Base de données

1. Créer une base de données MySQL nommée `company_db`
2. Modifier les paramètres de connexion dans `src/main/resources/hibernate.cfg.xml`:
   - `hibernate.connection.username`
   - `hibernate.connection.password`
   - `hibernate.connection.url` (si nécessaire)

### Démarrage

1. Compiler le projet:
```bash
mvn clean compile
```

2. Déployer le fichier WAR sur Tomcat 9+

3. Accéder à l'application: `http://localhost:8080/company`

## Utilisation

### Connexion
- Identifiants par défaut: `admin` / `admin`

### Fonctionnalités

1. **Gestion des Produits**
   - Ajouter un produit (référence, nom, stock)
   - Lister tous les produits
   - Supprimer un produit

2. **Gestion des Achats**
   - Enregistrer un achat (date, quantité, produit)
   - Le stock du produit est automatiquement mis à jour
   - Lister tous les achats
   - Supprimer un achat

3. **Gestion des Ventes**
   - Enregistrer une vente (date, quantité, produit)
   - Vérification du stock disponible
   - Le stock du produit est automatiquement mis à jour
   - Lister toutes les ventes
   - Supprimer une vente

## Tests

Exécuter les tests unitaires:
```bash
mvn test
```

## Logs

Les logs sont enregistrés dans:
- Console (niveau INFO)
- Fichier: `logs/company.log`

## Sécurité

- Filtre d'authentification (`AuthFilter`) protège toutes les pages sauf la page de connexion
- Gestion des sessions utilisateur
- Déconnexion disponible depuis la page d'accueil

## Entités

### Product
- `ref` (String, PK): Référence du produit
- `name` (String): Nom du produit
- `stock` (double): Stock disponible

### Purchase
- `id` (Long, PK): Identifiant unique
- `dateP` (Date): Date d'achat
- `quantity` (double): Quantité achetée
- `product` (Product): Produit associé

### Sale
- `id` (Long, PK): Identifiant unique
- `dateP` (Date): Date de vente
- `quantity` (double): Quantité vendue
- `product` (Product): Produit associé

## Ressources et références

Ce projet a été développé en suivant les meilleures pratiques et en s'inspirant des ressources suivantes :

1. **Web Bootcamp 3 - JSP Servlet**
   - Repository: https://github.com/ngorseck/webbootcamp3-jsp-servlet/tree/main
   - Bonnes pratiques pour le développement JSP/Servlet
   - Architecture en couches (DAO, Service, Controller)

2. **Security JSP Servlet Maven Tomcat9**
   - Repository: https://github.com/ngorseck/security-jsp-servlet-maven-tomcat9/
   - Gestion de la sécurité avec filtres et sessions
   - Configuration Maven pour Tomcat 9
   - Environnement: Tomcat 9, JDK 17, Maven 3.9+

### Bonnes pratiques appliquées

- ✅ Architecture en couches (DAO, DTO, Mapper, Service, Controller)
- ✅ Gestion de la sécurité avec filtres d'authentification
- ✅ Gestion des sessions utilisateur
- ✅ Configuration Hibernate pour la persistance
- ✅ Logs avec SLF4J/Logback
- ✅ Tests unitaires avec JUnit 5
- ✅ Configuration Maven pour déploiement WAR
- ✅ Gestion des erreurs et pages d'erreur personnalisées
