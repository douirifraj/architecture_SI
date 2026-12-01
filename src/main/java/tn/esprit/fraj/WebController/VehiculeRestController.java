package tn.esprit.fraj.WebController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.fraj.Service.IVehiculeServices;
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

@Tag(name = "Vehicule", description = "Gestion de la flotte de vehicules")
@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeServices vehiculeServices;

    // ===================== Etapes 4 et 5 : DTO + validation =====================

    @Operation(summary = "Lister les vehicules (format resume)")
    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeServices.findAll();
    }

    @Operation(summary = "Afficher un vehicule (DTO detaille)")
    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return vehiculeServices.findById(id);
    }

    @Operation(summary = "Creer un vehicule (donnees validees)")
    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeServices.create(dto));
    }

    // ===================== Etape 6 : Keywords =====================

    @Operation(summary = "K1 - Vehicules d'une marque")
    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeServices.findByMarque(marque);
    }

    @Operation(summary = "K2 - Vehicules d'une categorie ET d'un statut")
    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(@PathVariable categorieVehicule categorie,
                                                            @PathVariable StatutVehicule statut) {
        return vehiculeServices.findByCategorieAndStatut(categorie, statut);
    }

    @Operation(summary = "K3 - Tarif entre min et max (tri croissant)")
    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarif(@PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return vehiculeServices.findByTarifEntre(min, max);
    }

    @Operation(summary = "K4 - Modele contenant un mot-cle (insensible a la casse)")
    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModele(@PathVariable String motCle) {
        return vehiculeServices.findByModeleContenant(motCle);
    }

    @Operation(summary = "K5 - Vehicules d'une liste de categories (ex. SUV,BERLINE)")
    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<categorieVehicule> categories) {
        return vehiculeServices.findByCategories(categories);
    }

    @Operation(summary = "K6 - Une immatriculation existe-t-elle deja ?")
    @GetMapping("/recherche/existe/{immatriculation}")
    public boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeServices.existsByImmatriculation(immatriculation);
    }

    @Operation(summary = "K7 - Nombre de vehicules dans un statut")
    @GetMapping("/recherche/count/{statut}")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeServices.countByStatut(statut);
    }

    @Operation(summary = "K8 - Les 3 vehicules les moins chers")
    @GetMapping("/recherche/moins-chers")
    public List<VehiculeResumeDTO> findTroisMoinsChers() {
        return vehiculeServices.findTroisMoinsChers();
    }

    @Operation(summary = "K9 - Vehicules d'une agence (par son id)")
    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return vehiculeServices.findByAgence(agenceId);
    }

    @Operation(summary = "K10 - Vehicules sans agence")
    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return vehiculeServices.findSansAgence();
    }

    // ===================== Etape 7 : jointures =====================

    @Operation(summary = "J1 - Vehicules des agences d'une ville")
    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByVille(@PathVariable String ville) {
        return vehiculeServices.findByVilleAgence(ville);
    }

    @Operation(summary = "J2 - Vehicules possedant un equipement donne")
    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return vehiculeServices.findByEquipement(libelle);
    }

    @Operation(summary = "J3 - Vehicules possedant au moins N equipements")
    @GetMapping("/equipements/min/{n}")
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(@PathVariable long n) {
        return vehiculeServices.findAvecAuMoinsNEquipements(n);
    }

    @Operation(summary = "J4 - Vehicules deja reserves par un client")
    @GetMapping("/client/{clientId}")
    public List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) {
        return vehiculeServices.findReservesParClient(clientId);
    }

    @Operation(summary = "J5 - Vehicules jamais reserves")
    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vehiculeServices.findJamaisReserves();
    }

    @Operation(summary = "J6 - Vehicules en maintenance a une date (format AAAA-MM-JJ)")
    @GetMapping("/maintenance/{date}")
    public List<VehiculeResumeDTO> findEnMaintenanceLe(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return vehiculeServices.findEnMaintenanceLe(date);
    }

    @Operation(summary = "J7 - Vehicule avec agence et equipements (JOIN FETCH, une seule requete)")
    @GetMapping("/{id}/details")
    public VehiculeResponseDTO findByIdAvecEquipements(@PathVariable Long id) {
        return vehiculeServices.findByIdAvecEquipements(id);
    }

    @Operation(summary = "J8 - Nombre de vehicules par agence")
    @GetMapping("/stats/par-agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return vehiculeServices.compterParAgence();
    }

    // ===================== Ateliers precedents =====================

    @Operation(summary = "Modifier un vehicule")
    @PutMapping("update")
    public vehicule update(@RequestBody vehicule vehicule) {
        return vehiculeServices.update(vehicule);
    }

    @Operation(summary = "Supprimer un vehicule par son id")
    @DeleteMapping("delete/{id}")
    public void delete(@PathVariable Long id) {
        vehiculeServices.deleteById(id);
    }

    @PutMapping("/{idVehicule}/{idAgence}")
    vehicule assignToAgence(@PathVariable long idVehicule, @PathVariable long idAgence) {
        return vehiculeServices.assignToAgence(idVehicule, idAgence);
    }

    @PutMapping("/assignToEquipement/{idVehicule}/{idEquipement}")
    vehicule assignToEquipement(@PathVariable long idVehicule, @PathVariable long idEquipement) {
        return vehiculeServices.assignToEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/unassignToAgence/{idVehicule}/{idAgence}")
    vehicule unassignToAgence(@PathVariable long idVehicule, @PathVariable long idAgence) {
        return vehiculeServices.unassignToAgence(idVehicule, idAgence);
    }

    @PutMapping("/unassignToEquipement/{idVehicule}/{idEquipement}")
    vehicule unassignToEquipement(@PathVariable long idVehicule, @PathVariable long idEquipement) {
        return vehiculeServices.unassignToEquipement(idVehicule, idEquipement);
    }

    @PostMapping("/addVehiculeAndAssignToAgence/{idAgence}")
    vehicule addVehiculeAndAssignToAgence(@RequestBody vehicule vehicule, @PathVariable long idAgence) {
        return vehiculeServices.addVehiculeAndAssignToAgence(vehicule, idAgence);
    }

    @GetMapping("listbycategorie/{categorie}")
    List<vehicule> afficherVehicules(@PathVariable categorieVehicule categorie) {
        return vehiculeServices.getAllBycat(categorie);
    }

    @GetMapping("listbycategorieAndTarif/{categorie}/{min}/{max}")
    List<vehicule> afficherVehiculesParTarif(@PathVariable categorieVehicule categorie,
                                             @PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return vehiculeServices.getAllByCatAndTarif(categorie, min, max);
    }
}
