package tn.esprit.mohamekmalektebbini_4ssa3.controllers;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Maintenance;
import tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces.IMaintenanceService;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/maintenance")
public class MaintenanceController {

    IMaintenanceService maintenanceService;

    @PostMapping("/ajouter")
    public Maintenance ajouterMaintenance(@RequestBody Maintenance m) {
        return maintenanceService.ajouterMaintenance(m);
    }

    @PutMapping("/modifier")
    public Maintenance updateMaintenance(@RequestBody Maintenance m) {
        return maintenanceService.updateMaintenance(m);
    }

    @DeleteMapping("/supprimer/{id}")
    public void deleteMaintenance(@PathVariable Long id) {
        maintenanceService.deleteMaintenance(id);
    }

    @GetMapping("/get/{id}")
    public Maintenance getMaintenance(@PathVariable Long id) {
        return maintenanceService.getMaintenance(id);
    }

    @GetMapping("/getAll")
    public List<Maintenance> getMaintenances() {
        return maintenanceService.getMaintenances();
    }

    // ===================== Atelier Keywords =====================

    // 16
    @GetMapping("/dateFinEntre/{dateDebut}/{dateFin}")
    public List<Maintenance> getMaintenancesFinEntre(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return maintenanceService.getMaintenancesFinEntre(dateDebut, dateFin);
    }
}
