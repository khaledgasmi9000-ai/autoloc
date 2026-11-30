package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

@Service
public class AgenceService {

    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;

    public AgenceService(
            AgenceRepository agenceRepository,
            VehiculeRepository vehiculeRepository) {
        this.agenceRepository = agenceRepository;
        this.vehiculeRepository = vehiculeRepository;
    }

    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {

        // Save the agency first
        Agence nouvelleAgence = agenceRepository.save(agence);

        // Assign the agency to each vehicle
        if (nouvelleAgence.getVehicules() != null) {
            for (Vehicule vehicule : nouvelleAgence.getVehicules()) {
                vehicule.setAgence(nouvelleAgence);
                vehiculeRepository.save(vehicule);
            }
        }

        return nouvelleAgence;
    }
}