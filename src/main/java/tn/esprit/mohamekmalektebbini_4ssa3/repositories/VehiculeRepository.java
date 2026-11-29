package tn.esprit.mohamekmalektebbini_4ssa3.repositories;

import java.util.List;
import java.math.BigDecimal;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.StatutVehicule;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.CategorieVehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Vehicule;

public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {

    // Partie I - Recherches simples
    List<Vehicule> findByMarque(String marque);                                   // 1
    List<Vehicule> findByCategorie(CategorieVehicule categorie);                  // 2
    List<Vehicule> findByStatut(StatutVehicule statut);                           // 3

    // Partie II - Recherches partielles
    List<Vehicule> findByMarqueContaining(String chaine);                         // 5
    List<Vehicule> findByModeleStartingWith(String chaine);                       // 6

    // Partie III - Comparaisons numériques
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);            // 8
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);               // 9
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);       // 10

    // Partie IV - Combinaison de plusieurs critères
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);                           // 11
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2); // 12
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);               // 13

    // Partie VI - Tri des résultats
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);  // 17
    List<Vehicule> findAllByOrderByTarifJournalierDesc();                         // 18
}
