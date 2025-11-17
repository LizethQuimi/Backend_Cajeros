package com.ecusol.cbs.core.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(schema = "core", name = "\"TasasSaldos\"")
public class TasasSaldos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"saldoId\"")
    private Integer saldoId;

    // FK hacia TasasIntereses
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"tasaInteresId\"", nullable = false)
    private TasasIntereses tasaInteres;

    @Column(name = "\"saldoMinimo\"", nullable = false, precision = 18, scale = 2)
    private BigDecimal saldoMinimo;

    @Column(name = "\"saldoMaximo\"", nullable = false, precision = 18, scale = 2)
    private BigDecimal saldoMaximo;

    @Column(name = "\"tasa\"", nullable = false, precision = 18, scale = 2)
    private BigDecimal tasa;

    @Column(name = "\"estado\"", nullable = false, length = 10)
    private String estado;

    public Integer getSaldoId() {
        return saldoId;
    }

    public void setSaldoId(Integer saldoId) {
        this.saldoId = saldoId;
    }

    public TasasIntereses getTasaInteres() {
        return tasaInteres;
    }

    public void setTasaInteres(TasasIntereses tasaInteres) {
        this.tasaInteres = tasaInteres;
    }

    public BigDecimal getSaldoMinimo() {
        return saldoMinimo;
    }

    public void setSaldoMinimo(BigDecimal saldoMinimo) {
        this.saldoMinimo = saldoMinimo;
    }

    public BigDecimal getSaldoMaximo() {
        return saldoMaximo;
    }

    public void setSaldoMaximo(BigDecimal saldoMaximo) {
        this.saldoMaximo = saldoMaximo;
    }

    public BigDecimal getTasa() {
        return tasa;
    }

    public void setTasa(BigDecimal tasa) {
        this.tasa = tasa;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
