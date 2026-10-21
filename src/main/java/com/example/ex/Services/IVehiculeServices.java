package com.example.ex.Services;
import com.example.ex.Domain.Vehicule;


public interface IVehiculeServices {
    Vehicule getById (Long id);
    Vehicule add (Vehicule vehicule);
    Vehicule update(Vehicule vehicule);
    void deleteById(long id);


}
