package com.ensa.ecolemusique;

import com.ensa.ecolemusique.entity.Cours;
import com.ensa.ecolemusique.entity.Instrument;
import com.ensa.ecolemusique.entity.Prof;
import com.ensa.ecolemusique.repository.CoursRepository;
import com.ensa.ecolemusique.repository.InstrumentRepository;
import com.ensa.ecolemusique.repository.ProfRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.List;

/**
 * Charge des donnees de demonstration au demarrage de l'application.
 * Utile pour voir le dashboard rempli des le premier lancement.
 */
@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final InstrumentRepository instrumentRepository;
    private final ProfRepository profRepository;
    private final CoursRepository coursRepository;

    @Override
    public void run(String... args) {
        if (instrumentRepository.count() > 0) {
            return; // Donnees deja chargees
        }

        // === Instruments ===
        List<Instrument> instruments = List.of(
                new Instrument(null, "Violon", "Cordes", true),
                new Instrument(null, "Violoncelle", "Cordes", true),
                new Instrument(null, "Guitare classique", "Cordes", true),
                new Instrument(null, "Harpe", "Cordes", false),
                new Instrument(null, "Flute traversiere", "Vents", true),
                new Instrument(null, "Clarinette", "Vents", true),
                new Instrument(null, "Saxophone", "Vents", false),
                new Instrument(null, "Trompette", "Vents", true),
                new Instrument(null, "Batterie", "Percussions", true),
                new Instrument(null, "Xylophone", "Percussions", true),
                new Instrument(null, "Piano", "Claviers", true),
                new Instrument(null, "Synthetiseur", "Claviers", false)
        );
        instrumentRepository.saveAll(instruments);

        // === Profs ===
        Prof p1 = profRepository.save(new Prof(null, "Mme Amrani", "Piano", null));
        Prof p2 = profRepository.save(new Prof(null, "M. Benali", "Violon", null));
        Prof p3 = profRepository.save(new Prof(null, "Mme Chraibi", "Flute traversiere", null));
        Prof p4 = profRepository.save(new Prof(null, "M. Daoudi", "Guitare", null));
        Prof p5 = profRepository.save(new Prof(null, "Mme El Fassi", "Batterie", null));

        // === Cours ===
        coursRepository.saveAll(List.of(
                new Cours(null, "Lundi", LocalTime.of(9, 0), 60, "Debutant", p1),
                new Cours(null, "Lundi", LocalTime.of(14, 0), 90, "Avance", p2),
                new Cours(null, "Mardi", LocalTime.of(10, 30), 60, "Intermediaire", p3),
                new Cours(null, "Mardi", LocalTime.of(16, 0), 45, "Debutant", p4),
                new Cours(null, "Mercredi", LocalTime.of(9, 30), 60, "Debutant", p1),
                new Cours(null, "Mercredi", LocalTime.of(13, 0), 75, "Intermediaire", p5),
                new Cours(null, "Jeudi", LocalTime.of(11, 0), 60, "Avance", p2),
                new Cours(null, "Jeudi", LocalTime.of(15, 30), 90, "Expert", p1),
                new Cours(null, "Vendredi", LocalTime.of(10, 0), 60, "Intermediaire", p4),
                new Cours(null, "Vendredi", LocalTime.of(14, 30), 45, "Debutant", p3),
                new Cours(null, "Samedi", LocalTime.of(9, 0), 60, "Debutant", p5),
                new Cours(null, "Samedi", LocalTime.of(11, 0), 90, "Avance", p1)
        ));
    }
}
