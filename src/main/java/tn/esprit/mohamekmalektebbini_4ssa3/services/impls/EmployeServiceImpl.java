package tn.esprit.mohamekmalektebbini_4ssa3.services.impls;

import tn.esprit.mohamekmalektebbini_4ssa3.entity.Agence;
import tn.esprit.mohamekmalektebbini_4ssa3.repositories.AgenceRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Employe;
import tn.esprit.mohamekmalektebbini_4ssa3.repositories.EmployeRepository;
import tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces.IEmployeService;
import java.util.List;

@AllArgsConstructor
@Service
public class EmployeServiceImpl implements IEmployeService {

    EmployeRepository employeRepository;
    AgenceRepository agenceRepository;

    @Override
    public Employe ajouterEmploye(Employe e) {
        return employeRepository.save(e);
    }

    @Override
    public Employe updateEmploye(Employe e) {
        return employeRepository.save(e);
    }

    @Override
    public void deleteEmploye(Long id) {
        employeRepository.deleteById(id);
    }

    @Override
    public Employe getEmploye(Long id) {
        return employeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Employe> getEmployes() {
        return employeRepository.findAll();
    }

    @Override
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = employeRepository.findById(idEmploye).orElse(null);
        employe.setAgence(null);
        return employeRepository.save(employe);
    }

    @Override
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = employeRepository.findById(idEmploye).orElse(null);
        Agence agence = agenceRepository.findById(idAgence).orElse(null);

        // un employé ne peut appartenir qu'à une seule agence : il faut d'abord le désaffecter
        if (employe.getAgence() != null) {
            throw new RuntimeException("L'employé appartient déjà à une agence, il faut le désaffecter d'abord");
        }

        employe.setAgence(agence);
        return employeRepository.save(employe);
    }
}
