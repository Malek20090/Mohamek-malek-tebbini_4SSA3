package tn.esprit.mohamekmalektebbini_4ssa3.services.impls;

import tn.esprit.mohamekmalektebbini_4ssa3.entity.Agence;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Equipement;
import tn.esprit.mohamekmalektebbini_4ssa3.repositories.AgenceRepository;
import tn.esprit.mohamekmalektebbini_4ssa3.repositories.EquipementRepository;
import java.util.ArrayList;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Vehicule;
import tn.esprit.mohamekmalektebbini_4ssa3.repositories.VehiculeRepository;
import tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces.IVehiculeService;
import java.util.List;

@AllArgsConstructor
@Service
public class VehiculeServiceImpl implements IVehiculeService {

    VehiculeRepository vehiculeRepository;
    AgenceRepository agenceRepository;
    EquipementRepository equipementRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule v) {
        return vehiculeRepository.save(v);
    }

    @Override
    public Vehicule updateVehicule(Vehicule v) {
        return vehiculeRepository.save(v);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule getVehicule(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Vehicule> getVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Agence agence = agenceRepository.findById(idAgence).orElse(null);
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Equipement equipement = equipementRepository.findById(idEquipement).orElse(null);

        // si la liste n'existe pas encore, on la crée
        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new ArrayList<>());
        }
        // éviter d'ajouter deux fois le même équipement
        if (!vehicule.getEquipements().contains(equipement)) {
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Equipement equipement = equipementRepository.findById(idEquipement).orElse(null);

        if (vehicule.getEquipements() != null) {
            vehicule.getEquipements().remove(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }
}
