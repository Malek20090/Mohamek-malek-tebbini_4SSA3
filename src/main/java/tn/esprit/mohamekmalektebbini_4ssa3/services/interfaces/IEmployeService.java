package tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces;

import tn.esprit.mohamekmalektebbini_4ssa3.entity.Employe;
import java.util.List;

public interface IEmployeService {
    Employe ajouterEmploye(Employe e);
    Employe updateEmploye(Employe e);
    void deleteEmploye(Long id);
    Employe getEmploye(Long id);
    List<Employe> getEmployes();
    Employe desaffecterEmploye(Long idEmploye);
    Employe affecterEmploye(Long idEmploye, Long idAgence);
}
