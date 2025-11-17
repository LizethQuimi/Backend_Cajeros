package com.ecusol.cbs.core.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(schema = "core", name = "\"CuentasClientes\"")
public class CuentaCliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"cuentaId\"")
    private Integer cuentaId;

    @Column(name = "\"clienteId\"", nullable = false)
    private Integer clienteId;

    @Column(name = "\"tipoCuentaId\"", nullable = false)
    private Integer tipoCuentaId;

    @Column(name = "\"numeroCuenta\"", nullable = false, length = 12)
    private String numeroCuenta;

    @Column(name = "\"saldoDisponible\"", nullable = false, precision = 18, scale = 2)
    private BigDecimal saldoDisponible;

    @Column(name = "\"saldoContable\"", nullable = false, precision = 18, scale = 2)
    private BigDecimal saldoContable;

    @Column(name = "\"fechaApertura\"", nullable = false)
    private LocalDate fechaApertura;

    @Column(name = "\"estado\"", nullable = false, length = 10)
    private String estado;

    public Integer getCuentaId() {
        return cuentaId;
    }

    public void setCuentaId(Integer cuentaId) {
        this.cuentaId = cuentaId;
    }

    public Integer getClienteId() {
        return clienteId;
    }

    public void setClienteId(Integer clienteId) {
        this.clienteId = clienteId;
    }

    public Integer getTipoCuentaId() {
        return tipoCuentaId;
    }

    public void setTipoCuentaId(Integer tipoCuentaId) {
        this.tipoCuentaId = tipoCuentaId;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public java.math.BigDecimal getSaldoDisponible() {
        return saldoDisponible;
    }

    public void setSaldoDisponible(java.math.BigDecimal saldoDisponible) {
        this.saldoDisponible = saldoDisponible;
    }

    public java.math.BigDecimal getSaldoContable() {
        return saldoContable;
    }

    public void setSaldoContable(java.math.BigDecimal saldoContable) {
        this.saldoContable = saldoContable;
    }

    public java.time.LocalDate getFechaApertura() {
        return fechaApertura;
    }

    public void setFechaApertura(java.time.LocalDate fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
