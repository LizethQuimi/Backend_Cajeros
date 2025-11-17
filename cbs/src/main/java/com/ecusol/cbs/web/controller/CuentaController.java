package com.ecusol.cbs.web.controller;

import com.ecusol.cbs.web.model.CuentaCliente;
import com.ecusol.cbs.web.service.CuentaService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/web/cuentas")
@CrossOrigin(origins = "*")
public class CuentaController {

    private final CuentaService cuentaService;

    public CuentaController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    // GET /api/web/cuentas?clienteId=1
    @GetMapping
    public List<CuentaCliente> listarPorCliente(@RequestParam Integer clienteId) {
        return cuentaService.listarCuentasPorCliente(clienteId);
    }

    // GET /api/web/cuentas/posicion?clienteId=1
    @GetMapping("/posicion")
    public BigDecimal posicionConsolidada(@RequestParam Integer clienteId) {
        return cuentaService.posicionConsolidada(clienteId);
    }
}
