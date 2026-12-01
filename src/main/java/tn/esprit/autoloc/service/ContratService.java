package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Contrat;
import java.util.List;
import java.util.Optional;

public interface ContratService {
    Contrat save(Contrat contrat);
    List<Contrat> findAll();
    Optional<Contrat> findById(Long id);
    void deleteById(Long id);
}