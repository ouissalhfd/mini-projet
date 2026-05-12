package com.ensa.ecolemusique.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalTime;

@Entity
@Table(name = "cours")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le jour est obligatoire")
    @Column(nullable = false)
    private String jour;

    @NotNull(message = "L'heure de debut est obligatoire")
    @DateTimeFormat(pattern = "HH:mm")
    @Column(nullable = false)
    private LocalTime heureDebut;

    @NotNull(message = "La duree est obligatoire")
    @Min(value = 15, message = "La duree minimale est de 15 minutes")
    @Column(nullable = false)
    private Integer dureeMin;

    @NotBlank(message = "Le niveau est obligatoire")
    @Column(nullable = false)
    private String niveau;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "prof_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Prof prof;
}
