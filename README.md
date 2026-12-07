# Spring-boot-api 
# API REST - Gestion des Commandes (Spring Boot)

API RESTful développée avec **Spring Boot 4.1**, **Java 27** et **MySQL** permettant la gestion des clients, des produits et des commandes.

## Technologies utilisées
* **Java 27** & **Spring Boot 4.1**
* **Spring Data JPA** & **MySQL**
* **Jakarta Bean Validation** (Validation des DTOs)
* **Lombok**

## Architecture
* `Controller` : Exposition des endpoints REST versionnés (`/api/v1`)
* `Service` : Logique métier et calcul automatique du montant total des commandes
* `Repository` : Accès aux données avec Spring Data JPA
* `DTO` : Objets de transfert (`Record` Java) pour la validation des requêtes et le formatage des réponses
* `Exception` : Gestion centralisée des erreurs (`@RestControllerAdvice`)

## Endpoints principaux

| Ressource | Méthode | Endpoint | Description |
| :--- | :--- | :--- | :--- |
| **Clients** | `GET` / `POST` | `/api/v1/clients` | Lister ou créer un client |
| **Clients** | `GET` / `PUT` / `DELETE` | `/api/v1/clients/{id}` | Consulter, modifier ou supprimer un client |
| **Produits** | `GET` / `POST` | `/api/v1/products` | Lister ou créer un produit |
| **Produits** | `GET` / `PUT` / `DELETE` | `/api/v1/products/{id}` | Consulter, modifier ou supprimer un produit |
| **Commandes** | `GET` / `POST` | `/api/v1/orders` | Lister ou passer une commande |
| **Commandes** | `GET` / `PUT` / `DELETE` | `/api/v1/orders/{id}` | Consulter, modifier ou supprimer une commande |

## Installation locale
1. Cloner le dépôt : `git clone https://github.com/TON-PSEUDO/TON-DEPOT.git`
2. Créer un fichier `src/main/resources/application.properties` avec vos identifiants MySQL :
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/votre_base?createDatabaseIfNotExist=true
   spring.datasource.username=root
   spring.datasource.password=votre_mot_de_passe
   spring.jpa.hibernate.ddl-auto=update
