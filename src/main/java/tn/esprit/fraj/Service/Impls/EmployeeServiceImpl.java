package tn.esprit.fraj.Service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.fraj.Repository.IEmployeeRepository;
import tn.esprit.fraj.Service.IEmployeeServices;
import tn.esprit.fraj.domaine.Employee;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements IEmployeeServices {

    private final IEmployeeRepository iEmployeeRepository;

    @Override
    public Employee getById(long id) {
        return iEmployeeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("employee not found"));
    }

    @Override
    public Employee add(Employee employee) {
        return iEmployeeRepository.save(employee);
    }

    @Override
    public Employee update(Employee employee) {
        return iEmployeeRepository.save(employee);
    }

    @Override
    public void deleteById(Long id) {
        iEmployeeRepository.deleteById(id);
    }

    @Override
    public List<Employee> findAll() {
        return iEmployeeRepository.findAll();
    }
}
