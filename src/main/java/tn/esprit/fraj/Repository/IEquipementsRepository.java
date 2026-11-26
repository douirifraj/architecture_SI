package tn.esprit.fraj.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.fraj.domaine.Equipements;

public interface IEquipementsRepository extends JpaRepository<Equipements, Long> {
}
