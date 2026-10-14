package tn.esprit.mohamekmalektebbini_4ssa3.services.impls;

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
}