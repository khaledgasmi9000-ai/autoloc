package tn.esprit.autoloc.controller;

import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.VehiculeService;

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
}