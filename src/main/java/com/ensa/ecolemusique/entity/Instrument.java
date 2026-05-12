package com.ensa.ecolemusique.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "instruments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Instrument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom de l'instrument est obligatoire")
    @Column(nullable = false)
    private String nom;

    @NotBlank(message = "La famille est obligatoire (cordes, vents, percussions...)")
    @Column(nullable = false)
    private String famille;

    @NotNull(message = "La disponibilite doit etre precisee")
    @Column(nullable = false)
    private Boolean disponibilite = Boolean.TRUE;
}
