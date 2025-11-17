package com.ecusol.cbs.admin.service;

import com.ecusol.cbs.admin.model.Pais;
import com.ecusol.cbs.admin.repository.PaisRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaisService {

    private final PaisRepository paisRepository;

    public PaisService(PaisRepository paisRepository) {
        this.paisRepository = paisRepository;
    }

    public List<Pais> listarTodos() {
        return paisRepository.findAll();
    }

    public Pais obtenerPorId(Integer id) {
        return paisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("País no encontrado"));
    }

    public Pais crear(Pais pais) {
        if (paisRepository.existsByNombre(pais.getNombre())) {
            throw new RuntimeException("Ya existe un país con ese nombre");
        }
        return paisRepository.save(pais);
    }

    public Pais actualizar(Integer id, Pais datos) {
        Pais existente = obtenerPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setIsoAlpha2(datos.getIsoAlpha2());
        existente.setIsoAlpha3(datos.getIsoAlpha3());
        existente.setCodigoNumerico(datos.getCodigoNumerico());
        return paisRepository.save(existente);
    }

    public void eliminar(Integer id) {
        paisRepository.deleteById(id);
    }
}
