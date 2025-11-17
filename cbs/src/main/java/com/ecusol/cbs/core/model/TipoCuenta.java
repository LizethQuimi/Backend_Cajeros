package com.ecusol.cbs.core.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(schema = "core", name = "\"TiposCuentas\"")
public class TipoCuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"tipoCuentaId\"")
    private Integer tipoCuentaId;

    @Column(name = "\"tasaInteresPorDefectoId\"")
    private Integer tasaInteresPorDefectoId;

    @Column(name = "\"nombre\"", nullable = false, length = 100)
    private String nombre;

    @Column(name = "\"descripcion\"", nullable = false, length = 120)
    private String descripcion;

    @Column(name = "\"requisitosApertura\"", nullable = false, length = 250)
    private String requisitosApertura;

    @Column(name = "\"fechaCreacion\"", nullable = false)
    private LocalDate fechaCreacion;

    @Column(name = "\"fechaModificacion\"", nullable = false)
    private LocalDate fechaModificacion;

    @Column(name = "\"estado\"", nullable = false, length = 10)
    private String estado;

    // getters y setters...
}
