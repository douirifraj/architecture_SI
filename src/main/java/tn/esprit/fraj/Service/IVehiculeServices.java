package tn.esprit.fraj.Service;

import tn.esprit.fraj.domaine.categorieVehicule;
import tn.esprit.fraj.domaine.vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeServices {
    vehicule getById(long id);
    vehicule add(vehicule vehicule);
    vehicule update(vehicule vehicule);
    void deleteById(Long id);
    List<vehicule> findAll();
    vehicule assignToAgence(long idVehicule, long idagence);
    vehicule assignTo(long idVehicule, long iddoc);
    vehicule assignToEquipement(long idVehicule, long idEquipement);
    vehicule unassignToAgence(long idVehicule, long idagence);
    vehicule unassignToEquipement(long idVehicule, long idEquipement);
    vehicule addVehiculeAndAssignToAgence(vehicule vehicule, long idagence);
    List<vehicule>getAllBycat(categorieVehicule categorie);
    List<vehicule>getAllByCatAndTarif(categorieVehicule categorie, BigDecimal min, BigDecimal max);
}
