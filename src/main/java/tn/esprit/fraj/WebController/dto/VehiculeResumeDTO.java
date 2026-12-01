package tn.esprit.fraj.WebController.dto;

// DTO resume : utilise pour les listes (catalogue, resultats de recherche)
public record VehiculeResumeDTO(Long id, String immatriculation, String marque, String modele) { }
