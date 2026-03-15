package com.proyecto.escolar.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "alumnos")
@Data
public class Alumno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String numeroControl;
    private String nombre;
    private String apPaterno;
    private String apMaterno;
    private String email;
    private String carrera;
    private String imagenURL;
}