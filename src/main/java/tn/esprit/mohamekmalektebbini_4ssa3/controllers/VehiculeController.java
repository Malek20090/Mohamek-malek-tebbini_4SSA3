package tn.esprit.mohamekmalektebbini_4ssa3.controllers;

import java.math.BigDecimal;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.CategorieVehicule;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Vehicule;
import tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces.IVehiculeService;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/vehicule")
public class VehiculeController {

    IVehiculeService vehiculeService;

    @PostMapping("/ajouter")
    public Vehicule ajouterVehicule(@RequestBody Vehicule v) {
        return vehiculeService.ajouterVehicule(v);
    }

    @PutMapping("/modifier")
    public Vehicule updateVehicule(@RequestBody Vehicule v) {
        return vehiculeService.updateVehicule(v);
    }

    @DeleteMapping("/supprimer/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @GetMapping("/get/{id}")
    public Vehicule getVehicule(@PathVariable Long id) {
        return vehiculeService.getVehicule(id);
    }

    @GetMapping("/getAll")
    public List<Vehicule> getVehicules() {
        return vehiculeService.getVehicules();
    }

    @PutMapping("/affecter/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // ===================== Atelier Keywords =====================

    // 1
    @GetMapping("/marque/{marque}")
    public List<Vehicule> getVehiculesParMarque(@PathVariable String marque) {
        return vehiculeService.getVehiculesParMarque(marque);
    }

    // 2
    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> getVehiculesParCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.getVehiculesParCategorie(categorie);
    }

    // 3
    @GetMapping("/disponibles")
    public List<Vehicule> getVehiculesDisponibles() {
        return vehiculeService.getVehiculesDisponibles();
    }

    // 5
    @GetMapping("/marqueContient/{chaine}")
    public List<Vehicule> getVehiculesMarqueContient(@PathVariable String chaine) {
        return vehiculeService.getVehiculesMarqueContient(chaine);
    }

    // 6
    @GetMapping("/modeleCommencePar/{chaine}")
    public List<Vehicule> getVehiculesModeleCommencePar(@PathVariable String chaine) {
        return vehiculeService.getVehiculesModeleCommencePar(chaine);
    }

    // 8 (tester avec 100)
    @GetMapping("/tarifSuperieur/{tarif}")
    public List<Vehicule> getVehiculesTarifSuperieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieur(tarif);
    }

    // 9 (tester avec 50)
    @GetMapping("/tarifInferieur/{tarif}")
    public List<Vehicule> getVehiculesTarifInferieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifInferieur(tarif);
    }

    // 10 (tester avec 80)
    @GetMapping("/tarifSuperieurOuEgal/{tarif}")
    public List<Vehicule> getVehiculesTarifSuperieurOuEgal(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieurOuEgal(tarif);
    }

    // 11
    @GetMapping("/marqueDisponible/{marque}")
    public List<Vehicule> getVehiculesMarqueDisponibles(@PathVariable String marque) {
        return vehiculeService.getVehiculesMarqueDisponibles(marque);
    }

    // 12 (tester avec SUV et BERLINE)
    @GetMapping("/categorieOu/{categorie1}/{categorie2}")
    public List<Vehicule> getVehiculesCategorieOu(@PathVariable CategorieVehicule categorie1,
                                                  @PathVariable CategorieVehicule categorie2) {
        return vehiculeService.getVehiculesCategorieOu(categorie1, categorie2);
    }

    // 13 (tester avec 100)
    @GetMapping("/marqueTarifInferieur/{marque}/{tarif}")
    public List<Vehicule> getVehiculesMarqueTarifInferieur(@PathVariable String marque,
                                                           @PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesMarqueTarifInferieur(marque, tarif);
    }

    // 17
    @GetMapping("/disponiblesTriTarifCroissant")
    public List<Vehicule> getVehiculesDisponiblesTriTarifCroissant() {
        return vehiculeService.getVehiculesDisponiblesTriTarifCroissant();
    }

    // 18
    @GetMapping("/triTarifDecroissant")
    public List<Vehicule> getVehiculesTriTarifDecroissant() {
        return vehiculeService.getVehiculesTriTarifDecroissant();
    }
}
