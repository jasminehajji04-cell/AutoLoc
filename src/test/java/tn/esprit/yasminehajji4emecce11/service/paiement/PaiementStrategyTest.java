package tn.esprit.yasminehajji4emecce11.service.paiement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

import tn.esprit.yasminehajji4emecce11.domain.ModePaiement;

class PaiementStrategyTest {

    private final PaiementStrategyResolver resolver = new PaiementStrategyResolver(List.of(
            new CartePaiement(), new VirementPaiement(), new EspecesPaiement(), new WalletPaiement()));

    @Test
    void wallet_ajoute_2_pour_cent() {
        assertEquals(102.0, resolver.get("WALLET").appliquerFrais(100.0), 0.001);
    }

    @Test
    void carte_ajoute_1_pour_cent() {
        assertEquals(101.0, resolver.get("CARTE").appliquerFrais(100.0), 0.001);
    }

    @Test
    void virement_et_especes_sans_frais() {
        assertEquals(100.0, resolver.get("VIREMENT").appliquerFrais(100.0), 0.001);
        assertEquals(100.0, resolver.get("ESPECES").appliquerFrais(100.0), 0.001);
    }

    @Test
    void le_resolver_renvoie_la_bonne_strategie() {
        assertEquals(ModePaiement.WALLET, resolver.get("WALLET").getMode());
    }

    @Test
    void mode_inconnu_leve_une_exception() {
        assertThrows(RuntimeException.class, () -> resolver.get("BITCOIN"));
    }

    @Test
    void un_nouveau_mode_sajoute_sans_modifier_le_resolver() {
        ModePaiementStrategy fictif = new ModePaiementStrategy() {
            public ModePaiement getMode() { return ModePaiement.WALLET; }
            public double appliquerFrais(double montant) { return montant * 1.05; }
            public void traiter(double montant) { /* sans effet dans test */}
        };
        PaiementStrategyResolver r = new PaiementStrategyResolver(List.of(fictif));
        assertEquals(105.0, r.get("WALLET").appliquerFrais(100.0), 0.001);
    }
}