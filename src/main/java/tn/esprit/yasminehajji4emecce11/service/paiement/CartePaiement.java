package tn.esprit.yasminehajji4emecce11.service.paiement;

import org.springframework.stereotype.Component;
import tn.esprit.yasminehajji4emecce11.domain.ModePaiement;

@Component
public class CartePaiement implements ModePaiementStrategy {

    @Override
    public ModePaiement getMode() { return ModePaiement.CARTE; }

    @Override
    public double appliquerFrais(double montant) { return montant * 1.01; }

    @Override
    public void traiter(double montant) { System.out.println("Debit de la carte bancaire..."); }
}