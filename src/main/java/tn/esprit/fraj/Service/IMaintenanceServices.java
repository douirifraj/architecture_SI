package tn.esprit.fraj.Service;

import tn.esprit.fraj.WebController.dto.MaintenanceDTO;
import tn.esprit.fraj.domaine.Maintenance;

import java.util.List;

public interface IMaintenanceServices {
    MaintenanceDTO getById(int id);
    Maintenance add(Maintenance maintenance);
    Maintenance update(Maintenance maintenance);
    void deleteById(Integer id);
    List<Maintenance> findAll();
}
