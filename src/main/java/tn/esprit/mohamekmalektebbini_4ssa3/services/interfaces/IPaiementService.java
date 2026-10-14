package tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces;

import tn.esprit.mohamekmalektebbini_4ssa3.entity.Paiement;
import java.util.List;

public interface IPaiementService {
    Paiement ajouterPaiement(Paiement p);
    Paiement updatePaiement(Paiement p);
    void deletePaiement(Long id);
    Paiement getPaiement(Long id);
    List<Paiement> getPaiements();
}