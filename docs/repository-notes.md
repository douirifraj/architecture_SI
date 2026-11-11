# Atelier 3 — Notes sur la couche Repository

Package : `com.example.ex.Repository`. Les neuf interfaces étendent `JpaRepository<Entité, Long>`.
Au démarrage, les logs doivent afficher : `Found 9 JPA repository interfaces`.

## 1. Choix d'interface

| Interface | Étend | Justification |
|---|---|---|
| IAgenceRepository | JpaRepository<Agence, Long> | CRUD complet, `findAll` renvoie une `List`, tri/pagination disponibles pour lister les agences. |
| IEmployeRepository | JpaRepository<Employe, Long> | CRUD complet avec `List`, pagination utile pour les listes d'employés. |
| IVehiculeRepository | JpaRepository<Vehicule, Long> | CRUD complet ; tri par tarif ou marque possible avec `Sort`. |
| IEquipementRepository | JpaRepository<Equipement, Long> | CRUD complet ; `getReferenceById` utile pour associer un équipement à un véhicule sans le charger. |
| IClientRepository | JpaRepository<Client, Long> | CRUD complet, liste et pagination des clients. |
| IReservationRepository | JpaRepository<Reservation, Long> | CRUD complet ; tri par date de début avec `Sort.by("dateDebut")`. |
| IContratRepository | JpaRepository<Contrat, Long> | CRUD complet, `findAll` renvoie une `List`, `saveAndFlush` disponible. Les suppressions passent par le contexte de persistance (cascade + orphanRemoval sur les paiements). |
| IPaiementRepository | JpaRepository<Paiement, Long> | Sert surtout à **lire** les paiements ; la création/suppression passe par le Contrat (composition). |
| IMaintenanceRepository | JpaRepository<Maintenance, Long> | CRUD complet ; tri par date possible. |

À retenir :
- `save` avec id `null` → `persist` (INSERT) ; avec id renseigné → `merge` (SELECT puis UPDATE).
- `findById` renvoie un `Optional<T>` : jamais de `get()` sans vérification.
- `deleteById` ne lève **aucune** exception si l'id n'existe pas (Spring Data 3).
- `deleteAllInBatch` / `deleteAllByIdInBatch` contournent le contexte de persistance : pas de cascade ni d'orphanRemoval → à éviter sur `Contrat`.
- `@Repository` est inutile sur une interface Spring Data : le proxy est généré au démarrage.

## 2. Anomalies SonarQube for IDE / corrections

| Anomalie | Règle / explication | Correction apportée |
|---|---|---|
| Lignes parasites dans `application.properties` (`10:10`, `Achweek ·`, `Modifié`) | Texte collé par erreur : Spring les lit comme des propriétés inconnues (configuration invalide / code mort). | Lignes supprimées ; ajout de `logging.level.org.hibernate.SQL=DEBUG` exigé en prérequis. |
| Un seul repository présent (`IVehiculeRepository`) | Couche Repository incomplète : 8 entités sans accès aux données. | Création des 8 interfaces manquantes, toutes `JpaRepository<Entité, Long>`. |
| `JpaRepository<Vehicule,Long>{` sans espaces | Convention de formatage (lisibilité). | Reformaté : `JpaRepository<Vehicule, Long> {`. |
| Noms de packages en majuscule (`Domain`, `Repository`, `Services`, `WebController`) | `java:S120` — les noms de packages doivent respecter `^[a-z_]+(\.[a-z_][a-z0-9_]*)*$`. | À corriger dans IntelliJ : clic droit sur le package → *Refactor > Rename* (`domain`, `repository`, `service`, `web.controller`). Non fait automatiquement pour ne pas casser les imports et l'historique Git. |
| `CategorieVehicule` / `StatutVehicule` : `;` inutile après la dernière constante | Point-virgule superflu (instruction vide), signalé comme code inutile. | Retiré : `CITADINE, BERLINE, SUV, UTILITAIRE` et `DISPONIBLE, LOUE, MAINTENANCE`. |
