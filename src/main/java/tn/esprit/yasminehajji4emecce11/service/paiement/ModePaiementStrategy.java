package tn.esprit.yasminehajji4emecce11.service.paiement;

import tn.esprit.yasminehajji4emecce11.domain.ModePaiement;

public interface ModePaiementStrategy {
    ModePaiement getMode();
    double appliquerFrais(double montant);
    void traiter(double montant);
}