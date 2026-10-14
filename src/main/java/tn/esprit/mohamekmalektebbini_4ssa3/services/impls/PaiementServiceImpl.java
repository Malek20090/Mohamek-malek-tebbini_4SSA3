package tn.esprit.mohamekmalektebbini_4ssa3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Paiement;
import tn.esprit.mohamekmalektebbini_4ssa3.repositories.PaiementRepository;
import tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces.IPaiementService;
import java.util.List;

@AllArgsConstructor
@Service
public class PaiementServiceImpl implements IPaiementService {

    PaiementRepository paiementRepository;

    @Override
    public Paiement ajouterPaiement(Paiement p) {
        return paiementRepository.save(p);
    }

    @Override
    public Paiement updatePaiement(Paiement p) {
        return paiementRepository.save(p);
    }

    @Override
    public void deletePaiement(Long id) {
        paiementRepository.deleteById(id);
    }

    @Override
    public Paiement getPaiement(Long id) {
        return paiementRepository.findById(id).orElse(null);
    }

    @Override
    public List<Paiement> getPaiements() {
        return paiementRepository.findAll();
    }
}