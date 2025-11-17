package com.ecusol.cbs.core.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(schema = "core", name = "\"Transacciones\"")
public class Transaccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"transaccionId\"")
    private Integer transaccionId;

    @Column(name = "\"cuentaOrigen\"")
    private Integer cuentaOrigen;

    @Column(name = "\"cuentaDestino\"")
    private Integer cuentaDestino;

    @Column(name = "\"tipoTransaccion\"", nullable = false, length = 15)
    private String tipoTransaccion; // DEPOSITO / RETIRO / TRANSFERENCIA

    @Column(name = "\"monto\"", nullable = false, precision = 18, scale = 2)
    private BigDecimal monto;

    @Column(name = "\"canal\"", nullable = false, length = 10)
    private String canal; // WEB / APP / ATM / VENTANILLA

    @Column(name = "\"descripcion\"")
    private String descripcion;

    @Column(name = "\"fechaTransaccion\"", nullable = false)
    private LocalDateTime fechaTransaccion;

    @Column(name = "\"estado\"", nullable = false, length = 10)
    private String estado; // PENDIENTE / APLICADA / ANULADA

    public Integer getTransaccionId() {
        return transaccionId;
    }

    public void setTransaccionId(Integer transaccionId) {
        this.transaccionId = transaccionId;
    }

    public Integer getCuentaOrigen() {
        return cuentaOrigen;
    }

    public void setCuentaOrigen(Integer cuentaOrigen) {
        this.cuentaOrigen = cuentaOrigen;
    }

    public Integer getCuentaDestino() {
        return cuentaDestino;
    }

    public void setCuentaDestino(Integer cuentaDestino) {
        this.cuentaDestino = cuentaDestino;
    }

    public String getTipoTransaccion() {
        return tipoTransaccion;
    }

    public void setTipoTransaccion(String tipoTransaccion) {
        this.tipoTransaccion = tipoTransaccion;
    }

    public java.math.BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(java.math.BigDecimal monto) {
        this.monto = monto;
    }

    public String getCanal() {
        return canal;
    }

    public void setCanal(String canal) {
        this.canal = canal;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDateTime getFechaTransaccion() {
        return fechaTransaccion;
    }

    public void setFechaTransaccion(LocalDateTime fechaTransaccion) {
        this.fechaTransaccion = fechaTransaccion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
