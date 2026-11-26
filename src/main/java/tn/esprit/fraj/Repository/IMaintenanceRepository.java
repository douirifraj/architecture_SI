package tn.esprit.fraj.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.fraj.domaine.Maintenance;

public interface IMaintenanceRepository extends JpaRepository<Maintenance, Integer> {
}
