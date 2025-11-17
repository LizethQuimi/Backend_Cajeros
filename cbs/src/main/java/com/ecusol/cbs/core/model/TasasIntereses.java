package com.ecusol.cbs.core.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(schema = "core", name = "\"TasasIntereses\"")
public class TasasIntereses {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"tasaInteresId\"")
    private Integer tasaInteresId;

    @Column(name = "\"baseCalculo\"", nullable = false, length = 15)
    private String baseCalculo;

    @Column(name = "\"tipoAmortizacion\"", nullable = false, length = 20)
    private String tipoAmortizacion;

    @Column(name = "\"frecuenciaCapitalizacion\"", nullable = false, length = 15)
    private String frecuenciaCapitalizacion;

    @Column(name = "\"tasaMaxima\"", nullable = false, precision = 18, scale = 2)
    private BigDecimal tasaMaxima;

    @Column(name = "\"vigenteDesde\"", nullable = false)
    private LocalDate vigenteDesde;

    @Column(name = "\"vigenteHasta\"")
    private LocalDate vigenteHasta;

    @Column(name = "\"estado\"", nullable = false, length = 10)
    private String estado;

    public Integer getTasaInteresId() {
        return tasaInteresId;
    }

    public void setTasaInteresId(Integer tasaInteresId) {
        this.tasaInteresId = tasaInteresId;
    }

    public String getBaseCalculo() {
        return baseCalculo;
    }

    public void setBaseCalculo(String baseCalculo) {
        this.baseCalculo = baseCalculo;
    }

    public String getTipoAmortizacion() {
        return tipoAmortizacion;
    }

    public void setTipoAmortizacion(String tipoAmortizacion) {
        this.tipoAmortizacion = tipoAmortizacion;
    }

    public String getFrecuenciaCapitalizacion() {
        return frecuenciaCapitalizacion;
    }

    public void setFrecuenciaCapitalizacion(String frecuenciaCapitalizacion) {
        this.frecuenciaCapitalizacion = frecuenciaCapitalizacion;
    }

    public BigDecimal getTasaMaxima() {
        return tasaMaxima;
    }

    public void setTasaMaxima(BigDecimal tasaMaxima) {
        this.tasaMaxima = tasaMaxima;
    }

    public LocalDate getVigenteDesde() {
        return vigenteDesde;
    }

    public void setVigenteDesde(LocalDate vigenteDesde) {
        this.vigenteDesde = vigenteDesde;
    }

    public LocalDate getVigenteHasta() {
        return vigenteHasta;
    }

    public void setVigenteHasta(LocalDate vigenteHasta) {
        this.vigenteHasta = vigenteHasta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
