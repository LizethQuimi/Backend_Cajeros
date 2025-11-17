package com.ecusol.cbs.admin.controller;

import com.ecusol.cbs.admin.model.Pais;
import com.ecusol.cbs.admin.service.PaisService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/paises")
@CrossOrigin(origins = "*")
public class PaisController {

    private final PaisService paisService;

    public PaisController(PaisService paisService) {
        this.paisService = paisService;
    }

    @GetMapping
    public List<Pais> listar() {
        return paisService.listarTodos();
    }

    @GetMapping("/{id}")
    public Pais obtener(@PathVariable Integer id) {
        return paisService.obtenerPorId(id);
    }

    @PostMapping
    public Pais crear(@RequestBody Pais pais) {
        return paisService.crear(pais);
    }

    @PutMapping("/{id}")
    public Pais actualizar(@PathVariable Integer id, @RequestBody Pais pais) {
        return paisService.actualizar(id, pais);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        paisService.eliminar(id);
    }
}
