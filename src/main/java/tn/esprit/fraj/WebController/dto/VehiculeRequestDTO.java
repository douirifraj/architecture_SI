package tn.esprit.fraj.WebController.dto;

import jakarta.validation.constraints.*;
import tn.esprit.fraj.domaine.categorieVehicule;

import java.math.BigDecimal;

// DTO de requete : donnees saisies a la creation (pas d'id, pas de statut)
public record VehiculeRequestDTO(
        @NotBlank(message = "L'immatriculation est obligatoire")
        @Pattern(regexp = "^[0-9]{1,3}TU[0-9]{1,4}$",
                message = "Format d'immatriculation invalide (ex. 120TU1001)")
        String immatriculation,

        @NotBlank(message = "La marque est obligatoire")
        @Size(max = 30, message = "La marque ne doit pas depasser 30 caracteres")
        String marque,

        @NotBlank(message = "Le modele est obligatoire")
        @Size(max = 30, message = "Le modele ne doit pas depasser 30 caracteres")
        String modele,

        @NotNull(message = "La categorie est obligatoire")
        categorieVehicule categorie,

        @NotNull(message = "Le tarif journalier est obligatoire")
        @Positive(message = "Le tarif journalier doit etre strictement positif")
        BigDecimal tarifJournalier,

        @NotNull(message = "L'agence est obligatoire")
        Long agenceId
) { }
