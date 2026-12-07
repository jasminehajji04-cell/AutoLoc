package tn.esprit.yasminehajji4emecce11.service.paiement;

import org.springframework.stereotype.Component;
import tn.esprit.yasminehajji4emecce11.domain.ModePaiement;

@Component
public class WalletPaiement implements ModePaiementStrategy {

    @Override
    public ModePaiement getMode() { return ModePaiement.WALLET; }

    @Override
    public double appliquerFrais(double montant) { return montant * 1.02; }

    @Override
    public void traiter(double montant) { System.out.println("Debit du portefeuille electronique..."); }
}