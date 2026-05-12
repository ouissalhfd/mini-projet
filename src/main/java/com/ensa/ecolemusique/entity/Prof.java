package com.ensa.ecolemusique.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "profs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Prof {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom du professeur est obligatoire")
    @Column(nullable = false)
    private String nom;

    @NotBlank(message = "La specialite est obligatoire")
    @Column(nullable = false)
    private String specialite;

    @OneToMany(mappedBy = "prof", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Cours> cours = new ArrayList<>();
}
