package tn.esprit.mohamekmalektebbini_4ssa3.services.impls;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Reservation;
import tn.esprit.mohamekmalektebbini_4ssa3.repositories.ReservationRepository;
import tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces.IReservationService;
import java.util.List;

@AllArgsConstructor
@Service
public class ReservationServiceImpl implements IReservationService {

    ReservationRepository reservationRepository;

    @Override
    public Reservation ajouterReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public Reservation updateReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public Reservation getReservation(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public List<Reservation> getReservations() {
        return reservationRepository.findAll();
    }

    // ===================== Atelier Keywords =====================

    @Override
    public List<Reservation> getReservationsDebutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    @Override
    public List<Reservation> getReservationsFinAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }
}
