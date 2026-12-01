package tn.esprit.fraj.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.fraj.WebController.dto.NbVehiculesAgenceDTO;
import tn.esprit.fraj.domaine.StatutVehicule;
import tn.esprit.fraj.domaine.categorieVehicule;
import tn.esprit.fraj.domaine.vehicule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository extends JpaRepository<vehicule, Long> {

    // ===== Ateliers precedents =====
    List<vehicule> findByCategorie(categorieVehicule categrie);
    List<vehicule> findByCategorieAndTarifJournalierBetween(categorieVehicule categorie, BigDecimal min, BigDecimal max);

    @Query("SELECT DISTINCT v FROM vehicule v JOIN v.reservations res JOIN res.client c WHERE c.email = :email")
    List<vehicule> afficherVehiculeReserves(@Param("email") String email);

    // ===== Etape 6 : methodes avec Keywords =====
    // K1 - vehicules d'une marque
    List<vehicule> findByMarque(String marque);

    // K2 - vehicules d'une categorie ET d'un statut
    List<vehicule> findByCategorieAndStatut(categorieVehicule categorie, StatutVehicule statut);

    // K3 - tarif entre min et max, tries par tarif croissant
    List<vehicule> findByTarifJournalierBetweenOrderByTarifJournalierAsc(BigDecimal min, BigDecimal max);

    // K4 - modele contenant un mot-cle, sans tenir compte de la casse
    List<vehicule> findByModeleContainingIgnoreCase(String motCle);

    // K5 - vehicules appartenant a une liste de categories
    List<vehicule> findByCategorieIn(List<categorieVehicule> categories);

    // K6 - une immatriculation existe-t-elle deja ?
    boolean existsByImmatriculation(String immatriculation);

    // K7 - nombre de vehicules dans un statut
    long countByStatut(StatutVehicule statut);

    // K8 - les 3 vehicules les moins chers
    List<vehicule> findTop3ByOrderByTarifJournalierAsc();

    // K9 - vehicules d'une agence (par son id)
    List<vehicule> findByAgenceIdAgence(Long agenceId);

    // K10 - vehicules sans agence
    List<vehicule> findByAgenceIsNull();

    // ===== Etape 7 : methodes avec jointures (JPQL) =====
    // J1 - vehicules des agences d'une ville
    @Query("SELECT v FROM vehicule v JOIN v.agence a WHERE a.ville = :ville")
    List<vehicule> findByVilleAgence(@Param("ville") String ville);

    // J2 - vehicules possedant un equipement donne
    @Query("SELECT DISTINCT v FROM vehicule v JOIN v.equipements e WHERE e.libelle = :libelle")
    List<vehicule> findByEquipement(@Param("libelle") String libelle);

    // J3 - vehicules possedant au moins N equipements
    @Query("""
            SELECT v FROM vehicule v JOIN v.equipements e
            GROUP BY v
            HAVING COUNT(e) >= :n
            """)
    List<vehicule> findAvecAuMoinsNEquipements(@Param("n") long n);

    // J4 - vehicules deja reserves par un client (vehicule -> Reservation -> Client)
    @Query("SELECT DISTINCT v FROM vehicule v JOIN v.reservations r JOIN r.client c WHERE c.idClient = :clientId")
    List<vehicule> findReservesParClient(@Param("clientId") Long clientId);

    // J5 - vehicules jamais reserves
    @Query("SELECT v FROM vehicule v LEFT JOIN v.reservations r WHERE r IS NULL")
    List<vehicule> findJamaisReserves();

    // J6 - vehicules en maintenance a une date (dateFin nulle = maintenance en cours)
    @Query("""
            SELECT DISTINCT v FROM vehicule v JOIN v.maintenances m
            WHERE m.dateDebut <= :date
              AND (m.dateFin IS NULL OR m.dateFin >= :date)
            """)
    List<vehicule> findEnMaintenanceLe(@Param("date") LocalDate date);

    // J7 - un vehicule avec son agence et ses equipements en une seule requete
    @Query("SELECT v FROM vehicule v LEFT JOIN FETCH v.agence LEFT JOIN FETCH v.equipements WHERE v.idVehicule = :id")
    Optional<vehicule> findByIdAvecEquipements(@Param("id") Long id);

    // J8 - nombre de vehicules par agence, directement en DTO
    @Query("""
            SELECT new tn.esprit.fraj.WebController.dto.NbVehiculesAgenceDTO(a.nomAgence, COUNT(v))
            FROM Agence a LEFT JOIN a.vehicules v
            GROUP BY a.idAgence, a.nomAgence
            """)
    List<NbVehiculesAgenceDTO> compterParAgence();
}
