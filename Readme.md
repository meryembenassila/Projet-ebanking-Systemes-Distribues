# Projet de systèmes distribués
![img_49.png](img_49.png)
## customer service
![img.png](img.png)
![img_2.png](img_2.png)

![img_1.png](img_1.png)
![img_3.png](img_3.png)
![img_4.png](img_4.png)
![img_5.png](img_5.png)


## ebank service

![img_6.png](img_6.png)
![img_7.png](img_7.png)
![img_8.png](img_8.png)
![img_9.png](img_9.png)

## gateway service
![img_10.png](img_10.png)
![img_11.png](img_11.png)
![img_12.png](img_12.png)
![img_13.png](img_13.png)


## discovery service

![img_14.png](img_14.png)

![img_15.png](img_15.png)

![img_16.png](img_16.png)

![img_18.png](img_18.png)
![img_17.png](img_17.png)

## Communication entre les service :OpenFeign
![img_19.png](img_19.png)

![img_24.png](img_24.png)

![img_28.png](img_28.png)

![img_25.png](img_25.png)

![img_26.png](img_26.png)
### configuration de gateway de maniere dynamique 

![img_21.png](img_21.png)
![img_22.png](img_22.png)
![img_23.png](img_23.png)

### gestion e tolerance au panne 

![img_27.png](img_27.png)
![img_30.png](img_30.png)
![img_31.png](img_31.png)

## ChatBot service 

![img_33.png](img_33.png)
![img_32.png](img_32.png)

### test avec swagger 

![img_34.png](img_34.png)

### ajouter une memoire  au llm 
![img_35.png](img_35.png)

### MCP (Client - Server )
![img_38.png](img_38.png)

![img_36.png](img_36.png)
![img_41.png](img_41.png)
- exposer tolls de customer service 
![img_37.png](img_37.png)

![img_39.png](img_39.png)
![img_43.png](img_43.png)

- exposer tolls de ebank service 
![img_37.png](img_37.png)
![img_40.png](img_40.png)
![img_42.png](img_42.png)

### discord 

![img_47.png](img_47.png)

![img_46.png](img_46.png)

![img_45.png](img_45.png)


### telegram 

![img_51.png](img_51.png)

![img_50.png](img_50.png)

## Angular

### page accounts
![img_56.png](img_56.png)
### page bot
![img_53.png](img_53.png)
![img_54.png](img_54.png)
![img_55.png](img_55.png)

## credit service
![img_57.png](img_57.png)

| Méthode HTTP | Endpoint | Paramètres | Description |
|---|---|---|---|
| `POST` | `/api/credits` | `amount`, `duration`, `clientId`, `channel` | Créer une nouvelle demande de crédit avec le statut initial `EN_ATTENTE`. |
| `GET` | `/api/credits` | Aucun | Récupérer la liste de toutes les demandes de crédit. |
| `GET` | `/api/credits/client/{clientId}` | `clientId` | Récupérer toutes les demandes de crédit d'un client spécifique. |
| `GET` | `/api/credits/{reference}` | `reference` | Récupérer les détails d'une demande à partir de sa référence unique. |
| `PUT` | `/api/credits/{reference}/decision` | `reference`, `status`, `motif` | Accepter ou refuser une demande de crédit en enregistrant le motif et la date de décision. |

