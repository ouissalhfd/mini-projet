package com.ensa.ecolemusique.service;

import com.ensa.ecolemusique.entity.Cours;
import com.ensa.ecolemusique.repository.CoursRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class CoursService {

    private final CoursRepository coursRepository;

    public List<Cours> findAll() {
        return coursRepository.findAll();
    }

    public Cours findById(Long id) {
        return coursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours introuvable - id : " + id));
    }

    public Cours save(Cours cours) {
        return coursRepository.save(cours);
    }

    public void deleteById(Long id) {
        coursRepository.deleteById(id);
    }

    public List<Cours> filtrer(String niveau, String jour) {
        boolean niveauVide = (niveau == null || niveau.isBlank());
        boolean jourVide = (jour == null || jour.isBlank());

        if (niveauVide && jourVide) {
            return coursRepository.findAll();
        }
        if (!niveauVide && !jourVide) {
            return coursRepository.findByNiveauAndJour(niveau, jour);
        }
        if (!niveauVide) {
            return coursRepository.findByNiveau(niveau);
        }
        return coursRepository.findByJour(jour);
    }

    public List<String> getNiveaux() {
        return coursRepository.findDistinctNiveaux();
    }

    public List<String> getJours() {
        return coursRepository.findDistinctJours();
    }

    // Statistiques : nombre de cours par jour de la semaine
    public Map<String, Long> coursParJour() {
        Map<String, Long> stats = new HashMap<>();
        for (Object[] row : coursRepository.countByJour()) {
            stats.put((String) row[0], (Long) row[1]);
        }
        return stats;
    }

    // Statistique principale du dashboard : nombre total de cours / semaine
    public long countCoursParSemaine() {
        return coursRepository.count();
    }
}
