package tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces;

import java.time.LocalDate;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Reservation;
import java.util.List;

public interface IReservationService {
    Reservation ajouterReservation(Reservation r);
    Reservation updateReservation(Reservation r);
    void deleteReservation(Long id);
    Reservation getReservation(Long id);
    List<Reservation> getReservations();

    // Atelier Keywords
    List<Reservation> getReservationsDebutApres(LocalDate date);
    List<Reservation> getReservationsFinAvant(LocalDate date);
}
