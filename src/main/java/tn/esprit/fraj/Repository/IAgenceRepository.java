package tn.esprit.fraj.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.fraj.domaine.Agence;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
}
