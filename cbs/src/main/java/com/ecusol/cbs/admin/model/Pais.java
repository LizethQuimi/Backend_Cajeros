package com.ecusol.cbs.admin.model;

import jakarta.persistence.*;

@Entity
@Table(schema = "administrativos", name = "\"Paises\"")
public class Pais {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"paisId\"")
    private Integer paisId;

    @Column(name = "\"nombre\"", nullable = false, length = 100)
    private String nombre;

    @Column(name = "\"isoAlpha2\"", nullable = false, length = 2)
    private String isoAlpha2;

    @Column(name = "\"isoAlpha3\"", length = 3)
    private String isoAlpha3;

    @Column(name = "\"codigoNumerico\"", length = 4)
    private String codigoNumerico;

    public Integer getPaisId() {
        return paisId;
    }

    public void setPaisId(Integer paisId) {
        this.paisId = paisId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIsoAlpha2() {
        return isoAlpha2;
    }

    public void setIsoAlpha2(String isoAlpha2) {
        this.isoAlpha2 = isoAlpha2;
    }

    public String getIsoAlpha3() {
        return isoAlpha3;
    }

    public void setIsoAlpha3(String isoAlpha3) {
        this.isoAlpha3 = isoAlpha3;
    }

    public String getCodigoNumerico() {
        return codigoNumerico;
    }

    public void setCodigoNumerico(String codigoNumerico) {
        this.codigoNumerico = codigoNumerico;
    }
}
