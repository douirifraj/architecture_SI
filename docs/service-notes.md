# Atelier 4 — IoC, injection de dépendances et couche Service

Packages : `com.example.ex.Services` (interfaces `I…Service` + implémentations `…ServiceImpl`)
et `com.example.ex.exception` (`ResourceNotFoundException`).

## A. Modes d'injection comparés

| Critère | Injection par constructeur (`final` + `@RequiredArgsConstructor`) | Injection par attribut (`@Autowired` sur le champ) |
|---|---|---|
| Champ `final` possible ? | Oui | Non (Spring affecte le champ après la construction) |
| Dépendance visible dans la signature de la classe ? | Oui, dans le constructeur | Non, cachée dans un champ privé |
| Utilisable avec `new` hors conteneur sans dépendance `null` ? | Oui : impossible de créer l'objet sans lui fournir son repository | Non : `new ContratServiceImpl()` → `contratRepository` reste `null` → `NullPointerException` |
| Signalé par SonarQube for IDE ? | Non | Oui : règle `java:S6813` (« Field dependency injection should be avoided ») |

L'application démarre dans les deux cas, mais la convention retenue est l'injection par constructeur.

## B. Services

| Service | Dépendances injectées | Mode | Justification / règle métier |
|---|---|---|---|
| AgenceServiceImpl | IAgenceRepository | Constructeur | CRUD ; refuse un nom d'agence vide. |
| EmployeServiceImpl | IEmployeRepository | Constructeur | CRUD ; refuse un nom vide ou un rôle (poste) absent. |
| VehiculeServiceImpl | IVehiculeRepository | Constructeur | CRUD ; refuse un tarif journalier négatif. |
| EquipementServiceImpl | IEquipementRepository | Constructeur | CRUD ; refuse un libellé vide (pas d'attribut quantité dans le modèle). |
| ClientServiceImpl | IClientRepository | Constructeur | CRUD ; refuse un nom ou un e-mail vide. |
| ReservationServiceImpl | IReservationRepository | Constructeur | CRUD ; refuse une date de fin antérieure à la date de début. |
| ContratServiceImpl | IContratRepository | Constructeur | CRUD ; refuse un montant total négatif ; la suppression d'un contrat supprime ses paiements par cascade. |
| PaiementServiceImpl | IPaiementRepository | Constructeur | Lecture seule (`findById`, `findAll`) : les paiements passent par le Contrat. |
| MaintenanceServiceImpl | IMaintenanceRepository | Constructeur | CRUD ; refuse une date de fin antérieure à la date de début (pas d'attribut coût dans le modèle). |

Tous les services : `@Service`, champ `private final` typé par l'interface du repository, aucun attribut modifiable (sans état), aucun `new` de repository.
`create` refuse un id non `null` ; `update` charge l'existant, recopie les attributs puis `save` ; `findById` et `deleteById` lèvent `ResourceNotFoundException` si l'id n'existe pas.

## C. Messages d'erreur

**Message 1 — `required a bean of type IContratService that could not be found`**
- Exception : `NoSuchBeanDefinitionException` (enveloppée dans `UnsatisfiedDependencyException`).
- Bean concerné : `ContratController` (paramètre 0 du constructeur).
- Causes probables côté `ContratServiceImpl` : (1) l'annotation `@Service` a été oubliée ; (2) la classe est placée hors du package racine `com.example.ex` (ou ses sous-packages) et n'est donc pas scannée.
- Correction : ajouter `@Service` et/ou déplacer la classe sous `com.example.ex`.

**Message 2 — `required a single bean, but 2 were found: emailNotificateur, smsNotificateur`**
- Exception : `NoUniqueBeanDefinitionException`.
- Correction 1 : `@Primary` **sur la classe** du bean par défaut (ex. `EmailNotificateur`).
- Correction 2 : `@Qualifier("smsNotificateur")` **sur le paramètre du constructeur** de `NotificationController` (avec Lombok, déclarer le constructeur à la main ou configurer `lombok.copyableAnnotations`).

**Message 3 — cycle `clientServiceImpl ↔ reservationServiceImpl`**
- Exception : `BeanCurrentlyInCreationException` (dépendance circulaire).
- Avec l'injection par constructeur, pour créer `ClientServiceImpl` il faut d'abord un `ReservationServiceImpl` complet, qui lui-même exige un `ClientServiceImpl` complet : aucun des deux ne peut être construit en premier. Spring Boot interdit d'ailleurs les cycles par défaut.
- Piste : supprimer la dépendance d'un service vers l'autre — chaque service utilise directement les **repositories** dont il a besoin (ex. `ReservationServiceImpl` injecte `IClientRepository`), ou extraire la logique commune dans un troisième service dont les deux dépendent.

## D. Anomalies SonarQube for IDE

| Règle | Explication | Correction apportée |
|---|---|---|
| `java:S6813` | Injection par attribut (`@Autowired` sur un champ) : dépendance cachée, champ non `final`, `null` hors conteneur. | Retour à `private final` + `@RequiredArgsConstructor`. |
| `java:S112` | `throw new RuntimeException(...)` : exception générique, l'appelant ne peut pas distinguer l'erreur. | Remplacée par `ResourceNotFoundException` (exception métier). |
| `java:S1192` | Chaîne littérale dupliquée (`"Contrat"` répétée dans `findById` et `deleteById`). | Constante `private static final String RESSOURCE`. |
| `java:S120` | Noms de packages en majuscule (`Services`, `Repository`…). | À renommer en minuscules via *Refactor > Rename* dans IntelliJ. |
| Ancien `IVehiculeServices` | Nom non conforme à la convention `I…Service`, méthode `deleteById(long)` en type primitif incohérent avec `Long`. | Remplacé par `IVehiculeService` avec le contrat CRUD commun. |

## E. Questions de compréhension

1. **Où est le `new` de `ContratServiceImpl` ?** Il n'est écrit nulle part dans notre code : c'est le conteneur Spring (`ApplicationContext`, créé par `SpringApplication.run`) qui, après avoir détecté `@Service` lors du scan, appelle le constructeur (par réflexion) en lui passant le proxy `IContratRepository`.
2. **Pourquoi `IContratService` et pas `ContratServiceImpl` ?** Pour dépendre d'une abstraction (faible couplage) : on peut changer d'implémentation, ou fournir une implémentation de remplacement pour les tests, sans modifier le contrôleur. Spring peut aussi substituer un proxy (transactions, sécurité) à la classe réelle.
3. **Pourquoi un singleton sans état ?** Une seule instance est partagée par tous les threads/requêtes. Exemple de bug : un attribut `private Contrat contratCourant;` affecté dans `update` — deux requêtes simultanées s'écrasent mutuellement et l'utilisateur A modifie le contrat de l'utilisateur B.
4. **Pourquoi `update` charge l'existant avant `save` ?** Passer l'objet reçu directement à `save` déclenche un `merge` qui écrase **toutes** les colonnes (les champs absents deviennent `null`) et, avec `orphanRemoval`, une liste `paiements` vide/nulle supprimerait les paiements du contrat. En chargeant puis en recopiant seulement les attributs modifiables, on garde l'id et les collections intacts, et on vérifie au passage que l'entité existe.
5. **`@Component` vs `@Bean`** : `@Component` se pose sur une classe que l'on écrit, détectée par le scan ; `@Bean` se pose sur une méthode d'une classe `@Configuration` qui construit et retourne l'objet (utile pour une classe de bibliothèque qu'on ne peut pas annoter). **`@Primary` vs `@Qualifier`** : `@Primary` (sur la classe) désigne le candidat par défaut ; `@Qualifier("nom")` (au point d'injection) choisit explicitement un bean. **`IPaiementService` en lecture seule** : `Paiement` est un composant de `Contrat` (composition, cascade ALL + orphanRemoval) ; sa création, modification et suppression doivent passer par son contrat pour garder la cohérence (pas de paiement orphelin).
