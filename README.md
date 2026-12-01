# AutoLoc API — Atelier Vehicule_DTO_Validator_Keywords

TP : DTO Vehicule avec MapStruct, méthodes Keywords, jointures JPQL et validation (Bean Validation).
Swagger UI : http://localhost:8089/swagger-ui/index.html


## Réponses aux questions

### Question 1 — 
Ces deux valeurs ne sont pas fournies par le client : l'`id` est généré par la base lors de l'enregistrement, et le `statut` est fixé par l'application (`DISPONIBLE` à la création, puis modifié par les règles métier). Le DTO de requête ne contient donc que les données saisissables, alors que le DTO de réponse les renvoie pour identifier le véhicule et connaître son état.

### Question 2 —
`agence` et `equipements` sont chargés en LAZY : Hibernate ne les lit qu'au moment où `toDto` y accède, ce qui exige une session ouverte. Dans le service `@Transactional`, la transaction est encore active ; dans le contrôleur, elle est fermée et on risque une `LazyInitializationException`. Le contrôleur reçoit ainsi un DTO complet, sans jamais manipuler d'entité.

### Question 3 — 
Le DTO correspond exactement aux données envoyées par le client : on les contrôle dès l'entrée de l'API, avant le service. Les règles dépendent aussi du cas d'utilisation (création, modification…) et portent sur des champs propres au DTO comme `agenceId`. L'entité reste ainsi dédiée à la persistance.
