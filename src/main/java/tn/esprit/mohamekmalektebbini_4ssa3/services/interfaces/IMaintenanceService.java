package tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces;


import tn.esprit.mohamekmalektebbini_4ssa3.entity.Maintenance;
import java.util.List;

public interface IMaintenanceService {
    Maintenance ajouterMaintenance(Maintenance m);
    Maintenance updateMaintenance(Maintenance m);
    void deleteMaintenance(Long id);
    Maintenance getMaintenance(Long id);
    List<Maintenance> getMaintenances();
}