package com.ecusol.cbs.web.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(schema = "core", name = "\"Transacciones\"")
@Getter
@Setter
public class Transaccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "\"transaccionId\"")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"cuentaOrigen\"")
    private CuentaCliente cuentaOrigen;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"cuentaDestino\"")
    private CuentaCliente cuentaDestino;

    @Column(name = "\"tipoTransaccion\"", nullable = false)
    private String tipoTransaccion;

    @Column(name = "\"monto\"", nullable = false)
    private BigDecimal monto;

    @Column(name = "\"canal\"", nullable = false)
    private String canal;

    @Column(name = "\"descripcion\"")
    private String descripcion;

    @Column(name = "\"fechaTransaccion\"", nullable = false)
    private OffsetDateTime fechaTransaccion;

    @Column(name = "\"estado\"", nullable = false)
    private String estado;
}
