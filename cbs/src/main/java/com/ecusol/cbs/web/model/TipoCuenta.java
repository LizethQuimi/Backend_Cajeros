package com.ecusol.cbs.web.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(schema = "core", name = "\"TiposCuentas\"")
@Getter
@Setter
public class TipoCuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"tipoCuentaId\"")
    private Integer id;

    @Column(name = "\"nombre\"", nullable = false)
    private String nombre;

    @Column(name = "\"descripcion\"", nullable = false)
    private String descripcion;

    @Column(name = "\"requisitosApertura\"", nullable = false)
    private String requisitosApertura;

    @Column(name = "\"fechaCreacion\"", nullable = false)
    private LocalDate fechaCreacion;

    @Column(name = "\"fechaModificacion\"", nullable = false)
    private LocalDate fechaModificacion;

    @Column(name = "\"estado\"", nullable = false)
    private String estado;
}
