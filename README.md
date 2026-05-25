# 🔬 Labo Microservices - Gestion de Laboratoire de Recherche 🚀

[![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.0-6DB33F?style=for-the-badge&logo=spring-boot)](https://spring.io/projects/spring-boot)
[![Spring Cloud](https://img.shields.io/badge/Spring_Cloud-2025.x-6DB33F?style=for-the-badge&logo=spring)](https://spring.io/projects/spring-cloud)
[![Eureka](https://img.shields.io/badge/Eureka-Discovery-blue?style=for-the-badge&logo=netflix)](https://spring.io/guides/gs/service-registration-and-discovery/)
[![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?style=for-the-badge&logo=docker)](https://www.docker.com/)

## 📝 Description

**Labo Microservices** est un projet universitaire visant à concevoir un système de gestion pour un laboratoire de recherche en utilisant une architecture **Microservices**. Le projet est construit avec **Spring Boot** et **Spring Cloud**, offrant une solution scalable, modulaire et facile à maintenir pour la gestion des membres, publications, événements et outils de recherche.

---

## 🏗️ Architecture du Système

Le projet suit une architecture distribuée où chaque service est indépendant et communique via des API REST.

```mermaid
graph TD
    Client((Utilisateur)) --> Gateway[API Gateway :9000]
    
    subgraph "Infrastructure"
        Config[Config Server :8888]
        Registry[Eureka Registry :8761]
    end

    subgraph "Services Métiers"
        Gateway --> Membre[Membre Service]
        Gateway --> Pub[Publication Service]
        Gateway --> Event[Evenement Service]
        Gateway --> Outil[Outil Service]
    end

    Membre -.-> Registry
    Pub -.-> Registry
    Event -.-> Registry
    Outil -.-> Registry
    Gateway -.-> Registry
    
    Membre -.-> Config
    Pub -.-> Config
    Event -.-> Config
    Outil -.-> Config
```

---

## 🛠️ Services et Fonctionnalités

### 1. ⚙️ ConfigServer (Port: 8888)
*   Centralisation de la configuration de tous les microservices.
*   Gestion des profils (dev, prod) via un dépôt local.

### 2. 🔍 RegistryService (Port: 8761)
*   Service de découverte **Netflix Eureka**.
*   Permet aux microservices de s'enregistrer et de se localiser mutuellement sans configuration statique.

### 3. 🌐 Gateway (Port: 9000)
*   Point d'entrée unique du système utilisant **Spring Cloud Gateway**.
*   Routage dynamique vers les microservices.
*   Sécurisation via **Firebase Admin SDK**.

### 4. 👥 MembreService
*   Gestion complète du cycle de vie des membres du laboratoire (Enseignants, Étudiants).
*   Stockage des données avec **MySQL**.
*   Communication inter-service via **OpenFeign**.

### 5. 📚 PublicationService
*   Gestion des publications scientifiques et des fichiers associés.
*   Support pour **MySQL** et **H2** (test).

### 6. 📅 EvenementService
*   Organisation et suivi des événements du laboratoire.
*   Persistance des données avec **MySQL**.

### 7. 🔧 OutilService
*   Gestion des ressources et outils partagés au sein du laboratoire.

---

## 🚀 Installation et Démarrage

### Prérequis
*   **Java 21** ou supérieur.
*   **Maven 3.8+**.
*   **MySQL Server** (ou Docker pour lancer une instance).
*   **Firebase Project** (pour la configuration du `firebase-service-account.json` dans le Gateway).

### Étapes de lancement
Pour assurer le bon fonctionnement du système, les services doivent être lancés dans l'ordre suivant :

1.  **ConfigServer** : Attend que la configuration soit disponible.
2.  **RegistryService** : Attend que l'annuaire de services soit prêt.
3.  **Services Métiers** (Membre, Publication, etc.) : S'enregistrent sur Eureka.
4.  **Gateway** : Point d'entrée final pour router les requêtes.

```bash
# Exemple pour lancer un service
cd ConfigServer
mvn spring-boot:run
```

---

## 📂 Structure du Projet

```text
ProjetMS/
├── ConfigServer/         # Serveur de configuration centralisé
├── RegistryService/      # Service de découverte Eureka
├── Gateway/              # API Gateway & Sécurité Firebase
├── MembreService/        # Microservice de gestion des membres
├── EvenementService/     # Microservice de gestion des événements
├── OutilService/         # Microservice de gestion des outils
└── publicationService/   # Microservice de gestion des publications
```

---

## 👨‍💻 Auteur
*   **Ahmed Kammoun** - [ahmedkammoun14](https://github.com/ahmedkammoun14)
*   *Contexte : Projet universitaire de laboratoire microservices.*

## 📄 Licence
Ce projet est sous licence **MIT**. Voir le fichier [LICENSE](LICENSE) pour plus de détails.
