package com.ecusol.cbs.web.service;

import com.ecusol.cbs.web.dto.TransferenciaRequest;
import com.ecusol.cbs.web.model.CuentaCliente;
import com.ecusol.cbs.web.model.Transaccion;
import com.ecusol.cbs.web.repository.CuentaClienteRepository;
import com.ecusol.cbs.web.repository.TransaccionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Service
public class TransferenciaService {

    private final CuentaClienteRepository cuentaRepository;
    private final TransaccionRepository transaccionRepository;

    public TransferenciaService(CuentaClienteRepository cuentaRepository,
                                TransaccionRepository transaccionRepository) {
        this.cuentaRepository = cuentaRepository;
        this.transaccionRepository = transaccionRepository;
    }

    @Transactional
    public Transaccion transferir(TransferenciaRequest request) {

        CuentaCliente origen = cuentaRepository
                .findByNumeroCuentaAndEstado(request.getNumeroCuentaOrigen(), "ACTIVA")
                .orElseThrow(() -> new RuntimeException("Cuenta origen no encontrada"));

        CuentaCliente destino = cuentaRepository
                .findByNumeroCuentaAndEstado(request.getNumeroCuentaDestino(), "ACTIVA")
                .orElseThrow(() -> new RuntimeException("Cuenta destino no encontrada"));

        BigDecimal monto = request.getMonto();

        if (origen.getSaldoDisponible().compareTo(monto) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        // Debita origen
        origen.setSaldoDisponible(origen.getSaldoDisponible().subtract(monto));
        origen.setSaldoContable(origen.getSaldoContable().subtract(monto));

        // Acredita destino
        destino.setSaldoDisponible(destino.getSaldoDisponible().add(monto));
        destino.setSaldoContable(destino.getSaldoContable().add(monto));

        cuentaRepository.save(origen);
        cuentaRepository.save(destino);

        // registra transacción
        Transaccion trx = new Transaccion();
        trx.setCuentaOrigen(origen);
        trx.setCuentaDestino(destino);
        trx.setTipoTransaccion("TRANSFERENCIA");
        trx.setMonto(monto);
        trx.setCanal("WEB");
        trx.setDescripcion(request.getDescripcion());
        trx.setFechaTransaccion(OffsetDateTime.now());
        trx.setEstado("APLICADA");

        return transaccionRepository.save(trx);
    }
}
