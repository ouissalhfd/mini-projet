package com.ensa.ecolemusique.service;

import com.ensa.ecolemusique.entity.Prof;
import com.ensa.ecolemusique.repository.ProfRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProfService {

    private final ProfRepository profRepository;

    public List<Prof> findAll() {
        return profRepository.findAll();
    }

    public Prof findById(Long id) {
        return profRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professeur introuvable - id : " + id));
    }

    public Prof save(Prof prof) {
        return profRepository.save(prof);
    }

    public void deleteById(Long id) {
        profRepository.deleteById(id);
    }

    public long count() {
        return profRepository.count();
    }
}
