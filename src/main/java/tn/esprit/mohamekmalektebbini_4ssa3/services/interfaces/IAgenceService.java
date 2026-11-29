package tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces;

import tn.esprit.mohamekmalektebbini_4ssa3.entity.Agence;
import java.util.List;

public interface IAgenceService {
    Agence ajouterAgence(Agence a);
    Agence updateAgence(Agence a);
    void deleteAgence(Long id);
    Agence getAgence(Long id);
    List<Agence> getAgences();

    // Atelier Keywords
    List<Agence> getAgencesParVille(String ville);
    List<Agence> getAgencesNomTerminePar(String chaine);
}
