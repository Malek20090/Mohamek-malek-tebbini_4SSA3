package tn.esprit.mohamekmalektebbini_4ssa3.repositories;

import java.util.List;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation,Long> {

    // Partie V - Dates
    List<Reservation> findByDateDebutAfter(LocalDate date);    // 14
    List<Reservation> findByDateFinBefore(LocalDate date);     // 15
}
