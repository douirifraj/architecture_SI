package tn.esprit.fraj.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.fraj.domaine.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Integer> {
    @Query("""
SELECT res
 From Reservation res
 where res.dateDebut between :d and current_date
""")
    List<Reservation> afficherReservationParDate (@Param("d")LocalDate date);

}
