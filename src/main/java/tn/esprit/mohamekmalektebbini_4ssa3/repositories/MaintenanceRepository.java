package tn.esprit.mohamekmalektebbini_4ssa3.repositories;

import java.util.List;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Maintenance;

public interface MaintenanceRepository extends JpaRepository<Maintenance,Long> {

    // Partie V - Dates
    List<Maintenance> findByDateFinBetween(LocalDate dateDebut, LocalDate dateFin);   // 16
}
