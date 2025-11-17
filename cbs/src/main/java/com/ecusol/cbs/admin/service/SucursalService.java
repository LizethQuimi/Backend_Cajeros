package com.ecusol.cbs.admin.service;

import com.ecusol.cbs.admin.model.Sucursal;
import com.ecusol.cbs.admin.repository.SucursalRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SucursalService {

    private final SucursalRepository sucursalRepository;

    public SucursalService(SucursalRepository sucursalRepository) {
        this.sucursalRepository = sucursalRepository;
    }

    public List<Sucursal> listar() {
        return sucursalRepository.findAll();
    }

    public Sucursal obtener(Integer id) {
        return sucursalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sucursal no encontrada"));
    }

    public Sucursal crear(Sucursal sucursal) {
        if (sucursal.getFechaCreacion() == null) {
            sucursal.setFechaCreacion(LocalDate.now());
        }
        if (sucursalRepository.existsByCodigoUnico(sucursal.getCodigoUnico())) {
            throw new RuntimeException("Ya existe una sucursal con ese codigo unico");
        }
        return sucursalRepository.save(sucursal);
    }

    public Sucursal actualizar(Integer id, Sucursal datos) {
        Sucursal existente = obtener(id);

        existente.setNombre(datos.getNombre());
        existente.setDireccion(datos.getDireccion());
        existente.setTelefono(datos.getTelefono());
        existente.setCodigoUnico(datos.getCodigoUnico());
        existente.setActiva(datos.getActiva());
        existente.setLocalizacionGeograficaId(datos.getLocalizacionGeograficaId());
        existente.setEntidadBancariaId(datos.getEntidadBancariaId());
        existente.setLatitud(datos.getLatitud());
        existente.setLongitud(datos.getLongitud());

        return sucursalRepository.save(existente);
    }

    public void eliminar(Integer id) {
        sucursalRepository.deleteById(id);
    }
}
