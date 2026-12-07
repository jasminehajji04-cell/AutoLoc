package tn.esprit.yasminehajji4emecce11.service.paiement;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import tn.esprit.yasminehajji4emecce11.domain.ModePaiement;

@Component
public class PaiementStrategyResolver {

    private final Map<ModePaiement, ModePaiementStrategy> strategies = new EnumMap<>(ModePaiement.class);

    public PaiementStrategyResolver(List<ModePaiementStrategy> liste) {
        for (ModePaiementStrategy s : liste) {
            if (strategies.put(s.getMode(), s) != null) {
                throw new IllegalStateException("Deux strategies pour " + s.getMode());
            }
        }
    }

    public ModePaiementStrategy get(String mode) {
        try {
            ModePaiementStrategy s = strategies.get(ModePaiement.valueOf(mode));
            if (s != null) return s;
        } catch (IllegalArgumentException | NullPointerException ignored) {
            // mode null ou inconnu : meme erreur que l'original
        }
        throw new RuntimeException("Mode de paiement inconnu : " + mode);
    }
}