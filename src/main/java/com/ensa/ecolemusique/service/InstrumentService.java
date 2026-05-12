package com.ensa.ecolemusique.service;

import com.ensa.ecolemusique.entity.Instrument;
import com.ensa.ecolemusique.repository.InstrumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class InstrumentService {

    private final InstrumentRepository instrumentRepository;

    public List<Instrument> findAll() {
        return instrumentRepository.findAll();
    }

    public Instrument findById(Long id) {
        return instrumentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instrument introuvable - id : " + id));
    }

    public Instrument save(Instrument instrument) {
        return instrumentRepository.save(instrument);
    }

    public void deleteById(Long id) {
        instrumentRepository.deleteById(id);
    }

    public List<Instrument> filtrer(String famille, Boolean disponibilite) {
        boolean familleVide = (famille == null || famille.isBlank());
        if (familleVide && disponibilite == null) {
            return instrumentRepository.findAll();
        }
        if (!familleVide && disponibilite != null) {
            return instrumentRepository.findByFamilleAndDisponibilite(famille, disponibilite);
        }
        if (!familleVide) {
            return instrumentRepository.findByFamille(famille);
        }
        return instrumentRepository.findByDisponibilite(disponibilite);
    }

    public List<String> getFamilles() {
        return instrumentRepository.findDistinctFamilles();
    }

    // Statistiques : popularite par famille (Map<famille, count>)
    public Map<String, Long> popularitePersonFamille() {
        Map<String, Long> stats = new HashMap<>();
        for (Object[] row : instrumentRepository.countByFamille()) {
            stats.put((String) row[0], (Long) row[1]);
        }
        return stats;
    }

    public long count() {
        return instrumentRepository.count();
    }

    public long countDisponibles() {
        return instrumentRepository.findByDisponibilite(Boolean.TRUE).size();
    }
}
