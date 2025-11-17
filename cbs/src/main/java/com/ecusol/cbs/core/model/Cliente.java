package com.ecusol.cbs.core.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(schema = "core", name = "\"Clientes\"")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"clienteId\"")
    private Integer clienteId;

    @Column(name = "\"tipoEntidadId\"", nullable = false)
    private Integer tipoEntidadId; // 1 persona, 2 empresa

    @Column(name = "\"entidadBancariaId\"", nullable = false)
    private Integer entidadBancariaId;

    @Column(name = "\"nombre\"", nullable = false, length = 120)
    private String nombre;

    @Column(name = "\"usuario\"", nullable = false, length = 60)
    private String usuario;

    @Column(name = "\"hashPassword\"", nullable = false, length = 255)
    private String hashPassword;

    @Column(name = "\"emailRecuperacion\"", length = 120)
    private String emailRecuperacion;

    @Column(name = "\"tipoIdentificacion\"", nullable = false, length = 10)
    private String tipoIdentificacion;

    @Column(name = "\"numeroIdentificacion\"", nullable = false, length = 13)
    private String numeroIdentificacion;

    @Column(name = "\"fechaRegistro\"", nullable = false)
    private LocalDateTime fechaRegistro;

    @Column(name = "\"fechaModificacion\"", nullable = false)
    private LocalDateTime fechaModificacion;

    @Column(name = "\"estado\"", nullable = false, length = 10)
    private String estado;

    public Integer getClienteId() {
        return clienteId;
    }

    public void setClienteId(Integer clienteId) {
        this.clienteId = clienteId;
    }

    public Integer getTipoEntidadId() {
        return tipoEntidadId;
    }

    public void setTipoEntidadId(Integer tipoEntidadId) {
        this.tipoEntidadId = tipoEntidadId;
    }

    public Integer getEntidadBancariaId() {
        return entidadBancariaId;
    }

    public void setEntidadBancariaId(Integer entidadBancariaId) {
        this.entidadBancariaId = entidadBancariaId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getHashPassword() {
        return hashPassword;
    }

    public void setHashPassword(String hashPassword) {
        this.hashPassword = hashPassword;
    }

    public String getEmailRecuperacion() {
        return emailRecuperacion;
    }

    public void setEmailRecuperacion(String emailRecuperacion) {
        this.emailRecuperacion = emailRecuperacion;
    }

    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public void setNumeroIdentificacion(String numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }

    public java.time.LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(java.time.LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public java.time.LocalDateTime getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(java.time.LocalDateTime fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
