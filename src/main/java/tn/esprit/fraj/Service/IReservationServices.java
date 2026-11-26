package tn.esprit.fraj.Service;

import tn.esprit.fraj.domaine.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationServices {
    Reservation getById(int id);
    Reservation add(Reservation reservation);
    Reservation update(Reservation reservation);
    void deleteById(Integer id);
    List<Reservation> findAll();
    List<Reservation> afficherReservationParDate(LocalDate date);
}
