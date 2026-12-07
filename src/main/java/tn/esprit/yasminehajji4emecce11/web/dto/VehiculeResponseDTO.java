package tn.esprit.yasminehajji4emecce11.web.dto;

import java.math.BigDecimal;
import java.util.List;
import tn.esprit.yasminehajji4emecce11.domain.CategorieVehicule;
import tn.esprit.yasminehajji4emecce11.domain.StatutVehicule;

public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        String agenceNom,
        List<String> equipements
) { }