package tn.esprit.autoloc.service.impl;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.service.AgenceService;

import java.util.List;
import java.util.Optional;


@Service
public class AgenceServiceImpl implements AgenceService {

    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;

    public AgenceServiceImpl(
            AgenceRepository agenceRepository,
            VehiculeRepository vehiculeRepository) {
        this.agenceRepository = agenceRepository;
        this.vehiculeRepository = vehiculeRepository;
    }

    @Override
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {

        Agence nouvelleAgence = agenceRepository.save(agence);

        if (nouvelleAgence.getVehicules() != null) {
            for (Vehicule vehicule : nouvelleAgence.getVehicules()) {
                vehicule.setAgence(nouvelleAgence);
                vehiculeRepository.save(vehicule);
            }
        }

        return nouvelleAgence;
    }

    @Override
    public Agence save(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public List<Agence> findAll() {
        return agenceRepository.findAll();
    }

    @Override
    public Optional<Agence> findById(Long id) {
        return agenceRepository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        agenceRepository.deleteById(id);
    }
}