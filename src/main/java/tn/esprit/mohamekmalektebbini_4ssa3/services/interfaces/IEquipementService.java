package tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces;

import tn.esprit.mohamekmalektebbini_4ssa3.entity.Equipement;
import java.util.List;

public interface IEquipementService {
    Equipement ajouterEquipement(Equipement e);
    Equipement updateEquipement(Equipement e);
    void deleteEquipement(Long id);
    Equipement getEquipement(Long id);
    List<Equipement> getEquipements();
}