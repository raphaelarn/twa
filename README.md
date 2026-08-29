# Gestion des Affectations des Employés

Application web Java (JSP / Servlet / Hibernate / PostgreSQL) permettant de gérer
des employés, des lieux et leurs affectations.

## Technologies

Java 17, Maven, Jakarta Servlet, JSP, JSTL, Hibernate ORM, PostgreSQL, Apache Tomcat.

## Architecture

JSP → Servlet → Service → DAO → Hibernate → PostgreSQL

## Prérequis

- JDK 17+
- Maven 3.8+
- PostgreSQL 14+
- Apache Tomcat 10+

## Installation de la base

    psql -U postgres -f database.sql

## Configuration

Modifier les identifiants dans `src/main/resources/hibernate.cfg.xml`,
ou définir les variables d'environnement avant de lancer Tomcat :

    DB_HOST=localhost
    DB_PORT=5432
    DB_NAME=gestion_affectations
    DB_USER=postgres
    DB_PASSWORD=motdepasse

## Build et déploiement

    mvn clean package

Déployer `target/gestion-affectations.war` dans le dossier `webapps` de Tomcat,
puis démarrer Tomcat.

## Accès

    http://localhost:8080/gestion-affectations/

## Fonctionnalités

CRUD complet sur employés, lieux et affectations ; recherche d'employés par code ou nom.
