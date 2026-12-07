package tn.esprit.yasminehajji4emecce11.service.paiement;

import org.springframework.stereotype.Component;
import tn.esprit.yasminehajji4emecce11.domain.ModePaiement;

@Component
public class EspecesPaiement implements ModePaiementStrategy {

    @Override
    public ModePaiement getMode() { return ModePaiement.ESPECES; }

    @Override
    public double appliquerFrais(double montant) { return montant; }

    @Override
    public void traiter(double montant) { System.out.println("Encaissement en especes a l'agence"); }
}