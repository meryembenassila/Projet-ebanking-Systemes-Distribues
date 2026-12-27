# Projet de systèmes distribués

Le schéma suivant présente l'architecture globale de l'application E-Bank ainsi que les différents microservices et leurs interactions.
![img_92.png](img_92.png)

## customer service
**CREATION** :

![img.png](img.png)

![img_2.png](img_2.png)

**API REST** :

Les différentes API exposées par le Customer-Service :
 
![img_1.png](img_1.png)

**Tests des API avec Swagger**

1. Récupération de tous les clients

![img_4.png](img_4.png)

2. Récupération d'un client par son ID
tester l'api de recupéréer tous les customers

   ![img_5.png](img_5.png)



## ebank service

## EBank-Service

**API REST :**

Les différentes API exposées par le EBank-Service :

![img_6.png](img_6.png)

**Tests des API avec Swagger UI :**

1. Récupération de tous les comptes bancaires :

![img_8.png](img_8.png)

2. Récupération d'un compte bancaire par son ID :

![img_9.png](img_9.png)

## discovery service

**CREATION** :
![img_14.png](img_14.png)

![img_15.png](img_15.png)

![img_16.png](img_16.png)

**Découverte des microservices :**

Vérification de l'enregistrement des microservices auprès du serveur Eureka :

![img_17.png](img_17.png)

## Gateway-Service

**CREATION :**

![img_10.png](img_10.png)

**Configuration statique des routes :**

![img_11.png](img_11.png)

**Configuration dynamique des routes :**

![img_21.png](img_21.png)

**Tests du routage des API à travers l'API Gateway :**

1. Accès à une API du EBank-Service via la Gateway :

![img_12.png](img_12.png)

2. Accès à une API du Customer-Service via la Gateway :

![img_13.png](img_13.png)




## Communication entre EBank-Service et Customer-Service avec OpenFeign

**Configuration et implémentation de la communication avec OpenFeign :**

![img_19.png](img_19.png)

![img_24.png](img_24.png)

![img_28.png](img_28.png)

**Test de la communication entre les deux microservices :**

![img_25.png](img_25.png)

![img_26.png](img_26.png)


### Gestion de la tolérance aux pannes avec Resilience4J (Circuit Breaker)

**Configuration et implémentation du Circuit Breaker :**

![img_27.png](img_27.png)

![img_30.png](img_30.png)

**Test de la tolérance aux pannes :**

![img_31.png](img_31.png)


## Chatbot-Service

**CREATION :**

![img_33.png](img_33.png)


**Test du Chatbot  depuis le navigateur :**

![img_32.png](img_32.png)

**Test du Chatbot avec Swagger UI :**

![img_34.png](img_34.png)

**Ajout d'une mémoire au LLM :**

![img_35.png](img_35.png)


### Intégration MCP (Client - Server)

**Configuration du MCP  :**

![img_38.png](img_38.png)

![img_36.png](img_36.png)

![img_41.png](img_41.png)


**Exposition des  Tools du Customer-Service :**

![img_37.png](img_37.png)

**Test des Tools avec Swagger UI :**

![img_39.png](img_39.png)

**Test des Tools depuis le navigateur :**

![img_43.png](img_43.png)


**Exposition des Tools du EBank-Service :**

![img_37.png](img_37.png)

**Test des Tools  avec Swagger UI :**

![img_40.png](img_40.png)

![img_42.png](img_42.png)

### Intégration avec Discord

**Configuration du Bot Discord :**

![img_47.png](img_47.png)

**Test du Chatbot avec Discord :**

![img_46.png](img_46.png)

![img_45.png](img_45.png)


### Intégration avec Telegram

**Configuration du Bot Telegram :**

![img_51.png](img_51.png)

**Test du Chatbot avec Telegram :**

![img_50.png](img_50.png)


## Credit-Service

**API REST :**

Les différentes API exposées par le Credit-Service :


![img_57.png](img_57.png)



## Angular

### Authentification avec Keycloak

L'application utilise Keycloak pour l'authentification des utilisateurs et la gestion des accès selon leurs rôles (CLIENT et CONSEILLER).

![img_58.png](img_58.png)

---

### Espace Conseiller

#### 1. Page des demandes de crédit

Cette page permet au conseiller de consulter l'ensemble des demandes de crédit soumises par les clients, qu'elles proviennent d'Angular ou de Telegram, et de visualiser leurs informations ainsi que leur statut.

![img_69.png](img_69.png)

#### 2. Accepter une demande

