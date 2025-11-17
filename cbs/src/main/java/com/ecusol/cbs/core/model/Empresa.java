package com.ecusol.cbs.core.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(schema = "core", name = "\"Empresas\"")
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"empresaId\"")
    private Integer empresaId;

    @Column(name = "\"tipoIdentificacion\"", nullable = false, length = 10)
    private String tipoIdentificacion;

    @Column(name = "\"numeroIdentificacion\"", nullable = false, length = 13)
    private String numeroIdentificacion;

    @Column(name = "\"razonSocial\"", nullable = false, length = 120)
    private String razonSocial;

    @Column(name = "\"nombreComercial\"", length = 120)
    private String nombreComercial;

    @Column(name = "\"correoElectronico\"", nullable = false, length = 120)
    private String correoElectronico;

    @Column(name = "\"sectorEconomico\"", length = 20)
    private String sectorEconomico;

    @Column(name = "\"telefono\"", nullable = false, length = 15)
    private String telefono;

    @Column(name = "\"direccion\"", nullable = false, length = 200)
    private String direccion;

    @Column(name = "\"fechaConstitucion\"")
    private LocalDate fechaConstitucion;

    @Column(name = "\"fechaRegistro\"", nullable = false)
    private LocalDateTime fechaRegistro;

    @Column(name = "\"fechaModificacion\"", nullable = false)
    private LocalDateTime fechaModificacion;

    @Column(name = "\"estado\"", length = 10)
    private String estado;

    // getters y setters...
}
