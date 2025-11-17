package com.ecusol.cbs.web.controller;

import com.ecusol.cbs.web.dto.TransferenciaRequest;
import com.ecusol.cbs.web.model.Transaccion;
import com.ecusol.cbs.web.service.TransferenciaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/web/transferencias")
@CrossOrigin(origins = "*")
public class TransferenciaController {

    private final TransferenciaService transferenciaService;

    public TransferenciaController(TransferenciaService transferenciaService) {
        this.transferenciaService = transferenciaService;
    }

    @PostMapping
    public Transaccion transferir(@RequestBody TransferenciaRequest request) {
        return transferenciaService.transferir(request);
    }
}
