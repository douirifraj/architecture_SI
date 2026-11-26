package tn.esprit.fraj.Service;

import tn.esprit.fraj.domaine.Employee;

import java.util.List;

public interface IEmployeeServices {
    Employee getById(long id);
    Employee add(Employee employee);
    Employee update(Employee employee);
    void deleteById(Long id);
    List<Employee> findAll();
}
