package tn.esprit.fraj.Service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.fraj.Repository.IMaintenanceRepository;
import tn.esprit.fraj.Service.IMaintenanceServices;
import tn.esprit.fraj.WebController.dto.MaintenanceDTO;
import tn.esprit.fraj.WebController.dto.MaintenanceMapper;
import tn.esprit.fraj.domaine.Maintenance;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceServices {

    private final IMaintenanceRepository iMaintenanceRepository;
    private final MaintenanceMapper maintenanceMapper;

    @Override
    public MaintenanceDTO getById(int id) {
        Maintenance maintenance = iMaintenanceRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("maintenance not found"));
        return maintenanceMapper.toDto(maintenance);
    }

    @Override
    public Maintenance add(Maintenance maintenance) {
        return iMaintenanceRepository.save(maintenance);
    }

    @Override
    public Maintenance update(Maintenance maintenance) {
        return iMaintenanceRepository.save(maintenance);
    }

    @Override
    public void deleteById(Integer id) {
        iMaintenanceRepository.deleteById(id);
    }

    @Override
    public List<Maintenance> findAll() {
        return iMaintenanceRepository.findAll();
    }
}
