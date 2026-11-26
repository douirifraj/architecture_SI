package tn.esprit.fraj.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.fraj.domaine.Employee;

public interface IEmployeeRepository extends JpaRepository<Employee, Long> {
}
