package tn.esprit.fraj.Service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.fraj.Repository.IAgenceRepository;
import tn.esprit.fraj.Repository.IEquipementsRepository;
import tn.esprit.fraj.Repository.IVehiculeRepository;
import tn.esprit.fraj.Service.IVehiculeServices;
import tn.esprit.fraj.domaine.Agence;
import tn.esprit.fraj.domaine.Equipements;
import tn.esprit.fraj.domaine.categorieVehicule;
import tn.esprit.fraj.domaine.vehicule;

import java.math.BigDecimal;
import java.util.List;
@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeServices {

    private final IVehiculeRepository iVehiculeRepository;
    private final IAgenceRepository iAgenceRepository;
    private final IEquipementsRepository iEquipementsRepository;


    @Override
    public vehicule getById(long id) {
        return iVehiculeRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("vehicule not found"));
    }

    @Override
    public vehicule add(vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public vehicule update(vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteById(Long id) {
        iVehiculeRepository.deleteById(id);

    }

    @Override
    public List<vehicule> findAll() {
        return iVehiculeRepository.findAll();
    }

    @Override
    public vehicule assignToAgence(long idVehicule, long idagence) {
        vehicule vehicule = iVehiculeRepository.findById(idVehicule).orElseThrow(() -> new EntityNotFoundException("vehicule not found"));
        Agence agence = iAgenceRepository.findById(idagence).orElseThrow(() -> new EntityNotFoundException("agence not found"));
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public vehicule assignTo(long idVehicule, long iddoc) {
        return null;
    }


    @Override
    public vehicule assignToEquipement(long idVehicule, long idEquipement) {
        vehicule vehicule = iVehiculeRepository.findById(idVehicule).orElseThrow(() -> new EntityNotFoundException("vehicule not found"));
        Equipements equipement = iEquipementsRepository.findById(idEquipement).orElseThrow(() -> new EntityNotFoundException("Équipement not found"));
        vehicule.getEquipements().add(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public vehicule unassignToAgence(long idVehicule, long idagence) {
        vehicule vehicule = iVehiculeRepository.findById(idVehicule).orElseThrow(() -> new EntityNotFoundException("vehicule not found"));
        Agence agence = iAgenceRepository.findById(idagence).orElseThrow(() -> new EntityNotFoundException("agence not found"));
        vehicule.setAgence(null);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public vehicule unassignToEquipement(long idVehicule, long idEquipement) {
        vehicule vehicule = iVehiculeRepository.findById(idVehicule).orElseThrow(() -> new EntityNotFoundException("vehicule not found"));
        Equipements equipement = iEquipementsRepository.findById(idEquipement).orElseThrow(() -> new EntityNotFoundException("Équipement not found"));
        vehicule.getEquipements().remove(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public vehicule addVehiculeAndAssignToAgence(vehicule vehicule, long idagence) {
        Agence agence = iAgenceRepository.findById(idagence).orElseThrow(() -> new EntityNotFoundException("agence not found"));
        //affectation agence a vehicule
        vehicule.setAgence(agence);
        //save : ajoute le vehicule + ses equipements grace au cascade PERSIST
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public List<vehicule> getAllBycat(categorieVehicule categorie) {
        return iVehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<vehicule> getAllByCatAndTarif(categorieVehicule categorie, BigDecimal min, BigDecimal max) {
        return iVehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, min, max);
    }


}
