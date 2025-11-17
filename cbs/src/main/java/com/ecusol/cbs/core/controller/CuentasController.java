package com.ecusol.cbs.core.controller;

import com.ecusol.cbs.core.model.CuentaCliente;
import com.ecusol.cbs.core.service.CuentaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/core/cuentas")
@CrossOrigin(origins = "*")
public class CuentasController {

    private final CuentaService service;

    public CuentasController(CuentaService service) {
        this.service = service;
    }

    @GetMapping
    public List<CuentaCliente> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public CuentaCliente obtenerPorId(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @GetMapping("/numero/{numeroCuenta}")
    public CuentaCliente obtenerPorNumero(@PathVariable String numeroCuenta) {
        return service.obtenerPorNumero(numeroCuenta);
    }
}
