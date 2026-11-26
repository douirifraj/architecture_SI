package tn.esprit.fraj.Service;

import tn.esprit.fraj.domaine.Equipements;

import java.util.List;

public interface IEquipementsServices {
    Equipements getById(long id);
    Equipements add(Equipements equipements);
    Equipements update(Equipements equipements);
    void deleteById(Long id);
    List<Equipements> findAll();
}
