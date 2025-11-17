package com.ecusol.cbs.core.service;

import com.ecusol.cbs.core.model.Cliente;
import com.ecusol.cbs.core.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repo;

    public ClienteService(ClienteRepository repo) {
        this.repo = repo;
    }

    public List<Cliente> listar() {
        return repo.findAll();
    }

    public Cliente obtener(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    public Cliente crear(Cliente cliente) {
        cliente.setFechaRegistro(LocalDateTime.now());
        cliente.setFechaModificacion(LocalDateTime.now());
        if (cliente.getEstado() == null) {
            cliente.setEstado("ACTIVO");
        }
        return repo.save(cliente);
    }

    public Cliente actualizar(Integer id, Cliente datos) {
        Cliente existente = obtener(id);

        existente.setNombre(datos.getNombre());
        existente.setEmailRecuperacion(datos.getEmailRecuperacion());
        existente.setEstado(datos.getEstado());
        existente.setFechaModificacion(LocalDateTime.now());
        // agrega aquí los campos que quieras actualizar

        return repo.save(existente);
    }

    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}
