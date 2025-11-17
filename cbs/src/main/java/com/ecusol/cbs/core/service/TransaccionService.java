package com.ecusol.cbs.core.service;

import com.ecusol.cbs.core.model.CuentaCliente;
import com.ecusol.cbs.core.model.Transaccion;
import com.ecusol.cbs.core.repository.CuentaClienteRepository;
import com.ecusol.cbs.core.repository.TransaccionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransaccionService {

    private final CuentaClienteRepository cuentaRepo;
    private final TransaccionRepository transRepo;

    public TransaccionService(CuentaClienteRepository cuentaRepo,
                              TransaccionRepository transRepo) {
        this.cuentaRepo = cuentaRepo;
        this.transRepo = transRepo;
    }

    public List<Transaccion> listar() {
        return transRepo.findAll();
    }

    public List<Transaccion> historial(String numeroCuenta, LocalDateTime desde, LocalDateTime hasta) {
        CuentaCliente cuenta = cuentaRepo.findByNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));
        return transRepo.findByCuentaOrigenAndFechaTransaccionBetween(
                cuenta.getCuentaId(), desde, hasta
        );
    }

    @Transactional
    public Transaccion registrarTransaccion(Transaccion t) {
        // Aquí puedes validar saldos para RETIRO/TRANSFERENCIA, etc.
        if (t.getFechaTransaccion() == null) {
            t.setFechaTransaccion(LocalDateTime.now());
        }
        if (t.getEstado() == null) {
            t.setEstado("APLICADA");
        }
        return transRepo.save(t);
    }
}
