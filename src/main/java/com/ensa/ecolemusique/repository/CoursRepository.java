package com.ensa.ecolemusique.repository;

import com.ensa.ecolemusique.entity.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {

    // Filtrage par niveau
    List<Cours> findByNiveau(String niveau);

    // Filtrage par jour
    List<Cours> findByJour(String jour);

    // Filtrage combine : niveau ET jour
    List<Cours> findByNiveauAndJour(String niveau, String jour);

    // Cours d'un professeur
    List<Cours> findByProfId(Long profId);

    // Statistiques : nombre de cours par jour de la semaine
    @Query("SELECT c.jour, COUNT(c) FROM Cours c GROUP BY c.jour")
    List<Object[]> countByJour();

    // Liste distincte des niveaux
    @Query("SELECT DISTINCT c.niveau FROM Cours c ORDER BY c.niveau")
    List<String> findDistinctNiveaux();

    // Liste distincte des jours
    @Query("SELECT DISTINCT c.jour FROM Cours c ORDER BY c.jour")
    List<String> findDistinctJours();
}
