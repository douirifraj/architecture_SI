package tn.esprit.fraj.WebController.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.fraj.domaine.Maintenance;

@Mapper(componentModel = "spring")
public interface MaintenanceMapper {

    @Mapping(target = "idMaintenance", source = "idMaintenance")
    @Mapping(target = "idVehicule", source = "vehicule.idVehicule")
    MaintenanceDTO toDto(Maintenance maintenance);
}
