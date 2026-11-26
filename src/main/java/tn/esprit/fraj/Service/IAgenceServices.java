package tn.esprit.fraj.Service;

import tn.esprit.fraj.domaine.Agence;

import java.util.List;

public interface IAgenceServices {
    Agence getById(long id);
    Agence add(Agence agence);
    Agence update(Agence agence);
    void deleteById(Long id);
    List<Agence> findAll();
}
