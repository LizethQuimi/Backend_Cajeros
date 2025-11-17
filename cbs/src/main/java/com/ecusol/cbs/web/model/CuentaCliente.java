package com.ecusol.cbs.web.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(schema = "core", name = "\"CuentasClientes\"")
@Getter
@Setter
public class CuentaCliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"cuentaId\"")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"clienteId\"")
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"tipoCuentaId\"")
    private TipoCuenta tipoCuenta;

    @Column(name = "\"numeroCuenta\"", nullable = false)
    private String numeroCuenta;

    @Column(name = "\"saldoDisponible\"", nullable = false)
    private BigDecimal saldoDisponible;

    @Column(name = "\"saldoContable\"", nullable = false)
    private BigDecimal saldoContable;

    @Column(name = "\"fechaApertura\"", nullable = false)
    private LocalDate fechaApertura;

    @Column(name = "\"estado\"", nullable = false)
    private String estado;
}
