package com.ecusol.cbs.core.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(schema = "core", name = "\"Personas\"")
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"personaId\"")
    private Integer personaId;

    @Column(name = "\"tipoIdentificacion\"", nullable = false, length = 10)
    private String tipoIdentificacion;

    @Column(name = "\"numeroIdentificacion\"", nullable = false, length = 13)
    private String numeroIdentificacion;

    @Column(name = "\"nombres\"", nullable = false, length = 120)
    private String nombres;

    @Column(name = "\"apellidos\"", nullable = false, length = 120)
    private String apellidos;

    @Column(name = "\"genero\"", nullable = false, length = 15)
    private String genero;

    @Column(name = "\"estadoCivil\"", nullable = false, length = 15)
    private String estadoCivil;

    @Column(name = "\"correoElectronico\"", nullable = false, length = 120)
    private String correoElectronico;

    @Column(name = "\"fechaNacimiento\"", nullable = false)
    private LocalDate fechaNacimiento;

    @Column(name = "\"telefono\"", nullable = false, length = 15)
    private String telefono;

    @Column(name = "\"direccion\"", nullable = false, length = 200)
    private String direccion;

    @Column(name = "\"fechaRegistro\"", nullable = false)
    private LocalDateTime fechaRegistro;

    @Column(name = "\"fechaModificacion\"", nullable = false)
    private LocalDateTime fechaModificacion;

    @Column(name = "\"estado\"", length = 10)
    private String estado;

    // getters y setters...
}
