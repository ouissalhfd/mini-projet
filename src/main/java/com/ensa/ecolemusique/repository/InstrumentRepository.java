package com.ensa.ecolemusique.repository;

import com.ensa.ecolemusique.entity.Instrument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InstrumentRepository extends JpaRepository<Instrument, Long> {

    // Filtrage par famille
    List<Instrument> findByFamille(String famille);

    // Filtrage par disponibilite
    List<Instrument> findByDisponibilite(Boolean disponibilite);

    // Filtrage combine : famille ET disponibilite
    List<Instrument> findByFamilleAndDisponibilite(String famille, Boolean disponibilite);

    // Statistiques : nombre d'instruments par famille
    @Query("SELECT i.famille, COUNT(i) FROM Instrument i GROUP BY i.famille")
    List<Object[]> countByFamille();

    // Liste distincte des familles
    @Query("SELECT DISTINCT i.famille FROM Instrument i ORDER BY i.famille")
    List<String> findDistinctFamilles();
}
