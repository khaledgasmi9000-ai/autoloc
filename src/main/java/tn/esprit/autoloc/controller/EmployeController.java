package tn.esprit.autoloc.controller;

import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.EmployeService;

@RestController
@RequestMapping("/employes")
public class EmployeController {

    private final EmployeService employeService;

    public EmployeController(EmployeService employeService) {
        this.employeService = employeService;
    }

    @PutMapping("/{id}/desaffecter")
    public Employe desaffecterEmploye(@PathVariable Long id) {
        return employeService.desaffecterEmploye(id);
    }

    @PutMapping("/{id}/affecter/{idAgence}")
    public Employe affecterEmploye(
            @PathVariable Long id,
            @PathVariable Long idAgence) {
        return employeService.affecterEmploye(id, idAgence);
    }
}