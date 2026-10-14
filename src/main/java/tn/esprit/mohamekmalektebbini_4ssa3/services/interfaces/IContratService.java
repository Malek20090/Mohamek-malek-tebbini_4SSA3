package tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces;

import tn.esprit.mohamekmalektebbini_4ssa3.entity.Contrat;
import java.util.List;

public interface IContratService {
    Contrat ajouterContrat(Contrat c);
    Contrat updateContrat(Contrat c);
    void deleteContrat(Long id);
    Contrat getContrat(Long id);
    List<Contrat> getContrats();
}