Le conseiller peut accepter une demande de crédit .

![img_67.png](img_67.png)

#### 3. Refuser une demande

Le conseiller peut également refuser une demande en précisant le motif justifiant sa décision.

![img_68.png](img_68.png)

#### 4. Tableau de bord (Dashboard)

Cette page présente une vue globale des demandes de crédit à travers plusieurs indicateurs :
- Nombre de demandes en attente.
- Nombre de demandes acceptées.
- Nombre de demandes refusées.
- Délai moyen entre le dépôt et la décision.

Un filtre par période de dépôt permet également de consulter les statistiques selon une période précise.

![img_70.png](img_70.png)

#### 5. Page des comptes bancaires (Accounts)

Cette page permet au conseiller de consulter les comptes bancaires de toute les clients ainsi que leurs principales informations.

![img_71.png](img_71.png)

---

### Espace Client

#### 1. Page de nouvelle demande de crédit

Cette page permet au client de créer une nouvele demande de crédit, en renseignant le montant souhaité et la durée de remboursement.

![img_59.png](img_59.png)

![img_60.png](img_60.png)

**Confirmation de la demande :**

Avant l'enregistrement, le client doit vérifier les informations saisies et confirmer le dépôt de sa demande.

![img_61.png](img_61.png)

#### 2. Page Mes demandes

Cette page permet au client de consulter l'historique de ses demandes de crédit et de suivre  leur statut (En attente, Acceptée ou Refusée).

![img_62.png](img_62.png)

#### 3. Page Assistant Web

Cette page permet au client d'interagir avec l'agent conversationnel intégré à l'application afin de poser des questions et d'accéder aux fonctionnalités disponibles via le chatbot.

![img_63.png](img_63.png)

#### 5. Page Association de compte telegram 
**Association du compte Telegram**

Cette fonctionnalité permet au client connecté d'associer son compte Telegram à son identité E-Bank.

Un lien d'association temporaire est généré depuis l'application Angular. Le client peut ensuite cliquer sur le bouton « Ouvrir Telegram » pour accéder directement au chatbot et finaliser l'association de son compte.

Cette association permet d'identifier le client lors de ses futures interactions avec le bot.

![img_64.png](img_64.png)

![img_65.png](img_65.png)

**Dépôt d'une demande de crédit via Telegram et MCP**

Une fois son compte Telegram associé, le client peut effectuer une demande de crédit directement depuis le chatbot.



![img_72.png](img_72.png)

![img_74.png](img_74.png)

**Vérification de la demande dans Angular :**

Après son enregistrement via Telegram, la demande apparaît également dans l'espace client Angular. 

![img_93.png](img_93.png)


#### 5. Page Notification
**Gestion des notifications avec Apache Kafka**
1. Publication des événements Kafka

Le Credit-Service publie des événements après l'enregistrement en base de données :
- Un événement lors de la création d'une demande de crédit.
- Un événement après la prise de décision du conseiller.

La référence de la demande est utilisée comme clé Kafka afin de faciliter l'identification des événements associés à une même demande.

**Événement de création d'une demande :**

![img_77.png](img_77.png)

**Événement de décision d'une demande :**

![img_78.png](img_78.png)

2. Consultation des notifications dans Angular

Le Notification-Service consomme les événements de décision publiés dans Kafka et enregistre les notifications correspondantes.

Le client peut ensuite consulter ses notifications depuis son espace Angular afin d'être informé de la décision prise par le conseiller concernant sa demande de crédit.

![img_76.png](img_76.png)


## Keycklock 


### 1. Création du Realm

Un **realm** est un espace isolé qui regroupe les utilisateurs, les rôles et les clients d'une application.

![img_87.png](img_87.png)

### 2. Création du client à sécuriser

Le **client** représente l'application qui va déléguer son authentification à Keycloak.

![img_88.png](img_88.png)

### 3. Création des rôles

Deux rôles principaux sont créés :
- `CLIENT` : permet au client de déposer des demandes de crédit et de consulter uniquement ses propres demandes.
- `CONSEILLER` : permet au conseiller de consulter et de traiter les demandes de crédit et d'accéder au tableau de bord.

![img_89.png](img_89.png)

### 4 Création des utilisateurs

Trois utilisateurs sont créés pour tester les différents niveaux d'accès.
![img_90.png](img_90.png)



### 5. Tests avec Postman

1. Authentification avec le mot de passe (grant `password`)

![img_81.png](img_81.png)

![img_82.png](img_82.png)

