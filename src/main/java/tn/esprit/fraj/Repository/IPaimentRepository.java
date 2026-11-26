package tn.esprit.fraj.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.fraj.domaine.Paiment;

public interface IPaimentRepository extends JpaRepository<Paiment, Long> {
}
