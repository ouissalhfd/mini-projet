package com.ensa.ecolemusique.repository;

import com.ensa.ecolemusique.entity.Prof;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProfRepository extends JpaRepository<Prof, Long> {

    List<Prof> findBySpecialite(String specialite);

    List<Prof> findByNomContainingIgnoreCase(String nom);
}
