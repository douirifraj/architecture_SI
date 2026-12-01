package tn.esprit.fraj.WebController.mapper;

import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.fraj.WebController.dto.VehiculeRequestDTO;
import tn.esprit.fraj.WebController.dto.VehiculeResponseDTO;
import tn.esprit.fraj.WebController.dto.VehiculeResumeDTO;
import tn.esprit.fraj.domaine.Equipements;
import tn.esprit.fraj.domaine.vehicule;

import java.util.List;

// builder desactive : l'entite "vehicule" (minuscule) est creee par new + setters
@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true))
public interface VehiculeMapper {

    // 1. Entite -> DTO detaille
    @Mapping(target = "id", source = "idVehicule")
    @Mapping(target = "nomAgence", source = "agence.nomAgence")
    @Mapping(target = "libellesEquipements", source = "equipements")
    VehiculeResponseDTO toDto(vehicule vehicule);

    // 2. Entite -> DTO resume
    // (l'id s'appelle idVehicule dans notre entite, d'ou le @Mapping)
    @Mapping(target = "id", source = "idVehicule")
    VehiculeResumeDTO toResumeDto(vehicule vehicule);

    List<VehiculeResumeDTO> toResumeDtoList(List<vehicule> vehicules);

    // 3. DTO -> Entite
    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)          // resolue par le service
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    vehicule toEntity(VehiculeRequestDTO dto);

    // 4. Conversion d'un element de la collection d'equipements
    default String toLibelle(Equipements equipement) {
        return equipement.getLibelle();
    }
}
