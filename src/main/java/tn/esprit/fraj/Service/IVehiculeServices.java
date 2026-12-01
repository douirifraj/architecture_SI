package tn.esprit.fraj.Service;

import tn.esprit.fraj.WebController.dto.NbVehiculesAgenceDTO;
import tn.esprit.fraj.WebController.dto.VehiculeRequestDTO;
import tn.esprit.fraj.WebController.dto.VehiculeResponseDTO;
import tn.esprit.fraj.WebController.dto.VehiculeResumeDTO;
import tn.esprit.fraj.domaine.StatutVehicule;
import tn.esprit.fraj.domaine.categorieVehicule;
import tn.esprit.fraj.domaine.vehicule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeServices {

    // ===== Etape 4 : DTO =====
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    // ===== Ateliers precedents =====
    vehicule getById(long id);
    vehicule add(vehicule vehicule);
    vehicule update(vehicule vehicule);
    void deleteById(Long id);
    vehicule assignToAgence(long idVehicule, long idagence);
    vehicule assignTo(long idVehicule, long iddoc);
    vehicule assignToEquipement(long idVehicule, long idEquipement);
    vehicule unassignToAgence(long idVehicule, long idagence);
    vehicule unassignToEquipement(long idVehicule, long idEquipement);
    vehicule addVehiculeAndAssignToAgence(vehicule vehicule, long idagence);
    List<vehicule> getAllBycat(categorieVehicule categorie);
    List<vehicule> getAllByCatAndTarif(categorieVehicule categorie, BigDecimal min, BigDecimal max);

    // ===== Etape 6 : Keywords =====
    List<VehiculeResumeDTO> findByMarque(String marque);                                          // K1
    List<VehiculeResumeDTO> findByCategorieAndStatut(categorieVehicule categorie, StatutVehicule statut); // K2
    List<VehiculeResumeDTO> findByTarifEntre(BigDecimal min, BigDecimal max);                     // K3
    List<VehiculeResumeDTO> findByModeleContenant(String motCle);                                 // K4
    List<VehiculeResumeDTO> findByCategories(List<categorieVehicule> categories);                 // K5
    boolean existsByImmatriculation(String immatriculation);                                      // K6
    long countByStatut(StatutVehicule statut);                                                    // K7
    List<VehiculeResumeDTO> findTroisMoinsChers();                                                // K8
    List<VehiculeResumeDTO> findByAgence(Long agenceId);                                          // K9
    List<VehiculeResumeDTO> findSansAgence();                                                     // K10

    // ===== Etape 7 : jointures =====
    List<VehiculeResumeDTO> findByVilleAgence(String ville);                // J1
    List<VehiculeResumeDTO> findByEquipement(String libelle);               // J2
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);            // J3
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);           // J4
    List<VehiculeResumeDTO> findJamaisReserves();                           // J5
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);            // J6
    VehiculeResponseDTO findByIdAvecEquipements(Long id);                   // J7
    List<NbVehiculesAgenceDTO> compterParAgence();                          // J8
}
