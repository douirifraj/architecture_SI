package tn.esprit.fraj.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.fraj.domaine.Client;

public interface IClientRepository extends JpaRepository<Client, Long> {
}
