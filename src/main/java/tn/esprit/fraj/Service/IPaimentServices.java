package tn.esprit.fraj.Service;

import tn.esprit.fraj.domaine.Paiment;

import java.util.List;

public interface IPaimentServices {
    Paiment getById(long id);
    Paiment add(Paiment paiment);
    Paiment update(Paiment paiment);
    void deleteById(Long id);
    List<Paiment> findAll();
}
