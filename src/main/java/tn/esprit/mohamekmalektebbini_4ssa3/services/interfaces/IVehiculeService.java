package tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces;

import java.math.BigDecimal;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.CategorieVehicule;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Vehicule;
import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule v);
    Vehicule updateVehicule(Vehicule v);
    void deleteVehicule(Long id);
    Vehicule getVehicule(Long id);
    List<Vehicule> getVehicules();
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // Atelier Keywords
    List<Vehicule> getVehiculesParMarque(String marque);
    List<Vehicule> getVehiculesParCategorie(CategorieVehicule categorie);
    List<Vehicule> getVehiculesDisponibles();
    List<Vehicule> getVehiculesMarqueContient(String chaine);
    List<Vehicule> getVehiculesModeleCommencePar(String chaine);
    List<Vehicule> getVehiculesTarifSuperieur(BigDecimal tarif);
    List<Vehicule> getVehiculesTarifInferieur(BigDecimal tarif);
    List<Vehicule> getVehiculesTarifSuperieurOuEgal(BigDecimal tarif);
    List<Vehicule> getVehiculesMarqueDisponibles(String marque);
    List<Vehicule> getVehiculesCategorieOu(CategorieVehicule categorie1, CategorieVehicule categorie2);
    List<Vehicule> getVehiculesMarqueTarifInferieur(String marque, BigDecimal tarif);
    List<Vehicule> getVehiculesDisponiblesTriTarifCroissant();
    List<Vehicule> getVehiculesTriTarifDecroissant();
}
