package com.littledent0.littledent0.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Receta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReceta;

    @NotNull
    @Column(nullable = false)
    private LocalDate fechaEmision;

    @NotBlank
    @Column(nullable = false)
    private String nombrePaciente;

    @NotBlank
    @Column(nullable = false)
    private String dniPaciente;

    @NotBlank
    @Column(nullable = false)
    private String medicamento;

    @NotBlank
    @Column(nullable = false)
    private String dosis;

    @NotBlank
    @Column(nullable = false)
    private String frecuencia;

    @NotBlank
    @Column(nullable = false)
    private String duracion;

    @Column(columnDefinition = "TEXT")
    private String indicacionesAdicionales;

    @NotBlank
    @Column(nullable = false)
    private String nombreMedico;

    @NotBlank
    @Column(nullable = false)
    private String cmp;
}
