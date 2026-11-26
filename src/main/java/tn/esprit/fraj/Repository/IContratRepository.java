package tn.esprit.fraj.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.fraj.domaine.Contrat;

public interface IContratRepository extends JpaRepository<Contrat, Long> {
}
