package tn.esprit.fraj.Service;

import tn.esprit.fraj.domaine.Client;

import java.util.List;

public interface IClientServices {
    Client getById(long id);
    Client add(Client client);
    Client update(Client client);
    void deleteById(Long id);
    List<Client> findAll();
}
