package tn.esprit.autoloc.controller;

import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.VehiculeService;

import java.util.List;


@RestController
@RequestMapping("/vehicules")
public class VehiculeController {

    private final VehiculeService vehiculeService;

    public VehiculeController(VehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @PutMapping("/{id}/affecter-equipement/{idEquipement}")
    public Vehicule affecterEquipement(
            @PathVariable Long id,
            @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(id, idEquipement);
    }

    @PutMapping("/{id}/desaffecter-equipement/{idEquipement}")
    public Vehicule desaffecterEquipement(
            @PathVariable Long id,
            @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(id, idEquipement);
    }

    @GetMapping("/rechercher-par-marque")
    public List<Vehicule> rechercherVehiculesParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherVehiculesParMarque(marque);
    }

    @GetMapping("/rechercher-par-marque-contenant")
    public List<Vehicule> rechercherVehiculesParMarqueContenant(@RequestParam String marque) {
        return vehiculeService.rechercherVehiculesParMarqueContenant(marque);
    }

    @GetMapping("/rechercher-par-tarif-superieur")
    public List<Vehicule> rechercherVehiculesParTarifSuperieur(@RequestParam Double tarif) {
        return vehiculeService.rechercherVehiculesParTarifSuperieur(tarif);
    }

    @GetMapping("/rechercher-par-marque-et-statut")
    public List<Vehicule> rechercherVehiculesParMarqueEtStatut(
            @RequestParam String marque,
            @RequestParam StatutVehicule statut) {
        return vehiculeService.rechercherVehiculesParMarqueEtStatut(marque, statut);
    }

    @GetMapping("/disponibles-triees-par-tarif")
    public List<Vehicule> rechercherVehiculesDisponiblesTrieesParTarif() {
        return vehiculeService.rechercherVehiculesDisponiblesTrieesParTarif();
    }
}