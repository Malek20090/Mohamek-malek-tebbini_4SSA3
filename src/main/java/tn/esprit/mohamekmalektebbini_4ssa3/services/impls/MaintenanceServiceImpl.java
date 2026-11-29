package tn.esprit.mohamekmalektebbini_4ssa3.services.impls;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Maintenance;
import tn.esprit.mohamekmalektebbini_4ssa3.repositories.MaintenanceRepository;
import tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces.IMaintenanceService;
import java.util.List;

@AllArgsConstructor
@Service
public class MaintenanceServiceImpl implements IMaintenanceService {

    MaintenanceRepository maintenanceRepository;

    @Override
    public Maintenance ajouterMaintenance(Maintenance m) {
        return maintenanceRepository.save(m);
    }

    @Override
    public Maintenance updateMaintenance(Maintenance m) {
        return maintenanceRepository.save(m);
    }

    @Override
    public void deleteMaintenance(Long id) {
        maintenanceRepository.deleteById(id);
    }

    @Override
    public Maintenance getMaintenance(Long id) {
        return maintenanceRepository.findById(id).orElse(null);
    }

    @Override
    public List<Maintenance> getMaintenances() {
        return maintenanceRepository.findAll();
    }

    // ===================== Atelier Keywords =====================

    @Override
    public List<Maintenance> getMaintenancesFinEntre(LocalDate dateDebut, LocalDate dateFin) {
        return maintenanceRepository.findByDateFinBetween(dateDebut, dateFin);
    }
}
