package tn.esprit.autoloc.controller;

import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.EmployeService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employes")
public class EmployeController {

    private final EmployeService employeService;

    public EmployeController(EmployeService employeService) {
        this.employeService = employeService;
    }

    // CRUD

    @PostMapping
    public Employe save(@RequestBody Employe employe) {
        return employeService.save(employe);
    }

    @GetMapping
    public List<Employe> findAll() {
        return employeService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Employe> findById(@PathVariable Long id) {
        return employeService.findById(id);
    }

    @PutMapping("/{id}")
    public Employe update(@PathVariable Long id, @RequestBody Employe employe) {
        employe.setIdEmploye(id);
        return employeService.save(employe);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        employeService.deleteById(id);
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