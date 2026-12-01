package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;
import java.util.Optional;

public interface VehiculeService {
    Vehicule save(Vehicule entity);
    List<Vehicule> findAll();
    Optional<Vehicule> findById(Long id);
    void deleteById(Long id);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> rechercherVehiculesParMarque(String marque);

    List<Vehicule> rechercherVehiculesParMarqueContenant(String marque);

    List<Vehicule> rechercherVehiculesParTarifSuperieur(Double tarif);

    List<Vehicule> rechercherVehiculesParMarqueEtStatut(
            String marque, StatutVehicule statut);

    List<Vehicule> rechercherVehiculesDisponiblesTrieesParTarif();
}