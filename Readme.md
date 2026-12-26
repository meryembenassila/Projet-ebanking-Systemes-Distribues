# Projet de systèmes distribués
![img_49.png](img_49.png)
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

| Méthode HTTP | Endpoint | Description |
|---|---|---|
| PUT | `/api/credits/{reference}/decision` | Accepter ou refuser une demande de crédit en précisant le motif de décision. |
| GET | `/api/credits` | Récupérer toutes les demandes de crédit. |
| POST | `/api/credits` | Créer une nouvelle demande de crédit. |
| GET | `/api/credits/{reference}` | Récupérer une demande de crédit par sa référence. |
| GET | `/api/credits/me` | Récupérer les demandes du client connecté. |
| GET | `/api/credits/dashboard` | Consulter les statistiques des demandes de crédit et le délai moyen de traitement. |

**Documentation et tests des API avec Swagger UI :**

![img_57.png](img_57.png)



## Angular 

authentification avec keyklock

![img_58.png](img_58.png)

espace client 

page de  nouvelle demande 
créer une nouvelle demande 
![img_59.png](img_59.png)
![img_60.png](img_60.png)
confirmation 
![img_61.png](img_61.png)

page mes demandes 
![img_62.png](img_62.png)

page assistant web 

![img_63.png](img_63.png)

page association telegram 

![img_64.png](img_64.png)

![img_65.png](img_65.png)



espace conseiller


