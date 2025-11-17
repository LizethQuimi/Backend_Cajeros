package com.ecusol.cbs.web.service;

import com.ecusol.cbs.web.model.Cliente;
import com.ecusol.cbs.web.model.CuentaCliente;
import com.ecusol.cbs.web.repository.ClienteRepository;
import com.ecusol.cbs.web.repository.CuentaClienteRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CuentaService {

    private final ClienteRepository clienteRepo;
    private final CuentaClienteRepository cuentaRepo;

    public CuentaService(ClienteRepository clienteRepo, CuentaClienteRepository cuentaRepo) {
        this.clienteRepo = clienteRepo;
        this.cuentaRepo = cuentaRepo;
    }

    public List<CuentaCliente> cuentasPorCliente(Integer clienteId) {
        Cliente c = clienteRepo.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        return cuentaRepo.findByClienteAndEstado(c, "ACTIVA");
    }

    public BigDecimal posicionConsolidada(Integer clienteId) {
        return cuentasPorCliente(clienteId)
                .stream()
                .map(CuentaCliente::getSaldoDisponible)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
