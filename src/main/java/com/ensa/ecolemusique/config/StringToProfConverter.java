package com.ensa.ecolemusique.config;

import com.ensa.ecolemusique.entity.Prof;
import com.ensa.ecolemusique.repository.ProfRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/**
 * Permet a Spring MVC de convertir automatiquement
 * l'id (String) recu d'un <select> en entite Prof managee.
 */
@Component
@RequiredArgsConstructor
public class StringToProfConverter implements Converter<String, Prof> {

    private final ProfRepository profRepository;

    @Override
    public Prof convert(String source) {
        if (source == null || source.isBlank()) {
            return null;
        }
        try {
            Long id = Long.parseLong(source);
            return profRepository.findById(id).orElse(null);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
