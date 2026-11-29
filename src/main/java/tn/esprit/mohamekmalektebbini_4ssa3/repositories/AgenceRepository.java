package tn.esprit.mohamekmalektebbini_4ssa3.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Agence;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // Partie I - Recherche simple
    List<Agence> findByVille(String ville);               // 4

    // Partie II - Recherche partielle
    List<Agence> findByNomEndingWith(String chaine);      // 7
}
