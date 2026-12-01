package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Equipement;

import java.util.List;
import java.util.Optional;

public interface EquipementService {
    Equipement save(Equipement equipement);
    List<Equipement> findAll();
    Optional<Equipement> findById(Long id);
    void deleteById(Long id);
}