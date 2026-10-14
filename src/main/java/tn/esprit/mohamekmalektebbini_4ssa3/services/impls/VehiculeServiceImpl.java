package tn.esprit.mohamekmalektebbini_4ssa3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Vehicule;
import tn.esprit.mohamekmalektebbini_4ssa3.repositories.VehiculeRepository;
import tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces.IVehiculeService;
import java.util.List;

@AllArgsConstructor
@Service
public class VehiculeServiceImpl implements IVehiculeService {

    VehiculeRepository vehiculeRepository;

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
}