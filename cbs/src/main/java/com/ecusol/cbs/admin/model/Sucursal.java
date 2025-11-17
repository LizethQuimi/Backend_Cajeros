package com.ecusol.cbs.admin.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(schema = "administrativos", name = "\"Sucursales\"")
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"sucursalId\"")
    private Integer sucursalId;

    @Column(name = "\"localizacionGeograficaId\"", nullable = false)
    private Integer localizacionGeograficaId;

    @Column(name = "\"entidadBancariaId\"", nullable = false)
    private Integer entidadBancariaId;

    @Column(name = "\"codigoUnico\"", nullable = false, length = 20)
    private String codigoUnico;

    @Column(name = "\"nombre\"", nullable = false, length = 120)
    private String nombre;

    @Column(name = "\"direccion\"", nullable = false, length = 250)
    private String direccion;

    @Column(name = "\"telefono\"", length = 30)
    private String telefono;

    @Column(name = "\"latitud\"", precision = 10, scale = 7)
    private BigDecimal latitud;

    @Column(name = "\"longitud\"", precision = 10, scale = 7)
    private BigDecimal longitud;

    @Column(name = "\"activa\"", nullable = false)
    private Boolean activa;

    @Column(name = "\"fechaCreacion\"", nullable = false)
    private LocalDate fechaCreacion;

    public Integer getSucursalId() {
        return sucursalId;
    }

    public void setSucursalId(Integer sucursalId) {
        this.sucursalId = sucursalId;
    }

    public Integer getLocalizacionGeograficaId() {
        return localizacionGeograficaId;
    }

    public void setLocalizacionGeograficaId(Integer localizacionGeograficaId) {
        this.localizacionGeograficaId = localizacionGeograficaId;
    }

    public Integer getEntidadBancariaId() {
        return entidadBancariaId;
    }

    public void setEntidadBancariaId(Integer entidadBancariaId) {
        this.entidadBancariaId = entidadBancariaId;
    }

    public String getCodigoUnico() {
        return codigoUnico;
    }

    public void setCodigoUnico(String codigoUnico) {
        this.codigoUnico = codigoUnico;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public BigDecimal getLatitud() {
        return latitud;
    }

    public void setLatitud(BigDecimal latitud) {
        this.latitud = latitud;
    }

    public BigDecimal getLongitud() {
        return longitud;
    }

    public void setLongitud(BigDecimal longitud) {
        this.longitud = longitud;
    }

    public Boolean getActiva() {
        return activa;
    }

    public void setActiva(Boolean activa) {
        this.activa = activa;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
package com.ecusol.cbs.admin.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(schema = "administrativos", name = "\"Sucursales\"")
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"sucursalId\"")
    private Integer sucursalId;

    @Column(name = "\"localizacionGeograficaId\"", nullable = false)
    private Integer localizacionGeograficaId;

    @Column(name = "\"entidadBancariaId\"", nullable = false)
    private Integer entidadBancariaId;

    @Column(name = "\"codigoUnico\"", nullable = false, length = 20)
    private String codigoUnico;

    @Column(name = "\"nombre\"", nullable = false, length = 120)
    private String nombre;

    @Column(name = "\"direccion\"", nullable = false, length = 250)
    private String direccion;

    @Column(name = "\"telefono\"", length = 30)
    private String telefono;

    @Column(name = "\"latitud\"", precision = 10, scale = 7)
    private BigDecimal latitud;

    @Column(name = "\"longitud\"", precision = 10, scale = 7)
    private BigDecimal longitud;

    @Column(name = "\"activa\"", nullable = false)
    private boolean activa;

    @Column(name = "\"fechaCreacion\"", nullable = false)
    private LocalDate fechaCreacion;

    // GETTERS y SETTERS...
}
