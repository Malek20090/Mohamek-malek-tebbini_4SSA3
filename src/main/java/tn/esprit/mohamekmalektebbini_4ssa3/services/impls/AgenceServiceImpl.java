package tn.esprit.mohamekmalektebbini_4ssa3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Agence;
import tn.esprit.mohamekmalektebbini_4ssa3.repositories.AgenceRepository;
import tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces.IAgenceService;
import java.util.List;

@AllArgsConstructor
@Service
public class AgenceServiceImpl implements IAgenceService {

    AgenceRepository agenceRepository;

    @Override
    public Agence ajouterAgence(Agence a) {
        return agenceRepository.save(a);
    }

    @Override
    public Agence updateAgence(Agence a) {
        return agenceRepository.save(a);
    }

    @Override
    public void deleteAgence(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    public Agence getAgence(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public List<Agence> getAgences() {
        return agenceRepository.findAll();
    }

    // ===================== Atelier Keywords =====================

    @Override
    public List<Agence> getAgencesParVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    @Override
    public List<Agence> getAgencesNomTerminePar(String chaine) {
        return agenceRepository.findByNomEndingWith(chaine);
    }
}
