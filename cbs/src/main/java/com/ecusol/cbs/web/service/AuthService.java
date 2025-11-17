package com.ecusol.cbs.web.service;

import com.ecusol.cbs.web.dto.LoginRequest;
import com.ecusol.cbs.web.dto.LoginResponse;
import com.ecusol.cbs.web.model.Cliente;
import com.ecusol.cbs.web.repository.ClienteRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final ClienteRepository clienteRepository;

    public AuthService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public LoginResponse login(LoginRequest request) {
        Cliente cliente = clienteRepository
                .findByUsuarioAndEstado(request.getUsuario(), "ACTIVO")
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado o inactivo"));

        // Para el proyecto: asumimos que hashPassword almacena la contraseña en texto plano
        if (!cliente.getHashPassword().equals(request.getPassword())) {
            throw new RuntimeException("Credenciales incorrectas");
        }

        return new LoginResponse(cliente.getId(), cliente.getNombre());
    }
}
