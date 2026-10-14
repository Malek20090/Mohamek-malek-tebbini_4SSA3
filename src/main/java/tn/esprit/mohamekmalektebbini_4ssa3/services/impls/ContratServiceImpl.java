package tn.esprit.mohamekmalektebbini_4ssa3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Contrat;
import tn.esprit.mohamekmalektebbini_4ssa3.repositories.ContratRepository;
import tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces.IContratService;
import java.util.List;

@AllArgsConstructor
@Service
public class ContratServiceImpl implements IContratService {

    ContratRepository contratRepository;

    @Override
    public Contrat ajouterContrat(Contrat c) {
        return contratRepository.save(c);
    }

    @Override
    public Contrat updateContrat(Contrat c) {
        return contratRepository.save(c);
    }

    @Override
    public void deleteContrat(Long id) {
        contratRepository.deleteById(id);
    }

    @Override
    public Contrat getContrat(Long id) {
        return contratRepository.findById(id).orElse(null);
    }

    @Override
    public List<Contrat> getContrats() {
        return contratRepository.findAll();
    }
}