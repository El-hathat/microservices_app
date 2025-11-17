# Microservices App with Spring Cloud & Angular

Un projet complet de **microservices** basé sur **Spring Boot 3**, **Spring Cloud**, **Eureka**, **Gateway**, **Config Server**, **OpenFeign**, et un **frontend Angular 18**. Ce projet suit une architecture moderne, scalable, avec **découverte de services**, **routage dynamique**, **configuration centralisée**, et **communication déclarative**.

---

## Architecture Globale

+----------------+     +------------------+     +-------------------+
|   Angular UI   |<--->| Spring Cloud     |<--->|   Eureka Server   |
|  (localhost:4200)   | Gateway (8080)   |     |   (8761)          |
+----------------+     +------------------+     +-------------------+
^                     ^                        ^
|                     |                        |
|                     |                        |
+-----------+         +-----------+            +-----------+
| Customer  |         | Inventory |            | Config    |
| Service   |         | Service   |            | Server    |
| (8081)    |         | (8082)    |            | (8888)    |
+-----------+         +-----------+            +-----------+
^                     ^
|                     |
+----------+----------+
|
+-----------+
| Billing    |
| Service    |
| (8083)     |
+-----------+

---

## Fonctionnalités

| Service | Fonctionnalité |
|-------|----------------|
| Customer Service | CRUD des clients |
| Inventory Service | Gestion des produits (nom, prix, stock) |
| Billing Service | Génération de factures via Feign |
| Gateway | Routage dynamique avec `lb://` |
| Eureka | Découverte et enregistrement des services |
| Config Server | Configuration centralisée via Git |
| Angular Client | Interface utilisateur moderne |

---

## Technologies Utilisées

- **Backend** :
  - Java 17
  - Spring Boot 3.3.2
  - Spring Cloud 2023.0.3
  - Spring Cloud Netflix Eureka
  - Spring Cloud Gateway
  - Spring Cloud OpenFeign
  - Spring Cloud Config Server
  - H2 Database (dev)
  - Lombok

- **Frontend** :
  - Angular 18
  - TypeScript
  - HttpClient
  - Bootstrap / SCSS

- **Outils** :
  - Maven (multi-module)
  - Git
  - Postman / curl
  - H2 Console

---

## Structure du Projet

microservices-app/
├── customer-service/          # Gestion des clients
├── inventory-service/         # Gestion des produits
├── billing-service/           # Facturation avec Feign
├── gateway-service/           # API Gateway
├── eureka-service/            # Service Discovery
├── config-service/            # Configuration centralisée
├── client-angular/            # Frontend Angular
├── config-repo/               # (GitHub) Fichiers de config
└── pom.xml                    # Parent POM

---

## Configuration Requise

| Outil | Version |
|------|--------|
| Java | 17 ou 21 |
| Maven | 3.8+ |
| Node.js | 18+ |
| Angular CLI | 18+ |
| Git | 2.30+ |

---

## Démarrage Rapide

### 1. Cloner le projet

```bash
git clone https://github.com/votre-username/microservices-app.git
cd microservices-app
```

### 2. Créer le repo de configuration GitHub

Créez un repo : `config-repo`
Ajoutez ces fichiers :

```
config-repo/
├── customer-service.yml
├── inventory-service.yml
└── application.yml
```
Mettez à jour l'URL dans `config-service/src/main/resources/application.yml`

### 3. Lancer les services (dans l'ordre)

```bash
# Terminal 1
o ./mvnw spring-boot:run -pl eureka-service

# Terminal 2
o ./mvnw spring-boot:run -pl config-service

# Terminal 3
o ./mvnw spring-boot:run -pl customer-service

# Terminal 4
o ./mvnw spring-boot:run -pl inventory-service

# Terminal 5
o ./mvnw spring-boot:run -pl gateway-service

# Terminal 6
o ./mvnw spring-boot:run -pl billing-service
```

### 4. Lancer le frontend Angular

```bash
cd client-angular
npm install
ng serve --proxy-config proxy.conf.json
```

---

## URLs de Test

| Service | URL | Description |
|--------|-----|-------------|
| Eureka Dashboard | http://localhost:8761 | Voir les services enregistrés |
| Config Server | http://localhost:8888/customer-service/default | Config du customer-service |
| API Customers | http://localhost:8080/api/customers | Liste des clients |
| API Products | http://localhost:8080/api/products | Liste des produits |
| API Bill | http://localhost:8080/api/bills/1 | Facture du client ID 1 |
| H2 Console | http://localhost:8081/h2-console | DB customer |
| Frontend | http://localhost:4200 | UI Angular |

---

## Tester avec cURL

```bash
# Lister les clients
curl http://localhost:8080/api/customers

# Ajouter un client
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"name":"Mohamed","email":"mohamed@gmail.com"}'

# Générer une facture
curl http://localhost:8080/api/bills/1
```

---

## Configuration Git pour Config Server

Exemple de `customer-service.yml` dans `config-repo` :

```yaml
server:
  port: 8081

spring:
  datasource:
    url: jdbc:h2:mem:customerdb
  h2:
    console:
      enabled: true
```

---

## Frontend Angular

- Affiche la liste des clients
- Génère une facture dynamique
- Utilise un proxy pour éviter CORS
- Responsive avec Bootstrap

---

## Author
Mohamed El-hathat

