package com.ecusol.cbs.web.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.OffsetDateTime;

@Entity
@Table(schema = "core", name = "\"Clientes\"")
@Getter
@Setter
@ToString
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"clienteId\"")
    private Integer id;

    @Column(name = "\"tipoEntidadId\"", nullable = false)
    private Integer tipoEntidadId;

    @Column(name = "\"entidadBancariaId\"", nullable = false)
    private Integer entidadBancariaId;

    @Column(name = "\"nombre\"", nullable = false)
    private String nombre;

    @Column(name = "\"usuario\"", nullable = false)
    private String usuario;

    @Column(name = "\"hashPassword\"", nullable = false)
    private String hashPassword;

    @Column(name = "\"emailRecuperacion\"")
    private String emailRecuperacion;

    @Column(name = "\"tipoIdentificacion\"", nullable = false)
    private String tipoIdentificacion;

    @Column(name = "\"numeroIdentificacion\"", nullable = false)
    private String numeroIdentificacion;

    @Column(name = "\"fechaRegistro\"", nullable = false)
    private OffsetDateTime fechaRegistro;

    @Column(name = "\"fechaModificacion\"", nullable = false)
    private OffsetDateTime fechaModificacion;

    @Column(name = "\"estado\"", nullable = false)
    private String estado; // ACTIVO / INACTIVO
}
