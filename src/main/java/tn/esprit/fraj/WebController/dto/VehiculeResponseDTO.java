package tn.esprit.fraj.WebController.dto;

import tn.esprit.fraj.domaine.StatutVehicule;
import tn.esprit.fraj.domaine.categorieVehicule;

import java.math.BigDecimal;
import java.util.List;

// DTO detaille : consultation d'un vehicule (GET /api/vehicules/{id})
public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        categorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        String nomAgence,                  // nom de l'agence
        List<String> libellesEquipements   // libelles des equipements
) { }