**Résultat :** Keycloak retourne un `access_token` et un `refresh_token`.
![img_83.png](img_83.png)


2. Authentification avec le Refresh Token

Le `refresh_token` permet d'obtenir un nouvel Access Token sans redemander le mot de passe.

![img_84.png](img_84.png)

3. Authentification avec Client ID et Client Secret (grant `client_credentials`)

Ce flux est utilisé pour l'authentification de service à service, sans utilisateur.

![img_86.png](img_86.png)




### 6. Sécurisation des microservices

Après la configuration de Keycloak, les microservices suivants ont été sécurisés  :

- Customer-Service
- EBank-Service
- Credit-Service
- Notification-Service

Chaque API est protégée selon les rôles définis dans Keycloak. 

### 7. Sécurisation du Frontend Angular

L'authentification du frontend Angular est intégrée avec Keycloak à travers **OpenID Connect**.

Après connexion, Angular récupère les informations d'authentification et le token JWT, qui est transmis aux microservices via les requêtes HTTP.


### 8. Personnalisation de Keycloak

**8.1 Personnalisation de la page de connexion**

Activation et configuration des fonctionnalités suivantes :
- Inscription des nouveaux utilisateurs (Register).
- Authentification avec email ou nom d'utilisateur.
- Option de mémorisation de la session (Remember Me).

**8.2 Attribution d'un rôle par défaut**

Chaque nouvel utilisateur qui s'inscrit reçoit automatiquement le rôle `CLIENT`, afin de lui attribuer les autorisations correspondant à son profil.

**8.3 Politique de sécurité des mots de passe**

Configuration d'une politique de mot de passe imposant des règles de complexité afin de renforcer la sécurité des comptes utilisateurs.

## Extension : Suivi des demandes via Telegram

L'extension choisie consiste à ajouter un outil MCP permettant au client de consulter l'état de ses demandes de crédit directement depuis le chatbot Telegram, sans avoir besoin d'accéder à l'application Angular.

Le chatbot interroge le Credit-Service via MCP afin de récupérer les demandes associées au client connecté et de lui communiquer leur statut.
![img_91.png](img_91.png)


## Lancement du projet E-Bank

### 0. Récupérer le projet

```bash
git clone <URL_DU_DEPOT>
cd <NOM_DU_DOSSIER>
```

Ouvrez le projet dans IntelliJ, puis définissez les variables d'environnement `GROQ_API_KEY`, `TELEGRAM_TOKEN` et `DISCORD_TOKEN` pour chatbot-service.

### 1. Keycloak (port 8080)

Si Keycloak n'est pas déjà installé :

```bash
docker run --name keycloak -p 8080:8080 -e KC_BOOTSTRAP_ADMIN_USERNAME=admin -e KC_BOOTSTRAP_ADMIN_PASSWORD=admin quay.io/keycloak/keycloak:26.0 start-dev
```

Dans la console d'administration :

1. Créez le realm `glsid-realme-enset`.
2. Créez le client public `app-test` avec l'URL de redirection `http://localhost:4200/*` et l'origine web `http://localhost:4200`.
3. Créez les rôles de realm `CLIENT` et `CONSEILLER`.
4. Créez les utilisateurs, avec un mot de passe et leur rôle. Pour un client, l'email doit être celui enregistré dans Customer Service, avec « Email verified » activé.

### 2. Kafka

```bash
docker compose up -d
docker compose logs kafka-init
```

Cette commande démarre Zookeeper et le broker Kafka (`localhost:9092`). Les topics `credit-created` et `credit-decided` sont créés automatiquement par `kafka-init`.

Lire les événements :

```bash
docker exec -it glsid_broker kafka-console-consumer --bootstrap-server broker:29092 --topic credit-created --from-beginning --property print.key=true
docker exec -it glsid_broker kafka-console-consumer --bootstrap-server broker:29092 --topic credit-decided --from-beginning --property print.key=true
```

### 3. Services Spring Boot (dans cet ordre)

| Ordre | Service | Port |
|---|---|---|
| 1 | discovery-service | 8761 |
| 2 | customer_service | 8085 |
| 3 | ebank-service | 8086 |
| 4 | credit-service | 8088 |
| 5 | notification-service | 8060 |
| 6 | gateway-service | 8888 |
| 7 | chatbot-service (toujours après les serveurs MCP) | 8087 |



### 4. Angular

```bash
cd Angular_front
npm install
npm start
```

Ouvrez `http://localhost:4200`