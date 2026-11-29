package tn.esprit.mohamekmalektebbini_4ssa3.controllers;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Reservation;
import tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces.IReservationService;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/reservation")
public class ReservationController {

    IReservationService reservationService;

    @PostMapping("/ajouter")
    public Reservation ajouterReservation(@RequestBody Reservation r) {
        return reservationService.ajouterReservation(r);
    }

    @PutMapping("/modifier")
    public Reservation updateReservation(@RequestBody Reservation r) {
        return reservationService.updateReservation(r);
    }

    @DeleteMapping("/supprimer/{id}")
    public void deleteReservation(@PathVariable Long id) {
        reservationService.deleteReservation(id);
    }

    @GetMapping("/get/{id}")
    public Reservation getReservation(@PathVariable Long id) {
        return reservationService.getReservation(id);
    }

    @GetMapping("/getAll")
    public List<Reservation> getReservations() {
        return reservationService.getReservations();
    }

    // ===================== Atelier Keywords =====================

    // 14 (format de la date : 2026-12-01)
    @GetMapping("/dateDebutApres/{date}")
    public List<Reservation> getReservationsDebutApres(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsDebutApres(date);
    }

    // 15
    @GetMapping("/dateFinAvant/{date}")
    public List<Reservation> getReservationsFinAvant(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsFinAvant(date);
    }
}
