package com.example.ex.Services;

import com.example.ex.Domain.Paiement;
import java.util.List;

/**
 * Lecture seule : les paiements sont créés, modifiés et supprimés via leur Contrat (composition).
 */
public interface IPaiementService {

    Paiement findById(Long id);

    List<Paiement> findAll();
}
