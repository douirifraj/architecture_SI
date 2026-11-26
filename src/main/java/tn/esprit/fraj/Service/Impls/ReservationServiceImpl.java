package tn.esprit.fraj.Service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.fraj.Repository.IReservationRepository;
import tn.esprit.fraj.Service.IReservationServices;
import tn.esprit.fraj.domaine.Reservation;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationServices {

    private final IReservationRepository iReservationRepository;

    @Override
    public Reservation getById(int id) {
        return iReservationRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("reservation not found"));
    }

    @Override
    public Reservation add(Reservation reservation) {
        return iReservationRepository.save(reservation);
    }

    @Override
    public Reservation update(Reservation reservation) {
        return iReservationRepository.save(reservation);
    }

    @Override
    public void deleteById(Integer id) {
        iReservationRepository.deleteById(id);
    }

    @Override
    public List<Reservation> findAll() {
        return iReservationRepository.findAll();
    }

    @Override
    public List<Reservation> afficherReservationParDate(LocalDate date) {
        return iReservationRepository.afficherReservationParDate(date);
    }
}
