package com.ecusol.cbs.core.controller;

import com.ecusol.cbs.core.model.Transaccion;
import com.ecusol.cbs.core.service.TransaccionService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/core/transacciones")
@CrossOrigin(origins = "*")
public class TransaccionesController {

    private final TransaccionService service;

    public TransaccionesController(TransaccionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Transaccion> listar() {
        return service.listar();
    }

    @GetMapping("/historial")
    public List<Transaccion> historial(
            @RequestParam String numeroCuenta,
            @RequestParam String desde,
            @RequestParam String hasta
    ) {
        LocalDateTime fDesde = LocalDateTime.parse(desde);
        LocalDateTime fHasta = LocalDateTime.parse(hasta);
        return service.historial(numeroCuenta, fDesde, fHasta);
    }

    @PostMapping
    public Transaccion registrar(@RequestBody Transaccion transaccion) {
        return service.registrarTransaccion(transaccion);
    }
}
