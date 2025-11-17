package com.ecusol.cbs.core.service;

import com.ecusol.cbs.core.model.CuentaCliente;
import com.ecusol.cbs.core.repository.CuentaClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CuentaService {

    private final CuentaClienteRepository repo;

    public CuentaService(CuentaClienteRepository repo) {
        this.repo = repo;
    }

    public List<CuentaCliente> listar() {
        return repo.findAll();
    }

    public CuentaCliente obtenerPorId(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));
    }

    public CuentaCliente obtenerPorNumero(String numeroCuenta) {
        return repo.findByNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));
    }
}
