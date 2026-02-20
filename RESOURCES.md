# Ressources et Références

Ce projet a été développé en suivant les meilleures pratiques et en s'inspirant des ressources suivantes :

## Ressources GitHub

### 1. Web Bootcamp 3 - JSP Servlet
**Repository:** https://github.com/ngorseck/webbootcamp3-jsp-servlet/tree/main

**Contenu:**
- Bonnes pratiques pour le développement JSP/Servlet
- Architecture en couches (DAO, Service, Controller)
- Exemples de code et patterns recommandés
- Structure de projet Maven standard

**Utilisé pour:**
- Architecture en couches du projet
- Structure des packages (controller, dao, service, dto, mapper)
- Patterns de développement JSP/Servlet

### 2. Security JSP Servlet Maven Tomcat9
**Repository:** https://github.com/ngorseck/security-jsp-servlet-maven-tomcat9/

**Contenu:**
- Gestion de la sécurité avec filtres et sessions
- Configuration Maven pour Tomcat 9
- Environnement: Tomcat 9, JDK 17, Maven 3.9+
- Exemples de filtres d'authentification
- Gestion des sessions utilisateur

**Utilisé pour:**
- Implémentation des filtres de sécurité (`AuthFilter`, `CharacterEncodingFilter`)
- Gestion des sessions utilisateur
- Configuration de sécurité dans `web.xml`
- Bonnes pratiques de sécurité pour les applications web

## Bonnes pratiques appliquées

### Architecture
- ✅ Architecture en couches (DAO, DTO, Mapper, Service, Controller)
- ✅ Séparation des responsabilités
- ✅ Pattern DAO pour l'accès aux données
- ✅ Pattern DTO pour le transfert de données
- ✅ Pattern Mapper pour la conversion Entity ↔ DTO

### Sécurité
- ✅ Filtres d'authentification (`AuthFilter`)
- ✅ Filtre d'encodage (`CharacterEncodingFilter`)
- ✅ Gestion des sessions utilisateur
- ✅ Protection des pages authentifiées
- ✅ Configuration sécurisée des cookies (http-only)

### Persistance
- ✅ Hibernate ORM pour la persistance
- ✅ Configuration via `hibernate.cfg.xml`
- ✅ Gestion des transactions
- ✅ Relations JPA (OneToMany, ManyToOne)

### Logs
- ✅ SLF4J pour l'API de logging
- ✅ Logback pour l'implémentation
- ✅ Configuration via `logback.xml`
- ✅ Logs dans les services et contrôleurs

### Tests
- ✅ Tests unitaires avec JUnit 5
- ✅ Tests pour tous les services
- ✅ Configuration Maven pour les tests

### Configuration
- ✅ Configuration Maven (`pom.xml`)
- ✅ Configuration web (`web.xml`)
- ✅ Configuration Hibernate
- ✅ Configuration des logs

## Conformité avec les ressources

### Structure du projet
Le projet suit la même structure que les ressources référencées :
- Structure Maven standard
- Packages organisés par couche
- Configuration centralisée
- Tests unitaires organisés

### Sécurité
Le projet implémente les mêmes mécanismes de sécurité :
- Filtres d'authentification
- Gestion des sessions
- Protection des ressources
- Configuration sécurisée

### Technologies
Le projet utilise les mêmes technologies :
- Jakarta Servlet API (compatible Tomcat 9+)
- JSP avec JSTL
- Hibernate ORM
- Maven pour la gestion des dépendances
- MySQL pour la base de données

## Notes

Ces ressources ont servi de référence pour :
1. Comprendre les meilleures pratiques JSP/Servlet
2. Implémenter la sécurité de manière appropriée
3. Structurer le projet de manière professionnelle
4. Utiliser les bonnes pratiques de développement Java EE

Le projet actuel est conforme aux standards et bonnes pratiques présentés dans ces ressources.
