package tn.esprit.fraj.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.fraj.domaine.categorieVehicule;
import tn.esprit.fraj.domaine.vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository  extends JpaRepository<vehicule,Long> {
    List<vehicule> findByCategorie(categorieVehicule categrie );
    List<vehicule> findByCategorieAndTarifJournalierBetween(categorieVehicule categorie, BigDecimal min, BigDecimal max );
}
