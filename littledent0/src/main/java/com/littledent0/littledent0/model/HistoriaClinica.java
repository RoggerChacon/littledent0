package com.littledent0.littledent0.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "historia_clinica")
public class HistoriaClinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String dni;
    private String nombres;
    private String apellidos;
    private Integer edad;
    private String sexo;
    private String telefono;
    private String direccion;

    private String motivo_consulta;

    private String antecedentes_personales;
    private String alergias;

    private String presion_arterial;
    private Integer frecuencia_cardiaca;
    private Double temperatura;

    private String estado_gingival;
    private String caries;
    private String movilidad_dental;
    private String observaciones_odontologicas;

    private String diagnostico_principal;
    private String plan_tratamiento;

    private String nombre_medico;
}
