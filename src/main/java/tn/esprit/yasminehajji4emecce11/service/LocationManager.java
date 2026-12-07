package tn.esprit.yasminehajji4emecce11.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.yasminehajji4emecce11.domain.Contrat;
import tn.esprit.yasminehajji4emecce11.domain.Paiement;
import tn.esprit.yasminehajji4emecce11.domain.Reservation;
import tn.esprit.yasminehajji4emecce11.repository.IContratRepository;
import tn.esprit.yasminehajji4emecce11.repository.IReservationRepository;
import tn.esprit.yasminehajji4emecce11.service.location.legacy.SmsGateway;
import tn.esprit.yasminehajji4emecce11.service.location.legacy.SmtpClient;
import tn.esprit.yasminehajji4emecce11.service.paiement.ModePaiementStrategy;
import tn.esprit.yasminehajji4emecce11.service.paiement.PaiementStrategyResolver;

@Service
public class LocationManager {

    @Autowired private IReservationRepository reservationRepository;
    @Autowired private IContratRepository contratRepository;
    @Autowired private PaiementStrategyResolver paiementResolver;

    @Transactional
    public Contrat confirmerReservation(Long reservationId, String modePaiement,
                                        String codePromo, String canal) {

        Reservation r = reservationRepository.findById(reservationId).orElse(null);
        if (r == null) throw new RuntimeException("Reservation introuvable");

        // ---------- 1. disponibilite ----------
        for (Reservation x : reservationRepository.findAll()) {
            if (x.getVehicule().getIdVehicule().equals(r.getVehicule().getIdVehicule())
                    && !x.getIdReservation().equals(r.getIdReservation())
                    && !(r.getDateFin().isBefore(x.getDateDebut())
                    || r.getDateDebut().isAfter(x.getDateFin()))) {
                throw new RuntimeException("Vehicule indisponible");
            }
        }

        // ---------- 2. tarif de base ----------
        long j = ChronoUnit.DAYS.between(r.getDateDebut(), r.getDateFin()) + 1;
        double m = j * r.getVehicule().getTarifJournalier().doubleValue();

        // ---------- 3. remises ----------
        String t = r.getClient().getType();
        if (t.equals("PARTICULIER")) {
            if (j >= 7) m = m * 0.90;
        } else if (t.equals("ENTREPRISE")) {
            m = m * 0.85;
        } else if (t.equals("VIP")) {
            m = m * 0.80;
        }
        if (codePromo != null && codePromo.equals("BIENVENUE")) {
            m = m - 20;
        }

        // ---------- 4. paiement (strategie) ----------
        Paiement p = new Paiement();
        p.setDatePaiement(LocalDate.now());
        ModePaiementStrategy strategie = paiementResolver.get(modePaiement);
        m = strategie.appliquerFrais(m);
        strategie.traiter(m);
        p.setModePaiement(strategie.getMode());
        p.setMontant(BigDecimal.valueOf(m).setScale(2, RoundingMode.HALF_UP));

        // ---------- 5. contrat ----------
        Contrat c = new Contrat();
        c.setDateSignature(LocalDate.now());
        c.setMontantTotal(BigDecimal.valueOf(m).setScale(2, RoundingMode.HALF_UP));
        c.setValide(true);
        c.getPaiements().add(p);
        p.setContrat(c);
        Contrat res = contratRepository.save(c);

        // ---------- 6. notification ----------
        if (canal.equals("EMAIL")) {
            SmtpClient smtp = new SmtpClient("smtp.autoloc.tn", 25);
            smtp.send(r.getClient().getEmail(), "Contrat " + res.getIdContrat() + " confirme");
        } else if (canal.equals("SMS")) {
            SmsGateway sms = new SmsGateway("https://sms.autoloc.tn");
            sms.send(r.getClient().getTelephone(), "Contrat " + res.getIdContrat() + " confirme");
        }

        return res;
    }
}