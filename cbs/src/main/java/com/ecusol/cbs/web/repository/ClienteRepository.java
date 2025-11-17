package com.ecusol.cbs.web.repository;

import com.ecusol.cbs.web.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    Optional<Cliente> findByUsuarioAndEstado(String usuario, String estado);
}
